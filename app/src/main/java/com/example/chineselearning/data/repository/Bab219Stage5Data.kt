package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab219Stage5Part1Exercises = listOf(
    Exercise(
        id = "u219_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "姐姐勤奋好学是我心目中的好榜样",
        targetPinyin = "Jiějie qínfèn hàoxué shì wǒ xīnmù zhōng de hǎo bǎngyàng",
        targetTranslation = "Kakak rajin belajar, dia panutan baik di mata saya.",
        dialogueSpeakerText = "学习要主动思考不能总是被动接受",
        dialogueSpeakerPinyin = "Xuéxí yào zhǔdòng sīkǎo bùnéng zǒngshì bèidòng jiēshòu",
        dialogueBlankIsFirst = true,
        wordChips = listOf("勤奋:qínfèn", "心目:xīnmù", "好:hǎo", "我:wǒ", "榜样:bǎngyàng", "的:de", "姐姐:Jiějie", "好学:hàoxué", "是:shì", "中:zhōng"),
        correctAnswer = "姐姐,勤奋,好学,是,我,心目,中,的,好,榜样",
        audioToSpeak = "姐姐勤奋好学是我心目中的好榜样"
    ),
    Exercise(
        id = "u219_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "学习要主动思考不能总是被动接受",
        targetPinyin = "Xuéxí yào zhǔdòng sīkǎo bùnéng zǒngshì bèidòng jiēshòu",
        targetTranslation = "Belajar harus aktif berpikir, jangan selalu pasif menerima.",
        dialogueSpeakerText = "姐姐勤奋好学是我心目中的好榜样",
        dialogueSpeakerPinyin = "Jiějie qínfèn hàoxué shì wǒ xīnmù zhōng de hǎo bǎngyàng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("总是:zǒngshì", "主动:zhǔdòng", "学习:Xuéxí", "接受:jiēshòu", "思考:sīkǎo", "被动:bèidòng", "要:yào", "不能:bùnéng"),
        correctAnswer = "学习,要,主动,思考,不能,总是,被动,接受",
        audioToSpeak = "学习要主动思考不能总是被动接受"
    ),
    Exercise(
        id = "u219_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "姐姐勤奋好学是我心目中的好榜样",
        targetPinyin = "Jiějie qínfèn hàoxué shì wǒ xīnmù zhōng de hǎo bǎngyàng",
        targetTranslation = "Kakak rajin belajar, dia panutan baik di mata saya.",
        sentenceWithBlank = "____ 勤奋 好学 是 我 心目 中 的 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("姐姐:Jiějie", "榜样:bǎngyàng", "勤奋:qínfèn", "心目:xīnmù"),
        correctAnswer = "姐姐,榜样",
        audioToSpeak = "姐姐勤奋好学是我心目中的好榜样"
    ),
    Exercise(
        id = "u219_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "学习要主动思考不能总是被动接受",
        targetPinyin = "Xuéxí yào zhǔdòng sīkǎo bùnéng zǒngshì bèidòng jiēshòu",
        targetTranslation = "Belajar harus aktif berpikir, jangan selalu pasif menerima.",
        sentenceWithBlank = "____ 要 主动 思考 不能 总是 被动 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("学习:Xuéxí", "接受:jiēshòu", "总是:zǒngshì", "主动:zhǔdòng"),
        correctAnswer = "学习,接受",
        audioToSpeak = "学习要主动思考不能总是被动接受"
    ),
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
            PictureOption("u219_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u219_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u219_s5_p1_opt1_1", "teladan / panutan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u219_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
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
            PictureOption("u219_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u219_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u219_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u219_s5_p1_opt2_1", "pasif", "", R.drawable.art_nature_bird, true)
        )
    ),

    Exercise(
        id = "u219_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冲动",
        targetPinyin = "chōngdòng",
        targetTranslation = "impulsif / terbawa emosi",
        correctAnswer = "impulsif / terbawa emosi",
        audioToSpeak = "冲动",
        pictureOptions = listOf(
            PictureOption("u219_s5_p1_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u219_s5_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u219_s5_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u219_s5_p1_q3_pc1_opt1", "impulsif / terbawa emosi", "", R.drawable.art_nature_bird, true)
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
        wordChips = listOf("勤奋:qínfèn", "心目:xīnmù", "好:hǎo", "我:wǒ", "榜样:bǎngyàng", "的:de", "姐姐:Jiějie", "好学:hàoxué", "是:shì", "中:zhōng"),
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
        wordChips = listOf("总是:zǒngshì", "主动:zhǔdòng", "学习:Xuéxí", "接受:jiēshòu", "思考:sīkǎo", "被动:bèidòng", "要:yào", "不能:bùnéng"),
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
            PictureOption("u219_s5_p2_opt1_1", "pasif", "", R.drawable.art_nature_bird, true),
            PictureOption("u219_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u219_s5_p2_opt1_4", "burung", "", R.drawable.art_food_cake, false),
            PictureOption("u219_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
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
            PictureOption("u219_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u219_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u219_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u219_s5_p2_opt2_1", "impulsif / terbawa emosi", "", R.drawable.art_nature_bird, true)
        )
    ),

    Exercise(
        id = "u219_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "榜样",
        targetPinyin = "bǎngyàng",
        targetTranslation = "teladan / panutan",
        correctAnswer = "teladan / panutan",
        audioToSpeak = "榜样",
        pictureOptions = listOf(
            PictureOption("u219_s5_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u219_s5_p2_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u219_s5_p2_q3_pc1_opt4", "teladan / panutan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u219_s5_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false)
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
        wordChips = listOf("要:yào", "买:Mǎi", "消费:xiāofèi", "别:bié", "千万:qiānwàn", "冲动:chōngdòng", "时:shí", "理性:lǐxìng", "东西:dōngxi"),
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
        wordChips = listOf("几:jǐ", "避免:bìmiǎn", "分钟:fēnzhōng", "先:xiān", "争执:zhēngzhí", "冲动:chōngdòng", "冷静:lěngjìng", "遇到:Yùdào"),
        correctAnswer = "遇到,争执,先,冷静,几,分钟,避免,冲动",
        audioToSpeak = "遇到争执先冷静几分钟避免冲动"
    )
)
