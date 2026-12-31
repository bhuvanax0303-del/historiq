package com.example.historiq

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.historiq.ui.components.HistoriqBottomBar
import com.example.historiq.ui.screens.AiAssistantScreen
import com.example.historiq.ui.screens.AuthScreen
import com.example.historiq.ui.screens.DamagedLetterDetectionScreen
import com.example.historiq.ui.screens.HistoricalInformationScreen
import com.example.historiq.ui.screens.HistoricalTimelineScreen
import com.example.historiq.ui.screens.HomeDashboardScreen
import com.example.historiq.ui.screens.ImageEnhancementScreen
import com.example.historiq.ui.screens.LanguageDetectionScreen
import com.example.historiq.ui.screens.ObjectIdentificationScreen
import com.example.historiq.ui.screens.OnboardingScreen
import com.example.historiq.ui.screens.ProfileSettingsScreen
import com.example.historiq.ui.screens.SavedObjectsScreen
import com.example.historiq.ui.screens.ScannerScreen
import com.example.historiq.ui.screens.SplashScreen
import com.example.historiq.ui.screens.TextRestorationScreen
import com.example.historiq.ui.screens.TranslationScreen
import com.example.historiq.ui.theme.HISTORIQTheme
import com.example.historiq.viewmodel.HistoriqViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: HistoriqViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()

            HISTORIQTheme(darkTheme = uiState.settings.darkModeEnabled) {
                HistoriqApp(viewModel = viewModel)
            }
        }
    }
}

private val BOTTOM_BAR_ROUTES = setOf("home", "saved", "scanner", "assistant", "profile")

@Composable
private fun HistoriqApp(viewModel: HistoriqViewModel) {
    val navController = rememberNavController()
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(uiState.statusMessage) {
        val msg = uiState.statusMessage ?: return@LaunchedEffect
        snackbarHostState.showSnackbar(msg)
        viewModel.consumeStatusMessage()
    }

    val back: () -> Unit = { navController.popBackStack() }
    val navigateTopLevel: (String) -> Unit = { route ->
        navController.navigate(route) {
            if (route in BOTTOM_BAR_ROUTES) {
                popUpTo("home") { saveState = true }
                launchSingleTop = true
                restoreState = true
            }
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        bottomBar = {
            if (currentRoute in BOTTOM_BAR_ROUTES) {
                HistoriqBottomBar(
                    currentRoute = currentRoute,
                    onNavigate = navigateTopLevel,
                )
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "splash",
            modifier = Modifier.padding(innerPadding),
        ) {
            // Screen 1: Splash
            composable("splash") {
                SplashScreen(
                    onGetStarted = {
                        navController.navigate("onboarding") {
                            popUpTo("splash") { inclusive = true }
                        }
                    },
                )
            }
            // Screen 2: Onboarding
            composable("onboarding") {
                OnboardingScreen(
                    onFinished = {
                        navController.navigate("auth") {
                            popUpTo("onboarding") { inclusive = true }
                        }
                    },
                )
            }
            // Screen 3: Advanced Login
            composable("auth") {
                AuthScreen(
                    onAuthenticated = { email, name ->
                        viewModel.signIn(email, name)
                        navController.navigate("home") {
                            popUpTo("auth") { inclusive = true }
                        }
                    },
                    onGuestMode = {
                        viewModel.signInAsGuest()
                        navController.navigate("home") {
                            popUpTo("auth") { inclusive = true }
                        }
                    },
                    onPasskeyAuth = {
                        viewModel.signInWithPasskey()
                        navController.navigate("home") {
                            popUpTo("auth") { inclusive = true }
                        }
                    },
                    onOtpAuth = { phone, otp ->
                        viewModel.signInWithOtp(phone, otp)
                        navController.navigate("home") {
                            popUpTo("auth") { inclusive = true }
                        }
                    },
                )
            }
            // Screen 4: Home Dashboard
            composable("home") {
                HomeDashboardScreen(
                    uiState = uiState,
                    onNavigate = navigateTopLevel,
                )
            }
            // Screen 5: Ancient Object Scanner
            composable("scanner") {
                ScannerScreen(
                    uiState = uiState,
                    onGalleryImageSelected = viewModel::selectGalleryImage,
                    onScanAndAnalyze = {
                        viewModel.runScanAnalysis {
                            navController.navigate("object_id")
                        }
                    },
                    onBack = back,
                )
            }
            // Screen 6: Object Identification
            composable("object_id") {
                ObjectIdentificationScreen(
                    uiState = uiState,
                    onContinueToLanguage = { navController.navigate("language") },
                    onBack = back,
                )
            }
            // Screen 7: AI Language Detection
            composable("language") {
                LanguageDetectionScreen(
                    uiState = uiState,
                    onContinueToDamage = { navController.navigate("damage") },
                    onBack = back,
                )
            }
            // Screen 8: Damaged Letter Detection
            composable("damage") {
                DamagedLetterDetectionScreen(
                    uiState = uiState,
                    onToggleOverlay = viewModel::toggleDamageOverlay,
                    onSelectFilter = viewModel::setDamageFilter,
                    onToggleEnhancedTextMode = viewModel::toggleEnhancedTextMode,
                    onToggleMissingSuggestions = viewModel::toggleMissingSuggestions,
                    onOpenImageComparison = { navController.navigate("enhance") },
                    onContinueToRestoration = { navController.navigate("restoration") },
                    onBack = back,
                )
            }
            // Screen 9: AI Text Restoration
            composable("restoration") {
                TextRestorationScreen(
                    uiState = uiState,
                    onContinueToTranslation = { navController.navigate("translation") },
                    onBack = back,
                )
            }
            // Screen 10: Translation
            composable("translation") {
                TranslationScreen(
                    uiState = uiState,
                    onContinueToHistoryInfo = { navController.navigate("history_info") },
                    onBack = back,
                )
            }
            // Screen 11: Historical Information & Script Details
            composable("history_info") {
                HistoricalInformationScreen(
                    uiState = uiState,
                    onSaveReport = viewModel::saveActiveReport,
                    onOpenSavedLibrary = { navigateTopLevel("saved") },
                    onBack = back,
                )
            }
            // Screen 12: Image Enhancement
            composable("enhance") {
                ImageEnhancementScreen(
                    uiState = uiState,
                    onUpdateEnhancement = viewModel::updateEnhancement,
                    onReset = viewModel::resetEnhancement,
                    onDownload = viewModel::markEnhancementSaved,
                    onBack = back,
                )
            }
            // Screen 13: AI History Guide
            composable("assistant") {
                AiAssistantScreen(
                    uiState = uiState,
                    onSendMessage = viewModel::sendChatMessage,
                    onClearChat = viewModel::clearChatHistory,
                    onBack = back,
                )
            }
            // Screen 14: Historical Timeline
            composable("timeline") {
                HistoricalTimelineScreen(uiState = uiState)
            }
            // Screen 15: Saved Objects & Library
            composable("saved") {
                SavedObjectsScreen(
                    uiState = uiState,
                    onViewReport = { report ->
                        viewModel.openSavedReport(report)
                        navController.navigate("history_info")
                    },
                    onDeleteReport = viewModel::deleteSavedReport,
                    onStartScan = { navController.navigate("scanner") },
                )
            }
            // Screen 16: Profile & Settings
            composable("profile") {
                ProfileSettingsScreen(
                    uiState = uiState,
                    onUpdateProfile = viewModel::updateProfile,
                    onSelectLanguage = viewModel::setAppLanguage,
                    onToggleVoice = viewModel::toggleVoiceResponses,
                    onToggleNotifications = viewModel::toggleNotifications,
                    onToggleDarkMode = viewModel::toggleDarkMode,
                    onLogout = {
                        viewModel.logout()
                        navController.navigate("auth") {
                            popUpTo("home") { inclusive = true }
                        }
                    },
                )
            }
        }
    }
}
