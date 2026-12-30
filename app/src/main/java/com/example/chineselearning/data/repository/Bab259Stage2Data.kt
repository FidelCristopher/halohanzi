package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 259 - Stage 2: Opera Tradisional, Komposisi Musik & Tragedi
 * Kosakata: 戏曲 (xìqǔ), 乐曲 (yuèqǔ), 悲剧 (bēijù)
 */

val bab259Stage2Part1Exercises = listOf(
    Exercise(
        id = "u259_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "奶奶非常喜欢在电视上看传统戏曲",
        targetPinyin = "Nǎinai fēicháng xǐhuan zài diànshì shàngkàn chuántǒng xìqǔ",
        targetTranslation = "Nenek sangat suka menonton opera tradisional di televisi.",
        dialogueSpeakerText = "这首轻快的钢琴乐曲听着让人心情舒畅",
        dialogueSpeakerPinyin = "Zhèshǒu qīngkuàide gāngqín yuèqǔ tīngzhe ràngrén xīnqíng shūchàng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("电视:diànshì", "上看:shàngkàn", "在:zài", "传统:chuántǒng", "戏曲:xìqǔ", "非常:fēicháng", "奶奶:Nǎinai", "喜欢:xǐhuan"),
        correctAnswer = "奶奶,非常,喜欢,在,电视,上看,传统,戏曲",
        audioToSpeak = "奶奶非常喜欢在电视上看传统戏曲。"
    ),
    Exercise(
        id = "u259_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这首轻快的钢琴乐曲听着让人心情舒畅",
        targetPinyin = "Zhèshǒu qīngkuàide gāngqín yuèqǔ tīngzhe ràngrén xīnqíng shūchàng",
        targetTranslation = "Alunan musik piano yang ceria ini membuat hati terasa rileks.",
        dialogueSpeakerText = "奶奶非常喜欢在电视上看传统戏曲",
        dialogueSpeakerPinyin = "Nǎinai fēicháng xǐhuan zài diànshì shàngkàn chuántǒng xìqǔ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("让人:ràngrén", "听着:tīngzhe", "心情:xīnqíng", "钢琴:gāngqín", "轻快的:qīngkuàide", "舒畅:shūchàng", "这首:Zhèshǒu", "乐曲:yuèqǔ"),
        correctAnswer = "这首,轻快的,钢琴,乐曲,听着,让人,心情,舒畅",
        audioToSpeak = "这首轻快的钢琴乐曲听着让人心情舒畅。"
    ),
    Exercise(
        id = "u259_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "奶奶非常喜欢在电视上看传统戏曲",
        targetPinyin = "Nǎinai fēicháng xǐhuan zài diànshì shàngkàn chuántǒng xìqǔ",
        targetTranslation = "Nenek sangat suka menonton opera tradisional di televisi.",
        sentenceWithBlank = "____ 非常 喜欢 在 电视 上看 传统 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("奶奶:Nǎinai", "戏曲:xìqǔ", "电视:diànshì", "上看:shàngkàn"),
        correctAnswer = "奶奶,戏曲",
        audioToSpeak = "奶奶非常喜欢在电视上看传统戏曲。"
    ),
    Exercise(
        id = "u259_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这首轻快的钢琴乐曲听着让人心情舒畅",
        targetPinyin = "Zhèshǒu qīngkuàide gāngqín yuèqǔ tīngzhe ràngrén xīnqíng shūchàng",
        targetTranslation = "Alunan musik piano yang ceria ini membuat hati terasa rileks.",
        sentenceWithBlank = "____ 轻快的 钢琴 乐曲 听着 让人 心情 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这首:Zhèshǒu", "舒畅:shūchàng", "让人:ràngrén", "听着:tīngzhe"),
        correctAnswer = "这首,舒畅",
        audioToSpeak = "这首轻快的钢琴乐曲听着让人心情舒畅。"
    ),
    Exercise(
        id = "u259_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "戏曲",
        targetPinyin = "xìqǔ",
        targetTranslation = "opera tradisional Tiongkok",
        correctAnswer = "opera tradisional Tiongkok",
        audioToSpeak = "戏曲",
        pictureOptions = listOf(
            PictureOption("u259_s2_p1_p1_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u259_s2_p1_p1_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u259_s2_p1_p1_1", "opera tradisional Tiongkok", "", R.drawable.art_tour_passport, true),
            PictureOption("u259_s2_p1_p1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u259_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乐曲",
        targetPinyin = "yuèqǔ",
        targetTranslation = "komposisi / alunan musik",
        correctAnswer = "komposisi / alunan musik",
        audioToSpeak = "乐曲",
        pictureOptions = listOf(
            PictureOption("u259_s2_p1_p2_1", "komposisi / alunan musik", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u259_s2_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u259_s2_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u259_s2_p1_p2_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u259_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扮演",
        targetPinyin = "bànyǎn",
        targetTranslation = "memerankan tokoh",
        correctAnswer = "memerankan tokoh",
        audioToSpeak = "扮演",
        pictureOptions = listOf(
            PictureOption("u259_s2_p1_q3_pc1_opt3", "memerankan tokoh", "", R.drawable.art_shop_store, true),
            PictureOption("u259_s2_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u259_s2_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u259_s2_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u259_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主演",
        targetPinyin = "zhǔyǎn",
        targetTranslation = "pemeran utama / membintangi",
        correctAnswer = "pemeran utama / membintangi",
        audioToSpeak = "主演",
        pictureOptions = listOf(
            PictureOption("u259_s2_p1_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u259_s2_p1_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u259_s2_p1_q3_pc2_opt4", "pemeran utama / membintangi", "", R.drawable.art_art_actor, true),
            PictureOption("u259_s2_p1_q3_pc2_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u259_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u259_s2_p1_q3_1", "戏曲", "xìqǔ", "opera tradisional Tiongkok"),
            MatchPairItem("u259_s2_p1_q3_2", "乐曲", "yuèqǔ", "komposisi / alunan musik"),
            MatchPairItem("u259_s2_p1_q3_3", "扮演", "bànyǎn", "memerankan tokoh"),
            MatchPairItem("u259_s2_p1_q3_4", "主演", "zhǔyǎn", "pemeran utama / membintangi")
        )
    ),
    Exercise(
        id = "u259_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "opera tradisional Tiongkok",
        sentenceWithBlank = "戏曲 (________)",
        targetHanzi = "戏曲",
        targetPinyin = "xìqǔ",
        correctAnswer = "xiqu",
        keyboardKeys = listOf("x", "i", "q", "u", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "戏曲"
    ),
    Exercise(
        id = "u259_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "komposisi / alunan musik",
        sentenceWithBlank = "乐曲 (________)",
        targetHanzi = "乐曲",
        targetPinyin = "yuèqǔ",
        correctAnswer = "yuequ",
        keyboardKeys = listOf("y", "u", "e", "q", "a", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "乐曲"
    ),
    Exercise(
        id = "u259_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "奶奶 非常 喜欢 在 电视 上看 传统 戏曲",
        targetPinyin = "Nǎinai fēicháng xǐhuan zài diànshì shàngkàn chuántǒng xìqǔ",
        targetTranslation = "Nenek sangat suka menonton opera tradisional di televisi.",
        options = listOf(
            "Nenek sangat suka menonton opera tradisional di televisi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Nenek sangat suka menonton opera tradisional di televisi.",
        audioToSpeak = "奶奶非常喜欢在电视上看传统戏曲。"
    ),
    Exercise(
        id = "u259_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这首 轻快的 钢琴 乐曲 听着 让人 心情 舒畅",
        targetPinyin = "Zhèshǒu qīngkuàide gāngqín yuèqǔ tīngzhe ràngrén xīnqíng shūchàng",
        targetTranslation = "Alunan musik piano yang ceria ini membuat hati terasa rileks.",
        options = listOf(
            "Alunan musik piano yang ceria ini membuat hati terasa rileks.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Alunan musik piano yang ceria ini membuat hati terasa rileks.",
        audioToSpeak = "这首轻快的钢琴乐曲听着让人心情舒畅。"
    ),
    Exercise(
        id = "u259_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "奶奶 非常 喜欢 在 电视 上看 传统 戏曲",
        targetPinyin = "Nǎinai fēicháng xǐhuan zài diànshì shàngkàn chuántǒng xìqǔ",
        targetTranslation = "Nenek sangat suka menonton opera tradisional di televisi.",
        sentenceWithBlank = "Arti dari 「戏曲」 adalah ________.",
        options = listOf("opera tradisional Tiongkok", "naik ke atas panggung", "memerankan tokoh", "pemeran utama"),
        correctAnswer = "opera tradisional Tiongkok",
        audioToSpeak = "奶奶非常喜欢在电视上看传统戏曲。"
    ),
    Exercise(
        id = "u259_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nenek sangat suka menonton opera tradisional di televisi.",
        targetHanzi = "奶奶 非常 喜欢 在 电视 上看 传统 戏曲",
        targetPinyin = "Nǎinai fēicháng xǐhuan zài diànshì shàngkàn chuántǒng xìqǔ",
        wordChips = listOf("电视:diànshì", "上看:shàngkàn", "在:zài", "传统:chuántǒng", "戏曲:xìqǔ", "非常:fēicháng", "奶奶:Nǎinai", "喜欢:xǐhuan"),
        correctAnswer = "奶奶,非常,喜欢,在,电视,上看,传统,戏曲",
        illustrationRes = 0,
        audioToSpeak = "奶奶非常喜欢在电视上看传统戏曲。"
    ),
    Exercise(
        id = "u259_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Alunan musik piano yang ceria ini membuat hati terasa rileks.",
        targetHanzi = "这首 轻快的 钢琴 乐曲 听着 让人 心情 舒畅",
        targetPinyin = "Zhèshǒu qīngkuàide gāngqín yuèqǔ tīngzhe ràngrén xīnqíng shūchàng",
        wordChips = listOf("让人:ràngrén", "听着:tīngzhe", "心情:xīnqíng", "钢琴:gāngqín", "轻快的:qīngkuàide", "舒畅:shūchàng", "这首:Zhèshǒu", "乐曲:yuèqǔ"),
        correctAnswer = "这首,轻快的,钢琴,乐曲,听着,让人,心情,舒畅",
        audioToSpeak = "这首轻快的钢琴乐曲听着让人心情舒畅。"
    )
)

val bab259Stage2Part2Exercises = listOf(
    Exercise(
        id = "u259_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乐曲",
        targetPinyin = "yuèqǔ",
        targetTranslation = "komposisi / alunan musik",
        correctAnswer = "komposisi / alunan musik",
        audioToSpeak = "乐曲",
        pictureOptions = listOf(
            PictureOption("u259_s2_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u259_s2_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u259_s2_p2_p1_1", "komposisi / alunan musik", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u259_s2_p2_p1_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u259_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "悲剧",
        targetPinyin = "bēijù",
        targetTranslation = "tragedi",
        correctAnswer = "tragedi",
        audioToSpeak = "悲剧",
        pictureOptions = listOf(
            PictureOption("u259_s2_p2_p2_1", "tragedi", "", R.drawable.art_two_friends, true),
            PictureOption("u259_s2_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u259_s2_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u259_s2_p2_p2_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u259_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扮演",
        targetPinyin = "bànyǎn",
        targetTranslation = "memerankan tokoh",
        correctAnswer = "memerankan tokoh",
        audioToSpeak = "扮演",
        pictureOptions = listOf(
            PictureOption("u259_s2_p2_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u259_s2_p2_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u259_s2_p2_q3_pc1_opt2", "memerankan tokoh", "", R.drawable.art_shop_store, true),
            PictureOption("u259_s2_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u259_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主演",
        targetPinyin = "zhǔyǎn",
        targetTranslation = "pemeran utama / membintangi",
        correctAnswer = "pemeran utama / membintangi",
        audioToSpeak = "主演",
        pictureOptions = listOf(
            PictureOption("u259_s2_p2_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u259_s2_p2_q3_pc2_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u259_s2_p2_q3_pc2_opt1", "pemeran utama / membintangi", "", R.drawable.art_art_actor, true),
            PictureOption("u259_s2_p2_q3_pc2_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u259_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u259_s2_p2_q3_1", "乐曲", "yuèqǔ", "komposisi / alunan musik"),
            MatchPairItem("u259_s2_p2_q3_2", "悲剧", "bēijù", "tragedi"),
            MatchPairItem("u259_s2_p2_q3_3", "扮演", "bànyǎn", "memerankan tokoh"),
            MatchPairItem("u259_s2_p2_q3_4", "主演", "zhǔyǎn", "pemeran utama / membintangi")
        )
    ),
    Exercise(
        id = "u259_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "komposisi / alunan musik",
        sentenceWithBlank = "乐曲 (________)",
        targetHanzi = "乐曲",
        targetPinyin = "yuèqǔ",
        correctAnswer = "yuequ",
        keyboardKeys = listOf("y", "u", "e", "q", "a", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "乐曲"
    ),
    Exercise(
        id = "u259_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tragedi",
        sentenceWithBlank = "悲剧 (________)",
        targetHanzi = "悲剧",
        targetPinyin = "bēijù",
        correctAnswer = "beiju",
        keyboardKeys = listOf("b", "e", "i", "j", "u", "a", "o", "d", "g", "h", "l", "m"),
        audioToSpeak = "悲剧"
    ),
    Exercise(
        id = "u259_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "相比 感伤的 悲剧 我更 喜欢 看 轻松 喜剧",
        targetPinyin = "Xiāngbǐ gǎnshāngde bēijù wǒgèng xǐhuan kàn qīngsōng xǐjù",
        targetTranslation = "Dibanding tragedi yang sedih, saya lebih suka menonton komedi ringan.",
        options = listOf(
            "Dibanding tragedi yang sedih, saya lebih suka menonton komedi ringan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dibanding tragedi yang sedih, saya lebih suka menonton komedi ringan.",
        audioToSpeak = "相比感伤的悲剧我更喜欢看轻松喜剧。"
    ),
    Exercise(
        id = "u259_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "京剧 是 中国 最具 代表性 的 戏曲 之一",
        targetPinyin = "Jīngjù shì Zhōngguó zuìjù dàibiǎoxìng de xìqǔ zhīyī",
        targetTranslation = "Opera Beijing adalah salah satu opera tradisional paling ikonik Tiongkok.",
        options = listOf(
            "Opera Beijing adalah salah satu opera tradisional paling ikonik Tiongkok.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Opera Beijing adalah salah satu opera tradisional paling ikonik Tiongkok.",
        audioToSpeak = "京剧是中国最具代表性的戏曲之一。"
    ),
    Exercise(
        id = "u259_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "相比 感伤的 悲剧 我更 喜欢 看 轻松 喜剧",
        targetPinyin = "Xiāngbǐ gǎnshāngde bēijù wǒgèng xǐhuan kàn qīngsōng xǐjù",
        targetTranslation = "Dibanding tragedi yang sedih, saya lebih suka menonton komedi ringan.",
        sentenceWithBlank = "Arti dari 「乐曲」 adalah ________.",
        options = listOf("naik ke atas panggung", "memerankan tokoh", "pemeran utama", "komposisi"),
        correctAnswer = "komposisi",
        audioToSpeak = "相比感伤的悲剧我更喜欢看轻松喜剧。"
    ),
    Exercise(
        id = "u259_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dibanding tragedi yang sedih, saya lebih suka menonton komedi ringan.",
        targetHanzi = "相比 感伤的 悲剧 我更 喜欢 看 轻松 喜剧",
        targetPinyin = "Xiāngbǐ gǎnshāngde bēijù wǒgèng xǐhuan kàn qīngsōng xǐjù",
        wordChips = listOf("轻松:qīngsōng", "看:kàn", "喜剧:xǐjù", "感伤的:gǎnshāngde", "喜欢:xǐhuan", "相比:Xiāngbǐ", "悲剧:bēijù", "我更:wǒgèng"),
        correctAnswer = "相比,感伤的,悲剧,我更,喜欢,看,轻松,喜剧",
        illustrationRes = 0,
        audioToSpeak = "相比感伤的悲剧我更喜欢看轻松喜剧。"
    ),
    Exercise(
        id = "u259_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Opera Beijing adalah salah satu opera tradisional paling ikonik Tiongkok.",
        targetHanzi = "京剧 是 中国 最具 代表性 的 戏曲 之一",
        targetPinyin = "Jīngjù shì Zhōngguó zuìjù dàibiǎoxìng de xìqǔ zhīyī",
        wordChips = listOf("中国:Zhōngguó", "代表性:dàibiǎoxìng", "最具:zuìjù", "戏曲:xìqǔ", "的:de", "京剧:Jīngjù", "之一:zhīyī", "是:shì"),
        correctAnswer = "京剧,是,中国,最具,代表性,的,戏曲,之一",
        audioToSpeak = "京剧是中国最具代表性的戏曲之一。"
    )
)
