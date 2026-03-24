package ru.hramova.myfirstapp.dto.util

import java.text.DecimalFormat

object FormatUtils {
    fun formatCount(count: Int): String {
        val decimalFormat = DecimalFormat("0.0")
        return when {
            count >= 1_000_000 -> {
                val millions = count / 1_000_000.0
                if (millions % 1.0 == 0.0) {
                    "${millions.toInt()}M"
                } else {
                    DecimalFormat(".0").format(millions) + "M"
                }
            }
            count >= 10_000 -> {
                "${count / 1000}K"
            }
            count >= 1_000 -> {
                val thousands = count / 1000.0
                if (thousands % 1.0 == 0.0) {
                    "${thousands.toInt()}K"
                } else {
                    DecimalFormat(".0").format(thousands) + "K"
                }
            }
            else -> count.toString()
        }
    }
}