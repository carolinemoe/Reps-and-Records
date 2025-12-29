package edu.iu.luddy.capstonec323

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AlertDialog



class HistoryActivity : AppCompatActivity() {

    private var recyclerView: RecyclerView? = null
    private var workouts: List<Map<String, Any>> = emptyList()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_history)


        recyclerView = findViewById(R.id.recyclerWorkouts)
        recyclerView?.layoutManager = LinearLayoutManager(this)

        loadWorkouts()

    }


    private fun loadWorkouts(){
        FirebaseManager.getWorkouts(
            onSuccess = { list ->
                workouts = list
                recyclerView?.adapter = WorkoutAdapter(workouts) { workoutId ->
                    showDeleteConfirmDialog(workoutId)
                }
            },
            onFailure = { e ->
                Toast.makeText(this, "Load failed: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        )
    }

    private fun showDeleteConfirmDialog(workoutId: String){
        AlertDialog.Builder(this)
            .setTitle("Delete Workout")
            .setMessage("Are you sure you want to delete this workout?")
            .setPositiveButton("Delete") { _, _ ->
                FirebaseManager.deleteWorkout(
                    workoutId = workoutId,
                    onSuccess = {
                        showSnackbar("Workout deleted successfully")
                        loadWorkouts()
                    },
                    onFailure = { e ->
                        Toast.makeText(this, "Delete failed: ${e.message}", Toast.LENGTH_SHORT).show()
                    }
                )
            }
            .setNegativeButton("Cancel", null)
            .show()
    }


    private fun showSnackbar(message: String){
        val view = findViewById<android.view.View>(android.R.id.content)
        Snackbar.make(view, message, Snackbar.LENGTH_LONG).show()

    }

}