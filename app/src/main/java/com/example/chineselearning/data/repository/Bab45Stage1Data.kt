package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab45Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (病人 -> pasien)
    Exercise(
        id = "u45_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "病人",
        targetPinyin = "bìngrén",
        targetTranslation = "pasien",
        correctAnswer = "pasien",
        audioToSpeak = "病人",
        pictureOptions = listOf(
            PictureOption("u45_s1_p1_opt1", "pasien", "", R.drawable.ic_med_sick, true),
            PictureOption("u45_s1_p1_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s1_p1_opt3", "rumah sakit", "", R.drawable.ic_place_hospital, false),
            PictureOption("u45_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Perawat menanyakan kondisi tubuh pasien.)
    Exercise(
        id = "u45_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perawat menanyakan kondisi tubuh pasien.",
        targetHanzi = "护士 询问 病人 的 身体 状况 。",
        targetPinyin = "Hùshi xúnwèn bìngrén de shēntǐ zhuàngkuàng .",
        wordChips = listOf("护士:hùshi", "询问:xúnwèn", "病人:bìngrén", "的:de", "身体:shēntǐ", "状况:zhuàngkuàng", "。:."),
        correctAnswer = "护士,询问,病人,的,身体,状况,。",
        audioToSpeak = "护士正在病房里耐心地询问病人的身体状况。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Pasien & Rawat Inap)
    Exercise(
        id = "u45_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s1_p1_m1", "病人", "bìngrén", "pasien / orang sakit"),
            MatchPairItem("u45_s1_p1_m2", "住院", "zhùyuàn", "rawat inap / opname"),
            MatchPairItem("u45_s1_p1_m3", "护士", "hùshi", "perawat"),
            MatchPairItem("u45_s1_p1_m4", "治疗", "zhìliáo", "pengobatan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (pasien -> bìngrén)
    Exercise(
        id = "u45_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasien",
        sentenceWithBlank = "病人 (________)",
        targetHanzi = "病人",
        targetPinyin = "bìngrén",
        correctAnswer = "bingren",
        keyboardKeys = listOf("b", "i", "n", "g", "r", "e", "a", "o", "u", "d", "h", "j"),
        audioToSpeak = "病人"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u45_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sakit sebaiknya dengar saran dokter rawat inap.",
        targetHanzi = "生病 应该 听 医生 建议 住院 。",
        targetPinyin = "Shēngbìng yīnggāi tīng yīshēng jiànyì zhùyuàn .",
        wordChips = listOf("生病:shēngbìng", "应该:yīnggāi", "听:tīng", "医生:yīshēng", "建议:jiànyì", "住院:zhùyuàn", "。:."),
        correctAnswer = "生病,应该,听,医生,建议,住院,。",
        illustrationRes = 0,
        audioToSpeak = "生了重病一定要听从专业医生的建议住院治疗。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u45_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 正在 医院 接受 住院 治疗 。",
        targetPinyin = "Yéye zhèngzài yīyuàn jiēshòu zhùyuàn zhìliáo .",
        targetTranslation = "Kakek sedang menjalani rawat inap di rumah sakit.",
        correctAnswer = "Yéye zhèngzài yīyuàn jiēshòu zhùyuàn zhìliáo .\n爷爷 正在 医院 接受 住院 治疗 。",
        options = listOf(
            "Yéye zhèngzài yīyuàn jiēshòu zhùyuàn zhìliáo .\n爷爷 正在 医院 接受 住院 治疗 。",
            "Nǎinai zhèngzài bìngfáng jiēshòu yīshēng jiǎnchá .\n奶奶 正在 病房 接受 医生 检查 。",
            "Shūshu zhèngzài zhěnsuǒ jiēshòu hùshi hùlǐ .\n叔叔 正在 诊所 接受 护士 护理 。"
        ),
        audioToSpeak = "爷爷正在医院接受住院治疗。"
    ),

    // 7. Soal 7: Pilihan Gambar (住院 -> rawat inap)
    Exercise(
        id = "u45_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住院",
        targetPinyin = "zhùyuàn",
        targetTranslation = "rawat inap",
        correctAnswer = "rawat inap",
        audioToSpeak = "住院",
        pictureOptions = listOf(
            PictureOption("u45_s1_p1_opt7_1", "rawat inap", "", R.drawable.ic_med_bed_rest, true),
            PictureOption("u45_s1_p1_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s1_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u45_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (rawat inap -> zhùyuàn)
    Exercise(
        id = "u45_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rawat inap",
        sentenceWithBlank = "住院 (________)",
        targetHanzi = "住院",
        targetPinyin = "zhùyuàn",
        correctAnswer = "zhuyuan",
        keyboardKeys = listOf("z", "h", "u", "y", "a", "n", "e", "i", "o", "b", "d", "g"),
        audioToSpeak = "住院"
    ),

    // 9. Soal 9: Susun Kalimat (Dokter memeriksa kondisi pasien rawat inap.)
    Exercise(
        id = "u45_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dokter memeriksa kondisi pasien yang dirawat.",
        targetHanzi = "医生 检查 住院 病人 的 情况 。",
        targetPinyin = "Yīshēng jiǎnchá zhùyuàn bìngrén de qíngkuàng .",
        wordChips = listOf("医生:yīshēng", "检查:jiǎnchá", "住院:zhùyuàn", "病人:bìngrén", "的:de", "情况:qíngkuàng", "。:."),
        correctAnswer = "医生,检查,住院,病人,的,情况,。",
        audioToSpeak = "医生检查住院病人的情况。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Pasien & Rawat Inap)
    Exercise(
        id = "u45_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s1_p1_m10_1", "病人", "bìngrén", "pasien"),
            MatchPairItem("u45_s1_p1_m10_2", "住院", "zhùyuàn", "rawat inap"),
            MatchPairItem("u45_s1_p1_m3", "医生", "yīshēng", "dokter"),
            MatchPairItem("u45_s1_p1_m4", "情况", "qíngkuàng", "keadaan")
        )
    )
)

val bab45Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (出院 -> sembuh keluar RS)
    Exercise(
        id = "u45_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出院",
        targetPinyin = "chūyuàn",
        targetTranslation = "keluar RS",
        correctAnswer = "keluar RS",
        audioToSpeak = "出院",
        pictureOptions = listOf(
            PictureOption("u45_s1_p2_opt1", "keluar RS", "", R.drawable.ic_med_comfort_healthy, true),
            PictureOption("u45_s1_p2_opt2", "rumah sakit", "", R.drawable.ic_place_hospital, false),
            PictureOption("u45_s1_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u45_s1_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kakek akhirnya pulih keluar RS.)
    Exercise(
        id = "u45_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kakek hari ini akhirnya pulih dan keluar dari RS.",
        targetHanzi = "爷爷 今天 终于 康复 出院 了 。",
        targetPinyin = "Yéye jīntiān zhōngyú kāngfù chūyuàn le .",
        wordChips = listOf("爷爷:yéye", "今天:jīntiān", "终于:zhōngyú", "康复:kāngfù", "出院:chūyuàn", "了:le", "。:."),
        correctAnswer = "爷爷,今天,终于,康复,出院,了,。",
        audioToSpeak = "经过精心的医疗护理，爷爷今天终于康复出院了。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Keluar RS & Sehat)
    Exercise(
        id = "u45_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s1_p2_m1", "出院", "chūyuàn", "keluar RS (sembuh)"),
            MatchPairItem("u45_s1_p2_m2", "健康", "jiànkāng", "sehat / kesehatan"),
            MatchPairItem("u45_s1_p2_m3", "锻炼", "duànliàn", "olahraga"),
            MatchPairItem("u45_s1_p2_m4", "康复", "kāngfù", "pulih sembuh")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (keluar RS -> chūyuàn)
    Exercise(
        id = "u45_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keluar RS (sembuh)",
        sentenceWithBlank = "出院 (________)",
        targetHanzi = "出院",
        targetPinyin = "chūyuàn",
        correctAnswer = "chuyuan",
        keyboardKeys = listOf("c", "h", "u", "y", "a", "n", "e", "i", "o", "b", "d", "g"),
        audioToSpeak = "出院"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u45_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rajin olahraga adalah kunci menjaga kesehatan.",
        targetHanzi = "坚持 锻炼 是 保持 健康 的 秘诀 。",
        targetPinyin = "Jiānchí duànliàn shì bǎochí jiànkāng de mìjué .",
        wordChips = listOf("坚持:jiānchí", "锻炼:duànliàn", "是:shì", "保持:bǎochí", "健康:jiànkāng", "的:de", "秘诀:mìjué", "。:."),
        correctAnswer = "坚持,锻炼,是,保持,健康,的,秘诀,。",
        illustrationRes = 0,
        audioToSpeak = "坚持规律锻炼和均衡饮食是保持健康身体的秘诀。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u45_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医生 说 他 明天 就 能 出院 。",
        targetPinyin = "Yīshēng shuō tā míngtiān jiù néng chūyuàn .",
        targetTranslation = "Dokter berkata dia besok sudah bisa keluar RS.",
        correctAnswer = "Yīshēng shuō tā míngtiān jiù néng chūyuàn .\n医生 说 他 明天 就 能 出院 。",
        options = listOf(
            "Yīshēng shuō tā míngtiān jiù néng chūyuàn .\n医生 说 他 明天 就 能 出院 。",
            "Hùshi shuō tā hòutiān jiù néng kāngfù .\n护士 说 他 后天 就 能 康复 。",
            "Zhuānjiā shuō tā xiàzhōu jiù néng shàngbān .\n专家 说 他 下周 就 能 上班 。"
        ),
        audioToSpeak = "医生说他明天就能出院。"
    ),

    // 7. Soal 7: Pilihan Gambar (健康 -> sehat)
    Exercise(
        id = "u45_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "健康",
        targetPinyin = "jiànkāng",
        targetTranslation = "sehat",
        correctAnswer = "sehat",
        audioToSpeak = "健康",
        pictureOptions = listOf(
            PictureOption("u45_s1_p2_opt7_1", "sehat", "", R.drawable.ic_med_comfort_healthy, true),
            PictureOption("u45_s1_p2_opt7_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u45_s1_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u45_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (sehat -> jiànkāng)
    Exercise(
        id = "u45_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sehat / kesehatan",
        sentenceWithBlank = "健康 (________)",
        targetHanzi = "健康",
        targetPinyin = "jiànkāng",
        correctAnswer = "jiankang",
        keyboardKeys = listOf("j", "i", "a", "n", "k", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "健康"
    ),

    // 9. Soal 9: Susun Kalimat (Semoga seluruh keluarga kalian sehat selalu.)
    Exercise(
        id = "u45_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semoga seluruh keluargamu senantiasa sehat.",
        targetHanzi = "祝 你们 全家 身体 永远 健康 。",
        targetPinyin = "Zhù nǐmen quánjiā shēntǐ yǒngyuǎn jiànkāng .",
        wordChips = listOf("祝:zhù", "你们:nǐmen", "全家:quánjiā", "身体:shēntǐ", "永远:yǒngyuǎn", "健康:jiànkāng", "。:."),
        correctAnswer = "祝,你们,全家,身体,永远,健康,。",
        audioToSpeak = "祝你们全家身体永远健康。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Keluar RS & Sehat)
    Exercise(
        id = "u45_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u45_s1_p2_m10_1", "出院", "chūyuàn", "keluar RS"),
            MatchPairItem("u45_s1_p2_m10_2", "健康", "jiànkāng", "sehat"),
            MatchPairItem("u45_s1_p2_m3", "永远", "yǒngyuǎn", "selamanya"),
            MatchPairItem("u45_s1_p2_m4", "秘诀", "mìjué", "kunci rahasia")
        )
    )
)
