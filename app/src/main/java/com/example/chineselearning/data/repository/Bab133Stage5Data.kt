package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 133 (New HSK 5) — Stage 5: 围巾, 意外, 有害, 预防
val bab133Stage5Part1Exercises = listOf(
    Exercise(
        id = "u133_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "围巾",
        targetPinyin = "wéijīn",
        targetTranslation = "syal / selendang",
        correctAnswer = "syal / selendang",
        audioToSpeak = "围巾",
        pictureOptions = listOf(
            PictureOption("u133_s5_p1_q1_o_1", "syal / selendang", "", R.drawable.art_cloth_coat, true),
            PictureOption("u133_s5_p1_q1_o_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u133_s5_p1_q1_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u133_s5_p1_q1_o_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u133_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "意外",
        targetPinyin = "yìwài",
        targetTranslation = "tak terduga / kecelakaan",
        correctAnswer = "tak terduga / kecelakaan",
        audioToSpeak = "意外",
        pictureOptions = listOf(
            PictureOption("u133_s5_p1_q2_o_1", "tak terduga / kecelakaan", "", R.drawable.art_log_question, true),
            PictureOption("u133_s5_p1_q2_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u133_s5_p1_q2_o_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u133_s5_p1_q2_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u133_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s5_p1_q3_1", "围巾", "wéijīn", "syal / selendang"),
            MatchPairItem("u133_s5_p1_q3_2", "意外", "yìwài", "tak terduga"),
            MatchPairItem("u133_s5_p1_q3_3", "保暖", "bǎonuǎn", "menjaga hangat"),
            MatchPairItem("u133_s5_p1_q3_4", "惊喜", "jīngxǐ", "kejutan")
        )
    ),

    Exercise(
        id = "u133_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "syal / selendang",
        sentenceWithBlank = "围巾 (________)",
        targetHanzi = "围巾",
        targetPinyin = "wéijīn",
        correctAnswer = "weijin",
        keyboardKeys = listOf("w", "e", "i", "j", "n", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "围巾"
    ),

    Exercise(
        id = "u133_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tak terduga / kecelakaan",
        sentenceWithBlank = "意外 (________)",
        targetHanzi = "意外",
        targetPinyin = "yìwài",
        correctAnswer = "yiwai",
        keyboardKeys = listOf("y", "i", "w", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "意外"
    ),

    Exercise(
        id = "u133_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 刮 大风 记着 戴 上 围巾 免得 脖子 受凉 感冒",
        targetPinyin = "Wàimiàn guā dàfēng jìzhe dài shàng wéijīn miǎnde bózi shòuliáng gǎnmào",
        targetTranslation = "Di luar angin kencang, ingat pakai syal agar leher tidak kedinginan dan masuk angin.",
        options = listOf(
            "Di luar angin kencang, ingat pakai syal agar leher tidak kedinginan dan masuk angin.",
            "Di luar matahari terik, ingat bawa botol air minum agar tidak kehausan di jalan.",
            "Di ruang tamu sangat rapi, ibu baru saja menata bunga segar di atas meja.",
            "Di dapur tercium aroma harum, ayah sedang memanggang roti untuk sarapan pagi."
        ),
        correctAnswer = "Di luar angin kencang, ingat pakai syal agar leher tidak kedinginan dan masuk angin.",
        audioToSpeak = "外面刮大风记着戴上围巾免得脖子受凉感冒。"
    ),

    Exercise(
        id = "u133_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "平时 掌握 一些 急救 常识 遇到 意外 时 才 不会 慌张",
        targetPinyin = "Píngshí zhǎngwò yìxiē jíjiù chángshí yùdào yìwài shí cái búhuì huāngzhāng",
        targetTranslation = "Biasakan menguasai sedikit pengetahuan P3K agar tidak panik saat menghadapi kejadian tak terduga.",
        options = listOf(
            "Biasakan menguasai sedikit pengetahuan P3K agar tidak panik saat menghadapi kejadian tak terduga.",
            "Biasakan tidur tepat waktu setiap malam agar bangun pagi dengan tubuh lebih bugar.",
            "Biasakan mencatat daftar belanja sebelum ke pasar agar tidak ada barang yang lupa.",
            "Biasakan menyapa tetangga dengan ramah agar lingkungan sekitar terasa semakin akrab."
        ),
        correctAnswer = "Biasakan menguasai sedikit pengetahuan P3K agar tidak panik saat menghadapi kejadian tak terduga.",
        audioToSpeak = "平时掌握一些急救常识遇到意外时才不会慌张。"
    ),

    Exercise(
        id = "u133_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "冬天 出门 围 一 条 柔软 的 围巾 既 保暖 又 好看",
        targetPinyin = "Dōngtiān chūmén wéi yì tiáo róuruǎn de wéijīn jì bǎonuǎn yòu hǎokàn",
        targetTranslation = "Saat keluar rumah di musim dingin, melilitkan syal yang lembut terasa hangat sekaligus rapi.",
        sentenceWithBlank = "Saat keluar rumah di musim dingin, melilitkan ________ yang lembut terasa hangat sekaligus rapi.",
        options = listOf("syal", "ambulans", "asuransi", "luka"),
        correctAnswer = "syal",
        audioToSpeak = "冬天出门围一条柔软的围巾既保暖又好看。"
    ),

    Exercise(
        id = "u133_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia merajut sendiri syal hangat ini sebagai hadiah ulang tahun ibunya.",
        targetHanzi = "她 亲手 织 了 这 条 暖和 的 围巾",
        targetPinyin = "Tā qīnshǒu zhī le zhè tiáo nuǎnhuo de wéijīn",
        wordChips = listOf("她:Tā", "亲手:qīnshǒu", "织:zhī", "了:le", "这:zhè", "条:tiáo", "暖和:nuǎnhuo", "的:de", "围巾:wéijīn"),
        correctAnswer = "她,亲手,织,了,这,条,暖和,的,围巾",
        illustrationRes = 0,
        audioToSpeak = "她亲手织了这条暖和的围巾。"
    ),

    Exercise(
        id = "u133_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus selalu waspada agar terhindar dari kecelakaan tak terduga.",
        targetHanzi = "时刻 保持 警惕 才能 避免 发生 意外",
        targetPinyin = "Shíkè bǎochí jǐngtì cáinéng bìmiǎn fāshēng yìwài",
        wordChips = listOf("时刻:Shíkè", "保持:bǎochí", "警惕:jǐngtì", "才能:cáinéng", "避免:bìmiǎn", "发生:fāshēng", "意外:yìwài"),
        correctAnswer = "时刻,保持,警惕,才能,避免,发生,意外",
        audioToSpeak = "时刻保持警惕才能避免发生意外。"
    )
)

val bab133Stage5Part2Exercises = listOf(
    Exercise(
        id = "u133_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有害",
        targetPinyin = "yǒuhài",
        targetTranslation = "berbahaya / merugikan",
        correctAnswer = "berbahaya / merugikan",
        audioToSpeak = "有害",
        pictureOptions = listOf(
            PictureOption("u133_s5_p2_q1_o_1", "berbahaya / merugikan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u133_s5_p2_q1_o_2", "sehat", "", R.drawable.art_med_healthy, false),
            PictureOption("u133_s5_p2_q1_o_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u133_s5_p2_q1_o_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u133_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "预防",
        targetPinyin = "yùfáng",
        targetTranslation = "pencegahan / mencegah",
        correctAnswer = "pencegahan / mencegah",
        audioToSpeak = "预防",
        pictureOptions = listOf(
            PictureOption("u133_s5_p2_q2_o_1", "pencegahan / mencegah", "", R.drawable.art_med_healthy, true),
            PictureOption("u133_s5_p2_q2_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u133_s5_p2_q2_o_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u133_s5_p2_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u133_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s5_p2_q3_1", "有害", "yǒuhài", "berbahaya"),
            MatchPairItem("u133_s5_p2_q3_2", "预防", "yùfáng", "mencegah"),
            MatchPairItem("u133_s5_p2_q3_3", "垃圾", "lājī", "sampah"),
            MatchPairItem("u133_s5_p2_q3_4", "疾病", "jíbìng", "penyakit")
        )
    ),

    Exercise(
        id = "u133_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbahaya / merugikan",
        sentenceWithBlank = "有害 (________)",
        targetHanzi = "有害",
        targetPinyin = "yǒuhài",
        correctAnswer = "youhai",
        keyboardKeys = listOf("y", "o", "u", "h", "a", "i", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "有害"
    ),

    Exercise(
        id = "u133_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pencegahan / mencegah",
        sentenceWithBlank = "预防 (________)",
        targetHanzi = "预防",
        targetPinyin = "yùfáng",
        correctAnswer = "yufang",
        keyboardKeys = listOf("y", "u", "f", "a", "n", "g", "e", "i", "o", "b", "d", "h"),
        audioToSpeak = "预防"
    ),

    Exercise(
        id = "u133_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "废旧 电池 属于 有害 垃圾 不能 随便 扔 进 普通 垃圾桶",
        targetPinyin = "Fèijiù diànchí shǔyú yǒuhài lājī bùnéng suíbiàn rēng jìn pǔtōng lājītǒng",
        targetTranslation = "Baterai bekas termasuk sampah berbahaya, tidak boleh dibuang sembarangan ke tempat sampah biasa.",
        options = listOf(
            "Baterai bekas termasuk sampah berbahaya, tidak boleh dibuang sembarangan ke tempat sampah biasa.",
            "Sayuran hijau termasuk makanan bergizi yang sangat baik dikonsumsi setiap hari.",
            "Sepeda lipat termasuk kendaraan praktis yang mudah dibawa saat naik kereta komuter.",
            "Kamus saku termasuk buku referensi yang sangat membantu bagi pelajar bahasa asing."
        ),
        correctAnswer = "Baterai bekas termasuk sampah berbahaya, tidak boleh dibuang sembarangan ke tempat sampah biasa.",
        audioToSpeak = "废旧电池属于有害垃圾不能随便扔进普通垃圾桶。"
    ),

    Exercise(
        id = "u133_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坚持 锻炼 和 均衡 饮食 能 有效 预防 多种 慢性 疾病",
        targetPinyin = "Jiānchí duànliàn hé jūnhéng yǐnshí néng yǒuxiào yùfáng duōzhǒng mànxìng jíbìng",
        targetTranslation = "Rutin berolahraga dan pola makan seimbang dapat efektif mencegah berbagai penyakit kronis.",
        options = listOf(
            "Rutin berolahraga dan pola makan seimbang dapat efektif mencegah berbagai penyakit kronis.",
            "Rajin membaca koran pagi dapat memperluas pengetahuan kita tentang berita dunia.",
            "Menyiram tanaman secara teratur membuat taman kecil di depan rumah selalu hijau.",
            "Menyimpan dokumen penting di map khusus memudahkan kita saat mencarinya kembali."
        ),
        correctAnswer = "Rutin berolahraga dan pola makan seimbang dapat efektif mencegah berbagai penyakit kronis.",
        audioToSpeak = "坚持锻炼和均衡饮食能有效预防多种慢性疾病。"
    ),

    Exercise(
        id = "u133_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "医生 提醒 换季 时 要 注意 保暖 提前 预防 感冒",
        targetPinyin = "Yīshēng tíxǐng huànjì shí yào zhùyì bǎonuǎn tíqián yùfáng gǎnmào",
        targetTranslation = "Dokter mengingatkan agar menjaga kehangatan saat pergantian musim untuk mencegah flu sejak dini.",
        sentenceWithBlank = "Dokter mengingatkan agar menjaga kehangatan saat pergantian musim untuk ________ flu sejak dini.",
        options = listOf("mencegah", "melukai", "menyelamatkan", "menabrak"),
        correctAnswer = "mencegah",
        audioToSpeak = "医生提醒换季时要注意保暖提前预防感冒。"
    ),

    Exercise(
        id = "u133_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Makanan yang sudah kedaluwarsa berbahaya bagi kesehatan tubuh.",
        targetHanzi = "过期 食品 对 身体 健康 十分 有害",
        targetPinyin = "Guòqī shípǐn duì shēntǐ jiànkāng shífēn yǒuhài",
        wordChips = listOf("过期:Guòqī", "食品:shípǐn", "对:duì", "身体:shēntǐ", "健康:jiànkāng", "十分:shífēn", "有害:yǒuhài"),
        correctAnswer = "过期,食品,对,身体,健康,十分,有害",
        illustrationRes = 0,
        audioToSpeak = "过期食品对身体健康十分有害。"
    ),

    Exercise(
        id = "u133_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pencegahan selalu jauh lebih baik daripada pengobatan.",
        targetHanzi = "预防 疾病 永远 比 治疗 更 重要",
        targetPinyin = "Yùfáng jíbìng yǒngyuǎn bǐ zhìliáo gèng zhòngyào",
        wordChips = listOf("预防:Yùfáng", "疾病:jíbìng", "永远:yǒngyuǎn", "比:bǐ", "治疗:zhìliáo", "更:gèng", "重要:zhòngyào"),
        correctAnswer = "预防,疾病,永远,比,治疗,更,重要",
        audioToSpeak = "预防疾病永远比治疗更重要。"
    )
)
