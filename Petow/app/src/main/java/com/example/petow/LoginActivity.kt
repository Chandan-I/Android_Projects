package com.example.petow

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.petow.admin.AdminBookingActivity
import com.google.firebase.database.*

class LoginActivity : AppCompatActivity() {

    private lateinit var database: DatabaseReference
    private lateinit var editTextPhone: EditText
    private lateinit var editTextPassword: EditText
    private lateinit var buttonLogin: Button
    private lateinit var buttonSignIn: TextView
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var editor: SharedPreferences.Editor
     private  lateinit var name:String
    private var phone: String = ""
    private var password: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        editTextPhone = findViewById(R.id.username)
        editTextPassword = findViewById(R.id.password)
        buttonLogin = findViewById(R.id.btn_login)
        buttonSignIn = findViewById(R.id.sign)

        database = FirebaseDatabase.getInstance().getReference("Petow")
        sharedPreferences = this.getSharedPreferences("Login", Context.MODE_PRIVATE)
        editor = sharedPreferences.edit()

        buttonLogin.setOnClickListener {
            phone = editTextPhone.text.toString().trim()
            password = editTextPassword.text.toString().trim()

            if (phone.isNotEmpty() && password.isNotEmpty()) {
                if(phone=="Admin@Raj" && password=="Admin@123") {
                    startActivity(Intent(this@LoginActivity,AdminBookingActivity::class.java))
                }else{
                    validateLogin(phone, password)
                }
            } else {
                Toast.makeText(this, "Please enter both phone and password", Toast.LENGTH_SHORT).show()
            }
        }

        buttonSignIn.setOnClickListener {
            startActivity(Intent(this, OtpActivity::class.java))
        }
    }

    private fun validateLogin(phone: String, password: String) {
        database.child(phone).child("PersonalDetail")
            .addListenerForSingleValueEvent(object : ValueEventListener {
                override fun onDataChange(snapshot: DataSnapshot) {
                    if (snapshot.exists()) {
                        for (child in snapshot.children) {
                            val dbPhone = child.child("phone").getValue(String::class.java)
                            val dbPassword = child.child("password").getValue(String::class.java)
                             name = child.child("fullName").getValue(String::class.java)!!

                            if (dbPhone == phone && dbPassword == password) {
                                Toast.makeText(
                                    this@LoginActivity,
                                    "Login Successful for $phone",
                                    Toast.LENGTH_SHORT
                                ).show()
                                navigateToHome()
                                return
                            }
                        }
                        Toast.makeText(this@LoginActivity, "Invalid phone or password", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(this@LoginActivity, "User not found", Toast.LENGTH_SHORT).show()
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    Log.e("LoginActivity", "Database Error: ${error.message}")
                    Toast.makeText(this@LoginActivity, "Error accessing database: ${error.message}", Toast.LENGTH_SHORT).show()
                }
            })
    }

    private fun navigateToHome() {
        try {
            val intent = Intent(this@LoginActivity, HomeActivity::class.java)

            editor.putString("userId", phone)
            editor.putString("userPassword", password)
            editor.putString("userName", name)
            editor.apply()

          /*  intent.putExtra("phone", phone)
            intent.putExtra("userPassword", password)
            intent.putExtra("name",name)
*/
            Log.d("LoginActivity", "Navigating to HomeActivity with phone: $phone : $password : $name")  // Debugging Log

            startActivity(intent)
            finish()
        } catch (e: Exception) {
            Log.e("LoginActivity", "Error launching HomeActivity: ${e.message}")
            Toast.makeText(this, "Error launching HomeActivity", Toast.LENGTH_SHORT).show()
        }
    }


    @SuppressLint("MissingSuperCall")
    override fun onBackPressed() {
        AlertDialog.Builder(this)
            .setTitle("Exit App")
            .setMessage("Are you sure you want to exit?")
            .setPositiveButton("Yes") { _, _ -> finishAffinity() }
            .setNegativeButton("No", null)
            .show()
    }
}
