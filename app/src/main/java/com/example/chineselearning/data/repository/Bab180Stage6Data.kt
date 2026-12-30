package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab180Stage6Part1Exercises = listOf(
    Exercise(
        id = "u180_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "那朵花真漂亮。",
        targetPinyin = "Nà duǒ huā zhēn piàoliang.",
        targetTranslation = "Sekuntum bunga itu sungguh cantik.",
        dialogueSpeakerText = "天上有一架飞机。",
        dialogueSpeakerPinyin = "Tiānshàng yǒu yī jià fēijī.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("漂亮。:piàoliang.", "朵:duǒ", "真:zhēn", "花:huā", "那:Nà"),
        correctAnswer = "那,朵,花,真,漂亮。",
        audioToSpeak = "那朵花真漂亮。"
    ),
    Exercise(
        id = "u180_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "天上有一架飞机。",
        targetPinyin = "Tiānshàng yǒu yī jià fēijī.",
        targetTranslation = "Di langit ada sebuah pesawat terbang.",
        dialogueSpeakerText = "那朵花真漂亮。",
        dialogueSpeakerPinyin = "Nà duǒ huā zhēn piàoliang.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("飞机。:fēijī.", "天上:Tiānshàng", "有:yǒu", "架:jià", "一:yī"),
        correctAnswer = "天上,有,一,架,飞机。",
        audioToSpeak = "天上有一架飞机。"
    ),
    Exercise(
        id = "u180_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "那朵花真漂亮。",
        targetPinyin = "Nà duǒ huā zhēn piàoliang.",
        targetTranslation = "Sekuntum bunga itu sungguh cantik.",
        sentenceWithBlank = "____ 朵 花 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("那:Nà", "漂亮。:piàoliang.", "朵:duǒ", "真:zhēn"),
        correctAnswer = "那,漂亮。",
        audioToSpeak = "那朵花真漂亮。"
    ),
    Exercise(
        id = "u180_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "天上有一架飞机。",
        targetPinyin = "Tiānshàng yǒu yī jià fēijī.",
        targetTranslation = "Di langit ada sebuah pesawat terbang.",
        sentenceWithBlank = "____ 有 一 架 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("天上:Tiānshàng", "飞机。:fēijī.", "有:yǒu", "架:jià"),
        correctAnswer = "天上,飞机。",
        audioToSpeak = "天上有一架飞机。"
    ),
    Exercise(
        id = "u180_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朵",
        targetPinyin = "duǒ",
        targetTranslation = "kata bantu bilangan untuk b.",
        correctAnswer = "kata bantu bilangan untuk b.",
        audioToSpeak = "朵",
        pictureOptions = listOf(
            PictureOption("u180_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u180_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u180_s6_p1_opt1_1", "kata bantu bilangan untuk b.", "", R.drawable.art_body_mouth, true),
            PictureOption("u180_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u180_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "架",
        targetPinyin = "jià",
        targetTranslation = "rak",
        correctAnswer = "rak",
        audioToSpeak = "架",
        pictureOptions = listOf(
            PictureOption("u180_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u180_s6_p1_opt2_1", "rak", "", R.drawable.art_eval_trophy, true),
            PictureOption("u180_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u180_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u180_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行",
        targetPinyin = "háng",
        targetTranslation = "baris, deret; bidang usaha",
        correctAnswer = "baris, deret; bidang usaha",
        audioToSpeak = "行",
        pictureOptions = listOf(
            PictureOption("u180_s6_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u180_s6_p1_q3_pc1_opt4", "baris, deret; bidang usaha", "", R.drawable.art_trans_go, true),
            PictureOption("u180_s6_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u180_s6_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u180_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s6_p1_m3_1", "朵", "duǒ", "kata bantu bilangan untuk b."),
            MatchPairItem("u180_s6_p1_m3_2", "架", "jià", "rak"),
            MatchPairItem("u180_s6_p1_m3_3", "行", "háng", "baris, deret; bidang usaha")
        )
    ),

    Exercise(
        id = "u180_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kata bantu bilangan untuk b.",
        sentenceWithBlank = "朵 (________)",
        targetHanzi = "朵",
        targetPinyin = "duǒ",
        correctAnswer = "duo",
        keyboardKeys = listOf("d", "u", "o", "a", "e", "i", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "朵"
    ),

    Exercise(
        id = "u180_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rak",
        sentenceWithBlank = "架 (________)",
        targetHanzi = "架",
        targetPinyin = "jià",
        correctAnswer = "jia",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "架"
    ),

    Exercise(
        id = "u180_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 朵 花 真 漂亮。",
        targetPinyin = "Nà duǒ huā zhēn piàoliang.",
        targetTranslation = "Sekuntum bunga itu sungguh cantik.",
        correctAnswer = "Sekuntum bunga itu sungguh cantik.",
        audioToSpeak = "那朵花真漂亮。",
        options = listOf(
            "Sekuntum bunga itu sungguh cantik.",
            "Episode acara TV ini sangat seru.",
            "Satu set buku Mandarin ini seluruhnya ada tiga jilid.",
            "Tadi malam saya menonton dua episode drama baru."
        )
    ),

    Exercise(
        id = "u180_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "天上 有 一 架 飞机。",
        targetPinyin = "Tiānshàng yǒu yī jià fēijī.",
        targetTranslation = "Di langit ada sebuah pesawat terbang.",
        correctAnswer = "Di langit ada sebuah pesawat terbang.",
        illustrationRes = 0,
        audioToSpeak = "天上有一架飞机。",
        options = listOf(
            "Di langit ada sebuah pesawat terbang.",
            "Sekuntum bunga itu sungguh cantik.",
            "Silakan semuanya membaca baris ketiga bersama-sama.",
            "Di langit biru melayang beberapa gumpal awan putih."
        )
    ),

    Exercise(
        id = "u180_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekuntum bunga itu sungguh cantik.",
        targetHanzi = "那 朵 花 真 漂亮。",
        targetPinyin = "Nà duǒ huā zhēn piàoliang.",
        wordChips = listOf("漂亮。:piàoliang.", "朵:duǒ", "真:zhēn", "花:huā", "那:Nà"),
        correctAnswer = "那,朵,花,真,漂亮。",
        illustrationRes = 0,
        audioToSpeak = "那朵花真漂亮。"
    ),

    Exercise(
        id = "u180_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di langit ada sebuah pesawat terbang.",
        targetHanzi = "天上 有 一 架 飞机。",
        targetPinyin = "Tiānshàng yǒu yī jià fēijī.",
        wordChips = listOf("飞机。:fēijī.", "天上:Tiānshàng", "有:yǒu", "架:jià", "一:yī"),
        correctAnswer = "天上,有,一,架,飞机。",
        audioToSpeak = "天上有一架飞机。"
    )
)

val bab180Stage6Part2Exercises = listOf(
    Exercise(
        id = "u180_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "架",
        targetPinyin = "jià",
        targetTranslation = "rak",
        correctAnswer = "rak",
        audioToSpeak = "架",
        pictureOptions = listOf(
            PictureOption("u180_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u180_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u180_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u180_s6_p2_opt1_1", "rak", "", R.drawable.art_etq_gift, true)
        )
    ),

    Exercise(
        id = "u180_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行",
        targetPinyin = "háng",
        targetTranslation = "baris, deret; bidang usaha",
        correctAnswer = "baris, deret; bidang usaha",
        audioToSpeak = "行",
        pictureOptions = listOf(
            PictureOption("u180_s6_p2_opt2_1", "baris, deret; bidang usaha", "", R.drawable.art_trans_go, true),
            PictureOption("u180_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u180_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u180_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u180_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朵",
        targetPinyin = "duǒ",
        targetTranslation = "kata bantu bilangan untuk b.",
        correctAnswer = "kata bantu bilangan untuk b.",
        audioToSpeak = "朵",
        pictureOptions = listOf(
            PictureOption("u180_s6_p2_q3_pc1_opt2", "kata bantu bilangan untuk b.", "", R.drawable.art_body_mouth, true),
            PictureOption("u180_s6_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u180_s6_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u180_s6_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u180_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u180_s6_p2_m3_1", "朵", "duǒ", "kata bantu bilangan untuk b."),
            MatchPairItem("u180_s6_p2_m3_2", "架", "jià", "rak"),
            MatchPairItem("u180_s6_p2_m3_3", "行", "háng", "baris, deret; bidang usaha")
        )
    ),

    Exercise(
        id = "u180_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rak",
        sentenceWithBlank = "架 (________)",
        targetHanzi = "架",
        targetPinyin = "jià",
        correctAnswer = "jia",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "架"
    ),

    Exercise(
        id = "u180_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baris, deret; bidang usaha",
        sentenceWithBlank = "行 (________)",
        targetHanzi = "行",
        targetPinyin = "háng",
        correctAnswer = "hang",
        keyboardKeys = listOf("h", "a", "n", "g", "e", "i", "o", "u", "s", "t", "l", "m"),
        audioToSpeak = "行"
    ),

    Exercise(
        id = "u180_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 大家 一起 读第 三 行。",
        targetPinyin = "Qǐng dàjiā yìqǐ dúdì sān háng.",
        targetTranslation = "Silakan semuanya membaca baris ketiga bersama-sama.",
        correctAnswer = "Silakan semuanya membaca baris ketiga bersama-sama.",
        audioToSpeak = "请大家一起读第三行。",
        options = listOf(
            "Silakan semuanya membaca baris ketiga bersama-sama.",
            "Satu set buku Mandarin ini seluruhnya ada tiga jilid.",
            "Tadi malam saya menonton dua episode drama baru.",
            "Saya punya sepasang kacamata."
        )
    ),

    Exercise(
        id = "u180_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "蓝 天上 飘着 几 朵 白云。",
        targetPinyin = "Lán tiānshàng piāozhe jǐ duǒ báiyún.",
        targetTranslation = "Di langit biru melayang beberapa gumpal awan putih.",
        correctAnswer = "Di langit biru melayang beberapa gumpal awan putih.",
        illustrationRes = 0,
        audioToSpeak = "蓝天上飘着几朵白云。",
        options = listOf(
            "Di langit biru melayang beberapa gumpal awan putih.",
            "Di langit ada sebuah pesawat terbang.",
            "Silakan semuanya membaca baris ketiga bersama-sama.",
            "Jalan di depan macet."
        )
    ),

    Exercise(
        id = "u180_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan semuanya membaca baris ketiga bersama-sama.",
        targetHanzi = "请 大家 一起 读第 三 行。",
        targetPinyin = "Qǐng dàjiā yìqǐ dúdì sān háng.",
        wordChips = listOf("请:Qǐng", "大家:dàjiā", "一起:yìqǐ", "三:sān", "读第:dúdì", "行。:háng."),
        correctAnswer = "请,大家,一起,读第,三,行。",
        illustrationRes = 0,
        audioToSpeak = "请大家一起读第三行。"
    ),

    Exercise(
        id = "u180_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di langit biru melayang beberapa gumpal awan putih.",
        targetHanzi = "蓝 天上 飘着 几 朵 白云。",
        targetPinyin = "Lán tiānshàng piāozhe jǐ duǒ báiyún.",
        wordChips = listOf("天上:tiānshàng", "飘着:piāozhe", "白云。:báiyún.", "蓝:Lán", "朵:duǒ", "几:jǐ"),
        correctAnswer = "蓝,天上,飘着,几,朵,白云。",
        audioToSpeak = "蓝天上飘着几朵白云。"
    )
)
