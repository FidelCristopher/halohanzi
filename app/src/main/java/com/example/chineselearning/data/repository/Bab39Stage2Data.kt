package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab39Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (做客 -> bertamu)
    Exercise(
        id = "u39_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "做客",
        targetPinyin = "zuòkè",
        targetTranslation = "bertamu",
        correctAnswer = "bertamu",
        audioToSpeak = "做客",
        pictureOptions = listOf(
            PictureOption("u39_s2_p1_opt1", "bertamu", "", R.drawable.ic_etq_welcome_door, true),
            PictureOption("u39_s2_p1_opt2", "mentraktir", "", R.drawable.art_food_restaurant, false),
            PictureOption("u39_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u39_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Malam Minggu saya pergi bertamu ke rumah teman.)
    Exercise(
        id = "u39_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam Sabtu saya pergi bertamu ke rumah teman.",
        targetHanzi = "周六 晚上 我 去 朋友 家 做客 。",
        targetPinyin = "Zhōuliù wǎnshang wǒ qù péngyou jiā zuòkè .",
        wordChips = listOf("周六:Zhōuliù", "晚上:wǎnshang", "我:wǒ", "去:qù", "朋友:péngyou", "家:jiā", "做客:zuòkè", "。:."),
        correctAnswer = "周六,晚上,我,去,朋友,家,做客,。",
        audioToSpeak = "这个星期六晚上我打算去朋友家做客。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Bertamu & Mentraktir)
    Exercise(
        id = "u39_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s2_p1_m1", "做客", "zuòkè", "bertamu"),
            MatchPairItem("u39_s2_p1_m2", "请客", "qǐngkè", "mentraktir"),
            MatchPairItem("u39_s2_p1_m3", "朋友", "péngyou", "teman"),
            MatchPairItem("u39_s2_p1_m4", "考试", "kǎoshì", "ujian")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (bertamu -> zuòkè)
    Exercise(
        id = "u39_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertamu",
        sentenceWithBlank = "做客 (________)",
        targetHanzi = "做客",
        targetPinyin = "zuòkè",
        correctAnswer = "zuoke",
        keyboardKeys = listOf("z", "u", "o", "k", "e", "a", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "做客"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u39_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selesai ujian hari ini, saya yang mentraktir makan.",
        targetHanzi = "今天 考完 试 ， 我 来 请客 吃饭 。",
        targetPinyin = "Jīntiān kǎowán shì , wǒ lái qǐngkè chīfàn .",
        wordChips = listOf("今天:jīntiān", "考完:kǎowán", "试:shì", "，:,", "我:wǒ", "来:lái", "请客:qǐngkè", "吃饭:chīfàn", "。:."),
        correctAnswer = "今天,考完,试,，,我,来,请客,吃饭,。",
        illustrationRes = 0,
        audioToSpeak = "今天考完试，我来请客吃饭。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u39_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "欢迎 你们 常 来 我们 家 做客 。",
        targetPinyin = "Huānyíng nǐmen cháng lái wǒmen jiā zuòkè .",
        targetTranslation = "Selamat datang sering datang ke rumah kami bertamu.",
        correctAnswer = "Huānyíng nǐmen cháng lái wǒmen jiā zuòkè .\n欢迎 你们 常 来 我们 家 做客 。",
        options = listOf(
            "Huānyíng nǐmen cháng lái wǒmen jiā zuòkè .\n欢迎 你们 常 来 我们 家 做客 。",
            "Huānyíng nǐmen cháng lái wǒmen xuéxiào cānguān .\n欢迎 你们 常 来 我们 学校 参观 。",
            "Huānyíng nǐmen cháng lái wǒmen chéngshì lǚyóu .\n欢迎 你们 常 来 我们 城市 旅游 。"
        ),
        audioToSpeak = "欢迎你们常来我们家做客。"
    ),

    // 7. Soal 7: Pilihan Gambar (请客 -> mentraktir)
    Exercise(
        id = "u39_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "请客",
        targetPinyin = "qǐngkè",
        targetTranslation = "mentraktir",
        correctAnswer = "mentraktir",
        audioToSpeak = "请客",
        pictureOptions = listOf(
            PictureOption("u39_s2_p1_opt7_1", "mentraktir", "", R.drawable.art_food_restaurant, true),
            PictureOption("u39_s2_p1_opt7_2", "bertamu", "", R.drawable.ic_etq_welcome_door, false),
            PictureOption("u39_s2_p1_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u39_s2_p1_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (mentraktir -> qǐngkè)
    Exercise(
        id = "u39_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mentraktir",
        sentenceWithBlank = "请客 (________)",
        targetHanzi = "请客",
        targetPinyin = "qǐngkè",
        correctAnswer = "qingke",
        keyboardKeys = listOf("q", "i", "n", "g", "k", "e", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "请客"
    ),

    // 9. Soal 9: Susun Kalimat (Paman mentraktir kami makan bebek panggang.)
    Exercise(
        id = "u39_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan paman mentraktir kami makan bebek panggang.",
        targetHanzi = "周末 叔叔 请客 带 我们 吃 烤鸭 。",
        targetPinyin = "Zhōumò shūshu qǐngkè dài wǒmen chī kǎoyā .",
        wordChips = listOf("周末:zhōumò", "叔叔:shūshu", "请客:qǐngkè", "带:dài", "我们:wǒmen", "吃:chī", "烤鸭:kǎoyā", "。:."),
        correctAnswer = "周末,叔叔,请客,带,我们,吃,烤鸭,。",
        audioToSpeak = "周末叔叔请客带我们吃烤鸭。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Bertamu & Traktir)
    Exercise(
        id = "u39_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s2_p1_m10_1", "做客", "zuòkè", "bertamu"),
            MatchPairItem("u39_s2_p1_m10_2", "请客", "qǐngkè", "mentraktir"),
            MatchPairItem("u39_s2_p1_m3", "烤鸭", "kǎoyā", "bebek panggang"),
            MatchPairItem("u39_s2_p1_m4", "经常", "jīngcháng", "sering")
        )
    )
)

val bab39Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (欢迎 -> menyambut)
    Exercise(
        id = "u39_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "欢迎",
        targetPinyin = "huānyíng",
        targetTranslation = "menyambut",
        correctAnswer = "menyambut",
        audioToSpeak = "欢迎",
        pictureOptions = listOf(
            PictureOption("u39_s2_p2_opt1", "menyambut", "", R.drawable.ic_etq_welcome, true),
            PictureOption("u39_s2_p2_opt2", "kado", "", R.drawable.ic_etq_gift_giving, false),
            PictureOption("u39_s2_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u39_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Menyambut murid baru di kelas kami.)
    Exercise(
        id = "u39_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menyambut hangat murid baru datang ke kelas kami.",
        targetHanzi = "热烈 欢迎 新 同学 来到 我们 班 。",
        targetPinyin = "Rèliè huānyíng xīn tóngxué láidào wǒmen bān .",
        wordChips = listOf("热烈:rèliè", "欢迎:huānyíng", "新:xīn", "同学:tóngxué", "来到:láidào", "我们:wǒmen", "班:bān", "。:."),
        correctAnswer = "热烈,欢迎,新,同学,来到,我们,班,。",
        audioToSpeak = "热烈欢迎新同学们加入我们这个优秀的班集体。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Menyambut & Hadiah)
    Exercise(
        id = "u39_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s2_p2_m1", "欢迎", "huānyíng", "menyambut"),
            MatchPairItem("u39_s2_p2_m2", "礼物", "lǐwù", "kado / hadiah"),
            MatchPairItem("u39_s2_p2_m3", "同学", "tóngxué", "teman sekelas"),
            MatchPairItem("u39_s2_p2_m4", "生日", "shēngrì", "ulang tahun")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (menyambut -> huānyíng)
    Exercise(
        id = "u39_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyambut",
        sentenceWithBlank = "欢迎 (________)",
        targetHanzi = "欢迎",
        targetPinyin = "huānyíng",
        correctAnswer = "huanying",
        keyboardKeys = listOf("h", "u", "a", "n", "y", "i", "g", "e", "o", "b", "d", "j"),
        audioToSpeak = "欢迎"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u39_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ini adalah hadiah yang saya bawa pulang.",
        targetHanzi = "这是 我 专程 带 回来 的 礼物 。",
        targetPinyin = "Zhèshì wǒ zhuānchéng dài huílái de lǐwù .",
        wordChips = listOf("这是:zhèshì", "我:wǒ", "专程:zhuānchéng", "带:dài", "回来:huílái", "的:de", "礼物:lǐwù", "。:."),
        correctAnswer = "这是,我,专程,带,回来,的,礼物,。",
        illustrationRes = 0,
        audioToSpeak = "这是我专门从云南带回来的特色伴手礼礼物。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u39_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 鼓掌 热情 欢迎 新 老师 。",
        targetPinyin = "Dàjiā gǔzhǎng rèqíng huānyíng xīn lǎoshī .",
        targetTranslation = "Semua bertepuk tangan menyambut guru baru.",
        correctAnswer = "Dàjiā gǔzhǎng rèqíng huānyíng xīn lǎoshī .\n大家 鼓掌 热情 欢迎 新 老师 。",
        options = listOf(
            "Dàjiā gǔzhǎng rèqíng huānyíng xīn lǎoshī .\n大家 鼓掌 热情 欢迎 新 老师 。",
            "Dàjiā qǐlì lǐmào wènhòu lǎo xiàozhǎng .\n大家 起立 礼貌 问候 老 校长 。",
            "Dàjiā wēixiào chéngkěn huānyíng xīn péngyou .\n大家 微笑 诚恳 欢迎 新 朋友 。"
        ),
        audioToSpeak = "大家鼓掌热情欢迎新老师。"
    ),

    // 7. Soal 7: Pilihan Gambar (礼物 -> kado / hadiah)
    Exercise(
        id = "u39_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "礼物",
        targetPinyin = "lǐwù",
        targetTranslation = "kado / hadiah",
        correctAnswer = "kado / hadiah",
        audioToSpeak = "礼物",
        pictureOptions = listOf(
            PictureOption("u39_s2_p2_opt7_1", "kado / hadiah", "", R.drawable.ic_etq_gift_giving, true),
            PictureOption("u39_s2_p2_opt7_2", "menyambut", "", R.drawable.ic_etq_welcome, false),
            PictureOption("u39_s2_p2_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u39_s2_p2_opt7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (hadiah -> lǐwù)
    Exercise(
        id = "u39_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kado / hadiah",
        sentenceWithBlank = "礼物 (________)",
        targetHanzi = "礼物",
        targetPinyin = "lǐwù",
        correctAnswer = "liwu",
        keyboardKeys = listOf("l", "i", "w", "u", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "礼物"
    ),

    // 9. Soal 9: Susun Kalimat (Saya menyiapkan hadiah ulang tahun untuk ibu.)
    Exercise(
        id = "u39_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya menyiapkan kado ulang tahun untuk ibu.",
        targetHanzi = "我 为 妈妈 准备 了 生日 礼物 。",
        targetPinyin = "Wǒ wèi māma zhǔnbèi le shēngrì lǐwù .",
        wordChips = listOf("我:wǒ", "为:wèi", "妈妈:māma", "准备:zhǔnbèi", "了:le", "生日:shēngrì", "礼物:lǐwù", "。:."),
        correctAnswer = "我,为,妈妈,准备,了,生日,礼物,。",
        audioToSpeak = "我为妈妈准备了生日礼物。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Menyambut & Hadiah)
    Exercise(
        id = "u39_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s2_p2_m10_1", "欢迎", "huānyíng", "menyambut"),
            MatchPairItem("u39_s2_p2_m10_2", "礼物", "lǐwù", "kado"),
            MatchPairItem("u39_s2_p2_m3", "准备", "zhǔnbèi", "menyiapkan"),
            MatchPairItem("u39_s2_p2_m4", "热烈", "rèliè", "meriah")
        )
    )
)
