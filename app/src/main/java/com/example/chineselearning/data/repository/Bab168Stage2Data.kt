package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab168Stage2Part1Exercises = listOf(
    Exercise(
        id = "u168_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "罚",
        targetPinyin = "fá",
        targetTranslation = "menghukum / mendenda",
        correctAnswer = "menghukum / mendenda",
        audioToSpeak = "罚",
        pictureOptions = listOf(
            PictureOption("u168_s2_p1_opt1_1", "menghukum / mendenda", "", R.drawable.art_mod_wrong, true),
            PictureOption("u168_s2_p1_opt1_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u168_s2_p1_opt1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u168_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u168_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法院",
        targetPinyin = "fǎyuàn",
        targetTranslation = "pengadilan",
        correctAnswer = "pengadilan",
        audioToSpeak = "法院",
        pictureOptions = listOf(
            PictureOption("u168_s2_p1_opt2_1", "pengadilan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u168_s2_p1_opt2_2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u168_s2_p1_opt2_3", "restoran", "", R.drawable.art_food_restaurant, false),
            PictureOption("u168_s2_p1_opt2_4", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),

    Exercise(
        id = "u168_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s2_p1_m3_1", "罚", "fá", "menghukum / mendenda"),
            MatchPairItem("u168_s2_p1_m3_2", "法院", "fǎyuàn", "pengadilan"),
            MatchPairItem("u168_s2_p1_m3_3", "反正", "fǎnzhèng", "bagaimanapun juga"),
            MatchPairItem("u168_s2_p1_m3_4", "仿佛", "fǎngfú", "seolah-olah")
        )
    ),

    Exercise(
        id = "u168_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghukum / mendenda",
        sentenceWithBlank = "罚 (________)",
        targetHanzi = "罚",
        targetPinyin = "fá",
        correctAnswer = "fa",
        keyboardKeys = listOf("f", "a", "y", "u", "n", "z", "h", "e", "g", "o", "c", "i"),
        audioToSpeak = "罚"
    ),

    Exercise(
        id = "u168_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengadilan",
        sentenceWithBlank = "法院 (________)",
        targetHanzi = "法院",
        targetPinyin = "fǎyuàn",
        correctAnswer = "fayuan",
        keyboardKeys = listOf("f", "a", "y", "u", "n", "z", "h", "e", "g", "o", "c", "i"),
        audioToSpeak = "法院"
    ),

    Exercise(
        id = "u168_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "因为 违规 停车 ， 他 被 交警 罚 了 两百 元 。",
        targetPinyin = "Yīnwèi wéiguī tíngchē , tā bèi jiāojǐng fá le liǎngbǎi yuán .",
        targetTranslation = "Karena parkir sembarangan, ia didenda dua ratus yuan oleh polisi lalu lintas.",
        correctAnswer = "Karena parkir sembarangan, ia didenda dua ratus yuan oleh polisi lalu lintas.",
        audioToSpeak = "因为违规停车，他被交警罚了两百元。",
        options = listOf(
            "Karena parkir sembarangan, ia didenda dua ratus yuan oleh polisi lalu lintas.",
            "Pengadilan telah menjatuhkan putusan yang adil atas kasus ini.",
            "Bagaimanapun juga, kita harus menaati peraturan yang berlaku.",
            "Suasana sidang hari itu terasa seolah-olah sangat tegang."
        )
    ),

    Exercise(
        id = "u168_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "法院 根据 充分 的 证据 做出 了 公正 判决 。",
        targetPinyin = "Fǎyuàn gēnjù chōngfèn de zhèngjù zuòchū le gōngzhèng pànjué .",
        targetTranslation = "Pengadilan menjatuhkan putusan yang adil berdasarkan bukti yang cukup.",
        correctAnswer = "Pengadilan menjatuhkan putusan yang adil berdasarkan bukti yang cukup.",
        illustrationRes = 0,
        audioToSpeak = "法院根据充分的证据做出了公正判决。",
        options = listOf(
            "Pengadilan menjatuhkan putusan yang adil berdasarkan bukti yang cukup.",
            "Pelanggar aturan lalu lintas akan didenda sesuai ketentuan.",
            "Bagaimanapun juga, kami tetap akan menghadiri rapat besok.",
            "Kejadian itu masih terasa seolah-olah baru terjadi kemarin."
        )
    ),

    Exercise(
        id = "u168_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menerobos lampu merah tidak hanya berbahaya, tetapi juga akan didenda.",
        targetHanzi = "闯 红灯 不仅 危险 ， 而且 会 被 罚 钱 。",
        targetPinyin = "Chuǎng hóngdēng bùjǐn wēixiǎn , érqiě huì bèi fá qián .",
        wordChips = listOf("闯:Chuǎng", "红灯:hóngdēng", "不仅:bùjǐn", "危险:wēixiǎn", "，:,", "而且:érqiě", "会:huì", "被:bèi", "罚:fá", "钱:qián", "。:."),
        correctAnswer = "闯,红灯,不仅,危险,，,而且,会,被,罚,钱,。",
        illustrationRes = 0,
        audioToSpeak = "闯红灯不仅危险，而且会被罚钱。"
    ),

    Exercise(
        id = "u168_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedua belah pihak akhirnya sepakat membawa sengketa kontrak ke pengadilan.",
        targetHanzi = "双方 最终 决定 将 合同 纠纷 提交 法院 。",
        targetPinyin = "Shuāngfāng zuìzhōng juédìng jiāng hétong jiūfēn tíjiāo fǎyuàn .",
        wordChips = listOf("双方:Shuāngfāng", "最终:zuìzhōng", "决定:juédìng", "将:jiāng", "合同:hétong", "纠纷:jiūfēn", "提交:tíjiāo", "法院:fǎyuàn", "。:."),
        correctAnswer = "双方,最终,决定,将,合同,纠纷,提交,法院,。",
        audioToSpeak = "双方最终决定将合同纠纷提交法院。"
    ),

    Exercise(
        id = "u168_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hakim mendengarkan keterangan para saksi dengan saksama di ruang pengadilan.",
        targetHanzi = "法官 在 法院 里 认真 听取 了 证人 证言 。",
        targetPinyin = "Fǎguān zài fǎyuàn lǐ rènzhēn tīngqǔ le zhèngrén zhèngyán .",
        wordChips = listOf("法官:Fǎguān", "在:zài", "法院:fǎyuàn", "里:lǐ", "认真:rènzhēn", "听取:tīngqǔ", "了:le", "证人:zhèngrén", "证言:zhèngyán", "。:."),
        correctAnswer = "法官,在,法院,里,认真,听取,了,证人,证言,。",
        audioToSpeak = "法官在法院里认真听取了证人证言。"
    )
)

val bab168Stage2Part2Exercises = listOf(
    Exercise(
        id = "u168_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "反正",
        targetPinyin = "fǎnzhèng",
        targetTranslation = "bagaimanapun juga",
        correctAnswer = "bagaimanapun juga",
        audioToSpeak = "反正",
        pictureOptions = listOf(
            PictureOption("u168_s2_p2_opt1_1", "bagaimanapun juga", "", R.drawable.art_work_clipboard, true),
            PictureOption("u168_s2_p2_opt1_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u168_s2_p2_opt1_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u168_s2_p2_opt1_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u168_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仿佛",
        targetPinyin = "fǎngfú",
        targetTranslation = "seolah-olah",
        correctAnswer = "seolah-olah",
        audioToSpeak = "仿佛",
        pictureOptions = listOf(
            PictureOption("u168_s2_p2_opt2_1", "seolah-olah", "", R.drawable.art_log_question, true),
            PictureOption("u168_s2_p2_opt2_2", "kantor", "", R.drawable.art_work_office, false),
            PictureOption("u168_s2_p2_opt2_3", "kereta api", "", R.drawable.art_trans_train, false),
            PictureOption("u168_s2_p2_opt2_4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u168_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u168_s2_p2_m3_1", "反正", "fǎnzhèng", "bagaimanapun juga"),
            MatchPairItem("u168_s2_p2_m3_2", "仿佛", "fǎngfú", "seolah-olah"),
            MatchPairItem("u168_s2_p2_m3_3", "罚", "fá", "menghukum / mendenda"),
            MatchPairItem("u168_s2_p2_m3_4", "法院", "fǎyuàn", "pengadilan")
        )
    ),

    Exercise(
        id = "u168_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagaimanapun juga",
        sentenceWithBlank = "反正 (________)",
        targetHanzi = "反正",
        targetPinyin = "fǎnzhèng",
        correctAnswer = "fanzheng",
        keyboardKeys = listOf("f", "a", "n", "z", "h", "e", "g", "u", "y", "i", "o", "c"),
        audioToSpeak = "反正"
    ),

    Exercise(
        id = "u168_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seolah-olah",
        sentenceWithBlank = "仿佛 (________)",
        targetHanzi = "仿佛",
        targetPinyin = "fǎngfú",
        correctAnswer = "fangfu",
        keyboardKeys = listOf("f", "a", "n", "g", "u", "z", "h", "e", "y", "i", "o", "c"),
        audioToSpeak = "仿佛"
    ),

    Exercise(
        id = "u168_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "反正 明天 是 周末 ， 我们 今天 可以 多 聊 一会儿 。",
        targetPinyin = "Fǎnzhèng míngtiān shì zhōumò , wǒmen jīntiān kěyǐ duō liáo yíhuìr .",
        targetTranslation = "Bagaimanapun juga besok adalah akhir pekan, hari ini kita bisa mengobrol lebih lama.",
        correctAnswer = "Bagaimanapun juga besok adalah akhir pekan, hari ini kita bisa mengobrol lebih lama.",
        audioToSpeak = "反正明天是周末，我们今天可以多聊一会儿。",
        options = listOf(
            "Bagaimanapun juga besok adalah akhir pekan, hari ini kita bisa mengobrol lebih lama.",
            "Cahaya bulan yang terang membuat malam seolah-olah seperti siang.",
            "Pengadilan tinggi menolak banding yang diajukan minggu lalu.",
            "Pemain itu dihukum kartu kuning karena melanggar aturan."
        )
    ),

    Exercise(
        id = "u168_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "走 进 这 座 古城 ， 仿佛 回到 了 几百 年 前 。",
        targetPinyin = "Zǒu jìn zhè zuò gǔchéng , fǎngfú huídào le jǐbǎi nián qián .",
        targetTranslation = "Melangkah masuk ke kota kuno ini terasa seolah-olah kembali ke ratusan tahun silam.",
        correctAnswer = "Melangkah masuk ke kota kuno ini terasa seolah-olah kembali ke ratusan tahun silam.",
        illustrationRes = 0,
        audioToSpeak = "走进这座古城，仿佛回到了几百年前。",
        options = listOf(
            "Melangkah masuk ke kota kuno ini terasa seolah-olah kembali ke ratusan tahun silam.",
            "Bagaimanapun juga, bukti tertulis jauh lebih kuat daripada dugaan.",
            "Sidang pengadilan terbuka untuk umum mulai pukul sembilan.",
            "Siapa pun yang melanggar kontrak akan dikenai denda."
        )
    ),

    Exercise(
        id = "u168_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bagaimanapun juga kita tidak terburu-buru, mari periksa kembali semua berkas.",
        targetHanzi = "反正 我们 不 赶 时间 ， 再 仔细 检查 一遍 吧 。",
        targetPinyin = "Fǎnzhèng wǒmen bù gǎn shíjiān , zài zǐxì jiǎnchá yíbiàn ba .",
        wordChips = listOf("反正:Fǎnzhèng", "我们:wǒmen", "不:bù", "赶:gǎn", "时间:shíjiān", "，:,", "再:zài", "仔细:zǐxì", "检查:jiǎnchá", "一遍:yíbiàn", "吧:ba", "。:."),
        correctAnswer = "反正,我们,不,赶,时间,，,再,仔细,检查,一遍,吧,。",
        illustrationRes = 0,
        audioToSpeak = "反正我们不赶时间，再仔细检查一遍吧。"
    ),

    Exercise(
        id = "u168_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendengar melodi lama itu, saya merasa seolah-olah kembali ke masa sekolah.",
        targetHanzi = "听 到 这 首 老 歌 ， 我 仿佛 回到 了 学生 时代 。",
        targetPinyin = "Tīng dào zhè shǒu lǎo gē , wǒ fǎngfú huídào le xuésheng shídài .",
        wordChips = listOf("听:Tīng", "到:dào", "这:zhè", "首:shǒu", "老:lǎo", "歌:gē", "，:,", "我:wǒ", "仿佛:fǎngfú", "回到:huídào", "了:le", "学生:xuésheng", "时代:shídài", "。:."),
        correctAnswer = "听,到,这,首,老,歌,，,我,仿佛,回到,了,学生,时代,。",
        audioToSpeak = "听到这首老歌，我仿佛回到了学生时代。"
    ),

    Exercise(
        id = "u168_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bagaimanapun hasilnya nanti, kita harus tetap menjunjung tinggi prinsip keadilan.",
        targetHanzi = "反正 无论 结果 如何 ， 我们 都 要 坚持 原则 。",
        targetPinyin = "Fǎnzhèng wúlùn jiéguǒ rúhé , wǒmen dōu yào jiānchí yuánzé .",
        wordChips = listOf("反正:Fǎnzhèng", "无论:wúlùn", "结果:jiéguǒ", "如何:rúhé", "，:,", "我们:wǒmen", "都:dōu", "要:yào", "坚持:jiānchí", "原则:yuánzé", "。:."),
        correctAnswer = "反正,无论,结果,如何,，,我们,都,要,坚持,原则,。",
        audioToSpeak = "反正无论结果如何，我们都要坚持原则。"
    )
)
