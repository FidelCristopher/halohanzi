package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab97Stage6Part1Exercises = listOf(
    Exercise(
        id = "u97_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "真抱歉，我晚了。",
        targetPinyin = "Zhēn bàoqiàn, wǒ wǎn le.",
        targetTranslation = "Sungguh maaf, aku terlambat.",
        dialogueSpeakerText = "没关系！",
        dialogueSpeakerPinyin = "Méi guānxi!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("抱歉，:bàoqiàn,", "我:wǒ", "了。:le.", "晚:wǎn", "真:Zhēn"),
        correctAnswer = "真,抱歉，,我,晚,了。",
        audioToSpeak = "真抱歉，我晚了。"
    ),
    Exercise(
        id = "u97_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老师说话很幽默。",
        targetPinyin = "Lǎoshī shuōhuà hěn yōumò.",
        targetTranslation = "Cara bicara guru sangat humoris.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("说话:shuōhuà", "老师:Lǎoshī", "很:hěn", "幽默。:yōumò."),
        correctAnswer = "老师,说话,很,幽默。",
        audioToSpeak = "老师说话很幽默。"
    ),
    Exercise(
        id = "u97_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "真抱歉，我晚了。",
        targetPinyin = "Zhēn bàoqiàn, wǒ wǎn le.",
        targetTranslation = "Sungguh maaf, aku terlambat.",
        sentenceWithBlank = "____ 抱歉， 我 晚 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("真:Zhēn", "了。:le.", "抱歉，:bàoqiàn,", "我:wǒ"),
        correctAnswer = "真,了。",
        audioToSpeak = "真抱歉，我晚了。"
    ),
    Exercise(
        id = "u97_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老师说话很幽默。",
        targetPinyin = "Lǎoshī shuōhuà hěn yōumò.",
        targetTranslation = "Cara bicara guru sangat humoris.",
        sentenceWithBlank = "____ 说话 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老师:Lǎoshī", "幽默。:yōumò.", "说话:shuōhuà", "很:hěn"),
        correctAnswer = "老师,幽默。",
        audioToSpeak = "老师说话很幽默。"
    ),
    Exercise(
        id = "u97_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抱歉",
        targetPinyin = "bàoqiàn",
        targetTranslation = "Mohon maaf",
        correctAnswer = "Mohon maaf",
        audioToSpeak = "抱歉",
        pictureOptions = listOf(
            PictureOption("u97_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u97_s6_p1_opt1_1", "Mohon maaf", "", R.drawable.art_expr_oops_sorry, true),
            PictureOption("u97_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u97_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u97_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "幽默",
        targetPinyin = "yōumò",
        targetTranslation = "Humoris / jenaka",
        correctAnswer = "Humoris / jenaka",
        audioToSpeak = "幽默",
        pictureOptions = listOf(
            PictureOption("u97_s6_p1_opt2_1", "Humoris / jenaka", "", R.drawable.art_etq_bow, true),
            PictureOption("u97_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u97_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u97_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u97_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "响",
        targetPinyin = "xiǎng",
        targetTranslation = "Berbunyi / nyaring",
        correctAnswer = "Berbunyi / nyaring",
        audioToSpeak = "响",
        pictureOptions = listOf(
            PictureOption("u97_s6_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u97_s6_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u97_s6_p1_q3_pc1_opt4", "Berbunyi / nyaring", "", R.drawable.art_gram_future, true),
            PictureOption("u97_s6_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u97_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s6_p1_m3_1", "抱歉", "bàoqiàn", "Mohon maaf"),
            MatchPairItem("u97_s6_p1_m3_2", "幽默", "yōumò", "Humoris / jenaka"),
            MatchPairItem("u97_s6_p1_m3_3", "响", "xiǎng", "Berbunyi / nyaring")
        )
    ),

    Exercise(
        id = "u97_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mohon maaf",
        sentenceWithBlank = "抱歉 (________)",
        targetHanzi = "抱歉",
        targetPinyin = "bàoqiàn",
        correctAnswer = "baoqian",
        keyboardKeys = listOf("b", "a", "o", "q", "i", "n", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "抱歉"
    ),

    Exercise(
        id = "u97_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Humoris / jenaka",
        sentenceWithBlank = "幽默 (________)",
        targetHanzi = "幽默",
        targetPinyin = "yōumò",
        correctAnswer = "youmo",
        keyboardKeys = listOf("y", "o", "u", "m", "a", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "幽默"
    ),

    Exercise(
        id = "u97_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "真 抱歉， 我 晚 了。",
        targetPinyin = "Zhēn bàoqiàn, wǒ wǎn le.",
        targetTranslation = "Sungguh maaf, aku terlambat.",
        correctAnswer = "Sungguh maaf, aku terlambat.",
        audioToSpeak = "真抱歉，我晚了。",
        options = listOf(
            "Sungguh maaf, aku terlambat.",
            "Mereka adalah saudara yang akrab.",
            "Hari ini total ada dua puluh orang yang datang.",
            "Kami dua bersaudara tinggal bersama."
        )
    ),

    Exercise(
        id = "u97_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 说话 很 幽默。",
        targetPinyin = "Lǎoshī shuōhuà hěn yōumò.",
        targetTranslation = "Cara bicara guru sangat humoris.",
        correctAnswer = "Cara bicara guru sangat humoris.",
        illustrationRes = 0,
        audioToSpeak = "老师说话很幽默。",
        options = listOf(
            "Cara bicara guru sangat humoris.",
            "Sungguh maaf, aku terlambat.",
            "Ponselmu berbunyi, cepat angkat.",
            "Semua orang suka orang yang humoris."
        )
    ),

    Exercise(
        id = "u97_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sungguh maaf, aku terlambat.",
        targetHanzi = "真 抱歉， 我 晚 了。",
        targetPinyin = "Zhēn bàoqiàn, wǒ wǎn le.",
        wordChips = listOf("抱歉，:bàoqiàn,", "我:wǒ", "了。:le.", "晚:wǎn", "真:Zhēn"),
        correctAnswer = "真,抱歉，,我,晚,了。",
        illustrationRes = 0,
        audioToSpeak = "真抱歉，我晚了。"
    ),

    Exercise(
        id = "u97_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cara bicara guru sangat humoris.",
        targetHanzi = "老师 说话 很 幽默。",
        targetPinyin = "Lǎoshī shuōhuà hěn yōumò.",
        wordChips = listOf("说话:shuōhuà", "老师:Lǎoshī", "很:hěn", "幽默。:yōumò."),
        correctAnswer = "老师,说话,很,幽默。",
        audioToSpeak = "老师说话很幽默。"
    )
)

val bab97Stage6Part2Exercises = listOf(
    Exercise(
        id = "u97_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "幽默",
        targetPinyin = "yōumò",
        targetTranslation = "Humoris / jenaka",
        correctAnswer = "Humoris / jenaka",
        audioToSpeak = "幽默",
        pictureOptions = listOf(
            PictureOption("u97_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u97_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u97_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u97_s6_p2_opt1_1", "Humoris / jenaka", "", R.drawable.art_gram_compare_scale, true)
        )
    ),

    Exercise(
        id = "u97_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "响",
        targetPinyin = "xiǎng",
        targetTranslation = "Berbunyi / nyaring",
        correctAnswer = "Berbunyi / nyaring",
        audioToSpeak = "响",
        pictureOptions = listOf(
            PictureOption("u97_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u97_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u97_s6_p2_opt2_1", "Berbunyi / nyaring", "", R.drawable.art_gram_future, true),
            PictureOption("u97_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u97_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抱歉",
        targetPinyin = "bàoqiàn",
        targetTranslation = "Mohon maaf",
        correctAnswer = "Mohon maaf",
        audioToSpeak = "抱歉",
        pictureOptions = listOf(
            PictureOption("u97_s6_p2_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u97_s6_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u97_s6_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u97_s6_p2_q3_pc1_opt4", "Mohon maaf", "", R.drawable.art_expr_oops_sorry, true)
        )
    ),
    Exercise(
        id = "u97_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u97_s6_p2_m3_1", "抱歉", "bàoqiàn", "Mohon maaf"),
            MatchPairItem("u97_s6_p2_m3_2", "幽默", "yōumò", "Humoris / jenaka"),
            MatchPairItem("u97_s6_p2_m3_3", "响", "xiǎng", "Berbunyi / nyaring")
        )
    ),

    Exercise(
        id = "u97_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Humoris / jenaka",
        sentenceWithBlank = "幽默 (________)",
        targetHanzi = "幽默",
        targetPinyin = "yōumò",
        correctAnswer = "youmo",
        keyboardKeys = listOf("y", "o", "u", "m", "a", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "幽默"
    ),

    Exercise(
        id = "u97_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berbunyi / nyaring",
        sentenceWithBlank = "响 (________)",
        targetHanzi = "响",
        targetPinyin = "xiǎng",
        correctAnswer = "xiang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "响"
    ),

    Exercise(
        id = "u97_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你的 手机 响 了， 快 接吧。",
        targetPinyin = "Nǐde shǒujī xiǎng le, kuài jiēba.",
        targetTranslation = "Ponselmu berbunyi, cepat angkat.",
        correctAnswer = "Ponselmu berbunyi, cepat angkat.",
        audioToSpeak = "你的手机响了，快接吧。",
        options = listOf(
            "Ponselmu berbunyi, cepat angkat.",
            "Hari ini total ada dua puluh orang yang datang.",
            "Kami dua bersaudara tinggal bersama.",
            "Aku biasanya sangat sibuk."
        )
    ),

    Exercise(
        id = "u97_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 都 喜欢 幽默 的 人。",
        targetPinyin = "Dàjiā dōu xǐhuan yōumò de rén.",
        targetTranslation = "Semua orang suka orang yang humoris.",
        correctAnswer = "Semua orang suka orang yang humoris.",
        illustrationRes = 0,
        audioToSpeak = "大家都喜欢幽默的人。",
        options = listOf(
            "Semua orang suka orang yang humoris.",
            "Cara bicara guru sangat humoris.",
            "Ponselmu berbunyi, cepat angkat.",
            "Cuaca hari ini sangat hangat."
        )
    ),

    Exercise(
        id = "u97_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ponselmu berbunyi, cepat angkat.",
        targetHanzi = "你的 手机 响 了， 快 接吧。",
        targetPinyin = "Nǐde shǒujī xiǎng le, kuài jiēba.",
        wordChips = listOf("手机:shǒujī", "响:xiǎng", "你的:Nǐde", "了，:le,", "快:kuài", "接吧。:jiēba."),
        correctAnswer = "你的,手机,响,了，,快,接吧。",
        illustrationRes = 0,
        audioToSpeak = "你的手机响了，快接吧。"
    ),

    Exercise(
        id = "u97_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang suka orang yang humoris.",
        targetHanzi = "大家 都 喜欢 幽默 的 人。",
        targetPinyin = "Dàjiā dōu xǐhuan yōumò de rén.",
        wordChips = listOf("幽默:yōumò", "的:de", "喜欢:xǐhuan", "人。:rén.", "都:dōu", "大家:Dàjiā"),
        correctAnswer = "大家,都,喜欢,幽默,的,人。",
        audioToSpeak = "大家都喜欢幽默的人。"
    )
)
