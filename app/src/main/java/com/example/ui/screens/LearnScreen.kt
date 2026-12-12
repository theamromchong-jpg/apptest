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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.HourglassEmpty
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.VocabularyEntity
import com.example.ui.components.CefrBadge
import com.example.ui.state.ActiveModal
import com.example.ui.state.AppUiState
import com.example.ui.state.LearnSubTab
import com.example.ui.theme.AmberOrange
import com.example.ui.theme.ColorA1
import com.example.ui.theme.ColorA2
import com.example.ui.theme.ColorB1
import com.example.ui.theme.ColorB2
import com.example.ui.theme.ColorC1
import com.example.ui.theme.ColorC2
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
import com.example.ui.viewmodel.MasteryViewModel

@Composable
fun LearnScreen(
    state: AppUiState,
    viewModel: MasteryViewModel,
    modifier: Modifier = Modifier
) {
    val isKhmer = state.userProfile.appLanguage == "KM"
    val subTabs = listOf(
        Pair(LearnSubTab.ALL, if (isKhmer) "📚 វាក្យសព្ទទាំងអស់" else "📚 All Words"),
        Pair(LearnSubTab.PROGRESSION, if (isKhmer) "🔄 ការវិវត្តពាក្យ" else "🔄 Word Progression"),
        Pair(LearnSubTab.SRS_REVIEW, if (isKhmer) "🔁 ពិនិត្យឡើងវិញ (SRS)" else "🔁 SRS Review"),
        Pair(LearnSubTab.SCHOLARSHIP, if (isKhmer) "🎓 អាហារូបករណ៍" else "🎓 Scholarship"),
        Pair(LearnSubTab.IELTS, if (isKhmer) "📝 IELTS" else "📝 IELTS"),
        Pair(LearnSubTab.TOEFL, if (isKhmer) "🎯 TOEFL" else "🎯 TOEFL"),
        Pair(LearnSubTab.WEAK_WORDS, if (isKhmer) "🔴 ពាក្យខ្សោយ" else "🔴 Weak Words")
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(NavyBackground)
    ) {
        // Top Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = if (isKhmer) "📖 មជ្ឈមណ្ឌលសិក្សាភាសាអង់គ្លេស" else "📖 ENGLISH LEARNING HUB",
                    color = TextPrimary,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Black
                )
                Text(
                    text = "A1 → C2 • Simple to Advanced • Academic & Global",
                    color = TextSecondary,
                    fontSize = 10.sp
                )
            }

            Button(
                onClick = { viewModel.startPlacementTest() },
                colors = ButtonDefaults.buttonColors(containerColor = NeonCyan.copy(alpha = 0.2f)),
                border = androidx.compose.foundation.BorderStroke(1.dp, NeonCyan),
                shape = RoundedCornerShape(8.dp),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                modifier = Modifier.height(30.dp).testTag("btn_placement_test")
            ) {
                Text("🎯 Placement Test", color = NeonCyan, fontSize = 10.5.sp, fontWeight = FontWeight.Bold)
            }
        }

        // Sub-Tabs Row
        ScrollableTabRow(
            selectedTabIndex = subTabs.indexOfFirst { it.first == state.learnSubTab }.coerceAtLeast(0),
            containerColor = NavySurfaceVariant,
            contentColor = TextPrimary,
            edgePadding = 12.dp,
            indicator = { tabPositions ->
                val tabIdx = subTabs.indexOfFirst { it.first == state.learnSubTab }.coerceAtLeast(0)
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[tabIdx]),
                    color = NeonCyan
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            subTabs.forEach { (subTab, title) ->
                val isSelected = state.learnSubTab == subTab
                Tab(
                    selected = isSelected,
                    onClick = { viewModel.setLearnSubTab(subTab) },
                    text = {
                        Text(
                            text = title,
                            color = if (isSelected) NeonCyan else TextSecondary,
                            fontSize = 12.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                )
            }
        }

        // Content Area based on selected sub-tab
        when (state.learnSubTab) {
            LearnSubTab.ALL -> AllWordsTabContent(state, viewModel, isKhmer)
            LearnSubTab.PROGRESSION -> ProgressionTabContent(state, viewModel, isKhmer)
            LearnSubTab.SRS_REVIEW -> SrsReviewTabContent(state, viewModel, isKhmer)
            LearnSubTab.SCHOLARSHIP -> ScholarshipTabContent(state, viewModel, isKhmer)
            LearnSubTab.IELTS -> ExamModeTabContent("IELTS", state.vocabularyList.filter { it.ielts }, viewModel, isKhmer)
            LearnSubTab.TOEFL -> ExamModeTabContent("TOEFL", state.vocabularyList.filter { it.toefl }, viewModel, isKhmer)
            LearnSubTab.WEAK_WORDS -> WeakWordsTabContent(state, viewModel, isKhmer)
            else -> AllWordsTabContent(state, viewModel, isKhmer)
        }
    }
}

@Composable
private fun AllWordsTabContent(
    state: AppUiState,
    viewModel: MasteryViewModel,
    isKhmer: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 14.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        // Search Box
        OutlinedTextField(
            value = state.searchQuery,
            onValueChange = { viewModel.setSearchQuery(it) },
            placeholder = { Text(if (isKhmer) "ស្វែងរកពាក្យ ឬអត្ថន័យខ្មែរ..." else "Search English, Khmer or category...", fontSize = 12.sp, color = TextTertiary) },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = "Search", tint = TextSecondary, modifier = Modifier.size(18.dp)) },
            trailingIcon = {
                if (state.searchQuery.isNotBlank()) {
                    IconButton(onClick = { viewModel.setSearchQuery("") }) {
                        Icon(Icons.Default.Clear, contentDescription = "Clear", tint = TextSecondary, modifier = Modifier.size(16.dp))
                    }
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = NeonCyan,
                unfocusedBorderColor = NavyCardBorder,
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary,
                focusedContainerColor = NavySurfaceVariant,
                unfocusedContainerColor = NavySurfaceVariant
            ),
            singleLine = true,
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.fillMaxWidth().height(46.dp).testTag("input_search_vocab")
        )

        Spacer(modifier = Modifier.height(8.dp))

        // CEFR Filter Chips
        val cefrTiers = listOf("ALL", "A1", "A2", "B1", "B2", "C1", "C2")
        LazyRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            items(cefrTiers) { tier ->
                val isSelected = (tier == "ALL" && state.selectedCefrFilter == null) || state.selectedCefrFilter == tier
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(8.dp))
                        .background(if (isSelected) ElectricBlue else NavySurfaceVariant)
                        .border(1.dp, if (isSelected) ElectricBlue else NavyCardBorder, RoundedCornerShape(8.dp))
                        .clickable { viewModel.setCefrFilter(if (tier == "ALL") null else tier) }
                        .padding(horizontal = 10.dp, vertical = 4.dp)
                ) {
                    Text(
                        text = tier,
                        color = if (isSelected) NavyBackground else TextSecondary,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        // Vocabulary List
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(state.filteredVocabularyList) { word ->
                VocabRowCard(
                    word = word,
                    onClick = { viewModel.selectWord(word) },
                    onPlayAudio = { viewModel.playUs(word.word) },
                    isKhmer = isKhmer
                )
            }
        }
    }
}

@Composable
private fun ProgressionTabContent(
    state: AppUiState,
    viewModel: MasteryViewModel,
    isKhmer: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(14.dp)
    ) {
        Text(
            text = if (isKhmer) "🔄 ផ្លូវនៃការវិវត្តពាក្យ (Vocabulary Progression Chains)" else "🔄 VOCABULARY PROGRESSION CHAINS",
            color = PurpleLight,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = if (isKhmer) "រៀនយល់ពីរបៀបដែលពាក្យសាមញ្ញ (A1) វិវត្តទៅជាពាក្យកម្រិតខ្ពស់ (C2)" else "See how basic words evolve into academic, professional vocabulary",
            color = TextSecondary,
            fontSize = 11.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Preset Progression Chain Card 1: Help Chain
        ProgressionChainCard(
            chainTitle = "Help (ជួយ) ➔ Support ➔ Assist ➔ Facilitate ➔ Contribute to",
            chainMeaningKhmer = "ការផ្តល់ជំនួយ / គាំទ្រ / សម្រួលកិច្ចការ",
            chainLevels = listOf("A1: help", "B1: support", "B2: assist", "C1: facilitate", "C2: contribute to"),
            onClick = {
                viewModel.loadProgressionGroup("prog_help")
                viewModel.openModal(ActiveModal.WORD_PROGRESSION)
            }
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Progression Chain Card 2: Big Chain
        ProgressionChainCard(
            chainTitle = "Big (ធំ) ➔ Huge ➔ Major ➔ Substantial ➔ Monumental ➔ Gargantuan",
            chainMeaningKhmer = "ទំហំធំធេង / សំខាន់ជាដុំកំភួន / អស្ចារ្យ",
            chainLevels = listOf("A1: big", "B1: major", "B2: substantial", "C1: monumental"),
            onClick = {
                viewModel.loadProgressionGroup("prog_big")
                viewModel.openModal(ActiveModal.WORD_PROGRESSION)
            }
        )

        Spacer(modifier = Modifier.height(14.dp))

        Button(
            onClick = {
                viewModel.loadProgressionGroup("prog_help")
                viewModel.openModal(ActiveModal.WORD_PROGRESSION)
            },
            colors = ButtonDefaults.buttonColors(containerColor = RoyalPurple),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.fillMaxWidth().height(42.dp)
        ) {
            Text("OPEN INTERACTIVE PROGRESSION VIEWER", color = TextPrimary, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
private fun ProgressionChainCard(
    chainTitle: String,
    chainMeaningKhmer: String,
    chainLevels: List<String>,
    onClick: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = NavySurfaceVariant),
        shape = RoundedCornerShape(12.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, RoyalPurple.copy(alpha = 0.5f)),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = chainTitle, color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
            Text(text = "🇰🇭 $chainMeaningKhmer", color = KhmerTextGlow, fontSize = 12.sp)
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                chainLevels.forEach { lvl ->
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(6.dp))
                            .background(RoyalPurple.copy(alpha = 0.2f))
                            .padding(horizontal = 6.dp, vertical = 2.dp)
                    ) {
                        Text(text = lvl, color = PurpleLight, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun SrsReviewTabContent(
    state: AppUiState,
    viewModel: MasteryViewModel,
    isKhmer: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(14.dp)
    ) {
        Text(
            text = if (isKhmer) "🔁 ប្រព័ន្ធរំលឹកឡើងវិញតាមកាលកំណត់ (Spaced Repetition)" else "🔁 SPACED REPETITION SYSTEM (SRS)",
            color = GoldYellow,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = if (isKhmer) "រំលឹកពាក្យនៅថ្ងៃទី ១, ៣, ៧, ១៤, ៣០ ថ្ងៃ ដើម្បីចងចាំបានយូរអង្វែង" else "Review vocabulary at 1, 3, 7, 14, and 30-day intervals",
            color = TextSecondary,
            fontSize = 11.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        // SRS Queue Stats Card
        Card(
            colors = CardDefaults.cardColors(containerColor = NavySurfaceVariant),
            shape = RoundedCornerShape(12.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(14.dp),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("DUE TODAY", color = TextTertiary, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    Text("${state.srsDueList.size}", color = AmberOrange, fontSize = 18.sp, fontWeight = FontWeight.Black)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("LEARNING", color = TextTertiary, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    Text("${state.vocabularyList.count { it.status == "LEARNING" }}", color = ElectricBlue, fontSize = 18.sp, fontWeight = FontWeight.Black)
                }
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("MASTERED", color = TextTertiary, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                    Text("${state.masteredWordsList.size}", color = EmeraldGreen, fontSize = 18.sp, fontWeight = FontWeight.Black)
                }
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        Button(
            onClick = { viewModel.startQuiz() },
            colors = ButtonDefaults.buttonColors(containerColor = GoldYellow),
            shape = RoundedCornerShape(10.dp),
            modifier = Modifier.fillMaxWidth().height(42.dp)
        ) {
            Text("START DAILY SPACED REVIEW QUIZ (+50 XP)", color = NavyBackground, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(state.srsDueList.ifEmpty { state.vocabularyList.take(5) }) { word ->
                VocabRowCard(
                    word = word,
                    onClick = { viewModel.selectWord(word) },
                    onPlayAudio = { viewModel.playUs(word.word) },
                    isKhmer = isKhmer
                )
            }
        }
    }
}

@Composable
private fun ScholarshipTabContent(
    state: AppUiState,
    viewModel: MasteryViewModel,
    isKhmer: Boolean
) {
    val scholarshipWords = state.vocabularyList.filter { it.scholarship }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(14.dp)
    ) {
        // Banner
        Card(
            colors = CardDefaults.cardColors(containerColor = NavySurfaceVariant),
            shape = RoundedCornerShape(12.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, PurpleLight.copy(alpha = 0.5f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("🎓", fontSize = 20.sp)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (isKhmer) "វគ្គត្រៀមអាហារូបករណ៍អន្តរជាតិ" else "SCHOLARSHIP MASTERY MODE",
                        color = PurpleLight,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Black
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "19 High-Impact Categories: Eligibility, Motivation Letter, Personal Statement, Leadership, Research, and Interview Simulator.",
                    color = TextSecondary,
                    fontSize = 11.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = { viewModel.openModal(ActiveModal.AI_TUTOR) },
                    colors = ButtonDefaults.buttonColors(containerColor = RoyalPurple),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth().height(36.dp)
                ) {
                    Text("OPEN SCHOLARSHIP INTERVIEW SIMULATOR 🎙️", color = TextPrimary, fontSize = 11.5.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "Essential Scholarship Vocabulary (${scholarshipWords.size} Words):",
            color = TextPrimary,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(6.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(scholarshipWords) { word ->
                VocabRowCard(
                    word = word,
                    onClick = { viewModel.selectWord(word) },
                    onPlayAudio = { viewModel.playUs(word.word) },
                    isKhmer = isKhmer
                )
            }
        }
    }
}

@Composable
private fun ExamModeTabContent(
    examName: String,
    words: List<VocabularyEntity>,
    viewModel: MasteryViewModel,
    isKhmer: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(14.dp)
    ) {
        Card(
            colors = CardDefaults.cardColors(containerColor = NavySurfaceVariant),
            shape = RoundedCornerShape(12.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, ElectricBlue.copy(alpha = 0.5f)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = "📝 $examName Academic Preparation Hub",
                    color = ElectricBlue,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Black
                )
                Text(
                    text = "Practice vocabulary in context, synonyms, paraphrasing, listening & speaking.\n* Practice estimate — not an official $examName score.",
                    color = TextSecondary,
                    fontSize = 10.5.sp
                )
                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = { viewModel.startQuiz() },
                    colors = ButtonDefaults.buttonColors(containerColor = ElectricBlue),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth().height(36.dp)
                ) {
                    Text("START $examName PRACTICE TEST", color = NavyBackground, fontSize = 11.5.sp, fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "$examName Target Words (${words.size}):",
            color = TextPrimary,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(6.dp))

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(words) { word ->
                VocabRowCard(
                    word = word,
                    onClick = { viewModel.selectWord(word) },
                    onPlayAudio = { viewModel.playUs(word.word) },
                    isKhmer = isKhmer
                )
            }
        }
    }
}

@Composable
private fun WeakWordsTabContent(
    state: AppUiState,
    viewModel: MasteryViewModel,
    isKhmer: Boolean
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(14.dp)
    ) {
        Text(
            text = if (isKhmer) "🔴 ពាក្យដែលត្រូវការហាត់បន្ថែម (Weak Words)" else "🔴 WEAK WORDS DRILL",
            color = CrimsonPink,
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = if (isKhmer) "ពាក្យដែលអ្នកបានឆ្លើយខុសកន្លងមក ត្រូវបានប្រមូលផ្តុំនៅទីនេះដើម្បីពង្រឹងឡើងវិញ" else "Words you missed are stored here for targeted reinforcement practice",
            color = TextSecondary,
            fontSize = 11.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        if (state.weakWordsList.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(NavySurfaceVariant)
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🌟", fontSize = 32.sp)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (isKhmer) "អស្ចារ្យណាស់! គ្មានពាក្យខ្សោយនៅឡើយទេ។" else "Great job! No weak words in your queue.",
                        color = TextPrimary,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(state.weakWordsList) { word ->
                    VocabRowCard(
                        word = word,
                        onClick = { viewModel.selectWord(word) },
                        onPlayAudio = { viewModel.playUs(word.word) },
                        isKhmer = isKhmer
                    )
                }
            }
        }
    }
}

@Composable
fun VocabRowCard(
    word: VocabularyEntity,
    onClick: () -> Unit,
    onPlayAudio: () -> Unit,
    isKhmer: Boolean
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = NavySurface),
        shape = RoundedCornerShape(12.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, NavyCardBorder),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = word.word,
                        color = TextPrimary,
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    CefrBadge(cefr = word.cefr)
                }
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = word.khmer,
                    color = KhmerTextGlow,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Medium
                )
                Text(
                    text = word.simpleMeaning,
                    color = TextSecondary,
                    fontSize = 11.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            IconButton(
                onClick = onPlayAudio,
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(ElectricBlue.copy(alpha = 0.15f))
            ) {
                Icon(
                    Icons.Default.VolumeUp,
                    contentDescription = "Play",
                    tint = ElectricBlue,
                    modifier = Modifier.size(17.dp)
                )
            }
        }
    }
}
