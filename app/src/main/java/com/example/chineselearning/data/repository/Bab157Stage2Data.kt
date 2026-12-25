package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab157Stage2Part1Exercises = listOf(
    Exercise(
        id = "u157_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大会",
        targetPinyin = "dàhuì",
        targetTranslation = "konferensi / rapat umum",
        correctAnswer = "konferensi / rapat umum",
        audioToSpeak = "大会",
        pictureOptions = listOf(
            PictureOption("u157_s2_p1_opt1_1", "konferensi / rapat umum", "", R.drawable.art_edu_classroom, true),
            PictureOption("u157_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u157_s2_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u157_s2_p1_opt1_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u157_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当作",
        targetPinyin = "dàngzuò",
        targetTranslation = "menganggap sebagai",
        correctAnswer = "menganggap sebagai",
        audioToSpeak = "当作",
        pictureOptions = listOf(
            PictureOption("u157_s2_p1_opt2_1", "menganggap sebagai", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u157_s2_p1_opt2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u157_s2_p1_opt2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u157_s2_p1_opt2_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u157_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s2_p1_m3_1", "大会", "dàhuì", "konferensi / rapat umum"),
            MatchPairItem("u157_s2_p1_m3_2", "当作", "dàngzuò", "menganggap sebagai"),
            MatchPairItem("u157_s2_p1_m3_3", "合", "hé", "menyatu / menutup"),
            MatchPairItem("u157_s2_p1_m3_4", "合影", "héyǐng", "foto bersama")
        )
    ),

    Exercise(
        id = "u157_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "konferensi / rapat umum",
        sentenceWithBlank = "大会 (________)",
        targetHanzi = "大会",
        targetPinyin = "dàhuì",
        correctAnswer = "dahui",
        keyboardKeys = listOf("d", "a", "h", "u", "i", "n", "g", "z", "o", "e", "y", "s"),
        audioToSpeak = "大会"
    ),

    Exercise(
        id = "u157_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menganggap sebagai",
        sentenceWithBlank = "当作 (________)",
        targetHanzi = "当作",
        targetPinyin = "dàngzuò",
        correctAnswer = "dangzuo",
        keyboardKeys = listOf("d", "a", "n", "g", "z", "u", "o", "h", "i", "e", "y", "s"),
        audioToSpeak = "当作"
    ),

    Exercise(
        id = "u157_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "年度 员工 大会 将 于 下 周 三 在 总部 举行 。",
        targetPinyin = "Niándù yuángōng dàhuì jiāng yú xià zhōu sān zài zǒngbù jǔxíng .",
        targetTranslation = "Rapat umum karyawan tahunan akan diselenggarakan Rabu pekan depan di kantor pusat.",
        correctAnswer = "Niándù yuángōng dàhuì jiāng yú xià zhōu sān zài zǒngbù jǔxíng .\n年度 员工 大会 将 于 下 周 三 在 总部 举行 。",
        options = listOf(
            "Niándù yuángōng dàhuì jiāng yú xià zhōu sān zài zǒngbù jǔxíng .\n年度 员工 大会 将 于 下 周 三 在 总部 举行 。",
            "Wǒmen měitiān zǎoshang qī diǎn qǐchuáng .\n我们 每天 早上 七 点 起床 。",
            "Wàimiàn xiàyǔ le , qǐng dài shàng yǔsǎn .\n外面 下雨 了 ， 请 带 上 雨伞 。"
        ),
        audioToSpeak = "年度员工大会将于下周三在总部举行。"
    ),

    Exercise(
        id = "u157_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 一直 把 每 一 次 挑战 当作 成长 的 机会 。",
        targetPinyin = "Tā yìzhí bǎ měi yí cì tiǎozhàn dàngzuò chéngzhǎng de jīhuì .",
        targetTranslation = "Ia selalu menganggap setiap tantangan sebagai kesempatan untuk bertumbuh.",
        correctAnswer = "Tā yìzhí bǎ měi yí cì tiǎozhàn dàngzuò chéngzhǎng de jīhuì .\n她 一直 把 每 一 次 挑战 当作 成长 的 机会 。",
        options = listOf(
            "Tā yìzhí bǎ měi yí cì tiǎozhàn dàngzuò chéngzhǎng de jīhuì .\n她 一直 把 每 一 次 挑战 当作 成长 的 机会 。",
            "Tā zuótiān zài shāngchǎng mǎi le yì jiàn wàitào .\n他 昨天 在 商场 买 了 一 件 外套 。",
            "Zhè ge gōngyuán de qiūtiān fēngjǐng hěn měi .\n这 个 公园 的 秋天 风景 很 美 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "她一直把每一次挑战当作成长的机会。"
    ),

    Exercise(
        id = "u157_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Konferensi teknologi internasional kali ini dihadiri ahli dari tiga puluh negara.",
        targetHanzi = "这 届 国际 科技 大会 邀请 了 许多 专家 。",
        targetPinyin = "Zhè jiè guójì kējì dàhuì yāoqǐng le xǔduō zhuānjiā .",
        wordChips = listOf("这:Zhè", "届:jiè", "国际:guójì", "科技:kējì", "大会:dàhuì", "邀请:yāoqǐng", "了:le", "许多:xǔduō", "专家:zhuānjiā", "。:."),
        correctAnswer = "这,届,国际,科技,大会,邀请,了,许多,专家,。",
        illustrationRes = 0,
        audioToSpeak = "这届国际科技大会邀请了许多专家。"
    ),

    Exercise(
        id = "u157_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua anggota hadir tepat waktu pada rapat umum pagi ini.",
        targetHanzi = "全体 成员 准时 出席 了 上午 的 大会 。",
        targetPinyin = "Quántǐ chéngyuán zhǔnshí chūxí le shàngwǔ de dàhuì .",
        wordChips = listOf("全体:Quántǐ", "成员:chéngyuán", "准时:zhǔnshí", "出席:chūxí", "了:le", "上午:shàngwǔ", "的:de", "大会:dàhuì", "。:."),
        correctAnswer = "全体,成员,准时,出席,了,上午,的,大会,。",
        audioToSpeak = "全体成员准时出席了上午的大会。"
    ),

    Exercise(
        id = "u157_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami semua menganggap kantor ini seperti keluarga kedua kami.",
        targetHanzi = "大家 都 把 这 个 团队 当作 大家庭 。",
        targetPinyin = "Dàjiā dōu bǎ zhè ge tuánduì dàngzuò dàjiātíng .",
        wordChips = listOf("大家:Dàjiā", "都:dōu", "把:bǎ", "这:zhè", "个:ge", "团队:tuánduì", "当作:dàngzuò", "大家庭:dàjiātíng", "。:."),
        correctAnswer = "大家,都,把,这,个,团队,当作,大家庭,。",
        audioToSpeak = "大家都把这个团队当作大家庭。"
    )
)

val bab157Stage2Part2Exercises = listOf(
    Exercise(
        id = "u157_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合",
        targetPinyin = "hé",
        targetTranslation = "menyatu / menutup",
        correctAnswer = "menyatu / menutup",
        audioToSpeak = "合",
        pictureOptions = listOf(
            PictureOption("u157_s2_p2_opt1_1", "menyatu / menutup", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u157_s2_p2_opt1_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u157_s2_p2_opt1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u157_s2_p2_opt1_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u157_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合影",
        targetPinyin = "héyǐng",
        targetTranslation = "foto bersama",
        correctAnswer = "foto bersama",
        audioToSpeak = "合影",
        pictureOptions = listOf(
            PictureOption("u157_s2_p2_opt2_1", "foto bersama", "", R.drawable.art_digi_camera, true),
            PictureOption("u157_s2_p2_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u157_s2_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u157_s2_p2_opt2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u157_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u157_s2_p2_m3_1", "合", "hé", "menyatu / menutup"),
            MatchPairItem("u157_s2_p2_m3_2", "合影", "héyǐng", "foto bersama"),
            MatchPairItem("u157_s2_p2_m3_3", "大会", "dàhuì", "konferensi / rapat umum"),
            MatchPairItem("u157_s2_p2_m3_4", "当作", "dàngzuò", "menganggap sebagai")
        )
    ),

    Exercise(
        id = "u157_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyatu / menutup",
        sentenceWithBlank = "合 (________)",
        targetHanzi = "合",
        targetPinyin = "hé",
        correctAnswer = "he",
        keyboardKeys = listOf("h", "e", "y", "i", "n", "g", "d", "a", "u", "z", "o", "s"),
        audioToSpeak = "合"
    ),

    Exercise(
        id = "u157_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "foto bersama",
        sentenceWithBlank = "合影 (________)",
        targetHanzi = "合影",
        targetPinyin = "héyǐng",
        correctAnswer = "heying",
        keyboardKeys = listOf("h", "e", "y", "i", "n", "g", "d", "a", "u", "z", "o", "s"),
        audioToSpeak = "合影"
    ),

    Exercise(
        id = "u157_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "会议 结束 后 ， 她 轻轻 合 上 了 笔记本 。",
        targetPinyin = "Huìyì jiéshù hòu , tā qīngqīng hé shàng le bǐjìběn .",
        targetTranslation = "Setelah rapat selesai, ia menutup buku catatannya dengan perlahan.",
        correctAnswer = "Huìyì jiéshù hòu , tā qīngqīng hé shàng le bǐjìběn .\n会议 结束 后 ， 她 轻轻 合 上 了 笔记本 。",
        options = listOf(
            "Huìyì jiéshù hòu , tā qīngqīng hé shàng le bǐjìběn .\n会议 结束 后 ， 她 轻轻 合 上 了 笔记本 。",
            "Wǒ xǐhuan zài zhōumò tīng yīnyuè hé kàn diànyǐng .\n我 喜欢 在 周末 听 音乐 和 看 电影 。",
            "Māma zài chúfáng zuò le hěn duō hǎochī de cài .\n妈妈 在 厨房 做 了 很 多 好吃 的 菜 。"
        ),
        audioToSpeak = "会议结束后，她轻轻合上了笔记本。"
    ),

    Exercise(
        id = "u157_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "颁奖 典礼 结束 后 ， 全体 成员 在 舞台 上 合影 留念 。",
        targetPinyin = "Bānjiǎng diǎnlǐ jiéshù hòu , quántǐ chéngyuán zài wǔtái shàng héyǐng liúniàn .",
        targetTranslation = "Usai upacara penghargaan, seluruh anggota berfoto bersama di atas panggung sebagai kenang-kenangan.",
        correctAnswer = "Bānjiǎng diǎnlǐ jiéshù hòu , quántǐ chéngyuán zài wǔtái shàng héyǐng liúniàn .\n颁奖 典礼 结束 后 ， 全体 成员 在 舞台 上 合影 留念 。",
        options = listOf(
            "Bānjiǎng diǎnlǐ jiéshù hòu , quántǐ chéngyuán zài wǔtái shàng héyǐng liúniàn .\n颁奖 典礼 结束 后 ， 全体 成员 在 舞台 上 合影 留念 。",
            "Gēge jīntiān qù jīchǎng jiē yí wèi lǎo péngyou .\n哥哥 今天 去 机场 接 一 位 老 朋友 。",
            "Zhè tiáo jiē shàng yǒu hěn duō tèsè kāfēiguǎn .\n这 条 街 上 有 很 多 特色 咖啡馆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "颁奖典礼结束后，全体成员在舞台上合影留念。"
    ),

    Exercise(
        id = "u157_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mari kita semua berfoto bersama di depan gedung kantor baru.",
        targetHanzi = "大家 一起 在 新 办公楼 前 合影 吧 。",
        targetPinyin = "Dàjiā yìqǐ zài xīn bàngōnglóu qián héyǐng ba .",
        wordChips = listOf("大家:Dàjiā", "一起:yìqǐ", "在:zài", "新:xīn", "办公楼:bàngōnglóu", "前:qián", "合影:héyǐng", "吧:ba", "。:."),
        correctAnswer = "大家,一起,在,新,办公楼,前,合影,吧,。",
        illustrationRes = 0,
        audioToSpeak = "大家一起在新办公楼前合影吧。"
    ),

    Exercise(
        id = "u157_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dua dokumen proyek ini dapat digabungkan menjadi satu berkas utuh.",
        targetHanzi = "这 两 份 资料 可以 合 为 一 份 文件 。",
        targetPinyin = "Zhè liǎng fèn zīliào kěyǐ hé wéi yí fèn wénjiàn .",
        wordChips = listOf("这:Zhè", "两:liǎng", "份:fèn", "资料:zīliào", "可以:kěyǐ", "合:hé", "为:wéi", "一:yí", "份:fèn", "文件:wénjiàn", "。:."),
        correctAnswer = "这,两,份,资料,可以,合,为,一,份,文件,。",
        audioToSpeak = "这两份资料可以合为一份文件。"
    ),

    Exercise(
        id = "u157_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Foto bersama seluruh tim ini selalu terpajang di dinding ruang rapat.",
        targetHanzi = "这 张 团队 合影 一直 挂 在 会议室 墙 上 。",
        targetPinyin = "Zhè zhāng tuánduì héyǐng yìzhí guà zài huìyìshì qiáng shàng .",
        wordChips = listOf("这:Zhè", "张:zhāng", "团队:tuánduì", "合影:héyǐng", "一直:yìzhí", "挂:guà", "在:zài", "会议室:huìyìshì", "墙:qiáng", "上:shàng", "。:."),
        correctAnswer = "这,张,团队,合影,一直,挂,在,会议室,墙,上,。",
        audioToSpeak = "这张团队合影一直挂在会议室墙上。"
    )
)
