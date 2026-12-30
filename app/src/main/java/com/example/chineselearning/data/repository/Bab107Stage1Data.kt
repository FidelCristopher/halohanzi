package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab107Stage1Part1Exercises = listOf(
    Exercise(
        id = "u107_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她对我微笑。",
        targetPinyin = "Tā duì wǒ wēixiào.",
        targetTranslation = "Dia tersenyum kepadaku.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("对:duì", "我:wǒ", "她:Tā", "微笑。:wēixiào."),
        correctAnswer = "她,对,我,微笑。",
        audioToSpeak = "她对我微笑。"
    ),
    Exercise(
        id = "u107_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你的表情很开心。",
        targetPinyin = "Nǐde biǎoqíng hěn kāixīn.",
        targetTranslation = "Ekspresi wajahmu sangat gembira.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "你的:Nǐde", "表情:biǎoqíng", "开心。:kāixīn."),
        correctAnswer = "你的,表情,很,开心。",
        audioToSpeak = "你的表情很开心。"
    ),
    Exercise(
        id = "u107_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她对我微笑。",
        targetPinyin = "Tā duì wǒ wēixiào.",
        targetTranslation = "Dia tersenyum kepadaku.",
        sentenceWithBlank = "____ 对 我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "微笑。:wēixiào.", "对:duì", "我:wǒ"),
        correctAnswer = "她,微笑。",
        audioToSpeak = "她对我微笑。"
    ),
    Exercise(
        id = "u107_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你的表情很开心。",
        targetPinyin = "Nǐde biǎoqíng hěn kāixīn.",
        targetTranslation = "Ekspresi wajahmu sangat gembira.",
        sentenceWithBlank = "____ 表情 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你的:Nǐde", "开心。:kāixīn.", "很:hěn", "表情:biǎoqíng"),
        correctAnswer = "你的,开心。",
        audioToSpeak = "你的表情很开心。"
    ),
    Exercise(
        id = "u107_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "微笑",
        targetPinyin = "wēixiào",
        targetTranslation = "Tersenyum / senyuman",
        correctAnswer = "Tersenyum / senyuman",
        audioToSpeak = "微笑",
        pictureOptions = listOf(
            PictureOption("u107_s1_p1_opt1_1", "Tersenyum / senyuman", "", R.drawable.art_body_face, true),
            PictureOption("u107_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u107_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u107_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u107_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表情",
        targetPinyin = "biǎoqíng",
        targetTranslation = "Ekspresi wajah",
        correctAnswer = "Ekspresi wajah",
        audioToSpeak = "表情",
        pictureOptions = listOf(
            PictureOption("u107_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u107_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u107_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u107_s1_p1_opt2_1", "Ekspresi wajah", "", R.drawable.art_body_face, true)
        )
    ),

    Exercise(
        id = "u107_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "惊喜",
        targetPinyin = "jīngxǐ",
        targetTranslation = "Kejutan menyenangkan",
        correctAnswer = "Kejutan menyenangkan",
        audioToSpeak = "惊喜",
        pictureOptions = listOf(
            PictureOption("u107_s1_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u107_s1_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u107_s1_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u107_s1_p1_q3_pc1_opt1", "Kejutan menyenangkan", "", R.drawable.art_trophy_celebration, true)
        )
    ),
    Exercise(
        id = "u107_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s1_p1_m3_1", "微笑", "wēixiào", "Tersenyum / senyuman"),
            MatchPairItem("u107_s1_p1_m3_2", "表情", "biǎoqíng", "Ekspresi wajah"),
            MatchPairItem("u107_s1_p1_m3_3", "惊喜", "jīngxǐ", "Kejutan menyenangkan")
        )
    ),

    Exercise(
        id = "u107_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Tersenyum / senyuman",
        sentenceWithBlank = "微笑 (________)",
        targetHanzi = "微笑",
        targetPinyin = "wēixiào",
        correctAnswer = "weixiao",
        keyboardKeys = listOf("w", "e", "i", "x", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "微笑"
    ),

    Exercise(
        id = "u107_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ekspresi wajah",
        sentenceWithBlank = "表情 (________)",
        targetHanzi = "表情",
        targetPinyin = "biǎoqíng",
        correctAnswer = "biaoqing",
        keyboardKeys = listOf("b", "i", "a", "o", "q", "n", "g", "e", "u", "h", "s", "t"),
        audioToSpeak = "表情"
    ),

    Exercise(
        id = "u107_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 对 我 微笑。",
        targetPinyin = "Tā duì wǒ wēixiào.",
        targetTranslation = "Dia tersenyum kepadaku.",
        correctAnswer = "Dia tersenyum kepadaku.",
        audioToSpeak = "她对我微笑。",
        options = listOf(
            "Dia tersenyum kepadaku.",
            "Musim semi sangat hangat.",
            "Dia orang yang suka menolong.",
            "Semua orang menyambut teman sekelas baru dengan meriah."
        )
    ),

    Exercise(
        id = "u107_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你的 表情 很 开心。",
        targetPinyin = "Nǐde biǎoqíng hěn kāixīn.",
        targetTranslation = "Ekspresi wajahmu sangat gembira.",
        correctAnswer = "Ekspresi wajahmu sangat gembira.",
        illustrationRes = 0,
        audioToSpeak = "你的表情很开心。",
        options = listOf(
            "Ekspresi wajahmu sangat gembira.",
            "Semua orang menyambut teman sekelas baru dengan meriah.",
            "Orang-orang di sini semuanya sangat ramah.",
            "Dia sangat optimis."
        )
    ),

    Exercise(
        id = "u107_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia tersenyum kepadaku.",
        targetHanzi = "她 对 我 微笑。",
        targetPinyin = "Tā duì wǒ wēixiào.",
        wordChips = listOf("对:duì", "我:wǒ", "她:Tā", "微笑。:wēixiào."),
        correctAnswer = "她,对,我,微笑。",
        illustrationRes = 0,
        audioToSpeak = "她对我微笑。"
    ),

    Exercise(
        id = "u107_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ekspresi wajahmu sangat gembira.",
        targetHanzi = "你的 表情 很 开心。",
        targetPinyin = "Nǐde biǎoqíng hěn kāixīn.",
        wordChips = listOf("很:hěn", "你的:Nǐde", "表情:biǎoqíng", "开心。:kāixīn."),
        correctAnswer = "你的,表情,很,开心。",
        audioToSpeak = "你的表情很开心。"
    )
)

val bab107Stage1Part2Exercises = listOf(
    Exercise(
        id = "u107_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表情",
        targetPinyin = "biǎoqíng",
        targetTranslation = "Ekspresi wajah",
        correctAnswer = "Ekspresi wajah",
        audioToSpeak = "表情",
        pictureOptions = listOf(
            PictureOption("u107_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u107_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u107_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u107_s1_p2_opt1_1", "Ekspresi wajah", "", R.drawable.art_body_face, true)
        )
    ),

    Exercise(
        id = "u107_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "惊喜",
        targetPinyin = "jīngxǐ",
        targetTranslation = "Kejutan menyenangkan",
        correctAnswer = "Kejutan menyenangkan",
        audioToSpeak = "惊喜",
        pictureOptions = listOf(
            PictureOption("u107_s1_p2_opt2_1", "Kejutan menyenangkan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u107_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u107_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u107_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u107_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "微笑",
        targetPinyin = "wēixiào",
        targetTranslation = "Tersenyum / senyuman",
        correctAnswer = "Tersenyum / senyuman",
        audioToSpeak = "微笑",
        pictureOptions = listOf(
            PictureOption("u107_s1_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u107_s1_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u107_s1_p2_q3_pc1_opt3", "Tersenyum / senyuman", "", R.drawable.art_body_face, true),
            PictureOption("u107_s1_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u107_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s1_p2_m3_1", "微笑", "wēixiào", "Tersenyum / senyuman"),
            MatchPairItem("u107_s1_p2_m3_2", "表情", "biǎoqíng", "Ekspresi wajah"),
            MatchPairItem("u107_s1_p2_m3_3", "惊喜", "jīngxǐ", "Kejutan menyenangkan")
        )
    ),

    Exercise(
        id = "u107_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ekspresi wajah",
        sentenceWithBlank = "表情 (________)",
        targetHanzi = "表情",
        targetPinyin = "biǎoqíng",
        correctAnswer = "biaoqing",
        keyboardKeys = listOf("b", "i", "a", "o", "q", "n", "g", "e", "u", "h", "s", "t"),
        audioToSpeak = "表情"
    ),

    Exercise(
        id = "u107_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kejutan menyenangkan",
        sentenceWithBlank = "惊喜 (________)",
        targetHanzi = "惊喜",
        targetPinyin = "jīngxǐ",
        correctAnswer = "jingxi",
        keyboardKeys = listOf("j", "i", "n", "g", "x", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "惊喜"
    ),

    Exercise(
        id = "u107_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这份 礼物 真 是 大 惊喜！",
        targetPinyin = "Zhèfèn lǐwù zhēn shì dà jīngxǐ!",
        targetTranslation = "Hadiah ini sungguh kejutan besar yang menyenangkan!",
        correctAnswer = "Hadiah ini sungguh kejutan besar yang menyenangkan!",
        audioToSpeak = "这份礼物真是大惊喜！",
        options = listOf(
            "Hadiah ini sungguh kejutan besar yang menyenangkan!",
            "Dia orang yang suka menolong.",
            "Semua orang menyambut teman sekelas baru dengan meriah.",
            "Orang-orang di sini semuanya sangat ramah."
        )
    ),

    Exercise(
        id = "u107_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 微笑 着 看 着 我们。",
        targetPinyin = "Lǎoshī wēixiào zhe kàn zhe wǒmen.",
        targetTranslation = "Guru memandang kami sambil tersenyum.",
        correctAnswer = "Guru memandang kami sambil tersenyum.",
        illustrationRes = 0,
        audioToSpeak = "老师微笑着看着我们。",
        options = listOf(
            "Guru memandang kami sambil tersenyum.",
            "Orang-orang di sini semuanya sangat ramah.",
            "Dia sangat optimis.",
            "Pandangan ini sangat objektif."
        )
    ),

    Exercise(
        id = "u107_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hadiah ini sungguh kejutan besar yang menyenangkan!",
        targetHanzi = "这份 礼物 真 是 大 惊喜！",
        targetPinyin = "Zhèfèn lǐwù zhēn shì dà jīngxǐ!",
        wordChips = listOf("是:shì", "惊喜！:jīngxǐ!", "真:zhēn", "大:dà", "礼物:lǐwù", "这份:Zhèfèn"),
        correctAnswer = "这份,礼物,真,是,大,惊喜！",
        illustrationRes = 0,
        audioToSpeak = "这份礼物真是大惊喜！"
    ),

    Exercise(
        id = "u107_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru memandang kami sambil tersenyum.",
        targetHanzi = "老师 微笑 着 看 着 我们。",
        targetPinyin = "Lǎoshī wēixiào zhe kàn zhe wǒmen.",
        wordChips = listOf("老师:Lǎoshī", "看:kàn", "我们。:wǒmen.", "微笑:wēixiào", "着:zhe", "着:zhe"),
        correctAnswer = "老师,微笑,着,看,着,我们。",
        audioToSpeak = "老师微笑着看着我们。"
    )
)
