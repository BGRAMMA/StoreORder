package com.bgramma.storeorder.util

import java.text.NumberFormat
import java.util.Locale

fun Int.toWonFormat(): String {
    val formatter = NumberFormat.getNumberInstance(Locale.KOREA)
    return "${formatter.format(this)}원"
}