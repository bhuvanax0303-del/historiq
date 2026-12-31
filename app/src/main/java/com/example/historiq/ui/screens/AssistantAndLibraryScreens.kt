package com.example.historiq.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.speech.tts.TextToSpeech
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.automirrored.filled.Send
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CollectionsBookmark
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.DocumentScanner
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.PrivacyTip
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.historiq.model.HistoricalObjectReport
import com.example.historiq.model.HistoriqUiState
import com.example.historiq.ui.components.AncientGlassBackground
import com.example.historiq.ui.components.AnimatedConfidenceGauge
import com.example.historiq.ui.components.CyanPill
import com.example.historiq.ui.components.GoldOutlinedButton
import com.example.historiq.ui.components.GoldPrimaryButton
import com.example.historiq.ui.components.GlowingGuideOrb
import com.example.historiq.ui.components.HistoriqCard
import com.example.historiq.ui.components.HistoriqTopBar
import com.example.historiq.ui.components.SampleDemoBadge
import com.example.historiq.ui.components.SectionHeader
import com.example.historiq.ui.components.StatusPill
import com.example.historiq.ui.theme.AlertAmber
import com.example.historiq.ui.theme.CreamWhite
import com.example.historiq.ui.theme.CyanAccent
import com.example.historiq.ui.theme.ErrorCrimson
import com.example.historiq.ui.theme.GlassBorderCyan
import com.example.historiq.ui.theme.GlassBorderGold
import com.example.historiq.ui.theme.GlassSurfaceDark
import com.example.historiq.ui.theme.GlassSurfaceElevated
import com.example.historiq.ui.theme.GoldAccent
import com.example.historiq.ui.theme.ObsidianBlack
import com.example.historiq.ui.theme.VerifiedJade
import com.example.historiq.ui.theme.WarmMuted
import java.util.Locale

// ─── Screen 13: AI History Guide ─────────────────────────────────────────────

@Composable
fun AiAssistantScreen(
    uiState: HistoriqUiState,
    onSendMessage: (String) -> Unit,
    onClearChat: () -> Unit,
    onBack: () -> Unit,
) {
    val context = LocalContext.current
    var input by remember { mutableStateOf("") }
    var micNotice by remember { mutableStateOf<String?>(null) }
    val listState = rememberLazyListState()

    val micLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) { granted ->
        micNotice = if (granted) "Microphone active. Voice transcription ready." else "Microphone permission denied."
    }

    LaunchedEffect(uiState.chatMessages.size) {
        if (uiState.chatMessages.isNotEmpty()) {
            listState.animateScrollToItem(uiState.chatMessages.lastIndex)
        }
    }

    val quickPrompts = remember {
        listOf(
            "What is this ancient object?",
            "Which language is written on it?",
            "What does this inscription mean?",
            "Which historical period does it belong to?",
            "What is its cultural importance?",
        )
    }

    AncientGlassBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            HistoriqTopBar(
                title = "AI History Guide",
                subtitle = "Active Object: ${uiState.activeReport.objectName}",
                onBack = onBack,
                actions = {
                    IconButton(onClick = onClearChat) {
                        Icon(Icons.Filled.DeleteSweep, contentDescription = "Clear", tint = GoldAccent)
                    }
                },
            )

            // Glowing Guide Orb Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(GlassSurfaceDark)
                    .padding(12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                GlowingGuideOrb()
                Column {
                    Text("HISTORIQ AI Epigraphist", style = MaterialTheme.typography.titleMedium, color = GoldAccent)
                    Text("Online • Specialized in South Indian & Indo-Aryan Scripts", style = MaterialTheme.typography.labelSmall, color = CyanAccent)
                }
            }

            if (micNotice != null) {
                Box(modifier = Modifier.padding(horizontal = 16.dp, vertical = 4.dp)) {
                    StatusPill(text = micNotice!!, color = GoldAccent)
                }
            }

            LazyColumn(
                state = listState,
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                items(uiState.chatMessages, key = { it.id }) { msg ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (msg.isUser) Arrangement.End else Arrangement.Start,
                    ) {
                        Surface(
                            color = if (msg.isUser) GoldAccent else GlassSurfaceDark,
                            shape = RoundedCornerShape(
                                topStart = 16.dp,
                                topEnd = 16.dp,
                                bottomStart = if (msg.isUser) 16.dp else 4.dp,
                                bottomEnd = if (msg.isUser) 4.dp else 16.dp,
                            ),
                            border = if (msg.isUser) null else BorderStroke(1.dp, GlassBorderGold),
                            modifier = Modifier.widthIn(max = 300.dp),
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Text(
                                    text = msg.text,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (msg.isUser) ObsidianBlack else CreamWhite,
                                )
                                if (msg.sourceReferences.isNotEmpty()) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "Sources: ${msg.sourceReferences.joinToString(", ")}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (msg.isUser) ObsidianBlack.copy(alpha = 0.7f) else CyanAccent,
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Quick Question Chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                quickPrompts.forEach { prompt ->
                    AssistChip(
                        onClick = { onSendMessage(prompt) },
                        label = { Text(prompt, style = MaterialTheme.typography.labelSmall, color = CreamWhite) },
                        colors = AssistChipDefaults.assistChipColors(containerColor = GlassSurfaceElevated),
                        border = AssistChipDefaults.assistChipBorder(borderColor = GlassBorderCyan, enabled = true),
                    )
                }
            }

            // Text Field & Voice Button Input Bar
            Surface(
                color = GlassSurfaceDark,
                modifier = Modifier.fillMaxWidth(),
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    IconButton(
                        onClick = {
                            if (ContextCompat.checkSelfPermission(context, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_GRANTED) {
                                micNotice = "Microphone listening..."
                            } else {
                                micLauncher.launch(Manifest.permission.RECORD_AUDIO)
                            }
                        },
                    ) {
                        Icon(Icons.Filled.Mic, contentDescription = "Voice", tint = CyanAccent)
                    }
                    OutlinedTextField(
                        value = input,
                        onValueChange = { input = it },
                        placeholder = { Text("Ask about scripts, eras, meanings...", color = WarmMuted) },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = GoldAccent,
                            unfocusedBorderColor = GlassBorderGold,
                        ),
                        modifier = Modifier.weight(1f),
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    IconButton(
                        onClick = {
                            if (input.isNotBlank()) {
                                onSendMessage(input)
                                input = ""
                            }
                        },
                    ) {
                        Icon(Icons.AutoMirrored.Filled.Send, contentDescription = "Send", tint = GoldAccent)
                    }
                }
            }
        }
    }
}

// ─── Screen 14: Historical Timeline ───────────────────────────────────────────

@Composable
fun HistoricalTimelineScreen(uiState: HistoriqUiState) {
    AncientGlassBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            HistoriqTopBar(title = "Historical Timeline", subtitle = "Epigraphic Script Eras")
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                items(uiState.timelineEvents) { event ->
                    HistoriqCard(borderColor = if (event.isCurrentObjectEra) GoldAccent else GlassBorderGold) {
                        Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                            CyanPill(text = event.yearRange)
                            if (event.isCurrentObjectEra) StatusPill(text = "Active Inscription Era", color = GoldAccent)
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(event.title, style = MaterialTheme.typography.titleLarge, color = CreamWhite)
                        Text(event.dynasty, style = MaterialTheme.typography.labelSmall, color = GoldAccent)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(event.description, style = MaterialTheme.typography.bodyMedium, color = WarmMuted)
                    }
                }
            }
        }
    }
}

// ─── Screen 15: Saved Objects & Library ───────────────────────────────────────

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SavedObjectsScreen(
    uiState: HistoriqUiState,
    onViewReport: (HistoricalObjectReport) -> Unit,
    onDeleteReport: (String) -> Unit,
    onStartScan: () -> Unit,
) {
    var filterQuery by remember { mutableStateOf("") }
    var selectedCollection by remember { mutableStateOf("All") }

    val collections = remember { listOf("All", "Favourites", "Imperial Inscriptions", "Sacred Bronzes") }

    val filteredReports = remember(uiState.savedReports, filterQuery, selectedCollection) {
        uiState.savedReports.filter { r ->
            val matchesQuery = r.objectName.contains(filterQuery, ignoreCase = true) || r.detectedScript.contains(filterQuery, ignoreCase = true)
            val matchesCollection = when (selectedCollection) {
                "Favourites" -> r.isFavourite
                "All" -> true
                else -> r.collectionName.equals(selectedCollection, ignoreCase = true)
            }
            matchesQuery && matchesCollection
        }
    }

    AncientGlassBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            HistoriqTopBar(title = "Private Library", subtitle = "${filteredReports.size} Saved Objects")

            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                // Search & Filter
                OutlinedTextField(
                    value = filterQuery,
                    onValueChange = { filterQuery = it },
                    placeholder = { Text("Filter library...", color = WarmMuted) },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null, tint = GoldAccent) },
                    colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = GoldAccent, unfocusedBorderColor = GlassBorderGold),
                    modifier = Modifier.fillMaxWidth(),
                )
                Spacer(modifier = Modifier.height(10.dp))
                FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    collections.forEach { col ->
                        FilterChip(
                            selected = selectedCollection == col,
                            onClick = { selectedCollection = col },
                            label = { Text(col) },
                            colors = FilterChipDefaults.filterChipColors(selectedContainerColor = GoldAccent, selectedLabelColor = ObsidianBlack),
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            if (filteredReports.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("No saved objects found.", style = MaterialTheme.typography.titleLarge, color = WarmMuted)
                        Spacer(modifier = Modifier.height(12.dp))
                        GoldPrimaryButton("Scan New Object", onClick = onStartScan, modifier = Modifier.width(200.dp))
                    }
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(1),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    items(filteredReports, key = { it.id }) { report ->
                        HistoriqCard(onClick = { onViewReport(report) }) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(report.objectName, style = MaterialTheme.typography.titleMedium, color = GoldAccent)
                                    Text(report.detectedScript, style = MaterialTheme.typography.labelSmall, color = CyanAccent)
                                    Text(report.estimatedPeriod, style = MaterialTheme.typography.bodyMedium, color = WarmMuted)
                                }
                                IconButton(onClick = { onDeleteReport(report.id) }) {
                                    Icon(Icons.Filled.Delete, contentDescription = "Delete", tint = ErrorCrimson)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

// ─── Screen 16: Profile & Settings ───────────────────────────────────────────

@Composable
fun ProfileSettingsScreen(
    uiState: HistoriqUiState,
    onUpdateProfile: (name: String, role: String) -> Unit,
    onSelectLanguage: (String) -> Unit,
    onToggleVoice: () -> Unit,
    onToggleNotifications: () -> Unit,
    onToggleDarkMode: () -> Unit,
    onLogout: () -> Unit,
) {
    val settings = uiState.settings

    AncientGlassBackground {
        Column(modifier = Modifier.fillMaxSize()) {
            HistoriqTopBar(title = "Profile & Settings", subtitle = "Explorer Level ${settings.explorerLevel}")

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                // Profile Avatar Card
                item {
                    HistoriqCard(borderColor = GlassBorderGold) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                            Surface(color = GoldAccent, shape = CircleShape, modifier = Modifier.size(60.dp)) {
                                Box(contentAlignment = Alignment.Center) {
                                    Icon(Icons.Filled.Person, contentDescription = null, tint = ObsidianBlack, modifier = Modifier.size(36.dp))
                                }
                            }
                            Column {
                                Text(settings.userName, style = MaterialTheme.typography.headlineMedium, color = CreamWhite)
                                Text(settings.role, style = MaterialTheme.typography.titleMedium, color = GoldAccent)
                                Text(settings.userEmail, style = MaterialTheme.typography.labelSmall, color = WarmMuted)
                            }
                        }
                    }
                }

                // Explorer Statistics & XP
                item {
                    HistoriqCard(borderColor = GlassBorderCyan) {
                        SectionHeader(title = "Epigraphist Statistics & XP", icon = Icons.Filled.AutoAwesome)
                        Spacer(modifier = Modifier.height(10.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("${settings.totalScans}", style = MaterialTheme.typography.headlineLarge, color = GoldAccent)
                                Text("Total Scans", style = MaterialTheme.typography.labelSmall, color = WarmMuted)
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("${settings.scriptsIdentified}", style = MaterialTheme.typography.headlineLarge, color = CyanAccent)
                                Text("Scripts Identified", style = MaterialTheme.typography.labelSmall, color = WarmMuted)
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("${(settings.accuracyRate * 100).toInt()}%", style = MaterialTheme.typography.headlineLarge, color = VerifiedJade)
                                Text("Accuracy", style = MaterialTheme.typography.labelSmall, color = WarmMuted)
                            }
                        }
                    }
                }

                // Achievement Badges
                item {
                    HistoriqCard {
                        SectionHeader(title = "Achievement Badges", icon = Icons.Filled.AutoAwesome)
                        Spacer(modifier = Modifier.height(10.dp))
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            items(uiState.achievementBadges) { badge ->
                                Surface(
                                    color = if (badge.isUnlocked) GlassSurfaceElevated else GlassSurfaceDark,
                                    shape = RoundedCornerShape(14.dp),
                                    border = BorderStroke(1.dp, if (badge.isUnlocked) GoldAccent else GlassBorderGold),
                                    modifier = Modifier.width(130.dp),
                                ) {
                                    Column(modifier = Modifier.padding(10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                                        Icon(Icons.Filled.AutoAwesome, contentDescription = null, tint = if (badge.isUnlocked) GoldAccent else WarmMuted)
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(badge.title, style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold), color = CreamWhite, textAlign = TextAlign.Center)
                                        Text(badge.description, style = MaterialTheme.typography.labelSmall, color = WarmMuted, textAlign = TextAlign.Center, maxLines = 2)
                                    }
                                }
                            }
                        }
                    }
                }

                // Preferences & Toggles
                item {
                    HistoriqCard {
                        SectionHeader(title = "App Preferences", icon = Icons.Filled.Language)
                        Spacer(modifier = Modifier.height(8.dp))

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text("Language", style = MaterialTheme.typography.bodyLarge, color = CreamWhite)
                            Row {
                                FilterChip(
                                    selected = settings.appLanguage == "English",
                                    onClick = { onSelectLanguage("English") },
                                    label = { Text("English") },
                                    colors = FilterChipDefaults.filterChipColors(selectedContainerColor = GoldAccent, selectedLabelColor = ObsidianBlack),
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                FilterChip(
                                    selected = settings.appLanguage == "Tamil",
                                    onClick = { onSelectLanguage("Tamil") },
                                    label = { Text("தமிழ்") },
                                    colors = FilterChipDefaults.filterChipColors(selectedContainerColor = CyanAccent, selectedLabelColor = ObsidianBlack),
                                )
                            }
                        }

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text("Voice Read-Aloud", style = MaterialTheme.typography.bodyLarge, color = CreamWhite)
                            Switch(checked = settings.voiceResponsesEnabled, onCheckedChange = { onToggleVoice() }, colors = SwitchDefaults.colors(checkedThumbColor = GoldAccent))
                        }

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text("Notifications", style = MaterialTheme.typography.bodyLarge, color = CreamWhite)
                            Switch(checked = settings.notificationsEnabled, onCheckedChange = { onToggleNotifications() }, colors = SwitchDefaults.colors(checkedThumbColor = GoldAccent))
                        }

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                            Text("Dark Theme Glassmorphism", style = MaterialTheme.typography.bodyLarge, color = CreamWhite)
                            Switch(checked = settings.darkModeEnabled, onCheckedChange = { onToggleDarkMode() }, colors = SwitchDefaults.colors(checkedThumbColor = GoldAccent))
                        }
                    }
                }

                item {
                    GoldOutlinedButton("Sign Out", onClick = onLogout, icon = Icons.AutoMirrored.Filled.Logout)
                }
            }
        }
    }
}
