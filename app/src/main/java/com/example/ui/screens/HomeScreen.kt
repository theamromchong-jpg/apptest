package com.example.ui.screens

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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.CompactQuickActionTile
import com.example.ui.components.MotivationalQuoteBanner
import com.example.ui.components.TopMasteryHeader
import com.example.ui.components.WordOfTheDayCard
import com.example.ui.state.ActiveModal
import com.example.ui.state.AppUiState
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.NeonEmerald
import com.example.ui.theme.NeonViolet
import com.example.ui.theme.ObsidianDark
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateSurface
import com.example.ui.theme.SlateSurfaceVariant
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TextTertiary
import com.example.ui.theme.VividOrange
import com.example.ui.viewmodel.MasteryViewModel

@Composable
fun HomeScreen(
    state: AppUiState,
    viewModel: MasteryViewModel,
    modifier: Modifier = Modifier
) {
    val isKhmer = state.userProfile.appLanguage == "KM"

    // STRICT ONE-SCREEN DASHBOARD (ZERO VERTICAL SCROLL)
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianDark)
            .padding(bottom = 4.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        // Top Section: App Header + Database Count Strip
        Column {
            TopMasteryHeader(
                streakDays = state.userProfile.streakDays,
                xp = state.userProfile.xp,
                appLanguage = state.userProfile.appLanguage,
                preferredAccent = state.userProfile.preferredAccent,
                avatar = state.userProfile.avatarId,
                onToggleLang = { viewModel.toggleAppLanguage() },
                onOpenProfile = { viewModel.openModal(ActiveModal.ACCOUNT_PANEL) },
                onOpenAiTutor = { viewModel.openModal(ActiveModal.AI_TUTOR) }
            )

            // Dynamic Database Count Strip
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 14.dp, vertical = 2.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(SlateSurfaceVariant)
                    .border(1.dp, SlateBorder.copy(alpha = 0.4f), RoundedCornerShape(10.dp))
                    .clickable { viewModel.openModal(ActiveModal.BATCH_IMPORT_DIALOG) }
                    .padding(horizontal = 10.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = "📚 ${if (isKhmer) "ទិន្នន័យវាក្យសព្ទពិត" else "Vocabulary Engine"}: ",
                        color = TextSecondary,
                        fontSize = 10.5.sp
                    )
                    Text(
                        text = "${state.totalWordsCount} / ${state.targetWordsCount}",
                        color = ElectricCyan,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.CloudDownload,
                        contentDescription = "Sync",
                        tint = ElectricCyan,
                        modifier = Modifier.size(13.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = if (isKhmer) "+ទាញយកបន្ថែម" else "+Import Pack",
                        color = ElectricCyan,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Center Hero: Word of the Day Card
        WordOfTheDayCard(
            word = state.wordOfTheDay,
            onLearnClick = {
                state.wordOfTheDay?.let { viewModel.selectWord(it) }
            },
            onPracticeClick = {
                state.wordOfTheDay?.let { viewModel.startPronunciationPractice(it) }
            },
            onProgressionClick = {
                viewModel.loadProgressionGroup("prog_help")
                viewModel.openModal(ActiveModal.WORD_PROGRESSION)
            },
            onPlayUs = { state.wordOfTheDay?.let { viewModel.playUs(it.word) } },
            onPlayUk = { state.wordOfTheDay?.let { viewModel.playUk(it.word) } },
            onPlayKhmer = { state.wordOfTheDay?.let { viewModel.playKhmer(it.khmer) } },
            audioSpeed = state.audioSpeed,
            onSpeedChange = { viewModel.setAudioSpeed(it) },
            isKhmer = isKhmer
        )

        // Middle Section: Daily Mission & Global Rank (Grid of 2 Cards with sleek bars)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            // Daily Mission Card
            Card(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp))
                    .clickable {
                        if (state.userProfile.missionWordsLearned >= 10 && !state.userProfile.missionClaimed) {
                            viewModel.claimDailyMission()
                        } else {
                            viewModel.setNavigationTab(com.example.ui.state.NavigationTab.CHALLENGE)
                        }
                    }
                    .testTag("tile_daily_mission"),
                colors = CardDefaults.cardColors(containerColor = SlateSurface),
                shape = RoundedCornerShape(20.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder.copy(alpha = 0.6f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "DAILY MISSION",
                            color = TextTertiary,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Row(verticalAlignment = Alignment.Bottom) {
                            Text(
                                text = "${state.userProfile.missionWordsLearned}",
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Black
                            )
                            Text(
                                text = " / 20 words",
                                color = TextSecondary,
                                fontSize = 10.sp,
                                modifier = Modifier.padding(bottom = 2.dp, start = 2.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Progress bar
                    val missionProgress = (state.userProfile.missionWordsLearned / 20f).coerceIn(0.1f, 1f)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(Color.Black.copy(alpha = 0.4f))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(missionProgress)
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp))
                                .background(NeonEmerald)
                        )
                    }
                }
            }

            // Global Rank Card
            Card(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(20.dp))
                    .clickable { viewModel.setNavigationTab(com.example.ui.state.NavigationTab.GLOBAL) }
                    .testTag("tile_global_rank"),
                colors = CardDefaults.cardColors(containerColor = SlateSurface),
                shape = RoundedCornerShape(20.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder.copy(alpha = 0.6f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = "GLOBAL RANK",
                            color = TextTertiary,
                            fontSize = 9.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(4.dp)
                        ) {
                            Text(
                                text = "#${state.userProfile.globalRank}",
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Black
                            )
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(NeonEmerald.copy(alpha = 0.15f))
                                    .padding(horizontal = 4.dp, vertical = 1.dp)
                            ) {
                                Text(
                                    text = "+12",
                                    color = NeonEmerald,
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Top 4% worldwide",
                        color = TextSecondary,
                        fontSize = 10.sp
                    )
                }
            }
        }

        // Personal Mastery Strip Card with Level Badge & Gradient XP Progress
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp)
                .clip(RoundedCornerShape(20.dp))
                .clickable { viewModel.setNavigationTab(com.example.ui.state.NavigationTab.CHALLENGE) }
                .testTag("tile_personal_level"),
            colors = CardDefaults.cardColors(containerColor = SlateSurface),
            shape = RoundedCornerShape(20.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder.copy(alpha = 0.6f))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Circular Level Indicator
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(SlateSurfaceVariant)
                        .border(2.dp, NeonViolet, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "${state.userProfile.level}",
                            color = Color.White,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Black
                        )
                        Text(
                            text = "LVL",
                            color = TextTertiary,
                            fontSize = 8.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                // XP Info & Progress Bar
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "PERSONAL MASTERY",
                            color = Color.White,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Black,
                            letterSpacing = 0.5.sp
                        )
                        Text(
                            text = "${state.userProfile.xp} / ${state.userProfile.level * 400} XP",
                            color = TextSecondary,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    val xpProgress = (state.userProfile.xp.toFloat() / (state.userProfile.level * 400).toFloat()).coerceIn(0.1f, 1f)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(7.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(Color.Black.copy(alpha = 0.4f))
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(xpProgress)
                                .height(7.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(
                                    Brush.horizontalGradient(
                                        listOf(NeonViolet, ElectricCyan)
                                    )
                                )
                        )
                    }
                }
            }
        }

        // Bottom Strip: Motivational Quote Banner
        MotivationalQuoteBanner(
            quote = state.currentQuote.english,
            quoteKhmer = state.currentQuote.khmer,
            isKhmer = isKhmer
        )
    }
}
