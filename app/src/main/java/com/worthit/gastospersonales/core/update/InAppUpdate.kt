package com.worthit.gastospersonales.core.update

import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.IntentSenderRequest
import com.google.android.play.core.appupdate.AppUpdateInfo
import com.google.android.play.core.appupdate.AppUpdateManager
import com.google.android.play.core.appupdate.AppUpdateOptions
import com.google.android.play.core.install.model.AppUpdateType
import com.google.android.play.core.install.model.UpdateAvailability

/**
 * Asks the user to update when the app opens, using Google Play's full-screen (immediate) flow.
 * The user can cancel and keep using the app; they are asked again the next time the app opens.
 * Only works on installs that came from Google Play.
 */
object InAppUpdate {

    /** Days a new version must be on Play before asking, so Play's own auto-update goes first. */
    const val MIN_STALENESS_DAYS = 2

    // Lives as long as the app process, so rotating the screen or changing the language
    // (which recreate the activity) does not ask again. A new launch starts a new process.
    private var askedThisLaunch = false

    fun check(manager: AppUpdateManager, launcher: ActivityResultLauncher<IntentSenderRequest>) {
        manager.appUpdateInfo.addOnSuccessListener { info ->
            val resuming = info.updateAvailability() ==
                UpdateAvailability.DEVELOPER_TRIGGERED_UPDATE_IN_PROGRESS
            val ask = !askedThisLaunch && shouldAsk(
                updateAvailable = info.updateAvailability() == UpdateAvailability.UPDATE_AVAILABLE,
                immediateAllowed = info.isUpdateTypeAllowed(AppUpdateType.IMMEDIATE),
                stalenessDays = info.clientVersionStalenessDays()
            )
            if (resuming || ask) {
                askedThisLaunch = true
                start(manager, info, launcher)
            }
        }
        // A failure (no Play Store, no connection, sideloaded build) just means no prompt.
    }

    private fun start(
        manager: AppUpdateManager,
        info: AppUpdateInfo,
        launcher: ActivityResultLauncher<IntentSenderRequest>
    ) {
        manager.startUpdateFlowForResult(
            info,
            launcher,
            AppUpdateOptions.newBuilder(AppUpdateType.IMMEDIATE).build()
        )
    }

    /** Pure rule, kept apart so it can be unit tested without Google Play. */
    fun shouldAsk(updateAvailable: Boolean, immediateAllowed: Boolean, stalenessDays: Int?): Boolean =
        updateAvailable && immediateAllowed && (stalenessDays ?: 0) >= MIN_STALENESS_DAYS
}
