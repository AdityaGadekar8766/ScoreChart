package com.example.scorechart

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.scorechart.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.btnAddRun.setOnClickListener {
            val runText = binding.etRuns.text.toString()
            if (runText.isNotEmpty()) {
                val run = runText.toInt()


                binding.lineChart.runsPerOver.add(run)
                binding.lineChart.invalidate()

                binding.etRuns.text.clear()
            }
        }
    }
}
