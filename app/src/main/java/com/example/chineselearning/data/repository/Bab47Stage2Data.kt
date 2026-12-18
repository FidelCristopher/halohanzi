package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab47Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (画家 -> pelukis)
    Exercise(
        id = "u47_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "画家",
        targetPinyin = "huàjiā",
        targetTranslation = "pelukis",
        correctAnswer = "pelukis",
        audioToSpeak = "画家",
        pictureOptions = listOf(
            PictureOption("u47_s2_p1_opt1", "pelukis", "", R.drawable.art_hobby_painting, true),
            PictureOption("u47_s2_p1_opt2", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u47_s2_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u47_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Pelukis ternama pandai melukis alam.)
    Exercise(
        id = "u47_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelukis ternama ini mahir melukis pemandangan indah.",
        targetHanzi = "这位 著名 画家 擅长 描绘 秀丽 山水 。",
        targetPinyin = "Zhèwèi zhùmíng huàjiā shàncháng miáohuì xiùlì shānshuǐ .",
        wordChips = listOf("这位:Zhèwèi", "著名:zhùmíng", "画家:huàjiā", "擅长:shàncháng", "描绘:miáohuì", "秀丽:xiùlì", "山水:shānshuǐ", "。:."),
        correctAnswer = "这位,著名,画家,擅长,描绘,秀丽,山水,。",
        audioToSpeak = "齐白石是中国近现代享有崇高声誉的国画大画家。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Pelukis & Cerita)
    Exercise(
        id = "u47_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s2_p1_m1", "画家", "huàjiā", "pelukis / perupa"),
            MatchPairItem("u47_s2_p1_m2", "故事", "gùshi", "cerita / kisah"),
            MatchPairItem("u47_s2_p1_m3", "描绘", "miáohuì", "melukiskan"),
            MatchPairItem("u47_s2_p1_m4", "山水", "shānshuǐ", "pemandangan alam")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (pelukis -> huàjiā)
    Exercise(
        id = "u47_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pelukis",
        sentenceWithBlank = "画家 (________)",
        targetHanzi = "画家",
        targetPinyin = "huàjiā",
        correctAnswer = "huajia",
        keyboardKeys = listOf("h", "u", "a", "j", "i", "e", "o", "b", "d", "g", "l", "m"),
        audioToSpeak = "画家"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u47_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nenek menceritakan dongeng menarik untuk anak-anak.",
        targetHanzi = "奶奶 给 孩子们 讲述 有趣 的 故事 。",
        targetPinyin = "Nǎinai gěi háizimen jiǎngshù yǒuqù de gùshi .",
        wordChips = listOf("奶奶:Nǎinai", "给:gěi", "孩子们:háizimen", "讲述:jiǎngshù", "有趣:yǒuqù", "的:de", "故事:gùshi", "。:."),
        correctAnswer = "奶奶,给,孩子们,讲述,有趣,的,故事,。",
        illustrationRes = 0,
        audioToSpeak = "奶奶在温馨的油灯下给孩子们讲引人入胜的民间故事。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u47_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 历史 故事 非常 感人 深刻 。",
        targetPinyin = "Zhè gè lìshǐ gùshi fēicháng gǎnrén shēnkè .",
        targetTranslation = "Kisah sejarah ini sangat menyentuh dan mendalam.",
        correctAnswer = "Zhè gè lìshǐ gùshi fēicháng gǎnrén shēnkè .\n这 个 历史 故事 非常 感人 深刻 。",
        options = listOf(
            "Zhè gè lìshǐ gùshi fēicháng gǎnrén shēnkè .\n这 个 历史 故事 非常 感人 深刻 。",
            "Nà bù gǔdiǎn xiǎoshuō xùshù yōuměi dòngtīng .\n那 部 古典 小说 叙述 优美 动听 。",
            "Zhè piān yùyán wénzhāng yùyì shēnyuǎn qǐfā .\n这 篇 寓言 文章 寓意 深远 启发 。"
        ),
        audioToSpeak = "这个历史故事非常感人深刻。"
    ),

    // 7. Soal 7: Pilihan Gambar (故事 -> cerita / dongeng)
    Exercise(
        id = "u47_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "故事",
        targetPinyin = "gùshi",
        targetTranslation = "cerita",
        correctAnswer = "cerita",
        audioToSpeak = "故事",
        pictureOptions = listOf(
            PictureOption("u47_s2_p1_opt7_1", "cerita", "", R.drawable.ic_story_book_open, true),
            PictureOption("u47_s2_p1_opt7_2", "lukisan", "", R.drawable.art_hobby_painting, false),
            PictureOption("u47_s2_p1_opt3", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u47_s2_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (cerita -> gùshi)
    Exercise(
        id = "u47_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cerita / dongeng",
        sentenceWithBlank = "故事 (________)",
        targetHanzi = "故事",
        targetPinyin = "gùshi",
        correctAnswer = "gushi",
        keyboardKeys = listOf("g", "u", "s", "h", "i", "a", "e", "o", "b", "d", "j", "l"),
        audioToSpeak = "故事"
    ),

    // 9. Soal 9: Susun Kalimat (Karya pelukis muda dipamerkan di galeri.)
    Exercise(
        id = "u47_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karya pelukis muda dipamerkan di galeri seni.",
        targetHanzi = "青年 画家 的 作品 在 画廊 展出 。",
        targetPinyin = "Qīngnián huàjiā de zuòpǐn zài huàláng zhǎnchū .",
        wordChips = listOf("青年:Qīngnián", "画家:huàjiā", "的:de", "作品:zuòpǐn", "在:zài", "画廊:huàláng", "展出:zhǎnchū", "。:."),
        correctAnswer = "青年,画家,的,作品,在,画廊,展出,。",
        audioToSpeak = "青年画家的作品在画廊展出。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Pelukis & Cerita)
    Exercise(
        id = "u47_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s2_p1_m10_1", "画家", "huàjiā", "pelukis"),
            MatchPairItem("u47_s2_p1_m10_2", "故事", "gùshi", "cerita dongeng"),
            MatchPairItem("u47_s2_p1_m3", "展出", "zhǎnchū", "memamerkan"),
            MatchPairItem("u47_s2_p1_m4", "感人", "gǎnrén", "menyentuh hati")
        )
    )
)

val bab47Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (图书馆 -> perpustakaan)
    Exercise(
        id = "u47_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "图书馆",
        targetPinyin = "túshūguǎn",
        targetTranslation = "perpustakaan",
        correctAnswer = "perpustakaan",
        audioToSpeak = "图书馆",
        pictureOptions = listOf(
            PictureOption("u47_s2_p2_opt1", "perpustakaan", "", R.drawable.ic_story_book_open, true),
            PictureOption("u47_s2_p2_opt2", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u47_s2_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u47_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Sore hari dia membaca di perpustakaan.)
    Exercise(
        id = "u47_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sore hari dia sering ke perpus kota meminjam buku.",
        targetHanzi = "下午 他 常 去 市 图书馆 借阅 图书 。",
        targetPinyin = "Xiàwǔ tā cháng qù shì túshūguǎn jièyuè túshū .",
        wordChips = listOf("下午:Xiàwǔ", "他:tā", "常:cháng", "去:qù", "市:shì", "图书馆:túshūguǎn", "借阅:jièyuè", "图书:túshū", "。:."),
        correctAnswer = "下午,他,常,去,市,图书馆,借阅,图书,。",
        audioToSpeak = "市图书馆藏书丰富，为市民提供了良好的文化阅览空间。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Perpus & Minat Hobi)
    Exercise(
        id = "u47_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s2_p2_m1", "图书馆", "túshūguǎn", "perpustakaan"),
            MatchPairItem("u47_s2_p2_m2", "兴趣", "xìngqù", "minat hobi"),
            MatchPairItem("u47_s2_p2_m3", "借阅", "jièyuè", "meminjam baca"),
            MatchPairItem("u47_s2_p2_m4", "培养", "péiyǎng", "membina / asah")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (perpustakaan -> túshūguǎn)
    Exercise(
        id = "u47_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perpustakaan",
        sentenceWithBlank = "图书馆 (________)",
        targetHanzi = "图书馆",
        targetPinyin = "túshūguǎn",
        correctAnswer = "tushuguan",
        keyboardKeys = listOf("t", "u", "s", "h", "g", "a", "n", "e", "i", "o", "b", "d"),
        audioToSpeak = "图书馆"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u47_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sejak kecil membina minat belajar sangat bermanfaat.",
        targetHanzi = "从小 培养 广泛 学习 兴趣 很 有益 。",
        targetPinyin = "Cóngxiǎo péiyǎng guǎnfàn xuéxí xìngqù hěn yǒuyì .",
        wordChips = listOf("从小:Cóngxiǎo", "培养:péiyǎng", "广泛:guǎnfàn", "学习:xuéxí", "兴趣:xìngqù", "很:hěn", "有益:yǒuyì", "。:."),
        correctAnswer = "从小,培养,广泛,学习,兴趣,很,有益,。",
        illustrationRes = 0,
        audioToSpeak = "培养广泛健康的业余兴趣爱好有益于陶冶人的情操。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u47_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大学 图书馆 的 藏书 资源 非常 丰富 。",
        targetPinyin = "Dàxué túshūguǎn de cángshū zīyuán fēicháng fēngfù .",
        targetTranslation = "Koleksi buku perpustakaan kampus sangat kaya.",
        correctAnswer = "Dàxué túshūguǎn de cángshū zīyuán fēicháng fēngfù .\n大学 图书馆 的 藏书 资源 非常 丰富 。",
        options = listOf(
            "Dàxué túshūguǎn de cángshū zīyuán fēicháng fēngfù .\n大学 图书馆 的 藏书 资源 非常 丰富 。",
            "Shèqū yuèlǎnshì de bàokān zhǒnglèi fēicháng qíquán .\n社区 阅览室 的 报刊 种类 非常 齐全 。",
            "Xuéxiào zīliàoshì de dàng’àn jìlù jíwéi wánbèi .\n学校 资料室 的 档案 记录 极为 完备 。"
        ),
        audioToSpeak = "大学图书馆的藏书资源非常丰富。"
    ),

    // 7. Soal 7: Pilihan Gambar (兴趣 -> minat hobi)
    Exercise(
        id = "u47_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "兴趣",
        targetPinyin = "xìngqù",
        targetTranslation = "minat",
        correctAnswer = "minat",
        audioToSpeak = "兴趣",
        pictureOptions = listOf(
            PictureOption("u47_s2_p2_opt7_1", "minat", "", R.drawable.art_hobby_painting, true),
            PictureOption("u47_s2_p2_opt7_2", "tiket", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u47_s2_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u47_s2_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (minat -> xìngqù)
    Exercise(
        id = "u47_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "minat hobi",
        sentenceWithBlank = "兴趣 (________)",
        targetHanzi = "兴趣",
        targetPinyin = "xìngqù",
        correctAnswer = "xingqu",
        keyboardKeys = listOf("x", "i", "n", "g", "q", "u", "a", "e", "o", "b", "d", "h"),
        audioToSpeak = "兴趣"
    ),

    // 9. Soal 9: Susun Kalimat (Dia sangat berminat pada seni kaligrafi.)
    Exercise(
        id = "u47_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sangat berminat pada seni kaligrafi Tiongkok.",
        targetHanzi = "他 对 传统 中国 书画 很有 兴趣 。",
        targetPinyin = "Tā duì chuántǒng Zhōngguó shūhuà hěnyǒu xìngqù .",
        wordChips = listOf("他:Tā", "对:duì", "传统:chuántǒng", "中国:Zhōngguó", "书画:shūhuà", "很有:hěnyǒu", "兴趣:xìngqù", "。:."),
        correctAnswer = "他,对,传统,中国,书画,很有,兴趣,。",
        audioToSpeak = "他对传统中国书画很有兴趣。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Perpus & Minat)
    Exercise(
        id = "u47_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s2_p2_m10_1", "图书馆", "túshūguǎn", "perpustakaan"),
            MatchPairItem("u47_s2_p2_m10_2", "兴趣", "xìngqù", "minat hobi"),
            MatchPairItem("u47_s2_p2_m3", "丰富", "fēngfù", "melimpah kaya"),
            MatchPairItem("u47_s2_p2_m4", "传统", "chuántǒng", "tradisional")
        )
    )
)
