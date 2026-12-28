package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 232 - Stage 7: Bahan & Perkiraan
 * Kosakata: 料 (liào), 料到 (liàodào)
 */

val bab232Stage7Part1Exercises = listOf(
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
            PictureOption("u232_s7_p1_p1_1", "bahan", "", R.drawable.art_edu_study, true),
            PictureOption("u232_s7_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u232_s7_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u232_s7_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u232_s7_p1_p2_1", "memperkirakan", "", R.drawable.art_tour_travel, true),
            PictureOption("u232_s7_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u232_s7_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u232_s7_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Isian bahan semangkuk mi ini diberikan sangat melimpah. (arti 料 = ________)",
        options = listOf("bahan", "bahan dan tekstur", "bahan mentah", "bahan baku"),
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
        wordChips = listOf("这碗:Zhèwǎn", "面:miàn", "的:de", "料:liào", "给得:gěide", "非常:fēicháng", "足:zú"),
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
        wordChips = listOf("谁:Shéi", "也:yě", "没:méi", "料到:liàodào", "今天:jīntiān", "会:huì", "下:xià", "大雪:dàxuě"),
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
            PictureOption("u232_s7_p2_p1_1", "bahan", "", R.drawable.art_two_friends, true),
            PictureOption("u232_s7_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u232_s7_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u232_s7_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u232_s7_p2_p2_1", "memperkirakan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u232_s7_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u232_s7_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u232_s7_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Koki menyiapkan berbagai bahan bumbu lebih awal. (arti 料 = ________)",
        options = listOf("bahan", "bahan dan tekstur", "bahan mentah", "bahan baku"),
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
        wordChips = listOf("厨师:Chúshī", "提前:tíqián", "准备:zhǔnbèi", "好:hǎo", "了:le", "各种:gèzhǒng", "调料:tiáoliào"),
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
        wordChips = listOf("我:Wǒ", "早就:zǎojiù", "料到:liàodào", "你:nǐ", "会:huì", "同意:tóngyì", "这个:zhège", "计划:jìhuà"),
        correctAnswer = "我,早就,料到,你,会,同意,这个,计划",
        audioToSpeak = "我早就料到你会同意这个计划。"
    )
)
