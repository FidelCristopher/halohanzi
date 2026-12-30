package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 3 - Stage 2: Angka 3 & 4
 * Kosakata: 三 (sān), 四 (sì)
 */

val bab3Stage2Part1Exercises = listOf(
    Exercise(
        id = "u3_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下午三点见",
        targetPinyin = "Xiàwǔ sān diǎn jiàn",
        targetTranslation = "Sampai jumpa pukul tiga sore.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("点:diǎn", "见:jiàn", "三:sān", "下午:Xiàwǔ"),
        correctAnswer = "下午,三,点,见",
        audioToSpeak = "下午三点见。"
    ),
    Exercise(
        id = "u3_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "桌子上有四个",
        targetPinyin = "Zhuōzi shàng yǒu sì gè",
        targetTranslation = "Di atas meja ada empat buah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "个:gè", "四:sì", "上:shàng", "桌子:Zhuōzi"),
        correctAnswer = "桌子,上,有,四,个",
        audioToSpeak = "桌子上有四个。"
    ),
    Exercise(
        id = "u3_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下午三点见",
        targetPinyin = "Xiàwǔ sān diǎn jiàn",
        targetTranslation = "Sampai jumpa pukul tiga sore.",
        sentenceWithBlank = "____ 三 点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下午:Xiàwǔ", "见:jiàn", "点:diǎn", "三:sān"),
        correctAnswer = "下午,见",
        audioToSpeak = "下午三点见。"
    ),
    Exercise(
        id = "u3_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "桌子上有四个",
        targetPinyin = "Zhuōzi shàng yǒu sì gè",
        targetTranslation = "Di atas meja ada empat buah.",
        sentenceWithBlank = "____ 上 有 四 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("桌子:Zhuōzi", "个:gè", "有:yǒu", "四:sì"),
        correctAnswer = "桌子,个",
        audioToSpeak = "桌子上有四个。"
    ),
    Exercise(
        id = "u3_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "三",
        targetPinyin = "sān",
        targetTranslation = "tiga",
        correctAnswer = "tiga",
        audioToSpeak = "三",
        pictureOptions = listOf(
            PictureOption("u3_s2_p1_p1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u3_s2_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u3_s2_p1_p1_1", "tiga", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s2_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u3_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "四",
        targetPinyin = "sì",
        targetTranslation = "empat",
        correctAnswer = "empat",
        audioToSpeak = "四",
        pictureOptions = listOf(
            PictureOption("u3_s2_p1_p2_1", "empat", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s2_p1_p2_4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u3_s2_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u3_s2_p1_p2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u3_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一",
        targetPinyin = "yī",
        targetTranslation = "satu",
        correctAnswer = "satu",
        audioToSpeak = "一",
        pictureOptions = listOf(
            PictureOption("u3_s2_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u3_s2_p1_q3_pc1_opt2", "satu", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s2_p1_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u3_s2_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u3_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "二",
        targetPinyin = "èr",
        targetTranslation = "dua",
        correctAnswer = "dua",
        audioToSpeak = "二",
        pictureOptions = listOf(
            PictureOption("u3_s2_p1_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u3_s2_p1_q3_pc2_opt4", "dua", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s2_p1_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u3_s2_p1_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u3_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u3_s2_p1_q3_1", "三", "sān", "tiga"),
            MatchPairItem("u3_s2_p1_q3_2", "四", "sì", "empat"),
            MatchPairItem("u3_s2_p1_q3_3", "一", "yī", "satu"),
            MatchPairItem("u3_s2_p1_q3_4", "二", "èr", "dua")
        )
    ),
    Exercise(
        id = "u3_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tiga",
        sentenceWithBlank = "三 (________)",
        targetHanzi = "三",
        targetPinyin = "sān",
        correctAnswer = "san",
        keyboardKeys = listOf("s", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "三"
    ),
    Exercise(
        id = "u3_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "empat",
        sentenceWithBlank = "四 (________)",
        targetHanzi = "四",
        targetPinyin = "sì",
        correctAnswer = "si",
        keyboardKeys = listOf("s", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "四"
    ),
    Exercise(
        id = "u3_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下午 三 点 见",
        targetPinyin = "Xiàwǔ sān diǎn jiàn",
        targetTranslation = "Sampai jumpa pukul tiga sore.",
        options = listOf(
            "Sampai jumpa pukul tiga sore.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sampai jumpa pukul tiga sore.",
        audioToSpeak = "下午三点见。"
    ),
    Exercise(
        id = "u3_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "桌子 上 有 四 个",
        targetPinyin = "Zhuōzi shàng yǒu sì gè",
        targetTranslation = "Di atas meja ada empat buah.",
        options = listOf(
            "Di atas meja ada empat buah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di atas meja ada empat buah.",
        audioToSpeak = "桌子上有四个。"
    ),
    Exercise(
        id = "u3_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下午 三 点 见",
        targetPinyin = "Xiàwǔ sān diǎn jiàn",
        targetTranslation = "Sampai jumpa pukul tiga sore.",
        sentenceWithBlank = "Sampai jumpa pukul ________ sore.",
        options = listOf("dua", "tiga", "satu", "empat"),
        correctAnswer = "tiga",
        audioToSpeak = "下午三点见。"
    ),
    Exercise(
        id = "u3_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sampai jumpa pukul tiga sore.",
        targetHanzi = "下午 三 点 见",
        targetPinyin = "Xiàwǔ sān diǎn jiàn",
        wordChips = listOf("点:diǎn", "见:jiàn", "三:sān", "下午:Xiàwǔ"),
        correctAnswer = "下午,三,点,见",
        illustrationRes = 0,
        audioToSpeak = "下午三点见。"
    ),
    Exercise(
        id = "u3_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di atas meja ada empat buah.",
        targetHanzi = "桌子 上 有 四 个",
        targetPinyin = "Zhuōzi shàng yǒu sì gè",
        wordChips = listOf("有:yǒu", "个:gè", "四:sì", "上:shàng", "桌子:Zhuōzi"),
        correctAnswer = "桌子,上,有,四,个",
        audioToSpeak = "桌子上有四个。"
    )
)

val bab3Stage2Part2Exercises = listOf(
    Exercise(
        id = "u3_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "三",
        targetPinyin = "sān",
        targetTranslation = "tiga",
        correctAnswer = "tiga",
        audioToSpeak = "三",
        pictureOptions = listOf(
            PictureOption("u3_s2_p2_p1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u3_s2_p2_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u3_s2_p2_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u3_s2_p2_p1_1", "tiga", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u3_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "四",
        targetPinyin = "sì",
        targetTranslation = "empat",
        correctAnswer = "empat",
        audioToSpeak = "四",
        pictureOptions = listOf(
            PictureOption("u3_s2_p2_p2_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u3_s2_p2_p2_1", "empat", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s2_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u3_s2_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u3_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一",
        targetPinyin = "yī",
        targetTranslation = "satu",
        correctAnswer = "satu",
        audioToSpeak = "一",
        pictureOptions = listOf(
            PictureOption("u3_s2_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u3_s2_p2_q3_pc1_opt3", "satu", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s2_p2_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u3_s2_p2_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u3_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "二",
        targetPinyin = "èr",
        targetTranslation = "dua",
        correctAnswer = "dua",
        audioToSpeak = "二",
        pictureOptions = listOf(
            PictureOption("u3_s2_p2_q3_pc2_opt1", "dua", "", R.drawable.art_num_digits, true),
            PictureOption("u3_s2_p2_q3_pc2_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u3_s2_p2_q3_pc2_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u3_s2_p2_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u3_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u3_s2_p2_q3_1", "三", "sān", "tiga"),
            MatchPairItem("u3_s2_p2_q3_2", "四", "sì", "empat"),
            MatchPairItem("u3_s2_p2_q3_3", "一", "yī", "satu"),
            MatchPairItem("u3_s2_p2_q3_4", "二", "èr", "dua")
        )
    ),
    Exercise(
        id = "u3_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tiga",
        sentenceWithBlank = "三 (________)",
        targetHanzi = "三",
        targetPinyin = "sān",
        correctAnswer = "san",
        keyboardKeys = listOf("s", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "三"
    ),
    Exercise(
        id = "u3_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "empat",
        sentenceWithBlank = "四 (________)",
        targetHanzi = "四",
        targetPinyin = "sì",
        correctAnswer = "si",
        keyboardKeys = listOf("s", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "四"
    ),
    Exercise(
        id = "u3_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 班有 三 位 印尼 同学",
        targetPinyin = "Wǒmen bānyǒu sān wèi Yìnní tóngxué",
        targetTranslation = "Di kelas kami ada tiga teman dari Indonesia.",
        options = listOf(
            "Di kelas kami ada tiga teman dari Indonesia.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di kelas kami ada tiga teman dari Indonesia.",
        audioToSpeak = "我们班有三位印尼同学。"
    ),
    Exercise(
        id = "u3_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 每天 下午 四点 去 跑步",
        targetPinyin = "Tā měitiān xiàwǔ sìdiǎn qù pǎobù",
        targetTranslation = "Dia setiap hari pukul empat sore pergi berlari.",
        options = listOf(
            "Dia setiap hari pukul empat sore pergi berlari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia setiap hari pukul empat sore pergi berlari.",
        audioToSpeak = "他每天下午四点去跑步。"
    ),
    Exercise(
        id = "u3_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 班有 三 位 印尼 同学",
        targetPinyin = "Wǒmen bānyǒu sān wèi Yìnní tóngxué",
        targetTranslation = "Di kelas kami ada tiga teman dari Indonesia.",
        sentenceWithBlank = "Di kelas kami ada ________ teman dari Indonesia.",
        options = listOf("dua", "tiga", "empat", "satu"),
        correctAnswer = "tiga",
        audioToSpeak = "我们班有三位印尼同学。"
    ),
    Exercise(
        id = "u3_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di kelas kami ada tiga teman dari Indonesia.",
        targetHanzi = "我们 班有 三 位 印尼 同学",
        targetPinyin = "Wǒmen bānyǒu sān wèi Yìnní tóngxué",
        wordChips = listOf("班有:bānyǒu", "三:sān", "我们:Wǒmen", "印尼:Yìnní", "同学:tóngxué", "位:wèi"),
        correctAnswer = "我们,班有,三,位,印尼,同学",
        illustrationRes = 0,
        audioToSpeak = "我们班有三位印尼同学。"
    ),
    Exercise(
        id = "u3_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia setiap hari pukul empat sore pergi berlari.",
        targetHanzi = "他 每天 下午 四点 去 跑步",
        targetPinyin = "Tā měitiān xiàwǔ sìdiǎn qù pǎobù",
        wordChips = listOf("去:qù", "每天:měitiān", "他:Tā", "四点:sìdiǎn", "跑步:pǎobù", "下午:xiàwǔ"),
        correctAnswer = "他,每天,下午,四点,去,跑步",
        audioToSpeak = "他每天下午四点去跑步。"
    )
)
