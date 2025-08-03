package com.devzone.workoutapp

import android.app.Dialog
import android.icu.text.SimpleDateFormat
import android.icu.util.Calendar
import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.devzone.workoutapp.databinding.ActivityFinishBinding
import com.devzone.workoutapp.databinding.ExpressionDialogBinding
import kotlinx.coroutines.launch
import java.util.Locale


class FinishActivity : AppCompatActivity() {
    private var binding: ActivityFinishBinding? = null
    private var rate: String = ""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityFinishBinding.inflate(layoutInflater)
        setContentView(binding?.root)

        setSupportActionBar(binding?.toolbarFinishActivity)

        if (supportActionBar != null) {
            supportActionBar?.setDisplayHomeAsUpEnabled(true)
        }
        binding?.toolbarFinishActivity?.setNavigationOnClickListener {
            onBackPressed()
        }

        binding?.btnFinish?.setOnClickListener {
            finish()
        }

        customDialogForRating()

    }

    private fun customDialogForRating() {
        val customDialog = Dialog(this)
        val dialogBinding = ExpressionDialogBinding.inflate(layoutInflater)
        customDialog.setContentView(dialogBinding.root)
        customDialog.setCanceledOnTouchOutside(false)

        val dao = (application as WorkOutApp).db.historyDao()

        val onClick: (String) -> Unit = { selectedRating ->
            rate = selectedRating
            addDateToDB(dao, rate)
            customDialog.dismiss()
        }

        dialogBinding.rating1.setOnClickListener { onClick("Poor") }
        dialogBinding.rating2.setOnClickListener { onClick("Fair") }
        dialogBinding.rating3.setOnClickListener { onClick("Good") }
        dialogBinding.rating4.setOnClickListener { onClick("Very Good") }
        dialogBinding.rating5.setOnClickListener { onClick("Excellent") }

        customDialog.show()
    }


    private fun addDateToDB(historyDao: HistoryDao, rating: String) {

        val c = Calendar.getInstance()
        val dateTime = c.time
        Log.e("Date : ", "" + dateTime)

        val sdf = SimpleDateFormat("dd MMM yyyy HH:mm:ss", Locale.getDefault())
        val date = sdf.format(dateTime)
        Log.e("Formatted Date : ", "" + date)

        lifecycleScope.launch {
            historyDao.insert(HistoryEntity(date, rating))
        }
    }
}