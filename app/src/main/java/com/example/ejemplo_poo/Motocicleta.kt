package com.example.ejemplo_poo

class Motocicleta(m:String,mod:String,an:Int,v_max:Int):
    Vehiculo(m,mod,an,v_max) {
     var esdeportiva: Boolean=false
         set(value){
            if(marca in "Suzuki,Honda")
            {
                field=true
            }
             else
                 field=false
          }
    override fun acelerar()="La motocicleta $marca esta acelerando" +
            "a todo velocidad"
}