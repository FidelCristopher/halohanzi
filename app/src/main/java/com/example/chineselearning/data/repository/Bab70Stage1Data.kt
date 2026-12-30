package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab70Stage1Part1Exercises = listOf(
    Exercise(
        id = "u70_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她是一名教师。",
        targetPinyin = "Tā shì yīmíng jiàoshī.",
        targetTranslation = "Dia adalah seorang guru.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("教师。:jiàoshī.", "一名:yīmíng", "她:Tā", "是:shì"),
        correctAnswer = "她,是,一名,教师。",
        audioToSpeak = "她是一名教师。"
    ),
    Exercise(
        id = "u70_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "教练很严格。",
        targetPinyin = "Jiàoliàn hěn yángé.",
        targetTranslation = "Pelatihnya sangat disiplin.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("严格。:yángé.", "很:hěn", "教练:Jiàoliàn"),
        correctAnswer = "教练,很,严格。",
        audioToSpeak = "教练很严格。"
    ),
    Exercise(
        id = "u70_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她是一名教师。",
        targetPinyin = "Tā shì yīmíng jiàoshī.",
        targetTranslation = "Dia adalah seorang guru.",
        sentenceWithBlank = "____ 是 一名 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "教师。:jiàoshī.", "一名:yīmíng", "是:shì"),
        correctAnswer = "她,教师。",
        audioToSpeak = "她是一名教师。"
    ),
    Exercise(
        id = "u70_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "教练很严格。",
        targetPinyin = "Jiàoliàn hěn yángé.",
        targetTranslation = "Pelatihnya sangat disiplin.",
        sentenceWithBlank = "____ 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("教练:Jiàoliàn", "严格。:yángé.", "很:hěn", "教师。:jiàoshī."),
        correctAnswer = "教练,严格。",
        audioToSpeak = "教练很严格。"
    ),
    Exercise(
        id = "u70_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教师",
        targetPinyin = "jiàoshī",
        targetTranslation = "Guru / pendidik",
        correctAnswer = "Guru / pendidik",
        audioToSpeak = "教师",
        pictureOptions = listOf(
            PictureOption("u70_s1_p1_opt1_1", "Guru / pendidik", "", R.drawable.art_person_guru, true),
            PictureOption("u70_s1_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u70_s1_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u70_s1_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u70_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教练",
        targetPinyin = "jiàoliàn",
        targetTranslation = "Pelatih",
        correctAnswer = "Pelatih",
        audioToSpeak = "教练",
        pictureOptions = listOf(
            PictureOption("u70_s1_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u70_s1_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u70_s1_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u70_s1_p1_opt2_1", "Pelatih", "", R.drawable.art_person_guru, true)
        )
    ),

    Exercise(
        id = "u70_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "课程",
        targetPinyin = "kèchéng",
        targetTranslation = "Kurikulum / mata kuliah",
        correctAnswer = "Kurikulum / mata kuliah",
        audioToSpeak = "课程",
        pictureOptions = listOf(
            PictureOption("u70_s1_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u70_s1_p1_q3_pc1_opt1", "Kurikulum / mata kuliah", "", R.drawable.art_edu_classroom, true),
            PictureOption("u70_s1_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u70_s1_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u70_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s1_p1_m3_1", "教师", "jiàoshī", "Guru / pendidik"),
            MatchPairItem("u70_s1_p1_m3_2", "教练", "jiàoliàn", "Pelatih"),
            MatchPairItem("u70_s1_p1_m3_3", "课程", "kèchéng", "Kurikulum / mata kuliah")
        )
    ),

    Exercise(
        id = "u70_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Guru / pendidik",
        sentenceWithBlank = "教师 (________)",
        targetHanzi = "教师",
        targetPinyin = "jiàoshī",
        correctAnswer = "jiaoshi",
        keyboardKeys = listOf("j", "i", "a", "o", "s", "h", "e", "u", "n", "g", "t", "l"),
        audioToSpeak = "教师"
    ),

    Exercise(
        id = "u70_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pelatih",
        sentenceWithBlank = "教练 (________)",
        targetHanzi = "教练",
        targetPinyin = "jiàoliàn",
        correctAnswer = "jiaolian",
        keyboardKeys = listOf("j", "i", "a", "o", "l", "n", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "教练"
    ),

    Exercise(
        id = "u70_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 是 一名 教师。",
        targetPinyin = "Tā shì yīmíng jiàoshī.",
        targetTranslation = "Dia adalah seorang guru.",
        correctAnswer = "Dia adalah seorang guru.",
        audioToSpeak = "她是一名教师。",
        options = listOf(
            "Dia adalah seorang guru.",
            "Kalau ada kesulitan cari polisi.",
            "Kakak laki-lakinya seorang pengacara.",
            "Besok saya pergi ke kedutaan mengurus visa."
        )
    ),

    Exercise(
        id = "u70_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "教练 很 严格。",
        targetPinyin = "Jiàoliàn hěn yángé.",
        targetTranslation = "Pelatihnya sangat disiplin.",
        correctAnswer = "Pelatihnya sangat disiplin.",
        illustrationRes = 0,
        audioToSpeak = "教练很严格。",
        options = listOf(
            "Pelatihnya sangat disiplin.",
            "Besok saya pergi ke kedutaan mengurus visa.",
            "Pengacara itu telah membantu banyak orang.",
            "Dia adalah penyanyi terkenal."
        )
    ),

    Exercise(
        id = "u70_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia adalah seorang guru.",
        targetHanzi = "她 是 一名 教师。",
        targetPinyin = "Tā shì yīmíng jiàoshī.",
        wordChips = listOf("教师。:jiàoshī.", "一名:yīmíng", "她:Tā", "是:shì"),
        correctAnswer = "她,是,一名,教师。",
        illustrationRes = 0,
        audioToSpeak = "她是一名教师。"
    ),

    Exercise(
        id = "u70_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelatihnya sangat disiplin.",
        targetHanzi = "教练 很 严格。",
        targetPinyin = "Jiàoliàn hěn yángé.",
        wordChips = listOf("严格。:yángé.", "很:hěn", "教练:Jiàoliàn"),
        correctAnswer = "教练,很,严格。",
        audioToSpeak = "教练很严格。"
    )
)

val bab70Stage1Part2Exercises = listOf(
    Exercise(
        id = "u70_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教练",
        targetPinyin = "jiàoliàn",
        targetTranslation = "Pelatih",
        correctAnswer = "Pelatih",
        audioToSpeak = "教练",
        pictureOptions = listOf(
            PictureOption("u70_s1_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u70_s1_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u70_s1_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u70_s1_p2_opt1_1", "Pelatih", "", R.drawable.art_person_guru, true)
        )
    ),

    Exercise(
        id = "u70_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "课程",
        targetPinyin = "kèchéng",
        targetTranslation = "Kurikulum / mata kuliah",
        correctAnswer = "Kurikulum / mata kuliah",
        audioToSpeak = "课程",
        pictureOptions = listOf(
            PictureOption("u70_s1_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u70_s1_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u70_s1_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u70_s1_p2_opt2_1", "Kurikulum / mata kuliah", "", R.drawable.art_edu_classroom, true)
        )
    ),

    Exercise(
        id = "u70_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教师",
        targetPinyin = "jiàoshī",
        targetTranslation = "Guru / pendidik",
        correctAnswer = "Guru / pendidik",
        audioToSpeak = "教师",
        pictureOptions = listOf(
            PictureOption("u70_s1_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u70_s1_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u70_s1_p2_q3_pc1_opt4", "Guru / pendidik", "", R.drawable.art_person_guru, true),
            PictureOption("u70_s1_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u70_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s1_p2_m3_1", "教师", "jiàoshī", "Guru / pendidik"),
            MatchPairItem("u70_s1_p2_m3_2", "教练", "jiàoliàn", "Pelatih"),
            MatchPairItem("u70_s1_p2_m3_3", "课程", "kèchéng", "Kurikulum / mata kuliah")
        )
    ),

    Exercise(
        id = "u70_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pelatih",
        sentenceWithBlank = "教练 (________)",
        targetHanzi = "教练",
        targetPinyin = "jiàoliàn",
        correctAnswer = "jiaolian",
        keyboardKeys = listOf("j", "i", "a", "o", "l", "n", "e", "u", "g", "h", "s", "t"),
        audioToSpeak = "教练"
    ),

    Exercise(
        id = "u70_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kurikulum / mata kuliah",
        sentenceWithBlank = "课程 (________)",
        targetHanzi = "课程",
        targetPinyin = "kèchéng",
        correctAnswer = "kecheng",
        keyboardKeys = listOf("k", "e", "c", "h", "n", "g", "a", "i", "o", "u", "s", "t"),
        audioToSpeak = "课程"
    ),

    Exercise(
        id = "u70_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这学期 的 课程 安排 很 满。",
        targetPinyin = "Zhèxuéqī de kèchéng ānpái hěn mǎn.",
        targetTranslation = "Jadwal mata kuliah semester ini sangat padat.",
        correctAnswer = "Jadwal mata kuliah semester ini sangat padat.",
        audioToSpeak = "这学期的课程安排很满。",
        options = listOf(
            "Jadwal mata kuliah semester ini sangat padat.",
            "Kakak laki-lakinya seorang pengacara.",
            "Besok saya pergi ke kedutaan mengurus visa.",
            "Pengacara itu telah membantu banyak orang."
        )
    ),

    Exercise(
        id = "u70_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "足球 教练 每天 带 我们 练习。",
        targetPinyin = "Zúqiú jiàoliàn měitiān dài wǒmen liànxí.",
        targetTranslation = "Pelatih sepak bola melatih kami setiap hari.",
        correctAnswer = "Pelatih sepak bola melatih kami setiap hari.",
        illustrationRes = 0,
        audioToSpeak = "足球教练每天带我们练习。",
        options = listOf(
            "Pelatih sepak bola melatih kami setiap hari.",
            "Pengacara itu telah membantu banyak orang.",
            "Dia adalah penyanyi terkenal.",
            "Wartawan sedang mewawancarainya."
        )
    ),

    Exercise(
        id = "u70_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jadwal mata kuliah semester ini sangat padat.",
        targetHanzi = "这学期 的 课程 安排 很 满。",
        targetPinyin = "Zhèxuéqī de kèchéng ānpái hěn mǎn.",
        wordChips = listOf("很:hěn", "课程:kèchéng", "安排:ānpái", "的:de", "满。:mǎn.", "这学期:Zhèxuéqī"),
        correctAnswer = "这学期,的,课程,安排,很,满。",
        illustrationRes = 0,
        audioToSpeak = "这学期的课程安排很满。"
    ),

    Exercise(
        id = "u70_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelatih sepak bola melatih kami setiap hari.",
        targetHanzi = "足球 教练 每天 带 我们 练习。",
        targetPinyin = "Zúqiú jiàoliàn měitiān dài wǒmen liànxí.",
        wordChips = listOf("练习。:liànxí.", "每天:měitiān", "我们:wǒmen", "教练:jiàoliàn", "足球:Zúqiú", "带:dài"),
        correctAnswer = "足球,教练,每天,带,我们,练习。",
        audioToSpeak = "足球教练每天带我们练习。"
    )
)
