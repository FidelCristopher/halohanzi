package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 126 (New HSK 5) — Stage 5: 往返, 胃, 牙齿, 腰
val bab126Stage5Part1Exercises = listOf(
    Exercise(
        id = "u126_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "往返",
        targetPinyin = "wǎngfǎn",
        targetTranslation = "pulang pergi",
        correctAnswer = "pulang pergi",
        audioToSpeak = "往返",
        pictureOptions = listOf(
            PictureOption("u126_s5_p1_q1_o_1", "pulang pergi", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u126_s5_p1_q1_o_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u126_s5_p1_q1_o_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u126_s5_p1_q1_o_4", "koper", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u126_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胃",
        targetPinyin = "wèi",
        targetTranslation = "lambung",
        correctAnswer = "lambung",
        audioToSpeak = "胃",
        pictureOptions = listOf(
            PictureOption("u126_s5_p1_q2_o_1", "lambung", "", R.drawable.art_food_noodles, true),
            PictureOption("u126_s5_p1_q2_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u126_s5_p1_q2_o_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u126_s5_p1_q2_o_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u126_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u126_s5_p1_q3_1", "往返", "wǎngfǎn", "pulang pergi"),
            MatchPairItem("u126_s5_p1_q3_2", "胃", "wèi", "lambung"),
            MatchPairItem("u126_s5_p1_q3_3", "机票", "jīpiào", "tiket pesawat"),
            MatchPairItem("u126_s5_p1_q3_4", "按时", "ànshí", "tepat waktu")
        )
    ),

    Exercise(
        id = "u126_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pulang pergi",
        sentenceWithBlank = "往返 (________)",
        targetHanzi = "往返",
        targetPinyin = "wǎngfǎn",
        correctAnswer = "wangfan",
        keyboardKeys = listOf("w", "a", "n", "g", "f", "e", "i", "o", "u", "b", "d", "h"),
        audioToSpeak = "往返"
    ),

    Exercise(
        id = "u126_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lambung",
        sentenceWithBlank = "胃 (________)",
        targetHanzi = "胃",
        targetPinyin = "wèi",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "胃"
    ),

    Exercise(
        id = "u126_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "提前 预订 往返 机票 通常 比 单程 划算 得 多",
        targetPinyin = "Tíqián yùdìng wǎngfǎn jīpiào tōngcháng bǐ dānchéng huásuàn de duō",
        targetTranslation = "Memesan tiket pesawat pulang pergi lebih awal biasanya jauh lebih hemat daripada sekali jalan.",
        options = listOf(
            "Memesan tiket pesawat pulang pergi lebih awal biasanya jauh lebih hemat daripada sekali jalan.",
            "Membawa botol air minum sendiri biasanya jauh lebih ramah lingkungan saat wisata.",
            "Berangkat kerja menggunakan kereta pagi biasanya jauh lebih tepat waktu daripada mobil.",
            "Belajar kosakata dengan contoh kalimat biasanya jauh lebih mudah diingat daripada hafalan."
        ),
        correctAnswer = "Memesan tiket pesawat pulang pergi lebih awal biasanya jauh lebih hemat daripada sekali jalan.",
        audioToSpeak = "提前预订往返机票通常比单程划算得多。"
    ),

    Exercise(
        id = "u126_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "按时 吃 早餐 少 吃 生冷 食物 能 很 好 地 保护 胃",
        targetPinyin = "Ànshí chī zǎocān shǎo chī shēnglěng shíwù néng hěn hǎo de bǎohù wèi",
        targetTranslation = "Sarapan tepat waktu dan mengurangi makanan dingin sangat baik untuk melindungi lambung.",
        options = listOf(
            "Sarapan tepat waktu dan mengurangi makanan dingin sangat baik untuk melindungi lambung.",
            "Berolahraga di ruang terbuka sangat baik untuk meningkatkan kapasitas paru-paru.",
            "Menyikat gigi dua kali sehari sangat penting untuk mencegah gigi berlubang.",
            "Tidur lebih awal di malam hari sangat membantu pemulihan tenaga tubuh."
        ),
        correctAnswer = "Sarapan tepat waktu dan mengurangi makanan dingin sangat baik untuk melindungi lambung.",
        audioToSpeak = "按时吃早餐少吃生冷食物能很好地保护胃。"
    ),

    Exercise(
        id = "u126_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 每天 坐 城际 列车 往返 于 两 座 城市 之间",
        targetPinyin = "Tā měitiān zuò chéngjì lièchē wǎngfǎn yú liǎng zuò chéngshì zhījiān",
        targetTranslation = "Ia setiap hari naik kereta antarkota pulang pergi di antara dua kota.",
        sentenceWithBlank = "Ia setiap hari naik kereta antarkota ________ di antara dua kota.",
        options = listOf("pulang pergi", "menunduk", "membangun", "menghafal"),
        correctAnswer = "pulang pergi",
        audioToSpeak = "他每天坐城际列车往返于两座城市之间。"
    ),

    Exercise(
        id = "u126_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Makan terlalu cepat dan tidak teratur mudah membuat lambung tidak nyaman.",
        targetHanzi = "饮食 不 规律 容易 伤 胃",
        targetPinyin = "Yǐnshí bù guīlǜ róngyì shāng wèi",
        wordChips = listOf("饮食:Yǐnshí", "不:bù", "规律:guīlǜ", "容易:róngyì", "伤:shāng", "胃:wèi"),
        correctAnswer = "饮食,不,规律,容易,伤,胃",
        illustrationRes = 0,
        audioToSpeak = "饮食不规律容易伤胃。"
    ),

    Exercise(
        id = "u126_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah membeli tiket kereta pulang pergi untuk liburan akhir pekan.",
        targetHanzi = "我 买 好 了 周末 往返 车票",
        targetPinyin = "Wǒ mǎi hǎo le zhōumò wǎngfǎn chēpiào",
        wordChips = listOf("我:Wǒ", "买:mǎi", "好:hǎo", "了:le", "周末:zhōumò", "往返:wǎngfǎn", "车票:chēpiào"),
        correctAnswer = "我,买,好,了,周末,往返,车票",
        audioToSpeak = "我买好了周末往返车票。"
    )
)

val bab126Stage5Part2Exercises = listOf(
    Exercise(
        id = "u126_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牙齿",
        targetPinyin = "yáchǐ",
        targetTranslation = "gigi",
        correctAnswer = "gigi",
        audioToSpeak = "牙齿",
        pictureOptions = listOf(
            PictureOption("u126_s5_p2_q1_o_1", "gigi", "", R.drawable.art_body_mouth, true),
            PictureOption("u126_s5_p2_q1_o_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u126_s5_p2_q1_o_3", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u126_s5_p2_q1_o_4", "rambut", "", R.drawable.art_body_hair, false)
        )
    ),

    Exercise(
        id = "u126_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "腰",
        targetPinyin = "yāo",
        targetTranslation = "pinggang",
        correctAnswer = "pinggang",
        audioToSpeak = "腰",
        pictureOptions = listOf(
            PictureOption("u126_s5_p2_q2_o_1", "pinggang", "", R.drawable.art_body_height, true),
            PictureOption("u126_s5_p2_q2_o_2", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u126_s5_p2_q2_o_3", "istirahat", "", R.drawable.art_med_bed_rest, false),
            PictureOption("u126_s5_p2_q2_o_4", "sakit kepala", "", R.drawable.art_med_headache, false)
        )
    ),

    Exercise(
        id = "u126_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u126_s5_p2_q3_1", "牙齿", "yáchǐ", "gigi"),
            MatchPairItem("u126_s5_p2_q3_2", "腰", "yāo", "pinggang"),
            MatchPairItem("u126_s5_p2_q3_3", "刷牙", "shuāyá", "menyikat gigi"),
            MatchPairItem("u126_s5_p2_q3_4", "坐姿", "zuòzī", "posisi duduk")
        )
    ),

    Exercise(
        id = "u126_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gigi",
        sentenceWithBlank = "牙齿 (________)",
        targetHanzi = "牙齿",
        targetPinyin = "yáchǐ",
        correctAnswer = "yachi",
        keyboardKeys = listOf("y", "a", "c", "h", "i", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "牙齿"
    ),

    Exercise(
        id = "u126_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pinggang",
        sentenceWithBlank = "腰 (________)",
        targetHanzi = "腰",
        targetPinyin = "yāo",
        correctAnswer = "yao",
        keyboardKeys = listOf("y", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "腰"
    ),

    Exercise(
        id = "u126_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早晚 认真 刷牙 并 定期 检查 才能 拥有 健康 的 牙齿",
        targetPinyin = "Zǎowǎn rènzhēn shuāyá bìng dìngqī jiǎnchá cáinéng yōngyǒu jiànkāng de yáchǐ",
        targetTranslation = "Rajin menyikat gigi pagi malam dan periksa rutin barulah bisa memiliki gigi yang sehat.",
        options = listOf(
            "Rajin menyikat gigi pagi malam dan periksa rutin barulah bisa memiliki gigi yang sehat.",
            "Rajin berjalan kaki pagi sore barulah bisa menjaga stamina tubuh tetap prima.",
            "Rajin mengulang catatan pelajaran barulah bisa lulus ujian dengan nilai memuaskan.",
            "Rajin menyiram tanaman balkon barulah bisa melihat bunga mekar setiap musim."
        ),
        correctAnswer = "Rajin menyikat gigi pagi malam dan periksa rutin barulah bisa memiliki gigi yang sehat.",
        audioToSpeak = "早晚认真刷牙并定期检查才能拥有健康的牙齿。"
    ),

    Exercise(
        id = "u126_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保持 端正 坐姿 每 小时 起身 活动 能 保护 好 腰",
        targetPinyin = "Bǎochí duānzhèng zuòzī měi xiǎoshí qǐshēn huódòng néng bǎohù hǎo yāo",
        targetTranslation = "Menjaga posisi duduk tegak dan berdiri bergerak tiap jam dapat melindungi pinggang dengan baik.",
        options = listOf(
            "Menjaga posisi duduk tegak dan berdiri bergerak tiap jam dapat melindungi pinggang dengan baik.",
            "Memakai lampu meja terang saat malam hari dapat melindungi kesehatan penglihatan.",
            "Mengonsumsi sayuran hijau segar setiap hari dapat mencukupi kebutuhan serat tubuh.",
            "Membawa payung lipat saat musim hujan dapat menghindarkan kita dari basah kuyup."
        ),
        correctAnswer = "Menjaga posisi duduk tegak dan berdiri bergerak tiap jam dapat melindungi pinggang dengan baik.",
        audioToSpeak = "保持端正坐姿每小时起身活动能保护好腰。"
    ),

    Exercise(
        id = "u126_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "少 吃 甜食 勤 漱口 对 保护 牙齿 非常 重要",
        targetPinyin = "Shǎo chī tiánshí qín shùkǒu duì bǎohù yáchǐ fēicháng zhòngyào",
        targetTranslation = "Mengurangi makanan manis dan rajin berkumur sangat penting untuk melindungi gigi.",
        sentenceWithBlank = "Mengurangi makanan manis dan rajin berkumur sangat penting untuk melindungi ________.",
        options = listOf("gigi", "batu", "robot", "lembaga"),
        correctAnswer = "gigi",
        audioToSpeak = "少吃甜食勤漱口对保护牙齿非常重要。"
    ),

    Exercise(
        id = "u126_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat mengangkat barang berat jangan langsung membungkukkan pinggang.",
        targetHanzi = "搬 重物 时 要 注意 保护 腰",
        targetPinyin = "Bān zhòngwù shí yào zhùyì bǎohù yāo",
        wordChips = listOf("搬:Bān", "重物:zhòngwù", "时:shí", "要:yào", "注意:zhùyì", "保护:bǎohù", "腰:yāo"),
        correctAnswer = "搬,重物,时,要,注意,保护,腰",
        illustrationRes = 0,
        audioToSpeak = "搬重物时要注意保护腰。"
    ),

    Exercise(
        id = "u126_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik kecil rajin menyikat gigi sebelum tidur setiap malam.",
        targetHanzi = "弟弟 每天 睡前 都 刷 牙齿",
        targetPinyin = "Dìdi měitiān shuìqián dōu shuā yáchǐ",
        wordChips = listOf("弟弟:Dìdi", "每天:měitiān", "睡前:shuìqián", "都:dōu", "刷:shuā", "牙齿:yáchǐ"),
        correctAnswer = "弟弟,每天,睡前,都,刷,牙齿",
        audioToSpeak = "弟弟每天睡前都刷牙齿。"
    )
)
