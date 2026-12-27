package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab176Stage4Part1Exercises = listOf(
    Exercise(
        id = "u176_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "事先",
        targetPinyin = "shìxiān",
        targetTranslation = "sebelumnya / terlebih dahulu",
        correctAnswer = "sebelumnya / terlebih dahulu",
        audioToSpeak = "事先",
        pictureOptions = listOf(
            PictureOption("u176_s4_p1_opt1_1", "sebelumnya / terlebih dahulu", "", R.drawable.art_edu_notebook, true),
            PictureOption("u176_s4_p1_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u176_s4_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u176_s4_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u176_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顺",
        targetPinyin = "shùn",
        targetTranslation = "searah / lancar",
        correctAnswer = "searah / lancar",
        audioToSpeak = "顺",
        pictureOptions = listOf(
            PictureOption("u176_s4_p1_opt2_1", "searah / lancar", "", R.drawable.art_pos_front, true),
            PictureOption("u176_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u176_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u176_s4_p1_opt2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u176_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u176_s4_p1_m3_1", "事先", "shìxiān", "sebelumnya / terlebih dahulu"),
            MatchPairItem("u176_s4_p1_m3_2", "顺", "shùn", "searah / lancar"),
            MatchPairItem("u176_s4_p1_m3_3", "随时", "suíshí", "kapan saja"),
            MatchPairItem("u176_s4_p1_m3_4", "先后", "xiānhòu", "berurutan / bergantian")
        )
    ),

    Exercise(
        id = "u176_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebelumnya / terlebih dahulu",
        sentenceWithBlank = "事先 (________)",
        targetHanzi = "事先",
        targetPinyin = "shìxiān",
        correctAnswer = "shixian",
        keyboardKeys = listOf("s", "h", "i", "x", "a", "n", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "事先"
    ),

    Exercise(
        id = "u176_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "searah / lancar",
        sentenceWithBlank = "顺 (________)",
        targetHanzi = "顺",
        targetPinyin = "shùn",
        correctAnswer = "shun",
        keyboardKeys = listOf("s", "h", "u", "n", "a", "e", "i", "o", "g", "t", "l", "m"),
        audioToSpeak = "顺"
    ),

    Exercise(
        id = "u176_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果 不能 来 参加 ， 请 事先 通知 我 一声 。",
        targetPinyin = "Rúguǒ bùnéng lái cānjiā , qǐng shìxiān tōngzhī wǒ yìshēng .",
        targetTranslation = "Kalau tidak bisa datang ikut serta, tolong beri tahu saya sebelumnya.",
        correctAnswer = "Kalau tidak bisa datang ikut serta, tolong beri tahu saya sebelumnya.",
        audioToSpeak = "如果不能来参加，请事先通知我一声。",
        options = listOf(
            "Kalau tidak bisa datang ikut serta, tolong beri tahu saya sebelumnya.",
            "Jalan lurus mengikuti jalan ini sekitar seratus meter.",
            "Jika ada pertanyaan, kamu boleh menghubungi saya kapan saja.",
            "Para tamu datang satu per satu secara berurutan."
        )
    ),

    Exercise(
        id = "u176_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "顺 着 这 条 河 往前 走 ， 就 能 看到 公园 大门 。",
        targetPinyin = "Shùn zhe zhè tiáo hé wǎngqián zǒu , jiù néng kàndào gōngyuán dàmén .",
        targetTranslation = "Berjalan lurus mengikuti sungai ini, nanti akan terlihat gerbang taman.",
        correctAnswer = "Berjalan lurus mengikuti sungai ini, nanti akan terlihat gerbang taman.",
        illustrationRes = 0,
        audioToSpeak = "顺着这条河往前走，就能看到公园大门。",
        options = listOf(
            "Berjalan lurus mengikuti sungai ini, nanti akan terlihat gerbang taman.",
            "Kami sudah mempersiapkan rencana cadangan sebelumnya.",
            "Pintu ruang baca ini terbuka kapan saja bagi mahasiswa.",
            "Kedua tim secara berurutan mempresentasikan hasil kerja mereka."
        )
    ),

    Exercise(
        id = "u176_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum berangkat sebaiknya pesan hotel dan tiket terlebih dahulu.",
        targetHanzi = "出发 前 最好 事先 订 好 酒店 和 车票 。",
        targetPinyin = "Chūfā qián zuìhǎo shìxiān dìng hǎo jiǔdiàn hé chēpiào .",
        wordChips = listOf("出发:Chūfā", "前:qián", "最好:zuìhǎo", "事先:shìxiān", "订:dìng", "好:hǎo", "酒店:jiǔdiàn", "和:hé", "车票:chēpiào", "。:."),
        correctAnswer = "出发,前,最好,事先,订,好,酒店,和,车票,。",
        illustrationRes = 0,
        audioToSpeak = "出发前最好事先订好酒店和车票。"
    ),

    Exercise(
        id = "u176_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semoga di tahun baru segala urusanmu berjalan lancar sesuai harapan!",
        targetHanzi = "祝 你 新 的 一 年 万事 顺 心 ！",
        targetPinyin = "Zhù nǐ xīn de yì nián wànshì shùn xīn !",
        wordChips = listOf("祝:Zhù", "你:nǐ", "新:xīn", "的:de", "一:yì", "年:nián", "万事:wànshì", "顺:shùn", "心:xīn", "！:!"),
        correctAnswer = "祝,你,新,的,一,年,万事,顺,心,！",
        audioToSpeak = "祝你新的一年万事顺心！"
    ),

    Exercise(
        id = "u176_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelumnya saya tidak menyangka hari ini akan sedingin ini.",
        targetHanzi = "我 事先 没 想到 今天 会 这么 冷 。",
        targetPinyin = "Wǒ shìxiān méi xiǎngdào jīntiān huì zhème lěng .",
        wordChips = listOf("我:Wǒ", "事先:shìxiān", "没:méi", "想到:xiǎngdào", "今天:jīntiān", "会:huì", "这么:zhème", "冷:lěng", "。:."),
        correctAnswer = "我,事先,没,想到,今天,会,这么,冷,。",
        audioToSpeak = "我事先没想到今天会这么冷。"
    )
)

val bab176Stage4Part2Exercises = listOf(
    Exercise(
        id = "u176_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "随时",
        targetPinyin = "suíshí",
        targetTranslation = "kapan saja",
        correctAnswer = "kapan saja",
        audioToSpeak = "随时",
        pictureOptions = listOf(
            PictureOption("u176_s4_p2_opt1_1", "kapan saja", "", R.drawable.art_calendar_clock, true),
            PictureOption("u176_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u176_s4_p2_opt1_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u176_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u176_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "先后",
        targetPinyin = "xiānhòu",
        targetTranslation = "berurutan / bergantian",
        correctAnswer = "berurutan / bergantian",
        audioToSpeak = "先后",
        pictureOptions = listOf(
            PictureOption("u176_s4_p2_opt2_1", "berurutan / bergantian", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u176_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u176_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u176_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u176_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u176_s4_p2_m3_1", "事先", "shìxiān", "sebelumnya / terlebih dahulu"),
            MatchPairItem("u176_s4_p2_m3_2", "顺", "shùn", "searah / lancar"),
            MatchPairItem("u176_s4_p2_m3_3", "随时", "suíshí", "kapan saja"),
            MatchPairItem("u176_s4_p2_m3_4", "先后", "xiānhòu", "berurutan / bergantian")
        )
    ),

    Exercise(
        id = "u176_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kapan saja",
        sentenceWithBlank = "随时 (________)",
        targetHanzi = "随时",
        targetPinyin = "suíshí",
        correctAnswer = "suishi",
        keyboardKeys = listOf("s", "u", "i", "h", "a", "e", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "随时"
    ),

    Exercise(
        id = "u176_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berurutan / bergantian",
        sentenceWithBlank = "先后 (________)",
        targetHanzi = "先后",
        targetPinyin = "xiānhòu",
        correctAnswer = "xianhou",
        keyboardKeys = listOf("x", "i", "a", "n", "h", "o", "u", "e", "g", "s", "t", "l"),
        audioToSpeak = "先后"
    ),

    Exercise(
        id = "u176_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "有 任何 需要 帮忙 的 地方 ， 请 随时 联系 我 。",
        targetPinyin = "Yǒu rènhé xūyào bāngmáng de dìfang , qǐng suíshí liánxì wǒ .",
        targetTranslation = "Jika ada hal apa pun yang butuh bantuan, silakan hubungi saya kapan saja.",
        correctAnswer = "Jika ada hal apa pun yang butuh bantuan, silakan hubungi saya kapan saja.",
        audioToSpeak = "有任何需要帮忙的地方，请随时联系我。",
        options = listOf(
            "Jika ada hal apa pun yang butuh bantuan, silakan hubungi saya kapan saja.",
            "Mereka secara berurutan mengunjungi tiga kota wisata.",
            "Tolong siapkan berkasnya terlebih dahulu sebelum rapat.",
            "Kapal kecil itu melaju lancar mengikuti arus sungai."
        )
    ),

    Exercise(
        id = "u176_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 按照 报名 的 先后 顺序 依次 入场 。",
        targetPinyin = "Dàjiā ànzhào bàomíng de xiānhòu shùnxù yīcì rùchǎng .",
        targetTranslation = "Semua orang masuk ruangan secara bergantian sesuai urutan pendaftaran.",
        correctAnswer = "Semua orang masuk ruangan secara bergantian sesuai urutan pendaftaran.",
        illustrationRes = 0,
        audioToSpeak = "大家按照报名的先后顺序依次入场。",
        options = listOf(
            "Semua orang masuk ruangan secara bergantian sesuai urutan pendaftaran.",
            "Kamu boleh datang berkunjung ke rumah kami kapan saja.",
            "Ia sudah memberi tahu gurunya terlebih dahulu.",
            "Jalan terus mengikuti arah panah hijau itu."
        )
    ),

    Exercise(
        id = "u176_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Isi daya ponsel sampai penuh agar memudahkan kita berkomunikasi kapan saja.",
        targetHanzi = "手机 充 好 电 ， 方便 我们 随时 沟通 。",
        targetPinyin = "Shǒujī chōng hǎo diàn , fāngbiàn wǒmen suíshí gōutōng .",
        wordChips = listOf("手机:Shǒujī", "充:chōng", "好:hǎo", "电:diàn", "，:,", "方便:fāngbiàn", "我们:wǒmen", "随时:suíshí", "沟通:gōutōng", "。:."),
        correctAnswer = "手机,充,好,电,，,方便,我们,随时,沟通,。",
        illustrationRes = 0,
        audioToSpeak = "手机充好电，方便我们随时沟通。"
    ),

    Exercise(
        id = "u176_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia secara berturut-turut pernah bekerja di tiga perusahaan ternama.",
        targetHanzi = "他 先后 在 三 家 著名 企业 工作 过 。",
        targetPinyin = "Tā xiānhòu zài sān jiā zhùmíng qǐyè gōngzuò guo .",
        wordChips = listOf("他:Tā", "先后:xiānhòu", "在:zài", "三:sān", "家:jiā", "著名:zhùmíng", "企业:qǐyè", "工作:gōngzuò", "过:guo", "。:."),
        correctAnswer = "他,先后,在,三,家,著名,企业,工作,过,。",
        audioToSpeak = "他先后在三家著名企业工作过。"
    ),

    Exercise(
        id = "u176_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mengerjakan sesuatu harus jelas prioritas dan urutannya.",
        targetHanzi = "做 事情 要 分清 轻重 和 先后 。",
        targetPinyin = "Zuò shìqing yào fēnqīng qīngzhòng hé xiānhòu .",
        wordChips = listOf("做:Zuò", "事情:shìqing", "要:yào", "分清:fēnqīng", "轻重:qīngzhòng", "和:hé", "先后:xiānhòu", "。:."),
        correctAnswer = "做,事情,要,分清,轻重,和,先后,。",
        audioToSpeak = "做事情要分清轻重和先后。"
    )
)
