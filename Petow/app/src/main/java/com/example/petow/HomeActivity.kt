package com.example.petow

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import com.example.petow.petrol.PetrolActivity
import com.example.petow.repair.RepairActivity
import com.example.petow.towing.TowingActivity
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

class HomeActivity : AppCompatActivity() {
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var editor: SharedPreferences.Editor
    private lateinit var database: DatabaseReference
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        sharedPreferences= this.getSharedPreferences("Login", Context.MODE_PRIVATE)
        editor =  sharedPreferences.edit()

        val id = sharedPreferences.getString("userId","")
        val password = sharedPreferences.getString("userPassword","")
        val name = sharedPreferences.getString("userName","")

        val cardPetrol = findViewById<CardView>(R.id.cardPetrol)
        val cardRepair = findViewById<CardView>(R.id.cardRepair)
        val cardTowing = findViewById<CardView>(R.id.cardTowing)
        val cardFireBrigade = findViewById<CardView>(R.id.cardFireBrigade)
        val logout = findViewById<Button>(R.id.btnLogout)
        val histroy = findViewById<Button>(R.id.btnHistory)
        val delete = findViewById<Button>(R.id.btnDeleteAccount)

        val welcome = findViewById<TextView>(R.id.welcome)

        welcome.text="Welcome "+name

        cardPetrol.setOnClickListener { startActivity(Intent(this@HomeActivity, PetrolActivity::class.java))
        }
        cardRepair.setOnClickListener { startActivity(Intent(this@HomeActivity, RepairActivity::class.java))
        }
        cardTowing.setOnClickListener { startActivity(Intent(this@HomeActivity, TowingActivity::class.java))
        }

        cardFireBrigade.setOnClickListener {
        }

        logout.setOnClickListener{
            editor.clear()
            editor.apply()
            startActivity(Intent(this,LoginActivity::class.java))
        }

        histroy.setOnClickListener{
startActivity(Intent(this@HomeActivity,HistroyActivity::class.java))
        }


        delete.setOnClickListener{

            AlertDialog.Builder(this)
                .setTitle("Delete Account")
                .setMessage("Are you sure you want to delete your account? This action cannot be undone.")
                .setPositiveButton("Yes") { _, _ ->
                    if (id != null) {
                        if (id.isNotEmpty()) {
                            database = FirebaseDatabase.getInstance().getReference("Petow")

                            database.child(id).removeValue().addOnSuccessListener {

                                editor.clear()
                                editor.apply()

                                val intent = Intent(this@HomeActivity, LoginActivity::class.java)
                                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                                startActivity(intent)

                            }.addOnFailureListener {
                                Toast.makeText(this, "Error deleting account. Please try again.", Toast.LENGTH_LONG).show()
                            }
                        }
                    }
                }
                .setNegativeButton("No", null)
                .show()
        }
        }


}

