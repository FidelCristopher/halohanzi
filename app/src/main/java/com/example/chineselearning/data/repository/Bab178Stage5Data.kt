package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab178Stage5Part1Exercises = listOf(
    Exercise(
        id = "u178_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "因素",
        targetPinyin = "yīnsù",
        targetTranslation = "faktor",
        correctAnswer = "faktor",
        audioToSpeak = "因素",
        pictureOptions = listOf(
            PictureOption("u178_s5_p1_opt1_1", "faktor", "", R.drawable.art_edu_study, true),
            PictureOption("u178_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u178_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u178_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u178_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "用途",
        targetPinyin = "yòngtú",
        targetTranslation = "kegunaan / fungsi",
        correctAnswer = "kegunaan / fungsi",
        audioToSpeak = "用途",
        pictureOptions = listOf(
            PictureOption("u178_s5_p1_opt2_1", "kegunaan / fungsi", "", R.drawable.art_etq_gift, true),
            PictureOption("u178_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u178_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u178_s5_p1_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u178_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s5_p1_m3_1", "因素", "yīnsù", "faktor"),
            MatchPairItem("u178_s5_p1_m3_2", "用途", "yòngtú", "kegunaan / fungsi"),
            MatchPairItem("u178_s5_p1_m3_3", "由此", "yóucǐ", "dari sini / oleh karena itu"),
            MatchPairItem("u178_s5_p1_m3_4", "至今", "zhìjīn", "hingga kini")
        )
    ),

    Exercise(
        id = "u178_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "faktor",
        sentenceWithBlank = "因素 (________)",
        targetHanzi = "因素",
        targetPinyin = "yīnsù",
        correctAnswer = "yinsu",
        keyboardKeys = listOf("y", "i", "n", "s", "u", "a", "e", "o", "g", "h", "t", "l"),
        audioToSpeak = "因素"
    ),

    Exercise(
        id = "u178_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kegunaan / fungsi",
        sentenceWithBlank = "用途 (________)",
        targetHanzi = "用途",
        targetPinyin = "yòngtú",
        correctAnswer = "yongtu",
        keyboardKeys = listOf("y", "o", "n", "g", "t", "u", "a", "e", "i", "h", "s", "l"),
        audioToSpeak = "用途"
    ),

    Exercise(
        id = "u178_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "决定 成败 的 因素 有 很多 ， 心态 非常 关键 。",
        targetPinyin = "Juédìng chéngbài de yīnsù yǒu hěnduō , xīntài fēicháng guānjiàn .",
        targetTranslation = "Faktor yang menentukan keberhasilan ada banyak, mentalitas sangatlah kunci.",
        correctAnswer = "Faktor yang menentukan keberhasilan ada banyak, mentalitas sangatlah kunci.",
        audioToSpeak = "决定成败的因素有很多，心态非常关键。",
        options = listOf(
            "Faktor yang menentukan keberhasilan ada banyak, mentalitas sangatlah kunci.",
            "Alat dapur kecil ini punya banyak kegunaan praktis.",
            "Dari sini terlihat bahwa kerja tim sangat penting.",
            "Hingga kini saya masih mengingat nasihat guru itu."
        )
    ),

    Exercise(
        id = "u178_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 种 天然 材料 的 用途 非常 广泛 。",
        targetPinyin = "Zhè zhǒng tiānrán cáiliào de yòngtú fēicháng guǎngfàn .",
        targetTranslation = "Kegunaan bahan alami jenis ini sangat luas.",
        correctAnswer = "Kegunaan bahan alami jenis ini sangat luas.",
        illustrationRes = 0,
        audioToSpeak = "这种天然材料的用途非常广泛。",
        options = listOf(
            "Kegunaan bahan alami jenis ini sangat luas.",
            "Cuaca adalah salah satu faktor utama dalam pertanian.",
            "Dari hal ini dapat disimpulkan bahwa rencana kita tepat.",
            "Jembatan batu tua ini masih dipakai hingga kini."
        )
    ),

    Exercise(
        id = "u178_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat membeli rumah perlu mempertimbangkan faktor transportasi dan harga secara menyeluruh.",
        targetHanzi = "买房 时 需要 综合 考虑 交通 和 价格 等 因素 。",
        targetPinyin = "Mǎifáng shí xūyào zōnghé kǎolǜ jiāotōng hé jiàgé děng yīnsù .",
        wordChips = listOf("买房:Mǎifáng", "时:shí", "需要:xūyào", "综合:zōnghé", "考虑:kǎolǜ", "交通:jiāotōng", "和:hé", "价格:jiàgé", "等:děng", "因素:yīnsù", "。:."),
        correctAnswer = "买房,时,需要,综合,考虑,交通,和,价格,等,因素,。",
        illustrationRes = 0,
        audioToSpeak = "买房时需要综合考虑交通和价格等因素。"
    ),

    Exercise(
        id = "u178_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Permisi, apa kegunaan spesifik dari tombol ini?",
        targetHanzi = "请问 这 个 按钮 的 具体 用途 是 什么 ？",
        targetPinyin = "Qǐngwèn zhè ge ànniǔ de jùtǐ yòngtú shì shénme ?",
        wordChips = listOf("请问:Qǐngwèn", "这:zhè", "个:ge", "按钮:ànniǔ", "的:de", "具体:jùtǐ", "用途:yòngtú", "是:shì", "什么:shénme", "？:?"),
        correctAnswer = "请问,这,个,按钮,的,具体,用途,是,什么,？",
        audioToSpeak = "请问这个按钮的具体用途是什么？"
    ),

    Exercise(
        id = "u178_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keamanan adalah faktor terpenting saat kita memilih produk.",
        targetHanzi = "安全 是 我们 选择 产品 时 最 重要 的 因素 。",
        targetPinyin = "Ānquán shì wǒmen xuǎnzé chǎnpǐn shí zuì zhòngyào de yīnsù .",
        wordChips = listOf("安全:Ānquán", "是:shì", "我们:wǒmen", "选择:xuǎnzé", "产品:chǎnpǐn", "时:shí", "最:zuì", "重要:zhòngyào", "的:de", "因素:yīnsù", "。:."),
        correctAnswer = "安全,是,我们,选择,产品,时,最,重要,的,因素,。",
        audioToSpeak = "安全是我们选择产品时最重要的因素。"
    )
)

val bab178Stage5Part2Exercises = listOf(
    Exercise(
        id = "u178_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "由此",
        targetPinyin = "yóucǐ",
        targetTranslation = "dari sini / oleh karena itu",
        correctAnswer = "dari sini / oleh karena itu",
        audioToSpeak = "由此",
        pictureOptions = listOf(
            PictureOption("u178_s5_p2_opt1_1", "dari sini / oleh karena itu", "", R.drawable.art_pos_right, true),
            PictureOption("u178_s5_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u178_s5_p2_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u178_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u178_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至今",
        targetPinyin = "zhìjīn",
        targetTranslation = "hingga kini",
        correctAnswer = "hingga kini",
        audioToSpeak = "至今",
        pictureOptions = listOf(
            PictureOption("u178_s5_p2_opt2_1", "hingga kini", "", R.drawable.art_calendar_clock, true),
            PictureOption("u178_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u178_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u178_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u178_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u178_s5_p2_m3_1", "因素", "yīnsù", "faktor"),
            MatchPairItem("u178_s5_p2_m3_2", "用途", "yòngtú", "kegunaan / fungsi"),
            MatchPairItem("u178_s5_p2_m3_3", "由此", "yóucǐ", "dari sini / oleh karena itu"),
            MatchPairItem("u178_s5_p2_m3_4", "至今", "zhìjīn", "hingga kini")
        )
    ),

    Exercise(
        id = "u178_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dari sini / oleh karena itu",
        sentenceWithBlank = "由此 (________)",
        targetHanzi = "由此",
        targetPinyin = "yóucǐ",
        correctAnswer = "youci",
        keyboardKeys = listOf("y", "o", "u", "c", "i", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "由此"
    ),

    Exercise(
        id = "u178_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hingga kini",
        sentenceWithBlank = "至今 (________)",
        targetHanzi = "至今",
        targetPinyin = "zhìjīn",
        correctAnswer = "zhijin",
        keyboardKeys = listOf("z", "h", "i", "j", "n", "a", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "至今"
    ),

    Exercise(
        id = "u178_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "由此 可见 ， 提前 做好 准备 多么 重要 。",
        targetPinyin = "Yóucǐ kějiàn , tíqián zuòhǎo zhǔnbèi duōme zhòngyào .",
        targetTranslation = "Dari sini terlihat betapa pentingnya mempersiapkan diri lebih awal.",
        correctAnswer = "Dari sini terlihat betapa pentingnya mempersiapkan diri lebih awal.",
        audioToSpeak = "由此可见，提前做好准备多么重要。",
        options = listOf(
            "Dari sini terlihat betapa pentingnya mempersiapkan diri lebih awal.",
            "Hingga kini tradisi minum teh bersama masih tetap lestari.",
            "Faktor lingkungan berpengaruh besar pada kesehatan.",
            "Kotak penyimpanan ini memiliki berbagai kegunaan."
        )
    ),

    Exercise(
        id = "u178_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "那 次 温暖 的 帮助 ， 我 至今 记忆 犹新 。",
        targetPinyin = "Nà cì wēnnuǎn de bāngzhù , wǒ zhìjīn jìyì yóuxīn .",
        targetTranslation = "Bantuan yang hangat waktu itu hingga kini masih segar dalam ingatan saya.",
        correctAnswer = "Bantuan yang hangat waktu itu hingga kini masih segar dalam ingatan saya.",
        illustrationRes = 0,
        audioToSpeak = "那次温暖的帮助，我至今记忆犹新。",
        options = listOf(
            "Bantuan yang hangat waktu itu hingga kini masih segar dalam ingatan saya.",
            "Oleh karena itu, kami memutuskan menambah jam layanan.",
            "Ada banyak faktor yang memengaruhi harga tiket.",
            "Kegunaan utama aplikasi ini adalah mencatat pengeluaran."
        )
    ),

    Exercise(
        id = "u178_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Biaya tambahan yang timbul dari hal ini ditanggung oleh perusahaan.",
        targetHanzi = "由此 产生 的 额外 费用 由 公司 承担 。",
        targetPinyin = "Yóucǐ chǎnshēng de éwài fèiyòng yóu gōngsī chéngdān .",
        wordChips = listOf("由此:Yóucǐ", "产生:chǎnshēng", "的:de", "额外:éwài", "费用:fèiyòng", "由:yóu", "公司:gōngsī", "承担:chéngdān", "。:."),
        correctAnswer = "由此,产生,的,额外,费用,由,公司,承担,。",
        illustrationRes = 0,
        audioToSpeak = "由此产生的额外费用由公司承担。"
    ),

    Exercise(
        id = "u178_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Toko tua berusia seabad ini sejak berdiri hingga kini usahanya tetap ramai.",
        targetHanzi = "这 家 百年 老店 创立 至今 依然 生意 兴隆 。",
        targetPinyin = "Zhè jiā bǎinián lǎodiàn chuànglì zhìjīn yīrán shēngyi xīnglóng .",
        wordChips = listOf("这:Zhè", "家:jiā", "百年:bǎinián", "老店:lǎodiàn", "创立:chuànglì", "至今:zhìjīn", "依然:yīrán", "生意:shēngyi", "兴隆:xīnglóng", "。:."),
        correctAnswer = "这,家,百年,老店,创立,至今,依然,生意,兴隆,。",
        audioToSpeak = "这家百年老店创立至今依然生意兴隆。"
    ),

    Exercise(
        id = "u178_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya sejak lulus hingga kini terus tinggal di kota ini.",
        targetHanzi = "我 从 毕业 至今 一直 在 这 座 城市 生活 。",
        targetPinyin = "Wǒ cóng bìyè zhìjīn yìzhí zài zhè zuò chéngshì shēnghuó .",
        wordChips = listOf("我:Wǒ", "从:cóng", "毕业:bìyè", "至今:zhìjīn", "一直:yìzhí", "在:zài", "这:zhè", "座:zuò", "城市:chéngshì", "生活:shēnghuó", "。:."),
        correctAnswer = "我,从,毕业,至今,一直,在,这,座,城市,生活,。",
        audioToSpeak = "我从毕业至今一直在这座城市生活。"
    )
)
