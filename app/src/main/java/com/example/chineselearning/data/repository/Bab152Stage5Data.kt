package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab152Stage5Part1Exercises = listOf(
    Exercise(
        id = "u152_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学科",
        targetPinyin = "xuékē",
        targetTranslation = "disiplin ilmu / mata pelajaran",
        correctAnswer = "disiplin ilmu / mata pelajaran",
        audioToSpeak = "学科",
        pictureOptions = listOf(
            PictureOption("u152_s5_p1_opt1_1", "disiplin ilmu / mata pelajaran", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u152_s5_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u152_s5_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u152_s5_p1_opt1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u152_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ilmu pengetahuan modern semakin menekankan perpaduan dan kolaborasi lintas disiplin ilmu.",
        targetHanzi = "现代 科学 越来越 重视 跨 学科 融合 。",
        targetPinyin = "Xiàndài kēxué yuèláiyuè zhòngshì kuà xuékē rónghé .",
        wordChips = listOf("现代:Xiàndài", "科学:kēxué", "越来越:yuèláiyuè", "重视:zhòngshì", "跨:kuà", "学科:xuékē", "融合:rónghé", "。:."),
        correctAnswer = "现代,科学,越来越,重视,跨,学科,融合,。",
        audioToSpeak = "现代科学越来越重视跨学科融合。"
    ),

    Exercise(
        id = "u152_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s5_p1_m3_1", "学科", "xuékē", "disiplin ilmu"),
            MatchPairItem("u152_s5_p1_m3_2", "学历", "xuélì", "latar pendidikan"),
            MatchPairItem("u152_s5_p1_m3_3", "展现", "zhǎnxiàn", "menampilkan"),
            MatchPairItem("u152_s5_p1_m3_4", "最初", "zuìchū", "pada awalnya")
        )
    ),

    Exercise(
        id = "u152_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "disiplin ilmu / mata pelajaran",
        sentenceWithBlank = "学科 (________)",
        targetHanzi = "学科",
        targetPinyin = "xuékē",
        correctAnswer = "xueke",
        keyboardKeys = listOf("x", "u", "e", "k", "l", "i", "z", "h", "a", "n", "c", "o"),
        audioToSpeak = "学科"
    ),

    Exercise(
        id = "u152_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selain melihat latar pendidikan, perusahaan juga sangat menghargai kemampuan praktik.",
        targetHanzi = "公司 除了 看 学历 ， 更 看重 实际 能力 。",
        targetPinyin = "Gōngsī chúle kàn xuélì , gèng kànzhòng shíjì nénglì .",
        wordChips = listOf("公司:Gōngsī", "除了:chúle", "看:kàn", "学历:xuélì", "，:,", "更:gèng", "看重:kànzhòng", "实际:shíjì", "能力:nénglì", "。:."),
        correctAnswer = "公司,除了,看,学历,，,更,看重,实际,能力,。",
        illustrationRes = 0,
        audioToSpeak = "公司除了看学历，更看重实际能力。"
    ),

    Exercise(
        id = "u152_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "数学 是 许多 自然 科学 学科 的 共同 基础 。",
        targetPinyin = "Shùxué shì xǔduō zìrán kēxué xuékē de gòngtóng jīchǔ .",
        targetTranslation = "Matematika adalah fondasi bersama bagi banyak disiplin ilmu pengetahuan alam.",
        correctAnswer = "Shùxué shì xǔduō zìrán kēxué xuékē de gòngtóng jīchǔ .\n数学 是 许多 自然 科学 学科 的 共同 基础 。",
        options = listOf(
            "Shùxué shì xǔduō zìrán kēxué xuékē de gòngtóng jīchǔ .\n数学 是 许多 自然 科学 学科 的 共同 基础 。",
            "Tā měitiān zǎoshang qù gōngyuán pǎobù duànliàn .\n他 每天 早上 去 公园 跑步 锻炼 。",
            "Wǒmen wǎnshang yìqǐ qù chāoshì mǎi shuǐguǒ .\n我们 晚上 一起 去 超市 买 水果 。"
        ),
        audioToSpeak = "数学是许多自然科学学科的共同基础。"
    ),

    Exercise(
        id = "u152_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "学历",
        targetPinyin = "xuélì",
        targetTranslation = "latar pendidikan",
        correctAnswer = "latar pendidikan",
        audioToSpeak = "学历",
        pictureOptions = listOf(
            PictureOption("u152_s5_p1_opt7_1", "latar pendidikan", "", R.drawable.art_edu_school, true),
            PictureOption("u152_s5_p1_opt7_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u152_s5_p1_opt7_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u152_s5_p1_opt7_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u152_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "latar pendidikan",
        sentenceWithBlank = "学历 (________)",
        targetHanzi = "学历",
        targetPinyin = "xuélì",
        correctAnswer = "xueli",
        keyboardKeys = listOf("x", "u", "e", "l", "i", "k", "z", "h", "a", "n", "c", "o"),
        audioToSpeak = "学历"
    ),

    Exercise(
        id = "u152_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Posisi peneliti ini mensyaratkan pelamar memiliki latar pendidikan magister ke atas.",
        targetHanzi = "这 个 岗位 要求 硕士 及 以上 学历 。",
        targetPinyin = "Zhè ge gǎngwèi yāoqiú shuòshì jí yǐshàng xuélì .",
        wordChips = listOf("这:Zhè", "个:ge", "岗位:gǎngwèi", "要求:yāoqiú", "硕士:shuòshì", "及:jí", "以上:yǐshàng", "学历:xuélì", "。:."),
        correctAnswer = "这,个,岗位,要求,硕士,及,以上,学历,。",
        audioToSpeak = "这个岗位要求硕士及以上学历。"
    ),

    Exercise(
        id = "u152_s5_p1_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "高 学历 只是 起点 ， 终身 学习 才 能 持续 成长 。",
        targetPinyin = "Gāo xuélì zhǐshì qǐdiǎn , zhōngshēn xuéxí cái néng chíxù chéngzhǎng .",
        targetTranslation = "Latar pendidikan tinggi hanyalah titik awal, belajar sepanjang hayatlah yang membuat terus berkembang.",
        correctAnswer = "Gāo xuélì zhǐshì qǐdiǎn , zhōngshēn xuéxí cái néng chíxù chéngzhǎng .\n高 学历 只是 起点 ， 终身 学习 才 能 持续 成长 。",
        options = listOf(
            "Gāo xuélì zhǐshì qǐdiǎn , zhōngshēn xuéxí cái néng chíxù chéngzhǎng .\n高 学历 只是 起点 ， 终身 学习 才 能 持续 成长 。",
            "Jīntiān tiānqì hěn hǎo ， wǒmen qù páshān ba .\n今天 天气 很 好 ， 我们 去 爬山 吧 。",
            "Zhè jiā cāntīng de miàntiáo fēicháng hǎochī .\n这 家 餐厅 的 面条 非常 好吃 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "高学历只是起点，终身学习才能持续成长。"
    )
)

val bab152Stage5Part2Exercises = listOf(
    Exercise(
        id = "u152_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "展现",
        targetPinyin = "zhǎnxiàn",
        targetTranslation = "menampilkan / menampakkan",
        correctAnswer = "menampilkan / menampakkan",
        audioToSpeak = "展现",
        pictureOptions = listOf(
            PictureOption("u152_s5_p2_opt1_1", "menampilkan / menampakkan", "", R.drawable.art_hobby_painting, true),
            PictureOption("u152_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u152_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u152_s5_p2_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u152_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pameran sains tahun ini menampilkan pesona inovasi teknologi masa depan secara hidup.",
        targetHanzi = "科技 展 生动 展现 了 未来 创新 魅力 。",
        targetPinyin = "Kējì zhǎn shēngdòng zhǎnxiàn le wèilái chuàngxīn mèilì .",
        wordChips = listOf("科技:Kējì", "展:zhǎn", "生动:shēngdòng", "展现:zhǎnxiàn", "了:le", "未来:wèilái", "创新:chuàngxīn", "魅力:mèilì", "。:."),
        correctAnswer = "科技,展,生动,展现,了,未来,创新,魅力,。",
        audioToSpeak = "科技展生动展现了未来创新魅力。"
    ),

    Exercise(
        id = "u152_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u152_s5_p2_m3_1", "展现", "zhǎnxiàn", "menampilkan"),
            MatchPairItem("u152_s5_p2_m3_2", "最初", "zuìchū", "pada awalnya"),
            MatchPairItem("u152_s5_p2_m3_3", "学科", "xuékē", "disiplin ilmu"),
            MatchPairItem("u152_s5_p2_m3_4", "学历", "xuélì", "latar pendidikan")
        )
    ),

    Exercise(
        id = "u152_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menampilkan / menampakkan",
        sentenceWithBlank = "展现 (________)",
        targetHanzi = "展现",
        targetPinyin = "zhǎnxiàn",
        correctAnswer = "zhanxian",
        keyboardKeys = listOf("z", "h", "a", "n", "x", "i", "u", "c", "e", "k", "l", "o"),
        audioToSpeak = "展现"
    ),

    Exercise(
        id = "u152_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pada awalnya eksperimen ini menemui banyak hambatan, tetapi kami terus menyempurnakannya.",
        targetHanzi = "最初 实验 遇到 许多 困难 ， 但 我们 坚持 了 下来 。",
        targetPinyin = "Zuìchū shíyàn yùdào xǔduō kùnnan , dàn wǒmen jiānchí le xiàlái .",
        wordChips = listOf("最初:Zuìchū", "实验:shíyàn", "遇到:yùdào", "许多:xǔduō", "困难:kùnnan", "，:,", "但:dàn", "我们:wǒmen", "坚持:jiānchí", "了:le", "下来:xiàlái", "。:."),
        correctAnswer = "最初,实验,遇到,许多,困难,，,但,我们,坚持,了,下来,。",
        illustrationRes = 0,
        audioToSpeak = "最初实验遇到许多困难，但我们坚持了下来。"
    ),

    Exercise(
        id = "u152_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 部 纪录片 真实 展现 了 科学家 探索 宇宙 的 历程 。",
        targetPinyin = "Zhè bù jìlùpiàn zhēnshí zhǎnxiàn le kēxuéjiā tànsuǒ yǔzhòu de lìchéng .",
        targetTranslation = "Film dokumenter ini menampilkan secara nyata perjalanan para ilmuwan menjelajahi alam semesta.",
        correctAnswer = "Zhè bù jìlùpiàn zhēnshí zhǎnxiàn le kēxuéjiā tànsuǒ yǔzhòu de lìchéng .\n这 部 纪录片 真实 展现 了 科学家 探索 宇宙 的 历程 。",
        options = listOf(
            "Zhè bù jìlùpiàn zhēnshí zhǎnxiàn le kēxuéjiā tànsuǒ yǔzhòu de lìchéng .\n这 部 纪录片 真实 展现 了 科学家 探索 宇宙 的 历程 。",
            "Wǒ zǎoshang chī le miànbāo hé jīdàn .\n我 早上 吃 了 面包 和 鸡蛋 。",
            "Tā zhèngzài túshūguǎn kàn yì běn xīn shū .\n他 正在 图书馆 看 一 本 新 书 。"
        ),
        audioToSpeak = "这部纪录片真实展现了科学家探索宇宙的历程。"
    ),

    Exercise(
        id = "u152_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最初",
        targetPinyin = "zuìchū",
        targetTranslation = "pada awalnya",
        correctAnswer = "pada awalnya",
        audioToSpeak = "最初",
        pictureOptions = listOf(
            PictureOption("u152_s5_p2_opt7_1", "pada awalnya", "", R.drawable.art_sun_morning, true),
            PictureOption("u152_s5_p2_opt7_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u152_s5_p2_opt7_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u152_s5_p2_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u152_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pada awalnya",
        sentenceWithBlank = "最初 (________)",
        targetHanzi = "最初",
        targetPinyin = "zuìchū",
        correctAnswer = "zuichu",
        keyboardKeys = listOf("z", "u", "i", "c", "h", "a", "n", "x", "e", "k", "l", "o"),
        audioToSpeak = "最初"
    ),

    Exercise(
        id = "u152_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan pernah melupakan impian dan semangat belajarmu pada awalnya.",
        targetHanzi = "永远 不要 忘记 你 最初 的 梦想 。",
        targetPinyin = "Yǒngyuǎn búyào wàngjì nǐ zuìchū de mèngxiǎng .",
        wordChips = listOf("永远:Yǒngyuǎn", "不要:búyào", "忘记:wàngjì", "你:nǐ", "最初:zuìchū", "的:de", "梦想:mèngxiǎng", "。:."),
        correctAnswer = "永远,不要,忘记,你,最初,的,梦想,。",
        audioToSpeak = "永远不要忘记你最初的梦想。"
    ),

    Exercise(
        id = "u152_s5_p2_q10",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "从 最初 的 假设 到 最终 展现 成果 ， 每 一步 都 充满 汗水 。",
        targetPinyin = "Cóng zuìchū de jiǎshè dào zuìzhōng zhǎnxiàn chéngguǒ , měi yíbù dōu chōngmǎn hànshuǐ .",
        targetTranslation = "Dari hipotesis awal hingga akhirnya menampilkan hasil, setiap langkah penuh kerja keras.",
        correctAnswer = "Cóng zuìchū de jiǎshè dào zuìzhōng zhǎnxiàn chéngguǒ , měi yíbù dōu chōngmǎn hànshuǐ .\n从 最初 的 假设 到 最终 展现 成果 ， 每 一步 都 充满 汗水 。",
        options = listOf(
            "Cóng zuìchū de jiǎshè dào zuìzhōng zhǎnxiàn chéngguǒ , měi yíbù dōu chōngmǎn hànshuǐ .\n从 最初 的 假设 到 最终 展现 成果 ， 每 一步 都 充满 汗水 。",
            "Wǒmen xīngqītiān qù bó wù guǎn cānguān .\n我们 星期天 去 博物馆 参观 。",
            "Zhè běn cídiǎn bāngzhù le hěn duō xuésheng .\n这 本 词典 帮助 了 很 多 学生 。"
        ),
        illustrationRes = 0,
        audioToSpeak = "从最初的假设到最终展现成果，每一步都充满汗水。"
    )
)
