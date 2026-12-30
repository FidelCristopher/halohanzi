package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 252 - Stage 7: Panas Menyengat & Tongkat
 * Kosakata: 烫 (tàng), 棍 (gùn)
 */

val bab252Stage7Part1Exercises = listOf(
    Exercise(
        id = "u252_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "刚煮好的汤非常烫喝的时候小心点",
        targetPinyin = "Gāng zhǔhǎode tāng fēicháng tàng hēdeshíhou xiǎoxīndiǎn",
        targetTranslation = "Sup yang baru matang sangat panas, hati-hati saat meminumnya.",
        dialogueSpeakerText = "我在公园看到老人练武术耍木棍",
        dialogueSpeakerPinyin = "Wǒzài gōngyuán kàndào lǎorén liàn wǔshù shuǎmù gùn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("煮好的:zhǔhǎode", "小心点:xiǎoxīndiǎn", "烫:tàng", "汤:tāng", "喝的时候:hēdeshíhou", "非常:fēicháng", "刚:Gāng"),
        correctAnswer = "刚,煮好的,汤,非常,烫,喝的时候,小心点",
        audioToSpeak = "刚煮好的汤非常烫喝的时候小心点。"
    ),
    Exercise(
        id = "u252_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我在公园看到老人练武术耍木棍",
        targetPinyin = "Wǒzài gōngyuán kàndào lǎorén liàn wǔshù shuǎmù gùn",
        targetTranslation = "Saya melihat lansia berlatih bela diri memainkan tongkat kayu di taman.",
        dialogueSpeakerText = "刚煮好的汤非常烫喝的时候小心点",
        dialogueSpeakerPinyin = "Gāng zhǔhǎode tāng fēicháng tàng hēdeshíhou xiǎoxīndiǎn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("棍:gùn", "老人:lǎorén", "耍木:shuǎmù", "公园:gōngyuán", "看到:kàndào", "武术:wǔshù", "我在:Wǒzài", "练:liàn"),
        correctAnswer = "我在,公园,看到,老人,练,武术,耍木,棍",
        audioToSpeak = "我在公园看到老人练武术耍木棍。"
    ),
    Exercise(
        id = "u252_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "刚煮好的汤非常烫喝的时候小心点",
        targetPinyin = "Gāng zhǔhǎode tāng fēicháng tàng hēdeshíhou xiǎoxīndiǎn",
        targetTranslation = "Sup yang baru matang sangat panas, hati-hati saat meminumnya.",
        sentenceWithBlank = "____ 煮好的 汤 非常 烫 喝的时候 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("刚:Gāng", "小心点:xiǎoxīndiǎn", "煮好的:zhǔhǎode", "烫:tàng"),
        correctAnswer = "刚,小心点",
        audioToSpeak = "刚煮好的汤非常烫喝的时候小心点。"
    ),
    Exercise(
        id = "u252_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我在公园看到老人练武术耍木棍",
        targetPinyin = "Wǒzài gōngyuán kàndào lǎorén liàn wǔshù shuǎmù gùn",
        targetTranslation = "Saya melihat lansia berlatih bela diri memainkan tongkat kayu di taman.",
        sentenceWithBlank = "____ 公园 看到 老人 练 武术 耍木 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我在:Wǒzài", "棍:gùn", "老人:lǎorén", "耍木:shuǎmù"),
        correctAnswer = "我在,棍",
        audioToSpeak = "我在公园看到老人练武术耍木棍。"
    ),
    Exercise(
        id = "u252_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "烫",
        targetPinyin = "tàng",
        targetTranslation = "sangat panas / melepuh",
        correctAnswer = "sangat panas / melepuh",
        audioToSpeak = "烫",
        pictureOptions = listOf(
            PictureOption("u252_s7_p1_p1_1", "sangat panas / melepuh", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u252_s7_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u252_s7_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u252_s7_p1_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u252_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "棍",
        targetPinyin = "gùn",
        targetTranslation = "tongkat / batang",
        correctAnswer = "tongkat / batang",
        audioToSpeak = "棍",
        pictureOptions = listOf(
            PictureOption("u252_s7_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u252_s7_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u252_s7_p1_p2_1", "tongkat / batang", "", R.drawable.art_tour_travel, true),
            PictureOption("u252_s7_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u252_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监测",
        targetPinyin = "jiāncè",
        targetTranslation = "memantau / monitoring",
        correctAnswer = "memantau / monitoring",
        audioToSpeak = "监测",
        pictureOptions = listOf(
            PictureOption("u252_s7_p1_q3_pc1_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u252_s7_p1_q3_pc1_opt4", "memantau / monitoring", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u252_s7_p1_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u252_s7_p1_q3_pc1_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u252_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监督",
        targetPinyin = "jiāndū",
        targetTranslation = "mengawasi",
        correctAnswer = "mengawasi",
        audioToSpeak = "监督",
        pictureOptions = listOf(
            PictureOption("u252_s7_p1_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u252_s7_p1_q3_pc2_opt3", "mengawasi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u252_s7_p1_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u252_s7_p1_q3_pc2_opt1", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u252_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u252_s7_p1_q3_1", "烫", "tàng", "sangat panas / melepuh"),
            MatchPairItem("u252_s7_p1_q3_2", "棍", "gùn", "tongkat / batang"),
            MatchPairItem("u252_s7_p1_q3_3", "监测", "jiāncè", "memantau / monitoring"),
            MatchPairItem("u252_s7_p1_q3_4", "监督", "jiāndū", "mengawasi")
        )
    ),
    Exercise(
        id = "u252_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat panas / melepuh",
        sentenceWithBlank = "烫 (________)",
        targetHanzi = "烫",
        targetPinyin = "tàng",
        correctAnswer = "tang",
        keyboardKeys = listOf("t", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "烫"
    ),
    Exercise(
        id = "u252_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tongkat / batang",
        sentenceWithBlank = "棍 (________)",
        targetHanzi = "棍",
        targetPinyin = "gùn",
        correctAnswer = "gun",
        keyboardKeys = listOf("g", "u", "n", "a", "e", "i", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "棍"
    ),
    Exercise(
        id = "u252_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚 煮好的 汤 非常 烫 喝的时候 小心点",
        targetPinyin = "Gāng zhǔhǎode tāng fēicháng tàng hēdeshíhou xiǎoxīndiǎn",
        targetTranslation = "Sup yang baru matang sangat panas, hati-hati saat meminumnya.",
        options = listOf(
            "Sup yang baru matang sangat panas, hati-hati saat meminumnya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sup yang baru matang sangat panas, hati-hati saat meminumnya.",
        audioToSpeak = "刚煮好的汤非常烫喝的时候小心点。"
    ),
    Exercise(
        id = "u252_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我在 公园 看到 老人 练 武术 耍木 棍",
        targetPinyin = "Wǒzài gōngyuán kàndào lǎorén liàn wǔshù shuǎmù gùn",
        targetTranslation = "Saya melihat lansia berlatih bela diri memainkan tongkat kayu di taman.",
        options = listOf(
            "Saya melihat lansia berlatih bela diri memainkan tongkat kayu di taman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya melihat lansia berlatih bela diri memainkan tongkat kayu di taman.",
        audioToSpeak = "我在公园看到老人练武术耍木棍。"
    ),
    Exercise(
        id = "u252_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "刚 煮好的 汤 非常 烫 喝的时候 小心点",
        targetPinyin = "Gāng zhǔhǎode tāng fēicháng tàng hēdeshíhou xiǎoxīndiǎn",
        targetTranslation = "Sup yang baru matang sangat panas, hati-hati saat meminumnya.",
        sentenceWithBlank = "Sup yang baru matang ________, hati-hati saat meminumnya.",
        options = listOf("mengawasi", "memantau", "sangat panas", "transparan"),
        correctAnswer = "sangat panas",
        audioToSpeak = "刚煮好的汤非常烫喝的时候小心点。"
    ),
    Exercise(
        id = "u252_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sup yang baru matang sangat panas, hati-hati saat meminumnya.",
        targetHanzi = "刚 煮好的 汤 非常 烫 喝的时候 小心点",
        targetPinyin = "Gāng zhǔhǎode tāng fēicháng tàng hēdeshíhou xiǎoxīndiǎn",
        wordChips = listOf("煮好的:zhǔhǎode", "小心点:xiǎoxīndiǎn", "烫:tàng", "汤:tāng", "喝的时候:hēdeshíhou", "非常:fēicháng", "刚:Gāng"),
        correctAnswer = "刚,煮好的,汤,非常,烫,喝的时候,小心点",
        illustrationRes = 0,
        audioToSpeak = "刚煮好的汤非常烫喝的时候小心点。"
    ),
    Exercise(
        id = "u252_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya melihat lansia berlatih bela diri memainkan tongkat kayu di taman.",
        targetHanzi = "我在 公园 看到 老人 练 武术 耍木 棍",
        targetPinyin = "Wǒzài gōngyuán kàndào lǎorén liàn wǔshù shuǎmù gùn",
        wordChips = listOf("棍:gùn", "老人:lǎorén", "耍木:shuǎmù", "公园:gōngyuán", "看到:kàndào", "武术:wǔshù", "我在:Wǒzài", "练:liàn"),
        correctAnswer = "我在,公园,看到,老人,练,武术,耍木,棍",
        audioToSpeak = "我在公园看到老人练武术耍木棍。"
    )
)

val bab252Stage7Part2Exercises = listOf(
    Exercise(
        id = "u252_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "烫",
        targetPinyin = "tàng",
        targetTranslation = "sangat panas / melepuh",
        correctAnswer = "sangat panas / melepuh",
        audioToSpeak = "烫",
        pictureOptions = listOf(
            PictureOption("u252_s7_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u252_s7_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u252_s7_p2_p1_1", "sangat panas / melepuh", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u252_s7_p2_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u252_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "棍",
        targetPinyin = "gùn",
        targetTranslation = "tongkat / batang",
        correctAnswer = "tongkat / batang",
        audioToSpeak = "棍",
        pictureOptions = listOf(
            PictureOption("u252_s7_p2_p2_1", "tongkat / batang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u252_s7_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u252_s7_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u252_s7_p2_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u252_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监测",
        targetPinyin = "jiāncè",
        targetTranslation = "memantau / monitoring",
        correctAnswer = "memantau / monitoring",
        audioToSpeak = "监测",
        pictureOptions = listOf(
            PictureOption("u252_s7_p2_q3_pc1_opt1", "memantau / monitoring", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u252_s7_p2_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u252_s7_p2_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u252_s7_p2_q3_pc1_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u252_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "监督",
        targetPinyin = "jiāndū",
        targetTranslation = "mengawasi",
        correctAnswer = "mengawasi",
        audioToSpeak = "监督",
        pictureOptions = listOf(
            PictureOption("u252_s7_p2_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u252_s7_p2_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u252_s7_p2_q3_pc2_opt3", "mengawasi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u252_s7_p2_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u252_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u252_s7_p2_q3_1", "烫", "tàng", "sangat panas / melepuh"),
            MatchPairItem("u252_s7_p2_q3_2", "棍", "gùn", "tongkat / batang"),
            MatchPairItem("u252_s7_p2_q3_3", "监测", "jiāncè", "memantau / monitoring"),
            MatchPairItem("u252_s7_p2_q3_4", "监督", "jiāndū", "mengawasi")
        )
    ),
    Exercise(
        id = "u252_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat panas / melepuh",
        sentenceWithBlank = "烫 (________)",
        targetHanzi = "烫",
        targetPinyin = "tàng",
        correctAnswer = "tang",
        keyboardKeys = listOf("t", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "烫"
    ),
    Exercise(
        id = "u252_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tongkat / batang",
        sentenceWithBlank = "棍 (________)",
        targetHanzi = "棍",
        targetPinyin = "gùn",
        correctAnswer = "gun",
        keyboardKeys = listOf("g", "u", "n", "a", "e", "i", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "棍"
    ),
    Exercise(
        id = "u252_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 户外 吃 一根 冰 棍 特别 凉快",
        targetPinyin = "Xiàtiān hùwài chī yìgēn bīng gùn tèbié liángkuai",
        targetTranslation = "Makan sebatang es lilin di luar ruangan saat musim panas sangat segar.",
        options = listOf(
            "Makan sebatang es lilin di luar ruangan saat musim panas sangat segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Makan sebatang es lilin di luar ruangan saat musim panas sangat segar.",
        audioToSpeak = "夏天户外吃一根冰棍特别凉快。"
    ),
    Exercise(
        id = "u252_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 直接 用手 拿 烤盘 小心 烫伤 手",
        targetPinyin = "Bié zhíjiē yòngshǒu ná kǎopán xiǎoxīn tàngshāng shǒu",
        targetTranslation = "Jangan langsung memegang loyang dengan tangan, hati-hati melepuh.",
        options = listOf(
            "Jangan langsung memegang loyang dengan tangan, hati-hati melepuh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jangan langsung memegang loyang dengan tangan, hati-hati melepuh.",
        audioToSpeak = "别直接用手拿烤盘小心烫伤手。"
    ),
    Exercise(
        id = "u252_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "夏天 户外 吃 一根 冰 棍 特别 凉快",
        targetPinyin = "Xiàtiān hùwài chī yìgēn bīng gùn tèbié liángkuai",
        targetTranslation = "Makan sebatang es lilin di luar ruangan saat musim panas sangat segar.",
        sentenceWithBlank = "Arti dari 「烫」 adalah ________.",
        options = listOf("sangat panas", "transparan", "memantau", "mengawasi"),
        correctAnswer = "sangat panas",
        audioToSpeak = "夏天户外吃一根冰棍特别凉快。"
    ),
    Exercise(
        id = "u252_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Makan sebatang es lilin di luar ruangan saat musim panas sangat segar.",
        targetHanzi = "夏天 户外 吃 一根 冰 棍 特别 凉快",
        targetPinyin = "Xiàtiān hùwài chī yìgēn bīng gùn tèbié liángkuai",
        wordChips = listOf("一根:yìgēn", "凉快:liángkuai", "棍:gùn", "冰:bīng", "夏天:Xiàtiān", "吃:chī", "特别:tèbié", "户外:hùwài"),
        correctAnswer = "夏天,户外,吃,一根,冰,棍,特别,凉快",
        illustrationRes = 0,
        audioToSpeak = "夏天户外吃一根冰棍特别凉快。"
    ),
    Exercise(
        id = "u252_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Jangan langsung memegang loyang dengan tangan, hati-hati melepuh.",
        targetHanzi = "别 直接 用手 拿 烤盘 小心 烫伤 手",
        targetPinyin = "Bié zhíjiē yòngshǒu ná kǎopán xiǎoxīn tàngshāng shǒu",
        wordChips = listOf("手:shǒu", "烤盘:kǎopán", "烫伤:tàngshāng", "直接:zhíjiē", "小心:xiǎoxīn", "用手:yòngshǒu", "拿:ná", "别:Bié"),
        correctAnswer = "别,直接,用手,拿,烤盘,小心,烫伤,手",
        audioToSpeak = "别直接用手拿烤盘小心烫伤手。"
    )
)
