package ru.netology

import java.util.Scanner

fun main() {
    val scanner = Scanner(System.`in`)

    println("Good afternoon!")


    print("Enter your name: ")
    val name = scanner.nextLine()


    var regular = false
    var validInput = false

    while (!validInput) {
        println("Did you make a purchase last month?")
        println("1 = yes")
        println("2 = no")
        print("Your choice: ")

        if (scanner.hasNextInt()) {
            val choice = scanner.nextInt()
            when (choice) {
                1 -> {
                    regular = true
                    validInput = true
                }
                2 -> {
                    regular = false
                    validInput = true
                }
                else -> println("Error! Enter 1 or 2")
            }
        } else {
            println("Error! Enter number 1 or 2")
            scanner.next()
        }
    }


    var amount = 0.0
    validInput = false

    while (!validInput) {
        print("Enter purchase amount: ")
        if (scanner.hasNextDouble()) {
            amount = scanner.nextDouble()
            if (amount >= 0) {
                validInput = true
            } else {
                println("Error! Amount cannot be negative")
            }
        } else {
            println("Error! Enter a number")
            scanner.next()
        }
    }


    val finalPrice = calc(amount, regular)

    println("\n--- RESULT ---")
    println("$name, thank you for your purchase!")
    println("Amount: ${"%.2f".format(amount)} RUB")
    println("Regular customer: ${if (regular) "yes" else "no"}")
    println("TOTAL TO PAY: $finalPrice RUB")
}


fun calc(a: Double, r: Boolean): Long {
    var res = if (a >= 10001) a * 0.95 else if (a >= 1001) a - 100 else a
    if (r) res *= 0.99
    return Math.round(res)
}