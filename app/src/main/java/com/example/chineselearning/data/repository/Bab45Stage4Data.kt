package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab45Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (发生 -> terjadi)
    Exercise(
        id = "u45_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发生",
        targetPinyin = "fāshēng",
        targetTranslation = "terjadi",
        correctAnswer = "terjadi",
        audioToSpeak = "发生",
        pictureOptions = listOf(
            PictureOption("u45_s4_p1_opt1", "terjadi", "", R.drawable.ic_place_hospital, true),
            PictureOption("u45_s4_p1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u45_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Di depan RS terjadi kecelakaan.)
    Exercise(
        id = "u45_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di depan gerbang rumah sakit terjadi kecelakaan.",
        targetHanzi = "医院 门口 发生 了 一 起 车祸 。",
        targetPinyin = "Yīyuàn ménkǒu fāshēng le yì qǐ chēhuò .",
        wordChips = listOf("医院:Yīyuàn", "门口:ménkǒu", "发生:fāshēng", "了:le", "一:yì", "起:qǐ", "车祸:chēhuò", "。:."),
        correctAnswer = "医院,门口,发生,了,一,起,车祸,。",
        audioToSpeak = "医院门口发生了一起轻微碰撞的交通事故。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Terjadi & Menemukan Gejala)
    Exercise(
        id = "u45_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s4_p1_m1", "发生", "fāshēng", "terjadi"),
            MatchPairItem("u45_s4_p1_m2", "发现", "fāxiàn", "menemukan"),
            MatchPairItem("u45_s4_p1_m3", "车祸", "chēhuò", "kecelakaan"),
            MatchPairItem("u45_s4_p1_m4", "问题", "wèntí", "masalah")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (terjadi -> fāshēng)
    Exercise(
        id = "u45_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terjadi",
        sentenceWithBlank = "发生 (________)",
        targetHanzi = "发生",
        targetPinyin = "fāshēng",
        correctAnswer = "fasheng",
        keyboardKeys = listOf("f", "a", "s", "h", "e", "n", "g", "i", "o", "u", "b", "d"),
        audioToSpeak = "发生"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u45_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat periksa dokter menyadari masalah tensi darah.",
        targetHanzi = "检查 时 医生 发现 了 血压 问题 。",
        targetPinyin = "Jiǎnchá shí yīshēng fāxiàn le xuèyā wèntí .",
        wordChips = listOf("检查:Jiǎnchá", "时:shí", "医生:yīshēng", "发现:fāxiàn", "了:le", "血压:xuèyā", "问题:wèntí", "。:."),
        correctAnswer = "检查,时,医生,发现,了,血压,问题,。",
        illustrationRes = 0,
        audioToSpeak = "体检时医生早期发现了他血压偏高的问题。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u45_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 发现 他 最近 确实 变 瘦 了 。",
        targetPinyin = "Wǒmen fāxiàn tā zuìjìn quèshí biàn shòu le .",
        targetTranslation = "Kami menyadari dia akhir-akhir ini memang kurusan.",
        correctAnswer = "Wǒmen fāxiàn tā zuìjìn quèshí biàn shòu le .\n我们 发现 他 最近 确实 变 瘦 了 。",
        options = listOf(
            "Wǒmen fāxiàn tā zuìjìn quèshí biàn shòu le .\n我们 发现 他 最近 确实 变 瘦 了 。",
            "Dàjiā fāxiàn tā zuìjìn quèshí biàn pàng le .\n大家 发现 她 最近 确实 变 胖 了 。",
            "Lǎoshī fāxiàn tā zuìjìn quèshí biàn qiáng le .\n老师 发现 他 最近 确实 变 强 了 。"
        ),
        audioToSpeak = "我们发现他最近确实变瘦了。"
    ),

    // 7. Soal 7: Pilihan Gambar (发现 -> menemukan / menyadari)
    Exercise(
        id = "u45_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发现",
        targetPinyin = "fāxiàn",
        targetTranslation = "menyadari",
        correctAnswer = "menyadari",
        audioToSpeak = "发现",
        pictureOptions = listOf(
            PictureOption("u45_s4_p1_opt7_1", "menyadari", "", R.drawable.art_person_dokter, true),
            PictureOption("u45_s4_p1_opt7_2", "rumah sakit", "", R.drawable.ic_place_hospital, false),
            PictureOption("u45_s4_p1_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u45_s4_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (menemukan -> fāxiàn)
    Exercise(
        id = "u45_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menemukan / menyadari",
        sentenceWithBlank = "发现 (________)",
        targetHanzi = "发现",
        targetPinyin = "fāxiàn",
        correctAnswer = "faxian",
        keyboardKeys = listOf("f", "a", "x", "i", "n", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "发现"
    ),

    // 9. Soal 9: Susun Kalimat (Tadi di ruang rawat terjadi apa?)
    Exercise(
        id = "u45_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tadi di dalam ruang rawat sebenarnya terjadi apa?",
        targetHanzi = "刚才 病房 里 到底 发生 了 什么 ？",
        targetPinyin = "Gāngcái bìngfáng lǐ dàodǐ fāshēng le shénme ?",
        wordChips = listOf("刚才:Gāngcái", "病房:bìngfáng", "里:lǐ", "到底:dàodǐ", "发生:fāshēng", "了:le", "什么:shénme", "？:?"),
        correctAnswer = "刚才,病房,里,到底,发生,了,什么,？",
        audioToSpeak = "刚才病房里到底发生了什么？"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Terjadi & Sadar)
    Exercise(
        id = "u45_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s4_p1_m10_1", "发生", "fāshēng", "terjadi"),
            MatchPairItem("u45_s4_p1_m10_2", "发现", "fāxiàn", "menyadari"),
            MatchPairItem("u45_s4_p1_m3", "血压", "xuèyā", "tensi darah"),
            MatchPairItem("u45_s4_p1_m4", "病房", "bìngfáng", "kamar rawat")
        )
    )
)

val bab45Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (担心 -> cemas / khawatir)
    Exercise(
        id = "u45_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "担心",
        targetPinyin = "dānxīn",
        targetTranslation = "khawatir",
        correctAnswer = "khawatir",
        audioToSpeak = "担心",
        pictureOptions = listOf(
            PictureOption("u45_s4_p2_opt1", "khawatir", "", R.drawable.ic_med_sick, true),
            PictureOption("u45_s4_p2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s4_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u45_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Keluarga di luar cemas mengkhawatirkan pasien.)
    Exercise(
        id = "u45_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Keluarga di luar pintu cemas mengkhawatirkan pasien.",
        targetHanzi = "家属 在 门 外 担心 着 病人 。",
        targetPinyin = "Jiāshǔ zài mén wài dānxīn zhe bìngrén .",
        wordChips = listOf("家属:Jiāshǔ", "在:zài", "门:mén", "外:wài", "担心:dānxīn", "着:zhe", "病人:bìngrén", "。:."),
        correctAnswer = "家属,在,门,外,担心,着,病人,。",
        audioToSpeak = "家属在门外担心着病人。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Khawatir & Tenang)
    Exercise(
        id = "u45_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s4_p2_m1", "担心", "dānxīn", "khawatir / cemas"),
            MatchPairItem("u45_s4_p2_m2", "放心", "fàngxīn", "tenang / lega"),
            MatchPairItem("u45_s4_p2_m3", "正常", "zhèngcháng", "normal"),
            MatchPairItem("u45_s4_p2_m4", "结果", "jiéguǒ", "hasil")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (khawatir -> dānxīn)
    Exercise(
        id = "u45_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "khawatir",
        sentenceWithBlank = "担心 (________)",
        targetHanzi = "担心",
        targetPinyin = "dānxīn",
        correctAnswer = "danxin",
        keyboardKeys = listOf("d", "a", "n", "x", "i", "e", "o", "u", "b", "g", "h", "j"),
        audioToSpeak = "担心"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u45_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Periksa normal, keluarga akhirnya bisa tenang.",
        targetHanzi = "检查 正常 ， 家人 终于 可以 放心 了 。",
        targetPinyin = "Jiǎnchá zhèngcháng , jiārén zhōngyú kěyǐ fàngxīn le .",
        wordChips = listOf("检查:Jiǎnchá", "正常:zhèngcháng", "，:,", "家人:jiārén", "终于:zhōngyú", "可以:kěyǐ", "放心:fàngxīn", "了:le", "。:."),
        correctAnswer = "检查,正常,，,家人,终于,可以,放心,了,。",
        illustrationRes = 0,
        audioToSpeak = "检查结果一切正常，病人家属这下终于可以彻底放心了。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u45_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医生 说 病 不 重 ， 请 大家 放心 。",
        targetPinyin = "Yīshēng shuō bìng bú zhòng , qǐng dàjiā fàngxīn .",
        targetTranslation = "Dokter berkata sakit tidak parah, tolong tenanglah.",
        correctAnswer = "Yīshēng shuō bìng bú zhòng , qǐng dàjiā fàngxīn .\n医生 说 病 不 重 ， 请 大家 放心 。",
        options = listOf(
            "Yīshēng shuō bìng bú zhòng , qǐng dàjiā fàngxīn .\n医生 说 病 不 重 ， 请 大家 放心 。",
            "Hùshi shuō shāng bú tòng , qǐng dàjiā ānxiē .\n护士 说 伤 不 痛 ， 请 大家 安歇 。",
            "Zhuānjiā shuō zhèng bù jí , qǐng dàjiā dìngxīn .\n专家 说 症 不 急 ， 请 大家 定心 。"
        ),
        audioToSpeak = "医生说病不重，请大家放心。"
    ),

    // 7. Soal 7: Pilihan Gambar (放心 -> merasa tenang)
    Exercise(
        id = "u45_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "放心",
        targetPinyin = "fàngxīn",
        targetTranslation = "tenang lega",
        correctAnswer = "tenang lega",
        audioToSpeak = "放心",
        pictureOptions = listOf(
            PictureOption("u45_s4_p2_opt7_1", "tenang lega", "", R.drawable.ic_med_comfort_healthy, true),
            PictureOption("u45_s4_p2_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s4_p2_opt3", "anak", "", R.drawable.art_child_girl, false),
            PictureOption("u45_s4_p2_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (tenang -> fàngxīn)
    Exercise(
        id = "u45_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenang / lega",
        sentenceWithBlank = "放心 (________)",
        targetHanzi = "放心",
        targetPinyin = "fàngxīn",
        correctAnswer = "fangxin",
        keyboardKeys = listOf("f", "a", "n", "g", "x", "i", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "放心"
    ),

    // 9. Soal 9: Susun Kalimat (Kamu jangan cemas, obat ini manjur.)
    Exercise(
        id = "u45_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kamu jangan khawatir, obat ini sangat berkhasiat.",
        targetHanzi = "你 别 担心 ， 这个 药 很 管用 。",
        targetPinyin = "Nǐ bié dānxīn , zhège yào hěn guǎnyòng .",
        wordChips = listOf("你:Nǐ", "别:bié", "担心:dānxīn", "，:,", "这个:zhège", "药:yào", "很:hěn", "管用:guǎnyòng", "。:."),
        correctAnswer = "你,别,担心,，,这个,药,很,管用,。",
        audioToSpeak = "你别担心，这个药很管用。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Cemas & Lega)
    Exercise(
        id = "u45_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s4_p2_m10_1", "担心", "dānxīn", "khawatir"),
            MatchPairItem("u45_s4_p2_m10_2", "放心", "fàngxīn", "lega tenang"),
            MatchPairItem("u45_s4_p2_m3", "药", "yào", "obat"),
            MatchPairItem("u45_s4_p2_m4", "家人", "jiārén", "keluarga")
        )
    )
)
