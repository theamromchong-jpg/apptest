package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.ScholarshipInterviewQuestion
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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AiTutorSheet(
    tutorMessages: List<Pair<Boolean, String>>,
    tutorInputText: String,
    isTutorLoading: Boolean,
    onInputChange: (String) -> Unit,
    onSendMessage: (String) -> Unit,
    interviewQuestions: List<ScholarshipInterviewQuestion>,
    currentInterviewIndex: Int,
    interviewAnswerText: String,
    interviewFeedback: String?,
    isEvaluatingInterview: Boolean,
    onSelectInterviewQuestion: (Int) -> Unit,
    onInterviewAnswerChange: (String) -> Unit,
    onEvaluateInterview: () -> Unit,
    onDismiss: () -> Unit,
    isKhmer: Boolean
) {
    var selectedTab by remember { mutableIntStateOf(0) }

    val quickPrompts = listOf(
        "Explain this word.",
        "Give me a simple sentence.",
        "Give me an advanced sentence.",
        "Explain the difference between this word and its synonyms.",
        "Explain it in Khmer.",
        "Give me a scholarship example.",
        "Give me an IELTS example.",
        "Give me a TOEFL example."
    )

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        containerColor = NavySurface,
        dragHandle = null
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.92f)
                .padding(16.dp)
        ) {
            // Top Bar
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(32.dp)
                            .clip(CircleShape)
                            .background(RoyalPurple.copy(alpha = 0.3f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.AutoAwesome, contentDescription = "AI", tint = PurpleLight, modifier = Modifier.size(18.dp))
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Column {
                        Text(
                            text = if (isKhmer) "គ្រូបង្រៀន AI & ហាត់សម្ភាសន៍" else "AI ENGLISH TUTOR & INTERVIEW",
                            color = TextPrimary,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Powered by Gemini AI • Educational Practice Mode",
                            color = TextSecondary,
                            fontSize = 9.5.sp
                        )
                    }
                }

                IconButton(onClick = onDismiss, modifier = Modifier.size(28.dp).testTag("btn_close_ai_tutor")) {
                    Icon(Icons.Default.Close, contentDescription = "Close", tint = TextSecondary)
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Tabs: 1. AI Tutor Chat | 2. Scholarship Interview Simulator
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = NavySurfaceVariant,
                contentColor = TextPrimary,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                        color = if (selectedTab == 0) PurpleLight else GoldYellow
                    )
                },
                modifier = Modifier.clip(RoundedCornerShape(10.dp))
            ) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    text = {
                        Text(
                            text = if (isKhmer) "💬 គ្រូបង្រៀន AI" else "💬 AI Tutor",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (selectedTab == 0) PurpleLight else TextSecondary
                        )
                    }
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    text = {
                        Text(
                            text = if (isKhmer) "🎓 សម្ភាសន៍អាហារូបករណ៍" else "🎓 Scholarship Interview",
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (selectedTab == 1) GoldYellow else TextSecondary
                        )
                    }
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            if (selectedTab == 0) {
                // Tab 0: AI Tutor Chat
                Column(modifier = Modifier.weight(1f)) {
                    // Quick Prompts Chips
                    LazyRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        items(quickPrompts) { prompt ->
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(NavySurfaceVariant)
                                    .border(1.dp, NavyCardBorder, RoundedCornerShape(12.dp))
                                    .clickable { onSendMessage(prompt) }
                                    .padding(horizontal = 10.dp, vertical = 5.dp)
                            ) {
                                Text(text = prompt, color = NeonCyan, fontSize = 11.sp)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Messages List
                    LazyColumn(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        if (tutorMessages.isEmpty()) {
                            item {
                                Card(
                                    colors = CardDefaults.cardColors(containerColor = NavySurfaceVariant),
                                    shape = RoundedCornerShape(12.dp),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text(
                                            text = "👋 Welcome to AI English Mastery Tutor!",
                                            color = TextPrimary,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = if (isKhmer)
                                                "អ្នកអាចសួរអំពីការពន្យល់ពាក្យ ការបកប្រែជាភាសាខ្មែរ ឧទាហរណ៍កម្រិត C1 ការប្រៀបធៀបសំឡេង US/UK ឬការត្រៀម IELTS/TOEFL!"
                                            else
                                                "Ask me to explain any word in Khmer, give C1 academic sentences, explain US/UK accent nuances, or prepare IELTS & Scholarship applications!",
                                            color = TextSecondary,
                                            fontSize = 11.5.sp,
                                            lineHeight = 16.sp
                                        )
                                    }
                                }
                            }
                        }

                        items(tutorMessages) { (isUser, msg) ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = if (isUser) Arrangement.End else Arrangement.Start
                            ) {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth(0.88f)
                                        .clip(RoundedCornerShape(12.dp))
                                        .background(if (isUser) RoyalPurple.copy(alpha = 0.4f) else NavySurfaceVariant)
                                        .border(1.dp, if (isUser) RoyalPurple else NavyCardBorder, RoundedCornerShape(12.dp))
                                        .padding(10.dp)
                                ) {
                                    Column {
                                        Text(
                                            text = if (isUser) "You" else "🌍 AI Tutor",
                                            color = if (isUser) NeonCyan else PurpleLight,
                                            fontSize = 10.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Spacer(modifier = Modifier.height(2.dp))
                                        Text(
                                            text = msg,
                                            color = TextPrimary,
                                            fontSize = 12.5.sp,
                                            lineHeight = 17.sp
                                        )
                                    }
                                }
                            }
                        }

                        if (isTutorLoading) {
                            item {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.Start
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(NavySurfaceVariant)
                                            .padding(10.dp)
                                    ) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            CircularProgressIndicator(
                                                modifier = Modifier.size(16.dp),
                                                color = PurpleLight,
                                                strokeWidth = 2.dp
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text("AI Tutor is preparing explanation...", color = TextSecondary, fontSize = 11.sp)
                                        }
                                    }
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Input Field
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        OutlinedTextField(
                            value = tutorInputText,
                            onValueChange = onInputChange,
                            placeholder = { Text(if (isKhmer) "សួរសំណួរទៅកាន់ AI..." else "Ask AI tutor in English or Khmer...", fontSize = 12.sp, color = TextTertiary) },
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = PurpleLight,
                                unfocusedBorderColor = NavyCardBorder,
                                focusedTextColor = TextPrimary,
                                unfocusedTextColor = TextPrimary,
                                cursorColor = NeonCyan
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.weight(1f).height(48.dp).testTag("input_ai_tutor")
                        )

                        Button(
                            onClick = { onSendMessage(tutorInputText) },
                            enabled = tutorInputText.isNotBlank() && !isTutorLoading,
                            colors = ButtonDefaults.buttonColors(containerColor = RoyalPurple),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.size(48.dp).testTag("btn_send_ai_tutor"),
                            contentPadding = androidx.compose.foundation.layout.PaddingValues(0.dp)
                        ) {
                            Icon(Icons.Default.Send, contentDescription = "Send", tint = TextPrimary, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            } else {
                // Tab 1: Scholarship Interview Simulator
                val currentQ = interviewQuestions.getOrNull(currentInterviewIndex) ?: interviewQuestions.first()

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    // Question Switcher Chips
                    item {
                        LazyRow(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            itemsIndexed(interviewQuestions) { idx, q ->
                                val isSelected = idx == currentInterviewIndex
                                Box(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(if (isSelected) GoldYellow.copy(alpha = 0.25f) else NavySurfaceVariant)
                                        .border(1.dp, if (isSelected) GoldYellow else NavyCardBorder, RoundedCornerShape(10.dp))
                                        .clickable { onSelectInterviewQuestion(idx) }
                                        .padding(horizontal = 10.dp, vertical = 6.dp)
                                ) {
                                    Text(
                                        text = "Q${idx + 1}: ${q.category}",
                                        color = if (isSelected) GoldYellow else TextSecondary,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }

                    // Active Interview Question Card
                    item {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = NavySurfaceVariant),
                            shape = RoundedCornerShape(12.dp),
                            border = androidx.compose.foundation.BorderStroke(1.dp, GoldYellow.copy(alpha = 0.5f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text("🎓", fontSize = 16.sp)
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = "INTERVIEW PROMPT:",
                                        color = GoldYellow,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "\"${currentQ.question}\"",
                                    color = TextPrimary,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = currentQ.questionKhmer,
                                    color = KhmerTextGlow,
                                    fontSize = 12.sp
                                )

                                Spacer(modifier = Modifier.height(8.dp))
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(NavyBackground)
                                        .padding(6.dp)
                                ) {
                                    Text(
                                        text = "💡 Advice: ${currentQ.tips}",
                                        color = TextSecondary,
                                        fontSize = 10.5.sp
                                    )
                                }
                            }
                        }
                    }

                    // Candidate Answer Input Box
                    item {
                        Column {
                            Text(
                                text = if (isKhmer) "ចម្លើយរបស់អ្នក (ឆ្លើយជាភាសាអង់គ្លេស):" else "Your Practice Answer (in English):",
                                color = NeonCyan,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            OutlinedTextField(
                                value = interviewAnswerText,
                                onValueChange = onInterviewAnswerChange,
                                placeholder = {
                                    Text(
                                        "Type your complete scholarship response using academic vocabulary...",
                                        fontSize = 11.5.sp,
                                        color = TextTertiary
                                    )
                                },
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = NeonCyan,
                                    unfocusedBorderColor = NavyCardBorder,
                                    focusedTextColor = TextPrimary,
                                    unfocusedTextColor = TextPrimary
                                ),
                                shape = RoundedCornerShape(12.dp),
                                minLines = 3,
                                maxLines = 6,
                                modifier = Modifier.fillMaxWidth().testTag("input_interview_answer")
                            )
                        }
                    }

                    // Evaluate CTA
                    item {
                        Button(
                            onClick = onEvaluateInterview,
                            enabled = interviewAnswerText.isNotBlank() && !isEvaluatingInterview,
                            colors = ButtonDefaults.buttonColors(containerColor = GoldYellow),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth().height(42.dp).testTag("btn_evaluate_interview")
                        ) {
                            if (isEvaluatingInterview) {
                                CircularProgressIndicator(color = NavyBackground, modifier = Modifier.size(20.dp), strokeWidth = 2.dp)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text("Analyzing Vocabulary & Grammar...", color = NavyBackground, fontSize = 12.sp)
                            } else {
                                Icon(Icons.Default.School, contentDescription = "Evaluate", tint = NavyBackground, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("GET PRACTICE FEEDBACK (+50 XP)", color = NavyBackground, fontSize = 12.sp, fontWeight = FontWeight.Black)
                            }
                        }
                    }

                    // Feedback Box
                    if (interviewFeedback != null) {
                        item {
                            Card(
                                colors = CardDefaults.cardColors(containerColor = NavySurfaceVariant),
                                shape = RoundedCornerShape(12.dp),
                                border = androidx.compose.foundation.BorderStroke(1.dp, NeonCyan),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text("📊", fontSize = 16.sp)
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = "EVALUATION & UPGRADE RECOMMENDATIONS:",
                                            color = NeonCyan,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = interviewFeedback,
                                        color = TextPrimary,
                                        fontSize = 12.sp,
                                        lineHeight = 17.sp
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
