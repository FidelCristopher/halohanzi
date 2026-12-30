package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab193Stage1Part1Exercises = listOf(
    Exercise(
        id = "u193_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "高度自律让她每天都很高效",
        targetPinyin = "Gāodù zìlǜ ràng tā měitiān dōu hěn gāoxiào",
        targetTranslation = "Disiplin diri yang tinggi membuatnya efisien setiap hari.",
        dialogueSpeakerText = "大家都应该遵守课堂纪律",
        dialogueSpeakerPinyin = "Dàjiā dōu yīnggāi zūnshǒu kètáng jìlǜ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "高度:Gāodù", "都:dōu", "高效:gāoxiào", "让:ràng", "她:tā", "每天:měitiān", "自律:zìlǜ"),
        correctAnswer = "高度,自律,让,她,每天,都,很,高效",
        audioToSpeak = "高度自律让她每天都很高效"
    ),
    Exercise(
        id = "u193_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家都应该遵守课堂纪律",
        targetPinyin = "Dàjiā dōu yīnggāi zūnshǒu kètáng jìlǜ",
        targetTranslation = "Semua orang harus mematuhi tata tertib kelas.",
        dialogueSpeakerText = "高度自律让她每天都很高效",
        dialogueSpeakerPinyin = "Gāodù zìlǜ ràng tā měitiān dōu hěn gāoxiào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("应该:yīnggāi", "遵守:zūnshǒu", "大家:Dàjiā", "课堂:kètáng", "都:dōu", "纪律:jìlǜ"),
        correctAnswer = "大家,都,应该,遵守,课堂,纪律",
        audioToSpeak = "大家都应该遵守课堂纪律"
    ),
    Exercise(
        id = "u193_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "高度自律让她每天都很高效",
        targetPinyin = "Gāodù zìlǜ ràng tā měitiān dōu hěn gāoxiào",
        targetTranslation = "Disiplin diri yang tinggi membuatnya efisien setiap hari.",
        sentenceWithBlank = "____ 自律 让 她 每天 都 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("高度:Gāodù", "高效:gāoxiào", "很:hěn", "都:dōu"),
        correctAnswer = "高度,高效",
        audioToSpeak = "高度自律让她每天都很高效"
    ),
    Exercise(
        id = "u193_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家都应该遵守课堂纪律",
        targetPinyin = "Dàjiā dōu yīnggāi zūnshǒu kètáng jìlǜ",
        targetTranslation = "Semua orang harus mematuhi tata tertib kelas.",
        sentenceWithBlank = "____ 都 应该 遵守 课堂 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "纪律:jìlǜ", "应该:yīnggāi", "遵守:zūnshǒu"),
        correctAnswer = "大家,纪律",
        audioToSpeak = "大家都应该遵守课堂纪律"
    ),
    Exercise(
        id = "u193_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自律",
        targetPinyin = "zìlǜ",
        targetTranslation = "disiplin diri",
        correctAnswer = "disiplin diri",
        audioToSpeak = "自律",
        pictureOptions = listOf(
            PictureOption("u193_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u193_s1_p1_opt1_1", "disiplin diri", "", R.drawable.art_work_clipboard, true),
            PictureOption("u193_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u193_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u193_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纪律",
        targetPinyin = "jìlǜ",
        targetTranslation = "disiplin / tata tertib",
        correctAnswer = "disiplin / tata tertib",
        audioToSpeak = "纪律",
        pictureOptions = listOf(
            PictureOption("u193_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u193_s1_p1_opt2_1", "disiplin / tata tertib", "", R.drawable.art_work_clipboard, true),
            PictureOption("u193_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u193_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u193_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自豪",
        targetPinyin = "zìháo",
        targetTranslation = "bangga",
        correctAnswer = "bangga",
        audioToSpeak = "自豪",
        pictureOptions = listOf(
            PictureOption("u193_s1_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u193_s1_p1_q3_pc1_opt2", "bangga", "", R.drawable.art_eval_trophy, true),
            PictureOption("u193_s1_p1_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u193_s1_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u193_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u193_s1_p1_m3_1", "自律", "zìlǜ", "disiplin diri"),
            MatchPairItem("u193_s1_p1_m3_2", "纪律", "jìlǜ", "disiplin / tata tertib"),
            MatchPairItem("u193_s1_p1_m3_3", "自豪", "zìháo", "bangga")
        )
    ),

    Exercise(
        id = "u193_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "disiplin diri",
        sentenceWithBlank = "自律 (________)",
        targetHanzi = "自律",
        targetPinyin = "zìlǜ",
        correctAnswer = "zilu",
        keyboardKeys = listOf("z", "i", "l", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "自律"
    ),

    Exercise(
        id = "u193_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "disiplin / tata tertib",
        sentenceWithBlank = "纪律 (________)",
        targetHanzi = "纪律",
        targetPinyin = "jìlǜ",
        correctAnswer = "jilu",
        keyboardKeys = listOf("j", "i", "l", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "纪律"
    ),

    Exercise(
        id = "u193_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "高度 自律 让 她 每天 都 很 高效",
        targetPinyin = "Gāodù zìlǜ ràng tā měitiān dōu hěn gāoxiào",
        targetTranslation = "Disiplin diri yang tinggi membuatnya efisien setiap hari.",
        correctAnswer = "Disiplin diri yang tinggi membuatnya efisien setiap hari.",
        audioToSpeak = "高度自律让她每天都很高效",
        options = listOf(
            "Disiplin diri yang tinggi membuatnya efisien setiap hari.",
            "Saat wawancara harus melakukan perkenalan diri singkat.",
            "Sekarang bandara semua punya mesin check-in mandiri.",
            "Dia bertekad melepaskan diri dari kebiasaan buruk begadang."
        )
    ),

    Exercise(
        id = "u193_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 都 应该 遵守 课堂 纪律",
        targetPinyin = "Dàjiā dōu yīnggāi zūnshǒu kètáng jìlǜ",
        targetTranslation = "Semua orang harus mematuhi tata tertib kelas.",
        correctAnswer = "Semua orang harus mematuhi tata tertib kelas.",
        illustrationRes = 0,
        audioToSpeak = "大家都应该遵守课堂纪律",
        options = listOf(
            "Semua orang harus mematuhi tata tertib kelas.",
            "Dia bertekad melepaskan diri dari kebiasaan buruk begadang.",
            "Malam ini ayo kita makan prasmanan seafood.",
            "Udara taman di pagi hari sangat segar."
        )
    ),

    Exercise(
        id = "u193_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Disiplin diri yang tinggi membuatnya efisien setiap hari.",
        targetHanzi = "高度 自律 让 她 每天 都 很 高效",
        targetPinyin = "Gāodù zìlǜ ràng tā měitiān dōu hěn gāoxiào",
        wordChips = listOf("很:hěn", "高度:Gāodù", "都:dōu", "高效:gāoxiào", "让:ràng", "她:tā", "每天:měitiān", "自律:zìlǜ"),
        correctAnswer = "高度,自律,让,她,每天,都,很,高效",
        illustrationRes = 0,
        audioToSpeak = "高度自律让她每天都很高效"
    ),

    Exercise(
        id = "u193_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang harus mematuhi tata tertib kelas.",
        targetHanzi = "大家 都 应该 遵守 课堂 纪律",
        targetPinyin = "Dàjiā dōu yīnggāi zūnshǒu kètáng jìlǜ",
        wordChips = listOf("应该:yīnggāi", "遵守:zūnshǒu", "大家:Dàjiā", "课堂:kètáng", "都:dōu", "纪律:jìlǜ"),
        correctAnswer = "大家,都,应该,遵守,课堂,纪律",
        audioToSpeak = "大家都应该遵守课堂纪律"
    )
)

val bab193Stage1Part2Exercises = listOf(
    Exercise(
        id = "u193_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纪律",
        targetPinyin = "jìlǜ",
        targetTranslation = "disiplin / tata tertib",
        correctAnswer = "disiplin / tata tertib",
        audioToSpeak = "纪律",
        pictureOptions = listOf(
            PictureOption("u193_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u193_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u193_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u193_s1_p2_opt1_1", "disiplin / tata tertib", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u193_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自豪",
        targetPinyin = "zìháo",
        targetTranslation = "bangga",
        correctAnswer = "bangga",
        audioToSpeak = "自豪",
        pictureOptions = listOf(
            PictureOption("u193_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u193_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u193_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u193_s1_p2_opt2_1", "bangga", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u193_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自律",
        targetPinyin = "zìlǜ",
        targetTranslation = "disiplin diri",
        correctAnswer = "disiplin diri",
        audioToSpeak = "自律",
        pictureOptions = listOf(
            PictureOption("u193_s1_p2_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u193_s1_p2_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u193_s1_p2_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u193_s1_p2_q3_pc1_opt4", "disiplin diri", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u193_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u193_s1_p2_m3_1", "自律", "zìlǜ", "disiplin diri"),
            MatchPairItem("u193_s1_p2_m3_2", "纪律", "jìlǜ", "disiplin / tata tertib"),
            MatchPairItem("u193_s1_p2_m3_3", "自豪", "zìháo", "bangga")
        )
    ),

    Exercise(
        id = "u193_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "disiplin / tata tertib",
        sentenceWithBlank = "纪律 (________)",
        targetHanzi = "纪律",
        targetPinyin = "jìlǜ",
        correctAnswer = "jilu",
        keyboardKeys = listOf("j", "i", "l", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "纪律"
    ),

    Exercise(
        id = "u193_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bangga",
        sentenceWithBlank = "自豪 (________)",
        targetHanzi = "自豪",
        targetPinyin = "zìháo",
        correctAnswer = "zihao",
        keyboardKeys = listOf("z", "i", "h", "a", "o", "e", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "自豪"
    ),

    Exercise(
        id = "u193_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "父母 为 她 的 成绩 感到 自豪",
        targetPinyin = "Fùmǔ wèi tā de chéngjì gǎndào zìháo",
        targetTranslation = "Orang tua merasa bangga atas prestasinya.",
        correctAnswer = "Orang tua merasa bangga atas prestasinya.",
        audioToSpeak = "父母为她的成绩感到自豪",
        options = listOf(
            "Orang tua merasa bangga atas prestasinya.",
            "Sekarang bandara semua punya mesin check-in mandiri.",
            "Dia bertekad melepaskan diri dari kebiasaan buruk begadang.",
            "Malam ini ayo kita makan prasmanan seafood."
        )
    ),

    Exercise(
        id = "u193_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "坚持 早睡 早起 需要 很 强 的 自律",
        targetPinyin = "Jiānchí zǎoshuì zǎoqǐ xūyào hěn qiáng de zìlǜ",
        targetTranslation = "Rutin tidur dan bangun pagi butuh disiplin diri yang kuat.",
        correctAnswer = "Rutin tidur dan bangun pagi butuh disiplin diri yang kuat.",
        illustrationRes = 0,
        audioToSpeak = "坚持早睡早起需要很强的自律",
        options = listOf(
            "Rutin tidur dan bangun pagi butuh disiplin diri yang kuat.",
            "Malam ini ayo kita makan prasmanan seafood.",
            "Udara taman di pagi hari sangat segar.",
            "Selama sakit pola makan sebaiknya seringan mungkin."
        )
    ),

    Exercise(
        id = "u193_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Orang tua merasa bangga atas prestasinya.",
        targetHanzi = "父母 为 她 的 成绩 感到 自豪",
        targetPinyin = "Fùmǔ wèi tā de chéngjì gǎndào zìháo",
        wordChips = listOf("为:wèi", "她:tā", "的:de", "成绩:chéngjì", "自豪:zìháo", "感到:gǎndào", "父母:Fùmǔ"),
        correctAnswer = "父母,为,她,的,成绩,感到,自豪",
        illustrationRes = 0,
        audioToSpeak = "父母为她的成绩感到自豪"
    ),

    Exercise(
        id = "u193_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rutin tidur dan bangun pagi butuh disiplin diri yang kuat.",
        targetHanzi = "坚持 早睡 早起 需要 很 强 的 自律",
        targetPinyin = "Jiānchí zǎoshuì zǎoqǐ xūyào hěn qiáng de zìlǜ",
        wordChips = listOf("坚持:Jiānchí", "早起:zǎoqǐ", "强:qiáng", "需要:xūyào", "早睡:zǎoshuì", "很:hěn", "自律:zìlǜ", "的:de"),
        correctAnswer = "坚持,早睡,早起,需要,很,强,的,自律",
        audioToSpeak = "坚持早睡早起需要很强的自律"
    )
)
