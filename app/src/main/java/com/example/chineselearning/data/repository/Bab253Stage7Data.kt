package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 253 - Stage 7: Menambah & Kantor Biro
 * Kosakata: 添 (tiān), 气象局 (qìxiàngjú)
 */

val bab253Stage7Part1Exercises = listOf(
    Exercise(
        id = "u253_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "天气转凉了记得及时添衣服",
        targetPinyin = "Tiānqì zhuǎnliáng le jìde jíshí tiān yīfu",
        targetTranslation = "Cuaca mulai dingin, ingat segera menambah pakaian hangat.",
        dialogueSpeakerText = "气象局发布了明天有大风的预警",
        dialogueSpeakerPinyin = "Qìxiàngjú fābùle míngtiān yǒu dàfēng de yùjǐng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("转凉:zhuǎnliáng", "天气:Tiānqì", "记得:jìde", "了:le", "添:tiān", "衣服:yīfu", "及时:jíshí"),
        correctAnswer = "天气,转凉,了,记得,及时,添,衣服",
        audioToSpeak = "天气转凉了记得及时添衣服。"
    ),
    Exercise(
        id = "u253_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "气象局发布了明天有大风的预警",
        targetPinyin = "Qìxiàngjú fābùle míngtiān yǒu dàfēng de yùjǐng",
        targetTranslation = "Badan meteorologi mengeluarkan peringatan angin kencang untuk besok.",
        dialogueSpeakerText = "天气转凉了记得及时添衣服",
        dialogueSpeakerPinyin = "Tiānqì zhuǎnliáng le jìde jíshí tiān yīfu",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "预警:yùjǐng", "明天:míngtiān", "发布了:fābùle", "大风:dàfēng", "的:de", "气象局:Qìxiàngjú"),
        correctAnswer = "气象局,发布了,明天,有,大风,的,预警",
        audioToSpeak = "气象局发布了明天有大风的预警。"
    ),
    Exercise(
        id = "u253_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "天气转凉了记得及时添衣服",
        targetPinyin = "Tiānqì zhuǎnliáng le jìde jíshí tiān yīfu",
        targetTranslation = "Cuaca mulai dingin, ingat segera menambah pakaian hangat.",
        sentenceWithBlank = "____ 转凉 了 记得 及时 添 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("天气:Tiānqì", "衣服:yīfu", "转凉:zhuǎnliáng", "记得:jìde"),
        correctAnswer = "天气,衣服",
        audioToSpeak = "天气转凉了记得及时添衣服。"
    ),
    Exercise(
        id = "u253_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "气象局发布了明天有大风的预警",
        targetPinyin = "Qìxiàngjú fābùle míngtiān yǒu dàfēng de yùjǐng",
        targetTranslation = "Badan meteorologi mengeluarkan peringatan angin kencang untuk besok.",
        sentenceWithBlank = "____ 发布了 明天 有 大风 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("气象局:Qìxiàngjú", "预警:yùjǐng", "有:yǒu", "明天:míngtiān"),
        correctAnswer = "气象局,预警",
        audioToSpeak = "气象局发布了明天有大风的预警。"
    ),
    Exercise(
        id = "u253_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "添",
        targetPinyin = "tiān",
        targetTranslation = "menambahkan",
        correctAnswer = "menambahkan",
        audioToSpeak = "添",
        pictureOptions = listOf(
            PictureOption("u253_s7_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u253_s7_p1_p1_1", "menambahkan", "", R.drawable.art_pos_up, true),
            PictureOption("u253_s7_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u253_s7_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u253_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "气象局",
        targetPinyin = "qìxiàngjú",
        targetTranslation = "badan meteorologi",
        correctAnswer = "badan meteorologi",
        audioToSpeak = "气象局",
        pictureOptions = listOf(
            PictureOption("u253_s7_p1_p2_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u253_s7_p1_p2_4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u253_s7_p1_p2_1", "badan meteorologi", "", R.drawable.art_nature_bird, true),
            PictureOption("u253_s7_p1_p2_2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u253_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本土",
        targetPinyin = "běntǔ",
        targetTranslation = "lokal / dalam negeri",
        correctAnswer = "lokal / dalam negeri",
        audioToSpeak = "本土",
        pictureOptions = listOf(
            PictureOption("u253_s7_p1_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u253_s7_p1_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u253_s7_p1_q3_pc1_opt2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u253_s7_p1_q3_pc1_opt3", "lokal / dalam negeri", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u253_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地域",
        targetPinyin = "dìyù",
        targetTranslation = "wilayah / kawasan",
        correctAnswer = "wilayah / kawasan",
        audioToSpeak = "地域",
        pictureOptions = listOf(
            PictureOption("u253_s7_p1_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u253_s7_p1_q3_pc2_opt2", "wilayah / kawasan", "", R.drawable.art_city_plaza, true),
            PictureOption("u253_s7_p1_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u253_s7_p1_q3_pc2_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u253_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u253_s7_p1_q3_1", "添", "tiān", "menambahkan"),
            MatchPairItem("u253_s7_p1_q3_2", "气象局", "qìxiàngjú", "badan meteorologi"),
            MatchPairItem("u253_s7_p1_q3_3", "本土", "běntǔ", "lokal / dalam negeri"),
            MatchPairItem("u253_s7_p1_q3_4", "地域", "dìyù", "wilayah / kawasan")
        )
    ),
    Exercise(
        id = "u253_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menambahkan",
        sentenceWithBlank = "添 (________)",
        targetHanzi = "添",
        targetPinyin = "tiān",
        correctAnswer = "tian",
        keyboardKeys = listOf("t", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "添"
    ),
    Exercise(
        id = "u253_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "badan meteorologi",
        sentenceWithBlank = "气象局 (________)",
        targetHanzi = "气象局",
        targetPinyin = "qìxiàngjú",
        correctAnswer = "qixiangju",
        keyboardKeys = listOf("q", "i", "x", "a", "n", "g", "j", "u", "e", "o", "b", "d"),
        audioToSpeak = "气象局"
    ),
    Exercise(
        id = "u253_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天气 转凉 了 记得 及时 添 衣服",
        targetPinyin = "Tiānqì zhuǎnliáng le jìde jíshí tiān yīfu",
        targetTranslation = "Cuaca mulai dingin, ingat segera menambah pakaian hangat.",
        options = listOf(
            "Cuaca mulai dingin, ingat segera menambah pakaian hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cuaca mulai dingin, ingat segera menambah pakaian hangat.",
        audioToSpeak = "天气转凉了记得及时添衣服。"
    ),
    Exercise(
        id = "u253_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "气象局 发布了 明天 有 大风 的 预警",
        targetPinyin = "Qìxiàngjú fābùle míngtiān yǒu dàfēng de yùjǐng",
        targetTranslation = "Badan meteorologi mengeluarkan peringatan angin kencang untuk besok.",
        options = listOf(
            "Badan meteorologi mengeluarkan peringatan angin kencang untuk besok.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Badan meteorologi mengeluarkan peringatan angin kencang untuk besok.",
        audioToSpeak = "气象局发布了明天有大风的预警。"
    ),
    Exercise(
        id = "u253_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "天气 转凉 了 记得 及时 添 衣服",
        targetPinyin = "Tiānqì zhuǎnliáng le jìde jíshí tiān yīfu",
        targetTranslation = "Cuaca mulai dingin, ingat segera menambah pakaian hangat.",
        sentenceWithBlank = "Arti dari 「添」 adalah ________.",
        options = listOf("wilayah perairan laut", "menambahkan", "wilayah", "lokal"),
        correctAnswer = "menambahkan",
        audioToSpeak = "天气转凉了记得及时添衣服。"
    ),
    Exercise(
        id = "u253_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca mulai dingin, ingat segera menambah pakaian hangat.",
        targetHanzi = "天气 转凉 了 记得 及时 添 衣服",
        targetPinyin = "Tiānqì zhuǎnliáng le jìde jíshí tiān yīfu",
        wordChips = listOf("转凉:zhuǎnliáng", "天气:Tiānqì", "记得:jìde", "了:le", "添:tiān", "衣服:yīfu", "及时:jíshí"),
        correctAnswer = "天气,转凉,了,记得,及时,添,衣服",
        illustrationRes = 0,
        audioToSpeak = "天气转凉了记得及时添衣服。"
    ),
    Exercise(
        id = "u253_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Badan meteorologi mengeluarkan peringatan angin kencang untuk besok.",
        targetHanzi = "气象局 发布了 明天 有 大风 的 预警",
        targetPinyin = "Qìxiàngjú fābùle míngtiān yǒu dàfēng de yùjǐng",
        wordChips = listOf("有:yǒu", "预警:yùjǐng", "明天:míngtiān", "发布了:fābùle", "大风:dàfēng", "的:de", "气象局:Qìxiàngjú"),
        correctAnswer = "气象局,发布了,明天,有,大风,的,预警",
        audioToSpeak = "气象局发布了明天有大风的预警。"
    )
)

val bab253Stage7Part2Exercises = listOf(
    Exercise(
        id = "u253_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "添",
        targetPinyin = "tiān",
        targetTranslation = "menambahkan",
        correctAnswer = "menambahkan",
        audioToSpeak = "添",
        pictureOptions = listOf(
            PictureOption("u253_s7_p2_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u253_s7_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u253_s7_p2_p1_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u253_s7_p2_p1_1", "menambahkan", "", R.drawable.art_pos_up, true)
        )
    ),
    Exercise(
        id = "u253_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "气象局",
        targetPinyin = "qìxiàngjú",
        targetTranslation = "badan meteorologi",
        correctAnswer = "badan meteorologi",
        audioToSpeak = "气象局",
        pictureOptions = listOf(
            PictureOption("u253_s7_p2_p2_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u253_s7_p2_p2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u253_s7_p2_p2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u253_s7_p2_p2_1", "badan meteorologi", "", R.drawable.art_nature_bird, true)
        )
    ),
    Exercise(
        id = "u253_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本土",
        targetPinyin = "běntǔ",
        targetTranslation = "lokal / dalam negeri",
        correctAnswer = "lokal / dalam negeri",
        audioToSpeak = "本土",
        pictureOptions = listOf(
            PictureOption("u253_s7_p2_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u253_s7_p2_q3_pc1_opt1", "lokal / dalam negeri", "", R.drawable.art_pos_in, true),
            PictureOption("u253_s7_p2_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u253_s7_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u253_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地域",
        targetPinyin = "dìyù",
        targetTranslation = "wilayah / kawasan",
        correctAnswer = "wilayah / kawasan",
        audioToSpeak = "地域",
        pictureOptions = listOf(
            PictureOption("u253_s7_p2_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u253_s7_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u253_s7_p2_q3_pc2_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u253_s7_p2_q3_pc2_opt1", "wilayah / kawasan", "", R.drawable.art_city_plaza, true)
        )
    ),
    Exercise(
        id = "u253_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u253_s7_p2_q3_1", "添", "tiān", "menambahkan"),
            MatchPairItem("u253_s7_p2_q3_2", "气象局", "qìxiàngjú", "badan meteorologi"),
            MatchPairItem("u253_s7_p2_q3_3", "本土", "běntǔ", "lokal / dalam negeri"),
            MatchPairItem("u253_s7_p2_q3_4", "地域", "dìyù", "wilayah / kawasan")
        )
    ),
    Exercise(
        id = "u253_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menambahkan",
        sentenceWithBlank = "添 (________)",
        targetHanzi = "添",
        targetPinyin = "tiān",
        correctAnswer = "tian",
        keyboardKeys = listOf("t", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "添"
    ),
    Exercise(
        id = "u253_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "badan meteorologi",
        sentenceWithBlank = "气象局 (________)",
        targetHanzi = "气象局",
        targetPinyin = "qìxiàngjú",
        correctAnswer = "qixiangju",
        keyboardKeys = listOf("q", "i", "x", "a", "n", "g", "j", "u", "e", "o", "b", "d"),
        audioToSpeak = "气象局"
    ),
    Exercise(
        id = "u253_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请帮 我给 茶杯 里 再 添 点 热水",
        targetPinyin = "Qǐngbāng wǒgěi chábēi lǐ zài tiān diǎn rèshuǐ",
        targetTranslation = "Tolong bantu tambahkan sedikit air panas ke cangkir teh saya.",
        options = listOf(
            "Tolong bantu tambahkan sedikit air panas ke cangkir teh saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong bantu tambahkan sedikit air panas ke cangkir teh saya.",
        audioToSpeak = "请帮我给茶杯里再添点热水。"
    ),
    Exercise(
        id = "u253_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "家里 添了 一只 可爱的 小橘猫 热闹 多了",
        targetPinyin = "Jiālǐ tiānle yìzhī kě'àide xiǎojúmāo rènao duōle",
        targetTranslation = "Di rumah bertambah seekor kucing oranye lucu sehingga jauh lebih ramai.",
        options = listOf(
            "Di rumah bertambah seekor kucing oranye lucu sehingga jauh lebih ramai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di rumah bertambah seekor kucing oranye lucu sehingga jauh lebih ramai.",
        audioToSpeak = "家里添了一只可爱的小橘猫热闹多了。"
    ),
    Exercise(
        id = "u253_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请帮 我给 茶杯 里 再 添 点 热水",
        targetPinyin = "Qǐngbāng wǒgěi chábēi lǐ zài tiān diǎn rèshuǐ",
        targetTranslation = "Tolong bantu tambahkan sedikit air panas ke cangkir teh saya.",
        sentenceWithBlank = "Arti dari 「添」 adalah ________.",
        options = listOf("menambahkan", "wilayah perairan laut", "lokal", "wilayah"),
        correctAnswer = "menambahkan",
        audioToSpeak = "请帮我给茶杯里再添点热水。"
    ),
    Exercise(
        id = "u253_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong bantu tambahkan sedikit air panas ke cangkir teh saya.",
        targetHanzi = "请帮 我给 茶杯 里 再 添 点 热水",
        targetPinyin = "Qǐngbāng wǒgěi chábēi lǐ zài tiān diǎn rèshuǐ",
        wordChips = listOf("我给:wǒgěi", "添:tiān", "点:diǎn", "请帮:Qǐngbāng", "热水:rèshuǐ", "里:lǐ", "茶杯:chábēi", "再:zài"),
        correctAnswer = "请帮,我给,茶杯,里,再,添,点,热水",
        illustrationRes = 0,
        audioToSpeak = "请帮我给茶杯里再添点热水。"
    ),
    Exercise(
        id = "u253_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di rumah bertambah seekor kucing oranye lucu sehingga jauh lebih ramai.",
        targetHanzi = "家里 添了 一只 可爱的 小橘猫 热闹 多了",
        targetPinyin = "Jiālǐ tiānle yìzhī kě'àide xiǎojúmāo rènao duōle",
        wordChips = listOf("热闹:rènao", "家里:Jiālǐ", "可爱的:kě'àide", "添了:tiānle", "一只:yìzhī", "多了:duōle", "小橘猫:xiǎojúmāo"),
        correctAnswer = "家里,添了,一只,可爱的,小橘猫,热闹,多了",
        audioToSpeak = "家里添了一只可爱的小橘猫热闹多了。"
    )
)
