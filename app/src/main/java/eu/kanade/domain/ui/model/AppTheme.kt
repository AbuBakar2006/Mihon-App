package eu.kanade.domain.ui.model

import dev.icerock.moko.resources.StringResource
import tachiyomi.i18n.MR

/**
 * @property base the theme this one is a variant of.
 */
enum class AppTheme(val titleRes: StringResource?, val base: AppTheme? = null) {
    DEFAULT(MR.strings.label_default),
    MONET(MR.strings.theme_monet),
    INK(MR.strings.theme_ink),
    CINEMA(MR.strings.theme_cinema, INK),
    PERSIMMON(MR.strings.theme_persimmon),
    EMBER(MR.strings.theme_ember, PERSIMMON),
    YUZU(MR.strings.theme_yuzu),
    AMBER(MR.strings.theme_amber, YUZU),
    MATCHA(MR.strings.theme_matcha),
    JADE(MR.strings.theme_jade, MATCHA),
    PLUM(MR.strings.theme_plum),
    BENTO(MR.strings.theme_bento),
    SUNSET(MR.strings.theme_sunset),
    SIGNAL(MR.strings.theme_signal),
    CATPPUCCIN(MR.strings.theme_catppuccin),
    GREEN_APPLE(MR.strings.theme_greenapple),
    LAVENDER(MR.strings.theme_lavender),
    MIDNIGHT_DUSK(MR.strings.theme_midnightdusk),
    NORD(MR.strings.theme_nord),
    STRAWBERRY_DAIQUIRI(MR.strings.theme_strawberrydaiquiri),
    TAKO(MR.strings.theme_tako),
    TEALTURQUOISE(MR.strings.theme_tealturquoise),
    TIDAL_WAVE(MR.strings.theme_tidalwave),
    SKY(MR.strings.theme_sky, TIDAL_WAVE),
    YINYANG(MR.strings.theme_yinyang),
    YOTSUBA(MR.strings.theme_yotsuba),
    TOKYONIGHT(MR.strings.theme_tokyonight),
    MONOCHROME(MR.strings.theme_monochrome),

    // Deprecated
    DARK_BLUE(null),
    HOT_PINK(null),
    BLUE(null),
    ;

    /**
     * The theme itself, followed by its variants.
     */
    val variants: List<AppTheme>
        get() = entries.filter { it == this || it.base == this }
}
