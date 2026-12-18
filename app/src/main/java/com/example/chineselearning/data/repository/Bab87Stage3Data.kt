package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab87Stage3Part1Exercises = listOf(
    Exercise(
        id = "u87_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "加上",
        targetPinyin = "jiāshàng",
        targetTranslation = "ditambah lagi",
        correctAnswer = "ditambah lagi",
        audioToSpeak = "加上",
        pictureOptions = listOf(
            PictureOption("u87_s3_p1_opt1_1", "ditambah lagi", "", R.drawable.art_pos_up, true),
            PictureOption("u87_s3_p1_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u87_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u87_s3_p1_opt1_4", "murid", "", R.drawable.art_person_murid, false)
        )
    ),

    Exercise(
        id = "u87_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Latihan rutin ditambah lagi pola tidur yang cukup membuat tubuh sangat bugar.",
        targetHanzi = "坚持 健身 ， 加上 充足 睡眠 ， 身体 会 更 棒 。",
        targetPinyin = "Jiānchí jiànshēn , jiāshàng chōngzú shuìmián , shēntǐ huì gèng bàng .",
        wordChips = listOf("坚持:Jiānchí", "健身:jiànshēn", "，:,", "加上:jiāshàng", "充足:chōngzú", "睡眠:shuìmián", "，:,", "身体:shēntǐ", "会:huì", "更:gèng", "棒:bàng", "。:."),
        correctAnswer = "坚持,健身,，,加上,充足,睡眠,，,身体,会,更,棒,。",
        audioToSpeak = "坚持健身，加上充足睡眠，身体会更棒。"
    ),

    Exercise(
        id = "u87_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s3_p1_m3_1", "加上", "jiāshàng", "ditambah lagi"),
            MatchPairItem("u87_s3_p1_m3_2", "健身", "jiànshēn", "kebugaran / fitness"),
            MatchPairItem("u87_s3_p1_m3_3", "睡眠", "shuìmián", "tidur / istirahat"),
            MatchPairItem("u87_s3_p1_m3_4", "精力", "jīnglì", "stamina / energi")
        )
    ),

    Exercise(
        id = "u87_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ditambah lagi",
        sentenceWithBlank = "加上 (________)",
        targetHanzi = "加上",
        targetPinyin = "jiāshàng",
        correctAnswer = "jiashang",
        keyboardKeys = listOf("j", "i", "a", "s", "h", "n", "g", "e", "o", "u", "b", "d"),
        audioToSpeak = "加上"
    ),

    Exercise(
        id = "u87_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Melalui latihan kebugaran rutin, stamina dan suasana hatinya jauh lebih baik.",
        targetHanzi = "通过 坚持 健身 ， 他 的 精力 比 以前 更 充沛 。",
        targetPinyin = "Tōngguò jiānchí jiànshēn , tā de jīnglì bǐ yǐqián gèng chōngpèi .",
        wordChips = listOf("通过:Tōngguò", "坚持:jiānchí", "健身:jiànshēn", "，:,", "他:tā", "的:de", "精力:jīnglì", "比:bǐ", "以前:yǐqián", "更:gèng", "充沛:chōngpèi", "。:."),
        correctAnswer = "通过,坚持,健身,，,他,的,精力,比,以前,更,充沛,。",
        illustrationRes = 0,
        audioToSpeak = "通过坚持健身，他的精力比以前更充沛。"
    ),

    Exercise(
        id = "u87_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 原本 跑 得 很 快 ， 加上 科学 训练 更 强 了 。",
        targetPinyin = "Tā yuánběn pǎo de hěn kuài , jiāshàng kēxué xùnliàn gèng qiáng le .",
        targetTranslation = "Dia awalnya sudah berlari sangat cepat, ditambah latihan ilmiah menjadi semakin kuat.",
        correctAnswer = "Tā yuánběn pǎo de hěn kuài , jiāshàng kēxué xùnliàn gèng qiáng le .\n他 原本 跑 得 很 快 ， 加上 科学 训练 更 强 了 。",
        options = listOf(
            "Tā yuánběn pǎo de hěn kuài , jiāshàng kēxué xùnliàn gèng qiáng le .\n他 原本 跑 得 很 快 ， 加上 科学 训练 更 强 了 。",
            "Gēge měi gè xīngqītiān dōu qù túshūguǎn kàn kēhuàn xiǎoshuō .\n哥哥 每 个 星期天 都 去 图书馆 看 科幻 小说 。",
            "Zhè jiàn chènshān de miànliào fēicháng shūfu érqiě tòuqì .\n这 件 衬衫 的 面料 非常 舒服 而且 透气 。"
        ),
        audioToSpeak = "他原本跑得很快，加上科学训练更强了。"
    ),

    Exercise(
        id = "u87_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "健身",
        targetPinyin = "jiànshēn",
        targetTranslation = "olahraga kebugaran",
        correctAnswer = "olahraga kebugaran",
        audioToSpeak = "健身",
        pictureOptions = listOf(
            PictureOption("u87_s3_p1_opt7_1", "olahraga kebugaran", "", R.drawable.art_med_healthy, true),
            PictureOption("u87_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u87_s3_p1_opt7_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u87_s3_p1_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u87_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "olahraga kebugaran",
        sentenceWithBlank = "健身 (________)",
        targetHanzi = "健身",
        targetPinyin = "jiànshēn",
        correctAnswer = "jianshen",
        keyboardKeys = listOf("j", "i", "a", "n", "s", "h", "e", "o", "u", "g", "b", "d"),
        audioToSpeak = "健身"
    ),

    Exercise(
        id = "u87_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semakin banyak anak muda menjadikan olahraga kebugaran sebagai kebiasaan harian.",
        targetHanzi = "越来越 多 年轻人 把 健身 当成 日常 习惯 。",
        targetPinyin = "Yuèláiyuè duō niánqīngrén bǎ jiànshēn dàngchéng rìcháng xíguàn .",
        wordChips = listOf("越来越:Yuèláiyuè", "多:duō", "年轻人:niánqīngrén", "把:bǎ", "健身:jiànshēn", "当成:dàngchéng", "日常:rìcháng", "习惯:xíguàn", "。:."),
        correctAnswer = "越来越,多,年轻人,把,健身,当成,日常,习惯,。",
        audioToSpeak = "越来越多年轻人把健身当成日常习惯。"
    ),

    Exercise(
        id = "u87_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s3_p1_m10_1", "加上", "jiāshàng", "ditambah pula"),
            MatchPairItem("u87_s3_p1_m10_2", "健身", "jiànshēn", "latihan kebugaran"),
            MatchPairItem("u87_s3_p1_m10_3", "充沛", "chōngpèi", "berlimpah / prima"),
            MatchPairItem("u87_s3_p1_m10_4", "习惯", "xíguàn", "kebiasaan")
        )
    )
)

val bab87Stage3Part2Exercises = listOf(
    Exercise(
        id = "u87_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "健身房",
        targetPinyin = "jiànshēnfáng",
        targetTranslation = "pusat kebugaran / gym",
        correctAnswer = "pusat kebugaran / gym",
        audioToSpeak = "健身房",
        pictureOptions = listOf(
            PictureOption("u87_s3_p2_opt1_1", "pusat kebugaran / gym", "", R.drawable.art_sport_running, true),
            PictureOption("u87_s3_p2_opt1_2", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u87_s3_p2_opt1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u87_s3_p2_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u87_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya pergi ke gym tiga kali seminggu setelah pulang kantor.",
        targetHanzi = "我 每周 下班 后 去 健身房 锻炼 三 次 。",
        targetPinyin = "Wǒ měizhōu xiàbān hòu qù jiànshēnfáng duànliàn sān cì .",
        wordChips = listOf("我:Wǒ", "每周:měizhōu", "下班:xiàbān", "后:hòu", "去:qù", "健身房:jiànshēnfáng", "锻炼:duànliàn", "三:sān", "次:cì", "。:."),
        correctAnswer = "我,每周,下班,后,去,健身房,锻炼,三,次,。",
        audioToSpeak = "我每周下班后去健身房锻炼三次。"
    ),

    Exercise(
        id = "u87_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s3_p2_m3_1", "健身房", "jiànshēnfáng", "pusat kebugaran"),
            MatchPairItem("u87_s3_p2_m3_2", "排球", "páiqiú", "bola voli"),
            MatchPairItem("u87_s3_p2_m3_3", "器械", "qìxiè", "alat olahraga"),
            MatchPairItem("u87_s3_p2_m3_4", "坚持", "jiānchí", "tekun / konsisten")
        )
    ),

    Exercise(
        id = "u87_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pusat kebugaran / gym",
        sentenceWithBlank = "健身房 (________)",
        targetHanzi = "健身房",
        targetPinyin = "jiànshēnfáng",
        correctAnswer = "jianshenfang",
        keyboardKeys = listOf("j", "i", "a", "n", "s", "h", "e", "f", "g", "o", "u", "b"),
        audioToSpeak = "健身房"
    ),

    Exercise(
        id = "u87_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak perempuan adalah pemain andalan tim bola voli universitas.",
        targetHanzi = "姐姐 是 大学 女子 排球 队 的 主力 队员 。",
        targetPinyin = "Jiějie shì dàxué nǚzǐ páiqiú duì de zhǔlì duìyuán .",
        wordChips = listOf("姐姐:Jiějie", "是:shì", "大学:dàxué", "女子:nǚzǐ", "排球:páiqiú", "队:duì", "的:de", "主力:zhǔlì", "队员:duìyuán", "。:."),
        correctAnswer = "姐姐,是,大学,女子,排球,队,的,主力,队员,。",
        illustrationRes = 0,
        audioToSpeak = "姐姐是大学女子排球队的主力队员。"
    ),

    Exercise(
        id = "u87_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 家 健身房 设备 齐全 ， 还有 专业 教练 指导 。",
        targetPinyin = "Zhè jiā jiànshēnfáng shèbèi qíquán , háiyǒu zhuānyè jiàoliàn zhǐdǎo .",
        targetTranslation = "Gym ini peralatannya lengkap dan ada pelatih profesional yang membimbing.",
        correctAnswer = "Zhè jiā jiànshēnfáng shèbèi qíquán , háiyǒu zhuānyè jiàoliàn zhǐdǎo .\n这 家 健身房 设备 齐全 ， 还有 专业 教练 指导 。",
        options = listOf(
            "Zhè jiā jiànshēnfáng shèbèi qíquán , háiyǒu zhuānyè jiàoliàn zhǐdǎo .\n这 家 健身房 设备 齐全 ， 还有 专业 教练 指导 。",
            "Māma zài chúfáng lǐ zuò le yì guō rèhūhū de niúròutāng .\n妈妈 在 厨房 里 做 了 一 锅 热乎乎 的 牛肉汤 。",
            "Zuótiān xiàwǔ wǒ hé péngyou qù shūdiàn mǎi le xīn cídiǎn .\n昨天 下午 我 和 朋友 去 书店 买 了 新 词典 。"
        ),
        audioToSpeak = "这家健身房设备齐全，还有专业教练指导。"
    ),

    Exercise(
        id = "u87_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "排球",
        targetPinyin = "páiqiú",
        targetTranslation = "bola voli",
        correctAnswer = "bola voli",
        audioToSpeak = "排球",
        pictureOptions = listOf(
            PictureOption("u87_s3_p2_opt7_1", "bola voli", "", R.drawable.art_sport_soccer, true),
            PictureOption("u87_s3_p2_opt7_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u87_s3_p2_opt7_3", "ujian", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u87_s3_p2_opt7_4", "bibi", "", R.drawable.art_rel_aunt, false)
        )
    ),

    Exercise(
        id = "u87_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bola voli",
        sentenceWithBlank = "排球 (________)",
        targetHanzi = "排球",
        targetPinyin = "páiqiú",
        correctAnswer = "paiqiu",
        keyboardKeys = listOf("p", "a", "i", "q", "u", "e", "o", "n", "g", "b", "c", "h"),
        audioToSpeak = "排球"
    ),

    Exercise(
        id = "u87_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat pertandingan bola voli, dia melompat sangat tinggi untuk smash.",
        targetHanzi = "排球 比赛 时 ， 她 跳 得 非常 高 。",
        targetPinyin = "Páiqiú bǐsài shí , tā tiào de fēicháng gāo .",
        wordChips = listOf("排球:Páiqiú", "比赛:bǐsài", "时:shí", "，:,", "她:tā", "跳:tiào", "得:de", "非常:fēicháng", "高:gāo", "。:."),
        correctAnswer = "排球,比赛,时,，,她,跳,得,非常,高,。",
        audioToSpeak = "排球比赛时，她跳得非常高。"
    ),

    Exercise(
        id = "u87_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u87_s3_p2_m10_1", "健身房", "jiànshēnfáng", "ruang gym"),
            MatchPairItem("u87_s3_p2_m10_2", "排球", "páiqiú", "olahraga voli"),
            MatchPairItem("u87_s3_p2_m10_3", "主力", "zhǔlì", "pemain inti"),
            MatchPairItem("u87_s3_p2_m10_4", "指导", "zhǐdǎo", "membimbing")
        )
    )
)
