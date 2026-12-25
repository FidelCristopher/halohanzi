package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 125 (New HSK 5) — Stage 5: 维修, 无关, 拥有, 邮寄
val bab125Stage5Part1Exercises = listOf(
    Exercise(
        id = "u125_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "维修",
        targetPinyin = "wéixiū",
        targetTranslation = "memperbaiki / perawatan",
        correctAnswer = "memperbaiki / perawatan",
        audioToSpeak = "维修",
        pictureOptions = listOf(
            PictureOption("u125_s5_p1_q1_o_1", "memperbaiki / perawatan", "", R.drawable.art_work_office, true),
            PictureOption("u125_s5_p1_q1_o_2", "makan siang", "", R.drawable.art_action_eat, false),
            PictureOption("u125_s5_p1_q1_o_3", "minum air", "", R.drawable.art_action_drink, false),
            PictureOption("u125_s5_p1_q1_o_4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),

    Exercise(
        id = "u125_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "无关",
        targetPinyin = "wúguān",
        targetTranslation = "tidak berkaitan",
        correctAnswer = "tidak berkaitan",
        audioToSpeak = "无关",
        pictureOptions = listOf(
            PictureOption("u125_s5_p1_q2_o_1", "tidak berkaitan", "", R.drawable.art_log_question, true),
            PictureOption("u125_s5_p1_q2_o_2", "dua teman", "", R.drawable.art_two_friends, false),
            PictureOption("u125_s5_p1_q2_o_3", "pasangan", "", R.drawable.art_rel_couple, false),
            PictureOption("u125_s5_p1_q2_o_4", "tetangga", "", R.drawable.art_rel_neighbor, false)
        )
    ),

    Exercise(
        id = "u125_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s5_p1_q3_1", "维修", "wéixiū", "memperbaiki / perawatan"),
            MatchPairItem("u125_s5_p1_q3_2", "无关", "wúguān", "tidak berkaitan"),
            MatchPairItem("u125_s5_p1_q3_3", "家电", "jiādiàn", "elektronik rumah"),
            MatchPairItem("u125_s5_p1_q3_4", "客观", "kèguān", "objektif")
        )
    ),

    Exercise(
        id = "u125_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperbaiki / perawatan",
        sentenceWithBlank = "维修 (________)",
        targetHanzi = "维修",
        targetPinyin = "wéixiū",
        correctAnswer = "weixiu",
        keyboardKeys = listOf("w", "e", "i", "x", "u", "a", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "维修"
    ),

    Exercise(
        id = "u125_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak berkaitan",
        sentenceWithBlank = "无关 (________)",
        targetHanzi = "无关",
        targetPinyin = "wúguān",
        correctAnswer = "wuguan",
        keyboardKeys = listOf("w", "u", "g", "a", "n", "e", "i", "o", "b", "d", "h", "j"),
        audioToSpeak = "无关"
    ),

    Exercise(
        id = "u125_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "空调 不 制冷 了 我 预约 了 售后 师傅 上门 维修",
        targetPinyin = "Kōngtiáo bù zhìlěng le wǒ yùyuē le shòuhòu shīfu shàngmén wéixiū",
        targetTranslation = "Pendingin udara tidak dingin lagi, saya sudah memesan teknisi layanan purnajual datang memperbaiki.",
        options = listOf(
            "Pendingin udara tidak dingin lagi, saya sudah memesan teknisi layanan purnajual datang memperbaiki.",
            "Kereta pagi sudah hampir berangkat, kami segera berlari menuju peron empat.",
            "Persediaan beras di dapur sudah habis, saya mampir ke minimarket membeli sekantong.",
            "Hujan sore sudah mulai reda, warga kembali berjalan santai di taman lingkungan."
        ),
        correctAnswer = "Pendingin udara tidak dingin lagi, saya sudah memesan teknisi layanan purnajual datang memperbaiki.",
        audioToSpeak = "空调不制冷了我预约了售后师傅上门维修。"
    ),

    Exercise(
        id = "u125_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "幸福 感 往往 和 心态 有关 而 与 物质 多少 无关",
        targetPinyin = "Xìngfú gǎn wǎngwǎng hé xīntài yǒuguān ér yǔ wùzhì duōshao wúguān",
        targetTranslation = "Rasa bahagia sering kali berkaitan dengan pola pikir dan tidak berkaitan dengan banyaknya materi.",
        options = listOf(
            "Rasa bahagia sering kali berkaitan dengan pola pikir dan tidak berkaitan dengan banyaknya materi.",
            "Kualitas hasil masakan sangat bergantung pada kesegaran bahan dan ketepatan bumbu.",
            "Kemajuan belajar bahasa sangat dipengaruhi konsistensi latihan setiap hari.",
            "Kelancaran acara besar sangat didukung kerja sama erat seluruh panitia."
        ),
        correctAnswer = "Rasa bahagia sering kali berkaitan dengan pola pikir dan tidak berkaitan dengan banyaknya materi.",
        audioToSpeak = "幸福感往往和心态有关而与物质多少无关。"
    ),

    Exercise(
        id = "u125_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 起 意外 与 他 完全 无关 请 大家 不要 误会",
        targetPinyin = "Zhè qǐ yìwài yǔ tā wánquán wúguān qǐng dàjiā búyào wùhuì",
        targetTranslation = "Kejadian tak terduga ini sama sekali tidak berkaitan dengannya, harap semua jangan salah paham.",
        sentenceWithBlank = "Kejadian tak terduga ini sama sekali ________ dengannya, harap semua jangan salah paham.",
        options = listOf("tidak berkaitan", "sangat besar", "sangat aman", "sudah terkunci"),
        correctAnswer = "tidak berkaitan",
        audioToSpeak = "这起意外与他完全无关请大家不要误会。"
    ),

    Exercise(
        id = "u125_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Teknisi itu memperbaiki mesin cuci yang rusak dengan sangat cepat.",
        targetHanzi = "师傅 很快 维修 好 了 洗衣机",
        targetPinyin = "Shīfu hěnkuài wéixiū hǎo le xǐyījī",
        wordChips = listOf("师傅:Shīfu", "很快:hěnkuài", "维修:wéixiū", "好:hǎo", "了:le", "洗衣机:xǐyījī"),
        correctAnswer = "师傅,很快,维修,好,了,洗衣机",
        illustrationRes = 0,
        audioToSpeak = "师傅很快维修好了洗衣机。"
    ),

    Exercise(
        id = "u125_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan mencampurkan urusan pribadi yang tidak berkaitan ke dalam pekerjaan.",
        targetHanzi = "这 件 事 与 工作 完全 无关",
        targetPinyin = "Zhè jiàn shì yǔ gōngzuò wánquán wúguān",
        wordChips = listOf("这:Zhè", "件:jiàn", "事:shì", "与:yǔ", "工作:gōngzuò", "完全:wánquán", "无关:wúguān"),
        correctAnswer = "这,件,事,与,工作,完全,无关",
        audioToSpeak = "这件事与工作完全无关。"
    )
)

val bab125Stage5Part2Exercises = listOf(
    Exercise(
        id = "u125_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拥有",
        targetPinyin = "yōngyǒu",
        targetTranslation = "memiliki",
        correctAnswer = "memiliki",
        audioToSpeak = "拥有",
        pictureOptions = listOf(
            PictureOption("u125_s5_p2_q1_o_1", "memiliki", "", R.drawable.art_med_healthy, true),
            PictureOption("u125_s5_p2_q1_o_2", "sakit", "", R.drawable.art_med_bed_rest, false),
            PictureOption("u125_s5_p2_q1_o_3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u125_s5_p2_q1_o_4", "cuaca dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u125_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "邮寄",
        targetPinyin = "yóujì",
        targetTranslation = "mengirim lewat pos",
        correctAnswer = "mengirim lewat pos",
        audioToSpeak = "邮寄",
        pictureOptions = listOf(
            PictureOption("u125_s5_p2_q2_o_1", "mengirim lewat pos", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u125_s5_p2_q2_o_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u125_s5_p2_q2_o_3", "koper", "", R.drawable.art_tour_travel, false),
            PictureOption("u125_s5_p2_q2_o_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u125_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u125_s5_p2_q3_1", "拥有", "yōngyǒu", "memiliki"),
            MatchPairItem("u125_s5_p2_q3_2", "邮寄", "yóujì", "mengirim lewat pos"),
            MatchPairItem("u125_s5_p2_q3_3", "健康", "jiànkāng", "kesehatan"),
            MatchPairItem("u125_s5_p2_q3_4", "文件", "wénjiàn", "dokumen")
        )
    ),

    Exercise(
        id = "u125_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memiliki",
        sentenceWithBlank = "拥有 (________)",
        targetHanzi = "拥有",
        targetPinyin = "yōngyǒu",
        correctAnswer = "yongyou",
        keyboardKeys = listOf("y", "o", "n", "g", "u", "a", "e", "i", "b", "d", "h", "j"),
        audioToSpeak = "拥有"
    ),

    Exercise(
        id = "u125_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengirim lewat pos",
        sentenceWithBlank = "邮寄 (________)",
        targetHanzi = "邮寄",
        targetPinyin = "yóujì",
        correctAnswer = "youji",
        keyboardKeys = listOf("y", "o", "u", "j", "i", "a", "e", "b", "d", "g", "h", "l"),
        audioToSpeak = "邮寄"
    ),

    Exercise(
        id = "u125_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "拥有 一 个 温暖 和睦 的 家庭 是 最大 的 幸福",
        targetPinyin = "Yōngyǒu yí gè wēnnuǎn hémù de jiātíng shì zuìdà de xìngfú",
        targetTranslation = "Memiliki keluarga yang hangat dan harmonis adalah kebahagiaan terbesar.",
        options = listOf(
            "Memiliki keluarga yang hangat dan harmonis adalah kebahagiaan terbesar.",
            "Menjaga kebersihan lingkungan sekitar adalah tanggung jawab seluruh warga.",
            "Menyusun rencana kerja sejak pagi adalah kebiasaan orang yang disiplin.",
            "Berolahraga ringan tiga kali sepekan adalah cara efektif menjaga stamina."
        ),
        correctAnswer = "Memiliki keluarga yang hangat dan harmonis adalah kebahagiaan terbesar.",
        audioToSpeak = "拥有一个温暖和睦的家庭是最大的幸福。"
    ),

    Exercise(
        id = "u125_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 签好 字 的 合同 原件 通过 快递 邮寄 给 我们",
        targetPinyin = "Qǐng bǎ qiānhǎo zì de hétong yuánjiàn tōngguò kuàidì yóujì gěi wǒmen",
        targetTranslation = "Harap kirimkan dokumen asli kontrak yang sudah ditandatangani lewat pos ekspres kepada kami.",
        options = listOf(
            "Harap kirimkan dokumen asli kontrak yang sudah ditandatangani lewat pos ekspres kepada kami.",
            "Harap simpan salinan kartu garansi ini di tempat aman untuk keperluan perawatan.",
            "Harap konfirmasi jadwal kedatangan teknisi sebelum hari Jumat siang.",
            "Harap periksa kelengkapan isi paket sebelum menandatangani tanda terima."
        ),
        correctAnswer = "Harap kirimkan dokumen asli kontrak yang sudah ditandatangani lewat pos ekspres kepada kami.",
        audioToSpeak = "请把签好字的合同原件通过快递邮寄给我们。"
    ),

    Exercise(
        id = "u125_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她 不仅 拥有 扎实 专业 知识 还 非常 乐于助人",
        targetPinyin = "Tā bùjǐn yōngyǒu zhāshí zhuānyè zhīshi hái fēicháng lèyúzhùrén",
        targetTranslation = "Ia tidak hanya memiliki pengetahuan profesional yang kokoh, tetapi juga sangat suka menolong.",
        sentenceWithBlank = "Ia tidak hanya ________ pengetahuan profesional yang kokoh, tetapi juga sangat suka menolong.",
        options = listOf("memiliki", "mengunci", "mengisi", "membocor"),
        correctAnswer = "memiliki",
        audioToSpeak = "她不仅拥有扎实专业知识还非常乐于助人。"
    ),

    Exercise(
        id = "u125_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya baru saja mengirim kartu pos bergambar pemandangan ke teman di luar negeri.",
        targetHanzi = "我 给 朋友 邮寄 了 一 张 明信片",
        targetPinyin = "Wǒ gěi péngyou yóujì le yì zhāng míngxìnpiàn",
        wordChips = listOf("我:Wǒ", "给:gěi", "朋友:péngyou", "邮寄:yóujì", "了:le", "一:yì", "张:zhāng", "明信片:míngxìnpiàn"),
        correctAnswer = "我,给,朋友,邮寄,了,一,张,明信片",
        illustrationRes = 0,
        audioToSpeak = "我给朋友邮寄了一张明信片。"
    ),

    Exercise(
        id = "u125_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setiap orang berhak memiliki lingkungan tempat tinggal yang aman dan nyaman.",
        targetHanzi = "每个 人 都 希望 拥有 幸福 生活",
        targetPinyin = "Měigè rén dōu xīwàng yōngyǒu xìngfú shēnghuó",
        wordChips = listOf("每个:Měigè", "人:rén", "都:dōu", "希望:xīwàng", "拥有:yōngyǒu", "幸福:xìngfú", "生活:shēnghuó"),
        correctAnswer = "每个,人,都,希望,拥有,幸福,生活",
        audioToSpeak = "每个人都希望拥有幸福生活。"
    )
)
