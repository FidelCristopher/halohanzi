package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab229Stage4Part1Exercises = listOf(
    Exercise(
        id = "u229_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "从家到机场大约有四十分钟的路程",
        targetPinyin = "Cóng jiā dào jīchǎng dàyuē yǒu sìshí fēnzhōng de lùchéng",
        targetTranslation = "Dari rumah ke bandara jarak tempuhnya sekitar empat puluh menit.",
        dialogueSpeakerText = "乘坐汽车时请全程系好安全带",
        dialogueSpeakerPinyin = "Chéngzuò qìchē shí qǐng quánchéng jì hǎo ānquándài",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有:yǒu", "家:jiā", "到:dào", "大约:dàyuē", "的:de", "路程:lùchéng", "分钟:fēnzhōng", "四十:sìshí", "机场:jīchǎng", "从:Cóng"),
        correctAnswer = "从,家,到,机场,大约,有,四十,分钟,的,路程",
        audioToSpeak = "从家到机场大约有四十分钟的路程"
    ),
    Exercise(
        id = "u229_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "乘坐汽车时请全程系好安全带",
        targetPinyin = "Chéngzuò qìchē shí qǐng quánchéng jì hǎo ānquándài",
        targetTranslation = "Saat naik mobil harap kenakan sabuk pengaman sepanjang perjalanan.",
        dialogueSpeakerText = "从家到机场大约有四十分钟的路程",
        dialogueSpeakerPinyin = "Cóng jiā dào jīchǎng dàyuē yǒu sìshí fēnzhōng de lùchéng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("汽车:qìchē", "乘坐:Chéngzuò", "好:hǎo", "系:jì", "安全带:ānquándài", "全程:quánchéng", "时:shí", "请:qǐng"),
        correctAnswer = "乘坐,汽车,时,请,全程,系,好,安全带",
        audioToSpeak = "乘坐汽车时请全程系好安全带"
    ),
    Exercise(
        id = "u229_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "从家到机场大约有四十分钟的路程",
        targetPinyin = "Cóng jiā dào jīchǎng dàyuē yǒu sìshí fēnzhōng de lùchéng",
        targetTranslation = "Dari rumah ke bandara jarak tempuhnya sekitar empat puluh menit.",
        sentenceWithBlank = "____ 家 到 机场 大约 有 四十 分钟 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("从:Cóng", "路程:lùchéng", "有:yǒu", "家:jiā"),
        correctAnswer = "从,路程",
        audioToSpeak = "从家到机场大约有四十分钟的路程"
    ),
    Exercise(
        id = "u229_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "乘坐汽车时请全程系好安全带",
        targetPinyin = "Chéngzuò qìchē shí qǐng quánchéng jì hǎo ānquándài",
        targetTranslation = "Saat naik mobil harap kenakan sabuk pengaman sepanjang perjalanan.",
        sentenceWithBlank = "____ 汽车 时 请 全程 系 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("乘坐:Chéngzuò", "安全带:ānquándài", "汽车:qìchē", "好:hǎo"),
        correctAnswer = "乘坐,安全带",
        audioToSpeak = "乘坐汽车时请全程系好安全带"
    ),
    Exercise(
        id = "u229_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路程",
        targetPinyin = "lùchéng",
        targetTranslation = "jarak tempuh / perjalanan",
        correctAnswer = "jarak tempuh / perjalanan",
        audioToSpeak = "路程",
        pictureOptions = listOf(
            PictureOption("u229_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u229_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u229_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u229_s4_p1_opt1_1", "jarak tempuh / perjalanan", "", R.drawable.art_tour_travel, true)
        )
    ),

    Exercise(
        id = "u229_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全程",
        targetPinyin = "quánchéng",
        targetTranslation = "sepanjang perjalanan / penuh",
        correctAnswer = "sepanjang perjalanan / penuh",
        audioToSpeak = "全程",
        pictureOptions = listOf(
            PictureOption("u229_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u229_s4_p1_opt2_1", "sepanjang perjalanan / penuh", "", R.drawable.art_calendar_clock, true),
            PictureOption("u229_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u229_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u229_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "码头",
        targetPinyin = "mǎtóu",
        targetTranslation = "dermaga / pelabuhan",
        correctAnswer = "dermaga / pelabuhan",
        audioToSpeak = "码头",
        pictureOptions = listOf(
            PictureOption("u229_s4_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u229_s4_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u229_s4_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u229_s4_p1_q3_pc1_opt1", "dermaga / pelabuhan", "", R.drawable.art_trans_train, true)
        )
    ),
    Exercise(
        id = "u229_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u229_s4_p1_m3_1", "路程", "lùchéng", "jarak tempuh / perjalanan"),
            MatchPairItem("u229_s4_p1_m3_2", "全程", "quánchéng", "sepanjang perjalanan / penuh"),
            MatchPairItem("u229_s4_p1_m3_3", "码头", "mǎtóu", "dermaga / pelabuhan")
        )
    ),

    Exercise(
        id = "u229_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jarak tempuh / perjalanan",
        sentenceWithBlank = "路程 (________)",
        targetHanzi = "路程",
        targetPinyin = "lùchéng",
        correctAnswer = "lucheng",
        keyboardKeys = listOf("l", "u", "c", "h", "e", "n", "g", "a", "i", "o", "s", "t"),
        audioToSpeak = "路程"
    ),

    Exercise(
        id = "u229_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepanjang perjalanan / penuh",
        sentenceWithBlank = "全程 (________)",
        targetHanzi = "全程",
        targetPinyin = "quánchéng",
        correctAnswer = "quancheng",
        keyboardKeys = listOf("q", "u", "a", "n", "c", "h", "e", "g", "i", "o", "s", "t"),
        audioToSpeak = "全程"
    ),

    Exercise(
        id = "u229_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从 家 到 机场 大约 有 四十 分钟 的 路程",
        targetPinyin = "Cóng jiā dào jīchǎng dàyuē yǒu sìshí fēnzhōng de lùchéng",
        targetTranslation = "Dari rumah ke bandara jarak tempuhnya sekitar empat puluh menit.",
        correctAnswer = "Dari rumah ke bandara jarak tempuhnya sekitar empat puluh menit.",
        audioToSpeak = "从家到机场大约有四十分钟的路程",
        options = listOf(
            "Dari rumah ke bandara jarak tempuhnya sekitar empat puluh menit.",
            "Menonton film asing sambil menyalakan subtitle dwibahasa sangat membantu.",
            "Video HD di ponsel memakan ruang penyimpanan yang besar.",
            "Mohon periksa daftar harga terbaru di lampiran email."
        )
    ),

    Exercise(
        id = "u229_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "乘坐 汽车 时 请 全程 系 好 安全带",
        targetPinyin = "Chéngzuò qìchē shí qǐng quánchéng jì hǎo ānquándài",
        targetTranslation = "Saat naik mobil harap kenakan sabuk pengaman sepanjang perjalanan.",
        correctAnswer = "Saat naik mobil harap kenakan sabuk pengaman sepanjang perjalanan.",
        illustrationRes = 0,
        audioToSpeak = "乘坐汽车时请全程系好安全带",
        options = listOf(
            "Saat naik mobil harap kenakan sabuk pengaman sepanjang perjalanan.",
            "Pemandu menjelaskan dengan ramah sepanjang tur membuat kami dapat banyak ilmu.",
            "Menyimpan uang deposito di bank bisa memperoleh bunga tertentu.",
            "Ucapanmu ini sangat masuk akal, saya sepenuhnya setuju."
        )
    ),

    Exercise(
        id = "u229_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dari rumah ke bandara jarak tempuhnya sekitar empat puluh menit.",
        targetHanzi = "从 家 到 机场 大约 有 四十 分钟 的 路程",
        targetPinyin = "Cóng jiā dào jīchǎng dàyuē yǒu sìshí fēnzhōng de lùchéng",
        wordChips = listOf("有:yǒu", "家:jiā", "到:dào", "大约:dàyuē", "的:de", "路程:lùchéng", "分钟:fēnzhōng", "四十:sìshí", "机场:jīchǎng", "从:Cóng"),
        correctAnswer = "从,家,到,机场,大约,有,四十,分钟,的,路程",
        illustrationRes = 0,
        audioToSpeak = "从家到机场大约有四十分钟的路程"
    ),

    Exercise(
        id = "u229_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat naik mobil harap kenakan sabuk pengaman sepanjang perjalanan.",
        targetHanzi = "乘坐 汽车 时 请 全程 系 好 安全带",
        targetPinyin = "Chéngzuò qìchē shí qǐng quánchéng jì hǎo ānquándài",
        wordChips = listOf("汽车:qìchē", "乘坐:Chéngzuò", "好:hǎo", "系:jì", "安全带:ānquándài", "全程:quánchéng", "时:shí", "请:qǐng"),
        correctAnswer = "乘坐,汽车,时,请,全程,系,好,安全带",
        audioToSpeak = "乘坐汽车时请全程系好安全带"
    )
)

val bab229Stage4Part2Exercises = listOf(
    Exercise(
        id = "u229_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "全程",
        targetPinyin = "quánchéng",
        targetTranslation = "sepanjang perjalanan / penuh",
        correctAnswer = "sepanjang perjalanan / penuh",
        audioToSpeak = "全程",
        pictureOptions = listOf(
            PictureOption("u229_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u229_s4_p2_opt1_1", "sepanjang perjalanan / penuh", "", R.drawable.art_calendar_clock, true),
            PictureOption("u229_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u229_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u229_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "码头",
        targetPinyin = "mǎtóu",
        targetTranslation = "dermaga / pelabuhan",
        correctAnswer = "dermaga / pelabuhan",
        audioToSpeak = "码头",
        pictureOptions = listOf(
            PictureOption("u229_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u229_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u229_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u229_s4_p2_opt2_1", "dermaga / pelabuhan", "", R.drawable.art_trans_train, true)
        )
    ),

    Exercise(
        id = "u229_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "路程",
        targetPinyin = "lùchéng",
        targetTranslation = "jarak tempuh / perjalanan",
        correctAnswer = "jarak tempuh / perjalanan",
        audioToSpeak = "路程",
        pictureOptions = listOf(
            PictureOption("u229_s4_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u229_s4_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u229_s4_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u229_s4_p2_q3_pc1_opt2", "jarak tempuh / perjalanan", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u229_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u229_s4_p2_m3_1", "路程", "lùchéng", "jarak tempuh / perjalanan"),
            MatchPairItem("u229_s4_p2_m3_2", "全程", "quánchéng", "sepanjang perjalanan / penuh"),
            MatchPairItem("u229_s4_p2_m3_3", "码头", "mǎtóu", "dermaga / pelabuhan")
        )
    ),

    Exercise(
        id = "u229_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepanjang perjalanan / penuh",
        sentenceWithBlank = "全程 (________)",
        targetHanzi = "全程",
        targetPinyin = "quánchéng",
        correctAnswer = "quancheng",
        keyboardKeys = listOf("q", "u", "a", "n", "c", "h", "e", "g", "i", "o", "s", "t"),
        audioToSpeak = "全程"
    ),

    Exercise(
        id = "u229_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dermaga / pelabuhan",
        sentenceWithBlank = "码头 (________)",
        targetHanzi = "码头",
        targetPinyin = "mǎtóu",
        correctAnswer = "matou",
        keyboardKeys = listOf("m", "a", "t", "o", "u", "e", "i", "n", "g", "h", "s", "l"),
        audioToSpeak = "码头"
    ),

    Exercise(
        id = "u229_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清晨 渔船 满载 而 归 陆续 停靠 在 码头",
        targetPinyin = "Qīngchén yúchuán mǎnzài ér guī lùxù tíngkào zài mǎtóu",
        targetTranslation = "Pagi hari perahu nelayan pulang penuh muatan berlabuh di dermaga.",
        correctAnswer = "Pagi hari perahu nelayan pulang penuh muatan berlabuh di dermaga.",
        audioToSpeak = "清晨渔船满载而归陆续停靠在码头",
        options = listOf(
            "Pagi hari perahu nelayan pulang penuh muatan berlabuh di dermaga.",
            "Video HD di ponsel memakan ruang penyimpanan yang besar.",
            "Mohon periksa daftar harga terbaru di lampiran email.",
            "Dari rumah ke bandara jarak tempuhnya sekitar empat puluh menit."
        )
    ),

    Exercise(
        id = "u229_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "导游 全程 热情 讲解 让 我们 收获 很多",
        targetPinyin = "Dǎoyóu quánchéng rèqíng jiǎngjiě ràng wǒmen shōuhuò hěnduō",
        targetTranslation = "Pemandu menjelaskan dengan ramah sepanjang tur membuat kami dapat banyak ilmu.",
        correctAnswer = "Pemandu menjelaskan dengan ramah sepanjang tur membuat kami dapat banyak ilmu.",
        illustrationRes = 0,
        audioToSpeak = "导游全程热情讲解让我们收获很多",
        options = listOf(
            "Pemandu menjelaskan dengan ramah sepanjang tur membuat kami dapat banyak ilmu.",
            "Menyimpan uang deposito di bank bisa memperoleh bunga tertentu.",
            "Ucapanmu ini sangat masuk akal, saya sepenuhnya setuju.",
            "Di depan lampu merah menyala, sopir perlahan menginjak rem."
        )
    ),

    Exercise(
        id = "u229_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pagi hari perahu nelayan pulang penuh muatan berlabuh di dermaga.",
        targetHanzi = "清晨 渔船 满载 而 归 陆续 停靠 在 码头",
        targetPinyin = "Qīngchén yúchuán mǎnzài ér guī lùxù tíngkào zài mǎtóu",
        wordChips = listOf("清晨:Qīngchén", "陆续:lùxù", "码头:mǎtóu", "归:guī", "满载:mǎnzài", "而:ér", "在:zài", "停靠:tíngkào", "渔船:yúchuán"),
        correctAnswer = "清晨,渔船,满载,而,归,陆续,停靠,在,码头",
        illustrationRes = 0,
        audioToSpeak = "清晨渔船满载而归陆续停靠在码头"
    ),

    Exercise(
        id = "u229_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemandu menjelaskan dengan ramah sepanjang tur membuat kami dapat banyak ilmu.",
        targetHanzi = "导游 全程 热情 讲解 让 我们 收获 很多",
        targetPinyin = "Dǎoyóu quánchéng rèqíng jiǎngjiě ràng wǒmen shōuhuò hěnduō",
        wordChips = listOf("很多:hěnduō", "讲解:jiǎngjiě", "收获:shōuhuò", "全程:quánchéng", "导游:Dǎoyóu", "让:ràng", "热情:rèqíng", "我们:wǒmen"),
        correctAnswer = "导游,全程,热情,讲解,让,我们,收获,很多",
        audioToSpeak = "导游全程热情讲解让我们收获很多"
    )
)
