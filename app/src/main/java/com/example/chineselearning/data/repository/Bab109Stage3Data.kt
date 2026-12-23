package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 109 (NEW HSK 5) - STAGE 3: Watak, Kepribadian & Integritas Moral
// =========================================================================

val bab109Stage3Part1Exercises = listOf(
    Exercise(
        id = "u109_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亲切",
        targetPinyin = "qīnqiè",
        targetTranslation = "ramah / hangat",
        correctAnswer = "ramah / hangat",
        audioToSpeak = "亲切",
        pictureOptions = listOf(
            PictureOption("u109_s3_p1_o1_1", "ramah / hangat", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u109_s3_p1_o1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u109_s3_p1_o1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u109_s3_p1_o1_4", "restoran", "", R.drawable.art_food_restaurant, false)
        )
    ),

    Exercise(
        id = "u109_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Senyuman guru baru itu membuat seluruh siswa merasa ramah.",
        targetHanzi = "新 老师 亲切 的 笑容 让 大家 很 放松",
        targetPinyin = "Xīn lǎoshī qīnqiè de xiàoróng ràng dàjiā hěn fàngsōng",
        wordChips = listOf("新:Xīn", "老师:lǎoshī", "亲切:qīnqiè", "的:de", "笑容:xiàoróng", "让:ràng", "大家:dàjiā", "很:hěn", "放松:fàngsōng"),
        correctAnswer = "新,老师,亲切,的,笑容,让,大家,很,放松",
        audioToSpeak = "新老师亲切的笑容让大家很放松。"
    ),

    Exercise(
        id = "u109_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s3_p1_m1_1", "亲切", "qīnqiè", "ramah / akrab"),
            MatchPairItem("u109_s3_p1_m1_2", "人物", "rénwù", "tokoh / sosok"),
            MatchPairItem("u109_s3_p1_m1_3", "笑容", "xiàoróng", "senyuman"),
            MatchPairItem("u109_s3_p1_m1_4", "历史", "lìshǐ", "sejarah")
        )
    ),

    Exercise(
        id = "u109_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ramah / akrab",
        sentenceWithBlank = "亲切 (________)",
        targetHanzi = "亲切",
        targetPinyin = "qīnqiè",
        correctAnswer = "qinqie",
        keyboardKeys = listOf("q", "i", "n", "e", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "亲切"
    ),

    Exercise(
        id = "u109_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia adalah tokoh penting dalam sejarah sastra modern.",
        targetHanzi = "他 是 现代 文学 史上 的 重要 人物",
        targetPinyin = "Tā shì xiàndài wénxué shǐshàng de zhòngyào rénwù",
        wordChips = listOf("他:Tā", "是:shì", "现代:xiàndài", "文学:wénxué", "史上:shǐshàng", "的:de", "重要:zhòngyào", "人物:rénwù"),
        correctAnswer = "他,是,现代,文学,史上,的,重要,人物",
        illustrationRes = 0,
        audioToSpeak = "他是现代文学史上的重要人物。"
    ),

    Exercise(
        id = "u109_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "电影 中 的 主要 人物 给 观众 留下 深刻 印象",
        targetPinyin = "Diànyǐng zhōng de zhǔyào rénwù gěi guānzhòng liúxià shēnkè yìnxiàng",
        targetTranslation = "Tokoh utama dalam film ini meninggalkan kesan mendalam bagi penonton.",
        correctAnswer = "Diànyǐng zhōng de zhǔyào rénwù gěi guānzhòng liúxià shēnkè yìnxiàng\n电影 中 的 主要 人物 给 观众 留下 深刻 印象",
        options = listOf(
            "Diànyǐng zhōng de zhǔyào rénwù gěi guānzhòng liúxià shēnkè yìnxiàng\n电影 中 的 主要 人物 给 观众 留下 深刻 印象",
            "Zuótiān xiàwǔ wǒmen yìqǐ qù diànyǐngyuàn kàn diànyǐng\n昨天 下午 我们 一起 去 电影院 看 电影",
            "Jīntiān wǎnshang tiānqì qínglǎng shìhé zài hùwài sànbù\n今天 晚上 天气 晴朗 适合 在 户外 散步"
        ),
        audioToSpeak = "电影中的主要人物给观众留下深刻印象。"
    ),

    Exercise(
        id = "u109_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人物",
        targetPinyin = "rénwù",
        targetTranslation = "tokoh / figur",
        correctAnswer = "tokoh / figur",
        audioToSpeak = "人物",
        pictureOptions = listOf(
            PictureOption("u109_s3_p1_o7_1", "tokoh / figur", "", R.drawable.art_work_gentleman, true),
            PictureOption("u109_s3_p1_o7_2", "rok panjang", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u109_s3_p1_o7_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u109_s3_p1_o7_4", "mi kuah", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u109_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tokoh / sosok",
        sentenceWithBlank = "人物 (________)",
        targetHanzi = "人物",
        targetPinyin = "rénwù",
        correctAnswer = "renwu",
        keyboardKeys = listOf("r", "e", "n", "w", "u", "a", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "人物"
    ),

    Exercise(
        id = "u109_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Penduduk kota kecil ini sangat ramah kepada setiap tamu.",
        targetHanzi = "这座 小城 的 居民 对 客人 非常 亲切",
        targetPinyin = "Zhèzuò xiǎochéng de jūmín duì kèrén fēicháng qīnqiè",
        wordChips = listOf("这座:Zhèzuò", "小城:xiǎochéng", "的:de", "居民:jūmín", "对:duì", "客人:kèrén", "非常:fēicháng", "亲切:qīnqiè"),
        correctAnswer = "这座,小城,的,居民,对,客人,非常,亲切",
        audioToSpeak = "这座小城的居民对客人非常亲切。"
    ),

    Exercise(
        id = "u109_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s3_p1_m2_1", "亲切", "qīnqiè", "ramah hangat"),
            MatchPairItem("u109_s3_p1_m2_2", "人物", "rénwù", "tokoh / figur"),
            MatchPairItem("u109_s3_p1_m2_3", "印象", "yìnxiàng", "kesan"),
            MatchPairItem("u109_s3_p1_m2_4", "居民", "jūmín", "penduduk")
        )
    )
)

val bab109Stage3Part2Exercises = listOf(
    Exercise(
        id = "u109_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "善良",
        targetPinyin = "shànliáng",
        targetTranslation = "baik hati / berbudi",
        correctAnswer = "baik hati / berbudi",
        audioToSpeak = "善良",
        pictureOptions = listOf(
            PictureOption("u109_s3_p2_o1_1", "baik hati / berbudi", "", R.drawable.art_rel_care, true),
            PictureOption("u109_s3_p2_o1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u109_s3_p2_o1_3", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u109_s3_p2_o1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u109_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia adalah gadis yang baik hati dan selalu menolong sesama.",
        targetHanzi = "她 是 一 位 善良 爱 帮助 别人 的 女孩",
        targetPinyin = "Tā shì yí wèi shànliáng ài bāngzhù biérén de nǚhái",
        wordChips = listOf("她:Tā", "是:shì", "一:yí", "位:wèi", "善良:shànliáng", "爱:ài", "帮助:bāngzhù", "别人:biérén", "的:de", "女孩:nǚhái"),
        correctAnswer = "她,是,一,位,善良,爱,帮助,别人,的,女孩",
        audioToSpeak = "她是一位善良爱帮助别人的女孩。"
    ),

    Exercise(
        id = "u109_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s3_p2_m1_1", "善良", "shànliáng", "baik hati"),
            MatchPairItem("u109_s3_p2_m1_2", "善于", "shànyú", "pandai / mahir"),
            MatchPairItem("u109_s3_p2_m1_3", "沟通", "gōutōng", "berkomunikasi"),
            MatchPairItem("u109_s3_p2_m1_4", "观察", "guānchá", "mengamati")
        )
    ),

    Exercise(
        id = "u109_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baik hati",
        sentenceWithBlank = "善良 (________)",
        targetHanzi = "善良",
        targetPinyin = "shànliáng",
        correctAnswer = "shanliang",
        keyboardKeys = listOf("s", "h", "a", "n", "l", "i", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "善良"
    ),

    Exercise(
        id = "u109_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia sangat pandai berkomunikasi dan bekerja sama dalam tim.",
        targetHanzi = "他 非常 善于 与 团队 成员 沟通 合作",
        targetPinyin = "Tā fēicháng shànyú yǔ tuánduì chéngyuán gōutōng hézuò",
        wordChips = listOf("他:Tā", "非常:fēicháng", "善于:shànyú", "与:yǔ", "团队:tuánduì", "成员:chéngyuán", "沟通:gōutōng", "合作:hézuò"),
        correctAnswer = "他,非常,善于,与,团队,成员,沟通,合作",
        illustrationRes = 0,
        audioToSpeak = "他非常善于与团队成员沟通合作。"
    ),

    Exercise(
        id = "u109_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "优秀 的 学生 总是 善于 总结 学习 经验",
        targetPinyin = "Yōuxiù de xuésheng zǒngshì shànyú zǒngjié xuéxí jīngyàn",
        targetTranslation = "Pelajar yang unggul selalu pandai merangkum pengalaman belajar.",
        correctAnswer = "Yōuxiù de xuésheng zǒngshì shànyú zǒngjié xuéxí jīngyàn\n优秀 的 学生 总是 善于 总结 学习 经验",
        options = listOf(
            "Yōuxiù de xuésheng zǒngshì shànyú zǒngjié xuéxí jīngyàn\n优秀 的 学生 总是 善于 总结 学习 经验",
            "Zuótiān wǎnshang wǒmen zài shūdiàn mǎile sān běn shū\n昨天 晚上 我们 在 书店 买了 三 本 书",
            "Míngtiān shàngwǔ huǒchē zhǔnshí dàodá Běijīng Nánzhàn\n明天 上午 火车 准时 到达 北京 南站"
        ),
        audioToSpeak = "优秀的学生总是善于总结学习经验。"
    ),

    Exercise(
        id = "u109_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "善于",
        targetPinyin = "shànyú",
        targetTranslation = "pandai / mahir",
        correctAnswer = "pandai / mahir",
        audioToSpeak = "善于",
        pictureOptions = listOf(
            PictureOption("u109_s3_p2_o7_1", "pandai / mahir", "", R.drawable.art_edu_study, true),
            PictureOption("u109_s3_p2_o7_2", "uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u109_s3_p2_o7_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u109_s3_p2_o7_4", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false)
        )
    ),

    Exercise(
        id = "u109_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pandai / mahir",
        sentenceWithBlank = "善于 (________)",
        targetHanzi = "善于",
        targetPinyin = "shànyú",
        correctAnswer = "shanyu",
        keyboardKeys = listOf("s", "h", "a", "n", "y", "u", "e", "i", "o", "b", "d", "g"),
        audioToSpeak = "善于"
    ),

    Exercise(
        id = "u109_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hati yang baik adalah perhiasan terindah dalam hidup manusia.",
        targetHanzi = "一颗 善良 的 心 是 人生 最 美 的 财富",
        targetPinyin = "Yìkē shànliáng de xīn shì rénshēng zuì měi de cáifù",
        wordChips = listOf("一颗:Yìkē", "善良:shànliáng", "的:de", "心:xīn", "是:shì", "人生:rénshēng", "最:zuì", "美:měi", "的:de", "财富:cáifù"),
        correctAnswer = "一颗,善良,的,心,是,人生,最,美,的,财富",
        audioToSpeak = "一颗善良的心是人生最美的财富。"
    ),

    Exercise(
        id = "u109_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s3_p2_m2_1", "亲切", "qīnqiè", "ramah"),
            MatchPairItem("u109_s3_p2_m2_2", "人物", "rénwù", "tokoh"),
            MatchPairItem("u109_s3_p2_m2_3", "善良", "shànliáng", "baik hati"),
            MatchPairItem("u109_s3_p2_m2_4", "善于", "shànyú", "mahir dalam")
        )
    )
)
