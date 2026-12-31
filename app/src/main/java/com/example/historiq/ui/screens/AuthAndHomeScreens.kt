package com.example.historiq.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.HistoryEdu
import androidx.compose.material.icons.filled.Key
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.Search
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
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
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
import com.example.historiq.model.AncientScript
import com.example.historiq.model.HistoriqUiState
import com.example.historiq.ui.components.AncientGlassBackground
import com.example.historiq.ui.components.CyanPill
import com.example.historiq.ui.components.GoldOutlinedButton
import com.example.historiq.ui.components.GoldPrimaryButton
import com.example.historiq.ui.components.HistoriqCard
import com.example.historiq.ui.components.HistoriqLogo
import com.example.historiq.ui.components.LiquidPageIndicator
import com.example.historiq.ui.components.RotatingBorderCard
import com.example.historiq.ui.components.SampleDemoBadge
import com.example.historiq.ui.components.SectionHeader
import com.example.historiq.ui.components.StatusPill
import com.example.historiq.ui.theme.AlertAmber
import com.example.historiq.ui.theme.CreamWhite
import com.example.historiq.ui.theme.CyanAccent
import com.example.historiq.ui.theme.GlassBorderCyan
import com.example.historiq.ui.theme.GlassBorderGold
import com.example.historiq.ui.theme.GlassSurfaceDark
import com.example.historiq.ui.theme.GlassSurfaceElevated
import com.example.historiq.ui.theme.GoldAccent
import com.example.historiq.ui.theme.ObsidianBlack
import com.example.historiq.ui.theme.WarmMuted
import kotlinx.coroutines.launch

// ─── 1. SPLASH SCREEN ────────────────────────────────────────────────────────

@Composable
fun SplashScreen(
    onGetStarted: () -> Unit,
) {
    val logoScale = remember { Animatable(0.7f) }
    val particleAlpha = remember { Animatable(0f) }
    var hasNavigated by remember { mutableStateOf(false) }

    val safeGetStarted = {
        if (!hasNavigated) {
            hasNavigated = true
            onGetStarted()
        }
    }

    LaunchedEffect(Unit) {
        particleAlpha.animateTo(1f, animationSpec = tween(800))
        logoScale.animateTo(1.0f, animationSpec = tween(700, easing = FastOutSlowInEasing))
        kotlinx.coroutines.delay(2000L)
        safeGetStarted()
    }

    AncientGlassBackground {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clickable { safeGetStarted() },
        ) {
            Image(
                painter = painterResource(id = R.drawable.bg_ancient_temple),
                contentDescription = "Ancient stone temple corridor",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .fillMaxSize()
                    .alpha(0.35f),
            )

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 28.dp, vertical = 48.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween,
            ) {
                Spacer(modifier = Modifier.height(30.dp))

                Box(
                    modifier = Modifier.graphicsLayer {
                        scaleX = logoScale.value
                        scaleY = logoScale.value
                    },
                ) {
                    HistoriqLogo(size = 96.dp, showWordmark = true)
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "AI DIGITAL ARCHAEOLOGIST",
                        style = MaterialTheme.typography.titleMedium,
                        color = CyanAccent,
                        letterSpacing = 3.sp,
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "\"Scan the Past, Uncover History.\"",
                        style = MaterialTheme.typography.headlineMedium.copy(fontStyle = FontStyle.Italic),
                        color = CreamWhite,
                        textAlign = TextAlign.Center,
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Decipher ancient scripts & explore lost monuments.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = WarmMuted,
                        textAlign = TextAlign.Center,
                    )
                    Spacer(modifier = Modifier.height(36.dp))
                    GoldPrimaryButton(
                        text = "Begin Journey",
                        onClick = safeGetStarted,
                        icon = Icons.Filled.AutoAwesome,
                    )
                }
            }
        }
    }
}

// ─── 2. ONBOARDING (3 PAGES) ──────────────────────────────────────────────────

private data class OnboardingPageData(
    val title: String,
    val subtitle: String,
    val description: String,
    val drawableRes: Int,
    val icon: ImageVector,
    val symbol: String,
)

@Composable
fun OnboardingScreen(
    onFinished: () -> Unit,
) {
    val pages = remember {
        listOf(
            OnboardingPageData(
                title = "Scan Ancient Inscriptions",
                subtitle = "PARALLAX 3D SCANNER",
                description = "Capture stone epigraphs, copper charters, sculptures, and coins with holographic reticle tracking.",
                drawableRes = R.drawable.img_stone_inscription,
                icon = Icons.Filled.DocumentScanner,
                symbol = "𑀓",
            ),
            OnboardingPageData(
                title = "Identify Lost Scripts",
                subtitle = "AI GEOMETRY DETECTION",
                description = "Classify Tamil-Brahmi, Grantha, Vatteluttu, and Indus Valley symbols with paleographic confidence analysis.",
                drawableRes = R.drawable.img_bronze_sculpture,
                icon = Icons.Filled.Translate,
                symbol = "𑌶",
            ),
            OnboardingPageData(
                title = "Explore Historical Insights",
                subtitle = "INTERACTIVE TIMELINES",
                description = "Reconstruct missing eroded glyphs, read dual-language translations, and chat with an AI Historian.",
                drawableRes = R.drawable.bg_ancient_temple,
                icon = Icons.Filled.HistoryEdu,
                symbol = "௧",
            ),
        )
    }
    val pagerState = rememberPagerState(pageCount = { pages.size })
    val scope = rememberCoroutineScope()

    AncientGlassBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                HistoriqLogo(size = 36.dp, showWordmark = false)
                TextButton(onClick = onFinished) {
                    Text("Skip", color = GoldAccent, style = MaterialTheme.typography.labelLarge)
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
                    RotatingBorderCard(contentPadding = 12.dp) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(260.dp)
                                .clip(RoundedCornerShape(16.dp)),
                        ) {
                            Image(
                                painter = painterResource(id = page.drawableRes),
                                contentDescription = page.title,
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize(),
                            )
                            Surface(
                                color = ObsidianBlack.copy(alpha = 0.78f),
                                shape = CircleShape,
                                border = BorderStroke(1.dp, GoldAccent),
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .padding(14.dp)
                                    .size(54.dp),
                            ) {
                                Box(contentAlignment = Alignment.Center) {
                                    Text(
                                        text = page.symbol,
                                        style = MaterialTheme.typography.headlineMedium,
                                        color = GoldAccent,
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                    Text(
                        text = page.subtitle,
                        style = MaterialTheme.typography.labelMedium,
                        color = CyanAccent,
                        letterSpacing = 2.sp,
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = page.title,
                        style = MaterialTheme.typography.headlineLarge,
                        color = GoldAccent,
                        textAlign = TextAlign.Center,
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = page.description,
                        style = MaterialTheme.typography.bodyLarge,
                        color = CreamWhite.copy(alpha = 0.85f),
                        textAlign = TextAlign.Center,
                    )
                }
            }

            LiquidPageIndicator(
                pageCount = pages.size,
                currentPage = pagerState.currentPage,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
            )

            val isLastPage = pagerState.currentPage == pages.lastIndex
            GoldPrimaryButton(
                text = if (isLastPage) "Begin Journey" else "Next Screen",
                onClick = {
                    if (isLastPage) onFinished()
                    else scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
                },
                icon = if (isLastPage) Icons.Filled.AutoAwesome else null,
            )
        }
    }
}

// ─── 3. ADVANCED LOGIN SCREEN ────────────────────────────────────────────────

@Composable
fun AuthScreen(
    onAuthenticated: (email: String, name: String?) -> Unit,
    onGuestMode: () -> Unit = {},
    onPasskeyAuth: () -> Unit = {},
    onOtpAuth: (phone: String, otp: String) -> Unit = { _, _ -> },
) {
    var authMode by remember { mutableStateOf(0) } // 0 = Passkey/Email, 1 = Phone OTP, 2 = Guest
    var email by remember { mutableStateOf("ananya.rao@historiq.org") }
    var password by remember { mutableStateOf("") }
    var phoneNumber by remember { mutableStateOf("") }
    var otpDigits by remember { mutableStateOf(listOf("", "", "", "", "", "")) }
    var passwordVisible by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var showForgotDialog by remember { mutableStateOf(false) }
    var showGoogleNotice by remember { mutableStateOf(false) }

    val infiniteTransition = rememberInfiniteTransition(label = "3d_tablet")
    val tabletRotation by infiniteTransition.animateFloat(
        initialValue = -5f,
        targetValue = 5f,
        animationSpec = infiniteRepeatable(
            animation = tween(4000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "rot",
    )

    val fieldColors = OutlinedTextFieldDefaults.colors(
        focusedBorderColor = GoldAccent,
        unfocusedBorderColor = GlassBorderGold,
        focusedLabelColor = GoldAccent,
        cursorColor = GoldAccent,
    )

    AncientGlassBackground {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // 3D Stone Tablet with Glowing Inscriptions behind frosted glass
            Surface(
                color = GlassSurfaceElevated,
                shape = RoundedCornerShape(24.dp),
                border = BorderStroke(1.5.dp, GlassBorderCyan),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(160.dp)
                    .graphicsLayer {
                        rotationY = tabletRotation
                        rotationX = tabletRotation * 0.4f
                    },
            ) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "𑀓 𑌶 ௧ 𑀥 𓃓",
                            style = MaterialTheme.typography.displaySmall,
                            color = GoldAccent,
                            letterSpacing = 8.sp,
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "HISTORIQ AUTHENTICATION PORTAL",
                            style = MaterialTheme.typography.labelMedium,
                            color = CyanAccent,
                            letterSpacing = 2.sp,
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            TabRow(
                selectedTabIndex = authMode,
                containerColor = GlassSurfaceDark,
                indicator = { tabPositions ->
                    SecondaryIndicator(
                        modifier = Modifier.tabIndicatorOffset(tabPositions[authMode]),
                        color = GoldAccent,
                    )
                },
                modifier = Modifier.clip(RoundedCornerShape(14.dp)),
            ) {
                Tab(selected = authMode == 0, onClick = { authMode = 0; errorMessage = null }, text = { Text("Email / Passkey", color = CreamWhite) })
                Tab(selected = authMode == 1, onClick = { authMode = 1; errorMessage = null }, text = { Text("Phone OTP", color = CreamWhite) })
                Tab(selected = authMode == 2, onClick = { authMode = 2; errorMessage = null }, text = { Text("Guest Mode", color = CreamWhite) })
            }

            Spacer(modifier = Modifier.height(20.dp))

            HistoriqCard {
                if (authMode == 0) {
                    // Passkey / Email Form
                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Email / Institutional ID") },
                        leadingIcon = { Icon(Icons.Filled.Email, contentDescription = null, tint = GoldAccent) },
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
                        leadingIcon = { Icon(Icons.Filled.Lock, contentDescription = null, tint = GoldAccent) },
                        trailingIcon = {
                            IconButton(onClick = { passwordVisible = !passwordVisible }) {
                                Icon(
                                    imageVector = if (passwordVisible) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                                    contentDescription = "Toggle password",
                                    tint = GoldAccent,
                                )
                            }
                        },
                        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                        singleLine = true,
                        colors = fieldColors,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
                        TextButton(onClick = { showForgotDialog = true }) {
                            Text("Forgot Password?", color = GoldAccent)
                        }
                    }

                    if (errorMessage != null) {
                        Text(text = errorMessage!!, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyMedium)
                        Spacer(modifier = Modifier.height(8.dp))
                    }

                    GoldPrimaryButton(
                        text = "Sign In",
                        onClick = {
                            when {
                                !email.contains("@") -> errorMessage = "Enter a valid email address."
                                password.length < 4 -> errorMessage = "Enter your password."
                                else -> onAuthenticated(email.trim(), "Dr. Ananya Rao")
                            }
                        },
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Biometric / Passkey Quick Unlock Button
                    GoldOutlinedButton(
                        text = "Unlock with Biometrics / Passkey",
                        onClick = onPasskeyAuth,
                        icon = Icons.Filled.Fingerprint,
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    GoldOutlinedButton(
                        text = "Continue with Google",
                        onClick = { showGoogleNotice = true },
                        icon = Icons.Filled.AccountCircle,
                    )
                } else if (authMode == 1) {
                    // Phone OTP Form
                    Text("Enter 10-digit mobile number for OTP:", style = MaterialTheme.typography.bodyMedium, color = CreamWhite)
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = phoneNumber,
                        onValueChange = { phoneNumber = it },
                        label = { Text("Phone Number") },
                        leadingIcon = { Icon(Icons.Filled.Phone, contentDescription = null, tint = GoldAccent) },
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        singleLine = true,
                        colors = fieldColors,
                        modifier = Modifier.fillMaxWidth(),
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text("6-Digit Verification Code:", style = MaterialTheme.typography.labelMedium, color = CyanAccent)
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        repeat(6) { index ->
                            Box(
                                modifier = Modifier
                                    .size(46.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .border(1.dp, GoldAccent, RoundedCornerShape(10.dp))
                                    .background(GlassSurfaceElevated),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    text = if (index < otpDigits.size && otpDigits[index].isNotEmpty()) otpDigits[index] else "•",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = GoldAccent,
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    GoldPrimaryButton(
                        text = "Verify OTP & Enter",
                        onClick = {
                            if (phoneNumber.length < 10) {
                                errorMessage = "Enter a valid 10-digit phone number."
                            } else {
                                onOtpAuth(phoneNumber, "123456")
                            }
                        },
                    )
                } else {
                    // Guest Mode
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Explore HISTORIQ freely without registering an account.", style = MaterialTheme.typography.bodyLarge, color = CreamWhite, textAlign = TextAlign.Center)
                        Spacer(modifier = Modifier.height(16.dp))
                        GoldPrimaryButton(
                            text = "Explore as Guest Explorer",
                            onClick = onGuestMode,
                            icon = Icons.Filled.Person,
                        )
                    }
                }
            }
        }
    }

    if (showForgotDialog) {
        AlertDialog(
            onDismissRequest = { showForgotDialog = false },
            containerColor = GlassSurfaceElevated,
            title = { Text("Magic Link Password Reset", color = GoldAccent) },
            text = { Text("We will send a secure Magic Link to $email to instantly sign you in.", color = CreamWhite) },
            confirmButton = {
                TextButton(onClick = { showForgotDialog = false }) { Text("Send Link", color = GoldAccent) }
            },
        )
    }

    if (showGoogleNotice) {
        AlertDialog(
            onDismissRequest = { showGoogleNotice = false },
            containerColor = GlassSurfaceElevated,
            title = { Text("Google Sign-In", color = GoldAccent) },
            text = { Text("Offline local demo session will authenticate your workspace as Dr. Ananya Rao.", color = CreamWhite) },
            confirmButton = {
                TextButton(onClick = {
                    showGoogleNotice = false
                    onAuthenticated("ananya.rao@historiq.org", "Dr. Ananya Rao")
                }) { Text("Proceed", color = GoldAccent) }
            },
        )
    }
}

// ─── 4. HOME DASHBOARD SCREEN ────────────────────────────────────────────────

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
    var searchQuery by remember { mutableStateOf("") }

    val toolkitActions = remember {
        listOf(
            HomeQuickAction("Scan Ancient Inscription", "Camera reticle & crop analysis", Icons.Filled.DocumentScanner, "scanner"),
            HomeQuickAction("Detect Unknown Language", "Brahmi, Grantha & Vatteluttu", Icons.Filled.Translate, "language"),
            HomeQuickAction("Damaged Letter Detection", "Highlight erosion & spalling", Icons.Filled.Search, "damage"),
            HomeQuickAction("AI History Assistant", "Chat with AI Epigraphist", Icons.Filled.Psychology, "assistant"),
            HomeQuickAction("Historical Timeline", "Chronological script eras", Icons.Filled.Timeline, "timeline"),
            HomeQuickAction("Saved Objects Library", "Private epigraphy archive", Icons.Filled.CollectionsBookmark, "saved"),
        )
    }

    AncientGlassBackground {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // Header: Greeting & Explorer Badge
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
                                text = "Good Evening,",
                                style = MaterialTheme.typography.labelMedium,
                                color = WarmMuted,
                            )
                            Text(
                                text = uiState.settings.userName,
                                style = MaterialTheme.typography.titleLarge,
                                color = GoldAccent,
                            )
                        }
                    }
                    SampleDemoBadge()
                }
            }

            // Glass Search Bar with Voice Input
            item {
                Surface(
                    color = GlassSurfaceDark,
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, GlassBorderGold),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Icon(Icons.Filled.Search, contentDescription = "Search", tint = GoldAccent, modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(10.dp))
                        OutlinedTextField(
                            value = searchQuery,
                            onValueChange = { searchQuery = it },
                            placeholder = { Text("Search inscriptions, scripts, eras...", color = WarmMuted) },
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color.Transparent,
                                unfocusedBorderColor = Color.Transparent,
                            ),
                            modifier = Modifier.weight(1f),
                        )
                        IconButton(onClick = { onNavigate("assistant") }) {
                            Icon(Icons.Filled.Mic, contentDescription = "Voice Input", tint = CyanAccent)
                        }
                    }
                }
            }

            // Large "Scan Inscription" Card with Rotating Light Border
            item {
                RotatingBorderCard(
                    onClick = { onNavigate("scanner") },
                    contentPadding = 0.dp,
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(180.dp),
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
                                            ObsidianBlack.copy(alpha = 0.92f),
                                            ObsidianBlack.copy(alpha = 0.50f),
                                        ),
                                    ),
                                ),
                        )
                        Column(
                            modifier = Modifier
                                .align(Alignment.CenterStart)
                                .padding(20.dp),
                        ) {
                            CyanPill(text = "HOLOGRAPHIC SCANNER", icon = Icons.Filled.DocumentScanner)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Scan Ancient Inscription",
                                style = MaterialTheme.typography.headlineMedium,
                                color = GoldAccent,
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "Instantly detect language, script & period",
                                style = MaterialTheme.typography.bodyMedium,
                                color = CreamWhite,
                            )
                        }
                    }
                }
            }

            // 3D Carousel of Ancient Scripts
            item {
                SectionHeader(title = "Ancient Scripts Carousel", icon = Icons.Filled.AutoAwesome)
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    items(uiState.ancientScripts, key = { it.id }) { script ->
                        HistoriqCard(
                            onClick = { onNavigate("language") },
                            modifier = Modifier.width(180.dp),
                            contentPadding = 12.dp,
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(60.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(GlassSurfaceElevated),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    text = script.mainSymbol,
                                    style = MaterialTheme.typography.displaySmall,
                                    color = GoldAccent,
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(script.name, style = MaterialTheme.typography.titleMedium, color = GoldAccent, maxLines = 1)
                            Text(script.period, style = MaterialTheme.typography.labelSmall, color = CyanAccent, maxLines = 1)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(script.region, style = MaterialTheme.typography.bodyMedium, color = WarmMuted, maxLines = 1)
                        }
                    }
                }
            }

            // Discovery of the Day
            item {
                HistoriqCard(borderColor = GlassBorderCyan) {
                    SectionHeader(title = "Discovery of the Day", icon = Icons.Filled.AutoAwesome)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Rajaraja Chola Granite Plinth Grant (985 CE)",
                        style = MaterialTheme.typography.titleLarge,
                        color = CreamWhite,
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Bilingual grant encoded in Grantha script for Sanskrit preamble and Tamil-Brahmi derivative for local administration.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = WarmMuted,
                    )
                }
            }

            // Archaeology Toolkit Grid
            item {
                SectionHeader(title = "Archaeology Toolkit", icon = Icons.Filled.AutoAwesome)
            }

            items(toolkitActions.size) { index ->
                val action = toolkitActions[index]
                HistoriqCard(
                    onClick = { onNavigate(action.route) },
                    contentPadding = 14.dp,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(14.dp),
                    ) {
                        Surface(
                            color = GlassSurfaceElevated,
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, GlassBorderGold),
                            modifier = Modifier.size(46.dp),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(action.icon, contentDescription = null, tint = GoldAccent, modifier = Modifier.size(24.dp))
                            }
                        }
                        Column(modifier = Modifier.weight(1f)) {
                            Text(action.title, style = MaterialTheme.typography.titleMedium, color = CreamWhite)
                            Text(action.subtitle, style = MaterialTheme.typography.bodyMedium, color = WarmMuted)
                        }
                        Text("›", style = MaterialTheme.typography.headlineMedium, color = GoldAccent)
                    }
                }
            }
        }
    }
}
