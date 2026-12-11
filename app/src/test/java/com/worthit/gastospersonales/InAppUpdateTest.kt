package com.worthit.gastospersonales

import com.worthit.gastospersonales.core.update.InAppUpdate
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class InAppUpdateTest {

    @Test
    fun asksWhenUpdateHasBeenAvailableForTwoDays() {
        assertTrue(InAppUpdate.shouldAsk(updateAvailable = true, immediateAllowed = true, stalenessDays = 2))
    }

    @Test
    fun waitsWhileUpdateIsNewerThanTwoDays() {
        assertFalse(InAppUpdate.shouldAsk(updateAvailable = true, immediateAllowed = true, stalenessDays = 1))
        assertFalse(InAppUpdate.shouldAsk(updateAvailable = true, immediateAllowed = true, stalenessDays = null))
    }

    @Test
    fun doesNotAskWithoutUpdateOrWhenImmediateIsNotAllowed() {
        assertFalse(InAppUpdate.shouldAsk(updateAvailable = false, immediateAllowed = true, stalenessDays = 5))
        assertFalse(InAppUpdate.shouldAsk(updateAvailable = true, immediateAllowed = false, stalenessDays = 5))
    }
}
