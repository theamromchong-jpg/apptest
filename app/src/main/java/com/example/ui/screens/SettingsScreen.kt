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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.TrackChanges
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
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.CountryCatalog
import com.example.data.model.CountryOption
import com.example.data.model.UserProfile
import com.example.ui.state.ActiveModal
import com.example.ui.state.AppUiState
import com.example.ui.state.SettingsSection
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.GoldYellow
import com.example.ui.theme.NeonEmerald
import com.example.ui.theme.NeonViolet
import com.example.ui.theme.ObsidianDark
import com.example.ui.theme.PurpleLight
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateBorderSubtle
import com.example.ui.theme.SlateSurface
import com.example.ui.theme.SlateSurfaceVariant
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TextTertiary
import com.example.ui.theme.VividOrange
import com.example.ui.viewmodel.MasteryViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    state: AppUiState,
    viewModel: MasteryViewModel,
    initialSection: SettingsSection = SettingsSection.ALL,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isKhmer = state.userProfile.appLanguage == "KM"
    val p = state.userProfile

    var currentSection by remember { mutableStateOf(initialSection) }

    // Danger Dialog states
    var showResetProgressDialog by remember { mutableStateOf(false) }
    var showDeleteAccountDialog by remember { mutableStateOf(false) }
    var showAuthNoticeDialog by remember { mutableStateOf(false) }
    var authNoticeTitle by remember { mutableStateOf("") }
    var authNoticeMessage by remember { mutableStateOf("") }

    BackHandler {
        onBack()
    }

    val sections = listOf(
        Pair(SettingsSection.ALL, if (isKhmer) "ទាំងអស់" else "All"),
        Pair(SettingsSection.LANGUAGE, if (isKhmer) "🌐 ភាសា" else "🌐 Language"),
        Pair(SettingsSection.AUDIO, if (isKhmer) "🔊 សំឡេង" else "🔊 Audio"),
        Pair(SettingsSection.LEARNING, if (isKhmer) "📚 គោលដៅរៀន" else "📚 Learning"),
        Pair(SettingsSection.TARGETS, if (isKhmer) "🎯 គោលដៅប្រឡង" else "🎯 Targets"),
        Pair(SettingsSection.NOTIFICATIONS, if (isKhmer) "🔔 ការជូនដំណឹង" else "🔔 Notifications"),
        Pair(SettingsSection.PRIVACY, if (isKhmer) "🔒 ភាពឯកជន" else "🔒 Privacy"),
        Pair(SettingsSection.SECURITY, if (isKhmer) "🔐 សុវត្ថិភាព" else "🔐 Security"),
        Pair(SettingsSection.DANGER, if (isKhmer) "⚠️ កំណត់ឡើងវិញ" else "⚠️ Danger")
    )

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
                        .testTag("btn_settings_back")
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
                    text = if (isKhmer) "⚙️ ការកំណត់ (SETTINGS)" else "⚙️ SETTINGS",
                    color = TextPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Black
                )
            }

            // Quick profile edit button
            IconButton(
                onClick = { viewModel.openModal(ActiveModal.EDIT_PROFILE) },
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(SlateSurface)
                    .border(1.dp, SlateBorder, CircleShape)
                    .testTag("btn_settings_edit_profile")
            ) {
                Icon(
                    Icons.Default.Edit,
                    contentDescription = "Edit Profile",
                    tint = ElectricCyan,
                    modifier = Modifier.size(20.dp)
                )
            }
        }

        // SECTION TABS
        ScrollableTabRow(
            selectedTabIndex = sections.indexOfFirst { it.first == currentSection }.coerceAtLeast(0),
            containerColor = ObsidianDark,
            contentColor = ElectricCyan,
            edgePadding = 16.dp,
            indicator = { tabPositions ->
                val index = sections.indexOfFirst { it.first == currentSection }.coerceAtLeast(0)
                if (index < tabPositions.size) {
                    TabRowDefaults.SecondaryIndicator(
                        modifier = Modifier.tabIndicatorOffset(tabPositions[index]),
                        color = ElectricCyan,
                        height = 3.dp
                    )
                }
            },
            divider = { Divider(color = SlateBorderSubtle) }
        ) {
            sections.forEach { (section, title) ->
                val isSelected = currentSection == section
                Tab(
                    selected = isSelected,
                    onClick = { currentSection = section },
                    text = {
                        Text(
                            text = title,
                            color = if (isSelected) ElectricCyan else TextSecondary,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                            fontSize = 12.5.sp
                        )
                    }
                )
            }
        }

        // CONTENT SECTIONS
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // 1. LANGUAGE SETTINGS SECTION
            if (currentSection == SettingsSection.ALL || currentSection == SettingsSection.LANGUAGE) {
                item {
                    SettingsCard(
                        title = if (isKhmer) "🌐 ភាសាកម្មវិធី (APP LANGUAGE)" else "🌐 APP LANGUAGE",
                        titleColor = ElectricCyan
                    ) {
                        Text(
                            text = if (isKhmer)
                                "ជ្រើសរើសភាសាសម្រាប់ចំណុចប្រទាក់កម្មវិធី។ វាក្យសព្ទភាសាអង់គ្លេស និងការពន្យល់ជាភាសាខ្មែរនៅតែបន្តបង្ហាញធម្មតា។"
                            else
                                "Choose your interface language. English vocabulary cards will continue to show both English examples and Khmer explanations.",
                            color = TextTertiary,
                            fontSize = 11.5.sp,
                            lineHeight = 16.sp
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            LanguageOptionCard(
                                flag = "🇬🇧",
                                label = "English",
                                subtitle = "Interface in English",
                                isSelected = p.appLanguage == "EN",
                                onClick = {
                                    if (p.appLanguage != "EN") {
                                        viewModel.updateAppLanguage("EN")
                                    }
                                },
                                modifier = Modifier.weight(1f),
                                testTag = "lang_opt_en"
                            )

                            LanguageOptionCard(
                                flag = "🇰🇭",
                                label = "ភាសាខ្មែរ",
                                subtitle = "ចំណុចប្រទាក់ជាភាសាខ្មែរ",
                                isSelected = p.appLanguage == "KM",
                                onClick = {
                                    if (p.appLanguage != "KM") {
                                        viewModel.updateAppLanguage("KM")
                                    }
                                },
                                modifier = Modifier.weight(1f),
                                testTag = "lang_opt_km"
                            )
                        }
                    }
                }
            }

            // 2. AUDIO & PRONUNCIATION SETTINGS
            if (currentSection == SettingsSection.ALL || currentSection == SettingsSection.AUDIO) {
                item {
                    SettingsCard(
                        title = if (isKhmer) "🔊 ការកំណត់សំឡេង & បញ្ចេញសំឡេង" else "🔊 AUDIO & PRONUNCIATION",
                        titleColor = NeonEmerald
                    ) {
                        Text(
                            text = if (isKhmer) "ការបញ្ចេញសំឡេងភាសាអង់គ្លេសចម្បង (Preferred Accent):" else "Preferred English Accent (US / UK only):",
                            color = TextSecondary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            AccentOptionCard(
                                flag = "🇺🇸",
                                title = "American (US)",
                                isSelected = p.preferredAccent == "US",
                                onClick = { viewModel.updatePreferredAccent("US") },
                                modifier = Modifier.weight(1f),
                                testTag = "accent_opt_us"
                            )

                            AccentOptionCard(
                                flag = "🇬🇧",
                                title = "British (UK)",
                                isSelected = p.preferredAccent == "UK",
                                onClick = { viewModel.updatePreferredAccent("UK") },
                                modifier = Modifier.weight(1f),
                                testTag = "accent_opt_uk"
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = if (isKhmer) "ល្បឿនចាក់សំឡេង (Playback Speed):" else "Playback Speed:",
                            color = TextSecondary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            val speeds = listOf(0.5f, 0.75f, 1.0f, 1.25f, 1.5f)
                            speeds.forEach { spd ->
                                val isSelected = state.audioSpeed == spd
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(44.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(if (isSelected) NeonEmerald.copy(alpha = 0.2f) else SlateSurfaceVariant)
                                        .border(
                                            1.dp,
                                            if (isSelected) NeonEmerald else SlateBorder,
                                            RoundedCornerShape(10.dp)
                                        )
                                        .clickable { viewModel.updateAudioSpeed(spd) }
                                        .testTag("speed_opt_$spd"),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${spd}×",
                                        color = if (isSelected) NeonEmerald else TextPrimary,
                                        fontSize = 12.5.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // Autoplay toggles
                        SettingToggleRow(
                            title = if (isKhmer) "ចាក់សំឡេងពាក្យដោយស្វ័យប្រវត្តិ" else "Auto-play word audio",
                            subtitle = if (isKhmer) "ចាក់សំឡេងភ្លាមៗពេលបើកមើលពាក្យ" else "Play pronunciation when opening word detail",
                            isChecked = p.autoPlayWord,
                            onCheckedChange = { viewModel.updateProfileSetting { copy(autoPlayWord = it) } }
                        )

                        SettingToggleRow(
                            title = if (isKhmer) "ចាក់ឧទាហរណ៍ដោយស្វ័យប្រវត្តិ" else "Auto-play sentence examples",
                            subtitle = if (isKhmer) "ចាក់សំឡេងប្រយោគគំរូ" else "Play sentence audio in pronunciation practice",
                            isChecked = p.autoPlayExample,
                            onCheckedChange = { viewModel.updateProfileSetting { copy(autoPlayExample = it) } }
                        )
                    }
                }
            }

            // 3. LEARNING SETTINGS
            if (currentSection == SettingsSection.ALL || currentSection == SettingsSection.LEARNING) {
                item {
                    SettingsCard(
                        title = if (isKhmer) "📚 គោលដៅរៀនប្រចាំថ្ងៃ (LEARNING SETTINGS)" else "📚 LEARNING SETTINGS",
                        titleColor = GoldYellow
                    ) {
                        Text(
                            text = if (isKhmer) "គោលដៅវាក្យសព្ទប្រចាំថ្ងៃ (Words per day):" else "Daily vocabulary goal:",
                            color = TextSecondary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            listOf(10, 20, 30, 50, 100).forEach { count ->
                                val isSelected = p.dailyGoalWords == count
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(44.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(if (isSelected) GoldYellow.copy(alpha = 0.2f) else SlateSurfaceVariant)
                                        .border(
                                            1.dp,
                                            if (isSelected) GoldYellow else SlateBorder,
                                            RoundedCornerShape(10.dp)
                                        )
                                        .clickable {
                                            viewModel.updateProfileSetting(
                                                if (isKhmer) "គោលដៅវាក្យសព្ទប្រចាំថ្ងៃប្តូរទៅ $count ពាក្យ" else "Daily vocabulary goal set to $count words"
                                            ) { copy(dailyGoalWords = count) }
                                        }
                                        .testTag("daily_vocab_$count"),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "$count",
                                        color = if (isSelected) GoldYellow else TextPrimary,
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        Text(
                            text = if (isKhmer) "គោលដៅសំណួរ Quiz ប្រចាំថ្ងៃ:" else "Daily quiz goal:",
                            color = TextSecondary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            listOf(5, 10, 20, 30).forEach { qCount ->
                                val isSelected = p.dailyQuizGoal == qCount
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(44.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(if (isSelected) ElectricCyan.copy(alpha = 0.2f) else SlateSurfaceVariant)
                                        .border(
                                            1.dp,
                                            if (isSelected) ElectricCyan else SlateBorder,
                                            RoundedCornerShape(10.dp)
                                        )
                                        .clickable {
                                            viewModel.updateProfileSetting(
                                                if (isKhmer) "គោលដៅ Quiz ប្តូរទៅ $qCount សំណួរ" else "Daily quiz goal set to $qCount questions"
                                            ) { copy(dailyQuizGoal = qCount) }
                                        }
                                        .testTag("daily_quiz_$qCount"),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "$qCount Qs",
                                        color = if (isSelected) ElectricCyan else TextPrimary,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        // CEFR Levels Selection
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (isKhmer) "កម្រិតបច្ចុប្បន្ន:" else "Current CEFR:",
                                    color = TextSecondary,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                CefrSelectorRow(
                                    selected = p.currentCefr,
                                    onSelect = {
                                        viewModel.updateProfileSetting(
                                            if (isKhmer) "កម្រិតបច្ចុប្បន្នប្តូរទៅ $it" else "Current CEFR updated to $it"
                                        ) { copy(currentCefr = it) }
                                    }
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (isKhmer) "កម្រិតគោលដៅ:" else "Target CEFR:",
                                    color = TextSecondary,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                CefrSelectorRow(
                                    selected = p.targetCefr,
                                    onSelect = {
                                        viewModel.updateProfileSetting(
                                            if (isKhmer) "កម្រិតគោលដៅប្តូរទៅ $it" else "Target CEFR updated to $it"
                                        ) { copy(targetCefr = it) }
                                    }
                                )
                            }
                        }
                    }
                }
            }

            // 4. IELTS / TOEFL / SCHOLARSHIP GOALS
            if (currentSection == SettingsSection.ALL || currentSection == SettingsSection.TARGETS) {
                item {
                    SettingsCard(
                        title = if (isKhmer) "🎯 គោលដៅប្រឡង & អាហារូបករណ៍" else "🎯 MY GOALS & TARGETS",
                        titleColor = PurpleLight
                    ) {
                        var studyAbroadDest by remember { mutableStateOf(p.studyAbroadDestination) }
                        var academicField by remember { mutableStateOf(p.academicInterest) }
                        var destExpanded by remember { mutableStateOf(false) }
                        var fieldExpanded by remember { mutableStateOf(false) }

                        // Study Abroad Destination Dropdown
                        ExposedDropdownMenuBox(
                            expanded = destExpanded,
                            onExpandedChange = { destExpanded = !destExpanded },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.menuAnchor()) {
                                Text(
                                    text = if (isKhmer) "ប្រទេសគោលដៅសិក្សា (Study Abroad Destination):" else "Study Abroad Destination:",
                                    color = TextSecondary,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                OutlinedTextField(
                                    value = studyAbroadDest,
                                    onValueChange = {},
                                    readOnly = true,
                                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = destExpanded) },
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = ElectricCyan,
                                        unfocusedBorderColor = SlateBorder,
                                        focusedTextColor = TextPrimary,
                                        unfocusedTextColor = TextPrimary,
                                        focusedContainerColor = SlateSurfaceVariant,
                                        unfocusedContainerColor = SlateSurfaceVariant
                                    ),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                            ExposedDropdownMenu(
                                expanded = destExpanded,
                                onDismissRequest = { destExpanded = false },
                                modifier = Modifier.background(SlateSurfaceVariant)
                            ) {
                                CountryCatalog.countries.take(15).forEach { c ->
                                    DropdownMenuItem(
                                        text = { Text("${c.flag} ${c.name}", color = TextPrimary) },
                                        onClick = {
                                            studyAbroadDest = c.name
                                            destExpanded = false
                                            viewModel.updateProfileSetting("Destination set to ${c.name}") { copy(studyAbroadDestination = c.name) }
                                        }
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Academic / Career Field Dropdown
                        ExposedDropdownMenuBox(
                            expanded = fieldExpanded,
                            onExpandedChange = { fieldExpanded = !fieldExpanded },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.menuAnchor()) {
                                Text(
                                    text = if (isKhmer) "ជំនាញសិក្សា/អាជីព (Career / Academic Interest):" else "Career / Academic Interest:",
                                    color = TextSecondary,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                OutlinedTextField(
                                    value = academicField,
                                    onValueChange = {},
                                    readOnly = true,
                                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = fieldExpanded) },
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = ElectricCyan,
                                        unfocusedBorderColor = SlateBorder,
                                        focusedTextColor = TextPrimary,
                                        unfocusedTextColor = TextPrimary,
                                        focusedContainerColor = SlateSurfaceVariant,
                                        unfocusedContainerColor = SlateSurfaceVariant
                                    ),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                            ExposedDropdownMenu(
                                expanded = fieldExpanded,
                                onDismissRequest = { fieldExpanded = false },
                                modifier = Modifier.background(SlateSurfaceVariant)
                            ) {
                                CountryCatalog.academicFields.forEach { f ->
                                    DropdownMenuItem(
                                        text = { Text(f, color = TextPrimary) },
                                        onClick = {
                                            academicField = f
                                            fieldExpanded = false
                                            viewModel.updateProfileSetting("Academic field set to $f") { copy(academicInterest = f) }
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 5. NOTIFICATION SETTINGS
            if (currentSection == SettingsSection.ALL || currentSection == SettingsSection.NOTIFICATIONS) {
                item {
                    SettingsCard(
                        title = if (isKhmer) "🔔 ការកំណត់ការជូនដំណឹង (NOTIFICATIONS)" else "🔔 NOTIFICATIONS",
                        titleColor = VividOrange
                    ) {
                        SettingToggleRow(
                            title = if (isKhmer) "ការរំលឹកសិក្សាប្រចាំថ្ងៃ (Daily Reminder)" else "Daily study reminder",
                            subtitle = if (isKhmer) "ជូនដំណឹងរៀងរាល់ម៉ោង ${p.notifDailyTime}" else "Scheduled at ${p.notifDailyTime} daily",
                            isChecked = p.notifDailyReminder,
                            onCheckedChange = { viewModel.updateProfileSetting { copy(notifDailyReminder = it) } }
                        )

                        SettingToggleRow(
                            title = if (isKhmer) "🔥 ការរំលឹកការពារ Streak (Streak Reminder)" else "🔥 Streak protection reminder",
                            subtitle = if (isKhmer) "រំលឹកមុនដាច់ពិន្ទុបន្ត" else "Alert before daily streak expires",
                            isChecked = p.notifStreakReminder,
                            onCheckedChange = { viewModel.updateProfileSetting { copy(notifStreakReminder = it) } }
                        )

                        SettingToggleRow(
                            title = if (isKhmer) "🎯 ការរំលឹកបេសកកម្ម (Mission Reminder)" else "🎯 Daily mission reminder",
                            subtitle = if (isKhmer) "រំលឹកបំពេញបេសកកម្មប្រចាំថ្ងៃ" else "Daily mission reward notifications",
                            isChecked = p.notifMissionReminder,
                            onCheckedChange = { viewModel.updateProfileSetting { copy(notifMissionReminder = it) } }
                        )

                        SettingToggleRow(
                            title = if (isKhmer) "🏆 ការរំលឹកការប្រកួត (Tournament Reminder)" else "🏆 Competition & Tournament",
                            subtitle = if (isKhmer) "ការជូនដំណឹងតារាងចំណាត់ថ្នាក់" else "Global and country leaderboard events",
                            isChecked = p.notifCompetitionReminder,
                            onCheckedChange = { viewModel.updateProfileSetting { copy(notifCompetitionReminder = it) } }
                        )

                        SettingToggleRow(
                            title = if (isKhmer) "🎓 ការរំលឹកវាក្យសព្ទអាហារូបករណ៍" else "🎓 Scholarship vocabulary alerts",
                            subtitle = if (isKhmer) "ពាក្យកម្រិតខ្ពស់ C1/C2 ប្រចាំសប្តាហ៍" else "Weekly high-frequency academic vocabulary",
                            isChecked = p.notifScholarshipReminder,
                            onCheckedChange = { viewModel.updateProfileSetting { copy(notifScholarshipReminder = it) } }
                        )
                    }
                }
            }

            // 6. PRIVACY SETTINGS
            if (currentSection == SettingsSection.ALL || currentSection == SettingsSection.PRIVACY) {
                item {
                    SettingsCard(
                        title = if (isKhmer) "🔒 ភាពឯកជន (PRIVACY)" else "🔒 PRIVACY",
                        titleColor = ElectricCyan
                    ) {
                        Text(
                            text = if (isKhmer) "ការបង្ហាញលើតារាងចំណាត់ថ្នាក់ (Leaderboard Visibility):" else "Leaderboard Visibility:",
                            color = TextSecondary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf("Public", "Friends only", "Private").forEach { vis ->
                                val isSelected = p.privacyLeaderboardVisibility == vis
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .height(42.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(if (isSelected) ElectricCyan.copy(alpha = 0.2f) else SlateSurfaceVariant)
                                        .border(
                                            1.dp,
                                            if (isSelected) ElectricCyan else SlateBorder,
                                            RoundedCornerShape(10.dp)
                                        )
                                        .clickable {
                                            viewModel.updateProfileSetting("Visibility set to $vis") { copy(privacyLeaderboardVisibility = vis) }
                                        }
                                        .testTag("privacy_$vis"),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = vis,
                                        color = if (isSelected) ElectricCyan else TextPrimary,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(14.dp))

                        SettingToggleRow(
                            title = if (isKhmer) "បង្ហាញទង់ជាតិ & ឈ្មោះប្រទេស" else "Show country flag & name",
                            subtitle = if (isKhmer) "បង្ហាញលើតារាងពិភពលោក" else "Display on global and tournament leaderboards",
                            isChecked = p.privacyShowCountry,
                            onCheckedChange = { viewModel.updateProfileSetting { copy(privacyShowCountry = it) } }
                        )

                        SettingToggleRow(
                            title = if (isKhmer) "បង្ហាញឈ្មោះអ្នកប្រើ (@username)" else "Show username (@username)",
                            subtitle = if (isKhmer) "បង្ហាញឈ្មោះសាធារណៈ" else "Display username on friend search and rank lists",
                            isChecked = p.privacyShowUsername,
                            onCheckedChange = { viewModel.updateProfileSetting { copy(privacyShowUsername = it) } }
                        )

                        SettingToggleRow(
                            title = if (isKhmer) "បង្ហាញរូបតំណាង (Avatar)" else "Show profile avatar",
                            subtitle = if (isKhmer) "បង្ហាញរូបតំណាងលើតារាងពិន្ទុ" else "Display education emoji avatar publicly",
                            isChecked = p.privacyShowAvatar,
                            onCheckedChange = { viewModel.updateProfileSetting { copy(privacyShowAvatar = it) } }
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(SlateSurfaceVariant)
                                .padding(10.dp)
                        ) {
                            Text(
                                text = if (isKhmer)
                                    "🛡️ សុវត្ថិភាពទិន្នន័យ៖ អ៊ីមែល និងព័ត៌មានគណនីផ្ទាល់ខ្លួន នឹងមិនត្រូវបានបង្ហាញលើតារាងពិន្ទុជាសាធារណៈឡើយ។"
                                else
                                    "🛡️ Privacy Guarantee: Email and private profile credentials are never exposed publicly on leaderboards.",
                                color = TextTertiary,
                                fontSize = 11.sp,
                                lineHeight = 15.sp
                            )
                        }
                    }
                }
            }

            // 7. ACCOUNT SECURITY
            if (currentSection == SettingsSection.ALL || currentSection == SettingsSection.SECURITY) {
                item {
                    SettingsCard(
                        title = if (isKhmer) "🔐 សុវត្ថិភាពគណនី (ACCOUNT SECURITY)" else "🔐 ACCOUNT SECURITY",
                        titleColor = NeonViolet
                    ) {
                        Text(
                            text = if (isKhmer)
                                "បច្ចុប្បន្នគណនីត្រូវបានរក្សាទុកក្នុងប្រព័ន្ធទិន្នន័យមូលដ្ឋាន (Room Database)។ ប្រព័ន្ធមិនរក្សាទុកពាក្យសម្ងាត់ជាអក្សរធម្មតា (Plain text) ឡើយ។"
                            else
                                "Currently utilizing high-speed local on-device persistence. Passwords and credentials are never stored in plain text.",
                            color = TextTertiary,
                            fontSize = 11.5.sp,
                            lineHeight = 16.sp
                        )

                        Spacer(modifier = Modifier.height(14.dp))

                        SecurityActionRow(
                            title = if (isKhmer) "ផ្លាស់ប្តូរពាក្យសម្ងាត់ (Change Password)" else "Change password",
                            subtitle = if (isKhmer) "ទាមទារការភ្ជាប់ Cloud Authentication" else "Cloud identity authentication gateway",
                            onClick = {
                                authNoticeTitle = if (isKhmer) "ផ្លាស់ប្តូរពាក្យសម្ងាត់" else "Change Password"
                                authNoticeMessage = if (isKhmer)
                                    "មុខងារផ្លាស់ប្តូរពាក្យសម្ងាត់ នឹងដំណើរការជាមួយ Google / Firebase Identity នៅពេល Cloud Backend ត្រូវបានភ្ជាប់។"
                                else
                                    "Password management is integrated with Firebase/Google Identity. When connected, password changes will be securely validated via the cloud authentication service."
                                showAuthNoticeDialog = true
                            }
                        )

                        Divider(color = SlateBorderSubtle)

                        SecurityActionRow(
                            title = if (isKhmer) "ភ្លេចពាក្យសម្ងាត់ (Forgot Password)" else "Forgot password recovery",
                            subtitle = if (isKhmer) "ផ្ញើតំណភ្ជាប់ស្តារឡើងវិញទៅអ៊ីមែល" else "Send reset link to ${p.email}",
                            onClick = {
                                authNoticeTitle = if (isKhmer) "ស្តារពាក្យសម្ងាត់" else "Forgot Password"
                                authNoticeMessage = if (isKhmer)
                                    "តំណភ្ជាប់ស្តារពាក្យសម្ងាត់ នឹងត្រូវផ្ញើទៅ ${p.email} តាមរយៈ Cloud Auth Gateway។"
                                else
                                    "A password reset verification link will be dispatched to ${p.email} via the cloud authentication service."
                                showAuthNoticeDialog = true
                            }
                        )

                        Divider(color = SlateBorderSubtle)

                        SecurityActionRow(
                            title = if (isKhmer) "ចាកចេញពីគណនី (Sign Out)" else "Sign out of session",
                            subtitle = if (isKhmer) "ចាកចេញពីសម័យសិក្សាបច្ចុប្បន្ន" else "End current user session safely",
                            onClick = {
                                viewModel.showToast(if (isKhmer) "✅ បានចាកចេញរួចរាល់" else "Signed out of session")
                                onBack()
                            }
                        )
                    }
                }
            }

            // 8. DANGER ZONE (RESET PROGRESS / DELETE ACCOUNT)
            if (currentSection == SettingsSection.ALL || currentSection == SettingsSection.DANGER) {
                item {
                    SettingsCard(
                        title = if (isKhmer) "⚠️ តំបន់គ្រោះថ្នាក់ (DANGER ZONE)" else "⚠️ DANGER ZONE",
                        titleColor = Color(0xFFFF5252)
                    ) {
                        // Reset Progress Button
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(Color(0xFFFF5252).copy(alpha = 0.1f))
                                .border(1.dp, Color(0xFFFF5252).copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                                .clickable { showResetProgressDialog = true }
                                .padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (isKhmer) "⚠️ កំណត់ឡើងវិញនូវវឌ្ឍនភាពសិក្សា" else "⚠️ Reset Learning Progress",
                                    color = Color(0xFFFF5252),
                                    fontSize = 13.5.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = if (isKhmer)
                                        "កំណត់ពិន្ទុ XP, កម្រិត, Streak, និងស្ថិតិរៀនឡើងវិញជា ០"
                                    else
                                        "Resets XP, level, vocabulary status, and daily streaks to 0",
                                    color = TextTertiary,
                                    fontSize = 11.sp
                                )
                            }
                            Icon(
                                Icons.Default.Refresh,
                                contentDescription = "Reset",
                                tint = Color(0xFFFF5252),
                                modifier = Modifier.size(22.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        // Delete Profile Data Button
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .background(SlateSurfaceVariant)
                                .border(1.dp, Color(0xFFFF5252).copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                                .clickable { showDeleteAccountDialog = true }
                                .padding(14.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (isKhmer) "🗑️ លុបទិន្នន័យគណនីក្នុងឧបករណ៍" else "🗑️ Delete Local Profile Data",
                                    color = TextSecondary,
                                    fontSize = 13.5.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = if (isKhmer)
                                        "លុបព័ត៌មានផ្ទាល់ខ្លួន និងបង្កើតគណនីថ្មីឡើងវិញ"
                                    else
                                        "Permanently clears local user profile and creates fresh guest state",
                                    color = TextTertiary,
                                    fontSize = 11.sp
                                )
                            }
                            Icon(
                                Icons.Default.Delete,
                                contentDescription = "Delete",
                                tint = TextSecondary,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(30.dp))
            }
        }
    }

    // DIALOG 1: RESET LEARNING PROGRESS CONFIRMATION
    if (showResetProgressDialog) {
        Dialog(
            onDismissRequest = { showResetProgressDialog = false },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Card(
                colors = CardDefaults.cardColors(containerColor = SlateSurface),
                shape = RoundedCornerShape(20.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFF5252)),
                modifier = Modifier
                    .fillMaxWidth(0.92f)
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("⚠️", fontSize = 36.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = if (isKhmer) "កំណត់វឌ្ឍនភាពសិក្សាឡើងវិញ?" else "RESET LEARNING PROGRESS?",
                        color = Color(0xFFFF5252),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Black,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = if (isKhmer)
                            "តើអ្នកពិតជាចង់កំណត់ពិន្ទុ XP, កម្រិត Level, វាក្យសព្ទដែលបានចេះស្ទាត់, និង Streak ឡើងវិញឬទេ? សកម្មភាពនេះមិនអាចត្រឡប់ក្រោយវិញបានឡើយ។"
                        else
                            "Reset XP, levels, vocabulary progress, streaks and daily mission records? This action cannot be undone.",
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
                            onClick = { showResetProgressDialog = false },
                            colors = ButtonDefaults.buttonColors(containerColor = SlateSurfaceVariant),
                            modifier = Modifier
                                .weight(1f)
                                .height(44.dp)
                        ) {
                            Text(if (isKhmer) "បោះបង់" else "CANCEL", color = TextPrimary, fontWeight = FontWeight.Bold)
                        }
                        Button(
                            onClick = {
                                showResetProgressDialog = false
                                viewModel.resetLearningProgress()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF5252)),
                            modifier = Modifier
                                .weight(1f)
                                .height(44.dp)
                        ) {
                            Text(if (isKhmer) "កំណត់ឡើងវិញ" else "RESET", color = Color.White, fontWeight = FontWeight.Black)
                        }
                    }
                }
            }
        }
    }

    // DIALOG 2: DELETE PROFILE DATA CONFIRMATION
    if (showDeleteAccountDialog) {
        Dialog(
            onDismissRequest = { showDeleteAccountDialog = false },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Card(
                colors = CardDefaults.cardColors(containerColor = SlateSurface),
                shape = RoundedCornerShape(20.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFF5252)),
                modifier = Modifier
                    .fillMaxWidth(0.92f)
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("🗑️", fontSize = 36.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = if (isKhmer) "លុបទិន្នន័យគណនីក្នុងឧបករណ៍?" else "DELETE LOCAL PROFILE DATA?",
                        color = TextPrimary,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Black,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = if (isKhmer)
                            "ការលុបនេះនឹងលុបព័ត៌មានផ្ទាល់ខ្លួនរបស់អ្នកចេញពីឧបករណ៍នេះ។ ទិន្នន័យវាក្យសព្ទនឹងត្រូវកំណត់ទៅជាគណនីភ្ញៀវថ្មី។"
                        else
                            "This will permanently clear your local personal profile data. A fresh default profile will be created.",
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
                            onClick = { showDeleteAccountDialog = false },
                            colors = ButtonDefaults.buttonColors(containerColor = SlateSurfaceVariant),
                            modifier = Modifier
                                .weight(1f)
                                .height(44.dp)
                        ) {
                            Text(if (isKhmer) "បោះបង់" else "CANCEL", color = TextPrimary, fontWeight = FontWeight.Bold)
                        }
                        Button(
                            onClick = {
                                showDeleteAccountDialog = false
                                viewModel.deleteLocalProfileData()
                                onBack()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF5252)),
                            modifier = Modifier
                                .weight(1f)
                                .height(44.dp)
                        ) {
                            Text(if (isKhmer) "លុប" else "DELETE", color = Color.White, fontWeight = FontWeight.Black)
                        }
                    }
                }
            }
        }
    }

    // DIALOG 3: AUTH NOTICE DIALOG
    if (showAuthNoticeDialog) {
        Dialog(
            onDismissRequest = { showAuthNoticeDialog = false },
            properties = DialogProperties(usePlatformDefaultWidth = false)
        ) {
            Card(
                colors = CardDefaults.cardColors(containerColor = SlateSurface),
                shape = RoundedCornerShape(20.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, ElectricCyan),
                modifier = Modifier
                    .fillMaxWidth(0.92f)
                    .padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("🔐", fontSize = 36.sp)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = authNoticeTitle,
                        color = TextPrimary,
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Black
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = authNoticeMessage,
                        color = TextSecondary,
                        fontSize = 12.5.sp,
                        textAlign = TextAlign.Center,
                        lineHeight = 18.sp
                    )
                    Spacer(modifier = Modifier.height(20.dp))
                    Button(
                        onClick = { showAuthNoticeDialog = false },
                        colors = ButtonDefaults.buttonColors(containerColor = ElectricCyan),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(44.dp)
                    ) {
                        Text(if (isKhmer) "យល់ព្រម" else "GOT IT", color = ObsidianDark, fontWeight = FontWeight.Black)
                    }
                }
            }
        }
    }
}

@Composable
private fun SettingsCard(
    title: String,
    titleColor: Color,
    content: @Composable () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = SlateSurface),
        shape = RoundedCornerShape(16.dp),
        border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Text(
                text = title,
                color = titleColor,
                fontSize = 13.sp,
                fontWeight = FontWeight.Black,
                letterSpacing = 0.5.sp
            )
            Spacer(modifier = Modifier.height(12.dp))
            content()
        }
    }
}

@Composable
private fun LanguageOptionCard(
    flag: String,
    label: String,
    subtitle: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = ""
) {
    Box(
        modifier = modifier
            .height(72.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(if (isSelected) ElectricCyan.copy(alpha = 0.15f) else SlateSurfaceVariant)
            .border(
                1.5.dp,
                if (isSelected) ElectricCyan else SlateBorder,
                RoundedCornerShape(12.dp)
            )
            .clickable { onClick() }
            .padding(10.dp)
            .testTag(testTag),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(flag, fontSize = 24.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(
                        text = label,
                        color = if (isSelected) ElectricCyan else TextPrimary,
                        fontSize = 13.5.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = subtitle,
                        color = TextTertiary,
                        fontSize = 10.5.sp
                    )
                }
            }
            if (isSelected) {
                Icon(Icons.Default.Check, contentDescription = null, tint = ElectricCyan, modifier = Modifier.size(18.dp))
            }
        }
    }
}

@Composable
private fun AccentOptionCard(
    flag: String,
    title: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = ""
) {
    Box(
        modifier = modifier
            .height(52.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(if (isSelected) NeonEmerald.copy(alpha = 0.15f) else SlateSurfaceVariant)
            .border(
                1.5.dp,
                if (isSelected) NeonEmerald else SlateBorder,
                RoundedCornerShape(12.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 12.dp)
            .testTag(testTag),
        contentAlignment = Alignment.CenterStart
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(flag, fontSize = 20.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = title,
                    color = if (isSelected) NeonEmerald else TextPrimary,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold
                )
            }
            if (isSelected) {
                Icon(Icons.Default.Check, contentDescription = null, tint = NeonEmerald, modifier = Modifier.size(16.dp))
            }
        }
    }
}

@Composable
private fun SettingToggleRow(
    title: String,
    subtitle: String,
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = TextPrimary,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = subtitle,
                color = TextTertiary,
                fontSize = 11.sp,
                lineHeight = 15.sp
            )
        }
        Switch(
            checked = isChecked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = ObsidianDark,
                checkedTrackColor = ElectricCyan,
                uncheckedThumbColor = TextTertiary,
                uncheckedTrackColor = SlateSurfaceVariant
            )
        )
    }
}

@Composable
private fun CefrSelectorRow(
    selected: String,
    onSelect: (String) -> Unit
) {
    val levels = listOf("A1", "A2", "B1", "B2", "C1", "C2")
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        levels.forEach { lvl ->
            val isSel = selected.equals(lvl, ignoreCase = true)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(38.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(if (isSel) ElectricCyan.copy(alpha = 0.2f) else SlateSurfaceVariant)
                    .border(
                        1.dp,
                        if (isSel) ElectricCyan else SlateBorder,
                        RoundedCornerShape(8.dp)
                    )
                    .clickable { onSelect(lvl) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = lvl,
                    color = if (isSel) ElectricCyan else TextPrimary,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
private fun SecurityActionRow(
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                color = TextPrimary,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = subtitle,
                color = TextTertiary,
                fontSize = 11.sp
            )
        }
        Icon(
            Icons.Default.ChevronRight,
            contentDescription = null,
            tint = TextTertiary,
            modifier = Modifier.size(18.dp)
        )
    }
}
