package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 51 - Stage 2: Cemas, Takut Waswas & Takut
 * Kosakata: 着急 (zháojí), 害怕 (hàipà), 怕 (pà)
 */

val bab51Stage2Part1Exercises = listOf(
    Exercise(
        id = "u51_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别着急还有充足时间",
        targetPinyin = "Bié zháojí háiyǒu chōngzú shíjiān",
        targetTranslation = "Jangan panik, masih ada cukup waktu.",
        dialogueSpeakerText = "小狗胆子小怕打雷声",
        dialogueSpeakerPinyin = "Xiǎogǒu dǎnzi xiǎopà dǎléi shēng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("别:Bié", "还有:háiyǒu", "着急:zháojí", "时间:shíjiān", "充足:chōngzú"),
        correctAnswer = "别,着急,还有,充足,时间",
        audioToSpeak = "别着急还有充足时间。"
    ),
    Exercise(
        id = "u51_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小狗胆子小怕打雷声",
        targetPinyin = "Xiǎogǒu dǎnzi xiǎopà dǎléi shēng",
        targetTranslation = "Anjing kecil itu penakut, takut suara petir.",
        dialogueSpeakerText = "别着急还有充足时间",
        dialogueSpeakerPinyin = "Bié zháojí háiyǒu chōngzú shíjiān",
        dialogueBlankIsFirst = false,
        wordChips = listOf("打雷:dǎléi", "声:shēng", "小怕:xiǎopà", "胆子:dǎnzi", "小狗:Xiǎogǒu"),
        correctAnswer = "小狗,胆子,小怕,打雷,声",
        audioToSpeak = "小狗胆子小怕打雷声。"
    ),
    Exercise(
        id = "u51_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别着急还有充足时间",
        targetPinyin = "Bié zháojí háiyǒu chōngzú shíjiān",
        targetTranslation = "Jangan panik, masih ada cukup waktu.",
        sentenceWithBlank = "____ 着急 还有 充足 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "时间:shíjiān", "还有:háiyǒu", "着急:zháojí"),
        correctAnswer = "别,时间",
        audioToSpeak = "别着急还有充足时间。"
    ),
    Exercise(
        id = "u51_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小狗胆子小怕打雷声",
        targetPinyin = "Xiǎogǒu dǎnzi xiǎopà dǎléi shēng",
        targetTranslation = "Anjing kecil itu penakut, takut suara petir.",
        sentenceWithBlank = "____ 胆子 小怕 打雷 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小狗:Xiǎogǒu", "声:shēng", "打雷:dǎléi", "小怕:xiǎopà"),
        correctAnswer = "小狗,声",
        audioToSpeak = "小狗胆子小怕打雷声。"
    ),
    Exercise(
        id = "u51_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "着急",
        targetPinyin = "zháojí",
        targetTranslation = "cemas tergesa",
        correctAnswer = "cemas tergesa",
        audioToSpeak = "着急",
        pictureOptions = listOf(
            PictureOption("u51_s2_p1_p1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u51_s2_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u51_s2_p1_p1_1", "cemas tergesa", "", R.drawable.art_emotion_worry, true),
            PictureOption("u51_s2_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u51_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "害怕",
        targetPinyin = "hàipà",
        targetTranslation = "takut waswas",
        correctAnswer = "takut waswas",
        audioToSpeak = "害怕",
        pictureOptions = listOf(
            PictureOption("u51_s2_p1_p2_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u51_s2_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u51_s2_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u51_s2_p1_p2_1", "takut waswas", "", R.drawable.art_emotion_worry, true)
        )
    ),
    Exercise(
        id = "u51_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开心",
        targetPinyin = "kāixīn",
        targetTranslation = "gembira / bahagia",
        correctAnswer = "gembira / bahagia",
        audioToSpeak = "开心",
        pictureOptions = listOf(
            PictureOption("u51_s2_p1_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u51_s2_p1_q3_pc1_opt3", "gembira / bahagia", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u51_s2_p1_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u51_s2_p1_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u51_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难过",
        targetPinyin = "nánguò",
        targetTranslation = "sedih / duka",
        correctAnswer = "sedih / duka",
        audioToSpeak = "难过",
        pictureOptions = listOf(
            PictureOption("u51_s2_p1_q3_pc2_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u51_s2_p1_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u51_s2_p1_q3_pc2_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u51_s2_p1_q3_pc2_opt1", "sedih / duka", "", R.drawable.art_expr_sigh, true)
        )
    ),
    Exercise(
        id = "u51_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s2_p1_q3_1", "着急", "zháojí", "cemas tergesa"),
            MatchPairItem("u51_s2_p1_q3_2", "害怕", "hàipà", "takut waswas"),
            MatchPairItem("u51_s2_p1_q3_3", "开心", "kāixīn", "gembira / bahagia"),
            MatchPairItem("u51_s2_p1_q3_4", "难过", "nánguò", "sedih / duka")
        )
    ),
    Exercise(
        id = "u51_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cemas tergesa",
        sentenceWithBlank = "着急 (________)",
        targetHanzi = "着急",
        targetPinyin = "zháojí",
        correctAnswer = "zhaoji",
        keyboardKeys = listOf("z", "h", "a", "o", "j", "i", "e", "u", "b", "d", "g", "l"),
        audioToSpeak = "着急"
    ),
    Exercise(
        id = "u51_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "takut waswas",
        sentenceWithBlank = "害怕 (________)",
        targetHanzi = "害怕",
        targetPinyin = "hàipà",
        correctAnswer = "haipa",
        keyboardKeys = listOf("h", "a", "i", "p", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "害怕"
    ),
    Exercise(
        id = "u51_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 着急 还有 充足 时间",
        targetPinyin = "Bié zháojí háiyǒu chōngzú shíjiān",
        targetTranslation = "Jangan panik, masih ada cukup waktu.",
        options = listOf(
            "Jangan panik, masih ada cukup waktu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jangan panik, masih ada cukup waktu.",
        audioToSpeak = "别着急还有充足时间。"
    ),
    Exercise(
        id = "u51_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小狗 胆子 小怕 打雷 声",
        targetPinyin = "Xiǎogǒu dǎnzi xiǎopà dǎléi shēng",
        targetTranslation = "Anjing kecil itu penakut, takut suara petir.",
        options = listOf(
            "Anjing kecil itu penakut, takut suara petir.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anjing kecil itu penakut, takut suara petir.",
        audioToSpeak = "小狗胆子小怕打雷声。"
    ),
    Exercise(
        id = "u51_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "别 着急 还有 充足 时间",
        targetPinyin = "Bié zháojí háiyǒu chōngzú shíjiān",
        targetTranslation = "Jangan panik, masih ada cukup waktu.",
        sentenceWithBlank = "Arti dari 「着急」 adalah ________.",
        options = listOf("sedih", "marah", "cemas tergesa", "gembira"),
        correctAnswer = "cemas tergesa",
        audioToSpeak = "别着急还有充足时间。"
    ),
    Exercise(
        id = "u51_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan panik, masih ada cukup waktu.",
        targetHanzi = "别 着急 还有 充足 时间",
        targetPinyin = "Bié zháojí háiyǒu chōngzú shíjiān",
        wordChips = listOf("别:Bié", "还有:háiyǒu", "着急:zháojí", "时间:shíjiān", "充足:chōngzú"),
        correctAnswer = "别,着急,还有,充足,时间",
        illustrationRes = 0,
        audioToSpeak = "别着急还有充足时间。"
    ),
    Exercise(
        id = "u51_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Anjing kecil itu penakut, takut suara petir.",
        targetHanzi = "小狗 胆子 小怕 打雷 声",
        targetPinyin = "Xiǎogǒu dǎnzi xiǎopà dǎléi shēng",
        wordChips = listOf("打雷:dǎléi", "声:shēng", "小怕:xiǎopà", "胆子:dǎnzi", "小狗:Xiǎogǒu"),
        correctAnswer = "小狗,胆子,小怕,打雷,声",
        audioToSpeak = "小狗胆子小怕打雷声。"
    )
)

val bab51Stage2Part2Exercises = listOf(
    Exercise(
        id = "u51_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "害怕",
        targetPinyin = "hàipà",
        targetTranslation = "takut waswas",
        correctAnswer = "takut waswas",
        audioToSpeak = "害怕",
        pictureOptions = listOf(
            PictureOption("u51_s2_p2_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u51_s2_p2_p1_1", "takut waswas", "", R.drawable.art_emotion_worry, true),
            PictureOption("u51_s2_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u51_s2_p2_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u51_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怕",
        targetPinyin = "pà",
        targetTranslation = "takut pada",
        correctAnswer = "takut pada",
        audioToSpeak = "怕",
        pictureOptions = listOf(
            PictureOption("u51_s2_p2_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u51_s2_p2_p2_1", "takut pada", "", R.drawable.art_emotion_worry, true),
            PictureOption("u51_s2_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u51_s2_p2_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u51_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开心",
        targetPinyin = "kāixīn",
        targetTranslation = "gembira / bahagia",
        correctAnswer = "gembira / bahagia",
        audioToSpeak = "开心",
        pictureOptions = listOf(
            PictureOption("u51_s2_p2_q3_pc1_opt4", "gembira / bahagia", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u51_s2_p2_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u51_s2_p2_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u51_s2_p2_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u51_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难过",
        targetPinyin = "nánguò",
        targetTranslation = "sedih / duka",
        correctAnswer = "sedih / duka",
        audioToSpeak = "难过",
        pictureOptions = listOf(
            PictureOption("u51_s2_p2_q3_pc2_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u51_s2_p2_q3_pc2_opt4", "sedih / duka", "", R.drawable.art_expr_sigh, true),
            PictureOption("u51_s2_p2_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u51_s2_p2_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u51_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s2_p2_q3_1", "害怕", "hàipà", "takut waswas"),
            MatchPairItem("u51_s2_p2_q3_2", "怕", "pà", "takut pada"),
            MatchPairItem("u51_s2_p2_q3_3", "开心", "kāixīn", "gembira / bahagia"),
            MatchPairItem("u51_s2_p2_q3_4", "难过", "nánguò", "sedih / duka")
        )
    ),
    Exercise(
        id = "u51_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "takut waswas",
        sentenceWithBlank = "害怕 (________)",
        targetHanzi = "害怕",
        targetPinyin = "hàipà",
        correctAnswer = "haipa",
        keyboardKeys = listOf("h", "a", "i", "p", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "害怕"
    ),
    Exercise(
        id = "u51_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "takut pada",
        sentenceWithBlank = "怕 (________)",
        targetHanzi = "怕",
        targetPinyin = "pà",
        correctAnswer = "pa",
        keyboardKeys = listOf("p", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "怕"
    ),
    Exercise(
        id = "u51_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "第一次 上台演讲 难免有点 紧张害怕 讲完就 自信多了",
        targetPinyin = "Dìyīcì shàngtáiyǎnjiǎng nánmiǎnyǒudiǎn jǐnzhānghàipà jiǎngwánjiù zìxìnduōle",
        targetTranslation = "Pertama kali pidato di panggung wajar agak takut, setelah selesai langsung percaya diri.",
        options = listOf(
            "Pertama kali pidato di panggung wajar agak takut, setelah selesai langsung percaya diri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pertama kali pidato di panggung wajar agak takut, setelah selesai langsung percaya diri.",
        audioToSpeak = "第一次上台演讲难免有点紧张害怕讲完就自信多了。"
    ),
    Exercise(
        id = "u51_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "东西忘带 了也别 着急我们 现在回去 拿还 来得及",
        targetPinyin = "Dōngxiwàngdài leyěbié zháojíwǒmen xiànzàihuíqù náhái láidejí",
        targetTranslation = "Barang lupa dibawa juga jangan panik, kita kembali mengambil sekarang masih sempat.",
        options = listOf(
            "Barang lupa dibawa juga jangan panik, kita kembali mengambil sekarang masih sempat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Barang lupa dibawa juga jangan panik, kita kembali mengambil sekarang masih sempat.",
        audioToSpeak = "东西忘带了也别着急我们现在回去拿还来得及。"
    ),
    Exercise(
        id = "u51_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "第一次 上台演讲 难免有点 紧张害怕 讲完就 自信多了",
        targetPinyin = "Dìyīcì shàngtáiyǎnjiǎng nánmiǎnyǒudiǎn jǐnzhānghàipà jiǎngwánjiù zìxìnduōle",
        targetTranslation = "Pertama kali pidato di panggung wajar agak takut, setelah selesai langsung percaya diri.",
        sentenceWithBlank = "Arti dari 「害怕」 adalah ________.",
        options = listOf("gembira", "takut waswas", "sedih", "marah"),
        correctAnswer = "takut waswas",
        audioToSpeak = "第一次上台演讲难免有点紧张害怕讲完就自信多了。"
    ),
    Exercise(
        id = "u51_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertama kali pidato di panggung wajar agak takut, setelah selesai langsung percaya diri.",
        targetHanzi = "第一次 上台演讲 难免有点 紧张害怕 讲完就 自信多了",
        targetPinyin = "Dìyīcì shàngtáiyǎnjiǎng nánmiǎnyǒudiǎn jǐnzhānghàipà jiǎngwánjiù zìxìnduōle",
        wordChips = listOf("紧张害怕:jǐnzhānghàipà", "难免有点:nánmiǎnyǒudiǎn", "自信多了:zìxìnduōle", "讲完就:jiǎngwánjiù", "第一次:Dìyīcì", "上台演讲:shàngtáiyǎnjiǎng"),
        correctAnswer = "第一次,上台演讲,难免有点,紧张害怕,讲完就,自信多了",
        illustrationRes = 0,
        audioToSpeak = "第一次上台演讲难免有点紧张害怕讲完就自信多了。"
    ),
    Exercise(
        id = "u51_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Barang lupa dibawa juga jangan panik, kita kembali mengambil sekarang masih sempat.",
        targetHanzi = "东西忘带 了也别 着急我们 现在回去 拿还 来得及",
        targetPinyin = "Dōngxiwàngdài leyěbié zháojíwǒmen xiànzàihuíqù náhái láidejí",
        wordChips = listOf("现在回去:xiànzàihuíqù", "拿还:náhái", "着急我们:zháojíwǒmen", "东西忘带:Dōngxiwàngdài", "了也别:leyěbié", "来得及:láidejí"),
        correctAnswer = "东西忘带,了也别,着急我们,现在回去,拿还,来得及",
        audioToSpeak = "东西忘带了也别着急我们现在回去拿还来得及。"
    )
)
