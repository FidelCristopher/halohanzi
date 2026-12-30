package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab218Stage7Part1Exercises = listOf(
    Exercise(
        id = "u218_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他蹲下来温柔地摸了摸小狗的头",
        targetPinyin = "Tā dūn xiàlái wēnróu de mō le mō xiǎogǒu de tóu",
        targetTranslation = "Dia berjongkok dan mengelus kepala anak anjing dengan lembut.",
        dialogueSpeakerText = "这首钢琴曲旋律优美非常治愈",
        dialogueSpeakerPinyin = "Zhè shǒu gāngqín qǔ xuánlǜ yōuměi fēicháng zhìyù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("温柔:wēnróu", "摸:mō", "下来:xiàlái", "的:de", "头:tóu", "了:le", "小狗:xiǎogǒu", "他:Tā", "蹲:dūn", "地:de", "摸:mō"),
        correctAnswer = "他,蹲,下来,温柔,地,摸,了,摸,小狗,的,头",
        audioToSpeak = "他蹲下来温柔地摸了摸小狗的头"
    ),
    Exercise(
        id = "u218_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这首钢琴曲旋律优美非常治愈",
        targetPinyin = "Zhè shǒu gāngqín qǔ xuánlǜ yōuměi fēicháng zhìyù",
        targetTranslation = "Lagu piano ini melodinya indah dan sangat menenangkan.",
        dialogueSpeakerText = "他蹲下来温柔地摸了摸小狗的头",
        dialogueSpeakerPinyin = "Tā dūn xiàlái wēnróu de mō le mō xiǎogǒu de tóu",
        dialogueBlankIsFirst = false,
        wordChips = listOf("首:shǒu", "钢琴:gāngqín", "曲:qǔ", "非常:fēicháng", "旋律:xuánlǜ", "这:Zhè", "优美:yōuměi", "治愈:zhìyù"),
        correctAnswer = "这,首,钢琴,曲,旋律,优美,非常,治愈",
        audioToSpeak = "这首钢琴曲旋律优美非常治愈"
    ),
    Exercise(
        id = "u218_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他蹲下来温柔地摸了摸小狗的头",
        targetPinyin = "Tā dūn xiàlái wēnróu de mō le mō xiǎogǒu de tóu",
        targetTranslation = "Dia berjongkok dan mengelus kepala anak anjing dengan lembut.",
        sentenceWithBlank = "____ 蹲 下来 温柔 地 摸 了 摸 小狗 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "头:tóu", "温柔:wēnróu", "摸:mō"),
        correctAnswer = "他,头",
        audioToSpeak = "他蹲下来温柔地摸了摸小狗的头"
    ),
    Exercise(
        id = "u218_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这首钢琴曲旋律优美非常治愈",
        targetPinyin = "Zhè shǒu gāngqín qǔ xuánlǜ yōuměi fēicháng zhìyù",
        targetTranslation = "Lagu piano ini melodinya indah dan sangat menenangkan.",
        sentenceWithBlank = "____ 首 钢琴 曲 旋律 优美 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "治愈:zhìyù", "首:shǒu", "钢琴:gāngqín"),
        correctAnswer = "这,治愈",
        audioToSpeak = "这首钢琴曲旋律优美非常治愈"
    ),
    Exercise(
        id = "u218_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蹲",
        targetPinyin = "dūn",
        targetTranslation = "berjongkok",
        correctAnswer = "berjongkok",
        audioToSpeak = "蹲",
        pictureOptions = listOf(
            PictureOption("u218_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u218_s7_p1_opt1_1", "berjongkok", "", R.drawable.art_pos_down, true),
            PictureOption("u218_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u218_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u218_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "曲",
        targetPinyin = "qǔ",
        targetTranslation = "lagu / melodi",
        correctAnswer = "lagu / melodi",
        audioToSpeak = "曲",
        pictureOptions = listOf(
            PictureOption("u218_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u218_s7_p1_opt2_1", "lagu / melodi", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u218_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u218_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u218_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u218_s7_p1_m3_1", "蹲", "dūn", "berjongkok"),
            MatchPairItem("u218_s7_p1_m3_2", "曲", "qǔ", "lagu / melodi")
        )
    ),

    Exercise(
        id = "u218_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berjongkok",
        sentenceWithBlank = "蹲 (________)",
        targetHanzi = "蹲",
        targetPinyin = "dūn",
        correctAnswer = "dun",
        keyboardKeys = listOf("d", "u", "n", "a", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "蹲"
    ),

    Exercise(
        id = "u218_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lagu / melodi",
        sentenceWithBlank = "曲 (________)",
        targetHanzi = "曲",
        targetPinyin = "qǔ",
        correctAnswer = "qu",
        keyboardKeys = listOf("q", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "曲"
    ),

    Exercise(
        id = "u218_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 蹲 下来 温柔 地 摸 了 摸 小狗 的 头",
        targetPinyin = "Tā dūn xiàlái wēnróu de mō le mō xiǎogǒu de tóu",
        targetTranslation = "Dia berjongkok dan mengelus kepala anak anjing dengan lembut.",
        correctAnswer = "Dia berjongkok dan mengelus kepala anak anjing dengan lembut.",
        audioToSpeak = "他蹲下来温柔地摸了摸小狗的头",
        options = listOf(
            "Dia berjongkok dan mengelus kepala anak anjing dengan lembut.",
            "Kakek suka mengoleksi berbagai perangko antik.",
            "Musim semi tiba, segala makhluk bangkit, di mana-mana hijau segar.",
            "Kami baru menanam tiga batang pohon osmanthus di halaman."
        )
    ),

    Exercise(
        id = "u218_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 首 钢琴 曲 旋律 优美 非常 治愈",
        targetPinyin = "Zhè shǒu gāngqín qǔ xuánlǜ yōuměi fēicháng zhìyù",
        targetTranslation = "Lagu piano ini melodinya indah dan sangat menenangkan.",
        correctAnswer = "Lagu piano ini melodinya indah dan sangat menenangkan.",
        illustrationRes = 0,
        audioToSpeak = "这首钢琴曲旋律优美非常治愈",
        options = listOf(
            "Lagu piano ini melodinya indah dan sangat menenangkan.",
            "Setiap posisi memiliki tanggung jawab kerja yang jelas.",
            "Dia berjongkok dan mengelus kepala anak anjing dengan lembut.",
            "Berjongkok terlalu lama lalu mendadak berdiri mudah pusing."
        )
    ),

    Exercise(
        id = "u218_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia berjongkok dan mengelus kepala anak anjing dengan lembut.",
        targetHanzi = "他 蹲 下来 温柔 地 摸 了 摸 小狗 的 头",
        targetPinyin = "Tā dūn xiàlái wēnróu de mō le mō xiǎogǒu de tóu",
        wordChips = listOf("温柔:wēnróu", "摸:mō", "下来:xiàlái", "的:de", "头:tóu", "了:le", "小狗:xiǎogǒu", "他:Tā", "蹲:dūn", "地:de", "摸:mō"),
        correctAnswer = "他,蹲,下来,温柔,地,摸,了,摸,小狗,的,头",
        illustrationRes = 0,
        audioToSpeak = "他蹲下来温柔地摸了摸小狗的头"
    ),

    Exercise(
        id = "u218_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lagu piano ini melodinya indah dan sangat menenangkan.",
        targetHanzi = "这 首 钢琴 曲 旋律 优美 非常 治愈",
        targetPinyin = "Zhè shǒu gāngqín qǔ xuánlǜ yōuměi fēicháng zhìyù",
        wordChips = listOf("首:shǒu", "钢琴:gāngqín", "曲:qǔ", "非常:fēicháng", "旋律:xuánlǜ", "这:Zhè", "优美:yōuměi", "治愈:zhìyù"),
        correctAnswer = "这,首,钢琴,曲,旋律,优美,非常,治愈",
        audioToSpeak = "这首钢琴曲旋律优美非常治愈"
    )
)

val bab218Stage7Part2Exercises = listOf(
    Exercise(
        id = "u218_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "曲",
        targetPinyin = "qǔ",
        targetTranslation = "lagu / melodi",
        correctAnswer = "lagu / melodi",
        audioToSpeak = "曲",
        pictureOptions = listOf(
            PictureOption("u218_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u218_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u218_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u218_s7_p2_opt1_1", "lagu / melodi", "", R.drawable.art_digi_music_sing, true)
        )
    ),

    Exercise(
        id = "u218_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蹲",
        targetPinyin = "dūn",
        targetTranslation = "berjongkok",
        correctAnswer = "berjongkok",
        audioToSpeak = "蹲",
        pictureOptions = listOf(
            PictureOption("u218_s7_p2_q2_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u218_s7_p2_q2_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u218_s7_p2_q2_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u218_s7_p2_q2_pc1_opt3", "berjongkok", "", R.drawable.art_pos_down, true)
        )
    ),
    Exercise(
        id = "u218_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u218_s7_p2_m2_1", "蹲", "dūn", "berjongkok"),
            MatchPairItem("u218_s7_p2_m2_2", "曲", "qǔ", "lagu / melodi")
        )
    ),

    Exercise(
        id = "u218_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lagu / melodi",
        sentenceWithBlank = "曲 (________)",
        targetHanzi = "曲",
        targetPinyin = "qǔ",
        correctAnswer = "qu",
        keyboardKeys = listOf("q", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "曲"
    ),

    Exercise(
        id = "u218_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "蹲 太 久 突然 站 起来 容易 头晕",
        targetPinyin = "Dūn tài jiǔ tūrán zhàn qǐlái róngyì tóuyūn",
        targetTranslation = "Berjongkok terlalu lama lalu mendadak berdiri mudah pusing.",
        correctAnswer = "Berjongkok terlalu lama lalu mendadak berdiri mudah pusing.",
        audioToSpeak = "蹲太久突然站起来容易头晕",
        options = listOf(
            "Berjongkok terlalu lama lalu mendadak berdiri mudah pusing.",
            "Musim semi tiba, segala makhluk bangkit, di mana-mana hijau segar.",
            "Kami baru menanam tiga batang pohon osmanthus di halaman.",
            "Akademi seni ini setiap tahun menerima lima ratus mahasiswa baru."
        )
    ),

    Exercise(
        id = "u218_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "音乐会 上 演奏 了 几 首 经典 民乐 曲",
        targetPinyin = "Yīnyuèhuì shàng yǎnzòu le jǐ shǒu jīngdiǎn mínyuè qǔ",
        targetTranslation = "Di konser dimainkan beberapa melodi musik tradisional klasik.",
        correctAnswer = "Di konser dimainkan beberapa melodi musik tradisional klasik.",
        illustrationRes = 0,
        audioToSpeak = "音乐会上演奏了几首经典民乐曲",
        options = listOf(
            "Di konser dimainkan beberapa melodi musik tradisional klasik.",
            "Dia berjongkok dan mengelus kepala anak anjing dengan lembut.",
            "Lagu piano ini melodinya indah dan sangat menenangkan.",
            "Berjongkok terlalu lama lalu mendadak berdiri mudah pusing."
        )
    ),

    Exercise(
        id = "u218_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berjongkok terlalu lama lalu mendadak berdiri mudah pusing.",
        targetHanzi = "蹲 太 久 突然 站 起来 容易 头晕",
        targetPinyin = "Dūn tài jiǔ tūrán zhàn qǐlái róngyì tóuyūn",
        wordChips = listOf("久:jiǔ", "太:tài", "突然:tūrán", "头晕:tóuyūn", "蹲:Dūn", "站:zhàn", "起来:qǐlái", "容易:róngyì"),
        correctAnswer = "蹲,太,久,突然,站,起来,容易,头晕",
        illustrationRes = 0,
        audioToSpeak = "蹲太久突然站起来容易头晕"
    ),

    Exercise(
        id = "u218_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di konser dimainkan beberapa melodi musik tradisional klasik.",
        targetHanzi = "音乐会 上 演奏 了 几 首 经典 民乐 曲",
        targetPinyin = "Yīnyuèhuì shàng yǎnzòu le jǐ shǒu jīngdiǎn mínyuè qǔ",
        wordChips = listOf("民乐:mínyuè", "音乐会:Yīnyuèhuì", "几:jǐ", "上:shàng", "经典:jīngdiǎn", "了:le", "曲:qǔ", "演奏:yǎnzòu", "首:shǒu"),
        correctAnswer = "音乐会,上,演奏,了,几,首,经典,民乐,曲",
        audioToSpeak = "音乐会上演奏了几首经典民乐曲"
    )
)
