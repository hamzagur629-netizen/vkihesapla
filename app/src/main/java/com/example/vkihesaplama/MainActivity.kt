package com.example.vkihesaplama

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editTextBoy = findViewById<TextInputEditText>(R.id.editTextBoy)
        val editTextKilo = findViewById<TextInputEditText>(R.id.editTextKilo)
        val buttonHesapla = findViewById<MaterialButton>(R.id.buttonHesapla)
        val textViewSonuc = findViewById<TextView>(R.id.textViewSonuc)

        buttonHesapla.setOnClickListener {
            val boyStr = editTextBoy.text.toString()
            val kiloStr = editTextKilo.text.toString()

            if (boyStr.isNotEmpty() && kiloStr.isNotEmpty()) {
                val boy = boyStr.toDouble()
                val kilo = kiloStr.toDouble()
                val vki = kilo / (boy * boy)

                val durum = when {
                    vki < 18.5 -> "Zayıf"
                    vki in 18.5..24.9 -> "Normal"
                    vki in 25.0..29.9 -> "Fazla Kilolu"
                    else -> "Obez"
                }

                textViewSonuc.text = "Vücut Kitle İndeksiniz: %.2f\nDurum: %s"
                    .format(vki, durum)
            } else {
                Toast.makeText(this, "Lütfen boy ve kilo giriniz", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
