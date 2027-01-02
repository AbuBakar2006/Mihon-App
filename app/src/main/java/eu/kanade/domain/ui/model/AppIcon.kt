package eu.kanade.domain.ui.model

import android.content.ComponentName
import android.content.Context
import android.content.pm.PackageManager
import androidx.annotation.DrawableRes
import dev.icerock.moko.resources.StringResource
import eu.kanade.tachiyomi.R
import tachiyomi.i18n.MR

/**
 * @property aliasName Name of the activity alias in the manifest that puts the app in the launcher with this icon.
 */
enum class AppIcon(
    val titleRes: StringResource,
    @DrawableRes val iconRes: Int,
    private val aliasName: String,
) {
    DEFAULT(MR.strings.label_default, R.mipmap.ic_launcher_default, "Default"),
    EXPRESSIVE(MR.strings.app_icon_expressive, R.mipmap.ic_launcher_expressive, "Expressive"),
    SPEECH_BUBBLE(MR.strings.app_icon_speech_bubble, R.mipmap.ic_launcher_speech_bubble, "SpeechBubble"),
    RED_SEAL(MR.strings.app_icon_red_seal, R.mipmap.ic_launcher_red_seal, "RedSeal"),
    OUTLINE(MR.strings.app_icon_outline, R.mipmap.ic_launcher_outline, "Outline"),
    OUTLINE_LIGHT(MR.strings.app_icon_outline_light, R.mipmap.ic_launcher_outline_light, "OutlineLight"),
    TEST(MR.strings.app_icon_test, R.mipmap.ic_launcher_test, "Test"),
    ;

    private fun getComponent(context: Context) =
        ComponentName(context.packageName, "eu.kanade.tachiyomi.ui.main.launcher.$aliasName")

    companion object {
        fun getCurrent(context: Context): AppIcon {
            return entries.find {
                context.packageManager.getComponentEnabledSetting(it.getComponent(context)) ==
                    PackageManager.COMPONENT_ENABLED_STATE_ENABLED
            } ?: DEFAULT
        }

        fun setCurrent(context: Context, appIcon: AppIcon) {
            // The new icon goes first, so that the launcher never sees the app without one
            entries.sortedByDescending { it == appIcon }.forEach {
                context.packageManager.setComponentEnabledSetting(
                    it.getComponent(context),
                    if (it == appIcon) {
                        PackageManager.COMPONENT_ENABLED_STATE_ENABLED
                    } else {
                        PackageManager.COMPONENT_ENABLED_STATE_DISABLED
                    },
                    PackageManager.DONT_KILL_APP,
                )
            }
        }
    }
}
