package hu.bme.aut.android.costofliving.data
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [ExpenseItem::class, LoanItem::class, CategoryItem::class], version = 4)
abstract class CoLDatabase : RoomDatabase() {
    abstract fun expenseItemDao(): ExpenseItemDao
    abstract fun loanItemDao(): LoanItemDao
    abstract fun categoryItemDao(): CategoryItemDao

    companion object {
        fun getDatabase(applicationContext: Context): CoLDatabase {
            return Room.databaseBuilder(
                applicationContext,
                CoLDatabase::class.java,
                "CoLDatabase"
            ).fallbackToDestructiveMigration().build()
        }
    }
}
