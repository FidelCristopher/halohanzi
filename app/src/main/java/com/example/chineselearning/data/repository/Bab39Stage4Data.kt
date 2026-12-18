package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab39Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (拍照 -> memotret)
    Exercise(
        id = "u39_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拍照",
        targetPinyin = "pāizhào",
        targetTranslation = "memotret",
        correctAnswer = "memotret",
        audioToSpeak = "拍照",
        pictureOptions = listOf(
            PictureOption("u39_s4_p1_opt1", "memotret", "", R.drawable.ic_digi_camera_photo, true),
            PictureOption("u39_s4_p1_opt2", "turis", "", R.drawable.art_tour_travel, false),
            PictureOption("u39_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u39_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Banyak orang berhenti berfoto di bawah pohon.)
    Exercise(
        id = "u39_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak orang berhenti memotret di bawah pohon.",
        targetHanzi = "很多 人 停 下来 在 树 下 拍照 。",
        targetPinyin = "Hěnduō rén tíng xiàlái zài shù xià pāizhào .",
        wordChips = listOf("很多:hěnduō", "人:rén", "停:tíng", "下来:xiàlái", "在:zài", "树:shù", "下:xià", "拍照:pāizhào", "。:."),
        correctAnswer = "很多,人,停,下来,在,树,下,拍照,。",
        audioToSpeak = "很多人停下来在树下拍照。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Memotret & Negara)
    Exercise(
        id = "u39_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s4_p1_m1", "拍照", "pāizhào", "mengambil foto"),
            MatchPairItem("u39_s4_p1_m2", "国家", "guójiā", "negara"),
            MatchPairItem("u39_s4_p1_m3", "文化", "wénhuà", "kebudayaan"),
            MatchPairItem("u39_s4_p1_m4", "习俗", "xísú", "adat istiadat")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (memotret -> pāizhào)
    Exercise(
        id = "u39_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengambil foto",
        sentenceWithBlank = "拍照 (________)",
        targetHanzi = "拍照",
        targetPinyin = "pāizhào",
        correctAnswer = "paizhao",
        keyboardKeys = listOf("p", "a", "i", "z", "h", "o", "e", "u", "b", "d", "g", "j"),
        audioToSpeak = "拍照"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u39_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Negara berbeda memiliki ciri budaya dan adat istiadat.",
        targetHanzi = "不同 国家 有 各自 特色 的 文化 习俗 。",
        targetPinyin = "Bùtóng guójiā yǒu gèzì tèsè de wénhuà xísú .",
        wordChips = listOf("不同:bùtóng", "国家:guójiā", "有:yǒu", "各自:gèzì", "特色:tèsè", "的:de", "文化:wénhuà", "习俗:xísú", "。:."),
        correctAnswer = "不同,国家,有,各自,特色,的,文化,习俗,。",
        illustrationRes = 0,
        audioToSpeak = "不同国家有着各自特色的传统文化习俗。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u39_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请问 我 能 和 您 一起 拍照 吗 ？",
        targetPinyin = "Qǐngwèn wǒ néng hé nín yìqǐ pāizhào ma ?",
        targetTranslation = "Bolehkah saya berfoto bersama Anda?",
        correctAnswer = "Qǐngwèn wǒ néng hé nín yìqǐ pāizhào ma ?\n请问 我 能 和 您 一起 拍照 吗 ？",
        options = listOf(
            "Qǐngwèn wǒ néng hé nín yìqǐ pāizhào ma ?\n请问 我 能 和 您 一起 拍照 吗 ？",
            "Qǐngwèn wǒ néng hé nǐmen yìqǐ héyǐng ma ?\n请问 我 能 和 你们 一起 合影 吗 ？",
            "Qǐngwèn wǒ néng hé tāmen yìqǐ jiāoliú ma ?\n请问 我 能 和 他们 一起 交流 吗 ？"
        ),
        audioToSpeak = "请问我能和您一起拍照吗？"
    ),

    // 7. Soal 7: Pilihan Gambar (国家 -> negara)
    Exercise(
        id = "u39_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "国家",
        targetPinyin = "guójiā",
        targetTranslation = "negara",
        correctAnswer = "negara",
        audioToSpeak = "国家",
        pictureOptions = listOf(
            PictureOption("u39_s4_p1_opt7_1", "negara", "", R.drawable.art_tour_travel, true),
            PictureOption("u39_s4_p1_opt7_2", "paspor", "", R.drawable.ic_tour_passport_abroad, false),
            PictureOption("u39_s4_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u39_s4_p1_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (negara -> guójiā)
    Exercise(
        id = "u39_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "negara",
        sentenceWithBlank = "国家 (________)",
        targetHanzi = "国家",
        targetPinyin = "guójiā",
        correctAnswer = "guojia",
        keyboardKeys = listOf("g", "u", "o", "j", "i", "a", "e", "b", "d", "h", "l", "m"),
        audioToSpeak = "国家"
    ),

    // 9. Soal 9: Susun Kalimat (Dia pernah ke banyak negara di dunia.)
    Exercise(
        id = "u39_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia pernah pergi ke banyak negara di dunia berwisata.",
        targetHanzi = "他 去 过 世界 上 很多 国家 旅游 。",
        targetPinyin = "Tā qù guo shìjiè shang hěnduō guójiā lǚyóu .",
        wordChips = listOf("他:tā", "去:qù", "过:guo", "世界:shìjiè", "上:shang", "很多:hěnduō", "国家:guójiā", "旅游:lǚyóu", "。:."),
        correctAnswer = "他,去,过,世界,上,很多,国家,旅游,。",
        audioToSpeak = "他去过世界上很多国家旅游。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Foto & Negara)
    Exercise(
        id = "u39_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s4_p1_m10_1", "拍照", "pāizhào", "memotret"),
            MatchPairItem("u39_s4_p1_m10_2", "国家", "guójiā", "negara"),
            MatchPairItem("u39_s4_p1_m3", "特色", "tèsè", "keunikan khas"),
            MatchPairItem("u39_s4_p1_m4", "世界", "shìjiè", "dunia")
        )
    )
)

val bab39Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (世界 -> dunia)
    Exercise(
        id = "u39_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "世界",
        targetPinyin = "shìjiè",
        targetTranslation = "dunia",
        correctAnswer = "dunia",
        audioToSpeak = "世界",
        pictureOptions = listOf(
            PictureOption("u39_s4_p2_opt1", "dunia", "", R.drawable.art_tour_travel, true),
            PictureOption("u39_s4_p2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u39_s4_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u39_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kaum muda perlu melihat indahnya dunia.)
    Exercise(
        id = "u39_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kaum muda harus pergi keluar melihat indahnya dunia.",
        targetHanzi = "年轻人 要 出去 看看 精彩 的 世界 。",
        targetPinyin = "Niánqīngrén yào chūqù kànkan jīngcǎi de shìjiè .",
        wordChips = listOf("年轻人:niánqīngrén", "要:yào", "出去:chūqù", "看看:kànkan", "精彩:jīngcǎi", "的:de", "世界:shìjiè", "。:."),
        correctAnswer = "年轻人,要,出去,看看,精彩,的,世界,。",
        audioToSpeak = "年轻人应该多出去走走，看看外面精彩的大千世界。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Dunia & Luar Kota)
    Exercise(
        id = "u39_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s4_p2_m1", "世界", "shìjiè", "dunia"),
            MatchPairItem("u39_s4_p2_m2", "外地", "wàidì", "luar kota"),
            MatchPairItem("u39_s4_p2_m3", "出差", "chūchāi", "dinas luar"),
            MatchPairItem("u39_s4_p2_m4", "特产", "tèchǎn", "oleh-oleh khas")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (dunia -> shìjiè)
    Exercise(
        id = "u39_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dunia",
        sentenceWithBlank = "世界 (________)",
        targetHanzi = "世界",
        targetPinyin = "shìjiè",
        correctAnswer = "shijie",
        keyboardKeys = listOf("s", "h", "i", "j", "e", "a", "o", "u", "b", "d", "g", "l"),
        audioToSpeak = "世界"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u39_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia dinas luar kota membawa pulang oleh-oleh.",
        targetHanzi = "他 从 外地 出差 带 回来 了 特产 。",
        targetPinyin = "Tā cóng wàidì chūchāi dài huílái le tèchǎn .",
        wordChips = listOf("他:tā", "从:cóng", "外地:wàidì", "出差:chūchāi", "带:dài", "回来:huílái", "了:le", "特产:tèchǎn", "。:."),
        correctAnswer = "他,从,外地,出差,带,回来,了,特产,。",
        illustrationRes = 0,
        audioToSpeak = "他刚从外地出差回来，带了不少当地特产。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u39_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "很多 朋友 从 外地 来到 这里 学习 。",
        targetPinyin = "Hěnduō péngyou cóng wàidì láidào zhèlǐ xuéxí .",
        targetTranslation = "Banyak teman dari luar kota datang ke sini belajar.",
        correctAnswer = "Hěnduō péngyou cóng wàidì láidào zhèlǐ xuéxí .\n很多 朋友 从 外地 来到 这里 学习 。",
        options = listOf(
            "Hěnduō péngyou cóng wàidì láidào zhèlǐ xuéxí .\n很多 朋友 从 外地 来到 这里 学习 。",
            "Hěnduō tóngxué cóng yuǎnfāng láidào zhèlǐ niànshū .\n很多 同学 从 远方 来到 这里 念书 。",
            "Hěnduō yóukè cóng wàishěng láidào zhèlǐ yóuwán .\n很多 游客 从 外省 来到 这里 游玩 。"
        ),
        audioToSpeak = "很多朋友从外地来到这里学习。"
    ),

    // 7. Soal 7: Pilihan Gambar (外地 -> luar kota)
    Exercise(
        id = "u39_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外地",
        targetPinyin = "wàidì",
        targetTranslation = "luar kota",
        correctAnswer = "luar kota",
        audioToSpeak = "外地",
        pictureOptions = listOf(
            PictureOption("u39_s4_p2_opt7_1", "luar kota", "", R.drawable.ic_tour_airplane_fly, true),
            PictureOption("u39_s4_p2_opt7_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u39_s4_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u39_s4_p2_opt7_4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (luar kota -> wàidì)
    Exercise(
        id = "u39_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luar kota",
        sentenceWithBlank = "外地 (________)",
        targetHanzi = "外地",
        targetPinyin = "wàidì",
        correctAnswer = "waidi",
        keyboardKeys = listOf("w", "a", "i", "d", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "外地"
    ),

    // 9. Soal 9: Susun Kalimat (Seluruh dunia ada orang belajar bahasa Mandarin.)
    Exercise(
        id = "u39_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di seluruh dunia ada orang yang belajar bahasa Mandarin.",
        targetHanzi = "全 世界 都 有 人 在 学习 汉语 。",
        targetPinyin = "Quán shìjiè dōu yǒu rén zài xuéxí Hànyǔ .",
        wordChips = listOf("全:quán", "世界:shìjiè", "都:dōu", "有:yǒu", "人:rén", "在:zài", "学习:xuéxí", "汉语:Hànyǔ", "。:."),
        correctAnswer = "全,世界,都,有,人,在,学习,汉语,。",
        audioToSpeak = "全世界都有人在学习汉语。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Dunia & Luar Kota)
    Exercise(
        id = "u39_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s4_p2_m10_1", "世界", "shìjiè", "dunia"),
            MatchPairItem("u39_s4_p2_m10_2", "外地", "wàidì", "luar kota"),
            MatchPairItem("u39_s4_p2_m3", "精彩", "jīngcǎi", "luar biasa"),
            MatchPairItem("u39_s4_p2_m4", "学习", "xuéxí", "belajar")
        )
    )
)
