package com.example.ui.screens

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.QuizQuestion
import com.example.data.model.QuizType
import com.example.ui.components.CefrBadge
import com.example.ui.theme.AmberOrange
import com.example.ui.theme.CrimsonPink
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

@Composable
fun QuizModal(
    questions: List<QuizQuestion>,
    currentIndex: Int,
    score: Int,
    selectedOption: Int?,
    isAnswerSubmitted: Boolean,
    spellingInput: String,
    isQuizFinished: Boolean,
    earnedXp: Int,
    onOptionSelected: (Int) -> Unit,
    onSpellingChange: (String) -> Unit,
    onSubmitSpelling: () -> Unit,
    onNextQuestion: () -> Unit,
    onPlayAudio: (String) -> Unit,
    onDismiss: () -> Unit,
    isKhmer: Boolean
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .clip(RoundedCornerShape(20.dp))
                .border(1.dp, GoldYellow, RoundedCornerShape(20.dp)),
            color = NavySurface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(18.dp)
                    .verticalScroll(rememberScrollState())
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("⚡", fontSize = 18.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isKhmer) "ការប្រកួតប្រជែងសំណួរវាក្យសព្ទ" else "VOCABULARY QUIZ ARENA",
                            color = GoldYellow,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    IconButton(onClick = onDismiss, modifier = Modifier.size(24.dp).testTag("btn_close_quiz")) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = TextSecondary)
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                if (!isQuizFinished && questions.isNotEmpty()) {
                    val currentQ = questions.getOrNull(currentIndex) ?: return@Surface

                    // Progress bar
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Question ${currentIndex + 1} of ${questions.size}",
                            color = TextSecondary,
                            fontSize = 11.sp
                        )
                        CefrBadge(cefr = currentQ.cefr)
                    }

                    Spacer(modifier = Modifier.height(4.dp))
                    LinearProgressIndicator(
                        progress = { (currentIndex + 1).toFloat() / questions.size },
                        color = GoldYellow,
                        trackColor = NavySurfaceVariant,
                        modifier = Modifier.fillMaxWidth().height(4.dp).clip(RoundedCornerShape(2.dp))
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Question Card
                    Card(
                        colors = CardDefaults.cardColors(containerColor = NavySurfaceVariant),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = if (isKhmer) currentQ.promptKhmer else currentQ.prompt,
                                color = TextPrimary,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Bold
                            )

                            if (currentQ.type == QuizType.LISTENING || currentQ.type == QuizType.SPELLING) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Button(
                                    onClick = { onPlayAudio(currentQ.audioText) },
                                    colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.fillMaxWidth().height(36.dp)
                                ) {
                                    Icon(Icons.Default.VolumeUp, contentDescription = "Listen", tint = NavyBackground, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("🔊 Tap to Play Audio", color = NavyBackground, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Options or Spelling Input
                    if (currentQ.type == QuizType.SPELLING) {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = spellingInput,
                                onValueChange = onSpellingChange,
                                placeholder = { Text("Type word here...", color = TextTertiary, fontSize = 12.sp) },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = NeonCyan,
                                    unfocusedBorderColor = NavyCardBorder,
                                    focusedTextColor = TextPrimary,
                                    unfocusedTextColor = TextPrimary
                                ),
                                enabled = !isAnswerSubmitted,
                                singleLine = true,
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier.fillMaxWidth().testTag("input_spelling")
                            )

                            if (!isAnswerSubmitted) {
                                Button(
                                    onClick = onSubmitSpelling,
                                    enabled = spellingInput.isNotBlank(),
                                    colors = ButtonDefaults.buttonColors(containerColor = GoldYellow),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.fillMaxWidth().height(38.dp)
                                ) {
                                    Text("SUBMIT SPELLING", color = NavyBackground, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                                }
                            }
                        }
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            currentQ.options.forEachIndexed { optIdx, optText ->
                                val isSelected = selectedOption == optIdx
                                val isCorrectOption = optIdx == currentQ.correctIndex

                                val (boxBg, boxBorder, textColor) = when {
                                    !isAnswerSubmitted -> {
                                        if (isSelected) Triple(ElectricBlue.copy(alpha = 0.2f), ElectricBlue, TextPrimary)
                                        else Triple(NavySurfaceVariant, NavyCardBorder, TextPrimary)
                                    }
                                    isCorrectOption -> Triple(EmeraldGreen.copy(alpha = 0.25f), EmeraldGreen, EmeraldGreen)
                                    isSelected -> Triple(CrimsonPink.copy(alpha = 0.25f), CrimsonPink, CrimsonPink)
                                    else -> Triple(NavySurfaceVariant, NavyCardBorder, TextSecondary)
                                }

                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(boxBg)
                                        .border(1.dp, boxBorder, RoundedCornerShape(10.dp))
                                        .clickable(enabled = !isAnswerSubmitted) {
                                            onOptionSelected(optIdx)
                                        }
                                        .padding(horizontal = 14.dp, vertical = 10.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "${('A' + optIdx)}.  $optText",
                                            color = textColor,
                                            fontSize = 13.sp,
                                            fontWeight = if (isSelected || isCorrectOption) FontWeight.Bold else FontWeight.Normal,
                                            modifier = Modifier.weight(1f)
                                        )

                                        if (isAnswerSubmitted && isCorrectOption) {
                                            Icon(Icons.Default.Check, contentDescription = "Correct", tint = EmeraldGreen, modifier = Modifier.size(18.dp))
                                        }
                                    }
                                }
                            }
                        }
                    }

                    // Explanation & Next Button if submitted
                    if (isAnswerSubmitted) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Card(
                            colors = CardDefaults.cardColors(containerColor = NavySurfaceVariant),
                            shape = RoundedCornerShape(10.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, NeonCyan.copy(alpha = 0.4f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Text(
                                    text = "💡 Explanation:",
                                    color = NeonCyan,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = if (isKhmer) currentQ.explanationKhmer else currentQ.explanation,
                                    color = TextPrimary,
                                    fontSize = 12.sp
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = onNextQuestion,
                            colors = ButtonDefaults.buttonColors(containerColor = GoldYellow),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier.fillMaxWidth().height(40.dp).testTag("btn_next_quiz")
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = if (currentIndex + 1 < questions.size) "NEXT QUESTION" else "FINISH QUIZ",
                                    color = NavyBackground,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Icon(Icons.Default.ArrowForward, contentDescription = "Next", tint = NavyBackground, modifier = Modifier.size(16.dp))
                            }
                        }
                    }
                } else {
                    // Finished Screen
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.linearGradient(
                                        listOf(GoldYellow, AmberOrange)
                                    )
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(Icons.Default.EmojiEvents, contentDescription = "Quiz Completed", tint = NavyBackground, modifier = Modifier.size(36.dp))
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Text(
                            text = if (isKhmer) "🎉 ការប្រកួតសំណួរត្រូវបានបញ្ចប់!" else "🎉 QUIZ COMPLETE!",
                            color = TextPrimary,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "Score: $score / ${questions.size} Correct",
                            color = NeonCyan,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(GoldYellow.copy(alpha = 0.2f))
                                .border(1.dp, GoldYellow, RoundedCornerShape(12.dp))
                                .padding(horizontal = 16.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = "+$earnedXp XP EARNED! ⚡",
                                color = GoldYellow,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Black
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = onDismiss,
                            colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth().height(42.dp).testTag("btn_close_quiz_finished")
                        ) {
                            Text(if (isKhmer) "ត្រឡប់ទៅផ្ទាំងដើម" else "CONTINUE", color = NavyBackground, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }
        }
    }
}
