package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 136 (New HSK 5) — Stage 4: 沙漠, 沙子, 山区, 土地
val bab136Stage4Part1Exercises = listOf(
    Exercise(
        id = "u136_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沙漠",
        targetPinyin = "shāmò",
        targetTranslation = "gurun pasir",
        correctAnswer = "gurun pasir",
        audioToSpeak = "沙漠",
        pictureOptions = listOf(
            PictureOption("u136_s4_p1_q1_o_1", "gurun pasir", "", R.drawable.art_weather_hot, true),
            PictureOption("u136_s4_p1_q1_o_2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u136_s4_p1_q1_o_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u136_s4_p1_q1_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u136_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "沙子",
        targetPinyin = "shāzi",
        targetTranslation = "pasir",
        correctAnswer = "pasir",
        audioToSpeak = "沙子",
        pictureOptions = listOf(
            PictureOption("u136_s4_p1_q2_o_1", "pasir", "", R.drawable.art_tour_travel, true),
            PictureOption("u136_s4_p1_q2_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u136_s4_p1_q2_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u136_s4_p1_q2_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u136_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s4_p1_q3_1", "沙漠", "shāmò", "gurun pasir"),
            MatchPairItem("u136_s4_p1_q3_2", "沙子", "shāzi", "pasir"),
            MatchPairItem("u136_s4_p1_q3_3", "骆驼", "luòtuo", "unta"),
            MatchPairItem("u136_s4_p1_q3_4", "海滩", "hǎitān", "pantai")
        )
    ),

    Exercise(
        id = "u136_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gurun pasir",
        sentenceWithBlank = "沙漠 (________)",
        targetHanzi = "沙漠",
        targetPinyin = "shāmò",
        correctAnswer = "shamo",
        keyboardKeys = listOf("s", "h", "a", "m", "o", "e", "i", "u", "b", "d", "g", "j"),
        audioToSpeak = "沙漠"
    ),

    Exercise(
        id = "u136_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasir",
        sentenceWithBlank = "沙子 (________)",
        targetHanzi = "沙子",
        targetPinyin = "shāzi",
        correctAnswer = "shazi",
        keyboardKeys = listOf("s", "h", "a", "z", "i", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "沙子"
    ),

    Exercise(
        id = "u136_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "沙漠 地区 白天 非常 炎热 夜晚 气温 却 降得 很 低",
        targetPinyin = "Shāmò dìqū báitiān fēicháng yánrè yèwǎn qìwēn què jiàngde hěn dī",
        targetTranslation = "Di wilayah gurun pasir, siang hari sangat terik, tetapi malam hari suhunya turun sangat rendah.",
        options = listOf(
            "Di wilayah gurun pasir, siang hari sangat terik, tetapi malam hari suhunya turun sangat rendah.",
            "Di pusat kota modern, transportasi umum beroperasi lancar sejak pagi hingga larut malam.",
            "Di desa pesisir pantai, para nelayan berangkat melaut sebelum matahari terbit.",
            "Di ruang baca kampus, mahasiswa dapat mengakses jaringan internet cepat secara gratis."
        ),
        correctAnswer = "Di wilayah gurun pasir, siang hari sangat terik, tetapi malam hari suhunya turun sangat rendah.",
        audioToSpeak = "沙漠地区白天非常炎热夜晚气温却降得很低。"
    ),

    Exercise(
        id = "u136_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "孩子 们 在 海滩 上 用 细软 的 沙子 堆 出 一 座 小 城堡",
        targetPinyin = "Háizi men zài hǎitān shàng yòng xìruǎn de shāzi duī chū yí zuò xiǎo chéngbǎo",
        targetTranslation = "Anak-anak di pantai menggunakan pasir halus untuk membangun sebuah istana kecil.",
        options = listOf(
            "Anak-anak di pantai menggunakan pasir halus untuk membangun sebuah istana kecil.",
            "Para siswa di kelas menggunakan kertas warna untuk membuat hiasan dinding.",
            "Koki di dapur menggunakan rempah segar untuk memasak sup hangat malam ini.",
            "Ayah di halaman menggunakan selang air untuk menyiram bunga mawar merah."
        ),
        correctAnswer = "Anak-anak di pantai menggunakan pasir halus untuk membangun sebuah istana kecil.",
        audioToSpeak = "孩子们在海滩上用细软的沙子堆出一座小城堡。"
    ),

    Exercise(
        id = "u136_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "风 太 大 了 眼睛 里 不小心 吹 进 了 一 粒 沙子",
        targetPinyin = "Fēng tài dà le yǎnjing lǐ bùxiǎoxīn chuī jìn le yí lì shāzi",
        targetTranslation = "Anginnya terlalu kencang, sebutir pasir tidak sengaja tertiup masuk ke mata.",
        sentenceWithBlank = "Anginnya terlalu kencang, sebutir ________ tidak sengaja tertiup masuk ke mata.",
        options = listOf("pasir", "danau", "sungai", "gua"),
        correctAnswer = "pasir",
        audioToSpeak = "风太大了眼睛里不小心吹进了一粒沙子。"
    ),

    Exercise(
        id = "u136_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Unta adalah hewan yang sangat tangguh melintasi gurun pasir.",
        targetHanzi = "骆驼 能 轻松 穿越 广阔 的 沙漠",
        targetPinyin = "Luòtuo néng qīngsōng chuānyuè guǎngkuò de shāmò",
        wordChips = listOf("骆驼:Luòtuo", "能:néng", "轻松:qīngsōng", "穿越:chuānyuè", "广阔:guǎngkuò", "的:de", "沙漠:shāmò"),
        correctAnswer = "骆驼,能,轻松,穿越,广阔,的,沙漠",
        illustrationRes = 0,
        audioToSpeak = "骆驼能轻松穿越广阔的沙漠。"
    ),

    Exercise(
        id = "u136_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pasir di pantai ini sangat halus dan berwarna putih bersih.",
        targetHanzi = "这 片 海滩 的 沙子 又 细 又 白",
        targetPinyin = "Zhè piàn hǎitān de shāzi yòu xì yòu bái",
        wordChips = listOf("这:Zhè", "片:piàn", "海滩:hǎitān", "的:de", "沙子:shāzi", "又:yòu", "细:xì", "又:yòu", "白:bái"),
        correctAnswer = "这,片,海滩,的,沙子,又,细,又,白",
        audioToSpeak = "这片海滩的沙子又细又白。"
    )
)

val bab136Stage4Part2Exercises = listOf(
    Exercise(
        id = "u136_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "山区",
        targetPinyin = "shānqū",
        targetTranslation = "daerah pegunungan",
        correctAnswer = "daerah pegunungan",
        audioToSpeak = "山区",
        pictureOptions = listOf(
            PictureOption("u136_s4_p2_q1_o_1", "daerah pegunungan", "", R.drawable.art_tour_travel, true),
            PictureOption("u136_s4_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u136_s4_p2_q1_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u136_s4_p2_q1_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u136_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "土地",
        targetPinyin = "tǔdì",
        targetTranslation = "tanah / lahan",
        correctAnswer = "tanah / lahan",
        audioToSpeak = "土地",
        pictureOptions = listOf(
            PictureOption("u136_s4_p2_q2_o_1", "tanah / lahan", "", R.drawable.art_nature_flower, true),
            PictureOption("u136_s4_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u136_s4_p2_q2_o_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u136_s4_p2_q2_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u136_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s4_p2_q3_1", "山区", "shānqū", "daerah pegunungan"),
            MatchPairItem("u136_s4_p2_q3_2", "土地", "tǔdì", "tanah / lahan"),
            MatchPairItem("u136_s4_p2_q3_3", "公路", "gōnglù", "jalan raya"),
            MatchPairItem("u136_s4_p2_q3_4", "肥沃", "féiwò", "subur")
        )
    ),

    Exercise(
        id = "u136_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daerah pegunungan",
        sentenceWithBlank = "山区 (________)",
        targetHanzi = "山区",
        targetPinyin = "shānqū",
        correctAnswer = "shanqu",
        keyboardKeys = listOf("s", "h", "a", "n", "q", "u", "e", "i", "o", "b", "d", "g"),
        audioToSpeak = "山区"
    ),

    Exercise(
        id = "u136_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tanah / lahan",
        sentenceWithBlank = "土地 (________)",
        targetHanzi = "土地",
        targetPinyin = "tǔdì",
        correctAnswer = "tudi",
        keyboardKeys = listOf("t", "u", "d", "i", "a", "e", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "土地"
    ),

    Exercise(
        id = "u136_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 修 的 公路 让 偏远 山区 的 农产品 顺利 运 进 了 城市",
        targetPinyin = "Xīn xiū de gōnglù ràng piānyuǎn shānqū de nóngchǎnpǐn shùnlì yùn jìn le chéngshì",
        targetTranslation = "Jalan raya yang baru dibangun membuat hasil bumi daerah pegunungan terpencil lancar dikirim ke kota.",
        options = listOf(
            "Jalan raya yang baru dibangun membuat hasil bumi daerah pegunungan terpencil lancar dikirim ke kota.",
            "Perpustakaan baru di dekat taman membuat warga semakin gemar membaca buku setiap minggu.",
            "Lampu jalan bertenaga surya membuat gang kecil di kompleks menjadi terang sepanjang malam.",
            "Aplikasi peta digital terbaru membantu pengemudi menghindari kemacetan di jam sibuk."
        ),
        correctAnswer = "Jalan raya yang baru dibangun membuat hasil bumi daerah pegunungan terpencil lancar dikirim ke kota.",
        audioToSpeak = "新修的公路让偏远山区的农产品顺利运进了城市。"
    ),

    Exercise(
        id = "u136_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "农民 伯伯 辛勤 耕种 着 这 片 肥沃 的 土地",
        targetPinyin = "Nóngmín bóbo xīnqín gēngzhòng zhe zhè piàn féiwò de tǔdì",
        targetTranslation = "Paman petani dengan tekun menggarap lahan tanah yang subur ini.",
        options = listOf(
            "Paman petani dengan tekun menggarap lahan tanah yang subur ini.",
            "Pelukis muda itu dengan sabar melukis pemandangan danau di atas kanvas.",
            "Dokter ramah itu dengan teliti memeriksa tekanan darah pasien lanjut usia.",
            "Pemandu wisata itu dengan jelas menjelaskan sejarah bangunan tua di pusat kota."
        ),
        correctAnswer = "Paman petani dengan tekun menggarap lahan tanah yang subur ini.",
        audioToSpeak = "农民伯伯辛勤耕种着这片肥沃的土地。"
    ),

    Exercise(
        id = "u136_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我们 要 珍惜 每 一 寸 土地 合理 规划 耕地 资源",
        targetPinyin = "Wǒmen yào zhēnxī měi yí cùn tǔdì hélǐ guīhuà gēngdì zīyuán",
        targetTranslation = "Kita harus menghargai setiap jengkal tanah dan merencanakan lahan pertanian secara bijak.",
        sentenceWithBlank = "Kita harus menghargai setiap jengkal ________ dan merencanakan lahan pertanian secara bijak.",
        options = listOf("tanah", "pasir", "makanan laut", "bea cukai"),
        correctAnswer = "tanah",
        audioToSpeak = "我们要珍惜每一寸土地合理规划耕地资源。"
    ),

    Exercise(
        id = "u136_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Udara di daerah pegunungan sangat segar dan sejuk di pagi hari.",
        targetHanzi = "山区 早晨 的 空气 格外 清新",
        targetPinyin = "Shānqū zǎochen de kōngqì géwài qīngxīn",
        wordChips = listOf("山区:Shānqū", "早晨:zǎochen", "的:de", "空气:kōngqì", "格外:géwài", "清新:qīngxīn"),
        correctAnswer = "山区,早晨,的,空气,格外,清新",
        illustrationRes = 0,
        audioToSpeak = "山区早晨的空气格外清新。"
    ),

    Exercise(
        id = "u136_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tanah di lembah ini sangat subur dan cocok untuk menanam teh.",
        targetHanzi = "山谷 里 的 土地 非常 适合 种茶",
        targetPinyin = "Shāngǔ lǐ de tǔdì fēicháng shìhé zhòngchá",
        wordChips = listOf("山谷:Shāngǔ", "里:lǐ", "的:de", "土地:tǔdì", "非常:fēicháng", "适合:shìhé", "种茶:zhòngchá"),
        correctAnswer = "山谷,里,的,土地,非常,适合,种茶",
        audioToSpeak = "山谷里的土地非常适合种茶。"
    )
)
