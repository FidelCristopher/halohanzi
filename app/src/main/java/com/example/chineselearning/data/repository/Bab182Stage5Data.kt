package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab182Stage5Part1Exercises = listOf(
    Exercise(
        id = "u182_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请保留这张票。",
        targetPinyin = "Qǐng bǎoliú zhè zhāng piào.",
        targetTranslation = "Tolong simpan tiket ini.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("保留:bǎoliú", "票。:piào.", "张:zhāng", "请:Qǐng", "这:zhè"),
        correctAnswer = "请,保留,这,张,票。",
        audioToSpeak = "请保留这张票。"
    ),
    Exercise(
        id = "u182_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我反复听这首歌。",
        targetPinyin = "Wǒ fǎnfù tīng zhè shǒugē.",
        targetTranslation = "Saya mendengarkan lagu ini berulang kali.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("听:tīng", "反复:fǎnfù", "我:Wǒ", "这:zhè", "首歌。:shǒugē."),
        correctAnswer = "我,反复,听,这,首歌。",
        audioToSpeak = "我反复听这首歌。"
    ),
    Exercise(
        id = "u182_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请保留这张票。",
        targetPinyin = "Qǐng bǎoliú zhè zhāng piào.",
        targetTranslation = "Tolong simpan tiket ini.",
        sentenceWithBlank = "____ 保留 这 张 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "票。:piào.", "保留:bǎoliú", "张:zhāng"),
        correctAnswer = "请,票。",
        audioToSpeak = "请保留这张票。"
    ),
    Exercise(
        id = "u182_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我反复听这首歌。",
        targetPinyin = "Wǒ fǎnfù tīng zhè shǒugē.",
        targetTranslation = "Saya mendengarkan lagu ini berulang kali.",
        sentenceWithBlank = "____ 反复 听 这 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "首歌。:shǒugē.", "听:tīng", "反复:fǎnfù"),
        correctAnswer = "我,首歌。",
        audioToSpeak = "我反复听这首歌。"
    ),
    Exercise(
        id = "u182_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反复",
        targetPinyin = "fǎnfù",
        targetTranslation = "berulang kali; mengulang",
        correctAnswer = "berulang kali; mengulang",
        audioToSpeak = "反复",
        pictureOptions = listOf(
            PictureOption("u182_s5_p1_opt1_1", "berulang kali; mengulang", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u182_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u182_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u182_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u182_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "复制",
        targetPinyin = "fùzhì",
        targetTranslation = "menyalin, menggandakan",
        correctAnswer = "menyalin, menggandakan",
        audioToSpeak = "复制",
        pictureOptions = listOf(
            PictureOption("u182_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u182_s5_p1_opt2_1", "menyalin, menggandakan", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u182_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u182_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u182_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保留",
        targetPinyin = "bǎoliú",
        targetTranslation = "mempertahankan, menyimpan",
        correctAnswer = "mempertahankan, menyimpan",
        audioToSpeak = "保留",
        pictureOptions = listOf(
            PictureOption("u182_s5_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u182_s5_p1_q3_pc1_opt3", "mempertahankan, menyimpan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u182_s5_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u182_s5_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u182_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s5_p1_m3_1", "反复", "fǎnfù", "berulang kali; mengulang"),
            MatchPairItem("u182_s5_p1_m3_2", "复制", "fùzhì", "menyalin, menggandakan"),
            MatchPairItem("u182_s5_p1_m3_3", "保留", "bǎoliú", "mempertahankan, menyimpan")
        )
    ),

    Exercise(
        id = "u182_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berulang kali; mengulang",
        sentenceWithBlank = "反复 (________)",
        targetHanzi = "反复",
        targetPinyin = "fǎnfù",
        correctAnswer = "fanfu",
        keyboardKeys = listOf("f", "a", "n", "u", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "反复"
    ),

    Exercise(
        id = "u182_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyalin, menggandakan",
        sentenceWithBlank = "复制 (________)",
        targetHanzi = "复制",
        targetPinyin = "fùzhì",
        correctAnswer = "fuzhi",
        keyboardKeys = listOf("f", "u", "z", "h", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "复制"
    ),

    Exercise(
        id = "u182_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 保留 这 张 票。",
        targetPinyin = "Qǐng bǎoliú zhè zhāng piào.",
        targetTranslation = "Tolong simpan tiket ini.",
        correctAnswer = "Tolong simpan tiket ini.",
        audioToSpeak = "请保留这张票。",
        options = listOf(
            "Tolong simpan tiket ini.",
            "Pakai baju lebih tebal, kalau tidak bisa masuk angin.",
            "Ponsel sudah terhubung ke jaringan.",
            "Waktunya sudah mendekati pukul sepuluh."
        )
    ),

    Exercise(
        id = "u182_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 反复 听 这 首歌。",
        targetPinyin = "Wǒ fǎnfù tīng zhè shǒugē.",
        targetTranslation = "Saya mendengarkan lagu ini berulang kali.",
        correctAnswer = "Saya mendengarkan lagu ini berulang kali.",
        illustrationRes = 0,
        audioToSpeak = "我反复听这首歌。",
        options = listOf(
            "Saya mendengarkan lagu ini berulang kali.",
            "Tolong bantu saya menyalin dokumen ini.",
            "Di sini masih dipertahankan rumah-rumah lama.",
            "Perusahaan mengutusnya pergi ke Beijing."
        )
    ),

    Exercise(
        id = "u182_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong simpan tiket ini.",
        targetHanzi = "请 保留 这 张 票。",
        targetPinyin = "Qǐng bǎoliú zhè zhāng piào.",
        wordChips = listOf("保留:bǎoliú", "票。:piào.", "张:zhāng", "请:Qǐng", "这:zhè"),
        correctAnswer = "请,保留,这,张,票。",
        illustrationRes = 0,
        audioToSpeak = "请保留这张票。"
    ),

    Exercise(
        id = "u182_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya mendengarkan lagu ini berulang kali.",
        targetHanzi = "我 反复 听 这 首歌。",
        targetPinyin = "Wǒ fǎnfù tīng zhè shǒugē.",
        wordChips = listOf("听:tīng", "反复:fǎnfù", "我:Wǒ", "这:zhè", "首歌。:shǒugē."),
        correctAnswer = "我,反复,听,这,首歌。",
        audioToSpeak = "我反复听这首歌。"
    )
)

val bab182Stage5Part2Exercises = listOf(
    Exercise(
        id = "u182_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "复制",
        targetPinyin = "fùzhì",
        targetTranslation = "menyalin, menggandakan",
        correctAnswer = "menyalin, menggandakan",
        audioToSpeak = "复制",
        pictureOptions = listOf(
            PictureOption("u182_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u182_s5_p2_opt1_1", "menyalin, menggandakan", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u182_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u182_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u182_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保留",
        targetPinyin = "bǎoliú",
        targetTranslation = "mempertahankan, menyimpan",
        correctAnswer = "mempertahankan, menyimpan",
        audioToSpeak = "保留",
        pictureOptions = listOf(
            PictureOption("u182_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u182_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u182_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u182_s5_p2_opt2_1", "mempertahankan, menyimpan", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u182_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反复",
        targetPinyin = "fǎnfù",
        targetTranslation = "berulang kali; mengulang",
        correctAnswer = "berulang kali; mengulang",
        audioToSpeak = "反复",
        pictureOptions = listOf(
            PictureOption("u182_s5_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u182_s5_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u182_s5_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u182_s5_p2_q3_pc1_opt2", "berulang kali; mengulang", "", R.drawable.art_med_bed_rest, true)
        )
    ),
    Exercise(
        id = "u182_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s5_p2_m3_1", "反复", "fǎnfù", "berulang kali; mengulang"),
            MatchPairItem("u182_s5_p2_m3_2", "复制", "fùzhì", "menyalin, menggandakan"),
            MatchPairItem("u182_s5_p2_m3_3", "保留", "bǎoliú", "mempertahankan, menyimpan")
        )
    ),

    Exercise(
        id = "u182_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyalin, menggandakan",
        sentenceWithBlank = "复制 (________)",
        targetHanzi = "复制",
        targetPinyin = "fùzhì",
        correctAnswer = "fuzhi",
        keyboardKeys = listOf("f", "u", "z", "h", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "复制"
    ),

    Exercise(
        id = "u182_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempertahankan, menyimpan",
        sentenceWithBlank = "保留 (________)",
        targetHanzi = "保留",
        targetPinyin = "bǎoliú",
        correctAnswer = "baoliu",
        keyboardKeys = listOf("b", "a", "o", "l", "i", "u", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "保留"
    ),

    Exercise(
        id = "u182_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 帮 我 复制 这份 文件。",
        targetPinyin = "Qǐng bāng wǒ fùzhì zhèfèn wénjiàn.",
        targetTranslation = "Tolong bantu saya menyalin dokumen ini.",
        correctAnswer = "Tolong bantu saya menyalin dokumen ini.",
        audioToSpeak = "请帮我复制这份文件。",
        options = listOf(
            "Tolong bantu saya menyalin dokumen ini.",
            "Ponsel sudah terhubung ke jaringan.",
            "Waktunya sudah mendekati pukul sepuluh.",
            "Jembatan ini menghubungkan dua kota."
        )
    ),

    Exercise(
        id = "u182_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 里 保留 了 老 房子。",
        targetPinyin = "Zhè lǐ bǎoliú le lǎo fángzi.",
        targetTranslation = "Di sini masih dipertahankan rumah-rumah lama.",
        correctAnswer = "Di sini masih dipertahankan rumah-rumah lama.",
        illustrationRes = 0,
        audioToSpeak = "这里保留了老房子。",
        options = listOf(
            "Di sini masih dipertahankan rumah-rumah lama.",
            "Tolong bantu saya menyalin dokumen ini.",
            "Perusahaan mengutusnya pergi ke Beijing.",
            "Saya suka buku jenis ini."
        )
    ),

    Exercise(
        id = "u182_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong bantu saya menyalin dokumen ini.",
        targetHanzi = "请 帮 我 复制 这份 文件。",
        targetPinyin = "Qǐng bāng wǒ fùzhì zhèfèn wénjiàn.",
        wordChips = listOf("我:wǒ", "文件。:wénjiàn.", "帮:bāng", "复制:fùzhì", "这份:zhèfèn", "请:Qǐng"),
        correctAnswer = "请,帮,我,复制,这份,文件。",
        illustrationRes = 0,
        audioToSpeak = "请帮我复制这份文件。"
    ),

    Exercise(
        id = "u182_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sini masih dipertahankan rumah-rumah lama.",
        targetHanzi = "这 里 保留 了 老 房子。",
        targetPinyin = "Zhè lǐ bǎoliú le lǎo fángzi.",
        wordChips = listOf("保留:bǎoliú", "这:Zhè", "老:lǎo", "房子。:fángzi.", "里:lǐ", "了:le"),
        correctAnswer = "这,里,保留,了,老,房子。",
        audioToSpeak = "这里保留了老房子。"
    )
)
