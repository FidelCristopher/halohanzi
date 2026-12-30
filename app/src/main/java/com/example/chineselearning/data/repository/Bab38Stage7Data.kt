package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 38 - Stage 7: Arah & Menuju
 * Kosakata: 方向 (fāngxiàng), 向 (xiàng)
 */

val bab38Stage7Part1Exercises = listOf(
    Exercise(
        id = "u38_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请问地铁站在哪个方向",
        targetPinyin = "Qǐngwèn dìtiě zhànzài nǎge fāngxiàng",
        targetTranslation = "Permisi, stasiun MRT di arah mana?",
        dialogueSpeakerText = "汽车向前慢慢开去",
        dialogueSpeakerPinyin = "Qìchē xiàng qián mànmàn kāiqù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("地铁:dìtiě", "方向:fāngxiàng", "哪个:nǎge", "请问:Qǐngwèn", "站在:zhànzài"),
        correctAnswer = "请问,地铁,站在,哪个,方向",
        audioToSpeak = "请问地铁站在哪个方向。"
    ),
    Exercise(
        id = "u38_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "汽车向前慢慢开去",
        targetPinyin = "Qìchē xiàng qián mànmàn kāiqù",
        targetTranslation = "Mobil melaju perlahan ke arah depan.",
        dialogueSpeakerText = "请问地铁站在哪个方向",
        dialogueSpeakerPinyin = "Qǐngwèn dìtiě zhànzài nǎge fāngxiàng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("慢慢:mànmàn", "向:xiàng", "开去:kāiqù", "汽车:Qìchē", "前:qián"),
        correctAnswer = "汽车,向,前,慢慢,开去",
        audioToSpeak = "汽车向前慢慢开去。"
    ),
    Exercise(
        id = "u38_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请问地铁站在哪个方向",
        targetPinyin = "Qǐngwèn dìtiě zhànzài nǎge fāngxiàng",
        targetTranslation = "Permisi, stasiun MRT di arah mana?",
        sentenceWithBlank = "____ 地铁 站在 哪个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请问:Qǐngwèn", "方向:fāngxiàng", "地铁:dìtiě", "哪个:nǎge"),
        correctAnswer = "请问,方向",
        audioToSpeak = "请问地铁站在哪个方向。"
    ),
    Exercise(
        id = "u38_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "汽车向前慢慢开去",
        targetPinyin = "Qìchē xiàng qián mànmàn kāiqù",
        targetTranslation = "Mobil melaju perlahan ke arah depan.",
        sentenceWithBlank = "____ 向 前 慢慢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("汽车:Qìchē", "开去:kāiqù", "慢慢:mànmàn", "向:xiàng"),
        correctAnswer = "汽车,开去",
        audioToSpeak = "汽车向前慢慢开去。"
    ),
    Exercise(
        id = "u38_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方向",
        targetPinyin = "fāngxiàng",
        targetTranslation = "arah / haluan",
        correctAnswer = "arah / haluan",
        audioToSpeak = "方向",
        pictureOptions = listOf(
            PictureOption("u38_s7_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u38_s7_p1_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u38_s7_p1_p1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u38_s7_p1_p1_1", "arah / haluan", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u38_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "向",
        targetPinyin = "xiàng",
        targetTranslation = "menuju / ke arah",
        correctAnswer = "menuju / ke arah",
        audioToSpeak = "向",
        pictureOptions = listOf(
            PictureOption("u38_s7_p1_p2_1", "menuju / ke arah", "", R.drawable.art_gram_future, true),
            PictureOption("u38_s7_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u38_s7_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u38_s7_p1_p2_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u38_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汽车",
        targetPinyin = "qìchē",
        targetTranslation = "mobil",
        correctAnswer = "mobil",
        audioToSpeak = "汽车",
        pictureOptions = listOf(
            PictureOption("u38_s7_p1_q3_pc1_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u38_s7_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u38_s7_p1_q3_pc1_opt2", "mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s7_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u38_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自行车",
        targetPinyin = "zìxíngchē",
        targetTranslation = "sepeda",
        correctAnswer = "sepeda",
        audioToSpeak = "自行车",
        pictureOptions = listOf(
            PictureOption("u38_s7_p1_q3_pc2_opt1", "sepeda", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s7_p1_q3_pc2_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u38_s7_p1_q3_pc2_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u38_s7_p1_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u38_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s7_p1_q3_1", "方向", "fāngxiàng", "arah / haluan"),
            MatchPairItem("u38_s7_p1_q3_2", "向", "xiàng", "menuju / ke arah"),
            MatchPairItem("u38_s7_p1_q3_3", "汽车", "qìchē", "mobil"),
            MatchPairItem("u38_s7_p1_q3_4", "自行车", "zìxíngchē", "sepeda")
        )
    ),
    Exercise(
        id = "u38_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "arah / haluan",
        sentenceWithBlank = "方向 (________)",
        targetHanzi = "方向",
        targetPinyin = "fāngxiàng",
        correctAnswer = "fangxiang",
        keyboardKeys = listOf("f", "a", "n", "g", "x", "i", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "方向"
    ),
    Exercise(
        id = "u38_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menuju / ke arah",
        sentenceWithBlank = "向 (________)",
        targetHanzi = "向",
        targetPinyin = "xiàng",
        correctAnswer = "xiang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "向"
    ),
    Exercise(
        id = "u38_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 地铁 站在 哪个 方向",
        targetPinyin = "Qǐngwèn dìtiě zhànzài nǎge fāngxiàng",
        targetTranslation = "Permisi, stasiun MRT di arah mana?",
        options = listOf(
            "Permisi, stasiun MRT di arah mana?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, stasiun MRT di arah mana?",
        audioToSpeak = "请问地铁站在哪个方向。"
    ),
    Exercise(
        id = "u38_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "汽车 向 前 慢慢 开去",
        targetPinyin = "Qìchē xiàng qián mànmàn kāiqù",
        targetTranslation = "Mobil melaju perlahan ke arah depan.",
        options = listOf(
            "Mobil melaju perlahan ke arah depan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mobil melaju perlahan ke arah depan.",
        audioToSpeak = "汽车向前慢慢开去。"
    ),
    Exercise(
        id = "u38_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请问 地铁 站在 哪个 方向",
        targetPinyin = "Qǐngwèn dìtiě zhànzài nǎge fāngxiàng",
        targetTranslation = "Permisi, stasiun MRT di arah mana?",
        sentenceWithBlank = "Permisi, stasiun MRT di ________ mana?",
        options = listOf("arah", "kereta cepat", "sepeda", "mobil"),
        correctAnswer = "arah",
        audioToSpeak = "请问地铁站在哪个方向。"
    ),
    Exercise(
        id = "u38_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi, stasiun MRT di arah mana?",
        targetHanzi = "请问 地铁 站在 哪个 方向",
        targetPinyin = "Qǐngwèn dìtiě zhànzài nǎge fāngxiàng",
        wordChips = listOf("地铁:dìtiě", "方向:fāngxiàng", "哪个:nǎge", "请问:Qǐngwèn", "站在:zhànzài"),
        correctAnswer = "请问,地铁,站在,哪个,方向",
        illustrationRes = 0,
        audioToSpeak = "请问地铁站在哪个方向。"
    ),
    Exercise(
        id = "u38_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mobil melaju perlahan ke arah depan.",
        targetHanzi = "汽车 向 前 慢慢 开去",
        targetPinyin = "Qìchē xiàng qián mànmàn kāiqù",
        wordChips = listOf("慢慢:mànmàn", "向:xiàng", "开去:kāiqù", "汽车:Qìchē", "前:qián"),
        correctAnswer = "汽车,向,前,慢慢,开去",
        audioToSpeak = "汽车向前慢慢开去。"
    )
)

val bab38Stage7Part2Exercises = listOf(
    Exercise(
        id = "u38_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方向",
        targetPinyin = "fāngxiàng",
        targetTranslation = "arah / haluan",
        correctAnswer = "arah / haluan",
        audioToSpeak = "方向",
        pictureOptions = listOf(
            PictureOption("u38_s7_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u38_s7_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u38_s7_p2_p1_1", "arah / haluan", "", R.drawable.art_gram_future, true),
            PictureOption("u38_s7_p2_p1_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u38_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "向",
        targetPinyin = "xiàng",
        targetTranslation = "menuju / ke arah",
        correctAnswer = "menuju / ke arah",
        audioToSpeak = "向",
        pictureOptions = listOf(
            PictureOption("u38_s7_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u38_s7_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u38_s7_p2_p2_1", "menuju / ke arah", "", R.drawable.art_gram_future, true),
            PictureOption("u38_s7_p2_p2_4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u38_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汽车",
        targetPinyin = "qìchē",
        targetTranslation = "mobil",
        correctAnswer = "mobil",
        audioToSpeak = "汽车",
        pictureOptions = listOf(
            PictureOption("u38_s7_p2_q3_pc1_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u38_s7_p2_q3_pc1_opt4", "mobil", "", R.drawable.art_trans_car, true),
            PictureOption("u38_s7_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u38_s7_p2_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u38_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自行车",
        targetPinyin = "zìxíngchē",
        targetTranslation = "sepeda",
        correctAnswer = "sepeda",
        audioToSpeak = "自行车",
        pictureOptions = listOf(
            PictureOption("u38_s7_p2_q3_pc2_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u38_s7_p2_q3_pc2_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u38_s7_p2_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u38_s7_p2_q3_pc2_opt1", "sepeda", "", R.drawable.art_trans_car, true)
        )
    ),
    Exercise(
        id = "u38_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u38_s7_p2_q3_1", "方向", "fāngxiàng", "arah / haluan"),
            MatchPairItem("u38_s7_p2_q3_2", "向", "xiàng", "menuju / ke arah"),
            MatchPairItem("u38_s7_p2_q3_3", "汽车", "qìchē", "mobil"),
            MatchPairItem("u38_s7_p2_q3_4", "自行车", "zìxíngchē", "sepeda")
        )
    ),
    Exercise(
        id = "u38_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "arah / haluan",
        sentenceWithBlank = "方向 (________)",
        targetHanzi = "方向",
        targetPinyin = "fāngxiàng",
        correctAnswer = "fangxiang",
        keyboardKeys = listOf("f", "a", "n", "g", "x", "i", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "方向"
    ),
    Exercise(
        id = "u38_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menuju / ke arah",
        sentenceWithBlank = "向 (________)",
        targetHanzi = "向",
        targetPinyin = "xiàng",
        correctAnswer = "xiang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "向"
    ),
    Exercise(
        id = "u38_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "有手机 导航帮忙 出门再也 不怕 迷失 方向了",
        targetPinyin = "Yǒushǒujī dǎohángbāngmáng chūménzàiyě búpà míshī fāngxiàngle",
        targetTranslation = "Dengan bantuan navigasi ponsel, bepergian tidak takut lagi kehilangan arah.",
        options = listOf(
            "Dengan bantuan navigasi ponsel, bepergian tidak takut lagi kehilangan arah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dengan bantuan navigasi ponsel, bepergian tidak takut lagi kehilangan arah.",
        audioToSpeak = "有手机导航帮忙出门再也不怕迷失方向了。"
    ),
    Exercise(
        id = "u38_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他微笑着 向站台 上送行 的朋友 挥手 告别",
        targetPinyin = "Tāwēixiàozhe xiàngzhàntái shàngsòngxíng depéngyou huīshǒu gàobié",
        targetTranslation = "Ia tersenyum sambil melambaikan tangan ke arah teman di peron.",
        options = listOf(
            "Ia tersenyum sambil melambaikan tangan ke arah teman di peron.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ia tersenyum sambil melambaikan tangan ke arah teman di peron.",
        audioToSpeak = "他微笑着向站台上送行的朋友挥手告别。"
    ),
    Exercise(
        id = "u38_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "有手机 导航帮忙 出门再也 不怕 迷失 方向了",
        targetPinyin = "Yǒushǒujī dǎohángbāngmáng chūménzàiyě búpà míshī fāngxiàngle",
        targetTranslation = "Dengan bantuan navigasi ponsel, bepergian tidak takut lagi kehilangan arah.",
        sentenceWithBlank = "Dengan bantuan navigasi ponsel, bepergian tidak takut lagi kehilangan ________.",
        options = listOf("arah", "sepeda", "kereta cepat", "mobil"),
        correctAnswer = "arah",
        audioToSpeak = "有手机导航帮忙出门再也不怕迷失方向了。"
    ),
    Exercise(
        id = "u38_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dengan bantuan navigasi ponsel, bepergian tidak takut lagi kehilangan arah.",
        targetHanzi = "有手机 导航帮忙 出门再也 不怕 迷失 方向了",
        targetPinyin = "Yǒushǒujī dǎohángbāngmáng chūménzàiyě búpà míshī fāngxiàngle",
        wordChips = listOf("方向了:fāngxiàngle", "出门再也:chūménzàiyě", "导航帮忙:dǎohángbāngmáng", "迷失:míshī", "有手机:Yǒushǒujī", "不怕:búpà"),
        correctAnswer = "有手机,导航帮忙,出门再也,不怕,迷失,方向了",
        illustrationRes = 0,
        audioToSpeak = "有手机导航帮忙出门再也不怕迷失方向了。"
    ),
    Exercise(
        id = "u38_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ia tersenyum sambil melambaikan tangan ke arah teman di peron.",
        targetHanzi = "他微笑着 向站台 上送行 的朋友 挥手 告别",
        targetPinyin = "Tāwēixiàozhe xiàngzhàntái shàngsòngxíng depéngyou huīshǒu gàobié",
        wordChips = listOf("上送行:shàngsòngxíng", "向站台:xiàngzhàntái", "他微笑着:Tāwēixiàozhe", "挥手:huīshǒu", "告别:gàobié", "的朋友:depéngyou"),
        correctAnswer = "他微笑着,向站台,上送行,的朋友,挥手,告别",
        audioToSpeak = "他微笑着向站台上送行的朋友挥手告别。"
    )
)
