package com.example.smartbudgethelper

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etAllowance: EditText
    private lateinit var etRent: EditText
    private lateinit var etFood: EditText

    private lateinit var tvBalance: TextView
    private lateinit var tvStatus: TextView
    private lateinit var tvRecommendation: TextView

    private lateinit var btnHomeTab: Button
    private lateinit var btnHistoryTab: Button
    private lateinit var btnAboutTab: Button

    private lateinit var btnCalculate: Button
    private lateinit var btnClear: Button
    private lateinit var btnShare: Button

    private var shareText = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupButtons()
    }

    private fun initViews() {

        etAllowance = findViewById(R.id.etAllowance)
        etRent = findViewById(R.id.etRent)
        etFood = findViewById(R.id.etFood)

        tvBalance = findViewById(R.id.tvBalance)
        tvStatus = findViewById(R.id.tvStatus)
        tvRecommendation = findViewById(R.id.tvRecommendation)

        btnHomeTab = findViewById(R.id.btnHomeTab)
        btnHistoryTab = findViewById(R.id.btnHistoryTab)
        btnAboutTab = findViewById(R.id.btnAboutTab)

        btnCalculate = findViewById(R.id.btnCalculate)
        btnClear = findViewById(R.id.btnClear)
        btnShare = findViewById(R.id.btnShare)
    }

    private fun setupButtons() {

        btnCalculate.setOnClickListener {
            calculateBudget()
        }

        btnHomeTab.setOnClickListener {
            Toast.makeText(
                this,
                "You are already on Home",
                Toast.LENGTH_SHORT
            ).show()
        }

        btnHistoryTab.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    SavedResultActivity::class.java
                )
            )
        }

        btnAboutTab.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    AboutActivity::class.java
                )
            )
        }

        btnClear.setOnClickListener {

            AlertDialog.Builder(this)
                .setTitle("Clear Data")
                .setMessage("Are you sure you want to clear all inputs?")
                .setPositiveButton("Yes") { _, _ ->

                    etAllowance.text.clear()
                    etRent.text.clear()
                    etFood.text.clear()

                    tvBalance.text =
                        "Balance : RM 0.00"

                    tvStatus.text =
                        "Status : -"

                    tvRecommendation.text =
                        "Recommendation : -"
                }
                .setNegativeButton("No", null)
                .show()
        }

        btnShare.setOnClickListener {

            if (shareText.isEmpty()) {

                Toast.makeText(
                    this,
                    "Please calculate your budget first",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val shareIntent =
                Intent(Intent.ACTION_SEND)

            shareIntent.type = "text/plain"

            shareIntent.putExtra(
                Intent.EXTRA_SUBJECT,
                "Budget Result"
            )

            shareIntent.putExtra(
                Intent.EXTRA_TEXT,
                shareText
            )

            startActivity(
                Intent.createChooser(
                    shareIntent,
                    "Share Result Via"
                )
            )
        }
    }

    private fun calculateBudget() {

        val allowanceText = etAllowance.text.toString().trim()
        val rentText = etRent.text.toString().trim()
        val foodText = etFood.text.toString().trim()

        etAllowance.error = null
        etRent.error = null
        etFood.error = null

        if (allowanceText.isEmpty()) {
            etAllowance.error = "Please enter monthly allowance"
            etAllowance.requestFocus()
            return
        }

        if (rentText.isEmpty()) {
            etRent.error = "Please enter rent amount"
            etRent.requestFocus()
            return
        }

        if (foodText.isEmpty()) {
            etFood.error = "Please enter food expenses"
            etFood.requestFocus()
            return
        }

        val allowance = allowanceText.toDoubleOrNull()
        val rent = rentText.toDoubleOrNull()
        val food = foodText.toDoubleOrNull()

        if (allowance == null) {
            etAllowance.error = "Invalid allowance amount"
            etAllowance.requestFocus()
            return
        }

        if (rent == null) {
            etRent.error = "Invalid rent amount"
            etRent.requestFocus()
            return
        }

        if (food == null) {
            etFood.error = "Invalid food expenses amount"
            etFood.requestFocus()
            return
        }

        val balance = allowance - rent - food

        val status: String
        val recommendation: String

        when {
            balance < 100 -> {
                status = "Critical"
                recommendation = "Reduce spending immediately"
            }

            balance <= 300 -> {
                status = "Moderate"
                recommendation = "Control your expenses"
            }

            else -> {
                status = "Good"
                recommendation = "Save extra money every month"
            }
        }

        tvBalance.text =
            "Balance : RM %.2f".format(balance)

        tvStatus.text =
            "Status : $status"

        when (status) {

            "Critical" -> {
                tvStatus.setTextColor(
                    getColor(android.R.color.holo_red_dark)
                )
            }

            "Moderate" -> {
                tvStatus.setTextColor(
                    getColor(android.R.color.holo_orange_dark)
                )
            }

            "Good" -> {
                tvStatus.setTextColor(
                    getColor(android.R.color.holo_green_dark)
                )
            }
        }

        tvRecommendation.text =
            "Recommendation : $recommendation"

        val sp =
            getSharedPreferences(
                "BudgetData",
                MODE_PRIVATE
            )

        val history1 =
            sp.getString("history1", "")

        val history2 =
            sp.getString("history2", "")

        val newHistory =
            "Balance RM %.2f | %s"
                .format(balance, status)

        sp.edit()
            .putString("history3", history2)
            .putString("history2", history1)
            .putString("history1", newHistory)
            .putString("balance", "%.2f".format(balance))
            .putString("status", status)
            .putString("recommendation", recommendation)
            .apply()

        shareText =
            """
        SMART BUDGET HELPER

        Monthly Budget Summary

        Balance : RM %.2f

        Status : %s

        Recommendation :
        %s
        """.trimIndent().format(
                balance,
                status,
                recommendation
            )

        Toast.makeText(
            this,
            "Result Saved Successfully",
            Toast.LENGTH_SHORT
        ).show()
    }
}