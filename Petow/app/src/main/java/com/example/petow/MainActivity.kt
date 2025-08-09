package com.example.petow

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase
class MainActivity : AppCompatActivity() {

    private lateinit var database: FirebaseDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        database = FirebaseDatabase.getInstance()

        val etName = findViewById<EditText>(R.id.etName)
        val etDescription = findViewById<EditText>(R.id.etDescription)
        val etPrice = findViewById<EditText>(R.id.etPrice)
        val btnAddItem = findViewById<Button>(R.id.btnAddItem)

        btnAddItem.setOnClickListener {
            val name = etName.text.toString()
            val description = etDescription.text.toString()
            val price = etPrice.text.toString().toDoubleOrNull()

            if (name.isNotEmpty() && description.isNotEmpty() && price != null) {
                val item = User(name, description, price)
                saveItemToFirebase("userId1", item)
            } else {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            }
        }
    }
    private fun saveItemToFirebase(userId: String, item: User) {
        val itemsRef = database.reference.child("users").child(userId).child("items")
        val newItemRef = itemsRef.push() // Generate a unique key for the item
        newItemRef.setValue(item).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                Toast.makeText(this, "Item added successfully", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Failed to add item", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
