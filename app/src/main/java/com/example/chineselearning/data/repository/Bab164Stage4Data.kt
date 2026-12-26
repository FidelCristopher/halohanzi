package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab164Stage4Part1Exercises = listOf(
    Exercise(
        id = "u164_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "项目",
        targetPinyin = "xiàngmù",
        targetTranslation = "proyek / program",
        correctAnswer = "proyek / program",
        audioToSpeak = "项目",
        pictureOptions = listOf(
            PictureOption("u164_s4_p1_opt1_1", "proyek / program", "", R.drawable.art_work_clipboard, true),
            PictureOption("u164_s4_p1_opt1_2", "kebugaran", "", R.drawable.art_sport_fitness, false),
            PictureOption("u164_s4_p1_opt1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u164_s4_p1_opt1_4", "stasiun kereta", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u164_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "效率",
        targetPinyin = "xiàolǜ",
        targetTranslation = "efisiensi",
        correctAnswer = "efisiensi",
        audioToSpeak = "效率",
        pictureOptions = listOf(
            PictureOption("u164_s4_p1_opt2_1", "efisiensi", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u164_s4_p1_opt2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u164_s4_p1_opt2_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u164_s4_p1_opt2_4", "cuaca cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),

    Exercise(
        id = "u164_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s4_p1_m3_1", "项目", "xiàngmù", "proyek / program"),
            MatchPairItem("u164_s4_p1_m3_2", "效率", "xiàolǜ", "efisiensi"),
            MatchPairItem("u164_s4_p1_m3_3", "形成", "xíngchéng", "membentuk"),
            MatchPairItem("u164_s4_p1_m3_4", "赞成", "zànchéng", "menyetujui / mendukung")
        )
    ),

    Exercise(
        id = "u164_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "proyek / program",
        sentenceWithBlank = "项目 (________)",
        targetHanzi = "项目",
        targetPinyin = "xiàngmù",
        correctAnswer = "xiangmu",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "m", "u", "o", "l", "c", "h", "e"),
        audioToSpeak = "项目"
    ),

    Exercise(
        id = "u164_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "efisiensi",
        sentenceWithBlank = "效率 (________)",
        targetHanzi = "效率",
        targetPinyin = "xiàolǜ",
        correctAnswer = "xiaolu",
        keyboardKeys = listOf("x", "i", "a", "o", "l", "u", "n", "g", "m", "c", "h", "e"),
        audioToSpeak = "效率"
    ),

    Exercise(
        id = "u164_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 国际 科研 项目 由 五 所 大学 共同 负责 。",
        targetPinyin = "Zhè ge guójì kēyán xiàngmù yóu wǔ suǒ dàxué gòngtóng fùzé .",
        targetTranslation = "Proyek riset internasional ini ditangani bersama oleh lima universitas.",
        correctAnswer = "Zhè ge guójì kēyán xiàngmù yóu wǔ suǒ dàxué gòngtóng fùzé .\n这 个 国际 科研 项目 由 五 所 大学 共同 负责 。",
        options = listOf(
            "Zhè ge guójì kēyán xiàngmù yóu wǔ suǒ dàxué gòngtóng fùzé .\n这 个 国际 科研 项目 由 五 所 大学 共同 负责 。",
            "Wǒ hé péngyou zhōumò qù hǎibiān wán le .\n我 和 朋友 周末 去 海边 玩 了 。",
            "Zhè jiā diàn de kāfēi hé dàngāo dōu hěn xiāng .\n这 家 店 的 咖啡 和 蛋糕 都 很 香 。"
        ),
        audioToSpeak = "这个国际科研项目由五所大学共同负责。"
    ),

    Exercise(
        id = "u164_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "明确 每天 的 重点 任务 可以 大大 提高 工作 效率 。",
        targetPinyin = "Míngquè měitiān de zhòngdiǎn rènwu kěyǐ dàdà tígāo gōngzuò xiàolǜ .",
        targetTranslation = "Memperjelas tugas utama harian dapat sangat meningkatkan efisiensi kerja.",
        correctAnswer = "Míngquè měitiān de zhòngdiǎn rènwu kěyǐ dàdà tígāo gōngzuò xiàolǜ .\n明确 每天 的 重点 任务 可以 大大 提高 工作 效率 。",
        options = listOf(
            "Míngquè měitiān de zhòngdiǎn rènwu kěyǐ dàdà tígāo gōngzuò xiàolǜ .\n明确 每天 的 重点 任务 可以 大大 提高 工作 效率 。",
            "Tā měitiān xiàwǔ zài cāochǎng dǎ lánqiú .\n他 每天 下午 在 操场 打 篮球 。",
            "Jīntiān wǎnshang de yuèliang yòu dà yòu yuán .\n今天 晚上 的 月亮 又 大 又 圆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "明确每天的重点任务可以大大提高工作效率。"
    ),

    Exercise(
        id = "u164_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim ini menuntaskan proyek tepat waktu dengan efisiensi yang sangat tinggi.",
        targetHanzi = "团队 以 极 高 效率 按时 完成 了 项目 。",
        targetPinyin = "Tuánduì yǐ jí gāo xiàolǜ ànshí wánchéng le xiàngmù .",
        wordChips = listOf("团队:Tuánduì", "以:yǐ", "极:jí", "高:gāo", "效率:xiàolǜ", "按时:ànshí", "完成:wánchéng", "了:le", "项目:xiàngmù", "。:."),
        correctAnswer = "团队,以,极,高,效率,按时,完成,了,项目,。",
        illustrationRes = 0,
        audioToSpeak = "团队以极高效率按时完成了项目。"
    ),

    Exercise(
        id = "u164_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia ditunjuk menjadi penanggung jawab utama proyek teknologi hijau ini.",
        targetHanzi = "她 担任 这 个 绿色 项目 的 负责人 。",
        targetPinyin = "Tā dānrèn zhè ge lǜsè xiàngmù de fùzérén .",
        wordChips = listOf("她:Tā", "担任:dānrèn", "这:zhè", "个:ge", "绿色:lǜsè", "项目:xiàngmù", "的:de", "负责人:fùzérén", "。:."),
        correctAnswer = "她,担任,这,个,绿色,项目,的,负责人,。",
        audioToSpeak = "她担任这个绿色项目的负责人。"
    ),

    Exercise(
        id = "u164_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Istirahat yang cukup justru membuat efisiensi belajar kita semakin meningkat.",
        targetHanzi = "充足 休息 能 让 学习 效率 明显 提高 。",
        targetPinyin = "Chōngzú xiūxi néng ràng xuéxí xiàolǜ míngxiǎn tígāo .",
        wordChips = listOf("充足:Chōngzú", "休息:xiūxi", "能:néng", "让:ràng", "学习:xuéxí", "效率:xiàolǜ", "明显:míngxiǎn", "提高:tígāo", "。:."),
        correctAnswer = "充足,休息,能,让,学习,效率,明显,提高,。",
        audioToSpeak = "充足休息能让学习效率明显提高。"
    )
)

val bab164Stage4Part2Exercises = listOf(
    Exercise(
        id = "u164_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "形成",
        targetPinyin = "xíngchéng",
        targetTranslation = "membentuk",
        correctAnswer = "membentuk",
        audioToSpeak = "形成",
        pictureOptions = listOf(
            PictureOption("u164_s4_p2_opt1_1", "membentuk", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u164_s4_p2_opt1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u164_s4_p2_opt1_3", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u164_s4_p2_opt1_4", "sehat", "", R.drawable.art_med_healthy, false)
        )
    ),

    Exercise(
        id = "u164_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赞成",
        targetPinyin = "zànchéng",
        targetTranslation = "menyetujui / mendukung",
        correctAnswer = "menyetujui / mendukung",
        audioToSpeak = "赞成",
        pictureOptions = listOf(
            PictureOption("u164_s4_p2_opt2_1", "menyetujui / mendukung", "", R.drawable.art_two_friends, true),
            PictureOption("u164_s4_p2_opt2_2", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u164_s4_p2_opt2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u164_s4_p2_opt2_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u164_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u164_s4_p2_m3_1", "形成", "xíngchéng", "membentuk"),
            MatchPairItem("u164_s4_p2_m3_2", "赞成", "zànchéng", "menyetujui / mendukung"),
            MatchPairItem("u164_s4_p2_m3_3", "项目", "xiàngmù", "proyek / program"),
            MatchPairItem("u164_s4_p2_m3_4", "效率", "xiàolǜ", "efisiensi")
        )
    ),

    Exercise(
        id = "u164_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membentuk",
        sentenceWithBlank = "形成 (________)",
        targetHanzi = "形成",
        targetPinyin = "xíngchéng",
        correctAnswer = "xingcheng",
        keyboardKeys = listOf("x", "i", "n", "g", "c", "h", "e", "z", "a", "m", "u", "o"),
        audioToSpeak = "形成"
    ),

    Exercise(
        id = "u164_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyetujui / mendukung",
        sentenceWithBlank = "赞成 (________)",
        targetHanzi = "赞成",
        targetPinyin = "zànchéng",
        correctAnswer = "zancheng",
        keyboardKeys = listOf("z", "a", "n", "c", "h", "e", "g", "x", "i", "m", "u", "o"),
        audioToSpeak = "赞成"
    ),

    Exercise(
        id = "u164_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 多年 积累 ， 这 座 城市 形成 了 独特 的 创新 氛围 。",
        targetPinyin = "Jīngguò duōnián jīlěi , zhè zuò chéngshì xíngchéng le dútè de chuàngxīn fēnwéi .",
        targetTranslation = "Setelah akumulasi bertahun-tahun, kota ini membentuk suasana inovasi yang unik.",
        correctAnswer = "Jīngguò duōnián jīlěi , zhè zuò chéngshì xíngchéng le dútè de chuàngxīn fēnwéi .\n经过 多年 积累 ， 这 座 城市 形成 了 独特 的 创新 氛围 。",
        options = listOf(
            "Jīngguò duōnián jīlěi , zhè zuò chéngshì xíngchéng le dútè de chuàngxīn fēnwéi .\n经过 多年 积累 ， 这 座 城市 形成 了 独特 的 创新 氛围 。",
            "Tā zuótiān zài túshūguǎn jiè le sān běn xiǎoshuō .\n他 昨天 在 图书馆 借 了 三 本 小说 。",
            "Wǒmen jīntiān zhōngwǔ yìqǐ qù chī huǒguō ba .\n我们 今天 中午 一起 去 吃 火锅 吧 。"
        ),
        audioToSpeak = "经过多年积累，这座城市形成了独特的创新氛围。"
    ),

    Exercise(
        id = "u164_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大多数 成员 都 赞成 这 份 切实 可行 的 改进 建议 。",
        targetPinyin = "Dàduōshù chéngyuán dōu zànchéng zhè fèn qièshí kěxíng de gǎijìn jiànyì .",
        targetTranslation = "Sebagian besar anggota menyetujui usulan perbaikan yang realistis dan dapat dijalankan ini.",
        correctAnswer = "Dàduōshù chéngyuán dōu zànchéng zhè fèn qièshí kěxíng de gǎijìn jiànyì .\n大多数 成员 都 赞成 这 份 切实 可行 的 改进 建议 。",
        options = listOf(
            "Dàduōshù chéngyuán dōu zànchéng zhè fèn qièshí kěxíng de gǎijìn jiànyì .\n大多数 成员 都 赞成 这 份 切实 可行 的 改进 建议 。",
            "Xiàtiān de bàngwǎn qù hébiān sànbù hěn liángkuai .\n夏天 的 傍晚 去 河边 散步 很 凉快 。",
            "Tā mǎi le yì zhāng míngtiān qù Shànghǎi de huǒchēpiào .\n他 买 了 一 张 明天 去 上海 的 火车票 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "大多数成员都赞成这份切实可行的改进建议。"
    ),

    Exercise(
        id = "u164_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sepenuhnya mendukung rencana kerja sama ramah lingkungan yang Anda ajukan.",
        targetHanzi = "我 完全 赞成 你 提出 的 环保 方案 。",
        targetPinyin = "Wǒ wánquán zànchéng nǐ tíchū de huánbǎo fāng'àn .",
        wordChips = listOf("我:Wǒ", "完全:wánquán", "赞成:zànchéng", "你:nǐ", "提出:tíchū", "的:de", "环保:huánbǎo", "方案:fāng'àn", "。:."),
        correctAnswer = "我,完全,赞成,你,提出,的,环保,方案,。",
        illustrationRes = 0,
        audioToSpeak = "我完全赞成你提出的环保方案。"
    ),

    Exercise(
        id = "u164_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kebiasaan baik terbentuk melalui latihan konsisten dalam waktu yang lama.",
        targetHanzi = "良好 习惯 是 长期 坚持 形成 的 。",
        targetPinyin = "Liánghǎo xíguàn shì chángqī jiānchí xíngchéng de .",
        wordChips = listOf("良好:Liánghǎo", "习惯:xíguàn", "是:shì", "长期:chángqī", "坚持:jiānchí", "形成:xíngchéng", "的:de", "。:."),
        correctAnswer = "良好,习惯,是,长期,坚持,形成,的,。",
        audioToSpeak = "良好习惯是长期坚持形成的。"
    ),

    Exercise(
        id = "u164_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika semua orang menyetujui jadwal ini, mari kita segera memulainya.",
        targetHanzi = "如果 大家 都 赞成 ， 我们 就 按 计划 执行 。",
        targetPinyin = "Rúguǒ dàjiā dōu zànchéng , wǒmen jiù àn jìhuà zhíxíng .",
        wordChips = listOf("如果:Rúguǒ", "大家:dàjiā", "都:dōu", "赞成:zànchéng", "，:,", "我们:wǒmen", "就:jiù", "按:àn", "计划:jìhuà", "执行:zhíxíng", "。:."),
        correctAnswer = "如果,大家,都,赞成,，,我们,就,按,计划,执行,。",
        audioToSpeak = "如果大家都赞成，我们就按计划执行。"
    )
)
