package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 125 (New HSK 5) — Stage 4: 平安, 穷, 锁, 填
val bab125Stage4Part1Exercises = listOf(
    Exercise(
        id = "u125_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平安",
        targetPinyin = "píng'ān",
        targetTranslation = "selamat / damai",
        correctAnswer = "selamat / damai",
        audioToSpeak = "平安",
        pictureOptions = listOf(
            PictureOption("u125_s4_p1_q1_o_1", "selamat / damai", "", R.drawable.art_rel_care, true),
            PictureOption("u125_s4_p1_q1_o_2", "sakit kepala", "", R.drawable.art_med_headache, false),
            PictureOption("u125_s4_p1_q1_o_3", "tanda salah", "", R.drawable.art_mod_wrong, false),
            PictureOption("u125_s4_p1_q1_o_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u125_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "穷",
        targetPinyin = "qióng",
        targetTranslation = "miskin",
        correctAnswer = "miskin",
        audioToSpeak = "穷",
        pictureOptions = listOf(
            PictureOption("u125_s4_p1_q2_o_1", "miskin", "", R.drawable.art_mod_wrong, true),
            PictureOption("u125_s4_p1_q2_o_2", "uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u125_s4_p1_q2_o_3", "piala", "", R.drawable.art_trophy_celebration, false),
            PictureOption("u125_s4_p1_q2_o_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),

    Exercise(
        id = "u125_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s4_p1_q3_1", "平安", "píng'ān", "selamat / damai"),
            MatchPairItem("u125_s4_p1_q3_2", "穷", "qióng", "miskin"),
            MatchPairItem("u125_s4_p1_q3_3", "一路平安", "yílùpíng'ān", "selamat di jalan"),
            MatchPairItem("u125_s4_p1_q3_4", "脱贫", "tuōpín", "keluar dari kemiskinan")
        )
    ),

    Exercise(
        id = "u125_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selamat / damai",
        sentenceWithBlank = "平安 (________)",
        targetHanzi = "平安",
        targetPinyin = "píng'ān",
        correctAnswer = "pingan",
        keyboardKeys = listOf("p", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "平安"
    ),

    Exercise(
        id = "u125_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "miskin",
        sentenceWithBlank = "穷 (________)",
        targetHanzi = "穷",
        targetPinyin = "qióng",
        correctAnswer = "qiong",
        keyboardKeys = listOf("q", "i", "o", "n", "g", "a", "e", "u", "b", "d", "h", "j"),
        audioToSpeak = "穷"
    ),

    Exercise(
        id = "u125_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "到达 目的地 后 请 发 条 消息 向 家人 报 平安",
        targetPinyin = "Dàodá mùdìdì hòu qǐng fā tiáo xiāoxi xiàng jiārén bào píng'ān",
        targetTranslation = "Setelah tiba di tempat tujuan, kirimkan pesan untuk mengabarkan selamat kepada keluarga.",
        options = listOf(
            "Setelah tiba di tempat tujuan, kirimkan pesan untuk mengabarkan selamat kepada keluarga.",
            "Setelah selesai berbelanja, simpan struk pembayaran dengan rapi di dalam dompet.",
            "Setelah keluar dari kantor, matikan seluruh layar komputer dan lampu meja.",
            "Setelah menyelesaikan latihan, tinjau kembali catatan kosakata yang masih sulit."
        ),
        correctAnswer = "Setelah tiba di tempat tujuan, kirimkan pesan untuk mengabarkan selamat kepada keluarga.",
        audioToSpeak = "到达目的地后请发条消息向家人报平安。"
    ),

    Exercise(
        id = "u125_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "无论 出身 穷 还是 富 勤奋 努力 都 能 创造 美好 未来",
        targetPinyin = "Wúlùn chūshēn qióng háishi fù qínfèn nǔlì dōu néng chuàngzào měihǎo wèilái",
        targetTranslation = "Tidak peduli berasal dari keluarga miskin atau kaya, kerja keras dapat menciptakan masa depan cerah.",
        options = listOf(
            "Tidak peduli berasal dari keluarga miskin atau kaya, kerja keras dapat menciptakan masa depan cerah.",
            "Tidak peduli cuaca cerah atau mendung, kereta pagi tetap berangkat tepat waktu.",
            "Tidak peduli tugas besar atau kecil, ia selalu menyelesaikannya dengan penuh tanggung jawab.",
            "Tidak peduli di desa atau di kota, semangat gotong royong tetap terjaga erat."
        ),
        correctAnswer = "Tidak peduli berasal dari keluarga miskin atau kaya, kerja keras dapat menciptakan masa depan cerah.",
        audioToSpeak = "无论出身穷还是富勤奋努力都能创造美好未来。"
    ),

    Exercise(
        id = "u125_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "父母 最大 的 心愿 就是 孩子 一生 健康 平安",
        targetPinyin = "Fùmǔ zuìdà de xīnyuàn jiùshì háizi yìshēng jiànkāng píng'ān",
        targetTranslation = "Harapan terbesar orang tua adalah anak selalu sehat dan selamat sepanjang hidup.",
        sentenceWithBlank = "Harapan terbesar orang tua adalah anak selalu sehat dan ________ sepanjang hidup.",
        options = listOf("selamat", "bocor", "miring", "terlewat"),
        correctAnswer = "selamat",
        audioToSpeak = "父母最大的心愿就是孩子一生健康平安。"
    ),

    Exercise(
        id = "u125_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semoga perjalananmu lancar dan selamat sampai di rumah.",
        targetHanzi = "祝 你 一路 平安 顺风 到达",
        targetPinyin = "Zhù nǐ yílù píng'ān shùnfēng dàodá",
        wordChips = listOf("祝:Zhù", "你:nǐ", "一路:yílù", "平安:píng'ān", "顺风:shùnfēng", "到达:dàodá"),
        correctAnswer = "祝,你,一路,平安,顺风,到达",
        illustrationRes = 0,
        audioToSpeak = "祝你一路平安顺风到达。"
    ),

    Exercise(
        id = "u125_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Desa yang dulunya miskin ini kini telah berkembang sangat makmur.",
        targetHanzi = "过去 很 穷 的 村子 变 富裕 了",
        targetPinyin = "Guòqù hěn qióng de cūnzi biàn fùyù le",
        wordChips = listOf("过去:Guòqù", "很:hěn", "穷:qióng", "的:de", "村子:cūnzi", "变:biàn", "富裕:fùyù", "了:le"),
        correctAnswer = "过去,很,穷,的,村子,变,富裕,了",
        audioToSpeak = "过去很穷的村子变富裕了。"
    )
)

val bab125Stage4Part2Exercises = listOf(
    Exercise(
        id = "u125_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "锁",
        targetPinyin = "suǒ",
        targetTranslation = "gembok / mengunci",
        correctAnswer = "gembok / mengunci",
        audioToSpeak = "锁",
        pictureOptions = listOf(
            PictureOption("u125_s4_p2_q1_o_1", "gembok / mengunci", "", R.drawable.art_fam_room, true),
            PictureOption("u125_s4_p2_q1_o_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u125_s4_p2_q1_o_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u125_s4_p2_q1_o_4", "jendela bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u125_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "填",
        targetPinyin = "tián",
        targetTranslation = "mengisi formulir",
        correctAnswer = "mengisi formulir",
        audioToSpeak = "填",
        pictureOptions = listOf(
            PictureOption("u125_s4_p2_q2_o_1", "mengisi formulir", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u125_s4_p2_q2_o_2", "bermain bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u125_s4_p2_q2_o_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u125_s4_p2_q2_o_4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),

    Exercise(
        id = "u125_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s4_p2_q3_1", "锁", "suǒ", "gembok / mengunci"),
            MatchPairItem("u125_s4_p2_q3_2", "填", "tián", "mengisi formulir"),
            MatchPairItem("u125_s4_p2_q3_3", "智能锁", "zhìnéngsuǒ", "kunci pintar"),
            MatchPairItem("u125_s4_p2_q3_4", "表格", "biǎogé", "formulir / tabel")
        )
    ),

    Exercise(
        id = "u125_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gembok / mengunci",
        sentenceWithBlank = "锁 (________)",
        targetHanzi = "锁",
        targetPinyin = "suǒ",
        correctAnswer = "suo",
        keyboardKeys = listOf("s", "u", "o", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "锁"
    ),

    Exercise(
        id = "u125_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengisi formulir",
        sentenceWithBlank = "填 (________)",
        targetHanzi = "填",
        targetPinyin = "tián",
        correctAnswer = "tian",
        keyboardKeys = listOf("t", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "填"
    ),

    Exercise(
        id = "u125_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚上 睡觉 前 记得 检查 大门 和 窗户 是否 锁 好",
        targetPinyin = "Wǎnshang shuìjiào qián jìde jiǎnchá dàmén hé chuānghu shìfǒu suǒ hǎo",
        targetTranslation = "Sebelum tidur malam, ingat periksa apakah pintu utama dan jendela sudah terkunci baik.",
        options = listOf(
            "Sebelum tidur malam, ingat periksa apakah pintu utama dan jendela sudah terkunci baik.",
            "Sebelum makan pagi, ingat minum segelas air putih hangat terlebih dahulu.",
            "Sebelum berangkat wisata, ingat periksa ramalan cuaca kota tujuan Anda.",
            "Sebelum mengirim surat, ingat pastikan alamat penerima sudah tertulis benar."
        ),
        correctAnswer = "Sebelum tidur malam, ingat periksa apakah pintu utama dan jendela sudah terkunci baik.",
        audioToSpeak = "晚上睡觉前记得检查大门和窗户是否锁好。"
    ),

    Exercise(
        id = "u125_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "办理 物业 登记 时 请 先 认真 填 好 这 张 信息表",
        targetPinyin = "Bànlǐ wùyè dēngjì shí qǐng xiān rènzhēn tián hǎo zhè zhāng xìnxībiǎo",
        targetTranslation = "Saat mengurus pendaftaran hunian, harap isi formulir informasi ini dengan teliti lebih dulu.",
        options = listOf(
            "Saat mengurus pendaftaran hunian, harap isi formulir informasi ini dengan teliti lebih dulu.",
            "Saat memasuki ruang pameran, harap titipkan tas berukuran besar di loker depan.",
            "Saat mengikuti rapat daring, harap pastikan koneksi internet dalam kondisi stabil.",
            "Saat berlatih percakapan Mandarin, harap perhatikan ketepatan empat nada dasar."
        ),
        correctAnswer = "Saat mengurus pendaftaran hunian, harap isi formulir informasi ini dengan teliti lebih dulu.",
        audioToSpeak = "办理物业登记时请先认真填好这张信息表。"
    ),

    Exercise(
        id = "u125_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "出门 倒垃圾 时 千万 别 忘了 带 钥匙 以免 被 锁 门外",
        targetPinyin = "Chūmén dàolājī shí qiānwàn bié wàngle dài yàoshi yǐmiǎn bèi suǒ ménwài",
        targetTranslation = "Saat keluar membuang sampah jangan sampai lupa membawa kunci agar tidak terkunci di luar.",
        sentenceWithBlank = "Saat keluar membuang sampah jangan sampai lupa membawa kunci agar tidak ________ di luar.",
        options = listOf("terkunci", "terkirim", "terlewat", "terkemas"),
        correctAnswer = "terkunci",
        audioToSpeak = "出门倒垃圾时千万别忘了带钥匙以免被锁门外。"
    ),

    Exercise(
        id = "u125_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan isi nama lengkap dan nomor telepon Anda di kolom ini.",
        targetHanzi = "请 在 这里 填 好 联系 方式",
        targetPinyin = "Qǐng zài zhèlǐ tián hǎo liánxì fāngshì",
        wordChips = listOf("请:Qǐng", "在:zài", "这里:zhèlǐ", "填:tián", "好:hǎo", "联系:liánxì", "方式:fāngshì"),
        correctAnswer = "请,在,这里,填,好,联系,方式",
        illustrationRes = 0,
        audioToSpeak = "请在这里填好联系方式。"
    ),

    Exercise(
        id = "u125_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rumah baru kami sudah memasang kunci pintu pintar yang sangat aman.",
        targetHanzi = "新家 装 了 安全 的 智能 锁",
        targetPinyin = "Xīnjiā zhuāng le ānquán de zhìnéng suǒ",
        wordChips = listOf("新家:Xīnjiā", "装:zhuāng", "了:le", "安全:ānquán", "的:de", "智能:zhìnéng", "锁:suǒ"),
        correctAnswer = "新家,装,了,安全,的,智能,锁",
        audioToSpeak = "新家装了安全的智能锁。"
    )
)
