package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab133Stage2Part1Exercises = listOf(
    Exercise(
        id = "u133_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "救护车很快就到了。",
        targetPinyin = "Jiùhùchē hěnkuài jiù dàole.",
        targetTranslation = "Ambulans segera tiba.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("就:jiù", "很快:hěnkuài", "到了。:dàole.", "救护车:Jiùhùchē"),
        correctAnswer = "救护车,很快,就,到了。",
        audioToSpeak = "救护车很快就到了。"
    ),
    Exercise(
        id = "u133_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "病人被送进急诊。",
        targetPinyin = "Bìngrén bèi sòngjìn jízhěn.",
        targetTranslation = "Pasien dibawa masuk ke UGD.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("被:bèi", "送进:sòngjìn", "病人:Bìngrén", "急诊。:jízhěn."),
        correctAnswer = "病人,被,送进,急诊。",
        audioToSpeak = "病人被送进急诊。"
    ),
    Exercise(
        id = "u133_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "救护车很快就到了。",
        targetPinyin = "Jiùhùchē hěnkuài jiù dàole.",
        targetTranslation = "Ambulans segera tiba.",
        sentenceWithBlank = "____ 很快 就 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("救护车:Jiùhùchē", "到了。:dàole.", "就:jiù", "很快:hěnkuài"),
        correctAnswer = "救护车,到了。",
        audioToSpeak = "救护车很快就到了。"
    ),
    Exercise(
        id = "u133_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "病人被送进急诊。",
        targetPinyin = "Bìngrén bèi sòngjìn jízhěn.",
        targetTranslation = "Pasien dibawa masuk ke UGD.",
        sentenceWithBlank = "____ 被 送进 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("病人:Bìngrén", "急诊。:jízhěn.", "被:bèi", "送进:sòngjìn"),
        correctAnswer = "病人,急诊。",
        audioToSpeak = "病人被送进急诊。"
    ),
    Exercise(
        id = "u133_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "救护车",
        targetPinyin = "jiùhùchē",
        targetTranslation = "ambulans",
        correctAnswer = "ambulans",
        audioToSpeak = "救护车",
        pictureOptions = listOf(
            PictureOption("u133_s2_p1_opt1_1", "ambulans", "", R.drawable.art_person_dokter, true),
            PictureOption("u133_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u133_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u133_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u133_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "急诊",
        targetPinyin = "jízhěn",
        targetTranslation = "unit gawat darurat (UGD)",
        correctAnswer = "unit gawat darurat (UGD)",
        audioToSpeak = "急诊",
        pictureOptions = listOf(
            PictureOption("u133_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u133_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u133_s2_p1_opt2_1", "unit gawat darurat (UGD)", "", R.drawable.art_digi_internet, true),
            PictureOption("u133_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u133_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抢救",
        targetPinyin = "qiǎngjiù",
        targetTranslation = "menyelamatkan (darurat)",
        correctAnswer = "menyelamatkan (darurat)",
        audioToSpeak = "抢救",
        pictureOptions = listOf(
            PictureOption("u133_s2_p1_q3_pc1_opt2", "menyelamatkan (darurat)", "", R.drawable.art_person_dokter, true),
            PictureOption("u133_s2_p1_q3_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u133_s2_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u133_s2_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u133_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s2_p1_m3_1", "救护车", "jiùhùchē", "ambulans"),
            MatchPairItem("u133_s2_p1_m3_2", "急诊", "jízhěn", "unit gawat darurat (UGD)"),
            MatchPairItem("u133_s2_p1_m3_3", "抢救", "qiǎngjiù", "menyelamatkan (darurat)")
        )
    ),

    Exercise(
        id = "u133_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ambulans",
        sentenceWithBlank = "救护车 (________)",
        targetHanzi = "救护车",
        targetPinyin = "jiùhùchē",
        correctAnswer = "jiuhuche",
        keyboardKeys = listOf("j", "i", "u", "h", "c", "e", "a", "o", "n", "g", "s", "t"),
        audioToSpeak = "救护车"
    ),

    Exercise(
        id = "u133_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "unit gawat darurat (UGD)",
        sentenceWithBlank = "急诊 (________)",
        targetHanzi = "急诊",
        targetPinyin = "jízhěn",
        correctAnswer = "jizhen",
        keyboardKeys = listOf("j", "i", "z", "h", "e", "n", "a", "o", "u", "g", "s", "t"),
        audioToSpeak = "急诊"
    ),

    Exercise(
        id = "u133_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "救护车 很快 就 到了。",
        targetPinyin = "Jiùhùchē hěnkuài jiù dàole.",
        targetTranslation = "Ambulans segera tiba.",
        correctAnswer = "Ambulans segera tiba.",
        audioToSpeak = "救护车很快就到了。",
        options = listOf(
            "Ambulans segera tiba.",
            "Dokter sedang berupaya penuh menyelamatkan pasien terluka ini.",
            "Mendengar suara ambulans, kendaraan segera memberi jalan.",
            "Dia menyelamatkan seekor anak kucing."
        )
    ),

    Exercise(
        id = "u133_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "病人 被 送进 急诊。",
        targetPinyin = "Bìngrén bèi sòngjìn jízhěn.",
        targetTranslation = "Pasien dibawa masuk ke UGD.",
        correctAnswer = "Pasien dibawa masuk ke UGD.",
        illustrationRes = 0,
        audioToSpeak = "病人被送进急诊。",
        options = listOf(
            "Pasien dibawa masuk ke UGD.",
            "Dia tergesa-gesa berlari keluar pintu.",
            "Daerah bencana sekarang sangat membutuhkan air minum bersih.",
            "Mendengar teriakan minta tolong, semua bergegas membantu."
        )
    ),

    Exercise(
        id = "u133_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ambulans segera tiba.",
        targetHanzi = "救护车 很快 就 到了。",
        targetPinyin = "Jiùhùchē hěnkuài jiù dàole.",
        wordChips = listOf("就:jiù", "很快:hěnkuài", "到了。:dàole.", "救护车:Jiùhùchē"),
        correctAnswer = "救护车,很快,就,到了。",
        illustrationRes = 0,
        audioToSpeak = "救护车很快就到了。"
    ),

    Exercise(
        id = "u133_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pasien dibawa masuk ke UGD.",
        targetHanzi = "病人 被 送进 急诊。",
        targetPinyin = "Bìngrén bèi sòngjìn jízhěn.",
        wordChips = listOf("被:bèi", "送进:sòngjìn", "病人:Bìngrén", "急诊。:jízhěn."),
        correctAnswer = "病人,被,送进,急诊。",
        audioToSpeak = "病人被送进急诊。"
    )
)

val bab133Stage2Part2Exercises = listOf(
    Exercise(
        id = "u133_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "急诊",
        targetPinyin = "jízhěn",
        targetTranslation = "unit gawat darurat (UGD)",
        correctAnswer = "unit gawat darurat (UGD)",
        audioToSpeak = "急诊",
        pictureOptions = listOf(
            PictureOption("u133_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u133_s2_p2_opt1_1", "unit gawat darurat (UGD)", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u133_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u133_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u133_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抢救",
        targetPinyin = "qiǎngjiù",
        targetTranslation = "menyelamatkan (darurat)",
        correctAnswer = "menyelamatkan (darurat)",
        audioToSpeak = "抢救",
        pictureOptions = listOf(
            PictureOption("u133_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u133_s2_p2_opt2_1", "menyelamatkan (darurat)", "", R.drawable.art_person_dokter, true),
            PictureOption("u133_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u133_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u133_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "救护车",
        targetPinyin = "jiùhùchē",
        targetTranslation = "ambulans",
        correctAnswer = "ambulans",
        audioToSpeak = "救护车",
        pictureOptions = listOf(
            PictureOption("u133_s2_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u133_s2_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u133_s2_p2_q3_pc1_opt2", "ambulans", "", R.drawable.art_person_dokter, true),
            PictureOption("u133_s2_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u133_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u133_s2_p2_m3_1", "救护车", "jiùhùchē", "ambulans"),
            MatchPairItem("u133_s2_p2_m3_2", "急诊", "jízhěn", "unit gawat darurat (UGD)"),
            MatchPairItem("u133_s2_p2_m3_3", "抢救", "qiǎngjiù", "menyelamatkan (darurat)")
        )
    ),

    Exercise(
        id = "u133_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "unit gawat darurat (UGD)",
        sentenceWithBlank = "急诊 (________)",
        targetHanzi = "急诊",
        targetPinyin = "jízhěn",
        correctAnswer = "jizhen",
        keyboardKeys = listOf("j", "i", "z", "h", "e", "n", "a", "o", "u", "g", "s", "t"),
        audioToSpeak = "急诊"
    ),

    Exercise(
        id = "u133_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyelamatkan (darurat)",
        sentenceWithBlank = "抢救 (________)",
        targetHanzi = "抢救",
        targetPinyin = "qiǎngjiù",
        correctAnswer = "qiangjiu",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "j", "u", "e", "o", "h", "s", "t"),
        audioToSpeak = "抢救"
    ),

    Exercise(
        id = "u133_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医生正在 全力 抢救 这位 受伤 病人。",
        targetPinyin = "Yīshēngzhèngzài quánlì qiǎngjiù zhèwèi shòushāng bìngrén.",
        targetTranslation = "Dokter sedang berupaya penuh menyelamatkan pasien terluka ini.",
        correctAnswer = "Dokter sedang berupaya penuh menyelamatkan pasien terluka ini.",
        audioToSpeak = "医生正在全力抢救这位受伤病人。",
        options = listOf(
            "Dokter sedang berupaya penuh menyelamatkan pasien terluka ini.",
            "Mendengar suara ambulans, kendaraan segera memberi jalan.",
            "Dia menyelamatkan seekor anak kucing.",
            "Dia tergesa-gesa berlari keluar pintu."
        )
    ),

    Exercise(
        id = "u133_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "听到 救护车 声音， 车辆 纷纷 让路。",
        targetPinyin = "Tīngdào jiùhùchē shēngyīn, chēliàng fēnfēn rànglù.",
        targetTranslation = "Mendengar suara ambulans, kendaraan segera memberi jalan.",
        correctAnswer = "Mendengar suara ambulans, kendaraan segera memberi jalan.",
        illustrationRes = 0,
        audioToSpeak = "听到救护车声音，车辆纷纷让路。",
        options = listOf(
            "Mendengar suara ambulans, kendaraan segera memberi jalan.",
            "Daerah bencana sekarang sangat membutuhkan air minum bersih.",
            "Mendengar teriakan minta tolong, semua bergegas membantu.",
            "Lukanya sudah sembuh."
        )
    ),

    Exercise(
        id = "u133_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dokter sedang berupaya penuh menyelamatkan pasien terluka ini.",
        targetHanzi = "医生正在 全力 抢救 这位 受伤 病人。",
        targetPinyin = "Yīshēngzhèngzài quánlì qiǎngjiù zhèwèi shòushāng bìngrén.",
        wordChips = listOf("病人。:bìngrén.", "这位:zhèwèi", "受伤:shòushāng", "医生正在:Yīshēngzhèngzài", "抢救:qiǎngjiù", "全力:quánlì"),
        correctAnswer = "医生正在,全力,抢救,这位,受伤,病人。",
        illustrationRes = 0,
        audioToSpeak = "医生正在全力抢救这位受伤病人。"
    ),

    Exercise(
        id = "u133_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendengar suara ambulans, kendaraan segera memberi jalan.",
        targetHanzi = "听到 救护车 声音， 车辆 纷纷 让路。",
        targetPinyin = "Tīngdào jiùhùchē shēngyīn, chēliàng fēnfēn rànglù.",
        wordChips = listOf("让路。:rànglù.", "纷纷:fēnfēn", "车辆:chēliàng", "听到:Tīngdào", "救护车:jiùhùchē", "声音，:shēngyīn,"),
        correctAnswer = "听到,救护车,声音，,车辆,纷纷,让路。",
        audioToSpeak = "听到救护车声音，车辆纷纷让路。"
    )
)
