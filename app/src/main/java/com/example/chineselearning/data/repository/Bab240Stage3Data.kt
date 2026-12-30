package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 240 - Stage 3: Koordinasi, Celah & Terputus
 * Kosakata: 对接 (duìjiē), 漏洞 (lòudòng), 中断 (zhōngduàn)
 */

val bab240Stage3Part1Exercises = listOf(
    Exercise(
        id = "u240_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天我去和合作方对接活动细节",
        targetPinyin = "Míngtiān wǒ qù hé hézuòfāng duìjiē huódòng xìjié",
        targetTranslation = "Besok saya pergi berkoordinasi dengan mitra mengenai detail acara.",
        dialogueSpeakerText = "工程师很快修复了这个系统漏洞",
        dialogueSpeakerPinyin = "Gōngchéngshī hěnkuài xiūfù le zhège xìtǒng lòudòng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("活动:huódòng", "细节:xìjié", "对接:duìjiē", "明天:Míngtiān", "和:hé", "去:qù", "我:wǒ", "合作方:hézuòfāng"),
        correctAnswer = "明天,我,去,和,合作方,对接,活动,细节",
        audioToSpeak = "明天我去和合作方对接活动细节。"
    ),
    Exercise(
        id = "u240_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "工程师很快修复了这个系统漏洞",
        targetPinyin = "Gōngchéngshī hěnkuài xiūfù le zhège xìtǒng lòudòng",
        targetTranslation = "Insinyur dengan cepat memperbaiki celah sistem ini.",
        dialogueSpeakerText = "明天我去和合作方对接活动细节",
        dialogueSpeakerPinyin = "Míngtiān wǒ qù hé hézuòfāng duìjiē huódòng xìjié",
        dialogueBlankIsFirst = false,
        wordChips = listOf("系统:xìtǒng", "漏洞:lòudòng", "了:le", "很快:hěnkuài", "这个:zhège", "工程师:Gōngchéngshī", "修复:xiūfù"),
        correctAnswer = "工程师,很快,修复,了,这个,系统,漏洞",
        audioToSpeak = "工程师很快修复了这个系统漏洞。"
    ),
    Exercise(
        id = "u240_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天我去和合作方对接活动细节",
        targetPinyin = "Míngtiān wǒ qù hé hézuòfāng duìjiē huódòng xìjié",
        targetTranslation = "Besok saya pergi berkoordinasi dengan mitra mengenai detail acara.",
        sentenceWithBlank = "____ 我 去 和 合作方 对接 活动 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "细节:xìjié", "活动:huódòng", "对接:duìjiē"),
        correctAnswer = "明天,细节",
        audioToSpeak = "明天我去和合作方对接活动细节。"
    ),
    Exercise(
        id = "u240_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "工程师很快修复了这个系统漏洞",
        targetPinyin = "Gōngchéngshī hěnkuài xiūfù le zhège xìtǒng lòudòng",
        targetTranslation = "Insinyur dengan cepat memperbaiki celah sistem ini.",
        sentenceWithBlank = "____ 很快 修复 了 这个 系统 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("工程师:Gōngchéngshī", "漏洞:lòudòng", "系统:xìtǒng", "了:le"),
        correctAnswer = "工程师,漏洞",
        audioToSpeak = "工程师很快修复了这个系统漏洞。"
    ),
    Exercise(
        id = "u240_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对接",
        targetPinyin = "duìjiē",
        targetTranslation = "menghubungkan / koordinasi",
        correctAnswer = "menghubungkan / koordinasi",
        audioToSpeak = "对接",
        pictureOptions = listOf(
            PictureOption("u240_s3_p1_p1_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u240_s3_p1_p1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u240_s3_p1_p1_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u240_s3_p1_p1_1", "menghubungkan / koordinasi", "", R.drawable.art_social_discussion, true)
        )
    ),
    Exercise(
        id = "u240_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漏洞",
        targetPinyin = "lòudòng",
        targetTranslation = "celah / kekurangan",
        correctAnswer = "celah / kekurangan",
        audioToSpeak = "漏洞",
        pictureOptions = listOf(
            PictureOption("u240_s3_p1_p2_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u240_s3_p1_p2_1", "celah / kekurangan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u240_s3_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u240_s3_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u240_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "畅销",
        targetPinyin = "chàngxiāo",
        targetTranslation = "laris manis",
        correctAnswer = "laris manis",
        audioToSpeak = "畅销",
        pictureOptions = listOf(
            PictureOption("u240_s3_p1_q3_pc1_opt4", "laris manis", "", R.drawable.art_food_cake, true),
            PictureOption("u240_s3_p1_q3_pc1_opt3", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u240_s3_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u240_s3_p1_q3_pc1_opt1", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),
    Exercise(
        id = "u240_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推销",
        targetPinyin = "tuīxiāo",
        targetTranslation = "mempromosikan / menjual",
        correctAnswer = "mempromosikan / menjual",
        audioToSpeak = "推销",
        pictureOptions = listOf(
            PictureOption("u240_s3_p1_q3_pc2_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u240_s3_p1_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u240_s3_p1_q3_pc2_opt2", "mempromosikan / menjual", "", R.drawable.art_shop_mall, true),
            PictureOption("u240_s3_p1_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u240_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u240_s3_p1_q3_1", "对接", "duìjiē", "menghubungkan / koordinasi"),
            MatchPairItem("u240_s3_p1_q3_2", "漏洞", "lòudòng", "celah / kekurangan"),
            MatchPairItem("u240_s3_p1_q3_3", "畅销", "chàngxiāo", "laris manis"),
            MatchPairItem("u240_s3_p1_q3_4", "推销", "tuīxiāo", "mempromosikan / menjual")
        )
    ),
    Exercise(
        id = "u240_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghubungkan / koordinasi",
        sentenceWithBlank = "对接 (________)",
        targetHanzi = "对接",
        targetPinyin = "duìjiē",
        correctAnswer = "duijie",
        keyboardKeys = listOf("d", "u", "i", "j", "e", "a", "o", "b", "g", "h", "l", "m"),
        audioToSpeak = "对接"
    ),
    Exercise(
        id = "u240_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "celah / kekurangan",
        sentenceWithBlank = "漏洞 (________)",
        targetHanzi = "漏洞",
        targetPinyin = "lòudòng",
        correctAnswer = "loudong",
        keyboardKeys = listOf("l", "o", "u", "d", "n", "g", "a", "e", "i", "b", "h", "j"),
        audioToSpeak = "漏洞"
    ),
    Exercise(
        id = "u240_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 我 去 和 合作方 对接 活动 细节",
        targetPinyin = "Míngtiān wǒ qù hé hézuòfāng duìjiē huódòng xìjié",
        targetTranslation = "Besok saya pergi berkoordinasi dengan mitra mengenai detail acara.",
        options = listOf(
            "Besok saya pergi berkoordinasi dengan mitra mengenai detail acara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Besok saya pergi berkoordinasi dengan mitra mengenai detail acara.",
        audioToSpeak = "明天我去和合作方对接活动细节。"
    ),
    Exercise(
        id = "u240_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工程师 很快 修复 了 这个 系统 漏洞",
        targetPinyin = "Gōngchéngshī hěnkuài xiūfù le zhège xìtǒng lòudòng",
        targetTranslation = "Insinyur dengan cepat memperbaiki celah sistem ini.",
        options = listOf(
            "Insinyur dengan cepat memperbaiki celah sistem ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Insinyur dengan cepat memperbaiki celah sistem ini.",
        audioToSpeak = "工程师很快修复了这个系统漏洞。"
    ),
    Exercise(
        id = "u240_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "明天 我 去 和 合作方 对接 活动 细节",
        targetPinyin = "Míngtiān wǒ qù hé hézuòfāng duìjiē huódòng xìjié",
        targetTranslation = "Besok saya pergi berkoordinasi dengan mitra mengenai detail acara.",
        sentenceWithBlank = "Arti dari 「对接」 adalah ________.",
        options = listOf("produk olahan", "mempromosikan", "laris manis", "menghubungkan"),
        correctAnswer = "menghubungkan",
        audioToSpeak = "明天我去和合作方对接活动细节。"
    ),
    Exercise(
        id = "u240_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok saya pergi berkoordinasi dengan mitra mengenai detail acara.",
        targetHanzi = "明天 我 去 和 合作方 对接 活动 细节",
        targetPinyin = "Míngtiān wǒ qù hé hézuòfāng duìjiē huódòng xìjié",
        wordChips = listOf("活动:huódòng", "细节:xìjié", "对接:duìjiē", "明天:Míngtiān", "和:hé", "去:qù", "我:wǒ", "合作方:hézuòfāng"),
        correctAnswer = "明天,我,去,和,合作方,对接,活动,细节",
        illustrationRes = 0,
        audioToSpeak = "明天我去和合作方对接活动细节。"
    ),
    Exercise(
        id = "u240_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Insinyur dengan cepat memperbaiki celah sistem ini.",
        targetHanzi = "工程师 很快 修复 了 这个 系统 漏洞",
        targetPinyin = "Gōngchéngshī hěnkuài xiūfù le zhège xìtǒng lòudòng",
        wordChips = listOf("系统:xìtǒng", "漏洞:lòudòng", "了:le", "很快:hěnkuài", "这个:zhège", "工程师:Gōngchéngshī", "修复:xiūfù"),
        correctAnswer = "工程师,很快,修复,了,这个,系统,漏洞",
        audioToSpeak = "工程师很快修复了这个系统漏洞。"
    )
)

val bab240Stage3Part2Exercises = listOf(
    Exercise(
        id = "u240_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漏洞",
        targetPinyin = "lòudòng",
        targetTranslation = "celah / kekurangan",
        correctAnswer = "celah / kekurangan",
        audioToSpeak = "漏洞",
        pictureOptions = listOf(
            PictureOption("u240_s3_p2_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u240_s3_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u240_s3_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u240_s3_p2_p1_1", "celah / kekurangan", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u240_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "中断",
        targetPinyin = "zhōngduàn",
        targetTranslation = "terputus / terhenti",
        correctAnswer = "terputus / terhenti",
        audioToSpeak = "中断",
        pictureOptions = listOf(
            PictureOption("u240_s3_p2_p2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u240_s3_p2_p2_1", "terputus / terhenti", "", R.drawable.art_pos_in, true),
            PictureOption("u240_s3_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u240_s3_p2_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u240_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "畅销",
        targetPinyin = "chàngxiāo",
        targetTranslation = "laris manis",
        correctAnswer = "laris manis",
        audioToSpeak = "畅销",
        pictureOptions = listOf(
            PictureOption("u240_s3_p2_q3_pc1_opt4", "laris manis", "", R.drawable.art_food_cake, true),
            PictureOption("u240_s3_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u240_s3_p2_q3_pc1_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u240_s3_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u240_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推销",
        targetPinyin = "tuīxiāo",
        targetTranslation = "mempromosikan / menjual",
        correctAnswer = "mempromosikan / menjual",
        audioToSpeak = "推销",
        pictureOptions = listOf(
            PictureOption("u240_s3_p2_q3_pc2_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u240_s3_p2_q3_pc2_opt2", "mempromosikan / menjual", "", R.drawable.art_shop_mall, true),
            PictureOption("u240_s3_p2_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u240_s3_p2_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u240_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u240_s3_p2_q3_1", "漏洞", "lòudòng", "celah / kekurangan"),
            MatchPairItem("u240_s3_p2_q3_2", "中断", "zhōngduàn", "terputus / terhenti"),
            MatchPairItem("u240_s3_p2_q3_3", "畅销", "chàngxiāo", "laris manis"),
            MatchPairItem("u240_s3_p2_q3_4", "推销", "tuīxiāo", "mempromosikan / menjual")
        )
    ),
    Exercise(
        id = "u240_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "celah / kekurangan",
        sentenceWithBlank = "漏洞 (________)",
        targetHanzi = "漏洞",
        targetPinyin = "lòudòng",
        correctAnswer = "loudong",
        keyboardKeys = listOf("l", "o", "u", "d", "n", "g", "a", "e", "i", "b", "h", "j"),
        audioToSpeak = "漏洞"
    ),
    Exercise(
        id = "u240_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terputus / terhenti",
        sentenceWithBlank = "中断 (________)",
        targetHanzi = "中断",
        targetPinyin = "zhōngduàn",
        correctAnswer = "zhongduan",
        keyboardKeys = listOf("z", "h", "o", "n", "g", "d", "u", "a", "e", "i", "b", "j"),
        audioToSpeak = "中断"
    ),
    Exercise(
        id = "u240_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚才 突然 停电 导致 会议 暂时 中断",
        targetPinyin = "Gāngcái tūrán tíngdiàn dǎozhì huìyì zànshí zhōngduàn",
        targetTranslation = "Barusan listrik padam mendadak sehingga rapat terhenti sementara.",
        options = listOf(
            "Barusan listrik padam mendadak sehingga rapat terhenti sementara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Barusan listrik padam mendadak sehingga rapat terhenti sementara.",
        audioToSpeak = "刚才突然停电导致会议暂时中断。"
    ),
    Exercise(
        id = "u240_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "两个 团队 对接 顺畅 项目 进展 很 快",
        targetPinyin = "Liǎnggè tuánduì duìjiē shùnchàng xiàngmù jìnzhǎn hěn kuài",
        targetTranslation = "Koordinasi kedua tim lancar sehingga progres proyek sangat cepat.",
        options = listOf(
            "Koordinasi kedua tim lancar sehingga progres proyek sangat cepat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Koordinasi kedua tim lancar sehingga progres proyek sangat cepat.",
        audioToSpeak = "两个团队对接顺畅项目进展很快。"
    ),
    Exercise(
        id = "u240_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "刚才 突然 停电 导致 会议 暂时 中断",
        targetPinyin = "Gāngcái tūrán tíngdiàn dǎozhì huìyì zànshí zhōngduàn",
        targetTranslation = "Barusan listrik padam mendadak sehingga rapat terhenti sementara.",
        sentenceWithBlank = "Arti dari 「漏洞」 adalah ________.",
        options = listOf("produk olahan", "laris manis", "mempromosikan", "celah"),
        correctAnswer = "celah",
        audioToSpeak = "刚才突然停电导致会议暂时中断。"
    ),
    Exercise(
        id = "u240_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Barusan listrik padam mendadak sehingga rapat terhenti sementara.",
        targetHanzi = "刚才 突然 停电 导致 会议 暂时 中断",
        targetPinyin = "Gāngcái tūrán tíngdiàn dǎozhì huìyì zànshí zhōngduàn",
        wordChips = listOf("刚才:Gāngcái", "暂时:zànshí", "停电:tíngdiàn", "中断:zhōngduàn", "会议:huìyì", "导致:dǎozhì", "突然:tūrán"),
        correctAnswer = "刚才,突然,停电,导致,会议,暂时,中断",
        illustrationRes = 0,
        audioToSpeak = "刚才突然停电导致会议暂时中断。"
    ),
    Exercise(
        id = "u240_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Koordinasi kedua tim lancar sehingga progres proyek sangat cepat.",
        targetHanzi = "两个 团队 对接 顺畅 项目 进展 很 快",
        targetPinyin = "Liǎnggè tuánduì duìjiē shùnchàng xiàngmù jìnzhǎn hěn kuài",
        wordChips = listOf("团队:tuánduì", "很:hěn", "顺畅:shùnchàng", "两个:Liǎnggè", "对接:duìjiē", "进展:jìnzhǎn", "项目:xiàngmù", "快:kuài"),
        correctAnswer = "两个,团队,对接,顺畅,项目,进展,很,快",
        audioToSpeak = "两个团队对接顺畅项目进展很快。"
    )
)
