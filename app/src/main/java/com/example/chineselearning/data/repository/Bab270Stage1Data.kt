package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 270 - Stage 1: Mengoptimalkan, Evolusi & Sangat Besar
 * Kosakata: 优化 (yōuhuà), 进化 (jìnhuà), 庞大 (pángdà)
 */

val bab270Stage1Part1Exercises = listOf(
    Exercise(
        id = "u270_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "技术团队不断优化软件的运行速度",
        targetPinyin = "Jìshù tuánduì búduàn yōuhuà ruǎnjiàn de yùnxíng sùdù",
        targetTranslation = "Tim teknis terus mengoptimalkan kecepatan jalan aplikasi.",
        dialogueSpeakerText = "自然博物馆介绍了生物漫长的进化过程",
        dialogueSpeakerPinyin = "Zìrán bówùguǎn jièshàole shēngwù mànchángde jìnhuà guòchéng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("运行:yùnxíng", "优化:yōuhuà", "软件:ruǎnjiàn", "的:de", "技术:Jìshù", "速度:sùdù", "团队:tuánduì", "不断:búduàn"),
        correctAnswer = "技术,团队,不断,优化,软件,的,运行,速度",
        audioToSpeak = "技术团队不断优化软件的运行速度。"
    ),
    Exercise(
        id = "u270_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "自然博物馆介绍了生物漫长的进化过程",
        targetPinyin = "Zìrán bówùguǎn jièshàole shēngwù mànchángde jìnhuà guòchéng",
        targetTranslation = "Museum alam menjelaskan proses evolusi makhluk hidup yang panjang.",
        dialogueSpeakerText = "技术团队不断优化软件的运行速度",
        dialogueSpeakerPinyin = "Jìshù tuánduì búduàn yōuhuà ruǎnjiàn de yùnxíng sùdù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("博物馆:bówùguǎn", "进化:jìnhuà", "漫长的:mànchángde", "生物:shēngwù", "自然:Zìrán", "过程:guòchéng", "介绍了:jièshàole"),
        correctAnswer = "自然,博物馆,介绍了,生物,漫长的,进化,过程",
        audioToSpeak = "自然博物馆介绍了生物漫长的进化过程。"
    ),
    Exercise(
        id = "u270_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "技术团队不断优化软件的运行速度",
        targetPinyin = "Jìshù tuánduì búduàn yōuhuà ruǎnjiàn de yùnxíng sùdù",
        targetTranslation = "Tim teknis terus mengoptimalkan kecepatan jalan aplikasi.",
        sentenceWithBlank = "____ 团队 不断 优化 软件 的 运行 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("技术:Jìshù", "速度:sùdù", "运行:yùnxíng", "优化:yōuhuà"),
        correctAnswer = "技术,速度",
        audioToSpeak = "技术团队不断优化软件的运行速度。"
    ),
    Exercise(
        id = "u270_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "自然博物馆介绍了生物漫长的进化过程",
        targetPinyin = "Zìrán bówùguǎn jièshàole shēngwù mànchángde jìnhuà guòchéng",
        targetTranslation = "Museum alam menjelaskan proses evolusi makhluk hidup yang panjang.",
        sentenceWithBlank = "____ 博物馆 介绍了 生物 漫长的 进化 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("自然:Zìrán", "过程:guòchéng", "博物馆:bówùguǎn", "进化:jìnhuà"),
        correctAnswer = "自然,过程",
        audioToSpeak = "自然博物馆介绍了生物漫长的进化过程。"
    ),
    Exercise(
        id = "u270_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优化",
        targetPinyin = "yōuhuà",
        targetTranslation = "mengoptimalkan",
        correctAnswer = "mengoptimalkan",
        audioToSpeak = "优化",
        pictureOptions = listOf(
            PictureOption("u270_s1_p1_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u270_s1_p1_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u270_s1_p1_p1_1", "mengoptimalkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u270_s1_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u270_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进化",
        targetPinyin = "jìnhuà",
        targetTranslation = "evolusi / berkembang maju",
        correctAnswer = "evolusi / berkembang maju",
        audioToSpeak = "进化",
        pictureOptions = listOf(
            PictureOption("u270_s1_p1_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u270_s1_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u270_s1_p1_p2_1", "evolusi / berkembang maju", "", R.drawable.art_gram_future, true),
            PictureOption("u270_s1_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u270_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "庞大",
        targetPinyin = "pángdà",
        targetTranslation = "sangat besar / masif",
        correctAnswer = "sangat besar / masif",
        audioToSpeak = "庞大",
        pictureOptions = listOf(
            PictureOption("u270_s1_p1_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u270_s1_p1_q3_pc1_opt4", "sangat besar / masif", "", R.drawable.art_two_friends, true),
            PictureOption("u270_s1_p1_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u270_s1_p1_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u270_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挫折",
        targetPinyin = "cuòzhé",
        targetTranslation = "kegagalan / rintangan",
        correctAnswer = "kegagalan / rintangan",
        audioToSpeak = "挫折",
        pictureOptions = listOf(
            PictureOption("u270_s1_p1_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u270_s1_p1_q3_pc2_opt2", "kegagalan / rintangan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u270_s1_p1_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u270_s1_p1_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u270_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u270_s1_p1_q3_1", "优化", "yōuhuà", "mengoptimalkan"),
            MatchPairItem("u270_s1_p1_q3_2", "进化", "jìnhuà", "evolusi / berkembang maju"),
            MatchPairItem("u270_s1_p1_q3_3", "庞大", "pángdà", "sangat besar / masif"),
            MatchPairItem("u270_s1_p1_q3_4", "挫折", "cuòzhé", "kegagalan / rintangan")
        )
    ),
    Exercise(
        id = "u270_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengoptimalkan",
        sentenceWithBlank = "优化 (________)",
        targetHanzi = "优化",
        targetPinyin = "yōuhuà",
        correctAnswer = "youhua",
        keyboardKeys = listOf("y", "o", "u", "h", "a", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "优化"
    ),
    Exercise(
        id = "u270_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "evolusi / berkembang maju",
        sentenceWithBlank = "进化 (________)",
        targetHanzi = "进化",
        targetPinyin = "jìnhuà",
        correctAnswer = "jinhua",
        keyboardKeys = listOf("j", "i", "n", "h", "u", "a", "e", "o", "b", "d", "g", "l"),
        audioToSpeak = "进化"
    ),
    Exercise(
        id = "u270_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "技术 团队 不断 优化 软件 的 运行 速度",
        targetPinyin = "Jìshù tuánduì búduàn yōuhuà ruǎnjiàn de yùnxíng sùdù",
        targetTranslation = "Tim teknis terus mengoptimalkan kecepatan jalan aplikasi.",
        options = listOf(
            "Tim teknis terus mengoptimalkan kecepatan jalan aplikasi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tim teknis terus mengoptimalkan kecepatan jalan aplikasi.",
        audioToSpeak = "技术团队不断优化软件的运行速度。"
    ),
    Exercise(
        id = "u270_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "自然 博物馆 介绍了 生物 漫长的 进化 过程",
        targetPinyin = "Zìrán bówùguǎn jièshàole shēngwù mànchángde jìnhuà guòchéng",
        targetTranslation = "Museum alam menjelaskan proses evolusi makhluk hidup yang panjang.",
        options = listOf(
            "Museum alam menjelaskan proses evolusi makhluk hidup yang panjang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Museum alam menjelaskan proses evolusi makhluk hidup yang panjang.",
        audioToSpeak = "自然博物馆介绍了生物漫长的进化过程。"
    ),
    Exercise(
        id = "u270_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "技术 团队 不断 优化 软件 的 运行 速度",
        targetPinyin = "Jìshù tuánduì búduàn yōuhuà ruǎnjiàn de yùnxíng sùdù",
        targetTranslation = "Tim teknis terus mengoptimalkan kecepatan jalan aplikasi.",
        sentenceWithBlank = "Tim teknis terus ________ kecepatan jalan aplikasi.",
        options = listOf("kegagalan", "mengoptimalkan", "evolusi", "sangat besar"),
        correctAnswer = "mengoptimalkan",
        audioToSpeak = "技术团队不断优化软件的运行速度。"
    ),
    Exercise(
        id = "u270_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim teknis terus mengoptimalkan kecepatan jalan aplikasi.",
        targetHanzi = "技术 团队 不断 优化 软件 的 运行 速度",
        targetPinyin = "Jìshù tuánduì búduàn yōuhuà ruǎnjiàn de yùnxíng sùdù",
        wordChips = listOf("运行:yùnxíng", "优化:yōuhuà", "软件:ruǎnjiàn", "的:de", "技术:Jìshù", "速度:sùdù", "团队:tuánduì", "不断:búduàn"),
        correctAnswer = "技术,团队,不断,优化,软件,的,运行,速度",
        illustrationRes = 0,
        audioToSpeak = "技术团队不断优化软件的运行速度。"
    ),
    Exercise(
        id = "u270_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Museum alam menjelaskan proses evolusi makhluk hidup yang panjang.",
        targetHanzi = "自然 博物馆 介绍了 生物 漫长的 进化 过程",
        targetPinyin = "Zìrán bówùguǎn jièshàole shēngwù mànchángde jìnhuà guòchéng",
        wordChips = listOf("博物馆:bówùguǎn", "进化:jìnhuà", "漫长的:mànchángde", "生物:shēngwù", "自然:Zìrán", "过程:guòchéng", "介绍了:jièshàole"),
        correctAnswer = "自然,博物馆,介绍了,生物,漫长的,进化,过程",
        audioToSpeak = "自然博物馆介绍了生物漫长的进化过程。"
    )
)

val bab270Stage1Part2Exercises = listOf(
    Exercise(
        id = "u270_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "进化",
        targetPinyin = "jìnhuà",
        targetTranslation = "evolusi / berkembang maju",
        correctAnswer = "evolusi / berkembang maju",
        audioToSpeak = "进化",
        pictureOptions = listOf(
            PictureOption("u270_s1_p2_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u270_s1_p2_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u270_s1_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u270_s1_p2_p1_1", "evolusi / berkembang maju", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u270_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "庞大",
        targetPinyin = "pángdà",
        targetTranslation = "sangat besar / masif",
        correctAnswer = "sangat besar / masif",
        audioToSpeak = "庞大",
        pictureOptions = listOf(
            PictureOption("u270_s1_p2_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u270_s1_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u270_s1_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u270_s1_p2_p2_1", "sangat besar / masif", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u270_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "优化",
        targetPinyin = "yōuhuà",
        targetTranslation = "mengoptimalkan",
        correctAnswer = "mengoptimalkan",
        audioToSpeak = "优化",
        pictureOptions = listOf(
            PictureOption("u270_s1_p2_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u270_s1_p2_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u270_s1_p2_q3_pc1_opt1", "mengoptimalkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u270_s1_p2_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u270_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挫折",
        targetPinyin = "cuòzhé",
        targetTranslation = "kegagalan / rintangan",
        correctAnswer = "kegagalan / rintangan",
        audioToSpeak = "挫折",
        pictureOptions = listOf(
            PictureOption("u270_s1_p2_q3_pc2_opt4", "kegagalan / rintangan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u270_s1_p2_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u270_s1_p2_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u270_s1_p2_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u270_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u270_s1_p2_q3_1", "进化", "jìnhuà", "evolusi / berkembang maju"),
            MatchPairItem("u270_s1_p2_q3_2", "庞大", "pángdà", "sangat besar / masif"),
            MatchPairItem("u270_s1_p2_q3_3", "优化", "yōuhuà", "mengoptimalkan"),
            MatchPairItem("u270_s1_p2_q3_4", "挫折", "cuòzhé", "kegagalan / rintangan")
        )
    ),
    Exercise(
        id = "u270_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "evolusi / berkembang maju",
        sentenceWithBlank = "进化 (________)",
        targetHanzi = "进化",
        targetPinyin = "jìnhuà",
        correctAnswer = "jinhua",
        keyboardKeys = listOf("j", "i", "n", "h", "u", "a", "e", "o", "b", "d", "g", "l"),
        audioToSpeak = "进化"
    ),
    Exercise(
        id = "u270_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sangat besar / masif",
        sentenceWithBlank = "庞大 (________)",
        targetHanzi = "庞大",
        targetPinyin = "pángdà",
        correctAnswer = "pangda",
        keyboardKeys = listOf("p", "a", "n", "g", "d", "e", "i", "o", "u", "b", "h", "j"),
        audioToSpeak = "庞大"
    ),
    Exercise(
        id = "u270_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 城市 拥有 非常 庞大 的 地铁 网络",
        targetPinyin = "Zhèzuò chéngshì yōngyǒu fēicháng pángdà de dìtiě wǎngluò",
        targetTranslation = "Kota ini memiliki jaringan kereta bawah tanah yang sangat besar.",
        options = listOf(
            "Kota ini memiliki jaringan kereta bawah tanah yang sangat besar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kota ini memiliki jaringan kereta bawah tanah yang sangat besar.",
        audioToSpeak = "这座城市拥有非常庞大的地铁网络。"
    ),
    Exercise(
        id = "u270_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "优化 每天 的 作息 安排 让 效率 更高",
        targetPinyin = "Yōuhuà měitiān de zuòxī ānpái ràng xiàolǜ gènggāo",
        targetTranslation = "Mengoptimalkan jadwal harian membuat efisiensi lebih tinggi.",
        options = listOf(
            "Mengoptimalkan jadwal harian membuat efisiensi lebih tinggi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mengoptimalkan jadwal harian membuat efisiensi lebih tinggi.",
        audioToSpeak = "优化每天的作息安排让效率更高。"
    ),
    Exercise(
        id = "u270_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这座 城市 拥有 非常 庞大 的 地铁 网络",
        targetPinyin = "Zhèzuò chéngshì yōngyǒu fēicháng pángdà de dìtiě wǎngluò",
        targetTranslation = "Kota ini memiliki jaringan kereta bawah tanah yang sangat besar.",
        sentenceWithBlank = "Arti dari 「进化」 adalah ________.",
        options = listOf("evolusi", "sangat besar", "kegagalan", "mengoptimalkan"),
        correctAnswer = "evolusi",
        audioToSpeak = "这座城市拥有非常庞大的地铁网络。"
    ),
    Exercise(
        id = "u270_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kota ini memiliki jaringan kereta bawah tanah yang sangat besar.",
        targetHanzi = "这座 城市 拥有 非常 庞大 的 地铁 网络",
        targetPinyin = "Zhèzuò chéngshì yōngyǒu fēicháng pángdà de dìtiě wǎngluò",
        wordChips = listOf("的:de", "地铁:dìtiě", "非常:fēicháng", "拥有:yōngyǒu", "这座:Zhèzuò", "城市:chéngshì", "庞大:pángdà", "网络:wǎngluò"),
        correctAnswer = "这座,城市,拥有,非常,庞大,的,地铁,网络",
        illustrationRes = 0,
        audioToSpeak = "这座城市拥有非常庞大的地铁网络。"
    ),
    Exercise(
        id = "u270_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mengoptimalkan jadwal harian membuat efisiensi lebih tinggi.",
        targetHanzi = "优化 每天 的 作息 安排 让 效率 更高",
        targetPinyin = "Yōuhuà měitiān de zuòxī ānpái ràng xiàolǜ gènggāo",
        wordChips = listOf("的:de", "更高:gènggāo", "让:ràng", "优化:Yōuhuà", "效率:xiàolǜ", "作息:zuòxī", "安排:ānpái", "每天:měitiān"),
        correctAnswer = "优化,每天,的,作息,安排,让,效率,更高",
        audioToSpeak = "优化每天的作息安排让效率更高。"
    )
)
