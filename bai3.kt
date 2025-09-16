package com.example.myapplication

fun main() {
    // Danh sách số và chuyển thành Set (loại bỏ trùng lặp)
    val numbers = listOf(0, 3, 8, 4, 0, 5, 5, 8, 9, 2)
    val setOfNumbers = numbers.toSet()
    println("Set of numbers: $setOfNumbers")

    // Toán tử trên Set
    val set1 = setOf(1, 2, 3)
    val set2 = mutableSetOf(3, 4, 5)
    println("Intersect: ${set1.intersect(set2)}")
    println("Union: ${set1.union(set2)}")

    // Map (mutable)
    val peopleAges = mutableMapOf<String, Int>(
        "Fred" to 30,
        "Ann" to 23
    )
    peopleAges["Barbara"] = 42
    peopleAges["Joe"] = 51

    // In Map
    peopleAges.forEach { print("${it.key} is ${it.value}, ") }
    println()
    println(peopleAges.map { "${it.key} is ${it.value}" }.joinToString(", "))

    // Lọc tên ngắn (< 4 ký tự)
    val filteredNames = peopleAges.filter { it.key.length < 4 }
    println(filteredNames)

    // List lọc theo ký tự "b"
    val words = listOf("about", "acute", "balloon", "best", "brief", "class")
    val filteredWords = words.filter { it.startsWith("b", ignoreCase = true) }
        .take(2) // lấy 2 phần tử đầu tiên
        .sorted() // sắp xếp theo alphabet
    println("Filtered words: $filteredWords")

    // Lambda function
    val triple: (Int) -> Int = { a: Int -> a * 3 }
    println("Triple of 5 is: ${triple(5)}")

    // Null safety
    var quantity: Int? = null
    println(quantity ?: 0) // nếu null thì trả về 0
    quantity = 4
    println(quantity ?: 0) // nếu không null thì in ra giá trị
}
