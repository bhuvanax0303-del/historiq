package com.example.historiq

import com.example.historiq.model.DamageType
import com.example.historiq.viewmodel.HistoriqViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class HistoriqViewModelTest {

    @Test
    fun deleteAndSaveReportUpdatesLibrary() {
        val vm = HistoriqViewModel()
        val initialCount = vm.uiState.value.savedReports.size
        val firstId = vm.uiState.value.savedReports.first().id

        vm.deleteSavedReport(firstId)
        assertEquals(initialCount - 1, vm.uiState.value.savedReports.size)

        vm.saveActiveReport()
        assertEquals(initialCount, vm.uiState.value.savedReports.size)
    }

    @Test
    fun sendChatMessageAppendsUserAndAssistantReplies() {
        val vm = HistoriqViewModel()
        val before = vm.uiState.value.chatMessages.size

        vm.sendChatMessage("Which language is written on it?")
        val after = vm.uiState.value.chatMessages
        assertEquals(before + 2, after.size)
        assertTrue(after[after.size - 2].isUser)
        assertFalse(after.last().isUser)
    }

    @Test
    fun settingsAndDamageFilterToggleCleanly() {
        val vm = HistoriqViewModel()

        vm.toggleDarkMode()
        assertFalse(vm.uiState.value.settings.darkModeEnabled)

        vm.setAppLanguage("Tamil")
        assertEquals("Tamil", vm.uiState.value.settings.appLanguage)

        vm.setDamageFilter(DamageType.MISSING)
        assertEquals(DamageType.MISSING, vm.uiState.value.highlightedDamageFilter)
        assertTrue(vm.uiState.value.showDamageOverlay)
    }
}
