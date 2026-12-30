package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab201Stage2Part1Exercises = listOf(
    Exercise(
        id = "u201_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家公司的员工福利待遇很好",
        targetPinyin = "Zhè jiā gōngsī de yuángōng fúlì dàiyù hěn hǎo",
        targetTranslation = "Tunjangan kesejahteraan karyawan perusahaan ini sangat baik.",
        dialogueSpeakerText = "政府为购买新能源汽车提供补贴",
        dialogueSpeakerPinyin = "Zhèngfǔ wèi gòumǎi xīnnéngyuán qìchē tígōng bǔtiē",
        dialogueBlankIsFirst = true,
        wordChips = listOf("员工:yuángōng", "公司:gōngsī", "家:jiā", "的:de", "这:Zhè", "很:hěn", "待遇:dàiyù", "好:hǎo", "福利:fúlì"),
        correctAnswer = "这,家,公司,的,员工,福利,待遇,很,好",
        audioToSpeak = "这家公司的员工福利待遇很好"
    ),
    Exercise(
        id = "u201_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "政府为购买新能源汽车提供补贴",
        targetPinyin = "Zhèngfǔ wèi gòumǎi xīnnéngyuán qìchē tígōng bǔtiē",
        targetTranslation = "Pemerintah memberi subsidi untuk pembelian mobil energi baru.",
        dialogueSpeakerText = "这家公司的员工福利待遇很好",
        dialogueSpeakerPinyin = "Zhè jiā gōngsī de yuángōng fúlì dàiyù hěn hǎo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("提供:tígōng", "汽车:qìchē", "为:wèi", "补贴:bǔtiē", "新能源:xīnnéngyuán", "政府:Zhèngfǔ", "购买:gòumǎi"),
        correctAnswer = "政府,为,购买,新能源,汽车,提供,补贴",
        audioToSpeak = "政府为购买新能源汽车提供补贴"
    ),
    Exercise(
        id = "u201_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家公司的员工福利待遇很好",
        targetPinyin = "Zhè jiā gōngsī de yuángōng fúlì dàiyù hěn hǎo",
        targetTranslation = "Tunjangan kesejahteraan karyawan perusahaan ini sangat baik.",
        sentenceWithBlank = "____ 家 公司 的 员工 福利 待遇 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "好:hǎo", "员工:yuángōng", "公司:gōngsī"),
        correctAnswer = "这,好",
        audioToSpeak = "这家公司的员工福利待遇很好"
    ),
    Exercise(
        id = "u201_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "政府为购买新能源汽车提供补贴",
        targetPinyin = "Zhèngfǔ wèi gòumǎi xīnnéngyuán qìchē tígōng bǔtiē",
        targetTranslation = "Pemerintah memberi subsidi untuk pembelian mobil energi baru.",
        sentenceWithBlank = "____ 为 购买 新能源 汽车 提供 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("政府:Zhèngfǔ", "补贴:bǔtiē", "提供:tígōng", "汽车:qìchē"),
        correctAnswer = "政府,补贴",
        audioToSpeak = "政府为购买新能源汽车提供补贴"
    ),
    Exercise(
        id = "u201_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "福利",
        targetPinyin = "fúlì",
        targetTranslation = "kesejahteraan / tunjangan",
        correctAnswer = "kesejahteraan / tunjangan",
        audioToSpeak = "福利",
        pictureOptions = listOf(
            PictureOption("u201_s2_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u201_s2_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u201_s2_p1_opt1_1", "kesejahteraan / tunjangan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u201_s2_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u201_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "补贴",
        targetPinyin = "bǔtiē",
        targetTranslation = "subsidi / tunjangan tambahan",
        correctAnswer = "subsidi / tunjangan tambahan",
        audioToSpeak = "补贴",
        pictureOptions = listOf(
            PictureOption("u201_s2_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u201_s2_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u201_s2_p1_opt2_1", "subsidi / tunjangan tambahan", "", R.drawable.art_yuan_currency, true),
            PictureOption("u201_s2_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u201_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贫困",
        targetPinyin = "pínkùn",
        targetTranslation = "miskin / kurang mampu",
        correctAnswer = "miskin / kurang mampu",
        audioToSpeak = "贫困",
        pictureOptions = listOf(
            PictureOption("u201_s2_p1_q3_pc1_opt2", "miskin / kurang mampu", "", R.drawable.art_yuan_currency, true),
            PictureOption("u201_s2_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u201_s2_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u201_s2_p1_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u201_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u201_s2_p1_m3_1", "福利", "fúlì", "kesejahteraan / tunjangan"),
            MatchPairItem("u201_s2_p1_m3_2", "补贴", "bǔtiē", "subsidi / tunjangan tambahan"),
            MatchPairItem("u201_s2_p1_m3_3", "贫困", "pínkùn", "miskin / kurang mampu")
        )
    ),

    Exercise(
        id = "u201_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kesejahteraan / tunjangan",
        sentenceWithBlank = "福利 (________)",
        targetHanzi = "福利",
        targetPinyin = "fúlì",
        correctAnswer = "fuli",
        keyboardKeys = listOf("f", "u", "l", "i", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "福利"
    ),

    Exercise(
        id = "u201_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "subsidi / tunjangan tambahan",
        sentenceWithBlank = "补贴 (________)",
        targetHanzi = "补贴",
        targetPinyin = "bǔtiē",
        correctAnswer = "butie",
        keyboardKeys = listOf("b", "u", "t", "i", "e", "a", "o", "n", "g", "h", "s", "l"),
        audioToSpeak = "补贴"
    ),

    Exercise(
        id = "u201_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 公司 的 员工 福利 待遇 很 好",
        targetPinyin = "Zhè jiā gōngsī de yuángōng fúlì dàiyù hěn hǎo",
        targetTranslation = "Tunjangan kesejahteraan karyawan perusahaan ini sangat baik.",
        correctAnswer = "Tunjangan kesejahteraan karyawan perusahaan ini sangat baik.",
        audioToSpeak = "这家公司的员工福利待遇很好",
        options = listOf(
            "Tunjangan kesejahteraan karyawan perusahaan ini sangat baik.",
            "Bantuan pendidikan menolong banyak keluarga miskin memperbaiki hidup.",
            "Perusahaan setiap bulan memberi tunjangan transport dan makan.",
            "Gotong royong antartetangga membuat komunitas lebih hangat."
        )
    ),

    Exercise(
        id = "u201_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "政府 为 购买 新能源 汽车 提供 补贴",
        targetPinyin = "Zhèngfǔ wèi gòumǎi xīnnéngyuán qìchē tígōng bǔtiē",
        targetTranslation = "Pemerintah memberi subsidi untuk pembelian mobil energi baru.",
        correctAnswer = "Pemerintah memberi subsidi untuk pembelian mobil energi baru.",
        illustrationRes = 0,
        audioToSpeak = "政府为购买新能源汽车提供补贴",
        options = listOf(
            "Pemerintah memberi subsidi untuk pembelian mobil energi baru.",
            "Relawan menolong seekor kucing liar yang terluka.",
            "Mempelajari pengetahuan P3K dasar sangat berguna.",
            "Pos pertolongan ini membantu banyak orang yang membutuhkan."
        )
    ),

    Exercise(
        id = "u201_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tunjangan kesejahteraan karyawan perusahaan ini sangat baik.",
        targetHanzi = "这 家 公司 的 员工 福利 待遇 很 好",
        targetPinyin = "Zhè jiā gōngsī de yuángōng fúlì dàiyù hěn hǎo",
        wordChips = listOf("员工:yuángōng", "公司:gōngsī", "家:jiā", "的:de", "这:Zhè", "很:hěn", "待遇:dàiyù", "好:hǎo", "福利:fúlì"),
        correctAnswer = "这,家,公司,的,员工,福利,待遇,很,好",
        illustrationRes = 0,
        audioToSpeak = "这家公司的员工福利待遇很好"
    ),

    Exercise(
        id = "u201_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemerintah memberi subsidi untuk pembelian mobil energi baru.",
        targetHanzi = "政府 为 购买 新能源 汽车 提供 补贴",
        targetPinyin = "Zhèngfǔ wèi gòumǎi xīnnéngyuán qìchē tígōng bǔtiē",
        wordChips = listOf("提供:tígōng", "汽车:qìchē", "为:wèi", "补贴:bǔtiē", "新能源:xīnnéngyuán", "政府:Zhèngfǔ", "购买:gòumǎi"),
        correctAnswer = "政府,为,购买,新能源,汽车,提供,补贴",
        audioToSpeak = "政府为购买新能源汽车提供补贴"
    )
)

val bab201Stage2Part2Exercises = listOf(
    Exercise(
        id = "u201_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "补贴",
        targetPinyin = "bǔtiē",
        targetTranslation = "subsidi / tunjangan tambahan",
        correctAnswer = "subsidi / tunjangan tambahan",
        audioToSpeak = "补贴",
        pictureOptions = listOf(
            PictureOption("u201_s2_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u201_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u201_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u201_s2_p2_opt1_1", "subsidi / tunjangan tambahan", "", R.drawable.art_yuan_currency, true)
        )
    ),

    Exercise(
        id = "u201_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贫困",
        targetPinyin = "pínkùn",
        targetTranslation = "miskin / kurang mampu",
        correctAnswer = "miskin / kurang mampu",
        audioToSpeak = "贫困",
        pictureOptions = listOf(
            PictureOption("u201_s2_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u201_s2_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u201_s2_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u201_s2_p2_opt2_1", "miskin / kurang mampu", "", R.drawable.art_yuan_currency, true)
        )
    ),

    Exercise(
        id = "u201_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "福利",
        targetPinyin = "fúlì",
        targetTranslation = "kesejahteraan / tunjangan",
        correctAnswer = "kesejahteraan / tunjangan",
        audioToSpeak = "福利",
        pictureOptions = listOf(
            PictureOption("u201_s2_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u201_s2_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u201_s2_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u201_s2_p2_q3_pc1_opt2", "kesejahteraan / tunjangan", "", R.drawable.art_yuan_currency, true)
        )
    ),
    Exercise(
        id = "u201_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u201_s2_p2_m3_1", "福利", "fúlì", "kesejahteraan / tunjangan"),
            MatchPairItem("u201_s2_p2_m3_2", "补贴", "bǔtiē", "subsidi / tunjangan tambahan"),
            MatchPairItem("u201_s2_p2_m3_3", "贫困", "pínkùn", "miskin / kurang mampu")
        )
    ),

    Exercise(
        id = "u201_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "subsidi / tunjangan tambahan",
        sentenceWithBlank = "补贴 (________)",
        targetHanzi = "补贴",
        targetPinyin = "bǔtiē",
        correctAnswer = "butie",
        keyboardKeys = listOf("b", "u", "t", "i", "e", "a", "o", "n", "g", "h", "s", "l"),
        audioToSpeak = "补贴"
    ),

    Exercise(
        id = "u201_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "miskin / kurang mampu",
        sentenceWithBlank = "贫困 (________)",
        targetHanzi = "贫困",
        targetPinyin = "pínkùn",
        correctAnswer = "pinkun",
        keyboardKeys = listOf("p", "i", "n", "k", "u", "a", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "贫困"
    ),

    Exercise(
        id = "u201_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "教育 帮扶 帮助 许多 贫困 家庭 改善 了 生活",
        targetPinyin = "Jiàoyù bāngfú bāngzhù xǔduō pínkùn jiātíng gǎishàn le shēnghuó",
        targetTranslation = "Bantuan pendidikan menolong banyak keluarga miskin memperbaiki hidup.",
        correctAnswer = "Bantuan pendidikan menolong banyak keluarga miskin memperbaiki hidup.",
        audioToSpeak = "教育帮扶帮助许多贫困家庭改善了生活",
        options = listOf(
            "Bantuan pendidikan menolong banyak keluarga miskin memperbaiki hidup.",
            "Perusahaan setiap bulan memberi tunjangan transport dan makan.",
            "Gotong royong antartetangga membuat komunitas lebih hangat.",
            "Relawan menolong seekor kucing liar yang terluka."
        )
    ),

    Exercise(
        id = "u201_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公司 每个 月 都 会 发 交通 和 餐饮 补贴",
        targetPinyin = "Gōngsī měige yuè dōu huì fā jiāotōng hé cānyǐn bǔtiē",
        targetTranslation = "Perusahaan setiap bulan memberi tunjangan transport dan makan.",
        correctAnswer = "Perusahaan setiap bulan memberi tunjangan transport dan makan.",
        illustrationRes = 0,
        audioToSpeak = "公司每个月都会发交通和餐饮补贴",
        options = listOf(
            "Perusahaan setiap bulan memberi tunjangan transport dan makan.",
            "Mempelajari pengetahuan P3K dasar sangat berguna.",
            "Pos pertolongan ini membantu banyak orang yang membutuhkan.",
            "Terima kasih telah membantuku menyelesaikan acara ini."
        )
    ),

    Exercise(
        id = "u201_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bantuan pendidikan menolong banyak keluarga miskin memperbaiki hidup.",
        targetHanzi = "教育 帮扶 帮助 许多 贫困 家庭 改善 了 生活",
        targetPinyin = "Jiàoyù bāngfú bāngzhù xǔduō pínkùn jiātíng gǎishàn le shēnghuó",
        wordChips = listOf("了:le", "改善:gǎishàn", "教育:Jiàoyù", "生活:shēnghuó", "帮助:bāngzhù", "家庭:jiātíng", "帮扶:bāngfú", "许多:xǔduō", "贫困:pínkùn"),
        correctAnswer = "教育,帮扶,帮助,许多,贫困,家庭,改善,了,生活",
        illustrationRes = 0,
        audioToSpeak = "教育帮扶帮助许多贫困家庭改善了生活"
    ),

    Exercise(
        id = "u201_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan setiap bulan memberi tunjangan transport dan makan.",
        targetHanzi = "公司 每个 月 都 会 发 交通 和 餐饮 补贴",
        targetPinyin = "Gōngsī měige yuè dōu huì fā jiāotōng hé cānyǐn bǔtiē",
        wordChips = listOf("都:dōu", "发:fā", "和:hé", "餐饮:cānyǐn", "每个:měige", "公司:Gōngsī", "月:yuè", "补贴:bǔtiē", "会:huì", "交通:jiāotōng"),
        correctAnswer = "公司,每个,月,都,会,发,交通,和,餐饮,补贴",
        audioToSpeak = "公司每个月都会发交通和餐饮补贴"
    )
)
