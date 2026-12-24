package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 114 (NEW HSK 5) - STAGE 2: Empati, Kepedulian & Dukungan Moral
// =========================================================================

val bab114Stage2Part1Exercises = listOf(
    Exercise(
        id = "u114_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "鼓",
        targetPinyin = "gǔ",
        targetTranslation = "genderang / musik",
        correctAnswer = "genderang / musik",
        audioToSpeak = "鼓",
        pictureOptions = listOf(
            PictureOption("u114_s2_p1_o1_1", "genderang / musik", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u114_s2_p1_o1_2", "minum air", "", R.drawable.art_action_drink, false),
            PictureOption("u114_s2_p1_o1_3", "kursi kayu", "", R.drawable.art_fam_chair, false),
            PictureOption("u114_s2_p1_o1_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u114_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suara genderang perayaan bergema meriah di tengah alun-alun kota.",
        targetHanzi = "广场 上 响起 了 热闹 欢快 的 鼓 声",
        targetPinyin = "Guǎngchǎng shang xiǎngqǐ le rènao huānkuài de gǔ shēng",
        wordChips = listOf("广场:Guǎngchǎng", "上:shang", "响起:xiǎngqǐ", "了:le", "热闹:rènao", "欢快:huānkuài", "的:de", "鼓:gǔ", "声:shēng"),
        correctAnswer = "广场,上,响起,了,热闹,欢快,的,鼓,声",
        audioToSpeak = "广场上响起了热闹欢快的鼓声。"
    ),

    Exercise(
        id = "u114_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s2_p1_m1_1", "鼓", "gǔ", "genderang / dorong"),
            MatchPairItem("u114_s2_p1_m1_2", "关闭", "guānbì", "menutup"),
            MatchPairItem("u114_s2_p1_m1_3", "电脑", "diànnǎo", "komputer"),
            MatchPairItem("u114_s2_p1_m1_4", "勇气", "yǒngqì", "keberanian")
        )
    ),

    Exercise(
        id = "u114_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "genderang / dorong",
        sentenceWithBlank = "鼓 (________)",
        targetHanzi = "鼓",
        targetPinyin = "gǔ",
        correctAnswer = "gu",
        keyboardKeys = listOf("g", "u", "a", "e", "i", "o", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "鼓"
    ),

    Exercise(
        id = "u114_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum meninggalkan kantor, ingat untuk mematikan dan menutup komputer.",
        targetHanzi = "离开 办公室 前 记得 关闭 所有 电脑",
        targetPinyin = "Líkāi bàngōngshì qián jìde guānbì suǒyǒu diànnǎo",
        wordChips = listOf("离开:Líkāi", "办公室:bàngōngshì", "前:qián", "记得:jìde", "关闭:guānbì", "所有:suǒyǒu", "电脑:diànnǎo"),
        correctAnswer = "离开,办公室,前,记得,关闭,所有,电脑",
        illustrationRes = 0,
        audioToSpeak = "离开办公室前，记得关闭所有电脑。"
    ),

    Exercise(
        id = "u114_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "因为 维修 公园 南门 今日 暂时 关闭",
        targetPinyin = "Yīnwèi wéixiū gōngyuán nánmén jīnrì zànshí guānbì",
        targetTranslation = "Karena perbaikan jalur, pintu selatan taman ditutup sementara hari ini.",
        correctAnswer = "Yīnwèi wéixiū gōngyuán nánmén jīnrì zànshí guānbì\n因为 维修 公园 南门 今日 暂时 关闭",
        options = listOf(
            "Yīnwèi wéixiū gōngyuán nánmén jīnrì zànshí guānbì\n因为 维修 公园 南门 今日 暂时 关闭",
            "Měi dào zhōumò tā dōu qù yóuyǒngguǎn liànxí yóuyǒng\n每 到 周末 她 都 去 游泳馆 练习 游泳",
            "Jīntiān zǎoshang tiānqì liángshuǎng shìhé hùwài pǎobù\n今天 早上 天气 凉爽 适合 户外 跑步"
        ),
        audioToSpeak = "因为维修，公园南门今日暂时关闭。"
    ),

    Exercise(
        id = "u114_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关闭",
        targetPinyin = "guānbì",
        targetTranslation = "menutup / matikan",
        correctAnswer = "menutup / matikan",
        audioToSpeak = "关闭",
        pictureOptions = listOf(
            PictureOption("u114_s2_p1_o7_1", "menutup / matikan", "", R.drawable.art_digi_internet, true),
            PictureOption("u114_s2_p1_o7_2", "hujan salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u114_s2_p1_o7_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u114_s2_p1_o7_4", "meja makan", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u114_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menutup",
        sentenceWithBlank = "关闭 (________)",
        targetHanzi = "关闭",
        targetPinyin = "guānbì",
        correctAnswer = "guanbi",
        keyboardKeys = listOf("g", "u", "a", "n", "b", "i", "e", "o", "d", "h", "j", "l"),
        audioToSpeak = "关闭"
    ),

    Exercise(
        id = "u114_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia mengumpulkan keberanian lalu melangkah maju memperkenalkan dirinya.",
        targetHanzi = "他 鼓 足 勇气 上前 介绍 了 自己",
        targetPinyin = "Tā gǔ zú yǒngqì shàngqián jièshào le zìjǐ",
        wordChips = listOf("他:Tā", "鼓:gǔ", "足:zú", "勇气:yǒngqì", "上前:shàngqián", "介绍:jièshào", "了:le", "自己:zìjǐ"),
        correctAnswer = "他,鼓,足,勇气,上前,介绍,了,自己",
        audioToSpeak = "他鼓足勇气上前介绍了自己。"
    ),

    Exercise(
        id = "u114_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s2_p1_m2_1", "鼓声", "gǔshēng", "suara genderang"),
            MatchPairItem("u114_s2_p1_m2_2", "关闭", "guānbì", "tutup / nonaktifkan"),
            MatchPairItem("u114_s2_p1_m2_3", "暂时", "zànshí", "sementara"),
            MatchPairItem("u114_s2_p1_m2_4", "南门", "nánmén", "pintu selatan")
        )
    )
)

val bab114Stage2Part2Exercises = listOf(
    Exercise(
        id = "u114_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奖励",
        targetPinyin = "jiǎnglì",
        targetTranslation = "penghargaan / hadiah",
        correctAnswer = "penghargaan / hadiah",
        audioToSpeak = "奖励",
        pictureOptions = listOf(
            PictureOption("u114_s2_p2_o1_1", "penghargaan / hadiah", "", R.drawable.art_eval_trophy, true),
            PictureOption("u114_s2_p2_o1_2", "stasiun kereta", "", R.drawable.art_trans_train_station, false),
            PictureOption("u114_s2_p2_o1_3", "nasi putih", "", R.drawable.art_food_rice, false),
            PictureOption("u114_s2_p2_o1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u114_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekolah memberikan penghargaan kepada siswa yang rajin dan berprestasi.",
        targetHanzi = "学校 给 成绩 优秀 的 学生 颁发 奖励",
        targetPinyin = "Xuéxiào gěi chéngjì yōuxiù de xuésheng bānfā jiǎnglì",
        wordChips = listOf("学校:Xuéxiào", "给:gěi", "成绩:chéngjì", "优秀:yōuxiù", "的:de", "学生:xuésheng", "颁发:bānfā", "奖励:jiǎnglì"),
        correctAnswer = "学校,给,成绩,优秀,的,学生,颁发,奖励",
        audioToSpeak = "学校给成绩优秀的学生颁发奖励。"
    ),

    Exercise(
        id = "u114_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s2_p2_m1_1", "奖励", "jiǎnglì", "penghargaan / hadiah"),
            MatchPairItem("u114_s2_p2_m1_2", "梨", "lí", "buah pir"),
            MatchPairItem("u114_s2_p2_m1_3", "香甜", "xiāngtián", "harum manis"),
            MatchPairItem("u114_s2_p2_m1_4", "颁发", "bānfā", "menganugerahkan")
        )
    ),

    Exercise(
        id = "u114_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penghargaan",
        sentenceWithBlank = "奖励 (________)",
        targetHanzi = "奖励",
        targetPinyin = "jiǎnglì",
        correctAnswer = "jiangli",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "l", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "奖励"
    ),

    Exercise(
        id = "u114_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buah pir musim gugur ini sangat segar, renyah, dan manis.",
        targetHanzi = "秋天 刚 摘 下来 的 梨 又 脆 又 甜",
        targetPinyin = "Qiūtiān gāng zhāi xiàlái de lí yòu cuì yòu tián",
        wordChips = listOf("秋天:Qiūtiān", "刚:gāng", "摘:zhāi", "下来:xiàlái", "的:de", "梨:lí", "又:yòu", "脆:cuì", "又:yòu", "甜:tián"),
        correctAnswer = "秋天,刚,摘,下来,的,梨,又,脆,又,甜",
        illustrationRes = 0,
        audioToSpeak = "秋天刚摘下来的梨又脆又甜。"
    ),

    Exercise(
        id = "u114_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 决定 奖励 本 季度 表现 突出 团队",
        targetPinyin = "Gōngsī juédìng jiǎnglì běn jìdù biǎoxiàn tūchū tuánduì",
        targetTranslation = "Untuk mengapresiasi kerja keras tim, perusahaan memberikan bonus penghargaan.",
        correctAnswer = "Gōngsī juédìng jiǎnglì běn jìdù biǎoxiàn tūchū tuánduì\n公司 决定 奖励 本 季度 表现 突出 团队",
        options = listOf(
            "Gōngsī juédìng jiǎnglì běn jìdù biǎoxiàn tūchū tuánduì\n公司 决定 奖励 本 季度 表现 突出 团队",
            "Chūntiān de huāyuán lǐ kāi mǎn le hóngsè méigui\n春天 的 花园 里 开 满 了 红色 玫瑰",
            "Míngtiān xiàwǔ wǒmen dǎsuàn qù chāoshì mǎi niúnǎi\n明天 下午 我们 打算 去 超市 买 牛奶"
        ),
        audioToSpeak = "公司决定奖励本季度表现突出的团队。"
    ),

    Exercise(
        id = "u114_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "梨",
        targetPinyin = "lí",
        targetTranslation = "buah pir / santapan",
        correctAnswer = "buah pir / santapan",
        audioToSpeak = "梨",
        pictureOptions = listOf(
            PictureOption("u114_s2_p2_o7_1", "buah pir / santapan", "", R.drawable.art_action_eat, true),
            PictureOption("u114_s2_p2_o7_2", "burung berkicau", "", R.drawable.art_nature_bird, false),
            PictureOption("u114_s2_p2_o7_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u114_s2_p2_o7_4", "kamar tidur", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u114_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "buah pir",
        sentenceWithBlank = "梨 (________)",
        targetHanzi = "梨",
        targetPinyin = "lí",
        correctAnswer = "li",
        keyboardKeys = listOf("l", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "梨"
    ),

    Exercise(
        id = "u114_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ibu merebus sup pir hangat untuk meredakan batuk adik.",
        targetHanzi = "妈妈 煮 了 热 梨 汤 给 弟弟 润喉",
        targetPinyin = "Māma zhǔ le rè lí tāng gěi dìdi rùnhóu",
        wordChips = listOf("妈妈:Māma", "煮:zhǔ", "了:le", "热:rè", "梨:lí", "汤:tāng", "给:gěi", "弟弟:dìdi", "润喉:rùnhóu"),
        correctAnswer = "妈妈,煮,了,热,梨,汤,给,弟弟,润喉",
        audioToSpeak = "妈妈煮了热梨汤给弟弟润喉。"
    ),

    Exercise(
        id = "u114_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u114_s2_p2_m2_1", "鼓", "gǔ", "genderang"),
            MatchPairItem("u114_s2_p2_m2_2", "关闭", "guānbì", "menutup"),
            MatchPairItem("u114_s2_p2_m2_3", "奖励", "jiǎnglì", "penghargaan"),
            MatchPairItem("u114_s2_p2_m2_4", "梨", "lí", "buah pir")
        )
    )
)
