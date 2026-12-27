package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab184Stage2Part1Exercises = listOf(
    Exercise(
        id = "u184_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "短处",
        targetPinyin = "duǎnchù",
        targetTranslation = "kekurangan / kelemahan",
        correctAnswer = "kekurangan / kelemahan",
        audioToSpeak = "短处",
        pictureOptions = listOf(
            PictureOption("u184_s2_p1_opt1_1", "kekurangan / kelemahan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u184_s2_p1_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u184_s2_p1_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u184_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u184_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "高度",
        targetPinyin = "gāodù",
        targetTranslation = "ketinggian / tingkat tinggi",
        correctAnswer = "ketinggian / tingkat tinggi",
        audioToSpeak = "高度",
        pictureOptions = listOf(
            PictureOption("u184_s2_p1_opt2_1", "ketinggian / tingkat tinggi", "", R.drawable.art_body_height, true),
            PictureOption("u184_s2_p1_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u184_s2_p1_opt2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u184_s2_p1_opt2_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u184_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s2_p1_m3_1", "短处", "duǎnchù", "kekurangan / kelemahan"),
            MatchPairItem("u184_s2_p1_m3_2", "高度", "gāodù", "ketinggian / tingkat tinggi"),
            MatchPairItem("u184_s2_p1_m3_3", "观点", "guāndiǎn", "pandangan / opini"),
            MatchPairItem("u184_s2_p1_m3_4", "好评", "hǎopíng", "ulasan positif / pujian")
        )
    ),

    Exercise(
        id = "u184_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kekurangan / kelemahan",
        sentenceWithBlank = "短处 (________)",
        targetHanzi = "短处",
        targetPinyin = "duǎnchù",
        correctAnswer = "duanchu",
        keyboardKeys = listOf("d", "u", "a", "n", "c", "h", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "短处"
    ),

    Exercise(
        id = "u184_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ketinggian / tingkat tinggi",
        sentenceWithBlank = "高度 (________)",
        targetHanzi = "高度",
        targetPinyin = "gāodù",
        correctAnswer = "gaodu",
        keyboardKeys = listOf("g", "a", "o", "d", "u", "e", "i", "n", "h", "s", "t", "l"),
        audioToSpeak = "高度"
    ),

    Exercise(
        id = "u184_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "认清 自己 的 短处 才 能 有针对性地 改进 。",
        targetPinyin = "Rènqīng zìjǐ de duǎnchù cái néng yǒuzhēnduìxìngde gǎijìn .",
        targetTranslation = "Mengenali kekurangan diri sendiri baru bisa memperbaiki secara tepat sasaran.",
        correctAnswer = "Mengenali kekurangan diri sendiri baru bisa memperbaiki secara tepat sasaran.",
        audioToSpeak = "认清自己的短处才能有针对性地改进。",
        options = listOf(
            "Mengenali kekurangan diri sendiri baru bisa memperbaiki secara tepat sasaran.",
            "Ketinggian menara pandang ini mencapai dua ratus meter.",
            "Dalam diskusi, semua orang bebas menyampaikan pandangannya.",
            "Restoran keluarga ini mendapat banyak ulasan positif."
        )
    ),

    Exercise(
        id = "u184_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公司 对 这 次 安全 演练 给予 了 高度 重视 。",
        targetPinyin = "Gōngsī duì zhè cì ānquán yǎnliàn jǐyǔ le gāodù zhòngshì .",
        targetTranslation = "Perusahaan memberikan perhatian tingkat tinggi pada latihan keselamatan ini.",
        correctAnswer = "Perusahaan memberikan perhatian tingkat tinggi pada latihan keselamatan ini.",
        illustrationRes = 0,
        audioToSpeak = "公司对这次安全演练给予了高度重视。",
        options = listOf(
            "Perusahaan memberikan perhatian tingkat tinggi pada latihan keselamatan ini.",
            "Jangan hanya melihat kekurangan orang lain, lihatlah kelebihannya.",
            "Pandangan kedua pembicara itu sangat menarik untuk disimak.",
            "Buku baru ini langsung meraih pujian dari para pembaca."
        )
    ),

    Exercise(
        id = "u184_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap orang punya kelebihan dan kekurangan, kita harus saling belajar.",
        targetHanzi = "每个人 都 有 长处 和 短处 ， 要 互相 学习 。",
        targetPinyin = "Měigèrén dōu yǒu chángchù hé duǎnchù , yào hùxiāng xuéxí .",
        wordChips = listOf("每个人:Měigèrén", "都:dōu", "有:yǒu", "长处:chángchù", "和:hé", "短处:duǎnchù", "，:,", "要:yào", "互相:hùxiāng", "学习:xuéxí", "。:."),
        correctAnswer = "每个人,都,有,长处,和,短处,，,要,互相,学习,。",
        illustrationRes = 0,
        audioToSpeak = "每个人都有长处和短处，要互相学习。"
    ),

    Exercise(
        id = "u184_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong sesuaikan ketinggian kursinya agar lebih nyaman diduduki.",
        targetHanzi = "请 调整 一下 椅子 的 高度 ， 坐 着 会 更 舒服 。",
        targetPinyin = "Qǐng tiáozhěng yíxià yǐzi de gāodù , zuò zhe huì gèng shūfu .",
        wordChips = listOf("请:Qǐng", "调整:tiáozhěng", "一下:yíxià", "椅子:yǐzi", "的:de", "高度:gāodù", "，:,", "坐:zuò", "着:zhe", "会:huì", "更:gèng", "舒服:shūfu", "。:."),
        correctAnswer = "请,调整,一下,椅子,的,高度,，,坐,着,会,更,舒服,。",
        audioToSpeak = "请调整一下椅子的高度，坐着会更舒服。"
    ),

    Exercise(
        id = "u184_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang memberikan penilaian yang sangat tinggi atas penampilan tim.",
        targetHanzi = "大家 对 团队 的 表现 给 予 了 高度 评价 。",
        targetPinyin = "Dàjiā duì tuánduì de biǎoxiàn gěi yǔ le gāodù píngjià .",
        wordChips = listOf("大家:Dàjiā", "对:duì", "团队:tuánduì", "的:de", "表现:biǎoxiàn", "给:gěi", "予:yǔ", "了:le", "高度:gāodù", "评价:píngjià", "。:."),
        correctAnswer = "大家,对,团队,的,表现,给,予,了,高度,评价,。",
        audioToSpeak = "大家对团队的表现给予了高度评价。"
    )
)

val bab184Stage2Part2Exercises = listOf(
    Exercise(
        id = "u184_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "观点",
        targetPinyin = "guāndiǎn",
        targetTranslation = "pandangan / opini",
        correctAnswer = "pandangan / opini",
        audioToSpeak = "观点",
        pictureOptions = listOf(
            PictureOption("u184_s2_p2_opt1_1", "pandangan / opini", "", R.drawable.art_log_question, true),
            PictureOption("u184_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u184_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u184_s2_p2_opt1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u184_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好评",
        targetPinyin = "hǎopíng",
        targetTranslation = "ulasan positif / pujian",
        correctAnswer = "ulasan positif / pujian",
        audioToSpeak = "好评",
        pictureOptions = listOf(
            PictureOption("u184_s2_p2_opt2_1", "ulasan positif / pujian", "", R.drawable.art_eval_trophy, true),
            PictureOption("u184_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u184_s2_p2_opt2_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u184_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u184_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u184_s2_p2_m3_1", "短处", "duǎnchù", "kekurangan / kelemahan"),
            MatchPairItem("u184_s2_p2_m3_2", "高度", "gāodù", "ketinggian / tingkat tinggi"),
            MatchPairItem("u184_s2_p2_m3_3", "观点", "guāndiǎn", "pandangan / opini"),
            MatchPairItem("u184_s2_p2_m3_4", "好评", "hǎopíng", "ulasan positif / pujian")
        )
    ),

    Exercise(
        id = "u184_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pandangan / opini",
        sentenceWithBlank = "观点 (________)",
        targetHanzi = "观点",
        targetPinyin = "guāndiǎn",
        correctAnswer = "guandian",
        keyboardKeys = listOf("g", "u", "a", "n", "d", "i", "e", "o", "h", "s", "t", "l"),
        audioToSpeak = "观点"
    ),

    Exercise(
        id = "u184_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ulasan positif / pujian",
        sentenceWithBlank = "好评 (________)",
        targetHanzi = "好评",
        targetPinyin = "hǎopíng",
        correctAnswer = "haoping",
        keyboardKeys = listOf("h", "a", "o", "p", "i", "n", "g", "e", "u", "s", "t", "l"),
        audioToSpeak = "好评"
    ),

    Exercise(
        id = "u184_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 非常 赞同 你 在 会上 提出 的 观点 。",
        targetPinyin = "Wǒ fēicháng zàntóng nǐ zài huìshàng tíchū de guāndiǎn .",
        targetTranslation = "Saya sangat setuju dengan pandangan yang kamu sampaikan di rapat.",
        correctAnswer = "Saya sangat setuju dengan pandangan yang kamu sampaikan di rapat.",
        audioToSpeak = "我非常赞同你在会上提出的观点。",
        options = listOf(
            "Saya sangat setuju dengan pandangan yang kamu sampaikan di rapat.",
            "Aplikasi belajar ini mendapat banyak ulasan positif dari pengguna.",
            "Menyadari kelemahan diri adalah langkah awal kemajuan.",
            "Pesawat terbang stabil pada ketinggian sepuluh ribu meter."
        )
    ),

    Exercise(
        id = "u184_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 款 新 耳机 上市 后 收获 了 许多 买家 好评 。",
        targetPinyin = "Zhè kuǎn xīn ěrjī shàngshì hòu shōuhuò le xǔduō mǎijiā hǎopíng .",
        targetTranslation = "Earphone baru ini setelah dirilis menuai banyak ulasan positif pembeli.",
        correctAnswer = "Earphone baru ini setelah dirilis menuai banyak ulasan positif pembeli.",
        illustrationRes = 0,
        audioToSpeak = "这款新耳机上市后收获了许多买家好评。",
        options = listOf(
            "Earphone baru ini setelah dirilis menuai banyak ulasan positif pembeli.",
            "Mari kita dengarkan pandangan berbeda dengan pikiran terbuka.",
            "Ia selalu berusaha memperbaiki kekurangannya sedikit demi sedikit.",
            "Ketinggian meja belajar ini pas untuk anak-anak."
        )
    ),

    Exercise(
        id = "u184_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong rangkum pandanganmu dengan bahasa yang singkat.",
        targetHanzi = "请 用 简短 的 语言 总结 一下 你 的 观点 。",
        targetPinyin = "Qǐng yòng jiǎnduǎn de yǔyán zǒngjié yíxià nǐ de guāndiǎn .",
        wordChips = listOf("请:Qǐng", "用:yòng", "简短:jiǎnduǎn", "的:de", "语言:yǔyán", "总结:zǒngjié", "一下:yíxià", "你:nǐ", "的:de", "观点:guāndiǎn", "。:."),
        correctAnswer = "请,用,简短,的,语言,总结,一下,你,的,观点,。",
        illustrationRes = 0,
        audioToSpeak = "请用简短的语言总结一下你的观点。"
    ),

    Exercise(
        id = "u184_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Film animasi ini meraih pujian serempak dari orang tua dan anak-anak.",
        targetHanzi = "这 部 动画片 赢得 了 家长 和 孩子 的 一致 好评 。",
        targetPinyin = "Zhè bù dònghuàpiàn yíngdé le jiāzhǎng hé háizi de yízhì hǎopíng .",
        wordChips = listOf("这:Zhè", "部:bù", "动画片:dònghuàpiàn", "赢得:yíngdé", "了:le", "家长:jiāzhǎng", "和:hé", "孩子:háizi", "的:de", "一致:yízhì", "好评:hǎopíng", "。:."),
        correctAnswer = "这,部,动画片,赢得,了,家长,和,孩子,的,一致,好评,。",
        audioToSpeak = "这部动画片赢得了家长和孩子的一致好评。"
    ),

    Exercise(
        id = "u184_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum membeli barang saya terbiasa melihat ulasan positif dan masukan orang dulu.",
        targetHanzi = "买 东西 前 我 习惯 先 看看 大家 的 好评 和 反馈 。",
        targetPinyin = "Mǎi dōngxi qián wǒ xíguàn xiān kànkan dàjiā de hǎopíng hé fǎnkuì .",
        wordChips = listOf("买:Mǎi", "东西:dōngxi", "前:qián", "我:wǒ", "习惯:xíguàn", "先:xiān", "看看:kànkan", "大家:dàjiā", "的:de", "好评:hǎopíng", "和:hé", "反馈:fǎnkuì", "。:."),
        correctAnswer = "买,东西,前,我,习惯,先,看看,大家,的,好评,和,反馈,。",
        audioToSpeak = "买东西前我习惯先看看大家的好评和反馈。"
    )
)
