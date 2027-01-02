package eu.kanade.domain.ui.model

import dev.icerock.moko.resources.StringResource
import tachiyomi.i18n.MR

enum class AppDesign(val titleRes: StringResource) {
    CLASSIC(MR.strings.app_design_classic),
    EXPRESSIVE(MR.strings.app_design_expressive),
}
