package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 258 - Stage 2: Kreativitas, Ikut Pameran & Estetis
 * Kosakata: 创意 (chuàngyì), 参展 (cānzhǎn), 美观 (měiguān)
 */

val bab258Stage2Part1Exercises = listOf(
    Exercise(
        id = "u258_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个环保包装的设计创意真巧妙",
        targetPinyin = "Zhège huánbǎo bāozhuāng de shèjì chuàngyì zhēn qiǎomiào",
        targetTranslation = "Ide kreatif desain kemasan ramah lingkungan ini sungguh cerdas.",
        dialogueSpeakerText = "今年有两百多家企业来到上海参展",
        dialogueSpeakerPinyin = "Jīnnián yǒu liǎngbǎi duōjiā qǐyè láidào Shànghǎi cānzhǎn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("包装:bāozhuāng", "巧妙:qiǎomiào", "真:zhēn", "设计:shèjì", "创意:chuàngyì", "这个:Zhège", "环保:huánbǎo", "的:de"),
        correctAnswer = "这个,环保,包装,的,设计,创意,真,巧妙",
        audioToSpeak = "这个环保包装的设计创意真巧妙。"
    ),
    Exercise(
        id = "u258_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今年有两百多家企业来到上海参展",
        targetPinyin = "Jīnnián yǒu liǎngbǎi duōjiā qǐyè láidào Shànghǎi cānzhǎn",
        targetTranslation = "Tahun ini lebih dari dua ratus perusahaan datang ikut pameran di Shanghai.",
        dialogueSpeakerText = "这个环保包装的设计创意真巧妙",
        dialogueSpeakerPinyin = "Zhège huánbǎo bāozhuāng de shèjì chuàngyì zhēn qiǎomiào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("企业:qǐyè", "参展:cānzhǎn", "来到:láidào", "上海:Shànghǎi", "两百:liǎngbǎi", "多家:duōjiā", "有:yǒu", "今年:Jīnnián"),
        correctAnswer = "今年,有,两百,多家,企业,来到,上海,参展",
        audioToSpeak = "今年有两百多家企业来到上海参展。"
    ),
    Exercise(
        id = "u258_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个环保包装的设计创意真巧妙",
        targetPinyin = "Zhège huánbǎo bāozhuāng de shèjì chuàngyì zhēn qiǎomiào",
        targetTranslation = "Ide kreatif desain kemasan ramah lingkungan ini sungguh cerdas.",
        sentenceWithBlank = "____ 环保 包装 的 设计 创意 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "巧妙:qiǎomiào", "包装:bāozhuāng", "真:zhēn"),
        correctAnswer = "这个,巧妙",
        audioToSpeak = "这个环保包装的设计创意真巧妙。"
    ),
    Exercise(
        id = "u258_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今年有两百多家企业来到上海参展",
        targetPinyin = "Jīnnián yǒu liǎngbǎi duōjiā qǐyè láidào Shànghǎi cānzhǎn",
        targetTranslation = "Tahun ini lebih dari dua ratus perusahaan datang ikut pameran di Shanghai.",
        sentenceWithBlank = "____ 有 两百 多家 企业 来到 上海 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今年:Jīnnián", "参展:cānzhǎn", "企业:qǐyè", "来到:láidào"),
        correctAnswer = "今年,参展",
        audioToSpeak = "今年有两百多家企业来到上海参展。"
    ),
    Exercise(
        id = "u258_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创意",
        targetPinyin = "chuàngyì",
        targetTranslation = "kreativitas / ide kreatif",
        correctAnswer = "kreativitas / ide kreatif",
        audioToSpeak = "创意",
        pictureOptions = listOf(
            PictureOption("u258_s2_p1_p1_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u258_s2_p1_p1_4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u258_s2_p1_p1_1", "kreativitas / ide kreatif", "", R.drawable.art_action_think, true),
            PictureOption("u258_s2_p1_p1_3", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u258_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "参展",
        targetPinyin = "cānzhǎn",
        targetTranslation = "ikut serta pameran",
        correctAnswer = "ikut serta pameran",
        audioToSpeak = "参展",
        pictureOptions = listOf(
            PictureOption("u258_s2_p1_p2_1", "ikut serta pameran", "", R.drawable.art_hobby_painting, true),
            PictureOption("u258_s2_p1_p2_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u258_s2_p1_p2_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u258_s2_p1_p2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u258_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绘画",
        targetPinyin = "huìhuà",
        targetTranslation = "seni lukis / melukis",
        correctAnswer = "seni lukis / melukis",
        audioToSpeak = "绘画",
        pictureOptions = listOf(
            PictureOption("u258_s2_p1_q3_pc1_opt3", "seni lukis / melukis", "", R.drawable.art_hobby_painting, true),
            PictureOption("u258_s2_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u258_s2_p1_q3_pc1_opt2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u258_s2_p1_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u258_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漫画",
        targetPinyin = "mànhuà",
        targetTranslation = "komik / kartun",
        correctAnswer = "komik / kartun",
        audioToSpeak = "漫画",
        pictureOptions = listOf(
            PictureOption("u258_s2_p1_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u258_s2_p1_q3_pc2_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u258_s2_p1_q3_pc2_opt4", "komik / kartun", "", R.drawable.art_tour_passport, true),
            PictureOption("u258_s2_p1_q3_pc2_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u258_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u258_s2_p1_q3_1", "创意", "chuàngyì", "kreativitas / ide kreatif"),
            MatchPairItem("u258_s2_p1_q3_2", "参展", "cānzhǎn", "ikut serta pameran"),
            MatchPairItem("u258_s2_p1_q3_3", "绘画", "huìhuà", "seni lukis / melukis"),
            MatchPairItem("u258_s2_p1_q3_4", "漫画", "mànhuà", "komik / kartun")
        )
    ),
    Exercise(
        id = "u258_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kreativitas / ide kreatif",
        sentenceWithBlank = "创意 (________)",
        targetHanzi = "创意",
        targetPinyin = "chuàngyì",
        correctAnswer = "chuangyi",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "y", "i", "e", "o", "b", "d"),
        audioToSpeak = "创意"
    ),
    Exercise(
        id = "u258_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ikut serta pameran",
        sentenceWithBlank = "参展 (________)",
        targetHanzi = "参展",
        targetPinyin = "cānzhǎn",
        correctAnswer = "canzhan",
        keyboardKeys = listOf("c", "a", "n", "z", "h", "e", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "参展"
    ),
    Exercise(
        id = "u258_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 环保 包装 的 设计 创意 真 巧妙",
        targetPinyin = "Zhège huánbǎo bāozhuāng de shèjì chuàngyì zhēn qiǎomiào",
        targetTranslation = "Ide kreatif desain kemasan ramah lingkungan ini sungguh cerdas.",
        options = listOf(
            "Ide kreatif desain kemasan ramah lingkungan ini sungguh cerdas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ide kreatif desain kemasan ramah lingkungan ini sungguh cerdas.",
        audioToSpeak = "这个环保包装的设计创意真巧妙。"
    ),
    Exercise(
        id = "u258_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 有 两百 多家 企业 来到 上海 参展",
        targetPinyin = "Jīnnián yǒu liǎngbǎi duōjiā qǐyè láidào Shànghǎi cānzhǎn",
        targetTranslation = "Tahun ini lebih dari dua ratus perusahaan datang ikut pameran di Shanghai.",
        options = listOf(
            "Tahun ini lebih dari dua ratus perusahaan datang ikut pameran di Shanghai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tahun ini lebih dari dua ratus perusahaan datang ikut pameran di Shanghai.",
        audioToSpeak = "今年有两百多家企业来到上海参展。"
    ),
    Exercise(
        id = "u258_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这个 环保 包装 的 设计 创意 真 巧妙",
        targetPinyin = "Zhège huánbǎo bāozhuāng de shèjì chuàngyì zhēn qiǎomiào",
        targetTranslation = "Ide kreatif desain kemasan ramah lingkungan ini sungguh cerdas.",
        sentenceWithBlank = "Arti dari 「创意」 adalah ________.",
        options = listOf("seni lukis", "kreativitas", "kaligrafi dan lukisan", "komik"),
        correctAnswer = "kreativitas",
        audioToSpeak = "这个环保包装的设计创意真巧妙。"
    ),
    Exercise(
        id = "u258_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ide kreatif desain kemasan ramah lingkungan ini sungguh cerdas.",
        targetHanzi = "这个 环保 包装 的 设计 创意 真 巧妙",
        targetPinyin = "Zhège huánbǎo bāozhuāng de shèjì chuàngyì zhēn qiǎomiào",
        wordChips = listOf("包装:bāozhuāng", "巧妙:qiǎomiào", "真:zhēn", "设计:shèjì", "创意:chuàngyì", "这个:Zhège", "环保:huánbǎo", "的:de"),
        correctAnswer = "这个,环保,包装,的,设计,创意,真,巧妙",
        illustrationRes = 0,
        audioToSpeak = "这个环保包装的设计创意真巧妙。"
    ),
    Exercise(
        id = "u258_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tahun ini lebih dari dua ratus perusahaan datang ikut pameran di Shanghai.",
        targetHanzi = "今年 有 两百 多家 企业 来到 上海 参展",
        targetPinyin = "Jīnnián yǒu liǎngbǎi duōjiā qǐyè láidào Shànghǎi cānzhǎn",
        wordChips = listOf("企业:qǐyè", "参展:cānzhǎn", "来到:láidào", "上海:Shànghǎi", "两百:liǎngbǎi", "多家:duōjiā", "有:yǒu", "今年:Jīnnián"),
        correctAnswer = "今年,有,两百,多家,企业,来到,上海,参展",
        audioToSpeak = "今年有两百多家企业来到上海参展。"
    )
)

val bab258Stage2Part2Exercises = listOf(
    Exercise(
        id = "u258_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "参展",
        targetPinyin = "cānzhǎn",
        targetTranslation = "ikut serta pameran",
        correctAnswer = "ikut serta pameran",
        audioToSpeak = "参展",
        pictureOptions = listOf(
            PictureOption("u258_s2_p2_p1_1", "ikut serta pameran", "", R.drawable.art_hobby_painting, true),
            PictureOption("u258_s2_p2_p1_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u258_s2_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u258_s2_p2_p1_2", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u258_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "美观",
        targetPinyin = "měiguān",
        targetTranslation = "indah dipandang / estetis",
        correctAnswer = "indah dipandang / estetis",
        audioToSpeak = "美观",
        pictureOptions = listOf(
            PictureOption("u258_s2_p2_p2_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u258_s2_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u258_s2_p2_p2_1", "indah dipandang / estetis", "", R.drawable.art_hobby_painting, true),
            PictureOption("u258_s2_p2_p2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u258_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "绘画",
        targetPinyin = "huìhuà",
        targetTranslation = "seni lukis / melukis",
        correctAnswer = "seni lukis / melukis",
        audioToSpeak = "绘画",
        pictureOptions = listOf(
            PictureOption("u258_s2_p2_q3_pc1_opt1", "seni lukis / melukis", "", R.drawable.art_hobby_painting, true),
            PictureOption("u258_s2_p2_q3_pc1_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u258_s2_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u258_s2_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u258_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漫画",
        targetPinyin = "mànhuà",
        targetTranslation = "komik / kartun",
        correctAnswer = "komik / kartun",
        audioToSpeak = "漫画",
        pictureOptions = listOf(
            PictureOption("u258_s2_p2_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u258_s2_p2_q3_pc2_opt1", "komik / kartun", "", R.drawable.art_tour_passport, true),
            PictureOption("u258_s2_p2_q3_pc2_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u258_s2_p2_q3_pc2_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u258_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u258_s2_p2_q3_1", "参展", "cānzhǎn", "ikut serta pameran"),
            MatchPairItem("u258_s2_p2_q3_2", "美观", "měiguān", "indah dipandang / estetis"),
            MatchPairItem("u258_s2_p2_q3_3", "绘画", "huìhuà", "seni lukis / melukis"),
            MatchPairItem("u258_s2_p2_q3_4", "漫画", "mànhuà", "komik / kartun")
        )
    ),
    Exercise(
        id = "u258_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ikut serta pameran",
        sentenceWithBlank = "参展 (________)",
        targetHanzi = "参展",
        targetPinyin = "cānzhǎn",
        correctAnswer = "canzhan",
        keyboardKeys = listOf("c", "a", "n", "z", "h", "e", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "参展"
    ),
    Exercise(
        id = "u258_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "indah dipandang / estetis",
        sentenceWithBlank = "美观 (________)",
        targetHanzi = "美观",
        targetPinyin = "měiguān",
        correctAnswer = "meiguan",
        keyboardKeys = listOf("m", "e", "i", "g", "u", "a", "n", "o", "b", "d", "h", "j"),
        audioToSpeak = "美观"
    ),
    Exercise(
        id = "u258_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这把 书桌 椅子 既 实用 又 简洁 美观",
        targetPinyin = "Zhèbǎ shūzhuō yǐzi jì shíyòng yòu jiǎnjié měiguān",
        targetTranslation = "Kursi meja belajar ini praktis sekaligus simpel dan indah dipandang.",
        options = listOf(
            "Kursi meja belajar ini praktis sekaligus simpel dan indah dipandang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kursi meja belajar ini praktis sekaligus simpel dan indah dipandang.",
        audioToSpeak = "这把书桌椅子既实用又简洁美观。"
    ),
    Exercise(
        id = "u258_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 团队 的 广告 创意 获得了 客户 赞赏",
        targetPinyin = "Wǒmen tuánduì de guǎnggào chuàngyì huòdéle kèhù zànshǎng",
        targetTranslation = "Ide kreatif iklan tim kami mendapat pujian dari klien.",
        options = listOf(
            "Ide kreatif iklan tim kami mendapat pujian dari klien.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ide kreatif iklan tim kami mendapat pujian dari klien.",
        audioToSpeak = "我们团队的广告创意获得了客户赞赏。"
    ),
    Exercise(
        id = "u258_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这把 书桌 椅子 既 实用 又 简洁 美观",
        targetPinyin = "Zhèbǎ shūzhuō yǐzi jì shíyòng yòu jiǎnjié měiguān",
        targetTranslation = "Kursi meja belajar ini praktis sekaligus simpel dan indah dipandang.",
        sentenceWithBlank = "Arti dari 「参展」 adalah ________.",
        options = listOf("ikut serta pameran", "seni lukis", "kaligrafi dan lukisan", "komik"),
        correctAnswer = "ikut serta pameran",
        audioToSpeak = "这把书桌椅子既实用又简洁美观。"
    ),
    Exercise(
        id = "u258_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kursi meja belajar ini praktis sekaligus simpel dan indah dipandang.",
        targetHanzi = "这把 书桌 椅子 既 实用 又 简洁 美观",
        targetPinyin = "Zhèbǎ shūzhuō yǐzi jì shíyòng yòu jiǎnjié měiguān",
        wordChips = listOf("实用:shíyòng", "简洁:jiǎnjié", "又:yòu", "书桌:shūzhuō", "椅子:yǐzi", "这把:Zhèbǎ", "美观:měiguān", "既:jì"),
        correctAnswer = "这把,书桌,椅子,既,实用,又,简洁,美观",
        illustrationRes = 0,
        audioToSpeak = "这把书桌椅子既实用又简洁美观。"
    ),
    Exercise(
        id = "u258_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ide kreatif iklan tim kami mendapat pujian dari klien.",
        targetHanzi = "我们 团队 的 广告 创意 获得了 客户 赞赏",
        targetPinyin = "Wǒmen tuánduì de guǎnggào chuàngyì huòdéle kèhù zànshǎng",
        wordChips = listOf("获得了:huòdéle", "团队:tuánduì", "我们:Wǒmen", "客户:kèhù", "赞赏:zànshǎng", "广告:guǎnggào", "的:de", "创意:chuàngyì"),
        correctAnswer = "我们,团队,的,广告,创意,获得了,客户,赞赏",
        audioToSpeak = "我们团队的广告创意获得了客户赞赏。"
    )
)
