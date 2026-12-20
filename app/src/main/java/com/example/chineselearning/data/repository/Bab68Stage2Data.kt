package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 68: Manajemen, Tanggung Jawab & Kepemimpinan - STAGE 2
// =========================================================================

val bab68Stage2Part1Exercises = listOf(
    Exercise(
        id = "u68_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从此",
        targetPinyin = "cóngcǐ",
        targetTranslation = "sejak saat itu",
        correctAnswer = "sejak saat itu",
        audioToSpeak = "从此",
        pictureOptions = listOf(
            PictureOption("u68_s2_p1_opt1_1", "sejak saat itu", "", R.drawable.art_calendar_clock, true),
            PictureOption("u68_s2_p1_opt1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u68_s2_p1_opt1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u68_s2_p1_opt1_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u68_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sejak saat itu dia selalu mengecek jadwal sebelum berangkat.",
        targetHanzi = "从此 以后 他 出门 前 总是 先 看 时间表",
        targetPinyin = "Cóngcǐ yǐhòu tā chūmén qián zǒngshì xiān kàn shíjiānbiǎo",
        wordChips = listOf("从此:Cóngcǐ", "以后:yǐhòu", "他:tā", "出门:chūmén", "前:qián", "总是:zǒngshì", "先:xiān", "看:kàn", "时间表:shíjiānbiǎo"),
        correctAnswer = "从此,以后,他,出门,前,总是,先,看,时间表",
        audioToSpeak = "从此以后他出门前总是先看时间表。"
    ),

    Exercise(
        id = "u68_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s2_p1_m3_1", "从此", "cóngcǐ", "sejak saat itu"),
            MatchPairItem("u68_s2_p1_m3_2", "单位", "dānwèi", "instansi / satuan"),
            MatchPairItem("u68_s2_p1_m3_3", "工作", "gōngzuò", "pekerjaan"),
            MatchPairItem("u68_s2_p1_m3_4", "规律", "guīlǜ", "teratur")
        )
    ),

    Exercise(
        id = "u68_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sejak saat itu",
        sentenceWithBlank = "从此 (________)",
        targetHanzi = "从此",
        targetPinyin = "cóngcǐ",
        correctAnswer = "congci",
        keyboardKeys = listOf("c", "o", "n", "g", "i", "a", "e", "u", "b", "d", "h", "j"),
        audioToSpeak = "从此"
    ),

    Exercise(
        id = "u68_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Instansi tempat kakak bekerja menyelenggarakan pelatihan setiap tahun.",
        targetHanzi = "哥哥 工作 的 单位 每年 都 组织 培训",
        targetPinyin = "Gēge gōngzuò de dānwèi měinián dōu zǔzhī péixùn",
        wordChips = listOf("哥哥:Gēge", "工作:gōngzuò", "的:de", "单位:dānwèi", "每年:měinián", "都:dōu", "组织:zǔzhī", "培训:péixùn"),
        correctAnswer = "哥哥,工作,的,单位,每年,都,组织,培训",
        illustrationRes = 0,
        audioToSpeak = "哥哥工作的单位每年都组织培训。"
    ),

    Exercise(
        id = "u68_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 在 表格 上 填写 您 的 工作 单位 。",
        targetPinyin = "Qǐng zài biǎogé shang tiánxiě nín de gōngzuò dānwèi .",
        targetTranslation = "Silakan tulis nama instansi kerja pada kolom formulir ini.",
        correctAnswer = "Qǐng zài biǎogé shang tiánxiě nín de gōngzuò dānwèi .\n请 在 表格 上 填写 您 的 工作 单位 。",
        options = listOf(
            "Qǐng zài biǎogé shang tiánxiě nín de gōngzuò dānwèi .\n请 在 表格 上 填写 您 的 工作 单位 。",
            "Qǐng zài cāochǎng shang jíhé cānjiā jīntiān yùndònghuì .\n请 在 操场 上 集合 参加 今天 运动会 。",
            "Qǐng zài cāntīng li pǐncháng zhèlǐ tèsè kǎoyā .\n请 在 餐厅 里 品尝 这里 特色 烤鸭 。"
        ),
        audioToSpeak = "请在表格上填写您的工作单位。"
    ),

    Exercise(
        id = "u68_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "单位",
        targetPinyin = "dānwèi",
        targetTranslation = "instansi / satuan",
        correctAnswer = "instansi / satuan",
        audioToSpeak = "单位",
        pictureOptions = listOf(
            PictureOption("u68_s2_p1_opt7_1", "instansi / satuan", "", R.drawable.art_edu_school, true),
            PictureOption("u68_s2_p1_opt7_2", "pusat belanja", "", R.drawable.art_shop_mall, false),
            PictureOption("u68_s2_p1_opt7_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u68_s2_p1_opt7_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u68_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "instansi / satuan",
        sentenceWithBlank = "单位 (________)",
        targetHanzi = "单位",
        targetPinyin = "dānwèi",
        correctAnswer = "danwei",
        keyboardKeys = listOf("d", "a", "n", "w", "e", "i", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "单位"
    ),

    Exercise(
        id = "u68_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sejak saat itu kedua perusahaan menjalin kemitraan jangka panjang.",
        targetHanzi = "从此 两家 公司 建立 了 长期 合作 关系",
        targetPinyin = "Cóngcǐ liǎngjiā gōngsī jiànlì le chángqī hézuò guānxi",
        wordChips = listOf("从此:Cóngcǐ", "两家:liǎngjiā", "公司:gōngsī", "建立:jiànlì", "了:le", "长期:chángqī", "合作:hézuò", "关系:guānxi"),
        correctAnswer = "从此,两家,公司,建立,了,长期,合作,关系",
        audioToSpeak = "从此两家公司建立了长期合作关系。"
    ),

    Exercise(
        id = "u68_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s2_p1_m10_1", "从此", "cóngcǐ", "sejak saat itu"),
            MatchPairItem("u68_s2_p1_m10_2", "单位", "dānwèi", "instansi / satuan"),
            MatchPairItem("u68_s2_p1_m10_3", "建立", "jiànlì", "membangun / menjalin"),
            MatchPairItem("u68_s2_p1_m10_4", "长期", "chángqī", "jangka panjang")
        )
    )
)

val bab68Stage2Part2Exercises = listOf(
    Exercise(
        id = "u68_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "定",
        targetPinyin = "dìng",
        targetTranslation = "menetapkan / memesan",
        correctAnswer = "menetapkan / memesan",
        audioToSpeak = "定",
        pictureOptions = listOf(
            PictureOption("u68_s2_p2_opt1_1", "menetapkan / memesan", "", R.drawable.art_cal_today, true),
            PictureOption("u68_s2_p2_opt1_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u68_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u68_s2_p2_opt1_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u68_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu rapat sudah kita tetapkan pada pukul sepuluh besok.",
        targetHanzi = "开会 的 时间 我们 已经 定 在 明天 十点",
        targetPinyin = "Kāihuì de shíjiān wǒmen yǐjīng dìng zài míngtiān shídiǎn",
        wordChips = listOf("开会:Kāihuì", "的:de", "时间:shíjiān", "我们:wǒmen", "已经:yǐjīng", "定:dìng", "在:zài", "明天:míngtiān", "十点:shídiǎn"),
        correctAnswer = "开会,的,时间,我们,已经,定,在,明天,十点",
        audioToSpeak = "开会的时间我们已经定在明天十点。"
    ),

    Exercise(
        id = "u68_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s2_p2_m3_1", "定", "dìng", "menetapkan / memesan"),
            MatchPairItem("u68_s2_p2_m3_2", "队长", "duìzhǎng", "ketua tim / kapten"),
            MatchPairItem("u68_s2_p2_m3_3", "机票", "jīpiào", "tiket pesawat"),
            MatchPairItem("u68_s2_p2_m3_4", "带领", "dàilǐng", "memimpin")
        )
    ),

    Exercise(
        id = "u68_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menetapkan / memesan",
        sentenceWithBlank = "定 (________)",
        targetHanzi = "定",
        targetPinyin = "dìng",
        correctAnswer = "ding",
        keyboardKeys = listOf("d", "i", "n", "g", "a", "e", "o", "u", "b", "h", "j", "l"),
        audioToSpeak = "定"
    ),

    Exercise(
        id = "u68_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ketua tim memimpin semua anggota menyelesaikan tugas dengan gemilang.",
        targetHanzi = "队长 带领 全队 成员 圆满 完成 了 任务",
        targetPinyin = "Duìzhǎng dàilǐng quánduì chéngyuán yuánmǎn wánchéng le rènwu",
        wordChips = listOf("队长:Duìzhǎng", "带领:dàilǐng", "全队:quánduì", "成员:chéngyuán", "圆满:yuánmǎn", "完成:wánchéng", "了:le", "任务:rènwu"),
        correctAnswer = "队长,带领,全队,成员,圆满,完成,了,任务",
        illustrationRes = 0,
        audioToSpeak = "队长带领全队成员圆满完成了任务。"
    ),

    Exercise(
        id = "u68_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 的 队长 不仅 能力 强 ， 而且 很 关心 大家 。",
        targetPinyin = "Wǒmen de duìzhǎng bùjǐn nénglì qiáng , érqiě hěn guānxīn dàjiā .",
        targetTranslation = "Ketua tim kami bukan hanya cakap melainkan juga sangat peduli.",
        correctAnswer = "Wǒmen de duìzhǎng bùjǐn nénglì qiáng , érqiě hěn guānxīn dàjiā .\n我们 的 队长 不仅 能力 强 ， 而且 很 关心 大家 。",
        options = listOf(
            "Wǒmen de duìzhǎng bùjǐn nénglì qiáng , érqiě hěn guānxīn dàjiā .\n我们 的 队长 不仅 能力 强 ， 而且 很 关心 大家 。",
            "Wǒmen de kètīng bùjǐn miànjī dà , érqiě hěn míngliàng zhěngjié .\n我们 的 客厅 不仅 面积 大 ， 而且 很 明亮 整洁 。",
            "Wǒmen de shítáng bùjǐn càipǐn duō , érqiě hěn piányi shíhuì .\n我们 的 食堂 不仅 菜品 多 ， 而且 很 便宜 实惠 。"
        ),
        audioToSpeak = "我们的队长不仅能力强，而且很关心大家。"
    ),

    Exercise(
        id = "u68_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "队长",
        targetPinyin = "duìzhǎng",
        targetTranslation = "ketua tim / kapten",
        correctAnswer = "ketua tim / kapten",
        audioToSpeak = "队长",
        pictureOptions = listOf(
            PictureOption("u68_s2_p2_opt7_1", "ketua tim / kapten", "", R.drawable.art_work_gentleman, true),
            PictureOption("u68_s2_p2_opt7_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u68_s2_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u68_s2_p2_opt7_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u68_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ketua tim / kapten",
        sentenceWithBlank = "队长 (________)",
        targetHanzi = "队长",
        targetPinyin = "duìzhǎng",
        correctAnswer = "duizhang",
        keyboardKeys = listOf("d", "u", "i", "z", "h", "a", "n", "g", "e", "o", "b", "j"),
        audioToSpeak = "队长"
    ),

    Exercise(
        id = "u68_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekretaris sudah memesan kamar hotel untuk tamu dinas.",
        targetHanzi = "秘书 已经 为 出差 客人 定 好 了 酒店",
        targetPinyin = "Mìshū yǐjīng wèi chūchāi kèrén dìng hǎo le jiǔdiàn",
        wordChips = listOf("秘书:Mìshū", "已经:yǐjīng", "为:wèi", "出差:chūchāi", "客人:kèrén", "定:dìng", "好:hǎo", "了:le", "酒店:jiǔdiàn"),
        correctAnswer = "秘书,已经,为,出差,客人,定,好,了,酒店",
        audioToSpeak = "秘书已经为出差客人定好了酒店。"
    ),

    Exercise(
        id = "u68_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s2_p2_m10_1", "从此", "cóngcǐ", "sejak saat itu"),
            MatchPairItem("u68_s2_p2_m10_2", "单位", "dānwèi", "instansi / satuan"),
            MatchPairItem("u68_s2_p2_m10_3", "定", "dìng", "menetapkan / memesan"),
            MatchPairItem("u68_s2_p2_m10_4", "队长", "duìzhǎng", "ketua tim / kapten")
        )
    )
)
