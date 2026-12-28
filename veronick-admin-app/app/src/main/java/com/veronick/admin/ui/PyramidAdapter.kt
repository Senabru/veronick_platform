package com.veronick.admin.ui

import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.veronick.admin.R
import com.veronick.admin.data.PyramidNode
import java.util.Locale

class PyramidAdapter(private val onPay: (PyramidNode) -> Unit) : RecyclerView.Adapter<PyramidAdapter.VH>() {

    private data class Row(val node: PyramidNode, val depth: Int)

    private var roots: List<PyramidNode> = emptyList()
    private val expanded = mutableSetOf<String>()
    private var rows: List<Row> = emptyList()

    fun submit(newRoots: List<PyramidNode>) { /* withheld */ }

    fun setAllExpanded(open: Boolean) { /* withheld */ }

    private fun toggle(id: String) { /* withheld */ }

    private fun rebuild() { /* withheld */ }

    class VH(v: View) : RecyclerView.ViewHolder(v) {
        val row: View = v.findViewById(R.id.nodeRow)
        val indent: View = v.findViewById(R.id.indentSpace)
        val avatar: TextView = v.findViewById(R.id.avatarText)
        val name: TextView = v.findViewById(R.id.nameText)
        val info: TextView = v.findViewById(R.id.infoText)
        val status: TextView = v.findViewById(R.id.statusText)
        val badge: TextView = v.findViewById(R.id.unpaidBadge)
        val arrow: TextView = v.findViewById(R.id.arrowText)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = TODO("withheld")

    override fun getItemCount() = TODO("withheld")

    override fun onBindViewHolder(h: VH, position: Int) { /* withheld */ }

    companion object {
        private val PALETTE = intArrayOf(
            0xFF5A0FB8.toInt(), 
            0xFF1E88E5.toInt(), 
            0xFF00897B.toInt(), 
            0xFFFB8C00.toInt(), 
            0xFFD81B60.toInt(), 
            0xFF2E7D32.toInt(), 
        )
    }
}
