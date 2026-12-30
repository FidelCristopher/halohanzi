package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 33 - Stage 2: Pendek, Rok & Celana Pendek
 * Kosakata: 短 (duǎn), 裙子 (qúnzi), 短裤 (duǎnkù)
 */

val bab33Stage2Part1Exercises = listOf(
    Exercise(
        id = "u33_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这条裤子有点儿短",
        targetPinyin = "Zhètiáo kùzi yǒudiǎnr duǎn",
        targetTranslation = "Celana ini agak kependekan.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有点儿:yǒudiǎnr", "裤子:kùzi", "这条:Zhètiáo", "短:duǎn"),
        correctAnswer = "这条,裤子,有点儿,短",
        audioToSpeak = "这条裤子有点儿短。"
    ),
    Exercise(
        id = "u33_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "夏天穿短裤很凉快",
        targetPinyin = "Xiàtiān chuān duǎnkù hěn liángkuai",
        targetTranslation = "Musim panas memakai celana pendek sangat sejuk.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("夏天:Xiàtiān", "很:hěn", "短裤:duǎnkù", "凉快:liángkuai", "穿:chuān"),
        correctAnswer = "夏天,穿,短裤,很,凉快",
        audioToSpeak = "夏天穿短裤很凉快。"
    ),
    Exercise(
        id = "u33_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这条裤子有点儿短",
        targetPinyin = "Zhètiáo kùzi yǒudiǎnr duǎn",
        targetTranslation = "Celana ini agak kependekan.",
        sentenceWithBlank = "____ 裤子 有点儿 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这条:Zhètiáo", "短:duǎn", "有点儿:yǒudiǎnr", "裤子:kùzi"),
        correctAnswer = "这条,短",
        audioToSpeak = "这条裤子有点儿短。"
    ),
    Exercise(
        id = "u33_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "夏天穿短裤很凉快",
        targetPinyin = "Xiàtiān chuān duǎnkù hěn liángkuai",
        targetTranslation = "Musim panas memakai celana pendek sangat sejuk.",
        sentenceWithBlank = "____ 穿 短裤 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("夏天:Xiàtiān", "凉快:liángkuai", "很:hěn", "短裤:duǎnkù"),
        correctAnswer = "夏天,凉快",
        audioToSpeak = "夏天穿短裤很凉快。"
    ),
    Exercise(
        id = "u33_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "短",
        targetPinyin = "duǎn",
        targetTranslation = "pendek (ukuran/waktu)",
        correctAnswer = "pendek (ukuran/waktu)",
        audioToSpeak = "短",
        pictureOptions = listOf(
            PictureOption("u33_s2_p1_p1_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u33_s2_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u33_s2_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u33_s2_p1_p1_1", "pendek (ukuran/waktu)", "", R.drawable.art_body_height, true)
        )
    ),
    Exercise(
        id = "u33_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "裙子",
        targetPinyin = "qúnzi",
        targetTranslation = "rok / gaun",
        correctAnswer = "rok / gaun",
        audioToSpeak = "裙子",
        pictureOptions = listOf(
            PictureOption("u33_s2_p1_p2_1", "rok / gaun", "", R.drawable.art_cloth_skirt, true),
            PictureOption("u33_s2_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u33_s2_p1_p2_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u33_s2_p1_p2_2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u33_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衬衫",
        targetPinyin = "chènshān",
        targetTranslation = "kemeja",
        correctAnswer = "kemeja",
        audioToSpeak = "衬衫",
        pictureOptions = listOf(
            PictureOption("u33_s2_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u33_s2_p1_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u33_s2_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u33_s2_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, true)
        )
    ),
    Exercise(
        id = "u33_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大衣",
        targetPinyin = "dàyī",
        targetTranslation = "mantel panjang",
        correctAnswer = "mantel panjang",
        audioToSpeak = "大衣",
        pictureOptions = listOf(
            PictureOption("u33_s2_p1_q3_pc2_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u33_s2_p1_q3_pc2_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u33_s2_p1_q3_pc2_opt2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u33_s2_p1_q3_pc2_opt3", "mantel panjang", "", R.drawable.art_cloth_coat, true)
        )
    ),
    Exercise(
        id = "u33_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s2_p1_q3_1", "短", "duǎn", "pendek (ukuran/waktu)"),
            MatchPairItem("u33_s2_p1_q3_2", "裙子", "qúnzi", "rok / gaun"),
            MatchPairItem("u33_s2_p1_q3_3", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u33_s2_p1_q3_4", "大衣", "dàyī", "mantel panjang")
        )
    ),
    Exercise(
        id = "u33_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pendek (ukuran/waktu)",
        sentenceWithBlank = "短 (________)",
        targetHanzi = "短",
        targetPinyin = "duǎn",
        correctAnswer = "duan",
        keyboardKeys = listOf("d", "u", "a", "n", "e", "i", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "短"
    ),
    Exercise(
        id = "u33_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rok / gaun",
        sentenceWithBlank = "裙子 (________)",
        targetHanzi = "裙子",
        targetPinyin = "qúnzi",
        correctAnswer = "qunzi",
        keyboardKeys = listOf("q", "u", "n", "z", "i", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "裙子"
    ),
    Exercise(
        id = "u33_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这条 裤子 有点儿 短",
        targetPinyin = "Zhètiáo kùzi yǒudiǎnr duǎn",
        targetTranslation = "Celana ini agak kependekan.",
        options = listOf(
            "Celana ini agak kependekan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Celana ini agak kependekan.",
        audioToSpeak = "这条裤子有点儿短。"
    ),
    Exercise(
        id = "u33_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 穿 短裤 很 凉快",
        targetPinyin = "Xiàtiān chuān duǎnkù hěn liángkuai",
        targetTranslation = "Musim panas memakai celana pendek sangat sejuk.",
        options = listOf(
            "Musim panas memakai celana pendek sangat sejuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim panas memakai celana pendek sangat sejuk.",
        audioToSpeak = "夏天穿短裤很凉快。"
    ),
    Exercise(
        id = "u33_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这条 裤子 有点儿 短",
        targetPinyin = "Zhètiáo kùzi yǒudiǎnr duǎn",
        targetTranslation = "Celana ini agak kependekan.",
        sentenceWithBlank = "Celana ini agak ke________an.",
        options = listOf("kemeja", "pendek (ukuran", "mantel panjang", "baju atasan"),
        correctAnswer = "pendek (ukuran",
        audioToSpeak = "这条裤子有点儿短。"
    ),
    Exercise(
        id = "u33_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Celana ini agak kependekan.",
        targetHanzi = "这条 裤子 有点儿 短",
        targetPinyin = "Zhètiáo kùzi yǒudiǎnr duǎn",
        wordChips = listOf("有点儿:yǒudiǎnr", "裤子:kùzi", "这条:Zhètiáo", "短:duǎn"),
        correctAnswer = "这条,裤子,有点儿,短",
        illustrationRes = 0,
        audioToSpeak = "这条裤子有点儿短。"
    ),
    Exercise(
        id = "u33_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Musim panas memakai celana pendek sangat sejuk.",
        targetHanzi = "夏天 穿 短裤 很 凉快",
        targetPinyin = "Xiàtiān chuān duǎnkù hěn liángkuai",
        wordChips = listOf("夏天:Xiàtiān", "很:hěn", "短裤:duǎnkù", "凉快:liángkuai", "穿:chuān"),
        correctAnswer = "夏天,穿,短裤,很,凉快",
        audioToSpeak = "夏天穿短裤很凉快。"
    )
)

val bab33Stage2Part2Exercises = listOf(
    Exercise(
        id = "u33_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "裙子",
        targetPinyin = "qúnzi",
        targetTranslation = "rok / gaun",
        correctAnswer = "rok / gaun",
        audioToSpeak = "裙子",
        pictureOptions = listOf(
            PictureOption("u33_s2_p2_p1_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u33_s2_p2_p1_1", "rok / gaun", "", R.drawable.art_cloth_skirt, true),
            PictureOption("u33_s2_p2_p1_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u33_s2_p2_p1_2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u33_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "短裤",
        targetPinyin = "duǎnkù",
        targetTranslation = "celana pendek",
        correctAnswer = "celana pendek",
        audioToSpeak = "短裤",
        pictureOptions = listOf(
            PictureOption("u33_s2_p2_p2_1", "celana pendek", "", R.drawable.art_body_height, true),
            PictureOption("u33_s2_p2_p2_4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u33_s2_p2_p2_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u33_s2_p2_p2_3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u33_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衬衫",
        targetPinyin = "chènshān",
        targetTranslation = "kemeja",
        correctAnswer = "kemeja",
        audioToSpeak = "衬衫",
        pictureOptions = listOf(
            PictureOption("u33_s2_p2_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u33_s2_p2_q3_pc1_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u33_s2_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u33_s2_p2_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, true)
        )
    ),
    Exercise(
        id = "u33_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大衣",
        targetPinyin = "dàyī",
        targetTranslation = "mantel panjang",
        correctAnswer = "mantel panjang",
        audioToSpeak = "大衣",
        pictureOptions = listOf(
            PictureOption("u33_s2_p2_q3_pc2_opt3", "mantel panjang", "", R.drawable.art_cloth_coat, true),
            PictureOption("u33_s2_p2_q3_pc2_opt4", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u33_s2_p2_q3_pc2_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u33_s2_p2_q3_pc2_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u33_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s2_p2_q3_1", "裙子", "qúnzi", "rok / gaun"),
            MatchPairItem("u33_s2_p2_q3_2", "短裤", "duǎnkù", "celana pendek"),
            MatchPairItem("u33_s2_p2_q3_3", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u33_s2_p2_q3_4", "大衣", "dàyī", "mantel panjang")
        )
    ),
    Exercise(
        id = "u33_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rok / gaun",
        sentenceWithBlank = "裙子 (________)",
        targetHanzi = "裙子",
        targetPinyin = "qúnzi",
        correctAnswer = "qunzi",
        keyboardKeys = listOf("q", "u", "n", "z", "i", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "裙子"
    ),
    Exercise(
        id = "u33_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "celana pendek",
        sentenceWithBlank = "短裤 (________)",
        targetHanzi = "短裤",
        targetPinyin = "duǎnkù",
        correctAnswer = "duanku",
        keyboardKeys = listOf("d", "u", "a", "n", "k", "e", "i", "o", "b", "g", "h", "j"),
        audioToSpeak = "短裤"
    ),
    Exercise(
        id = "u33_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妹妹穿着 新买的 碎花 裙子 非常 开心",
        targetPinyin = "Mèimeichuānzhe xīnmǎide suìhuā qúnzi fēicháng kāixīn",
        targetTranslation = "Adik mengenakan rok bermotif bunga yang baru dibeli dengan gembira.",
        options = listOf(
            "Adik mengenakan rok bermotif bunga yang baru dibeli dengan gembira.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik mengenakan rok bermotif bunga yang baru dibeli dengan gembira.",
        audioToSpeak = "妹妹穿着新买的碎花裙子非常开心。"
    ),
    Exercise(
        id = "u33_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "去海边 旅游记得 带上 几条 舒适的 短裤",
        targetPinyin = "Qùhǎibiān lǚyóujìde dàishàng jǐtiáo shūshìde duǎnkù",
        targetTranslation = "Pergi wisata ke pantai ingat bawa beberapa celana pendek yang nyaman.",
        options = listOf(
            "Pergi wisata ke pantai ingat bawa beberapa celana pendek yang nyaman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pergi wisata ke pantai ingat bawa beberapa celana pendek yang nyaman.",
        audioToSpeak = "去海边旅游记得带上几条舒适的短裤。"
    ),
    Exercise(
        id = "u33_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妹妹穿着 新买的 碎花 裙子 非常 开心",
        targetPinyin = "Mèimeichuānzhe xīnmǎide suìhuā qúnzi fēicháng kāixīn",
        targetTranslation = "Adik mengenakan rok bermotif bunga yang baru dibeli dengan gembira.",
        sentenceWithBlank = "Adik mengenakan ________ bermotif bunga yang baru dibeli dengan gembira.",
        options = listOf("rok", "kemeja", "baju atasan", "mantel panjang"),
        correctAnswer = "rok",
        audioToSpeak = "妹妹穿着新买的碎花裙子非常开心。"
    ),
    Exercise(
        id = "u33_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik mengenakan rok bermotif bunga yang baru dibeli dengan gembira.",
        targetHanzi = "妹妹穿着 新买的 碎花 裙子 非常 开心",
        targetPinyin = "Mèimeichuānzhe xīnmǎide suìhuā qúnzi fēicháng kāixīn",
        wordChips = listOf("妹妹穿着:Mèimeichuānzhe", "新买的:xīnmǎide", "非常:fēicháng", "碎花:suìhuā", "开心:kāixīn", "裙子:qúnzi"),
        correctAnswer = "妹妹穿着,新买的,碎花,裙子,非常,开心",
        illustrationRes = 0,
        audioToSpeak = "妹妹穿着新买的碎花裙子非常开心。"
    ),
    Exercise(
        id = "u33_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pergi wisata ke pantai ingat bawa beberapa celana pendek yang nyaman.",
        targetHanzi = "去海边 旅游记得 带上 几条 舒适的 短裤",
        targetPinyin = "Qùhǎibiān lǚyóujìde dàishàng jǐtiáo shūshìde duǎnkù",
        wordChips = listOf("旅游记得:lǚyóujìde", "几条:jǐtiáo", "带上:dàishàng", "舒适的:shūshìde", "去海边:Qùhǎibiān", "短裤:duǎnkù"),
        correctAnswer = "去海边,旅游记得,带上,几条,舒适的,短裤",
        audioToSpeak = "去海边旅游记得带上几条舒适的短裤。"
    )
)
