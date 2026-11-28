package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab42Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (请假 -> izin cuti)
    Exercise(
        id = "u42_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "请假",
        targetPinyin = "qǐngjià",
        targetTranslation = "izin cuti",
        correctAnswer = "izin cuti",
        audioToSpeak = "请假",
        pictureOptions = listOf(
            PictureOption("u42_s4_p1_opt1", "izin cuti", "", R.drawable.ic_work_clipboard_task, true),
            PictureOption("u42_s4_p1_opt2", "pimpinan", "", R.drawable.ic_work_gentleman, false),
            PictureOption("u42_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u42_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Karena ada urusan dia izin cuti sehari.)
    Exercise(
        id = "u42_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karena di rumah ada urusan, dia izin cuti satu hari.",
        targetHanzi = "因为 家里 有事 ， 他 请假 一 天 。",
        targetPinyin = "Yīnwèi jiālǐ yǒushì , tā qǐngjià yì tiān .",
        wordChips = listOf("因为:yīnwèi", "家里:jiālǐ", "有事:yǒushì", "，:,", "他:tā", "请假:qǐngjià", "一:yì", "天:tiān", "。:."),
        correctAnswer = "因为,家里,有事,，,他,请假,一,天,。",
        audioToSpeak = "因为家里临时有急事，他向领导请假一天。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Izin Cuti & Berlibur Cuti)
    Exercise(
        id = "u42_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s4_p1_m1", "请假", "qǐngjià", "izin cuti"),
            MatchPairItem("u42_s4_p1_m2", "休假", "xiūjià", "berlibur cuti"),
            MatchPairItem("u42_s4_p1_m3", "海边", "hǎibiān", "pantai"),
            MatchPairItem("u42_s4_p1_m4", "生病", "shēngbìng", "jatuh sakit")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (izin cuti -> qǐngjià)
    Exercise(
        id = "u42_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "izin cuti",
        sentenceWithBlank = "请假 (________)",
        targetHanzi = "请假",
        targetPinyin = "qǐngjià",
        correctAnswer = "qingjia",
        keyboardKeys = listOf("q", "i", "n", "g", "j", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "请假"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u42_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kerja keras, dia berencana cuti ke pantai.",
        targetHanzi = "工作 辛苦 ， 他 打算 去 海边 休假 。",
        targetPinyin = "Gōngzuò xīnkǔ , tā dǎsuàn qù hǎibiān xiūjià .",
        wordChips = listOf("工作:gōngzuò", "辛苦:xīnkǔ", "，:,", "他:tā", "打算:dǎsuàn", "去:qù", "海边:hǎibiān", "休假:xiūjià", "。:."),
        correctAnswer = "工作,辛苦,，,他,打算,去,海边,休假,。",
        illustrationRes = 0,
        audioToSpeak = "辛苦工作了大半年，他打算下周休假去海边。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u42_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 生病 发烧 ， 向 经理 请假 两 天 。",
        targetPinyin = "Tā shēngbìng fāshāo , xiàng jīnglǐ qǐngjià liǎng tiān .",
        targetTranslation = "Dia sakit demam, izin cuti dua hari ke manajer.",
        correctAnswer = "Tā shēngbìng fāshāo , xiàng jīnglǐ qǐngjià liǎng tiān .\n他 生病 发烧 ， 向 经理 请假 两 天 。",
        options = listOf(
            "Tā shēngbìng fāshāo , xiàng jīnglǐ qǐngjià liǎng tiān .\n他 生病 发烧 ， 向 经理 请假 两 天 。",
            "Tā shēntǐ búshì , xiàng lǎoshī qǐngjià yì tiān .\n他 身体 不适 ， 向 老师 请假 一 天 。",
            "Tā jiāzhōng yǒují , xiàng lǐngdǎo qǐngjià sān tiān .\n他 家中 有急 ， 向 领导 请假 三 天 。"
        ),
        audioToSpeak = "他生病发烧，向经理请假两天。"
    ),

    // 7. Soal 7: Pilihan Gambar (休假 -> berlibur cuti)
    Exercise(
        id = "u42_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "休假",
        targetPinyin = "xiūjià",
        targetTranslation = "berlibur cuti",
        correctAnswer = "berlibur cuti",
        audioToSpeak = "休假",
        pictureOptions = listOf(
            PictureOption("u42_s4_p1_opt7_1", "berlibur cuti", "", R.drawable.art_fam_home, true),
            PictureOption("u42_s4_p1_opt7_2", "stasiun", "", R.drawable.ic_trans_train_station, false),
            PictureOption("u42_s4_p1_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u42_s4_p1_opt7_4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (berlibur cuti -> xiūjià)
    Exercise(
        id = "u42_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berlibur cuti",
        sentenceWithBlank = "休假 (________)",
        targetHanzi = "休假",
        targetPinyin = "xiūjià",
        correctAnswer = "xiujia",
        keyboardKeys = listOf("x", "i", "u", "j", "a", "e", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "休假"
    ),

    // 9. Soal 9: Susun Kalimat (Karyawan tiap tahun berhak cuti berbayar.)
    Exercise(
        id = "u42_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Karyawan tiap tahun berhak menikmati masa cuti berbayar.",
        targetHanzi = "员工 每 年 都 享有 带薪 休假 。",
        targetPinyin = "Yuángōng měi nián dōu xiǎngyǒu dàixīn xiūjià .",
        wordChips = listOf("员工:yuángōng", "每:měi", "年:nián", "都:dōu", "享有:xiǎngyǒu", "带薪:dàixīn", "休假:xiūjià", "。:."),
        correctAnswer = "员工,每,年,都,享有,带薪,休假,。",
        audioToSpeak = "员工每年都享有带薪休假。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Izin & Cuti)
    Exercise(
        id = "u42_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s4_p1_m10_1", "请假", "qǐngjià", "izin cuti"),
            MatchPairItem("u42_s4_p1_m10_2", "休假", "xiūjià", "berlibur cuti"),
            MatchPairItem("u42_s4_p1_m3", "辛苦", "xīnkǔ", "jerih payah"),
            MatchPairItem("u42_s4_p1_m4", "经理", "jīnglǐ", "manajer")
        )
    )
)

val bab42Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (服务 -> pelayanan)
    Exercise(
        id = "u42_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "服务",
        targetPinyin = "fúwù",
        targetTranslation = "pelayanan",
        correctAnswer = "pelayanan",
        audioToSpeak = "服务",
        pictureOptions = listOf(
            PictureOption("u42_s4_p2_opt1", "pelayanan", "", R.drawable.ic_etq_welcome, true),
            PictureOption("u42_s4_p2_opt2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u42_s4_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u42_s4_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Pelayanan pelanggan perusahaan ini sangat baik.)
    Exercise(
        id = "u42_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelayanan pelanggan perusahaan ini sangat baik.",
        targetHanzi = "这家 公司 的 客户 服务 非常 周到 。",
        targetPinyin = "Zhèjiā gōngsī de kèhù fúwù fēicháng zhōudào .",
        wordChips = listOf("这家:zhèjiā", "公司:gōngsī", "的:de", "客户:kèhù", "服务:fúwù", "非常:fēicháng", "周到:zhōudào", "。:."),
        correctAnswer = "这家,公司,的,客户,服务,非常,周到,。",
        audioToSpeak = "这家公司的售后客户服务态度非常真诚周到。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Layanan & Mengirim)
    Exercise(
        id = "u42_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s4_p2_m1", "服务", "fúwù", "pelayanan"),
            MatchPairItem("u42_s4_p2_m2", "发", "fā", "mengirim / bagi"),
            MatchPairItem("u42_s4_p2_m3", "手册", "shǒucè", "buku panduan"),
            MatchPairItem("u42_s4_p2_m4", "周到", "zhōudào", "sangat baik")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (pelayanan -> fúwù)
    Exercise(
        id = "u42_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pelayanan",
        sentenceWithBlank = "服务 (________)",
        targetHanzi = "服务",
        targetPinyin = "fúwù",
        correctAnswer = "fuwu",
        keyboardKeys = listOf("f", "u", "w", "a", "e", "i", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "服务"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u42_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perusahaan membagikan buku panduan kepada tiap karyawan.",
        targetHanzi = "公司 给 每 位 员工 发 了 手册 。",
        targetPinyin = "Gōngsī gěi měi wèi yuángōng fā le shǒucè .",
        wordChips = listOf("公司:gōngsī", "给:gěi", "每:měi", "位:wèi", "员工:yuángōng", "发:fā", "了:le", "手册:shǒucè", "。:."),
        correctAnswer = "公司,给,每,位,员工,发,了,手册,。",
        illustrationRes = 0,
        audioToSpeak = "人事部给每位入职员工发了一份手册。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u42_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经理 给 同事 们 发 了 邮件 。",
        targetPinyin = "Jīnglǐ gěi tóngshì men fā le yóujiàn .",
        targetTranslation = "Manajer mengirimkan email kepada rekan-rekan.",
        correctAnswer = "Jīnglǐ gěi tóngshì men fā le yóujiàn .\n经理 给 同事 们 发 了 邮件 。",
        options = listOf(
            "Jīnglǐ gěi tóngshì men fā le yóujiàn .\n经理 给 同事 们 发 了 邮件 。",
            "Lǎoshī gěi xuésheng men fā le shìjuàn .\n老师 给 学生 们 发 了 试卷 。",
            "Lǐngdǎo gěi tuánduì men fā le jiǎngjīn .\n领导 给 团队 们 发 了 奖金 。"
        ),
        audioToSpeak = "经理给同事们发了邮件。"
    ),

    // 7. Soal 7: Pilihan Gambar (发 -> mengirimkan)
    Exercise(
        id = "u42_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发",
        targetPinyin = "fā",
        targetTranslation = "mengirim",
        correctAnswer = "mengirim",
        audioToSpeak = "发",
        pictureOptions = listOf(
            PictureOption("u42_s4_p2_opt7_1", "mengirim", "", R.drawable.ic_work_give, true),
            PictureOption("u42_s4_p2_opt7_2", "kantor", "", R.drawable.ic_work_office_building, false),
            PictureOption("u42_s4_p2_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u42_s4_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (mengirim -> fā)
    Exercise(
        id = "u42_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengirim / bagi",
        sentenceWithBlank = "发 (________)",
        targetHanzi = "发",
        targetPinyin = "fā",
        correctAnswer = "fa",
        keyboardKeys = listOf("f", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "发"
    ),

    // 9. Soal 9: Susun Kalimat (Sikap pelayanan pelayan sangat ramah dan sopan.)
    Exercise(
        id = "u42_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sikap pelayanan pelayan sangat ramah dan sopan.",
        targetHanzi = "服务员 的 服务 态度 非常 热情 礼貌 。",
        targetPinyin = "Fúwùyuán de fúwù tàidu fēicháng rèqíng lǐmào .",
        wordChips = listOf("服务员:fúwùyuán", "的:de", "服务:fúwù", "态度:tàidu", "非常:fēicháng", "热情:rèqíng", "礼貌:lǐmào", "。:."),
        correctAnswer = "服务员,的,服务,态度,非常,热情,礼貌,。",
        audioToSpeak = "服务员的服务态度非常热情礼貌。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Pelayanan & Kirim)
    Exercise(
        id = "u42_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u42_s4_p2_m10_1", "服务", "fúwù", "pelayanan"),
            MatchPairItem("u42_s4_p2_m10_2", "发", "fā", "mengirim"),
            MatchPairItem("u42_s4_p2_m3", "邮件", "yóujiàn", "email"),
            MatchPairItem("u42_s4_p2_m4", "员工", "yuángōng", "karyawan")
        )
    )
)
