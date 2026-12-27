package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 132 (New HSK 5) — Stage 3: 请教, 赛场, 胜, 胜利
val bab132Stage3Part1Exercises = listOf(
    Exercise(
        id = "u132_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "请教",
        targetPinyin = "qǐngjiào",
        targetTranslation = "meminta petunjuk / berguru",
        correctAnswer = "meminta petunjuk / berguru",
        audioToSpeak = "请教",
        pictureOptions = listOf(
            PictureOption("u132_s3_p1_q1_o_1", "meminta petunjuk / berguru", "", R.drawable.art_person_guru, true),
            PictureOption("u132_s3_p1_q1_o_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u132_s3_p1_q1_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u132_s3_p1_q1_o_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u132_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赛场",
        targetPinyin = "sàichǎng",
        targetTranslation = "arena pertandingan",
        correctAnswer = "arena pertandingan",
        audioToSpeak = "赛场",
        pictureOptions = listOf(
            PictureOption("u132_s3_p1_q2_o_1", "arena pertandingan", "", R.drawable.art_sport_soccer, true),
            PictureOption("u132_s3_p1_q2_o_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u132_s3_p1_q2_o_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u132_s3_p1_q2_o_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u132_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s3_p1_q3_1", "请教", "qǐngjiào", "meminta petunjuk"),
            MatchPairItem("u132_s3_p1_q3_2", "赛场", "sàichǎng", "arena pertandingan"),
            MatchPairItem("u132_s3_p1_q3_3", "教练", "jiàoliàn", "pelatih"),
            MatchPairItem("u132_s3_p1_q3_4", "经验", "jīngyàn", "pengalaman")
        )
    ),

    Exercise(
        id = "u132_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meminta petunjuk / berguru",
        sentenceWithBlank = "请教 (________)",
        targetHanzi = "请教",
        targetPinyin = "qǐngjiào",
        correctAnswer = "qingjiao",
        keyboardKeys = listOf("q", "i", "n", "g", "j", "a", "o", "e", "u", "b", "d", "h"),
        audioToSpeak = "请教"
    ),

    Exercise(
        id = "u132_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "arena pertandingan",
        sentenceWithBlank = "赛场 (________)",
        targetHanzi = "赛场",
        targetPinyin = "sàichǎng",
        correctAnswer = "saichang",
        keyboardKeys = listOf("s", "a", "i", "c", "h", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "赛场"
    ),

    Exercise(
        id = "u132_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "遇到 不懂 的 技术 动作 他 总是 虚心 向 教练 请教",
        targetPinyin = "Yùdào bùdǒng de jìshù dòngzuò tā zǒngshì xūxīn xiàng jiàoliàn qǐngjiào",
        targetTranslation = "Saat menemui gerakan teknik yang belum dipahami, ia selalu rendah hati meminta petunjuk pelatih.",
        options = listOf(
            "Saat menemui gerakan teknik yang belum dipahami, ia selalu rendah hati meminta petunjuk pelatih.",
            "Saat libur akhir pekan tiba, mereka selalu pergi mendaki gunung bersama teman sekantor.",
            "Saat musim dingin datang, warga sekitar selalu menyiapkan mantel tebal dan sarung tangan.",
            "Saat makan malam bersama keluarga, ayah selalu menceritakan kisah masa kecilnya di desa."
        ),
        correctAnswer = "Saat menemui gerakan teknik yang belum dipahami, ia selalu rendah hati meminta petunjuk pelatih.",
        audioToSpeak = "遇到不懂的技术动作他总是虚心向教练请教。"
    ),

    Exercise(
        id = "u132_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "一 踏上 赛场 运动员 们 就 全神贯注 投入 比赛",
        targetPinyin = "Yī tàshàng sàichǎng yùndòngyuán men jiù quánshénguànzhù tóurù bǐsài",
        targetTranslation = "Begitu menginjakkan kaki di arena pertandingan, para atlet langsung fokus penuh bertanding.",
        options = listOf(
            "Begitu menginjakkan kaki di arena pertandingan, para atlet langsung fokus penuh bertanding.",
            "Begitu bel istirahat berbunyi, para siswa langsung menuju kantin untuk membeli camilan.",
            "Begitu matahari terbit di ufuk timur, para nelayan segera menarik jaring ikan ke perahu.",
            "Begitu musik klasik diputar, suasana ruang tunggu terasa jauh lebih hangat dan nyaman."
        ),
        correctAnswer = "Begitu menginjakkan kaki di arena pertandingan, para atlet langsung fokus penuh bertanding.",
        audioToSpeak = "一踏上赛场运动员们就全神贯注投入比赛。"
    ),

    Exercise(
        id = "u132_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "方便 的 话 我 想 向 您 请教 一 个 专业 问题",
        targetPinyin = "Fāngbiàn de huà wǒ xiǎng xiàng nín qǐngjiào yí gè zhuānyè wèntí",
        targetTranslation = "Jika berkenan, saya ingin meminta petunjuk Anda mengenai satu masalah profesional.",
        sentenceWithBlank = "Jika berkenan, saya ingin ________ Anda mengenai satu masalah profesional.",
        options = listOf("meminta petunjuk", "mengalahkan", "berlatih", "menunjukkan"),
        correctAnswer = "meminta petunjuk",
        audioToSpeak = "方便的话我想向您请教一个专业问题。"
    ),

    Exercise(
        id = "u132_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suasana di arena pertandingan hari ini sangat meriah dan penuh semangat.",
        targetHanzi = "今天 赛场 上 的 气氛 非常 热烈",
        targetPinyin = "Jīntiān sàichǎng shàng de qìfēn fēicháng rèliè",
        wordChips = listOf("今天:Jīntiān", "赛场:sàichǎng", "上:shàng", "的:de", "气氛:qìfēn", "非常:fēicháng", "热烈:rèliè"),
        correctAnswer = "今天,赛场,上,的,气氛,非常,热烈",
        illustrationRes = 0,
        audioToSpeak = "今天赛场上的气氛非常热烈。"
    ),

    Exercise(
        id = "u132_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan sungkan meminta petunjuk jika menemui kesulitan belajar.",
        targetHanzi = "遇到 困难 可以 随时 向 老师 请教",
        targetPinyin = "Yùdào kùnnan kěyǐ suíshí xiàng lǎoshī qǐngjiào",
        wordChips = listOf("遇到:Yùdào", "困难:kùnnan", "可以:kěyǐ", "随时:suíshí", "向:xiàng", "老师:lǎoshī", "请教:qǐngjiào"),
        correctAnswer = "遇到,困难,可以,随时,向,老师,请教",
        audioToSpeak = "遇到困难可以随时向老师请教。"
    )
)

val bab132Stage3Part2Exercises = listOf(
    Exercise(
        id = "u132_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胜",
        targetPinyin = "shèng",
        targetTranslation = "menang / unggul",
        correctAnswer = "menang / unggul",
        audioToSpeak = "胜",
        pictureOptions = listOf(
            PictureOption("u132_s3_p2_q1_o_1", "menang / unggul", "", R.drawable.art_eval_trophy, true),
            PictureOption("u132_s3_p2_q1_o_2", "salah", "", R.drawable.art_mod_wrong, false),
            PictureOption("u132_s3_p2_q1_o_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u132_s3_p2_q1_o_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u132_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胜利",
        targetPinyin = "shènglì",
        targetTranslation = "kemenangan",
        correctAnswer = "kemenangan",
        audioToSpeak = "胜利",
        pictureOptions = listOf(
            PictureOption("u132_s3_p2_q2_o_1", "kemenangan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u132_s3_p2_q2_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u132_s3_p2_q2_o_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u132_s3_p2_q2_o_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u132_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s3_p2_q3_1", "胜", "shèng", "menang"),
            MatchPairItem("u132_s3_p2_q3_2", "胜利", "shènglì", "kemenangan"),
            MatchPairItem("u132_s3_p2_q3_3", "团队", "tuánduì", "tim"),
            MatchPairItem("u132_s3_p2_q3_4", "庆祝", "qìngzhù", "merayakan")
        )
    ),

    Exercise(
        id = "u132_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menang / unggul",
        sentenceWithBlank = "胜 (________)",
        targetHanzi = "胜",
        targetPinyin = "shèng",
        correctAnswer = "sheng",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "a", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "胜"
    ),

    Exercise(
        id = "u132_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemenangan",
        sentenceWithBlank = "胜利 (________)",
        targetHanzi = "胜利",
        targetPinyin = "shènglì",
        correctAnswer = "shengli",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "l", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "胜利"
    ),

    Exercise(
        id = "u132_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 场 友谊赛 我们 队 以 三 比 一 险胜 对手",
        targetPinyin = "Zhè chǎng yǒuyìsài wǒmen duì yǐ sān bǐ yī xiǎnshèng duìshǒu",
        targetTranslation = "Dalam laga persahabatan ini, tim kami menang tipis tiga satu atas lawan.",
        options = listOf(
            "Dalam laga persahabatan ini, tim kami menang tipis tiga satu atas lawan.",
            "Dalam konser amal ini, panitia berhasil mengumpulkan dana bantuan untuk sekolah desa.",
            "Dalam rapat tahunan ini, perusahaan mengumumkan rencana pembukaan cabang baru.",
            "Dalam pameran buku ini, penerbit memberikan potongan harga khusus bagi pelajar."
        ),
        correctAnswer = "Dalam laga persahabatan ini, tim kami menang tipis tiga satu atas lawan.",
        audioToSpeak = "这场友谊赛我们队以三比一险胜对手。"
    ),

    Exercise(
        id = "u132_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 次 胜利 离不开 每 一 位 队员 的 默契 配合",
        targetPinyin = "Zhè cì shènglì líbukāi měi yí wèi duìyuán de mòqì pèihé",
        targetTranslation = "Kemenangan kali ini tidak lepas dari kerja sama kompak setiap anggota tim.",
        options = listOf(
            "Kemenangan kali ini tidak lepas dari kerja sama kompak setiap anggota tim.",
            "Perjalanan kali ini tidak lepas dari bantuan peta digital dan warga setempat.",
            "Masakan kali ini terasa lebih nikmat karena menggunakan rempah segar pilihan.",
            "Acara pembukaan kali ini berjalan lancar berkat persiapan panitia sejak pagi."
        ),
        correctAnswer = "Kemenangan kali ini tidak lepas dari kerja sama kompak setiap anggota tim.",
        audioToSpeak = "这次胜利离不开每一位队员的默契配合。"
    ),

    Exercise(
        id = "u132_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "全队 拥抱 在 一起 欢呼 庆祝 来之不易 的 胜利",
        targetPinyin = "Quánduì yōngbào zài yìqǐ huānhū qìngzhù láizhībúyì de shènglì",
        targetTranslation = "Seluruh tim berpelukan sambil bersorak merayakan kemenangan yang diraih dengan susah payah.",
        sentenceWithBlank = "Seluruh tim berpelukan sambil bersorak merayakan ________ yang diraih dengan susah payah.",
        options = listOf("kemenangan", "arena", "persik", "kantor"),
        correctAnswer = "kemenangan",
        audioToSpeak = "全队拥抱在一起欢呼庆祝来之不易的胜利。"
    ),

    Exercise(
        id = "u132_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemenangan sejati berasal dari ketekunan berlatih setiap hari.",
        targetHanzi = "胜利 属于 每天 坚持 努力 的 人",
        targetPinyin = "Shènglì shǔyú měitiān jiānchí nǔlì de rén",
        wordChips = listOf("胜利:Shènglì", "属于:shǔyú", "每天:měitiān", "坚持:jiānchí", "努力:nǔlì", "的:de", "人:rén"),
        correctAnswer = "胜利,属于,每天,坚持,努力,的,人",
        illustrationRes = 0,
        audioToSpeak = "胜利属于每天坚持努力的人。"
    ),

    Exercise(
        id = "u132_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus tetap tenang baik saat menang maupun saat kalah.",
        targetHanzi = "无论 胜 还是 败 都 要 保持 冷静",
        targetPinyin = "Wúlùn shèng háishì bài dōu yào bǎochí lěngjìng",
        wordChips = listOf("无论:Wúlùn", "胜:shèng", "还是:háishì", "败:bài", "都:dōu", "要:yào", "保持:bǎochí", "冷静:lěngjìng"),
        correctAnswer = "无论,胜,还是,败,都,要,保持,冷静",
        audioToSpeak = "无论胜还是败都要保持冷静。"
    )
)
