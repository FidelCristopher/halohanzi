package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab47Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (名人 -> tokoh terkenal)
    Exercise(
        id = "u47_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名人",
        targetPinyin = "míngrén",
        targetTranslation = "tokoh terkenal",
        correctAnswer = "tokoh terkenal",
        audioToSpeak = "名人",
        pictureOptions = listOf(
            PictureOption("u47_s4_p1_opt1", "tokoh terkenal", "", R.drawable.art_person_guru, true),
            PictureOption("u47_s4_p1_opt2", "tiket", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u47_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u47_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Jam ke-3 pagi ini adalah seni musik.)
    Exercise(
        id = "u47_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jam ke-3 pagi hari adalah pelajaran seni musik.",
        targetHanzi = "上午 第三 节 是 音乐 艺术 课 。",
        targetPinyin = "Shàngwǔ dìsān jié shì yīnyuè yìshù kè .",
        wordChips = listOf("上午:Shàngwǔ", "第三:dìsān", "节:jié", "是:shì", "音乐:yīnyuè", "艺术:yìshù", "课:kè", "。:."),
        correctAnswer = "上午,第三,节,是,音乐,艺术,课,。",
        audioToSpeak = "上午第三节是大家最喜爱的中国传统历史文化课。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Sesi Jam & Tokoh Masyhur)
    Exercise(
        id = "u47_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s4_p1_m1", "节", "jié", "sesi / jam pelajaran"),
            MatchPairItem("u47_s4_p1_m2", "名人", "míngrén", "tokoh masyhur"),
            MatchPairItem("u47_s4_p1_m3", "艺术", "yìshù", "seni estetika"),
            MatchPairItem("u47_s4_p1_m4", "事迹", "shìjì", "kisah teladan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (jam pelajaran -> jié)
    Exercise(
        id = "u47_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jam pelajaran",
        sentenceWithBlank = "节 (________)",
        targetHanzi = "节",
        targetPinyin = "jié",
        correctAnswer = "jie",
        keyboardKeys = listOf("j", "i", "e", "a", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "节"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u47_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Museum memamerkan banyak kisah teladan tokoh sejarah.",
        targetHanzi = "博物馆 展出 许多 历史 名人 事迹 。",
        targetPinyin = "Bówùguǎn zhǎnchū xǔduō lìshǐ míngrén shìjì .",
        wordChips = listOf("博物馆:Bówùguǎn", "展出:zhǎnchū", "许多:xǔduō", "历史:lìshǐ", "名人:míngrén", "事迹:shìjì", "。:."),
        correctAnswer = "博物馆,展出,许多,历史,名人,事迹,。",
        illustrationRes = 0,
        audioToSpeak = "展览馆展示了数十位对世界科学做出巨大贡献的历史名人。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u47_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 我们 上 了 四 节 课 。",
        targetPinyin = "Jīntiān wǒmen shàng le sì jié kè .",
        targetTranslation = "Hari ini kami ada empat jam pelajaran.",
        correctAnswer = "Jīntiān wǒmen shàng le sì jié kè .\n今天 我们 上 了 四 节 课 。",
        options = listOf(
            "Jīntiān wǒmen shàng le sì jié kè .\n今天 我们 上 了 四 节 课 。",
            "Zuótiān lǎoshī jiǎng le liǎng mén kè .\n昨天 老师 讲 了 两 门 课 。",
            "Míngtiān dàjiā tīng le sān táng kè .\n明天 大家 听 了 三 堂 课 。"
        ),
        audioToSpeak = "今天我们上了四节课。"
    ),

    // 7. Soal 7: Pilihan Gambar (节 -> sesi jam pelajaran)
    Exercise(
        id = "u47_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节",
        targetPinyin = "jié",
        targetTranslation = "jam pelajaran",
        correctAnswer = "jam pelajaran",
        audioToSpeak = "节",
        pictureOptions = listOf(
            PictureOption("u47_s4_p1_opt7_1", "jam pelajaran", "", R.drawable.art_edu_study, true),
            PictureOption("u47_s4_p1_opt7_2", "lukisan", "", R.drawable.art_hobby_painting, false),
            PictureOption("u47_s4_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u47_s4_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (tokoh ternama -> míngrén)
    Exercise(
        id = "u47_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "figur ternama / tokoh",
        sentenceWithBlank = "名人 (________)",
        targetHanzi = "名人",
        targetPinyin = "míngrén",
        correctAnswer = "mingren",
        keyboardKeys = listOf("m", "i", "n", "g", "r", "e", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "名人"
    ),

    // 9. Soal 9: Susun Kalimat (Biografi ini mencatat kisah tokoh dunia.)
    Exercise(
        id = "u47_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buku biografi ini mencatat kisah tokoh dunia.",
        targetHanzi = "这 本 传记 记录 世界 名人 故事 。",
        targetPinyin = "Zhè běn zhuànjì jìlù shìjiè míngrén gùshi .",
        wordChips = listOf("这:Zhè", "本:běn", "传记:zhuànjì", "记录:jìlù", "世界:shìjiè", "名人:míngrén", "故事:gùshi", "。:."),
        correctAnswer = "这,本,传记,记录,世界,名人,故事,。",
        audioToSpeak = "这本传记记录世界名人故事。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Sesi & Tokoh)
    Exercise(
        id = "u47_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s4_p1_m10_1", "节", "jié", "jam pelajaran"),
            MatchPairItem("u47_s4_p1_m10_2", "名人", "míngrén", "tokoh ternama"),
            MatchPairItem("u47_s4_p1_m3", "传记", "zhuànjì", "biografi buku"),
            MatchPairItem("u47_s4_p1_m4", "记录", "jìlù", "mencatat")
        )
    )
)

val bab47Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (张 -> lembar keping tiket)
    Exercise(
        id = "u47_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "张",
        targetPinyin = "zhāng",
        targetTranslation = "selembar",
        correctAnswer = "selembar",
        audioToSpeak = "张",
        pictureOptions = listOf(
            PictureOption("u47_s4_p2_opt1", "selembar", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u47_s4_p2_opt2", "buku", "", R.drawable.ic_story_book_open, false),
            PictureOption("u47_s4_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u47_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Simpan baik-baik tiket konser musik ini.)
    Exercise(
        id = "u47_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong simpan baik-baik selembar tiket konser ini.",
        targetHanzi = "请 收好 这 一 张 音乐会 门票 。",
        targetPinyin = "Qǐng shōuhǎo zhè yì zhāng yīnyuèhuì ménpiào .",
        wordChips = listOf("请:Qǐng", "收好:shōuhǎo", "这:zhè", "一:yì", "张:zhāng", "音乐会:yīnyuèhuì", "门票:ménpiào", "。:."),
        correctAnswer = "请,收好,这,一,张,音乐会,门票,。",
        audioToSpeak = "请把这一张珍贵的新年音乐会入场券妥善收好。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Lembar & Pintar)
    Exercise(
        id = "u47_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s4_p2_m1", "张", "zhāng", "lembar / keping"),
            MatchPairItem("u47_s4_p2_m2", "聪明", "cōngmíng", "cerdas / pintar"),
            MatchPairItem("u47_s4_p2_m3", "门票", "ménpiào", "tiket masuk"),
            MatchPairItem("u47_s4_p2_m4", "迅速", "xùnsù", "sangat cepat")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (selembar -> zhāng)
    Exercise(
        id = "u47_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selembar",
        sentenceWithBlank = "张 (________)",
        targetHanzi = "张",
        targetPinyin = "zhāng",
        correctAnswer = "zhang",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "张"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u47_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak yang cerdas belajar alat musik dengan amat cepat.",
        targetHanzi = "聪明 的 孩子 学 琴 非常 迅速 。",
        targetPinyin = "Cōngmíng de háizi xué qín fēicháng xùnsù .",
        wordChips = listOf("聪明:Cōngmíng", "的:de", "孩子:háizi", "学:xué", "琴:qín", "非常:fēicháng", "迅速:xùnsù", "。:."),
        correctAnswer = "聪明,的,孩子,学,琴,非常,迅速,。",
        illustrationRes = 0,
        audioToSpeak = "这个聪明伶俐的小男孩只听了一遍就能弹出完整旋律。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u47_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "桌上 放 着 一 张 白色 画纸 。",
        targetPinyin = "Zhuōshang fàng zhe yì zhāng báisè huàzhǐ .",
        targetTranslation = "Di atas meja ada selembar kertas gambar putih.",
        correctAnswer = "Zhuōshang fàng zhe yì zhāng báisè huàzhǐ .\n桌上 放 着 一 张 白色 画纸 。",
        options = listOf(
            "Zhuōshang fàng zhe yì zhāng báisè huàzhǐ .\n桌上 放 着 一 张 白色 画纸 。",
            "Qiángshang guà zhe liǎng fú cǎisè yóuhuà .\n墙上 挂 着 两 幅 彩色 油画 。",
            "Jiàshang bǎi zhe sān kuài tuǒyuán tiáosè .\n架上 摆 着 三 块 椭圆 调色 。"
        ),
        audioToSpeak = "桌上放着一张白色画纸。"
    ),

    // 7. Soal 7: Pilihan Gambar (聪明 -> cerdas / pandai)
    Exercise(
        id = "u47_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聪明",
        targetPinyin = "cōngmíng",
        targetTranslation = "cerdas",
        correctAnswer = "cerdas",
        audioToSpeak = "聪明",
        pictureOptions = listOf(
            PictureOption("u47_s4_p2_opt7_1", "cerdas", "", R.drawable.art_person_murid, true),
            PictureOption("u47_s4_p2_opt7_2", "tiket", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u47_s4_p2_opt3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u47_s4_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (cerdas -> cōngmíng)
    Exercise(
        id = "u47_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cerdas / pintar",
        sentenceWithBlank = "聪明 (________)",
        targetHanzi = "聪明",
        targetPinyin = "cōngmíng",
        correctAnswer = "congming",
        keyboardKeys = listOf("c", "o", "n", "g", "m", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "聪明"
    ),

    // 9. Soal 9: Susun Kalimat (Murid yang cerdas tekun menjawab guru.)
    Exercise(
        id = "u47_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Siswa yang cerdas tekun menjawab pertanyaan guru.",
        targetHanzi = "聪明 的 学生 认真 回答 老师 问题 。",
        targetPinyin = "Cōngmíng de xuésheng rènzhēn huídá lǎoshī wèntí .",
        wordChips = listOf("聪明:Cōngmíng", "的:de", "学生:xuésheng", "认真:rènzhēn", "回答:huídá", "老师:lǎoshī", "问题:wèntí", "。:."),
        correctAnswer = "聪明,的,学生,认真,回答,老师,问题,。",
        audioToSpeak = "聪明的学生认真回答老师问题。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Lembar & Cerdas)
    Exercise(
        id = "u47_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s4_p2_m10_1", "张", "zhāng", "selembar"),
            MatchPairItem("u47_s4_p2_m10_2", "聪明", "cōngmíng", "cerdas pandai"),
            MatchPairItem("u47_s4_p2_m3", "画纸", "huàzhǐ", "kertas gambar"),
            MatchPairItem("u47_s4_p2_m4", "回答", "huídá", "menjawab")
        )
    )
)
