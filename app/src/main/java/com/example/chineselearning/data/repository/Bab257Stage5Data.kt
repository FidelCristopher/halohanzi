package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 257 - Stage 5: Memberi Makna, Transisi & Signifikan
 * Kosakata: 赋予 (fùyǔ), 过渡 (guòdù), 显著 (xiǎnzhù)
 */

val bab257Stage5Part1Exercises = listOf(
    Exercise(
        id = "u257_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "设计师为这座老建筑赋予了新的生命",
        targetPinyin = "Shèjìshī wèi zhèzuò lǎojiànzhù fùyǔ le xīnde shēngmìng",
        targetTranslation = "Desainer memberikan kehidupan baru bagi bangunan tua ini.",
        dialogueSpeakerText = "从校园到职场需要一个适应过渡期",
        dialogueSpeakerPinyin = "Cóngxiàoyuán dào zhíchǎng xūyào yígè shìyìng guòdù qī",
        dialogueBlankIsFirst = true,
        wordChips = listOf("老建筑:lǎojiànzhù", "了:le", "赋予:fùyǔ", "为:wèi", "新的:xīnde", "设计师:Shèjìshī", "生命:shēngmìng", "这座:zhèzuò"),
        correctAnswer = "设计师,为,这座,老建筑,赋予,了,新的,生命",
        audioToSpeak = "设计师为这座老建筑赋予了新的生命。"
    ),
    Exercise(
        id = "u257_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "从校园到职场需要一个适应过渡期",
        targetPinyin = "Cóngxiàoyuán dào zhíchǎng xūyào yígè shìyìng guòdù qī",
        targetTranslation = "Dari kampus ke dunia kerja membutuhkan masa transisi adaptasi.",
        dialogueSpeakerText = "设计师为这座老建筑赋予了新的生命",
        dialogueSpeakerPinyin = "Shèjìshī wèi zhèzuò lǎojiànzhù fùyǔ le xīnde shēngmìng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("职场:zhíchǎng", "适应:shìyìng", "到:dào", "过渡:guòdù", "从校园:Cóngxiàoyuán", "一个:yígè", "期:qī", "需要:xūyào"),
        correctAnswer = "从校园,到,职场,需要,一个,适应,过渡,期",
        audioToSpeak = "从校园到职场需要一个适应过渡期。"
    ),
    Exercise(
        id = "u257_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "设计师为这座老建筑赋予了新的生命",
        targetPinyin = "Shèjìshī wèi zhèzuò lǎojiànzhù fùyǔ le xīnde shēngmìng",
        targetTranslation = "Desainer memberikan kehidupan baru bagi bangunan tua ini.",
        sentenceWithBlank = "____ 为 这座 老建筑 赋予 了 新的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("设计师:Shèjìshī", "生命:shēngmìng", "老建筑:lǎojiànzhù", "了:le"),
        correctAnswer = "设计师,生命",
        audioToSpeak = "设计师为这座老建筑赋予了新的生命。"
    ),
    Exercise(
        id = "u257_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "从校园到职场需要一个适应过渡期",
        targetPinyin = "Cóngxiàoyuán dào zhíchǎng xūyào yígè shìyìng guòdù qī",
        targetTranslation = "Dari kampus ke dunia kerja membutuhkan masa transisi adaptasi.",
        sentenceWithBlank = "____ 到 职场 需要 一个 适应 过渡 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("从校园:Cóngxiàoyuán", "期:qī", "职场:zhíchǎng", "适应:shìyìng"),
        correctAnswer = "从校园,期",
        audioToSpeak = "从校园到职场需要一个适应过渡期。"
    ),
    Exercise(
        id = "u257_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赋予",
        targetPinyin = "fùyǔ",
        targetTranslation = "memberikan makna/peran",
        correctAnswer = "memberikan makna/peran",
        audioToSpeak = "赋予",
        pictureOptions = listOf(
            PictureOption("u257_s5_p1_p1_1", "memberikan makna/peran", "", R.drawable.art_etq_gift, true),
            PictureOption("u257_s5_p1_p1_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u257_s5_p1_p1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u257_s5_p1_p1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u257_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过渡",
        targetPinyin = "guòdù",
        targetTranslation = "transisi / peralihan",
        correctAnswer = "transisi / peralihan",
        audioToSpeak = "过渡",
        pictureOptions = listOf(
            PictureOption("u257_s5_p1_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u257_s5_p1_p2_1", "transisi / peralihan", "", R.drawable.art_trans_go, true),
            PictureOption("u257_s5_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u257_s5_p1_p2_2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u257_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗词",
        targetPinyin = "shīcí",
        targetTranslation = "puisi klasik",
        correctAnswer = "puisi klasik",
        audioToSpeak = "诗词",
        pictureOptions = listOf(
            PictureOption("u257_s5_p1_q3_pc1_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u257_s5_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u257_s5_p1_q3_pc1_opt2", "puisi klasik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s5_p1_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u257_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗歌",
        targetPinyin = "shīgē",
        targetTranslation = "puisi / sajak",
        correctAnswer = "puisi / sajak",
        audioToSpeak = "诗歌",
        pictureOptions = listOf(
            PictureOption("u257_s5_p1_q3_pc2_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u257_s5_p1_q3_pc2_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u257_s5_p1_q3_pc2_opt1", "puisi / sajak", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s5_p1_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u257_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u257_s5_p1_q3_1", "赋予", "fùyǔ", "memberikan makna/peran"),
            MatchPairItem("u257_s5_p1_q3_2", "过渡", "guòdù", "transisi / peralihan"),
            MatchPairItem("u257_s5_p1_q3_3", "诗词", "shīcí", "puisi klasik"),
            MatchPairItem("u257_s5_p1_q3_4", "诗歌", "shīgē", "puisi / sajak")
        )
    ),
    Exercise(
        id = "u257_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memberikan makna/peran",
        sentenceWithBlank = "赋予 (________)",
        targetHanzi = "赋予",
        targetPinyin = "fùyǔ",
        correctAnswer = "fuyu",
        keyboardKeys = listOf("f", "u", "y", "a", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "赋予"
    ),
    Exercise(
        id = "u257_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "transisi / peralihan",
        sentenceWithBlank = "过渡 (________)",
        targetHanzi = "过渡",
        targetPinyin = "guòdù",
        correctAnswer = "guodu",
        keyboardKeys = listOf("g", "u", "o", "d", "a", "e", "i", "b", "h", "j", "l", "m"),
        audioToSpeak = "过渡"
    ),
    Exercise(
        id = "u257_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "设计师 为 这座 老建筑 赋予 了 新的 生命",
        targetPinyin = "Shèjìshī wèi zhèzuò lǎojiànzhù fùyǔ le xīnde shēngmìng",
        targetTranslation = "Desainer memberikan kehidupan baru bagi bangunan tua ini.",
        options = listOf(
            "Desainer memberikan kehidupan baru bagi bangunan tua ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Desainer memberikan kehidupan baru bagi bangunan tua ini.",
        audioToSpeak = "设计师为这座老建筑赋予了新的生命。"
    ),
    Exercise(
        id = "u257_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从校园 到 职场 需要 一个 适应 过渡 期",
        targetPinyin = "Cóngxiàoyuán dào zhíchǎng xūyào yígè shìyìng guòdù qī",
        targetTranslation = "Dari kampus ke dunia kerja membutuhkan masa transisi adaptasi.",
        options = listOf(
            "Dari kampus ke dunia kerja membutuhkan masa transisi adaptasi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dari kampus ke dunia kerja membutuhkan masa transisi adaptasi.",
        audioToSpeak = "从校园到职场需要一个适应过渡期。"
    ),
    Exercise(
        id = "u257_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "设计师 为 这座 老建筑 赋予 了 新的 生命",
        targetPinyin = "Shèjìshī wèi zhèzuò lǎojiànzhù fùyǔ le xīnde shēngmìng",
        targetTranslation = "Desainer memberikan kehidupan baru bagi bangunan tua ini.",
        sentenceWithBlank = "Arti dari 「赋予」 adalah ________.",
        options = listOf("prosa", "puisi klasik", "puisi", "memberikan makna"),
        correctAnswer = "memberikan makna",
        audioToSpeak = "设计师为这座老建筑赋予了新的生命。"
    ),
    Exercise(
        id = "u257_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Desainer memberikan kehidupan baru bagi bangunan tua ini.",
        targetHanzi = "设计师 为 这座 老建筑 赋予 了 新的 生命",
        targetPinyin = "Shèjìshī wèi zhèzuò lǎojiànzhù fùyǔ le xīnde shēngmìng",
        wordChips = listOf("老建筑:lǎojiànzhù", "了:le", "赋予:fùyǔ", "为:wèi", "新的:xīnde", "设计师:Shèjìshī", "生命:shēngmìng", "这座:zhèzuò"),
        correctAnswer = "设计师,为,这座,老建筑,赋予,了,新的,生命",
        illustrationRes = 0,
        audioToSpeak = "设计师为这座老建筑赋予了新的生命。"
    ),
    Exercise(
        id = "u257_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dari kampus ke dunia kerja membutuhkan masa transisi adaptasi.",
        targetHanzi = "从校园 到 职场 需要 一个 适应 过渡 期",
        targetPinyin = "Cóngxiàoyuán dào zhíchǎng xūyào yígè shìyìng guòdù qī",
        wordChips = listOf("职场:zhíchǎng", "适应:shìyìng", "到:dào", "过渡:guòdù", "从校园:Cóngxiàoyuán", "一个:yígè", "期:qī", "需要:xūyào"),
        correctAnswer = "从校园,到,职场,需要,一个,适应,过渡,期",
        audioToSpeak = "从校园到职场需要一个适应过渡期。"
    )
)

val bab257Stage5Part2Exercises = listOf(
    Exercise(
        id = "u257_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过渡",
        targetPinyin = "guòdù",
        targetTranslation = "transisi / peralihan",
        correctAnswer = "transisi / peralihan",
        audioToSpeak = "过渡",
        pictureOptions = listOf(
            PictureOption("u257_s5_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u257_s5_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u257_s5_p2_p1_1", "transisi / peralihan", "", R.drawable.art_trans_go, true),
            PictureOption("u257_s5_p2_p1_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u257_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "显著",
        targetPinyin = "xiǎnzhù",
        targetTranslation = "signifikan / mencolok",
        correctAnswer = "signifikan / mencolok",
        audioToSpeak = "显著",
        pictureOptions = listOf(
            PictureOption("u257_s5_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u257_s5_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u257_s5_p2_p2_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u257_s5_p2_p2_1", "signifikan / mencolok", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u257_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗词",
        targetPinyin = "shīcí",
        targetTranslation = "puisi klasik",
        correctAnswer = "puisi klasik",
        audioToSpeak = "诗词",
        pictureOptions = listOf(
            PictureOption("u257_s5_p2_q3_pc1_opt2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u257_s5_p2_q3_pc1_opt4", "puisi klasik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s5_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u257_s5_p2_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u257_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗歌",
        targetPinyin = "shīgē",
        targetTranslation = "puisi / sajak",
        correctAnswer = "puisi / sajak",
        audioToSpeak = "诗歌",
        pictureOptions = listOf(
            PictureOption("u257_s5_p2_q3_pc2_opt1", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u257_s5_p2_q3_pc2_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u257_s5_p2_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u257_s5_p2_q3_pc2_opt3", "puisi / sajak", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u257_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u257_s5_p2_q3_1", "过渡", "guòdù", "transisi / peralihan"),
            MatchPairItem("u257_s5_p2_q3_2", "显著", "xiǎnzhù", "signifikan / mencolok"),
            MatchPairItem("u257_s5_p2_q3_3", "诗词", "shīcí", "puisi klasik"),
            MatchPairItem("u257_s5_p2_q3_4", "诗歌", "shīgē", "puisi / sajak")
        )
    ),
    Exercise(
        id = "u257_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "transisi / peralihan",
        sentenceWithBlank = "过渡 (________)",
        targetHanzi = "过渡",
        targetPinyin = "guòdù",
        correctAnswer = "guodu",
        keyboardKeys = listOf("g", "u", "o", "d", "a", "e", "i", "b", "h", "j", "l", "m"),
        audioToSpeak = "过渡"
    ),
    Exercise(
        id = "u257_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "signifikan / mencolok",
        sentenceWithBlank = "显著 (________)",
        targetHanzi = "显著",
        targetPinyin = "xiǎnzhù",
        correctAnswer = "xianzhu",
        keyboardKeys = listOf("x", "i", "a", "n", "z", "h", "u", "e", "o", "b", "d", "g"),
        audioToSpeak = "显著"
    ),
    Exercise(
        id = "u257_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 坚持 练习 口语 三个月 效果 非常 显著",
        targetPinyin = "Měitiān jiānchí liànxí kǒuyǔ sāngèyuè xiàoguǒ fēicháng xiǎnzhù",
        targetTranslation = "Rutin berlatih berbicara setiap hari selama tiga bulan hasilnya sangat signifikan.",
        options = listOf(
            "Rutin berlatih berbicara setiap hari selama tiga bulan hasilnya sangat signifikan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rutin berlatih berbicara setiap hari selama tiga bulan hasilnya sangat signifikan.",
        audioToSpeak = "每天坚持练习口语三个月效果非常显著。"
    ),
    Exercise(
        id = "u257_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "文章 这两段 之间 的 过渡 非常 自然",
        targetPinyin = "Wénzhāng zhèliǎngduàn zhījiān de guòdù fēicháng zìrán",
        targetTranslation = "Transisi antara kedua paragraf artikel ini sangat halus.",
        options = listOf(
            "Transisi antara kedua paragraf artikel ini sangat halus.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Transisi antara kedua paragraf artikel ini sangat halus.",
        audioToSpeak = "文章这两段之间的过渡非常自然。"
    ),
    Exercise(
        id = "u257_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每天 坚持 练习 口语 三个月 效果 非常 显著",
        targetPinyin = "Měitiān jiānchí liànxí kǒuyǔ sāngèyuè xiàoguǒ fēicháng xiǎnzhù",
        targetTranslation = "Rutin berlatih berbicara setiap hari selama tiga bulan hasilnya sangat signifikan.",
        sentenceWithBlank = "Arti dari 「过渡」 adalah ________.",
        options = listOf("puisi", "transisi", "prosa", "puisi klasik"),
        correctAnswer = "transisi",
        audioToSpeak = "每天坚持练习口语三个月效果非常显著。"
    ),
    Exercise(
        id = "u257_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rutin berlatih berbicara setiap hari selama tiga bulan hasilnya sangat signifikan.",
        targetHanzi = "每天 坚持 练习 口语 三个月 效果 非常 显著",
        targetPinyin = "Měitiān jiānchí liànxí kǒuyǔ sāngèyuè xiàoguǒ fēicháng xiǎnzhù",
        wordChips = listOf("非常:fēicháng", "效果:xiàoguǒ", "三个月:sāngèyuè", "练习:liànxí", "每天:Měitiān", "显著:xiǎnzhù", "坚持:jiānchí", "口语:kǒuyǔ"),
        correctAnswer = "每天,坚持,练习,口语,三个月,效果,非常,显著",
        illustrationRes = 0,
        audioToSpeak = "每天坚持练习口语三个月效果非常显著。"
    ),
    Exercise(
        id = "u257_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Transisi antara kedua paragraf artikel ini sangat halus.",
        targetHanzi = "文章 这两段 之间 的 过渡 非常 自然",
        targetPinyin = "Wénzhāng zhèliǎngduàn zhījiān de guòdù fēicháng zìrán",
        wordChips = listOf("之间:zhījiān", "过渡:guòdù", "非常:fēicháng", "这两段:zhèliǎngduàn", "文章:Wénzhāng", "的:de", "自然:zìrán"),
        correctAnswer = "文章,这两段,之间,的,过渡,非常,自然",
        audioToSpeak = "文章这两段之间的过渡非常自然。"
    )
)
