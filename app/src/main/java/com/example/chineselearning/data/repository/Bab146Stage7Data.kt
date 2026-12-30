package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab146Stage7Part1Exercises = listOf(
    Exercise(
        id = "u146_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别挡我的路。",
        targetPinyin = "Bié dǎng wǒ de lù.",
        targetTranslation = "Jangan halangi jalan saya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("别:Bié", "的:de", "我:wǒ", "路。:lù.", "挡:dǎng"),
        correctAnswer = "别,挡,我,的,路。",
        audioToSpeak = "别挡我的路。"
    ),
    Exercise(
        id = "u146_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他喝醉了。",
        targetPinyin = "Tā hē zuì le.",
        targetTranslation = "Dia sudah mabuk.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了。:le.", "他:Tā", "醉:zuì", "喝:hē"),
        correctAnswer = "他,喝,醉,了。",
        audioToSpeak = "他喝醉了。"
    ),
    Exercise(
        id = "u146_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别挡我的路。",
        targetPinyin = "Bié dǎng wǒ de lù.",
        targetTranslation = "Jangan halangi jalan saya.",
        sentenceWithBlank = "____ 挡 我 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "路。:lù.", "的:de", "我:wǒ"),
        correctAnswer = "别,路。",
        audioToSpeak = "别挡我的路。"
    ),
    Exercise(
        id = "u146_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他喝醉了。",
        targetPinyin = "Tā hē zuì le.",
        targetTranslation = "Dia sudah mabuk.",
        sentenceWithBlank = "____ 喝 醉 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "了。:le.", "醉:zuì", "喝:hē"),
        correctAnswer = "他,了。",
        audioToSpeak = "他喝醉了。"
    ),
    Exercise(
        id = "u146_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挡",
        targetPinyin = "dǎng",
        targetTranslation = "Menghalangi / memblokir",
        correctAnswer = "Menghalangi / memblokir",
        audioToSpeak = "挡",
        pictureOptions = listOf(
            PictureOption("u146_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u146_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u146_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u146_s7_p1_opt1_1", "Menghalangi / memblokir", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u146_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "醉",
        targetPinyin = "zuì",
        targetTranslation = "Mabuk / terpesona",
        correctAnswer = "Mabuk / terpesona",
        audioToSpeak = "醉",
        pictureOptions = listOf(
            PictureOption("u146_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u146_s7_p1_opt2_1", "Mabuk / terpesona", "", R.drawable.art_weather_snow, true),
            PictureOption("u146_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u146_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u146_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s7_p1_m3_1", "挡", "dǎng", "Menghalangi / memblokir"),
            MatchPairItem("u146_s7_p1_m3_2", "醉", "zuì", "Mabuk / terpesona")
        )
    ),

    Exercise(
        id = "u146_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghalangi / memblokir",
        sentenceWithBlank = "挡 (________)",
        targetHanzi = "挡",
        targetPinyin = "dǎng",
        correctAnswer = "dang",
        keyboardKeys = listOf("d", "a", "n", "g", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "挡"
    ),

    Exercise(
        id = "u146_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mabuk / terpesona",
        sentenceWithBlank = "醉 (________)",
        targetHanzi = "醉",
        targetPinyin = "zuì",
        correctAnswer = "zui",
        keyboardKeys = listOf("z", "u", "i", "a", "e", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "醉"
    ),

    Exercise(
        id = "u146_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 挡 我 的 路。",
        targetPinyin = "Bié dǎng wǒ de lù.",
        targetTranslation = "Jangan halangi jalan saya.",
        correctAnswer = "Jangan halangi jalan saya.",
        audioToSpeak = "别挡我的路。",
        options = listOf(
            "Jangan halangi jalan saya.",
            "Banyak sarjana ikut dalam diskusi.",
            "Kakak laki-laki seorang insinyur.",
            "Waktunya sangat terbatas."
        )
    ),

    Exercise(
        id = "u146_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 喝 醉 了。",
        targetPinyin = "Tā hē zuì le.",
        targetTranslation = "Dia sudah mabuk.",
        correctAnswer = "Dia sudah mabuk.",
        illustrationRes = 0,
        audioToSpeak = "他喝醉了。",
        options = listOf(
            "Dia sudah mabuk.",
            "Akhir pekan saya ajak anak ke museum.",
            "Jangan halangi jalan saya.",
            "Mobil di depan menghalangi jalan."
        )
    ),

    Exercise(
        id = "u146_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan halangi jalan saya.",
        targetHanzi = "别 挡 我 的 路。",
        targetPinyin = "Bié dǎng wǒ de lù.",
        wordChips = listOf("别:Bié", "的:de", "我:wǒ", "路。:lù.", "挡:dǎng"),
        correctAnswer = "别,挡,我,的,路。",
        illustrationRes = 0,
        audioToSpeak = "别挡我的路。"
    ),

    Exercise(
        id = "u146_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sudah mabuk.",
        targetHanzi = "他 喝 醉 了。",
        targetPinyin = "Tā hē zuì le.",
        wordChips = listOf("了。:le.", "他:Tā", "醉:zuì", "喝:hē"),
        correctAnswer = "他,喝,醉,了。",
        audioToSpeak = "他喝醉了。"
    )
)

val bab146Stage7Part2Exercises = listOf(
    Exercise(
        id = "u146_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "醉",
        targetPinyin = "zuì",
        targetTranslation = "Mabuk / terpesona",
        correctAnswer = "Mabuk / terpesona",
        audioToSpeak = "醉",
        pictureOptions = listOf(
            PictureOption("u146_s7_p2_opt1_1", "Mabuk / terpesona", "", R.drawable.art_weather_snow, true),
            PictureOption("u146_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u146_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u146_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u146_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挡",
        targetPinyin = "dǎng",
        targetTranslation = "Menghalangi / memblokir",
        correctAnswer = "Menghalangi / memblokir",
        audioToSpeak = "挡",
        pictureOptions = listOf(
            PictureOption("u146_s7_p2_q2_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u146_s7_p2_q2_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u146_s7_p2_q2_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u146_s7_p2_q2_pc1_opt1", "Menghalangi / memblokir", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u146_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u146_s7_p2_m2_1", "挡", "dǎng", "Menghalangi / memblokir"),
            MatchPairItem("u146_s7_p2_m2_2", "醉", "zuì", "Mabuk / terpesona")
        )
    ),

    Exercise(
        id = "u146_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mabuk / terpesona",
        sentenceWithBlank = "醉 (________)",
        targetHanzi = "醉",
        targetPinyin = "zuì",
        correctAnswer = "zui",
        keyboardKeys = listOf("z", "u", "i", "a", "e", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "醉"
    ),

    Exercise(
        id = "u146_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前面 的 车 挡住 了 路。",
        targetPinyin = "Qiánmiàn de chē dǎngzhù le lù.",
        targetTranslation = "Mobil di depan menghalangi jalan.",
        correctAnswer = "Mobil di depan menghalangi jalan.",
        audioToSpeak = "前面的车挡住了路。",
        options = listOf(
            "Mobil di depan menghalangi jalan.",
            "Kakak laki-laki seorang insinyur.",
            "Waktunya sangat terbatas.",
            "Industri ini punya prospek yang cerah."
        )
    ),

    Exercise(
        id = "u146_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "爸爸 昨晚 喝 得 有点 醉。",
        targetPinyin = "Bàba zuówǎn hē de yǒudiǎn zuì.",
        targetTranslation = "Ayah semalam minum sampai agak mabuk.",
        correctAnswer = "Ayah semalam minum sampai agak mabuk.",
        illustrationRes = 0,
        audioToSpeak = "爸爸昨晚喝得有点醉。",
        options = listOf(
            "Ayah semalam minum sampai agak mabuk.",
            "Jangan halangi jalan saya.",
            "Dia sudah mabuk.",
            "Mobil di depan menghalangi jalan."
        )
    ),

    Exercise(
        id = "u146_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mobil di depan menghalangi jalan.",
        targetHanzi = "前面 的 车 挡住 了 路。",
        targetPinyin = "Qiánmiàn de chē dǎngzhù le lù.",
        wordChips = listOf("车:chē", "路。:lù.", "前面:Qiánmiàn", "了:le", "的:de", "挡住:dǎngzhù"),
        correctAnswer = "前面,的,车,挡住,了,路。",
        illustrationRes = 0,
        audioToSpeak = "前面的车挡住了路。"
    ),

    Exercise(
        id = "u146_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah semalam minum sampai agak mabuk.",
        targetHanzi = "爸爸 昨晚 喝 得 有点 醉。",
        targetPinyin = "Bàba zuówǎn hē de yǒudiǎn zuì.",
        wordChips = listOf("得:de", "有点:yǒudiǎn", "醉。:zuì.", "爸爸:Bàba", "喝:hē", "昨晚:zuówǎn"),
        correctAnswer = "爸爸,昨晚,喝,得,有点,醉。",
        audioToSpeak = "爸爸昨晚喝得有点醉。"
    )
)
