package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab51Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (认得 -> mengenali rupa)
    Exercise(
        id = "u51_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认得",
        targetPinyin = "rènde",
        targetTranslation = "mengenali",
        correctAnswer = "mengenali",
        audioToSpeak = "认得",
        pictureOptions = listOf(
            PictureOption("u51_s4_p1_opt1", "mengenali", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u51_s4_p1_opt2", "jam", "", R.drawable.art_calendar_clock, false),
            PictureOption("u51_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u51_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Terpisah bertahun-tahun saya masih kenal dia.)
    Exercise(
        id = "u51_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terpisah bertahun-tahun, saya masih langsung mengenali dia.",
        targetHanzi = "分别 多 年 ， 我 还 一眼 认得 他 。",
        targetPinyin = "Fēnbié duō nián , wǒ hái yìyǎn rènde tā .",
        wordChips = listOf("分别:Fēnbié", "多:duō", "年:nián", "，:,", "我:wǒ", "还:hái", "一眼:yìyǎn", "认得:rènde", "他:tā", "。:."),
        correctAnswer = "分别,多,年,，,我,还,一眼,认得,他,。",
        audioToSpeak = "虽然分别了二十年，我还是一眼就认得当年的同桌好友。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Mengenali & Mengingat)
    Exercise(
        id = "u51_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s4_p1_m1", "认得", "rènde", "mengenali rupa"),
            MatchPairItem("u51_s4_p1_m2", "记", "jì", "mengingat / mencatat"),
            MatchPairItem("u51_s4_p1_m3", "语法", "yǔfǎ", "tata bahasa"),
            MatchPairItem("u51_s4_p1_m4", "教导", "jiàodǎo", "nasihat bimbingan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (mengenali -> rènde)
    Exercise(
        id = "u51_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengenali",
        sentenceWithBlank = "认得 (________)",
        targetHanzi = "认得",
        targetPinyin = "rènde",
        correctAnswer = "rende",
        keyboardKeys = listOf("r", "e", "n", "d", "a", "i", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "认得"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u51_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru berpesan pada semua agar ingat rumus tata bahasa.",
        targetHanzi = "老师 叮嘱 大家 牢牢 记 住 语法 。",
        targetPinyin = "Lǎoshī dīngzhǔ dàjiā láoláo jì zhù yǔfǎ .",
        wordChips = listOf("老师:Lǎoshī", "叮嘱:dīngzhǔ", "大家:dàjiā", "牢牢:láoláo", "记:jì", "住:zhù", "语法:yǔfǎ", "。:."),
        correctAnswer = "老师,叮嘱,大家,牢牢,记,住,语法,。",
        illustrationRes = 0,
        audioToSpeak = "老师提醒大家要把这几个核心的语法点牢牢记在脑海中。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u51_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 还 认得 石碑 上 的 古代 文字 吗 ？",
        targetPinyin = "Nǐ hái rènde shíbēi shang de gǔdài wénzì ma ?",
        targetTranslation = "Apakah kamu masih kenal aksara kuno di batu nisan?",
        correctAnswer = "Nǐ hái rènde shíbēi shang de gǔdài wénzì ma ?\n你 还 认得 石碑 上 的 古代 文字 吗 ？",
        options = listOf(
            "Nǐ hái rènde shíbēi shang de gǔdài wénzì ma ?\n你 还 认得 石碑 上 的 古代 文字 吗 ？",
            "Tā hái biànqīng diǎnjí lǐ de fánfù zhuànkè me ?\n他 还 辨清 典籍 里 的 繁复 篆刻 么 ？",
            "Shuí hái shíji juànzōng zhōng de móhu yìnzhāng ne ?\n谁 还 识记 卷宗 中 的 模糊 印章 呢 ？"
        ),
        audioToSpeak = "你还认得石碑上的古代文字吗？"
    ),

    // 7. Soal 7: Pilihan Gambar (记 -> mengingat / mencatat)
    Exercise(
        id = "u51_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "记",
        targetPinyin = "jì",
        targetTranslation = "mencatat",
        correctAnswer = "mencatat",
        audioToSpeak = "记",
        pictureOptions = listOf(
            PictureOption("u51_s4_p1_opt7_1", "mencatat", "", R.drawable.art_edu_notebook, true),
            PictureOption("u51_s4_p1_opt7_2", "kalender", "", R.drawable.ic_cal_date, false),
            PictureOption("u51_s4_p1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u51_s4_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (mengingat -> jì)
    Exercise(
        id = "u51_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengingat / mencatat",
        sentenceWithBlank = "记 (________)",
        targetHanzi = "记",
        targetPinyin = "jì",
        correctAnswer = "ji",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "记"
    ),

    // 9. Soal 9: Susun Kalimat (Saya akan ingat baik nasihat orang tua.)
    Exercise(
        id = "u51_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya akan mencamkan dengan sungguh nasihat orang tua.",
        targetHanzi = "我会 用心 记 下 父母 的 珍贵 教导 。",
        targetPinyin = "Wǒhuì yòngxīn jì xià fùmǔ de zhēnguì jiàodǎo .",
        wordChips = listOf("我会:Wǒhuì", "用心:yòngxīn", "记:jì", "下:xià", "父母:fùmǔ", "的:de", "珍贵:zhēnguì", "教导:jiàodǎo", "。:."),
        correctAnswer = "我会,用心,记,下,父母,的,珍贵,教导,。",
        audioToSpeak = "我会用心记下父母的珍贵教导。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Mengenali & Mengingat)
    Exercise(
        id = "u51_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s4_p1_m10_1", "认得", "rènde", "mengenali"),
            MatchPairItem("u51_s4_p1_m10_2", "记", "jì", "mengingat"),
            MatchPairItem("u51_s4_p1_m3", "文字", "wénzì", "aksara"),
            MatchPairItem("u51_s4_p1_m4", "父母", "fùmǔ", "orang tua")
        )
    )
)

val bab51Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (突然 -> tiba-tiba mendadak)
    Exercise(
        id = "u51_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "突然",
        targetPinyin = "tūrán",
        targetTranslation = "tiba-tiba",
        correctAnswer = "tiba-tiba",
        audioToSpeak = "突然",
        pictureOptions = listOf(
            PictureOption("u51_s4_p2_opt1", "tiba-tiba", "", R.drawable.ic_weather_overcast_cloud, true),
            PictureOption("u51_s4_p2_opt2", "matahari", "", R.drawable.art_sun_morning, false),
            PictureOption("u51_s4_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u51_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Sebelum pergi jangan sampai lupa bawa kunci.)
    Exercise(
        id = "u51_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum bepergian keluar, jangan lupa membawa kunci.",
        targetHanzi = "出门 之前 ， 千万 别 忘记 带 钥匙 。",
        targetPinyin = "Chūmén zhīqián , qiānwàn bié wàngjì dài yàoshi .",
        wordChips = listOf("出门:Chūmén", "之前:zhīqián", "，:,", "千万:qiānwàn", "别:bié", "忘记:wàngjì", "带:dài", "钥匙:yàoshi", "。:."),
        correctAnswer = "出门,之前,，,千万,别,忘记,带,钥匙,。",
        audioToSpeak = "出门前千叮咛万嘱咐，千万别把随身钥匙和钱包忘记了。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Lupa & Tiba-tiba)
    Exercise(
        id = "u51_s4_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s4_p2_m1", "忘记", "wàngjì", "lupa / melupakan"),
            MatchPairItem("u51_s4_p2_m2", "突然", "tūrán", "tiba-tiba / mendadak"),
            MatchPairItem("u51_s4_p2_m3_1", "钥匙", "yàoshi", "kunci"),
            MatchPairItem("u51_s4_p2_m4", "大雨", "dàyǔ", "hujan lebat")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (lupa -> wàngjì)
    Exercise(
        id = "u51_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lupa / melupakan",
        sentenceWithBlank = "忘记 (________)",
        targetHanzi = "忘记",
        targetPinyin = "wàngjì",
        correctAnswer = "wangji",
        keyboardKeys = listOf("w", "a", "n", "g", "j", "i", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "忘记"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u51_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Langit cerah tiba-tiba turun hujan lebat deras.",
        targetHanzi = "晴朗 天空 突然 下 起 倾盆 大雨 。",
        targetPinyin = "Qínglǎng tiānkōng tūrán xià qǐ qīngpén dàyǔ .",
        wordChips = listOf("晴朗:Qínglǎng", "天空:tiānkōng", "突然:tūrán", "下:xià", "起:qǐ", "倾盆:qīngpén", "大雨:dàyǔ", "。:."),
        correctAnswer = "晴朗,天空,突然,下,起,倾盆,大雨,。",
        illustrationRes = 0,
        audioToSpeak = "晴朗的天空中突然乌云密布，毫无预兆地下起了倾盆大雨。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u51_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "永远 不要 忘记 那些 帮助 过 你 的 人 。",
        targetPinyin = "Yǒngyuǎn búyào wàngjì nàxiē bāngzhù guò nǐ de rén .",
        targetTranslation = "Jangan pernah lupa orang yang membantumu.",
        correctAnswer = "Yǒngyuǎn búyào wàngjì nàxiē bāngzhù guò nǐ de rén .\n永远 不要 忘记 那些 帮助 过 你 的 人 。",
        options = listOf(
            "Yǒngyuǎn búyào wàngjì nàxiē bāngzhù guò nǐ de rén .\n永远 不要 忘记 那些 帮助 过 你 的 人 。",
            "Píngshēng qièmò yíwàng nàxiē tíxié guò ěr de shī .\n平生 切莫 遗忘 那些 提携 过 尔 的 师 。",
            "Cǐshēng juéwù wànghuái nàxiē guānzhào guò nóng de péng .\n此生 决勿 忘怀 那些 关照 过 侬 的 朋 。"
        ),
        audioToSpeak = "永远不要忘记那些帮助过你的人。"
    ),

    // 7. Soal 7: Pilihan Gambar (忘记 -> lupa melupakan)
    Exercise(
        id = "u51_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "忘记",
        targetPinyin = "wàngjì",
        targetTranslation = "lupa",
        correctAnswer = "lupa",
        audioToSpeak = "忘记",
        pictureOptions = listOf(
            PictureOption("u51_s4_p2_opt7_1", "lupa", "", R.drawable.art_body_face, true),
            PictureOption("u51_s4_p2_opt7_2", "jam", "", R.drawable.art_calendar_clock, false),
            PictureOption("u51_s4_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u51_s4_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (tiba-tiba -> tūrán)
    Exercise(
        id = "u51_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tiba-tiba / mendadak",
        sentenceWithBlank = "突然 (________)",
        targetHanzi = "突然",
        targetPinyin = "tūrán",
        correctAnswer = "turan",
        keyboardKeys = listOf("t", "u", "r", "a", "n", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "突然"
    ),

    // 9. Soal 9: Susun Kalimat (Lampu padam mendadak kamar jadi gelap.)
    Exercise(
        id = "u51_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lampu di kamar mendadak padam dan berubah gelap.",
        targetHanzi = "屋里 的 电灯 突然 熄灭 变 黑 了 。",
        targetPinyin = "Wūli de diàndēng tūrán xīmiè biàn hēi le .",
        wordChips = listOf("屋里:Wūli", "的:de", "电灯:diàndēng", "突然:tūrán", "熄灭:xīmiè", "变:biàn", "黑:hēi", "了:le", "。:."),
        correctAnswer = "屋里,的,电灯,突然,熄灭,变,黑,了,。",
        audioToSpeak = "屋里的电灯突然熄灭变黑了。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Lupa & Tiba-tiba)
    Exercise(
        id = "u51_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u51_s4_p2_m10_1", "忘记", "wàngjì", "melupakan"),
            MatchPairItem("u51_s4_p2_m10_2", "突然", "tūrán", "mendadak"),
            MatchPairItem("u51_s4_p2_m3", "倾盆", "qīngpén", "sangat lebat"),
            MatchPairItem("u51_s4_p2_m4", "电灯", "diàndēng", "lampu listrik")
        )
    )
)
