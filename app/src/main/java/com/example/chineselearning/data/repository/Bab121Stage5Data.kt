package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 121 (New HSK 5) — Stage 5: 熟人, 他人, 提起, 行人
val bab121Stage5Part1Exercises = listOf(
    Exercise(
        id = "u121_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "熟人",
        targetPinyin = "shúrén",
        targetTranslation = "kenalan",
        correctAnswer = "kenalan",
        audioToSpeak = "熟人",
        pictureOptions = listOf(
            PictureOption("u121_s5_p1_q1_o_1", "kenalan", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u121_s5_p1_q1_o_2", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u121_s5_p1_q1_o_3", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u121_s5_p1_q1_o_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u121_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "他人",
        targetPinyin = "tārén",
        targetTranslation = "orang lain",
        correctAnswer = "orang lain",
        audioToSpeak = "他人",
        pictureOptions = listOf(
            PictureOption("u121_s5_p1_q2_o_1", "orang lain", "", R.drawable.art_etq_bow, true),
            PictureOption("u121_s5_p1_q2_o_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u121_s5_p1_q2_o_3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u121_s5_p1_q2_o_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u121_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s5_p1_q3_1", "熟人", "shúrén", "kenalan"),
            MatchPairItem("u121_s5_p1_q3_2", "他人", "tārén", "orang lain"),
            MatchPairItem("u121_s5_p1_q3_3", "偶遇", "ǒuyù", "bertemu kebetulan"),
            MatchPairItem("u121_s5_p1_q3_4", "尊重", "zūnzhòng", "menghormati")
        )
    ),

    Exercise(
        id = "u121_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kenalan",
        sentenceWithBlank = "熟人 (________)",
        targetHanzi = "熟人",
        targetPinyin = "shúrén",
        correctAnswer = "shuren",
        keyboardKeys = listOf("s", "h", "u", "r", "e", "n", "a", "i", "o", "b", "d", "g"),
        audioToSpeak = "熟人"
    ),

    Exercise(
        id = "u121_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang lain",
        sentenceWithBlank = "他人 (________)",
        targetHanzi = "他人",
        targetPinyin = "tārén",
        correctAnswer = "taren",
        keyboardKeys = listOf("t", "a", "r", "e", "n", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "他人"
    ),

    Exercise(
        id = "u121_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚 走出 地铁站 我 就 碰见 了 一 位 多年 不见 的 熟人",
        targetPinyin = "Gāng zǒuchū dìtiězhàn wǒ jiù pèngjiàn le yí wèi duōnián bújiàn de shúrén",
        targetTranslation = "Baru keluar dari stasiun kereta bawah tanah, saya bertemu seorang kenalan lama.",
        options = listOf(
            "Baru keluar dari stasiun kereta bawah tanah, saya bertemu seorang kenalan lama.",
            "Baru tiba di ruang tunggu bandara, saya menerima pesan jadwal keberangkatan.",
            "Baru masuk ke dalam toko buku, saya menemukan kamus yang lama dicari.",
            "Baru duduk di kursi kafe, saya langsung memesan segelas teh melati hangat."
        ),
        correctAnswer = "Baru keluar dari stasiun kereta bawah tanah, saya bertemu seorang kenalan lama.",
        audioToSpeak = "刚走出地铁站我就碰见了一位多年不见的熟人。"
    ),

    Exercise(
        id = "u121_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 公共 场合 说话 轻声 是 尊重 他人 的 表现",
        targetPinyin = "Zài gōnggòng chǎnghé shuōhuà qīngshēng shì zūnzhòng tārén de biǎoxiàn",
        targetTranslation = "Berbicara pelan di tempat umum adalah wujud menghormati orang lain.",
        options = listOf(
            "Berbicara pelan di tempat umum adalah wujud menghormati orang lain.",
            "Mematikan lampu saat keluar ruangan adalah wujud menghemat energi listrik.",
            "Mencuci tangan sebelum makan adalah wujud menjaga kebersihan pribadi.",
            "Membawa tas belanja kain adalah wujud peduli kelestarian lingkungan."
        ),
        correctAnswer = "Berbicara pelan di tempat umum adalah wujud menghormati orang lain.",
        audioToSpeak = "在公共场合说话轻声是尊重他人的表现。"
    ),

    Exercise(
        id = "u121_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "乐于 帮助 他人 会 让 自己 也 收获 满满 的 快乐",
        targetPinyin = "Lèyú bāngzhù tārén huì ràng zìjǐ yě shōuhuò mǎnmǎn de kuàilè",
        targetTranslation = "Senang membantu orang lain akan membuat diri sendiri juga meraih banyak kebahagiaan.",
        sentenceWithBlank = "Senang membantu ________ akan membuat diri sendiri juga meraih banyak kebahagiaan.",
        options = listOf("orang lain", "tengah malam", "makan malam", "populasi"),
        correctAnswer = "orang lain",
        audioToSpeak = "乐于帮助他人会让自己也收获满满的快乐。"
    ),

    Exercise(
        id = "u121_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di kota kecil ini hampir semua warga di jalan adalah kenalan.",
        targetHanzi = "这 条 街 上 到处 都 是 熟人",
        targetPinyin = "Zhè tiáo jiē shang dàochù dōu shì shúrén",
        wordChips = listOf("这:Zhè", "条:tiáo", "街:jiē", "上:shang", "到处:dàochù", "都:dōu", "是:shì", "熟人:shúrén"),
        correctAnswer = "这,条,街,上,到处,都,是,熟人",
        illustrationRes = 0,
        audioToSpeak = "这条街上到处都是熟人。"
    ),

    Exercise(
        id = "u121_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita hendaknya selalu menjaga sikap ramah dan menghormati orang lain.",
        targetHanzi = "我们 应该 学会 尊重 他人",
        targetPinyin = "Wǒmen yīnggāi xuéhuì zūnzhòng tārén",
        wordChips = listOf("我们:Wǒmen", "应该:yīnggāi", "学会:xuéhuì", "尊重:zūnzhòng", "他人:tārén"),
        correctAnswer = "我们,应该,学会,尊重,他人",
        audioToSpeak = "我们应该学会尊重他人。"
    )
)

val bab121Stage5Part2Exercises = listOf(
    Exercise(
        id = "u121_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提起",
        targetPinyin = "tíqǐ",
        targetTranslation = "menyebutkan / mengangkat",
        correctAnswer = "menyebutkan / mengangkat",
        audioToSpeak = "提起",
        pictureOptions = listOf(
            PictureOption("u121_s5_p2_q1_o_1", "menyebutkan / mengangkat", "", R.drawable.art_edu_study, true),
            PictureOption("u121_s5_p2_q1_o_2", "bermain bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u121_s5_p2_q1_o_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u121_s5_p2_q1_o_4", "kebugaran", "", R.drawable.art_sport_fitness, false)
        )
    ),

    Exercise(
        id = "u121_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行人",
        targetPinyin = "xíngrén",
        targetTranslation = "pejalan kaki",
        correctAnswer = "pejalan kaki",
        audioToSpeak = "行人",
        pictureOptions = listOf(
            PictureOption("u121_s5_p2_q2_o_1", "pejalan kaki", "", R.drawable.art_trans_go, true),
            PictureOption("u121_s5_p2_q2_o_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u121_s5_p2_q2_o_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u121_s5_p2_q2_o_4", "kereta api", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u121_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u121_s5_p2_q3_1", "提起", "tíqǐ", "menyebutkan"),
            MatchPairItem("u121_s5_p2_q3_2", "行人", "xíngrén", "pejalan kaki"),
            MatchPairItem("u121_s5_p2_q3_3", "往事", "wǎngshì", "masa lalu"),
            MatchPairItem("u121_s5_p2_q3_4", "礼让", "lǐràng", "mengutamakan / memberi jalan")
        )
    ),

    Exercise(
        id = "u121_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyebutkan / mengangkat",
        sentenceWithBlank = "提起 (________)",
        targetHanzi = "提起",
        targetPinyin = "tíqǐ",
        correctAnswer = "tiqi",
        keyboardKeys = listOf("t", "i", "q", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "提起"
    ),

    Exercise(
        id = "u121_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pejalan kaki",
        sentenceWithBlank = "行人 (________)",
        targetHanzi = "行人",
        targetPinyin = "xíngrén",
        correctAnswer = "xingren",
        keyboardKeys = listOf("x", "i", "n", "g", "r", "e", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "行人"
    ),

    Exercise(
        id = "u121_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每当 提起 童年 趣事 爷爷 脸上 总 露 出 笑容",
        targetPinyin = "Měidāng tíqǐ tóngnián qùshì yéye liǎnshang zǒng lù chū xiàoróng",
        targetTranslation = "Setiap kali menyebutkan kisah lucu masa kecil, wajah kakek selalu tersenyum.",
        options = listOf(
            "Setiap kali menyebutkan kisah lucu masa kecil, wajah kakek selalu tersenyum.",
            "Setiap kali menyambut tamu di rumah, nenek selalu menyeduhkan teh hangat.",
            "Setiap kali selesai berolahraga pagi, ayah selalu minum segelas air putih.",
            "Setiap kali membaca buku cerita baru, adik selalu mencatat kata menarik."
        ),
        correctAnswer = "Setiap kali menyebutkan kisah lucu masa kecil, wajah kakek selalu tersenyum.",
        audioToSpeak = "每当提起童年趣事爷爷脸上总露出笑容。"
    ),

    Exercise(
        id = "u121_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "汽车 经过 斑马线 时 应当 主动 减速 礼让 行人",
        targetPinyin = "Qìchē jīngguò bānmǎxiàn shí yīngdāng zhǔdòng jiǎnsù lǐràng xíngrén",
        targetTranslation = "Saat mobil melewati zebra cross, pengemudi wajib melambat dan mendahulukan pejalan kaki.",
        options = listOf(
            "Saat mobil melewati zebra cross, pengemudi wajib melambat dan mendahulukan pejalan kaki.",
            "Saat kereta tiba di peron, penumpang wajib menunggu penumpang lain turun lebih dulu.",
            "Saat pesawat akan lepas landas, penumpang wajib mengenakan sabuk pengaman.",
            "Saat memasuki gedung museum, pengunjung wajib mematikan lampu kilat kamera."
        ),
        correctAnswer = "Saat mobil melewati zebra cross, pengemudi wajib melambat dan mendahulukan pejalan kaki.",
        audioToSpeak = "汽车经过斑马线时应当主动减速礼让行人。"
    ),

    Exercise(
        id = "u121_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "街上 的 行人 纷纷 打起 雨伞 加快 了 脚步",
        targetPinyin = "Jiēshang de xíngrén fēnfēn dǎqǐ yǔsǎn jiākuài le jiǎobù",
        targetTranslation = "Para pejalan kaki di jalanan serentak membuka payung dan mempercepat langkah.",
        sentenceWithBlank = "Para ________ di jalanan serentak membuka payung dan mempercepat langkah.",
        options = listOf("pejalan kaki", "kenalan", "talenta", "musuh"),
        correctAnswer = "pejalan kaki",
        audioToSpeak = "街上的行人纷纷打起雨伞加快了脚步。"
    ),

    Exercise(
        id = "u121_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemarin teman sekelas sempat menyebutkan namamu saat rapat.",
        targetHanzi = "昨天 同学 还 提起 了 你",
        targetPinyin = "Zuótiān tóngxué hái tíqǐ le nǐ",
        wordChips = listOf("昨天:Zuótiān", "同学:tóngxué", "还:hái", "提起:tíqǐ", "了:le", "你:nǐ"),
        correctAnswer = "昨天,同学,还,提起,了,你",
        illustrationRes = 0,
        audioToSpeak = "昨天同学还提起了你。"
    ),

    Exercise(
        id = "u121_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jembatan penyeberangan ini membuat pejalan kaki melintas lebih aman.",
        targetHanzi = "行人 请 走 人行横道 过 马路",
        targetPinyin = "Xíngrén qǐng zǒu rénxínghéngdào guò mǎlù",
        wordChips = listOf("行人:Xíngrén", "请:qǐng", "走:zǒu", "人行横道:rénxínghéngdào", "过:guò", "马路:mǎlù"),
        correctAnswer = "行人,请,走,人行横道,过,马路",
        audioToSpeak = "行人请走人行横道过马路。"
    )
)
