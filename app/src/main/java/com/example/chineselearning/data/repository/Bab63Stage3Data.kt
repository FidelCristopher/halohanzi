package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 63: Membaca, Menulis & Literasi Bahasa - STAGE 3
// =========================================================================

val bab63Stage3Part1Exercises = listOf(
    Exercise(
        id = "u63_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日期",
        targetPinyin = "rìqī",
        targetTranslation = "tanggal",
        correctAnswer = "tanggal",
        audioToSpeak = "日期",
        pictureOptions = listOf(
            PictureOption("u63_s3_p1_opt1_1", "tanggal", "", R.drawable.art_calendar_clock, true),
            PictureOption("u63_s3_p1_opt1_2", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u63_s3_p1_opt1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u63_s3_p1_opt1_4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u63_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap periksa tanggal produksi pada kemasan makanan.",
        targetHanzi = "买 食品 时 请 看清 包装 上 的 生产 日期",
        targetPinyin = "Mǎi shípǐn shí qǐng kànqīng bāozhuāng shang de shēngchǎn rìqī",
        wordChips = listOf("买:Mǎi", "食品:shípǐn", "时:shí", "请:qǐng", "看清:kànqīng", "包装:bāozhuāng", "上:shang", "的:de", "生产:shēngchǎn", "日期:rìqī"),
        correctAnswer = "买,食品,时,请,看清,包装,上,的,生产,日期",
        audioToSpeak = "买食品时请看清包装上的生产日期。"
    ),

    Exercise(
        id = "u63_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s3_p1_m3_1", "日期", "rìqī", "tanggal"),
            MatchPairItem("u63_s3_p1_m3_2", "日子", "rìzi", "hari / kehidupan"),
            MatchPairItem("u63_s3_p1_m3_3", "包装", "bāozhuāng", "kemasan"),
            MatchPairItem("u63_s3_p1_m3_4", "难忘", "nánwàng", "tak terlupakan")
        )
    ),

    Exercise(
        id = "u63_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tanggal",
        sentenceWithBlank = "日期 (________)",
        targetHanzi = "日期",
        targetPinyin = "rìqī",
        correctAnswer = "riqi",
        keyboardKeys = listOf("r", "i", "q", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "日期"
    ),

    Exercise(
        id = "u63_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari-hari belajar bersama teman sekelas sungguh tak terlupakan.",
        targetHanzi = "跟 同学们 一起 学习 的 日子 十分 难忘",
        targetPinyin = "Gēn tóngxuémen yìqǐ xuéxí de rìzi shífēn nánwàng",
        wordChips = listOf("跟:Gēn", "同学们:tóngxuémen", "一起:yìqǐ", "学习:xuéxí", "的:de", "日子:rìzi", "十分:shífēn", "难忘:nánwàng"),
        correctAnswer = "跟,同学们,一起,学习,的,日子,十分,难忘",
        illustrationRes = 0,
        audioToSpeak = "跟同学们一起学习的日子十分难忘。"
    ),

    Exercise(
        id = "u63_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "考试 的 日期 已经 定 在 下 周六 了 。",
        targetPinyin = "Kǎoshì de rìqī yǐjīng dìng zài xià zhōuliù le .",
        targetTranslation = "Tanggal ujian sudah ditetapkan pada hari Sabtu depan.",
        correctAnswer = "Kǎoshì de rìqī yǐjīng dìng zài xià zhōuliù le .\n考试 的 日期 已经 定 在 下 周六 了 。",
        options = listOf(
            "Kǎoshì de rìqī yǐjīng dìng zài xià zhōuliù le .\n考试 的 日期 已经 定 在 下 周六 了 。",
            "Lǚxíng de jīpiào yǐjīng mǎi hǎo qù Běijīng le .\n旅行 的 机票 已经 买 好 去 北京 了 。",
            "Sùshè de fángjiān yǐjīng dǎsǎo de gānjìng le .\n宿舍 的 房间 已经 打扫 得 干净 了 。"
        ),
        audioToSpeak = "考试的日期已经定在下周六了。"
    ),

    Exercise(
        id = "u63_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "日子",
        targetPinyin = "rìzi",
        targetTranslation = "hari / kehidupan",
        correctAnswer = "hari / kehidupan",
        audioToSpeak = "日子",
        pictureOptions = listOf(
            PictureOption("u63_s3_p1_opt7_1", "hari / kehidupan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u63_s3_p1_opt7_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u63_s3_p1_opt7_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u63_s3_p1_opt7_4", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u63_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hari / kehidupan",
        sentenceWithBlank = "日子 (________)",
        targetHanzi = "日子",
        targetPinyin = "rìzi",
        correctAnswer = "rizi",
        keyboardKeys = listOf("r", "i", "z", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "日子"
    ),

    Exercise(
        id = "u63_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kehidupan keluarga mereka semakin hari semakin sejahtera.",
        targetHanzi = "他们 一家 的 日子 过得 越来越 红火",
        targetPinyin = "Tāmen yìjiā de rìzi guòde yuèláiyuè hónghuo",
        wordChips = listOf("他们:Tāmen", "一家:yìjiā", "的:de", "日子:rìzi", "过得:guòde", "越来越:yuèláiyuè", "红火:hónghuo"),
        correctAnswer = "他们,一家,的,日子,过得,越来越,红火",
        audioToSpeak = "他们一家的日子过得越来越红火。"
    ),

    Exercise(
        id = "u63_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s3_p1_m10_1", "日期", "rìqī", "tanggal"),
            MatchPairItem("u63_s3_p1_m10_2", "日子", "rìzi", "hari / kehidupan"),
            MatchPairItem("u63_s3_p1_m10_3", "周六", "zhōuliù", "hari Sabtu"),
            MatchPairItem("u63_s3_p1_m10_4", "一起", "yìqǐ", "bersama-sama")
        )
    )
)

val bab63Stage3Part2Exercises = listOf(
    Exercise(
        id = "u63_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "填写",
        targetPinyin = "tiánxiě",
        targetTranslation = "mengisi formulir",
        correctAnswer = "mengisi formulir",
        audioToSpeak = "填写",
        pictureOptions = listOf(
            PictureOption("u63_s3_p2_opt1_1", "mengisi formulir", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u63_s3_p2_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u63_s3_p2_opt1_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u63_s3_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u63_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap isi nama lengkap dan nomor telepon dengan jelas.",
        targetHanzi = "请 认真 填写 姓名 和 联系 电话",
        targetPinyin = "Qǐng rènzhēn tiánxiě xìngmíng hé liánxì diànhuà",
        wordChips = listOf("请:Qǐng", "认真:rènzhēn", "填写:tiánxiě", "姓名:xìngmíng", "和:hé", "联系:liánxì", "电话:diànhuà"),
        correctAnswer = "请,认真,填写,姓名,和,联系,电话",
        audioToSpeak = "请认真填写姓名和联系电话。"
    ),

    Exercise(
        id = "u63_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s3_p2_m3_1", "填写", "tiánxiě", "mengisi formulir"),
            MatchPairItem("u63_s3_p2_m3_2", "网页", "wǎngyè", "halaman web"),
            MatchPairItem("u63_s3_p2_m3_3", "姓名", "xìngmíng", "nama lengkap"),
            MatchPairItem("u63_s3_p2_m3_4", "资料", "zīliào", "data / bahan")
        )
    ),

    Exercise(
        id = "u63_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengisi formulir",
        sentenceWithBlank = "填写 (________)",
        targetHanzi = "填写",
        targetPinyin = "tiánxiě",
        correctAnswer = "tianxie",
        keyboardKeys = listOf("t", "i", "a", "n", "x", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "填写"
    ),

    Exercise(
        id = "u63_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia membuka halaman web universitas untuk mencari informasi pendaftaran.",
        targetHanzi = "她 打开 大学 网页 查找 报名 资料",
        targetPinyin = "Tā dǎkāi dàxué wǎngyè cházhǎo bàomíng zīliào",
        wordChips = listOf("她:Tā", "打开:dǎkāi", "大学:dàxué", "网页:wǎngyè", "查找:cházhǎo", "报名:bàomíng", "资料:zīliào"),
        correctAnswer = "她,打开,大学,网页,查找,报名,资料",
        illustrationRes = 0,
        audioToSpeak = "她打开大学网页查找报名资料。"
    ),

    Exercise(
        id = "u63_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 汉语 学习 网页 的 设计 非常 清晰 。",
        targetPinyin = "Zhège Hànyǔ xuéxí wǎngyè de shèjì fēicháng qīngxī .",
        targetTranslation = "Desain halaman web belajar Mandarin ini sangat rapi.",
        correctAnswer = "Zhège Hànyǔ xuéxí wǎngyè de shèjì fēicháng qīngxī .\n这个 汉语 学习 网页 的 设计 非常 清晰 。",
        options = listOf(
            "Zhège Hànyǔ xuéxí wǎngyè de shèjì fēicháng qīngxī .\n这个 汉语 学习 网页 的 设计 非常 清晰 。",
            "Zhèjiā chuántǒng fànguǎn de càipǐn fēicháng fēngfù .\n这家 传统 饭馆 的 菜品 非常 丰富 。",
            "Nàzuò lìshǐ gōngyuán de fēngjǐng fēicháng mírén .\n那座 历史 公园 的 风景 非常 迷人 。"
        ),
        audioToSpeak = "这个汉语学习网页的设计非常清晰。"
    ),

    Exercise(
        id = "u63_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网页",
        targetPinyin = "wǎngyè",
        targetTranslation = "halaman web",
        correctAnswer = "halaman web",
        audioToSpeak = "网页",
        pictureOptions = listOf(
            PictureOption("u63_s3_p2_opt7_1", "halaman web", "", R.drawable.art_work_office, true),
            PictureOption("u63_s3_p2_opt7_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u63_s3_p2_opt7_3", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u63_s3_p2_opt7_4", "rambut", "", R.drawable.art_body_hair, false)
        )
    ),

    Exercise(
        id = "u63_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "halaman web",
        sentenceWithBlank = "网页 (________)",
        targetHanzi = "网页",
        targetPinyin = "wǎngyè",
        correctAnswer = "wangye",
        keyboardKeys = listOf("w", "a", "n", "g", "y", "e", "i", "o", "u", "b", "d", "h"),
        audioToSpeak = "网页"
    ),

    Exercise(
        id = "u63_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah selesai mengisi formulir pendaftaran silakan serahkan ke guru.",
        targetHanzi = "填写 完 报名表 后 请 交给 老师",
        targetPinyin = "Tiánxiě wán bàomíngbiǎo hòu qǐng jiāogěi lǎoshī",
        wordChips = listOf("填写:Tiánxiě", "完:wán", "报名表:bàomíngbiǎo", "后:hòu", "请:qǐng", "交给:jiāogěi", "老师:lǎoshī"),
        correctAnswer = "填写,完,报名表,后,请,交给,老师",
        audioToSpeak = "填写完报名表后请交给老师。"
    ),

    Exercise(
        id = "u63_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s3_p2_m10_1", "日期", "rìqī", "tanggal"),
            MatchPairItem("u63_s3_p2_m10_2", "日子", "rìzi", "hari / kehidupan"),
            MatchPairItem("u63_s3_p2_m10_3", "填写", "tiánxiě", "mengisi formulir"),
            MatchPairItem("u63_s3_p2_m10_4", "网页", "wǎngyè", "halaman web")
        )
    )
)
