package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab160Stage6Part1Exercises = listOf(
    Exercise(
        id = "u160_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是进口水果。",
        targetPinyin = "Zhè shì jìnkǒu shuǐguǒ.",
        targetTranslation = "Ini adalah buah impor.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("是:shì", "这:Zhè", "进口:jìnkǒu", "水果。:shuǐguǒ."),
        correctAnswer = "这,是,进口,水果。",
        audioToSpeak = "这是进口水果。"
    ),
    Exercise(
        id = "u160_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们一起向前前进。",
        targetPinyin = "Wǒmen yìqǐ xiàngqián qiánjìn.",
        targetTranslation = "Kita bersama-sama maju ke depan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("前进。:qiánjìn.", "我们:Wǒmen", "向前:xiàngqián", "一起:yìqǐ"),
        correctAnswer = "我们,一起,向前,前进。",
        audioToSpeak = "我们一起向前前进。"
    ),
    Exercise(
        id = "u160_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是进口水果。",
        targetPinyin = "Zhè shì jìnkǒu shuǐguǒ.",
        targetTranslation = "Ini adalah buah impor.",
        sentenceWithBlank = "____ 是 进口 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "水果。:shuǐguǒ.", "是:shì", "进口:jìnkǒu"),
        correctAnswer = "这,水果。",
        audioToSpeak = "这是进口水果。"
    ),
    Exercise(
        id = "u160_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们一起向前前进。",
        targetPinyin = "Wǒmen yìqǐ xiàngqián qiánjìn.",
        targetTranslation = "Kita bersama-sama maju ke depan.",
        sentenceWithBlank = "____ 一起 向前 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "前进。:qiánjìn.", "向前:xiàngqián", "一起:yìqǐ"),
        correctAnswer = "我们,前进。",
        audioToSpeak = "我们一起向前前进。"
    ),
    Exercise(
        id = "u160_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进口",
        targetPinyin = "jìnkǒu",
        targetTranslation = "Mengimpor / impor",
        correctAnswer = "Mengimpor / impor",
        audioToSpeak = "进口",
        pictureOptions = listOf(
            PictureOption("u160_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u160_s6_p1_opt1_1", "Mengimpor / impor", "", R.drawable.art_body_mouth, true),
            PictureOption("u160_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u160_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u160_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "引进",
        targetPinyin = "yǐnjìn",
        targetTranslation = "Mendatangkan",
        correctAnswer = "Mendatangkan",
        audioToSpeak = "引进",
        pictureOptions = listOf(
            PictureOption("u160_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u160_s6_p1_opt2_1", "Mendatangkan", "", R.drawable.art_pos_in, true),
            PictureOption("u160_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u160_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u160_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前进",
        targetPinyin = "qiánjìn",
        targetTranslation = "Maju ke depan",
        correctAnswer = "Maju ke depan",
        audioToSpeak = "前进",
        pictureOptions = listOf(
            PictureOption("u160_s6_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u160_s6_p1_q3_pc1_opt4", "Maju ke depan", "", R.drawable.art_pos_front, true),
            PictureOption("u160_s6_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u160_s6_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u160_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s6_p1_m3_1", "进口", "jìnkǒu", "Mengimpor / impor"),
            MatchPairItem("u160_s6_p1_m3_2", "引进", "yǐnjìn", "Mendatangkan"),
            MatchPairItem("u160_s6_p1_m3_3", "前进", "qiánjìn", "Maju ke depan")
        )
    ),

    Exercise(
        id = "u160_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengimpor / impor",
        sentenceWithBlank = "进口 (________)",
        targetHanzi = "进口",
        targetPinyin = "jìnkǒu",
        correctAnswer = "jinkou",
        keyboardKeys = listOf("j", "i", "n", "k", "o", "u", "a", "e", "g", "h", "s", "t"),
        audioToSpeak = "进口"
    ),

    Exercise(
        id = "u160_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendatangkan",
        sentenceWithBlank = "引进 (________)",
        targetHanzi = "引进",
        targetPinyin = "yǐnjìn",
        correctAnswer = "yinjin",
        keyboardKeys = listOf("y", "i", "n", "j", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "引进"
    ),

    Exercise(
        id = "u160_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 是 进口 水果。",
        targetPinyin = "Zhè shì jìnkǒu shuǐguǒ.",
        targetTranslation = "Ini adalah buah impor.",
        correctAnswer = "Ini adalah buah impor.",
        audioToSpeak = "这是进口水果。",
        options = listOf(
            "Ini adalah buah impor.",
            "E-dagang berkembang sangat cepat.",
            "Dia membeli sehelai baju merek terkenal.",
            "Sekarang banyak orang belanja di e-dagang."
        )
    ),

    Exercise(
        id = "u160_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 一起 向前 前进。",
        targetPinyin = "Wǒmen yìqǐ xiàngqián qiánjìn.",
        targetTranslation = "Kita bersama-sama maju ke depan.",
        correctAnswer = "Kita bersama-sama maju ke depan.",
        illustrationRes = 0,
        audioToSpeak = "我们一起向前前进。",
        options = listOf(
            "Kita bersama-sama maju ke depan.",
            "Ini adalah buah impor.",
            "Perusahaan mendatangkan banyak teknologi baru.",
            "Semua orang sedang berusaha maju ke depan."
        )
    ),

    Exercise(
        id = "u160_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah buah impor.",
        targetHanzi = "这 是 进口 水果。",
        targetPinyin = "Zhè shì jìnkǒu shuǐguǒ.",
        wordChips = listOf("是:shì", "这:Zhè", "进口:jìnkǒu", "水果。:shuǐguǒ."),
        correctAnswer = "这,是,进口,水果。",
        illustrationRes = 0,
        audioToSpeak = "这是进口水果。"
    ),

    Exercise(
        id = "u160_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita bersama-sama maju ke depan.",
        targetHanzi = "我们 一起 向前 前进。",
        targetPinyin = "Wǒmen yìqǐ xiàngqián qiánjìn.",
        wordChips = listOf("前进。:qiánjìn.", "我们:Wǒmen", "向前:xiàngqián", "一起:yìqǐ"),
        correctAnswer = "我们,一起,向前,前进。",
        audioToSpeak = "我们一起向前前进。"
    )
)

val bab160Stage6Part2Exercises = listOf(
    Exercise(
        id = "u160_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "引进",
        targetPinyin = "yǐnjìn",
        targetTranslation = "Mendatangkan",
        correctAnswer = "Mendatangkan",
        audioToSpeak = "引进",
        pictureOptions = listOf(
            PictureOption("u160_s6_p2_opt1_1", "Mendatangkan", "", R.drawable.art_pos_in, true),
            PictureOption("u160_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u160_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u160_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u160_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前进",
        targetPinyin = "qiánjìn",
        targetTranslation = "Maju ke depan",
        correctAnswer = "Maju ke depan",
        audioToSpeak = "前进",
        pictureOptions = listOf(
            PictureOption("u160_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u160_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u160_s6_p2_opt2_1", "Maju ke depan", "", R.drawable.art_pos_front, true),
            PictureOption("u160_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u160_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进口",
        targetPinyin = "jìnkǒu",
        targetTranslation = "Mengimpor / impor",
        correctAnswer = "Mengimpor / impor",
        audioToSpeak = "进口",
        pictureOptions = listOf(
            PictureOption("u160_s6_p2_q3_pc1_opt3", "Mengimpor / impor", "", R.drawable.art_body_mouth, true),
            PictureOption("u160_s6_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u160_s6_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u160_s6_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u160_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u160_s6_p2_m3_1", "进口", "jìnkǒu", "Mengimpor / impor"),
            MatchPairItem("u160_s6_p2_m3_2", "引进", "yǐnjìn", "Mendatangkan"),
            MatchPairItem("u160_s6_p2_m3_3", "前进", "qiánjìn", "Maju ke depan")
        )
    ),

    Exercise(
        id = "u160_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mendatangkan",
        sentenceWithBlank = "引进 (________)",
        targetHanzi = "引进",
        targetPinyin = "yǐnjìn",
        correctAnswer = "yinjin",
        keyboardKeys = listOf("y", "i", "n", "j", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "引进"
    ),

    Exercise(
        id = "u160_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Maju ke depan",
        sentenceWithBlank = "前进 (________)",
        targetHanzi = "前进",
        targetPinyin = "qiánjìn",
        correctAnswer = "qianjin",
        keyboardKeys = listOf("q", "i", "a", "n", "j", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "前进"
    ),

    Exercise(
        id = "u160_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 引进了 很 多 新 技术。",
        targetPinyin = "Gōngsī yǐnjìnle hěn duō xīn jìshù.",
        targetTranslation = "Perusahaan mendatangkan banyak teknologi baru.",
        correctAnswer = "Perusahaan mendatangkan banyak teknologi baru.",
        audioToSpeak = "公司引进了很多新技术。",
        options = listOf(
            "Perusahaan mendatangkan banyak teknologi baru.",
            "Dia membeli sehelai baju merek terkenal.",
            "Sekarang banyak orang belanja di e-dagang.",
            "Dia adalah klien penting."
        )
    ),

    Exercise(
        id = "u160_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 都 在 努力 往前 前进。",
        targetPinyin = "Dàjiā dōu zài nǔlì wǎngqián qiánjìn.",
        targetTranslation = "Semua orang sedang berusaha maju ke depan.",
        correctAnswer = "Semua orang sedang berusaha maju ke depan.",
        illustrationRes = 0,
        audioToSpeak = "大家都在努力往前前进。",
        options = listOf(
            "Semua orang sedang berusaha maju ke depan.",
            "Kita bersama-sama maju ke depan.",
            "Perusahaan mendatangkan banyak teknologi baru.",
            "Olahraga mendorong kesehatan tubuh."
        )
    ),

    Exercise(
        id = "u160_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan mendatangkan banyak teknologi baru.",
        targetHanzi = "公司 引进了 很 多 新 技术。",
        targetPinyin = "Gōngsī yǐnjìnle hěn duō xīn jìshù.",
        wordChips = listOf("多:duō", "很:hěn", "引进了:yǐnjìnle", "新:xīn", "公司:Gōngsī", "技术。:jìshù."),
        correctAnswer = "公司,引进了,很,多,新,技术。",
        illustrationRes = 0,
        audioToSpeak = "公司引进了很多新技术。"
    ),

    Exercise(
        id = "u160_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang sedang berusaha maju ke depan.",
        targetHanzi = "大家 都 在 努力 往前 前进。",
        targetPinyin = "Dàjiā dōu zài nǔlì wǎngqián qiánjìn.",
        wordChips = listOf("在:zài", "努力:nǔlì", "往前:wǎngqián", "都:dōu", "大家:Dàjiā", "前进。:qiánjìn."),
        correctAnswer = "大家,都,在,努力,往前,前进。",
        audioToSpeak = "大家都在努力往前前进。"
    )
)
