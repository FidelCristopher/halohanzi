package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 107 (NEW HSK 5) - STAGE 2: Sukacita, Optimisme & Kehangatan Hati
// =========================================================================

val bab107Stage2Part1Exercises = listOf(
    Exercise(
        id = "u107_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "纪录片",
        targetPinyin = "jìlùpiàn",
        targetTranslation = "film dokumenter",
        correctAnswer = "film dokumenter",
        audioToSpeak = "纪录片",
        pictureOptions = listOf(
            PictureOption("u107_s2_p1_o1_1", "film dokumenter", "", R.drawable.art_digi_camera, true),
            PictureOption("u107_s2_p1_o1_2", "minum air", "", R.drawable.art_action_drink, false),
            PictureOption("u107_s2_p1_o1_3", "kursi kayu", "", R.drawable.art_fam_chair, false),
            PictureOption("u107_s2_p1_o1_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u107_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Film dokumenter tentang alam ini sangat menarik ditonton.",
        targetHanzi = "这 部 关于 自然 的 纪录片 非常 精彩",
        targetPinyin = "Zhè bù guānyú zìrán de jìlùpiàn fēicháng jīngcǎi",
        wordChips = listOf("这:Zhè", "部:bù", "关于:guānyú", "自然:zìrán", "的:de", "纪录片:jìlùpiàn", "非常:fēicháng", "精彩:jīngcǎi"),
        correctAnswer = "这,部,关于,自然,的,纪录片,非常,精彩",
        audioToSpeak = "这部关于自然的纪录片非常精彩。"
    ),

    Exercise(
        id = "u107_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s2_p1_m1_1", "纪录片", "jìlùpiàn", "film dokumenter"),
            MatchPairItem("u107_s2_p1_m1_2", "加热", "jiārè", "memanaskan"),
            MatchPairItem("u107_s2_p1_m1_3", "牛奶", "niúnǎi", "susu sapi"),
            MatchPairItem("u107_s2_p1_m1_4", "精彩", "jīngcǎi", "menarik / memukau")
        )
    ),

    Exercise(
        id = "u107_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "film dokumenter",
        sentenceWithBlank = "纪录片 (________)",
        targetHanzi = "纪录片",
        targetPinyin = "jìlùpiàn",
        correctAnswer = "jilupian",
        keyboardKeys = listOf("j", "i", "l", "u", "p", "a", "n", "e", "o", "b", "d", "g"),
        audioToSpeak = "纪录片"
    ),

    Exercise(
        id = "u107_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Makanan ini sudah dingin, mari panaskan sebentar dulu.",
        targetHanzi = "这 份 饭菜 凉 了 先 加热 一下 吧",
        targetPinyin = "Zhè fèn fàncài liáng le xiān jiārè yíxià ba",
        wordChips = listOf("这:Zhè", "份:fèn", "饭菜:fàncài", "凉:liáng", "了:le", "先:xiān", "加热:jiārè", "一下:yíxià", "吧:ba"),
        correctAnswer = "这,份,饭菜,凉,了,先,加热,一下,吧",
        illustrationRes = 0,
        audioToSpeak = "这份饭菜凉了，先加热一下吧。"
    ),

    Exercise(
        id = "u107_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弟弟 上学 前 请 帮 他 加热 牛奶",
        targetPinyin = "Dìdi shàngxué qián qǐng bāng tā jiārè niúnǎi",
        targetTranslation = "Tolong panaskan segelas susu sebelum adik berangkat sekolah.",
        correctAnswer = "Dìdi shàngxué qián qǐng bāng tā jiārè niúnǎi\n弟弟 上学 前 请 帮 他 加热 牛奶",
        options = listOf(
            "Dìdi shàngxué qián qǐng bāng tā jiārè niúnǎi\n弟弟 上学 前 请 帮 他 加热 牛奶",
            "Dìdi fàngxué hòu dǎsuàn qù cāochǎng tī zúqiú\n弟弟 放学 后 打算 去 操场 踢 足球",
            "Mèimei zuótiān wǎnshang zhèngzài kètīng xiě zuòyè\n妹妹 昨天 晚上 正在 客厅 写 作业"
        ),
        audioToSpeak = "弟弟上学前请帮他加热牛奶。"
    ),

    Exercise(
        id = "u107_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加热",
        targetPinyin = "jiārè",
        targetTranslation = "memanaskan makanan",
        correctAnswer = "memanaskan makanan",
        audioToSpeak = "加热",
        pictureOptions = listOf(
            PictureOption("u107_s2_p1_o7_1", "memanaskan makanan", "", R.drawable.art_food_noodles, true),
            PictureOption("u107_s2_p1_o7_2", "hujan salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u107_s2_p1_o7_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u107_s2_p1_o7_4", "meja makan", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u107_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memanaskan",
        sentenceWithBlank = "加热 (________)",
        targetHanzi = "加热",
        targetPinyin = "jiārè",
        correctAnswer = "jiare",
        keyboardKeys = listOf("j", "i", "a", "r", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "加热"
    ),

    Exercise(
        id = "u107_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami menonton film dokumenter sejarah bersama di kelas.",
        targetHanzi = "我们 在 教室 里 一起 观看 历史 纪录片",
        targetPinyin = "Wǒmen zài jiàoshì lǐ yìqǐ guānkàn lìshǐ jìlùpiàn",
        wordChips = listOf("我们:Wǒmen", "在:zài", "教室:jiàoshì", "里:lǐ", "一起:yìqǐ", "观看:guānkàn", "历史:lìshǐ", "纪录片:jìlùpiàn"),
        correctAnswer = "我们,在,教室,里,一起,观看,历史,纪录片",
        audioToSpeak = "我们在教室里一起观看历史纪录片。"
    ),

    Exercise(
        id = "u107_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s2_p1_m2_1", "纪录片", "jìlùpiàn", "dokumenter"),
            MatchPairItem("u107_s2_p1_m2_2", "加热", "jiārè", "menghangatkan"),
            MatchPairItem("u107_s2_p1_m2_3", "历史", "lìshǐ", "sejarah"),
            MatchPairItem("u107_s2_p1_m2_4", "饭菜", "fàncài", "hidangan makan")
        )
    )
)

val bab107Stage2Part2Exercises = listOf(
    Exercise(
        id = "u107_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "惊喜",
        targetPinyin = "jīngxǐ",
        targetTranslation = "kejutan menyenangkan",
        correctAnswer = "kejutan menyenangkan",
        audioToSpeak = "惊喜",
        pictureOptions = listOf(
            PictureOption("u107_s2_p2_o1_1", "kejutan menyenangkan", "", R.drawable.art_etq_gift, true),
            PictureOption("u107_s2_p2_o1_2", "stasiun kereta", "", R.drawable.art_trans_train_station, false),
            PictureOption("u107_s2_p2_o1_3", "nasi putih", "", R.drawable.art_food_rice, false),
            PictureOption("u107_s2_p2_o1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u107_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teman-teman menyiapkan kejutan ulang tahun yang hangat untuknya.",
        targetHanzi = "朋友们 为 她 准备 了 一个 生日 惊喜",
        targetPinyin = "Péngyoumen wèi tā zhǔnbèi le yíge shēngrì jīngxǐ",
        wordChips = listOf("朋友们:Péngyoumen", "为:wèi", "她:tā", "准备:zhǔnbèi", "了:le", "一个:yíge", "生日:shēngrì", "惊喜:jīngxǐ"),
        correctAnswer = "朋友们,为,她,准备,了,一个,生日,惊喜",
        audioToSpeak = "朋友们为她准备了一个生日惊喜。"
    ),

    Exercise(
        id = "u107_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s2_p2_m1_1", "惊喜", "jīngxǐ", "kejutan bahagia"),
            MatchPairItem("u107_s2_p2_m1_2", "客观", "kèguān", "objektif"),
            MatchPairItem("u107_s2_p2_m1_3", "分析", "fēnxī", "menganalisis"),
            MatchPairItem("u107_s2_p2_m1_4", "公正", "gōngzhèng", "adil")
        )
    ),

    Exercise(
        id = "u107_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kejutan menyenangkan",
        sentenceWithBlank = "惊喜 (________)",
        targetHanzi = "惊喜",
        targetPinyin = "jīngxǐ",
        correctAnswer = "jingxi",
        keyboardKeys = listOf("j", "i", "n", "g", "x", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "惊喜"
    ),

    Exercise(
        id = "u107_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita harus menganalisis setiap persoalan secara objektif.",
        targetHanzi = "我们 应该 客观 地 分析 每 一个 问题",
        targetPinyin = "Wǒmen yīnggāi kèguān de fēnxī měi yíge wèntí",
        wordChips = listOf("我们:Wǒmen", "应该:yīnggāi", "客观:kèguān", "地:de", "分析:fēnxī", "每:měi", "一个:yíge", "问题:wèntí"),
        correctAnswer = "我们,应该,客观,地,分析,每,一个,问题",
        illustrationRes = 0,
        audioToSpeak = "我们应该客观地分析每一个问题。"
    ),

    Exercise(
        id = "u107_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 份 报告 给出 了 客观 公正 的 评价",
        targetPinyin = "Zhè fèn bàogào gěichū le kèguān gōngzhèng de píngjià",
        targetTranslation = "Laporan ini memberikan penilaian yang objektif dan adil.",
        correctAnswer = "Zhè fèn bàogào gěichū le kèguān gōngzhèng de píngjià\n这 份 报告 给出 了 客观 公正 的 评价",
        options = listOf(
            "Zhè fèn bàogào gěichū le kèguān gōngzhèng de píngjià\n这 份 报告 给出 了 客观 公正 的 评价",
            "Zhè běn xiǎoshuō jiǎngshù le fēicháng yǒuqù de gùshi\n这 本 小说 讲述 了 非常 有趣 的 故事",
            "Míngtiān shàngwǔ wǒmen jìhuà qù bówùguǎn cānguān\n明天 上午 我们 计划 去 博物馆 参观"
        ),
        audioToSpeak = "这份报告给出了客观公正的评价。"
    ),

    Exercise(
        id = "u107_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "客观",
        targetPinyin = "kèguān",
        targetTranslation = "objektif / seimbang",
        correctAnswer = "objektif / seimbang",
        audioToSpeak = "客观",
        pictureOptions = listOf(
            PictureOption("u107_s2_p2_o7_1", "objektif / seimbang", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u107_s2_p2_o7_2", "burung berkicau", "", R.drawable.art_nature_bird, false),
            PictureOption("u107_s2_p2_o7_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u107_s2_p2_o7_4", "kamar tidur", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u107_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "objektif",
        sentenceWithBlank = "客观 (________)",
        targetHanzi = "客观",
        targetPinyin = "kèguān",
        correctAnswer = "keguan",
        keyboardKeys = listOf("k", "e", "g", "u", "a", "n", "i", "o", "b", "d", "h", "j"),
        audioToSpeak = "客观"
    ),

    Exercise(
        id = "u107_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berita keberhasilan itu memberi kejutan bahagia bagi keluarga.",
        targetHanzi = "成功 的 消息 给 家人 带来 了 惊喜",
        targetPinyin = "Chénggōng de xiāoxi gěi jiārén dàilái le jīngxǐ",
        wordChips = listOf("成功:Chénggōng", "的:de", "消息:xiāoxi", "给:gěi", "家人:jiārén", "带来:dàilái", "了:le", "惊喜:jīngxǐ"),
        correctAnswer = "成功,的,消息,给,家人,带来,了,惊喜",
        audioToSpeak = "成功的消息给家人带来了惊喜。"
    ),

    Exercise(
        id = "u107_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u107_s2_p2_m2_1", "纪录片", "jìlùpiàn", "film dokumenter"),
            MatchPairItem("u107_s2_p2_m2_2", "加热", "jiārè", "memanaskan"),
            MatchPairItem("u107_s2_p2_m2_3", "惊喜", "jīngxǐ", "kejutan bahagia"),
            MatchPairItem("u107_s2_p2_m2_4", "客观", "kèguān", "objektif")
        )
    )
)
