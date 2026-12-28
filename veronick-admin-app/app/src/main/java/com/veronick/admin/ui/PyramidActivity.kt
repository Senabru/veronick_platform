package com.veronick.admin.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.veronick.admin.VeronickAdminApp
import com.veronick.admin.data.PyramidNode
import com.veronick.admin.databinding.ActivityPyramidBinding
import com.veronick.admin.network.AdminApiClient
import com.veronick.admin.util.PayMemberFlow
import kotlinx.coroutines.launch

class PyramidActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPyramidBinding
    private val session get() = TODO("withheld")
    private lateinit var adapter: PyramidAdapter
    private var allOpen = false

    override fun onCreate(savedInstanceState: Bundle?) { /* withheld */ }

    override fun onResume() { /* withheld */ }

    private fun count(nodes: List<PyramidNode>): Int = TODO("withheld")

    private fun load() { /* withheld */ }
}
