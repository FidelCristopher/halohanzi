package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab63Stage6Part1Exercises = listOf(
    Exercise(
        id = "u63_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请打开这个网页。",
        targetPinyin = "Qǐng dǎkāi zhège wǎngyè.",
        targetTranslation = "Tolong buka halaman web ini.",
        dialogueSpeakerText = "我收到他的回信。",
        dialogueSpeakerPinyin = "Wǒ shōudào tā de huíxìn.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这个:zhège", "打开:dǎkāi", "网页。:wǎngyè.", "请:Qǐng"),
        correctAnswer = "请,打开,这个,网页。",
        audioToSpeak = "请打开这个网页。"
    ),
    Exercise(
        id = "u63_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我收到他的回信。",
        targetPinyin = "Wǒ shōudào tā de huíxìn.",
        targetTranslation = "Saya menerima surat balasannya.",
        dialogueSpeakerText = "请打开这个网页。",
        dialogueSpeakerPinyin = "Qǐng dǎkāi zhège wǎngyè.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "收到:shōudào", "回信。:huíxìn.", "他:tā", "我:Wǒ"),
        correctAnswer = "我,收到,他,的,回信。",
        audioToSpeak = "我收到他的回信。"
    ),
    Exercise(
        id = "u63_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请打开这个网页。",
        targetPinyin = "Qǐng dǎkāi zhège wǎngyè.",
        targetTranslation = "Tolong buka halaman web ini.",
        sentenceWithBlank = "____ 打开 这个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "网页。:wǎngyè.", "这个:zhège", "打开:dǎkāi"),
        correctAnswer = "请,网页。",
        audioToSpeak = "请打开这个网页。"
    ),
    Exercise(
        id = "u63_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我收到他的回信。",
        targetPinyin = "Wǒ shōudào tā de huíxìn.",
        targetTranslation = "Saya menerima surat balasannya.",
        sentenceWithBlank = "____ 收到 他 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "回信。:huíxìn.", "的:de", "收到:shōudào"),
        correctAnswer = "我,回信。",
        audioToSpeak = "我收到他的回信。"
    ),
    Exercise(
        id = "u63_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回信",
        targetPinyin = "huíxìn",
        targetTranslation = "Membalas surat / balasan",
        correctAnswer = "Membalas surat / balasan",
        audioToSpeak = "回信",
        pictureOptions = listOf(
            PictureOption("u63_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u63_s6_p1_opt1_1", "Membalas surat / balasan", "", R.drawable.art_rel_care, true),
            PictureOption("u63_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u63_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u63_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "填写",
        targetPinyin = "tiánxiě",
        targetTranslation = "Mengisi formulir",
        correctAnswer = "Mengisi formulir",
        audioToSpeak = "填写",
        pictureOptions = listOf(
            PictureOption("u63_s6_p1_opt2_1", "Mengisi formulir", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u63_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u63_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u63_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u63_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网页",
        targetPinyin = "wǎngyè",
        targetTranslation = "Halaman web",
        correctAnswer = "Halaman web",
        audioToSpeak = "网页",
        pictureOptions = listOf(
            PictureOption("u63_s6_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u63_s6_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u63_s6_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u63_s6_p1_q3_pc1_opt1", "Halaman web", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u63_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s6_p1_m3_1", "回信", "huíxìn", "Membalas surat / balasan"),
            MatchPairItem("u63_s6_p1_m3_2", "填写", "tiánxiě", "Mengisi formulir"),
            MatchPairItem("u63_s6_p1_m3_3", "网页", "wǎngyè", "Halaman web")
        )
    ),

    Exercise(
        id = "u63_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Membalas surat / balasan",
        sentenceWithBlank = "回信 (________)",
        targetHanzi = "回信",
        targetPinyin = "huíxìn",
        correctAnswer = "huixin",
        keyboardKeys = listOf("h", "u", "i", "x", "n", "a", "e", "o", "g", "s", "t", "l"),
        audioToSpeak = "回信"
    ),

    Exercise(
        id = "u63_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengisi formulir",
        sentenceWithBlank = "填写 (________)",
        targetHanzi = "填写",
        targetPinyin = "tiánxiě",
        correctAnswer = "tianxie",
        keyboardKeys = listOf("t", "i", "a", "n", "x", "e", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "填写"
    ),

    Exercise(
        id = "u63_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 打开 这个 网页。",
        targetPinyin = "Qǐng dǎkāi zhège wǎngyè.",
        targetTranslation = "Tolong buka halaman web ini.",
        correctAnswer = "Tolong buka halaman web ini.",
        audioToSpeak = "请打开这个网页。",
        options = listOf(
            "Tolong buka halaman web ini.",
            "Saya adalah pembaca.",
            "Siapa pengarang artikel ini?",
            "Sejak kecil saya ingin menjadi penulis."
        )
    ),

    Exercise(
        id = "u63_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 收到 他 的 回信。",
        targetPinyin = "Wǒ shōudào tā de huíxìn.",
        targetTranslation = "Saya menerima surat balasannya.",
        correctAnswer = "Saya menerima surat balasannya.",
        illustrationRes = 0,
        audioToSpeak = "我收到他的回信。",
        options = listOf(
            "Saya menerima surat balasannya.",
            "Tolong buka halaman web ini.",
            "Tolong isi nama dan nomor telepon dengan teliti.",
            "Besok saya membalas surat teman lama."
        )
    ),

    Exercise(
        id = "u63_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong buka halaman web ini.",
        targetHanzi = "请 打开 这个 网页。",
        targetPinyin = "Qǐng dǎkāi zhège wǎngyè.",
        wordChips = listOf("这个:zhège", "打开:dǎkāi", "网页。:wǎngyè.", "请:Qǐng"),
        correctAnswer = "请,打开,这个,网页。",
        illustrationRes = 0,
        audioToSpeak = "请打开这个网页。"
    ),

    Exercise(
        id = "u63_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya menerima surat balasannya.",
        targetHanzi = "我 收到 他 的 回信。",
        targetPinyin = "Wǒ shōudào tā de huíxìn.",
        wordChips = listOf("的:de", "收到:shōudào", "回信。:huíxìn.", "他:tā", "我:Wǒ"),
        correctAnswer = "我,收到,他,的,回信。",
        audioToSpeak = "我收到他的回信。"
    )
)

val bab63Stage6Part2Exercises = listOf(
    Exercise(
        id = "u63_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "填写",
        targetPinyin = "tiánxiě",
        targetTranslation = "Mengisi formulir",
        correctAnswer = "Mengisi formulir",
        audioToSpeak = "填写",
        pictureOptions = listOf(
            PictureOption("u63_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u63_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u63_s6_p2_opt1_1", "Mengisi formulir", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u63_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u63_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网页",
        targetPinyin = "wǎngyè",
        targetTranslation = "Halaman web",
        correctAnswer = "Halaman web",
        audioToSpeak = "网页",
        pictureOptions = listOf(
            PictureOption("u63_s6_p2_opt2_1", "Halaman web", "", R.drawable.art_digi_internet, true),
            PictureOption("u63_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u63_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u63_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u63_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回信",
        targetPinyin = "huíxìn",
        targetTranslation = "Membalas surat / balasan",
        correctAnswer = "Membalas surat / balasan",
        audioToSpeak = "回信",
        pictureOptions = listOf(
            PictureOption("u63_s6_p2_q3_pc1_opt3", "Membalas surat / balasan", "", R.drawable.art_rel_care, true),
            PictureOption("u63_s6_p2_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u63_s6_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u63_s6_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u63_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s6_p2_m3_1", "回信", "huíxìn", "Membalas surat / balasan"),
            MatchPairItem("u63_s6_p2_m3_2", "填写", "tiánxiě", "Mengisi formulir"),
            MatchPairItem("u63_s6_p2_m3_3", "网页", "wǎngyè", "Halaman web")
        )
    ),

    Exercise(
        id = "u63_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengisi formulir",
        sentenceWithBlank = "填写 (________)",
        targetHanzi = "填写",
        targetPinyin = "tiánxiě",
        correctAnswer = "tianxie",
        keyboardKeys = listOf("t", "i", "a", "n", "x", "e", "o", "u", "g", "h", "s", "l"),
        audioToSpeak = "填写"
    ),

    Exercise(
        id = "u63_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Halaman web",
        sentenceWithBlank = "网页 (________)",
        targetHanzi = "网页",
        targetPinyin = "wǎngyè",
        correctAnswer = "wangye",
        keyboardKeys = listOf("w", "a", "n", "g", "y", "e", "i", "o", "u", "h", "s", "t"),
        audioToSpeak = "网页"
    ),

    Exercise(
        id = "u63_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 仔细 填写 名字 和 电话。",
        targetPinyin = "Qǐng zǐxì tiánxiě míngzi hé diànhuà.",
        targetTranslation = "Tolong isi nama dan nomor telepon dengan teliti.",
        correctAnswer = "Tolong isi nama dan nomor telepon dengan teliti.",
        audioToSpeak = "请仔细填写名字和电话。",
        options = listOf(
            "Tolong isi nama dan nomor telepon dengan teliti.",
            "Siapa pengarang artikel ini?",
            "Sejak kecil saya ingin menjadi penulis.",
            "Saya menulis buku harian setiap hari."
        )
    ),

    Exercise(
        id = "u63_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 明天 给 老 朋友 回信。",
        targetPinyin = "Wǒ míngtiān gěi lǎo péngyou huíxìn.",
        targetTranslation = "Besok saya membalas surat teman lama.",
        correctAnswer = "Besok saya membalas surat teman lama.",
        illustrationRes = 0,
        audioToSpeak = "我明天给老朋友回信。",
        options = listOf(
            "Besok saya membalas surat teman lama.",
            "Saya menerima surat balasannya.",
            "Tolong isi nama dan nomor telepon dengan teliti.",
            "Saya sangat menyayangi orang tua saya."
        )
    ),

    Exercise(
        id = "u63_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong isi nama dan nomor telepon dengan teliti.",
        targetHanzi = "请 仔细 填写 名字 和 电话。",
        targetPinyin = "Qǐng zǐxì tiánxiě míngzi hé diànhuà.",
        wordChips = listOf("和:hé", "填写:tiánxiě", "电话。:diànhuà.", "名字:míngzi", "请:Qǐng", "仔细:zǐxì"),
        correctAnswer = "请,仔细,填写,名字,和,电话。",
        illustrationRes = 0,
        audioToSpeak = "请仔细填写名字和电话。"
    ),

    Exercise(
        id = "u63_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Besok saya membalas surat teman lama.",
        targetHanzi = "我 明天 给 老 朋友 回信。",
        targetPinyin = "Wǒ míngtiān gěi lǎo péngyou huíxìn.",
        wordChips = listOf("朋友:péngyou", "老:lǎo", "回信。:huíxìn.", "给:gěi", "我:Wǒ", "明天:míngtiān"),
        correctAnswer = "我,明天,给,老,朋友,回信。",
        audioToSpeak = "我明天给老朋友回信。"
    )
)
