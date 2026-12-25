package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 115 (New HSK 5) — Stage 2: 橘子, 宽度, 铃, 男子
val bab115Stage2Part1Exercises = listOf(
    Exercise(
        id = "u115_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "橘子",
        targetPinyin = "júzi",
        targetTranslation = "jeruk mandarin",
        correctAnswer = "jeruk mandarin",
        audioToSpeak = "橘子",
        pictureOptions = listOf(
            PictureOption("u115_s2_p1_q1_o_1", "jeruk mandarin", "", R.drawable.art_food_bread, true),
            PictureOption("u115_s2_p1_q1_o_2", "sepiring nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u115_s2_p1_q1_o_3", "gelas minum", "", R.drawable.art_action_drink, false),
            PictureOption("u115_s2_p1_q1_o_4", "bunga taman", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u115_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宽度",
        targetPinyin = "kuāndù",
        targetTranslation = "ukuran lebar",
        correctAnswer = "ukuran lebar",
        audioToSpeak = "宽度",
        pictureOptions = listOf(
            PictureOption("u115_s2_p1_q2_o_1", "ukuran lebar", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u115_s2_p1_q2_o_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u115_s2_p1_q2_o_3", "papan tugas", "", R.drawable.art_work_clipboard, false),
            PictureOption("u115_s2_p1_q2_o_4", "mobil kota", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u115_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s2_p1_q3_1", "橘子", "júzi", "jeruk mandarin"),
            MatchPairItem("u115_s2_p1_q3_2", "宽度", "kuāndù", "ukuran lebar"),
            MatchPairItem("u115_s2_p1_q3_3", "道路", "dàolù", "jalan raya"),
            MatchPairItem("u115_s2_p1_q3_4", "果皮", "guǒpí", "kulit buah")
        )
    ),

    Exercise(
        id = "u115_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jeruk mandarin",
        sentenceWithBlank = "橘子 (________)",
        targetHanzi = "橘子",
        targetPinyin = "júzi",
        correctAnswer = "juzi",
        keyboardKeys = listOf("j", "u", "z", "i", "a", "e", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "橘子"
    ),

    Exercise(
        id = "u115_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ukuran lebar",
        sentenceWithBlank = "宽度 (________)",
        targetHanzi = "宽度",
        targetPinyin = "kuāndù",
        correctAnswer = "kuandu",
        keyboardKeys = listOf("k", "u", "a", "n", "d", "e", "i", "o", "b", "g", "h", "j"),
        audioToSpeak = "宽度"
    ),

    Exercise(
        id = "u115_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "秋天 到 了 市场 上 摆满 了 橘子",
        targetPinyin = "Qiūtiān dào le shìchǎng shang bǎimǎn le júzi",
        targetTranslation = "Musim gugur tiba, pasar dipenuhi jeruk mandarin.",
        options = listOf(
            "Musim gugur tiba, pasar dipenuhi jeruk mandarin.",
            "Musim hujan tiba, jalanan dipenuhi payung warna-warni.",
            "Musim panas tiba, pantai dipenuhi wisatawan mancanegara.",
            "Musim semi tiba, taman dipenuhi burung yang berkicau."
        ),
        correctAnswer = "Musim gugur tiba, pasar dipenuhi jeruk mandarin.",
        audioToSpeak = "秋天到了市场上摆满了橘子。"
    ),

    Exercise(
        id = "u115_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 条 新 公路 的 宽度 超过 二十 米",
        targetPinyin = "Zhè tiáo xīn gōnglù de kuāndù chāoguò èrshí mǐ",
        targetTranslation = "Lebar jalan raya baru ini melebihi dua puluh meter.",
        options = listOf(
            "Lebar jalan raya baru ini melebihi dua puluh meter.",
            "Jarak rumah sakit baru ini sekitar lima kilometer.",
            "Tinggi gedung perkantoran itu mencapai tiga puluh lantai.",
            "Kecepatan kereta cepat itu melampaui tiga ratus kilometer."
        ),
        correctAnswer = "Lebar jalan raya baru ini melebihi dua puluh meter.",
        audioToSpeak = "这条新公路的宽度超过二十米。"
    ),

    Exercise(
        id = "u115_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "装修 前 要 先 确认 门框 的 宽度",
        targetPinyin = "Zhuāngxiū qián yào xiān quèrèn ménkuàng de kuāndù",
        targetTranslation = "Sebelum renovasi harus memastikan dulu lebar kusen pintu.",
        sentenceWithBlank = "Sebelum renovasi harus memastikan dulu ________ kusen pintu.",
        options = listOf("lebar", "warna", "jadwal", "harga"),
        correctAnswer = "lebar",
        audioToSpeak = "装修前要先确认门框的宽度。"
    ),

    Exercise(
        id = "u115_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong kupaskan saya sebutir jeruk mandarin manis.",
        targetHanzi = "请 帮 我 剥 一个 甜 橘子",
        targetPinyin = "Qǐng bāng wǒ bāo yígè tián júzi",
        wordChips = listOf("请:Qǐng", "帮:bāng", "我:wǒ", "剥:bāo", "一个:yígè", "甜:tián", "橘子:júzi"),
        correctAnswer = "请,帮,我,剥,一个,甜,橘子",
        illustrationRes = 0,
        audioToSpeak = "请帮我剥一个甜橘子。"
    ),

    Exercise(
        id = "u115_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lebar sungai ini semakin besar di bagian hilir.",
        targetHanzi = "这 条 河 的 宽度 越来越 大",
        targetPinyin = "Zhè tiáo hé de kuāndù yuèláiyuè dà",
        wordChips = listOf("这:Zhè", "条:tiáo", "河:hé", "的:de", "宽度:kuāndù", "越来越:yuèláiyuè", "大:dà"),
        correctAnswer = "这,条,河,的,宽度,越来越,大",
        audioToSpeak = "这条河的宽度越来越大。"
    )
)

val bab115Stage2Part2Exercises = listOf(
    Exercise(
        id = "u115_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "铃",
        targetPinyin = "líng",
        targetTranslation = "bel / lonceng",
        correctAnswer = "bel / lonceng",
        audioToSpeak = "铃",
        pictureOptions = listOf(
            PictureOption("u115_s2_p2_q1_o_1", "bel / lonceng", "", R.drawable.art_time_clock, true),
            PictureOption("u115_s2_p2_q1_o_2", "kamera digital", "", R.drawable.art_digi_camera, false),
            PictureOption("u115_s2_p2_q1_o_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u115_s2_p2_q1_o_4", "baju kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u115_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "男子",
        targetPinyin = "nánzǐ",
        targetTranslation = "pria / laki-laki",
        correctAnswer = "pria / laki-laki",
        audioToSpeak = "男子",
        pictureOptions = listOf(
            PictureOption("u115_s2_p2_q2_o_1", "pria / laki-laki", "", R.drawable.art_work_gentleman, true),
            PictureOption("u115_s2_p2_q2_o_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u115_s2_p2_q2_o_3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u115_s2_p2_q2_o_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u115_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u115_s2_p2_q3_1", "铃", "líng", "bel / lonceng"),
            MatchPairItem("u115_s2_p2_q3_2", "男子", "nánzǐ", "pria / laki-laki"),
            MatchPairItem("u115_s2_p2_q3_3", "上课", "shàngkè", "masuk kelas"),
            MatchPairItem("u115_s2_p2_q3_4", "热心", "rèxīn", "berhati hangat")
        )
    ),

    Exercise(
        id = "u115_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bel / lonceng",
        sentenceWithBlank = "铃 (________)",
        targetHanzi = "铃",
        targetPinyin = "líng",
        correctAnswer = "ling",
        keyboardKeys = listOf("l", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "铃"
    ),

    Exercise(
        id = "u115_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pria / laki-laki",
        sentenceWithBlank = "男子 (________)",
        targetHanzi = "男子",
        targetPinyin = "nánzǐ",
        correctAnswer = "nanzi",
        keyboardKeys = listOf("n", "a", "z", "i", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "男子"
    ),

    Exercise(
        id = "u115_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下课 铃 刚 响 教室 里 就 热闹 起来",
        targetPinyin = "Xiàkè líng gāng xiǎng jiàoshì lǐ jiù rènao qǐlái",
        targetTranslation = "Begitu bel pulang berbunyi, ruang kelas langsung menjadi ramai.",
        options = listOf(
            "Begitu bel pulang berbunyi, ruang kelas langsung menjadi ramai.",
            "Begitu hujan reda, lapangan olahraga kembali dipenuhi siswa.",
            "Begitu film selesai, penonton keluar dari gedung bioskop.",
            "Begitu rapat dimulai, suasana kantor berubah menjadi hening."
        ),
        correctAnswer = "Begitu bel pulang berbunyi, ruang kelas langsung menjadi ramai.",
        audioToSpeak = "下课铃刚响教室里就热闹起来。"
    ),

    Exercise(
        id = "u115_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那位 热心 的 男子 主动 帮 老人 提 行李",
        targetPinyin = "Nàwèi rèxīn de nánzǐ zhǔdòng bāng lǎorén tí xíngli",
        targetTranslation = "Pria berhati hangat itu berinisiatif membantu lansia mengangkat koper.",
        options = listOf(
            "Pria berhati hangat itu berinisiatif membantu lansia mengangkat koper.",
            "Petugas stasiun itu memeriksa tiket penumpang di gerbang depan.",
            "Pelajar rajin itu meminjam buku sejarah di perpustakaan kampus.",
            "Sopir taksi itu mengantar tamu menuju hotel di pusat kota."
        ),
        correctAnswer = "Pria berhati hangat itu berinisiatif membantu lansia mengangkat koper.",
        audioToSpeak = "那位热心的男子主动帮老人提行李。"
    ),

    Exercise(
        id = "u115_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "门口 的 门 铃 响 了 请 去 开门",
        targetPinyin = "Ménkǒu de mén líng xiǎng le qǐng qù kāimén",
        targetTranslation = "Bel pintu di depan berbunyi, tolong pergi buka pintu.",
        sentenceWithBlank = "________ pintu di depan berbunyi, tolong pergi buka pintu.",
        options = listOf("Bel", "Lampu", "Kunci", "Meja"),
        correctAnswer = "Bel",
        audioToSpeak = "门口的门铃响了请去开门。"
    ),

    Exercise(
        id = "u115_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pria muda itu sangat sopan saat berbicara dengan tamu.",
        targetHanzi = "这位 年轻 男子 说话 非常 礼貌",
        targetPinyin = "Zhèwèi niánqīng nánzǐ shuōhuà fēicháng lǐmào",
        wordChips = listOf("这位:Zhèwèi", "年轻:niánqīng", "男子:nánzǐ", "说话:shuōhuà", "非常:fēicháng", "礼貌:lǐmào"),
        correctAnswer = "这位,年轻,男子,说话,非常,礼貌",
        illustrationRes = 0,
        audioToSpeak = "这位年轻男子说话非常礼貌。"
    ),

    Exercise(
        id = "u115_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suara bel masuk kelas sudah terdengar jelas.",
        targetHanzi = "上课 的 铃 声 已经 响 了",
        targetPinyin = "Shàngkè de líng shēng yǐjīng xiǎng le",
        wordChips = listOf("上课:Shàngkè", "的:de", "铃:líng", "声:shēng", "已经:yǐjīng", "响:xiǎng", "了:le"),
        correctAnswer = "上课,的,铃,声,已经,响,了",
        audioToSpeak = "上课的铃声已经响了。"
    )
)
