package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 240 - Stage 7: Menembak & Pencuri
 * Kosakata: 射 (shè), 小偷儿 (xiǎotōur)
 */

val bab240Stage7Part1Exercises = listOf(
    Exercise(
        id = "u240_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "清晨温暖的阳光射进了卧室",
        targetPinyin = "Qīngchén wēnnuǎnde yángguāng shè jìn le wòshì",
        targetTranslation = "Sinar matahari pagi yang hangat memancar masuk ke kamar tidur.",
        dialogueSpeakerText = "在人多的车站要小心防范小偷儿",
        dialogueSpeakerPinyin = "Zài rénduō de chēzhàn yào xiǎoxīn fángfàn xiǎotōur",
        dialogueBlankIsFirst = true,
        wordChips = listOf("射:shè", "了:le", "卧室:wòshì", "阳光:yángguāng", "温暖的:wēnnuǎnde", "清晨:Qīngchén", "进:jìn"),
        correctAnswer = "清晨,温暖的,阳光,射,进,了,卧室",
        audioToSpeak = "清晨温暖的阳光射进了卧室。"
    ),
    Exercise(
        id = "u240_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "在人多的车站要小心防范小偷儿",
        targetPinyin = "Zài rénduō de chēzhàn yào xiǎoxīn fángfàn xiǎotōur",
        targetTranslation = "Di stasiun yang ramai harus berhati-hati mewaspadai pencuri.",
        dialogueSpeakerText = "清晨温暖的阳光射进了卧室",
        dialogueSpeakerPinyin = "Qīngchén wēnnuǎnde yángguāng shè jìn le wòshì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "小心:xiǎoxīn", "人多:rénduō", "小偷儿:xiǎotōur", "在:Zài", "防范:fángfàn", "要:yào", "车站:chēzhàn"),
        correctAnswer = "在,人多,的,车站,要,小心,防范,小偷儿",
        audioToSpeak = "在人多的车站要小心防范小偷儿。"
    ),
    Exercise(
        id = "u240_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "清晨温暖的阳光射进了卧室",
        targetPinyin = "Qīngchén wēnnuǎnde yángguāng shè jìn le wòshì",
        targetTranslation = "Sinar matahari pagi yang hangat memancar masuk ke kamar tidur.",
        sentenceWithBlank = "____ 温暖的 阳光 射 进 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("清晨:Qīngchén", "卧室:wòshì", "射:shè", "了:le"),
        correctAnswer = "清晨,卧室",
        audioToSpeak = "清晨温暖的阳光射进了卧室。"
    ),
    Exercise(
        id = "u240_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "在人多的车站要小心防范小偷儿",
        targetPinyin = "Zài rénduō de chēzhàn yào xiǎoxīn fángfàn xiǎotōur",
        targetTranslation = "Di stasiun yang ramai harus berhati-hati mewaspadai pencuri.",
        sentenceWithBlank = "____ 人多 的 车站 要 小心 防范 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("在:Zài", "小偷儿:xiǎotōur", "的:de", "小心:xiǎoxīn"),
        correctAnswer = "在,小偷儿",
        audioToSpeak = "在人多的车站要小心防范小偷儿。"
    ),
    Exercise(
        id = "u240_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "射",
        targetPinyin = "shè",
        targetTranslation = "menembak / memancar",
        correctAnswer = "menembak / memancar",
        audioToSpeak = "射",
        pictureOptions = listOf(
            PictureOption("u240_s7_p1_p1_1", "menembak / memancar", "", R.drawable.art_tour_travel, true),
            PictureOption("u240_s7_p1_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u240_s7_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u240_s7_p1_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u240_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小偷儿",
        targetPinyin = "xiǎotōur",
        targetTranslation = "pencuri",
        correctAnswer = "pencuri",
        audioToSpeak = "小偷儿",
        pictureOptions = listOf(
            PictureOption("u240_s7_p1_p2_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u240_s7_p1_p2_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u240_s7_p1_p2_1", "pencuri", "", R.drawable.art_law_police_station, true),
            PictureOption("u240_s7_p1_p2_4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u240_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "畅销",
        targetPinyin = "chàngxiāo",
        targetTranslation = "laris manis",
        correctAnswer = "laris manis",
        audioToSpeak = "畅销",
        pictureOptions = listOf(
            PictureOption("u240_s7_p1_q3_pc1_opt1", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u240_s7_p1_q3_pc1_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u240_s7_p1_q3_pc1_opt3", "laris manis", "", R.drawable.art_food_cake, true),
            PictureOption("u240_s7_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u240_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推销",
        targetPinyin = "tuīxiāo",
        targetTranslation = "mempromosikan / menjual",
        correctAnswer = "mempromosikan / menjual",
        audioToSpeak = "推销",
        pictureOptions = listOf(
            PictureOption("u240_s7_p1_q3_pc2_opt3", "mempromosikan / menjual", "", R.drawable.art_shop_mall, true),
            PictureOption("u240_s7_p1_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u240_s7_p1_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u240_s7_p1_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u240_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u240_s7_p1_q3_1", "射", "shè", "menembak / memancar"),
            MatchPairItem("u240_s7_p1_q3_2", "小偷儿", "xiǎotōur", "pencuri"),
            MatchPairItem("u240_s7_p1_q3_3", "畅销", "chàngxiāo", "laris manis"),
            MatchPairItem("u240_s7_p1_q3_4", "推销", "tuīxiāo", "mempromosikan / menjual")
        )
    ),
    Exercise(
        id = "u240_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menembak / memancar",
        sentenceWithBlank = "射 (________)",
        targetHanzi = "射",
        targetPinyin = "shè",
        correctAnswer = "she",
        keyboardKeys = listOf("s", "h", "e", "a", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "射"
    ),
    Exercise(
        id = "u240_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pencuri",
        sentenceWithBlank = "小偷儿 (________)",
        targetHanzi = "小偷儿",
        targetPinyin = "xiǎotōur",
        correctAnswer = "xiaotour",
        keyboardKeys = listOf("x", "i", "a", "o", "t", "u", "r", "e", "b", "d", "g", "h"),
        audioToSpeak = "小偷儿"
    ),
    Exercise(
        id = "u240_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清晨 温暖的 阳光 射 进 了 卧室",
        targetPinyin = "Qīngchén wēnnuǎnde yángguāng shè jìn le wòshì",
        targetTranslation = "Sinar matahari pagi yang hangat memancar masuk ke kamar tidur.",
        options = listOf(
            "Sinar matahari pagi yang hangat memancar masuk ke kamar tidur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sinar matahari pagi yang hangat memancar masuk ke kamar tidur.",
        audioToSpeak = "清晨温暖的阳光射进了卧室。"
    ),
    Exercise(
        id = "u240_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 人多 的 车站 要 小心 防范 小偷儿",
        targetPinyin = "Zài rénduō de chēzhàn yào xiǎoxīn fángfàn xiǎotōur",
        targetTranslation = "Di stasiun yang ramai harus berhati-hati mewaspadai pencuri.",
        options = listOf(
            "Di stasiun yang ramai harus berhati-hati mewaspadai pencuri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di stasiun yang ramai harus berhati-hati mewaspadai pencuri.",
        audioToSpeak = "在人多的车站要小心防范小偷儿。"
    ),
    Exercise(
        id = "u240_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "清晨 温暖的 阳光 射 进 了 卧室",
        targetPinyin = "Qīngchén wēnnuǎnde yángguāng shè jìn le wòshì",
        targetTranslation = "Sinar matahari pagi yang hangat memancar masuk ke kamar tidur.",
        sentenceWithBlank = "Arti dari 「射」 adalah ________.",
        options = listOf("menembak", "mempromosikan", "produk olahan", "laris manis"),
        correctAnswer = "menembak",
        audioToSpeak = "清晨温暖的阳光射进了卧室。"
    ),
    Exercise(
        id = "u240_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sinar matahari pagi yang hangat memancar masuk ke kamar tidur.",
        targetHanzi = "清晨 温暖的 阳光 射 进 了 卧室",
        targetPinyin = "Qīngchén wēnnuǎnde yángguāng shè jìn le wòshì",
        wordChips = listOf("射:shè", "了:le", "卧室:wòshì", "阳光:yángguāng", "温暖的:wēnnuǎnde", "清晨:Qīngchén", "进:jìn"),
        correctAnswer = "清晨,温暖的,阳光,射,进,了,卧室",
        illustrationRes = 0,
        audioToSpeak = "清晨温暖的阳光射进了卧室。"
    ),
    Exercise(
        id = "u240_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di stasiun yang ramai harus berhati-hati mewaspadai pencuri.",
        targetHanzi = "在 人多 的 车站 要 小心 防范 小偷儿",
        targetPinyin = "Zài rénduō de chēzhàn yào xiǎoxīn fángfàn xiǎotōur",
        wordChips = listOf("的:de", "小心:xiǎoxīn", "人多:rénduō", "小偷儿:xiǎotōur", "在:Zài", "防范:fángfàn", "要:yào", "车站:chēzhàn"),
        correctAnswer = "在,人多,的,车站,要,小心,防范,小偷儿",
        audioToSpeak = "在人多的车站要小心防范小偷儿。"
    )
)

val bab240Stage7Part2Exercises = listOf(
    Exercise(
        id = "u240_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "射",
        targetPinyin = "shè",
        targetTranslation = "menembak / memancar",
        correctAnswer = "menembak / memancar",
        audioToSpeak = "射",
        pictureOptions = listOf(
            PictureOption("u240_s7_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u240_s7_p2_p1_1", "menembak / memancar", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u240_s7_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u240_s7_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u240_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小偷儿",
        targetPinyin = "xiǎotōur",
        targetTranslation = "pencuri",
        correctAnswer = "pencuri",
        audioToSpeak = "小偷儿",
        pictureOptions = listOf(
            PictureOption("u240_s7_p2_p2_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u240_s7_p2_p2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u240_s7_p2_p2_1", "pencuri", "", R.drawable.art_law_police_station, true),
            PictureOption("u240_s7_p2_p2_3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u240_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "畅销",
        targetPinyin = "chàngxiāo",
        targetTranslation = "laris manis",
        correctAnswer = "laris manis",
        audioToSpeak = "畅销",
        pictureOptions = listOf(
            PictureOption("u240_s7_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u240_s7_p2_q3_pc1_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u240_s7_p2_q3_pc1_opt3", "laris manis", "", R.drawable.art_food_cake, true),
            PictureOption("u240_s7_p2_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u240_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推销",
        targetPinyin = "tuīxiāo",
        targetTranslation = "mempromosikan / menjual",
        correctAnswer = "mempromosikan / menjual",
        audioToSpeak = "推销",
        pictureOptions = listOf(
            PictureOption("u240_s7_p2_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u240_s7_p2_q3_pc2_opt2", "mempromosikan / menjual", "", R.drawable.art_shop_mall, true),
            PictureOption("u240_s7_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u240_s7_p2_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u240_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u240_s7_p2_q3_1", "射", "shè", "menembak / memancar"),
            MatchPairItem("u240_s7_p2_q3_2", "小偷儿", "xiǎotōur", "pencuri"),
            MatchPairItem("u240_s7_p2_q3_3", "畅销", "chàngxiāo", "laris manis"),
            MatchPairItem("u240_s7_p2_q3_4", "推销", "tuīxiāo", "mempromosikan / menjual")
        )
    ),
    Exercise(
        id = "u240_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menembak / memancar",
        sentenceWithBlank = "射 (________)",
        targetHanzi = "射",
        targetPinyin = "shè",
        correctAnswer = "she",
        keyboardKeys = listOf("s", "h", "e", "a", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "射"
    ),
    Exercise(
        id = "u240_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pencuri",
        sentenceWithBlank = "小偷儿 (________)",
        targetHanzi = "小偷儿",
        targetPinyin = "xiǎotōur",
        correctAnswer = "xiaotour",
        keyboardKeys = listOf("x", "i", "a", "o", "t", "u", "r", "e", "b", "d", "g", "h"),
        audioToSpeak = "小偷儿"
    ),
    Exercise(
        id = "u240_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前锋 抓住 机会 一脚 把 球 射进 球门",
        targetPinyin = "Qiánfēng zhuāzhù jīhuì yìjiǎo bǎ qiú shèjìn qiúmén",
        targetTranslation = "Penyerang memanfaatkan peluang dan menendang bola masuk ke gawang.",
        options = listOf(
            "Penyerang memanfaatkan peluang dan menendang bola masuk ke gawang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Penyerang memanfaatkan peluang dan menendang bola masuk ke gawang.",
        audioToSpeak = "前锋抓住机会一脚把球射进球门。"
    ),
    Exercise(
        id = "u240_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "警察 很快 抓住了 那个 偷 自行车 的 小偷儿",
        targetPinyin = "Jǐngchá hěnkuài zhuāzhùle nàgè tōu zìxíngchē de xiǎotōur",
        targetTranslation = "Polisi dengan cepat menangkap pencuri sepeda itu.",
        options = listOf(
            "Polisi dengan cepat menangkap pencuri sepeda itu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Polisi dengan cepat menangkap pencuri sepeda itu.",
        audioToSpeak = "警察很快抓住了那个偷自行车的小偷儿。"
    ),
    Exercise(
        id = "u240_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "前锋 抓住 机会 一脚 把 球 射进 球门",
        targetPinyin = "Qiánfēng zhuāzhù jīhuì yìjiǎo bǎ qiú shèjìn qiúmén",
        targetTranslation = "Penyerang memanfaatkan peluang dan menendang bola masuk ke gawang.",
        sentenceWithBlank = "Arti dari 「射」 adalah ________.",
        options = listOf("produk olahan", "mempromosikan", "laris manis", "menembak"),
        correctAnswer = "menembak",
        audioToSpeak = "前锋抓住机会一脚把球射进球门。"
    ),
    Exercise(
        id = "u240_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penyerang memanfaatkan peluang dan menendang bola masuk ke gawang.",
        targetHanzi = "前锋 抓住 机会 一脚 把 球 射进 球门",
        targetPinyin = "Qiánfēng zhuāzhù jīhuì yìjiǎo bǎ qiú shèjìn qiúmén",
        wordChips = listOf("一脚:yìjiǎo", "球门:qiúmén", "球:qiú", "前锋:Qiánfēng", "把:bǎ", "机会:jīhuì", "抓住:zhuāzhù", "射进:shèjìn"),
        correctAnswer = "前锋,抓住,机会,一脚,把,球,射进,球门",
        illustrationRes = 0,
        audioToSpeak = "前锋抓住机会一脚把球射进球门。"
    ),
    Exercise(
        id = "u240_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Polisi dengan cepat menangkap pencuri sepeda itu.",
        targetHanzi = "警察 很快 抓住了 那个 偷 自行车 的 小偷儿",
        targetPinyin = "Jǐngchá hěnkuài zhuāzhùle nàgè tōu zìxíngchē de xiǎotōur",
        wordChips = listOf("偷:tōu", "警察:Jǐngchá", "很快:hěnkuài", "的:de", "那个:nàgè", "自行车:zìxíngchē", "抓住了:zhuāzhùle", "小偷儿:xiǎotōur"),
        correctAnswer = "警察,很快,抓住了,那个,偷,自行车,的,小偷儿",
        audioToSpeak = "警察很快抓住了那个偷自行车的小偷儿。"
    )
)
