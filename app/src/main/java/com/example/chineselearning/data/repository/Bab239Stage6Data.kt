package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 239 - Stage 6: Paru-Paru, Bedah & Gandum
 * Kosakata: 肺 (fèi), 外科 (wàikē), 小麦 (xiǎomài)
 */

val bab239Stage6Part1Exercises = listOf(
    Exercise(
        id = "u239_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "多呼吸新鲜空气对肺很有好处",
        targetPinyin = "Duō hūxī xīnxiān kōngqì duì fèi hěn yǒuhǎochù",
        targetTranslation = "Banyak menghirup udara segar sangat baik bagi paru-paru.",
        dialogueSpeakerText = "他的哥哥是一名优秀的外科医生",
        dialogueSpeakerPinyin = "Tā de gēge shì yìmíng yōuxiùde wàikē yīshēng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("空气:kōngqì", "肺:fèi", "多:Duō", "新鲜:xīnxiān", "对:duì", "有好处:yǒuhǎochù", "呼吸:hūxī", "很:hěn"),
        correctAnswer = "多,呼吸,新鲜,空气,对,肺,很,有好处",
        audioToSpeak = "多呼吸新鲜空气对肺很有好处。"
    ),
    Exercise(
        id = "u239_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他的哥哥是一名优秀的外科医生",
        targetPinyin = "Tā de gēge shì yìmíng yōuxiùde wàikē yīshēng",
        targetTranslation = "Kakak laki-lakinya adalah seorang dokter bedah yang hebat.",
        dialogueSpeakerText = "多呼吸新鲜空气对肺很有好处",
        dialogueSpeakerPinyin = "Duō hūxī xīnxiān kōngqì duì fèi hěn yǒuhǎochù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "的:de", "哥哥:gēge", "优秀的:yōuxiùde", "医生:yīshēng", "一名:yìmíng", "外科:wàikē", "是:shì"),
        correctAnswer = "他,的,哥哥,是,一名,优秀的,外科,医生",
        audioToSpeak = "他的哥哥是一名优秀的外科医生。"
    ),
    Exercise(
        id = "u239_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "多呼吸新鲜空气对肺很有好处",
        targetPinyin = "Duō hūxī xīnxiān kōngqì duì fèi hěn yǒuhǎochù",
        targetTranslation = "Banyak menghirup udara segar sangat baik bagi paru-paru.",
        sentenceWithBlank = "____ 呼吸 新鲜 空气 对 肺 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("多:Duō", "有好处:yǒuhǎochù", "空气:kōngqì", "肺:fèi"),
        correctAnswer = "多,有好处",
        audioToSpeak = "多呼吸新鲜空气对肺很有好处。"
    ),
    Exercise(
        id = "u239_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他的哥哥是一名优秀的外科医生",
        targetPinyin = "Tā de gēge shì yìmíng yōuxiùde wàikē yīshēng",
        targetTranslation = "Kakak laki-lakinya adalah seorang dokter bedah yang hebat.",
        sentenceWithBlank = "____ 的 哥哥 是 一名 优秀的 外科 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "医生:yīshēng", "的:de", "哥哥:gēge"),
        correctAnswer = "他,医生",
        audioToSpeak = "他的哥哥是一名优秀的外科医生。"
    ),
    Exercise(
        id = "u239_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "肺",
        targetPinyin = "fèi",
        targetTranslation = "paru-paru",
        correctAnswer = "paru-paru",
        audioToSpeak = "肺",
        pictureOptions = listOf(
            PictureOption("u239_s6_p1_p1_1", "paru-paru", "", R.drawable.art_two_friends, true),
            PictureOption("u239_s6_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u239_s6_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u239_s6_p1_p1_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u239_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外科",
        targetPinyin = "wàikē",
        targetTranslation = "bedah / poli bedah",
        correctAnswer = "bedah / poli bedah",
        audioToSpeak = "外科",
        pictureOptions = listOf(
            PictureOption("u239_s6_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u239_s6_p1_p2_1", "bedah / poli bedah", "", R.drawable.art_med_surgery, true),
            PictureOption("u239_s6_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u239_s6_p1_p2_3", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u239_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贸易",
        targetPinyin = "màoyì",
        targetTranslation = "perdagangan",
        correctAnswer = "perdagangan",
        audioToSpeak = "贸易",
        pictureOptions = listOf(
            PictureOption("u239_s6_p1_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u239_s6_p1_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u239_s6_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u239_s6_p1_q3_pc1_opt2", "perdagangan", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u239_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商标",
        targetPinyin = "shāngbiāo",
        targetTranslation = "merek dagang",
        correctAnswer = "merek dagang",
        audioToSpeak = "商标",
        pictureOptions = listOf(
            PictureOption("u239_s6_p1_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u239_s6_p1_q3_pc2_opt4", "merek dagang", "", R.drawable.art_shop_mall, true),
            PictureOption("u239_s6_p1_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u239_s6_p1_q3_pc2_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u239_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u239_s6_p1_q3_1", "肺", "fèi", "paru-paru"),
            MatchPairItem("u239_s6_p1_q3_2", "外科", "wàikē", "bedah / poli bedah"),
            MatchPairItem("u239_s6_p1_q3_3", "贸易", "màoyì", "perdagangan"),
            MatchPairItem("u239_s6_p1_q3_4", "商标", "shāngbiāo", "merek dagang")
        )
    ),
    Exercise(
        id = "u239_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "paru-paru",
        sentenceWithBlank = "肺 (________)",
        targetHanzi = "肺",
        targetPinyin = "fèi",
        correctAnswer = "fei",
        keyboardKeys = listOf("f", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "肺"
    ),
    Exercise(
        id = "u239_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bedah / poli bedah",
        sentenceWithBlank = "外科 (________)",
        targetHanzi = "外科",
        targetPinyin = "wàikē",
        correctAnswer = "waike",
        keyboardKeys = listOf("w", "a", "i", "k", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "外科"
    ),
    Exercise(
        id = "u239_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多 呼吸 新鲜 空气 对 肺 很 有好处",
        targetPinyin = "Duō hūxī xīnxiān kōngqì duì fèi hěn yǒuhǎochù",
        targetTranslation = "Banyak menghirup udara segar sangat baik bagi paru-paru.",
        options = listOf(
            "Banyak menghirup udara segar sangat baik bagi paru-paru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Banyak menghirup udara segar sangat baik bagi paru-paru.",
        audioToSpeak = "多呼吸新鲜空气对肺很有好处。"
    ),
    Exercise(
        id = "u239_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 的 哥哥 是 一名 优秀的 外科 医生",
        targetPinyin = "Tā de gēge shì yìmíng yōuxiùde wàikē yīshēng",
        targetTranslation = "Kakak laki-lakinya adalah seorang dokter bedah yang hebat.",
        options = listOf(
            "Kakak laki-lakinya adalah seorang dokter bedah yang hebat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakak laki-lakinya adalah seorang dokter bedah yang hebat.",
        audioToSpeak = "他的哥哥是一名优秀的外科医生。"
    ),
    Exercise(
        id = "u239_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "多 呼吸 新鲜 空气 对 肺 很 有好处",
        targetPinyin = "Duō hūxī xīnxiān kōngqì duì fèi hěn yǒuhǎochù",
        targetTranslation = "Banyak menghirup udara segar sangat baik bagi paru-paru.",
        sentenceWithBlank = "Banyak menghirup udara segar sangat baik bagi ________.",
        options = listOf("pengeluaran", "perdagangan", "paru-paru", "merek dagang"),
        correctAnswer = "paru-paru",
        audioToSpeak = "多呼吸新鲜空气对肺很有好处。"
    ),
    Exercise(
        id = "u239_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak menghirup udara segar sangat baik bagi paru-paru.",
        targetHanzi = "多 呼吸 新鲜 空气 对 肺 很 有好处",
        targetPinyin = "Duō hūxī xīnxiān kōngqì duì fèi hěn yǒuhǎochù",
        wordChips = listOf("空气:kōngqì", "肺:fèi", "多:Duō", "新鲜:xīnxiān", "对:duì", "有好处:yǒuhǎochù", "呼吸:hūxī", "很:hěn"),
        correctAnswer = "多,呼吸,新鲜,空气,对,肺,很,有好处",
        illustrationRes = 0,
        audioToSpeak = "多呼吸新鲜空气对肺很有好处。"
    ),
    Exercise(
        id = "u239_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kakak laki-lakinya adalah seorang dokter bedah yang hebat.",
        targetHanzi = "他 的 哥哥 是 一名 优秀的 外科 医生",
        targetPinyin = "Tā de gēge shì yìmíng yōuxiùde wàikē yīshēng",
        wordChips = listOf("他:Tā", "的:de", "哥哥:gēge", "优秀的:yōuxiùde", "医生:yīshēng", "一名:yìmíng", "外科:wàikē", "是:shì"),
        correctAnswer = "他,的,哥哥,是,一名,优秀的,外科,医生",
        audioToSpeak = "他的哥哥是一名优秀的外科医生。"
    )
)

val bab239Stage6Part2Exercises = listOf(
    Exercise(
        id = "u239_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外科",
        targetPinyin = "wàikē",
        targetTranslation = "bedah / poli bedah",
        correctAnswer = "bedah / poli bedah",
        audioToSpeak = "外科",
        pictureOptions = listOf(
            PictureOption("u239_s6_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u239_s6_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u239_s6_p2_p1_2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u239_s6_p2_p1_1", "bedah / poli bedah", "", R.drawable.art_med_surgery, true)
        )
    ),
    Exercise(
        id = "u239_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小麦",
        targetPinyin = "xiǎomài",
        targetTranslation = "gandum",
        correctAnswer = "gandum",
        audioToSpeak = "小麦",
        pictureOptions = listOf(
            PictureOption("u239_s6_p2_p2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u239_s6_p2_p2_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u239_s6_p2_p2_1", "gandum", "", R.drawable.art_food_bread, true),
            PictureOption("u239_s6_p2_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u239_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贸易",
        targetPinyin = "màoyì",
        targetTranslation = "perdagangan",
        correctAnswer = "perdagangan",
        audioToSpeak = "贸易",
        pictureOptions = listOf(
            PictureOption("u239_s6_p2_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u239_s6_p2_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u239_s6_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u239_s6_p2_q3_pc1_opt1", "perdagangan", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u239_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商标",
        targetPinyin = "shāngbiāo",
        targetTranslation = "merek dagang",
        correctAnswer = "merek dagang",
        audioToSpeak = "商标",
        pictureOptions = listOf(
            PictureOption("u239_s6_p2_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u239_s6_p2_q3_pc2_opt4", "merek dagang", "", R.drawable.art_shop_mall, true),
            PictureOption("u239_s6_p2_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u239_s6_p2_q3_pc2_opt1", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u239_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u239_s6_p2_q3_1", "外科", "wàikē", "bedah / poli bedah"),
            MatchPairItem("u239_s6_p2_q3_2", "小麦", "xiǎomài", "gandum"),
            MatchPairItem("u239_s6_p2_q3_3", "贸易", "màoyì", "perdagangan"),
            MatchPairItem("u239_s6_p2_q3_4", "商标", "shāngbiāo", "merek dagang")
        )
    ),
    Exercise(
        id = "u239_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bedah / poli bedah",
        sentenceWithBlank = "外科 (________)",
        targetHanzi = "外科",
        targetPinyin = "wàikē",
        correctAnswer = "waike",
        keyboardKeys = listOf("w", "a", "i", "k", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "外科"
    ),
    Exercise(
        id = "u239_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gandum",
        sentenceWithBlank = "小麦 (________)",
        targetHanzi = "小麦",
        targetPinyin = "xiǎomài",
        correctAnswer = "xiaomai",
        keyboardKeys = listOf("x", "i", "a", "o", "m", "e", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "小麦"
    ),
    Exercise(
        id = "u239_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "北方 农田 里 种着 大片 金黄的 小麦",
        targetPinyin = "Běifāng nóngtián lǐ zhòngzhe dàpiàn jīnhuángde xiǎomài",
        targetTranslation = "Di ladang utara terhampar luas tanaman gandum berwarna keemasan.",
        options = listOf(
            "Di ladang utara terhampar luas tanaman gandum berwarna keemasan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di ladang utara terhampar luas tanaman gandum berwarna keemasan.",
        audioToSpeak = "北方农田里种着大片金黄的小麦。"
    ),
    Exercise(
        id = "u239_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医生 建议 少 抽烟 保护 肺部 健康",
        targetPinyin = "Yīshēng jiànyì shǎo chōuyān bǎohù fèibù jiànkāng",
        targetTranslation = "Dokter menyarankan kurangi merokok demi menjaga kesehatan paru-paru.",
        options = listOf(
            "Dokter menyarankan kurangi merokok demi menjaga kesehatan paru-paru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dokter menyarankan kurangi merokok demi menjaga kesehatan paru-paru.",
        audioToSpeak = "医生建议少抽烟保护肺部健康。"
    ),
    Exercise(
        id = "u239_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "北方 农田 里 种着 大片 金黄的 小麦",
        targetPinyin = "Běifāng nóngtián lǐ zhòngzhe dàpiàn jīnhuángde xiǎomài",
        targetTranslation = "Di ladang utara terhampar luas tanaman gandum berwarna keemasan.",
        sentenceWithBlank = "Arti dari 「外科」 adalah ________.",
        options = listOf("perdagangan", "pengeluaran", "merek dagang", "bedah"),
        correctAnswer = "bedah",
        audioToSpeak = "北方农田里种着大片金黄的小麦。"
    ),
    Exercise(
        id = "u239_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di ladang utara terhampar luas tanaman gandum berwarna keemasan.",
        targetHanzi = "北方 农田 里 种着 大片 金黄的 小麦",
        targetPinyin = "Běifāng nóngtián lǐ zhòngzhe dàpiàn jīnhuángde xiǎomài",
        wordChips = listOf("小麦:xiǎomài", "北方:Běifāng", "大片:dàpiàn", "种着:zhòngzhe", "金黄的:jīnhuángde", "里:lǐ", "农田:nóngtián"),
        correctAnswer = "北方,农田,里,种着,大片,金黄的,小麦",
        illustrationRes = 0,
        audioToSpeak = "北方农田里种着大片金黄的小麦。"
    ),
    Exercise(
        id = "u239_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dokter menyarankan kurangi merokok demi menjaga kesehatan paru-paru.",
        targetHanzi = "医生 建议 少 抽烟 保护 肺部 健康",
        targetPinyin = "Yīshēng jiànyì shǎo chōuyān bǎohù fèibù jiànkāng",
        wordChips = listOf("保护:bǎohù", "肺部:fèibù", "抽烟:chōuyān", "建议:jiànyì", "医生:Yīshēng", "少:shǎo", "健康:jiànkāng"),
        correctAnswer = "医生,建议,少,抽烟,保护,肺部,健康",
        audioToSpeak = "医生建议少抽烟保护肺部健康。"
    )
)
