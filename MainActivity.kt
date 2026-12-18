package com.example.cleanphone
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.work.*
import java.util.concurrent.TimeUnit

class MainActivity : AppCompatActivity() {

    private lateinit var tvResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnClean = findViewById<Button>(R.id.btnClean)
        val btnCancel = findViewById<Button>(R.id.btnCancel)
        tvResult = findViewById(R.id.tvResult)

        btnClean.setOnClickListener {

            val constraints = Constraints.Builder()
                .setRequiresCharging(true)
                .setRequiresBatteryNotLow(true)
                .build()

            val request = OneTimeWorkRequestBuilder<CleanCacheWorker>()
                .setInputData(workDataOf("folder" to "images"))
                .setConstraints(constraints)
                .setInitialDelay(5, TimeUnit.SECONDS)
                .build()

            WorkManager.getInstance(this).enqueue(request)
        }

        btnCancel.setOnClickListener {

            WorkManager.getInstance(this).cancelAllWork()
        }
    }

    override fun onResume() {
        super.onResume()

        val prefs = getSharedPreferences("clean_prefs", 0)

        val result = prefs.getString("last_result", null)

        if (result == null) {
            tvResult.text = "Dernier nettoyage : aucun"
        } else {
            tvResult.text = "Dernier nettoyage : $result"
        }
    }
}