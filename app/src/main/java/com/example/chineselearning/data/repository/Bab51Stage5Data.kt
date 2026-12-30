package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 51 - Stage 5: Mengenali, Mengingat & Lupa
 * Kosakata: 认得 (rènde), 记 (jì), 忘记 (wàngjì)
 */

val bab51Stage5Part1Exercises = listOf(
    Exercise(
        id = "u51_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这位老同学你还认得吗",
        targetPinyin = "Zhèwèilǎo tóngxué nǐhái rènde ma",
        targetTranslation = "Apakah kamu masih mengenali teman lama ini?",
        dialogueSpeakerText = "出门千万别忘记锁门",
        dialogueSpeakerPinyin = "Chūmén qiānwàn bié wàngjì suǒmén",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这位老:Zhèwèilǎo", "吗:ma", "你还:nǐhái", "同学:tóngxué", "认得:rènde"),
        correctAnswer = "这位老,同学,你还,认得,吗",
        audioToSpeak = "这位老同学你还认得吗。"
    ),
    Exercise(
        id = "u51_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "出门千万别忘记锁门",
        targetPinyin = "Chūmén qiānwàn bié wàngjì suǒmén",
        targetTranslation = "Saat keluar rumah jangan sampai lupa mengunci pintu.",
        dialogueSpeakerText = "这位老同学你还认得吗",
        dialogueSpeakerPinyin = "Zhèwèilǎo tóngxué nǐhái rènde ma",
        dialogueBlankIsFirst = false,
        wordChips = listOf("锁门:suǒmén", "出门:Chūmén", "千万:qiānwàn", "忘记:wàngjì", "别:bié"),
        correctAnswer = "出门,千万,别,忘记,锁门",
        audioToSpeak = "出门千万别忘记锁门。"
    ),
    Exercise(
        id = "u51_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这位老同学你还认得吗",
        targetPinyin = "Zhèwèilǎo tóngxué nǐhái rènde ma",
        targetTranslation = "Apakah kamu masih mengenali teman lama ini?",
        sentenceWithBlank = "____ 同学 你还 认得 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这位老:Zhèwèilǎo", "吗:ma", "你还:nǐhái", "同学:tóngxué"),
        correctAnswer = "这位老,吗",
        audioToSpeak = "这位老同学你还认得吗。"
    ),
    Exercise(
        id = "u51_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "出门千万别忘记锁门",
        targetPinyin = "Chūmén qiānwàn bié wàngjì suǒmén",
        targetTranslation = "Saat keluar rumah jangan sampai lupa mengunci pintu.",
        sentenceWithBlank = "____ 千万 别 忘记 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("出门:Chūmén", "锁门:suǒmén", "千万:qiānwàn", "忘记:wàngjì"),
        correctAnswer = "出门,锁门",
        audioToSpeak = "出门千万别忘记锁门。"
    ),
    Exercise(
        id = "u51_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认得",
        targetPinyin = "rènde",
        targetTranslation = "mengenali rupa",
        correctAnswer = "mengenali rupa",
        audioToSpeak = "认得",
        pictureOptions = listOf(
            PictureOption("u51_s5_p1_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u51_s5_p1_p1_1", "mengenali rupa", "", R.drawable.art_two_friends, true),
            PictureOption("u51_s5_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u51_s5_p1_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u51_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "记",
        targetPinyin = "jì",
        targetTranslation = "mengingat / mencatat",
        correctAnswer = "mengingat / mencatat",
        audioToSpeak = "记",
        pictureOptions = listOf(
            PictureOption("u51_s5_p1_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u51_s5_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u51_s5_p1_p2_1", "mengingat / mencatat", "", R.drawable.art_action_think, true),
            PictureOption("u51_s5_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u51_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开心",
        targetPinyin = "kāixīn",
        targetTranslation = "gembira / bahagia",
        correctAnswer = "gembira / bahagia",
        audioToSpeak = "开心",
        pictureOptions = listOf(
            PictureOption("u51_s5_p1_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u51_s5_p1_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u51_s5_p1_q3_pc1_opt4", "gembira / bahagia", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u51_s5_p1_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u51_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难过",
        targetPinyin = "nánguò",
        targetTranslation = "sedih / duka",
        correctAnswer = "sedih / duka",
        audioToSpeak = "难过",
        pictureOptions = listOf(
            PictureOption("u51_s5_p1_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u51_s5_p1_q3_pc2_opt3", "sedih / duka", "", R.drawable.art_expr_sigh, true),
            PictureOption("u51_s5_p1_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u51_s5_p1_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u51_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s5_p1_q3_1", "认得", "rènde", "mengenali rupa"),
            MatchPairItem("u51_s5_p1_q3_2", "记", "jì", "mengingat / mencatat"),
            MatchPairItem("u51_s5_p1_q3_3", "开心", "kāixīn", "gembira / bahagia"),
            MatchPairItem("u51_s5_p1_q3_4", "难过", "nánguò", "sedih / duka")
        )
    ),
    Exercise(
        id = "u51_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengenali rupa",
        sentenceWithBlank = "认得 (________)",
        targetHanzi = "认得",
        targetPinyin = "rènde",
        correctAnswer = "rende",
        keyboardKeys = listOf("r", "e", "n", "d", "a", "i", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "认得"
    ),
    Exercise(
        id = "u51_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengingat / mencatat",
        sentenceWithBlank = "记 (________)",
        targetHanzi = "记",
        targetPinyin = "jì",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "记"
    ),
    Exercise(
        id = "u51_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这位老 同学 你还 认得 吗",
        targetPinyin = "Zhèwèilǎo tóngxué nǐhái rènde ma",
        targetTranslation = "Apakah kamu masih mengenali teman lama ini?",
        options = listOf(
            "Apakah kamu masih mengenali teman lama ini?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Apakah kamu masih mengenali teman lama ini?",
        audioToSpeak = "这位老同学你还认得吗。"
    ),
    Exercise(
        id = "u51_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 千万 别 忘记 锁门",
        targetPinyin = "Chūmén qiānwàn bié wàngjì suǒmén",
        targetTranslation = "Saat keluar rumah jangan sampai lupa mengunci pintu.",
        options = listOf(
            "Saat keluar rumah jangan sampai lupa mengunci pintu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat keluar rumah jangan sampai lupa mengunci pintu.",
        audioToSpeak = "出门千万别忘记锁门。"
    ),
    Exercise(
        id = "u51_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这位老 同学 你还 认得 吗",
        targetPinyin = "Zhèwèilǎo tóngxué nǐhái rènde ma",
        targetTranslation = "Apakah kamu masih mengenali teman lama ini?",
        sentenceWithBlank = "Arti dari 「认得」 adalah ________.",
        options = listOf("marah", "sedih", "mengenali rupa", "gembira"),
        correctAnswer = "mengenali rupa",
        audioToSpeak = "这位老同学你还认得吗。"
    ),
    Exercise(
        id = "u51_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apakah kamu masih mengenali teman lama ini?",
        targetHanzi = "这位老 同学 你还 认得 吗",
        targetPinyin = "Zhèwèilǎo tóngxué nǐhái rènde ma",
        wordChips = listOf("这位老:Zhèwèilǎo", "吗:ma", "你还:nǐhái", "同学:tóngxué", "认得:rènde"),
        correctAnswer = "这位老,同学,你还,认得,吗",
        illustrationRes = 0,
        audioToSpeak = "这位老同学你还认得吗。"
    ),
    Exercise(
        id = "u51_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat keluar rumah jangan sampai lupa mengunci pintu.",
        targetHanzi = "出门 千万 别 忘记 锁门",
        targetPinyin = "Chūmén qiānwàn bié wàngjì suǒmén",
        wordChips = listOf("锁门:suǒmén", "出门:Chūmén", "千万:qiānwàn", "忘记:wàngjì", "别:bié"),
        correctAnswer = "出门,千万,别,忘记,锁门",
        audioToSpeak = "出门千万别忘记锁门。"
    )
)

val bab51Stage5Part2Exercises = listOf(
    Exercise(
        id = "u51_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "记",
        targetPinyin = "jì",
        targetTranslation = "mengingat / mencatat",
        correctAnswer = "mengingat / mencatat",
        audioToSpeak = "记",
        pictureOptions = listOf(
            PictureOption("u51_s5_p2_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u51_s5_p2_p1_1", "mengingat / mencatat", "", R.drawable.art_action_think, true),
            PictureOption("u51_s5_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u51_s5_p2_p1_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u51_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "忘记",
        targetPinyin = "wàngjì",
        targetTranslation = "lupa / melupakan",
        correctAnswer = "lupa / melupakan",
        audioToSpeak = "忘记",
        pictureOptions = listOf(
            PictureOption("u51_s5_p2_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u51_s5_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u51_s5_p2_p2_1", "lupa / melupakan", "", R.drawable.art_expr_oops_sorry, true),
            PictureOption("u51_s5_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u51_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开心",
        targetPinyin = "kāixīn",
        targetTranslation = "gembira / bahagia",
        correctAnswer = "gembira / bahagia",
        audioToSpeak = "开心",
        pictureOptions = listOf(
            PictureOption("u51_s5_p2_q3_pc1_opt2", "gembira / bahagia", "", R.drawable.art_expr_cheer_yay, true),
            PictureOption("u51_s5_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u51_s5_p2_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u51_s5_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u51_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难过",
        targetPinyin = "nánguò",
        targetTranslation = "sedih / duka",
        correctAnswer = "sedih / duka",
        audioToSpeak = "难过",
        pictureOptions = listOf(
            PictureOption("u51_s5_p2_q3_pc2_opt2", "sedih / duka", "", R.drawable.art_expr_sigh, true),
            PictureOption("u51_s5_p2_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u51_s5_p2_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u51_s5_p2_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u51_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s5_p2_q3_1", "记", "jì", "mengingat / mencatat"),
            MatchPairItem("u51_s5_p2_q3_2", "忘记", "wàngjì", "lupa / melupakan"),
            MatchPairItem("u51_s5_p2_q3_3", "开心", "kāixīn", "gembira / bahagia"),
            MatchPairItem("u51_s5_p2_q3_4", "难过", "nánguò", "sedih / duka")
        )
    ),
    Exercise(
        id = "u51_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengingat / mencatat",
        sentenceWithBlank = "记 (________)",
        targetHanzi = "记",
        targetPinyin = "jì",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "记"
    ),
    Exercise(
        id = "u51_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lupa / melupakan",
        sentenceWithBlank = "忘记 (________)",
        targetHanzi = "忘记",
        targetPinyin = "wàngjì",
        correctAnswer = "wangji",
        keyboardKeys = listOf("w", "a", "n", "g", "j", "i", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "忘记"
    ),
    Exercise(
        id = "u51_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "重要的 日程最好 记在手机 日历里 以免忙 起来忘记",
        targetPinyin = "Zhòngyàode rìchéngzuìhǎo jìzàishǒujī rìlìlǐ yǐmiǎnmáng qǐláiwàngjì",
        targetTranslation = "Jadwal penting sebaiknya dicatat di kalender ponsel agar tidak lupa saat sibuk.",
        options = listOf(
            "Jadwal penting sebaiknya dicatat di kalender ponsel agar tidak lupa saat sibuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jadwal penting sebaiknya dicatat di kalender ponsel agar tidak lupa saat sibuk.",
        audioToSpeak = "重要的日程最好记在手机日历里以免忙起来忘记。"
    ),
    Exercise(
        id = "u51_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然分开 好几年了 但一见面 我们 马上就 认得彼此",
        targetPinyin = "Suīránfēnkāi hǎojǐniánle dànyíjiànmiàn wǒmen mǎshàngjiù rèndebǐcǐ",
        targetTranslation = "Meski terpisah beberapa tahun, begitu bertemu kami langsung saling mengenali.",
        options = listOf(
            "Meski terpisah beberapa tahun, begitu bertemu kami langsung saling mengenali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Meski terpisah beberapa tahun, begitu bertemu kami langsung saling mengenali.",
        audioToSpeak = "虽然分开好几年了但一见面我们马上就认得彼此。"
    ),
    Exercise(
        id = "u51_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "重要的 日程最好 记在手机 日历里 以免忙 起来忘记",
        targetPinyin = "Zhòngyàode rìchéngzuìhǎo jìzàishǒujī rìlìlǐ yǐmiǎnmáng qǐláiwàngjì",
        targetTranslation = "Jadwal penting sebaiknya dicatat di kalender ponsel agar tidak lupa saat sibuk.",
        sentenceWithBlank = "Arti dari 「记」 adalah ________.",
        options = listOf("mengingat", "marah", "gembira", "sedih"),
        correctAnswer = "mengingat",
        audioToSpeak = "重要的日程最好记在手机日历里以免忙起来忘记。"
    ),
    Exercise(
        id = "u51_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jadwal penting sebaiknya dicatat di kalender ponsel agar tidak lupa saat sibuk.",
        targetHanzi = "重要的 日程最好 记在手机 日历里 以免忙 起来忘记",
        targetPinyin = "Zhòngyàode rìchéngzuìhǎo jìzàishǒujī rìlìlǐ yǐmiǎnmáng qǐláiwàngjì",
        wordChips = listOf("起来忘记:qǐláiwàngjì", "以免忙:yǐmiǎnmáng", "重要的:Zhòngyàode", "记在手机:jìzàishǒujī", "日程最好:rìchéngzuìhǎo", "日历里:rìlìlǐ"),
        correctAnswer = "重要的,日程最好,记在手机,日历里,以免忙,起来忘记",
        illustrationRes = 0,
        audioToSpeak = "重要的日程最好记在手机日历里以免忙起来忘记。"
    ),
    Exercise(
        id = "u51_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Meski terpisah beberapa tahun, begitu bertemu kami langsung saling mengenali.",
        targetHanzi = "虽然分开 好几年了 但一见面 我们 马上就 认得彼此",
        targetPinyin = "Suīránfēnkāi hǎojǐniánle dànyíjiànmiàn wǒmen mǎshàngjiù rèndebǐcǐ",
        wordChips = listOf("我们:wǒmen", "马上就:mǎshàngjiù", "但一见面:dànyíjiànmiàn", "好几年了:hǎojǐniánle", "虽然分开:Suīránfēnkāi", "认得彼此:rèndebǐcǐ"),
        correctAnswer = "虽然分开,好几年了,但一见面,我们,马上就,认得彼此",
        audioToSpeak = "虽然分开好几年了但一见面我们马上就认得彼此。"
    )
)
