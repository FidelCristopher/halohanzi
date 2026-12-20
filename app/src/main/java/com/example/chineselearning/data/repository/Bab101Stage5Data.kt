package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab101Stage5Part1Exercises = listOf(
    Exercise(
        id = "u101_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暂时",
        targetPinyin = "zànshí",
        targetTranslation = "sementara",
        correctAnswer = "sementara",
        audioToSpeak = "暂时",
        pictureOptions = listOf(
            PictureOption("u101_s5_p1_opt1_1", "sementara", "", R.drawable.art_time_clock, true),
            PictureOption("u101_s5_p1_opt1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u101_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u101_s5_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u101_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena jalan sedang diperbaiki, rute bus kota dialihkan untuk sementara waktu.",
        targetHanzi = "因为 道路 施工 ， 公交 线路 暂时 调整 为 绕行 。",
        targetPinyin = "Yīnwèi dàolù shīgōng , gōngjiāo xiànlù zànshí tiáozhěng wéi ràoxíng .",
        wordChips = listOf("因为:Yīnwèi", "道路:dàolù", "施工:shīgōng", "，:,", "公交:gōngjiāo", "线路:xiànlù", "暂时:zànshí", "调整:tiáozhěng", "为:wéi", "绕行:ràoxíng", "。:."),
        correctAnswer = "因为,道路,施工,，,公交,线路,暂时,调整,为,绕行,。",
        audioToSpeak = "因为道路施工，公交线路暂时调整为绕行。"
    ),

    Exercise(
        id = "u101_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s5_p1_m3_1", "暂时", "zànshí", "sementara waktu"),
            MatchPairItem("u101_s5_p1_m3_2", "之", "zhī", "partikel klasik"),
            MatchPairItem("u101_s5_p1_m3_3", "绕行", "ràoxíng", "memutar rute"),
            MatchPairItem("u101_s5_p1_m3_4", "期间", "qījiān", "selama periode")
        )
    ),

    Exercise(
        id = "u101_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sementara",
        sentenceWithBlank = "暂时 (________)",
        targetHanzi = "暂时",
        targetPinyin = "zànshí",
        correctAnswer = "zanshi",
        keyboardKeys = listOf("z", "a", "n", "s", "h", "i", "e", "o", "u", "g", "b", "d"),
        audioToSpeak = "暂时"
    ),

    Exercise(
        id = "u101_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ketepatan waktu merupakan salah satu kebiasaan paling penting bagi pekerja profesional.",
        targetHanzi = "守时 是 职场 人 最 重要 的 习惯 之 一 。",
        targetPinyin = "Shǒushí shì zhíchǎng rén zuì zhòngyào de xíguàn zhī yī .",
        wordChips = listOf("守时:Shǒushí", "是:shì", "职场:zhíchǎng", "人:rén", "最:zuì", "重要:zhòngyào", "的:de", "习惯:xíguàn", "之:zhī", "一:yī", "。:."),
        correctAnswer = "守时,是,职场,人,最,重要,的,习惯,之,一,。",
        illustrationRes = 0,
        audioToSpeak = "守时是职场人最重要的习惯之一。"
    ),

    Exercise(
        id = "u101_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 困难 只是 暂时 的 ， 大家 很快 就 能 克服 。",
        targetPinyin = "Zhège kùnnan zhǐshì zànshí de , dàjiā hěnkuài jiù néng kèfú .",
        targetTranslation = "Kesulitan ini hanyalah sementara, semua orang akan segera mampu mengatasinya.",
        correctAnswer = "Zhège kùnnan zhǐshì zànshí de , dàjiā hěnkuài jiù néng kèfú .\n这个 困难 只是 暂时 的 ， 大家 很快 就 能 克服 。",
        options = listOf(
            "Zhège kùnnan zhǐshì zànshí de , dàjiā hěnkuài jiù néng kèfú .\n这个 困难 只是 暂时 的 ， 大家 很快 就 能 克服 。",
            "Wǒ jīntiān zǎoshang chī le miànbāo hé jīdàn .\n我 今天 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài jiàoshì lǐ fùxí míngtiān de kǎoshì .\n他 正在 教室 里 复习 明天 的 考试 。"
        ),
        audioToSpeak = "这个困难只是暂时的，大家很快就能克服。"
    ),

    Exercise(
        id = "u101_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "之",
        targetPinyin = "zhī",
        targetTranslation = "partikel penghubung klasik",
        correctAnswer = "partikel penghubung klasik",
        audioToSpeak = "之",
        pictureOptions = listOf(
            PictureOption("u101_s5_p1_opt7_1", "partikel penghubung klasik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u101_s5_p1_opt7_2", "di depan", "", R.drawable.art_pos_front, false),
            PictureOption("u101_s5_p1_opt7_3", "di luar", "", R.drawable.art_pos_out, false),
            PictureOption("u101_s5_p1_opt7_4", "di atas", "", R.drawable.art_pos_up, false)
        )
    ),

    Exercise(
        id = "u101_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "partikel penghubung klasik",
        sentenceWithBlank = "之 (________)",
        targetHanzi = "之",
        targetPinyin = "zhī",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "n", "g", "b", "d", "s"),
        audioToSpeak = "之"
    ),

    Exercise(
        id = "u101_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap seluruh laporan selesai diserahkan dalam jangka waktu tiga hari kerja.",
        targetHanzi = "请 务必 在 三 个 工作日 之 内 完成 提交 。",
        targetPinyin = "Qǐng wùbì zài sān ge gōngzuòrì zhī nèi wánchéng tíjiāo .",
        wordChips = listOf("请:Qǐng", "务必:wùbì", "在:zài", "三:sān", "个:ge", "工作日:gōngzuòrì", "之:zhī", "内:nèi", "完成:wánchéng", "提交:tíjiāo", "。:."),
        correctAnswer = "请,务必,在,三,个,工作日,之,内,完成,提交,。",
        audioToSpeak = "请务必在三个工作日之内完成提交。"
    ),

    Exercise(
        id = "u101_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s5_p1_m10_1", "暂时", "zànshí", "untuk sementara"),
            MatchPairItem("u101_s5_p1_m10_2", "之一", "zhīyī", "salah satu dari"),
            MatchPairItem("u101_s5_p1_m10_3", "守时", "shǒushí", "disiplin waktu"),
            MatchPairItem("u101_s5_p1_m10_4", "之内", "zhīnèi", "di dalam batas")
        )
    )
)

val bab101Stage5Part2Exercises = listOf(
    Exercise(
        id = "u101_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "准时",
        targetPinyin = "zhǔnshí",
        targetTranslation = "tepat waktu",
        correctAnswer = "tepat waktu",
        audioToSpeak = "准时",
        pictureOptions = listOf(
            PictureOption("u101_s5_p2_opt1_1", "tepat waktu", "", R.drawable.art_acc_wristwatch, true),
            PictureOption("u101_s5_p2_opt1_2", "mulut", "", R.drawable.art_body_mouth, false),
            PictureOption("u101_s5_p2_opt1_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u101_s5_p2_opt1_4", "pernikahan", "", R.drawable.art_rel_wedding, false)
        )
    ),

    Exercise(
        id = "u101_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kereta cepat ini selalu berangkat dan tiba di stasiun tepat waktu setiap hari.",
        targetHanzi = "这 趟 高铁 每天 都 准时 发车 并 准点 到达 。",
        targetPinyin = "Zhè tàng gāotiě měitiān dōu zhǔnshí fāchē bìng zhǔndiǎn dàodá .",
        wordChips = listOf("这:Zhè", "趟:tàng", "高铁:gāotiě", "每天:měitiān", "都:dōu", "准时:zhǔnshí", "发车:fāchē", "并:bìng", "准点:zhǔndiǎn", "到达:dàodá", "。:."),
        correctAnswer = "这,趟,高铁,每天,都,准时,发车,并,准点,到达,。",
        audioToSpeak = "这趟高铁每天都准时发车并准点到达。"
    ),

    Exercise(
        id = "u101_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s5_p2_m3_1", "准时", "zhǔnshí", "tepat waktu"),
            MatchPairItem("u101_s5_p2_m3_2", "自", "zì", "sejak / dari"),
            MatchPairItem("u101_s5_p2_m3_3", "发车", "fāchē", "berangkat (kereta)"),
            MatchPairItem("u101_s5_p2_m3_4", "开幕", "kāimù", "dibuka resmi")
        )
    ),

    Exercise(
        id = "u101_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tepat waktu",
        sentenceWithBlank = "准时 (________)",
        targetHanzi = "准时",
        targetPinyin = "zhǔnshí",
        correctAnswer = "zhunshi",
        keyboardKeys = listOf("z", "h", "u", "n", "s", "i", "a", "e", "o", "g", "b", "d"),
        audioToSpeak = "准时"
    ),

    Exercise(
        id = "u101_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sejak awal tahun ini, perusahaan menerapkan sistem jadwal kerja yang lebih fleksibel.",
        targetHanzi = "自 今年 年初 以来 ， 公司 实行 了 弹性 考勤 制度 。",
        targetPinyin = "Zì jīnnián niánchū yǐlái , gōngsī shíxíng le tánxìng kǎoqín zhìdù .",
        wordChips = listOf("自:Zì", "今年:jīnnián", "年初:niánchū", "以来:yǐlái", "，:,", "公司:gōngsī", "实行:shíxíng", "了:le", "弹性:tánxìng", "考勤:kǎoqín", "制度:zhìdù", "。:."),
        correctAnswer = "自,今年,年初,以来,，,公司,实行,了,弹性,考勤,制度,。",
        illustrationRes = 0,
        audioToSpeak = "自今年年初以来，公司实行了弹性考勤制度。"
    ),

    Exercise(
        id = "u101_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "国际 论坛 将 于 明天 上午 九点 准时 开幕 。",
        targetPinyin = "Guójì lùntán jiāng yú míngtiān shàngwǔ jiǔdiǎn zhǔnshí kāimù .",
        targetTranslation = "Forum internasional akan dibuka tepat waktu besok pagi pukul sembilan.",
        correctAnswer = "Guójì lùntán jiāng yú míngtiān shàngwǔ jiǔdiǎn zhǔnshí kāimù .\n国际 论坛 将 于 明天 上午 九点 准时 开幕 。",
        options = listOf(
            "Guójì lùntán jiāng yú míngtiān shàngwǔ jiǔdiǎn zhǔnshí kāimù .\n国际 论坛 将 于 明天 上午 九点 准时 开幕 。",
            "Jīntiān xiàwǔ fēng hěn dà , búyào qù hǎibiān wán .\n今天 下午 风 很 大 ， 不要 去 海边 玩 。",
            "Wǒmen měi nián chūnjié dōu huí lǎojiā kàn yéye .\n我们 每 年 春节 都 回 老家 看 爷爷 。"
        ),
        audioToSpeak = "国际论坛将于明天上午九点准时开幕。"
    ),

    Exercise(
        id = "u101_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自",
        targetPinyin = "zì",
        targetTranslation = "sejak / dari",
        correctAnswer = "sejak / dari",
        audioToSpeak = "自",
        pictureOptions = listOf(
            PictureOption("u101_s5_p2_opt7_1", "sejak / dari", "", R.drawable.art_calendar_clock, true),
            PictureOption("u101_s5_p2_opt7_2", "jam dinding", "", R.drawable.art_time_clock, false),
            PictureOption("u101_s5_p2_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u101_s5_p2_opt7_4", "berwisata", "", R.drawable.art_tour_travel, false)
        )
    ),

    Exercise(
        id = "u101_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sejak / dari",
        sentenceWithBlank = "自 (________)",
        targetHanzi = "自",
        targetPinyin = "zì",
        correctAnswer = "zi",
        keyboardKeys = listOf("z", "i", "a", "e", "o", "u", "n", "g", "b", "d", "h", "s"),
        audioToSpeak = "自"
    ),

    Exercise(
        id = "u101_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pameran seni kota ini dibuka sejak hari Senin hingga berakhir hari Minggu sore.",
        targetHanzi = "本次 展览 自 周一 开始 ， 一直 持续 到 周日 。",
        targetPinyin = "Běncì zhǎnlǎn zì zhōuyī kāishǐ , yìzhí chíxù dào zhōurì .",
        wordChips = listOf("本次:Běncì", "展览:zhǎnlǎn", "自:zì", "周一:zhōuyī", "开始:kāishǐ", "，:,", "一直:yìzhí", "持续:chíxù", "到:dào", "周日:zhōurì", "。:."),
        correctAnswer = "本次,展览,自,周一,开始,，,一直,持续,到,周日,。",
        audioToSpeak = "本次展览自周一开始，一直持续到周日。"
    ),

    Exercise(
        id = "u101_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u101_s5_p2_m10_1", "准时", "zhǔnshí", "tepat jamnya"),
            MatchPairItem("u101_s5_p2_m10_2", "自", "zì", "dimulai dari"),
            MatchPairItem("u101_s5_p2_m10_3", "持续", "chíxù", "berlangsung terus"),
            MatchPairItem("u101_s5_p2_m10_4", "年初", "niánchū", "awal tahun")
        )
    )
)
