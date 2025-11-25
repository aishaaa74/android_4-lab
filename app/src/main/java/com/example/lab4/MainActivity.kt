//import android.R
//
//1-task
//interface Playable {
//    fun play()
//}
//class Music : Playable {
//    override fun play() {
//        println("Music is playing")
//    }
//}
//class Video : Playable {
//    override fun play() {
//        println("Video is playing")
//    }
//}
//
//fun main() {
//    val music = Music()
//    val video = Video()
//
//    music.play()
//    video.play()
//}
//
//
////2-task
//
//abstract class Appliance(val name: String){
//    abstract fun turnOff()
//    abstract fun turnOn()
//}
//class Washmachine(name: String = "Washmachine"): Appliance(name){
//    override fun turnOn() {
//        println("$name turned on")
//    }
//    override fun turnOff() {
//        println("$name turned off")
//    }
//}
//
//class Microwave(name: String = "Microwave"): Appliance(name){
//    override fun turnOn() {
//        println("$name turned on")
//    }
//    override fun turnOff() {
//        println("$name turned off")
//    }
//}
//
//fun main(){
//    val washer = Washmachine()
//    val microwave = Microwave()
//
//    washer.turnOn()
//    washer.turnOff()
//
//    println("---")
//
//    microwave.turnOn()
//    microwave.turnOff()
//
//}


//3-task

//interface Clickable{
//  fun click()
//}
//interface Focusable{ fun focus()
//}
//
//class ImageButton: Clickable, Focusable{
//    override fun click() {
//        println("Button pressed")
//    }
//    override fun focus() {
//        println("Button in focus")
//    }
//}
//fun main() {
//    val button = ImageButton()
//
//    button.click()
//    button.focus()
//
//    println("---")
//
//    val clickable: Clickable = button
//    val focusable: Focusable = button
//
//    clickable.click()
//    focusable.focus()
//}


////4-task
//interface Movable{
//  fun move(distance: Int)
//}
//abstract class Vehicle( val model: String){
//    abstract fun fuelUp()
//}
//
//class Car(model: String = "tesla" ) : Vehicle(model), Movable{
//    override fun move(distance: Int) {
//        println("A car $model traveled $distance km")
//    }
//
//    override fun fuelUp() {
//        println("A car $model is filled with gasoline ")
//    }
//
//}
//class Bicycle(model: String = "Velo"): Vehicle(model), Movable{
//    override fun move(distance: Int){
//        println("A bicycle $model traveled $distance")
//    }
//    }
//    }
//
//    override fun fuelUp() {
//       println("A bicycle $model doesn't need gasoline")
//    }
//}
//
//fun main(){
//    val car = Car("tesla")
//    val bike = Bicycle()
//
//    car.move(150)
//    bike.move(120)
//    println("---")
//    car.fuelUp()
//    bike.fuelUp()
//}
//
////5-task
//abstract class User(val name: String){
//    abstract fun describe(): String
//}
//interface Authorizable{
//    fun authorize(password: String):Boolean
//}
//class Admin(name: String) : User(name), Authorizable{
//    override fun describe(): String {
//       return "Admin: $name"
//    }
//
//    override fun authorize(password: String): Boolean {
//        println("Admin $name checks password")
//        return true
//    }
//
//}
//class Guest(name: String) : User(name) {
//    override fun describe(): String {
//        return "guest $name"
//    }
//
//}
//fun checkAccess(user:User){
//    println("Checking access for ${user.describe()}")
//
//    if (user is Authorizable){
//        val accessGranted = user.authorize("1234")
//        if (accessGranted){
//            println("Access granted")
//        } else {
//            println("Access denied")
//        }
//    } else {
//        println("No authorization for this user")
//    }
//    println("---")
//}
//fun main(){
//    val admin = Admin("Aisha")
//    val guest = Guest("Alex")
//
//    checkAccess(admin)
//    checkAccess(guest)
//}