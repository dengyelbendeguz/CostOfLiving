package hu.bme.aut.android.costofliving.data
import androidx.room.*

@Dao
interface StatsDao {
    @Query("SELECT year, sum(cost) FROM expenseitem WHERE is_expense = false GROUP BY year")
    fun yearly_income(): List<ExpenseItem>
    @Query("SELECT year, sum(cost) FROM expenseitem WHERE is_expense = false GROUP BY year")
    fun yearly_expense(): List<ExpenseItem>
    @Query("SELECT * FROM expenseitem WHERE is_expense is false ORDER BY cost desc limit 10")
    fun top_10_expense(): List<ExpenseItem>
    @Query("SELECT * FROM expenseitem WHERE is_expense is true ORDER BY cost asc limit 10")
    fun top_10_income(): List<ExpenseItem>
    @Query("SELECT year, month, sum(cost) as totalsum FROM expenseitem WHERE is_expense is false GROUP BY year, month ORDER BY totalsum desc limit 10")
    fun top_10_most_expensive_month(): List<ExpenseItem>
    @Query("SELECT year, month, sum(cost) as totalsum FROM expenseitem WHERE is_expense is false GROUP BY year, month ORDER BY totalsum asc limit 10;")
    fun top_10_least_expensive_month(): List<ExpenseItem>
    @Query("SELECT category, sum(cost) as totalsum FROM expenseitem GROUP BY category ORDER BY totalsum desc limit 10;")
    fun top_10_most_expensive_category(): List<ExpenseItem>
    @Query("SELECT category, sum(cost) as totalsum FROM expenseitem WHERE is_expense is false GROUP BY category ORDER BY totalsum asc limit 10;")
    fun top_10_least_expensive_category(): List<ExpenseItem>
    @Query("SELECT year, month,sum(case when cost >= 0 then cost end) as spending,sum(case when cost < 0 then cost end) as income,sum(cost) as balance FROM expenseitem GROUP BY year, month ORDER BY year, month")
    fun monthly_expense_income_balance(): List<ExpenseItem>
    @Query("SELECT category, min(cost) as mincost, max(cost) as maxcost, avg(cost)  as avgcost FROM expenseitem GROUP BY category ORDER BY category asc")
    fun category_min_max_avg(): List<ExpenseItem>
    /*@Query("""
        SELECT year, month, spending, income, 
               SUM(balance) OVER (ORDER BY year, month) AS savings
        FROM (
            SELECT year, month,
                   SUM(CASE WHEN cost >= 0 THEN cost END) AS spending,
                   SUM(CASE WHEN cost < 0 THEN cost END) AS income,
                   SUM(cost) AS balance
            FROM expenses
            GROUP BY year, month
            ORDER BY year, month
        ) AS tmp
    """)
    fun monthly_expense_income_savings(): List<ExpenseItem>*/
    /*@Query("WITH MonthlyTotals AS (SELECT year,month,category,SUM(cost) AS totalsum FROM expenseitem GROUP BY year, month, category ORDER BY year, month, category)SELECT year,month,category,totalsum,totalsum - LAG(totalsum) OVER (PARTITION BY category ORDER BY year, month) AS difference,CASEWHEN LAG(totalsum) OVER (PARTITION BY category ORDER BY year, month) IS NOT NULL THENROUND(((totalsum - LAG(totalsum) OVER (PARTITION BY category ORDER BY year, month))/ LAG(totalsum) OVER (PARTITION BY category ORDER BY year, month)) * 100, 1)ELSE NULLEND AS percentage_differenceFROM MonthlyTotals;")
    fun monthly_category_totalcost_differenece_absolute_difference_percent(): List<ExpenseItem>*/
    @Query("SELECT year, month, category, SUM(cost) as totalsum FROM expenseitem GROUP BY year, month, category ORDER BY category, year, month;")
    fun cat_by_month(): List<ExpenseItem>
}