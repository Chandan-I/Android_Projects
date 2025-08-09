package com.example.tictacapplication

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    var flag = 0
    var count = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

    }

    fun check(view: View) {
        val btncurrent = view as Button

        count++
        if (btncurrent.text == ""){

            if (flag == 0) {
                btncurrent.text = "X"
                flag = 1
            } else {
                btncurrent.text = "O"
                flag = 0
            }
            val b1 = findViewById<Button>(R.id.btn1)
            val b2 = findViewById<Button>(R.id.btn2)
            val b3 = findViewById<Button>(R.id.btn3)
            val b4 = findViewById<Button>(R.id.btn4)
            val b5 = findViewById<Button>(R.id.btn5)
            val b6 = findViewById<Button>(R.id.btn6)
            val b7 = findViewById<Button>(R.id.btn7)
            val b8 = findViewById<Button>(R.id.btn8)
            val b9 = findViewById<Button>(R.id.btn9)

            if (b1.text == b2.text && b2.text == b3.text && b1.text.isNotEmpty()) {
                Toast.makeText(this@MainActivity, "Winner is " + b1.text, Toast.LENGTH_LONG).show()
                newGame()
            } else if (b4.text == b5.text && b5.text == b6.text && b4.text.isNotEmpty()) {
                Toast.makeText(this@MainActivity, "Winner is " + b4.text, Toast.LENGTH_LONG).show()
                newGame()
            } else if (b7.text == b8.text && b8.text == b9.text && b7.text.isNotEmpty()) {
                Toast.makeText(this@MainActivity, "Winner is " + b7.text, Toast.LENGTH_LONG).show()
                newGame()
            } else if (b1.text == b4.text && b4.text == b7.text && b1.text.isNotEmpty()) {
                Toast.makeText(this@MainActivity, "Winner is " + b1.text, Toast.LENGTH_LONG).show()
                newGame()
            } else if (b2.text == b5.text && b5.text == b8.text && b2.text.isNotEmpty()) {
                Toast.makeText(this@MainActivity, "Winner is " + b2.text, Toast.LENGTH_LONG).show()
                newGame()
            } else if (b3.text == b6.text && b6.text == b9.text && b3.text.isNotEmpty()) {
                Toast.makeText(this@MainActivity, "Winner is " + b3.text, Toast.LENGTH_LONG).show()
                newGame()
            } else if (b1.text == b5.text && b5.text == b9.text && b1.text.isNotEmpty()) {
                Toast.makeText(this@MainActivity, "Winner is " + b1.text, Toast.LENGTH_LONG).show()
                newGame()
            } else if (b3.text == b5.text && b5.text == b7.text && b3.text.isNotEmpty()) {
                Toast.makeText(this@MainActivity, "Winner is " + b3.text, Toast.LENGTH_LONG).show()
                newGame()
            } else if (count == 9) {
                Toast.makeText(this@MainActivity, "Match is a Draw", Toast.LENGTH_LONG).show()
                newGame()
            }
        }
    }

    fun newGame(){
        val b1 = findViewById<Button>(R.id.btn1)
        val b2 = findViewById<Button>(R.id.btn2)
        val b3 = findViewById<Button>(R.id.btn3)
        val b4 = findViewById<Button>(R.id.btn4)
        val b5 = findViewById<Button>(R.id.btn5)
        val b6 = findViewById<Button>(R.id.btn6)
        val b7 = findViewById<Button>(R.id.btn7)
        val b8 = findViewById<Button>(R.id.btn8)
        val b9 = findViewById<Button>(R.id.btn9)

        b1.text = ""
        b2.text = ""
        b3.text = ""
        b4.text = ""
        b5.text = ""
        b6.text = ""
        b7.text = ""
        b8.text = ""
        b9.text = ""
        flag = 0
        count = 0
    }
}