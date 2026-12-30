package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 43 - Stage 7: Permainan & Kebudayaan
 * Kosakata: 游戏 (yóuxì), 文化 (wénhuà)
 */

val bab43Stage7Part1Exercises = listOf(
    Exercise(
        id = "u43_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末偶尔玩一会儿游戏",
        targetPinyin = "Zhōumò ǒuěr wán yíhuìr yóuxì",
        targetTranslation = "Akhir pekan sesekali main game sebentar.",
        dialogueSpeakerText = "中国茶文化历史悠久",
        dialogueSpeakerPinyin = "Zhōngguó chá wénhuà lìshǐ yōujiǔ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("玩:wán", "游戏:yóuxì", "偶尔:ǒuěr", "一会儿:yíhuìr", "周末:Zhōumò"),
        correctAnswer = "周末,偶尔,玩,一会儿,游戏",
        audioToSpeak = "周末偶尔玩一会儿游戏。"
    ),
    Exercise(
        id = "u43_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "中国茶文化历史悠久",
        targetPinyin = "Zhōngguó chá wénhuà lìshǐ yōujiǔ",
        targetTranslation = "Budaya teh Tiongkok memiliki sejarah panjang.",
        dialogueSpeakerText = "周末偶尔玩一会儿游戏",
        dialogueSpeakerPinyin = "Zhōumò ǒuěr wán yíhuìr yóuxì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("历史:lìshǐ", "中国:Zhōngguó", "茶:chá", "悠久:yōujiǔ", "文化:wénhuà"),
        correctAnswer = "中国,茶,文化,历史,悠久",
        audioToSpeak = "中国茶文化历史悠久。"
    ),
    Exercise(
        id = "u43_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末偶尔玩一会儿游戏",
        targetPinyin = "Zhōumò ǒuěr wán yíhuìr yóuxì",
        targetTranslation = "Akhir pekan sesekali main game sebentar.",
        sentenceWithBlank = "____ 偶尔 玩 一会儿 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "游戏:yóuxì", "玩:wán", "偶尔:ǒuěr"),
        correctAnswer = "周末,游戏",
        audioToSpeak = "周末偶尔玩一会儿游戏。"
    ),
    Exercise(
        id = "u43_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "中国茶文化历史悠久",
        targetPinyin = "Zhōngguó chá wénhuà lìshǐ yōujiǔ",
        targetTranslation = "Budaya teh Tiongkok memiliki sejarah panjang.",
        sentenceWithBlank = "____ 茶 文化 历史 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("中国:Zhōngguó", "悠久:yōujiǔ", "历史:lìshǐ", "茶:chá"),
        correctAnswer = "中国,悠久",
        audioToSpeak = "中国茶文化历史悠久。"
    ),
    Exercise(
        id = "u43_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "游戏",
        targetPinyin = "yóuxì",
        targetTranslation = "permainan / game",
        correctAnswer = "permainan / game",
        audioToSpeak = "游戏",
        pictureOptions = listOf(
            PictureOption("u43_s7_p1_p1_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u43_s7_p1_p1_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u43_s7_p1_p1_1", "permainan / game", "", R.drawable.art_sport_soccer, true),
            PictureOption("u43_s7_p1_p1_2", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u43_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文化",
        targetPinyin = "wénhuà",
        targetTranslation = "kebudayaan",
        correctAnswer = "kebudayaan",
        audioToSpeak = "文化",
        pictureOptions = listOf(
            PictureOption("u43_s7_p1_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u43_s7_p1_p2_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u43_s7_p1_p2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u43_s7_p1_p2_1", "kebudayaan", "", R.drawable.art_cul_hongbao, true)
        )
    ),
    Exercise(
        id = "u43_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网站",
        targetPinyin = "wǎngzhàn",
        targetTranslation = "situs web",
        correctAnswer = "situs web",
        audioToSpeak = "网站",
        pictureOptions = listOf(
            PictureOption("u43_s7_p1_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u43_s7_p1_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u43_s7_p1_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u43_s7_p1_q3_pc1_opt4", "situs web", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u43_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电子书",
        targetPinyin = "diànzǐshū",
        targetTranslation = "buku elektronik",
        correctAnswer = "buku elektronik",
        audioToSpeak = "电子书",
        pictureOptions = listOf(
            PictureOption("u43_s7_p1_q3_pc2_opt3", "buku elektronik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u43_s7_p1_q3_pc2_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u43_s7_p1_q3_pc2_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u43_s7_p1_q3_pc2_opt1", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u43_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s7_p1_q3_1", "游戏", "yóuxì", "permainan / game"),
            MatchPairItem("u43_s7_p1_q3_2", "文化", "wénhuà", "kebudayaan"),
            MatchPairItem("u43_s7_p1_q3_3", "网站", "wǎngzhàn", "situs web"),
            MatchPairItem("u43_s7_p1_q3_4", "电子书", "diànzǐshū", "buku elektronik")
        )
    ),
    Exercise(
        id = "u43_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "permainan / game",
        sentenceWithBlank = "游戏 (________)",
        targetHanzi = "游戏",
        targetPinyin = "yóuxì",
        correctAnswer = "youxi",
        keyboardKeys = listOf("y", "o", "u", "x", "i", "a", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "游戏"
    ),
    Exercise(
        id = "u43_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebudayaan",
        sentenceWithBlank = "文化 (________)",
        targetHanzi = "文化",
        targetPinyin = "wénhuà",
        correctAnswer = "wenhua",
        keyboardKeys = listOf("w", "e", "n", "h", "u", "a", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "文化"
    ),
    Exercise(
        id = "u43_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 偶尔 玩 一会儿 游戏",
        targetPinyin = "Zhōumò ǒuěr wán yíhuìr yóuxì",
        targetTranslation = "Akhir pekan sesekali main game sebentar.",
        options = listOf(
            "Akhir pekan sesekali main game sebentar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan sesekali main game sebentar.",
        audioToSpeak = "周末偶尔玩一会儿游戏。"
    ),
    Exercise(
        id = "u43_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中国 茶 文化 历史 悠久",
        targetPinyin = "Zhōngguó chá wénhuà lìshǐ yōujiǔ",
        targetTranslation = "Budaya teh Tiongkok memiliki sejarah panjang.",
        options = listOf(
            "Budaya teh Tiongkok memiliki sejarah panjang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Budaya teh Tiongkok memiliki sejarah panjang.",
        audioToSpeak = "中国茶文化历史悠久。"
    ),
    Exercise(
        id = "u43_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 偶尔 玩 一会儿 游戏",
        targetPinyin = "Zhōumò ǒuěr wán yíhuìr yóuxì",
        targetTranslation = "Akhir pekan sesekali main game sebentar.",
        sentenceWithBlank = "Arti dari 「游戏」 adalah ________.",
        options = listOf("buku elektronik", "permainan", "situs web", "headphone"),
        correctAnswer = "permainan",
        audioToSpeak = "周末偶尔玩一会儿游戏。"
    ),
    Exercise(
        id = "u43_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan sesekali main game sebentar.",
        targetHanzi = "周末 偶尔 玩 一会儿 游戏",
        targetPinyin = "Zhōumò ǒuěr wán yíhuìr yóuxì",
        wordChips = listOf("玩:wán", "游戏:yóuxì", "偶尔:ǒuěr", "一会儿:yíhuìr", "周末:Zhōumò"),
        correctAnswer = "周末,偶尔,玩,一会儿,游戏",
        illustrationRes = 0,
        audioToSpeak = "周末偶尔玩一会儿游戏。"
    ),
    Exercise(
        id = "u43_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Budaya teh Tiongkok memiliki sejarah panjang.",
        targetHanzi = "中国 茶 文化 历史 悠久",
        targetPinyin = "Zhōngguó chá wénhuà lìshǐ yōujiǔ",
        wordChips = listOf("历史:lìshǐ", "中国:Zhōngguó", "茶:chá", "悠久:yōujiǔ", "文化:wénhuà"),
        correctAnswer = "中国,茶,文化,历史,悠久",
        audioToSpeak = "中国茶文化历史悠久。"
    )
)

val bab43Stage7Part2Exercises = listOf(
    Exercise(
        id = "u43_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "游戏",
        targetPinyin = "yóuxì",
        targetTranslation = "permainan / game",
        correctAnswer = "permainan / game",
        audioToSpeak = "游戏",
        pictureOptions = listOf(
            PictureOption("u43_s7_p2_p1_1", "permainan / game", "", R.drawable.art_sport_soccer, true),
            PictureOption("u43_s7_p2_p1_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u43_s7_p2_p1_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u43_s7_p2_p1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u43_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文化",
        targetPinyin = "wénhuà",
        targetTranslation = "kebudayaan",
        correctAnswer = "kebudayaan",
        audioToSpeak = "文化",
        pictureOptions = listOf(
            PictureOption("u43_s7_p2_p2_1", "kebudayaan", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u43_s7_p2_p2_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u43_s7_p2_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u43_s7_p2_p2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u43_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网站",
        targetPinyin = "wǎngzhàn",
        targetTranslation = "situs web",
        correctAnswer = "situs web",
        audioToSpeak = "网站",
        pictureOptions = listOf(
            PictureOption("u43_s7_p2_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u43_s7_p2_q3_pc1_opt1", "situs web", "", R.drawable.art_digi_internet, true),
            PictureOption("u43_s7_p2_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u43_s7_p2_q3_pc1_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u43_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电子书",
        targetPinyin = "diànzǐshū",
        targetTranslation = "buku elektronik",
        correctAnswer = "buku elektronik",
        audioToSpeak = "电子书",
        pictureOptions = listOf(
            PictureOption("u43_s7_p2_q3_pc2_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u43_s7_p2_q3_pc2_opt3", "buku elektronik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u43_s7_p2_q3_pc2_opt1", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u43_s7_p2_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u43_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u43_s7_p2_q3_1", "游戏", "yóuxì", "permainan / game"),
            MatchPairItem("u43_s7_p2_q3_2", "文化", "wénhuà", "kebudayaan"),
            MatchPairItem("u43_s7_p2_q3_3", "网站", "wǎngzhàn", "situs web"),
            MatchPairItem("u43_s7_p2_q3_4", "电子书", "diànzǐshū", "buku elektronik")
        )
    ),
    Exercise(
        id = "u43_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "permainan / game",
        sentenceWithBlank = "游戏 (________)",
        targetHanzi = "游戏",
        targetPinyin = "yóuxì",
        correctAnswer = "youxi",
        keyboardKeys = listOf("y", "o", "u", "x", "i", "a", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "游戏"
    ),
    Exercise(
        id = "u43_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebudayaan",
        sentenceWithBlank = "文化 (________)",
        targetHanzi = "文化",
        targetPinyin = "wénhuà",
        correctAnswer = "wenhua",
        keyboardKeys = listOf("w", "e", "n", "h", "u", "a", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "文化"
    ),
    Exercise(
        id = "u43_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "玩电子 游戏要 控制时间 千万别 影响正常 休息",
        targetPinyin = "Wándiànzǐ yóuxìyào kòngzhìshíjiān qiānwànbié yǐngxiǎngzhèngcháng xiūxi",
        targetTranslation = "Bermain game elektronik harus atur waktu jangan sampai mengganggu istirahat.",
        options = listOf(
            "Bermain game elektronik harus atur waktu jangan sampai mengganggu istirahat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bermain game elektronik harus atur waktu jangan sampai mengganggu istirahat.",
        audioToSpeak = "玩电子游戏要控制时间千万别影响正常休息。"
    ),
    Exercise(
        id = "u43_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "通过交流 美食和 音乐我们 更加欣赏 彼此的 文化",
        targetPinyin = "Tōngguòjiāoliú měishíhé yīnyuèwǒmen gèngjiāxīnshǎng bǐcǐde wénhuà",
        targetTranslation = "Melalui pertukaran kuliner dan musik kita makin mengapresiasi budaya masing-masing.",
        options = listOf(
            "Melalui pertukaran kuliner dan musik kita makin mengapresiasi budaya masing-masing.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Melalui pertukaran kuliner dan musik kita makin mengapresiasi budaya masing-masing.",
        audioToSpeak = "通过交流美食和音乐我们更加欣赏彼此的文化。"
    ),
    Exercise(
        id = "u43_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "玩电子 游戏要 控制时间 千万别 影响正常 休息",
        targetPinyin = "Wándiànzǐ yóuxìyào kòngzhìshíjiān qiānwànbié yǐngxiǎngzhèngcháng xiūxi",
        targetTranslation = "Bermain game elektronik harus atur waktu jangan sampai mengganggu istirahat.",
        sentenceWithBlank = "Arti dari 「游戏」 adalah ________.",
        options = listOf("situs web", "headphone", "permainan", "buku elektronik"),
        correctAnswer = "permainan",
        audioToSpeak = "玩电子游戏要控制时间千万别影响正常休息。"
    ),
    Exercise(
        id = "u43_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bermain game elektronik harus atur waktu jangan sampai mengganggu istirahat.",
        targetHanzi = "玩电子 游戏要 控制时间 千万别 影响正常 休息",
        targetPinyin = "Wándiànzǐ yóuxìyào kòngzhìshíjiān qiānwànbié yǐngxiǎngzhèngcháng xiūxi",
        wordChips = listOf("影响正常:yǐngxiǎngzhèngcháng", "控制时间:kòngzhìshíjiān", "玩电子:Wándiànzǐ", "游戏要:yóuxìyào", "休息:xiūxi", "千万别:qiānwànbié"),
        correctAnswer = "玩电子,游戏要,控制时间,千万别,影响正常,休息",
        illustrationRes = 0,
        audioToSpeak = "玩电子游戏要控制时间千万别影响正常休息。"
    ),
    Exercise(
        id = "u43_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Melalui pertukaran kuliner dan musik kita makin mengapresiasi budaya masing-masing.",
        targetHanzi = "通过交流 美食和 音乐我们 更加欣赏 彼此的 文化",
        targetPinyin = "Tōngguòjiāoliú měishíhé yīnyuèwǒmen gèngjiāxīnshǎng bǐcǐde wénhuà",
        wordChips = listOf("通过交流:Tōngguòjiāoliú", "更加欣赏:gèngjiāxīnshǎng", "彼此的:bǐcǐde", "文化:wénhuà", "音乐我们:yīnyuèwǒmen", "美食和:měishíhé"),
        correctAnswer = "通过交流,美食和,音乐我们,更加欣赏,彼此的,文化",
        audioToSpeak = "通过交流美食和音乐我们更加欣赏彼此的文化。"
    )
)
