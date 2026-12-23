package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 109 (NEW HSK 5) - STAGE 4: Watak, Kepribadian & Integritas Moral
// =========================================================================

val bab109Stage4Part1Exercises = listOf(
    Exercise(
        id = "u109_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "深厚",
        targetPinyin = "shēnhòu",
        targetTranslation = "mendalam / erat",
        correctAnswer = "mendalam / erat",
        audioToSpeak = "深厚",
        pictureOptions = listOf(
            PictureOption("u109_s4_p1_o1_1", "mendalam / erat", "", R.drawable.art_two_friends, true),
            PictureOption("u109_s4_p1_o1_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u109_s4_p1_o1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u109_s4_p1_o1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u109_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedua sahabat itu menjalin persahabatan yang sangat mendalam.",
        targetHanzi = "两位 老朋友 之间 有 着 深厚 的 友谊",
        targetPinyin = "Liǎngwèi lǎopéngyou zhījiān yǒu zhe shēnhòu de yǒuyì",
        wordChips = listOf("两位:Liǎngwèi", "老朋友:lǎopéngyou", "之间:zhījiān", "有:yǒu", "着:zhe", "深厚:shēnhòu", "的:de", "友谊:yǒuyì"),
        correctAnswer = "两位,老朋友,之间,有,着,深厚,的,友谊",
        audioToSpeak = "两位老朋友之间有着深厚的友谊。"
    ),

    Exercise(
        id = "u109_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s4_p1_m1_1", "深厚", "shēnhòu", "mendalam / erat"),
            MatchPairItem("u109_s4_p1_m1_2", "实用", "shíyòng", "praktis / berguna"),
            MatchPairItem("u109_s4_p1_m1_3", "友谊", "yǒuyì", "persahabatan"),
            MatchPairItem("u109_s4_p1_m1_4", "词典", "cídiǎn", "kamus")
        )
    ),

    Exercise(
        id = "u109_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendalam / erat",
        sentenceWithBlank = "深厚 (________)",
        targetHanzi = "深厚",
        targetPinyin = "shēnhòu",
        correctAnswer = "shenhou",
        keyboardKeys = listOf("s", "h", "e", "n", "o", "u", "a", "i", "b", "d", "g", "j"),
        audioToSpeak = "深厚"
    ),

    Exercise(
        id = "u109_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamus elektronik ini berukuran kecil namun sangat praktis.",
        targetHanzi = "这 本 电子 词典 小巧 又 非常 实用",
        targetPinyin = "Zhè běn diànzǐ cídiǎn xiǎoqiǎo yòu fēicháng shíyòng",
        wordChips = listOf("这:Zhè", "本:běn", "电子:diànzǐ", "词典:cídiǎn", "小巧:xiǎoqiǎo", "又:yòu", "非常:fēicháng", "实用:shíyòng"),
        correctAnswer = "这,本,电子,词典,小巧,又,非常,实用",
        illustrationRes = 0,
        audioToSpeak = "这本电子词典小巧又非常实用。"
    ),

    Exercise(
        id = "u109_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 分享 的 学习 建议 非常 实用",
        targetPinyin = "Lǎoshī fēnxiǎng de xuéxí jiànyì fēicháng shíyòng",
        targetTranslation = "Saran belajar dari guru ini sangat praktis dan mudah diterapkan.",
        correctAnswer = "Lǎoshī fēnxiǎng de xuéxí jiànyì fēicháng shíyòng\n老师 分享 的 学习 建议 非常 实用",
        options = listOf(
            "Lǎoshī fēnxiǎng de xuéxí jiànyì fēicháng shíyòng\n老师 分享 的 学习 建议 非常 实用",
            "Yīnwèi tiānqì fēicháng qínglǎng dàjiā juédìng qù páshān\n因为 天气 非常 晴朗 大家 决定 去 爬山",
            "Měitiān zǎoshang yéye dōu zài gōngyuán lǐ liàn tàijí\n每天 早上 爷爷 都 在 公园 里 练 太极"
        ),
        audioToSpeak = "老师分享的学习建议非常实用。"
    ),

    Exercise(
        id = "u109_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "实用",
        targetPinyin = "shíyòng",
        targetTranslation = "praktis / berguna",
        correctAnswer = "praktis / berguna",
        audioToSpeak = "实用",
        pictureOptions = listOf(
            PictureOption("u109_s4_p1_o7_1", "praktis / berguna", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u109_s4_p1_o7_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u109_s4_p1_o7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u109_s4_p1_o7_4", "cuaca panas", "", R.drawable.art_weather_hot, false)
        )
    ),

    Exercise(
        id = "u109_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "praktis / berguna",
        sentenceWithBlank = "实用 (________)",
        targetHanzi = "实用",
        targetPinyin = "shíyòng",
        correctAnswer = "shiyong",
        keyboardKeys = listOf("s", "h", "i", "y", "o", "n", "g", "a", "e", "u", "b", "d"),
        audioToSpeak = "实用"
    ),

    Exercise(
        id = "u109_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kota kuno ini memiliki warisan budaya yang sangat mendalam.",
        targetHanzi = "这座 古城 拥有 深厚 的 历史 文化 底蕴",
        targetPinyin = "Zhèzuò gǔchéng yōngyǒu shēnhòu de lìshǐ wénhuà dǐyùn",
        wordChips = listOf("这座:Zhèzuò", "古城:gǔchéng", "拥有:yōngyǒu", "深厚:shēnhòu", "的:de", "历史:lìshǐ", "文化:wénhuà", "底蕴:dǐyùn"),
        correctAnswer = "这座,古城,拥有,深厚,的,历史,文化,底蕴",
        audioToSpeak = "这座古城拥有深厚的历史文化底蕴。"
    ),

    Exercise(
        id = "u109_s4_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s4_p1_m2_1", "深厚", "shēnhòu", "mendalam"),
            MatchPairItem("u109_s4_p1_m2_2", "实用", "shíyòng", "fungsional praktis"),
            MatchPairItem("u109_s4_p1_m2_3", "建议", "jiànyì", "saran"),
            MatchPairItem("u109_s4_p1_m2_4", "文化", "wénhuà", "budaya")
        )
    )
)

val bab109Stage4Part2Exercises = listOf(
    Exercise(
        id = "u109_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "完善",
        targetPinyin = "wánshàn",
        targetTranslation = "menyempurnakan",
        correctAnswer = "menyempurnakan",
        audioToSpeak = "完善",
        pictureOptions = listOf(
            PictureOption("u109_s4_p2_o1_1", "menyempurnakan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u109_s4_p2_o1_2", "tas jinjing", "", R.drawable.art_cloth_bag, false),
            PictureOption("u109_s4_p2_o1_3", "kalender", "", R.drawable.art_calendar_clock, false),
            PictureOption("u109_s4_p2_o1_4", "hujan deras", "", R.drawable.art_weather_rain, false)
        )
    ),

    Exercise(
        id = "u109_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kita perlu terus menyempurnakan rancangan proyek sebelum dijalankan.",
        targetHanzi = "实施 之前 我们 要 不断 完善 方案",
        targetPinyin = "Shíshī zhīqián wǒmen yào búduàn wánshàn fāng'àn",
        wordChips = listOf("实施:Shíshī", "之前:zhīqián", "我们:wǒmen", "要:yào", "不断:búduàn", "完善:wánshàn", "方案:fāng'àn"),
        correctAnswer = "实施,之前,我们,要,不断,完善,方案",
        audioToSpeak = "实施之前，我们要不断完善方案。"
    ),

    Exercise(
        id = "u109_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s4_p2_m1_1", "完善", "wánshàn", "menyempurnakan"),
            MatchPairItem("u109_s4_p2_m1_2", "虚心", "xūxīn", "rendah hati"),
            MatchPairItem("u109_s4_p2_m1_3", "方案", "fāng'àn", "rencana / proposal"),
            MatchPairItem("u109_s4_p2_m1_4", "请教", "qǐngjiào", "meminta nasihat")
        )
    ),

    Exercise(
        id = "u109_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyempurnakan",
        sentenceWithBlank = "完善 (________)",
        targetHanzi = "完善",
        targetPinyin = "wánshàn",
        correctAnswer = "wanshan",
        keyboardKeys = listOf("w", "a", "n", "s", "h", "e", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "完善"
    ),

    Exercise(
        id = "u109_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Orang yang rendah hati selalu bersedia menerima masukan orang lain.",
        targetHanzi = "虚心 的 人 总是 愿意 接受 别人 的 建议",
        targetPinyin = "Xūxīn de rén zǒngshì yuànyì jiēshòu biérén de jiànyì",
        wordChips = listOf("虚心:Xūxīn", "的:de", "人:rén", "总是:zǒngshì", "愿意:yuànyì", "接受:jiēshòu", "别人:biérén", "的:de", "建议:jiànyì"),
        correctAnswer = "虚心,的,人,总是,愿意,接受,别人,的,建议",
        illustrationRes = 0,
        audioToSpeak = "虚心的人总是愿意接受别人的建议。"
    ),

    Exercise(
        id = "u109_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只有 虚心 学习 才能 取得 更大 的 进步",
        targetPinyin = "Zhǐyǒu xūxīn xuéxí cáinéng qǔdé gèngdà de jìnbù",
        targetTranslation = "Hanya dengan belajar rendah hati kita bisa terus maju pesat.",
        correctAnswer = "Zhǐyǒu xūxīn xuéxí cáinéng qǔdé gèngdà de jìnbù\n只有 虚心 学习 才能 取得 更大 的 进步",
        options = listOf(
            "Zhǐyǒu xūxīn xuéxí cáinéng qǔdé gèngdà de jìnbù\n只有 虚心 学习 才能 取得 更大 的 进步",
            "Jīntiān xiàwǔ tóngxuémen zài cāochǎng dǎ lánqiú\n今天 下午 同学们 在 操场 打 篮球",
            "Zhège zhōumò quánjiā rén dǎsuàn qù hǎibiān dùjià\n这个 周末 全家 人 打算 去 海边 度假"
        ),
        audioToSpeak = "只有虚心学习，才能取得更大的进步。"
    ),

    Exercise(
        id = "u109_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "虚心",
        targetPinyin = "xūxīn",
        targetTranslation = "rendah hati",
        correctAnswer = "rendah hati",
        audioToSpeak = "虚心",
        pictureOptions = listOf(
            PictureOption("u109_s4_p2_o7_1", "rendah hati", "", R.drawable.art_etq_bow, true),
            PictureOption("u109_s4_p2_o7_2", "ujian sekolah", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u109_s4_p2_o7_3", "sekolah", "", R.drawable.art_edu_school, false),
            PictureOption("u109_s4_p2_o7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    Exercise(
        id = "u109_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rendah hati",
        sentenceWithBlank = "虚心 (________)",
        targetHanzi = "虚心",
        targetPinyin = "xūxīn",
        correctAnswer = "xuxin",
        keyboardKeys = listOf("x", "u", "i", "n", "a", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "虚心"
    ),

    Exercise(
        id = "u109_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Fasilitas olahraga di kampus ini sudah sangat lengkap dan sempurna.",
        targetHanzi = "学校 里 的 体育 设施 非常 完善",
        targetPinyin = "Xuéxiào lǐ de tǐyù shèshī fēicháng wánshàn",
        wordChips = listOf("学校:Xuéxiào", "里:lǐ", "的:de", "体育:tǐyù", "设施:shèshī", "非常:fēicháng", "完善:wánshàn"),
        correctAnswer = "学校,里,的,体育,设施,非常,完善",
        audioToSpeak = "学校里的体育设施非常完善。"
    ),

    Exercise(
        id = "u109_s4_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u109_s4_p2_m2_1", "深厚", "shēnhòu", "mendalam"),
            MatchPairItem("u109_s4_p2_m2_2", "实用", "shíyòng", "praktis"),
            MatchPairItem("u109_s4_p2_m2_3", "完善", "wánshàn", "sempurna / lengkap"),
            MatchPairItem("u109_s4_p2_m2_4", "虚心", "xūxīn", "rendah hati")
        )
    )
)
