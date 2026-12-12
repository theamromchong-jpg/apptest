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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowForward
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.VocabularyEntity
import com.example.ui.theme.ColorA1
import com.example.ui.theme.ColorB1
import com.example.ui.theme.ColorB2
import com.example.ui.theme.ColorC1
import com.example.ui.theme.ColorC2
import com.example.ui.theme.ElectricBlue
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
fun WordProgressionDialog(
    progressionList: List<VocabularyEntity>,
    onDismiss: () -> Unit,
    onPlayAudio: (String) -> Unit,
    onSelectWord: (VocabularyEntity) -> Unit,
    isKhmer: Boolean
) {
    if (progressionList.isEmpty()) return

    var selectedIndex by remember { mutableIntStateOf(0) }
    val activeWord = progressionList.getOrNull(selectedIndex) ?: progressionList.first()

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            modifier = Modifier
                .fillMaxWidth(0.95f)
                .clip(RoundedCornerShape(20.dp))
                .border(1.dp, RoyalPurple, RoundedCornerShape(20.dp)),
            color = NavySurface
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                // Header
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("🔄", fontSize = 18.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                        Column {
                            Text(
                                text = if (isKhmer) "ការវិវត្តពាក្យ (Simple → Advanced)" else "WORD PROGRESSION",
                                color = PurpleLight,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (isKhmer) "រៀនពីរបៀបប្តូរពាក្យសាមញ្ញទៅជាពាក្យកម្រិតខ្ពស់" else "Upgrade vocabulary from A1 to C2",
                                color = TextSecondary,
                                fontSize = 10.sp
                            )
                        }
                    }
                    IconButton(onClick = onDismiss, modifier = Modifier.size(28.dp).testTag("btn_close_progression")) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = TextSecondary)
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Progression Stepper Bar (A1 -> B1 -> B2 -> C1 -> C2)
                LazyRow(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    itemsIndexed(progressionList) { index, item ->
                        val isSelected = index == selectedIndex
                        val stepColor = when (item.cefr) {
                            "A1" -> ColorA1
                            "B1" -> ColorB1
                            "B2" -> ColorB2
                            "C1" -> ColorC1
                            "C2" -> ColorC2
                            else -> ElectricBlue
                        }

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(if (isSelected) stepColor.copy(alpha = 0.25f) else NavySurfaceVariant)
                                .border(1.dp, if (isSelected) stepColor else NavyCardBorder, RoundedCornerShape(10.dp))
                                .clickable { selectedIndex = index }
                                .padding(horizontal = 10.dp, vertical = 6.dp)
                        ) {
                            Text(
                                text = item.cefr,
                                color = stepColor,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = item.word,
                                color = if (isSelected) TextPrimary else TextSecondary,
                                fontSize = 12.sp,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                            )
                        }

                        if (index < progressionList.size - 1) {
                            Icon(
                                Icons.Default.ArrowForward,
                                contentDescription = "Next Level",
                                tint = TextTertiary,
                                modifier = Modifier
                                    .padding(horizontal = 4.dp)
                                    .size(14.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Active Word Showcase Card
                Card(
                    colors = CardDefaults.cardColors(containerColor = NavySurfaceVariant),
                    shape = RoundedCornerShape(14.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, NavyCardBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .padding(14.dp)
                            .verticalScroll(rememberScrollState()),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Title & Khmer
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = activeWord.word,
                                        color = TextPrimary,
                                        fontSize = 22.sp,
                                        fontWeight = FontWeight.Black
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    CefrBadge(cefr = activeWord.cefr)
                                }
                                Text(
                                    text = "IPA: ${activeWord.ipaUs}",
                                    color = TextSecondary,
                                    fontSize = 11.sp
                                )
                            }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = activeWord.khmer,
                                    color = KhmerTextGlow,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                IconButton(
                                    onClick = { onPlayAudio(activeWord.word) },
                                    modifier = Modifier
                                        .size(32.dp)
                                        .clip(CircleShape)
                                        .background(ElectricBlue.copy(alpha = 0.2f))
                                ) {
                                    Icon(
                                        Icons.Default.VolumeUp,
                                        contentDescription = "Play Audio",
                                        tint = ElectricBlue,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }

                        // Meaning comparison
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(NavyBackground)
                                .padding(8.dp)
                        ) {
                            Column {
                                Text(
                                    text = "💡 Definition:",
                                    color = NeonCyan,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = activeWord.advancedMeaning.ifBlank { activeWord.simpleMeaning },
                                    color = TextPrimary,
                                    fontSize = 12.sp
                                )
                            }
                        }

                        // Example Sentence
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(NavyBackground)
                                .padding(8.dp)
                        ) {
                            Column {
                                Text(
                                    text = "📝 Real-World / Academic Example:",
                                    color = GoldYellow,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "\"${activeWord.scholarshipExample.ifBlank { activeWord.academicExample.ifBlank { activeWord.simpleExample } }}\"",
                                    color = TextPrimary,
                                    fontSize = 12.sp
                                )
                                if (activeWord.khmerExample.isNotBlank()) {
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = activeWord.khmerExample,
                                        color = KhmerTextGlow,
                                        fontSize = 11.sp
                                    )
                                }
                            }
                        }

                        // Upgrade Tip
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(RoyalPurple.copy(alpha = 0.15f))
                                .border(1.dp, RoyalPurple.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
                                .padding(8.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text("🎓", fontSize = 14.sp)
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (isKhmer)
                                        "ប្រើពាក្យ ${activeWord.word} ក្នុងកម្រិត ${activeWord.cefr} ដើម្បីទទួលបានពិន្ទុខ្ពស់ក្នុង IELTS & Scholarship!"
                                    else
                                        "Use ${activeWord.word} (${activeWord.cefr}) in essays & interviews for high-impact scores!",
                                    color = PurpleLight,
                                    fontSize = 11.sp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
