package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 66: Rekrutmen, Wawancara & Awal Karier - STAGE 2
// =========================================================================

val bab66Stage2Part1Exercises = listOf(
    Exercise(
        id = "u66_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "工资",
        targetPinyin = "gōngzī",
        targetTranslation = "gaji / upah",
        correctAnswer = "gaji / upah",
        audioToSpeak = "工资",
        pictureOptions = listOf(
            PictureOption("u66_s2_p1_opt1_1", "gaji / upah", "", R.drawable.art_yuan_currency, true),
            PictureOption("u66_s2_p1_opt1_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u66_s2_p1_opt1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u66_s2_p1_opt1_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u66_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perusahaan membayarkan gaji tepat waktu setiap akhir bulan.",
        targetHanzi = "这家 公司 每个 月底 都 按时 发 工资",
        targetPinyin = "Zhèjiā gōngsī měige yuèdǐ dōu ànshí fā gōngzī",
        wordChips = listOf("这家:Zhèjiā", "公司:gōngsī", "每个:měige", "月底:yuèdǐ", "都:dōu", "按时:ànshí", "发:fā", "工资:gōngzī"),
        correctAnswer = "这家,公司,每个,月底,都,按时,发,工资",
        audioToSpeak = "这家公司每个月底都按时发工资。"
    ),

    Exercise(
        id = "u66_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s2_p1_m3_1", "工资", "gōngzī", "gaji / upah"),
            MatchPairItem("u66_s2_p1_m3_2", "喊", "hǎn", "berteriak / memanggil"),
            MatchPairItem("u66_s2_p1_m3_3", "按时", "ànshí", "tepat waktu"),
            MatchPairItem("u66_s2_p1_m3_4", "名字", "míngzi", "nama")
        )
    ),

    Exercise(
        id = "u66_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gaji / upah",
        sentenceWithBlank = "工资 (________)",
        targetHanzi = "工资",
        targetPinyin = "gōngzī",
        correctAnswer = "gongzi",
        keyboardKeys = listOf("g", "o", "n", "z", "i", "a", "e", "u", "b", "d", "h", "j"),
        audioToSpeak = "工资"
    ),

    Exercise(
        id = "u66_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Terdengar seseorang sedang memanggil namamu di luar pintu.",
        targetHanzi = "我 听见 门外 有人 正在 大声 喊 你 名字",
        targetPinyin = "Wǒ tīngjiàn ménwài yǒurén zhèngzài dàshēng hǎn nǐ míngzi",
        wordChips = listOf("我:Wǒ", "听见:tīngjiàn", "门外:ménwài", "有人:yǒurén", "正在:zhèngzài", "大声:dàshēng", "喊:hǎn", "你:nǐ", "名字:míngzi"),
        correctAnswer = "我,听见,门外,有人,正在,大声,喊,你,名字",
        illustrationRes = 0,
        audioToSpeak = "我听见门外有人正在大声喊你名字。"
    ),

    Exercise(
        id = "u66_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "拿到 第一笔 工资 后 她 给 父母 买 了 礼物 。",
        targetPinyin = "Nádào dì-yībǐ gōngzī hòu tā gěi fùmǔ mǎi le lǐwù .",
        targetTranslation = "Setelah menerima gaji pertama dia membelikan hadiah untuk orang tua.",
        correctAnswer = "Nádào dì-yībǐ gōngzī hòu tā gěi fùmǔ mǎi le lǐwù .\n拿到 第一笔 工资 后 她 给 父母 买 了 礼物 。",
        options = listOf(
            "Nádào dì-yībǐ gōngzī hòu tā gěi fùmǔ mǎi le lǐwù .\n拿到 第一笔 工资 后 她 给 父母 买 了 礼物 。",
            "Wánchéng dì-yīpiān zuòwén hòu tā gěi lǎoshī jiāo le zuòyè .\n完成 第一篇 作文 后 她 给 老师 交 了 作业 。",
            "Dàodá mùdìdì jīchǎng hòu tā gěi péngyou fā le duǎnxìn .\n到达 目的地 机场 后 她 给 朋友 发 了 短信 。"
        ),
        audioToSpeak = "拿到第一笔工资后她给父母买了礼物。"
    ),

    Exercise(
        id = "u66_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喊",
        targetPinyin = "hǎn",
        targetTranslation = "berteriak / memanggil",
        correctAnswer = "berteriak / memanggil",
        audioToSpeak = "喊",
        pictureOptions = listOf(
            PictureOption("u66_s2_p1_opt7_1", "berteriak / memanggil", "", R.drawable.art_body_mouth, true),
            PictureOption("u66_s2_p1_opt7_2", "pusat belanja", "", R.drawable.art_shop_mall, false),
            PictureOption("u66_s2_p1_opt7_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u66_s2_p1_opt7_4", "dingin", "", R.drawable.art_weather_cold, false)
        )
    ),

    Exercise(
        id = "u66_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berteriak / memanggil",
        sentenceWithBlank = "喊 (________)",
        targetHanzi = "喊",
        targetPinyin = "hǎn",
        correctAnswer = "han",
        keyboardKeys = listOf("h", "a", "n", "e", "i", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "喊"
    ),

    Exercise(
        id = "u66_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di ruang perpustakaan harap jangan berteriak dengan suara keras.",
        targetHanzi = "在 图书馆 里 请 不要 大声 喊叫",
        targetPinyin = "Zài túshūguǎn li qǐng búyào dàshēng hǎnjiào",
        wordChips = listOf("在:Zài", "图书馆:túshūguǎn", "里:li", "请:qǐng", "不要:búyào", "大声:dàshēng", "喊叫:hǎnjiào"),
        correctAnswer = "在,图书馆,里,请,不要,大声,喊叫",
        audioToSpeak = "在图书馆里请不要大声喊叫。"
    ),

    Exercise(
        id = "u66_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s2_p1_m10_1", "工资", "gōngzī", "gaji / upah"),
            MatchPairItem("u66_s2_p1_m10_2", "喊", "hǎn", "berteriak / memanggil"),
            MatchPairItem("u66_s2_p1_m10_3", "月底", "yuèdǐ", "akhir bulan"),
            MatchPairItem("u66_s2_p1_m10_4", "门外", "ménwài", "di luar pintu")
        )
    )
)

val bab66Stage2Part2Exercises = listOf(
    Exercise(
        id = "u66_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好处",
        targetPinyin = "hǎochù",
        targetTranslation = "manfaat / keuntungan",
        correctAnswer = "manfaat / keuntungan",
        audioToSpeak = "好处",
        pictureOptions = listOf(
            PictureOption("u66_s2_p2_opt1_1", "manfaat / keuntungan", "", R.drawable.art_med_healthy, true),
            PictureOption("u66_s2_p2_opt1_2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u66_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u66_s2_p2_opt1_4", "stasiun", "", R.drawable.art_trans_train_station, false)
        )
    ),

    Exercise(
        id = "u66_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rutin berolahraga setiap pagi membawa banyak manfaat bagi kesehatan.",
        targetHanzi = "每天 坚持 锻炼 对 身体 有 很多 好处",
        targetPinyin = "Měitiān jiānchí duànliàn duì shēntǐ yǒu hěnduō hǎochù",
        wordChips = listOf("每天:Měitiān", "坚持:jiānchí", "锻炼:duànliàn", "对:duì", "身体:shēntǐ", "有:yǒu", "很多:hěnduō", "好处:hǎochù"),
        correctAnswer = "每天,坚持,锻炼,对,身体,有,很多,好处",
        audioToSpeak = "每天坚持锻炼对身体有很多好处。"
    ),

    Exercise(
        id = "u66_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s2_p2_m3_1", "好处", "hǎochù", "manfaat / keuntungan"),
            MatchPairItem("u66_s2_p2_m3_2", "合格", "hégé", "memenuhi syarat"),
            MatchPairItem("u66_s2_p2_m3_3", "锻炼", "duànliàn", "berolahraga"),
            MatchPairItem("u66_s2_p2_m3_4", "质量", "zhìliàng", "kualitas")
        )
    ),

    Exercise(
        id = "u66_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "manfaat / keuntungan",
        sentenceWithBlank = "好处 (________)",
        targetHanzi = "好处",
        targetPinyin = "hǎochù",
        correctAnswer = "haochu",
        keyboardKeys = listOf("h", "a", "o", "c", "u", "e", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "好处"
    ),

    Exercise(
        id = "u66_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua produk pabrik ini telah lulus pemeriksaan kualitas dengan layak.",
        targetHanzi = "这批 产品 的 质量 检查 全部 合格",
        targetPinyin = "Zhèpī chǎnpǐn de zhìliàng jiǎnchá quánbù hégé",
        wordChips = listOf("这批:Zhèpī", "产品:chǎnpǐn", "的:de", "质量:zhìliàng", "检查:jiǎnchá", "全部:quánbù", "合格:hégé"),
        correctAnswer = "这批,产品,的,质量,检查,全部,合格",
        illustrationRes = 0,
        audioToSpeak = "这批产品的质量检查全部合格。"
    ),

    Exercise(
        id = "u66_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 认真 培训 ， 他 成为 了 一名 合格 员工 。",
        targetPinyin = "Jīngguò rènzhēn péixùn , tā chéngwéi le yìmíng hégé yuángōng .",
        targetTranslation = "Setelah pelatihan ketat dia menjadi karyawan yang sangat kompeten.",
        correctAnswer = "Jīngguò rènzhēn péixùn , tā chéngwéi le yìmíng hégé yuángōng .\n经过 认真 培训 ， 他 成为 了 一名 合格 员工 。",
        options = listOf(
            "Jīngguò rènzhēn péixùn , tā chéngwéi le yìmíng hégé yuángōng .\n经过 认真 培训 ， 他 成为 了 一名 合格 员工 。",
            "Jīngguò màncháng lǚtú , tā dàodá le nàzuò měilì hǎidǎo .\n经过 漫长 旅途 ， 他 到达 了 那座 美丽 海岛 。",
            "Jīngguò zǐxì tiāoxuǎn , tā mǎixià le yíjiàn nuǎnhuo dàyī .\n经过 仔细 挑选 ， 他 买下 了 一件 暖和 大衣 。"
        ),
        audioToSpeak = "经过认真培训，他成为了一名合格员工。"
    ),

    Exercise(
        id = "u66_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合格",
        targetPinyin = "hégé",
        targetTranslation = "memenuhi syarat",
        correctAnswer = "memenuhi syarat",
        audioToSpeak = "合格",
        pictureOptions = listOf(
            PictureOption("u66_s2_p2_opt7_1", "memenuhi syarat", "", R.drawable.art_eval_trophy, true),
            PictureOption("u66_s2_p2_opt7_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u66_s2_p2_opt7_3", "panas", "", R.drawable.art_weather_hot, false),
            PictureOption("u66_s2_p2_opt7_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u66_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memenuhi syarat",
        sentenceWithBlank = "合格 (________)",
        targetHanzi = "合格",
        targetPinyin = "hégé",
        correctAnswer = "hege",
        keyboardKeys = listOf("h", "e", "g", "a", "i", "o", "u", "b", "d", "j", "l", "m"),
        audioToSpeak = "合格"
    ),

    Exercise(
        id = "u66_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menguasai bahasa asing membawa banyak keuntungan bagi perkembangan karier.",
        targetHanzi = "掌握 外语 对 职业 发展 有 很大 好处",
        targetPinyin = "Zhǎngwò wàiyǔ duì zhíyè fāzhǎn yǒu hěndà hǎochù",
        wordChips = listOf("掌握:Zhǎngwò", "外语:wàiyǔ", "对:duì", "职业:zhíyè", "发展:fāzhǎn", "有:yǒu", "很大:hěndà", "好处:hǎochù"),
        correctAnswer = "掌握,外语,对,职业,发展,有,很大,好处",
        audioToSpeak = "掌握外语对职业发展有很大好处。"
    ),

    Exercise(
        id = "u66_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u66_s2_p2_m10_1", "工资", "gōngzī", "gaji / upah"),
            MatchPairItem("u66_s2_p2_m10_2", "喊", "hǎn", "berteriak"),
            MatchPairItem("u66_s2_p2_m10_3", "好处", "hǎochù", "manfaat"),
            MatchPairItem("u66_s2_p2_m10_4", "合格", "hégé", "memenuhi syarat")
        )
    )
)
