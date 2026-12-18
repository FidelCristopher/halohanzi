package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab61Stage2Part1Exercises = listOf(
    Exercise(
        id = "u61_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多数",
        targetPinyin = "duōshù",
        targetTranslation = "mayoritas",
        correctAnswer = "mayoritas",
        audioToSpeak = "多数",
        pictureOptions = listOf(
            PictureOption("u61_s2_p1_opt1_1", "mayoritas", "", R.drawable.art_edu_classroom, true),
            PictureOption("u61_s2_p1_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u61_s2_p1_opt1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u61_s2_p1_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u61_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mayoritas mahasiswa di kelas kami menyukai pelajaran budaya Tiongkok.",
        targetHanzi = "我们 班 多数 同学 喜欢 中国 文化课",
        targetPinyin = "Wǒmen bān duōshù tóngxué xǐhuan Zhōngguó wénhuàkè",
        wordChips = listOf("我们:Wǒmen", "班:bān", "多数:duōshù", "同学:tóngxué", "喜欢:xǐhuan", "中国:Zhōngguó", "文化课:wénhuàkè"),
        correctAnswer = "我们,班,多数,同学,喜欢,中国,文化课",
        audioToSpeak = "我们班多数同学喜欢中国文化课。"
    ),

    Exercise(
        id = "u61_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s2_p1_m3_1", "多数", "duōshù", "mayoritas / sebagian besar"),
            MatchPairItem("u61_s2_p1_m3_2", "奖学金", "jiǎngxuéjīn", "beasiswa"),
            MatchPairItem("u61_s2_p1_m3_3", "优秀", "yōuxiù", "unggul berprestasi"),
            MatchPairItem("u61_s2_p1_m3_4", "获得", "huòdé", "memperoleh")
        )
    ),

    Exercise(
        id = "u61_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mayoritas",
        sentenceWithBlank = "多数 (________)",
        targetHanzi = "多数",
        targetPinyin = "duōshù",
        correctAnswer = "duoshu",
        keyboardKeys = listOf("d", "u", "o", "s", "h", "a", "e", "i", "b", "g", "j", "l"),
        audioToSpeak = "多数"
    ),

    Exercise(
        id = "u61_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Karena nilai sangat unggul, dia berhasil meraih beasiswa penuh.",
        targetHanzi = "因为 成绩 优秀 她 获得 了 奖学金",
        targetPinyin = "Yīnwèi chéngjì yōuxiù tā huòdé le jiǎngxuéjīn",
        wordChips = listOf("因为:Yīnwèi", "成绩:chéngjì", "优秀:yōuxiù", "她:tā", "获得:huòdé", "了:le", "奖学金:jiǎngxuéjīn"),
        correctAnswer = "因为,成绩,优秀,她,获得,了,奖学金",
        illustrationRes = 0,
        audioToSpeak = "因为成绩优秀，她获得了奖学金。"
    ),

    Exercise(
        id = "u61_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多数 参会 人员 同意 了 这个 新 方案",
        targetPinyin = "Duōshù cānhuì rényuán tóngyì le zhège xīn fāng’àn",
        targetTranslation = "Sebagian besar peserta rapat menyetujui usulan jadwal baru tersebut.",
        correctAnswer = "Duōshù cānhuì rényuán tóngyì le zhège xīn fāng’àn\n多数 参会 人员 同意 了 这个 新 方案",
        options = listOf(
            "Duōshù cānhuì rényuán tóngyì le zhège xīn fāng’àn\n多数 参会 人员 同意 了 这个 新 方案",
            "Zuótiān xiàwǔ dàjiā cānguān le zhèzuò bówù guǎn\n昨天 下午 大家 参观 了 这座 博物 馆",
            "Jīnnián qiūtiān gōngyuán lǐ kāimǎn le měilì júhuā\n今年 秋天 公园 里 开满 了 美丽 菊花"
        ),
        audioToSpeak = "多数参会人员同意了这个新方案。"
    ),

    Exercise(
        id = "u61_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奖学金",
        targetPinyin = "jiǎngxuéjīn",
        targetTranslation = "beasiswa",
        correctAnswer = "beasiswa",
        audioToSpeak = "奖学金",
        pictureOptions = listOf(
            PictureOption("u61_s2_p1_opt7_1", "beasiswa", "", R.drawable.art_yuan_currency, true),
            PictureOption("u61_s2_p1_opt7_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u61_s2_p1_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u61_s2_p1_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u61_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beasiswa",
        sentenceWithBlank = "奖学金 (________)",
        targetHanzi = "奖学金",
        targetPinyin = "jiǎngxuéjīn",
        correctAnswer = "jiangxuejin",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "x", "u", "e", "o", "b", "d", "h"),
        audioToSpeak = "奖学金"
    ),

    Exercise(
        id = "u61_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Beasiswa ini sangat membantu mahasiswa internasional menyelesaikan studi.",
        targetHanzi = "这笔 奖学金 帮助 留学生 完成 了 学业",
        targetPinyin = "Zhèbǐ jiǎngxuéjīn bāngzhù liúxuéshēng wánchéng le xuéyè",
        wordChips = listOf("这笔:Zhèbǐ", "奖学金:jiǎngxuéjīn", "帮助:bāngzhù", "留学生:liúxuéshēng", "完成:wánchéng", "了:le", "学业:xuéyè"),
        correctAnswer = "这笔,奖学金,帮助,留学生,完成,了,学业",
        audioToSpeak = "这笔奖学金帮助留学生完成了学业。"
    ),

    Exercise(
        id = "u61_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s2_p1_m10_1", "多数", "duōshù", "mayoritas"),
            MatchPairItem("u61_s2_p1_m10_2", "奖学金", "jiǎngxuéjīn", "beasiswa"),
            MatchPairItem("u61_s2_p1_m10_3", "学业", "xuéyè", "studi pelajaran"),
            MatchPairItem("u61_s2_p1_m10_4", "同意", "tóngyì", "menyetujui")
        )
    )
)

val bab61Stage2Part2Exercises = listOf(
    Exercise(
        id = "u61_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教授",
        targetPinyin = "jiàoshòu",
        targetTranslation = "profesor",
        correctAnswer = "profesor",
        audioToSpeak = "教授",
        pictureOptions = listOf(
            PictureOption("u61_s2_p2_opt1_1", "profesor", "", R.drawable.art_person_guru, true),
            PictureOption("u61_s2_p2_opt1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u61_s2_p2_opt1_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u61_s2_p2_opt1_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u61_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Profesor Li akan memberikan kuliah umum sejarah sore ini.",
        targetHanzi = "李 教授 今天 下午 将 做 历史 讲座",
        targetPinyin = "Lǐ jiàoshòu jīntiān xiàwǔ jiāng zuò lìshǐ jiǎngzuò",
        wordChips = listOf("李:Lǐ", "教授:jiàoshòu", "今天:jīntiān", "下午:xiàwǔ", "将:jiāng", "做:zuò", "历史:lìshǐ", "讲座:jiǎngzuò"),
        correctAnswer = "李,教授,今天,下午,将,做,历史,讲座",
        audioToSpeak = "李教授今天下午将做历史讲座。"
    ),

    Exercise(
        id = "u61_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s2_p2_m3_1", "教授", "jiàoshòu", "profesor"),
            MatchPairItem("u61_s2_p2_m3_2", "教学", "jiàoxué", "pengajaran"),
            MatchPairItem("u61_s2_p2_m3_3", "经验", "jīngyàn", "pengalaman"),
            MatchPairItem("u61_s2_p2_m3_4", "讲座", "jiǎngzuò", "kuliah umum")
        )
    ),

    Exercise(
        id = "u61_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "profesor",
        sentenceWithBlank = "教授 (________)",
        targetHanzi = "教授",
        targetPinyin = "jiàoshòu",
        correctAnswer = "jiaoshou",
        keyboardKeys = listOf("j", "i", "a", "o", "s", "h", "u", "e", "b", "d", "g", "l"),
        audioToSpeak = "教授"
    ),

    Exercise(
        id = "u61_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Metode pengajaran guru ini sangat hidup dan mudah dipahami.",
        targetHanzi = "这位 老师 的 教学 方法 非常 生动",
        targetPinyin = "Zhèwèi lǎoshī de jiàoxué fāngfǎ fēicháng shēngdòng",
        wordChips = listOf("这位:Zhèwèi", "老师:lǎoshī", "的:de", "教学:jiàoxué", "方法:fāngfǎ", "非常:fēicháng", "生动:shēngdòng"),
        correctAnswer = "这位,老师,的,教学,方法,非常,生动",
        illustrationRes = 0,
        audioToSpeak = "这位老师的教学方法非常生动。"
    ),

    Exercise(
        id = "u61_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "张 教授 拥有 二十 多年 的 教学 经验",
        targetPinyin = "Zhāng jiàoshòu yōngyǒu èrshí duōnián de jiàoxué jīngyàn",
        targetTranslation = "Profesor Zhang memiliki pengalaman mengajar lebih dari dua puluh tahun.",
        correctAnswer = "Zhāng jiàoshòu yōngyǒu èrshí duōnián de jiàoxué jīngyàn\n张 教授 拥有 二十 多年 的 教学 经验",
        options = listOf(
            "Zhāng jiàoshòu yōngyǒu èrshí duōnián de jiàoxué jīngyàn\n张 教授 拥有 二十 多年 的 教学 经验",
            "Wáng yīshēng měitiān rènzhēn jiǎnchá bìngfáng de bìngrén\n王 医生 每天 认真 检查 病房 的 病人",
            "Xiǎo Lǐ zhōumò chángcháng qíchē qù jiāowài pāizhào\n小 李 周末 常常 骑车 去 郊外 拍照"
        ),
        audioToSpeak = "张教授拥有二十多年的教学经验。"
    ),

    Exercise(
        id = "u61_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教学",
        targetPinyin = "jiàoxué",
        targetTranslation = "pengajaran",
        correctAnswer = "pengajaran",
        audioToSpeak = "教学",
        pictureOptions = listOf(
            PictureOption("u61_s2_p2_opt7_1", "pengajaran", "", R.drawable.art_edu_study, true),
            PictureOption("u61_s2_p2_opt7_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u61_s2_p2_opt7_3", "tiket", "", R.drawable.art_tour_flight_ticket, false),
            PictureOption("u61_s2_p2_opt7_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u61_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pengajaran / mengajar",
        sentenceWithBlank = "教学 (________)",
        targetHanzi = "教学",
        targetPinyin = "jiàoxué",
        correctAnswer = "jiaoxue",
        keyboardKeys = listOf("j", "i", "a", "o", "x", "u", "e", "b", "d", "g", "h", "l"),
        audioToSpeak = "教学"
    ),

    Exercise(
        id = "u61_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Universitas ini sangat mementingkan peningkatan mutu pengajaran.",
        targetHanzi = "这所 大学 非常 重视 提高 教学 质量",
        targetPinyin = "Zhèsuǒ dàxué fēicháng zhòngshì tígāo jiàoxué zhìliàng",
        wordChips = listOf("这所:Zhèsuǒ", "大学:dàxué", "非常:fēicháng", "重视:zhòngshì", "提高:tígāo", "教学:jiàoxué", "质量:zhìliàng"),
        correctAnswer = "这所,大学,非常,重视,提高,教学,质量",
        audioToSpeak = "这所大学非常重视提高教学质量。"
    ),

    Exercise(
        id = "u61_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s2_p2_m10_1", "多数", "duōshù", "mayoritas"),
            MatchPairItem("u61_s2_p2_m10_2", "奖学金", "jiǎngxuéjīn", "beasiswa"),
            MatchPairItem("u61_s2_p2_m10_3", "教授", "jiàoshòu", "profesor"),
            MatchPairItem("u61_s2_p2_m10_4", "教学", "jiàoxué", "pengajaran")
        )
    )
)
