package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 120 (New HSK 5) — Stage 2: 打破, 打听, 服装, 滚
val bab120Stage2Part1Exercises = listOf(
    Exercise(
        id = "u120_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打破",
        targetPinyin = "dǎpò",
        targetTranslation = "memecahkan / mendobrak",
        correctAnswer = "memecahkan / mendobrak",
        audioToSpeak = "打破",
        pictureOptions = listOf(
            PictureOption("u120_s2_p1_q1_o_1", "memecahkan / mendobrak", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u120_s2_p1_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u120_s2_p1_q1_o_3", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u120_s2_p1_q1_o_4", "minum", "", R.drawable.art_action_drink, false)
        )
    ),

    Exercise(
        id = "u120_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打听",
        targetPinyin = "dǎting",
        targetTranslation = "mencari tahu",
        correctAnswer = "mencari tahu",
        audioToSpeak = "打听",
        pictureOptions = listOf(
            PictureOption("u120_s2_p1_q2_o_1", "mencari tahu", "", R.drawable.art_log_question, true),
            PictureOption("u120_s2_p1_q2_o_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u120_s2_p1_q2_o_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u120_s2_p1_q2_o_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u120_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s2_p1_q3_1", "打破", "dǎpò", "memecahkan rekor"),
            MatchPairItem("u120_s2_p1_q3_2", "打听", "dǎting", "mencari tahu"),
            MatchPairItem("u120_s2_p1_q3_3", "纪录", "jìlù", "rekor"),
            MatchPairItem("u120_s2_p1_q3_4", "消息", "xiāoxi", "kabar / berita")
        )
    ),

    Exercise(
        id = "u120_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memecahkan / mendobrak",
        sentenceWithBlank = "打破 (________)",
        targetHanzi = "打破",
        targetPinyin = "dǎpò",
        correctAnswer = "dapo",
        keyboardKeys = listOf("d", "a", "p", "o", "e", "i", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "打破"
    ),

    Exercise(
        id = "u120_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencari tahu",
        sentenceWithBlank = "打听 (________)",
        targetHanzi = "打听",
        targetPinyin = "dǎting",
        correctAnswer = "dating",
        keyboardKeys = listOf("d", "a", "t", "i", "n", "g", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "打听"
    ),

    Exercise(
        id = "u120_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 位 年轻 选手 在 决赛 中 打破 了 全国 纪录",
        targetPinyin = "Zhè wèi niánqīng xuǎnshǒu zài juésài zhōng dǎpò le quánguó jìlù",
        targetTranslation = "Atlet muda ini memecahkan rekor nasional dalam babak final.",
        options = listOf(
            "Atlet muda ini memecahkan rekor nasional dalam babak final.",
            "Pelatih baru ini menyusun jadwal latihan fisik untuk tim nasional.",
            "Penonton stadion ini bersorak gembira menyambut upacara pembukaan.",
            "Panitia lomba ini membagikan medali kepada seluruh pemenang."
        ),
        correctAnswer = "Atlet muda ini memecahkan rekor nasional dalam babak final.",
        audioToSpeak = "这位年轻选手在决赛中打破了全国纪录。"
    ),

    Exercise(
        id = "u120_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 向 附近 邻居 打听 了 这 家 裁缝店 的 地址",
        targetPinyin = "Wǒ xiàng fùjìn línjū dǎting le zhè jiā cáiféngdiàn de dìzhǐ",
        targetTranslation = "Saya mencari tahu alamat toko penjahit ini kepada tetangga sekitar.",
        options = listOf(
            "Saya mencari tahu alamat toko penjahit ini kepada tetangga sekitar.",
            "Saya memesan dua potong kemeja katun baru di toko pakaian online.",
            "Saya mengembalikan buku pinjaman ke perpustakaan daerah sore ini.",
            "Saya mengirim paket hadiah ulang tahun melalui kantor pos pusat."
        ),
        correctAnswer = "Saya mencari tahu alamat toko penjahit ini kepada tetangga sekitar.",
        audioToSpeak = "我向附近邻居打听了这家裁缝店的地址。"
    ),

    Exercise(
        id = "u120_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 用 幽默 的 笑话 打破 了 会议室 的 沉默",
        targetPinyin = "Tā yòng yōumò de xiàohua dǎpò le huìyìshì de chénmò",
        targetTranslation = "Ia memecahkan keheningan ruang rapat dengan lelucon yang jenaka.",
        sentenceWithBlank = "Ia ________ keheningan ruang rapat dengan lelucon yang jenaka.",
        options = listOf("memecahkan", "mengemas", "menelepon", "menggambar"),
        correctAnswer = "memecahkan",
        audioToSpeak = "他用幽默的笑话打破了会议室的沉默。"
    ),

    Exercise(
        id = "u120_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong bantu saya mencari tahu jadwal buka pameran busana besok.",
        targetHanzi = "请 帮 我 打听 展览 时间",
        targetPinyin = "Qǐng bāng wǒ dǎting zhǎnlǎn shíjiān",
        wordChips = listOf("请:Qǐng", "帮:bāng", "我:wǒ", "打听:dǎting", "展览:zhǎnlǎn", "时间:shíjiān"),
        correctAnswer = "请,帮,我,打听,展览,时间",
        illustrationRes = 0,
        audioToSpeak = "请帮我打听展览时间。"
    ),

    Exercise(
        id = "u120_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus berani mendobrak pola pikir lama untuk berinovasi.",
        targetHanzi = "我们 要 勇于 打破 旧 观念",
        targetPinyin = "Wǒmen yào yǒngyú dǎpò jiù guānniàn",
        wordChips = listOf("我们:Wǒmen", "要:yào", "勇于:yǒngyú", "打破:dǎpò", "旧:jiù", "观念:guānniàn"),
        correctAnswer = "我们,要,勇于,打破,旧,观念",
        audioToSpeak = "我们要勇于打破旧观念。"
    )
)

val bab120Stage2Part2Exercises = listOf(
    Exercise(
        id = "u120_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "服装",
        targetPinyin = "fúzhuāng",
        targetTranslation = "busana / pakaian",
        correctAnswer = "busana / pakaian",
        audioToSpeak = "服装",
        pictureOptions = listOf(
            PictureOption("u120_s2_p2_q1_o_1", "busana / pakaian", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u120_s2_p2_q1_o_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u120_s2_p2_q1_o_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u120_s2_p2_q1_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u120_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "滚",
        targetPinyin = "gǔn",
        targetTranslation = "berguling",
        correctAnswer = "berguling",
        audioToSpeak = "滚",
        pictureOptions = listOf(
            PictureOption("u120_s2_p2_q2_o_1", "berguling", "", R.drawable.art_sport_soccer, true),
            PictureOption("u120_s2_p2_q2_o_2", "kalender", "", R.drawable.art_cal_today, false),
            PictureOption("u120_s2_p2_q2_o_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u120_s2_p2_q2_o_4", "uang yuan", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u120_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u120_s2_p2_q3_1", "服装", "fúzhuāng", "busana / pakaian"),
            MatchPairItem("u120_s2_p2_q3_2", "滚", "gǔn", "berguling"),
            MatchPairItem("u120_s2_p2_q3_3", "设计", "shèjì", "desain"),
            MatchPairItem("u120_s2_p2_q3_4", "面料", "miànliào", "bahan kain")
        )
    ),

    Exercise(
        id = "u120_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "busana / pakaian",
        sentenceWithBlank = "服装 (________)",
        targetHanzi = "服装",
        targetPinyin = "fúzhuāng",
        correctAnswer = "fuzhuang",
        keyboardKeys = listOf("f", "u", "z", "h", "a", "n", "g", "e", "i", "o", "b", "d"),
        audioToSpeak = "服装"
    ),

    Exercise(
        id = "u120_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berguling",
        sentenceWithBlank = "滚 (________)",
        targetHanzi = "滚",
        targetPinyin = "gǔn",
        correctAnswer = "gun",
        keyboardKeys = listOf("g", "u", "n", "a", "e", "i", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "滚"
    ),

    Exercise(
        id = "u120_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 秋季 服装 展 推出 了 多 款 环保 面料 新品",
        targetPinyin = "Jīnnián qiūjì fúzhuāng zhǎn tuīchū le duō kuǎn huánbǎo miànliào xīnpǐn",
        targetTranslation = "Pameran busana musim gugur tahun ini meluncurkan banyak produk baru berbahan ramah lingkungan.",
        options = listOf(
            "Pameran busana musim gugur tahun ini meluncurkan banyak produk baru berbahan ramah lingkungan.",
            "Festival kuliner musim panas tahun ini menghadirkan ratusan hidangan tradisional.",
            "Konser musik klasik malam ini menampilkan karya komposer ternama dunia.",
            "Pameran buku internasional bulan ini dikunjungi ribuan pelajar dari berbagai kota."
        ),
        correctAnswer = "Pameran busana musim gugur tahun ini meluncurkan banyak produk baru berbahan ramah lingkungan.",
        audioToSpeak = "今年秋季服装展推出了多款环保面料新品。"
    ),

    Exercise(
        id = "u120_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "皮球 从 山坡 上 顺着 草地 一路 滚 了 下来",
        targetPinyin = "Píqiú cóng shānpō shang shùnzhe cǎodì yílù gǔn le xiàlái",
        targetTranslation = "Bola itu berguling turun menyusuri rumput dari atas lereng bukit.",
        options = listOf(
            "Bola itu berguling turun menyusuri rumput dari atas lereng bukit.",
            "Burung kecil itu terbang rendah melintasi permukaan danau yang tenang.",
            "Air terjun itu mengalir deras di antara bebatuan pegunungan hijau.",
            "Perahu layar itu melaju pelan tertiup angin sore di tepi pantai."
        ),
        correctAnswer = "Bola itu berguling turun menyusuri rumput dari atas lereng bukit.",
        audioToSpeak = "皮球从山坡上顺着草地一路滚了下来。"
    ),

    Exercise(
        id = "u120_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "姐姐 在 大学 里 专攻 现代 服装 设计 专业",
        targetPinyin = "Jiějie zài dàxué lǐ zhuāngōng xiàndài fúzhuāng shèjì zhuānyè",
        targetTranslation = "Kakak perempuan mengambil jurusan desain busana modern di universitas.",
        sentenceWithBlank = "Kakak perempuan mengambil jurusan desain ________ modern di universitas.",
        options = listOf("busana", "penghapus", "kuas", "luas"),
        correctAnswer = "busana",
        audioToSpeak = "姐姐在大学里专攻现代服装设计专业。"
    ),

    Exercise(
        id = "u120_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Air di dalam panci sudah mendidih bergolak, kecilkan apinya.",
        targetHanzi = "锅 里 的 水 已经 滚 了",
        targetPinyin = "Guō lǐ de shuǐ yǐjīng gǔn le",
        wordChips = listOf("锅:Guō", "里:lǐ", "的:de", "水:shuǐ", "已经:yǐjīng", "滚:gǔn", "了:le"),
        correctAnswer = "锅,里,的,水,已经,滚,了",
        illustrationRes = 0,
        audioToSpeak = "锅里的水已经滚了。"
    ),

    Exercise(
        id = "u120_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Toko busana di sudut jalan ini memiliki model yang modis.",
        targetHanzi = "这家 服装 店 的 款式 很 新",
        targetPinyin = "Zhèjiā fúzhuāng diàn de kuǎnshì hěn xīn",
        wordChips = listOf("这家:Zhèjiā", "服装:fúzhuāng", "店:diàn", "的:de", "款式:kuǎnshì", "很:hěn", "新:xīn"),
        correctAnswer = "这家,服装,店,的,款式,很,新",
        audioToSpeak = "这家服装店的款式很新。"
    )
)
