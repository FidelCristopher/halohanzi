package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 231 - Stage 3: Kondisi & Permukaan Jalan
 * Kosakata: 路况 (lùkuàng), 路面 (lùmiàn), 赶忙 (gǎnmáng)
 */

val bab231Stage3Part1Exercises = listOf(
    Exercise(
        id = "u231_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "出门前记得先看看路况",
        targetPinyin = "Chūmén qián jìde xiān kànkan lùkuàng",
        targetTranslation = "Sebelum keluar rumah, ingat cek kondisi jalan dulu.",
        dialogueSpeakerText = "下完雨后路面有点滑",
        dialogueSpeakerPinyin = "Xià wán yǔ hòu lùmiàn yǒudiǎn huá",
        dialogueBlankIsFirst = true,
        wordChips = listOf("前:qián", "看看:kànkan", "先:xiān", "记得:jìde", "出门:Chūmén", "路况:lùkuàng"),
        correctAnswer = "出门,前,记得,先,看看,路况",
        audioToSpeak = "出门前记得先看看路况。"
    ),
    Exercise(
        id = "u231_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下完雨后路面有点滑",
        targetPinyin = "Xià wán yǔ hòu lùmiàn yǒudiǎn huá",
        targetTranslation = "Setelah hujan reda, permukaan jalan agak licin.",
        dialogueSpeakerText = "出门前记得先看看路况",
        dialogueSpeakerPinyin = "Chūmén qián jìde xiān kànkan lùkuàng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("滑:huá", "后:hòu", "有点:yǒudiǎn", "路面:lùmiàn", "下:Xià", "完:wán", "雨:yǔ"),
        correctAnswer = "下,完,雨,后,路面,有点,滑",
        audioToSpeak = "下完雨后路面有点滑。"
    ),
    Exercise(
        id = "u231_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "出门前记得先看看路况",
        targetPinyin = "Chūmén qián jìde xiān kànkan lùkuàng",
        targetTranslation = "Sebelum keluar rumah, ingat cek kondisi jalan dulu.",
        sentenceWithBlank = "____ 前 记得 先 看看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("出门:Chūmén", "路况:lùkuàng", "前:qián", "看看:kànkan"),
        correctAnswer = "出门,路况",
        audioToSpeak = "出门前记得先看看路况。"
    ),
    Exercise(
        id = "u231_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下完雨后路面有点滑",
        targetPinyin = "Xià wán yǔ hòu lùmiàn yǒudiǎn huá",
        targetTranslation = "Setelah hujan reda, permukaan jalan agak licin.",
        sentenceWithBlank = "____ 完 雨 后 路面 有点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下:Xià", "滑:huá", "后:hòu", "有点:yǒudiǎn"),
        correctAnswer = "下,滑",
        audioToSpeak = "下完雨后路面有点滑。"
    ),
    Exercise(
        id = "u231_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路况",
        targetPinyin = "lùkuàng",
        targetTranslation = "kondisi jalan",
        correctAnswer = "kondisi jalan",
        audioToSpeak = "路况",
        pictureOptions = listOf(
            PictureOption("u231_s3_p1_p1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u231_s3_p1_p1_1", "kondisi jalan", "", R.drawable.art_city_plaza, true),
            PictureOption("u231_s3_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u231_s3_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u231_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路面",
        targetPinyin = "lùmiàn",
        targetTranslation = "permukaan jalan",
        correctAnswer = "permukaan jalan",
        audioToSpeak = "路面",
        pictureOptions = listOf(
            PictureOption("u231_s3_p1_p2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u231_s3_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u231_s3_p1_p2_1", "permukaan jalan", "", R.drawable.art_city_plaza, true),
            PictureOption("u231_s3_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u231_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "港口",
        targetPinyin = "gǎngkǒu",
        targetTranslation = "pelabuhan",
        correctAnswer = "pelabuhan",
        audioToSpeak = "港口",
        pictureOptions = listOf(
            PictureOption("u231_s3_p1_q3_pc1_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u231_s3_p1_q3_pc1_opt3", "pelabuhan", "", R.drawable.art_trans_train_station, true),
            PictureOption("u231_s3_p1_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u231_s3_p1_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u231_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "航空",
        targetPinyin = "hángkōng",
        targetTranslation = "penerbangan",
        correctAnswer = "penerbangan",
        audioToSpeak = "航空",
        pictureOptions = listOf(
            PictureOption("u231_s3_p1_q3_pc2_opt3", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u231_s3_p1_q3_pc2_opt4", "penerbangan", "", R.drawable.art_tour_airport, true),
            PictureOption("u231_s3_p1_q3_pc2_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u231_s3_p1_q3_pc2_opt1", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u231_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u231_s3_p1_q3_1", "路况", "lùkuàng", "kondisi jalan"),
            MatchPairItem("u231_s3_p1_q3_2", "路面", "lùmiàn", "permukaan jalan"),
            MatchPairItem("u231_s3_p1_q3_3", "港口", "gǎngkǒu", "pelabuhan"),
            MatchPairItem("u231_s3_p1_q3_4", "航空", "hángkōng", "penerbangan")
        )
    ),
    Exercise(
        id = "u231_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kondisi jalan",
        sentenceWithBlank = "路况 (________)",
        targetHanzi = "路况",
        targetPinyin = "lùkuàng",
        correctAnswer = "lukuang",
        keyboardKeys = listOf("l", "u", "k", "a", "n", "g", "e", "i", "o", "b", "d", "h"),
        audioToSpeak = "路况"
    ),
    Exercise(
        id = "u231_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "permukaan jalan",
        sentenceWithBlank = "路面 (________)",
        targetHanzi = "路面",
        targetPinyin = "lùmiàn",
        correctAnswer = "lumian",
        keyboardKeys = listOf("l", "u", "m", "i", "a", "n", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "路面"
    ),
    Exercise(
        id = "u231_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 前 记得 先 看看 路况",
        targetPinyin = "Chūmén qián jìde xiān kànkan lùkuàng",
        targetTranslation = "Sebelum keluar rumah, ingat cek kondisi jalan dulu.",
        options = listOf(
            "Sebelum keluar rumah, ingat cek kondisi jalan dulu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum keluar rumah, ingat cek kondisi jalan dulu.",
        audioToSpeak = "出门前记得先看看路况。"
    ),
    Exercise(
        id = "u231_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下 完 雨 后 路面 有点 滑",
        targetPinyin = "Xià wán yǔ hòu lùmiàn yǒudiǎn huá",
        targetTranslation = "Setelah hujan reda, permukaan jalan agak licin.",
        options = listOf(
            "Setelah hujan reda, permukaan jalan agak licin.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah hujan reda, permukaan jalan agak licin.",
        audioToSpeak = "下完雨后路面有点滑。"
    ),
    Exercise(
        id = "u231_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "出门 前 记得 先 看看 路况",
        targetPinyin = "Chūmén qián jìde xiān kànkan lùkuàng",
        targetTranslation = "Sebelum keluar rumah, ingat cek kondisi jalan dulu.",
        sentenceWithBlank = "Sebelum keluar rumah, ingat cek ________ dulu.",
        options = listOf("penerbangan", "pelabuhan", "truk barang", "kondisi jalan"),
        correctAnswer = "kondisi jalan",
        audioToSpeak = "出门前记得先看看路况。"
    ),
    Exercise(
        id = "u231_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum keluar rumah, ingat cek kondisi jalan dulu.",
        targetHanzi = "出门 前 记得 先 看看 路况",
        targetPinyin = "Chūmén qián jìde xiān kànkan lùkuàng",
        wordChips = listOf("前:qián", "看看:kànkan", "先:xiān", "记得:jìde", "出门:Chūmén", "路况:lùkuàng"),
        correctAnswer = "出门,前,记得,先,看看,路况",
        illustrationRes = 0,
        audioToSpeak = "出门前记得先看看路况。"
    ),
    Exercise(
        id = "u231_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah hujan reda, permukaan jalan agak licin.",
        targetHanzi = "下 完 雨 后 路面 有点 滑",
        targetPinyin = "Xià wán yǔ hòu lùmiàn yǒudiǎn huá",
        wordChips = listOf("滑:huá", "后:hòu", "有点:yǒudiǎn", "路面:lùmiàn", "下:Xià", "完:wán", "雨:yǔ"),
        correctAnswer = "下,完,雨,后,路面,有点,滑",
        audioToSpeak = "下完雨后路面有点滑。"
    )
)

val bab231Stage3Part2Exercises = listOf(
    Exercise(
        id = "u231_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路面",
        targetPinyin = "lùmiàn",
        targetTranslation = "permukaan jalan",
        correctAnswer = "permukaan jalan",
        audioToSpeak = "路面",
        pictureOptions = listOf(
            PictureOption("u231_s3_p2_p1_1", "permukaan jalan", "", R.drawable.art_city_plaza, true),
            PictureOption("u231_s3_p2_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u231_s3_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u231_s3_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u231_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赶忙",
        targetPinyin = "gǎnmáng",
        targetTranslation = "buru-buru",
        correctAnswer = "buru-buru",
        audioToSpeak = "赶忙",
        pictureOptions = listOf(
            PictureOption("u231_s3_p2_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u231_s3_p2_p2_1", "buru-buru", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u231_s3_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u231_s3_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u231_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "港口",
        targetPinyin = "gǎngkǒu",
        targetTranslation = "pelabuhan",
        correctAnswer = "pelabuhan",
        audioToSpeak = "港口",
        pictureOptions = listOf(
            PictureOption("u231_s3_p2_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u231_s3_p2_q3_pc1_opt1", "pelabuhan", "", R.drawable.art_trans_train_station, true),
            PictureOption("u231_s3_p2_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u231_s3_p2_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u231_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "航空",
        targetPinyin = "hángkōng",
        targetTranslation = "penerbangan",
        correctAnswer = "penerbangan",
        audioToSpeak = "航空",
        pictureOptions = listOf(
            PictureOption("u231_s3_p2_q3_pc2_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u231_s3_p2_q3_pc2_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u231_s3_p2_q3_pc2_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u231_s3_p2_q3_pc2_opt4", "penerbangan", "", R.drawable.art_tour_airport, true)
        )
    ),
    Exercise(
        id = "u231_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u231_s3_p2_q3_1", "路面", "lùmiàn", "permukaan jalan"),
            MatchPairItem("u231_s3_p2_q3_2", "赶忙", "gǎnmáng", "buru-buru"),
            MatchPairItem("u231_s3_p2_q3_3", "港口", "gǎngkǒu", "pelabuhan"),
            MatchPairItem("u231_s3_p2_q3_4", "航空", "hángkōng", "penerbangan")
        )
    ),
    Exercise(
        id = "u231_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "permukaan jalan",
        sentenceWithBlank = "路面 (________)",
        targetHanzi = "路面",
        targetPinyin = "lùmiàn",
        correctAnswer = "lumian",
        keyboardKeys = listOf("l", "u", "m", "i", "a", "n", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "路面"
    ),
    Exercise(
        id = "u231_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buru-buru",
        sentenceWithBlank = "赶忙 (________)",
        targetHanzi = "赶忙",
        targetPinyin = "gǎnmáng",
        correctAnswer = "ganmang",
        keyboardKeys = listOf("g", "a", "n", "m", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "赶忙"
    ),
    Exercise(
        id = "u231_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听说 要 堵车 他 赶忙 出门 了",
        targetPinyin = "Tīngshuō yào dǔchē tā gǎnmáng chūmén le",
        targetTranslation = "Mendengar akan macet, dia buru-buru keluar rumah.",
        options = listOf(
            "Mendengar akan macet, dia buru-buru keluar rumah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mendengar akan macet, dia buru-buru keluar rumah.",
        audioToSpeak = "听说要堵车他赶忙出门了。"
    ),
    Exercise(
        id = "u231_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨天 开车 一定要 注意 路面 安全",
        targetPinyin = "Yǔtiān kāichē yídìngyào zhùyì lùmiàn ānquán",
        targetTranslation = "Saat menyetir di hari hujan, harus perhatikan keamanan permukaan jalan.",
        options = listOf(
            "Saat menyetir di hari hujan, harus perhatikan keamanan permukaan jalan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat menyetir di hari hujan, harus perhatikan keamanan permukaan jalan.",
        audioToSpeak = "雨天开车一定要注意路面安全。"
    ),
    Exercise(
        id = "u231_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "听说 要 堵车 他 赶忙 出门 了",
        targetPinyin = "Tīngshuō yào dǔchē tā gǎnmáng chūmén le",
        targetTranslation = "Mendengar akan macet, dia buru-buru keluar rumah.",
        sentenceWithBlank = "Arti dari 「路面」 adalah ________.",
        options = listOf("permukaan jalan", "penerbangan", "truk barang", "pelabuhan"),
        correctAnswer = "permukaan jalan",
        audioToSpeak = "听说要堵车他赶忙出门了。"
    ),
    Exercise(
        id = "u231_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar akan macet, dia buru-buru keluar rumah.",
        targetHanzi = "听说 要 堵车 他 赶忙 出门 了",
        targetPinyin = "Tīngshuō yào dǔchē tā gǎnmáng chūmén le",
        wordChips = listOf("赶忙:gǎnmáng", "堵车:dǔchē", "了:le", "出门:chūmén", "听说:Tīngshuō", "要:yào", "他:tā"),
        correctAnswer = "听说,要,堵车,他,赶忙,出门,了",
        illustrationRes = 0,
        audioToSpeak = "听说要堵车他赶忙出门了。"
    ),
    Exercise(
        id = "u231_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat menyetir di hari hujan, harus perhatikan keamanan permukaan jalan.",
        targetHanzi = "雨天 开车 一定要 注意 路面 安全",
        targetPinyin = "Yǔtiān kāichē yídìngyào zhùyì lùmiàn ānquán",
        wordChips = listOf("一定要:yídìngyào", "注意:zhùyì", "雨天:Yǔtiān", "安全:ānquán", "开车:kāichē", "路面:lùmiàn"),
        correctAnswer = "雨天,开车,一定要,注意,路面,安全",
        audioToSpeak = "雨天开车一定要注意路面安全。"
    )
)
