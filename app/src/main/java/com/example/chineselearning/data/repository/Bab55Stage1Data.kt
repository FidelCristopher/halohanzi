package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab55Stage1Part1Exercises = listOf(
    Exercise(
        id = "u55_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主要",
        targetPinyin = "zhǔyào",
        targetTranslation = "utama pokok",
        correctAnswer = "utama pokok",
        audioToSpeak = "主要",
        pictureOptions = listOf(
            PictureOption("u55_s1_p1_opt1_1", "utama pokok", "", R.drawable.ic_gram_superlative_podium, true),
            PictureOption("u55_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u55_s1_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u55_s1_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u55_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Artikel ini terutama membahas nilai karier generasi muda.",
        targetHanzi = "这篇 文章 主要 探讨 了 青年 职业 价值观 。",
        targetPinyin = "Zhèpiān wénzhāng zhǔyào tàntǎo le qīngnián zhíyè jiàzhíguān .",
        wordChips = listOf("这篇:Zhèpiān", "文章:wénzhāng", "主要:zhǔyào", "探讨:tàntǎo", "了:le", "青年:qīngnián", "职业:zhíyè", "价值观:jiàzhíguān", "。:."),
        correctAnswer = "这篇,文章,主要,探讨,了,青年,职业,价值观,。",
        audioToSpeak = "这篇文章主要深入探讨了当代青年如何树立正确的职业价值观。"
    ),

    Exercise(
        id = "u55_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s1_p1_m3_1", "主要", "zhǔyào", "utama / pokok"),
            MatchPairItem("u55_s1_p1_m3_2", "一般", "yìbān", "umumnya / biasanya"),
            MatchPairItem("u55_s1_p1_m3_3", "文章", "wénzhāng", "artikel / tulisan"),
            MatchPairItem("u55_s1_p1_m3_4", "准时", "zhǔnshí", "tepat waktu")
        )
    ),

    Exercise(
        id = "u55_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "utama / pokok terpenting",
        sentenceWithBlank = "主要 (________)",
        targetHanzi = "主要",
        targetPinyin = "zhǔyào",
        correctAnswer = "zhuyao",
        keyboardKeys = listOf("z", "h", "u", "y", "a", "o", "e", "i", "b", "d", "g", "j"),
        audioToSpeak = "主要"
    ),

    Exercise(
        id = "u55_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah kami biasanya mengadakan upacara bendera pukul tujuh tiga puluh pagi.",
        targetHanzi = "我们 学校 一般 在 早上 七点半 举行 升旗 仪式 。",
        targetPinyin = "Wǒmen xuéxiào yìbān zài zǎoshang qīdiǎnbàn jǔxíng shēngqí yíshì .",
        wordChips = listOf("我们:Wǒmen", "学校:xuéxiào", "一般:yìbān", "在:zài", "早上:zǎoshang", "七点半:qīdiǎnbàn", "举行:jǔxíng", "升旗:shēngqí", "仪式:yíshì", "。:."),
        correctAnswer = "我们,学校,一般,在,早上,七点半,举行,升旗,仪式,。",
        illustrationRes = 0,
        audioToSpeak = "我们学校平时一般在早晨七点半准时举行庄严肃穆的升国旗仪式。"
    ),

    Exercise(
        id = "u55_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "一般 情况 下 ， 我 上班 前 看 早间 新闻 。",
        targetPinyin = "Yìbān qíngkuàng xià , wǒ shàngbān qián kàn zǎojiān xīnwén .",
        targetTranslation = "Pada umumnya, saya membaca berita pagi sebelum berangkat kerja.",
        correctAnswer = "Yìbān qíngkuàng xià , wǒ shàngbān qián kàn zǎojiān xīnwén .\n一般 情况 下 ， 我 上班 前 看 早间 新闻 。",
        options = listOf(
            "Yìbān qíngkuàng xià , wǒ shàngbān qián kàn zǎojiān xīnwén .\n一般 情况 下 ， 我 上班 前 看 早间 新闻 。",
            "Zhōumò jiàqī lǐ , tā xǐhuan qù jiāowài páshān pāizhào .\n周末 假期 里 ， 他 喜欢 去 郊外 爬山 拍照 。",
            "Qùnián xiàtiān shí , wǒmen quánjiā chéng fēijī qù lǚxíng .\n去年 夏天 时 ， 我们 全家 乘 飞机 去 旅行 。"
        ),
        audioToSpeak = "一般情况下，我上班前看早间新闻。"
    ),

    Exercise(
        id = "u55_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一般",
        targetPinyin = "yìbān",
        targetTranslation = "biasanya",
        correctAnswer = "biasanya",
        audioToSpeak = "一般",
        pictureOptions = listOf(
            PictureOption("u55_s1_p1_opt7_1", "biasanya", "", R.drawable.art_calendar_clock, true),
            PictureOption("u55_s1_p1_opt7_2", "piala", "", R.drawable.art_trophy_celebration, false),
            PictureOption("u55_s1_p1_opt7_3", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u55_s1_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u55_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "umum / biasanya / rata-rata",
        sentenceWithBlank = "一般 (________)",
        targetHanzi = "一般",
        targetPinyin = "yìbān",
        correctAnswer = "yiban",
        keyboardKeys = listOf("y", "i", "b", "a", "n", "e", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "一般"
    ),

    Exercise(
        id = "u55_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tujuan utama rapat hari ini adalah merencanakan kegiatan semester baru.",
        targetHanzi = "今天 会议 的 主要 目的 是 讨论 新 计划 。",
        targetPinyin = "Jīntiān huìyì de zhǔyào mùdì shì tǎolùn xīn jìhuà .",
        wordChips = listOf("今天:Jīntiān", "会议:huìyì", "的:de", "主要:zhǔyào", "目的:mùdì", "是:shì", "讨论:tǎolùn", "新:xīn", "计划:jìhuà", "。:."),
        correctAnswer = "今天,会议,的,主要,目的,是,讨论,新,计划,。",
        audioToSpeak = "今天会议的主要目的是讨论新计划。"
    ),

    Exercise(
        id = "u55_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s1_p1_m10_1", "主要", "zhǔyào", "pokok utama"),
            MatchPairItem("u55_s1_p1_m10_2", "一般", "yìbān", "pada umumnya"),
            MatchPairItem("u55_s1_p1_m10_3", "目的", "mùdì", "tujuan"),
            MatchPairItem("u55_s1_p1_m10_4", "计划", "jìhuà", "rencana")
        )
    )
)

val bab55Stage1Part2Exercises = listOf(
    Exercise(
        id = "u55_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一直",
        targetPinyin = "yìzhí",
        targetTranslation = "lurus terus",
        correctAnswer = "lurus terus",
        audioToSpeak = "一直",
        pictureOptions = listOf(
            PictureOption("u55_s1_p2_opt1_1", "lurus terus", "", R.drawable.ic_dir_go_there, true),
            PictureOption("u55_s1_p2_opt1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u55_s1_p2_opt1_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u55_s1_p2_opt1_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u55_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dari gerbang sekolah jalan terus ke depan adalah gedung laboratorium.",
        targetHanzi = "从 校门口 一直 往前 走 ， 就是 实验楼 。",
        targetPinyin = "Cóng xiàoménkǒu yìzhí wǎngqián zǒu , jiùshì shíyànlóu .",
        wordChips = listOf("从:Cóng", "校门口:xiàoménkǒu", "一直:yìzhí", "往前:wǎngqián", "走:zǒu", "，:,", "就是:jiùshì", "实验楼:shíyànlóu", "。:."),
        correctAnswer = "从,校门口,一直,往前,走,，,就是,实验楼,。",
        audioToSpeak = "从校门口出来顺着林荫道一直往前走，就是现代化的科技实验楼。"
    ),

    Exercise(
        id = "u55_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s1_p2_m3_1", "一直", "yìzhí", "lurus terus / selalu"),
            MatchPairItem("u55_s1_p2_m3_2", "一边", "yìbiān", "sambil (serentak)"),
            MatchPairItem("u55_s1_p2_m3_3", "品茶", "pǐnchá", "menikmati teh"),
            MatchPairItem("u55_s1_p2_m3_4", "广播", "guǎngbō", "siaran radio")
        )
    ),

    Exercise(
        id = "u55_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lurus terus / tanpa jeda",
        sentenceWithBlank = "一直 (________)",
        targetHanzi = "一直",
        targetPinyin = "yìzhí",
        correctAnswer = "yizhi",
        keyboardKeys = listOf("y", "i", "z", "h", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "一直"
    ),

    Exercise(
        id = "u55_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek suka santai sambil minum teh, sambil mendengarkan siaran berita.",
        targetHanzi = "爷爷 喜欢 一边 喝茶 ， 一边 听 广播 新闻 。",
        targetPinyin = "Yéye xǐhuan yìbiān hēchá , yìbiān tīng guǎngbō xīnwén .",
        wordChips = listOf("爷爷:Yéye", "喜欢:xǐhuan", "一边:yìbiān", "喝茶:hēchá", "，:,", "一边:yìbiān", "听:tīng", "广播:guǎngbō", "新闻:xīnwén", "。:."),
        correctAnswer = "爷爷,喜欢,一边,喝茶,，,一边,听,广播,新闻,。",
        illustrationRes = 0,
        audioToSpeak = "爷爷喜欢悠闲地一边在庭院里品茶，一边专心致志地收听广播新闻。"
    ),

    Exercise(
        id = "u55_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 一边 在 公园 散步 ， 一边 亲切 聊天 。",
        targetPinyin = "Tāmen yìbiān zài gōngyuán sànbù , yìbiān qīnqiè liáotiān .",
        targetTranslation = "Mereka sambil berjalan kaki di taman, sambil mengobrol akrab.",
        correctAnswer = "Tāmen yìbiān zài gōngyuán sànbù , yìbiān qīnqiè liáotiān .\n他们 一边 在 公园 散步 ， 一边 亲切 聊天 。",
        options = listOf(
            "Tāmen yìbiān zài gōngyuán sànbù , yìbiān qīnqiè liáotiān .\n他们 一边 在 公园 散步 ， 一边 亲切 聊天 。",
            "Wǒmen zuótiān qù bówùguǎn cānguān le lìshǐ zhǎnlǎn .\n我们 昨天 去 博物馆 参观 了 历史 展览 。",
            "Tā míngtiān zhǔnbèi chéng gāotiě qiánwǎng Shànghǎi chūchāi .\n她 明天 准备 乘 高铁 前往 上海 出差 。"
        ),
        audioToSpeak = "他们一边在公园散步，一边亲切聊天。"
    ),

    Exercise(
        id = "u55_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一边",
        targetPinyin = "yìbiān",
        targetTranslation = "sambil",
        correctAnswer = "sambil",
        audioToSpeak = "一边",
        pictureOptions = listOf(
            PictureOption("u55_s1_p2_opt7_1", "sambil", "", R.drawable.ic_action_in_progress, true),
            PictureOption("u55_s1_p2_opt7_2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u55_s1_p2_opt7_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u55_s1_p2_opt7_4", "nenek", "", R.drawable.art_fam_grandmother, false)
        )
    ),

    Exercise(
        id = "u55_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sambil (dua aksi serentak)",
        sentenceWithBlank = "一边 (________)",
        targetHanzi = "一边",
        targetPinyin = "yìbiān",
        correctAnswer = "yibian",
        keyboardKeys = listOf("y", "i", "b", "a", "n", "e", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "一边"
    ),

    Exercise(
        id = "u55_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sejak tahun lalu dia terus gigih belajar bahasa Mandarin setiap hari.",
        targetHanzi = "从 去年 开始 ， 他 一直 坚持 学 汉语 。",
        targetPinyin = "Cóng qùnián kāishǐ , tā yìzhí jiānchí xué Hànyǔ .",
        wordChips = listOf("从:Cóng", "去年:qùnián", "开始:kāishǐ", "，:,", "他:tā", "一直:yìzhí", "坚持:jiānchí", "学:xué", "汉语:Hànyǔ", "。:."),
        correctAnswer = "从,去年,开始,，,他,一直,坚持,学,汉语,。",
        audioToSpeak = "从去年开始，他一直坚持学汉语。"
    ),

    Exercise(
        id = "u55_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u55_s1_p2_m10_1", "主要", "zhǔyào", "utama pokok"),
            MatchPairItem("u55_s1_p2_m10_2", "一般", "yìbān", "biasanya"),
            MatchPairItem("u55_s1_p2_m10_3", "一直", "yìzhí", "terus-menerus"),
            MatchPairItem("u55_s1_p2_m10_4", "一边", "yìbiān", "sambil")
        )
    )
)
