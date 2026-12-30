package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 50 - Stage 6: Baru Saja, Baru Saja (Ganda) & Segera
 * Kosakata: 刚 (gāng), 刚刚 (gānggāng), 马上 (mǎshàng)
 */

val bab50Stage6Part1Exercises = listOf(
    Exercise(
        id = "u50_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我刚到办公室坐下",
        targetPinyin = "Wǒ gāng dào bàngōngshì zuòxià",
        targetTranslation = "Saya baru saja sampai kantor dan duduk.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("刚:gāng", "到:dào", "办公室:bàngōngshì", "坐下:zuòxià", "我:Wǒ"),
        correctAnswer = "我,刚,到,办公室,坐下",
        audioToSpeak = "我刚到办公室坐下。"
    ),
    Exercise(
        id = "u50_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请稍等我马上就到",
        targetPinyin = "Qǐng shāoděng wǒ mǎshàng jiùdào",
        targetTranslation = "Tolong tunggu sebentar, saya segera tiba.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("稍等:shāoděng", "请:Qǐng", "就到:jiùdào", "我:wǒ", "马上:mǎshàng"),
        correctAnswer = "请,稍等,我,马上,就到",
        audioToSpeak = "请稍等我马上就到。"
    ),
    Exercise(
        id = "u50_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我刚到办公室坐下",
        targetPinyin = "Wǒ gāng dào bàngōngshì zuòxià",
        targetTranslation = "Saya baru saja sampai kantor dan duduk.",
        sentenceWithBlank = "____ 刚 到 办公室 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "坐下:zuòxià", "刚:gāng", "到:dào"),
        correctAnswer = "我,坐下",
        audioToSpeak = "我刚到办公室坐下。"
    ),
    Exercise(
        id = "u50_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请稍等我马上就到",
        targetPinyin = "Qǐng shāoděng wǒ mǎshàng jiùdào",
        targetTranslation = "Tolong tunggu sebentar, saya segera tiba.",
        sentenceWithBlank = "____ 稍等 我 马上 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "就到:jiùdào", "稍等:shāoděng", "我:wǒ"),
        correctAnswer = "请,就到",
        audioToSpeak = "请稍等我马上就到。"
    ),
    Exercise(
        id = "u50_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刚",
        targetPinyin = "gāng",
        targetTranslation = "baru saja",
        correctAnswer = "baru saja",
        audioToSpeak = "刚",
        pictureOptions = listOf(
            PictureOption("u50_s6_p1_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u50_s6_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u50_s6_p1_p1_1", "baru saja", "", R.drawable.art_work_clipboard, true),
            PictureOption("u50_s6_p1_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u50_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刚刚",
        targetPinyin = "gānggāng",
        targetTranslation = "baru saja",
        correctAnswer = "baru saja",
        audioToSpeak = "刚刚",
        pictureOptions = listOf(
            PictureOption("u50_s6_p1_p2_1", "baru saja", "", R.drawable.art_edu_study, true),
            PictureOption("u50_s6_p1_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u50_s6_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u50_s6_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u50_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以前",
        targetPinyin = "yǐqián",
        targetTranslation = "dahulu / sebelum",
        correctAnswer = "dahulu / sebelum",
        audioToSpeak = "以前",
        pictureOptions = listOf(
            PictureOption("u50_s6_p1_q3_pc1_opt2", "dahulu / sebelum", "", R.drawable.art_pos_front, true),
            PictureOption("u50_s6_p1_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u50_s6_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u50_s6_p1_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u50_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以后",
        targetPinyin = "yǐhòu",
        targetTranslation = "setelah / kelak",
        correctAnswer = "setelah / kelak",
        audioToSpeak = "以后",
        pictureOptions = listOf(
            PictureOption("u50_s6_p1_q3_pc2_opt4", "setelah / kelak", "", R.drawable.art_pos_back, true),
            PictureOption("u50_s6_p1_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u50_s6_p1_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u50_s6_p1_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u50_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s6_p1_q3_1", "刚", "gāng", "baru saja"),
            MatchPairItem("u50_s6_p1_q3_2", "刚刚", "gānggāng", "baru saja"),
            MatchPairItem("u50_s6_p1_q3_3", "以前", "yǐqián", "dahulu / sebelum"),
            MatchPairItem("u50_s6_p1_q3_4", "以后", "yǐhòu", "setelah / kelak")
        )
    ),
    Exercise(
        id = "u50_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baru saja",
        sentenceWithBlank = "刚 (________)",
        targetHanzi = "刚",
        targetPinyin = "gāng",
        correctAnswer = "gang",
        keyboardKeys = listOf("g", "a", "n", "e", "i", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "刚"
    ),
    Exercise(
        id = "u50_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baru saja",
        sentenceWithBlank = "刚刚 (________)",
        targetHanzi = "刚刚",
        targetPinyin = "gānggāng",
        correctAnswer = "ganggang",
        keyboardKeys = listOf("g", "a", "n", "e", "i", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "刚刚"
    ),
    Exercise(
        id = "u50_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 刚 到 办公室 坐下",
        targetPinyin = "Wǒ gāng dào bàngōngshì zuòxià",
        targetTranslation = "Saya baru saja sampai kantor dan duduk.",
        options = listOf(
            "Saya baru saja sampai kantor dan duduk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya baru saja sampai kantor dan duduk.",
        audioToSpeak = "我刚到办公室坐下。"
    ),
    Exercise(
        id = "u50_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 稍等 我 马上 就到",
        targetPinyin = "Qǐng shāoděng wǒ mǎshàng jiùdào",
        targetTranslation = "Tolong tunggu sebentar, saya segera tiba.",
        options = listOf(
            "Tolong tunggu sebentar, saya segera tiba.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong tunggu sebentar, saya segera tiba.",
        audioToSpeak = "请稍等我马上就到。"
    ),
    Exercise(
        id = "u50_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 刚 到 办公室 坐下",
        targetPinyin = "Wǒ gāng dào bàngōngshì zuòxià",
        targetTranslation = "Saya baru saja sampai kantor dan duduk.",
        sentenceWithBlank = "Saya ________ sampai kantor dan duduk.",
        options = listOf("baru saja", "kemudian", "setelah", "dahulu"),
        correctAnswer = "baru saja",
        audioToSpeak = "我刚到办公室坐下。"
    ),
    Exercise(
        id = "u50_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya baru saja sampai kantor dan duduk.",
        targetHanzi = "我 刚 到 办公室 坐下",
        targetPinyin = "Wǒ gāng dào bàngōngshì zuòxià",
        wordChips = listOf("刚:gāng", "到:dào", "办公室:bàngōngshì", "坐下:zuòxià", "我:Wǒ"),
        correctAnswer = "我,刚,到,办公室,坐下",
        illustrationRes = 0,
        audioToSpeak = "我刚到办公室坐下。"
    ),
    Exercise(
        id = "u50_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong tunggu sebentar, saya segera tiba.",
        targetHanzi = "请 稍等 我 马上 就到",
        targetPinyin = "Qǐng shāoděng wǒ mǎshàng jiùdào",
        wordChips = listOf("稍等:shāoděng", "请:Qǐng", "就到:jiùdào", "我:wǒ", "马上:mǎshàng"),
        correctAnswer = "请,稍等,我,马上,就到",
        audioToSpeak = "请稍等我马上就到。"
    )
)

val bab50Stage6Part2Exercises = listOf(
    Exercise(
        id = "u50_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "刚刚",
        targetPinyin = "gānggāng",
        targetTranslation = "baru saja",
        correctAnswer = "baru saja",
        audioToSpeak = "刚刚",
        pictureOptions = listOf(
            PictureOption("u50_s6_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u50_s6_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u50_s6_p2_p1_1", "baru saja", "", R.drawable.art_tour_travel, true),
            PictureOption("u50_s6_p2_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u50_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "马上",
        targetPinyin = "mǎshàng",
        targetTranslation = "segera / sebentar lagi",
        correctAnswer = "segera / sebentar lagi",
        audioToSpeak = "马上",
        pictureOptions = listOf(
            PictureOption("u50_s6_p2_p2_1", "segera / sebentar lagi", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u50_s6_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u50_s6_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u50_s6_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u50_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以前",
        targetPinyin = "yǐqián",
        targetTranslation = "dahulu / sebelum",
        correctAnswer = "dahulu / sebelum",
        audioToSpeak = "以前",
        pictureOptions = listOf(
            PictureOption("u50_s6_p2_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u50_s6_p2_q3_pc1_opt1", "dahulu / sebelum", "", R.drawable.art_pos_front, true),
            PictureOption("u50_s6_p2_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u50_s6_p2_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u50_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以后",
        targetPinyin = "yǐhòu",
        targetTranslation = "setelah / kelak",
        correctAnswer = "setelah / kelak",
        audioToSpeak = "以后",
        pictureOptions = listOf(
            PictureOption("u50_s6_p2_q3_pc2_opt3", "setelah / kelak", "", R.drawable.art_pos_back, true),
            PictureOption("u50_s6_p2_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u50_s6_p2_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u50_s6_p2_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u50_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s6_p2_q3_1", "刚刚", "gānggāng", "baru saja"),
            MatchPairItem("u50_s6_p2_q3_2", "马上", "mǎshàng", "segera / sebentar lagi"),
            MatchPairItem("u50_s6_p2_q3_3", "以前", "yǐqián", "dahulu / sebelum"),
            MatchPairItem("u50_s6_p2_q3_4", "以后", "yǐhòu", "setelah / kelak")
        )
    ),
    Exercise(
        id = "u50_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baru saja",
        sentenceWithBlank = "刚刚 (________)",
        targetHanzi = "刚刚",
        targetPinyin = "gānggāng",
        correctAnswer = "ganggang",
        keyboardKeys = listOf("g", "a", "n", "e", "i", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "刚刚"
    ),
    Exercise(
        id = "u50_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "segera / sebentar lagi",
        sentenceWithBlank = "马上 (________)",
        targetHanzi = "马上",
        targetPinyin = "mǎshàng",
        correctAnswer = "mashang",
        keyboardKeys = listOf("m", "a", "s", "h", "n", "g", "e", "i", "o", "u", "b", "d"),
        audioToSpeak = "马上"
    ),
    Exercise(
        id = "u50_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨刚刚 停地面 还有点湿骑 自行车 时要注意 安全",
        targetPinyin = "Yǔgānggāng tíngdìmiàn háiyǒudiǎnshīqí zìxíngchē shíyàozhùyì ānquán",
        targetTranslation = "Hujan baru saja reda dan jalan masih agak basah, hati-hati saat bersepeda.",
        options = listOf(
            "Hujan baru saja reda dan jalan masih agak basah, hati-hati saat bersepeda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hujan baru saja reda dan jalan masih agak basah, hati-hati saat bersepeda.",
        audioToSpeak = "雨刚刚停地面还有点湿骑自行车时要注意安全。"
    ),
    Exercise(
        id = "u50_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "电影马上 就要 开场了 咱们快去 检票口 排队吧",
        targetPinyin = "Diànyǐngmǎshàng jiùyào kāichǎngle zánmenkuàiqù jiǎnpiàokǒu páiduìba",
        targetTranslation = "Film sebentar lagi dimulai, yuk cepat antre di pintu pemeriksaan tiket.",
        options = listOf(
            "Film sebentar lagi dimulai, yuk cepat antre di pintu pemeriksaan tiket.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Film sebentar lagi dimulai, yuk cepat antre di pintu pemeriksaan tiket.",
        audioToSpeak = "电影马上就要开场了咱们快去检票口排队吧。"
    ),
    Exercise(
        id = "u50_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "雨刚刚 停地面 还有点湿骑 自行车 时要注意 安全",
        targetPinyin = "Yǔgānggāng tíngdìmiàn háiyǒudiǎnshīqí zìxíngchē shíyàozhùyì ānquán",
        targetTranslation = "Hujan baru saja reda dan jalan masih agak basah, hati-hati saat bersepeda.",
        sentenceWithBlank = "Hujan ________ reda dan jalan masih agak basah, hati-hati saat bersepeda.",
        options = listOf("setelah", "baru saja", "kemudian", "dahulu"),
        correctAnswer = "baru saja",
        audioToSpeak = "雨刚刚停地面还有点湿骑自行车时要注意安全。"
    ),
    Exercise(
        id = "u50_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hujan baru saja reda dan jalan masih agak basah, hati-hati saat bersepeda.",
        targetHanzi = "雨刚刚 停地面 还有点湿骑 自行车 时要注意 安全",
        targetPinyin = "Yǔgānggāng tíngdìmiàn háiyǒudiǎnshīqí zìxíngchē shíyàozhùyì ānquán",
        wordChips = listOf("还有点湿骑:háiyǒudiǎnshīqí", "停地面:tíngdìmiàn", "安全:ānquán", "自行车:zìxíngchē", "雨刚刚:Yǔgānggāng", "时要注意:shíyàozhùyì"),
        correctAnswer = "雨刚刚,停地面,还有点湿骑,自行车,时要注意,安全",
        illustrationRes = 0,
        audioToSpeak = "雨刚刚停地面还有点湿骑自行车时要注意安全。"
    ),
    Exercise(
        id = "u50_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Film sebentar lagi dimulai, yuk cepat antre di pintu pemeriksaan tiket.",
        targetHanzi = "电影马上 就要 开场了 咱们快去 检票口 排队吧",
        targetPinyin = "Diànyǐngmǎshàng jiùyào kāichǎngle zánmenkuàiqù jiǎnpiàokǒu páiduìba",
        wordChips = listOf("开场了:kāichǎngle", "电影马上:Diànyǐngmǎshàng", "检票口:jiǎnpiàokǒu", "咱们快去:zánmenkuàiqù", "排队吧:páiduìba", "就要:jiùyào"),
        correctAnswer = "电影马上,就要,开场了,咱们快去,检票口,排队吧",
        audioToSpeak = "电影马上就要开场了咱们快去检票口排队吧。"
    )
)
