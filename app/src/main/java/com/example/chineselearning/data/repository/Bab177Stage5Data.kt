package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab177Stage5Part1Exercises = listOf(
    Exercise(
        id = "u177_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里交通很发达。",
        targetPinyin = "Zhè lǐ jiāotōng hěn fādá.",
        targetTranslation = "Transportasi di sini sangat maju.",
        dialogueSpeakerText = "明天我去看展览。",
        dialogueSpeakerPinyin = "Míngtiān wǒ qù kàn zhǎnlǎn.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("交通:jiāotōng", "很:hěn", "这:Zhè", "发达。:fādá.", "里:lǐ"),
        correctAnswer = "这,里,交通,很,发达。",
        audioToSpeak = "这里交通很发达。"
    ),
    Exercise(
        id = "u177_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天我去看展览。",
        targetPinyin = "Míngtiān wǒ qù kàn zhǎnlǎn.",
        targetTranslation = "Besok saya pergi melihat pameran.",
        dialogueSpeakerText = "这里交通很发达。",
        dialogueSpeakerPinyin = "Zhè lǐ jiāotōng hěn fādá.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("看:kàn", "去:qù", "明天:Míngtiān", "我:wǒ", "展览。:zhǎnlǎn."),
        correctAnswer = "明天,我,去,看,展览。",
        audioToSpeak = "明天我去看展览。"
    ),
    Exercise(
        id = "u177_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里交通很发达。",
        targetPinyin = "Zhè lǐ jiāotōng hěn fādá.",
        targetTranslation = "Transportasi di sini sangat maju.",
        sentenceWithBlank = "____ 里 交通 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "发达。:fādá.", "交通:jiāotōng", "很:hěn"),
        correctAnswer = "这,发达。",
        audioToSpeak = "这里交通很发达。"
    ),
    Exercise(
        id = "u177_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天我去看展览。",
        targetPinyin = "Míngtiān wǒ qù kàn zhǎnlǎn.",
        targetTranslation = "Besok saya pergi melihat pameran.",
        sentenceWithBlank = "____ 我 去 看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "展览。:zhǎnlǎn.", "看:kàn", "去:qù"),
        correctAnswer = "明天,展览。",
        audioToSpeak = "明天我去看展览。"
    ),
    Exercise(
        id = "u177_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发达",
        targetPinyin = "fādá",
        targetTranslation = "maju, berkembang pesat",
        correctAnswer = "maju, berkembang pesat",
        audioToSpeak = "发达",
        pictureOptions = listOf(
            PictureOption("u177_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u177_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u177_s5_p1_opt1_1", "maju, berkembang pesat", "", R.drawable.art_body_hair, true),
            PictureOption("u177_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u177_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长处",
        targetPinyin = "chángchù",
        targetTranslation = "kelebihan, keunggulan",
        correctAnswer = "kelebihan, keunggulan",
        audioToSpeak = "长处",
        pictureOptions = listOf(
            PictureOption("u177_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u177_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u177_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u177_s5_p1_opt2_1", "kelebihan, keunggulan", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u177_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "展览",
        targetPinyin = "zhǎnlǎn",
        targetTranslation = "pameran; memamerkan",
        correctAnswer = "pameran; memamerkan",
        audioToSpeak = "展览",
        pictureOptions = listOf(
            PictureOption("u177_s5_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u177_s5_p1_q3_pc1_opt4", "pameran; memamerkan", "", R.drawable.art_log_question, true),
            PictureOption("u177_s5_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u177_s5_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u177_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s5_p1_m3_1", "发达", "fādá", "maju, berkembang pesat"),
            MatchPairItem("u177_s5_p1_m3_2", "长处", "chángchù", "kelebihan, keunggulan"),
            MatchPairItem("u177_s5_p1_m3_3", "展览", "zhǎnlǎn", "pameran; memamerkan")
        )
    ),

    Exercise(
        id = "u177_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "maju, berkembang pesat",
        sentenceWithBlank = "发达 (________)",
        targetHanzi = "发达",
        targetPinyin = "fādá",
        correctAnswer = "fada",
        keyboardKeys = listOf("f", "a", "d", "e", "i", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "发达"
    ),

    Exercise(
        id = "u177_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelebihan, keunggulan",
        sentenceWithBlank = "长处 (________)",
        targetHanzi = "长处",
        targetPinyin = "chángchù",
        correctAnswer = "changchu",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "u", "e", "i", "o", "s", "t", "l"),
        audioToSpeak = "长处"
    ),

    Exercise(
        id = "u177_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 里 交通 很 发达。",
        targetPinyin = "Zhè lǐ jiāotōng hěn fādá.",
        targetTranslation = "Transportasi di sini sangat maju.",
        correctAnswer = "Transportasi di sini sangat maju.",
        audioToSpeak = "这里交通很发达。",
        options = listOf(
            "Transportasi di sini sangat maju.",
            "Kesehatan kakek sudah membaik.",
            "Perusahaan meneliti dan mengembangkan produk baru.",
            "Sekolah melaksanakan kegiatan baru."
        )
    ),

    Exercise(
        id = "u177_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "明天 我 去 看 展览。",
        targetPinyin = "Míngtiān wǒ qù kàn zhǎnlǎn.",
        targetTranslation = "Besok saya pergi melihat pameran.",
        correctAnswer = "Besok saya pergi melihat pameran.",
        illustrationRes = 0,
        audioToSpeak = "明天我去看展览。",
        options = listOf(
            "Besok saya pergi melihat pameran.",
            "Setiap orang memiliki kelebihannya sendiri.",
            "Pameran lukisan kali ini memamerkan banyak karya.",
            "Saya alergi terhadap serbuk sari."
        )
    ),

    Exercise(
        id = "u177_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Transportasi di sini sangat maju.",
        targetHanzi = "这 里 交通 很 发达。",
        targetPinyin = "Zhè lǐ jiāotōng hěn fādá.",
        wordChips = listOf("交通:jiāotōng", "很:hěn", "这:Zhè", "发达。:fādá.", "里:lǐ"),
        correctAnswer = "这,里,交通,很,发达。",
        illustrationRes = 0,
        audioToSpeak = "这里交通很发达。"
    ),

    Exercise(
        id = "u177_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Besok saya pergi melihat pameran.",
        targetHanzi = "明天 我 去 看 展览。",
        targetPinyin = "Míngtiān wǒ qù kàn zhǎnlǎn.",
        wordChips = listOf("看:kàn", "去:qù", "明天:Míngtiān", "我:wǒ", "展览。:zhǎnlǎn."),
        correctAnswer = "明天,我,去,看,展览。",
        audioToSpeak = "明天我去看展览。"
    )
)

val bab177Stage5Part2Exercises = listOf(
    Exercise(
        id = "u177_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长处",
        targetPinyin = "chángchù",
        targetTranslation = "kelebihan, keunggulan",
        correctAnswer = "kelebihan, keunggulan",
        audioToSpeak = "长处",
        pictureOptions = listOf(
            PictureOption("u177_s5_p2_opt1_1", "kelebihan, keunggulan", "", R.drawable.art_body_height, true),
            PictureOption("u177_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u177_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u177_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u177_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "展览",
        targetPinyin = "zhǎnlǎn",
        targetTranslation = "pameran; memamerkan",
        correctAnswer = "pameran; memamerkan",
        audioToSpeak = "展览",
        pictureOptions = listOf(
            PictureOption("u177_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u177_s5_p2_opt2_1", "pameran; memamerkan", "", R.drawable.art_log_question, true),
            PictureOption("u177_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u177_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u177_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发达",
        targetPinyin = "fādá",
        targetTranslation = "maju, berkembang pesat",
        correctAnswer = "maju, berkembang pesat",
        audioToSpeak = "发达",
        pictureOptions = listOf(
            PictureOption("u177_s5_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u177_s5_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u177_s5_p2_q3_pc1_opt3", "maju, berkembang pesat", "", R.drawable.art_body_hair, true),
            PictureOption("u177_s5_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u177_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s5_p2_m3_1", "发达", "fādá", "maju, berkembang pesat"),
            MatchPairItem("u177_s5_p2_m3_2", "长处", "chángchù", "kelebihan, keunggulan"),
            MatchPairItem("u177_s5_p2_m3_3", "展览", "zhǎnlǎn", "pameran; memamerkan")
        )
    ),

    Exercise(
        id = "u177_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelebihan, keunggulan",
        sentenceWithBlank = "长处 (________)",
        targetHanzi = "长处",
        targetPinyin = "chángchù",
        correctAnswer = "changchu",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "u", "e", "i", "o", "s", "t", "l"),
        audioToSpeak = "长处"
    ),

    Exercise(
        id = "u177_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pameran; memamerkan",
        sentenceWithBlank = "展览 (________)",
        targetHanzi = "展览",
        targetPinyin = "zhǎnlǎn",
        correctAnswer = "zhanlan",
        keyboardKeys = listOf("z", "h", "a", "n", "l", "e", "i", "o", "u", "g", "s", "t"),
        audioToSpeak = "展览"
    ),

    Exercise(
        id = "u177_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个 人 都 有 自己的 长处。",
        targetPinyin = "Měigè rén dōu yǒu zìjǐde chángchù.",
        targetTranslation = "Setiap orang memiliki kelebihannya sendiri.",
        correctAnswer = "Setiap orang memiliki kelebihannya sendiri.",
        audioToSpeak = "每个人都有自己的长处。",
        options = listOf(
            "Setiap orang memiliki kelebihannya sendiri.",
            "Perusahaan meneliti dan mengembangkan produk baru.",
            "Sekolah melaksanakan kegiatan baru.",
            "Pabrik ini khusus mengolah buah-buahan."
        )
    ),

    Exercise(
        id = "u177_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这次 画展 展览 了 很多 作品。",
        targetPinyin = "Zhècì huàzhǎn zhǎnlǎn le hěnduō zuòpǐn.",
        targetTranslation = "Pameran lukisan kali ini memamerkan banyak karya.",
        correctAnswer = "Pameran lukisan kali ini memamerkan banyak karya.",
        illustrationRes = 0,
        audioToSpeak = "这次画展展览了很多作品。",
        options = listOf(
            "Pameran lukisan kali ini memamerkan banyak karya.",
            "Setiap orang memiliki kelebihannya sendiri.",
            "Saya alergi terhadap serbuk sari.",
            "Susu botol ini sudah kedaluwarsa."
        )
    ),

    Exercise(
        id = "u177_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap orang memiliki kelebihannya sendiri.",
        targetHanzi = "每个 人 都 有 自己的 长处。",
        targetPinyin = "Měigè rén dōu yǒu zìjǐde chángchù.",
        wordChips = listOf("每个:Měigè", "都:dōu", "人:rén", "自己的:zìjǐde", "长处。:chángchù.", "有:yǒu"),
        correctAnswer = "每个,人,都,有,自己的,长处。",
        illustrationRes = 0,
        audioToSpeak = "每个人都有自己的长处。"
    ),

    Exercise(
        id = "u177_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pameran lukisan kali ini memamerkan banyak karya.",
        targetHanzi = "这次 画展 展览 了 很多 作品。",
        targetPinyin = "Zhècì huàzhǎn zhǎnlǎn le hěnduō zuòpǐn.",
        wordChips = listOf("展览:zhǎnlǎn", "了:le", "作品。:zuòpǐn.", "画展:huàzhǎn", "这次:Zhècì", "很多:hěnduō"),
        correctAnswer = "这次,画展,展览,了,很多,作品。",
        audioToSpeak = "这次画展展览了很多作品。"
    )
)
