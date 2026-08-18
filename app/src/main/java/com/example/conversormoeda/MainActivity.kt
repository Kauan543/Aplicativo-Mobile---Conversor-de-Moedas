package com.example.conversormoeda

import android.os.Bundle
import android.view.View
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val input = findViewById<EditText>(R.id.valorInicial)
    }
    fun convert (view: View){
        val input = findViewById<EditText>(R.id.valorInicial)
        val output = findViewById<TextView>(R.id.valorFinal)
        val rgOrigem = findViewById<RadioGroup>(R.id.rgOrigem)
        val rgDestino = findViewById<RadioGroup>(R.id.rgDestino)
        if(input.length() == 0){
            Toast.makeText( this,"Forceça o valor!", Toast.LENGTH_SHORT).show()
            output.text = ""
            return
        }
        //transforma o valor de string para double
        val valorDigitado = input.text.toString().toDoubleOrNull() ?: 0.0
        //passa os ids selecionados para passar para a função get moeda
        val idSelecionadoOrigem = rgOrigem.checkedRadioButtonId
        val idSelecionadoDestino = rgDestino.checkedRadioButtonId

        val moedaOrigem = getMoeda(idSelecionadoOrigem)
        val moedaDestino = getMoeda(idSelecionadoDestino)

        //salva resultado final na variavel resultado
        val resultado = converter(valorDigitado, moedaOrigem,moedaDestino)
        output.text = "%.2f %s".format(resultado, moedaDestino)


    }
    fun getMoeda(id: Int): String = when (id) {
        R.id.rbDeReal, R.id.rbParaReal -> "BRL"
        R.id.rbDeDolar, R.id.rbParaDolar -> "USD"
        R.id.rbDeEuro, R.id.rbParaEuro -> "EUR"
        else -> "BRL"
    }
    fun converter(valor: Double, de: String, para: String): Double {
        // Converter tudo para BRL primeiro
        val emBRL = when (de) {
            "USD" -> valor * 5.20
            "EUR" -> valor * 5.65
            else -> valor
        }
        // Depois converter para moeda destino
        return when (para) {
            "USD" -> emBRL / 5.20
            "EUR" -> emBRL / 5.65
            else -> emBRL
        }
    }
}