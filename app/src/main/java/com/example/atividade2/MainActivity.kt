package com.example.atividade2

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.atividade2.databinding.ActivityMainBinding
import kotlin.math.pow

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.botao.setOnClickListener {
            calcularIMC()
        }
    }
    private fun calcularIMC(){
        val peso = binding.editPeso.text.toString().toFloatOrNull()
        val altura = binding.editAltura.text.toString().toFloatOrNull()

        if (peso != null && altura != null && altura > 0 && peso > 0){
            val imc = peso/(altura/100).pow(2)

            val imcResultado = String.format("%.2f",imc)

            val imcCategoria = when{
                imc<18.5 -> "Abaixo do peso"
                imc<24.9 -> "Peso normal"
                imc<29.9 -> "Sobrepeso"
                imc<34.9 -> "Obesidade Grau 1"
                imc<39.9 -> "Obesidade Grau 2"
                else -> "Obesidade Grau 3"
            }

            binding.txtResultado.text = "IMC: $imcResultado\nCategoria: $imcCategoria"

        }
    }
}