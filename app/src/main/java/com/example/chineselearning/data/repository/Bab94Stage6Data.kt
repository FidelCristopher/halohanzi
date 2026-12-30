package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab94Stage6Part1Exercises = listOf(
    Exercise(
        id = "u94_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小心别玩火！",
        targetPinyin = "Xiǎoxīn bié wán huǒ!",
        targetTranslation = "Hati-hati jangan bermain api!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("玩:wán", "火！:huǒ!", "小心:Xiǎoxīn", "别:bié"),
        correctAnswer = "小心,别,玩,火！",
        audioToSpeak = "小心别玩火！"
    ),
    Exercise(
        id = "u94_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "厨房里有很多烟。",
        targetPinyin = "Chúfáng lǐ yǒu hěnduō yān.",
        targetTranslation = "Di dapur ada banyak asap.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("厨房:Chúfáng", "有:yǒu", "烟。:yān.", "很多:hěnduō", "里:lǐ"),
        correctAnswer = "厨房,里,有,很多,烟。",
        audioToSpeak = "厨房里有很多烟。"
    ),
    Exercise(
        id = "u94_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小心别玩火！",
        targetPinyin = "Xiǎoxīn bié wán huǒ!",
        targetTranslation = "Hati-hati jangan bermain api!",
        sentenceWithBlank = "____ 别 玩 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小心:Xiǎoxīn", "火！:huǒ!", "玩:wán", "别:bié"),
        correctAnswer = "小心,火！",
        audioToSpeak = "小心别玩火！"
    ),
    Exercise(
        id = "u94_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "厨房里有很多烟。",
        targetPinyin = "Chúfáng lǐ yǒu hěnduō yān.",
        targetTranslation = "Di dapur ada banyak asap.",
        sentenceWithBlank = "____ 里 有 很多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("厨房:Chúfáng", "烟。:yān.", "有:yǒu", "很多:hěnduō"),
        correctAnswer = "厨房,烟。",
        audioToSpeak = "厨房里有很多烟。"
    ),
    Exercise(
        id = "u94_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "火",
        targetPinyin = "huǒ",
        targetTranslation = "Api / kebakaran",
        correctAnswer = "Api / kebakaran",
        audioToSpeak = "火",
        pictureOptions = listOf(
            PictureOption("u94_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u94_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u94_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u94_s6_p1_opt1_1", "Api / kebakaran", "", R.drawable.art_weather_hot, true)
        )
    ),

    Exercise(
        id = "u94_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "烟",
        targetPinyin = "yān",
        targetTranslation = "Asap / rokok",
        correctAnswer = "Asap / rokok",
        audioToSpeak = "烟",
        pictureOptions = listOf(
            PictureOption("u94_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u94_s6_p1_opt2_1", "Asap / rokok", "", R.drawable.art_cloth_skirt, true),
            PictureOption("u94_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u94_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u94_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "着",
        targetPinyin = "zháo",
        targetTranslation = "Tersulut / terkena",
        correctAnswer = "Tersulut / terkena",
        audioToSpeak = "着",
        pictureOptions = listOf(
            PictureOption("u94_s6_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u94_s6_p1_q3_pc1_opt1", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u94_s6_p1_q3_pc1_opt4", "Tersulut / terkena", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u94_s6_p1_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u94_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s6_p1_m3_1", "火", "huǒ", "Api / kebakaran"),
            MatchPairItem("u94_s6_p1_m3_2", "烟", "yān", "Asap / rokok"),
            MatchPairItem("u94_s6_p1_m3_3", "着", "zháo", "Tersulut / terkena")
        )
    ),

    Exercise(
        id = "u94_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Api / kebakaran",
        sentenceWithBlank = "火 (________)",
        targetHanzi = "火",
        targetPinyin = "huǒ",
        correctAnswer = "huo",
        keyboardKeys = listOf("h", "u", "o", "a", "e", "i", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "火"
    ),

    Exercise(
        id = "u94_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Asap / rokok",
        sentenceWithBlank = "烟 (________)",
        targetHanzi = "烟",
        targetPinyin = "yān",
        correctAnswer = "yan",
        keyboardKeys = listOf("y", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "烟"
    ),

    Exercise(
        id = "u94_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小心 别 玩 火！",
        targetPinyin = "Xiǎoxīn bié wán huǒ!",
        targetTranslation = "Hati-hati jangan bermain api!",
        correctAnswer = "Hati-hati jangan bermain api!",
        audioToSpeak = "小心别玩火！",
        options = listOf(
            "Hati-hati jangan bermain api!",
            "Kami mencintai alam semesta.",
            "Angin bertiup lembut melewati daun-daun.",
            "Pemandangan alam semesta sungguh indah!"
        )
    ),

    Exercise(
        id = "u94_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "厨房 里 有 很多 烟。",
        targetPinyin = "Chúfáng lǐ yǒu hěnduō yān.",
        targetTranslation = "Di dapur ada banyak asap.",
        correctAnswer = "Di dapur ada banyak asap.",
        illustrationRes = 0,
        audioToSpeak = "厨房里有很多烟。",
        options = listOf(
            "Di dapur ada banyak asap.",
            "Hati-hati jangan bermain api!",
            "Daun-daun itu cepat sekali tersulut api.",
            "Ayah sudah tidak merokok lagi."
        )
    ),

    Exercise(
        id = "u94_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hati-hati jangan bermain api!",
        targetHanzi = "小心 别 玩 火！",
        targetPinyin = "Xiǎoxīn bié wán huǒ!",
        wordChips = listOf("玩:wán", "火！:huǒ!", "小心:Xiǎoxīn", "别:bié"),
        correctAnswer = "小心,别,玩,火！",
        illustrationRes = 0,
        audioToSpeak = "小心别玩火！"
    ),

    Exercise(
        id = "u94_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dapur ada banyak asap.",
        targetHanzi = "厨房 里 有 很多 烟。",
        targetPinyin = "Chúfáng lǐ yǒu hěnduō yān.",
        wordChips = listOf("厨房:Chúfáng", "有:yǒu", "烟。:yān.", "很多:hěnduō", "里:lǐ"),
        correctAnswer = "厨房,里,有,很多,烟。",
        audioToSpeak = "厨房里有很多烟。"
    )
)

val bab94Stage6Part2Exercises = listOf(
    Exercise(
        id = "u94_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "烟",
        targetPinyin = "yān",
        targetTranslation = "Asap / rokok",
        correctAnswer = "Asap / rokok",
        audioToSpeak = "烟",
        pictureOptions = listOf(
            PictureOption("u94_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u94_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u94_s6_p2_opt1_1", "Asap / rokok", "", R.drawable.art_cloth_skirt, true),
            PictureOption("u94_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u94_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "着",
        targetPinyin = "zháo",
        targetTranslation = "Tersulut / terkena",
        correctAnswer = "Tersulut / terkena",
        audioToSpeak = "着",
        pictureOptions = listOf(
            PictureOption("u94_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u94_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u94_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u94_s6_p2_opt2_1", "Tersulut / terkena", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u94_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "火",
        targetPinyin = "huǒ",
        targetTranslation = "Api / kebakaran",
        correctAnswer = "Api / kebakaran",
        audioToSpeak = "火",
        pictureOptions = listOf(
            PictureOption("u94_s6_p2_q3_pc1_opt3", "Api / kebakaran", "", R.drawable.art_weather_hot, true),
            PictureOption("u94_s6_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u94_s6_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u94_s6_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u94_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u94_s6_p2_m3_1", "火", "huǒ", "Api / kebakaran"),
            MatchPairItem("u94_s6_p2_m3_2", "烟", "yān", "Asap / rokok"),
            MatchPairItem("u94_s6_p2_m3_3", "着", "zháo", "Tersulut / terkena")
        )
    ),

    Exercise(
        id = "u94_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Asap / rokok",
        sentenceWithBlank = "烟 (________)",
        targetHanzi = "烟",
        targetPinyin = "yān",
        correctAnswer = "yan",
        keyboardKeys = listOf("y", "a", "n", "e", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "烟"
    ),

    Exercise(
        id = "u94_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tersulut / terkena",
        sentenceWithBlank = "着 (________)",
        targetHanzi = "着",
        targetPinyin = "zháo",
        correctAnswer = "zhao",
        keyboardKeys = listOf("z", "h", "a", "o", "e", "i", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "着"
    ),

    Exercise(
        id = "u94_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "树叶 很 快 着 火 了。",
        targetPinyin = "Shùyè hěn kuài zháo huǒ le.",
        targetTranslation = "Daun-daun itu cepat sekali tersulut api.",
        correctAnswer = "Daun-daun itu cepat sekali tersulut api.",
        audioToSpeak = "树叶很快着火了。",
        options = listOf(
            "Daun-daun itu cepat sekali tersulut api.",
            "Angin bertiup lembut melewati daun-daun.",
            "Pemandangan alam semesta sungguh indah!",
            "Pakaiannya sudah kering."
        )
    ),

    Exercise(
        id = "u94_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爸爸 已经 不 抽 烟 了。",
        targetPinyin = "Bàba yǐjīng bù chōu yān le.",
        targetTranslation = "Ayah sudah tidak merokok lagi.",
        correctAnswer = "Ayah sudah tidak merokok lagi.",
        illustrationRes = 0,
        audioToSpeak = "爸爸已经不抽烟了。",
        options = listOf(
            "Ayah sudah tidak merokok lagi.",
            "Di dapur ada banyak asap.",
            "Daun-daun itu cepat sekali tersulut api.",
            "Di luar tiba-tiba turun hujan."
        )
    ),

    Exercise(
        id = "u94_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Daun-daun itu cepat sekali tersulut api.",
        targetHanzi = "树叶 很 快 着 火 了。",
        targetPinyin = "Shùyè hěn kuài zháo huǒ le.",
        wordChips = listOf("树叶:Shùyè", "快:kuài", "着:zháo", "很:hěn", "了。:le.", "火:huǒ"),
        correctAnswer = "树叶,很,快,着,火,了。",
        illustrationRes = 0,
        audioToSpeak = "树叶很快着火了。"
    ),

    Exercise(
        id = "u94_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah sudah tidak merokok lagi.",
        targetHanzi = "爸爸 已经 不 抽 烟 了。",
        targetPinyin = "Bàba yǐjīng bù chōu yān le.",
        wordChips = listOf("已经:yǐjīng", "烟:yān", "不:bù", "抽:chōu", "爸爸:Bàba", "了。:le."),
        correctAnswer = "爸爸,已经,不,抽,烟,了。",
        audioToSpeak = "爸爸已经不抽烟了。"
    )
)
