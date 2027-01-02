package eu.kanade.presentation.manga.components

import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import io.kotest.matchers.comparables.shouldBeLessThan
import io.kotest.matchers.shouldBe
import org.junit.jupiter.api.Test

class CoverLayoutTest {

    private val phone = DpSize(412.dp, 915.dp)

    @Test
    fun `shows a usual cover whole above the title on phones`() {
        val layout = phoneLayout(coverRatio = 1.5f)

        layout.visibleHeight shouldBe 618.dp
        layout.contentTop shouldBe 618.dp
    }

    @Test
    fun `shows a wide cover whole in less height on phones`() {
        phoneLayout(coverRatio = 1f).contentTop shouldBe 412.dp
    }

    @Test
    fun `fades a very tall cover out under the title on phones`() {
        val layout = phoneLayout(coverRatio = 1.9f)

        layout.contentTop shouldBe 618.dp
        layout.fadeStart shouldBeLessThan layout.contentTop
        layout.contentTop shouldBeLessThan layout.visibleHeight
    }

    @Test
    fun `keeps the title on screen on sideways phones`() {
        val sideways = DpSize(915.dp, 412.dp)
        val layout = coverLayout(
            isTabletUi = false,
            isTwoPane = false,
            width = sideways.width,
            windowSize = sideways,
            coverRatio = 1.5f,
        )

        layout.contentTop shouldBeLessThan sideways.height * 0.7f
    }

    private fun phoneLayout(coverRatio: Float) = coverLayout(
        isTabletUi = false,
        isTwoPane = false,
        width = phone.width,
        windowSize = phone,
        coverRatio = coverRatio,
    )
}
