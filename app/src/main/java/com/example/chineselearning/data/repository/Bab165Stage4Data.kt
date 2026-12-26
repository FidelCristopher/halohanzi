package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab165Stage4Part1Exercises = listOf(
    Exercise(
        id = "u165_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "尽力",
        targetPinyin = "jìnlì",
        targetTranslation = "berusaha sebaik mungkin",
        correctAnswer = "berusaha sebaik mungkin",
        audioToSpeak = "尽力",
        pictureOptions = listOf(
            PictureOption("u165_s4_p1_opt1_1", "berusaha sebaik mungkin", "", R.drawable.art_sport_fitness, true),
            PictureOption("u165_s4_p1_opt1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u165_s4_p1_opt1_3", "stasiun kereta", "", R.drawable.art_trans_train_station, false),
            PictureOption("u165_s4_p1_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u165_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "勤奋",
        targetPinyin = "qínfèn",
        targetTranslation = "rajin / tekun",
        correctAnswer = "rajin / tekun",
        audioToSpeak = "勤奋",
        pictureOptions = listOf(
            PictureOption("u165_s4_p1_opt2_1", "rajin / tekun", "", R.drawable.art_edu_study, true),
            PictureOption("u165_s4_p1_opt2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u165_s4_p1_opt2_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u165_s4_p1_opt2_4", "cuaca cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),

    Exercise(
        id = "u165_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s4_p1_m3_1", "尽力", "jìnlì", "berusaha sebaik mungkin"),
            MatchPairItem("u165_s4_p1_m3_2", "勤奋", "qínfèn", "rajin / tekun"),
            MatchPairItem("u165_s4_p1_m3_3", "无效", "wúxiào", "tidak berlaku / nihil"),
            MatchPairItem("u165_s4_p1_m3_4", "严肃", "yánsù", "serius / tegas")
        )
    ),

    Exercise(
        id = "u165_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berusaha sebaik mungkin",
        sentenceWithBlank = "尽力 (________)",
        targetHanzi = "尽力",
        targetPinyin = "jìnlì",
        correctAnswer = "jinli",
        keyboardKeys = listOf("j", "i", "n", "l", "q", "f", "e", "w", "u", "x", "a", "o"),
        audioToSpeak = "尽力"
    ),

    Exercise(
        id = "u165_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rajin / tekun",
        sentenceWithBlank = "勤奋 (________)",
        targetHanzi = "勤奋",
        targetPinyin = "qínfèn",
        correctAnswer = "qinfen",
        keyboardKeys = listOf("q", "i", "n", "f", "e", "j", "l", "w", "u", "x", "a", "o"),
        audioToSpeak = "勤奋"
    ),

    Exercise(
        id = "u165_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只要 每 个 人 都 尽力 而 为 ， 我们 就 无怨无悔 。",
        targetPinyin = "Zhǐyào měi ge rén dōu jìnlì ér wéi , wǒmen jiù wúyuànwúhuǐ .",
        targetTranslation = "Asalkan setiap orang berusaha sebaik mungkin, kita tidak akan pernah menyesal.",
        correctAnswer = "Zhǐyào měi ge rén dōu jìnlì ér wéi , wǒmen jiù wúyuànwúhuǐ .\n只要 每 个 人 都 尽力 而 为 ， 我们 就 无怨无悔 。",
        options = listOf(
            "Zhǐyào měi ge rén dōu jìnlì ér wéi , wǒmen jiù wúyuànwúhuǐ .\n只要 每 个 人 都 尽力 而 为 ， 我们 就 无怨无悔 。",
            "Wǒ hé péngyou zhōumò qù hǎibiān wán le .\n我 和 朋友 周末 去 海边 玩 了 。",
            "Zhè jiā diàn de kāfēi hé dàngāo dōu hěn xiāng .\n这 家 店 的 咖啡 和 蛋糕 都 很 香 。"
        ),
        audioToSpeak = "只要每个人都尽力而为，我们就无怨无悔。"
    ),

    Exercise(
        id = "u165_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 学习 非常 勤奋 ， 每天 清晨 都 在 图书馆 背诵 课文 。",
        targetPinyin = "Tā xuéxí fēicháng qínfèn , měitiān qīngchén dōu zài túshūguǎn bèisòng kèwén .",
        targetTranslation = "Ia belajar sangat tekun, setiap pagi selalu menghafal teks pelajaran di perpustakaan.",
        correctAnswer = "Tā xuéxí fēicháng qínfèn , měitiān qīngchén dōu zài túshūguǎn bèisòng kèwén .\n他 学习 非常 勤奋 ， 每天 清晨 都 在 图书馆 背诵 课文 。",
        options = listOf(
            "Tā xuéxí fēicháng qínfèn , měitiān qīngchén dōu zài túshūguǎn bèisòng kèwén .\n他 学习 非常 勤奋 ， 每天 清晨 都 在 图书馆 背诵 课文 。",
            "Tā měitiān xiàwǔ zài cāochǎng dǎ lánqiú .\n他 每天 下午 在 操场 打 篮球 。",
            "Jīntiān wǎnshang de yuèliang yòu dà yòu yuán .\n今天 晚上 的 月亮 又 大 又 圆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "他学习非常勤奋，每天清晨都在图书馆背诵课文。"
    ),

    Exercise(
        id = "u165_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tenang saja, saya akan berusaha sebaik mungkin membantu kamu menyelesaikan tugas ini.",
        targetHanzi = "放心 吧 ， 我 一定 尽力 帮助 你 完成 任务 。",
        targetPinyin = "Fàngxīn ba , wǒ yídìng jìnlì bāngzhù nǐ wánchéng rènwu .",
        wordChips = listOf("放心:Fàngxīn", "吧:ba", "，:,", "我:wǒ", "一定:yídìng", "尽力:jìnlì", "帮助:bāngzhù", "你:nǐ", "完成:wánchéng", "任务:rènwu", "。:."),
        correctAnswer = "放心,吧,，,我,一定,尽力,帮助,你,完成,任务,。",
        illustrationRes = 0,
        audioToSpeak = "放心吧，我一定尽力帮助你完成任务。"
    ),

    Exercise(
        id = "u165_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua anggota sudah berusaha sebaik mungkin memperbaiki kendala teknis tersebut.",
        targetHanzi = "团队 已经 尽力 解决 了 技术 故障 。",
        targetPinyin = "Tuánduì yǐjīng jìnlì jiějué le jìshù gùzhàng .",
        wordChips = listOf("团队:Tuánduì", "已经:yǐjīng", "尽力:jìnlì", "解决:jiějué", "了:le", "技术:jìshù", "故障:gùzhàng", "。:."),
        correctAnswer = "团队,已经,尽力,解决,了,技术,故障,。",
        audioToSpeak = "团队已经尽力解决了技术故障。"
    ),

    Exercise(
        id = "u165_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ketekunan dan kerajinan adalah jalan paling pasti menuju keberhasilan.",
        targetHanzi = "勤奋 踏实 是 通往 成功 最 可靠 的 道路 。",
        targetPinyin = "Qínfèn tāshi shì tōngwǎng chénggōng zuì kěkào de dàolù .",
        wordChips = listOf("勤奋:Qínfèn", "踏实:tāshi", "是:shì", "通往:tōngwǎng", "成功:chénggōng", "最:zuì", "可靠:kěkào", "的:de", "道路:dàolù", "。:."),
        correctAnswer = "勤奋,踏实,是,通往,成功,最,可靠,的,道路,。",
        audioToSpeak = "勤奋踏实是通往成功最可靠的道路。"
    )
)

val bab165Stage4Part2Exercises = listOf(
    Exercise(
        id = "u165_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无效",
        targetPinyin = "wúxiào",
        targetTranslation = "tidak berlaku / nihil",
        correctAnswer = "tidak berlaku / nihil",
        audioToSpeak = "无效",
        pictureOptions = listOf(
            PictureOption("u165_s4_p2_opt1_1", "tidak berlaku / nihil", "", R.drawable.art_mod_wrong, true),
            PictureOption("u165_s4_p2_opt1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u165_s4_p2_opt1_3", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u165_s4_p2_opt1_4", "sehat", "", R.drawable.art_med_healthy, false)
        )
    ),

    Exercise(
        id = "u165_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "严肃",
        targetPinyin = "yánsù",
        targetTranslation = "serius / tegas",
        correctAnswer = "serius / tegas",
        audioToSpeak = "严肃",
        pictureOptions = listOf(
            PictureOption("u165_s4_p2_opt2_1", "serius / tegas", "", R.drawable.art_person_guru, true),
            PictureOption("u165_s4_p2_opt2_2", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u165_s4_p2_opt2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u165_s4_p2_opt2_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u165_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u165_s4_p2_m3_1", "无效", "wúxiào", "tidak berlaku / nihil"),
            MatchPairItem("u165_s4_p2_m3_2", "严肃", "yánsù", "serius / tegas"),
            MatchPairItem("u165_s4_p2_m3_3", "尽力", "jìnlì", "berusaha sebaik mungkin"),
            MatchPairItem("u165_s4_p2_m3_4", "勤奋", "qínfèn", "rajin / tekun")
        )
    ),

    Exercise(
        id = "u165_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak berlaku / nihil",
        sentenceWithBlank = "无效 (________)",
        targetHanzi = "无效",
        targetPinyin = "wúxiào",
        correctAnswer = "wuxiao",
        keyboardKeys = listOf("w", "u", "x", "i", "a", "o", "y", "n", "s", "j", "l", "q"),
        audioToSpeak = "无效"
    ),

    Exercise(
        id = "u165_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "serius / tegas",
        sentenceWithBlank = "严肃 (________)",
        targetHanzi = "严肃",
        targetPinyin = "yánsù",
        correctAnswer = "yansu",
        keyboardKeys = listOf("y", "a", "n", "s", "u", "w", "x", "i", "o", "j", "l", "q"),
        audioToSpeak = "严肃"
    ),

    Exercise(
        id = "u165_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 张 优惠券 已经 过期 ， 目前 无法 使用 且 视为 无效 。",
        targetPinyin = "Zhè zhāng yōuhuìquàn yǐjīng guòqī , mùqián wúfǎ shǐyòng qiě shìwéi wúxiào .",
        targetTranslation = "Kupon diskon ini sudah kedaluwarsa, saat ini tidak bisa dipakai dan dianggap tidak berlaku.",
        correctAnswer = "Zhè zhāng yōuhuìquàn yǐjīng guòqī , mùqián wúfǎ shǐyòng qiě shìwéi wúxiào .\n这 张 优惠券 已经 过期 ， 目前 无法 使用 且 视为 无效 。",
        options = listOf(
            "Zhè zhāng yōuhuìquàn yǐjīng guòqī , mùqián wúfǎ shǐyòng qiě shìwéi wúxiào .\n这 张 优惠券 已经 过期 ， 目前 无法 使用 且 视为 无效 。",
            "Tā zuótiān zài túshūguǎn jiè le sān běn xiǎoshuō .\n他 昨天 在 图书馆 借 了 三 本 小说 。",
            "Wǒmen jīntiān zhōngwǔ yìqǐ qù chī huǒguō ba .\n我们 今天 中午 一起 去 吃 火锅 吧 。"
        ),
        audioToSpeak = "这张优惠券已经过期，目前无法使用且视为无效。"
    ),

    Exercise(
        id = "u165_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "科学 研究 是 一 项 严肃 的 工作 ， 容不得 半点 马虎 。",
        targetPinyin = "Kēxué yánjiū shì yí xiàng yánsù de gōngzuò , róngbude bàndiǎn mǎhu .",
        targetTranslation = "Penelitian ilmiah adalah pekerjaan yang serius dan tidak menoleransi sedikit pun kecerobohan.",
        correctAnswer = "Kēxué yánjiū shì yí xiàng yánsù de gōngzuò , róngbude bàndiǎn mǎhu .\n科学 研究 是 一 项 严肃 的 工作 ， 容不得 半点 马虎 。",
        options = listOf(
            "Kēxué yánjiū shì yí xiàng yánsù de gōngzuò , róngbude bàndiǎn mǎhu .\n科学 研究 是 一 项 严肃 的 工作 ， 容不得 半点 马虎 。",
            "Xiàtiān de bàngwǎn qù hébiān sànbù hěn liángkuai .\n夏天 的 傍晚 去 河边 散步 很 凉快 。",
            "Tā mǎi le yì zhāng míngtiān qù Shànghǎi de huǒchēpiào .\n他 买 了 一 张 明天 去 上海 的 火车票 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "科学研究是一项严肃的工作，容不得半点马虎。"
    ),

    Exercise(
        id = "u165_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus menyikapi setiap masukan pelanggan dengan sikap serius dan bertanggung jawab.",
        targetHanzi = "我们 要 用 严肃 态度 对待 每 份 反馈 。",
        targetPinyin = "Wǒmen yào yòng yánsù tàidù duìdài měi fèn fǎnkuì .",
        wordChips = listOf("我们:Wǒmen", "要:yào", "用:yòng", "严肃:yánsù", "态度:tàidù", "对待:duìdài", "每:měi", "份:fèn", "反馈:fǎnkuì", "。:."),
        correctAnswer = "我们,要,用,严肃,态度,对待,每,份,反馈,。",
        illustrationRes = 0,
        audioToSpeak = "我们要用严肃态度对待每份反馈。"
    ),

    Exercise(
        id = "u165_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kontrak tanpa tanda tangan resmi dan stempel dianggap tidak berlaku.",
        targetHanzi = "未 签字 盖章 的 合同 视为 无效 。",
        targetPinyin = "Wèi qiānzì gàizhāng de hétóng shìwéi wúxiào .",
        wordChips = listOf("未:Wèi", "签字:qiānzì", "盖章:gàizhāng", "的:de", "合同:hétóng", "视为:shìwéi", "无效:wúxiào", "。:."),
        correctAnswer = "未,签字,盖章,的,合同,视为,无效,。",
        audioToSpeak = "未签字盖章的合同视为无效。"
    ),

    Exercise(
        id = "u165_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meski tampak tegas di kelas, sebenarnya profesor itu sangat ramah kepada mahasiswa.",
        targetHanzi = "教授 上课 时 很 严肃 ， 课后 却 很 亲切 。",
        targetPinyin = "Jiàoshòu shàngkè shí hěn yánsù , kèhòu què hěn qīnqiè .",
        wordChips = listOf("教授:Jiàoshòu", "上课:shàngkè", "时:shí", "很:hěn", "严肃:yánsù", "，:,", "课后:kèhòu", "却:què", "很:hěn", "亲切:qīnqiè", "。:."),
        correctAnswer = "教授,上课,时,很,严肃,，,课后,却,很,亲切,。",
        audioToSpeak = "教授上课时很严肃，课后却很亲切。"
    )
)
