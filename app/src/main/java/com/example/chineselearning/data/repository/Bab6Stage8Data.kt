package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 6 - Stage 8: Kursi & Usia
 * Kosakata: 椅子 (yǐzi), 岁 (suì)
 */

val bab6Stage8Part1Exercises = listOf(
    Exercise(
        id = "u6_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请坐这把椅子",
        targetPinyin = "Qǐng zuò zhè bǎ yǐzi",
        targetTranslation = "Silakan duduk di kursi ini.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这:zhè", "坐:zuò", "椅子:yǐzi", "请:Qǐng", "把:bǎ"),
        correctAnswer = "请,坐,这,把,椅子",
        audioToSpeak = "请坐这把椅子。"
    ),
    Exercise(
        id = "u6_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "弟弟今年五岁",
        targetPinyin = "Dìdi jīnnián wǔ suì",
        targetTranslation = "Adik tahun ini lima tahun.",
        dialogueSpeakerText = "请问，是什么时候？",
        dialogueSpeakerPinyin = "Qǐngwèn, shì shénme shíhou?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("弟弟:Dìdi", "岁:suì", "五:wǔ", "今年:jīnnián"),
        correctAnswer = "弟弟,今年,五,岁",
        audioToSpeak = "弟弟今年五岁。"
    ),
    Exercise(
        id = "u6_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请坐这把椅子",
        targetPinyin = "Qǐng zuò zhè bǎ yǐzi",
        targetTranslation = "Silakan duduk di kursi ini.",
        sentenceWithBlank = "____ 坐 这 把 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "椅子:yǐzi", "这:zhè", "坐:zuò"),
        correctAnswer = "请,椅子",
        audioToSpeak = "请坐这把椅子。"
    ),
    Exercise(
        id = "u6_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "弟弟今年五岁",
        targetPinyin = "Dìdi jīnnián wǔ suì",
        targetTranslation = "Adik tahun ini lima tahun.",
        sentenceWithBlank = "____ 今年 五 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("弟弟:Dìdi", "岁:suì", "五:wǔ", "今年:jīnnián"),
        correctAnswer = "弟弟,岁",
        audioToSpeak = "弟弟今年五岁。"
    ),
    Exercise(
        id = "u6_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "椅子",
        targetPinyin = "yǐzi",
        targetTranslation = "kursi",
        correctAnswer = "kursi",
        audioToSpeak = "椅子",
        pictureOptions = listOf(
            PictureOption("u6_s8_p1_p1_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u6_s8_p1_p1_1", "kursi", "", R.drawable.art_fam_chair, true),
            PictureOption("u6_s8_p1_p1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u6_s8_p1_p1_3", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u6_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "岁",
        targetPinyin = "suì",
        targetTranslation = "tahun (usia)",
        correctAnswer = "tahun (usia)",
        audioToSpeak = "岁",
        pictureOptions = listOf(
            PictureOption("u6_s8_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u6_s8_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u6_s8_p1_p2_1", "tahun (usia)", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u6_s8_p1_p2_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u6_s8_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爸爸",
        targetPinyin = "bàba",
        targetTranslation = "ayah",
        correctAnswer = "ayah",
        audioToSpeak = "爸爸",
        pictureOptions = listOf(
            PictureOption("u6_s8_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u6_s8_p1_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u6_s8_p1_q3_pc1_opt1", "ayah", "", R.drawable.art_fam_father, true),
            PictureOption("u6_s8_p1_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u6_s8_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妈妈",
        targetPinyin = "māma",
        targetTranslation = "ibu",
        correctAnswer = "ibu",
        audioToSpeak = "妈妈",
        pictureOptions = listOf(
            PictureOption("u6_s8_p1_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u6_s8_p1_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u6_s8_p1_q3_pc2_opt4", "ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u6_s8_p1_q3_pc2_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u6_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u6_s8_p1_q3_1", "椅子", "yǐzi", "kursi"),
            MatchPairItem("u6_s8_p1_q3_2", "岁", "suì", "tahun (usia)"),
            MatchPairItem("u6_s8_p1_q3_3", "爸爸", "bàba", "ayah"),
            MatchPairItem("u6_s8_p1_q3_4", "妈妈", "māma", "ibu")
        )
    ),
    Exercise(
        id = "u6_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kursi",
        sentenceWithBlank = "椅子 (________)",
        targetHanzi = "椅子",
        targetPinyin = "yǐzi",
        correctAnswer = "yizi",
        keyboardKeys = listOf("y", "i", "z", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "椅子"
    ),
    Exercise(
        id = "u6_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahun (usia)",
        sentenceWithBlank = "岁 (________)",
        targetHanzi = "岁",
        targetPinyin = "suì",
        correctAnswer = "sui",
        keyboardKeys = listOf("s", "u", "i", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "岁"
    ),
    Exercise(
        id = "u6_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 坐 这 把 椅子",
        targetPinyin = "Qǐng zuò zhè bǎ yǐzi",
        targetTranslation = "Silakan duduk di kursi ini.",
        options = listOf(
            "Silakan duduk di kursi ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Silakan duduk di kursi ini.",
        audioToSpeak = "请坐这把椅子。"
    ),
    Exercise(
        id = "u6_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弟弟 今年 五 岁",
        targetPinyin = "Dìdi jīnnián wǔ suì",
        targetTranslation = "Adik tahun ini lima tahun.",
        options = listOf(
            "Adik tahun ini lima tahun.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik tahun ini lima tahun.",
        audioToSpeak = "弟弟今年五岁。"
    ),
    Exercise(
        id = "u6_s8_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 坐 这 把 椅子",
        targetPinyin = "Qǐng zuò zhè bǎ yǐzi",
        targetTranslation = "Silakan duduk di kursi ini.",
        sentenceWithBlank = "Silakan duduk di ________ ini.",
        options = listOf("ayah", "ibu", "kursi", "kakak laki-laki"),
        correctAnswer = "kursi",
        audioToSpeak = "请坐这把椅子。"
    ),
    Exercise(
        id = "u6_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan duduk di kursi ini.",
        targetHanzi = "请 坐 这 把 椅子",
        targetPinyin = "Qǐng zuò zhè bǎ yǐzi",
        wordChips = listOf("这:zhè", "坐:zuò", "椅子:yǐzi", "请:Qǐng", "把:bǎ"),
        correctAnswer = "请,坐,这,把,椅子",
        illustrationRes = 0,
        audioToSpeak = "请坐这把椅子。"
    ),
    Exercise(
        id = "u6_s8_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Adik tahun ini lima tahun.",
        targetHanzi = "弟弟 今年 五 岁",
        targetPinyin = "Dìdi jīnnián wǔ suì",
        wordChips = listOf("弟弟:Dìdi", "岁:suì", "五:wǔ", "今年:jīnnián"),
        correctAnswer = "弟弟,今年,五,岁",
        audioToSpeak = "弟弟今年五岁。"
    )
)

val bab6Stage8Part2Exercises = listOf(
    Exercise(
        id = "u6_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "椅子",
        targetPinyin = "yǐzi",
        targetTranslation = "kursi",
        correctAnswer = "kursi",
        audioToSpeak = "椅子",
        pictureOptions = listOf(
            PictureOption("u6_s8_p2_p1_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u6_s8_p2_p1_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u6_s8_p2_p1_1", "kursi", "", R.drawable.art_fam_chair, true),
            PictureOption("u6_s8_p2_p1_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u6_s8_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "岁",
        targetPinyin = "suì",
        targetTranslation = "tahun (usia)",
        correctAnswer = "tahun (usia)",
        audioToSpeak = "岁",
        pictureOptions = listOf(
            PictureOption("u6_s8_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u6_s8_p2_p2_1", "tahun (usia)", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u6_s8_p2_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u6_s8_p2_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u6_s8_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爸爸",
        targetPinyin = "bàba",
        targetTranslation = "ayah",
        correctAnswer = "ayah",
        audioToSpeak = "爸爸",
        pictureOptions = listOf(
            PictureOption("u6_s8_p2_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u6_s8_p2_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u6_s8_p2_q3_pc1_opt4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u6_s8_p2_q3_pc1_opt2", "ayah", "", R.drawable.art_fam_father, true)
        )
    ),
    Exercise(
        id = "u6_s8_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妈妈",
        targetPinyin = "māma",
        targetTranslation = "ibu",
        correctAnswer = "ibu",
        audioToSpeak = "妈妈",
        pictureOptions = listOf(
            PictureOption("u6_s8_p2_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u6_s8_p2_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u6_s8_p2_q3_pc2_opt3", "ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u6_s8_p2_q3_pc2_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u6_s8_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u6_s8_p2_q3_1", "椅子", "yǐzi", "kursi"),
            MatchPairItem("u6_s8_p2_q3_2", "岁", "suì", "tahun (usia)"),
            MatchPairItem("u6_s8_p2_q3_3", "爸爸", "bàba", "ayah"),
            MatchPairItem("u6_s8_p2_q3_4", "妈妈", "māma", "ibu")
        )
    ),
    Exercise(
        id = "u6_s8_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kursi",
        sentenceWithBlank = "椅子 (________)",
        targetHanzi = "椅子",
        targetPinyin = "yǐzi",
        correctAnswer = "yizi",
        keyboardKeys = listOf("y", "i", "z", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "椅子"
    ),
    Exercise(
        id = "u6_s8_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahun (usia)",
        sentenceWithBlank = "岁 (________)",
        targetHanzi = "岁",
        targetPinyin = "suì",
        correctAnswer = "sui",
        keyboardKeys = listOf("s", "u", "i", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "岁"
    ),
    Exercise(
        id = "u6_s8_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "桌子 旁边 放着 两把 木 椅子",
        targetPinyin = "Zhuōzi pángbiān fàngzhe liǎngbǎ mù yǐzi",
        targetTranslation = "Di samping meja ada dua kursi kayu.",
        options = listOf(
            "Di samping meja ada dua kursi kayu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di samping meja ada dua kursi kayu.",
        audioToSpeak = "桌子旁边放着两把木椅子。"
    ),
    Exercise(
        id = "u6_s8_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小 弟弟 今年 刚满 五 岁",
        targetPinyin = "Xiǎo dìdi jīnnián gāngmǎn wǔ suì",
        targetTranslation = "Adik laki-laki tahun ini baru genap lima tahun.",
        options = listOf(
            "Adik laki-laki tahun ini baru genap lima tahun.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik laki-laki tahun ini baru genap lima tahun.",
        audioToSpeak = "小弟弟今年刚满五岁。"
    ),
    Exercise(
        id = "u6_s8_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "桌子 旁边 放着 两把 木 椅子",
        targetPinyin = "Zhuōzi pángbiān fàngzhe liǎngbǎ mù yǐzi",
        targetTranslation = "Di samping meja ada dua kursi kayu.",
        sentenceWithBlank = "Di samping meja ada dua ________ kayu.",
        options = listOf("kursi", "kakak laki-laki", "ayah", "ibu"),
        correctAnswer = "kursi",
        audioToSpeak = "桌子旁边放着两把木椅子。"
    ),
    Exercise(
        id = "u6_s8_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di samping meja ada dua kursi kayu.",
        targetHanzi = "桌子 旁边 放着 两把 木 椅子",
        targetPinyin = "Zhuōzi pángbiān fàngzhe liǎngbǎ mù yǐzi",
        wordChips = listOf("木:mù", "桌子:Zhuōzi", "椅子:yǐzi", "旁边:pángbiān", "放着:fàngzhe", "两把:liǎngbǎ"),
        correctAnswer = "桌子,旁边,放着,两把,木,椅子",
        illustrationRes = 0,
        audioToSpeak = "桌子旁边放着两把木椅子。"
    ),
    Exercise(
        id = "u6_s8_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Adik laki-laki tahun ini baru genap lima tahun.",
        targetHanzi = "小 弟弟 今年 刚满 五 岁",
        targetPinyin = "Xiǎo dìdi jīnnián gāngmǎn wǔ suì",
        wordChips = listOf("岁:suì", "弟弟:dìdi", "小:Xiǎo", "今年:jīnnián", "刚满:gāngmǎn", "五:wǔ"),
        correctAnswer = "小,弟弟,今年,刚满,五,岁",
        audioToSpeak = "小弟弟今年刚满五岁。"
    )
)
