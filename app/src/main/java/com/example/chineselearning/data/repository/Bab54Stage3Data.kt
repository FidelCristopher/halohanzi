package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab54Stage3Part1Exercises = listOf(
    Exercise(
        id = "u54_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最好",
        targetPinyin = "zuìhǎo",
        targetTranslation = "sebaiknya",
        correctAnswer = "sebaiknya",
        audioToSpeak = "最好",
        pictureOptions = listOf(
            PictureOption("u54_s3_p1_opt1_1", "sebaiknya", "", R.drawable.ic_gram_superlative_podium, true),
            PictureOption("u54_s3_p1_opt1_2", "hujan", "", R.drawable.ic_weather_rain, false),
            PictureOption("u54_s3_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u54_s3_p1_opt1_4", "murid", "", R.drawable.art_person_murid, false)
        )
    ),

    Exercise(
        id = "u54_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sore mungkin turun hujan, sebelum keluar sebaiknya bawa payung.",
        targetHanzi = "下午 可能 下雨 ， 出门 前 最好 带 把 伞 。",
        targetPinyin = "Xiàwǔ kěnéng xiàyǔ , chūmén qián zuìhǎo dài bǎ sǎn .",
        wordChips = listOf("下午:Xiàwǔ", "可能:kěnéng", "下雨:xiàyǔ", "，:,", "出门:chūmén", "前:qián", "最好:zuìhǎo", "带:dài", "把:bǎ", "伞:sǎn", "。:."),
        correctAnswer = "下午,可能,下雨,，,出门,前,最好,带,把,伞,。",
        audioToSpeak = "天气预报提示午后可能有雷暴雨，出门前最好随身备上一把折叠伞。"
    ),

    Exercise(
        id = "u54_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s3_p1_m3_1", "最好", "zuìhǎo", "sebaiknya"),
            MatchPairItem("u54_s3_p1_m3_2", "最后", "zuìhòu", "terakhir"),
            MatchPairItem("u54_s3_p1_m3_3", "比赛", "bǐsài", "perlombaan"),
            MatchPairItem("u54_s3_p1_m3_4", "名单", "míngdān", "daftar nama")
        )
    ),

    Exercise(
        id = "u54_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebaiknya / opsi terbaik",
        sentenceWithBlank = "最好 (________)",
        targetHanzi = "最好",
        targetPinyin = "zuìhǎo",
        correctAnswer = "zuihao",
        keyboardKeys = listOf("z", "u", "i", "h", "a", "o", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "最好"
    ),

    Exercise(
        id = "u54_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pada sesi terakhir lomba pidato, juri membacakan daftar pemenang.",
        targetHanzi = "在 比赛 的 最后 环节 ， 评委 宣读 了 获奖 名单 。",
        targetPinyin = "Zài bǐsài de zuìhòu huánjié , píngwěi xuāndú le huòjiǎng míngdān .",
        wordChips = listOf("在:Zài", "比赛:bǐsài", "的:de", "最后:zuìhòu", "环节:huánjié", "，:,", "评委:píngwěi", "宣读:xuāndú", "了:le", "获奖:huòjiǎng", "名单:míngdān", "。:."),
        correctAnswer = "在,比赛,的,最后,环节,，,评委,宣读,了,获奖,名单,。",
        illustrationRes = 0,
        audioToSpeak = "在演讲比赛的最后环节，评委会主席上台宣读了特等奖获得者名单。"
    ),

    Exercise(
        id = "u54_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "讨论 了 很久 ， 我们 最后 找到 了 好 办法 。",
        targetPinyin = "Tǎolùn le hěnjiǔ , wǒmen zuìhòu zhǎodào le hǎo bànfǎ .",
        targetTranslation = "Setelah berdiskusi panjang, akhirnya kami menemukan cara yang bagus.",
        correctAnswer = "Tǎolùn le hěnjiǔ , wǒmen zuìhòu zhǎodào le hǎo bànfǎ .\n讨论 了 很久 ， 我们 最后 找到 了 好 办法 。",
        options = listOf(
            "Tǎolùn le hěnjiǔ , wǒmen zuìhòu zhǎodào le hǎo bànfǎ .\n讨论 了 很久 ， 我们 最后 找到 了 好 办法 。",
            "Zhǔnbèi le bàntiān , tāmen tíqián dàodá le huǒchēzhàn .\n准备 了 半天 ， 他们 提前 到达 了 火车站 。",
            "Xiūxi le piànkè , dàjiā jìxù cānguān le bówùguǎn .\n休息 了 片刻 ， 大家 继续 参观 了 博物馆 。"
        ),
        audioToSpeak = "讨论了很久，我们最后找到了好办法。"
    ),

    Exercise(
        id = "u54_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最后",
        targetPinyin = "zuìhòu",
        targetTranslation = "terakhir",
        correctAnswer = "terakhir",
        audioToSpeak = "最后",
        pictureOptions = listOf(
            PictureOption("u54_s3_p1_opt7_1", "terakhir", "", R.drawable.ic_gram_timeline_future, true),
            PictureOption("u54_s3_p1_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u54_s3_p1_opt7_3", "cerah", "", R.drawable.ic_weather_sunny_clear, false),
            PictureOption("u54_s3_p1_opt7_4", "anak perempuan", "", R.drawable.art_child_girl, false)
        )
    ),

    Exercise(
        id = "u54_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terakhir / paling akhir",
        sentenceWithBlank = "最后 (________)",
        targetHanzi = "最后",
        targetPinyin = "zuìhòu",
        correctAnswer = "zuihou",
        keyboardKeys = listOf("z", "u", "i", "h", "o", "a", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "最后"
    ),

    Exercise(
        id = "u54_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ketika kamu sedang flu, sebaiknya minum lebih banyak air hangat.",
        targetHanzi = "感冒 的 时候 ， 最好 多 喝 热水 。",
        targetPinyin = "Gǎnmào de shíhou , zuìhǎo duō hē rèshuǐ .",
        wordChips = listOf("感冒:Gǎnmào", "的:de", "时候:shíhou", "，:,", "最好:zuìhǎo", "多:duō", "喝:hē", "热水:rèshuǐ", "。:."),
        correctAnswer = "感冒,的,时候,，,最好,多,喝,热水,。",
        audioToSpeak = "感冒的时候，最好多喝热水。"
    ),

    Exercise(
        id = "u54_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s3_p1_m10_1", "最好", "zuìhǎo", "opsi terbaik"),
            MatchPairItem("u54_s3_p1_m10_2", "最后", "zuìhòu", "paling akhir"),
            MatchPairItem("u54_s3_p1_m10_3", "感冒", "gǎnmào", "masuk angin"),
            MatchPairItem("u54_s3_p1_m10_4", "办法", "bànfǎ", "cara solusi")
        )
    )
)

val bab54Stage3Part2Exercises = listOf(
    Exercise(
        id = "u54_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "需要",
        targetPinyin = "xūyào",
        targetTranslation = "membutuhkan",
        correctAnswer = "membutuhkan",
        audioToSpeak = "需要",
        pictureOptions = listOf(
            PictureOption("u54_s3_p2_opt1_1", "membutuhkan", "", R.drawable.art_rel_care, true),
            PictureOption("u54_s3_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u54_s3_p2_opt1_3", "salju", "", R.drawable.ic_weather_snow, false),
            PictureOption("u54_s3_p2_opt1_4", "jam", "", R.drawable.ic_clock_analog, false)
        )
    ),

    Exercise(
        id = "u54_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekolah dasar di desa ini sangat membutuhkan guru bahasa Inggris.",
        targetHanzi = "这所 乡村 小学 急切 需要 英语 老师 。",
        targetPinyin = "Zhèsuǒ xiāngcūn xiǎoxué jíqiè xūyào Yīngyǔ lǎoshī .",
        wordChips = listOf("这所:Zhèsuǒ", "乡村:xiāngcūn", "小学:xiǎoxué", "急切:jíqiè", "需要:xūyào", "英语:Yīngyǔ", "老师:lǎoshī", "。:."),
        correctAnswer = "这所,乡村,小学,急切,需要,英语,老师,。",
        audioToSpeak = "这所乡村希望小学目前急切需要补充一批富有爱心的英语支教老师。"
    ),

    Exercise(
        id = "u54_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s3_p2_m3_1", "需要", "xūyào", "membutuhkan"),
            MatchPairItem("u54_s3_p2_m3_2", "不用", "búyòng", "tidak perlu"),
            MatchPairItem("u54_s3_p2_m3_3", "阳光", "yángguāng", "sinar matahari"),
            MatchPairItem("u54_s3_p2_m3_4", "大衣", "dàyī", "mantel tebal")
        )
    ),

    Exercise(
        id = "u54_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membutuhkan / keperluan",
        sentenceWithBlank = "需要 (________)",
        targetHanzi = "需要",
        targetPinyin = "xūyào",
        correctAnswer = "xuyao",
        keyboardKeys = listOf("x", "u", "y", "a", "o", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "需要"
    ),

    Exercise(
        id = "u54_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini sinar matahari hangat, keluar berjalan tidak usah pakai mantel tebal.",
        targetHanzi = "今天 阳光 很 温暖 ， 出门 不用 穿 厚 大衣 。",
        targetPinyin = "Jīntiān yángguāng hěn wēnnuǎn , chūmén búyòng chuān hòu dàyī .",
        wordChips = listOf("今天:Jīntiān", "阳光:yángguāng", "很:hěn", "温暖:wēnnuǎn", "，:,", "出门:chūmén", "不用:búyòng", "穿:chuān", "厚:hòu", "大衣:dàyī", "。:."),
        correctAnswer = "今天,阳光,很,温暖,，,出门,不用,穿,厚,大衣,。",
        illustrationRes = 0,
        audioToSpeak = "今天早晨外面阳光非常温暖明朗，出门散步不用裹厚重的大衣了。"
    ),

    Exercise(
        id = "u54_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 不用 担心 ， 这件 事 已经 解决 了 。",
        targetPinyin = "Nǐ búyòng dānxīn , zhèjiàn shì yǐjīng jiějué le .",
        targetTranslation = "Kamu tidak usah khawatir, masalah ini sudah teratasi dengan baik.",
        correctAnswer = "Nǐ búyòng dānxīn , zhèjiàn shì yǐjīng jiějué le .\n你 不用 担心 ， 这件 事 已经 解决 了 。",
        options = listOf(
            "Nǐ búyòng dānxīn , zhèjiàn shì yǐjīng jiějué le .\n你 不用 担心 ， 这件 事 已经 解决 了 。",
            "Tā fēicháng kāixīn , nàge bāoguǒ zhōngyú shōudào le .\n她 非常 开心 ， 那个 包裹 终于 收到 了 。",
            "Tā zhèngzài zhǔnbèi , míngtiān yǎnjiǎng mǎshàng kāishǐ le .\n他 正在 准备 ， 明天 演讲 马上 开始 了 。"
        ),
        audioToSpeak = "你不用担心，这件事已经解决了。"
    ),

    Exercise(
        id = "u54_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不用",
        targetPinyin = "búyòng",
        targetTranslation = "tidak perlu",
        correctAnswer = "tidak perlu",
        audioToSpeak = "不用",
        pictureOptions = listOf(
            PictureOption("u54_s3_p2_opt7_1", "tidak perlu", "", R.drawable.ic_mod_dont, true),
            PictureOption("u54_s3_p2_opt7_2", "wajib", "", R.drawable.ic_mod_must, false),
            PictureOption("u54_s3_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u54_s3_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    Exercise(
        id = "u54_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak perlu / tidak usah",
        sentenceWithBlank = "不用 (________)",
        targetHanzi = "不用",
        targetPinyin = "búyòng",
        correctAnswer = "buyong",
        keyboardKeys = listOf("b", "u", "y", "o", "n", "g", "a", "e", "i", "d", "h", "j"),
        audioToSpeak = "不用"
    ),

    Exercise(
        id = "u54_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Belajar bahasa asing membutuhkan kesabaran dan latihan harian.",
        targetHanzi = "学习 外语 需要 耐心 和 每天 练习 。",
        targetPinyin = "Xuéxí wàiyǔ xūyào nàixīn hé měitiān liànxí .",
        wordChips = listOf("学习:Xuéxí", "外语:wàiyǔ", "需要:xūyào", "耐心:nàixīn", "和:hé", "每天:měitiān", "练习:liànxí", "。:."),
        correctAnswer = "学习,外语,需要,耐心,和,每天,练习,。",
        audioToSpeak = "学习外语需要耐心和每天练习。"
    ),

    Exercise(
        id = "u54_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s3_p2_m10_1", "最好", "zuìhǎo", "sebaiknya"),
            MatchPairItem("u54_s3_p2_m10_2", "最后", "zuìhòu", "terakhir"),
            MatchPairItem("u54_s3_p2_m10_3", "需要", "xūyào", "membutuhkan"),
            MatchPairItem("u54_s3_p2_m10_4", "不用", "búyòng", "tidak usah")
        )
    )
)
