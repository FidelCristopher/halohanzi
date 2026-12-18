package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab58Stage1Part1Exercises = listOf(
    Exercise(
        id = "u58_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得意",
        targetPinyin = "déyì",
        targetTranslation = "puas diri",
        correctAnswer = "puas diri",
        audioToSpeak = "得意",
        pictureOptions = listOf(
            PictureOption("u58_s1_p1_opt1_1", "puas diri", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u58_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u58_s1_p1_opt1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u58_s1_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u58_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meraih sedikit prestasi jangan sampai terlalu cepat puas diri.",
        targetHanzi = "取得 一点 成绩 不要 太 得意",
        targetPinyin = "Qǔdé yìdiǎn chéngjì búyào tài déyì",
        wordChips = listOf("取得:Qǔdé", "一点:yìdiǎn", "成绩:chéngjì", "不要:búyào", "太:tài", "得意:déyì"),
        correctAnswer = "取得,一点,成绩,不要,太,得意",
        audioToSpeak = "取得一点成绩不要太得意。"
    ),

    Exercise(
        id = "u58_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s1_p1_m3_1", "得意", "déyì", "puas diri / bangga"),
            MatchPairItem("u58_s1_p1_m3_2", "烦", "fán", "kesal / jengkel"),
            MatchPairItem("u58_s1_p1_m3_3", "成绩", "chéngjì", "nilai prestasi"),
            MatchPairItem("u58_s1_p1_m3_4", "安静", "ānjìng", "tenang sunyi")
        )
    ),

    Exercise(
        id = "u58_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bangga / puas diri",
        sentenceWithBlank = "得意 (________)",
        targetHanzi = "得意",
        targetPinyin = "déyì",
        correctAnswer = "deyi",
        keyboardKeys = listOf("d", "e", "y", "i", "a", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "得意"
    ),

    Exercise(
        id = "u58_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir-akhir ini pekerjaan sangat banyak sehingga hatinya agak kesal.",
        targetHanzi = "最近 事情 太 多 他 心里 有点 烦",
        targetPinyin = "Zuìjìn shìqing tài duō tā xīnlǐ yǒudiǎn fán",
        wordChips = listOf("最近:Zuìjìn", "事情:shìqing", "太:tài", "多:duō", "他:tā", "心里:xīnlǐ", "有点:yǒudiǎn", "烦:fán"),
        correctAnswer = "最近,事情,太,多,他,心里,有点,烦",
        illustrationRes = 0,
        audioToSpeak = "最近事情太多，他心里有点烦。"
    ),

    Exercise(
        id = "u58_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 的 吵闹 声音 让 人 很 烦",
        targetPinyin = "Wàimiàn de chǎonào shēngyīn ràng rén hěn fán",
        targetTranslation = "Suara bising di luar membuat semua orang merasa jengkel.",
        correctAnswer = "Wàimiàn de chǎonào shēngyīn ràng rén hěn fán\n外面 的 吵闹 声音 让 人 很 烦",
        options = listOf(
            "Wàimiàn de chǎonào shēngyīn ràng rén hěn fán\n外面 的 吵闹 声音 让 人 很 烦",
            "Gōngyuán de chūntiān fēngjǐng ràng rén hěn zuì\n公园 的 春天 风景 让 人 很 醉",
            "Jīntiān de kǎoshì tímù ràng tā hěn wěn\n今天 的 考试 题目 让 他 很 稳"
        ),
        audioToSpeak = "外面的吵闹声音让人很烦。"
    ),

    Exercise(
        id = "u58_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "烦",
        targetPinyin = "fán",
        targetTranslation = "kesal",
        correctAnswer = "kesal",
        audioToSpeak = "烦",
        pictureOptions = listOf(
            PictureOption("u58_s1_p1_opt7_1", "kesal", "", R.drawable.art_body_face, true),
            PictureOption("u58_s1_p1_opt7_2", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u58_s1_p1_opt7_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u58_s1_p1_opt7_4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u58_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kesal / jengkel",
        sentenceWithBlank = "烦 (________)",
        targetHanzi = "烦",
        targetPinyin = "fán",
        correctAnswer = "fan",
        keyboardKeys = listOf("f", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "烦"
    ),

    Exercise(
        id = "u58_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia tersenyum puas setelah berhasil memecahkan soal sulit itu.",
        targetHanzi = "解决 难题 后 他 得意 地 笑 了",
        targetPinyin = "Jiějué nántí hòu tā déyì de xiào le",
        wordChips = listOf("解决:Jiějué", "难题:nántí", "后:hòu", "他:tā", "得意:déyì", "地:de", "笑:xiào", "了:le"),
        correctAnswer = "解决,难题,后,他,得意,地,笑,了",
        audioToSpeak = "解决难题后，他得意地笑了。"
    ),

    Exercise(
        id = "u58_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s1_p1_m10_1", "得意", "déyì", "puas diri"),
            MatchPairItem("u58_s1_p1_m10_2", "烦", "fán", "kesal jengkel"),
            MatchPairItem("u58_s1_p1_m10_3", "难题", "nántí", "soal sulit"),
            MatchPairItem("u58_s1_p1_m10_4", "解决", "jiějué", "memecahkan")
        )
    )
)

val bab58Stage1Part2Exercises = listOf(
    Exercise(
        id = "u58_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "烦恼",
        targetPinyin = "fánnǎo",
        targetTranslation = "risau gelisah",
        correctAnswer = "risau gelisah",
        audioToSpeak = "烦恼",
        pictureOptions = listOf(
            PictureOption("u58_s1_p2_opt1_1", "risau gelisah", "", R.drawable.art_weather_cold, true),
            PictureOption("u58_s1_p2_opt1_2", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u58_s1_p2_opt1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u58_s1_p2_opt1_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u58_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan terus memikirkan hal kecil yang membuat hati risau.",
        targetHanzi = "别 为 这些 小事 感到 烦恼",
        targetPinyin = "Bié wèi zhèxiē xiǎoshì gǎndào fánnǎo",
        wordChips = listOf("别:Bié", "为:wèi", "这些:zhèxiē", "小事:xiǎoshì", "感到:gǎndào", "烦恼:fánnǎo"),
        correctAnswer = "别,为,这些,小事,感到,烦恼",
        audioToSpeak = "别为这些小事感到烦恼。"
    ),

    Exercise(
        id = "u58_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s1_p2_m3_1", "烦恼", "fánnǎo", "risau / kekhawatiran"),
            MatchPairItem("u58_s1_p2_m3_2", "放松", "fàngsōng", "bersantai / rileks"),
            MatchPairItem("u58_s1_p2_m3_3", "音乐", "yīnyuè", "musik melodi"),
            MatchPairItem("u58_s1_p2_m3_4", "周末", "zhōumò", "akhir pekan")
        )
    ),

    Exercise(
        id = "u58_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "khawatir / risau",
        sentenceWithBlank = "烦恼 (________)",
        targetHanzi = "烦恼",
        targetPinyin = "fánnǎo",
        correctAnswer = "fannao",
        keyboardKeys = listOf("f", "a", "n", "o", "e", "i", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "烦恼"
    ),

    Exercise(
        id = "u58_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengarkan musik lembut dapat membantu kita bersantai.",
        targetHanzi = "听 轻音乐 能 帮助 我们 放松 心情",
        targetPinyin = "Tīng qīngyīnyuè néng bāngzhù wǒmen fàngsōng xīnqíng",
        wordChips = listOf("听:Tīng", "轻音乐:qīngyīnyuè", "能:néng", "帮助:bāngzhù", "我们:wǒmen", "放松:fàngsōng", "心情:xīnqíng"),
        correctAnswer = "听,轻音乐,能,帮助,我们,放松,心情",
        illustrationRes = 0,
        audioToSpeak = "听轻音乐能帮助我们放松心情。"
    ),

    Exercise(
        id = "u58_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 周末 我们 去 公园 放松 一下",
        targetPinyin = "Zhège zhōumò wǒmen qù gōngyuán fàngsōng yíxià",
        targetTranslation = "Akhir pekan ini mari kita ke taman bersantai sejenak.",
        correctAnswer = "Zhège zhōumò wǒmen qù gōngyuán fàngsōng yíxià\n这个 周末 我们 去 公园 放松 一下",
        options = listOf(
            "Zhège zhōumò wǒmen qù gōngyuán fàngsōng yíxià\n这个 周末 我们 去 公园 放松 一下",
            "Míngtiān shàngwǔ tāmen qù jīchǎng yíngjiē kèrén\n明天 上午 他们 去 机场 迎接 客人",
            "Zuótiān xiàwǔ lǎoshī zài jiàoshì jiǎngjiě yǔfǎ\n昨天 下午 老师 在 教室 讲解 语法"
        ),
        audioToSpeak = "这个周末我们去公园放松一下。"
    ),

    Exercise(
        id = "u58_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放松",
        targetPinyin = "fàngsōng",
        targetTranslation = "bersantai",
        correctAnswer = "bersantai",
        audioToSpeak = "放松",
        pictureOptions = listOf(
            PictureOption("u58_s1_p2_opt7_1", "bersantai", "", R.drawable.art_action_sleep, true),
            PictureOption("u58_s1_p2_opt7_2", "ujian", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u58_s1_p2_opt7_3", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u58_s1_p2_opt7_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u58_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersantai / rileks",
        sentenceWithBlank = "放松 (________)",
        targetHanzi = "放松",
        targetPinyin = "fàngsōng",
        correctAnswer = "fangsong",
        keyboardKeys = listOf("f", "a", "n", "g", "s", "o", "e", "i", "u", "b", "d", "h"),
        audioToSpeak = "放松"
    ),

    Exercise(
        id = "u58_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berbicara dengan sahabat dapat melupakan segala kerisauan.",
        targetHanzi = "和 朋友 聊天 能 忘记 很多 烦恼",
        targetPinyin = "Hé péngyou liáotiān néng wàngjì hěnduō fánnǎo",
        wordChips = listOf("和:Hé", "朋友:péngyou", "聊天:liáotiān", "能:néng", "忘记:wàngjì", "很多:hěnduō", "烦恼:fánnǎo"),
        correctAnswer = "和,朋友,聊天,能,忘记,很多,烦恼",
        audioToSpeak = "和朋友聊天能忘记很多烦恼。"
    ),

    Exercise(
        id = "u58_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u58_s1_p2_m10_1", "得意", "déyì", "puas diri"),
            MatchPairItem("u58_s1_p2_m10_2", "烦", "fán", "kesal"),
            MatchPairItem("u58_s1_p2_m10_3", "烦恼", "fánnǎo", "kerisauan"),
            MatchPairItem("u58_s1_p2_m10_4", "放松", "fàngsōng", "bersantai")
        )
    )
)
