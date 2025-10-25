package com.example.a3096_login

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Daftar : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.daftar)

        val btn_kembali: Button =findViewById(R.id.btn_kembali)
        val btn_register: Button =findViewById(R.id.btn_register)
        val kelamin: RadioGroup =findViewById(R.id.kelamin)
        val laki: RadioButton =findViewById(R.id.laki)
        val cewe: RadioButton =findViewById(R.id.cewe)
        val domisili: Spinner =findViewById(R.id.domisili)
        val cek: CheckBox =findViewById(R.id.cek)

val t_daftar: TextView = findViewById(R.id.tv_daftar)
val t_jenis: TextView = findViewById(R.id.tv_jenis)
        t_daftar.text = "selamat datang! mau bikin akun?"
        t_jenis.text = "Pilih Jenis Kelamin anda"

        kelamin.setOnClickListener {  }
        laki.setOnClickListener {  }
        cewe.setOnClickListener {  }
        cek.setOnClickListener {  }

        btn_kembali.setOnClickListener {
            val pindah: Intent = Intent(this, Login::class.java)
            startActivity(pindah)
        }

        btn_register.setOnClickListener {
            val selectedId = kelamin.checkedRadioButtonId
            val domisiliii = domisili.selectedItem.toString()
            val gender = when (selectedId) {
                R.id.laki -> "Pria"
                R.id.cewe -> "Wanita"
                else -> "Tidak dipilih"
            }

            val isAgreed = cek.isChecked
            Toast.makeText(
                this,
                "Jenis Kelamin: $gender, \nSetuju: $isAgreed, \nDomisili: $domisiliii",
                Toast.LENGTH_LONG
            ).show()
            }
        }
    }