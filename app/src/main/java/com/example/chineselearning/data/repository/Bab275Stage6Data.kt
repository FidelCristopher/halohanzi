package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 275 - Stage 6: Baik...Maupun, Sanggup & Bulir
 * Kosakata: 也好 (yěhǎo), 得了 (déle), 粒 (lì)
 */

val bab275Stage6Part1Exercises = listOf(
    Exercise(
        id = "u275_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "喝茶也好喝咖啡也好只要开心就行",
        targetPinyin = "Hēchá yěhǎo hē kāfēi yěhǎo zhǐyào kāixīn jiùxíng",
        targetTranslation = "Minum teh boleh, minum kopi juga boleh, asal senang saja.",
        dialogueSpeakerText = "这份菜分量不多我一个人吃得了",
        dialogueSpeakerPinyin = "Zhèfèn cài fènliàng bùduō wǒ yígèrén chī déle",
        dialogueBlankIsFirst = true,
        wordChips = listOf("也好:yěhǎo", "咖啡:kāfēi", "只要:zhǐyào", "喝茶:Hēchá", "就行:jiùxíng", "也好:yěhǎo", "喝:hē", "开心:kāixīn"),
        correctAnswer = "喝茶,也好,喝,咖啡,也好,只要,开心,就行",
        audioToSpeak = "喝茶也好喝咖啡也好只要开心就行。"
    ),
    Exercise(
        id = "u275_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这份菜分量不多我一个人吃得了",
        targetPinyin = "Zhèfèn cài fènliàng bùduō wǒ yígèrén chī déle",
        targetTranslation = "Porsi masakan ini tidak banyak, saya sendirian sanggup menghabiskannya.",
        dialogueSpeakerText = "喝茶也好喝咖啡也好只要开心就行",
        dialogueSpeakerPinyin = "Hēchá yěhǎo hē kāfēi yěhǎo zhǐyào kāixīn jiùxíng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吃:chī", "分量:fènliàng", "不多:bùduō", "得了:déle", "菜:cài", "我:wǒ", "一个人:yígèrén", "这份:Zhèfèn"),
        correctAnswer = "这份,菜,分量,不多,我,一个人,吃,得了",
        audioToSpeak = "这份菜分量不多我一个人吃得了。"
    ),
    Exercise(
        id = "u275_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "喝茶也好喝咖啡也好只要开心就行",
        targetPinyin = "Hēchá yěhǎo hē kāfēi yěhǎo zhǐyào kāixīn jiùxíng",
        targetTranslation = "Minum teh boleh, minum kopi juga boleh, asal senang saja.",
        sentenceWithBlank = "____ 也好 喝 咖啡 也好 只要 开心 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("喝茶:Hēchá", "就行:jiùxíng", "也好:yěhǎo", "咖啡:kāfēi"),
        correctAnswer = "喝茶,就行",
        audioToSpeak = "喝茶也好喝咖啡也好只要开心就行。"
    ),
    Exercise(
        id = "u275_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这份菜分量不多我一个人吃得了",
        targetPinyin = "Zhèfèn cài fènliàng bùduō wǒ yígèrén chī déle",
        targetTranslation = "Porsi masakan ini tidak banyak, saya sendirian sanggup menghabiskannya.",
        sentenceWithBlank = "____ 菜 分量 不多 我 一个人 吃 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这份:Zhèfèn", "得了:déle", "吃:chī", "分量:fènliàng"),
        correctAnswer = "这份,得了",
        audioToSpeak = "这份菜分量不多我一个人吃得了。"
    ),
    Exercise(
        id = "u275_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "也好",
        targetPinyin = "yěhǎo",
        targetTranslation = "baik... maupun... / boleh juga",
        correctAnswer = "baik... maupun... / boleh juga",
        audioToSpeak = "也好",
        pictureOptions = listOf(
            PictureOption("u275_s6_p1_p1_1", "baik... maupun... / boleh juga", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u275_s6_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u275_s6_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u275_s6_p1_p1_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u275_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得了",
        targetPinyin = "déle",
        targetTranslation = "sanggup / bisa dilakukan",
        correctAnswer = "sanggup / bisa dilakukan",
        audioToSpeak = "得了",
        pictureOptions = listOf(
            PictureOption("u275_s6_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u275_s6_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u275_s6_p1_p2_1", "sanggup / bisa dilakukan", "", R.drawable.art_edu_study, true),
            PictureOption("u275_s6_p1_p2_3", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u275_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精通",
        targetPinyin = "jīngtōng",
        targetTranslation = "menguasai dengan mahir",
        correctAnswer = "menguasai dengan mahir",
        audioToSpeak = "精通",
        pictureOptions = listOf(
            PictureOption("u275_s6_p1_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u275_s6_p1_q3_pc1_opt1", "menguasai dengan mahir", "", R.drawable.art_edu_study, true),
            PictureOption("u275_s6_p1_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u275_s6_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u275_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一贯",
        targetPinyin = "yíguàn",
        targetTranslation = "konsisten / selalu",
        correctAnswer = "konsisten / selalu",
        audioToSpeak = "一贯",
        pictureOptions = listOf(
            PictureOption("u275_s6_p1_q3_pc2_opt1", "konsisten / selalu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u275_s6_p1_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u275_s6_p1_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u275_s6_p1_q3_pc2_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u275_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u275_s6_p1_q3_1", "也好", "yěhǎo", "baik... maupun... / boleh juga"),
            MatchPairItem("u275_s6_p1_q3_2", "得了", "déle", "sanggup / bisa dilakukan"),
            MatchPairItem("u275_s6_p1_q3_3", "精通", "jīngtōng", "menguasai dengan mahir"),
            MatchPairItem("u275_s6_p1_q3_4", "一贯", "yíguàn", "konsisten / selalu")
        )
    ),
    Exercise(
        id = "u275_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baik... maupun... / boleh juga",
        sentenceWithBlank = "也好 (________)",
        targetHanzi = "也好",
        targetPinyin = "yěhǎo",
        correctAnswer = "yehao",
        keyboardKeys = listOf("y", "e", "h", "a", "o", "i", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "也好"
    ),
    Exercise(
        id = "u275_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sanggup / bisa dilakukan",
        sentenceWithBlank = "得了 (________)",
        targetHanzi = "得了",
        targetPinyin = "déle",
        correctAnswer = "dele",
        keyboardKeys = listOf("d", "e", "l", "a", "i", "o", "u", "b", "g", "h", "j", "m"),
        audioToSpeak = "得了"
    ),
    Exercise(
        id = "u275_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "喝茶 也好 喝 咖啡 也好 只要 开心 就行",
        targetPinyin = "Hēchá yěhǎo hē kāfēi yěhǎo zhǐyào kāixīn jiùxíng",
        targetTranslation = "Minum teh boleh, minum kopi juga boleh, asal senang saja.",
        options = listOf(
            "Minum teh boleh, minum kopi juga boleh, asal senang saja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Minum teh boleh, minum kopi juga boleh, asal senang saja.",
        audioToSpeak = "喝茶也好喝咖啡也好只要开心就行。"
    ),
    Exercise(
        id = "u275_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这份 菜 分量 不多 我 一个人 吃 得了",
        targetPinyin = "Zhèfèn cài fènliàng bùduō wǒ yígèrén chī déle",
        targetTranslation = "Porsi masakan ini tidak banyak, saya sendirian sanggup menghabiskannya.",
        options = listOf(
            "Porsi masakan ini tidak banyak, saya sendirian sanggup menghabiskannya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Porsi masakan ini tidak banyak, saya sendirian sanggup menghabiskannya.",
        audioToSpeak = "这份菜分量不多我一个人吃得了。"
    ),
    Exercise(
        id = "u275_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "喝茶 也好 喝 咖啡 也好 只要 开心 就行",
        targetPinyin = "Hēchá yěhǎo hē kāfēi yěhǎo zhǐyào kāixīn jiùxíng",
        targetTranslation = "Minum teh boleh, minum kopi juga boleh, asal senang saja.",
        sentenceWithBlank = "Arti dari 「也好」 adalah ________.",
        options = listOf("tingkatan", "menguasai dengan mahir", "konsisten", "baik... maupun..."),
        correctAnswer = "baik... maupun...",
        audioToSpeak = "喝茶也好喝咖啡也好只要开心就行。"
    ),
    Exercise(
        id = "u275_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Minum teh boleh, minum kopi juga boleh, asal senang saja.",
        targetHanzi = "喝茶 也好 喝 咖啡 也好 只要 开心 就行",
        targetPinyin = "Hēchá yěhǎo hē kāfēi yěhǎo zhǐyào kāixīn jiùxíng",
        wordChips = listOf("也好:yěhǎo", "咖啡:kāfēi", "只要:zhǐyào", "喝茶:Hēchá", "就行:jiùxíng", "也好:yěhǎo", "喝:hē", "开心:kāixīn"),
        correctAnswer = "喝茶,也好,喝,咖啡,也好,只要,开心,就行",
        illustrationRes = 0,
        audioToSpeak = "喝茶也好喝咖啡也好只要开心就行。"
    ),
    Exercise(
        id = "u275_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Porsi masakan ini tidak banyak, saya sendirian sanggup menghabiskannya.",
        targetHanzi = "这份 菜 分量 不多 我 一个人 吃 得了",
        targetPinyin = "Zhèfèn cài fènliàng bùduō wǒ yígèrén chī déle",
        wordChips = listOf("吃:chī", "分量:fènliàng", "不多:bùduō", "得了:déle", "菜:cài", "我:wǒ", "一个人:yígèrén", "这份:Zhèfèn"),
        correctAnswer = "这份,菜,分量,不多,我,一个人,吃,得了",
        audioToSpeak = "这份菜分量不多我一个人吃得了。"
    )
)

val bab275Stage6Part2Exercises = listOf(
    Exercise(
        id = "u275_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得了",
        targetPinyin = "déle",
        targetTranslation = "sanggup / bisa dilakukan",
        correctAnswer = "sanggup / bisa dilakukan",
        audioToSpeak = "得了",
        pictureOptions = listOf(
            PictureOption("u275_s6_p2_p1_1", "sanggup / bisa dilakukan", "", R.drawable.art_tour_travel, true),
            PictureOption("u275_s6_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u275_s6_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u275_s6_p2_p1_3", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u275_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "粒",
        targetPinyin = "lì",
        targetTranslation = "butir / bulir",
        correctAnswer = "butir / bulir",
        audioToSpeak = "粒",
        pictureOptions = listOf(
            PictureOption("u275_s6_p2_p2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u275_s6_p2_p2_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u275_s6_p2_p2_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u275_s6_p2_p2_1", "butir / bulir", "", R.drawable.art_food_rice, true)
        )
    ),
    Exercise(
        id = "u275_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精通",
        targetPinyin = "jīngtōng",
        targetTranslation = "menguasai dengan mahir",
        correctAnswer = "menguasai dengan mahir",
        audioToSpeak = "精通",
        pictureOptions = listOf(
            PictureOption("u275_s6_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u275_s6_p2_q3_pc1_opt1", "menguasai dengan mahir", "", R.drawable.art_edu_study, true),
            PictureOption("u275_s6_p2_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u275_s6_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u275_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一贯",
        targetPinyin = "yíguàn",
        targetTranslation = "konsisten / selalu",
        correctAnswer = "konsisten / selalu",
        audioToSpeak = "一贯",
        pictureOptions = listOf(
            PictureOption("u275_s6_p2_q3_pc2_opt3", "konsisten / selalu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u275_s6_p2_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u275_s6_p2_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u275_s6_p2_q3_pc2_opt4", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u275_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u275_s6_p2_q3_1", "得了", "déle", "sanggup / bisa dilakukan"),
            MatchPairItem("u275_s6_p2_q3_2", "粒", "lì", "butir / bulir"),
            MatchPairItem("u275_s6_p2_q3_3", "精通", "jīngtōng", "menguasai dengan mahir"),
            MatchPairItem("u275_s6_p2_q3_4", "一贯", "yíguàn", "konsisten / selalu")
        )
    ),
    Exercise(
        id = "u275_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sanggup / bisa dilakukan",
        sentenceWithBlank = "得了 (________)",
        targetHanzi = "得了",
        targetPinyin = "déle",
        correctAnswer = "dele",
        keyboardKeys = listOf("d", "e", "l", "a", "i", "o", "u", "b", "g", "h", "j", "m"),
        audioToSpeak = "得了"
    ),
    Exercise(
        id = "u275_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "butir / bulir",
        sentenceWithBlank = "粒 (________)",
        targetHanzi = "粒",
        targetPinyin = "lì",
        correctAnswer = "li",
        keyboardKeys = listOf("l", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "粒"
    ),
    Exercise(
        id = "u275_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "碗里 的每 一粒 米饭 都要 珍惜 别 浪费",
        targetPinyin = "Wǎnlǐ deměi yílì mǐfàn dōuyào zhēnxī bié làngfèi",
        targetTranslation = "Setiap butir nasi di mangkuk harus dihargai, jangan dibuang.",
        options = listOf(
            "Setiap butir nasi di mangkuk harus dihargai, jangan dibuang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap butir nasi di mangkuk harus dihargai, jangan dibuang.",
        audioToSpeak = "碗里的每一粒米饭都要珍惜别浪费。"
    ),
    Exercise(
        id = "u275_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这些 任务 今天 下午 五点前 绝对 做 得了",
        targetPinyin = "Zhèxiē rènwu jīntiān xiàwǔ wǔdiǎnqián juéduì zuò déle",
        targetTranslation = "Tugas-tugas ini pasti sanggup diselesaikan sebelum jam lima sore ini.",
        options = listOf(
            "Tugas-tugas ini pasti sanggup diselesaikan sebelum jam lima sore ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tugas-tugas ini pasti sanggup diselesaikan sebelum jam lima sore ini.",
        audioToSpeak = "这些任务今天下午五点前绝对做得了。"
    ),
    Exercise(
        id = "u275_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "碗里 的每 一粒 米饭 都要 珍惜 别 浪费",
        targetPinyin = "Wǎnlǐ deměi yílì mǐfàn dōuyào zhēnxī bié làngfèi",
        targetTranslation = "Setiap butir nasi di mangkuk harus dihargai, jangan dibuang.",
        sentenceWithBlank = "Arti dari 「得了」 adalah ________.",
        options = listOf("konsisten", "sanggup", "tingkatan", "menguasai dengan mahir"),
        correctAnswer = "sanggup",
        audioToSpeak = "碗里的每一粒米饭都要珍惜别浪费。"
    ),
    Exercise(
        id = "u275_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap butir nasi di mangkuk harus dihargai, jangan dibuang.",
        targetHanzi = "碗里 的每 一粒 米饭 都要 珍惜 别 浪费",
        targetPinyin = "Wǎnlǐ deměi yílì mǐfàn dōuyào zhēnxī bié làngfèi",
        wordChips = listOf("米饭:mǐfàn", "珍惜:zhēnxī", "都要:dōuyào", "浪费:làngfèi", "碗里:Wǎnlǐ", "一粒:yílì", "的每:deměi", "别:bié"),
        correctAnswer = "碗里,的每,一粒,米饭,都要,珍惜,别,浪费",
        illustrationRes = 0,
        audioToSpeak = "碗里的每一粒米饭都要珍惜别浪费。"
    ),
    Exercise(
        id = "u275_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tugas-tugas ini pasti sanggup diselesaikan sebelum jam lima sore ini.",
        targetHanzi = "这些 任务 今天 下午 五点前 绝对 做 得了",
        targetPinyin = "Zhèxiē rènwu jīntiān xiàwǔ wǔdiǎnqián juéduì zuò déle",
        wordChips = listOf("做:zuò", "五点前:wǔdiǎnqián", "绝对:juéduì", "下午:xiàwǔ", "得了:déle", "今天:jīntiān", "这些:Zhèxiē", "任务:rènwu"),
        correctAnswer = "这些,任务,今天,下午,五点前,绝对,做,得了",
        audioToSpeak = "这些任务今天下午五点前绝对做得了。"
    )
)
