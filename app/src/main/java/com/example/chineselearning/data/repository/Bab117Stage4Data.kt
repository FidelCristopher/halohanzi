package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 117 (New HSK 5) — Stage 4: 盆, 齐, 日用品, 适用
val bab117Stage4Part1Exercises = listOf(
    Exercise(
        id = "u117_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "盆",
        targetPinyin = "pén",
        targetTranslation = "baskom / pot",
        correctAnswer = "baskom / pot",
        audioToSpeak = "盆",
        pictureOptions = listOf(
            PictureOption("u117_s4_p1_q1_o_1", "baskom / pot", "", R.drawable.art_clean_bath, true),
            PictureOption("u117_s4_p1_q1_o_2", "nasi putih", "", R.drawable.art_food_rice, false),
            PictureOption("u117_s4_p1_q1_o_3", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u117_s4_p1_q1_o_4", "ruang kelas", "", R.drawable.art_edu_classroom, false)
        )
    ),

    Exercise(
        id = "u117_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "齐",
        targetPinyin = "qí",
        targetTranslation = "rapi / lengkap",
        correctAnswer = "rapi / lengkap",
        audioToSpeak = "齐",
        pictureOptions = listOf(
            PictureOption("u117_s4_p1_q2_o_1", "rapi / lengkap", "", R.drawable.art_two_friends, true),
            PictureOption("u117_s4_p1_q2_o_2", "cuaca panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u117_s4_p1_q2_o_3", "cuaca dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u117_s4_p1_q2_o_4", "istirahat sakit", "", R.drawable.art_med_bed_rest, false)
        )
    ),

    Exercise(
        id = "u117_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s4_p1_q3_1", "盆", "pén", "baskom / pot"),
            MatchPairItem("u117_s4_p1_q3_2", "齐", "qí", "rapi / lengkap"),
            MatchPairItem("u117_s4_p1_q3_3", "绿植", "lǜzhí", "tanaman hijau"),
            MatchPairItem("u117_s4_p1_q3_4", "到齐", "dàoqí", "hadir lengkap")
        )
    ),

    Exercise(
        id = "u117_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baskom / pot",
        sentenceWithBlank = "盆 (________)",
        targetHanzi = "盆",
        targetPinyin = "pén",
        correctAnswer = "pen",
        keyboardKeys = listOf("p", "e", "n", "a", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "盆"
    ),

    Exercise(
        id = "u117_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rapi / lengkap",
        sentenceWithBlank = "齐 (________)",
        targetHanzi = "齐",
        targetPinyin = "qí",
        correctAnswer = "qi",
        keyboardKeys = listOf("q", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "齐"
    ),

    Exercise(
        id = "u117_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "阳台 上 种着 好 几 盆 翠绿 的 盆栽 植物",
        targetPinyin = "Yángtái shang zhòngzhe hǎo jǐ pén cuìlǜ de pénzāi zhíwù",
        targetTranslation = "Di balkon tertanam beberapa pot tanaman hias berwarna hijau zamrud.",
        options = listOf(
            "Di balkon tertanam beberapa pot tanaman hias berwarna hijau zamrud.",
            "Di dapur tersusun rapi beberapa panci baja antikarat baru.",
            "Di ruang tamu tergantung dua lampu gantung bergaya minimalis.",
            "Di kamar tidur tersedia dua bantal katun yang sangat empuk."
        ),
        correctAnswer = "Di balkon tertanam beberapa pot tanaman hias berwarna hijau zamrud.",
        audioToSpeak = "阳台上种着好几盆翠绿的盆栽植物。"
    ),

    Exercise(
        id = "u117_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "所有 参会 人员 都 已经 到 齐 会议 现在 开始",
        targetPinyin = "Suǒyǒu cānhuì rényuán dōu yǐjīng dào qí huìyì xiànzài kāishǐ",
        targetTranslation = "Seluruh peserta rapat sudah hadir lengkap, rapat dimulai sekarang.",
        options = listOf(
            "Seluruh peserta rapat sudah hadir lengkap, rapat dimulai sekarang.",
            "Seluruh barang belanjaan sudah diantar menuju pintu depan rumah.",
            "Seluruh dokumen proyek sudah disimpan pada folder arsip kantor.",
            "Seluruh kamar hotel sudah dibersihkan sebelum tamu rombongan tiba."
        ),
        correctAnswer = "Seluruh peserta rapat sudah hadir lengkap, rapat dimulai sekarang.",
        audioToSpeak = "所有参会人员都已经到齐会议现在开始。"
    ),

    Exercise(
        id = "u117_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妹妹 在 书桌 旁 放 了 一 盆 可爱 的 多肉",
        targetPinyin = "Mèimei zài shūzhuō páng fàng le yì pén kě'ài de duōròu",
        targetTranslation = "Adik meletakkan satu pot tanaman sukulen lucu di samping meja belajar.",
        sentenceWithBlank = "Adik meletakkan satu ________ tanaman sukulen lucu di samping meja belajar.",
        options = listOf("pot", "saku", "selimut", "naga"),
        correctAnswer = "pot",
        audioToSpeak = "妹妹在书桌旁放了一盆可爱的多肉。"
    ),

    Exercise(
        id = "u117_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua bahan masakan sudah disiapkan lengkap di atas meja.",
        targetHanzi = "做饭 的 材料 都 准备 齐 了",
        targetPinyin = "Zuòfàn de cáiliào dōu zhǔnbèi qí le",
        wordChips = listOf("做饭:Zuòfàn", "的:de", "材料:cáiliào", "都:dōu", "准备:zhǔnbèi", "齐:qí", "了:le"),
        correctAnswer = "做饭,的,材料,都,准备,齐,了",
        illustrationRes = 0,
        audioToSpeak = "做饭的材料都准备齐了。"
    ),

    Exercise(
        id = "u117_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu mengisi baskom dengan air hangat untuk mencuci sayuran.",
        targetHanzi = "妈妈 用 盆 接 了 温水",
        targetPinyin = "Māma yòng pén jiē le wēnshuǐ",
        wordChips = listOf("妈妈:Māma", "用:yòng", "盆:pén", "接:jiē", "了:le", "温水:wēnshuǐ"),
        correctAnswer = "妈妈,用,盆,接,了,温水",
        audioToSpeak = "妈妈用盆接了温水。"
    )
)

val bab117Stage4Part2Exercises = listOf(
    Exercise(
        id = "u117_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日用品",
        targetPinyin = "rìyòngpǐn",
        targetTranslation = "kebutuhan harian",
        correctAnswer = "kebutuhan harian",
        audioToSpeak = "日用品",
        pictureOptions = listOf(
            PictureOption("u117_s4_p2_q1_o_1", "kebutuhan harian", "", R.drawable.art_etq_gift, true),
            PictureOption("u117_s4_p2_q1_o_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u117_s4_p2_q1_o_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u117_s4_p2_q1_o_4", "murid", "", R.drawable.art_person_murid, false)
        )
    ),

    Exercise(
        id = "u117_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "适用",
        targetPinyin = "shìyòng",
        targetTranslation = "cocok / berlaku",
        correctAnswer = "cocok / berlaku",
        audioToSpeak = "适用",
        pictureOptions = listOf(
            PictureOption("u117_s4_p2_q2_o_1", "cocok / berlaku", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u117_s4_p2_q2_o_2", "bermain bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u117_s4_p2_q2_o_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u117_s4_p2_q2_o_4", "kebugaran", "", R.drawable.art_sport_fitness, false)
        )
    ),

    Exercise(
        id = "u117_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u117_s4_p2_q3_1", "日用品", "rìyòngpǐn", "kebutuhan harian"),
            MatchPairItem("u117_s4_p2_q3_2", "适用", "shìyòng", "cocok / berlaku"),
            MatchPairItem("u117_s4_p2_q3_3", "超市", "chāoshì", "supermarket"),
            MatchPairItem("u117_s4_p2_q3_4", "规定", "guīdìng", "peraturan")
        )
    ),

    Exercise(
        id = "u117_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebutuhan harian",
        sentenceWithBlank = "日用品 (________)",
        targetHanzi = "日用品",
        targetPinyin = "rìyòngpǐn",
        correctAnswer = "riyongpin",
        keyboardKeys = listOf("r", "i", "y", "o", "n", "g", "p", "a", "e", "u", "b", "d"),
        audioToSpeak = "日用品"
    ),

    Exercise(
        id = "u117_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cocok / berlaku",
        sentenceWithBlank = "适用 (________)",
        targetHanzi = "适用",
        targetPinyin = "shìyòng",
        correctAnswer = "shiyong",
        keyboardKeys = listOf("s", "h", "i", "y", "o", "n", "g", "a", "e", "u", "b", "d"),
        audioToSpeak = "适用"
    ),

    Exercise(
        id = "u117_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "楼下 的 便利店 可以 买到 各种 常用 日用品",
        targetPinyin = "Lóuxià de biànlìdiàn kěyǐ mǎidào gèzhǒng chángyòng rìyòngpǐn",
        targetTranslation = "Minimarket di lantai bawah menjual berbagai barang kebutuhan harian.",
        options = listOf(
            "Minimarket di lantai bawah menjual berbagai barang kebutuhan harian.",
            "Restoran di seberang jalan menyajikan hidangan laut segar setiap malam.",
            "Perpustakaan di pusat kota membuka layanan peminjaman buku daring.",
            "Klinik di sudut jalan melayani pemeriksaan kesehatan umum setiap hari."
        ),
        correctAnswer = "Minimarket di lantai bawah menjual berbagai barang kebutuhan harian.",
        audioToSpeak = "楼下的便利店可以买到各种常用日用品。"
    ),

    Exercise(
        id = "u117_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 条 新 规定 适用 于 公司 全体 正式 员工",
        targetPinyin = "Zhè tiáo xīn guīdìng shìyòng yú gōngsī quántǐ zhèngshì yuángōng",
        targetTranslation = "Peraturan baru ini berlaku bagi seluruh karyawan tetap perusahaan.",
        options = listOf(
            "Peraturan baru ini berlaku bagi seluruh karyawan tetap perusahaan.",
            "Jadwal pelatihan ini disusun berdasarkan masukan tim pemasaran.",
            "Fasilitas parkir ini dibuka khusus bagi pengunjung gedung utama.",
            "Program beasiswa ini ditujukan untuk pelajar berprestasi tingkat nasional."
        ),
        correctAnswer = "Peraturan baru ini berlaku bagi seluruh karyawan tetap perusahaan.",
        audioToSpeak = "这条新规定适用于公司全体正式员工。"
    ),

    Exercise(
        id = "u117_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "搬进 新家 后 我们 去 超市 采购 了 日用品",
        targetPinyin = "Bānjìn xīnjiā hòu wǒmen qù chāoshì cǎigòu le rìyòngpǐn",
        targetTranslation = "Setelah pindah ke rumah baru, kami pergi ke supermarket membeli kebutuhan harian.",
        sentenceWithBlank = "Setelah pindah ke rumah baru, kami pergi ke supermarket membeli ________.",
        options = listOf("kebutuhan harian", "tiket pesawat", "piala juara", "stasiun kereta"),
        correctAnswer = "kebutuhan harian",
        audioToSpeak = "搬进新家后我们去超市采购了日用品。"
    ),

    Exercise(
        id = "u117_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Metode belajar ini sangat cocok bagi pemula bahasa Mandarin.",
        targetHanzi = "这个 方法 非常 适用 于 初学者",
        targetPinyin = "Zhège fāngfǎ fēicháng shìyòng yú chūxuézhě",
        wordChips = listOf("这个:Zhège", "方法:fāngfǎ", "非常:fēicháng", "适用:shìyòng", "于:yú", "初学者:chūxuézhě"),
        correctAnswer = "这个,方法,非常,适用,于,初学者",
        illustrationRes = 0,
        audioToSpeak = "这个方法非常适用于初学者。"
    ),

    Exercise(
        id = "u117_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kebutuhan harian seperti sabun dan handuk tertata rapi di rak.",
        targetHanzi = "日用品 整齐 摆 在 架子 上",
        targetPinyin = "Rìyòngpǐn zhěngqí bǎi zài jiàzi shang",
        wordChips = listOf("日用品:Rìyòngpǐn", "整齐:zhěngqí", "摆:bǎi", "在:zài", "架子:jiàzi", "上:shang"),
        correctAnswer = "日用品,整齐,摆,在,架子,上",
        audioToSpeak = "日用品整齐摆在架子上。"
    )
)
