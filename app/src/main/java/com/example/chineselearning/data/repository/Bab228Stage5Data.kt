package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab228Stage5Part1Exercises = listOf(
    Exercise(
        id = "u228_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "暑假期间她在咖啡店做兼职锻炼自己",
        targetPinyin = "Shǔjià qījiān tā zài kāfēidiàn zuò jiānzhí duànliàn zìjǐ",
        targetTranslation = "Selama liburan musim panas dia kerja paruh waktu di kafe melatih diri.",
        dialogueSpeakerText = "为了校庆晚会大家每天晚上都在认真排练",
        dialogueSpeakerPinyin = "Wèile xiàoqìng wǎnhuì dàjiā měitiān wǎnshang dōu zài rènzhēn páiliàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("咖啡店:kāfēidiàn", "兼职:jiānzhí", "期间:qījiān", "做:zuò", "在:zài", "她:tā", "自己:zìjǐ", "暑假:Shǔjià", "锻炼:duànliàn"),
        correctAnswer = "暑假,期间,她,在,咖啡店,做,兼职,锻炼,自己",
        audioToSpeak = "暑假期间她在咖啡店做兼职锻炼自己"
    ),
    Exercise(
        id = "u228_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "为了校庆晚会大家每天晚上都在认真排练",
        targetPinyin = "Wèile xiàoqìng wǎnhuì dàjiā měitiān wǎnshang dōu zài rènzhēn páiliàn",
        targetTranslation = "Demi malam perayaan kampus semua rajin latihan setiap malam.",
        dialogueSpeakerText = "暑假期间她在咖啡店做兼职锻炼自己",
        dialogueSpeakerPinyin = "Shǔjià qījiān tā zài kāfēidiàn zuò jiānzhí duànliàn zìjǐ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("都:dōu", "为了:Wèile", "校庆:xiàoqìng", "大家:dàjiā", "每天:měitiān", "排练:páiliàn", "认真:rènzhēn", "晚会:wǎnhuì", "晚上:wǎnshang", "在:zài"),
        correctAnswer = "为了,校庆,晚会,大家,每天,晚上,都,在,认真,排练",
        audioToSpeak = "为了校庆晚会大家每天晚上都在认真排练"
    ),
    Exercise(
        id = "u228_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "暑假期间她在咖啡店做兼职锻炼自己",
        targetPinyin = "Shǔjià qījiān tā zài kāfēidiàn zuò jiānzhí duànliàn zìjǐ",
        targetTranslation = "Selama liburan musim panas dia kerja paruh waktu di kafe melatih diri.",
        sentenceWithBlank = "____ 期间 她 在 咖啡店 做 兼职 锻炼 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("暑假:Shǔjià", "自己:zìjǐ", "咖啡店:kāfēidiàn", "兼职:jiānzhí"),
        correctAnswer = "暑假,自己",
        audioToSpeak = "暑假期间她在咖啡店做兼职锻炼自己"
    ),
    Exercise(
        id = "u228_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "为了校庆晚会大家每天晚上都在认真排练",
        targetPinyin = "Wèile xiàoqìng wǎnhuì dàjiā měitiān wǎnshang dōu zài rènzhēn páiliàn",
        targetTranslation = "Demi malam perayaan kampus semua rajin latihan setiap malam.",
        sentenceWithBlank = "____ 校庆 晚会 大家 每天 晚上 都 在 认真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("为了:Wèile", "排练:páiliàn", "都:dōu", "校庆:xiàoqìng"),
        correctAnswer = "为了,排练",
        audioToSpeak = "为了校庆晚会大家每天晚上都在认真排练"
    ),
    Exercise(
        id = "u228_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "兼职",
        targetPinyin = "jiānzhí",
        targetTranslation = "kerja paruh waktu",
        correctAnswer = "kerja paruh waktu",
        audioToSpeak = "兼职",
        pictureOptions = listOf(
            PictureOption("u228_s5_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u228_s5_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u228_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u228_s5_p1_opt1_1", "kerja paruh waktu", "", R.drawable.art_work_office, true)
        )
    ),

    Exercise(
        id = "u228_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "排练",
        targetPinyin = "páiliàn",
        targetTranslation = "latihan pementasan",
        correctAnswer = "latihan pementasan",
        audioToSpeak = "排练",
        pictureOptions = listOf(
            PictureOption("u228_s5_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u228_s5_p1_opt2_1", "latihan pementasan", "", R.drawable.art_art_actor, true),
            PictureOption("u228_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u228_s5_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u228_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下功夫",
        targetPinyin = "xiàgōngfu",
        targetTranslation = "berusaha tekun",
        correctAnswer = "berusaha tekun",
        audioToSpeak = "下功夫",
        pictureOptions = listOf(
            PictureOption("u228_s5_p1_q3_pc1_opt3", "berusaha tekun", "", R.drawable.art_edu_study, true),
            PictureOption("u228_s5_p1_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u228_s5_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u228_s5_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u228_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u228_s5_p1_m3_1", "兼职", "jiānzhí", "kerja paruh waktu"),
            MatchPairItem("u228_s5_p1_m3_2", "排练", "páiliàn", "latihan pementasan"),
            MatchPairItem("u228_s5_p1_m3_3", "下功夫", "xiàgōngfu", "berusaha tekun")
        )
    ),

    Exercise(
        id = "u228_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kerja paruh waktu",
        sentenceWithBlank = "兼职 (________)",
        targetHanzi = "兼职",
        targetPinyin = "jiānzhí",
        correctAnswer = "jianzhi",
        keyboardKeys = listOf("j", "i", "a", "n", "z", "h", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "兼职"
    ),

    Exercise(
        id = "u228_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "latihan pementasan",
        sentenceWithBlank = "排练 (________)",
        targetHanzi = "排练",
        targetPinyin = "páiliàn",
        correctAnswer = "pailian",
        keyboardKeys = listOf("p", "a", "i", "l", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "排练"
    ),

    Exercise(
        id = "u228_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "暑假 期间 她 在 咖啡店 做 兼职 锻炼 自己",
        targetPinyin = "Shǔjià qījiān tā zài kāfēidiàn zuò jiānzhí duànliàn zìjǐ",
        targetTranslation = "Selama liburan musim panas dia kerja paruh waktu di kafe melatih diri.",
        correctAnswer = "Selama liburan musim panas dia kerja paruh waktu di kafe melatih diri.",
        audioToSpeak = "暑假期间她在咖啡店做兼职锻炼自己",
        options = listOf(
            "Selama liburan musim panas dia kerja paruh waktu di kafe melatih diri.",
            "Kemungkinan hujan besok masih belum bisa sepenuhnya disingkirkan.",
            "Jalan khusus pejalan kaki ini melarang kendaraan bermotor masuk.",
            "Koper besar ini melebihi ukuran, perlu masuk bagasi pesawat."
        )
    ),

    Exercise(
        id = "u228_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "为了 校庆 晚会 大家 每天 晚上 都 在 认真 排练",
        targetPinyin = "Wèile xiàoqìng wǎnhuì dàjiā měitiān wǎnshang dōu zài rènzhēn páiliàn",
        targetTranslation = "Demi malam perayaan kampus semua rajin latihan setiap malam.",
        correctAnswer = "Demi malam perayaan kampus semua rajin latihan setiap malam.",
        illustrationRes = 0,
        audioToSpeak = "为了校庆晚会大家每天晚上都在认真排练",
        options = listOf(
            "Demi malam perayaan kampus semua rajin latihan setiap malam.",
            "Ingin mahir kaligrafi wajib tekun berlatih setiap hari.",
            "Drama ini dilatih lebih dari sebulan, hasilnya sangat bagus.",
            "Membaca nyaring teks sepuluh menit tiap pagi sangat membantu rasa bahasa."
        )
    ),

    Exercise(
        id = "u228_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selama liburan musim panas dia kerja paruh waktu di kafe melatih diri.",
        targetHanzi = "暑假 期间 她 在 咖啡店 做 兼职 锻炼 自己",
        targetPinyin = "Shǔjià qījiān tā zài kāfēidiàn zuò jiānzhí duànliàn zìjǐ",
        wordChips = listOf("咖啡店:kāfēidiàn", "兼职:jiānzhí", "期间:qījiān", "做:zuò", "在:zài", "她:tā", "自己:zìjǐ", "暑假:Shǔjià", "锻炼:duànliàn"),
        correctAnswer = "暑假,期间,她,在,咖啡店,做,兼职,锻炼,自己",
        illustrationRes = 0,
        audioToSpeak = "暑假期间她在咖啡店做兼职锻炼自己"
    ),

    Exercise(
        id = "u228_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Demi malam perayaan kampus semua rajin latihan setiap malam.",
        targetHanzi = "为了 校庆 晚会 大家 每天 晚上 都 在 认真 排练",
        targetPinyin = "Wèile xiàoqìng wǎnhuì dàjiā měitiān wǎnshang dōu zài rènzhēn páiliàn",
        wordChips = listOf("都:dōu", "为了:Wèile", "校庆:xiàoqìng", "大家:dàjiā", "每天:měitiān", "排练:páiliàn", "认真:rènzhēn", "晚会:wǎnhuì", "晚上:wǎnshang", "在:zài"),
        correctAnswer = "为了,校庆,晚会,大家,每天,晚上,都,在,认真,排练",
        audioToSpeak = "为了校庆晚会大家每天晚上都在认真排练"
    )
)

val bab228Stage5Part2Exercises = listOf(
    Exercise(
        id = "u228_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "排练",
        targetPinyin = "páiliàn",
        targetTranslation = "latihan pementasan",
        correctAnswer = "latihan pementasan",
        audioToSpeak = "排练",
        pictureOptions = listOf(
            PictureOption("u228_s5_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u228_s5_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u228_s5_p2_opt1_1", "latihan pementasan", "", R.drawable.art_art_actor, true),
            PictureOption("u228_s5_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u228_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下功夫",
        targetPinyin = "xiàgōngfu",
        targetTranslation = "berusaha tekun",
        correctAnswer = "berusaha tekun",
        audioToSpeak = "下功夫",
        pictureOptions = listOf(
            PictureOption("u228_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u228_s5_p2_opt2_1", "berusaha tekun", "", R.drawable.art_edu_study, true),
            PictureOption("u228_s5_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u228_s5_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u228_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "兼职",
        targetPinyin = "jiānzhí",
        targetTranslation = "kerja paruh waktu",
        correctAnswer = "kerja paruh waktu",
        audioToSpeak = "兼职",
        pictureOptions = listOf(
            PictureOption("u228_s5_p2_q3_pc1_opt4", "kerja paruh waktu", "", R.drawable.art_work_office, true),
            PictureOption("u228_s5_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u228_s5_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u228_s5_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u228_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u228_s5_p2_m3_1", "兼职", "jiānzhí", "kerja paruh waktu"),
            MatchPairItem("u228_s5_p2_m3_2", "排练", "páiliàn", "latihan pementasan"),
            MatchPairItem("u228_s5_p2_m3_3", "下功夫", "xiàgōngfu", "berusaha tekun")
        )
    ),

    Exercise(
        id = "u228_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "latihan pementasan",
        sentenceWithBlank = "排练 (________)",
        targetHanzi = "排练",
        targetPinyin = "páiliàn",
        correctAnswer = "pailian",
        keyboardKeys = listOf("p", "a", "i", "l", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "排练"
    ),

    Exercise(
        id = "u228_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berusaha tekun",
        sentenceWithBlank = "下功夫 (________)",
        targetHanzi = "下功夫",
        targetPinyin = "xiàgōngfu",
        correctAnswer = "xiagongfu",
        keyboardKeys = listOf("x", "i", "a", "g", "o", "n", "f", "u", "e", "h", "s", "t"),
        audioToSpeak = "下功夫"
    ),

    Exercise(
        id = "u228_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "想要 练好 书法 必须 每天 坚持 下功夫",
        targetPinyin = "Xiǎngyào liànhǎo shūfǎ bìxū měitiān jiānchí xiàgōngfu",
        targetTranslation = "Ingin mahir kaligrafi wajib tekun berlatih setiap hari.",
        correctAnswer = "Ingin mahir kaligrafi wajib tekun berlatih setiap hari.",
        audioToSpeak = "想要练好书法必须每天坚持下功夫",
        options = listOf(
            "Ingin mahir kaligrafi wajib tekun berlatih setiap hari.",
            "Jalan khusus pejalan kaki ini melarang kendaraan bermotor masuk.",
            "Koper besar ini melebihi ukuran, perlu masuk bagasi pesawat.",
            "Kulit kenari sangat keras perlu dibuka dengan penjepit."
        )
    ),

    Exercise(
        id = "u228_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 场 话剧 排练 了 一 个 多 月 效果 非常 好",
        targetPinyin = "Zhè chǎng huàjù páiliàn le yí gè duō yuè xiàoguǒ fēicháng hǎo",
        targetTranslation = "Drama ini dilatih lebih dari sebulan, hasilnya sangat bagus.",
        correctAnswer = "Drama ini dilatih lebih dari sebulan, hasilnya sangat bagus.",
        illustrationRes = 0,
        audioToSpeak = "这场话剧排练了一个多月效果非常好",
        options = listOf(
            "Drama ini dilatih lebih dari sebulan, hasilnya sangat bagus.",
            "Ingin mahir kaligrafi wajib tekun berlatih setiap hari.",
            "Membaca nyaring teks sepuluh menit tiap pagi sangat membantu rasa bahasa.",
            "Mereka sejak SD adalah sahabat yang sangat akrab."
        )
    ),

    Exercise(
        id = "u228_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ingin mahir kaligrafi wajib tekun berlatih setiap hari.",
        targetHanzi = "想要 练好 书法 必须 每天 坚持 下功夫",
        targetPinyin = "Xiǎngyào liànhǎo shūfǎ bìxū měitiān jiānchí xiàgōngfu",
        wordChips = listOf("想要:Xiǎngyào", "下功夫:xiàgōngfu", "必须:bìxū", "每天:měitiān", "练好:liànhǎo", "坚持:jiānchí", "书法:shūfǎ"),
        correctAnswer = "想要,练好,书法,必须,每天,坚持,下功夫",
        illustrationRes = 0,
        audioToSpeak = "想要练好书法必须每天坚持下功夫"
    ),

    Exercise(
        id = "u228_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Drama ini dilatih lebih dari sebulan, hasilnya sangat bagus.",
        targetHanzi = "这 场 话剧 排练 了 一 个 多 月 效果 非常 好",
        targetPinyin = "Zhè chǎng huàjù páiliàn le yí gè duō yuè xiàoguǒ fēicháng hǎo",
        wordChips = listOf("场:chǎng", "个:gè", "非常:fēicháng", "了:le", "这:Zhè", "好:hǎo", "话剧:huàjù", "排练:páiliàn", "一:yí", "效果:xiàoguǒ", "多:duō", "月:yuè"),
        correctAnswer = "这,场,话剧,排练,了,一,个,多,月,效果,非常,好",
        audioToSpeak = "这场话剧排练了一个多月效果非常好"
    )
)
