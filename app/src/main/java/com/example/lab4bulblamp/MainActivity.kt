package com.example.lab4bulblamp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    // Name: Yigit Demir
    // Student ID: 56442
    // Lab: 4

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val runButton = findViewById<Button>(R.id.runButton)
        val resultText = findViewById<TextView>(R.id.resultText)

        runButton.setOnClickListener {
            val output = runTests()
            resultText.text = output
        }
    }

    private fun runTests(): String {
        val result = StringBuilder()

        val bulb = Bulb()
        result.append("1. Bulb created. On: ${bulb.isTurnedOn()}\n")

        bulb.turnOn()
        result.append("2. Bulb turned on. On: ${bulb.isTurnedOn()}\n")

        bulb.turnOff()
        result.append("3. Bulb turned off. On: ${bulb.isTurnedOn()}\n")

        bulb.breakBulb()
        result.append("4. Bulb broken. Broken: ${bulb.isBroken()}\n")

        bulb.turnOn()
        result.append("5. Tried to turn on broken bulb. On: ${bulb.isTurnedOn()}\n")

        val lamp = Lamp(bulb)
        result.append("6. Lamp has bulb: ${lamp.hasBulb()}\n")

        lamp.switchOn()
        result.append("7. Lamp switched on. Light on: ${lamp.isLightOn()}\n")

        val lampWithoutBulb = Lamp(null)
        result.append("8. Lamp without bulb. Has bulb: ${lampWithoutBulb.hasBulb()}\n")
        result.append("9. Lamp without bulb. Light on: ${lampWithoutBulb.isLightOn()}\n")

        Log.d("Lab4Test", result.toString())

        return result.toString()
    }
}