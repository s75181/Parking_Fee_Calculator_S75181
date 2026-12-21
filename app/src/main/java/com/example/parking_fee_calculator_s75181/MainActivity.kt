package com.example.parking_fee_calculator_s75181

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.util.Log
import androidx.activity.viewModels
import com.example.parking_fee_calculator_s75181.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // TODO 1
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // TODO 9
        Log.d("LC_Main", "onCreate")
        showCount()
        binding.btnCalculate.setOnClickListener {
            onCalculate()
        }
    }

    // TODO 2
    private fun onCalculate() {
        val plate = binding.editPlate.text.toString().trim()

        if (plate.isEmpty()) {
            binding.textError.text = "Please enter plate number."
            return
        }

        // TODO 3
        val hours = binding.editHours.text.toString().toIntOrNull()
        if (hours == null || hours !in 1..24) {
            binding.textError.text = "Hours must be 1 to 24."
            return
        }

        // TODO 4
        val upperPlate = plate.uppercase()
        val isCar = binding.radioCar.isChecked
        val vehicle = if (isCar) "Car" else "Motorcycle"
        val fee = calculateFee(hours, isCar)
        binding.textError.text = ""

        // TODO 5
        viewModel.count += 1
        showCount()

        // TODO 6
        val intent = Intent(this, ResultActivity::class.java).apply {
            putExtra("plate", upperPlate)
            putExtra("vehicle", vehicle)
            putExtra("hours", hours)
            putExtra("fee", fee)
        }
        startActivity(intent)
    }

    private fun showCount() {
        // TODO 7
        binding.textCount.text = "Calculations today: ${viewModel.count}"
    }

    private fun calculateFee(hours: Int, isCar: Boolean): Double {
        //TODO 8
        val rate = if (isCar) 2.0
            else 1.0
        val cap = if (isCar) 10.0
            else 5.0

        return minOf(hours * rate, cap)
    }

    // TODO 9
    override fun onStart() {
        super.onStart()
        Log.d("LC_Main", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("LC_Main", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("LC_Main", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("LC_Main", "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("LC_Main", "onDestroy")
    }
}
