package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab162Stage4Part1Exercises = listOf(
    Exercise(
        id = "u162_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "签",
        targetPinyin = "qiān",
        targetTranslation = "menandatangani",
        correctAnswer = "menandatangani",
        audioToSpeak = "签",
        pictureOptions = listOf(
            PictureOption("u162_s4_p1_opt1_1", "menandatangani", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u162_s4_p1_opt1_2", "kebugaran", "", R.drawable.art_sport_fitness, false),
            PictureOption("u162_s4_p1_opt1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u162_s4_p1_opt1_4", "stasiun kereta", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u162_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "签订",
        targetPinyin = "qiāndìng",
        targetTranslation = "meneken kontrak",
        correctAnswer = "meneken kontrak",
        audioToSpeak = "签订",
        pictureOptions = listOf(
            PictureOption("u162_s4_p1_opt2_1", "meneken kontrak", "", R.drawable.art_work_clipboard, true),
            PictureOption("u162_s4_p1_opt2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u162_s4_p1_opt2_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u162_s4_p1_opt2_4", "cuaca cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),

    Exercise(
        id = "u162_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s4_p1_m3_1", "签", "qiān", "menandatangani"),
            MatchPairItem("u162_s4_p1_m3_2", "签订", "qiāndìng", "meneken kontrak"),
            MatchPairItem("u162_s4_p1_m3_3", "签名", "qiānmíng", "tanda tangan nama"),
            MatchPairItem("u162_s4_p1_m3_4", "签字", "qiānzì", "membubuhkan tanda tangan")
        )
    ),

    Exercise(
        id = "u162_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menandatangani",
        sentenceWithBlank = "签 (________)",
        targetHanzi = "签",
        targetPinyin = "qiān",
        correctAnswer = "qian",
        keyboardKeys = listOf("q", "i", "a", "n", "d", "g", "m", "z", "e", "o", "u", "s"),
        audioToSpeak = "签"
    ),

    Exercise(
        id = "u162_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meneken kontrak",
        sentenceWithBlank = "签订 (________)",
        targetHanzi = "签订",
        targetPinyin = "qiāndìng",
        correctAnswer = "qianding",
        keyboardKeys = listOf("q", "i", "a", "n", "d", "g", "m", "z", "e", "o", "u", "s"),
        audioToSpeak = "签订"
    ),

    Exercise(
        id = "u162_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "收到 快递 包裹 时 请 确认 无误 后 再 签 收 。",
        targetPinyin = "Shōudào kuàidì bāoguǒ shí qǐng quèrèn wúwù hòu zài qiān shōu .",
        targetTranslation = "Saat menerima paket kiriman, harap pastikan tidak ada kesalahan sebelum menandatangani penerimaan.",
        correctAnswer = "Shōudào kuàidì bāoguǒ shí qǐng quèrèn wúwù hòu zài qiān shōu .\n收到 快递 包裹 时 请 确认 无误 后 再 签 收 。",
        options = listOf(
            "Shōudào kuàidì bāoguǒ shí qǐng quèrèn wúwù hòu zài qiān shōu .\n收到 快递 包裹 时 请 确认 无误 后 再 签 收 。",
            "Wǒ hé péngyou zhōumò qù hǎibiān wán le .\n我 和 朋友 周末 去 海边 玩 了 。",
            "Zhè jiā diàn de kāfēi hé dàngāo dōu hěn xiāng .\n这 家 店 的 咖啡 和 蛋糕 都 很 香 。"
        ),
        audioToSpeak = "收到快递包裹时请确认无误后再签收。"
    ),

    Exercise(
        id = "u162_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "经过 三 天 友好 谈判 ， 双方 顺利 签订 了 战略 协议 。",
        targetPinyin = "Jīngguò sān tiān yǒuhǎo tánpàn , shuāngfāng shùnlì qiāndìng le zhànlüè xiéyì .",
        targetTranslation = "Setelah tiga hari negosiasi bersahabat, kedua pihak lancar meneken perjanjian strategis.",
        correctAnswer = "Jīngguò sān tiān yǒuhǎo tánpàn , shuāngfāng shùnlì qiāndìng le zhànlüè xiéyì .\n经过 三 天 友好 谈判 ， 双方 顺利 签订 了 战略 协议 。",
        options = listOf(
            "Jīngguò sān tiān yǒuhǎo tánpàn , shuāngfāng shùnlì qiāndìng le zhànlüè xiéyì .\n经过 三 天 友好 谈判 ， 双方 顺利 签订 了 战略 协议 。",
            "Tā měitiān xiàwǔ zài cāochǎng dǎ lánqiú .\n他 每天 下午 在 操场 打 篮球 。",
            "Jīntiān wǎnshang de yuèliang yòu dà yòu yuán .\n今天 晚上 的 月亮 又 大 又 圆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "经过三天友好谈判，双方顺利签订了战略协议。"
    ),

    Exercise(
        id = "u162_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia baru saja menandatangani kontrak kerja tiga tahun dengan perusahaan itu.",
        targetHanzi = "她 与 这 家 公司 签 了 三 年 合同 。",
        targetPinyin = "Tā yǔ zhè jiā gōngsī qiān le sān nián hétóng .",
        wordChips = listOf("她:Tā", "与:yǔ", "这:zhè", "家:jiā", "公司:gōngsī", "签:qiān", "了:le", "三:sān", "年:nián", "合同:hétóng", "。:."),
        correctAnswer = "她,与,这,家,公司,签,了,三,年,合同,。",
        illustrationRes = 0,
        audioToSpeak = "她与这家公司签了三年合同。"
    ),

    Exercise(
        id = "u162_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum meneken kontrak sewa, harap periksa syarat pengembalian jaminan.",
        targetHanzi = "签订 租房 合同 前 请 核实 押金 条款 。",
        targetPinyin = "Qiāndìng zūfáng hétóng qián qǐng héshí yājīn tiáokuǎn .",
        wordChips = listOf("签订:Qiāndìng", "租房:zūfáng", "合同:hétóng", "前:qián", "请:qǐng", "核实:héshí", "押金:yājīn", "条款:tiáokuǎn", "。:."),
        correctAnswer = "签订,租房,合同,前,请,核实,押金,条款,。",
        audioToSpeak = "签订租房合同前请核实押金条款。"
    ),

    Exercise(
        id = "u162_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedua universitas meneken perjanjian pertukaran mahasiswa internasional.",
        targetHanzi = "两 所 大学 签订 了 学生 交流 协议 。",
        targetPinyin = "Liǎng suǒ dàxué qiāndìng le xuésheng jiāoliú xiéyì .",
        wordChips = listOf("两:Liǎng", "所:suǒ", "大学:dàxué", "签订:qiāndìng", "了:le", "学生:xuésheng", "交流:jiāoliú", "协议:xiéyì", "。:."),
        correctAnswer = "两,所,大学,签订,了,学生,交流,协议,。",
        audioToSpeak = "两所大学签订了学生交流协议。"
    )
)

val bab162Stage4Part2Exercises = listOf(
    Exercise(
        id = "u162_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "签名",
        targetPinyin = "qiānmíng",
        targetTranslation = "tanda tangan nama",
        correctAnswer = "tanda tangan nama",
        audioToSpeak = "签名",
        pictureOptions = listOf(
            PictureOption("u162_s4_p2_opt1_1", "tanda tangan nama", "", R.drawable.art_edu_notebook, true),
            PictureOption("u162_s4_p2_opt1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u162_s4_p2_opt1_3", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u162_s4_p2_opt1_4", "sehat", "", R.drawable.art_med_healthy, false)
        )
    ),

    Exercise(
        id = "u162_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "签字",
        targetPinyin = "qiānzì",
        targetTranslation = "membubuhkan tanda tangan",
        correctAnswer = "membubuhkan tanda tangan",
        audioToSpeak = "签字",
        pictureOptions = listOf(
            PictureOption("u162_s4_p2_opt2_1", "membubuhkan tanda tangan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u162_s4_p2_opt2_2", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u162_s4_p2_opt2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u162_s4_p2_opt2_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u162_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s4_p2_m3_1", "签名", "qiānmíng", "tanda tangan nama"),
            MatchPairItem("u162_s4_p2_m3_2", "签字", "qiānzì", "membubuhkan tanda tangan"),
            MatchPairItem("u162_s4_p2_m3_3", "签", "qiān", "menandatangani"),
            MatchPairItem("u162_s4_p2_m3_4", "签订", "qiāndìng", "meneken kontrak")
        )
    ),

    Exercise(
        id = "u162_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tanda tangan nama",
        sentenceWithBlank = "签名 (________)",
        targetHanzi = "签名",
        targetPinyin = "qiānmíng",
        correctAnswer = "qianming",
        keyboardKeys = listOf("q", "i", "a", "n", "m", "g", "z", "d", "e", "o", "u", "s"),
        audioToSpeak = "签名"
    ),

    Exercise(
        id = "u162_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membubuhkan tanda tangan",
        sentenceWithBlank = "签字 (________)",
        targetHanzi = "签字",
        targetPinyin = "qiānzì",
        correctAnswer = "qianzi",
        keyboardKeys = listOf("q", "i", "a", "n", "z", "m", "g", "d", "e", "o", "u", "s"),
        audioToSpeak = "签字"
    ),

    Exercise(
        id = "u162_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新书 发布 会 上 ， 作者 热情 地 为 读者 签名 留念 。",
        targetPinyin = "Xīnshū fābù huì shàng , zuòzhě rèqíng de wèi dúzhě qiānmíng liúniàn .",
        targetTranslation = "Pada peluncuran buku baru, penulis dengan ramah menandatangani buku bagi para pembaca.",
        correctAnswer = "Xīnshū fābù huì shàng , zuòzhě rèqíng de wèi dúzhě qiānmíng liúniàn .\n新书 发布 会 上 ， 作者 热情 地 为 读者 签名 留念 。",
        options = listOf(
            "Xīnshū fābù huì shàng , zuòzhě rèqíng de wèi dúzhě qiānmíng liúniàn .\n新书 发布 会 上 ， 作者 热情 地 为 读者 签名 留念 。",
            "Tā zuótiān zài túshūguǎn jiè le sān běn xiǎoshuō .\n他 昨天 在 图书馆 借 了 三 本 小说 。",
            "Wǒmen jīntiān zhōngwǔ yìqǐ qù chī huǒguō ba .\n我们 今天 中午 一起 去 吃 火锅 吧 。"
        ),
        audioToSpeak = "新书发布会上，作者热情地为读者签名留念。"
    ),

    Exercise(
        id = "u162_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 份 报销 单 需要 部门 负责人 签字 批准 才能 生效 。",
        targetPinyin = "Zhè fèn bàoxiāo dān xūyào bùmén fùzérén qiānzì pīzhǔn cáinéng shēngxiào .",
        targetTranslation = "Formulir penggantian biaya ini memerlukan tanda tangan persetujuan kepala bagian agar berlaku.",
        correctAnswer = "Zhè fèn bàoxiāo dān xūyào bùmén fùzérén qiānzì pīzhǔn cáinéng shēngxiào .\n这 份 报销 单 需要 部门 负责人 签字 批准 才能 生效 。",
        options = listOf(
            "Zhè fèn bàoxiāo dān xūyào bùmén fùzérén qiānzì pīzhǔn cáinéng shēngxiào .\n这 份 报销 单 需要 部门 负责人 签字 批准 才能 生效 。",
            "Xiàtiān de bàngwǎn qù hébiān sànbù hěn liángkuai .\n夏天 的 傍晚 去 河边 散步 很 凉快 。",
            "Tā mǎi le yì zhāng míngtiān qù Shànghǎi de huǒchēpiào .\n他 买 了 一 张 明天 去 上海 的 火车票 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这份报销单需要部门负责人签字批准才能生效。"
    ),

    Exercise(
        id = "u162_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Harap bubuhkan tanda tangan dan tanggal hari ini di bagian bawah halaman terakhir.",
        targetHanzi = "请 在 最后 一 页 下方 签字 并 写 日期 。",
        targetPinyin = "Qǐng zài zuìhòu yí yè xiàfāng qiānzì bìng xiě rìqī .",
        wordChips = listOf("请:Qǐng", "在:zài", "最后:zuìhòu", "一:yí", "页:yè", "下方:xiàfāng", "签字:qiānzì", "并:bìng", "写:xiě", "日期:rìqī", "。:."),
        correctAnswer = "请,在,最后,一,页,下方,签字,并,写,日期,。",
        illustrationRes = 0,
        audioToSpeak = "请在最后一页下方签字并写日期。"
    ),

    Exercise(
        id = "u162_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap tulis tanda tangan nama Anda pada daftar hadir di pintu masuk.",
        targetHanzi = "请 在 门口 的 签到 表 上 签名 。",
        targetPinyin = "Qǐng zài ménkǒu de qiāndào biǎo shàng qiānmíng .",
        wordChips = listOf("请:Qǐng", "在:zài", "门口:ménkǒu", "的:de", "签到:qiāndào", "表:biǎo", "上:shàng", "签名:qiānmíng", "。:."),
        correctAnswer = "请,在,门口,的,签到,表,上,签名,。",
        audioToSpeak = "请在门口的签到表上签名。"
    ),

    Exercise(
        id = "u162_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah kedua wakil membubuhkan tanda tangan, kontrak resmi mulai berlaku.",
        targetHanzi = "双方 代表 签字 后 合同 立即 生效 。",
        targetPinyin = "Shuāngfāng dàibiǎo qiānzì hòu hétóng lìjí shēngxiào .",
        wordChips = listOf("双方:Shuāngfāng", "代表:dàibiǎo", "签字:qiānzì", "后:hòu", "合同:hétóng", "立即:lìjí", "生效:shēngxiào", "。:."),
        correctAnswer = "双方,代表,签字,后,合同,立即,生效,。",
        audioToSpeak = "双方代表签字后合同立即生效。"
    )
)
