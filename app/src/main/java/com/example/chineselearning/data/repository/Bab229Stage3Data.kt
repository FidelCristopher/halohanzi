package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab229Stage3Part1Exercises = listOf(
    Exercise(
        id = "u229_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "会议资料已经放在邮件的附件里了",
        targetPinyin = "Huìyì zīliào yǐjīng fàngzài yóujiàn de fùjiàn lǐ le",
        targetTranslation = "Materi rapat sudah dilampirkan di dalam lampiran email.",
        dialogueSpeakerText = "看外语电影时打开双语字幕很有帮助",
        dialogueSpeakerPinyin = "Kàn wàiyǔ diànyǐng shí dǎkāi shuāngyǔ zìmù hěn yǒu bāngzhù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("了:le", "资料:zīliào", "附件:fùjiàn", "的:de", "放在:fàngzài", "会议:Huìyì", "里:lǐ", "邮件:yóujiàn", "已经:yǐjīng"),
        correctAnswer = "会议,资料,已经,放在,邮件,的,附件,里,了",
        audioToSpeak = "会议资料已经放在邮件的附件里了"
    ),
    Exercise(
        id = "u229_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "看外语电影时打开双语字幕很有帮助",
        targetPinyin = "Kàn wàiyǔ diànyǐng shí dǎkāi shuāngyǔ zìmù hěn yǒu bāngzhù",
        targetTranslation = "Menonton film asing sambil menyalakan subtitle dwibahasa sangat membantu.",
        dialogueSpeakerText = "会议资料已经放在邮件的附件里了",
        dialogueSpeakerPinyin = "Huìyì zīliào yǐjīng fàngzài yóujiàn de fùjiàn lǐ le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("双语:shuāngyǔ", "看:Kàn", "帮助:bāngzhù", "有:yǒu", "字幕:zìmù", "时:shí", "很:hěn", "外语:wàiyǔ", "电影:diànyǐng", "打开:dǎkāi"),
        correctAnswer = "看,外语,电影,时,打开,双语,字幕,很,有,帮助",
        audioToSpeak = "看外语电影时打开双语字幕很有帮助"
    ),
    Exercise(
        id = "u229_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "会议资料已经放在邮件的附件里了",
        targetPinyin = "Huìyì zīliào yǐjīng fàngzài yóujiàn de fùjiàn lǐ le",
        targetTranslation = "Materi rapat sudah dilampirkan di dalam lampiran email.",
        sentenceWithBlank = "____ 资料 已经 放在 邮件 的 附件 里 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("会议:Huìyì", "了:le", "资料:zīliào", "附件:fùjiàn"),
        correctAnswer = "会议,了",
        audioToSpeak = "会议资料已经放在邮件的附件里了"
    ),
    Exercise(
        id = "u229_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "看外语电影时打开双语字幕很有帮助",
        targetPinyin = "Kàn wàiyǔ diànyǐng shí dǎkāi shuāngyǔ zìmù hěn yǒu bāngzhù",
        targetTranslation = "Menonton film asing sambil menyalakan subtitle dwibahasa sangat membantu.",
        sentenceWithBlank = "____ 外语 电影 时 打开 双语 字幕 很 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("看:Kàn", "帮助:bāngzhù", "双语:shuāngyǔ", "有:yǒu"),
        correctAnswer = "看,帮助",
        audioToSpeak = "看外语电影时打开双语字幕很有帮助"
    ),
    Exercise(
        id = "u229_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "附件",
        targetPinyin = "fùjiàn",
        targetTranslation = "lampiran (email) / aksesori",
        correctAnswer = "lampiran (email) / aksesori",
        audioToSpeak = "附件",
        pictureOptions = listOf(
            PictureOption("u229_s3_p1_opt1_1", "lampiran (email) / aksesori", "", R.drawable.art_edu_notebook, true),
            PictureOption("u229_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u229_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u229_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u229_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "字幕",
        targetPinyin = "zìmù",
        targetTranslation = "subtitle / takarir",
        correctAnswer = "subtitle / takarir",
        audioToSpeak = "字幕",
        pictureOptions = listOf(
            PictureOption("u229_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u229_s3_p1_opt2_1", "subtitle / takarir", "", R.drawable.art_digi_camera, true),
            PictureOption("u229_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u229_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u229_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "占据",
        targetPinyin = "zhànjù",
        targetTranslation = "menempati / mendominasi",
        correctAnswer = "menempati / mendominasi",
        audioToSpeak = "占据",
        pictureOptions = listOf(
            PictureOption("u229_s3_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u229_s3_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u229_s3_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u229_s3_p1_q3_pc1_opt4", "menempati / mendominasi", "", R.drawable.art_food_noodles, true)
        )
    ),
    Exercise(
        id = "u229_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u229_s3_p1_m3_1", "附件", "fùjiàn", "lampiran (email) / aksesori"),
            MatchPairItem("u229_s3_p1_m3_2", "字幕", "zìmù", "subtitle / takarir"),
            MatchPairItem("u229_s3_p1_m3_3", "占据", "zhànjù", "menempati / mendominasi")
        )
    ),

    Exercise(
        id = "u229_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lampiran (email) / aksesori",
        sentenceWithBlank = "附件 (________)",
        targetHanzi = "附件",
        targetPinyin = "fùjiàn",
        correctAnswer = "fujian",
        keyboardKeys = listOf("f", "u", "j", "i", "a", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "附件"
    ),

    Exercise(
        id = "u229_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "subtitle / takarir",
        sentenceWithBlank = "字幕 (________)",
        targetHanzi = "字幕",
        targetPinyin = "zìmù",
        correctAnswer = "zimu",
        keyboardKeys = listOf("z", "i", "m", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "字幕"
    ),

    Exercise(
        id = "u229_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "会议 资料 已经 放在 邮件 的 附件 里 了",
        targetPinyin = "Huìyì zīliào yǐjīng fàngzài yóujiàn de fùjiàn lǐ le",
        targetTranslation = "Materi rapat sudah dilampirkan di dalam lampiran email.",
        correctAnswer = "Materi rapat sudah dilampirkan di dalam lampiran email.",
        audioToSpeak = "会议资料已经放在邮件的附件里了",
        options = listOf(
            "Materi rapat sudah dilampirkan di dalam lampiran email.",
            "Buku ajar ini disusun bersama oleh para guru berpengalaman.",
            "Menonton film asing sambil menyalakan subtitle dwibahasa sangat membantu.",
            "Video HD di ponsel memakan ruang penyimpanan yang besar."
        )
    ),

    Exercise(
        id = "u229_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "看 外语 电影 时 打开 双语 字幕 很 有 帮助",
        targetPinyin = "Kàn wàiyǔ diànyǐng shí dǎkāi shuāngyǔ zìmù hěn yǒu bāngzhù",
        targetTranslation = "Menonton film asing sambil menyalakan subtitle dwibahasa sangat membantu.",
        correctAnswer = "Menonton film asing sambil menyalakan subtitle dwibahasa sangat membantu.",
        illustrationRes = 0,
        audioToSpeak = "看外语电影时打开双语字幕很有帮助",
        options = listOf(
            "Menonton film asing sambil menyalakan subtitle dwibahasa sangat membantu.",
            "Dari rumah ke bandara jarak tempuhnya sekitar empat puluh menit.",
            "Saat naik mobil harap kenakan sabuk pengaman sepanjang perjalanan.",
            "Pagi hari perahu nelayan pulang penuh muatan berlabuh di dermaga."
        )
    ),

    Exercise(
        id = "u229_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Materi rapat sudah dilampirkan di dalam lampiran email.",
        targetHanzi = "会议 资料 已经 放在 邮件 的 附件 里 了",
        targetPinyin = "Huìyì zīliào yǐjīng fàngzài yóujiàn de fùjiàn lǐ le",
        wordChips = listOf("了:le", "资料:zīliào", "附件:fùjiàn", "的:de", "放在:fàngzài", "会议:Huìyì", "里:lǐ", "邮件:yóujiàn", "已经:yǐjīng"),
        correctAnswer = "会议,资料,已经,放在,邮件,的,附件,里,了",
        illustrationRes = 0,
        audioToSpeak = "会议资料已经放在邮件的附件里了"
    ),

    Exercise(
        id = "u229_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menonton film asing sambil menyalakan subtitle dwibahasa sangat membantu.",
        targetHanzi = "看 外语 电影 时 打开 双语 字幕 很 有 帮助",
        targetPinyin = "Kàn wàiyǔ diànyǐng shí dǎkāi shuāngyǔ zìmù hěn yǒu bāngzhù",
        wordChips = listOf("双语:shuāngyǔ", "看:Kàn", "帮助:bāngzhù", "有:yǒu", "字幕:zìmù", "时:shí", "很:hěn", "外语:wàiyǔ", "电影:diànyǐng", "打开:dǎkāi"),
        correctAnswer = "看,外语,电影,时,打开,双语,字幕,很,有,帮助",
        audioToSpeak = "看外语电影时打开双语字幕很有帮助"
    )
)

val bab229Stage3Part2Exercises = listOf(
    Exercise(
        id = "u229_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "字幕",
        targetPinyin = "zìmù",
        targetTranslation = "subtitle / takarir",
        correctAnswer = "subtitle / takarir",
        audioToSpeak = "字幕",
        pictureOptions = listOf(
            PictureOption("u229_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u229_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u229_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u229_s3_p2_opt1_1", "subtitle / takarir", "", R.drawable.art_digi_camera, true)
        )
    ),

    Exercise(
        id = "u229_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "占据",
        targetPinyin = "zhànjù",
        targetTranslation = "menempati / mendominasi",
        correctAnswer = "menempati / mendominasi",
        audioToSpeak = "占据",
        pictureOptions = listOf(
            PictureOption("u229_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u229_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u229_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u229_s3_p2_opt2_1", "menempati / mendominasi", "", R.drawable.art_food_noodles, true)
        )
    ),

    Exercise(
        id = "u229_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "附件",
        targetPinyin = "fùjiàn",
        targetTranslation = "lampiran (email) / aksesori",
        correctAnswer = "lampiran (email) / aksesori",
        audioToSpeak = "附件",
        pictureOptions = listOf(
            PictureOption("u229_s3_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u229_s3_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u229_s3_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u229_s3_p2_q3_pc1_opt3", "lampiran (email) / aksesori", "", R.drawable.art_edu_notebook, true)
        )
    ),
    Exercise(
        id = "u229_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u229_s3_p2_m3_1", "附件", "fùjiàn", "lampiran (email) / aksesori"),
            MatchPairItem("u229_s3_p2_m3_2", "字幕", "zìmù", "subtitle / takarir"),
            MatchPairItem("u229_s3_p2_m3_3", "占据", "zhànjù", "menempati / mendominasi")
        )
    ),

    Exercise(
        id = "u229_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "subtitle / takarir",
        sentenceWithBlank = "字幕 (________)",
        targetHanzi = "字幕",
        targetPinyin = "zìmù",
        correctAnswer = "zimu",
        keyboardKeys = listOf("z", "i", "m", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "字幕"
    ),

    Exercise(
        id = "u229_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menempati / mendominasi",
        sentenceWithBlank = "占据 (________)",
        targetHanzi = "占据",
        targetPinyin = "zhànjù",
        correctAnswer = "zhanju",
        keyboardKeys = listOf("z", "h", "a", "n", "j", "u", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "占据"
    ),

    Exercise(
        id = "u229_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "手机 里 的 高清 视频 占据 了 很 大 空间",
        targetPinyin = "Shǒujī lǐ de gāoqīng shìpín zhànjù le hěn dà kōngjiān",
        targetTranslation = "Video HD di ponsel memakan ruang penyimpanan yang besar.",
        correctAnswer = "Video HD di ponsel memakan ruang penyimpanan yang besar.",
        audioToSpeak = "手机里的高清视频占据了很大空间",
        options = listOf(
            "Video HD di ponsel memakan ruang penyimpanan yang besar.",
            "Materi rapat sudah dilampirkan di dalam lampiran email.",
            "Menonton film asing sambil menyalakan subtitle dwibahasa sangat membantu.",
            "Mohon periksa daftar harga terbaru di lampiran email."
        )
    ),

    Exercise(
        id = "u229_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 查收 邮件 附件 中 的 最新 报价单",
        targetPinyin = "Qǐng cháshōu yóujiàn fùjiàn zhōng de zuìxīn bàojiàdān",
        targetTranslation = "Mohon periksa daftar harga terbaru di lampiran email.",
        correctAnswer = "Mohon periksa daftar harga terbaru di lampiran email.",
        illustrationRes = 0,
        audioToSpeak = "请查收邮件附件中的最新报价单",
        options = listOf(
            "Mohon periksa daftar harga terbaru di lampiran email.",
            "Saat naik mobil harap kenakan sabuk pengaman sepanjang perjalanan.",
            "Pagi hari perahu nelayan pulang penuh muatan berlabuh di dermaga.",
            "Pemandu menjelaskan dengan ramah sepanjang tur membuat kami dapat banyak ilmu."
        )
    ),

    Exercise(
        id = "u229_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Video HD di ponsel memakan ruang penyimpanan yang besar.",
        targetHanzi = "手机 里 的 高清 视频 占据 了 很 大 空间",
        targetPinyin = "Shǒujī lǐ de gāoqīng shìpín zhànjù le hěn dà kōngjiān",
        wordChips = listOf("很:hěn", "大:dà", "视频:shìpín", "手机:Shǒujī", "的:de", "占据:zhànjù", "高清:gāoqīng", "里:lǐ", "空间:kōngjiān", "了:le"),
        correctAnswer = "手机,里,的,高清,视频,占据,了,很,大,空间",
        illustrationRes = 0,
        audioToSpeak = "手机里的高清视频占据了很大空间"
    ),

    Exercise(
        id = "u229_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mohon periksa daftar harga terbaru di lampiran email.",
        targetHanzi = "请 查收 邮件 附件 中 的 最新 报价单",
        targetPinyin = "Qǐng cháshōu yóujiàn fùjiàn zhōng de zuìxīn bàojiàdān",
        wordChips = listOf("的:de", "中:zhōng", "请:Qǐng", "附件:fùjiàn", "最新:zuìxīn", "报价单:bàojiàdān", "邮件:yóujiàn", "查收:cháshōu"),
        correctAnswer = "请,查收,邮件,附件,中,的,最新,报价单",
        audioToSpeak = "请查收邮件附件中的最新报价单"
    )
)
