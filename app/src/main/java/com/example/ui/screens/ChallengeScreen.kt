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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Hearing
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Psychology
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Spellcheck
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.QuizType
import com.example.ui.state.AppUiState
import com.example.ui.theme.AmberOrange
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.GoldYellow
import com.example.ui.theme.KhmerTextGlow
import com.example.ui.theme.NavyBackground
import com.example.ui.theme.NavyCardBorder
import com.example.ui.theme.NavySurface
import com.example.ui.theme.NavySurfaceVariant
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.PurpleLight
import com.example.ui.theme.RoyalPurple
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TextTertiary
import com.example.ui.viewmodel.MasteryViewModel

data class QuizTypeItem(
    val type: QuizType,
    val title: String,
    val titleKhmer: String,
    val icon: ImageVector,
    val color: Color
)

@Composable
fun ChallengeScreen(
    state: AppUiState,
    viewModel: MasteryViewModel,
    modifier: Modifier = Modifier
) {
    val isKhmer = state.userProfile.appLanguage == "KM"

    val quizTypesList = listOf(
        QuizTypeItem(QuizType.ENGLISH_TO_KHMER, "English → Khmer", "អង់គ្លេស → ខ្មែរ", Icons.Default.Translate, NeonCyan),
        QuizTypeItem(QuizType.KHMER_TO_ENGLISH, "Khmer → English", "ខ្មែរ → អង់គ្លេស", Icons.Default.Translate, ElectricBlue),
        QuizTypeItem(QuizType.LISTENING, "Listening Arena", "ស្តាប់សំឡេង", Icons.Default.Hearing, RoyalPurple),
        QuizTypeItem(QuizType.SPELLING, "Spelling Master", "អក្ខរាវិរុទ្ធ Spelling", Icons.Default.Spellcheck, GoldYellow),
        QuizTypeItem(QuizType.FILL_IN_THE_BLANK, "Fill in the Blank", "បំពេញចន្លោះប្រហោង", Icons.Default.MenuBook, EmeraldGreen),
        QuizTypeItem(QuizType.MULTIPLE_CHOICE, "Meaning Master", "អត្ថន័យពាក្យ", Icons.Default.Psychology, PurpleLight),
        QuizTypeItem(QuizType.ADVANCED_USAGE, "C1/C2 Academic Usage", "ការប្រើប្រាស់ជាន់ខ្ពស់", Icons.Default.School, AmberOrange)
    )

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(NavyBackground)
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Title Header
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = if (isKhmer) "🎯 ទីលានប្រកួតប្រជែង & បេសកកម្ម" else "🎯 CHALLENGE & MISSION ARENA",
                        color = TextPrimary,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Black
                    )
                    Text(
                        text = "9 Interactive Quiz Formats • Daily Missions • Level Quests",
                        color = TextSecondary,
                        fontSize = 10.sp
                    )
                }

                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(GoldYellow.copy(alpha = 0.2f))
                        .border(1.dp, GoldYellow, RoundedCornerShape(8.dp))
                        .padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text("⚡ Level ${state.userProfile.level}", color = GoldYellow, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        // Daily Mission Card
        item {
            val p = state.userProfile
            val isAllDone = p.missionWordsLearned >= 10 && p.missionQuestionsDone >= 10 && p.missionPronunciations >= 5

            Card(
                colors = CardDefaults.cardColors(containerColor = NavySurfaceVariant),
                shape = RoundedCornerShape(14.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, if (isAllDone && !p.missionClaimed) GoldYellow else NavyCardBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("🎯", fontSize = 18.sp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isKhmer) "បេសកកម្មប្រចាំថ្ងៃ (Daily Mission)" else "DAILY MISSION",
                                color = GoldYellow,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Text("+150 XP Reward", color = GoldYellow, fontSize = 11.sp, fontWeight = FontWeight.Black)
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Mission Item 1: Learn 10 Words
                    MissionProgressRow(
                        label = if (isKhmer) "រៀន ១០ ពាក្យថ្មី" else "Learn 10 new words",
                        current = p.missionWordsLearned,
                        target = 10
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    // Mission Item 2: Complete 10 Questions
                    MissionProgressRow(
                        label = if (isKhmer) "ធ្វើលំហាត់ ១០ សំណួរ" else "Complete 10 quiz questions",
                        current = p.missionQuestionsDone,
                        target = 10
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    // Mission Item 3: 5 Pronunciations
                    MissionProgressRow(
                        label = if (isKhmer) "ហាត់បញ្ចេញសំឡេង ៥ ដង" else "Practice 5 pronunciations",
                        current = p.missionPronunciations,
                        target = 5
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    if (p.missionClaimed) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(EmeraldGreen.copy(alpha = 0.2f))
                                .padding(vertical = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text("✅ Daily Mission Completed & Claimed!", color = EmeraldGreen, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    } else {
                        Button(
                            onClick = { viewModel.claimDailyMission() },
                            enabled = isAllDone,
                            colors = ButtonDefaults.buttonColors(containerColor = if (isAllDone) GoldYellow else NavySurface),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth().height(38.dp).testTag("btn_claim_mission")
                        ) {
                            Text(
                                text = if (isAllDone) "🎉 CLAIM +150 XP REWARD!" else "In Progress (Complete tasks above)",
                                color = if (isAllDone) NavyBackground else TextSecondary,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        // 9 Quiz Types Grid Header
        item {
            Text(
                text = if (isKhmer) "⚡ ទីលានប្រកួតសំណួរ (9 Quiz Formats)" else "⚡ QUIZ ARENAS (9 FORMATS)",
                color = NeonCyan,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
        }

        // Quiz Types
        item {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                quizTypesList.forEach { qItem ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = NavySurface),
                        shape = RoundedCornerShape(12.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, NavyCardBorder),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.startQuiz(qItem.type) }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(36.dp)
                                        .clip(CircleShape)
                                        .background(qItem.color.copy(alpha = 0.18f)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(qItem.icon, contentDescription = qItem.title, tint = qItem.color, modifier = Modifier.size(20.dp))
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Column {
                                    Text(
                                        text = if (isKhmer) qItem.titleKhmer else qItem.title,
                                        color = TextPrimary,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = "Earn +15 XP per correct answer",
                                        color = TextSecondary,
                                        fontSize = 10.sp
                                    )
                                }
                            }

                            Button(
                                onClick = { viewModel.startQuiz(qItem.type) },
                                colors = ButtonDefaults.buttonColors(containerColor = qItem.color.copy(alpha = 0.2f)),
                                border = androidx.compose.foundation.BorderStroke(1.dp, qItem.color),
                                shape = RoundedCornerShape(8.dp),
                                contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 10.dp, vertical = 2.dp),
                                modifier = Modifier.height(30.dp)
                            ) {
                                Text("Play ➔", color = qItem.color, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun MissionProgressRow(label: String, current: Int, target: Int) {
    val progress = (current.toFloat() / target).coerceIn(0f, 1f)
    val isComplete = current >= target

    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = label, color = TextPrimary, fontSize = 11.5.sp)
            Text(
                text = "$current / $target ${if (isComplete) "✅" else ""}",
                color = if (isComplete) EmeraldGreen else TextSecondary,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.height(2.dp))
        LinearProgressIndicator(
            progress = { progress },
            color = if (isComplete) EmeraldGreen else GoldYellow,
            trackColor = NavySurface,
            modifier = Modifier.fillMaxWidth().height(4.dp).clip(RoundedCornerShape(2.dp))
        )
    }
}
