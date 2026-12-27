package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 132 (New HSK 5) — Stage 4: 熟练, 桃, 体现, 幸运
val bab132Stage4Part1Exercises = listOf(
    Exercise(
        id = "u132_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "熟练",
        targetPinyin = "shúliàn",
        targetTranslation = "terampil / mahir",
        correctAnswer = "terampil / mahir",
        audioToSpeak = "熟练",
        pictureOptions = listOf(
            PictureOption("u132_s4_p1_q1_o_1", "terampil / mahir", "", R.drawable.art_edu_study, true),
            PictureOption("u132_s4_p1_q1_o_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u132_s4_p1_q1_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u132_s4_p1_q1_o_4", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u132_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "桃",
        targetPinyin = "táo",
        targetTranslation = "buah persik",
        correctAnswer = "buah persik",
        audioToSpeak = "桃",
        pictureOptions = listOf(
            PictureOption("u132_s4_p1_q2_o_1", "buah persik", "", R.drawable.art_food_cake, true),
            PictureOption("u132_s4_p1_q2_o_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u132_s4_p1_q2_o_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u132_s4_p1_q2_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u132_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s4_p1_q3_1", "熟练", "shúliàn", "terampil / mahir"),
            MatchPairItem("u132_s4_p1_q3_2", "桃", "táo", "buah persik"),
            MatchPairItem("u132_s4_p1_q3_3", "动作", "dòngzuò", "gerakan"),
            MatchPairItem("u132_s4_p1_q3_4", "水果", "shuǐguǒ", "buah-buahan")
        )
    ),

    Exercise(
        id = "u132_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terampil / mahir",
        sentenceWithBlank = "熟练 (________)",
        targetHanzi = "熟练",
        targetPinyin = "shúliàn",
        correctAnswer = "shulian",
        keyboardKeys = listOf("s", "h", "u", "l", "i", "a", "n", "e", "o", "b", "d", "g"),
        audioToSpeak = "熟练"
    ),

    Exercise(
        id = "u132_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buah persik",
        sentenceWithBlank = "桃 (________)",
        targetHanzi = "桃",
        targetPinyin = "táo",
        correctAnswer = "tao",
        keyboardKeys = listOf("t", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "桃"
    ),

    Exercise(
        id = "u132_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "反复 练习 几 遍 后 她 的 运球 动作 越来越 熟练 了",
        targetPinyin = "Fǎnfù liànxí jǐ biàn hòu tā de yùnqiú dòngzuò yuèláiyuè shúliàn le",
        targetTranslation = "Setelah berlatih berulang kali, gerakan menggiring bolanya semakin terampil.",
        options = listOf(
            "Setelah berlatih berulang kali, gerakan menggiring bolanya semakin terampil.",
            "Setelah berjalan kaki cukup jauh, kami memutuskan istirahat di bangku taman.",
            "Setelah hujan turun semalaman, udara pagi di pegunungan terasa sangat sejuk.",
            "Setelah membaca resep dengan teliti, ia mulai menyiapkan bahan masakan di dapur."
        ),
        correctAnswer = "Setelah berlatih berulang kali, gerakan menggiring bolanya semakin terampil.",
        audioToSpeak = "反复练习几遍后她的运球动作越来越熟练了。"
    ),

    Exercise(
        id = "u132_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 刚 摘 下来 的 桃 又 甜 又 多汁 特别 好吃",
        targetPinyin = "Xiàtiān gāng zhāi xiàlái de táo yòu tián yòu duōzhī tèbié hǎochī",
        targetTranslation = "Buah persik yang baru dipetik di musim panas manis dan berair, sangat lezat.",
        options = listOf(
            "Buah persik yang baru dipetik di musim panas manis dan berair, sangat lezat.",
            "Kopi hangat yang baru diseduh di pagi hari harumnya langsung memenuhi ruangan.",
            "Jaket tebal yang baru dibeli kemarin terasa sangat hangat saat dipakai keluar.",
            "Buku cerita yang baru dipinjam dari perpustakaan itu sangat menarik untuk dibaca."
        ),
        correctAnswer = "Buah persik yang baru dipetik di musim panas manis dan berair, sangat lezat.",
        audioToSpeak = "夏天刚摘下来的桃又甜又多汁特别好吃。"
    ),

    Exercise(
        id = "u132_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 能 熟练 地 用 中英 双语 介绍 比赛 规则",
        targetPinyin = "Tā néng shúliàn de yòng ZhōngYīng shuāngyǔ jièshào bǐsài guīzé",
        targetTranslation = "Ia dapat menjelaskan aturan pertandingan secara terampil dalam dua bahasa.",
        sentenceWithBlank = "Ia dapat menjelaskan aturan pertandingan secara ________ dalam dua bahasa.",
        options = listOf("terampil", "beruntung", "lurus", "sengit"),
        correctAnswer = "terampil",
        audioToSpeak = "他能熟练地用中英双语介绍比赛规则。"
    ),

    Exercise(
        id = "u132_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nenek membeli beberapa buah persik segar di pasar pagi.",
        targetHanzi = "奶奶 在 早市 买 了 几 个 新鲜 桃",
        targetPinyin = "Nǎinai zài zǎoshì mǎi le jǐ gè xīnxiān táo",
        wordChips = listOf("奶奶:Nǎinai", "在:zài", "早市:zǎoshì", "买:mǎi", "了:le", "几:jǐ", "个:gè", "新鲜:xīnxiān", "桃:táo"),
        correctAnswer = "奶奶,在,早市,买,了,几,个,新鲜,桃",
        illustrationRes = 0,
        audioToSpeak = "奶奶在早市买了几个新鲜桃。"
    ),

    Exercise(
        id = "u132_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keterampilan memasaknya sudah sangat mahir berkat latihan rutin.",
        targetHanzi = "她 做菜 的 技术 已经 非常 熟练",
        targetPinyin = "Tā zuòcài de jìshù yǐjīng fēicháng shúliàn",
        wordChips = listOf("她:Tā", "做菜:zuòcài", "的:de", "技术:jìshù", "已经:yǐjīng", "非常:fēicháng", "熟练:shúliàn"),
        correctAnswer = "她,做菜,的,技术,已经,非常,熟练",
        audioToSpeak = "她做菜的技术已经非常熟练。"
    )
)

val bab132Stage4Part2Exercises = listOf(
    Exercise(
        id = "u132_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "体现",
        targetPinyin = "tǐxiàn",
        targetTranslation = "mencerminkan / mewujudkan",
        correctAnswer = "mencerminkan / mewujudkan",
        audioToSpeak = "体现",
        pictureOptions = listOf(
            PictureOption("u132_s4_p2_q1_o_1", "mencerminkan / mewujudkan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u132_s4_p2_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u132_s4_p2_q1_o_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u132_s4_p2_q1_o_4", "topi", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u132_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "幸运",
        targetPinyin = "xìngyùn",
        targetTranslation = "beruntung",
        correctAnswer = "beruntung",
        audioToSpeak = "幸运",
        pictureOptions = listOf(
            PictureOption("u132_s4_p2_q2_o_1", "beruntung", "", R.drawable.art_etq_gift, true),
            PictureOption("u132_s4_p2_q2_o_2", "sakit kepala", "", R.drawable.art_med_headache, false),
            PictureOption("u132_s4_p2_q2_o_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u132_s4_p2_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u132_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u132_s4_p2_q3_1", "体现", "tǐxiàn", "mencerminkan"),
            MatchPairItem("u132_s4_p2_q3_2", "幸运", "xìngyùn", "beruntung"),
            MatchPairItem("u132_s4_p2_q3_3", "精神", "jīngshén", "semangat"),
            MatchPairItem("u132_s4_p2_q3_4", "机会", "jīhuì", "kesempatan")
        )
    ),

    Exercise(
        id = "u132_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencerminkan / mewujudkan",
        sentenceWithBlank = "体现 (________)",
        targetHanzi = "体现",
        targetPinyin = "tǐxiàn",
        correctAnswer = "tixian",
        keyboardKeys = listOf("t", "i", "x", "a", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "体现"
    ),

    Exercise(
        id = "u132_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beruntung",
        sentenceWithBlank = "幸运 (________)",
        targetHanzi = "幸运",
        targetPinyin = "xìngyùn",
        correctAnswer = "xingyun",
        keyboardKeys = listOf("x", "i", "n", "g", "y", "u", "a", "e", "o", "b", "d", "h"),
        audioToSpeak = "幸运"
    ),

    Exercise(
        id = "u132_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 场 比赛 充分 体现 了 队员 们 永不 放弃 的 精神",
        targetPinyin = "Zhè chǎng bǐsài chōngfèn tǐxiàn le duìyuán men yǒngbù fàngqì de jīngshén",
        targetTranslation = "Pertandingan ini sepenuhnya mencerminkan semangat pantang menyerah para pemain.",
        options = listOf(
            "Pertandingan ini sepenuhnya mencerminkan semangat pantang menyerah para pemain.",
            "Perpustakaan ini menyediakan ruang baca yang nyaman bagi seluruh pengunjung.",
            "Kereta cepat ini menghubungkan dua kota besar hanya dalam waktu dua jam.",
            "Restoran ini menyajikan hidangan tradisional dengan bahan lokal berkualitas tinggi."
        ),
        correctAnswer = "Pertandingan ini sepenuhnya mencerminkan semangat pantang menyerah para pemain.",
        audioToSpeak = "这场比赛充分体现了队员们永不放弃的精神。"
    ),

    Exercise(
        id = "u132_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "能 结识 这么 多 志同道合 的 朋友 我 觉得 非常 幸运",
        targetPinyin = "Néng jiéshí zhème duō zhìtóngdàohé de péngyou wǒ juéde fēicháng xìngyùn",
        targetTranslation = "Bisa mengenal begitu banyak teman yang sejalan, saya merasa sangat beruntung.",
        options = listOf(
            "Bisa mengenal begitu banyak teman yang sejalan, saya merasa sangat beruntung.",
            "Bisa menyelesaikan laporan sebelum tenggat waktu membuat seluruh tim merasa lega.",
            "Bisa menikmati matahari terbenam di pantai adalah pengalaman liburan yang berkesan.",
            "Bisa memasak makanan sehat sendiri di rumah jauh lebih hemat dan higienis."
        ),
        correctAnswer = "Bisa mengenal begitu banyak teman yang sejalan, saya merasa sangat beruntung.",
        audioToSpeak = "能结识这么多志同道合的朋友我觉得非常幸运。"
    ),

    Exercise(
        id = "u132_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天 真是 太 幸运 了 刚 到 车站 车 就 来 了",
        targetPinyin = "Jīntiān zhēnshì tài xìngyùn le gāng dào chēzhàn chē jiù lái le",
        targetTranslation = "Hari ini sungguh sangat beruntung, baru sampai halte busnya langsung datang.",
        sentenceWithBlank = "Hari ini sungguh sangat ________, baru sampai halte busnya langsung datang.",
        options = listOf("beruntung", "terampil", "lurus", "mahal"),
        correctAnswer = "beruntung",
        audioToSpeak = "今天真是太幸运了刚到车站车就来了。"
    ),

    Exercise(
        id = "u132_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Detail kecil sering kali mencerminkan sikap profesional seseorang.",
        targetHanzi = "细节 往往 能 体现 一 个 人 的 态度",
        targetPinyin = "Xìjié wǎngwǎng néng tǐxiàn yí gè rén de tàidu",
        wordChips = listOf("细节:Xìjié", "往往:wǎngwǎng", "能:néng", "体现:tǐxiàn", "一:yí", "个:gè", "人:rén", "的:de", "态度:tàidu"),
        correctAnswer = "细节,往往,能,体现,一,个,人,的,态度",
        illustrationRes = 0,
        audioToSpeak = "细节往往能体现一个人的态度。"
    ),

    Exercise(
        id = "u132_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya merasa sangat beruntung bisa ikut dalam tim ini.",
        targetHanzi = "我 很 幸运 能 加入 这 个 团队",
        targetPinyin = "Wǒ hěn xìngyùn néng jiārù zhè gè tuánduì",
        wordChips = listOf("我:Wǒ", "很:hěn", "幸运:xìngyùn", "能:néng", "加入:jiārù", "这:zhè", "个:gè", "团队:tuánduì"),
        correctAnswer = "我,很,幸运,能,加入,这,个,团队",
        audioToSpeak = "我很幸运能加入这个团队。"
    )
)
