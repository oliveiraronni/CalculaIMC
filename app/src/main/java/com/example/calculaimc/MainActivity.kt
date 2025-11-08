package com.example.calculaimc

import android.icu.text.DecimalFormat
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.math.pow

class MainActivity : AppCompatActivity() {

    private lateinit var etPeso: EditText
    private lateinit var etAltura: EditText
    private lateinit var tvResultado: TextView
    private lateinit var btCalcular: Button
    private lateinit var btLimpar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        init()

        btCalcular.setOnClickListener{
            btnCalcularOnClick()
        }

        btLimpar.setOnClickListener{
            btnLimparOnClick()
        }
    } //fim do onCreate()



    private fun init(){
        etPeso = findViewById( R.id.etPeso)
        etAltura = findViewById(R.id.etAltura)
        tvResultado = findViewById(R.id.tvResultado)
        btCalcular = findViewById(R.id.btnCalcular)
        btLimpar = findViewById(R.id.btnLimpar)
    }

    private fun btnCalcularOnClick() {
        //entrada
        val peso: Double? = etPeso.text.toString().toDoubleOrNull()
        val altura: Double? = etAltura.text.toString().toDoubleOrNull()

        if(peso == null){
            etPeso.error = "Peso inválido"
            return
        }

        if(altura == null){
            Toast.makeText(this, "Altura inválida", Toast.LENGTH_SHORT).show()
            return
        }

        //processamento
        val resultado: Double = peso / altura.pow(2.0)
        val df = DecimalFormat("0.00")

        //saida
        tvResultado.text = df.format(resultado)
    }

    private fun btnLimparOnClick() {
        etPeso.text.clear()
        etAltura.text.clear()
        tvResultado.text = ""
    }

}//fim da MainActivity