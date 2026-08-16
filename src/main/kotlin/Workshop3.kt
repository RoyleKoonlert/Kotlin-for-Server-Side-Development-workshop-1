package org.example

fun validateCitizenId(id: String): Boolean {
    val normalizedId = id.map { c ->
        if (c in '๐'..'๙') {
            (c - '๐' + '0'.code).toChar()
        } else {
            c
        }
    }.joinToString("")

    if (normalizedId.length != 13 || normalizedId.any { it !in '0'..'9' }) {
        return false
    }

    val sum = (0 until 12).sumOf { index ->
        (normalizedId[index] - '0') * (13 - index)
    }
    val checkDigit = (11 - (sum % 11)) % 10

    return checkDigit == normalizedId[12] - '0'
}

class CitizenId {
    fun validateCitizenId(id: String): Boolean = org.example.validateCitizenId(id)
}
