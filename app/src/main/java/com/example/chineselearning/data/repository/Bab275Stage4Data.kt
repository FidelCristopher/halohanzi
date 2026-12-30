package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 275 - Stage 4: Akhir Tahun, Tahun-Tahun Lalu & Akhir Bulan
 * Kosakata: 年终 (niánzhōng), 往年 (wǎngnián), 下旬 (xiàxún)
 */

val bab275Stage4Part1Exercises = listOf(
    Exercise(
        id = "u275_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "发了年终奖金后我给父母买了新衣服",
        targetPinyin = "Fāle niánzhōng jiǎngjīn hòuwǒ gěi fùmǔ mǎile xīnyīfu",
        targetTranslation = "Setelah bonus akhir tahun cair, saya membelikan baju baru untuk orang tua.",
        dialogueSpeakerText = "今年春天来得比往年早了半个月左右",
        dialogueSpeakerPinyin = "Jīnnián chūntiān láide bǐ wǎngnián zǎole bàngèyuè zuǒyòu",
        dialogueBlankIsFirst = true,
        wordChips = listOf("奖金:jiǎngjīn", "发了:Fāle", "后我:hòuwǒ", "给:gěi", "买了:mǎile", "新衣服:xīnyīfu", "年终:niánzhōng", "父母:fùmǔ"),
        correctAnswer = "发了,年终,奖金,后我,给,父母,买了,新衣服",
        audioToSpeak = "发了年终奖金后我给父母买了新衣服。"
    ),
    Exercise(
        id = "u275_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今年春天来得比往年早了半个月左右",
        targetPinyin = "Jīnnián chūntiān láide bǐ wǎngnián zǎole bàngèyuè zuǒyòu",
        targetTranslation = "Musim semi tahun ini datang sekitar setengah bulan lebih awal dari biasanya.",
        dialogueSpeakerText = "发了年终奖金后我给父母买了新衣服",
        dialogueSpeakerPinyin = "Fāle niánzhōng jiǎngjīn hòuwǒ gěi fùmǔ mǎile xīnyīfu",
        dialogueBlankIsFirst = false,
        wordChips = listOf("半个月:bàngèyuè", "左右:zuǒyòu", "比:bǐ", "春天:chūntiān", "今年:Jīnnián", "往年:wǎngnián", "来得:láide", "早了:zǎole"),
        correctAnswer = "今年,春天,来得,比,往年,早了,半个月,左右",
        audioToSpeak = "今年春天来得比往年早了半个月左右。"
    ),
    Exercise(
        id = "u275_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "发了年终奖金后我给父母买了新衣服",
        targetPinyin = "Fāle niánzhōng jiǎngjīn hòuwǒ gěi fùmǔ mǎile xīnyīfu",
        targetTranslation = "Setelah bonus akhir tahun cair, saya membelikan baju baru untuk orang tua.",
        sentenceWithBlank = "____ 年终 奖金 后我 给 父母 买了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("发了:Fāle", "新衣服:xīnyīfu", "奖金:jiǎngjīn", "后我:hòuwǒ"),
        correctAnswer = "发了,新衣服",
        audioToSpeak = "发了年终奖金后我给父母买了新衣服。"
    ),
    Exercise(
        id = "u275_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今年春天来得比往年早了半个月左右",
        targetPinyin = "Jīnnián chūntiān láide bǐ wǎngnián zǎole bàngèyuè zuǒyòu",
        targetTranslation = "Musim semi tahun ini datang sekitar setengah bulan lebih awal dari biasanya.",
        sentenceWithBlank = "____ 春天 来得 比 往年 早了 半个月 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今年:Jīnnián", "左右:zuǒyòu", "半个月:bàngèyuè", "比:bǐ"),
        correctAnswer = "今年,左右",
        audioToSpeak = "今年春天来得比往年早了半个月左右。"
    ),
    Exercise(
        id = "u275_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "年终",
        targetPinyin = "niánzhōng",
        targetTranslation = "akhir tahun",
        correctAnswer = "akhir tahun",
        audioToSpeak = "年终",
        pictureOptions = listOf(
            PictureOption("u275_s4_p1_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u275_s4_p1_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u275_s4_p1_p1_1", "akhir tahun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u275_s4_p1_p1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u275_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "往年",
        targetPinyin = "wǎngnián",
        targetTranslation = "tahun-tahun sebelumnya",
        correctAnswer = "tahun-tahun sebelumnya",
        audioToSpeak = "往年",
        pictureOptions = listOf(
            PictureOption("u275_s4_p1_p2_1", "tahun-tahun sebelumnya", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u275_s4_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u275_s4_p1_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u275_s4_p1_p2_2", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u275_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精通",
        targetPinyin = "jīngtōng",
        targetTranslation = "menguasai dengan mahir",
        correctAnswer = "menguasai dengan mahir",
        audioToSpeak = "精通",
        pictureOptions = listOf(
            PictureOption("u275_s4_p1_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u275_s4_p1_q3_pc1_opt1", "menguasai dengan mahir", "", R.drawable.art_edu_study, true),
            PictureOption("u275_s4_p1_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u275_s4_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u275_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一贯",
        targetPinyin = "yíguàn",
        targetTranslation = "konsisten / selalu",
        correctAnswer = "konsisten / selalu",
        audioToSpeak = "一贯",
        pictureOptions = listOf(
            PictureOption("u275_s4_p1_q3_pc2_opt2", "konsisten / selalu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u275_s4_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u275_s4_p1_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u275_s4_p1_q3_pc2_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u275_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u275_s4_p1_q3_1", "年终", "niánzhōng", "akhir tahun"),
            MatchPairItem("u275_s4_p1_q3_2", "往年", "wǎngnián", "tahun-tahun sebelumnya"),
            MatchPairItem("u275_s4_p1_q3_3", "精通", "jīngtōng", "menguasai dengan mahir"),
            MatchPairItem("u275_s4_p1_q3_4", "一贯", "yíguàn", "konsisten / selalu")
        )
    ),
    Exercise(
        id = "u275_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhir tahun",
        sentenceWithBlank = "年终 (________)",
        targetHanzi = "年终",
        targetPinyin = "niánzhōng",
        correctAnswer = "nianzhong",
        keyboardKeys = listOf("n", "i", "a", "z", "h", "o", "g", "e", "u", "b", "d", "j"),
        audioToSpeak = "年终"
    ),
    Exercise(
        id = "u275_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahun-tahun sebelumnya",
        sentenceWithBlank = "往年 (________)",
        targetHanzi = "往年",
        targetPinyin = "wǎngnián",
        correctAnswer = "wangnian",
        keyboardKeys = listOf("w", "a", "n", "g", "i", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "往年"
    ),
    Exercise(
        id = "u275_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "发了 年终 奖金 后我 给 父母 买了 新衣服",
        targetPinyin = "Fāle niánzhōng jiǎngjīn hòuwǒ gěi fùmǔ mǎile xīnyīfu",
        targetTranslation = "Setelah bonus akhir tahun cair, saya membelikan baju baru untuk orang tua.",
        options = listOf(
            "Setelah bonus akhir tahun cair, saya membelikan baju baru untuk orang tua.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah bonus akhir tahun cair, saya membelikan baju baru untuk orang tua.",
        audioToSpeak = "发了年终奖金后我给父母买了新衣服。"
    ),
    Exercise(
        id = "u275_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 春天 来得 比 往年 早了 半个月 左右",
        targetPinyin = "Jīnnián chūntiān láide bǐ wǎngnián zǎole bàngèyuè zuǒyòu",
        targetTranslation = "Musim semi tahun ini datang sekitar setengah bulan lebih awal dari biasanya.",
        options = listOf(
            "Musim semi tahun ini datang sekitar setengah bulan lebih awal dari biasanya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim semi tahun ini datang sekitar setengah bulan lebih awal dari biasanya.",
        audioToSpeak = "今年春天来得比往年早了半个月左右。"
    ),
    Exercise(
        id = "u275_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "发了 年终 奖金 后我 给 父母 买了 新衣服",
        targetPinyin = "Fāle niánzhōng jiǎngjīn hòuwǒ gěi fùmǔ mǎile xīnyīfu",
        targetTranslation = "Setelah bonus akhir tahun cair, saya membelikan baju baru untuk orang tua.",
        sentenceWithBlank = "Setelah bonus ________ cair, saya membelikan baju baru untuk orang tua.",
        options = listOf("akhir tahun", "menguasai dengan mahir", "tingkatan", "konsisten"),
        correctAnswer = "akhir tahun",
        audioToSpeak = "发了年终奖金后我给父母买了新衣服。"
    ),
    Exercise(
        id = "u275_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah bonus akhir tahun cair, saya membelikan baju baru untuk orang tua.",
        targetHanzi = "发了 年终 奖金 后我 给 父母 买了 新衣服",
        targetPinyin = "Fāle niánzhōng jiǎngjīn hòuwǒ gěi fùmǔ mǎile xīnyīfu",
        wordChips = listOf("奖金:jiǎngjīn", "发了:Fāle", "后我:hòuwǒ", "给:gěi", "买了:mǎile", "新衣服:xīnyīfu", "年终:niánzhōng", "父母:fùmǔ"),
        correctAnswer = "发了,年终,奖金,后我,给,父母,买了,新衣服",
        illustrationRes = 0,
        audioToSpeak = "发了年终奖金后我给父母买了新衣服。"
    ),
    Exercise(
        id = "u275_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Musim semi tahun ini datang sekitar setengah bulan lebih awal dari biasanya.",
        targetHanzi = "今年 春天 来得 比 往年 早了 半个月 左右",
        targetPinyin = "Jīnnián chūntiān láide bǐ wǎngnián zǎole bàngèyuè zuǒyòu",
        wordChips = listOf("半个月:bàngèyuè", "左右:zuǒyòu", "比:bǐ", "春天:chūntiān", "今年:Jīnnián", "往年:wǎngnián", "来得:láide", "早了:zǎole"),
        correctAnswer = "今年,春天,来得,比,往年,早了,半个月,左右",
        audioToSpeak = "今年春天来得比往年早了半个月左右。"
    )
)

val bab275Stage4Part2Exercises = listOf(
    Exercise(
        id = "u275_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "往年",
        targetPinyin = "wǎngnián",
        targetTranslation = "tahun-tahun sebelumnya",
        correctAnswer = "tahun-tahun sebelumnya",
        audioToSpeak = "往年",
        pictureOptions = listOf(
            PictureOption("u275_s4_p2_p1_1", "tahun-tahun sebelumnya", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u275_s4_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u275_s4_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u275_s4_p2_p1_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u275_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下旬",
        targetPinyin = "xiàxún",
        targetTranslation = "akhir bulan (tgl 21-31)",
        correctAnswer = "akhir bulan (tgl 21-31)",
        audioToSpeak = "下旬",
        pictureOptions = listOf(
            PictureOption("u275_s4_p2_p2_1", "akhir bulan (tgl 21-31)", "", R.drawable.art_sun_morning, true),
            PictureOption("u275_s4_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u275_s4_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u275_s4_p2_p2_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u275_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精通",
        targetPinyin = "jīngtōng",
        targetTranslation = "menguasai dengan mahir",
        correctAnswer = "menguasai dengan mahir",
        audioToSpeak = "精通",
        pictureOptions = listOf(
            PictureOption("u275_s4_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u275_s4_p2_q3_pc1_opt1", "menguasai dengan mahir", "", R.drawable.art_edu_study, true),
            PictureOption("u275_s4_p2_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u275_s4_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u275_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一贯",
        targetPinyin = "yíguàn",
        targetTranslation = "konsisten / selalu",
        correctAnswer = "konsisten / selalu",
        audioToSpeak = "一贯",
        pictureOptions = listOf(
            PictureOption("u275_s4_p2_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u275_s4_p2_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u275_s4_p2_q3_pc2_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u275_s4_p2_q3_pc2_opt2", "konsisten / selalu", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u275_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u275_s4_p2_q3_1", "往年", "wǎngnián", "tahun-tahun sebelumnya"),
            MatchPairItem("u275_s4_p2_q3_2", "下旬", "xiàxún", "akhir bulan (tgl 21-31)"),
            MatchPairItem("u275_s4_p2_q3_3", "精通", "jīngtōng", "menguasai dengan mahir"),
            MatchPairItem("u275_s4_p2_q3_4", "一贯", "yíguàn", "konsisten / selalu")
        )
    ),
    Exercise(
        id = "u275_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahun-tahun sebelumnya",
        sentenceWithBlank = "往年 (________)",
        targetHanzi = "往年",
        targetPinyin = "wǎngnián",
        correctAnswer = "wangnian",
        keyboardKeys = listOf("w", "a", "n", "g", "i", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "往年"
    ),
    Exercise(
        id = "u275_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhir bulan (tgl 21-31)",
        sentenceWithBlank = "下旬 (________)",
        targetHanzi = "下旬",
        targetPinyin = "xiàxún",
        correctAnswer = "xiaxun",
        keyboardKeys = listOf("x", "i", "a", "u", "n", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "下旬"
    ),
    Exercise(
        id = "u275_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "十月 下旬 香山 的 红叶 迎来 最佳 观赏期",
        targetPinyin = "Shíyuè xiàxún Xiāngshān de hóngyè yínglái zuìjiā guānshǎngqī",
        targetTranslation = "Akhir Oktober daun merah di Gunung Xiangshan memasuki masa terbaik dilihat.",
        options = listOf(
            "Akhir Oktober daun merah di Gunung Xiangshan memasuki masa terbaik dilihat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir Oktober daun merah di Gunung Xiangshan memasuki masa terbaik dilihat.",
        audioToSpeak = "十月下旬香山的红叶迎来最佳观赏期。"
    ),
    Exercise(
        id = "u275_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 年终 晚会 上 大家 一起 欢唱 庆祝",
        targetPinyin = "Gōngsī niánzhōng wǎnhuì shàng dàjiā yìqǐ huānchàng qìngzhù",
        targetTranslation = "Di pesta akhir tahun kantor semua bernyanyi dan merayakan bersama.",
        options = listOf(
            "Di pesta akhir tahun kantor semua bernyanyi dan merayakan bersama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di pesta akhir tahun kantor semua bernyanyi dan merayakan bersama.",
        audioToSpeak = "公司年终晚会上大家一起欢唱庆祝。"
    ),
    Exercise(
        id = "u275_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "十月 下旬 香山 的 红叶 迎来 最佳 观赏期",
        targetPinyin = "Shíyuè xiàxún Xiāngshān de hóngyè yínglái zuìjiā guānshǎngqī",
        targetTranslation = "Akhir Oktober daun merah di Gunung Xiangshan memasuki masa terbaik dilihat.",
        sentenceWithBlank = "Arti dari 「往年」 adalah ________.",
        options = listOf("tingkatan", "menguasai dengan mahir", "konsisten", "tahun-tahun sebelumnya"),
        correctAnswer = "tahun-tahun sebelumnya",
        audioToSpeak = "十月下旬香山的红叶迎来最佳观赏期。"
    ),
    Exercise(
        id = "u275_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir Oktober daun merah di Gunung Xiangshan memasuki masa terbaik dilihat.",
        targetHanzi = "十月 下旬 香山 的 红叶 迎来 最佳 观赏期",
        targetPinyin = "Shíyuè xiàxún Xiāngshān de hóngyè yínglái zuìjiā guānshǎngqī",
        wordChips = listOf("的:de", "香山:Xiāngshān", "观赏期:guānshǎngqī", "迎来:yínglái", "十月:Shíyuè", "最佳:zuìjiā", "红叶:hóngyè", "下旬:xiàxún"),
        correctAnswer = "十月,下旬,香山,的,红叶,迎来,最佳,观赏期",
        illustrationRes = 0,
        audioToSpeak = "十月下旬香山的红叶迎来最佳观赏期。"
    ),
    Exercise(
        id = "u275_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di pesta akhir tahun kantor semua bernyanyi dan merayakan bersama.",
        targetHanzi = "公司 年终 晚会 上 大家 一起 欢唱 庆祝",
        targetPinyin = "Gōngsī niánzhōng wǎnhuì shàng dàjiā yìqǐ huānchàng qìngzhù",
        wordChips = listOf("大家:dàjiā", "一起:yìqǐ", "晚会:wǎnhuì", "上:shàng", "庆祝:qìngzhù", "年终:niánzhōng", "公司:Gōngsī", "欢唱:huānchàng"),
        correctAnswer = "公司,年终,晚会,上,大家,一起,欢唱,庆祝",
        audioToSpeak = "公司年终晚会上大家一起欢唱庆祝。"
    )
)
