package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab57Stage6Part1Exercises = listOf(
    Exercise(
        id = "u57_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小姑娘很害羞。",
        targetPinyin = "Xiǎo gūniang hěn hàixiū.",
        targetTranslation = "Gadis kecil itu sangat pemalu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("姑娘:gūniang", "害羞。:hàixiū.", "小:Xiǎo", "很:hěn"),
        correctAnswer = "小,姑娘,很,害羞。",
        audioToSpeak = "小姑娘很害羞。"
    ),
    Exercise(
        id = "u57_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "目前一切很好。",
        targetPinyin = "Mùqián yíqiè hěn hǎo.",
        targetTranslation = "Saat ini semuanya sangat baik.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "目前:Mùqián", "好。:hǎo.", "一切:yíqiè"),
        correctAnswer = "目前,一切,很,好。",
        audioToSpeak = "目前一切很好。"
    ),
    Exercise(
        id = "u57_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小姑娘很害羞。",
        targetPinyin = "Xiǎo gūniang hěn hàixiū.",
        targetTranslation = "Gadis kecil itu sangat pemalu.",
        sentenceWithBlank = "____ 姑娘 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小:Xiǎo", "害羞。:hàixiū.", "姑娘:gūniang", "很:hěn"),
        correctAnswer = "小,害羞。",
        audioToSpeak = "小姑娘很害羞。"
    ),
    Exercise(
        id = "u57_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "目前一切很好。",
        targetPinyin = "Mùqián yíqiè hěn hǎo.",
        targetTranslation = "Saat ini semuanya sangat baik.",
        sentenceWithBlank = "____ 一切 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("目前:Mùqián", "好。:hǎo.", "很:hěn", "一切:yíqiè"),
        correctAnswer = "目前,好。",
        audioToSpeak = "目前一切很好。"
    ),
    Exercise(
        id = "u57_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "害羞",
        targetPinyin = "hàixiū",
        targetTranslation = "Pemalu / malu",
        correctAnswer = "Pemalu / malu",
        audioToSpeak = "害羞",
        pictureOptions = listOf(
            PictureOption("u57_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u57_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u57_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u57_s6_p1_opt1_1", "Pemalu / malu", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u57_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "往往",
        targetPinyin = "wǎngwǎng",
        targetTranslation = "Sering kali",
        correctAnswer = "Sering kali",
        audioToSpeak = "往往",
        pictureOptions = listOf(
            PictureOption("u57_s6_p1_opt2_1", "Sering kali", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u57_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u57_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u57_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u57_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "目前",
        targetPinyin = "mùqián",
        targetTranslation = "Saat ini",
        correctAnswer = "Saat ini",
        audioToSpeak = "目前",
        pictureOptions = listOf(
            PictureOption("u57_s6_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u57_s6_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u57_s6_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u57_s6_p1_q3_pc1_opt4", "Saat ini", "", R.drawable.art_pos_front, true)
        )
    ),
    Exercise(
        id = "u57_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s6_p1_m3_1", "害羞", "hàixiū", "Pemalu / malu"),
            MatchPairItem("u57_s6_p1_m3_2", "往往", "wǎngwǎng", "Sering kali"),
            MatchPairItem("u57_s6_p1_m3_3", "目前", "mùqián", "Saat ini")
        )
    ),

    Exercise(
        id = "u57_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pemalu / malu",
        sentenceWithBlank = "害羞 (________)",
        targetHanzi = "害羞",
        targetPinyin = "hàixiū",
        correctAnswer = "haixiu",
        keyboardKeys = listOf("h", "a", "i", "x", "u", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "害羞"
    ),

    Exercise(
        id = "u57_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sering kali",
        sentenceWithBlank = "往往 (________)",
        targetHanzi = "往往",
        targetPinyin = "wǎngwǎng",
        correctAnswer = "wangwang",
        keyboardKeys = listOf("w", "a", "n", "g", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "往往"
    ),

    Exercise(
        id = "u57_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小 姑娘 很 害羞。",
        targetPinyin = "Xiǎo gūniang hěn hàixiū.",
        targetTranslation = "Gadis kecil itu sangat pemalu.",
        correctAnswer = "Gadis kecil itu sangat pemalu.",
        audioToSpeak = "小姑娘很害羞。",
        options = listOf(
            "Gadis kecil itu sangat pemalu.",
            "Tolong hubungi saya besok.",
            "Dia mengundang saya pergi ke rumahnya.",
            "Saya sering menggunakan ponsel untuk menghubungi teman."
        )
    ),

    Exercise(
        id = "u57_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "目前 一切 很 好。",
        targetPinyin = "Mùqián yíqiè hěn hǎo.",
        targetTranslation = "Saat ini semuanya sangat baik.",
        correctAnswer = "Saat ini semuanya sangat baik.",
        illustrationRes = 0,
        audioToSpeak = "目前一切很好。",
        options = listOf(
            "Saat ini semuanya sangat baik.",
            "Gadis kecil itu sangat pemalu.",
            "Saat akhir pekan di sini sering kali ramai orang.",
            "Dia agak pemalu saat berbicara."
        )
    ),

    Exercise(
        id = "u57_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gadis kecil itu sangat pemalu.",
        targetHanzi = "小 姑娘 很 害羞。",
        targetPinyin = "Xiǎo gūniang hěn hàixiū.",
        wordChips = listOf("姑娘:gūniang", "害羞。:hàixiū.", "小:Xiǎo", "很:hěn"),
        correctAnswer = "小,姑娘,很,害羞。",
        illustrationRes = 0,
        audioToSpeak = "小姑娘很害羞。"
    ),

    Exercise(
        id = "u57_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat ini semuanya sangat baik.",
        targetHanzi = "目前 一切 很 好。",
        targetPinyin = "Mùqián yíqiè hěn hǎo.",
        wordChips = listOf("很:hěn", "目前:Mùqián", "好。:hǎo.", "一切:yíqiè"),
        correctAnswer = "目前,一切,很,好。",
        audioToSpeak = "目前一切很好。"
    )
)

val bab57Stage6Part2Exercises = listOf(
    Exercise(
        id = "u57_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "往往",
        targetPinyin = "wǎngwǎng",
        targetTranslation = "Sering kali",
        correctAnswer = "Sering kali",
        audioToSpeak = "往往",
        pictureOptions = listOf(
            PictureOption("u57_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u57_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u57_s6_p2_opt1_1", "Sering kali", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u57_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u57_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "目前",
        targetPinyin = "mùqián",
        targetTranslation = "Saat ini",
        correctAnswer = "Saat ini",
        audioToSpeak = "目前",
        pictureOptions = listOf(
            PictureOption("u57_s6_p2_opt2_1", "Saat ini", "", R.drawable.art_pos_front, true),
            PictureOption("u57_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u57_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u57_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u57_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "害羞",
        targetPinyin = "hàixiū",
        targetTranslation = "Pemalu / malu",
        correctAnswer = "Pemalu / malu",
        audioToSpeak = "害羞",
        pictureOptions = listOf(
            PictureOption("u57_s6_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u57_s6_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u57_s6_p2_q3_pc1_opt3", "Pemalu / malu", "", R.drawable.art_mod_wrong, true),
            PictureOption("u57_s6_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u57_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u57_s6_p2_m3_1", "害羞", "hàixiū", "Pemalu / malu"),
            MatchPairItem("u57_s6_p2_m3_2", "往往", "wǎngwǎng", "Sering kali"),
            MatchPairItem("u57_s6_p2_m3_3", "目前", "mùqián", "Saat ini")
        )
    ),

    Exercise(
        id = "u57_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sering kali",
        sentenceWithBlank = "往往 (________)",
        targetHanzi = "往往",
        targetPinyin = "wǎngwǎng",
        correctAnswer = "wangwang",
        keyboardKeys = listOf("w", "a", "n", "g", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "往往"
    ),

    Exercise(
        id = "u57_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Saat ini",
        sentenceWithBlank = "目前 (________)",
        targetHanzi = "目前",
        targetPinyin = "mùqián",
        correctAnswer = "muqian",
        keyboardKeys = listOf("m", "u", "q", "i", "a", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "目前"
    ),

    Exercise(
        id = "u57_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 这里 往往 有 很多 人。",
        targetPinyin = "Zhōumò zhèlǐ wǎngwǎng yǒu hěnduō rén.",
        targetTranslation = "Saat akhir pekan di sini sering kali ramai orang.",
        correctAnswer = "Saat akhir pekan di sini sering kali ramai orang.",
        audioToSpeak = "周末这里往往有很多人。",
        options = listOf(
            "Saat akhir pekan di sini sering kali ramai orang.",
            "Dia mengundang saya pergi ke rumahnya.",
            "Saya sering menggunakan ponsel untuk menghubungi teman.",
            "Saya sangat mengenal tempat ini."
        )
    ),

    Exercise(
        id = "u57_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 说话 的 时候 有点儿 害羞。",
        targetPinyin = "Tā shuōhuà de shíhou yǒudiǎnr hàixiū.",
        targetTranslation = "Dia agak pemalu saat berbicara.",
        correctAnswer = "Dia agak pemalu saat berbicara.",
        illustrationRes = 0,
        audioToSpeak = "她说话的时候有点儿害羞。",
        options = listOf(
            "Dia agak pemalu saat berbicara.",
            "Saat ini semuanya sangat baik.",
            "Saat akhir pekan di sini sering kali ramai orang.",
            "Siapa yang sedang mengetuk pintu?"
        )
    ),

    Exercise(
        id = "u57_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat akhir pekan di sini sering kali ramai orang.",
        targetHanzi = "周末 这里 往往 有 很多 人。",
        targetPinyin = "Zhōumò zhèlǐ wǎngwǎng yǒu hěnduō rén.",
        wordChips = listOf("这里:zhèlǐ", "很多:hěnduō", "人。:rén.", "有:yǒu", "周末:Zhōumò", "往往:wǎngwǎng"),
        correctAnswer = "周末,这里,往往,有,很多,人。",
        illustrationRes = 0,
        audioToSpeak = "周末这里往往有很多人。"
    ),

    Exercise(
        id = "u57_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia agak pemalu saat berbicara.",
        targetHanzi = "她 说话 的 时候 有点儿 害羞。",
        targetPinyin = "Tā shuōhuà de shíhou yǒudiǎnr hàixiū.",
        wordChips = listOf("她:Tā", "的:de", "说话:shuōhuà", "害羞。:hàixiū.", "时候:shíhou", "有点儿:yǒudiǎnr"),
        correctAnswer = "她,说话,的,时候,有点儿,害羞。",
        audioToSpeak = "她说话的时候有点儿害羞。"
    )
)
