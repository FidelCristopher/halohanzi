package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab85Stage6Part1Exercises = listOf(
    Exercise(
        id = "u85_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "学校对面是公园。",
        targetPinyin = "Xuéxiào duìmiàn shì gōngyuán.",
        targetTranslation = "Di seberang sekolah adalah taman.",
        dialogueSpeakerText = "请注意前方车辆。",
        dialogueSpeakerPinyin = "Qǐng zhùyì qiánfāng chēliàng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("学校:Xuéxiào", "是:shì", "对面:duìmiàn", "公园。:gōngyuán."),
        correctAnswer = "学校,对面,是,公园。",
        audioToSpeak = "学校对面是公园。"
    ),
    Exercise(
        id = "u85_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请注意前方车辆。",
        targetPinyin = "Qǐng zhùyì qiánfāng chēliàng.",
        targetTranslation = "Harap perhatikan kendaraan di depan.",
        dialogueSpeakerText = "学校对面是公园。",
        dialogueSpeakerPinyin = "Xuéxiào duìmiàn shì gōngyuán.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("车辆。:chēliàng.", "请:Qǐng", "前方:qiánfāng", "注意:zhùyì"),
        correctAnswer = "请,注意,前方,车辆。",
        audioToSpeak = "请注意前方车辆。"
    ),
    Exercise(
        id = "u85_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "学校对面是公园。",
        targetPinyin = "Xuéxiào duìmiàn shì gōngyuán.",
        targetTranslation = "Di seberang sekolah adalah taman.",
        sentenceWithBlank = "____ 对面 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("学校:Xuéxiào", "公园。:gōngyuán.", "是:shì", "对面:duìmiàn"),
        correctAnswer = "学校,公园。",
        audioToSpeak = "学校对面是公园。"
    ),
    Exercise(
        id = "u85_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请注意前方车辆。",
        targetPinyin = "Qǐng zhùyì qiánfāng chēliàng.",
        targetTranslation = "Harap perhatikan kendaraan di depan.",
        sentenceWithBlank = "____ 注意 前方 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "车辆。:chēliàng.", "前方:qiánfāng", "注意:zhùyì"),
        correctAnswer = "请,车辆。",
        audioToSpeak = "请注意前方车辆。"
    ),
    Exercise(
        id = "u85_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前方",
        targetPinyin = "qiánfāng",
        targetTranslation = "Bagian depan",
        correctAnswer = "Bagian depan",
        audioToSpeak = "前方",
        pictureOptions = listOf(
            PictureOption("u85_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u85_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u85_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u85_s6_p1_opt1_1", "Bagian depan", "", R.drawable.art_pos_front, true)
        )
    ),

    Exercise(
        id = "u85_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对面",
        targetPinyin = "duìmiàn",
        targetTranslation = "Seberang / hadapan",
        correctAnswer = "Seberang / hadapan",
        audioToSpeak = "对面",
        pictureOptions = listOf(
            PictureOption("u85_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u85_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u85_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u85_s6_p1_opt2_1", "Seberang / hadapan", "", R.drawable.art_food_noodles, true)
        )
    ),

    Exercise(
        id = "u85_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "距离",
        targetPinyin = "jùlí",
        targetTranslation = "Jarak",
        correctAnswer = "Jarak",
        audioToSpeak = "距离",
        pictureOptions = listOf(
            PictureOption("u85_s6_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u85_s6_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u85_s6_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u85_s6_p1_q3_pc1_opt3", "Jarak", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),
    Exercise(
        id = "u85_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s6_p1_m3_1", "前方", "qiánfāng", "Bagian depan"),
            MatchPairItem("u85_s6_p1_m3_2", "对面", "duìmiàn", "Seberang / hadapan"),
            MatchPairItem("u85_s6_p1_m3_3", "距离", "jùlí", "Jarak")
        )
    ),

    Exercise(
        id = "u85_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bagian depan",
        sentenceWithBlank = "前方 (________)",
        targetHanzi = "前方",
        targetPinyin = "qiánfāng",
        correctAnswer = "qianfang",
        keyboardKeys = listOf("q", "i", "a", "n", "f", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "前方"
    ),

    Exercise(
        id = "u85_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Seberang / hadapan",
        sentenceWithBlank = "对面 (________)",
        targetHanzi = "对面",
        targetPinyin = "duìmiàn",
        correctAnswer = "duimian",
        keyboardKeys = listOf("d", "u", "i", "m", "a", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "对面"
    ),

    Exercise(
        id = "u85_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 对面 是 公园。",
        targetPinyin = "Xuéxiào duìmiàn shì gōngyuán.",
        targetTranslation = "Di seberang sekolah adalah taman.",
        correctAnswer = "Di seberang sekolah adalah taman.",
        audioToSpeak = "学校对面是公园。",
        options = listOf(
            "Di seberang sekolah adalah taman.",
            "Di dalam hutan ada banyak pohon.",
            "Air sungai besar ini sangat jernih.",
            "Kita harus melindungi lautan dan hutan."
        )
    ),

    Exercise(
        id = "u85_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 注意 前方 车辆。",
        targetPinyin = "Qǐng zhùyì qiánfāng chēliàng.",
        targetTranslation = "Harap perhatikan kendaraan di depan.",
        correctAnswer = "Harap perhatikan kendaraan di depan.",
        illustrationRes = 0,
        audioToSpeak = "请注意前方车辆。",
        options = listOf(
            "Harap perhatikan kendaraan di depan.",
            "Di seberang sekolah adalah taman.",
            "Rumah saya berjarak sangat dekat dengan kantor.",
            "Bank berada tepat di seberang supermarket."
        )
    ),

    Exercise(
        id = "u85_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di seberang sekolah adalah taman.",
        targetHanzi = "学校 对面 是 公园。",
        targetPinyin = "Xuéxiào duìmiàn shì gōngyuán.",
        wordChips = listOf("学校:Xuéxiào", "是:shì", "对面:duìmiàn", "公园。:gōngyuán."),
        correctAnswer = "学校,对面,是,公园。",
        illustrationRes = 0,
        audioToSpeak = "学校对面是公园。"
    ),

    Exercise(
        id = "u85_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap perhatikan kendaraan di depan.",
        targetHanzi = "请 注意 前方 车辆。",
        targetPinyin = "Qǐng zhùyì qiánfāng chēliàng.",
        wordChips = listOf("车辆。:chēliàng.", "请:Qǐng", "前方:qiánfāng", "注意:zhùyì"),
        correctAnswer = "请,注意,前方,车辆。",
        audioToSpeak = "请注意前方车辆。"
    )
)

val bab85Stage6Part2Exercises = listOf(
    Exercise(
        id = "u85_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对面",
        targetPinyin = "duìmiàn",
        targetTranslation = "Seberang / hadapan",
        correctAnswer = "Seberang / hadapan",
        audioToSpeak = "对面",
        pictureOptions = listOf(
            PictureOption("u85_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u85_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u85_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u85_s6_p2_opt1_1", "Seberang / hadapan", "", R.drawable.art_food_noodles, true)
        )
    ),

    Exercise(
        id = "u85_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "距离",
        targetPinyin = "jùlí",
        targetTranslation = "Jarak",
        correctAnswer = "Jarak",
        audioToSpeak = "距离",
        pictureOptions = listOf(
            PictureOption("u85_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u85_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u85_s6_p2_opt2_1", "Jarak", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u85_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u85_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前方",
        targetPinyin = "qiánfāng",
        targetTranslation = "Bagian depan",
        correctAnswer = "Bagian depan",
        audioToSpeak = "前方",
        pictureOptions = listOf(
            PictureOption("u85_s6_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u85_s6_p2_q3_pc1_opt1", "Bagian depan", "", R.drawable.art_pos_front, true),
            PictureOption("u85_s6_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u85_s6_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u85_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s6_p2_m3_1", "前方", "qiánfāng", "Bagian depan"),
            MatchPairItem("u85_s6_p2_m3_2", "对面", "duìmiàn", "Seberang / hadapan"),
            MatchPairItem("u85_s6_p2_m3_3", "距离", "jùlí", "Jarak")
        )
    ),

    Exercise(
        id = "u85_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Seberang / hadapan",
        sentenceWithBlank = "对面 (________)",
        targetHanzi = "对面",
        targetPinyin = "duìmiàn",
        correctAnswer = "duimian",
        keyboardKeys = listOf("d", "u", "i", "m", "a", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "对面"
    ),

    Exercise(
        id = "u85_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Jarak",
        sentenceWithBlank = "距离 (________)",
        targetHanzi = "距离",
        targetPinyin = "jùlí",
        correctAnswer = "juli",
        keyboardKeys = listOf("j", "u", "l", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "距离"
    ),

    Exercise(
        id = "u85_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 家 距离 公司 很 近。",
        targetPinyin = "Wǒ jiā jùlí gōngsī hěn jìn.",
        targetTranslation = "Rumah saya berjarak sangat dekat dengan kantor.",
        correctAnswer = "Rumah saya berjarak sangat dekat dengan kantor.",
        audioToSpeak = "我家距离公司很近。",
        options = listOf(
            "Rumah saya berjarak sangat dekat dengan kantor.",
            "Air sungai besar ini sangat jernih.",
            "Kita harus melindungi lautan dan hutan.",
            "Pedesaan sangat tenang."
        )
    ),

    Exercise(
        id = "u85_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "银行 就在 超市 的 正 对面。",
        targetPinyin = "Yínháng jiùzài chāoshì de zhèng duìmiàn.",
        targetTranslation = "Bank berada tepat di seberang supermarket.",
        correctAnswer = "Bank berada tepat di seberang supermarket.",
        illustrationRes = 0,
        audioToSpeak = "银行就在超市的正对面。",
        options = listOf(
            "Bank berada tepat di seberang supermarket.",
            "Harap perhatikan kendaraan di depan.",
            "Rumah saya berjarak sangat dekat dengan kantor.",
            "Kamu sebenarnya ingin pergi ke mana?"
        )
    ),

    Exercise(
        id = "u85_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rumah saya berjarak sangat dekat dengan kantor.",
        targetHanzi = "我 家 距离 公司 很 近。",
        targetPinyin = "Wǒ jiā jùlí gōngsī hěn jìn.",
        wordChips = listOf("近。:jìn.", "我:Wǒ", "距离:jùlí", "公司:gōngsī", "家:jiā", "很:hěn"),
        correctAnswer = "我,家,距离,公司,很,近。",
        illustrationRes = 0,
        audioToSpeak = "我家距离公司很近。"
    ),

    Exercise(
        id = "u85_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bank berada tepat di seberang supermarket.",
        targetHanzi = "银行 就在 超市 的 正 对面。",
        targetPinyin = "Yínháng jiùzài chāoshì de zhèng duìmiàn.",
        wordChips = listOf("超市:chāoshì", "对面。:duìmiàn.", "银行:Yínháng", "就在:jiùzài", "正:zhèng", "的:de"),
        correctAnswer = "银行,就在,超市,的,正,对面。",
        audioToSpeak = "银行就在超市的正对面。"
    )
)
