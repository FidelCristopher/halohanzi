package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 64: Keterampilan, Bakat & Pertumbuhan Diri - STAGE 4
// =========================================================================

val bab64Stage4Part1Exercises = listOf(
    Exercise(
        id = "u64_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "巧克力",
        targetPinyin = "qiǎokèlì",
        targetTranslation = "cokelat",
        correctAnswer = "cokelat",
        audioToSpeak = "巧克力",
        pictureOptions = listOf(
            PictureOption("u64_s4_p1_opt1_1", "cokelat", "", R.drawable.art_food_cake, true),
            PictureOption("u64_s4_p1_opt1_2", "hidung", "", R.drawable.art_body_nose, false),
            PictureOption("u64_s4_p1_opt1_3", "pernikahan", "", R.drawable.art_rel_wedding, false),
            PictureOption("u64_s4_p1_opt1_4", "jam", "", R.drawable.art_time_clock, false)
        )
    ),

    Exercise(
        id = "u64_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sahabat menghadiahkan saya sekotak cokelat buatan tangan.",
        targetHanzi = "好友 送 给 我 一盒 手工 巧克力",
        targetPinyin = "Hǎoyǒu sòng gěi wǒ yìhé shǒugōng qiǎokèlì",
        wordChips = listOf("好友:Hǎoyǒu", "送:sòng", "给:gěi", "我:wǒ", "一盒:yìhé", "手工:shǒugōng", "巧克力:qiǎokèlì"),
        correctAnswer = "好友,送,给,我,一盒,手工,巧克力",
        audioToSpeak = "好友送给我一盒手工巧克力。"
    ),

    Exercise(
        id = "u64_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s4_p1_m3_1", "巧克力", "qiǎokèlì", "cokelat"),
            MatchPairItem("u64_s4_p1_m3_2", "失败", "shībài", "gagal / kegagalan"),
            MatchPairItem("u64_s4_p1_m3_3", "经验", "jīngyàn", "pengalaman"),
            MatchPairItem("u64_s4_p1_m3_4", "手工", "shǒugōng", "buatan tangan")
        )
    ),

    Exercise(
        id = "u64_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cokelat",
        sentenceWithBlank = "巧克力 (________)",
        targetHanzi = "巧克力",
        targetPinyin = "qiǎokèlì",
        correctAnswer = "qiaokeli",
        keyboardKeys = listOf("q", "i", "a", "o", "k", "e", "l", "u", "b", "d", "g", "h"),
        audioToSpeak = "巧克力"
    ),

    Exercise(
        id = "u64_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan takut gagal karena kegagalan adalah ibu kesuksesan.",
        targetHanzi = "不要 害怕 失败 因为 失败 是 成功 之母",
        targetPinyin = "Búyào hàipà shībài yīnwèi shībài shì chénggōng zhīmǔ",
        wordChips = listOf("不要:Búyào", "害怕:hàipà", "失败:shībài", "因为:yīnwèi", "失败:shībài", "是:shì", "成功:chénggōng", "之母:zhīmǔ"),
        correctAnswer = "不要,害怕,失败,因为,失败,是,成功,之母",
        illustrationRes = 0,
        audioToSpeak = "不要害怕失败，因为失败是成功之母。"
    ),

    Exercise(
        id = "u64_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从 这次 失败 中 我们 学到 了 宝贵 经验 。",
        targetPinyin = "Cóng zhècì shībài zhōng wǒmen xuédào le bǎoguì jīngyàn .",
        targetTranslation = "Dari kegagalan kali ini kami belajar banyak pengalaman berharga.",
        correctAnswer = "Cóng zhècì shībài zhōng wǒmen xuédào le bǎoguì jīngyàn .\n从 这次 失败 中 我们 学到 了 宝贵 经验 。",
        options = listOf(
            "Cóng zhècì shībài zhōng wǒmen xuédào le bǎoguì jīngyàn .\n从 这次 失败 中 我们 学到 了 宝贵 经验 。",
            "Cóng zhèzuò gōngyuán li wǒmen kàndào le měilì fēngjǐng .\n从 这座 公园 里 我们 看到 了 美丽 风景 。",
            "Cóng zhèjiā shūdiàn li wǒmen mǎidào le Zhōngwén cídiǎn .\n从 这家 书店 里 我们 买到 了 中文 词典 。"
        ),
        audioToSpeak = "从这次失败中我们学到了宝贵经验。"
    ),

    Exercise(
        id = "u64_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "失败",
        targetPinyin = "shībài",
        targetTranslation = "gagal / kegagalan",
        correctAnswer = "gagal / kegagalan",
        audioToSpeak = "失败",
        pictureOptions = listOf(
            PictureOption("u64_s4_p1_opt7_1", "gagal / kegagalan", "", R.drawable.art_weather_rain, true),
            PictureOption("u64_s4_p1_opt7_2", "bernyanyi", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u64_s4_p1_opt7_3", "paman", "", R.drawable.art_rel_uncle, false),
            PictureOption("u64_s4_p1_opt7_4", "kalender", "", R.drawable.art_calendar_clock, false)
        )
    ),

    Exercise(
        id = "u64_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gagal / kegagalan",
        sentenceWithBlank = "失败 (________)",
        targetHanzi = "失败",
        targetPinyin = "shībài",
        correctAnswer = "shibai",
        keyboardKeys = listOf("s", "h", "i", "b", "a", "e", "o", "u", "d", "g", "j", "l"),
        audioToSpeak = "失败"
    ),

    Exercise(
        id = "u64_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kue cokelat hangat ini rasanya lezat sekali.",
        targetHanzi = "这块 热 巧克力 蛋糕 味道 香甜 极了",
        targetPinyin = "Zhèkuài rè qiǎokèlì dàngāo wèidào xiāngtián jíle",
        wordChips = listOf("这块:Zhèkuài", "热:rè", "巧克力:qiǎokèlì", "蛋糕:dàngāo", "味道:wèidào", "香甜:xiāngtián", "极了:jíle"),
        correctAnswer = "这块,热,巧克力,蛋糕,味道,香甜,极了",
        audioToSpeak = "这块热巧克力蛋糕味道香甜极了。"
    ),

    Exercise(
        id = "u64_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s4_p1_m10_1", "巧克力", "qiǎokèlì", "cokelat"),
            MatchPairItem("u64_s4_p1_m10_2", "失败", "shībài", "gagal / kegagalan"),
            MatchPairItem("u64_s4_p1_m10_3", "蛋糕", "dàngāo", "kue"),
            MatchPairItem("u64_s4_p1_m10_4", "害怕", "hàipà", "takut")
        )
    )
)

val bab64Stage4Part2Exercises = listOf(
    Exercise(
        id = "u64_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "师傅",
        targetPinyin = "shīfu",
        targetTranslation = "master / guru ahli",
        correctAnswer = "master / guru ahli",
        audioToSpeak = "师傅",
        pictureOptions = listOf(
            PictureOption("u64_s4_p2_opt1_1", "master / guru ahli", "", R.drawable.art_work_gentleman, true),
            PictureOption("u64_s4_p2_opt1_2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u64_s4_p2_opt1_3", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u64_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u64_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia belajar keterampilan tradisional bersama seorang master senior.",
        targetHanzi = "他 跟着 一位 老 师傅 学习 传统 手艺",
        targetPinyin = "Tā gēnzhe yíwèi lǎo shīfu xuéxí chuántǒng shǒuyì",
        wordChips = listOf("他:Tā", "跟着:gēnzhe", "一位:yíwèi", "老:lǎo", "师傅:shīfu", "学习:xuéxí", "传统:chuántǒng", "手艺:shǒuyì"),
        correctAnswer = "他,跟着,一位,老,师傅,学习,传统,手艺",
        audioToSpeak = "他跟着一位老师傅学习传统手艺。"
    ),

    Exercise(
        id = "u64_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s4_p2_m3_1", "师傅", "shīfu", "master / guru ahli"),
            MatchPairItem("u64_s4_p2_m3_2", "硕士", "shuòshì", "gelar magister (S2)"),
            MatchPairItem("u64_s4_p2_m3_3", "手艺", "shǒuyì", "keterampilan kerajinan"),
            MatchPairItem("u64_s4_p2_m3_4", "学位", "xuéwèi", "gelar akademik")
        )
    ),

    Exercise(
        id = "u64_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "master / pekerja terampil",
        sentenceWithBlank = "师傅 (________)",
        targetHanzi = "师傅",
        targetPinyin = "shīfu",
        correctAnswer = "shifu",
        keyboardKeys = listOf("s", "h", "i", "f", "u", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "师傅"
    ),

    Exercise(
        id = "u64_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak perempuan meraih gelar magister pendidikan bahasa tahun ini.",
        targetHanzi = "姐姐 今年 顺利 获得 了 教育 硕士 学位",
        targetPinyin = "Jiějie jīnnián shùnlì huòdé le jiàoyù shuòshì xuéwèi",
        wordChips = listOf("姐姐:Jiějie", "今年:jīnnián", "顺利:shùnlì", "获得:huòdé", "了:le", "教育:jiàoyù", "硕士:shuòshì", "学位:xuéwèi"),
        correctAnswer = "姐姐,今年,顺利,获得,了,教育,硕士,学位",
        illustrationRes = 0,
        audioToSpeak = "姐姐今年顺利获得了教育硕士学位。"
    ),

    Exercise(
        id = "u64_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "师傅 您好 ， 请问 这辆 公交车 经过 图书馆 吗 ？",
        targetPinyin = "Shīfu nínhǎo , qǐngwèn zhèliàng gōngjiāochē jīngguò túshūguǎn ma ?",
        targetTranslation = "Permisi Pak Sopir, apakah bus ini melewati perpustakaan?",
        correctAnswer = "Shīfu nínhǎo , qǐngwèn zhèliàng gōngjiāochē jīngguò túshūguǎn ma ?\n师傅 您好 ， 请问 这辆 公交车 经过 图书馆 吗 ？",
        options = listOf(
            "Shīfu nínhǎo , qǐngwèn zhèliàng gōngjiāochē jīngguò túshūguǎn ma ?\n师傅 您好 ， 请问 这辆 公交车 经过 图书馆 吗 ？",
            "Yīshēng nínhǎo , qǐngwèn zhèhé gǎnmàoyào měitiān chījǐcì ma ?\n医生 您好 ， 请问 这盒 感冒药 每天 吃几次 吗 ？",
            "Lǎoshī nínhǎo , qǐngwèn zhèpiān zuòwén zhōuwǔ jiāoshàngqù ma ?\n老师 您好 ， 请问 这篇 作文 周五 交上去 吗 ？"
        ),
        audioToSpeak = "师傅您好，请问这辆公交车经过图书馆吗？"
    ),

    Exercise(
        id = "u64_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "硕士",
        targetPinyin = "shuòshì",
        targetTranslation = "magister (S2)",
        correctAnswer = "magister (S2)",
        audioToSpeak = "硕士",
        pictureOptions = listOf(
            PictureOption("u64_s4_p2_opt7_1", "magister (S2)", "", R.drawable.art_person_murid, true),
            PictureOption("u64_s4_p2_opt7_2", "wajah", "", R.drawable.art_body_face, false),
            PictureOption("u64_s4_p2_opt7_3", "tetangga", "", R.drawable.art_rel_neighbor, false),
            PictureOption("u64_s4_p2_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u64_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gelar magister (S2)",
        sentenceWithBlank = "硕士 (________)",
        targetHanzi = "硕士",
        targetPinyin = "shuòshì",
        correctAnswer = "shuoshi",
        keyboardKeys = listOf("s", "h", "u", "o", "i", "a", "e", "b", "d", "g", "j", "l"),
        audioToSpeak = "硕士"
    ),

    Exercise(
        id = "u64_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia sedang menempuh program studi magister di universitas ternama.",
        targetHanzi = "她 正在 名牌 大学 攻读 硕士 课程",
        targetPinyin = "Tā zhèngzài míngpái dàxué gōngdú shuòshì kèchéng",
        wordChips = listOf("她:Tā", "正在:zhèngzài", "名牌:míngpái", "大学:dàxué", "攻读:gōngdú", "硕士:shuòshì", "课程:kèchéng"),
        correctAnswer = "她,正在,名牌,大学,攻读,硕士,课程",
        audioToSpeak = "她正在名牌大学攻读硕士课程。"
    ),

    Exercise(
        id = "u64_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s4_p2_m10_1", "巧克力", "qiǎokèlì", "cokelat"),
            MatchPairItem("u64_s4_p2_m10_2", "失败", "shībài", "gagal / kegagalan"),
            MatchPairItem("u64_s4_p2_m10_3", "师傅", "shīfu", "master / guru ahli"),
            MatchPairItem("u64_s4_p2_m10_4", "硕士", "shuòshì", "magister (S2)")
        )
    )
)
