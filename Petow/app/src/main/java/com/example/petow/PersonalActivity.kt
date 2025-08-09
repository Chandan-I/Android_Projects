package com.example.petow

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase
class PersonalActivity : AppCompatActivity() {
    private lateinit var database: FirebaseDatabase
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var editor:SharedPreferences.Editor
    var phoneNumber =""
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_personal)
        database = FirebaseDatabase.getInstance()
        phoneNumber = intent.getStringExtra("phone").toString()
        val fullName = findViewById<EditText>(R.id.fullname)
        val age = findViewById<EditText>(R.id.age)
        val phone = findViewById<EditText>(R.id.phone)
        val password = findViewById<EditText>(R.id.password)
        val confirmPassword = findViewById<EditText>(R.id.cpassword)
        val submitButton = findViewById<Button>(R.id.btnSubmit)
        sharedPreferences = this.getSharedPreferences("Login", Context.MODE_PRIVATE)
        editor = sharedPreferences.edit()
        phone.setText(phoneNumber)
        phone.isEnabled=false
        phone.isFocusableInTouchMode = true
        submitButton.setOnClickListener {
            val name = fullName.text.toString().trim()
            val userAge = age.text.toString().trim()
            val userPhone = phone.text.toString().trim()
            val userPassword = password.text.toString().trim()
            val userConfirmPassword = confirmPassword.text.toString().trim()
            if (name.isEmpty() || userAge.isEmpty() || userPhone.isEmpty() || userPassword.isEmpty() || userConfirmPassword.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (userPassword != userConfirmPassword) {
                Toast.makeText(this, "Passwords do not match", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val userDetails = PersonalDetails(name, userAge, userPhone, userPassword)
            saveItemToFirebase(userPhone, userDetails)
        }
    }
    private fun saveItemToFirebase(userId: String, item: PersonalDetails) {
       val itemsRef = database.reference.child("Petow").child(userId).child("PersonalDetail")
        val newItemRef = itemsRef.push()
        newItemRef.setValue(item).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                var intent= Intent(this@PersonalActivity,HomeActivity::class.java)
                editor.putString("userId", item.phone)
                editor.putString("userPassword", item.password)
                editor.putString("userName", item.fullName)
                editor.apply()
                Toast.makeText(this, "Data Save successfully ", Toast.LENGTH_SHORT).show()
                startActivity(intent)
                finish()
           } else {
                Toast.makeText(this, "Failed to add item", Toast.LENGTH_SHORT).show()
            }
        }
    }
}