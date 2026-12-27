package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab171Stage4Part1Exercises = listOf(
    Exercise(
        id = "u171_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "手工",
        targetPinyin = "shǒugōng",
        targetTranslation = "buatan tangan",
        correctAnswer = "buatan tangan",
        audioToSpeak = "手工",
        pictureOptions = listOf(
            PictureOption("u171_s4_p1_opt1_1", "buatan tangan", "", R.drawable.art_etq_gift, true),
            PictureOption("u171_s4_p1_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u171_s4_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u171_s4_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u171_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "数据",
        targetPinyin = "shùjù",
        targetTranslation = "data",
        correctAnswer = "data",
        audioToSpeak = "数据",
        pictureOptions = listOf(
            PictureOption("u171_s4_p1_opt2_1", "data", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u171_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u171_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u171_s4_p1_opt2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u171_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s4_p1_m3_1", "手工", "shǒugōng", "buatan tangan"),
            MatchPairItem("u171_s4_p1_m3_2", "数据", "shùjù", "data"),
            MatchPairItem("u171_s4_p1_m3_3", "网络", "wǎngluò", "jaringan / internet"),
            MatchPairItem("u171_s4_p1_m3_4", "下载", "xiàzài", "mengunduh")
        )
    ),

    Exercise(
        id = "u171_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buatan tangan",
        sentenceWithBlank = "手工 (________)",
        targetHanzi = "手工",
        targetPinyin = "shǒugōng",
        correctAnswer = "shougong",
        keyboardKeys = listOf("s", "h", "o", "u", "g", "n", "a", "e", "i", "t", "l", "m"),
        audioToSpeak = "手工"
    ),

    Exercise(
        id = "u171_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "data",
        sentenceWithBlank = "数据 (________)",
        targetHanzi = "数据",
        targetPinyin = "shùjù",
        correctAnswer = "shuju",
        keyboardKeys = listOf("s", "h", "u", "j", "a", "e", "i", "o", "n", "g", "t", "l"),
        audioToSpeak = "数据"
    ),

    Exercise(
        id = "u171_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 精巧 的 皮包 是 纯 手工 制作 的 。",
        targetPinyin = "Zhè ge jīngqiǎo de píbāo shì chún shǒugōng zhìzuò de .",
        targetTranslation = "Tas kulit yang rapi ini murni buatan tangan.",
        correctAnswer = "Tas kulit yang rapi ini murni buatan tangan.",
        audioToSpeak = "这个精巧的皮包是纯手工制作的。",
        options = listOf(
            "Tas kulit yang rapi ini murni buatan tangan.",
            "Tolong simpan cadangan data penting sebelum memperbaiki komputer.",
            "Sinyal internet di kafe ini sangat cepat dan stabil.",
            "Saya sedang mengunduh materi kuliah dari situs kampus."
        )
    ),

    Exercise(
        id = "u171_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 需要 根据 销售 数据 调整 计划 。",
        targetPinyin = "Wǒmen xūyào gēnjù xiāoshòu shùjù tiáozhěng jìhuà .",
        targetTranslation = "Kita perlu menyesuaikan rencana berdasarkan data penjualan.",
        correctAnswer = "Kita perlu menyesuaikan rencana berdasarkan data penjualan.",
        illustrationRes = 0,
        audioToSpeak = "我们需要根据销售数据调整计划。",
        options = listOf(
            "Kita perlu menyesuaikan rencana berdasarkan data penjualan.",
            "Anak-anak membuat kartu ucapan buatan tangan di kelas.",
            "Belanja lewat internet sekarang sangat praktis.",
            "Aplikasi ini bisa diunduh gratis di ponsel."
        )
    ),

    Exercise(
        id = "u171_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia suka membuat beberapa kue kering buatan tangan di akhir pekan.",
        targetHanzi = "她 喜欢 在 周末 做 一些 手工 饼干 。",
        targetPinyin = "Tā xǐhuan zài zhōumò zuò yìxiē shǒugōng bǐnggān .",
        wordChips = listOf("她:Tā", "喜欢:xǐhuan", "在:zài", "周末:zhōumò", "做:zuò", "一些:yìxiē", "手工:shǒugōng", "饼干:bǐnggān", "。:."),
        correctAnswer = "她,喜欢,在,周末,做,一些,手工,饼干,。",
        illustrationRes = 0,
        audioToSpeak = "她喜欢在周末做一些手工饼干。"
    ),

    Exercise(
        id = "u171_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Harap jaga privasi pribadi dan data penting dengan baik.",
        targetHanzi = "请 保护 好 个人 隐私 和 重要 数据 。",
        targetPinyin = "Qǐng bǎohù hǎo gèrén yǐnsī hé zhòngyào shùjù .",
        wordChips = listOf("请:Qǐng", "保护:bǎohù", "好:hǎo", "个人:gèrén", "隐私:yǐnsī", "和:hé", "重要:zhòngyào", "数据:shùjù", "。:."),
        correctAnswer = "请,保护,好,个人,隐私,和,重要,数据,。",
        audioToSpeak = "请保护好个人隐私和重要数据。"
    ),

    Exercise(
        id = "u171_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Data survei terbaru menunjukkan kepuasan pengguna meningkat.",
        targetHanzi = "最新 调查 数据 显示 用户 满意度 提高 了 。",
        targetPinyin = "Zuìxīn diàochá shùjù xiǎnshì yònghù mǎnyìdù tígāo le .",
        wordChips = listOf("最新:Zuìxīn", "调查:diàochá", "数据:shùjù", "显示:xiǎnshì", "用户:yònghù", "满意度:mǎnyìdù", "提高:tígāo", "了:le", "。:."),
        correctAnswer = "最新,调查,数据,显示,用户,满意度,提高,了,。",
        audioToSpeak = "最新调查数据显示用户满意度提高了。"
    )
)

val bab171Stage4Part2Exercises = listOf(
    Exercise(
        id = "u171_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "网络",
        targetPinyin = "wǎngluò",
        targetTranslation = "jaringan / internet",
        correctAnswer = "jaringan / internet",
        audioToSpeak = "网络",
        pictureOptions = listOf(
            PictureOption("u171_s4_p2_opt1_1", "jaringan / internet", "", R.drawable.art_digi_internet, true),
            PictureOption("u171_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u171_s4_p2_opt1_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u171_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u171_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下载",
        targetPinyin = "xiàzài",
        targetTranslation = "mengunduh",
        correctAnswer = "mengunduh",
        audioToSpeak = "下载",
        pictureOptions = listOf(
            PictureOption("u171_s4_p2_opt2_1", "mengunduh", "", R.drawable.art_pos_down, true),
            PictureOption("u171_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u171_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u171_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u171_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u171_s4_p2_m3_1", "手工", "shǒugōng", "buatan tangan"),
            MatchPairItem("u171_s4_p2_m3_2", "数据", "shùjù", "data"),
            MatchPairItem("u171_s4_p2_m3_3", "网络", "wǎngluò", "jaringan / internet"),
            MatchPairItem("u171_s4_p2_m3_4", "下载", "xiàzài", "mengunduh")
        )
    ),

    Exercise(
        id = "u171_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jaringan / internet",
        sentenceWithBlank = "网络 (________)",
        targetHanzi = "网络",
        targetPinyin = "wǎngluò",
        correctAnswer = "wangluo",
        keyboardKeys = listOf("w", "a", "n", "g", "l", "u", "o", "e", "i", "h", "s", "t"),
        audioToSpeak = "网络"
    ),

    Exercise(
        id = "u171_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengunduh",
        sentenceWithBlank = "下载 (________)",
        targetHanzi = "下载",
        targetPinyin = "xiàzài",
        correctAnswer = "xiazai",
        keyboardKeys = listOf("x", "i", "a", "z", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "下载"
    ),

    Exercise(
        id = "u171_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "没有 网络 的 时候 ， 很多 工作 都 无法 进行 。",
        targetPinyin = "Méiyǒu wǎngluò de shíhou , hěnduō gōngzuò dōu wúfǎ jìnxíng .",
        targetTranslation = "Saat tidak ada internet, banyak pekerjaan tidak bisa dijalankan.",
        correctAnswer = "Saat tidak ada internet, banyak pekerjaan tidak bisa dijalankan.",
        audioToSpeak = "没有网络的时候，很多工作都无法进行。",
        options = listOf(
            "Saat tidak ada internet, banyak pekerjaan tidak bisa dijalankan.",
            "File film ini besar sekali sehingga lama diunduh.",
            "Hadiah buatan tangan terasa lebih hangat dan berkesan.",
            "Analisis data ini membantu kita mengambil keputusan."
        )
    ),

    Exercise(
        id = "u171_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 可以 在 官网 免费 下载 这 份 资料 。",
        targetPinyin = "Nǐ kěyǐ zài guānwǎng miǎnfèi xiàzài zhè fèn zīliào .",
        targetTranslation = "Kamu bisa mengunduh berkas ini secara gratis di situs resmi.",
        correctAnswer = "Kamu bisa mengunduh berkas ini secara gratis di situs resmi.",
        illustrationRes = 0,
        audioToSpeak = "你可以在官网免费下载这份资料。",
        options = listOf(
            "Kamu bisa mengunduh berkas ini secara gratis di situs resmi.",
            "Keamanan jaringan komputer kantor harus selalu dijaga.",
            "Kue buatan tangan ini rasanya tidak terlalu manis.",
            "Semua data keuangan sudah tercatat dengan rapi."
        )
    ),

    Exercise(
        id = "u171_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jaringan Wi-Fi di rumah barusan tiba-tiba terputus.",
        targetHanzi = "家里 的 无线 网络 刚才 突然 断 了 。",
        targetPinyin = "Jiālǐ de wúxiàn wǎngluò gāngcái tūrán duàn le .",
        wordChips = listOf("家里:Jiālǐ", "的:de", "无线:wúxiàn", "网络:wǎngluò", "刚才:gāngcái", "突然:tūrán", "断:duàn", "了:le", "。:."),
        correctAnswer = "家里,的,无线,网络,刚才,突然,断,了,。",
        illustrationRes = 0,
        audioToSpeak = "家里的无线网络刚才突然断了。"
    ),

    Exercise(
        id = "u171_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lagu ini sudah saya unduh ke dalam ponsel.",
        targetHanzi = "这 首 歌 我 已经 下载 到 手机 里 了 。",
        targetPinyin = "Zhè shǒu gē wǒ yǐjīng xiàzài dào shǒujī lǐ le .",
        wordChips = listOf("这:Zhè", "首:shǒu", "歌:gē", "我:wǒ", "已经:yǐjīng", "下载:xiàzài", "到:dào", "手机:shǒujī", "里:lǐ", "了:le", "。:."),
        correctAnswer = "这,首,歌,我,已经,下载,到,手机,里,了,。",
        audioToSpeak = "这首歌我已经下载到手机里了。"
    ),

    Exercise(
        id = "u171_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Internetnya cepat sekali, kurang dari satu menit sudah selesai diunduh.",
        targetHanzi = "网速 很快 ， 不到 一 分钟 就 下载 完 了 。",
        targetPinyin = "Wǎngsù hěnkuài , búdào yì fēnzhōng jiù xiàzài wán le .",
        wordChips = listOf("网速:Wǎngsù", "很快:hěnkuài", "，:,", "不到:búdào", "一:yì", "分钟:fēnzhōng", "就:jiù", "下载:xiàzài", "完:wán", "了:le", "。:."),
        correctAnswer = "网速,很快,，,不到,一,分钟,就,下载,完,了,。",
        audioToSpeak = "网速很快，不到一分钟就下载完了。"
    )
)
