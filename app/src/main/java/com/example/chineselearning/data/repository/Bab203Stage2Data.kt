package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab203Stage2Part1Exercises = listOf(
    Exercise(
        id = "u203_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "遇到紧急情况可以联系公安机关",
        targetPinyin = "Yùdào jǐnjí qíngkuàng kěyǐ liánxì gōng’ān jīguān",
        targetTranslation = "Menghadapi keadaan darurat bisa menghubungi pihak kepolisian.",
        dialogueSpeakerText = "气象台发布了台风蓝色警告",
        dialogueSpeakerPinyin = "Qìxiàngtái fābù le táifēng lánsè jǐnggào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("机关:jīguān", "情况:qíngkuàng", "联系:liánxì", "遇到:Yùdào", "紧急:jǐnjí", "公安:gōng’ān", "可以:kěyǐ"),
        correctAnswer = "遇到,紧急,情况,可以,联系,公安,机关",
        audioToSpeak = "遇到紧急情况可以联系公安机关"
    ),
    Exercise(
        id = "u203_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "气象台发布了台风蓝色警告",
        targetPinyin = "Qìxiàngtái fābù le táifēng lánsè jǐnggào",
        targetTranslation = "Badan meteorologi mengeluarkan peringatan biru topan.",
        dialogueSpeakerText = "遇到紧急情况可以联系公安机关",
        dialogueSpeakerPinyin = "Yùdào jǐnjí qíngkuàng kěyǐ liánxì gōng’ān jīguān",
        dialogueBlankIsFirst = false,
        wordChips = listOf("警告:jǐnggào", "台风:táifēng", "了:le", "气象台:Qìxiàngtái", "发布:fābù", "蓝色:lánsè"),
        correctAnswer = "气象台,发布,了,台风,蓝色,警告",
        audioToSpeak = "气象台发布了台风蓝色警告"
    ),
    Exercise(
        id = "u203_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "遇到紧急情况可以联系公安机关",
        targetPinyin = "Yùdào jǐnjí qíngkuàng kěyǐ liánxì gōng’ān jīguān",
        targetTranslation = "Menghadapi keadaan darurat bisa menghubungi pihak kepolisian.",
        sentenceWithBlank = "____ 紧急 情况 可以 联系 公安 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("遇到:Yùdào", "机关:jīguān", "情况:qíngkuàng", "联系:liánxì"),
        correctAnswer = "遇到,机关",
        audioToSpeak = "遇到紧急情况可以联系公安机关"
    ),
    Exercise(
        id = "u203_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "气象台发布了台风蓝色警告",
        targetPinyin = "Qìxiàngtái fābù le táifēng lánsè jǐnggào",
        targetTranslation = "Badan meteorologi mengeluarkan peringatan biru topan.",
        sentenceWithBlank = "____ 发布 了 台风 蓝色 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("气象台:Qìxiàngtái", "警告:jǐnggào", "台风:táifēng", "了:le"),
        correctAnswer = "气象台,警告",
        audioToSpeak = "气象台发布了台风蓝色警告"
    ),
    Exercise(
        id = "u203_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公安",
        targetPinyin = "gōng’ān",
        targetTranslation = "keamanan publik / kepolisian",
        correctAnswer = "keamanan publik / kepolisian",
        audioToSpeak = "公安",
        pictureOptions = listOf(
            PictureOption("u203_s2_p1_opt1_1", "keamanan publik / kepolisian", "", R.drawable.art_rel_care, true),
            PictureOption("u203_s2_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u203_s2_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u203_s2_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u203_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "警告",
        targetPinyin = "jǐnggào",
        targetTranslation = "memperingatkan / peringatan",
        correctAnswer = "memperingatkan / peringatan",
        audioToSpeak = "警告",
        pictureOptions = listOf(
            PictureOption("u203_s2_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u203_s2_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u203_s2_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u203_s2_p1_opt2_1", "memperingatkan / peringatan", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u203_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "防治",
        targetPinyin = "fángzhì",
        targetTranslation = "mencegah dan mengatasi",
        correctAnswer = "mencegah dan mengatasi",
        audioToSpeak = "防治",
        pictureOptions = listOf(
            PictureOption("u203_s2_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u203_s2_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u203_s2_p1_q3_pc1_opt3", "mencegah dan mengatasi", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u203_s2_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u203_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u203_s2_p1_m3_1", "公安", "gōng’ān", "keamanan publik / kepolisian"),
            MatchPairItem("u203_s2_p1_m3_2", "警告", "jǐnggào", "memperingatkan / peringatan"),
            MatchPairItem("u203_s2_p1_m3_3", "防治", "fángzhì", "mencegah dan mengatasi")
        )
    ),

    Exercise(
        id = "u203_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keamanan publik / kepolisian",
        sentenceWithBlank = "公安 (________)",
        targetHanzi = "公安",
        targetPinyin = "gōng’ān",
        correctAnswer = "gongan",
        keyboardKeys = listOf("g", "o", "n", "a", "e", "i", "u", "h", "s", "t", "l", "m"),
        audioToSpeak = "公安"
    ),

    Exercise(
        id = "u203_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperingatkan / peringatan",
        sentenceWithBlank = "警告 (________)",
        targetHanzi = "警告",
        targetPinyin = "jǐnggào",
        correctAnswer = "jinggao",
        keyboardKeys = listOf("j", "i", "n", "g", "a", "o", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "警告"
    ),

    Exercise(
        id = "u203_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到 紧急 情况 可以 联系 公安 机关",
        targetPinyin = "Yùdào jǐnjí qíngkuàng kěyǐ liánxì gōng’ān jīguān",
        targetTranslation = "Menghadapi keadaan darurat bisa menghubungi pihak kepolisian.",
        correctAnswer = "Menghadapi keadaan darurat bisa menghubungi pihak kepolisian.",
        audioToSpeak = "遇到紧急情况可以联系公安机关",
        options = listOf(
            "Menghadapi keadaan darurat bisa menghubungi pihak kepolisian.",
            "Pencegahan polusi udara butuh upaya bersama seluruh masyarakat.",
            "Dokter memperingatkannya tidak boleh terlalu kelelahan lagi.",
            "Mati lampu barusan membuat lokasi sempat kacau sebentar."
        )
    ),

    Exercise(
        id = "u203_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "气象台 发布 了 台风 蓝色 警告",
        targetPinyin = "Qìxiàngtái fābù le táifēng lánsè jǐnggào",
        targetTranslation = "Badan meteorologi mengeluarkan peringatan biru topan.",
        correctAnswer = "Badan meteorologi mengeluarkan peringatan biru topan.",
        illustrationRes = 0,
        audioToSpeak = "气象台发布了台风蓝色警告",
        options = listOf(
            "Badan meteorologi mengeluarkan peringatan biru topan.",
            "Ruas jalan gunung itu sangat berbahaya, menyetir harus hati-hati.",
            "Di gang jalan tua tersembunyi banyak kedai kuliner enak.",
            "Kamar terlalu berantakan, akhir pekan harus dirapikan."
        )
    ),

    Exercise(
        id = "u203_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menghadapi keadaan darurat bisa menghubungi pihak kepolisian.",
        targetHanzi = "遇到 紧急 情况 可以 联系 公安 机关",
        targetPinyin = "Yùdào jǐnjí qíngkuàng kěyǐ liánxì gōng’ān jīguān",
        wordChips = listOf("机关:jīguān", "情况:qíngkuàng", "联系:liánxì", "遇到:Yùdào", "紧急:jǐnjí", "公安:gōng’ān", "可以:kěyǐ"),
        correctAnswer = "遇到,紧急,情况,可以,联系,公安,机关",
        illustrationRes = 0,
        audioToSpeak = "遇到紧急情况可以联系公安机关"
    ),

    Exercise(
        id = "u203_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Badan meteorologi mengeluarkan peringatan biru topan.",
        targetHanzi = "气象台 发布 了 台风 蓝色 警告",
        targetPinyin = "Qìxiàngtái fābù le táifēng lánsè jǐnggào",
        wordChips = listOf("警告:jǐnggào", "台风:táifēng", "了:le", "气象台:Qìxiàngtái", "发布:fābù", "蓝色:lánsè"),
        correctAnswer = "气象台,发布,了,台风,蓝色,警告",
        audioToSpeak = "气象台发布了台风蓝色警告"
    )
)

val bab203Stage2Part2Exercises = listOf(
    Exercise(
        id = "u203_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "警告",
        targetPinyin = "jǐnggào",
        targetTranslation = "memperingatkan / peringatan",
        correctAnswer = "memperingatkan / peringatan",
        audioToSpeak = "警告",
        pictureOptions = listOf(
            PictureOption("u203_s2_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u203_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u203_s2_p2_opt1_1", "memperingatkan / peringatan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u203_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u203_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "防治",
        targetPinyin = "fángzhì",
        targetTranslation = "mencegah dan mengatasi",
        correctAnswer = "mencegah dan mengatasi",
        audioToSpeak = "防治",
        pictureOptions = listOf(
            PictureOption("u203_s2_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u203_s2_p2_opt2_1", "mencegah dan mengatasi", "", R.drawable.art_expr_oh_my, true),
            PictureOption("u203_s2_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u203_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u203_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公安",
        targetPinyin = "gōng’ān",
        targetTranslation = "keamanan publik / kepolisian",
        correctAnswer = "keamanan publik / kepolisian",
        audioToSpeak = "公安",
        pictureOptions = listOf(
            PictureOption("u203_s2_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u203_s2_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u203_s2_p2_q3_pc1_opt2", "keamanan publik / kepolisian", "", R.drawable.art_rel_care, true),
            PictureOption("u203_s2_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u203_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u203_s2_p2_m3_1", "公安", "gōng’ān", "keamanan publik / kepolisian"),
            MatchPairItem("u203_s2_p2_m3_2", "警告", "jǐnggào", "memperingatkan / peringatan"),
            MatchPairItem("u203_s2_p2_m3_3", "防治", "fángzhì", "mencegah dan mengatasi")
        )
    ),

    Exercise(
        id = "u203_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperingatkan / peringatan",
        sentenceWithBlank = "警告 (________)",
        targetHanzi = "警告",
        targetPinyin = "jǐnggào",
        correctAnswer = "jinggao",
        keyboardKeys = listOf("j", "i", "n", "g", "a", "o", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "警告"
    ),

    Exercise(
        id = "u203_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencegah dan mengatasi",
        sentenceWithBlank = "防治 (________)",
        targetHanzi = "防治",
        targetPinyin = "fángzhì",
        correctAnswer = "fangzhi",
        keyboardKeys = listOf("f", "a", "n", "g", "z", "h", "i", "e", "o", "u", "s", "t"),
        audioToSpeak = "防治"
    ),

    Exercise(
        id = "u203_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "空气 污染 防治 需要 全社会 共同 努力",
        targetPinyin = "Kōngqì wūrǎn fángzhì xūyào quánshèhuì gòngtóng nǔlì",
        targetTranslation = "Pencegahan polusi udara butuh upaya bersama seluruh masyarakat.",
        correctAnswer = "Pencegahan polusi udara butuh upaya bersama seluruh masyarakat.",
        audioToSpeak = "空气污染防治需要全社会共同努力",
        options = listOf(
            "Pencegahan polusi udara butuh upaya bersama seluruh masyarakat.",
            "Dokter memperingatkannya tidak boleh terlalu kelelahan lagi.",
            "Mati lampu barusan membuat lokasi sempat kacau sebentar.",
            "Ruas jalan gunung itu sangat berbahaya, menyetir harus hati-hati."
        )
    ),

    Exercise(
        id = "u203_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "医生 警告 他 不能 再 过度 劳累 了",
        targetPinyin = "Yīshēng jǐnggào tā bùnéng zài guòdù láolèi le",
        targetTranslation = "Dokter memperingatkannya tidak boleh terlalu kelelahan lagi.",
        correctAnswer = "Dokter memperingatkannya tidak boleh terlalu kelelahan lagi.",
        illustrationRes = 0,
        audioToSpeak = "医生警告他不能再过度劳累了",
        options = listOf(
            "Dokter memperingatkannya tidak boleh terlalu kelelahan lagi.",
            "Di gang jalan tua tersembunyi banyak kedai kuliner enak.",
            "Kamar terlalu berantakan, akhir pekan harus dirapikan.",
            "Pelatih lebih dulu mencontohkan gerakan standar untuk semua."
        )
    ),

    Exercise(
        id = "u203_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pencegahan polusi udara butuh upaya bersama seluruh masyarakat.",
        targetHanzi = "空气 污染 防治 需要 全社会 共同 努力",
        targetPinyin = "Kōngqì wūrǎn fángzhì xūyào quánshèhuì gòngtóng nǔlì",
        wordChips = listOf("共同:gòngtóng", "空气:Kōngqì", "需要:xūyào", "努力:nǔlì", "全社会:quánshèhuì", "污染:wūrǎn", "防治:fángzhì"),
        correctAnswer = "空气,污染,防治,需要,全社会,共同,努力",
        illustrationRes = 0,
        audioToSpeak = "空气污染防治需要全社会共同努力"
    ),

    Exercise(
        id = "u203_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dokter memperingatkannya tidak boleh terlalu kelelahan lagi.",
        targetHanzi = "医生 警告 他 不能 再 过度 劳累 了",
        targetPinyin = "Yīshēng jǐnggào tā bùnéng zài guòdù láolèi le",
        wordChips = listOf("再:zài", "警告:jǐnggào", "了:le", "过度:guòdù", "不能:bùnéng", "劳累:láolèi", "医生:Yīshēng", "他:tā"),
        correctAnswer = "医生,警告,他,不能,再,过度,劳累,了",
        audioToSpeak = "医生警告他不能再过度劳累了"
    )
)
