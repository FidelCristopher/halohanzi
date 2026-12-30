package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab221Stage4Part1Exercises = listOf(
    Exercise(
        id = "u221_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "图片上的字太小了请放大一点看",
        targetPinyin = "Túpiàn shàng de zì tài xiǎo le qǐng fàngdà yìdiǎn kàn",
        targetTranslation = "Tulisan di gambar terlalu kecil, tolong perbesar sedikit.",
        dialogueSpeakerText = "周末孩子们在草坪上开心地放飞风筝",
        dialogueSpeakerPinyin = "Zhōumò háizi men zài cǎopíng shàng kāixīn de fàngfēi fēngzheng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("看:kàn", "放大:fàngdà", "一点:yìdiǎn", "上:shàng", "字:zì", "请:qǐng", "的:de", "小:xiǎo", "图片:Túpiàn", "太:tài", "了:le"),
        correctAnswer = "图片,上,的,字,太,小,了,请,放大,一点,看",
        audioToSpeak = "图片上的字太小了请放大一点看"
    ),
    Exercise(
        id = "u221_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末孩子们在草坪上开心地放飞风筝",
        targetPinyin = "Zhōumò háizi men zài cǎopíng shàng kāixīn de fàngfēi fēngzheng",
        targetTranslation = "Akhir pekan anak-anak gembira menerbangkan layangan di lapangan rumput.",
        dialogueSpeakerText = "图片上的字太小了请放大一点看",
        dialogueSpeakerPinyin = "Túpiàn shàng de zì tài xiǎo le qǐng fàngdà yìdiǎn kàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("开心:kāixīn", "上:shàng", "周末:Zhōumò", "在:zài", "放飞:fàngfēi", "们:men", "风筝:fēngzheng", "孩子:háizi", "草坪:cǎopíng", "地:de"),
        correctAnswer = "周末,孩子,们,在,草坪,上,开心,地,放飞,风筝",
        audioToSpeak = "周末孩子们在草坪上开心地放飞风筝"
    ),
    Exercise(
        id = "u221_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "图片上的字太小了请放大一点看",
        targetPinyin = "Túpiàn shàng de zì tài xiǎo le qǐng fàngdà yìdiǎn kàn",
        targetTranslation = "Tulisan di gambar terlalu kecil, tolong perbesar sedikit.",
        sentenceWithBlank = "____ 上 的 字 太 小 了 请 放大 一点 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("图片:Túpiàn", "看:kàn", "放大:fàngdà", "一点:yìdiǎn"),
        correctAnswer = "图片,看",
        audioToSpeak = "图片上的字太小了请放大一点看"
    ),
    Exercise(
        id = "u221_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末孩子们在草坪上开心地放飞风筝",
        targetPinyin = "Zhōumò háizi men zài cǎopíng shàng kāixīn de fàngfēi fēngzheng",
        targetTranslation = "Akhir pekan anak-anak gembira menerbangkan layangan di lapangan rumput.",
        sentenceWithBlank = "____ 孩子 们 在 草坪 上 开心 地 放飞 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "风筝:fēngzheng", "开心:kāixīn", "上:shàng"),
        correctAnswer = "周末,风筝",
        audioToSpeak = "周末孩子们在草坪上开心地放飞风筝"
    ),
    Exercise(
        id = "u221_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放大",
        targetPinyin = "fàngdà",
        targetTranslation = "memperbesar (gambar/masalah)",
        correctAnswer = "memperbesar (gambar/masalah)",
        audioToSpeak = "放大",
        pictureOptions = listOf(
            PictureOption("u221_s4_p1_opt1_1", "memperbesar (gambar/masalah)", "", R.drawable.art_digi_camera, true),
            PictureOption("u221_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u221_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u221_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u221_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放飞",
        targetPinyin = "fàngfēi",
        targetTranslation = "menerbangkan",
        correctAnswer = "menerbangkan",
        audioToSpeak = "放飞",
        pictureOptions = listOf(
            PictureOption("u221_s4_p1_opt2_1", "menerbangkan", "", R.drawable.art_tour_airport, true),
            PictureOption("u221_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u221_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u221_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u221_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "解放",
        targetPinyin = "jiěfàng",
        targetTranslation = "membebaskan",
        correctAnswer = "membebaskan",
        audioToSpeak = "解放",
        pictureOptions = listOf(
            PictureOption("u221_s4_p1_q3_pc1_opt3", "membebaskan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u221_s4_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u221_s4_p1_q3_pc1_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u221_s4_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u221_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u221_s4_p1_m3_1", "放大", "fàngdà", "memperbesar (gambar/masalah)"),
            MatchPairItem("u221_s4_p1_m3_2", "放飞", "fàngfēi", "menerbangkan"),
            MatchPairItem("u221_s4_p1_m3_3", "解放", "jiěfàng", "membebaskan")
        )
    ),

    Exercise(
        id = "u221_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperbesar (gambar/masalah)",
        sentenceWithBlank = "放大 (________)",
        targetHanzi = "放大",
        targetPinyin = "fàngdà",
        correctAnswer = "fangda",
        keyboardKeys = listOf("f", "a", "n", "g", "d", "e", "i", "o", "u", "h", "s", "t"),
        audioToSpeak = "放大"
    ),

    Exercise(
        id = "u221_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerbangkan",
        sentenceWithBlank = "放飞 (________)",
        targetHanzi = "放飞",
        targetPinyin = "fàngfēi",
        correctAnswer = "fangfei",
        keyboardKeys = listOf("f", "a", "n", "g", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "放飞"
    ),

    Exercise(
        id = "u221_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "图片 上 的 字 太 小 了 请 放大 一点 看",
        targetPinyin = "Túpiàn shàng de zì tài xiǎo le qǐng fàngdà yìdiǎn kàn",
        targetTranslation = "Tulisan di gambar terlalu kecil, tolong perbesar sedikit.",
        correctAnswer = "Tulisan di gambar terlalu kecil, tolong perbesar sedikit.",
        audioToSpeak = "图片上的字太小了请放大一点看",
        options = listOf(
            "Tulisan di gambar terlalu kecil, tolong perbesar sedikit.",
            "Pemegang kartu pelajar bisa membeli tiket setengah harga di museum.",
            "Buku-buku di rak tertata sangat rapi.",
            "Daya tahan baterai ini sangat awet."
        )
    ),

    Exercise(
        id = "u221_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 孩子 们 在 草坪 上 开心 地 放飞 风筝",
        targetPinyin = "Zhōumò háizi men zài cǎopíng shàng kāixīn de fàngfēi fēngzheng",
        targetTranslation = "Akhir pekan anak-anak gembira menerbangkan layangan di lapangan rumput.",
        correctAnswer = "Akhir pekan anak-anak gembira menerbangkan layangan di lapangan rumput.",
        illustrationRes = 0,
        audioToSpeak = "周末孩子们在草坪上开心地放飞风筝",
        options = listOf(
            "Akhir pekan anak-anak gembira menerbangkan layangan di lapangan rumput.",
            "Jangan membesar-besarkan kekurangan kecil orang lain.",
            "Rancangan desainnya mendapat pengakuan tinggi dari klien.",
            "Tanpa izin dilarang memotret di dalam ruang pameran."
        )
    ),

    Exercise(
        id = "u221_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tulisan di gambar terlalu kecil, tolong perbesar sedikit.",
        targetHanzi = "图片 上 的 字 太 小 了 请 放大 一点 看",
        targetPinyin = "Túpiàn shàng de zì tài xiǎo le qǐng fàngdà yìdiǎn kàn",
        wordChips = listOf("看:kàn", "放大:fàngdà", "一点:yìdiǎn", "上:shàng", "字:zì", "请:qǐng", "的:de", "小:xiǎo", "图片:Túpiàn", "太:tài", "了:le"),
        correctAnswer = "图片,上,的,字,太,小,了,请,放大,一点,看",
        illustrationRes = 0,
        audioToSpeak = "图片上的字太小了请放大一点看"
    ),

    Exercise(
        id = "u221_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan anak-anak gembira menerbangkan layangan di lapangan rumput.",
        targetHanzi = "周末 孩子 们 在 草坪 上 开心 地 放飞 风筝",
        targetPinyin = "Zhōumò háizi men zài cǎopíng shàng kāixīn de fàngfēi fēngzheng",
        wordChips = listOf("开心:kāixīn", "上:shàng", "周末:Zhōumò", "在:zài", "放飞:fàngfēi", "们:men", "风筝:fēngzheng", "孩子:háizi", "草坪:cǎopíng", "地:de"),
        correctAnswer = "周末,孩子,们,在,草坪,上,开心,地,放飞,风筝",
        audioToSpeak = "周末孩子们在草坪上开心地放飞风筝"
    )
)

val bab221Stage4Part2Exercises = listOf(
    Exercise(
        id = "u221_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放飞",
        targetPinyin = "fàngfēi",
        targetTranslation = "menerbangkan",
        correctAnswer = "menerbangkan",
        audioToSpeak = "放飞",
        pictureOptions = listOf(
            PictureOption("u221_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u221_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u221_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u221_s4_p2_opt1_1", "menerbangkan", "", R.drawable.art_tour_airport, true)
        )
    ),

    Exercise(
        id = "u221_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "解放",
        targetPinyin = "jiěfàng",
        targetTranslation = "membebaskan",
        correctAnswer = "membebaskan",
        audioToSpeak = "解放",
        pictureOptions = listOf(
            PictureOption("u221_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u221_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u221_s4_p2_opt2_1", "membebaskan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u221_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u221_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放大",
        targetPinyin = "fàngdà",
        targetTranslation = "memperbesar (gambar/masalah)",
        correctAnswer = "memperbesar (gambar/masalah)",
        audioToSpeak = "放大",
        pictureOptions = listOf(
            PictureOption("u221_s4_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u221_s4_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u221_s4_p2_q3_pc1_opt3", "memperbesar (gambar/masalah)", "", R.drawable.art_digi_camera, true),
            PictureOption("u221_s4_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u221_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u221_s4_p2_m3_1", "放大", "fàngdà", "memperbesar (gambar/masalah)"),
            MatchPairItem("u221_s4_p2_m3_2", "放飞", "fàngfēi", "menerbangkan"),
            MatchPairItem("u221_s4_p2_m3_3", "解放", "jiěfàng", "membebaskan")
        )
    ),

    Exercise(
        id = "u221_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerbangkan",
        sentenceWithBlank = "放飞 (________)",
        targetHanzi = "放飞",
        targetPinyin = "fàngfēi",
        correctAnswer = "fangfei",
        keyboardKeys = listOf("f", "a", "n", "g", "e", "i", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "放飞"
    ),

    Exercise(
        id = "u221_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membebaskan",
        sentenceWithBlank = "解放 (________)",
        targetHanzi = "解放",
        targetPinyin = "jiěfàng",
        correctAnswer = "jiefang",
        keyboardKeys = listOf("j", "i", "e", "f", "a", "n", "g", "o", "u", "h", "s", "t"),
        audioToSpeak = "解放"
    ),

    Exercise(
        id = "u221_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "洗碗机 彻底 解放 了 妈妈 的 双手",
        targetPinyin = "Xǐwǎnjī chèdǐ jiěfàng le māma de shuāngshǒu",
        targetTranslation = "Mesin pencuci piring benar-benar membebaskan kedua tangan ibu.",
        correctAnswer = "Mesin pencuci piring benar-benar membebaskan kedua tangan ibu.",
        audioToSpeak = "洗碗机彻底解放了妈妈的双手",
        options = listOf(
            "Mesin pencuci piring benar-benar membebaskan kedua tangan ibu.",
            "Buku-buku di rak tertata sangat rapi.",
            "Daya tahan baterai ini sangat awet.",
            "Tulisan di gambar terlalu kecil, tolong perbesar sedikit."
        )
    ),

    Exercise(
        id = "u221_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "不要 把 别人 的 小 缺点 无限 放大",
        targetPinyin = "Búyào bǎ biérén de xiǎo quēdiǎn wúxiàn fàngdà",
        targetTranslation = "Jangan membesar-besarkan kekurangan kecil orang lain.",
        correctAnswer = "Jangan membesar-besarkan kekurangan kecil orang lain.",
        illustrationRes = 0,
        audioToSpeak = "不要把别人的小缺点无限放大",
        options = listOf(
            "Jangan membesar-besarkan kekurangan kecil orang lain.",
            "Rancangan desainnya mendapat pengakuan tinggi dari klien.",
            "Tanpa izin dilarang memotret di dalam ruang pameran.",
            "Ibu berulang kali berpesan agar saya selalu berhati-hati di jalan."
        )
    ),

    Exercise(
        id = "u221_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mesin pencuci piring benar-benar membebaskan kedua tangan ibu.",
        targetHanzi = "洗碗机 彻底 解放 了 妈妈 的 双手",
        targetPinyin = "Xǐwǎnjī chèdǐ jiěfàng le māma de shuāngshǒu",
        wordChips = listOf("了:le", "解放:jiěfàng", "的:de", "妈妈:māma", "洗碗机:Xǐwǎnjī", "双手:shuāngshǒu", "彻底:chèdǐ"),
        correctAnswer = "洗碗机,彻底,解放,了,妈妈,的,双手",
        illustrationRes = 0,
        audioToSpeak = "洗碗机彻底解放了妈妈的双手"
    ),

    Exercise(
        id = "u221_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan membesar-besarkan kekurangan kecil orang lain.",
        targetHanzi = "不要 把 别人 的 小 缺点 无限 放大",
        targetPinyin = "Búyào bǎ biérén de xiǎo quēdiǎn wúxiàn fàngdà",
        wordChips = listOf("缺点:quēdiǎn", "的:de", "小:xiǎo", "无限:wúxiàn", "放大:fàngdà", "别人:biérén", "不要:Búyào", "把:bǎ"),
        correctAnswer = "不要,把,别人,的,小,缺点,无限,放大",
        audioToSpeak = "不要把别人的小缺点无限放大"
    )
)
