package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 129 (New HSK 5) — Stage 1: 断, 二手, 含有, 门诊
val bab129Stage1Part1Exercises = listOf(
    Exercise(
        id = "u129_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "断",
        targetPinyin = "duàn",
        targetTranslation = "patah / terputus",
        correctAnswer = "patah / terputus",
        audioToSpeak = "断",
        pictureOptions = listOf(
            PictureOption("u129_s1_p1_q1_o_1", "patah / terputus", "", R.drawable.art_mod_wrong, true),
            PictureOption("u129_s1_p1_q1_o_2", "sehat", "", R.drawable.art_med_healthy, false),
            PictureOption("u129_s1_p1_q1_o_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u129_s1_p1_q1_o_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u129_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "二手",
        targetPinyin = "èrshǒu",
        targetTranslation = "bekas / tangan kedua",
        correctAnswer = "bekas / tangan kedua",
        audioToSpeak = "二手",
        pictureOptions = listOf(
            PictureOption("u129_s1_p1_q2_o_1", "bekas / tangan kedua", "", R.drawable.art_shop_mall, true),
            PictureOption("u129_s1_p1_q2_o_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u129_s1_p1_q2_o_3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u129_s1_p1_q2_o_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),

    Exercise(
        id = "u129_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s1_p1_q3_1", "断", "duàn", "patah / terputus"),
            MatchPairItem("u129_s1_p1_q3_2", "二手", "èrshǒu", "bekas / tangan kedua"),
            MatchPairItem("u129_s1_p1_q3_3", "骨折", "gǔzhé", "patah tulang"),
            MatchPairItem("u129_s1_p1_q3_4", "书店", "shūdiàn", "toko buku")
        )
    ),

    Exercise(
        id = "u129_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "patah / terputus",
        sentenceWithBlank = "断 (________)",
        targetHanzi = "断",
        targetPinyin = "duàn",
        correctAnswer = "duan",
        keyboardKeys = listOf("d", "u", "a", "n", "e", "i", "o", "b", "g", "h", "j", "l"),
        audioToSpeak = "断"
    ),

    Exercise(
        id = "u129_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bekas / tangan kedua",
        sentenceWithBlank = "二手 (________)",
        targetHanzi = "二手",
        targetPinyin = "èrshǒu",
        correctAnswer = "ershou",
        keyboardKeys = listOf("e", "r", "s", "h", "o", "u", "a", "i", "b", "d", "g", "j"),
        audioToSpeak = "二手"
    ),

    Exercise(
        id = "u129_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 根 绳子 承重 太 大 突然 从 中间 断 了",
        targetPinyin = "Zhè gēn shéngzi chéngzhòng tài dà tūrán cóng zhōngjiān duàn le",
        targetTranslation = "Tali ini menahan beban terlalu berat sehingga tiba-tiba putus di bagian tengah.",
        options = listOf(
            "Tali ini menahan beban terlalu berat sehingga tiba-tiba putus di bagian tengah.",
            "Jembatan kayu ini baru saja diperbaiki sehingga sangat kokoh dilalui warga.",
            "Lampu ruang baca ini sangat terang sehingga nyaman untuk membaca malam hari.",
            "Sepeda baru ini sangat ringan sehingga mudah dikayuh menuju kampus."
        ),
        correctAnswer = "Tali ini menahan beban terlalu berat sehingga tiba-tiba putus di bagian tengah.",
        audioToSpeak = "这根绳子承重太大突然从中间断了。"
    ),

    Exercise(
        id = "u129_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "环保 理念 下 越来越 多 学生 愿意 购买 二手 教材",
        targetPinyin = "Huánbǎo lǐniàn xià yuèláiyuè duō xuésheng yuànyì gòumǎi èrshǒu jiàocái",
        targetTranslation = "Dengan semangat ramah lingkungan, makin banyak siswa bersedia membeli buku ajar bekas.",
        options = listOf(
            "Dengan semangat ramah lingkungan, makin banyak siswa bersedia membeli buku ajar bekas.",
            "Dengan bantuan kamus digital, makin banyak pemula cepat menguasai intonasi Mandarin.",
            "Dengan jadwal kereta baru, makin banyak pekerja memilih transportasi umum setiap hari.",
            "Dengan fasilitas klinik modern, makin banyak warga rutin memeriksakan kesehatan."
        ),
        correctAnswer = "Dengan semangat ramah lingkungan, makin banyak siswa bersedia membeli buku ajar bekas.",
        audioToSpeak = "环保理念下越来越多学生愿意购买二手教材。"
    ),

    Exercise(
        id = "u129_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "远离 二手 烟 对 保护 家人 呼吸 健康 非常 重要",
        targetPinyin = "Yuǎnlí èrshǒu yān duì bǎohù jiārén hūxī jiànkāng fēicháng zhòngyào",
        targetTranslation = "Menjauhi asap rokok pasif sangat penting untuk melindungi kesehatan pernapasan keluarga.",
        sentenceWithBlank = "Menjauhi asap rokok ________ sangat penting untuk melindungi kesehatan pernapasan keluarga.",
        options = listOf("pasif", "lembap", "medis", "baru"),
        correctAnswer = "pasif",
        audioToSpeak = "远离二手烟对保护家人呼吸健康非常重要。"
    ),

    Exercise(
        id = "u129_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Syukurlah saat terjatuh kemarin tulangnya tidak sampai patah.",
        targetHanzi = "幸好 骨头 没有 摔 断",
        targetPinyin = "Xìnghǎo gǔtou méiyǒu shuāi duàn",
        wordChips = listOf("幸好:Xìnghǎo", "骨头:gǔtou", "没有:méiyǒu", "摔:shuāi", "断:duàn"),
        correctAnswer = "幸好,骨头,没有,摔,断",
        illustrationRes = 0,
        audioToSpeak = "幸好骨头没有摔断。"
    ),

    Exercise(
        id = "u129_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya membeli sepeda bekas yang masih sangat terawat dan bersih.",
        targetHanzi = "我 买 了 一 辆 二手 自行车",
        targetPinyin = "Wǒ mǎi le yí liàng èrshǒu zìxíngchē",
        wordChips = listOf("我:Wǒ", "买:mǎi", "了:le", "一:yí", "辆:liàng", "二手:èrshǒu", "自行车:zìxíngchē"),
        correctAnswer = "我,买,了,一,辆,二手,自行车",
        audioToSpeak = "我买了一辆二手自行车。"
    )
)

val bab129Stage1Part2Exercises = listOf(
    Exercise(
        id = "u129_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "含有",
        targetPinyin = "hányǒu",
        targetTranslation = "mengandung",
        correctAnswer = "mengandung",
        audioToSpeak = "含有",
        pictureOptions = listOf(
            PictureOption("u129_s1_p2_q1_o_1", "mengandung", "", R.drawable.art_food_tea, true),
            PictureOption("u129_s1_p2_q1_o_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u129_s1_p2_q1_o_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u129_s1_p2_q1_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u129_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "门诊",
        targetPinyin = "ménzhěn",
        targetTranslation = "poliklinik rawat jalan",
        correctAnswer = "poliklinik rawat jalan",
        audioToSpeak = "门诊",
        pictureOptions = listOf(
            PictureOption("u129_s1_p2_q2_o_1", "poliklinik rawat jalan", "", R.drawable.art_person_dokter, true),
            PictureOption("u129_s1_p2_q2_o_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u129_s1_p2_q2_o_3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u129_s1_p2_q2_o_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    Exercise(
        id = "u129_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s1_p2_q3_1", "含有", "hányǒu", "mengandung"),
            MatchPairItem("u129_s1_p2_q3_2", "门诊", "ménzhěn", "poliklinik rawat jalan"),
            MatchPairItem("u129_s1_p2_q3_3", "成分", "chéngfèn", "kandungan / bahan"),
            MatchPairItem("u129_s1_p2_q3_4", "挂号", "guàhào", "mendaftar berobat")
        )
    ),

    Exercise(
        id = "u129_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengandung",
        sentenceWithBlank = "含有 (________)",
        targetHanzi = "含有",
        targetPinyin = "hányǒu",
        correctAnswer = "hanyou",
        keyboardKeys = listOf("h", "a", "n", "y", "o", "u", "e", "i", "b", "d", "g", "j"),
        audioToSpeak = "含有"
    ),

    Exercise(
        id = "u129_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "poliklinik rawat jalan",
        sentenceWithBlank = "门诊 (________)",
        targetHanzi = "门诊",
        targetPinyin = "ménzhěn",
        correctAnswer = "menzhen",
        keyboardKeys = listOf("m", "e", "n", "z", "h", "a", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "门诊"
    ),

    Exercise(
        id = "u129_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 种 天然 饮品 含有 丰富 的 矿物质 与 维生素",
        targetPinyin = "Zhè zhǒng tiānrán yǐnpǐn hányǒu fēngfù de kuàngwùzhì yǔ wéishēngsù",
        targetTranslation = "Minuman alami ini mengandung mineral dan vitamin yang sangat kaya.",
        options = listOf(
            "Minuman alami ini mengandung mineral dan vitamin yang sangat kaya.",
            "Klinik gigi ini menyediakan pemeriksaan rutin bagi anak-anak setiap Sabtu.",
            "Rumah sakit ini membuka layanan pendaftaran daring sejak pukul tujuh pagi.",
            "Apotek ini buka dua puluh empat jam melayani kebutuhan obat darurat."
        ),
        correctAnswer = "Minuman alami ini mengandung mineral dan vitamin yang sangat kaya.",
        audioToSpeak = "这种天然饮品含有丰富的矿物质与维生素。"
    ),

    Exercise(
        id = "u129_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "市民 现在 可以 提前 在 手机 上 预约 医院 门诊 号",
        targetPinyin = "Shìmín xiànzài kěyǐ tíqián zài shǒujī shang yùyuē yīyuàn ménzhěn hào",
        targetTranslation = "Warga kini dapat memesan nomor antrean poliklinik rawat jalan lebih awal lewat ponsel.",
        options = listOf(
            "Warga kini dapat memesan nomor antrean poliklinik rawat jalan lebih awal lewat ponsel.",
            "Pelajar kini dapat meminjam buku elektronik perpustakaan daerah dari rumah.",
            "Wisatawan kini dapat membeli tiket museum secara daring tanpa mengantre panjang.",
            "Penumpang kini dapat memeriksa jadwal kedatangan bus secara langsung di aplikasi."
        ),
        correctAnswer = "Warga kini dapat memesan nomor antrean poliklinik rawat jalan lebih awal lewat ponsel.",
        audioToSpeak = "市民现在可以提前在手机上预约医院门诊号。"
    ),

    Exercise(
        id = "u129_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 家 医院 的 儿科 门诊 周末 也 正常 开放",
        targetPinyin = "Zhè jiā yīyuàn de érkē ménzhěn zhōumò yě zhèngcháng kāifàng",
        targetTranslation = "Poliklinik rawat jalan anak di rumah sakit ini juga buka normal pada akhir pekan.",
        sentenceWithBlank = "________ anak di rumah sakit ini juga buka normal pada akhir pekan.",
        options = listOf("Poliklinik rawat jalan", "Sarung tangan", "Jabatan tangan", "Prosedur"),
        correctAnswer = "Poliklinik rawat jalan",
        audioToSpeak = "这家医院的儿科门诊周末也正常开放。"
    ),

    Exercise(
        id = "u129_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kacang kedelai mengandung protein nabati berkualitas tinggi bagi tubuh.",
        targetHanzi = "大豆 含有 丰富 优质 蛋白",
        targetPinyin = "Dàdòu hányǒu fēngfù yōuzhì dànbái",
        wordChips = listOf("大豆:Dàdòu", "含有:hányǒu", "丰富:fēngfù", "优质:yōuzhì", "蛋白:dànbái"),
        correctAnswer = "大豆,含有,丰富,优质,蛋白",
        illustrationRes = 0,
        audioToSpeak = "大豆含有丰富优质蛋白。"
    ),

    Exercise(
        id = "u129_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pagi ini saya menemani nenek periksa ke poliklinik rawat jalan.",
        targetHanzi = "今天 我 陪 奶奶 去 看 门诊",
        targetPinyin = "Jīntiān wǒ péi nǎinai qù kàn ménzhěn",
        wordChips = listOf("今天:Jīntiān", "我:wǒ", "陪:péi", "奶奶:nǎinai", "去:qù", "看:kàn", "门诊:ménzhěn"),
        correctAnswer = "今天,我,陪,奶奶,去,看,门诊",
        audioToSpeak = "今天我陪奶奶去看门诊。"
    )
)
