package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab39Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (宾馆 -> hotel)
    Exercise(
        id = "u39_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宾馆",
        targetPinyin = "bīnguǎn",
        targetTranslation = "hotel",
        correctAnswer = "hotel",
        audioToSpeak = "宾馆",
        pictureOptions = listOf(
            PictureOption("u39_s1_p1_opt1", "hotel", "", R.drawable.art_tour_hotel, true),
            PictureOption("u39_s1_p1_opt2", "paspor", "", R.drawable.ic_tour_passport_abroad, false),
            PictureOption("u39_s1_p1_opt3", "koper", "", R.drawable.art_cloth_bag, false),
            PictureOption("u39_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Pelayanan hotel ini sangat baik.)
    Exercise(
        id = "u39_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelayanan hotel ini kualitasnya sangat baik.",
        targetHanzi = "这 家 宾馆 的 服务 质量 很 好 。",
        targetPinyin = "Zhè jiā bīnguǎn de fúwù zhìliàng hěn hǎo .",
        wordChips = listOf("这:zhè", "家:jiā", "宾馆:bīnguǎn", "的:de", "服务:fúwù", "质量:zhìliàng", "很:hěn", "好:hǎo", "。:."),
        correctAnswer = "这,家,宾馆,的,服务,质量,很,好,。",
        audioToSpeak = "这家宾馆的服务质量很好。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Hotel & Paspor)
    Exercise(
        id = "u39_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s1_p1_m1", "宾馆", "bīnguǎn", "hotel / penginapan"),
            MatchPairItem("u39_s1_p1_m2", "护照", "hùzhào", "paspor"),
            MatchPairItem("u39_s1_p1_m3", "服务", "fúwù", "pelayanan"),
            MatchPairItem("u39_s1_p1_m4", "出国", "chūguó", "ke luar negeri")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (hotel -> bīnguǎn)
    Exercise(
        id = "u39_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hotel / penginapan",
        sentenceWithBlank = "宾馆 (________)",
        targetHanzi = "宾馆",
        targetPinyin = "bīnguǎn",
        correctAnswer = "binguan",
        keyboardKeys = listOf("b", "i", "n", "g", "u", "a", "e", "o", "d", "h", "j", "l"),
        audioToSpeak = "宾馆"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u39_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pergi wisata ke luar negeri harus menunjukkan paspor yang berlaku.",
        targetHanzi = "出国 旅游 必须 出示 有效 护照 。",
        targetPinyin = "Chūguó lǚyóu bìxū chūshì yǒuxiào hùzhào .",
        wordChips = listOf("出国:chūguó", "旅游:lǚyóu", "必须:bìxū", "出示:chūshì", "有效:yǒuxiào", "护照:hùzhào", "。:."),
        correctAnswer = "出国,旅游,必须,出示,有效,护照,。",
        illustrationRes = 0,
        audioToSpeak = "出国旅游必须出示有效护照。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u39_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "宾馆 的 房间 又 干净 又 安静 。",
        targetPinyin = "Bīnguǎn de fángjiān yòu gānjìng yòu ānjìng .",
        targetTranslation = "Kamar di hotel sangat bersih dan tenang.",
        correctAnswer = "Bīnguǎn de fángjiān yòu gānjìng yòu ānjìng .\n宾馆 的 房间 又 干净 又 安静 。",
        options = listOf(
            "Bīnguǎn de fángjiān yòu gānjìng yòu ānjìng .\n宾馆 的 房间 又 干净 又 安静 。",
            "Jiǔdiàn de dàtáng yòu kuānchang yòu míngliàng .\n酒店 的 大堂 又 宽敞 又 明亮 。",
            "Fàndiàn de càiyáo yòu měiwèi yòu kěkǒu .\n饭店 的 菜肴 又 美味 又 可口 。"
        ),
        audioToSpeak = "宾馆的房间又干净又安静。"
    ),

    // 7. Soal 7: Pilihan Gambar (护照 -> paspor)
    Exercise(
        id = "u39_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "护照",
        targetPinyin = "hùzhào",
        targetTranslation = "paspor",
        correctAnswer = "paspor",
        audioToSpeak = "护照",
        pictureOptions = listOf(
            PictureOption("u39_s1_p1_opt7_1", "paspor", "", R.drawable.ic_tour_passport_abroad, true),
            PictureOption("u39_s1_p1_opt7_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u39_s1_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u39_s1_p1_opt7_4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (paspor -> hùzhào)
    Exercise(
        id = "u39_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "paspor",
        sentenceWithBlank = "护照 (________)",
        targetHanzi = "护照",
        targetPinyin = "hùzhào",
        correctAnswer = "huzhao",
        keyboardKeys = listOf("h", "u", "z", "a", "o", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "护照"
    ),

    // 9. Soal 9: Susun Kalimat (Bawa paspormu baik-baik, jangan sampai hilang.)
    Exercise(
        id = "u39_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bawa paspor Anda dengan baik, jangan sampai hilang.",
        targetHanzi = "带 好 你 的 护照 ， 别 弄 丢 了 。",
        targetPinyin = "Dài hǎo nǐ de hùzhào , bié nòng diū le .",
        wordChips = listOf("带:dài", "好:hǎo", "你:nǐ", "的:de", "护照:hùzhào", "，:,", "别:bié", "弄:nòng", "丢:diū", "了:le", "。:."),
        correctAnswer = "带,好,你,的,护照,，,别,弄,丢,了,。",
        audioToSpeak = "带好你的护照，别弄丢了。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Hotel & Paspor)
    Exercise(
        id = "u39_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s1_p1_m10_1", "宾馆", "bīnguǎn", "hotel"),
            MatchPairItem("u39_s1_p1_m10_2", "护照", "hùzhào", "paspor"),
            MatchPairItem("u39_s1_p1_m3", "旅游", "lǚyóu", "wisata"),
            MatchPairItem("u39_s1_p1_m4", "房间", "fángjiān", "kamar")
        )
    )
)

val bab39Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (游客 -> wisatawan)
    Exercise(
        id = "u39_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "游客",
        targetPinyin = "yóukè",
        targetTranslation = "wisatawan",
        correctAnswer = "wisatawan",
        audioToSpeak = "游客",
        pictureOptions = listOf(
            PictureOption("u39_s1_p2_opt1", "wisatawan", "", R.drawable.art_tour_travel, true),
            PictureOption("u39_s1_p2_opt2", "tamu", "", R.drawable.art_two_friends, false),
            PictureOption("u39_s1_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u39_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Banyak turis asing berkunjung ke Tembok Besar.)
    Exercise(
        id = "u39_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak turis asing datang ke Tembok Besar bertamasya.",
        targetHanzi = "很多 外国 游客 来 长城 参观 旅游 。",
        targetPinyin = "Hěnduō wàiguó yóukè lái Chángchéng cānguān lǚyóu .",
        wordChips = listOf("很多:hěnduō", "外国:wàiguó", "游客:yóukè", "来:lái", "长城:Chángchéng", "参观:cānguān", "旅游:lǚyóu", "。:."),
        correctAnswer = "很多,外国,游客,来,长城,参观,旅游,。",
        audioToSpeak = "很多外国游客来长城参观旅游。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Turis & Tamu)
    Exercise(
        id = "u39_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s1_p2_m1", "游客", "yóukè", "wisatawan / turis"),
            MatchPairItem("u39_s1_p2_m2", "客人", "kèrén", "tamu / pengunjung"),
            MatchPairItem("u39_s1_p2_m3", "参观", "cānguān", "berkunjung"),
            MatchPairItem("u39_s1_p2_m4", "家里", "jiālǐ", "di rumah")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (turis -> yóukè)
    Exercise(
        id = "u39_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wisatawan",
        sentenceWithBlank = "游客 (________)",
        targetHanzi = "游客",
        targetPinyin = "yóukè",
        correctAnswer = "youke",
        keyboardKeys = listOf("y", "o", "u", "k", "e", "a", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "游客"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u39_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di rumah kedatangan seorang tamu dari jauh.",
        targetHanzi = "家里 来了 一 位 远方 的 客人 。",
        targetPinyin = "Jiālǐ láile yí wèi yuǎnfāng de kèrén .",
        wordChips = listOf("家里:jiālǐ", "来了:láile", "一:yí", "位:wèi", "远方:yuǎnfāng", "的:de", "客人:kèrén", "。:."),
        correctAnswer = "家里,来了,一,位,远方,的,客人,。",
        illustrationRes = 0,
        audioToSpeak = "家里来了一位远道而来的珍贵客人。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u39_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "游客 们 都 很 喜欢 这里的 风景 。",
        targetPinyin = "Yóukè men dōu hěn xǐhuan zhèlǐde fēngjǐng .",
        targetTranslation = "Para turis sangat menyukai pemandangan di sini.",
        correctAnswer = "Yóukè men dōu hěn xǐhuan zhèlǐde fēngjǐng .\n游客 们 都 很 喜欢 这里的 风景 。",
        options = listOf(
            "Yóukè men dōu hěn xǐhuan zhèlǐde fēngjǐng .\n游客 们 都 很 喜欢 这里的 风景 。",
            "Kèrén men dōu hěn mǎnyì zhèlǐde fúwù .\n客人 们 都 很 满意 这里的 服务 。",
            "Péngyou men dōu hěn xiǎngshòu zhèlǐde jiàqī .\n朋友 们 都 很 享受 这里的 假期 。"
        ),
        audioToSpeak = "游客们都很喜欢这里的风景。"
    ),

    // 7. Soal 7: Pilihan Gambar (客人 -> tamu)
    Exercise(
        id = "u39_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "客人",
        targetPinyin = "kèrén",
        targetTranslation = "tamu",
        correctAnswer = "tamu",
        audioToSpeak = "客人",
        pictureOptions = listOf(
            PictureOption("u39_s1_p2_opt7_1", "tamu", "", R.drawable.art_two_friends, true),
            PictureOption("u39_s1_p2_opt7_2", "turis", "", R.drawable.art_tour_travel, false),
            PictureOption("u39_s1_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u39_s1_p2_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (tamu -> kèrén)
    Exercise(
        id = "u39_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tamu",
        sentenceWithBlank = "客人 (________)",
        targetHanzi = "客人",
        targetPinyin = "kèrén",
        correctAnswer = "keren",
        keyboardKeys = listOf("k", "e", "r", "n", "a", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "客人"
    ),

    // 9. Soal 9: Susun Kalimat (Ibu menyambut tamu yang datang berkunjung.)
    Exercise(
        id = "u39_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu dengan hangat menyambut tamu yang datang.",
        targetHanzi = "妈妈 热情 招待 来访 的 客人 。",
        targetPinyin = "Māma rèqíng zhāodài láifǎng de kèrén .",
        wordChips = listOf("妈妈:māma", "热情:rèqíng", "招待:zhāodài", "来访:láifǎng", "的:de", "客人:kèrén", "。:."),
        correctAnswer = "妈妈,热情,招待,来访,的,客人,。",
        audioToSpeak = "妈妈热情招待来访的客人。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Turis & Tamu)
    Exercise(
        id = "u39_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s1_p2_m10_1", "游客", "yóukè", "turis"),
            MatchPairItem("u39_s1_p2_m10_2", "客人", "kèrén", "tamu"),
            MatchPairItem("u39_s1_p2_m3", "风景", "fēngjǐng", "pemandangan"),
            MatchPairItem("u39_s1_p2_m4", "热情", "rèqíng", "hangat")
        )
    )
)
