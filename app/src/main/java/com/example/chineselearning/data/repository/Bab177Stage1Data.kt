package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab177Stage1Part1Exercises = listOf(
    Exercise(
        id = "u177_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "变动",
        targetPinyin = "biàndòng",
        targetTranslation = "perubahan / pergeseran",
        correctAnswer = "perubahan / pergeseran",
        audioToSpeak = "变动",
        pictureOptions = listOf(
            PictureOption("u177_s1_p1_opt1_1", "perubahan / pergeseran", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u177_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u177_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u177_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u177_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长处",
        targetPinyin = "chángchù",
        targetTranslation = "kelebihan / keunggulan",
        correctAnswer = "kelebihan / keunggulan",
        audioToSpeak = "长处",
        pictureOptions = listOf(
            PictureOption("u177_s1_p1_opt2_1", "kelebihan / keunggulan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u177_s1_p1_opt2_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u177_s1_p1_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u177_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u177_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s1_p1_m3_1", "变动", "biàndòng", "perubahan / pergeseran"),
            MatchPairItem("u177_s1_p1_m3_2", "长处", "chángchù", "kelebihan / keunggulan"),
            MatchPairItem("u177_s1_p1_m3_3", "发达", "fādá", "maju / berkembang pesat"),
            MatchPairItem("u177_s1_p1_m3_4", "更换", "gēnghuàn", "mengganti (baru)")
        )
    ),

    Exercise(
        id = "u177_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perubahan / pergeseran",
        sentenceWithBlank = "变动 (________)",
        targetHanzi = "变动",
        targetPinyin = "biàndòng",
        correctAnswer = "biandong",
        keyboardKeys = listOf("b", "i", "a", "n", "d", "o", "g", "e", "u", "h", "s", "t"),
        audioToSpeak = "变动"
    ),

    Exercise(
        id = "u177_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kelebihan / keunggulan",
        sentenceWithBlank = "长处 (________)",
        targetHanzi = "长处",
        targetPinyin = "chángchù",
        correctAnswer = "changchu",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "u", "e", "i", "o", "s", "t", "l"),
        audioToSpeak = "长处"
    ),

    Exercise(
        id = "u177_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果 会议 时间 有 变动 ， 我 会 马上 通知 大家 。",
        targetPinyin = "Rúguǒ huìyì shíjiān yǒu biàndòng , wǒ huì mǎshàng tōngzhī dàjiā .",
        targetTranslation = "Kalau jadwal rapat ada perubahan, saya akan segera memberi tahu semuanya.",
        correctAnswer = "Kalau jadwal rapat ada perubahan, saya akan segera memberi tahu semuanya.",
        audioToSpeak = "如果会议时间有变动，我会马上通知大家。",
        options = listOf(
            "Kalau jadwal rapat ada perubahan, saya akan segera memberi tahu semuanya.",
            "Setiap orang memiliki kelebihan dan kekurangannya masing-masing.",
            "Transportasi umum di kota ini sangat maju dan nyaman.",
            "Baterai jam dinding ini sudah habis, perlu diganti."
        )
    ),

    Exercise(
        id = "u177_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "每个人 都 有 自己 的 长处 ， 要 学会 欣赏 别人 。",
        targetPinyin = "Měigèrén dōu yǒu zìjǐ de chángchù , yào xuéhuì xīnshǎng biérén .",
        targetTranslation = "Setiap orang punya kelebihannya sendiri, kita harus belajar menghargai orang lain.",
        correctAnswer = "Setiap orang punya kelebihannya sendiri, kita harus belajar menghargai orang lain.",
        illustrationRes = 0,
        audioToSpeak = "每个人都有自己的长处，要学会欣赏别人。",
        options = listOf(
            "Setiap orang punya kelebihannya sendiri, kita harus belajar menghargai orang lain.",
            "Jadwal penerbangan tidak mengalami perubahan hari ini.",
            "Industri pariwisata di pulau ini berkembang sangat pesat.",
            "Saya perlu mengganti kata sandi akun secara berkala."
        )
    ),

    Exercise(
        id = "u177_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jadwal ujian tahun ini tidak ada perubahan berarti.",
        targetHanzi = "今年 的 考试 安排 没有 什么 变动 。",
        targetPinyin = "Jīnnián de kǎoshì ānpái méiyǒu shénme biàndòng .",
        wordChips = listOf("今年:Jīnnián", "的:de", "考试:kǎoshì", "安排:ānpái", "没有:méiyǒu", "什么:shénme", "变动:biàndòng", "。:."),
        correctAnswer = "今年,的,考试,安排,没有,什么,变动,。",
        illustrationRes = 0,
        audioToSpeak = "今年的考试安排没有什么变动。"
    ),

    Exercise(
        id = "u177_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kelebihan terbesarnya adalah tetap sangat tenang saat menghadapi masalah.",
        targetHanzi = "他 最大 的 长处 就是 遇事 非常 冷静 。",
        targetPinyin = "Tā zuìdà de chángchù jiùshì yùshì fēicháng lěngjìng .",
        wordChips = listOf("他:Tā", "最大:zuìdà", "的:de", "长处:chángchù", "就是:jiùshì", "遇事:yùshì", "非常:fēicháng", "冷静:lěngjìng", "。:."),
        correctAnswer = "他,最大,的,长处,就是,遇事,非常,冷静,。",
        audioToSpeak = "他最大的长处就是遇事非常冷静。"
    ),

    Exercise(
        id = "u177_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah pergeseran personel, pembagian tugas tim menjadi lebih jelas.",
        targetHanzi = "人员 变动 后 ， 团队 的 分工 更 明确 了 。",
        targetPinyin = "Rényuán biàndòng hòu , tuánduì de fēngōng gèng míngquè le .",
        wordChips = listOf("人员:Rényuán", "变动:biàndòng", "后:hòu", "，:,", "团队:tuánduì", "的:de", "分工:fēngōng", "更:gèng", "明确:míngquè", "了:le", "。:."),
        correctAnswer = "人员,变动,后,，,团队,的,分工,更,明确,了,。",
        audioToSpeak = "人员变动后，团队的分工更明确了。"
    )
)

val bab177Stage1Part2Exercises = listOf(
    Exercise(
        id = "u177_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发达",
        targetPinyin = "fādá",
        targetTranslation = "maju / berkembang pesat",
        correctAnswer = "maju / berkembang pesat",
        audioToSpeak = "发达",
        pictureOptions = listOf(
            PictureOption("u177_s1_p2_opt1_1", "maju / berkembang pesat", "", R.drawable.art_gram_future, true),
            PictureOption("u177_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u177_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u177_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u177_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "更换",
        targetPinyin = "gēnghuàn",
        targetTranslation = "mengganti (baru)",
        correctAnswer = "mengganti (baru)",
        audioToSpeak = "更换",
        pictureOptions = listOf(
            PictureOption("u177_s1_p2_opt2_1", "mengganti (baru)", "", R.drawable.art_pos_right, true),
            PictureOption("u177_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u177_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u177_s1_p2_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u177_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s1_p2_m3_1", "变动", "biàndòng", "perubahan / pergeseran"),
            MatchPairItem("u177_s1_p2_m3_2", "长处", "chángchù", "kelebihan / keunggulan"),
            MatchPairItem("u177_s1_p2_m3_3", "发达", "fādá", "maju / berkembang pesat"),
            MatchPairItem("u177_s1_p2_m3_4", "更换", "gēnghuàn", "mengganti (baru)")
        )
    ),

    Exercise(
        id = "u177_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "maju / berkembang pesat",
        sentenceWithBlank = "发达 (________)",
        targetHanzi = "发达",
        targetPinyin = "fādá",
        correctAnswer = "fada",
        keyboardKeys = listOf("f", "a", "d", "e", "i", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "发达"
    ),

    Exercise(
        id = "u177_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengganti (baru)",
        sentenceWithBlank = "更换 (________)",
        targetHanzi = "更换",
        targetPinyin = "gēnghuàn",
        correctAnswer = "genghuan",
        keyboardKeys = listOf("g", "e", "n", "h", "u", "a", "i", "o", "s", "t", "l", "m"),
        audioToSpeak = "更换"
    ),

    Exercise(
        id = "u177_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里 的 地铁 网络 非常 发达 ， 去 哪儿 都 方便 。",
        targetPinyin = "Zhèlǐ de dìtiě wǎngluò fēicháng fādá , qù nǎr dōu fāngbiàn .",
        targetTranslation = "Jaringan kereta bawah tanah di sini sangat maju, pergi ke mana pun praktis.",
        correctAnswer = "Jaringan kereta bawah tanah di sini sangat maju, pergi ke mana pun praktis.",
        audioToSpeak = "这里的地铁网络非常发达，去哪儿都方便。",
        options = listOf(
            "Jaringan kereta bawah tanah di sini sangat maju, pergi ke mana pun praktis.",
            "Silakan ganti lampu yang rusak ini dengan yang baru.",
            "Rencana perjalanan kami tidak ada perubahan.",
            "Kelebihannya adalah pandai berkomunikasi dengan pelanggan."
        )
    ),

    Exercise(
        id = "u177_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 台 手机 电池 老化 了 ， 该 更换 一 块 新 的 了 。",
        targetPinyin = "Zhè tái shǒujī diànchí lǎohuà le , gāi gēnghuàn yí kuài xīn de le .",
        targetTranslation = "Baterai ponsel ini sudah menua, saatnya diganti dengan yang baru.",
        correctAnswer = "Baterai ponsel ini sudah menua, saatnya diganti dengan yang baru.",
        illustrationRes = 0,
        audioToSpeak = "这台手机电池老化了，该更换一块新的了。",
        options = listOf(
            "Baterai ponsel ini sudah menua, saatnya diganti dengan yang baru.",
            "Ekonomi pesisir berkembang sangat pesat dalam sepuluh tahun terakhir.",
            "Perubahan jadwal kereta sudah diumumkan di stasiun.",
            "Kita harus memanfaatkan kelebihan masing-masing anggota tim."
        )
    ),

    Exercise(
        id = "u177_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekarang industri e-commerce dan logistik semakin maju.",
        targetHanzi = "现在 电商 和 物流 行业 越来越 发达 。",
        targetPinyin = "Xiànzài diànshāng hé wùliú hángyè yuèláiyuè fādá .",
        wordChips = listOf("现在:Xiànzài", "电商:diànshāng", "和:hé", "物流:wùliú", "行业:hángyè", "越来越:yuèláiyuè", "发达:fādá", "。:."),
        correctAnswer = "现在,电商,和,物流,行业,越来越,发达,。",
        illustrationRes = 0,
        audioToSpeak = "现在电商和物流行业越来越发达。"
    ),

    Exercise(
        id = "u177_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Demi keamanan akun, disarankan mengganti kata sandi secara berkala.",
        targetHanzi = "为了 账号 安全 ， 建议 定期 更换 密码 。",
        targetPinyin = "Wèile zhànghào ānquán , jiànyì dìngqī gēnghuàn mìmǎ .",
        wordChips = listOf("为了:Wèile", "账号:zhànghào", "安全:ānquán", "，:,", "建议:jiànyì", "定期:dìngqī", "更换:gēnghuàn", "密码:mìmǎ", "。:."),
        correctAnswer = "为了,账号,安全,，,建议,定期,更换,密码,。",
        audioToSpeak = "为了账号安全，建议定期更换密码。"
    ),

    Exercise(
        id = "u177_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hotel setiap hari menggantikan handuk bersih untuk para tamu.",
        targetHanzi = "酒店 每天 都 会 为 客人 更换 干净 的 毛巾 。",
        targetPinyin = "Jiǔdiàn měitiān dōu huì wèi kèrén gēnghuàn gānjìng de máojīn .",
        wordChips = listOf("酒店:Jiǔdiàn", "每天:měitiān", "都:dōu", "会:huì", "为:wèi", "客人:kèrén", "更换:gēnghuàn", "干净:gānjìng", "的:de", "毛巾:máojīn", "。:."),
        correctAnswer = "酒店,每天,都,会,为,客人,更换,干净,的,毛巾,。",
        audioToSpeak = "酒店每天都会为客人更换干净的毛巾。"
    )
)
