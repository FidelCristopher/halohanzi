package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 141 (New HSK 5) — Stage 5: 运用, 展开, 召开, 资源
val bab141Stage5Part1Exercises = listOf(
    Exercise(
        id = "u141_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "运用",
        targetPinyin = "yùnyòng",
        targetTranslation = "menerapkan / mengaplikasikan",
        correctAnswer = "menerapkan / mengaplikasikan",
        audioToSpeak = "运用",
        pictureOptions = listOf(
            PictureOption("u141_s5_p1_q1_o_1", "menerapkan / mengaplikasikan", "", R.drawable.art_edu_study, true),
            PictureOption("u141_s5_p1_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u141_s5_p1_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u141_s5_p1_q1_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u141_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "展开",
        targetPinyin = "zhǎnkāi",
        targetTranslation = "membentangkan / menggelar / memulai",
        correctAnswer = "membentangkan / menggelar / memulai",
        audioToSpeak = "展开",
        pictureOptions = listOf(
            PictureOption("u141_s5_p1_q2_o_1", "membentangkan / menggelar / memulai", "", R.drawable.art_work_clipboard, true),
            PictureOption("u141_s5_p1_q2_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u141_s5_p1_q2_o_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u141_s5_p1_q2_o_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u141_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s5_p1_q3_1", "运用", "yùnyòng", "menerapkan"),
            MatchPairItem("u141_s5_p1_q3_2", "展开", "zhǎnkāi", "menggelar / memulai"),
            MatchPairItem("u141_s5_p1_q3_3", "技术", "jìshù", "teknologi"),
            MatchPairItem("u141_s5_p1_q3_4", "调查", "diàochá", "penyelidikan")
        )
    ),

    Exercise(
        id = "u141_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerapkan / mengaplikasikan",
        sentenceWithBlank = "运用 (________)",
        targetHanzi = "运用",
        targetPinyin = "yùnyòng",
        correctAnswer = "yunyong",
        keyboardKeys = listOf("y", "u", "n", "o", "g", "a", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "运用"
    ),

    Exercise(
        id = "u141_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membentangkan / menggelar / memulai",
        sentenceWithBlank = "展开 (________)",
        targetHanzi = "展开",
        targetPinyin = "zhǎnkāi",
        correctAnswer = "zhankai",
        keyboardKeys = listOf("z", "h", "a", "n", "k", "i", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "展开"
    ),

    Exercise(
        id = "u141_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工程师 巧妙 运用 新 材料 大幅 提高 了 电池 的 续航 能力",
        targetPinyin = "Gōngchéngshī qiǎomiào yùnyòng xīn cáiliào dàfú tígāo le diànchí de xùháng nénglì",
        targetTranslation = "Insinyur dengan cerdas menerapkan material baru sehingga meningkatkan daya tahan baterai secara signifikan.",
        options = listOf(
            "Insinyur dengan cerdas menerapkan material baru sehingga meningkatkan daya tahan baterai secara signifikan.",
            "Koki dengan terampil memotong sayuran segar untuk menyiapkan hidangan sup makan malam.",
            "Pemandu wisata dengan ramah menjelaskan sejarah bangunan tua di pusat kota kepada turis.",
            "Pelatih dengan sabar membimbing para pemain muda berlatih operan bola di lapangan."
        ),
        correctAnswer = "Insinyur dengan cerdas menerapkan material baru sehingga meningkatkan daya tahan baterai secara signifikan.",
        audioToSpeak = "工程师巧妙运用新材料大幅提高了电池的续航能力。"
    ),

    Exercise(
        id = "u141_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "专家 们 围绕 新能源 发展 展开 了 深入 而 热烈 的 讨论",
        targetPinyin = "Zhuānjiā men wéirào xīnnéngyuán fāzhǎn zhǎnkāi le shēnrù ér rèliè de tǎolùn",
        targetTranslation = "Para pakar menggelar diskusi mendalam dan hangat seputar pengembangan energi baru.",
        options = listOf(
            "Para pakar menggelar diskusi mendalam dan hangat seputar pengembangan energi baru.",
            "Para siswa merapikan kelas bersama-sama sebelum pulang sekolah di sore hari.",
            "Para petani memanen jagung manis di ladang sejak matahari mulai terbit.",
            "Para pengunjung menikmati konser musik klasik di aula gedung kesenian malam itu."
        ),
        correctAnswer = "Para pakar menggelar diskusi mendalam dan hangat seputar pengembangan energi baru.",
        audioToSpeak = "专家们围绕新能源发展展开了深入而热烈的讨论。"
    ),

    Exercise(
        id = "u141_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "科研 团队 正在 对 这 片 海域 的 风能 展开 实地 调研",
        targetPinyin = "Kēyán tuánduì zhèngzài duì zhè piàn hǎiyù de fēngnéng zhǎnkāi shídì diàoyán",
        targetTranslation = "Tim riset sedang menggelar survei lapangan terhadap potensi energi angin di perairan ini.",
        sentenceWithBlank = "Tim riset sedang ________ survei lapangan terhadap potensi energi angin di perairan ini.",
        options = listOf("menggelar", "mengisi daya", "merugikan", "mencoba"),
        correctAnswer = "menggelar",
        audioToSpeak = "科研团队正在对这片海域的风能展开实地调研。"
    ),

    Exercise(
        id = "u141_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teknologi kecerdasan buatan kini banyak diterapkan di sektor energi.",
        targetHanzi = "新 技术 被 广泛 运用 到 能源 领域",
        targetPinyin = "Xīn jìshù bèi guǎngfàn yùnyòng dào néngyuán lǐngyù",
        wordChips = listOf("新:Xīn", "技术:jìshù", "被:bèi", "广泛:guǎngfàn", "运用:yùnyòng", "到:dào", "能源:néngyuán", "领域:lǐngyù"),
        correctAnswer = "新,技术,被,广泛,运用,到,能源,领域",
        illustrationRes = 0,
        audioToSpeak = "新技术被广泛运用到能源领域。"
    ),

    Exercise(
        id = "u141_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedua perusahaan mulai menggelar kerja sama di bidang energi surya.",
        targetHanzi = "两 家 公司 展开 了 太阳能 合作",
        targetPinyin = "Liǎng jiā gōngsī zhǎnkāi le tàiyángnéng hézuò",
        wordChips = listOf("两:Liǎng", "家:jiā", "公司:gōngsī", "展开:zhǎnkāi", "了:le", "太阳能:tàiyángnéng", "合作:hézuò"),
        correctAnswer = "两,家,公司,展开,了,太阳能,合作",
        audioToSpeak = "两家公司展开了太阳能合作。"
    )
)

val bab141Stage5Part2Exercises = listOf(
    Exercise(
        id = "u141_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "召开",
        targetPinyin = "zhàokāi",
        targetTranslation = "mengadakan / menyelenggarakan (rapat)",
        correctAnswer = "mengadakan / menyelenggarakan (rapat)",
        audioToSpeak = "召开",
        pictureOptions = listOf(
            PictureOption("u141_s5_p2_q1_o_1", "mengadakan / menyelenggarakan (rapat)", "", R.drawable.art_work_office, true),
            PictureOption("u141_s5_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u141_s5_p2_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u141_s5_p2_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u141_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "资源",
        targetPinyin = "zīyuán",
        targetTranslation = "sumber daya",
        correctAnswer = "sumber daya",
        audioToSpeak = "资源",
        pictureOptions = listOf(
            PictureOption("u141_s5_p2_q2_o_1", "sumber daya", "", R.drawable.art_nature_flower, true),
            PictureOption("u141_s5_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u141_s5_p2_q2_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u141_s5_p2_q2_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u141_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u141_s5_p2_q3_1", "召开", "zhàokāi", "mengadakan rapat"),
            MatchPairItem("u141_s5_p2_q3_2", "资源", "zīyuán", "sumber daya"),
            MatchPairItem("u141_s5_p2_q3_3", "节约", "jiéyuē", "menghemat"),
            MatchPairItem("u141_s5_p2_q3_4", "大会", "dàhuì", "konferensi besar")
        )
    ),

    Exercise(
        id = "u141_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengadakan / menyelenggarakan (rapat)",
        sentenceWithBlank = "召开 (________)",
        targetHanzi = "召开",
        targetPinyin = "zhàokāi",
        correctAnswer = "zhaokai",
        keyboardKeys = listOf("z", "h", "a", "o", "k", "i", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "召开"
    ),

    Exercise(
        id = "u141_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sumber daya",
        sentenceWithBlank = "资源 (________)",
        targetHanzi = "资源",
        targetPinyin = "zīyuán",
        correctAnswer = "ziyuan",
        keyboardKeys = listOf("z", "i", "y", "u", "a", "n", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "资源"
    ),

    Exercise(
        id = "u141_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "世界 清洁 能源 大会 下个月 将 在 这 座 城市 隆重 召开",
        targetPinyin = "Shìjiè qīngjié néngyuán dàhuì xiàgèyuè jiāng zài zhè zuò chéngshì lóngzhòng zhàokāi",
        targetTranslation = "Konferensi Energi Bersih Dunia bulan depan akan diselenggarakan meriah di kota ini.",
        options = listOf(
            "Konferensi Energi Bersih Dunia bulan depan akan diselenggarakan meriah di kota ini.",
            "Festival kuliner tradisional akhir pekan ini akan diikuti puluhan kedai lokal.",
            "Lomba lari maraton tahunan minggu depan akan melintasi jembatan utama tepi sungai.",
            "Pameran bunga musim semi tahun ini akan dibuka gratis untuk seluruh warga."
        ),
        correctAnswer = "Konferensi Energi Bersih Dunia bulan depan akan diselenggarakan meriah di kota ini.",
        audioToSpeak = "世界清洁能源大会下个月将在这座城市隆重召开。"
    ),

    Exercise(
        id = "u141_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "淡水 和 矿产 都 是 有限 的 自然 资源 我们 必须 合理 节约",
        targetPinyin = "Dànshuǐ hé kuàngchǎn dōu shì yǒuxiàn de zìrán zīyuán wǒmen bìxū hélǐ jiéyuē",
        targetTranslation = "Air tawar dan mineral adalah sumber daya alam terbatas yang wajib kita hemat secara bijak.",
        options = listOf(
            "Air tawar dan mineral adalah sumber daya alam terbatas yang wajib kita hemat secara bijak.",
            "Sepatu olahraga dan kaus katun adalah perlengkapan nyaman untuk lari pagi di taman.",
            "Kamus digital dan buku catatan adalah alat bantu praktis untuk belajar bahasa asing.",
            "Teh hangat dan roti panggang adalah menu sarapan sederhana favorit seluruh keluarga."
        ),
        correctAnswer = "Air tawar dan mineral adalah sumber daya alam terbatas yang wajib kita hemat secara bijak.",
        audioToSpeak = "淡水和矿产都是有限的自然资源我们必须合理节约。"
    ),

    Exercise(
        id = "u141_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "节约 水电 资源 要 从 日常 生活 中 的 每一 件 小事 做起",
        targetPinyin = "Jiéyuē shuǐdiàn zīyuán yào cóng rìcháng shēnghuó zhōng de měiyī jiàn xiǎoshì zuòqǐ",
        targetTranslation = "Menghemat sumber daya air dan listrik harus dimulai dari setiap hal kecil dalam kehidupan sehari-hari.",
        sentenceWithBlank = "Menghemat ________ air dan listrik harus dimulai dari setiap hal kecil dalam kehidupan sehari-hari.",
        options = listOf("sumber daya", "deposit", "gerbong", "emas"),
        correctAnswer = "sumber daya",
        audioToSpeak = "节约水电资源要从日常生活中的每一件小事做起。"
    ),

    Exercise(
        id = "u141_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rapat koordinasi proyek akan diadakan besok pagi pukul sembilan.",
        targetHanzi = "项目 会议 将于 明天 上午 九点 召开",
        targetPinyin = "Xiàngmù huìyì jiāngyú míngtiān shàngwǔ jiǔdiǎn zhàokāi",
        wordChips = listOf("项目:Xiàngmù", "会议:huìyì", "将于:jiāngyú", "明天:míngtiān", "上午:shàngwǔ", "九点:jiǔdiǎn", "召开:zhàokāi"),
        correctAnswer = "项目,会议,将于,明天,上午,九点,召开",
        illustrationRes = 0,
        audioToSpeak = "项目会议将于明天上午九点召开。"
    ),

    Exercise(
        id = "u141_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melindungi sumber daya alam berarti melindungi masa depan kita bersama.",
        targetHanzi = "保护 自然 资源 就是 保护 我们 的 未来",
        targetPinyin = "Bǎohù zìrán zīyuán jiùshì bǎohù wǒmen de wèilái",
        wordChips = listOf("保护:Bǎohù", "自然:zìrán", "资源:zīyuán", "就是:jiùshì", "保护:bǎohù", "我们:wǒmen", "的:de", "未来:wèilái"),
        correctAnswer = "保护,自然,资源,就是,保护,我们,的,未来",
        audioToSpeak = "保护自然资源就是保护我们的未来。"
    )
)
