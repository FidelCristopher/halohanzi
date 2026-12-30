package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 37 - Stage 6: Kota Administratif, Jalan Kota & Jalan Raya
 * Kosakata: 市 (shì), 街 (jiē), 马路 (mǎlù)
 */

val bab37Stage6Part1Exercises = listOf(
    Exercise(
        id = "u37_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末去商业街逛逛",
        targetPinyin = "Zhōumò qù shāngyè jiē guàngguang",
        targetTranslation = "Akhir pekan jalan-jalan ke jalan pertokoan.",
        dialogueSpeakerText = "过马路要看红绿灯",
        dialogueSpeakerPinyin = "Guò mǎlù yào kàn hónglǜdēng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("去:qù", "逛逛:guàngguang", "周末:Zhōumò", "街:jiē", "商业:shāngyè"),
        correctAnswer = "周末,去,商业,街,逛逛",
        audioToSpeak = "周末去商业街逛逛。"
    ),
    Exercise(
        id = "u37_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "过马路要看红绿灯",
        targetPinyin = "Guò mǎlù yào kàn hónglǜdēng",
        targetTranslation = "Menyeberang jalan raya harus lihat lampu lalu lintas.",
        dialogueSpeakerText = "周末去商业街逛逛",
        dialogueSpeakerPinyin = "Zhōumò qù shāngyè jiē guàngguang",
        dialogueBlankIsFirst = false,
        wordChips = listOf("要:yào", "马路:mǎlù", "过:Guò", "看:kàn", "红绿灯:hónglǜdēng"),
        correctAnswer = "过,马路,要,看,红绿灯",
        audioToSpeak = "过马路要看红绿灯。"
    ),
    Exercise(
        id = "u37_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末去商业街逛逛",
        targetPinyin = "Zhōumò qù shāngyè jiē guàngguang",
        targetTranslation = "Akhir pekan jalan-jalan ke jalan pertokoan.",
        sentenceWithBlank = "____ 去 商业 街 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "逛逛:guàngguang", "去:qù", "街:jiē"),
        correctAnswer = "周末,逛逛",
        audioToSpeak = "周末去商业街逛逛。"
    ),
    Exercise(
        id = "u37_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "过马路要看红绿灯",
        targetPinyin = "Guò mǎlù yào kàn hónglǜdēng",
        targetTranslation = "Menyeberang jalan raya harus lihat lampu lalu lintas.",
        sentenceWithBlank = "____ 马路 要 看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("过:Guò", "红绿灯:hónglǜdēng", "要:yào", "马路:mǎlù"),
        correctAnswer = "过,红绿灯",
        audioToSpeak = "过马路要看红绿灯。"
    ),
    Exercise(
        id = "u37_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "市",
        targetPinyin = "shì",
        targetTranslation = "kota administratif",
        correctAnswer = "kota administratif",
        audioToSpeak = "市",
        pictureOptions = listOf(
            PictureOption("u37_s6_p1_p1_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u37_s6_p1_p1_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u37_s6_p1_p1_2", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u37_s6_p1_p1_1", "kota administratif", "", R.drawable.art_city_plaza, true)
        )
    ),
    Exercise(
        id = "u37_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "街",
        targetPinyin = "jiē",
        targetTranslation = "jalan kota",
        correctAnswer = "jalan kota",
        audioToSpeak = "街",
        pictureOptions = listOf(
            PictureOption("u37_s6_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u37_s6_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u37_s6_p1_p2_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u37_s6_p1_p2_1", "jalan kota", "", R.drawable.art_city_plaza, true)
        )
    ),
    Exercise(
        id = "u37_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东",
        targetPinyin = "dōng",
        targetTranslation = "timur",
        correctAnswer = "timur",
        audioToSpeak = "东",
        pictureOptions = listOf(
            PictureOption("u37_s6_p1_q3_pc1_opt4", "timur", "", R.drawable.art_pos_right, true),
            PictureOption("u37_s6_p1_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u37_s6_p1_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u37_s6_p1_q3_pc1_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u37_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东方",
        targetPinyin = "dōngfāng",
        targetTranslation = "arah timur",
        correctAnswer = "arah timur",
        audioToSpeak = "东方",
        pictureOptions = listOf(
            PictureOption("u37_s6_p1_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u37_s6_p1_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u37_s6_p1_q3_pc2_opt3", "arah timur", "", R.drawable.art_gram_future, true),
            PictureOption("u37_s6_p1_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u37_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s6_p1_q3_1", "市", "shì", "kota administratif"),
            MatchPairItem("u37_s6_p1_q3_2", "街", "jiē", "jalan kota"),
            MatchPairItem("u37_s6_p1_q3_3", "东", "dōng", "timur"),
            MatchPairItem("u37_s6_p1_q3_4", "东方", "dōngfāng", "arah timur")
        )
    ),
    Exercise(
        id = "u37_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kota administratif",
        sentenceWithBlank = "市 (________)",
        targetHanzi = "市",
        targetPinyin = "shì",
        correctAnswer = "shi",
        keyboardKeys = listOf("s", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "市"
    ),
    Exercise(
        id = "u37_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jalan kota",
        sentenceWithBlank = "街 (________)",
        targetHanzi = "街",
        targetPinyin = "jiē",
        correctAnswer = "jie",
        keyboardKeys = listOf("j", "i", "e", "a", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "街"
    ),
    Exercise(
        id = "u37_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 去 商业 街 逛逛",
        targetPinyin = "Zhōumò qù shāngyè jiē guàngguang",
        targetTranslation = "Akhir pekan jalan-jalan ke jalan pertokoan.",
        options = listOf(
            "Akhir pekan jalan-jalan ke jalan pertokoan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan jalan-jalan ke jalan pertokoan.",
        audioToSpeak = "周末去商业街逛逛。"
    ),
    Exercise(
        id = "u37_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "过 马路 要 看 红绿灯",
        targetPinyin = "Guò mǎlù yào kàn hónglǜdēng",
        targetTranslation = "Menyeberang jalan raya harus lihat lampu lalu lintas.",
        options = listOf(
            "Menyeberang jalan raya harus lihat lampu lalu lintas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menyeberang jalan raya harus lihat lampu lalu lintas.",
        audioToSpeak = "过马路要看红绿灯。"
    ),
    Exercise(
        id = "u37_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 去 商业 街 逛逛",
        targetPinyin = "Zhōumò qù shāngyè jiē guàngguang",
        targetTranslation = "Akhir pekan jalan-jalan ke jalan pertokoan.",
        sentenceWithBlank = "Arti dari 「市」 adalah ________.",
        options = listOf("kota administratif", "barat", "timur", "arah timur"),
        correctAnswer = "kota administratif",
        audioToSpeak = "周末去商业街逛逛。"
    ),
    Exercise(
        id = "u37_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan jalan-jalan ke jalan pertokoan.",
        targetHanzi = "周末 去 商业 街 逛逛",
        targetPinyin = "Zhōumò qù shāngyè jiē guàngguang",
        wordChips = listOf("去:qù", "逛逛:guàngguang", "周末:Zhōumò", "街:jiē", "商业:shāngyè"),
        correctAnswer = "周末,去,商业,街,逛逛",
        illustrationRes = 0,
        audioToSpeak = "周末去商业街逛逛。"
    ),
    Exercise(
        id = "u37_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menyeberang jalan raya harus lihat lampu lalu lintas.",
        targetHanzi = "过 马路 要 看 红绿灯",
        targetPinyin = "Guò mǎlù yào kàn hónglǜdēng",
        wordChips = listOf("要:yào", "马路:mǎlù", "过:Guò", "看:kàn", "红绿灯:hónglǜdēng"),
        correctAnswer = "过,马路,要,看,红绿灯",
        audioToSpeak = "过马路要看红绿灯。"
    )
)

val bab37Stage6Part2Exercises = listOf(
    Exercise(
        id = "u37_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "街",
        targetPinyin = "jiē",
        targetTranslation = "jalan kota",
        correctAnswer = "jalan kota",
        audioToSpeak = "街",
        pictureOptions = listOf(
            PictureOption("u37_s6_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u37_s6_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u37_s6_p2_p1_4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u37_s6_p2_p1_1", "jalan kota", "", R.drawable.art_city_plaza, true)
        )
    ),
    Exercise(
        id = "u37_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "马路",
        targetPinyin = "mǎlù",
        targetTranslation = "jalan raya",
        correctAnswer = "jalan raya",
        audioToSpeak = "马路",
        pictureOptions = listOf(
            PictureOption("u37_s6_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u37_s6_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u37_s6_p2_p2_1", "jalan raya", "", R.drawable.art_city_plaza, true),
            PictureOption("u37_s6_p2_p2_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u37_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东",
        targetPinyin = "dōng",
        targetTranslation = "timur",
        correctAnswer = "timur",
        audioToSpeak = "东",
        pictureOptions = listOf(
            PictureOption("u37_s6_p2_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u37_s6_p2_q3_pc1_opt3", "timur", "", R.drawable.art_pos_right, true),
            PictureOption("u37_s6_p2_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u37_s6_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u37_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东方",
        targetPinyin = "dōngfāng",
        targetTranslation = "arah timur",
        correctAnswer = "arah timur",
        audioToSpeak = "东方",
        pictureOptions = listOf(
            PictureOption("u37_s6_p2_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u37_s6_p2_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u37_s6_p2_q3_pc2_opt4", "arah timur", "", R.drawable.art_gram_future, true),
            PictureOption("u37_s6_p2_q3_pc2_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u37_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s6_p2_q3_1", "街", "jiē", "jalan kota"),
            MatchPairItem("u37_s6_p2_q3_2", "马路", "mǎlù", "jalan raya"),
            MatchPairItem("u37_s6_p2_q3_3", "东", "dōng", "timur"),
            MatchPairItem("u37_s6_p2_q3_4", "东方", "dōngfāng", "arah timur")
        )
    ),
    Exercise(
        id = "u37_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jalan kota",
        sentenceWithBlank = "街 (________)",
        targetHanzi = "街",
        targetPinyin = "jiē",
        correctAnswer = "jie",
        keyboardKeys = listOf("j", "i", "e", "a", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "街"
    ),
    Exercise(
        id = "u37_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jalan raya",
        sentenceWithBlank = "马路 (________)",
        targetHanzi = "马路",
        targetPinyin = "mǎlù",
        correctAnswer = "malu",
        keyboardKeys = listOf("m", "a", "l", "u", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "马路"
    ),
    Exercise(
        id = "u37_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "市中心 新开 了一家 很有 特色的 书店",
        targetPinyin = "Shìzhōngxīn xīnkāi leyìjiā hěnyǒu tèsède shūdiàn",
        targetTranslation = "Di pusat kota baru buka sebuah toko buku yang sangat unik.",
        options = listOf(
            "Di pusat kota baru buka sebuah toko buku yang sangat unik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di pusat kota baru buka sebuah toko buku yang sangat unik.",
        audioToSpeak = "市中心新开了一家很有特色的书店。"
    ),
    Exercise(
        id = "u37_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "傍晚时分 这条老街 上飘 满了 小吃的 香味",
        targetPinyin = "Bàngwǎnshífēn zhètiáolǎojiē shàngpiāo mǎnle xiǎochīde xiāngwèi",
        targetTranslation = "Menjelang senja jalan tua ini dipenuhi aroma jajanan lezat.",
        options = listOf(
            "Menjelang senja jalan tua ini dipenuhi aroma jajanan lezat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menjelang senja jalan tua ini dipenuhi aroma jajanan lezat.",
        audioToSpeak = "傍晚时分这条老街上飘满了小吃的香味。"
    ),
    Exercise(
        id = "u37_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "市中心 新开 了一家 很有 特色的 书店",
        targetPinyin = "Shìzhōngxīn xīnkāi leyìjiā hěnyǒu tèsède shūdiàn",
        targetTranslation = "Di pusat kota baru buka sebuah toko buku yang sangat unik.",
        sentenceWithBlank = "Arti dari 「街」 adalah ________.",
        options = listOf("barat", "jalan kota", "arah timur", "timur"),
        correctAnswer = "jalan kota",
        audioToSpeak = "市中心新开了一家很有特色的书店。"
    ),
    Exercise(
        id = "u37_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di pusat kota baru buka sebuah toko buku yang sangat unik.",
        targetHanzi = "市中心 新开 了一家 很有 特色的 书店",
        targetPinyin = "Shìzhōngxīn xīnkāi leyìjiā hěnyǒu tèsède shūdiàn",
        wordChips = listOf("新开:xīnkāi", "很有:hěnyǒu", "了一家:leyìjiā", "市中心:Shìzhōngxīn", "特色的:tèsède", "书店:shūdiàn"),
        correctAnswer = "市中心,新开,了一家,很有,特色的,书店",
        illustrationRes = 0,
        audioToSpeak = "市中心新开了一家很有特色的书店。"
    ),
    Exercise(
        id = "u37_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menjelang senja jalan tua ini dipenuhi aroma jajanan lezat.",
        targetHanzi = "傍晚时分 这条老街 上飘 满了 小吃的 香味",
        targetPinyin = "Bàngwǎnshífēn zhètiáolǎojiē shàngpiāo mǎnle xiǎochīde xiāngwèi",
        wordChips = listOf("这条老街:zhètiáolǎojiē", "小吃的:xiǎochīde", "香味:xiāngwèi", "傍晚时分:Bàngwǎnshífēn", "满了:mǎnle", "上飘:shàngpiāo"),
        correctAnswer = "傍晚时分,这条老街,上飘,满了,小吃的,香味",
        audioToSpeak = "傍晚时分这条老街上飘满了小吃的香味。"
    )
)
