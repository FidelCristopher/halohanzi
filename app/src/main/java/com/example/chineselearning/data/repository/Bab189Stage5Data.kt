package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab189Stage5Part1Exercises = listOf(
    Exercise(
        id = "u189_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别把自己逼得太紧了",
        targetPinyin = "Bié bǎ zìjǐ bī de tài jǐn le",
        targetTranslation = "Jangan menekan dirimu sendiri terlalu keras.",
        dialogueSpeakerText = "今天的任务千万别拖到明天",
        dialogueSpeakerPinyin = "Jīntiān de rènwu qiānwàn bié tuō dào míngtiān",
        dialogueBlankIsFirst = true,
        wordChips = listOf("自己:zìjǐ", "别:Bié", "太:tài", "逼:bī", "得:de", "紧:jǐn", "把:bǎ", "了:le"),
        correctAnswer = "别,把,自己,逼,得,太,紧,了",
        audioToSpeak = "别把自己逼得太紧了"
    ),
    Exercise(
        id = "u189_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天的任务千万别拖到明天",
        targetPinyin = "Jīntiān de rènwu qiānwàn bié tuō dào míngtiān",
        targetTranslation = "Tugas hari ini jangan sampai ditunda ke besok.",
        dialogueSpeakerText = "别把自己逼得太紧了",
        dialogueSpeakerPinyin = "Bié bǎ zìjǐ bī de tài jǐn le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("到:dào", "今天:Jīntiān", "千万:qiānwàn", "拖:tuō", "别:bié", "明天:míngtiān", "的:de", "任务:rènwu"),
        correctAnswer = "今天,的,任务,千万,别,拖,到,明天",
        audioToSpeak = "今天的任务千万别拖到明天"
    ),
    Exercise(
        id = "u189_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别把自己逼得太紧了",
        targetPinyin = "Bié bǎ zìjǐ bī de tài jǐn le",
        targetTranslation = "Jangan menekan dirimu sendiri terlalu keras.",
        sentenceWithBlank = "____ 把 自己 逼 得 太 紧 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "了:le", "自己:zìjǐ", "太:tài"),
        correctAnswer = "别,了",
        audioToSpeak = "别把自己逼得太紧了"
    ),
    Exercise(
        id = "u189_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天的任务千万别拖到明天",
        targetPinyin = "Jīntiān de rènwu qiānwàn bié tuō dào míngtiān",
        targetTranslation = "Tugas hari ini jangan sampai ditunda ke besok.",
        sentenceWithBlank = "____ 的 任务 千万 别 拖 到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "明天:míngtiān", "到:dào", "千万:qiānwàn"),
        correctAnswer = "今天,明天",
        audioToSpeak = "今天的任务千万别拖到明天"
    ),
    Exercise(
        id = "u189_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "逼",
        targetPinyin = "bī",
        targetTranslation = "mendesak / memaksa",
        correctAnswer = "mendesak / memaksa",
        audioToSpeak = "逼",
        pictureOptions = listOf(
            PictureOption("u189_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u189_s5_p1_opt1_1", "mendesak / memaksa", "", R.drawable.art_weather_snow, true),
            PictureOption("u189_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u189_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u189_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拖",
        targetPinyin = "tuō",
        targetTranslation = "menunda / menyeret",
        correctAnswer = "menunda / menyeret",
        audioToSpeak = "拖",
        pictureOptions = listOf(
            PictureOption("u189_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u189_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u189_s5_p1_opt2_1", "menunda / menyeret", "", R.drawable.art_calendar_clock, true),
            PictureOption("u189_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u189_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "松",
        targetPinyin = "sōng",
        targetTranslation = "longgar / santai",
        correctAnswer = "longgar / santai",
        audioToSpeak = "松",
        pictureOptions = listOf(
            PictureOption("u189_s5_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u189_s5_p1_q3_pc1_opt1", "longgar / santai", "", R.drawable.art_digi_internet, true),
            PictureOption("u189_s5_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u189_s5_p1_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u189_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u189_s5_p1_m3_1", "逼", "bī", "mendesak / memaksa"),
            MatchPairItem("u189_s5_p1_m3_2", "拖", "tuō", "menunda / menyeret"),
            MatchPairItem("u189_s5_p1_m3_3", "松", "sōng", "longgar / santai")
        )
    ),

    Exercise(
        id = "u189_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendesak / memaksa",
        sentenceWithBlank = "逼 (________)",
        targetHanzi = "逼",
        targetPinyin = "bī",
        correctAnswer = "bi",
        keyboardKeys = listOf("b", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "逼"
    ),

    Exercise(
        id = "u189_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menunda / menyeret",
        sentenceWithBlank = "拖 (________)",
        targetHanzi = "拖",
        targetPinyin = "tuō",
        correctAnswer = "tuo",
        keyboardKeys = listOf("t", "u", "o", "a", "e", "i", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "拖"
    ),

    Exercise(
        id = "u189_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 把 自己 逼 得 太 紧 了",
        targetPinyin = "Bié bǎ zìjǐ bī de tài jǐn le",
        targetTranslation = "Jangan menekan dirimu sendiri terlalu keras.",
        correctAnswer = "Jangan menekan dirimu sendiri terlalu keras.",
        audioToSpeak = "别把自己逼得太紧了",
        options = listOf(
            "Jangan menekan dirimu sendiri terlalu keras.",
            "Selera estetika desainer ini sangat unik.",
            "Salju lebat musim dingin tahun ini sangat langka.",
            "Kepala sekolah besok akan menemui tamu yang berkunjung."
        )
    ),

    Exercise(
        id = "u189_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "今天 的 任务 千万 别 拖 到 明天",
        targetPinyin = "Jīntiān de rènwu qiānwàn bié tuō dào míngtiān",
        targetTranslation = "Tugas hari ini jangan sampai ditunda ke besok.",
        correctAnswer = "Tugas hari ini jangan sampai ditunda ke besok.",
        illustrationRes = 0,
        audioToSpeak = "今天的任务千万别拖到明天",
        options = listOf(
            "Tugas hari ini jangan sampai ditunda ke besok.",
            "Tali sepatu longgar, cepat ikat dengan baik.",
            "Urusan ini tidak bisa ditunda-tunda lagi.",
            "Kurangi melihat ponsel bisa melindungi penglihatan."
        )
    ),

    Exercise(
        id = "u189_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan menekan dirimu sendiri terlalu keras.",
        targetHanzi = "别 把 自己 逼 得 太 紧 了",
        targetPinyin = "Bié bǎ zìjǐ bī de tài jǐn le",
        wordChips = listOf("自己:zìjǐ", "别:Bié", "太:tài", "逼:bī", "得:de", "紧:jǐn", "把:bǎ", "了:le"),
        correctAnswer = "别,把,自己,逼,得,太,紧,了",
        illustrationRes = 0,
        audioToSpeak = "别把自己逼得太紧了"
    ),

    Exercise(
        id = "u189_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tugas hari ini jangan sampai ditunda ke besok.",
        targetHanzi = "今天 的 任务 千万 别 拖 到 明天",
        targetPinyin = "Jīntiān de rènwu qiānwàn bié tuō dào míngtiān",
        wordChips = listOf("到:dào", "今天:Jīntiān", "千万:qiānwàn", "拖:tuō", "别:bié", "明天:míngtiān", "的:de", "任务:rènwu"),
        correctAnswer = "今天,的,任务,千万,别,拖,到,明天",
        audioToSpeak = "今天的任务千万别拖到明天"
    )
)

val bab189Stage5Part2Exercises = listOf(
    Exercise(
        id = "u189_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拖",
        targetPinyin = "tuō",
        targetTranslation = "menunda / menyeret",
        correctAnswer = "menunda / menyeret",
        audioToSpeak = "拖",
        pictureOptions = listOf(
            PictureOption("u189_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u189_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u189_s5_p2_opt1_1", "menunda / menyeret", "", R.drawable.art_calendar_clock, true),
            PictureOption("u189_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u189_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "松",
        targetPinyin = "sōng",
        targetTranslation = "longgar / santai",
        correctAnswer = "longgar / santai",
        audioToSpeak = "松",
        pictureOptions = listOf(
            PictureOption("u189_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u189_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u189_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u189_s5_p2_opt2_1", "longgar / santai", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u189_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "逼",
        targetPinyin = "bī",
        targetTranslation = "mendesak / memaksa",
        correctAnswer = "mendesak / memaksa",
        audioToSpeak = "逼",
        pictureOptions = listOf(
            PictureOption("u189_s5_p2_q3_pc1_opt1", "mendesak / memaksa", "", R.drawable.art_weather_snow, true),
            PictureOption("u189_s5_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u189_s5_p2_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u189_s5_p2_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u189_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u189_s5_p2_m3_1", "逼", "bī", "mendesak / memaksa"),
            MatchPairItem("u189_s5_p2_m3_2", "拖", "tuō", "menunda / menyeret"),
            MatchPairItem("u189_s5_p2_m3_3", "松", "sōng", "longgar / santai")
        )
    ),

    Exercise(
        id = "u189_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menunda / menyeret",
        sentenceWithBlank = "拖 (________)",
        targetHanzi = "拖",
        targetPinyin = "tuō",
        correctAnswer = "tuo",
        keyboardKeys = listOf("t", "u", "o", "a", "e", "i", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "拖"
    ),

    Exercise(
        id = "u189_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "longgar / santai",
        sentenceWithBlank = "松 (________)",
        targetHanzi = "松",
        targetPinyin = "sōng",
        correctAnswer = "song",
        keyboardKeys = listOf("s", "o", "n", "g", "a", "e", "i", "u", "h", "t", "l", "m"),
        audioToSpeak = "松"
    ),

    Exercise(
        id = "u189_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "鞋带 松 了 快 系 好 吧",
        targetPinyin = "Xiédài sōng le kuài jì hǎo ba",
        targetTranslation = "Tali sepatu longgar, cepat ikat dengan baik.",
        correctAnswer = "Tali sepatu longgar, cepat ikat dengan baik.",
        audioToSpeak = "鞋带松了快系好吧",
        options = listOf(
            "Tali sepatu longgar, cepat ikat dengan baik.",
            "Salju lebat musim dingin tahun ini sangat langka.",
            "Kepala sekolah besok akan menemui tamu yang berkunjung.",
            "Perusahaan ini menguasai pangsa pasar yang sangat besar."
        )
    ),

    Exercise(
        id = "u189_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 件 事 不能 再 拖 下去 了",
        targetPinyin = "Zhè jiàn shì bùnéng zài tuō xiàqù le",
        targetTranslation = "Urusan ini tidak bisa ditunda-tunda lagi.",
        correctAnswer = "Urusan ini tidak bisa ditunda-tunda lagi.",
        illustrationRes = 0,
        audioToSpeak = "这件事不能再拖下去了",
        options = listOf(
            "Urusan ini tidak bisa ditunda-tunda lagi.",
            "Tali sepatu longgar, cepat ikat dengan baik.",
            "Kurangi melihat ponsel bisa melindungi penglihatan.",
            "Dia sudah rabun jauh sejak SMP."
        )
    ),

    Exercise(
        id = "u189_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tali sepatu longgar, cepat ikat dengan baik.",
        targetHanzi = "鞋带 松 了 快 系 好 吧",
        targetPinyin = "Xiédài sōng le kuài jì hǎo ba",
        wordChips = listOf("了:le", "快:kuài", "鞋带:Xiédài", "松:sōng", "系:jì", "好:hǎo", "吧:ba"),
        correctAnswer = "鞋带,松,了,快,系,好,吧",
        illustrationRes = 0,
        audioToSpeak = "鞋带松了快系好吧"
    ),

    Exercise(
        id = "u189_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Urusan ini tidak bisa ditunda-tunda lagi.",
        targetHanzi = "这 件 事 不能 再 拖 下去 了",
        targetPinyin = "Zhè jiàn shì bùnéng zài tuō xiàqù le",
        wordChips = listOf("件:jiàn", "事:shì", "了:le", "不能:bùnéng", "拖:tuō", "这:Zhè", "下去:xiàqù", "再:zài"),
        correctAnswer = "这,件,事,不能,再,拖,下去,了",
        audioToSpeak = "这件事不能再拖下去了"
    )
)
