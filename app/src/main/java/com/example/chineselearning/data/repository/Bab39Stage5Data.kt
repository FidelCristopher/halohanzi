package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 39 - Stage 5: Mengambil Foto, Negara & Dunia
 * Kosakata: 拍照 (pāizhào), 国家 (guójiā), 世界 (shìjiè)
 */

val bab39Stage5Part1Exercises = listOf(
    Exercise(
        id = "u39_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请帮我们拍张照吧",
        targetPinyin = "Qǐngbāng wǒmen pāizhāng zhào ba",
        targetTranslation = "Tolong bantu ambilkan foto kami ya.",
        dialogueSpeakerText = "世界各地文化各有特色",
        dialogueSpeakerPinyin = "Shìjiè gèdì wénhuà gèyǒu tèsè",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请帮:Qǐngbāng", "照:zhào", "吧:ba", "拍张:pāizhāng", "我们:wǒmen"),
        correctAnswer = "请帮,我们,拍张,照,吧",
        audioToSpeak = "请帮我们拍张照吧。"
    ),
    Exercise(
        id = "u39_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "世界各地文化各有特色",
        targetPinyin = "Shìjiè gèdì wénhuà gèyǒu tèsè",
        targetTranslation = "Budaya di berbagai penjuru dunia punya keunikan masing-masing.",
        dialogueSpeakerText = "请帮我们拍张照吧",
        dialogueSpeakerPinyin = "Qǐngbāng wǒmen pāizhāng zhào ba",
        dialogueBlankIsFirst = false,
        wordChips = listOf("文化:wénhuà", "世界:Shìjiè", "各有:gèyǒu", "特色:tèsè", "各地:gèdì"),
        correctAnswer = "世界,各地,文化,各有,特色",
        audioToSpeak = "世界各地文化各有特色。"
    ),
    Exercise(
        id = "u39_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请帮我们拍张照吧",
        targetPinyin = "Qǐngbāng wǒmen pāizhāng zhào ba",
        targetTranslation = "Tolong bantu ambilkan foto kami ya.",
        sentenceWithBlank = "____ 我们 拍张 照 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请帮:Qǐngbāng", "吧:ba", "照:zhào", "拍张:pāizhāng"),
        correctAnswer = "请帮,吧",
        audioToSpeak = "请帮我们拍张照吧。"
    ),
    Exercise(
        id = "u39_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "世界各地文化各有特色",
        targetPinyin = "Shìjiè gèdì wénhuà gèyǒu tèsè",
        targetTranslation = "Budaya di berbagai penjuru dunia punya keunikan masing-masing.",
        sentenceWithBlank = "____ 各地 文化 各有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("世界:Shìjiè", "特色:tèsè", "文化:wénhuà", "各有:gèyǒu"),
        correctAnswer = "世界,特色",
        audioToSpeak = "世界各地文化各有特色。"
    ),
    Exercise(
        id = "u39_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拍照",
        targetPinyin = "pāizhào",
        targetTranslation = "mengambil foto",
        correctAnswer = "mengambil foto",
        audioToSpeak = "拍照",
        pictureOptions = listOf(
            PictureOption("u39_s5_p1_p1_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u39_s5_p1_p1_1", "mengambil foto", "", R.drawable.art_digi_camera, true),
            PictureOption("u39_s5_p1_p1_4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u39_s5_p1_p1_2", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u39_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国家",
        targetPinyin = "guójiā",
        targetTranslation = "negara",
        correctAnswer = "negara",
        audioToSpeak = "国家",
        pictureOptions = listOf(
            PictureOption("u39_s5_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u39_s5_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u39_s5_p1_p2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u39_s5_p1_p2_1", "negara", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u39_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宾馆",
        targetPinyin = "bīnguǎn",
        targetTranslation = "hotel / wisma",
        correctAnswer = "hotel / wisma",
        audioToSpeak = "宾馆",
        pictureOptions = listOf(
            PictureOption("u39_s5_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u39_s5_p1_q3_pc1_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u39_s5_p1_q3_pc1_opt1", "hotel / wisma", "", R.drawable.art_tour_hotel, true),
            PictureOption("u39_s5_p1_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u39_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "护照",
        targetPinyin = "hùzhào",
        targetTranslation = "paspor",
        correctAnswer = "paspor",
        audioToSpeak = "护照",
        pictureOptions = listOf(
            PictureOption("u39_s5_p1_q3_pc2_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u39_s5_p1_q3_pc2_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u39_s5_p1_q3_pc2_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u39_s5_p1_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, true)
        )
    ),
    Exercise(
        id = "u39_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s5_p1_q3_1", "拍照", "pāizhào", "mengambil foto"),
            MatchPairItem("u39_s5_p1_q3_2", "国家", "guójiā", "negara"),
            MatchPairItem("u39_s5_p1_q3_3", "宾馆", "bīnguǎn", "hotel / wisma"),
            MatchPairItem("u39_s5_p1_q3_4", "护照", "hùzhào", "paspor")
        )
    ),
    Exercise(
        id = "u39_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengambil foto",
        sentenceWithBlank = "拍照 (________)",
        targetHanzi = "拍照",
        targetPinyin = "pāizhào",
        correctAnswer = "paizhao",
        keyboardKeys = listOf("p", "a", "i", "z", "h", "o", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "拍照"
    ),
    Exercise(
        id = "u39_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "negara",
        sentenceWithBlank = "国家 (________)",
        targetHanzi = "国家",
        targetPinyin = "guójiā",
        correctAnswer = "guojia",
        keyboardKeys = listOf("g", "u", "o", "j", "i", "a", "e", "b", "d", "h", "l", "m"),
        audioToSpeak = "国家"
    ),
    Exercise(
        id = "u39_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请帮 我们 拍张 照 吧",
        targetPinyin = "Qǐngbāng wǒmen pāizhāng zhào ba",
        targetTranslation = "Tolong bantu ambilkan foto kami ya.",
        options = listOf(
            "Tolong bantu ambilkan foto kami ya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong bantu ambilkan foto kami ya.",
        audioToSpeak = "请帮我们拍张照吧。"
    ),
    Exercise(
        id = "u39_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "世界 各地 文化 各有 特色",
        targetPinyin = "Shìjiè gèdì wénhuà gèyǒu tèsè",
        targetTranslation = "Budaya di berbagai penjuru dunia punya keunikan masing-masing.",
        options = listOf(
            "Budaya di berbagai penjuru dunia punya keunikan masing-masing.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Budaya di berbagai penjuru dunia punya keunikan masing-masing.",
        audioToSpeak = "世界各地文化各有特色。"
    ),
    Exercise(
        id = "u39_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请帮 我们 拍张 照 吧",
        targetPinyin = "Qǐngbāng wǒmen pāizhāng zhào ba",
        targetTranslation = "Tolong bantu ambilkan foto kami ya.",
        sentenceWithBlank = "Arti dari 「拍照」 adalah ________.",
        options = listOf("paspor", "wisatawan", "mengambil foto", "hotel"),
        correctAnswer = "mengambil foto",
        audioToSpeak = "请帮我们拍张照吧。"
    ),
    Exercise(
        id = "u39_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong bantu ambilkan foto kami ya.",
        targetHanzi = "请帮 我们 拍张 照 吧",
        targetPinyin = "Qǐngbāng wǒmen pāizhāng zhào ba",
        wordChips = listOf("请帮:Qǐngbāng", "照:zhào", "吧:ba", "拍张:pāizhāng", "我们:wǒmen"),
        correctAnswer = "请帮,我们,拍张,照,吧",
        illustrationRes = 0,
        audioToSpeak = "请帮我们拍张照吧。"
    ),
    Exercise(
        id = "u39_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Budaya di berbagai penjuru dunia punya keunikan masing-masing.",
        targetHanzi = "世界 各地 文化 各有 特色",
        targetPinyin = "Shìjiè gèdì wénhuà gèyǒu tèsè",
        wordChips = listOf("文化:wénhuà", "世界:Shìjiè", "各有:gèyǒu", "特色:tèsè", "各地:gèdì"),
        correctAnswer = "世界,各地,文化,各有,特色",
        audioToSpeak = "世界各地文化各有特色。"
    )
)

val bab39Stage5Part2Exercises = listOf(
    Exercise(
        id = "u39_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国家",
        targetPinyin = "guójiā",
        targetTranslation = "negara",
        correctAnswer = "negara",
        audioToSpeak = "国家",
        pictureOptions = listOf(
            PictureOption("u39_s5_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u39_s5_p2_p1_1", "negara", "", R.drawable.art_law_court, true),
            PictureOption("u39_s5_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u39_s5_p2_p1_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u39_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "世界",
        targetPinyin = "shìjiè",
        targetTranslation = "dunia",
        correctAnswer = "dunia",
        audioToSpeak = "世界",
        pictureOptions = listOf(
            PictureOption("u39_s5_p2_p2_1", "dunia", "", R.drawable.art_tour_passport, true),
            PictureOption("u39_s5_p2_p2_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u39_s5_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u39_s5_p2_p2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u39_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宾馆",
        targetPinyin = "bīnguǎn",
        targetTranslation = "hotel / wisma",
        correctAnswer = "hotel / wisma",
        audioToSpeak = "宾馆",
        pictureOptions = listOf(
            PictureOption("u39_s5_p2_q3_pc1_opt3", "hotel / wisma", "", R.drawable.art_tour_hotel, true),
            PictureOption("u39_s5_p2_q3_pc1_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u39_s5_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u39_s5_p2_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u39_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "护照",
        targetPinyin = "hùzhào",
        targetTranslation = "paspor",
        correctAnswer = "paspor",
        audioToSpeak = "护照",
        pictureOptions = listOf(
            PictureOption("u39_s5_p2_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, true),
            PictureOption("u39_s5_p2_q3_pc2_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u39_s5_p2_q3_pc2_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u39_s5_p2_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u39_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s5_p2_q3_1", "国家", "guójiā", "negara"),
            MatchPairItem("u39_s5_p2_q3_2", "世界", "shìjiè", "dunia"),
            MatchPairItem("u39_s5_p2_q3_3", "宾馆", "bīnguǎn", "hotel / wisma"),
            MatchPairItem("u39_s5_p2_q3_4", "护照", "hùzhào", "paspor")
        )
    ),
    Exercise(
        id = "u39_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "negara",
        sentenceWithBlank = "国家 (________)",
        targetHanzi = "国家",
        targetPinyin = "guójiā",
        correctAnswer = "guojia",
        keyboardKeys = listOf("g", "u", "o", "j", "i", "a", "e", "b", "d", "h", "l", "m"),
        audioToSpeak = "国家"
    ),
    Exercise(
        id = "u39_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dunia",
        sentenceWithBlank = "世界 (________)",
        targetHanzi = "世界",
        targetPinyin = "shìjiè",
        correctAnswer = "shijie",
        keyboardKeys = listOf("s", "h", "i", "j", "e", "a", "o", "u", "b", "d", "g", "l"),
        audioToSpeak = "世界"
    ),
    Exercise(
        id = "u39_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "博物馆 部分展厅 禁止 拍照请 大家留意 提示牌",
        targetPinyin = "Bówùguǎn bùfenzhǎntīng jìnzhǐ pāizhàoqǐng dàjiāliúyì tíshìpái",
        targetTranslation = "Sebagian ruang pamer museum dilarang memotret, harap perhatikan papan petunjuk.",
        options = listOf(
            "Sebagian ruang pamer museum dilarang memotret, harap perhatikan papan petunjuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebagian ruang pamer museum dilarang memotret, harap perhatikan papan petunjuk.",
        audioToSpeak = "博物馆部分展厅禁止拍照请大家留意提示牌。"
    ),
    Exercise(
        id = "u39_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多去不同 国家看看 能让 我们更 了解这个 世界",
        targetPinyin = "Duōqùbùtóng guójiākànkan néngràng wǒmengèng liǎojiězhègè shìjiè",
        targetTranslation = "Lebih sering berkunjung ke berbagai negara membuat kita makin mengenal dunia ini.",
        options = listOf(
            "Lebih sering berkunjung ke berbagai negara membuat kita makin mengenal dunia ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lebih sering berkunjung ke berbagai negara membuat kita makin mengenal dunia ini.",
        audioToSpeak = "多去不同国家看看能让我们更了解这个世界。"
    ),
    Exercise(
        id = "u39_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "博物馆 部分展厅 禁止 拍照请 大家留意 提示牌",
        targetPinyin = "Bówùguǎn bùfenzhǎntīng jìnzhǐ pāizhàoqǐng dàjiāliúyì tíshìpái",
        targetTranslation = "Sebagian ruang pamer museum dilarang memotret, harap perhatikan papan petunjuk.",
        sentenceWithBlank = "Arti dari 「国家」 adalah ________.",
        options = listOf("paspor", "negara", "wisatawan", "hotel"),
        correctAnswer = "negara",
        audioToSpeak = "博物馆部分展厅禁止拍照请大家留意提示牌。"
    ),
    Exercise(
        id = "u39_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebagian ruang pamer museum dilarang memotret, harap perhatikan papan petunjuk.",
        targetHanzi = "博物馆 部分展厅 禁止 拍照请 大家留意 提示牌",
        targetPinyin = "Bówùguǎn bùfenzhǎntīng jìnzhǐ pāizhàoqǐng dàjiāliúyì tíshìpái",
        wordChips = listOf("博物馆:Bówùguǎn", "大家留意:dàjiāliúyì", "提示牌:tíshìpái", "禁止:jìnzhǐ", "拍照请:pāizhàoqǐng", "部分展厅:bùfenzhǎntīng"),
        correctAnswer = "博物馆,部分展厅,禁止,拍照请,大家留意,提示牌",
        illustrationRes = 0,
        audioToSpeak = "博物馆部分展厅禁止拍照请大家留意提示牌。"
    ),
    Exercise(
        id = "u39_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Lebih sering berkunjung ke berbagai negara membuat kita makin mengenal dunia ini.",
        targetHanzi = "多去不同 国家看看 能让 我们更 了解这个 世界",
        targetPinyin = "Duōqùbùtóng guójiākànkan néngràng wǒmengèng liǎojiězhègè shìjiè",
        wordChips = listOf("多去不同:Duōqùbùtóng", "世界:shìjiè", "国家看看:guójiākànkan", "了解这个:liǎojiězhègè", "我们更:wǒmengèng", "能让:néngràng"),
        correctAnswer = "多去不同,国家看看,能让,我们更,了解这个,世界",
        audioToSpeak = "多去不同国家看看能让我们更了解这个世界。"
    )
)
