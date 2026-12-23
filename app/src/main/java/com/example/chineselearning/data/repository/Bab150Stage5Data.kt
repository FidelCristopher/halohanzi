package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab150Stage5Part1Exercises = listOf(
    Exercise(
        id = "u150_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "想念",
        targetPinyin = "xiǎngniàn",
        targetTranslation = "merindukan",
        correctAnswer = "merindukan",
        audioToSpeak = "想念",
        pictureOptions = listOf(
            PictureOption("u150_s5_p1_opt1_1", "merindukan", "", R.drawable.art_fam_home, true),
            PictureOption("u150_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u150_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u150_s5_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u150_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kuliah di luar negeri membuatnya sangat merindukan masakan ibu di kampung halaman.",
        targetHanzi = "在 国外 留学 时 ， 他 非常 想念 家人 。",
        targetPinyin = "Zài guówài liúxué shí , tā fēicháng xiǎngniàn jiārén .",
        wordChips = listOf("在:Zài", "国外:guówài", "留学:liúxué", "时:shí", "，:,", "他:tā", "非常:fēicháng", "想念:xiǎngniàn", "家人:jiārén", "。:."),
        correctAnswer = "在,国外,留学,时,，,他,非常,想念,家人,。",
        audioToSpeak = "在国外留学时，他非常想念家人。"
    ),

    Exercise(
        id = "u150_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u150_s5_p1_m3_1", "想念", "xiǎngniàn", "merindukan"),
            MatchPairItem("u150_s5_p1_m3_2", "想象", "xiǎngxiàng", "membayangkan"),
            MatchPairItem("u150_s5_p1_m3_3", "询问", "xúnwèn", "menanyakan"),
            MatchPairItem("u150_s5_p1_m3_4", "窄", "zhǎi", "sempit")
        )
    ),

    Exercise(
        id = "u150_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merindukan",
        sentenceWithBlank = "想念 (________)",
        targetHanzi = "想念",
        targetPinyin = "xiǎngniàn",
        correctAnswer = "xiangnian",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "u", "w", "e", "z", "h", "o", "s"),
        audioToSpeak = "想念"
    ),

    Exercise(
        id = "u150_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Daya imajinasi anak-anak sangat kaya dan penuh kejutan yang indah.",
        targetHanzi = "孩子 们 的 想象 力 非常 丰富 有趣 。",
        targetPinyin = "Háizi men de xiǎngxiàng lì fēicháng fēngfù yǒuqù .",
        wordChips = listOf("孩子:Háizi", "们:men", "的:de", "想象:xiǎngxiàng", "力:lì", "非常:fēicháng", "丰富:fēngfù", "有趣:yǒuqù", "。:."),
        correctAnswer = "孩子,们,的,想象,力,非常,丰富,有趣,。",
        illustrationRes = 0,
        audioToSpeak = "孩子们的想象力非常丰富有趣。"
    ),

    Exercise(
        id = "u150_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每 逢 佳节 ， 漂泊 在外 的 游子 格外 想念 家乡 。",
        targetPinyin = "Měi féng jiājié , piāobó zàiwài de yóuzǐ géwài xiǎngniàn jiāxiāng .",
        targetTranslation = "Setiap menjelang hari raya, perantau di negeri orang sangat merindukan kampung halaman.",
        correctAnswer = "Měi féng jiājié , piāobó zàiwài de yóuzǐ géwài xiǎngniàn jiāxiāng .\n每 逢 佳节 ， 漂泊 在外 的 游子 格外 想念 家乡 。",
        options = listOf(
            "Měi féng jiājié , piāobó zàiwài de yóuzǐ géwài xiǎngniàn jiāxiāng .\n每 逢 佳节 ， 漂泊 在外 的 游子 格外 想念 家乡 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "每逢佳节，漂泊在外的游子格外想念家乡。"
    ),

    Exercise(
        id = "u150_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "想象",
        targetPinyin = "xiǎngxiàng",
        targetTranslation = "membayangkan",
        correctAnswer = "membayangkan",
        audioToSpeak = "想象",
        pictureOptions = listOf(
            PictureOption("u150_s5_p1_opt7_1", "membayangkan", "", R.drawable.art_gram_future, true),
            PictureOption("u150_s5_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u150_s5_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u150_s5_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u150_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membayangkan",
        sentenceWithBlank = "想象 (________)",
        targetHanzi = "想象",
        targetPinyin = "xiǎngxiàng",
        correctAnswer = "xiangxiang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "u", "w", "e", "z", "h", "o", "s"),
        audioToSpeak = "想象"
    ),

    Exercise(
        id = "u150_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sulit membayangkan seperti apa kehidupan sehari-hari tanpa internet saat ini.",
        targetHanzi = "很难 想象 没有 互联网 的 现代 生活 。",
        targetPinyin = "Hěnnán xiǎngxiàng méiyǒu hùliánwǎng de xiàndài shēnghuó .",
        wordChips = listOf("很难:Hěnnán", "想象:xiǎngxiàng", "没有:méiyǒu", "互联网:hùliánwǎng", "的:de", "现代:xiàndài", "生活:shēnghuó", "。:."),
        correctAnswer = "很难,想象,没有,互联网,的,现代,生活,。",
        audioToSpeak = "很难想象没有互联网的现代生活。"
    ),

    Exercise(
        id = "u150_s5_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 个 创意 作品 的 精妙 程度 超出 了 我们 的 想象 。",
        targetPinyin = "Zhè ge chuàngyì zuòpǐn de jīngmiào chéngdù chāochū le wǒmen de xiǎngxiàng .",
        targetTranslation = "Tingkat kecemerlangan karya kreatif ini melampaui bayangan kami.",
        correctAnswer = "Zhè ge chuàngyì zuòpǐn de jīngmiào chéngdù chāochū le wǒmen de xiǎngxiàng .\n这 个 创意 作品 的 精妙 程度 超出 了 我们 的 想象 。",
        options = listOf(
            "Zhè ge chuàngyì zuòpǐn de jīngmiào chéngdù chāochū le wǒmen de xiǎngxiàng .\n这 个 创意 作品 的 精妙 程度 超出 了 我们 的 想象 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这个创意作品的精妙程度超出了我们的想象。"
    )
)

val bab150Stage5Part2Exercises = listOf(
    Exercise(
        id = "u150_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "询问",
        targetPinyin = "xúnwèn",
        targetTranslation = "menanyakan",
        correctAnswer = "menanyakan",
        audioToSpeak = "询问",
        pictureOptions = listOf(
            PictureOption("u150_s5_p2_opt1_1", "menanyakan", "", R.drawable.art_log_question, true),
            PictureOption("u150_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u150_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u150_s5_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u150_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika ada pertanyaan soal pendaftaran, silakan menanyakan langsung kepada petugas.",
        targetHanzi = "有 疑问 请 直接 向 工作人员 询问 。",
        targetPinyin = "Yǒu yíwèn qǐng zhíjiē xiàng gōngzuòrényuán xúnwèn .",
        wordChips = listOf("有:Yǒu", "疑问:yíwèn", "请:qǐng", "直接:zhíjiē", "向:xiàng", "工作人员:gōngzuòrényuán", "询问:xúnwèn", "。:."),
        correctAnswer = "有,疑问,请,直接,向,工作人员,询问,。",
        audioToSpeak = "有疑问请直接向工作人员询问。"
    ),

    Exercise(
        id = "u150_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u150_s5_p2_m3_1", "询问", "xúnwèn", "menanyakan"),
            MatchPairItem("u150_s5_p2_m3_2", "窄", "zhǎi", "sempit"),
            MatchPairItem("u150_s5_p2_m3_3", "想念", "xiǎngniàn", "merindukan"),
            MatchPairItem("u150_s5_p2_m3_4", "想象", "xiǎngxiàng", "membayangkan")
        )
    ),

    Exercise(
        id = "u150_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menanyakan",
        sentenceWithBlank = "询问 (________)",
        targetHanzi = "询问",
        targetPinyin = "xúnwèn",
        correctAnswer = "xunwen",
        keyboardKeys = listOf("x", "u", "n", "w", "e", "z", "h", "a", "i", "g", "o", "s"),
        audioToSpeak = "询问"
    ),

    Exercise(
        id = "u150_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Gang kuno ini terlalu sempit sehingga mobil besar tidak dapat melewatinya.",
        targetHanzi = "这 条 老 巷子 太 窄 ， 大车 进 不 去 。",
        targetPinyin = "Zhè tiáo lǎo xiàngzi tài zhǎi , dàchē jìn bú qù .",
        wordChips = listOf("这:Zhè", "条:tiáo", "老:lǎo", "巷子:xiàngzi", "太:tài", "窄:zhǎi", "，:,", "大车:dàchē", "进:jìn", "不:bù", "去:qù", "。:."),
        correctAnswer = "这,条,老,巷子,太,窄,，,大车,进,不,去,。",
        illustrationRes = 0,
        audioToSpeak = "这条老巷子太窄，大车进不去。"
    ),

    Exercise(
        id = "u150_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 礼貌 地 询问 了 展览 开放 时间 和 购票 方式 。",
        targetPinyin = "Tā lǐmào de xúnwèn le zhǎnlǎn kāifàng shíjiān hé gòupiào fāngshì .",
        targetTranslation = "Dia menanyakan dengan sopan jam buka pameran dan cara pembelian tiket.",
        correctAnswer = "Tā lǐmào de xúnwèn le zhǎnlǎn kāifàng shíjiān hé gòupiào fāngshì .\n她 礼貌 地 询问 了 展览 开放 时间 和 购票 方式 。",
        options = listOf(
            "Tā lǐmào de xúnwèn le zhǎnlǎn kāifàng shíjiān hé gòupiào fāngshì .\n她 礼貌 地 询问 了 展览 开放 时间 和 购票 方式 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "她礼貌地询问了展览开放时间和购票方式。"
    ),

    Exercise(
        id = "u150_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "窄",
        targetPinyin = "zhǎi",
        targetTranslation = "sempit",
        correctAnswer = "sempit",
        audioToSpeak = "窄",
        pictureOptions = listOf(
            PictureOption("u150_s5_p2_opt7_1", "sempit", "", R.drawable.art_pos_in, true),
            PictureOption("u150_s5_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u150_s5_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u150_s5_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u150_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sempit",
        sentenceWithBlank = "窄 (________)",
        targetHanzi = "窄",
        targetPinyin = "zhǎi",
        correctAnswer = "zhai",
        keyboardKeys = listOf("z", "h", "a", "i", "x", "u", "n", "w", "e", "g", "o", "s"),
        audioToSpeak = "窄"
    ),

    Exercise(
        id = "u150_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan biarkan sudut pandang yang sempit membatasi kreativitas dan imajinasimu.",
        targetHanzi = "别 让 眼界 变 窄 限制 了 创造力 。",
        targetPinyin = "Bié ràng yǎnjiè biàn zhǎi xiànzhì le chuàngzàolì .",
        wordChips = listOf("别:Bié", "让:ràng", "眼界:yǎnjiè", "变:biàn", "窄:zhǎi", "限制:xiànzhì", "了:le", "创造力:chuàngzàolì", "。:."),
        correctAnswer = "别,让,眼界,变,窄,限制,了,创造力,。",
        audioToSpeak = "别让眼界变窄限制了创造力。"
    ),

    Exercise(
        id = "u150_s5_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "善于 询问 与 敢于 想象 是 激发 创新 思维 的 钥匙 。",
        targetPinyin = "Shànyú xúnwèn yǔ gǎnyú xiǎngxiàng shì jīfā chuàngxīn sīwéi de yàoshi .",
        targetTranslation = "Pandai bertanya dan berani berimajinasi adalah kunci memicu pola pikir inovatif.",
        correctAnswer = "Shànyú xúnwèn yǔ gǎnyú xiǎngxiàng shì jīfā chuàngxīn sīwéi de yàoshi .\n善于 询问 与 敢于 想象 是 激发 创新 思维 的 钥匙 。",
        options = listOf(
            "Shànyú xúnwèn yǔ gǎnyú xiǎngxiàng shì jīfā chuàngxīn sīwéi de yàoshi .\n善于 询问 与 敢于 想象 是 激发 创新 思维 的 钥匙 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "善于询问与敢于想象是激发创新思维的钥匙。"
    )
)
