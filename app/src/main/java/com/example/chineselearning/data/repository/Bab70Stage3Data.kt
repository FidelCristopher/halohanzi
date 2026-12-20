package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 70: Profesi, Industri & Layanan Publik - STAGE 3
// =========================================================================

val bab70Stage3Part1Exercises = listOf(
    Exercise(
        id = "u70_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教练",
        targetPinyin = "jiàoliàn",
        targetTranslation = "pelatih",
        correctAnswer = "pelatih",
        audioToSpeak = "教练",
        pictureOptions = listOf(
            PictureOption("u70_s3_p1_opt1_1", "pelatih", "", R.drawable.art_sport_fitness, true),
            PictureOption("u70_s3_p1_opt1_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u70_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u70_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u70_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelatih sepak bola membimbing para atlet berlatih setiap sore.",
        targetHanzi = "足球 教练 每天 下午 指导 队员 认真 训练",
        targetPinyin = "Zúqiú jiàoliàn měitiān xiàwǔ zhǐdǎo duìyuán rènzhēn xùnliàn",
        wordChips = listOf("足球:Zúqiú", "教练:jiàoliàn", "每天:měitiān", "下午:xiàwǔ", "指导:zhǐdǎo", "队员:duìyuán", "认真:rènzhēn", "训练:xùnliàn"),
        correctAnswer = "足球,教练,每天,下午,指导,队员,认真,训练",
        audioToSpeak = "足球教练每天下午指导队员认真训练。"
    ),

    Exercise(
        id = "u70_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s3_p1_m3_1", "教练", "jiàoliàn", "pelatih"),
            MatchPairItem("u70_s3_p1_m3_2", "教师", "jiàoshī", "guru / pendidik"),
            MatchPairItem("u70_s3_p1_m3_3", "训练", "xùnliàn", "latihan"),
            MatchPairItem("u70_s3_p1_m3_4", "尊敬", "zūnjìng", "menghormati")
        )
    ),

    Exercise(
        id = "u70_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pelatih",
        sentenceWithBlank = "教练 (________)",
        targetHanzi = "教练",
        targetPinyin = "jiàoliàn",
        correctAnswer = "jiaolian",
        keyboardKeys = listOf("j", "i", "a", "o", "l", "n", "e", "u", "b", "d", "g", "h"),
        audioToSpeak = "教练"
    ),

    Exercise(
        id = "u70_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap tanggal sepuluh September di Tiongkok diperingati Hari Guru.",
        targetHanzi = "每年 九月 十日 是 中国 隆重 的 教师节",
        targetPinyin = "Měinián jiǔyuè shírì shì Zhōngguó lóngzhòng de Jiàoshījié",
        wordChips = listOf("每年:Měinián", "九月:jiǔyuè", "十日:shírì", "是:shì", "中国:Zhōngguó", "隆重:lóngzhòng", "的:de", "教师节:Jiàoshījié"),
        correctAnswer = "每年,九月,十日,是,中国,隆重,的,教师节",
        illustrationRes = 0,
        audioToSpeak = "每年九月十日是中国隆重的教师节。"
    ),

    Exercise(
        id = "u70_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经验 丰富 的 教师 总是 耐心 解答 问题 。",
        targetPinyin = "Jīngyàn fēngfù de jiàoshī zǒngshì nàixīn jiědá wèntí .",
        targetTranslation = "Guru yang berpengalaman selalu sabar menjawab pertanyaan murid.",
        correctAnswer = "Jīngyàn fēngfù de jiàoshī zǒngshì nàixīn jiědá wèntí .\n经验 丰富 的 教师 总是 耐心 解答 问题 。",
        options = listOf(
            "Jīngyàn fēngfù de jiàoshī zǒngshì nàixīn jiědá wèntí .\n经验 丰富 的 教师 总是 耐心 解答 问题 。",
            "Jìshù gāochāo de chúshī zǒngshì jīngxīn tiāoxuǎn shícái .\n技术 高超 的 厨师 总是 精心 挑选 食材 。",
            "Rèqíng zhōudào de dǎoyóu zǒngshì xìzhì jièshào jǐngdiǎn .\n热情 周到 的 导游 总是 细致 介绍 景点 。"
        ),
        audioToSpeak = "经验丰富的教师总是耐心解答问题。"
    ),

    Exercise(
        id = "u70_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教师",
        targetPinyin = "jiàoshī",
        targetTranslation = "guru / pendidik",
        correctAnswer = "guru / pendidik",
        audioToSpeak = "教师",
        pictureOptions = listOf(
            PictureOption("u70_s3_p1_opt7_1", "guru / pendidik", "", R.drawable.art_person_guru, true),
            PictureOption("u70_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u70_s3_p1_opt7_3", "pagi", "", R.drawable.art_sun_morning, false),
            PictureOption("u70_s3_p1_opt7_4", "gelas", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u70_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "guru / pendidik",
        sentenceWithBlank = "教师 (________)",
        targetHanzi = "教师",
        targetPinyin = "jiàoshī",
        correctAnswer = "jiaoshi",
        keyboardKeys = listOf("j", "i", "a", "o", "s", "h", "e", "u", "b", "d", "g", "l"),
        audioToSpeak = "教师"
    ),

    Exercise(
        id = "u70_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pelatih renang mengajar anak-anak berenang dengan sabar dan aman.",
        targetHanzi = "游泳 教练 耐心 地 教 孩子们 学习 游泳",
        targetPinyin = "Yóuyǒng jiàoliàn nàixīn de jiāo háizimen xuéxí yóuyǒng",
        wordChips = listOf("游泳:Yóuyǒng", "教练:jiàoliàn", "耐心:nàixīn", "地:de", "教:jiāo", "孩子们:háizimen", "学习:xuéxí", "游泳:yóuyǒng"),
        correctAnswer = "游泳,教练,耐心,地,教,孩子们,学习,游泳",
        audioToSpeak = "游泳教练耐心地教孩子们学习游泳。"
    ),

    Exercise(
        id = "u70_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s3_p1_m10_1", "教练", "jiàoliàn", "pelatih"),
            MatchPairItem("u70_s3_p1_m10_2", "教师", "jiàoshī", "guru / pendidik"),
            MatchPairItem("u70_s3_p1_m10_3", "耐心", "nàixīn", "sabar"),
            MatchPairItem("u70_s3_p1_m10_4", "指导", "zhǐdǎo", "membimbing")
        )
    )
)

val bab70Stage3Part2Exercises = listOf(
    Exercise(
        id = "u70_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "警察",
        targetPinyin = "jǐngchá",
        targetTranslation = "polisi",
        correctAnswer = "polisi",
        audioToSpeak = "警察",
        pictureOptions = listOf(
            PictureOption("u70_s3_p2_opt1_1", "polisi", "", R.drawable.art_person_dokter, true),
            PictureOption("u70_s3_p2_opt1_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u70_s3_p2_opt1_3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u70_s3_p2_opt1_4", "rambut", "", R.drawable.art_body_hair, false)
        )
    ),

    Exercise(
        id = "u70_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Polisi lalu lintas mengatur kendaraan di persimpangan dengan sigap.",
        targetHanzi = "交通 警察 在 路口 指挥 车辆 有序 通行",
        targetPinyin = "Jiāotōng jǐngchá zài lùkǒu zhǐhuī chēliàng yǒuxù tōngxíng",
        wordChips = listOf("交通:Jiāotōng", "警察:jǐngchá", "在:zài", "路口:lùkǒu", "指挥:zhǐhuī", "车辆:chēliàng", "有序:yǒuxù", "通行:tōngxíng"),
        correctAnswer = "交通,警察,在,路口,指挥,车辆,有序,通行",
        audioToSpeak = "交通警察在路口指挥车辆有序通行。"
    ),

    Exercise(
        id = "u70_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s3_p2_m3_1", "警察", "jǐngchá", "polisi"),
            MatchPairItem("u70_s3_p2_m3_2", "课程", "kèchéng", "kurikulum / mata kuliah"),
            MatchPairItem("u70_s3_p2_m3_3", "安全", "ānquán", "keamanan"),
            MatchPairItem("u70_s3_p2_m3_4", "选择", "xuǎnzé", "memilih")
        )
    ),

    Exercise(
        id = "u70_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "polisi",
        sentenceWithBlank = "警察 (________)",
        targetHanzi = "警察",
        targetPinyin = "jǐngchá",
        correctAnswer = "jingcha",
        keyboardKeys = listOf("j", "i", "n", "g", "c", "h", "a", "e", "o", "u", "b", "d"),
        audioToSpeak = "警察"
    ),

    Exercise(
        id = "u70_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semester ini universitas membuka banyak mata kuliah budaya yang menarik.",
        targetHanzi = "这学期 大学 开设 了 许多 有趣 的 文化 课程",
        targetPinyin = "Zhèxuéqī dàxué kāishè le xǔduō yǒuqù de wénhuà kèchéng",
        wordChips = listOf("这学期:Zhèxuéqī", "大学:dàxué", "开设:kāishè", "了:le", "许多:xǔduō", "有趣:yǒuqù", "的:de", "文化:wénhuà", "课程:kèchéng"),
        correctAnswer = "这学期,大学,开设,了,许多,有趣,的,文化,课程",
        illustrationRes = 0,
        audioToSpeak = "这学期大学开设了许多有趣的文化课程。"
    ),

    Exercise(
        id = "u70_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "警察 叔叔 帮 迷路 的 小朋友 找到 了 父母 。",
        targetPinyin = "Jǐngchá shūshu bāng mílù de xiǎopéngyou zhǎodào le fùmǔ .",
        targetTranslation = "Polisi membantu anak tersesat itu menemukan kembali orang tuanya.",
        correctAnswer = "Jǐngchá shūshu bāng mílù de xiǎopéngyou zhǎodào le fùmǔ .\n警察 叔叔 帮 迷路 的 小朋友 找到 了 父母 。",
        options = listOf(
            "Jǐngchá shūshu bāng mílù de xiǎopéngyou zhǎodào le fùmǔ .\n警察 叔叔 帮 迷路 的 小朋友 找到 了 父母 。",
            "Wàimài xiǎogē dǐng xìyǔ bǎ rèhu de wǔcān sòngdào le ménkǒu .\n外卖 小哥 顶 细雨 把 热乎 的 午餐 送到 了 门口 。",
            "Yīshēng āyí gěi gǎnmào de huànzhě kāihǎo le duìzhèng liángyào .\n医生 阿姨 给 感冒 的 患者 开好 了 对症 良药 。"
        ),
        audioToSpeak = "警察叔叔帮迷路的小朋友找到了父母。"
    ),

    Exercise(
        id = "u70_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "课程",
        targetPinyin = "kèchéng",
        targetTranslation = "kurikulum / mata kuliah",
        correctAnswer = "kurikulum / mata kuliah",
        audioToSpeak = "课程",
        pictureOptions = listOf(
            PictureOption("u70_s3_p2_opt7_1", "kurikulum / mata kuliah", "", R.drawable.art_edu_classroom, true),
            PictureOption("u70_s3_p2_opt7_2", "telinga", "", R.drawable.art_body_ear, false),
            PictureOption("u70_s3_p2_opt7_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u70_s3_p2_opt7_4", "istirahat sakit", "", R.drawable.art_med_bed_rest, false)
        )
    ),

    Exercise(
        id = "u70_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kurikulum / mata kuliah",
        sentenceWithBlank = "课程 (________)",
        targetHanzi = "课程",
        targetPinyin = "kèchéng",
        correctAnswer = "kecheng",
        keyboardKeys = listOf("k", "e", "c", "h", "n", "g", "a", "i", "o", "u", "b", "d"),
        audioToSpeak = "课程"
    ),

    Exercise(
        id = "u70_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jadwal mata kuliah bahasa Mandarin daring ini sangat fleksibel.",
        targetHanzi = "这套 在线 汉语 课程 的 时间 非常 灵活",
        targetPinyin = "Zhètào zàixiàn Hànyǔ kèchéng de shíjiān fēicháng línghuó",
        wordChips = listOf("这套:Zhètào", "在线:zàixiàn", "汉语:Hànyǔ", "课程:kèchéng", "的:de", "时间:shíjiān", "非常:fēicháng", "灵活:línghuó"),
        correctAnswer = "这套,在线,汉语,课程,的,时间,非常,灵活",
        audioToSpeak = "这套在线汉语课程的时间非常灵活。"
    ),

    Exercise(
        id = "u70_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u70_s3_p2_m10_1", "教练", "jiàoliàn", "pelatih"),
            MatchPairItem("u70_s3_p2_m10_2", "教师", "jiàoshī", "guru / pendidik"),
            MatchPairItem("u70_s3_p2_m10_3", "警察", "jǐngchá", "polisi"),
            MatchPairItem("u70_s3_p2_m10_4", "课程", "kèchéng", "kurikulum / mata kuliah")
        )
    )
)
