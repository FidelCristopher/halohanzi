package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab204Stage4Part1Exercises = listOf(
    Exercise(
        id = "u204_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这首歌的节奏非常轻快",
        targetPinyin = "Zhè shǒu gē de jiézòu fēicháng qīngkuài",
        targetTranslation = "Irama lagu ini sangat ceria dan ringan.",
        dialogueSpeakerText = "这部悬疑电影的情节扣人心弦",
        dialogueSpeakerPinyin = "Zhè bù xuányí diànyǐng de qíngjié kòurénxīnxián",
        dialogueBlankIsFirst = true,
        wordChips = listOf("非常:fēicháng", "的:de", "歌:gē", "轻快:qīngkuài", "首:shǒu", "这:Zhè", "节奏:jiézòu"),
        correctAnswer = "这,首,歌,的,节奏,非常,轻快",
        audioToSpeak = "这首歌的节奏非常轻快"
    ),
    Exercise(
        id = "u204_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这部悬疑电影的情节扣人心弦",
        targetPinyin = "Zhè bù xuányí diànyǐng de qíngjié kòurénxīnxián",
        targetTranslation = "Alur cerita film misteri ini sangat menegangkan.",
        dialogueSpeakerText = "这首歌的节奏非常轻快",
        dialogueSpeakerPinyin = "Zhè shǒu gē de jiézòu fēicháng qīngkuài",
        dialogueBlankIsFirst = false,
        wordChips = listOf("悬疑:xuányí", "这:Zhè", "情节:qíngjié", "的:de", "扣人心弦:kòurénxīnxián", "电影:diànyǐng", "部:bù"),
        correctAnswer = "这,部,悬疑,电影,的,情节,扣人心弦",
        audioToSpeak = "这部悬疑电影的情节扣人心弦"
    ),
    Exercise(
        id = "u204_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这首歌的节奏非常轻快",
        targetPinyin = "Zhè shǒu gē de jiézòu fēicháng qīngkuài",
        targetTranslation = "Irama lagu ini sangat ceria dan ringan.",
        sentenceWithBlank = "____ 首 歌 的 节奏 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "轻快:qīngkuài", "非常:fēicháng", "的:de"),
        correctAnswer = "这,轻快",
        audioToSpeak = "这首歌的节奏非常轻快"
    ),
    Exercise(
        id = "u204_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这部悬疑电影的情节扣人心弦",
        targetPinyin = "Zhè bù xuányí diànyǐng de qíngjié kòurénxīnxián",
        targetTranslation = "Alur cerita film misteri ini sangat menegangkan.",
        sentenceWithBlank = "____ 部 悬疑 电影 的 情节 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "扣人心弦:kòurénxīnxián", "悬疑:xuányí", "情节:qíngjié"),
        correctAnswer = "这,扣人心弦",
        audioToSpeak = "这部悬疑电影的情节扣人心弦"
    ),
    Exercise(
        id = "u204_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节奏",
        targetPinyin = "jiézòu",
        targetTranslation = "ritme / irama",
        correctAnswer = "ritme / irama",
        audioToSpeak = "节奏",
        pictureOptions = listOf(
            PictureOption("u204_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u204_s4_p1_opt1_1", "ritme / irama", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u204_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u204_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u204_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "情节",
        targetPinyin = "qíngjié",
        targetTranslation = "alur cerita / plot",
        correctAnswer = "alur cerita / plot",
        audioToSpeak = "情节",
        pictureOptions = listOf(
            PictureOption("u204_s4_p1_opt2_1", "alur cerita / plot", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u204_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u204_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u204_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u204_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "音节",
        targetPinyin = "yīnjié",
        targetTranslation = "suku kata",
        correctAnswer = "suku kata",
        audioToSpeak = "音节",
        pictureOptions = listOf(
            PictureOption("u204_s4_p1_q3_pc1_opt3", "suku kata", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u204_s4_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u204_s4_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u204_s4_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u204_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u204_s4_p1_m3_1", "节奏", "jiézòu", "ritme / irama"),
            MatchPairItem("u204_s4_p1_m3_2", "情节", "qíngjié", "alur cerita / plot"),
            MatchPairItem("u204_s4_p1_m3_3", "音节", "yīnjié", "suku kata")
        )
    ),

    Exercise(
        id = "u204_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ritme / irama",
        sentenceWithBlank = "节奏 (________)",
        targetHanzi = "节奏",
        targetPinyin = "jiézòu",
        correctAnswer = "jiezou",
        keyboardKeys = listOf("j", "i", "e", "z", "o", "u", "a", "n", "g", "h", "s", "t"),
        audioToSpeak = "节奏"
    ),

    Exercise(
        id = "u204_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alur cerita / plot",
        sentenceWithBlank = "情节 (________)",
        targetHanzi = "情节",
        targetPinyin = "qíngjié",
        correctAnswer = "qingjie",
        keyboardKeys = listOf("q", "i", "n", "g", "j", "e", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "情节"
    ),

    Exercise(
        id = "u204_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 首 歌 的 节奏 非常 轻快",
        targetPinyin = "Zhè shǒu gē de jiézòu fēicháng qīngkuài",
        targetTranslation = "Irama lagu ini sangat ceria dan ringan.",
        correctAnswer = "Irama lagu ini sangat ceria dan ringan.",
        audioToSpeak = "这首歌的节奏非常轻快",
        options = listOf(
            "Irama lagu ini sangat ceria dan ringan.",
            "Dia meraih gelar kehormatan guru teladan.",
            "Di pekan olahraga semua orang meneriakkan slogan lantang.",
            "Panda sudah menjadi simbol budaya pertukaran persahabatan."
        )
    ),

    Exercise(
        id = "u204_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 部 悬疑 电影 的 情节 扣人心弦",
        targetPinyin = "Zhè bù xuányí diànyǐng de qíngjié kòurénxīnxián",
        targetTranslation = "Alur cerita film misteri ini sangat menegangkan.",
        correctAnswer = "Alur cerita film misteri ini sangat menegangkan.",
        illustrationRes = 0,
        audioToSpeak = "这部悬疑电影的情节扣人心弦",
        options = listOf(
            "Alur cerita film misteri ini sangat menegangkan.",
            "Sesibuk apa pun kerja tetap harus atur ritme hidup sendiri.",
            "Model sepatu olahraga ini sangat baru dan segar.",
            "Permisi, ponsel Anda tipe model apa?"
        )
    ),

    Exercise(
        id = "u204_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Irama lagu ini sangat ceria dan ringan.",
        targetHanzi = "这 首 歌 的 节奏 非常 轻快",
        targetPinyin = "Zhè shǒu gē de jiézòu fēicháng qīngkuài",
        wordChips = listOf("非常:fēicháng", "的:de", "歌:gē", "轻快:qīngkuài", "首:shǒu", "这:Zhè", "节奏:jiézòu"),
        correctAnswer = "这,首,歌,的,节奏,非常,轻快",
        illustrationRes = 0,
        audioToSpeak = "这首歌的节奏非常轻快"
    ),

    Exercise(
        id = "u204_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Alur cerita film misteri ini sangat menegangkan.",
        targetHanzi = "这 部 悬疑 电影 的 情节 扣人心弦",
        targetPinyin = "Zhè bù xuányí diànyǐng de qíngjié kòurénxīnxián",
        wordChips = listOf("悬疑:xuányí", "这:Zhè", "情节:qíngjié", "的:de", "扣人心弦:kòurénxīnxián", "电影:diànyǐng", "部:bù"),
        correctAnswer = "这,部,悬疑,电影,的,情节,扣人心弦",
        audioToSpeak = "这部悬疑电影的情节扣人心弦"
    )
)

val bab204Stage4Part2Exercises = listOf(
    Exercise(
        id = "u204_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "情节",
        targetPinyin = "qíngjié",
        targetTranslation = "alur cerita / plot",
        correctAnswer = "alur cerita / plot",
        audioToSpeak = "情节",
        pictureOptions = listOf(
            PictureOption("u204_s4_p2_opt1_1", "alur cerita / plot", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u204_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u204_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u204_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u204_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "音节",
        targetPinyin = "yīnjié",
        targetTranslation = "suku kata",
        correctAnswer = "suku kata",
        audioToSpeak = "音节",
        pictureOptions = listOf(
            PictureOption("u204_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u204_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u204_s4_p2_opt2_1", "suku kata", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u204_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u204_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节奏",
        targetPinyin = "jiézòu",
        targetTranslation = "ritme / irama",
        correctAnswer = "ritme / irama",
        audioToSpeak = "节奏",
        pictureOptions = listOf(
            PictureOption("u204_s4_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u204_s4_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u204_s4_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u204_s4_p2_q3_pc1_opt2", "ritme / irama", "", R.drawable.art_digi_music_sing, true)
        )
    ),
    Exercise(
        id = "u204_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u204_s4_p2_m3_1", "节奏", "jiézòu", "ritme / irama"),
            MatchPairItem("u204_s4_p2_m3_2", "情节", "qíngjié", "alur cerita / plot"),
            MatchPairItem("u204_s4_p2_m3_3", "音节", "yīnjié", "suku kata")
        )
    ),

    Exercise(
        id = "u204_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alur cerita / plot",
        sentenceWithBlank = "情节 (________)",
        targetHanzi = "情节",
        targetPinyin = "qíngjié",
        correctAnswer = "qingjie",
        keyboardKeys = listOf("q", "i", "n", "g", "j", "e", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "情节"
    ),

    Exercise(
        id = "u204_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suku kata",
        sentenceWithBlank = "音节 (________)",
        targetHanzi = "音节",
        targetPinyin = "yīnjié",
        correctAnswer = "yinjie",
        keyboardKeys = listOf("y", "i", "n", "j", "e", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "音节"
    ),

    Exercise(
        id = "u204_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "汉语 里 每 个 汉字 通常 是 一 个 音节",
        targetPinyin = "Hànyǔ lǐ měi gè Hànzì tōngcháng shì yí gè yīnjié",
        targetTranslation = "Dalam Mandarin setiap aksara Han biasanya satu suku kata.",
        correctAnswer = "Dalam Mandarin setiap aksara Han biasanya satu suku kata.",
        audioToSpeak = "汉语里每个汉字通常是一个音节",
        options = listOf(
            "Dalam Mandarin setiap aksara Han biasanya satu suku kata.",
            "Di pekan olahraga semua orang meneriakkan slogan lantang.",
            "Panda sudah menjadi simbol budaya pertukaran persahabatan.",
            "Irama lagu ini sangat ceria dan ringan."
        )
    ),

    Exercise(
        id = "u204_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "工作 再 忙 也 要 掌握 好 自己 的 生活 节奏",
        targetPinyin = "Gōngzuò zài máng yě yào zhǎngwò hǎo zìjǐ de shēnghuó jiézòu",
        targetTranslation = "Sesibuk apa pun kerja tetap harus atur ritme hidup sendiri.",
        correctAnswer = "Sesibuk apa pun kerja tetap harus atur ritme hidup sendiri.",
        illustrationRes = 0,
        audioToSpeak = "工作再忙也要掌握好自己的生活节奏",
        options = listOf(
            "Sesibuk apa pun kerja tetap harus atur ritme hidup sendiri.",
            "Model sepatu olahraga ini sangat baru dan segar.",
            "Permisi, ponsel Anda tipe model apa?",
            "Setelah mengedit dokumen ingat klik simpan."
        )
    ),

    Exercise(
        id = "u204_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dalam Mandarin setiap aksara Han biasanya satu suku kata.",
        targetHanzi = "汉语 里 每 个 汉字 通常 是 一 个 音节",
        targetPinyin = "Hànyǔ lǐ měi gè Hànzì tōngcháng shì yí gè yīnjié",
        wordChips = listOf("里:lǐ", "通常:tōngcháng", "汉语:Hànyǔ", "汉字:Hànzì", "个:gè", "每:měi", "是:shì", "音节:yīnjié", "个:gè", "一:yí"),
        correctAnswer = "汉语,里,每,个,汉字,通常,是,一,个,音节",
        illustrationRes = 0,
        audioToSpeak = "汉语里每个汉字通常是一个音节"
    ),

    Exercise(
        id = "u204_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sesibuk apa pun kerja tetap harus atur ritme hidup sendiri.",
        targetHanzi = "工作 再 忙 也 要 掌握 好 自己 的 生活 节奏",
        targetPinyin = "Gōngzuò zài máng yě yào zhǎngwò hǎo zìjǐ de shēnghuó jiézòu",
        wordChips = listOf("好:hǎo", "再:zài", "掌握:zhǎngwò", "忙:máng", "自己:zìjǐ", "节奏:jiézòu", "生活:shēnghuó", "也:yě", "要:yào", "的:de", "工作:Gōngzuò"),
        correctAnswer = "工作,再,忙,也,要,掌握,好,自己,的,生活,节奏",
        audioToSpeak = "工作再忙也要掌握好自己的生活节奏"
    )
)
