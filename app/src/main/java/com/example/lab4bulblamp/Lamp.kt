package com.example.lab4bulblamp

class Lamp(private val bulb: Bulb?) {

    fun switchOn() {
        bulb?.turnOn()
    }

    fun switchOff() {
        bulb?.turnOff()
    }

    fun isLightOn(): Boolean {
        return bulb?.isTurnedOn() ?: false
    }

    fun hasBulb(): Boolean {
        return bulb != null
    }
}