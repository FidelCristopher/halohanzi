package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 134 (New HSK 5) — Stage 3: 阶段, 近年来, 老百姓, 命
val bab134Stage3Part1Exercises = listOf(
    Exercise(
        id = "u134_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阶段",
        targetPinyin = "jiēduàn",
        targetTranslation = "tahap / fase",
        correctAnswer = "tahap / fase",
        audioToSpeak = "阶段",
        pictureOptions = listOf(
            PictureOption("u134_s3_p1_q1_o_1", "tahap / fase", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u134_s3_p1_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u134_s3_p1_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u134_s3_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u134_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "近年来",
        targetPinyin = "jìnniánlái",
        targetTranslation = "dalam beberapa tahun terakhir",
        correctAnswer = "dalam beberapa tahun terakhir",
        audioToSpeak = "近年来",
        pictureOptions = listOf(
            PictureOption("u134_s3_p1_q2_o_1", "dalam beberapa tahun terakhir", "", R.drawable.art_calendar_clock, true),
            PictureOption("u134_s3_p1_q2_o_2", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u134_s3_p1_q2_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u134_s3_p1_q2_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u134_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s3_p1_q3_1", "阶段", "jiēduàn", "tahap / fase"),
            MatchPairItem("u134_s3_p1_q3_2", "近年来", "jìnniánlái", "beberapa tahun terakhir"),
            MatchPairItem("u134_s3_p1_q3_3", "人生", "rénshēng", "kehidupan"),
            MatchPairItem("u134_s3_p1_q3_4", "变化", "biànhuà", "perubahan")
        )
    ),

    Exercise(
        id = "u134_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahap / fase",
        sentenceWithBlank = "阶段 (________)",
        targetHanzi = "阶段",
        targetPinyin = "jiēduàn",
        correctAnswer = "jieduan",
        keyboardKeys = listOf("j", "i", "e", "d", "u", "a", "n", "o", "b", "g", "h", "l"),
        audioToSpeak = "阶段"
    ),

    Exercise(
        id = "u134_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dalam beberapa tahun terakhir",
        sentenceWithBlank = "近年来 (________)",
        targetHanzi = "近年来",
        targetPinyin = "jìnniánlái",
        correctAnswer = "jinnianlai",
        keyboardKeys = listOf("j", "i", "n", "a", "l", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "近年来"
    ),

    Exercise(
        id = "u134_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "人生 的 每 个 阶段 都 有 值得 珍惜 的 风景",
        targetPinyin = "Rénshēng de měi gè jiēduàn dōu yǒu zhíde zhēnxī de fēngjǐng",
        targetTranslation = "Setiap tahap kehidupan memiliki keindahan tersendiri yang patut disyukuri.",
        options = listOf(
            "Setiap tahap kehidupan memiliki keindahan tersendiri yang patut disyukuri.",
            "Setiap sudut taman kota dilengkapi bangku kayu yang nyaman untuk beristirahat.",
            "Setiap kamar di hotel ini menghadap langsung ke arah pantai yang tenang.",
            "Setiap menu di restoran ini dimasak menggunakan bahan segar pilihan petani lokal."
        ),
        correctAnswer = "Setiap tahap kehidupan memiliki keindahan tersendiri yang patut disyukuri.",
        audioToSpeak = "人生的每个阶段都有值得珍惜的风景。"
    ),

    Exercise(
        id = "u134_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "近年来 越来越 多 年轻人 开始 重视 健康 饮食 和 锻炼",
        targetPinyin = "Jìnniánlái yuèláiyuè duō niánqīngrén kāishǐ zhòngshì jiànkāng yǐnshí hé duànliàn",
        targetTranslation = "Dalam beberapa tahun terakhir, makin banyak anak muda mulai mementingkan pola makan sehat dan olahraga.",
        options = listOf(
            "Dalam beberapa tahun terakhir, makin banyak anak muda mulai mementingkan pola makan sehat dan olahraga.",
            "Pada akhir pekan lalu, kami sekeluarga berkunjung ke rumah paman di luar kota.",
            "Menjelang musim dingin, toko pakaian mulai memajang mantel dan syal hangat.",
            "Di awal semester baru, para mahasiswa sibuk mendaftar kegiatan klub kampus."
        ),
        correctAnswer = "Dalam beberapa tahun terakhir, makin banyak anak muda mulai mementingkan pola makan sehat dan olahraga.",
        audioToSpeak = "近年来越来越多年轻人开始重视健康饮食和锻炼。"
    ),

    Exercise(
        id = "u134_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 项 科研 项目 目前 已经 进入 最后 的 测试 阶段",
        targetPinyin = "Zhè xiàng kēyán xiàngmù mùqián yǐjīng jìnrù zuìhòu de cèshì jiēduàn",
        targetTranslation = "Proyek penelitian ini saat ini sudah memasuki tahap pengujian terakhir.",
        sentenceWithBlank = "Proyek penelitian ini saat ini sudah memasuki ________ pengujian terakhir.",
        options = listOf("tahap", "nasib", "era", "usia"),
        correctAnswer = "tahap",
        audioToSpeak = "这项科研项目目前已经进入最后的测试阶段。"
    ),

    Exercise(
        id = "u134_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dalam beberapa tahun terakhir, transportasi umum di kota ini berkembang pesat.",
        targetHanzi = "近年来 这 座 城市 的 交通 发展 很 快",
        targetPinyin = "Jìnniánlái zhè zuò chéngshì de jiāotōng fāzhǎn hěn kuài",
        wordChips = listOf("近年来:Jìnniánlái", "这:zhè", "座:zuò", "城市:chéngshì", "的:de", "交通:jiāotōng", "发展:fāzhǎn", "很:hěn", "快:kuài"),
        correctAnswer = "近年来,这,座,城市,的,交通,发展,很,快",
        illustrationRes = 0,
        audioToSpeak = "近年来这座城市的交通发展很快。"
    ),

    Exercise(
        id = "u134_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masa remaja adalah tahap penting dalam pertumbuhan seseorang.",
        targetHanzi = "青少年 是 人生 成长 的 重要 阶段",
        targetPinyin = "Qīngshàonián shì rénshēng chéngzhǎng de zhòngyào jiēduàn",
        wordChips = listOf("青少年:Qīngshàonián", "是:shì", "人生:rénshēng", "成长:chéngzhǎng", "的:de", "重要:zhòngyào", "阶段:jiēduàn"),
        correctAnswer = "青少年,是,人生,成长,的,重要,阶段",
        audioToSpeak = "青少年是人生成长的重要阶段。"
    )
)

val bab134Stage3Part2Exercises = listOf(
    Exercise(
        id = "u134_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老百姓",
        targetPinyin = "lǎobǎixìng",
        targetTranslation = "rakyat biasa / masyarakat umum",
        correctAnswer = "rakyat biasa / masyarakat umum",
        audioToSpeak = "老百姓",
        pictureOptions = listOf(
            PictureOption("u134_s3_p2_q1_o_1", "rakyat biasa / masyarakat umum", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u134_s3_p2_q1_o_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u134_s3_p2_q1_o_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u134_s3_p2_q1_o_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u134_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "命",
        targetPinyin = "mìng",
        targetTranslation = "nyawa / nasib",
        correctAnswer = "nyawa / nasib",
        audioToSpeak = "命",
        pictureOptions = listOf(
            PictureOption("u134_s3_p2_q2_o_1", "nyawa / nasib", "", R.drawable.art_med_healthy, true),
            PictureOption("u134_s3_p2_q2_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u134_s3_p2_q2_o_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u134_s3_p2_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u134_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u134_s3_p2_q3_1", "老百姓", "lǎobǎixìng", "masyarakat umum"),
            MatchPairItem("u134_s3_p2_q3_2", "命", "mìng", "nyawa / nasib"),
            MatchPairItem("u134_s3_p2_q3_3", "生活", "shēnghuó", "kehidupan"),
            MatchPairItem("u134_s3_p2_q3_4", "珍惜", "zhēnxī", "menghargai")
        )
    ),

    Exercise(
        id = "u134_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rakyat biasa / masyarakat umum",
        sentenceWithBlank = "老百姓 (________)",
        targetHanzi = "老百姓",
        targetPinyin = "lǎobǎixìng",
        correctAnswer = "laobaixing",
        keyboardKeys = listOf("l", "a", "o", "b", "i", "x", "n", "g", "e", "u", "d", "h"),
        audioToSpeak = "老百姓"
    ),

    Exercise(
        id = "u134_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nyawa / nasib",
        sentenceWithBlank = "命 (________)",
        targetHanzi = "命",
        targetPinyin = "mìng",
        correctAnswer = "ming",
        keyboardKeys = listOf("m", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "命"
    ),

    Exercise(
        id = "u134_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 项 惠民 政策 让 普通 老百姓 的 日子 过得 更 舒心",
        targetPinyin = "Zhè xiàng huìmín zhèngcè ràng pǔtōng lǎobǎixìng de rìzi guòde gèng shūxīn",
        targetTranslation = "Kebijakan pro-rakyat ini membuat kehidupan masyarakat biasa terasa jauh lebih nyaman.",
        options = listOf(
            "Kebijakan pro-rakyat ini membuat kehidupan masyarakat biasa terasa jauh lebih nyaman.",
            "Pertunjukan musik klasik ini memukau seluruh penonton di gedung konser malam itu.",
            "Pembangunan jembatan baru ini mempercepat perjalanan antar desa di seberang sungai.",
            "Pameran kuliner tradisional ini memperkenalkan berbagai jajanan khas daerah."
        ),
        correctAnswer = "Kebijakan pro-rakyat ini membuat kehidupan masyarakat biasa terasa jauh lebih nyaman.",
        audioToSpeak = "这项惠民政策让普通老百姓的日子过得更舒心。"
    ),

    Exercise(
        id = "u134_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医生 精湛 的 医术 从 死神 手里 救 回 了 他 一 条 命",
        targetPinyin = "Yīshēng jīngzhàn de yīshù cóng sǐshén shǒulǐ jiù huí le tā yì tiáo mìng",
        targetTranslation = "Keahlian medis dokter yang luar biasa berhasil menyelamatkan nyawanya.",
        options = listOf(
            "Keahlian medis dokter yang luar biasa berhasil menyelamatkan nyawanya.",
            "Bimbingan guru yang sabar membantu seluruh siswa lulus ujian dengan nilai tinggi.",
            "Keterampilan koki yang handal membuat restoran kecil itu selalu ramai pengunjung.",
            "Semangat kerja sama tim membuat proyek besar itu selesai lebih cepat dari jadwal."
        ),
        correctAnswer = "Keahlian medis dokter yang luar biasa berhasil menyelamatkan nyawanya.",
        audioToSpeak = "医生精湛的医术从死神手里救回了他一条命。"
    ),

    Exercise(
        id = "u134_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "菜价 稳不稳定 是 老百姓 每天 最 关心 的 事 之一",
        targetPinyin = "Càijià wěnbuwěndìng shì lǎobǎixìng měitiān zuì guānxīn de shì zhīyī",
        targetTranslation = "Stabil tidaknya harga sayuran adalah salah satu hal yang paling diperhatikan masyarakat setiap hari.",
        sentenceWithBlank = "Stabil tidaknya harga sayuran adalah salah satu hal yang paling diperhatikan ________ setiap hari.",
        options = listOf("masyarakat", "pelatih", "wasit", "turis"),
        correctAnswer = "masyarakat",
        audioToSpeak = "菜价稳不稳定是老百姓每天最关心的事之一。"
    ),

    Exercise(
        id = "u134_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kesehatan dan keselamatan nyawa selalu menjadi yang paling utama.",
        targetHanzi = "任何 时候 生命 安全 都 是 第一位 的",
        targetPinyin = "Rènhé shíhou shēngmìng ānquán dōu shì dìyīwèi de",
        wordChips = listOf("任何:Rènhé", "时候:shíhou", "生命:shēngmìng", "安全:ānquán", "都:dōu", "是:shì", "第一位:dìyīwèi", "的:de"),
        correctAnswer = "任何,时候,生命,安全,都,是,第一位,的",
        illustrationRes = 0,
        audioToSpeak = "任何时候生命安全都是第一位的。"
    ),

    Exercise(
        id = "u134_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kehidupan masyarakat biasa kini semakin mudah dan sejahtera.",
        targetHanzi = "现在 老百姓 的 生活 越来越 方便 了",
        targetPinyin = "Xiànzài lǎobǎixìng de shēnghuó yuèláiyuè fāngbiàn le",
        wordChips = listOf("现在:Xiànzài", "老百姓:lǎobǎixìng", "的:de", "生活:shēnghuó", "越来越:yuèláiyuè", "方便:fāngbiàn", "了:le"),
        correctAnswer = "现在,老百姓,的,生活,越来越,方便,了",
        audioToSpeak = "现在老百姓的生活越来越方便了。"
    )
)
