package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab37Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (东 -> timur)
    Exercise(
        id = "u37_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东",
        targetPinyin = "dōng",
        targetTranslation = "timur",
        correctAnswer = "timur",
        audioToSpeak = "东",
        pictureOptions = listOf(
            PictureOption("u37_s1_p1_opt1", "timur", "", R.drawable.art_pos_right, true),
            PictureOption("u37_s1_p1_opt2", "barat", "", R.drawable.art_pos_left, false),
            PictureOption("u37_s1_p1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u37_s1_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Matahari terbit dari timur.)
    Exercise(
        id = "u37_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Matahari setiap pagi terbit dari arah timur.",
        targetHanzi = "太阳 每天 早晨 从 东方 升起 。",
        targetPinyin = "Tàiyáng měitiān zǎochen cóng dōngfāng shēngqǐ .",
        wordChips = listOf("太阳:tàiyáng", "每天:měitiān", "早晨:zǎochen", "从:cóng", "东方:dōngfāng", "升起:shēngqǐ", "。:."),
        correctAnswer = "太阳,每天,早晨,从,东方,升起,。",
        audioToSpeak = "太阳每天早晨准时从东方升起。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Timur & Kawasan Timur)
    Exercise(
        id = "u37_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s1_p1_m1", "东", "dōng", "timur"),
            MatchPairItem("u37_s1_p1_m2", "东方", "dōngfāng", "arah timur"),
            MatchPairItem("u37_s1_p1_m3", "太阳", "tàiyáng", "matahari"),
            MatchPairItem("u37_s1_p1_m4", "亚洲", "Yàzhōu", "Asia")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (timur -> dōng)
    Exercise(
        id = "u37_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "timur",
        sentenceWithBlank = "东 (________)",
        targetHanzi = "东",
        targetPinyin = "dōng",
        correctAnswer = "dong",
        keyboardKeys = listOf("d", "o", "n", "g", "a", "e", "i", "u", "b", "h", "j", "l"),
        audioToSpeak = "东"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u37_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tiongkok terletak di bagian timur Asia.",
        targetHanzi = "中国 位于 亚洲 的 东方 。",
        targetPinyin = "Zhōngguó wèiyú Yàzhōu de dōngfāng .",
        wordChips = listOf("中国:Zhōngguó", "位于:wèiyú", "亚洲:Yàzhōu", "的:de", "东方:dōngfāng", "。:."),
        correctAnswer = "中国,位于,亚洲,的,东方,。",
        illustrationRes = 0,
        audioToSpeak = "中国位于亚洲的东方。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u37_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 学校 的 大门 朝 东 。",
        targetPinyin = "Wǒmen xuéxiào de dàmén cháo dōng .",
        targetTranslation = "Pintu gerbang sekolah kami menghadap ke timur.",
        correctAnswer = "Wǒmen xuéxiào de dàmén cháo dōng .\n我们 学校 的 大门 朝 东 。",
        options = listOf(
            "Wǒmen xuéxiào de dàmén cháo dōng .\n我们 学校 的 大门 朝 东 。",
            "Wǒmen yīyuàn de dàmén cháo xī .\n我们 医院 的 大门 朝 西 。",
            "Tāmen gōngsī de zhèngmén cháo nán .\n他们 公司 的 正门 朝 南 。"
        ),
        audioToSpeak = "我们学校的大门朝东。"
    ),

    // 7. Soal 7: Pilihan Gambar (东方 -> arah timur)
    Exercise(
        id = "u37_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东方",
        targetPinyin = "dōngfāng",
        targetTranslation = "arah timur",
        correctAnswer = "arah timur",
        audioToSpeak = "东方",
        pictureOptions = listOf(
            PictureOption("u37_s1_p1_opt7_1", "arah timur", "", R.drawable.art_pos_right, true),
            PictureOption("u37_s1_p1_opt7_2", "barat", "", R.drawable.art_pos_left, false),
            PictureOption("u37_s1_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u37_s1_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (arah timur -> dōngfāng)
    Exercise(
        id = "u37_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "arah timur",
        sentenceWithBlank = "东方 (________)",
        targetHanzi = "东方",
        targetPinyin = "dōngfāng",
        correctAnswer = "dongfang",
        keyboardKeys = listOf("d", "o", "n", "g", "f", "a", "e", "i", "u", "b", "h", "j"),
        audioToSpeak = "东方"
    ),

    // 9. Soal 9: Susun Kalimat (Toko buku itu ada di timur stasiun.)
    Exercise(
        id = "u37_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Toko buku itu berada di sebelah timur stasiun.",
        targetHanzi = "那 家 书店 在 车站 东 边 。",
        targetPinyin = "Nà jiā shūdiàn zài chēzhàn dōng bian .",
        wordChips = listOf("那:nà", "家:jiā", "书店:shūdiàn", "在:zài", "车站:chēzhàn", "东:dōng", "边:bian", "。:."),
        correctAnswer = "那,家,书店,在,车站,东,边,。",
        audioToSpeak = "那家书店在车站东边。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Timur & Kawasan Timur)
    Exercise(
        id = "u37_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s1_p1_m10_1", "东", "dōng", "timur"),
            MatchPairItem("u37_s1_p1_m2", "东方", "dōngfāng", "arah timur"),
            MatchPairItem("u37_s1_p1_m3", "车站", "chēzhàn", "stasiun"),
            MatchPairItem("u37_s1_p1_m4", "大门", "dàmén", "pintu gerbang")
        )
    )
)

val bab37Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (西 -> barat)
    Exercise(
        id = "u37_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西",
        targetPinyin = "xī",
        targetTranslation = "barat",
        correctAnswer = "barat",
        audioToSpeak = "西",
        pictureOptions = listOf(
            PictureOption("u37_s1_p2_opt1", "barat", "", R.drawable.art_pos_left, true),
            PictureOption("u37_s1_p2_opt2", "timur", "", R.drawable.art_pos_right, false),
            PictureOption("u37_s1_p2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u37_s1_p2_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Matahari terbenam di barat.)
    Exercise(
        id = "u37_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Matahari saat petang perlahan terbenam di barat.",
        targetHanzi = "太阳 傍晚 从 西方 慢慢 落下 。",
        targetPinyin = "Tàiyáng bàngwǎn cóng xīfāng mànmàn luòxià .",
        wordChips = listOf("太阳:tàiyáng", "傍晚:bàngwǎn", "从:cóng", "西方:xīfāng", "慢慢:mànmàn", "落下:luòxià", "。:."),
        correctAnswer = "太阳,傍晚,从,西方,慢慢,落下,。",
        audioToSpeak = "太阳到了傍晚从西方缓缓落下。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Barat & Negeri Barat)
    Exercise(
        id = "u37_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s1_p2_m1", "西", "xī", "barat"),
            MatchPairItem("u37_s1_p2_m2", "西方", "xīfāng", "arah barat"),
            MatchPairItem("u37_s1_p2_m3", "文化", "wénhuà", "kebudayaan"),
            MatchPairItem("u37_s1_p2_m4", "傍晚", "bàngwǎn", "petang hari")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (barat -> xī)
    Exercise(
        id = "u37_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "barat",
        sentenceWithBlank = "西 (________)",
        targetHanzi = "西",
        targetPinyin = "xī",
        correctAnswer = "xi",
        keyboardKeys = listOf("x", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "西"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u37_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak murid tertarik pada budaya barat.",
        targetHanzi = "很多 学生 对 西方 文化 感兴趣 。",
        targetPinyin = "Hěnduō xuésheng duì xīfāng wénhuà gǎnxìngqù .",
        wordChips = listOf("很多:hěnduō", "学生:xuésheng", "对:duì", "西方:xīfāng", "文化:wénhuà", "感兴趣:gǎnxìngqù", "。:."),
        correctAnswer = "很多,学生,对,西方,文化,感兴趣,。",
        illustrationRes = 0,
        audioToSpeak = "很多中国学生对西方艺术文化很感兴趣。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u37_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医院 在 小区 的 西 边 。",
        targetPinyin = "Yīyuàn zài xiǎoqū de xī bian .",
        targetTranslation = "Rumah sakit berada di sebelah barat kompleks.",
        correctAnswer = "Yīyuàn zài xiǎoqū de xī bian .\n医院 在 小区 的 西 边 。",
        options = listOf(
            "Yīyuàn zài xiǎoqū de xī bian .\n医院 在 小区 的 西 边 。",
            "Xuéxiào zài gōngyuán de dōng bian .\n学校 在 公园 的 东 边 。",
            "Shūdiàn zài chāoshì de běi bian .\n书店 在 超市 的 北 边 。"
        ),
        audioToSpeak = "医院在小区的西边。"
    ),

    // 7. Soal 7: Pilihan Gambar (西方 -> arah barat)
    Exercise(
        id = "u37_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西方",
        targetPinyin = "xīfāng",
        targetTranslation = "arah barat",
        correctAnswer = "arah barat",
        audioToSpeak = "西方",
        pictureOptions = listOf(
            PictureOption("u37_s1_p2_opt7_1", "arah barat", "", R.drawable.art_pos_left, true),
            PictureOption("u37_s1_p2_opt7_2", "timur", "", R.drawable.art_pos_right, false),
            PictureOption("u37_s1_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u37_s1_p2_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (arah barat -> xīfāng)
    Exercise(
        id = "u37_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "arah barat",
        sentenceWithBlank = "西方 (________)",
        targetHanzi = "西方",
        targetPinyin = "xīfāng",
        correctAnswer = "xifang",
        keyboardKeys = listOf("x", "i", "f", "a", "n", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "西方"
    ),

    // 9. Soal 9: Susun Kalimat (Restoran barat di depan sangat terkenal.)
    Exercise(
        id = "u37_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Restoran barat di depan sana sangat terkenal.",
        targetHanzi = "前面 的 西餐 馆 非常 有名 。",
        targetPinyin = "Qiánmiàn de xīcān guǎn fēicháng yǒumíng .",
        wordChips = listOf("前面:qiánmiàn", "的:de", "西餐:xīcān", "馆:guǎn", "非常:fēicháng", "有名:yǒumíng", "。:."),
        correctAnswer = "前面,的,西餐,馆,非常,有名,。",
        audioToSpeak = "前面的西餐馆非常有名。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Barat & Negeri Barat)
    Exercise(
        id = "u37_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s1_p2_m10_1", "西", "xī", "barat"),
            MatchPairItem("u37_s1_p2_m10_2", "西方", "xīfāng", "arah barat"),
            MatchPairItem("u37_s1_p2_m3", "感兴趣", "gǎnxìngqù", "tertarik"),
            MatchPairItem("u37_s1_p2_m4", "有名", "yǒumíng", "terkenal")
        )
    )
)
