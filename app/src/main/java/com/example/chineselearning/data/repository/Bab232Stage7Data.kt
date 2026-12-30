package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 232 - Stage 7: Bahan & Perkiraan
 * Kosakata: 料 (liào), 料到 (liàodào)
 */

val bab232Stage7Part1Exercises = listOf(
    Exercise(
        id = "u232_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这碗面的料给得非常足",
        targetPinyin = "Zhèwǎn miàn de liào gěide fēicháng zú",
        targetTranslation = "Isian bahan semangkuk mi ini diberikan sangat melimpah.",
        dialogueSpeakerText = "谁也没料到今天会下大雪",
        dialogueSpeakerPinyin = "Shéi yě méi liàodào jīntiān huì xià dàxuě",
        dialogueBlankIsFirst = true,
        wordChips = listOf("给得:gěide", "的:de", "料:liào", "这碗:Zhèwǎn", "非常:fēicháng", "面:miàn", "足:zú"),
        correctAnswer = "这碗,面,的,料,给得,非常,足",
        audioToSpeak = "这碗面的料给得非常足。"
    ),
    Exercise(
        id = "u232_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "谁也没料到今天会下大雪",
        targetPinyin = "Shéi yě méi liàodào jīntiān huì xià dàxuě",
        targetTranslation = "Tidak ada yang memperkirakan hari ini akan turun salju lebat.",
        dialogueSpeakerText = "这碗面的料给得非常足",
        dialogueSpeakerPinyin = "Zhèwǎn miàn de liào gěide fēicháng zú",
        dialogueBlankIsFirst = false,
        wordChips = listOf("今天:jīntiān", "料到:liàodào", "下:xià", "也:yě", "谁:Shéi", "会:huì", "大雪:dàxuě", "没:méi"),
        correctAnswer = "谁,也,没,料到,今天,会,下,大雪",
        audioToSpeak = "谁也没料到今天会下大雪。"
    ),
    Exercise(
        id = "u232_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这碗面的料给得非常足",
        targetPinyin = "Zhèwǎn miàn de liào gěide fēicháng zú",
        targetTranslation = "Isian bahan semangkuk mi ini diberikan sangat melimpah.",
        sentenceWithBlank = "____ 面 的 料 给得 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这碗:Zhèwǎn", "足:zú", "给得:gěide", "的:de"),
        correctAnswer = "这碗,足",
        audioToSpeak = "这碗面的料给得非常足。"
    ),
    Exercise(
        id = "u232_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "谁也没料到今天会下大雪",
        targetPinyin = "Shéi yě méi liàodào jīntiān huì xià dàxuě",
        targetTranslation = "Tidak ada yang memperkirakan hari ini akan turun salju lebat.",
        sentenceWithBlank = "____ 也 没 料到 今天 会 下 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("谁:Shéi", "大雪:dàxuě", "今天:jīntiān", "料到:liàodào"),
        correctAnswer = "谁,大雪",
        audioToSpeak = "谁也没料到今天会下大雪。"
    ),
    Exercise(
        id = "u232_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "料",
        targetPinyin = "liào",
        targetTranslation = "bahan",
        correctAnswer = "bahan",
        audioToSpeak = "料",
        pictureOptions = listOf(
            PictureOption("u232_s7_p1_p1_1", "bahan", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s7_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u232_s7_p1_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u232_s7_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u232_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "料到",
        targetPinyin = "liàodào",
        targetTranslation = "memperkirakan",
        correctAnswer = "memperkirakan",
        audioToSpeak = "料到",
        pictureOptions = listOf(
            PictureOption("u232_s7_p1_p2_1", "memperkirakan", "", R.drawable.art_trans_go, true),
            PictureOption("u232_s7_p1_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u232_s7_p1_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u232_s7_p1_p2_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u232_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "材质",
        targetPinyin = "cáizhì",
        targetTranslation = "bahan dan tekstur",
        correctAnswer = "bahan dan tekstur",
        audioToSpeak = "材质",
        pictureOptions = listOf(
            PictureOption("u232_s7_p1_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u232_s7_p1_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u232_s7_p1_q3_pc1_opt2", "bahan dan tekstur", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s7_p1_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u232_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原材料",
        targetPinyin = "yuáncáiliào",
        targetTranslation = "bahan mentah",
        correctAnswer = "bahan mentah",
        audioToSpeak = "原材料",
        pictureOptions = listOf(
            PictureOption("u232_s7_p1_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u232_s7_p1_q3_pc2_opt1", "bahan mentah", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s7_p1_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u232_s7_p1_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u232_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u232_s7_p1_q3_1", "料", "liào", "bahan"),
            MatchPairItem("u232_s7_p1_q3_2", "料到", "liàodào", "memperkirakan"),
            MatchPairItem("u232_s7_p1_q3_3", "材质", "cáizhì", "bahan dan tekstur"),
            MatchPairItem("u232_s7_p1_q3_4", "原材料", "yuáncáiliào", "bahan mentah")
        )
    ),
    Exercise(
        id = "u232_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahan",
        sentenceWithBlank = "料 (________)",
        targetHanzi = "料",
        targetPinyin = "liào",
        correctAnswer = "liao",
        keyboardKeys = listOf("l", "i", "a", "o", "e", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "料"
    ),
    Exercise(
        id = "u232_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperkirakan",
        sentenceWithBlank = "料到 (________)",
        targetHanzi = "料到",
        targetPinyin = "liàodào",
        correctAnswer = "liaodao",
        keyboardKeys = listOf("l", "i", "a", "o", "d", "e", "u", "b", "g", "h", "j", "m"),
        audioToSpeak = "料到"
    ),
    Exercise(
        id = "u232_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这碗 面 的 料 给得 非常 足",
        targetPinyin = "Zhèwǎn miàn de liào gěide fēicháng zú",
        targetTranslation = "Isian bahan semangkuk mi ini diberikan sangat melimpah.",
        options = listOf(
            "Isian bahan semangkuk mi ini diberikan sangat melimpah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Isian bahan semangkuk mi ini diberikan sangat melimpah.",
        audioToSpeak = "这碗面的料给得非常足。"
    ),
    Exercise(
        id = "u232_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谁 也 没 料到 今天 会 下 大雪",
        targetPinyin = "Shéi yě méi liàodào jīntiān huì xià dàxuě",
        targetTranslation = "Tidak ada yang memperkirakan hari ini akan turun salju lebat.",
        options = listOf(
            "Tidak ada yang memperkirakan hari ini akan turun salju lebat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tidak ada yang memperkirakan hari ini akan turun salju lebat.",
        audioToSpeak = "谁也没料到今天会下大雪。"
    ),
    Exercise(
        id = "u232_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这碗 面 的 料 给得 非常 足",
        targetPinyin = "Zhèwǎn miàn de liào gěide fēicháng zú",
        targetTranslation = "Isian bahan semangkuk mi ini diberikan sangat melimpah.",
        sentenceWithBlank = "Isian ________ semangkuk mi ini diberikan sangat melimpah.",
        options = listOf("bahan", "bahan dan tekstur", "bahan baku", "bahan mentah"),
        correctAnswer = "bahan",
        audioToSpeak = "这碗面的料给得非常足。"
    ),
    Exercise(
        id = "u232_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Isian bahan semangkuk mi ini diberikan sangat melimpah.",
        targetHanzi = "这碗 面 的 料 给得 非常 足",
        targetPinyin = "Zhèwǎn miàn de liào gěide fēicháng zú",
        wordChips = listOf("给得:gěide", "的:de", "料:liào", "这碗:Zhèwǎn", "非常:fēicháng", "面:miàn", "足:zú"),
        correctAnswer = "这碗,面,的,料,给得,非常,足",
        illustrationRes = 0,
        audioToSpeak = "这碗面的料给得非常足。"
    ),
    Exercise(
        id = "u232_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tidak ada yang memperkirakan hari ini akan turun salju lebat.",
        targetHanzi = "谁 也 没 料到 今天 会 下 大雪",
        targetPinyin = "Shéi yě méi liàodào jīntiān huì xià dàxuě",
        wordChips = listOf("今天:jīntiān", "料到:liàodào", "下:xià", "也:yě", "谁:Shéi", "会:huì", "大雪:dàxuě", "没:méi"),
        correctAnswer = "谁,也,没,料到,今天,会,下,大雪",
        audioToSpeak = "谁也没料到今天会下大雪。"
    )
)

val bab232Stage7Part2Exercises = listOf(
    Exercise(
        id = "u232_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "料",
        targetPinyin = "liào",
        targetTranslation = "bahan",
        correctAnswer = "bahan",
        audioToSpeak = "料",
        pictureOptions = listOf(
            PictureOption("u232_s7_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u232_s7_p2_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u232_s7_p2_p1_1", "bahan", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s7_p2_p1_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u232_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "料到",
        targetPinyin = "liàodào",
        targetTranslation = "memperkirakan",
        correctAnswer = "memperkirakan",
        audioToSpeak = "料到",
        pictureOptions = listOf(
            PictureOption("u232_s7_p2_p2_1", "memperkirakan", "", R.drawable.art_trans_go, true),
            PictureOption("u232_s7_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u232_s7_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u232_s7_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u232_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "材质",
        targetPinyin = "cáizhì",
        targetTranslation = "bahan dan tekstur",
        correctAnswer = "bahan dan tekstur",
        audioToSpeak = "材质",
        pictureOptions = listOf(
            PictureOption("u232_s7_p2_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u232_s7_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u232_s7_p2_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u232_s7_p2_q3_pc1_opt4", "bahan dan tekstur", "", R.drawable.art_work_materials, true)
        )
    ),
    Exercise(
        id = "u232_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原材料",
        targetPinyin = "yuáncáiliào",
        targetTranslation = "bahan mentah",
        correctAnswer = "bahan mentah",
        audioToSpeak = "原材料",
        pictureOptions = listOf(
            PictureOption("u232_s7_p2_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u232_s7_p2_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u232_s7_p2_q3_pc2_opt4", "bahan mentah", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s7_p2_q3_pc2_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u232_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u232_s7_p2_q3_1", "料", "liào", "bahan"),
            MatchPairItem("u232_s7_p2_q3_2", "料到", "liàodào", "memperkirakan"),
            MatchPairItem("u232_s7_p2_q3_3", "材质", "cáizhì", "bahan dan tekstur"),
            MatchPairItem("u232_s7_p2_q3_4", "原材料", "yuáncáiliào", "bahan mentah")
        )
    ),
    Exercise(
        id = "u232_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bahan",
        sentenceWithBlank = "料 (________)",
        targetHanzi = "料",
        targetPinyin = "liào",
        correctAnswer = "liao",
        keyboardKeys = listOf("l", "i", "a", "o", "e", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "料"
    ),
    Exercise(
        id = "u232_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memperkirakan",
        sentenceWithBlank = "料到 (________)",
        targetHanzi = "料到",
        targetPinyin = "liàodào",
        correctAnswer = "liaodao",
        keyboardKeys = listOf("l", "i", "a", "o", "d", "e", "u", "b", "g", "h", "j", "m"),
        audioToSpeak = "料到"
    ),
    Exercise(
        id = "u232_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "厨师 提前 准备 好 了 各种 调料",
        targetPinyin = "Chúshī tíqián zhǔnbèi hǎo le gèzhǒng tiáoliào",
        targetTranslation = "Koki menyiapkan berbagai bahan bumbu lebih awal.",
        options = listOf(
            "Koki menyiapkan berbagai bahan bumbu lebih awal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Koki menyiapkan berbagai bahan bumbu lebih awal.",
        audioToSpeak = "厨师提前准备好了各种调料。"
    ),
    Exercise(
        id = "u232_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 早就 料到 你 会 同意 这个 计划",
        targetPinyin = "Wǒ zǎojiù liàodào nǐ huì tóngyì zhège jìhuà",
        targetTranslation = "Saya sudah memperkirakan sejak awal bahwa kamu akan menyetujui rencana ini.",
        options = listOf(
            "Saya sudah memperkirakan sejak awal bahwa kamu akan menyetujui rencana ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sudah memperkirakan sejak awal bahwa kamu akan menyetujui rencana ini.",
        audioToSpeak = "我早就料到你会同意这个计划。"
    ),
    Exercise(
        id = "u232_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "厨师 提前 准备 好 了 各种 调料",
        targetPinyin = "Chúshī tíqián zhǔnbèi hǎo le gèzhǒng tiáoliào",
        targetTranslation = "Koki menyiapkan berbagai bahan bumbu lebih awal.",
        sentenceWithBlank = "Koki menyiapkan berbagai ________ bumbu lebih awal.",
        options = listOf("bahan", "bahan mentah", "bahan dan tekstur", "bahan baku"),
        correctAnswer = "bahan",
        audioToSpeak = "厨师提前准备好了各种调料。"
    ),
    Exercise(
        id = "u232_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Koki menyiapkan berbagai bahan bumbu lebih awal.",
        targetHanzi = "厨师 提前 准备 好 了 各种 调料",
        targetPinyin = "Chúshī tíqián zhǔnbèi hǎo le gèzhǒng tiáoliào",
        wordChips = listOf("提前:tíqián", "调料:tiáoliào", "各种:gèzhǒng", "了:le", "准备:zhǔnbèi", "厨师:Chúshī", "好:hǎo"),
        correctAnswer = "厨师,提前,准备,好,了,各种,调料",
        illustrationRes = 0,
        audioToSpeak = "厨师提前准备好了各种调料。"
    ),
    Exercise(
        id = "u232_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya sudah memperkirakan sejak awal bahwa kamu akan menyetujui rencana ini.",
        targetHanzi = "我 早就 料到 你 会 同意 这个 计划",
        targetPinyin = "Wǒ zǎojiù liàodào nǐ huì tóngyì zhège jìhuà",
        wordChips = listOf("这个:zhège", "你:nǐ", "会:huì", "我:Wǒ", "计划:jìhuà", "料到:liàodào", "早就:zǎojiù", "同意:tóngyì"),
        correctAnswer = "我,早就,料到,你,会,同意,这个,计划",
        audioToSpeak = "我早就料到你会同意这个计划。"
    )
)
