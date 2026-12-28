package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab219Stage5Part1Exercises = listOf(
    Exercise(
        id = "u219_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "榜样",
        targetPinyin = "bǎngyàng",
        targetTranslation = "teladan / panutan",
        correctAnswer = "teladan / panutan",
        audioToSpeak = "榜样",
        pictureOptions = listOf(
            PictureOption("u219_s5_p1_opt1_1", "teladan / panutan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u219_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u219_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u219_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u219_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "被动",
        targetPinyin = "bèidòng",
        targetTranslation = "pasif",
        correctAnswer = "pasif",
        audioToSpeak = "被动",
        pictureOptions = listOf(
            PictureOption("u219_s5_p1_opt2_1", "pasif", "", R.drawable.art_hobby_painting, true),
            PictureOption("u219_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u219_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u219_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u219_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u219_s5_p1_m3_1", "榜样", "bǎngyàng", "teladan / panutan"),
            MatchPairItem("u219_s5_p1_m3_2", "被动", "bèidòng", "pasif"),
            MatchPairItem("u219_s5_p1_m3_3", "冲动", "chōngdòng", "impulsif / terbawa emosi")
        )
    ),

    Exercise(
        id = "u219_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teladan / panutan",
        sentenceWithBlank = "榜样 (________)",
        targetHanzi = "榜样",
        targetPinyin = "bǎngyàng",
        correctAnswer = "bangyang",
        keyboardKeys = listOf("b", "a", "n", "g", "y", "e", "i", "o", "u", "h", "s", "t"),
        audioToSpeak = "榜样"
    ),

    Exercise(
        id = "u219_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasif",
        sentenceWithBlank = "被动 (________)",
        targetHanzi = "被动",
        targetPinyin = "bèidòng",
        correctAnswer = "beidong",
        keyboardKeys = listOf("b", "e", "i", "d", "o", "n", "g", "a", "u", "h", "s", "t"),
        audioToSpeak = "被动"
    ),

    Exercise(
        id = "u219_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐 勤奋 好学 是 我 心目 中 的 好 榜样",
        targetPinyin = "Jiějie qínfèn hàoxué shì wǒ xīnmù zhōng de hǎo bǎngyàng",
        targetTranslation = "Kakak rajin belajar, dia panutan baik di mata saya.",
        correctAnswer = "Kakak rajin belajar, dia panutan baik di mata saya.",
        audioToSpeak = "姐姐勤奋好学是我心目中的好榜样",
        options = listOf(
            "Kakak rajin belajar, dia panutan baik di mata saya.",
            "Memancing selain merilekskan hati juga melatih kesabaran.",
            "Meski pekerjaan sibuk dia tetap rutin olahraga tiga kali seminggu.",
            "Beberapa tahun ini pertukaran budaya kedua negara sangat intens."
        )
    ),

    Exercise(
        id = "u219_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学习 要 主动 思考 不能 总是 被动 接受",
        targetPinyin = "Xuéxí yào zhǔdòng sīkǎo bùnéng zǒngshì bèidòng jiēshòu",
        targetTranslation = "Belajar harus aktif berpikir, jangan selalu pasif menerima.",
        correctAnswer = "Belajar harus aktif berpikir, jangan selalu pasif menerima.",
        illustrationRes = 0,
        audioToSpeak = "学习要主动思考不能总是被动接受",
        options = listOf(
            "Belajar harus aktif berpikir, jangan selalu pasif menerima.",
            "Saat berbelanja harus rasional, jangan belanja impulsif.",
            "Saat berselisih tenangkan diri beberapa menit agar tidak impulsif.",
            "Panduan penerimaan mahasiswa musim gugur kampus ini sudah diumumkan."
        )
    ),

    Exercise(
        id = "u219_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak rajin belajar, dia panutan baik di mata saya.",
        targetHanzi = "姐姐 勤奋 好学 是 我 心目 中 的 好 榜样",
        targetPinyin = "Jiějie qínfèn hàoxué shì wǒ xīnmù zhōng de hǎo bǎngyàng",
        wordChips = listOf("姐姐:Jiějie", "勤奋:qínfèn", "好学:hàoxué", "是:shì", "我:wǒ", "心目:xīnmù", "中:zhōng", "的:de", "好:hǎo", "榜样:bǎngyàng"),
        correctAnswer = "姐姐,勤奋,好学,是,我,心目,中,的,好,榜样",
        illustrationRes = 0,
        audioToSpeak = "姐姐勤奋好学是我心目中的好榜样"
    ),

    Exercise(
        id = "u219_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Belajar harus aktif berpikir, jangan selalu pasif menerima.",
        targetHanzi = "学习 要 主动 思考 不能 总是 被动 接受",
        targetPinyin = "Xuéxí yào zhǔdòng sīkǎo bùnéng zǒngshì bèidòng jiēshòu",
        wordChips = listOf("学习:Xuéxí", "要:yào", "主动:zhǔdòng", "思考:sīkǎo", "不能:bùnéng", "总是:zǒngshì", "被动:bèidòng", "接受:jiēshòu"),
        correctAnswer = "学习,要,主动,思考,不能,总是,被动,接受",
        audioToSpeak = "学习要主动思考不能总是被动接受"
    )
)

val bab219Stage5Part2Exercises = listOf(
    Exercise(
        id = "u219_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "被动",
        targetPinyin = "bèidòng",
        targetTranslation = "pasif",
        correctAnswer = "pasif",
        audioToSpeak = "被动",
        pictureOptions = listOf(
            PictureOption("u219_s5_p2_opt1_1", "pasif", "", R.drawable.art_cal_today, true),
            PictureOption("u219_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u219_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u219_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u219_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冲动",
        targetPinyin = "chōngdòng",
        targetTranslation = "impulsif / terbawa emosi",
        correctAnswer = "impulsif / terbawa emosi",
        audioToSpeak = "冲动",
        pictureOptions = listOf(
            PictureOption("u219_s5_p2_opt2_1", "impulsif / terbawa emosi", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u219_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u219_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u219_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u219_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u219_s5_p2_m3_1", "榜样", "bǎngyàng", "teladan / panutan"),
            MatchPairItem("u219_s5_p2_m3_2", "被动", "bèidòng", "pasif"),
            MatchPairItem("u219_s5_p2_m3_3", "冲动", "chōngdòng", "impulsif / terbawa emosi")
        )
    ),

    Exercise(
        id = "u219_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasif",
        sentenceWithBlank = "被动 (________)",
        targetHanzi = "被动",
        targetPinyin = "bèidòng",
        correctAnswer = "beidong",
        keyboardKeys = listOf("b", "e", "i", "d", "o", "n", "g", "a", "u", "h", "s", "t"),
        audioToSpeak = "被动"
    ),

    Exercise(
        id = "u219_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "impulsif / terbawa emosi",
        sentenceWithBlank = "冲动 (________)",
        targetHanzi = "冲动",
        targetPinyin = "chōngdòng",
        correctAnswer = "chongdong",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "d", "a", "e", "i", "u", "s", "t"),
        audioToSpeak = "冲动"
    ),

    Exercise(
        id = "u219_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "买 东西 时 要 理性 千万 别 冲动 消费",
        targetPinyin = "Mǎi dōngxi shí yào lǐxìng qiānwàn bié chōngdòng xiāofèi",
        targetTranslation = "Saat berbelanja harus rasional, jangan belanja impulsif.",
        correctAnswer = "Saat berbelanja harus rasional, jangan belanja impulsif.",
        audioToSpeak = "买东西时要理性千万别冲动消费",
        options = listOf(
            "Saat berbelanja harus rasional, jangan belanja impulsif.",
            "Meski pekerjaan sibuk dia tetap rutin olahraga tiga kali seminggu.",
            "Beberapa tahun ini pertukaran budaya kedua negara sangat intens.",
            "Bertahun-tahun tak jumpa dia masih tetap menjaga semangat dulunya."
        )
    ),

    Exercise(
        id = "u219_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "遇到 争执 先 冷静 几 分钟 避免 冲动",
        targetPinyin = "Yùdào zhēngzhí xiān lěngjìng jǐ fēnzhōng bìmiǎn chōngdòng",
        targetTranslation = "Saat berselisih tenangkan diri beberapa menit agar tidak impulsif.",
        correctAnswer = "Saat berselisih tenangkan diri beberapa menit agar tidak impulsif.",
        illustrationRes = 0,
        audioToSpeak = "遇到争执先冷静几分钟避免冲动",
        options = listOf(
            "Saat berselisih tenangkan diri beberapa menit agar tidak impulsif.",
            "Saat berbelanja harus rasional, jangan belanja impulsif.",
            "Panduan penerimaan mahasiswa musim gugur kampus ini sudah diumumkan.",
            "Demi meningkatkan speaking Inggris dia ikut kelas les akhir pekan."
        )
    ),

    Exercise(
        id = "u219_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat berbelanja harus rasional, jangan belanja impulsif.",
        targetHanzi = "买 东西 时 要 理性 千万 别 冲动 消费",
        targetPinyin = "Mǎi dōngxi shí yào lǐxìng qiānwàn bié chōngdòng xiāofèi",
        wordChips = listOf("买:Mǎi", "东西:dōngxi", "时:shí", "要:yào", "理性:lǐxìng", "千万:qiānwàn", "别:bié", "冲动:chōngdòng", "消费:xiāofèi"),
        correctAnswer = "买,东西,时,要,理性,千万,别,冲动,消费",
        illustrationRes = 0,
        audioToSpeak = "买东西时要理性千万别冲动消费"
    ),

    Exercise(
        id = "u219_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat berselisih tenangkan diri beberapa menit agar tidak impulsif.",
        targetHanzi = "遇到 争执 先 冷静 几 分钟 避免 冲动",
        targetPinyin = "Yùdào zhēngzhí xiān lěngjìng jǐ fēnzhōng bìmiǎn chōngdòng",
        wordChips = listOf("遇到:Yùdào", "争执:zhēngzhí", "先:xiān", "冷静:lěngjìng", "几:jǐ", "分钟:fēnzhōng", "避免:bìmiǎn", "冲动:chōngdòng"),
        correctAnswer = "遇到,争执,先,冷静,几,分钟,避免,冲动",
        audioToSpeak = "遇到争执先冷静几分钟避免冲动"
    )
)
