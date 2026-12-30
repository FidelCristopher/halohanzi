package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab148Stage2Part1Exercises = listOf(
    Exercise(
        id = "u148_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你的发音很标准。",
        targetPinyin = "Nǐ de fāyīn hěn biāozhǔn.",
        targetTranslation = "Pengucapanmu sangat standar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("发音:fāyīn", "很:hěn", "你:Nǐ", "的:de", "标准。:biāozhǔn."),
        correctAnswer = "你,的,发音,很,标准。",
        audioToSpeak = "你的发音很标准。"
    ),
    Exercise(
        id = "u148_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这首歌歌词真美。",
        targetPinyin = "Zhè shǒu gē gēcí zhēnměi.",
        targetTranslation = "Lirik lagu ini sungguh indah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("歌词:gēcí", "这:Zhè", "歌:gē", "真美。:zhēnměi.", "首:shǒu"),
        correctAnswer = "这,首,歌,歌词,真美。",
        audioToSpeak = "这首歌歌词真美。"
    ),
    Exercise(
        id = "u148_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你的发音很标准。",
        targetPinyin = "Nǐ de fāyīn hěn biāozhǔn.",
        targetTranslation = "Pengucapanmu sangat standar.",
        sentenceWithBlank = "____ 的 发音 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "标准。:biāozhǔn.", "发音:fāyīn", "很:hěn"),
        correctAnswer = "你,标准。",
        audioToSpeak = "你的发音很标准。"
    ),
    Exercise(
        id = "u148_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这首歌歌词真美。",
        targetPinyin = "Zhè shǒu gē gēcí zhēnměi.",
        targetTranslation = "Lirik lagu ini sungguh indah.",
        sentenceWithBlank = "____ 首 歌 歌词 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "真美。:zhēnměi.", "歌词:gēcí", "歌:gē"),
        correctAnswer = "这,真美。",
        audioToSpeak = "这首歌歌词真美。"
    ),
    Exercise(
        id = "u148_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发音",
        targetPinyin = "fāyīn",
        targetTranslation = "Pengucapan / melafalkan",
        correctAnswer = "Pengucapan / melafalkan",
        audioToSpeak = "发音",
        pictureOptions = listOf(
            PictureOption("u148_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u148_s2_p1_opt1_1", "Pengucapan / melafalkan", "", R.drawable.art_body_hair, true),
            PictureOption("u148_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u148_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u148_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "录音",
        targetPinyin = "lùyīn",
        targetTranslation = "Merekam / rekaman audio",
        correctAnswer = "Merekam / rekaman audio",
        audioToSpeak = "录音",
        pictureOptions = listOf(
            PictureOption("u148_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u148_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u148_s2_p1_opt2_1", "Merekam / rekaman audio", "", R.drawable.art_digi_camera, true),
            PictureOption("u148_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u148_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "歌词",
        targetPinyin = "gēcí",
        targetTranslation = "Lirik lagu",
        correctAnswer = "Lirik lagu",
        audioToSpeak = "歌词",
        pictureOptions = listOf(
            PictureOption("u148_s2_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u148_s2_p1_q3_pc1_opt2", "Lirik lagu", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u148_s2_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u148_s2_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u148_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s2_p1_m3_1", "发音", "fāyīn", "Pengucapan / melafalkan"),
            MatchPairItem("u148_s2_p1_m3_2", "录音", "lùyīn", "Merekam / rekaman audio"),
            MatchPairItem("u148_s2_p1_m3_3", "歌词", "gēcí", "Lirik lagu")
        )
    ),

    Exercise(
        id = "u148_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pengucapan / melafalkan",
        sentenceWithBlank = "发音 (________)",
        targetHanzi = "发音",
        targetPinyin = "fāyīn",
        correctAnswer = "fayin",
        keyboardKeys = listOf("f", "a", "y", "i", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "发音"
    ),

    Exercise(
        id = "u148_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merekam / rekaman audio",
        sentenceWithBlank = "录音 (________)",
        targetHanzi = "录音",
        targetPinyin = "lùyīn",
        correctAnswer = "luyin",
        keyboardKeys = listOf("l", "u", "y", "i", "n", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "录音"
    ),

    Exercise(
        id = "u148_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 的 发音 很 标准。",
        targetPinyin = "Nǐ de fāyīn hěn biāozhǔn.",
        targetTranslation = "Pengucapanmu sangat standar.",
        correctAnswer = "Pengucapanmu sangat standar.",
        audioToSpeak = "你的发音很标准。",
        options = listOf(
            "Pengucapanmu sangat standar.",
            "Guru menyuruh kami mendengarkan rekaman teks.",
            "Saya sudah merekam ucapan ini.",
            "Hal ini sangat bermakna."
        )
    ),

    Exercise(
        id = "u148_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 首 歌 歌词 真美。",
        targetPinyin = "Zhè shǒu gē gēcí zhēnměi.",
        targetTranslation = "Lirik lagu ini sungguh indah.",
        correctAnswer = "Lirik lagu ini sungguh indah.",
        illustrationRes = 0,
        audioToSpeak = "这首歌歌词真美。",
        options = listOf(
            "Lirik lagu ini sungguh indah.",
            "Saya paling suka pelajaran bahasa dan sastra.",
            "Tolong jelaskan cara pemakaian kata ini.",
            "Nilai bahasa dan sastranya selalu sangat bagus."
        )
    ),

    Exercise(
        id = "u148_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pengucapanmu sangat standar.",
        targetHanzi = "你 的 发音 很 标准。",
        targetPinyin = "Nǐ de fāyīn hěn biāozhǔn.",
        wordChips = listOf("发音:fāyīn", "很:hěn", "你:Nǐ", "的:de", "标准。:biāozhǔn."),
        correctAnswer = "你,的,发音,很,标准。",
        illustrationRes = 0,
        audioToSpeak = "你的发音很标准。"
    ),

    Exercise(
        id = "u148_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lirik lagu ini sungguh indah.",
        targetHanzi = "这 首 歌 歌词 真美。",
        targetPinyin = "Zhè shǒu gē gēcí zhēnměi.",
        wordChips = listOf("歌词:gēcí", "这:Zhè", "歌:gē", "真美。:zhēnměi.", "首:shǒu"),
        correctAnswer = "这,首,歌,歌词,真美。",
        audioToSpeak = "这首歌歌词真美。"
    )
)

val bab148Stage2Part2Exercises = listOf(
    Exercise(
        id = "u148_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "录音",
        targetPinyin = "lùyīn",
        targetTranslation = "Merekam / rekaman audio",
        correctAnswer = "Merekam / rekaman audio",
        audioToSpeak = "录音",
        pictureOptions = listOf(
            PictureOption("u148_s2_p2_opt1_1", "Merekam / rekaman audio", "", R.drawable.art_digi_camera, true),
            PictureOption("u148_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u148_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u148_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u148_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "歌词",
        targetPinyin = "gēcí",
        targetTranslation = "Lirik lagu",
        correctAnswer = "Lirik lagu",
        audioToSpeak = "歌词",
        pictureOptions = listOf(
            PictureOption("u148_s2_p2_opt2_1", "Lirik lagu", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u148_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u148_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u148_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u148_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发音",
        targetPinyin = "fāyīn",
        targetTranslation = "Pengucapan / melafalkan",
        correctAnswer = "Pengucapan / melafalkan",
        audioToSpeak = "发音",
        pictureOptions = listOf(
            PictureOption("u148_s2_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u148_s2_p2_q3_pc1_opt2", "Pengucapan / melafalkan", "", R.drawable.art_body_hair, true),
            PictureOption("u148_s2_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u148_s2_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u148_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u148_s2_p2_m3_1", "发音", "fāyīn", "Pengucapan / melafalkan"),
            MatchPairItem("u148_s2_p2_m3_2", "录音", "lùyīn", "Merekam / rekaman audio"),
            MatchPairItem("u148_s2_p2_m3_3", "歌词", "gēcí", "Lirik lagu")
        )
    ),

    Exercise(
        id = "u148_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Merekam / rekaman audio",
        sentenceWithBlank = "录音 (________)",
        targetHanzi = "录音",
        targetPinyin = "lùyīn",
        correctAnswer = "luyin",
        keyboardKeys = listOf("l", "u", "y", "i", "n", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "录音"
    ),

    Exercise(
        id = "u148_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Lirik lagu",
        sentenceWithBlank = "歌词 (________)",
        targetHanzi = "歌词",
        targetPinyin = "gēcí",
        correctAnswer = "geci",
        keyboardKeys = listOf("g", "e", "c", "i", "a", "o", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "歌词"
    ),

    Exercise(
        id = "u148_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 让 我们 听 课文 录音。",
        targetPinyin = "Lǎoshī ràng wǒmen tīng kèwén lùyīn.",
        targetTranslation = "Guru menyuruh kami mendengarkan rekaman teks.",
        correctAnswer = "Guru menyuruh kami mendengarkan rekaman teks.",
        audioToSpeak = "老师让我们听课文录音。",
        options = listOf(
            "Guru menyuruh kami mendengarkan rekaman teks.",
            "Saya sudah merekam ucapan ini.",
            "Hal ini sangat bermakna.",
            "Saya paling suka pelajaran bahasa dan sastra."
        )
    ),

    Exercise(
        id = "u148_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 把 这段 话 录音 了。",
        targetPinyin = "Wǒ bǎ zhèduàn huà lùyīn le.",
        targetTranslation = "Saya sudah merekam ucapan ini.",
        correctAnswer = "Saya sudah merekam ucapan ini.",
        illustrationRes = 0,
        audioToSpeak = "我把这段话录音了。",
        options = listOf(
            "Saya sudah merekam ucapan ini.",
            "Tolong jelaskan cara pemakaian kata ini.",
            "Nilai bahasa dan sastranya selalu sangat bagus.",
            "Kakek suka berlatih kaligrafi."
        )
    ),

    Exercise(
        id = "u148_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru menyuruh kami mendengarkan rekaman teks.",
        targetHanzi = "老师 让 我们 听 课文 录音。",
        targetPinyin = "Lǎoshī ràng wǒmen tīng kèwén lùyīn.",
        wordChips = listOf("我们:wǒmen", "录音。:lùyīn.", "课文:kèwén", "听:tīng", "老师:Lǎoshī", "让:ràng"),
        correctAnswer = "老师,让,我们,听,课文,录音。",
        illustrationRes = 0,
        audioToSpeak = "老师让我们听课文录音。"
    ),

    Exercise(
        id = "u148_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah merekam ucapan ini.",
        targetHanzi = "我 把 这段 话 录音 了。",
        targetPinyin = "Wǒ bǎ zhèduàn huà lùyīn le.",
        wordChips = listOf("把:bǎ", "我:Wǒ", "录音:lùyīn", "了。:le.", "话:huà", "这段:zhèduàn"),
        correctAnswer = "我,把,这段,话,录音,了。",
        audioToSpeak = "我把这段话录音了。"
    )
)
