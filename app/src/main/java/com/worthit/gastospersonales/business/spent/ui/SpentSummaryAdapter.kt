package com.worthit.gastospersonales.business.spent.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.worthit.gastospersonales.databinding.ItemSpentSummaryBinding
import com.worthit.gastospersonales.databinding.ItemSummaryRowBinding

// The content of the single summary card.
data class SummaryCard(val rows: List<SummaryRow>)

// A single card at the top of the list. It is added to the list when there are records and
// removed when there are none.
class SpentSummaryAdapter : ListAdapter<SummaryCard, SpentSummaryAdapter.ViewHolder>(Diff) {

    fun submitSummary(rows: List<SummaryRow>) =
        submitList(if (rows.isEmpty()) emptyList() else listOf(SummaryCard(rows)))

    class ViewHolder(val binding: ItemSpentSummaryBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) =
        ViewHolder(ItemSpentSummaryBinding.inflate(LayoutInflater.from(parent.context), parent, false))

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val container = holder.binding.containerRows
        container.removeAllViews()
        val inflater = LayoutInflater.from(container.context)
        getItem(position).rows.forEach { row ->
            val rowBinding = ItemSummaryRowBinding.inflate(inflater, container, false)
            rowBinding.textRowCategory.text = row.category
            rowBinding.textRowTotals.text = row.totals
            container.addView(rowBinding.root)
        }
    }

    private object Diff : DiffUtil.ItemCallback<SummaryCard>() {
        // There is only ever one card, so it is the same item and only its content changes.
        override fun areItemsTheSame(old: SummaryCard, new: SummaryCard) = true
        override fun areContentsTheSame(old: SummaryCard, new: SummaryCard) = old == new
    }
}
