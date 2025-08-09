 package com.example.petow

 import android.annotation.SuppressLint
 import android.content.Context
 import android.content.Intent
 import android.content.SharedPreferences
 import android.os.Bundle
 import android.os.Handler
 import android.os.Looper
 import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    private lateinit var sharedPreferences: SharedPreferences
    private lateinit var editor: SharedPreferences.Editor
    @SuppressLint("SuspiciousIndentation")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        sharedPreferences= this.getSharedPreferences("Login", Context.MODE_PRIVATE)

        setContentView(R.layout.activity_splash)

        Handler(Looper.getMainLooper()).postDelayed({

            val id = sharedPreferences.getString("userId","")
            val password = sharedPreferences.getString("userPassword","")
            val name = sharedPreferences.getString("userName","")

            if(id!="" && password!=""){
                var intent=Intent(this,HomeActivity::class.java)

               /* intent.putExtra("phone",id)
                intent.putExtra("password",password)
                intent.putExtra("name",name) */
                startActivity(intent)
            }else{
            //    startActivity(Intent(this,OtpActivity::class.java))
                startActivity(Intent(this,OtpActivity::class.java))
            }
        },3000)
    }

}