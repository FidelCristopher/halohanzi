package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab205Stage6Part1Exercises = listOf(
    Exercise(
        id = "u205_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天运动完之后我胃口特别好",
        targetPinyin = "Jīntiān yùndòng wán zhīhòu wǒ wèikǒu tèbié hǎo",
        targetTranslation = "Hari ini selesai olahraga selera makanku sangat bagus.",
        dialogueSpeakerText = "吃苹果前我习惯先削皮",
        dialogueSpeakerPinyin = "Chī píngguǒ qián wǒ xíguàn xiān xiāo pí",
        dialogueBlankIsFirst = true,
        wordChips = listOf("完:wán", "今天:Jīntiān", "胃口:wèikǒu", "特别:tèbié", "运动:yùndòng", "之后:zhīhòu", "我:wǒ", "好:hǎo"),
        correctAnswer = "今天,运动,完,之后,我,胃口,特别,好",
        audioToSpeak = "今天运动完之后我胃口特别好"
    ),
    Exercise(
        id = "u205_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "吃苹果前我习惯先削皮",
        targetPinyin = "Chī píngguǒ qián wǒ xíguàn xiān xiāo pí",
        targetTranslation = "Sebelum makan apel saya biasa mengupas kulitnya dulu.",
        dialogueSpeakerText = "今天运动完之后我胃口特别好",
        dialogueSpeakerPinyin = "Jīntiān yùndòng wán zhīhòu wǒ wèikǒu tèbié hǎo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("皮:pí", "苹果:píngguǒ", "我:wǒ", "吃:Chī", "削:xiāo", "习惯:xíguàn", "先:xiān", "前:qián"),
        correctAnswer = "吃,苹果,前,我,习惯,先,削,皮",
        audioToSpeak = "吃苹果前我习惯先削皮"
    ),
    Exercise(
        id = "u205_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天运动完之后我胃口特别好",
        targetPinyin = "Jīntiān yùndòng wán zhīhòu wǒ wèikǒu tèbié hǎo",
        targetTranslation = "Hari ini selesai olahraga selera makanku sangat bagus.",
        sentenceWithBlank = "____ 运动 完 之后 我 胃口 特别 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "好:hǎo", "完:wán", "胃口:wèikǒu"),
        correctAnswer = "今天,好",
        audioToSpeak = "今天运动完之后我胃口特别好"
    ),
    Exercise(
        id = "u205_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "吃苹果前我习惯先削皮",
        targetPinyin = "Chī píngguǒ qián wǒ xíguàn xiān xiāo pí",
        targetTranslation = "Sebelum makan apel saya biasa mengupas kulitnya dulu.",
        sentenceWithBlank = "____ 苹果 前 我 习惯 先 削 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("吃:Chī", "皮:pí", "苹果:píngguǒ", "我:wǒ"),
        correctAnswer = "吃,皮",
        audioToSpeak = "吃苹果前我习惯先削皮"
    ),
    Exercise(
        id = "u205_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胃口",
        targetPinyin = "wèikǒu",
        targetTranslation = "selera makan",
        correctAnswer = "selera makan",
        audioToSpeak = "胃口",
        pictureOptions = listOf(
            PictureOption("u205_s6_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u205_s6_p1_opt1_1", "selera makan", "", R.drawable.art_food_restaurant, true),
            PictureOption("u205_s6_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u205_s6_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u205_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "皮",
        targetPinyin = "pí",
        targetTranslation = "kulit (buah/hewan)",
        correctAnswer = "kulit (buah/hewan)",
        audioToSpeak = "皮",
        pictureOptions = listOf(
            PictureOption("u205_s6_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u205_s6_p1_opt2_1", "kulit (buah/hewan)", "", R.drawable.art_nature_bird, true),
            PictureOption("u205_s6_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u205_s6_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u205_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "噪声",
        targetPinyin = "zàoshēng",
        targetTranslation = "kebisingan / polusi suara",
        correctAnswer = "kebisingan / polusi suara",
        audioToSpeak = "噪声",
        pictureOptions = listOf(
            PictureOption("u205_s6_p1_q3_pc1_opt4", "kebisingan / polusi suara", "", R.drawable.art_body_ear, true),
            PictureOption("u205_s6_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u205_s6_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u205_s6_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u205_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u205_s6_p1_m3_1", "胃口", "wèikǒu", "selera makan"),
            MatchPairItem("u205_s6_p1_m3_2", "皮", "pí", "kulit (buah/hewan)"),
            MatchPairItem("u205_s6_p1_m3_3", "噪声", "zàoshēng", "kebisingan / polusi suara")
        )
    ),

    Exercise(
        id = "u205_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selera makan",
        sentenceWithBlank = "胃口 (________)",
        targetHanzi = "胃口",
        targetPinyin = "wèikǒu",
        correctAnswer = "weikou",
        keyboardKeys = listOf("w", "e", "i", "k", "o", "u", "a", "n", "g", "h", "s", "t"),
        audioToSpeak = "胃口"
    ),

    Exercise(
        id = "u205_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kulit (buah/hewan)",
        sentenceWithBlank = "皮 (________)",
        targetHanzi = "皮",
        targetPinyin = "pí",
        correctAnswer = "pi",
        keyboardKeys = listOf("p", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "皮"
    ),

    Exercise(
        id = "u205_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 运动 完 之后 我 胃口 特别 好",
        targetPinyin = "Jīntiān yùndòng wán zhīhòu wǒ wèikǒu tèbié hǎo",
        targetTranslation = "Hari ini selesai olahraga selera makanku sangat bagus.",
        correctAnswer = "Hari ini selesai olahraga selera makanku sangat bagus.",
        audioToSpeak = "今天运动完之后我胃口特别好",
        options = listOf(
            "Hari ini selesai olahraga selera makanku sangat bagus.",
            "Semakin besar kekuasaan semakin berat pula tanggung jawabnya.",
            "Kesepakatan penting tidak boleh hanya sebatas lisan.",
            "Terima kasih sudah berkenan hadir di acara kumpul hari ini."
        )
    ),

    Exercise(
        id = "u205_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "吃 苹果 前 我 习惯 先 削 皮",
        targetPinyin = "Chī píngguǒ qián wǒ xíguàn xiān xiāo pí",
        targetTranslation = "Sebelum makan apel saya biasa mengupas kulitnya dulu.",
        correctAnswer = "Sebelum makan apel saya biasa mengupas kulitnya dulu.",
        illustrationRes = 0,
        audioToSpeak = "吃苹果前我习惯先削皮",
        options = listOf(
            "Sebelum makan apel saya biasa mengupas kulitnya dulu.",
            "Hari ini selesai olahraga selera makanku sangat bagus.",
            "Setelah pasang jendela kedap suara hampir tidak ada kebisingan.",
            "Sup asam pedas ini sangat menggugah selera makan."
        )
    ),

    Exercise(
        id = "u205_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari ini selesai olahraga selera makanku sangat bagus.",
        targetHanzi = "今天 运动 完 之后 我 胃口 特别 好",
        targetPinyin = "Jīntiān yùndòng wán zhīhòu wǒ wèikǒu tèbié hǎo",
        wordChips = listOf("完:wán", "今天:Jīntiān", "胃口:wèikǒu", "特别:tèbié", "运动:yùndòng", "之后:zhīhòu", "我:wǒ", "好:hǎo"),
        correctAnswer = "今天,运动,完,之后,我,胃口,特别,好",
        illustrationRes = 0,
        audioToSpeak = "今天运动完之后我胃口特别好"
    ),

    Exercise(
        id = "u205_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum makan apel saya biasa mengupas kulitnya dulu.",
        targetHanzi = "吃 苹果 前 我 习惯 先 削 皮",
        targetPinyin = "Chī píngguǒ qián wǒ xíguàn xiān xiāo pí",
        wordChips = listOf("皮:pí", "苹果:píngguǒ", "我:wǒ", "吃:Chī", "削:xiāo", "习惯:xíguàn", "先:xiān", "前:qián"),
        correctAnswer = "吃,苹果,前,我,习惯,先,削,皮",
        audioToSpeak = "吃苹果前我习惯先削皮"
    )
)

val bab205Stage6Part2Exercises = listOf(
    Exercise(
        id = "u205_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "皮",
        targetPinyin = "pí",
        targetTranslation = "kulit (buah/hewan)",
        correctAnswer = "kulit (buah/hewan)",
        audioToSpeak = "皮",
        pictureOptions = listOf(
            PictureOption("u205_s6_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u205_s6_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u205_s6_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u205_s6_p2_opt1_1", "kulit (buah/hewan)", "", R.drawable.art_nature_bird, true)
        )
    ),

    Exercise(
        id = "u205_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "噪声",
        targetPinyin = "zàoshēng",
        targetTranslation = "kebisingan / polusi suara",
        correctAnswer = "kebisingan / polusi suara",
        audioToSpeak = "噪声",
        pictureOptions = listOf(
            PictureOption("u205_s6_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u205_s6_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u205_s6_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u205_s6_p2_opt2_1", "kebisingan / polusi suara", "", R.drawable.art_body_ear, true)
        )
    ),

    Exercise(
        id = "u205_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "胃口",
        targetPinyin = "wèikǒu",
        targetTranslation = "selera makan",
        correctAnswer = "selera makan",
        audioToSpeak = "胃口",
        pictureOptions = listOf(
            PictureOption("u205_s6_p2_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u205_s6_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u205_s6_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u205_s6_p2_q3_pc1_opt1", "selera makan", "", R.drawable.art_food_restaurant, true)
        )
    ),
    Exercise(
        id = "u205_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u205_s6_p2_m3_1", "胃口", "wèikǒu", "selera makan"),
            MatchPairItem("u205_s6_p2_m3_2", "皮", "pí", "kulit (buah/hewan)"),
            MatchPairItem("u205_s6_p2_m3_3", "噪声", "zàoshēng", "kebisingan / polusi suara")
        )
    ),

    Exercise(
        id = "u205_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kulit (buah/hewan)",
        sentenceWithBlank = "皮 (________)",
        targetHanzi = "皮",
        targetPinyin = "pí",
        correctAnswer = "pi",
        keyboardKeys = listOf("p", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "皮"
    ),

    Exercise(
        id = "u205_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebisingan / polusi suara",
        sentenceWithBlank = "噪声 (________)",
        targetHanzi = "噪声",
        targetPinyin = "zàoshēng",
        correctAnswer = "zaosheng",
        keyboardKeys = listOf("z", "a", "o", "s", "h", "e", "n", "g", "i", "u", "t", "l"),
        audioToSpeak = "噪声"
    ),

    Exercise(
        id = "u205_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "装 上 隔音 窗户 后 屋里 几乎 没有 噪声",
        targetPinyin = "Zhuāng shàng géyīn chuānghu hòu wūlǐ jīhū méiyǒu zàoshēng",
        targetTranslation = "Setelah pasang jendela kedap suara hampir tidak ada kebisingan.",
        correctAnswer = "Setelah pasang jendela kedap suara hampir tidak ada kebisingan.",
        audioToSpeak = "装上隔音窗户后屋里几乎没有噪声",
        options = listOf(
            "Setelah pasang jendela kedap suara hampir tidak ada kebisingan.",
            "Kesepakatan penting tidak boleh hanya sebatas lisan.",
            "Terima kasih sudah berkenan hadir di acara kumpul hari ini.",
            "Kami sudah memesan lapangan untuk pertandingan bulu tangkis."
        )
    ),

    Exercise(
        id = "u205_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这道 酸辣 汤 非常 开胃 让人 胃口 大开",
        targetPinyin = "Zhèdào suānlà tāng fēicháng kāiwèi ràngrén wèikǒu dàkāi",
        targetTranslation = "Sup asam pedas ini sangat menggugah selera makan.",
        correctAnswer = "Sup asam pedas ini sangat menggugah selera makan.",
        illustrationRes = 0,
        audioToSpeak = "这道酸辣汤非常开胃让人胃口大开",
        options = listOf(
            "Sup asam pedas ini sangat menggugah selera makan.",
            "Sebelum makan apel saya biasa mengupas kulitnya dulu.",
            "Setelah pasang jendela kedap suara hampir tidak ada kebisingan.",
            "Kakek malam hari paling suka mendengar komedi dialog tradisional."
        )
    ),

    Exercise(
        id = "u205_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah pasang jendela kedap suara hampir tidak ada kebisingan.",
        targetHanzi = "装 上 隔音 窗户 后 屋里 几乎 没有 噪声",
        targetPinyin = "Zhuāng shàng géyīn chuānghu hòu wūlǐ jīhū méiyǒu zàoshēng",
        wordChips = listOf("上:shàng", "隔音:géyīn", "后:hòu", "屋里:wūlǐ", "几乎:jīhū", "没有:méiyǒu", "装:Zhuāng", "噪声:zàoshēng", "窗户:chuānghu"),
        correctAnswer = "装,上,隔音,窗户,后,屋里,几乎,没有,噪声",
        illustrationRes = 0,
        audioToSpeak = "装上隔音窗户后屋里几乎没有噪声"
    ),

    Exercise(
        id = "u205_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sup asam pedas ini sangat menggugah selera makan.",
        targetHanzi = "这道 酸辣 汤 非常 开胃 让人 胃口 大开",
        targetPinyin = "Zhèdào suānlà tāng fēicháng kāiwèi ràngrén wèikǒu dàkāi",
        wordChips = listOf("胃口:wèikǒu", "汤:tāng", "酸辣:suānlà", "大开:dàkāi", "开胃:kāiwèi", "这道:Zhèdào", "非常:fēicháng", "让人:ràngrén"),
        correctAnswer = "这道,酸辣,汤,非常,开胃,让人,胃口,大开",
        audioToSpeak = "这道酸辣汤非常开胃让人胃口大开"
    )
)
