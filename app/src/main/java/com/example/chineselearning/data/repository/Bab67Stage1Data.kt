package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 67: Tugas Kantor, Rapat & Kolaborasi Tim - STAGE 1
// =========================================================================

val bab67Stage1Part1Exercises = listOf(
    Exercise(
        id = "u67_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安排",
        targetPinyin = "ānpái",
        targetTranslation = "mengatur / menyusun",
        correctAnswer = "mengatur / menyusun",
        audioToSpeak = "安排",
        pictureOptions = listOf(
            PictureOption("u67_s1_p1_opt1_1", "mengatur / menyusun", "", R.drawable.art_calendar_clock, true),
            PictureOption("u67_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u67_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u67_s1_p1_opt1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u67_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Manajer sudah mengatur agenda rapat minggu ini dengan rapi.",
        targetHanzi = "经理 已经 安排 好 了 本周 的 会议 日程",
        targetPinyin = "Jīnglǐ yǐjīng ānpái hǎo le běnzhōu de huìyì rìchéng",
        wordChips = listOf("经理:Jīnglǐ", "已经:yǐjīng", "安排:ānpái", "好:hǎo", "了:le", "本周:běnzhōu", "的:de", "会议:huìyì", "日程:rìchéng"),
        correctAnswer = "经理,已经,安排,好,了,本周,的,会议,日程",
        audioToSpeak = "经理已经安排好了本周的会议日程。"
    ),

    Exercise(
        id = "u67_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s1_p1_m3_1", "安排", "ānpái", "mengatur / menyusun"),
            MatchPairItem("u67_s1_p1_m3_2", "表", "biǎo", "arloji / formulir"),
            MatchPairItem("u67_s1_p1_m3_3", "会议", "huìyì", "rapat"),
            MatchPairItem("u67_s1_p1_m3_4", "日程", "rìchéng", "agenda harian")
        )
    ),

    Exercise(
        id = "u67_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengatur / menyusun",
        sentenceWithBlank = "安排 (________)",
        targetHanzi = "安排",
        targetPinyin = "ānpái",
        correctAnswer = "anpai",
        keyboardKeys = listOf("a", "n", "p", "i", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "安排"
    ),

    Exercise(
        id = "u67_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jam tangan di pergelangannya ini sangat akurat dan elegan.",
        targetHanzi = "他 手腕 上 戴 的 这块 表 非常 准确",
        targetPinyin = "Tā shǒuwàn shang dài de zhèkuài biǎo fēicháng zhǔnquè",
        wordChips = listOf("他:Tā", "手腕:shǒuwàn", "上:shang", "戴:dài", "的:de", "这块:zhèkuài", "表:biǎo", "非常:fēicháng", "准确:zhǔnquè"),
        correctAnswer = "他,手腕,上,戴,的,这块,表,非常,准确",
        illustrationRes = 0,
        audioToSpeak = "他手腕上戴的这块表非常准确。"
    ),

    Exercise(
        id = "u67_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 大家 合理 安排 学习 和 休息 的 时间 。",
        targetPinyin = "Qǐng dàjiā hélǐ ānpái xuéxí hé xiūxi de shíjiān .",
        targetTranslation = "Silakan atur waktu istirahat dan jadwal belajar dengan baik.",
        correctAnswer = "Qǐng dàjiā hélǐ ānpái xuéxí hé xiūxi de shíjiān .\n请 大家 合理 安排 学习 和 休息 的 时间 。",
        options = listOf(
            "Qǐng dàjiā hélǐ ānpái xuéxí hé xiūxi de shíjiān .\n请 大家 合理 安排 学习 和 休息 的 时间 。",
            "Qǐng dàjiā tíqián zhǔnbèi wǔcān hé shuǐguǒ de fèiyòng .\n请 大家 提前 准备 午餐 和 水果 的 费用 。",
            "Qǐng dàjiā zǐxì jiǎnchá shūbāo hé zhuōmiàn de wùpǐn .\n请 大家 仔细 检查 书包 和 桌面 的 物品 。"
        ),
        audioToSpeak = "请大家合理安排学习和休息的时间。"
    ),

    Exercise(
        id = "u67_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表",
        targetPinyin = "biǎo",
        targetTranslation = "arloji / jam tangan",
        correctAnswer = "arloji / jam tangan",
        audioToSpeak = "表",
        pictureOptions = listOf(
            PictureOption("u67_s1_p1_opt7_1", "arloji / jam tangan", "", R.drawable.art_acc_wristwatch, true),
            PictureOption("u67_s1_p1_opt7_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u67_s1_p1_opt7_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u67_s1_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u67_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "arloji / formulir",
        sentenceWithBlank = "表 (________)",
        targetHanzi = "表",
        targetPinyin = "biǎo",
        correctAnswer = "biao",
        keyboardKeys = listOf("b", "i", "a", "o", "e", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "表"
    ),

    Exercise(
        id = "u67_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong isi daftar pendaftaran kegiatan kantor di meja resepsionis.",
        targetHanzi = "请 在 前台 填写 这张 活动 报名 表",
        targetPinyin = "Qǐng zài qiántái tiánxiě zhèzhāng huódòng bàomíng biǎo",
        wordChips = listOf("请:Qǐng", "在:zài", "前台:qiántái", "填写:tiánxiě", "这张:zhèzhāng", "活动:huódòng", "报名:bàomíng", "表:biǎo"),
        correctAnswer = "请,在,前台,填写,这张,活动,报名,表",
        audioToSpeak = "请在前台填写这张活动报名表。"
    ),

    Exercise(
        id = "u67_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s1_p1_m10_1", "安排", "ānpái", "mengatur"),
            MatchPairItem("u67_s1_p1_m10_2", "表", "biǎo", "arloji / formulir"),
            MatchPairItem("u67_s1_p1_m10_3", "合理", "hélǐ", "proporsional / wajar"),
            MatchPairItem("u67_s1_p1_m10_4", "前台", "qiántái", "meja resepsionis")
        )
    )
)

val bab67Stage1Part2Exercises = listOf(
    Exercise(
        id = "u67_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表格",
        targetPinyin = "biǎogé",
        targetTranslation = "formulir / tabel",
        correctAnswer = "formulir / tabel",
        audioToSpeak = "表格",
        pictureOptions = listOf(
            PictureOption("u67_s1_p2_opt1_1", "formulir / tabel", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u67_s1_p2_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u67_s1_p2_opt1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u67_s1_p2_opt1_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u67_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap kirimkan formulir data karyawan ini sebelum sore nanti.",
        targetHanzi = "请 在 下午 之前 提交 这份 员工 表格",
        targetPinyin = "Qǐng zài xiàwǔ zhīqián tíjiāo zhèfèn yuángōng biǎogé",
        wordChips = listOf("请:Qǐng", "在:zài", "下午:xiàwǔ", "之前:zhīqián", "提交:tíjiāo", "这份:zhèfèn", "员工:yuángōng", "表格:biǎogé"),
        correctAnswer = "请,在,下午,之前,提交,这份,员工,表格",
        audioToSpeak = "请在下午之前提交这份员工表格。"
    ),

    Exercise(
        id = "u67_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s1_p2_m3_1", "表格", "biǎogé", "formulir / tabel"),
            MatchPairItem("u67_s1_p2_m3_2", "打印", "dǎyìn", "mencetak"),
            MatchPairItem("u67_s1_p2_m3_3", "提交", "tíjiāo", "menyerahkan"),
            MatchPairItem("u67_s1_p2_m3_4", "材料", "cáiliào", "materi / berkas")
        )
    ),

    Exercise(
        id = "u67_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "formulir / tabel",
        sentenceWithBlank = "表格 (________)",
        targetHanzi = "表格",
        targetPinyin = "biǎogé",
        correctAnswer = "biaoge",
        keyboardKeys = listOf("b", "i", "a", "o", "g", "e", "u", "d", "h", "j", "l", "m"),
        audioToSpeak = "表格"
    ),

    Exercise(
        id = "u67_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong bantu saya mencetak sepuluh salinan bahan rapat ini.",
        targetHanzi = "麻烦 你 帮 我 打印 十份 会议 材料",
        targetPinyin = "Máfan nǐ bāng wǒ dǎyìn shífèn huìyì cáiliào",
        wordChips = listOf("麻烦:Máfan", "你:nǐ", "帮:bāng", "我:wǒ", "打印:dǎyìn", "十份:shífèn", "会议:huìyì", "材料:cáiliào"),
        correctAnswer = "麻烦,你,帮,我,打印,十份,会议,材料",
        illustrationRes = 0,
        audioToSpeak = "麻烦你帮我打印十份会议材料。"
    ),

    Exercise(
        id = "u67_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "需要 签字 的 合同 文件 已经 打印 好 了 。",
        targetPinyin = "Xūyào qiānzì de hétong wénjiàn yǐjīng dǎyìn hǎo le .",
        targetTranslation = "Dokumen kontrak yang perlu ditandatangani sudah selesai dicetak.",
        correctAnswer = "Xūyào qiānzì de hétong wénjiàn yǐjīng dǎyìn hǎo le .\n需要 签字 的 合同 文件 已经 打印 好 了 。",
        options = listOf(
            "Xūyào qiānzì de hétong wénjiàn yǐjīng dǎyìn hǎo le .\n需要 签字 的 合同 文件 已经 打印 好 了 。",
            "Zhǔnbèi chūchāi de xíngli xiāngzi yǐjīng shōushi hǎo le .\n准备 出差 的 行李 箱子 已经 收拾 好 了 。",
            "Jīntiān jùcān de měiwèi càipǐn yǐjīng zhǔnbèi hǎo le .\n今天 聚餐 的 美味 菜品 已经 准备 好 了 。"
        ),
        audioToSpeak = "需要签字的合同文件已经打印好了。"
    ),

    Exercise(
        id = "u67_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打印",
        targetPinyin = "dǎyìn",
        targetTranslation = "mencetak",
        correctAnswer = "mencetak",
        audioToSpeak = "打印",
        pictureOptions = listOf(
            PictureOption("u67_s1_p2_opt7_1", "mencetak", "", R.drawable.art_work_office, true),
            PictureOption("u67_s1_p2_opt7_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u67_s1_p2_opt7_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u67_s1_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u67_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencetak",
        sentenceWithBlank = "打印 (________)",
        targetHanzi = "打印",
        targetPinyin = "dǎyìn",
        correctAnswer = "dayin",
        keyboardKeys = listOf("d", "a", "y", "i", "n", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "打印"
    ),

    Exercise(
        id = "u67_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Data penjualan bulan ini tersusun sangat jelas di tabel.",
        targetHanzi = "本月 的 销售 数据 在 表格 里 十分 清楚",
        targetPinyin = "Běnyuè de xiāoshòu shùjù zài biǎogé li shífēn qīngchu",
        wordChips = listOf("本月:Běnyuè", "的:de", "销售:xiāoshòu", "数据:shùjù", "在:zài", "表格:biǎogé", "里:li", "十分:shífēn", "清楚:qīngchu"),
        correctAnswer = "本月,的,销售,数据,在,表格,里,十分,清楚",
        audioToSpeak = "本月的销售数据在表格里十分清楚。"
    ),

    Exercise(
        id = "u67_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u67_s1_p2_m10_1", "安排", "ānpái", "mengatur"),
            MatchPairItem("u67_s1_p2_m10_2", "表", "biǎo", "arloji / formulir"),
            MatchPairItem("u67_s1_p2_m10_3", "表格", "biǎogé", "formulir / tabel"),
            MatchPairItem("u67_s1_p2_m10_4", "打印", "dǎyìn", "mencetak")
        )
    )
)
