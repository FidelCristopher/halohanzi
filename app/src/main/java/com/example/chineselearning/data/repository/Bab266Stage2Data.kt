package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 266 - Stage 2: Isyarat, Petunjuk & Kira-Kira
 * Kosakata: 暗示 (ànshì), 提示 (tíshì), 大致 (dàzhì)
 */

val bab266Stage2Part1Exercises = listOf(
    Exercise(
        id = "u266_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "按照屏幕上的提示操作非常简单",
        targetPinyin = "Ànzhào píngmù shàng de tíshì cāozuò fēicháng jiǎndān",
        targetTranslation = "Mengikuti petunjuk di layar sangat mudah dilakukan.",
        dialogueSpeakerText = "我已经大致了解了这个项目的流程",
        dialogueSpeakerPinyin = "Wǒyǐjīng dàzhì liǎojiě le zhège xiàngmù de liúchéng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("简单:jiǎndān", "上:shàng", "按照:Ànzhào", "操作:cāozuò", "的:de", "提示:tíshì", "非常:fēicháng", "屏幕:píngmù"),
        correctAnswer = "按照,屏幕,上,的,提示,操作,非常,简单",
        audioToSpeak = "按照屏幕上的提示操作非常简单。"
    ),
    Exercise(
        id = "u266_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我已经大致了解了这个项目的流程",
        targetPinyin = "Wǒyǐjīng dàzhì liǎojiě le zhège xiàngmù de liúchéng",
        targetTranslation = "Saya sudah memahami garis besar alur proyek ini.",
        dialogueSpeakerText = "按照屏幕上的提示操作非常简单",
        dialogueSpeakerPinyin = "Ànzhào píngmù shàng de tíshì cāozuò fēicháng jiǎndān",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "大致:dàzhì", "流程:liúchéng", "我已经:Wǒyǐjīng", "了:le", "项目:xiàngmù", "了解:liǎojiě", "这个:zhège"),
        correctAnswer = "我已经,大致,了解,了,这个,项目,的,流程",
        audioToSpeak = "我已经大致了解了这个项目的流程。"
    ),
    Exercise(
        id = "u266_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "按照屏幕上的提示操作非常简单",
        targetPinyin = "Ànzhào píngmù shàng de tíshì cāozuò fēicháng jiǎndān",
        targetTranslation = "Mengikuti petunjuk di layar sangat mudah dilakukan.",
        sentenceWithBlank = "____ 屏幕 上 的 提示 操作 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("按照:Ànzhào", "简单:jiǎndān", "上:shàng", "操作:cāozuò"),
        correctAnswer = "按照,简单",
        audioToSpeak = "按照屏幕上的提示操作非常简单。"
    ),
    Exercise(
        id = "u266_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我已经大致了解了这个项目的流程",
        targetPinyin = "Wǒyǐjīng dàzhì liǎojiě le zhège xiàngmù de liúchéng",
        targetTranslation = "Saya sudah memahami garis besar alur proyek ini.",
        sentenceWithBlank = "____ 大致 了解 了 这个 项目 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我已经:Wǒyǐjīng", "流程:liúchéng", "的:de", "大致:dàzhì"),
        correctAnswer = "我已经,流程",
        audioToSpeak = "我已经大致了解了这个项目的流程。"
    ),
    Exercise(
        id = "u266_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暗示",
        targetPinyin = "ànshì",
        targetTranslation = "mengisyaratkan / kode",
        correctAnswer = "mengisyaratkan / kode",
        audioToSpeak = "暗示",
        pictureOptions = listOf(
            PictureOption("u266_s2_p1_p1_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u266_s2_p1_p1_2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u266_s2_p1_p1_4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u266_s2_p1_p1_1", "mengisyaratkan / kode", "", R.drawable.art_work_computer, true)
        )
    ),
    Exercise(
        id = "u266_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提示",
        targetPinyin = "tíshì",
        targetTranslation = "petunjuk / notifikasi",
        correctAnswer = "petunjuk / notifikasi",
        audioToSpeak = "提示",
        pictureOptions = listOf(
            PictureOption("u266_s2_p1_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u266_s2_p1_p2_1", "petunjuk / notifikasi", "", R.drawable.art_search_magnifier, true),
            PictureOption("u266_s2_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u266_s2_p1_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u266_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前提",
        targetPinyin = "qiántí",
        targetTranslation = "syarat utama / premis",
        correctAnswer = "syarat utama / premis",
        audioToSpeak = "前提",
        pictureOptions = listOf(
            PictureOption("u266_s2_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u266_s2_p1_q3_pc1_opt2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u266_s2_p1_q3_pc1_opt3", "syarat utama / premis", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u266_s2_p1_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u266_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假设",
        targetPinyin = "jiǎshè",
        targetTranslation = "andaikan / hipotesis",
        correctAnswer = "andaikan / hipotesis",
        audioToSpeak = "假设",
        pictureOptions = listOf(
            PictureOption("u266_s2_p1_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u266_s2_p1_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u266_s2_p1_q3_pc2_opt4", "andaikan / hipotesis", "", R.drawable.art_two_friends, true),
            PictureOption("u266_s2_p1_q3_pc2_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u266_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u266_s2_p1_q3_1", "暗示", "ànshì", "mengisyaratkan / kode"),
            MatchPairItem("u266_s2_p1_q3_2", "提示", "tíshì", "petunjuk / notifikasi"),
            MatchPairItem("u266_s2_p1_q3_3", "前提", "qiántí", "syarat utama / premis"),
            MatchPairItem("u266_s2_p1_q3_4", "假设", "jiǎshè", "andaikan / hipotesis")
        )
    ),
    Exercise(
        id = "u266_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengisyaratkan / kode",
        sentenceWithBlank = "暗示 (________)",
        targetHanzi = "暗示",
        targetPinyin = "ànshì",
        correctAnswer = "anshi",
        keyboardKeys = listOf("a", "n", "s", "h", "i", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "暗示"
    ),
    Exercise(
        id = "u266_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "petunjuk / notifikasi",
        sentenceWithBlank = "提示 (________)",
        targetHanzi = "提示",
        targetPinyin = "tíshì",
        correctAnswer = "tishi",
        keyboardKeys = listOf("t", "i", "s", "h", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "提示"
    ),
    Exercise(
        id = "u266_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "按照 屏幕 上 的 提示 操作 非常 简单",
        targetPinyin = "Ànzhào píngmù shàng de tíshì cāozuò fēicháng jiǎndān",
        targetTranslation = "Mengikuti petunjuk di layar sangat mudah dilakukan.",
        options = listOf(
            "Mengikuti petunjuk di layar sangat mudah dilakukan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mengikuti petunjuk di layar sangat mudah dilakukan.",
        audioToSpeak = "按照屏幕上的提示操作非常简单。"
    ),
    Exercise(
        id = "u266_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我已经 大致 了解 了 这个 项目 的 流程",
        targetPinyin = "Wǒyǐjīng dàzhì liǎojiě le zhège xiàngmù de liúchéng",
        targetTranslation = "Saya sudah memahami garis besar alur proyek ini.",
        options = listOf(
            "Saya sudah memahami garis besar alur proyek ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sudah memahami garis besar alur proyek ini.",
        audioToSpeak = "我已经大致了解了这个项目的流程。"
    ),
    Exercise(
        id = "u266_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "按照 屏幕 上 的 提示 操作 非常 简单",
        targetPinyin = "Ànzhào píngmù shàng de tíshì cāozuò fēicháng jiǎndān",
        targetTranslation = "Mengikuti petunjuk di layar sangat mudah dilakukan.",
        sentenceWithBlank = "Arti dari 「暗示」 adalah ________.",
        options = listOf("mengisyaratkan", "andaikan", "makna", "syarat utama"),
        correctAnswer = "mengisyaratkan",
        audioToSpeak = "按照屏幕上的提示操作非常简单。"
    ),
    Exercise(
        id = "u266_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengikuti petunjuk di layar sangat mudah dilakukan.",
        targetHanzi = "按照 屏幕 上 的 提示 操作 非常 简单",
        targetPinyin = "Ànzhào píngmù shàng de tíshì cāozuò fēicháng jiǎndān",
        wordChips = listOf("简单:jiǎndān", "上:shàng", "按照:Ànzhào", "操作:cāozuò", "的:de", "提示:tíshì", "非常:fēicháng", "屏幕:píngmù"),
        correctAnswer = "按照,屏幕,上,的,提示,操作,非常,简单",
        illustrationRes = 0,
        audioToSpeak = "按照屏幕上的提示操作非常简单。"
    ),
    Exercise(
        id = "u266_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya sudah memahami garis besar alur proyek ini.",
        targetHanzi = "我已经 大致 了解 了 这个 项目 的 流程",
        targetPinyin = "Wǒyǐjīng dàzhì liǎojiě le zhège xiàngmù de liúchéng",
        wordChips = listOf("的:de", "大致:dàzhì", "流程:liúchéng", "我已经:Wǒyǐjīng", "了:le", "项目:xiàngmù", "了解:liǎojiě", "这个:zhège"),
        correctAnswer = "我已经,大致,了解,了,这个,项目,的,流程",
        audioToSpeak = "我已经大致了解了这个项目的流程。"
    )
)

val bab266Stage2Part2Exercises = listOf(
    Exercise(
        id = "u266_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提示",
        targetPinyin = "tíshì",
        targetTranslation = "petunjuk / notifikasi",
        correctAnswer = "petunjuk / notifikasi",
        audioToSpeak = "提示",
        pictureOptions = listOf(
            PictureOption("u266_s2_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u266_s2_p2_p1_1", "petunjuk / notifikasi", "", R.drawable.art_search_magnifier, true),
            PictureOption("u266_s2_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u266_s2_p2_p1_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u266_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大致",
        targetPinyin = "dàzhì",
        targetTranslation = "kira-kira / garis besar",
        correctAnswer = "kira-kira / garis besar",
        audioToSpeak = "大致",
        pictureOptions = listOf(
            PictureOption("u266_s2_p2_p2_1", "kira-kira / garis besar", "", R.drawable.art_tour_travel, true),
            PictureOption("u266_s2_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u266_s2_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u266_s2_p2_p2_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u266_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前提",
        targetPinyin = "qiántí",
        targetTranslation = "syarat utama / premis",
        correctAnswer = "syarat utama / premis",
        audioToSpeak = "前提",
        pictureOptions = listOf(
            PictureOption("u266_s2_p2_q3_pc1_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u266_s2_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u266_s2_p2_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u266_s2_p2_q3_pc1_opt2", "syarat utama / premis", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u266_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假设",
        targetPinyin = "jiǎshè",
        targetTranslation = "andaikan / hipotesis",
        correctAnswer = "andaikan / hipotesis",
        audioToSpeak = "假设",
        pictureOptions = listOf(
            PictureOption("u266_s2_p2_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u266_s2_p2_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u266_s2_p2_q3_pc2_opt4", "andaikan / hipotesis", "", R.drawable.art_two_friends, true),
            PictureOption("u266_s2_p2_q3_pc2_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u266_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u266_s2_p2_q3_1", "提示", "tíshì", "petunjuk / notifikasi"),
            MatchPairItem("u266_s2_p2_q3_2", "大致", "dàzhì", "kira-kira / garis besar"),
            MatchPairItem("u266_s2_p2_q3_3", "前提", "qiántí", "syarat utama / premis"),
            MatchPairItem("u266_s2_p2_q3_4", "假设", "jiǎshè", "andaikan / hipotesis")
        )
    ),
    Exercise(
        id = "u266_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "petunjuk / notifikasi",
        sentenceWithBlank = "提示 (________)",
        targetHanzi = "提示",
        targetPinyin = "tíshì",
        correctAnswer = "tishi",
        keyboardKeys = listOf("t", "i", "s", "h", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "提示"
    ),
    Exercise(
        id = "u266_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kira-kira / garis besar",
        sentenceWithBlank = "大致 (________)",
        targetHanzi = "大致",
        targetPinyin = "dàzhì",
        correctAnswer = "dazhi",
        keyboardKeys = listOf("d", "a", "z", "h", "i", "e", "o", "u", "b", "g", "j", "l"),
        audioToSpeak = "大致"
    ),
    Exercise(
        id = "u266_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 眼神 暗示 我 会议 马上 要 结束了",
        targetPinyin = "Tā yǎnshén ànshì wǒ huìyì mǎshàng yào jiéshùle",
        targetTranslation = "Tatapannya mengisyaratkan bahwa rapat segera berakhir.",
        options = listOf(
            "Tatapannya mengisyaratkan bahwa rapat segera berakhir.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tatapannya mengisyaratkan bahwa rapat segera berakhir.",
        audioToSpeak = "他眼神暗示我会议马上要结束了。"
    ),
    Exercise(
        id = "u266_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "手机 弹出 提示 提醒 我 下午 三点 开会",
        targetPinyin = "Shǒujī tánchū tíshì tíxǐng wǒ xiàwǔ sāndiǎn kāihuì",
        targetTranslation = "Ponsel memunculkan notifikasi pengingat rapat pukul tiga sore.",
        options = listOf(
            "Ponsel memunculkan notifikasi pengingat rapat pukul tiga sore.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ponsel memunculkan notifikasi pengingat rapat pukul tiga sore.",
        audioToSpeak = "手机弹出提示提醒我下午三点开会。"
    ),
    Exercise(
        id = "u266_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 眼神 暗示 我 会议 马上 要 结束了",
        targetPinyin = "Tā yǎnshén ànshì wǒ huìyì mǎshàng yào jiéshùle",
        targetTranslation = "Tatapannya mengisyaratkan bahwa rapat segera berakhir.",
        sentenceWithBlank = "Arti dari 「提示」 adalah ________.",
        options = listOf("makna", "andaikan", "syarat utama", "petunjuk"),
        correctAnswer = "petunjuk",
        audioToSpeak = "他眼神暗示我会议马上要结束了。"
    ),
    Exercise(
        id = "u266_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tatapannya mengisyaratkan bahwa rapat segera berakhir.",
        targetHanzi = "他 眼神 暗示 我 会议 马上 要 结束了",
        targetPinyin = "Tā yǎnshén ànshì wǒ huìyì mǎshàng yào jiéshùle",
        wordChips = listOf("要:yào", "他:Tā", "结束了:jiéshùle", "我:wǒ", "暗示:ànshì", "马上:mǎshàng", "眼神:yǎnshén", "会议:huìyì"),
        correctAnswer = "他,眼神,暗示,我,会议,马上,要,结束了",
        illustrationRes = 0,
        audioToSpeak = "他眼神暗示我会议马上要结束了。"
    ),
    Exercise(
        id = "u266_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ponsel memunculkan notifikasi pengingat rapat pukul tiga sore.",
        targetHanzi = "手机 弹出 提示 提醒 我 下午 三点 开会",
        targetPinyin = "Shǒujī tánchū tíshì tíxǐng wǒ xiàwǔ sāndiǎn kāihuì",
        wordChips = listOf("下午:xiàwǔ", "三点:sāndiǎn", "我:wǒ", "开会:kāihuì", "提示:tíshì", "提醒:tíxǐng", "手机:Shǒujī", "弹出:tánchū"),
        correctAnswer = "手机,弹出,提示,提醒,我,下午,三点,开会",
        audioToSpeak = "手机弹出提示提醒我下午三点开会。"
    )
)
