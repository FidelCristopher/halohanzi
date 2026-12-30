package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 255 - Stage 3: Pengumuman, Publik & Forum
 * Kosakata: 公告 (gōnggào), 公众 (gōngzhòng), 论坛 (lùntán)
 */

val bab255Stage3Part1Exercises = listOf(
    Exercise(
        id = "u255_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小区电梯里贴了一张停水维修公告",
        targetPinyin = "Xiǎoqū diàntī lǐ tiēle yìzhāng tíngshuǐ wéixiū gōnggào",
        targetTranslation = "Di lift apartemen ditempel pengumuman perbaikan air mati.",
        dialogueSpeakerText = "这座新公园将于本周六向公众开放",
        dialogueSpeakerPinyin = "Zhèzuò xīn gōngyuán jiāngyú běnzhōuliù xiàng gōngzhòng kāifàng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("维修:wéixiū", "停水:tíngshuǐ", "公告:gōnggào", "里:lǐ", "一张:yìzhāng", "小区:Xiǎoqū", "电梯:diàntī", "贴了:tiēle"),
        correctAnswer = "小区,电梯,里,贴了,一张,停水,维修,公告",
        audioToSpeak = "小区电梯里贴了一张停水维修公告。"
    ),
    Exercise(
        id = "u255_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座新公园将于本周六向公众开放",
        targetPinyin = "Zhèzuò xīn gōngyuán jiāngyú běnzhōuliù xiàng gōngzhòng kāifàng",
        targetTranslation = "Taman baru ini akan dibuka untuk publik Sabtu ini.",
        dialogueSpeakerText = "小区电梯里贴了一张停水维修公告",
        dialogueSpeakerPinyin = "Xiǎoqū diàntī lǐ tiēle yìzhāng tíngshuǐ wéixiū gōnggào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("新:xīn", "公众:gōngzhòng", "这座:Zhèzuò", "开放:kāifàng", "公园:gōngyuán", "将于:jiāngyú", "本周六:běnzhōuliù", "向:xiàng"),
        correctAnswer = "这座,新,公园,将于,本周六,向,公众,开放",
        audioToSpeak = "这座新公园将于本周六向公众开放。"
    ),
    Exercise(
        id = "u255_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小区电梯里贴了一张停水维修公告",
        targetPinyin = "Xiǎoqū diàntī lǐ tiēle yìzhāng tíngshuǐ wéixiū gōnggào",
        targetTranslation = "Di lift apartemen ditempel pengumuman perbaikan air mati.",
        sentenceWithBlank = "____ 电梯 里 贴了 一张 停水 维修 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小区:Xiǎoqū", "公告:gōnggào", "维修:wéixiū", "停水:tíngshuǐ"),
        correctAnswer = "小区,公告",
        audioToSpeak = "小区电梯里贴了一张停水维修公告。"
    ),
    Exercise(
        id = "u255_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座新公园将于本周六向公众开放",
        targetPinyin = "Zhèzuò xīn gōngyuán jiāngyú běnzhōuliù xiàng gōngzhòng kāifàng",
        targetTranslation = "Taman baru ini akan dibuka untuk publik Sabtu ini.",
        sentenceWithBlank = "____ 新 公园 将于 本周六 向 公众 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这座:Zhèzuò", "开放:kāifàng", "新:xīn", "公众:gōngzhòng"),
        correctAnswer = "这座,开放",
        audioToSpeak = "这座新公园将于本周六向公众开放。"
    ),
    Exercise(
        id = "u255_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公告",
        targetPinyin = "gōnggào",
        targetTranslation = "pengumuman resmi",
        correctAnswer = "pengumuman resmi",
        audioToSpeak = "公告",
        pictureOptions = listOf(
            PictureOption("u255_s3_p1_p1_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u255_s3_p1_p1_4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u255_s3_p1_p1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u255_s3_p1_p1_1", "pengumuman resmi", "", R.drawable.art_gram_podium, true)
        )
    ),
    Exercise(
        id = "u255_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公众",
        targetPinyin = "gōngzhòng",
        targetTranslation = "masyarakat umum / publik",
        correctAnswer = "masyarakat umum / publik",
        audioToSpeak = "公众",
        pictureOptions = listOf(
            PictureOption("u255_s3_p1_p2_1", "masyarakat umum / publik", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u255_s3_p1_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u255_s3_p1_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u255_s3_p1_p2_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u255_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新媒体",
        targetPinyin = "xīnméitǐ",
        targetTranslation = "media baru / digital",
        correctAnswer = "media baru / digital",
        audioToSpeak = "新媒体",
        pictureOptions = listOf(
            PictureOption("u255_s3_p1_q3_pc1_opt4", "media baru / digital", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s3_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u255_s3_p1_q3_pc1_opt2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u255_s3_p1_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u255_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多媒体",
        targetPinyin = "duōméitǐ",
        targetTranslation = "multimedia",
        correctAnswer = "multimedia",
        audioToSpeak = "多媒体",
        pictureOptions = listOf(
            PictureOption("u255_s3_p1_q3_pc2_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u255_s3_p1_q3_pc2_opt3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u255_s3_p1_q3_pc2_opt1", "multimedia", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s3_p1_q3_pc2_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u255_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u255_s3_p1_q3_1", "公告", "gōnggào", "pengumuman resmi"),
            MatchPairItem("u255_s3_p1_q3_2", "公众", "gōngzhòng", "masyarakat umum / publik"),
            MatchPairItem("u255_s3_p1_q3_3", "新媒体", "xīnméitǐ", "media baru / digital"),
            MatchPairItem("u255_s3_p1_q3_4", "多媒体", "duōméitǐ", "multimedia")
        )
    ),
    Exercise(
        id = "u255_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengumuman resmi",
        sentenceWithBlank = "公告 (________)",
        targetHanzi = "公告",
        targetPinyin = "gōnggào",
        correctAnswer = "gonggao",
        keyboardKeys = listOf("g", "o", "n", "a", "e", "i", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "公告"
    ),
    Exercise(
        id = "u255_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masyarakat umum / publik",
        sentenceWithBlank = "公众 (________)",
        targetHanzi = "公众",
        targetPinyin = "gōngzhòng",
        correctAnswer = "gongzhong",
        keyboardKeys = listOf("g", "o", "n", "z", "h", "a", "e", "i", "u", "b", "d", "j"),
        audioToSpeak = "公众"
    ),
    Exercise(
        id = "u255_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小区 电梯 里 贴了 一张 停水 维修 公告",
        targetPinyin = "Xiǎoqū diàntī lǐ tiēle yìzhāng tíngshuǐ wéixiū gōnggào",
        targetTranslation = "Di lift apartemen ditempel pengumuman perbaikan air mati.",
        options = listOf(
            "Di lift apartemen ditempel pengumuman perbaikan air mati.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di lift apartemen ditempel pengumuman perbaikan air mati.",
        audioToSpeak = "小区电梯里贴了一张停水维修公告。"
    ),
    Exercise(
        id = "u255_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 新 公园 将于 本周六 向 公众 开放",
        targetPinyin = "Zhèzuò xīn gōngyuán jiāngyú běnzhōuliù xiàng gōngzhòng kāifàng",
        targetTranslation = "Taman baru ini akan dibuka untuk publik Sabtu ini.",
        options = listOf(
            "Taman baru ini akan dibuka untuk publik Sabtu ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Taman baru ini akan dibuka untuk publik Sabtu ini.",
        audioToSpeak = "这座新公园将于本周六向公众开放。"
    ),
    Exercise(
        id = "u255_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "小区 电梯 里 贴了 一张 停水 维修 公告",
        targetPinyin = "Xiǎoqū diàntī lǐ tiēle yìzhāng tíngshuǐ wéixiū gōnggào",
        targetTranslation = "Di lift apartemen ditempel pengumuman perbaikan air mati.",
        sentenceWithBlank = "Arti dari 「公告」 adalah ________.",
        options = listOf("multimedia", "pengumuman resmi", "media baru", "penyiar"),
        correctAnswer = "pengumuman resmi",
        audioToSpeak = "小区电梯里贴了一张停水维修公告。"
    ),
    Exercise(
        id = "u255_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di lift apartemen ditempel pengumuman perbaikan air mati.",
        targetHanzi = "小区 电梯 里 贴了 一张 停水 维修 公告",
        targetPinyin = "Xiǎoqū diàntī lǐ tiēle yìzhāng tíngshuǐ wéixiū gōnggào",
        wordChips = listOf("维修:wéixiū", "停水:tíngshuǐ", "公告:gōnggào", "里:lǐ", "一张:yìzhāng", "小区:Xiǎoqū", "电梯:diàntī", "贴了:tiēle"),
        correctAnswer = "小区,电梯,里,贴了,一张,停水,维修,公告",
        illustrationRes = 0,
        audioToSpeak = "小区电梯里贴了一张停水维修公告。"
    ),
    Exercise(
        id = "u255_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Taman baru ini akan dibuka untuk publik Sabtu ini.",
        targetHanzi = "这座 新 公园 将于 本周六 向 公众 开放",
        targetPinyin = "Zhèzuò xīn gōngyuán jiāngyú běnzhōuliù xiàng gōngzhòng kāifàng",
        wordChips = listOf("新:xīn", "公众:gōngzhòng", "这座:Zhèzuò", "开放:kāifàng", "公园:gōngyuán", "将于:jiāngyú", "本周六:běnzhōuliù", "向:xiàng"),
        correctAnswer = "这座,新,公园,将于,本周六,向,公众,开放",
        audioToSpeak = "这座新公园将于本周六向公众开放。"
    )
)

val bab255Stage3Part2Exercises = listOf(
    Exercise(
        id = "u255_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公众",
        targetPinyin = "gōngzhòng",
        targetTranslation = "masyarakat umum / publik",
        correctAnswer = "masyarakat umum / publik",
        audioToSpeak = "公众",
        pictureOptions = listOf(
            PictureOption("u255_s3_p2_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u255_s3_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u255_s3_p2_p1_1", "masyarakat umum / publik", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u255_s3_p2_p1_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u255_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "论坛",
        targetPinyin = "lùntán",
        targetTranslation = "forum diskusi",
        correctAnswer = "forum diskusi",
        audioToSpeak = "论坛",
        pictureOptions = listOf(
            PictureOption("u255_s3_p2_p2_1", "forum diskusi", "", R.drawable.art_social_discussion, true),
            PictureOption("u255_s3_p2_p2_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u255_s3_p2_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u255_s3_p2_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u255_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新媒体",
        targetPinyin = "xīnméitǐ",
        targetTranslation = "media baru / digital",
        correctAnswer = "media baru / digital",
        audioToSpeak = "新媒体",
        pictureOptions = listOf(
            PictureOption("u255_s3_p2_q3_pc1_opt3", "media baru / digital", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s3_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u255_s3_p2_q3_pc1_opt1", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u255_s3_p2_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u255_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多媒体",
        targetPinyin = "duōméitǐ",
        targetTranslation = "multimedia",
        correctAnswer = "multimedia",
        audioToSpeak = "多媒体",
        pictureOptions = listOf(
            PictureOption("u255_s3_p2_q3_pc2_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u255_s3_p2_q3_pc2_opt2", "multimedia", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s3_p2_q3_pc2_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u255_s3_p2_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u255_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u255_s3_p2_q3_1", "公众", "gōngzhòng", "masyarakat umum / publik"),
            MatchPairItem("u255_s3_p2_q3_2", "论坛", "lùntán", "forum diskusi"),
            MatchPairItem("u255_s3_p2_q3_3", "新媒体", "xīnméitǐ", "media baru / digital"),
            MatchPairItem("u255_s3_p2_q3_4", "多媒体", "duōméitǐ", "multimedia")
        )
    ),
    Exercise(
        id = "u255_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "masyarakat umum / publik",
        sentenceWithBlank = "公众 (________)",
        targetHanzi = "公众",
        targetPinyin = "gōngzhòng",
        correctAnswer = "gongzhong",
        keyboardKeys = listOf("g", "o", "n", "z", "h", "a", "e", "i", "u", "b", "d", "j"),
        audioToSpeak = "公众"
    ),
    Exercise(
        id = "u255_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "forum diskusi",
        sentenceWithBlank = "论坛 (________)",
        targetHanzi = "论坛",
        targetPinyin = "lùntán",
        correctAnswer = "luntan",
        keyboardKeys = listOf("l", "u", "n", "t", "a", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "论坛"
    ),
    Exercise(
        id = "u255_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我常 在 摄影 论坛 里 学习 修图 技巧",
        targetPinyin = "Wǒcháng zài shèyǐng lùntán lǐ xuéxí xiūtú jìqiǎo",
        targetTranslation = "Saya sering belajar teknik edit foto di forum fotografi.",
        options = listOf(
            "Saya sering belajar teknik edit foto di forum fotografi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sering belajar teknik edit foto di forum fotografi.",
        audioToSpeak = "我常在摄影论坛里学习修图技巧。"
    ),
    Exercise(
        id = "u255_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 大家 留意 网站 首页 的 最新 公告",
        targetPinyin = "Qǐng dàjiā liúyì wǎngzhàn shǒuyè de zuìxīn gōnggào",
        targetTranslation = "Mohon semua memperhatikan pengumuman terbaru di beranda situs.",
        options = listOf(
            "Mohon semua memperhatikan pengumuman terbaru di beranda situs.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mohon semua memperhatikan pengumuman terbaru di beranda situs.",
        audioToSpeak = "请大家留意网站首页的最新公告。"
    ),
    Exercise(
        id = "u255_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我常 在 摄影 论坛 里 学习 修图 技巧",
        targetPinyin = "Wǒcháng zài shèyǐng lùntán lǐ xuéxí xiūtú jìqiǎo",
        targetTranslation = "Saya sering belajar teknik edit foto di forum fotografi.",
        sentenceWithBlank = "Arti dari 「公众」 adalah ________.",
        options = listOf("masyarakat umum", "multimedia", "penyiar", "media baru"),
        correctAnswer = "masyarakat umum",
        audioToSpeak = "我常在摄影论坛里学习修图技巧。"
    ),
    Exercise(
        id = "u255_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sering belajar teknik edit foto di forum fotografi.",
        targetHanzi = "我常 在 摄影 论坛 里 学习 修图 技巧",
        targetPinyin = "Wǒcháng zài shèyǐng lùntán lǐ xuéxí xiūtú jìqiǎo",
        wordChips = listOf("我常:Wǒcháng", "在:zài", "里:lǐ", "修图:xiūtú", "学习:xuéxí", "技巧:jìqiǎo", "论坛:lùntán", "摄影:shèyǐng"),
        correctAnswer = "我常,在,摄影,论坛,里,学习,修图,技巧",
        illustrationRes = 0,
        audioToSpeak = "我常在摄影论坛里学习修图技巧。"
    ),
    Exercise(
        id = "u255_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mohon semua memperhatikan pengumuman terbaru di beranda situs.",
        targetHanzi = "请 大家 留意 网站 首页 的 最新 公告",
        targetPinyin = "Qǐng dàjiā liúyì wǎngzhàn shǒuyè de zuìxīn gōnggào",
        wordChips = listOf("请:Qǐng", "网站:wǎngzhàn", "首页:shǒuyè", "留意:liúyì", "公告:gōnggào", "的:de", "最新:zuìxīn", "大家:dàjiā"),
        correctAnswer = "请,大家,留意,网站,首页,的,最新,公告",
        audioToSpeak = "请大家留意网站首页的最新公告。"
    )
)
