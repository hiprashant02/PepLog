package com.appvexis.peptidetracker.core.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.appvexis.peptidetracker.core.database.entity.InventoryItemEntity
import kotlinx.coroutines.flow.Flow

/**
 * Database access object for inventory stock and reconstitution updates.
 */
@Dao
interface InventoryDao {
    @Query("SELECT * FROM inventory_item ORDER BY purchase_date DESC")
    fun getAllInventoryItems(): Flow<List<InventoryItemEntity>>

    @Query("SELECT * FROM inventory_item WHERE id = :id LIMIT 1")
    fun getInventoryItemById(id: String): Flow<InventoryItemEntity?>

    @Query("SELECT * FROM inventory_item WHERE status = 'IN_USE' ORDER BY reconstitution_date DESC")
    fun getInUseItems(): Flow<List<InventoryItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertInventoryItem(item: InventoryItemEntity)

    @Update
    suspend fun updateInventoryItem(item: InventoryItemEntity)

    @Query("DELETE FROM inventory_item WHERE id = :id")
    suspend fun deleteInventoryItem(id: String)

    @Query("UPDATE inventory_item SET remaining_volume_ml = :volume WHERE id = :id")
    suspend fun updateRemainingVolume(id: String, volume: Double)
}
