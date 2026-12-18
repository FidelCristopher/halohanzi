package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab81Stage3Part1Exercises = listOf(
    Exercise(
        id = "u81_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "及时",
        targetPinyin = "jíshí",
        targetTranslation = "tepat waktu / segera",
        correctAnswer = "tepat waktu / segera",
        audioToSpeak = "及时",
        pictureOptions = listOf(
            PictureOption("u81_s3_p1_opt1_1", "tepat waktu / segera", "", R.drawable.art_time_clock, true),
            PictureOption("u81_s3_p1_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u81_s3_p1_opt1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u81_s3_p1_opt1_4", "murid", "", R.drawable.art_person_murid, false)
        )
    ),

    Exercise(
        id = "u81_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika jadwal penerbangan berubah, pihak maskapai akan segera memberi tahu.",
        targetHanzi = "航班 变动 时 ， 公司 会 及时 通知 乘客 。",
        targetPinyin = "Hángbān biàndòng shí , gōngsī huì jíshí tōngzhī chéngkè .",
        wordChips = listOf("航班:Hángbān", "变动:biàndòng", "时:shí", "，:,", "公司:gōngsī", "会:huì", "及时:jíshí", "通知:tōngzhī", "乘客:chéngkè", "。:."),
        correctAnswer = "航班,变动,时,，,公司,会,及时,通知,乘客,。",
        audioToSpeak = "航班变动时，公司会及时通知乘客。"
    ),

    Exercise(
        id = "u81_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s3_p1_m3_1", "及时", "jíshí", "tepat waktu / segera"),
            MatchPairItem("u81_s3_p1_m3_2", "降价", "jiàngjià", "turun harga / diskon"),
            MatchPairItem("u81_s3_p1_m3_3", "通知", "tōngzhī", "memberi tahu"),
            MatchPairItem("u81_s3_p1_m3_4", "优惠", "yōuhuì", "promo / potongan")
        )
    ),

    Exercise(
        id = "u81_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tepat waktu / segera",
        sentenceWithBlank = "及时 (________)",
        targetHanzi = "及时",
        targetPinyin = "jíshí",
        correctAnswer = "jishi",
        keyboardKeys = listOf("j", "i", "s", "h", "a", "e", "o", "u", "n", "g", "d", "t"),
        audioToSpeak = "及时"
    ),

    Exercise(
        id = "u81_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mumpung tiket pesawat sedang turun harga, ayo pesan lebih awal.",
        targetHanzi = "趁着 机票 降价 ， 我们 赶紧 提前 订 吧 。",
        targetPinyin = "Chènzhe jīpiào jiàngjià , wǒmen gǎnjǐn tíqián dìng ba .",
        wordChips = listOf("趁着:Chènzhe", "机票:jīpiào", "降价:jiàngjià", "，:,", "我们:wǒmen", "赶紧:gǎnjǐn", "提前:tíqián", "订:dìng", "吧:ba", "。:."),
        correctAnswer = "趁着,机票,降价,，,我们,赶紧,提前,订,吧,。",
        illustrationRes = 0,
        audioToSpeak = "趁着机票降价，我们赶紧提前订吧。"
    ),

    Exercise(
        id = "u81_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "幸亏 我们 及时 赶到 机场 ， 没有 误机 。",
        targetPinyin = "Xìngkuī wǒmen jíshí gǎndào jīchǎng , méiyǒu wùjī .",
        targetTranslation = "Untungnya kami tiba di bandara tepat waktu sehingga tidak ketinggalan pesawat.",
        correctAnswer = "Xìngkuī wǒmen jíshí gǎndào jīchǎng , méiyǒu wùjī .\n幸亏 我们 及时 赶到 机场 ， 没有 误机 。",
        options = listOf(
            "Xìngkuī wǒmen jíshí gǎndào jīchǎng , méiyǒu wùjī .\n幸亏 我们 及时 赶到 机场 ， 没有 误机 。",
            "Gēge měi gè xīngqītiān dōu qù yóuyǒngguǎn liànxí .\n哥哥 每 个 星期天 都 去 游泳馆 练习 。",
            "Zhè jiàn chènshān de yánsè fēicháng shìhé nǐ .\n这 件 衬衫 的 颜色 非常 适合 你 。"
        ),
        audioToSpeak = "幸亏我们及时赶到机场，没有误机。"
    ),

    Exercise(
        id = "u81_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "降价",
        targetPinyin = "jiàngjià",
        targetTranslation = "turun harga",
        correctAnswer = "turun harga",
        audioToSpeak = "降价",
        pictureOptions = listOf(
            PictureOption("u81_s3_p1_opt7_1", "turun harga", "", R.drawable.art_yuan_currency, true),
            PictureOption("u81_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u81_s3_p1_opt7_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u81_s3_p1_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u81_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "turun harga / diskon",
        sentenceWithBlank = "降价 (________)",
        targetHanzi = "降价",
        targetPinyin = "jiàngjià",
        correctAnswer = "jiangjia",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "e", "o", "u", "b", "c", "h", "l"),
        audioToSpeak = "降价"
    ),

    Exercise(
        id = "u81_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pada musim sepi pariwisata, banyak hotel dan tiket pesawat turun harga.",
        targetHanzi = "旅游 淡季 时 ， 很多 机票 都 降价 了 。",
        targetPinyin = "Lǚyóu dànjì shí , hěnduō jīpiào dōu jiàngjià le .",
        wordChips = listOf("旅游:Lǚyóu", "淡季:dànjì", "时:shí", "，:,", "很多:hěnduō", "机票:jīpiào", "都:dōu", "降价:jiàngjià", "了:le", "。:."),
        correctAnswer = "旅游,淡季,时,，,很多,机票,都,降价,了,。",
        audioToSpeak = "旅游淡季时，很多机票都降价了。"
    ),

    Exercise(
        id = "u81_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s3_p1_m10_1", "及时", "jíshí", "segera / tepat waktu"),
            MatchPairItem("u81_s3_p1_m10_2", "降价", "jiàngjià", "penurunan harga"),
            MatchPairItem("u81_s3_p1_m10_3", "趁着", "chènzhe", "mumpung"),
            MatchPairItem("u81_s3_p1_m10_4", "淡季", "dànjì", "musim sepi")
        )
    )
)

val bab81Stage3Part2Exercises = listOf(
    Exercise(
        id = "u81_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "降落",
        targetPinyin = "jiàngluò",
        targetTranslation = "mendarat",
        correctAnswer = "mendarat",
        audioToSpeak = "降落",
        pictureOptions = listOf(
            PictureOption("u81_s3_p2_opt1_1", "mendarat", "", R.drawable.art_pos_down, true),
            PictureOption("u81_s3_p2_opt1_2", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u81_s3_p2_opt1_3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u81_s3_p2_opt1_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u81_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pesawat baru saja mendarat dengan selamat di bandara.",
        targetHanzi = "飞机 刚刚 在 机场 安全 降落 了 。",
        targetPinyin = "Fēijī gānggāng zài jīchǎng ānquán jiàngluò le .",
        wordChips = listOf("飞机:Fēijī", "刚刚:gānggāng", "在:zài", "机场:jīchǎng", "安全:ānquán", "降落:jiàngluò", "了:le", "。:."),
        correctAnswer = "飞机,刚刚,在,机场,安全,降落,了,。",
        audioToSpeak = "飞机刚刚在机场安全降落了。"
    ),

    Exercise(
        id = "u81_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s3_p2_m3_1", "降落", "jiàngluò", "mendarat"),
            MatchPairItem("u81_s3_p2_m3_2", "旅客", "lǚkè", "pelancong / penumpang"),
            MatchPairItem("u81_s3_p2_m3_3", "安全", "ānquán", "selamat / aman"),
            MatchPairItem("u81_s3_p2_m3_4", "大厅", "dàtīng", "aula / lobi")
        )
    ),

    Exercise(
        id = "u81_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendarat",
        sentenceWithBlank = "降落 (________)",
        targetHanzi = "降落",
        targetPinyin = "jiàngluò",
        correctAnswer = "jiangluo",
        keyboardKeys = listOf("j", "i", "a", "n", "g", "l", "u", "o", "e", "b", "c", "h"),
        audioToSpeak = "降落"
    ),

    Exercise(
        id = "u81_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di ruang tunggu bandara terdapat banyak pelancong dari berbagai negara.",
        targetHanzi = "候机 大厅 里 有 很多 来自 各国 的 旅客 。",
        targetPinyin = "Hòujī dàtīng lǐ yǒu hěnduō láizì gèguó de lǚkè .",
        wordChips = listOf("候机:Hòujī", "大厅:dàtīng", "里:lǐ", "有:yǒu", "很多:hěnduō", "来自:láizì", "各国:gèguó", "的:de", "旅客:lǚkè", "。:."),
        correctAnswer = "候机,大厅,里,有,很多,来自,各国,的,旅客,。",
        illustrationRes = 0,
        audioToSpeak = "候机大厅里有很多来自各国的旅客。"
    ),

    Exercise(
        id = "u81_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "飞机 即将 降落 ， 请 旅客 们 回到 座位 。",
        targetPinyin = "Fēijī jíjiāng jiàngluò , qǐng lǚkè men huídào zuòwèi .",
        targetTranslation = "Pesawat akan segera mendarat, para penumpang harap kembali ke kursi.",
        correctAnswer = "Fēijī jíjiāng jiàngluò , qǐng lǚkè men huídào zuòwèi .\n飞机 即将 降落 ， 请 旅客 们 回到 座位 。",
        options = listOf(
            "Fēijī jíjiāng jiàngluò , qǐng lǚkè men huídào zuòwèi .\n飞机 即将 降落 ， 请 旅客 们 回到 座位 。",
            "Māma zài chúfáng lǐ zuò le yì zhuō fēngshèng wǎncān .\n妈妈 在 厨房 里 做 了 一 桌 丰盛 晚餐 。",
            "Zuótiān xiàwǔ wǒ hé péngyou qù diànyǐngyuàn kàn diànyǐng .\n昨天 下午 我 和 朋友 去 电影院 看 电影 。"
        ),
        audioToSpeak = "飞机即将降落，请旅客们回到座位。"
    ),

    Exercise(
        id = "u81_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅客",
        targetPinyin = "lǚkè",
        targetTranslation = "pelancong",
        correctAnswer = "pelancong",
        audioToSpeak = "旅客",
        pictureOptions = listOf(
            PictureOption("u81_s3_p2_opt7_1", "pelancong", "", R.drawable.art_two_friends, true),
            PictureOption("u81_s3_p2_opt7_2", "mandi", "", R.drawable.art_clean_bath, false),
            PictureOption("u81_s3_p2_opt7_3", "ujian", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u81_s3_p2_opt7_4", "bibi", "", R.drawable.art_rel_aunt, false)
        )
    ),

    Exercise(
        id = "u81_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pelancong / penumpang",
        sentenceWithBlank = "旅客 (________)",
        targetHanzi = "旅客",
        targetPinyin = "lǚkè",
        correctAnswer = "lvke",
        keyboardKeys = listOf("l", "v", "k", "e", "u", "a", "i", "o", "n", "g", "d", "t"),
        audioToSpeak = "旅客"
    ),

    Exercise(
        id = "u81_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Petugas bandara dengan ramah membantu para pelancong memeriksa paspor.",
        targetHanzi = "工作 人员 热情 帮助 旅客 办理 手续 。",
        targetPinyin = "Gōngzuò rényuán rèqíng bāngzhù lǚkè bànlǐ shǒuxù .",
        wordChips = listOf("工作:Gōngzuò", "人员:rényuán", "热情:rèqíng", "帮助:bāngzhù", "旅客:lǚkè", "办理:bànlǐ", "手续:shǒuxù", "。:."),
        correctAnswer = "工作,人员,热情,帮助,旅客,办理,手续,。",
        audioToSpeak = "工作人员热情帮助旅客办理手续。"
    ),

    Exercise(
        id = "u81_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u81_s3_p2_m10_1", "降落", "jiàngluò", "mendarat"),
            MatchPairItem("u81_s3_p2_m10_2", "旅客", "lǚkè", "pelancong"),
            MatchPairItem("u81_s3_p2_m10_3", "候机", "hòujī", "menunggu pesawat"),
            MatchPairItem("u81_s3_p2_m10_4", "热情", "rèqíng", "ramah / hangat")
        )
    )
)
