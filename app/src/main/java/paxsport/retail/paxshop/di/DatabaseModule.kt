package paxsport.retail.paxshop.di

import androidx.room.Room
import paxsport.retail.paxshop.data.database.IUHKDatabase
import org.koin.dsl.module

private const val DB_NAME = "iuhk_db"

val databaseModule = module {
    single {
        Room.databaseBuilder(
            context = get(),
            klass = IUHKDatabase::class.java,
            name = DB_NAME
        ).build()
    }

    single { get<IUHKDatabase>().cartItemDao() }

    single { get<IUHKDatabase>().orderDao() }
}