package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab200Stage6Part1Exercises = listOf(
    Exercise(
        id = "u200_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这只小猫特别淘气总爱抓窗帘",
        targetPinyin = "Zhè zhī xiǎomāo tèbié táoqì zǒng ài zhuā chuānglián",
        targetTranslation = "Anak kucing ini sangat nakal selalu suka mencakar gorden.",
        dialogueSpeakerText = "他从来不小气总是乐于分享",
        dialogueSpeakerPinyin = "Tā cónglái bù xiǎoqi zǒngshì lèyú fēnxiǎng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("只:zhī", "抓:zhuā", "淘气:táoqì", "小猫:xiǎomāo", "这:Zhè", "总:zǒng", "窗帘:chuānglián", "特别:tèbié", "爱:ài"),
        correctAnswer = "这,只,小猫,特别,淘气,总,爱,抓,窗帘",
        audioToSpeak = "这只小猫特别淘气总爱抓窗帘"
    ),
    Exercise(
        id = "u200_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他从来不小气总是乐于分享",
        targetPinyin = "Tā cónglái bù xiǎoqi zǒngshì lèyú fēnxiǎng",
        targetTranslation = "Dia tidak pernah pelit selalu senang berbagi.",
        dialogueSpeakerText = "这只小猫特别淘气总爱抓窗帘",
        dialogueSpeakerPinyin = "Zhè zhī xiǎomāo tèbié táoqì zǒng ài zhuā chuānglián",
        dialogueBlankIsFirst = false,
        wordChips = listOf("不:bù", "他:Tā", "乐于:lèyú", "总是:zǒngshì", "小气:xiǎoqi", "分享:fēnxiǎng", "从来:cónglái"),
        correctAnswer = "他,从来,不,小气,总是,乐于,分享",
        audioToSpeak = "他从来不小气总是乐于分享"
    ),
    Exercise(
        id = "u200_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这只小猫特别淘气总爱抓窗帘",
        targetPinyin = "Zhè zhī xiǎomāo tèbié táoqì zǒng ài zhuā chuānglián",
        targetTranslation = "Anak kucing ini sangat nakal selalu suka mencakar gorden.",
        sentenceWithBlank = "____ 只 小猫 特别 淘气 总 爱 抓 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "窗帘:chuānglián", "只:zhī", "抓:zhuā"),
        correctAnswer = "这,窗帘",
        audioToSpeak = "这只小猫特别淘气总爱抓窗帘"
    ),
    Exercise(
        id = "u200_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他从来不小气总是乐于分享",
        targetPinyin = "Tā cónglái bù xiǎoqi zǒngshì lèyú fēnxiǎng",
        targetTranslation = "Dia tidak pernah pelit selalu senang berbagi.",
        sentenceWithBlank = "____ 从来 不 小气 总是 乐于 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "分享:fēnxiǎng", "不:bù", "乐于:lèyú"),
        correctAnswer = "他,分享",
        audioToSpeak = "他从来不小气总是乐于分享"
    ),
    Exercise(
        id = "u200_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "淘气",
        targetPinyin = "táoqì",
        targetTranslation = "nakal / usil (anak-anak)",
        correctAnswer = "nakal / usil (anak-anak)",
        audioToSpeak = "淘气",
        pictureOptions = listOf(
            PictureOption("u200_s6_p1_opt1_1", "nakal / usil (anak-anak)", "", R.drawable.art_child_boy, true),
            PictureOption("u200_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u200_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u200_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u200_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小气",
        targetPinyin = "xiǎoqi",
        targetTranslation = "pelit / kikir",
        correctAnswer = "pelit / kikir",
        audioToSpeak = "小气",
        pictureOptions = listOf(
            PictureOption("u200_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u200_s6_p1_opt2_1", "pelit / kikir", "", R.drawable.art_yuan_currency, true),
            PictureOption("u200_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u200_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u200_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暖气",
        targetPinyin = "nuǎnqì",
        targetTranslation = "pemanas ruangan",
        correctAnswer = "pemanas ruangan",
        audioToSpeak = "暖气",
        pictureOptions = listOf(
            PictureOption("u200_s6_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u200_s6_p1_q3_pc1_opt2", "pemanas ruangan", "", R.drawable.art_weather_cold, true),
            PictureOption("u200_s6_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u200_s6_p1_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u200_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u200_s6_p1_m3_1", "淘气", "táoqì", "nakal / usil (anak-anak)"),
            MatchPairItem("u200_s6_p1_m3_2", "小气", "xiǎoqi", "pelit / kikir"),
            MatchPairItem("u200_s6_p1_m3_3", "暖气", "nuǎnqì", "pemanas ruangan")
        )
    ),

    Exercise(
        id = "u200_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nakal / usil (anak-anak)",
        sentenceWithBlank = "淘气 (________)",
        targetHanzi = "淘气",
        targetPinyin = "táoqì",
        correctAnswer = "taoqi",
        keyboardKeys = listOf("t", "a", "o", "q", "i", "e", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "淘气"
    ),

    Exercise(
        id = "u200_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pelit / kikir",
        sentenceWithBlank = "小气 (________)",
        targetHanzi = "小气",
        targetPinyin = "xiǎoqi",
        correctAnswer = "xiaoqi",
        keyboardKeys = listOf("x", "i", "a", "o", "q", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "小气"
    ),

    Exercise(
        id = "u200_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 只 小猫 特别 淘气 总 爱 抓 窗帘",
        targetPinyin = "Zhè zhī xiǎomāo tèbié táoqì zǒng ài zhuā chuānglián",
        targetTranslation = "Anak kucing ini sangat nakal selalu suka mencakar gorden.",
        correctAnswer = "Anak kucing ini sangat nakal selalu suka mencakar gorden.",
        audioToSpeak = "这只小猫特别淘气总爱抓窗帘",
        options = listOf(
            "Anak kucing ini sangat nakal selalu suka mencakar gorden.",
            "Aplikasi navigasi bisa menampilkan kondisi jalan secara real-time.",
            "Kecepatan maksimum kereta cepat bisa melampaui 300 km per jam.",
            "Dia sangat aktif berbicara di kelas."
        )
    ),

    Exercise(
        id = "u200_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 从来 不 小气 总是 乐于 分享",
        targetPinyin = "Tā cónglái bù xiǎoqi zǒngshì lèyú fēnxiǎng",
        targetTranslation = "Dia tidak pernah pelit selalu senang berbagi.",
        correctAnswer = "Dia tidak pernah pelit selalu senang berbagi.",
        illustrationRes = 0,
        audioToSpeak = "他从来不小气总是乐于分享",
        options = listOf(
            "Dia tidak pernah pelit selalu senang berbagi.",
            "Anak kucing ini sangat nakal selalu suka mencakar gorden.",
            "Musim dingin di dalam rumah dinyalakan pemanas sangat hangat.",
            "Waktu kecil saya sangat nakal sering memanjat pohon."
        )
    ),

    Exercise(
        id = "u200_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak kucing ini sangat nakal selalu suka mencakar gorden.",
        targetHanzi = "这 只 小猫 特别 淘气 总 爱 抓 窗帘",
        targetPinyin = "Zhè zhī xiǎomāo tèbié táoqì zǒng ài zhuā chuānglián",
        wordChips = listOf("只:zhī", "抓:zhuā", "淘气:táoqì", "小猫:xiǎomāo", "这:Zhè", "总:zǒng", "窗帘:chuānglián", "特别:tèbié", "爱:ài"),
        correctAnswer = "这,只,小猫,特别,淘气,总,爱,抓,窗帘",
        illustrationRes = 0,
        audioToSpeak = "这只小猫特别淘气总爱抓窗帘"
    ),

    Exercise(
        id = "u200_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia tidak pernah pelit selalu senang berbagi.",
        targetHanzi = "他 从来 不 小气 总是 乐于 分享",
        targetPinyin = "Tā cónglái bù xiǎoqi zǒngshì lèyú fēnxiǎng",
        wordChips = listOf("不:bù", "他:Tā", "乐于:lèyú", "总是:zǒngshì", "小气:xiǎoqi", "分享:fēnxiǎng", "从来:cónglái"),
        correctAnswer = "他,从来,不,小气,总是,乐于,分享",
        audioToSpeak = "他从来不小气总是乐于分享"
    )
)

val bab200Stage6Part2Exercises = listOf(
    Exercise(
        id = "u200_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小气",
        targetPinyin = "xiǎoqi",
        targetTranslation = "pelit / kikir",
        correctAnswer = "pelit / kikir",
        audioToSpeak = "小气",
        pictureOptions = listOf(
            PictureOption("u200_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u200_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u200_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u200_s6_p2_opt1_1", "pelit / kikir", "", R.drawable.art_yuan_currency, true)
        )
    ),

    Exercise(
        id = "u200_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暖气",
        targetPinyin = "nuǎnqì",
        targetTranslation = "pemanas ruangan",
        correctAnswer = "pemanas ruangan",
        audioToSpeak = "暖气",
        pictureOptions = listOf(
            PictureOption("u200_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u200_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u200_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u200_s6_p2_opt2_1", "pemanas ruangan", "", R.drawable.art_weather_cold, true)
        )
    ),

    Exercise(
        id = "u200_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "淘气",
        targetPinyin = "táoqì",
        targetTranslation = "nakal / usil (anak-anak)",
        correctAnswer = "nakal / usil (anak-anak)",
        audioToSpeak = "淘气",
        pictureOptions = listOf(
            PictureOption("u200_s6_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u200_s6_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u200_s6_p2_q3_pc1_opt4", "nakal / usil (anak-anak)", "", R.drawable.art_child_boy, true),
            PictureOption("u200_s6_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u200_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u200_s6_p2_m3_1", "淘气", "táoqì", "nakal / usil (anak-anak)"),
            MatchPairItem("u200_s6_p2_m3_2", "小气", "xiǎoqi", "pelit / kikir"),
            MatchPairItem("u200_s6_p2_m3_3", "暖气", "nuǎnqì", "pemanas ruangan")
        )
    ),

    Exercise(
        id = "u200_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pelit / kikir",
        sentenceWithBlank = "小气 (________)",
        targetHanzi = "小气",
        targetPinyin = "xiǎoqi",
        correctAnswer = "xiaoqi",
        keyboardKeys = listOf("x", "i", "a", "o", "q", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "小气"
    ),

    Exercise(
        id = "u200_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pemanas ruangan",
        sentenceWithBlank = "暖气 (________)",
        targetHanzi = "暖气",
        targetPinyin = "nuǎnqì",
        correctAnswer = "nuanqi",
        keyboardKeys = listOf("n", "u", "a", "q", "i", "e", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "暖气"
    ),

    Exercise(
        id = "u200_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冬天 屋里 开 了 暖气 非常 暖和",
        targetPinyin = "Dōngtiān wūlǐ kāi le nuǎnqì fēicháng nuǎnhuo",
        targetTranslation = "Musim dingin di dalam rumah dinyalakan pemanas sangat hangat.",
        correctAnswer = "Musim dingin di dalam rumah dinyalakan pemanas sangat hangat.",
        audioToSpeak = "冬天屋里开了暖气非常暖和",
        options = listOf(
            "Musim dingin di dalam rumah dinyalakan pemanas sangat hangat.",
            "Kecepatan maksimum kereta cepat bisa melampaui 300 km per jam.",
            "Dia sangat aktif berbicara di kelas.",
            "Dia membaca buku sambil sesekali mengangguk tanda setuju."
        )
    ),

    Exercise(
        id = "u200_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小时候 我 很 淘气 经常 爬树",
        targetPinyin = "Xiǎoshíhou wǒ hěn táoqì jīngcháng páshù",
        targetTranslation = "Waktu kecil saya sangat nakal sering memanjat pohon.",
        correctAnswer = "Waktu kecil saya sangat nakal sering memanjat pohon.",
        illustrationRes = 0,
        audioToSpeak = "小时候我很淘气经常爬树",
        options = listOf(
            "Waktu kecil saya sangat nakal sering memanjat pohon.",
            "Dia tidak pernah pelit selalu senang berbagi.",
            "Musim dingin di dalam rumah dinyalakan pemanas sangat hangat.",
            "Di pintu masuk taman dibangun jalur landai untuk kursi roda."
        )
    ),

    Exercise(
        id = "u200_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim dingin di dalam rumah dinyalakan pemanas sangat hangat.",
        targetHanzi = "冬天 屋里 开 了 暖气 非常 暖和",
        targetPinyin = "Dōngtiān wūlǐ kāi le nuǎnqì fēicháng nuǎnhuo",
        wordChips = listOf("暖和:nuǎnhuo", "暖气:nuǎnqì", "屋里:wūlǐ", "非常:fēicháng", "开:kāi", "了:le", "冬天:Dōngtiān"),
        correctAnswer = "冬天,屋里,开,了,暖气,非常,暖和",
        illustrationRes = 0,
        audioToSpeak = "冬天屋里开了暖气非常暖和"
    ),

    Exercise(
        id = "u200_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu kecil saya sangat nakal sering memanjat pohon.",
        targetHanzi = "小时候 我 很 淘气 经常 爬树",
        targetPinyin = "Xiǎoshíhou wǒ hěn táoqì jīngcháng páshù",
        wordChips = listOf("经常:jīngcháng", "爬树:páshù", "很:hěn", "淘气:táoqì", "我:wǒ", "小时候:Xiǎoshíhou"),
        correctAnswer = "小时候,我,很,淘气,经常,爬树",
        audioToSpeak = "小时候我很淘气经常爬树"
    )
)
