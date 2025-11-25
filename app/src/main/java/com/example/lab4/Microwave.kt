package com.example.lab4

import Appliance
import WashingMachine

abstract class Appliance(val name: String){
    abstract fun turnOff()
    abstract fun turnOn()
}
class Microwave(name: String = "Microwave"): Appliance(name){
    override fun turnOn() {
        println("$name turned on")
    }
    override fun turnOff() {
        println("$name turned off")
    }
}

fun main(){
    val microwave = Microwave()
    microwave.turnOn()
    microwave.turnOff()

}
