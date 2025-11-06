package com.example.myuts

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class MainActivity : AppCompatActivity() {

    private lateinit var etFahrenheit: EditText
    private lateinit var etCelsius: EditText
    private lateinit var tvStatusTitle: TextView
    private lateinit var tvStatusDesc: TextView
    private lateinit var cardStatus: LinearLayout
    private lateinit var btnReset: Button
    private lateinit var btnInfo: ImageButton
    private lateinit var layoutInfo: LinearLayout

    private var isUpdating = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupListeners()
    }

    private fun initViews() {
        etFahrenheit = findViewById(R.id.etFahrenheit)
        etCelsius = findViewById(R.id.etCelsius)
        tvStatusTitle = findViewById(R.id.tvStatusTitle)
        tvStatusDesc = findViewById(R.id.tvStatusDesc)
        cardStatus = findViewById(R.id.cardStatus)
        btnReset = findViewById(R.id.btnReset)
        btnInfo = findViewById(R.id.btnInfo)
        layoutInfo = findViewById(R.id.layoutInfo)
    }

    private fun setupListeners() {
        etFahrenheit.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                if (!isUpdating) convertFahrenheitToCelsius(s.toString())
            }
        })

        etCelsius.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) {
                if (!isUpdating) convertCelsiusToFahrenheit(s.toString())
            }
        })

        btnReset.setOnClickListener {
            etFahrenheit.text.clear()
            etCelsius.text.clear()
            cardStatus.visibility = View.GONE
        }

        btnInfo.setOnClickListener {
            layoutInfo.visibility = if (layoutInfo.visibility == View.VISIBLE) View.GONE else View.VISIBLE
        }
    }

    private fun convertFahrenheitToCelsius(fahrenheitStr: String) {
        if (fahrenheitStr.isEmpty()) {
            isUpdating = true
            etCelsius.text.clear()
            isUpdating = false
            cardStatus.visibility = View.GONE
            return
        }

        try {
            val fahrenheit = fahrenheitStr.toDouble()
            val celsius = (fahrenheit - 32) * 5 / 9

            isUpdating = true
            etCelsius.setText(String.format("%.2f", celsius))
            isUpdating = false

            updateStorageStatus(fahrenheit)
        } catch (e: NumberFormatException) {
            cardStatus.visibility = View.GONE
        }
    }

    private fun convertCelsiusToFahrenheit(celsiusStr: String) {
        if (celsiusStr.isEmpty()) {
            isUpdating = true
            etFahrenheit.text.clear()
            isUpdating = false
            cardStatus.visibility = View.GONE
            return
        }

        try {
            val celsius = celsiusStr.toDouble()
            val fahrenheit = (celsius * 9 / 5) + 32

            isUpdating = true
            etFahrenheit.setText(String.format("%.2f", fahrenheit))
            isUpdating = false

            updateStorageStatus(fahrenheit)
        } catch (e: NumberFormatException) {
            cardStatus.visibility = View.GONE
        }
    }

    private fun updateStorageStatus(fahrenheit: Double) {
        cardStatus.visibility = View.VISIBLE

        when {
            fahrenheit < 32 -> {
                cardStatus.setBackgroundColor(ContextCompat.getColor(this, R.color.green_50))
                tvStatusTitle.text = "✓ Suhu Optimal untuk Es Krim"
                tvStatusTitle.setTextColor(ContextCompat.getColor(this, R.color.green_700))
                tvStatusDesc.text = "Produk es krim aman tersimpan pada suhu ini."
            }
            fahrenheit <= 50 -> {
                cardStatus.setBackgroundColor(ContextCompat.getColor(this, R.color.yellow_50))
                tvStatusTitle.text = "⚠ Suhu Mendekati Batas - Perlu Perhatian"
                tvStatusTitle.setTextColor(ContextCompat.getColor(this, R.color.yellow_700))
                tvStatusDesc.text = "Monitor suhu secara berkala untuk mencegah kerusakan."
            }
            else -> {
                cardStatus.setBackgroundColor(ContextCompat.getColor(this, R.color.red_50))
                tvStatusTitle.text = "⚠ Suhu Terlalu Tinggi - Risiko Kerusakan!"
                tvStatusTitle.setTextColor(ContextCompat.getColor(this, R.color.red_700))
                tvStatusDesc.text = "Produk berisiko mencair. Segera turunkan suhu!"
            }
        }
    }
}

