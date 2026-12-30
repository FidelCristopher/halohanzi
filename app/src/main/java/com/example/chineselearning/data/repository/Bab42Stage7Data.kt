package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 42 - Stage 7: Pegawai & Menyelesaikan Masalah
 * Kosakata: 员 (yuán), 解决 (jiějué)
 */

val bab42Stage7Part1Exercises = listOf(
    Exercise(
        id = "u42_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个难题终于解决了",
        targetPinyin = "Zhègè nántí zhōngyú jiějué le",
        targetTranslation = "Masalah sulit ini akhirnya terselesaikan.",
        dialogueSpeakerText = "服务员微笑着迎了上来",
        dialogueSpeakerPinyin = "Fúwù yuán wēixiàozhe yíngle shànglái",
        dialogueBlankIsFirst = true,
        wordChips = listOf("解决:jiějué", "这个:Zhègè", "了:le", "终于:zhōngyú", "难题:nántí"),
        correctAnswer = "这个,难题,终于,解决,了",
        audioToSpeak = "这个难题终于解决了。"
    ),
    Exercise(
        id = "u42_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "服务员微笑着迎了上来",
        targetPinyin = "Fúwù yuán wēixiàozhe yíngle shànglái",
        targetTranslation = "Pelayan tersenyum menyambut kedatangan kami.",
        dialogueSpeakerText = "这个难题终于解决了",
        dialogueSpeakerPinyin = "Zhègè nántí zhōngyú jiějué le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("上来:shànglái", "迎了:yíngle", "微笑着:wēixiàozhe", "服务:Fúwù", "员:yuán"),
        correctAnswer = "服务,员,微笑着,迎了,上来",
        audioToSpeak = "服务员微笑着迎了上来。"
    ),
    Exercise(
        id = "u42_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个难题终于解决了",
        targetPinyin = "Zhègè nántí zhōngyú jiějué le",
        targetTranslation = "Masalah sulit ini akhirnya terselesaikan.",
        sentenceWithBlank = "____ 难题 终于 解决 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhègè", "了:le", "解决:jiějué", "终于:zhōngyú"),
        correctAnswer = "这个,了",
        audioToSpeak = "这个难题终于解决了。"
    ),
    Exercise(
        id = "u42_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "服务员微笑着迎了上来",
        targetPinyin = "Fúwù yuán wēixiàozhe yíngle shànglái",
        targetTranslation = "Pelayan tersenyum menyambut kedatangan kami.",
        sentenceWithBlank = "____ 员 微笑着 迎了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("服务:Fúwù", "上来:shànglái", "迎了:yíngle", "微笑着:wēixiàozhe"),
        correctAnswer = "服务,上来",
        audioToSpeak = "服务员微笑着迎了上来。"
    ),
    Exercise(
        id = "u42_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "员",
        targetPinyin = "yuán",
        targetTranslation = "pegawai / anggota",
        correctAnswer = "pegawai / anggota",
        audioToSpeak = "员",
        pictureOptions = listOf(
            PictureOption("u42_s7_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u42_s7_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u42_s7_p1_p1_1", "pegawai / anggota", "", R.drawable.art_work_gentleman, true),
            PictureOption("u42_s7_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u42_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "解决",
        targetPinyin = "jiějué",
        targetTranslation = "menyelesaikan (masalah)",
        correctAnswer = "menyelesaikan (masalah)",
        audioToSpeak = "解决",
        pictureOptions = listOf(
            PictureOption("u42_s7_p1_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u42_s7_p1_p2_1", "menyelesaikan (masalah)", "", R.drawable.art_log_question, true),
            PictureOption("u42_s7_p1_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u42_s7_p1_p2_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u42_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办公室",
        targetPinyin = "bàngōngshì",
        targetTranslation = "ruang kantor",
        correctAnswer = "ruang kantor",
        audioToSpeak = "办公室",
        pictureOptions = listOf(
            PictureOption("u42_s7_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u42_s7_p1_q3_pc1_opt4", "ruang kantor", "", R.drawable.art_work_office, true),
            PictureOption("u42_s7_p1_q3_pc1_opt2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u42_s7_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u42_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        targetTranslation = "rekan kerja",
        correctAnswer = "rekan kerja",
        audioToSpeak = "同事",
        pictureOptions = listOf(
            PictureOption("u42_s7_p1_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u42_s7_p1_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u42_s7_p1_q3_pc2_opt3", "rekan kerja", "", R.drawable.art_rel_handshake, true),
            PictureOption("u42_s7_p1_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u42_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s7_p1_q3_1", "员", "yuán", "pegawai / anggota"),
            MatchPairItem("u42_s7_p1_q3_2", "解决", "jiějué", "menyelesaikan (masalah)"),
            MatchPairItem("u42_s7_p1_q3_3", "办公室", "bàngōngshì", "ruang kantor"),
            MatchPairItem("u42_s7_p1_q3_4", "同事", "tóngshì", "rekan kerja")
        )
    ),
    Exercise(
        id = "u42_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pegawai / anggota",
        sentenceWithBlank = "员 (________)",
        targetHanzi = "员",
        targetPinyin = "yuán",
        correctAnswer = "yuan",
        keyboardKeys = listOf("y", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "员"
    ),
    Exercise(
        id = "u42_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyelesaikan (masalah)",
        sentenceWithBlank = "解决 (________)",
        targetHanzi = "解决",
        targetPinyin = "jiějué",
        correctAnswer = "jiejue",
        keyboardKeys = listOf("j", "i", "e", "u", "a", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "解决"
    ),
    Exercise(
        id = "u42_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 难题 终于 解决 了",
        targetPinyin = "Zhègè nántí zhōngyú jiějué le",
        targetTranslation = "Masalah sulit ini akhirnya terselesaikan.",
        options = listOf(
            "Masalah sulit ini akhirnya terselesaikan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Masalah sulit ini akhirnya terselesaikan.",
        audioToSpeak = "这个难题终于解决了。"
    ),
    Exercise(
        id = "u42_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "服务 员 微笑着 迎了 上来",
        targetPinyin = "Fúwù yuán wēixiàozhe yíngle shànglái",
        targetTranslation = "Pelayan tersenyum menyambut kedatangan kami.",
        options = listOf(
            "Pelayan tersenyum menyambut kedatangan kami.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pelayan tersenyum menyambut kedatangan kami.",
        audioToSpeak = "服务员微笑着迎了上来。"
    ),
    Exercise(
        id = "u42_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这个 难题 终于 解决 了",
        targetPinyin = "Zhègè nántí zhōngyú jiějué le",
        targetTranslation = "Masalah sulit ini akhirnya terselesaikan.",
        sentenceWithBlank = "Arti dari 「员」 adalah ________.",
        options = listOf("pegawai", "manajer", "ruang kantor", "rekan kerja"),
        correctAnswer = "pegawai",
        audioToSpeak = "这个难题终于解决了。"
    ),
    Exercise(
        id = "u42_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masalah sulit ini akhirnya terselesaikan.",
        targetHanzi = "这个 难题 终于 解决 了",
        targetPinyin = "Zhègè nántí zhōngyú jiějué le",
        wordChips = listOf("解决:jiějué", "这个:Zhègè", "了:le", "终于:zhōngyú", "难题:nántí"),
        correctAnswer = "这个,难题,终于,解决,了",
        illustrationRes = 0,
        audioToSpeak = "这个难题终于解决了。"
    ),
    Exercise(
        id = "u42_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pelayan tersenyum menyambut kedatangan kami.",
        targetHanzi = "服务 员 微笑着 迎了 上来",
        targetPinyin = "Fúwù yuán wēixiàozhe yíngle shànglái",
        wordChips = listOf("上来:shànglái", "迎了:yíngle", "微笑着:wēixiàozhe", "服务:Fúwù", "员:yuán"),
        correctAnswer = "服务,员,微笑着,迎了,上来",
        audioToSpeak = "服务员微笑着迎了上来。"
    )
)

val bab42Stage7Part2Exercises = listOf(
    Exercise(
        id = "u42_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "员",
        targetPinyin = "yuán",
        targetTranslation = "pegawai / anggota",
        correctAnswer = "pegawai / anggota",
        audioToSpeak = "员",
        pictureOptions = listOf(
            PictureOption("u42_s7_p2_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u42_s7_p2_p1_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u42_s7_p2_p1_1", "pegawai / anggota", "", R.drawable.art_work_gentleman, true),
            PictureOption("u42_s7_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u42_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "解决",
        targetPinyin = "jiějué",
        targetTranslation = "menyelesaikan (masalah)",
        correctAnswer = "menyelesaikan (masalah)",
        audioToSpeak = "解决",
        pictureOptions = listOf(
            PictureOption("u42_s7_p2_p2_1", "menyelesaikan (masalah)", "", R.drawable.art_log_question, true),
            PictureOption("u42_s7_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u42_s7_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u42_s7_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u42_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办公室",
        targetPinyin = "bàngōngshì",
        targetTranslation = "ruang kantor",
        correctAnswer = "ruang kantor",
        audioToSpeak = "办公室",
        pictureOptions = listOf(
            PictureOption("u42_s7_p2_q3_pc1_opt1", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u42_s7_p2_q3_pc1_opt4", "ruang kantor", "", R.drawable.art_work_office, true),
            PictureOption("u42_s7_p2_q3_pc1_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u42_s7_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u42_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同事",
        targetPinyin = "tóngshì",
        targetTranslation = "rekan kerja",
        correctAnswer = "rekan kerja",
        audioToSpeak = "同事",
        pictureOptions = listOf(
            PictureOption("u42_s7_p2_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u42_s7_p2_q3_pc2_opt3", "rekan kerja", "", R.drawable.art_rel_handshake, true),
            PictureOption("u42_s7_p2_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u42_s7_p2_q3_pc2_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u42_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s7_p2_q3_1", "员", "yuán", "pegawai / anggota"),
            MatchPairItem("u42_s7_p2_q3_2", "解决", "jiějué", "menyelesaikan (masalah)"),
            MatchPairItem("u42_s7_p2_q3_3", "办公室", "bàngōngshì", "ruang kantor"),
            MatchPairItem("u42_s7_p2_q3_4", "同事", "tóngshì", "rekan kerja")
        )
    ),
    Exercise(
        id = "u42_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pegawai / anggota",
        sentenceWithBlank = "员 (________)",
        targetHanzi = "员",
        targetPinyin = "yuán",
        correctAnswer = "yuan",
        keyboardKeys = listOf("y", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "员"
    ),
    Exercise(
        id = "u42_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyelesaikan (masalah)",
        sentenceWithBlank = "解决 (________)",
        targetHanzi = "解决",
        targetPinyin = "jiějué",
        correctAnswer = "jiejue",
        keyboardKeys = listOf("j", "i", "e", "u", "a", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "解决"
    ),
    Exercise(
        id = "u42_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到突发 状况时 保持冷静 才能快速 解决 问题",
        targetPinyin = "Yùdàotūfā zhuàngkuàngshí bǎochílěngjìng cáinéngkuàisù jiějué wèntí",
        targetTranslation = "Saat menghadapi situasi mendadak, tetap tenang baru bisa cepat menyelesaikan masalah.",
        options = listOf(
            "Saat menghadapi situasi mendadak, tetap tenang baru bisa cepat menyelesaikan masalah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat menghadapi situasi mendadak, tetap tenang baru bisa cepat menyelesaikan masalah.",
        audioToSpeak = "遇到突发状况时保持冷静才能快速解决问题。"
    ),
    Exercise(
        id = "u42_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每位团队 成员都是 推动公司 发展的 重要 力量",
        targetPinyin = "Měiwèituánduì chéngyuándōushì tuīdònggōngsī fāzhǎnde zhòngyào lìliàng",
        targetTranslation = "Setiap anggota tim adalah kekuatan penting pendorong kemajuan perusahaan.",
        options = listOf(
            "Setiap anggota tim adalah kekuatan penting pendorong kemajuan perusahaan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap anggota tim adalah kekuatan penting pendorong kemajuan perusahaan.",
        audioToSpeak = "每位团队成员都是推动公司发展的重要力量。"
    ),
    Exercise(
        id = "u42_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "遇到突发 状况时 保持冷静 才能快速 解决 问题",
        targetPinyin = "Yùdàotūfā zhuàngkuàngshí bǎochílěngjìng cáinéngkuàisù jiějué wèntí",
        targetTranslation = "Saat menghadapi situasi mendadak, tetap tenang baru bisa cepat menyelesaikan masalah.",
        sentenceWithBlank = "Arti dari 「员」 adalah ________.",
        options = listOf("manajer", "ruang kantor", "pegawai", "rekan kerja"),
        correctAnswer = "pegawai",
        audioToSpeak = "遇到突发状况时保持冷静才能快速解决问题。"
    ),
    Exercise(
        id = "u42_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat menghadapi situasi mendadak, tetap tenang baru bisa cepat menyelesaikan masalah.",
        targetHanzi = "遇到突发 状况时 保持冷静 才能快速 解决 问题",
        targetPinyin = "Yùdàotūfā zhuàngkuàngshí bǎochílěngjìng cáinéngkuàisù jiějué wèntí",
        wordChips = listOf("遇到突发:Yùdàotūfā", "状况时:zhuàngkuàngshí", "保持冷静:bǎochílěngjìng", "解决:jiějué", "问题:wèntí", "才能快速:cáinéngkuàisù"),
        correctAnswer = "遇到突发,状况时,保持冷静,才能快速,解决,问题",
        illustrationRes = 0,
        audioToSpeak = "遇到突发状况时保持冷静才能快速解决问题。"
    ),
    Exercise(
        id = "u42_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setiap anggota tim adalah kekuatan penting pendorong kemajuan perusahaan.",
        targetHanzi = "每位团队 成员都是 推动公司 发展的 重要 力量",
        targetPinyin = "Měiwèituánduì chéngyuándōushì tuīdònggōngsī fāzhǎnde zhòngyào lìliàng",
        wordChips = listOf("成员都是:chéngyuándōushì", "发展的:fāzhǎnde", "力量:lìliàng", "推动公司:tuīdònggōngsī", "重要:zhòngyào", "每位团队:Měiwèituánduì"),
        correctAnswer = "每位团队,成员都是,推动公司,发展的,重要,力量",
        audioToSpeak = "每位团队成员都是推动公司发展的重要力量。"
    )
)
