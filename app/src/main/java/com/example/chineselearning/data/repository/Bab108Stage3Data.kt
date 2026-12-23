package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 108 (NEW HSK 5) - STAGE 3: Kecemasan, Penyesalan & Duka Mendalam
// =========================================================================

val bab108Stage3Part1Exercises = listOf(
    Exercise(
        id = "u108_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "泪水",
        targetPinyin = "lèishuǐ",
        targetTranslation = "linangan air mata",
        correctAnswer = "linangan air mata",
        audioToSpeak = "泪水",
        pictureOptions = listOf(
            PictureOption("u108_s3_p1_o1_1", "linangan air mata", "", R.drawable.art_med_headache, true),
            PictureOption("u108_s3_p1_o1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u108_s3_p1_o1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u108_s3_p1_o1_4", "restoran", "", R.drawable.art_food_restaurant, false)
        )
    ),

    Exercise(
        id = "u108_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Air mata kebahagiaan membasahi pipinya saat juara diumumkan.",
        targetHanzi = "夺冠 那 一刻 激动 的 泪水 湿润 了 眼眶",
        targetPinyin = "Duóguàn nà yíkè jīdòng de lèishuǐ shīrùn le yǎnkuàng",
        wordChips = listOf("夺冠:Duóguàn", "那:nà", "一刻:yíkè", "激动:jīdòng", "的:de", "泪水:lèishuǐ", "湿润:shīrùn", "了:le", "眼眶:yǎnkuàng"),
        correctAnswer = "夺冠,那,一刻,激动,的,泪水,湿润,了,眼眶",
        audioToSpeak = "夺冠那一刻，激动的泪水湿润了眼眶。"
    ),

    Exercise(
        id = "u108_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s3_p1_m1_1", "泪水", "lèishuǐ", "linangan air mata"),
            MatchPairItem("u108_s3_p1_m1_2", "哪怕", "nǎpà", "meskipun / sekalipun"),
            MatchPairItem("u108_s3_p1_m1_3", "坚持", "jiānchí", "bertahan teguh"),
            MatchPairItem("u108_s3_p1_m1_4", "困难", "kùnnan", "kesulitan")
        )
    ),

    Exercise(
        id = "u108_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "linangan air mata",
        sentenceWithBlank = "泪水 (________)",
        targetHanzi = "泪水",
        targetPinyin = "lèishuǐ",
        correctAnswer = "leishui",
        keyboardKeys = listOf("l", "e", "i", "s", "h", "u", "a", "o", "b", "d", "g", "j"),
        audioToSpeak = "泪水"
    ),

    Exercise(
        id = "u108_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekalipun jalannya sulit, kami tetap melangkah maju.",
        targetHanzi = "哪怕 前路 很 难 我们 也 要 坚持 前行",
        targetPinyin = "Nǎpà qiánlù hěn nán wǒmen yě yào jiānchí qiánxíng",
        wordChips = listOf("哪怕:Nǎpà", "前路:qiánlù", "很:hěn", "难:nán", "我们:wǒmen", "也:yě", "要:yào", "坚持:jiānchí", "前行:qiánxíng"),
        correctAnswer = "哪怕,前路,很,难,我们,也,要,坚持,前行",
        illustrationRes = 0,
        audioToSpeak = "哪怕前路很难，我们也要坚持前行。"
    ),

    Exercise(
        id = "u108_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哪怕 只有 一点 希望 我们 也 应该 尝试",
        targetPinyin = "Nǎpà zhǐyǒu yìdiǎn xīwàng wǒmen yě yīnggāi chángshì",
        targetTranslation = "Meskipun hanya ada sedikit harapan, kita tetap patut mencoba.",
        correctAnswer = "Nǎpà zhǐyǒu yìdiǎn xīwàng wǒmen yě yīnggāi chángshì\n哪怕 只有 一点 希望 我们 也 应该 尝试",
        options = listOf(
            "Nǎpà zhǐyǒu yìdiǎn xīwàng wǒmen yě yīnggāi chángshì\n哪怕 只有 一点 希望 我们 也 应该 尝试",
            "Zuótiān xiàwǔ wǒmen yìqǐ qù diànyǐngyuàn kàn diànyǐng\n昨天 下午 我们 一起 去 电影院 看 电影",
            "Jīntiān wǎnshang tiānqì qínglǎng shìhé zài hùwài sànbù\n今天 晚上 天气 晴朗 适合 在 户外 散步"
        ),
        audioToSpeak = "哪怕只有一点希望，我们也应该尝试。"
    ),

    Exercise(
        id = "u108_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哪怕",
        targetPinyin = "nǎpà",
        targetTranslation = "meskipun / tetap maju",
        correctAnswer = "meskipun / tetap maju",
        audioToSpeak = "哪怕",
        pictureOptions = listOf(
            PictureOption("u108_s3_p1_o7_1", "meskipun / tetap maju", "", R.drawable.art_sport_running, true),
            PictureOption("u108_s3_p1_o7_2", "rok panjang", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u108_s3_p1_o7_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u108_s3_p1_o7_4", "mi kuah", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u108_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meskipun / sekalipun",
        sentenceWithBlank = "哪怕 (________)",
        targetHanzi = "哪怕",
        targetPinyin = "nǎpà",
        correctAnswer = "napa",
        keyboardKeys = listOf("n", "a", "p", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "哪怕"
    ),

    Exercise(
        id = "u108_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Air matanya tidak dapat ditahan saat berpisah di stasiun.",
        targetHanzi = "在 车站 告别 时 她 忍不住 流 下 泪水",
        targetPinyin = "Zài chēzhàn gàobié shí tā rěnbuzhù liú xià lèishuǐ",
        wordChips = listOf("在:Zài", "车站:chēzhàn", "告别:gàobié", "时:shí", "她:tā", "忍不住:rěnbuzhù", "流:liú", "下:xià", "泪水:lèishuǐ"),
        correctAnswer = "在,车站,告别,时,她,忍不住,流,下,泪水",
        audioToSpeak = "在车站告别时，她忍不住流下泪水。"
    ),

    Exercise(
        id = "u108_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s3_p1_m2_1", "泪水", "lèishuǐ", "air mata"),
            MatchPairItem("u108_s3_p1_m2_2", "哪怕", "nǎpà", "sekalipun"),
            MatchPairItem("u108_s3_p1_m2_3", "告别", "gàobié", "berpamitan"),
            MatchPairItem("u108_s3_p1_m2_4", "希望", "xīwàng", "harapan")
        )
    )
)

val bab108Stage3Part2Exercises = listOf(
    Exercise(
        id = "u108_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "普及",
        targetPinyin = "pǔjí",
        targetTranslation = "menyebarluaskan",
        correctAnswer = "menyebarluaskan",
        audioToSpeak = "普及",
        pictureOptions = listOf(
            PictureOption("u108_s3_p2_o1_1", "menyebarluaskan", "", R.drawable.art_digi_internet, true),
            PictureOption("u108_s3_p2_o1_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u108_s3_p2_o1_3", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u108_s3_p2_o1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u108_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ponsel pintar kini sudah tersebar luas ke seluruh pelosok.",
        targetHanzi = "智能 手机 如今 已经 在 各地 广泛 普及",
        targetPinyin = "Zhìnéng shǒujī rújīn yǐjīng zài gèdì guǎngfàn pǔjí",
        wordChips = listOf("智能:Zhìnéng", "手机:shǒujī", "如今:rújīn", "已经:yǐjīng", "在:zài", "各地:gèdì", "广泛:guǎngfàn", "普及:pǔjí"),
        correctAnswer = "智能,手机,如今,已经,在,各地,广泛,普及",
        audioToSpeak = "智能手机如今已经在各地广泛普及。"
    ),

    Exercise(
        id = "u108_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s3_p2_m1_1", "普及", "pǔjí", "mempopulerkan"),
            MatchPairItem("u108_s3_p2_m1_2", "洒", "sǎ", "memercikkan / tumpah"),
            MatchPairItem("u108_s3_p2_m1_3", "科学", "kēxué", "sains / ilmu"),
            MatchPairItem("u108_s3_p2_m1_4", "阳光", "yángguāng", "sinar matahari")
        )
    ),

    Exercise(
        id = "u108_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyebarluaskan",
        sentenceWithBlank = "普及 (________)",
        targetHanzi = "普及",
        targetPinyin = "pǔjí",
        correctAnswer = "puji",
        keyboardKeys = listOf("p", "u", "j", "i", "a", "e", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "普及"
    ),

    Exercise(
        id = "u108_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hati-hati memegang cangkir, jangan sampai tehnya tumpah.",
        targetHanzi = "端 茶杯 要 小心 别 把 茶水 洒 出来",
        targetPinyin = "Duān chábēi yào xiǎoxīn bié bǎ cháshuǐ sǎ chūlái",
        wordChips = listOf("端:Duān", "茶杯:chábēi", "要:yào", "小心:xiǎoxīn", "别:bié", "把:bǎ", "茶水:cháshuǐ", "洒:sǎ", "出来:chūlái"),
        correctAnswer = "端,茶杯,要,小心,别,把,茶水,洒,出来",
        illustrationRes = 0,
        audioToSpeak = "端茶杯要小心，别把茶水洒出来。"
    ),

    Exercise(
        id = "u108_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "清晨 的 阳光 温暖 地 洒 在 院子 里",
        targetPinyin = "Qīngchén de yángguāng wēnnuǎn de sǎ zài yuànzi lǐ",
        targetTranslation = "Sinar matahari pagi menyebar hangat ke atas halaman rumah.",
        correctAnswer = "Qīngchén de yángguāng wēnnuǎn de sǎ zài yuànzi lǐ\n清晨 的 阳光 温暖 地 洒 在 院子 里",
        options = listOf(
            "Qīngchén de yángguāng wēnnuǎn de sǎ zài yuànzi lǐ\n清晨 的 阳光 温暖 地 洒 在 院子 里",
            "Zuótiān wǎnshang wǒmen zài shūdiàn mǎile sān běn shū\n昨天 晚上 我们 在 书店 买了 三 本 书",
            "Míngtiān shàngwǔ huǒchē zhǔnshí dàodá Běijīng Nánzhàn\n明天 上午 火车 准时 到达 北京 南站"
        ),
        audioToSpeak = "清晨的阳光温暖地洒在院子里。"
    ),

    Exercise(
        id = "u108_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "洒",
        targetPinyin = "sǎ",
        targetTranslation = "memercikkan / tumpah",
        correctAnswer = "memercikkan / tumpah",
        audioToSpeak = "洒",
        pictureOptions = listOf(
            PictureOption("u108_s3_p2_o7_1", "memercikkan / tumpah", "", R.drawable.art_food_water, true),
            PictureOption("u108_s3_p2_o7_2", "uang yuan", "", R.drawable.art_yuan_currency, false),
            PictureOption("u108_s3_p2_o7_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u108_s3_p2_o7_4", "tiket pesawat", "", R.drawable.art_tour_flight_ticket, false)
        )
    ),

    Exercise(
        id = "u108_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memercikkan",
        sentenceWithBlank = "洒 (________)",
        targetHanzi = "洒",
        targetPinyin = "sǎ",
        correctAnswer = "sa",
        keyboardKeys = listOf("s", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "洒"
    ),

    Exercise(
        id = "u108_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekolah giat menyebarluaskan pengetahuan kesehatan bagi siswa.",
        targetHanzi = "学校 积极 向 学生 普及 健康 知识",
        targetPinyin = "Xuéxiào jījí xiàng xuésheng pǔjí jiànkāng zhīshi",
        wordChips = listOf("学校:Xuéxiào", "积极:jījí", "向:xiàng", "学生:xuésheng", "普及:pǔjí", "健康:jiànkāng", "知识:zhīshi"),
        correctAnswer = "学校,积极,向,学生,普及,健康,知识",
        audioToSpeak = "学校积极向学生普及健康知识。"
    ),

    Exercise(
        id = "u108_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s3_p2_m2_1", "泪水", "lèishuǐ", "linangan air mata"),
            MatchPairItem("u108_s3_p2_m2_2", "哪怕", "nǎpà", "meskipun"),
            MatchPairItem("u108_s3_p2_m2_3", "普及", "pǔjí", "menyebarluaskan"),
            MatchPairItem("u108_s3_p2_m2_4", "洒", "sǎ", "memercik / tumpah")
        )
    )
)
