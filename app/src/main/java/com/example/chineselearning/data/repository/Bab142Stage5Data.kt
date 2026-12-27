package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 142 (New HSK 5) — Stage 5: 犹豫, 撞, 自从, 自由
val bab142Stage5Part1Exercises = listOf(
    Exercise(
        id = "u142_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "犹豫",
        targetPinyin = "yóuyù",
        targetTranslation = "ragu-ragu / bimbang",
        correctAnswer = "ragu-ragu / bimbang",
        audioToSpeak = "犹豫",
        pictureOptions = listOf(
            PictureOption("u142_s5_p1_q1_o_1", "ragu-ragu / bimbang", "", R.drawable.art_log_question, true),
            PictureOption("u142_s5_p1_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u142_s5_p1_q1_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u142_s5_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u142_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "撞",
        targetPinyin = "zhuàng",
        targetTranslation = "menabrak / terbentur",
        correctAnswer = "menabrak / terbentur",
        audioToSpeak = "撞",
        pictureOptions = listOf(
            PictureOption("u142_s5_p1_q2_o_1", "menabrak / terbentur", "", R.drawable.art_mod_wrong, true),
            PictureOption("u142_s5_p1_q2_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u142_s5_p1_q2_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u142_s5_p1_q2_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u142_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s5_p1_q3_1", "犹豫", "yóuyù", "ragu-ragu"),
            MatchPairItem("u142_s5_p1_q3_2", "撞", "zhuàng", "menabrak"),
            MatchPairItem("u142_s5_p1_q3_3", "决定", "juédìng", "keputusan"),
            MatchPairItem("u142_s5_p1_q3_4", "小心", "xiǎoxīn", "hati-hati")
        )
    ),

    Exercise(
        id = "u142_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ragu-ragu / bimbang",
        sentenceWithBlank = "犹豫 (________)",
        targetHanzi = "犹豫",
        targetPinyin = "yóuyù",
        correctAnswer = "youyu",
        keyboardKeys = listOf("y", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "犹豫"
    ),

    Exercise(
        id = "u142_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menabrak / terbentur",
        sentenceWithBlank = "撞 (________)",
        targetHanzi = "撞",
        targetPinyin = "zhuàng",
        correctAnswer = "zhuang",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "g", "e", "i", "o", "b", "d", "j"),
        audioToSpeak = "撞"
    ),

    Exercise(
        id = "u142_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听说 社区 招募 环保 志愿者 她 毫不 犹豫 地 报 了 名",
        targetPinyin = "Tīngshuō shèqū zhāomù huánbǎo zhìyuànzhě tā háobù yóuyù de bào le míng",
        targetTranslation = "Mendengar komunitas merekrut relawan lingkungan, ia mendaftar tanpa ragu-ragu sedikit pun.",
        options = listOf(
            "Mendengar komunitas merekrut relawan lingkungan, ia mendaftar tanpa ragu-ragu sedikit pun.",
            "Melihat cuaca pagi sangat cerah, kami memutuskan sarapan di halaman belakang rumah.",
            "Membaca jadwal kereta di papan informasi, kami segera menuju peron nomor dua.",
            "Mencium aroma roti panggang hangat, adik langsung tersenyum gembira di ruang makan."
        ),
        correctAnswer = "Mendengar komunitas merekrut relawan lingkungan, ia mendaftar tanpa ragu-ragu sedikit pun.",
        audioToSpeak = "听说社区招募环保志愿者她毫不犹豫地报了名。"
    ),

    Exercise(
        id = "u142_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "走路 别 低头 看 手机 小心 撞 到 前面 的 路灯 柱子",
        targetPinyin = "Zǒulù bié dītóu kàn shǒujī xiǎoxīn zhuàng dào qiánmiàn de lùdēng zhùzi",
        targetTranslation = "Jangan menunduk melihat ponsel saat berjalan, hati-hati menabrak tiang lampu di depan.",
        options = listOf(
            "Jangan menunduk melihat ponsel saat berjalan, hati-hati menabrak tiang lampu di depan.",
            "Jangan lupa membawa payung lipat saat keluar rumah karena sore nanti mendung.",
            "Jangan membuang baterai bekas ke tempat sampah biasa karena berbahaya bagi tanah.",
            "Jangan tidur terlalu larut malam agar besok pagi bisa bangun dengan badan segar."
        ),
        correctAnswer = "Jangan menunduk melihat ponsel saat berjalan, hati-hati menabrak tiang lampu di depan.",
        audioToSpeak = "走路别低头看手机小心撞到前面的路灯柱子。"
    ),

    Exercise(
        id = "u142_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "面对 保护 生态 这 件 好事 我们 不应该 有 任何 犹豫",
        targetPinyin = "Miànduì bǎohù shēngtài zhè jiàn hǎoshì wǒmen bùyīnggāi yǒu rènhé yóuyù",
        targetTranslation = "Menghadapi hal baik seperti menjaga ekologi, kita tidak seharusnya memiliki keraguan apa pun.",
        sentenceWithBlank = "Menghadapi hal baik seperti menjaga ekologi, kita tidak seharusnya memiliki ________ apa pun.",
        options = listOf("keraguan", "kebebasan", "fungsi", "hakikat"),
        correctAnswer = "keraguan",
        audioToSpeak = "面对保护生态这件好事我们不应该有任何犹豫。"
    ),

    Exercise(
        id = "u142_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia tidak sengaja terbentur sudut meja saat buru-buru berdiri.",
        targetHanzi = "他 刚才 不小心 撞 到 了 桌角",
        targetPinyin = "Tā gāngcái bùxiǎoxīn zhuàng dào le zhuōjiǎo",
        wordChips = listOf("他:Tā", "刚才:gāngcái", "不小心:bùxiǎoxīn", "撞:zhuàng", "到:dào", "了:le", "桌角:zhuōjiǎo"),
        correctAnswer = "他,刚才,不小心,撞,到,了,桌角",
        illustrationRes = 0,
        audioToSpeak = "他刚才不小心撞到了桌角。"
    ),

    Exercise(
        id = "u142_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika ingin ikut menanam pohon, daftarlah sekarang tanpa ragu.",
        targetHanzi = "想 参加 植树 活动 就 别 犹豫 了",
        targetPinyin = "Xiǎng cānjiā zhíshù huódòng jiù bié yóuyù le",
        wordChips = listOf("想:Xiǎng", "参加:cānjiā", "植树:zhíshù", "活动:huódòng", "就:jiù", "别:bié", "犹豫:yóuyù", "了:le"),
        correctAnswer = "想,参加,植树,活动,就,别,犹豫,了",
        audioToSpeak = "想参加植树活动就别犹豫了。"
    )
)

val bab142Stage5Part2Exercises = listOf(
    Exercise(
        id = "u142_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自从",
        targetPinyin = "zìcóng",
        targetTranslation = "sejak / semenjak",
        correctAnswer = "sejak / semenjak",
        audioToSpeak = "自从",
        pictureOptions = listOf(
            PictureOption("u142_s5_p2_q1_o_1", "sejak / semenjak", "", R.drawable.art_cal_today, true),
            PictureOption("u142_s5_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u142_s5_p2_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u142_s5_p2_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u142_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自由",
        targetPinyin = "zìyóu",
        targetTranslation = "bebas / kebebasan",
        correctAnswer = "bebas / kebebasan",
        audioToSpeak = "自由",
        pictureOptions = listOf(
            PictureOption("u142_s5_p2_q2_o_1", "bebas / kebebasan", "", R.drawable.art_nature_bird, true),
            PictureOption("u142_s5_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u142_s5_p2_q2_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u142_s5_p2_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u142_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u142_s5_p2_q3_1", "自从", "zìcóng", "sejak / semenjak"),
            MatchPairItem("u142_s5_p2_q3_2", "自由", "zìyóu", "bebas"),
            MatchPairItem("u142_s5_p2_q3_3", "飞翔", "fēixiáng", "terbang melayang"),
            MatchPairItem("u142_s5_p2_q3_4", "骑车", "qíchē", "bersepeda")
        )
    ),

    Exercise(
        id = "u142_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sejak / semenjak",
        sentenceWithBlank = "自从 (________)",
        targetHanzi = "自从",
        targetPinyin = "zìcóng",
        correctAnswer = "zicong",
        keyboardKeys = listOf("z", "i", "c", "o", "n", "g", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "自从"
    ),

    Exercise(
        id = "u142_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bebas / kebebasan",
        sentenceWithBlank = "自由 (________)",
        targetHanzi = "自由",
        targetPinyin = "zìyóu",
        correctAnswer = "ziyou",
        keyboardKeys = listOf("z", "i", "y", "o", "u", "a", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "自由"
    ),

    Exercise(
        id = "u142_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "自从 改 骑 自行车 上班 后 我 的 身体 素质 提高 了 许多",
        targetPinyin = "Zìcóng gǎi qí zìxíngchē shàngbān hòu wǒ de shēntǐ sùzhì tígāo le xǔduō",
        targetTranslation = "Sejak beralih bersepeda ke kantor, kebugaran tubuh saya meningkat sangat pesat.",
        options = listOf(
            "Sejak beralih bersepeda ke kantor, kebugaran tubuh saya meningkat sangat pesat.",
            "Sebelum berangkat berwisata, kami menyiapkan peta rute dan kamera di dalam tas.",
            "Ketika musim hujan tiba, petani desa mulai menanam bibit padi di sawah.",
            "Setelah menyelesaikan ujian akhir, para mahasiswa merayakan kelulusan di aula."
        ),
        correctAnswer = "Sejak beralih bersepeda ke kantor, kebugaran tubuh saya meningkat sangat pesat.",
        audioToSpeak = "自从改骑自行车上班后我的身体素质提高了许多。"
    ),

    Exercise(
        id = "u142_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "成群 的 水鸟 在 洁净 的 湿地 上空 自由 自在 地 飞翔",
        targetPinyin = "Chéngqún de shuǐniǎo zài jiéjìng de shīdì shàngkōng zìyóu zìzài de fēixiáng",
        targetTranslation = "Kawanan burung air terbang melayang dengan bebas di atas lahan basah yang bersih.",
        options = listOf(
            "Kawanan burung air terbang melayang dengan bebas di atas lahan basah yang bersih.",
            "Rombongan pelajar berjalan tertib memasuki ruang pamer museum sejarah pagi ini.",
            "Karyawan kantor berbincang akrab sambil menikmati makan siang di kantin bersama.",
            "Penjual buah menata jeruk dan apel segar dengan rapi di depan kios pasar."
        ),
        correctAnswer = "Kawanan burung air terbang melayang dengan bebas di atas lahan basah yang bersih.",
        audioToSpeak = "成群的水鸟在洁净的湿地上空自由自在地飞翔。"
    ),

    Exercise(
        id = "u142_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "自从 小区 实行 垃圾 分类 以来 环境 变得 越来越 整洁",
        targetPinyin = "Zìcóng xiǎoqū shíxíng lājī fēnlèi yǐlái huánjìng biànde yuèláiyuè zhěngjié",
        targetTranslation = "Sejak kompleks menerapkan pemilahan sampah, lingkungan menjadi semakin rapi dan bersih.",
        sentenceWithBlank = "________ kompleks menerapkan pemilahan sampah, lingkungan menjadi semakin rapi dan bersih.",
        options = listOf("Sejak", "Masing-masing", "Unik", "Cakap"),
        correctAnswer = "Sejak",
        audioToSpeak = "自从小区实行垃圾分类以来环境变得越来越整洁。"
    ),

    Exercise(
        id = "u142_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ikan-ikan kecil berenang dengan bebas di dalam sungai yang jernih.",
        targetHanzi = "小鱼 在 清澈 的 河水 里 自由 游动",
        targetPinyin = "Xiǎoyú zài qīngchè de héshuǐ lǐ zìyóu yóudòng",
        wordChips = listOf("小鱼:Xiǎoyú", "在:zài", "清澈:qīngchè", "的:de", "河水:héshuǐ", "里:lǐ", "自由:zìyóu", "游动:yóudòng"),
        correctAnswer = "小鱼,在,清澈,的,河水,里,自由,游动",
        illustrationRes = 0,
        audioToSpeak = "小鱼在清澈的河水里自由游动。"
    ),

    Exercise(
        id = "u142_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sejak menanam bunga di balkon, suasana rumah terasa lebih asri.",
        targetHanzi = "自从 阳台 种 花 后 家里 更 温馨 了",
        targetPinyin = "Zìcóng yángtái zhòng huā hòu jiālǐ gèng wēnxīn le",
        wordChips = listOf("自从:Zìcóng", "阳台:yángtái", "种:zhòng", "花:huā", "后:hòu", "家里:jiālǐ", "更:gèng", "温馨:wēnxīn", "了:le"),
        correctAnswer = "自从,阳台,种,花,后,家里,更,温馨,了",
        audioToSpeak = "自从阳台种花后家里更温馨了。"
    )
)
