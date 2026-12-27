package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab166Stage3Part1Exercises = listOf(
    Exercise(
        id = "u166_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "广泛",
        targetPinyin = "guǎngfàn",
        targetTranslation = "luas / meluas",
        correctAnswer = "luas / meluas",
        audioToSpeak = "广泛",
        pictureOptions = listOf(
            PictureOption("u166_s3_p1_opt1_1", "luas / meluas", "", R.drawable.art_digi_internet, true),
            PictureOption("u166_s3_p1_opt1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u166_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u166_s3_p1_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u166_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "建",
        targetPinyin = "jiàn",
        targetTranslation = "membangun",
        correctAnswer = "membangun",
        audioToSpeak = "建",
        pictureOptions = listOf(
            PictureOption("u166_s3_p1_opt2_1", "membangun", "", R.drawable.art_fam_home, true),
            PictureOption("u166_s3_p1_opt2_2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u166_s3_p1_opt2_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u166_s3_p1_opt2_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u166_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s3_p1_m3_1", "广泛", "guǎngfàn", "luas / meluas"),
            MatchPairItem("u166_s3_p1_m3_2", "建", "jiàn", "membangun"),
            MatchPairItem("u166_s3_p1_m3_3", "建立", "jiànlì", "mendirikan"),
            MatchPairItem("u166_s3_p1_m3_4", "建设", "jiànshè", "membangun / konstruksi")
        )
    ),

    Exercise(
        id = "u166_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luas / meluas",
        sentenceWithBlank = "广泛 (________)",
        targetHanzi = "广泛",
        targetPinyin = "guǎngfàn",
        correctAnswer = "guangfan",
        keyboardKeys = listOf("g", "u", "a", "n", "f", "j", "i", "l", "s", "h", "e", "o"),
        audioToSpeak = "广泛"
    ),

    Exercise(
        id = "u166_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membangun",
        sentenceWithBlank = "建 (________)",
        targetHanzi = "建",
        targetPinyin = "jiàn",
        correctAnswer = "jian",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "u", "f", "l", "s", "h", "e", "o"),
        audioToSpeak = "建"
    ),

    Exercise(
        id = "u166_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 项 绿色 建筑 标准 在 全 国 引起 了 广泛 关注 。",
        targetPinyin = "Zhè xiàng lǜsè jiànzhù biāozhǔn zài quán guó yǐnqǐ le guǎngfàn guānzhù .",
        targetTranslation = "Standar bangunan hijau ini menarik perhatian luas di seluruh negeri.",
        correctAnswer = "Zhè xiàng lǜsè jiànzhù biāozhǔn zài quán guó yǐnqǐ le guǎngfàn guānzhù .\n这 项 绿色 建筑 标准 在 全 国 引起 了 广泛 关注 。",
        options = listOf(
            "Zhè xiàng lǜsè jiànzhù biāozhǔn zài quán guó yǐnqǐ le guǎngfàn guānzhù .\n这 项 绿色 建筑 标准 在 全 国 引起 了 广泛 关注 。",
            "Wǒmen jīntiān wǎnshang zài jiā chī jiǎozi .\n我们 今天 晚上 在 家 吃 饺子 。",
            "Tā měi zhōu liù dōu qù yóuyǒngguǎn yóuyǒng .\n他 每 周 六 都 去 游泳馆 游泳 。"
        ),
        audioToSpeak = "这项绿色建筑标准在全国引起了广泛关注。"
    ),

    Exercise(
        id = "u166_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "社区 附近 刚 建 好 了 一 座 现代化 体育 中心 。",
        targetPinyin = "Shèqū fùjìn gāng jiàn hǎo le yí zuò xiàndàihuà tǐyù zhōngxīn .",
        targetTranslation = "Di dekat kawasan permukiman baru saja rampung dibangun sebuah pusat olahraga modern.",
        correctAnswer = "Shèqū fùjìn gāng jiàn hǎo le yí zuò xiàndàihuà tǐyù zhōngxīn .\n社区 附近 刚 建 好 了 一 座 现代化 体育 中心 。",
        options = listOf(
            "Shèqū fùjìn gāng jiàn hǎo le yí zuò xiàndàihuà tǐyù zhōngxīn .\n社区 附近 刚 建 好 了 一 座 现代化 体育 中心 。",
            "Jīntiān wàimiàn de fēng hěn dà , duō chuān yīfu .\n今天 外面 的 风 很 大 ， 多 穿 衣服 。",
            "Wǒ zài lóuxià de shūdiàn mǎi le liǎng běn shū .\n我 在 楼下 的 书店 买 了 两 本 书 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "社区附近刚建好了一座现代化体育中心。"
    ),

    Exercise(
        id = "u166_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pelajar yang gemar membaca luas biasanya memiliki wawasan sangat kaya.",
        targetHanzi = "广泛 阅读 能够 极大 拓展 知识 视野 。",
        targetPinyin = "Guǎngfàn yuèdú nénggòu jídà tuòzhǎn zhīshi shìyě .",
        wordChips = listOf("广泛:Guǎngfàn", "阅读:yuèdú", "能够:nénggòu", "极大:jídà", "拓展:tuòzhǎn", "知识:zhīshi", "视野:shìyě", "。:."),
        correctAnswer = "广泛,阅读,能够,极大,拓展,知识,视野,。",
        illustrationRes = 0,
        audioToSpeak = "广泛阅读能够极大拓展知识视野。"
    ),

    Exercise(
        id = "u166_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teknologi tenaga surya telah digunakan secara luas di banyak bangunan publik.",
        targetHanzi = "太阳能 技术 已 在 公共 建筑 中 广泛 使用 。",
        targetPinyin = "Tàiyángnéng jìshù yǐ zài gōnggòng jiànzhù zhōng guǎngfàn shǐyòng .",
        wordChips = listOf("太阳能:Tàiyángnéng", "技术:jìshù", "已:yǐ", "在:zài", "公共:gōnggòng", "建筑:jiànzhù", "中:zhōng", "广泛:guǎngfàn", "使用:shǐyòng", "。:."),
        correctAnswer = "太阳能,技术,已,在,公共,建筑,中,广泛,使用,。",
        audioToSpeak = "太阳能技术已在公共建筑中广泛使用。"
    ),

    Exercise(
        id = "u166_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Warga desa membangun perpustakaan kecil yang hangat di tengah kampung.",
        targetHanzi = "村 里 建 了 一 座 温馨 的 图书室 。",
        targetPinyin = "Cūn lǐ jiàn le yí zuò wēnxīn de túshūshì .",
        wordChips = listOf("村:Cūn", "里:lǐ", "建:jiàn", "了:le", "一:yí", "座:zuò", "温馨:wēnxīn", "的:de", "图书室:túshūshì", "。:."),
        correctAnswer = "村,里,建,了,一,座,温馨,的,图书室,。",
        audioToSpeak = "村里建了一座温馨的图书室。"
    )
)

val bab166Stage3Part2Exercises = listOf(
    Exercise(
        id = "u166_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "建立",
        targetPinyin = "jiànlì",
        targetTranslation = "mendirikan",
        correctAnswer = "mendirikan",
        audioToSpeak = "建立",
        pictureOptions = listOf(
            PictureOption("u166_s3_p2_opt1_1", "mendirikan", "", R.drawable.art_edu_school, true),
            PictureOption("u166_s3_p2_opt1_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u166_s3_p2_opt1_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u166_s3_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u166_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "建设",
        targetPinyin = "jiànshè",
        targetTranslation = "membangun / konstruksi",
        correctAnswer = "membangun / konstruksi",
        audioToSpeak = "建设",
        pictureOptions = listOf(
            PictureOption("u166_s3_p2_opt2_1", "membangun / konstruksi", "", R.drawable.art_work_office, true),
            PictureOption("u166_s3_p2_opt2_2", "restoran", "", R.drawable.art_food_restaurant, false),
            PictureOption("u166_s3_p2_opt2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u166_s3_p2_opt2_4", "matahari pagi", "", R.drawable.art_sun_morning, false)
        )
    ),

    Exercise(
        id = "u166_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u166_s3_p2_m3_1", "建立", "jiànlì", "mendirikan"),
            MatchPairItem("u166_s3_p2_m3_2", "建设", "jiànshè", "membangun / konstruksi"),
            MatchPairItem("u166_s3_p2_m3_3", "广泛", "guǎngfàn", "luas / meluas"),
            MatchPairItem("u166_s3_p2_m3_4", "建", "jiàn", "membangun")
        )
    ),

    Exercise(
        id = "u166_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendirikan",
        sentenceWithBlank = "建立 (________)",
        targetHanzi = "建立",
        targetPinyin = "jiànlì",
        correctAnswer = "jianli",
        keyboardKeys = listOf("j", "i", "a", "n", "l", "s", "h", "e", "g", "u", "f", "o"),
        audioToSpeak = "建立"
    ),

    Exercise(
        id = "u166_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membangun / konstruksi",
        sentenceWithBlank = "建设 (________)",
        targetHanzi = "建设",
        targetPinyin = "jiànshè",
        correctAnswer = "jianshe",
        keyboardKeys = listOf("j", "i", "a", "n", "s", "h", "e", "l", "g", "u", "f", "o"),
        audioToSpeak = "建设"
    ),

    Exercise(
        id = "u166_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "两 座 友好 城市 建立 了 长期 文化 交流 机制 。",
        targetPinyin = "Liǎng zuò yǒuhǎo chéngshì jiànlì le chángqī wénhuà jiāoliú jīzhì .",
        targetTranslation = "Kedua kota sahabat mendirikan mekanisme pertukaran budaya jangka panjang.",
        correctAnswer = "Liǎng zuò yǒuhǎo chéngshì jiànlì le chángqī wénhuà jiāoliú jīzhì .\n两 座 友好 城市 建立 了 长期 文化 交流 机制 。",
        options = listOf(
            "Liǎng zuò yǒuhǎo chéngshì jiànlì le chángqī wénhuà jiāoliú jīzhì .\n两 座 友好 城市 建立 了 长期 文化 交流 机制 。",
            "Bàba měitiān zǎoshang dōu hē yì bēi rè chá .\n爸爸 每天 早上 都 喝 一 杯 热 茶 。",
            "Tāmen jìhuà xià ge yuè qù Běijīng lǚyóu .\n他们 计划 下 个 月 去 北京 旅游 。"
        ),
        audioToSpeak = "两座友好城市建立了长期文化交流机制。"
    ),

    Exercise(
        id = "u166_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "建设 宜居 美丽 的 绿色 城市 需要 每 位 市民 参与 。",
        targetPinyin = "Jiànshè yíjū měilì de lǜsè chéngshì xūyào měi wèi shìmín cānyù .",
        targetTranslation = "Membangun kota hijau yang nyaman dan indah membutuhkan partisipasi setiap warga.",
        correctAnswer = "Jiànshè yíjū měilì de lǜsè chéngshì xūyào měi wèi shìmín cānyù .\n建设 宜居 美丽 的 绿色 城市 需要 每 位 市民 参与 。",
        options = listOf(
            "Jiànshè yíjū měilì de lǜsè chéngshì xūyào měi wèi shìmín cānyù .\n建设 宜居 美丽 的 绿色 城市 需要 每 位 市民 参与 。",
            "Wǒ zài chāoshì mǎi le píngguǒ hé xiāngjiāo .\n我 在 超市 买 了 苹果 和 香蕉 。",
            "Mèimei zhèngzài fángjiān lǐ liànxí tán gāngqín .\n妹妹 正在 房间 里 练习 弹 钢琴 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "建设宜居美丽的绿色城市需要每位市民参与。"
    ),

    Exercise(
        id = "u166_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pembangunan infrastruktur pedesaan membawa banyak peluang baru bagi penduduk setempat.",
        targetHanzi = "乡村 基础 设施 建设 带来 了 新 机遇 。",
        targetPinyin = "Xiāngcūn jīchǔ shèshī jiànshè dàilái le xīn jīyù .",
        wordChips = listOf("乡村:Xiāngcūn", "基础:jīchǔ", "设施:shèshī", "建设:jiànshè", "带来:dàilái", "了:le", "新:xīn", "机遇:jīyù", "。:."),
        correctAnswer = "乡村,基础,设施,建设,带来,了,新,机遇,。",
        illustrationRes = 0,
        audioToSpeak = "乡村基础设施建设带来了新机遇。"
    ),

    Exercise(
        id = "u166_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Komunitas kami mendirikan pos daur ulang sampah ramah lingkungan yang tertib.",
        targetHanzi = "社区 建立 了 规范 的 垃圾 回收 站 。",
        targetPinyin = "Shèqū jiànlì le guīfàn de lājī huíshōu zhàn .",
        wordChips = listOf("社区:Shèqū", "建立:jiànlì", "了:le", "规范:guīfàn", "的:de", "垃圾:lājī", "回收:huíshōu", "站:zhàn", "。:."),
        correctAnswer = "社区,建立,了,规范,的,垃圾,回收,站,。",
        audioToSpeak = "社区建立了规范的垃圾回收站。"
    ),

    Exercise(
        id = "u166_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pembangunan jalur sepeda sepanjang sungai ini akan rampung akhir tahun.",
        targetHanzi = "沿河 骑行 绿道 的 建设 年底 完工 。",
        targetPinyin = "Yánhé qíxíng lǜdào de jiànshè niándǐ wángōng .",
        wordChips = listOf("沿河:Yánhé", "骑行:qíxíng", "绿道:lǜdào", "的:de", "建设:jiànshè", "年底:niándǐ", "完工:wángōng", "。:."),
        correctAnswer = "沿河,骑行,绿道,的,建设,年底,完工,。",
        audioToSpeak = "沿河骑行绿道的建设年底完工。"
    )
)
