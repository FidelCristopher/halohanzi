package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab118Stage7Part1Exercises = listOf(
    Exercise(
        id = "u118_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他做了很大贡献。",
        targetPinyin = "Tā zuò le hěndà gòngxiàn.",
        targetTranslation = "Dia telah memberikan kontribusi yang sangat besar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("他:Tā", "了:le", "很大:hěndà", "贡献。:gòngxiàn.", "做:zuò"),
        correctAnswer = "他,做,了,很大,贡献。",
        audioToSpeak = "他做了很大贡献。"
    ),
    Exercise(
        id = "u118_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我不舍得离开这里。",
        targetPinyin = "Wǒ bù shěde líkāi zhèlǐ.",
        targetTranslation = "Saya tidak rela meninggalkan tempat ini.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("舍得:shěde", "离开:líkāi", "不:bù", "我:Wǒ", "这里。:zhèlǐ."),
        correctAnswer = "我,不,舍得,离开,这里。",
        audioToSpeak = "我不舍得离开这里。"
    ),
    Exercise(
        id = "u118_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他做了很大贡献。",
        targetPinyin = "Tā zuò le hěndà gòngxiàn.",
        targetTranslation = "Dia telah memberikan kontribusi yang sangat besar.",
        sentenceWithBlank = "____ 做 了 很大 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "贡献。:gòngxiàn.", "了:le", "很大:hěndà"),
        correctAnswer = "他,贡献。",
        audioToSpeak = "他做了很大贡献。"
    ),
    Exercise(
        id = "u118_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我不舍得离开这里。",
        targetPinyin = "Wǒ bù shěde líkāi zhèlǐ.",
        targetTranslation = "Saya tidak rela meninggalkan tempat ini.",
        sentenceWithBlank = "____ 不 舍得 离开 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "这里。:zhèlǐ.", "舍得:shěde", "离开:líkāi"),
        correctAnswer = "我,这里。",
        audioToSpeak = "我不舍得离开这里。"
    ),
    Exercise(
        id = "u118_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贡献",
        targetPinyin = "gòngxiàn",
        targetTranslation = "Kontribusi / menyumbang",
        correctAnswer = "Kontribusi / menyumbang",
        audioToSpeak = "贡献",
        pictureOptions = listOf(
            PictureOption("u118_s7_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u118_s7_p1_opt1_1", "Kontribusi / menyumbang", "", R.drawable.art_rel_aunt, true),
            PictureOption("u118_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u118_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u118_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "舍得",
        targetPinyin = "shěde",
        targetTranslation = "Rela / tidak sayang",
        correctAnswer = "Rela / tidak sayang",
        audioToSpeak = "舍得",
        pictureOptions = listOf(
            PictureOption("u118_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u118_s7_p1_opt2_1", "Rela / tidak sayang", "", R.drawable.art_rel_care, true),
            PictureOption("u118_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u118_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u118_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s7_p1_m3_1", "贡献", "gòngxiàn", "Kontribusi / menyumbang"),
            MatchPairItem("u118_s7_p1_m3_2", "舍得", "shěde", "Rela / tidak sayang")
        )
    ),

    Exercise(
        id = "u118_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kontribusi / menyumbang",
        sentenceWithBlank = "贡献 (________)",
        targetHanzi = "贡献",
        targetPinyin = "gòngxiàn",
        correctAnswer = "gongxian",
        keyboardKeys = listOf("g", "o", "n", "x", "i", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "贡献"
    ),

    Exercise(
        id = "u118_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rela / tidak sayang",
        sentenceWithBlank = "舍得 (________)",
        targetHanzi = "舍得",
        targetPinyin = "shěde",
        correctAnswer = "shede",
        keyboardKeys = listOf("s", "h", "e", "d", "a", "i", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "舍得"
    ),

    Exercise(
        id = "u118_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 做 了 很大 贡献。",
        targetPinyin = "Tā zuò le hěndà gòngxiàn.",
        targetTranslation = "Dia telah memberikan kontribusi yang sangat besar.",
        correctAnswer = "Dia telah memberikan kontribusi yang sangat besar.",
        audioToSpeak = "他做了很大贡献。",
        options = listOf(
            "Dia telah memberikan kontribusi yang sangat besar.",
            "Berlari setiap hari dapat menjaga bentuk tubuh yang baik.",
            "Ayah akhir-akhir ini sangat sibuk.",
            "Kereta berhenti sepuluh menit."
        )
    ),

    Exercise(
        id = "u118_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 不 舍得 离开 这里。",
        targetPinyin = "Wǒ bù shěde líkāi zhèlǐ.",
        targetTranslation = "Saya tidak rela meninggalkan tempat ini.",
        correctAnswer = "Saya tidak rela meninggalkan tempat ini.",
        illustrationRes = 0,
        audioToSpeak = "我不舍得离开这里。",
        options = listOf(
            "Saya tidak rela meninggalkan tempat ini.",
            "Guru sekali lagi menekankan agar mengulang pelajaran setiap hari.",
            "Dia telah memberikan kontribusi yang sangat besar.",
            "Ibu selalu rela mengeluarkan uang untuk anak."
        )
    ),

    Exercise(
        id = "u118_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia telah memberikan kontribusi yang sangat besar.",
        targetHanzi = "他 做 了 很大 贡献。",
        targetPinyin = "Tā zuò le hěndà gòngxiàn.",
        wordChips = listOf("他:Tā", "了:le", "很大:hěndà", "贡献。:gòngxiàn.", "做:zuò"),
        correctAnswer = "他,做,了,很大,贡献。",
        illustrationRes = 0,
        audioToSpeak = "他做了很大贡献。"
    ),

    Exercise(
        id = "u118_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya tidak rela meninggalkan tempat ini.",
        targetHanzi = "我 不 舍得 离开 这里。",
        targetPinyin = "Wǒ bù shěde líkāi zhèlǐ.",
        wordChips = listOf("舍得:shěde", "离开:líkāi", "不:bù", "我:Wǒ", "这里。:zhèlǐ."),
        correctAnswer = "我,不,舍得,离开,这里。",
        audioToSpeak = "我不舍得离开这里。"
    )
)

val bab118Stage7Part2Exercises = listOf(
    Exercise(
        id = "u118_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "舍得",
        targetPinyin = "shěde",
        targetTranslation = "Rela / tidak sayang",
        correctAnswer = "Rela / tidak sayang",
        audioToSpeak = "舍得",
        pictureOptions = listOf(
            PictureOption("u118_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u118_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u118_s7_p2_opt1_1", "Rela / tidak sayang", "", R.drawable.art_rel_care, true),
            PictureOption("u118_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u118_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贡献",
        targetPinyin = "gòngxiàn",
        targetTranslation = "Kontribusi / menyumbang",
        correctAnswer = "Kontribusi / menyumbang",
        audioToSpeak = "贡献",
        pictureOptions = listOf(
            PictureOption("u118_s7_p2_q2_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u118_s7_p2_q2_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u118_s7_p2_q2_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u118_s7_p2_q2_pc1_opt1", "Kontribusi / menyumbang", "", R.drawable.art_rel_aunt, true)
        )
    ),
    Exercise(
        id = "u118_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s7_p2_m2_1", "贡献", "gòngxiàn", "Kontribusi / menyumbang"),
            MatchPairItem("u118_s7_p2_m2_2", "舍得", "shěde", "Rela / tidak sayang")
        )
    ),

    Exercise(
        id = "u118_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rela / tidak sayang",
        sentenceWithBlank = "舍得 (________)",
        targetHanzi = "舍得",
        targetPinyin = "shěde",
        correctAnswer = "shede",
        keyboardKeys = listOf("s", "h", "e", "d", "a", "i", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "舍得"
    ),

    Exercise(
        id = "u118_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 总是 舍得为 孩子 花 钱。",
        targetPinyin = "Māma zǒngshì shědewèi háizi huā qián.",
        targetTranslation = "Ibu selalu rela mengeluarkan uang untuk anak.",
        correctAnswer = "Ibu selalu rela mengeluarkan uang untuk anak.",
        audioToSpeak = "妈妈总是舍得为孩子花钱。",
        options = listOf(
            "Ibu selalu rela mengeluarkan uang untuk anak.",
            "Ayah akhir-akhir ini sangat sibuk.",
            "Kereta berhenti sepuluh menit.",
            "Kami singgah di kota ini selama tiga hari."
        )
    ),

    Exercise(
        id = "u118_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每个 人都 可以为 社会 做 贡献。",
        targetPinyin = "Měigè réndōu kěyǐwèi shèhuì zuò gòngxiàn.",
        targetTranslation = "Setiap orang bisa berkontribusi untuk masyarakat.",
        correctAnswer = "Setiap orang bisa berkontribusi untuk masyarakat.",
        illustrationRes = 0,
        audioToSpeak = "每个人都可以为社会做贡献。",
        options = listOf(
            "Setiap orang bisa berkontribusi untuk masyarakat.",
            "Dia telah memberikan kontribusi yang sangat besar.",
            "Saya tidak rela meninggalkan tempat ini.",
            "Ibu selalu rela mengeluarkan uang untuk anak."
        )
    ),

    Exercise(
        id = "u118_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu selalu rela mengeluarkan uang untuk anak.",
        targetHanzi = "妈妈 总是 舍得为 孩子 花 钱。",
        targetPinyin = "Māma zǒngshì shědewèi háizi huā qián.",
        wordChips = listOf("舍得为:shědewèi", "钱。:qián.", "妈妈:Māma", "花:huā", "孩子:háizi", "总是:zǒngshì"),
        correctAnswer = "妈妈,总是,舍得为,孩子,花,钱。",
        illustrationRes = 0,
        audioToSpeak = "妈妈总是舍得为孩子花钱。"
    ),

    Exercise(
        id = "u118_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap orang bisa berkontribusi untuk masyarakat.",
        targetHanzi = "每个 人都 可以为 社会 做 贡献。",
        targetPinyin = "Měigè réndōu kěyǐwèi shèhuì zuò gòngxiàn.",
        wordChips = listOf("做:zuò", "每个:Měigè", "社会:shèhuì", "贡献。:gòngxiàn.", "人都:réndōu", "可以为:kěyǐwèi"),
        correctAnswer = "每个,人都,可以为,社会,做,贡献。",
        audioToSpeak = "每个人都可以为社会做贡献。"
    )
)
