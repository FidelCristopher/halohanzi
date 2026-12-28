package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 44 - Stage 7: Sapi & Memilih
 * Kosakata: 牛 (niú), 选 (xuǎn)
 */

val bab44Stage7Part1Exercises = listOf(
    Exercise(
        id = "u44_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牛",
        targetPinyin = "niú",
        targetTranslation = "sapi / lembu",
        correctAnswer = "sapi / lembu",
        audioToSpeak = "牛",
        pictureOptions = listOf(
            PictureOption("u44_s7_p1_p1_1", "sapi / lembu", "", R.drawable.art_work_clipboard, true),
            PictureOption("u44_s7_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u44_s7_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u44_s7_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u44_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "选",
        targetPinyin = "xuǎn",
        targetTranslation = "memilih",
        correctAnswer = "memilih",
        audioToSpeak = "选",
        pictureOptions = listOf(
            PictureOption("u44_s7_p1_p2_1", "memilih", "", R.drawable.art_food_noodles, true),
            PictureOption("u44_s7_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u44_s7_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u44_s7_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u44_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s7_p1_q3_1", "牛", "niú", "sapi / lembu"),
            MatchPairItem("u44_s7_p1_q3_2", "选", "xuǎn", "memilih"),
            MatchPairItem("u44_s7_p1_q3_3", "银行", "yínháng", "bank"),
            MatchPairItem("u44_s7_p1_q3_4", "银行卡", "yínhángkǎ", "kartu bank / debit")
        )
    ),
    Exercise(
        id = "u44_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sapi / lembu",
        sentenceWithBlank = "牛 (________)",
        targetHanzi = "牛",
        targetPinyin = "niú",
        correctAnswer = "niu",
        keyboardKeys = listOf("n", "i", "u", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "牛"
    ),
    Exercise(
        id = "u44_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memilih",
        sentenceWithBlank = "选 (________)",
        targetHanzi = "选",
        targetPinyin = "xuǎn",
        correctAnswer = "xuan",
        keyboardKeys = listOf("x", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "选"
    ),
    Exercise(
        id = "u44_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 店的 牛 肉面 很香",
        targetPinyin = "Zhèjiā diànde niú ròumiàn hěnxiāng",
        targetTranslation = "Mi daging sapi di kedai ini sangat harum.",
        options = listOf(
            "Mi daging sapi di kedai ini sangat harum.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mi daging sapi di kedai ini sangat harum.",
        audioToSpeak = "这家店的牛肉面很香。"
    ),
    Exercise(
        id = "u44_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你选 好要 买哪 件了 吗",
        targetPinyin = "Nǐxuǎn hǎoyào mǎinǎ jiànle ma",
        targetTranslation = "Sudah memilih mau beli baju yang mana?",
        options = listOf(
            "Sudah memilih mau beli baju yang mana?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sudah memilih mau beli baju yang mana?",
        audioToSpeak = "你选好要买哪件了吗。"
    ),
    Exercise(
        id = "u44_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这家 店的 牛 肉面 很香",
        targetPinyin = "Zhèjiā diànde niú ròumiàn hěnxiāng",
        targetTranslation = "Mi daging sapi di kedai ini sangat harum.",
        sentenceWithBlank = "Mi daging sapi di kedai ini sangat harum. (arti 牛 = ________)",
        options = listOf("sapi", "bank", "kartu bank", "kartu kredit"),
        correctAnswer = "sapi",
        audioToSpeak = "这家店的牛肉面很香。"
    ),
    Exercise(
        id = "u44_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mi daging sapi di kedai ini sangat harum.",
        targetHanzi = "这家 店的 牛 肉面 很香",
        targetPinyin = "Zhèjiā diànde niú ròumiàn hěnxiāng",
        wordChips = listOf("这家:Zhèjiā", "店的:diànde", "牛:niú", "肉面:ròumiàn", "很香:hěnxiāng"),
        correctAnswer = "这家,店的,牛,肉面,很香",
        illustrationRes = 0,
        audioToSpeak = "这家店的牛肉面很香。"
    ),
    Exercise(
        id = "u44_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sudah memilih mau beli baju yang mana?",
        targetHanzi = "你选 好要 买哪 件了 吗",
        targetPinyin = "Nǐxuǎn hǎoyào mǎinǎ jiànle ma",
        wordChips = listOf("你选:Nǐxuǎn", "好要:hǎoyào", "买哪:mǎinǎ", "件了:jiànle", "吗:ma"),
        correctAnswer = "你选,好要,买哪,件了,吗",
        audioToSpeak = "你选好要买哪件了吗。"
    )
)

val bab44Stage7Part2Exercises = listOf(
    Exercise(
        id = "u44_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牛",
        targetPinyin = "niú",
        targetTranslation = "sapi / lembu",
        correctAnswer = "sapi / lembu",
        audioToSpeak = "牛",
        pictureOptions = listOf(
            PictureOption("u44_s7_p2_p1_1", "sapi / lembu", "", R.drawable.art_tour_travel, true),
            PictureOption("u44_s7_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u44_s7_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u44_s7_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u44_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "选",
        targetPinyin = "xuǎn",
        targetTranslation = "memilih",
        correctAnswer = "memilih",
        audioToSpeak = "选",
        pictureOptions = listOf(
            PictureOption("u44_s7_p2_p2_1", "memilih", "", R.drawable.art_food_noodles, true),
            PictureOption("u44_s7_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u44_s7_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u44_s7_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u44_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u44_s7_p2_q3_1", "牛", "niú", "sapi / lembu"),
            MatchPairItem("u44_s7_p2_q3_2", "选", "xuǎn", "memilih"),
            MatchPairItem("u44_s7_p2_q3_3", "银行", "yínháng", "bank"),
            MatchPairItem("u44_s7_p2_q3_4", "银行卡", "yínhángkǎ", "kartu bank / debit")
        )
    ),
    Exercise(
        id = "u44_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sapi / lembu",
        sentenceWithBlank = "牛 (________)",
        targetHanzi = "牛",
        targetPinyin = "niú",
        correctAnswer = "niu",
        keyboardKeys = listOf("n", "i", "u", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "牛"
    ),
    Exercise(
        id = "u44_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memilih",
        sentenceWithBlank = "选 (________)",
        targetHanzi = "选",
        targetPinyin = "xuǎn",
        correctAnswer = "xuan",
        keyboardKeys = listOf("x", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "选"
    ),
    Exercise(
        id = "u44_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "菜单上 菜品太丰富 了我真 不知道 该选 哪道好",
        targetPinyin = "Càidānshàng càipǐntàifēngfù lewǒzhēn bùzhīdào gāixuǎn nǎdàohǎo",
        targetTranslation = "Pilihan menu sangat beragam, saya sampai bingung harus memilih hidangan mana.",
        options = listOf(
            "Pilihan menu sangat beragam, saya sampai bingung harus memilih hidangan mana.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pilihan menu sangat beragam, saya sampai bingung harus memilih hidangan mana.",
        audioToSpeak = "菜单上菜品太丰富了我真不知道该选哪道好。"
    ),
    Exercise(
        id = "u44_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "牧场里的 奶牛 每天在 阳光下 悠闲地 吃着青草",
        targetPinyin = "Mùchǎnglǐde nǎiniú měitiānzài yángguāngxià yōuxiánde chīzheqīngcǎo",
        targetTranslation = "Sapi perah di peternakan setiap hari makan rumput hijau santai di bawah matahari.",
        options = listOf(
            "Sapi perah di peternakan setiap hari makan rumput hijau santai di bawah matahari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sapi perah di peternakan setiap hari makan rumput hijau santai di bawah matahari.",
        audioToSpeak = "牧场里的奶牛每天在阳光下悠闲地吃着青草。"
    ),
    Exercise(
        id = "u44_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "菜单上 菜品太丰富 了我真 不知道 该选 哪道好",
        targetPinyin = "Càidānshàng càipǐntàifēngfù lewǒzhēn bùzhīdào gāixuǎn nǎdàohǎo",
        targetTranslation = "Pilihan menu sangat beragam, saya sampai bingung harus memilih hidangan mana.",
        sentenceWithBlank = "Pilihan menu sangat beragam, saya sampai bingung harus memilih hidangan mana. (arti 牛 = ________)",
        options = listOf("sapi", "bank", "kartu bank", "kartu kredit"),
        correctAnswer = "sapi",
        audioToSpeak = "菜单上菜品太丰富了我真不知道该选哪道好。"
    ),
    Exercise(
        id = "u44_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pilihan menu sangat beragam, saya sampai bingung harus memilih hidangan mana.",
        targetHanzi = "菜单上 菜品太丰富 了我真 不知道 该选 哪道好",
        targetPinyin = "Càidānshàng càipǐntàifēngfù lewǒzhēn bùzhīdào gāixuǎn nǎdàohǎo",
        wordChips = listOf("菜单上:Càidānshàng", "菜品太丰富:càipǐntàifēngfù", "了我真:lewǒzhēn", "不知道:bùzhīdào", "该选:gāixuǎn", "哪道好:nǎdàohǎo"),
        correctAnswer = "菜单上,菜品太丰富,了我真,不知道,该选,哪道好",
        illustrationRes = 0,
        audioToSpeak = "菜单上菜品太丰富了我真不知道该选哪道好。"
    ),
    Exercise(
        id = "u44_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sapi perah di peternakan setiap hari makan rumput hijau santai di bawah matahari.",
        targetHanzi = "牧场里的 奶牛 每天在 阳光下 悠闲地 吃着青草",
        targetPinyin = "Mùchǎnglǐde nǎiniú měitiānzài yángguāngxià yōuxiánde chīzheqīngcǎo",
        wordChips = listOf("牧场里的:Mùchǎnglǐde", "奶牛:nǎiniú", "每天在:měitiānzài", "阳光下:yángguāngxià", "悠闲地:yōuxiánde", "吃着青草:chīzheqīngcǎo"),
        correctAnswer = "牧场里的,奶牛,每天在,阳光下,悠闲地,吃着青草",
        audioToSpeak = "牧场里的奶牛每天在阳光下悠闲地吃着青草。"
    )
)
