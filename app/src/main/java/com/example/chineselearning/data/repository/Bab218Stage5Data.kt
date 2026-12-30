package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab218Stage5Part1Exercises = listOf(
    Exercise(
        id = "u218_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春天来了万物复苏到处一片翠绿",
        targetPinyin = "Chūntiān láile wànwù fùsū dàochù yípiàn cuìlǜ",
        targetTranslation = "Musim semi tiba, segala makhluk bangkit, di mana-mana hijau segar.",
        dialogueSpeakerText = "我们在院子里新种了三株桂花树",
        dialogueSpeakerPinyin = "Wǒmen zài yuànzi lǐ xīn zhòng le sān zhū guìhuāshù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一片:yípiàn", "到处:dàochù", "春天:Chūntiān", "翠绿:cuìlǜ", "复苏:fùsū", "来了:láile", "万物:wànwù"),
        correctAnswer = "春天,来了,万物,复苏,到处,一片,翠绿",
        audioToSpeak = "春天来了万物复苏到处一片翠绿"
    ),
    Exercise(
        id = "u218_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们在院子里新种了三株桂花树",
        targetPinyin = "Wǒmen zài yuànzi lǐ xīn zhòng le sān zhū guìhuāshù",
        targetTranslation = "Kami baru menanam tiga batang pohon osmanthus di halaman.",
        dialogueSpeakerText = "春天来了万物复苏到处一片翠绿",
        dialogueSpeakerPinyin = "Chūntiān láile wànwù fùsū dàochù yípiàn cuìlǜ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:Wǒmen", "里:lǐ", "种:zhòng", "新:xīn", "了:le", "株:zhū", "院子:yuànzi", "在:zài", "桂花树:guìhuāshù", "三:sān"),
        correctAnswer = "我们,在,院子,里,新,种,了,三,株,桂花树",
        audioToSpeak = "我们在院子里新种了三株桂花树"
    ),
    Exercise(
        id = "u218_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春天来了万物复苏到处一片翠绿",
        targetPinyin = "Chūntiān láile wànwù fùsū dàochù yípiàn cuìlǜ",
        targetTranslation = "Musim semi tiba, segala makhluk bangkit, di mana-mana hijau segar.",
        sentenceWithBlank = "____ 来了 万物 复苏 到处 一片 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春天:Chūntiān", "翠绿:cuìlǜ", "一片:yípiàn", "到处:dàochù"),
        correctAnswer = "春天,翠绿",
        audioToSpeak = "春天来了万物复苏到处一片翠绿"
    ),
    Exercise(
        id = "u218_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们在院子里新种了三株桂花树",
        targetPinyin = "Wǒmen zài yuànzi lǐ xīn zhòng le sān zhū guìhuāshù",
        targetTranslation = "Kami baru menanam tiga batang pohon osmanthus di halaman.",
        sentenceWithBlank = "____ 在 院子 里 新 种 了 三 株 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "桂花树:guìhuāshù", "里:lǐ", "种:zhòng"),
        correctAnswer = "我们,桂花树",
        audioToSpeak = "我们在院子里新种了三株桂花树"
    ),
    Exercise(
        id = "u218_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "万物",
        targetPinyin = "wànwù",
        targetTranslation = "segala makhluk",
        correctAnswer = "segala makhluk",
        audioToSpeak = "万物",
        pictureOptions = listOf(
            PictureOption("u218_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u218_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u218_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u218_s5_p1_opt1_1", "segala makhluk", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u218_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "株",
        targetPinyin = "zhū",
        targetTranslation = "batang (kata bantu bilangan.",
        correctAnswer = "batang (kata bantu bilangan.",
        audioToSpeak = "株",
        pictureOptions = listOf(
            PictureOption("u218_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u218_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u218_s5_p1_opt2_1", "batang (kata bantu bilangan.", "", R.drawable.art_body_mouth, true),
            PictureOption("u218_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u218_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "招收",
        targetPinyin = "zhāoshōu",
        targetTranslation = "menerima",
        correctAnswer = "menerima",
        audioToSpeak = "招收",
        pictureOptions = listOf(
            PictureOption("u218_s5_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u218_s5_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u218_s5_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u218_s5_p1_q3_pc1_opt2", "menerima", "", R.drawable.art_etq_gift, true)
        )
    ),
    Exercise(
        id = "u218_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u218_s5_p1_m3_1", "万物", "wànwù", "segala makhluk"),
            MatchPairItem("u218_s5_p1_m3_2", "株", "zhū", "batang (kata bantu bilangan."),
            MatchPairItem("u218_s5_p1_m3_3", "招收", "zhāoshōu", "menerima")
        )
    ),

    Exercise(
        id = "u218_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "segala makhluk",
        sentenceWithBlank = "万物 (________)",
        targetHanzi = "万物",
        targetPinyin = "wànwù",
        correctAnswer = "wanwu",
        keyboardKeys = listOf("w", "a", "n", "u", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "万物"
    ),

    Exercise(
        id = "u218_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "batang (kata bantu bilangan.",
        sentenceWithBlank = "株 (________)",
        targetHanzi = "株",
        targetPinyin = "zhū",
        correctAnswer = "zhu",
        keyboardKeys = listOf("z", "h", "u", "a", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "株"
    ),

    Exercise(
        id = "u218_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 来了 万物 复苏 到处 一片 翠绿",
        targetPinyin = "Chūntiān láile wànwù fùsū dàochù yípiàn cuìlǜ",
        targetTranslation = "Musim semi tiba, segala makhluk bangkit, di mana-mana hijau segar.",
        correctAnswer = "Musim semi tiba, segala makhluk bangkit, di mana-mana hijau segar.",
        audioToSpeak = "春天来了万物复苏到处一片翠绿",
        options = listOf(
            "Musim semi tiba, segala makhluk bangkit, di mana-mana hijau segar.",
            "Akhir pekan produk tani segar di pasar tradisional sangat diminati.",
            "Saya menyimpan resep praktis ini di ponsel.",
            "Koperasi setiap musim gugur datang membeli apel segar langsung."
        )
    ),

    Exercise(
        id = "u218_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 在 院子 里 新 种 了 三 株 桂花树",
        targetPinyin = "Wǒmen zài yuànzi lǐ xīn zhòng le sān zhū guìhuāshù",
        targetTranslation = "Kami baru menanam tiga batang pohon osmanthus di halaman.",
        correctAnswer = "Kami baru menanam tiga batang pohon osmanthus di halaman.",
        illustrationRes = 0,
        audioToSpeak = "我们在院子里新种了三株桂花树",
        options = listOf(
            "Kami baru menanam tiga batang pohon osmanthus di halaman.",
            "Akademi seni ini setiap tahun menerima lima ratus mahasiswa baru.",
            "Sinar matahari dan hujan memelihara segala makhluk di bumi.",
            "Mengajar dan mendidik adalah tugas paling mulia seorang guru."
        )
    ),

    Exercise(
        id = "u218_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi tiba, segala makhluk bangkit, di mana-mana hijau segar.",
        targetHanzi = "春天 来了 万物 复苏 到处 一片 翠绿",
        targetPinyin = "Chūntiān láile wànwù fùsū dàochù yípiàn cuìlǜ",
        wordChips = listOf("一片:yípiàn", "到处:dàochù", "春天:Chūntiān", "翠绿:cuìlǜ", "复苏:fùsū", "来了:láile", "万物:wànwù"),
        correctAnswer = "春天,来了,万物,复苏,到处,一片,翠绿",
        illustrationRes = 0,
        audioToSpeak = "春天来了万物复苏到处一片翠绿"
    ),

    Exercise(
        id = "u218_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami baru menanam tiga batang pohon osmanthus di halaman.",
        targetHanzi = "我们 在 院子 里 新 种 了 三 株 桂花树",
        targetPinyin = "Wǒmen zài yuànzi lǐ xīn zhòng le sān zhū guìhuāshù",
        wordChips = listOf("我们:Wǒmen", "里:lǐ", "种:zhòng", "新:xīn", "了:le", "株:zhū", "院子:yuànzi", "在:zài", "桂花树:guìhuāshù", "三:sān"),
        correctAnswer = "我们,在,院子,里,新,种,了,三,株,桂花树",
        audioToSpeak = "我们在院子里新种了三株桂花树"
    )
)

val bab218Stage5Part2Exercises = listOf(
    Exercise(
        id = "u218_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "株",
        targetPinyin = "zhū",
        targetTranslation = "batang (kata bantu bilangan.",
        correctAnswer = "batang (kata bantu bilangan.",
        audioToSpeak = "株",
        pictureOptions = listOf(
            PictureOption("u218_s5_p2_opt1_1", "batang (kata bantu bilangan.", "", R.drawable.art_body_mouth, true),
            PictureOption("u218_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u218_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u218_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u218_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "招收",
        targetPinyin = "zhāoshōu",
        targetTranslation = "menerima",
        correctAnswer = "menerima",
        audioToSpeak = "招收",
        pictureOptions = listOf(
            PictureOption("u218_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u218_s5_p2_opt2_1", "menerima", "", R.drawable.art_etq_gift, true),
            PictureOption("u218_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u218_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u218_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "万物",
        targetPinyin = "wànwù",
        targetTranslation = "segala makhluk",
        correctAnswer = "segala makhluk",
        audioToSpeak = "万物",
        pictureOptions = listOf(
            PictureOption("u218_s5_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u218_s5_p2_q3_pc1_opt1", "segala makhluk", "", R.drawable.art_eval_trophy, true),
            PictureOption("u218_s5_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u218_s5_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u218_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u218_s5_p2_m3_1", "万物", "wànwù", "segala makhluk"),
            MatchPairItem("u218_s5_p2_m3_2", "株", "zhū", "batang (kata bantu bilangan."),
            MatchPairItem("u218_s5_p2_m3_3", "招收", "zhāoshōu", "menerima")
        )
    ),

    Exercise(
        id = "u218_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "batang (kata bantu bilangan.",
        sentenceWithBlank = "株 (________)",
        targetHanzi = "株",
        targetPinyin = "zhū",
        correctAnswer = "zhu",
        keyboardKeys = listOf("z", "h", "u", "a", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "株"
    ),

    Exercise(
        id = "u218_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerima",
        sentenceWithBlank = "招收 (________)",
        targetHanzi = "招收",
        targetPinyin = "zhāoshōu",
        correctAnswer = "zhaoshou",
        keyboardKeys = listOf("z", "h", "a", "o", "s", "u", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "招收"
    ),

    Exercise(
        id = "u218_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 所 艺术 学院 每年 招收 五百 名 新生",
        targetPinyin = "Zhè suǒ yìshù xuéyuàn měinián zhāoshōu wǔbǎi míng xīnshēng",
        targetTranslation = "Akademi seni ini setiap tahun menerima lima ratus mahasiswa baru.",
        correctAnswer = "Akademi seni ini setiap tahun menerima lima ratus mahasiswa baru.",
        audioToSpeak = "这所艺术学院每年招收五百名新生",
        options = listOf(
            "Akademi seni ini setiap tahun menerima lima ratus mahasiswa baru.",
            "Saya menyimpan resep praktis ini di ponsel.",
            "Koperasi setiap musim gugur datang membeli apel segar langsung.",
            "Keuntungan kebun buah tahun ini naik dua puluh persen dari tahun lalu."
        )
    ),

    Exercise(
        id = "u218_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "阳光 和 雨露 滋养 着 世间 万物",
        targetPinyin = "Yángguāng hé yǔlù zīyǎng zhe shìjiān wànwù",
        targetTranslation = "Sinar matahari dan hujan memelihara segala makhluk di bumi.",
        correctAnswer = "Sinar matahari dan hujan memelihara segala makhluk di bumi.",
        illustrationRes = 0,
        audioToSpeak = "阳光和雨露滋养着世间万物",
        options = listOf(
            "Sinar matahari dan hujan memelihara segala makhluk di bumi.",
            "Akademi seni ini setiap tahun menerima lima ratus mahasiswa baru.",
            "Mengajar dan mendidik adalah tugas paling mulia seorang guru.",
            "Berinisiatif mengakui kesalahan saat salah adalah tanda keberanian."
        )
    ),

    Exercise(
        id = "u218_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akademi seni ini setiap tahun menerima lima ratus mahasiswa baru.",
        targetHanzi = "这 所 艺术 学院 每年 招收 五百 名 新生",
        targetPinyin = "Zhè suǒ yìshù xuéyuàn měinián zhāoshōu wǔbǎi míng xīnshēng",
        wordChips = listOf("所:suǒ", "这:Zhè", "学院:xuéyuàn", "每年:měinián", "新生:xīnshēng", "五百:wǔbǎi", "艺术:yìshù", "招收:zhāoshōu", "名:míng"),
        correctAnswer = "这,所,艺术,学院,每年,招收,五百,名,新生",
        illustrationRes = 0,
        audioToSpeak = "这所艺术学院每年招收五百名新生"
    ),

    Exercise(
        id = "u218_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sinar matahari dan hujan memelihara segala makhluk di bumi.",
        targetHanzi = "阳光 和 雨露 滋养 着 世间 万物",
        targetPinyin = "Yángguāng hé yǔlù zīyǎng zhe shìjiān wànwù",
        wordChips = listOf("雨露:yǔlù", "世间:shìjiān", "万物:wànwù", "阳光:Yángguāng", "滋养:zīyǎng", "着:zhe", "和:hé"),
        correctAnswer = "阳光,和,雨露,滋养,着,世间,万物",
        audioToSpeak = "阳光和雨露滋养着世间万物"
    )
)
