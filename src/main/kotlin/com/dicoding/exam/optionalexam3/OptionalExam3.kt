package com.dicoding.exam.optionalexam3

// TODO
fun manipulateString(str: String, int: Int): String {
    val regex = "\\d+".toRegex()
    val match = regex.find(str)

    return if (match != null) {
        val textPart = str.substring(0, match.range.first)
        val numberPart = match.value.toInt()

        textPart + (numberPart * int)
    } else {
        str + int
    }
}
