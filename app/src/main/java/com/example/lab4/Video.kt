package com.example.lab4
import Music
interface Playable {
    fun play()
}
class Video : Playable {
    override fun play() {
        println("Video is playing")
    }
}
fun main() {
    val video = Video()

    video.play()
}