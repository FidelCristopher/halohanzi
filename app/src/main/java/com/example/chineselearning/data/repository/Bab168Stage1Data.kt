package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab168Stage1Part1Exercises = listOf(
    Exercise(
        id = "u168_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报警",
        targetPinyin = "bàojǐng",
        targetTranslation = "melapor ke polisi",
        correctAnswer = "melapor ke polisi",
        audioToSpeak = "报警",
        pictureOptions = listOf(
            PictureOption("u168_s1_p1_opt1_1", "melapor ke polisi", "", R.drawable.art_log_question, true),
            PictureOption("u168_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u168_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u168_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u168_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乘务员",
        targetPinyin = "chéngwùyuán",
        targetTranslation = "pramugara / kru",
        correctAnswer = "pramugara / kru",
        audioToSpeak = "乘务员",
        pictureOptions = listOf(
            PictureOption("u168_s1_p1_opt2_1", "pramugara / kru", "", R.drawable.art_tour_flight_ticket, true),
            PictureOption("u168_s1_p1_opt2_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u168_s1_p1_opt2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u168_s1_p1_opt2_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    Exercise(
        id = "u168_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s1_p1_m3_1", "报警", "bàojǐng", "melapor ke polisi"),
            MatchPairItem("u168_s1_p1_m3_2", "乘务员", "chéngwùyuán", "pramugara / kru"),
            MatchPairItem("u168_s1_p1_m3_3", "从前", "cóngqián", "dahulu / sebelumnya"),
            MatchPairItem("u168_s1_p1_m3_4", "催", "cuī", "mendesak / menagih")
        )
    ),

    Exercise(
        id = "u168_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melapor ke polisi",
        sentenceWithBlank = "报警 (________)",
        targetHanzi = "报警",
        targetPinyin = "bàojǐng",
        correctAnswer = "baojing",
        keyboardKeys = listOf("b", "a", "o", "j", "i", "n", "g", "c", "h", "e", "w", "u"),
        audioToSpeak = "报警"
    ),

    Exercise(
        id = "u168_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pramugara / kru",
        sentenceWithBlank = "乘务员 (________)",
        targetHanzi = "乘务员",
        targetPinyin = "chéngwùyuán",
        correctAnswer = "chengwuyuan",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "w", "u", "y", "a", "b", "o", "j"),
        audioToSpeak = "乘务员"
    ),

    Exercise(
        id = "u168_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "发现 钱包 被 偷 后 ， 他 立刻 拨打 电话 报警 。",
        targetPinyin = "Fāxiàn qiánbāo bèi tōu hòu , tā lìkè bōdǎ diànhuà bàojǐng .",
        targetTranslation = "Setelah menyadari dompetnya dicuri, ia segera menelepon untuk melapor ke polisi.",
        correctAnswer = "Setelah menyadari dompetnya dicuri, ia segera menelepon untuk melapor ke polisi.",
        audioToSpeak = "发现钱包被偷后，他立刻拨打电话报警。",
        options = listOf(
            "Setelah menyadari dompetnya dicuri, ia segera menelepon untuk melapor ke polisi.",
            "Petugas kereta membantu penumpang menyimpan koper di rak atas.",
            "Dahulu peraturan lalu lintas di kota ini belum seketat sekarang.",
            "Pihak kantor sudah dua kali mendesak kami mengumpulkan laporan."
        )
    ),

    Exercise(
        id = "u168_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "列车 上 的 乘务员 耐心 地 解答 了 乘客 的 问题 。",
        targetPinyin = "Lièchē shàng de chéngwùyuán nàixīn de jiědá le chéngkè de wèntí .",
        targetTranslation = "Petugas di dalam kereta dengan sabar menjawab pertanyaan penumpang.",
        correctAnswer = "Petugas di dalam kereta dengan sabar menjawab pertanyaan penumpang.",
        illustrationRes = 0,
        audioToSpeak = "列车上的乘务员耐心地解答了乘客的问题。",
        options = listOf(
            "Petugas di dalam kereta dengan sabar menjawab pertanyaan penumpang.",
            "Jika mengalami keadaan darurat di jalan, segera lapor ke polisi.",
            "Dahulu bangunan tua ini digunakan sebagai balai pertemuan warga.",
            "Jangan terus mendesaknya agar ia bisa menyelesaikan tugas dengan teliti."
        )
    ),

    Exercise(
        id = "u168_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika terjadi kecelakaan lalu lintas, harap tetap tenang dan segera lapor polisi.",
        targetHanzi = "遇到 交通 事故 时 ， 请 保持 冷静 并 及时 报警 。",
        targetPinyin = "Yùdào jiāotōng shìgù shí , qǐng bǎochí lěngjìng bìng jíshí bàojǐng .",
        wordChips = listOf("遇到:Yùdào", "交通:jiāotōng", "事故:shìgù", "时:shí", "，:,", "请:qǐng", "保持:bǎochí", "冷静:lěngjìng", "并:bìng", "及时:jíshí", "报警:bàojǐng", "。:."),
        correctAnswer = "遇到,交通,事故,时,，,请,保持,冷静,并,及时,报警,。",
        illustrationRes = 0,
        audioToSpeak = "遇到交通事故时，请保持冷静并及时报警。"
    ),

    Exercise(
        id = "u168_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pramugari mengingatkan semua penumpang agar memasang sabuk pengaman dengan baik.",
        targetHanzi = "乘务员 提醒 所有 乘客 系 好 安全带 。",
        targetPinyin = "Chéngwùyuán tíxǐng suǒyǒu chéngkè jì hǎo ānquándài .",
        wordChips = listOf("乘务员:Chéngwùyuán", "提醒:tíxǐng", "所有:suǒyǒu", "乘客:chéngkè", "系:jì", "好:hǎo", "安全带:ānquándài", "。:."),
        correctAnswer = "乘务员,提醒,所有,乘客,系,好,安全带,。",
        audioToSpeak = "乘务员提醒所有乘客系好安全带。"
    ),

    Exercise(
        id = "u168_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Begitu melihat barang mencurigakan, penjaga keamanan langsung melapor ke polisi.",
        targetHanzi = "保安 发现 可疑 物品 后 第一 时间 报警 了 。",
        targetPinyin = "Bǎo'ān fāxiàn kěyí wùpǐn hòu dìyī shíjiān bàojǐng le .",
        wordChips = listOf("保安:Bǎo'ān", "发现:fāxiàn", "可疑:kěyí", "物品:wùpǐn", "后:hòu", "第一:dìyī", "时间:shíjiān", "报警:bàojǐng", "了:le", "。:."),
        correctAnswer = "保安,发现,可疑,物品,后,第一,时间,报警,了,。",
        audioToSpeak = "保安发现可疑物品后第一时间报警了。"
    )
)

val bab168Stage1Part2Exercises = listOf(
    Exercise(
        id = "u168_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从前",
        targetPinyin = "cóngqián",
        targetTranslation = "dahulu / sebelumnya",
        correctAnswer = "dahulu / sebelumnya",
        audioToSpeak = "从前",
        pictureOptions = listOf(
            PictureOption("u168_s1_p2_opt1_1", "dahulu / sebelumnya", "", R.drawable.art_calendar_clock, true),
            PictureOption("u168_s1_p2_opt1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u168_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u168_s1_p2_opt1_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u168_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "催",
        targetPinyin = "cuī",
        targetTranslation = "mendesak / menagih",
        correctAnswer = "mendesak / menagih",
        audioToSpeak = "催",
        pictureOptions = listOf(
            PictureOption("u168_s1_p2_opt2_1", "mendesak / menagih", "", R.drawable.art_time_clock, true),
            PictureOption("u168_s1_p2_opt2_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u168_s1_p2_opt2_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u168_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u168_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s1_p2_m3_1", "从前", "cóngqián", "dahulu / sebelumnya"),
            MatchPairItem("u168_s1_p2_m3_2", "催", "cuī", "mendesak / menagih"),
            MatchPairItem("u168_s1_p2_m3_3", "报警", "bàojǐng", "melapor ke polisi"),
            MatchPairItem("u168_s1_p2_m3_4", "乘务员", "chéngwùyuán", "pramugara / kru")
        )
    ),

    Exercise(
        id = "u168_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dahulu / sebelumnya",
        sentenceWithBlank = "从前 (________)",
        targetHanzi = "从前",
        targetPinyin = "cóngqián",
        correctAnswer = "congqian",
        keyboardKeys = listOf("c", "o", "n", "g", "q", "i", "a", "u", "b", "j", "h", "e"),
        audioToSpeak = "从前"
    ),

    Exercise(
        id = "u168_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendesak / menagih",
        sentenceWithBlank = "催 (________)",
        targetHanzi = "催",
        targetPinyin = "cuī",
        correctAnswer = "cui",
        keyboardKeys = listOf("c", "u", "i", "o", "n", "g", "q", "a", "b", "j", "h", "e"),
        audioToSpeak = "催"
    ),

    Exercise(
        id = "u168_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从前 这里 是 一 片 荒地 ， 如今 变成 了 公园 。",
        targetPinyin = "Cóngqián zhèlǐ shì yí piàn huāngdì , rújīn biànchéng le gōngyuán .",
        targetTranslation = "Dahulu tempat ini adalah tanah kosong, kini telah berubah menjadi taman.",
        correctAnswer = "Dahulu tempat ini adalah tanah kosong, kini telah berubah menjadi taman.",
        audioToSpeak = "从前这里是一片荒地，如今变成了公园。",
        options = listOf(
            "Dahulu tempat ini adalah tanah kosong, kini telah berubah menjadi taman.",
            "Taman kota ini baru saja diresmikan pada awal musim semi.",
            "Jangan terus mendesak sopir agar ia tetap mengemudi dengan aman.",
            "Kru kereta membagikan air minum kepada para penumpang."
        )
    ),

    Exercise(
        id = "u168_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "别 催 了 ， 我 正在 认真 核对 合同 条款 。",
        targetPinyin = "Bié cuī le , wǒ zhèngzài rènzhēn héduì hétong tiáokuǎn .",
        targetTranslation = "Jangan mendesak lagi, saya sedang memeriksa pasal kontrak dengan teliti.",
        correctAnswer = "Jangan mendesak lagi, saya sedang memeriksa pasal kontrak dengan teliti.",
        illustrationRes = 0,
        audioToSpeak = "别催了，我正在认真核对合同条款。",
        options = listOf(
            "Jangan mendesak lagi, saya sedang memeriksa pasal kontrak dengan teliti.",
            "Dahulu saya sering mendengar kakek bercerita tentang masa mudanya.",
            "Petugas segera membantu penumpang lansia turun dari kereta.",
            "Warga melapor ke polisi setelah mendengar suara mencurigakan."
        )
    ),

    Exercise(
        id = "u168_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dibandingkan dengan dahulu, kesadaran hukum masyarakat sekarang jauh lebih tinggi.",
        targetHanzi = "和 从前 相比 ， 人们 的 法律 意识 提高 了 很多 。",
        targetPinyin = "Hé cóngqián xiāngbǐ , rénmen de fǎlǜ yìshí tígāo le hěnduō .",
        wordChips = listOf("和:Hé", "从前:cóngqián", "相比:xiāngbǐ", "，:,", "人们:rénmen", "的:de", "法律:fǎlǜ", "意识:yìshí", "提高:tígāo", "了:le", "很多:hěnduō", "。:."),
        correctAnswer = "和,从前,相比,，,人们,的,法律,意识,提高,了,很多,。",
        illustrationRes = 0,
        audioToSpeak = "和从前相比，人们的法律意识提高了很多。"
    ),

    Exercise(
        id = "u168_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Klien sudah menelepon beberapa kali untuk mendesak pengiriman dokumen.",
        targetHanzi = "客户 已经 打 了 好 几 次 电话 催 文件 了 。",
        targetPinyin = "Kèhù yǐjīng dǎ le hǎo jǐ cì diànhuà cuī wénjiàn le .",
        wordChips = listOf("客户:Kèhù", "已经:yǐjīng", "打:dǎ", "了:le", "好:hǎo", "几:jǐ", "次:cì", "电话:diànhuà", "催:cuī", "文件:wénjiàn", "了:le", "。:."),
        correctAnswer = "客户,已经,打,了,好,几,次,电话,催,文件,了,。",
        audioToSpeak = "客户已经打了好几次电话催文件了。"
    ),

    Exercise(
        id = "u168_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktunya hampir habis, cepat ingatkan dan desak mereka agar segera berangkat.",
        targetHanzi = "时间 快 到 了 ， 快 去 催 他们 出发 吧 。",
        targetPinyin = "Shíjiān kuài dào le , kuài qù cuī tāmen chūfā ba .",
        wordChips = listOf("时间:Shíjiān", "快:kuài", "到:dào", "了:le", "，:,", "快:kuài", "去:qù", "催:cuī", "他们:tāmen", "出发:chūfā", "吧:ba", "。:."),
        correctAnswer = "时间,快,到,了,，,快,去,催,他们,出发,吧,。",
        audioToSpeak = "时间快到了，快去催他们出发吧。"
    )
)
