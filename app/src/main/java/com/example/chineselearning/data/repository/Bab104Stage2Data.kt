package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab104Stage2Part1Exercises = listOf(
    Exercise(
        id = "u104_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仅",
        targetPinyin = "jǐn",
        targetTranslation = "hanya / semata-mata",
        correctAnswer = "hanya / semata-mata",
        audioToSpeak = "仅",
        pictureOptions = listOf(
            PictureOption("u104_s2_p1_opt1_1", "hanya / semata-mata", "", R.drawable.art_person_single, true),
            PictureOption("u104_s2_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u104_s2_p1_opt1_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u104_s2_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u104_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Informasi dalam brosur ini hanya berfungsi sebagai referensi, harap rujuk pengumuman resmi.",
        targetHanzi = "本 册子 内容 仅 供 参考 ， 具体 以 公告 为准 。",
        targetPinyin = "Běn cèzi nèiróng jǐn gōng cānkǎo , jùtǐ yǐ gōnggào wéizhǔn .",
        wordChips = listOf("本:Běn", "册子:cèzi", "内容:nèiróng", "仅:jǐn", "供:gōng", "参考:cānkǎo", "，:,", "具体:jùtǐ", "以:yǐ", "公告:gōnggào", "为准:wéizhǔn", "。:."),
        correctAnswer = "本,册子,内容,仅,供,参考,，,具体,以,公告,为准,。",
        audioToSpeak = "本册子内容仅供参考，具体以公告为准。"
    ),

    Exercise(
        id = "u104_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s2_p1_m3_1", "仅", "jǐn", "hanya (formal)"),
            MatchPairItem("u104_s2_p1_m3_2", "仅仅", "jǐnjǐn", "sekadar / cuma"),
            MatchPairItem("u104_s2_p1_m3_3", "公告", "gōnggào", "pengumuman resmi"),
            MatchPairItem("u104_s2_p1_m3_4", "起步", "qǐbù", "langkah awal")
        )
    ),

    Exercise(
        id = "u104_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hanya / semata-mata",
        sentenceWithBlank = "仅 (________)",
        targetHanzi = "仅",
        targetPinyin = "jǐn",
        correctAnswer = "jin",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "g", "b", "d", "h", "s"),
        audioToSpeak = "仅"
    ),

    Exercise(
        id = "u104_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menuntaskan tahap ini hanyalah langkah awal, kita masih punya banyak target besar.",
        targetHanzi = "取得 这 点 成绩 仅仅 是 开始 ， 不能 骄傲 。",
        targetPinyin = "Qǔdé zhè diǎn chéngjì jǐnjǐn shì kāishǐ , bùnéng jiāoào .",
        wordChips = listOf("取得:Qǔdé", "这:zhè", "点:diǎn", "成绩:chéngjì", "仅仅:jǐnjǐn", "是:shì", "开始:kāishǐ", "，:,", "不能:bùnéng", "骄傲:jiāoào", "。:."),
        correctAnswer = "取得,这,点,成绩,仅仅,是,开始,，,不能,骄傲,。",
        illustrationRes = 0,
        audioToSpeak = "取得这点成绩仅仅是开始，不能骄傲。"
    ),

    Exercise(
        id = "u104_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 仅 用 三 分钟 就 理清 了 复杂 的 逻辑 脉络 。",
        targetPinyin = "Tā jǐn yòng sān fēnzhōng jiù lǐqīng le fùzá de luójí màiluò .",
        targetTranslation = "Dia hanya butuh tiga menit untuk mengurai alur logika yang rumit itu.",
        correctAnswer = "Tā jǐn yòng sān fēnzhōng jiù lǐqīng le fùzá de luójí màiluò .\n他 仅 用 三 分钟 就 理清 了 复杂 的 逻辑 脉络 。",
        options = listOf(
            "Tā jǐn yòng sān fēnzhōng jiù lǐqīng le fùzá de luójí màiluò .\n他 仅 用 三 分钟 就 理清 了 复杂 的 逻辑 脉络 。",
            "Míngtiān zǎoshang wǒmen yào qù jīchǎng jiē péngyou .\n明天 早上 我们 要 去 机场 接 朋友 。",
            "Zhè jiā fànguǎn de miàntiáo wèidào fēicháng bùcuò .\n这 家 饭馆 的 面条 味道 非常 不错 。"
        ),
        audioToSpeak = "他仅用三分钟就理清了复杂的逻辑脉络。"
    ),

    Exercise(
        id = "u104_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仅仅",
        targetPinyin = "jǐnjǐn",
        targetTranslation = "semata-mata / hanya",
        correctAnswer = "semata-mata / hanya",
        audioToSpeak = "仅仅",
        pictureOptions = listOf(
            PictureOption("u104_s2_p1_opt7_1", "semata-mata / hanya", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u104_s2_p1_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u104_s2_p1_opt7_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u104_s2_p1_opt7_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u104_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semata-mata / hanya",
        sentenceWithBlank = "仅仅 (________)",
        targetHanzi = "仅仅",
        targetPinyin = "jǐnjǐn",
        correctAnswer = "jinjin",
        keyboardKeys = listOf("j", "i", "n", "a", "e", "o", "u", "g", "b", "d", "h", "s"),
        audioToSpeak = "仅仅"
    ),

    Exercise(
        id = "u104_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pekerjaan ini bukan semata-mata soal kecepatan, melainkan juga ketelitian yang tinggi.",
        targetHanzi = "这 项 工作 并 非 仅仅 追求 速度 ， 更 看重 质量 。",
        targetPinyin = "Zhè xiàng gōngzuò bìng fēi jǐnjǐn zhuīqiú sùdù , gèng kànzhòng zhìliàng .",
        wordChips = listOf("这:Zhè", "项:xiàng", "工作:gōngzuò", "并:bìng", "非:fēi", "仅仅:jǐnjǐn", "追求:zhuīqiú", "速度:sùdù", "，:,", "更:gèng", "看重:kànzhòng", "质量:zhìliàng", "。:."),
        correctAnswer = "这,项,工作,并,非,仅仅,追求,速度,，,更,看重,质量,。",
        audioToSpeak = "这项工作并非仅仅追求速度，更看重质量。"
    ),

    Exercise(
        id = "u104_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s2_p1_m10_1", "仅", "jǐn", "cuma"),
            MatchPairItem("u104_s2_p1_m10_2", "仅仅", "jǐnjǐn", "melulu / sekadar"),
            MatchPairItem("u104_s2_p1_m10_3", "骄傲", "jiāoào", "sombong / berpuas diri"),
            MatchPairItem("u104_s2_p1_m10_4", "为准", "wéizhǔn", "menjadi acuan")
        )
    )
)

val bab104Stage2Part2Exercises = listOf(
    Exercise(
        id = "u104_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "究竟",
        targetPinyin = "jiūjìng",
        targetTranslation = "sebenarnya / tepatnya",
        correctAnswer = "sebenarnya / tepatnya",
        audioToSpeak = "究竟",
        pictureOptions = listOf(
            PictureOption("u104_s2_p2_opt1_1", "sebenarnya / tepatnya", "", R.drawable.art_log_question, true),
            PictureOption("u104_s2_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u104_s2_p2_opt1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u104_s2_p2_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u104_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebenarnya apa yang menyebabkan eksperimen kali ini gagal, mari kita selidiki tuntas.",
        targetHanzi = "这次 实验 究竟 是 什么 原因 失败 的 ， 我们 要 查明 。",
        targetPinyin = "Zhècì shíyàn jiūjìng shì shénme yuányīn shībài de , wǒmen yào chámíng .",
        wordChips = listOf("这次:Zhècì", "实验:shíyàn", "究竟:jiūjìng", "是:shì", "什么:shénme", "原因:yuányīn", "失败:shībài", "的:de", "，:,", "我们:wǒmen", "要:yào", "查明:chámíng", "。:."),
        correctAnswer = "这次,实验,究竟,是,什么,原因,失败,的,，,我们,要,查明,。",
        audioToSpeak = "这次实验究竟是什么原因失败的，我们要查明。"
    ),

    Exercise(
        id = "u104_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s2_p2_m3_1", "究竟", "jiūjìng", "sebenarnya / gerangan"),
            MatchPairItem("u104_s2_p2_m3_2", "就是", "jiùshì", "justru / bahkan jika"),
            MatchPairItem("u104_s2_p2_m3_3", "查明", "chámíng", "menyelidiki tuntas"),
            MatchPairItem("u104_s2_p2_m3_4", "真相", "zhēnxiàng", "kebenaran fakta")
        )
    ),

    Exercise(
        id = "u104_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebenarnya / tepatnya",
        sentenceWithBlank = "究竟 (________)",
        targetHanzi = "究竟",
        targetPinyin = "jiūjìng",
        correctAnswer = "jiujing",
        keyboardKeys = listOf("j", "i", "u", "n", "g", "a", "e", "o", "b", "d", "h", "s"),
        audioToSpeak = "究竟"
    ),

    Exercise(
        id = "u104_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Justru ketekunan sehari-hari itulah yang mengantarkan dia meraih prestasi gemilang.",
        targetHanzi = "正是 日复一日 的 坚持 ， 就是 他 成功 的 秘诀 。",
        targetPinyin = "Zhèngshì rìfùyírì de jiānchí , jiùshì tā chénggōng de mìjué .",
        wordChips = listOf("正是:Zhèngshì", "日复一日:rìfùyírì", "的:de", "坚持:jiānchí", "，:,", "就是:jiùshì", "他:tā", "成功:chénggōng", "的:de", "秘诀:mìjué", "。:."),
        correctAnswer = "正是,日复一日,的,坚持,，,就是,他,成功,的,秘诀,。",
        illustrationRes = 0,
        audioToSpeak = "正是日复一日的坚持，就是他成功的秘诀。"
    ),

    Exercise(
        id = "u104_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 两 种 表达 方式 究竟 有 什么 细微 差别 呢 ？",
        targetPinyin = "Zhè liǎng zhǒng biǎodá fāngshì jiūjìng yǒu shénme xìwēi chābié ne ?",
        targetTranslation = "Sebenarnya apa perbedaan halus antara kedua cara pengungkapan ini?",
        correctAnswer = "Zhè liǎng zhǒng biǎodá fāngshì jiūjìng yǒu shénme xìwēi chābié ne ?\n这 两 种 表达 方式 究竟 有 什么 细微 差别 呢 ？",
        options = listOf(
            "Zhè liǎng zhǒng biǎodá fāngshì jiūjìng yǒu shénme xìwēi chābié ne ?\n这 两 种 表达 方式 究竟 有 什么 细微 差别 呢 ？",
            "Wǒmen xīngqītiān qù yóuyǒngguǎn liànxí yóuyǒng .\n我们 星期天 去 游泳馆 练习 游泳 。",
            "Tā zài túshūguǎn jiè le liǎng běn shùxué shū .\n他 在 图书馆 借 了 两 本 数学 书 。"
        ),
        audioToSpeak = "这两种表达方式究竟有什么细微差别呢？"
    ),

    Exercise(
        id = "u104_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "就是",
        targetPinyin = "jiùshì",
        targetTranslation = "justru / bahkan jika",
        correctAnswer = "justru / bahkan jika",
        audioToSpeak = "就是",
        pictureOptions = listOf(
            PictureOption("u104_s2_p2_opt7_1", "justru / bahkan jika", "", R.drawable.art_eval_trophy, true),
            PictureOption("u104_s2_p2_opt7_2", "di atas", "", R.drawable.art_pos_up, false),
            PictureOption("u104_s2_p2_opt7_3", "di bawah", "", R.drawable.art_pos_down, false),
            PictureOption("u104_s2_p2_opt7_4", "di luar", "", R.drawable.art_pos_out, false)
        )
    ),

    Exercise(
        id = "u104_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "justru / bahkan jika",
        sentenceWithBlank = "就是 (________)",
        targetHanzi = "就是",
        targetPinyin = "jiùshì",
        correctAnswer = "jiushi",
        keyboardKeys = listOf("j", "i", "u", "s", "h", "a", "e", "o", "n", "g", "b", "d"),
        audioToSpeak = "就是"
    ),

    Exercise(
        id = "u104_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bahkan jika menghadapi badai dan rintangan, kami tetap akan menuntaskan misi ini.",
        targetHanzi = "就是 遇到 再 大 的 阻力 ， 我们 也 要 坚持 到底 。",
        targetPinyin = "Jiùshì yùdào zài dà de zǔlì , wǒmen yě yào jiānchí dàodǐ .",
        wordChips = listOf("就是:Jiùshì", "遇到:yùdào", "再:zài", "大:dà", "的:de", "阻力:zǔlì", "，:,", "我们:wǒmen", "也:yě", "要:yào", "坚持:jiānchí", "到底:dàodǐ", "。:."),
        correctAnswer = "就是,遇到,再,大,的,阻力,，,我们,也,要,坚持,到底,。",
        audioToSpeak = "就是遇到再大的阻力，我们也要坚持到底。"
    ),

    Exercise(
        id = "u104_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u104_s2_p2_m10_1", "究竟", "jiūjìng", "pada hakikatnya"),
            MatchPairItem("u104_s2_p2_m10_2", "就是", "jiùshì", "tepat itulah"),
            MatchPairItem("u104_s2_p2_m10_3", "秘诀", "mìjué", "rahasia sukses"),
            MatchPairItem("u104_s2_p2_m10_4", "差别", "chābié", "perbedaan")
        )
    )
)
