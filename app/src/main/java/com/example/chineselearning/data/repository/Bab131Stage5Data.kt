package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 131 (New HSK 5) — Stage 5: 在乎, 抓紧, 状况, 状态
val bab131Stage5Part1Exercises = listOf(
    Exercise(
        id = "u131_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "在乎",
        targetPinyin = "zàihu",
        targetTranslation = "peduli / memedulikan",
        correctAnswer = "peduli / memedulikan",
        audioToSpeak = "在乎",
        pictureOptions = listOf(
            PictureOption("u131_s5_p1_q1_o_1", "peduli / memedulikan", "", R.drawable.art_rel_couple, true),
            PictureOption("u131_s5_p1_q1_o_2", "kamar mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u131_s5_p1_q1_o_3", "stasiun", "", R.drawable.art_trans_train_station, false),
            PictureOption("u131_s5_p1_q1_o_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),

    Exercise(
        id = "u131_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抓紧",
        targetPinyin = "zhuājǐn",
        targetTranslation = "memegang erat / memanfaatkan",
        correctAnswer = "memegang erat / memanfaatkan",
        audioToSpeak = "抓紧",
        pictureOptions = listOf(
            PictureOption("u131_s5_p1_q2_o_1", "memegang erat / memanfaatkan", "", R.drawable.art_calendar_clock, true),
            PictureOption("u131_s5_p1_q2_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u131_s5_p1_q2_o_3", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u131_s5_p1_q2_o_4", "minum", "", R.drawable.art_action_drink, false)
        )
    ),

    Exercise(
        id = "u131_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s5_p1_q3_1", "在乎", "zàihu", "peduli / memedulikan"),
            MatchPairItem("u131_s5_p1_q3_2", "抓紧", "zhuājǐn", "memegang erat / segera"),
            MatchPairItem("u131_s5_p1_q3_3", "感受", "gǎnshòu", "perasaan"),
            MatchPairItem("u131_s5_p1_q3_4", "时间", "shíjiān", "waktu")
        )
    ),

    Exercise(
        id = "u131_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peduli / memedulikan",
        sentenceWithBlank = "在乎 (________)",
        targetHanzi = "在乎",
        targetPinyin = "zàihu",
        correctAnswer = "zaihu",
        keyboardKeys = listOf("z", "a", "i", "h", "u", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "在乎"
    ),

    Exercise(
        id = "u131_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memegang erat / memanfaatkan",
        sentenceWithBlank = "抓紧 (________)",
        targetHanzi = "抓紧",
        targetPinyin = "zhuājǐn",
        correctAnswer = "zhuajin",
        keyboardKeys = listOf("z", "h", "u", "a", "j", "i", "n", "e", "o", "b", "d", "g"),
        audioToSpeak = "抓紧"
    ),

    Exercise(
        id = "u131_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不必 过于 在乎 别人 的 评价 专注 做好 自己 就 好",
        targetPinyin = "Búbì guòyú zàihu biérén de píngjià zhuānzhù zuòhǎo zìjǐ jiù hǎo",
        targetTranslation = "Tidak perlu terlalu memedulikan penilaian orang lain, cukup fokus melakukan yang terbaik.",
        options = listOf(
            "Tidak perlu terlalu memedulikan penilaian orang lain, cukup fokus melakukan yang terbaik.",
            "Tidak perlu terburu-buru keluar rumah, kereta kita baru berangkat satu jam lagi.",
            "Tidak perlu membawa banyak barang, penginapan sudah menyediakan semua perlengkapan.",
            "Tidak perlu merasa cemas, hasil pemeriksaan dokter menunjukkan kondisimu sehat."
        ),
        correctAnswer = "Tidak perlu terlalu memedulikan penilaian orang lain, cukup fokus melakukan yang terbaik.",
        audioToSpeak = "不必过于在乎别人的评价专注做好自己就好。"
    ),

    Exercise(
        id = "u131_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "距离 考试 只 剩 两 周 了 我们 要 抓紧 时间 复习",
        targetPinyin = "Jùlí kǎoshì zhǐ shèng liǎng zhōu le wǒmen yào zhuājǐn shíjiān fùxí",
        targetTranslation = "Menjelang ujian tinggal dua minggu lagi, kita harus memanfaatkan waktu sebaik-baiknya untuk mengulang.",
        options = listOf(
            "Menjelang ujian tinggal dua minggu lagi, kita harus memanfaatkan waktu sebaik-baiknya untuk mengulang.",
            "Menjelang liburan akhir tahun, banyak keluarga mulai memesan tiket kereta pulang kampung.",
            "Menjelang musim hujan, warga membersihkan saluran air agar lingkungan tetap aman.",
            "Menjelang pembukaan acara, panitia memeriksa seluruh pengeras suara di panggung."
        ),
        correctAnswer = "Menjelang ujian tinggal dua minggu lagi, kita harus memanfaatkan waktu sebaik-baiknya untuk mengulang.",
        audioToSpeak = "距离考试只剩两周了我们要抓紧时间复习。"
    ),

    Exercise(
        id = "u131_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "真正 关心 你 的 人 会 非常 在乎 你 的 身心 健康",
        targetPinyin = "Zhēnzhèng guānxīn nǐ de rén huì fēicháng zàihu nǐ de shēnxīn jiànkāng",
        targetTranslation = "Orang yang sungguh menyayangimu akan sangat peduli pada kesehatan jiwa ragamu.",
        sentenceWithBlank = "Orang yang sungguh menyayangimu akan sangat ________ pada kesehatan jiwa ragamu.",
        options = listOf("peduli", "tenang", "sengit", "ketat"),
        correctAnswer = "peduli",
        audioToSpeak = "真正关心你的人会非常在乎你的身心健康。"
    ),

    Exercise(
        id = "u131_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Manfaatkan waktu istirahat siang untuk memejamkan mata sebentar.",
        targetHanzi = "午休 时 抓紧 时间 休息 一会",
        targetPinyin = "Wǔxiū shí zhuājǐn shíjiān xiūxi yíhuì",
        wordChips = listOf("午休:Wǔxiū", "时:shí", "抓紧:zhuājǐn", "时间:shíjiān", "休息:xiūxi", "一会:yíhuì"),
        correctAnswer = "午休,时,抓紧,时间,休息,一会",
        illustrationRes = 0,
        audioToSpeak = "午休时抓紧时间休息一会。"
    ),

    Exercise(
        id = "u131_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia tidak terlalu memedulikan pujian, yang penting pekerjaannya bermanfaat.",
        targetHanzi = "她 很 在乎 家人 的 感受",
        targetPinyin = "Tā hěn zàihu jiārén de gǎnshòu",
        wordChips = listOf("她:Tā", "很:hěn", "在乎:zàihu", "家人:jiārén", "的:de", "感受:gǎnshòu"),
        correctAnswer = "她,很,在乎,家人,的,感受",
        audioToSpeak = "她很在乎家人的感受。"
    )
)

val bab131Stage5Part2Exercises = listOf(
    Exercise(
        id = "u131_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "状况",
        targetPinyin = "zhuàngkuàng",
        targetTranslation = "kondisi / situasi",
        correctAnswer = "kondisi / situasi",
        audioToSpeak = "状况",
        pictureOptions = listOf(
            PictureOption("u131_s5_p2_q1_o_1", "kondisi / situasi", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u131_s5_p2_q1_o_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u131_s5_p2_q1_o_3", "baju", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u131_s5_p2_q1_o_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u131_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "状态",
        targetPinyin = "zhuàngtài",
        targetTranslation = "keadaan / performa",
        correctAnswer = "keadaan / performa",
        audioToSpeak = "状态",
        pictureOptions = listOf(
            PictureOption("u131_s5_p2_q2_o_1", "keadaan / performa", "", R.drawable.art_med_healthy, true),
            PictureOption("u131_s5_p2_q2_o_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u131_s5_p2_q2_o_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u131_s5_p2_q2_o_4", "murid", "", R.drawable.art_person_murid, false)
        )
    ),

    Exercise(
        id = "u131_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u131_s5_p2_q3_1", "状况", "zhuàngkuàng", "kondisi / situasi"),
            MatchPairItem("u131_s5_p2_q3_2", "状态", "zhuàngtài", "keadaan / performa"),
            MatchPairItem("u131_s5_p2_q3_3", "良好", "liánghǎo", "baik / prima"),
            MatchPairItem("u131_s5_p2_q3_4", "调整", "tiáozhěng", "menyesuaikan")
        )
    ),

    Exercise(
        id = "u131_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kondisi / situasi",
        sentenceWithBlank = "状况 (________)",
        targetHanzi = "状况",
        targetPinyin = "zhuàngkuàng",
        correctAnswer = "zhuangkuang",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "g", "k", "e", "i", "o", "b", "d"),
        audioToSpeak = "状况"
    ),

    Exercise(
        id = "u131_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keadaan / performa",
        sentenceWithBlank = "状态 (________)",
        targetHanzi = "状态",
        targetPinyin = "zhuàngtài",
        correctAnswer = "zhuangtai",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "g", "t", "i", "e", "o", "b", "d"),
        audioToSpeak = "状态"
    ),

    Exercise(
        id = "u131_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医生 评估 了 老人 的 身体 状况 认为 恢复 非常 理想",
        targetPinyin = "Yīshēng pínggū le lǎorén de shēntǐ zhuàngkuàng rènwéi huīfù fēicháng lǐxiǎng",
        targetTranslation = "Dokter mengevaluasi kondisi fisik lansia itu dan menilai pemulihannya sangat ideal.",
        options = listOf(
            "Dokter mengevaluasi kondisi fisik lansia itu dan menilai pemulihannya sangat ideal.",
            "Pelatih mencatat waktu lari setiap atlet dan memberi pujian atas kemajuan mereka.",
            "Guru memeriksa tugas karangan siswa dan menuliskan saran perbaikan yang jelas.",
            "Arsitek meninjau tahap akhir renovasi rumah dan memastikan kualitasnya rapi."
        ),
        correctAnswer = "Dokter mengevaluasi kondisi fisik lansia itu dan menilai pemulihannya sangat ideal.",
        audioToSpeak = "医生评估了老人的身体状况认为恢复非常理想。"
    ),

    Exercise(
        id = "u131_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 充分 休息 她 以 最佳 状态 迎接 今天 的 面试",
        targetPinyin = "Jīngguò chōngfèn xiūxi tā yǐ zuìjiā zhuàngtài yíngjiē jīntiān de miànshì",
        targetTranslation = "Setelah istirahat cukup, ia menyambut wawancara hari ini dalam performa terbaik.",
        options = listOf(
            "Setelah istirahat cukup, ia menyambut wawancara hari ini dalam performa terbaik.",
            "Setelah menempuh perjalanan panjang, rombongan langsung beristirahat di hotel.",
            "Setelah hujan sore berhenti, udara di sekitar kampus terasa makin sejuk.",
            "Setelah menyantap sarapan hangat, anak-anak berangkat menuju sekolah bersama."
        ),
        correctAnswer = "Setelah istirahat cukup, ia menyambut wawancara hari ini dalam performa terbaik.",
        audioToSpeak = "经过充分休息她以最佳状态迎接今天的面试。"
    ),

    Exercise(
        id = "u131_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "感到 疲惫 时 及时 调整 状态 才能 走 得 更 稳 更 远",
        targetPinyin = "Gǎndào píbèi shí jíshí tiáozhěng zhuàngtài cáinéng zǒu de gèng wěn gèng yuǎn",
        targetTranslation = "Saat merasa lelah, segera menata ulang kondisi diri barulah kita bisa melangkah lebih mantap.",
        sentenceWithBlank = "Saat merasa lelah, segera menata ulang ________ diri barulah kita bisa melangkah lebih mantap.",
        options = listOf("kondisi", "angpao", "loker", "pintu"),
        correctAnswer = "kondisi",
        audioToSpeak = "感到疲惫时及时调整状态才能走得更稳更远。"
    ),

    Exercise(
        id = "u131_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum berangkat jauh, periksa dulu kondisi jalan dan cuaca terkini.",
        targetHanzi = "出发 前 请 了解 道路 状况",
        targetPinyin = "Chūfā qián qǐng liǎojiě dàolù zhuàngkuàng",
        wordChips = listOf("出发:Chūfā", "前:qián", "请:qǐng", "了解:liǎojiě", "道路:dàolù", "状况:zhuàngkuàng"),
        correctAnswer = "出发,前,请,了解,道路,状况",
        illustrationRes = 0,
        audioToSpeak = "出发前请了解道路状况。"
    ),

    Exercise(
        id = "u131_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hari ini suasana hati dan performa belajarnya sedang sangat baik.",
        targetHanzi = "她 今天 的 学习 状态 非常 好",
        targetPinyin = "Tā jīntiān de xuéxí zhuàngtài fēicháng hǎo",
        wordChips = listOf("她:Tā", "今天:jīntiān", "的:de", "学习:xuéxí", "状态:zhuàngtài", "非常:fēicháng", "好:hǎo"),
        correctAnswer = "她,今天,的,学习,状态,非常,好",
        audioToSpeak = "她今天的学习状态非常好。"
    )
)
