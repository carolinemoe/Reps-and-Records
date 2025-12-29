package edu.iu.luddy.capstonec323


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    private lateinit var auth: FirebaseAuth


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        auth = FirebaseAuth.getInstance()

        //Create these variable in XML
        val emailET = findViewById<EditText>(R.id.emailET)
        val passwordET = findViewById<EditText>(R.id.passwordET)
        val loginBTN = findViewById<Button>(R.id.loginBTN)
        val registerBTN = findViewById<Button>(R.id.registerBTN)

        loginBTN.setOnClickListener {
            val email = emailET.text.toString().trim()
            val password = passwordET.text.toString()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        startActivity(Intent(this, MainActivity::class.java))
                        finish()
                    } else {
                        Toast.makeText(this, "Login failed", Toast.LENGTH_SHORT).show()
                    }
                }
        }

        registerBTN.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }



    }

    override fun onStart() {
        super.onStart()
        val currentUser = auth.currentUser
        if (auth.currentUser != null) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()

        }
    }
}