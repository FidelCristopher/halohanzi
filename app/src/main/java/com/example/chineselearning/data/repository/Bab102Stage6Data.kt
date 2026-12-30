package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab102Stage6Part1Exercises = listOf(
    Exercise(
        id = "u102_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你算得真快！",
        targetPinyin = "Nǐ suàn de zhēn kuài!",
        targetTranslation = "Kamu menghitung sangat cepat!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("得:de", "算:suàn", "快！:kuài!", "你:Nǐ", "真:zhēn"),
        correctAnswer = "你,算,得,真,快！",
        audioToSpeak = "你算得真快！"
    ),
    Exercise(
        id = "u102_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我约了朋友吃饭。",
        targetPinyin = "Wǒ yuē le péngyou chīfàn.",
        targetTranslation = "Aku sudah janji makan dengan teman.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("朋友:péngyou", "约:yuē", "我:Wǒ", "吃饭。:chīfàn.", "了:le"),
        correctAnswer = "我,约,了,朋友,吃饭。",
        audioToSpeak = "我约了朋友吃饭。"
    ),
    Exercise(
        id = "u102_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你算得真快！",
        targetPinyin = "Nǐ suàn de zhēn kuài!",
        targetTranslation = "Kamu menghitung sangat cepat!",
        sentenceWithBlank = "____ 算 得 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "快！:kuài!", "得:de", "算:suàn"),
        correctAnswer = "你,快！",
        audioToSpeak = "你算得真快！"
    ),
    Exercise(
        id = "u102_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我约了朋友吃饭。",
        targetPinyin = "Wǒ yuē le péngyou chīfàn.",
        targetTranslation = "Aku sudah janji makan dengan teman.",
        sentenceWithBlank = "____ 约 了 朋友 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "吃饭。:chīfàn.", "朋友:péngyou", "约:yuē"),
        correctAnswer = "我,吃饭。",
        audioToSpeak = "我约了朋友吃饭。"
    ),
    Exercise(
        id = "u102_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "数",
        targetPinyin = "shù",
        targetTranslation = "Angka / beberapa",
        correctAnswer = "Angka / beberapa",
        audioToSpeak = "数",
        pictureOptions = listOf(
            PictureOption("u102_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u102_s6_p1_opt1_1", "Angka / beberapa", "", R.drawable.art_digi_internet, true),
            PictureOption("u102_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u102_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u102_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "算",
        targetPinyin = "suàn",
        targetTranslation = "Menghitung / terhitung",
        correctAnswer = "Menghitung / terhitung",
        audioToSpeak = "算",
        pictureOptions = listOf(
            PictureOption("u102_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u102_s6_p1_opt2_1", "Menghitung / terhitung", "", R.drawable.art_eval_trophy, true),
            PictureOption("u102_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u102_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u102_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "约",
        targetPinyin = "yuē",
        targetTranslation = "Kira-kira / membuat janji",
        correctAnswer = "Kira-kira / membuat janji",
        audioToSpeak = "约",
        pictureOptions = listOf(
            PictureOption("u102_s6_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u102_s6_p1_q3_pc1_opt4", "Kira-kira / membuat janji", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u102_s6_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u102_s6_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u102_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s6_p1_m3_1", "数", "shù", "Angka / beberapa"),
            MatchPairItem("u102_s6_p1_m3_2", "算", "suàn", "Menghitung / terhitung"),
            MatchPairItem("u102_s6_p1_m3_3", "约", "yuē", "Kira-kira / membuat janji")
        )
    ),

    Exercise(
        id = "u102_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Angka / beberapa",
        sentenceWithBlank = "数 (________)",
        targetHanzi = "数",
        targetPinyin = "shù",
        correctAnswer = "shu",
        keyboardKeys = listOf("s", "h", "u", "a", "e", "i", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "数"
    ),

    Exercise(
        id = "u102_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghitung / terhitung",
        sentenceWithBlank = "算 (________)",
        targetHanzi = "算",
        targetPinyin = "suàn",
        correctAnswer = "suan",
        keyboardKeys = listOf("s", "u", "a", "n", "e", "i", "o", "g", "h", "t", "l", "m"),
        audioToSpeak = "算"
    ),

    Exercise(
        id = "u102_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 算 得 真 快！",
        targetPinyin = "Nǐ suàn de zhēn kuài!",
        targetTranslation = "Kamu menghitung sangat cepat!",
        correctAnswer = "Kamu menghitung sangat cepat!",
        audioToSpeak = "你算得真快！",
        options = listOf(
            "Kamu menghitung sangat cepat!",
            "Aku makan dua iris roti.",
            "Di depan ada sebuah gunung yang tinggi.",
            "Ayah setiap hari membaca selembar koran."
        )
    ),

    Exercise(
        id = "u102_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 约 了 朋友 吃饭。",
        targetPinyin = "Wǒ yuē le péngyou chīfàn.",
        targetTranslation = "Aku sudah janji makan dengan teman.",
        correctAnswer = "Aku sudah janji makan dengan teman.",
        illustrationRes = 0,
        audioToSpeak = "我约了朋友吃饭。",
        options = listOf(
            "Aku sudah janji makan dengan teman.",
            "Kamu menghitung sangat cepat!",
            "Di sini ada sekitar lima puluh siswa.",
            "Tolong tulis angkanya di atas kertas."
        )
    ),

    Exercise(
        id = "u102_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu menghitung sangat cepat!",
        targetHanzi = "你 算 得 真 快！",
        targetPinyin = "Nǐ suàn de zhēn kuài!",
        wordChips = listOf("得:de", "算:suàn", "快！:kuài!", "你:Nǐ", "真:zhēn"),
        correctAnswer = "你,算,得,真,快！",
        illustrationRes = 0,
        audioToSpeak = "你算得真快！"
    ),

    Exercise(
        id = "u102_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Aku sudah janji makan dengan teman.",
        targetHanzi = "我 约 了 朋友 吃饭。",
        targetPinyin = "Wǒ yuē le péngyou chīfàn.",
        wordChips = listOf("朋友:péngyou", "约:yuē", "我:Wǒ", "吃饭。:chīfàn.", "了:le"),
        correctAnswer = "我,约,了,朋友,吃饭。",
        audioToSpeak = "我约了朋友吃饭。"
    )
)

val bab102Stage6Part2Exercises = listOf(
    Exercise(
        id = "u102_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "算",
        targetPinyin = "suàn",
        targetTranslation = "Menghitung / terhitung",
        correctAnswer = "Menghitung / terhitung",
        audioToSpeak = "算",
        pictureOptions = listOf(
            PictureOption("u102_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u102_s6_p2_opt1_1", "Menghitung / terhitung", "", R.drawable.art_etq_gift, true),
            PictureOption("u102_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u102_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u102_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "约",
        targetPinyin = "yuē",
        targetTranslation = "Kira-kira / membuat janji",
        correctAnswer = "Kira-kira / membuat janji",
        audioToSpeak = "约",
        pictureOptions = listOf(
            PictureOption("u102_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u102_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u102_s6_p2_opt2_1", "Kira-kira / membuat janji", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u102_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u102_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "数",
        targetPinyin = "shù",
        targetTranslation = "Angka / beberapa",
        correctAnswer = "Angka / beberapa",
        audioToSpeak = "数",
        pictureOptions = listOf(
            PictureOption("u102_s6_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u102_s6_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u102_s6_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u102_s6_p2_q3_pc1_opt1", "Angka / beberapa", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u102_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u102_s6_p2_m3_1", "数", "shù", "Angka / beberapa"),
            MatchPairItem("u102_s6_p2_m3_2", "算", "suàn", "Menghitung / terhitung"),
            MatchPairItem("u102_s6_p2_m3_3", "约", "yuē", "Kira-kira / membuat janji")
        )
    ),

    Exercise(
        id = "u102_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menghitung / terhitung",
        sentenceWithBlank = "算 (________)",
        targetHanzi = "算",
        targetPinyin = "suàn",
        correctAnswer = "suan",
        keyboardKeys = listOf("s", "u", "a", "n", "e", "i", "o", "g", "h", "t", "l", "m"),
        audioToSpeak = "算"
    ),

    Exercise(
        id = "u102_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kira-kira / membuat janji",
        sentenceWithBlank = "约 (________)",
        targetHanzi = "约",
        targetPinyin = "yuē",
        correctAnswer = "yue",
        keyboardKeys = listOf("y", "u", "e", "a", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "约"
    ),

    Exercise(
        id = "u102_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 约 有 五十 个 学生。",
        targetPinyin = "Zhèlǐ yuē yǒu wǔshí gè xuésheng.",
        targetTranslation = "Di sini ada sekitar lima puluh siswa.",
        correctAnswer = "Di sini ada sekitar lima puluh siswa.",
        audioToSpeak = "这里约有五十个学生。",
        options = listOf(
            "Di sini ada sekitar lima puluh siswa.",
            "Di depan ada sebuah gunung yang tinggi.",
            "Ayah setiap hari membaca selembar koran.",
            "Aku duduk di baris ketiga."
        )
    ),

    Exercise(
        id = "u102_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 把 数 写 在 纸上。",
        targetPinyin = "Qǐng bǎ shù xiě zài zhǐshàng.",
        targetTranslation = "Tolong tulis angkanya di atas kertas.",
        correctAnswer = "Tolong tulis angkanya di atas kertas.",
        illustrationRes = 0,
        audioToSpeak = "请把数写在纸上。",
        options = listOf(
            "Tolong tulis angkanya di atas kertas.",
            "Aku sudah janji makan dengan teman.",
            "Di sini ada sekitar lima puluh siswa.",
            "Apakah uang ini cukup?"
        )
    ),

    Exercise(
        id = "u102_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sini ada sekitar lima puluh siswa.",
        targetHanzi = "这里 约 有 五十 个 学生。",
        targetPinyin = "Zhèlǐ yuē yǒu wǔshí gè xuésheng.",
        wordChips = listOf("五十:wǔshí", "学生。:xuésheng.", "这里:Zhèlǐ", "约:yuē", "个:gè", "有:yǒu"),
        correctAnswer = "这里,约,有,五十,个,学生。",
        illustrationRes = 0,
        audioToSpeak = "这里约有五十个学生。"
    ),

    Exercise(
        id = "u102_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong tulis angkanya di atas kertas.",
        targetHanzi = "请 把 数 写 在 纸上。",
        targetPinyin = "Qǐng bǎ shù xiě zài zhǐshàng.",
        wordChips = listOf("请:Qǐng", "在:zài", "写:xiě", "纸上。:zhǐshàng.", "数:shù", "把:bǎ"),
        correctAnswer = "请,把,数,写,在,纸上。",
        audioToSpeak = "请把数写在纸上。"
    )
)
