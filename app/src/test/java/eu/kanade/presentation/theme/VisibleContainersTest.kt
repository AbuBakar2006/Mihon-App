package eu.kanade.presentation.theme

import androidx.compose.ui.graphics.Color
import eu.kanade.presentation.theme.colorscheme.InkColorScheme
import eu.kanade.presentation.theme.colorscheme.MonochromeColorScheme
import eu.kanade.presentation.theme.colorscheme.TachiyomiColorScheme
import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test

class VisibleContainersTest {

    @Test
    fun `changes the cards and buttons that almost match the page`() {
        val colorScheme = TachiyomiColorScheme.darkScheme.withVisibleContainers()

        colorScheme.surfaceContainer shouldBe Color(0xFF27252C)
        colorScheme.surfaceContainerHigh shouldBe Color(0xFF2C2A31)
        colorScheme.surfaceContainerHighest shouldBe TachiyomiColorScheme.darkScheme.surfaceContainerHighest
    }

    @Test
    fun `keeps containers that are already visible`() {
        val colorScheme = InkColorScheme.lightScheme.withVisibleContainers()

        colorScheme.surfaceContainer shouldBe InkColorScheme.lightScheme.surfaceContainer
        colorScheme.surfaceContainerHigh shouldBe InkColorScheme.lightScheme.surfaceContainerHigh
        colorScheme.surfaceContainerHighest shouldBe InkColorScheme.lightScheme.surfaceContainerHighest
    }

    @Test
    fun `uses gray containers in Monochrome`() {
        val colorScheme = MonochromeColorScheme.darkScheme.withVisibleContainers()

        colorScheme.surfaceContainer shouldBe Color(0xFF1C1C1C)
        colorScheme.surfaceContainerHigh shouldBe Color(0xFF282828)
        colorScheme.surfaceContainerHighest shouldBe Color(0xFF343434)
    }

    @Test
    fun `uses gray containers in pure black dark mode`() {
        val colorScheme = TachiyomiColorScheme
            .getColorScheme(isDark = true, isAmoled = true, overrideDarkSurfaceContainers = true)
            .withVisibleContainers()

        colorScheme.surfaceContainer shouldBe Color(0xFF1C1C1C)
        colorScheme.surfaceContainerHigh shouldBe Color(0xFF282828)
        colorScheme.surfaceContainerHighest shouldBe Color(0xFF343434)
    }
}
