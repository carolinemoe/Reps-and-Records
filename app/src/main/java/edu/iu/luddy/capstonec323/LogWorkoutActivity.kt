package edu.iu.luddy.capstonec323

import android.app.Activity
import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class LogWorkoutActivity : AppCompatActivity() {

    private var workoutType: String = ""
    private var duration: Int = 0
    private var selectedDateMillis: Long = System.currentTimeMillis()



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_log_workout)

        val spinnerWorkoutType = findViewById<Spinner>(R.id.spinnerWorkoutType)
        val etDuration = findViewById<EditText>(R.id.etDuration)
        val btnPickDate = findViewById<Button>(R.id.btnPickDate)
        val btnSaveWorkout = findViewById<Button>(R.id.btnSaveWorkout)

        val workoutTypes = listOf("Run", "Bike", "Lift", "Walk", "Swim")

        //AI HELP
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, workoutTypes)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerWorkoutType.adapter = adapter

        if (savedInstanceState != null) {
            workoutType = savedInstanceState.getString("workoutType", "")
            duration = savedInstanceState.getInt("duration", 0)
            selectedDateMillis = savedInstanceState.getLong("selectedDateMillis", 0)
        }

        if (workoutType.isNotEmpty()) {
            val selectedIndex = workoutTypes.indexOf(workoutType)
            if (selectedIndex >= 0) {
                spinnerWorkoutType.setSelection(selectedIndex)
            }
        }
        if (duration > 0) {
            etDuration.setText(duration.toString())
        }

        btnPickDate.setOnClickListener {
            val type = spinnerWorkoutType.selectedItem.toString() ?: ""
            val dur = etDuration.text.toString().toIntOrNull() ?: 0

            if (type.isEmpty() || duration <= 0) {
                Toast.makeText(
                    this,
                    "Please select a workout type and enter a duration",
                    Toast.LENGTH_SHORT
                ).show()
            }

            workoutType = type
            duration = dur

            PreferenceManager.saveLastWorkout(this, workoutType, duration)

            val workout = mapOf(
                "type" to workoutType,
                "duration" to duration,
                "date" to selectedDateMillis,
                "createdAt" to System.currentTimeMillis()
            )

            FirebaseManager.addWorkout(
                workout = workout,
                onSuccess = {
                    Toast.makeText(this, "Workout saved successfully", Toast.LENGTH_SHORT).show()
                    val result = Intent().apply {
                        putExtra("workoutType", workoutType)
                        putExtra("duration", duration)
                        putExtra("selectedDateMillis", selectedDateMillis)
                    }
                    setResult(Activity.RESULT_OK, result)
                    finish()
                },
                onFailure = { e ->
                    Toast.makeText(this, "Failed to save workout: ${e.message}", Toast.LENGTH_SHORT)
                        .show()
                }

            )
        }

    }

    private fun showDatePickerDialog() {
        val calendar = Calendar.getInstance().apply { timeInMillis = selectedDateMillis }
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        DatePickerDialog(this, { _, year, month, dayOfMonth ->
            val picked = Calendar.getInstance().apply {
                set(Calendar.YEAR, year)
                set(Calendar.MONTH, month)
                set(Calendar.DAY_OF_MONTH, dayOfMonth)
                set(Calendar.HOUR_OF_DAY, 0)
                set(Calendar.MINUTE, 0)
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }
            selectedDateMillis = picked.timeInMillis
            Toast.makeText(this, "Date Selected", Toast.LENGTH_SHORT).show()
        }, year, month, day).show()


    }
    
    override fun onPause() {
        super.onPause()
        PreferenceManager.saveLastWorkout(this, workoutType, duration)

    }

    override fun onResume() {
        super.onResume()
        workoutType = PreferenceManager.getLastWorkout(this) ?: ""
        duration = PreferenceManager.getLastDuration(this)

    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("workoutType", workoutType)
        outState.putInt("duration", duration)
    }


}