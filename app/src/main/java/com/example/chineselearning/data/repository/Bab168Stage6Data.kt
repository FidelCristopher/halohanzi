package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab168Stage6Part1Exercises = listOf(
    Exercise(
        id = "u168_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你别催我！",
        targetPinyin = "Nǐ bié cuī wǒ!",
        targetTranslation = "Kamu jangan mendesak saya!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("别:bié", "你:Nǐ", "催:cuī", "我！:wǒ!"),
        correctAnswer = "你,别,催,我！",
        audioToSpeak = "你别催我！"
    ),
    Exercise(
        id = "u168_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我也没法儿帮他。",
        targetPinyin = "Wǒ yě méifǎr bāngtā.",
        targetTranslation = "Saya juga tidak punya cara membantunya.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("也:yě", "没法儿:méifǎr", "我:Wǒ", "帮他。:bāngtā."),
        correctAnswer = "我,也,没法儿,帮他。",
        audioToSpeak = "我也没法儿帮他。"
    ),
    Exercise(
        id = "u168_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你别催我！",
        targetPinyin = "Nǐ bié cuī wǒ!",
        targetTranslation = "Kamu jangan mendesak saya!",
        sentenceWithBlank = "____ 别 催 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "我！:wǒ!", "别:bié", "催:cuī"),
        correctAnswer = "你,我！",
        audioToSpeak = "你别催我！"
    ),
    Exercise(
        id = "u168_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我也没法儿帮他。",
        targetPinyin = "Wǒ yě méifǎr bāngtā.",
        targetTranslation = "Saya juga tidak punya cara membantunya.",
        sentenceWithBlank = "____ 也 没法儿 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "帮他。:bāngtā.", "也:yě", "没法儿:méifǎr"),
        correctAnswer = "我,帮他。",
        audioToSpeak = "我也没法儿帮他。"
    ),
    Exercise(
        id = "u168_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "催",
        targetPinyin = "cuī",
        targetTranslation = "Mendesak / menagih",
        correctAnswer = "Mendesak / menagih",
        audioToSpeak = "催",
        pictureOptions = listOf(
            PictureOption("u168_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u168_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u168_s6_p1_opt1_1", "Mendesak / menagih", "", R.drawable.art_weather_snow, true),
            PictureOption("u168_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u168_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "没法儿",
        targetPinyin = "méifǎr",
        targetTranslation = "Tidak ada cara",
        correctAnswer = "Tidak ada cara",
        audioToSpeak = "没法儿",
        pictureOptions = listOf(
            PictureOption("u168_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u168_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u168_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u168_s6_p1_opt2_1", "Tidak ada cara", "", R.drawable.art_person_murid, true)
        )
    ),

    Exercise(
        id = "u168_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反正",
        targetPinyin = "fǎnzhèng",
        targetTranslation = "Bagaimanapun juga",
        correctAnswer = "Bagaimanapun juga",
        audioToSpeak = "反正",
        pictureOptions = listOf(
            PictureOption("u168_s6_p1_q3_pc1_opt3", "Bagaimanapun juga", "", R.drawable.art_work_clipboard, true),
            PictureOption("u168_s6_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u168_s6_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u168_s6_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u168_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s6_p1_m3_1", "催", "cuī", "Mendesak / menagih"),
            MatchPairItem("u168_s6_p1_m3_2", "没法儿", "méifǎr", "Tidak ada cara"),
            MatchPairItem("u168_s6_p1_m3_3", "反正", "fǎnzhèng", "Bagaimanapun juga")
        )
    ),

    Exercise(
        id = "u168_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendesak / menagih",
        sentenceWithBlank = "催 (________)",
        targetHanzi = "催",
        targetPinyin = "cuī",
        correctAnswer = "cui",
        keyboardKeys = listOf("c", "u", "i", "a", "e", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "催"
    ),

    Exercise(
        id = "u168_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tidak ada cara",
        sentenceWithBlank = "没法儿 (________)",
        targetHanzi = "没法儿",
        targetPinyin = "méifǎr",
        correctAnswer = "meifar",
        keyboardKeys = listOf("m", "e", "i", "f", "a", "r", "o", "u", "n", "g", "h", "s"),
        audioToSpeak = "没法儿"
    ),

    Exercise(
        id = "u168_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 别 催 我！",
        targetPinyin = "Nǐ bié cuī wǒ!",
        targetTranslation = "Kamu jangan mendesak saya!",
        correctAnswer = "Kamu jangan mendesak saya!",
        audioToSpeak = "你别催我！",
        options = listOf(
            "Kamu jangan mendesak saya!",
            "Skala perusahaan ini sangat besar.",
            "Bermain gim harus mengikuti aturan permainan.",
            "Skala kegiatan ini sungguh tidak kecil."
        )
    ),

    Exercise(
        id = "u168_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 也 没法儿 帮他。",
        targetPinyin = "Wǒ yě méifǎr bāngtā.",
        targetTranslation = "Saya juga tidak punya cara membantunya.",
        correctAnswer = "Saya juga tidak punya cara membantunya.",
        illustrationRes = 0,
        audioToSpeak = "我也没法儿帮他。",
        options = listOf(
            "Saya juga tidak punya cara membantunya.",
            "Kamu jangan mendesak saya!",
            "Bagaimanapun juga besok libur, kita tidur agak malam.",
            "Ibu terus mendesak saya pulang lebih awal."
        )
    ),

    Exercise(
        id = "u168_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu jangan mendesak saya!",
        targetHanzi = "你 别 催 我！",
        targetPinyin = "Nǐ bié cuī wǒ!",
        wordChips = listOf("别:bié", "你:Nǐ", "催:cuī", "我！:wǒ!"),
        correctAnswer = "你,别,催,我！",
        illustrationRes = 0,
        audioToSpeak = "你别催我！"
    ),

    Exercise(
        id = "u168_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya juga tidak punya cara membantunya.",
        targetHanzi = "我 也 没法儿 帮他。",
        targetPinyin = "Wǒ yě méifǎr bāngtā.",
        wordChips = listOf("也:yě", "没法儿:méifǎr", "我:Wǒ", "帮他。:bāngtā."),
        correctAnswer = "我,也,没法儿,帮他。",
        audioToSpeak = "我也没法儿帮他。"
    )
)

val bab168Stage6Part2Exercises = listOf(
    Exercise(
        id = "u168_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "没法儿",
        targetPinyin = "méifǎr",
        targetTranslation = "Tidak ada cara",
        correctAnswer = "Tidak ada cara",
        audioToSpeak = "没法儿",
        pictureOptions = listOf(
            PictureOption("u168_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u168_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u168_s6_p2_opt1_1", "Tidak ada cara", "", R.drawable.art_person_murid, true),
            PictureOption("u168_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u168_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反正",
        targetPinyin = "fǎnzhèng",
        targetTranslation = "Bagaimanapun juga",
        correctAnswer = "Bagaimanapun juga",
        audioToSpeak = "反正",
        pictureOptions = listOf(
            PictureOption("u168_s6_p2_opt2_1", "Bagaimanapun juga", "", R.drawable.art_work_clipboard, true),
            PictureOption("u168_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u168_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u168_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u168_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "催",
        targetPinyin = "cuī",
        targetTranslation = "Mendesak / menagih",
        correctAnswer = "Mendesak / menagih",
        audioToSpeak = "催",
        pictureOptions = listOf(
            PictureOption("u168_s6_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u168_s6_p2_q3_pc1_opt2", "Mendesak / menagih", "", R.drawable.art_weather_snow, true),
            PictureOption("u168_s6_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u168_s6_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u168_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s6_p2_m3_1", "催", "cuī", "Mendesak / menagih"),
            MatchPairItem("u168_s6_p2_m3_2", "没法儿", "méifǎr", "Tidak ada cara"),
            MatchPairItem("u168_s6_p2_m3_3", "反正", "fǎnzhèng", "Bagaimanapun juga")
        )
    ),

    Exercise(
        id = "u168_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tidak ada cara",
        sentenceWithBlank = "没法儿 (________)",
        targetHanzi = "没法儿",
        targetPinyin = "méifǎr",
        correctAnswer = "meifar",
        keyboardKeys = listOf("m", "e", "i", "f", "a", "r", "o", "u", "n", "g", "h", "s"),
        audioToSpeak = "没法儿"
    ),

    Exercise(
        id = "u168_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bagaimanapun juga",
        sentenceWithBlank = "反正 (________)",
        targetHanzi = "反正",
        targetPinyin = "fǎnzhèng",
        correctAnswer = "fanzheng",
        keyboardKeys = listOf("f", "a", "n", "z", "h", "e", "g", "i", "o", "u", "s", "t"),
        audioToSpeak = "反正"
    ),

    Exercise(
        id = "u168_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "反正 明天 休息， 我们 晚点 睡。",
        targetPinyin = "Fǎnzhèng míngtiān xiūxi, wǒmen wǎndiǎn shuì.",
        targetTranslation = "Bagaimanapun juga besok libur, kita tidur agak malam.",
        correctAnswer = "Bagaimanapun juga besok libur, kita tidur agak malam.",
        audioToSpeak = "反正明天休息，我们晚点睡。",
        options = listOf(
            "Bagaimanapun juga besok libur, kita tidur agak malam.",
            "Bermain gim harus mengikuti aturan permainan.",
            "Skala kegiatan ini sungguh tidak kecil.",
            "Saya kebetulan bertemu teman lama."
        )
    ),

    Exercise(
        id = "u168_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "妈妈 一直 催 我 早点 回家。",
        targetPinyin = "Māma yìzhí cuī wǒ zǎodiǎn huíjiā.",
        targetTranslation = "Ibu terus mendesak saya pulang lebih awal.",
        correctAnswer = "Ibu terus mendesak saya pulang lebih awal.",
        illustrationRes = 0,
        audioToSpeak = "妈妈一直催我早点回家。",
        options = listOf(
            "Ibu terus mendesak saya pulang lebih awal.",
            "Saya juga tidak punya cara membantunya.",
            "Bagaimanapun juga besok libur, kita tidur agak malam.",
            "Dahulu di sini ada sebuah sungai."
        )
    ),

    Exercise(
        id = "u168_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bagaimanapun juga besok libur, kita tidur agak malam.",
        targetHanzi = "反正 明天 休息， 我们 晚点 睡。",
        targetPinyin = "Fǎnzhèng míngtiān xiūxi, wǒmen wǎndiǎn shuì.",
        wordChips = listOf("反正:Fǎnzhèng", "休息，:xiūxi,", "我们:wǒmen", "睡。:shuì.", "明天:míngtiān", "晚点:wǎndiǎn"),
        correctAnswer = "反正,明天,休息，,我们,晚点,睡。",
        illustrationRes = 0,
        audioToSpeak = "反正明天休息，我们晚点睡。"
    ),

    Exercise(
        id = "u168_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu terus mendesak saya pulang lebih awal.",
        targetHanzi = "妈妈 一直 催 我 早点 回家。",
        targetPinyin = "Māma yìzhí cuī wǒ zǎodiǎn huíjiā.",
        wordChips = listOf("早点:zǎodiǎn", "催:cuī", "妈妈:Māma", "回家。:huíjiā.", "一直:yìzhí", "我:wǒ"),
        correctAnswer = "妈妈,一直,催,我,早点,回家。",
        audioToSpeak = "妈妈一直催我早点回家。"
    )
)
