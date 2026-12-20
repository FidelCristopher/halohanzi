package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 79: Sains, Eksperimen & Inovasi Teknologi - STAGE 5
// =========================================================================

val bab79Stage5Part1Exercises = listOf(
    Exercise(
        id = "u79_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "现有",
        targetPinyin = "xiànyǒu",
        targetTranslation = "yang ada saat ini",
        correctAnswer = "yang ada saat ini",
        audioToSpeak = "现有",
        pictureOptions = listOf(
            PictureOption("u79_s5_p1_opt1_1", "yang ada saat ini", "", R.drawable.art_cal_today, true),
            PictureOption("u79_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u79_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u79_s5_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u79_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita perlu memanfaatkan semaksimal mungkin peralatan laboratorium yang ada saat ini.",
        targetHanzi = "我们 要 充分 利用 现有 的 实验 设备",
        targetPinyin = "Wǒmen yào chōngfèn lìyòng xiànyǒu de shíyàn shèbèi",
        wordChips = listOf("我们:Wǒmen", "要:yào", "充分:chōngfèn", "利用:lìyòng", "现有:xiànyǒu", "的:de", "实验:shíyàn", "设备:shèbèi"),
        correctAnswer = "我们,要,充分,利用,现有,的,实验,设备",
        audioToSpeak = "我们要充分利用现有的实验设备。"
    ),

    Exercise(
        id = "u79_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s5_p1_m3_1", "现有", "xiànyǒu", "yang ada saat ini"),
            MatchPairItem("u79_s5_p1_m3_2", "详细", "xiángxì", "rinci / detail"),
            MatchPairItem("u79_s5_p1_m3_3", "利用", "lìyòng", "memanfaatkan"),
            MatchPairItem("u79_s5_p1_m3_4", "记录", "jìlù", "mencatat")
        )
    ),

    Exercise(
        id = "u79_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang ada saat ini",
        sentenceWithBlank = "现有 (________)",
        targetHanzi = "现有",
        targetPinyin = "xiànyǒu",
        correctAnswer = "xianyou",
        keyboardKeys = listOf("x", "i", "a", "n", "y", "o", "u", "e", "b", "d", "g", "h"),
        audioToSpeak = "现有"
    ),

    Exercise(
        id = "u79_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Peneliti mencatat setiap langkah eksperimen dengan sangat rinci dan teliti.",
        targetHanzi = "研究员 详细 记录 了 实验 的 每个 步骤",
        targetPinyin = "Yánjiūyuán xiángxì jìlù le shíyàn de měige bùzhòu",
        wordChips = listOf("研究员:Yánjiūyuán", "详细:xiángxì", "记录:jìlù", "了:le", "实验:shíyàn", "的:de", "每个:měige", "步骤:bùzhòu"),
        correctAnswer = "研究员,详细,记录,了,实验,的,每个,步骤",
        illustrationRes = 0,
        audioToSpeak = "研究员详细记录了实验的每个步骤。"
    ),

    Exercise(
        id = "u79_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这份 报告 对 实验 数据 做 了 详细 说明 。",
        targetPinyin = "Zhèfèn bàogào duì shíyàn shùjù zuò le xiángxì shuōmíng .",
        targetTranslation = "Laporan riset ini menjelaskan data percobaan secara sangat rinci.",
        correctAnswer = "Zhèfèn bàogào duì shíyàn shùjù zuò le xiángxì shuōmíng .\n这份 报告 对 实验 数据 做 了 详细 说明 。",
        options = listOf(
            "Zhèfèn bàogào duì shíyàn shùjù zuò le xiángxì shuōmíng .\n这份 报告 对 实验 数据 做 了 详细 说明 。",
            "Zhèjiā cāntīng duì tèsè càipǐn zuò le yōuhuì cùxiāo .\n这家 餐厅 对 特色 菜品 做 了 优惠 促销 。",
            "Zhèzuò gōngyuán duì gǔdài shùmù zuò le jīngxīn bǎohù .\n这座 公园 对 古代 树木 做 了 精心 保护 。"
        ),
        audioToSpeak = "这份报告对实验数据做了详细说明。"
    ),

    Exercise(
        id = "u79_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "详细",
        targetPinyin = "xiángxì",
        targetTranslation = "rinci / detail",
        correctAnswer = "rinci / detail",
        audioToSpeak = "详细",
        pictureOptions = listOf(
            PictureOption("u79_s5_p1_opt7_1", "rinci / detail", "", R.drawable.art_edu_notebook, true),
            PictureOption("u79_s5_p1_opt7_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u79_s5_p1_opt7_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u79_s5_p1_opt7_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u79_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rinci / detail",
        sentenceWithBlank = "详细 (________)",
        targetHanzi = "详细",
        targetPinyin = "xiángxì",
        correctAnswer = "xiangxi",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "详细"
    ),

    Exercise(
        id = "u79_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berdasarkan data yang ada saat ini, proyek ini sangat layak diteruskan.",
        targetHanzi = "根据 现有 资料 这个 创新 项目 很有 前景",
        targetPinyin = "Gēnjù xiànyǒu zīliào zhège chuàngxīn xiàngmù hěnyǒu qiánjǐng",
        wordChips = listOf("根据:Gēnjù", "现有:xiànyǒu", "资料:zīliào", "这个:zhège", "创新:chuàngxīn", "项目:xiàngmù", "很有:hěnyǒu", "前景:qiánjǐng"),
        correctAnswer = "根据,现有,资料,这个,创新,项目,很有,前景",
        audioToSpeak = "根据现有资料，这个创新项目很有前景。"
    ),

    Exercise(
        id = "u79_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s5_p1_m10_1", "现有", "xiànyǒu", "yang ada saat ini"),
            MatchPairItem("u79_s5_p1_m10_2", "详细", "xiángxì", "rinci / detail"),
            MatchPairItem("u79_s5_p1_m10_3", "步骤", "bùzhòu", "langkah-langkah"),
            MatchPairItem("u79_s5_p1_m10_4", "前景", "qiánjǐng", "prospek masa depan")
        )
    )
)

val bab79Stage5Part2Exercises = listOf(
    Exercise(
        id = "u79_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阳光",
        targetPinyin = "yángguāng",
        targetTranslation = "sinar matahari",
        correctAnswer = "sinar matahari",
        audioToSpeak = "阳光",
        pictureOptions = listOf(
            PictureOption("u79_s5_p2_opt1_1", "sinar matahari", "", R.drawable.art_weather_sunny, true),
            PictureOption("u79_s5_p2_opt1_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u79_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u79_s5_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u79_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Panel surya mampu mengubah sinar matahari menjadi listrik bersih.",
        targetHanzi = "太阳能板 能 把 阳光 转化 为 清洁 电能",
        targetPinyin = "Tàiyángnéngbǎn néng bǎ yángguāng zhuǎnhuà wéi qīngjié diànnéng",
        wordChips = listOf("太阳能板:Tàiyángnéngbǎn", "能:néng", "把:bǎ", "阳光:yángguāng", "转化:zhuǎnhuà", "为:wéi", "清洁:qīngjié", "电能:diànnéng"),
        correctAnswer = "太阳能板,能,把,阳光,转化,为,清洁,电能",
        audioToSpeak = "太阳能板能把阳光转化为清洁电能。"
    ),

    Exercise(
        id = "u79_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s5_p2_m3_1", "阳光", "yángguāng", "sinar matahari"),
            MatchPairItem("u79_s5_p2_m3_2", "以内", "yǐnèi", "dalam batas / di dalam"),
            MatchPairItem("u79_s5_p2_m3_3", "电能", "diànnéng", "energi listrik"),
            MatchPairItem("u79_s5_p2_m3_4", "范围", "fànwéi", "cakupan / rentang")
        )
    ),

    Exercise(
        id = "u79_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sinar matahari",
        sentenceWithBlank = "阳光 (________)",
        targetHanzi = "阳光",
        targetPinyin = "yángguāng",
        correctAnswer = "yangguang",
        keyboardKeys = listOf("y", "a", "n", "g", "u", "e", "i", "o", "b", "d", "h", "j"),
        audioToSpeak = "阳光"
    ),

    Exercise(
        id = "u79_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Program komputer ini mampu menyelesaikan perhitungan rumit dalam satu menit.",
        targetHanzi = "这个 程序 能 在 一分钟 以内 完成 复杂 计算",
        targetPinyin = "Zhège chéngxù néng zài yìfēnzhōng yǐnèi wánchéng fùzá jìsuàn",
        wordChips = listOf("这个:Zhège", "程序:chéngxù", "能:néng", "在:zài", "一分钟:yìfēnzhōng", "以内:yǐnèi", "完成:wánchéng", "复杂:fùzá", "计算:jìsuàn"),
        correctAnswer = "这个,程序,能,在,一分钟,以内,完成,复杂,计算",
        illustrationRes = 0,
        audioToSpeak = "这个程序能在一分钟以内完成复杂计算。"
    ),

    Exercise(
        id = "u79_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 一公里 以内 有 图书馆 和 地铁站 。",
        targetPinyin = "Xuéxiào yìgōnglǐ yǐnèi yǒu túshūguǎn hé dìtiězhàn .",
        targetTranslation = "Dalam jarak satu kilometer dari kampus terdapat perpustakaan dan stasiun.",
        correctAnswer = "Xuéxiào yìgōnglǐ yǐnèi yǒu túshūguǎn hé dìtiězhàn .\n学校 一公里 以内 有 图书馆 和 地铁站 。",
        options = listOf(
            "Xuéxiào yìgōnglǐ yǐnèi yǒu túshūguǎn hé dìtiězhàn .\n学校 一公里 以内 有 图书馆 和 地铁站 。",
            "Gōngyuán húbiān fùjìn yǒu xǔduō piàoliang de méiguīhuā .\n公园 湖边 附近 有 许多 漂亮 的 玫瑰花 。",
            "Chúfáng zhuōzi shàngmian yǒu gāng kǎohǎo de xiāngtián miànbāo .\n厨房 桌子 上面 有 刚 烤好 的 香甜 面包 。"
        ),
        audioToSpeak = "学校一公里以内有图书馆和地铁站。"
    ),

    Exercise(
        id = "u79_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以内",
        targetPinyin = "yǐnèi",
        targetTranslation = "dalam batas / di dalam",
        correctAnswer = "dalam batas / di dalam",
        audioToSpeak = "以内",
        pictureOptions = listOf(
            PictureOption("u79_s5_p2_opt7_1", "dalam batas / di dalam", "", R.drawable.art_pos_in, true),
            PictureOption("u79_s5_p2_opt7_2", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u79_s5_p2_opt7_3", "hari ini", "", R.drawable.art_cal_today, false),
            PictureOption("u79_s5_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u79_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dalam batas / di dalam",
        sentenceWithBlank = "以内 (________)",
        targetHanzi = "以内",
        targetPinyin = "yǐnèi",
        correctAnswer = "yinei",
        keyboardKeys = listOf("y", "i", "n", "e", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "以内"
    ),

    Exercise(
        id = "u79_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sinar matahari pagi menyinari seluruh ruang kelas terasa hangat cerah.",
        targetHanzi = "清晨 的 阳光 照进 教室 显得 温暖 明亮",
        targetPinyin = "Qīngchén de yángguāng zhàojìn jiàoshì xiǎnde wēnnuǎn míngliàng",
        wordChips = listOf("清晨:Qīngchén", "的:de", "阳光:yángguāng", "照进:zhàojìn", "教室:jiàoshì", "显得:xiǎnde", "温暖:wēnnuǎn", "明亮:míngliàng"),
        correctAnswer = "清晨,的,阳光,照进,教室,显得,温暖,明亮",
        audioToSpeak = "清晨的阳光照进教室，显得温暖明亮。"
    ),

    Exercise(
        id = "u79_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u79_s5_p2_m10_1", "现有", "xiànyǒu", "yang ada saat ini"),
            MatchPairItem("u79_s5_p2_m10_2", "详细", "xiángxì", "rinci / detail"),
            MatchPairItem("u79_s5_p2_m10_3", "阳光", "yángguāng", "sinar matahari"),
            MatchPairItem("u79_s5_p2_m10_4", "以内", "yǐnèi", "dalam batas")
        )
    )
)
