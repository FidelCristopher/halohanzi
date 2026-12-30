package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 263 - Stage 5: Terpaksa, Bagaikan & Menempel
 * Kosakata: 被迫 (bèipò), 犹如 (yóurú), 粘贴 (zhāntiē)
 */

val bab263Stage5Part1Exercises = listOf(
    Exercise(
        id = "u263_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "由于大雾封路户外活动被迫临时取消",
        targetPinyin = "Yóuyú dàwù fēnglù hùwài huódòng bèipò línshí qǔxiāo",
        targetTranslation = "Akibat kabut tebal menutup jalan, acara luar ruangan terpaksa dibatalkan.",
        dialogueSpeakerText = "平静的湖面犹如一面巨大的镜子",
        dialogueSpeakerPinyin = "Píngjìng de húmiàn yóurú yímiàn jùdàde jìngzi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("临时:línshí", "户外:hùwài", "取消:qǔxiāo", "封路:fēnglù", "由于:Yóuyú", "活动:huódòng", "大雾:dàwù", "被迫:bèipò"),
        correctAnswer = "由于,大雾,封路,户外,活动,被迫,临时,取消",
        audioToSpeak = "由于大雾封路户外活动被迫临时取消。"
    ),
    Exercise(
        id = "u263_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "平静的湖面犹如一面巨大的镜子",
        targetPinyin = "Píngjìng de húmiàn yóurú yímiàn jùdàde jìngzi",
        targetTranslation = "Permukaan danau yang tenang bagaikan sebuah cermin raksasa.",
        dialogueSpeakerText = "由于大雾封路户外活动被迫临时取消",
        dialogueSpeakerPinyin = "Yóuyú dàwù fēnglù hùwài huódòng bèipò línshí qǔxiāo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "湖面:húmiàn", "犹如:yóurú", "平静:Píngjìng", "一面:yímiàn", "巨大的:jùdàde", "镜子:jìngzi"),
        correctAnswer = "平静,的,湖面,犹如,一面,巨大的,镜子",
        audioToSpeak = "平静的湖面犹如一面巨大的镜子。"
    ),
    Exercise(
        id = "u263_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "由于大雾封路户外活动被迫临时取消",
        targetPinyin = "Yóuyú dàwù fēnglù hùwài huódòng bèipò línshí qǔxiāo",
        targetTranslation = "Akibat kabut tebal menutup jalan, acara luar ruangan terpaksa dibatalkan.",
        sentenceWithBlank = "____ 大雾 封路 户外 活动 被迫 临时 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("由于:Yóuyú", "取消:qǔxiāo", "临时:línshí", "户外:hùwài"),
        correctAnswer = "由于,取消",
        audioToSpeak = "由于大雾封路户外活动被迫临时取消。"
    ),
    Exercise(
        id = "u263_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "平静的湖面犹如一面巨大的镜子",
        targetPinyin = "Píngjìng de húmiàn yóurú yímiàn jùdàde jìngzi",
        targetTranslation = "Permukaan danau yang tenang bagaikan sebuah cermin raksasa.",
        sentenceWithBlank = "____ 的 湖面 犹如 一面 巨大的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("平静:Píngjìng", "镜子:jìngzi", "的:de", "湖面:húmiàn"),
        correctAnswer = "平静,镜子",
        audioToSpeak = "平静的湖面犹如一面巨大的镜子。"
    ),
    Exercise(
        id = "u263_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "被迫",
        targetPinyin = "bèipò",
        targetTranslation = "terpaksa",
        correctAnswer = "terpaksa",
        audioToSpeak = "被迫",
        pictureOptions = listOf(
            PictureOption("u263_s5_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u263_s5_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u263_s5_p1_p1_1", "terpaksa", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u263_s5_p1_p1_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u263_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "犹如",
        targetPinyin = "yóurú",
        targetTranslation = "bagaikan / seperti",
        correctAnswer = "bagaikan / seperti",
        audioToSpeak = "犹如",
        pictureOptions = listOf(
            PictureOption("u263_s5_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u263_s5_p1_p2_1", "bagaikan / seperti", "", R.drawable.art_work_clipboard, true),
            PictureOption("u263_s5_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u263_s5_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u263_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古典",
        targetPinyin = "gǔdiǎn",
        targetTranslation = "klasik",
        correctAnswer = "klasik",
        audioToSpeak = "古典",
        pictureOptions = listOf(
            PictureOption("u263_s5_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u263_s5_p1_q3_pc1_opt4", "klasik", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u263_s5_p1_q3_pc1_opt2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u263_s5_p1_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u263_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宫",
        targetPinyin = "gōng",
        targetTranslation = "istana",
        correctAnswer = "istana",
        audioToSpeak = "宫",
        pictureOptions = listOf(
            PictureOption("u263_s5_p1_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u263_s5_p1_q3_pc2_opt3", "istana", "", R.drawable.art_person_king, true),
            PictureOption("u263_s5_p1_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u263_s5_p1_q3_pc2_opt1", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u263_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u263_s5_p1_q3_1", "被迫", "bèipò", "terpaksa"),
            MatchPairItem("u263_s5_p1_q3_2", "犹如", "yóurú", "bagaikan / seperti"),
            MatchPairItem("u263_s5_p1_q3_3", "古典", "gǔdiǎn", "klasik"),
            MatchPairItem("u263_s5_p1_q3_4", "宫", "gōng", "istana")
        )
    ),
    Exercise(
        id = "u263_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terpaksa",
        sentenceWithBlank = "被迫 (________)",
        targetHanzi = "被迫",
        targetPinyin = "bèipò",
        correctAnswer = "beipo",
        keyboardKeys = listOf("b", "e", "i", "p", "o", "a", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "被迫"
    ),
    Exercise(
        id = "u263_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagaikan / seperti",
        sentenceWithBlank = "犹如 (________)",
        targetHanzi = "犹如",
        targetPinyin = "yóurú",
        correctAnswer = "youru",
        keyboardKeys = listOf("y", "o", "u", "r", "a", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "犹如"
    ),
    Exercise(
        id = "u263_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "由于 大雾 封路 户外 活动 被迫 临时 取消",
        targetPinyin = "Yóuyú dàwù fēnglù hùwài huódòng bèipò línshí qǔxiāo",
        targetTranslation = "Akibat kabut tebal menutup jalan, acara luar ruangan terpaksa dibatalkan.",
        options = listOf(
            "Akibat kabut tebal menutup jalan, acara luar ruangan terpaksa dibatalkan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akibat kabut tebal menutup jalan, acara luar ruangan terpaksa dibatalkan.",
        audioToSpeak = "由于大雾封路户外活动被迫临时取消。"
    ),
    Exercise(
        id = "u263_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "平静 的 湖面 犹如 一面 巨大的 镜子",
        targetPinyin = "Píngjìng de húmiàn yóurú yímiàn jùdàde jìngzi",
        targetTranslation = "Permukaan danau yang tenang bagaikan sebuah cermin raksasa.",
        options = listOf(
            "Permukaan danau yang tenang bagaikan sebuah cermin raksasa.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permukaan danau yang tenang bagaikan sebuah cermin raksasa.",
        audioToSpeak = "平静的湖面犹如一面巨大的镜子。"
    ),
    Exercise(
        id = "u263_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "由于 大雾 封路 户外 活动 被迫 临时 取消",
        targetPinyin = "Yóuyú dàwù fēnglù hùwài huódòng bèipò línshí qǔxiāo",
        targetTranslation = "Akibat kabut tebal menutup jalan, acara luar ruangan terpaksa dibatalkan.",
        sentenceWithBlank = "Akibat kabut tebal menutup jalan, acara luar ruangan ________ dibatalkan.",
        options = listOf("istana", "terpaksa", "klasik", "warisan budaya"),
        correctAnswer = "terpaksa",
        audioToSpeak = "由于大雾封路户外活动被迫临时取消。"
    ),
    Exercise(
        id = "u263_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akibat kabut tebal menutup jalan, acara luar ruangan terpaksa dibatalkan.",
        targetHanzi = "由于 大雾 封路 户外 活动 被迫 临时 取消",
        targetPinyin = "Yóuyú dàwù fēnglù hùwài huódòng bèipò línshí qǔxiāo",
        wordChips = listOf("临时:línshí", "户外:hùwài", "取消:qǔxiāo", "封路:fēnglù", "由于:Yóuyú", "活动:huódòng", "大雾:dàwù", "被迫:bèipò"),
        correctAnswer = "由于,大雾,封路,户外,活动,被迫,临时,取消",
        illustrationRes = 0,
        audioToSpeak = "由于大雾封路户外活动被迫临时取消。"
    ),
    Exercise(
        id = "u263_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Permukaan danau yang tenang bagaikan sebuah cermin raksasa.",
        targetHanzi = "平静 的 湖面 犹如 一面 巨大的 镜子",
        targetPinyin = "Píngjìng de húmiàn yóurú yímiàn jùdàde jìngzi",
        wordChips = listOf("的:de", "湖面:húmiàn", "犹如:yóurú", "平静:Píngjìng", "一面:yímiàn", "巨大的:jùdàde", "镜子:jìngzi"),
        correctAnswer = "平静,的,湖面,犹如,一面,巨大的,镜子",
        audioToSpeak = "平静的湖面犹如一面巨大的镜子。"
    )
)

val bab263Stage5Part2Exercises = listOf(
    Exercise(
        id = "u263_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "犹如",
        targetPinyin = "yóurú",
        targetTranslation = "bagaikan / seperti",
        correctAnswer = "bagaikan / seperti",
        audioToSpeak = "犹如",
        pictureOptions = listOf(
            PictureOption("u263_s5_p2_p1_1", "bagaikan / seperti", "", R.drawable.art_edu_study, true),
            PictureOption("u263_s5_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u263_s5_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u263_s5_p2_p1_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u263_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "粘贴",
        targetPinyin = "zhāntiē",
        targetTranslation = "menempel / paste",
        correctAnswer = "menempel / paste",
        audioToSpeak = "粘贴",
        pictureOptions = listOf(
            PictureOption("u263_s5_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u263_s5_p2_p2_1", "menempel / paste", "", R.drawable.art_tour_travel, true),
            PictureOption("u263_s5_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u263_s5_p2_p2_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u263_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古典",
        targetPinyin = "gǔdiǎn",
        targetTranslation = "klasik",
        correctAnswer = "klasik",
        audioToSpeak = "古典",
        pictureOptions = listOf(
            PictureOption("u263_s5_p2_q3_pc1_opt2", "klasik", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u263_s5_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u263_s5_p2_q3_pc1_opt1", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u263_s5_p2_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u263_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宫",
        targetPinyin = "gōng",
        targetTranslation = "istana",
        correctAnswer = "istana",
        audioToSpeak = "宫",
        pictureOptions = listOf(
            PictureOption("u263_s5_p2_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u263_s5_p2_q3_pc2_opt3", "istana", "", R.drawable.art_person_king, true),
            PictureOption("u263_s5_p2_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u263_s5_p2_q3_pc2_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u263_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u263_s5_p2_q3_1", "犹如", "yóurú", "bagaikan / seperti"),
            MatchPairItem("u263_s5_p2_q3_2", "粘贴", "zhāntiē", "menempel / paste"),
            MatchPairItem("u263_s5_p2_q3_3", "古典", "gǔdiǎn", "klasik"),
            MatchPairItem("u263_s5_p2_q3_4", "宫", "gōng", "istana")
        )
    ),
    Exercise(
        id = "u263_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagaikan / seperti",
        sentenceWithBlank = "犹如 (________)",
        targetHanzi = "犹如",
        targetPinyin = "yóurú",
        correctAnswer = "youru",
        keyboardKeys = listOf("y", "o", "u", "r", "a", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "犹如"
    ),
    Exercise(
        id = "u263_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menempel / paste",
        sentenceWithBlank = "粘贴 (________)",
        targetHanzi = "粘贴",
        targetPinyin = "zhāntiē",
        correctAnswer = "zhantie",
        keyboardKeys = listOf("z", "h", "a", "n", "t", "i", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "粘贴"
    ),
    Exercise(
        id = "u263_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "把这段 文字 复制 后 粘贴 到 文档 里",
        targetPinyin = "Bǎzhèduàn wénzì fùzhì hòu zhāntiē dào wéndàng lǐ",
        targetTranslation = "Salin paragraf ini lalu tempelkan ke dalam dokumen.",
        options = listOf(
            "Salin paragraf ini lalu tempelkan ke dalam dokumen.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Salin paragraf ini lalu tempelkan ke dalam dokumen.",
        audioToSpeak = "把这段文字复制后粘贴到文档里。"
    ),
    Exercise(
        id = "u263_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春风 吹过 满山 桃花 犹如 粉色的 云霞",
        targetPinyin = "Chūnfēng chuīguò mǎnshān táohuā yóurú fěnsède yúnxiá",
        targetTranslation = "Angin semi bertiup, bunga persik di bukit bagaikan awan merah muda.",
        options = listOf(
            "Angin semi bertiup, bunga persik di bukit bagaikan awan merah muda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Angin semi bertiup, bunga persik di bukit bagaikan awan merah muda.",
        audioToSpeak = "春风吹过满山桃花犹如粉色的云霞。"
    ),
    Exercise(
        id = "u263_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "把这段 文字 复制 后 粘贴 到 文档 里",
        targetPinyin = "Bǎzhèduàn wénzì fùzhì hòu zhāntiē dào wéndàng lǐ",
        targetTranslation = "Salin paragraf ini lalu tempelkan ke dalam dokumen.",
        sentenceWithBlank = "Arti dari 「犹如」 adalah ________.",
        options = listOf("klasik", "bagaikan", "istana", "warisan budaya"),
        correctAnswer = "bagaikan",
        audioToSpeak = "把这段文字复制后粘贴到文档里。"
    ),
    Exercise(
        id = "u263_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Salin paragraf ini lalu tempelkan ke dalam dokumen.",
        targetHanzi = "把这段 文字 复制 后 粘贴 到 文档 里",
        targetPinyin = "Bǎzhèduàn wénzì fùzhì hòu zhāntiē dào wéndàng lǐ",
        wordChips = listOf("后:hòu", "到:dào", "粘贴:zhāntiē", "文字:wénzì", "把这段:Bǎzhèduàn", "复制:fùzhì", "文档:wéndàng", "里:lǐ"),
        correctAnswer = "把这段,文字,复制,后,粘贴,到,文档,里",
        illustrationRes = 0,
        audioToSpeak = "把这段文字复制后粘贴到文档里。"
    ),
    Exercise(
        id = "u263_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Angin semi bertiup, bunga persik di bukit bagaikan awan merah muda.",
        targetHanzi = "春风 吹过 满山 桃花 犹如 粉色的 云霞",
        targetPinyin = "Chūnfēng chuīguò mǎnshān táohuā yóurú fěnsède yúnxiá",
        wordChips = listOf("满山:mǎnshān", "云霞:yúnxiá", "桃花:táohuā", "吹过:chuīguò", "犹如:yóurú", "春风:Chūnfēng", "粉色的:fěnsède"),
        correctAnswer = "春风,吹过,满山,桃花,犹如,粉色的,云霞",
        audioToSpeak = "春风吹过满山桃花犹如粉色的云霞。"
    )
)
