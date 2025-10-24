package com.example.preferenciasusuario

import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.preferenciasusuario.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private var cor = ""

    companion object {
        const val COR_PREFERIDA = "CorPreferida"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnCor1.setOnClickListener {
            cor = "#55FFB3"
            salvaCor(cor)
        }

        binding.btnCor2.setOnClickListener {
            cor = "#45B2FF"
            salvaCor(cor)
        }

        binding.btnCor3.setOnClickListener {
            cor = "#4543FF"
            salvaCor(cor)
        }

        binding.btnCor4.setOnClickListener {
            cor = "#FEFF39"
            salvaCor(cor)
        }
    }

    private fun salvaCor(cor: String) {
        binding.main.setBackgroundColor(Color.parseColor(cor))

        binding.btnTrocarCorFundo.setOnClickListener { view ->
            val preferencias = getSharedPreferences(COR_PREFERIDA, MODE_PRIVATE)
            val editor = preferencias.edit()
            editor.putString("cor", cor)
            editor.apply()
            snackBarMsg(view)
        }
    }

    private fun snackBarMsg(view: View) {
        val snackbar = Snackbar.make(view, "Cor alterada com sucesso", Snackbar.LENGTH_INDEFINITE)
        snackbar.setAction("OK") {}
        snackbar.setActionTextColor(Color.BLUE)
        snackbar.setBackgroundTint(Color.WHITE)
        snackbar.setTextColor(Color.BLACK)
        snackbar.show()
    }

    override fun onResume() {
        super.onResume()

        val preferencias = getSharedPreferences(COR_PREFERIDA, MODE_PRIVATE)
        val cor = preferencias.getString("cor", "")

        if (cor!!.isNotEmpty()) {
            binding.main.setBackgroundColor(Color.parseColor(cor))
        }
    }
}