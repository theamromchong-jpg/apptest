package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.TrackChanges
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.CountryCatalog
import com.example.data.model.CountryOption
import com.example.data.model.UserProfile
import com.example.ui.components.CefrBadge
import com.example.ui.state.ActiveModal
import com.example.ui.state.AppUiState
import com.example.ui.state.SettingsSection
import com.example.ui.theme.AmberOrange
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.GoldYellow
import com.example.ui.theme.KhmerTextGlow
import com.example.ui.theme.NavyBackground
import com.example.ui.theme.NavyCardBorder
import com.example.ui.theme.NavySurface
import com.example.ui.theme.NavySurfaceVariant
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.NeonEmerald
import com.example.ui.theme.NeonViolet
import com.example.ui.theme.ObsidianDark
import com.example.ui.theme.PurpleLight
import com.example.ui.theme.RoyalPurple
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateBorderSubtle
import com.example.ui.theme.SlateSurface
import com.example.ui.theme.SlateSurfaceVariant
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TextTertiary
import com.example.ui.theme.VividOrange
import com.example.ui.viewmodel.MasteryViewModel

@Composable
fun AccountScreen(
    state: AppUiState,
    viewModel: MasteryViewModel,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isKhmer = state.userProfile.appLanguage == "KM"
    val p = state.userProfile
    var showSignOutDialog by remember { mutableStateOf(false) }

    BackHandler {
        onBack()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianDark)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // TOP APP BAR
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(SlateSurface)
                        .border(1.dp, SlateBorder, CircleShape)
                        .testTag("btn_account_back")
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = TextPrimary,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = if (isKhmer) "👤 គណនីរបស់ខ្ញុំ" else "👤 MY ACCOUNT",
                    color = TextPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Black,
                    letterSpacing = (-0.3).sp
                )
            }

            // Quick Settings Gear
            IconButton(
                onClick = { viewModel.openSettings(SettingsSection.ALL) },
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(SlateSurface)
                    .border(1.dp, SlateBorder, CircleShape)
                    .testTag("btn_account_open_settings")
            ) {
                Icon(
                    Icons.Default.Settings,
                    contentDescription = "Settings",
                    tint = ElectricCyan,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        // MAIN SCROLLABLE CONTENT
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // 1. ACCOUNT HERO CARD
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = SlateSurface),
                    shape = RoundedCornerShape(20.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Avatar DP with vibrant glow border
                        Box(
                            modifier = Modifier
                                .size(80.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.sweepGradient(
                                        listOf(ElectricCyan, NeonViolet, GoldYellow, ElectricCyan)
                                    )
                                )
                                .padding(3.dp)
                                .clip(CircleShape)
                                .background(ObsidianDark),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(text = p.avatarId, fontSize = 42.sp)
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = p.name,
                            color = TextPrimary,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Black,
                            textAlign = TextAlign.Center
                        )

                        Text(
                            text = "@${p.username}",
                            color = ElectricCyan,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "${p.countryFlag} ${p.country}",
                                color = TextSecondary,
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.Medium
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = "•", color = TextTertiary, fontSize = 12.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            CefrBadge(cefr = p.currentCefr)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(text = "➔", color = TextTertiary, fontSize = 11.sp)
                            Spacer(modifier = Modifier.width(4.dp))
                            CefrBadge(cefr = p.targetCefr)
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Stats Row: Streak, XP, Global Rank
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(ObsidianDark)
                                .border(1.dp, SlateBorderSubtle, RoundedCornerShape(12.dp))
                                .padding(vertical = 12.dp, horizontal = 8.dp),
                            horizontalArrangement = Arrangement.SpaceEvenly,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text("🔥", fontSize = 15.sp)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "${p.streakDays}",
                                        color = VividOrange,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Black
                                    )
                                }
                                Text(
                                    text = if (isKhmer) "ថ្ងៃបន្ត" else "STREAK",
                                    color = TextTertiary,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Box(
                                modifier = Modifier
                                    .width(1.dp)
                                    .height(28.dp)
                                    .background(SlateBorderSubtle)
                            )

                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text("⚡", fontSize = 15.sp)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "${p.xp}",
                                        color = GoldYellow,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Black
                                    )
                                }
                                Text(
                                    text = if (isKhmer) "ពិន្ទុ XP" else "TOTAL XP",
                                    color = TextTertiary,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Box(
                                modifier = Modifier
                                    .width(1.dp)
                                    .height(28.dp)
                                    .background(SlateBorderSubtle)
                            )

                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text("🏆", fontSize = 15.sp)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "#${p.globalRank}",
                                        color = NeonCyan,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Black
                                    )
                                }
                                Text(
                                    text = if (isKhmer) "ចំណាត់ថ្នាក់" else "GLOBAL RANK",
                                    color = TextTertiary,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Edit Profile CTA Button
                        Button(
                            onClick = { viewModel.openModal(ActiveModal.EDIT_PROFILE) },
                            colors = ButtonDefaults.buttonColors(containerColor = ElectricCyan),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp)
                                .testTag("btn_account_edit_profile")
                        ) {
                            Icon(
                                Icons.Default.Edit,
                                contentDescription = null,
                                tint = ObsidianDark,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isKhmer) "✏️ កែប្រែព័ត៌មានគណនី" else "✏️ EDIT PROFILE",
                                color = ObsidianDark,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 0.5.sp
                            )
                        }
                    }
                }
            }

            // 2. QUICK NAVIGATION TILES (Badges, Certificates, Progress)
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    AccountQuickActionTile(
                        emoji = "🏅",
                        title = if (isKhmer) "មេដាយ" else "Badges",
                        subtitle = "${state.badges.count { it.isUnlocked }}/${state.badges.size}",
                        accentColor = PurpleLight,
                        onClick = {
                            viewModel.closeModal()
                            viewModel.setNavigationTab(com.example.ui.state.NavigationTab.PROFILE)
                        },
                        modifier = Modifier.weight(1f),
                        testTag = "tile_account_badges"
                    )

                    AccountQuickActionTile(
                        emoji = "📜",
                        title = if (isKhmer) "វិញ្ញាបនបត្រ" else "Certificates",
                        subtitle = "${state.certificates.count { it.isUnlocked }} Earned",
                        accentColor = GoldYellow,
                        onClick = {
                            viewModel.closeModal()
                            viewModel.setNavigationTab(com.example.ui.state.NavigationTab.PROFILE)
                        },
                        modifier = Modifier.weight(1f),
                        testTag = "tile_account_certificates"
                    )

                    AccountQuickActionTile(
                        emoji = "📊",
                        title = if (isKhmer) "វឌ្ឍនភាព" else "Progress",
                        subtitle = "${p.totalWordsLearned} Words",
                        accentColor = NeonEmerald,
                        onClick = {
                            viewModel.closeModal()
                            viewModel.setNavigationTab(com.example.ui.state.NavigationTab.PROFILE)
                        },
                        modifier = Modifier.weight(1f),
                        testTag = "tile_account_progress"
                    )
                }
            }

            // 3. SETTINGS DIRECTORY MENU
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = SlateSurface),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp)
                    ) {
                        Text(
                            text = if (isKhmer) "⚙️ ការកំណត់ទូទៅ" else "⚙️ PREFERENCES & SETTINGS",
                            color = TextSecondary,
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 1.sp,
                            modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                        )

                        SettingsMenuItem(
                            icon = Icons.Default.Language,
                            iconColor = ElectricCyan,
                            title = if (isKhmer) "🌐 ភាសាកម្មវិធី (Language)" else "🌐 Language",
                            subtitle = if (p.appLanguage == "KM") "ភាសាខ្មែរ (Khmer)" else "English (UK/US)",
                            onClick = { viewModel.openSettings(SettingsSection.LANGUAGE) },
                            testTag = "menu_item_language"
                        )

                        Divider(color = SlateBorderSubtle, modifier = Modifier.padding(horizontal = 16.dp))

                        SettingsMenuItem(
                            icon = Icons.Default.VolumeUp,
                            iconColor = NeonEmerald,
                            title = if (isKhmer) "🔊 ការបញ្ចេញសំឡេង & អូឌីយ៉ូ" else "🔊 Pronunciation & Audio",
                            subtitle = "${if (p.preferredAccent == "US") "🇺🇸 American English" else "🇬🇧 British English"} • ${state.audioSpeed}x",
                            onClick = { viewModel.openSettings(SettingsSection.AUDIO) },
                            testTag = "menu_item_audio"
                        )

                        Divider(color = SlateBorderSubtle, modifier = Modifier.padding(horizontal = 16.dp))

                        SettingsMenuItem(
                            icon = Icons.Default.School,
                            iconColor = GoldYellow,
                            title = if (isKhmer) "📚 គោលដៅសិក្សាវាក្យសព្ទ" else "📚 Learning Goals",
                            subtitle = "${p.dailyGoalWords} words/day • ${p.dailyQuizGoal} quiz/day",
                            onClick = { viewModel.openSettings(SettingsSection.LEARNING) },
                            testTag = "menu_item_learning"
                        )

                        Divider(color = SlateBorderSubtle, modifier = Modifier.padding(horizontal = 16.dp))

                        SettingsMenuItem(
                            icon = Icons.Default.TrackChanges,
                            iconColor = PurpleLight,
                            title = if (isKhmer) "🎯 គោលដៅ IELTS / TOEFL / អាហារូបករណ៍" else "🎯 IELTS / TOEFL / Targets",
                            subtitle = "IELTS ${p.ieltsTarget} • TOEFL ${p.toeflTarget}",
                            onClick = { viewModel.openSettings(SettingsSection.TARGETS) },
                            testTag = "menu_item_targets"
                        )

                        Divider(color = SlateBorderSubtle, modifier = Modifier.padding(horizontal = 16.dp))

                        SettingsMenuItem(
                            icon = Icons.Default.Notifications,
                            iconColor = VividOrange,
                            title = if (isKhmer) "🔔 ការជូនដំណឹង" else "🔔 Notifications",
                            subtitle = if (p.notifDailyReminder) "Daily reminder on (${p.notifDailyTime})" else "Reminders off",
                            onClick = { viewModel.openSettings(SettingsSection.NOTIFICATIONS) },
                            testTag = "menu_item_notifications"
                        )

                        Divider(color = SlateBorderSubtle, modifier = Modifier.padding(horizontal = 16.dp))

                        SettingsMenuItem(
                            icon = Icons.Default.Lock,
                            iconColor = ElectricCyan,
                            title = if (isKhmer) "🔒 ភាពឯកជន" else "🔒 Privacy",
                            subtitle = "Leaderboard: ${p.privacyLeaderboardVisibility}",
                            onClick = { viewModel.openSettings(SettingsSection.PRIVACY) },
                            testTag = "menu_item_privacy"
                        )

                        Divider(color = SlateBorderSubtle, modifier = Modifier.padding(horizontal = 16.dp))

                        SettingsMenuItem(
                            icon = Icons.Default.Security,
                            iconColor = NeonViolet,
                            title = if (isKhmer) "🔐 សុវត្ថិភាពគណនី" else "🔐 Account Security",
                            subtitle = "Local profile storage • Cloud Auth ready",
                            onClick = { viewModel.openSettings(SettingsSection.SECURITY) },
                            testTag = "menu_item_security"
                        )

                        Divider(color = SlateBorderSubtle, modifier = Modifier.padding(horizontal = 16.dp))

                        SettingsMenuItem(
                            icon = Icons.Default.Warning,
                            iconColor = Color(0xFFFF5252),
                            title = if (isKhmer) "⚠️ កំណត់ឡើងវិញ & លុបគណនី" else "⚠️ Reset Progress & Delete",
                            subtitle = "Manage local data and reset learning stats",
                            onClick = { viewModel.openSettings(SettingsSection.DANGER) },
                            testTag = "menu_item_danger"
                        )
                    }
                }
            }

            // 4. SIGN OUT BUTTON
            item {
                Button(
                    onClick = { showSignOutDialog = true },
                    colors = ButtonDefaults.buttonColors(containerColor = SlateSurfaceVariant),
                    border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("btn_account_sign_out")
                ) {
                    Icon(
                        Icons.Default.ExitToApp,
                        contentDescription = null,
                        tint = TextSecondary,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isKhmer) "🚪 ចាកចេញពីគណនី (SIGN OUT)" else "🚪 SIGN OUT",
                        color = TextSecondary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

    if (showSignOutDialog) {
        Dialog(
            onDismissRequest = { showSignOutDialog = false },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Card(
                colors = CardDefaults.cardColors(containerColor = SlateSurface),
                shape = RoundedCornerShape(20.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder),
                modifier = Modifier
                    .fillMaxWidth(0.92f)
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("🚪", fontSize = 36.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = if (isKhmer) "ចាកចេញពីគណនី?" else "SIGN OUT?",
                        color = TextPrimary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = if (isKhmer)
                            "គណនីបច្ចុប្បន្នត្រូវបានរក្សាទុកក្នុងឧបករណ៍របស់អ្នក (Local Profile Storage)។ អ្នកអាចចូលរៀនបន្តបានគ្រប់ពេលវេលា។"
                        else
                            "Your learning progress is securely preserved in local device storage. Cloud synchronization will be available when Firebase authentication is activated.",
                        color = TextSecondary,
                        fontSize = 12.5.sp,
                        textAlign = TextAlign.Center,
                        lineHeight = 18.sp
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Button(
                            onClick = { showSignOutDialog = false },
                            colors = ButtonDefaults.buttonColors(containerColor = SlateSurfaceVariant),
                            modifier = Modifier
                                .weight(1f)
                                .height(44.dp)
                        ) {
                            Text(if (isKhmer) "បោះបង់" else "CANCEL", color = TextPrimary, fontWeight = FontWeight.Bold)
                        }
                        Button(
                            onClick = {
                                showSignOutDialog = false
                                viewModel.showToast(if (isKhmer) "✅ បានចាកចេញរួចរាល់" else "Signed out of session")
                                onBack()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = ElectricCyan),
                            modifier = Modifier
                                .weight(1f)
                                .height(44.dp)
                        ) {
                            Text(if (isKhmer) "យល់ព្រម" else "CONFIRM", color = ObsidianDark, fontWeight = FontWeight.Black)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AccountQuickActionTile(
    emoji: String,
    title: String,
    subtitle: String,
    accentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = ""
) {
    Box(
        modifier = modifier
            .height(72.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(SlateSurface)
            .border(1.dp, SlateBorder, RoundedCornerShape(14.dp))
            .clickable { onClick() }
            .padding(10.dp)
            .testTag(testTag),
        contentAlignment = Alignment.CenterStart
    ) {
        Column(verticalArrangement = Arrangement.Center) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(emoji, fontSize = 16.sp)
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = title,
                    color = TextPrimary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1
                )
            }
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = subtitle,
                color = accentColor,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun SettingsMenuItem(
    icon: ImageVector,
    iconColor: Color,
    title: String,
    subtitle: String,
    onClick: () -> Unit,
    testTag: String = ""
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 12.dp)
            .testTag(testTag),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(iconColor.copy(alpha = 0.15f))
                    .border(1.dp, iconColor.copy(alpha = 0.3f), RoundedCornerShape(10.dp)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(18.dp))
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column {
                Text(
                    text = title,
                    color = TextPrimary,
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Bold
                )
                if (subtitle.isNotBlank()) {
                    Text(
                        text = subtitle,
                        color = TextTertiary,
                        fontSize = 11.sp,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
        Icon(
            Icons.Default.ChevronRight,
            contentDescription = null,
            tint = TextTertiary,
            modifier = Modifier.size(18.dp)
        )
    }
}
