package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab99Stage1Part1Exercises = listOf(
    Exercise(
        id = "u99_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请改一下时间。",
        targetPinyin = "Qǐng gǎi yíxià shíjiān.",
        targetTranslation = "Tolong ubah waktunya sebentar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请:Qǐng", "时间。:shíjiān.", "改:gǎi", "一下:yíxià"),
        correctAnswer = "请,改,一下,时间。",
        audioToSpeak = "请改一下时间。"
    ),
    Exercise(
        id = "u99_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "前面向左转。",
        targetPinyin = "Qiánmiàn xiàng zuǒ zhuǎn.",
        targetTranslation = "Di depan belok ke kiri.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("转。:zhuǎn.", "左:zuǒ", "向:xiàng", "前面:Qiánmiàn"),
        correctAnswer = "前面,向,左,转。",
        audioToSpeak = "前面向左转。"
    ),
    Exercise(
        id = "u99_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请改一下时间。",
        targetPinyin = "Qǐng gǎi yíxià shíjiān.",
        targetTranslation = "Tolong ubah waktunya sebentar.",
        sentenceWithBlank = "____ 改 一下 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "时间。:shíjiān.", "改:gǎi", "一下:yíxià"),
        correctAnswer = "请,时间。",
        audioToSpeak = "请改一下时间。"
    ),
    Exercise(
        id = "u99_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "前面向左转。",
        targetPinyin = "Qiánmiàn xiàng zuǒ zhuǎn.",
        targetTranslation = "Di depan belok ke kiri.",
        sentenceWithBlank = "____ 向 左 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("前面:Qiánmiàn", "转。:zhuǎn.", "左:zuǒ", "向:xiàng"),
        correctAnswer = "前面,转。",
        audioToSpeak = "前面向左转。"
    ),
    Exercise(
        id = "u99_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改",
        targetPinyin = "gǎi",
        targetTranslation = "Mengubah / merevisi",
        correctAnswer = "Mengubah / merevisi",
        audioToSpeak = "改",
        pictureOptions = listOf(
            PictureOption("u99_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u99_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u99_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u99_s1_p1_opt1_1", "Mengubah / merevisi", "", R.drawable.art_edu_book_chinese, true)
        )
    ),

    Exercise(
        id = "u99_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改变",
        targetPinyin = "gǎibiàn",
        targetTranslation = "Berubah / mengubah",
        correctAnswer = "Berubah / mengubah",
        audioToSpeak = "改变",
        pictureOptions = listOf(
            PictureOption("u99_s1_p1_opt2_1", "Berubah / mengubah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u99_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u99_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u99_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u99_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转",
        targetPinyin = "zhuǎn",
        targetTranslation = "Berbelok / beralih",
        correctAnswer = "Berbelok / beralih",
        audioToSpeak = "转",
        pictureOptions = listOf(
            PictureOption("u99_s1_p1_q3_pc1_opt3", "Berbelok / beralih", "", R.drawable.art_city_plaza, true),
            PictureOption("u99_s1_p1_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u99_s1_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u99_s1_p1_q3_pc1_opt1", "komputer", "", R.drawable.art_work_computer, false)
        )
    ),
    Exercise(
        id = "u99_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s1_p1_m3_1", "改", "gǎi", "Mengubah / merevisi"),
            MatchPairItem("u99_s1_p1_m3_2", "改变", "gǎibiàn", "Berubah / mengubah"),
            MatchPairItem("u99_s1_p1_m3_3", "转", "zhuǎn", "Berbelok / beralih")
        )
    ),

    Exercise(
        id = "u99_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengubah / merevisi",
        sentenceWithBlank = "改 (________)",
        targetHanzi = "改",
        targetPinyin = "gǎi",
        correctAnswer = "gai",
        keyboardKeys = listOf("g", "a", "i", "e", "o", "u", "n", "h", "s", "t", "l", "m"),
        audioToSpeak = "改"
    ),

    Exercise(
        id = "u99_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berubah / mengubah",
        sentenceWithBlank = "改变 (________)",
        targetHanzi = "改变",
        targetPinyin = "gǎibiàn",
        correctAnswer = "gaibian",
        keyboardKeys = listOf("g", "a", "i", "b", "n", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "改变"
    ),

    Exercise(
        id = "u99_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 改 一下 时间。",
        targetPinyin = "Qǐng gǎi yíxià shíjiān.",
        targetTranslation = "Tolong ubah waktunya sebentar.",
        correctAnswer = "Tolong ubah waktunya sebentar.",
        audioToSpeak = "请改一下时间。",
        options = listOf(
            "Tolong ubah waktunya sebentar.",
            "Di depan muncul sebuah masalah.",
            "Silakan lanjutkan bicaranya.",
            "Terima kasih semuanya telah datang lagi ke acara ini."
        )
    ),

    Exercise(
        id = "u99_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "前面 向 左 转。",
        targetPinyin = "Qiánmiàn xiàng zuǒ zhuǎn.",
        targetTranslation = "Di depan belok ke kiri.",
        correctAnswer = "Di depan belok ke kiri.",
        illustrationRes = 0,
        audioToSpeak = "前面向左转。",
        options = listOf(
            "Di depan belok ke kiri.",
            "Terima kasih semuanya telah datang lagi ke acara ini.",
            "Istirahat lima menit, lalu kita lanjut belajar.",
            "Dia ingin menjadi guru."
        )
    ),

    Exercise(
        id = "u99_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong ubah waktunya sebentar.",
        targetHanzi = "请 改 一下 时间。",
        targetPinyin = "Qǐng gǎi yíxià shíjiān.",
        wordChips = listOf("请:Qǐng", "时间。:shíjiān.", "改:gǎi", "一下:yíxià"),
        correctAnswer = "请,改,一下,时间。",
        illustrationRes = 0,
        audioToSpeak = "请改一下时间。"
    ),

    Exercise(
        id = "u99_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di depan belok ke kiri.",
        targetHanzi = "前面 向 左 转。",
        targetPinyin = "Qiánmiàn xiàng zuǒ zhuǎn.",
        wordChips = listOf("转。:zhuǎn.", "左:zuǒ", "向:xiàng", "前面:Qiánmiàn"),
        correctAnswer = "前面,向,左,转。",
        audioToSpeak = "前面向左转。"
    )
)

val bab99Stage1Part2Exercises = listOf(
    Exercise(
        id = "u99_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改变",
        targetPinyin = "gǎibiàn",
        targetTranslation = "Berubah / mengubah",
        correctAnswer = "Berubah / mengubah",
        audioToSpeak = "改变",
        pictureOptions = listOf(
            PictureOption("u99_s1_p2_opt1_1", "Berubah / mengubah", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u99_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u99_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u99_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u99_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转",
        targetPinyin = "zhuǎn",
        targetTranslation = "Berbelok / beralih",
        correctAnswer = "Berbelok / beralih",
        audioToSpeak = "转",
        pictureOptions = listOf(
            PictureOption("u99_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u99_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u99_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u99_s1_p2_opt2_1", "Berbelok / beralih", "", R.drawable.art_gram_speedometer, true)
        )
    ),

    Exercise(
        id = "u99_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "改",
        targetPinyin = "gǎi",
        targetTranslation = "Mengubah / merevisi",
        correctAnswer = "Mengubah / merevisi",
        audioToSpeak = "改",
        pictureOptions = listOf(
            PictureOption("u99_s1_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u99_s1_p2_q3_pc1_opt2", "Mengubah / merevisi", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u99_s1_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u99_s1_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u99_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u99_s1_p2_m3_1", "改", "gǎi", "Mengubah / merevisi"),
            MatchPairItem("u99_s1_p2_m3_2", "改变", "gǎibiàn", "Berubah / mengubah"),
            MatchPairItem("u99_s1_p2_m3_3", "转", "zhuǎn", "Berbelok / beralih")
        )
    ),

    Exercise(
        id = "u99_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berubah / mengubah",
        sentenceWithBlank = "改变 (________)",
        targetHanzi = "改变",
        targetPinyin = "gǎibiàn",
        correctAnswer = "gaibian",
        keyboardKeys = listOf("g", "a", "i", "b", "n", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "改变"
    ),

    Exercise(
        id = "u99_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berbelok / beralih",
        sentenceWithBlank = "转 (________)",
        targetHanzi = "转",
        targetPinyin = "zhuǎn",
        correctAnswer = "zhuan",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "e", "i", "o", "g", "s", "t", "l"),
        audioToSpeak = "转"
    ),

    Exercise(
        id = "u99_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 城市 改变 了 很多。",
        targetPinyin = "Zhège chéngshì gǎibiàn le hěnduō.",
        targetTranslation = "Kota ini telah berubah sangat banyak.",
        correctAnswer = "Kota ini telah berubah sangat banyak.",
        audioToSpeak = "这个城市改变了很多。",
        options = listOf(
            "Kota ini telah berubah sangat banyak.",
            "Silakan lanjutkan bicaranya.",
            "Terima kasih semuanya telah datang lagi ke acara ini.",
            "Istirahat lima menit, lalu kita lanjut belajar."
        )
    ),

    Exercise(
        id = "u99_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 决定 改 掉 坏 习惯。",
        targetPinyin = "Tā juédìng gǎi diào huài xíguàn.",
        targetTranslation = "Dia memutuskan untuk mengubah kebiasaan buruknya.",
        correctAnswer = "Dia memutuskan untuk mengubah kebiasaan buruknya.",
        illustrationRes = 0,
        audioToSpeak = "他决定改掉坏习惯。",
        options = listOf(
            "Dia memutuskan untuk mengubah kebiasaan buruknya.",
            "Istirahat lima menit, lalu kita lanjut belajar.",
            "Dia ingin menjadi guru.",
            "Pada saat itu aku tidak di rumah."
        )
    ),

    Exercise(
        id = "u99_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kota ini telah berubah sangat banyak.",
        targetHanzi = "这个 城市 改变 了 很多。",
        targetPinyin = "Zhège chéngshì gǎibiàn le hěnduō.",
        wordChips = listOf("城市:chéngshì", "这个:Zhège", "很多。:hěnduō.", "了:le", "改变:gǎibiàn"),
        correctAnswer = "这个,城市,改变,了,很多。",
        illustrationRes = 0,
        audioToSpeak = "这个城市改变了很多。"
    ),

    Exercise(
        id = "u99_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia memutuskan untuk mengubah kebiasaan buruknya.",
        targetHanzi = "他 决定 改 掉 坏 习惯。",
        targetPinyin = "Tā juédìng gǎi diào huài xíguàn.",
        wordChips = listOf("决定:juédìng", "习惯。:xíguàn.", "坏:huài", "改:gǎi", "掉:diào", "他:Tā"),
        correctAnswer = "他,决定,改,掉,坏,习惯。",
        audioToSpeak = "他决定改掉坏习惯。"
    )
)
