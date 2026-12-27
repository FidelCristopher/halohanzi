package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 137 (New HSK 5) — Stage 4: 天上, 无限, 雾, 象征
val bab137Stage4Part1Exercises = listOf(
    Exercise(
        id = "u137_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "天上",
        targetPinyin = "tiānshàng",
        targetTranslation = "di langit / di angkasa",
        correctAnswer = "di langit / di angkasa",
        audioToSpeak = "天上",
        pictureOptions = listOf(
            PictureOption("u137_s4_p1_q1_o_1", "di langit / di angkasa", "", R.drawable.art_sun_morning, true),
            PictureOption("u137_s4_p1_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u137_s4_p1_q1_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u137_s4_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u137_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无限",
        targetPinyin = "wúxiàn",
        targetTranslation = "tak terbatas",
        correctAnswer = "tak terbatas",
        audioToSpeak = "无限",
        pictureOptions = listOf(
            PictureOption("u137_s4_p1_q2_o_1", "tak terbatas", "", R.drawable.art_gram_future, true),
            PictureOption("u137_s4_p1_q2_o_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u137_s4_p1_q2_o_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u137_s4_p1_q2_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u137_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s4_p1_q3_1", "天上", "tiānshàng", "di langit"),
            MatchPairItem("u137_s4_p1_q3_2", "无限", "wúxiàn", "tak terbatas"),
            MatchPairItem("u137_s4_p1_q3_3", "星星", "xīngxing", "bintang"),
            MatchPairItem("u137_s4_p1_q3_4", "可能", "kěnéng", "kemungkinan")
        )
    ),

    Exercise(
        id = "u137_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di langit / di angkasa",
        sentenceWithBlank = "天上 (________)",
        targetHanzi = "天上",
        targetPinyin = "tiānshàng",
        correctAnswer = "tianshang",
        keyboardKeys = listOf("t", "i", "a", "n", "s", "h", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "天上"
    ),

    Exercise(
        id = "u137_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tak terbatas",
        sentenceWithBlank = "无限 (________)",
        targetHanzi = "无限",
        targetPinyin = "wúxiàn",
        correctAnswer = "wuxian",
        keyboardKeys = listOf("w", "u", "x", "i", "a", "n", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "无限"
    ),

    Exercise(
        id = "u137_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中秋节 晚上 天上 的 月亮 又 圆 又 亮 像 银盘 一样",
        targetPinyin = "Zhōngqiūjié wǎnshang tiānshàng de yuèliang yòu yuán yòu liàng xiàng yínpán yíyàng",
        targetTranslation = "Malam Festival Pertengahan Musim Gugur, bulan di langit bulat dan terang seperti piring perak.",
        options = listOf(
            "Malam Festival Pertengahan Musim Gugur, bulan di langit bulat dan terang seperti piring perak.",
            "Pagi hari di pasar buah, mangga lokal yang baru dipetik harum dan manis sekali.",
            "Siang hari di ruang baca, suasana sangat tenang sehingga mudah berkonsentrasi belajar.",
            "Sore hari di tepi pantai, angin laut bertiup lembut membawa suasana santai."
        ),
        correctAnswer = "Malam Festival Pertengahan Musim Gugur, bulan di langit bulat dan terang seperti piring perak.",
        audioToSpeak = "中秋节晚上天上的月亮又圆又亮像银盘一样。"
    ),

    Exercise(
        id = "u137_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "广阔 的 宇宙 和 未知 的 自然 蕴藏 着 无限 的 奥秘",
        targetPinyin = "Guǎngkuò de yǔzhòu hé wèizhī de zìrán yùncáng zhe wúxiàn de àomì",
        targetTranslation = "Alam semesta yang luas dan alam yang belum terjelajahi menyimpan misteri tak terbatas.",
        options = listOf(
            "Alam semesta yang luas dan alam yang belum terjelajahi menyimpan misteri tak terbatas.",
            "Kebun sayur di belakang rumah menghasilkan tomat dan bayam segar setiap minggu.",
            "Jalur pendakian baru di taman nasional dilengkapi petunjuk arah yang sangat jelas.",
            "Bengkel sepeda di ujung jalan melayani perbaikan ringan dengan biaya terjangkau."
        ),
        correctAnswer = "Alam semesta yang luas dan alam yang belum terjelajahi menyimpan misteri tak terbatas.",
        audioToSpeak = "广阔的宇宙和未知的自然蕴藏着无限的奥秘。"
    ),

    Exercise(
        id = "u137_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "年轻 意味着 拥有 无限 的 可能 要 勇敢 追逐 梦想",
        targetPinyin = "Niánqīng yìwèizhe yōngyǒu wúxiàn de kěnéng yào yǒnggǎn zhuīzhú mèngxiǎng",
        targetTranslation = "Masa muda berarti memiliki kemungkinan tak terbatas, beranilah mengejar impian.",
        sentenceWithBlank = "Masa muda berarti memiliki kemungkinan ________, beranilah mengejar impian.",
        options = listOf("tak terbatas", "berkabut", "hujan deras", "digital"),
        correctAnswer = "tak terbatas",
        audioToSpeak = "年轻意味着拥有无限的可能要勇敢追逐梦想。"
    ),

    Exercise(
        id = "u137_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di langit tampak sekawanan burung sedang terbang menuju selatan.",
        targetHanzi = "天上 有 一 群 候鸟 飞往 南方",
        targetPinyin = "Tiānshàng yǒu yì qún hòuniǎo fēiwǎng nánfāng",
        wordChips = listOf("天上:Tiānshàng", "有:yǒu", "一:yì", "群:qún", "候鸟:hòuniǎo", "飞往:fēiwǎng", "南方:nánfāng"),
        correctAnswer = "天上,有,一,群,候鸟,飞往,南方",
        illustrationRes = 0,
        audioToSpeak = "天上有一群候鸟飞往南方。"
    ),

    Exercise(
        id = "u137_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keindahan pemandangan alam ini menghadirkan imajinasi tak terbatas.",
        targetHanzi = "这里 的 风光 带来 无限 遐想",
        targetPinyin = "Zhèlǐ de fēngguāng dàilái wúxiàn xiáxiǎng",
        wordChips = listOf("这里:Zhèlǐ", "的:de", "风光:fēngguāng", "带来:dàilái", "无限:wúxiàn", "遐想:xiáxiǎng"),
        correctAnswer = "这里,的,风光,带来,无限,遐想",
        audioToSpeak = "这里的风光带来无限遐想。"
    )
)

val bab137Stage4Part2Exercises = listOf(
    Exercise(
        id = "u137_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "雾",
        targetPinyin = "wù",
        targetTranslation = "kabut",
        correctAnswer = "kabut",
        audioToSpeak = "雾",
        pictureOptions = listOf(
            PictureOption("u137_s4_p2_q1_o_1", "kabut", "", R.drawable.art_weather_cold, true),
            PictureOption("u137_s4_p2_q1_o_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u137_s4_p2_q1_o_3", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u137_s4_p2_q1_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u137_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "象征",
        targetPinyin = "xiàngzhēng",
        targetTranslation = "melambangkan / simbol",
        correctAnswer = "melambangkan / simbol",
        audioToSpeak = "象征",
        pictureOptions = listOf(
            PictureOption("u137_s4_p2_q2_o_1", "melambangkan / simbol", "", R.drawable.art_etq_gift, true),
            PictureOption("u137_s4_p2_q2_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u137_s4_p2_q2_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u137_s4_p2_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u137_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u137_s4_p2_q3_1", "雾", "wù", "kabut"),
            MatchPairItem("u137_s4_p2_q3_2", "象征", "xiàngzhēng", "melambangkan"),
            MatchPairItem("u137_s4_p2_q3_3", "和平", "hépíng", "perdamaian"),
            MatchPairItem("u137_s4_p2_q3_4", "开车", "kāichē", "menyetir")
        )
    ),

    Exercise(
        id = "u137_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kabut",
        sentenceWithBlank = "雾 (________)",
        targetHanzi = "雾",
        targetPinyin = "wù",
        correctAnswer = "wu",
        keyboardKeys = listOf("w", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "雾"
    ),

    Exercise(
        id = "u137_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melambangkan / simbol",
        sentenceWithBlank = "象征 (________)",
        targetHanzi = "象征",
        targetPinyin = "xiàngzhēng",
        correctAnswer = "xiangzheng",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "z", "h", "e", "o", "u", "b", "d"),
        audioToSpeak = "象征"
    ),

    Exercise(
        id = "u137_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 早晨 起 了 大 雾 路上 开车 一定 要 开 雾灯 慢行",
        targetPinyin = "Jīntiān zǎochen qǐ le dà wù lùshàng kāichē yídìng yào kāi wùdēng mànxíng",
        targetTranslation = "Pagi ini turun kabut tebal, saat menyetir di jalan wajib menyalakan lampu kabut dan melaju pelan.",
        options = listOf(
            "Pagi ini turun kabut tebal, saat menyetir di jalan wajib menyalakan lampu kabut dan melaju pelan.",
            "Siang ini matahari bersinar cerah, ibu menjemur selimut tebal di halaman belakang.",
            "Malam ini ada pertunjukan musik gratis di alun-alun kota yang ramai pengunjung.",
            "Besok pagi sekolah mengadakan lomba melukis bertema lingkungan hidup di aula."
        ),
        correctAnswer = "Pagi ini turun kabut tebal, saat menyetir di jalan wajib menyalakan lampu kabut dan melaju pelan.",
        audioToSpeak = "今天早晨起了大雾路上开车一定要开雾灯慢行。"
    ),

    Exercise(
        id = "u137_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "洁白 的 鸽子 和 橄榄枝 往往 象征 着 世界 和平 与 友谊",
        targetPinyin = "Jiébái de gēzi hé gǎnlǎnzhī wǎngwǎng xiàngzhēng zhe shìjiè hépíng yǔ yǒuyì",
        targetTranslation = "Merpati putih dan ranting zaitun sering melambangkan perdamaian dan persahabatan dunia.",
        options = listOf(
            "Merpati putih dan ranting zaitun sering melambangkan perdamaian dan persahabatan dunia.",
            "Teh hangat dan kue manis ini disiapkan khusus untuk menyambut tamu dari jauh.",
            "Peta wisata dan brosur jadwal bus tersedia gratis di meja informasi stasiun.",
            "Jaket antiangin dan sepatu gunung sangat penting saat mendaki di musim dingin."
        ),
        correctAnswer = "Merpati putih dan ranting zaitun sering melambangkan perdamaian dan persahabatan dunia.",
        audioToSpeak = "洁白的鸽子和橄榄枝往往象征着世界和平与友谊。"
    ),

    Exercise(
        id = "u137_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "在 很多 文化 中 红色 象征 着 喜庆 热情 与 好运",
        targetPinyin = "Zài hěnduō wénhuà zhōng hóngsè xiàngzhēng zhe xǐqìng rèqíng yǔ hǎoyùn",
        targetTranslation = "Dalam banyak budaya, warna merah melambangkan sukacita, semangat, dan keberuntungan.",
        sentenceWithBlank = "Dalam banyak budaya, warna merah ________ sukacita, semangat, dan keberuntungan.",
        options = listOf("melambangkan", "menunggu", "masuk angin", "menghangat"),
        correctAnswer = "melambangkan",
        audioToSpeak = "在很多文化中红色象征着喜庆热情与好运。"
    ),

    Exercise(
        id = "u137_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah matahari terbit, kabut pagi perlahan mulai menghilang.",
        targetHanzi = "太阳 出来 后 早晨 的 雾 渐渐 散 了",
        targetPinyin = "Tàiyáng chūlái hòu zǎochen de wù jiànjiàn sàn le",
        wordChips = listOf("太阳:Tàiyáng", "出来:chūlái", "后:hòu", "早晨:zǎochen", "的:de", "雾:wù", "渐渐:jiànjiàn", "散:sàn", "了:le"),
        correctAnswer = "太阳,出来,后,早晨,的,雾,渐渐,散,了",
        illustrationRes = 0,
        audioToSpeak = "太阳出来后早晨的雾渐渐散了。"
    ),

    Exercise(
        id = "u137_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pohon pinus yang selalu hijau melambangkan keteguhan hati.",
        targetHanzi = "常青 的 松树 象征 着 坚强 的 意志",
        targetPinyin = "Chángqīng de sōngshù xiàngzhēng zhe jiānqiáng de yìzhì",
        wordChips = listOf("常青:Chángqīng", "的:de", "松树:sōngshù", "象征:xiàngzhēng", "着:zhe", "坚强:jiānqiáng", "的:de", "意志:yìzhì"),
        correctAnswer = "常青,的,松树,象征,着,坚强,的,意志",
        audioToSpeak = "常青的松树象征着坚强的意志。"
    )
)
