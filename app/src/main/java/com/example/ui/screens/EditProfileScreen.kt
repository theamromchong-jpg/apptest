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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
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
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.model.CountryCatalog
import com.example.data.model.CountryOption
import com.example.data.model.UserProfile
import com.example.ui.theme.ElectricCyan
import com.example.ui.theme.GoldYellow
import com.example.ui.theme.NeonEmerald
import com.example.ui.theme.NeonViolet
import com.example.ui.theme.ObsidianDark
import com.example.ui.theme.SlateBorder
import com.example.ui.theme.SlateBorderSubtle
import com.example.ui.theme.SlateSurface
import com.example.ui.theme.SlateSurfaceVariant
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TextTertiary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileScreen(
    currentProfile: UserProfile,
    onSave: (UserProfile) -> Unit,
    onCancel: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isKhmer = currentProfile.appLanguage == "KM"

    var name by remember { mutableStateOf(currentProfile.name) }
    var username by remember { mutableStateOf(currentProfile.username) }
    var email by remember { mutableStateOf(currentProfile.email) }
    var selectedAvatar by remember { mutableStateOf(currentProfile.avatarId) }
    var selectedCountry by remember {
        mutableStateOf(
            CountryCatalog.countries.firstOrNull { it.name.equals(currentProfile.country, ignoreCase = true) }
                ?: CountryCatalog.countries.first()
        )
    }
    var currentCefr by remember { mutableStateOf(currentProfile.currentCefr) }
    var targetCefr by remember { mutableStateOf(currentProfile.targetCefr) }
    var ieltsTarget by remember { mutableStateOf(currentProfile.ieltsTarget) }
    var toeflTarget by remember { mutableStateOf(currentProfile.toeflTarget) }
    var scholarshipGoal by remember { mutableStateOf(currentProfile.scholarshipGoal) }
    var dailyGoalWords by remember { mutableIntStateOf(currentProfile.dailyGoalWords) }

    var showCountryDialog by remember { mutableStateOf(false) }
    var showAvatarDialog by remember { mutableStateOf(false) }

    // Dropdown expanded states
    var currentCefrExpanded by remember { mutableStateOf(false) }
    var targetCefrExpanded by remember { mutableStateOf(false) }
    var scholarshipExpanded by remember { mutableStateOf(false) }
    var dailyGoalExpanded by remember { mutableStateOf(false) }

    val cefrOptions = listOf("A1", "A2", "B1", "B2", "C1", "C2")
    val dailyGoalOptions = listOf(10, 20, 30, 50, 100)

    BackHandler {
        onCancel()
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(ObsidianDark)
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // TOP BAR
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onCancel,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(CircleShape)
                        .background(SlateSurface)
                        .border(1.dp, SlateBorder, CircleShape)
                        .testTag("btn_edit_profile_back")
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
                    text = if (isKhmer) "✏️ កែប្រែព័ត៌មានផ្ទាល់ខ្លួន" else "✏️ EDIT PROFILE",
                    color = TextPrimary,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Black
                )
            }

            // Save button top right
            Button(
                onClick = {
                    val validatedName = if (name.isBlank()) "Learner" else name.trim()
                    val validatedUsername = if (username.isBlank()) "learner" else username.trim().removePrefix("@")
                    val updated = currentProfile.copy(
                        name = validatedName,
                        username = validatedUsername,
                        email = email.trim(),
                        avatarId = selectedAvatar,
                        country = selectedCountry.name,
                        countryFlag = selectedCountry.flag,
                        currentCefr = currentCefr,
                        targetCefr = targetCefr,
                        ieltsTarget = ieltsTarget.trim(),
                        toeflTarget = toeflTarget.trim(),
                        scholarshipGoal = scholarshipGoal,
                        dailyGoalWords = dailyGoalWords
                    )
                    onSave(updated)
                },
                colors = ButtonDefaults.buttonColors(containerColor = ElectricCyan),
                shape = RoundedCornerShape(10.dp),
                contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                modifier = Modifier
                    .height(38.dp)
                    .testTag("btn_edit_profile_save_top")
            ) {
                Icon(Icons.Default.Save, contentDescription = null, tint = ObsidianDark, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = if (isKhmer) "រក្សាទុក" else "SAVE",
                    color = ObsidianDark,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Black
                )
            }
        }

        // FORM FIELDS
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // AVATAR SELECTOR STRIP
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = SlateSurface),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(64.dp)
                                    .clip(CircleShape)
                                    .background(ElectricCyan.copy(alpha = 0.15f))
                                    .border(2.dp, ElectricCyan, CircleShape)
                                    .clickable { showAvatarDialog = true },
                                contentAlignment = Alignment.Center
                            ) {
                                Text(selectedAvatar, fontSize = 34.sp)
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column {
                                Text(
                                    text = if (isKhmer) "រូបតំណាង (Avatar)" else "Profile Avatar",
                                    color = TextPrimary,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (isKhmer) "ចុចដើម្បីផ្លាស់ប្តូររូបតំណាង" else "Tap to choose education avatar",
                                    color = TextTertiary,
                                    fontSize = 11.5.sp
                                )
                            }
                        }

                        Button(
                            onClick = { showAvatarDialog = true },
                            colors = ButtonDefaults.buttonColors(containerColor = SlateSurfaceVariant),
                            border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder),
                            shape = RoundedCornerShape(8.dp),
                            modifier = Modifier.testTag("btn_pick_avatar")
                        ) {
                            Text(if (isKhmer) "ប្តូរ" else "Change", color = ElectricCyan, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        }
                    }
                }
            }

            // PERSONAL DETAILS CARD
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = SlateSurface),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = if (isKhmer) "👤 ព័ត៌មានមូលដ្ឋាន" else "👤 PERSONAL DETAILS",
                            color = ElectricCyan,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp
                        )

                        // Full Name
                        Column {
                            Text(
                                text = if (isKhmer) "ឈ្មោះពេញ (Full Name)" else "Full Name",
                                color = TextSecondary,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            OutlinedTextField(
                                value = name,
                                onValueChange = { name = it },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("input_profile_name"),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = ElectricCyan,
                                    unfocusedBorderColor = SlateBorder,
                                    focusedTextColor = TextPrimary,
                                    unfocusedTextColor = TextPrimary,
                                    focusedContainerColor = SlateSurfaceVariant,
                                    unfocusedContainerColor = SlateSurfaceVariant
                                ),
                                shape = RoundedCornerShape(10.dp),
                                singleLine = true
                            )
                        }

                        // Username
                        Column {
                            Text(
                                text = if (isKhmer) "ឈ្មោះអ្នកប្រើ (Username)" else "Username",
                                color = TextSecondary,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            OutlinedTextField(
                                value = username,
                                onValueChange = { username = it },
                                prefix = { Text("@", color = ElectricCyan, fontWeight = FontWeight.Bold) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("input_profile_username"),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = ElectricCyan,
                                    unfocusedBorderColor = SlateBorder,
                                    focusedTextColor = TextPrimary,
                                    unfocusedTextColor = TextPrimary,
                                    focusedContainerColor = SlateSurfaceVariant,
                                    unfocusedContainerColor = SlateSurfaceVariant
                                ),
                                shape = RoundedCornerShape(10.dp),
                                singleLine = true
                            )
                        }

                        // Email
                        Column {
                            Text(
                                text = if (isKhmer) "អ៊ីមែល (Email)" else "Email",
                                color = TextSecondary,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            OutlinedTextField(
                                value = email,
                                onValueChange = { email = it },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("input_profile_email"),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = ElectricCyan,
                                    unfocusedBorderColor = SlateBorder,
                                    focusedTextColor = TextPrimary,
                                    unfocusedTextColor = TextPrimary,
                                    focusedContainerColor = SlateSurfaceVariant,
                                    unfocusedContainerColor = SlateSurfaceVariant
                                ),
                                shape = RoundedCornerShape(10.dp),
                                singleLine = true
                            )
                        }

                        // Country Selector Trigger
                        Column {
                            Text(
                                text = if (isKhmer) "ប្រទេស (Country)" else "Country",
                                color = TextSecondary,
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(52.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(SlateSurfaceVariant)
                                    .border(1.dp, SlateBorder, RoundedCornerShape(10.dp))
                                    .clickable { showCountryDialog = true }
                                    .padding(horizontal = 14.dp)
                                    .testTag("input_profile_country"),
                                contentAlignment = Alignment.CenterStart
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(selectedCountry.flag, fontSize = 20.sp)
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Text(
                                            text = selectedCountry.name,
                                            color = TextPrimary,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                    Icon(
                                        Icons.Default.ArrowDropDown,
                                        contentDescription = "Select",
                                        tint = TextSecondary
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // ENGLISH LEVEL & GOALS CARD
            item {
                Card(
                    colors = CardDefaults.cardColors(containerColor = SlateSurface),
                    shape = RoundedCornerShape(16.dp),
                    border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = if (isKhmer) "🎓 កម្រិត & គោលដៅសិក្សា" else "🎓 ENGLISH LEVELS & TARGETS",
                            color = GoldYellow,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp
                        )

                        // CEFR Levels Row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            // Current CEFR Dropdown
                            ExposedDropdownMenuBox(
                                expanded = currentCefrExpanded,
                                onExpandedChange = { currentCefrExpanded = !currentCefrExpanded },
                                modifier = Modifier.weight(1f)
                            ) {
                                Column(modifier = Modifier.menuAnchor()) {
                                    Text(
                                        text = if (isKhmer) "កម្រិតបច្ចុប្បន្ន" else "Current Level",
                                        color = TextSecondary,
                                        fontSize = 11.5.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    OutlinedTextField(
                                        value = currentCefr,
                                        onValueChange = {},
                                        readOnly = true,
                                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = currentCefrExpanded) },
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
                                    expanded = currentCefrExpanded,
                                    onDismissRequest = { currentCefrExpanded = false },
                                    modifier = Modifier.background(SlateSurfaceVariant)
                                ) {
                                    cefrOptions.forEach { opt ->
                                        DropdownMenuItem(
                                            text = { Text("Level $opt", color = TextPrimary, fontWeight = FontWeight.Bold) },
                                            onClick = {
                                                currentCefr = opt
                                                currentCefrExpanded = false
                                            }
                                        )
                                    }
                                }
                            }

                            // Target CEFR Dropdown
                            ExposedDropdownMenuBox(
                                expanded = targetCefrExpanded,
                                onExpandedChange = { targetCefrExpanded = !targetCefrExpanded },
                                modifier = Modifier.weight(1f)
                            ) {
                                Column(modifier = Modifier.menuAnchor()) {
                                    Text(
                                        text = if (isKhmer) "កម្រិតគោលដៅ" else "Target Level",
                                        color = TextSecondary,
                                        fontSize = 11.5.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    OutlinedTextField(
                                        value = targetCefr,
                                        onValueChange = {},
                                        readOnly = true,
                                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = targetCefrExpanded) },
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
                                    expanded = targetCefrExpanded,
                                    onDismissRequest = { targetCefrExpanded = false },
                                    modifier = Modifier.background(SlateSurfaceVariant)
                                ) {
                                    cefrOptions.forEach { opt ->
                                        DropdownMenuItem(
                                            text = { Text("Level $opt", color = TextPrimary, fontWeight = FontWeight.Bold) },
                                            onClick = {
                                                targetCefr = opt
                                                targetCefrExpanded = false
                                            }
                                        )
                                    }
                                }
                            }
                        }

                        // IELTS & TOEFL Targets Row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "IELTS Target",
                                    color = TextSecondary,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                OutlinedTextField(
                                    value = ieltsTarget,
                                    onValueChange = { ieltsTarget = it },
                                    placeholder = { Text("e.g. 7.5", color = TextTertiary) },
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = ElectricCyan,
                                        unfocusedBorderColor = SlateBorder,
                                        focusedTextColor = TextPrimary,
                                        unfocusedTextColor = TextPrimary,
                                        focusedContainerColor = SlateSurfaceVariant,
                                        unfocusedContainerColor = SlateSurfaceVariant
                                    ),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("input_profile_ielts")
                                )
                            }

                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "TOEFL Target",
                                    color = TextSecondary,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                OutlinedTextField(
                                    value = toeflTarget,
                                    onValueChange = { toeflTarget = it },
                                    placeholder = { Text("e.g. 100", color = TextTertiary) },
                                    colors = OutlinedTextFieldDefaults.colors(
                                        focusedBorderColor = ElectricCyan,
                                        unfocusedBorderColor = SlateBorder,
                                        focusedTextColor = TextPrimary,
                                        unfocusedTextColor = TextPrimary,
                                        focusedContainerColor = SlateSurfaceVariant,
                                        unfocusedContainerColor = SlateSurfaceVariant
                                    ),
                                    shape = RoundedCornerShape(10.dp),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("input_profile_toefl")
                                )
                            }
                        }

                        // Scholarship Goal Dropdown
                        ExposedDropdownMenuBox(
                            expanded = scholarshipExpanded,
                            onExpandedChange = { scholarshipExpanded = !scholarshipExpanded },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.menuAnchor()) {
                                Text(
                                    text = if (isKhmer) "គោលដៅអាហារូបករណ៍" else "Scholarship Goal",
                                    color = TextSecondary,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                OutlinedTextField(
                                    value = scholarshipGoal,
                                    onValueChange = {},
                                    readOnly = true,
                                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = scholarshipExpanded) },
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
                                expanded = scholarshipExpanded,
                                onDismissRequest = { scholarshipExpanded = false },
                                modifier = Modifier.background(SlateSurfaceVariant)
                            ) {
                                CountryCatalog.scholarshipGoals.forEach { goal ->
                                    DropdownMenuItem(
                                        text = { Text(goal, color = TextPrimary, fontSize = 13.sp) },
                                        onClick = {
                                            scholarshipGoal = goal
                                            scholarshipExpanded = false
                                        }
                                    )
                                }
                            }
                        }

                        // Daily Goal Dropdown
                        ExposedDropdownMenuBox(
                            expanded = dailyGoalExpanded,
                            onExpandedChange = { dailyGoalExpanded = !dailyGoalExpanded },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.menuAnchor()) {
                                Text(
                                    text = if (isKhmer) "គោលដៅវាក្យសព្ទប្រចាំថ្ងៃ" else "Daily Vocabulary Goal",
                                    color = TextSecondary,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                OutlinedTextField(
                                    value = "$dailyGoalWords words / day",
                                    onValueChange = {},
                                    readOnly = true,
                                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = dailyGoalExpanded) },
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
                                expanded = dailyGoalExpanded,
                                onDismissRequest = { dailyGoalExpanded = false },
                                modifier = Modifier.background(SlateSurfaceVariant)
                            ) {
                                dailyGoalOptions.forEach { count ->
                                    DropdownMenuItem(
                                        text = { Text("$count words / day", color = TextPrimary, fontWeight = FontWeight.Bold) },
                                        onClick = {
                                            dailyGoalWords = count
                                            dailyGoalExpanded = false
                                        }
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // ACTION BUTTONS (CANCEL / SAVE CHANGES)
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        onClick = onCancel,
                        colors = ButtonDefaults.buttonColors(containerColor = SlateSurfaceVariant),
                        border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("btn_edit_profile_cancel")
                    ) {
                        Text(
                            text = if (isKhmer) "បោះបង់" else "CANCEL",
                            color = TextPrimary,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    Button(
                        onClick = {
                            val validatedName = if (name.isBlank()) "Learner" else name.trim()
                            val validatedUsername = if (username.isBlank()) "learner" else username.trim().removePrefix("@")
                            val updated = currentProfile.copy(
                                name = validatedName,
                                username = validatedUsername,
                                email = email.trim(),
                                avatarId = selectedAvatar,
                                country = selectedCountry.name,
                                countryFlag = selectedCountry.flag,
                                currentCefr = currentCefr,
                                targetCefr = targetCefr,
                                ieltsTarget = ieltsTarget.trim(),
                                toeflTarget = toeflTarget.trim(),
                                scholarshipGoal = scholarshipGoal,
                                dailyGoalWords = dailyGoalWords
                            )
                            onSave(updated)
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = ElectricCyan),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .weight(1f)
                            .height(50.dp)
                            .testTag("btn_edit_profile_save_bottom")
                    ) {
                        Text(
                            text = if (isKhmer) "រក្សាទុកការកែប្រែ" else "SAVE CHANGES",
                            color = ObsidianDark,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Black
                        )
                    }
                }
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }

    // COUNTRY PICKER MODAL
    if (showCountryDialog) {
        CountryPickerDialog(
            selectedCountry = selectedCountry,
            onSelect = {
                selectedCountry = it
                showCountryDialog = false
            },
            onDismiss = { showCountryDialog = false },
            isKhmer = isKhmer
        )
    }

    // AVATAR PICKER MODAL
    if (showAvatarDialog) {
        AvatarPickerDialog(
            selectedAvatar = selectedAvatar,
            onSelect = {
                selectedAvatar = it
                showAvatarDialog = false
            },
            onDismiss = { showAvatarDialog = false },
            isKhmer = isKhmer
        )
    }
}

@Composable
fun CountryPickerDialog(
    selectedCountry: CountryOption,
    onSelect: (CountryOption) -> Unit,
    onDismiss: () -> Unit,
    isKhmer: Boolean
) {
    var searchQuery by remember { mutableStateOf("") }
    val filtered = CountryCatalog.countries.filter {
        it.name.contains(searchQuery, ignoreCase = true) || it.code.contains(searchQuery, ignoreCase = true)
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            colors = CardDefaults.cardColors(containerColor = SlateSurface),
            shape = RoundedCornerShape(20.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder),
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .height(520.dp)
                .padding(16.dp)
        ) {
            Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isKhmer) "🌍 ជ្រើសរើសប្រទេស" else "🌍 SELECT COUNTRY",
                        color = TextPrimary,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Black
                    )
                    IconButton(onClick = onDismiss, modifier = Modifier.size(32.dp)) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = TextTertiary)
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))

                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    placeholder = { Text("Search country...", color = TextTertiary, fontSize = 13.sp) },
                    modifier = Modifier.fillMaxWidth(),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = ElectricCyan,
                        unfocusedBorderColor = SlateBorder,
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary,
                        focusedContainerColor = SlateSurfaceVariant,
                        unfocusedContainerColor = SlateSurfaceVariant
                    ),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true
                )

                Spacer(modifier = Modifier.height(10.dp))

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    items(filtered) { country ->
                        val isSelected = country.name.equals(selectedCountry.name, ignoreCase = true)
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isSelected) ElectricCyan.copy(alpha = 0.15f) else Color.Transparent)
                                .border(
                                    1.dp,
                                    if (isSelected) ElectricCyan else Color.Transparent,
                                    RoundedCornerShape(8.dp)
                                )
                                .clickable { onSelect(country) }
                                .padding(horizontal = 12.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(country.flag, fontSize = 22.sp)
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = country.name,
                                    color = if (isSelected) ElectricCyan else TextPrimary,
                                    fontSize = 14.sp,
                                    fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                            if (isSelected) {
                                Icon(Icons.Default.Check, contentDescription = null, tint = ElectricCyan, modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun AvatarPickerDialog(
    selectedAvatar: String,
    onSelect: (String) -> Unit,
    onDismiss: () -> Unit,
    isKhmer: Boolean
) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Card(
            colors = CardDefaults.cardColors(containerColor = SlateSurface),
            shape = RoundedCornerShape(20.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, SlateBorder),
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .padding(16.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isKhmer) "👤 ជ្រើសរើសរូបតំណាង" else "👤 CHOOSE AVATAR",
                        color = TextPrimary,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Black
                    )
                    IconButton(onClick = onDismiss, modifier = Modifier.size(32.dp)) {
                        Icon(Icons.Default.Close, contentDescription = "Close", tint = TextTertiary)
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                LazyVerticalGrid(
                    columns = GridCells.Fixed(5),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    items(CountryCatalog.avatars) { avatar ->
                        val isSelected = avatar == selectedAvatar
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(if (isSelected) NeonViolet.copy(alpha = 0.25f) else SlateSurfaceVariant)
                                .border(
                                    1.5.dp,
                                    if (isSelected) NeonViolet else SlateBorder,
                                    RoundedCornerShape(12.dp)
                                )
                                .clickable { onSelect(avatar) },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(avatar, fontSize = 28.sp)
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))
            }
        }
    }
}
