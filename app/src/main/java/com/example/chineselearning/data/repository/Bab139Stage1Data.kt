package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 139 (New HSK 5) — Stage 1: 避免, 虫子, 宠物, 存在
val bab139Stage1Part1Exercises = listOf(
    Exercise(
        id = "u139_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "避免",
        targetPinyin = "bìmiǎn",
        targetTranslation = "menghindari",
        correctAnswer = "menghindari",
        audioToSpeak = "避免",
        pictureOptions = listOf(
            PictureOption("u139_s1_p1_q1_o_1", "menghindari", "", R.drawable.art_mod_wrong, true),
            PictureOption("u139_s1_p1_q1_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u139_s1_p1_q1_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u139_s1_p1_q1_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u139_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "虫子",
        targetPinyin = "chóngzi",
        targetTranslation = "serangga / ulat",
        correctAnswer = "serangga / ulat",
        audioToSpeak = "虫子",
        pictureOptions = listOf(
            PictureOption("u139_s1_p1_q2_o_1", "serangga / ulat", "", R.drawable.art_nature_bird, true),
            PictureOption("u139_s1_p1_q2_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u139_s1_p1_q2_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u139_s1_p1_q2_o_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u139_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s1_p1_q3_1", "避免", "bìmiǎn", "menghindari"),
            MatchPairItem("u139_s1_p1_q3_2", "虫子", "chóngzi", "serangga / ulat"),
            MatchPairItem("u139_s1_p1_q3_3", "打扰", "dǎrǎo", "mengganggu"),
            MatchPairItem("u139_s1_p1_q3_4", "草地", "cǎodì", "padang rumput")
        )
    ),

    Exercise(
        id = "u139_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghindari",
        sentenceWithBlank = "避免 (________)",
        targetHanzi = "避免",
        targetPinyin = "bìmiǎn",
        correctAnswer = "bimian",
        keyboardKeys = listOf("b", "i", "m", "a", "n", "e", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "避免"
    ),

    Exercise(
        id = "u139_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "serangga / ulat",
        sentenceWithBlank = "虫子 (________)",
        targetHanzi = "虫子",
        targetPinyin = "chóngzi",
        correctAnswer = "chongzi",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "z", "i", "a", "e", "u", "b", "d"),
        audioToSpeak = "虫子"
    ),

    Exercise(
        id = "u139_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 野生 动物 保护区 游览 时 要 尽量 避免 惊扰 动物",
        targetPinyin = "Zài yěshēng dòngwù bǎohùqū yóulǎn shí yào jǐnliàng bìmiǎn jīngrǎo dòngwù",
        targetTranslation = "Saat berkunjung ke kawasan suaka margasatwa, usahakan menghindari mengganggu satwa.",
        options = listOf(
            "Saat berkunjung ke kawasan suaka margasatwa, usahakan menghindari mengganggu satwa.",
            "Saat memasak makan malam di dapur, tambahkan sedikit garam agar rasanya pas.",
            "Saat menunggu kereta di peron, berdirilah dengan tertib di belakang garis kuning.",
            "Saat belajar di perpustakaan, letakkan ponsel dalam mode senyap agar tenang."
        ),
        correctAnswer = "Saat berkunjung ke kawasan suaka margasatwa, usahakan menghindari mengganggu satwa.",
        audioToSpeak = "在野生动物保护区游览时要尽量避免惊扰动物。"
    ),

    Exercise(
        id = "u139_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雨后 的 树林 里 经常 能 看到 各种 小 虫子 在 树叶 上 爬",
        targetPinyin = "Yǔhòu de shùlín lǐ jīngcháng néng kàndào gèzhǒng xiǎo chóngzi zài shùyè shàng pá",
        targetTranslation = "Di hutan setelah hujan sering terlihat berbagai serangga kecil merayap di atas dedaunan.",
        options = listOf(
            "Di hutan setelah hujan sering terlihat berbagai serangga kecil merayap di atas dedaunan.",
            "Di pusat kota pada malam hari lampu-lampu gedung menyala sangat terang dan indah.",
            "Di ruang kelas bahasa Mandarin para siswa berlatih percakapan berpasangan dengan antusias.",
            "Di pasar tradisional pagi ini banyak pedagang menjual buah segar hasil panen lokal."
        ),
        correctAnswer = "Di hutan setelah hujan sering terlihat berbagai serangga kecil merayap di atas dedaunan.",
        audioToSpeak = "雨后的树林里经常能看到各种小虫子在树叶上爬。"
    ),

    Exercise(
        id = "u139_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "出门 徒步 穿 长袖 衣服 可以 避免 被 蚊虫 叮咬",
        targetPinyin = "Chūmén túbù chuān chángxiù yīfu kěyǐ bìmiǎn bèi wénchóng dīngyǎo",
        targetTranslation = "Memakai baju lengan panjang saat mendaki dapat menghindari gigitan nyamuk dan serangga.",
        sentenceWithBlank = "Memakai baju lengan panjang saat mendaki dapat ________ gigitan nyamuk dan serangga.",
        options = listOf("menghindari", "menahan", "meninggal", "ada"),
        correctAnswer = "menghindari",
        audioToSpeak = "出门徒步穿长袖衣服可以避免被蚊虫叮咬。"
    ),

    Exercise(
        id = "u139_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Burung kecil itu sedang mencari serangga di atas rumput.",
        targetHanzi = "那 只 小鸟 正在 草地 上 找 虫子",
        targetPinyin = "Nà zhī xiǎoniǎo zhèngzài cǎodì shàng zhǎo chóngzi",
        wordChips = listOf("那:Nà", "只:zhī", "小鸟:xiǎoniǎo", "正在:zhèngzài", "草地:cǎodì", "上:shàng", "找:zhǎo", "虫子:chóngzi"),
        correctAnswer = "那,只,小鸟,正在,草地,上,找,虫子",
        illustrationRes = 0,
        audioToSpeak = "那只小鸟正在草地上找虫子。"
    ),

    Exercise(
        id = "u139_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus berhati-hati agar terhindar dari kesalahan yang sama.",
        targetHanzi = "我们 要 小心 避免 犯 同样 的 错误",
        targetPinyin = "Wǒmen yào xiǎoxīn bìmiǎn fàn tóngyàng de cuòwù",
        wordChips = listOf("我们:Wǒmen", "要:yào", "小心:xiǎoxīn", "避免:bìmiǎn", "犯:fàn", "同样:tóngyàng", "的:de", "错误:cuòwù"),
        correctAnswer = "我们,要,小心,避免,犯,同样,的,错误",
        audioToSpeak = "我们要小心避免犯同样的错误。"
    )
)

val bab139Stage1Part2Exercises = listOf(
    Exercise(
        id = "u139_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宠物",
        targetPinyin = "chǒngwù",
        targetTranslation = "hewan peliharaan",
        correctAnswer = "hewan peliharaan",
        audioToSpeak = "宠物",
        pictureOptions = listOf(
            PictureOption("u139_s1_p2_q1_o_1", "hewan peliharaan", "", R.drawable.art_fam_home, true),
            PictureOption("u139_s1_p2_q1_o_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u139_s1_p2_q1_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u139_s1_p2_q1_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u139_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "存在",
        targetPinyin = "cúnzài",
        targetTranslation = "ada / eksis",
        correctAnswer = "ada / eksis",
        audioToSpeak = "存在",
        pictureOptions = listOf(
            PictureOption("u139_s1_p2_q2_o_1", "ada / eksis", "", R.drawable.art_pos_in, true),
            PictureOption("u139_s1_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u139_s1_p2_q2_o_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u139_s1_p2_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u139_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s1_p2_q3_1", "宠物", "chǒngwù", "hewan peliharaan"),
            MatchPairItem("u139_s1_p2_q3_2", "存在", "cúnzài", "ada / eksis"),
            MatchPairItem("u139_s1_p2_q3_3", "照顾", "zhàogù", "merawat"),
            MatchPairItem("u139_s1_p2_q3_4", "自然界", "zìránjiè", "alam semesta")
        )
    ),

    Exercise(
        id = "u139_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hewan peliharaan",
        sentenceWithBlank = "宠物 (________)",
        targetHanzi = "宠物",
        targetPinyin = "chǒngwù",
        correctAnswer = "chongwu",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "w", "u", "a", "e", "i", "b", "d"),
        audioToSpeak = "宠物"
    ),

    Exercise(
        id = "u139_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ada / eksis",
        sentenceWithBlank = "存在 (________)",
        targetHanzi = "存在",
        targetPinyin = "cúnzài",
        correctAnswer = "cunzai",
        keyboardKeys = listOf("c", "u", "n", "z", "a", "i", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "存在"
    ),

    Exercise(
        id = "u139_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "养 宠物 不仅 能 带来 陪伴 也 需要 主人 细心 负责 地 照顾",
        targetPinyin = "Yǎng chǒngwù bùjǐn néng dàilái péibàn yě xūyào zhǔrén xìxīn fùzé de zhàogù",
        targetTranslation = "Memelihara hewan peliharaan tidak hanya membawa teman, tetapi juga butuh perawatan penuh tanggung jawab.",
        options = listOf(
            "Memelihara hewan peliharaan tidak hanya membawa teman, tetapi juga butuh perawatan penuh tanggung jawab.",
            "Memasak makanan sehat di rumah tidak hanya lebih hemat, tetapi juga lebih terjaga kebersihannya.",
            "Berolahraga ringan di pagi hari tidak hanya menyegarkan tubuh, tetapi juga meningkatkan fokus kerja.",
            "Membaca buku setiap malam tidak hanya menambah pengetahuan, tetapi juga menenangkan pikiran."
        ),
        correctAnswer = "Memelihara hewan peliharaan tidak hanya membawa teman, tetapi juga butuh perawatan penuh tanggung jawab.",
        audioToSpeak = "养宠物不仅能带来陪伴也需要主人细心负责地照顾。"
    ),

    Exercise(
        id = "u139_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "自然界 中 存在 着 许多 人类 尚未 发现 的 奇妙 物种",
        targetPinyin = "Zìránjiè zhōng cúnzài zhe xǔduō rénlèi shàngwèi fāxiàn de qímiào wùzhǒng",
        targetTranslation = "Di alam semesta terdapat banyak spesies menakjubkan yang belum ditemukan manusia.",
        options = listOf(
            "Di alam semesta terdapat banyak spesies menakjubkan yang belum ditemukan manusia.",
            "Di pusat perbelanjaan baru itu terdapat banyak kedai kopi dan toko buku modern.",
            "Di taman nasional itu terdapat jalur pejalan kaki yang ramah bagi keluarga.",
            "Di perpustakaan daerah itu terdapat ruang khusus untuk koleksi naskah kuno."
        ),
        correctAnswer = "Di alam semesta terdapat banyak spesies menakjubkan yang belum ditemukan manusia.",
        audioToSpeak = "自然界中存在着许多人类尚未发现的奇妙物种。"
    ),

    Exercise(
        id = "u139_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 家 咖啡馆 很 特别 欢迎 客人 带 自己 的 宠物 进来",
        targetPinyin = "Zhè jiā kāfēiguǎn hěn tèbié huānyíng kèrén dài zìjǐ de chǒngwù jìnlái",
        targetTranslation = "Kafe ini sangat unik, menyambut tamu membawa hewan peliharaan mereka masuk.",
        sentenceWithBlank = "Kafe ini sangat unik, menyambut tamu membawa ________ mereka masuk.",
        options = listOf("hewan peliharaan", "album foto", "celana jins", "fenomena"),
        correctAnswer = "hewan peliharaan",
        audioToSpeak = "这家咖啡馆很特别欢迎客人带自己的宠物进来。"
    ),

    Exercise(
        id = "u139_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apakah masalah kecil ini masih ada di dalam rencana kita?",
        targetHanzi = "这 个 计划 里 还 存在 什么 问题 吗",
        targetPinyin = "Zhè gè jìhuà lǐ hái cúnzài shénme wèntí ma",
        wordChips = listOf("这:Zhè", "个:gè", "计划:jìhuà", "里:lǐ", "还:hái", "存在:cúnzài", "什么:shénme", "问题:wèntí", "吗:ma"),
        correctAnswer = "这,个,计划,里,还,存在,什么,问题,吗",
        illustrationRes = 0,
        audioToSpeak = "这个计划里还存在什么问题吗。"
    ),

    Exercise(
        id = "u139_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kucing dan anjing adalah hewan peliharaan yang paling umum di rumah.",
        targetHanzi = "猫 和 狗 是 最 常见 的 家庭 宠物",
        targetPinyin = "Māo hé gǒu shì zuì chángjiàn de jiātíng chǒngwù",
        wordChips = listOf("猫:Māo", "和:hé", "狗:gǒu", "是:shì", "最:zuì", "常见:chángjiàn", "的:de", "家庭:jiātíng", "宠物:chǒngwù"),
        correctAnswer = "猫,和,狗,是,最,常见,的,家庭,宠物",
        audioToSpeak = "猫和狗是最常见的家庭宠物。"
    )
)
