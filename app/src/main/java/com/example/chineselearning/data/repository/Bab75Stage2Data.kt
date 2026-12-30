package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab75Stage2Part1Exercises = listOf(
    Exercise(
        id = "u75_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "欢迎加入我们！",
        targetPinyin = "Huānyíng jiārù wǒmen!",
        targetTranslation = "Selamat bergabung dengan kami!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("欢迎:Huānyíng", "加入:jiārù", "我们！:wǒmen!"),
        correctAnswer = "欢迎,加入,我们！",
        audioToSpeak = "欢迎加入我们！"
    ),
    Exercise(
        id = "u75_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这是国际航班。",
        targetPinyin = "Zhèshì guójì hángbān.",
        targetTranslation = "Ini adalah penerbangan internasional.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("航班。:hángbān.", "国际:guójì", "这是:Zhèshì"),
        correctAnswer = "这是,国际,航班。",
        audioToSpeak = "这是国际航班。"
    ),
    Exercise(
        id = "u75_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "欢迎加入我们！",
        targetPinyin = "Huānyíng jiārù wǒmen!",
        targetTranslation = "Selamat bergabung dengan kami!",
        sentenceWithBlank = "____ 加入 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("欢迎:Huānyíng", "我们！:wǒmen!", "加入:jiārù", "航班。:hángbān."),
        correctAnswer = "欢迎,我们！",
        audioToSpeak = "欢迎加入我们！"
    ),
    Exercise(
        id = "u75_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这是国际航班。",
        targetPinyin = "Zhèshì guójì hángbān.",
        targetTranslation = "Ini adalah penerbangan internasional.",
        sentenceWithBlank = "____ 国际 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这是:Zhèshì", "航班。:hángbān.", "国际:guójì", "欢迎:Huānyíng"),
        correctAnswer = "这是,航班。",
        audioToSpeak = "这是国际航班。"
    ),
    Exercise(
        id = "u75_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全球",
        targetPinyin = "quánqiú",
        targetTranslation = "Seluruh dunia / global",
        correctAnswer = "Seluruh dunia / global",
        audioToSpeak = "全球",
        pictureOptions = listOf(
            PictureOption("u75_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u75_s2_p1_opt1_1", "Seluruh dunia / global", "", R.drawable.art_tour_travel, true),
            PictureOption("u75_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u75_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u75_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国际",
        targetPinyin = "guójì",
        targetTranslation = "Internasional",
        correctAnswer = "Internasional",
        audioToSpeak = "国际",
        pictureOptions = listOf(
            PictureOption("u75_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_cake, false),
            PictureOption("u75_s2_p1_opt2_1", "Internasional", "", R.drawable.art_food_rice, true),
            PictureOption("u75_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u75_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u75_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加入",
        targetPinyin = "jiārù",
        targetTranslation = "Bergabung / menambahkan",
        correctAnswer = "Bergabung / menambahkan",
        audioToSpeak = "加入",
        pictureOptions = listOf(
            PictureOption("u75_s2_p1_q3_pc1_opt4", "Bergabung / menambahkan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u75_s2_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u75_s2_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u75_s2_p1_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u75_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s2_p1_m3_1", "全球", "quánqiú", "Seluruh dunia / global"),
            MatchPairItem("u75_s2_p1_m3_2", "国际", "guójì", "Internasional"),
            MatchPairItem("u75_s2_p1_m3_3", "加入", "jiārù", "Bergabung / menambahkan")
        )
    ),

    Exercise(
        id = "u75_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Seluruh dunia / global",
        sentenceWithBlank = "全球 (________)",
        targetHanzi = "全球",
        targetPinyin = "quánqiú",
        correctAnswer = "quanqiu",
        keyboardKeys = listOf("q", "u", "a", "n", "i", "e", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "全球"
    ),

    Exercise(
        id = "u75_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Internasional",
        sentenceWithBlank = "国际 (________)",
        targetHanzi = "国际",
        targetPinyin = "guójì",
        correctAnswer = "guoji",
        keyboardKeys = listOf("g", "u", "o", "j", "i", "a", "e", "n", "h", "s", "t", "l"),
        audioToSpeak = "国际"
    ),

    Exercise(
        id = "u75_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "欢迎 加入 我们！",
        targetPinyin = "Huānyíng jiārù wǒmen!",
        targetTranslation = "Selamat bergabung dengan kami!",
        correctAnswer = "Selamat bergabung dengan kami!",
        audioToSpeak = "欢迎加入我们！",
        options = listOf(
            "Selamat bergabung dengan kami!",
            "Produk perusahaan ini dijual ke seluruh dunia.",
            "Dia bergabung dengan perusahaan internasional tahun lalu.",
            "Jumlah orangnya bertambah."
        )
    ),

    Exercise(
        id = "u75_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这是 国际 航班。",
        targetPinyin = "Zhèshì guójì hángbān.",
        targetTranslation = "Ini adalah penerbangan internasional.",
        correctAnswer = "Ini adalah penerbangan internasional.",
        illustrationRes = 0,
        audioToSpeak = "这是国际航班。",
        options = listOf(
            "Ini adalah penerbangan internasional.",
            "Tekanannya jauh berkurang.",
            "Kita harus mengurangi penggunaan plastik.",
            "Banyak berolahraga dapat meringankan stres kerja."
        )
    ),

    Exercise(
        id = "u75_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat bergabung dengan kami!",
        targetHanzi = "欢迎 加入 我们！",
        targetPinyin = "Huānyíng jiārù wǒmen!",
        wordChips = listOf("欢迎:Huānyíng", "加入:jiārù", "我们！:wǒmen!"),
        correctAnswer = "欢迎,加入,我们！",
        illustrationRes = 0,
        audioToSpeak = "欢迎加入我们！"
    ),

    Exercise(
        id = "u75_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ini adalah penerbangan internasional.",
        targetHanzi = "这是 国际 航班。",
        targetPinyin = "Zhèshì guójì hángbān.",
        wordChips = listOf("航班。:hángbān.", "国际:guójì", "这是:Zhèshì"),
        correctAnswer = "这是,国际,航班。",
        audioToSpeak = "这是国际航班。"
    )
)

val bab75Stage2Part2Exercises = listOf(
    Exercise(
        id = "u75_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国际",
        targetPinyin = "guójì",
        targetTranslation = "Internasional",
        correctAnswer = "Internasional",
        audioToSpeak = "国际",
        pictureOptions = listOf(
            PictureOption("u75_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u75_s2_p2_opt1_1", "Internasional", "", R.drawable.art_food_rice, true),
            PictureOption("u75_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u75_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u75_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加入",
        targetPinyin = "jiārù",
        targetTranslation = "Bergabung / menambahkan",
        correctAnswer = "Bergabung / menambahkan",
        audioToSpeak = "加入",
        pictureOptions = listOf(
            PictureOption("u75_s2_p2_opt2_1", "Bergabung / menambahkan", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u75_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u75_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u75_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u75_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全球",
        targetPinyin = "quánqiú",
        targetTranslation = "Seluruh dunia / global",
        correctAnswer = "Seluruh dunia / global",
        audioToSpeak = "全球",
        pictureOptions = listOf(
            PictureOption("u75_s2_p2_q3_pc1_opt2", "Seluruh dunia / global", "", R.drawable.art_tour_travel, true),
            PictureOption("u75_s2_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u75_s2_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u75_s2_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u75_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u75_s2_p2_m3_1", "全球", "quánqiú", "Seluruh dunia / global"),
            MatchPairItem("u75_s2_p2_m3_2", "国际", "guójì", "Internasional"),
            MatchPairItem("u75_s2_p2_m3_3", "加入", "jiārù", "Bergabung / menambahkan")
        )
    ),

    Exercise(
        id = "u75_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Internasional",
        sentenceWithBlank = "国际 (________)",
        targetHanzi = "国际",
        targetPinyin = "guójì",
        correctAnswer = "guoji",
        keyboardKeys = listOf("g", "u", "o", "j", "i", "a", "e", "n", "h", "s", "t", "l"),
        audioToSpeak = "国际"
    ),

    Exercise(
        id = "u75_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Bergabung / menambahkan",
        sentenceWithBlank = "加入 (________)",
        targetHanzi = "加入",
        targetPinyin = "jiārù",
        correctAnswer = "jiaru",
        keyboardKeys = listOf("j", "i", "a", "r", "u", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "加入"
    ),

    Exercise(
        id = "u75_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 企业 的 产品 卖到 全球。",
        targetPinyin = "Zhèjiā qǐyè de chǎnpǐn màidào quánqiú.",
        targetTranslation = "Produk perusahaan ini dijual ke seluruh dunia.",
        correctAnswer = "Produk perusahaan ini dijual ke seluruh dunia.",
        audioToSpeak = "这家企业的产品卖到全球。",
        options = listOf(
            "Produk perusahaan ini dijual ke seluruh dunia.",
            "Dia bergabung dengan perusahaan internasional tahun lalu.",
            "Jumlah orangnya bertambah.",
            "Tekanannya jauh berkurang."
        )
    ),

    Exercise(
        id = "u75_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 去年 加入 了 国际 公司。",
        targetPinyin = "Tā qùnián jiārù le guójì gōngsī.",
        targetTranslation = "Dia bergabung dengan perusahaan internasional tahun lalu.",
        correctAnswer = "Dia bergabung dengan perusahaan internasional tahun lalu.",
        illustrationRes = 0,
        audioToSpeak = "她去年加入了国际公司。",
        options = listOf(
            "Dia bergabung dengan perusahaan internasional tahun lalu.",
            "Kita harus mengurangi penggunaan plastik.",
            "Banyak berolahraga dapat meringankan stres kerja.",
            "Suhu udaranya turun."
        )
    ),

    Exercise(
        id = "u75_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Produk perusahaan ini dijual ke seluruh dunia.",
        targetHanzi = "这家 企业 的 产品 卖到 全球。",
        targetPinyin = "Zhèjiā qǐyè de chǎnpǐn màidào quánqiú.",
        wordChips = listOf("卖到:màidào", "产品:chǎnpǐn", "的:de", "全球。:quánqiú.", "这家:Zhèjiā", "企业:qǐyè"),
        correctAnswer = "这家,企业,的,产品,卖到,全球。",
        illustrationRes = 0,
        audioToSpeak = "这家企业的产品卖到全球。"
    ),

    Exercise(
        id = "u75_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia bergabung dengan perusahaan internasional tahun lalu.",
        targetHanzi = "她 去年 加入 了 国际 公司。",
        targetPinyin = "Tā qùnián jiārù le guójì gōngsī.",
        wordChips = listOf("了:le", "加入:jiārù", "公司。:gōngsī.", "她:Tā", "去年:qùnián", "国际:guójì"),
        correctAnswer = "她,去年,加入,了,国际,公司。",
        audioToSpeak = "她去年加入了国际公司。"
    )
)
