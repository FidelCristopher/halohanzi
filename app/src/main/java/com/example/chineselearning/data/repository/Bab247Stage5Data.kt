package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 247 - Stage 5: Menghargai, Meremehkan & Bangkit
 * Kosakata: 看得起 (kàndeqǐ), 看不起 (kànbuqǐ), 兴起 (xīngqǐ)
 */

val bab247Stage5Part1Exercises = listOf(
    Exercise(
        id = "u247_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "任何职业都值得尊重别看不起别人",
        targetPinyin = "Rènhé zhíyè dōu zhídé zūnzhòng bié kànbuqǐ biérén",
        targetTranslation = "Profesi apa pun layak dihormati, jangan meremehkan orang lain.",
        dialogueSpeakerText = "谢谢你这么看得起我把重任交给我",
        dialogueSpeakerPinyin = "Xièxie nǐ zhème kàndeqǐ wǒbǎ zhòngrèn jiāogěi wǒ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("都:dōu", "值得:zhídé", "任何:Rènhé", "尊重:zūnzhòng", "职业:zhíyè", "别:bié", "别人:biérén", "看不起:kànbuqǐ"),
        correctAnswer = "任何,职业,都,值得,尊重,别,看不起,别人",
        audioToSpeak = "任何职业都值得尊重别看不起别人。"
    ),
    Exercise(
        id = "u247_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "谢谢你这么看得起我把重任交给我",
        targetPinyin = "Xièxie nǐ zhème kàndeqǐ wǒbǎ zhòngrèn jiāogěi wǒ",
        targetTranslation = "Terima kasih sudah sangat menghargai saya dan mempercayakan tugas berat ini.",
        dialogueSpeakerText = "任何职业都值得尊重别看不起别人",
        dialogueSpeakerPinyin = "Rènhé zhíyè dōu zhídé zūnzhòng bié kànbuqǐ biérén",
        dialogueBlankIsFirst = false,
        wordChips = listOf("交给:jiāogěi", "看得起:kàndeqǐ", "重任:zhòngrèn", "你:nǐ", "这么:zhème", "我把:wǒbǎ", "谢谢:Xièxie", "我:wǒ"),
        correctAnswer = "谢谢,你,这么,看得起,我把,重任,交给,我",
        audioToSpeak = "谢谢你这么看得起我把重任交给我。"
    ),
    Exercise(
        id = "u247_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "任何职业都值得尊重别看不起别人",
        targetPinyin = "Rènhé zhíyè dōu zhídé zūnzhòng bié kànbuqǐ biérén",
        targetTranslation = "Profesi apa pun layak dihormati, jangan meremehkan orang lain.",
        sentenceWithBlank = "____ 职业 都 值得 尊重 别 看不起 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("任何:Rènhé", "别人:biérén", "都:dōu", "值得:zhídé"),
        correctAnswer = "任何,别人",
        audioToSpeak = "任何职业都值得尊重别看不起别人。"
    ),
    Exercise(
        id = "u247_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "谢谢你这么看得起我把重任交给我",
        targetPinyin = "Xièxie nǐ zhème kàndeqǐ wǒbǎ zhòngrèn jiāogěi wǒ",
        targetTranslation = "Terima kasih sudah sangat menghargai saya dan mempercayakan tugas berat ini.",
        sentenceWithBlank = "____ 你 这么 看得起 我把 重任 交给 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("谢谢:Xièxie", "我:wǒ", "交给:jiāogěi", "看得起:kàndeqǐ"),
        correctAnswer = "谢谢,我",
        audioToSpeak = "谢谢你这么看得起我把重任交给我。"
    ),
    Exercise(
        id = "u247_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看得起",
        targetPinyin = "kàndeqǐ",
        targetTranslation = "menghargai / menghormati",
        correctAnswer = "menghargai / menghormati",
        audioToSpeak = "看得起",
        pictureOptions = listOf(
            PictureOption("u247_s5_p1_p1_1", "menghargai / menghormati", "", R.drawable.art_etq_bow, true),
            PictureOption("u247_s5_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u247_s5_p1_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u247_s5_p1_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u247_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看不起",
        targetPinyin = "kànbuqǐ",
        targetTranslation = "meremehkan",
        correctAnswer = "meremehkan",
        audioToSpeak = "看不起",
        pictureOptions = listOf(
            PictureOption("u247_s5_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u247_s5_p1_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u247_s5_p1_p2_1", "meremehkan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u247_s5_p1_p2_2", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u247_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "案例",
        targetPinyin = "ànlì",
        targetTranslation = "kasus / studi kasus",
        correctAnswer = "kasus / studi kasus",
        audioToSpeak = "案例",
        pictureOptions = listOf(
            PictureOption("u247_s5_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u247_s5_p1_q3_pc1_opt2", "kasus / studi kasus", "", R.drawable.art_edu_study, true),
            PictureOption("u247_s5_p1_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u247_s5_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u247_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "档案",
        targetPinyin = "dàng'àn",
        targetTranslation = "arsip / berkas",
        correctAnswer = "arsip / berkas",
        audioToSpeak = "档案",
        pictureOptions = listOf(
            PictureOption("u247_s5_p1_q3_pc2_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u247_s5_p1_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u247_s5_p1_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u247_s5_p1_q3_pc2_opt4", "arsip / berkas", "", R.drawable.art_edu_notebook, true)
        )
    ),
    Exercise(
        id = "u247_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u247_s5_p1_q3_1", "看得起", "kàndeqǐ", "menghargai / menghormati"),
            MatchPairItem("u247_s5_p1_q3_2", "看不起", "kànbuqǐ", "meremehkan"),
            MatchPairItem("u247_s5_p1_q3_3", "案例", "ànlì", "kasus / studi kasus"),
            MatchPairItem("u247_s5_p1_q3_4", "档案", "dàng'àn", "arsip / berkas")
        )
    ),
    Exercise(
        id = "u247_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghargai / menghormati",
        sentenceWithBlank = "看得起 (________)",
        targetHanzi = "看得起",
        targetPinyin = "kàndeqǐ",
        correctAnswer = "kandeqi",
        keyboardKeys = listOf("k", "a", "n", "d", "e", "q", "i", "o", "u", "b", "g", "h"),
        audioToSpeak = "看得起"
    ),
    Exercise(
        id = "u247_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meremehkan",
        sentenceWithBlank = "看不起 (________)",
        targetHanzi = "看不起",
        targetPinyin = "kànbuqǐ",
        correctAnswer = "kanbuqi",
        keyboardKeys = listOf("k", "a", "n", "b", "u", "q", "i", "e", "o", "d", "g", "h"),
        audioToSpeak = "看不起"
    ),
    Exercise(
        id = "u247_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "任何 职业 都 值得 尊重 别 看不起 别人",
        targetPinyin = "Rènhé zhíyè dōu zhídé zūnzhòng bié kànbuqǐ biérén",
        targetTranslation = "Profesi apa pun layak dihormati, jangan meremehkan orang lain.",
        options = listOf(
            "Profesi apa pun layak dihormati, jangan meremehkan orang lain.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Profesi apa pun layak dihormati, jangan meremehkan orang lain.",
        audioToSpeak = "任何职业都值得尊重别看不起别人。"
    ),
    Exercise(
        id = "u247_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谢谢 你 这么 看得起 我把 重任 交给 我",
        targetPinyin = "Xièxie nǐ zhème kàndeqǐ wǒbǎ zhòngrèn jiāogěi wǒ",
        targetTranslation = "Terima kasih sudah sangat menghargai saya dan mempercayakan tugas berat ini.",
        options = listOf(
            "Terima kasih sudah sangat menghargai saya dan mempercayakan tugas berat ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Terima kasih sudah sangat menghargai saya dan mempercayakan tugas berat ini.",
        audioToSpeak = "谢谢你这么看得起我把重任交给我。"
    ),
    Exercise(
        id = "u247_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "任何 职业 都 值得 尊重 别 看不起 别人",
        targetPinyin = "Rènhé zhíyè dōu zhídé zūnzhòng bié kànbuqǐ biérén",
        targetTranslation = "Profesi apa pun layak dihormati, jangan meremehkan orang lain.",
        sentenceWithBlank = "Arti dari 「看得起」 adalah ________.",
        options = listOf("arsip", "menghargai", "mengecek", "kasus"),
        correctAnswer = "menghargai",
        audioToSpeak = "任何职业都值得尊重别看不起别人。"
    ),
    Exercise(
        id = "u247_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Profesi apa pun layak dihormati, jangan meremehkan orang lain.",
        targetHanzi = "任何 职业 都 值得 尊重 别 看不起 别人",
        targetPinyin = "Rènhé zhíyè dōu zhídé zūnzhòng bié kànbuqǐ biérén",
        wordChips = listOf("都:dōu", "值得:zhídé", "任何:Rènhé", "尊重:zūnzhòng", "职业:zhíyè", "别:bié", "别人:biérén", "看不起:kànbuqǐ"),
        correctAnswer = "任何,职业,都,值得,尊重,别,看不起,别人",
        illustrationRes = 0,
        audioToSpeak = "任何职业都值得尊重别看不起别人。"
    ),
    Exercise(
        id = "u247_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Terima kasih sudah sangat menghargai saya dan mempercayakan tugas berat ini.",
        targetHanzi = "谢谢 你 这么 看得起 我把 重任 交给 我",
        targetPinyin = "Xièxie nǐ zhème kàndeqǐ wǒbǎ zhòngrèn jiāogěi wǒ",
        wordChips = listOf("交给:jiāogěi", "看得起:kàndeqǐ", "重任:zhòngrèn", "你:nǐ", "这么:zhème", "我把:wǒbǎ", "谢谢:Xièxie", "我:wǒ"),
        correctAnswer = "谢谢,你,这么,看得起,我把,重任,交给,我",
        audioToSpeak = "谢谢你这么看得起我把重任交给我。"
    )
)

val bab247Stage5Part2Exercises = listOf(
    Exercise(
        id = "u247_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看不起",
        targetPinyin = "kànbuqǐ",
        targetTranslation = "meremehkan",
        correctAnswer = "meremehkan",
        audioToSpeak = "看不起",
        pictureOptions = listOf(
            PictureOption("u247_s5_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u247_s5_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u247_s5_p2_p1_1", "meremehkan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u247_s5_p2_p1_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u247_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "兴起",
        targetPinyin = "xīngqǐ",
        targetTranslation = "mulai populer / bangkit",
        correctAnswer = "mulai populer / bangkit",
        audioToSpeak = "兴起",
        pictureOptions = listOf(
            PictureOption("u247_s5_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u247_s5_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u247_s5_p2_p2_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u247_s5_p2_p2_1", "mulai populer / bangkit", "", R.drawable.art_gram_speedometer, true)
        )
    ),
    Exercise(
        id = "u247_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "案例",
        targetPinyin = "ànlì",
        targetTranslation = "kasus / studi kasus",
        correctAnswer = "kasus / studi kasus",
        audioToSpeak = "案例",
        pictureOptions = listOf(
            PictureOption("u247_s5_p2_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u247_s5_p2_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u247_s5_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u247_s5_p2_q3_pc1_opt4", "kasus / studi kasus", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u247_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "档案",
        targetPinyin = "dàng'àn",
        targetTranslation = "arsip / berkas",
        correctAnswer = "arsip / berkas",
        audioToSpeak = "档案",
        pictureOptions = listOf(
            PictureOption("u247_s5_p2_q3_pc2_opt4", "arsip / berkas", "", R.drawable.art_edu_notebook, true),
            PictureOption("u247_s5_p2_q3_pc2_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u247_s5_p2_q3_pc2_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u247_s5_p2_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u247_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u247_s5_p2_q3_1", "看不起", "kànbuqǐ", "meremehkan"),
            MatchPairItem("u247_s5_p2_q3_2", "兴起", "xīngqǐ", "mulai populer / bangkit"),
            MatchPairItem("u247_s5_p2_q3_3", "案例", "ànlì", "kasus / studi kasus"),
            MatchPairItem("u247_s5_p2_q3_4", "档案", "dàng'àn", "arsip / berkas")
        )
    ),
    Exercise(
        id = "u247_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meremehkan",
        sentenceWithBlank = "看不起 (________)",
        targetHanzi = "看不起",
        targetPinyin = "kànbuqǐ",
        correctAnswer = "kanbuqi",
        keyboardKeys = listOf("k", "a", "n", "b", "u", "q", "i", "e", "o", "d", "g", "h"),
        audioToSpeak = "看不起"
    ),
    Exercise(
        id = "u247_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mulai populer / bangkit",
        sentenceWithBlank = "兴起 (________)",
        targetHanzi = "兴起",
        targetPinyin = "xīngqǐ",
        correctAnswer = "xingqi",
        keyboardKeys = listOf("x", "i", "n", "g", "q", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "兴起"
    ),
    Exercise(
        id = "u247_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "近几年 户外 露营 在 年轻人 中 迅速 兴起",
        targetPinyin = "Jìnjǐnián hùwài lùyíng zài niánqīngrén zhōng xùnsù xīngqǐ",
        targetTranslation = "Beberapa tahun ini berkemah di alam terbuka cepat populer di kalangan anak muda.",
        options = listOf(
            "Beberapa tahun ini berkemah di alam terbuka cepat populer di kalangan anak muda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Beberapa tahun ini berkemah di alam terbuka cepat populer di kalangan anak muda.",
        audioToSpeak = "近几年户外露营在年轻人中迅速兴起。"
    ),
    Exercise(
        id = "u247_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "凭 自己 本事 努力 生活 大家 都 看得起",
        targetPinyin = "Píng zìjǐ běnshi nǔlì shēnghuó dàjiā dōu kàndeqǐ",
        targetTranslation = "Hidup bekerja keras dengan kemampuan sendiri dihormati semua orang.",
        options = listOf(
            "Hidup bekerja keras dengan kemampuan sendiri dihormati semua orang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hidup bekerja keras dengan kemampuan sendiri dihormati semua orang.",
        audioToSpeak = "凭自己本事努力生活大家都看得起。"
    ),
    Exercise(
        id = "u247_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "近几年 户外 露营 在 年轻人 中 迅速 兴起",
        targetPinyin = "Jìnjǐnián hùwài lùyíng zài niánqīngrén zhōng xùnsù xīngqǐ",
        targetTranslation = "Beberapa tahun ini berkemah di alam terbuka cepat populer di kalangan anak muda.",
        sentenceWithBlank = "Arti dari 「看不起」 adalah ________.",
        options = listOf("mengecek", "meremehkan", "kasus", "arsip"),
        correctAnswer = "meremehkan",
        audioToSpeak = "近几年户外露营在年轻人中迅速兴起。"
    ),
    Exercise(
        id = "u247_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Beberapa tahun ini berkemah di alam terbuka cepat populer di kalangan anak muda.",
        targetHanzi = "近几年 户外 露营 在 年轻人 中 迅速 兴起",
        targetPinyin = "Jìnjǐnián hùwài lùyíng zài niánqīngrén zhōng xùnsù xīngqǐ",
        wordChips = listOf("迅速:xùnsù", "年轻人:niánqīngrén", "户外:hùwài", "露营:lùyíng", "中:zhōng", "近几年:Jìnjǐnián", "兴起:xīngqǐ", "在:zài"),
        correctAnswer = "近几年,户外,露营,在,年轻人,中,迅速,兴起",
        illustrationRes = 0,
        audioToSpeak = "近几年户外露营在年轻人中迅速兴起。"
    ),
    Exercise(
        id = "u247_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hidup bekerja keras dengan kemampuan sendiri dihormati semua orang.",
        targetHanzi = "凭 自己 本事 努力 生活 大家 都 看得起",
        targetPinyin = "Píng zìjǐ běnshi nǔlì shēnghuó dàjiā dōu kàndeqǐ",
        wordChips = listOf("自己:zìjǐ", "生活:shēnghuó", "本事:běnshi", "凭:Píng", "都:dōu", "大家:dàjiā", "看得起:kàndeqǐ", "努力:nǔlì"),
        correctAnswer = "凭,自己,本事,努力,生活,大家,都,看得起",
        audioToSpeak = "凭自己本事努力生活大家都看得起。"
    )
)
