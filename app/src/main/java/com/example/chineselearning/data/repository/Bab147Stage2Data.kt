package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab147Stage2Part1Exercises = listOf(
    Exercise(
        id = "u147_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不要紧",
        targetPinyin = "búyàojǐn",
        targetTranslation = "tidak masalah",
        correctAnswer = "tidak masalah",
        audioToSpeak = "不要紧",
        pictureOptions = listOf(
            PictureOption("u147_s2_p1_opt1_1", "tidak masalah", "", R.drawable.art_rel_care, true),
            PictureOption("u147_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u147_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u147_s2_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u147_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tidak masalah jika lupa membawa buku catatan, kamu boleh meminjam kertas dariku.",
        targetHanzi = "忘 带 笔记本 不要紧 ， 可以 用 我 的 纸 。",
        targetPinyin = "Wàng dài bǐjìběn búyàojǐn , kěyǐ yòng wǒ de zhǐ .",
        wordChips = listOf("忘:Wàng", "带:dài", "笔记本:bǐjìběn", "不要紧:búyàojǐn", "，:,", "可以:kěyǐ", "用:yòng", "我:wǒ", "的:de", "纸:zhǐ", "。:."),
        correctAnswer = "忘,带,笔记本,不要紧,，,可以,用,我,的,纸,。",
        audioToSpeak = "忘带笔记本不要紧，可以用我的纸。"
    ),

    Exercise(
        id = "u147_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s2_p1_m3_1", "不要紧", "búyàojǐn", "tidak masalah"),
            MatchPairItem("u147_s2_p1_m3_2", "代表", "dàibiǎo", "mewakili / perwakilan"),
            MatchPairItem("u147_s2_p1_m3_3", "到达", "dàodá", "tiba / mencapai"),
            MatchPairItem("u147_s2_p1_m3_4", "到期", "dàoqī", "jatuh tempo")
        )
    ),

    Exercise(
        id = "u147_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak masalah",
        sentenceWithBlank = "不要紧 (________)",
        targetHanzi = "不要紧",
        targetPinyin = "búyàojǐn",
        correctAnswer = "buyaojin",
        keyboardKeys = listOf("b", "u", "y", "a", "o", "j", "i", "n", "d", "q", "e", "g"),
        audioToSpeak = "不要紧"
    ),

    Exercise(
        id = "u147_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia mewakili kelas kami berpidato di kompetisi menulis tingkat universitas.",
        targetHanzi = "他 代表 我们 班 参加 大学 写作 比赛 。",
        targetPinyin = "Tā dàibiǎo wǒmen bān cānjiā dàxué xiězuò bǐsài .",
        wordChips = listOf("他:Tā", "代表:dàibiǎo", "我们:wǒmen", "班:bān", "参加:cānjiā", "大学:dàxué", "写作:xiězuò", "比赛:bǐsài", "。:."),
        correctAnswer = "他,代表,我们,班,参加,大学,写作,比赛,。",
        illustrationRes = 0,
        audioToSpeak = "他代表我们班参加大学写作比赛。"
    ),

    Exercise(
        id = "u147_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "写 错 一 两 个 字 不要紧 ， 认真 修改 就 好 。",
        targetPinyin = "Xiě cuò yì liǎng ge zì búyàojǐn , rènzhēn xiūgǎi jiù hǎo .",
        targetTranslation = "Salah menulis satu dua huruf tidak masalah, cukup perbaiki dengan teliti.",
        correctAnswer = "Xiě cuò yì liǎng ge zì búyàojǐn , rènzhēn xiūgǎi jiù hǎo .\n写 错 一 两 个 字 不要紧 ， 认真 修改 就 好 。",
        options = listOf(
            "Xiě cuò yì liǎng ge zì búyàojǐn , rènzhēn xiūgǎi jiù hǎo .\n写 错 一 两 个 字 不要紧 ， 认真 修改 就 好 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "写错一两个字不要紧，认真修改就好。"
    ),

    Exercise(
        id = "u147_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "代表",
        targetPinyin = "dàibiǎo",
        targetTranslation = "mewakili / perwakilan",
        correctAnswer = "mewakili / perwakilan",
        audioToSpeak = "代表",
        pictureOptions = listOf(
            PictureOption("u147_s2_p1_opt7_1", "mewakili / perwakilan", "", R.drawable.art_work_gentleman, true),
            PictureOption("u147_s2_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u147_s2_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u147_s2_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u147_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mewakili / perwakilan",
        sentenceWithBlank = "代表 (________)",
        targetHanzi = "代表",
        targetPinyin = "dàibiǎo",
        correctAnswer = "daibiao",
        keyboardKeys = listOf("d", "a", "i", "b", "o", "u", "y", "j", "n", "q", "e", "g"),
        audioToSpeak = "代表"
    ),

    Exercise(
        id = "u147_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karya sastra klasik ini mewakili puncak seni tulis pada zamannya.",
        targetHanzi = "这 部 经典 作品 代表 了 当时 的 最高 水平 。",
        targetPinyin = "Zhè bù jīngdiǎn zuòpǐn dàibiǎo le dāngshí de zuìgāo shuǐpíng .",
        wordChips = listOf("这:Zhè", "部:bù", "经典:jīngdiǎn", "作品:zuòpǐn", "代表:dàibiǎo", "了:le", "当时:dāngshí", "的:de", "最高:zuìgāo", "水平:shuǐpíng", "。:."),
        correctAnswer = "这,部,经典,作品,代表,了,当时,的,最高,水平,。",
        audioToSpeak = "这部经典作品代表了当时的最高水平。"
    ),

    Exercise(
        id = "u147_s2_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "作为 学生 代表 ， 她 在 开学 典礼 上 发 了 言 。",
        targetPinyin = "Zuòwéi xuésheng dàibiǎo , tā zài kāixué diǎnlǐ shàng fā le yán .",
        targetTranslation = "Sebagai perwakilan mahasiswa, dia menyampaikan pidato pada upacara pembukaan kuliah.",
        correctAnswer = "Zuòwéi xuésheng dàibiǎo , tā zài kāixué diǎnlǐ shàng fā le yán .\n作为 学生 代表 ， 她 在 开学 典礼 上 发 了 言 。",
        options = listOf(
            "Zuòwéi xuésheng dàibiǎo , tā zài kāixué diǎnlǐ shàng fā le yán .\n作为 学生 代表 ， 她 在 开学 典礼 上 发 了 言 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "作为学生代表，她在开学典礼上发了言。"
    )
)

val bab147Stage2Part2Exercises = listOf(
    Exercise(
        id = "u147_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "到达",
        targetPinyin = "dàodá",
        targetTranslation = "tiba / mencapai",
        correctAnswer = "tiba / mencapai",
        audioToSpeak = "到达",
        pictureOptions = listOf(
            PictureOption("u147_s2_p2_opt1_1", "tiba / mencapai", "", R.drawable.art_trans_train_station, true),
            PictureOption("u147_s2_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u147_s2_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u147_s2_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u147_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami tiba di perpustakaan kota tepat pukul sembilan pagi untuk membaca.",
        targetHanzi = "我们 上午 九 点 准时 到达 市 图书馆 。",
        targetPinyin = "Wǒmen shàngwǔ jiǔ diǎn zhǔnshí dàodá shì túshūguǎn .",
        wordChips = listOf("我们:Wǒmen", "上午:shàngwǔ", "九:jiǔ", "点:diǎn", "准时:zhǔnshí", "到达:dàodá", "市:shì", "图书馆:túshūguǎn", "。:."),
        correctAnswer = "我们,上午,九,点,准时,到达,市,图书馆,。",
        audioToSpeak = "我们上午九点准时到达市图书馆。"
    ),

    Exercise(
        id = "u147_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s2_p2_m3_1", "到达", "dàodá", "tiba / mencapai"),
            MatchPairItem("u147_s2_p2_m3_2", "到期", "dàoqī", "jatuh tempo"),
            MatchPairItem("u147_s2_p2_m3_3", "不要紧", "búyàojǐn", "tidak masalah"),
            MatchPairItem("u147_s2_p2_m3_4", "代表", "dàibiǎo", "mewakili")
        )
    ),

    Exercise(
        id = "u147_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tiba / mencapai",
        sentenceWithBlank = "到达 (________)",
        targetHanzi = "到达",
        targetPinyin = "dàodá",
        correctAnswer = "daoda",
        keyboardKeys = listOf("d", "a", "o", "q", "i", "b", "u", "y", "j", "n", "e", "g"),
        audioToSpeak = "到达"
    ),

    Exercise(
        id = "u147_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buku yang saya pinjam dari perpustakaan besok akan jatuh tempo pengembalian.",
        targetHanzi = "我 在 图书馆 借 的 书 明天 就 到期 了 。",
        targetPinyin = "Wǒ zài túshūguǎn jiè de shū míngtiān jiù dàoqī le .",
        wordChips = listOf("我:Wǒ", "在:zài", "图书馆:túshūguǎn", "借:jiè", "的:de", "书:shū", "明天:míngtiān", "就:jiù", "到期:dàoqī", "了:le", "。:."),
        correctAnswer = "我,在,图书馆,借,的,书,明天,就,到期,了,。",
        illustrationRes = 0,
        audioToSpeak = "我在图书馆借的书明天就到期了。"
    ),

    Exercise(
        id = "u147_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 杂志 的 订阅 期限 下 个 月 底 到期 。",
        targetPinyin = "Zhè běn zázhì de dìngyuè qīxiàn xià ge yuè dǐ dàoqī .",
        targetTranslation = "Masa langganan majalah ini berakhir pada akhir bulan depan.",
        correctAnswer = "Zhè běn zázhì de dìngyuè qīxiàn xià ge yuè dǐ dàoqī .\n这 本 杂志 的 订阅 期限 下 个 月 底 到期 。",
        options = listOf(
            "Zhè běn zázhì de dìngyuè qīxiàn xià ge yuè dǐ dàoqī .\n这 本 杂志 的 订阅 期限 下 个 月 底 到期 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "这本杂志的订阅期限下个月底到期。"
    ),

    Exercise(
        id = "u147_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "到期",
        targetPinyin = "dàoqī",
        targetTranslation = "jatuh tempo / kedaluwarsa",
        correctAnswer = "jatuh tempo / kedaluwarsa",
        audioToSpeak = "到期",
        pictureOptions = listOf(
            PictureOption("u147_s2_p2_opt7_1", "jatuh tempo / kedaluwarsa", "", R.drawable.art_calendar_clock, true),
            PictureOption("u147_s2_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u147_s2_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u147_s2_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u147_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jatuh tempo / kedaluwarsa",
        sentenceWithBlank = "到期 (________)",
        targetHanzi = "到期",
        targetPinyin = "dàoqī",
        correctAnswer = "daoqi",
        keyboardKeys = listOf("d", "a", "o", "q", "i", "b", "u", "y", "j", "n", "e", "g"),
        audioToSpeak = "到期"
    ),

    Exercise(
        id = "u147_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kartu perpustakaanmu hampir kedaluwarsa, ingat untuk memperpanjangnya tepat waktu.",
        targetHanzi = "借书 证 快 到期 了 ， 记得 及时 续办 。",
        targetPinyin = "Jièshū zhèng kuài dàoqī le , jìde jíshí xùbàn .",
        wordChips = listOf("借书:Jièshū", "证:zhèng", "快:kuài", "到期:dàoqī", "了:le", "，:,", "记得:jìde", "及时:jíshí", "续办:xùbàn", "。:."),
        correctAnswer = "借书,证,快,到期,了,，,记得,及时,续办,。",
        audioToSpeak = "借书证快到期了，记得及时续办。"
    ),

    Exercise(
        id = "u147_s2_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "只要 提前 到达 会场 ， 迟到 几 分钟 也 不要紧 。",
        targetPinyin = "Zhǐyào tíqián dàodá huìchǎng , chídào jǐ fēnzhōng yě búyàojǐn .",
        targetTranslation = "Asalkan tiba di gedung acara lebih awal, terlambat beberapa menit tidak masalah.",
        correctAnswer = "Zhǐyào tíqián dàodá huìchǎng , chídào jǐ fēnzhōng yě búyàojǐn .\n只要 提前 到达 会场 ， 迟到 几 分钟 也 不要紧 。",
        options = listOf(
            "Zhǐyào tíqián dàodá huìchǎng , chídào jǐ fēnzhōng yě búyàojǐn .\n只要 提前 到达 会场 ， 迟到 几 分钟 也 不要紧 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "只要提前到达会场，迟到几分钟也不要紧。"
    )
)
