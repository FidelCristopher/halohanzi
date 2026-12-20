package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 67: Tugas Kantor, Rapat & Kolaborasi Tim - STAGE 2
// =========================================================================

val bab67Stage2Part1Exercises = listOf(
    Exercise(
        id = "u67_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打印机",
        targetPinyin = "dǎyìnjī",
        targetTranslation = "mesin pencetak / printer",
        correctAnswer = "mesin pencetak / printer",
        audioToSpeak = "打印机",
        pictureOptions = listOf(
            PictureOption("u67_s2_p1_opt1_1", "mesin pencetak / printer", "", R.drawable.art_work_office, true),
            PictureOption("u67_s2_p1_opt1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u67_s2_p1_opt1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u67_s2_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u67_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kertas di mesin pencetak kantor habis, harap isi ulang.",
        targetHanzi = "办公室 的 打印机 没 纸 了 请 装上 新 纸",
        targetPinyin = "Bàngōngshì de dǎyìnjī méi zhǐ le qǐng zhuāngshàng xīn zhǐ",
        wordChips = listOf("办公室:Bàngōngshì", "的:de", "打印机:dǎyìnjī", "没:méi", "纸:zhǐ", "了:le", "请:qǐng", "装上:zhuāngshàng", "新:xīn", "纸:zhǐ"),
        correctAnswer = "办公室,的,打印机,没,纸,了,请,装上,新,纸",
        audioToSpeak = "办公室的打印机没纸了，请装上新纸。"
    ),

    Exercise(
        id = "u67_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s2_p1_m3_1", "打印机", "dǎyìnjī", "mesin pencetak / printer"),
            MatchPairItem("u67_s2_p1_m3_2", "复印", "fùyìn", "memfotokopi"),
            MatchPairItem("u67_s2_p1_m3_3", "身份证", "shēnfènzhèng", "kartu identitas"),
            MatchPairItem("u67_s2_p1_m3_4", "纸", "zhǐ", "kertas")
        )
    ),

    Exercise(
        id = "u67_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mesin pencetak / printer",
        sentenceWithBlank = "打印机 (________)",
        targetHanzi = "打印机",
        targetPinyin = "dǎyìnjī",
        correctAnswer = "dayinji",
        keyboardKeys = listOf("d", "a", "y", "i", "n", "j", "e", "o", "u", "b", "g", "h"),
        audioToSpeak = "打印机"
    ),

    Exercise(
        id = "u67_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong bantu saya memfotokopi dua lembar kartu identitas ini.",
        targetHanzi = "请 帮 我 把 这张 身份证 复印 两份",
        targetPinyin = "Qǐng bāng wǒ bǎ zhèzhāng shēnfènzhèng fùyìn liǎngfèn",
        wordChips = listOf("请:Qǐng", "帮:bāng", "我:wǒ", "把:bǎ", "这张:zhèzhāng", "身份证:shēnfènzhèng", "复印:fùyìn", "两份:liǎngfèn"),
        correctAnswer = "请,帮,我,把,这张,身份证,复印,两份",
        illustrationRes = 0,
        audioToSpeak = "请帮我把这张身份证复印两份。"
    ),

    Exercise(
        id = "u67_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这台 新 打印机 的 速度 很快 ， 字迹 清晰 。",
        targetPinyin = "Zhètái xīn dǎyìnjī de sùdù hěnkuài , zìjì qīngxī .",
        targetTranslation = "Mesin pencetak baru ini mencetak sangat cepat dan jernih.",
        correctAnswer = "Zhètái xīn dǎyìnjī de sùdù hěnkuài , zìjì qīngxī .\n这台 新 打印机 的 速度 很快 ， 字迹 清晰 。",
        options = listOf(
            "Zhètái xīn dǎyìnjī de sùdù hěnkuài , zìjì qīngxī .\n这台 新 打印机 的 速度 很快 ， 字迹 清晰 。",
            "Zhètàng xīn lièchē de sùdù hěnkuài , zuòwèi shūshì .\n这趟 新 列车 的 速度 很快 ， 座位 舒适 。",
            "Zhèjiā xīn fànguǎn de shàngcài hěnkuài , wèidào xiānměi .\n这家 新 饭馆 的 上菜 很快 ， 味道 鲜美 。"
        ),
        audioToSpeak = "这台新打印机的速度很快，字迹清晰。"
    ),

    Exercise(
        id = "u67_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "复印",
        targetPinyin = "fùyìn",
        targetTranslation = "memfotokopi",
        correctAnswer = "memfotokopi",
        audioToSpeak = "复印",
        pictureOptions = listOf(
            PictureOption("u67_s2_p1_opt7_1", "memfotokopi", "", R.drawable.art_edu_notebook, true),
            PictureOption("u67_s2_p1_opt7_2", "pusat belanja", "", R.drawable.art_shop_mall, false),
            PictureOption("u67_s2_p1_opt7_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u67_s2_p1_opt7_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u67_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memfotokopi",
        sentenceWithBlank = "复印 (________)",
        targetHanzi = "复印",
        targetPinyin = "fùyìn",
        correctAnswer = "fuyin",
        keyboardKeys = listOf("f", "u", "y", "i", "n", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "复印"
    ),

    Exercise(
        id = "u67_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia pergi ke toko fotokopi menggandakan buku panduan rapat.",
        targetHanzi = "她 去 文印店 复印 了 几本 会议 手册",
        targetPinyin = "Tā qù wényìndiàn fùyìn le jǐběn huìyì shǒucè",
        wordChips = listOf("她:Tā", "去:qù", "文印店:wényìndiàn", "复印:fùyìn", "了:le", "几本:jǐběn", "会议:huìyì", "手册:shǒucè"),
        correctAnswer = "她,去,文印店,复印,了,几本,会议,手册",
        audioToSpeak = "她去文印店复印了几本会议手册。"
    ),

    Exercise(
        id = "u67_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s2_p1_m10_1", "打印机", "dǎyìnjī", "printer"),
            MatchPairItem("u67_s2_p1_m10_2", "复印", "fùyìn", "memfotokopi"),
            MatchPairItem("u67_s2_p1_m10_3", "手册", "shǒucè", "buku panduan"),
            MatchPairItem("u67_s2_p1_m10_4", "清晰", "qīngxī", "jernih / jelas")
        )
    )
)

val bab67Stage2Part2Exercises = listOf(
    Exercise(
        id = "u67_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "共同",
        targetPinyin = "gòngtóng",
        targetTranslation = "bersama / umum",
        correctAnswer = "bersama / umum",
        audioToSpeak = "共同",
        pictureOptions = listOf(
            PictureOption("u67_s2_p2_opt1_1", "bersama / umum", "", R.drawable.art_two_friends, true),
            PictureOption("u67_s2_p2_opt1_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u67_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u67_s2_p2_opt1_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u67_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keberhasilan proyek ini adalah hasil kerja keras bersama seluruh tim.",
        targetHanzi = "项目 成功 是 整个 团队 共同 努力 的 结果",
        targetPinyin = "Xiàngmù chénggōng shì zhěnggè tuánduì gòngtóng nǔlì de jiéguǒ",
        wordChips = listOf("项目:Xiàngmù", "成功:chénggōng", "是:shì", "整个:zhěnggè", "团队:tuánduì", "共同:gòngtóng", "努力:nǔlì", "的:de", "结果:jiéguǒ"),
        correctAnswer = "项目,成功,是,整个,团队,共同,努力,的,结果",
        audioToSpeak = "项目成功是整个团队共同努力的结果。"
    ),

    Exercise(
        id = "u67_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s2_p2_m3_1", "共同", "gòngtóng", "bersama / umum"),
            MatchPairItem("u67_s2_p2_m3_2", "计划", "jìhuà", "rencana / merencanakan"),
            MatchPairItem("u67_s2_p2_m3_3", "团队", "tuánduì", "tim kerja"),
            MatchPairItem("u67_s2_p2_m3_4", "完成", "wánchéng", "menyelesaikan")
        )
    ),

    Exercise(
        id = "u67_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersama / umum",
        sentenceWithBlank = "共同 (________)",
        targetHanzi = "共同",
        targetPinyin = "gòngtóng",
        correctAnswer = "gongtong",
        keyboardKeys = listOf("g", "o", "n", "t", "a", "e", "i", "u", "b", "d", "h", "j"),
        audioToSpeak = "共同"
    ),

    Exercise(
        id = "u67_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami berencana menyelesaikan rancangan proyek ini sebelum hari Jumat.",
        targetHanzi = "我们 计划 在 周五 之前 完成 项目 方案",
        targetPinyin = "Wǒmen jìhuà zài zhōuwǔ zhīqián wánchéng xiàngmù fāng'àn",
        wordChips = listOf("我们:Wǒmen", "计划:jìhuà", "在:zài", "周五:zhōuwǔ", "之前:zhīqián", "完成:wánchéng", "项目:xiàngmù", "方案:fāng'àn"),
        correctAnswer = "我们,计划,在,周五,之前,完成,项目,方案",
        illustrationRes = 0,
        audioToSpeak = "我们计划在周五之前完成项目方案。"
    ),

    Exercise(
        id = "u67_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "按照 原定 计划 ， 汇报 会议 上午 九点 开始 。",
        targetPinyin = "Ànzhào yuándìng jìhuà , huìbào huìyì shàngwǔ jiǔdiǎn kāishǐ .",
        targetTranslation = "Sesuai rencana semula, rapat evaluasi dimulai pukul sembilan pagi.",
        correctAnswer = "Ànzhào yuándìng jìhuà , huìbào huìyì shàngwǔ jiǔdiǎn kāishǐ .\n按照 原定 计划 ， 汇报 会议 上午 九点 开始 。",
        options = listOf(
            "Ànzhào yuándìng jìhuà , huìbào huìyì shàngwǔ jiǔdiǎn kāishǐ .\n按照 原定 计划 ， 汇报 会议 上午 九点 开始 。",
            "Ànzhào tiānqì yùbào , míngtiān xiàwǔ wàimiàn kěnéng xiàxuě .\n按照 天气 预报 ， 明天 下午 外面 可能 下雪 。",
            "Ànzhào xuéxiào guīdìng , jièyuè túshū bìxū xiédài zhèngjiàn .\n按照 学校 规定 ， 借阅 图书 必须 携带 证件 。"
        ),
        audioToSpeak = "按照原定计划，汇报会议上午九点开始。"
    ),

    Exercise(
        id = "u67_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "计划",
        targetPinyin = "jìhuà",
        targetTranslation = "rencana",
        correctAnswer = "rencana",
        audioToSpeak = "计划",
        pictureOptions = listOf(
            PictureOption("u67_s2_p2_opt7_1", "rencana", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u67_s2_p2_opt7_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u67_s2_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u67_s2_p2_opt7_4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),

    Exercise(
        id = "u67_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rencana / merencanakan",
        sentenceWithBlank = "计划 (________)",
        targetHanzi = "计划",
        targetPinyin = "jìhuà",
        correctAnswer = "jihua",
        keyboardKeys = listOf("j", "i", "h", "u", "a", "e", "o", "b", "d", "g", "l", "m"),
        audioToSpeak = "计划"
    ),

    Exercise(
        id = "u67_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melindungi lingkungan hijau adalah tanggung jawab bersama kita semua.",
        targetHanzi = "保护 绿色 环境 是 我们 大家 共同 的 责任",
        targetPinyin = "Bǎohù lǜsè huánjìng shì wǒmen dàjiā gòngtóng de zérèn",
        wordChips = listOf("保护:Bǎohù", "绿色:lǜsè", "环境:huánjìng", "是:shì", "我们:wǒmen", "大家:dàjiā", "共同:gòngtóng", "的:de", "责任:zérèn"),
        correctAnswer = "保护,绿色,环境,是,我们,大家,共同,的,责任",
        audioToSpeak = "保护绿色环境是我们大家共同的责任。"
    ),

    Exercise(
        id = "u67_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s2_p2_m10_1", "打印机", "dǎyìnjī", "printer"),
            MatchPairItem("u67_s2_p2_m10_2", "复印", "fùyìn", "memfotokopi"),
            MatchPairItem("u67_s2_p2_m10_3", "共同", "gòngtóng", "bersama"),
            MatchPairItem("u67_s2_p2_m10_4", "计划", "jìhuà", "rencana")
        )
    )
)
