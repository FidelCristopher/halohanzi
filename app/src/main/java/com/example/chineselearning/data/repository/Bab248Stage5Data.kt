package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 248 - Stage 5: Arah, Meter Persegi & Tempat Jauh
 * Kosakata: 方位 (fāngwèi), 平方米 (píngfāngmǐ), 远方 (yuǎnfāng)
 */

val bab248Stage5Part1Exercises = listOf(
    Exercise(
        id = "u248_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这套新公寓的面积大约九十平方米",
        targetPinyin = "Zhètào xīn gōngyù de miànjī dàyuē jiǔshí píngfāngmǐ",
        targetTranslation = "Luas apartemen baru ini sekitar sembilan puluh meter persegi.",
        dialogueSpeakerText = "在野外可以通过太阳辨别方位",
        dialogueSpeakerPinyin = "Zài yěwài kěyǐ tōngguò tàiyáng biànbié fāngwèi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("面积:miànjī", "平方米:píngfāngmǐ", "新:xīn", "九十:jiǔshí", "公寓:gōngyù", "这套:Zhètào", "的:de", "大约:dàyuē"),
        correctAnswer = "这套,新,公寓,的,面积,大约,九十,平方米",
        audioToSpeak = "这套新公寓的面积大约九十平方米。"
    ),
    Exercise(
        id = "u248_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "在野外可以通过太阳辨别方位",
        targetPinyin = "Zài yěwài kěyǐ tōngguò tàiyáng biànbié fāngwèi",
        targetTranslation = "Di alam terbuka kita bisa mengenali arah melalui matahari.",
        dialogueSpeakerText = "这套新公寓的面积大约九十平方米",
        dialogueSpeakerPinyin = "Zhètào xīn gōngyù de miànjī dàyuē jiǔshí píngfāngmǐ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("野外:yěwài", "通过:tōngguò", "太阳:tàiyáng", "方位:fāngwèi", "可以:kěyǐ", "辨别:biànbié", "在:Zài"),
        correctAnswer = "在,野外,可以,通过,太阳,辨别,方位",
        audioToSpeak = "在野外可以通过太阳辨别方位。"
    ),
    Exercise(
        id = "u248_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这套新公寓的面积大约九十平方米",
        targetPinyin = "Zhètào xīn gōngyù de miànjī dàyuē jiǔshí píngfāngmǐ",
        targetTranslation = "Luas apartemen baru ini sekitar sembilan puluh meter persegi.",
        sentenceWithBlank = "____ 新 公寓 的 面积 大约 九十 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这套:Zhètào", "平方米:píngfāngmǐ", "面积:miànjī", "新:xīn"),
        correctAnswer = "这套,平方米",
        audioToSpeak = "这套新公寓的面积大约九十平方米。"
    ),
    Exercise(
        id = "u248_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "在野外可以通过太阳辨别方位",
        targetPinyin = "Zài yěwài kěyǐ tōngguò tàiyáng biànbié fāngwèi",
        targetTranslation = "Di alam terbuka kita bisa mengenali arah melalui matahari.",
        sentenceWithBlank = "____ 野外 可以 通过 太阳 辨别 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("在:Zài", "方位:fāngwèi", "野外:yěwài", "通过:tōngguò"),
        correctAnswer = "在,方位",
        audioToSpeak = "在野外可以通过太阳辨别方位。"
    ),
    Exercise(
        id = "u248_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "方位",
        targetPinyin = "fāngwèi",
        targetTranslation = "arah / posisi",
        correctAnswer = "arah / posisi",
        audioToSpeak = "方位",
        pictureOptions = listOf(
            PictureOption("u248_s5_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u248_s5_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u248_s5_p1_p1_1", "arah / posisi", "", R.drawable.art_gram_future, true),
            PictureOption("u248_s5_p1_p1_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u248_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平方米",
        targetPinyin = "píngfāngmǐ",
        targetTranslation = "meter persegi",
        correctAnswer = "meter persegi",
        audioToSpeak = "平方米",
        pictureOptions = listOf(
            PictureOption("u248_s5_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u248_s5_p1_p2_1", "meter persegi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u248_s5_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u248_s5_p1_p2_2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u248_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "政策",
        targetPinyin = "zhèngcè",
        targetTranslation = "kebijakan",
        correctAnswer = "kebijakan",
        audioToSpeak = "政策",
        pictureOptions = listOf(
            PictureOption("u248_s5_p1_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u248_s5_p1_q3_pc1_opt4", "kebijakan", "", R.drawable.art_law_court, true),
            PictureOption("u248_s5_p1_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u248_s5_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u248_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "官方",
        targetPinyin = "guānfāng",
        targetTranslation = "resmi (pemerintah/lembaga)",
        correctAnswer = "resmi (pemerintah/lembaga)",
        audioToSpeak = "官方",
        pictureOptions = listOf(
            PictureOption("u248_s5_p1_q3_pc2_opt4", "resmi (pemerintah/lembaga)", "", R.drawable.art_law_court, true),
            PictureOption("u248_s5_p1_q3_pc2_opt1", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u248_s5_p1_q3_pc2_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u248_s5_p1_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u248_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u248_s5_p1_q3_1", "方位", "fāngwèi", "arah / posisi"),
            MatchPairItem("u248_s5_p1_q3_2", "平方米", "píngfāngmǐ", "meter persegi"),
            MatchPairItem("u248_s5_p1_q3_3", "政策", "zhèngcè", "kebijakan"),
            MatchPairItem("u248_s5_p1_q3_4", "官方", "guānfāng", "resmi (pemerintah/lembaga)")
        )
    ),
    Exercise(
        id = "u248_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "arah / posisi",
        sentenceWithBlank = "方位 (________)",
        targetHanzi = "方位",
        targetPinyin = "fāngwèi",
        correctAnswer = "fangwei",
        keyboardKeys = listOf("f", "a", "n", "g", "w", "e", "i", "o", "u", "b", "d", "h"),
        audioToSpeak = "方位"
    ),
    Exercise(
        id = "u248_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meter persegi",
        sentenceWithBlank = "平方米 (________)",
        targetHanzi = "平方米",
        targetPinyin = "píngfāngmǐ",
        correctAnswer = "pingfangmi",
        keyboardKeys = listOf("p", "i", "n", "g", "f", "a", "m", "e", "o", "u", "b", "d"),
        audioToSpeak = "平方米"
    ),
    Exercise(
        id = "u248_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这套 新 公寓 的 面积 大约 九十 平方米",
        targetPinyin = "Zhètào xīn gōngyù de miànjī dàyuē jiǔshí píngfāngmǐ",
        targetTranslation = "Luas apartemen baru ini sekitar sembilan puluh meter persegi.",
        options = listOf(
            "Luas apartemen baru ini sekitar sembilan puluh meter persegi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Luas apartemen baru ini sekitar sembilan puluh meter persegi.",
        audioToSpeak = "这套新公寓的面积大约九十平方米。"
    ),
    Exercise(
        id = "u248_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 野外 可以 通过 太阳 辨别 方位",
        targetPinyin = "Zài yěwài kěyǐ tōngguò tàiyáng biànbié fāngwèi",
        targetTranslation = "Di alam terbuka kita bisa mengenali arah melalui matahari.",
        options = listOf(
            "Di alam terbuka kita bisa mengenali arah melalui matahari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di alam terbuka kita bisa mengenali arah melalui matahari.",
        audioToSpeak = "在野外可以通过太阳辨别方位。"
    ),
    Exercise(
        id = "u248_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这套 新 公寓 的 面积 大约 九十 平方米",
        targetPinyin = "Zhètào xīn gōngyù de miànjī dàyuē jiǔshí píngfāngmǐ",
        targetTranslation = "Luas apartemen baru ini sekitar sembilan puluh meter persegi.",
        sentenceWithBlank = "Arti dari 「方位」 adalah ________.",
        options = listOf("resmi (pemerintah", "mekanisme", "kebijakan", "arah"),
        correctAnswer = "arah",
        audioToSpeak = "这套新公寓的面积大约九十平方米。"
    ),
    Exercise(
        id = "u248_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Luas apartemen baru ini sekitar sembilan puluh meter persegi.",
        targetHanzi = "这套 新 公寓 的 面积 大约 九十 平方米",
        targetPinyin = "Zhètào xīn gōngyù de miànjī dàyuē jiǔshí píngfāngmǐ",
        wordChips = listOf("面积:miànjī", "平方米:píngfāngmǐ", "新:xīn", "九十:jiǔshí", "公寓:gōngyù", "这套:Zhètào", "的:de", "大约:dàyuē"),
        correctAnswer = "这套,新,公寓,的,面积,大约,九十,平方米",
        illustrationRes = 0,
        audioToSpeak = "这套新公寓的面积大约九十平方米。"
    ),
    Exercise(
        id = "u248_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di alam terbuka kita bisa mengenali arah melalui matahari.",
        targetHanzi = "在 野外 可以 通过 太阳 辨别 方位",
        targetPinyin = "Zài yěwài kěyǐ tōngguò tàiyáng biànbié fāngwèi",
        wordChips = listOf("野外:yěwài", "通过:tōngguò", "太阳:tàiyáng", "方位:fāngwèi", "可以:kěyǐ", "辨别:biànbié", "在:Zài"),
        correctAnswer = "在,野外,可以,通过,太阳,辨别,方位",
        audioToSpeak = "在野外可以通过太阳辨别方位。"
    )
)

val bab248Stage5Part2Exercises = listOf(
    Exercise(
        id = "u248_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平方米",
        targetPinyin = "píngfāngmǐ",
        targetTranslation = "meter persegi",
        correctAnswer = "meter persegi",
        audioToSpeak = "平方米",
        pictureOptions = listOf(
            PictureOption("u248_s5_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u248_s5_p2_p1_1", "meter persegi", "", R.drawable.art_edu_study, true),
            PictureOption("u248_s5_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u248_s5_p2_p1_2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u248_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "远方",
        targetPinyin = "yuǎnfāng",
        targetTranslation = "tempat yang jauh",
        correctAnswer = "tempat yang jauh",
        audioToSpeak = "远方",
        pictureOptions = listOf(
            PictureOption("u248_s5_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u248_s5_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u248_s5_p2_p2_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u248_s5_p2_p2_1", "tempat yang jauh", "", R.drawable.art_gram_pointer_far, true)
        )
    ),
    Exercise(
        id = "u248_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "政策",
        targetPinyin = "zhèngcè",
        targetTranslation = "kebijakan",
        correctAnswer = "kebijakan",
        audioToSpeak = "政策",
        pictureOptions = listOf(
            PictureOption("u248_s5_p2_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u248_s5_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u248_s5_p2_q3_pc1_opt4", "kebijakan", "", R.drawable.art_law_court, true),
            PictureOption("u248_s5_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u248_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "官方",
        targetPinyin = "guānfāng",
        targetTranslation = "resmi (pemerintah/lembaga)",
        correctAnswer = "resmi (pemerintah/lembaga)",
        audioToSpeak = "官方",
        pictureOptions = listOf(
            PictureOption("u248_s5_p2_q3_pc2_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u248_s5_p2_q3_pc2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u248_s5_p2_q3_pc2_opt4", "resmi (pemerintah/lembaga)", "", R.drawable.art_law_court, true),
            PictureOption("u248_s5_p2_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u248_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u248_s5_p2_q3_1", "平方米", "píngfāngmǐ", "meter persegi"),
            MatchPairItem("u248_s5_p2_q3_2", "远方", "yuǎnfāng", "tempat yang jauh"),
            MatchPairItem("u248_s5_p2_q3_3", "政策", "zhèngcè", "kebijakan"),
            MatchPairItem("u248_s5_p2_q3_4", "官方", "guānfāng", "resmi (pemerintah/lembaga)")
        )
    ),
    Exercise(
        id = "u248_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meter persegi",
        sentenceWithBlank = "平方米 (________)",
        targetHanzi = "平方米",
        targetPinyin = "píngfāngmǐ",
        correctAnswer = "pingfangmi",
        keyboardKeys = listOf("p", "i", "n", "g", "f", "a", "m", "e", "o", "u", "b", "d"),
        audioToSpeak = "平方米"
    ),
    Exercise(
        id = "u248_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tempat yang jauh",
        sentenceWithBlank = "远方 (________)",
        targetHanzi = "远方",
        targetPinyin = "yuǎnfāng",
        correctAnswer = "yuanfang",
        keyboardKeys = listOf("y", "u", "a", "n", "f", "g", "e", "i", "o", "b", "d", "h"),
        audioToSpeak = "远方"
    ),
    Exercise(
        id = "u248_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "趁着 假期 我 想 去 远方 看看 风景",
        targetPinyin = "Chènzhe jiàqī wǒ xiǎng qù yuǎnfāng kànkan fēngjǐng",
        targetTranslation = "Mumpung liburan, saya ingin pergi ke tempat jauh melihat pemandangan.",
        options = listOf(
            "Mumpung liburan, saya ingin pergi ke tempat jauh melihat pemandangan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mumpung liburan, saya ingin pergi ke tempat jauh melihat pemandangan.",
        audioToSpeak = "趁着假期我想去远方看看风景。"
    ),
    Exercise(
        id = "u248_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "客厅 宽敞 明亮 足足 有 三十 平方米",
        targetPinyin = "Kètīng kuānchang míngliàng zúzú yǒu sānshí píngfāngmǐ",
        targetTranslation = "Ruang tamu luas dan terang, genap tiga puluh meter persegi.",
        options = listOf(
            "Ruang tamu luas dan terang, genap tiga puluh meter persegi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ruang tamu luas dan terang, genap tiga puluh meter persegi.",
        audioToSpeak = "客厅宽敞明亮足足有三十平方米。"
    ),
    Exercise(
        id = "u248_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "趁着 假期 我 想 去 远方 看看 风景",
        targetPinyin = "Chènzhe jiàqī wǒ xiǎng qù yuǎnfāng kànkan fēngjǐng",
        targetTranslation = "Mumpung liburan, saya ingin pergi ke tempat jauh melihat pemandangan.",
        sentenceWithBlank = "Arti dari 「平方米」 adalah ________.",
        options = listOf("mekanisme", "resmi (pemerintah", "kebijakan", "meter persegi"),
        correctAnswer = "meter persegi",
        audioToSpeak = "趁着假期我想去远方看看风景。"
    ),
    Exercise(
        id = "u248_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mumpung liburan, saya ingin pergi ke tempat jauh melihat pemandangan.",
        targetHanzi = "趁着 假期 我 想 去 远方 看看 风景",
        targetPinyin = "Chènzhe jiàqī wǒ xiǎng qù yuǎnfāng kànkan fēngjǐng",
        wordChips = listOf("风景:fēngjǐng", "趁着:Chènzhe", "想:xiǎng", "看看:kànkan", "远方:yuǎnfāng", "我:wǒ", "去:qù", "假期:jiàqī"),
        correctAnswer = "趁着,假期,我,想,去,远方,看看,风景",
        illustrationRes = 0,
        audioToSpeak = "趁着假期我想去远方看看风景。"
    ),
    Exercise(
        id = "u248_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ruang tamu luas dan terang, genap tiga puluh meter persegi.",
        targetHanzi = "客厅 宽敞 明亮 足足 有 三十 平方米",
        targetPinyin = "Kètīng kuānchang míngliàng zúzú yǒu sānshí píngfāngmǐ",
        wordChips = listOf("客厅:Kètīng", "宽敞:kuānchang", "明亮:míngliàng", "三十:sānshí", "有:yǒu", "足足:zúzú", "平方米:píngfāngmǐ"),
        correctAnswer = "客厅,宽敞,明亮,足足,有,三十,平方米",
        audioToSpeak = "客厅宽敞明亮足足有三十平方米。"
    )
)
