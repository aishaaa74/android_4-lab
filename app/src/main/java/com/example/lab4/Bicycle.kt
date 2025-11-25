interface Movable{
  fun move(distance: Int)
}
abstract class Vehicle( val model: String){
    abstract fun fuelUp()
}

class Bicycle(model: String = "Velo"): Vehicle(model), Movable{
    override fun move(distance: Int){
        println("A bicycle $model traveled $distance")
    }

    override fun fuelUp() {
        println("A bicycle $model doesn't need gasoline")
    }
}


fun main(){
    val bike = Bicycle()

    bike.move(120)
    bike.fuelUp()
}
