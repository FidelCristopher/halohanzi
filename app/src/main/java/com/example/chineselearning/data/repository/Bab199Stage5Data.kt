package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab199Stage5Part1Exercises = listOf(
    Exercise(
        id = "u199_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "买家具前要先量好房间尺寸",
        targetPinyin = "Mǎi jiājù qián yào xiān liáng hǎo fángjiān chǐcùn",
        targetTranslation = "Sebelum membeli perabot harus ukur dimensi ruangan dulu.",
        dialogueSpeakerText = "办理护照需要准备两寸照片",
        dialogueSpeakerPinyin = "Bànlǐ hùzhào xūyào zhǔnbèi liǎng cùn zhàopiàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("先:xiān", "好:hǎo", "家具:jiājù", "房间:fángjiān", "量:liáng", "要:yào", "买:Mǎi", "尺寸:chǐcùn", "前:qián"),
        correctAnswer = "买,家具,前,要,先,量,好,房间,尺寸",
        audioToSpeak = "买家具前要先量好房间尺寸"
    ),
    Exercise(
        id = "u199_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "办理护照需要准备两寸照片",
        targetPinyin = "Bànlǐ hùzhào xūyào zhǔnbèi liǎng cùn zhàopiàn",
        targetTranslation = "Mengurus paspor perlu menyiapkan foto ukuran dua cun.",
        dialogueSpeakerText = "买家具前要先量好房间尺寸",
        dialogueSpeakerPinyin = "Mǎi jiājù qián yào xiān liáng hǎo fángjiān chǐcùn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("护照:hùzhào", "照片:zhàopiàn", "准备:zhǔnbèi", "寸:cùn", "办理:Bànlǐ", "需要:xūyào", "两:liǎng"),
        correctAnswer = "办理,护照,需要,准备,两,寸,照片",
        audioToSpeak = "办理护照需要准备两寸照片"
    ),
    Exercise(
        id = "u199_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "买家具前要先量好房间尺寸",
        targetPinyin = "Mǎi jiājù qián yào xiān liáng hǎo fángjiān chǐcùn",
        targetTranslation = "Sebelum membeli perabot harus ukur dimensi ruangan dulu.",
        sentenceWithBlank = "____ 家具 前 要 先 量 好 房间 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("买:Mǎi", "尺寸:chǐcùn", "先:xiān", "好:hǎo"),
        correctAnswer = "买,尺寸",
        audioToSpeak = "买家具前要先量好房间尺寸"
    ),
    Exercise(
        id = "u199_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "办理护照需要准备两寸照片",
        targetPinyin = "Bànlǐ hùzhào xūyào zhǔnbèi liǎng cùn zhàopiàn",
        targetTranslation = "Mengurus paspor perlu menyiapkan foto ukuran dua cun.",
        sentenceWithBlank = "____ 护照 需要 准备 两 寸 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("办理:Bànlǐ", "照片:zhàopiàn", "护照:hùzhào", "准备:zhǔnbèi"),
        correctAnswer = "办理,照片",
        audioToSpeak = "办理护照需要准备两寸照片"
    ),
    Exercise(
        id = "u199_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尺寸",
        targetPinyin = "chǐcùn",
        targetTranslation = "ukuran / dimensi",
        correctAnswer = "ukuran / dimensi",
        audioToSpeak = "尺寸",
        pictureOptions = listOf(
            PictureOption("u199_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u199_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u199_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u199_s5_p1_opt1_1", "ukuran / dimensi", "", R.drawable.art_body_height, true)
        )
    ),

    Exercise(
        id = "u199_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "寸",
        targetPinyin = "cùn",
        targetTranslation = "cun (satuan panjang ~3,3 cm)",
        correctAnswer = "cun (satuan panjang ~3,3 cm)",
        audioToSpeak = "寸",
        pictureOptions = listOf(
            PictureOption("u199_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u199_s5_p1_opt2_1", "cun (satuan panjang ~3,3 cm)", "", R.drawable.art_body_height, true),
            PictureOption("u199_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u199_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u199_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "百分点",
        targetPinyin = "bǎifēndiǎn",
        targetTranslation = "poin persentase",
        correctAnswer = "poin persentase",
        audioToSpeak = "百分点",
        pictureOptions = listOf(
            PictureOption("u199_s5_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u199_s5_p1_q3_pc1_opt4", "poin persentase", "", R.drawable.art_time_clock, true),
            PictureOption("u199_s5_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u199_s5_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u199_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u199_s5_p1_m3_1", "尺寸", "chǐcùn", "ukuran / dimensi"),
            MatchPairItem("u199_s5_p1_m3_2", "寸", "cùn", "cun (satuan panjang ~3,3 cm)"),
            MatchPairItem("u199_s5_p1_m3_3", "百分点", "bǎifēndiǎn", "poin persentase")
        )
    ),

    Exercise(
        id = "u199_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ukuran / dimensi",
        sentenceWithBlank = "尺寸 (________)",
        targetHanzi = "尺寸",
        targetPinyin = "chǐcùn",
        correctAnswer = "chicun",
        keyboardKeys = listOf("c", "h", "i", "u", "n", "a", "e", "o", "g", "s", "t", "l"),
        audioToSpeak = "尺寸"
    ),

    Exercise(
        id = "u199_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cun (satuan panjang ~3,3 cm)",
        sentenceWithBlank = "寸 (________)",
        targetHanzi = "寸",
        targetPinyin = "cùn",
        correctAnswer = "cun",
        keyboardKeys = listOf("c", "u", "n", "a", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "寸"
    ),

    Exercise(
        id = "u199_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "买 家具 前 要 先 量 好 房间 尺寸",
        targetPinyin = "Mǎi jiājù qián yào xiān liáng hǎo fángjiān chǐcùn",
        targetTranslation = "Sebelum membeli perabot harus ukur dimensi ruangan dulu.",
        correctAnswer = "Sebelum membeli perabot harus ukur dimensi ruangan dulu.",
        audioToSpeak = "买家具前要先量好房间尺寸",
        options = listOf(
            "Sebelum membeli perabot harus ukur dimensi ruangan dulu.",
            "Perencanaan kota harus menyeimbangkan pembangunan dan lingkungan.",
            "Kita harus menyikapi kegagalan secara rasional.",
            "Orang kuat sejati terus melampaui dirinya sendiri."
        )
    ),

    Exercise(
        id = "u199_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "办理 护照 需要 准备 两 寸 照片",
        targetPinyin = "Bànlǐ hùzhào xūyào zhǔnbèi liǎng cùn zhàopiàn",
        targetTranslation = "Mengurus paspor perlu menyiapkan foto ukuran dua cun.",
        correctAnswer = "Mengurus paspor perlu menyiapkan foto ukuran dua cun.",
        illustrationRes = 0,
        audioToSpeak = "办理护照需要准备两寸照片",
        options = listOf(
            "Mengurus paspor perlu menyiapkan foto ukuran dua cun.",
            "Penjualan tahun ini naik dua poin persentase dibanding tahun lalu.",
            "Ukuran jaket ini pas sekali saat dipakai.",
            "Bus antar kota berangkat setiap setengah jam."
        )
    ),

    Exercise(
        id = "u199_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum membeli perabot harus ukur dimensi ruangan dulu.",
        targetHanzi = "买 家具 前 要 先 量 好 房间 尺寸",
        targetPinyin = "Mǎi jiājù qián yào xiān liáng hǎo fángjiān chǐcùn",
        wordChips = listOf("先:xiān", "好:hǎo", "家具:jiājù", "房间:fángjiān", "量:liáng", "要:yào", "买:Mǎi", "尺寸:chǐcùn", "前:qián"),
        correctAnswer = "买,家具,前,要,先,量,好,房间,尺寸",
        illustrationRes = 0,
        audioToSpeak = "买家具前要先量好房间尺寸"
    ),

    Exercise(
        id = "u199_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mengurus paspor perlu menyiapkan foto ukuran dua cun.",
        targetHanzi = "办理 护照 需要 准备 两 寸 照片",
        targetPinyin = "Bànlǐ hùzhào xūyào zhǔnbèi liǎng cùn zhàopiàn",
        wordChips = listOf("护照:hùzhào", "照片:zhàopiàn", "准备:zhǔnbèi", "寸:cùn", "办理:Bànlǐ", "需要:xūyào", "两:liǎng"),
        correctAnswer = "办理,护照,需要,准备,两,寸,照片",
        audioToSpeak = "办理护照需要准备两寸照片"
    )
)

val bab199Stage5Part2Exercises = listOf(
    Exercise(
        id = "u199_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "寸",
        targetPinyin = "cùn",
        targetTranslation = "cun (satuan panjang ~3,3 cm)",
        correctAnswer = "cun (satuan panjang ~3,3 cm)",
        audioToSpeak = "寸",
        pictureOptions = listOf(
            PictureOption("u199_s5_p2_opt1_1", "cun (satuan panjang ~3,3 cm)", "", R.drawable.art_body_height, true),
            PictureOption("u199_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u199_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u199_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u199_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "百分点",
        targetPinyin = "bǎifēndiǎn",
        targetTranslation = "poin persentase",
        correctAnswer = "poin persentase",
        audioToSpeak = "百分点",
        pictureOptions = listOf(
            PictureOption("u199_s5_p2_opt2_1", "poin persentase", "", R.drawable.art_time_clock, true),
            PictureOption("u199_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u199_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u199_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u199_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尺寸",
        targetPinyin = "chǐcùn",
        targetTranslation = "ukuran / dimensi",
        correctAnswer = "ukuran / dimensi",
        audioToSpeak = "尺寸",
        pictureOptions = listOf(
            PictureOption("u199_s5_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u199_s5_p2_q3_pc1_opt3", "ukuran / dimensi", "", R.drawable.art_body_height, true),
            PictureOption("u199_s5_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u199_s5_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u199_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u199_s5_p2_m3_1", "尺寸", "chǐcùn", "ukuran / dimensi"),
            MatchPairItem("u199_s5_p2_m3_2", "寸", "cùn", "cun (satuan panjang ~3,3 cm)"),
            MatchPairItem("u199_s5_p2_m3_3", "百分点", "bǎifēndiǎn", "poin persentase")
        )
    ),

    Exercise(
        id = "u199_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cun (satuan panjang ~3,3 cm)",
        sentenceWithBlank = "寸 (________)",
        targetHanzi = "寸",
        targetPinyin = "cùn",
        correctAnswer = "cun",
        keyboardKeys = listOf("c", "u", "n", "a", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "寸"
    ),

    Exercise(
        id = "u199_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "poin persentase",
        sentenceWithBlank = "百分点 (________)",
        targetHanzi = "百分点",
        targetPinyin = "bǎifēndiǎn",
        correctAnswer = "baifendian",
        keyboardKeys = listOf("b", "a", "i", "f", "e", "n", "d", "o", "u", "g", "h", "s"),
        audioToSpeak = "百分点"
    ),

    Exercise(
        id = "u199_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 销量 比 去年 增长 了 两 个 百分点",
        targetPinyin = "Jīnnián xiāoliàng bǐ qùnián zēngzhǎng le liǎng gè bǎifēndiǎn",
        targetTranslation = "Penjualan tahun ini naik dua poin persentase dibanding tahun lalu.",
        correctAnswer = "Penjualan tahun ini naik dua poin persentase dibanding tahun lalu.",
        audioToSpeak = "今年销量比去年增长了两个百分点",
        options = listOf(
            "Penjualan tahun ini naik dua poin persentase dibanding tahun lalu.",
            "Kita harus menyikapi kegagalan secara rasional.",
            "Orang kuat sejati terus melampaui dirinya sendiri.",
            "Perusahaan merekrut seorang konsultan hukum profesional."
        )
    ),

    Exercise(
        id = "u199_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 件 外套 的 尺寸 穿 在 身上 正 合适",
        targetPinyin = "Zhè jiàn wàitào de chǐcùn chuān zài shēnshàng zhèng héshì",
        targetTranslation = "Ukuran jaket ini pas sekali saat dipakai.",
        correctAnswer = "Ukuran jaket ini pas sekali saat dipakai.",
        illustrationRes = 0,
        audioToSpeak = "这件外套的尺寸穿在身上正合适",
        options = listOf(
            "Ukuran jaket ini pas sekali saat dipakai.",
            "Penjualan tahun ini naik dua poin persentase dibanding tahun lalu.",
            "Bus antar kota berangkat setiap setengah jam.",
            "Kami berencana naik kapal laut ke pulau di seberang."
        )
    ),

    Exercise(
        id = "u199_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penjualan tahun ini naik dua poin persentase dibanding tahun lalu.",
        targetHanzi = "今年 销量 比 去年 增长 了 两 个 百分点",
        targetPinyin = "Jīnnián xiāoliàng bǐ qùnián zēngzhǎng le liǎng gè bǎifēndiǎn",
        wordChips = listOf("增长:zēngzhǎng", "了:le", "去年:qùnián", "比:bǐ", "个:gè", "百分点:bǎifēndiǎn", "销量:xiāoliàng", "两:liǎng", "今年:Jīnnián"),
        correctAnswer = "今年,销量,比,去年,增长,了,两,个,百分点",
        illustrationRes = 0,
        audioToSpeak = "今年销量比去年增长了两个百分点"
    ),

    Exercise(
        id = "u199_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ukuran jaket ini pas sekali saat dipakai.",
        targetHanzi = "这 件 外套 的 尺寸 穿 在 身上 正 合适",
        targetPinyin = "Zhè jiàn wàitào de chǐcùn chuān zài shēnshàng zhèng héshì",
        wordChips = listOf("尺寸:chǐcùn", "合适:héshì", "正:zhèng", "的:de", "身上:shēnshàng", "在:zài", "件:jiàn", "这:Zhè", "外套:wàitào", "穿:chuān"),
        correctAnswer = "这,件,外套,的,尺寸,穿,在,身上,正,合适",
        audioToSpeak = "这件外套的尺寸穿在身上正合适"
    )
)
