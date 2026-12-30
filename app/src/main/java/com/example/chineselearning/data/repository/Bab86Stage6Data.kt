package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab86Stage6Part1Exercises = listOf(
    Exercise(
        id = "u86_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我明天去体检。",
        targetPinyin = "Wǒ míngtiān qù tǐjiǎn.",
        targetTranslation = "Besok saya pergi pemeriksaan medis.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("去:qù", "明天:míngtiān", "体检。:tǐjiǎn.", "我:Wǒ"),
        correctAnswer = "我,明天,去,体检。",
        audioToSpeak = "我明天去体检。"
    ),
    Exercise(
        id = "u86_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你的体温正常。",
        targetPinyin = "Nǐ de tǐwēn zhèngcháng.",
        targetTranslation = "Suhu tubuhmu normal.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("你:Nǐ", "体温:tǐwēn", "的:de", "正常。:zhèngcháng."),
        correctAnswer = "你,的,体温,正常。",
        audioToSpeak = "你的体温正常。"
    ),
    Exercise(
        id = "u86_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我明天去体检。",
        targetPinyin = "Wǒ míngtiān qù tǐjiǎn.",
        targetTranslation = "Besok saya pergi pemeriksaan medis.",
        sentenceWithBlank = "____ 明天 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "体检。:tǐjiǎn.", "去:qù", "明天:míngtiān"),
        correctAnswer = "我,体检。",
        audioToSpeak = "我明天去体检。"
    ),
    Exercise(
        id = "u86_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你的体温正常。",
        targetPinyin = "Nǐ de tǐwēn zhèngcháng.",
        targetTranslation = "Suhu tubuhmu normal.",
        sentenceWithBlank = "____ 的 体温 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "正常。:zhèngcháng.", "体温:tǐwēn", "的:de"),
        correctAnswer = "你,正常。",
        audioToSpeak = "你的体温正常。"
    ),
    Exercise(
        id = "u86_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体检",
        targetPinyin = "tǐjiǎn",
        targetTranslation = "Pemeriksaan medis",
        correctAnswer = "Pemeriksaan medis",
        audioToSpeak = "体检",
        pictureOptions = listOf(
            PictureOption("u86_s6_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u86_s6_p1_opt1_1", "Pemeriksaan medis", "", R.drawable.art_med_healthy, true),
            PictureOption("u86_s6_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u86_s6_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u86_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体温",
        targetPinyin = "tǐwēn",
        targetTranslation = "Suhu tubuh",
        correctAnswer = "Suhu tubuh",
        audioToSpeak = "体温",
        pictureOptions = listOf(
            PictureOption("u86_s6_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u86_s6_p1_opt2_1", "Suhu tubuh", "", R.drawable.art_med_healthy, true),
            PictureOption("u86_s6_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u86_s6_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u86_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体重",
        targetPinyin = "tǐzhòng",
        targetTranslation = "Berat badan",
        correctAnswer = "Berat badan",
        audioToSpeak = "体重",
        pictureOptions = listOf(
            PictureOption("u86_s6_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u86_s6_p1_q3_pc1_opt2", "Berat badan", "", R.drawable.art_body_height, true),
            PictureOption("u86_s6_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u86_s6_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u86_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s6_p1_m3_1", "体检", "tǐjiǎn", "Pemeriksaan medis"),
            MatchPairItem("u86_s6_p1_m3_2", "体温", "tǐwēn", "Suhu tubuh"),
            MatchPairItem("u86_s6_p1_m3_3", "体重", "tǐzhòng", "Berat badan")
        )
    ),

    Exercise(
        id = "u86_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pemeriksaan medis",
        sentenceWithBlank = "体检 (________)",
        targetHanzi = "体检",
        targetPinyin = "tǐjiǎn",
        correctAnswer = "tijian",
        keyboardKeys = listOf("t", "i", "j", "a", "n", "e", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "体检"
    ),

    Exercise(
        id = "u86_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Suhu tubuh",
        sentenceWithBlank = "体温 (________)",
        targetHanzi = "体温",
        targetPinyin = "tǐwēn",
        correctAnswer = "tiwen",
        keyboardKeys = listOf("t", "i", "w", "e", "n", "a", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "体温"
    ),

    Exercise(
        id = "u86_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 明天 去 体检。",
        targetPinyin = "Wǒ míngtiān qù tǐjiǎn.",
        targetTranslation = "Besok saya pergi pemeriksaan medis.",
        correctAnswer = "Besok saya pergi pemeriksaan medis.",
        audioToSpeak = "我明天去体检。",
        options = listOf(
            "Besok saya pergi pemeriksaan medis.",
            "Kepala saya sangat sakit.",
            "Tanganmu berdarah!",
            "Saat bermain bola hati-hati jangan sampai cedera."
        )
    ),

    Exercise(
        id = "u86_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 的 体温 正常。",
        targetPinyin = "Nǐ de tǐwēn zhèngcháng.",
        targetTranslation = "Suhu tubuhmu normal.",
        correctAnswer = "Suhu tubuhmu normal.",
        illustrationRes = 0,
        audioToSpeak = "你的体温正常。",
        options = listOf(
            "Suhu tubuhmu normal.",
            "Besok saya pergi pemeriksaan medis.",
            "Berat badan saya belakangan ini turun sedikit.",
            "Pemeriksaan medis setahun sekali sangat penting."
        )
    ),

    Exercise(
        id = "u86_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok saya pergi pemeriksaan medis.",
        targetHanzi = "我 明天 去 体检。",
        targetPinyin = "Wǒ míngtiān qù tǐjiǎn.",
        wordChips = listOf("去:qù", "明天:míngtiān", "体检。:tǐjiǎn.", "我:Wǒ"),
        correctAnswer = "我,明天,去,体检。",
        illustrationRes = 0,
        audioToSpeak = "我明天去体检。"
    ),

    Exercise(
        id = "u86_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suhu tubuhmu normal.",
        targetHanzi = "你 的 体温 正常。",
        targetPinyin = "Nǐ de tǐwēn zhèngcháng.",
        wordChips = listOf("你:Nǐ", "体温:tǐwēn", "的:de", "正常。:zhèngcháng."),
        correctAnswer = "你,的,体温,正常。",
        audioToSpeak = "你的体温正常。"
    )
)

val bab86Stage6Part2Exercises = listOf(
    Exercise(
        id = "u86_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体温",
        targetPinyin = "tǐwēn",
        targetTranslation = "Suhu tubuh",
        correctAnswer = "Suhu tubuh",
        audioToSpeak = "体温",
        pictureOptions = listOf(
            PictureOption("u86_s6_p2_opt1_1", "Suhu tubuh", "", R.drawable.art_med_healthy, true),
            PictureOption("u86_s6_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u86_s6_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u86_s6_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u86_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体重",
        targetPinyin = "tǐzhòng",
        targetTranslation = "Berat badan",
        correctAnswer = "Berat badan",
        audioToSpeak = "体重",
        pictureOptions = listOf(
            PictureOption("u86_s6_p2_opt2_1", "Berat badan", "", R.drawable.art_body_height, true),
            PictureOption("u86_s6_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u86_s6_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u86_s6_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u86_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体检",
        targetPinyin = "tǐjiǎn",
        targetTranslation = "Pemeriksaan medis",
        correctAnswer = "Pemeriksaan medis",
        audioToSpeak = "体检",
        pictureOptions = listOf(
            PictureOption("u86_s6_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u86_s6_p2_q3_pc1_opt4", "Pemeriksaan medis", "", R.drawable.art_med_healthy, true),
            PictureOption("u86_s6_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u86_s6_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u86_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u86_s6_p2_m3_1", "体检", "tǐjiǎn", "Pemeriksaan medis"),
            MatchPairItem("u86_s6_p2_m3_2", "体温", "tǐwēn", "Suhu tubuh"),
            MatchPairItem("u86_s6_p2_m3_3", "体重", "tǐzhòng", "Berat badan")
        )
    ),

    Exercise(
        id = "u86_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Suhu tubuh",
        sentenceWithBlank = "体温 (________)",
        targetHanzi = "体温",
        targetPinyin = "tǐwēn",
        correctAnswer = "tiwen",
        keyboardKeys = listOf("t", "i", "w", "e", "n", "a", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "体温"
    ),

    Exercise(
        id = "u86_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berat badan",
        sentenceWithBlank = "体重 (________)",
        targetHanzi = "体重",
        targetPinyin = "tǐzhòng",
        correctAnswer = "tizhong",
        keyboardKeys = listOf("t", "i", "z", "h", "o", "n", "g", "a", "e", "u", "s", "l"),
        audioToSpeak = "体重"
    ),

    Exercise(
        id = "u86_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 最近 体重 轻 了 一点。",
        targetPinyin = "Wǒ zuìjìn tǐzhòng qīng le yìdiǎn.",
        targetTranslation = "Berat badan saya belakangan ini turun sedikit.",
        correctAnswer = "Berat badan saya belakangan ini turun sedikit.",
        audioToSpeak = "我最近体重轻了一点。",
        options = listOf(
            "Berat badan saya belakangan ini turun sedikit.",
            "Tanganmu berdarah!",
            "Saat bermain bola hati-hati jangan sampai cedera.",
            "Hatinya sangat baik."
        )
    ),

    Exercise(
        id = "u86_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每年 体检 一 次 很 重要。",
        targetPinyin = "Měinián tǐjiǎn yí cì hěn zhòngyào.",
        targetTranslation = "Pemeriksaan medis setahun sekali sangat penting.",
        correctAnswer = "Pemeriksaan medis setahun sekali sangat penting.",
        illustrationRes = 0,
        audioToSpeak = "每年体检一次很重要。",
        options = listOf(
            "Pemeriksaan medis setahun sekali sangat penting.",
            "Suhu tubuhmu normal.",
            "Berat badan saya belakangan ini turun sedikit.",
            "Perawat itu sangat lembut."
        )
    ),

    Exercise(
        id = "u86_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berat badan saya belakangan ini turun sedikit.",
        targetHanzi = "我 最近 体重 轻 了 一点。",
        targetPinyin = "Wǒ zuìjìn tǐzhòng qīng le yìdiǎn.",
        wordChips = listOf("体重:tǐzhòng", "了:le", "一点。:yìdiǎn.", "轻:qīng", "我:Wǒ", "最近:zuìjìn"),
        correctAnswer = "我,最近,体重,轻,了,一点。",
        illustrationRes = 0,
        audioToSpeak = "我最近体重轻了一点。"
    ),

    Exercise(
        id = "u86_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemeriksaan medis setahun sekali sangat penting.",
        targetHanzi = "每年 体检 一 次 很 重要。",
        targetPinyin = "Měinián tǐjiǎn yí cì hěn zhòngyào.",
        wordChips = listOf("次:cì", "重要。:zhòngyào.", "很:hěn", "体检:tǐjiǎn", "每年:Měinián", "一:yí"),
        correctAnswer = "每年,体检,一,次,很,重要。",
        audioToSpeak = "每年体检一次很重要。"
    )
)
