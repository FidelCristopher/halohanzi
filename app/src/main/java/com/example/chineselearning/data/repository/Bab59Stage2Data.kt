package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab59Stage2Part1Exercises = listOf(
    Exercise(
        id = "u59_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "敢",
        targetPinyin = "gǎn",
        targetTranslation = "berani",
        correctAnswer = "berani",
        audioToSpeak = "敢",
        pictureOptions = listOf(
            PictureOption("u59_s2_p1_opt1_1", "berani", "", R.drawable.art_sport_running, true),
            PictureOption("u59_s2_p1_opt1_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u59_s2_p1_opt1_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u59_s2_p1_opt1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u59_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat belajar bahasa asing kita harus berani berbicara lantang.",
        targetHanzi = "学习 外语 要 敢 于 大声 开口 说",
        targetPinyin = "Xuéxí wàiyǔ yào gǎn yú dàshēng kāikǒu shuō",
        wordChips = listOf("学习:Xuéxí", "外语:wàiyǔ", "要:yào", "敢:gǎn", "于:yú", "大声:dàshēng", "开口:kāikǒu", "说:shuō"),
        correctAnswer = "学习,外语,要,敢,于,大声,开口,说",
        audioToSpeak = "学习外语要敢于大声开口说。"
    ),

    Exercise(
        id = "u59_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s2_p1_m3_1", "敢", "gǎn", "berani"),
            MatchPairItem("u59_s2_p1_m3_2", "积极", "jījí", "aktif / positif"),
            MatchPairItem("u59_s2_p1_m3_3", "参与", "cānyù", "ikut serta"),
            MatchPairItem("u59_s2_p1_m3_4", "讨论", "tǎolùn", "berdiskusi")
        )
    ),

    Exercise(
        id = "u59_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berani",
        sentenceWithBlank = "敢 (________)",
        targetHanzi = "敢",
        targetPinyin = "gǎn",
        correctAnswer = "gan",
        keyboardKeys = listOf("g", "a", "n", "e", "i", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "敢"
    ),

    Exercise(
        id = "u59_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia selalu bersikap positif dan aktif mengikuti kegiatan kelas.",
        targetHanzi = "她 总是 积极 参加 班级 的 活动",
        targetPinyin = "Tā zǒngshì jījí cānjiā bānjí de huódòng",
        wordChips = listOf("她:Tā", "总是:zǒngshì", "积极:jījí", "参加:cānjiā", "班级:bānjí", "的:de", "活动:huódòng"),
        correctAnswer = "她,总是,积极,参加,班级,的,活动",
        illustrationRes = 0,
        audioToSpeak = "她总是积极参加班级的活动。"
    ),

    Exercise(
        id = "u59_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "面对 困难 我们 要 保持 积极 心态",
        targetPinyin = "Miànduì kùnnan wǒmen yào bǎochí jījí xīntài",
        targetTranslation = "Menghadapi kesulitan kita harus menjaga sikap yang positif.",
        correctAnswer = "Miànduì kùnnan wǒmen yào bǎochí jījí xīntài\n面对 困难 我们 要 保持 积极 心态",
        options = listOf(
            "Miànduì kùnnan wǒmen yào bǎochí jījí xīntài\n面对 困难 我们 要 保持 积极 心态",
            "Dàodá chēzhàn dàjiā xiān bànlǐ dēngjī shǒuxù\n到达 车站 大家 先 办理 登机 手续",
            "Zhōumò xiàwǔ wǒmen qù shūdiàn gòumǎi cídiǎn\n周末 下午 我们 去 书店 购买 词典"
        ),
        audioToSpeak = "面对困难，我们要保持积极心态。"
    ),

    Exercise(
        id = "u59_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "积极",
        targetPinyin = "jījí",
        targetTranslation = "positif aktif",
        correctAnswer = "positif aktif",
        audioToSpeak = "积极",
        pictureOptions = listOf(
            PictureOption("u59_s2_p1_opt7_1", "positif aktif", "", R.drawable.art_edu_study, true),
            PictureOption("u59_s2_p1_opt7_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u59_s2_p1_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u59_s2_p1_opt7_4", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),

    Exercise(
        id = "u59_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "positif / aktif",
        sentenceWithBlank = "积极 (________)",
        targetHanzi = "积极",
        targetPinyin = "jījí",
        correctAnswer = "jiji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "积极"
    ),

    Exercise(
        id = "u59_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Adik laki-laki berani mencoba berenang di kolam yang dalam.",
        targetHanzi = "弟弟 敢 尝试 在 深水区 游泳",
        targetPinyin = "Dìdi gǎn chángshì zài shēnshuǐqū yóuyǒng",
        wordChips = listOf("弟弟:Dìdi", "敢:gǎn", "尝试:chángshì", "在:zài", "深水区:shēnshuǐqū", "游泳:yóuyǒng"),
        correctAnswer = "弟弟,敢,尝试,在,深水区,游泳",
        audioToSpeak = "弟弟敢尝试在深水区游泳。"
    ),

    Exercise(
        id = "u59_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s2_p1_m10_1", "敢", "gǎn", "berani"),
            MatchPairItem("u59_s2_p1_m10_2", "积极", "jījí", "aktif positif"),
            MatchPairItem("u59_s2_p1_m10_3", "心态", "xīntài", "sikap mental"),
            MatchPairItem("u59_s2_p1_m10_4", "尝试", "chángshì", "mencoba")
        )
    )
)

val bab59Stage2Part2Exercises = listOf(
    Exercise(
        id = "u59_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "将要",
        targetPinyin = "jiāngyào",
        targetTranslation = "akan segera",
        correctAnswer = "akan segera",
        audioToSpeak = "将要",
        pictureOptions = listOf(
            PictureOption("u59_s2_p2_opt1_1", "akan segera", "", R.drawable.art_calendar_clock, true),
            PictureOption("u59_s2_p2_opt1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u59_s2_p2_opt1_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u59_s2_p2_opt1_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u59_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semester baru akan segera dimulai minggu depan.",
        targetHanzi = "新的 学期 下周 就 将要 开始 了",
        targetPinyin = "Xīnde xuéqī xiàzhōu jiù jiāngyào kāishǐ le",
        wordChips = listOf("新的:Xīnde", "学期:xuéqī", "下周:xiàzhōu", "就:jiù", "将要:jiāngyào", "开始:kāishǐ", "了:le"),
        correctAnswer = "新的,学期,下周,就,将要,开始,了",
        audioToSpeak = "新的学期下周就将要开始了。"
    ),

    Exercise(
        id = "u59_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s2_p2_m3_1", "将要", "jiāngyào", "akan / segera"),
            MatchPairItem("u59_s2_p2_m3_2", "懒", "lǎn", "malas"),
            MatchPairItem("u59_s2_p2_m3_3", "学期", "xuéqī", "semester"),
            MatchPairItem("u59_s2_p2_m3_4", "勤奋", "qínfèn", "rajin tekun")
        )
    ),

    Exercise(
        id = "u59_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akan / segera",
        sentenceWithBlank = "将要 (________)",
        targetHanzi = "将要",
        targetPinyin = "jiāngyào",
        correctAnswer = "jiangyao",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "y", "o", "e", "u", "b", "d", "h"),
        audioToSpeak = "将要"
    ),

    Exercise(
        id = "u59_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca sangat dingin sehingga hari ini dia agak malas keluar rumah.",
        targetHanzi = "天气 太 冷 他 今天 懒 得 出门",
        targetPinyin = "Tiānqì tài lěng tā jīntiān lǎn de chūmén",
        wordChips = listOf("天气:Tiānqì", "太:tài", "冷:lěng", "他:tā", "今天:jīntiān", "懒:lǎn", "得:de", "出门:chūmén"),
        correctAnswer = "天气,太,冷,他,今天,懒,得,出门",
        illustrationRes = 0,
        audioToSpeak = "天气太冷，他今天懒得出门。"
    ),

    Exercise(
        id = "u59_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "如果 太 懒 不 练习 很 难 掌握 技能",
        targetPinyin = "Rúguǒ tài lǎn bù liànxí hěn nán zhǎngwò jìnéng",
        targetTranslation = "Jika malas berlatih maka sulit menguasai keterampilan baru.",
        correctAnswer = "Rúguǒ tài lǎn bù liànxí hěn nán zhǎngwò jìnéng\n如果 太 懒 不 练习 很 难 掌握 技能",
        options = listOf(
            "Rúguǒ tài lǎn bù liànxí hěn nán zhǎngwò jìnéng\n如果 太 懒 不 练习 很 难 掌握 技能",
            "Zhǐyào kěn nǔlì duō fùxí yí dìng qǔdé jìnbù\n只要 肯 努力 多 复习 一 定 取得 进步",
            "Suīrán gāng xiàyǔ dàn kōngqì biàn de shífēn qīngxīn\n虽然 刚 下雨 但 空气 变 得 十分 清新"
        ),
        audioToSpeak = "如果太懒不练习，很难掌握技能。"
    ),

    Exercise(
        id = "u59_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "懒",
        targetPinyin = "lǎn",
        targetTranslation = "malas",
        correctAnswer = "malas",
        audioToSpeak = "懒",
        pictureOptions = listOf(
            PictureOption("u59_s2_p2_opt7_1", "malas", "", R.drawable.art_action_sleep, true),
            PictureOption("u59_s2_p2_opt7_2", "piala", "", R.drawable.art_trophy_celebration, false),
            PictureOption("u59_s2_p2_opt7_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u59_s2_p2_opt7_4", "tiket", "", R.drawable.art_tour_flight_ticket, false)
        )
    ),

    Exercise(
        id = "u59_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "malas",
        sentenceWithBlank = "懒 (________)",
        targetHanzi = "懒",
        targetPinyin = "lǎn",
        correctAnswer = "lan",
        keyboardKeys = listOf("l", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "懒"
    ),

    Exercise(
        id = "u59_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pertunjukan seni tahunan akan segera berlangsung di aula.",
        targetHanzi = "年度 文艺 演出 将要 在 礼堂 举行",
        targetPinyin = "Niándù wényì yǎnchū jiāngyào zài lǐtáng jǔxíng",
        wordChips = listOf("年度:Niándù", "文艺:wényì", "演出:yǎnchū", "将要:jiāngyào", "在:zài", "礼堂:lǐtáng", "举行:jǔxíng"),
        correctAnswer = "年度,文艺,演出,将要,在,礼堂,举行",
        audioToSpeak = "年度文艺演出将要在礼堂举行。"
    ),

    Exercise(
        id = "u59_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u59_s2_p2_m10_1", "敢", "gǎn", "berani"),
            MatchPairItem("u59_s2_p2_m10_2", "积极", "jījí", "positif"),
            MatchPairItem("u59_s2_p2_m10_3", "将要", "jiāngyào", "akan segera"),
            MatchPairItem("u59_s2_p2_m10_4", "懒", "lǎn", "malas")
        )
    )
)
