package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab183Stage1Part1Exercises = listOf(
    Exercise(
        id = "u183_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "保持",
        targetPinyin = "bǎochí",
        targetTranslation = "menjaga / mempertahankan",
        correctAnswer = "menjaga / mempertahankan",
        audioToSpeak = "保持",
        pictureOptions = listOf(
            PictureOption("u183_s1_p1_opt1_1", "menjaga / mempertahankan", "", R.drawable.art_med_healthy, true),
            PictureOption("u183_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u183_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u183_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u183_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "持续",
        targetPinyin = "chíxù",
        targetTranslation = "berlangsung terus",
        correctAnswer = "berlangsung terus",
        audioToSpeak = "持续",
        pictureOptions = listOf(
            PictureOption("u183_s1_p1_opt2_1", "berlangsung terus", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u183_s1_p1_opt2_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u183_s1_p1_opt2_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u183_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u183_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s1_p1_m3_1", "保持", "bǎochí", "menjaga / mempertahankan"),
            MatchPairItem("u183_s1_p1_m3_2", "持续", "chíxù", "berlangsung terus"),
            MatchPairItem("u183_s1_p1_m3_3", "处", "chǔ", "berada / bergaul"),
            MatchPairItem("u183_s1_p1_m3_4", "处理", "chǔlǐ", "menangani / menyelesaikan")
        )
    ),

    Exercise(
        id = "u183_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjaga / mempertahankan",
        sentenceWithBlank = "保持 (________)",
        targetHanzi = "保持",
        targetPinyin = "bǎochí",
        correctAnswer = "baochi",
        keyboardKeys = listOf("b", "a", "o", "c", "h", "i", "e", "u", "n", "g", "s", "t"),
        audioToSpeak = "保持"
    ),

    Exercise(
        id = "u183_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlangsung terus",
        sentenceWithBlank = "持续 (________)",
        targetHanzi = "持续",
        targetPinyin = "chíxù",
        correctAnswer = "chixu",
        keyboardKeys = listOf("c", "h", "i", "x", "u", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "持续"
    ),

    Exercise(
        id = "u183_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 图书馆 看书 时 ， 请 大家 保持 安静 。",
        targetPinyin = "Zài túshūguǎn kànshū shí , qǐng dàjiā bǎochí ānjìng .",
        targetTranslation = "Saat membaca di perpustakaan, mohon semuanya menjaga ketenangan.",
        correctAnswer = "Saat membaca di perpustakaan, mohon semuanya menjaga ketenangan.",
        audioToSpeak = "在图书馆看书时，请大家保持安静。",
        options = listOf(
            "Saat membaca di perpustakaan, mohon semuanya menjaga ketenangan.",
            "Hujan gerimis ini sudah berlangsung terus sejak pagi.",
            "Di situasi sulit pun ia tetap berusaha berpikir jernih.",
            "Ia sangat pandai menangani keluhan pelanggan dengan ramah."
        )
    ),

    Exercise(
        id = "u183_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 场 精彩 的 音乐会 持续 了 将近 三 个 小时 。",
        targetPinyin = "Zhè chǎng jīngcǎi de yīnyuèhuì chíxù le jiāngjìn sān ge xiǎoshí .",
        targetTranslation = "Konser musik yang memukau ini berlangsung hampir tiga jam.",
        correctAnswer = "Konser musik yang memukau ini berlangsung hampir tiga jam.",
        illustrationRes = 0,
        audioToSpeak = "这场精彩的音乐会持续了将近三个小时。",
        options = listOf(
            "Konser musik yang memukau ini berlangsung hampir tiga jam.",
            "Kita harus selalu menjaga pola tidur yang teratur.",
            "Ia mudah bergaul dengan rekan kerja baru.",
            "Tolong tangani email penting ini sebelum makan siang."
        )
    ),

    Exercise(
        id = "u183_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apa pun yang terjadi, harus tetap menjaga sikap optimis.",
        targetHanzi = "不管 遇到 什么 事 ， 都 要 保持 乐观 的 心态 。",
        targetPinyin = "Bùguǎn yùdào shénme shì , dōu yào bǎochí lèguān de xīntài .",
        wordChips = listOf("不管:Bùguǎn", "遇到:yùdào", "什么:shénme", "事:shì", "，:,", "都:dōu", "要:yào", "保持:bǎochí", "乐观:lèguān", "的:de", "心态:xīntài", "。:."),
        correctAnswer = "不管,遇到,什么,事,，,都,要,保持,乐观,的,心态,。",
        illustrationRes = 0,
        audioToSpeak = "不管遇到什么事，都要保持乐观的心态。"
    ),

    Exercise(
        id = "u183_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Cuaca panas diperkirakan masih akan berlangsung dua sampai tiga hari.",
        targetHanzi = "高温 天气 预计 还 会 持续 两 三 天 。",
        targetPinyin = "Gāowēn tiānqì yùjì hái huì chíxù liǎng sān tiān .",
        wordChips = listOf("高温:Gāowēn", "天气:tiānqì", "预计:yùjì", "还:hái", "会:huì", "持续:chíxù", "两:liǎng", "三:sān", "天:tiān", "。:."),
        correctAnswer = "高温,天气,预计,还,会,持续,两,三,天,。",
        audioToSpeak = "高温天气预计还会持续两三天。"
    ),

    Exercise(
        id = "u183_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah lulus kami selalu menjaga komunikasi yang erat.",
        targetHanzi = "我们 毕业 后 一直 保持 着 密切 联系 。",
        targetPinyin = "Wǒmen bìyè hòu yìzhí bǎochí zhe mìqiè liánxì .",
        wordChips = listOf("我们:Wǒmen", "毕业:bìyè", "后:hòu", "一直:yìzhí", "保持:bǎochí", "着:zhe", "密切:mìqiè", "联系:liánxì", "。:."),
        correctAnswer = "我们,毕业,后,一直,保持,着,密切,联系,。",
        audioToSpeak = "我们毕业后一直保持着密切联系。"
    )
)

val bab183Stage1Part2Exercises = listOf(
    Exercise(
        id = "u183_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "处",
        targetPinyin = "chǔ",
        targetTranslation = "berada / bergaul",
        correctAnswer = "berada / bergaul",
        audioToSpeak = "处",
        pictureOptions = listOf(
            PictureOption("u183_s1_p2_opt1_1", "berada / bergaul", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u183_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u183_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u183_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u183_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "处理",
        targetPinyin = "chǔlǐ",
        targetTranslation = "menangani / menyelesaikan",
        correctAnswer = "menangani / menyelesaikan",
        audioToSpeak = "处理",
        pictureOptions = listOf(
            PictureOption("u183_s1_p2_opt2_1", "menangani / menyelesaikan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u183_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u183_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u183_s1_p2_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u183_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u183_s1_p2_m3_1", "保持", "bǎochí", "menjaga / mempertahankan"),
            MatchPairItem("u183_s1_p2_m3_2", "持续", "chíxù", "berlangsung terus"),
            MatchPairItem("u183_s1_p2_m3_3", "处", "chǔ", "berada / bergaul"),
            MatchPairItem("u183_s1_p2_m3_4", "处理", "chǔlǐ", "menangani / menyelesaikan")
        )
    ),

    Exercise(
        id = "u183_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berada / bergaul",
        sentenceWithBlank = "处 (________)",
        targetHanzi = "处",
        targetPinyin = "chǔ",
        correctAnswer = "chu",
        keyboardKeys = listOf("c", "h", "u", "a", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "处"
    ),

    Exercise(
        id = "u183_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menangani / menyelesaikan",
        sentenceWithBlank = "处理 (________)",
        targetHanzi = "处理",
        targetPinyin = "chǔlǐ",
        correctAnswer = "chuli",
        keyboardKeys = listOf("c", "h", "u", "l", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "处理"
    ),

    Exercise(
        id = "u183_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "即使 处 在 困难 时期 ， 我们 也 不能 轻言 放弃 。",
        targetPinyin = "Jíshǐ chǔ zài kùnnan shíqī , wǒmen yě bùnéng qīngyán fàngqì .",
        targetTranslation = "Meskipun berada di masa sulit, kita tidak boleh mudah menyerah.",
        correctAnswer = "Meskipun berada di masa sulit, kita tidak boleh mudah menyerah.",
        audioToSpeak = "即使处在困难时期，我们也不能轻言放弃。",
        options = listOf(
            "Meskipun berada di masa sulit, kita tidak boleh mudah menyerah.",
            "Masalah teknis ini sudah ditangani dengan cepat oleh tim IT.",
            "Harap jaga jarak aman saat berkendara di jalan tol.",
            "Pertemuan diskusi berlangsung hingga pukul lima sore."
        )
    ),

    Exercise(
        id = "u183_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 非常 擅长 处理 各种 突发 情况 。",
        targetPinyin = "Tā fēicháng shàncháng chǔlǐ gèzhǒng tūfā qíngkuàng .",
        targetTranslation = "Ia sangat mahir menangani berbagai situasi mendadak.",
        correctAnswer = "Ia sangat mahir menangani berbagai situasi mendadak.",
        illustrationRes = 0,
        audioToSpeak = "他非常擅长处理各种突发情况。",
        options = listOf(
            "Ia sangat mahir menangani berbagai situasi mendadak.",
            "Hubungan kami dengan tetangga terjalin dengan sangat baik.",
            "Jaga kebersihan kamar agar nyaman ditempati.",
            "Program promosi ini berlangsung sampai akhir bulan."
        )
    ),

    Exercise(
        id = "u183_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rekan kerja baru ini sifatnya ceria, sangat enak diajak bergaul.",
        targetHanzi = "这 位 新 同事 性格 开朗 ， 很 好 处 。",
        targetPinyin = "Zhè wèi xīn tóngshì xìnggé kāilǎng , hěn hǎo chǔ .",
        wordChips = listOf("这:Zhè", "位:wèi", "新:xīn", "同事:tóngshì", "性格:xìnggé", "开朗:kāilǎng", "，:,", "很:hěn", "好:hǎo", "处:chǔ", "。:."),
        correctAnswer = "这,位,新,同事,性格,开朗,，,很,好,处,。",
        illustrationRes = 0,
        audioToSpeak = "这位新同事性格开朗，很好处。"
    ),

    Exercise(
        id = "u183_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya selesaikan dulu dokumen di tangan ini baru menemui kamu.",
        targetHanzi = "我 先 处理 完 手头 这 份 文件 就 去 找 你 。",
        targetPinyin = "Wǒ xiān chǔlǐ wán shǒutóu zhè fèn wénjiàn jiù qù zhǎo nǐ .",
        wordChips = listOf("我:Wǒ", "先:xiān", "处理:chǔlǐ", "完:wán", "手头:shǒutóu", "这:zhè", "份:fèn", "文件:wénjiàn", "就:jiù", "去:qù", "找:zhǎo", "你:nǐ", "。:."),
        correctAnswer = "我,先,处理,完,手头,这,份,文件,就,去,找,你,。",
        audioToSpeak = "我先处理完手头这份文件就去找你。"
    ),

    Exercise(
        id = "u183_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Berpikir tenang baru bisa menangani masalah dengan baik.",
        targetHanzi = "冷静 思考 才 能 妥善 处理 好 问题 。",
        targetPinyin = "Lěngjìng sīkǎo cái néng tuǒshàn chǔlǐ hǎo wèntí .",
        wordChips = listOf("冷静:Lěngjìng", "思考:sīkǎo", "才:cái", "能:néng", "妥善:tuǒshàn", "处理:chǔlǐ", "好:hǎo", "问题:wèntí", "。:."),
        correctAnswer = "冷静,思考,才,能,妥善,处理,好,问题,。",
        audioToSpeak = "冷静思考才能妥善处理好问题。"
    )
)
