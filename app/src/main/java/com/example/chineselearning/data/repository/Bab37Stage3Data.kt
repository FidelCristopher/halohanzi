package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab37Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (东北 -> timur laut)
    Exercise(
        id = "u37_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东北",
        targetPinyin = "dōngběi",
        targetTranslation = "timur laut",
        correctAnswer = "timur laut",
        audioToSpeak = "东北",
        pictureOptions = listOf(
            PictureOption("u37_s3_p1_opt1", "timur laut", "", R.drawable.art_pos_right, true),
            PictureOption("u37_s3_p1_opt2", "tenggara", "", R.drawable.art_pos_down, false),
            PictureOption("u37_s3_p1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u37_s3_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Salju timur laut sangat indah.)
    Exercise(
        id = "u37_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pemandangan salju musim dingin di timur laut sangat indah.",
        targetHanzi = "东北 冬天 的 雪景 特别 壮观 美丽 。",
        targetPinyin = "Dōngběi dōngtiān de xuějǐng tèbié zhuàngguān měilì .",
        wordChips = listOf("东北:Dōngběi", "冬天:dōngtiān", "的:de", "雪景:xuějǐng", "特别:tèbié", "壮观:zhuàngguān", "美丽:měilì", "。:."),
        correctAnswer = "东北,冬天,的,雪景,特别,壮观,美丽,。",
        audioToSpeak = "中国的东北冬天雪景特别壮观美丽。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Timur Laut & Tenggara)
    Exercise(
        id = "u37_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s3_p1_m1", "东北", "dōngběi", "timur laut"),
            MatchPairItem("u37_s3_p1_m2", "东南", "dōngnán", "tenggara"),
            MatchPairItem("u37_s3_p1_m3", "上海", "Shànghǎi", "Shanghai"),
            MatchPairItem("u37_s3_p1_m4", "雪景", "xuějǐng", "salju")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (timur laut -> dōngběi)
    Exercise(
        id = "u37_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "timur laut",
        sentenceWithBlank = "东北 (________)",
        targetHanzi = "东北",
        targetPinyin = "dōngběi",
        correctAnswer = "dongbei",
        keyboardKeys = listOf("d", "o", "n", "g", "b", "e", "i", "a", "u", "h", "j", "l"),
        audioToSpeak = "东北"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u37_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Shanghai terletak di bagian tenggara daratan Tiongkok.",
        targetHanzi = "上海 位于 中国 大陆 的 东南部 。",
        targetPinyin = "Shànghǎi wèiyú Zhōngguó dàlù de dōngnánbù .",
        wordChips = listOf("上海:Shànghǎi", "位于:wèiyú", "中国:Zhōngguó", "大陆:dàlù", "的:de", "东南部:dōngnánbù", "。:."),
        correctAnswer = "上海,位于,中国,大陆,的,东南部,。",
        illustrationRes = 0,
        audioToSpeak = "上海位于中国大陆海岸线的东南部。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u37_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医院 位于 路口 的 东南 方位 。",
        targetPinyin = "Yīyuàn wèiyú lùkǒu de dōngnán fāngwèi .",
        targetTranslation = "Rumah sakit berada di arah tenggara persimpangan.",
        correctAnswer = "Yīyuàn wèiyú lùkǒu de dōngnán fāngwèi .\n医院 位于 路口 的 东南 方位 。",
        options = listOf(
            "Yīyuàn wèiyú lùkǒu de dōngnán fāngwèi .\n医院 位于 路口 的 东南 方位 。",
            "Xuéxiào wèiyú lùkǒu de dōngběi fāngwèi .\n学校 位于 路口 的 东北 方位 。",
            "Chēzhàn wèiyú lùkǒu de xīnán fāngwèi .\n车站 位于 路口 的 西南 方位 。"
        ),
        audioToSpeak = "医院位于路口的东南方位。"
    ),

    // 7. Soal 7: Pilihan Gambar (东南 -> tenggara)
    Exercise(
        id = "u37_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "东南",
        targetPinyin = "dōngnán",
        targetTranslation = "tenggara",
        correctAnswer = "tenggara",
        audioToSpeak = "东南",
        pictureOptions = listOf(
            PictureOption("u37_s3_p1_opt7_1", "tenggara", "", R.drawable.art_pos_down, true),
            PictureOption("u37_s3_p1_opt7_2", "timur laut", "", R.drawable.art_pos_right, false),
            PictureOption("u37_s3_p1_opt7_3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u37_s3_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (tenggara -> dōngnán)
    Exercise(
        id = "u37_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenggara",
        sentenceWithBlank = "东南 (________)",
        targetHanzi = "东南",
        targetPinyin = "dōngnán",
        correctAnswer = "dongnan",
        keyboardKeys = listOf("d", "o", "n", "g", "a", "e", "i", "u", "b", "h", "j", "l"),
        audioToSpeak = "东南"
    ),

    // 9. Soal 9: Susun Kalimat (Angin ini bertiup dari arah tenggara.)
    Exercise(
        id = "u37_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Angin ini bertiup dari arah tenggara.",
        targetHanzi = "这 场 风 从 东南 方向 刮来 。",
        targetPinyin = "Zhè chǎng fēng cóng dōngnán fāngxiàng guālái .",
        wordChips = listOf("这:zhè", "场:chǎng", "风:fēng", "从:cóng", "东南:dōngnán", "方向:fāngxiàng", "刮来:guālái", "。:."),
        correctAnswer = "这,场,风,从,东南,方向,刮来,。",
        audioToSpeak = "这场风从东南方向刮来。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Timur Laut & Tenggara)
    Exercise(
        id = "u37_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s3_p1_m10_1", "东北", "dōngběi", "timur laut"),
            MatchPairItem("u37_s3_p1_m10_2", "东南", "dōngnán", "tenggara"),
            MatchPairItem("u37_s3_p1_m3", "方向", "fāngxiàng", "arah"),
            MatchPairItem("u37_s3_p1_m4", "壮观", "zhuàngguān", "spektakuler")
        )
    )
)

val bab37Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (西北 -> barat laut)
    Exercise(
        id = "u37_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西北",
        targetPinyin = "xīběi",
        targetTranslation = "barat laut",
        correctAnswer = "barat laut",
        audioToSpeak = "西北",
        pictureOptions = listOf(
            PictureOption("u37_s3_p2_opt1", "barat laut", "", R.drawable.art_pos_left, true),
            PictureOption("u37_s3_p2_opt2", "barat daya", "", R.drawable.art_pos_down, false),
            PictureOption("u37_s3_p2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u37_s3_p2_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kawasan barat laut bersejarah luas.)
    Exercise(
        id = "u37_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kawasan barat laut Tiongkok memiliki sejarah panjang dan luas.",
        targetHanzi = "中国 西北 地区 历史 悠久 广阔 。",
        targetPinyin = "Zhōngguó xīběi dìqū lìshǐ yōujiǔ guǎngkuò .",
        wordChips = listOf("中国:Zhōngguó", "西北:xīběi", "地区:dìqū", "历史:lìshǐ", "悠久:yōujiǔ", "广阔:guǎngkuò", "。:."),
        correctAnswer = "中国,西北,地区,历史,悠久,广阔,。",
        audioToSpeak = "中国西北地区有着广阔辽远的丝绸之路。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Barat Laut & Barat Daya)
    Exercise(
        id = "u37_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s3_p2_m1", "西北", "xīběi", "barat laut"),
            MatchPairItem("u37_s3_p2_m2", "西南", "xīnán", "barat daya"),
            MatchPairItem("u37_s3_p2_m3", "四川", "Sìchuān", "Sichuan"),
            MatchPairItem("u37_s3_p2_m4", "地区", "dìqū", "wilayah")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (barat laut -> xīběi)
    Exercise(
        id = "u37_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "barat laut",
        sentenceWithBlank = "西北 (________)",
        targetHanzi = "西北",
        targetPinyin = "xīběi",
        correctAnswer = "xibei",
        keyboardKeys = listOf("x", "i", "b", "e", "a", "o", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "西北"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u37_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sichuan terletak di kawasan barat daya Tiongkok.",
        targetHanzi = "四川 位于 中国 的 西南 地区 。",
        targetPinyin = "Sìchuān wèiyú Zhōngguó de xīnán dìqū .",
        wordChips = listOf("四川:Sìchuān", "位于:wèiyú", "中国:Zhōngguó", "的:de", "西南:xīnán", "地区:dìqū", "。:."),
        correctAnswer = "四川,位于,中国,的,西南,地区,。",
        illustrationRes = 0,
        audioToSpeak = "四川和云南省位于中国的西南地区。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u37_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大学 坐落 在 城市 的 西北 方 。",
        targetPinyin = "Dàxué zuòluò zài chéngshì de xīběi fāng .",
        targetTranslation = "Universitas berada di arah barat laut kota.",
        correctAnswer = "Dàxué zuòluò zài chéngshì de xīběi fāng .\n大学 坐落 在 城市 的 西北 方 。",
        options = listOf(
            "Dàxué zuòluò zài chéngshì de xīběi fāng .\n大学 坐落 在 城市 的 西北 方 。",
            "Zhōngxué zuòluò zài chéngshì de xīnán fāng .\n中学 坐落 在 城市 的 西南 方 。",
            "Xiǎoxué zuòluò zài chéngshì de dōngnán fāng .\n小学 坐落 在 城市 的 东南 方 。"
        ),
        audioToSpeak = "大学坐落在城市的西北方。"
    ),

    // 7. Soal 7: Pilihan Gambar (西南 -> barat daya)
    Exercise(
        id = "u37_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "西南",
        targetPinyin = "xīnán",
        targetTranslation = "barat daya",
        correctAnswer = "barat daya",
        audioToSpeak = "西南",
        pictureOptions = listOf(
            PictureOption("u37_s3_p2_opt7_1", "barat daya", "", R.drawable.art_pos_down, true),
            PictureOption("u37_s3_p2_opt7_2", "barat laut", "", R.drawable.art_pos_left, false),
            PictureOption("u37_s3_p2_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u37_s3_p2_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (barat daya -> xīnán)
    Exercise(
        id = "u37_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "barat daya",
        sentenceWithBlank = "西南 (________)",
        targetHanzi = "西南",
        targetPinyin = "xīnán",
        correctAnswer = "xinan",
        keyboardKeys = listOf("x", "i", "n", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "西南"
    ),

    // 9. Soal 9: Susun Kalimat (Gunung di barat daya sangat tinggi.)
    Exercise(
        id = "u37_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pegunungan di kawasan barat daya menjulang sangat tinggi.",
        targetHanzi = "西南 地区 的 山峰 非常 高大 。",
        targetPinyin = "Xīnán dìqū de shānfēng fēicháng gāodà .",
        wordChips = listOf("西南:xīnán", "地区:dìqū", "的:de", "山峰:shānfēng", "非常:fēicháng", "高大:gāodà", "。:."),
        correctAnswer = "西南,地区,的,山峰,非常,高大,。",
        audioToSpeak = "西南地区的山峰非常高大。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Barat Laut & Barat Daya)
    Exercise(
        id = "u37_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u37_s3_p2_m10_1", "西北", "xīběi", "barat laut"),
            MatchPairItem("u37_s3_p2_m10_2", "西南", "xīnán", "barat daya"),
            MatchPairItem("u37_s3_p2_m3", "山峰", "shānfēng", "puncak gunung"),
            MatchPairItem("u37_s3_p2_m4", "城市", "chéngshì", "kota")
        )
    )
)
