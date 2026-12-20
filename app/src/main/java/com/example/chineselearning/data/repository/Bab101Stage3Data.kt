package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab101Stage3Part1Exercises = listOf(
    Exercise(
        id = "u101_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仍",
        targetPinyin = "réng",
        targetTranslation = "masih / tetap",
        correctAnswer = "masih / tetap",
        audioToSpeak = "仍",
        pictureOptions = listOf(
            PictureOption("u101_s3_p1_opt1_1", "masih / tetap", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u101_s3_p1_opt1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u101_s3_p1_opt1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u101_s3_p1_opt1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),

    Exercise(
        id = "u101_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun hari sudah larut malam, lampu di ruang riset itu masih tetap menyala terang.",
        targetHanzi = "虽然 已 是 深夜 ， 实验室 的 灯光 仍 亮着 。",
        targetPinyin = "Suīrán yǐ shì shēnyè , shíyànshì de dēngguāng réng liàngzhe .",
        wordChips = listOf("虽然:Suīrán", "已:yǐ", "是:shì", "深夜:shēnyè", "，:,", "实验室:shíyànshì", "的:de", "灯光:dēngguāng", "仍:réng", "亮着:liàngzhe", "。:."),
        correctAnswer = "虽然,已,是,深夜,，,实验室,的,灯光,仍,亮着,。",
        audioToSpeak = "虽然已是深夜，实验室的灯光仍亮着。"
    ),

    Exercise(
        id = "u101_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s3_p1_m3_1", "仍", "réng", "masih (ringkas)"),
            MatchPairItem("u101_s3_p1_m3_2", "仍然", "réngrán", "masih / tetap"),
            MatchPairItem("u101_s3_p1_m3_3", "坚持", "jiānchí", "bertahan tekun"),
            MatchPairItem("u101_s3_p1_m3_4", "深夜", "shēnyè", "larut malam")
        )
    ),

    Exercise(
        id = "u101_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masih / tetap",
        sentenceWithBlank = "仍 (________)",
        targetHanzi = "仍",
        targetPinyin = "réng",
        correctAnswer = "reng",
        keyboardKeys = listOf("r", "e", "n", "g", "a", "i", "o", "u", "b", "d", "h", "s"),
        audioToSpeak = "仍"
    ),

    Exercise(
        id = "u101_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bertahun-tahun telah berlalu, semangat belajarnya masih tetap penuh antusias seperti dulu.",
        targetHanzi = "多年 过去 ， 他 对 学习 的 热情 仍然 不减 。",
        targetPinyin = "Duōnián guòqù , tā duì xuéxí de rèqíng réngrán bùjiǎn .",
        wordChips = listOf("多年:Duōnián", "过去:guòqù", "，:,", "他:tā", "对:duì", "学习:xuéxí", "的:de", "热情:rèqíng", "仍然:réngrán", "不减:bùjiǎn", "。:."),
        correctAnswer = "多年,过去,，,他,对,学习,的,热情,仍然,不减,。",
        illustrationRes = 0,
        audioToSpeak = "多年过去，他对学习的热情仍然不减。"
    ),

    Exercise(
        id = "u101_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 两 轮 测试 ， 这 项 指标 仍 有 提升 空间 。",
        targetPinyin = "Jīngguò liǎng lún cèshì , zhè xiàng zhǐbiāo réng yǒu tíshēng kōngjiān .",
        targetTranslation = "Setelah dua putaran pengujian, indikator ini masih memiliki ruang untuk ditingkatkan.",
        correctAnswer = "Jīngguò liǎng lún cèshì , zhè xiàng zhǐbiāo réng yǒu tíshēng kōngjiān .\n经过 两 轮 测试 ， 这 项 指标 仍 有 提升 空间 。",
        options = listOf(
            "Jīngguò liǎng lún cèshì , zhè xiàng zhǐbiāo réng yǒu tíshēng kōngjiān .\n经过 两 轮 测试 ， 这 项 指标 仍 有 提升 空间 。",
            "Gēge měitiān xiàwǔ dōu zài cāochǎng tī zúqiú .\n哥哥 每天 下午 都 在 操场 踢 足球 。",
            "Wǒmen zuò huǒchē qù le yí ge hǎibiān chéngshì .\n我们 坐 火车 去 了 一 个 海边 城市 。"
        ),
        audioToSpeak = "经过两轮测试，这项指标仍有提升空间。"
    ),

    Exercise(
        id = "u101_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仍然",
        targetPinyin = "réngrán",
        targetTranslation = "masih / tetap",
        correctAnswer = "masih / tetap",
        audioToSpeak = "仍然",
        pictureOptions = listOf(
            PictureOption("u101_s3_p1_opt7_1", "masih / tetap", "", R.drawable.art_edu_study, true),
            PictureOption("u101_s3_p1_opt7_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u101_s3_p1_opt7_3", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u101_s3_p1_opt7_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u101_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masih / tetap",
        sentenceWithBlank = "仍然 (________)",
        targetHanzi = "仍然",
        targetPinyin = "réngrán",
        correctAnswer = "rengran",
        keyboardKeys = listOf("r", "e", "n", "g", "a", "i", "o", "u", "b", "d", "h", "s"),
        audioToSpeak = "仍然"
    ),

    Exercise(
        id = "u101_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meski sempat mengalami kegagalan, dia tetap teguh melanjutkan eksperimennya.",
        targetHanzi = "尽管 经历 过 失败 ， 他 仍然 坚持 完成 实验 。",
        targetPinyin = "Jǐnguǎn jīnglì guò shībài , tā réngrán jiānchí wánchéng shíyàn .",
        wordChips = listOf("尽管:Jǐnguǎn", "经历:jīnglì", "过:guò", "失败:shībài", "，:,", "他:tā", "仍然:réngrán", "坚持:jiānchí", "完成:wánchéng", "实验:shíyàn", "。:."),
        correctAnswer = "尽管,经历,过,失败,，,他,仍然,坚持,完成,实验,。",
        audioToSpeak = "尽管经历过失败，他仍然坚持完成实验。"
    ),

    Exercise(
        id = "u101_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s3_p1_m10_1", "仍", "réng", "tetap masih"),
            MatchPairItem("u101_s3_p1_m10_2", "仍然", "réngrán", "masih terus"),
            MatchPairItem("u101_s3_p1_m10_3", "空间", "kōngjiān", "ruang / peluang"),
            MatchPairItem("u101_s3_p1_m10_4", "热情", "rèqíng", "semangat")
        )
    )
)

val bab101Stage3Part2Exercises = listOf(
    Exercise(
        id = "u101_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "提前",
        targetPinyin = "tíqián",
        targetTranslation = "lebih awal / memajukan",
        correctAnswer = "lebih awal / memajukan",
        audioToSpeak = "提前",
        pictureOptions = listOf(
            PictureOption("u101_s3_p2_opt1_1", "lebih awal / memajukan", "", R.drawable.art_sun_morning, true),
            PictureOption("u101_s3_p2_opt1_2", "rambut", "", R.drawable.art_body_hair, false),
            PictureOption("u101_s3_p2_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u101_s3_p2_opt1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),

    Exercise(
        id = "u101_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena semua tahapan berjalan lancar, proyek ini berhasil rampung satu pekan lebih awal.",
        targetHanzi = "由于 进展 顺利 ， 这 项 工程 提前 一周 完工 了 。",
        targetPinyin = "Yóuyú jìnzhǎn shùnlì , zhè xiàng gōngchéng tíqián yìzhōu wángōng le .",
        wordChips = listOf("由于:Yóuyú", "进展:jìnzhǎn", "顺利:shùnlì", "，:,", "这:zhè", "项:xiàng", "工程:gōngchéng", "提前:tíqián", "一周:yìzhōu", "完工:wángōng", "了:le", "。:."),
        correctAnswer = "由于,进展,顺利,，,这,项,工程,提前,一周,完工,了,。",
        audioToSpeak = "由于进展顺利，这项工程提前一周完工了。"
    ),

    Exercise(
        id = "u101_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s3_p2_m3_1", "提前", "tíqián", "lebih awal / maju"),
            MatchPairItem("u101_s3_p2_m3_2", "同时", "tóngshí", "pada saat bersamaan"),
            MatchPairItem("u101_s3_p2_m3_3", "进展", "jìnzhǎn", "kemajuan / progres"),
            MatchPairItem("u101_s3_p2_m3_4", "接着", "jiēzhe", "selanjutnya")
        )
    ),

    Exercise(
        id = "u101_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lebih awal / memajukan",
        sentenceWithBlank = "提前 (________)",
        targetHanzi = "提前",
        targetPinyin = "tíqián",
        correctAnswer = "tiqian",
        keyboardKeys = listOf("t", "i", "q", "a", "n", "e", "o", "u", "g", "b", "d", "s"),
        audioToSpeak = "提前"
    ),

    Exercise(
        id = "u101_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita mengejar kecepatan sekaligus harus menjamin kualitas hasil pekerjaan tetap prima.",
        targetHanzi = "我们 提高 速度 的 同时 ， 也 要 保证 工作 质量 。",
        targetPinyin = "Wǒmen tígāo sùdù de tóngshí , yě yào bǎozhèng gōngzuò zhìliàng .",
        wordChips = listOf("我们:Wǒmen", "提高:tígāo", "速度:sùdù", "的:de", "同时:tóngshí", "，:,", "也:yě", "要:yào", "保证:bǎozhèng", "工作:gōngzuò", "质量:zhìliàng", "。:."),
        correctAnswer = "我们,提高,速度,的,同时,，,也,要,保证,工作,质量,。",
        illustrationRes = 0,
        audioToSpeak = "我们提高速度的同时，也要保证工作质量。"
    ),

    Exercise(
        id = "u101_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "去 机场 最好 提前 两 小时 出发 以防 堵车 。",
        targetPinyin = "Qù jīchǎng zuìhǎo tíqián liǎng xiǎoshí chūfā yǐfáng dǔchē .",
        targetTranslation = "Pergi ke bandara sebaiknya berangkat dua jam lebih awal untuk mengantisipasi macet.",
        correctAnswer = "Qù jīchǎng zuìhǎo tíqián liǎng xiǎoshí chūfā yǐfáng dǔchē .\n去 机场 最好 提前 两 小时 出发 以防 堵车 。",
        options = listOf(
            "Qù jīchǎng zuìhǎo tíqián liǎng xiǎoshí chūfā yǐfáng dǔchē .\n去 机场 最好 提前 两 小时 出发 以防 堵车 。",
            "Māma gāngcái qù cài shìchǎng mǎi le xīnxiān shūcài .\n妈妈 刚才 去 菜 市场 买 了 新鲜 蔬菜 。",
            "Tā jīntiān yīnwèi gǎnmào zài jiā xiūxi le yì tiān .\n他 今天 因为 感冒 在 家 休息 了 一 天 。"
        ),
        audioToSpeak = "去机场最好提前两小时出发以防堵车。"
    ),

    Exercise(
        id = "u101_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "同时",
        targetPinyin = "tóngshí",
        targetTranslation = "pada saat bersamaan",
        correctAnswer = "pada saat bersamaan",
        audioToSpeak = "同时",
        pictureOptions = listOf(
            PictureOption("u101_s3_p2_opt7_1", "pada saat bersamaan", "", R.drawable.art_two_friends, true),
            PictureOption("u101_s3_p2_opt7_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u101_s3_p2_opt7_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u101_s3_p2_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u101_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pada saat bersamaan",
        sentenceWithBlank = "同时 (________)",
        targetHanzi = "同时",
        targetPinyin = "tóngshí",
        correctAnswer = "tongshi",
        keyboardKeys = listOf("t", "o", "n", "g", "s", "h", "i", "a", "e", "u", "b", "d"),
        audioToSpeak = "同时"
    ),

    Exercise(
        id = "u101_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dua tim kerja berjalan secara bersamaan sehingga efisiensi proyek meningkat drastis.",
        targetHanzi = "两 支 团队 同时 推进 工作 ， 效率 大幅 提高 。",
        targetPinyin = "Liǎng zhī tuánduì tóngshí tuījìn gōngzuò , xiàolǜ dàfú tígāo .",
        wordChips = listOf("两:Liǎng", "支:zhī", "团队:tuánduì", "同时:tóngshí", "推进:tuījìn", "工作:gōngzuò", "，:,", "效率:xiàolǜ", "大幅:dàfú", "提高:tígāo", "。:."),
        correctAnswer = "两,支,团队,同时,推进,工作,，,效率,大幅,提高,。",
        audioToSpeak = "两支团队同时推进工作，效率大幅提高。"
    ),

    Exercise(
        id = "u101_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s3_p2_m10_1", "提前", "tíqián", "mendahului jadwal"),
            MatchPairItem("u101_s3_p2_m10_2", "同时", "tóngshí", "sekaligus / serentak"),
            MatchPairItem("u101_s3_p2_m10_3", "完工", "wángōng", "rampung dikerjakan"),
            MatchPairItem("u101_s3_p2_m10_4", "推进", "tuījìn", "mendorong maju")
        )
    )
)
