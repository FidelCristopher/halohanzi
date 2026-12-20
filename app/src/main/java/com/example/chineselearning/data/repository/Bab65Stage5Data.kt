package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 65: Pengetahuan, Pengalaman & Kebijaksanaan - STAGE 5
// =========================================================================

val bab65Stage5Part1Exercises = listOf(
    Exercise(
        id = "u65_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原因",
        targetPinyin = "yuányīn",
        targetTranslation = "sebab / alasan",
        correctAnswer = "sebab / alasan",
        audioToSpeak = "原因",
        pictureOptions = listOf(
            PictureOption("u65_s5_p1_opt1_1", "sebab / alasan", "", R.drawable.art_log_question, true),
            PictureOption("u65_s5_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u65_s5_p1_opt1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u65_s5_p1_opt1_4", "kereta", "", R.drawable.art_trans_train, false)
        )
    ),

    Exercise(
        id = "u65_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita harus menemukan sebab utama terjadinya kesalahan ini.",
        targetHanzi = "我们 必须 找出 发生 这个 错误 的 主要 原因",
        targetPinyin = "Wǒmen bìxū zhǎochū fāshēng zhège cuòwù de zhǔyào yuányīn",
        wordChips = listOf("我们:Wǒmen", "必须:bìxū", "找出:zhǎochū", "发生:fāshēng", "这个:zhège", "错误:cuòwù", "的:de", "主要:zhǔyào", "原因:yuányīn"),
        correctAnswer = "我们,必须,找出,发生,这个,错误,的,主要,原因",
        audioToSpeak = "我们必须找出发生这个错误的主要原因。"
    ),

    Exercise(
        id = "u65_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s5_p1_m3_1", "原因", "yuányīn", "sebab / alasan"),
            MatchPairItem("u65_s5_p1_m3_2", "知识", "zhīshi", "pengetahuan"),
            MatchPairItem("u65_s5_p1_m3_3", "错误", "cuòwù", "kesalahan"),
            MatchPairItem("u65_s5_p1_m3_4", "积累", "jīlěi", "mengakumulasi")
        )
    ),

    Exercise(
        id = "u65_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebab / alasan",
        sentenceWithBlank = "原因 (________)",
        targetHanzi = "原因",
        targetPinyin = "yuányīn",
        correctAnswer = "yuanyin",
        keyboardKeys = listOf("y", "u", "a", "n", "i", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "原因"
    ),

    Exercise(
        id = "u65_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak membaca buku bermanfaat dapat memperkaya pengetahuan kita.",
        targetHanzi = "多 读 好书 可以 不断 丰富 我们 的 知识",
        targetPinyin = "Duō dú hǎoshū kěyǐ búduàn fēngfù wǒmen de zhīshi",
        wordChips = listOf("多:Duō", "读:dú", "好书:hǎoshū", "可以:kěyǐ", "不断:búduàn", "丰富:fēngfù", "我们:wǒmen", "的:de", "知识:zhīshi"),
        correctAnswer = "多,读,好书,可以,不断,丰富,我们,的,知识",
        illustrationRes = 0,
        audioToSpeak = "多读好书可以不断丰富我们的知识。"
    ),

    Exercise(
        id = "u65_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "知识 不仅 来自 书本 ， 而且 来自 实践 经验 。",
        targetPinyin = "Zhīshi bùjǐn láizì shūběn , érqiě láizì shíjiàn jīngyàn .",
        targetTranslation = "Pengetahuan bukan hanya dari buku, melainkan juga dari praktik.",
        correctAnswer = "Zhīshi bùjǐn láizì shūběn , érqiě láizì shíjiàn jīngyàn .\n知识 不仅 来自 书本 ， 而且 来自 实践 经验 。",
        options = listOf(
            "Zhīshi bùjǐn láizì shūběn , érqiě láizì shíjiàn jīngyàn .\n知识 不仅 来自 书本 ， 而且 来自 实践 经验 。",
            "Péngyou bùjǐn láizì xuéxiào , érqiě láizì shèqū huódòng .\n朋友 不仅 来自 学校 ， 而且 来自 社区 活动 。",
            "Shuǐguǒ bùjǐn yánsè piàoliang , érqiě wèidào fēicháng xiāngtián .\n水果 不仅 颜色 漂亮 ， 而且 味道 非常 香甜 。"
        ),
        audioToSpeak = "知识不仅来自书本，而且来自实践经验。"
    ),

    Exercise(
        id = "u65_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "知识",
        targetPinyin = "zhīshi",
        targetTranslation = "pengetahuan",
        correctAnswer = "pengetahuan",
        audioToSpeak = "知识",
        pictureOptions = listOf(
            PictureOption("u65_s5_p1_opt7_1", "pengetahuan", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u65_s5_p1_opt7_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u65_s5_p1_opt7_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u65_s5_p1_opt7_4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u65_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengetahuan",
        sentenceWithBlank = "知识 (________)",
        targetHanzi = "知识",
        targetPinyin = "zhīshi",
        correctAnswer = "zhishi",
        keyboardKeys = listOf("z", "h", "i", "s", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "知识"
    ),

    Exercise(
        id = "u65_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Alasan dia sukses adalah kerja keras dan kegigihan.",
        targetHanzi = "她 成功 的 原因 是 勤奋 学习 和 坚持",
        targetPinyin = "Tā chénggōng de yuányīn shì qínfèn xuéxí hé jiānchí",
        wordChips = listOf("她:Tā", "成功:chénggōng", "的:de", "原因:yuányīn", "是:shì", "勤奋:qínfèn", "学习:xuéxí", "和:hé", "坚持:jiānchí"),
        correctAnswer = "她,成功,的,原因,是,勤奋,学习,和,坚持",
        audioToSpeak = "她成功的原因是勤奋学习和坚持。"
    ),

    Exercise(
        id = "u65_s5_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s5_p1_m10_1", "原因", "yuányīn", "sebab / alasan"),
            MatchPairItem("u65_s5_p1_m10_2", "知识", "zhīshi", "pengetahuan"),
            MatchPairItem("u65_s5_p1_m10_3", "实践", "shíjiàn", "praktik"),
            MatchPairItem("u65_s5_p1_m10_4", "勤奋", "qínfèn", "rajin / tekun")
        )
    )
)

val bab65Stage5Part2Exercises = listOf(
    Exercise(
        id = "u65_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "只好",
        targetPinyin = "zhǐhǎo",
        targetTranslation = "terpaksa / mau tak mau",
        correctAnswer = "terpaksa / mau tak mau",
        audioToSpeak = "只好",
        pictureOptions = listOf(
            PictureOption("u65_s5_p2_opt1_1", "terpaksa / mau tak mau", "", R.drawable.art_weather_rain, true),
            PictureOption("u65_s5_p2_opt1_2", "anak laki-laki", "", R.drawable.art_child_boy, false),
            PictureOption("u65_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u65_s5_p2_opt1_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u65_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di luar turun hujan deras, kami terpaksa tinggal di rumah.",
        targetHanzi = "外面 下 大雨 了 我们 只好 待 在 家里",
        targetPinyin = "Wàimiàn xià dàyǔ le wǒmen zhǐhǎo dāi zài jiālǐ",
        wordChips = listOf("外面:Wàimiàn", "下:xià", "大雨:dàyǔ", "了:le", "我们:wǒmen", "只好:zhǐhǎo", "待:dāi", "在:zài", "家里:jiālǐ"),
        correctAnswer = "外面,下,大雨,了,我们,只好,待,在,家里",
        audioToSpeak = "外面下大雨了，我们只好待在家里。"
    ),

    Exercise(
        id = "u65_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s5_p2_m3_1", "只好", "zhǐhǎo", "terpaksa"),
            MatchPairItem("u65_s5_p2_m3_2", "主意", "zhǔyi", "ide / rencana"),
            MatchPairItem("u65_s5_p2_m3_3", "办法", "bànfǎ", "cara / solusi"),
            MatchPairItem("u65_s5_p2_m3_4", "赞成", "zànchéng", "setuju / mendukung")
        )
    ),

    Exercise(
        id = "u65_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terpaksa / mau tak mau",
        sentenceWithBlank = "只好 (________)",
        targetHanzi = "只好",
        targetPinyin = "zhǐhǎo",
        correctAnswer = "zhihao",
        keyboardKeys = listOf("z", "h", "i", "a", "o", "e", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "只好"
    ),

    Exercise(
        id = "u65_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ide bagus yang kamu usulkan disetujui oleh semua teman.",
        targetHanzi = "你 想出 的 好 主意 得到 了 大家 赞成",
        targetPinyin = "Nǐ xiǎngchū de hǎo zhǔyi dédào le dàjiā zànchéng",
        wordChips = listOf("你:Nǐ", "想出:xiǎngchū", "的:de", "好:hǎo", "主意:zhǔyi", "得到:dédào", "了:le", "大家:dàjiā", "赞成:zànchéng"),
        correctAnswer = "你,想出,的,好,主意,得到,了,大家,赞成",
        illustrationRes = 0,
        audioToSpeak = "你想出的好主意得到了大家赞成。"
    ),

    Exercise(
        id = "u65_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 一起 去 图书馆 复习 是 个 好 主意 ！",
        targetPinyin = "Zhōumò yìqǐ qù túshūguǎn fùxí shì ge hǎo zhǔyi !",
        targetTranslation = "Pergi belajar bersama di perpustakaan akhir pekan ini ide bagus!",
        correctAnswer = "Zhōumò yìqǐ qù túshūguǎn fùxí shì ge hǎo zhǔyi !\n周末 一起 去 图书馆 复习 是 个 好 主意 ！",
        options = listOf(
            "Zhōumò yìqǐ qù túshūguǎn fùxí shì ge hǎo zhǔyi !\n周末 一起 去 图书馆 复习 是 个 好 主意 ！",
            "Zhōumò yìqǐ qù fànguǎn chīfàn shì jiàn xiǎo shìqing !\n周末 一起 去 饭馆 吃饭 是 件 小 事情 ！",
            "Zhōumò yìqǐ qù shāngchǎng gòuwù shì zhǒng lǎo xíguàn !\n周末 一起 去 商场 购物 是 种 老 习惯 ！"
        ),
        audioToSpeak = "周末一起去图书馆复习是个好主意！"
    ),

    Exercise(
        id = "u65_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主意",
        targetPinyin = "zhǔyi",
        targetTranslation = "ide / rencana",
        correctAnswer = "ide / rencana",
        audioToSpeak = "主意",
        pictureOptions = listOf(
            PictureOption("u65_s5_p2_opt7_1", "ide / rencana", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u65_s5_p2_opt7_2", "ruang kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u65_s5_p2_opt7_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u65_s5_p2_opt7_4", "pasangan", "", R.drawable.art_rel_couple, false)
        )
    ),

    Exercise(
        id = "u65_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ide / rencana",
        sentenceWithBlank = "主意 (________)",
        targetHanzi = "主意",
        targetPinyin = "zhǔyi",
        correctAnswer = "zhuyi",
        keyboardKeys = listOf("z", "h", "u", "y", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "主意"
    ),

    Exercise(
        id = "u65_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tiket kereta sudah habis, saya terpaksa berangkat besok pagi.",
        targetHanzi = "车票 已经 卖完 我 只好 明天 早上 出发",
        targetPinyin = "Chēpiào yǐjīng màiwán wǒ zhǐhǎo míngtiān zǎoshang chūfā",
        wordChips = listOf("车票:Chēpiào", "已经:yǐjīng", "卖完:màiwán", "我:wǒ", "只好:zhǐhǎo", "明天:míngtiān", "早上:zǎoshang", "出发:chūfā"),
        correctAnswer = "车票,已经,卖完,我,只好,明天,早上,出发",
        audioToSpeak = "车票已经卖完，我只好明天早上出发。"
    ),

    Exercise(
        id = "u65_s5_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s5_p2_m10_1", "原因", "yuányīn", "sebab / alasan"),
            MatchPairItem("u65_s5_p2_m10_2", "知识", "zhīshi", "pengetahuan"),
            MatchPairItem("u65_s5_p2_m10_3", "只好", "zhǐhǎo", "terpaksa"),
            MatchPairItem("u65_s5_p2_m10_4", "主意", "zhǔyi", "ide / rencana")
        )
    )
)
