package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab211Stage4Part1Exercises = listOf(
    Exercise(
        id = "u211_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这场趣味运动会让大家笑声不断",
        targetPinyin = "Zhè chǎng qùwèi yùndònghuì ràng dàjiā xiàoshēng búduàn",
        targetTranslation = "Pekan olahraga seru ini membuat semua tertawa terus.",
        dialogueSpeakerText = "给房间添一盆绿植就不会显得单调",
        dialogueSpeakerPinyin = "Gěi fángjiān tiān yì pén lǜzhí jiù búhuì xiǎnde dāndiào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("运动会:yùndònghuì", "趣味:qùwèi", "笑声:xiàoshēng", "场:chǎng", "这:Zhè", "不断:búduàn", "大家:dàjiā", "让:ràng"),
        correctAnswer = "这,场,趣味,运动会,让,大家,笑声,不断",
        audioToSpeak = "这场趣味运动会让大家笑声不断"
    ),
    Exercise(
        id = "u211_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "给房间添一盆绿植就不会显得单调",
        targetPinyin = "Gěi fángjiān tiān yì pén lǜzhí jiù búhuì xiǎnde dāndiào",
        targetTranslation = "Tambahkan pot tanaman hijau agar kamar tidak terlihat monoton.",
        dialogueSpeakerText = "这场趣味运动会让大家笑声不断",
        dialogueSpeakerPinyin = "Zhè chǎng qùwèi yùndònghuì ràng dàjiā xiàoshēng búduàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("显得:xiǎnde", "不会:búhuì", "盆:pén", "添:tiān", "绿植:lǜzhí", "就:jiù", "一:yì", "单调:dāndiào", "给:Gěi", "房间:fángjiān"),
        correctAnswer = "给,房间,添,一,盆,绿植,就,不会,显得,单调",
        audioToSpeak = "给房间添一盆绿植就不会显得单调"
    ),
    Exercise(
        id = "u211_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这场趣味运动会让大家笑声不断",
        targetPinyin = "Zhè chǎng qùwèi yùndònghuì ràng dàjiā xiàoshēng búduàn",
        targetTranslation = "Pekan olahraga seru ini membuat semua tertawa terus.",
        sentenceWithBlank = "____ 场 趣味 运动会 让 大家 笑声 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "不断:búduàn", "运动会:yùndònghuì", "趣味:qùwèi"),
        correctAnswer = "这,不断",
        audioToSpeak = "这场趣味运动会让大家笑声不断"
    ),
    Exercise(
        id = "u211_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "给房间添一盆绿植就不会显得单调",
        targetPinyin = "Gěi fángjiān tiān yì pén lǜzhí jiù búhuì xiǎnde dāndiào",
        targetTranslation = "Tambahkan pot tanaman hijau agar kamar tidak terlihat monoton.",
        sentenceWithBlank = "____ 房间 添 一 盆 绿植 就 不会 显得 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("给:Gěi", "单调:dāndiào", "显得:xiǎnde", "不会:búhuì"),
        correctAnswer = "给,单调",
        audioToSpeak = "给房间添一盆绿植就不会显得单调"
    ),
    Exercise(
        id = "u211_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "趣味",
        targetPinyin = "qùwèi",
        targetTranslation = "keseruan / daya tarik",
        correctAnswer = "keseruan / daya tarik",
        audioToSpeak = "趣味",
        pictureOptions = listOf(
            PictureOption("u211_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u211_s4_p1_opt1_1", "keseruan / daya tarik", "", R.drawable.art_food_restaurant, true),
            PictureOption("u211_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u211_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u211_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "单调",
        targetPinyin = "dāndiào",
        targetTranslation = "monoton / membosankan",
        correctAnswer = "monoton / membosankan",
        audioToSpeak = "单调",
        pictureOptions = listOf(
            PictureOption("u211_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u211_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u211_s4_p1_opt2_1", "monoton / membosankan", "", R.drawable.art_expr_sigh, true),
            PictureOption("u211_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u211_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "题材",
        targetPinyin = "tícái",
        targetTranslation = "tema / topik karya",
        correctAnswer = "tema / topik karya",
        audioToSpeak = "题材",
        pictureOptions = listOf(
            PictureOption("u211_s4_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u211_s4_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u211_s4_p1_q3_pc1_opt2", "tema / topik karya", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u211_s4_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u211_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u211_s4_p1_m3_1", "趣味", "qùwèi", "keseruan / daya tarik"),
            MatchPairItem("u211_s4_p1_m3_2", "单调", "dāndiào", "monoton / membosankan"),
            MatchPairItem("u211_s4_p1_m3_3", "题材", "tícái", "tema / topik karya")
        )
    ),

    Exercise(
        id = "u211_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keseruan / daya tarik",
        sentenceWithBlank = "趣味 (________)",
        targetHanzi = "趣味",
        targetPinyin = "qùwèi",
        correctAnswer = "quwei",
        keyboardKeys = listOf("q", "u", "w", "e", "i", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "趣味"
    ),

    Exercise(
        id = "u211_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "monoton / membosankan",
        sentenceWithBlank = "单调 (________)",
        targetHanzi = "单调",
        targetPinyin = "dāndiào",
        correctAnswer = "dandiao",
        keyboardKeys = listOf("d", "a", "n", "i", "o", "e", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "单调"
    ),

    Exercise(
        id = "u211_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 场 趣味 运动会 让 大家 笑声 不断",
        targetPinyin = "Zhè chǎng qùwèi yùndònghuì ràng dàjiā xiàoshēng búduàn",
        targetTranslation = "Pekan olahraga seru ini membuat semua tertawa terus.",
        correctAnswer = "Pekan olahraga seru ini membuat semua tertawa terus.",
        audioToSpeak = "这场趣味运动会让大家笑声不断",
        options = listOf(
            "Pekan olahraga seru ini membuat semua tertawa terus.",
            "Di kebun bermekaran tulip berwarna cerah.",
            "Kedua foto ini membentuk kontras yang sangat jelas.",
            "Suasana hari raya di jalan tua sangat kental."
        )
    ),

    Exercise(
        id = "u211_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "给 房间 添 一 盆 绿植 就 不会 显得 单调",
        targetPinyin = "Gěi fángjiān tiān yì pén lǜzhí jiù búhuì xiǎnde dāndiào",
        targetTranslation = "Tambahkan pot tanaman hijau agar kamar tidak terlihat monoton.",
        correctAnswer = "Tambahkan pot tanaman hijau agar kamar tidak terlihat monoton.",
        illustrationRes = 0,
        audioToSpeak = "给房间添一盆绿植就不会显得单调",
        options = listOf(
            "Tambahkan pot tanaman hijau agar kamar tidak terlihat monoton.",
            "Cara guru mengajar penuh keseruan, semua murid suka menyimak.",
            "Mendengarkan musik adalah cara bagus mengatur emosi.",
            "Sistem jaminan kesehatan kota ini sangat lengkap."
        )
    ),

    Exercise(
        id = "u211_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pekan olahraga seru ini membuat semua tertawa terus.",
        targetHanzi = "这 场 趣味 运动会 让 大家 笑声 不断",
        targetPinyin = "Zhè chǎng qùwèi yùndònghuì ràng dàjiā xiàoshēng búduàn",
        wordChips = listOf("运动会:yùndònghuì", "趣味:qùwèi", "笑声:xiàoshēng", "场:chǎng", "这:Zhè", "不断:búduàn", "大家:dàjiā", "让:ràng"),
        correctAnswer = "这,场,趣味,运动会,让,大家,笑声,不断",
        illustrationRes = 0,
        audioToSpeak = "这场趣味运动会让大家笑声不断"
    ),

    Exercise(
        id = "u211_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tambahkan pot tanaman hijau agar kamar tidak terlihat monoton.",
        targetHanzi = "给 房间 添 一 盆 绿植 就 不会 显得 单调",
        targetPinyin = "Gěi fángjiān tiān yì pén lǜzhí jiù búhuì xiǎnde dāndiào",
        wordChips = listOf("显得:xiǎnde", "不会:búhuì", "盆:pén", "添:tiān", "绿植:lǜzhí", "就:jiù", "一:yì", "单调:dāndiào", "给:Gěi", "房间:fángjiān"),
        correctAnswer = "给,房间,添,一,盆,绿植,就,不会,显得,单调",
        audioToSpeak = "给房间添一盆绿植就不会显得单调"
    )
)

val bab211Stage4Part2Exercises = listOf(
    Exercise(
        id = "u211_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "单调",
        targetPinyin = "dāndiào",
        targetTranslation = "monoton / membosankan",
        correctAnswer = "monoton / membosankan",
        audioToSpeak = "单调",
        pictureOptions = listOf(
            PictureOption("u211_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u211_s4_p2_opt1_1", "monoton / membosankan", "", R.drawable.art_expr_sigh, true),
            PictureOption("u211_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u211_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u211_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "题材",
        targetPinyin = "tícái",
        targetTranslation = "tema / topik karya",
        correctAnswer = "tema / topik karya",
        audioToSpeak = "题材",
        pictureOptions = listOf(
            PictureOption("u211_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u211_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u211_s4_p2_opt2_1", "tema / topik karya", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u211_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u211_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "趣味",
        targetPinyin = "qùwèi",
        targetTranslation = "keseruan / daya tarik",
        correctAnswer = "keseruan / daya tarik",
        audioToSpeak = "趣味",
        pictureOptions = listOf(
            PictureOption("u211_s4_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u211_s4_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u211_s4_p2_q3_pc1_opt3", "keseruan / daya tarik", "", R.drawable.art_food_restaurant, true),
            PictureOption("u211_s4_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u211_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u211_s4_p2_m3_1", "趣味", "qùwèi", "keseruan / daya tarik"),
            MatchPairItem("u211_s4_p2_m3_2", "单调", "dāndiào", "monoton / membosankan"),
            MatchPairItem("u211_s4_p2_m3_3", "题材", "tícái", "tema / topik karya")
        )
    ),

    Exercise(
        id = "u211_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "monoton / membosankan",
        sentenceWithBlank = "单调 (________)",
        targetHanzi = "单调",
        targetPinyin = "dāndiào",
        correctAnswer = "dandiao",
        keyboardKeys = listOf("d", "a", "n", "i", "o", "e", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "单调"
    ),

    Exercise(
        id = "u211_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tema / topik karya",
        sentenceWithBlank = "题材 (________)",
        targetHanzi = "题材",
        targetPinyin = "tícái",
        correctAnswer = "ticai",
        keyboardKeys = listOf("t", "i", "c", "a", "e", "o", "u", "n", "g", "h", "s", "l"),
        audioToSpeak = "题材"
    ),

    Exercise(
        id = "u211_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这部 电影 的 题材 非常 新颖 贴近 现实",
        targetPinyin = "Zhèbù diànyǐng de tícái fēicháng xīnyǐng tiējìn xiànshí",
        targetTranslation = "Tema film ini sangat segar dan dekat dengan kenyataan.",
        correctAnswer = "Tema film ini sangat segar dan dekat dengan kenyataan.",
        audioToSpeak = "这部电影的题材非常新颖贴近现实",
        options = listOf(
            "Tema film ini sangat segar dan dekat dengan kenyataan.",
            "Kedua foto ini membentuk kontras yang sangat jelas.",
            "Suasana hari raya di jalan tua sangat kental.",
            "Pekan olahraga seru ini membuat semua tertawa terus."
        )
    ),

    Exercise(
        id = "u211_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "老师 讲课 充满 趣味 同学们 都 很 爱 听",
        targetPinyin = "Lǎoshī jiǎngkè chōngmǎn qùwèi tóngxuémen dōu hěn ài tīng",
        targetTranslation = "Cara guru mengajar penuh keseruan, semua murid suka menyimak.",
        correctAnswer = "Cara guru mengajar penuh keseruan, semua murid suka menyimak.",
        illustrationRes = 0,
        audioToSpeak = "老师讲课充满趣味同学们都很爱听",
        options = listOf(
            "Cara guru mengajar penuh keseruan, semua murid suka menyimak.",
            "Mendengarkan musik adalah cara bagus mengatur emosi.",
            "Sistem jaminan kesehatan kota ini sangat lengkap.",
            "Setelah pensiun orang tua berencana menikmati hari tua di tempat hangat."
        )
    ),

    Exercise(
        id = "u211_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tema film ini sangat segar dan dekat dengan kenyataan.",
        targetHanzi = "这部 电影 的 题材 非常 新颖 贴近 现实",
        targetPinyin = "Zhèbù diànyǐng de tícái fēicháng xīnyǐng tiējìn xiànshí",
        wordChips = listOf("题材:tícái", "非常:fēicháng", "新颖:xīnyǐng", "这部:Zhèbù", "的:de", "贴近:tiējìn", "现实:xiànshí", "电影:diànyǐng"),
        correctAnswer = "这部,电影,的,题材,非常,新颖,贴近,现实",
        illustrationRes = 0,
        audioToSpeak = "这部电影的题材非常新颖贴近现实"
    ),

    Exercise(
        id = "u211_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cara guru mengajar penuh keseruan, semua murid suka menyimak.",
        targetHanzi = "老师 讲课 充满 趣味 同学们 都 很 爱 听",
        targetPinyin = "Lǎoshī jiǎngkè chōngmǎn qùwèi tóngxuémen dōu hěn ài tīng",
        wordChips = listOf("趣味:qùwèi", "老师:Lǎoshī", "充满:chōngmǎn", "很:hěn", "讲课:jiǎngkè", "同学们:tóngxuémen", "都:dōu", "听:tīng", "爱:ài"),
        correctAnswer = "老师,讲课,充满,趣味,同学们,都,很,爱,听",
        audioToSpeak = "老师讲课充满趣味同学们都很爱听"
    )
)
