package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab169Stage4Part1Exercises = listOf(
    Exercise(
        id = "u169_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "即将",
        targetPinyin = "jíjiāng",
        targetTranslation = "akan segera",
        correctAnswer = "akan segera",
        audioToSpeak = "即将",
        pictureOptions = listOf(
            PictureOption("u169_s4_p1_opt1_1", "akan segera", "", R.drawable.art_time_clock, true),
            PictureOption("u169_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u169_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u169_s4_p1_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u169_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "老公",
        targetPinyin = "lǎogōng",
        targetTranslation = "suami",
        correctAnswer = "suami",
        audioToSpeak = "老公",
        pictureOptions = listOf(
            PictureOption("u169_s4_p1_opt2_1", "suami", "", R.drawable.art_rel_couple, true),
            PictureOption("u169_s4_p1_opt2_2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u169_s4_p1_opt2_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u169_s4_p1_opt2_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),

    Exercise(
        id = "u169_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s4_p1_m3_1", "即将", "jíjiāng", "akan segera"),
            MatchPairItem("u169_s4_p1_m3_2", "老公", "lǎogōng", "suami"),
            MatchPairItem("u169_s4_p1_m3_3", "切", "qiē", "memotong"),
            MatchPairItem("u169_s4_p1_m3_4", "人民", "rénmín", "rakyat")
        )
    ),

    Exercise(
        id = "u169_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akan segera",
        sentenceWithBlank = "即将 (________)",
        targetHanzi = "即将",
        targetPinyin = "jíjiāng",
        correctAnswer = "jijiang",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "l", "o", "q", "e", "r", "m", "u"),
        audioToSpeak = "即将"
    ),

    Exercise(
        id = "u169_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suami",
        sentenceWithBlank = "老公 (________)",
        targetHanzi = "老公",
        targetPinyin = "lǎogōng",
        correctAnswer = "laogong",
        keyboardKeys = listOf("l", "a", "o", "g", "n", "j", "i", "q", "e", "r", "m", "u"),
        audioToSpeak = "老公"
    ),

    Exercise(
        id = "u169_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 的 地铁 延长线 即将 在 下个月 正式 开通 。",
        targetPinyin = "Xīn de dìtiě yánchángxiàn jíjiāng zài xiàgèyuè zhèngshì kāitōng .",
        targetTranslation = "Jalur perpanjangan kereta bawah tanah yang baru akan segera resmi dibuka bulan depan.",
        correctAnswer = "Jalur perpanjangan kereta bawah tanah yang baru akan segera resmi dibuka bulan depan.",
        audioToSpeak = "新的地铁延长线即将在下个月正式开通。",
        options = listOf(
            "Jalur perpanjangan kereta bawah tanah yang baru akan segera resmi dibuka bulan depan.",
            "Suami saya selalu membantu menyiapkan makan malam sepulang kerja.",
            "Berhati-hatilah menggunakan pisau saat memotong buah semangka.",
            "Kebijakan ini disusun demi meningkatkan kesejahteraan rakyat."
        )
    ),

    Exercise(
        id = "u169_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 我 和 老公 一起 去 社区 参加 了 志愿 活动 。",
        targetPinyin = "Zhōumò wǒ hé lǎogōng yìqǐ qù shèqū cānjiā le zhìyuàn huódòng .",
        targetTranslation = "Akhir pekan ini saya bersama suami pergi ke komunitas mengikuti kegiatan sukarela.",
        correctAnswer = "Akhir pekan ini saya bersama suami pergi ke komunitas mengikuti kegiatan sukarela.",
        illustrationRes = 0,
        audioToSpeak = "周末我和老公一起去社区参加了志愿活动。",
        options = listOf(
            "Akhir pekan ini saya bersama suami pergi ke komunitas mengikuti kegiatan sukarela.",
            "Pameran sejarah kota akan segera berakhir pada hari Minggu.",
            "Tolong potong kue ulang tahun ini menjadi delapan bagian sama besar.",
            "Rakyat menyambut baik pembangunan rumah sakit umum yang baru."
        )
    ),

    Exercise(
        id = "u169_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pendaftaran program bantuan pendidikan akan segera ditutup pada hari Jumat.",
        targetHanzi = "教育 资助 项目 的 报名 即将 在 周五 截止 。",
        targetPinyin = "Jiàoyù zīzhù xiàngmù de bàomíng jíjiāng zài zhōuwǔ jiézhǐ .",
        wordChips = listOf("教育:Jiàoyù", "资助:zīzhù", "项目:xiàngmù", "的:de", "报名:bàomíng", "即将:jíjiāng", "在:zài", "周五:zhōuwǔ", "截止:jiézhǐ", "。:."),
        correctAnswer = "教育,资助,项目,的,报名,即将,在,周五,截止,。",
        illustrationRes = 0,
        audioToSpeak = "教育资助项目的报名即将在周五截止。"
    ),

    Exercise(
        id = "u169_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suami saya baru saja menyelesaikan urusan perpanjangan paspor di kantor layanan.",
        targetHanzi = "我 老公 刚 在 服务 大厅 办好 了 护照 续签 。",
        targetPinyin = "Wǒ lǎogōng gāng zài fúwù dàtīng bànhǎo le hùzhào xùqiān .",
        wordChips = listOf("我:Wǒ", "老公:lǎogōng", "刚:gāng", "在:zài", "服务:fúwù", "大厅:dàtīng", "办好:bànhǎo", "了:le", "护照:hùzhào", "续签:xùqiān", "。:."),
        correctAnswer = "我,老公,刚,在,服务,大厅,办好,了,护照,续签,。",
        audioToSpeak = "我老公刚在服务大厅办好了护照续签。"
    ),

    Exercise(
        id = "u169_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Konferensi layanan publik tahunan akan segera diselenggarakan di pusat konvensi.",
        targetHanzi = "年度 公共 服务 大会 即将 在 会展 中心 举行 。",
        targetPinyin = "Niándù gōnggòng fúwù dàhuì jíjiāng zài huìzhǎn zhōngxīn jǔxíng .",
        wordChips = listOf("年度:Niándù", "公共:gōnggòng", "服务:fúwù", "大会:dàhuì", "即将:jíjiāng", "在:zài", "会展:huìzhǎn", "中心:zhōngxīn", "举行:jǔxíng", "。:."),
        correctAnswer = "年度,公共,服务,大会,即将,在,会展,中心,举行,。",
        audioToSpeak = "年度公共服务大会即将在会展中心举行。"
    )
)

val bab169Stage4Part2Exercises = listOf(
    Exercise(
        id = "u169_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "切",
        targetPinyin = "qiē",
        targetTranslation = "memotong",
        correctAnswer = "memotong",
        audioToSpeak = "切",
        pictureOptions = listOf(
            PictureOption("u169_s4_p2_opt1_1", "memotong", "", R.drawable.art_action_eat, true),
            PictureOption("u169_s4_p2_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u169_s4_p2_opt1_3", "minum", "", R.drawable.art_action_drink, false),
            PictureOption("u169_s4_p2_opt1_4", "mandi", "", R.drawable.art_clean_bath, false)
        )
    ),

    Exercise(
        id = "u169_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人民",
        targetPinyin = "rénmín",
        targetTranslation = "rakyat",
        correctAnswer = "rakyat",
        audioToSpeak = "人民",
        pictureOptions = listOf(
            PictureOption("u169_s4_p2_opt2_1", "rakyat", "", R.drawable.art_two_friends, true),
            PictureOption("u169_s4_p2_opt2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u169_s4_p2_opt2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u169_s4_p2_opt2_4", "matahari pagi", "", R.drawable.art_sun_morning, false)
        )
    ),

    Exercise(
        id = "u169_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u169_s4_p2_m3_1", "切", "qiē", "memotong"),
            MatchPairItem("u169_s4_p2_m3_2", "人民", "rénmín", "rakyat"),
            MatchPairItem("u169_s4_p2_m3_3", "即将", "jíjiāng", "akan segera"),
            MatchPairItem("u169_s4_p2_m3_4", "老公", "lǎogōng", "suami")
        )
    ),

    Exercise(
        id = "u169_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memotong",
        sentenceWithBlank = "切 (________)",
        targetHanzi = "切",
        targetPinyin = "qiē",
        correctAnswer = "qie",
        keyboardKeys = listOf("q", "i", "e", "r", "n", "m", "j", "a", "g", "l", "o", "u"),
        audioToSpeak = "切"
    ),

    Exercise(
        id = "u169_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rakyat",
        sentenceWithBlank = "人民 (________)",
        targetHanzi = "人民",
        targetPinyin = "rénmín",
        correctAnswer = "renmin",
        keyboardKeys = listOf("r", "e", "n", "m", "i", "q", "j", "a", "g", "l", "o", "u"),
        audioToSpeak = "人民"
    ),

    Exercise(
        id = "u169_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 这些 番茄 洗 干净 后 切 成 小块 。",
        targetPinyin = "Qǐng bǎ zhèxiē fānqié xǐ gānjìng hòu qiē chéng xiǎokuài .",
        targetTranslation = "Tolong cuci bersih tomat-tomat ini lalu potong menjadi potongan kecil.",
        correctAnswer = "Tolong cuci bersih tomat-tomat ini lalu potong menjadi potongan kecil.",
        audioToSpeak = "请把这些番茄洗干净后切成小块。",
        options = listOf(
            "Tolong cuci bersih tomat-tomat ini lalu potong menjadi potongan kecil.",
            "Semua kebijakan publik harus berpihak pada kepentingan rakyat.",
            "Pusat layanan terpadu yang baru akan segera mulai beroperasi.",
            "Suami saya mengajak keluarga berjalan santai di alun-alun."
        )
    ),

    Exercise(
        id = "u169_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "人民 的 幸福 生活 是 一切 政策 的 出发点 。",
        targetPinyin = "Rénmín de xìngfú shēnghuó shì yíqiè zhèngcè de chūfādiǎn .",
        targetTranslation = "Kehidupan rakyat yang sejahtera adalah titik tolak dari segala kebijakan.",
        correctAnswer = "Kehidupan rakyat yang sejahtera adalah titik tolak dari segala kebijakan.",
        illustrationRes = 0,
        audioToSpeak = "人民的幸福生活是一切政策的出发点。",
        options = listOf(
            "Kehidupan rakyat yang sejahtera adalah titik tolak dari segala kebijakan.",
            "Koki memotong sayuran dengan sangat cepat dan rapi.",
            "Kereta cepat tujuan selatan akan segera berangkat dari peron tiga.",
            "Suami saya sedang memperbaiki lampu di ruang tamu."
        )
    ),

    Exercise(
        id = "u169_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ibu memotong apel menjadi beberapa irisan tipis untuk para tamu.",
        targetHanzi = "妈妈 把 苹果 切 成 薄片 招待 客人 。",
        targetPinyin = "Māma bǎ píngguǒ qiē chéng báopiàn zhāodài kèrén .",
        wordChips = listOf("妈妈:Māma", "把:bǎ", "苹果:píngguǒ", "切:qiē", "成:chéng", "薄片:báopiàn", "招待:zhāodài", "客人:kèrén", "。:."),
        correctAnswer = "妈妈,把,苹果,切,成,薄片,招待,客人,。",
        illustrationRes = 0,
        audioToSpeak = "妈妈把苹果切成薄片招待客人。"
    ),

    Exercise(
        id = "u169_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemerintah mendengarkan suara rakyat untuk merumuskan program pembangunan yang tepat.",
        targetHanzi = "政府 倾听 人民 的 声音 ， 制定 合理 计划 。",
        targetPinyin = "Zhèngfǔ qīngtīng rénmín de shēngyīn , zhìdìng hélǐ jìhuà .",
        wordChips = listOf("政府:Zhèngfǔ", "倾听:qīngtīng", "人民:rénmín", "的:de", "声音:shēngyīn", "，:,", "制定:zhìdìng", "合理:hélǐ", "计划:jìhuà", "。:."),
        correctAnswer = "政府,倾听,人民,的,声音,，,制定,合理,计划,。",
        audioToSpeak = "政府倾听人民的声音，制定合理计划。"
    ),

    Exercise(
        id = "u169_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kesejahteraan rakyat terus meningkat berkat kerja sama semua pihak.",
        targetHanzi = "在 各方 努力 下 ， 人民 的 生活 水平 不断 提高 。",
        targetPinyin = "Zài gèfāng nǔlì xià , rénmín de shēnghuó shuǐpíng búduàn tígāo .",
        wordChips = listOf("在:Zài", "各方:gèfāng", "努力:nǔlì", "下:xià", "，:,", "人民:rénmín", "的:de", "生活:shēnghuó", "水平:shuǐpíng", "不断:búduàn", "提高:tígāo", "。:."),
        correctAnswer = "在,各方,努力,下,，,人民,的,生活,水平,不断,提高,。",
        audioToSpeak = "在各方努力下，人民的生活水平不断提高。"
    )
)
