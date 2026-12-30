package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab113Stage8Part1Exercises = listOf(
    Exercise(
        id = "u113_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这间房朝南。",
        targetPinyin = "Zhè jiān fáng cháo nán.",
        targetTranslation = "Kamar ini menghadap selatan.",
        dialogueSpeakerText = "太热了，扇一下风。",
        dialogueSpeakerPinyin = "Tàirè le, shān yīxià fēng.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这:Zhè", "房:fáng", "间:jiān", "南。:nán.", "朝:cháo"),
        correctAnswer = "这,间,房,朝,南。",
        audioToSpeak = "这间房朝南。"
    ),
    Exercise(
        id = "u113_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "太热了，扇一下风。",
        targetPinyin = "Tàirè le, shān yīxià fēng.",
        targetTranslation = "Terlalu panas, kipasi sebentar.",
        dialogueSpeakerText = "这间房朝南。",
        dialogueSpeakerPinyin = "Zhè jiān fáng cháo nán.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("扇:shān", "一下:yīxià", "了，:le,", "太热:Tàirè", "风。:fēng."),
        correctAnswer = "太热,了，,扇,一下,风。",
        audioToSpeak = "太热了，扇一下风。"
    ),
    Exercise(
        id = "u113_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这间房朝南。",
        targetPinyin = "Zhè jiān fáng cháo nán.",
        targetTranslation = "Kamar ini menghadap selatan.",
        sentenceWithBlank = "____ 间 房 朝 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "南。:nán.", "房:fáng", "间:jiān"),
        correctAnswer = "这,南。",
        audioToSpeak = "这间房朝南。"
    ),
    Exercise(
        id = "u113_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "太热了，扇一下风。",
        targetPinyin = "Tàirè le, shān yīxià fēng.",
        targetTranslation = "Terlalu panas, kipasi sebentar.",
        sentenceWithBlank = "____ 了， 扇 一下 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("太热:Tàirè", "风。:fēng.", "扇:shān", "一下:yīxià"),
        correctAnswer = "太热,风。",
        audioToSpeak = "太热了，扇一下风。"
    ),
    Exercise(
        id = "u113_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朝",
        targetPinyin = "cháo",
        targetTranslation = "Menghadap / menuju",
        correctAnswer = "Menghadap / menuju",
        audioToSpeak = "朝",
        pictureOptions = listOf(
            PictureOption("u113_s8_p1_opt1_1", "Menghadap / menuju", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u113_s8_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u113_s8_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u113_s8_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u113_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扇",
        targetPinyin = "shān",
        targetTranslation = "Mengipasi",
        correctAnswer = "Mengipasi",
        audioToSpeak = "扇",
        pictureOptions = listOf(
            PictureOption("u113_s8_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u113_s8_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u113_s8_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u113_s8_p1_opt2_1", "Mengipasi", "", R.drawable.art_edu_notebook, true)
        )
    ),

    Exercise(
        id = "u113_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s8_p1_m3_1", "朝", "cháo", "Menghadap / menuju"),
            MatchPairItem("u113_s8_p1_m3_2", "扇", "shān", "Mengipasi")
        )
    ),

    Exercise(
        id = "u113_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghadap / menuju",
        sentenceWithBlank = "朝 (________)",
        targetHanzi = "朝",
        targetPinyin = "cháo",
        correctAnswer = "chao",
        keyboardKeys = listOf("c", "h", "a", "o", "e", "i", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "朝"
    ),

    Exercise(
        id = "u113_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengipasi",
        sentenceWithBlank = "扇 (________)",
        targetHanzi = "扇",
        targetPinyin = "shān",
        correctAnswer = "shan",
        keyboardKeys = listOf("s", "h", "a", "n", "e", "i", "o", "u", "g", "t", "l", "m"),
        audioToSpeak = "扇"
    ),

    Exercise(
        id = "u113_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 间 房 朝 南。",
        targetPinyin = "Zhè jiān fáng cháo nán.",
        targetTranslation = "Kamar ini menghadap selatan.",
        correctAnswer = "Kamar ini menghadap selatan.",
        audioToSpeak = "这间房朝南。",
        options = listOf(
            "Kamar ini menghadap selatan.",
            "Aku biasanya bangun pukul tujuh.",
            "Sebelum ini kami sudah mendiskusikan hal ini.",
            "Akhir pekan aku biasanya pergi membaca di perpustakaan."
        )
    ),

    Exercise(
        id = "u113_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "太热 了， 扇 一下 风。",
        targetPinyin = "Tàirè le, shān yīxià fēng.",
        targetTranslation = "Terlalu panas, kipasi sebentar.",
        correctAnswer = "Terlalu panas, kipasi sebentar.",
        illustrationRes = 0,
        audioToSpeak = "太热了，扇一下风。",
        options = listOf(
            "Terlalu panas, kipasi sebentar.",
            "Toko sudah mengembalikan uangnya.",
            "Mangkuknya pecah, hati-hati jangan sampai melukai tangan.",
            "Kamar ini menghadap selatan."
        )
    ),

    Exercise(
        id = "u113_s8_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamar ini menghadap selatan.",
        targetHanzi = "这 间 房 朝 南。",
        targetPinyin = "Zhè jiān fáng cháo nán.",
        wordChips = listOf("这:Zhè", "房:fáng", "间:jiān", "南。:nán.", "朝:cháo"),
        correctAnswer = "这,间,房,朝,南。",
        illustrationRes = 0,
        audioToSpeak = "这间房朝南。"
    ),

    Exercise(
        id = "u113_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terlalu panas, kipasi sebentar.",
        targetHanzi = "太热 了， 扇 一下 风。",
        targetPinyin = "Tàirè le, shān yīxià fēng.",
        wordChips = listOf("扇:shān", "一下:yīxià", "了，:le,", "太热:Tàirè", "风。:fēng."),
        correctAnswer = "太热,了，,扇,一下,风。",
        audioToSpeak = "太热了，扇一下风。"
    )
)

val bab113Stage8Part2Exercises = listOf(
    Exercise(
        id = "u113_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扇",
        targetPinyin = "shān",
        targetTranslation = "Mengipasi",
        correctAnswer = "Mengipasi",
        audioToSpeak = "扇",
        pictureOptions = listOf(
            PictureOption("u113_s8_p2_opt1_1", "Mengipasi", "", R.drawable.art_edu_school, true),
            PictureOption("u113_s8_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u113_s8_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u113_s8_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u113_s8_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朝",
        targetPinyin = "cháo",
        targetTranslation = "Menghadap / menuju",
        correctAnswer = "Menghadap / menuju",
        audioToSpeak = "朝",
        pictureOptions = listOf(
            PictureOption("u113_s8_p2_q2_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u113_s8_p2_q2_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u113_s8_p2_q2_pc1_opt3", "Menghadap / menuju", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u113_s8_p2_q2_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u113_s8_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u113_s8_p2_m2_1", "朝", "cháo", "Menghadap / menuju"),
            MatchPairItem("u113_s8_p2_m2_2", "扇", "shān", "Mengipasi")
        )
    ),

    Exercise(
        id = "u113_s8_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengipasi",
        sentenceWithBlank = "扇 (________)",
        targetHanzi = "扇",
        targetPinyin = "shān",
        correctAnswer = "shan",
        keyboardKeys = listOf("s", "h", "a", "n", "e", "i", "o", "u", "g", "t", "l", "m"),
        audioToSpeak = "扇"
    ),

    Exercise(
        id = "u113_s8_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 朝 我 笑着 挥 挥手。",
        targetPinyin = "Tā cháo wǒ xiàozhe huī huīshǒu.",
        targetTranslation = "Dia melambaikan tangan ke arahku sambil tersenyum.",
        correctAnswer = "Dia melambaikan tangan ke arahku sambil tersenyum.",
        audioToSpeak = "他朝我笑着挥挥手。",
        options = listOf(
            "Dia melambaikan tangan ke arahku sambil tersenyum.",
            "Sebelum ini kami sudah mendiskusikan hal ini.",
            "Akhir pekan aku biasanya pergi membaca di perpustakaan.",
            "Kamu suka jenis yang mana?"
        )
    ),

    Exercise(
        id = "u113_s8_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "奶奶 在 树下 慢慢 扇 风。",
        targetPinyin = "Nǎinai zài shùxià mànmàn shān fēng.",
        targetTranslation = "Nenek duduk di bawah pohon mengipasi perlahan.",
        correctAnswer = "Nenek duduk di bawah pohon mengipasi perlahan.",
        illustrationRes = 0,
        audioToSpeak = "奶奶在树下慢慢扇风。",
        options = listOf(
            "Nenek duduk di bawah pohon mengipasi perlahan.",
            "Mangkuknya pecah, hati-hati jangan sampai melukai tangan.",
            "Kamar ini menghadap selatan.",
            "Terlalu panas, kipasi sebentar."
        )
    ),

    Exercise(
        id = "u113_s8_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia melambaikan tangan ke arahku sambil tersenyum.",
        targetHanzi = "他 朝 我 笑着 挥 挥手。",
        targetPinyin = "Tā cháo wǒ xiàozhe huī huīshǒu.",
        wordChips = listOf("朝:cháo", "挥手。:huīshǒu.", "他:Tā", "挥:huī", "我:wǒ", "笑着:xiàozhe"),
        correctAnswer = "他,朝,我,笑着,挥,挥手。",
        illustrationRes = 0,
        audioToSpeak = "他朝我笑着挥挥手。"
    ),

    Exercise(
        id = "u113_s8_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Nenek duduk di bawah pohon mengipasi perlahan.",
        targetHanzi = "奶奶 在 树下 慢慢 扇 风。",
        targetPinyin = "Nǎinai zài shùxià mànmàn shān fēng.",
        wordChips = listOf("扇:shān", "树下:shùxià", "奶奶:Nǎinai", "在:zài", "风。:fēng.", "慢慢:mànmàn"),
        correctAnswer = "奶奶,在,树下,慢慢,扇,风。",
        audioToSpeak = "奶奶在树下慢慢扇风。"
    )
)
