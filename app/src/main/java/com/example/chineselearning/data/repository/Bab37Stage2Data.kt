package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab37Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (南 -> selatan)
    Exercise(
        id = "u37_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "南",
        targetPinyin = "nán",
        targetTranslation = "selatan",
        correctAnswer = "selatan",
        audioToSpeak = "南",
        pictureOptions = listOf(
            PictureOption("u37_s2_p1_opt1", "selatan", "", R.drawable.art_pos_down, true),
            PictureOption("u37_s2_p1_opt2", "utara", "", R.drawable.art_pos_up, false),
            PictureOption("u37_s2_p1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u37_s2_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Burung terbang ke selatan saat musim dingin.)
    Exercise(
        id = "u37_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim dingin burung terbang ke selatan melewati musim.",
        targetHanzi = "冬天 候鸟 飞 向 南方 过冬 。",
        targetPinyin = "Dōngtiān hòuniǎo fēi xiàng nánfāng guòdōng .",
        wordChips = listOf("冬天:dōngtiān", "候鸟:hòuniǎo", "飞:fēi", "向:xiàng", "南方:nánfāng", "过冬:guòdōng", "。:."),
        correctAnswer = "冬天,候鸟,飞,向,南方,过冬,。",
        audioToSpeak = "冬天的时候很多候鸟会飞向南方过冬。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Selatan & Daerah Selatan)
    Exercise(
        id = "u37_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s2_p1_m1", "南", "nán", "selatan"),
            MatchPairItem("u37_s2_p1_m2", "南方", "nánfāng", "daerah selatan"),
            MatchPairItem("u37_s2_p1_m3", "气候", "qìhòu", "iklim"),
            MatchPairItem("u37_s2_p1_m4", "温暖", "wēnnuǎn", "hangat")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (selatan -> nán)
    Exercise(
        id = "u37_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selatan",
        sentenceWithBlank = "南 (________)",
        targetHanzi = "南",
        targetPinyin = "nán",
        correctAnswer = "nan",
        keyboardKeys = listOf("n", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "南"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u37_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Iklim daerah selatan lebih hangat daripada utara.",
        targetHanzi = "南方 气候 比 北方 更加 温暖 。",
        targetPinyin = "Nánfāng qìhòu bǐ běifāng gèngjiā wēnnuǎn .",
        wordChips = listOf("南方:nánfāng", "气候:qìhòu", "比:bǐ", "北方:běifāng", "更加:gèngjiā", "温暖:wēnnuǎn", "。:."),
        correctAnswer = "南方,气候,比,北方,更加,温暖,。",
        illustrationRes = 0,
        audioToSpeak = "中国南方的气候通常比北方温暖湿润。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u37_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "花园 在 图书馆 的 南 边 。",
        targetPinyin = "Huāyuán zài túshūguǎn de nán bian .",
        targetTranslation = "Taman bunga berada di sebelah selatan perpustakaan.",
        correctAnswer = "Huāyuán zài túshūguǎn de nán bian .\n花园 在 图书馆 的 南 边 。",
        options = listOf(
            "Huāyuán zài túshūguǎn de nán bian .\n花园 在 图书馆 的 南 边 。",
            "Gōngyuán zài tǐyùguǎn de běi bian .\n公园 在 体育馆 的 北 边 。",
            "Chāoshì zài diànyǐngyuàn de dōng bian .\n超市 在 电影院 的 东 边 。"
        ),
        audioToSpeak = "花园在图书馆的南边。"
    ),

    // 7. Soal 7: Pilihan Gambar (南方 -> daerah selatan)
    Exercise(
        id = "u37_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "南方",
        targetPinyin = "nánfāng",
        targetTranslation = "daerah selatan",
        correctAnswer = "daerah selatan",
        audioToSpeak = "南方",
        pictureOptions = listOf(
            PictureOption("u37_s2_p1_opt7_1", "daerah selatan", "", R.drawable.art_pos_down, true),
            PictureOption("u37_s2_p1_opt7_2", "utara", "", R.drawable.art_pos_up, false),
            PictureOption("u37_s2_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u37_s2_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (daerah selatan -> nánfāng)
    Exercise(
        id = "u37_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daerah selatan",
        sentenceWithBlank = "南方 (________)",
        targetHanzi = "南方",
        targetPinyin = "nánfāng",
        correctAnswer = "nanfang",
        keyboardKeys = listOf("n", "a", "f", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "南方"
    ),

    // 9. Soal 9: Susun Kalimat (Orang selatan lebih suka makan nasi.)
    Exercise(
        id = "u37_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Orang-orang di daerah selatan lebih suka makan nasi.",
        targetHanzi = "南方人 平常 更 喜欢 吃 米饭 。",
        targetPinyin = "Nánfāngrén píngcháng gèng xǐhuan chī mǐfàn .",
        wordChips = listOf("南方人:Nánfāngrén", "平常:píngcháng", "更:gèng", "喜欢:xǐhuan", "吃:chī", "米饭:mǐfàn", "。:."),
        correctAnswer = "南方人,平常,更,喜欢,吃,米饭,。",
        audioToSpeak = "南方人平常更喜欢吃米饭。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Selatan & Daerah Selatan)
    Exercise(
        id = "u37_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s2_p1_m10_1", "南", "nán", "selatan"),
            MatchPairItem("u37_s2_p1_m10_2", "南方", "nánfāng", "daerah selatan"),
            MatchPairItem("u37_s2_p1_m3", "冬天", "dōngtiān", "musim dingin"),
            MatchPairItem("u37_s2_p1_m4", "米饭", "mǐfàn", "nasi")
        )
    )
)

val bab37Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (北 -> utara)
    Exercise(
        id = "u37_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "北",
        targetPinyin = "běi",
        targetTranslation = "utara",
        correctAnswer = "utara",
        audioToSpeak = "北",
        pictureOptions = listOf(
            PictureOption("u37_s2_p2_opt1", "utara", "", R.drawable.art_pos_up, true),
            PictureOption("u37_s2_p2_opt2", "selatan", "", R.drawable.art_pos_down, false),
            PictureOption("u37_s2_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u37_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Beijing terletak di utara.)
    Exercise(
        id = "u37_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Beijing terletak di bagian utara dataran Tiongkok.",
        targetHanzi = "北京 位于 华北 平原 的 北部 。",
        targetPinyin = "Běijīng wèiyú Huáběi píngyuán de běibù .",
        wordChips = listOf("北京:Běijīng", "位于:wèiyú", "华北:Huáběi", "平原:píngyuán", "的:de", "北部:běibù", "。:."),
        correctAnswer = "北京,位于,华北,平原,的,北部,。",
        audioToSpeak = "北京位于华北平原的北部。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Utara & Daerah Utara)
    Exercise(
        id = "u37_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s2_p2_m1", "北", "běi", "utara"),
            MatchPairItem("u37_s2_p2_m2", "北方", "běifāng", "daerah utara"),
            MatchPairItem("u37_s2_p2_m3", "气温", "qìwēn", "suhu udara"),
            MatchPairItem("u37_s2_p2_m4", "下雪", "xiàxuě", "turun salju")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (utara -> běi)
    Exercise(
        id = "u37_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "utara",
        sentenceWithBlank = "北 (________)",
        targetHanzi = "北",
        targetPinyin = "běi",
        correctAnswer = "bei",
        keyboardKeys = listOf("b", "e", "i", "a", "o", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "北"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u37_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim dingin utara suhu sering turun ke bawah nol.",
        targetHanzi = "北方 冬天 气温 常 降 到 零下 。",
        targetPinyin = "Běifāng dōngtiān qìwēn cháng jiàng dào língxià .",
        wordChips = listOf("北方:Běifāng", "冬天:dōngtiān", "气温:qìwēn", "常:cháng", "降:jiàng", "到:dào", "零下:língxià", "。:."),
        correctAnswer = "北方,冬天,气温,常,降,到,零下,。",
        illustrationRes = 0,
        audioToSpeak = "北方冬天的气温常常会降到零度以下。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u37_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学校 的 北 门 朝 向 马路 。",
        targetPinyin = "Xuéxiào de běi mén cháo xiàng mǎlù .",
        targetTranslation = "Pintu utara sekolah menghadap ke jalan raya.",
        correctAnswer = "Xuéxiào de běi mén cháo xiàng mǎlù .\n学校 的 北 门 朝 向 马路 。",
        options = listOf(
            "Xuéxiào de běi mén cháo xiàng mǎlù .\n学校 的 北 门 朝 向 马路 。",
            "Yīyuàn de nán mén cháo xiàng gōngyuán .\n医院 的 南 门 朝 向 公园 。",
            "Shāngchǎng de dōng mén cháo xiàng chēzhàn .\n商场 的 东 门 朝 向 车站 。"
        ),
        audioToSpeak = "学校的北门朝向马路。"
    ),

    // 7. Soal 7: Pilihan Gambar (北方 -> daerah utara)
    Exercise(
        id = "u37_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "北方",
        targetPinyin = "běifāng",
        targetTranslation = "daerah utara",
        correctAnswer = "daerah utara",
        audioToSpeak = "北方",
        pictureOptions = listOf(
            PictureOption("u37_s2_p2_opt7_1", "daerah utara", "", R.drawable.art_pos_up, true),
            PictureOption("u37_s2_p2_opt7_2", "selatan", "", R.drawable.art_pos_down, false),
            PictureOption("u37_s2_p2_opt7_3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u37_s2_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (daerah utara -> běifāng)
    Exercise(
        id = "u37_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "daerah utara",
        sentenceWithBlank = "北方 (________)",
        targetHanzi = "北方",
        targetPinyin = "běifāng",
        correctAnswer = "beifang",
        keyboardKeys = listOf("b", "e", "i", "f", "a", "n", "g", "o", "u", "d", "h", "j"),
        audioToSpeak = "北方"
    ),

    // 9. Soal 9: Susun Kalimat (Musim dingin di utara sering turun salju.)
    Exercise(
        id = "u37_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim dingin di utara sering turun salju lebat.",
        targetHanzi = "北方 的 冬天 经常 下 大 雪 。",
        targetPinyin = "Běifāng de dōngtiān jīngcháng xià dà xuě .",
        wordChips = listOf("北方:Běifāng", "的:de", "冬天:dōngtiān", "经常:jīngcháng", "下:xià", "大:dà", "雪:xuě", "。:."),
        correctAnswer = "北方,的,冬天,经常,下,大,雪,。",
        audioToSpeak = "北方的冬天经常下大雪。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Utara & Daerah Utara)
    Exercise(
        id = "u37_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s2_p2_m10_1", "北", "běi", "utara"),
            MatchPairItem("u37_s2_p2_m10_2", "北方", "běifāng", "daerah utara"),
            MatchPairItem("u37_s2_p2_m3", "北京", "Běijīng", "Beijing"),
            MatchPairItem("u37_s2_p2_m4", "经常", "jīngcháng", "sering kali")
        )
    )
)
