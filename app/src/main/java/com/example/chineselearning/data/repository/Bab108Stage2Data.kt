package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// =========================================================================
// BAB 108 (NEW HSK 5) - STAGE 2: Kecemasan, Penyesalan & Duka Mendalam
// =========================================================================

val bab108Stage2Part1Exercises = listOf(
    Exercise(
        id = "u108_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "剪刀",
        targetPinyin = "jiǎndāo",
        targetTranslation = "gunting",
        correctAnswer = "gunting",
        audioToSpeak = "剪刀",
        pictureOptions = listOf(
            PictureOption("u108_s2_p1_o1_1", "gunting", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u108_s2_p1_o1_2", "minum air", "", R.drawable.art_action_drink, false),
            PictureOption("u108_s2_p1_o1_3", "kursi kayu", "", R.drawable.art_fam_chair, false),
            PictureOption("u108_s2_p1_o1_4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),

    Exercise(
        id = "u108_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong berikan gunting itu, saya ingin memotong kertas merah.",
        targetHanzi = "请 把 那 把 剪刀 递 给 我 剪 纸",
        targetPinyin = "Qǐng bǎ nà bǎ jiǎndāo dì gěi wǒ jiǎn zhǐ",
        wordChips = listOf("请:Qǐng", "把:bǎ", "那:nà", "把:bǎ", "剪刀:jiǎndāo", "递:dì", "给:gěi", "我:wǒ", "剪:jiǎn", "纸:zhǐ"),
        correctAnswer = "请,把,那,把,剪刀,递,给,我,剪,纸",
        audioToSpeak = "请把那把剪刀递给我剪纸。"
    ),

    Exercise(
        id = "u108_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s2_p1_m1_1", "剪刀", "jiǎndāo", "gunting"),
            MatchPairItem("u108_s2_p1_m1_2", "看望", "kànwàng", "menjenguk"),
            MatchPairItem("u108_s2_p1_m1_3", "外婆", "wàipó", "nenek"),
            MatchPairItem("u108_s2_p1_m1_4", "剪纸", "jiǎnzhǐ", "seni gunting kertas")
        )
    ),

    Exercise(
        id = "u108_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gunting",
        sentenceWithBlank = "剪刀 (________)",
        targetHanzi = "剪刀",
        targetPinyin = "jiǎndāo",
        correctAnswer = "jiandao",
        keyboardKeys = listOf("j", "i", "a", "n", "d", "o", "e", "u", "b", "g", "h", "l"),
        audioToSpeak = "剪刀"
    ),

    Exercise(
        id = "u108_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan kami pergi ke rumah sakit menjenguk guru.",
        targetHanzi = "周末 我们 一起 去 医院 看望 老师",
        targetPinyin = "Zhōumò wǒmen yìqǐ qù yīyuàn kànwàng lǎoshī",
        wordChips = listOf("周末:Zhōumò", "我们:wǒmen", "一起:yìqǐ", "去:qù", "医院:yīyuàn", "看望:kànwàng", "老师:lǎoshī"),
        correctAnswer = "周末,我们,一起,去,医院,看望,老师",
        illustrationRes = 0,
        audioToSpeak = "周末我们一起去医院看望老师。"
    ),

    Exercise(
        id = "u108_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每 到 假期 他 都 回 老家 看望 爷爷 奶奶",
        targetPinyin = "Měi dào jiàqī tā dōu huí lǎojiā kànwàng yéye nǎinai",
        targetTranslation = "Setiap liburan ia selalu pulang kampung menjenguk kakek nenek.",
        correctAnswer = "Měi dào jiàqī tā dōu huí lǎojiā kànwàng yéye nǎinai\n每 到 假期 他 都 回 老家 看望 爷爷 奶奶",
        options = listOf(
            "Měi dào jiàqī tā dōu huí lǎojiā kànwàng yéye nǎinai\n每 到 假期 他 都 回 老家 看望 爷爷 奶奶",
            "Měi dào zhōumò tā dōu qù yóuyǒngguǎn liànxí yóuyǒng\n每 到 周末 她 都 去 游泳馆 练习 游泳",
            "Jīntiān zǎoshang tiānqì liángshuǎng shìhé hùwài pǎobù\n今天 早上 天气 凉爽 适合 户外 跑步"
        ),
        audioToSpeak = "每到假期他都回老家看望爷爷奶奶。"
    ),

    Exercise(
        id = "u108_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看望",
        targetPinyin = "kànwàng",
        targetTranslation = "menjenguk kerabat",
        correctAnswer = "menjenguk kerabat",
        audioToSpeak = "看望",
        pictureOptions = listOf(
            PictureOption("u108_s2_p1_o7_1", "menjenguk kerabat", "", R.drawable.art_rel_care, true),
            PictureOption("u108_s2_p1_o7_2", "hujan salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u108_s2_p1_o7_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u108_s2_p1_o7_4", "meja makan", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u108_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjenguk",
        sentenceWithBlank = "看望 (________)",
        targetHanzi = "看望",
        targetPinyin = "kànwàng",
        correctAnswer = "kanwang",
        keyboardKeys = listOf("k", "a", "n", "w", "g", "e", "i", "o", "u", "b", "d", "h"),
        audioToSpeak = "看望"
    ),

    Exercise(
        id = "u108_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hati-hati saat menggunakan gunting agar tangan tidak terluka.",
        targetHanzi = "使用 剪刀 时 要 小心 不要 伤 到 手",
        targetPinyin = "Shǐyòng jiǎndāo shí yào xiǎoxīn búyào shāng dào shǒu",
        wordChips = listOf("使用:Shǐyòng", "剪刀:jiǎndāo", "时:shí", "要:yào", "小心:xiǎoxīn", "不要:búyào", "伤:shāng", "到:dào", "手:shǒu"),
        correctAnswer = "使用,剪刀,时,要,小心,不要,伤,到,手",
        audioToSpeak = "使用剪刀时要小心，不要伤到手。"
    ),

    Exercise(
        id = "u108_s2_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s2_p1_m2_1", "剪刀", "jiǎndāo", "gunting"),
            MatchPairItem("u108_s2_p1_m2_2", "看望", "kànwàng", "mengunjungi"),
            MatchPairItem("u108_s2_p1_m2_3", "假期", "jiàqī", "masa liburan"),
            MatchPairItem("u108_s2_p1_m2_4", "医院", "yīyuàn", "rumah sakit")
        )
    )
)

val bab108Stage2Part2Exercises = listOf(
    Exercise(
        id = "u108_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可怕",
        targetPinyin = "kěpà",
        targetTranslation = "menakutkan / mengerikan",
        correctAnswer = "menakutkan / mengerikan",
        audioToSpeak = "可怕",
        pictureOptions = listOf(
            PictureOption("u108_s2_p2_o1_1", "menakutkan / mengerikan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u108_s2_p2_o1_2", "stasiun kereta", "", R.drawable.art_trans_train_station, false),
            PictureOption("u108_s2_p2_o1_3", "nasi putih", "", R.drawable.art_food_rice, false),
            PictureOption("u108_s2_p2_o1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u108_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Badai semalam terdengar sangat mengerikan bagi anak-anak.",
        targetHanzi = "昨晚 的 暴风雨 听 起来 非常 可怕",
        targetPinyin = "Zuówǎn de bàofēngyǔ tīng qǐlái fēicháng kěpà",
        wordChips = listOf("昨晚:Zuówǎn", "的:de", "暴风雨:bàofēngyǔ", "听:tīng", "起来:qǐlái", "非常:fēicháng", "可怕:kěpà"),
        correctAnswer = "昨晚,的,暴风雨,听,起来,非常,可怕",
        audioToSpeak = "昨晚的暴风雨听起来非常可怕。"
    ),

    Exercise(
        id = "u108_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s2_p2_m1_1", "可怕", "kěpà", "mengerikan"),
            MatchPairItem("u108_s2_p2_m1_2", "泪", "lèi", "air mata"),
            MatchPairItem("u108_s2_p2_m1_3", "失败", "shībài", "kegagalan"),
            MatchPairItem("u108_s2_p2_m1_4", "感动", "gǎndòng", "terharu")
        )
    ),

    Exercise(
        id = "u108_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menakutkan",
        sentenceWithBlank = "可怕 (________)",
        targetHanzi = "可怕",
        targetPinyin = "kěpà",
        correctAnswer = "kepa",
        keyboardKeys = listOf("k", "e", "p", "a", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "可怕"
    ),

    Exercise(
        id = "u108_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar berita mengharukan itu, ia meneteskan air mata.",
        targetHanzi = "听到 这个 感人 故事 她 流 下 了 泪",
        targetPinyin = "Tīngdào zhège gǎnrén gùshi tā liú xià le lèi",
        wordChips = listOf("听到:Tīngdào", "这个:zhège", "感人:gǎnrén", "故事:gùshi", "她:tā", "流:liú", "下:xià", "了:le", "泪:lèi"),
        correctAnswer = "听到,这个,感人,故事,她,流,下,了,泪",
        illustrationRes = 0,
        audioToSpeak = "听到这个感人的故事，她流下了泪。"
    ),

    Exercise(
        id = "u108_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "失败 并 不 可怕 可怕 的 是 失去 勇气",
        targetPinyin = "Shībài bìng bù kěpà kěpà de shì shīqù yǒngqì",
        targetTranslation = "Kegagalan tidak mengerikan, yang mengerikan adalah kehilangan keberanian.",
        correctAnswer = "Shībài bìng bù kěpà kěpà de shì shīqù yǒngqì\n失败 并 不 可怕 可怕 的 是 失去 勇气",
        options = listOf(
            "Shībài bìng bù kěpà kěpà de shì shīqù yǒngqì\n失败 并 不 可怕 可怕 的 是 失去 勇气",
            "Chūntiān de huāyuán lǐ kāi mǎn le hóngsè méigui\n春天 的 花园 里 开 满 了 红色 玫瑰",
            "Míngtiān xiàwǔ wǒmen dǎsuàn qù chāoshì mǎi niúnǎi\n明天 下午 我们 打算 去 超市 买 牛奶"
        ),
        audioToSpeak = "失败并不可怕，可怕的是失去勇气。"
    ),

    Exercise(
        id = "u108_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "泪",
        targetPinyin = "lèi",
        targetTranslation = "air mata",
        correctAnswer = "air mata",
        audioToSpeak = "泪",
        pictureOptions = listOf(
            PictureOption("u108_s2_p2_o7_1", "air mata", "", R.drawable.art_body_face, true),
            PictureOption("u108_s2_p2_o7_2", "burung berkicau", "", R.drawable.art_nature_bird, false),
            PictureOption("u108_s2_p2_o7_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u108_s2_p2_o7_4", "kamar tidur", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u108_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "air mata",
        sentenceWithBlank = "泪 (________)",
        targetHanzi = "泪",
        targetPinyin = "lèi",
        correctAnswer = "lei",
        keyboardKeys = listOf("l", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "泪"
    ),

    Exercise(
        id = "u108_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia menyeka air mata lalu tersenyum menghadapi masa depan.",
        targetHanzi = "她 擦干 泪 微笑 着 面对 未来",
        targetPinyin = "Tā cāgān lèi wēixiào zhe miànduì wèilái",
        wordChips = listOf("她:Tā", "擦干:cāgān", "泪:lèi", "微笑:wēixiào", "着:zhe", "面对:miànduì", "未来:wèilái"),
        correctAnswer = "她,擦干,泪,微笑,着,面对,未来",
        audioToSpeak = "她擦干泪，微笑着面对未来。"
    ),

    Exercise(
        id = "u108_s2_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u108_s2_p2_m2_1", "剪刀", "jiǎndāo", "gunting"),
            MatchPairItem("u108_s2_p2_m2_2", "看望", "kànwàng", "menjenguk"),
            MatchPairItem("u108_s2_p2_m2_3", "可怕", "kěpà", "menakutkan"),
            MatchPairItem("u108_s2_p2_m2_4", "泪", "lèi", "air mata")
        )
    )
)
