package eu.kanade.presentation.manga.components

import tachiyomi.domain.manga.model.Manga

/**
 * The description in Markdown with the other titles, which newer sources give separately from it.
 */
internal fun Manga.descriptionWithAltTitles(altTitlesLabel: String): String {
    val altTitles = altTitles.takeIf { it.isNotEmpty() }
        ?.joinToString(separator = "\n", prefix = "**$altTitlesLabel:**\n\n") { "- $it" }

    return listOfNotNull(description?.takeIf { it.isNotBlank() }, altTitles).joinToString("\n\n")
}
