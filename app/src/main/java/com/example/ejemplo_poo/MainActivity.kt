package com.example.ejemplo_poo

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    lateinit var mispinner: Spinner
    var tipos_vehiculos=arrayOf("Camion","Auto","Moto")


    fun simularConduccion(v: Conducible){
        //Invocar a arrancar
        v.arrancar()
        //Si el objeto v es Vehiculo
        if(v is Vehiculo) v.acelerar()
        //Invocar a detener
        v.detener()

    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        mispinner=findViewById<Spinner>(R.id.spinner)
        findViewById<Button>(R.id.button_simular).setOnClickListener {
            //1º Averiguar que elemento hay seleccionado en el spinner
            mispinner.selectedItem

        }

    configurar_spinner()


    }

    private fun configurar_spinner() {
        //Definir adaptador que define los datos que
        //se muestran en el spinner y la apariencia
        var miadaptador= ArrayAdapter<String>(this,
            android.R.layout.simple_spinner_item,
            tipos_vehiculos)
        //Defino la vista que va a tener el spinner
        //cuando se despliega
        miadaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)

        //Asigno al spinner el adaptador
        mispinner.adapter=miadaptador

    }
}