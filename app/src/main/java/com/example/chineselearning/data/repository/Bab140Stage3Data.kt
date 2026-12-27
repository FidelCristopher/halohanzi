package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 140 (New HSK 5) — Stage 3: 偶然, 破坏, 亲自, 损害
val bab140Stage3Part1Exercises = listOf(
    Exercise(
        id = "u140_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "偶然",
        targetPinyin = "ǒurán",
        targetTranslation = "kebetulan / tak sengaja",
        correctAnswer = "kebetulan / tak sengaja",
        audioToSpeak = "偶然",
        pictureOptions = listOf(
            PictureOption("u140_s3_p1_q1_o_1", "kebetulan / tak sengaja", "", R.drawable.art_two_friends, true),
            PictureOption("u140_s3_p1_q1_o_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u140_s3_p1_q1_o_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u140_s3_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u140_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "破坏",
        targetPinyin = "pòhuài",
        targetTranslation = "merusak / menghancurkan",
        correctAnswer = "merusak / menghancurkan",
        audioToSpeak = "破坏",
        pictureOptions = listOf(
            PictureOption("u140_s3_p1_q2_o_1", "merusak / menghancurkan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u140_s3_p1_q2_o_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u140_s3_p1_q2_o_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u140_s3_p1_q2_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u140_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s3_p1_q3_1", "偶然", "ǒurán", "kebetulan"),
            MatchPairItem("u140_s3_p1_q3_2", "破坏", "pòhuài", "merusak"),
            MatchPairItem("u140_s3_p1_q3_3", "生态", "shēngtài", "ekologi"),
            MatchPairItem("u140_s3_p1_q3_4", "机会", "jīhuì", "kesempatan")
        )
    ),

    Exercise(
        id = "u140_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebetulan / tak sengaja",
        sentenceWithBlank = "偶然 (________)",
        targetHanzi = "偶然",
        targetPinyin = "ǒurán",
        correctAnswer = "ouran",
        keyboardKeys = listOf("o", "u", "r", "a", "n", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "偶然"
    ),

    Exercise(
        id = "u140_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merusak / menghancurkan",
        sentenceWithBlank = "破坏 (________)",
        targetHanzi = "破坏",
        targetPinyin = "pòhuài",
        correctAnswer = "pohuai",
        keyboardKeys = listOf("p", "o", "h", "u", "a", "i", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "破坏"
    ),

    Exercise(
        id = "u140_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "一 次 偶然 的 机会 我 参加 了 社区 的 防灾 志愿 培训",
        targetPinyin = "Yí cì ǒurán de jīhuì wǒ cānjiā le shèqū de fángzāi zhìyuàn péixùn",
        targetTranslation = "Dalam sebuah kesempatan kebetulan, saya mengikuti pelatihan relawan mitigasi bencana komunitas.",
        options = listOf(
            "Dalam sebuah kesempatan kebetulan, saya mengikuti pelatihan relawan mitigasi bencana komunitas.",
            "Pada setiap pagi akhir pekan, kami rutin membeli roti gandum hangat di toko dekat rumah.",
            "Di ruang baca perpustakaan, mahasiswa dapat meminjam buku referensi hingga dua minggu.",
            "Sepanjang jalan menuju pantai, berjejer pohon kelapa yang melambai tertiup angin laut."
        ),
        correctAnswer = "Dalam sebuah kesempatan kebetulan, saya mengikuti pelatihan relawan mitigasi bencana komunitas.",
        audioToSpeak = "一次偶然的机会我参加了社区的防灾志愿培训。"
    ),

    Exercise(
        id = "u140_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "乱 砍伐 森林 会 严重 破坏 山区 的 水土 生态 平衡",
        targetPinyin = "Luàn kǎnfá sēnlín huì yánzhòng pòhuài shānqū de shuǐtǔ shēngtài pínghéng",
        targetTranslation = "Penebangan hutan sembarangan akan merusak keseimbangan ekologi tanah dan air pegunungan secara serius.",
        options = listOf(
            "Penebangan hutan sembarangan akan merusak keseimbangan ekologi tanah dan air pegunungan secara serius.",
            "Penanaman pohon rindang di pinggir jalan akan membuat suhu kota terasa jauh lebih sejuk.",
            "Pembangunan jalur kereta cepat baru akan mempercepat perjalanan antar kota besar.",
            "Penggunaan tas belanja kain akan membantu mengurangi tumpukan sampah plastik harian."
        ),
        correctAnswer = "Penebangan hutan sembarangan akan merusak keseimbangan ekologi tanah dan air pegunungan secara serius.",
        audioToSpeak = "乱砍伐森林会严重破坏山区的水土生态平衡。"
    ),

    Exercise(
        id = "u140_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "那 场 强 台风 破坏 了 沿海 地区 的 多 处 电力 设施",
        targetPinyin = "Nà chǎng qiáng táifēng pòhuài le yánhǎi dìqū de duō chù diànlì shèshī",
        targetTranslation = "Topan kuat itu merusak banyak fasilitas listrik di wilayah pesisir.",
        sentenceWithBlank = "Topan kuat itu ________ banyak fasilitas listrik di wilayah pesisir.",
        options = listOf("merusak", "menghasilkan", "meluncur", "menunggu"),
        correctAnswer = "merusak",
        audioToSpeak = "那场强台风破坏了沿海地区的多处电力设施。"
    ),

    Exercise(
        id = "u140_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keberhasilan tim penyelamat itu bukan sekadar kebetulan.",
        targetHanzi = "救援 成功 绝 不 是 偶然 的",
        targetPinyin = "Jiùyuán chénggōng jué bú shì ǒurán de",
        wordChips = listOf("救援:Jiùyuán", "成功:chénggōng", "绝:jué", "不:bú", "是:shì", "偶然:ǒurán", "的:de"),
        correctAnswer = "救援,成功,绝,不,是,偶然,的",
        illustrationRes = 0,
        audioToSpeak = "救援成功绝不是偶然的。"
    ),

    Exercise(
        id = "u140_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan pernah merusak lingkungan alam demi keuntungan sesaat.",
        targetHanzi = "绝 不能 为了 眼前 利益 破坏 环境",
        targetPinyin = "Jué bùnéng wèile yǎnqián lìyì pòhuài huánjìng",
        wordChips = listOf("绝:Jué", "不能:bùnéng", "为了:wèile", "眼前:yǎnqián", "利益:lìyì", "破坏:pòhuài", "环境:huánjìng"),
        correctAnswer = "绝,不能,为了,眼前,利益,破坏,环境",
        audioToSpeak = "绝不能为了眼前利益破坏环境。"
    )
)

val bab140Stage3Part2Exercises = listOf(
    Exercise(
        id = "u140_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲自",
        targetPinyin = "qīnzì",
        targetTranslation = "secara pribadi / langsung sendiri",
        correctAnswer = "secara pribadi / langsung sendiri",
        audioToSpeak = "亲自",
        pictureOptions = listOf(
            PictureOption("u140_s3_p2_q1_o_1", "secara pribadi / langsung sendiri", "", R.drawable.art_work_gentleman, true),
            PictureOption("u140_s3_p2_q1_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u140_s3_p2_q1_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u140_s3_p2_q1_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u140_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "损害",
        targetPinyin = "sǔnhài",
        targetTranslation = "merugikan / merusak",
        correctAnswer = "merugikan / merusak",
        audioToSpeak = "损害",
        pictureOptions = listOf(
            PictureOption("u140_s3_p2_q2_o_1", "merugikan / merusak", "", R.drawable.art_med_headache, true),
            PictureOption("u140_s3_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u140_s3_p2_q2_o_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u140_s3_p2_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u140_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u140_s3_p2_q3_1", "亲自", "qīnzì", "secara langsung"),
            MatchPairItem("u140_s3_p2_q3_2", "损害", "sǔnhài", "merugikan / merusak"),
            MatchPairItem("u140_s3_p2_q3_3", "检查", "jiǎnchá", "memeriksa"),
            MatchPairItem("u140_s3_p2_q3_4", "健康", "jiànkāng", "kesehatan")
        )
    ),

    Exercise(
        id = "u140_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "secara pribadi / langsung sendiri",
        sentenceWithBlank = "亲自 (________)",
        targetHanzi = "亲自",
        targetPinyin = "qīnzì",
        correctAnswer = "qinzi",
        keyboardKeys = listOf("q", "i", "n", "z", "a", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "亲自"
    ),

    Exercise(
        id = "u140_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merugikan / merusak",
        sentenceWithBlank = "损害 (________)",
        targetHanzi = "损害",
        targetPinyin = "sǔnhài",
        correctAnswer = "sunhai",
        keyboardKeys = listOf("s", "u", "n", "h", "a", "i", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "损害"
    ),

    Exercise(
        id = "u140_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "暴雨 过后 村长 亲自 带着 大家 检查 河堤 的 安全 情况",
        targetPinyin = "Bàoyǔ guòhòu cūnzhǎng qīnzì dàizhe dàjiā jiǎnchá hédī de ānquán qíngkuàng",
        targetTranslation = "Setelah hujan badai, kepala desa turun langsung memimpin warga memeriksa keamanan tanggul sungai.",
        options = listOf(
            "Setelah hujan badai, kepala desa turun langsung memimpin warga memeriksa keamanan tanggul sungai.",
            "Setelah jam pelajaran usai, para siswa merapikan kursi dan membersihkan papan tulis.",
            "Setelah membeli bahan masakan, koki muda itu mulai memotong sayuran di dapur.",
            "Setelah kereta berhenti, pemandu wisata menyambut rombongan di pintu keluar stasiun."
        ),
        correctAnswer = "Setelah hujan badai, kepala desa turun langsung memimpin warga memeriksa keamanan tanggul sungai.",
        audioToSpeak = "暴雨过后村长亲自带着大家检查河堤的安全情况。"
    ),

    Exercise(
        id = "u140_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "长期 吸入 严重 污染 的 空气 会 极大 损害 呼吸 系统 健康",
        targetPinyin = "Chángqī xīrù yánzhòng wūrǎn de kōngqì huì jídà sǔnhài hūxī xìtǒng jiànkāng",
        targetTranslation = "Menghirup udara tercemar berat dalam jangka panjang sangat merusak kesehatan sistem pernapasan.",
        options = listOf(
            "Menghirup udara tercemar berat dalam jangka panjang sangat merusak kesehatan sistem pernapasan.",
            "Menikmati udara segar pegunungan di pagi hari sangat menyegarkan pikiran dan tubuh.",
            "Membaca buku cerita bersama anak sebelum tidur sangat baik untuk kedekatan keluarga.",
            "Berolahraga ringan tiga kali seminggu sangat membantu menjaga daya tahan tubuh."
        ),
        correctAnswer = "Menghirup udara tercemar berat dalam jangka panjang sangat merusak kesehatan sistem pernapasan.",
        audioToSpeak = "长期吸入严重污染的空气会极大损害呼吸系统健康。"
    ),

    Exercise(
        id = "u140_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 份 防灾 应急包 是 爸爸 亲自 为 全家 挑选 准备 的",
        targetPinyin = "Zhè fèn fángzāi yìngjíbāo shì bàba qīnzì wèi quánjiā tiāoxuǎn zhǔnbèi de",
        targetTranslation = "Tas darurat bencana ini dipilih dan disiapkan langsung sendiri oleh ayah untuk sekeluarga.",
        sentenceWithBlank = "Tas darurat bencana ini dipilih dan disiapkan ________ oleh ayah untuk sekeluarga.",
        options = listOf("langsung sendiri", "kebetulan", "pesimis", "otomatis"),
        correctAnswer = "langsung sendiri",
        audioToSpeak = "这份防灾应急包是爸爸亲自为全家挑选准备的。"
    ),

    Exercise(
        id = "u140_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tindakan ini tidak boleh merugikan kepentingan masyarakat luas.",
        targetHanzi = "不能 做出 损害 公众 利益 的 事",
        targetPinyin = "Bùnéng zuòchū sǔnhài gōngzhòng lìyì de shì",
        wordChips = listOf("不能:Bùnéng", "做出:zuòchū", "损害:sǔnhài", "公众:gōngzhòng", "利益:lìyì", "的:de", "事:shì"),
        correctAnswer = "不能,做出,损害,公众,利益,的,事",
        illustrationRes = 0,
        audioToSpeak = "不能做出损害公众利益的事。"
    ),

    Exercise(
        id = "u140_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu memasak sendiri semangkuk sup jahe hangat untuk kami.",
        targetHanzi = "妈妈 亲自 给 我们 煮 了 姜汤",
        targetPinyin = "Māma qīnzì gěi wǒmen zhǔ le jiāngtāng",
        wordChips = listOf("妈妈:Māma", "亲自:qīnzì", "给:gěi", "我们:wǒmen", "煮:zhǔ", "了:le", "姜汤:jiāngtāng"),
        correctAnswer = "妈妈,亲自,给,我们,煮,了,姜汤",
        audioToSpeak = "妈妈亲自给我们煮了姜汤。"
    )
)
