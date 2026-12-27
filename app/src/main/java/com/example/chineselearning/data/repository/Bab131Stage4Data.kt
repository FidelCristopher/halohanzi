package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 131 (New HSK 5) — Stage 4: 实力, 舒适, 心理, 压岁钱
val bab131Stage4Part1Exercises = listOf(
    Exercise(
        id = "u131_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实力",
        targetPinyin = "shílì",
        targetTranslation = "kemampuan nyata",
        correctAnswer = "kemampuan nyata",
        audioToSpeak = "实力",
        pictureOptions = listOf(
            PictureOption("u131_s4_p1_q1_o_1", "kemampuan nyata", "", R.drawable.art_eval_trophy, true),
            PictureOption("u131_s4_p1_q1_o_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u131_s4_p1_q1_o_3", "koper", "", R.drawable.art_tour_travel, false),
            PictureOption("u131_s4_p1_q1_o_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u131_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "舒适",
        targetPinyin = "shūshì",
        targetTranslation = "nyaman",
        correctAnswer = "nyaman",
        audioToSpeak = "舒适",
        pictureOptions = listOf(
            PictureOption("u131_s4_p1_q2_o_1", "nyaman", "", R.drawable.art_fam_chair, true),
            PictureOption("u131_s4_p1_q2_o_2", "tanda salah", "", R.drawable.art_mod_wrong, false),
            PictureOption("u131_s4_p1_q2_o_3", "sakit kepala", "", R.drawable.art_med_headache, false),
            PictureOption("u131_s4_p1_q2_o_4", "ujian", "", R.drawable.art_edu_exam_test, false)
        )
    ),

    Exercise(
        id = "u131_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s4_p1_q3_1", "实力", "shílì", "kemampuan nyata"),
            MatchPairItem("u131_s4_p1_q3_2", "舒适", "shūshì", "nyaman"),
            MatchPairItem("u131_s4_p1_q3_3", "证明", "zhèngmíng", "membuktikan"),
            MatchPairItem("u131_s4_p1_q3_4", "环境", "huánjìng", "lingkungan")
        )
    ),

    Exercise(
        id = "u131_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemampuan nyata",
        sentenceWithBlank = "实力 (________)",
        targetHanzi = "实力",
        targetPinyin = "shílì",
        correctAnswer = "shili",
        keyboardKeys = listOf("s", "h", "i", "l", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "实力"
    ),

    Exercise(
        id = "u131_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nyaman",
        sentenceWithBlank = "舒适 (________)",
        targetHanzi = "舒适",
        targetPinyin = "shūshì",
        correctAnswer = "shushi",
        keyboardKeys = listOf("s", "h", "u", "i", "a", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "舒适"
    ),

    Exercise(
        id = "u131_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 凭借 扎实 的 专业 实力 赢得 了 评委 一致 认可",
        targetPinyin = "Tā píngjiè zhāshí de zhuānyè shílì yíngdé le píngwěi yízhì rènkě",
        targetTranslation = "Berkat kemampuan profesional yang kokoh, ia meraih pengakuan bulat dari para juri.",
        options = listOf(
            "Berkat kemampuan profesional yang kokoh, ia meraih pengakuan bulat dari para juri.",
            "Berkat cuaca cerah sepanjang pekan, panen buah jeruk berjalan lebih cepat.",
            "Berkat peta digital yang akurat, kami tiba di lokasi pameran tepat waktu.",
            "Berkat bantuan tetangga sekitar, proses pindahan rumah selesai dalam sehari."
        ),
        correctAnswer = "Berkat kemampuan profesional yang kokoh, ia meraih pengakuan bulat dari para juri.",
        audioToSpeak = "她凭借扎实的专业实力赢得了评委一致认可。"
    ),

    Exercise(
        id = "u131_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "安静 整洁 的 卧室 环境 能 让 人 睡 得 格外 舒适",
        targetPinyin = "Ānjìng zhěngjié de wòshì huánjìng néng ràng rén shuì de géwài shūshì",
        targetTranslation = "Lingkungan kamar tidur yang tenang dan rapi membuat tidur terasa luar biasa nyaman.",
        options = listOf(
            "Lingkungan kamar tidur yang tenang dan rapi membuat tidur terasa luar biasa nyaman.",
            "Jadwal latihan yang teratur dan terukur membuat pelari sanggup menuntaskan maraton.",
            "Bumbu rempah yang segar dan pas membuat sup ayam terasa sangat gurih.",
            "Koneksi internet yang stabil dan cepat membuat rapat daring berjalan lancar."
        ),
        correctAnswer = "Lingkungan kamar tidur yang tenang dan rapi membuat tidur terasa luar biasa nyaman.",
        audioToSpeak = "安静整洁的卧室环境能让人睡得格外舒适。"
    ),

    Exercise(
        id = "u131_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 双 透气 运动鞋 穿 起来 非常 轻便 舒适",
        targetPinyin = "Zhè shuāng tòuqì yùndòngxié chuān qǐlái fēicháng qīngbiàn shūshì",
        targetTranslation = "Sepasang sepatu olahraga yang sejuk ini terasa sangat ringan dan nyaman dipakai.",
        sentenceWithBlank = "Sepasang sepatu olahraga yang sejuk ini terasa sangat ringan dan ________ dipakai.",
        options = listOf("nyaman", "sengit", "mendesak", "ketat"),
        correctAnswer = "nyaman",
        audioToSpeak = "这双透气运动鞋穿起来非常轻便舒适。"
    ),

    Exercise(
        id = "u131_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Terus belajar dan berlatih akan meningkatkan kemampuan nyata kita.",
        targetHanzi = "持续 积累 能 提升 个人 实力",
        targetPinyin = "Chíxù jīlěi néng tíshēng gèrén shílì",
        wordChips = listOf("持续:Chíxù", "积累:jīlěi", "能:néng", "提升:tíshēng", "个人:gèrén", "实力:shílì"),
        correctAnswer = "持续,积累,能,提升,个人,实力",
        illustrationRes = 0,
        audioToSpeak = "持续积累能提升个人实力。"
    ),

    Exercise(
        id = "u131_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Udara musim gugur di kota ini tidak panas dan tidak dingin, sangat nyaman.",
        targetHanzi = "这里 秋天 的 气候 非常 舒适",
        targetPinyin = "Zhèlǐ qiūtiān de qìhòu fēicháng shūshì",
        wordChips = listOf("这里:Zhèlǐ", "秋天:qiūtiān", "的:de", "气候:qìhòu", "非常:fēicháng", "舒适:shūshì"),
        correctAnswer = "这里,秋天,的,气候,非常,舒适",
        audioToSpeak = "这里秋天的气候非常舒适。"
    )
)

val bab131Stage4Part2Exercises = listOf(
    Exercise(
        id = "u131_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "心理",
        targetPinyin = "xīnlǐ",
        targetTranslation = "psikologi / batin",
        correctAnswer = "psikologi / batin",
        audioToSpeak = "心理",
        pictureOptions = listOf(
            PictureOption("u131_s4_p2_q1_o_1", "psikologi / batin", "", R.drawable.art_edu_study, true),
            PictureOption("u131_s4_p2_q1_o_2", "belanja", "", R.drawable.art_shop_mall, false),
            PictureOption("u131_s4_p2_q1_o_3", "restoran", "", R.drawable.art_food_restaurant, false),
            PictureOption("u131_s4_p2_q1_o_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u131_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "压岁钱",
        targetPinyin = "yāsuìqián",
        targetTranslation = "angpao Imlek",
        correctAnswer = "angpao Imlek",
        audioToSpeak = "压岁钱",
        pictureOptions = listOf(
            PictureOption("u131_s4_p2_q2_o_1", "angpao Imlek", "", R.drawable.art_yuan_currency, true),
            PictureOption("u131_s4_p2_q2_o_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u131_s4_p2_q2_o_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u131_s4_p2_q2_o_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u131_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s4_p2_q3_1", "心理", "xīnlǐ", "psikologi / batin"),
            MatchPairItem("u131_s4_p2_q3_2", "压岁钱", "yāsuìqián", "angpao Imlek"),
            MatchPairItem("u131_s4_p2_q3_3", "素质", "sùzhì", "ketahanan mental"),
            MatchPairItem("u131_s4_p2_q3_4", "祝福", "zhùfú", "doa restu")
        )
    ),

    Exercise(
        id = "u131_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "psikologi / batin",
        sentenceWithBlank = "心理 (________)",
        targetHanzi = "心理",
        targetPinyin = "xīnlǐ",
        correctAnswer = "xinli",
        keyboardKeys = listOf("x", "i", "n", "l", "a", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "心理"
    ),

    Exercise(
        id = "u131_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "angpao Imlek",
        sentenceWithBlank = "压岁钱 (________)",
        targetHanzi = "压岁钱",
        targetPinyin = "yāsuìqián",
        correctAnswer = "yasuiqian",
        keyboardKeys = listOf("y", "a", "s", "u", "i", "q", "n", "e", "o", "b", "d", "g"),
        audioToSpeak = "压岁钱"
    ),

    Exercise(
        id = "u131_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 设立 了 心理 咨询室 帮助 学生 缓解 考前 压力",
        targetPinyin = "Xuéxiào shèlì le xīnlǐ zīxúnshì bāngzhù xuésheng huǎnjiě kǎoqián yālì",
        targetTranslation = "Sekolah menyediakan ruang konseling psikologi untuk membantu siswa meredakan stres ujian.",
        options = listOf(
            "Sekolah menyediakan ruang konseling psikologi untuk membantu siswa meredakan stres ujian.",
            "Perpustakaan menyediakan ruang diskusi kelompok untuk membantu mahasiswa mengerjakan proyek.",
            "Rumah sakit menyediakan klinik gizi untuk membantu pasien mengatur pola makan.",
            "Komunitas menyediakan lapangan terbuka untuk membantu warga rutin berolahraga."
        ),
        correctAnswer = "Sekolah menyediakan ruang konseling psikologi untuk membantu siswa meredakan stres ujian.",
        audioToSpeak = "学校设立了心理咨询室帮助学生缓解考前压力。"
    ),

    Exercise(
        id = "u131_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春节 拜年 时 长辈 给 孩子 压岁钱 寄托 着 美好 祝福",
        targetPinyin = "Chūnjié bàinián shí zhǎngbèi gěi háizi yāsuìqián jìtuō zhe měihǎo zhùfú",
        targetTranslation = "Saat bersilaturahmi Imlek, orang tua memberi angpao kepada anak-anak sebagai wujud doa baik.",
        options = listOf(
            "Saat bersilaturahmi Imlek, orang tua memberi angpao kepada anak-anak sebagai wujud doa baik.",
            "Saat merayakan kelulusan, teman-teman saling bertukar foto kenangan di halaman kampus.",
            "Saat menyambut tamu dari jauh, tuan rumah menyeduhkan teh tradisional terbaik.",
            "Saat membuka pameran buku, penulis membagikan tanda tangan di stan utama."
        ),
        correctAnswer = "Saat bersilaturahmi Imlek, orang tua memberi angpao kepada anak-anak sebagai wujud doa baik.",
        audioToSpeak = "春节拜年时长辈给孩子压岁钱寄托着美好祝福。"
    ),

    Exercise(
        id = "u131_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "运动员 除了 体能 之外 还 需要 过硬 的 心理 素质",
        targetPinyin = "Yùndòngyuán chúle tǐnéng zhīwài hái xūyào guòyìng de xīnlǐ sùzhì",
        targetTranslation = "Selain fisik, atlet juga memerlukan ketahanan mental psikologis yang tangguh.",
        sentenceWithBlank = "Selain fisik, atlet juga memerlukan ketahanan mental ________ yang tangguh.",
        options = listOf("psikologis", "angpao", "mendesak", "terbuka"),
        correctAnswer = "psikologis",
        audioToSpeak = "运动员除了体能之外还需要过硬的心理素质。"
    ),

    Exercise(
        id = "u131_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik menabung uang angpao Imleknya untuk membeli buku bacaan baru.",
        targetHanzi = "弟弟 把 压岁钱 存 起来 买 书",
        targetPinyin = "Dìdi bǎ yāsuìqián cún qǐlái mǎi shū",
        wordChips = listOf("弟弟:Dìdi", "把:bǎ", "压岁钱:yāsuìqián", "存:cún", "起来:qǐlái", "买:mǎi", "书:shū"),
        correctAnswer = "弟弟,把,压岁钱,存,起来,买,书",
        illustrationRes = 0,
        audioToSpeak = "弟弟把压岁钱存起来买书。"
    ),

    Exercise(
        id = "u131_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjaga kesehatan psikologis sama pentingnya dengan menjaga kesehatan tubuh.",
        targetHanzi = "心理 健康 和 身体 一样 重要",
        targetPinyin = "Xīnlǐ jiànkāng hé shēntǐ yíyàng zhòngyào",
        wordChips = listOf("心理:Xīnlǐ", "健康:jiànkāng", "和:hé", "身体:shēntǐ", "一样:yíyàng", "重要:zhòngyào"),
        correctAnswer = "心理,健康,和,身体,一样,重要",
        audioToSpeak = "心理健康和身体一样重要。"
    )
)
