package paxsport.retail.paxshop.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import paxsport.retail.paxshop.data.dao.CartItemDao
import paxsport.retail.paxshop.data.dao.OrderDao
import paxsport.retail.paxshop.data.database.converter.Converters
import paxsport.retail.paxshop.data.entity.CartItemEntity
import paxsport.retail.paxshop.data.entity.OrderEntity

@Database(
    entities = [CartItemEntity::class, OrderEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class IUHKDatabase : RoomDatabase() {

    abstract fun cartItemDao(): CartItemDao

    abstract fun orderDao(): OrderDao
}