package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab209Stage5Part1Exercises = listOf(
    Exercise(
        id = "u209_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个不合理的提议遭到了大家的反对",
        targetPinyin = "Zhège bù hélǐ de tíyì zāodào le dàjiā de fǎnduì",
        targetTranslation = "Usulan yang tidak masuk akal ini mendapat penolakan semua orang.",
        dialogueSpeakerText = "机会难得千万别白白错过了",
        dialogueSpeakerPinyin = "Jīhuì nándé qiānwàn bié báibái cuòguò le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("不:bù", "的:de", "大家:dàjiā", "合理:hélǐ", "提议:tíyì", "了:le", "反对:fǎnduì", "这个:Zhège", "的:de", "遭到:zāodào"),
        correctAnswer = "这个,不,合理,的,提议,遭到,了,大家,的,反对",
        audioToSpeak = "这个不合理的提议遭到了大家的反对"
    ),
    Exercise(
        id = "u209_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "机会难得千万别白白错过了",
        targetPinyin = "Jīhuì nándé qiānwàn bié báibái cuòguò le",
        targetTranslation = "Kesempatan langka jangan sampai terlewat sia-sia.",
        dialogueSpeakerText = "这个不合理的提议遭到了大家的反对",
        dialogueSpeakerPinyin = "Zhège bù hélǐ de tíyì zāodào le dàjiā de fǎnduì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("千万:qiānwàn", "错过:cuòguò", "别:bié", "难得:nándé", "了:le", "白白:báibái", "机会:Jīhuì"),
        correctAnswer = "机会,难得,千万,别,白白,错过,了",
        audioToSpeak = "机会难得千万别白白错过了"
    ),
    Exercise(
        id = "u209_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个不合理的提议遭到了大家的反对",
        targetPinyin = "Zhège bù hélǐ de tíyì zāodào le dàjiā de fǎnduì",
        targetTranslation = "Usulan yang tidak masuk akal ini mendapat penolakan semua orang.",
        sentenceWithBlank = "____ 不 合理 的 提议 遭到 了 大家 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "反对:fǎnduì", "不:bù", "的:de"),
        correctAnswer = "这个,反对",
        audioToSpeak = "这个不合理的提议遭到了大家的反对"
    ),
    Exercise(
        id = "u209_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "机会难得千万别白白错过了",
        targetPinyin = "Jīhuì nándé qiānwàn bié báibái cuòguò le",
        targetTranslation = "Kesempatan langka jangan sampai terlewat sia-sia.",
        sentenceWithBlank = "____ 难得 千万 别 白白 错过 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("机会:Jīhuì", "了:le", "千万:qiānwàn", "错过:cuòguò"),
        correctAnswer = "机会,了",
        audioToSpeak = "机会难得千万别白白错过了"
    ),
    Exercise(
        id = "u209_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遭到",
        targetPinyin = "zāodào",
        targetTranslation = "mengalami",
        correctAnswer = "mengalami",
        audioToSpeak = "遭到",
        pictureOptions = listOf(
            PictureOption("u209_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u209_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u209_s5_p1_opt1_1", "mengalami", "", R.drawable.art_nature_flower, true),
            PictureOption("u209_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u209_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "白白",
        targetPinyin = "báibái",
        targetTranslation = "sia-sia / percuma",
        correctAnswer = "sia-sia / percuma",
        audioToSpeak = "白白",
        pictureOptions = listOf(
            PictureOption("u209_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u209_s5_p1_opt2_1", "sia-sia / percuma", "", R.drawable.art_cal_today, true),
            PictureOption("u209_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u209_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u209_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "显",
        targetPinyin = "xiǎn",
        targetTranslation = "tampak / terlihat",
        correctAnswer = "tampak / terlihat",
        audioToSpeak = "显",
        pictureOptions = listOf(
            PictureOption("u209_s5_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u209_s5_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u209_s5_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u209_s5_p1_q3_pc1_opt3", "tampak / terlihat", "", R.drawable.art_rel_care, true)
        )
    ),
    Exercise(
        id = "u209_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u209_s5_p1_m3_1", "遭到", "zāodào", "mengalami"),
            MatchPairItem("u209_s5_p1_m3_2", "白白", "báibái", "sia-sia / percuma"),
            MatchPairItem("u209_s5_p1_m3_3", "显", "xiǎn", "tampak / terlihat")
        )
    ),

    Exercise(
        id = "u209_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengalami",
        sentenceWithBlank = "遭到 (________)",
        targetHanzi = "遭到",
        targetPinyin = "zāodào",
        correctAnswer = "zaodao",
        keyboardKeys = listOf("z", "a", "o", "d", "e", "i", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "遭到"
    ),

    Exercise(
        id = "u209_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sia-sia / percuma",
        sentenceWithBlank = "白白 (________)",
        targetHanzi = "白白",
        targetPinyin = "báibái",
        correctAnswer = "baibai",
        keyboardKeys = listOf("b", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "白白"
    ),

    Exercise(
        id = "u209_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 不 合理 的 提议 遭到 了 大家 的 反对",
        targetPinyin = "Zhège bù hélǐ de tíyì zāodào le dàjiā de fǎnduì",
        targetTranslation = "Usulan yang tidak masuk akal ini mendapat penolakan semua orang.",
        correctAnswer = "Usulan yang tidak masuk akal ini mendapat penolakan semua orang.",
        audioToSpeak = "这个不合理的提议遭到了大家的反对",
        options = listOf(
            "Usulan yang tidak masuk akal ini mendapat penolakan semua orang.",
            "Akhir pekan ayo kita bersihkan balkon sampai tuntas.",
            "Setelah menerima lamaran kami akan memberi balasan dalam tiga hari.",
            "Berkat usaha semua orang masalah akhirnya berhasil diselesaikan."
        )
    ),

    Exercise(
        id = "u209_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "机会 难得 千万 别 白白 错过 了",
        targetPinyin = "Jīhuì nándé qiānwàn bié báibái cuòguò le",
        targetTranslation = "Kesempatan langka jangan sampai terlewat sia-sia.",
        correctAnswer = "Kesempatan langka jangan sampai terlewat sia-sia.",
        illustrationRes = 0,
        audioToSpeak = "机会难得千万别白白错过了",
        options = listOf(
            "Kesempatan langka jangan sampai terlewat sia-sia.",
            "Kamu memakai kemeja biru muda ini terlihat sangat awet muda.",
            "Tidak cek jam buka sebelumnya akhirnya pergi sia-sia.",
            "Jangan lihat dia rendah hati, sebenarnya dia jagoan catur."
        )
    ),

    Exercise(
        id = "u209_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Usulan yang tidak masuk akal ini mendapat penolakan semua orang.",
        targetHanzi = "这个 不 合理 的 提议 遭到 了 大家 的 反对",
        targetPinyin = "Zhège bù hélǐ de tíyì zāodào le dàjiā de fǎnduì",
        wordChips = listOf("不:bù", "的:de", "大家:dàjiā", "合理:hélǐ", "提议:tíyì", "了:le", "反对:fǎnduì", "这个:Zhège", "的:de", "遭到:zāodào"),
        correctAnswer = "这个,不,合理,的,提议,遭到,了,大家,的,反对",
        illustrationRes = 0,
        audioToSpeak = "这个不合理的提议遭到了大家的反对"
    ),

    Exercise(
        id = "u209_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kesempatan langka jangan sampai terlewat sia-sia.",
        targetHanzi = "机会 难得 千万 别 白白 错过 了",
        targetPinyin = "Jīhuì nándé qiānwàn bié báibái cuòguò le",
        wordChips = listOf("千万:qiānwàn", "错过:cuòguò", "别:bié", "难得:nándé", "了:le", "白白:báibái", "机会:Jīhuì"),
        correctAnswer = "机会,难得,千万,别,白白,错过,了",
        audioToSpeak = "机会难得千万别白白错过了"
    )
)

val bab209Stage5Part2Exercises = listOf(
    Exercise(
        id = "u209_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "白白",
        targetPinyin = "báibái",
        targetTranslation = "sia-sia / percuma",
        correctAnswer = "sia-sia / percuma",
        audioToSpeak = "白白",
        pictureOptions = listOf(
            PictureOption("u209_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u209_s5_p2_opt1_1", "sia-sia / percuma", "", R.drawable.art_calendar_clock, true),
            PictureOption("u209_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u209_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u209_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "显",
        targetPinyin = "xiǎn",
        targetTranslation = "tampak / terlihat",
        correctAnswer = "tampak / terlihat",
        audioToSpeak = "显",
        pictureOptions = listOf(
            PictureOption("u209_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u209_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u209_s5_p2_opt2_1", "tampak / terlihat", "", R.drawable.art_rel_care, true),
            PictureOption("u209_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u209_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遭到",
        targetPinyin = "zāodào",
        targetTranslation = "mengalami",
        correctAnswer = "mengalami",
        audioToSpeak = "遭到",
        pictureOptions = listOf(
            PictureOption("u209_s5_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u209_s5_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u209_s5_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u209_s5_p2_q3_pc1_opt3", "mengalami", "", R.drawable.art_nature_flower, true)
        )
    ),
    Exercise(
        id = "u209_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u209_s5_p2_m3_1", "遭到", "zāodào", "mengalami"),
            MatchPairItem("u209_s5_p2_m3_2", "白白", "báibái", "sia-sia / percuma"),
            MatchPairItem("u209_s5_p2_m3_3", "显", "xiǎn", "tampak / terlihat")
        )
    ),

    Exercise(
        id = "u209_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sia-sia / percuma",
        sentenceWithBlank = "白白 (________)",
        targetHanzi = "白白",
        targetPinyin = "báibái",
        correctAnswer = "baibai",
        keyboardKeys = listOf("b", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "白白"
    ),

    Exercise(
        id = "u209_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tampak / terlihat",
        sentenceWithBlank = "显 (________)",
        targetHanzi = "显",
        targetPinyin = "xiǎn",
        correctAnswer = "xian",
        keyboardKeys = listOf("x", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "显"
    ),

    Exercise(
        id = "u209_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 穿 这 件 浅蓝色 衬衫 非常 显 年轻",
        targetPinyin = "Nǐ chuān zhè jiàn qiǎnlánsè chènshān fēicháng xiǎn niánqīng",
        targetTranslation = "Kamu memakai kemeja biru muda ini terlihat sangat awet muda.",
        correctAnswer = "Kamu memakai kemeja biru muda ini terlihat sangat awet muda.",
        audioToSpeak = "你穿这件浅蓝色衬衫非常显年轻",
        options = listOf(
            "Kamu memakai kemeja biru muda ini terlihat sangat awet muda.",
            "Setelah menerima lamaran kami akan memberi balasan dalam tiga hari.",
            "Berkat usaha semua orang masalah akhirnya berhasil diselesaikan.",
            "Dia berusaha mencairkan kecanggungan dengan cara humoris."
        )
    ),

    Exercise(
        id = "u209_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "没 提前 查 营业 时间 结果 白白 跑 了 一 趟",
        targetPinyin = "Méi tíqián chá yíngyè shíjiān jiéguǒ báibái pǎo le yí tàng",
        targetTranslation = "Tidak cek jam buka sebelumnya akhirnya pergi sia-sia.",
        correctAnswer = "Tidak cek jam buka sebelumnya akhirnya pergi sia-sia.",
        illustrationRes = 0,
        audioToSpeak = "没提前查营业时间结果白白跑了一趟",
        options = listOf(
            "Tidak cek jam buka sebelumnya akhirnya pergi sia-sia.",
            "Kamu memakai kemeja biru muda ini terlihat sangat awet muda.",
            "Jangan lihat dia rendah hati, sebenarnya dia jagoan catur.",
            "Kakak saat SMA memilih jurusan IPA, nilai matematikanya sangat bagus."
        )
    ),

    Exercise(
        id = "u209_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu memakai kemeja biru muda ini terlihat sangat awet muda.",
        targetHanzi = "你 穿 这 件 浅蓝色 衬衫 非常 显 年轻",
        targetPinyin = "Nǐ chuān zhè jiàn qiǎnlánsè chènshān fēicháng xiǎn niánqīng",
        wordChips = listOf("这:zhè", "非常:fēicháng", "件:jiàn", "年轻:niánqīng", "显:xiǎn", "你:Nǐ", "衬衫:chènshān", "浅蓝色:qiǎnlánsè", "穿:chuān"),
        correctAnswer = "你,穿,这,件,浅蓝色,衬衫,非常,显,年轻",
        illustrationRes = 0,
        audioToSpeak = "你穿这件浅蓝色衬衫非常显年轻"
    ),

    Exercise(
        id = "u209_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tidak cek jam buka sebelumnya akhirnya pergi sia-sia.",
        targetHanzi = "没 提前 查 营业 时间 结果 白白 跑 了 一 趟",
        targetPinyin = "Méi tíqián chá yíngyè shíjiān jiéguǒ báibái pǎo le yí tàng",
        wordChips = listOf("结果:jiéguǒ", "营业:yíngyè", "时间:shíjiān", "没:Méi", "白白:báibái", "跑:pǎo", "趟:tàng", "一:yí", "提前:tíqián", "查:chá", "了:le"),
        correctAnswer = "没,提前,查,营业,时间,结果,白白,跑,了,一,趟",
        audioToSpeak = "没提前查营业时间结果白白跑了一趟"
    )
)
