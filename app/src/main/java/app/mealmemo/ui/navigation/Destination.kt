package app.mealmemo.ui.navigation

import kotlinx.serialization.Serializable

internal sealed interface Destination {
    @Serializable
    data object Today : Destination
    @Serializable
    data object Diary : Destination
    @Serializable
    data object Overview : Destination
    @Serializable
    data object Ideas : Destination
    @Serializable
    data object Settings : Destination

    @Serializable
    data class Review(val entryId: Long? = null) : Destination
}
