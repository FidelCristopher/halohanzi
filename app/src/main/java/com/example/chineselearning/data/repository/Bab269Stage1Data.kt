package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 269 - Stage 1: Saat Ini, Sepanjang Tahun & Berlanjut
 * Kosakata: 当今 (dāngjīn), 常年 (chángnián), 延续 (yánxù)
 */

val bab269Stage1Part1Exercises = listOf(
    Exercise(
        id = "u269_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "当今社会终身学习变得越来越重要",
        targetPinyin = "Dāngjīn shèhuì zhōngshēn xuéxí biànde yuèláiyuè zhòngyào",
        targetTranslation = "Di masyarakat masa kini, belajar sepanjang hayat makin penting.",
        dialogueSpeakerText = "这座海滨城市常年气候温暖如春",
        dialogueSpeakerPinyin = "Zhèzuò hǎibīn chéngshì chángnián qìhòu wēnnuǎn rúchūn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("变得:biànde", "当今:Dāngjīn", "终身:zhōngshēn", "越来越:yuèláiyuè", "重要:zhòngyào", "学习:xuéxí", "社会:shèhuì"),
        correctAnswer = "当今,社会,终身,学习,变得,越来越,重要",
        audioToSpeak = "当今社会终身学习变得越来越重要。"
    ),
    Exercise(
        id = "u269_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座海滨城市常年气候温暖如春",
        targetPinyin = "Zhèzuò hǎibīn chéngshì chángnián qìhòu wēnnuǎn rúchūn",
        targetTranslation = "Kota pesisir ini sepanjang tahun iklimnya hangat seperti musim semi.",
        dialogueSpeakerText = "当今社会终身学习变得越来越重要",
        dialogueSpeakerPinyin = "Dāngjīn shèhuì zhōngshēn xuéxí biànde yuèláiyuè zhòngyào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("常年:chángnián", "这座:Zhèzuò", "气候:qìhòu", "城市:chéngshì", "温暖:wēnnuǎn", "海滨:hǎibīn", "如春:rúchūn"),
        correctAnswer = "这座,海滨,城市,常年,气候,温暖,如春",
        audioToSpeak = "这座海滨城市常年气候温暖如春。"
    ),
    Exercise(
        id = "u269_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "当今社会终身学习变得越来越重要",
        targetPinyin = "Dāngjīn shèhuì zhōngshēn xuéxí biànde yuèláiyuè zhòngyào",
        targetTranslation = "Di masyarakat masa kini, belajar sepanjang hayat makin penting.",
        sentenceWithBlank = "____ 社会 终身 学习 变得 越来越 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("当今:Dāngjīn", "重要:zhòngyào", "变得:biànde", "终身:zhōngshēn"),
        correctAnswer = "当今,重要",
        audioToSpeak = "当今社会终身学习变得越来越重要。"
    ),
    Exercise(
        id = "u269_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座海滨城市常年气候温暖如春",
        targetPinyin = "Zhèzuò hǎibīn chéngshì chángnián qìhòu wēnnuǎn rúchūn",
        targetTranslation = "Kota pesisir ini sepanjang tahun iklimnya hangat seperti musim semi.",
        sentenceWithBlank = "____ 海滨 城市 常年 气候 温暖 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这座:Zhèzuò", "如春:rúchūn", "常年:chángnián", "气候:qìhòu"),
        correctAnswer = "这座,如春",
        audioToSpeak = "这座海滨城市常年气候温暖如春。"
    ),
    Exercise(
        id = "u269_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当今",
        targetPinyin = "dāngjīn",
        targetTranslation = "masa kini / zaman sekarang",
        correctAnswer = "masa kini / zaman sekarang",
        audioToSpeak = "当今",
        pictureOptions = listOf(
            PictureOption("u269_s1_p1_p1_1", "masa kini / zaman sekarang", "", R.drawable.art_time_clock, true),
            PictureOption("u269_s1_p1_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u269_s1_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u269_s1_p1_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u269_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常年",
        targetPinyin = "chángnián",
        targetTranslation = "sepanjang tahun",
        correctAnswer = "sepanjang tahun",
        audioToSpeak = "常年",
        pictureOptions = listOf(
            PictureOption("u269_s1_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u269_s1_p1_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u269_s1_p1_p2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u269_s1_p1_p2_1", "sepanjang tahun", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u269_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "延续",
        targetPinyin = "yánxù",
        targetTranslation = "berlanjut / meneruskan",
        correctAnswer = "berlanjut / meneruskan",
        audioToSpeak = "延续",
        pictureOptions = listOf(
            PictureOption("u269_s1_p1_q3_pc1_opt4", "berlanjut / meneruskan", "", R.drawable.art_edu_study, true),
            PictureOption("u269_s1_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u269_s1_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u269_s1_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u269_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顿时",
        targetPinyin = "dùnshí",
        targetTranslation = "seketika / langsung",
        correctAnswer = "seketika / langsung",
        audioToSpeak = "顿时",
        pictureOptions = listOf(
            PictureOption("u269_s1_p1_q3_pc2_opt4", "seketika / langsung", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u269_s1_p1_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u269_s1_p1_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u269_s1_p1_q3_pc2_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u269_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u269_s1_p1_q3_1", "当今", "dāngjīn", "masa kini / zaman sekarang"),
            MatchPairItem("u269_s1_p1_q3_2", "常年", "chángnián", "sepanjang tahun"),
            MatchPairItem("u269_s1_p1_q3_3", "延续", "yánxù", "berlanjut / meneruskan"),
            MatchPairItem("u269_s1_p1_q3_4", "顿时", "dùnshí", "seketika / langsung")
        )
    ),
    Exercise(
        id = "u269_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masa kini / zaman sekarang",
        sentenceWithBlank = "当今 (________)",
        targetHanzi = "当今",
        targetPinyin = "dāngjīn",
        correctAnswer = "dangjin",
        keyboardKeys = listOf("d", "a", "n", "g", "j", "i", "e", "o", "u", "b", "h", "l"),
        audioToSpeak = "当今"
    ),
    Exercise(
        id = "u269_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepanjang tahun",
        sentenceWithBlank = "常年 (________)",
        targetHanzi = "常年",
        targetPinyin = "chángnián",
        correctAnswer = "changnian",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "i", "e", "o", "u", "b", "d", "j"),
        audioToSpeak = "常年"
    ),
    Exercise(
        id = "u269_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "当今 社会 终身 学习 变得 越来越 重要",
        targetPinyin = "Dāngjīn shèhuì zhōngshēn xuéxí biànde yuèláiyuè zhòngyào",
        targetTranslation = "Di masyarakat masa kini, belajar sepanjang hayat makin penting.",
        options = listOf(
            "Di masyarakat masa kini, belajar sepanjang hayat makin penting.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di masyarakat masa kini, belajar sepanjang hayat makin penting.",
        audioToSpeak = "当今社会终身学习变得越来越重要。"
    ),
    Exercise(
        id = "u269_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 海滨 城市 常年 气候 温暖 如春",
        targetPinyin = "Zhèzuò hǎibīn chéngshì chángnián qìhòu wēnnuǎn rúchūn",
        targetTranslation = "Kota pesisir ini sepanjang tahun iklimnya hangat seperti musim semi.",
        options = listOf(
            "Kota pesisir ini sepanjang tahun iklimnya hangat seperti musim semi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kota pesisir ini sepanjang tahun iklimnya hangat seperti musim semi.",
        audioToSpeak = "这座海滨城市常年气候温暖如春。"
    ),
    Exercise(
        id = "u269_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "当今 社会 终身 学习 变得 越来越 重要",
        targetPinyin = "Dāngjīn shèhuì zhōngshēn xuéxí biànde yuèláiyuè zhòngyào",
        targetTranslation = "Di masyarakat masa kini, belajar sepanjang hayat makin penting.",
        sentenceWithBlank = "Di masyarakat ________, belajar sepanjang hayat makin penting.",
        options = listOf("seketika", "berlanjut", "masa kini", "sepanjang tahun"),
        correctAnswer = "masa kini",
        audioToSpeak = "当今社会终身学习变得越来越重要。"
    ),
    Exercise(
        id = "u269_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di masyarakat masa kini, belajar sepanjang hayat makin penting.",
        targetHanzi = "当今 社会 终身 学习 变得 越来越 重要",
        targetPinyin = "Dāngjīn shèhuì zhōngshēn xuéxí biànde yuèláiyuè zhòngyào",
        wordChips = listOf("变得:biànde", "当今:Dāngjīn", "终身:zhōngshēn", "越来越:yuèláiyuè", "重要:zhòngyào", "学习:xuéxí", "社会:shèhuì"),
        correctAnswer = "当今,社会,终身,学习,变得,越来越,重要",
        illustrationRes = 0,
        audioToSpeak = "当今社会终身学习变得越来越重要。"
    ),
    Exercise(
        id = "u269_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kota pesisir ini sepanjang tahun iklimnya hangat seperti musim semi.",
        targetHanzi = "这座 海滨 城市 常年 气候 温暖 如春",
        targetPinyin = "Zhèzuò hǎibīn chéngshì chángnián qìhòu wēnnuǎn rúchūn",
        wordChips = listOf("常年:chángnián", "这座:Zhèzuò", "气候:qìhòu", "城市:chéngshì", "温暖:wēnnuǎn", "海滨:hǎibīn", "如春:rúchūn"),
        correctAnswer = "这座,海滨,城市,常年,气候,温暖,如春",
        audioToSpeak = "这座海滨城市常年气候温暖如春。"
    )
)

val bab269Stage1Part2Exercises = listOf(
    Exercise(
        id = "u269_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常年",
        targetPinyin = "chángnián",
        targetTranslation = "sepanjang tahun",
        correctAnswer = "sepanjang tahun",
        audioToSpeak = "常年",
        pictureOptions = listOf(
            PictureOption("u269_s1_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u269_s1_p2_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u269_s1_p2_p1_1", "sepanjang tahun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u269_s1_p2_p1_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u269_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "延续",
        targetPinyin = "yánxù",
        targetTranslation = "berlanjut / meneruskan",
        correctAnswer = "berlanjut / meneruskan",
        audioToSpeak = "延续",
        pictureOptions = listOf(
            PictureOption("u269_s1_p2_p2_1", "berlanjut / meneruskan", "", R.drawable.art_edu_study, true),
            PictureOption("u269_s1_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u269_s1_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u269_s1_p2_p2_2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u269_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当今",
        targetPinyin = "dāngjīn",
        targetTranslation = "masa kini / zaman sekarang",
        correctAnswer = "masa kini / zaman sekarang",
        audioToSpeak = "当今",
        pictureOptions = listOf(
            PictureOption("u269_s1_p2_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u269_s1_p2_q3_pc1_opt2", "masa kini / zaman sekarang", "", R.drawable.art_time_clock, true),
            PictureOption("u269_s1_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u269_s1_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u269_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顿时",
        targetPinyin = "dùnshí",
        targetTranslation = "seketika / langsung",
        correctAnswer = "seketika / langsung",
        audioToSpeak = "顿时",
        pictureOptions = listOf(
            PictureOption("u269_s1_p2_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u269_s1_p2_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u269_s1_p2_q3_pc2_opt2", "seketika / langsung", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u269_s1_p2_q3_pc2_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u269_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u269_s1_p2_q3_1", "常年", "chángnián", "sepanjang tahun"),
            MatchPairItem("u269_s1_p2_q3_2", "延续", "yánxù", "berlanjut / meneruskan"),
            MatchPairItem("u269_s1_p2_q3_3", "当今", "dāngjīn", "masa kini / zaman sekarang"),
            MatchPairItem("u269_s1_p2_q3_4", "顿时", "dùnshí", "seketika / langsung")
        )
    ),
    Exercise(
        id = "u269_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepanjang tahun",
        sentenceWithBlank = "常年 (________)",
        targetHanzi = "常年",
        targetPinyin = "chángnián",
        correctAnswer = "changnian",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "i", "e", "o", "u", "b", "d", "j"),
        audioToSpeak = "常年"
    ),
    Exercise(
        id = "u269_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlanjut / meneruskan",
        sentenceWithBlank = "延续 (________)",
        targetHanzi = "延续",
        targetPinyin = "yánxù",
        correctAnswer = "yanxu",
        keyboardKeys = listOf("y", "a", "n", "x", "u", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "延续"
    ),
    Exercise(
        id = "u269_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春节 贴 春联 的 习俗 已经 延续 上千年",
        targetPinyin = "Chūnjié tiē chūnlián de xísú yǐjīng yánxù shàngqiānnián",
        targetTranslation = "Tradisi menempel sajak Imlek sudah berlanjut ribuan tahun.",
        options = listOf(
            "Tradisi menempel sajak Imlek sudah berlanjut ribuan tahun.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tradisi menempel sajak Imlek sudah berlanjut ribuan tahun.",
        audioToSpeak = "春节贴春联的习俗已经延续上千年。"
    ),
    Exercise(
        id = "u269_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "好天气 预计 将 延续 到 本周 日",
        targetPinyin = "Hǎotiānqì yùjì jiāng yánxù dào běnzhōu rì",
        targetTranslation = "Cuaca cerah diperkirakan akan berlanjut hingga hari Minggu ini.",
        options = listOf(
            "Cuaca cerah diperkirakan akan berlanjut hingga hari Minggu ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cuaca cerah diperkirakan akan berlanjut hingga hari Minggu ini.",
        audioToSpeak = "好天气预计将延续到本周日。"
    ),
    Exercise(
        id = "u269_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "春节 贴 春联 的 习俗 已经 延续 上千年",
        targetPinyin = "Chūnjié tiē chūnlián de xísú yǐjīng yánxù shàngqiānnián",
        targetTranslation = "Tradisi menempel sajak Imlek sudah berlanjut ribuan tahun.",
        sentenceWithBlank = "Arti dari 「常年」 adalah ________.",
        options = listOf("seketika", "masa kini", "berlanjut", "sepanjang tahun"),
        correctAnswer = "sepanjang tahun",
        audioToSpeak = "春节贴春联的习俗已经延续上千年。"
    ),
    Exercise(
        id = "u269_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tradisi menempel sajak Imlek sudah berlanjut ribuan tahun.",
        targetHanzi = "春节 贴 春联 的 习俗 已经 延续 上千年",
        targetPinyin = "Chūnjié tiē chūnlián de xísú yǐjīng yánxù shàngqiānnián",
        wordChips = listOf("贴:tiē", "延续:yánxù", "上千年:shàngqiānnián", "春节:Chūnjié", "的:de", "春联:chūnlián", "已经:yǐjīng", "习俗:xísú"),
        correctAnswer = "春节,贴,春联,的,习俗,已经,延续,上千年",
        illustrationRes = 0,
        audioToSpeak = "春节贴春联的习俗已经延续上千年。"
    ),
    Exercise(
        id = "u269_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Cuaca cerah diperkirakan akan berlanjut hingga hari Minggu ini.",
        targetHanzi = "好天气 预计 将 延续 到 本周 日",
        targetPinyin = "Hǎotiānqì yùjì jiāng yánxù dào běnzhōu rì",
        wordChips = listOf("本周:běnzhōu", "日:rì", "将:jiāng", "延续:yánxù", "预计:yùjì", "好天气:Hǎotiānqì", "到:dào"),
        correctAnswer = "好天气,预计,将,延续,到,本周,日",
        audioToSpeak = "好天气预计将延续到本周日。"
    )
)
