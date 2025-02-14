package hu.bme.aut.android.costofliving.data

import androidx.room.*

@Dao
interface CategoryItemDao {
    @Query("SELECT * FROM categoryitem WHERE username=:userName")
    fun getAll(userName: String): List<CategoryItem>

    @Insert
    fun insert(categoryitems: CategoryItem): Long

    @Update
    fun update(categoryitem: CategoryItem)

    @Delete
    fun deleteItem(categoryitem: CategoryItem)

    @Query("DELETE FROM categoryitem WHERE username=:userName")
    fun clearTable(userName: String)
}
