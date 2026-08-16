package org.example

// Workshop #1: Simple Console Application - Unit Converter

fun main() {
    // 2. ใช้ while (true) เพื่อให้โปรแกรมทำงานวนซ้ำ
    while (true) {
        // 1. แสดงเมนูให้ผู้ใช้เลือก
        println("===== Unit Converter =====")
        println("Please input number of command:")
        println("1. Celsius to Fahrenheit")
        println("2. Kilometers to Miles")
        println("type 'exit' to terminate the program")
        print("Choose 1, 2, or exit : ")

        // 2. รับข้อมูลตัวเลือกจากผู้ใช้
        val choice = readln()

        // 3. ควบคุมการทำงานด้วย when expression
        // เลือก 1 เพื่อแปลง Celsius เป็น Fahrenheit: convertCelsiusToFahrenheit()
        // เลือก 2 เพื่อแปลง Kilometers เป็น Miles: convertKilometersToMiles()
        // เลือก 'exit' เพื่อออกจากโปรแกรม
        // 🚨
        when (choice) {
            "1" -> convertCelsiusToFahrenheit()
            "2" -> convertKilometersToMiles()
            "exit" -> break
            else -> println("INVALID, Please read above and choose a valid number")
        }


        println() // พิมพ์บรรทัดว่างเพื่อความสวยงาม
    }
}
fun celsiusToFahrenheit(celsius: Double): Double = ctof(celsius)
// 4. สร้างฟังก์ชันแยกสำหรับการแปลงหน่วย Celsius to Fahrenheit: celsiusToFahrenheit
// สูตร celsius * 9.0 / 5.0 + 32
// 🚨
fun ctof(celsius: Double): Double {
    return celsius * 9/5+32
}


// 4. สร้างฟังก์ชันแยกสำหรับการแปลงหน่วย Kilometers to Miles: kilometersToMiles
// สูตร kilometers * 0.621371
// 🚨
fun ktom(km: Double): Double {
    return km * 0.621371
}


// ฟังก์ชันสำหรับจัดการกระบวนการแปลง Celsius to Fahrenheit ทั้งหมด
fun convertCelsiusToFahrenheit() {
    print("How many Celsius: ")
    val input = readln()

    // 5. จัดการ Null Safety ด้วย toDoubleOrNull() และ Elvis operator (?:)
    // ออกจากฟังก์ชัน convertCelsiusToFahrenheit() หากข้อมูลผิดพลาด: return
    // celsius
    // 🚨
    val cdegree = input.toDoubleOrNull() ?: run {
        println("Input must be valid number na")
        return
    }


//🚨
    val fahrenheitResult = ctof(cdegree)

    // 6. แสดงผลลัพธ์
    // ใช้ String format เพื่อแสดงทศนิยม 2 ตำแหน่ง
//🚨
    println("Result: $cdegree °C is ${"%.2f".format(fahrenheitResult)} °F")
}

// ฟังก์ชันสำหรับจัดการกระบวนการแปลง Kilometers to Miles ทั้งหมด
fun convertKilometersToMiles() {
    print("How many Kilometers: ")
    val input = readln()

    // 5. จัดการ Null Safety ด้วย toDoubleOrNull() และ Elvis operator (?:)
    // ออกจากฟังก์ชัน convertKilometersToMiles() หากข้อมูลผิดพลาด: return
    // kilometers
    // 🚨
    val km = input.toDoubleOrNull() ?: run {
        println("Input must be valid number na")
        return
    }


//🚨    val milesResult = kilometersToMiles(kilometers)
    val milesResult = ktom(km)

    // 6. แสดงผลลัพธ์
//🚨    println("ผลลัพธ์: $kilometers km เท่ากับ ${"%.2f".format(milesResult)} miles")

    println("Result: $km km is ${"%.2f".format(milesResult)} miles")
}

