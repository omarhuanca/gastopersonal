package com.worthit.gastospersonales.business.spent.ui

import com.worthit.gastospersonales.business.spent.domain.Spent
import com.worthit.gastospersonales.business.spent.ui.report.groupByCategory

// One line of the main screen summary: a category and its totals, one line per coin
// (amounts in different coins are never added together).
data class SummaryRow(val category: String, val totals: String)

// Adds up every spent, whatever its date, by category and coin.
fun summaryRows(spents: List<Spent>): List<SummaryRow> =
    groupByCategory(spents).map { SummaryRow(it.category, it.totals.joinToString("\n")) }
