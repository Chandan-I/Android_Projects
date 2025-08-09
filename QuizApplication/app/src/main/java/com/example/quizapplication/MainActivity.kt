package com.example.quizapplication

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.Toast
import androidx.appcompat.app.ActionBar
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
     lateinit var q1o1: CheckBox
     lateinit var q1o2: CheckBox
     lateinit var q1o3: CheckBox
     lateinit var q1o4: CheckBox

     lateinit var q2o1: CheckBox
     lateinit var q2o2: CheckBox
     lateinit var q2o3: CheckBox
     lateinit var q2o4: CheckBox

     lateinit var q3o1: CheckBox
     lateinit var q3o2: CheckBox
     lateinit var q3o3: CheckBox
     lateinit var q3o4: CheckBox

     lateinit var q4o1: CheckBox
     lateinit var q4o2: CheckBox
     lateinit var q4o3: CheckBox
     lateinit var q4o4: CheckBox

     lateinit var q5o1: CheckBox
     lateinit var q5o2: CheckBox
     lateinit var q5o3: CheckBox
     lateinit var q5o4: CheckBox

     lateinit var btnSubmit: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        q1o1 = findViewById(R.id.q1o1)
        q1o2 = findViewById(R.id.q1o2)
        q1o3 = findViewById(R.id.q1o3)
        q1o4 = findViewById(R.id.q1o4)

        q2o1 = findViewById(R.id.q2o1)
        q2o2 = findViewById(R.id.q2o2)
        q2o3 = findViewById(R.id.q2o3)
        q2o4 = findViewById(R.id.q2o4)

        q3o1 = findViewById(R.id.q3o1)
        q3o2 = findViewById(R.id.q3o2)
        q3o3 = findViewById(R.id.q3o3)
        q3o4 = findViewById(R.id.q3o4)

        q4o1 = findViewById(R.id.q4o1)
        q4o2 = findViewById(R.id.q4o2)
        q4o3 = findViewById(R.id.q4o3)
        q4o4 = findViewById(R.id.q4o4)

        q5o1 = findViewById(R.id.q5o1)
        q5o2 = findViewById(R.id.q5o2)
        q5o3 = findViewById(R.id.q5o3)
        q5o4 = findViewById(R.id.q5o4)

        btnSubmit = findViewById(R.id.btnSubmit)
        btnSubmit.setOnClickListener {
            val score = calculateScore()
            if(score <= 50 && score >=40)
                Toast.makeText(this, "Your score: $score / 50.\nGood", Toast.LENGTH_LONG).show()
            else if(score <40 && score >=30)
                Toast.makeText(this, "Your score: $score / 50.\nAverage", Toast.LENGTH_LONG).show()
            else
                Toast.makeText(this, "Your score: $score / 50.\nFail", Toast.LENGTH_LONG).show()

        }
    }

    fun calculateScore(): Int {
        var score = 0
        if (q1o1.isChecked && !q1o2.isChecked && !q1o3.isChecked && !q1o4.isChecked) {
            score += 10
        }
        if (q2o1.isChecked && q2o2.isChecked && q2o3.isChecked && !q2o4.isChecked) {
            score += 10
        }
        if (q3o1.isChecked && q3o2.isChecked && !q3o3.isChecked && q3o4.isChecked) {
            score += 10
        }
        if (q4o1.isChecked && q4o2.isChecked && q4o4.isChecked && q4o3.isChecked) {
            score += 10
        }
        if (!q5o1.isChecked && q5o2.isChecked && q5o3.isChecked && !q5o4.isChecked) {
            score += 10
        }

        return score
    }
}