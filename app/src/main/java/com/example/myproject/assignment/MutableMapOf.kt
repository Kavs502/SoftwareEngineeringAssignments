package com.example.myproject.assignment

fun main() {
    val dictionary = mutableMapOf(
        "apple" to "A fruit.",
        "dog" to "A friendly animal.",
        "kotlin" to "A programming language.",
        "book" to "A collection of pages."
    )

    dictionary["apple"] = "A sweet fruit that grows on trees."
    dictionary.put("computer", "An electronic device for processing data.")

    println("Enter a word: ")
    val input: String = readln().lowercase()

    println(dictionary[input] ?: "Word not found in dictionary.")
}

