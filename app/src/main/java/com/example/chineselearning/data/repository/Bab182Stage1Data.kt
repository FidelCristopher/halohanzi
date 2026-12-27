package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab182Stage1Part1Exercises = listOf(
    Exercise(
        id = "u182_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保留",
        targetPinyin = "bǎoliú",
        targetTranslation = "mempertahankan / menyimpan",
        correctAnswer = "mempertahankan / menyimpan",
        audioToSpeak = "保留",
        pictureOptions = listOf(
            PictureOption("u182_s1_p1_opt1_1", "mempertahankan / menyimpan", "", R.drawable.art_fam_home, true),
            PictureOption("u182_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u182_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u182_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u182_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不然",
        targetPinyin = "bùrán",
        targetTranslation = "kalau tidak",
        correctAnswer = "kalau tidak",
        audioToSpeak = "不然",
        pictureOptions = listOf(
            PictureOption("u182_s1_p1_opt2_1", "kalau tidak", "", R.drawable.art_log_question, true),
            PictureOption("u182_s1_p1_opt2_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u182_s1_p1_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u182_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u182_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s1_p1_m3_1", "保留", "bǎoliú", "mempertahankan / menyimpan"),
            MatchPairItem("u182_s1_p1_m3_2", "不然", "bùrán", "kalau tidak"),
            MatchPairItem("u182_s1_p1_m3_3", "从而", "cóng'ér", "sehingga / dengan demikian"),
            MatchPairItem("u182_s1_p1_m3_4", "带动", "dàidòng", "mendorong / menggerakkan")
        )
    ),

    Exercise(
        id = "u182_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempertahankan / menyimpan",
        sentenceWithBlank = "保留 (________)",
        targetHanzi = "保留",
        targetPinyin = "bǎoliú",
        correctAnswer = "baoliu",
        keyboardKeys = listOf("b", "a", "o", "l", "i", "u", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "保留"
    ),

    Exercise(
        id = "u182_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kalau tidak",
        sentenceWithBlank = "不然 (________)",
        targetHanzi = "不然",
        targetPinyin = "bùrán",
        correctAnswer = "buran",
        keyboardKeys = listOf("b", "u", "r", "a", "n", "e", "i", "o", "g", "h", "s", "t"),
        audioToSpeak = "不然"
    ),

    Exercise(
        id = "u182_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 保留 好 购物 小票 ， 方便 以后 退换 。",
        targetPinyin = "Qǐng bǎoliú hǎo gòuwù xiǎopiào , fāngbiàn yǐhòu tuìhuàn .",
        targetTranslation = "Tolong simpan baik-baik struk belanja agar mudah jika nanti ingin menukar.",
        correctAnswer = "Tolong simpan baik-baik struk belanja agar mudah jika nanti ingin menukar.",
        audioToSpeak = "请保留好购物小票，方便以后退换。",
        options = listOf(
            "Tolong simpan baik-baik struk belanja agar mudah jika nanti ingin menukar.",
            "Ayo cepat berangkat, kalau tidak kita bisa ketinggalan kereta.",
            "Metode baru ini menghemat waktu sehingga efisiensi meningkat.",
            "Wisata desa ini mendorong pertumbuhan ekonomi warga setempat."
        )
    ),

    Exercise(
        id = "u182_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 得 抓紧 出发 了 ， 不然 路上 会 很 堵 。",
        targetPinyin = "Wǒmen děi zhuājǐn chūfā le , bùrán lùshàng huì hěn dǔ .",
        targetTranslation = "Kita harus segera berangkat, kalau tidak di jalan akan sangat macet.",
        correctAnswer = "Kita harus segera berangkat, kalau tidak di jalan akan sangat macet.",
        illustrationRes = 0,
        audioToSpeak = "我们得抓紧出发了，不然路上会很堵。",
        options = listOf(
            "Kita harus segera berangkat, kalau tidak di jalan akan sangat macet.",
            "Kota tua ini masih mempertahankan banyak rumah tradisional.",
            "Latihan rutin memperkuat fisik sehingga tubuh jarang sakit.",
            "Inovasi digital menggerakkan banyak lapangan kerja baru."
        )
    ),

    Exercise(
        id = "u182_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kawasan jalan tua ini mempertahankan wujud seratus tahun lalu secara utuh.",
        targetHanzi = "这 座 老 街区 完整 保留 了 百 年 前 的 样子 。",
        targetPinyin = "Zhè zuò lǎo jiēqū wánzhěng bǎoliú le bǎi nián qián de yàngzi .",
        wordChips = listOf("这:Zhè", "座:zuò", "老:lǎo", "街区:jiēqū", "完整:wánzhěng", "保留:bǎoliú", "了:le", "百:bǎi", "年:nián", "前:qián", "的:de", "样子:yàngzi", "。:."),
        correctAnswer = "这,座,老,街区,完整,保留,了,百,年,前,的,样子,。",
        illustrationRes = 0,
        audioToSpeak = "这座老街区完整保留了百年前的样子。"
    ),

    Exercise(
        id = "u182_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat keluar rumah ingat matikan lampu, kalau tidak terlalu boros listrik.",
        targetHanzi = "出门 记得 关 灯 ， 不然 太 浪费 电 了 。",
        targetPinyin = "Chūmén jìde guān dēng , bùrán tài làngfèi diàn le .",
        wordChips = listOf("出门:Chūmén", "记得:jìde", "关:guān", "灯:dēng", "，:,", "不然:bùrán", "太:tài", "浪费:làngfèi", "电:diàn", "了:le", "。:."),
        correctAnswer = "出门,记得,关,灯,，,不然,太,浪费,电,了,。",
        audioToSpeak = "出门记得关灯，不然太浪费电了。"
    ),

    Exercise(
        id = "u182_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hotel akan menyimpan reservasi kamar Anda sampai pukul delapan malam.",
        targetHanzi = "酒店 会 为 您 保留 房间 到 晚上 八点 。",
        targetPinyin = "Jiǔdiàn huì wèi nín bǎoliú fángjiān dào wǎnshang bādiǎn .",
        wordChips = listOf("酒店:Jiǔdiàn", "会:huì", "为:wèi", "您:nín", "保留:bǎoliú", "房间:fángjiān", "到:dào", "晚上:wǎnshang", "八点:bādiǎn", "。:."),
        correctAnswer = "酒店,会,为,您,保留,房间,到,晚上,八点,。",
        audioToSpeak = "酒店会为您保留房间到晚上八点。"
    )
)

val bab182Stage1Part2Exercises = listOf(
    Exercise(
        id = "u182_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从而",
        targetPinyin = "cóng'ér",
        targetTranslation = "sehingga / dengan demikian",
        correctAnswer = "sehingga / dengan demikian",
        audioToSpeak = "从而",
        pictureOptions = listOf(
            PictureOption("u182_s1_p2_opt1_1", "sehingga / dengan demikian", "", R.drawable.art_pos_right, true),
            PictureOption("u182_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u182_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u182_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u182_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "带动",
        targetPinyin = "dàidòng",
        targetTranslation = "mendorong / menggerakkan",
        correctAnswer = "mendorong / menggerakkan",
        audioToSpeak = "带动",
        pictureOptions = listOf(
            PictureOption("u182_s1_p2_opt2_1", "mendorong / menggerakkan", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u182_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u182_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u182_s1_p2_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u182_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u182_s1_p2_m3_1", "保留", "bǎoliú", "mempertahankan / menyimpan"),
            MatchPairItem("u182_s1_p2_m3_2", "不然", "bùrán", "kalau tidak"),
            MatchPairItem("u182_s1_p2_m3_3", "从而", "cóng'ér", "sehingga / dengan demikian"),
            MatchPairItem("u182_s1_p2_m3_4", "带动", "dàidòng", "mendorong / menggerakkan")
        )
    ),

    Exercise(
        id = "u182_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sehingga / dengan demikian",
        sentenceWithBlank = "从而 (________)",
        targetHanzi = "从而",
        targetPinyin = "cóng'ér",
        correctAnswer = "conger",
        keyboardKeys = listOf("c", "o", "n", "g", "e", "r", "a", "i", "u", "h", "s", "t"),
        audioToSpeak = "从而"
    ),

    Exercise(
        id = "u182_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendorong / menggerakkan",
        sentenceWithBlank = "带动 (________)",
        targetHanzi = "带动",
        targetPinyin = "dàidòng",
        correctAnswer = "daidong",
        keyboardKeys = listOf("d", "a", "i", "o", "n", "g", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "带动"
    ),

    Exercise(
        id = "u182_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 改进 了 工作 流程 ， 从而 大大 节省 了 时间 。",
        targetPinyin = "Tā gǎijìn le gōngzuò liúchéng , cóng'ér dàdà jiéshěng le shíjiān .",
        targetTranslation = "Ia menyempurnakan alur kerja sehingga menghemat banyak waktu.",
        correctAnswer = "Ia menyempurnakan alur kerja sehingga menghemat banyak waktu.",
        audioToSpeak = "他改进了工作流程，从而大大节省了时间。",
        options = listOf(
            "Ia menyempurnakan alur kerja sehingga menghemat banyak waktu.",
            "Festival musik ini mendorong ramainya kafe di sekitar sini.",
            "Tolong simpan salinan dokumen ini sebagai cadangan.",
            "Bawa jaket ya, kalau tidak malam nanti kedinginan."
        )
    ),

    Exercise(
        id = "u182_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "旅游业 的 发展 带动 了 当地 餐饮 和 住宿 。",
        targetPinyin = "Lǚyóuyè de fāzhǎn dàidòng le dāngdì cānyǐn hé zhùsù .",
        targetTranslation = "Perkembangan pariwisata mendorong sektor kuliner dan penginapan setempat.",
        correctAnswer = "Perkembangan pariwisata mendorong sektor kuliner dan penginapan setempat.",
        illustrationRes = 0,
        audioToSpeak = "旅游业的发展带动了当地餐饮和住宿。",
        options = listOf(
            "Perkembangan pariwisata mendorong sektor kuliner dan penginapan setempat.",
            "Ia rajin membaca sehingga wawasannya semakin luas.",
            "Saya masih menyimpan foto kenangan masa sekolah.",
            "Cepat tidur, kalau tidak besok pagi susah bangun."
        )
    ),

    Exercise(
        id = "u182_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sering mendengarkan podcast Mandarin sehingga kemampuan mendengar meningkat bertahap.",
        targetHanzi = "多 听 中文 播客 ， 从而 逐步 提高 听力 水平 。",
        targetPinyin = "Duō tīng Zhōngwén bōkè , cóng'ér zhúbù tígāo tīnglì shuǐpíng .",
        wordChips = listOf("多:Duō", "听:tīng", "中文:Zhōngwén", "播客:bōkè", "，:,", "从而:cóng'ér", "逐步:zhúbù", "提高:tígāo", "听力:tīnglì", "水平:shuǐpíng", "。:."),
        correctAnswer = "多,听,中文,播客,，,从而,逐步,提高,听力,水平,。",
        illustrationRes = 0,
        audioToSpeak = "多听中文播客，从而逐步提高听力水平。"
    ),

    Exercise(
        id = "u182_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sikap positif ketua kelas menggerakkan semangat seluruh teman sekelas.",
        targetHanzi = "班长 积极 的 态度 带动 了 全班 同学 的 热情 。",
        targetPinyin = "Bānzhǎng jījí de tàidù dàidòng le quánbān tóngxué de rèqíng .",
        wordChips = listOf("班长:Bānzhǎng", "积极:jījí", "的:de", "态度:tàidù", "带动:dàidòng", "了:le", "全班:quánbān", "同学:tóngxué", "的:de", "热情:rèqíng", "。:."),
        correctAnswer = "班长,积极,的,态度,带动,了,全班,同学,的,热情,。",
        audioToSpeak = "班长积极的态度带动了全班同学的热情。"
    ),

    Exercise(
        id = "u182_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah jalur kereta baru dibuka, hal itu mendorong interaksi antarkota sepanjang jalur.",
        targetHanzi = "新 铁路 开通 后 ， 带动 了 沿线 城市 的 交流 。",
        targetPinyin = "Xīn tiělù kāitōng hòu , dàidòng le yánxiàn chéngshì de jiāoliú .",
        wordChips = listOf("新:Xīn", "铁路:tiělù", "开通:kāitōng", "后:hòu", "，:,", "带动:dàidòng", "了:le", "沿线:yánxiàn", "城市:chéngshì", "的:de", "交流:jiāoliú", "。:."),
        correctAnswer = "新,铁路,开通,后,，,带动,了,沿线,城市,的,交流,。",
        audioToSpeak = "新铁路开通后，带动了沿线城市的交流。"
    )
)
