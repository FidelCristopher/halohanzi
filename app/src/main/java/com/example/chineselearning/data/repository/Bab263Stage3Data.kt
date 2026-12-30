package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 263 - Stage 3: Pameran Besar, Membangun & Mendiskusikan
 * Kosakata: 博览会 (bólǎnhuì), 创建 (chuàngjiàn), 探讨 (tàntǎo)
 */

val bab263Stage3Part1Exercises = listOf(
    Exercise(
        id = "u263_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今年的国际图书博览会吸引了许多读者",
        targetPinyin = "Jīnnián de guójì túshū bólǎnhuì xīyǐnle xǔduō dúzhě",
        targetTranslation = "Pameran buku internasional tahun ini menarik sangat banyak pembaca.",
        dialogueSpeakerText = "我们在手机上创建了一个旅游聊天群",
        dialogueSpeakerPinyin = "Wǒmenzài shǒujī shàng chuàngjiàn le yígè lǚyóu liáotiānqún",
        dialogueBlankIsFirst = true,
        wordChips = listOf("今年:Jīnnián", "国际:guójì", "许多:xǔduō", "图书:túshū", "博览会:bólǎnhuì", "的:de", "读者:dúzhě", "吸引了:xīyǐnle"),
        correctAnswer = "今年,的,国际,图书,博览会,吸引了,许多,读者",
        audioToSpeak = "今年的国际图书博览会吸引了许多读者。"
    ),
    Exercise(
        id = "u263_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们在手机上创建了一个旅游聊天群",
        targetPinyin = "Wǒmenzài shǒujī shàng chuàngjiàn le yígè lǚyóu liáotiānqún",
        targetTranslation = "Kami membuat sebuah grup obrolan wisata di ponsel.",
        dialogueSpeakerText = "今年的国际图书博览会吸引了许多读者",
        dialogueSpeakerPinyin = "Jīnnián de guójì túshū bólǎnhuì xīyǐnle xǔduō dúzhě",
        dialogueBlankIsFirst = false,
        wordChips = listOf("创建:chuàngjiàn", "上:shàng", "手机:shǒujī", "旅游:lǚyóu", "聊天群:liáotiānqún", "我们在:Wǒmenzài", "了:le", "一个:yígè"),
        correctAnswer = "我们在,手机,上,创建,了,一个,旅游,聊天群",
        audioToSpeak = "我们在手机上创建了一个旅游聊天群。"
    ),
    Exercise(
        id = "u263_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今年的国际图书博览会吸引了许多读者",
        targetPinyin = "Jīnnián de guójì túshū bólǎnhuì xīyǐnle xǔduō dúzhě",
        targetTranslation = "Pameran buku internasional tahun ini menarik sangat banyak pembaca.",
        sentenceWithBlank = "____ 的 国际 图书 博览会 吸引了 许多 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今年:Jīnnián", "读者:dúzhě", "国际:guójì", "许多:xǔduō"),
        correctAnswer = "今年,读者",
        audioToSpeak = "今年的国际图书博览会吸引了许多读者。"
    ),
    Exercise(
        id = "u263_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们在手机上创建了一个旅游聊天群",
        targetPinyin = "Wǒmenzài shǒujī shàng chuàngjiàn le yígè lǚyóu liáotiānqún",
        targetTranslation = "Kami membuat sebuah grup obrolan wisata di ponsel.",
        sentenceWithBlank = "____ 手机 上 创建 了 一个 旅游 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们在:Wǒmenzài", "聊天群:liáotiānqún", "创建:chuàngjiàn", "上:shàng"),
        correctAnswer = "我们在,聊天群",
        audioToSpeak = "我们在手机上创建了一个旅游聊天群。"
    ),
    Exercise(
        id = "u263_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "博览会",
        targetPinyin = "bólǎnhuì",
        targetTranslation = "ekspo / pameran besar",
        correctAnswer = "ekspo / pameran besar",
        audioToSpeak = "博览会",
        pictureOptions = listOf(
            PictureOption("u263_s3_p1_p1_1", "ekspo / pameran besar", "", R.drawable.art_hobby_painting, true),
            PictureOption("u263_s3_p1_p1_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u263_s3_p1_p1_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u263_s3_p1_p1_2", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u263_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创建",
        targetPinyin = "chuàngjiàn",
        targetTranslation = "membangun / membuat",
        correctAnswer = "membangun / membuat",
        audioToSpeak = "创建",
        pictureOptions = listOf(
            PictureOption("u263_s3_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u263_s3_p1_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u263_s3_p1_p2_1", "membangun / membuat", "", R.drawable.art_city_construction, true),
            PictureOption("u263_s3_p1_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u263_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古典",
        targetPinyin = "gǔdiǎn",
        targetTranslation = "klasik",
        correctAnswer = "klasik",
        audioToSpeak = "古典",
        pictureOptions = listOf(
            PictureOption("u263_s3_p1_q3_pc1_opt2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u263_s3_p1_q3_pc1_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u263_s3_p1_q3_pc1_opt1", "klasik", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u263_s3_p1_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u263_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宫",
        targetPinyin = "gōng",
        targetTranslation = "istana",
        correctAnswer = "istana",
        audioToSpeak = "宫",
        pictureOptions = listOf(
            PictureOption("u263_s3_p1_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u263_s3_p1_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u263_s3_p1_q3_pc2_opt3", "istana", "", R.drawable.art_person_king, true),
            PictureOption("u263_s3_p1_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u263_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u263_s3_p1_q3_1", "博览会", "bólǎnhuì", "ekspo / pameran besar"),
            MatchPairItem("u263_s3_p1_q3_2", "创建", "chuàngjiàn", "membangun / membuat"),
            MatchPairItem("u263_s3_p1_q3_3", "古典", "gǔdiǎn", "klasik"),
            MatchPairItem("u263_s3_p1_q3_4", "宫", "gōng", "istana")
        )
    ),
    Exercise(
        id = "u263_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ekspo / pameran besar",
        sentenceWithBlank = "博览会 (________)",
        targetHanzi = "博览会",
        targetPinyin = "bólǎnhuì",
        correctAnswer = "bolanhui",
        keyboardKeys = listOf("b", "o", "l", "a", "n", "h", "u", "i", "e", "d", "g", "j"),
        audioToSpeak = "博览会"
    ),
    Exercise(
        id = "u263_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membangun / membuat",
        sentenceWithBlank = "创建 (________)",
        targetHanzi = "创建",
        targetPinyin = "chuàngjiàn",
        correctAnswer = "chuangjian",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "j", "i", "e", "o", "b", "d"),
        audioToSpeak = "创建"
    ),
    Exercise(
        id = "u263_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 的 国际 图书 博览会 吸引了 许多 读者",
        targetPinyin = "Jīnnián de guójì túshū bólǎnhuì xīyǐnle xǔduō dúzhě",
        targetTranslation = "Pameran buku internasional tahun ini menarik sangat banyak pembaca.",
        options = listOf(
            "Pameran buku internasional tahun ini menarik sangat banyak pembaca.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pameran buku internasional tahun ini menarik sangat banyak pembaca.",
        audioToSpeak = "今年的国际图书博览会吸引了许多读者。"
    ),
    Exercise(
        id = "u263_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们在 手机 上 创建 了 一个 旅游 聊天群",
        targetPinyin = "Wǒmenzài shǒujī shàng chuàngjiàn le yígè lǚyóu liáotiānqún",
        targetTranslation = "Kami membuat sebuah grup obrolan wisata di ponsel.",
        options = listOf(
            "Kami membuat sebuah grup obrolan wisata di ponsel.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kami membuat sebuah grup obrolan wisata di ponsel.",
        audioToSpeak = "我们在手机上创建了一个旅游聊天群。"
    ),
    Exercise(
        id = "u263_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今年 的 国际 图书 博览会 吸引了 许多 读者",
        targetPinyin = "Jīnnián de guójì túshū bólǎnhuì xīyǐnle xǔduō dúzhě",
        targetTranslation = "Pameran buku internasional tahun ini menarik sangat banyak pembaca.",
        sentenceWithBlank = "Arti dari 「博览会」 adalah ________.",
        options = listOf("klasik", "ekspo", "warisan budaya", "istana"),
        correctAnswer = "ekspo",
        audioToSpeak = "今年的国际图书博览会吸引了许多读者。"
    ),
    Exercise(
        id = "u263_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pameran buku internasional tahun ini menarik sangat banyak pembaca.",
        targetHanzi = "今年 的 国际 图书 博览会 吸引了 许多 读者",
        targetPinyin = "Jīnnián de guójì túshū bólǎnhuì xīyǐnle xǔduō dúzhě",
        wordChips = listOf("今年:Jīnnián", "国际:guójì", "许多:xǔduō", "图书:túshū", "博览会:bólǎnhuì", "的:de", "读者:dúzhě", "吸引了:xīyǐnle"),
        correctAnswer = "今年,的,国际,图书,博览会,吸引了,许多,读者",
        illustrationRes = 0,
        audioToSpeak = "今年的国际图书博览会吸引了许多读者。"
    ),
    Exercise(
        id = "u263_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kami membuat sebuah grup obrolan wisata di ponsel.",
        targetHanzi = "我们在 手机 上 创建 了 一个 旅游 聊天群",
        targetPinyin = "Wǒmenzài shǒujī shàng chuàngjiàn le yígè lǚyóu liáotiānqún",
        wordChips = listOf("创建:chuàngjiàn", "上:shàng", "手机:shǒujī", "旅游:lǚyóu", "聊天群:liáotiānqún", "我们在:Wǒmenzài", "了:le", "一个:yígè"),
        correctAnswer = "我们在,手机,上,创建,了,一个,旅游,聊天群",
        audioToSpeak = "我们在手机上创建了一个旅游聊天群。"
    )
)

val bab263Stage3Part2Exercises = listOf(
    Exercise(
        id = "u263_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "创建",
        targetPinyin = "chuàngjiàn",
        targetTranslation = "membangun / membuat",
        correctAnswer = "membangun / membuat",
        audioToSpeak = "创建",
        pictureOptions = listOf(
            PictureOption("u263_s3_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u263_s3_p2_p1_1", "membangun / membuat", "", R.drawable.art_city_construction, true),
            PictureOption("u263_s3_p2_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u263_s3_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u263_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "探讨",
        targetPinyin = "tàntǎo",
        targetTranslation = "membahas mendalam",
        correctAnswer = "membahas mendalam",
        audioToSpeak = "探讨",
        pictureOptions = listOf(
            PictureOption("u263_s3_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u263_s3_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u263_s3_p2_p2_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u263_s3_p2_p2_1", "membahas mendalam", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u263_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古典",
        targetPinyin = "gǔdiǎn",
        targetTranslation = "klasik",
        correctAnswer = "klasik",
        audioToSpeak = "古典",
        pictureOptions = listOf(
            PictureOption("u263_s3_p2_q3_pc1_opt2", "klasik", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u263_s3_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u263_s3_p2_q3_pc1_opt4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u263_s3_p2_q3_pc1_opt1", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u263_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宫",
        targetPinyin = "gōng",
        targetTranslation = "istana",
        correctAnswer = "istana",
        audioToSpeak = "宫",
        pictureOptions = listOf(
            PictureOption("u263_s3_p2_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u263_s3_p2_q3_pc2_opt4", "istana", "", R.drawable.art_person_king, true),
            PictureOption("u263_s3_p2_q3_pc2_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u263_s3_p2_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u263_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u263_s3_p2_q3_1", "创建", "chuàngjiàn", "membangun / membuat"),
            MatchPairItem("u263_s3_p2_q3_2", "探讨", "tàntǎo", "membahas mendalam"),
            MatchPairItem("u263_s3_p2_q3_3", "古典", "gǔdiǎn", "klasik"),
            MatchPairItem("u263_s3_p2_q3_4", "宫", "gōng", "istana")
        )
    ),
    Exercise(
        id = "u263_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membangun / membuat",
        sentenceWithBlank = "创建 (________)",
        targetHanzi = "创建",
        targetPinyin = "chuàngjiàn",
        correctAnswer = "chuangjian",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "j", "i", "e", "o", "b", "d"),
        audioToSpeak = "创建"
    ),
    Exercise(
        id = "u263_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membahas mendalam",
        sentenceWithBlank = "探讨 (________)",
        targetHanzi = "探讨",
        targetPinyin = "tàntǎo",
        correctAnswer = "tantao",
        keyboardKeys = listOf("t", "a", "n", "o", "e", "i", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "探讨"
    ),
    Exercise(
        id = "u263_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 围坐 在一起 热烈 探讨 环保 新 办法",
        targetPinyin = "Dàjiā wéizuò zàiyìqǐ rèliè tàntǎo huánbǎo xīn bànfǎ",
        targetTranslation = "Semua duduk melingkar membahas cara baru menjaga lingkungan.",
        options = listOf(
            "Semua duduk melingkar membahas cara baru menjaga lingkungan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semua duduk melingkar membahas cara baru menjaga lingkungan.",
        audioToSpeak = "大家围坐在一起热烈探讨环保新办法。"
    ),
    Exercise(
        id = "u263_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 城市 正在 积极 创建 绿色 宜居 社区",
        targetPinyin = "Zhèzuò chéngshì zhèngzài jījí chuàngjiàn lǜsè yíjū shèqū",
        targetTranslation = "Kota ini sedang aktif membangun lingkungan hijau yang nyaman ditinggali.",
        options = listOf(
            "Kota ini sedang aktif membangun lingkungan hijau yang nyaman ditinggali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kota ini sedang aktif membangun lingkungan hijau yang nyaman ditinggali.",
        audioToSpeak = "这座城市正在积极创建绿色宜居社区。"
    ),
    Exercise(
        id = "u263_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大家 围坐 在一起 热烈 探讨 环保 新 办法",
        targetPinyin = "Dàjiā wéizuò zàiyìqǐ rèliè tàntǎo huánbǎo xīn bànfǎ",
        targetTranslation = "Semua duduk melingkar membahas cara baru menjaga lingkungan.",
        sentenceWithBlank = "Arti dari 「创建」 adalah ________.",
        options = listOf("istana", "klasik", "membangun", "warisan budaya"),
        correctAnswer = "membangun",
        audioToSpeak = "大家围坐在一起热烈探讨环保新办法。"
    ),
    Exercise(
        id = "u263_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua duduk melingkar membahas cara baru menjaga lingkungan.",
        targetHanzi = "大家 围坐 在一起 热烈 探讨 环保 新 办法",
        targetPinyin = "Dàjiā wéizuò zàiyìqǐ rèliè tàntǎo huánbǎo xīn bànfǎ",
        wordChips = listOf("大家:Dàjiā", "环保:huánbǎo", "探讨:tàntǎo", "围坐:wéizuò", "办法:bànfǎ", "新:xīn", "热烈:rèliè", "在一起:zàiyìqǐ"),
        correctAnswer = "大家,围坐,在一起,热烈,探讨,环保,新,办法",
        illustrationRes = 0,
        audioToSpeak = "大家围坐在一起热烈探讨环保新办法。"
    ),
    Exercise(
        id = "u263_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kota ini sedang aktif membangun lingkungan hijau yang nyaman ditinggali.",
        targetHanzi = "这座 城市 正在 积极 创建 绿色 宜居 社区",
        targetPinyin = "Zhèzuò chéngshì zhèngzài jījí chuàngjiàn lǜsè yíjū shèqū",
        wordChips = listOf("积极:jījí", "社区:shèqū", "绿色:lǜsè", "这座:Zhèzuò", "创建:chuàngjiàn", "城市:chéngshì", "宜居:yíjū", "正在:zhèngzài"),
        correctAnswer = "这座,城市,正在,积极,创建,绿色,宜居,社区",
        audioToSpeak = "这座城市正在积极创建绿色宜居社区。"
    )
)
