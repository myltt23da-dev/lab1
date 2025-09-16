package com.example.myapplication

import kotlin.math.PI

// Lớp trừu tượng Dwelling
abstract class Dwelling {
    abstract val buildingMaterial: String
    abstract fun floorArea(): Double
}

// Cabin hình vuông
class SquareCabin(val side: Double) : Dwelling() {
    override val buildingMaterial = "Wood"
    override fun floorArea(): Double {
        return side * side
    }

    val capacity = 6
    fun hasRoom(): Boolean {
        return capacity > 0
    }
}

// Lều tròn
open class RoundHut(val radius: Double) : Dwelling() {
    override val buildingMaterial = "Straw"
    override fun floorArea(): Double {
        return PI * radius * radius
    }
}

fun main() {
    val squareCabin = SquareCabin(4.0)
    val roundHut = RoundHut(3.0)

    // Thông tin SquareCabin
    with(squareCabin) {
        println("Capacity: $capacity")
        println("Material: $buildingMaterial")
        println("Has room? ${hasRoom()}")
        println("Floor area: ${floorArea()}")
    }

    // Thông tin RoundHut
    println("Round hut material: ${roundHut.buildingMaterial}")
    println("Round hut area: ${roundHut.floorArea()}")

    // Danh sách numbers
    val numbers = listOf(1, 2, 3, 4, 5, 6)
    println("Size: ${numbers.size}")
    println("First: ${numbers[0]}")
    println("Reversed colors: ${listOf("red", "blue", "green").reversed()}")

    val entrees = mutableListOf<String>()
    entrees.add("spaghetti")
    entrees[0] = "lasagna"
    entrees.remove("lasagna")
    println("Entrees: $entrees")

    val myList = listOf("A", "B", "C")
    for (element in myList) {
        println(element)
    }

    var index = 0
    while (index < myList.size) {
        println(myList[index])
        index++
    }

    val name = "Android"
    println("Length of name: ${name.length}")

    val number = 10
    println("$number people")

    val groups = 5
    println("${number * groups} people")
}
