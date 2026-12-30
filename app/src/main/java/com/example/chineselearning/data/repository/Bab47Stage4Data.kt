package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 47 - Stage 4: Menggemari, Mengobrol & Ngobrol Santai
 * Kosakata: 喜爱 (xǐài), 聊 (liáo), 聊天儿 (liáotiānr)
 */

val bab47Stage4Part1Exercises = listOf(
    Exercise(
        id = "u47_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这首歌深受年轻人喜爱",
        targetPinyin = "Zhè shǒugē shēnshòu niánqīngrén xǐài",
        targetTranslation = "Lagu ini sangat digemari anak muda.",
        dialogueSpeakerText = "老朋友见面一起喝茶聊天儿",
        dialogueSpeakerPinyin = "Lǎopéngyou jiànmiàn yìqǐ hēchá liáotiānr",
        dialogueBlankIsFirst = true,
        wordChips = listOf("深受:shēnshòu", "年轻人:niánqīngrén", "喜爱:xǐài", "首歌:shǒugē", "这:Zhè"),
        correctAnswer = "这,首歌,深受,年轻人,喜爱",
        audioToSpeak = "这首歌深受年轻人喜爱。"
    ),
    Exercise(
        id = "u47_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "老朋友见面一起喝茶聊天儿",
        targetPinyin = "Lǎopéngyou jiànmiàn yìqǐ hēchá liáotiānr",
        targetTranslation = "Teman lama bertemu minum teh dan ngobrol santai bersama.",
        dialogueSpeakerText = "这首歌深受年轻人喜爱",
        dialogueSpeakerPinyin = "Zhè shǒugē shēnshòu niánqīngrén xǐài",
        dialogueBlankIsFirst = false,
        wordChips = listOf("喝茶:hēchá", "一起:yìqǐ", "老朋友:Lǎopéngyou", "见面:jiànmiàn", "聊天儿:liáotiānr"),
        correctAnswer = "老朋友,见面,一起,喝茶,聊天儿",
        audioToSpeak = "老朋友见面一起喝茶聊天儿。"
    ),
    Exercise(
        id = "u47_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这首歌深受年轻人喜爱",
        targetPinyin = "Zhè shǒugē shēnshòu niánqīngrén xǐài",
        targetTranslation = "Lagu ini sangat digemari anak muda.",
        sentenceWithBlank = "____ 首歌 深受 年轻人 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "喜爱:xǐài", "深受:shēnshòu", "年轻人:niánqīngrén"),
        correctAnswer = "这,喜爱",
        audioToSpeak = "这首歌深受年轻人喜爱。"
    ),
    Exercise(
        id = "u47_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "老朋友见面一起喝茶聊天儿",
        targetPinyin = "Lǎopéngyou jiànmiàn yìqǐ hēchá liáotiānr",
        targetTranslation = "Teman lama bertemu minum teh dan ngobrol santai bersama.",
        sentenceWithBlank = "____ 见面 一起 喝茶 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("老朋友:Lǎopéngyou", "聊天儿:liáotiānr", "喝茶:hēchá", "一起:yìqǐ"),
        correctAnswer = "老朋友,聊天儿",
        audioToSpeak = "老朋友见面一起喝茶聊天儿。"
    ),
    Exercise(
        id = "u47_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜爱",
        targetPinyin = "xǐài",
        targetTranslation = "menggemari",
        correctAnswer = "menggemari",
        audioToSpeak = "喜爱",
        pictureOptions = listOf(
            PictureOption("u47_s4_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u47_s4_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u47_s4_p1_p1_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u47_s4_p1_p1_1", "menggemari", "", R.drawable.art_emotion_like, true)
        )
    ),
    Exercise(
        id = "u47_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聊",
        targetPinyin = "liáo",
        targetTranslation = "mengobrol / berbincang",
        correctAnswer = "mengobrol / berbincang",
        audioToSpeak = "聊",
        pictureOptions = listOf(
            PictureOption("u47_s4_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u47_s4_p1_p2_1", "mengobrol / berbincang", "", R.drawable.art_social_discussion, true),
            PictureOption("u47_s4_p1_p2_4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u47_s4_p1_p2_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u47_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "音乐",
        targetPinyin = "yīnyuè",
        targetTranslation = "musik / melodi",
        correctAnswer = "musik / melodi",
        audioToSpeak = "音乐",
        pictureOptions = listOf(
            PictureOption("u47_s4_p1_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u47_s4_p1_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u47_s4_p1_q3_pc1_opt4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u47_s4_p1_q3_pc1_opt2", "musik / melodi", "", R.drawable.art_digi_music_sing, true)
        )
    ),
    Exercise(
        id = "u47_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚会",
        targetPinyin = "wǎnhuì",
        targetTranslation = "pesta gala malam",
        correctAnswer = "pesta gala malam",
        audioToSpeak = "晚会",
        pictureOptions = listOf(
            PictureOption("u47_s4_p1_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u47_s4_p1_q3_pc2_opt1", "pesta gala malam", "", R.drawable.art_social_party, true),
            PictureOption("u47_s4_p1_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u47_s4_p1_q3_pc2_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u47_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s4_p1_q3_1", "喜爱", "xǐài", "menggemari"),
            MatchPairItem("u47_s4_p1_q3_2", "聊", "liáo", "mengobrol / berbincang"),
            MatchPairItem("u47_s4_p1_q3_3", "音乐", "yīnyuè", "musik / melodi"),
            MatchPairItem("u47_s4_p1_q3_4", "晚会", "wǎnhuì", "pesta gala malam")
        )
    ),
    Exercise(
        id = "u47_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggemari",
        sentenceWithBlank = "喜爱 (________)",
        targetHanzi = "喜爱",
        targetPinyin = "xǐài",
        correctAnswer = "xiai",
        keyboardKeys = listOf("x", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "喜爱"
    ),
    Exercise(
        id = "u47_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengobrol / berbincang",
        sentenceWithBlank = "聊 (________)",
        targetHanzi = "聊",
        targetPinyin = "liáo",
        correctAnswer = "liao",
        keyboardKeys = listOf("l", "i", "a", "o", "e", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "聊"
    ),
    Exercise(
        id = "u47_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 首歌 深受 年轻人 喜爱",
        targetPinyin = "Zhè shǒugē shēnshòu niánqīngrén xǐài",
        targetTranslation = "Lagu ini sangat digemari anak muda.",
        options = listOf(
            "Lagu ini sangat digemari anak muda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lagu ini sangat digemari anak muda.",
        audioToSpeak = "这首歌深受年轻人喜爱。"
    ),
    Exercise(
        id = "u47_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老朋友 见面 一起 喝茶 聊天儿",
        targetPinyin = "Lǎopéngyou jiànmiàn yìqǐ hēchá liáotiānr",
        targetTranslation = "Teman lama bertemu minum teh dan ngobrol santai bersama.",
        options = listOf(
            "Teman lama bertemu minum teh dan ngobrol santai bersama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Teman lama bertemu minum teh dan ngobrol santai bersama.",
        audioToSpeak = "老朋友见面一起喝茶聊天儿。"
    ),
    Exercise(
        id = "u47_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 首歌 深受 年轻人 喜爱",
        targetPinyin = "Zhè shǒugē shēnshòu niánqīngrén xǐài",
        targetTranslation = "Lagu ini sangat digemari anak muda.",
        sentenceWithBlank = "Arti dari 「喜爱」 adalah ________.",
        options = listOf("pesta gala malam", "menggemari", "musik", "acara pertunjukan"),
        correctAnswer = "menggemari",
        audioToSpeak = "这首歌深受年轻人喜爱。"
    ),
    Exercise(
        id = "u47_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lagu ini sangat digemari anak muda.",
        targetHanzi = "这 首歌 深受 年轻人 喜爱",
        targetPinyin = "Zhè shǒugē shēnshòu niánqīngrén xǐài",
        wordChips = listOf("深受:shēnshòu", "年轻人:niánqīngrén", "喜爱:xǐài", "首歌:shǒugē", "这:Zhè"),
        correctAnswer = "这,首歌,深受,年轻人,喜爱",
        illustrationRes = 0,
        audioToSpeak = "这首歌深受年轻人喜爱。"
    ),
    Exercise(
        id = "u47_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Teman lama bertemu minum teh dan ngobrol santai bersama.",
        targetHanzi = "老朋友 见面 一起 喝茶 聊天儿",
        targetPinyin = "Lǎopéngyou jiànmiàn yìqǐ hēchá liáotiānr",
        wordChips = listOf("喝茶:hēchá", "一起:yìqǐ", "老朋友:Lǎopéngyou", "见面:jiànmiàn", "聊天儿:liáotiānr"),
        correctAnswer = "老朋友,见面,一起,喝茶,聊天儿",
        audioToSpeak = "老朋友见面一起喝茶聊天儿。"
    )
)

val bab47Stage4Part2Exercises = listOf(
    Exercise(
        id = "u47_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聊",
        targetPinyin = "liáo",
        targetTranslation = "mengobrol / berbincang",
        correctAnswer = "mengobrol / berbincang",
        audioToSpeak = "聊",
        pictureOptions = listOf(
            PictureOption("u47_s4_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u47_s4_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u47_s4_p2_p1_1", "mengobrol / berbincang", "", R.drawable.art_social_discussion, true),
            PictureOption("u47_s4_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u47_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聊天儿",
        targetPinyin = "liáotiānr",
        targetTranslation = "ngobrol santai",
        correctAnswer = "ngobrol santai",
        audioToSpeak = "聊天儿",
        pictureOptions = listOf(
            PictureOption("u47_s4_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u47_s4_p2_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u47_s4_p2_p2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u47_s4_p2_p2_1", "ngobrol santai", "", R.drawable.art_social_discussion, true)
        )
    ),
    Exercise(
        id = "u47_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "音乐",
        targetPinyin = "yīnyuè",
        targetTranslation = "musik / melodi",
        correctAnswer = "musik / melodi",
        audioToSpeak = "音乐",
        pictureOptions = listOf(
            PictureOption("u47_s4_p2_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u47_s4_p2_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u47_s4_p2_q3_pc1_opt2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u47_s4_p2_q3_pc1_opt1", "musik / melodi", "", R.drawable.art_digi_music_sing, true)
        )
    ),
    Exercise(
        id = "u47_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚会",
        targetPinyin = "wǎnhuì",
        targetTranslation = "pesta gala malam",
        correctAnswer = "pesta gala malam",
        audioToSpeak = "晚会",
        pictureOptions = listOf(
            PictureOption("u47_s4_p2_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u47_s4_p2_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u47_s4_p2_q3_pc2_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u47_s4_p2_q3_pc2_opt2", "pesta gala malam", "", R.drawable.art_social_party, true)
        )
    ),
    Exercise(
        id = "u47_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s4_p2_q3_1", "聊", "liáo", "mengobrol / berbincang"),
            MatchPairItem("u47_s4_p2_q3_2", "聊天儿", "liáotiānr", "ngobrol santai"),
            MatchPairItem("u47_s4_p2_q3_3", "音乐", "yīnyuè", "musik / melodi"),
            MatchPairItem("u47_s4_p2_q3_4", "晚会", "wǎnhuì", "pesta gala malam")
        )
    ),
    Exercise(
        id = "u47_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengobrol / berbincang",
        sentenceWithBlank = "聊 (________)",
        targetHanzi = "聊",
        targetPinyin = "liáo",
        correctAnswer = "liao",
        keyboardKeys = listOf("l", "i", "a", "o", "e", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "聊"
    ),
    Exercise(
        id = "u47_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ngobrol santai",
        sentenceWithBlank = "聊天儿 (________)",
        targetHanzi = "聊天儿",
        targetPinyin = "liáotiānr",
        correctAnswer = "liaotianr",
        keyboardKeys = listOf("l", "i", "a", "o", "t", "n", "r", "e", "u", "b", "d", "g"),
        audioToSpeak = "聊天儿"
    ),
    Exercise(
        id = "u47_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚饭后全家 人坐在 客厅里聊 聊天儿分享 一天的 见闻",
        targetPinyin = "Wǎnfànhòuquánjiā rénzuòzài kètīnglǐliáo liáotiānrfēnxiǎng yìtiānde jiànwén",
        targetTranslation = "Usai makan malam sekeluarga duduk di ruang tamu ngobrol berbagi cerita seharian.",
        options = listOf(
            "Usai makan malam sekeluarga duduk di ruang tamu ngobrol berbagi cerita seharian.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Usai makan malam sekeluarga duduk di ruang tamu ngobrol berbagi cerita seharian.",
        audioToSpeak = "晚饭后全家人坐在客厅里聊聊天儿分享一天的见闻。"
    ),
    Exercise(
        id = "u47_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们聊起 大学时代 一起参加 社团演出的 往事笑得很 开心",
        targetPinyin = "Wǒmenliáoqǐ dàxuéshídài yìqǐcānjiā shètuányǎnchūde wǎngshìxiàodehěn kāixīn",
        targetTranslation = "Kami mengobrol tentang kenangan pentas klub saat kuliah dan tertawa gembira.",
        options = listOf(
            "Kami mengobrol tentang kenangan pentas klub saat kuliah dan tertawa gembira.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kami mengobrol tentang kenangan pentas klub saat kuliah dan tertawa gembira.",
        audioToSpeak = "我们聊起大学时代一起参加社团演出的往事笑得很开心。"
    ),
    Exercise(
        id = "u47_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "晚饭后全家 人坐在 客厅里聊 聊天儿分享 一天的 见闻",
        targetPinyin = "Wǎnfànhòuquánjiā rénzuòzài kètīnglǐliáo liáotiānrfēnxiǎng yìtiānde jiànwén",
        targetTranslation = "Usai makan malam sekeluarga duduk di ruang tamu ngobrol berbagi cerita seharian.",
        sentenceWithBlank = "Arti dari 「聊」 adalah ________.",
        options = listOf("acara pertunjukan", "mengobrol", "pesta gala malam", "musik"),
        correctAnswer = "mengobrol",
        audioToSpeak = "晚饭后全家人坐在客厅里聊聊天儿分享一天的见闻。"
    ),
    Exercise(
        id = "u47_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Usai makan malam sekeluarga duduk di ruang tamu ngobrol berbagi cerita seharian.",
        targetHanzi = "晚饭后全家 人坐在 客厅里聊 聊天儿分享 一天的 见闻",
        targetPinyin = "Wǎnfànhòuquánjiā rénzuòzài kètīnglǐliáo liáotiānrfēnxiǎng yìtiānde jiànwén",
        wordChips = listOf("见闻:jiànwén", "人坐在:rénzuòzài", "聊天儿分享:liáotiānrfēnxiǎng", "客厅里聊:kètīnglǐliáo", "一天的:yìtiānde", "晚饭后全家:Wǎnfànhòuquánjiā"),
        correctAnswer = "晚饭后全家,人坐在,客厅里聊,聊天儿分享,一天的,见闻",
        illustrationRes = 0,
        audioToSpeak = "晚饭后全家人坐在客厅里聊聊天儿分享一天的见闻。"
    ),
    Exercise(
        id = "u47_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kami mengobrol tentang kenangan pentas klub saat kuliah dan tertawa gembira.",
        targetHanzi = "我们聊起 大学时代 一起参加 社团演出的 往事笑得很 开心",
        targetPinyin = "Wǒmenliáoqǐ dàxuéshídài yìqǐcānjiā shètuányǎnchūde wǎngshìxiàodehěn kāixīn",
        wordChips = listOf("社团演出的:shètuányǎnchūde", "往事笑得很:wǎngshìxiàodehěn", "我们聊起:Wǒmenliáoqǐ", "大学时代:dàxuéshídài", "一起参加:yìqǐcānjiā", "开心:kāixīn"),
        correctAnswer = "我们聊起,大学时代,一起参加,社团演出的,往事笑得很,开心",
        audioToSpeak = "我们聊起大学时代一起参加社团演出的往事笑得很开心。"
    )
)
