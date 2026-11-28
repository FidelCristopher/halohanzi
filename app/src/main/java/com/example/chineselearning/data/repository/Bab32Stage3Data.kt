package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab32Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (牙 -> gigi)
    Exercise(
        id = "u32_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牙",
        targetPinyin = "yá",
        targetTranslation = "gigi",
        correctAnswer = "gigi",
        audioToSpeak = "牙",
        pictureOptions = listOf(
            PictureOption("u32_s3_p1_opt1", "gigi", "", R.drawable.art_person_dokter, true),
            PictureOption("u32_s3_p1_opt2", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u32_s3_p1_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u32_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Setiap hari rajin sikat gigi, gigi sehat.)
    Exercise(
        id = "u32_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap hari rajin sikat gigi, gigi baru bisa sehat.",
        targetHanzi = "每天 坚持 刷牙 ， 牙齿 才 会 健康 。",
        targetPinyin = "Měitiān jiānchí shuāyá , yáchǐ cái huì jiànkāng .",
        wordChips = listOf("每天:měitiān", "坚持:jiānchí", "刷牙:shuāyá", "，:,", "牙齿:yáchǐ", "才:cái", "会:huì", "健康:jiànkāng", "。:.", "脚:jiǎo"),
        correctAnswer = "每天,坚持,刷牙,，,牙齿,才,会,健康,。",
        audioToSpeak = "每天坚持刷牙，牙齿才会健康。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Gigi & Kaki)
    Exercise(
        id = "u32_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s3_p1_m1", "牙", "yá", "gigi"),
            MatchPairItem("u32_s3_p1_m2", "脚", "jiǎo", "kaki / telapak kaki"),
            MatchPairItem("u32_s3_p1_m3", "刷牙", "shuāyá", "menyikat gigi"),
            MatchPairItem("u32_s3_p1_m4", "健康", "jiànkāng", "sehat")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (gigi -> yá)
    Exercise(
        id = "u32_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gigi",
        sentenceWithBlank = "牙 (________)",
        targetHanzi = "牙",
        targetPinyin = "yá",
        correctAnswer = "ya",
        keyboardKeys = listOf("y", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "牙"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u32_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di jalan gunung berjalan setengah hari, kaki terasa pegal.",
        targetHanzi = "在 山路 上 走 了 半天 ， 脚 走酸 了 。",
        targetPinyin = "Zài shānlù shang zǒu le bàntiān , jiǎo zǒusuān le .",
        wordChips = listOf("在:zài", "山路:shānlù", "上:shang", "走:zǒu", "了:le", "半天:bàntiān", "，:,", "脚:jiǎo", "走酸:zǒusuān", "了:le", "。:."),
        correctAnswer = "在,山路,上,走,了,半天,，,脚,走酸,了,。",
        illustrationRes = 0,
        audioToSpeak = "在山路上走了半天，脚走酸了。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u32_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 的 牙 有点儿 疼 ， 今天 要 去 医院 。",
        targetPinyin = "Wǒ de yá yǒudiǎnr téng , jīntiān yào qù yīyuàn .",
        targetTranslation = "Gigi saya agak sakit, hari ini harus pergi ke rumah sakit.",
        correctAnswer = "Wǒ de yá yǒudiǎnr téng , jīntiān yào qù yīyuàn .\n我 的 牙 有点儿 疼 ， 今天 要 去 医院 。",
        options = listOf(
            "Wǒ de yá yǒudiǎnr téng , jīntiān yào qù yīyuàn .\n我 的 牙 有点儿 疼 ， 今天 要 去 医院 。",
            "Wǒ de jiǎo yǒudiǎnr suān , jīntiān xiǎng zài jiā xiūxi .\n我 的 脚 有点儿 酸 ， 今天 想 在 家 休息 。",
            "Wǒ de tóu yǒudiǎnr yūn , jīntiān xiǎng zài sùshè shuìjiào .\n我 的 头 有点儿 晕 ， 今天 想 在 宿舍 睡觉 。"
        ),
        audioToSpeak = "我的牙有点儿疼，今天要去医院。"
    ),

    // 7. Soal 7: Pilihan Gambar (脚 -> kaki / telapak kaki)
    Exercise(
        id = "u32_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脚",
        targetPinyin = "jiǎo",
        targetTranslation = "kaki / telapak kaki",
        correctAnswer = "kaki / telapak kaki",
        audioToSpeak = "脚",
        pictureOptions = listOf(
            PictureOption("u32_s3_p1_opt7_1", "kaki / telapak kaki", "", R.drawable.art_child_boy, true),
            PictureOption("u32_s3_p1_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u32_s3_p1_opt7_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u32_s3_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (kaki -> jiǎo)
    Exercise(
        id = "u32_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kaki / telapak kaki",
        sentenceWithBlank = "脚 (________)",
        targetHanzi = "脚",
        targetPinyin = "jiǎo",
        correctAnswer = "jiao",
        keyboardKeys = listOf("j", "i", "a", "o", "e", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "脚"
    ),

    // 9. Soal 9: Susun Kalimat (Kaki anak itu memakai sepatu putih.)
    Exercise(
        id = "u32_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kaki anak kecil itu memakai sepasang sepatu putih.",
        targetHanzi = "那个 小孩 的 脚 上 穿 着 白 鞋 。",
        targetPinyin = "Nàge xiǎohái de jiǎo shang chuān zhe bái xié .",
        wordChips = listOf("那个:nàge", "小孩:xiǎohái", "的:de", "脚:jiǎo", "上:shang", "穿:chuān", "着:zhe", "白:bái", "鞋:xié", "。:.", "手:shǒu"),
        correctAnswer = "那个,小孩,的,脚,上,穿,着,白,鞋,。",
        audioToSpeak = "那个小孩的脚上穿着白鞋。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Gigi & Kaki)
    Exercise(
        id = "u32_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s3_p1_m10_1", "牙", "yá", "gigi"),
            MatchPairItem("u32_s3_p1_m10_2", "脚", "jiǎo", "kaki / telapak kaki"),
            MatchPairItem("u32_s3_p1_m10_3", "半天", "bàntiān", "lama / setengah hari"),
            MatchPairItem("u32_s3_p1_m10_4", "白鞋", "bái xié", "sepatu putih")
        )
    )
)

val bab32Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (腿 -> tungkai kaki)
    Exercise(
        id = "u32_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "腿",
        targetPinyin = "tuǐ",
        targetTranslation = "tungkai kaki",
        correctAnswer = "tungkai kaki",
        audioToSpeak = "腿",
        pictureOptions = listOf(
            PictureOption("u32_s3_p2_opt1", "tungkai kaki", "", R.drawable.art_child_boy, true),
            PictureOption("u32_s3_p2_opt2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u32_s3_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u32_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Saat main bola dia terbentur tungkai kaki.)
    Exercise(
        id = "u32_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ketika main bola dia tidak sengaja terbentur kakinya.",
        targetHanzi = "踢球 的 时候 他 不 小心 碰伤 了 腿 。",
        targetPinyin = "Tīqiú de shíhou tā bù xiǎoxīn pèngshāng le tuǐ .",
        wordChips = listOf("踢球:tīqiú", "的:de", "时候:shíhou", "他:tā", "不:bù", "小心:xiǎoxīn", "碰伤:pèngshāng", "了:le", "腿:tuǐ", "。:.", "脚:jiǎo"),
        correctAnswer = "踢球,的,时候,他,不,小心,碰伤,了,腿,。",
        audioToSpeak = "踢球的时候他不小心碰伤了腿。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tungkai & Ukuran)
    Exercise(
        id = "u32_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s3_p2_m1", "腿", "tuǐ", "tungkai kaki"),
            MatchPairItem("u32_s3_p2_m2", "大小", "dàxiǎo", "ukuran / besar-kecil"),
            MatchPairItem("u32_s3_p2_m3", "踢球", "tīqiú", "bermain bola"),
            MatchPairItem("u32_s3_p2_m4", "合适", "héshì", "pas / cocok")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (tungkai kaki -> tuǐ)
    Exercise(
        id = "u32_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tungkai kaki",
        sentenceWithBlank = "腿 (________)",
        targetHanzi = "腿",
        targetPinyin = "tuǐ",
        correctAnswer = "tui",
        keyboardKeys = listOf("t", "u", "i", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "腿"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u32_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ukuran sepasang sepatu baru ini pas sekali.",
        targetHanzi = "这 双 新 鞋 的 大小 正 合适 。",
        targetPinyin = "Zhè shuāng xīn xié de dàxiǎo zhèng héshì .",
        wordChips = listOf("这:zhè", "双:shuāng", "新:xīn", "鞋:xié", "的:de", "大小:dàxiǎo", "正:zhèng", "合适:héshì", "。:.", "腿:tuǐ"),
        correctAnswer = "这,双,新,鞋,的,大小,正,合适,。",
        illustrationRes = 0,
        audioToSpeak = "这双新鞋的大小正合适。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u32_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 的 腿 很 长 ， 跑步 跑 得 很 快 。",
        targetPinyin = "Tā de tuǐ hěn cháng , pǎobù pǎo de hěn kuài .",
        targetTranslation = "Kakinya sangat panjang, berlarinya sangat kencang.",
        correctAnswer = "Tā de tuǐ hěn cháng , pǎobù pǎo de hěn kuài .\n他 的 腿 很 长 ， 跑步 跑 得 很 快 。",
        options = listOf(
            "Tā de tuǐ hěn cháng , pǎobù pǎo de hěn kuài .\n他 的 腿 很 长 ， 跑步 跑 得 很 快 。",
            "Tā de shǒu hěn dà , dǎqiú dǎ de hěn hǎo .\n他 的 手 很 大 ， 打球 打 得 很 好 。",
            "Tā de gè hěn gāo , tiàogāo tiào de hěn yuǎn .\n他 的 个 很 高 ， 跳高 跳 得 很 远 。"
        ),
        audioToSpeak = "他的腿很长，跑步跑得很快。"
    ),

    // 7. Soal 7: Pilihan Gambar (大小 -> ukuran)
    Exercise(
        id = "u32_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大小",
        targetPinyin = "dàxiǎo",
        targetTranslation = "ukuran",
        correctAnswer = "ukuran",
        audioToSpeak = "大小",
        pictureOptions = listOf(
            PictureOption("u32_s3_p2_opt7_1", "ukuran", "", R.drawable.art_child_boy, true),
            PictureOption("u32_s3_p2_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u32_s3_p2_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u32_s3_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (ukuran -> dàxiǎo)
    Exercise(
        id = "u32_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ukuran",
        sentenceWithBlank = "大小 (________)",
        targetHanzi = "大小",
        targetPinyin = "dàxiǎo",
        correctAnswer = "daxiao",
        keyboardKeys = listOf("d", "a", "x", "i", "o", "e", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "大小"
    ),

    // 9. Soal 9: Susun Kalimat (Bolehkah saya mencoba ukuran baju ini?)
    Exercise(
        id = "u32_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bolehkah saya mencoba ukuran pakaian ini?",
        targetHanzi = "请问 我 能 试 一下 这 件 衣服 的 大小 吗 ？",
        targetPinyin = "Qǐngwèn wǒ néng shì yíxià zhè jiàn yīfu de dàxiǎo ma ?",
        wordChips = listOf("请问:qǐngwèn", "我:wǒ", "能:néng", "试:shì", "一下:yíxià", "这:zhè", "件:jiàn", "衣服:yīfu", "的:de", "大小:dàxiǎo", "吗？:ma?", "鞋:xié"),
        correctAnswer = "请问,我,能,试,一下,这,件,衣服,的,大小,吗？",
        audioToSpeak = "请问我能试一下这件衣服的大小吗？"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Tungkai & Ukuran)
    Exercise(
        id = "u32_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s3_p2_m10_1", "腿", "tuǐ", "tungkai kaki"),
            MatchPairItem("u32_s3_p2_m10_2", "大小", "dàxiǎo", "ukuran"),
            MatchPairItem("u32_s3_p2_m3", "新鞋", "xīn xié", "sepatu baru"),
            MatchPairItem("u32_s3_p2_m4", "试一下", "shì yíxià", "mencoba sebentar")
        )
    )
)
