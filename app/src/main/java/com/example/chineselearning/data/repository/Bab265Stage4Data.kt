package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 265 - Stage 4: Homestay, Koridor & Meneruskan Barang
 * Kosakata: 民宿 (mínsù), 走廊 (zǒuláng), 转交 (zhuǎnjiāo)
 */

val bab265Stage4Part1Exercises = listOf(
    Exercise(
        id = "u265_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "去古镇旅游我更喜欢住温馨的民宿",
        targetPinyin = "Qù gǔzhèn lǚyóu wǒgèng xǐhuan zhù wēnxīnde mínsù",
        targetTranslation = "Berwisata ke kota tua, saya lebih suka menginap di homestay yang hangat.",
        dialogueSpeakerText = "请帮我把这份文件转交给财务部王姐",
        dialogueSpeakerPinyin = "Qǐngbāng wǒbǎ zhèfèn wénjiàn zhuǎnjiāo gěi cáiwùbù Wángjiě",
        dialogueBlankIsFirst = true,
        wordChips = listOf("旅游:lǚyóu", "住:zhù", "民宿:mínsù", "我更:wǒgèng", "喜欢:xǐhuan", "温馨的:wēnxīnde", "去:Qù", "古镇:gǔzhèn"),
        correctAnswer = "去,古镇,旅游,我更,喜欢,住,温馨的,民宿",
        audioToSpeak = "去古镇旅游我更喜欢住温馨的民宿。"
    ),
    Exercise(
        id = "u265_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请帮我把这份文件转交给财务部王姐",
        targetPinyin = "Qǐngbāng wǒbǎ zhèfèn wénjiàn zhuǎnjiāo gěi cáiwùbù Wángjiě",
        targetTranslation = "Tolong bantu teruskan dokumen ini kepada Kak Wang di bagian keuangan.",
        dialogueSpeakerText = "去古镇旅游我更喜欢住温馨的民宿",
        dialogueSpeakerPinyin = "Qù gǔzhèn lǚyóu wǒgèng xǐhuan zhù wēnxīnde mínsù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("给:gěi", "这份:zhèfèn", "转交:zhuǎnjiāo", "王姐:Wángjiě", "我把:wǒbǎ", "文件:wénjiàn", "请帮:Qǐngbāng", "财务部:cáiwùbù"),
        correctAnswer = "请帮,我把,这份,文件,转交,给,财务部,王姐",
        audioToSpeak = "请帮我把这份文件转交给财务部王姐。"
    ),
    Exercise(
        id = "u265_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "去古镇旅游我更喜欢住温馨的民宿",
        targetPinyin = "Qù gǔzhèn lǚyóu wǒgèng xǐhuan zhù wēnxīnde mínsù",
        targetTranslation = "Berwisata ke kota tua, saya lebih suka menginap di homestay yang hangat.",
        sentenceWithBlank = "____ 古镇 旅游 我更 喜欢 住 温馨的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("去:Qù", "民宿:mínsù", "旅游:lǚyóu", "住:zhù"),
        correctAnswer = "去,民宿",
        audioToSpeak = "去古镇旅游我更喜欢住温馨的民宿。"
    ),
    Exercise(
        id = "u265_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请帮我把这份文件转交给财务部王姐",
        targetPinyin = "Qǐngbāng wǒbǎ zhèfèn wénjiàn zhuǎnjiāo gěi cáiwùbù Wángjiě",
        targetTranslation = "Tolong bantu teruskan dokumen ini kepada Kak Wang di bagian keuangan.",
        sentenceWithBlank = "____ 我把 这份 文件 转交 给 财务部 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请帮:Qǐngbāng", "王姐:Wángjiě", "给:gěi", "这份:zhèfèn"),
        correctAnswer = "请帮,王姐",
        audioToSpeak = "请帮我把这份文件转交给财务部王姐。"
    ),
    Exercise(
        id = "u265_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民宿",
        targetPinyin = "mínsù",
        targetTranslation = "penginapan homestay",
        correctAnswer = "penginapan homestay",
        audioToSpeak = "民宿",
        pictureOptions = listOf(
            PictureOption("u265_s4_p1_p1_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u265_s4_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u265_s4_p1_p1_1", "penginapan homestay", "", R.drawable.art_tour_hotel, true),
            PictureOption("u265_s4_p1_p1_4", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u265_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "走廊",
        targetPinyin = "zǒuláng",
        targetTranslation = "koridor / selasar",
        correctAnswer = "koridor / selasar",
        audioToSpeak = "走廊",
        pictureOptions = listOf(
            PictureOption("u265_s4_p1_p2_1", "koridor / selasar", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u265_s4_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u265_s4_p1_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u265_s4_p1_p2_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u265_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传承",
        targetPinyin = "chuánchéng",
        targetTranslation = "melestarikan & meneruskan",
        correctAnswer = "melestarikan & meneruskan",
        audioToSpeak = "传承",
        pictureOptions = listOf(
            PictureOption("u265_s4_p1_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u265_s4_p1_q3_pc1_opt1", "melestarikan & meneruskan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u265_s4_p1_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u265_s4_p1_q3_pc1_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u265_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "继承",
        targetPinyin = "jìchéng",
        targetTranslation = "mewarisi",
        correctAnswer = "mewarisi",
        audioToSpeak = "继承",
        pictureOptions = listOf(
            PictureOption("u265_s4_p1_q3_pc2_opt3", "mewarisi", "", R.drawable.art_edu_study, true),
            PictureOption("u265_s4_p1_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u265_s4_p1_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u265_s4_p1_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u265_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u265_s4_p1_q3_1", "民宿", "mínsù", "penginapan homestay"),
            MatchPairItem("u265_s4_p1_q3_2", "走廊", "zǒuláng", "koridor / selasar"),
            MatchPairItem("u265_s4_p1_q3_3", "传承", "chuánchéng", "melestarikan & meneruskan"),
            MatchPairItem("u265_s4_p1_q3_4", "继承", "jìchéng", "mewarisi")
        )
    ),
    Exercise(
        id = "u265_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penginapan homestay",
        sentenceWithBlank = "民宿 (________)",
        targetHanzi = "民宿",
        targetPinyin = "mínsù",
        correctAnswer = "minsu",
        keyboardKeys = listOf("m", "i", "n", "s", "u", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "民宿"
    ),
    Exercise(
        id = "u265_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "koridor / selasar",
        sentenceWithBlank = "走廊 (________)",
        targetHanzi = "走廊",
        targetPinyin = "zǒuláng",
        correctAnswer = "zoulang",
        keyboardKeys = listOf("z", "o", "u", "l", "a", "n", "g", "e", "i", "b", "d", "h"),
        audioToSpeak = "走廊"
    ),
    Exercise(
        id = "u265_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "去 古镇 旅游 我更 喜欢 住 温馨的 民宿",
        targetPinyin = "Qù gǔzhèn lǚyóu wǒgèng xǐhuan zhù wēnxīnde mínsù",
        targetTranslation = "Berwisata ke kota tua, saya lebih suka menginap di homestay yang hangat.",
        options = listOf(
            "Berwisata ke kota tua, saya lebih suka menginap di homestay yang hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Berwisata ke kota tua, saya lebih suka menginap di homestay yang hangat.",
        audioToSpeak = "去古镇旅游我更喜欢住温馨的民宿。"
    ),
    Exercise(
        id = "u265_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请帮 我把 这份 文件 转交 给 财务部 王姐",
        targetPinyin = "Qǐngbāng wǒbǎ zhèfèn wénjiàn zhuǎnjiāo gěi cáiwùbù Wángjiě",
        targetTranslation = "Tolong bantu teruskan dokumen ini kepada Kak Wang di bagian keuangan.",
        options = listOf(
            "Tolong bantu teruskan dokumen ini kepada Kak Wang di bagian keuangan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong bantu teruskan dokumen ini kepada Kak Wang di bagian keuangan.",
        audioToSpeak = "请帮我把这份文件转交给财务部王姐。"
    ),
    Exercise(
        id = "u265_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "去 古镇 旅游 我更 喜欢 住 温馨的 民宿",
        targetPinyin = "Qù gǔzhèn lǚyóu wǒgèng xǐhuan zhù wēnxīnde mínsù",
        targetTranslation = "Berwisata ke kota tua, saya lebih suka menginap di homestay yang hangat.",
        sentenceWithBlank = "Arti dari 「民宿」 adalah ________.",
        options = listOf("melestarikan & meneruskan", "penginapan homestay", "belajar dari pengalaman lain", "mewarisi"),
        correctAnswer = "penginapan homestay",
        audioToSpeak = "去古镇旅游我更喜欢住温馨的民宿。"
    ),
    Exercise(
        id = "u265_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berwisata ke kota tua, saya lebih suka menginap di homestay yang hangat.",
        targetHanzi = "去 古镇 旅游 我更 喜欢 住 温馨的 民宿",
        targetPinyin = "Qù gǔzhèn lǚyóu wǒgèng xǐhuan zhù wēnxīnde mínsù",
        wordChips = listOf("旅游:lǚyóu", "住:zhù", "民宿:mínsù", "我更:wǒgèng", "喜欢:xǐhuan", "温馨的:wēnxīnde", "去:Qù", "古镇:gǔzhèn"),
        correctAnswer = "去,古镇,旅游,我更,喜欢,住,温馨的,民宿",
        illustrationRes = 0,
        audioToSpeak = "去古镇旅游我更喜欢住温馨的民宿。"
    ),
    Exercise(
        id = "u265_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong bantu teruskan dokumen ini kepada Kak Wang di bagian keuangan.",
        targetHanzi = "请帮 我把 这份 文件 转交 给 财务部 王姐",
        targetPinyin = "Qǐngbāng wǒbǎ zhèfèn wénjiàn zhuǎnjiāo gěi cáiwùbù Wángjiě",
        wordChips = listOf("给:gěi", "这份:zhèfèn", "转交:zhuǎnjiāo", "王姐:Wángjiě", "我把:wǒbǎ", "文件:wénjiàn", "请帮:Qǐngbāng", "财务部:cáiwùbù"),
        correctAnswer = "请帮,我把,这份,文件,转交,给,财务部,王姐",
        audioToSpeak = "请帮我把这份文件转交给财务部王姐。"
    )
)

val bab265Stage4Part2Exercises = listOf(
    Exercise(
        id = "u265_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "走廊",
        targetPinyin = "zǒuláng",
        targetTranslation = "koridor / selasar",
        correctAnswer = "koridor / selasar",
        audioToSpeak = "走廊",
        pictureOptions = listOf(
            PictureOption("u265_s4_p2_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u265_s4_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u265_s4_p2_p1_1", "koridor / selasar", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u265_s4_p2_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u265_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "转交",
        targetPinyin = "zhuǎnjiāo",
        targetTranslation = "meneruskan / menitipkan",
        correctAnswer = "meneruskan / menitipkan",
        audioToSpeak = "转交",
        pictureOptions = listOf(
            PictureOption("u265_s4_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u265_s4_p2_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u265_s4_p2_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u265_s4_p2_p2_1", "meneruskan / menitipkan", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u265_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "传承",
        targetPinyin = "chuánchéng",
        targetTranslation = "melestarikan & meneruskan",
        correctAnswer = "melestarikan & meneruskan",
        audioToSpeak = "传承",
        pictureOptions = listOf(
            PictureOption("u265_s4_p2_q3_pc1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u265_s4_p2_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u265_s4_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u265_s4_p2_q3_pc1_opt3", "melestarikan & meneruskan", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u265_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "继承",
        targetPinyin = "jìchéng",
        targetTranslation = "mewarisi",
        correctAnswer = "mewarisi",
        audioToSpeak = "继承",
        pictureOptions = listOf(
            PictureOption("u265_s4_p2_q3_pc2_opt3", "mewarisi", "", R.drawable.art_edu_study, true),
            PictureOption("u265_s4_p2_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u265_s4_p2_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u265_s4_p2_q3_pc2_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u265_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u265_s4_p2_q3_1", "走廊", "zǒuláng", "koridor / selasar"),
            MatchPairItem("u265_s4_p2_q3_2", "转交", "zhuǎnjiāo", "meneruskan / menitipkan"),
            MatchPairItem("u265_s4_p2_q3_3", "传承", "chuánchéng", "melestarikan & meneruskan"),
            MatchPairItem("u265_s4_p2_q3_4", "继承", "jìchéng", "mewarisi")
        )
    ),
    Exercise(
        id = "u265_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "koridor / selasar",
        sentenceWithBlank = "走廊 (________)",
        targetHanzi = "走廊",
        targetPinyin = "zǒuláng",
        correctAnswer = "zoulang",
        keyboardKeys = listOf("z", "o", "u", "l", "a", "n", "g", "e", "i", "b", "d", "h"),
        audioToSpeak = "走廊"
    ),
    Exercise(
        id = "u265_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meneruskan / menitipkan",
        sentenceWithBlank = "转交 (________)",
        targetHanzi = "转交",
        targetPinyin = "zhuǎnjiāo",
        correctAnswer = "zhuanjiao",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "j", "i", "o", "e", "b", "d", "g"),
        audioToSpeak = "转交"
    ),
    Exercise(
        id = "u265_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "教学楼 的 走廊 墙壁 上 挂满了 学生 画作",
        targetPinyin = "Jiàoxuélóu de zǒuláng qiángbì shàng guàmǎnle xuésheng huàzuò",
        targetTranslation = "Dinding koridor gedung sekolah penuh dengan lukisan karya siswa.",
        options = listOf(
            "Dinding koridor gedung sekolah penuh dengan lukisan karya siswa.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dinding koridor gedung sekolah penuh dengan lukisan karya siswa.",
        audioToSpeak = "教学楼的走廊墙壁上挂满了学生画作。"
    ),
    Exercise(
        id = "u265_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 海边 民宿 推开 窗户 就能 看见 大海",
        targetPinyin = "Zhèjiā hǎibiān mínsù tuīkāi chuānghu jiùnéng kànjiàn dàhǎi",
        targetTranslation = "Homestay tepi pantai ini begitu buka jendela langsung terlihat laut.",
        options = listOf(
            "Homestay tepi pantai ini begitu buka jendela langsung terlihat laut.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Homestay tepi pantai ini begitu buka jendela langsung terlihat laut.",
        audioToSpeak = "这家海边民宿推开窗户就能看见大海。"
    ),
    Exercise(
        id = "u265_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "教学楼 的 走廊 墙壁 上 挂满了 学生 画作",
        targetPinyin = "Jiàoxuélóu de zǒuláng qiángbì shàng guàmǎnle xuésheng huàzuò",
        targetTranslation = "Dinding koridor gedung sekolah penuh dengan lukisan karya siswa.",
        sentenceWithBlank = "Dinding ________ gedung sekolah penuh dengan lukisan karya siswa.",
        options = listOf("mewarisi", "belajar dari pengalaman lain", "melestarikan & meneruskan", "koridor"),
        correctAnswer = "koridor",
        audioToSpeak = "教学楼的走廊墙壁上挂满了学生画作。"
    ),
    Exercise(
        id = "u265_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dinding koridor gedung sekolah penuh dengan lukisan karya siswa.",
        targetHanzi = "教学楼 的 走廊 墙壁 上 挂满了 学生 画作",
        targetPinyin = "Jiàoxuélóu de zǒuláng qiángbì shàng guàmǎnle xuésheng huàzuò",
        wordChips = listOf("走廊:zǒuláng", "墙壁:qiángbì", "学生:xuésheng", "上:shàng", "教学楼:Jiàoxuélóu", "挂满了:guàmǎnle", "的:de", "画作:huàzuò"),
        correctAnswer = "教学楼,的,走廊,墙壁,上,挂满了,学生,画作",
        illustrationRes = 0,
        audioToSpeak = "教学楼的走廊墙壁上挂满了学生画作。"
    ),
    Exercise(
        id = "u265_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Homestay tepi pantai ini begitu buka jendela langsung terlihat laut.",
        targetHanzi = "这家 海边 民宿 推开 窗户 就能 看见 大海",
        targetPinyin = "Zhèjiā hǎibiān mínsù tuīkāi chuānghu jiùnéng kànjiàn dàhǎi",
        wordChips = listOf("大海:dàhǎi", "就能:jiùnéng", "看见:kànjiàn", "海边:hǎibiān", "窗户:chuānghu", "这家:Zhèjiā", "民宿:mínsù", "推开:tuīkāi"),
        correctAnswer = "这家,海边,民宿,推开,窗户,就能,看见,大海",
        audioToSpeak = "这家海边民宿推开窗户就能看见大海。"
    )
)
