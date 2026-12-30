package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab228Stage6Part1Exercises = listOf(
    Exercise(
        id = "u228_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每天早晨朗读十分钟课文对语感很有帮助",
        targetPinyin = "Měitiān zǎochén lǎngdú shífēnzhōng kèwén duì yǔgǎn hěn yǒu bāngzhù",
        targetTranslation = "Membaca nyaring teks sepuluh menit tiap pagi sangat membantu rasa bahasa.",
        dialogueSpeakerText = "她们从小学起就是亲密无间的好朋友",
        dialogueSpeakerPinyin = "Tāmen cóng xiǎoxué qǐ jiùshì qīnmì wújiàn de hǎo péngyou",
        dialogueBlankIsFirst = true,
        wordChips = listOf("语感:yǔgǎn", "早晨:zǎochén", "有:yǒu", "帮助:bāngzhù", "每天:Měitiān", "朗读:lǎngdú", "十分钟:shífēnzhōng", "课文:kèwén", "很:hěn", "对:duì"),
        correctAnswer = "每天,早晨,朗读,十分钟,课文,对,语感,很,有,帮助",
        audioToSpeak = "每天早晨朗读十分钟课文对语感很有帮助"
    ),
    Exercise(
        id = "u228_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她们从小学起就是亲密无间的好朋友",
        targetPinyin = "Tāmen cóng xiǎoxué qǐ jiùshì qīnmì wújiàn de hǎo péngyou",
        targetTranslation = "Mereka sejak SD adalah sahabat yang sangat akrab.",
        dialogueSpeakerText = "每天早晨朗读十分钟课文对语感很有帮助",
        dialogueSpeakerPinyin = "Měitiān zǎochén lǎngdú shífēnzhōng kèwén duì yǔgǎn hěn yǒu bāngzhù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "就是:jiùshì", "她们:Tāmen", "朋友:péngyou", "无间:wújiàn", "起:qǐ", "好:hǎo", "小学:xiǎoxué", "从:cóng", "亲密:qīnmì"),
        correctAnswer = "她们,从,小学,起,就是,亲密,无间,的,好,朋友",
        audioToSpeak = "她们从小学起就是亲密无间的好朋友"
    ),
    Exercise(
        id = "u228_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每天早晨朗读十分钟课文对语感很有帮助",
        targetPinyin = "Měitiān zǎochén lǎngdú shífēnzhōng kèwén duì yǔgǎn hěn yǒu bāngzhù",
        targetTranslation = "Membaca nyaring teks sepuluh menit tiap pagi sangat membantu rasa bahasa.",
        sentenceWithBlank = "____ 早晨 朗读 十分钟 课文 对 语感 很 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每天:Měitiān", "帮助:bāngzhù", "语感:yǔgǎn", "早晨:zǎochén"),
        correctAnswer = "每天,帮助",
        audioToSpeak = "每天早晨朗读十分钟课文对语感很有帮助"
    ),
    Exercise(
        id = "u228_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她们从小学起就是亲密无间的好朋友",
        targetPinyin = "Tāmen cóng xiǎoxué qǐ jiùshì qīnmì wújiàn de hǎo péngyou",
        targetTranslation = "Mereka sejak SD adalah sahabat yang sangat akrab.",
        sentenceWithBlank = "____ 从 小学 起 就是 亲密 无间 的 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她们:Tāmen", "朋友:péngyou", "的:de", "就是:jiùshì"),
        correctAnswer = "她们,朋友",
        audioToSpeak = "她们从小学起就是亲密无间的好朋友"
    ),
    Exercise(
        id = "u228_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朗读",
        targetPinyin = "lǎngdú",
        targetTranslation = "membaca nyaring",
        correctAnswer = "membaca nyaring",
        audioToSpeak = "朗读",
        pictureOptions = listOf(
            PictureOption("u228_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u228_s6_p1_opt1_1", "membaca nyaring", "", R.drawable.art_body_mouth, true),
            PictureOption("u228_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u228_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u228_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲密",
        targetPinyin = "qīnmì",
        targetTranslation = "akrab / erat",
        correctAnswer = "akrab / erat",
        audioToSpeak = "亲密",
        pictureOptions = listOf(
            PictureOption("u228_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u228_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u228_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u228_s6_p1_opt2_1", "akrab / erat", "", R.drawable.art_rel_couple, true)
        )
    ),

    Exercise(
        id = "u228_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "铜",
        targetPinyin = "tóng",
        targetTranslation = "tembaga",
        correctAnswer = "tembaga",
        audioToSpeak = "铜",
        pictureOptions = listOf(
            PictureOption("u228_s6_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u228_s6_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u228_s6_p1_q3_pc1_opt1", "tembaga", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u228_s6_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u228_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u228_s6_p1_m3_1", "朗读", "lǎngdú", "membaca nyaring"),
            MatchPairItem("u228_s6_p1_m3_2", "亲密", "qīnmì", "akrab / erat"),
            MatchPairItem("u228_s6_p1_m3_3", "铜", "tóng", "tembaga")
        )
    ),

    Exercise(
        id = "u228_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membaca nyaring",
        sentenceWithBlank = "朗读 (________)",
        targetHanzi = "朗读",
        targetPinyin = "lǎngdú",
        correctAnswer = "langdu",
        keyboardKeys = listOf("l", "a", "n", "g", "d", "u", "e", "i", "o", "h", "s", "t"),
        audioToSpeak = "朗读"
    ),

    Exercise(
        id = "u228_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akrab / erat",
        sentenceWithBlank = "亲密 (________)",
        targetHanzi = "亲密",
        targetPinyin = "qīnmì",
        correctAnswer = "qinmi",
        keyboardKeys = listOf("q", "i", "n", "m", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "亲密"
    ),

    Exercise(
        id = "u228_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 早晨 朗读 十分钟 课文 对 语感 很 有 帮助",
        targetPinyin = "Měitiān zǎochén lǎngdú shífēnzhōng kèwén duì yǔgǎn hěn yǒu bāngzhù",
        targetTranslation = "Membaca nyaring teks sepuluh menit tiap pagi sangat membantu rasa bahasa.",
        correctAnswer = "Membaca nyaring teks sepuluh menit tiap pagi sangat membantu rasa bahasa.",
        audioToSpeak = "每天早晨朗读十分钟课文对语感很有帮助",
        options = listOf(
            "Membaca nyaring teks sepuluh menit tiap pagi sangat membantu rasa bahasa.",
            "Koper besar ini melebihi ukuran, perlu masuk bagasi pesawat.",
            "Kulit kenari sangat keras perlu dibuka dengan penjepit.",
            "Sebelum check-in bagasi harap keluarkan powerbank untuk dibawa ke kabin."
        )
    ),

    Exercise(
        id = "u228_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她们 从 小学 起 就是 亲密 无间 的 好 朋友",
        targetPinyin = "Tāmen cóng xiǎoxué qǐ jiùshì qīnmì wújiàn de hǎo péngyou",
        targetTranslation = "Mereka sejak SD adalah sahabat yang sangat akrab.",
        correctAnswer = "Mereka sejak SD adalah sahabat yang sangat akrab.",
        illustrationRes = 0,
        audioToSpeak = "她们从小学起就是亲密无间的好朋友",
        options = listOf(
            "Mereka sejak SD adalah sahabat yang sangat akrab.",
            "Membaca nyaring teks sepuluh menit tiap pagi sangat membantu rasa bahasa.",
            "Museum memamerkan banyak artefak perunggu kuno yang indah.",
            "Dia membacakan cerita pengantar tidur dengan suara lembut."
        )
    ),

    Exercise(
        id = "u228_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Membaca nyaring teks sepuluh menit tiap pagi sangat membantu rasa bahasa.",
        targetHanzi = "每天 早晨 朗读 十分钟 课文 对 语感 很 有 帮助",
        targetPinyin = "Měitiān zǎochén lǎngdú shífēnzhōng kèwén duì yǔgǎn hěn yǒu bāngzhù",
        wordChips = listOf("语感:yǔgǎn", "早晨:zǎochén", "有:yǒu", "帮助:bāngzhù", "每天:Měitiān", "朗读:lǎngdú", "十分钟:shífēnzhōng", "课文:kèwén", "很:hěn", "对:duì"),
        correctAnswer = "每天,早晨,朗读,十分钟,课文,对,语感,很,有,帮助",
        illustrationRes = 0,
        audioToSpeak = "每天早晨朗读十分钟课文对语感很有帮助"
    ),

    Exercise(
        id = "u228_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mereka sejak SD adalah sahabat yang sangat akrab.",
        targetHanzi = "她们 从 小学 起 就是 亲密 无间 的 好 朋友",
        targetPinyin = "Tāmen cóng xiǎoxué qǐ jiùshì qīnmì wújiàn de hǎo péngyou",
        wordChips = listOf("的:de", "就是:jiùshì", "她们:Tāmen", "朋友:péngyou", "无间:wújiàn", "起:qǐ", "好:hǎo", "小学:xiǎoxué", "从:cóng", "亲密:qīnmì"),
        correctAnswer = "她们,从,小学,起,就是,亲密,无间,的,好,朋友",
        audioToSpeak = "她们从小学起就是亲密无间的好朋友"
    )
)

val bab228Stage6Part2Exercises = listOf(
    Exercise(
        id = "u228_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲密",
        targetPinyin = "qīnmì",
        targetTranslation = "akrab / erat",
        correctAnswer = "akrab / erat",
        audioToSpeak = "亲密",
        pictureOptions = listOf(
            PictureOption("u228_s6_p2_opt1_1", "akrab / erat", "", R.drawable.art_rel_couple, true),
            PictureOption("u228_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u228_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u228_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u228_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "铜",
        targetPinyin = "tóng",
        targetTranslation = "tembaga",
        correctAnswer = "tembaga",
        audioToSpeak = "铜",
        pictureOptions = listOf(
            PictureOption("u228_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u228_s6_p2_opt2_1", "tembaga", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u228_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u228_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u228_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朗读",
        targetPinyin = "lǎngdú",
        targetTranslation = "membaca nyaring",
        correctAnswer = "membaca nyaring",
        audioToSpeak = "朗读",
        pictureOptions = listOf(
            PictureOption("u228_s6_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u228_s6_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u228_s6_p2_q3_pc1_opt1", "membaca nyaring", "", R.drawable.art_body_mouth, true),
            PictureOption("u228_s6_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u228_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u228_s6_p2_m3_1", "朗读", "lǎngdú", "membaca nyaring"),
            MatchPairItem("u228_s6_p2_m3_2", "亲密", "qīnmì", "akrab / erat"),
            MatchPairItem("u228_s6_p2_m3_3", "铜", "tóng", "tembaga")
        )
    ),

    Exercise(
        id = "u228_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akrab / erat",
        sentenceWithBlank = "亲密 (________)",
        targetHanzi = "亲密",
        targetPinyin = "qīnmì",
        correctAnswer = "qinmi",
        keyboardKeys = listOf("q", "i", "n", "m", "a", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "亲密"
    ),

    Exercise(
        id = "u228_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tembaga",
        sentenceWithBlank = "铜 (________)",
        targetHanzi = "铜",
        targetPinyin = "tóng",
        correctAnswer = "tong",
        keyboardKeys = listOf("t", "o", "n", "g", "a", "e", "i", "u", "h", "s", "l", "m"),
        audioToSpeak = "铜"
    ),

    Exercise(
        id = "u228_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "博物馆 里 展出 了 许多 精美 的 古代 青 铜 器",
        targetPinyin = "Bówùguǎn lǐ zhǎnchū le xǔduō jīngměi de gǔdài qīng tóng qì",
        targetTranslation = "Museum memamerkan banyak artefak perunggu kuno yang indah.",
        correctAnswer = "Museum memamerkan banyak artefak perunggu kuno yang indah.",
        audioToSpeak = "博物馆里展出了许多精美的古代青铜器",
        options = listOf(
            "Museum memamerkan banyak artefak perunggu kuno yang indah.",
            "Kulit kenari sangat keras perlu dibuka dengan penjepit.",
            "Sebelum check-in bagasi harap keluarkan powerbank untuk dibawa ke kabin.",
            "Selama liburan musim panas dia kerja paruh waktu di kafe melatih diri."
        )
    ),

    Exercise(
        id = "u228_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 用 温柔 的 声音 给 孩子们 朗读 睡前 故事",
        targetPinyin = "Tā yòng wēnróu de shēngyīn gěi háizimen lǎngdú shuìqián gùshi",
        targetTranslation = "Dia membacakan cerita pengantar tidur dengan suara lembut.",
        correctAnswer = "Dia membacakan cerita pengantar tidur dengan suara lembut.",
        illustrationRes = 0,
        audioToSpeak = "她用温柔的声音给孩子们朗读睡前故事",
        options = listOf(
            "Dia membacakan cerita pengantar tidur dengan suara lembut.",
            "Mereka sejak SD adalah sahabat yang sangat akrab.",
            "Museum memamerkan banyak artefak perunggu kuno yang indah.",
            "Musim panas sekeluarga kami berlibur ke sebuah pulau indah."
        )
    ),

    Exercise(
        id = "u228_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Museum memamerkan banyak artefak perunggu kuno yang indah.",
        targetHanzi = "博物馆 里 展出 了 许多 精美 的 古代 青 铜 器",
        targetPinyin = "Bówùguǎn lǐ zhǎnchū le xǔduō jīngměi de gǔdài qīng tóng qì",
        wordChips = listOf("许多:xǔduō", "的:de", "古代:gǔdài", "展出:zhǎnchū", "器:qì", "铜:tóng", "了:le", "精美:jīngměi", "青:qīng", "博物馆:Bówùguǎn", "里:lǐ"),
        correctAnswer = "博物馆,里,展出,了,许多,精美,的,古代,青,铜,器",
        illustrationRes = 0,
        audioToSpeak = "博物馆里展出了许多精美的古代青铜器"
    ),

    Exercise(
        id = "u228_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia membacakan cerita pengantar tidur dengan suara lembut.",
        targetHanzi = "她 用 温柔 的 声音 给 孩子们 朗读 睡前 故事",
        targetPinyin = "Tā yòng wēnróu de shēngyīn gěi háizimen lǎngdú shuìqián gùshi",
        wordChips = listOf("温柔:wēnróu", "用:yòng", "睡前:shuìqián", "故事:gùshi", "孩子们:háizimen", "的:de", "给:gěi", "声音:shēngyīn", "她:Tā", "朗读:lǎngdú"),
        correctAnswer = "她,用,温柔,的,声音,给,孩子们,朗读,睡前,故事",
        audioToSpeak = "她用温柔的声音给孩子们朗读睡前故事"
    )
)
