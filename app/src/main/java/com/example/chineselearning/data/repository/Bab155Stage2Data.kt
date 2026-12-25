package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab155Stage2Part1Exercises = listOf(
    Exercise(
        id = "u155_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常识",
        targetPinyin = "chángshí",
        targetTranslation = "pengetahuan umum",
        correctAnswer = "pengetahuan umum",
        audioToSpeak = "常识",
        pictureOptions = listOf(
            PictureOption("u155_s2_p1_opt1_1", "pengetahuan umum", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u155_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u155_s2_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u155_s2_p1_opt1_4", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u155_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反映",
        targetPinyin = "fǎnyìng",
        targetTranslation = "mencerminkan / melaporkan",
        correctAnswer = "mencerminkan / melaporkan",
        audioToSpeak = "反映",
        pictureOptions = listOf(
            PictureOption("u155_s2_p1_opt2_1", "mencerminkan / melaporkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u155_s2_p1_opt2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u155_s2_p1_opt2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u155_s2_p1_opt2_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u155_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s2_p1_m3_1", "常识", "chángshí", "pengetahuan umum"),
            MatchPairItem("u155_s2_p1_m3_2", "反映", "fǎnyìng", "mencerminkan / melaporkan"),
            MatchPairItem("u155_s2_p1_m3_3", "鼓掌", "gǔzhǎng", "bertepuk tangan"),
            MatchPairItem("u155_s2_p1_m3_4", "经典", "jīngdiǎn", "klasik / mahakarya")
        )
    ),

    Exercise(
        id = "u155_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengetahuan umum",
        sentenceWithBlank = "常识 (________)",
        targetHanzi = "常识",
        targetPinyin = "chángshí",
        correctAnswer = "changshi",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "s", "i", "f", "y", "u", "z", "j"),
        audioToSpeak = "常识"
    ),

    Exercise(
        id = "u155_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencerminkan / melaporkan",
        sentenceWithBlank = "反映 (________)",
        targetHanzi = "反映",
        targetPinyin = "fǎnyìng",
        correctAnswer = "fanying",
        keyboardKeys = listOf("f", "a", "n", "y", "i", "g", "c", "h", "s", "u", "z", "j"),
        audioToSpeak = "反映"
    ),

    Exercise(
        id = "u155_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "掌握 基本 的 安全 常识 对 每个 人 都 很 重要 。",
        targetPinyin = "Zhǎngwò jīběn de ānquán chángshí duì měigè rén dōu hěn zhòngyào .",
        targetTranslation = "Menguasai pengetahuan umum keselamatan dasar sangat penting bagi setiap orang.",
        correctAnswer = "Zhǎngwò jīběn de ānquán chángshí duì měigè rén dōu hěn zhòngyào .\n掌握 基本 的 安全 常识 对 每个 人 都 很 重要 。",
        options = listOf(
            "Zhǎngwò jīběn de ānquán chángshí duì měigè rén dōu hěn zhòngyào .\n掌握 基本 的 安全 常识 对 每个 人 都 很 重要 。",
            "Wǒmen měitiān zǎoshang qī diǎn qǐchuáng .\n我们 每天 早上 七 点 起床 。",
            "Wàimiàn xiàyǔ le , qǐng dài shàng yǔsǎn .\n外面 下雨 了 ， 请 带 上 雨伞 。"
        ),
        audioToSpeak = "掌握基本的安全常识对每个人都很重要。"
    ),

    Exercise(
        id = "u155_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 份 调查 报告 真实 反映 了 大家 的 意见 。",
        targetPinyin = "Zhè fèn diàochá bàogào zhēnshí fǎnyìng le dàjiā de yìjiàn .",
        targetTranslation = "Laporan survei ini secara jujur mencerminkan pendapat semua orang.",
        correctAnswer = "Zhè fèn diàochá bàogào zhēnshí fǎnyìng le dàjiā de yìjiàn .\n这 份 调查 报告 真实 反映 了 大家 的 意见 。",
        options = listOf(
            "Zhè fèn diàochá bàogào zhēnshí fǎnyìng le dàjiā de yìjiàn .\n这 份 调查 报告 真实 反映 了 大家 的 意见 。",
            "Tā zuótiān zài shāngchǎng mǎi le yì jiàn wàitào .\n他 昨天 在 商场 买 了 一 件 外套 。",
            "Zhè ge gōngyuán de qiūtiān fēngjǐng hěn měi .\n这 个 公园 的 秋天 风景 很 美 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这份调查报告真实反映了大家的意见。"
    ),

    Exercise(
        id = "u155_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika menemukan kendala di kelas, segera laporkan kepada guru pembimbing.",
        targetHanzi = "发现 问题 请 及时 向 老师 反映 。",
        targetPinyin = "Fāxiàn wèntí qǐng jíshí xiàng lǎoshī fǎnyìng .",
        wordChips = listOf("发现:Fāxiàn", "问题:wèntí", "请:qǐng", "及时:jíshí", "向:xiàng", "老师:lǎoshī", "反映:fǎnyìng", "。:."),
        correctAnswer = "发现,问题,请,及时,向,老师,反映,。",
        illustrationRes = 0,
        audioToSpeak = "发现问题请及时向老师反映。"
    ),

    Exercise(
        id = "u155_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Membaca banyak buku sains populer dapat memperluas pengetahuan umum kita.",
        targetHanzi = "多 读 科普 书籍 可以 增长 生活 常识 。",
        targetPinyin = "Duō dú kēpǔ shūjí kěyǐ zēngzhǎng shēnghuó chángshí .",
        wordChips = listOf("多:Duō", "读:dú", "科普:kēpǔ", "书籍:shūjí", "可以:kěyǐ", "增长:zēngzhǎng", "生活:shēnghuó", "常识:chángshí", "。:."),
        correctAnswer = "多,读,科普,书籍,可以,增长,生活,常识,。",
        audioToSpeak = "多读科普书籍可以增长生活常识。"
    ),

    Exercise(
        id = "u155_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karya sastra sering mencerminkan perubahan sosial pada zamannya.",
        targetHanzi = "文学 作品 常常 反映 时代 的 变迁 。",
        targetPinyin = "Wénxué zuòpǐn chángcháng fǎnyìng shídài de biànqiān .",
        wordChips = listOf("文学:Wénxué", "作品:zuòpǐn", "常常:chángcháng", "反映:fǎnyìng", "时代:shídài", "的:de", "变迁:biànqiān", "。:."),
        correctAnswer = "文学,作品,常常,反映,时代,的,变迁,。",
        audioToSpeak = "文学作品常常反映时代的变迁。"
    )
)

val bab155Stage2Part2Exercises = listOf(
    Exercise(
        id = "u155_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鼓掌",
        targetPinyin = "gǔzhǎng",
        targetTranslation = "bertepuk tangan",
        correctAnswer = "bertepuk tangan",
        audioToSpeak = "鼓掌",
        pictureOptions = listOf(
            PictureOption("u155_s2_p2_opt1_1", "bertepuk tangan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u155_s2_p2_opt1_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u155_s2_p2_opt1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u155_s2_p2_opt1_4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),

    Exercise(
        id = "u155_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经典",
        targetPinyin = "jīngdiǎn",
        targetTranslation = "klasik / mahakarya",
        correctAnswer = "klasik / mahakarya",
        audioToSpeak = "经典",
        pictureOptions = listOf(
            PictureOption("u155_s2_p2_opt2_1", "klasik / mahakarya", "", R.drawable.art_edu_notebook, true),
            PictureOption("u155_s2_p2_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u155_s2_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u155_s2_p2_opt2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u155_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u155_s2_p2_m3_1", "鼓掌", "gǔzhǎng", "bertepuk tangan"),
            MatchPairItem("u155_s2_p2_m3_2", "经典", "jīngdiǎn", "klasik / mahakarya"),
            MatchPairItem("u155_s2_p2_m3_3", "常识", "chángshí", "pengetahuan umum"),
            MatchPairItem("u155_s2_p2_m3_4", "反映", "fǎnyìng", "mencerminkan / melaporkan")
        )
    ),

    Exercise(
        id = "u155_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertepuk tangan",
        sentenceWithBlank = "鼓掌 (________)",
        targetHanzi = "鼓掌",
        targetPinyin = "gǔzhǎng",
        correctAnswer = "guzhang",
        keyboardKeys = listOf("g", "u", "z", "h", "a", "n", "j", "i", "d", "c", "s", "f"),
        audioToSpeak = "鼓掌"
    ),

    Exercise(
        id = "u155_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "klasik / mahakarya",
        sentenceWithBlank = "经典 (________)",
        targetHanzi = "经典",
        targetPinyin = "jīngdiǎn",
        correctAnswer = "jingdian",
        keyboardKeys = listOf("j", "i", "n", "g", "d", "a", "u", "z", "h", "c", "s", "f"),
        audioToSpeak = "经典"
    ),

    Exercise(
        id = "u155_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "演讲 结束 后 ， 全场 观众 热烈 鼓掌 致敬 。",
        targetPinyin = "Yǎnjiǎng jiéshù hòu , quánchǎng guānzhòng rèliè gǔzhǎng zhìjìng .",
        targetTranslation = "Setelah pidato berakhir, seluruh hadirin bertepuk tangan meriah memberi penghormatan.",
        correctAnswer = "Yǎnjiǎng jiéshù hòu , quánchǎng guānzhòng rèliè gǔzhǎng zhìjìng .\n演讲 结束 后 ， 全场 观众 热烈 鼓掌 致敬 。",
        options = listOf(
            "Yǎnjiǎng jiéshù hòu , quánchǎng guānzhòng rèliè gǔzhǎng zhìjìng .\n演讲 结束 后 ， 全场 观众 热烈 鼓掌 致敬 。",
            "Wǒ xǐhuan zài zhōumò tīng yīnyuè hé kàn diànyǐng .\n我 喜欢 在 周末 听 音乐 和 看 电影 。",
            "Māma zài chúfáng zuò le hěn duō hǎochī de cài .\n妈妈 在 厨房 做 了 很 多 好吃 的 菜 。"
        ),
        audioToSpeak = "演讲结束后，全场观众热烈鼓掌致敬。"
    ),

    Exercise(
        id = "u155_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 部 经典 著作 历经 百 年 依然 广受 欢迎 。",
        targetPinyin = "Zhè bù jīngdiǎn zhùzuò lìjīng bǎi nián yīrán guǎngshòu huānyíng .",
        targetTranslation = "Karya klasik ini telah melampaui seratus tahun namun tetap sangat digemari.",
        correctAnswer = "Zhè bù jīngdiǎn zhùzuò lìjīng bǎi nián yīrán guǎngshòu huānyíng .\n这 部 经典 著作 历经 百 年 依然 广受 欢迎 。",
        options = listOf(
            "Zhè bù jīngdiǎn zhùzuò lìjīng bǎi nián yīrán guǎngshòu huānyíng .\n这 部 经典 著作 历经 百 年 依然 广受 欢迎 。",
            "Gēge jīntiān qù jīchǎng jiē yí wèi lǎo péngyou .\n哥哥 今天 去 机场 接 一 位 老 朋友 。",
            "Zhè tiáo jiē shàng yǒu hěn duō tèsè kāfēiguǎn .\n这 条 街 上 有 很 多 特色 咖啡馆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这部经典著作历经百年依然广受欢迎。"
    ),

    Exercise(
        id = "u155_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Membaca ulang buku klasik selalu memberi wawasan baru di setiap tahap usia.",
        targetHanzi = "重读 经典 名著 总 能 带来 新 的 启发 。",
        targetPinyin = "Chóngdú jīngdiǎn míngzhù zǒng néng dàilái xīn de qǐfā .",
        wordChips = listOf("重读:Chóngdú", "经典:jīngdiǎn", "名著:míngzhù", "总:zǒng", "能:néng", "带来:dàilái", "新:xīn", "的:de", "启发:qǐfā", "。:."),
        correctAnswer = "重读,经典,名著,总,能,带来,新,的,启发,。",
        illustrationRes = 0,
        audioToSpeak = "重读经典名著总能带来新的启发。"
    ),

    Exercise(
        id = "u155_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua teman sekelas bertepuk tangan menyemangati keberaniannya tampil di panggung.",
        targetHanzi = "全班 同学 都 为 她 勇敢 上台 鼓掌 。",
        targetPinyin = "Quánbān tóngxué dōu wèi tā yǒnggǎn shàngtái gǔzhǎng .",
        wordChips = listOf("全班:Quánbān", "同学:tóngxué", "都:dōu", "为:wèi", "她:tā", "勇敢:yǒnggǎn", "上台:shàngtái", "鼓掌:gǔzhǎng", "。:."),
        correctAnswer = "全班,同学,都,为,她,勇敢,上台,鼓掌,。",
        audioToSpeak = "全班同学都为她勇敢上台鼓掌。"
    ),

    Exercise(
        id = "u155_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lagu klasik ini sudah diwariskan dan dinyanyikan lintas beberapa generasi.",
        targetHanzi = "这 首 经典 歌曲 传唱 了 好 几 代 人 。",
        targetPinyin = "Zhè shǒu jīngdiǎn gēqǔ chuánchàng le hǎo jǐ dài rén .",
        wordChips = listOf("这:Zhè", "首:shǒu", "经典:jīngdiǎn", "歌曲:gēqǔ", "传唱:chuánchàng", "了:le", "好:hǎo", "几:jǐ", "代:dài", "人:rén", "。:."),
        correctAnswer = "这,首,经典,歌曲,传唱,了,好,几,代,人,。",
        audioToSpeak = "这首经典歌曲传唱了好几代人。"
    )
)
