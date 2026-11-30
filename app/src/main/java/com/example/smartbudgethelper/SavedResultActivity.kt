package com.example.smartbudgethelper

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SavedResultActivity : AppCompatActivity() {

    private lateinit var tvBalance: TextView
    private lateinit var tvStatus: TextView
    private lateinit var tvRecommendation: TextView
    private lateinit var tvHistory: TextView

    private lateinit var btnHomeTab: Button
    private lateinit var btnHistoryTab: Button
    private lateinit var btnAboutTab: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_saved_result)

        initViews()
        setupButtons()

        loadLatestResult()
    }

    private fun initViews() {

        tvBalance =
            findViewById(R.id.tvBalance)

        tvStatus =
            findViewById(R.id.tvStatus)

        tvRecommendation =
            findViewById(R.id.tvRecommendation)

        tvHistory =
            findViewById(R.id.tvHistory)

        btnHomeTab =
            findViewById(R.id.btnHomeTab)

        btnHistoryTab =
            findViewById(R.id.btnHistoryTab)

        btnAboutTab =
            findViewById(R.id.btnAboutTab)
    }

    private fun setupButtons() {

        btnHomeTab.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            startActivity(intent)
            finish()
        }

        btnHistoryTab.setOnClickListener {
            Toast.makeText(this, "You are already on History", Toast.LENGTH_SHORT).show()
        }

        btnAboutTab.setOnClickListener {
            startActivity(Intent(this, AboutActivity::class.java))
            finish()
        }
    }

    private fun loadLatestResult() {

        val sp =
            getSharedPreferences(
                "BudgetData",
                MODE_PRIVATE
            )

        val balance =
            sp.getString(
                "balance",
                "No Data"
            )

        val status =
            sp.getString(
                "status",
                "No Data"
            )

        val recommendation =
            sp.getString(
                "recommendation",
                "No Data"
            )

        val history1 =
            sp.getString(
                "history1",
                "No History"
            )

        val history2 =
            sp.getString(
                "history2",
                "No History"
            )

        val history3 =
            sp.getString(
                "history3",
                "No History"
            )

        tvBalance.text =
            "Balance : RM $balance"

        tvStatus.text =
            "Status : $status"

        when (status) {

            "Critical" -> {

                tvStatus.setTextColor(
                    getColor(
                        android.R.color.holo_red_dark
                    )
                )
            }

            "Moderate" -> {

                tvStatus.setTextColor(
                    getColor(
                        android.R.color.holo_orange_dark
                    )
                )
            }

            "Good" -> {

                tvStatus.setTextColor(
                    getColor(
                        android.R.color.holo_green_dark
                    )
                )
            }
        }

        tvRecommendation.text =
            "Recommendation : $recommendation"

        tvHistory.text =
            """
            Latest Calculations
            
            1️⃣ $history1
            
            2️⃣ $history2
            
            3️⃣ $history3
            """
                .trimIndent()
    }

    override fun onResume() {
        super.onResume()

        loadLatestResult()
    }
}
