package edu.iu.luddy.capstonec323

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore


object FirebaseManager {

    val auth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }

    val firestore: FirebaseFirestore by lazy { FirebaseFirestore.getInstance() }

    fun getCurrentUser(): String? {
        return auth.currentUser?.uid
    }

    fun addWorkout(workout: Map<String, Any>, onSuccess: () -> Unit, onFailure: (Exception) -> Unit) {
        val uid = getCurrentUser() ?: return
        firestore.collection("users").document(uid).collection("workouts").add(workout)
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { e -> onFailure(e) }

    }

    fun getWorkouts(onSuccess: (List<Map<String, Any>>) -> Unit, onFailure: (Exception) -> Unit) {
        val uid = getCurrentUser() ?: return
        firestore.collection("users").document(uid).collection("workouts").get()
            .addOnSuccessListener { snapshot ->
                val list = snapshot.documents.map { doc ->
                    val map = (doc.data ?: emptyMap<String, Any>()).toMutableMap()
                    map["id"] = doc.id
                    map
                }
                onSuccess(list)
            }
            .addOnFailureListener { onFailure(it) }
    }

    fun deleteWorkout(workoutId: String, onSuccess: () -> Unit, onFailure: (Exception) -> Unit) {
        val uid = getCurrentUser() ?: return
        firestore.collection("users").document(uid).collection("workouts").document(workoutId)
            .delete()
            .addOnSuccessListener { onSuccess() }
            .addOnFailureListener { e -> onFailure(e) }
    }
}
