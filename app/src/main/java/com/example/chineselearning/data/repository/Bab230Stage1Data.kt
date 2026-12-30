package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab230Stage1Part1Exercises = listOf(
    Exercise(
        id = "u230_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座古城保留了许多百年历史的建筑物",
        targetPinyin = "Zhèzuò gǔchéng bǎoliú le xǔduō bǎinián lìshǐ de jiànzhùwù",
        targetTranslation = "Kota tua ini melestarikan banyak bangunan bersejarah ratusan tahun.",
        dialogueSpeakerText = "跨海大桥是连接两座城市的重要桥梁",
        dialogueSpeakerPinyin = "Kuàhǎi dàqiáo shì liánjiē liǎng zuò chéngshì de zhòngyào qiáoliáng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("历史:lìshǐ", "的:de", "这座:Zhèzuò", "建筑物:jiànzhùwù", "保留:bǎoliú", "许多:xǔduō", "百年:bǎinián", "了:le", "古城:gǔchéng"),
        correctAnswer = "这座,古城,保留,了,许多,百年,历史,的,建筑物",
        audioToSpeak = "这座古城保留了许多百年历史的建筑物"
    ),
    Exercise(
        id = "u230_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "跨海大桥是连接两座城市的重要桥梁",
        targetPinyin = "Kuàhǎi dàqiáo shì liánjiē liǎng zuò chéngshì de zhòngyào qiáoliáng",
        targetTranslation = "Jembatan lintas laut adalah jembatan penting penghubung dua kota.",
        dialogueSpeakerText = "这座古城保留了许多百年历史的建筑物",
        dialogueSpeakerPinyin = "Zhèzuò gǔchéng bǎoliú le xǔduō bǎinián lìshǐ de jiànzhùwù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("桥梁:qiáoliáng", "的:de", "城市:chéngshì", "两:liǎng", "连接:liánjiē", "大桥:dàqiáo", "跨海:Kuàhǎi", "是:shì", "座:zuò", "重要:zhòngyào"),
        correctAnswer = "跨海,大桥,是,连接,两,座,城市,的,重要,桥梁",
        audioToSpeak = "跨海大桥是连接两座城市的重要桥梁"
    ),
    Exercise(
        id = "u230_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座古城保留了许多百年历史的建筑物",
        targetPinyin = "Zhèzuò gǔchéng bǎoliú le xǔduō bǎinián lìshǐ de jiànzhùwù",
        targetTranslation = "Kota tua ini melestarikan banyak bangunan bersejarah ratusan tahun.",
        sentenceWithBlank = "____ 古城 保留 了 许多 百年 历史 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这座:Zhèzuò", "建筑物:jiànzhùwù", "历史:lìshǐ", "的:de"),
        correctAnswer = "这座,建筑物",
        audioToSpeak = "这座古城保留了许多百年历史的建筑物"
    ),
    Exercise(
        id = "u230_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "跨海大桥是连接两座城市的重要桥梁",
        targetPinyin = "Kuàhǎi dàqiáo shì liánjiē liǎng zuò chéngshì de zhòngyào qiáoliáng",
        targetTranslation = "Jembatan lintas laut adalah jembatan penting penghubung dua kota.",
        sentenceWithBlank = "____ 大桥 是 连接 两 座 城市 的 重要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("跨海:Kuàhǎi", "桥梁:qiáoliáng", "的:de", "城市:chéngshì"),
        correctAnswer = "跨海,桥梁",
        audioToSpeak = "跨海大桥是连接两座城市的重要桥梁"
    ),
    Exercise(
        id = "u230_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "建筑物",
        targetPinyin = "jiànzhùwù",
        targetTranslation = "bangunan / gedung",
        correctAnswer = "bangunan / gedung",
        audioToSpeak = "建筑物",
        pictureOptions = listOf(
            PictureOption("u230_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u230_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u230_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u230_s1_p1_opt1_1", "bangunan / gedung", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u230_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "桥梁",
        targetPinyin = "qiáoliáng",
        targetTranslation = "jembatan",
        correctAnswer = "jembatan",
        audioToSpeak = "桥梁",
        pictureOptions = listOf(
            PictureOption("u230_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u230_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u230_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u230_s1_p1_opt2_1", "jembatan", "", R.drawable.art_fam_home, true)
        )
    ),

    Exercise(
        id = "u230_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "构造",
        targetPinyin = "gòuzào",
        targetTranslation = "struktur / konstruksi",
        correctAnswer = "struktur / konstruksi",
        audioToSpeak = "构造",
        pictureOptions = listOf(
            PictureOption("u230_s1_p1_q3_pc1_opt3", "struktur / konstruksi", "", R.drawable.art_fam_home, true),
            PictureOption("u230_s1_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u230_s1_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u230_s1_p1_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u230_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u230_s1_p1_m3_1", "建筑物", "jiànzhùwù", "bangunan / gedung"),
            MatchPairItem("u230_s1_p1_m3_2", "桥梁", "qiáoliáng", "jembatan"),
            MatchPairItem("u230_s1_p1_m3_3", "构造", "gòuzào", "struktur / konstruksi")
        )
    ),

    Exercise(
        id = "u230_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bangunan / gedung",
        sentenceWithBlank = "建筑物 (________)",
        targetHanzi = "建筑物",
        targetPinyin = "jiànzhùwù",
        correctAnswer = "jianzhuwu",
        keyboardKeys = listOf("j", "i", "a", "n", "z", "h", "u", "w", "e", "o", "g", "s"),
        audioToSpeak = "建筑物"
    ),

    Exercise(
        id = "u230_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jembatan",
        sentenceWithBlank = "桥梁 (________)",
        targetHanzi = "桥梁",
        targetPinyin = "qiáoliáng",
        correctAnswer = "qiaoliang",
        keyboardKeys = listOf("q", "i", "a", "o", "l", "n", "g", "e", "u", "h", "s", "t"),
        audioToSpeak = "桥梁"
    ),

    Exercise(
        id = "u230_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 古城 保留 了 许多 百年 历史 的 建筑物",
        targetPinyin = "Zhèzuò gǔchéng bǎoliú le xǔduō bǎinián lìshǐ de jiànzhùwù",
        targetTranslation = "Kota tua ini melestarikan banyak bangunan bersejarah ratusan tahun.",
        correctAnswer = "Kota tua ini melestarikan banyak bangunan bersejarah ratusan tahun.",
        audioToSpeak = "这座古城保留了许多百年历史的建筑物",
        options = listOf(
            "Kota tua ini melestarikan banyak bangunan bersejarah ratusan tahun.",
            "Masuk lokasi proyek konstruksi wajib mengenakan helm pengaman.",
            "Para pekerja sedang menambal permukaan jalan rusak dengan semen.",
            "Saat berkemah kami bekerja sama cepat mendirikan tenda."
        )
    ),

    Exercise(
        id = "u230_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "跨海 大桥 是 连接 两 座 城市 的 重要 桥梁",
        targetPinyin = "Kuàhǎi dàqiáo shì liánjiē liǎng zuò chéngshì de zhòngyào qiáoliáng",
        targetTranslation = "Jembatan lintas laut adalah jembatan penting penghubung dua kota.",
        correctAnswer = "Jembatan lintas laut adalah jembatan penting penghubung dua kota.",
        illustrationRes = 0,
        audioToSpeak = "跨海大桥是连接两座城市的重要桥梁",
        options = listOf(
            "Jembatan lintas laut adalah jembatan penting penghubung dua kota.",
            "Saat berkemah kami bekerja sama cepat mendirikan tenda.",
            "Atasan putih ini dipadukan celana jins sangat segar.",
            "Akhir pekan kami mengunjungi pusat penangkaran panda Chengdu."
        )
    ),

    Exercise(
        id = "u230_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kota tua ini melestarikan banyak bangunan bersejarah ratusan tahun.",
        targetHanzi = "这座 古城 保留 了 许多 百年 历史 的 建筑物",
        targetPinyin = "Zhèzuò gǔchéng bǎoliú le xǔduō bǎinián lìshǐ de jiànzhùwù",
        wordChips = listOf("历史:lìshǐ", "的:de", "这座:Zhèzuò", "建筑物:jiànzhùwù", "保留:bǎoliú", "许多:xǔduō", "百年:bǎinián", "了:le", "古城:gǔchéng"),
        correctAnswer = "这座,古城,保留,了,许多,百年,历史,的,建筑物",
        illustrationRes = 0,
        audioToSpeak = "这座古城保留了许多百年历史的建筑物"
    ),

    Exercise(
        id = "u230_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jembatan lintas laut adalah jembatan penting penghubung dua kota.",
        targetHanzi = "跨海 大桥 是 连接 两 座 城市 的 重要 桥梁",
        targetPinyin = "Kuàhǎi dàqiáo shì liánjiē liǎng zuò chéngshì de zhòngyào qiáoliáng",
        wordChips = listOf("桥梁:qiáoliáng", "的:de", "城市:chéngshì", "两:liǎng", "连接:liánjiē", "大桥:dàqiáo", "跨海:Kuàhǎi", "是:shì", "座:zuò", "重要:zhòngyào"),
        correctAnswer = "跨海,大桥,是,连接,两,座,城市,的,重要,桥梁",
        audioToSpeak = "跨海大桥是连接两座城市的重要桥梁"
    )
)

val bab230Stage1Part2Exercises = listOf(
    Exercise(
        id = "u230_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "桥梁",
        targetPinyin = "qiáoliáng",
        targetTranslation = "jembatan",
        correctAnswer = "jembatan",
        audioToSpeak = "桥梁",
        pictureOptions = listOf(
            PictureOption("u230_s1_p2_opt1_1", "jembatan", "", R.drawable.art_fam_home, true),
            PictureOption("u230_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u230_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u230_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u230_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "构造",
        targetPinyin = "gòuzào",
        targetTranslation = "struktur / konstruksi",
        correctAnswer = "struktur / konstruksi",
        audioToSpeak = "构造",
        pictureOptions = listOf(
            PictureOption("u230_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u230_s1_p2_opt2_1", "struktur / konstruksi", "", R.drawable.art_fam_home, true),
            PictureOption("u230_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u230_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u230_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "建筑物",
        targetPinyin = "jiànzhùwù",
        targetTranslation = "bangunan / gedung",
        correctAnswer = "bangunan / gedung",
        audioToSpeak = "建筑物",
        pictureOptions = listOf(
            PictureOption("u230_s1_p2_q3_pc1_opt3", "bangunan / gedung", "", R.drawable.art_fam_home, true),
            PictureOption("u230_s1_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u230_s1_p2_q3_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u230_s1_p2_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u230_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u230_s1_p2_m3_1", "建筑物", "jiànzhùwù", "bangunan / gedung"),
            MatchPairItem("u230_s1_p2_m3_2", "桥梁", "qiáoliáng", "jembatan"),
            MatchPairItem("u230_s1_p2_m3_3", "构造", "gòuzào", "struktur / konstruksi")
        )
    ),

    Exercise(
        id = "u230_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jembatan",
        sentenceWithBlank = "桥梁 (________)",
        targetHanzi = "桥梁",
        targetPinyin = "qiáoliáng",
        correctAnswer = "qiaoliang",
        keyboardKeys = listOf("q", "i", "a", "o", "l", "n", "g", "e", "u", "h", "s", "t"),
        audioToSpeak = "桥梁"
    ),

    Exercise(
        id = "u230_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "struktur / konstruksi",
        sentenceWithBlank = "构造 (________)",
        targetHanzi = "构造",
        targetPinyin = "gòuzào",
        correctAnswer = "gouzao",
        keyboardKeys = listOf("g", "o", "u", "z", "a", "e", "i", "n", "h", "s", "t", "l"),
        audioToSpeak = "构造"
    ),

    Exercise(
        id = "u230_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "工程师 向 我们 介绍 了 这 座 大桥 的 内部 构造",
        targetPinyin = "Gōngchéngshī xiàng wǒmen jièshào le zhè zuò dàqiáo de nèibù gòuzào",
        targetTranslation = "Insinyur menjelaskan struktur bagian dalam jembatan ini kepada kami.",
        correctAnswer = "Insinyur menjelaskan struktur bagian dalam jembatan ini kepada kami.",
        audioToSpeak = "工程师向我们介绍了这座大桥的内部构造",
        options = listOf(
            "Insinyur menjelaskan struktur bagian dalam jembatan ini kepada kami.",
            "Para pekerja sedang menambal permukaan jalan rusak dengan semen.",
            "Saat berkemah kami bekerja sama cepat mendirikan tenda.",
            "Atasan putih ini dipadukan celana jins sangat segar."
        )
    ),

    Exercise(
        id = "u230_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "语言 是 促进 不同 文化 交流 的 桥梁",
        targetPinyin = "Yǔyán shì cùjìn bùtóng wénhuà jiāoliú de qiáoliáng",
        targetTranslation = "Bahasa adalah jembatan yang mendorong pertukaran antarbudaya.",
        correctAnswer = "Bahasa adalah jembatan yang mendorong pertukaran antarbudaya.",
        illustrationRes = 0,
        audioToSpeak = "语言是促进不同文化交流的桥梁",
        options = listOf(
            "Bahasa adalah jembatan yang mendorong pertukaran antarbudaya.",
            "Atasan putih ini dipadukan celana jins sangat segar.",
            "Akhir pekan kami mengunjungi pusat penangkaran panda Chengdu.",
            "Di kedua sisi jalan komersial ini penuh toko kecil khas."
        )
    ),

    Exercise(
        id = "u230_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Insinyur menjelaskan struktur bagian dalam jembatan ini kepada kami.",
        targetHanzi = "工程师 向 我们 介绍 了 这 座 大桥 的 内部 构造",
        targetPinyin = "Gōngchéngshī xiàng wǒmen jièshào le zhè zuò dàqiáo de nèibù gòuzào",
        wordChips = listOf("的:de", "内部:nèibù", "工程师:Gōngchéngshī", "大桥:dàqiáo", "这:zhè", "座:zuò", "构造:gòuzào", "我们:wǒmen", "介绍:jièshào", "了:le", "向:xiàng"),
        correctAnswer = "工程师,向,我们,介绍,了,这,座,大桥,的,内部,构造",
        illustrationRes = 0,
        audioToSpeak = "工程师向我们介绍了这座大桥的内部构造"
    ),

    Exercise(
        id = "u230_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bahasa adalah jembatan yang mendorong pertukaran antarbudaya.",
        targetHanzi = "语言 是 促进 不同 文化 交流 的 桥梁",
        targetPinyin = "Yǔyán shì cùjìn bùtóng wénhuà jiāoliú de qiáoliáng",
        wordChips = listOf("不同:bùtóng", "是:shì", "促进:cùjìn", "语言:Yǔyán", "桥梁:qiáoliáng", "交流:jiāoliú", "的:de", "文化:wénhuà"),
        correctAnswer = "语言,是,促进,不同,文化,交流,的,桥梁",
        audioToSpeak = "语言是促进不同文化交流的桥梁"
    )
)
