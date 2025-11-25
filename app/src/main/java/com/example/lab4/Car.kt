package com.example.lab4

import Bicycle
import Vehicle

interface Movable{
    fun move(distance: Int)
}

class Car(model: String = "tesla" ) : Vehicle(model), Movable {
    override fun move(distance: Int) {
        println("A car $model traveled $distance km")
    }

    override fun fuelUp() {
        println("A car $model is filled with gasoline ")
    }

}

fun main(){
    val car = Car("tesla")

    car.move(150)
    car.fuelUp()

}
