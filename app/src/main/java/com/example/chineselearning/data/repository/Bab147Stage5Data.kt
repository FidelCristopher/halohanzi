package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab147Stage5Part1Exercises = listOf(
    Exercise(
        id = "u147_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "印刷",
        targetPinyin = "yìnshuā",
        targetTranslation = "mencetak",
        correctAnswer = "mencetak",
        audioToSpeak = "印刷",
        pictureOptions = listOf(
            PictureOption("u147_s5_p1_opt1_1", "mencetak", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u147_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u147_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u147_s5_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u147_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penemuan teknik cetak Tiongkok kuno mendorong penyebaran buku secara luas.",
        targetHanzi = "古代 印刷 术 推动 了 书籍 的 传播 。",
        targetPinyin = "Gǔdài yìnshuā shù tuīdòng le shūjí de chuánbō .",
        wordChips = listOf("古代:Gǔdài", "印刷:yìnshuā", "术:shù", "推动:tuīdòng", "了:le", "书籍:shūjí", "的:de", "传播:chuánbō", "。:."),
        correctAnswer = "古代,印刷,术,推动,了,书籍,的,传播,。",
        audioToSpeak = "古代印刷术推动了书籍的传播。"
    ),

    Exercise(
        id = "u147_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s5_p1_m3_1", "印刷", "yìnshuā", "mencetak"),
            MatchPairItem("u147_s5_p1_m3_2", "有益", "yǒuyì", "bermanfaat"),
            MatchPairItem("u147_s5_p1_m3_3", "摘", "zhāi", "memetik / mengutip"),
            MatchPairItem("u147_s5_p1_m3_4", "主题", "zhǔtí", "tema utama")
        )
    ),

    Exercise(
        id = "u147_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencetak",
        sentenceWithBlank = "印刷 (________)",
        targetHanzi = "印刷",
        targetPinyin = "yìnshuā",
        correctAnswer = "yinshua",
        keyboardKeys = listOf("y", "i", "n", "s", "h", "u", "a", "o", "z", "t", "e", "g"),
        audioToSpeak = "印刷"
    ),

    Exercise(
        id = "u147_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Membaca buku sejarah dan sastra sangat bermanfaat bagi perkembangan wawasan.",
        targetHanzi = "阅读 历史 书籍 对 增长 见识 十分 有益 。",
        targetPinyin = "Yuèdú lìshǐ shūjí duì zēngzhǎng jiànshi shífēn yǒuyì .",
        wordChips = listOf("阅读:Yuèdú", "历史:lìshǐ", "书籍:shūjí", "对:duì", "增长:zēngzhǎng", "见识:jiànshi", "十分:shífēn", "有益:yǒuyì", "。:."),
        correctAnswer = "阅读,历史,书籍,对,增长,见识,十分,有益,。",
        illustrationRes = 0,
        audioToSpeak = "阅读历史书籍对增长见识十分有益。"
    ),

    Exercise(
        id = "u147_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 教材 印刷 精美 ， 图文 并茂 ， 非常 好 用 。",
        targetPinyin = "Zhè běn jiàocái yìnshuā jīngměi , túwén bìngmào , fēicháng hǎo yòng .",
        targetTranslation = "Buku ajar ini dicetak dengan indah, kaya teks dan gambar, sangat enak dipakai.",
        correctAnswer = "Zhè běn jiàocái yìnshuā jīngměi , túwén bìngmào , fēicháng hǎo yòng .\n这 本 教材 印刷 精美 ， 图文 并茂 ， 非常 好 用 。",
        options = listOf(
            "Zhè běn jiàocái yìnshuā jīngměi , túwén bìngmào , fēicháng hǎo yòng .\n这 本 教材 印刷 精美 ， 图文 并茂 ， 非常 好 用 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "这本教材印刷精美，图文并茂，非常好用。"
    ),

    Exercise(
        id = "u147_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有益",
        targetPinyin = "yǒuyì",
        targetTranslation = "bermanfaat",
        correctAnswer = "bermanfaat",
        audioToSpeak = "有益",
        pictureOptions = listOf(
            PictureOption("u147_s5_p1_opt7_1", "bermanfaat", "", R.drawable.art_med_healthy, true),
            PictureOption("u147_s5_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u147_s5_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u147_s5_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u147_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bermanfaat",
        sentenceWithBlank = "有益 (________)",
        targetHanzi = "有益",
        targetPinyin = "yǒuyì",
        correctAnswer = "youyi",
        keyboardKeys = listOf("y", "o", "u", "i", "n", "s", "h", "a", "z", "t", "e", "g"),
        audioToSpeak = "有益"
    ),

    Exercise(
        id = "u147_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjaga kebiasaan tidur teratur sangat bermanfaat bagi kesehatan tubuh dan pikiran.",
        targetHanzi = "规律 作息 对 身心 健康 非常 有益 。",
        targetPinyin = "Guīlǜ zuòxī duì shēnxīn jiànkāng fēicháng yǒuyì .",
        wordChips = listOf("规律:Guīlǜ", "作息:zuòxī", "对:duì", "身心:shēnxīn", "健康:jiànkāng", "非常:fēicháng", "有益:yǒuyì", "。:."),
        correctAnswer = "规律,作息,对,身心,健康,非常,有益,。",
        audioToSpeak = "规律作息对身心健康非常有益。"
    ),

    Exercise(
        id = "u147_s5_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "多 与 朋友 分享 读书 心得 是 一 件 非常 有益 的 事 。",
        targetPinyin = "Duō yǔ péngyou fēnxiǎng dúshū xīndé shì yí jiàn fēicháng yǒuyì de shì .",
        targetTranslation = "Sering berbagi kesan membaca dengan teman adalah hal yang sangat bermanfaat.",
        correctAnswer = "Duō yǔ péngyou fēnxiǎng dúshū xīndé shì yí jiàn fēicháng yǒuyì de shì .\n多 与 朋友 分享 读书 心得 是 一 件 非常 有益 的 事 。",
        options = listOf(
            "Duō yǔ péngyou fēnxiǎng dúshū xīndé shì yí jiàn fēicháng yǒuyì de shì .\n多 与 朋友 分享 读书 心得 是 一 件 非常 有益 的 事 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "多与朋友分享读书心得是一件非常有益的事。"
    )
)

val bab147Stage5Part2Exercises = listOf(
    Exercise(
        id = "u147_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摘",
        targetPinyin = "zhāi",
        targetTranslation = "memetik / mengutip",
        correctAnswer = "memetik / mengutip",
        audioToSpeak = "摘",
        pictureOptions = listOf(
            PictureOption("u147_s5_p2_opt1_1", "memetik / mengutip", "", R.drawable.art_nature_flower, true),
            PictureOption("u147_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u147_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u147_s5_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u147_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia mengutip beberapa paragraf paling indah dari novel klasik itu ke buku catatannya.",
        targetHanzi = "她 从 名著 里 摘 录 了 优美 段落 。",
        targetPinyin = "Tā cóng míngzhù lǐ zhāi lù le yōuměi duànluò .",
        wordChips = listOf("她:Tā", "从:cóng", "名著:míngzhù", "里:lǐ", "摘:zhāi", "录:lù", "了:le", "优美:yōuměi", "段落:duànluò", "。:."),
        correctAnswer = "她,从,名著,里,摘,录,了,优美,段落,。",
        audioToSpeak = "她从名著里摘录了优美段落。"
    ),

    Exercise(
        id = "u147_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s5_p2_m3_1", "摘", "zhāi", "memetik / mengutip"),
            MatchPairItem("u147_s5_p2_m3_2", "主题", "zhǔtí", "tema utama"),
            MatchPairItem("u147_s5_p2_m3_3", "印刷", "yìnshuā", "mencetak"),
            MatchPairItem("u147_s5_p2_m3_4", "有益", "yǒuyì", "bermanfaat")
        )
    ),

    Exercise(
        id = "u147_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memetik / mengutip",
        sentenceWithBlank = "摘 (________)",
        targetHanzi = "摘",
        targetPinyin = "zhāi",
        correctAnswer = "zhai",
        keyboardKeys = listOf("z", "h", "a", "i", "u", "t", "y", "o", "n", "s", "e", "g"),
        audioToSpeak = "摘"
    ),

    Exercise(
        id = "u147_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seluruh paragraf dalam esai ini berpusat erat pada tema persahabatan sejati.",
        targetHanzi = "整 篇 作文 紧紧 围绕 友谊 这 个 主题 。",
        targetPinyin = "Zhěng piān zuòwén jǐnjǐn wéirào yǒuyì zhè ge zhǔtí .",
        wordChips = listOf("整:Zhěng", "篇:piān", "作文:zuòwén", "紧紧:jǐnjǐn", "围绕:wéirào", "友谊:yǒuyì", "这:zhè", "个:ge", "主题:zhǔtí", "。:."),
        correctAnswer = "整,篇,作文,紧紧,围绕,友谊,这,个,主题,。",
        illustrationRes = 0,
        audioToSpeak = "整篇作文紧紧围绕友谊这个主题。"
    ),

    Exercise(
        id = "u147_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公园 告示 牌 上 写 着 ： 请 勿 随意 摘 花 。",
        targetPinyin = "Gōngyuán gàoshì pái shàng xiě zhe : qǐng wù suíyì zhāi huā .",
        targetTranslation = "Di papan pengumuman taman tertulis: Mohon jangan memetik bunga sembarangan.",
        correctAnswer = "Gōngyuán gàoshì pái shàng xiě zhe : qǐng wù suíyì zhāi huā .\n公园 告示 牌 上 写 着 ： 请 勿 随意 摘 花 。",
        options = listOf(
            "Gōngyuán gàoshì pái shàng xiě zhe : qǐng wù suíyì zhāi huā .\n公园 告示 牌 上 写 着 ： 请 勿 随意 摘 花 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "公园告示牌上写着：请勿随意摘花。"
    ),

    Exercise(
        id = "u147_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主题",
        targetPinyin = "zhǔtí",
        targetTranslation = "tema utama",
        correctAnswer = "tema utama",
        audioToSpeak = "主题",
        pictureOptions = listOf(
            PictureOption("u147_s5_p2_opt7_1", "tema utama", "", R.drawable.art_edu_classroom, true),
            PictureOption("u147_s5_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u147_s5_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u147_s5_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u147_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tema utama",
        sentenceWithBlank = "主题 (________)",
        targetHanzi = "主题",
        targetPinyin = "zhǔtí",
        correctAnswer = "zhuti",
        keyboardKeys = listOf("z", "h", "u", "t", "i", "a", "y", "o", "n", "s", "e", "g"),
        audioToSpeak = "主题"
    ),

    Exercise(
        id = "u147_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tema utama pameran buku tahun ini adalah merayakan keindahan membaca.",
        targetHanzi = "今年 书展 的 主题 是 享受 阅读 之 美 。",
        targetPinyin = "Jīnnián shūzhǎn de zhǔtí shì xiǎngshòu yuèdú zhī měi .",
        wordChips = listOf("今年:Jīnnián", "书展:shūzhǎn", "的:de", "主题:zhǔtí", "是:shì", "享受:xiǎngshòu", "阅读:yuèdú", "之:zhī", "美:měi", "。:."),
        correctAnswer = "今年,书展,的,主题,是,享受,阅读,之,美,。",
        audioToSpeak = "今年书展的主题是享受阅读之美。"
    ),

    Exercise(
        id = "u147_s5_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "明确 写作 主题 与 段落 结构 ， 文章 自然 更加 出彩 。",
        targetPinyin = "Míngquè xiězuò zhǔtí yǔ duànluò jiégòu , wénzhāng zìrán gèngjiā chūcǎi .",
        targetTranslation = "Dengan memperjelas tema tulisan dan struktur paragraf, artikel tentu menjadi lebih cemerlang.",
        correctAnswer = "Míngquè xiězuò zhǔtí yǔ duànluò jiégòu , wénzhāng zìrán gèngjiā chūcǎi .\n明确 写作 主题 与 段落 结构 ， 文章 自然 更加 出彩 。",
        options = listOf(
            "Míngquè xiězuò zhǔtí yǔ duànluò jiégòu , wénzhāng zìrán gèngjiā chūcǎi .\n明确 写作 主题 与 段落 结构 ， 文章 自然 更加 出彩 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "明确写作主题与段落结构，文章自然更加出彩。"
    )
)
