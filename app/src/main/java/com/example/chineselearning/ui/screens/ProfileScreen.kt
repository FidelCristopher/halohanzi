package com.example.chineselearning.ui.screens

import android.content.Context
import androidx.annotation.DrawableRes
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chineselearning.R
import com.example.chineselearning.data.model.UnitCourse
import com.example.chineselearning.data.repository.LearningRepository
import com.example.chineselearning.ui.components.BotanicalSkyBackdrop
import com.example.chineselearning.ui.components.bouncyClick
import com.example.chineselearning.ui.theme.*
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

private const val PROFILE_PREFS_NAME = "halohanzi_profile_prefs"
private const val KEY_USER_NAME = "user_name"
private const val KEY_AVATAR_INDEX = "avatar_index"
private const val KEY_DAILY_GOAL_MINUTES = "daily_goal_minutes"
private const val KEY_AUTO_PINYIN = "pref_auto_pinyin"
private const val KEY_SOUND_AUDIO = "pref_sound_audio"
private const val KEY_DAILY_REMINDER = "pref_daily_reminder"
private const val KEY_STREAK_DAYS = "streak_days"
private const val KEY_LAST_ACTIVE_DATE = "last_active_date"

private data class ProfileAvatarOption(
    val label: String,
    @param:DrawableRes val drawableRes: Int
)

private val PROFILE_AVATARS = listOf(
    ProfileAvatarOption("Santai", R.drawable.art_person_single),
    ProfileAvatarOption("Profesional", R.drawable.art_work_gentleman),
    ProfileAvatarOption("Pelajar", R.drawable.art_person_murid),
    ProfileAvatarOption("Pengajar", R.drawable.art_person_guru),
    ProfileAvatarOption("Medis", R.drawable.art_person_dokter)
)

private data class HskLevelProgressInfo(
    val level: Int,
    val title: String,
    val completedUnits: Int,
    val totalUnits: Int,
    val officialWords: Int,
    val accentColor: Color,
    val softBgColor: Color
)

private data class ProfileAchievement(
    val title: String,
    val subtitle: String,
    val unlocked: Boolean,
    val progressText: String,
    @param:DrawableRes val artRes: Int? = null,
    val icon: ImageVector? = null,
    val accentColor: Color,
    val softBg: Color
)

/**
 * ProfileScreen (Halaman Navbar "Saya"):
 * Profil pelajar HaloHanzi bertema Hijau Botani Segar lengkap dengan identitas pelajar yang
 * dapat diubah, statistik harian, progres kurikulum HSK 1-4 dari LearningRepository,
 * pengaturan target harian & preferensi (SharedPreferences), serta lencana pencapaian.
 */
@Composable
fun ProfileScreen() {
    val context = LocalContext.current
    val prefs = remember(context) {
        context.getSharedPreferences(PROFILE_PREFS_NAME, Context.MODE_PRIVATE)
    }

    // Persistent user profile & learning preferences
    var userName by remember {
        mutableStateOf(prefs.getString(KEY_USER_NAME, "Pelajar HaloHanzi") ?: "Pelajar HaloHanzi")
    }
    var avatarIndex by remember {
        mutableIntStateOf(prefs.getInt(KEY_AVATAR_INDEX, 0).coerceIn(0, PROFILE_AVATARS.lastIndex))
    }
    var dailyGoalMinutes by remember {
        mutableIntStateOf(prefs.getInt(KEY_DAILY_GOAL_MINUTES, 10))
    }
    var autoPinyinEnabled by remember {
        mutableStateOf(prefs.getBoolean(KEY_AUTO_PINYIN, true))
    }
    var soundAudioEnabled by remember {
        mutableStateOf(prefs.getBoolean(KEY_SOUND_AUDIO, true))
    }
    var dailyReminderEnabled by remember {
        mutableStateOf(prefs.getBoolean(KEY_DAILY_REMINDER, true))
    }
    var showEditProfileDialog by remember { mutableStateOf(false) }

    // Daily streak tracking via SharedPreferences
    val streakDays = remember(prefs) {
        val today = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
        val lastDate = prefs.getString(KEY_LAST_ACTIVE_DATE, null)
        val savedStreak = prefs.getInt(KEY_STREAK_DAYS, 1).coerceAtLeast(1)
        if (lastDate == null) {
            prefs.edit()
                .putString(KEY_LAST_ACTIVE_DATE, today)
                .putInt(KEY_STREAK_DAYS, 1)
                .apply()
            1
        } else if (lastDate != today) {
            val updated = savedStreak + 1
            prefs.edit()
                .putString(KEY_LAST_ACTIVE_DATE, today)
                .putInt(KEY_STREAK_DAYS, updated)
                .apply()
            updated
        } else {
            savedStreak
        }
    }

    // Real curriculum data from LearningRepository
    val allUnits = LearningRepository.units
    val stageProgressSnapshot = LearningRepository.stageProgress.toMap()
    val savedWordsCount = LearningRepository.getSavedWords().size

    val hsk1Units = remember(allUnits) { allUnits.filter { it.unitNumber in 1..16 } }
    val hsk2Units = remember(allUnits) { allUnits.filter { it.unitNumber in 17..30 } }
    val hsk3Units = remember(allUnits) { allUnits.filter { it.unitNumber in 31..55 } }
    val hsk4Units = remember(allUnits) { allUnits.filter { it.unitNumber in 56..105 } }

    fun countCompletedUnits(units: List<UnitCourse>): Int {
        return units.count { unit ->
            val stageNodes = unit.nodes.filter { it.lessonId.isNotBlank() }
            stageNodes.isNotEmpty() && stageNodes.all { node ->
                node.isCompleted || (stageProgressSnapshot[node.id] ?: 0) > 0
            }
        }
    }

    fun countCompletedStages(units: List<UnitCourse>): Int {
        return units.sumOf { unit ->
            unit.nodes.count { node ->
                node.isCompleted || (stageProgressSnapshot[node.id] ?: 0) > 0
            }
        }
    }

    val hsk1Completed = remember(hsk1Units, stageProgressSnapshot) { countCompletedUnits(hsk1Units) }
    val hsk2Completed = remember(hsk2Units, stageProgressSnapshot) { countCompletedUnits(hsk2Units) }
    val hsk3Completed = remember(hsk3Units, stageProgressSnapshot) { countCompletedUnits(hsk3Units) }
    val hsk4Completed = remember(hsk4Units, stageProgressSnapshot) { countCompletedUnits(hsk4Units) }

    val totalCompletedParts = remember(stageProgressSnapshot) {
        stageProgressSnapshot.values.sum()
    }
    val totalCompletedStages = remember(allUnits, stageProgressSnapshot) {
        countCompletedStages(allUnits)
    }

    val totalXp = remember(totalCompletedParts, totalCompletedStages) {
        (totalCompletedParts * 50) + (totalCompletedStages * 25)
    }

    val masteredWordsCount = remember(allUnits, stageProgressSnapshot, savedWordsCount) {
        val completedLessonWords = allUnits.sumOf { unit ->
            val completedLessonIds = unit.nodes
                .filter { node ->
                    node.lessonId.isNotBlank() &&
                        (node.isCompleted || (stageProgressSnapshot[node.id] ?: 0) > 0)
                }
                .map { it.lessonId }
                .toSet()
            unit.lessons
                .filter { it.id in completedLessonIds }
                .sumOf { it.newWords.size }
        }
        maxOf(completedLessonWords, savedWordsCount)
    }

    val currentLevelLabel = remember(hsk1Completed, hsk2Completed, hsk3Completed, hsk4Completed, hsk1Units.size, hsk2Units.size, hsk3Units.size) {
        when {
            hsk4Completed > 0 || (hsk3Units.isNotEmpty() && hsk3Completed >= hsk3Units.size) -> "HSK 4 · Mahir"
            hsk3Completed > 0 || (hsk2Units.isNotEmpty() && hsk2Completed >= hsk2Units.size) -> "HSK 3 · Menengah"
            hsk2Completed > 0 || (hsk1Units.isNotEmpty() && hsk1Completed >= hsk1Units.size) -> "HSK 2 · Dasar"
            else -> "HSK 1 · Pemula"
        }
    }

    val levelProgressList = remember(
        hsk1Units.size, hsk2Units.size, hsk3Units.size, hsk4Units.size,
        hsk1Completed, hsk2Completed, hsk3Completed, hsk4Completed
    ) {
        listOf(
            HskLevelProgressInfo(
                level = 1,
                title = "New HSK 1",
                completedUnits = hsk1Completed,
                totalUnits = hsk1Units.size.coerceAtLeast(16),
                officialWords = 300,
                accentColor = LeafGreen,
                softBgColor = LeafSoftBg
            ),
            HskLevelProgressInfo(
                level = 2,
                title = "New HSK 2",
                completedUnits = hsk2Completed,
                totalUnits = hsk2Units.size.coerceAtLeast(14),
                officialWords = 200,
                accentColor = PastelBlueText,
                softBgColor = PastelBlue
            ),
            HskLevelProgressInfo(
                level = 3,
                title = "New HSK 3",
                completedUnits = hsk3Completed,
                totalUnits = hsk3Units.size.coerceAtLeast(25),
                officialWords = 500,
                accentColor = WarmAmber,
                softBgColor = SoftAmber
            ),
            HskLevelProgressInfo(
                level = 4,
                title = "New HSK 4",
                completedUnits = hsk4Completed,
                totalUnits = hsk4Units.size.coerceAtLeast(50),
                officialWords = 1000,
                accentColor = PastelLavenderText,
                softBgColor = PastelLavender
            )
        )
    }

    val achievements = remember(hsk1Completed, hsk2Completed, hsk3Completed, hsk4Completed, streakDays, masteredWordsCount) {
        listOf(
            ProfileAchievement(
                title = "Pemula HSK 1",
                subtitle = "Tuntaskan 1 bab HSK 1",
                unlocked = hsk1Completed >= 1,
                progressText = if (hsk1Completed >= 1) "Tercapai" else "$hsk1Completed/1 bab",
                artRes = R.drawable.art_edu_book_chinese,
                accentColor = LeafGreen,
                softBg = LeafSoftBg
            ),
            ProfileAchievement(
                title = "Penjelajah HSK 2",
                subtitle = "Tuntaskan 1 bab HSK 2",
                unlocked = hsk2Completed >= 1,
                progressText = if (hsk2Completed >= 1) "Tercapai" else "$hsk2Completed/1 bab",
                artRes = R.drawable.art_edu_notebook,
                accentColor = PastelBlueText,
                softBg = PastelBlue
            ),
            ProfileAchievement(
                title = "Pejuang HSK 3",
                subtitle = "Tuntaskan 1 bab HSK 3",
                unlocked = hsk3Completed >= 1,
                progressText = if (hsk3Completed >= 1) "Tercapai" else "$hsk3Completed/1 bab",
                artRes = R.drawable.art_eval_trophy,
                accentColor = WarmAmber,
                softBg = SoftAmber
            ),
            ProfileAchievement(
                title = "Master HSK 4",
                subtitle = "Tuntaskan 1 bab HSK 4",
                unlocked = hsk4Completed >= 1,
                progressText = if (hsk4Completed >= 1) "Tercapai" else "$hsk4Completed/1 bab",
                artRes = R.drawable.art_trophy_celebration,
                accentColor = PastelLavenderText,
                softBg = PastelLavender
            ),
            ProfileAchievement(
                title = "Streak 7 Hari",
                subtitle = "Belajar 7 hari beruntun",
                unlocked = streakDays >= 7,
                progressText = if (streakDays >= 7) "Tercapai" else "$streakDays/7 hari",
                icon = Icons.Rounded.LocalFireDepartment,
                accentColor = PastelPeachText,
                softBg = PastelPeach
            ),
            ProfileAchievement(
                title = "Kolektor 100 Kata",
                subtitle = "Kuasai 100 kosakata",
                unlocked = masteredWordsCount >= 100,
                progressText = if (masteredWordsCount >= 100) "Tercapai" else "$masteredWordsCount/100 kata",
                icon = Icons.Rounded.WorkspacePremium,
                accentColor = ForestBanner,
                softBg = LeafSoftBg
            )
        )
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(BotanicalCanvas)
    ) {
        BotanicalSkyBackdrop(
            modifier = Modifier
                .fillMaxWidth()
                .height(340.dp)
                .align(Alignment.TopCenter)
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding(),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 14.dp, bottom = 124.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // 1. Top Page Title
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "Profil Saya",
                            fontFamily = NunitoFontFamily,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = OceanDeepNav
                        )
                        Text(
                            text = "Pantau progres & preferensi belajar Mandarinmu",
                            fontFamily = NunitoFontFamily,
                            fontSize = 13.sp,
                            color = SlateGray
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = BotanicalSurface,
                        border = BorderStroke(1.dp, OceanNavBorder),
                        shadowElevation = 1.dp,
                        modifier = Modifier.bouncyClick { showEditProfileDialog = true }
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Edit,
                                contentDescription = "Ubah Profil",
                                tint = OceanDeepNav,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = "Ubah",
                                fontFamily = NunitoFontFamily,
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = OceanDeepNav
                            )
                        }
                    }
                }
            }

            // 2. Hero Profile Card
            item {
                ProfileHeaderCard(
                    userName = userName,
                    avatarRes = PROFILE_AVATARS[avatarIndex].drawableRes,
                    currentLevelLabel = currentLevelLabel,
                    dailyGoalMinutes = dailyGoalMinutes,
                    onEditClick = { showEditProfileDialog = true }
                )
            }

            // 3. Daily Stats Grid (3 Metric Cards)
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ProfileStatCard(
                        title = "Streak",
                        value = "$streakDays Hari",
                        icon = Icons.Rounded.LocalFireDepartment,
                        iconTint = PastelPeachText,
                        iconBg = PastelPeach,
                        modifier = Modifier.weight(1f)
                    )
                    ProfileStatCard(
                        title = "Total XP",
                        value = "$totalXp XP",
                        icon = Icons.Rounded.Bolt,
                        iconTint = LeafGreen,
                        iconBg = LeafSoftBg,
                        modifier = Modifier.weight(1f)
                    )
                    ProfileStatCard(
                        title = "Kosakata",
                        value = "$masteredWordsCount",
                        icon = Icons.Rounded.AutoStories,
                        iconTint = PastelBlueText,
                        iconBg = PastelBlue,
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // 4. HSK 1-4 Curriculum Progress + HSK 5-6 Coming Soon
            item {
                ProfileSectionCard(
                    title = "Progres Kurikulum HSK",
                    subtitle = "Data langsung dari jalur belajarmu",
                    icon = Icons.Rounded.School
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        levelProgressList.forEach { info ->
                            HskProgressRow(info = info)
                        }

                        HorizontalDivider(color = OceanNavBorder, thickness = 1.dp)

                        // Target HSK 5 - 6 Upcoming Banner
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = LightSlate,
                            border = BorderStroke(1.dp, OceanNavBorder)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(34.dp)
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(BotanicalSurface),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.RocketLaunch,
                                            contentDescription = null,
                                            tint = OceanDeepNav,
                                            modifier = Modifier.size(18.dp)
                                        )
                                    }
                                    Column {
                                        Text(
                                            text = "New HSK 5 & HSK 6",
                                            fontFamily = NunitoFontFamily,
                                            fontSize = 14.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = DeepNavy
                                        )
                                        Text(
                                            text = "170 Bab · 3.400 kosakata tingkat lanjut",
                                            fontFamily = NunitoFontFamily,
                                            fontSize = 12.sp,
                                            color = SlateGray
                                        )
                                    }
                                }
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = LeafSoftBg,
                                    border = BorderStroke(1.dp, LeafSoftBorder)
                                ) {
                                    Text(
                                        text = "Segera Hadir",
                                        fontFamily = NunitoFontFamily,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = OceanDeepNav,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // 5. Daily Goal & Learning Preferences
            item {
                ProfileSectionCard(
                    title = "Target Harian & Preferensi",
                    subtitle = "Tersimpan otomatis di perangkatmu",
                    icon = Icons.Rounded.Tune
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                        // Daily Goal Selector
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = "Target Belajar Harian",
                                    fontFamily = NunitoFontFamily,
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = DeepNavy
                                )
                                val goalIntensity = when (dailyGoalMinutes) {
                                    5 -> "Ringan"
                                    10 -> "Santai"
                                    15 -> "Fokus"
                                    else -> "Intensif"
                                }
                                Text(
                                    text = "$goalIntensity · $dailyGoalMinutes menit/hari",
                                    fontFamily = NunitoFontFamily,
                                    fontSize = 12.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = LeafGreen
                                )
                            }

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                listOf(5, 10, 15, 20).forEach { minutes ->
                                    val isSelected = dailyGoalMinutes == minutes
                                    Surface(
                                        shape = RoundedCornerShape(14.dp),
                                        color = if (isSelected) OceanDeepNav else LightSlate,
                                        border = BorderStroke(
                                            width = if (isSelected) 1.5.dp else 1.dp,
                                            color = if (isSelected) CobaltPrimaryDark else OceanNavBorder
                                        ),
                                        modifier = Modifier
                                            .weight(1f)
                                            .bouncyClick {
                                                dailyGoalMinutes = minutes
                                                prefs.edit().putInt(KEY_DAILY_GOAL_MINUTES, minutes).apply()
                                            }
                                    ) {
                                        Box(
                                            modifier = Modifier.padding(vertical = 10.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = "$minutes mnt",
                                                fontFamily = NunitoFontFamily,
                                                fontSize = 13.sp,
                                                fontWeight = FontWeight.ExtraBold,
                                                color = if (isSelected) Color.White else DeepNavy
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        HorizontalDivider(color = OceanNavBorder, thickness = 1.dp)

                        // Preference Toggles
                        ProfilePreferenceToggleRow(
                            title = "Tampilkan Pinyin Otomatis",
                            description = "Bantu pelafalan nada di atas setiap Hanzi",
                            icon = Icons.Rounded.Translate,
                            checked = autoPinyinEnabled,
                            onCheckedChange = { checked ->
                                autoPinyinEnabled = checked
                                prefs.edit().putBoolean(KEY_AUTO_PINYIN, checked).apply()
                            }
                        )

                        ProfilePreferenceToggleRow(
                            title = "Efek Suara & Audio Pengucapan",
                            description = "Putar audio Mandarin dan efek feedback jawaban",
                            icon = Icons.AutoMirrored.Rounded.VolumeUp,
                            checked = soundAudioEnabled,
                            onCheckedChange = { checked ->
                                soundAudioEnabled = checked
                                prefs.edit().putBoolean(KEY_SOUND_AUDIO, checked).apply()
                            }
                        )

                        ProfilePreferenceToggleRow(
                            title = "Pengingat Harian",
                            description = "Jaga konsistensi streak belajar setiap hari",
                            icon = Icons.Rounded.NotificationsActive,
                            checked = dailyReminderEnabled,
                            onCheckedChange = { checked ->
                                dailyReminderEnabled = checked
                                prefs.edit().putBoolean(KEY_DAILY_REMINDER, checked).apply()
                            }
                        )
                    }
                }
            }

            // 6. Achievements Grid
            item {
                val unlockedCount = achievements.count { it.unlocked }
                ProfileSectionCard(
                    title = "Lencana Pencapaian",
                    subtitle = "$unlockedCount dari ${achievements.size} lencana terbuka",
                    icon = Icons.Rounded.EmojiEvents
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        achievements.chunked(2).forEach { rowItems ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                rowItems.forEach { achievement ->
                                    AchievementCard(
                                        achievement = achievement,
                                        modifier = Modifier.weight(1f)
                                    )
                                }
                                if (rowItems.size == 1) {
                                    Spacer(modifier = Modifier.weight(1f))
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showEditProfileDialog) {
        EditProfileDialog(
            currentName = userName,
            currentAvatarIndex = avatarIndex,
            onDismiss = { showEditProfileDialog = false },
            onSave = { newName, newAvatarIndex ->
                val cleaned = newName.trim().ifBlank { "Pelajar HaloHanzi" }
                userName = cleaned
                avatarIndex = newAvatarIndex.coerceIn(0, PROFILE_AVATARS.lastIndex)
                prefs.edit()
                    .putString(KEY_USER_NAME, cleaned)
                    .putInt(KEY_AVATAR_INDEX, avatarIndex)
                    .apply()
                showEditProfileDialog = false
            }
        )
    }
}

@Composable
private fun ProfileHeaderCard(
    userName: String,
    @DrawableRes avatarRes: Int,
    currentLevelLabel: String,
    dailyGoalMinutes: Int,
    onEditClick: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(24.dp),
        shadowElevation = 4.dp,
        border = BorderStroke(1.dp, ForestDividerDash.copy(alpha = 0.45f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        colors = listOf(CobaltPrimaryDark, CobaltPrimary, Color(0xFF6376F2))
                    )
                )
                .padding(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Cartoon Avatar with Crisp Ring
                Box(
                    modifier = Modifier
                        .size(74.dp)
                        .clip(CircleShape)
                        .background(Color.White)
                        .border(3.dp, BotanicalLimeTop, CircleShape)
                        .bouncyClick { onEditClick() }
                        .padding(6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(avatarRes),
                        contentDescription = "Avatar Pelajar",
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxSize()
                    )
                }

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = userName,
                        fontFamily = NunitoFontFamily,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = LeafGreen
                        ) {
                            Text(
                                text = currentLevelLabel,
                                fontFamily = NunitoFontFamily,
                                fontSize = 11.5.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                            )
                        }

                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = Color.White.copy(alpha = 0.14f)
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(6.dp)
                                        .clip(CircleShape)
                                        .background(BotanicalLimeTop)
                                )
                                Text(
                                    text = "Aktif",
                                    fontFamily = NunitoFontFamily,
                                    fontSize = 11.5.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = BotanicalLimeTop
                                )
                            }
                        }
                    }

                    Text(
                        text = "Target harian: $dailyGoalMinutes menit · Ketuk avatar untuk ubah",
                        fontFamily = NunitoFontFamily,
                        fontSize = 12.sp,
                        color = ForestSageSubtitle
                    )
                }
            }
        }
    }
}

@Composable
private fun ProfileStatCard(
    title: String,
    value: String,
    icon: ImageVector,
    iconTint: Color,
    iconBg: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = BotanicalSurface,
        border = BorderStroke(1.dp, OceanNavBorder),
        shadowElevation = 2.dp,
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 10.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(iconBg),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = iconTint,
                    modifier = Modifier.size(22.dp)
                )
            }
            Text(
                text = value,
                fontFamily = NunitoFontFamily,
                fontSize = 16.sp,
                fontWeight = FontWeight.ExtraBold,
                color = DeepNavy,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = title,
                fontFamily = NunitoFontFamily,
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = SlateGray
            )
        }
    }
}

@Composable
private fun ProfileSectionCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    content: @Composable () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(22.dp),
        color = BotanicalSurface,
        border = BorderStroke(1.dp, OceanNavBorder),
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(36.dp)
                        .clip(RoundedCornerShape(11.dp))
                        .background(LeafSoftBg),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = OceanDeepNav,
                        modifier = Modifier.size(20.dp)
                    )
                }
                Column {
                    Text(
                        text = title,
                        fontFamily = NunitoFontFamily,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = DeepNavy
                    )
                    Text(
                        text = subtitle,
                        fontFamily = NunitoFontFamily,
                        fontSize = 12.sp,
                        color = SlateGray
                    )
                }
            }
            content()
        }
    }
}

@Composable
private fun HskProgressRow(info: HskLevelProgressInfo) {
    val rawRatio = if (info.totalUnits > 0) {
        info.completedUnits.toFloat() / info.totalUnits.toFloat()
    } else {
        0f
    }.coerceIn(0f, 1f)

    val animatedProgress by animateFloatAsState(
        targetValue = rawRatio,
        animationSpec = tween(durationMillis = 550, easing = FastOutSlowInEasing),
        label = "hskProgress_${info.level}"
    )
    val percent = (rawRatio * 100f).toInt()

    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = info.softBgColor
                ) {
                    Text(
                        text = "HSK ${info.level}",
                        fontFamily = NunitoFontFamily,
                        fontSize = 11.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = info.accentColor,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                Text(
                    text = "${info.completedUnits}/${info.totalUnits} Bab",
                    fontFamily = NunitoFontFamily,
                    fontSize = 13.5.sp,
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy
                )
                Text(
                    text = "· ${info.officialWords} kata",
                    fontFamily = NunitoFontFamily,
                    fontSize = 12.sp,
                    color = SlateGray
                )
            }
            Text(
                text = "$percent%",
                fontFamily = NunitoFontFamily,
                fontSize = 13.sp,
                fontWeight = FontWeight.ExtraBold,
                color = info.accentColor
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(9.dp)
                .clip(RoundedCornerShape(6.dp))
                .background(LightSlate)
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(animatedProgress.coerceAtLeast(if (info.completedUnits > 0) 0.04f else 0f))
                    .fillMaxHeight()
                    .clip(RoundedCornerShape(6.dp))
                    .background(info.accentColor)
            )
        }
    }
}

@Composable
private fun ProfilePreferenceToggleRow(
    title: String,
    description: String,
    icon: ImageVector,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.weight(1f),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(LightSlate),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = OceanDeepNav,
                    modifier = Modifier.size(19.dp)
                )
            }
            Column(modifier = Modifier.padding(end = 8.dp)) {
                Text(
                    text = title,
                    fontFamily = NunitoFontFamily,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy
                )
                Text(
                    text = description,
                    fontFamily = NunitoFontFamily,
                    fontSize = 12.sp,
                    color = SlateGray,
                    lineHeight = 16.sp
                )
            }
        }

        Switch(
            checked = checked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = Color.White,
                checkedTrackColor = LeafGreen,
                uncheckedThumbColor = Color.White,
                uncheckedTrackColor = LockedNodeGray,
                uncheckedBorderColor = Color.Transparent
            )
        )
    }
}

@Composable
private fun AchievementCard(
    achievement: ProfileAchievement,
    modifier: Modifier = Modifier
) {
    val borderColor = if (achievement.unlocked) achievement.accentColor.copy(alpha = 0.55f) else BotanicalBorder
    val bgColor = if (achievement.unlocked) achievement.softBg.copy(alpha = 0.55f) else LightSlate.copy(alpha = 0.7f)

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = bgColor,
        border = BorderStroke(1.2.dp, borderColor),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(54.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(Color.White)
                    .border(1.dp, BotanicalBorder, RoundedCornerShape(14.dp))
                    .padding(6.dp),
                contentAlignment = Alignment.Center
            ) {
                if (achievement.artRes != null) {
                    Image(
                        painter = painterResource(achievement.artRes),
                        contentDescription = achievement.title,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier
                            .fillMaxSize()
                            .alpha(if (achievement.unlocked) 1f else 0.45f)
                    )
                } else if (achievement.icon != null) {
                    Icon(
                        imageVector = achievement.icon,
                        contentDescription = achievement.title,
                        tint = if (achievement.unlocked) achievement.accentColor else LockedNodeGray,
                        modifier = Modifier.size(30.dp)
                    )
                }
            }

            Text(
                text = achievement.title,
                fontFamily = NunitoFontFamily,
                fontSize = 13.5.sp,
                fontWeight = FontWeight.ExtraBold,
                color = if (achievement.unlocked) DeepNavy else SlateGray,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = achievement.subtitle,
                fontFamily = NunitoFontFamily,
                fontSize = 11.5.sp,
                color = SlateGray,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Surface(
                shape = RoundedCornerShape(8.dp),
                color = if (achievement.unlocked) LeafGreen else BotanicalSurface,
                border = if (achievement.unlocked) null else BorderStroke(1.dp, BotanicalBorder)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Icon(
                        imageVector = if (achievement.unlocked) Icons.Rounded.CheckCircle else Icons.Rounded.Lock,
                        contentDescription = null,
                        tint = if (achievement.unlocked) Color.White else SlateGray,
                        modifier = Modifier.size(12.dp)
                    )
                    Text(
                        text = achievement.progressText,
                        fontFamily = NunitoFontFamily,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (achievement.unlocked) Color.White else SlateGray
                    )
                }
            }
        }
    }
}

@Composable
private fun EditProfileDialog(
    currentName: String,
    currentAvatarIndex: Int,
    onDismiss: () -> Unit,
    onSave: (String, Int) -> Unit
) {
    var nameInput by remember { mutableStateOf(currentName) }
    var selectedAvatarIdx by remember { mutableIntStateOf(currentAvatarIndex) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = BotanicalSurface,
        shape = RoundedCornerShape(24.dp),
        title = {
            Text(
                text = "Ubah Profil Pelajar",
                fontFamily = NunitoFontFamily,
                fontSize = 19.sp,
                fontWeight = FontWeight.ExtraBold,
                color = OceanDeepNav
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                OutlinedTextField(
                    value = nameInput,
                    onValueChange = { if (it.length <= 28) nameInput = it },
                    label = { Text("Nama Pelajar", fontFamily = NunitoFontFamily) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = LeafGreen,
                        focusedLabelColor = ForestBanner,
                        cursorColor = LeafGreen
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Text(
                    text = "Pilih Avatar",
                    fontFamily = NunitoFontFamily,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = DeepNavy
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    PROFILE_AVATARS.forEachIndexed { idx, option ->
                        val isSelected = selectedAvatarIdx == idx
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1f)
                                .clip(RoundedCornerShape(14.dp))
                                .background(if (isSelected) LeafSoftBg else LightSlate)
                                .border(
                                    width = if (isSelected) 2.dp else 1.dp,
                                    color = if (isSelected) LeafGreen else BotanicalBorder,
                                    shape = RoundedCornerShape(14.dp)
                                )
                                .clickable { selectedAvatarIdx = idx }
                                .padding(5.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(option.drawableRes),
                                contentDescription = option.label,
                                contentScale = ContentScale.Fit,
                                modifier = Modifier.fillMaxSize()
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(nameInput, selectedAvatarIdx) },
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = LeafGreen)
            ) {
                Text(
                    text = "Simpan",
                    fontFamily = NunitoFontFamily,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(
                    text = "Batal",
                    fontFamily = NunitoFontFamily,
                    fontWeight = FontWeight.Bold,
                    color = SlateGray
                )
            }
        }
    )
}
