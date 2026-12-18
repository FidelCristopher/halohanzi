package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab39Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (照 -> memotret)
    Exercise(
        id = "u39_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "照",
        targetPinyin = "zhào",
        targetTranslation = "memotret",
        correctAnswer = "memotret",
        audioToSpeak = "照",
        pictureOptions = listOf(
            PictureOption("u39_s3_p1_opt1", "memotret", "", R.drawable.ic_digi_camera_photo, true),
            PictureOption("u39_s3_p1_opt2", "kado", "", R.drawable.ic_etq_gift_giving, false),
            PictureOption("u39_s3_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u39_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Ayo mendekat, saya motret foto bersama.)
    Exercise(
        id = "u39_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ayo merapat sedikit, saya potretkan foto bersama.",
        targetHanzi = "大家 靠 近 点 ， 我 照 张 合影 。",
        targetPinyin = "Dàjiā kào jìn diǎn , wǒ zhào zhāng héyǐng .",
        wordChips = listOf("大家:dàjiā", "靠:kào", "近:jìn", "点:diǎn", "，:,", "我:wǒ", "照:zhào", "张:zhāng", "合影:héyǐng", "。:."),
        correctAnswer = "大家,靠,近,点,，,我,照,张,合影,。",
        audioToSpeak = "来，大家靠近一点儿，我给你们照一张合影。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Memotret & Berfoto)
    Exercise(
        id = "u39_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s3_p1_m1", "照", "zhào", "memotret"),
            MatchPairItem("u39_s3_p1_m2", "照相", "zhàoxiàng", "berfoto"),
            MatchPairItem("u39_s3_p1_m3", "长城", "Chángchéng", "Tembok Besar"),
            MatchPairItem("u39_s3_p1_m4", "风景", "fēngjǐng", "pemandangan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (memotret -> zhào)
    Exercise(
        id = "u39_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memotret",
        sentenceWithBlank = "照 (________)",
        targetHanzi = "照",
        targetPinyin = "zhào",
        correctAnswer = "zhao",
        keyboardKeys = listOf("z", "h", "a", "o", "e", "i", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "照"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u39_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berdiri di Tembok Besar semua orang berhenti berfoto.",
        targetHanzi = "站 在 长城 上 大家 停下 照相 。",
        targetPinyin = "Zhàn zài Chángchéng shang dàjiā tíngxià zhàoxiàng .",
        wordChips = listOf("站:zhàn", "在:zài", "长城:Chángchéng", "上:shang", "大家:dàjiā", "停下:tíngxià", "照相:zhàoxiàng", "。:."),
        correctAnswer = "站,在,长城,上,大家,停下,照相,。",
        illustrationRes = 0,
        audioToSpeak = "站在长城上大家都忍不住停下来拍照照相。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u39_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这里的 风景 很 美 ， 我们 照相 吧 。",
        targetPinyin = "Zhèlǐde fēngjǐng hěn měi , wǒmen zhàoxiàng ba .",
        targetTranslation = "Pemandangan di sini sangat indah, mari kita berfoto.",
        correctAnswer = "Zhèlǐde fēngjǐng hěn měi , wǒmen zhàoxiàng ba .\n这里的 风景 很 美 ， 我们 照相 吧 。",
        options = listOf(
            "Zhèlǐde fēngjǐng hěn měi , wǒmen zhàoxiàng ba .\n这里的 风景 很 美 ， 我们 照相 吧 。",
            "Nàlǐde jiànzhù hěn qí , wǒmen shèyǐng ba .\n那里的 建筑 很 奇 ， 我们 摄影 吧 。",
            "Zhèlǐde húshuǐ hěn qīng , wǒmen liúyǐng ba .\n这里的 湖水 很 清 ， 我们 留影 吧 。"
        ),
        audioToSpeak = "这里的风景很美，我们照相吧。"
    ),

    // 7. Soal 7: Pilihan Gambar (照相 -> berfoto)
    Exercise(
        id = "u39_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "照相",
        targetPinyin = "zhàoxiàng",
        targetTranslation = "berfoto",
        correctAnswer = "berfoto",
        audioToSpeak = "照相",
        pictureOptions = listOf(
            PictureOption("u39_s3_p1_opt7_1", "berfoto", "", R.drawable.ic_digi_camera_photo, true),
            PictureOption("u39_s3_p1_opt7_2", "turis", "", R.drawable.art_tour_travel, false),
            PictureOption("u39_s3_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u39_s3_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (berfoto -> zhàoxiàng)
    Exercise(
        id = "u39_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berfoto",
        sentenceWithBlank = "照相 (________)",
        targetHanzi = "照相",
        targetPinyin = "zhàoxiàng",
        correctAnswer = "zhaoxiang",
        keyboardKeys = listOf("z", "h", "a", "o", "x", "i", "n", "g", "e", "u", "b", "d"),
        audioToSpeak = "照相"
    ),

    // 9. Soal 9: Susun Kalimat (Adik suka berfoto di depan taman bunga.)
    Exercise(
        id = "u39_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik perempuan suka berfoto di depan taman bunga.",
        targetHanzi = "小 妹妹 喜欢 在 花园 前 照相 。",
        targetPinyin = "Xiǎo mèimei xǐhuan zài huāyuán qián zhàoxiàng .",
        wordChips = listOf("小:xiǎo", "妹妹:mèimei", "喜欢:xǐhuan", "在:zài", "花园:huāyuán", "前:qián", "照相:zhàoxiàng", "。:."),
        correctAnswer = "小,妹妹,喜欢,在,花园,前,照相,。",
        audioToSpeak = "小妹妹喜欢在花园前照相。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Memotret & Berfoto)
    Exercise(
        id = "u39_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s3_p1_m10_1", "照", "zhào", "memotret"),
            MatchPairItem("u39_s3_p1_m10_2", "照相", "zhàoxiàng", "berfoto"),
            MatchPairItem("u39_s3_p1_m3", "合影", "héyǐng", "foto bersama"),
            MatchPairItem("u39_s3_p1_m4", "停下", "tíngxià", "berhenti")
        )
    )
)

val bab39Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (照片 -> foto potret)
    Exercise(
        id = "u39_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "照片",
        targetPinyin = "zhàopiàn",
        targetTranslation = "foto",
        correctAnswer = "foto",
        audioToSpeak = "照片",
        pictureOptions = listOf(
            PictureOption("u39_s3_p2_opt1", "foto", "", R.drawable.ic_digi_camera_photo, true),
            PictureOption("u39_s3_p2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u39_s3_p2_opt3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u39_s3_p2_opt4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Di album tersimpan banyak foto masa kecil.)
    Exercise(
        id = "u39_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di album tersimpan banyak foto masa kecil.",
        targetHanzi = "相册 里 保存 很多 童年 的 照片 。",
        targetPinyin = "Xiàngcè lǐ bǎocún hěnduō tóngnián de zhàopiàn .",
        wordChips = listOf("相册:xiàngcè", "里:lǐ", "保存:bǎocún", "很多:hěnduō", "童年:tóngnián", "的:de", "照片:zhàopiàn", "。:."),
        correctAnswer = "相册,里,保存,很多,童年,的,照片,。",
        audioToSpeak = "这本相册里保存着许多童年时代的珍贵照片。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Foto & Kamera)
    Exercise(
        id = "u39_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s3_p2_m1", "照片", "zhàopiàn", "foto potret"),
            MatchPairItem("u39_s3_p2_m2", "相机", "xiàngjī", "kamera"),
            MatchPairItem("u39_s3_p2_m3", "数码", "shùmǎ", "digital"),
            MatchPairItem("u39_s3_p2_m4", "相册", "xiàngcè", "album foto")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (foto -> zhàopiàn)
    Exercise(
        id = "u39_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "foto",
        sentenceWithBlank = "照片 (________)",
        targetHanzi = "照片",
        targetPinyin = "zhàopiàn",
        correctAnswer = "zhaopian",
        keyboardKeys = listOf("z", "h", "a", "o", "p", "i", "n", "e", "u", "b", "d", "g"),
        audioToSpeak = "照片"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u39_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia memakai kamera merekam pemandangan perjalanan.",
        targetHanzi = "他 用 相机 记录 旅途 的 风景 。",
        targetPinyin = "Tā yòng xiàngjī jìlù lǚtú de fēngjǐng .",
        wordChips = listOf("他:tā", "用:yòng", "相机:xiàngjī", "记录:jìlù", "旅途:lǚtú", "的:de", "风景:fēngjǐng", "。:."),
        correctAnswer = "他,用,相机,记录,旅途,的,风景,。",
        illustrationRes = 0,
        audioToSpeak = "他用专业数码相机记录下了旅途中的美丽风景。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u39_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 台 相机 拍 的 照片 非常 清楚 。",
        targetPinyin = "Zhè tái xiàngjī pāi de zhàopiàn fēicháng qīngchu .",
        targetTranslation = "Foto jepretan kamera ini sangat jernih.",
        correctAnswer = "Zhè tái xiàngjī pāi de zhàopiàn fēicháng qīngchu .\n这 台 相机 拍 的 照片 非常 清楚 。",
        options = listOf(
            "Zhè tái xiàngjī pāi de zhàopiàn fēicháng qīngchu .\n这 台 相机 拍 的 照片 非常 清楚 。",
            "Nà bù shǒujī lù de shìpín fēicháng bīzhēn .\n那 部 手机 录 的 视频 非常 逼真 。",
            "Zhè tái jīqì yìn de huàcè fēicháng jīngměi .\n这 台 机器 印 的 画册 非常 精美 。"
        ),
        audioToSpeak = "这台相机拍的照片非常清楚。"
    ),

    // 7. Soal 7: Pilihan Gambar (相机 -> kamera)
    Exercise(
        id = "u39_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相机",
        targetPinyin = "xiàngjī",
        targetTranslation = "kamera",
        correctAnswer = "kamera",
        audioToSpeak = "相机",
        pictureOptions = listOf(
            PictureOption("u39_s3_p2_opt7_1", "kamera", "", R.drawable.ic_digi_camera_photo, true),
            PictureOption("u39_s3_p2_opt7_2", "paspor", "", R.drawable.ic_tour_passport_abroad, false),
            PictureOption("u39_s3_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u39_s3_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (kamera -> xiàngjī)
    Exercise(
        id = "u39_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kamera",
        sentenceWithBlank = "相机 (________)",
        targetHanzi = "相机",
        targetPinyin = "xiàngjī",
        correctAnswer = "xiangji",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "j", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "相机"
    ),

    // 9. Soal 9: Susun Kalimat (Kamera baru ayah jepretannya mantap.)
    Exercise(
        id = "u39_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamera baru yang dibeli ayah jepretannya mantap.",
        targetHanzi = "爸爸 买 的 新 相机 拍照 很 棒 。",
        targetPinyin = "Bàba mǎi de xīn xiàngjī pāizhào hěn bàng .",
        wordChips = listOf("爸爸:bàba", "买:mǎi", "的:de", "新:xīn", "相机:xiàngjī", "拍照:pāizhào", "很:hěn", "棒:bàng", "。:."),
        correctAnswer = "爸爸,买,的,新,相机,拍照,很,棒,。",
        audioToSpeak = "爸爸买的新相机拍照很棒。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Foto & Kamera)
    Exercise(
        id = "u39_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u39_s3_p2_m10_1", "照片", "zhàopiàn", "foto"),
            MatchPairItem("u39_s3_p2_m10_2", "相机", "xiàngjī", "kamera"),
            MatchPairItem("u39_s3_p2_m3", "记录", "jìlù", "merekam"),
            MatchPairItem("u39_s3_p2_m4", "旅途", "lǚtú", "perjalanan")
        )
    )
)
