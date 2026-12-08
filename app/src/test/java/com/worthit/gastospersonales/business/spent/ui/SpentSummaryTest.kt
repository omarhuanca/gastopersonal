package com.worthit.gastospersonales.business.spent.ui

import com.worthit.gastospersonales.business.category.domain.Category
import com.worthit.gastospersonales.business.coin.domain.Coin
import com.worthit.gastospersonales.business.spent.domain.Spent
import org.junit.Assert
import org.junit.Test
import java.time.LocalDate

class SpentSummaryTest {

    private fun spent(date: LocalDate, amount: Double, coin: String, category: String) =
        Spent("x", date, amount, Coin(coin), Category(category))

    @Test
    fun noSpentsHasNoSummary() {
        Assert.assertTrue(summaryRows(emptyList()).isEmpty())
    }

    @Test
    fun oneRowPerCategoryWithItsTotal() {
        val rows = summaryRows(
            listOf(
                spent(LocalDate.of(2026, 10, 1), 35.0, "BOB", "Comida"),
                spent(LocalDate.of(2026, 10, 2), 60.0, "BOB", "Comida"),
                spent(LocalDate.of(2026, 10, 3), 6.0, "BOB", "Transporte")
            )
        )
        Assert.assertEquals(
            listOf(SummaryRow("Comida", "95 BOB"), SummaryRow("Transporte", "6 BOB")),
            rows
        )
    }

    @Test
    fun aCategoryWithTwoCoinsShowsOneLinePerCoin() {
        val row = summaryRows(
            listOf(
                spent(LocalDate.of(2026, 10, 1), 120.0, "BOB", "Hogar"),
                spent(LocalDate.of(2026, 10, 2), 240.0, "BOB", "Hogar"),
                spent(LocalDate.of(2026, 10, 3), 18.0, "USD", "Hogar")
            )
        ).single()
        Assert.assertEquals("Hogar", row.category)
        Assert.assertEquals("360 BOB\n18 USD", row.totals)
    }

    // It adds up every record, whatever its date: there is no range on the main screen.
    @Test
    fun addsUpRecordsOfAnyDate() {
        val row = summaryRows(
            listOf(
                spent(LocalDate.of(2020, 1, 1), 10.0, "BOB", "General"),
                spent(LocalDate.of(2026, 12, 31), 5.5, "BOB", "General")
            )
        ).single()
        Assert.assertEquals("15.5 BOB", row.totals)
    }

    @Test
    fun categoriesDifferingOnlyInCaseAreOneRow() {
        val rows = summaryRows(
            listOf(
                spent(LocalDate.of(2026, 10, 1), 1.0, "BOB", "Comida"),
                spent(LocalDate.of(2026, 10, 2), 2.0, "BOB", "comida")
            )
        )
        Assert.assertEquals(1, rows.size)
        Assert.assertEquals("3 BOB", rows.single().totals)
    }

    @Test
    fun rowsAreSortedByCategory() {
        val rows = summaryRows(
            listOf(
                spent(LocalDate.of(2026, 10, 1), 1.0, "BOB", "Salud"),
                spent(LocalDate.of(2026, 10, 1), 1.0, "BOB", "Comida"),
                spent(LocalDate.of(2026, 10, 1), 1.0, "BOB", "Hogar")
            )
        )
        Assert.assertEquals(listOf("Comida", "Hogar", "Salud"), rows.map { it.category })
    }
}
