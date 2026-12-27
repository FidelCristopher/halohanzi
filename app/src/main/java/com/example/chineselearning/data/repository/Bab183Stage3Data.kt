package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab183Stage3Part1Exercises = listOf(
    Exercise(
        id = "u183_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "互动",
        targetPinyin = "hùdòng",
        targetTranslation = "interaksi / berinteraksi",
        correctAnswer = "interaksi / berinteraksi",
        audioToSpeak = "互动",
        pictureOptions = listOf(
            PictureOption("u183_s3_p1_opt1_1", "interaksi / berinteraksi", "", R.drawable.art_rel_couple, true),
            PictureOption("u183_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u183_s3_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u183_s3_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u183_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "系",
        targetPinyin = "jì",
        targetTranslation = "mengikat / memasang (sabuk)",
        correctAnswer = "mengikat / memasang (sabuk)",
        audioToSpeak = "系",
        pictureOptions = listOf(
            PictureOption("u183_s3_p1_opt2_1", "mengikat / memasang (sabuk)", "", R.drawable.art_cloth_shoes, true),
            PictureOption("u183_s3_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u183_s3_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u183_s3_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u183_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s3_p1_m3_1", "互动", "hùdòng", "interaksi / berinteraksi"),
            MatchPairItem("u183_s3_p1_m3_2", "系", "jì", "mengikat / memasang (sabuk)"),
            MatchPairItem("u183_s3_p1_m3_3", "连续", "liánxù", "berturut-turut"),
            MatchPairItem("u183_s3_p1_m3_4", "调", "tiáo", "menyetel / mengatur")
        )
    ),

    Exercise(
        id = "u183_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "interaksi / berinteraksi",
        sentenceWithBlank = "互动 (________)",
        targetHanzi = "互动",
        targetPinyin = "hùdòng",
        correctAnswer = "hudong",
        keyboardKeys = listOf("h", "u", "d", "o", "n", "g", "a", "e", "i", "s", "t", "l"),
        audioToSpeak = "互动"
    ),

    Exercise(
        id = "u183_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengikat / memasang (sabuk)",
        sentenceWithBlank = "系 (________)",
        targetHanzi = "系",
        targetPinyin = "jì",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "系"
    ),

    Exercise(
        id = "u183_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "课堂 上 老师 经常 设计 有趣 的 互动 游戏 。",
        targetPinyin = "Kètáng shàng lǎoshī jīngcháng shèjì yǒuqù de hùdòng yóuxì .",
        targetTranslation = "Di kelas guru sering merancang permainan interaktif yang menarik.",
        correctAnswer = "Di kelas guru sering merancang permainan interaktif yang menarik.",
        audioToSpeak = "课堂上老师经常设计有趣的互动游戏。",
        options = listOf(
            "Di kelas guru sering merancang permainan interaktif yang menarik.",
            "Saat naik mobil harap selalu memasang sabuk pengaman.",
            "Ia sudah berlari pagi tiga puluh hari berturut-turut.",
            "Tolong kecilkan sedikit volume televisi itu."
        )
    ),

    Exercise(
        id = "u183_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "上车 后 请 大家 系 好 安全带 。",
        targetPinyin = "Shàngchē hòu qǐng dàjiā jì hǎo ānquándài .",
        targetTranslation = "Setelah naik mobil mohon semuanya memasang sabuk pengaman dengan baik.",
        correctAnswer = "Setelah naik mobil mohon semuanya memasang sabuk pengaman dengan baik.",
        illustrationRes = 0,
        audioToSpeak = "上车后请大家系好安全带。",
        options = listOf(
            "Setelah naik mobil mohon semuanya memasang sabuk pengaman dengan baik.",
            "Interaksi yang hangat membuat suasana seminar lebih hidup.",
            "Hujan turun tiga hari berturut-turut di kota ini.",
            "Saya mengatur suhu AC agar ruangan tidak terlalu dingin."
        )
    ),

    Exercise(
        id = "u183_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di ruang siaran langsung pembawa acara berinteraksi hangat dengan penonton.",
        targetHanzi = "直播间 里 主播 热情 地 和 观众 互动 。",
        targetPinyin = "Zhíbōjiān lǐ zhǔbō rèqíng de hé guānzhòng hùdòng .",
        wordChips = listOf("直播间:Zhíbōjiān", "里:lǐ", "主播:zhǔbō", "热情:rèqíng", "地:de", "和:hé", "观众:guānzhòng", "互动:hùdòng", "。:."),
        correctAnswer = "直播间,里,主播,热情,地,和,观众,互动,。",
        illustrationRes = 0,
        audioToSpeak = "直播间里主播热情地和观众互动。"
    ),

    Exercise(
        id = "u183_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tali sepatumu longgar, cepat jongkok dan ikat dengan rapi ya.",
        targetHanzi = "你 的 鞋带 松 了 ， 快 蹲下来 系 好 吧 。",
        targetPinyin = "Nǐ de xiédài sōng le , kuài dūnxiàlái jì hǎo ba .",
        wordChips = listOf("你:Nǐ", "的:de", "鞋带:xiédài", "松:sōng", "了:le", "，:,", "快:kuài", "蹲下来:dūnxiàlái", "系:jì", "好:hǎo", "吧:ba", "。:."),
        correctAnswer = "你,的,鞋带,松,了,，,快,蹲下来,系,好,吧,。",
        audioToSpeak = "你的鞋带松了，快蹲下来系好吧。"
    ),

    Exercise(
        id = "u183_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak berinteraksi dengan anak membantu mempererat hubungan orang tua dan anak.",
        targetHanzi = "多 和 孩子 互动 有助于 增进 亲子 感情 。",
        targetPinyin = "Duō hé háizi hùdòng yǒuzhùyú zēngjìn qīnzǐ gǎnqíng .",
        wordChips = listOf("多:Duō", "和:hé", "孩子:háizi", "互动:hùdòng", "有助于:yǒuzhùyú", "增进:zēngjìn", "亲子:qīnzǐ", "感情:gǎnqíng", "。:."),
        correctAnswer = "多,和,孩子,互动,有助于,增进,亲子,感情,。",
        audioToSpeak = "多和孩子互动有助于增进亲子感情。"
    )
)

val bab183Stage3Part2Exercises = listOf(
    Exercise(
        id = "u183_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "连续",
        targetPinyin = "liánxù",
        targetTranslation = "berturut-turut",
        correctAnswer = "berturut-turut",
        audioToSpeak = "连续",
        pictureOptions = listOf(
            PictureOption("u183_s3_p2_opt1_1", "berturut-turut", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u183_s3_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u183_s3_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u183_s3_p2_opt1_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u183_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "调",
        targetPinyin = "tiáo",
        targetTranslation = "menyetel / mengatur",
        correctAnswer = "menyetel / mengatur",
        audioToSpeak = "调",
        pictureOptions = listOf(
            PictureOption("u183_s3_p2_opt2_1", "menyetel / mengatur", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u183_s3_p2_opt2_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u183_s3_p2_opt2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u183_s3_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u183_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s3_p2_m3_1", "互动", "hùdòng", "interaksi / berinteraksi"),
            MatchPairItem("u183_s3_p2_m3_2", "系", "jì", "mengikat / memasang (sabuk)"),
            MatchPairItem("u183_s3_p2_m3_3", "连续", "liánxù", "berturut-turut"),
            MatchPairItem("u183_s3_p2_m3_4", "调", "tiáo", "menyetel / mengatur")
        )
    ),

    Exercise(
        id = "u183_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berturut-turut",
        sentenceWithBlank = "连续 (________)",
        targetHanzi = "连续",
        targetPinyin = "liánxù",
        correctAnswer = "lianxu",
        keyboardKeys = listOf("l", "i", "a", "n", "x", "u", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "连续"
    ),

    Exercise(
        id = "u183_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyetel / mengatur",
        sentenceWithBlank = "调 (________)",
        targetHanzi = "调",
        targetPinyin = "tiáo",
        correctAnswer = "tiao",
        keyboardKeys = listOf("t", "i", "a", "o", "e", "u", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "调"
    ),

    Exercise(
        id = "u183_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 已经 连续 三 年 获得 优秀 员工 称号 了 。",
        targetPinyin = "Tā yǐjīng liánxù sān nián huòdé yōuxiù yuángōng chēnghào le .",
        targetTranslation = "Ia sudah tiga tahun berturut-turut meraih gelar karyawan teladan.",
        correctAnswer = "Ia sudah tiga tahun berturut-turut meraih gelar karyawan teladan.",
        audioToSpeak = "他已经连续三年获得优秀员工称号了。",
        options = listOf(
            "Ia sudah tiga tahun berturut-turut meraih gelar karyawan teladan.",
            "Tolong setel jam alarm pukul enam besok pagi.",
            "Sesi tanya jawab interaktif berlangsung sangat seru.",
            "Adik sudah bisa mengikat tali sepatunya sendiri."
        )
    ),

    Exercise(
        id = "u183_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 把 手机 屏幕 的 亮度 调 暗 一点 。",
        targetPinyin = "Qǐng bǎ shǒujī píngmù de liàngdù tiáo àn yìdiǎn .",
        targetTranslation = "Tolong atur kecerahan layar ponsel sedikit lebih redup.",
        correctAnswer = "Tolong atur kecerahan layar ponsel sedikit lebih redup.",
        illustrationRes = 0,
        audioToSpeak = "请把手机屏幕的亮度调暗一点。",
        options = listOf(
            "Tolong atur kecerahan layar ponsel sedikit lebih redup.",
            "Kami bekerja lembur dua malam berturut-turut demi proyek ini.",
            "Penonton diajak berinteraksi langsung di atas panggung.",
            "Ia mengikat syal hangat di lehernya sebelum keluar."
        )
    ),

    Exercise(
        id = "u183_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Drama ini saya tonton lima episode berturut-turut saat akhir pekan.",
        targetHanzi = "这 部 剧 我 周末 连续 看 了 五 集 。",
        targetPinyin = "Zhè bù jù wǒ zhōumò liánxù kàn le wǔ jí .",
        wordChips = listOf("这:Zhè", "部:bù", "剧:jù", "我:wǒ", "周末:zhōumò", "连续:liánxù", "看:kàn", "了:le", "五:wǔ", "集:jí", "。:."),
        correctAnswer = "这,部,剧,我,周末,连续,看,了,五,集,。",
        illustrationRes = 0,
        audioToSpeak = "这部剧我周末连续看了五集。"
    ),

    Exercise(
        id = "u183_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu bisa meracik sendiri semangkuk saus cocol sesuai selera.",
        targetHanzi = "你 可以 根据 口味 自己 调 一 碗 蘸料 。",
        targetPinyin = "Nǐ kěyǐ gēnjù kǒuwèi zìjǐ tiáo yì wǎn zhànliào .",
        wordChips = listOf("你:Nǐ", "可以:kěyǐ", "根据:gēnjù", "口味:kǒuwèi", "自己:zìjǐ", "调:tiáo", "一:yì", "碗:wǎn", "蘸料:zhànliào", "。:."),
        correctAnswer = "你,可以,根据,口味,自己,调,一,碗,蘸料,。",
        audioToSpeak = "你可以根据口味自己调一碗蘸料。"
    ),

    Exercise(
        id = "u183_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong besarkan sedikit volume speakernya.",
        targetHanzi = "请 把 音响 的 音量 稍微 调 大 一些 。",
        targetPinyin = "Qǐng bǎ yīnxiǎng de yīnliàng shāowēi tiáo dà yìxiē .",
        wordChips = listOf("请:Qǐng", "把:bǎ", "音响:yīnxiǎng", "的:de", "音量:yīnliàng", "稍微:shāowēi", "调:tiáo", "大:dà", "一些:yìxiē", "。:."),
        correctAnswer = "请,把,音响,的,音量,稍微,调,大,一些,。",
        audioToSpeak = "请把音响的音量稍微调大一些。"
    )
)
