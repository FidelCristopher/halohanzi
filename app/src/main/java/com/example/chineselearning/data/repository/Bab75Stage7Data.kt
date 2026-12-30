package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab75Stage7Part1Exercises = listOf(
    Exercise(
        id = "u75_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "三天内完成。",
        targetPinyin = "Sān tiān nèi wánchéng.",
        targetTranslation = "Selesai dalam tiga hari.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("完成。:wánchéng.", "三:Sān", "天:tiān", "内:nèi"),
        correctAnswer = "三,天,内,完成。",
        audioToSpeak = "三天内完成。"
    ),
    Exercise(
        id = "u75_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "至少等半小时。",
        targetPinyin = "Zhìshǎo děng bàn xiǎoshí.",
        targetTranslation = "Setidaknya tunggu setengah jam.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("小时。:xiǎoshí.", "半:bàn", "至少:Zhìshǎo", "等:děng"),
        correctAnswer = "至少,等,半,小时。",
        audioToSpeak = "至少等半小时。"
    ),
    Exercise(
        id = "u75_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "三天内完成。",
        targetPinyin = "Sān tiān nèi wánchéng.",
        targetTranslation = "Selesai dalam tiga hari.",
        sentenceWithBlank = "____ 天 内 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("三:Sān", "完成。:wánchéng.", "天:tiān", "内:nèi"),
        correctAnswer = "三,完成。",
        audioToSpeak = "三天内完成。"
    ),
    Exercise(
        id = "u75_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "至少等半小时。",
        targetPinyin = "Zhìshǎo děng bàn xiǎoshí.",
        targetTranslation = "Setidaknya tunggu setengah jam.",
        sentenceWithBlank = "____ 等 半 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("至少:Zhìshǎo", "小时。:xiǎoshí.", "半:bàn", "等:děng"),
        correctAnswer = "至少,小时。",
        audioToSpeak = "至少等半小时。"
    ),
    Exercise(
        id = "u75_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "内",
        targetPinyin = "nèi",
        targetTranslation = "Di dalam / dalam kurun",
        correctAnswer = "Di dalam / dalam kurun",
        audioToSpeak = "内",
        pictureOptions = listOf(
            PictureOption("u75_s7_p1_opt1_1", "Di dalam / dalam kurun", "", R.drawable.art_pos_in, true),
            PictureOption("u75_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u75_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u75_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u75_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至少",
        targetPinyin = "zhìshǎo",
        targetTranslation = "Setidaknya",
        correctAnswer = "Setidaknya",
        audioToSpeak = "至少",
        pictureOptions = listOf(
            PictureOption("u75_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u75_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u75_s7_p1_opt2_1", "Setidaknya", "", R.drawable.art_person_murid, true),
            PictureOption("u75_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u75_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s7_p1_m3_1", "内", "nèi", "Di dalam / dalam kurun"),
            MatchPairItem("u75_s7_p1_m3_2", "至少", "zhìshǎo", "Setidaknya")
        )
    ),

    Exercise(
        id = "u75_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Di dalam / dalam kurun",
        sentenceWithBlank = "内 (________)",
        targetHanzi = "内",
        targetPinyin = "nèi",
        correctAnswer = "nei",
        keyboardKeys = listOf("n", "e", "i", "a", "o", "u", "g", "h", "s", "t", "l", "m"),
        audioToSpeak = "内"
    ),

    Exercise(
        id = "u75_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Setidaknya",
        sentenceWithBlank = "至少 (________)",
        targetHanzi = "至少",
        targetPinyin = "zhìshǎo",
        correctAnswer = "zhishao",
        keyboardKeys = listOf("z", "h", "i", "s", "a", "o", "e", "u", "n", "g", "t", "l"),
        audioToSpeak = "至少"
    ),

    Exercise(
        id = "u75_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "三 天 内 完成。",
        targetPinyin = "Sān tiān nèi wánchéng.",
        targetTranslation = "Selesai dalam tiga hari.",
        correctAnswer = "Selesai dalam tiga hari.",
        audioToSpeak = "三天内完成。",
        options = listOf(
            "Selesai dalam tiga hari.",
            "Beberapa hari terakhir suhu turun dengan jelas.",
            "Sepuluh dikurangi tiga sama dengan tujuh.",
            "Hari ini lima derajat di bawah nol."
        )
    ),

    Exercise(
        id = "u75_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "至少 等 半 小时。",
        targetPinyin = "Zhìshǎo děng bàn xiǎoshí.",
        targetTranslation = "Setidaknya tunggu setengah jam.",
        correctAnswer = "Setidaknya tunggu setengah jam.",
        illustrationRes = 0,
        audioToSpeak = "至少等半小时。",
        options = listOf(
            "Setidaknya tunggu setengah jam.",
            "Isi acara akhir pekan sangat beragam.",
            "Selesai dalam tiga hari.",
            "Pekerjaan ini harus selesai dalam satu minggu."
        )
    ),

    Exercise(
        id = "u75_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selesai dalam tiga hari.",
        targetHanzi = "三 天 内 完成。",
        targetPinyin = "Sān tiān nèi wánchéng.",
        wordChips = listOf("完成。:wánchéng.", "三:Sān", "天:tiān", "内:nèi"),
        correctAnswer = "三,天,内,完成。",
        illustrationRes = 0,
        audioToSpeak = "三天内完成。"
    ),

    Exercise(
        id = "u75_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setidaknya tunggu setengah jam.",
        targetHanzi = "至少 等 半 小时。",
        targetPinyin = "Zhìshǎo děng bàn xiǎoshí.",
        wordChips = listOf("小时。:xiǎoshí.", "半:bàn", "至少:Zhìshǎo", "等:děng"),
        correctAnswer = "至少,等,半,小时。",
        audioToSpeak = "至少等半小时。"
    )
)

val bab75Stage7Part2Exercises = listOf(
    Exercise(
        id = "u75_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至少",
        targetPinyin = "zhìshǎo",
        targetTranslation = "Setidaknya",
        correctAnswer = "Setidaknya",
        audioToSpeak = "至少",
        pictureOptions = listOf(
            PictureOption("u75_s7_p2_opt1_1", "Setidaknya", "", R.drawable.art_person_murid, true),
            PictureOption("u75_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u75_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u75_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u75_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "内",
        targetPinyin = "nèi",
        targetTranslation = "Di dalam / dalam kurun",
        correctAnswer = "Di dalam / dalam kurun",
        audioToSpeak = "内",
        pictureOptions = listOf(
            PictureOption("u75_s7_p2_q2_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u75_s7_p2_q2_pc1_opt3", "Di dalam / dalam kurun", "", R.drawable.art_pos_in, true),
            PictureOption("u75_s7_p2_q2_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u75_s7_p2_q2_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u75_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s7_p2_m2_1", "内", "nèi", "Di dalam / dalam kurun"),
            MatchPairItem("u75_s7_p2_m2_2", "至少", "zhìshǎo", "Setidaknya")
        )
    ),

    Exercise(
        id = "u75_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Setidaknya",
        sentenceWithBlank = "至少 (________)",
        targetHanzi = "至少",
        targetPinyin = "zhìshǎo",
        correctAnswer = "zhishao",
        keyboardKeys = listOf("z", "h", "i", "s", "a", "o", "e", "u", "n", "g", "t", "l"),
        audioToSpeak = "至少"
    ),

    Exercise(
        id = "u75_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这项 工作 必须 一周 内 完成。",
        targetPinyin = "Zhèxiàng gōngzuò bìxū yīzhōu nèi wánchéng.",
        targetTranslation = "Pekerjaan ini harus selesai dalam satu minggu.",
        correctAnswer = "Pekerjaan ini harus selesai dalam satu minggu.",
        audioToSpeak = "这项工作必须一周内完成。",
        options = listOf(
            "Pekerjaan ini harus selesai dalam satu minggu.",
            "Sepuluh dikurangi tiga sama dengan tujuh.",
            "Hari ini lima derajat di bawah nol.",
            "Dompetmu jatuh di lantai."
        )
    ),

    Exercise(
        id = "u75_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每天 至少 要 喝 八杯 水。",
        targetPinyin = "Měitiān zhìshǎo yào hē bābēi shuǐ.",
        targetTranslation = "Setiap hari setidaknya harus minum delapan gelas air.",
        correctAnswer = "Setiap hari setidaknya harus minum delapan gelas air.",
        illustrationRes = 0,
        audioToSpeak = "每天至少要喝八杯水。",
        options = listOf(
            "Setiap hari setidaknya harus minum delapan gelas air.",
            "Selesai dalam tiga hari.",
            "Setidaknya tunggu setengah jam.",
            "Pekerjaan ini harus selesai dalam satu minggu."
        )
    ),

    Exercise(
        id = "u75_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pekerjaan ini harus selesai dalam satu minggu.",
        targetHanzi = "这项 工作 必须 一周 内 完成。",
        targetPinyin = "Zhèxiàng gōngzuò bìxū yīzhōu nèi wánchéng.",
        wordChips = listOf("这项:Zhèxiàng", "工作:gōngzuò", "一周:yīzhōu", "必须:bìxū", "内:nèi", "完成。:wánchéng."),
        correctAnswer = "这项,工作,必须,一周,内,完成。",
        illustrationRes = 0,
        audioToSpeak = "这项工作必须一周内完成。"
    ),

    Exercise(
        id = "u75_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap hari setidaknya harus minum delapan gelas air.",
        targetHanzi = "每天 至少 要 喝 八杯 水。",
        targetPinyin = "Měitiān zhìshǎo yào hē bābēi shuǐ.",
        wordChips = listOf("每天:Měitiān", "八杯:bābēi", "水。:shuǐ.", "要:yào", "喝:hē", "至少:zhìshǎo"),
        correctAnswer = "每天,至少,要,喝,八杯,水。",
        audioToSpeak = "每天至少要喝八杯水。"
    )
)
