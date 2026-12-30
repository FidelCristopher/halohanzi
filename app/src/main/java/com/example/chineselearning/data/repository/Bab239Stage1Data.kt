package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 239 - Stage 1: Perdagangan, Merek Dagang & Pengeluaran
 * Kosakata: 贸易 (màoyì), 商标 (shāngbiāo), 支出 (zhīchū)
 */

val bab239Stage1Part1Exercises = listOf(
    Exercise(
        id = "u239_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "两国之间的贸易往来越来越频繁",
        targetPinyin = "Liǎngguó zhījiān de màoyì wǎnglái yuèláiyuè pínfán",
        targetTranslation = "Hubungan perdagangan antara kedua negara semakin sering.",
        dialogueSpeakerText = "设计好品牌后要及时注册商标",
        dialogueSpeakerPinyin = "Shèjì hǎo pǐnpái hòu yào jíshí zhùcè shāngbiāo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("之间:zhījiān", "两国:Liǎngguó", "频繁:pínfán", "的:de", "往来:wǎnglái", "贸易:màoyì", "越来越:yuèláiyuè"),
        correctAnswer = "两国,之间,的,贸易,往来,越来越,频繁",
        audioToSpeak = "两国之间的贸易往来越来越频繁。"
    ),
    Exercise(
        id = "u239_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "设计好品牌后要及时注册商标",
        targetPinyin = "Shèjì hǎo pǐnpái hòu yào jíshí zhùcè shāngbiāo",
        targetTranslation = "Setelah merancang merek, harus segera mendaftarkan merek dagang.",
        dialogueSpeakerText = "两国之间的贸易往来越来越频繁",
        dialogueSpeakerPinyin = "Liǎngguó zhījiān de màoyì wǎnglái yuèláiyuè pínfán",
        dialogueBlankIsFirst = false,
        wordChips = listOf("后:hòu", "品牌:pǐnpái", "商标:shāngbiāo", "好:hǎo", "注册:zhùcè", "要:yào", "及时:jíshí", "设计:Shèjì"),
        correctAnswer = "设计,好,品牌,后,要,及时,注册,商标",
        audioToSpeak = "设计好品牌后要及时注册商标。"
    ),
    Exercise(
        id = "u239_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "两国之间的贸易往来越来越频繁",
        targetPinyin = "Liǎngguó zhījiān de màoyì wǎnglái yuèláiyuè pínfán",
        targetTranslation = "Hubungan perdagangan antara kedua negara semakin sering.",
        sentenceWithBlank = "____ 之间 的 贸易 往来 越来越 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("两国:Liǎngguó", "频繁:pínfán", "之间:zhījiān", "的:de"),
        correctAnswer = "两国,频繁",
        audioToSpeak = "两国之间的贸易往来越来越频繁。"
    ),
    Exercise(
        id = "u239_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "设计好品牌后要及时注册商标",
        targetPinyin = "Shèjì hǎo pǐnpái hòu yào jíshí zhùcè shāngbiāo",
        targetTranslation = "Setelah merancang merek, harus segera mendaftarkan merek dagang.",
        sentenceWithBlank = "____ 好 品牌 后 要 及时 注册 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("设计:Shèjì", "商标:shāngbiāo", "后:hòu", "品牌:pǐnpái"),
        correctAnswer = "设计,商标",
        audioToSpeak = "设计好品牌后要及时注册商标。"
    ),
    Exercise(
        id = "u239_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贸易",
        targetPinyin = "màoyì",
        targetTranslation = "perdagangan",
        correctAnswer = "perdagangan",
        audioToSpeak = "贸易",
        pictureOptions = listOf(
            PictureOption("u239_s1_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u239_s1_p1_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u239_s1_p1_p1_1", "perdagangan", "", R.drawable.art_shop_mall, true),
            PictureOption("u239_s1_p1_p1_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u239_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商标",
        targetPinyin = "shāngbiāo",
        targetTranslation = "merek dagang",
        correctAnswer = "merek dagang",
        audioToSpeak = "商标",
        pictureOptions = listOf(
            PictureOption("u239_s1_p1_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u239_s1_p1_p2_1", "merek dagang", "", R.drawable.art_shop_mall, true),
            PictureOption("u239_s1_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u239_s1_p1_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u239_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "支出",
        targetPinyin = "zhīchū",
        targetTranslation = "pengeluaran",
        correctAnswer = "pengeluaran",
        audioToSpeak = "支出",
        pictureOptions = listOf(
            PictureOption("u239_s1_p1_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u239_s1_p1_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u239_s1_p1_q3_pc1_opt3", "pengeluaran", "", R.drawable.art_pos_out, true),
            PictureOption("u239_s1_p1_q3_pc1_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u239_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "产出",
        targetPinyin = "chǎnchū",
        targetTranslation = "hasil produksi / output",
        correctAnswer = "hasil produksi / output",
        audioToSpeak = "产出",
        pictureOptions = listOf(
            PictureOption("u239_s1_p1_q3_pc2_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u239_s1_p1_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u239_s1_p1_q3_pc2_opt4", "hasil produksi / output", "", R.drawable.art_shop_mall, true),
            PictureOption("u239_s1_p1_q3_pc2_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u239_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u239_s1_p1_q3_1", "贸易", "màoyì", "perdagangan"),
            MatchPairItem("u239_s1_p1_q3_2", "商标", "shāngbiāo", "merek dagang"),
            MatchPairItem("u239_s1_p1_q3_3", "支出", "zhīchū", "pengeluaran"),
            MatchPairItem("u239_s1_p1_q3_4", "产出", "chǎnchū", "hasil produksi / output")
        )
    ),
    Exercise(
        id = "u239_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perdagangan",
        sentenceWithBlank = "贸易 (________)",
        targetHanzi = "贸易",
        targetPinyin = "màoyì",
        correctAnswer = "maoyi",
        keyboardKeys = listOf("m", "a", "o", "y", "i", "e", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "贸易"
    ),
    Exercise(
        id = "u239_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merek dagang",
        sentenceWithBlank = "商标 (________)",
        targetHanzi = "商标",
        targetPinyin = "shāngbiāo",
        correctAnswer = "shangbiao",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "b", "i", "o", "e", "u", "d", "j"),
        audioToSpeak = "商标"
    ),
    Exercise(
        id = "u239_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "两国 之间 的 贸易 往来 越来越 频繁",
        targetPinyin = "Liǎngguó zhījiān de màoyì wǎnglái yuèláiyuè pínfán",
        targetTranslation = "Hubungan perdagangan antara kedua negara semakin sering.",
        options = listOf(
            "Hubungan perdagangan antara kedua negara semakin sering.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hubungan perdagangan antara kedua negara semakin sering.",
        audioToSpeak = "两国之间的贸易往来越来越频繁。"
    ),
    Exercise(
        id = "u239_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "设计 好 品牌 后 要 及时 注册 商标",
        targetPinyin = "Shèjì hǎo pǐnpái hòu yào jíshí zhùcè shāngbiāo",
        targetTranslation = "Setelah merancang merek, harus segera mendaftarkan merek dagang.",
        options = listOf(
            "Setelah merancang merek, harus segera mendaftarkan merek dagang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah merancang merek, harus segera mendaftarkan merek dagang.",
        audioToSpeak = "设计好品牌后要及时注册商标。"
    ),
    Exercise(
        id = "u239_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "两国 之间 的 贸易 往来 越来越 频繁",
        targetPinyin = "Liǎngguó zhījiān de màoyì wǎnglái yuèláiyuè pínfán",
        targetTranslation = "Hubungan perdagangan antara kedua negara semakin sering.",
        sentenceWithBlank = "Hubungan ________ antara kedua negara semakin sering.",
        options = listOf("perdagangan", "hasil produksi", "merek dagang", "pengeluaran"),
        correctAnswer = "perdagangan",
        audioToSpeak = "两国之间的贸易往来越来越频繁。"
    ),
    Exercise(
        id = "u239_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hubungan perdagangan antara kedua negara semakin sering.",
        targetHanzi = "两国 之间 的 贸易 往来 越来越 频繁",
        targetPinyin = "Liǎngguó zhījiān de màoyì wǎnglái yuèláiyuè pínfán",
        wordChips = listOf("之间:zhījiān", "两国:Liǎngguó", "频繁:pínfán", "的:de", "往来:wǎnglái", "贸易:màoyì", "越来越:yuèláiyuè"),
        correctAnswer = "两国,之间,的,贸易,往来,越来越,频繁",
        illustrationRes = 0,
        audioToSpeak = "两国之间的贸易往来越来越频繁。"
    ),
    Exercise(
        id = "u239_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah merancang merek, harus segera mendaftarkan merek dagang.",
        targetHanzi = "设计 好 品牌 后 要 及时 注册 商标",
        targetPinyin = "Shèjì hǎo pǐnpái hòu yào jíshí zhùcè shāngbiāo",
        wordChips = listOf("后:hòu", "品牌:pǐnpái", "商标:shāngbiāo", "好:hǎo", "注册:zhùcè", "要:yào", "及时:jíshí", "设计:Shèjì"),
        correctAnswer = "设计,好,品牌,后,要,及时,注册,商标",
        audioToSpeak = "设计好品牌后要及时注册商标。"
    )
)

val bab239Stage1Part2Exercises = listOf(
    Exercise(
        id = "u239_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商标",
        targetPinyin = "shāngbiāo",
        targetTranslation = "merek dagang",
        correctAnswer = "merek dagang",
        audioToSpeak = "商标",
        pictureOptions = listOf(
            PictureOption("u239_s1_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u239_s1_p2_p1_1", "merek dagang", "", R.drawable.art_shop_mall, true),
            PictureOption("u239_s1_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u239_s1_p2_p1_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u239_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "支出",
        targetPinyin = "zhīchū",
        targetTranslation = "pengeluaran",
        correctAnswer = "pengeluaran",
        audioToSpeak = "支出",
        pictureOptions = listOf(
            PictureOption("u239_s1_p2_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u239_s1_p2_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u239_s1_p2_p2_1", "pengeluaran", "", R.drawable.art_pos_out, true),
            PictureOption("u239_s1_p2_p2_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u239_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贸易",
        targetPinyin = "màoyì",
        targetTranslation = "perdagangan",
        correctAnswer = "perdagangan",
        audioToSpeak = "贸易",
        pictureOptions = listOf(
            PictureOption("u239_s1_p2_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u239_s1_p2_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u239_s1_p2_q3_pc1_opt4", "perdagangan", "", R.drawable.art_shop_mall, true),
            PictureOption("u239_s1_p2_q3_pc1_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u239_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "产出",
        targetPinyin = "chǎnchū",
        targetTranslation = "hasil produksi / output",
        correctAnswer = "hasil produksi / output",
        audioToSpeak = "产出",
        pictureOptions = listOf(
            PictureOption("u239_s1_p2_q3_pc2_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u239_s1_p2_q3_pc2_opt4", "hasil produksi / output", "", R.drawable.art_shop_mall, true),
            PictureOption("u239_s1_p2_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u239_s1_p2_q3_pc2_opt1", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u239_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u239_s1_p2_q3_1", "商标", "shāngbiāo", "merek dagang"),
            MatchPairItem("u239_s1_p2_q3_2", "支出", "zhīchū", "pengeluaran"),
            MatchPairItem("u239_s1_p2_q3_3", "贸易", "màoyì", "perdagangan"),
            MatchPairItem("u239_s1_p2_q3_4", "产出", "chǎnchū", "hasil produksi / output")
        )
    ),
    Exercise(
        id = "u239_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merek dagang",
        sentenceWithBlank = "商标 (________)",
        targetHanzi = "商标",
        targetPinyin = "shāngbiāo",
        correctAnswer = "shangbiao",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "b", "i", "o", "e", "u", "d", "j"),
        audioToSpeak = "商标"
    ),
    Exercise(
        id = "u239_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengeluaran",
        sentenceWithBlank = "支出 (________)",
        targetHanzi = "支出",
        targetPinyin = "zhīchū",
        correctAnswer = "zhichu",
        keyboardKeys = listOf("z", "h", "i", "c", "u", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "支出"
    ),
    Exercise(
        id = "u239_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "记账 能 帮 我们 控制 日常 支出",
        targetPinyin = "Jìzhàng néng bāng wǒmen kòngzhì rìcháng zhīchū",
        targetTranslation = "Mencatat keuangan dapat membantu kita mengontrol pengeluaran harian.",
        options = listOf(
            "Mencatat keuangan dapat membantu kita mengontrol pengeluaran harian.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mencatat keuangan dapat membantu kita mengontrol pengeluaran harian.",
        audioToSpeak = "记账能帮我们控制日常支出。"
    ),
    Exercise(
        id = "u239_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 在 一家 外贸 公司 做 国际 贸易",
        targetPinyin = "Tā zài yìjiā wàimào gōngsī zuò guójì màoyì",
        targetTranslation = "Dia bekerja di bidang perdagangan internasional di perusahaan ekspor-impor.",
        options = listOf(
            "Dia bekerja di bidang perdagangan internasional di perusahaan ekspor-impor.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia bekerja di bidang perdagangan internasional di perusahaan ekspor-impor.",
        audioToSpeak = "他在一家外贸公司做国际贸易。"
    ),
    Exercise(
        id = "u239_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "记账 能 帮 我们 控制 日常 支出",
        targetPinyin = "Jìzhàng néng bāng wǒmen kòngzhì rìcháng zhīchū",
        targetTranslation = "Mencatat keuangan dapat membantu kita mengontrol pengeluaran harian.",
        sentenceWithBlank = "Arti dari 「商标」 adalah ________.",
        options = listOf("merek dagang", "hasil produksi", "pengeluaran", "perdagangan"),
        correctAnswer = "merek dagang",
        audioToSpeak = "记账能帮我们控制日常支出。"
    ),
    Exercise(
        id = "u239_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mencatat keuangan dapat membantu kita mengontrol pengeluaran harian.",
        targetHanzi = "记账 能 帮 我们 控制 日常 支出",
        targetPinyin = "Jìzhàng néng bāng wǒmen kòngzhì rìcháng zhīchū",
        wordChips = listOf("我们:wǒmen", "能:néng", "控制:kòngzhì", "日常:rìcháng", "帮:bāng", "支出:zhīchū", "记账:Jìzhàng"),
        correctAnswer = "记账,能,帮,我们,控制,日常,支出",
        illustrationRes = 0,
        audioToSpeak = "记账能帮我们控制日常支出。"
    ),
    Exercise(
        id = "u239_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia bekerja di bidang perdagangan internasional di perusahaan ekspor-impor.",
        targetHanzi = "他 在 一家 外贸 公司 做 国际 贸易",
        targetPinyin = "Tā zài yìjiā wàimào gōngsī zuò guójì màoyì",
        wordChips = listOf("他:Tā", "一家:yìjiā", "做:zuò", "外贸:wàimào", "在:zài", "国际:guójì", "公司:gōngsī", "贸易:màoyì"),
        correctAnswer = "他,在,一家,外贸,公司,做,国际,贸易",
        audioToSpeak = "他在一家外贸公司做国际贸易。"
    )
)
