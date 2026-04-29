package com.example.tugas3

import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nama = findViewById<EditText>(R.id.etNama)
        val rg = findViewById<RadioGroup>(R.id.rgGender)

        val laki = findViewById<RadioButton>(R.id.rbLaki)
        val perempuan = findViewById<RadioButton>(R.id.rbPerempuan)

        val membaca = findViewById<CheckBox>(R.id.cbMembaca)
        val coding = findViewById<CheckBox>(R.id.cbCoding)
        val olahraga = findViewById<CheckBox>(R.id.cbOlahraga)

        val btn = findViewById<Button>(R.id.btnTampil)
        val hasil = findViewById<TextView>(R.id.tvHasil)
        val errorNama = findViewById<TextView>(R.id.tvErrorNama)

        btn.setOnClickListener {

            val namaInput = nama.text.toString()
            if (namaInput.isBlank()) {
                nama.error = null
                errorNama.visibility = View.VISIBLE

                hasil.text = "Nama tidak boleh kosong"
                hasil.setTextColor(resources.getColor(android.R.color.black))
                hasil.gravity = android.view.Gravity.CENTER

                nama.requestFocus()
                nama.setSelection(nama.text.length)

                return@setOnClickListener
            } else {
                errorNama.visibility = View.GONE
            }

            if (rg.checkedRadioButtonId == -1) {
                Toast.makeText(this, "Pilih jenis kelamin!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val gender = when (rg.checkedRadioButtonId) {
                R.id.rbLaki -> "Laki-laki"
                R.id.rbPerempuan -> "Perempuan"
                else -> "-"
            }

            val listHobi = mutableListOf<String>()
            if (membaca.isChecked) listHobi.add("Membaca")
            if (coding.isChecked) listHobi.add("Coding")
            if (olahraga.isChecked) listHobi.add("Olahraga")

            val hobi = if (listHobi.isEmpty()) "-" else listHobi.joinToString(", ")

            hasil.gravity = android.view.Gravity.START
            hasil.setTextColor(android.graphics.Color.BLACK)

            hasil.text = """
                Nama   : $namaInput
                Kelamin: $gender
                Hobi   : $hobi
            """.trimIndent()
        }
    }
}