package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 65: Pengetahuan, Pengalaman & Kebijaksanaan - STAGE 2
// =========================================================================

val bab65Stage2Part1Exercises = listOf(
    Exercise(
        id = "u65_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "怀疑",
        targetPinyin = "huáiyí",
        targetTranslation = "meragukan / curiga",
        correctAnswer = "meragukan / curiga",
        audioToSpeak = "怀疑",
        pictureOptions = listOf(
            PictureOption("u65_s2_p1_opt1_1", "meragukan / curiga", "", R.drawable.art_log_question, true),
            PictureOption("u65_s2_p1_opt1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u65_s2_p1_opt1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u65_s2_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u65_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya tidak pernah meragukan ketulusan dan kemampuannya.",
        targetHanzi = "我 从来 没有 怀疑 过 他 的 诚实 和 能力",
        targetPinyin = "Wǒ cónglái méiyǒu huáiyí guo tā de chéngshí hé nénglì",
        wordChips = listOf("我:Wǒ", "从来:cónglái", "没有:méiyǒu", "怀疑:huáiyí", "过:guo", "他:tā", "的:de", "诚实:chéngshí", "和:hé", "能力:nénglì"),
        correctAnswer = "我,从来,没有,怀疑,过,他,的,诚实,和,能力",
        audioToSpeak = "我从来没有怀疑过他的诚实和能力。"
    ),

    Exercise(
        id = "u65_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s2_p1_m3_1", "怀疑", "huáiyí", "meragukan / curiga"),
            MatchPairItem("u65_s2_p1_m3_2", "回忆", "huíyì", "kenangan / mengenang"),
            MatchPairItem("u65_s2_p1_m3_3", "诚实", "chéngshí", "jujur / tulus"),
            MatchPairItem("u65_s2_p1_m3_4", "童年", "tóngnián", "masa kecil")
        )
    ),

    Exercise(
        id = "u65_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meragukan / curiga",
        sentenceWithBlank = "怀疑 (________)",
        targetHanzi = "怀疑",
        targetPinyin = "huáiyí",
        correctAnswer = "huaiyi",
        keyboardKeys = listOf("h", "u", "a", "i", "y", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "怀疑"
    ),

    Exercise(
        id = "u65_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Foto lama ini membangkitkan banyak kenangan indah masa kecil.",
        targetHanzi = "这张 老照片 勾起 了 许多 美好 的 童年 回忆",
        targetPinyin = "Zhèzhāng lǎozhàopiàn gōuqǐ le xǔduō měihǎo de tóngnián huíyì",
        wordChips = listOf("这张:Zhèzhāng", "老照片:lǎozhàopiàn", "勾起:gōuqǐ", "了:le", "许多:xǔduō", "美好:měihǎo", "的:de", "童年:tóngnián", "回忆:huíyì"),
        correctAnswer = "这张,老照片,勾起,了,许多,美好,的,童年,回忆",
        illustrationRes = 0,
        audioToSpeak = "这张老照片勾起了许多美好的童年回忆。"
    ),

    Exercise(
        id = "u65_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大学 时 跟 好友 一起 的 回忆 十分 珍贵 。",
        targetPinyin = "Dàxué shí gēn hǎoyǒu yìqǐ de huíyì shífēn zhēnguì .",
        targetTranslation = "Kenangan masa kuliah bersama sahabat selalu hangat di hati.",
        correctAnswer = "Dàxué shí gēn hǎoyǒu yìqǐ de huíyì shífēn zhēnguì .\n大学 时 跟 好友 一起 的 回忆 十分 珍贵 。",
        options = listOf(
            "Dàxué shí gēn hǎoyǒu yìqǐ de huíyì shífēn zhēnguì .\n大学 时 跟 好友 一起 的 回忆 十分 珍贵 。",
            "Zhōumò shí qù chāoshì gòumǎi de shuǐguǒ shífēn xīnxiān .\n周末 时 去 超市 购买 的 水果 十分 新鲜 。",
            "Xiàtiān shí zài cāochǎng pǎobù de tóngxué shífēn rèqíng .\n夏天 时 在 操场 跑步 的 同学 十分 热情 。"
        ),
        audioToSpeak = "大学时跟好友一起的回忆十分珍贵。"
    ),

    Exercise(
        id = "u65_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "回忆",
        targetPinyin = "huíyì",
        targetTranslation = "kenangan",
        correctAnswer = "kenangan",
        audioToSpeak = "回忆",
        pictureOptions = listOf(
            PictureOption("u65_s2_p1_opt7_1", "kenangan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u65_s2_p1_opt7_2", "pusat belanja", "", R.drawable.art_shop_mall, false),
            PictureOption("u65_s2_p1_opt7_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u65_s2_p1_opt7_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u65_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kenangan / mengenang",
        sentenceWithBlank = "回忆 (________)",
        targetHanzi = "回忆",
        targetPinyin = "huíyì",
        correctAnswer = "huiyi",
        keyboardKeys = listOf("h", "u", "i", "y", "a", "e", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "回忆"
    ),

    Exercise(
        id = "u65_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan mudah meragukan teman tanpa bukti yang jelas.",
        targetHanzi = "没有 证据 时 不要 随便 怀疑 朋友",
        targetPinyin = "Méiyǒu zhèngjù shí búyào suíbiàn huáiyí péngyou",
        wordChips = listOf("没有:Méiyǒu", "证据:zhèngjù", "时:shí", "不要:búyào", "随便:suíbiàn", "怀疑:huáiyí", "朋友:péngyou"),
        correctAnswer = "没有,证据,时,不要,随便,怀疑,朋友",
        audioToSpeak = "没有证据时不要随便怀疑朋友。"
    ),

    Exercise(
        id = "u65_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s2_p1_m10_1", "怀疑", "huáiyí", "meragukan"),
            MatchPairItem("u65_s2_p1_m10_2", "回忆", "huíyì", "kenangan"),
            MatchPairItem("u65_s2_p1_m10_3", "珍贵", "zhēnguì", "berharga"),
            MatchPairItem("u65_s2_p1_m10_4", "证据", "zhèngjù", "bukti")
        )
    )
)

val bab65Stage2Part2Exercises = listOf(
    Exercise(
        id = "u65_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经验",
        targetPinyin = "jīngyàn",
        targetTranslation = "pengalaman",
        correctAnswer = "pengalaman",
        audioToSpeak = "经验",
        pictureOptions = listOf(
            PictureOption("u65_s2_p2_opt1_1", "pengalaman", "", R.drawable.art_work_gentleman, true),
            PictureOption("u65_s2_p2_opt1_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u65_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u65_s2_p2_opt1_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u65_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dokter senior ini memiliki pengalaman klinis yang sangat kaya.",
        targetHanzi = "这位 老 医生 拥有 非常 丰富 的 经验",
        targetPinyin = "Zhèwèi lǎo yīshēng yōngyǒu fēicháng fēngfù de jīngyàn",
        wordChips = listOf("这位:Zhèwèi", "老:lǎo", "医生:yīshēng", "拥有:yōngyǒu", "非常:fēicháng", "丰富:fēngfù", "的:de", "经验:jīngyàn"),
        correctAnswer = "这位,老,医生,拥有,非常,丰富,的,经验",
        audioToSpeak = "这位老医生拥有非常丰富的经验。"
    ),

    Exercise(
        id = "u65_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s2_p2_m3_1", "经验", "jīngyàn", "pengalaman"),
            MatchPairItem("u65_s2_p2_m3_2", "考虑", "kǎolǜ", "mempertimbangkan"),
            MatchPairItem("u65_s2_p2_m3_3", "丰富", "fēngfù", "kaya / melimpah"),
            MatchPairItem("u65_s2_p2_m3_4", "决定", "juédìng", "keputusan")
        )
    ),

    Exercise(
        id = "u65_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengalaman",
        sentenceWithBlank = "经验 (________)",
        targetHanzi = "经验",
        targetPinyin = "jīngyàn",
        correctAnswer = "jingyan",
        keyboardKeys = listOf("j", "i", "n", "g", "y", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "经验"
    ),

    Exercise(
        id = "u65_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Masalah penting ini perlu kita pertimbangkan dengan saksama.",
        targetHanzi = "这件 重要 的 事情 需要 我们 仔细 考虑",
        targetPinyin = "Zhèjiàn zhòngyào de shìqing xūyào wǒmen zǐxì kǎolǜ",
        wordChips = listOf("这件:Zhèjiàn", "重要:zhòngyào", "的:de", "事情:shìqing", "需要:xūyào", "我们:wǒmen", "仔细:zǐxì", "考虑:kǎolǜ"),
        correctAnswer = "这件,重要,的,事情,需要,我们,仔细,考虑",
        illustrationRes = 0,
        audioToSpeak = "这件重要的事情需要我们仔细考虑。"
    ),

    Exercise(
        id = "u65_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "做 决定 之前 应该 多 方面 认真 考虑 。",
        targetPinyin = "Zuò juédìng zhīqián yīnggāi duō fāngmiàn rènzhēn kǎolǜ .",
        targetTranslation = "Sebelum mengambil keputusan hendaknya mempertimbangkan berbagai sisi.",
        correctAnswer = "Zuò juédìng zhīqián yīnggāi duō fāngmiàn rènzhēn kǎolǜ .\n做 决定 之前 应该 多 方面 认真 考虑 。",
        options = listOf(
            "Zuò juédìng zhīqián yīnggāi duō fāngmiàn rènzhēn kǎolǜ .\n做 决定 之前 应该 多 方面 认真 考虑 。",
            "Qù lǚyóu zhīqián yīnggāi tíqián yùdìng jiǔdiàn fángjiān .\n去 旅游 之前 应该 提前 预订 酒店 房间 。",
            "Chī wǎnfàn zhīqián yīnggāi xiān qù chúfáng xǐjìng shuāngshǒu .\n吃 晚饭 之前 应该 先 去 厨房 洗净 双手 。"
        ),
        audioToSpeak = "做决定之前应该多方面认真考虑。"
    ),

    Exercise(
        id = "u65_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "考虑",
        targetPinyin = "kǎolǜ",
        targetTranslation = "mempertimbangkan",
        correctAnswer = "mempertimbangkan",
        audioToSpeak = "考虑",
        pictureOptions = listOf(
            PictureOption("u65_s2_p2_opt7_1", "mempertimbangkan", "", R.drawable.art_edu_study, true),
            PictureOption("u65_s2_p2_opt7_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u65_s2_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u65_s2_p2_opt7_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u65_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempertimbangkan",
        sentenceWithBlank = "考虑 (________)",
        targetHanzi = "考虑",
        targetPinyin = "kǎolǜ",
        correctAnswer = "kaolv",
        keyboardKeys = listOf("k", "a", "o", "l", "v", "e", "i", "u", "b", "d", "g", "h"),
        audioToSpeak = "考虑"
    ),

    Exercise(
        id = "u65_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami sering saling berbagi pengalaman belajar bahasa Mandarin.",
        targetHanzi = "我们 经常 互相 分享 学习 汉语 的 经验",
        targetPinyin = "Wǒmen jīngcháng hùxiāng fēnxiǎng xuéxí Hànyǔ de jīngyàn",
        wordChips = listOf("我们:Wǒmen", "经常:jīngcháng", "互相:hùxiāng", "分享:fēnxiǎng", "学习:xuéxí", "汉语:Hànyǔ", "的:de", "经验:jīngyàn"),
        correctAnswer = "我们,经常,互相,分享,学习,汉语,的,经验",
        audioToSpeak = "我们经常互相分享学习汉语的经验。"
    ),

    Exercise(
        id = "u65_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u65_s2_p2_m10_1", "怀疑", "huáiyí", "meragukan"),
            MatchPairItem("u65_s2_p2_m10_2", "回忆", "huíyì", "kenangan"),
            MatchPairItem("u65_s2_p2_m10_3", "经验", "jīngyàn", "pengalaman"),
            MatchPairItem("u65_s2_p2_m10_4", "考虑", "kǎolǜ", "mempertimbangkan")
        )
    )
)
