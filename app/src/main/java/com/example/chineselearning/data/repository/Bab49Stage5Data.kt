package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab49Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (挺 -> cukup / lumayan)
    Exercise(
        id = "u49_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "挺",
        targetPinyin = "tǐng",
        targetTranslation = "cukup",
        correctAnswer = "cukup",
        audioToSpeak = "挺",
        pictureOptions = listOf(
            PictureOption("u49_s5_p1_opt1", "cukup", "", R.drawable.ic_weather_really_good, true),
            PictureOption("u49_s5_p1_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u49_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u49_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Mentari cerah, cuaca hari ini cukup bagus.)
    Exercise(
        id = "u49_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sinar mentari cerah, cuaca hari ini lumayan cukup bagus.",
        targetHanzi = "阳光 明媚 ， 今天 的 天气 挺 好 的 。",
        targetPinyin = "Yángguāng míngmèi , jīntiān de tiānqì tǐng hǎo de .",
        wordChips = listOf("阳光:Yángguāng", "明媚:míngmèi", "，:,", "今天:jīntiān", "的:de", "天气:tiānqì", "挺:tǐng", "好:hǎo", "的:de", "。:."),
        correctAnswer = "阳光,明媚,，,今天,的,天气,挺,好,的,。",
        audioToSpeak = "今天虽然刮了一点微风，但是阳光明媚，天气挺好的。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Cukup & Lebih Lagi)
    Exercise(
        id = "u49_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s5_p1_m1", "挺", "tǐng", "cukup / lumayan"),
            MatchPairItem("u49_s5_p1_m2", "更", "gèng", "makin / lebih lagi"),
            MatchPairItem("u49_s5_p1_m3", "明媚", "míngmèi", "cerah terang"),
            MatchPairItem("u49_s5_p1_m4", "寒冷", "hánlěng", "dingin beku")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (cukup lumayan -> tǐng)
    Exercise(
        id = "u49_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cukup / lumayan sangat",
        sentenceWithBlank = "挺 (________)",
        targetHanzi = "挺",
        targetPinyin = "tǐng",
        correctAnswer = "ting",
        keyboardKeys = listOf("t", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "挺"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u49_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Makin ke puncak gunung iklim menjadi jauh lebih dingin.",
        targetHanzi = "越 往 山顶 ， 气候 变得 更加 寒冷 。",
        targetPinyin = "Yuè wǎng shāndǐng , qìhòu biànde gèngjiā hánlěng .",
        wordChips = listOf("越:Yuè", "往:wǎng", "山顶:shāndǐng", "，:,", "气候:qìhòu", "变得:biànde", "更加:gèngjiā", "寒冷:hánlěng", "。:."),
        correctAnswer = "越,往,山顶,，,气候,变得,更加,寒冷,。",
        illustrationRes = 0,
        audioToSpeak = "随着海拔逐渐升高，山顶的气温变得更加寒冷刺骨。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u49_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "穿上 这 件 大衣 ， 感觉 更加 暖和 。",
        targetPinyin = "Chuānshang zhè jiàn dàyī , gǎnjué gèngjiā nuǎnhuo .",
        targetTranslation = "Memakai mantel ini terasa jauh lebih hangat.",
        correctAnswer = "Chuānshang zhè jiàn dàyī , gǎnjué gèngjiā nuǎnhuo .\n穿上 这 件 大衣 ， 感觉 更加 暖和 。",
        options = listOf(
            "Chuānshang zhè jiàn dàyī , gǎnjué gèngjiā nuǎnhuo .\n穿上 这 件 大衣 ， 感觉 更加 暖和 。",
            "Hēxià zhè bēi rèchá , xīnqíng gèngjiā shūchàng .\n喝下 这 杯 热茶 ， 心情 更加 舒畅 。",
            "Mànbù zhè tiáo xiǎojìng , bùlǚ gèngjiā qīngyíng .\n漫步 这 条 小径 ， 步履 更加 轻盈 。"
        ),
        audioToSpeak = "穿上这件大衣，感觉更加暖和。"
    ),

    // 7. Soal 7: Pilihan Gambar (更 -> makin lebih lagi)
    Exercise(
        id = "u49_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "更",
        targetPinyin = "gèng",
        targetTranslation = "makin",
        correctAnswer = "makin",
        audioToSpeak = "更",
        pictureOptions = listOf(
            PictureOption("u49_s5_p1_opt7_1", "makin", "", R.drawable.art_weather_cold, true),
            PictureOption("u49_s5_p1_opt7_2", "matahari", "", R.drawable.ic_sun_noon, false),
            PictureOption("u49_s5_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u49_s5_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (makin lebih -> gèng)
    Exercise(
        id = "u49_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "makin / jauh lebih",
        sentenceWithBlank = "更 (________)",
        targetHanzi = "更",
        targetPinyin = "gèng",
        correctAnswer = "geng",
        keyboardKeys = listOf("g", "e", "n", "a", "i", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "更"
    ),

    // 9. Soal 9: Susun Kalimat (Kamar ini cukup luas dan bersih.)
    Exercise(
        id = "u49_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamar ini lumayan cukup luas dan bersih rapi.",
        targetHanzi = "这 间 房间 挺 宽敞 干净 的 。",
        targetPinyin = "Zhè jiān fángjiān tǐng kuānchang gānjìng de .",
        wordChips = listOf("这:Zhè", "间:jiān", "房间:fángjiān", "挺:tǐng", "宽敞:kuānchang", "干净:gānjìng", "的:de", "。:."),
        correctAnswer = "这,间,房间,挺,宽敞,干净,的,。",
        audioToSpeak = "这间房间挺宽敞干净的。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Cukup & Makin)
    Exercise(
        id = "u49_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s5_p1_m10_1", "挺", "tǐng", "cukup lumayan"),
            MatchPairItem("u49_s5_p1_m10_2", "更", "gèng", "jauh lebih"),
            MatchPairItem("u49_s5_p1_m3", "大衣", "dàyī", "mantel"),
            MatchPairItem("u49_s5_p1_m4", "宽敞", "kuānchang", "lapang luas")
        )
    )
)

val bab49Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (好像 -> seolah-olah / tampak)
    Exercise(
        id = "u49_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好像",
        targetPinyin = "hǎoxiàng",
        targetTranslation = "tampaknya",
        correctAnswer = "tampaknya",
        audioToSpeak = "好像",
        pictureOptions = listOf(
            PictureOption("u49_s5_p2_opt1", "tampaknya", "", R.drawable.ic_weather_overcast_cloud, true),
            PictureOption("u49_s5_p2_opt2", "matahari", "", R.drawable.art_sun_morning, false),
            PictureOption("u49_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u49_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Awan hitam kumpul tampaknya mau hujan lebat.)
    Exercise(
        id = "u49_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Awan hitam berkumpul, seolah-olah akan segera turun hujan lebat.",
        targetHanzi = "黑云 聚集 ， 好像 马上 要 下 大雨 。",
        targetPinyin = "Hēiyún jùjí , hǎoxiàng mǎshàng yào xià dàyǔ .",
        wordChips = listOf("黑云:Hēiyún", "聚集:jùjí", "，:,", "好像:hǎoxiàng", "马上:mǎshàng", "要:yào", "下:xià", "大雨:dàyǔ", "。:."),
        correctAnswer = "黑云,聚集,，,好像,马上,要,下,大雨,。",
        audioToSpeak = "天边聚集了厚厚的黑云，好像很快就要下雷阵雨了。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tampaknya & Terlihat)
    Exercise(
        id = "u49_s5_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s5_p2_m1", "好像", "hǎoxiàng", "seolah-olah"),
            MatchPairItem("u49_s5_p2_m2", "看来", "kànlái", "rupanya terlihat"),
            MatchPairItem("u49_s5_p2_m3_1", "聚集", "jùjí", "berkumpul"),
            MatchPairItem("u49_s5_p2_m4", "登山", "dēngshān", "mendaki gunung")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (seolah-olah -> hǎoxiàng)
    Exercise(
        id = "u49_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tampaknya / seolah-olah",
        sentenceWithBlank = "好像 (________)",
        targetHanzi = "好像",
        targetPinyin = "hǎoxiàng",
        correctAnswer = "haoxiang",
        keyboardKeys = listOf("h", "a", "o", "x", "i", "n", "g", "e", "u", "b", "d", "j"),
        audioToSpeak = "好像"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u49_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hujan reda, rupanya esok rencana naik gunung bisa jalan.",
        targetHanzi = "雨 停 了 ， 看来 明天 可以 登山 。",
        targetPinyin = "Yǔ tíng le , kànlái míngtiān kěyǐ dēngshān .",
        wordChips = listOf("雨:Yǔ", "停:tíng", "了:le", "，:,", "看来:kànlái", "明天:míngtiān", "可以:kěyǐ", "登山:dēngshān", "。:."),
        correctAnswer = "雨,停,了,，,看来,明天,可以,登山,。",
        illustrationRes = 0,
        audioToSpeak = "雨势已经彻底停歇了，看来明天的登山计划可以照常进行。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u49_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天晴 了 ， 看来 今天 不会 再 下雨 。",
        targetPinyin = "Tiānqíng le , kànlái jīntiān búhuì zài xiàyǔ .",
        targetTranslation = "Langit cerah, rupanya hari ini tak akan hujan lagi.",
        correctAnswer = "Tiānqíng le , kànlái jīntiān búhuì zài xiàyǔ .\n天晴 了 ， 看来 今天 不会 再 下雨 。",
        options = listOf(
            "Tiānqíng le , kànlái jīntiān búhuì zài xiàyǔ .\n天晴 了 ， 看来 今天 不会 再 下雨 。",
            "Fēngzhǐ le , kànlái jīnwǎn búhuì zài jiàngwēn .\n风止 了 ， 看来 今晚 不会 再 降温 。",
            "Yúnkāi le , kànlái wǔhòu búhuì zài biàntiān .\n云开 了 ， 看来 午后 不会 再 变天 。"
        ),
        audioToSpeak = "天晴了，看来今天不会再下雨。"
    ),

    // 7. Soal 7: Pilihan Gambar (看来 -> rupanya terlihat)
    Exercise(
        id = "u49_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "看来",
        targetPinyin = "kànlái",
        targetTranslation = "rupanya",
        correctAnswer = "rupanya",
        audioToSpeak = "看来",
        pictureOptions = listOf(
            PictureOption("u49_s5_p2_opt7_1", "rupanya", "", R.drawable.ic_weather_good, true),
            PictureOption("u49_s5_p2_opt7_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u49_s5_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u49_s5_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (rupanya -> kànlái)
    Exercise(
        id = "u49_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rupanya terlihat",
        sentenceWithBlank = "看来 (________)",
        targetHanzi = "看来",
        targetPinyin = "kànlái",
        correctAnswer = "kanlai",
        keyboardKeys = listOf("k", "a", "n", "l", "i", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "看来"
    ),

    // 9. Soal 9: Susun Kalimat (Dia tersenyum seolah bunga mekar di musim semi.)
    Exercise(
        id = "u49_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia tersenyum riang, bagaikan bunga mekar musim semi.",
        targetHanzi = "她 笑 得 好像 春天 的 鲜花 。",
        targetPinyin = "Tā xiào de hǎoxiàng chūntiān de xiānhuā .",
        wordChips = listOf("她:Tā", "笑:xiào", "得:de", "好像:hǎoxiàng", "春天:chūntiān", "的:de", "鲜花:xiānhuā", "。:."),
        correctAnswer = "她,笑,得,好像,春天,的,鲜花,。",
        audioToSpeak = "她笑得好像春天的鲜花。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Cuaca Empat Musim Bab 49)
    Exercise(
        id = "u49_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u49_s5_p2_m10_1", "风", "fēng", "hembusan angin"),
            MatchPairItem("u49_s5_p2_m10_2", "四季", "sìjì", "empat musim"),
            MatchPairItem("u49_s5_p2_m3", "好像", "hǎoxiàng", "seolah-olah"),
            MatchPairItem("u49_s5_p2_m4", "看来", "kànlái", "rupanya terlihat")
        )
    )
)
