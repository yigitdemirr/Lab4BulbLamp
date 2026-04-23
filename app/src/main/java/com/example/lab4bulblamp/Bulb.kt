package com.example.lab4bulblamp

class Bulb {
    private var isOn = false
    private var isBroken = false

    fun turnOn() {
        if (!isBroken) {
            isOn = true
        }
    }

    fun turnOff() {
        if (!isBroken) {
            isOn = false
        }
    }

    fun breakBulb() {
        isBroken = true
        isOn = false
    }

    fun isTurnedOn(): Boolean {
        return isOn
    }

    fun isBroken(): Boolean {
        return isBroken
    }
}