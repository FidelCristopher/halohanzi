package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 50 - Stage 1: Dahulu, Setelah & Kemudian
 * Kosakata: 以前 (yǐqián), 以后 (yǐhòu), 后来 (hòulái)
 */

val bab50Stage1Part1Exercises = listOf(
    Exercise(
        id = "u50_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "以前这里是一片农田",
        targetPinyin = "Yǐqián zhèlǐ shìyí piàn nóngtián",
        targetTranslation = "Dahulu di sini adalah hamparan sawah.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("片:piàn", "以前:Yǐqián", "这里:zhèlǐ", "是一:shìyí", "农田:nóngtián"),
        correctAnswer = "以前,这里,是一,片,农田",
        audioToSpeak = "以前这里是一片农田。"
    ),
    Exercise(
        id = "u50_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "毕业以后我想当老师",
        targetPinyin = "Bìyè yǐhòu wǒxiǎng dāng lǎoshī",
        targetTranslation = "Setelah lulus saya ingin menjadi guru.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("以后:yǐhòu", "我想:wǒxiǎng", "毕业:Bìyè", "当:dāng", "老师:lǎoshī"),
        correctAnswer = "毕业,以后,我想,当,老师",
        audioToSpeak = "毕业以后我想当老师。"
    ),
    Exercise(
        id = "u50_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "以前这里是一片农田",
        targetPinyin = "Yǐqián zhèlǐ shìyí piàn nóngtián",
        targetTranslation = "Dahulu di sini adalah hamparan sawah.",
        sentenceWithBlank = "____ 这里 是一 片 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("以前:Yǐqián", "农田:nóngtián", "片:piàn", "这里:zhèlǐ"),
        correctAnswer = "以前,农田",
        audioToSpeak = "以前这里是一片农田。"
    ),
    Exercise(
        id = "u50_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "毕业以后我想当老师",
        targetPinyin = "Bìyè yǐhòu wǒxiǎng dāng lǎoshī",
        targetTranslation = "Setelah lulus saya ingin menjadi guru.",
        sentenceWithBlank = "____ 以后 我想 当 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("毕业:Bìyè", "老师:lǎoshī", "以后:yǐhòu", "我想:wǒxiǎng"),
        correctAnswer = "毕业,老师",
        audioToSpeak = "毕业以后我想当老师。"
    ),
    Exercise(
        id = "u50_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以前",
        targetPinyin = "yǐqián",
        targetTranslation = "dahulu / sebelum",
        correctAnswer = "dahulu / sebelum",
        audioToSpeak = "以前",
        pictureOptions = listOf(
            PictureOption("u50_s1_p1_p1_4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u50_s1_p1_p1_1", "dahulu / sebelum", "", R.drawable.art_pos_front, true),
            PictureOption("u50_s1_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u50_s1_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u50_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以后",
        targetPinyin = "yǐhòu",
        targetTranslation = "setelah / kelak",
        correctAnswer = "setelah / kelak",
        audioToSpeak = "以后",
        pictureOptions = listOf(
            PictureOption("u50_s1_p1_p2_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u50_s1_p1_p2_1", "setelah / kelak", "", R.drawable.art_pos_back, true),
            PictureOption("u50_s1_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u50_s1_p1_p2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u50_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后来",
        targetPinyin = "hòulái",
        targetTranslation = "kemudian / belakangan",
        correctAnswer = "kemudian / belakangan",
        audioToSpeak = "后来",
        pictureOptions = listOf(
            PictureOption("u50_s1_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u50_s1_p1_q3_pc1_opt1", "kemudian / belakangan", "", R.drawable.art_pos_back, true),
            PictureOption("u50_s1_p1_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u50_s1_p1_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u50_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过去",
        targetPinyin = "guòqù",
        targetTranslation = "masa lalu / lewat",
        correctAnswer = "masa lalu / lewat",
        audioToSpeak = "过去",
        pictureOptions = listOf(
            PictureOption("u50_s1_p1_q3_pc2_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u50_s1_p1_q3_pc2_opt1", "masa lalu / lewat", "", R.drawable.art_time_clock, true),
            PictureOption("u50_s1_p1_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u50_s1_p1_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u50_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s1_p1_q3_1", "以前", "yǐqián", "dahulu / sebelum"),
            MatchPairItem("u50_s1_p1_q3_2", "以后", "yǐhòu", "setelah / kelak"),
            MatchPairItem("u50_s1_p1_q3_3", "后来", "hòulái", "kemudian / belakangan"),
            MatchPairItem("u50_s1_p1_q3_4", "过去", "guòqù", "masa lalu / lewat")
        )
    ),
    Exercise(
        id = "u50_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dahulu / sebelum",
        sentenceWithBlank = "以前 (________)",
        targetHanzi = "以前",
        targetPinyin = "yǐqián",
        correctAnswer = "yiqian",
        keyboardKeys = listOf("y", "i", "q", "a", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "以前"
    ),
    Exercise(
        id = "u50_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setelah / kelak",
        sentenceWithBlank = "以后 (________)",
        targetHanzi = "以后",
        targetPinyin = "yǐhòu",
        correctAnswer = "yihou",
        keyboardKeys = listOf("y", "i", "h", "o", "u", "a", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "以后"
    ),
    Exercise(
        id = "u50_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "以前 这里 是一 片 农田",
        targetPinyin = "Yǐqián zhèlǐ shìyí piàn nóngtián",
        targetTranslation = "Dahulu di sini adalah hamparan sawah.",
        options = listOf(
            "Dahulu di sini adalah hamparan sawah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dahulu di sini adalah hamparan sawah.",
        audioToSpeak = "以前这里是一片农田。"
    ),
    Exercise(
        id = "u50_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "毕业 以后 我想 当 老师",
        targetPinyin = "Bìyè yǐhòu wǒxiǎng dāng lǎoshī",
        targetTranslation = "Setelah lulus saya ingin menjadi guru.",
        options = listOf(
            "Setelah lulus saya ingin menjadi guru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah lulus saya ingin menjadi guru.",
        audioToSpeak = "毕业以后我想当老师。"
    ),
    Exercise(
        id = "u50_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "以前 这里 是一 片 农田",
        targetPinyin = "Yǐqián zhèlǐ shìyí piàn nóngtián",
        targetTranslation = "Dahulu di sini adalah hamparan sawah.",
        sentenceWithBlank = "________ di sini adalah hamparan sawah.",
        options = listOf("setelah", "masa lalu", "dahulu", "kemudian"),
        correctAnswer = "dahulu",
        audioToSpeak = "以前这里是一片农田。"
    ),
    Exercise(
        id = "u50_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dahulu di sini adalah hamparan sawah.",
        targetHanzi = "以前 这里 是一 片 农田",
        targetPinyin = "Yǐqián zhèlǐ shìyí piàn nóngtián",
        wordChips = listOf("片:piàn", "以前:Yǐqián", "这里:zhèlǐ", "是一:shìyí", "农田:nóngtián"),
        correctAnswer = "以前,这里,是一,片,农田",
        illustrationRes = 0,
        audioToSpeak = "以前这里是一片农田。"
    ),
    Exercise(
        id = "u50_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah lulus saya ingin menjadi guru.",
        targetHanzi = "毕业 以后 我想 当 老师",
        targetPinyin = "Bìyè yǐhòu wǒxiǎng dāng lǎoshī",
        wordChips = listOf("以后:yǐhòu", "我想:wǒxiǎng", "毕业:Bìyè", "当:dāng", "老师:lǎoshī"),
        correctAnswer = "毕业,以后,我想,当,老师",
        audioToSpeak = "毕业以后我想当老师。"
    )
)

val bab50Stage1Part2Exercises = listOf(
    Exercise(
        id = "u50_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以后",
        targetPinyin = "yǐhòu",
        targetTranslation = "setelah / kelak",
        correctAnswer = "setelah / kelak",
        audioToSpeak = "以后",
        pictureOptions = listOf(
            PictureOption("u50_s1_p2_p1_4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u50_s1_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u50_s1_p2_p1_1", "setelah / kelak", "", R.drawable.art_pos_back, true),
            PictureOption("u50_s1_p2_p1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u50_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后来",
        targetPinyin = "hòulái",
        targetTranslation = "kemudian / belakangan",
        correctAnswer = "kemudian / belakangan",
        audioToSpeak = "后来",
        pictureOptions = listOf(
            PictureOption("u50_s1_p2_p2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u50_s1_p2_p2_1", "kemudian / belakangan", "", R.drawable.art_pos_back, true),
            PictureOption("u50_s1_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u50_s1_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u50_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以前",
        targetPinyin = "yǐqián",
        targetTranslation = "dahulu / sebelum",
        correctAnswer = "dahulu / sebelum",
        audioToSpeak = "以前",
        pictureOptions = listOf(
            PictureOption("u50_s1_p2_q3_pc1_opt1", "dahulu / sebelum", "", R.drawable.art_pos_front, true),
            PictureOption("u50_s1_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u50_s1_p2_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u50_s1_p2_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u50_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过去",
        targetPinyin = "guòqù",
        targetTranslation = "masa lalu / lewat",
        correctAnswer = "masa lalu / lewat",
        audioToSpeak = "过去",
        pictureOptions = listOf(
            PictureOption("u50_s1_p2_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u50_s1_p2_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u50_s1_p2_q3_pc2_opt3", "masa lalu / lewat", "", R.drawable.art_time_clock, true),
            PictureOption("u50_s1_p2_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u50_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u50_s1_p2_q3_1", "以后", "yǐhòu", "setelah / kelak"),
            MatchPairItem("u50_s1_p2_q3_2", "后来", "hòulái", "kemudian / belakangan"),
            MatchPairItem("u50_s1_p2_q3_3", "以前", "yǐqián", "dahulu / sebelum"),
            MatchPairItem("u50_s1_p2_q3_4", "过去", "guòqù", "masa lalu / lewat")
        )
    ),
    Exercise(
        id = "u50_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setelah / kelak",
        sentenceWithBlank = "以后 (________)",
        targetHanzi = "以后",
        targetPinyin = "yǐhòu",
        correctAnswer = "yihou",
        keyboardKeys = listOf("y", "i", "h", "o", "u", "a", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "以后"
    ),
    Exercise(
        id = "u50_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemudian / belakangan",
        sentenceWithBlank = "后来 (________)",
        targetHanzi = "后来",
        targetPinyin = "hòulái",
        correctAnswer = "houlai",
        keyboardKeys = listOf("h", "o", "u", "l", "a", "i", "e", "b", "d", "g", "j", "m"),
        audioToSpeak = "后来"
    ),
    Exercise(
        id = "u50_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我以前 不太会 做饭后来 跟着妈妈 慢慢学会了 很多拿手菜",
        targetPinyin = "Wǒyǐqián bútàihuì zuòfànhòulái gēnzhemāma mànmànxuéhuìle hěnduōnáshǒucài",
        targetTranslation = "Dulu saya kurang bisa memasak, belakangan belajar dari ibu sampai mahir banyak menu.",
        options = listOf(
            "Dulu saya kurang bisa memasak, belakangan belajar dari ibu sampai mahir banyak menu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dulu saya kurang bisa memasak, belakangan belajar dari ibu sampai mahir banyak menu.",
        audioToSpeak = "我以前不太会做饭后来跟着妈妈慢慢学会了很多拿手菜。"
    ),
    Exercise(
        id = "u50_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "以后无论 走到哪里 我们都要 保持 联系常 聚聚",
        targetPinyin = "Yǐhòuwúlùn zǒudàonǎlǐ wǒmendōuyào bǎochí liánxìcháng jùju",
        targetTranslation = "Kelak ke mana pun melangkah, kita harus tetap menjaga kontak dan sering berkumpul.",
        options = listOf(
            "Kelak ke mana pun melangkah, kita harus tetap menjaga kontak dan sering berkumpul.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kelak ke mana pun melangkah, kita harus tetap menjaga kontak dan sering berkumpul.",
        audioToSpeak = "以后无论走到哪里我们都要保持联系常聚聚。"
    ),
    Exercise(
        id = "u50_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我以前 不太会 做饭后来 跟着妈妈 慢慢学会了 很多拿手菜",
        targetPinyin = "Wǒyǐqián bútàihuì zuòfànhòulái gēnzhemāma mànmànxuéhuìle hěnduōnáshǒucài",
        targetTranslation = "Dulu saya kurang bisa memasak, belakangan belajar dari ibu sampai mahir banyak menu.",
        sentenceWithBlank = "Arti dari 「以后」 adalah ________.",
        options = listOf("setelah", "masa lalu", "dahulu", "kemudian"),
        correctAnswer = "setelah",
        audioToSpeak = "我以前不太会做饭后来跟着妈妈慢慢学会了很多拿手菜。"
    ),
    Exercise(
        id = "u50_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dulu saya kurang bisa memasak, belakangan belajar dari ibu sampai mahir banyak menu.",
        targetHanzi = "我以前 不太会 做饭后来 跟着妈妈 慢慢学会了 很多拿手菜",
        targetPinyin = "Wǒyǐqián bútàihuì zuòfànhòulái gēnzhemāma mànmànxuéhuìle hěnduōnáshǒucài",
        wordChips = listOf("很多拿手菜:hěnduōnáshǒucài", "不太会:bútàihuì", "慢慢学会了:mànmànxuéhuìle", "做饭后来:zuòfànhòulái", "我以前:Wǒyǐqián", "跟着妈妈:gēnzhemāma"),
        correctAnswer = "我以前,不太会,做饭后来,跟着妈妈,慢慢学会了,很多拿手菜",
        illustrationRes = 0,
        audioToSpeak = "我以前不太会做饭后来跟着妈妈慢慢学会了很多拿手菜。"
    ),
    Exercise(
        id = "u50_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kelak ke mana pun melangkah, kita harus tetap menjaga kontak dan sering berkumpul.",
        targetHanzi = "以后无论 走到哪里 我们都要 保持 联系常 聚聚",
        targetPinyin = "Yǐhòuwúlùn zǒudàonǎlǐ wǒmendōuyào bǎochí liánxìcháng jùju",
        wordChips = listOf("走到哪里:zǒudàonǎlǐ", "以后无论:Yǐhòuwúlùn", "联系常:liánxìcháng", "保持:bǎochí", "聚聚:jùju", "我们都要:wǒmendōuyào"),
        correctAnswer = "以后无论,走到哪里,我们都要,保持,联系常,聚聚",
        audioToSpeak = "以后无论走到哪里我们都要保持联系常聚聚。"
    )
)
