package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 110 (NEW HSK 5) - STAGE 3: Persahabatan, Kekerabatan & Solidaritas
// =========================================================================

val bab110Stage3Part1Exercises = listOf(
    Exercise(
        id = "u110_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "良好",
        targetPinyin = "liánghǎo",
        targetTranslation = "baik / positif",
        correctAnswer = "baik / positif",
        audioToSpeak = "良好",
        pictureOptions = listOf(
            PictureOption("u110_s3_p1_o1_1", "baik / positif", "", R.drawable.art_med_healthy, true),
            PictureOption("u110_s3_p1_o1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u110_s3_p1_o1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u110_s3_p1_o1_4", "restoran", "", R.drawable.art_food_restaurant, false)
        )
    ),

    Exercise(
        id = "u110_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Membiasakan pola hidup sehat sejak kecil sangatlah baik.",
        targetHanzi = "从小 养成 良好 的 生活 习惯 很 重要",
        targetPinyin = "Cóngxiǎo yǎngchéng liánghǎo de shēnghuó xíguàn hěn zhòngyào",
        wordChips = listOf("从小:Cóngxiǎo", "养成:yǎngchéng", "良好:liánghǎo", "的:de", "生活:shēnghuó", "习惯:xíguàn", "很:hěn", "重要:zhòngyào"),
        correctAnswer = "从小,养成,良好,的,生活,习惯,很,重要",
        audioToSpeak = "从小养成良好的生活习惯很重要。"
    ),

    Exercise(
        id = "u110_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s3_p1_m1_1", "良好", "liánghǎo", "baik / positif"),
            MatchPairItem("u110_s3_p1_m1_2", "密切", "mìqiè", "erat / akrab"),
            MatchPairItem("u110_s3_p1_m1_3", "习惯", "xíguàn", "kebiasaan"),
            MatchPairItem("u110_s3_p1_m1_4", "联系", "liánxì", "hubungan / kontak")
        )
    ),

    Exercise(
        id = "u110_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baik / positif",
        sentenceWithBlank = "良好 (________)",
        targetHanzi = "良好",
        targetPinyin = "liánghǎo",
        correctAnswer = "lianghao",
        keyboardKeys = listOf("l", "i", "a", "n", "g", "h", "o", "e", "u", "b", "d", "j"),
        audioToSpeak = "良好"
    ),

    Exercise(
        id = "u110_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kedua sekolah menjaga hubungan kerja sama yang sangat erat.",
        targetHanzi = "两 所 学校 保持 着 密切 的 合作 关系",
        targetPinyin = "Liǎng suǒ xuéxiào bǎochí zhe mìqiè de hézuò guānxi",
        wordChips = listOf("两:Liǎng", "所:suǒ", "学校:xuéxiào", "保持:bǎochí", "着:zhe", "密切:mìqiè", "的:de", "合作:hézuò", "关系:guānxi"),
        correctAnswer = "两,所,学校,保持,着,密切,的,合作,关系",
        illustrationRes = 0,
        audioToSpeak = "两所学校保持着密切的合作关系。"
    ),

    Exercise(
        id = "u110_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "身体 健康 与 每天 锻炼 有 密切 关系",
        targetPinyin = "Shēntǐ jiànkāng yǔ měitiān duànliàn yǒu mìqiè guānxi",
        targetTranslation = "Kesehatan fisik berkaitan erat dengan olahraga rutin setiap hari.",
        correctAnswer = "Shēntǐ jiànkāng yǔ měitiān duànliàn yǒu mìqiè guānxi\n身体 健康 与 每天 锻炼 有 密切 关系",
        options = listOf(
            "Shēntǐ jiànkāng yǔ měitiān duànliàn yǒu mìqiè guānxi\n身体 健康 与 每天 锻炼 有 密切 关系",
            "Zuótiān xiàwǔ wǒmen yìqǐ qù diànyǐngyuàn kàn diànyǐng\n昨天 下午 我们 一起 去 电影院 看 电影",
            "Jīntiān wǎnshang tiānqì qínglǎng shìhé zài hùwài sànbù\n今天 晚上 天气 晴朗 适合 在 户外 散步"
        ),
        audioToSpeak = "身体健康与每天锻炼有密切关系。"
    ),

    Exercise(
        id = "u110_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "密切",
        targetPinyin = "mìqiè",
        targetTranslation = "erat / akrab",
        correctAnswer = "erat / akrab",
        audioToSpeak = "密切",
        pictureOptions = listOf(
            PictureOption("u110_s3_p1_o7_1", "erat / akrab", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u110_s3_p1_o7_2", "rok panjang", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u110_s3_p1_o7_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u110_s3_p1_o7_4", "mi kuah", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u110_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "erat / akrab",
        sentenceWithBlank = "密切 (________)",
        targetHanzi = "密切",
        targetPinyin = "mìqiè",
        correctAnswer = "miqie",
        keyboardKeys = listOf("m", "i", "q", "e", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "密切"
    ),

    Exercise(
        id = "u110_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suasana belajar di kelas ini terasa sangat baik dan kondusif.",
        targetHanzi = "我们 班 的 学习 氛围 一直 非常 良好",
        targetPinyin = "Wǒmen bān de xuéxí fēnwéi yìzhí fēicháng liánghǎo",
        wordChips = listOf("我们:Wǒmen", "班:bān", "的:de", "学习:xuéxí", "氛围:fēnwéi", "一直:yìzhí", "非常:fēicháng", "良好:liánghǎo"),
        correctAnswer = "我们,班,的,学习,氛围,一直,非常,良好",
        audioToSpeak = "我们班的学习氛围一直非常良好。"
    ),

    Exercise(
        id = "u110_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s3_p1_m2_1", "良好", "liánghǎo", "baik / kondusif"),
            MatchPairItem("u110_s3_p1_m2_2", "密切", "mìqiè", "erat terkait"),
            MatchPairItem("u110_s3_p1_m2_3", "氛围", "fēnwéi", "suasana"),
            MatchPairItem("u110_s3_p1_m2_4", "锻炼", "duànliàn", "berolahraga")
        )
    )
)

val bab110Stage3Part2Exercises = listOf(
    Exercise(
        id = "u110_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "陪伴",
        targetPinyin = "péibàn",
        targetTranslation = "menemani",
        correctAnswer = "menemani",
        audioToSpeak = "陪伴",
        pictureOptions = listOf(
            PictureOption("u110_s3_p2_o1_1", "menemani", "", R.drawable.art_fam_father, true),
            PictureOption("u110_s3_p2_o1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u110_s3_p2_o1_3", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u110_s3_p2_o1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u110_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di akhir pekan ia selalu menyempatkan waktu menemani orang tua.",
        targetHanzi = "周末 他 总是 抽出 时间 陪伴 父母",
        targetPinyin = "Zhōumò tā zǒngshì chōuchū shíjiān péibàn fùmǔ",
        wordChips = listOf("周末:Zhōumò", "他:tā", "总是:zǒngshì", "抽出:chōuchū", "时间:shíjiān", "陪伴:péibàn", "父母:fùmǔ"),
        correctAnswer = "周末,他,总是,抽出,时间,陪伴,父母",
        audioToSpeak = "周末他总是抽出时间陪伴父母。"
    ),

    Exercise(
        id = "u110_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s3_p2_m1_1", "陪伴", "péibàn", "menemani"),
            MatchPairItem("u110_s3_p2_m1_2", "前来", "qiánlái", "datang berkunjung"),
            MatchPairItem("u110_s3_p2_m1_3", "父母", "fùmǔ", "orang tua"),
            MatchPairItem("u110_s3_p2_m1_4", "参观", "cānguān", "berkunjung wisata")
        )
    ),

    Exercise(
        id = "u110_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menemani",
        sentenceWithBlank = "陪伴 (________)",
        targetHanzi = "陪伴",
        targetPinyin = "péibàn",
        correctAnswer = "peiban",
        keyboardKeys = listOf("p", "e", "i", "b", "a", "n", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "陪伴"
    ),

    Exercise(
        id = "u110_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat datang kepada seluruh tamu yang hadir berkunjung hari ini.",
        targetHanzi = "热烈 欢迎 各位 嘉宾 今日 前来 参观",
        targetPinyin = "Rèliè huānyíng gèwèi jiābīn jīnrì qiánlái cānguān",
        wordChips = listOf("热烈:Rèliè", "欢迎:huānyíng", "各位:gèwèi", "嘉宾:jiābīn", "今日:jīnrì", "前来:qiánlái", "参观:cānguān"),
        correctAnswer = "热烈,欢迎,各位,嘉宾,今日,前来,参观",
        illustrationRes = 0,
        audioToSpeak = "热烈欢迎各位嘉宾今日前来参观。"
    ),

    Exercise(
        id = "u110_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "许多 外地 游客 慕名 前来 观赏 鲜花",
        targetPinyin = "Xǔduō wàidì yóukè mùmíng qiánlái guānshǎng xiānhuā",
        targetTranslation = "Banyak wisatawan dari luar kota datang berkunjung menikmati bunga.",
        correctAnswer = "Xǔduō wàidì yóukè mùmíng qiánlái guānshǎng xiānhuā\n许多 外地 游客 慕名 前来 观赏 鲜花",
        options = listOf(
            "Xǔduō wàidì yóukè mùmíng qiánlái guānshǎng xiānhuā\n许多 外地 游客 慕名 前来 观赏 鲜花",
            "Zuótiān wǎnshang wǒmen zài shūdiàn mǎile sān běn shū\n昨天 晚上 我们 在 书店 买了 三 本 书",
            "Míngtiān shàngwǔ huǒchē zhǔnshí dàodá Běijīng Nánzhàn\n明天 上午 火车 准时 到达 北京 南站"
        ),
        audioToSpeak = "许多外地游客慕名前来观赏鲜花。"
    ),

    Exercise(
        id = "u110_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前来",
        targetPinyin = "qiánlái",
        targetTranslation = "datang berkunjung",
        correctAnswer = "datang berkunjung",
        audioToSpeak = "前来",
        pictureOptions = listOf(
            PictureOption("u110_s3_p2_o7_1", "datang berkunjung", "", R.drawable.art_tour_travel, true),
            PictureOption("u110_s3_p2_o7_2", "uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u110_s3_p2_o7_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u110_s3_p2_o7_4", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false)
        )
    ),

    Exercise(
        id = "u110_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "datang berkunjung",
        sentenceWithBlank = "前来 (________)",
        targetHanzi = "前来",
        targetPinyin = "qiánlái",
        correctAnswer = "qianlai",
        keyboardKeys = listOf("q", "i", "a", "n", "l", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "前来"
    ),

    Exercise(
        id = "u110_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terima kasih atas kehadiranmu yang menemani saya selama ini.",
        targetHanzi = "感谢 你 这些 年 一直 温暖 陪伴 着 我",
        targetPinyin = "Gǎnxiè nǐ zhèxiē nián yìzhí wēnnuǎn péibàn zhe wǒ",
        wordChips = listOf("感谢:Gǎnxiè", "你:nǐ", "这些:zhèxiē", "年:nián", "一直:yìzhí", "温暖:wēnnuǎn", "陪伴:péibàn", "着:zhe", "我:wǒ"),
        correctAnswer = "感谢,你,这些,年,一直,温暖,陪伴,着,我",
        audioToSpeak = "感谢你这些年一直温暖陪伴着我。"
    ),

    Exercise(
        id = "u110_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u110_s3_p2_m2_1", "良好", "liánghǎo", "baik"),
            MatchPairItem("u110_s3_p2_m2_2", "密切", "mìqiè", "erat"),
            MatchPairItem("u110_s3_p2_m2_3", "陪伴", "péibàn", "menemani"),
            MatchPairItem("u110_s3_p2_m2_4", "前来", "qiánlái", "datang hadir")
        )
    )
)
