package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.VocabularyEntity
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
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WordDetailSheet(
    word: VocabularyEntity?,
    onDismiss: () -> Unit,
    onPlayUs: (String) -> Unit,
    onPlayUk: (String) -> Unit,
    onPlayKhmer: (String) -> Unit,
    preferredAccent: String = "US",
    onSelectAccent: (String) -> Unit = {},
    audioSpeed: Float = 1.0f,
    onSpeedChange: (Float) -> Unit = {},
    onPracticePronunciation: (VocabularyEntity) -> Unit = {},
    onAskAiTutor: (String) -> Unit = {},
    onMarkMastered: (VocabularyEntity) -> Unit = {},
    onNextWord: () -> Unit = {},
    onShowToast: (String) -> Unit = {},
    isKhmer: Boolean = false
) {
    if (word == null) return

    val coroutineScope = rememberCoroutineScope()
    var isAudioPlaying by remember { mutableStateOf(false) }
    var localAccent by remember(preferredAccent) { mutableStateOf(preferredAccent) }
    var isMasteredLocally by remember(word.id, word.status) { mutableStateOf(word.status == "MASTERED") }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = ObsidianDark,
        dragHandle = null
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.92f)
        ) {
            // Top Header Bar with Close Button & CEFR
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    CefrBadge(cefr = word.cefr)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = word.partOfSpeech.uppercase(),
                        color = ElectricCyan,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 1.sp
                    )
                    if (word.scholarship) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(6.dp))
                                .background(NeonViolet.copy(alpha = 0.2f))
                                .border(1.dp, NeonViolet.copy(alpha = 0.4f), RoundedCornerShape(6.dp))
                                .padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Text("🎓 SCHOLARSHIP", color = PurpleLight, fontSize = 9.5.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // Top-Right X Close Button
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(SlateSurface)
                        .border(1.dp, SlateBorder, CircleShape)
                        .testTag("btn_close_word_sheet")
                ) {
                    Icon(
                        Icons.Default.Close,
                        contentDescription = "Close",
                        tint = TextSecondary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }

            // Scrollable Content
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Word Card: Title, IPA & Audio Accent Selector
                Card(
                    colors = CardDefaults.cardColors(containerColor = SlateSurface),
                    shape = RoundedCornerShape(20.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = word.word,
                                    color = Color.White,
                                    fontSize = 28.sp,
                                    fontWeight = FontWeight.Black,
                                    letterSpacing = (-0.5).sp
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "US: ${word.ipaUs}   UK: ${word.ipaUk}",
                                    color = TextSecondary,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Medium
                                )
                                if (word.usPronounceGuide.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = "🗣️ ${word.usPronounceGuide}",
                                        color = GoldYellow,
                                        fontSize = 11.5.sp,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }

                            Text(
                                text = word.khmer,
                                color = KhmerTextGlow,
                                fontSize = 24.sp,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.End
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Audio Accent Selector & Speed Row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            // US Accent Chip
                            AccentSelectChip(
                                flag = "🇺🇸",
                                label = "US",
                                isSelected = localAccent == "US",
                                onClick = {
                                    localAccent = "US"
                                    onSelectAccent("US")
                                    onPlayUs(word.word)
                                },
                                testTag = "btn_audio_us"
                            )

                            // UK Accent Chip
                            AccentSelectChip(
                                flag = "🇬🇧",
                                label = "UK",
                                isSelected = localAccent == "UK",
                                onClick = {
                                    localAccent = "UK"
                                    onSelectAccent("UK")
                                    onPlayUk(word.word)
                                },
                                testTag = "btn_audio_uk"
                            )

                            // KH Accent Chip
                            AccentSelectChip(
                                flag = "🇰🇭",
                                label = "KH",
                                isSelected = localAccent == "KH",
                                onClick = {
                                    localAccent = "KH"
                                    onSelectAccent("KH")
                                    onPlayKhmer(word.khmer)
                                },
                                testTag = "btn_audio_khmer"
                            )

                            // Speed Toggle
                            Box(
                                modifier = Modifier
                                    .height(36.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(SlateSurfaceVariant)
                                    .border(1.dp, SlateBorder, RoundedCornerShape(10.dp))
                                    .clickable {
                                        val nextSpeed = when (audioSpeed) {
                                            1.0f -> 0.75f
                                            0.75f -> 0.5f
                                            else -> 1.0f
                                        }
                                        onSpeedChange(nextSpeed)
                                    }
                                    .padding(horizontal = 8.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${audioSpeed}x",
                                    color = ElectricCyan,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                // Khmer In-Depth Explanation
                Card(
                    colors = CardDefaults.cardColors(containerColor = SlateSurface),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text("🇰🇭", fontSize = 15.sp)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = if (isKhmer) "ការពន្យល់លម្អិតជាភាសាខ្មែរ" else "Khmer Detailed Explanation",
                                color = KhmerTextGlow,
                                fontSize = 12.5.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = word.khmerExplanation,
                            color = TextPrimary,
                            fontSize = 13.5.sp,
                            lineHeight = 20.sp
                        )
                    }
                }

                // Simple vs Advanced Meaning
                Card(
                    colors = CardDefaults.cardColors(containerColor = SlateSurface),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Column {
                            Text(
                                text = "🟢 Simple Meaning (A1-A2):",
                                color = NeonEmerald,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = word.simpleMeaning,
                                color = TextPrimary,
                                fontSize = 12.5.sp
                            )
                        }
                        Divider(color = SlateBorderSubtle)
                        Column {
                            Text(
                                text = "🟣 Advanced / Academic Meaning (C1-C2):",
                                color = PurpleLight,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = word.advancedMeaning,
                                color = TextPrimary,
                                fontSize = 12.5.sp
                            )
                        }
                    }
                }

                // Graded Examples
                Card(
                    colors = CardDefaults.cardColors(containerColor = SlateSurface),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "📚 Graded Context Examples:",
                            color = GoldYellow,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )

                        // Simple Example
                        ExampleItem(
                            badge = "A1/A2 Example",
                            badgeColor = NeonEmerald,
                            en = word.simpleExample,
                            km = word.khmerExample,
                            onPlay = { onPlayUs(word.simpleExample) }
                        )

                        // Academic Example
                        if (word.academicExample.isNotBlank()) {
                            ExampleItem(
                                badge = "Academic / IELTS Example",
                                badgeColor = ElectricCyan,
                                en = word.academicExample,
                                km = "",
                                onPlay = { onPlayUs(word.academicExample) }
                            )
                        }

                        // Scholarship Example
                        if (word.scholarshipExample.isNotBlank()) {
                            ExampleItem(
                                badge = "🎓 Scholarship Statement Example",
                                badgeColor = PurpleLight,
                                en = word.scholarshipExample,
                                km = "",
                                onPlay = { onPlayUs(word.scholarshipExample) }
                            )
                        }
                    }
                }

                // Synonyms, Antonyms, Word Family & Collocations
                Card(
                    colors = CardDefaults.cardColors(containerColor = SlateSurface),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(14.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        if (word.synonyms.isNotBlank()) {
                            Text(
                                text = "✨ Synonyms: ${word.synonyms}",
                                color = ElectricCyan,
                                fontSize = 12.sp
                            )
                        }
                        if (word.antonyms.isNotBlank()) {
                            Text(
                                text = "❌ Antonyms: ${word.antonyms}",
                                color = AmberOrange,
                                fontSize = 12.sp
                            )
                        }
                        if (word.wordFamily.isNotBlank()) {
                            Text(
                                text = "🌳 Word Family: ${word.wordFamily}",
                                color = GoldYellow,
                                fontSize = 12.sp
                            )
                        }
                        if (word.collocations.isNotBlank()) {
                            Text(
                                text = "🔗 Collocations: ${word.collocations}",
                                color = PurpleLight,
                                fontSize = 12.sp
                            )
                        }
                    }
                }

                // Next Word / Mastered Confirmation Card (Shown when mastered)
                AnimatedVisibility(
                    visible = isMasteredLocally,
                    enter = slideInVertically() + fadeIn(),
                    exit = fadeOut()
                ) {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = NeonEmerald.copy(alpha = 0.12f)),
                        shape = RoundedCornerShape(16.dp),
                        border = androidx.compose.foundation.BorderStroke(1.dp, NeonEmerald.copy(alpha = 0.5f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (isKhmer) "🎉 ពាក្យបានចេះស្ទាត់!" else "🎉 WORD MASTERED!",
                                    color = NeonEmerald,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Black
                                )
                                Text(
                                    text = "+10 XP Awarded",
                                    color = GoldYellow,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Button(
                                onClick = onNextWord,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = NeonEmerald,
                                    contentColor = ObsidianDark
                                ),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.testTag("btn_next_word_banner")
                            ) {
                                Text(
                                    text = if (isKhmer) "ពាក្យបន្ទាប់ ➡" else "NEXT WORD →",
                                    color = ObsidianDark,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Black
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }

            // -------------------------------------------------------------
            // FIXED BOTTOM ACTION BAR
            // Exactly 3 equal-width, highly-polished, responsive buttons:
            // [ 🎙 Pronounce ] [ ✨ AI Tutor ] [ ✓ Mastered ]
            // -------------------------------------------------------------
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .navigationBarsPadding(),
                color = SlateSurfaceVariant,
                tonalElevation = 8.dp,
                border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorderSubtle)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // 1. PRONOUNCE BUTTON
                    DetailActionButton(
                        icon = if (isAudioPlaying) Icons.Default.VolumeUp else Icons.Default.Mic,
                        label = if (isAudioPlaying) "Playing..." else "Pronounce",
                        accentColor = ElectricCyan,
                        isActive = isAudioPlaying,
                        activeBgColor = ElectricCyan.copy(alpha = 0.25f),
                        activeContentColor = ElectricCyan,
                        onClick = {
                            if (word.word.isBlank()) {
                                onShowToast("Audio unavailable")
                                return@DetailActionButton
                            }
                            isAudioPlaying = true
                            when (localAccent.uppercase()) {
                                "UK" -> onPlayUk(word.word)
                                "KH" -> onPlayKhmer(word.khmer)
                                else -> onPlayUs(word.word)
                            }
                            coroutineScope.launch {
                                delay(1200)
                                isAudioPlaying = false
                            }
                        },
                        modifier = Modifier.weight(1f),
                        testTag = "btn_detail_pronounce"
                    )

                    // 2. AI TUTOR BUTTON
                    DetailActionButton(
                        icon = Icons.Default.AutoAwesome,
                        label = "AI Tutor",
                        accentColor = NeonViolet,
                        isActive = false,
                        onClick = {
                            onAskAiTutor(word.word)
                        },
                        modifier = Modifier.weight(1f),
                        testTag = "btn_detail_ai_tutor"
                    )

                    // 3. MASTERED BUTTON
                    DetailActionButton(
                        icon = Icons.Default.CheckCircle,
                        label = if (isMasteredLocally) "✓ Mastered" else "Mastered",
                        accentColor = NeonEmerald,
                        isActive = isMasteredLocally,
                        activeBgColor = NeonEmerald,
                        activeContentColor = ObsidianDark,
                        onClick = {
                            if (isMasteredLocally) {
                                onShowToast(if (isKhmer) "ពាក្យនេះបានចេះរួចរាល់ហើយ" else "Already mastered")
                            } else {
                                isMasteredLocally = true
                                onMarkMastered(word)
                            }
                        },
                        modifier = Modifier.weight(1f),
                        testTag = "btn_detail_mastered"
                    )
                }
            }
        }
    }
}

@Composable
private fun DetailActionButton(
    icon: ImageVector,
    label: String,
    accentColor: Color,
    isActive: Boolean = false,
    activeBgColor: Color = accentColor,
    activeContentColor: Color = ObsidianDark,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = ""
) {
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.95f else 1f,
        label = "btn_scale"
    )

    val bgColor = if (isActive) activeBgColor else accentColor.copy(alpha = 0.12f)
    val contentColor = if (isActive) activeContentColor else accentColor
    val borderColor = if (isActive) accentColor else accentColor.copy(alpha = 0.5f)

    Box(
        modifier = modifier
            .heightIn(min = 56.dp)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clip(RoundedCornerShape(14.dp))
            .background(bgColor)
            .border(1.2.dp, borderColor, RoundedCornerShape(14.dp))
            .pointerInput(Unit) {
                detectTapGestures(
                    onPress = {
                        isPressed = true
                        tryAwaitRelease()
                        isPressed = false
                    },
                    onTap = { onClick() }
                )
            }
            .padding(horizontal = 4.dp, vertical = 6.dp)
            .testTag(testTag),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = contentColor,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.height(3.dp))
            Text(
                text = label,
                color = contentColor,
                fontSize = 12.sp,
                fontWeight = if (isActive) FontWeight.Black else FontWeight.Bold,
                textAlign = TextAlign.Center,
                maxLines = 1,
                softWrap = false
            )
        }
    }
}

@Composable
private fun AccentSelectChip(
    flag: String,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    testTag: String
) {
    val bgColor = if (isSelected) ElectricCyan.copy(alpha = 0.2f) else SlateSurfaceVariant
    val borderColor = if (isSelected) ElectricCyan else SlateBorder
    val textColor = if (isSelected) ElectricCyan else TextPrimary

    Box(
        modifier = Modifier
            .height(36.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(bgColor)
            .border(1.dp, borderColor, RoundedCornerShape(10.dp))
            .clickable { onClick() }
            .padding(horizontal = 10.dp)
            .testTag(testTag),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Text(flag, fontSize = 13.sp)
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = label,
                color = textColor,
                fontSize = 11.5.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
private fun ExampleItem(
    badge: String,
    badgeColor: Color,
    en: String,
    km: String,
    onPlay: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(ObsidianDark.copy(alpha = 0.6f))
            .border(1.dp, SlateBorderSubtle, RoundedCornerShape(10.dp))
            .padding(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = badge, color = badgeColor, fontSize = 10.5.sp, fontWeight = FontWeight.Bold)
            Icon(
                Icons.Default.VolumeUp,
                contentDescription = "Play Example",
                tint = badgeColor,
                modifier = Modifier
                    .size(18.dp)
                    .clickable { onPlay() }
            )
        }
        Spacer(modifier = Modifier.height(3.dp))
        Text(text = "\"$en\"", color = TextPrimary, fontSize = 12.5.sp, lineHeight = 17.sp)
        if (km.isNotBlank()) {
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = km, color = KhmerTextGlow, fontSize = 11.5.sp)
        }
    }
}
