package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 119 (New HSK 5) — Stage 5: 炸, 煮, 主食, 主席
val bab119Stage5Part1Exercises = listOf(
    Exercise(
        id = "u119_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "炸",
        targetPinyin = "zhá",
        targetTranslation = "menggoreng rendam",
        correctAnswer = "menggoreng rendam",
        audioToSpeak = "炸",
        pictureOptions = listOf(
            PictureOption("u119_s5_p1_q1_o_1", "menggoreng rendam", "", R.drawable.art_action_eat, true),
            PictureOption("u119_s5_p1_q1_o_2", "minum teh", "", R.drawable.art_food_tea, false),
            PictureOption("u119_s5_p1_q1_o_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u119_s5_p1_q1_o_4", "mandi", "", R.drawable.art_clean_bath, false)
        )
    ),

    Exercise(
        id = "u119_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "煮",
        targetPinyin = "zhǔ",
        targetTranslation = "merebus",
        correctAnswer = "merebus",
        audioToSpeak = "煮",
        pictureOptions = listOf(
            PictureOption("u119_s5_p1_q2_o_1", "merebus", "", R.drawable.art_food_noodles, true),
            PictureOption("u119_s5_p1_q2_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u119_s5_p1_q2_o_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u119_s5_p1_q2_o_4", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u119_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s5_p1_q3_1", "炸", "zhá", "menggoreng rendam"),
            MatchPairItem("u119_s5_p1_q3_2", "煮", "zhǔ", "merebus"),
            MatchPairItem("u119_s5_p1_q3_3", "饺子", "jiǎozi", "pangsit / jiaozi"),
            MatchPairItem("u119_s5_p1_q3_4", "香脆", "xiāngcuì", "renyah harum")
        )
    ),

    Exercise(
        id = "u119_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggoreng rendam",
        sentenceWithBlank = "炸 (________)",
        targetHanzi = "炸",
        targetPinyin = "zhá",
        correctAnswer = "zha",
        keyboardKeys = listOf("z", "h", "a", "e", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "炸"
    ),

    Exercise(
        id = "u119_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merebus",
        sentenceWithBlank = "煮 (________)",
        targetHanzi = "煮",
        targetPinyin = "zhǔ",
        correctAnswer = "zhu",
        keyboardKeys = listOf("z", "h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "煮"
    ),

    Exercise(
        id = "u119_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "油 炸 食品 虽然 香脆 可口 但 平时 要 少 吃",
        targetPinyin = "Yóu zhá shípǐn suīrán xiāngcuì kěkǒu dàn píngshí yào shǎo chī",
        targetTranslation = "Makanan yang digoreng rendam memang renyah dan enak, tetapi sehari-hari sebaiknya dikurangi.",
        options = listOf(
            "Makanan yang digoreng rendam memang renyah dan enak, tetapi sehari-hari sebaiknya dikurangi.",
            "Sayuran segar yang dikukus memang sederhana, tetapi gizinya tetap terjaga utuh.",
            "Buah-buahan musiman yang dibeli di pasar memang murah, tetapi rasanya sangat manis.",
            "Minuman hangat yang diseduh di rumah memang praktis, tetapi jauh lebih higienis."
        ),
        correctAnswer = "Makanan yang digoreng rendam memang renyah dan enak, tetapi sehari-hari sebaiknya dikurangi.",
        audioToSpeak = "油炸食品虽然香脆可口但平时要少吃。"
    ),

    Exercise(
        id = "u119_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "水 烧开 之后 再 把 饺子 下 进 锅 里 煮",
        targetPinyin = "Shuǐ shāokāi zhīhòu zài bǎ jiǎozi xià jìn guō lǐ zhǔ",
        targetTranslation = "Setelah air mendidih, barulah masukkan pangsit ke dalam panci untuk direbus.",
        options = listOf(
            "Setelah air mendidih, barulah masukkan pangsit ke dalam panci untuk direbus.",
            "Setelah minyak panas, barulah masukkan irisan bawang ke dalam wajan.",
            "Setelah adonan mengembang, barulah panggang roti di dalam oven.",
            "Setelah sayuran dicuci bersih, barulah potong kecil di atas talenan."
        ),
        correctAnswer = "Setelah air mendidih, barulah masukkan pangsit ke dalam panci untuk direbus.",
        audioToSpeak = "水烧开之后再把饺子下进锅里煮。"
    ),

    Exercise(
        id = "u119_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "晚上 我 自己 在家 煮 了 一 碗 热乎乎 的 鸡蛋面",
        targetPinyin = "Wǎnshang wǒ zìjǐ zàijiā zhǔ le yì wǎn rèhūhū de jīdànmiàn",
        targetTranslation = "Malam ini saya sendiri merebus semangkuk mi telur hangat di rumah.",
        sentenceWithBlank = "Malam ini saya sendiri ________ semangkuk mi telur hangat di rumah.",
        options = listOf("merebus", "mengirim", "mengukur", "menutup"),
        correctAnswer = "merebus",
        audioToSpeak = "晚上我自己在家煮了一碗热乎乎的鸡蛋面。"
    ),

    Exercise(
        id = "u119_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nenek sedang menggoreng lumpia renyah di dapur untuk acara keluarga.",
        targetHanzi = "奶奶 正在 炸 香脆 的 春卷",
        targetPinyin = "Nǎinai zhèngzài zhá xiāngcuì de chūnjuǎn",
        wordChips = listOf("奶奶:Nǎinai", "正在:zhèngzài", "炸:zhá", "香脆:xiāngcuì", "的:de", "春卷:chūnjuǎn"),
        correctAnswer = "奶奶,正在,炸,香脆,的,春卷",
        illustrationRes = 0,
        audioToSpeak = "奶奶正在炸香脆的春卷。"
    ),

    Exercise(
        id = "u119_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayah merebus sepoci sup jagung hangat untuk makan malam.",
        targetHanzi = "爸爸 煮 了 一 锅 热汤",
        targetPinyin = "Bàba zhǔ le yì guō rètāng",
        wordChips = listOf("爸爸:Bàba", "煮:zhǔ", "了:le", "一:yì", "锅:guō", "热汤:rètāng"),
        correctAnswer = "爸爸,煮,了,一,锅,热汤",
        audioToSpeak = "爸爸煮了一锅热汤。"
    )
)

val bab119Stage5Part2Exercises = listOf(
    Exercise(
        id = "u119_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主食",
        targetPinyin = "zhǔshí",
        targetTranslation = "makanan pokok",
        correctAnswer = "makanan pokok",
        audioToSpeak = "主食",
        pictureOptions = listOf(
            PictureOption("u119_s5_p2_q1_o_1", "makanan pokok", "", R.drawable.art_food_rice, true),
            PictureOption("u119_s5_p2_q1_o_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u119_s5_p2_q1_o_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u119_s5_p2_q1_o_4", "pakaian", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u119_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主席",
        targetPinyin = "zhǔxí",
        targetTranslation = "ketua",
        correctAnswer = "ketua",
        audioToSpeak = "主席",
        pictureOptions = listOf(
            PictureOption("u119_s5_p2_q2_o_1", "ketua", "", R.drawable.art_work_gentleman, true),
            PictureOption("u119_s5_p2_q2_o_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u119_s5_p2_q2_o_3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u119_s5_p2_q2_o_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),

    Exercise(
        id = "u119_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u119_s5_p2_q3_1", "主食", "zhǔshí", "makanan pokok"),
            MatchPairItem("u119_s5_p2_q3_2", "主席", "zhǔxí", "ketua"),
            MatchPairItem("u119_s5_p2_q3_3", "米饭", "mǐfàn", "nasi"),
            MatchPairItem("u119_s5_p2_q3_4", "致辞", "zhìcí", "berpidato sambutan")
        )
    ),

    Exercise(
        id = "u119_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makanan pokok",
        sentenceWithBlank = "主食 (________)",
        targetHanzi = "主食",
        targetPinyin = "zhǔshí",
        correctAnswer = "zhushi",
        keyboardKeys = listOf("z", "h", "u", "s", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "主食"
    ),

    Exercise(
        id = "u119_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ketua",
        sentenceWithBlank = "主席 (________)",
        targetHanzi = "主席",
        targetPinyin = "zhǔxí",
        correctAnswer = "zhuxi",
        keyboardKeys = listOf("z", "h", "u", "x", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "主席"
    ),

    Exercise(
        id = "u119_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "南方人 多 以 米饭 为 主食 北方人 则 爱 吃 面食",
        targetPinyin = "Nánfāngrén duō yǐ mǐfàn wéi zhǔshí běifāngrén zé ài chī miànshí",
        targetTranslation = "Penduduk selatan umumnya menjadikan nasi sebagai makanan pokok, sedangkan utara gemar olahan tepung.",
        options = listOf(
            "Penduduk selatan umumnya menjadikan nasi sebagai makanan pokok, sedangkan utara gemar olahan tepung.",
            "Penduduk pesisir umumnya gemar hidangan laut, sedangkan pegunungan kaya hasil kebun.",
            "Pelajar pagi umumnya belajar di perpustakaan, sedangkan sore berolahraga di lapangan.",
            "Wisatawan musim semi umumnya menikmati taman bunga, sedangkan musim dingin bermain ski."
        ),
        correctAnswer = "Penduduk selatan umumnya menjadikan nasi sebagai makanan pokok, sedangkan utara gemar olahan tepung.",
        audioToSpeak = "南方人多以米饭为主食北方人则爱吃面食。"
    ),

    Exercise(
        id = "u119_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "会议 开始 时 协会 主席 发表 了 热情 洋溢 的 致辞",
        targetPinyin = "Huìyì kāishǐ shí xiéhuì zhǔxí fābiǎo le rèqíng yángyì de zhìcí",
        targetTranslation = "Saat rapat dimulai, ketua asosiasi menyampaikan pidato sambutan yang penuh semangat.",
        options = listOf(
            "Saat rapat dimulai, ketua asosiasi menyampaikan pidato sambutan yang penuh semangat.",
            "Saat pameran dibuka, kurator galeri menjelaskan makna setiap lukisan di ruangan.",
            "Saat seminar berakhir, panitia membagikan sertifikat kepada seluruh peserta hadir.",
            "Saat jamuan dimulai, pembawa acara mempersilakan para tamu menikmati hidangan."
        ),
        correctAnswer = "Saat rapat dimulai, ketua asosiasi menyampaikan pidato sambutan yang penuh semangat.",
        audioToSpeak = "会议开始时协会主席发表了热情洋溢的致辞。"
    ),

    Exercise(
        id = "u119_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "减肥 期间 也 不 能 完全 不 吃 主食",
        targetPinyin = "Jiǎnféi qījiān yě bù néng wánquán bù chī zhǔshí",
        targetTranslation = "Selama masa diet pun tidak boleh sama sekali berhenti makan makanan pokok.",
        sentenceWithBlank = "Selama masa diet pun tidak boleh sama sekali berhenti makan ________.",
        options = listOf("makanan pokok", "bunga mawar", "nasi kotak", "kantor pos"),
        correctAnswer = "makanan pokok",
        audioToSpeak = "减肥期间也不能完全不吃主食。"
    ),

    Exercise(
        id = "u119_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ketua panitia mengucapkan terima kasih atas kehadiran semua tamu.",
        targetHanzi = "大会 主席 感谢 各位 的 到来",
        targetPinyin = "Dàhuì zhǔxí gǎnxiè gèwèi de dàolái",
        wordChips = listOf("大会:Dàhuì", "主席:zhǔxí", "感谢:gǎnxiè", "各位:gèwèi", "的:de", "到来:dàolái"),
        correctAnswer = "大会,主席,感谢,各位,的,到来",
        illustrationRes = 0,
        audioToSpeak = "大会主席感谢各位的到来。"
    ),

    Exercise(
        id = "u119_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Nasi dan mi adalah makanan pokok yang paling umum di Asia.",
        targetHanzi = "米饭 和 面条 是 常见 主食",
        targetPinyin = "Mǐfàn hé miàntiáo shì chángjiàn zhǔshí",
        wordChips = listOf("米饭:Mǐfàn", "和:hé", "面条:miàntiáo", "是:shì", "常见:chángjiàn", "主食:zhǔshí"),
        correctAnswer = "米饭,和,面条,是,常见,主食",
        audioToSpeak = "米饭和面条是常见主食。"
    )
)
