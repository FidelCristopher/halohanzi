package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 258 - Stage 3: Menggambarkan, Membentuk & Mendirikan
 * Kosakata: 描绘 (miáohuì), 塑造 (sùzào), 创立 (chuànglì)
 */

val bab258Stage3Part1Exercises = listOf(
    Exercise(
        id = "u258_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这幅画细腻地描绘了江南水乡的秋景",
        targetPinyin = "Zhèfúhuà xìnìde miáohuì le Jiāngnán shuǐxiāng de qiūjǐng",
        targetTranslation = "Lukisan ini menggambarkan pemandangan musim gugur desa air Jiangnan dengan halus.",
        dialogueSpeakerText = "演员用心塑造了一个令人难忘的角色",
        dialogueSpeakerPinyin = "Yǎnyuán yòngxīn sùzàole yígè lìngrén nánwàng de juésè",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "江南:Jiāngnán", "秋景:qiūjǐng", "描绘:miáohuì", "了:le", "细腻地:xìnìde", "这幅画:Zhèfúhuà", "水乡:shuǐxiāng"),
        correctAnswer = "这幅画,细腻地,描绘,了,江南,水乡,的,秋景",
        audioToSpeak = "这幅画细腻地描绘了江南水乡的秋景。"
    ),
    Exercise(
        id = "u258_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "演员用心塑造了一个令人难忘的角色",
        targetPinyin = "Yǎnyuán yòngxīn sùzàole yígè lìngrén nánwàng de juésè",
        targetTranslation = "Aktor membentuk karakter yang tak terlupakan dengan sepenuh hati.",
        dialogueSpeakerText = "这幅画细腻地描绘了江南水乡的秋景",
        dialogueSpeakerPinyin = "Zhèfúhuà xìnìde miáohuì le Jiāngnán shuǐxiāng de qiūjǐng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("用心:yòngxīn", "难忘:nánwàng", "演员:Yǎnyuán", "令人:lìngrén", "塑造了:sùzàole", "一个:yígè", "的:de", "角色:juésè"),
        correctAnswer = "演员,用心,塑造了,一个,令人,难忘,的,角色",
        audioToSpeak = "演员用心塑造了一个令人难忘的角色。"
    ),
    Exercise(
        id = "u258_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这幅画细腻地描绘了江南水乡的秋景",
        targetPinyin = "Zhèfúhuà xìnìde miáohuì le Jiāngnán shuǐxiāng de qiūjǐng",
        targetTranslation = "Lukisan ini menggambarkan pemandangan musim gugur desa air Jiangnan dengan halus.",
        sentenceWithBlank = "____ 细腻地 描绘 了 江南 水乡 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这幅画:Zhèfúhuà", "秋景:qiūjǐng", "的:de", "江南:Jiāngnán"),
        correctAnswer = "这幅画,秋景",
        audioToSpeak = "这幅画细腻地描绘了江南水乡的秋景。"
    ),
    Exercise(
        id = "u258_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "演员用心塑造了一个令人难忘的角色",
        targetPinyin = "Yǎnyuán yòngxīn sùzàole yígè lìngrén nánwàng de juésè",
        targetTranslation = "Aktor membentuk karakter yang tak terlupakan dengan sepenuh hati.",
        sentenceWithBlank = "____ 用心 塑造了 一个 令人 难忘 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("演员:Yǎnyuán", "角色:juésè", "用心:yòngxīn", "难忘:nánwàng"),
        correctAnswer = "演员,角色",
        audioToSpeak = "演员用心塑造了一个令人难忘的角色。"
    ),
    Exercise(
        id = "u258_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "描绘",
        targetPinyin = "miáohuì",
        targetTranslation = "menggambarkan / melukiskan",
        correctAnswer = "menggambarkan / melukiskan",
        audioToSpeak = "描绘",
        pictureOptions = listOf(
            PictureOption("u258_s3_p1_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u258_s3_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u258_s3_p1_p1_1", "menggambarkan / melukiskan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u258_s3_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u258_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "塑造",
        targetPinyin = "sùzào",
        targetTranslation = "membentuk karakter",
        correctAnswer = "membentuk karakter",
        audioToSpeak = "塑造",
        pictureOptions = listOf(
            PictureOption("u258_s3_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u258_s3_p1_p2_1", "membentuk karakter", "", R.drawable.art_person_single, true),
            PictureOption("u258_s3_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u258_s3_p1_p2_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u258_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绘画",
        targetPinyin = "huìhuà",
        targetTranslation = "seni lukis / melukis",
        correctAnswer = "seni lukis / melukis",
        audioToSpeak = "绘画",
        pictureOptions = listOf(
            PictureOption("u258_s3_p1_q3_pc1_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u258_s3_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u258_s3_p1_q3_pc1_opt1", "seni lukis / melukis", "", R.drawable.art_hobby_painting, true),
            PictureOption("u258_s3_p1_q3_pc1_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u258_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漫画",
        targetPinyin = "mànhuà",
        targetTranslation = "komik / kartun",
        correctAnswer = "komik / kartun",
        audioToSpeak = "漫画",
        pictureOptions = listOf(
            PictureOption("u258_s3_p1_q3_pc2_opt4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u258_s3_p1_q3_pc2_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u258_s3_p1_q3_pc2_opt1", "komik / kartun", "", R.drawable.art_tour_passport, true),
            PictureOption("u258_s3_p1_q3_pc2_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u258_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u258_s3_p1_q3_1", "描绘", "miáohuì", "menggambarkan / melukiskan"),
            MatchPairItem("u258_s3_p1_q3_2", "塑造", "sùzào", "membentuk karakter"),
            MatchPairItem("u258_s3_p1_q3_3", "绘画", "huìhuà", "seni lukis / melukis"),
            MatchPairItem("u258_s3_p1_q3_4", "漫画", "mànhuà", "komik / kartun")
        )
    ),
    Exercise(
        id = "u258_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggambarkan / melukiskan",
        sentenceWithBlank = "描绘 (________)",
        targetHanzi = "描绘",
        targetPinyin = "miáohuì",
        correctAnswer = "miaohui",
        keyboardKeys = listOf("m", "i", "a", "o", "h", "u", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "描绘"
    ),
    Exercise(
        id = "u258_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membentuk karakter",
        sentenceWithBlank = "塑造 (________)",
        targetHanzi = "塑造",
        targetPinyin = "sùzào",
        correctAnswer = "suzao",
        keyboardKeys = listOf("s", "u", "z", "a", "o", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "塑造"
    ),
    Exercise(
        id = "u258_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这幅画 细腻地 描绘 了 江南 水乡 的 秋景",
        targetPinyin = "Zhèfúhuà xìnìde miáohuì le Jiāngnán shuǐxiāng de qiūjǐng",
        targetTranslation = "Lukisan ini menggambarkan pemandangan musim gugur desa air Jiangnan dengan halus.",
        options = listOf(
            "Lukisan ini menggambarkan pemandangan musim gugur desa air Jiangnan dengan halus.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lukisan ini menggambarkan pemandangan musim gugur desa air Jiangnan dengan halus.",
        audioToSpeak = "这幅画细腻地描绘了江南水乡的秋景。"
    ),
    Exercise(
        id = "u258_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "演员 用心 塑造了 一个 令人 难忘 的 角色",
        targetPinyin = "Yǎnyuán yòngxīn sùzàole yígè lìngrén nánwàng de juésè",
        targetTranslation = "Aktor membentuk karakter yang tak terlupakan dengan sepenuh hati.",
        options = listOf(
            "Aktor membentuk karakter yang tak terlupakan dengan sepenuh hati.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Aktor membentuk karakter yang tak terlupakan dengan sepenuh hati.",
        audioToSpeak = "演员用心塑造了一个令人难忘的角色。"
    ),
    Exercise(
        id = "u258_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这幅画 细腻地 描绘 了 江南 水乡 的 秋景",
        targetPinyin = "Zhèfúhuà xìnìde miáohuì le Jiāngnán shuǐxiāng de qiūjǐng",
        targetTranslation = "Lukisan ini menggambarkan pemandangan musim gugur desa air Jiangnan dengan halus.",
        sentenceWithBlank = "Lukisan ini ________ pemandangan musim gugur desa air Jiangnan dengan halus.",
        options = listOf("menggambarkan", "kaligrafi dan lukisan", "seni lukis", "komik"),
        correctAnswer = "menggambarkan",
        audioToSpeak = "这幅画细腻地描绘了江南水乡的秋景。"
    ),
    Exercise(
        id = "u258_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lukisan ini menggambarkan pemandangan musim gugur desa air Jiangnan dengan halus.",
        targetHanzi = "这幅画 细腻地 描绘 了 江南 水乡 的 秋景",
        targetPinyin = "Zhèfúhuà xìnìde miáohuì le Jiāngnán shuǐxiāng de qiūjǐng",
        wordChips = listOf("的:de", "江南:Jiāngnán", "秋景:qiūjǐng", "描绘:miáohuì", "了:le", "细腻地:xìnìde", "这幅画:Zhèfúhuà", "水乡:shuǐxiāng"),
        correctAnswer = "这幅画,细腻地,描绘,了,江南,水乡,的,秋景",
        illustrationRes = 0,
        audioToSpeak = "这幅画细腻地描绘了江南水乡的秋景。"
    ),
    Exercise(
        id = "u258_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Aktor membentuk karakter yang tak terlupakan dengan sepenuh hati.",
        targetHanzi = "演员 用心 塑造了 一个 令人 难忘 的 角色",
        targetPinyin = "Yǎnyuán yòngxīn sùzàole yígè lìngrén nánwàng de juésè",
        wordChips = listOf("用心:yòngxīn", "难忘:nánwàng", "演员:Yǎnyuán", "令人:lìngrén", "塑造了:sùzàole", "一个:yígè", "的:de", "角色:juésè"),
        correctAnswer = "演员,用心,塑造了,一个,令人,难忘,的,角色",
        audioToSpeak = "演员用心塑造了一个令人难忘的角色。"
    )
)

val bab258Stage3Part2Exercises = listOf(
    Exercise(
        id = "u258_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "塑造",
        targetPinyin = "sùzào",
        targetTranslation = "membentuk karakter",
        correctAnswer = "membentuk karakter",
        audioToSpeak = "塑造",
        pictureOptions = listOf(
            PictureOption("u258_s3_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u258_s3_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u258_s3_p2_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u258_s3_p2_p1_1", "membentuk karakter", "", R.drawable.art_person_single, true)
        )
    ),
    Exercise(
        id = "u258_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创立",
        targetPinyin = "chuànglì",
        targetTranslation = "mendirikan merek/lembaga",
        correctAnswer = "mendirikan merek/lembaga",
        audioToSpeak = "创立",
        pictureOptions = listOf(
            PictureOption("u258_s3_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u258_s3_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u258_s3_p2_p2_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u258_s3_p2_p2_1", "mendirikan merek/lembaga", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u258_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绘画",
        targetPinyin = "huìhuà",
        targetTranslation = "seni lukis / melukis",
        correctAnswer = "seni lukis / melukis",
        audioToSpeak = "绘画",
        pictureOptions = listOf(
            PictureOption("u258_s3_p2_q3_pc1_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u258_s3_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u258_s3_p2_q3_pc1_opt1", "seni lukis / melukis", "", R.drawable.art_hobby_painting, true),
            PictureOption("u258_s3_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u258_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漫画",
        targetPinyin = "mànhuà",
        targetTranslation = "komik / kartun",
        correctAnswer = "komik / kartun",
        audioToSpeak = "漫画",
        pictureOptions = listOf(
            PictureOption("u258_s3_p2_q3_pc2_opt2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u258_s3_p2_q3_pc2_opt4", "komik / kartun", "", R.drawable.art_tour_passport, true),
            PictureOption("u258_s3_p2_q3_pc2_opt3", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u258_s3_p2_q3_pc2_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u258_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u258_s3_p2_q3_1", "塑造", "sùzào", "membentuk karakter"),
            MatchPairItem("u258_s3_p2_q3_2", "创立", "chuànglì", "mendirikan merek/lembaga"),
            MatchPairItem("u258_s3_p2_q3_3", "绘画", "huìhuà", "seni lukis / melukis"),
            MatchPairItem("u258_s3_p2_q3_4", "漫画", "mànhuà", "komik / kartun")
        )
    ),
    Exercise(
        id = "u258_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membentuk karakter",
        sentenceWithBlank = "塑造 (________)",
        targetHanzi = "塑造",
        targetPinyin = "sùzào",
        correctAnswer = "suzao",
        keyboardKeys = listOf("s", "u", "z", "a", "o", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "塑造"
    ),
    Exercise(
        id = "u258_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendirikan merek/lembaga",
        sentenceWithBlank = "创立 (________)",
        targetHanzi = "创立",
        targetPinyin = "chuànglì",
        correctAnswer = "chuangli",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "l", "i", "e", "o", "b", "d"),
        audioToSpeak = "创立"
    ),
    Exercise(
        id = "u258_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 运动 品牌 创立 于 三十 年 前",
        targetPinyin = "Zhège yùndòng pǐnpái chuànglì yú sānshí nián qián",
        targetTranslation = "Merek olahraga ini didirikan tiga puluh tahun yang lalu.",
        options = listOf(
            "Merek olahraga ini didirikan tiga puluh tahun yang lalu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Merek olahraga ini didirikan tiga puluh tahun yang lalu.",
        audioToSpeak = "这个运动品牌创立于三十年前。"
    ),
    Exercise(
        id = "u258_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "运动 不仅 强身健体 还 能 塑造 良好 体型",
        targetPinyin = "Yùndòng bùjǐn qiángshēnjiàntǐ hái néng sùzào liánghǎo tǐxíng",
        targetTranslation = "Olahraga tidak hanya menyehatkan, tapi juga membentuk postur tubuh ideal.",
        options = listOf(
            "Olahraga tidak hanya menyehatkan, tapi juga membentuk postur tubuh ideal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Olahraga tidak hanya menyehatkan, tapi juga membentuk postur tubuh ideal.",
        audioToSpeak = "运动不仅强身健体还能塑造良好体型。"
    ),
    Exercise(
        id = "u258_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这个 运动 品牌 创立 于 三十 年 前",
        targetPinyin = "Zhège yùndòng pǐnpái chuànglì yú sānshí nián qián",
        targetTranslation = "Merek olahraga ini didirikan tiga puluh tahun yang lalu.",
        sentenceWithBlank = "Arti dari 「塑造」 adalah ________.",
        options = listOf("seni lukis", "membentuk karakter", "komik", "kaligrafi dan lukisan"),
        correctAnswer = "membentuk karakter",
        audioToSpeak = "这个运动品牌创立于三十年前。"
    ),
    Exercise(
        id = "u258_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Merek olahraga ini didirikan tiga puluh tahun yang lalu.",
        targetHanzi = "这个 运动 品牌 创立 于 三十 年 前",
        targetPinyin = "Zhège yùndòng pǐnpái chuànglì yú sānshí nián qián",
        wordChips = listOf("创立:chuànglì", "于:yú", "运动:yùndòng", "这个:Zhège", "品牌:pǐnpái", "前:qián", "年:nián", "三十:sānshí"),
        correctAnswer = "这个,运动,品牌,创立,于,三十,年,前",
        illustrationRes = 0,
        audioToSpeak = "这个运动品牌创立于三十年前。"
    ),
    Exercise(
        id = "u258_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Olahraga tidak hanya menyehatkan, tapi juga membentuk postur tubuh ideal.",
        targetHanzi = "运动 不仅 强身健体 还 能 塑造 良好 体型",
        targetPinyin = "Yùndòng bùjǐn qiángshēnjiàntǐ hái néng sùzào liánghǎo tǐxíng",
        wordChips = listOf("运动:Yùndòng", "不仅:bùjǐn", "体型:tǐxíng", "塑造:sùzào", "强身健体:qiángshēnjiàntǐ", "能:néng", "良好:liánghǎo", "还:hái"),
        correctAnswer = "运动,不仅,强身健体,还,能,塑造,良好,体型",
        audioToSpeak = "运动不仅强身健体还能塑造良好体型。"
    )
)
