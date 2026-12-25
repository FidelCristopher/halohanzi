package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab158Stage4Part1Exercises = listOf(
    Exercise(
        id = "u158_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "秘密",
        targetPinyin = "mìmì",
        targetTranslation = "rahasia",
        correctAnswer = "rahasia",
        audioToSpeak = "秘密",
        pictureOptions = listOf(
            PictureOption("u158_s4_p1_opt1_1", "rahasia", "", R.drawable.art_log_question, true),
            PictureOption("u158_s4_p1_opt1_2", "kebugaran", "", R.drawable.art_sport_fitness, false),
            PictureOption("u158_s4_p1_opt1_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u158_s4_p1_opt1_4", "stasiun kereta", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u158_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "排列",
        targetPinyin = "páiliè",
        targetTranslation = "menyusun / mengatur",
        correctAnswer = "menyusun / mengatur",
        audioToSpeak = "排列",
        pictureOptions = listOf(
            PictureOption("u158_s4_p1_opt2_1", "menyusun / mengatur", "", R.drawable.art_work_clipboard, true),
            PictureOption("u158_s4_p1_opt2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u158_s4_p1_opt2_3", "mal", "", R.drawable.art_shop_mall, false),
            PictureOption("u158_s4_p1_opt2_4", "cuaca cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),

    Exercise(
        id = "u158_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s4_p1_m3_1", "秘密", "mìmì", "rahasia"),
            MatchPairItem("u158_s4_p1_m3_2", "排列", "páiliè", "menyusun / mengatur"),
            MatchPairItem("u158_s4_p1_m3_3", "水分", "shuǐfèn", "kadar air / kelembapan"),
            MatchPairItem("u158_s4_p1_m3_4", "物业", "wùyè", "manajemen properti")
        )
    ),

    Exercise(
        id = "u158_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rahasia",
        sentenceWithBlank = "秘密 (________)",
        targetHanzi = "秘密",
        targetPinyin = "mìmì",
        correctAnswer = "mimi",
        keyboardKeys = listOf("m", "i", "p", "a", "l", "e", "s", "h", "u", "f", "n", "w"),
        audioToSpeak = "秘密"
    ),

    Exercise(
        id = "u158_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyusun / mengatur",
        sentenceWithBlank = "排列 (________)",
        targetHanzi = "排列",
        targetPinyin = "páiliè",
        correctAnswer = "pailie",
        keyboardKeys = listOf("p", "a", "i", "l", "e", "m", "s", "h", "u", "f", "n", "w"),
        audioToSpeak = "排列"
    ),

    Exercise(
        id = "u158_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "保护 商业 秘密 是 每 位 员工 应尽 的 职业 责任 。",
        targetPinyin = "Bǎohù shāngyè mìmì shì měi wèi yuángōng yīngjìn de zhíyè zérèn .",
        targetTranslation = "Menjaga rahasia bisnis adalah tanggung jawab profesional setiap karyawan.",
        correctAnswer = "Bǎohù shāngyè mìmì shì měi wèi yuángōng yīngjìn de zhíyè zérèn .\n保护 商业 秘密 是 每 位 员工 应尽 的 职业 责任 。",
        options = listOf(
            "Bǎohù shāngyè mìmì shì měi wèi yuángōng yīngjìn de zhíyè zérèn .\n保护 商业 秘密 是 每 位 员工 应尽 的 职业 责任 。",
            "Wǒ hé péngyou zhōumò qù hǎibiān wán le .\n我 和 朋友 周末 去 海边 玩 了 。",
            "Zhè jiā diàn de kāfēi hé dàngāo dōu hěn xiāng .\n这 家 店 的 咖啡 和 蛋糕 都 很 香 。"
        ),
        audioToSpeak = "保护商业秘密是每位员工应尽的职业责任。"
    ),

    Exercise(
        id = "u158_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 把 参会 人员 名单 按照 字母 顺序 排列 整齐 。",
        targetPinyin = "Qǐng bǎ cānhuì rényuán míngdān ànzhào zìmǔ shùnxù páiliè zhěngqí .",
        targetTranslation = "Harap susun daftar peserta rapat dengan rapi sesuai urutan abjad.",
        correctAnswer = "Qǐng bǎ cānhuì rényuán míngdān ànzhào zìmǔ shùnxù páiliè zhěngqí .\n请 把 参会 人员 名单 按照 字母 顺序 排列 整齐 。",
        options = listOf(
            "Qǐng bǎ cānhuì rényuán míngdān ànzhào zìmǔ shùnxù páiliè zhěngqí .\n请 把 参会 人员 名单 按照 字母 顺序 排列 整齐 。",
            "Tā měitiān xiàwǔ zài cāochǎng dǎ lánqiú .\n他 每天 下午 在 操场 打 篮球 。",
            "Jīntiān wǎnshang de yuèliang yòu dà yòu yuán .\n今天 晚上 的 月亮 又 大 又 圆 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "请把参会人员名单按照字母顺序排列整齐。"
    ),

    Exercise(
        id = "u158_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kursi-kursi di aula konferensi tersusun sangat rapi dan teratur.",
        targetHanzi = "礼堂 里 的 座椅 排列 得 非常 整齐 。",
        targetPinyin = "Lǐtáng lǐ de zuòyǐ páiliè de fēicháng zhěngqí .",
        wordChips = listOf("礼堂:Lǐtáng", "里:lǐ", "的:de", "座椅:zuòyǐ", "排列:páiliè", "得:de", "非常:fēicháng", "整齐:zhěngqí", "。:."),
        correctAnswer = "礼堂,里,的,座椅,排列,得,非常,整齐,。",
        illustrationRes = 0,
        audioToSpeak = "礼堂里的座椅排列得非常整齐。"
    ),

    Exercise(
        id = "u158_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya akan menjaga rahasia ini dan tidak akan memberi tahu siapa pun.",
        targetHanzi = "我 会 替 你 保守 这 个 秘密 。",
        targetPinyin = "Wǒ huì tì nǐ bǎoshǒu zhè ge mìmì .",
        wordChips = listOf("我:Wǒ", "会:huì", "替:tì", "你:nǐ", "保守:bǎoshǒu", "这:zhè", "个:ge", "秘密:mìmì", "。:."),
        correctAnswer = "我,会,替,你,保守,这,个,秘密,。",
        audioToSpeak = "我会替你保守这个秘密。"
    ),

    Exercise(
        id = "u158_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap susun ulang berkas proyek ini berdasarkan tingkat prioritasnya.",
        targetHanzi = "请 按 重要 程度 重新 排列 任务 清单 。",
        targetPinyin = "Qǐng àn zhòngyào chéngdù chóngxīn páiliè rènwu qīngdān .",
        wordChips = listOf("请:Qǐng", "按:àn", "重要:zhòngyào", "程度:chéngdù", "重新:chóngxīn", "排列:páiliè", "任务:rènwu", "清单:qīngdān", "。:."),
        correctAnswer = "请,按,重要,程度,重新,排列,任务,清单,。",
        audioToSpeak = "请按重要程度重新排列任务清单。"
    )
)

val bab158Stage4Part2Exercises = listOf(
    Exercise(
        id = "u158_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "水分",
        targetPinyin = "shuǐfèn",
        targetTranslation = "kadar air / kelembapan",
        correctAnswer = "kadar air / kelembapan",
        audioToSpeak = "水分",
        pictureOptions = listOf(
            PictureOption("u158_s4_p2_opt1_1", "kadar air / kelembapan", "", R.drawable.art_food_water, true),
            PictureOption("u158_s4_p2_opt1_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u158_s4_p2_opt1_3", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u158_s4_p2_opt1_4", "sehat", "", R.drawable.art_med_healthy, false)
        )
    ),

    Exercise(
        id = "u158_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "物业",
        targetPinyin = "wùyè",
        targetTranslation = "manajemen properti",
        correctAnswer = "manajemen properti",
        audioToSpeak = "物业",
        pictureOptions = listOf(
            PictureOption("u158_s4_p2_opt2_1", "manajemen properti", "", R.drawable.art_fam_home, true),
            PictureOption("u158_s4_p2_opt2_2", "dingin", "", R.drawable.art_weather_cold, false),
            PictureOption("u158_s4_p2_opt2_3", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u158_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u158_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u158_s4_p2_m3_1", "水分", "shuǐfèn", "kadar air / kelembapan"),
            MatchPairItem("u158_s4_p2_m3_2", "物业", "wùyè", "manajemen properti"),
            MatchPairItem("u158_s4_p2_m3_3", "秘密", "mìmì", "rahasia"),
            MatchPairItem("u158_s4_p2_m3_4", "排列", "páiliè", "menyusun / mengatur")
        )
    ),

    Exercise(
        id = "u158_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kadar air / kelembapan",
        sentenceWithBlank = "水分 (________)",
        targetHanzi = "水分",
        targetPinyin = "shuǐfèn",
        correctAnswer = "shuifen",
        keyboardKeys = listOf("s", "h", "u", "i", "f", "e", "n", "w", "y", "m", "p", "a"),
        audioToSpeak = "水分"
    ),

    Exercise(
        id = "u158_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "manajemen properti",
        sentenceWithBlank = "物业 (________)",
        targetHanzi = "物业",
        targetPinyin = "wùyè",
        correctAnswer = "wuye",
        keyboardKeys = listOf("w", "u", "y", "e", "s", "h", "i", "f", "n", "m", "p", "a"),
        audioToSpeak = "物业"
    ),

    Exercise(
        id = "u158_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 份 数据 报告 真实 可靠 ， 没有 任何 虚假 水分 。",
        targetPinyin = "Zhè fèn shùjù bàogào zhēnshí kěkào , méiyǒu rènhé xūjiǎ shuǐfèn .",
        targetTranslation = "Laporan data ini jujur dan andal, tanpa sedikit pun unsur yang dibesar-besarkan.",
        correctAnswer = "Zhè fèn shùjù bàogào zhēnshí kěkào , méiyǒu rènhé xūjiǎ shuǐfèn .\n这 份 数据 报告 真实 可靠 ， 没有 任何 虚假 水分 。",
        options = listOf(
            "Zhè fèn shùjù bàogào zhēnshí kěkào , méiyǒu rènhé xūjiǎ shuǐfèn .\n这 份 数据 报告 真实 可靠 ， 没有 任何 虚假 水分 。",
            "Tā zuótiān zài túshūguǎn jiè le sān běn xiǎoshuō .\n他 昨天 在 图书馆 借 了 三 本 小说 。",
            "Wǒmen jīntiān zhōngwǔ yìqǐ qù chī huǒguō ba .\n我们 今天 中午 一起 去 吃 火锅 吧 。"
        ),
        audioToSpeak = "这份数据报告真实可靠，没有任何虚假水分。"
    ),

    Exercise(
        id = "u158_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "写字楼 的 物业 管理 团队 服务 非常 周到 及时 。",
        targetPinyin = "Xiězìlóu de wùyè guǎnlǐ tuánduì fúwù fēicháng zhōudào jíshí .",
        targetTranslation = "Tim manajemen properti gedung perkantoran ini layanannya sangat teliti dan sigap.",
        correctAnswer = "Xiězìlóu de wùyè guǎnlǐ tuánduì fúwù fēicháng zhōudào jíshí .\n写字楼 的 物业 管理 团队 服务 非常 周到 及时 。",
        options = listOf(
            "Xiězìlóu de wùyè guǎnlǐ tuánduì fúwù fēicháng zhōudào jíshí .\n写字楼 的 物业 管理 团队 服务 非常 周到 及时 。",
            "Xiàtiān de bàngwǎn qù hébiān sànbù hěn liángkuai .\n夏天 的 傍晚 去 河边 散步 很 凉快 。",
            "Tā mǎi le yì zhāng míngtiān qù Shànghǎi de huǒchēpiào .\n他 买 了 一 张 明天 去 上海 的 火车票 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "写字楼的物业管理团队服务非常周到及时。"
    ),

    Exercise(
        id = "u158_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buah-buahan segar memiliki kadar air tinggi yang baik untuk tubuh.",
        targetHanzi = "新鲜 水果 含有 丰富 的 水分 。",
        targetPinyin = "Xīnxiān shuǐguǒ hányǒu fēngfù de shuǐfèn .",
        wordChips = listOf("新鲜:Xīnxiān", "水果:shuǐguǒ", "含有:hányǒu", "丰富:fēngfù", "的:de", "水分:shuǐfèn", "。:."),
        correctAnswer = "新鲜,水果,含有,丰富,的,水分,。",
        illustrationRes = 0,
        audioToSpeak = "新鲜水果含有丰富的水分。"
    ),

    Exercise(
        id = "u158_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di musim panas kita perlu segera menambah asupan air setelah berolahraga.",
        targetHanzi = "夏天 运动 后 要 及时 补充 水分 。",
        targetPinyin = "Xiàtiān yùndòng hòu yào jíshí bǔchōng shuǐfèn .",
        wordChips = listOf("夏天:Xiàtiān", "运动:yùndòng", "后:hòu", "要:yào", "及时:jíshí", "补充:bǔchōng", "水分:shuǐfèn", "。:."),
        correctAnswer = "夏天,运动,后,要,及时,补充,水分,。",
        audioToSpeak = "夏天运动后要及时补充水分。"
    ),

    Exercise(
        id = "u158_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika lampu koridor rusak, silakan hubungi kantor manajemen properti gedung.",
        targetHanzi = "走廊 灯光 故障 请 联系 大楼 物业 。",
        targetPinyin = "Zǒuláng dēngguāng gùzhàng qǐng liánxì dàlóu wùyè .",
        wordChips = listOf("走廊:Zǒuláng", "灯光:dēngguāng", "故障:gùzhàng", "请:qǐng", "联系:liánxì", "大楼:dàlóu", "物业:wùyè", "。:."),
        correctAnswer = "走廊,灯光,故障,请,联系,大楼,物业,。",
        audioToSpeak = "走廊灯光故障请联系大楼物业。"
    )
)
