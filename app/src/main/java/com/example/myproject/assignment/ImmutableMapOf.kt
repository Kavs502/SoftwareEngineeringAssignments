package com.example.myproject.assignment

fun main() {
    val dictionary = mapOf(
        "apple" to "A fruit.",
        "dog" to "A friendly animal.",
        "kotlin" to "A programming language.",
        "book" to "A collection of pages.",
        "computer" to "A device for processing data."
    )

    println("Enter a word: ")
    val input: String = readln().lowercase()

    println(dictionary[input] ?: "Word not found in dictionary.")
}
