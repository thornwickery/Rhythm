package com.onlyh.rhythm.navigation

object RhythmDestinations {
    const val HOME = "home"
    const val DETAILS = "details"
    const val ITEM_ID = "itemId"
    const val DETAILS_ROUTE = "$DETAILS/{$ITEM_ID}"

    fun details(itemId: String): String = "$DETAILS/$itemId"
}
