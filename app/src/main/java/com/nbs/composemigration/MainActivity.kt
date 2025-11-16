package com.nbs.composemigration

import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.recyclerview.widget.LinearLayoutManager
import com.nbs.composemigration.databinding.ActivityMainBinding
import com.nbs.composemigration.model.topScorers
import com.nbs.composemigration.ui.adapter.TopScorerAdapter
import com.nbs.composemigration.ui.adapter.VerticalSpaceItemDecoration
import com.nbs.composemigration.ui.detail.DetailActivity

class MainActivity : ComponentActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
        )
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, 0)
            binding.rvScorer.updatePadding(bottom = systemBars.bottom)
            insets
        }

        binding.rvScorer.layoutManager = LinearLayoutManager(this)
        val adapter = TopScorerAdapter {
            startActivity(
                Intent(this, DetailActivity::class.java)
                    .putExtra(DetailActivity.EXTRA_SCORER_ID, it)
            )
        }
        binding.rvScorer.adapter = adapter

        val spacingInDp = 8
        val spacingInPixels = (spacingInDp * resources.displayMetrics.density + 0.5f).toInt()

        binding.rvScorer.addItemDecoration(VerticalSpaceItemDecoration(spacingInPixels))

        adapter.submitList(topScorers)
    }
}