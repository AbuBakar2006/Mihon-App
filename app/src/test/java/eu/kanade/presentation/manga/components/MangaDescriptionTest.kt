package eu.kanade.presentation.manga.components

import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test
import tachiyomi.domain.manga.model.Manga

class MangaDescriptionTest {

    private val manga = Manga.create().copy(description = "About a walker.")

    @Test
    fun `adds the other titles that the source gives separately`() {
        val withAltTitles = manga.copy(altTitles = listOf("The World After the Fall", "TWATE"))

        withAltTitles.descriptionWithAltTitles("Alternative names") shouldBe """
            About a walker.

            **Alternative names:**

            - The World After the Fall
            - TWATE
        """.trimIndent()
    }

    @Test
    fun `keeps the description as it is without other titles`() {
        manga.descriptionWithAltTitles("Alternative names") shouldBe "About a walker."
    }

    @Test
    fun `is empty when the source gives nothing`() {
        Manga.create().descriptionWithAltTitles("Alternative names") shouldBe ""
    }
}
