package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab32Stage2Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (头发 -> rambut)
    Exercise(
        id = "u32_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "头发",
        targetPinyin = "tóufa",
        targetTranslation = "rambut",
        correctAnswer = "rambut",
        audioToSpeak = "头发",
        pictureOptions = listOf(
            PictureOption("u32_s2_p1_opt1", "rambut", "", R.drawable.art_child_girl, true),
            PictureOption("u32_s2_p1_opt2", "wajah", "", R.drawable.art_child_boy, false),
            PictureOption("u32_s2_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u32_s2_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kakak perempuan memiliki rambut panjang hitam.)
    Exercise(
        id = "u32_s2_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakak perempuan memiliki rambut panjang yang hitam.",
        targetHanzi = "姐姐 留 着 长长 的 黑 头发 。",
        targetPinyin = "Jiějie liú zhe chángcháng de hēi tóufa .",
        wordChips = listOf("姐姐:jiějie", "留:liú", "着:zhe", "长长:chángcháng", "的:de", "黑:hēi", "头发:tóufa", "。:.", "短:duǎn"),
        correctAnswer = "姐姐,留,着,长长,的,黑,头发,。",
        audioToSpeak = "姐姐留着长长的黑头发。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Rambut & Wajah)
    Exercise(
        id = "u32_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s2_p1_m1", "头发", "tóufa", "rambut"),
            MatchPairItem("u32_s2_p1_m2", "脸", "liǎn", "wajah / muka"),
            MatchPairItem("u32_s2_p1_m3", "黑色", "hēisè", "warna hitam"),
            MatchPairItem("u32_s2_p1_m4", "洗脸", "xǐliǎn", "cuci muka")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (rambut -> tóufa)
    Exercise(
        id = "u32_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rambut",
        sentenceWithBlank = "头发 (________)",
        targetHanzi = "头发",
        targetPinyin = "tóufa",
        correctAnswer = "toufa",
        keyboardKeys = listOf("t", "o", "u", "f", "a", "e", "i", "b", "d", "g", "h", "j"),
        audioToSpeak = "头发"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u32_s2_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah berolahraga mencuci muka, terasa sangat nyaman.",
        targetHanzi = "运动 完 洗 个 脸 ， 感觉 特别 舒服 。",
        targetPinyin = "Yùndòng wán xǐ gè liǎn , gǎnjué tèbié shūfu .",
        wordChips = listOf("运动:yùndòng", "完:wán", "洗:xǐ", "个:gè", "脸:liǎn", "，:,", "感觉:gǎnjué", "特别:tèbié", "舒服:shūfu", "。:."),
        correctAnswer = "运动,完,洗,个,脸,，,感觉,特别,舒服,。",
        illustrationRes = 0,
        audioToSpeak = "运动完洗个脸，感觉特别舒服。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u32_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那个 小孩 的 脸 圆圆 的 ， 很 可爱 。",
        targetPinyin = "Nàge xiǎohái de liǎn yuányuán de , hěn kě'ài .",
        targetTranslation = "Wajah anak kecil itu bundar dan sangat menggemaskan.",
        correctAnswer = "Nàge xiǎohái de liǎn yuányuán de , hěn kě'ài .\n那个 小孩 的 脸 圆圆 的 ， 很 可爱 。",
        options = listOf(
            "Nàge xiǎohái de liǎn yuányuán de , hěn kě'ài .\n那个 小孩 的 脸 圆圆 的 ， 很 可爱 。",
            "Nàge nǚhái de yǎnjing dàdà de , hěn piàoliang .\n那个 女孩 的 眼睛 大大 的 ， 很 漂亮 。",
            "Nàge nánhái de gèzi gāogāo de , hěn shuàiqì .\n那个 男孩 的 个子 高高 的 ， 很 帅气 。"
        ),
        audioToSpeak = "那个小孩的脸圆圆的，很可爱。"
    ),

    // 7. Soal 7: Pilihan Gambar (脸 -> wajah / muka)
    Exercise(
        id = "u32_s2_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脸",
        targetPinyin = "liǎn",
        targetTranslation = "wajah / muka",
        correctAnswer = "wajah / muka",
        audioToSpeak = "脸",
        pictureOptions = listOf(
            PictureOption("u32_s2_p1_opt7_1", "wajah / muka", "", R.drawable.art_child_boy, true),
            PictureOption("u32_s2_p1_opt7_2", "rambut", "", R.drawable.art_child_girl, false),
            PictureOption("u32_s2_p1_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u32_s2_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (wajah -> liǎn)
    Exercise(
        id = "u32_s2_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wajah / muka",
        sentenceWithBlank = "脸 (________)",
        targetHanzi = "脸",
        targetPinyin = "liǎn",
        correctAnswer = "lian",
        keyboardKeys = listOf("l", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "脸"
    ),

    // 9. Soal 9: Susun Kalimat (Rambut adik laki-laki dipotong pendek.)
    Exercise(
        id = "u32_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rambut adik laki-laki dipotong sangat pendek.",
        targetHanzi = "弟弟 的 头发 剪 得 很 短 。",
        targetPinyin = "Dìdi de tóufa jiǎn de hěn duǎn .",
        wordChips = listOf("弟弟:dìdi", "的:de", "头发:tóufa", "剪:jiǎn", "得:de", "很:hěn", "短:duǎn", "。:.", "长:cháng"),
        correctAnswer = "弟弟,的,头发,剪,得,很,短,。",
        audioToSpeak = "弟弟的头发剪得很短。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Rambut & Wajah)
    Exercise(
        id = "u32_s2_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s2_p1_m10_1", "头发", "tóufa", "rambut"),
            MatchPairItem("u32_s2_p1_m10_2", "脸", "liǎn", "wajah / muka"),
            MatchPairItem("u32_s2_p1_m10_3", "舒服", "shūfu", "nyaman"),
            MatchPairItem("u32_s2_p1_m10_4", "可爱", "kě'ài", "lucu menggemaskan")
        )
    )
)

val bab32Stage2Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (耳朵 -> telinga)
    Exercise(
        id = "u32_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "耳朵",
        targetPinyin = "ěrduo",
        targetTranslation = "telinga",
        correctAnswer = "telinga",
        audioToSpeak = "耳朵",
        pictureOptions = listOf(
            PictureOption("u32_s2_p2_opt1", "telinga", "", R.drawable.ic_body_eye, true),
            PictureOption("u32_s2_p2_opt2", "wajah", "", R.drawable.art_child_boy, false),
            PictureOption("u32_s2_p2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u32_s2_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kedua telinga kelinci putih kecil panjang sekali.)
    Exercise(
        id = "u32_s2_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kedua telinga kelinci putih kecil panjang sekali.",
        targetHanzi = "小白兔 的 两 只 耳朵 长长 的 。",
        targetPinyin = "Xiǎobáitù de liǎng zhī ěrduo chángcháng de .",
        wordChips = listOf("小白兔:xiǎobáitù", "的:de", "两:liǎng", "只:zhī", "耳朵:ěrduo", "长长:chángcháng", "的:de", "。:.", "短:duǎn"),
        correctAnswer = "小白兔,的,两,只,耳朵,长长,的,。",
        audioToSpeak = "小白兔的两只耳朵长长的。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Telinga & Mulut)
    Exercise(
        id = "u32_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s2_p2_m1", "耳朵", "ěrduo", "telinga"),
            MatchPairItem("u32_s2_p2_m2", "嘴", "zuǐ", "mulut"),
            MatchPairItem("u32_s2_p2_m3", "长长的", "chángcháng de", "panjang-panjang"),
            MatchPairItem("u32_s2_p2_m4", "张开", "zhāngkāi", "membuka lebar")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (telinga -> ěrduo)
    Exercise(
        id = "u32_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "telinga",
        sentenceWithBlank = "耳朵 (________)",
        targetHanzi = "耳朵",
        targetPinyin = "ěrduo",
        correctAnswer = "erduo",
        keyboardKeys = listOf("e", "r", "d", "u", "o", "a", "i", "b", "g", "h", "j", "l"),
        audioToSpeak = "耳朵"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u32_s2_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dokter menyuruhnya membuka mulut memeriksa tubuh.",
        targetHanzi = "医生 让 他 张开 嘴 检查 身体 。",
        targetPinyin = "Yīshēng ràng tā zhāngkāi zuǐ jiǎnchá shēntǐ .",
        wordChips = listOf("医生:yīshēng", "让:ràng", "他:tā", "张开:zhāngkāi", "嘴:zuǐ", "检查:jiǎnchá", "身体:shēntǐ", "。:.", "耳朵:ěrduo"),
        correctAnswer = "医生,让,他,张开,嘴,检查,身体,。",
        illustrationRes = 0,
        audioToSpeak = "医生让他张开嘴检查身体。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u32_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "别 用 脏 手 去 碰 嘴巴 。",
        targetPinyin = "Bié yòng zāng shǒu qù pèng zuǐba .",
        targetTranslation = "Jangan gunakan tangan kotor menyentuh mulut.",
        correctAnswer = "Bié yòng zāng shǒu qù pèng zuǐba .\n别 用 脏 手 去 碰 嘴巴 。",
        options = listOf(
            "Bié yòng zāng shǒu qù pèng zuǐba .\n别 用 脏 手 去 碰 嘴巴 。",
            "Bié yòng zāng shǒu qù pèng yǎnjing .\n别 用 脏 手 去 碰 眼睛 。",
            "Bié yòng shī shǒu qù pèng diànyuán .\n别 用 湿 手 去 碰 电源 。"
        ),
        audioToSpeak = "别用脏手去碰嘴巴。"
    ),

    // 7. Soal 7: Pilihan Gambar (嘴 -> mulut)
    Exercise(
        id = "u32_s2_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "嘴",
        targetPinyin = "zuǐ",
        targetTranslation = "mulut",
        correctAnswer = "mulut",
        audioToSpeak = "嘴",
        pictureOptions = listOf(
            PictureOption("u32_s2_p2_opt7_1", "mulut", "", R.drawable.art_person_murid, true),
            PictureOption("u32_s2_p2_opt7_2", "telinga", "", R.drawable.ic_body_eye, false),
            PictureOption("u32_s2_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u32_s2_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (mulut -> zuǐ)
    Exercise(
        id = "u32_s2_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mulut",
        sentenceWithBlank = "嘴 (________)",
        targetHanzi = "嘴",
        targetPinyin = "zuǐ",
        correctAnswer = "zui",
        keyboardKeys = listOf("z", "u", "i", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "嘴"
    ),

    // 9. Soal 9: Susun Kalimat (Pendengaran telinga kakek sangat baik.)
    Exercise(
        id = "u32_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Telinga kakek pendengarannya sangat baik.",
        targetHanzi = "爷爷 的 耳朵 听力 非常 好 。",
        targetPinyin = "Yéye de ěrduo tīnglì fēicháng hǎo .",
        wordChips = listOf("爷爷:yéye", "的:de", "耳朵:ěrduo", "听力:tīnglì", "非常:fēicháng", "好:hǎo", "。:.", "眼睛:yǎnjing"),
        correctAnswer = "爷爷,的,耳朵,听力,非常,好,。",
        audioToSpeak = "爷爷的耳朵听力非常好。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Telinga & Mulut)
    Exercise(
        id = "u32_s2_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s2_p2_m10_1", "耳朵", "ěrduo", "telinga"),
            MatchPairItem("u32_s2_p2_m10_2", "嘴", "zuǐ", "mulut"),
            MatchPairItem("u32_s2_p2_m10_3", "检查", "jiǎnchá", "memeriksa"),
            MatchPairItem("u32_s2_p2_m10_4", "听力", "tīnglì", "pendengaran")
        )
    )
)
