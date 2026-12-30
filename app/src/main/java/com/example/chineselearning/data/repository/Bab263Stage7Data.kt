package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 263 - Stage 7: Pedang & Tanaman Ladang
 * Kosakata: 剑 (jiàn), 庄稼 (zhuāngjia)
 */

val bab263Stage7Part1Exercises = listOf(
    Exercise(
        id = "u263_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每天清晨公园里有老人练习太极剑",
        targetPinyin = "Měitiān qīngchén gōngyuán lǐyǒu lǎorén liànxí tàijí jiàn",
        targetTranslation = "Setiap pagi di taman ada lansia yang berlatih pedang tai chi.",
        dialogueSpeakerText = "这场及时雨让田里的庄稼长势更好",
        dialogueSpeakerPinyin = "Zhèchǎng jíshíyǔ ràng tiánlǐ de zhuāngjia zhǎngshì gènghǎo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("太极:tàijí", "剑:jiàn", "里有:lǐyǒu", "老人:lǎorén", "公园:gōngyuán", "练习:liànxí", "清晨:qīngchén", "每天:Měitiān"),
        correctAnswer = "每天,清晨,公园,里有,老人,练习,太极,剑",
        audioToSpeak = "每天清晨公园里有老人练习太极剑。"
    ),
    Exercise(
        id = "u263_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这场及时雨让田里的庄稼长势更好",
        targetPinyin = "Zhèchǎng jíshíyǔ ràng tiánlǐ de zhuāngjia zhǎngshì gènghǎo",
        targetTranslation = "Hujan yang turun tepat waktu ini membuat tanaman ladang tumbuh subur.",
        dialogueSpeakerText = "每天清晨公园里有老人练习太极剑",
        dialogueSpeakerPinyin = "Měitiān qīngchén gōngyuán lǐyǒu lǎorén liànxí tàijí jiàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("长势:zhǎngshì", "田里:tiánlǐ", "这场:Zhèchǎng", "的:de", "及时雨:jíshíyǔ", "让:ràng", "庄稼:zhuāngjia", "更好:gènghǎo"),
        correctAnswer = "这场,及时雨,让,田里,的,庄稼,长势,更好",
        audioToSpeak = "这场及时雨让田里的庄稼长势更好。"
    ),
    Exercise(
        id = "u263_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每天清晨公园里有老人练习太极剑",
        targetPinyin = "Měitiān qīngchén gōngyuán lǐyǒu lǎorén liànxí tàijí jiàn",
        targetTranslation = "Setiap pagi di taman ada lansia yang berlatih pedang tai chi.",
        sentenceWithBlank = "____ 清晨 公园 里有 老人 练习 太极 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每天:Měitiān", "剑:jiàn", "太极:tàijí", "里有:lǐyǒu"),
        correctAnswer = "每天,剑",
        audioToSpeak = "每天清晨公园里有老人练习太极剑。"
    ),
    Exercise(
        id = "u263_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这场及时雨让田里的庄稼长势更好",
        targetPinyin = "Zhèchǎng jíshíyǔ ràng tiánlǐ de zhuāngjia zhǎngshì gènghǎo",
        targetTranslation = "Hujan yang turun tepat waktu ini membuat tanaman ladang tumbuh subur.",
        sentenceWithBlank = "____ 及时雨 让 田里 的 庄稼 长势 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这场:Zhèchǎng", "更好:gènghǎo", "长势:zhǎngshì", "田里:tiánlǐ"),
        correctAnswer = "这场,更好",
        audioToSpeak = "这场及时雨让田里的庄稼长势更好。"
    ),
    Exercise(
        id = "u263_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "剑",
        targetPinyin = "jiàn",
        targetTranslation = "pedang",
        correctAnswer = "pedang",
        audioToSpeak = "剑",
        pictureOptions = listOf(
            PictureOption("u263_s7_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u263_s7_p1_p1_1", "pedang", "", R.drawable.art_two_friends, true),
            PictureOption("u263_s7_p1_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u263_s7_p1_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u263_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "庄稼",
        targetPinyin = "zhuāngjia",
        targetTranslation = "tanaman pangan / ladang",
        correctAnswer = "tanaman pangan / ladang",
        audioToSpeak = "庄稼",
        pictureOptions = listOf(
            PictureOption("u263_s7_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u263_s7_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u263_s7_p1_p2_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u263_s7_p1_p2_1", "tanaman pangan / ladang", "", R.drawable.art_city_village, true)
        )
    ),
    Exercise(
        id = "u263_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古典",
        targetPinyin = "gǔdiǎn",
        targetTranslation = "klasik",
        correctAnswer = "klasik",
        audioToSpeak = "古典",
        pictureOptions = listOf(
            PictureOption("u263_s7_p1_q3_pc1_opt2", "klasik", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u263_s7_p1_q3_pc1_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u263_s7_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u263_s7_p1_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u263_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宫",
        targetPinyin = "gōng",
        targetTranslation = "istana",
        correctAnswer = "istana",
        audioToSpeak = "宫",
        pictureOptions = listOf(
            PictureOption("u263_s7_p1_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u263_s7_p1_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u263_s7_p1_q3_pc2_opt4", "istana", "", R.drawable.art_person_king, true),
            PictureOption("u263_s7_p1_q3_pc2_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u263_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u263_s7_p1_q3_1", "剑", "jiàn", "pedang"),
            MatchPairItem("u263_s7_p1_q3_2", "庄稼", "zhuāngjia", "tanaman pangan / ladang"),
            MatchPairItem("u263_s7_p1_q3_3", "古典", "gǔdiǎn", "klasik"),
            MatchPairItem("u263_s7_p1_q3_4", "宫", "gōng", "istana")
        )
    ),
    Exercise(
        id = "u263_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pedang",
        sentenceWithBlank = "剑 (________)",
        targetHanzi = "剑",
        targetPinyin = "jiàn",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "剑"
    ),
    Exercise(
        id = "u263_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tanaman pangan / ladang",
        sentenceWithBlank = "庄稼 (________)",
        targetHanzi = "庄稼",
        targetPinyin = "zhuāngjia",
        correctAnswer = "zhuangjia",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "g", "j", "i", "e", "o", "b", "d"),
        audioToSpeak = "庄稼"
    ),
    Exercise(
        id = "u263_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 清晨 公园 里有 老人 练习 太极 剑",
        targetPinyin = "Měitiān qīngchén gōngyuán lǐyǒu lǎorén liànxí tàijí jiàn",
        targetTranslation = "Setiap pagi di taman ada lansia yang berlatih pedang tai chi.",
        options = listOf(
            "Setiap pagi di taman ada lansia yang berlatih pedang tai chi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap pagi di taman ada lansia yang berlatih pedang tai chi.",
        audioToSpeak = "每天清晨公园里有老人练习太极剑。"
    ),
    Exercise(
        id = "u263_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这场 及时雨 让 田里 的 庄稼 长势 更好",
        targetPinyin = "Zhèchǎng jíshíyǔ ràng tiánlǐ de zhuāngjia zhǎngshì gènghǎo",
        targetTranslation = "Hujan yang turun tepat waktu ini membuat tanaman ladang tumbuh subur.",
        options = listOf(
            "Hujan yang turun tepat waktu ini membuat tanaman ladang tumbuh subur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hujan yang turun tepat waktu ini membuat tanaman ladang tumbuh subur.",
        audioToSpeak = "这场及时雨让田里的庄稼长势更好。"
    ),
    Exercise(
        id = "u263_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每天 清晨 公园 里有 老人 练习 太极 剑",
        targetPinyin = "Měitiān qīngchén gōngyuán lǐyǒu lǎorén liànxí tàijí jiàn",
        targetTranslation = "Setiap pagi di taman ada lansia yang berlatih pedang tai chi.",
        sentenceWithBlank = "Setiap pagi di taman ada lansia yang berlatih ________ tai chi.",
        options = listOf("pedang", "istana", "warisan budaya", "klasik"),
        correctAnswer = "pedang",
        audioToSpeak = "每天清晨公园里有老人练习太极剑。"
    ),
    Exercise(
        id = "u263_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap pagi di taman ada lansia yang berlatih pedang tai chi.",
        targetHanzi = "每天 清晨 公园 里有 老人 练习 太极 剑",
        targetPinyin = "Měitiān qīngchén gōngyuán lǐyǒu lǎorén liànxí tàijí jiàn",
        wordChips = listOf("太极:tàijí", "剑:jiàn", "里有:lǐyǒu", "老人:lǎorén", "公园:gōngyuán", "练习:liànxí", "清晨:qīngchén", "每天:Měitiān"),
        correctAnswer = "每天,清晨,公园,里有,老人,练习,太极,剑",
        illustrationRes = 0,
        audioToSpeak = "每天清晨公园里有老人练习太极剑。"
    ),
    Exercise(
        id = "u263_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hujan yang turun tepat waktu ini membuat tanaman ladang tumbuh subur.",
        targetHanzi = "这场 及时雨 让 田里 的 庄稼 长势 更好",
        targetPinyin = "Zhèchǎng jíshíyǔ ràng tiánlǐ de zhuāngjia zhǎngshì gènghǎo",
        wordChips = listOf("长势:zhǎngshì", "田里:tiánlǐ", "这场:Zhèchǎng", "的:de", "及时雨:jíshíyǔ", "让:ràng", "庄稼:zhuāngjia", "更好:gènghǎo"),
        correctAnswer = "这场,及时雨,让,田里,的,庄稼,长势,更好",
        audioToSpeak = "这场及时雨让田里的庄稼长势更好。"
    )
)

val bab263Stage7Part2Exercises = listOf(
    Exercise(
        id = "u263_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "剑",
        targetPinyin = "jiàn",
        targetTranslation = "pedang",
        correctAnswer = "pedang",
        audioToSpeak = "剑",
        pictureOptions = listOf(
            PictureOption("u263_s7_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u263_s7_p2_p1_1", "pedang", "", R.drawable.art_work_clipboard, true),
            PictureOption("u263_s7_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u263_s7_p2_p1_2", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u263_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "庄稼",
        targetPinyin = "zhuāngjia",
        targetTranslation = "tanaman pangan / ladang",
        correctAnswer = "tanaman pangan / ladang",
        audioToSpeak = "庄稼",
        pictureOptions = listOf(
            PictureOption("u263_s7_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u263_s7_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u263_s7_p2_p2_1", "tanaman pangan / ladang", "", R.drawable.art_city_village, true),
            PictureOption("u263_s7_p2_p2_2", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u263_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古典",
        targetPinyin = "gǔdiǎn",
        targetTranslation = "klasik",
        correctAnswer = "klasik",
        audioToSpeak = "古典",
        pictureOptions = listOf(
            PictureOption("u263_s7_p2_q3_pc1_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u263_s7_p2_q3_pc1_opt2", "klasik", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u263_s7_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u263_s7_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u263_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宫",
        targetPinyin = "gōng",
        targetTranslation = "istana",
        correctAnswer = "istana",
        audioToSpeak = "宫",
        pictureOptions = listOf(
            PictureOption("u263_s7_p2_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u263_s7_p2_q3_pc2_opt2", "istana", "", R.drawable.art_person_king, true),
            PictureOption("u263_s7_p2_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u263_s7_p2_q3_pc2_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u263_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u263_s7_p2_q3_1", "剑", "jiàn", "pedang"),
            MatchPairItem("u263_s7_p2_q3_2", "庄稼", "zhuāngjia", "tanaman pangan / ladang"),
            MatchPairItem("u263_s7_p2_q3_3", "古典", "gǔdiǎn", "klasik"),
            MatchPairItem("u263_s7_p2_q3_4", "宫", "gōng", "istana")
        )
    ),
    Exercise(
        id = "u263_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pedang",
        sentenceWithBlank = "剑 (________)",
        targetHanzi = "剑",
        targetPinyin = "jiàn",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "剑"
    ),
    Exercise(
        id = "u263_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tanaman pangan / ladang",
        sentenceWithBlank = "庄稼 (________)",
        targetHanzi = "庄稼",
        targetPinyin = "zhuāngjia",
        correctAnswer = "zhuangjia",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "g", "j", "i", "e", "o", "b", "d"),
        audioToSpeak = "庄稼"
    ),
    Exercise(
        id = "u263_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "秋天 到了 农田 里 的 庄稼 迎来 大丰收",
        targetPinyin = "Qiūtiān dàole nóngtián lǐ de zhuāngjia yínglái dàfēngshōu",
        targetTranslation = "Musim gugur tiba, tanaman di ladang menyambut panen raya.",
        options = listOf(
            "Musim gugur tiba, tanaman di ladang menyambut panen raya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim gugur tiba, tanaman di ladang menyambut panen raya.",
        audioToSpeak = "秋天到了农田里的庄稼迎来大丰收。"
    ),
    Exercise(
        id = "u263_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这把 古代 青铜 宝剑 保存 得 非常 完好",
        targetPinyin = "Zhèbǎ gǔdài qīngtóng bǎojiàn bǎocún de fēicháng wánhǎo",
        targetTranslation = "Pedang perunggu kuno ini masih terawat dengan sangat baik.",
        options = listOf(
            "Pedang perunggu kuno ini masih terawat dengan sangat baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pedang perunggu kuno ini masih terawat dengan sangat baik.",
        audioToSpeak = "这把古代青铜宝剑保存得非常完好。"
    ),
    Exercise(
        id = "u263_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "秋天 到了 农田 里 的 庄稼 迎来 大丰收",
        targetPinyin = "Qiūtiān dàole nóngtián lǐ de zhuāngjia yínglái dàfēngshōu",
        targetTranslation = "Musim gugur tiba, tanaman di ladang menyambut panen raya.",
        sentenceWithBlank = "Arti dari 「剑」 adalah ________.",
        options = listOf("warisan budaya", "pedang", "klasik", "istana"),
        correctAnswer = "pedang",
        audioToSpeak = "秋天到了农田里的庄稼迎来大丰收。"
    ),
    Exercise(
        id = "u263_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim gugur tiba, tanaman di ladang menyambut panen raya.",
        targetHanzi = "秋天 到了 农田 里 的 庄稼 迎来 大丰收",
        targetPinyin = "Qiūtiān dàole nóngtián lǐ de zhuāngjia yínglái dàfēngshōu",
        wordChips = listOf("迎来:yínglái", "秋天:Qiūtiān", "大丰收:dàfēngshōu", "庄稼:zhuāngjia", "农田:nóngtián", "里:lǐ", "到了:dàole", "的:de"),
        correctAnswer = "秋天,到了,农田,里,的,庄稼,迎来,大丰收",
        illustrationRes = 0,
        audioToSpeak = "秋天到了农田里的庄稼迎来大丰收。"
    ),
    Exercise(
        id = "u263_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pedang perunggu kuno ini masih terawat dengan sangat baik.",
        targetHanzi = "这把 古代 青铜 宝剑 保存 得 非常 完好",
        targetPinyin = "Zhèbǎ gǔdài qīngtóng bǎojiàn bǎocún de fēicháng wánhǎo",
        wordChips = listOf("完好:wánhǎo", "这把:Zhèbǎ", "古代:gǔdài", "青铜:qīngtóng", "非常:fēicháng", "宝剑:bǎojiàn", "保存:bǎocún", "得:de"),
        correctAnswer = "这把,古代,青铜,宝剑,保存,得,非常,完好",
        audioToSpeak = "这把古代青铜宝剑保存得非常完好。"
    )
)
