package com.example.ejemplo_poo

class Camion(m:String,mod:String,an:Int,vel_max:Int,
             var capacidadCarga:Double):
    Vehiculo(m,mod,an,vel_max) {

    //Constructor secundario para inicializar capacidad de carga
    constructor(cap_carga:Double):
                  this("","",0,
                      0,cap_carga)
    override fun acelerar()="El camion $marca esta acelerando" +
            "con una carga de $capacidadCarga"



}