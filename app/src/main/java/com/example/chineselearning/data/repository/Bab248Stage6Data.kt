package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 248 - Stage 6: Zat Padat, Zat Cair & Kaleng
 * Kosakata: 固体 (gùtǐ), 液体 (yètǐ), 罐 (guàn)
 */

val bab248Stage6Part1Exercises = listOf(
    Exercise(
        id = "u248_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "水在零度以下会结冰变成固体",
        targetPinyin = "Shuǐ zài língdù yǐxià huì jiébīng biànchéng gùtǐ",
        targetTranslation = "Air di bawah nol derajat akan membeku menjadi zat padat.",
        dialogueSpeakerText = "坐飞机时随身携带的液体不能超量",
        dialogueSpeakerPinyin = "Zuòfēijī shí suíshēn xiédài de yètǐ bùnéng chāoliàng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("以下:yǐxià", "固体:gùtǐ", "结冰:jiébīng", "在:zài", "会:huì", "水:Shuǐ", "变成:biànchéng", "零度:língdù"),
        correctAnswer = "水,在,零度,以下,会,结冰,变成,固体",
        audioToSpeak = "水在零度以下会结冰变成固体。"
    ),
    Exercise(
        id = "u248_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "坐飞机时随身携带的液体不能超量",
        targetPinyin = "Zuòfēijī shí suíshēn xiédài de yètǐ bùnéng chāoliàng",
        targetTranslation = "Saat naik pesawat, cairan yang dibawa ke kabin tidak boleh melebihi batas.",
        dialogueSpeakerText = "水在零度以下会结冰变成固体",
        dialogueSpeakerPinyin = "Shuǐ zài língdù yǐxià huì jiébīng biànchéng gùtǐ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("坐飞机:Zuòfēijī", "的:de", "携带:xiédài", "时:shí", "随身:suíshēn", "液体:yètǐ", "超量:chāoliàng", "不能:bùnéng"),
        correctAnswer = "坐飞机,时,随身,携带,的,液体,不能,超量",
        audioToSpeak = "坐飞机时随身携带的液体不能超量。"
    ),
    Exercise(
        id = "u248_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "水在零度以下会结冰变成固体",
        targetPinyin = "Shuǐ zài língdù yǐxià huì jiébīng biànchéng gùtǐ",
        targetTranslation = "Air di bawah nol derajat akan membeku menjadi zat padat.",
        sentenceWithBlank = "____ 在 零度 以下 会 结冰 变成 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("水:Shuǐ", "固体:gùtǐ", "以下:yǐxià", "结冰:jiébīng"),
        correctAnswer = "水,固体",
        audioToSpeak = "水在零度以下会结冰变成固体。"
    ),
    Exercise(
        id = "u248_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "坐飞机时随身携带的液体不能超量",
        targetPinyin = "Zuòfēijī shí suíshēn xiédài de yètǐ bùnéng chāoliàng",
        targetTranslation = "Saat naik pesawat, cairan yang dibawa ke kabin tidak boleh melebihi batas.",
        sentenceWithBlank = "____ 时 随身 携带 的 液体 不能 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("坐飞机:Zuòfēijī", "超量:chāoliàng", "的:de", "携带:xiédài"),
        correctAnswer = "坐飞机,超量",
        audioToSpeak = "坐飞机时随身携带的液体不能超量。"
    ),
    Exercise(
        id = "u248_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "固体",
        targetPinyin = "gùtǐ",
        targetTranslation = "zat padat",
        correctAnswer = "zat padat",
        audioToSpeak = "固体",
        pictureOptions = listOf(
            PictureOption("u248_s6_p1_p1_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u248_s6_p1_p1_1", "zat padat", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u248_s6_p1_p1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u248_s6_p1_p1_3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u248_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "液体",
        targetPinyin = "yètǐ",
        targetTranslation = "zat cair",
        correctAnswer = "zat cair",
        audioToSpeak = "液体",
        pictureOptions = listOf(
            PictureOption("u248_s6_p1_p2_1", "zat cair", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u248_s6_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u248_s6_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u248_s6_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u248_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "政策",
        targetPinyin = "zhèngcè",
        targetTranslation = "kebijakan",
        correctAnswer = "kebijakan",
        audioToSpeak = "政策",
        pictureOptions = listOf(
            PictureOption("u248_s6_p1_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u248_s6_p1_q3_pc1_opt4", "kebijakan", "", R.drawable.art_law_court, true),
            PictureOption("u248_s6_p1_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u248_s6_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u248_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "官方",
        targetPinyin = "guānfāng",
        targetTranslation = "resmi (pemerintah/lembaga)",
        correctAnswer = "resmi (pemerintah/lembaga)",
        audioToSpeak = "官方",
        pictureOptions = listOf(
            PictureOption("u248_s6_p1_q3_pc2_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u248_s6_p1_q3_pc2_opt1", "resmi (pemerintah/lembaga)", "", R.drawable.art_law_court, true),
            PictureOption("u248_s6_p1_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u248_s6_p1_q3_pc2_opt3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u248_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u248_s6_p1_q3_1", "固体", "gùtǐ", "zat padat"),
            MatchPairItem("u248_s6_p1_q3_2", "液体", "yètǐ", "zat cair"),
            MatchPairItem("u248_s6_p1_q3_3", "政策", "zhèngcè", "kebijakan"),
            MatchPairItem("u248_s6_p1_q3_4", "官方", "guānfāng", "resmi (pemerintah/lembaga)")
        )
    ),
    Exercise(
        id = "u248_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "zat padat",
        sentenceWithBlank = "固体 (________)",
        targetHanzi = "固体",
        targetPinyin = "gùtǐ",
        correctAnswer = "guti",
        keyboardKeys = listOf("g", "u", "t", "i", "a", "e", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "固体"
    ),
    Exercise(
        id = "u248_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "zat cair",
        sentenceWithBlank = "液体 (________)",
        targetHanzi = "液体",
        targetPinyin = "yètǐ",
        correctAnswer = "yeti",
        keyboardKeys = listOf("y", "e", "t", "i", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "液体"
    ),
    Exercise(
        id = "u248_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "水 在 零度 以下 会 结冰 变成 固体",
        targetPinyin = "Shuǐ zài língdù yǐxià huì jiébīng biànchéng gùtǐ",
        targetTranslation = "Air di bawah nol derajat akan membeku menjadi zat padat.",
        options = listOf(
            "Air di bawah nol derajat akan membeku menjadi zat padat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Air di bawah nol derajat akan membeku menjadi zat padat.",
        audioToSpeak = "水在零度以下会结冰变成固体。"
    ),
    Exercise(
        id = "u248_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坐飞机 时 随身 携带 的 液体 不能 超量",
        targetPinyin = "Zuòfēijī shí suíshēn xiédài de yètǐ bùnéng chāoliàng",
        targetTranslation = "Saat naik pesawat, cairan yang dibawa ke kabin tidak boleh melebihi batas.",
        options = listOf(
            "Saat naik pesawat, cairan yang dibawa ke kabin tidak boleh melebihi batas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat naik pesawat, cairan yang dibawa ke kabin tidak boleh melebihi batas.",
        audioToSpeak = "坐飞机时随身携带的液体不能超量。"
    ),
    Exercise(
        id = "u248_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "水 在 零度 以下 会 结冰 变成 固体",
        targetPinyin = "Shuǐ zài língdù yǐxià huì jiébīng biànchéng gùtǐ",
        targetTranslation = "Air di bawah nol derajat akan membeku menjadi zat padat.",
        sentenceWithBlank = "Air di bawah nol derajat akan membeku menjadi ________.",
        options = listOf("resmi (pemerintah", "mekanisme", "zat padat", "kebijakan"),
        correctAnswer = "zat padat",
        audioToSpeak = "水在零度以下会结冰变成固体。"
    ),
    Exercise(
        id = "u248_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Air di bawah nol derajat akan membeku menjadi zat padat.",
        targetHanzi = "水 在 零度 以下 会 结冰 变成 固体",
        targetPinyin = "Shuǐ zài língdù yǐxià huì jiébīng biànchéng gùtǐ",
        wordChips = listOf("以下:yǐxià", "固体:gùtǐ", "结冰:jiébīng", "在:zài", "会:huì", "水:Shuǐ", "变成:biànchéng", "零度:língdù"),
        correctAnswer = "水,在,零度,以下,会,结冰,变成,固体",
        illustrationRes = 0,
        audioToSpeak = "水在零度以下会结冰变成固体。"
    ),
    Exercise(
        id = "u248_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat naik pesawat, cairan yang dibawa ke kabin tidak boleh melebihi batas.",
        targetHanzi = "坐飞机 时 随身 携带 的 液体 不能 超量",
        targetPinyin = "Zuòfēijī shí suíshēn xiédài de yètǐ bùnéng chāoliàng",
        wordChips = listOf("坐飞机:Zuòfēijī", "的:de", "携带:xiédài", "时:shí", "随身:suíshēn", "液体:yètǐ", "超量:chāoliàng", "不能:bùnéng"),
        correctAnswer = "坐飞机,时,随身,携带,的,液体,不能,超量",
        audioToSpeak = "坐飞机时随身携带的液体不能超量。"
    )
)

val bab248Stage6Part2Exercises = listOf(
    Exercise(
        id = "u248_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "液体",
        targetPinyin = "yètǐ",
        targetTranslation = "zat cair",
        correctAnswer = "zat cair",
        audioToSpeak = "液体",
        pictureOptions = listOf(
            PictureOption("u248_s6_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u248_s6_p2_p1_1", "zat cair", "", R.drawable.art_med_pharmacy, true),
            PictureOption("u248_s6_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u248_s6_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u248_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "罐",
        targetPinyin = "guàn",
        targetTranslation = "kaleng / stoples",
        correctAnswer = "kaleng / stoples",
        audioToSpeak = "罐",
        pictureOptions = listOf(
            PictureOption("u248_s6_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u248_s6_p2_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u248_s6_p2_p2_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u248_s6_p2_p2_1", "kaleng / stoples", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u248_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "政策",
        targetPinyin = "zhèngcè",
        targetTranslation = "kebijakan",
        correctAnswer = "kebijakan",
        audioToSpeak = "政策",
        pictureOptions = listOf(
            PictureOption("u248_s6_p2_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u248_s6_p2_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u248_s6_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u248_s6_p2_q3_pc1_opt1", "kebijakan", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u248_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "官方",
        targetPinyin = "guānfāng",
        targetTranslation = "resmi (pemerintah/lembaga)",
        correctAnswer = "resmi (pemerintah/lembaga)",
        audioToSpeak = "官方",
        pictureOptions = listOf(
            PictureOption("u248_s6_p2_q3_pc2_opt4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u248_s6_p2_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u248_s6_p2_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u248_s6_p2_q3_pc2_opt3", "resmi (pemerintah/lembaga)", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u248_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u248_s6_p2_q3_1", "液体", "yètǐ", "zat cair"),
            MatchPairItem("u248_s6_p2_q3_2", "罐", "guàn", "kaleng / stoples"),
            MatchPairItem("u248_s6_p2_q3_3", "政策", "zhèngcè", "kebijakan"),
            MatchPairItem("u248_s6_p2_q3_4", "官方", "guānfāng", "resmi (pemerintah/lembaga)")
        )
    ),
    Exercise(
        id = "u248_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "zat cair",
        sentenceWithBlank = "液体 (________)",
        targetHanzi = "液体",
        targetPinyin = "yètǐ",
        correctAnswer = "yeti",
        keyboardKeys = listOf("y", "e", "t", "i", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "液体"
    ),
    Exercise(
        id = "u248_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kaleng / stoples",
        sentenceWithBlank = "罐 (________)",
        targetHanzi = "罐",
        targetPinyin = "guàn",
        correctAnswer = "guan",
        keyboardKeys = listOf("g", "u", "a", "n", "e", "i", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "罐"
    ),
    Exercise(
        id = "u248_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "茶几 上 放着 一 罐 刚 买的 绿茶",
        targetPinyin = "Chájī shàng fàngzhe yí guàn gāng mǎide lǜchá",
        targetTranslation = "Di atas meja teh ada sekaleng teh hijau yang baru dibeli.",
        options = listOf(
            "Di atas meja teh ada sekaleng teh hijau yang baru dibeli.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di atas meja teh ada sekaleng teh hijau yang baru dibeli.",
        audioToSpeak = "茶几上放着一罐刚买的绿茶。"
    ),
    Exercise(
        id = "u248_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 帮 我 递 过来 那 罐 蜂蜜",
        targetPinyin = "Qǐng bāng wǒ dì guòlái nà guàn fēngmì",
        targetTranslation = "Tolong ambilkan saya stoples madu itu.",
        options = listOf(
            "Tolong ambilkan saya stoples madu itu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong ambilkan saya stoples madu itu.",
        audioToSpeak = "请帮我递过来那罐蜂蜜。"
    ),
    Exercise(
        id = "u248_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "茶几 上 放着 一 罐 刚 买的 绿茶",
        targetPinyin = "Chájī shàng fàngzhe yí guàn gāng mǎide lǜchá",
        targetTranslation = "Di atas meja teh ada sekaleng teh hijau yang baru dibeli.",
        sentenceWithBlank = "Arti dari 「液体」 adalah ________.",
        options = listOf("mekanisme", "kebijakan", "zat cair", "resmi (pemerintah"),
        correctAnswer = "zat cair",
        audioToSpeak = "茶几上放着一罐刚买的绿茶。"
    ),
    Exercise(
        id = "u248_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di atas meja teh ada sekaleng teh hijau yang baru dibeli.",
        targetHanzi = "茶几 上 放着 一 罐 刚 买的 绿茶",
        targetPinyin = "Chájī shàng fàngzhe yí guàn gāng mǎide lǜchá",
        wordChips = listOf("绿茶:lǜchá", "茶几:Chájī", "放着:fàngzhe", "罐:guàn", "一:yí", "买的:mǎide", "上:shàng", "刚:gāng"),
        correctAnswer = "茶几,上,放着,一,罐,刚,买的,绿茶",
        illustrationRes = 0,
        audioToSpeak = "茶几上放着一罐刚买的绿茶。"
    ),
    Exercise(
        id = "u248_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong ambilkan saya stoples madu itu.",
        targetHanzi = "请 帮 我 递 过来 那 罐 蜂蜜",
        targetPinyin = "Qǐng bāng wǒ dì guòlái nà guàn fēngmì",
        wordChips = listOf("蜂蜜:fēngmì", "请:Qǐng", "过来:guòlái", "递:dì", "帮:bāng", "我:wǒ", "罐:guàn", "那:nà"),
        correctAnswer = "请,帮,我,递,过来,那,罐,蜂蜜",
        audioToSpeak = "请帮我递过来那罐蜂蜜。"
    )
)
