package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab170Stage1Part1Exercises = listOf(
    Exercise(
        id = "u170_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "书架上有很多书。",
        targetPinyin = "Shūjià shàng yǒu hěnduōshū.",
        targetTranslation = "Di atas rak buku ada banyak buku.",
        dialogueSpeakerText = "这本书刚刚出版。",
        dialogueSpeakerPinyin = "Zhèběn shū gānggāng chūbǎn.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("书架:Shūjià", "很多书。:hěnduōshū.", "上:shàng", "有:yǒu"),
        correctAnswer = "书架,上,有,很多书。",
        audioToSpeak = "书架上有很多书。"
    ),
    Exercise(
        id = "u170_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这本书刚刚出版。",
        targetPinyin = "Zhèběn shū gānggāng chūbǎn.",
        targetTranslation = "Buku ini baru saja diterbitkan.",
        dialogueSpeakerText = "书架上有很多书。",
        dialogueSpeakerPinyin = "Shūjià shàng yǒu hěnduōshū.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这本:Zhèběn", "书:shū", "出版。:chūbǎn.", "刚刚:gānggāng"),
        correctAnswer = "这本,书,刚刚,出版。",
        audioToSpeak = "这本书刚刚出版。"
    ),
    Exercise(
        id = "u170_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "书架上有很多书。",
        targetPinyin = "Shūjià shàng yǒu hěnduōshū.",
        targetTranslation = "Di atas rak buku ada banyak buku.",
        sentenceWithBlank = "____ 上 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("书架:Shūjià", "很多书。:hěnduōshū.", "上:shàng", "有:yǒu"),
        correctAnswer = "书架,很多书。",
        audioToSpeak = "书架上有很多书。"
    ),
    Exercise(
        id = "u170_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这本书刚刚出版。",
        targetPinyin = "Zhèběn shū gānggāng chūbǎn.",
        targetTranslation = "Buku ini baru saja diterbitkan.",
        sentenceWithBlank = "____ 书 刚刚 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这本:Zhèběn", "出版。:chūbǎn.", "书:shū", "刚刚:gānggāng"),
        correctAnswer = "这本,出版。",
        audioToSpeak = "这本书刚刚出版。"
    ),
    Exercise(
        id = "u170_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "图书",
        targetPinyin = "túshū",
        targetTranslation = "Buku",
        correctAnswer = "Buku",
        audioToSpeak = "图书",
        pictureOptions = listOf(
            PictureOption("u170_s1_p1_opt1_1", "Buku", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u170_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u170_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u170_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u170_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书架",
        targetPinyin = "shūjià",
        targetTranslation = "Rak buku",
        correctAnswer = "Rak buku",
        audioToSpeak = "书架",
        pictureOptions = listOf(
            PictureOption("u170_s1_p1_opt2_1", "Rak buku", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u170_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u170_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u170_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u170_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出版",
        targetPinyin = "chūbǎn",
        targetTranslation = "Menerbitkan",
        correctAnswer = "Menerbitkan",
        audioToSpeak = "出版",
        pictureOptions = listOf(
            PictureOption("u170_s1_p1_q3_pc1_opt1", "Menerbitkan", "", R.drawable.art_pos_out, true),
            PictureOption("u170_s1_p1_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u170_s1_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u170_s1_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u170_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s1_p1_m3_1", "图书", "túshū", "Buku"),
            MatchPairItem("u170_s1_p1_m3_2", "书架", "shūjià", "Rak buku"),
            MatchPairItem("u170_s1_p1_m3_3", "出版", "chūbǎn", "Menerbitkan")
        )
    ),

    Exercise(
        id = "u170_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Buku",
        sentenceWithBlank = "图书 (________)",
        targetHanzi = "图书",
        targetPinyin = "túshū",
        correctAnswer = "tushu",
        keyboardKeys = listOf("t", "u", "s", "h", "a", "e", "i", "o", "n", "g", "l", "m"),
        audioToSpeak = "图书"
    ),

    Exercise(
        id = "u170_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rak buku",
        sentenceWithBlank = "书架 (________)",
        targetHanzi = "书架",
        targetPinyin = "shūjià",
        correctAnswer = "shujia",
        keyboardKeys = listOf("s", "h", "u", "j", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "书架"
    ),

    Exercise(
        id = "u170_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "书架 上 有 很多书。",
        targetPinyin = "Shūjià shàng yǒu hěnduōshū.",
        targetTranslation = "Di atas rak buku ada banyak buku.",
        correctAnswer = "Di atas rak buku ada banyak buku.",
        audioToSpeak = "书架上有很多书。",
        options = listOf(
            "Di atas rak buku ada banyak buku.",
            "Saya sedang menonton siaran langsung.",
            "Prakiraan cuaca mengatakan akan hujan.",
            "Banyak media datang meliput peristiwa ini."
        )
    ),

    Exercise(
        id = "u170_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这本 书 刚刚 出版。",
        targetPinyin = "Zhèběn shū gānggāng chūbǎn.",
        targetTranslation = "Buku ini baru saja diterbitkan.",
        correctAnswer = "Buku ini baru saja diterbitkan.",
        illustrationRes = 0,
        audioToSpeak = "这本书刚刚出版。",
        options = listOf(
            "Buku ini baru saja diterbitkan.",
            "Banyak media datang meliput peristiwa ini.",
            "Malam pukul delapan kami ada siaran langsung bahasa Mandarin.",
            "Saya sudah mengunggah foto."
        )
    ),

    Exercise(
        id = "u170_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di atas rak buku ada banyak buku.",
        targetHanzi = "书架 上 有 很多书。",
        targetPinyin = "Shūjià shàng yǒu hěnduōshū.",
        wordChips = listOf("书架:Shūjià", "很多书。:hěnduōshū.", "上:shàng", "有:yǒu"),
        correctAnswer = "书架,上,有,很多书。",
        illustrationRes = 0,
        audioToSpeak = "书架上有很多书。"
    ),

    Exercise(
        id = "u170_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku ini baru saja diterbitkan.",
        targetHanzi = "这本 书 刚刚 出版。",
        targetPinyin = "Zhèběn shū gānggāng chūbǎn.",
        wordChips = listOf("这本:Zhèběn", "书:shū", "出版。:chūbǎn.", "刚刚:gānggāng"),
        correctAnswer = "这本,书,刚刚,出版。",
        audioToSpeak = "这本书刚刚出版。"
    )
)

val bab170Stage1Part2Exercises = listOf(
    Exercise(
        id = "u170_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书架",
        targetPinyin = "shūjià",
        targetTranslation = "Rak buku",
        correctAnswer = "Rak buku",
        audioToSpeak = "书架",
        pictureOptions = listOf(
            PictureOption("u170_s1_p2_opt1_1", "Rak buku", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u170_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u170_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u170_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u170_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出版",
        targetPinyin = "chūbǎn",
        targetTranslation = "Menerbitkan",
        correctAnswer = "Menerbitkan",
        audioToSpeak = "出版",
        pictureOptions = listOf(
            PictureOption("u170_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u170_s1_p2_opt2_1", "Menerbitkan", "", R.drawable.art_pos_out, true),
            PictureOption("u170_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u170_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u170_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "图书",
        targetPinyin = "túshū",
        targetTranslation = "Buku",
        correctAnswer = "Buku",
        audioToSpeak = "图书",
        pictureOptions = listOf(
            PictureOption("u170_s1_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u170_s1_p2_q3_pc1_opt4", "Buku", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u170_s1_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u170_s1_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u170_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s1_p2_m3_1", "图书", "túshū", "Buku"),
            MatchPairItem("u170_s1_p2_m3_2", "书架", "shūjià", "Rak buku"),
            MatchPairItem("u170_s1_p2_m3_3", "出版", "chūbǎn", "Menerbitkan")
        )
    ),

    Exercise(
        id = "u170_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Rak buku",
        sentenceWithBlank = "书架 (________)",
        targetHanzi = "书架",
        targetPinyin = "shūjià",
        correctAnswer = "shujia",
        keyboardKeys = listOf("s", "h", "u", "j", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "书架"
    ),

    Exercise(
        id = "u170_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menerbitkan",
        sentenceWithBlank = "出版 (________)",
        targetHanzi = "出版",
        targetPinyin = "chūbǎn",
        correctAnswer = "chuban",
        keyboardKeys = listOf("c", "h", "u", "b", "a", "n", "e", "i", "o", "g", "s", "t"),
        audioToSpeak = "出版"
    ),

    Exercise(
        id = "u170_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "图书馆 里 有 很多 中文 图书。",
        targetPinyin = "Túshūguǎn lǐ yǒu hěnduō Zhōngwén túshū.",
        targetTranslation = "Di perpustakaan ada banyak buku berbahasa Mandarin.",
        correctAnswer = "Di perpustakaan ada banyak buku berbahasa Mandarin.",
        audioToSpeak = "图书馆里有很多中文图书。",
        options = listOf(
            "Di perpustakaan ada banyak buku berbahasa Mandarin.",
            "Prakiraan cuaca mengatakan akan hujan.",
            "Banyak media datang meliput peristiwa ini.",
            "Malam pukul delapan kami ada siaran langsung bahasa Mandarin."
        )
    ),

    Exercise(
        id = "u170_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 把 新书 放 在 书架上。",
        targetPinyin = "Wǒ bǎ xīnshū fàng zài shūjiàshàng.",
        targetTranslation = "Saya menaruh buku baru di atas rak buku.",
        correctAnswer = "Saya menaruh buku baru di atas rak buku.",
        illustrationRes = 0,
        audioToSpeak = "我把新书放在书架上。",
        options = listOf(
            "Saya menaruh buku baru di atas rak buku.",
            "Malam pukul delapan kami ada siaran langsung bahasa Mandarin.",
            "Saya sudah mengunggah foto.",
            "Kabar menyebar dengan sangat cepat."
        )
    ),

    Exercise(
        id = "u170_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di perpustakaan ada banyak buku berbahasa Mandarin.",
        targetHanzi = "图书馆 里 有 很多 中文 图书。",
        targetPinyin = "Túshūguǎn lǐ yǒu hěnduō Zhōngwén túshū.",
        wordChips = listOf("图书。:túshū.", "很多:hěnduō", "里:lǐ", "有:yǒu", "中文:Zhōngwén", "图书馆:Túshūguǎn"),
        correctAnswer = "图书馆,里,有,很多,中文,图书。",
        illustrationRes = 0,
        audioToSpeak = "图书馆里有很多中文图书。"
    ),

    Exercise(
        id = "u170_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya menaruh buku baru di atas rak buku.",
        targetHanzi = "我 把 新书 放 在 书架上。",
        targetPinyin = "Wǒ bǎ xīnshū fàng zài shūjiàshàng.",
        wordChips = listOf("把:bǎ", "书架上。:shūjiàshàng.", "在:zài", "我:Wǒ", "放:fàng", "新书:xīnshū"),
        correctAnswer = "我,把,新书,放,在,书架上。",
        audioToSpeak = "我把新书放在书架上。"
    )
)
