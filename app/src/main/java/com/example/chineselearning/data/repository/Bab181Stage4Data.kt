package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab181Stage4Part1Exercises = listOf(
    Exercise(
        id = "u181_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明确",
        targetPinyin = "míngquè",
        targetTranslation = "jelas / tegas",
        correctAnswer = "jelas / tegas",
        audioToSpeak = "明确",
        pictureOptions = listOf(
            PictureOption("u181_s4_p1_opt1_1", "jelas / tegas", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u181_s4_p1_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u181_s4_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u181_s4_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u181_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "确定",
        targetPinyin = "quèdìng",
        targetTranslation = "memastikan / pasti",
        correctAnswer = "memastikan / pasti",
        audioToSpeak = "确定",
        pictureOptions = listOf(
            PictureOption("u181_s4_p1_opt2_1", "memastikan / pasti", "", R.drawable.art_cal_today, true),
            PictureOption("u181_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u181_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u181_s4_p1_opt2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u181_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s4_p1_m3_1", "明确", "míngquè", "jelas / tegas"),
            MatchPairItem("u181_s4_p1_m3_2", "确定", "quèdìng", "memastikan / pasti"),
            MatchPairItem("u181_s4_p1_m3_3", "说不定", "shuōbudìng", "siapa tahu / barangkali"),
            MatchPairItem("u181_s4_p1_m3_4", "稳定", "wěndìng", "stabil / mantap")
        )
    ),

    Exercise(
        id = "u181_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jelas / tegas",
        sentenceWithBlank = "明确 (________)",
        targetHanzi = "明确",
        targetPinyin = "míngquè",
        correctAnswer = "mingque",
        keyboardKeys = listOf("m", "i", "n", "g", "q", "u", "e", "a", "o", "h", "s", "t"),
        audioToSpeak = "明确"
    ),

    Exercise(
        id = "u181_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memastikan / pasti",
        sentenceWithBlank = "确定 (________)",
        targetHanzi = "确定",
        targetPinyin = "quèdìng",
        correctAnswer = "queding",
        keyboardKeys = listOf("q", "u", "e", "d", "i", "n", "g", "a", "o", "h", "s", "t"),
        audioToSpeak = "确定"
    ),

    Exercise(
        id = "u181_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 首先 要 明确 这 次 活动 的 主要 目标 。",
        targetPinyin = "Wǒmen shǒuxiān yào míngquè zhè cì huódòng de zhǔyào mùbiāo .",
        targetTranslation = "Pertama-tama kita harus memperjelas tujuan utama acara ini.",
        correctAnswer = "Pertama-tama kita harus memperjelas tujuan utama acara ini.",
        audioToSpeak = "我们首先要明确这次活动的主要目标。",
        options = listOf(
            "Pertama-tama kita harus memperjelas tujuan utama acara ini.",
            "Tolong pastikan lagi jam keberangkatan kereta besok.",
            "Coba saja dulu, siapa tahu kamu bisa menang!",
            "Koneksi internet di kantor hari ini sangat stabil."
        )
    ),

    Exercise(
        id = "u181_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 确定 明天 下午 有空 一起 喝 咖啡 吗 ？",
        targetPinyin = "Nǐ quèdìng míngtiān xiàwǔ yǒukòng yìqǐ hē kāfēi ma ?",
        targetTranslation = "Kamu yakin besok sore ada waktu kosong untuk ngopi bareng?",
        correctAnswer = "Kamu yakin besok sore ada waktu kosong untuk ngopi bareng?",
        illustrationRes = 0,
        audioToSpeak = "你确定明天下午有空一起喝咖啡吗？",
        options = listOf(
            "Kamu yakin besok sore ada waktu kosong untuk ngopi bareng?",
            "Aturan lomba sudah tertulis sangat jelas di situs web.",
            "Siapa tahu sore nanti matahari akan keluar lagi.",
            "Ia sekarang memiliki pekerjaan dan penghasilan yang stabil."
        )
    ),

    Exercise(
        id = "u181_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Manajer membagikan tugas yang sangat jelas kepada semua orang.",
        targetHanzi = "经理 给 大家 分配 了 非常 明确 的 任务 。",
        targetPinyin = "Jīnglǐ gěi dàjiā fēnpèi le fēicháng míngquè de rènwu .",
        wordChips = listOf("经理:Jīnglǐ", "给:gěi", "大家:dàjiā", "分配:fēnpèi", "了:le", "非常:fēicháng", "明确:míngquè", "的:de", "任务:rènwu", "。:."),
        correctAnswer = "经理,给,大家,分配,了,非常,明确,的,任务,。",
        illustrationRes = 0,
        audioToSpeak = "经理给大家分配了非常明确的任务。"
    ),

    Exercise(
        id = "u181_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum berangkat pastikan sekali lagi pintu dan jendela sudah tertutup rapat.",
        targetHanzi = "出发 前 再 确定 一下 门窗 都 关 好 了 。",
        targetPinyin = "Chūfā qián zài quèdìng yíxià ménchuāng dōu guān hǎo le .",
        wordChips = listOf("出发:Chūfā", "前:qián", "再:zài", "确定:quèdìng", "一下:yíxià", "门窗:ménchuāng", "都:dōu", "关:guān", "好:hǎo", "了:le", "。:."),
        correctAnswer = "出发,前,再,确定,一下,门窗,都,关,好,了,。",
        audioToSpeak = "出发前再确定一下门窗都关好了。"
    ),

    Exercise(
        id = "u181_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lokasi pasti rapat sudah ditetapkan.",
        targetHanzi = "会议 的 具体 地点 已经 确定 下来 了 。",
        targetPinyin = "Huìyì de jùtǐ dìdiǎn yǐjīng quèdìng xiàlái le .",
        wordChips = listOf("会议:Huìyì", "的:de", "具体:jùtǐ", "地点:dìdiǎn", "已经:yǐjīng", "确定:quèdìng", "下来:xiàlái", "了:le", "。:."),
        correctAnswer = "会议,的,具体,地点,已经,确定,下来,了,。",
        audioToSpeak = "会议的具体地点已经确定下来了。"
    )
)

val bab181Stage4Part2Exercises = listOf(
    Exercise(
        id = "u181_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "说不定",
        targetPinyin = "shuōbudìng",
        targetTranslation = "siapa tahu / barangkali",
        correctAnswer = "siapa tahu / barangkali",
        audioToSpeak = "说不定",
        pictureOptions = listOf(
            PictureOption("u181_s4_p2_opt1_1", "siapa tahu / barangkali", "", R.drawable.art_log_question, true),
            PictureOption("u181_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u181_s4_p2_opt1_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u181_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u181_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "稳定",
        targetPinyin = "wěndìng",
        targetTranslation = "stabil / mantap",
        correctAnswer = "stabil / mantap",
        audioToSpeak = "稳定",
        pictureOptions = listOf(
            PictureOption("u181_s4_p2_opt2_1", "stabil / mantap", "", R.drawable.art_med_healthy, true),
            PictureOption("u181_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u181_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u181_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u181_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u181_s4_p2_m3_1", "明确", "míngquè", "jelas / tegas"),
            MatchPairItem("u181_s4_p2_m3_2", "确定", "quèdìng", "memastikan / pasti"),
            MatchPairItem("u181_s4_p2_m3_3", "说不定", "shuōbudìng", "siapa tahu / barangkali"),
            MatchPairItem("u181_s4_p2_m3_4", "稳定", "wěndìng", "stabil / mantap")
        )
    ),

    Exercise(
        id = "u181_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "siapa tahu / barangkali",
        sentenceWithBlank = "说不定 (________)",
        targetHanzi = "说不定",
        targetPinyin = "shuōbudìng",
        correctAnswer = "shuobuding",
        keyboardKeys = listOf("s", "h", "u", "o", "b", "d", "i", "n", "g", "a", "e", "t"),
        audioToSpeak = "说不定"
    ),

    Exercise(
        id = "u181_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "stabil / mantap",
        sentenceWithBlank = "稳定 (________)",
        targetHanzi = "稳定",
        targetPinyin = "wěndìng",
        correctAnswer = "wending",
        keyboardKeys = listOf("w", "e", "n", "d", "i", "g", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "稳定"
    ),

    Exercise(
        id = "u181_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "带上 雨伞 吧 ， 下午 说不定 会 突然 下雨 。",
        targetPinyin = "Dàishàng yǔsǎn ba , xiàwǔ shuōbudìng huì tūrán xiàyǔ .",
        targetTranslation = "Bawa payung saja ya, sore nanti siapa tahu tiba-tiba turun hujan.",
        correctAnswer = "Bawa payung saja ya, sore nanti siapa tahu tiba-tiba turun hujan.",
        audioToSpeak = "带上雨伞吧，下午说不定会突然下雨。",
        options = listOf(
            "Bawa payung saja ya, sore nanti siapa tahu tiba-tiba turun hujan.",
            "Harga kebutuhan pokok di pasar tetap stabil bulan ini.",
            "Kami membutuhkan jawaban yang jelas sebelum Jumat.",
            "Saya sudah memastikan jadwal penerbangan dengan maskapai."
        )
    ),

    Exercise(
        id = "u181_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 台 新 路由器 的 无线 信号 非常 稳定 。",
        targetPinyin = "Zhè tái xīn lùyóuqì de wúxiàn xìnhào fēicháng wěndìng .",
        targetTranslation = "Sinyal Wi-Fi dari router baru ini sangat stabil.",
        correctAnswer = "Sinyal Wi-Fi dari router baru ini sangat stabil.",
        illustrationRes = 0,
        audioToSpeak = "这台新路由器的无线信号非常稳定。",
        options = listOf(
            "Sinyal Wi-Fi dari router baru ini sangat stabil.",
            "Siapa tahu kita bisa bertemu teman lama di pameran nanti.",
            "Pembagian tugas harus tegas sejak awal proyek.",
            "Apakah kamu sudah memastikan alamat pengirimannya?"
        )
    ),

    Exercise(
        id = "u181_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cobalah cara baru, siapa tahu hasilnya akan lebih baik.",
        targetHanzi = "多 试试 新 方法 ， 说不定 效果 会 更 好 。",
        targetPinyin = "Duō shìshi xīn fāngfǎ , shuōbudìng xiàoguǒ huì gèng hǎo .",
        wordChips = listOf("多:Duō", "试试:shìshi", "新:xīn", "方法:fāngfǎ", "，:,", "说不定:shuōbudìng", "效果:xiàoguǒ", "会:huì", "更:gèng", "好:hǎo", "。:."),
        correctAnswer = "多,试试,新,方法,，,说不定,效果,会,更,好,。",
        illustrationRes = 0,
        audioToSpeak = "多试试新方法，说不定效果会更好。"
    ),

    Exercise(
        id = "u181_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia tampil sangat stabil dalam pertandingan ini.",
        targetHanzi = "他 在 这 场 比赛 中 发挥 得 十分 稳定 。",
        targetPinyin = "Tā zài zhè chǎng bǐsài zhōng fāhuī de shífēn wěndìng .",
        wordChips = listOf("他:Tā", "在:zài", "这:zhè", "场:chǎng", "比赛:bǐsài", "中:zhōng", "发挥:fāhuī", "得:de", "十分:shífēn", "稳定:wěndìng", "。:."),
        correctAnswer = "他,在,这,场,比赛,中,发挥,得,十分,稳定,。",
        audioToSpeak = "他在这场比赛中发挥得十分稳定。"
    ),

    Exercise(
        id = "u181_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menjaga emosi tetap stabil sangat membantu menyelesaikan masalah.",
        targetHanzi = "保持 情绪 稳定 对 解决 问题 很 有 帮助 。",
        targetPinyin = "Bǎochí qíngxù wěndìng duì jiějué wèntí hěn yǒu bāngzhù .",
        wordChips = listOf("保持:Bǎochí", "情绪:qíngxù", "稳定:wěndìng", "对:duì", "解决:jiějué", "问题:wèntí", "很:hěn", "有:yǒu", "帮助:bāngzhù", "。:."),
        correctAnswer = "保持,情绪,稳定,对,解决,问题,很,有,帮助,。",
        audioToSpeak = "保持情绪稳定对解决问题很有帮助。"
    )
)
