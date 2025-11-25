
interface Clickable{
  fun click()
}
interface Focusable{ fun focus()
}

class ImageButton: Clickable, Focusable{
    override fun click() {
        println("Button pressed")
    }
    override fun focus() {
        println("Button in focus")
    }
}
fun main() {
    val button = ImageButton()

    button.click()
    button.focus()

    println("---")

    val clickable: Clickable = button
    val focusable: Focusable = button

    clickable.click()
    focusable.focus()
}