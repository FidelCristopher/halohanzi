package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab223Stage1Part1Exercises = listOf(
    Exercise(
        id = "u223_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这套服装巧妙融合了许多传统文化元素",
        targetPinyin = "Zhètào fúzhuāng qiǎomiào rónghé le xǔduō chuántǒng wénhuà yuánsù",
        targetTranslation = "Busana ini memadukan banyak unsur budaya tradisional dengan cerdik.",
        dialogueSpeakerText = "不要把金属餐具放进微波炉里加热",
        dialogueSpeakerPinyin = "Búyào bǎ jīnshǔ cānjù fàngjìn wēibōlú lǐ jiārè",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "服装:fúzhuāng", "元素:yuánsù", "许多:xǔduō", "融合:rónghé", "巧妙:qiǎomiào", "文化:wénhuà", "这套:Zhètào", "传统:chuántǒng"),
        correctAnswer = "这套,服装,巧妙,融合,了,许多,传统,文化,元素",
        audioToSpeak = "这套服装巧妙融合了许多传统文化元素"
    ),
    Exercise(
        id = "u223_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "不要把金属餐具放进微波炉里加热",
        targetPinyin = "Búyào bǎ jīnshǔ cānjù fàngjìn wēibōlú lǐ jiārè",
        targetTranslation = "Jangan masukkan alat makan logam ke dalam microwave.",
        dialogueSpeakerText = "这套服装巧妙融合了许多传统文化元素",
        dialogueSpeakerPinyin = "Zhètào fúzhuāng qiǎomiào rónghé le xǔduō chuántǒng wénhuà yuánsù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("放进:fàngjìn", "加热:jiārè", "里:lǐ", "把:bǎ", "金属:jīnshǔ", "微波炉:wēibōlú", "不要:Búyào", "餐具:cānjù"),
        correctAnswer = "不要,把,金属,餐具,放进,微波炉,里,加热",
        audioToSpeak = "不要把金属餐具放进微波炉里加热"
    ),
    Exercise(
        id = "u223_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这套服装巧妙融合了许多传统文化元素",
        targetPinyin = "Zhètào fúzhuāng qiǎomiào rónghé le xǔduō chuántǒng wénhuà yuánsù",
        targetTranslation = "Busana ini memadukan banyak unsur budaya tradisional dengan cerdik.",
        sentenceWithBlank = "____ 服装 巧妙 融合 了 许多 传统 文化 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这套:Zhètào", "元素:yuánsù", "了:le", "服装:fúzhuāng"),
        correctAnswer = "这套,元素",
        audioToSpeak = "这套服装巧妙融合了许多传统文化元素"
    ),
    Exercise(
        id = "u223_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "不要把金属餐具放进微波炉里加热",
        targetPinyin = "Búyào bǎ jīnshǔ cānjù fàngjìn wēibōlú lǐ jiārè",
        targetTranslation = "Jangan masukkan alat makan logam ke dalam microwave.",
        sentenceWithBlank = "____ 把 金属 餐具 放进 微波炉 里 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("不要:Búyào", "加热:jiārè", "放进:fàngjìn", "里:lǐ"),
        correctAnswer = "不要,加热",
        audioToSpeak = "不要把金属餐具放进微波炉里加热"
    ),
    Exercise(
        id = "u223_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "元素",
        targetPinyin = "yuánsù",
        targetTranslation = "unsur / elemen",
        correctAnswer = "unsur / elemen",
        audioToSpeak = "元素",
        pictureOptions = listOf(
            PictureOption("u223_s1_p1_opt1_1", "unsur / elemen", "", R.drawable.art_edu_study, true),
            PictureOption("u223_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u223_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u223_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u223_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金属",
        targetPinyin = "jīnshǔ",
        targetTranslation = "logam",
        correctAnswer = "logam",
        audioToSpeak = "金属",
        pictureOptions = listOf(
            PictureOption("u223_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u223_s1_p1_opt2_1", "logam", "", R.drawable.art_eval_trophy, true),
            PictureOption("u223_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u223_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u223_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金子",
        targetPinyin = "jīnzi",
        targetTranslation = "emas",
        correctAnswer = "emas",
        audioToSpeak = "金子",
        pictureOptions = listOf(
            PictureOption("u223_s1_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u223_s1_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u223_s1_p1_q3_pc1_opt2", "emas", "", R.drawable.art_eval_trophy, true),
            PictureOption("u223_s1_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u223_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u223_s1_p1_m3_1", "元素", "yuánsù", "unsur / elemen"),
            MatchPairItem("u223_s1_p1_m3_2", "金属", "jīnshǔ", "logam"),
            MatchPairItem("u223_s1_p1_m3_3", "金子", "jīnzi", "emas")
        )
    ),

    Exercise(
        id = "u223_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "unsur / elemen",
        sentenceWithBlank = "元素 (________)",
        targetHanzi = "元素",
        targetPinyin = "yuánsù",
        correctAnswer = "yuansu",
        keyboardKeys = listOf("y", "u", "a", "n", "s", "e", "i", "o", "g", "h", "t", "l"),
        audioToSpeak = "元素"
    ),

    Exercise(
        id = "u223_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "logam",
        sentenceWithBlank = "金属 (________)",
        targetHanzi = "金属",
        targetPinyin = "jīnshǔ",
        correctAnswer = "jinshu",
        keyboardKeys = listOf("j", "i", "n", "s", "h", "u", "a", "e", "o", "g", "t", "l"),
        audioToSpeak = "金属"
    ),

    Exercise(
        id = "u223_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这套 服装 巧妙 融合 了 许多 传统 文化 元素",
        targetPinyin = "Zhètào fúzhuāng qiǎomiào rónghé le xǔduō chuántǒng wénhuà yuánsù",
        targetTranslation = "Busana ini memadukan banyak unsur budaya tradisional dengan cerdik.",
        correctAnswer = "Busana ini memadukan banyak unsur budaya tradisional dengan cerdik.",
        audioToSpeak = "这套服装巧妙融合了许多传统文化元素",
        options = listOf(
            "Busana ini memadukan banyak unsur budaya tradisional dengan cerdik.",
            "Cuaca menghangat, salju di gunung mulai perlahan mencair.",
            "Tolong beri saya sebotol air mineral suhu ruang, terima kasih.",
            "Musim panas sisa makanan harus segera masuk kulkas agar tidak basi."
        )
    ),

    Exercise(
        id = "u223_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "不要 把 金属 餐具 放进 微波炉 里 加热",
        targetPinyin = "Búyào bǎ jīnshǔ cānjù fàngjìn wēibōlú lǐ jiārè",
        targetTranslation = "Jangan masukkan alat makan logam ke dalam microwave.",
        correctAnswer = "Jangan masukkan alat makan logam ke dalam microwave.",
        illustrationRes = 0,
        audioToSpeak = "不要把金属餐具放进微波炉里加热",
        options = listOf(
            "Jangan masukkan alat makan logam ke dalam microwave.",
            "Musim panas sisa makanan harus segera masuk kulkas agar tidak basi.",
            "Es krim kalau tidak segera dimakan akan meleleh.",
            "Bepergian ke luar negeri ingat bawa adaptor colokan universal."
        )
    ),

    Exercise(
        id = "u223_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Busana ini memadukan banyak unsur budaya tradisional dengan cerdik.",
        targetHanzi = "这套 服装 巧妙 融合 了 许多 传统 文化 元素",
        targetPinyin = "Zhètào fúzhuāng qiǎomiào rónghé le xǔduō chuántǒng wénhuà yuánsù",
        wordChips = listOf("了:le", "服装:fúzhuāng", "元素:yuánsù", "许多:xǔduō", "融合:rónghé", "巧妙:qiǎomiào", "文化:wénhuà", "这套:Zhètào", "传统:chuántǒng"),
        correctAnswer = "这套,服装,巧妙,融合,了,许多,传统,文化,元素",
        illustrationRes = 0,
        audioToSpeak = "这套服装巧妙融合了许多传统文化元素"
    ),

    Exercise(
        id = "u223_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan masukkan alat makan logam ke dalam microwave.",
        targetHanzi = "不要 把 金属 餐具 放进 微波炉 里 加热",
        targetPinyin = "Búyào bǎ jīnshǔ cānjù fàngjìn wēibōlú lǐ jiārè",
        wordChips = listOf("放进:fàngjìn", "加热:jiārè", "里:lǐ", "把:bǎ", "金属:jīnshǔ", "微波炉:wēibōlú", "不要:Búyào", "餐具:cānjù"),
        correctAnswer = "不要,把,金属,餐具,放进,微波炉,里,加热",
        audioToSpeak = "不要把金属餐具放进微波炉里加热"
    )
)

val bab223Stage1Part2Exercises = listOf(
    Exercise(
        id = "u223_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金属",
        targetPinyin = "jīnshǔ",
        targetTranslation = "logam",
        correctAnswer = "logam",
        audioToSpeak = "金属",
        pictureOptions = listOf(
            PictureOption("u223_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u223_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u223_s1_p2_opt1_1", "logam", "", R.drawable.art_eval_trophy, true),
            PictureOption("u223_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u223_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "金子",
        targetPinyin = "jīnzi",
        targetTranslation = "emas",
        correctAnswer = "emas",
        audioToSpeak = "金子",
        pictureOptions = listOf(
            PictureOption("u223_s1_p2_opt2_1", "emas", "", R.drawable.art_eval_trophy, true),
            PictureOption("u223_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u223_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u223_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u223_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "元素",
        targetPinyin = "yuánsù",
        targetTranslation = "unsur / elemen",
        correctAnswer = "unsur / elemen",
        audioToSpeak = "元素",
        pictureOptions = listOf(
            PictureOption("u223_s1_p2_q3_pc1_opt2", "unsur / elemen", "", R.drawable.art_edu_study, true),
            PictureOption("u223_s1_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u223_s1_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u223_s1_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u223_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u223_s1_p2_m3_1", "元素", "yuánsù", "unsur / elemen"),
            MatchPairItem("u223_s1_p2_m3_2", "金属", "jīnshǔ", "logam"),
            MatchPairItem("u223_s1_p2_m3_3", "金子", "jīnzi", "emas")
        )
    ),

    Exercise(
        id = "u223_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "logam",
        sentenceWithBlank = "金属 (________)",
        targetHanzi = "金属",
        targetPinyin = "jīnshǔ",
        correctAnswer = "jinshu",
        keyboardKeys = listOf("j", "i", "n", "s", "h", "u", "a", "e", "o", "g", "t", "l"),
        audioToSpeak = "金属"
    ),

    Exercise(
        id = "u223_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "emas",
        sentenceWithBlank = "金子 (________)",
        targetHanzi = "金子",
        targetPinyin = "jīnzi",
        correctAnswer = "jinzi",
        keyboardKeys = listOf("j", "i", "n", "z", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "金子"
    ),

    Exercise(
        id = "u223_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "俗话 说 是 金子 总会 发光 的",
        targetPinyin = "Súhuà shuō shì jīnzi zǒnghuì fāguāng de",
        targetTranslation = "Pepatah bilang emas pasti akan selalu bersinar.",
        correctAnswer = "Pepatah bilang emas pasti akan selalu bersinar.",
        audioToSpeak = "俗话说是金子总会发光的",
        options = listOf(
            "Pepatah bilang emas pasti akan selalu bersinar.",
            "Tolong beri saya sebotol air mineral suhu ruang, terima kasih.",
            "Musim panas sisa makanan harus segera masuk kulkas agar tidak basi.",
            "Es krim kalau tidak segera dimakan akan meleleh."
        )
    ),

    Exercise(
        id = "u223_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "铁 和 铝 都 是 日常 常见 的 金属",
        targetPinyin = "Tiě hé lǚ dōu shì rìcháng chángjiàn de jīnshǔ",
        targetTranslation = "Besi dan aluminium keduanya logam yang umum ditemui sehari-hari.",
        correctAnswer = "Besi dan aluminium keduanya logam yang umum ditemui sehari-hari.",
        illustrationRes = 0,
        audioToSpeak = "铁和铝都是日常常见的金属",
        options = listOf(
            "Besi dan aluminium keduanya logam yang umum ditemui sehari-hari.",
            "Es krim kalau tidak segera dimakan akan meleleh.",
            "Bepergian ke luar negeri ingat bawa adaptor colokan universal.",
            "Performa pendinginan laptop keluaran baru ini sangat unggul."
        )
    ),

    Exercise(
        id = "u223_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pepatah bilang emas pasti akan selalu bersinar.",
        targetHanzi = "俗话 说 是 金子 总会 发光 的",
        targetPinyin = "Súhuà shuō shì jīnzi zǒnghuì fāguāng de",
        wordChips = listOf("是:shì", "俗话:Súhuà", "说:shuō", "金子:jīnzi", "发光:fāguāng", "的:de", "总会:zǒnghuì"),
        correctAnswer = "俗话,说,是,金子,总会,发光,的",
        illustrationRes = 0,
        audioToSpeak = "俗话说是金子总会发光的"
    ),

    Exercise(
        id = "u223_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Besi dan aluminium keduanya logam yang umum ditemui sehari-hari.",
        targetHanzi = "铁 和 铝 都 是 日常 常见 的 金属",
        targetPinyin = "Tiě hé lǚ dōu shì rìcháng chángjiàn de jīnshǔ",
        wordChips = listOf("日常:rìcháng", "铁:Tiě", "是:shì", "都:dōu", "常见:chángjiàn", "金属:jīnshǔ", "和:hé", "的:de", "铝:lǚ"),
        correctAnswer = "铁,和,铝,都,是,日常,常见,的,金属",
        audioToSpeak = "铁和铝都是日常常见的金属"
    )
)
