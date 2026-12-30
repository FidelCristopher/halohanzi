package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 253 - Stage 5: Pekerja Kantoran, Kamar Mandi & Musim Dingin
 * Kosakata: 白领 (báilǐng), 浴室 (yùshì), 寒冬 (hándōng)
 */

val bab253Stage5Part1Exercises = listOf(
    Exercise(
        id = "u253_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "中午写字楼附近有很多白领买咖啡",
        targetPinyin = "Zhōngwǔ xiězìlóu fùjìn yǒu hěnduō báilǐng mǎi kāfēi",
        targetTranslation = "Siang hari di dekat gedung kantor banyak pekerja membeli kopi.",
        dialogueSpeakerText = "酒店的浴室干净宽敞热水很充足",
        dialogueSpeakerPinyin = "Jiǔdiàn de yùshì gānjìng kuānchang rèshuǐ hěn chōngzú",
        dialogueBlankIsFirst = true,
        wordChips = listOf("附近:fùjìn", "咖啡:kāfēi", "有:yǒu", "白领:báilǐng", "很多:hěnduō", "买:mǎi", "写字楼:xiězìlóu", "中午:Zhōngwǔ"),
        correctAnswer = "中午,写字楼,附近,有,很多,白领,买,咖啡",
        audioToSpeak = "中午写字楼附近有很多白领买咖啡。"
    ),
    Exercise(
        id = "u253_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "酒店的浴室干净宽敞热水很充足",
        targetPinyin = "Jiǔdiàn de yùshì gānjìng kuānchang rèshuǐ hěn chōngzú",
        targetTranslation = "Kamar mandi hotel bersih, luas, dan air panasnya melimpah.",
        dialogueSpeakerText = "中午写字楼附近有很多白领买咖啡",
        dialogueSpeakerPinyin = "Zhōngwǔ xiězìlóu fùjìn yǒu hěnduō báilǐng mǎi kāfēi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("宽敞:kuānchang", "很:hěn", "的:de", "充足:chōngzú", "浴室:yùshì", "热水:rèshuǐ", "酒店:Jiǔdiàn", "干净:gānjìng"),
        correctAnswer = "酒店,的,浴室,干净,宽敞,热水,很,充足",
        audioToSpeak = "酒店的浴室干净宽敞热水很充足。"
    ),
    Exercise(
        id = "u253_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "中午写字楼附近有很多白领买咖啡",
        targetPinyin = "Zhōngwǔ xiězìlóu fùjìn yǒu hěnduō báilǐng mǎi kāfēi",
        targetTranslation = "Siang hari di dekat gedung kantor banyak pekerja membeli kopi.",
        sentenceWithBlank = "____ 写字楼 附近 有 很多 白领 买 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("中午:Zhōngwǔ", "咖啡:kāfēi", "附近:fùjìn", "有:yǒu"),
        correctAnswer = "中午,咖啡",
        audioToSpeak = "中午写字楼附近有很多白领买咖啡。"
    ),
    Exercise(
        id = "u253_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "酒店的浴室干净宽敞热水很充足",
        targetPinyin = "Jiǔdiàn de yùshì gānjìng kuānchang rèshuǐ hěn chōngzú",
        targetTranslation = "Kamar mandi hotel bersih, luas, dan air panasnya melimpah.",
        sentenceWithBlank = "____ 的 浴室 干净 宽敞 热水 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("酒店:Jiǔdiàn", "充足:chōngzú", "宽敞:kuānchang", "很:hěn"),
        correctAnswer = "酒店,充足",
        audioToSpeak = "酒店的浴室干净宽敞热水很充足。"
    ),
    Exercise(
        id = "u253_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "白领",
        targetPinyin = "báilǐng",
        targetTranslation = "pekerja kantoran",
        correctAnswer = "pekerja kantoran",
        audioToSpeak = "白领",
        pictureOptions = listOf(
            PictureOption("u253_s5_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u253_s5_p1_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u253_s5_p1_p1_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u253_s5_p1_p1_1", "pekerja kantoran", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u253_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浴室",
        targetPinyin = "yùshì",
        targetTranslation = "kamar mandi",
        correctAnswer = "kamar mandi",
        audioToSpeak = "浴室",
        pictureOptions = listOf(
            PictureOption("u253_s5_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u253_s5_p1_p2_1", "kamar mandi", "", R.drawable.art_clean_bath, true),
            PictureOption("u253_s5_p1_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u253_s5_p1_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u253_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本土",
        targetPinyin = "běntǔ",
        targetTranslation = "lokal / dalam negeri",
        correctAnswer = "lokal / dalam negeri",
        audioToSpeak = "本土",
        pictureOptions = listOf(
            PictureOption("u253_s5_p1_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u253_s5_p1_q3_pc1_opt2", "lokal / dalam negeri", "", R.drawable.art_pos_in, true),
            PictureOption("u253_s5_p1_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u253_s5_p1_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u253_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地域",
        targetPinyin = "dìyù",
        targetTranslation = "wilayah / kawasan",
        correctAnswer = "wilayah / kawasan",
        audioToSpeak = "地域",
        pictureOptions = listOf(
            PictureOption("u253_s5_p1_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u253_s5_p1_q3_pc2_opt2", "wilayah / kawasan", "", R.drawable.art_city_plaza, true),
            PictureOption("u253_s5_p1_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u253_s5_p1_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u253_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u253_s5_p1_q3_1", "白领", "báilǐng", "pekerja kantoran"),
            MatchPairItem("u253_s5_p1_q3_2", "浴室", "yùshì", "kamar mandi"),
            MatchPairItem("u253_s5_p1_q3_3", "本土", "běntǔ", "lokal / dalam negeri"),
            MatchPairItem("u253_s5_p1_q3_4", "地域", "dìyù", "wilayah / kawasan")
        )
    ),
    Exercise(
        id = "u253_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pekerja kantoran",
        sentenceWithBlank = "白领 (________)",
        targetHanzi = "白领",
        targetPinyin = "báilǐng",
        correctAnswer = "bailing",
        keyboardKeys = listOf("b", "a", "i", "l", "n", "g", "e", "o", "u", "d", "h", "j"),
        audioToSpeak = "白领"
    ),
    Exercise(
        id = "u253_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamar mandi",
        sentenceWithBlank = "浴室 (________)",
        targetHanzi = "浴室",
        targetPinyin = "yùshì",
        correctAnswer = "yushi",
        keyboardKeys = listOf("y", "u", "s", "h", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "浴室"
    ),
    Exercise(
        id = "u253_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中午 写字楼 附近 有 很多 白领 买 咖啡",
        targetPinyin = "Zhōngwǔ xiězìlóu fùjìn yǒu hěnduō báilǐng mǎi kāfēi",
        targetTranslation = "Siang hari di dekat gedung kantor banyak pekerja membeli kopi.",
        options = listOf(
            "Siang hari di dekat gedung kantor banyak pekerja membeli kopi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Siang hari di dekat gedung kantor banyak pekerja membeli kopi.",
        audioToSpeak = "中午写字楼附近有很多白领买咖啡。"
    ),
    Exercise(
        id = "u253_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "酒店 的 浴室 干净 宽敞 热水 很 充足",
        targetPinyin = "Jiǔdiàn de yùshì gānjìng kuānchang rèshuǐ hěn chōngzú",
        targetTranslation = "Kamar mandi hotel bersih, luas, dan air panasnya melimpah.",
        options = listOf(
            "Kamar mandi hotel bersih, luas, dan air panasnya melimpah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kamar mandi hotel bersih, luas, dan air panasnya melimpah.",
        audioToSpeak = "酒店的浴室干净宽敞热水很充足。"
    ),
    Exercise(
        id = "u253_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "中午 写字楼 附近 有 很多 白领 买 咖啡",
        targetPinyin = "Zhōngwǔ xiězìlóu fùjìn yǒu hěnduō báilǐng mǎi kāfēi",
        targetTranslation = "Siang hari di dekat gedung kantor banyak pekerja membeli kopi.",
        sentenceWithBlank = "Arti dari 「白领」 adalah ________.",
        options = listOf("pekerja kantoran", "lokal", "wilayah perairan laut", "wilayah"),
        correctAnswer = "pekerja kantoran",
        audioToSpeak = "中午写字楼附近有很多白领买咖啡。"
    ),
    Exercise(
        id = "u253_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Siang hari di dekat gedung kantor banyak pekerja membeli kopi.",
        targetHanzi = "中午 写字楼 附近 有 很多 白领 买 咖啡",
        targetPinyin = "Zhōngwǔ xiězìlóu fùjìn yǒu hěnduō báilǐng mǎi kāfēi",
        wordChips = listOf("附近:fùjìn", "咖啡:kāfēi", "有:yǒu", "白领:báilǐng", "很多:hěnduō", "买:mǎi", "写字楼:xiězìlóu", "中午:Zhōngwǔ"),
        correctAnswer = "中午,写字楼,附近,有,很多,白领,买,咖啡",
        illustrationRes = 0,
        audioToSpeak = "中午写字楼附近有很多白领买咖啡。"
    ),
    Exercise(
        id = "u253_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kamar mandi hotel bersih, luas, dan air panasnya melimpah.",
        targetHanzi = "酒店 的 浴室 干净 宽敞 热水 很 充足",
        targetPinyin = "Jiǔdiàn de yùshì gānjìng kuānchang rèshuǐ hěn chōngzú",
        wordChips = listOf("宽敞:kuānchang", "很:hěn", "的:de", "充足:chōngzú", "浴室:yùshì", "热水:rèshuǐ", "酒店:Jiǔdiàn", "干净:gānjìng"),
        correctAnswer = "酒店,的,浴室,干净,宽敞,热水,很,充足",
        audioToSpeak = "酒店的浴室干净宽敞热水很充足。"
    )
)

val bab253Stage5Part2Exercises = listOf(
    Exercise(
        id = "u253_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浴室",
        targetPinyin = "yùshì",
        targetTranslation = "kamar mandi",
        correctAnswer = "kamar mandi",
        audioToSpeak = "浴室",
        pictureOptions = listOf(
            PictureOption("u253_s5_p2_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u253_s5_p2_p1_1", "kamar mandi", "", R.drawable.art_clean_bath, true),
            PictureOption("u253_s5_p2_p1_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u253_s5_p2_p1_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u253_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "寒冬",
        targetPinyin = "hándōng",
        targetTranslation = "musim dingin yang beku",
        correctAnswer = "musim dingin yang beku",
        audioToSpeak = "寒冬",
        pictureOptions = listOf(
            PictureOption("u253_s5_p2_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u253_s5_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u253_s5_p2_p2_1", "musim dingin yang beku", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u253_s5_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u253_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本土",
        targetPinyin = "běntǔ",
        targetTranslation = "lokal / dalam negeri",
        correctAnswer = "lokal / dalam negeri",
        audioToSpeak = "本土",
        pictureOptions = listOf(
            PictureOption("u253_s5_p2_q3_pc1_opt3", "lokal / dalam negeri", "", R.drawable.art_pos_in, true),
            PictureOption("u253_s5_p2_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u253_s5_p2_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u253_s5_p2_q3_pc1_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u253_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地域",
        targetPinyin = "dìyù",
        targetTranslation = "wilayah / kawasan",
        correctAnswer = "wilayah / kawasan",
        audioToSpeak = "地域",
        pictureOptions = listOf(
            PictureOption("u253_s5_p2_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u253_s5_p2_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u253_s5_p2_q3_pc2_opt3", "wilayah / kawasan", "", R.drawable.art_city_plaza, true),
            PictureOption("u253_s5_p2_q3_pc2_opt1", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u253_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u253_s5_p2_q3_1", "浴室", "yùshì", "kamar mandi"),
            MatchPairItem("u253_s5_p2_q3_2", "寒冬", "hándōng", "musim dingin yang beku"),
            MatchPairItem("u253_s5_p2_q3_3", "本土", "běntǔ", "lokal / dalam negeri"),
            MatchPairItem("u253_s5_p2_q3_4", "地域", "dìyù", "wilayah / kawasan")
        )
    ),
    Exercise(
        id = "u253_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamar mandi",
        sentenceWithBlank = "浴室 (________)",
        targetHanzi = "浴室",
        targetPinyin = "yùshì",
        correctAnswer = "yushi",
        keyboardKeys = listOf("y", "u", "s", "h", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "浴室"
    ),
    Exercise(
        id = "u253_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musim dingin yang beku",
        sentenceWithBlank = "寒冬 (________)",
        targetHanzi = "寒冬",
        targetPinyin = "hándōng",
        correctAnswer = "handong",
        keyboardKeys = listOf("h", "a", "n", "d", "o", "g", "e", "i", "u", "b", "j", "l"),
        audioToSpeak = "寒冬"
    ),
    Exercise(
        id = "u253_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "寒冬 腊月 喝 一碗 热羊汤 浑身 都 暖和",
        targetPinyin = "Hándōng làyuè hē yìwǎn rèyángtāng húnshēn dōu nuǎnhuo",
        targetTranslation = "Di tengah musim dingin beku, minum semangkuk sup hangat menghangatkan tubuh.",
        options = listOf(
            "Di tengah musim dingin beku, minum semangkuk sup hangat menghangatkan tubuh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di tengah musim dingin beku, minum semangkuk sup hangat menghangatkan tubuh.",
        audioToSpeak = "寒冬腊月喝一碗热羊汤浑身都暖和。"
    ),
    Exercise(
        id = "u253_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "浴室 地面 容易 滑 洗澡 时 注意 安全",
        targetPinyin = "Yùshì dìmiàn róngyì huá xǐzǎo shí zhùyì ānquán",
        targetTranslation = "Lantai kamar mandi mudah licin, hati-hati saat mandi.",
        options = listOf(
            "Lantai kamar mandi mudah licin, hati-hati saat mandi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lantai kamar mandi mudah licin, hati-hati saat mandi.",
        audioToSpeak = "浴室地面容易滑洗澡时注意安全。"
    ),
    Exercise(
        id = "u253_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "寒冬 腊月 喝 一碗 热羊汤 浑身 都 暖和",
        targetPinyin = "Hándōng làyuè hē yìwǎn rèyángtāng húnshēn dōu nuǎnhuo",
        targetTranslation = "Di tengah musim dingin beku, minum semangkuk sup hangat menghangatkan tubuh.",
        sentenceWithBlank = "Arti dari 「浴室」 adalah ________.",
        options = listOf("wilayah perairan laut", "kamar mandi", "lokal", "wilayah"),
        correctAnswer = "kamar mandi",
        audioToSpeak = "寒冬腊月喝一碗热羊汤浑身都暖和。"
    ),
    Exercise(
        id = "u253_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di tengah musim dingin beku, minum semangkuk sup hangat menghangatkan tubuh.",
        targetHanzi = "寒冬 腊月 喝 一碗 热羊汤 浑身 都 暖和",
        targetPinyin = "Hándōng làyuè hē yìwǎn rèyángtāng húnshēn dōu nuǎnhuo",
        wordChips = listOf("浑身:húnshēn", "暖和:nuǎnhuo", "腊月:làyuè", "一碗:yìwǎn", "都:dōu", "喝:hē", "热羊汤:rèyángtāng", "寒冬:Hándōng"),
        correctAnswer = "寒冬,腊月,喝,一碗,热羊汤,浑身,都,暖和",
        illustrationRes = 0,
        audioToSpeak = "寒冬腊月喝一碗热羊汤浑身都暖和。"
    ),
    Exercise(
        id = "u253_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Lantai kamar mandi mudah licin, hati-hati saat mandi.",
        targetHanzi = "浴室 地面 容易 滑 洗澡 时 注意 安全",
        targetPinyin = "Yùshì dìmiàn róngyì huá xǐzǎo shí zhùyì ānquán",
        wordChips = listOf("安全:ānquán", "时:shí", "注意:zhùyì", "浴室:Yùshì", "洗澡:xǐzǎo", "容易:róngyì", "地面:dìmiàn", "滑:huá"),
        correctAnswer = "浴室,地面,容易,滑,洗澡,时,注意,安全",
        audioToSpeak = "浴室地面容易滑洗澡时注意安全。"
    )
)
