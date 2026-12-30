package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 46 - Stage 7: Terkenal & Kuda
 * Kosakata: 有名 (yǒumíng), 马 (mǎ)
 */

val bab46Stage7Part1Exercises = listOf(
    Exercise(
        id = "u46_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他是位很有名的教练",
        targetPinyin = "Tāshì wèihěn yǒumíng de jiàoliàn",
        targetTranslation = "Ia adalah seorang pelatih yang sangat terkenal.",
        dialogueSpeakerText = "草原上几匹马正在奔跑",
        dialogueSpeakerPinyin = "Cǎoyuán shàngjǐ pǐmǎ zhèngzài bēnpǎo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("教练:jiàoliàn", "的:de", "他是:Tāshì", "位很:wèihěn", "有名:yǒumíng"),
        correctAnswer = "他是,位很,有名,的,教练",
        audioToSpeak = "他是位很有名的教练。"
    ),
    Exercise(
        id = "u46_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "草原上几匹马正在奔跑",
        targetPinyin = "Cǎoyuán shàngjǐ pǐmǎ zhèngzài bēnpǎo",
        targetTranslation = "Di padang rumput beberapa ekor kuda sedang berlari.",
        dialogueSpeakerText = "他是位很有名的教练",
        dialogueSpeakerPinyin = "Tāshì wèihěn yǒumíng de jiàoliàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("正在:zhèngzài", "奔跑:bēnpǎo", "匹马:pǐmǎ", "草原:Cǎoyuán", "上几:shàngjǐ"),
        correctAnswer = "草原,上几,匹马,正在,奔跑",
        audioToSpeak = "草原上几匹马正在奔跑。"
    ),
    Exercise(
        id = "u46_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他是位很有名的教练",
        targetPinyin = "Tāshì wèihěn yǒumíng de jiàoliàn",
        targetTranslation = "Ia adalah seorang pelatih yang sangat terkenal.",
        sentenceWithBlank = "____ 位很 有名 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他是:Tāshì", "教练:jiàoliàn", "的:de", "位很:wèihěn"),
        correctAnswer = "他是,教练",
        audioToSpeak = "他是位很有名的教练。"
    ),
    Exercise(
        id = "u46_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "草原上几匹马正在奔跑",
        targetPinyin = "Cǎoyuán shàngjǐ pǐmǎ zhèngzài bēnpǎo",
        targetTranslation = "Di padang rumput beberapa ekor kuda sedang berlari.",
        sentenceWithBlank = "____ 上几 匹马 正在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("草原:Cǎoyuán", "奔跑:bēnpǎo", "正在:zhèngzài", "匹马:pǐmǎ"),
        correctAnswer = "草原,奔跑",
        audioToSpeak = "草原上几匹马正在奔跑。"
    ),
    Exercise(
        id = "u46_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有名",
        targetPinyin = "yǒumíng",
        targetTranslation = "terkenal / masyhur",
        correctAnswer = "terkenal / masyhur",
        audioToSpeak = "有名",
        pictureOptions = listOf(
            PictureOption("u46_s7_p1_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u46_s7_p1_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u46_s7_p1_p1_1", "terkenal / masyhur", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u46_s7_p1_p1_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u46_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "马",
        targetPinyin = "mǎ",
        targetTranslation = "kuda",
        correctAnswer = "kuda",
        audioToSpeak = "马",
        pictureOptions = listOf(
            PictureOption("u46_s7_p1_p2_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u46_s7_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u46_s7_p1_p2_1", "kuda", "", R.drawable.art_nature_bird, true),
            PictureOption("u46_s7_p1_p2_4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u46_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比赛",
        targetPinyin = "bǐsài",
        targetTranslation = "pertandingan / lomba",
        correctAnswer = "pertandingan / lomba",
        audioToSpeak = "比赛",
        pictureOptions = listOf(
            PictureOption("u46_s7_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u46_s7_p1_q3_pc1_opt1", "pertandingan / lomba", "", R.drawable.art_eval_trophy, true),
            PictureOption("u46_s7_p1_q3_pc1_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u46_s7_p1_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u46_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动会",
        targetPinyin = "yùndònghuì",
        targetTranslation = "pekan olahraga",
        correctAnswer = "pekan olahraga",
        audioToSpeak = "运动会",
        pictureOptions = listOf(
            PictureOption("u46_s7_p1_q3_pc2_opt2", "pekan olahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s7_p1_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u46_s7_p1_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u46_s7_p1_q3_pc2_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u46_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s7_p1_q3_1", "有名", "yǒumíng", "terkenal / masyhur"),
            MatchPairItem("u46_s7_p1_q3_2", "马", "mǎ", "kuda"),
            MatchPairItem("u46_s7_p1_q3_3", "比赛", "bǐsài", "pertandingan / lomba"),
            MatchPairItem("u46_s7_p1_q3_4", "运动会", "yùndònghuì", "pekan olahraga")
        )
    ),
    Exercise(
        id = "u46_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terkenal / masyhur",
        sentenceWithBlank = "有名 (________)",
        targetHanzi = "有名",
        targetPinyin = "yǒumíng",
        correctAnswer = "youming",
        keyboardKeys = listOf("y", "o", "u", "m", "i", "n", "g", "a", "e", "b", "d", "h"),
        audioToSpeak = "有名"
    ),
    Exercise(
        id = "u46_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuda",
        sentenceWithBlank = "马 (________)",
        targetHanzi = "马",
        targetPinyin = "mǎ",
        correctAnswer = "ma",
        keyboardKeys = listOf("m", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "马"
    ),
    Exercise(
        id = "u46_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他是 位很 有名 的 教练",
        targetPinyin = "Tāshì wèihěn yǒumíng de jiàoliàn",
        targetTranslation = "Ia adalah seorang pelatih yang sangat terkenal.",
        options = listOf(
            "Ia adalah seorang pelatih yang sangat terkenal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ia adalah seorang pelatih yang sangat terkenal.",
        audioToSpeak = "他是位很有名的教练。"
    ),
    Exercise(
        id = "u46_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "草原 上几 匹马 正在 奔跑",
        targetPinyin = "Cǎoyuán shàngjǐ pǐmǎ zhèngzài bēnpǎo",
        targetTranslation = "Di padang rumput beberapa ekor kuda sedang berlari.",
        options = listOf(
            "Di padang rumput beberapa ekor kuda sedang berlari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di padang rumput beberapa ekor kuda sedang berlari.",
        audioToSpeak = "草原上几匹马正在奔跑。"
    ),
    Exercise(
        id = "u46_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他是 位很 有名 的 教练",
        targetPinyin = "Tāshì wèihěn yǒumíng de jiàoliàn",
        targetTranslation = "Ia adalah seorang pelatih yang sangat terkenal.",
        sentenceWithBlank = "Ia adalah seorang pelatih yang sangat ________.",
        options = listOf("pekan olahraga", "terkenal", "atlet", "pertandingan"),
        correctAnswer = "terkenal",
        audioToSpeak = "他是位很有名的教练。"
    ),
    Exercise(
        id = "u46_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia adalah seorang pelatih yang sangat terkenal.",
        targetHanzi = "他是 位很 有名 的 教练",
        targetPinyin = "Tāshì wèihěn yǒumíng de jiàoliàn",
        wordChips = listOf("教练:jiàoliàn", "的:de", "他是:Tāshì", "位很:wèihěn", "有名:yǒumíng"),
        correctAnswer = "他是,位很,有名,的,教练",
        illustrationRes = 0,
        audioToSpeak = "他是位很有名的教练。"
    ),
    Exercise(
        id = "u46_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di padang rumput beberapa ekor kuda sedang berlari.",
        targetHanzi = "草原 上几 匹马 正在 奔跑",
        targetPinyin = "Cǎoyuán shàngjǐ pǐmǎ zhèngzài bēnpǎo",
        wordChips = listOf("正在:zhèngzài", "奔跑:bēnpǎo", "匹马:pǐmǎ", "草原:Cǎoyuán", "上几:shàngjǐ"),
        correctAnswer = "草原,上几,匹马,正在,奔跑",
        audioToSpeak = "草原上几匹马正在奔跑。"
    )
)

val bab46Stage7Part2Exercises = listOf(
    Exercise(
        id = "u46_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有名",
        targetPinyin = "yǒumíng",
        targetTranslation = "terkenal / masyhur",
        correctAnswer = "terkenal / masyhur",
        audioToSpeak = "有名",
        pictureOptions = listOf(
            PictureOption("u46_s7_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u46_s7_p2_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u46_s7_p2_p1_1", "terkenal / masyhur", "", R.drawable.art_edu_study, true),
            PictureOption("u46_s7_p2_p1_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u46_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "马",
        targetPinyin = "mǎ",
        targetTranslation = "kuda",
        correctAnswer = "kuda",
        audioToSpeak = "马",
        pictureOptions = listOf(
            PictureOption("u46_s7_p2_p2_1", "kuda", "", R.drawable.art_nature_bird, true),
            PictureOption("u46_s7_p2_p2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u46_s7_p2_p2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u46_s7_p2_p2_4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u46_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比赛",
        targetPinyin = "bǐsài",
        targetTranslation = "pertandingan / lomba",
        correctAnswer = "pertandingan / lomba",
        audioToSpeak = "比赛",
        pictureOptions = listOf(
            PictureOption("u46_s7_p2_q3_pc1_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u46_s7_p2_q3_pc1_opt3", "pertandingan / lomba", "", R.drawable.art_eval_trophy, true),
            PictureOption("u46_s7_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u46_s7_p2_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u46_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运动会",
        targetPinyin = "yùndònghuì",
        targetTranslation = "pekan olahraga",
        correctAnswer = "pekan olahraga",
        audioToSpeak = "运动会",
        pictureOptions = listOf(
            PictureOption("u46_s7_p2_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u46_s7_p2_q3_pc2_opt2", "pekan olahraga", "", R.drawable.art_sport_fitness, true),
            PictureOption("u46_s7_p2_q3_pc2_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u46_s7_p2_q3_pc2_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u46_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u46_s7_p2_q3_1", "有名", "yǒumíng", "terkenal / masyhur"),
            MatchPairItem("u46_s7_p2_q3_2", "马", "mǎ", "kuda"),
            MatchPairItem("u46_s7_p2_q3_3", "比赛", "bǐsài", "pertandingan / lomba"),
            MatchPairItem("u46_s7_p2_q3_4", "运动会", "yùndònghuì", "pekan olahraga")
        )
    ),
    Exercise(
        id = "u46_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terkenal / masyhur",
        sentenceWithBlank = "有名 (________)",
        targetHanzi = "有名",
        targetPinyin = "yǒumíng",
        correctAnswer = "youming",
        keyboardKeys = listOf("y", "o", "u", "m", "i", "n", "g", "a", "e", "b", "d", "h"),
        audioToSpeak = "有名"
    ),
    Exercise(
        id = "u46_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuda",
        sentenceWithBlank = "马 (________)",
        targetHanzi = "马",
        targetPinyin = "mǎ",
        correctAnswer = "ma",
        keyboardKeys = listOf("m", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "马"
    ),
    Exercise(
        id = "u46_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座城市 因为每年 举办国际 马拉松 比赛而 十分有名",
        targetPinyin = "Zhèzuòchéngshì yīnwèiměinián jǔbànguójì mǎlāsōng bǐsàiér shífēnyǒumíng",
        targetTranslation = "Kota ini sangat terkenal karena setiap tahun menyelenggarakan lomba maraton internasional.",
        options = listOf(
            "Kota ini sangat terkenal karena setiap tahun menyelenggarakan lomba maraton internasional.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kota ini sangat terkenal karena setiap tahun menyelenggarakan lomba maraton internasional.",
        audioToSpeak = "这座城市因为每年举办国际马拉松比赛而十分有名。"
    ),
    Exercise(
        id = "u46_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "去年暑假去 内蒙古 旅游时我 第一次 体验 了骑马",
        targetPinyin = "Qùniánshǔjiàqù Nèiměnggǔ lǚyóushíwǒ dìyīcì tǐyàn leqímǎ",
        targetTranslation = "Liburan musim panas lalu ke Mongolia Dalam saya pertama kali mencoba menunggang kuda.",
        options = listOf(
            "Liburan musim panas lalu ke Mongolia Dalam saya pertama kali mencoba menunggang kuda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Liburan musim panas lalu ke Mongolia Dalam saya pertama kali mencoba menunggang kuda.",
        audioToSpeak = "去年暑假去内蒙古旅游时我第一次体验了骑马。"
    ),
    Exercise(
        id = "u46_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这座城市 因为每年 举办国际 马拉松 比赛而 十分有名",
        targetPinyin = "Zhèzuòchéngshì yīnwèiměinián jǔbànguójì mǎlāsōng bǐsàiér shífēnyǒumíng",
        targetTranslation = "Kota ini sangat terkenal karena setiap tahun menyelenggarakan lomba maraton internasional.",
        sentenceWithBlank = "Kota ini sangat ________ karena setiap tahun menyelenggarakan lomba maraton internasional.",
        options = listOf("pertandingan", "pekan olahraga", "atlet", "terkenal"),
        correctAnswer = "terkenal",
        audioToSpeak = "这座城市因为每年举办国际马拉松比赛而十分有名。"
    ),
    Exercise(
        id = "u46_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kota ini sangat terkenal karena setiap tahun menyelenggarakan lomba maraton internasional.",
        targetHanzi = "这座城市 因为每年 举办国际 马拉松 比赛而 十分有名",
        targetPinyin = "Zhèzuòchéngshì yīnwèiměinián jǔbànguójì mǎlāsōng bǐsàiér shífēnyǒumíng",
        wordChips = listOf("举办国际:jǔbànguójì", "因为每年:yīnwèiměinián", "比赛而:bǐsàiér", "马拉松:mǎlāsōng", "十分有名:shífēnyǒumíng", "这座城市:Zhèzuòchéngshì"),
        correctAnswer = "这座城市,因为每年,举办国际,马拉松,比赛而,十分有名",
        illustrationRes = 0,
        audioToSpeak = "这座城市因为每年举办国际马拉松比赛而十分有名。"
    ),
    Exercise(
        id = "u46_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Liburan musim panas lalu ke Mongolia Dalam saya pertama kali mencoba menunggang kuda.",
        targetHanzi = "去年暑假去 内蒙古 旅游时我 第一次 体验 了骑马",
        targetPinyin = "Qùniánshǔjiàqù Nèiměnggǔ lǚyóushíwǒ dìyīcì tǐyàn leqímǎ",
        wordChips = listOf("了骑马:leqímǎ", "第一次:dìyīcì", "旅游时我:lǚyóushíwǒ", "体验:tǐyàn", "去年暑假去:Qùniánshǔjiàqù", "内蒙古:Nèiměnggǔ"),
        correctAnswer = "去年暑假去,内蒙古,旅游时我,第一次,体验,了骑马",
        audioToSpeak = "去年暑假去内蒙古旅游时我第一次体验了骑马。"
    )
)
