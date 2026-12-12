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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.CountryLeaderboard
import com.example.data.model.FriendItem
import com.example.data.model.LeaderboardUser
import com.example.ui.state.AppUiState
import com.example.ui.state.GlobalSubTab
import com.example.ui.theme.AmberOrange
import com.example.ui.theme.ElectricBlue
import com.example.ui.theme.GoldYellow
import com.example.ui.theme.NavyBackground
import com.example.ui.theme.NavyCardBorder
import com.example.ui.theme.NavySurface
import com.example.ui.theme.NavySurfaceVariant
import com.example.ui.theme.NeonCyan
import com.example.ui.theme.RoyalPurple
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.theme.TextTertiary
import com.example.ui.viewmodel.MasteryViewModel

@Composable
fun GlobalArenaScreen(
    state: AppUiState,
    viewModel: MasteryViewModel,
    modifier: Modifier = Modifier
) {
    val isKhmer = state.userProfile.appLanguage == "KM"
    val subTabs = listOf(
        Pair(GlobalSubTab.GLOBAL_RANKING, if (isKhmer) "🌍 តារាងពិភពលោក" else "🌍 Global"),
        Pair(GlobalSubTab.COUNTRY_RANKING, if (isKhmer) "🇰🇭 តារាងប្រទេស" else "🇰🇭 Countries"),
        Pair(GlobalSubTab.WEEKLY_ARENA, if (isKhmer) "⚔️ ការប្រកួតប្រចាំសប្តាហ៍" else "⚔️ Tournament"),
        Pair(GlobalSubTab.FRIENDS, if (isKhmer) "👥 មិត្តភក្តិ & 1v1" else "👥 Friends 1v1")
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(NavyBackground)
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = if (isKhmer) "🌍 ទីលានប្រកួតអន្តរជាតិ" else "🌍 GLOBAL ARENA & LEADERBOARD",
                    color = TextPrimary,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Black
                )
                Text(
                    text = "Compete with learners worldwide • Country Pride",
                    color = TextSecondary,
                    fontSize = 10.sp
                )
            }
        }

        // Sub Tabs Row
        ScrollableTabRow(
            selectedTabIndex = subTabs.indexOfFirst { it.first == state.globalSubTab }.coerceAtLeast(0),
            containerColor = NavySurfaceVariant,
            contentColor = TextPrimary,
            edgePadding = 12.dp,
            indicator = { tabPositions ->
                val tabIdx = subTabs.indexOfFirst { it.first == state.globalSubTab }.coerceAtLeast(0)
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[tabIdx]),
                    color = GoldYellow
                )
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            subTabs.forEach { (subTab, title) ->
                val isSelected = state.globalSubTab == subTab
                Tab(
                    selected = isSelected,
                    onClick = { viewModel.setGlobalSubTab(subTab) },
                    text = {
                        Text(
                            text = title,
                            color = if (isSelected) GoldYellow else TextSecondary,
                            fontSize = 12.sp,
                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                        )
                    }
                )
            }
        }

        // Content
        when (state.globalSubTab) {
            GlobalSubTab.GLOBAL_RANKING -> GlobalRankContent(state.globalLeaderboard, isKhmer)
            GlobalSubTab.COUNTRY_RANKING -> CountryRankContent(state.countryLeaderboard, isKhmer)
            GlobalSubTab.WEEKLY_ARENA -> TournamentContent(viewModel, isKhmer)
            GlobalSubTab.FRIENDS -> FriendsContent(state.friendsList, viewModel, isKhmer)
        }
    }
}

@Composable
private fun GlobalRankContent(users: List<LeaderboardUser>, isKhmer: Boolean) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Podium Header
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = NavySurfaceVariant),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceAround,
                    verticalAlignment = Alignment.Bottom
                ) {
                    // #2
                    PodiumUser(user = users.getOrNull(1), rankColor = Color(0xFFC0C0C0), label = "2nd")
                    // #1
                    PodiumUser(user = users.getOrNull(0), rankColor = GoldYellow, label = "1st", isTop = true)
                    // #3
                    PodiumUser(user = users.getOrNull(2), rankColor = Color(0xFFCD7F32), label = "3rd")
                }
            }
        }

        item {
            Text(
                text = if (isKhmer) "ចំណាត់ថ្នាក់សកលលោកសប្តាហ៍នេះ:" else "Global Standings This Week:",
                color = TextSecondary,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        }

        items(users) { user ->
            val isUser = user.isCurrentUser
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isUser) RoyalPurple.copy(alpha = 0.35f) else NavySurface),
                shape = RoundedCornerShape(10.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, if (isUser) NeonCyan else NavyCardBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "#${user.rank}",
                            color = if (user.rank <= 3) GoldYellow else TextSecondary,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Black,
                            modifier = Modifier.width(34.dp)
                        )
                        Text(text = user.avatarEmoji, fontSize = 20.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = user.countryFlag, fontSize = 16.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                        Column {
                            Text(
                                text = user.name,
                                color = if (isUser) NeonCyan else TextPrimary,
                                fontSize = 13.sp,
                                fontWeight = if (isUser) FontWeight.Black else FontWeight.Bold
                            )
                            Text(
                                text = "Lvl ${user.level} • ${user.xp} XP",
                                color = TextTertiary,
                                fontSize = 10.sp
                            )
                        }
                    }

                    Text(
                        text = "${user.weeklyScore} pts",
                        color = GoldYellow,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun PodiumUser(user: LeaderboardUser?, rankColor: Color, label: String, isTop: Boolean = false) {
    if (user == null) return
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = user.avatarEmoji, fontSize = if (isTop) 30.sp else 24.sp)
        Text(text = "${user.countryFlag} ${user.name.split(" ").first()}", color = TextPrimary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
        Text(text = "${user.weeklyScore} pts", color = GoldYellow, fontSize = 10.sp)
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .width(if (isTop) 70.dp else 55.dp)
                .height(if (isTop) 36.dp else 26.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(rankColor.copy(alpha = 0.3f))
                .border(1.dp, rankColor, RoundedCornerShape(6.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text(text = label, color = rankColor, fontSize = 11.sp, fontWeight = FontWeight.Black)
        }
    }
}

@Composable
private fun CountryRankContent(countries: List<CountryLeaderboard>, isKhmer: Boolean) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = NavySurfaceVariant),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = if (isKhmer) "🇰🇭 មោទនភាពកម្ពុជាលើឆាកអន្តរជាតិ" else "🇰🇭 NATION PRIDE LEAGUE",
                        color = AmberOrange,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Learn daily to push Cambodia to the #1 spot in Global English Mastery!",
                        color = TextSecondary,
                        fontSize = 11.sp
                    )
                }
            }
        }

        items(countries) { country ->
            val isCambodia = country.countryName == "Cambodia"
            Card(
                colors = CardDefaults.cardColors(containerColor = if (isCambodia) AmberOrange.copy(alpha = 0.2f) else NavySurface),
                shape = RoundedCornerShape(10.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, if (isCambodia) AmberOrange else NavyCardBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "#${country.rank}",
                            color = if (country.rank <= 3) GoldYellow else TextSecondary,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Black,
                            modifier = Modifier.width(30.dp)
                        )
                        Text(text = country.countryFlag, fontSize = 22.sp)
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = country.countryName,
                                color = if (isCambodia) AmberOrange else TextPrimary,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${country.activeLearners} Active Scholars",
                                color = TextTertiary,
                                fontSize = 10.sp
                            )
                        }
                    }

                    Text(
                        text = "${country.totalXp / 1000}K XP",
                        color = GoldYellow,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun TournamentContent(viewModel: MasteryViewModel, isKhmer: Boolean) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Card(
            colors = CardDefaults.cardColors(containerColor = NavySurfaceVariant),
            shape = RoundedCornerShape(14.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, GoldYellow),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text("⚔️", fontSize = 20.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = "WEEKLY GLOBAL TOURNAMENT",
                            color = GoldYellow,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.Black
                        )
                    }

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Timer, contentDescription = "Timer", tint = AmberOrange, modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(2.dp))
                        Text("2d 14h left", color = AmberOrange, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = "Compete against 10,000+ scholars in the high-intensity 15-question vocabulary sprint. Top 50 win rare badges and certificate endorsements.",
                    color = TextSecondary,
                    fontSize = 11.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Button(
                    onClick = { viewModel.startQuiz() },
                    colors = ButtonDefaults.buttonColors(containerColor = GoldYellow),
                    shape = RoundedCornerShape(10.dp),
                    modifier = Modifier.fillMaxWidth().height(40.dp)
                ) {
                    Text("ENTER TOURNAMENT MATCH (15 Qs)", color = NavyBackground, fontSize = 12.sp, fontWeight = FontWeight.Black)
                }
            }
        }
    }
}

@Composable
private fun FriendsContent(friends: List<FriendItem>, viewModel: MasteryViewModel, isKhmer: Boolean) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = NavySurfaceVariant),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(12.dp)) {
                    Text(
                        text = "👥 Study Network & 1v1 Dual Arena",
                        color = NeonCyan,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Challenge your study partners to instant 5-round vocabulary speed duels!",
                        color = TextSecondary,
                        fontSize = 11.sp
                    )
                }
            }
        }

        items(friends) { friend ->
            Card(
                colors = CardDefaults.cardColors(containerColor = NavySurface),
                shape = RoundedCornerShape(10.dp),
                border = androidx.compose.foundation.BorderStroke(1.dp, NavyCardBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(text = friend.avatarEmoji, fontSize = 22.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(text = friend.countryFlag, fontSize = 16.sp)
                        Spacer(modifier = Modifier.width(6.dp))
                        Column {
                            Text(text = friend.name, color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                            Text(text = "Lvl ${friend.level} • ${friend.status}", color = TextTertiary, fontSize = 10.sp)
                        }
                    }

                    Button(
                        onClick = { viewModel.startQuiz() },
                        colors = ButtonDefaults.buttonColors(containerColor = RoyalPurple),
                        shape = RoundedCornerShape(8.dp),
                        contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 8.dp, vertical = 2.dp),
                        modifier = Modifier.height(30.dp)
                    ) {
                        Text("1v1 Duel ⚔️", color = TextPrimary, fontSize = 10.5.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}
