package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 64: Keterampilan, Bakat & Pertumbuhan Diri - STAGE 2
// =========================================================================

val bab64Stage2Part1Exercises = listOf(
    Exercise(
        id = "u64_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家乡",
        targetPinyin = "jiāxiāng",
        targetTranslation = "kampung halaman",
        correctAnswer = "kampung halaman",
        audioToSpeak = "家乡",
        pictureOptions = listOf(
            PictureOption("u64_s2_p1_opt1_1", "kampung halaman", "", R.drawable.art_fam_home, true),
            PictureOption("u64_s2_p1_opt1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u64_s2_p1_opt1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u64_s2_p1_opt1_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u64_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemandangan musim semi di kampung halaman saya indah sekali.",
        targetHanzi = "我 家乡 春天 的 风景 美丽 极了",
        targetPinyin = "Wǒ jiāxiāng chūntiān de fēngjǐng měilì jíle",
        wordChips = listOf("我:Wǒ", "家乡:jiāxiāng", "春天:chūntiān", "的:de", "风景:fēngjǐng", "美丽:měilì", "极了:jíle"),
        correctAnswer = "我,家乡,春天,的,风景,美丽,极了",
        audioToSpeak = "我家乡春天的风景美丽极了。"
    ),

    Exercise(
        id = "u64_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s2_p1_m3_1", "家乡", "jiāxiāng", "kampung halaman"),
            MatchPairItem("u64_s2_p1_m3_2", "理想", "lǐxiǎng", "cita-cita / ideal"),
            MatchPairItem("u64_s2_p1_m3_3", "风景", "fēngjǐng", "pemandangan"),
            MatchPairItem("u64_s2_p1_m3_4", "变化", "biànhuà", "perubahan")
        )
    ),

    Exercise(
        id = "u64_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kampung halaman",
        sentenceWithBlank = "家乡 (________)",
        targetHanzi = "家乡",
        targetPinyin = "jiāxiāng",
        correctAnswer = "jiaxiang",
        keyboardKeys = listOf("j", "i", "a", "x", "n", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "家乡"
    ),

    Exercise(
        id = "u64_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap anak muda hendaknya memiliki cita-cita luhur sendiri.",
        targetHanzi = "每个 年轻人 都 应该 有 自己 的 理想",
        targetPinyin = "Měige niánqīngrén dōu yīnggāi yǒu zìjǐ de lǐxiǎng",
        wordChips = listOf("每个:Měige", "年轻人:niánqīngrén", "都:dōu", "应该:yīnggāi", "有:yǒu", "自己:zìjǐ", "的:de", "理想:lǐxiǎng"),
        correctAnswer = "每个,年轻人,都,应该,有,自己,的,理想",
        illustrationRes = 0,
        audioToSpeak = "每个年轻人都应该有自己的理想。"
    ),

    Exercise(
        id = "u64_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "毕业 后 她 找到 了 一份 非常 理想 的 工作 。",
        targetPinyin = "Bìyè hòu tā zhǎodào le yífèn fēicháng lǐxiǎng de gōngzuò .",
        targetTranslation = "Dia menemukan pekerjaan yang sangat ideal setelah lulus.",
        correctAnswer = "Bìyè hòu tā zhǎodào le yífèn fēicháng lǐxiǎng de gōngzuò .\n毕业 后 她 找到 了 一份 非常 理想 的 工作 。",
        options = listOf(
            "Bìyè hòu tā zhǎodào le yífèn fēicháng lǐxiǎng de gōngzuò .\n毕业 后 她 找到 了 一份 非常 理想 的 工作 。",
            "Fàngjià hòu tā gòumǎi le yíjiàn fēicháng nuǎnhuo de wàitào .\n放假 后 她 购买 了 一件 非常 暖和 的 外套 。",
            "Xiàkè hòu tā jièdào le yìběn fēicháng yǒuqù de xiǎoshuō .\n下课 后 她 借到 了 一本 非常 有趣 的 小说 。"
        ),
        audioToSpeak = "毕业后她找到了一份非常理想的工作。"
    ),

    Exercise(
        id = "u64_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "理想",
        targetPinyin = "lǐxiǎng",
        targetTranslation = "cita-cita / ideal",
        correctAnswer = "cita-cita / ideal",
        audioToSpeak = "理想",
        pictureOptions = listOf(
            PictureOption("u64_s2_p1_opt7_1", "cita-cita / ideal", "", R.drawable.art_edu_study, true),
            PictureOption("u64_s2_p1_opt7_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u64_s2_p1_opt7_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u64_s2_p1_opt7_4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),

    Exercise(
        id = "u64_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cita-cita / ideal",
        sentenceWithBlank = "理想 (________)",
        targetHanzi = "理想",
        targetPinyin = "lǐxiǎng",
        correctAnswer = "lixiang",
        keyboardKeys = listOf("l", "i", "x", "a", "n", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "理想"
    ),

    Exercise(
        id = "u64_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Beberapa tahun terakhir kampung halaman berkembang sangat pesat.",
        targetHanzi = "近 几年 我 家乡 的 变化 非常 大",
        targetPinyin = "Jìn jǐnián wǒ jiāxiāng de biànhuà fēicháng dà",
        wordChips = listOf("近:Jìn", "几年:jǐnián", "我:wǒ", "家乡:jiāxiāng", "的:de", "变化:biànhuà", "非常:fēicháng", "大:dà"),
        correctAnswer = "近,几年,我,家乡,的,变化,非常,大",
        audioToSpeak = "近几年我家乡的变化非常大。"
    ),

    Exercise(
        id = "u64_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s2_p1_m10_1", "家乡", "jiāxiāng", "kampung halaman"),
            MatchPairItem("u64_s2_p1_m10_2", "理想", "lǐxiǎng", "cita-cita / ideal"),
            MatchPairItem("u64_s2_p1_m10_3", "年轻", "niánqīng", "muda"),
            MatchPairItem("u64_s2_p1_m10_4", "工作", "gōngzuò", "pekerjaan")
        )
    )
)

val bab64Stage2Part2Exercises = listOf(
    Exercise(
        id = "u64_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "梦",
        targetPinyin = "mèng",
        targetTranslation = "mimpi",
        correctAnswer = "mimpi",
        audioToSpeak = "梦",
        pictureOptions = listOf(
            PictureOption("u64_s2_p2_opt1_1", "mimpi", "", R.drawable.art_action_sleep, true),
            PictureOption("u64_s2_p2_opt1_2", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u64_s2_p2_opt1_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u64_s2_p2_opt1_4", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u64_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semalam saya bermimpi sebuah mimpi yang sangat indah.",
        targetHanzi = "昨晚 我 做 了 一个 非常 美好 的 梦",
        targetPinyin = "Zuówǎn wǒ zuò le yíge fēicháng měihǎo de mèng",
        wordChips = listOf("昨晚:Zuówǎn", "我:wǒ", "做:zuò", "了:le", "一个:yíge", "非常:fēicháng", "美好:měihǎo", "的:de", "梦:mèng"),
        correctAnswer = "昨晚,我,做,了,一个,非常,美好,的,梦",
        audioToSpeak = "昨晚我做了一个非常美好的梦。"
    ),

    Exercise(
        id = "u64_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s2_p2_m3_1", "梦", "mèng", "mimpi"),
            MatchPairItem("u64_s2_p2_m3_2", "梦想", "mèngxiǎng", "impian / bermimpi"),
            MatchPairItem("u64_s2_p2_m3_3", "实现", "shíxiàn", "mewujudkan"),
            MatchPairItem("u64_s2_p2_m3_4", "坚持", "jiānchí", "bertahan / konsisten")
        )
    ),

    Exercise(
        id = "u64_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mimpi",
        sentenceWithBlank = "梦 (________)",
        targetHanzi = "梦",
        targetPinyin = "mèng",
        correctAnswer = "meng",
        keyboardKeys = listOf("m", "e", "n", "g", "a", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "梦"
    ),

    Exercise(
        id = "u64_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Asalkan kita terus berjuang pasti bisa mewujudkan impian.",
        targetHanzi = "只要 我们 坚持 下去 就 一定 能 实现 梦想",
        targetPinyin = "Zhǐyào wǒmen jiānchí xiàqù jiù yídìng néng shíxiàn mèngxiǎng",
        wordChips = listOf("只要:Zhǐyào", "我们:wǒmen", "坚持:jiānchí", "下去:xiàqù", "就:jiù", "一定:yídìng", "能:néng", "实现:shíxiàn", "梦想:mèngxiǎng"),
        correctAnswer = "只要,我们,坚持,下去,就,一定,能,实现,梦想",
        illustrationRes = 0,
        audioToSpeak = "只要我们坚持下去，就一定能实现梦想。"
    ),

    Exercise(
        id = "u64_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 最大 的 梦想 就是 去 世界各地 留学 交流 。",
        targetPinyin = "Tā zuìdà de mèngxiǎng jiùshì qù shìjiègèdì liúxué jiāoliú .",
        targetTranslation = "Impian terbesarnya adalah berkeliling belajar ke seluruh dunia.",
        correctAnswer = "Tā zuìdà de mèngxiǎng jiùshì qù shìjiègèdì liúxué jiāoliú .\n她 最大 的 梦想 就是 去 世界各地 留学 交流 。",
        options = listOf(
            "Tā zuìdà de mèngxiǎng jiùshì qù shìjiègèdì liúxué jiāoliú .\n她 最大 的 梦想 就是 去 世界各地 留学 交流 。",
            "Tā zuìdà de àihào jiùshì zài zhōumò hōngbèi xiāngtián miànbāo .\n她 最大 的 爱好 就是 在 周末 烘焙 香甜 面包 。",
            "Tā zuìdà de kuàilè jiùshì měitiān bàngwǎn péibàn jiārén sànbù .\n她 最大 的 快乐 就是 每天 傍晚 陪伴 家人 散步 。"
        ),
        audioToSpeak = "她最大的梦想就是去世界各地留学交流。"
    ),

    Exercise(
        id = "u64_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "梦想",
        targetPinyin = "mèngxiǎng",
        targetTranslation = "impian",
        correctAnswer = "impian",
        audioToSpeak = "梦想",
        pictureOptions = listOf(
            PictureOption("u64_s2_p2_opt7_1", "impian", "", R.drawable.art_hobby_painting, true),
            PictureOption("u64_s2_p2_opt7_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u64_s2_p2_opt7_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u64_s2_p2_opt7_4", "panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u64_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "impian / bermimpi",
        sentenceWithBlank = "梦想 (________)",
        targetHanzi = "梦想",
        targetPinyin = "mèngxiǎng",
        correctAnswer = "mengxiang",
        keyboardKeys = listOf("m", "e", "n", "g", "x", "i", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "梦想"
    ),

    Exercise(
        id = "u64_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan pernah menyerah pada impian indah di hatimu.",
        targetHanzi = "千万 不要 放弃 心中 美好 的 梦想",
        targetPinyin = "Qiānwàn búyào fàngqì xīnzhōng měihǎo de mèngxiǎng",
        wordChips = listOf("千万:Qiānwàn", "不要:búyào", "放弃:fàngqì", "心中:xīnzhōng", "美好:měihǎo", "的:de", "梦想:mèngxiǎng"),
        correctAnswer = "千万,不要,放弃,心中,美好,的,梦想",
        audioToSpeak = "千万不要放弃心中美好的梦想。"
    ),

    Exercise(
        id = "u64_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u64_s2_p2_m10_1", "家乡", "jiāxiāng", "kampung halaman"),
            MatchPairItem("u64_s2_p2_m10_2", "理想", "lǐxiǎng", "cita-cita / ideal"),
            MatchPairItem("u64_s2_p2_m10_3", "梦", "mèng", "mimpi"),
            MatchPairItem("u64_s2_p2_m10_4", "梦想", "mèngxiǎng", "impian")
        )
    )
)
