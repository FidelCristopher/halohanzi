package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 273 - Stage 6: Menata, Menyeduh/Menuju & Kekurangan
 * Kosakata: 摆 (bǎi), 冲 (chōng), 短缺 (duǎnquē)
 */

val bab273Stage6Part1Exercises = listOf(
    Exercise(
        id = "u273_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "客厅茶几上摆着一盆新鲜的向日葵",
        targetPinyin = "Kètīng chájī shàng bǎi zhe yìpén xīnxiānde xiàngrìkuí",
        targetTranslation = "Di atas meja tamu diletakkan sepot bunga matahari segar.",
        dialogueSpeakerText = "早上我习惯冲一杯黑咖啡提提神",
        dialogueSpeakerPinyin = "Zǎoshang wǒ xíguàn chōng yìbēi hēikāfēi títíshén",
        dialogueBlankIsFirst = true,
        wordChips = listOf("着:zhe", "上:shàng", "新鲜的:xīnxiānde", "一盆:yìpén", "客厅:Kètīng", "摆:bǎi", "茶几:chájī", "向日葵:xiàngrìkuí"),
        correctAnswer = "客厅,茶几,上,摆,着,一盆,新鲜的,向日葵",
        audioToSpeak = "客厅茶几上摆着一盆新鲜的向日葵。"
    ),
    Exercise(
        id = "u273_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早上我习惯冲一杯黑咖啡提提神",
        targetPinyin = "Zǎoshang wǒ xíguàn chōng yìbēi hēikāfēi títíshén",
        targetTranslation = "Pagi hari saya terbiasa menyeduh secangkir kopi hitam biar segar.",
        dialogueSpeakerText = "客厅茶几上摆着一盆新鲜的向日葵",
        dialogueSpeakerPinyin = "Kètīng chájī shàng bǎi zhe yìpén xīnxiānde xiàngrìkuí",
        dialogueBlankIsFirst = false,
        wordChips = listOf("早上:Zǎoshang", "我:wǒ", "黑咖啡:hēikāfēi", "提提神:títíshén", "一杯:yìbēi", "习惯:xíguàn", "冲:chōng"),
        correctAnswer = "早上,我,习惯,冲,一杯,黑咖啡,提提神",
        audioToSpeak = "早上我习惯冲一杯黑咖啡提提神。"
    ),
    Exercise(
        id = "u273_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "客厅茶几上摆着一盆新鲜的向日葵",
        targetPinyin = "Kètīng chájī shàng bǎi zhe yìpén xīnxiānde xiàngrìkuí",
        targetTranslation = "Di atas meja tamu diletakkan sepot bunga matahari segar.",
        sentenceWithBlank = "____ 茶几 上 摆 着 一盆 新鲜的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("客厅:Kètīng", "向日葵:xiàngrìkuí", "着:zhe", "上:shàng"),
        correctAnswer = "客厅,向日葵",
        audioToSpeak = "客厅茶几上摆着一盆新鲜的向日葵。"
    ),
    Exercise(
        id = "u273_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早上我习惯冲一杯黑咖啡提提神",
        targetPinyin = "Zǎoshang wǒ xíguàn chōng yìbēi hēikāfēi títíshén",
        targetTranslation = "Pagi hari saya terbiasa menyeduh secangkir kopi hitam biar segar.",
        sentenceWithBlank = "____ 我 习惯 冲 一杯 黑咖啡 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早上:Zǎoshang", "提提神:títíshén", "我:wǒ", "黑咖啡:hēikāfēi"),
        correctAnswer = "早上,提提神",
        audioToSpeak = "早上我习惯冲一杯黑咖啡提提神。"
    ),
    Exercise(
        id = "u273_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摆",
        targetPinyin = "bǎi",
        targetTranslation = "menata / meletakkan",
        correctAnswer = "menata / meletakkan",
        audioToSpeak = "摆",
        pictureOptions = listOf(
            PictureOption("u273_s6_p1_p1_1", "menata / meletakkan", "", R.drawable.art_shop_store, true),
            PictureOption("u273_s6_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u273_s6_p1_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u273_s6_p1_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u273_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冲",
        targetPinyin = "chōng",
        targetTranslation = "menyeduh / menuju",
        correctAnswer = "menyeduh / menuju",
        audioToSpeak = "冲",
        pictureOptions = listOf(
            PictureOption("u273_s6_p1_p2_1", "menyeduh / menuju", "", R.drawable.art_pos_front, true),
            PictureOption("u273_s6_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u273_s6_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u273_s6_p1_p2_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u273_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成语",
        targetPinyin = "chéngyǔ",
        targetTranslation = "idiom / peribahasa empat aksara",
        correctAnswer = "idiom / peribahasa empat aksara",
        audioToSpeak = "成语",
        pictureOptions = listOf(
            PictureOption("u273_s6_p1_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u273_s6_p1_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u273_s6_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u273_s6_p1_q3_pc1_opt2", "idiom / peribahasa empat aksara", "", R.drawable.art_num_digits, true)
        )
    ),
    Exercise(
        id = "u273_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一帆风顺",
        targetPinyin = "yīfānfēngshùn",
        targetTranslation = "lancar jaya tanpa hambatan",
        correctAnswer = "lancar jaya tanpa hambatan",
        audioToSpeak = "一帆风顺",
        pictureOptions = listOf(
            PictureOption("u273_s6_p1_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u273_s6_p1_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u273_s6_p1_q3_pc2_opt4", "lancar jaya tanpa hambatan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u273_s6_p1_q3_pc2_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u273_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u273_s6_p1_q3_1", "摆", "bǎi", "menata / meletakkan"),
            MatchPairItem("u273_s6_p1_q3_2", "冲", "chōng", "menyeduh / menuju"),
            MatchPairItem("u273_s6_p1_q3_3", "成语", "chéngyǔ", "idiom / peribahasa empat aksara"),
            MatchPairItem("u273_s6_p1_q3_4", "一帆风顺", "yīfānfēngshùn", "lancar jaya tanpa hambatan")
        )
    ),
    Exercise(
        id = "u273_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menata / meletakkan",
        sentenceWithBlank = "摆 (________)",
        targetHanzi = "摆",
        targetPinyin = "bǎi",
        correctAnswer = "bai",
        keyboardKeys = listOf("b", "a", "i", "e", "o", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "摆"
    ),
    Exercise(
        id = "u273_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyeduh / menuju",
        sentenceWithBlank = "冲 (________)",
        targetHanzi = "冲",
        targetPinyin = "chōng",
        correctAnswer = "chong",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "a", "e", "i", "u", "b", "d", "j"),
        audioToSpeak = "冲"
    ),
    Exercise(
        id = "u273_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "客厅 茶几 上 摆 着 一盆 新鲜的 向日葵",
        targetPinyin = "Kètīng chájī shàng bǎi zhe yìpén xīnxiānde xiàngrìkuí",
        targetTranslation = "Di atas meja tamu diletakkan sepot bunga matahari segar.",
        options = listOf(
            "Di atas meja tamu diletakkan sepot bunga matahari segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di atas meja tamu diletakkan sepot bunga matahari segar.",
        audioToSpeak = "客厅茶几上摆着一盆新鲜的向日葵。"
    ),
    Exercise(
        id = "u273_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早上 我 习惯 冲 一杯 黑咖啡 提提神",
        targetPinyin = "Zǎoshang wǒ xíguàn chōng yìbēi hēikāfēi títíshén",
        targetTranslation = "Pagi hari saya terbiasa menyeduh secangkir kopi hitam biar segar.",
        options = listOf(
            "Pagi hari saya terbiasa menyeduh secangkir kopi hitam biar segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pagi hari saya terbiasa menyeduh secangkir kopi hitam biar segar.",
        audioToSpeak = "早上我习惯冲一杯黑咖啡提提神。"
    ),
    Exercise(
        id = "u273_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "客厅 茶几 上 摆 着 一盆 新鲜的 向日葵",
        targetPinyin = "Kètīng chájī shàng bǎi zhe yìpén xīnxiānde xiàngrìkuí",
        targetTranslation = "Di atas meja tamu diletakkan sepot bunga matahari segar.",
        sentenceWithBlank = "Arti dari 「摆」 adalah ________.",
        options = listOf("lancar jaya tanpa hambatan", "menata", "serba bisa", "idiom"),
        correctAnswer = "menata",
        audioToSpeak = "客厅茶几上摆着一盆新鲜的向日葵。"
    ),
    Exercise(
        id = "u273_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di atas meja tamu diletakkan sepot bunga matahari segar.",
        targetHanzi = "客厅 茶几 上 摆 着 一盆 新鲜的 向日葵",
        targetPinyin = "Kètīng chájī shàng bǎi zhe yìpén xīnxiānde xiàngrìkuí",
        wordChips = listOf("着:zhe", "上:shàng", "新鲜的:xīnxiānde", "一盆:yìpén", "客厅:Kètīng", "摆:bǎi", "茶几:chájī", "向日葵:xiàngrìkuí"),
        correctAnswer = "客厅,茶几,上,摆,着,一盆,新鲜的,向日葵",
        illustrationRes = 0,
        audioToSpeak = "客厅茶几上摆着一盆新鲜的向日葵。"
    ),
    Exercise(
        id = "u273_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pagi hari saya terbiasa menyeduh secangkir kopi hitam biar segar.",
        targetHanzi = "早上 我 习惯 冲 一杯 黑咖啡 提提神",
        targetPinyin = "Zǎoshang wǒ xíguàn chōng yìbēi hēikāfēi títíshén",
        wordChips = listOf("早上:Zǎoshang", "我:wǒ", "黑咖啡:hēikāfēi", "提提神:títíshén", "一杯:yìbēi", "习惯:xíguàn", "冲:chōng"),
        correctAnswer = "早上,我,习惯,冲,一杯,黑咖啡,提提神",
        audioToSpeak = "早上我习惯冲一杯黑咖啡提提神。"
    )
)

val bab273Stage6Part2Exercises = listOf(
    Exercise(
        id = "u273_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "冲",
        targetPinyin = "chōng",
        targetTranslation = "menyeduh / menuju",
        correctAnswer = "menyeduh / menuju",
        audioToSpeak = "冲",
        pictureOptions = listOf(
            PictureOption("u273_s6_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u273_s6_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u273_s6_p2_p1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u273_s6_p2_p1_1", "menyeduh / menuju", "", R.drawable.art_pos_front, true)
        )
    ),
    Exercise(
        id = "u273_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "短缺",
        targetPinyin = "duǎnquē",
        targetTranslation = "kekurangan pasokan",
        correctAnswer = "kekurangan pasokan",
        audioToSpeak = "短缺",
        pictureOptions = listOf(
            PictureOption("u273_s6_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u273_s6_p2_p2_1", "kekurangan pasokan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u273_s6_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u273_s6_p2_p2_2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u273_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成语",
        targetPinyin = "chéngyǔ",
        targetTranslation = "idiom / peribahasa empat aksara",
        correctAnswer = "idiom / peribahasa empat aksara",
        audioToSpeak = "成语",
        pictureOptions = listOf(
            PictureOption("u273_s6_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u273_s6_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u273_s6_p2_q3_pc1_opt2", "idiom / peribahasa empat aksara", "", R.drawable.art_num_digits, true),
            PictureOption("u273_s6_p2_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u273_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一帆风顺",
        targetPinyin = "yīfānfēngshùn",
        targetTranslation = "lancar jaya tanpa hambatan",
        correctAnswer = "lancar jaya tanpa hambatan",
        audioToSpeak = "一帆风顺",
        pictureOptions = listOf(
            PictureOption("u273_s6_p2_q3_pc2_opt2", "lancar jaya tanpa hambatan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u273_s6_p2_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u273_s6_p2_q3_pc2_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u273_s6_p2_q3_pc2_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u273_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u273_s6_p2_q3_1", "冲", "chōng", "menyeduh / menuju"),
            MatchPairItem("u273_s6_p2_q3_2", "短缺", "duǎnquē", "kekurangan pasokan"),
            MatchPairItem("u273_s6_p2_q3_3", "成语", "chéngyǔ", "idiom / peribahasa empat aksara"),
            MatchPairItem("u273_s6_p2_q3_4", "一帆风顺", "yīfānfēngshùn", "lancar jaya tanpa hambatan")
        )
    ),
    Exercise(
        id = "u273_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyeduh / menuju",
        sentenceWithBlank = "冲 (________)",
        targetHanzi = "冲",
        targetPinyin = "chōng",
        correctAnswer = "chong",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "a", "e", "i", "u", "b", "d", "j"),
        audioToSpeak = "冲"
    ),
    Exercise(
        id = "u273_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kekurangan pasokan",
        sentenceWithBlank = "短缺 (________)",
        targetHanzi = "短缺",
        targetPinyin = "duǎnquē",
        correctAnswer = "duanque",
        keyboardKeys = listOf("d", "u", "a", "n", "q", "e", "i", "o", "b", "g", "h", "j"),
        audioToSpeak = "短缺"
    ),
    Exercise(
        id = "u273_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "节约 用水 可以 有效 缓解 水资源 短缺 问题",
        targetPinyin = "Jiéyuē yòngshuǐ kěyǐ yǒuxiào huǎnjiě shuǐzīyuán duǎnquē wèntí",
        targetTranslation = "Menghemat air efektif membantu mengatasi kekurangan sumber air.",
        options = listOf(
            "Menghemat air efektif membantu mengatasi kekurangan sumber air.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menghemat air efektif membantu mengatasi kekurangan sumber air.",
        audioToSpeak = "节约用水可以有效缓解水资源短缺问题。"
    ),
    Exercise(
        id = "u273_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "快 开饭 了请 帮我 把 碗筷 摆 好",
        targetPinyin = "Kuài kāifàn leqǐng bāngwǒ bǎ wǎnkuài bǎi hǎo",
        targetTranslation = "Sebentar lagi makan, tolong bantu tata mangkuk dan sumpit.",
        options = listOf(
            "Sebentar lagi makan, tolong bantu tata mangkuk dan sumpit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebentar lagi makan, tolong bantu tata mangkuk dan sumpit.",
        audioToSpeak = "快开饭了请帮我把碗筷摆好。"
    ),
    Exercise(
        id = "u273_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "节约 用水 可以 有效 缓解 水资源 短缺 问题",
        targetPinyin = "Jiéyuē yòngshuǐ kěyǐ yǒuxiào huǎnjiě shuǐzīyuán duǎnquē wèntí",
        targetTranslation = "Menghemat air efektif membantu mengatasi kekurangan sumber air.",
        sentenceWithBlank = "Arti dari 「冲」 adalah ________.",
        options = listOf("menyeduh", "serba bisa", "lancar jaya tanpa hambatan", "idiom"),
        correctAnswer = "menyeduh",
        audioToSpeak = "节约用水可以有效缓解水资源短缺问题。"
    ),
    Exercise(
        id = "u273_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menghemat air efektif membantu mengatasi kekurangan sumber air.",
        targetHanzi = "节约 用水 可以 有效 缓解 水资源 短缺 问题",
        targetPinyin = "Jiéyuē yòngshuǐ kěyǐ yǒuxiào huǎnjiě shuǐzīyuán duǎnquē wèntí",
        wordChips = listOf("有效:yǒuxiào", "用水:yòngshuǐ", "可以:kěyǐ", "缓解:huǎnjiě", "节约:Jiéyuē", "问题:wèntí", "水资源:shuǐzīyuán", "短缺:duǎnquē"),
        correctAnswer = "节约,用水,可以,有效,缓解,水资源,短缺,问题",
        illustrationRes = 0,
        audioToSpeak = "节约用水可以有效缓解水资源短缺问题。"
    ),
    Exercise(
        id = "u273_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebentar lagi makan, tolong bantu tata mangkuk dan sumpit.",
        targetHanzi = "快 开饭 了请 帮我 把 碗筷 摆 好",
        targetPinyin = "Kuài kāifàn leqǐng bāngwǒ bǎ wǎnkuài bǎi hǎo",
        wordChips = listOf("摆:bǎi", "好:hǎo", "了请:leqǐng", "开饭:kāifàn", "把:bǎ", "碗筷:wǎnkuài", "帮我:bāngwǒ", "快:Kuài"),
        correctAnswer = "快,开饭,了请,帮我,把,碗筷,摆,好",
        audioToSpeak = "快开饭了请帮我把碗筷摆好。"
    )
)
