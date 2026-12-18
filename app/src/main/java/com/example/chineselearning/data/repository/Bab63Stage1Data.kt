package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 63: Membaca, Menulis & Literasi Bahasa - STAGE 1
// =========================================================================

val bab63Stage1Part1Exercises = listOf(
    Exercise(
        id = "u63_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "词语",
        targetPinyin = "cíyǔ",
        targetTranslation = "kata dan frasa",
        correctAnswer = "kata dan frasa",
        audioToSpeak = "词语",
        pictureOptions = listOf(
            PictureOption("u63_s1_p1_opt1_1", "kata dan frasa", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u63_s1_p1_opt1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u63_s1_p1_opt1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u63_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u63_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Guru menjelaskan makna beberapa kata baru di kelas.",
        targetHanzi = "老师 在 课堂 上 解释 几个 新 词语",
        targetPinyin = "Lǎoshī zài kètáng shang jiěshì jǐge xīn cíyǔ",
        wordChips = listOf("老师:Lǎoshī", "在:zài", "课堂:kètáng", "上:shang", "解释:jiěshì", "几个:jǐge", "新:xīn", "词语:cíyǔ"),
        correctAnswer = "老师,在,课堂,上,解释,几个,新,词语",
        audioToSpeak = "老师在课堂上解释几个新词语。"
    ),

    Exercise(
        id = "u63_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s1_p1_m3_1", "词语", "cíyǔ", "kata / frasa"),
            MatchPairItem("u63_s1_p1_m3_2", "翻译", "fānyì", "menerjemahkan"),
            MatchPairItem("u63_s1_p1_m3_3", "课堂", "kètáng", "ruang kelas"),
            MatchPairItem("u63_s1_p1_m3_4", "解释", "jiěshì", "menjelaskan")
        )
    ),

    Exercise(
        id = "u63_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kata / frasa",
        sentenceWithBlank = "词语 (________)",
        targetHanzi = "词语",
        targetPinyin = "cíyǔ",
        correctAnswer = "ciyu",
        keyboardKeys = listOf("c", "i", "y", "u", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "词语"
    ),

    Exercise(
        id = "u63_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia menerjemahkan novel ini ke dalam bahasa Mandarin.",
        targetHanzi = "她 把 这本 小说 翻译 成 了 中文",
        targetPinyin = "Tā bǎ zhèběn xiǎoshuō fānyì chéng le Zhōngwén",
        wordChips = listOf("她:Tā", "把:bǎ", "这本:zhèběn", "小说:xiǎoshuō", "翻译:fānyì", "成:chéng", "了:le", "中文:Zhōngwén"),
        correctAnswer = "她,把,这本,小说,翻译,成,了,中文",
        illustrationRes = 0,
        audioToSpeak = "她把这本小说翻译成了中文。"
    ),

    Exercise(
        id = "u63_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 能 帮 我 翻译 这句 话 吗 ？",
        targetPinyin = "Nǐ néng bāng wǒ fānyì zhèjù huà ma ?",
        targetTranslation = "Bisakah kamu membantuku menerjemahkan kalimat ini?",
        correctAnswer = "Nǐ néng bāng wǒ fānyì zhèjù huà ma ?\n你 能 帮 我 翻译 这句 话 吗 ？",
        options = listOf(
            "Nǐ néng bāng wǒ fānyì zhèjù huà ma ?\n你 能 帮 我 翻译 这句 话 吗 ？",
            "Nǐ néng bāng wǒ gòumǎi zhèjiàn yīfu ma ?\n你 能 帮 我 购买 这件 衣服 吗 ？",
            "Nǐ néng bāng wǒ xiūlǐ zhètái diànnǎo ma ?\n你 能 帮 我 修理 这台 电脑 吗 ？"
        ),
        audioToSpeak = "你能帮我翻译这句话吗？"
    ),

    Exercise(
        id = "u63_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "翻译",
        targetPinyin = "fānyì",
        targetTranslation = "menerjemahkan",
        correctAnswer = "menerjemahkan",
        audioToSpeak = "翻译",
        pictureOptions = listOf(
            PictureOption("u63_s1_p1_opt7_1", "menerjemahkan", "", R.drawable.art_edu_study, true),
            PictureOption("u63_s1_p1_opt7_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u63_s1_p1_opt7_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u63_s1_p1_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u63_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerjemahkan / terjemahan",
        sentenceWithBlank = "翻译 (________)",
        targetHanzi = "翻译",
        targetPinyin = "fānyì",
        correctAnswer = "fanyi",
        keyboardKeys = listOf("f", "a", "n", "y", "i", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "翻译"
    ),

    Exercise(
        id = "u63_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus memahami pemakaian akurat kata ini.",
        targetHanzi = "我们 要 掌握 这个 词语 的 准确 用法",
        targetPinyin = "Wǒmen yào zhǎngwò zhège cíyǔ de zhǔnquè yòngfǎ",
        wordChips = listOf("我们:Wǒmen", "要:yào", "掌握:zhǎngwò", "这个:zhège", "词语:cíyǔ", "的:de", "准确:zhǔnquè", "用法:yòngfǎ"),
        correctAnswer = "我们,要,掌握,这个,词语,的,准确,用法",
        audioToSpeak = "我们要掌握这个词语的准确用法。"
    ),

    Exercise(
        id = "u63_s1_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s1_p1_m10_1", "词语", "cíyǔ", "kata / frasa"),
            MatchPairItem("u63_s1_p1_m10_2", "翻译", "fānyì", "terjemahan"),
            MatchPairItem("u63_s1_p1_m10_3", "小说", "xiǎoshuō", "novel"),
            MatchPairItem("u63_s1_p1_m10_4", "用法", "yòngfǎ", "cara pemakaian")
        )
    )
)

val bab63Stage1Part2Exercises = listOf(
    Exercise(
        id = "u63_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "父母",
        targetPinyin = "fùmǔ",
        targetTranslation = "orang tua",
        correctAnswer = "orang tua",
        audioToSpeak = "父母",
        pictureOptions = listOf(
            PictureOption("u63_s1_p2_opt1_1", "orang tua", "", R.drawable.art_rel_couple, true),
            PictureOption("u63_s1_p2_opt1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u63_s1_p2_opt1_3", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u63_s1_p2_opt1_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u63_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap akhir pekan saya menelepon orang tua di kampung.",
        targetHanzi = "每个 周末 我 都 给 老家 的 父母 打电话",
        targetPinyin = "Měige zhōumò wǒ dōu gěi lǎojiā de fùmǔ dǎdiànhuà",
        wordChips = listOf("每个:Měige", "周末:zhōumò", "我:wǒ", "都:dōu", "给:gěi", "老家:lǎojiā", "的:de", "父母:fùmǔ", "打电话:dǎdiànhuà"),
        correctAnswer = "每个,周末,我,都,给,老家,的,父母,打电话",
        audioToSpeak = "每个周末我都给老家的父母打电话。"
    ),

    Exercise(
        id = "u63_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s1_p2_m3_1", "父母", "fùmǔ", "orang tua"),
            MatchPairItem("u63_s1_p2_m3_2", "回信", "huíxìn", "membalas surat"),
            MatchPairItem("u63_s1_p2_m3_3", "老家", "lǎojiā", "kampung halaman"),
            MatchPairItem("u63_s1_p2_m3_4", "关心", "guānxīn", "peduli / perhatian")
        )
    ),

    Exercise(
        id = "u63_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang tua",
        sentenceWithBlank = "父母 (________)",
        targetHanzi = "父母",
        targetPinyin = "fùmǔ",
        correctAnswer = "fumu",
        keyboardKeys = listOf("f", "u", "m", "a", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "父母"
    ),

    Exercise(
        id = "u63_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah menerima surat sahabat dia segera menulis balasan.",
        targetHanzi = "收到 好友 的 来信 后 他 马上 写 回信",
        targetPinyin = "Shōudào hǎoyǒu de láixìn hòu tā mǎshàng xiě huíxìn",
        wordChips = listOf("收到:Shōudào", "好友:hǎoyǒu", "的:de", "来信:láixìn", "后:hòu", "他:tā", "马上:mǎshàng", "写:xiě", "回信:huíxìn"),
        correctAnswer = "收到,好友,的,来信,后,他,马上,写,回信",
        illustrationRes = 0,
        audioToSpeak = "收到好友的来信后他马上写回信。"
    ),

    Exercise(
        id = "u63_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 非常 期待 收到 父母 的 回信 。",
        targetPinyin = "Wǒ fēicháng qīdài shōudào fùmǔ de huíxìn .",
        targetTranslation = "Saya sangat menantikan surat balasan dari orang tua.",
        correctAnswer = "Wǒ fēicháng qīdài shōudào fùmǔ de huíxìn .\n我 非常 期待 收到 父母 的 回信 。",
        options = listOf(
            "Wǒ fēicháng qīdài shōudào fùmǔ de huíxìn .\n我 非常 期待 收到 父母 的 回信 。",
            "Wǒ fēicháng qīdài cānguān péngyou de wòshì .\n我 非常 期待 参观 朋友 的 卧室 。",
            "Wǒ fēicháng qīdài pǐncháng cāntīng de miàntiáo .\n我 非常 期待 品尝 餐厅 的 面条 。"
        ),
        audioToSpeak = "我非常期待收到父母的回信。"
    ),

    Exercise(
        id = "u63_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回信",
        targetPinyin = "huíxìn",
        targetTranslation = "membalas surat",
        correctAnswer = "membalas surat",
        audioToSpeak = "回信",
        pictureOptions = listOf(
            PictureOption("u63_s1_p2_opt7_1", "membalas surat", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u63_s1_p2_opt7_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u63_s1_p2_opt7_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u63_s1_p2_opt7_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u63_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membalas surat / balasan",
        sentenceWithBlank = "回信 (________)",
        targetHanzi = "回信",
        targetPinyin = "huíxìn",
        correctAnswer = "huixin",
        keyboardKeys = listOf("h", "u", "i", "x", "n", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "回信"
    ),

    Exercise(
        id = "u63_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Orang tua selalu mendukung impian belajar saya.",
        targetHanzi = "父母 一直 非常 支持 我 的 学习 梦想",
        targetPinyin = "Fùmǔ yìzhí fēicháng zhīchí wǒ de xuéxí mèngxiǎng",
        wordChips = listOf("父母:Fùmǔ", "一直:yìzhí", "非常:fēicháng", "支持:zhīchí", "我:wǒ", "的:de", "学习:xuéxí", "梦想:mèngxiǎng"),
        correctAnswer = "父母,一直,非常,支持,我,的,学习,梦想",
        audioToSpeak = "父母一直非常支持我的学习梦想。"
    ),

    Exercise(
        id = "u63_s1_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u63_s1_p2_m10_1", "词语", "cíyǔ", "kata / frasa"),
            MatchPairItem("u63_s1_p2_m10_2", "翻译", "fānyì", "menerjemahkan"),
            MatchPairItem("u63_s1_p2_m10_3", "父母", "fùmǔ", "orang tua"),
            MatchPairItem("u63_s1_p2_m10_4", "回信", "huíxìn", "surat balasan")
        )
    )
)
