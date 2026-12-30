package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 232 - Stage 6: Buruk, Berkedip & Miring
 * Kosakata: 恶劣 (èliè), 闪 (shǎn), 歪 (wāi)
 */

val bab232Stage6Part1Exercises = listOf(
    Exercise(
        id = "u232_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天天气恶劣航班临时取消",
        targetPinyin = "Jīntiān tiānqì èliè hángbān línshí qǔxiāo",
        targetTranslation = "Cuaca hari ini buruk, penerbangan dibatalkan sementara.",
        dialogueSpeakerText = "墙上的指示灯一直在闪",
        dialogueSpeakerPinyin = "Qiángshàng de zhǐshìdēng yìzhízài shǎn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("取消:qǔxiāo", "今天:Jīntiān", "临时:línshí", "航班:hángbān", "恶劣:èliè", "天气:tiānqì"),
        correctAnswer = "今天,天气,恶劣,航班,临时,取消",
        audioToSpeak = "今天天气恶劣航班临时取消。"
    ),
    Exercise(
        id = "u232_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "墙上的指示灯一直在闪",
        targetPinyin = "Qiángshàng de zhǐshìdēng yìzhízài shǎn",
        targetTranslation = "Lampu indikator di dinding terus berkedip.",
        dialogueSpeakerText = "今天天气恶劣航班临时取消",
        dialogueSpeakerPinyin = "Jīntiān tiānqì èliè hángbān línshí qǔxiāo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "指示灯:zhǐshìdēng", "一直在:yìzhízài", "墙上:Qiángshàng", "闪:shǎn"),
        correctAnswer = "墙上,的,指示灯,一直在,闪",
        audioToSpeak = "墙上的指示灯一直在闪。"
    ),
    Exercise(
        id = "u232_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天天气恶劣航班临时取消",
        targetPinyin = "Jīntiān tiānqì èliè hángbān línshí qǔxiāo",
        targetTranslation = "Cuaca hari ini buruk, penerbangan dibatalkan sementara.",
        sentenceWithBlank = "____ 天气 恶劣 航班 临时 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "取消:qǔxiāo", "临时:línshí", "航班:hángbān"),
        correctAnswer = "今天,取消",
        audioToSpeak = "今天天气恶劣航班临时取消。"
    ),
    Exercise(
        id = "u232_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "墙上的指示灯一直在闪",
        targetPinyin = "Qiángshàng de zhǐshìdēng yìzhízài shǎn",
        targetTranslation = "Lampu indikator di dinding terus berkedip.",
        sentenceWithBlank = "____ 的 指示灯 一直在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("墙上:Qiángshàng", "闪:shǎn", "的:de", "指示灯:zhǐshìdēng"),
        correctAnswer = "墙上,闪",
        audioToSpeak = "墙上的指示灯一直在闪。"
    ),
    Exercise(
        id = "u232_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恶劣",
        targetPinyin = "èliè",
        targetTranslation = "buruk / ekstrem",
        correctAnswer = "buruk / ekstrem",
        audioToSpeak = "恶劣",
        pictureOptions = listOf(
            PictureOption("u232_s6_p1_p1_1", "buruk / ekstrem", "", R.drawable.art_mod_wrong, true),
            PictureOption("u232_s6_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u232_s6_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u232_s6_p1_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u232_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闪",
        targetPinyin = "shǎn",
        targetTranslation = "berkedip",
        correctAnswer = "berkedip",
        audioToSpeak = "闪",
        pictureOptions = listOf(
            PictureOption("u232_s6_p1_p2_1", "berkedip", "", R.drawable.art_work_clipboard, true),
            PictureOption("u232_s6_p1_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u232_s6_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u232_s6_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u232_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "材质",
        targetPinyin = "cáizhì",
        targetTranslation = "bahan dan tekstur",
        correctAnswer = "bahan dan tekstur",
        audioToSpeak = "材质",
        pictureOptions = listOf(
            PictureOption("u232_s6_p1_q3_pc1_opt4", "bahan dan tekstur", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s6_p1_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u232_s6_p1_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u232_s6_p1_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u232_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原材料",
        targetPinyin = "yuáncáiliào",
        targetTranslation = "bahan mentah",
        correctAnswer = "bahan mentah",
        audioToSpeak = "原材料",
        pictureOptions = listOf(
            PictureOption("u232_s6_p1_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u232_s6_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u232_s6_p1_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u232_s6_p1_q3_pc2_opt2", "bahan mentah", "", R.drawable.art_work_materials, true)
        )
    ),
    Exercise(
        id = "u232_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u232_s6_p1_q3_1", "恶劣", "èliè", "buruk / ekstrem"),
            MatchPairItem("u232_s6_p1_q3_2", "闪", "shǎn", "berkedip"),
            MatchPairItem("u232_s6_p1_q3_3", "材质", "cáizhì", "bahan dan tekstur"),
            MatchPairItem("u232_s6_p1_q3_4", "原材料", "yuáncáiliào", "bahan mentah")
        )
    ),
    Exercise(
        id = "u232_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buruk / ekstrem",
        sentenceWithBlank = "恶劣 (________)",
        targetHanzi = "恶劣",
        targetPinyin = "èliè",
        correctAnswer = "elie",
        keyboardKeys = listOf("e", "l", "i", "a", "o", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "恶劣"
    ),
    Exercise(
        id = "u232_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkedip",
        sentenceWithBlank = "闪 (________)",
        targetHanzi = "闪",
        targetPinyin = "shǎn",
        correctAnswer = "shan",
        keyboardKeys = listOf("s", "h", "a", "n", "e", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "闪"
    ),
    Exercise(
        id = "u232_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 天气 恶劣 航班 临时 取消",
        targetPinyin = "Jīntiān tiānqì èliè hángbān línshí qǔxiāo",
        targetTranslation = "Cuaca hari ini buruk, penerbangan dibatalkan sementara.",
        options = listOf(
            "Cuaca hari ini buruk, penerbangan dibatalkan sementara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cuaca hari ini buruk, penerbangan dibatalkan sementara.",
        audioToSpeak = "今天天气恶劣航班临时取消。"
    ),
    Exercise(
        id = "u232_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "墙上 的 指示灯 一直在 闪",
        targetPinyin = "Qiángshàng de zhǐshìdēng yìzhízài shǎn",
        targetTranslation = "Lampu indikator di dinding terus berkedip.",
        options = listOf(
            "Lampu indikator di dinding terus berkedip.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lampu indikator di dinding terus berkedip.",
        audioToSpeak = "墙上的指示灯一直在闪。"
    ),
    Exercise(
        id = "u232_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天 天气 恶劣 航班 临时 取消",
        targetPinyin = "Jīntiān tiānqì èliè hángbān línshí qǔxiāo",
        targetTranslation = "Cuaca hari ini buruk, penerbangan dibatalkan sementara.",
        sentenceWithBlank = "Cuaca hari ini ________, penerbangan dibatalkan sementara.",
        options = listOf("bahan baku", "bahan dan tekstur", "buruk", "bahan mentah"),
        correctAnswer = "buruk",
        audioToSpeak = "今天天气恶劣航班临时取消。"
    ),
    Exercise(
        id = "u232_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca hari ini buruk, penerbangan dibatalkan sementara.",
        targetHanzi = "今天 天气 恶劣 航班 临时 取消",
        targetPinyin = "Jīntiān tiānqì èliè hángbān línshí qǔxiāo",
        wordChips = listOf("取消:qǔxiāo", "今天:Jīntiān", "临时:línshí", "航班:hángbān", "恶劣:èliè", "天气:tiānqì"),
        correctAnswer = "今天,天气,恶劣,航班,临时,取消",
        illustrationRes = 0,
        audioToSpeak = "今天天气恶劣航班临时取消。"
    ),
    Exercise(
        id = "u232_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Lampu indikator di dinding terus berkedip.",
        targetHanzi = "墙上 的 指示灯 一直在 闪",
        targetPinyin = "Qiángshàng de zhǐshìdēng yìzhízài shǎn",
        wordChips = listOf("的:de", "指示灯:zhǐshìdēng", "一直在:yìzhízài", "墙上:Qiángshàng", "闪:shǎn"),
        correctAnswer = "墙上,的,指示灯,一直在,闪",
        audioToSpeak = "墙上的指示灯一直在闪。"
    )
)

val bab232Stage6Part2Exercises = listOf(
    Exercise(
        id = "u232_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闪",
        targetPinyin = "shǎn",
        targetTranslation = "berkedip",
        correctAnswer = "berkedip",
        audioToSpeak = "闪",
        pictureOptions = listOf(
            PictureOption("u232_s6_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u232_s6_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u232_s6_p2_p1_1", "berkedip", "", R.drawable.art_edu_study, true),
            PictureOption("u232_s6_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u232_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "歪",
        targetPinyin = "wāi",
        targetTranslation = "miring / bengkok",
        correctAnswer = "miring / bengkok",
        audioToSpeak = "歪",
        pictureOptions = listOf(
            PictureOption("u232_s6_p2_p2_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u232_s6_p2_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u232_s6_p2_p2_4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u232_s6_p2_p2_1", "miring / bengkok", "", R.drawable.art_food_noodles, true)
        )
    ),
    Exercise(
        id = "u232_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "材质",
        targetPinyin = "cáizhì",
        targetTranslation = "bahan dan tekstur",
        correctAnswer = "bahan dan tekstur",
        audioToSpeak = "材质",
        pictureOptions = listOf(
            PictureOption("u232_s6_p2_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u232_s6_p2_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u232_s6_p2_q3_pc1_opt1", "bahan dan tekstur", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s6_p2_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u232_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原材料",
        targetPinyin = "yuáncáiliào",
        targetTranslation = "bahan mentah",
        correctAnswer = "bahan mentah",
        audioToSpeak = "原材料",
        pictureOptions = listOf(
            PictureOption("u232_s6_p2_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u232_s6_p2_q3_pc2_opt4", "bahan mentah", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s6_p2_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u232_s6_p2_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u232_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u232_s6_p2_q3_1", "闪", "shǎn", "berkedip"),
            MatchPairItem("u232_s6_p2_q3_2", "歪", "wāi", "miring / bengkok"),
            MatchPairItem("u232_s6_p2_q3_3", "材质", "cáizhì", "bahan dan tekstur"),
            MatchPairItem("u232_s6_p2_q3_4", "原材料", "yuáncáiliào", "bahan mentah")
        )
    ),
    Exercise(
        id = "u232_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkedip",
        sentenceWithBlank = "闪 (________)",
        targetHanzi = "闪",
        targetPinyin = "shǎn",
        correctAnswer = "shan",
        keyboardKeys = listOf("s", "h", "a", "n", "e", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "闪"
    ),
    Exercise(
        id = "u232_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "miring / bengkok",
        sentenceWithBlank = "歪 (________)",
        targetHanzi = "歪",
        targetPinyin = "wāi",
        correctAnswer = "wai",
        keyboardKeys = listOf("w", "a", "i", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "歪"
    ),
    Exercise(
        id = "u232_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这幅 画 挂歪 了 我 来 扶正",
        targetPinyin = "Zhèfú huà guàwāi le wǒ lái fúzhèng",
        targetTranslation = "Lukisan ini tergantung miring, biar saya luruskan.",
        options = listOf(
            "Lukisan ini tergantung miring, biar saya luruskan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lukisan ini tergantung miring, biar saya luruskan.",
        audioToSpeak = "这幅画挂歪了我来扶正。"
    ),
    Exercise(
        id = "u232_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夜空 中 突然 闪 过 一 道 亮光",
        targetPinyin = "Yèkōng zhōng tūrán shǎn guò yí dào liàngguāng",
        targetTranslation = "Di langit malam tiba-tiba berkelebat seberkas cahaya terang.",
        options = listOf(
            "Di langit malam tiba-tiba berkelebat seberkas cahaya terang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di langit malam tiba-tiba berkelebat seberkas cahaya terang.",
        audioToSpeak = "夜空中突然闪过一道亮光。"
    ),
    Exercise(
        id = "u232_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这幅 画 挂歪 了 我 来 扶正",
        targetPinyin = "Zhèfú huà guàwāi le wǒ lái fúzhèng",
        targetTranslation = "Lukisan ini tergantung miring, biar saya luruskan.",
        sentenceWithBlank = "Arti dari 「闪」 adalah ________.",
        options = listOf("bahan dan tekstur", "berkedip", "bahan baku", "bahan mentah"),
        correctAnswer = "berkedip",
        audioToSpeak = "这幅画挂歪了我来扶正。"
    ),
    Exercise(
        id = "u232_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lukisan ini tergantung miring, biar saya luruskan.",
        targetHanzi = "这幅 画 挂歪 了 我 来 扶正",
        targetPinyin = "Zhèfú huà guàwāi le wǒ lái fúzhèng",
        wordChips = listOf("我:wǒ", "画:huà", "扶正:fúzhèng", "挂歪:guàwāi", "来:lái", "这幅:Zhèfú", "了:le"),
        correctAnswer = "这幅,画,挂歪,了,我,来,扶正",
        illustrationRes = 0,
        audioToSpeak = "这幅画挂歪了我来扶正。"
    ),
    Exercise(
        id = "u232_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di langit malam tiba-tiba berkelebat seberkas cahaya terang.",
        targetHanzi = "夜空 中 突然 闪 过 一 道 亮光",
        targetPinyin = "Yèkōng zhōng tūrán shǎn guò yí dào liàngguāng",
        wordChips = listOf("中:zhōng", "道:dào", "突然:tūrán", "一:yí", "闪:shǎn", "过:guò", "夜空:Yèkōng", "亮光:liàngguāng"),
        correctAnswer = "夜空,中,突然,闪,过,一,道,亮光",
        audioToSpeak = "夜空中突然闪过一道亮光。"
    )
)
