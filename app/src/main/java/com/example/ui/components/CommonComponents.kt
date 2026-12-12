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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.VocabularyEntity
import com.example.ui.theme.ColorA1
import com.example.ui.theme.ColorA2
import com.example.ui.theme.ColorB1
import com.example.ui.theme.ColorB2
import com.example.ui.theme.ColorC1
import com.example.ui.theme.ColorC2
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.GoldYellow
import com.example.ui.theme.KhmerTextGlow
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

@Composable
fun CefrBadge(cefr: String, modifier: Modifier = Modifier) {
    val (bgColor, textColor) = when (cefr.uppercase()) {
        "A1" -> Pair(ColorA1.copy(alpha = 0.18f), ColorA1)
        "A2" -> Pair(ColorA2.copy(alpha = 0.18f), ColorA2)
        "B1" -> Pair(NeonEmerald.copy(alpha = 0.18f), NeonEmerald)
        "B2" -> Pair(ElectricCyan.copy(alpha = 0.18f), ElectricCyan)
        "C1" -> Pair(ColorC1.copy(alpha = 0.18f), ColorC1)
        "C2" -> Pair(ColorC2.copy(alpha = 0.18f), ColorC2)
        else -> Pair(ElectricCyan.copy(alpha = 0.18f), ElectricCyan)
    }

    Box(
        modifier = modifier
            .clip(RoundedCornerShape(6.dp))
            .background(bgColor)
            .border(1.dp, textColor.copy(alpha = 0.4f), RoundedCornerShape(6.dp))
            .padding(horizontal = 7.dp, vertical = 2.5.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "LEVEL ${cefr.uppercase()}",
            color = textColor,
            fontSize = 10.sp,
            fontWeight = FontWeight.Black,
            letterSpacing = 0.5.sp
        )
    }
}

@Composable
fun AudioActionButtons(
    onPlayUs: () -> Unit,
    onPlayUk: () -> Unit,
    onPlayKhmer: () -> Unit,
    currentSpeed: Float = 1.0f,
    onSpeedChange: (Float) -> Unit = {},
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // US Audio Button
        Box(
            modifier = Modifier
                .weight(1f)
                .height(38.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color.White.copy(alpha = 0.05f))
                .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
                .clickable { onPlayUs() }
                .testTag("btn_audio_us"),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text("🇺🇸", fontSize = 13.sp)
                Spacer(modifier = Modifier.width(4.dp))
                Text("US", color = TextPrimary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
        }

        // UK Audio Button
        Box(
            modifier = Modifier
                .weight(1f)
                .height(38.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color.White.copy(alpha = 0.05f))
                .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
                .clickable { onPlayUk() }
                .testTag("btn_audio_uk"),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text("🇬🇧", fontSize = 13.sp)
                Spacer(modifier = Modifier.width(4.dp))
                Text("UK", color = TextPrimary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
        }

        // KH Audio Button
        Box(
            modifier = Modifier
                .weight(1f)
                .height(38.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(Color.White.copy(alpha = 0.05f))
                .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
                .clickable { onPlayKhmer() }
                .testTag("btn_audio_khmer"),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Text("🇰🇭", fontSize = 13.sp)
                Spacer(modifier = Modifier.width(4.dp))
                Text("KH", color = TextPrimary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
        }

        // Speed Toggle
        Box(
            modifier = Modifier
                .height(38.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(SlateSurfaceVariant)
                .border(1.dp, SlateBorder, RoundedCornerShape(12.dp))
                .clickable {
                    val next = when (currentSpeed) {
                        1.0f -> 0.75f
                        0.75f -> 0.5f
                        else -> 1.0f
                    }
                    onSpeedChange(next)
                }
                .padding(horizontal = 9.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "${currentSpeed}x",
                color = TextSecondary,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun TopMasteryHeader(
    streakDays: Int,
    xp: Int,
    appLanguage: String,
    preferredAccent: String,
    avatar: String = "👨‍🎓",
    onToggleLang: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenAiTutor: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        // App Title & Tagline in Professional Polish style
        Column {
            Text(
                text = "ENGLISH MASTERY",
                color = ElectricCyan,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                letterSpacing = 1.5.sp
            )
            Text(
                text = "DASHBOARD",
                color = TextPrimary,
                fontSize = 20.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = (-0.5).sp
            )
        }

        // Stats & Actions Pill Row
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Streak Pill
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(SlateSurface)
                    .border(1.dp, SlateBorder, RoundedCornerShape(20.dp))
                    .padding(horizontal = 9.dp, vertical = 4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "🔥 $streakDays",
                    color = VividOrange,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.width(3.dp))
                Text(
                    text = "STREAK",
                    color = TextTertiary,
                    fontSize = 9.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 0.5.sp
                )
            }

            // AI Tutor Quick Button
            IconButton(
                onClick = onOpenAiTutor,
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(SlateSurface)
                    .border(1.dp, NeonViolet.copy(alpha = 0.5f), CircleShape)
                    .testTag("btn_ai_tutor_quick")
            ) {
                Icon(
                    Icons.Default.AutoAwesome,
                    contentDescription = "AI Tutor",
                    tint = NeonViolet,
                    modifier = Modifier.size(18.dp)
                )
            }

            // Language Toggle
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(SlateSurface)
                    .border(1.dp, SlateBorder, RoundedCornerShape(12.dp))
                    .clickable { onToggleLang() }
                    .padding(horizontal = 8.dp, vertical = 5.dp)
                    .testTag("btn_top_lang_toggle"),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (appLanguage == "KM") "🇰🇭 KH" else "🇬🇧 EN",
                    color = ElectricCyan,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            // Profile Avatar with Cyan-to-Violet gradient border
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.sweepGradient(
                            listOf(ElectricCyan, NeonViolet, ElectricCyan)
                        )
                    )
                    .padding(2.dp)
                    .clip(CircleShape)
                    .background(ObsidianDark)
                    .clickable { onOpenProfile() }
                    .testTag("btn_top_profile_dp"),
                contentAlignment = Alignment.Center
            ) {
                Text(avatar, fontSize = 18.sp)
            }
        }
    }
}

@Composable
fun WordOfTheDayCard(
    word: VocabularyEntity?,
    onLearnClick: () -> Unit,
    onPracticeClick: () -> Unit,
    onProgressionClick: () -> Unit,
    onPlayUs: () -> Unit,
    onPlayUk: () -> Unit,
    onPlayKhmer: () -> Unit,
    audioSpeed: Float,
    onSpeedChange: (Float) -> Unit,
    isKhmer: Boolean,
    modifier: Modifier = Modifier
) {
    if (word == null) return

    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 14.dp),
        colors = CardDefaults.cardColors(containerColor = SlateSurface),
        shape = RoundedCornerShape(24.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder.copy(alpha = 0.6f))
    ) {
        Column(
            modifier = Modifier
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            SlateSurface,
                            SlateSurfaceVariant
                        )
                    )
                )
                .padding(16.dp)
        ) {
            // Header Row: Word of the Day + CEFR Level Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "WORD OF THE DAY",
                    color = TextTertiary,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.5.sp
                )
                CefrBadge(cefr = word.cefr)
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Main Word & Khmer Translation
            Text(
                text = word.word.uppercase(),
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = (-0.5).sp
            )

            Text(
                text = "${word.khmer} (${word.ipaUs})",
                color = KhmerTextGlow,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Professional Definition Box (Simple & Advanced)
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .background(Color.Black.copy(alpha = 0.25f))
                    .border(1.dp, Color.White.copy(alpha = 0.05f), RoundedCornerShape(16.dp))
                    .padding(10.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row {
                        Text(
                            text = "Simple: ",
                            color = NeonEmerald,
                            fontSize = 11.5.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = word.simpleMeaning,
                            color = TextPrimary,
                            fontSize = 11.5.sp,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    if (word.academicExample.isNotBlank()) {
                        Row {
                            Text(
                                text = "Adv: ",
                                color = NeonViolet,
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = word.academicExample,
                                color = TextSecondary,
                                fontSize = 11.sp,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Audio Action Buttons Row
            AudioActionButtons(
                onPlayUs = onPlayUs,
                onPlayUk = onPlayUk,
                onPlayKhmer = onPlayKhmer,
                currentSpeed = audioSpeed,
                onSpeedChange = onSpeedChange
            )

            Spacer(modifier = Modifier.height(10.dp))

            // Bottom CTA Buttons (LEARN NOW with Cyan glow & Practice)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Learn Full Card / Learn Now CTA
                Button(
                    onClick = onLearnClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = ElectricCyan,
                        contentColor = ObsidianDark
                    ),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .weight(1.3f)
                        .height(42.dp)
                        .testTag("btn_learn_card")
                ) {
                    Text(
                        text = if (isKhmer) "រៀនឥឡូវនេះ" else "LEARN NOW",
                        color = ObsidianDark,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Black,
                        letterSpacing = 0.5.sp
                    )
                }

                // Progression / Practice
                Button(
                    onClick = onProgressionClick,
                    colors = ButtonDefaults.buttonColors(
                        containerColor = SlateSurfaceVariant,
                        contentColor = TextPrimary
                    ),
                    border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier
                        .weight(1f)
                        .height(42.dp)
                        .testTag("btn_practice_card")
                ) {
                    Text(
                        text = if (isKhmer) "🔄 ការវិវត្ត" else "🔄 PROGRESSION",
                        color = TextPrimary,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
fun CompactQuickActionTile(
    emoji: String,
    title: String,
    subtitle: String,
    accentColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = SlateSurface),
        shape = RoundedCornerShape(20.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder.copy(alpha = 0.6f))
    ) {
        Column(
            modifier = Modifier
                .background(
                    Brush.verticalGradient(
                        listOf(accentColor.copy(alpha = 0.08f), SlateSurface)
                    )
                )
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalArrangement = Arrangement.Center
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(text = emoji, fontSize = 18.sp)
                Box(
                    modifier = Modifier
                        .size(6.dp)
                        .clip(CircleShape)
                        .background(accentColor)
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = title,
                color = Color.White,
                fontSize = 12.sp,
                fontWeight = FontWeight.Black,
                maxLines = 1
            )
            Text(
                text = subtitle,
                color = TextSecondary,
                fontSize = 10.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
fun MotivationalQuoteBanner(
    quote: String,
    quoteKhmer: String,
    isKhmer: Boolean,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 4.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = "\"${if (isKhmer) quoteKhmer else quote}\"",
                color = TextSecondary,
                fontSize = 10.sp,
                fontStyle = androidx.compose.ui.text.font.FontStyle.Italic,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(4.dp)
                        .clip(CircleShape)
                        .background(ElectricCyan)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "DAILY MOTIVATION",
                    color = TextTertiary,
                    fontSize = 8.5.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
            }
        }
    }
}
