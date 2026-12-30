package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab66Stage7Part1Exercises = listOf(
    Exercise(
        id = "u66_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别大声喊。",
        targetPinyin = "Bié dàshēng hǎn.",
        targetTranslation = "Jangan berteriak keras.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("大声:dàshēng", "别:Bié", "喊。:hǎn."),
        correctAnswer = "别,大声,喊。",
        audioToSpeak = "别大声喊。"
    ),
    Exercise(
        id = "u66_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "厨房着火了！",
        targetPinyin = "Chúfáng zháohuǒ le!",
        targetTranslation = "Dapur terbakar!",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("着火:zháohuǒ", "了！:le!", "厨房:Chúfáng"),
        correctAnswer = "厨房,着火,了！",
        audioToSpeak = "厨房着火了！"
    ),
    Exercise(
        id = "u66_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别大声喊。",
        targetPinyin = "Bié dàshēng hǎn.",
        targetTranslation = "Jangan berteriak keras.",
        sentenceWithBlank = "____ 大声 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "喊。:hǎn.", "大声:dàshēng", "着火:zháohuǒ"),
        correctAnswer = "别,喊。",
        audioToSpeak = "别大声喊。"
    ),
    Exercise(
        id = "u66_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "厨房着火了！",
        targetPinyin = "Chúfáng zháohuǒ le!",
        targetTranslation = "Dapur terbakar!",
        sentenceWithBlank = "____ 着火 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("厨房:Chúfáng", "了！:le!", "着火:zháohuǒ", "大声:dàshēng"),
        correctAnswer = "厨房,了！",
        audioToSpeak = "厨房着火了！"
    ),
    Exercise(
        id = "u66_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喊",
        targetPinyin = "hǎn",
        targetTranslation = "Berteriak / memanggil",
        correctAnswer = "Berteriak / memanggil",
        audioToSpeak = "喊",
        pictureOptions = listOf(
            PictureOption("u66_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u66_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u66_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u66_s7_p1_opt1_1", "Berteriak / memanggil", "", R.drawable.art_cal_today, true)
        )
    ),

    Exercise(
        id = "u66_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "着火",
        targetPinyin = "zháohuǒ",
        targetTranslation = "Terbakar / kebakaran",
        correctAnswer = "Terbakar / kebakaran",
        audioToSpeak = "着火",
        pictureOptions = listOf(
            PictureOption("u66_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u66_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u66_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u66_s7_p1_opt2_1", "Terbakar / kebakaran", "", R.drawable.art_weather_hot, true)
        )
    ),

    Exercise(
        id = "u66_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s7_p1_m3_1", "喊", "hǎn", "Berteriak / memanggil"),
            MatchPairItem("u66_s7_p1_m3_2", "着火", "zháohuǒ", "Terbakar / kebakaran")
        )
    ),

    Exercise(
        id = "u66_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berteriak / memanggil",
        sentenceWithBlank = "喊 (________)",
        targetHanzi = "喊",
        targetPinyin = "hǎn",
        correctAnswer = "han",
        keyboardKeys = listOf("h", "a", "n", "e", "i", "o", "u", "g", "s", "t", "l", "m"),
        audioToSpeak = "喊"
    ),

    Exercise(
        id = "u66_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Terbakar / kebakaran",
        sentenceWithBlank = "着火 (________)",
        targetHanzi = "着火",
        targetPinyin = "zháohuǒ",
        correctAnswer = "zhaohuo",
        keyboardKeys = listOf("z", "h", "a", "o", "u", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "着火"
    ),

    Exercise(
        id = "u66_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 大声 喊。",
        targetPinyin = "Bié dàshēng hǎn.",
        targetTranslation = "Jangan berteriak keras.",
        correctAnswer = "Jangan berteriak keras.",
        audioToSpeak = "别大声喊。",
        options = listOf(
            "Jangan berteriak keras.",
            "Kita harus mempertimbangkan kondisi nyata.",
            "Saya pergi mengirim surat.",
            "Cepat kejar keretanya!"
        )
    ),

    Exercise(
        id = "u66_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "厨房 着火 了！",
        targetPinyin = "Chúfáng zháohuǒ le!",
        targetTranslation = "Dapur terbakar!",
        correctAnswer = "Dapur terbakar!",
        illustrationRes = 0,
        audioToSpeak = "厨房着火了！",
        options = listOf(
            "Dapur terbakar!",
            "Semua orang mengucapkan selamat karena dia mendapat kerja.",
            "Jangan berteriak keras.",
            "Ada orang memanggil namamu di luar pintu."
        )
    ),

    Exercise(
        id = "u66_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan berteriak keras.",
        targetHanzi = "别 大声 喊。",
        targetPinyin = "Bié dàshēng hǎn.",
        wordChips = listOf("大声:dàshēng", "别:Bié", "喊。:hǎn."),
        correctAnswer = "别,大声,喊。",
        illustrationRes = 0,
        audioToSpeak = "别大声喊。"
    ),

    Exercise(
        id = "u66_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dapur terbakar!",
        targetHanzi = "厨房 着火 了！",
        targetPinyin = "Chúfáng zháohuǒ le!",
        wordChips = listOf("着火:zháohuǒ", "了！:le!", "厨房:Chúfáng"),
        correctAnswer = "厨房,着火,了！",
        audioToSpeak = "厨房着火了！"
    )
)

val bab66Stage7Part2Exercises = listOf(
    Exercise(
        id = "u66_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "着火",
        targetPinyin = "zháohuǒ",
        targetTranslation = "Terbakar / kebakaran",
        correctAnswer = "Terbakar / kebakaran",
        audioToSpeak = "着火",
        pictureOptions = listOf(
            PictureOption("u66_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u66_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u66_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u66_s7_p2_opt1_1", "Terbakar / kebakaran", "", R.drawable.art_weather_hot, true)
        )
    ),

    Exercise(
        id = "u66_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喊",
        targetPinyin = "hǎn",
        targetTranslation = "Berteriak / memanggil",
        correctAnswer = "Berteriak / memanggil",
        audioToSpeak = "喊",
        pictureOptions = listOf(
            PictureOption("u66_s7_p2_q2_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u66_s7_p2_q2_pc1_opt4", "Berteriak / memanggil", "", R.drawable.art_cal_today, true),
            PictureOption("u66_s7_p2_q2_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u66_s7_p2_q2_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u66_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s7_p2_m2_1", "喊", "hǎn", "Berteriak / memanggil"),
            MatchPairItem("u66_s7_p2_m2_2", "着火", "zháohuǒ", "Terbakar / kebakaran")
        )
    ),

    Exercise(
        id = "u66_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Terbakar / kebakaran",
        sentenceWithBlank = "着火 (________)",
        targetHanzi = "着火",
        targetPinyin = "zháohuǒ",
        correctAnswer = "zhaohuo",
        keyboardKeys = listOf("z", "h", "a", "o", "u", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "着火"
    ),

    Exercise(
        id = "u66_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "有人 在 门外 喊 你的 名字。",
        targetPinyin = "Yǒurén zài ménwài hǎn nǐde míngzi.",
        targetTranslation = "Ada orang memanggil namamu di luar pintu.",
        correctAnswer = "Ada orang memanggil namamu di luar pintu.",
        audioToSpeak = "有人在门外喊你的名字。",
        options = listOf(
            "Ada orang memanggil namamu di luar pintu.",
            "Saya pergi mengirim surat.",
            "Cepat kejar keretanya!",
            "Akhir pekan saya ingin tinggal di rumah."
        )
    ),

    Exercise(
        id = "u66_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "着火 时 要 马上 离开。",
        targetPinyin = "Zháohuǒ shí yào mǎshàng líkāi.",
        targetTranslation = "Saat terjadi kebakaran harus segera keluar.",
        correctAnswer = "Saat terjadi kebakaran harus segera keluar.",
        illustrationRes = 0,
        audioToSpeak = "着火时要马上离开。",
        options = listOf(
            "Saat terjadi kebakaran harus segera keluar.",
            "Jangan berteriak keras.",
            "Dapur terbakar!",
            "Ada orang memanggil namamu di luar pintu."
        )
    ),

    Exercise(
        id = "u66_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ada orang memanggil namamu di luar pintu.",
        targetHanzi = "有人 在 门外 喊 你的 名字。",
        targetPinyin = "Yǒurén zài ménwài hǎn nǐde míngzi.",
        wordChips = listOf("喊:hǎn", "有人:Yǒurén", "在:zài", "你的:nǐde", "名字。:míngzi.", "门外:ménwài"),
        correctAnswer = "有人,在,门外,喊,你的,名字。",
        illustrationRes = 0,
        audioToSpeak = "有人在门外喊你的名字。"
    ),

    Exercise(
        id = "u66_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat terjadi kebakaran harus segera keluar.",
        targetHanzi = "着火 时 要 马上 离开。",
        targetPinyin = "Zháohuǒ shí yào mǎshàng líkāi.",
        wordChips = listOf("要:yào", "马上:mǎshàng", "离开。:líkāi.", "着火:Zháohuǒ", "时:shí"),
        correctAnswer = "着火,时,要,马上,离开。",
        audioToSpeak = "着火时要马上离开。"
    )
)
