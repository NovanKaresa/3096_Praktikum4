package com.example.a3096_login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Dashbord : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.dashbord)

        val btn_kembali: Button =findViewById(R.id.btn_kembali)
//val tv_ucapan: TextView = findViewById(R.id.tv_ucapan)

        val username = intent.getStringExtra("nama")
        //tv_ucapan.text = "selamat datang! $username"

        btn_kembali.setOnClickListener {
            val pindah: Intent = Intent(this, Login::class.java)
            startActivity(pindah)
        }

        if (savedInstanceState == null) {
            supportFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, Fragment_Dashbord())
                .commit()
        }
    }
}