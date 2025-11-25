
abstract class User(val name: String){
    abstract fun describe(): String
}
interface Authorizable{
    fun authorize(password: String):Boolean
}
class Admin(name: String) : User(name), Authorizable{
    override fun describe(): String {
       return "Admin: $name"
    }

    override fun authorize(password: String): Boolean {
        println("Admin $name checks password")
        return true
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
    val admin = Admin("Aisha")
    checkAccess(admin)

}