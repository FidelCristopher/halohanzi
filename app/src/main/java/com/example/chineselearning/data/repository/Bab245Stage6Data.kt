package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 245 - Stage 6: Mengikuti, Canggung & Waduk
 * Kosakata: 跟随 (gēnsuí), 尴尬 (gāngà), 水库 (shuǐkù)
 */

val bab245Stage6Part1Exercises = listOf(
    Exercise(
        id = "u245_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请各位游客紧紧跟随导游不要掉队",
        targetPinyin = "Qǐng gèwèi yóukè jǐnjǐn gēnsuí dǎoyóu búyào diàoduì",
        targetTranslation = "Mohon para wisatawan mengikuti pemandu dengan dekat agar tidak tertinggal.",
        dialogueSpeakerText = "叫错别人的名字真是太尴尬了",
        dialogueSpeakerPinyin = "Jiàocuò biérén de míngzi zhēnshì tài gāngà le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请:Qǐng", "不要:búyào", "掉队:diàoduì", "游客:yóukè", "各位:gèwèi", "紧紧:jǐnjǐn", "跟随:gēnsuí", "导游:dǎoyóu"),
        correctAnswer = "请,各位,游客,紧紧,跟随,导游,不要,掉队",
        audioToSpeak = "请各位游客紧紧跟随导游不要掉队。"
    ),
    Exercise(
        id = "u245_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "叫错别人的名字真是太尴尬了",
        targetPinyin = "Jiàocuò biérén de míngzi zhēnshì tài gāngà le",
        targetTranslation = "Salah memanggil nama orang lain sungguh sangat canggung.",
        dialogueSpeakerText = "请各位游客紧紧跟随导游不要掉队",
        dialogueSpeakerPinyin = "Qǐng gèwèi yóukè jǐnjǐn gēnsuí dǎoyóu búyào diàoduì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "尴尬:gāngà", "真是:zhēnshì", "叫错:Jiàocuò", "的:de", "别人:biérén", "名字:míngzi", "太:tài"),
        correctAnswer = "叫错,别人,的,名字,真是,太,尴尬,了",
        audioToSpeak = "叫错别人的名字真是太尴尬了。"
    ),
    Exercise(
        id = "u245_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请各位游客紧紧跟随导游不要掉队",
        targetPinyin = "Qǐng gèwèi yóukè jǐnjǐn gēnsuí dǎoyóu búyào diàoduì",
        targetTranslation = "Mohon para wisatawan mengikuti pemandu dengan dekat agar tidak tertinggal.",
        sentenceWithBlank = "____ 各位 游客 紧紧 跟随 导游 不要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "掉队:diàoduì", "不要:búyào", "游客:yóukè"),
        correctAnswer = "请,掉队",
        audioToSpeak = "请各位游客紧紧跟随导游不要掉队。"
    ),
    Exercise(
        id = "u245_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "叫错别人的名字真是太尴尬了",
        targetPinyin = "Jiàocuò biérén de míngzi zhēnshì tài gāngà le",
        targetTranslation = "Salah memanggil nama orang lain sungguh sangat canggung.",
        sentenceWithBlank = "____ 别人 的 名字 真是 太 尴尬 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("叫错:Jiàocuò", "了:le", "尴尬:gāngà", "真是:zhēnshì"),
        correctAnswer = "叫错,了",
        audioToSpeak = "叫错别人的名字真是太尴尬了。"
    ),
    Exercise(
        id = "u245_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "跟随",
        targetPinyin = "gēnsuí",
        targetTranslation = "mengikuti",
        correctAnswer = "mengikuti",
        audioToSpeak = "跟随",
        pictureOptions = listOf(
            PictureOption("u245_s6_p1_p1_1", "mengikuti", "", R.drawable.art_work_clipboard, true),
            PictureOption("u245_s6_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u245_s6_p1_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u245_s6_p1_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u245_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尴尬",
        targetPinyin = "gāngà",
        targetTranslation = "canggung / kikuk",
        correctAnswer = "canggung / kikuk",
        audioToSpeak = "尴尬",
        pictureOptions = listOf(
            PictureOption("u245_s6_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u245_s6_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u245_s6_p1_p2_1", "canggung / kikuk", "", R.drawable.art_expr_oops_sorry, true),
            PictureOption("u245_s6_p1_p2_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u245_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仓库",
        targetPinyin = "cāngkù",
        targetTranslation = "gudang",
        correctAnswer = "gudang",
        audioToSpeak = "仓库",
        pictureOptions = listOf(
            PictureOption("u245_s6_p1_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u245_s6_p1_q3_pc1_opt1", "gudang", "", R.drawable.art_work_clipboard, true),
            PictureOption("u245_s6_p1_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u245_s6_p1_q3_pc1_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u245_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "储存",
        targetPinyin = "chǔcún",
        targetTranslation = "menyimpan persediaan",
        correctAnswer = "menyimpan persediaan",
        audioToSpeak = "储存",
        pictureOptions = listOf(
            PictureOption("u245_s6_p1_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u245_s6_p1_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u245_s6_p1_q3_pc2_opt1", "menyimpan persediaan", "", R.drawable.art_work_materials, true),
            PictureOption("u245_s6_p1_q3_pc2_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u245_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u245_s6_p1_q3_1", "跟随", "gēnsuí", "mengikuti"),
            MatchPairItem("u245_s6_p1_q3_2", "尴尬", "gāngà", "canggung / kikuk"),
            MatchPairItem("u245_s6_p1_q3_3", "仓库", "cāngkù", "gudang"),
            MatchPairItem("u245_s6_p1_q3_4", "储存", "chǔcún", "menyimpan persediaan")
        )
    ),
    Exercise(
        id = "u245_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengikuti",
        sentenceWithBlank = "跟随 (________)",
        targetHanzi = "跟随",
        targetPinyin = "gēnsuí",
        correctAnswer = "gensui",
        keyboardKeys = listOf("g", "e", "n", "s", "u", "i", "a", "o", "b", "d", "h", "j"),
        audioToSpeak = "跟随"
    ),
    Exercise(
        id = "u245_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "canggung / kikuk",
        sentenceWithBlank = "尴尬 (________)",
        targetHanzi = "尴尬",
        targetPinyin = "gāngà",
        correctAnswer = "ganga",
        keyboardKeys = listOf("g", "a", "n", "e", "i", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "尴尬"
    ),
    Exercise(
        id = "u245_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 各位 游客 紧紧 跟随 导游 不要 掉队",
        targetPinyin = "Qǐng gèwèi yóukè jǐnjǐn gēnsuí dǎoyóu búyào diàoduì",
        targetTranslation = "Mohon para wisatawan mengikuti pemandu dengan dekat agar tidak tertinggal.",
        options = listOf(
            "Mohon para wisatawan mengikuti pemandu dengan dekat agar tidak tertinggal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mohon para wisatawan mengikuti pemandu dengan dekat agar tidak tertinggal.",
        audioToSpeak = "请各位游客紧紧跟随导游不要掉队。"
    ),
    Exercise(
        id = "u245_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "叫错 别人 的 名字 真是 太 尴尬 了",
        targetPinyin = "Jiàocuò biérén de míngzi zhēnshì tài gāngà le",
        targetTranslation = "Salah memanggil nama orang lain sungguh sangat canggung.",
        options = listOf(
            "Salah memanggil nama orang lain sungguh sangat canggung.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Salah memanggil nama orang lain sungguh sangat canggung.",
        audioToSpeak = "叫错别人的名字真是太尴尬了。"
    ),
    Exercise(
        id = "u245_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 各位 游客 紧紧 跟随 导游 不要 掉队",
        targetPinyin = "Qǐng gèwèi yóukè jǐnjǐn gēnsuí dǎoyóu búyào diàoduì",
        targetTranslation = "Mohon para wisatawan mengikuti pemandu dengan dekat agar tidak tertinggal.",
        sentenceWithBlank = "Mohon para wisatawan ________ pemandu dengan dekat agar tidak tertinggal.",
        options = listOf("gudang", "menyimpan persediaan", "mengikuti", "menyimpan data"),
        correctAnswer = "mengikuti",
        audioToSpeak = "请各位游客紧紧跟随导游不要掉队。"
    ),
    Exercise(
        id = "u245_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mohon para wisatawan mengikuti pemandu dengan dekat agar tidak tertinggal.",
        targetHanzi = "请 各位 游客 紧紧 跟随 导游 不要 掉队",
        targetPinyin = "Qǐng gèwèi yóukè jǐnjǐn gēnsuí dǎoyóu búyào diàoduì",
        wordChips = listOf("请:Qǐng", "不要:búyào", "掉队:diàoduì", "游客:yóukè", "各位:gèwèi", "紧紧:jǐnjǐn", "跟随:gēnsuí", "导游:dǎoyóu"),
        correctAnswer = "请,各位,游客,紧紧,跟随,导游,不要,掉队",
        illustrationRes = 0,
        audioToSpeak = "请各位游客紧紧跟随导游不要掉队。"
    ),
    Exercise(
        id = "u245_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Salah memanggil nama orang lain sungguh sangat canggung.",
        targetHanzi = "叫错 别人 的 名字 真是 太 尴尬 了",
        targetPinyin = "Jiàocuò biérén de míngzi zhēnshì tài gāngà le",
        wordChips = listOf("了:le", "尴尬:gāngà", "真是:zhēnshì", "叫错:Jiàocuò", "的:de", "别人:biérén", "名字:míngzi", "太:tài"),
        correctAnswer = "叫错,别人,的,名字,真是,太,尴尬,了",
        audioToSpeak = "叫错别人的名字真是太尴尬了。"
    )
)

val bab245Stage6Part2Exercises = listOf(
    Exercise(
        id = "u245_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尴尬",
        targetPinyin = "gāngà",
        targetTranslation = "canggung / kikuk",
        correctAnswer = "canggung / kikuk",
        audioToSpeak = "尴尬",
        pictureOptions = listOf(
            PictureOption("u245_s6_p2_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u245_s6_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u245_s6_p2_p1_1", "canggung / kikuk", "", R.drawable.art_expr_oops_sorry, true),
            PictureOption("u245_s6_p2_p1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u245_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "水库",
        targetPinyin = "shuǐkù",
        targetTranslation = "waduk / bendungan",
        correctAnswer = "waduk / bendungan",
        audioToSpeak = "水库",
        pictureOptions = listOf(
            PictureOption("u245_s6_p2_p2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u245_s6_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u245_s6_p2_p2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u245_s6_p2_p2_1", "waduk / bendungan", "", R.drawable.art_food_water, true)
        )
    ),
    Exercise(
        id = "u245_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仓库",
        targetPinyin = "cāngkù",
        targetTranslation = "gudang",
        correctAnswer = "gudang",
        audioToSpeak = "仓库",
        pictureOptions = listOf(
            PictureOption("u245_s6_p2_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u245_s6_p2_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u245_s6_p2_q3_pc1_opt2", "gudang", "", R.drawable.art_work_clipboard, true),
            PictureOption("u245_s6_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u245_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "储存",
        targetPinyin = "chǔcún",
        targetTranslation = "menyimpan persediaan",
        correctAnswer = "menyimpan persediaan",
        audioToSpeak = "储存",
        pictureOptions = listOf(
            PictureOption("u245_s6_p2_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u245_s6_p2_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u245_s6_p2_q3_pc2_opt1", "menyimpan persediaan", "", R.drawable.art_work_materials, true),
            PictureOption("u245_s6_p2_q3_pc2_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u245_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u245_s6_p2_q3_1", "尴尬", "gāngà", "canggung / kikuk"),
            MatchPairItem("u245_s6_p2_q3_2", "水库", "shuǐkù", "waduk / bendungan"),
            MatchPairItem("u245_s6_p2_q3_3", "仓库", "cāngkù", "gudang"),
            MatchPairItem("u245_s6_p2_q3_4", "储存", "chǔcún", "menyimpan persediaan")
        )
    ),
    Exercise(
        id = "u245_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "canggung / kikuk",
        sentenceWithBlank = "尴尬 (________)",
        targetHanzi = "尴尬",
        targetPinyin = "gāngà",
        correctAnswer = "ganga",
        keyboardKeys = listOf("g", "a", "n", "e", "i", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "尴尬"
    ),
    Exercise(
        id = "u245_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "waduk / bendungan",
        sentenceWithBlank = "水库 (________)",
        targetHanzi = "水库",
        targetPinyin = "shuǐkù",
        correctAnswer = "shuiku",
        keyboardKeys = listOf("s", "h", "u", "i", "k", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "水库"
    ),
    Exercise(
        id = "u245_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 很多 市民 喜欢 去 水库 边 钓鱼",
        targetPinyin = "Zhōumò hěnduō shìmín xǐhuan qù shuǐkù biān diàoyú",
        targetTranslation = "Akhir pekan banyak warga suka memancing di tepi waduk.",
        options = listOf(
            "Akhir pekan banyak warga suka memancing di tepi waduk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan banyak warga suka memancing di tepi waduk.",
        audioToSpeak = "周末很多市民喜欢去水库边钓鱼。"
    ),
    Exercise(
        id = "u245_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小狗 每天 都 跟随 主人 去 公园 散步",
        targetPinyin = "Xiǎogǒu měitiān dōu gēnsuí zhǔrén qù gōngyuán sànbù",
        targetTranslation = "Anak anjing setiap hari mengikuti pemiliknya berjalan-jalan di taman.",
        options = listOf(
            "Anak anjing setiap hari mengikuti pemiliknya berjalan-jalan di taman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak anjing setiap hari mengikuti pemiliknya berjalan-jalan di taman.",
        audioToSpeak = "小狗每天都跟随主人去公园散步。"
    ),
    Exercise(
        id = "u245_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 很多 市民 喜欢 去 水库 边 钓鱼",
        targetPinyin = "Zhōumò hěnduō shìmín xǐhuan qù shuǐkù biān diàoyú",
        targetTranslation = "Akhir pekan banyak warga suka memancing di tepi waduk.",
        sentenceWithBlank = "Arti dari 「尴尬」 adalah ________.",
        options = listOf("canggung", "menyimpan data", "gudang", "menyimpan persediaan"),
        correctAnswer = "canggung",
        audioToSpeak = "周末很多市民喜欢去水库边钓鱼。"
    ),
    Exercise(
        id = "u245_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan banyak warga suka memancing di tepi waduk.",
        targetHanzi = "周末 很多 市民 喜欢 去 水库 边 钓鱼",
        targetPinyin = "Zhōumò hěnduō shìmín xǐhuan qù shuǐkù biān diàoyú",
        wordChips = listOf("周末:Zhōumò", "钓鱼:diàoyú", "边:biān", "很多:hěnduō", "市民:shìmín", "水库:shuǐkù", "喜欢:xǐhuan", "去:qù"),
        correctAnswer = "周末,很多,市民,喜欢,去,水库,边,钓鱼",
        illustrationRes = 0,
        audioToSpeak = "周末很多市民喜欢去水库边钓鱼。"
    ),
    Exercise(
        id = "u245_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Anak anjing setiap hari mengikuti pemiliknya berjalan-jalan di taman.",
        targetHanzi = "小狗 每天 都 跟随 主人 去 公园 散步",
        targetPinyin = "Xiǎogǒu měitiān dōu gēnsuí zhǔrén qù gōngyuán sànbù",
        wordChips = listOf("主人:zhǔrén", "都:dōu", "公园:gōngyuán", "每天:měitiān", "去:qù", "小狗:Xiǎogǒu", "散步:sànbù", "跟随:gēnsuí"),
        correctAnswer = "小狗,每天,都,跟随,主人,去,公园,散步",
        audioToSpeak = "小狗每天都跟随主人去公园散步。"
    )
)
