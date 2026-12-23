package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab149Stage4Part1Exercises = listOf(
    Exercise(
        id = "u149_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理论",
        targetPinyin = "lǐlùn",
        targetTranslation = "teori",
        correctAnswer = "teori",
        audioToSpeak = "理论",
        pictureOptions = listOf(
            PictureOption("u149_s4_p1_opt1_1", "teori", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u149_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u149_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u149_s4_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u149_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Belajar tidak boleh hanya berhenti di teori, tetapi harus dipraktikkan langsung.",
        targetHanzi = "学习 要 把 理论 与 实践 结合 起来 。",
        targetPinyin = "Xuéxí yào bǎ lǐlùn yǔ shíjiàn jiéhé qǐlái .",
        wordChips = listOf("学习:Xuéxí", "要:yào", "把:bǎ", "理论:lǐlùn", "与:yǔ", "实践:shíjiàn", "结合:jiéhé", "起来:qǐlái", "。:."),
        correctAnswer = "学习,要,把,理论,与,实践,结合,起来,。",
        audioToSpeak = "学习要把理论与实践结合起来。"
    ),

    Exercise(
        id = "u149_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s4_p1_m3_1", "理论", "lǐlùn", "teori"),
            MatchPairItem("u149_s4_p1_m3_2", "逻辑", "luójí", "logika"),
            MatchPairItem("u149_s4_p1_m3_3", "明显", "míngxiǎn", "jelas / mencolok"),
            MatchPairItem("u149_s4_p1_m3_4", "原", "yuán", "asli / semula")
        )
    ),

    Exercise(
        id = "u149_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "teori",
        sentenceWithBlank = "理论 (________)",
        targetHanzi = "理论",
        targetPinyin = "lǐlùn",
        correctAnswer = "lilun",
        keyboardKeys = listOf("l", "i", "u", "n", "o", "j", "m", "g", "x", "a", "y", "e"),
        audioToSpeak = "理论"
    ),

    Exercise(
        id = "u149_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Alur logika argumennya sangat ketat sehingga sulit dibantah siapa pun.",
        targetHanzi = "他 的 论证 逻辑 严密 ， 令人 信服 。",
        targetPinyin = "Tā de lùnzhèng luójí yánmì , lìngrén xìnfú .",
        wordChips = listOf("他:Tā", "的:de", "论证:lùnzhèng", "逻辑:luójí", "严密:yánmì", "，:,", "令人:lìngrén", "信服:xìnfú", "。:."),
        correctAnswer = "他,的,论证,逻辑,严密,，,令人,信服,。",
        illustrationRes = 0,
        audioToSpeak = "他的论证逻辑严密，令人信服。"
    ),

    Exercise(
        id = "u149_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 项 新 理论 为 现代 物理学 奠定 了 坚实 基础 。",
        targetPinyin = "Zhè xiàng xīn lǐlùn wèi xiàndài wùlǐxué diàndìng le jiānshí jīchǔ .",
        targetTranslation = "Teori baru ini meletakkan fondasi kokoh bagi ilmu fisika modern.",
        correctAnswer = "Zhè xiàng xīn lǐlùn wèi xiàndài wùlǐxué diàndìng le jiānshí jīchǔ .\n这 项 新 理论 为 现代 物理学 奠定 了 坚实 基础 。",
        options = listOf(
            "Zhè xiàng xīn lǐlùn wèi xiàndài wùlǐxué diàndìng le jiānshí jīchǔ .\n这 项 新 理论 为 现代 物理学 奠定 了 坚实 基础 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "这项新理论为现代物理学奠定了坚实基础。"
    ),

    Exercise(
        id = "u149_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "逻辑",
        targetPinyin = "luójí",
        targetTranslation = "logika",
        correctAnswer = "logika",
        audioToSpeak = "逻辑",
        pictureOptions = listOf(
            PictureOption("u149_s4_p1_opt7_1", "logika", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u149_s4_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u149_s4_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u149_s4_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u149_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "logika",
        sentenceWithBlank = "逻辑 (________)",
        targetHanzi = "逻辑",
        targetPinyin = "luójí",
        correctAnswer = "luoji",
        keyboardKeys = listOf("l", "u", "o", "j", "i", "n", "m", "g", "x", "a", "y", "e"),
        audioToSpeak = "逻辑"
    ),

    Exercise(
        id = "u149_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berpikir sesuai logika membuat pemecahan masalah menjadi jauh lebih tertata.",
        targetHanzi = "按照 逻辑 思考 让 解决 问题 更 有 条理 。",
        targetPinyin = "Ànzhào luójí sīkǎo ràng jiějué wèntí gèng yǒu tiáolǐ .",
        wordChips = listOf("按照:Ànzhào", "逻辑:luójí", "思考:sīkǎo", "让:ràng", "解决:jiějué", "问题:wèntí", "更:gèng", "有:yǒu", "条理:tiáolǐ", "。:."),
        correctAnswer = "按照,逻辑,思考,让,解决,问题,更,有,条理,。",
        audioToSpeak = "按照逻辑思考让解决问题更有条理。"
    ),

    Exercise(
        id = "u149_s4_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 段 推理 缺乏 严密 逻辑 ， 很难 站 得 住 脚 。",
        targetPinyin = "Zhè duàn tuīlǐ quēfá yánmì luójí , hěnnán zhàn de zhù jiǎo .",
        targetTranslation = "Penalaran ini kurang memiliki logika ketat sehingga sulit dipertahankan.",
        correctAnswer = "Zhè duàn tuīlǐ quēfá yánmì luójí , hěnnán zhàn de zhù jiǎo .\n这 段 推理 缺乏 严密 逻辑 ， 很难 站 得 住 脚 。",
        options = listOf(
            "Zhè duàn tuīlǐ quēfá yánmì luójí , hěnnán zhàn de zhù jiǎo .\n这 段 推理 缺乏 严密 逻辑 ， 很难 站 得 住 脚 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "这段推理缺乏严密逻辑，很难站得住脚。"
    )
)

val bab149Stage4Part2Exercises = listOf(
    Exercise(
        id = "u149_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明显",
        targetPinyin = "míngxiǎn",
        targetTranslation = "jelas / mencolok",
        correctAnswer = "jelas / mencolok",
        audioToSpeak = "明显",
        pictureOptions = listOf(
            PictureOption("u149_s4_p2_opt1_1", "jelas / mencolok", "", R.drawable.art_sun_morning, true),
            PictureOption("u149_s4_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u149_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u149_s4_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u149_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah berlatih rutin selama tiga bulan, kemajuan bahasa Mandarinnya sangat jelas.",
        targetHanzi = "坚持 练习 三 个 月 后 ， 进步 非常 明显 。",
        targetPinyin = "Jiānchí liànxí sān ge yuè hòu , jìnbù fēicháng míngxiǎn .",
        wordChips = listOf("坚持:Jiānchí", "练习:liànxí", "三:sān", "个:ge", "月:yuè", "后:hòu", "，:,", "进步:jìnbù", "非常:fēicháng", "明显:míngxiǎn", "。:."),
        correctAnswer = "坚持,练习,三,个,月,后,，,进步,非常,明显,。",
        audioToSpeak = "坚持练习三个月后，进步非常明显。"
    ),

    Exercise(
        id = "u149_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u149_s4_p2_m3_1", "明显", "míngxiǎn", "jelas / mencolok"),
            MatchPairItem("u149_s4_p2_m3_2", "原", "yuán", "asli / semula"),
            MatchPairItem("u149_s4_p2_m3_3", "理论", "lǐlùn", "teori"),
            MatchPairItem("u149_s4_p2_m3_4", "逻辑", "luójí", "logika")
        )
    ),

    Exercise(
        id = "u149_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jelas / mencolok",
        sentenceWithBlank = "明显 (________)",
        targetHanzi = "明显",
        targetPinyin = "míngxiǎn",
        correctAnswer = "mingxian",
        keyboardKeys = listOf("m", "i", "n", "g", "x", "a", "y", "u", "l", "o", "j", "e"),
        audioToSpeak = "明显"
    ),

    Exercise(
        id = "u149_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karena perubahan cuaca, kegiatan luar ruangan tetap sesuai rencana semula atau ditunda.",
        targetHanzi = "我们 按 原 计划 在 上午 九 点 出发 。",
        targetPinyin = "Wǒmen àn yuán jìhuà zài shàngwǔ jiǔ diǎn chūfā .",
        wordChips = listOf("我们:Wǒmen", "按:àn", "原:yuán", "计划:jìhuà", "在:zài", "上午:shàngwǔ", "九:jiǔ", "点:diǎn", "出发:chūfā", "。:."),
        correctAnswer = "我们,按,原,计划,在,上午,九,点,出发,。",
        illustrationRes = 0,
        audioToSpeak = "我们按原计划在上午九点出发。"
    ),

    Exercise(
        id = "u149_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "两 种 方案 相比 ， 第 二 种 的 优势 更加 明显 。",
        targetPinyin = "Liǎng zhǒng fāng'àn xiāngbǐ , dì èr zhǒng de yōushì gèngjiā míngxiǎn .",
        targetTranslation = "Dibandingkan dua rencana, keunggulan rencana kedua jauh lebih jelas.",
        correctAnswer = "Liǎng zhǒng fāng'àn xiāngbǐ , dì èr zhǒng de yōushì gèngjiā míngxiǎn .\n两 种 方案 相比 ， 第 二 种 的 优势 更加 明显 。",
        options = listOf(
            "Liǎng zhǒng fāng'àn xiāngbǐ , dì èr zhǒng de yōushì gèngjiā míngxiǎn .\n两 种 方案 相比 ， 第 二 种 的 优势 更加 明显 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "两种方案相比，第二种的优势更加明显。"
    ),

    Exercise(
        id = "u149_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原",
        targetPinyin = "yuán",
        targetTranslation = "asli / semula",
        correctAnswer = "asli / semula",
        audioToSpeak = "原",
        pictureOptions = listOf(
            PictureOption("u149_s4_p2_opt7_1", "asli / semula", "", R.drawable.art_edu_notebook, true),
            PictureOption("u149_s4_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u149_s4_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u149_s4_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u149_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asli / semula",
        sentenceWithBlank = "原 (________)",
        targetHanzi = "原",
        targetPinyin = "yuán",
        correctAnswer = "yuan",
        keyboardKeys = listOf("y", "u", "a", "n", "m", "i", "g", "x", "l", "o", "j", "e"),
        audioToSpeak = "原"
    ),

    Exercise(
        id = "u149_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah selesai membaca, tolong kembalikan buku ke posisi aslinya di rak.",
        targetHanzi = "看 完 书 请 放 回 原 位置 。",
        targetPinyin = "Kàn wán shū qǐng fàng huí yuán wèizhi .",
        wordChips = listOf("看:Kàn", "完:wán", "书:shū", "请:qǐng", "放:fàng", "回:huí", "原:yuán", "位置:wèizhi", "。:."),
        correctAnswer = "看,完,书,请,放,回,原,位置,。",
        audioToSpeak = "看完书请放回原位置。"
    ),

    Exercise(
        id = "u149_s4_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "修改 之后 的 论文 比 原 稿 逻辑 更加 清晰 明显 。",
        targetPinyin = "Xiūgǎi zhīhòu de lùnwén bǐ yuán gǎo luójí gèngjiā qīngxī míngxiǎn .",
        targetTranslation = "Makalah setelah revisi memiliki logika jauh lebih jelas dibandingkan naskah aslinya.",
        correctAnswer = "Xiūgǎi zhīhòu de lùnwén bǐ yuán gǎo luójí gèngjiā qīngxī míngxiǎn .\n修改 之后 的 论文 比 原 稿 逻辑 更加 清晰 明显 。",
        options = listOf(
            "Xiūgǎi zhīhòu de lùnwén bǐ yuán gǎo luójí gèngjiā qīngxī míngxiǎn .\n修改 之后 的 论文 比 原 稿 逻辑 更加 清晰 明显 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "修改之后的论文比原稿逻辑更加清晰明显。"
    )
)
