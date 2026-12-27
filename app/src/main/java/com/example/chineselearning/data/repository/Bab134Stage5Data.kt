package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 134 (New HSK 5) — Stage 5: 生长, 延长, 一代, 悠久
val bab134Stage5Part1Exercises = listOf(
    Exercise(
        id = "u134_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生长",
        targetPinyin = "shēngzhǎng",
        targetTranslation = "tumbuh (tanaman/makhluk)",
        correctAnswer = "tumbuh (tanaman/makhluk)",
        audioToSpeak = "生长",
        pictureOptions = listOf(
            PictureOption("u134_s5_p1_q1_o_1", "tumbuh (tanaman/makhluk)", "", R.drawable.art_nature_flower, true),
            PictureOption("u134_s5_p1_q1_o_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u134_s5_p1_q1_o_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u134_s5_p1_q1_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u134_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "延长",
        targetPinyin = "yáncháng",
        targetTranslation = "memperpanjang",
        correctAnswer = "memperpanjang",
        audioToSpeak = "延长",
        pictureOptions = listOf(
            PictureOption("u134_s5_p1_q2_o_1", "memperpanjang", "", R.drawable.art_time_clock, true),
            PictureOption("u134_s5_p1_q2_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u134_s5_p1_q2_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u134_s5_p1_q2_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u134_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s5_p1_q3_1", "生长", "shēngzhǎng", "tumbuh"),
            MatchPairItem("u134_s5_p1_q3_2", "延长", "yáncháng", "memperpanjang"),
            MatchPairItem("u134_s5_p1_q3_3", "阳光", "yángguāng", "sinar matahari"),
            MatchPairItem("u134_s5_p1_q3_4", "时间", "shíjiān", "waktu")
        )
    ),

    Exercise(
        id = "u134_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tumbuh (tanaman/makhluk)",
        sentenceWithBlank = "生长 (________)",
        targetHanzi = "生长",
        targetPinyin = "shēngzhǎng",
        correctAnswer = "shengzhang",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "z", "a", "i", "o", "u", "b", "d"),
        audioToSpeak = "生长"
    ),

    Exercise(
        id = "u134_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperpanjang",
        sentenceWithBlank = "延长 (________)",
        targetHanzi = "延长",
        targetPinyin = "yáncháng",
        correctAnswer = "yanchang",
        keyboardKeys = listOf("y", "a", "n", "c", "h", "g", "e", "i", "o", "u", "b", "d"),
        audioToSpeak = "延长"
    ),

    Exercise(
        id = "u134_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 种 植物 喜欢 温暖 湿润 的 气候 生长 得 特别 茂盛",
        targetPinyin = "Zhè zhǒng zhíwù xǐhuan wēnnuǎn shīrùn de qìhòu shēngzhǎng de tèbié màoshèng",
        targetTranslation = "Tanaman jenis ini menyukai iklim hangat dan lembap sehingga tumbuh sangat subur.",
        options = listOf(
            "Tanaman jenis ini menyukai iklim hangat dan lembap sehingga tumbuh sangat subur.",
            "Sepatu olahraga jenis ini sangat ringan sehingga nyaman dipakai berlari jauh.",
            "Teh hijau jenis ini memiliki aroma segar yang cocok diminum saat sore hari.",
            "Kereta cepat jenis ini melaju stabil tanpa suara bising di dalam gerbong."
        ),
        correctAnswer = "Tanaman jenis ini menyukai iklim hangat dan lembap sehingga tumbuh sangat subur.",
        audioToSpeak = "这种植物喜欢温暖湿润的气候生长得特别茂盛。"
    ),

    Exercise(
        id = "u134_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 方便 上班族 博物馆 决定 周末 延长 开放 两 小时",
        targetPinyin = "Wèile fāngbiàn shàngbānzú bówùguǎn juédìng zhōumò yáncháng kāifàng liǎng xiǎoshí",
        targetTranslation = "Demi memudahkan pekerja kantoran, museum memutuskan memperpanjang jam buka dua jam saat akhir pekan.",
        options = listOf(
            "Demi memudahkan pekerja kantoran, museum memutuskan memperpanjang jam buka dua jam saat akhir pekan.",
            "Demi menjaga kebersihan taman, pengelola menambah tempat sampah di setiap jalur.",
            "Demi menyambut musim liburan, stasiun kereta menambah beberapa jadwal keberangkatan.",
            "Demi menghemat listrik, kantor ini mengganti seluruh lampu dengan lampu hemat energi."
        ),
        correctAnswer = "Demi memudahkan pekerja kantoran, museum memutuskan memperpanjang jam buka dua jam saat akhir pekan.",
        audioToSpeak = "为了方便上班族博物馆决定周末延长开放两小时。"
    ),

    Exercise(
        id = "u134_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "合理 饮食 与 规律 运动 有助于 延长 人类 的 健康 寿命",
        targetPinyin = "Hélǐ yǐnshí yǔ guīlǜ yùndòng yǒuzhùyú yáncháng rénlèi de jiànkāng shòumìng",
        targetTranslation = "Pola makan seimbang dan olahraga teratur membantu memperpanjang usia sehat manusia.",
        sentenceWithBlank = "Pola makan seimbang dan olahraga teratur membantu ________ usia sehat manusia.",
        options = listOf("memperpanjang", "menyiram", "membilas", "menunggu"),
        correctAnswer = "memperpanjang",
        audioToSpeak = "合理饮食与规律运动有助于延长人类的健康寿命。"
    ),

    Exercise(
        id = "u134_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bambu tumbuh sangat cepat setelah turun hujan di musim semi.",
        targetHanzi = "春雨 过后 竹子 生长 得 非常 快",
        targetPinyin = "Chūnyǔ guòhòu zhúzi shēngzhǎng de fēicháng kuài",
        wordChips = listOf("春雨:Chūnyǔ", "过后:guòhòu", "竹子:zhúzi", "生长:shēngzhǎng", "得:de", "非常:fēicháng", "快:kuài"),
        correctAnswer = "春雨,过后,竹子,生长,得,非常,快",
        illustrationRes = 0,
        audioToSpeak = "春雨过后竹子生长得非常快。"
    ),

    Exercise(
        id = "u134_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pameran seni ini diperpanjang satu minggu lagi karena antusiasme pengunjung.",
        targetHanzi = "画展 的 开放 时间 延长 了 一 周",
        targetPinyin = "Huàzhǎn de kāifàng shíjiān yáncháng le yì zhōu",
        wordChips = listOf("画展:Huàzhǎn", "的:de", "开放:kāifàng", "时间:shíjiān", "延长:yáncháng", "了:le", "一:yì", "周:zhōu"),
        correctAnswer = "画展,的,开放,时间,延长,了,一,周",
        audioToSpeak = "画展的开放时间延长了一周。"
    )
)

val bab134Stage5Part2Exercises = listOf(
    Exercise(
        id = "u134_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一代",
        targetPinyin = "yídài",
        targetTranslation = "satu generasi",
        correctAnswer = "satu generasi",
        audioToSpeak = "一代",
        pictureOptions = listOf(
            PictureOption("u134_s5_p2_q1_o_1", "satu generasi", "", R.drawable.art_two_friends, true),
            PictureOption("u134_s5_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u134_s5_p2_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u134_s5_p2_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u134_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "悠久",
        targetPinyin = "yōujiǔ",
        targetTranslation = "bersejarah panjang / kuno",
        correctAnswer = "bersejarah panjang / kuno",
        audioToSpeak = "悠久",
        pictureOptions = listOf(
            PictureOption("u134_s5_p2_q2_o_1", "bersejarah panjang / kuno", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u134_s5_p2_q2_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u134_s5_p2_q2_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u134_s5_p2_q2_o_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u134_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s5_p2_q3_1", "一代", "yídài", "satu generasi"),
            MatchPairItem("u134_s5_p2_q3_2", "悠久", "yōujiǔ", "bersejarah panjang"),
            MatchPairItem("u134_s5_p2_q3_3", "文化", "wénhuà", "budaya"),
            MatchPairItem("u134_s5_p2_q3_4", "传承", "chuánchéng", "mewariskan")
        )
    ),

    Exercise(
        id = "u134_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "satu generasi",
        sentenceWithBlank = "一代 (________)",
        targetHanzi = "一代",
        targetPinyin = "yídài",
        correctAnswer = "yidai",
        keyboardKeys = listOf("y", "i", "d", "a", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "一代"
    ),

    Exercise(
        id = "u134_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersejarah panjang / kuno",
        sentenceWithBlank = "悠久 (________)",
        targetHanzi = "悠久",
        targetPinyin = "yōujiǔ",
        correctAnswer = "youjiu",
        keyboardKeys = listOf("y", "o", "u", "j", "i", "a", "e", "b", "d", "g", "h", "l"),
        audioToSpeak = "悠久"
    ),

    Exercise(
        id = "u134_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "年轻 一代 思维 活跃 善于 运用 新 科技 解决 问题",
        targetPinyin = "Niánqīng yídài sīwéi huóyuè shànyú yùnyòng xīn kējì jiějué wèntí",
        targetTranslation = "Generasi muda berpikiran dinamis dan pandai memanfaatkan teknologi baru untuk memecahkan masalah.",
        options = listOf(
            "Generasi muda berpikiran dinamis dan pandai memanfaatkan teknologi baru untuk memecahkan masalah.",
            "Pengunjung museum mendengarkan penjelasan pemandu dengan penuh perhatian di ruang pamer.",
            "Warga setempat menyambut tamu wisata dengan jamuan teh hangat dan buah segar.",
            "Para atlet berlatih rutin di stadion setiap pagi demi menghadapi kejuaraan nasional."
        ),
        correctAnswer = "Generasi muda berpikiran dinamis dan pandai memanfaatkan teknologi baru untuk memecahkan masalah.",
        audioToSpeak = "年轻一代思维活跃善于运用新科技解决问题。"
    ),

    Exercise(
        id = "u134_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 古城 拥有 悠久 的 历史 和 丰富 的 传统 文化",
        targetPinyin = "Zhè zuò gǔchéng yōngyǒu yōujiǔ de lìshǐ hé fēngfù de chuántǒng wénhuà",
        targetTranslation = "Kota tua ini memiliki sejarah yang panjang dan budaya tradisional yang kaya.",
        options = listOf(
            "Kota tua ini memiliki sejarah yang panjang dan budaya tradisional yang kaya.",
            "Gedung baru ini memiliki ruang rapat yang luas dan fasilitas olahraga lengkap.",
            "Pasar malam ini menjual aneka jajanan lokal serta kerajinan tangan unik.",
            "Taman nasional ini menjadi habitat alami bagi ratusan jenis burung langka."
        ),
        correctAnswer = "Kota tua ini memiliki sejarah yang panjang dan budaya tradisional yang kaya.",
        audioToSpeak = "这座古城拥有悠久的历史和丰富的传统文化。"
    ),

    Exercise(
        id = "u134_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "中国 的 茶 文化 历史 悠久 至今 仍 深受 人们 喜爱",
        targetPinyin = "Zhōngguó de chá wénhuà lìshǐ yōujiǔ zhìjīn réng shēnshòu rénmen xǐài",
        targetTranslation = "Budaya teh Tiongkok memiliki sejarah yang panjang dan hingga kini masih sangat digemari.",
        sentenceWithBlank = "Budaya teh Tiongkok memiliki sejarah yang ________ dan hingga kini masih sangat digemari.",
        options = listOf("panjang", "matang", "mahir", "dewasa"),
        correctAnswer = "panjang",
        audioToSpeak = "中国的茶文化历史悠久至今仍深受人们喜爱。"
    ),

    Exercise(
        id = "u134_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tradisi baik ini telah diwariskan dari generasi ke generasi.",
        targetHanzi = "这 个 传统 一代 一代 传承 下来",
        targetPinyin = "Zhè gè chuántǒng yídài yídài chuánchéng xiàlái",
        wordChips = listOf("这:Zhè", "个:gè", "传统:chuántǒng", "一代:yídài", "一代:yídài", "传承:chuánchéng", "下来:xiàlái"),
        correctAnswer = "这,个,传统,一代,一代,传承,下来",
        illustrationRes = 0,
        audioToSpeak = "这个传统一代一代传承下来。"
    ),

    Exercise(
        id = "u134_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Universitas ini memiliki sejarah berdirinya yang sangat panjang.",
        targetHanzi = "这 所 大学 有着 悠久 的 办学 历史",
        targetPinyin = "Zhè suǒ dàxué yǒuzhe yōujiǔ de bànxué lìshǐ",
        wordChips = listOf("这:Zhè", "所:suǒ", "大学:dàxué", "有着:yǒuzhe", "悠久:yōujiǔ", "的:de", "办学:bànxué", "历史:lìshǐ"),
        correctAnswer = "这,所,大学,有着,悠久,的,办学,历史",
        audioToSpeak = "这所大学有着悠久的办学历史。"
    )
)
