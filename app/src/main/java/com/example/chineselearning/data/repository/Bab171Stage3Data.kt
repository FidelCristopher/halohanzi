package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab171Stage3Part1Exercises = listOf(
    Exercise(
        id = "u171_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "据说",
        targetPinyin = "jùshuō",
        targetTranslation = "kabarnya / konon",
        correctAnswer = "kabarnya / konon",
        audioToSpeak = "据说",
        pictureOptions = listOf(
            PictureOption("u171_s3_p1_opt1_1", "kabarnya / konon", "", R.drawable.art_log_question, true),
            PictureOption("u171_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u171_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u171_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u171_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "屏幕",
        targetPinyin = "píngmù",
        targetTranslation = "layar",
        correctAnswer = "layar",
        audioToSpeak = "屏幕",
        pictureOptions = listOf(
            PictureOption("u171_s3_p1_opt2_1", "layar", "", R.drawable.art_digi_camera, true),
            PictureOption("u171_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u171_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u171_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u171_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s3_p1_m3_1", "据说", "jùshuō", "kabarnya / konon"),
            MatchPairItem("u171_s3_p1_m3_2", "屏幕", "píngmù", "layar"),
            MatchPairItem("u171_s3_p1_m3_3", "软", "ruǎn", "empuk / lunak"),
            MatchPairItem("u171_s3_p1_m3_4", "软件", "ruǎnjiàn", "perangkat lunak")
        )
    ),

    Exercise(
        id = "u171_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kabarnya / konon",
        sentenceWithBlank = "据说 (________)",
        targetHanzi = "据说",
        targetPinyin = "jùshuō",
        correctAnswer = "jushuo",
        keyboardKeys = listOf("j", "u", "s", "h", "o", "a", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "据说"
    ),

    Exercise(
        id = "u171_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "layar",
        sentenceWithBlank = "屏幕 (________)",
        targetHanzi = "屏幕",
        targetPinyin = "píngmù",
        correctAnswer = "pingmu",
        keyboardKeys = listOf("p", "i", "n", "g", "m", "u", "a", "e", "o", "h", "s", "t"),
        audioToSpeak = "屏幕"
    ),

    Exercise(
        id = "u171_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "据说 下个月 会 推出 更 轻薄 的 笔记本 电脑 。",
        targetPinyin = "Jùshuō xiàgèyuè huì tuīchū gèng qīngbó de bǐjìběn diànnǎo .",
        targetTranslation = "Kabarnya bulan depan akan dirilis laptop yang lebih tipis dan ringan.",
        correctAnswer = "Kabarnya bulan depan akan dirilis laptop yang lebih tipis dan ringan.",
        audioToSpeak = "据说下个月会推出更轻薄的笔记本电脑。",
        options = listOf(
            "Kabarnya bulan depan akan dirilis laptop yang lebih tipis dan ringan.",
            "Jangan menatap layar ponsel terlalu lama di tempat gelap.",
            "Bantal baru ini terasa sangat empuk saat dipakai tidur.",
            "Perangkat lunak penerjemah ini sangat membantu pekerjaan saya."
        )
    ),

    Exercise(
        id = "u171_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "长 时间 盯 着 电脑 屏幕 对 眼睛 不 好 。",
        targetPinyin = "Cháng shíjiān dīng zhe diànnǎo píngmù duì yǎnjing bù hǎo .",
        targetTranslation = "Menatap layar komputer dalam waktu lama tidak baik untuk mata.",
        correctAnswer = "Menatap layar komputer dalam waktu lama tidak baik untuk mata.",
        illustrationRes = 0,
        audioToSpeak = "长时间盯着电脑屏幕对眼睛不好。",
        options = listOf(
            "Menatap layar komputer dalam waktu lama tidak baik untuk mata.",
            "Kabarnya toko komputer di sudut jalan sedang diskon besar.",
            "Roti yang baru keluar dari oven ini sangat empuk.",
            "Tolong pasang perangkat lunak keamanan di laptop ini."
        )
    ),

    Exercise(
        id = "u171_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kabarnya aplikasi ini sudah memiliki ratusan juta pengguna.",
        targetHanzi = "据说 这 款 应用 已经 有 上亿 用户 了 。",
        targetPinyin = "Jùshuō zhè kuǎn yìngyòng yǐjīng yǒu shàngyì yònghù le .",
        wordChips = listOf("据说:Jùshuō", "这:zhè", "款:kuǎn", "应用:yìngyòng", "已经:yǐjīng", "有:yǒu", "上亿:shàngyì", "用户:yònghù", "了:le", "。:."),
        correctAnswer = "据说,这,款,应用,已经,有,上亿,用户,了,。",
        illustrationRes = 0,
        audioToSpeak = "据说这款应用已经有上亿用户了。"
    ),

    Exercise(
        id = "u171_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Layar ponsel saya kemarin tidak sengaja jatuh dan retak.",
        targetHanzi = "我 手机 的 屏幕 昨天 不小心 摔 裂 了 。",
        targetPinyin = "Wǒ shǒujī de píngmù zuótiān bùxiǎoxīn shuāi liè le .",
        wordChips = listOf("我:Wǒ", "手机:shǒujī", "的:de", "屏幕:píngmù", "昨天:zuótiān", "不小心:bùxiǎoxīn", "摔:shuāi", "裂:liè", "了:le", "。:."),
        correctAnswer = "我,手机,的,屏幕,昨天,不小心,摔,裂,了,。",
        audioToSpeak = "我手机的屏幕昨天不小心摔裂了。"
    ),

    Exercise(
        id = "u171_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong turunkan sedikit tingkat kecerahan layarnya.",
        targetHanzi = "请 把 屏幕 亮度 调 低 一点 。",
        targetPinyin = "Qǐng bǎ píngmù liàngdù tiáo dī yìdiǎn .",
        wordChips = listOf("请:Qǐng", "把:bǎ", "屏幕:píngmù", "亮度:liàngdù", "调:tiáo", "低:dī", "一点:yìdiǎn", "。:."),
        correctAnswer = "请,把,屏幕,亮度,调,低,一点,。",
        audioToSpeak = "请把屏幕亮度调低一点。"
    )
)

val bab171Stage3Part2Exercises = listOf(
    Exercise(
        id = "u171_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "软",
        targetPinyin = "ruǎn",
        targetTranslation = "empuk / lunak",
        correctAnswer = "empuk / lunak",
        audioToSpeak = "软",
        pictureOptions = listOf(
            PictureOption("u171_s3_p2_opt1_1", "empuk / lunak", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u171_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u171_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u171_s3_p2_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u171_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "软件",
        targetPinyin = "ruǎnjiàn",
        targetTranslation = "perangkat lunak",
        correctAnswer = "perangkat lunak",
        audioToSpeak = "软件",
        pictureOptions = listOf(
            PictureOption("u171_s3_p2_opt2_1", "perangkat lunak", "", R.drawable.art_digi_internet, true),
            PictureOption("u171_s3_p2_opt2_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u171_s3_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u171_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u171_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s3_p2_m3_1", "据说", "jùshuō", "kabarnya / konon"),
            MatchPairItem("u171_s3_p2_m3_2", "屏幕", "píngmù", "layar"),
            MatchPairItem("u171_s3_p2_m3_3", "软", "ruǎn", "empuk / lunak"),
            MatchPairItem("u171_s3_p2_m3_4", "软件", "ruǎnjiàn", "perangkat lunak")
        )
    ),

    Exercise(
        id = "u171_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "empuk / lunak",
        sentenceWithBlank = "软 (________)",
        targetHanzi = "软",
        targetPinyin = "ruǎn",
        correctAnswer = "ruan",
        keyboardKeys = listOf("r", "u", "a", "n", "e", "i", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "软"
    ),

    Exercise(
        id = "u171_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perangkat lunak",
        sentenceWithBlank = "软件 (________)",
        targetHanzi = "软件",
        targetPinyin = "ruǎnjiàn",
        correctAnswer = "ruanjian",
        keyboardKeys = listOf("r", "u", "a", "n", "j", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "软件"
    ),

    Exercise(
        id = "u171_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 张 沙发 坐 起来 又 软 又 舒服 。",
        targetPinyin = "Zhè zhāng shāfā zuò qǐlái yòu ruǎn yòu shūfu .",
        targetTranslation = "Sofa ini empuk sekaligus nyaman saat diduduki.",
        correctAnswer = "Sofa ini empuk sekaligus nyaman saat diduduki.",
        audioToSpeak = "这张沙发坐起来又软又舒服。",
        options = listOf(
            "Sofa ini empuk sekaligus nyaman saat diduduki.",
            "Saya sering memakai perangkat lunak ini untuk mengedit foto.",
            "Kabarnya jaringan internet di gedung ini akan ditingkatkan.",
            "Ukuran layar televisi di ruang tamu sangat besar."
        )
    ),

    Exercise(
        id = "u171_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 平时 用 什么 软件 处理 图片 ？",
        targetPinyin = "Nǐ píngshí yòng shénme ruǎnjiàn chǔlǐ túpiàn ?",
        targetTranslation = "Kamu biasanya pakai perangkat lunak apa untuk mengolah gambar?",
        correctAnswer = "Kamu biasanya pakai perangkat lunak apa untuk mengolah gambar?",
        illustrationRes = 0,
        audioToSpeak = "你平时用什么软件处理图片？",
        options = listOf(
            "Kamu biasanya pakai perangkat lunak apa untuk mengolah gambar?",
            "Kue bolu buatan ibu sangat lembut dan empuk.",
            "Kabarnya perusahaan itu akan membuka cabang baru.",
            "Layar tablet ini sangat jernih untuk menonton film."
        )
    ),

    Exercise(
        id = "u171_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sol sepatu olahraga ini sangat empuk.",
        targetHanzi = "这 双 运动鞋 的 鞋底 很 软 。",
        targetPinyin = "Zhè shuāng yùndòngxié de xiédǐ hěn ruǎn .",
        wordChips = listOf("这:Zhè", "双:shuāng", "运动鞋:yùndòngxié", "的:de", "鞋底:xiédǐ", "很:hěn", "软:ruǎn", "。:."),
        correctAnswer = "这,双,运动鞋,的,鞋底,很,软,。",
        illustrationRes = 0,
        audioToSpeak = "这双运动鞋的鞋底很软。"
    ),

    Exercise(
        id = "u171_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perangkat lunak perkantoran ini gratis dan mudah dipakai.",
        targetHanzi = "这 款 办公 软件 免费 又 好用 。",
        targetPinyin = "Zhè kuǎn bàngōng ruǎnjiàn miǎnfèi yòu hǎoyòng .",
        wordChips = listOf("这:Zhè", "款:kuǎn", "办公:bàngōng", "软件:ruǎnjiàn", "免费:miǎnfèi", "又:yòu", "好用:hǎoyòng", "。:."),
        correctAnswer = "这,款,办公,软件,免费,又,好用,。",
        audioToSpeak = "这款办公软件免费又好用。"
    ),

    Exercise(
        id = "u171_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap perbarui perangkat lunak yang sering dipakai di ponsel secara berkala.",
        targetHanzi = "请 及时 更新 手机 里 的 常用 软件 。",
        targetPinyin = "Qǐng jíshí gēngxīn shǒujī lǐ de chángyòng ruǎnjiàn .",
        wordChips = listOf("请:Qǐng", "及时:jíshí", "更新:gēngxīn", "手机:shǒujī", "里:lǐ", "的:de", "常用:chángyòng", "软件:ruǎnjiàn", "。:."),
        correctAnswer = "请,及时,更新,手机,里,的,常用,软件,。",
        audioToSpeak = "请及时更新手机里的常用软件。"
    )
)
