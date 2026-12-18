package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab85Stage3Part1Exercises = listOf(
    Exercise(
        id = "u85_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "距离",
        targetPinyin = "jùlí",
        targetTranslation = "jarak",
        correctAnswer = "jarak",
        audioToSpeak = "距离",
        pictureOptions = listOf(
            PictureOption("u85_s3_p1_opt1_1", "jarak", "", R.drawable.art_pos_front, true),
            PictureOption("u85_s3_p1_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u85_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u85_s3_p1_opt1_4", "murid", "", R.drawable.art_person_murid, false)
        )
    ),

    Exercise(
        id = "u85_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jarak dari Jakarta ke Bandung kira-kira seratus lima puluh kilometer.",
        targetHanzi = "从 雅加达 到 万隆 的 距离 大约 一百五十 公里 。",
        targetPinyin = "Cóng Yǎjiādá dào Wànlóng de jùlí dàyuē yìbǎiwǔshí gōnglǐ .",
        wordChips = listOf("从:Cóng", "雅加达:Yǎjiādá", "到:dào", "万隆:Wànlóng", "的:de", "距离:jùlí", "大约:dàyuē", "一百五十:yìbǎiwǔshí", "公里:gōnglǐ", "。:."),
        correctAnswer = "从,雅加达,到,万隆,的,距离,大约,一百五十,公里,。",
        audioToSpeak = "从雅加达到万隆的距离大约一百五十公里。"
    ),

    Exercise(
        id = "u85_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s3_p1_m3_1", "距离", "jùlí", "jarak"),
            MatchPairItem("u85_s3_p1_m3_2", "南部", "nánbù", "bagian selatan"),
            MatchPairItem("u85_s3_p1_m3_3", "公里", "gōnglǐ", "kilometer"),
            MatchPairItem("u85_s3_p1_m3_4", "大约", "dàyuē", "kira-kira")
        )
    ),

    Exercise(
        id = "u85_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jarak",
        sentenceWithBlank = "距离 (________)",
        targetHanzi = "距离",
        targetPinyin = "jùlí",
        correctAnswer = "juli",
        keyboardKeys = listOf("j", "u", "l", "i", "a", "e", "o", "n", "g", "b", "c", "h"),
        audioToSpeak = "距离"
    ),

    Exercise(
        id = "u85_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Wilayah bagian selatan iklimnya hangat dan sepanjang tahun hijau.",
        targetHanzi = "南部 地区 气候 温暖 ， 四季 如春 。",
        targetPinyin = "Nánbù dìqū qìhòu wēnnuǎn , sìjì rúchūn .",
        wordChips = listOf("南部:Nánbù", "地区:dìqū", "气候:qìhòu", "温暖:wēnnuǎn", "，:,", "四季:sìjì", "如春:rúchūn", "。:."),
        correctAnswer = "南部,地区,气候,温暖,，,四季,如春,。",
        illustrationRes = 0,
        audioToSpeak = "南部地区气候温暖，四季如春。"
    ),

    Exercise(
        id = "u85_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "两 座 城市 之间 距离 虽然 很 远 ， 但 交通 便利 。",
        targetPinyin = "Liǎng zuò chéngshì zhījiān jùlí suīrán hěn yuǎn , dàn jiāotōng biànlì .",
        targetTranslation = "Meskipun jarak antara kedua kota sangat jauh, transportasinya praktis.",
        correctAnswer = "Liǎng zuò chéngshì zhījiān jùlí suīrán hěn yuǎn , dàn jiāotōng biànlì .\n两 座 城市 之间 距离 虽然 很 远 ， 但 交通 便利 。",
        options = listOf(
            "Liǎng zuò chéngshì zhījiān jùlí suīrán hěn yuǎn , dàn jiāotōng biànlì .\n两 座 城市 之间 距离 虽然 很 远 ， 但 交通 便利 。",
            "Gēge měi gè xīngqītiān dōu qù yóuyǒngguǎn duànliàn shēntǐ .\n哥哥 每 个 星期天 都 去 游泳馆 锻炼 身体 。",
            "Zhè jiàn chènshān de miànliào fēicháng shūfu érqiě tòuqì .\n这 件 衬衫 的 面料 非常 舒服 而且 透气 。"
        ),
        audioToSpeak = "两座城市之间距离虽然很远，但交通便利。"
    ),

    Exercise(
        id = "u85_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "南部",
        targetPinyin = "nánbù",
        targetTranslation = "bagian selatan",
        correctAnswer = "bagian selatan",
        audioToSpeak = "南部",
        pictureOptions = listOf(
            PictureOption("u85_s3_p1_opt7_1", "bagian selatan", "", R.drawable.art_pos_down, true),
            PictureOption("u85_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u85_s3_p1_opt7_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u85_s3_p1_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u85_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagian selatan",
        sentenceWithBlank = "南部 (________)",
        targetHanzi = "南部",
        targetPinyin = "nánbù",
        correctAnswer = "nanbu",
        keyboardKeys = listOf("n", "a", "b", "u", "e", "i", "o", "g", "c", "d", "h", "k"),
        audioToSpeak = "南部"
    ),

    Exercise(
        id = "u85_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Wilayah bagian selatan terkenal dengan pemandangan sungai dan pegunungan hijau.",
        targetHanzi = "南部 以 秀丽 的 山水 风景 而 闻名 。",
        targetPinyin = "Nánbù yǐ xiùlì de shānshuǐ fēngjǐng ér wénmíng .",
        wordChips = listOf("南部:Nánbù", "以:yǐ", "秀丽:xiùlì", "的:de", "山水:shānshuǐ", "风景:fēngjǐng", "而:ér", "闻名:wénmíng", "。:."),
        correctAnswer = "南部,以,秀丽,的,山水,风景,而,闻名,。",
        audioToSpeak = "南部以秀丽的山水风景而闻名。"
    ),

    Exercise(
        id = "u85_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s3_p1_m10_1", "距离", "jùlí", "rentang jarak"),
            MatchPairItem("u85_s3_p1_m10_2", "南部", "nánbù", "wilayah selatan"),
            MatchPairItem("u85_s3_p1_m10_3", "温暖", "wēnnuǎn", "hangat"),
            MatchPairItem("u85_s3_p1_m10_4", "山水", "shānshuǐ", "gunung & air")
        )
    )
)

val bab85Stage3Part2Exercises = listOf(
    Exercise(
        id = "u85_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "农村",
        targetPinyin = "nóngcūn",
        targetTranslation = "pedesaan",
        correctAnswer = "pedesaan",
        audioToSpeak = "农村",
        pictureOptions = listOf(
            PictureOption("u85_s3_p2_opt1_1", "pedesaan", "", R.drawable.art_fam_home, true),
            PictureOption("u85_s3_p2_opt1_2", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u85_s3_p2_opt1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u85_s3_p2_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u85_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dalam beberapa tahun terakhir, kehidupan di daerah pedesaan berkembang sangat pesat.",
        targetHanzi = "近 几 年 ， 农村 的 变化 非常 大 。",
        targetPinyin = "Jìn jǐ nián , nóngcūn de biànhuà fēicháng dà .",
        wordChips = listOf("近:Jìn", "几:jǐ", "年:nián", "，:,", "农村:nóngcūn", "的:de", "变化:biànhuà", "非常:fēicháng", "大:dà", "。:."),
        correctAnswer = "近,几,年,，,农村,的,变化,非常,大,。",
        audioToSpeak = "近几年，农村的变化非常大。"
    ),

    Exercise(
        id = "u85_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s3_p2_m3_1", "农村", "nóngcūn", "daerah pedesaan"),
            MatchPairItem("u85_s3_p2_m3_2", "期中", "qīzhōng", "tengah semester"),
            MatchPairItem("u85_s3_p2_m3_3", "变化", "biànhuà", "perubahan"),
            MatchPairItem("u85_s3_p2_m3_4", "考试", "kǎoshì", "ujian")
        )
    ),

    Exercise(
        id = "u85_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pedesaan",
        sentenceWithBlank = "农村 (________)",
        targetHanzi = "农村",
        targetPinyin = "nóngcūn",
        correctAnswer = "nongcun",
        keyboardKeys = listOf("n", "o", "g", "c", "u", "a", "e", "i", "b", "d", "h", "k"),
        audioToSpeak = "农村"
    ),

    Exercise(
        id = "u85_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Minggu depan adalah ujian tengah semester mata pelajaran geografi.",
        targetHanzi = "下周 就 是 我们 的 地理 期中 考试 了 。",
        targetPinyin = "Xiàzhōu jiù shì wǒmen de dìlǐ qīzhōng kǎoshì le .",
        wordChips = listOf("下周:Xiàzhōu", "就:jiù", "是:shì", "我们:wǒmen", "的:de", "地理:dìlǐ", "期中:qīzhōng", "考试:kǎoshì", "了:le", "。:."),
        correctAnswer = "下周,就,是,我们,的,地理,期中,考试,了,。",
        illustrationRes = 0,
        audioToSpeak = "下周就是我们的地理期中考试了。"
    ),

    Exercise(
        id = "u85_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "农村 空气 清新 ， 适合 放松 心情 和 度假 。",
        targetPinyin = "Nóngcūn kōngqì qīngxīn , shìhé fàngsōng xīnqíng hé dùjià .",
        targetTranslation = "Udara pedesaan segar, sangat cocok untuk menenangkan pikiran dan berlibur.",
        correctAnswer = "Nóngcūn kōngqì qīngxīn , shìhé fàngsōng xīnqíng hé dùjià .\n农村 空气 清新 ， 适合 放松 心情 和 度假 。",
        options = listOf(
            "Nóngcūn kōngqì qīngxīn , shìhé fàngsōng xīnqíng hé dùjià .\n农村 空气 清新 ， 适合 放松 心情 和 度假 。",
            "Māma zài chúfáng lǐ zuò le yì guō rèhūhū de niúròutāng .\n妈妈 在 厨房 里 做 了 一 锅 热乎乎 的 牛肉汤 。",
            "Zuótiān xiàwǔ wǒ hé péngyou qù shūdiàn mǎi le xīn cídiǎn .\n昨天 下午 我 和 朋友 去 书店 买 了 新 词典 。"
        ),
        audioToSpeak = "农村空气清新，适合放松心情和度假。"
    ),

    Exercise(
        id = "u85_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "期中",
        targetPinyin = "qīzhōng",
        targetTranslation = "tengah semester",
        correctAnswer = "tengah semester",
        audioToSpeak = "期中",
        pictureOptions = listOf(
            PictureOption("u85_s3_p2_opt7_1", "tengah semester", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u85_s3_p2_opt7_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u85_s3_p2_opt7_3", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u85_s3_p2_opt7_4", "sehat", "", R.drawable.art_med_healthy, false)
        )
    ),

    Exercise(
        id = "u85_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tengah semester",
        sentenceWithBlank = "期中 (________)",
        targetHanzi = "期中",
        targetPinyin = "qīzhōng",
        correctAnswer = "qizhong",
        keyboardKeys = listOf("q", "i", "z", "h", "o", "n", "g", "a", "e", "u", "b", "d"),
        audioToSpeak = "期中"
    ),

    Exercise(
        id = "u85_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Untuk menghadapi ujian tengah semester, siswa rajin mengulang peta dunia.",
        targetHanzi = "为了 准备 期中 考试 ， 大家 认真 复习 地图 。",
        targetPinyin = "Wèile zhǔnbèi qīzhōng kǎoshì , dàjiā rènzhēn fùxí dìtú .",
        wordChips = listOf("为了:Wèile", "准备:zhǔnbèi", "期中:qīzhōng", "考试:kǎoshì", "，:,", "大家:dàjiā", "认真:rènzhēn", "复习:fùxí", "地图:dìtú", "。:."),
        correctAnswer = "为了,准备,期中,考试,，,大家,认真,复习,地图,。",
        audioToSpeak = "为了准备期中考试，大家认真复习地图。"
    ),

    Exercise(
        id = "u85_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u85_s3_p2_m10_1", "农村", "nóngcūn", "pedesaan"),
            MatchPairItem("u85_s3_p2_m10_2", "期中", "qīzhōng", "pertengahan semester"),
            MatchPairItem("u85_s3_p2_m10_3", "复习", "fùxí", "mengulang pelajaran"),
            MatchPairItem("u85_s3_p2_m10_4", "放松", "fàngsōng", "bersantai")
        )
    )
)
