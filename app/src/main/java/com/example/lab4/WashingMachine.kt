
abstract class Appliance(val name: String){
    abstract fun turnOff()
    abstract fun turnOn()
}
class WashingMachine(name: String = "WashingMachine"): Appliance(name){
    override fun turnOn() {
        println("$name turned on")
    }
    override fun turnOff() {
        println("$name turned off")
    }
}

fun main(){
    val washer = WashingMachine()
    washer.turnOn()
    washer.turnOff()

}

