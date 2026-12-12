package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.Insights
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.Badge
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.EmeraldGreen
import com.example.ui.theme.GoldYellow
import com.example.ui.theme.ObsidianDark
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateSurface
import com.example.ui.theme.SlateSurfaceVariant
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TextTertiary

@Composable
fun DailyMissionCompleteDialog(
    message: String,
    earnedXp: Int,
    streakDays: Int,
    badgeProgressPercent: Int,
    badge: Badge?,
    isLoading: Boolean,
    onContinueLearning: () -> Unit,
    onViewProgress: () -> Unit,
    onDismiss: () -> Unit,
    isKhmer: Boolean
) {
    Dialog(
        onDismissRequest = {
            if (!isLoading) onDismiss()
        },
        properties = DialogProperties(
            dismissOnBackPress = !isLoading,
            dismissOnClickOutside = !isLoading,
            usePlatformDefaultWidth = false
        )
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .clip(RoundedCornerShape(24.dp))
                .border(1.5.dp, GoldYellow, RoundedCornerShape(24.dp))
                .testTag("dialog_daily_mission_complete"),
            color = SlateSurface,
            shadowElevation = 16.dp
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Header Glow Icon
                Box(
                    modifier = Modifier
                        .size(68.dp)
                        .clip(CircleShape)
                        .background(GoldYellow.copy(alpha = 0.15f))
                        .border(2.dp, GoldYellow, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "🏆",
                        fontSize = 36.sp
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Title Banner
                Text(
                    text = if (isKhmer) "🎉 បេសកកម្មប្រចាំថ្ងៃបានបញ្ចប់!" else "🎉 DAILY MISSION COMPLETE!",
                    color = GoldYellow,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Black,
                    textAlign = TextAlign.Center,
                    letterSpacing = 0.5.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = if (isKhmer) "អ្នកបានសម្រេចគោលដៅរៀនសូត្រប្រចាំថ្ងៃយ៉ាងជោគជ័យ!" else "You successfully completed your daily English mastery goal!",
                    color = TextSecondary,
                    fontSize = 11.5.sp,
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(14.dp))

                // Rewards Card
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .background(SlateSurfaceVariant)
                        .border(1.dp, SlateBorder, RoundedCornerShape(16.dp))
                        .padding(14.dp)
                ) {
                    // Reward Line 1: +150 XP
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Star,
                                contentDescription = "XP",
                                tint = GoldYellow,
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isKhmer) "ពិន្ទុបទពិសោធន៍ទទួលបាន" else "Experience Gained",
                                color = TextPrimary,
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(GoldYellow.copy(alpha = 0.2f))
                                .border(1.dp, GoldYellow, RoundedCornerShape(8.dp))
                                .padding(horizontal = 10.dp, vertical = 3.dp)
                        ) {
                            Text(
                                text = "+$earnedXp XP",
                                color = GoldYellow,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Black
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Reward Line 2: Streak Kept
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.LocalFireDepartment,
                                contentDescription = "Streak",
                                tint = Color(0xFFFF6D00),
                                modifier = Modifier.size(20.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isKhmer) "ថ្ងៃរៀនជាប់គ្នា (Streak)" else "Streak Maintained",
                                color = TextPrimary,
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.SemiBold
                            )
                        }

                        Text(
                            text = if (isKhmer) "$streakDays ថ្ងៃ 🔥" else "$streakDays Days 🔥",
                            color = Color(0xFFFF6D00),
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Black
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Next Badge Milestone Progress Bar
                    Column {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.EmojiEvents,
                                    contentDescription = "Badge",
                                    tint = ElectricCyan,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (isKhmer) "មេដាយបន្ទាប់: 30-Day Streak" else "Next Badge: 30-Day Streak",
                                    color = TextSecondary,
                                    fontSize = 11.sp
                                )
                            }
                            Text(
                                text = "$badgeProgressPercent%",
                                color = ElectricCyan,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }

                        Spacer(modifier = Modifier.height(5.dp))

                        LinearProgressIndicator(
                            progress = { badgeProgressPercent / 100f },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp)),
                            color = ElectricCyan,
                            trackColor = ObsidianDark
                        )
                    }
                }

                Spacer(modifier = Modifier.height(18.dp))

                // Primary CTA: CONTINUE LEARNING ->
                Button(
                    onClick = onContinueLearning,
                    enabled = !isLoading,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = GoldYellow,
                        disabledContainerColor = GoldYellow.copy(alpha = 0.4f)
                    ),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("btn_continue_learning")
                ) {
                    if (isLoading) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(18.dp),
                                color = ObsidianDark,
                                strokeWidth = 2.dp
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isKhmer) "កំពុងដំណើរការ..." else "LOADING...",
                                color = ObsidianDark,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    } else {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = if (isKhmer) "បន្តការរៀនសូត្រ →" else "CONTINUE LEARNING →",
                                color = ObsidianDark,
                                fontSize = 13.5.sp,
                                fontWeight = FontWeight.Black,
                                letterSpacing = 0.5.sp
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Secondary CTA: VIEW PROGRESS
                OutlinedButton(
                    onClick = onViewProgress,
                    enabled = !isLoading,
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = TextSecondary
                    ),
                    border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder.copy(alpha = 0.7f)),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                        .testTag("btn_view_progress")
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            Icons.Default.Insights,
                            contentDescription = "Progress",
                            tint = TextSecondary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isKhmer) "មើលវឌ្ឍនភាព (View Progress)" else "VIEW PROGRESS",
                            color = TextSecondary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CelebrationDialog(
    message: String,
    earnedXp: Int,
    badge: Badge?,
    onDismiss: () -> Unit,
    isKhmer: Boolean
) {
    DailyMissionCompleteDialog(
        message = message,
        earnedXp = earnedXp.coerceAtLeast(150),
        streakDays = 8,
        badgeProgressPercent = 80,
        badge = badge,
        isLoading = false,
        onContinueLearning = onDismiss,
        onViewProgress = onDismiss,
        onDismiss = onDismiss,
        isKhmer = isKhmer
    )
}

@Composable
fun BatchImportDialog(
    currentCount: Int,
    targetCount: Int,
    isLoading: Boolean,
    progressMessage: String,
    onImportNextBatch: () -> Unit,
    onDismiss: () -> Unit,
    onNavigateLearn: () -> Unit = {},
    onNavigateQuiz: () -> Unit = {},
    isKhmer: Boolean = false
) {
    val remainingCapacity = (targetCount - currentCount).coerceAtLeast(0)
    val isDatabaseFull = currentCount >= targetCount

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .clip(RoundedCornerShape(20.dp))
                .border(1.dp, if (isDatabaseFull) EmeraldGreen else ElectricCyan, RoundedCornerShape(20.dp))
                .testTag("dialog_batch_import"),
            color = SlateSurface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Icon(
                    if (isDatabaseFull) Icons.Default.CheckCircle else Icons.Default.CloudDownload,
                    contentDescription = "Database",
                    tint = if (isDatabaseFull) EmeraldGreen else ElectricCyan,
                    modifier = Modifier.size(40.dp)
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (isKhmer) "📚 ឃ្លាំងទិន្នន័យវាក្យសព្ទពិតប្រាកដ" else "📚 VOCABULARY DATABASE",
                    color = Color.White,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Black
                )

                Spacer(modifier = Modifier.height(4.dp))

                if (isDatabaseFull) {
                    Text(
                        text = if (isKhmer) "✅ ឃ្លាំងទិន្នន័យបានពេញលេញ 100%\nរាល់កន្លែងទំនេរទាំងអស់ត្រូវបានបំពេញរួចរាល់។" else "✅ DATABASE COMPLETE\nAll available vocabulary slots are filled.",
                        color = EmeraldGreen,
                        fontSize = 11.sp,
                        textAlign = TextAlign.Center,
                        fontWeight = FontWeight.SemiBold
                    )
                } else {
                    Text(
                        text = if (isKhmer)
                            "សមត្ថភាពអតិបរមា: $targetCount ពាក្យ\nនៅសល់ $remainingCapacity កន្លែងទៀតសម្រាប់ផ្ទុកពាក្យពិត"
                        else
                            "Hard Maximum Capacity: $targetCount unique words.\n$remainingCapacity spaces remaining for authentic vocabulary.",
                        color = TextSecondary,
                        fontSize = 11.sp,
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(12.dp))

                // Big Dynamic Counter (Always calculated from real DB count)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(SlateSurfaceVariant)
                        .border(1.dp, if (isDatabaseFull) EmeraldGreen.copy(alpha = 0.5f) else SlateBorder, RoundedCornerShape(12.dp))
                        .padding(vertical = 14.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "$currentCount / $targetCount",
                            color = if (isDatabaseFull) EmeraldGreen else ElectricCyan,
                            fontSize = 26.sp,
                            fontWeight = FontWeight.Black
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = if (isDatabaseFull) "100% Full Capacity Loaded" else "${((currentCount.toFloat() / targetCount) * 100).toInt()}% Capacity Loaded",
                            color = TextTertiary,
                            fontSize = 10.5.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                LinearProgressIndicator(
                    progress = { (currentCount.toFloat() / targetCount).coerceIn(0f, 1f) },
                    modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
                    color = if (isDatabaseFull) EmeraldGreen else ElectricCyan,
                    trackColor = SlateSurfaceVariant,
                )

                if (progressMessage.isNotBlank()) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = progressMessage,
                        color = GoldYellow,
                        fontSize = 11.sp,
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                if (isLoading) {
                    CircularProgressIndicator(color = ElectricCyan, modifier = Modifier.size(32.dp))
                } else if (isDatabaseFull) {
                    // Full state: Disable Import, provide quick learning & practice navigation actions
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Disabled Import Banner
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(ObsidianDark.copy(alpha = 0.6f))
                                .border(1.dp, SlateBorder, RoundedCornerShape(8.dp))
                                .padding(vertical = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Lock, contentDescription = "Full", tint = TextTertiary, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (isKhmer) "ឃ្លាំងទិន្នន័យពេញ — 20,481 / 20,481" else "Database full — 20,481 / 20,481",
                                    color = TextTertiary,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Button(
                                onClick = onNavigateLearn,
                                colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.weight(1f).height(42.dp).testTag("btn_review_words")
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.MenuBook, contentDescription = "Learn", tint = ObsidianDark, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(if (isKhmer) "រៀនពាក្យ" else "LEARN / REVIEW", color = ObsidianDark, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            }

                            Button(
                                onClick = onNavigateQuiz,
                                colors = ButtonDefaults.buttonColors(containerColor = EmeraldGreen),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.weight(1f).height(42.dp).testTag("btn_practice_quiz")
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Quiz, contentDescription = "Practice", tint = ObsidianDark, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(if (isKhmer) "ហាត់សម" else "PRACTICE / QUIZ", color = ObsidianDark, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }

                        Button(
                            onClick = onDismiss,
                            colors = ButtonDefaults.buttonColors(containerColor = SlateSurfaceVariant),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth().height(38.dp).testTag("btn_close_import_dialog")
                        ) {
                            Text(if (isKhmer) "បិទ" else "Close", color = TextSecondary, fontSize = 12.sp)
                        }
                    }
                } else {
                    // Under capacity: Show active import button with remaining slots indicator
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Button(
                            onClick = onImportNextBatch,
                            colors = ButtonDefaults.buttonColors(containerColor = ElectricCyan),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth().height(44.dp).testTag("btn_import_batch")
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.CloudDownload, contentDescription = "Import", tint = ObsidianDark, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (isKhmer) "ទាញយកពាក្យ ($remainingCapacity កន្លែងនៅសល់)" else "IMPORT WORDS ($remainingCapacity spaces remaining)",
                                    color = ObsidianDark,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Button(
                            onClick = onDismiss,
                            colors = ButtonDefaults.buttonColors(containerColor = SlateSurfaceVariant),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth().height(38.dp).testTag("btn_close_import_dialog")
                        ) {
                            Text(if (isKhmer) "បិទ" else "Close", color = TextSecondary, fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}

