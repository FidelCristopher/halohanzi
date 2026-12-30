package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab203Stage5Part1Exercises = listOf(
    Exercise(
        id = "u203_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他做事一向认真负责从不拖延",
        targetPinyin = "Tā zuòshì yíxiàng rènzhēn fùzé cóng bù tuōyán",
        targetTranslation = "Dia selalu serius dan bertanggung jawab, tidak pernah menunda.",
        dialogueSpeakerText = "请提前到达以便做好准备",
        dialogueSpeakerPinyin = "Qǐng tíqián dàodá yǐbiàn zuòhǎo zhǔnbèi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一向:yíxiàng", "做事:zuòshì", "负责:fùzé", "不:bù", "从:cóng", "他:Tā", "拖延:tuōyán", "认真:rènzhēn"),
        correctAnswer = "他,做事,一向,认真,负责,从,不,拖延",
        audioToSpeak = "他做事一向认真负责从不拖延"
    ),
    Exercise(
        id = "u203_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请提前到达以便做好准备",
        targetPinyin = "Qǐng tíqián dàodá yǐbiàn zuòhǎo zhǔnbèi",
        targetTranslation = "Silakan tiba lebih awal agar bisa bersiap dengan baik.",
        dialogueSpeakerText = "他做事一向认真负责从不拖延",
        dialogueSpeakerPinyin = "Tā zuòshì yíxiàng rènzhēn fùzé cóng bù tuōyán",
        dialogueBlankIsFirst = false,
        wordChips = listOf("以便:yǐbiàn", "请:Qǐng", "提前:tíqián", "到达:dàodá", "做好:zuòhǎo", "准备:zhǔnbèi"),
        correctAnswer = "请,提前,到达,以便,做好,准备",
        audioToSpeak = "请提前到达以便做好准备"
    ),
    Exercise(
        id = "u203_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他做事一向认真负责从不拖延",
        targetPinyin = "Tā zuòshì yíxiàng rènzhēn fùzé cóng bù tuōyán",
        targetTranslation = "Dia selalu serius dan bertanggung jawab, tidak pernah menunda.",
        sentenceWithBlank = "____ 做事 一向 认真 负责 从 不 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "拖延:tuōyán", "一向:yíxiàng", "做事:zuòshì"),
        correctAnswer = "他,拖延",
        audioToSpeak = "他做事一向认真负责从不拖延"
    ),
    Exercise(
        id = "u203_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请提前到达以便做好准备",
        targetPinyin = "Qǐng tíqián dàodá yǐbiàn zuòhǎo zhǔnbèi",
        targetTranslation = "Silakan tiba lebih awal agar bisa bersiap dengan baik.",
        sentenceWithBlank = "____ 提前 到达 以便 做好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "准备:zhǔnbèi", "以便:yǐbiàn", "提前:tíqián"),
        correctAnswer = "请,准备",
        audioToSpeak = "请提前到达以便做好准备"
    ),
    Exercise(
        id = "u203_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一向",
        targetPinyin = "yíxiàng",
        targetTranslation = "selalu / sejak dulu",
        correctAnswer = "selalu / sejak dulu",
        audioToSpeak = "一向",
        pictureOptions = listOf(
            PictureOption("u203_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u203_s5_p1_opt1_1", "selalu / sejak dulu", "", R.drawable.art_gram_future, true),
            PictureOption("u203_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u203_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u203_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以便",
        targetPinyin = "yǐbiàn",
        targetTranslation = "agar / supaya",
        correctAnswer = "agar / supaya",
        audioToSpeak = "以便",
        pictureOptions = listOf(
            PictureOption("u203_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u203_s5_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u203_s5_p1_opt2_1", "agar / supaya", "", R.drawable.art_gram_future, true),
            PictureOption("u203_s5_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u203_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "患者",
        targetPinyin = "huànzhě",
        targetTranslation = "pasien / penderita",
        correctAnswer = "pasien / penderita",
        audioToSpeak = "患者",
        pictureOptions = listOf(
            PictureOption("u203_s5_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u203_s5_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u203_s5_p1_q3_pc1_opt2", "pasien / penderita", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u203_s5_p1_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u203_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u203_s5_p1_m3_1", "一向", "yíxiàng", "selalu / sejak dulu"),
            MatchPairItem("u203_s5_p1_m3_2", "以便", "yǐbiàn", "agar / supaya"),
            MatchPairItem("u203_s5_p1_m3_3", "患者", "huànzhě", "pasien / penderita")
        )
    ),

    Exercise(
        id = "u203_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selalu / sejak dulu",
        sentenceWithBlank = "一向 (________)",
        targetHanzi = "一向",
        targetPinyin = "yíxiàng",
        correctAnswer = "yixiang",
        keyboardKeys = listOf("y", "i", "x", "a", "n", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "一向"
    ),

    Exercise(
        id = "u203_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "agar / supaya",
        sentenceWithBlank = "以便 (________)",
        targetHanzi = "以便",
        targetPinyin = "yǐbiàn",
        correctAnswer = "yibian",
        keyboardKeys = listOf("y", "i", "b", "a", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "以便"
    ),

    Exercise(
        id = "u203_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 做事 一向 认真 负责 从 不 拖延",
        targetPinyin = "Tā zuòshì yíxiàng rènzhēn fùzé cóng bù tuōyán",
        targetTranslation = "Dia selalu serius dan bertanggung jawab, tidak pernah menunda.",
        correctAnswer = "Dia selalu serius dan bertanggung jawab, tidak pernah menunda.",
        audioToSpeak = "他做事一向认真负责从不拖延",
        options = listOf(
            "Dia selalu serius dan bertanggung jawab, tidak pernah menunda.",
            "Kamar terlalu berantakan, akhir pekan harus dirapikan.",
            "Pelatih lebih dulu mencontohkan gerakan standar untuk semua.",
            "Dia adalah ketua kelas unggul yang diakui semua orang."
        )
    ),

    Exercise(
        id = "u203_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 提前 到达 以便 做好 准备",
        targetPinyin = "Qǐng tíqián dàodá yǐbiàn zuòhǎo zhǔnbèi",
        targetTranslation = "Silakan tiba lebih awal agar bisa bersiap dengan baik.",
        correctAnswer = "Silakan tiba lebih awal agar bisa bersiap dengan baik.",
        illustrationRes = 0,
        audioToSpeak = "请提前到达以便做好准备",
        options = listOf(
            "Silakan tiba lebih awal agar bisa bersiap dengan baik.",
            "Dokter dengan sabar menanyakan gejala pasien.",
            "Silakan tinggalkan nomor telepon agar kami bisa segera menghubungi Anda.",
            "Pesanan makanan antar Anda sudah tiba di depan pintu."
        )
    ),

    Exercise(
        id = "u203_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia selalu serius dan bertanggung jawab, tidak pernah menunda.",
        targetHanzi = "他 做事 一向 认真 负责 从 不 拖延",
        targetPinyin = "Tā zuòshì yíxiàng rènzhēn fùzé cóng bù tuōyán",
        wordChips = listOf("一向:yíxiàng", "做事:zuòshì", "负责:fùzé", "不:bù", "从:cóng", "他:Tā", "拖延:tuōyán", "认真:rènzhēn"),
        correctAnswer = "他,做事,一向,认真,负责,从,不,拖延",
        illustrationRes = 0,
        audioToSpeak = "他做事一向认真负责从不拖延"
    ),

    Exercise(
        id = "u203_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan tiba lebih awal agar bisa bersiap dengan baik.",
        targetHanzi = "请 提前 到达 以便 做好 准备",
        targetPinyin = "Qǐng tíqián dàodá yǐbiàn zuòhǎo zhǔnbèi",
        wordChips = listOf("以便:yǐbiàn", "请:Qǐng", "提前:tíqián", "到达:dàodá", "做好:zuòhǎo", "准备:zhǔnbèi"),
        correctAnswer = "请,提前,到达,以便,做好,准备",
        audioToSpeak = "请提前到达以便做好准备"
    )
)

val bab203Stage5Part2Exercises = listOf(
    Exercise(
        id = "u203_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "以便",
        targetPinyin = "yǐbiàn",
        targetTranslation = "agar / supaya",
        correctAnswer = "agar / supaya",
        audioToSpeak = "以便",
        pictureOptions = listOf(
            PictureOption("u203_s5_p2_opt1_1", "agar / supaya", "", R.drawable.art_hobby_painting, true),
            PictureOption("u203_s5_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u203_s5_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u203_s5_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u203_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "患者",
        targetPinyin = "huànzhě",
        targetTranslation = "pasien / penderita",
        correctAnswer = "pasien / penderita",
        audioToSpeak = "患者",
        pictureOptions = listOf(
            PictureOption("u203_s5_p2_opt2_1", "pasien / penderita", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u203_s5_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u203_s5_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u203_s5_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u203_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一向",
        targetPinyin = "yíxiàng",
        targetTranslation = "selalu / sejak dulu",
        correctAnswer = "selalu / sejak dulu",
        audioToSpeak = "一向",
        pictureOptions = listOf(
            PictureOption("u203_s5_p2_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u203_s5_p2_q3_pc1_opt4", "selalu / sejak dulu", "", R.drawable.art_gram_future, true),
            PictureOption("u203_s5_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u203_s5_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u203_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u203_s5_p2_m3_1", "一向", "yíxiàng", "selalu / sejak dulu"),
            MatchPairItem("u203_s5_p2_m3_2", "以便", "yǐbiàn", "agar / supaya"),
            MatchPairItem("u203_s5_p2_m3_3", "患者", "huànzhě", "pasien / penderita")
        )
    ),

    Exercise(
        id = "u203_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "agar / supaya",
        sentenceWithBlank = "以便 (________)",
        targetHanzi = "以便",
        targetPinyin = "yǐbiàn",
        correctAnswer = "yibian",
        keyboardKeys = listOf("y", "i", "b", "a", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "以便"
    ),

    Exercise(
        id = "u203_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pasien / penderita",
        sentenceWithBlank = "患者 (________)",
        targetHanzi = "患者",
        targetPinyin = "huànzhě",
        correctAnswer = "huanzhe",
        keyboardKeys = listOf("h", "u", "a", "n", "z", "e", "i", "o", "g", "s", "t", "l"),
        audioToSpeak = "患者"
    ),

    Exercise(
        id = "u203_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医生 耐心 询问 了 患者 的 症状",
        targetPinyin = "Yīshēng nàixīn xúnwèn le huànzhě de zhèngzhuàng",
        targetTranslation = "Dokter dengan sabar menanyakan gejala pasien.",
        correctAnswer = "Dokter dengan sabar menanyakan gejala pasien.",
        audioToSpeak = "医生耐心询问了患者的症状",
        options = listOf(
            "Dokter dengan sabar menanyakan gejala pasien.",
            "Pelatih lebih dulu mencontohkan gerakan standar untuk semua.",
            "Dia adalah ketua kelas unggul yang diakui semua orang.",
            "Hari ini saya mendampingi nenek periksa ulang ke rumah sakit."
        )
    ),

    Exercise(
        id = "u203_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 留下 电话 以便 我们 及时 联系 您",
        targetPinyin = "Qǐng liúxià diànhuà yǐbiàn wǒmen jíshí liánxì nín",
        targetTranslation = "Silakan tinggalkan nomor telepon agar kami bisa segera menghubungi Anda.",
        correctAnswer = "Silakan tinggalkan nomor telepon agar kami bisa segera menghubungi Anda.",
        illustrationRes = 0,
        audioToSpeak = "请留下电话以便我们及时联系您",
        options = listOf(
            "Silakan tinggalkan nomor telepon agar kami bisa segera menghubungi Anda.",
            "Dokter dengan sabar menanyakan gejala pasien.",
            "Pesanan makanan antar Anda sudah tiba di depan pintu.",
            "Silakan pegang mikrofon dan mulai paparan Anda."
        )
    ),

    Exercise(
        id = "u203_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dokter dengan sabar menanyakan gejala pasien.",
        targetHanzi = "医生 耐心 询问 了 患者 的 症状",
        targetPinyin = "Yīshēng nàixīn xúnwèn le huànzhě de zhèngzhuàng",
        wordChips = listOf("了:le", "症状:zhèngzhuàng", "患者:huànzhě", "医生:Yīshēng", "询问:xúnwèn", "耐心:nàixīn", "的:de"),
        correctAnswer = "医生,耐心,询问,了,患者,的,症状",
        illustrationRes = 0,
        audioToSpeak = "医生耐心询问了患者的症状"
    ),

    Exercise(
        id = "u203_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan tinggalkan nomor telepon agar kami bisa segera menghubungi Anda.",
        targetHanzi = "请 留下 电话 以便 我们 及时 联系 您",
        targetPinyin = "Qǐng liúxià diànhuà yǐbiàn wǒmen jíshí liánxì nín",
        wordChips = listOf("我们:wǒmen", "联系:liánxì", "留下:liúxià", "以便:yǐbiàn", "及时:jíshí", "请:Qǐng", "电话:diànhuà", "您:nín"),
        correctAnswer = "请,留下,电话,以便,我们,及时,联系,您",
        audioToSpeak = "请留下电话以便我们及时联系您"
    )
)
