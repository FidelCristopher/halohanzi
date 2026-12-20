package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 77: Perangkat Pintar, Komputer & Data - STAGE 2
// =========================================================================

val bab77Stage2Part1Exercises = listOf(
    Exercise(
        id = "u77_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打扰",
        targetPinyin = "dǎrǎo",
        targetTranslation = "mengganggu",
        correctAnswer = "mengganggu",
        audioToSpeak = "打扰",
        pictureOptions = listOf(
            PictureOption("u77_s2_p1_opt1_1", "mengganggu", "", R.drawable.art_body_mouth, true),
            PictureOption("u77_s2_p1_opt1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u77_s2_p1_opt1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u77_s2_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u77_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat rapat berlangsung harap atur ponsel ke mode senyap agar tidak mengganggu.",
        targetHanzi = "开会 时 请 把 手机 调成 静音 免得 打扰 大家",
        targetPinyin = "Kāihuì shí qǐng bǎ shǒujī tiáochéng jìngyīn miǎnde dǎrǎo dàjiā",
        wordChips = listOf("开会:Kāihuì", "时:shí", "请:qǐng", "把:bǎ", "手机:shǒujī", "调成:tiáochéng", "静音:jìngyīn", "免得:miǎnde", "打扰:dǎrǎo", "大家:dàjiā"),
        correctAnswer = "开会,时,请,把,手机,调成,静音,免得,打扰,大家",
        audioToSpeak = "开会时请把手机调成静音，免得打扰大家。"
    ),

    Exercise(
        id = "u77_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s2_p1_m3_1", "打扰", "dǎrǎo", "mengganggu"),
            MatchPairItem("u77_s2_p1_m3_2", "地址", "dìzhǐ", "alamat"),
            MatchPairItem("u77_s2_p1_m3_3", "静音", "jìngyīn", "mode senyap"),
            MatchPairItem("u77_s2_p1_m3_4", "收货", "shōuhuò", "menerima kiriman")
        )
    ),

    Exercise(
        id = "u77_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengganggu",
        sentenceWithBlank = "打扰 (________)",
        targetHanzi = "打扰",
        targetPinyin = "dǎrǎo",
        correctAnswer = "darao",
        keyboardKeys = listOf("d", "a", "r", "o", "e", "i", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "打扰"
    ),

    Exercise(
        id = "u77_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum memesan daring harap periksa kembali alamat pengiriman Anda.",
        targetHanzi = "网购 下单 前 请 仔细 核对 收货 地址",
        targetPinyin = "Wǎnggòu xiàdān qián qǐng zǐxì héduì shōuhuò dìzhǐ",
        wordChips = listOf("网购:Wǎnggòu", "下单:xiàdān", "前:qián", "请:qǐng", "仔细:zǐxì", "核对:héduì", "收货:shōuhuò", "地址:dìzhǐ"),
        correctAnswer = "网购,下单,前,请,仔细,核对,收货,地址",
        illustrationRes = 0,
        audioToSpeak = "网购下单前请仔细核对收货地址。"
    ),

    Exercise(
        id = "u77_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不好意思 打扰 一下 ， 能 帮 我 看看 电脑 吗 ？",
        targetPinyin = "Bùhǎoyìsi dǎrǎo yíxià , néng bāng wǒ kànkan diànnǎo ma ?",
        targetTranslation = "Maaf mengganggu, bisakah kamu membantu memeriksa sambungan komputer ini?",
        correctAnswer = "Bùhǎoyìsi dǎrǎo yíxià , néng bāng wǒ kànkan diànnǎo ma ?\n不好意思 打扰 一下 ， 能 帮 我 看看 电脑 吗 ？",
        options = listOf(
            "Bùhǎoyìsi dǎrǎo yíxià , néng bāng wǒ kànkan diànnǎo ma ?\n不好意思 打扰 一下 ， 能 帮 我 看看 电脑 吗 ？",
            "Jīntiān wǎnshang tiānqì zhēnhǎo , wǒmen yìqǐ qù gōngyuán ba ?\n今天 晚上 天气 真好 ， 我们 一起 去 公园 吧 ？",
            "Zhèdào càipǐn wèidào xiānměi , nǐ yào búyào zài chángchang ma ?\n这道 菜品 味道 鲜美 ， 你 要 不要 再 尝尝 吗 ？"
        ),
        audioToSpeak = "不好意思打扰一下，能帮我看看电脑吗？"
    ),

    Exercise(
        id = "u77_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地址",
        targetPinyin = "dìzhǐ",
        targetTranslation = "alamat",
        correctAnswer = "alamat",
        audioToSpeak = "地址",
        pictureOptions = listOf(
            PictureOption("u77_s2_p1_opt7_1", "alamat", "", R.drawable.art_fam_home, true),
            PictureOption("u77_s2_p1_opt7_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u77_s2_p1_opt7_3", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u77_s2_p1_opt7_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u77_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alamat",
        sentenceWithBlank = "地址 (________)",
        targetHanzi = "地址",
        targetPinyin = "dìzhǐ",
        correctAnswer = "dizhi",
        keyboardKeys = listOf("d", "i", "z", "h", "a", "e", "o", "u", "b", "g", "j", "l"),
        audioToSpeak = "地址"
    ),

    Exercise(
        id = "u77_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sudah menyimpan alamat email barunya di buku kontak ponsel.",
        targetHanzi = "我 已经 把 她 的 新 邮箱 地址 存进 手机 了",
        targetPinyin = "Wǒ yǐjīng bǎ tā de xīn yóuxiāng dìzhǐ cúnjìn shǒujī le",
        wordChips = listOf("我:Wǒ", "已经:yǐjīng", "把:bǎ", "她:tā", "的:de", "新:xīn", "邮箱:yóuxiāng", "地址:dìzhǐ", "存进:cúnjìn", "手机:shǒujī", "了:le"),
        correctAnswer = "我,已经,把,她,的,新,邮箱,地址,存进,手机,了",
        audioToSpeak = "我已经把她的新邮箱地址存进手机了。"
    ),

    Exercise(
        id = "u77_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s2_p1_m10_1", "打扰", "dǎrǎo", "mengganggu"),
            MatchPairItem("u77_s2_p1_m10_2", "地址", "dìzhǐ", "alamat"),
            MatchPairItem("u77_s2_p1_m10_3", "核对", "héduì", "memeriksa ulang"),
            MatchPairItem("u77_s2_p1_m10_4", "邮箱", "yóuxiāng", "alamat email")
        )
    )
)

val bab77Stage2Part2Exercises = listOf(
    Exercise(
        id = "u77_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "动作",
        targetPinyin = "dòngzuò",
        targetTranslation = "gerakan / aksi",
        correctAnswer = "gerakan / aksi",
        audioToSpeak = "动作",
        pictureOptions = listOf(
            PictureOption("u77_s2_p2_opt1_1", "gerakan / aksi", "", R.drawable.art_sport_fitness, true),
            PictureOption("u77_s2_p2_opt1_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u77_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u77_s2_p2_opt1_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u77_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Robot pintar ini mampu meniru berbagai gerakan tangan manusia secara tepat.",
        targetHanzi = "这台 智能 机器人 能 准确 模仿 人类 动作",
        targetPinyin = "Zhètái zhìnéng jīqìrén néng zhǔnquè mófǎng rénlèi dòngzuò",
        wordChips = listOf("这台:Zhètái", "智能:zhìnéng", "机器人:jīqìrén", "能:néng", "准确:zhǔnquè", "模仿:mófǎng", "人类:rénlèi", "动作:dòngzuò"),
        correctAnswer = "这台,智能,机器人,能,准确,模仿,人类,动作",
        audioToSpeak = "这台智能机器人能准确模仿人类动作。"
    ),

    Exercise(
        id = "u77_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s2_p2_m3_1", "动作", "dòngzuò", "gerakan / aksi"),
            MatchPairItem("u77_s2_p2_m3_2", "鼓励", "gǔlì", "mendorong / menyemangati"),
            MatchPairItem("u77_s2_p2_m3_3", "机器人", "jīqìrén", "robot"),
            MatchPairItem("u77_s2_p2_m3_4", "创新", "chuàngxīn", "inovasi")
        )
    ),

    Exercise(
        id = "u77_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gerakan / aksi",
        sentenceWithBlank = "动作 (________)",
        targetHanzi = "动作",
        targetPinyin = "dòngzuò",
        correctAnswer = "dongzuo",
        keyboardKeys = listOf("d", "o", "n", "g", "z", "u", "a", "e", "i", "b", "h", "j"),
        audioToSpeak = "动作"
    ),

    Exercise(
        id = "u77_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan sangat mendorong karyawan belajar teknologi komputer baru.",
        targetHanzi = "公司 非常 鼓励 员工 学习 新 的 电脑 技术",
        targetPinyin = "Gōngsī fēicháng gǔlì yuángōng xuéxí xīn de diànnǎo jìshù",
        wordChips = listOf("公司:Gōngsī", "非常:fēicháng", "鼓励:gǔlì", "员工:yuángōng", "学习:xuéxí", "新:xīn", "的:de", "电脑:diànnǎo", "技术:jìshù"),
        correctAnswer = "公司,非常,鼓励,员工,学习,新,的,电脑,技术",
        illustrationRes = 0,
        audioToSpeak = "公司非常鼓励员工学习新的电脑技术。"
    ),

    Exercise(
        id = "u77_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 老师 的 鼓励 下 ， 他 勇敢 尝试 了 新 项目 。",
        targetPinyin = "Zài lǎoshī de gǔlì xià , tā yǒnggǎn chángshì le xīn xiàngmù .",
        targetTranslation = "Berkat dorongan semangat guru, dia berani mencoba proyek baru itu.",
        correctAnswer = "Zài lǎoshī de gǔlì xià , tā yǒnggǎn chángshì le xīn xiàngmù .\n在 老师 的 鼓励 下 ， 他 勇敢 尝试 了 新 项目 。",
        options = listOf(
            "Zài lǎoshī de gǔlì xià , tā yǒnggǎn chángshì le xīn xiàngmù .\n在 老师 的 鼓励 下 ， 他 勇敢 尝试 了 新 项目 。",
            "Zài chūnfēng de chuīfú xià , gōngyuán liǔshù fāyá le xīn nènyè .\n在 春风 的 吹拂 下 ， 公园 柳树 发芽 了 新 嫩叶 。",
            "Zài yángguāng de zhàoyào xià , húmiàn fànqǐ zhènzhèn jīnsè bōguāng .\n在 阳光 的 照耀 下 ， 湖面 泛起 阵阵 金色 波光 。"
        ),
        audioToSpeak = "在老师的鼓励下，他勇敢尝试了新项目。"
    ),

    Exercise(
        id = "u77_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鼓励",
        targetPinyin = "gǔlì",
        targetTranslation = "mendorong / menyemangati",
        correctAnswer = "mendorong / menyemangati",
        audioToSpeak = "鼓励",
        pictureOptions = listOf(
            PictureOption("u77_s2_p2_opt7_1", "mendorong / menyemangati", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u77_s2_p2_opt7_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u77_s2_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u77_s2_p2_opt7_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u77_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendorong / menyemangati",
        sentenceWithBlank = "鼓励 (________)",
        targetHanzi = "鼓励",
        targetPinyin = "gǔlì",
        correctAnswer = "guli",
        keyboardKeys = listOf("g", "u", "l", "i", "a", "e", "o", "b", "d", "h", "j", "m"),
        audioToSpeak = "鼓励"
    ),

    Exercise(
        id = "u77_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Gerakan mengetiknya di papan ketik sangat cepat dan terampil.",
        targetHanzi = "她 在 键盘 上 打字 的 动作 既 快 又 熟练",
        targetPinyin = "Tā zài jiànpán shang dǎzì de dòngzuò jì kuài yòu shúliàn",
        wordChips = listOf("她:Tā", "在:zài", "键盘:jiànpán", "上:shang", "打字:dǎzì", "的:de", "动作:dòngzuò", "既:jì", "快:kuài", "又:yòu", "熟练:shúliàn"),
        correctAnswer = "她,在,键盘,上,打字,的,动作,既,快,又,熟练",
        audioToSpeak = "她在键盘上打字的动作既快又熟练。"
    ),

    Exercise(
        id = "u77_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u77_s2_p2_m10_1", "打扰", "dǎrǎo", "mengganggu"),
            MatchPairItem("u77_s2_p2_m10_2", "地址", "dìzhǐ", "alamat"),
            MatchPairItem("u77_s2_p2_m10_3", "动作", "dòngzuò", "gerakan / aksi"),
            MatchPairItem("u77_s2_p2_m10_4", "鼓励", "gǔlì", "menyemangati")
        )
    )
)
