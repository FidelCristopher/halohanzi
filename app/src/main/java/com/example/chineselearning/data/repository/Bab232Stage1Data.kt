package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 232 - Stage 1: Tekstur, Bahan Mentah & Bahan Baku
 * Kosakata: 材质 (cáizhì), 原材料 (yuáncáiliào), 原料 (yuánliào)
 */

val bab232Stage1Part1Exercises = listOf(
    Exercise(
        id = "u232_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这件外套的材质摸起来很舒服",
        targetPinyin = "Zhèjiàn wàitào de cáizhì mōqǐlái hěn shūfu",
        targetTranslation = "Bahan jaket ini terasa sangat nyaman saat disentuh.",
        dialogueSpeakerText = "工厂每天需要大量优质原材料",
        dialogueSpeakerPinyin = "Gōngchǎng měitiān xūyào dàliàng yōuzhì yuáncáiliào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "外套:wàitào", "舒服:shūfu", "这件:Zhèjiàn", "摸起来:mōqǐlái", "材质:cáizhì", "的:de"),
        correctAnswer = "这件,外套,的,材质,摸起来,很,舒服",
        audioToSpeak = "这件外套的材质摸起来很舒服。"
    ),
    Exercise(
        id = "u232_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "工厂每天需要大量优质原材料",
        targetPinyin = "Gōngchǎng měitiān xūyào dàliàng yōuzhì yuáncáiliào",
        targetTranslation = "Pabrik setiap hari membutuhkan banyak bahan mentah berkualitas.",
        dialogueSpeakerText = "这件外套的材质摸起来很舒服",
        dialogueSpeakerPinyin = "Zhèjiàn wàitào de cáizhì mōqǐlái hěn shūfu",
        dialogueBlankIsFirst = false,
        wordChips = listOf("原材料:yuáncáiliào", "大量:dàliàng", "每天:měitiān", "工厂:Gōngchǎng", "优质:yōuzhì", "需要:xūyào"),
        correctAnswer = "工厂,每天,需要,大量,优质,原材料",
        audioToSpeak = "工厂每天需要大量优质原材料。"
    ),
    Exercise(
        id = "u232_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这件外套的材质摸起来很舒服",
        targetPinyin = "Zhèjiàn wàitào de cáizhì mōqǐlái hěn shūfu",
        targetTranslation = "Bahan jaket ini terasa sangat nyaman saat disentuh.",
        sentenceWithBlank = "____ 外套 的 材质 摸起来 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这件:Zhèjiàn", "舒服:shūfu", "很:hěn", "外套:wàitào"),
        correctAnswer = "这件,舒服",
        audioToSpeak = "这件外套的材质摸起来很舒服。"
    ),
    Exercise(
        id = "u232_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "工厂每天需要大量优质原材料",
        targetPinyin = "Gōngchǎng měitiān xūyào dàliàng yōuzhì yuáncáiliào",
        targetTranslation = "Pabrik setiap hari membutuhkan banyak bahan mentah berkualitas.",
        sentenceWithBlank = "____ 每天 需要 大量 优质 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("工厂:Gōngchǎng", "原材料:yuáncáiliào", "大量:dàliàng", "每天:měitiān"),
        correctAnswer = "工厂,原材料",
        audioToSpeak = "工厂每天需要大量优质原材料。"
    ),
    Exercise(
        id = "u232_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "材质",
        targetPinyin = "cáizhì",
        targetTranslation = "bahan dan tekstur",
        correctAnswer = "bahan dan tekstur",
        audioToSpeak = "材质",
        pictureOptions = listOf(
            PictureOption("u232_s1_p1_p1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u232_s1_p1_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u232_s1_p1_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u232_s1_p1_p1_1", "bahan dan tekstur", "", R.drawable.art_work_materials, true)
        )
    ),
    Exercise(
        id = "u232_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原材料",
        targetPinyin = "yuáncáiliào",
        targetTranslation = "bahan mentah",
        correctAnswer = "bahan mentah",
        audioToSpeak = "原材料",
        pictureOptions = listOf(
            PictureOption("u232_s1_p1_p2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u232_s1_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u232_s1_p1_p2_1", "bahan mentah", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s1_p1_p2_2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u232_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原料",
        targetPinyin = "yuánliào",
        targetTranslation = "bahan baku",
        correctAnswer = "bahan baku",
        audioToSpeak = "原料",
        pictureOptions = listOf(
            PictureOption("u232_s1_p1_q3_pc1_opt4", "bahan baku", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s1_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u232_s1_p1_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u232_s1_p1_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u232_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工序",
        targetPinyin = "gōngxù",
        targetTranslation = "tahap pengerjaan",
        correctAnswer = "tahap pengerjaan",
        audioToSpeak = "工序",
        pictureOptions = listOf(
            PictureOption("u232_s1_p1_q3_pc2_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u232_s1_p1_q3_pc2_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u232_s1_p1_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u232_s1_p1_q3_pc2_opt4", "tahap pengerjaan", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u232_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u232_s1_p1_q3_1", "材质", "cáizhì", "bahan dan tekstur"),
            MatchPairItem("u232_s1_p1_q3_2", "原材料", "yuáncáiliào", "bahan mentah"),
            MatchPairItem("u232_s1_p1_q3_3", "原料", "yuánliào", "bahan baku"),
            MatchPairItem("u232_s1_p1_q3_4", "工序", "gōngxù", "tahap pengerjaan")
        )
    ),
    Exercise(
        id = "u232_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahan dan tekstur",
        sentenceWithBlank = "材质 (________)",
        targetHanzi = "材质",
        targetPinyin = "cáizhì",
        correctAnswer = "caizhi",
        keyboardKeys = listOf("c", "a", "i", "z", "h", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "材质"
    ),
    Exercise(
        id = "u232_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahan mentah",
        sentenceWithBlank = "原材料 (________)",
        targetHanzi = "原材料",
        targetPinyin = "yuáncáiliào",
        correctAnswer = "yuancailiao",
        keyboardKeys = listOf("y", "u", "a", "n", "c", "i", "l", "o", "e", "b", "d", "g"),
        audioToSpeak = "原材料"
    ),
    Exercise(
        id = "u232_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这件 外套 的 材质 摸起来 很 舒服",
        targetPinyin = "Zhèjiàn wàitào de cáizhì mōqǐlái hěn shūfu",
        targetTranslation = "Bahan jaket ini terasa sangat nyaman saat disentuh.",
        options = listOf(
            "Bahan jaket ini terasa sangat nyaman saat disentuh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bahan jaket ini terasa sangat nyaman saat disentuh.",
        audioToSpeak = "这件外套的材质摸起来很舒服。"
    ),
    Exercise(
        id = "u232_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工厂 每天 需要 大量 优质 原材料",
        targetPinyin = "Gōngchǎng měitiān xūyào dàliàng yōuzhì yuáncáiliào",
        targetTranslation = "Pabrik setiap hari membutuhkan banyak bahan mentah berkualitas.",
        options = listOf(
            "Pabrik setiap hari membutuhkan banyak bahan mentah berkualitas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pabrik setiap hari membutuhkan banyak bahan mentah berkualitas.",
        audioToSpeak = "工厂每天需要大量优质原材料。"
    ),
    Exercise(
        id = "u232_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这件 外套 的 材质 摸起来 很 舒服",
        targetPinyin = "Zhèjiàn wàitào de cáizhì mōqǐlái hěn shūfu",
        targetTranslation = "Bahan jaket ini terasa sangat nyaman saat disentuh.",
        sentenceWithBlank = "Arti dari 「材质」 adalah ________.",
        options = listOf("bahan dan tekstur", "bahan mentah", "tahap pengerjaan", "bahan baku"),
        correctAnswer = "bahan dan tekstur",
        audioToSpeak = "这件外套的材质摸起来很舒服。"
    ),
    Exercise(
        id = "u232_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bahan jaket ini terasa sangat nyaman saat disentuh.",
        targetHanzi = "这件 外套 的 材质 摸起来 很 舒服",
        targetPinyin = "Zhèjiàn wàitào de cáizhì mōqǐlái hěn shūfu",
        wordChips = listOf("很:hěn", "外套:wàitào", "舒服:shūfu", "这件:Zhèjiàn", "摸起来:mōqǐlái", "材质:cáizhì", "的:de"),
        correctAnswer = "这件,外套,的,材质,摸起来,很,舒服",
        illustrationRes = 0,
        audioToSpeak = "这件外套的材质摸起来很舒服。"
    ),
    Exercise(
        id = "u232_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pabrik setiap hari membutuhkan banyak bahan mentah berkualitas.",
        targetHanzi = "工厂 每天 需要 大量 优质 原材料",
        targetPinyin = "Gōngchǎng měitiān xūyào dàliàng yōuzhì yuáncáiliào",
        wordChips = listOf("原材料:yuáncáiliào", "大量:dàliàng", "每天:měitiān", "工厂:Gōngchǎng", "优质:yōuzhì", "需要:xūyào"),
        correctAnswer = "工厂,每天,需要,大量,优质,原材料",
        audioToSpeak = "工厂每天需要大量优质原材料。"
    )
)

val bab232Stage1Part2Exercises = listOf(
    Exercise(
        id = "u232_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原材料",
        targetPinyin = "yuáncáiliào",
        targetTranslation = "bahan mentah",
        correctAnswer = "bahan mentah",
        audioToSpeak = "原材料",
        pictureOptions = listOf(
            PictureOption("u232_s1_p2_p1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u232_s1_p2_p1_1", "bahan mentah", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s1_p2_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u232_s1_p2_p1_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u232_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原料",
        targetPinyin = "yuánliào",
        targetTranslation = "bahan baku",
        correctAnswer = "bahan baku",
        audioToSpeak = "原料",
        pictureOptions = listOf(
            PictureOption("u232_s1_p2_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u232_s1_p2_p2_1", "bahan baku", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s1_p2_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u232_s1_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u232_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "材质",
        targetPinyin = "cáizhì",
        targetTranslation = "bahan dan tekstur",
        correctAnswer = "bahan dan tekstur",
        audioToSpeak = "材质",
        pictureOptions = listOf(
            PictureOption("u232_s1_p2_q3_pc1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u232_s1_p2_q3_pc1_opt1", "bahan dan tekstur", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s1_p2_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u232_s1_p2_q3_pc1_opt2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u232_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工序",
        targetPinyin = "gōngxù",
        targetTranslation = "tahap pengerjaan",
        correctAnswer = "tahap pengerjaan",
        audioToSpeak = "工序",
        pictureOptions = listOf(
            PictureOption("u232_s1_p2_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u232_s1_p2_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u232_s1_p2_q3_pc2_opt1", "tahap pengerjaan", "", R.drawable.art_edu_study, true),
            PictureOption("u232_s1_p2_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u232_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u232_s1_p2_q3_1", "原材料", "yuáncáiliào", "bahan mentah"),
            MatchPairItem("u232_s1_p2_q3_2", "原料", "yuánliào", "bahan baku"),
            MatchPairItem("u232_s1_p2_q3_3", "材质", "cáizhì", "bahan dan tekstur"),
            MatchPairItem("u232_s1_p2_q3_4", "工序", "gōngxù", "tahap pengerjaan")
        )
    ),
    Exercise(
        id = "u232_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahan mentah",
        sentenceWithBlank = "原材料 (________)",
        targetHanzi = "原材料",
        targetPinyin = "yuáncáiliào",
        correctAnswer = "yuancailiao",
        keyboardKeys = listOf("y", "u", "a", "n", "c", "i", "l", "o", "e", "b", "d", "g"),
        audioToSpeak = "原材料"
    ),
    Exercise(
        id = "u232_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahan baku",
        sentenceWithBlank = "原料 (________)",
        targetHanzi = "原料",
        targetPinyin = "yuánliào",
        correctAnswer = "yuanliao",
        keyboardKeys = listOf("y", "u", "a", "n", "l", "i", "o", "e", "b", "d", "g", "h"),
        audioToSpeak = "原料"
    ),
    Exercise(
        id = "u232_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做 面包 的 原料 必须 保持 新鲜",
        targetPinyin = "Zuò miànbāo de yuánliào bìxū bǎochí xīnxiān",
        targetTranslation = "Bahan baku membuat roti harus tetap segar.",
        options = listOf(
            "Bahan baku membuat roti harus tetap segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bahan baku membuat roti harus tetap segar.",
        audioToSpeak = "做面包的原料必须保持新鲜。"
    ),
    Exercise(
        id = "u232_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "杯子 的 材质 很 轻 而且 耐热",
        targetPinyin = "Bēizi de cáizhì hěn qīng érqiě nàirè",
        targetTranslation = "Bahan gelas ini sangat ringan dan tahan panas.",
        options = listOf(
            "Bahan gelas ini sangat ringan dan tahan panas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bahan gelas ini sangat ringan dan tahan panas.",
        audioToSpeak = "杯子的材质很轻而且耐热。"
    ),
    Exercise(
        id = "u232_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "做 面包 的 原料 必须 保持 新鲜",
        targetPinyin = "Zuò miànbāo de yuánliào bìxū bǎochí xīnxiān",
        targetTranslation = "Bahan baku membuat roti harus tetap segar.",
        sentenceWithBlank = "Arti dari 「原材料」 adalah ________.",
        options = listOf("tahap pengerjaan", "bahan baku", "bahan dan tekstur", "bahan mentah"),
        correctAnswer = "bahan mentah",
        audioToSpeak = "做面包的原料必须保持新鲜。"
    ),
    Exercise(
        id = "u232_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bahan baku membuat roti harus tetap segar.",
        targetHanzi = "做 面包 的 原料 必须 保持 新鲜",
        targetPinyin = "Zuò miànbāo de yuánliào bìxū bǎochí xīnxiān",
        wordChips = listOf("做:Zuò", "原料:yuánliào", "新鲜:xīnxiān", "面包:miànbāo", "必须:bìxū", "保持:bǎochí", "的:de"),
        correctAnswer = "做,面包,的,原料,必须,保持,新鲜",
        illustrationRes = 0,
        audioToSpeak = "做面包的原料必须保持新鲜。"
    ),
    Exercise(
        id = "u232_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bahan gelas ini sangat ringan dan tahan panas.",
        targetHanzi = "杯子 的 材质 很 轻 而且 耐热",
        targetPinyin = "Bēizi de cáizhì hěn qīng érqiě nàirè",
        wordChips = listOf("杯子:Bēizi", "材质:cáizhì", "的:de", "轻:qīng", "耐热:nàirè", "很:hěn", "而且:érqiě"),
        correctAnswer = "杯子,的,材质,很,轻,而且,耐热",
        audioToSpeak = "杯子的材质很轻而且耐热。"
    )
)
