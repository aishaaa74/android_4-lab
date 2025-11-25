interface Playable {
    fun play()
}
class Music : Playable {
    override fun play() {
        println("Music is playing")
    }
}

fun main() {
    val music = Music()
    music.play()
}

