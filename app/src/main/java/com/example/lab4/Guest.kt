package com.example.lab4

import Admin
import Authorizable
import User
import checkAccess

class Guest(name: String) : User(name) {
    override fun describe(): String {
        return "guest $name"
    }

}
fun checkAccess(user:User){
    println("Checking access for ${user.describe()}")

    if (user is Authorizable){
        val accessGranted = user.authorize("1234")
        if (accessGranted){
            println("Access granted")
        } else {
            println("Access denied")
        }
    } else {
        println("No authorization for this user")
    }
    println("---")
}

fun main(){
    val guest = Guest("Alex")

    checkAccess(guest)
}