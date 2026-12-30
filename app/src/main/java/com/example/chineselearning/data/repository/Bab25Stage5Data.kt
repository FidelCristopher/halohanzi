package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 25 - Stage 5: Berenang
 * Kosakata: 游 (yóu), 游泳 (yóuyǒng)
 */

val bab25Stage5Part1Exercises = listOf(
    Exercise(
        id = "u25_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "夏天游一会儿很凉快",
        targetPinyin = "Xiàtiān yóu yíhuìr hěn liángkuai",
        targetTranslation = "Musim panas berenang sebentar sangat segar.",
        dialogueSpeakerText = "我每周去游泳两次",
        dialogueSpeakerPinyin = "Wǒ měizhōu qù yóuyǒng liǎngcì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一会儿:yíhuìr", "凉快:liángkuai", "游:yóu", "夏天:Xiàtiān", "很:hěn"),
        correctAnswer = "夏天,游,一会儿,很,凉快",
        audioToSpeak = "夏天游一会儿很凉快。"
    ),
    Exercise(
        id = "u25_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我每周去游泳两次",
        targetPinyin = "Wǒ měizhōu qù yóuyǒng liǎngcì",
        targetTranslation = "Saya berenang dua kali setiap minggu.",
        dialogueSpeakerText = "夏天游一会儿很凉快",
        dialogueSpeakerPinyin = "Xiàtiān yóu yíhuìr hěn liángkuai",
        dialogueBlankIsFirst = false,
        wordChips = listOf("两次:liǎngcì", "去:qù", "每周:měizhōu", "我:Wǒ", "游泳:yóuyǒng"),
        correctAnswer = "我,每周,去,游泳,两次",
        audioToSpeak = "我每周去游泳两次。"
    ),
    Exercise(
        id = "u25_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "夏天游一会儿很凉快",
        targetPinyin = "Xiàtiān yóu yíhuìr hěn liángkuai",
        targetTranslation = "Musim panas berenang sebentar sangat segar.",
        sentenceWithBlank = "____ 游 一会儿 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("夏天:Xiàtiān", "凉快:liángkuai", "一会儿:yíhuìr", "游:yóu"),
        correctAnswer = "夏天,凉快",
        audioToSpeak = "夏天游一会儿很凉快。"
    ),
    Exercise(
        id = "u25_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我每周去游泳两次",
        targetPinyin = "Wǒ měizhōu qù yóuyǒng liǎngcì",
        targetTranslation = "Saya berenang dua kali setiap minggu.",
        sentenceWithBlank = "____ 每周 去 游泳 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "两次:liǎngcì", "去:qù", "每周:měizhōu"),
        correctAnswer = "我,两次",
        audioToSpeak = "我每周去游泳两次。"
    ),
    Exercise(
        id = "u25_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "游",
        targetPinyin = "yóu",
        targetTranslation = "berenang (singkat)",
        correctAnswer = "berenang (singkat)",
        audioToSpeak = "游",
        pictureOptions = listOf(
            PictureOption("u25_s5_p1_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u25_s5_p1_p1_1", "berenang (singkat)", "", R.drawable.art_sport_swim, true),
            PictureOption("u25_s5_p1_p1_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u25_s5_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u25_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "游泳",
        targetPinyin = "yóuyǒng",
        targetTranslation = "berenang",
        correctAnswer = "berenang",
        audioToSpeak = "游泳",
        pictureOptions = listOf(
            PictureOption("u25_s5_p1_p2_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u25_s5_p1_p2_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u25_s5_p1_p2_1", "berenang", "", R.drawable.art_sport_swim, true),
            PictureOption("u25_s5_p1_p2_3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u25_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动",
        targetPinyin = "yùndòng",
        targetTranslation = "olahraga",
        correctAnswer = "olahraga",
        audioToSpeak = "运动",
        pictureOptions = listOf(
            PictureOption("u25_s5_p1_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u25_s5_p1_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u25_s5_p1_q3_pc1_opt2", "olahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u25_s5_p1_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u25_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跑",
        targetPinyin = "pǎo",
        targetTranslation = "berlari",
        correctAnswer = "berlari",
        audioToSpeak = "跑",
        pictureOptions = listOf(
            PictureOption("u25_s5_p1_q3_pc2_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u25_s5_p1_q3_pc2_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u25_s5_p1_q3_pc2_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u25_s5_p1_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, true)
        )
    ),
    Exercise(
        id = "u25_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u25_s5_p1_q3_1", "游", "yóu", "berenang (singkat)"),
            MatchPairItem("u25_s5_p1_q3_2", "游泳", "yóuyǒng", "berenang"),
            MatchPairItem("u25_s5_p1_q3_3", "运动", "yùndòng", "olahraga"),
            MatchPairItem("u25_s5_p1_q3_4", "跑", "pǎo", "berlari")
        )
    ),
    Exercise(
        id = "u25_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berenang (singkat)",
        sentenceWithBlank = "游 (________)",
        targetHanzi = "游",
        targetPinyin = "yóu",
        correctAnswer = "you",
        keyboardKeys = listOf("y", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "游"
    ),
    Exercise(
        id = "u25_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berenang",
        sentenceWithBlank = "游泳 (________)",
        targetHanzi = "游泳",
        targetPinyin = "yóuyǒng",
        correctAnswer = "youyong",
        keyboardKeys = listOf("y", "o", "u", "n", "g", "a", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "游泳"
    ),
    Exercise(
        id = "u25_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 游 一会儿 很 凉快",
        targetPinyin = "Xiàtiān yóu yíhuìr hěn liángkuai",
        targetTranslation = "Musim panas berenang sebentar sangat segar.",
        options = listOf(
            "Musim panas berenang sebentar sangat segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim panas berenang sebentar sangat segar.",
        audioToSpeak = "夏天游一会儿很凉快。"
    ),
    Exercise(
        id = "u25_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 每周 去 游泳 两次",
        targetPinyin = "Wǒ měizhōu qù yóuyǒng liǎngcì",
        targetTranslation = "Saya berenang dua kali setiap minggu.",
        options = listOf(
            "Saya berenang dua kali setiap minggu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya berenang dua kali setiap minggu.",
        audioToSpeak = "我每周去游泳两次。"
    ),
    Exercise(
        id = "u25_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "夏天 游 一会儿 很 凉快",
        targetPinyin = "Xiàtiān yóu yíhuìr hěn liángkuai",
        targetTranslation = "Musim panas berenang sebentar sangat segar.",
        sentenceWithBlank = "Musim panas ________ sebentar sangat segar.",
        options = listOf("berlari", "lari pagi", "berenang (singkat)", "olahraga"),
        correctAnswer = "berenang (singkat)",
        audioToSpeak = "夏天游一会儿很凉快。"
    ),
    Exercise(
        id = "u25_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim panas berenang sebentar sangat segar.",
        targetHanzi = "夏天 游 一会儿 很 凉快",
        targetPinyin = "Xiàtiān yóu yíhuìr hěn liángkuai",
        wordChips = listOf("一会儿:yíhuìr", "凉快:liángkuai", "游:yóu", "夏天:Xiàtiān", "很:hěn"),
        correctAnswer = "夏天,游,一会儿,很,凉快",
        illustrationRes = 0,
        audioToSpeak = "夏天游一会儿很凉快。"
    ),
    Exercise(
        id = "u25_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya berenang dua kali setiap minggu.",
        targetHanzi = "我 每周 去 游泳 两次",
        targetPinyin = "Wǒ měizhōu qù yóuyǒng liǎngcì",
        wordChips = listOf("两次:liǎngcì", "去:qù", "每周:měizhōu", "我:Wǒ", "游泳:yóuyǒng"),
        correctAnswer = "我,每周,去,游泳,两次",
        audioToSpeak = "我每周去游泳两次。"
    )
)

val bab25Stage5Part2Exercises = listOf(
    Exercise(
        id = "u25_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "游",
        targetPinyin = "yóu",
        targetTranslation = "berenang (singkat)",
        correctAnswer = "berenang (singkat)",
        audioToSpeak = "游",
        pictureOptions = listOf(
            PictureOption("u25_s5_p2_p1_1", "berenang (singkat)", "", R.drawable.art_sport_swim, true),
            PictureOption("u25_s5_p2_p1_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u25_s5_p2_p1_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u25_s5_p2_p1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u25_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "游泳",
        targetPinyin = "yóuyǒng",
        targetTranslation = "berenang",
        correctAnswer = "berenang",
        audioToSpeak = "游泳",
        pictureOptions = listOf(
            PictureOption("u25_s5_p2_p2_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u25_s5_p2_p2_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u25_s5_p2_p2_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u25_s5_p2_p2_1", "berenang", "", R.drawable.art_sport_swim, true)
        )
    ),
    Exercise(
        id = "u25_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动",
        targetPinyin = "yùndòng",
        targetTranslation = "olahraga",
        correctAnswer = "olahraga",
        audioToSpeak = "运动",
        pictureOptions = listOf(
            PictureOption("u25_s5_p2_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u25_s5_p2_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u25_s5_p2_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u25_s5_p2_q3_pc1_opt4", "olahraga", "", R.drawable.art_sport_fitness, true)
        )
    ),
    Exercise(
        id = "u25_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跑",
        targetPinyin = "pǎo",
        targetTranslation = "berlari",
        correctAnswer = "berlari",
        audioToSpeak = "跑",
        pictureOptions = listOf(
            PictureOption("u25_s5_p2_q3_pc2_opt3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u25_s5_p2_q3_pc2_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u25_s5_p2_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u25_s5_p2_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, true)
        )
    ),
    Exercise(
        id = "u25_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u25_s5_p2_q3_1", "游", "yóu", "berenang (singkat)"),
            MatchPairItem("u25_s5_p2_q3_2", "游泳", "yóuyǒng", "berenang"),
            MatchPairItem("u25_s5_p2_q3_3", "运动", "yùndòng", "olahraga"),
            MatchPairItem("u25_s5_p2_q3_4", "跑", "pǎo", "berlari")
        )
    ),
    Exercise(
        id = "u25_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berenang (singkat)",
        sentenceWithBlank = "游 (________)",
        targetHanzi = "游",
        targetPinyin = "yóu",
        correctAnswer = "you",
        keyboardKeys = listOf("y", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "游"
    ),
    Exercise(
        id = "u25_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berenang",
        sentenceWithBlank = "游泳 (________)",
        targetHanzi = "游泳",
        targetPinyin = "yóuyǒng",
        correctAnswer = "youyong",
        keyboardKeys = listOf("y", "o", "u", "n", "g", "a", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "游泳"
    ),
    Exercise(
        id = "u25_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小鱼在 清澈的 池水里 自由 地游 着",
        targetPinyin = "Xiǎoyúzài qīngchède chíshuǐlǐ zìyóu deyóu zhe",
        targetTranslation = "Ikan kecil berenang bebas di air kolam yang jernih.",
        options = listOf(
            "Ikan kecil berenang bebas di air kolam yang jernih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ikan kecil berenang bebas di air kolam yang jernih.",
        audioToSpeak = "小鱼在清澈的池水里自由地游着。"
    ),
    Exercise(
        id = "u25_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我从小 就学会 游泳了 特别 喜欢 玩水",
        targetPinyin = "Wǒcóngxiǎo jiùxuéhuì yóuyǒngle tèbié xǐhuan wánshuǐ",
        targetTranslation = "Sejak kecil saya sudah bisa berenang dan sangat suka air.",
        options = listOf(
            "Sejak kecil saya sudah bisa berenang dan sangat suka air.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sejak kecil saya sudah bisa berenang dan sangat suka air.",
        audioToSpeak = "我从小就学会游泳了特别喜欢玩水。"
    ),
    Exercise(
        id = "u25_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "小鱼在 清澈的 池水里 自由 地游 着",
        targetPinyin = "Xiǎoyúzài qīngchède chíshuǐlǐ zìyóu deyóu zhe",
        targetTranslation = "Ikan kecil berenang bebas di air kolam yang jernih.",
        sentenceWithBlank = "Ikan kecil ________ bebas di air kolam yang jernih.",
        options = listOf("lari pagi", "olahraga", "berenang (singkat)", "berlari"),
        correctAnswer = "berenang (singkat)",
        audioToSpeak = "小鱼在清澈的池水里自由地游着。"
    ),
    Exercise(
        id = "u25_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ikan kecil berenang bebas di air kolam yang jernih.",
        targetHanzi = "小鱼在 清澈的 池水里 自由 地游 着",
        targetPinyin = "Xiǎoyúzài qīngchède chíshuǐlǐ zìyóu deyóu zhe",
        wordChips = listOf("着:zhe", "自由:zìyóu", "池水里:chíshuǐlǐ", "小鱼在:Xiǎoyúzài", "清澈的:qīngchède", "地游:deyóu"),
        correctAnswer = "小鱼在,清澈的,池水里,自由,地游,着",
        illustrationRes = 0,
        audioToSpeak = "小鱼在清澈的池水里自由地游着。"
    ),
    Exercise(
        id = "u25_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sejak kecil saya sudah bisa berenang dan sangat suka air.",
        targetHanzi = "我从小 就学会 游泳了 特别 喜欢 玩水",
        targetPinyin = "Wǒcóngxiǎo jiùxuéhuì yóuyǒngle tèbié xǐhuan wánshuǐ",
        wordChips = listOf("喜欢:xǐhuan", "特别:tèbié", "游泳了:yóuyǒngle", "我从小:Wǒcóngxiǎo", "就学会:jiùxuéhuì", "玩水:wánshuǐ"),
        correctAnswer = "我从小,就学会,游泳了,特别,喜欢,玩水",
        audioToSpeak = "我从小就学会游泳了特别喜欢玩水。"
    )
)
