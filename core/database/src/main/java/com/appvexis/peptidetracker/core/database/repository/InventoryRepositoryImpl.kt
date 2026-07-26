package com.appvexis.peptidetracker.core.database.repository

import com.appvexis.peptidetracker.core.database.dao.InventoryDao
import com.appvexis.peptidetracker.core.database.entity.toDomain
import com.appvexis.peptidetracker.core.database.entity.toEntity
import com.appvexis.peptidetracker.core.model.InventoryItem
import com.appvexis.peptidetracker.core.model.repository.InventoryRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Database implementation of [InventoryRepository] mapping database operations to Domain.
 */
@Singleton
class InventoryRepositoryImpl @Inject constructor(
    private val inventoryDao: InventoryDao
) : InventoryRepository {

    override fun getAllInventoryItems(): Flow<List<InventoryItem>> {
        return inventoryDao.getAllInventoryItems().map { list -> list.map { it.toDomain() } }
    }

    override fun getInventoryItemById(id: String): Flow<InventoryItem?> {
        return inventoryDao.getInventoryItemById(id).map { it?.toDomain() }
    }

    override fun getInUseItems(): Flow<List<InventoryItem>> {
        return inventoryDao.getInUseItems().map { list -> list.map { it.toDomain() } }
    }

    override suspend fun insertInventoryItem(item: InventoryItem) {
        inventoryDao.insertInventoryItem(item.toEntity())
    }

    override suspend fun updateInventoryItem(item: InventoryItem) {
        inventoryDao.updateInventoryItem(item.toEntity())
    }

    override suspend fun deleteInventoryItem(id: String) {
        inventoryDao.deleteInventoryItem(id)
    }

    override suspend fun deductVolume(id: String, amountMl: Double) {
        val currentItem = inventoryDao.getInventoryItemById(id).first()
        currentItem?.let { item ->
            val currentVolume = item.remainingVolumeMl ?: 0.0
            val newVolume = maxOf(0.0, currentVolume - amountMl)
            inventoryDao.updateRemainingVolume(id, newVolume)
        }
    }
}
