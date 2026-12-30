package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab129Stage1Part1Exercises = listOf(
    Exercise(
        id = "u129_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "门诊在一楼。",
        targetPinyin = "Ménzhěn zài yī lóu.",
        targetTranslation = "Klinik rawat jalan di lantai satu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在:zài", "楼。:lóu.", "一:yī", "门诊:Ménzhěn"),
        correctAnswer = "门诊,在,一,楼。",
        audioToSpeak = "门诊在一楼。"
    ),
    Exercise(
        id = "u129_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "医生正在诊断病情。",
        targetPinyin = "Yīshēng zhèngzài zhěnduàn bìngqíng.",
        targetTranslation = "Dokter sedang mendiagnosis penyakit.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("医生:Yīshēng", "病情。:bìngqíng.", "正在:zhèngzài", "诊断:zhěnduàn"),
        correctAnswer = "医生,正在,诊断,病情。",
        audioToSpeak = "医生正在诊断病情。"
    ),
    Exercise(
        id = "u129_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "门诊在一楼。",
        targetPinyin = "Ménzhěn zài yī lóu.",
        targetTranslation = "Klinik rawat jalan di lantai satu.",
        sentenceWithBlank = "____ 在 一 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("门诊:Ménzhěn", "楼。:lóu.", "在:zài", "一:yī"),
        correctAnswer = "门诊,楼。",
        audioToSpeak = "门诊在一楼。"
    ),
    Exercise(
        id = "u129_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "医生正在诊断病情。",
        targetPinyin = "Yīshēng zhèngzài zhěnduàn bìngqíng.",
        targetTranslation = "Dokter sedang mendiagnosis penyakit.",
        sentenceWithBlank = "____ 正在 诊断 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("医生:Yīshēng", "病情。:bìngqíng.", "正在:zhèngzài", "诊断:zhěnduàn"),
        correctAnswer = "医生,病情。",
        audioToSpeak = "医生正在诊断病情。"
    ),
    Exercise(
        id = "u129_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "门诊",
        targetPinyin = "ménzhěn",
        targetTranslation = "klinik rawat jalan",
        correctAnswer = "klinik rawat jalan",
        audioToSpeak = "门诊",
        pictureOptions = listOf(
            PictureOption("u129_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u129_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u129_s1_p1_opt1_1", "klinik rawat jalan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u129_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u129_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诊断",
        targetPinyin = "zhěnduàn",
        targetTranslation = "mendiagnosis",
        correctAnswer = "mendiagnosis",
        audioToSpeak = "诊断",
        pictureOptions = listOf(
            PictureOption("u129_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u129_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u129_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u129_s1_p1_opt2_1", "mendiagnosis", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),

    Exercise(
        id = "u129_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "治疗",
        targetPinyin = "zhìliáo",
        targetTranslation = "mengobati, perawatan",
        correctAnswer = "mengobati, perawatan",
        audioToSpeak = "治疗",
        pictureOptions = listOf(
            PictureOption("u129_s1_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u129_s1_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u129_s1_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u129_s1_p1_q3_pc1_opt3", "mengobati, perawatan", "", R.drawable.art_med_pharmacy, true)
        )
    ),
    Exercise(
        id = "u129_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s1_p1_m3_1", "门诊", "ménzhěn", "klinik rawat jalan"),
            MatchPairItem("u129_s1_p1_m3_2", "诊断", "zhěnduàn", "mendiagnosis"),
            MatchPairItem("u129_s1_p1_m3_3", "治疗", "zhìliáo", "mengobati, perawatan")
        )
    ),

    Exercise(
        id = "u129_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "klinik rawat jalan",
        sentenceWithBlank = "门诊 (________)",
        targetHanzi = "门诊",
        targetPinyin = "ménzhěn",
        correctAnswer = "menzhen",
        keyboardKeys = listOf("m", "e", "n", "z", "h", "a", "i", "o", "u", "g", "s", "t"),
        audioToSpeak = "门诊"
    ),

    Exercise(
        id = "u129_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendiagnosis",
        sentenceWithBlank = "诊断 (________)",
        targetHanzi = "诊断",
        targetPinyin = "zhěnduàn",
        correctAnswer = "zhenduan",
        keyboardKeys = listOf("z", "h", "e", "n", "d", "u", "a", "i", "o", "g", "s", "t"),
        audioToSpeak = "诊断"
    ),

    Exercise(
        id = "u129_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "门诊 在 一 楼。",
        targetPinyin = "Ménzhěn zài yī lóu.",
        targetTranslation = "Klinik rawat jalan di lantai satu.",
        correctAnswer = "Klinik rawat jalan di lantai satu.",
        audioToSpeak = "门诊在一楼。",
        options = listOf(
            "Klinik rawat jalan di lantai satu.",
            "Adik perempuan sedang belajar ilmu kedokteran.",
            "Obat ini bisa menyembuhkan flu.",
            "Fasilitas medis rumah sakit ini sangat baik."
        )
    ),

    Exercise(
        id = "u129_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "医生 正在 诊断 病情。",
        targetPinyin = "Yīshēng zhèngzài zhěnduàn bìngqíng.",
        targetTranslation = "Dokter sedang mendiagnosis penyakit.",
        correctAnswer = "Dokter sedang mendiagnosis penyakit.",
        illustrationRes = 0,
        audioToSpeak = "医生正在诊断病情。",
        options = listOf(
            "Dokter sedang mendiagnosis penyakit.",
            "Fasilitas medis rumah sakit ini sangat baik.",
            "Dokter dengan cepat menyembuhkan batuk saya.",
            "Harap simpan obat-obatan dengan baik."
        )
    ),

    Exercise(
        id = "u129_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Klinik rawat jalan di lantai satu.",
        targetHanzi = "门诊 在 一 楼。",
        targetPinyin = "Ménzhěn zài yī lóu.",
        wordChips = listOf("在:zài", "楼。:lóu.", "一:yī", "门诊:Ménzhěn"),
        correctAnswer = "门诊,在,一,楼。",
        illustrationRes = 0,
        audioToSpeak = "门诊在一楼。"
    ),

    Exercise(
        id = "u129_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dokter sedang mendiagnosis penyakit.",
        targetHanzi = "医生 正在 诊断 病情。",
        targetPinyin = "Yīshēng zhèngzài zhěnduàn bìngqíng.",
        wordChips = listOf("医生:Yīshēng", "病情。:bìngqíng.", "正在:zhèngzài", "诊断:zhěnduàn"),
        correctAnswer = "医生,正在,诊断,病情。",
        audioToSpeak = "医生正在诊断病情。"
    )
)

val bab129Stage1Part2Exercises = listOf(
    Exercise(
        id = "u129_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诊断",
        targetPinyin = "zhěnduàn",
        targetTranslation = "mendiagnosis",
        correctAnswer = "mendiagnosis",
        audioToSpeak = "诊断",
        pictureOptions = listOf(
            PictureOption("u129_s1_p2_opt1_1", "mendiagnosis", "", R.drawable.art_digi_camera, true),
            PictureOption("u129_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u129_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u129_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u129_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "治疗",
        targetPinyin = "zhìliáo",
        targetTranslation = "mengobati, perawatan",
        correctAnswer = "mengobati, perawatan",
        audioToSpeak = "治疗",
        pictureOptions = listOf(
            PictureOption("u129_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u129_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u129_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u129_s1_p2_opt2_1", "mengobati, perawatan", "", R.drawable.art_med_pharmacy, true)
        )
    ),

    Exercise(
        id = "u129_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "门诊",
        targetPinyin = "ménzhěn",
        targetTranslation = "klinik rawat jalan",
        correctAnswer = "klinik rawat jalan",
        audioToSpeak = "门诊",
        pictureOptions = listOf(
            PictureOption("u129_s1_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u129_s1_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u129_s1_p2_q3_pc1_opt4", "klinik rawat jalan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u129_s1_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u129_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u129_s1_p2_m3_1", "门诊", "ménzhěn", "klinik rawat jalan"),
            MatchPairItem("u129_s1_p2_m3_2", "诊断", "zhěnduàn", "mendiagnosis"),
            MatchPairItem("u129_s1_p2_m3_3", "治疗", "zhìliáo", "mengobati, perawatan")
        )
    ),

    Exercise(
        id = "u129_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendiagnosis",
        sentenceWithBlank = "诊断 (________)",
        targetHanzi = "诊断",
        targetPinyin = "zhěnduàn",
        correctAnswer = "zhenduan",
        keyboardKeys = listOf("z", "h", "e", "n", "d", "u", "a", "i", "o", "g", "s", "t"),
        audioToSpeak = "诊断"
    ),

    Exercise(
        id = "u129_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengobati, perawatan",
        sentenceWithBlank = "治疗 (________)",
        targetHanzi = "治疗",
        targetPinyin = "zhìliáo",
        correctAnswer = "zhiliao",
        keyboardKeys = listOf("z", "h", "i", "l", "a", "o", "e", "u", "n", "g", "s", "t"),
        audioToSpeak = "治疗"
    ),

    Exercise(
        id = "u129_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这种 病 需要 长期 接受 治疗。",
        targetPinyin = "Zhèzhǒng bìng xūyào chángqī jiēshòu zhìliáo.",
        targetTranslation = "Penyakit ini perlu menjalani perawatan jangka panjang.",
        correctAnswer = "Penyakit ini perlu menjalani perawatan jangka panjang.",
        audioToSpeak = "这种病需要长期接受治疗。",
        options = listOf(
            "Penyakit ini perlu menjalani perawatan jangka panjang.",
            "Obat ini bisa menyembuhkan flu.",
            "Fasilitas medis rumah sakit ini sangat baik.",
            "Dokter dengan cepat menyembuhkan batuk saya."
        )
    ),

    Exercise(
        id = "u129_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我明天 上午 去 医院 看 门诊。",
        targetPinyin = "Wǒmíngtiān shàngwǔ qù yīyuàn kàn ménzhěn.",
        targetTranslation = "Saya besok pagi pergi ke klinik rawat jalan rumah sakit.",
        correctAnswer = "Saya besok pagi pergi ke klinik rawat jalan rumah sakit.",
        illustrationRes = 0,
        audioToSpeak = "我明天上午去医院看门诊。",
        options = listOf(
            "Saya besok pagi pergi ke klinik rawat jalan rumah sakit.",
            "Dokter dengan cepat menyembuhkan batuk saya.",
            "Harap simpan obat-obatan dengan baik.",
            "Buah mengandung banyak vitamin."
        )
    ),

    Exercise(
        id = "u129_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penyakit ini perlu menjalani perawatan jangka panjang.",
        targetHanzi = "这种 病 需要 长期 接受 治疗。",
        targetPinyin = "Zhèzhǒng bìng xūyào chángqī jiēshòu zhìliáo.",
        wordChips = listOf("病:bìng", "长期:chángqī", "需要:xūyào", "这种:Zhèzhǒng", "接受:jiēshòu", "治疗。:zhìliáo."),
        correctAnswer = "这种,病,需要,长期,接受,治疗。",
        illustrationRes = 0,
        audioToSpeak = "这种病需要长期接受治疗。"
    ),

    Exercise(
        id = "u129_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya besok pagi pergi ke klinik rawat jalan rumah sakit.",
        targetHanzi = "我明天 上午 去 医院 看 门诊。",
        targetPinyin = "Wǒmíngtiān shàngwǔ qù yīyuàn kàn ménzhěn.",
        wordChips = listOf("看:kàn", "门诊。:ménzhěn.", "去:qù", "上午:shàngwǔ", "我明天:Wǒmíngtiān", "医院:yīyuàn"),
        correctAnswer = "我明天,上午,去,医院,看,门诊。",
        audioToSpeak = "我明天上午去医院看门诊。"
    )
)
