package com.example.myapplication

import kotlinx.coroutines.*

// Hàm suspend giả lập công việc tốn thời gian
suspend fun getValue(): Double {
    delay(500) // giả lập chờ
    return 42.0
}

// Xử lý value
suspend fun processValue() {
    val value = getValue()
    println("Processed value = ${value * 2}")
}

// Enum
enum class Direction {
    NORTH, SOUTH, WEST, EAST
}

fun main() = runBlocking {
    // Dùng launch
    val job: Job = GlobalScope.launch {
        val output = getValue()
        println("Output from launch = $output")
    }
    job.join()

    // Dùng async + await
    val deferred: Deferred<Double> = async {
        getValue()
    }
    println("Output from async = ${deferred.await()}")

    // Gọi suspend function khác
    processValue()

    // Demo try/catch
    try {
        val risky = 10 / 0
        println(risky)
    } catch (exception: Exception) {
        println("Caught exception: ${exception.message}")
    }

    // Enum + when
    val direction = Direction.NORTH
    when (direction) {
        Direction.NORTH -> println("Going north")
        Direction.SOUTH -> println("Going south")
        Direction.WEST -> println("Going west")
        Direction.EAST -> println("Going east")
    }
}