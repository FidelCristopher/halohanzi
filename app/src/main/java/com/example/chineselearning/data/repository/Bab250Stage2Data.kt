package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 250 - Stage 2: Bendera, Harta Nasional & Kondisi Negara
 * Kosakata: 国旗 (guóqí), 国宝 (guóbǎo), 国情 (guóqíng)
 */

val bab250Stage2Part1Exercises = listOf(
    Exercise(
        id = "u250_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每周一早上学校操场都会升起国旗",
        targetPinyin = "Měizhōuyī zǎoshang xuéxiào cāochǎng dōuhuì shēngqǐ guóqí",
        targetTranslation = "Setiap Senin pagi di lapangan sekolah selalu mengibarkan bendera nasional.",
        dialogueSpeakerText = "可爱的大熊猫是闻名世界的国宝",
        dialogueSpeakerPinyin = "Kě'àide dàxióngmāo shì wénmíng shìjiè de guóbǎo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("早上:zǎoshang", "升起:shēngqǐ", "学校:xuéxiào", "国旗:guóqí", "操场:cāochǎng", "每周一:Měizhōuyī", "都会:dōuhuì"),
        correctAnswer = "每周一,早上,学校,操场,都会,升起,国旗",
        audioToSpeak = "每周一早上学校操场都会升起国旗。"
    ),
    Exercise(
        id = "u250_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "可爱的大熊猫是闻名世界的国宝",
        targetPinyin = "Kě'àide dàxióngmāo shì wénmíng shìjiè de guóbǎo",
        targetTranslation = "Panda raksasa yang lucu adalah harta nasional terkenal di dunia.",
        dialogueSpeakerText = "每周一早上学校操场都会升起国旗",
        dialogueSpeakerPinyin = "Měizhōuyī zǎoshang xuéxiào cāochǎng dōuhuì shēngqǐ guóqí",
        dialogueBlankIsFirst = false,
        wordChips = listOf("世界:shìjiè", "可爱的:Kě'àide", "大熊猫:dàxióngmāo", "的:de", "国宝:guóbǎo", "是:shì", "闻名:wénmíng"),
        correctAnswer = "可爱的,大熊猫,是,闻名,世界,的,国宝",
        audioToSpeak = "可爱的大熊猫是闻名世界的国宝。"
    ),
    Exercise(
        id = "u250_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每周一早上学校操场都会升起国旗",
        targetPinyin = "Měizhōuyī zǎoshang xuéxiào cāochǎng dōuhuì shēngqǐ guóqí",
        targetTranslation = "Setiap Senin pagi di lapangan sekolah selalu mengibarkan bendera nasional.",
        sentenceWithBlank = "____ 早上 学校 操场 都会 升起 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每周一:Měizhōuyī", "国旗:guóqí", "早上:zǎoshang", "升起:shēngqǐ"),
        correctAnswer = "每周一,国旗",
        audioToSpeak = "每周一早上学校操场都会升起国旗。"
    ),
    Exercise(
        id = "u250_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "可爱的大熊猫是闻名世界的国宝",
        targetPinyin = "Kě'àide dàxióngmāo shì wénmíng shìjiè de guóbǎo",
        targetTranslation = "Panda raksasa yang lucu adalah harta nasional terkenal di dunia.",
        sentenceWithBlank = "____ 大熊猫 是 闻名 世界 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("可爱的:Kě'àide", "国宝:guóbǎo", "世界:shìjiè", "大熊猫:dàxióngmāo"),
        correctAnswer = "可爱的,国宝",
        audioToSpeak = "可爱的大熊猫是闻名世界的国宝。"
    ),
    Exercise(
        id = "u250_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国旗",
        targetPinyin = "guóqí",
        targetTranslation = "bendera nasional",
        correctAnswer = "bendera nasional",
        audioToSpeak = "国旗",
        pictureOptions = listOf(
            PictureOption("u250_s2_p1_p1_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u250_s2_p1_p1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u250_s2_p1_p1_4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u250_s2_p1_p1_1", "bendera nasional", "", R.drawable.art_food_rice, true)
        )
    ),
    Exercise(
        id = "u250_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国宝",
        targetPinyin = "guóbǎo",
        targetTranslation = "harta nasional",
        correctAnswer = "harta nasional",
        audioToSpeak = "国宝",
        pictureOptions = listOf(
            PictureOption("u250_s2_p1_p2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u250_s2_p1_p2_1", "harta nasional", "", R.drawable.art_food_rice, true),
            PictureOption("u250_s2_p1_p2_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u250_s2_p1_p2_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u250_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和平",
        targetPinyin = "hépíng",
        targetTranslation = "perdamaian",
        correctAnswer = "perdamaian",
        audioToSpeak = "和平",
        pictureOptions = listOf(
            PictureOption("u250_s2_p1_q3_pc1_opt4", "perdamaian", "", R.drawable.art_work_clipboard, true),
            PictureOption("u250_s2_p1_q3_pc1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u250_s2_p1_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u250_s2_p1_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u250_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和谐",
        targetPinyin = "héxié",
        targetTranslation = "harmonis",
        correctAnswer = "harmonis",
        audioToSpeak = "和谐",
        pictureOptions = listOf(
            PictureOption("u250_s2_p1_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u250_s2_p1_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u250_s2_p1_q3_pc2_opt1", "harmonis", "", R.drawable.art_rel_handshake, true),
            PictureOption("u250_s2_p1_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u250_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u250_s2_p1_q3_1", "国旗", "guóqí", "bendera nasional"),
            MatchPairItem("u250_s2_p1_q3_2", "国宝", "guóbǎo", "harta nasional"),
            MatchPairItem("u250_s2_p1_q3_3", "和平", "hépíng", "perdamaian"),
            MatchPairItem("u250_s2_p1_q3_4", "和谐", "héxié", "harmonis")
        )
    ),
    Exercise(
        id = "u250_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bendera nasional",
        sentenceWithBlank = "国旗 (________)",
        targetHanzi = "国旗",
        targetPinyin = "guóqí",
        correctAnswer = "guoqi",
        keyboardKeys = listOf("g", "u", "o", "q", "i", "a", "e", "b", "d", "h", "j", "l"),
        audioToSpeak = "国旗"
    ),
    Exercise(
        id = "u250_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harta nasional",
        sentenceWithBlank = "国宝 (________)",
        targetHanzi = "国宝",
        targetPinyin = "guóbǎo",
        correctAnswer = "guobao",
        keyboardKeys = listOf("g", "u", "o", "b", "a", "e", "i", "d", "h", "j", "l", "m"),
        audioToSpeak = "国宝"
    ),
    Exercise(
        id = "u250_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每周一 早上 学校 操场 都会 升起 国旗",
        targetPinyin = "Měizhōuyī zǎoshang xuéxiào cāochǎng dōuhuì shēngqǐ guóqí",
        targetTranslation = "Setiap Senin pagi di lapangan sekolah selalu mengibarkan bendera nasional.",
        options = listOf(
            "Setiap Senin pagi di lapangan sekolah selalu mengibarkan bendera nasional.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap Senin pagi di lapangan sekolah selalu mengibarkan bendera nasional.",
        audioToSpeak = "每周一早上学校操场都会升起国旗。"
    ),
    Exercise(
        id = "u250_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "可爱的 大熊猫 是 闻名 世界 的 国宝",
        targetPinyin = "Kě'àide dàxióngmāo shì wénmíng shìjiè de guóbǎo",
        targetTranslation = "Panda raksasa yang lucu adalah harta nasional terkenal di dunia.",
        options = listOf(
            "Panda raksasa yang lucu adalah harta nasional terkenal di dunia.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Panda raksasa yang lucu adalah harta nasional terkenal di dunia.",
        audioToSpeak = "可爱的大熊猫是闻名世界的国宝。"
    ),
    Exercise(
        id = "u250_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每周一 早上 学校 操场 都会 升起 国旗",
        targetPinyin = "Měizhōuyī zǎoshang xuéxiào cāochǎng dōuhuì shēngqǐ guóqí",
        targetTranslation = "Setiap Senin pagi di lapangan sekolah selalu mengibarkan bendera nasional.",
        sentenceWithBlank = "Setiap Senin pagi di lapangan sekolah selalu mengibarkan ________.",
        options = listOf("perdamaian", "bendera nasional", "lembut", "harmonis"),
        correctAnswer = "bendera nasional",
        audioToSpeak = "每周一早上学校操场都会升起国旗。"
    ),
    Exercise(
        id = "u250_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap Senin pagi di lapangan sekolah selalu mengibarkan bendera nasional.",
        targetHanzi = "每周一 早上 学校 操场 都会 升起 国旗",
        targetPinyin = "Měizhōuyī zǎoshang xuéxiào cāochǎng dōuhuì shēngqǐ guóqí",
        wordChips = listOf("早上:zǎoshang", "升起:shēngqǐ", "学校:xuéxiào", "国旗:guóqí", "操场:cāochǎng", "每周一:Měizhōuyī", "都会:dōuhuì"),
        correctAnswer = "每周一,早上,学校,操场,都会,升起,国旗",
        illustrationRes = 0,
        audioToSpeak = "每周一早上学校操场都会升起国旗。"
    ),
    Exercise(
        id = "u250_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Panda raksasa yang lucu adalah harta nasional terkenal di dunia.",
        targetHanzi = "可爱的 大熊猫 是 闻名 世界 的 国宝",
        targetPinyin = "Kě'àide dàxióngmāo shì wénmíng shìjiè de guóbǎo",
        wordChips = listOf("世界:shìjiè", "可爱的:Kě'àide", "大熊猫:dàxióngmāo", "的:de", "国宝:guóbǎo", "是:shì", "闻名:wénmíng"),
        correctAnswer = "可爱的,大熊猫,是,闻名,世界,的,国宝",
        audioToSpeak = "可爱的大熊猫是闻名世界的国宝。"
    )
)

val bab250Stage2Part2Exercises = listOf(
    Exercise(
        id = "u250_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国宝",
        targetPinyin = "guóbǎo",
        targetTranslation = "harta nasional",
        correctAnswer = "harta nasional",
        audioToSpeak = "国宝",
        pictureOptions = listOf(
            PictureOption("u250_s2_p2_p1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u250_s2_p2_p1_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u250_s2_p2_p1_1", "harta nasional", "", R.drawable.art_food_rice, true),
            PictureOption("u250_s2_p2_p1_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u250_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国情",
        targetPinyin = "guóqíng",
        targetTranslation = "kondisi nasional",
        correctAnswer = "kondisi nasional",
        audioToSpeak = "国情",
        pictureOptions = listOf(
            PictureOption("u250_s2_p2_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u250_s2_p2_p2_1", "kondisi nasional", "", R.drawable.art_food_rice, true),
            PictureOption("u250_s2_p2_p2_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u250_s2_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u250_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和平",
        targetPinyin = "hépíng",
        targetTranslation = "perdamaian",
        correctAnswer = "perdamaian",
        audioToSpeak = "和平",
        pictureOptions = listOf(
            PictureOption("u250_s2_p2_q3_pc1_opt3", "perdamaian", "", R.drawable.art_work_clipboard, true),
            PictureOption("u250_s2_p2_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u250_s2_p2_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u250_s2_p2_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u250_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和谐",
        targetPinyin = "héxié",
        targetTranslation = "harmonis",
        correctAnswer = "harmonis",
        audioToSpeak = "和谐",
        pictureOptions = listOf(
            PictureOption("u250_s2_p2_q3_pc2_opt2", "harmonis", "", R.drawable.art_rel_handshake, true),
            PictureOption("u250_s2_p2_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u250_s2_p2_q3_pc2_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u250_s2_p2_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u250_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u250_s2_p2_q3_1", "国宝", "guóbǎo", "harta nasional"),
            MatchPairItem("u250_s2_p2_q3_2", "国情", "guóqíng", "kondisi nasional"),
            MatchPairItem("u250_s2_p2_q3_3", "和平", "hépíng", "perdamaian"),
            MatchPairItem("u250_s2_p2_q3_4", "和谐", "héxié", "harmonis")
        )
    ),
    Exercise(
        id = "u250_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harta nasional",
        sentenceWithBlank = "国宝 (________)",
        targetHanzi = "国宝",
        targetPinyin = "guóbǎo",
        correctAnswer = "guobao",
        keyboardKeys = listOf("g", "u", "o", "b", "a", "e", "i", "d", "h", "j", "l", "m"),
        audioToSpeak = "国宝"
    ),
    Exercise(
        id = "u250_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kondisi nasional",
        sentenceWithBlank = "国情 (________)",
        targetHanzi = "国情",
        targetPinyin = "guóqíng",
        correctAnswer = "guoqing",
        keyboardKeys = listOf("g", "u", "o", "q", "i", "n", "a", "e", "b", "d", "h", "j"),
        audioToSpeak = "国情"
    ),
    Exercise(
        id = "u250_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "制定 发展 规划要 结合 本国 的 实际 国情",
        targetPinyin = "Zhìdìng fāzhǎn guīhuàyào jiéhé běnguó de shíjì guóqíng",
        targetTranslation = "Menyusun rencana pembangunan harus sesuai dengan kondisi nyata negara.",
        options = listOf(
            "Menyusun rencana pembangunan harus sesuai dengan kondisi nyata negara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menyusun rencana pembangunan harus sesuai dengan kondisi nyata negara.",
        audioToSpeak = "制定发展规划要结合本国的实际国情。"
    ),
    Exercise(
        id = "u250_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "广场 上 鲜艳的 国旗 迎风 飘扬",
        targetPinyin = "Guǎngchǎng shàng xiānyànde guóqí yíngfēng piāoyáng",
        targetTranslation = "Bendera nasional yang cerah berkibar tertiup angin di alun-alun.",
        options = listOf(
            "Bendera nasional yang cerah berkibar tertiup angin di alun-alun.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bendera nasional yang cerah berkibar tertiup angin di alun-alun.",
        audioToSpeak = "广场上鲜艳的国旗迎风飘扬。"
    ),
    Exercise(
        id = "u250_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "制定 发展 规划要 结合 本国 的 实际 国情",
        targetPinyin = "Zhìdìng fāzhǎn guīhuàyào jiéhé běnguó de shíjì guóqíng",
        targetTranslation = "Menyusun rencana pembangunan harus sesuai dengan kondisi nyata negara.",
        sentenceWithBlank = "Arti dari 「国宝」 adalah ________.",
        options = listOf("harmonis", "lembut", "perdamaian", "harta nasional"),
        correctAnswer = "harta nasional",
        audioToSpeak = "制定发展规划要结合本国的实际国情。"
    ),
    Exercise(
        id = "u250_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menyusun rencana pembangunan harus sesuai dengan kondisi nyata negara.",
        targetHanzi = "制定 发展 规划要 结合 本国 的 实际 国情",
        targetPinyin = "Zhìdìng fāzhǎn guīhuàyào jiéhé běnguó de shíjì guóqíng",
        wordChips = listOf("的:de", "制定:Zhìdìng", "国情:guóqíng", "实际:shíjì", "发展:fāzhǎn", "本国:běnguó", "规划要:guīhuàyào", "结合:jiéhé"),
        correctAnswer = "制定,发展,规划要,结合,本国,的,实际,国情",
        illustrationRes = 0,
        audioToSpeak = "制定发展规划要结合本国的实际国情。"
    ),
    Exercise(
        id = "u250_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bendera nasional yang cerah berkibar tertiup angin di alun-alun.",
        targetHanzi = "广场 上 鲜艳的 国旗 迎风 飘扬",
        targetPinyin = "Guǎngchǎng shàng xiānyànde guóqí yíngfēng piāoyáng",
        wordChips = listOf("广场:Guǎngchǎng", "迎风:yíngfēng", "鲜艳的:xiānyànde", "国旗:guóqí", "上:shàng", "飘扬:piāoyáng"),
        correctAnswer = "广场,上,鲜艳的,国旗,迎风,飘扬",
        audioToSpeak = "广场上鲜艳的国旗迎风飘扬。"
    )
)
