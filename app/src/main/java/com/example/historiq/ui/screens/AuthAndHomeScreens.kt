package com.example.historiq.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CollectionsBookmark
import androidx.compose.material.icons.filled.DocumentScanner
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.FindInPage
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Timeline
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults.SecondaryIndicator
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.historiq.R
import com.example.historiq.model.HistoriqUiState
import com.example.historiq.ui.components.GoldOutlinedButton
import com.example.historiq.ui.components.GoldPrimaryButton
import com.example.historiq.ui.components.HistoriqCard
import com.example.historiq.ui.components.HistoriqLogo
import com.example.historiq.ui.components.SampleDemoBadge
import com.example.historiq.ui.components.SectionHeader
import com.example.historiq.ui.theme.AntiqueGold
import com.example.historiq.ui.theme.CreamWhite
import com.example.historiq.ui.theme.ObsidianBlack
import com.example.historiq.ui.theme.WarmMuted
import kotlinx.coroutines.launch

// ─── Screen 1: Splash Screen ─────────────────────────────────────────────────

@Composable
fun SplashScreen(
    onGetStarted: () -> Unit,
) {
    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.bg_ancient_temple),
            contentDescription = "Ancient stone temple corridor",
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            ObsidianBlack.copy(alpha = 0.45f),
                            ObsidianBlack.copy(alpha = 0.55f),
                            ObsidianBlack.copy(alpha = 0.96f),
                        ),
                    ),
                ),
        )
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp, vertical = 48.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween,
        ) {
            Spacer(modifier = Modifier.height(24.dp))
            HistoriqLogo(size = 86.dp, showWordmark = true)
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "AI Digital Archaeologist",
                    style = MaterialTheme.typography.titleMedium,
                    color = AntiqueGold,
                    letterSpacing = 1.6.sp,
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "\"Scan the Past, Discover the History.\"",
                    style = MaterialTheme.typography.headlineMedium.copy(fontStyle = FontStyle.Italic),
                    color = CreamWhite,
                    textAlign = TextAlign.Center,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Uncover the Past, One Scan at a Time.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = WarmMuted,
                    textAlign = TextAlign.Center,
                )
                Spacer(modifier = Modifier.height(32.dp))
                GoldPrimaryButton(
                    text = "Get Started",
                    onClick = onGetStarted,
                    icon = Icons.Filled.AutoAwesome,
                )
            }
        }
    }
}

// ─── Screen 2: Onboarding (3 Pages) ──────────────────────────────────────────

private data class OnboardingPageData(
    val title: String,
    val description: String,
    val drawableRes: Int,
    val icon: ImageVector,
)

@Composable
fun OnboardingScreen(
    onFinished: () -> Unit,
) {
    val pages = remember {
        listOf(
            OnboardingPageData(
                title = "Discover Ancient Objects",
                description = "Capture temple stone inscriptions, sculptures, manuscripts, copper plates, coins, and artifacts for AI-assisted identification.",
                drawableRes = R.drawable.img_bronze_sculpture,
                icon = Icons.Filled.DocumentScanner,
            ),
            OnboardingPageData(
                title = "Detect Unknown Languages",
                description = "Analyze Tamil-Brahmi, Grantha, and related ancient scripts while clearly distinguishing script geometry from language meaning.",
                drawableRes = R.drawable.img_stone_inscription,
                icon = Icons.Filled.Translate,
            ),
            OnboardingPageData(
                title = "Explore Hidden Historical Information",
                description = "Highlight damaged letters, review tentative AI restorations transparently, and read rich historical timelines and context.",
                drawableRes = R.drawable.bg_ancient_temple,
                icon = Icons.Filled.HistoryEdu,
            ),
        )
    }
    val pagerState = rememberPagerState(pageCount = { pages.size })
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End,
        ) {
            TextButton(onClick = onFinished) {
                Text("Skip", color = MaterialTheme.colorScheme.primary)
            }
        }
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.weight(1f),
        ) { pageIndex ->
            val page = pages[pageIndex]
            Column(
                modifier = Modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(300.dp)
                        .clip(RoundedCornerShape(24.dp)),
                ) {
                    Image(
                        painter = painterResource(id = page.drawableRes),
                        contentDescription = page.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize(),
                    )
                    Surface(
                        color = ObsidianBlack.copy(alpha = 0.72f),
                        shape = CircleShape,
                        border = BorderStroke(1.dp, AntiqueGold),
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(16.dp)
                            .size(52.dp),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = page.icon,
                                contentDescription = null,
                                tint = AntiqueGold,
                                modifier = Modifier.size(26.dp),
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(28.dp))
                Text(
                    text = page.title,
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center,
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = page.description,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                )
            }
        }
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 18.dp),
            horizontalArrangement = Arrangement.Center,
        ) {
            repeat(pages.size) { index ->
                val selected = pagerState.currentPage == index
                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .height(8.dp)
                        .width(if (selected) 26.dp else 8.dp)
                        .clip(CircleShape)
                        .background(
                            if (selected) MaterialTheme.colorScheme.primary
                            else MaterialTheme.colorScheme.outline,
                        ),
                )
            }
        }
        val isLastPage = pagerState.currentPage == pages.lastIndex
        GoldPrimaryButton(
            text = if (isLastPage) "Get Started" else "Next",
            onClick = {
                if (isLastPage) onFinished()
                else scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
            },
        )
    }
}

// ─── Screen 3: Login & Registration ──────────────────────────────────────────

@Composable
fun AuthScreen(
    onAuthenticated: (email: String, name: String?) -> Unit,
) {
    var selectedTab by remember { mutableStateOf(0) } // 0 = Login, 1 = Sign Up
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("ananya.rao@historiq.org") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var showForgotDialog by remember { mutableStateOf(false) }
    var showGoogleNotice by remember { mutableStateOf(false) }

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = MaterialTheme.colorScheme.primary,
        unfocusedBorderColor = MaterialTheme.colorScheme.outline,
        focusedLabelColor = MaterialTheme.colorScheme.primary,
        cursorColor = MaterialTheme.colorScheme.primary,
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(modifier = Modifier.height(12.dp))
        HistoriqLogo(size = 64.dp, showWordmark = true)
        Spacer(modifier = Modifier.height(8.dp))
        SampleDemoBadge()
        Spacer(modifier = Modifier.height(22.dp))

        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = MaterialTheme.colorScheme.surface,
            indicator = { tabPositions ->
                SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                    color = MaterialTheme.colorScheme.primary,
                )
            },
            modifier = Modifier.clip(RoundedCornerShape(12.dp)),
        ) {
            Tab(
                selected = selectedTab == 0,
                onClick = {
                    selectedTab = 0
                    errorMessage = null
                },
                text = { Text("Login") },
            )
            Tab(
                selected = selectedTab == 1,
                onClick = {
                    selectedTab = 1
                    errorMessage = null
                },
                text = { Text("Sign Up") },
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        HistoriqCard {
            if (selectedTab == 1) {
                OutlinedTextField(
                    value = fullName,
                    onValueChange = { fullName = it },
                    label = { Text("Full Name") },
                    leadingIcon = { Icon(Icons.Filled.Person, contentDescription = null) },
                    singleLine = true,
                    colors = fieldColors,
                    modifier = Modifier.fillMaxWidth(),
                )
                Spacer(modifier = Modifier.height(12.dp))
            }
            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email Address") },
                leadingIcon = { Icon(Icons.Filled.Email, contentDescription = null) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                singleLine = true,
                colors = fieldColors,
                modifier = Modifier.fillMaxWidth(),
            )
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = password,
                onValueChange = { password = it },
                label = { Text("Password") },
                leadingIcon = { Icon(Icons.Filled.Lock, contentDescription = null) },
                trailingIcon = {
                    IconButton(onClick = { passwordVisible = !passwordVisible }) {
                        Icon(
                            imageVector = if (passwordVisible) Icons.Filled.VisibilityOff
                            else Icons.Filled.Visibility,
                            contentDescription = "Toggle password visibility",
                        )
                    }
                },
                visualTransformation = if (passwordVisible) VisualTransformation.None
                else PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                singleLine = true,
                colors = fieldColors,
                modifier = Modifier.fillMaxWidth(),
            )
            if (selectedTab == 1) {
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    label = { Text("Confirm Password") },
                    leadingIcon = { Icon(Icons.Filled.Lock, contentDescription = null) },
                    visualTransformation = if (passwordVisible) VisualTransformation.None
                    else PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    singleLine = true,
                    colors = fieldColors,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
            if (selectedTab == 0) {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
                    TextButton(onClick = { showForgotDialog = true }) {
                        Text("Forgot Password?", color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
            if (errorMessage != null) {
                Text(
                    text = errorMessage!!,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium,
                )
                Spacer(modifier = Modifier.height(8.dp))
            }
            Spacer(modifier = Modifier.height(8.dp))
            GoldPrimaryButton(
                text = if (selectedTab == 0) "Login" else "Sign Up",
                onClick = {
                    when {
                        !email.contains("@") -> errorMessage = "Enter a valid email address."
                        password.length < 6 -> errorMessage = "Password must be at least 6 characters."
                        selectedTab == 1 && password != confirmPassword ->
                            errorMessage = "Passwords do not match."
                        else -> onAuthenticated(email.trim(), fullName.trim().ifBlank { null })
                    }
                },
            )
            Spacer(modifier = Modifier.height(12.dp))
            GoldOutlinedButton(
                text = "Continue with Google",
                onClick = { showGoogleNotice = true },
                icon = Icons.Filled.AccountCircle,
            )
        }
    }

    if (showForgotDialog) {
        AlertDialog(
            onDismissRequest = { showForgotDialog = false },
            containerColor = MaterialTheme.colorScheme.surface,
            title = { Text("Reset Password") },
            text = {
                Text(
                    "Password reset requires a connected backend auth service. In this demo build, use any valid email and 6+ character password to explore HISTORIQ.",
                )
            },
            confirmButton = {
                TextButton(onClick = { showForgotDialog = false }) { Text("OK") }
            },
        )
    }

    if (showGoogleNotice) {
        AlertDialog(
            onDismissRequest = { showGoogleNotice = false },
            containerColor = MaterialTheme.colorScheme.surface,
            title = { Text("Google Sign-In") },
            text = {
                Text(
                    "Live Google Credential Manager sign-in is not configured in this offline demo. Continue with a local demo session instead?",
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    showGoogleNotice = false
                    onAuthenticated("ananya.rao@historiq.org", "Dr. Ananya Rao")
                }) { Text("Use Demo Session") }
            },
            dismissButton = {
                TextButton(onClick = { showGoogleNotice = false }) { Text("Cancel") }
            },
        )
    }
}

// ─── Screen 4: Home Dashboard ────────────────────────────────────────────────

private data class HomeQuickAction(
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val route: String,
)

@Composable
fun HomeDashboardScreen(
    uiState: HistoriqUiState,
    onNavigate: (String) -> Unit,
) {
    val actions = remember {
        listOf(
            HomeQuickAction("Scan Ancient Object", "Capture or upload artifact", Icons.Filled.DocumentScanner, "scanner"),
            HomeQuickAction("Detect Unknown Language", "Tamil-Brahmi & Grantha scripts", Icons.Filled.Translate, "language"),
            HomeQuickAction("Damaged Letter Detection", "Highlight erosion & missing glyphs", Icons.Filled.FindInPage, "damage"),
            HomeQuickAction("Explore History", "Reports, periods & dynasties", Icons.Filled.HistoryEdu, "history_info"),
            HomeQuickAction("AI History Assistant", "Chat & voice historian", Icons.Filled.Psychology, "assistant"),
            HomeQuickAction("Historical Timeline", "Chronological script eras", Icons.Filled.Timeline, "timeline"),
            HomeQuickAction("Saved Objects", "Your research library", Icons.Filled.CollectionsBookmark, "saved"),
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    HistoriqLogo(size = 44.dp, showWordmark = false)
                    Column {
                        Text(
                            text = "Welcome back,",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Text(
                            text = uiState.settings.userName,
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.primary,
                        )
                    }
                }
                SampleDemoBadge()
            }
        }

        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(175.dp)
                    .clip(RoundedCornerShape(20.dp))
                    .clickable { onNavigate("scanner") },
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_stone_inscription),
                    contentDescription = "Scan inscription banner",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.horizontalGradient(
                                colors = listOf(
                                    ObsidianBlack.copy(alpha = 0.90f),
                                    ObsidianBlack.copy(alpha = 0.45f),
                                ),
                            ),
                        ),
                )
                Column(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .padding(20.dp),
                ) {
                    Text(
                        text = "HISTORIQ",
                        style = MaterialTheme.typography.labelLarge,
                        color = AntiqueGold,
                        letterSpacing = 3.sp,
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Uncover the Past,\nOne Scan at a Time.",
                        style = MaterialTheme.typography.headlineMedium,
                        color = CreamWhite,
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Surface(
                        color = AntiqueGold,
                        shape = RoundedCornerShape(50),
                    ) {
                        Text(
                            text = "Start Scanning  →",
                            style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                            color = ObsidianBlack,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 7.dp),
                        )
                    }
                }
            }
        }

        item {
            SectionHeader(title = "Archaeology Toolkit", icon = Icons.Filled.AutoAwesome)
        }

        items(actions.size) { index ->
            val item = actions[index]
            HistoriqCard(
                onClick = { onNavigate(item.route) },
                contentPadding = 14.dp,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.size(46.dp),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier.size(24.dp),
                            )
                        }
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = item.title,
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Text(
                            text = item.subtitle,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Text(
                        text = "›",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.primary,
                    )
                }
            }
        }

        item {
            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}
