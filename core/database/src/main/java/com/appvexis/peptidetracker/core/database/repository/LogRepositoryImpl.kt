package com.appvexis.peptidetracker.core.database.repository

import com.appvexis.peptidetracker.core.database.dao.LogDao
import com.appvexis.peptidetracker.core.database.dao.ProtocolDao
import com.appvexis.peptidetracker.core.database.entity.toDomain
import com.appvexis.peptidetracker.core.database.entity.toEntity
import com.appvexis.peptidetracker.core.model.BiomarkerLog
import com.appvexis.peptidetracker.core.model.CalculatorPreset
import com.appvexis.peptidetracker.core.model.DoseLog
import com.appvexis.peptidetracker.core.model.InjectionSiteLog
import com.appvexis.peptidetracker.core.model.ProgressPhoto
import com.appvexis.peptidetracker.core.model.SideEffectLog
import com.appvexis.peptidetracker.core.model.repository.AnalyticsRepository
import com.appvexis.peptidetracker.core.model.repository.LogRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Database implementation of [LogRepository] mapping database operations to Domain.
 * Automatically triggers analytics updates when new metrics or doses are logged.
 */
@Singleton
class LogRepositoryImpl @Inject constructor(
    private val logDao: LogDao,
    private val protocolDao: ProtocolDao,
    private val analyticsRepository: AnalyticsRepository
) : LogRepository {

    // Helper to find protocol ID for a compound
    private suspend fun getProtocolIdForCompound(compoundId: String): String? {
        return protocolDao.getCompoundById(compoundId)?.protocolId
    }

    // Helper to trigger recompute for a compound
    private suspend fun triggerRecomputeForCompound(compoundId: String) {
        getProtocolIdForCompound(compoundId)?.let { protocolId ->
            analyticsRepository.recomputeAnalyticsForProtocol(protocolId)
        }
    }

    // Dose logs
    override fun getDoseLogs(startDate: Long, endDate: Long): Flow<List<DoseLog>> {
        return logDao.getDoseLogs(startDate, endDate).map { list -> list.map { it.toDomain() } }
    }

    override fun getDoseLogsForCompound(compoundId: String): Flow<List<DoseLog>> {
        return logDao.getDoseLogsForCompound(compoundId).map { list -> list.map { it.toDomain() } }
    }

    override fun getPendingDoseLogs(currentTime: Long): Flow<List<DoseLog>> {
        return logDao.getPendingDoseLogs(currentTime).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun insertDoseLog(log: DoseLog) {
        logDao.insertDoseLog(log.toEntity())
        triggerRecomputeForCompound(log.protocolCompoundId)
    }

    override suspend fun updateDoseLog(log: DoseLog) {
        logDao.updateDoseLog(log.toEntity())
        triggerRecomputeForCompound(log.protocolCompoundId)
    }

    override suspend fun deleteDoseLog(id: String) {
        val log = logDao.getDoseLogById(id)
        logDao.deleteDoseLog(id)
        log?.let { triggerRecomputeForCompound(it.protocolCompoundId) }
    }

    override suspend fun logDoseTaken(id: String, actualTime: Long, site: String?, side: String?) {
        logDao.logDoseTaken(id, actualTime, site, side)
        val log = logDao.getDoseLogById(id)
        log?.let { triggerRecomputeForCompound(it.protocolCompoundId) }
    }

    // Injection Site logs
    override fun getInjectionSiteLogs(): Flow<List<InjectionSiteLog>> {
        return logDao.getInjectionSiteLogs().map { list -> list.map { it.toDomain() } }
    }

    override suspend fun insertSiteLog(log: InjectionSiteLog) {
        logDao.insertSiteLog(log.toEntity())
        log.doseLogId?.let { doseLogId ->
            logDao.getDoseLogById(doseLogId)?.let { doseLog ->
                triggerRecomputeForCompound(doseLog.protocolCompoundId)
            }
        }
    }

    override suspend fun updateSiteLog(log: InjectionSiteLog) {
        logDao.updateSiteLog(log.toEntity())
        log.doseLogId?.let { doseLogId ->
            logDao.getDoseLogById(doseLogId)?.let { doseLog ->
                triggerRecomputeForCompound(doseLog.protocolCompoundId)
            }
        }
    }

    // Side Effect logs
    override fun getSideEffectLogs(): Flow<List<SideEffectLog>> {
        return logDao.getSideEffectLogs().map { list -> list.map { it.toDomain() } }
    }

    override fun getSideEffectLogsForProtocol(protocolId: String): Flow<List<SideEffectLog>> {
        return logDao.getSideEffectLogsForProtocol(protocolId).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun insertSideEffectLog(log: SideEffectLog) {
        logDao.insertSideEffectLog(log.toEntity())
        log.protocolId?.let { analyticsRepository.recomputeAnalyticsForProtocol(it) }
    }

    override suspend fun deleteSideEffectLog(id: String) {
        val log = logDao.getSideEffectLogById(id)
        logDao.deleteSideEffectLog(id)
        log?.protocolId?.let { analyticsRepository.recomputeAnalyticsForProtocol(it) }
    }

    // Biomarker logs
    override fun getBiomarkerLogs(): Flow<List<BiomarkerLog>> {
        return logDao.getBiomarkerLogs().map { list -> list.map { it.toDomain() } }
    }

    override fun getBiomarkerLogsForProtocol(protocolId: String): Flow<List<BiomarkerLog>> {
        return logDao.getBiomarkerLogsForProtocol(protocolId).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun insertBiomarkerLog(log: BiomarkerLog) {
        logDao.insertBiomarkerLog(log.toEntity())
        log.protocolId?.let { analyticsRepository.recomputeAnalyticsForProtocol(it) }
    }

    override suspend fun deleteBiomarkerLog(id: String) {
        val log = logDao.getBiomarkerLogById(id)
        logDao.deleteBiomarkerLog(id)
        log?.protocolId?.let { analyticsRepository.recomputeAnalyticsForProtocol(it) }
    }

    // Progress Photos
    override fun getProgressPhotos(): Flow<List<ProgressPhoto>> {
        return logDao.getProgressPhotos().map { list -> list.map { it.toDomain() } }
    }

    override fun getProgressPhotosForProtocol(protocolId: String): Flow<List<ProgressPhoto>> {
        return logDao.getProgressPhotosForProtocol(protocolId).map { list -> list.map { it.toDomain() } }
    }

    override suspend fun insertProgressPhoto(photo: ProgressPhoto) {
        logDao.insertProgressPhoto(photo.toEntity())
        photo.protocolId?.let { analyticsRepository.recomputeAnalyticsForProtocol(it) }
    }

    override suspend fun deleteProgressPhoto(id: String) {
        val photo = logDao.getProgressPhotoById(id)
        logDao.deleteProgressPhoto(id)
        photo?.protocolId?.let { analyticsRepository.recomputeAnalyticsForProtocol(it) }
    }

    // Calculator Presets
    override fun getCalculatorPresets(): Flow<List<CalculatorPreset>> {
        return logDao.getCalculatorPresets().map { list -> list.map { it.toDomain() } }
    }

    override suspend fun insertCalculatorPreset(preset: CalculatorPreset) {
        logDao.insertCalculatorPreset(preset.toEntity())
    }

    override suspend fun deleteCalculatorPreset(id: String) {
        logDao.deleteCalculatorPreset(id)
    }
}
