package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab177Stage2Part1Exercises = listOf(
    Exercise(
        id = "u177_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过敏",
        targetPinyin = "guòmǐn",
        targetTranslation = "alergi",
        correctAnswer = "alergi",
        audioToSpeak = "过敏",
        pictureOptions = listOf(
            PictureOption("u177_s2_p1_opt1_1", "alergi", "", R.drawable.art_med_headache, true),
            PictureOption("u177_s2_p1_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u177_s2_p1_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u177_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u177_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过期",
        targetPinyin = "guòqī",
        targetTranslation = "kedaluwarsa",
        correctAnswer = "kedaluwarsa",
        audioToSpeak = "过期",
        pictureOptions = listOf(
            PictureOption("u177_s2_p1_opt2_1", "kedaluwarsa", "", R.drawable.art_mod_wrong, true),
            PictureOption("u177_s2_p1_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u177_s2_p1_opt2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u177_s2_p1_opt2_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u177_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s2_p1_m3_1", "过敏", "guòmǐn", "alergi"),
            MatchPairItem("u177_s2_p1_m3_2", "过期", "guòqī", "kedaluwarsa"),
            MatchPairItem("u177_s2_p1_m3_3", "过于", "guòyú", "terlalu"),
            MatchPairItem("u177_s2_p1_m3_4", "好转", "hǎozhuǎn", "membaik")
        )
    ),

    Exercise(
        id = "u177_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alergi",
        sentenceWithBlank = "过敏 (________)",
        targetHanzi = "过敏",
        targetPinyin = "guòmǐn",
        correctAnswer = "guomin",
        keyboardKeys = listOf("g", "u", "o", "m", "i", "n", "a", "e", "h", "s", "t", "l"),
        audioToSpeak = "过敏"
    ),

    Exercise(
        id = "u177_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kedaluwarsa",
        sentenceWithBlank = "过期 (________)",
        targetHanzi = "过期",
        targetPinyin = "guòqī",
        correctAnswer = "guoqi",
        keyboardKeys = listOf("g", "u", "o", "q", "i", "a", "e", "n", "h", "s", "t", "l"),
        audioToSpeak = "过期"
    ),

    Exercise(
        id = "u177_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 对 海鲜 过敏 ， 点菜 时 记得 避开 。",
        targetPinyin = "Tā duì hǎixiān guòmǐn , diǎncài shí jìde bìkāi .",
        targetTranslation = "Ia alergi makanan laut, ingat hindari saat memesan makanan.",
        correctAnswer = "Ia alergi makanan laut, ingat hindari saat memesan makanan.",
        audioToSpeak = "他对海鲜过敏，点菜时记得避开。",
        options = listOf(
            "Ia alergi makanan laut, ingat hindari saat memesan makanan.",
            "Susu di kulkas ini sudah kedaluwarsa, jangan diminum.",
            "Jangan terlalu cemas, semuanya pasti akan baik-baik saja.",
            "Setelah minum obat dan istirahat, kondisinya mulai membaik."
        )
    ),

    Exercise(
        id = "u177_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "买 食品 时 一定 要 看 清楚 有没有 过期 。",
        targetPinyin = "Mǎi shípǐn shí yídìng yào kàn qīngchu yǒuméiyǒu guòqī .",
        targetTranslation = "Saat membeli makanan pasti harus lihat dengan jelas apakah sudah kedaluwarsa.",
        correctAnswer = "Saat membeli makanan pasti harus lihat dengan jelas apakah sudah kedaluwarsa.",
        illustrationRes = 0,
        audioToSpeak = "买食品时一定要看清楚有没有过期。",
        options = listOf(
            "Saat membeli makanan pasti harus lihat dengan jelas apakah sudah kedaluwarsa.",
            "Musim semi ia sering alergi serbuk sari bunga.",
            "Soal ujian ini tidak terlalu sulit kalau sudah belajar.",
            "Cuaca sore ini sudah mulai membaik."
        )
    ),

    Exercise(
        id = "u177_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim semi banyak serbuk sari, hidung saya mudah alergi.",
        targetHanzi = "春天 花粉 多 ， 我 鼻子 容易 过敏 。",
        targetPinyin = "Chūntiān huāfěn duō , wǒ bízi róngyì guòmǐn .",
        wordChips = listOf("春天:Chūntiān", "花粉:huāfěn", "多:duō", "，:,", "我:wǒ", "鼻子:bízi", "容易:róngyì", "过敏:guòmǐn", "。:."),
        correctAnswer = "春天,花粉,多,，,我,鼻子,容易,过敏,。",
        illustrationRes = 0,
        audioToSpeak = "春天花粉多，我鼻子容易过敏。"
    ),

    Exercise(
        id = "u177_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Paspor saya bulan depan sudah kedaluwarsa, harus segera diperbarui.",
        targetHanzi = "我 的 护照 下个月 就 要 过期 了 ， 得 赶紧 换 。",
        targetPinyin = "Wǒ de hùzhào xiàgèyuè jiù yào guòqī le , děi gǎnjǐn huàn .",
        wordChips = listOf("我:Wǒ", "的:de", "护照:hùzhào", "下个月:xiàgèyuè", "就:jiù", "要:yào", "过期:guòqī", "了:le", "，:,", "得:děi", "赶紧:gǎnjǐn", "换:huàn", "。:."),
        correctAnswer = "我,的,护照,下个月,就,要,过期,了,，,得,赶紧,换,。",
        audioToSpeak = "我的护照下个月就要过期了，得赶紧换。"
    ),

    Exercise(
        id = "u177_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Obat yang sudah kedaluwarsa sama sekali tidak boleh diminum lagi.",
        targetHanzi = "过期 的 药品 千万 不能 再 吃 了 。",
        targetPinyin = "Guòqī de yàopǐn qiānwàn bùnéng zài chī le .",
        wordChips = listOf("过期:Guòqī", "的:de", "药品:yàopǐn", "千万:qiānwàn", "不能:bùnéng", "再:zài", "吃:chī", "了:le", "。:."),
        correctAnswer = "过期,的,药品,千万,不能,再,吃,了,。",
        audioToSpeak = "过期的药品千万不能再吃了。"
    )
)

val bab177Stage2Part2Exercises = listOf(
    Exercise(
        id = "u177_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过于",
        targetPinyin = "guòyú",
        targetTranslation = "terlalu",
        correctAnswer = "terlalu",
        audioToSpeak = "过于",
        pictureOptions = listOf(
            PictureOption("u177_s2_p2_opt1_1", "terlalu", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u177_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u177_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u177_s2_p2_opt1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u177_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好转",
        targetPinyin = "hǎozhuǎn",
        targetTranslation = "membaik",
        correctAnswer = "membaik",
        audioToSpeak = "好转",
        pictureOptions = listOf(
            PictureOption("u177_s2_p2_opt2_1", "membaik", "", R.drawable.art_med_healthy, true),
            PictureOption("u177_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u177_s2_p2_opt2_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u177_s2_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u177_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u177_s2_p2_m3_1", "过敏", "guòmǐn", "alergi"),
            MatchPairItem("u177_s2_p2_m3_2", "过期", "guòqī", "kedaluwarsa"),
            MatchPairItem("u177_s2_p2_m3_3", "过于", "guòyú", "terlalu"),
            MatchPairItem("u177_s2_p2_m3_4", "好转", "hǎozhuǎn", "membaik")
        )
    ),

    Exercise(
        id = "u177_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terlalu",
        sentenceWithBlank = "过于 (________)",
        targetHanzi = "过于",
        targetPinyin = "guòyú",
        correctAnswer = "guoyu",
        keyboardKeys = listOf("g", "u", "o", "y", "a", "e", "i", "n", "h", "s", "t", "l"),
        audioToSpeak = "过于"
    ),

    Exercise(
        id = "u177_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membaik",
        sentenceWithBlank = "好转 (________)",
        targetHanzi = "好转",
        targetPinyin = "hǎozhuǎn",
        correctAnswer = "haozhuan",
        keyboardKeys = listOf("h", "a", "o", "z", "u", "n", "e", "i", "g", "s", "t", "l"),
        audioToSpeak = "好转"
    ),

    Exercise(
        id = "u177_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 对 自己 要求 过于 严格 ， 适当 放松 一下 吧 。",
        targetPinyin = "Bié duì zìjǐ yāoqiú guòyú yángé , shìdàng fàngsōng yíxià ba .",
        targetTranslation = "Jangan menuntut dirimu terlalu ketat, santai sejenak sewajarnya ya.",
        correctAnswer = "Jangan menuntut dirimu terlalu ketat, santai sejenak sewajarnya ya.",
        audioToSpeak = "别对自己要求过于严格，适当放松一下吧。",
        options = listOf(
            "Jangan menuntut dirimu terlalu ketat, santai sejenak sewajarnya ya.",
            "Kondisi kesehatan kakek sudah jauh membaik minggu ini.",
            "Saya alergi bulu kucing sejak kecil.",
            "Kupon diskon ini berlaku sampai besok, jangan sampai kedaluwarsa."
        )
    ),

    Exercise(
        id = "u177_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "经过 一 周 的 休息 ， 他 的 感冒 明显 好转 了 。",
        targetPinyin = "Jīngguò yì zhōu de xiūxi , tā de gǎnmào míngxiǎn hǎozhuǎn le .",
        targetTranslation = "Setelah istirahat seminggu, flunya jelas membaik.",
        correctAnswer = "Setelah istirahat seminggu, flunya jelas membaik.",
        illustrationRes = 0,
        audioToSpeak = "经过一周的休息，他的感冒明显好转了。",
        options = listOf(
            "Setelah istirahat seminggu, flunya jelas membaik.",
            "Jangan terlalu khawatir soal hasil ujian besok.",
            "Ia terkena alergi kulit setelah makan kacang.",
            "Kartu anggota gym saya sudah kedaluwarsa kemarin."
        )
    ),

    Exercise(
        id = "u177_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Warna baju ini terlalu mencolok.",
        targetHanzi = "这 件 衣服 的 颜色 过于 鲜艳 了 。",
        targetPinyin = "Zhè jiàn yīfu de yánsè guòyú xiānyàn le .",
        wordChips = listOf("这:Zhè", "件:jiàn", "衣服:yīfu", "的:de", "颜色:yánsè", "过于:guòyú", "鲜艳:xiānyàn", "了:le", "。:."),
        correctAnswer = "这,件,衣服,的,颜色,过于,鲜艳,了,。",
        illustrationRes = 0,
        audioToSpeak = "这件衣服的颜色过于鲜艳了。"
    ),

    Exercise(
        id = "u177_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kabarnya kondisi pasar sedang berangsur-angsur membaik.",
        targetHanzi = "听说 市场 情况 正在 逐步 好转 。",
        targetPinyin = "Tīngshuō shìchǎng qíngkuàng zhèngzài zhúbù hǎozhuǎn .",
        wordChips = listOf("听说:Tīngshuō", "市场:shìchǎng", "情况:qíngkuàng", "正在:zhèngzài", "逐步:zhúbù", "好转:hǎozhuǎn", "。:."),
        correctAnswer = "听说,市场,情况,正在,逐步,好转,。",
        audioToSpeak = "听说市场情况正在逐步好转。"
    ),

    Exercise(
        id = "u177_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hujan sudah reda, cuaca akhirnya mulai membaik.",
        targetHanzi = "雨 停 了 ， 天气 终于 好转 起来 了 。",
        targetPinyin = "Yǔ tíng le , tiānqì zhōngyú hǎozhuǎn qǐlái le .",
        wordChips = listOf("雨:Yǔ", "停:tíng", "了:le", "，:,", "天气:tiānqì", "终于:zhōngyú", "好转:hǎozhuǎn", "起来:qǐlái", "了:le", "。:."),
        correctAnswer = "雨,停,了,，,天气,终于,好转,起来,了,。",
        audioToSpeak = "雨停了，天气终于好转起来了。"
    )
)
