package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab194Stage3Part1Exercises = listOf(
    Exercise(
        id = "u194_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我委托朋友帮我照看几天猫",
        targetPinyin = "Wǒ wěituō péngyou bāng wǒ zhàokàn jǐtiān māo",
        targetTranslation = "Saya menitipkan kucing pada teman beberapa hari.",
        dialogueSpeakerText = "坐飞机不允许携带危险品",
        dialogueSpeakerPinyin = "Zuò fēijī bù yǔnxǔ xiédài wēixiǎnpǐn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:wǒ", "几天:jǐtiān", "猫:māo", "帮:bāng", "委托:wěituō", "我:Wǒ", "朋友:péngyou", "照看:zhàokàn"),
        correctAnswer = "我,委托,朋友,帮,我,照看,几天,猫",
        audioToSpeak = "我委托朋友帮我照看几天猫"
    ),
    Exercise(
        id = "u194_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "坐飞机不允许携带危险品",
        targetPinyin = "Zuò fēijī bù yǔnxǔ xiédài wēixiǎnpǐn",
        targetTranslation = "Naik pesawat tidak diizinkan membawa barang berbahaya.",
        dialogueSpeakerText = "我委托朋友帮我照看几天猫",
        dialogueSpeakerPinyin = "Wǒ wěituō péngyou bāng wǒ zhàokàn jǐtiān māo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("危险品:wēixiǎnpǐn", "坐:Zuò", "飞机:fēijī", "不:bù", "携带:xiédài", "允许:yǔnxǔ"),
        correctAnswer = "坐,飞机,不,允许,携带,危险品",
        audioToSpeak = "坐飞机不允许携带危险品"
    ),
    Exercise(
        id = "u194_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我委托朋友帮我照看几天猫",
        targetPinyin = "Wǒ wěituō péngyou bāng wǒ zhàokàn jǐtiān māo",
        targetTranslation = "Saya menitipkan kucing pada teman beberapa hari.",
        sentenceWithBlank = "____ 委托 朋友 帮 我 照看 几天 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:wǒ", "猫:māo", "几天:jǐtiān", "帮:bāng"),
        correctAnswer = "我,猫",
        audioToSpeak = "我委托朋友帮我照看几天猫"
    ),
    Exercise(
        id = "u194_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "坐飞机不允许携带危险品",
        targetPinyin = "Zuò fēijī bù yǔnxǔ xiédài wēixiǎnpǐn",
        targetTranslation = "Naik pesawat tidak diizinkan membawa barang berbahaya.",
        sentenceWithBlank = "____ 飞机 不 允许 携带 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("坐:Zuò", "危险品:wēixiǎnpǐn", "飞机:fēijī", "不:bù"),
        correctAnswer = "坐,危险品",
        audioToSpeak = "坐飞机不允许携带危险品"
    ),
    Exercise(
        id = "u194_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "委托",
        targetPinyin = "wěituō",
        targetTranslation = "mempercayakan / menitipkan",
        correctAnswer = "mempercayakan / menitipkan",
        audioToSpeak = "委托",
        pictureOptions = listOf(
            PictureOption("u194_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u194_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u194_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u194_s3_p1_opt1_1", "mempercayakan / menitipkan", "", R.drawable.art_etq_gift, true)
        )
    ),

    Exercise(
        id = "u194_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "携带",
        targetPinyin = "xiédài",
        targetTranslation = "membawa serta",
        correctAnswer = "membawa serta",
        audioToSpeak = "携带",
        pictureOptions = listOf(
            PictureOption("u194_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u194_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u194_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u194_s3_p1_opt2_1", "membawa serta", "", R.drawable.art_cloth_bag, true)
        )
    ),

    Exercise(
        id = "u194_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "确立",
        targetPinyin = "quèlì",
        targetTranslation = "menetapkan / mengukuhkan",
        correctAnswer = "menetapkan / mengukuhkan",
        audioToSpeak = "确立",
        pictureOptions = listOf(
            PictureOption("u194_s3_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u194_s3_p1_q3_pc1_opt3", "menetapkan / mengukuhkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u194_s3_p1_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u194_s3_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u194_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u194_s3_p1_m3_1", "委托", "wěituō", "mempercayakan / menitipkan"),
            MatchPairItem("u194_s3_p1_m3_2", "携带", "xiédài", "membawa serta"),
            MatchPairItem("u194_s3_p1_m3_3", "确立", "quèlì", "menetapkan / mengukuhkan")
        )
    ),

    Exercise(
        id = "u194_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mempercayakan / menitipkan",
        sentenceWithBlank = "委托 (________)",
        targetHanzi = "委托",
        targetPinyin = "wěituō",
        correctAnswer = "weituo",
        keyboardKeys = listOf("w", "e", "i", "t", "u", "o", "a", "n", "g", "h", "s", "l"),
        audioToSpeak = "委托"
    ),

    Exercise(
        id = "u194_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membawa serta",
        sentenceWithBlank = "携带 (________)",
        targetHanzi = "携带",
        targetPinyin = "xiédài",
        correctAnswer = "xiedai",
        keyboardKeys = listOf("x", "i", "e", "d", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "携带"
    ),

    Exercise(
        id = "u194_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 委托 朋友 帮 我 照看 几天 猫",
        targetPinyin = "Wǒ wěituō péngyou bāng wǒ zhàokàn jǐtiān māo",
        targetTranslation = "Saya menitipkan kucing pada teman beberapa hari.",
        correctAnswer = "Saya menitipkan kucing pada teman beberapa hari.",
        audioToSpeak = "我委托朋友帮我照看几天猫",
        options = listOf(
            "Saya menitipkan kucing pada teman beberapa hari.",
            "Bepergian bersama rekan membuat kebahagiaan berlipat ganda.",
            "Naik pesawat tidak diizinkan membawa barang berbahaya.",
            "Mereka sudah menetapkan hubungan kerja sama jangka panjang."
        )
    ),

    Exercise(
        id = "u194_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "坐 飞机 不 允许 携带 危险品",
        targetPinyin = "Zuò fēijī bù yǔnxǔ xiédài wēixiǎnpǐn",
        targetTranslation = "Naik pesawat tidak diizinkan membawa barang berbahaya.",
        correctAnswer = "Naik pesawat tidak diizinkan membawa barang berbahaya.",
        illustrationRes = 0,
        audioToSpeak = "坐飞机不允许携带危险品",
        options = listOf(
            "Naik pesawat tidak diizinkan membawa barang berbahaya.",
            "Menerima telepon asing harus waspada penipu.",
            "Antarteman tidak seharusnya saling menipu.",
            "Sepuluh tahun berlalu pemandangan di sini tetap indah."
        )
    ),

    Exercise(
        id = "u194_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menitipkan kucing pada teman beberapa hari.",
        targetHanzi = "我 委托 朋友 帮 我 照看 几天 猫",
        targetPinyin = "Wǒ wěituō péngyou bāng wǒ zhàokàn jǐtiān māo",
        wordChips = listOf("我:wǒ", "几天:jǐtiān", "猫:māo", "帮:bāng", "委托:wěituō", "我:Wǒ", "朋友:péngyou", "照看:zhàokàn"),
        correctAnswer = "我,委托,朋友,帮,我,照看,几天,猫",
        illustrationRes = 0,
        audioToSpeak = "我委托朋友帮我照看几天猫"
    ),

    Exercise(
        id = "u194_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Naik pesawat tidak diizinkan membawa barang berbahaya.",
        targetHanzi = "坐 飞机 不 允许 携带 危险品",
        targetPinyin = "Zuò fēijī bù yǔnxǔ xiédài wēixiǎnpǐn",
        wordChips = listOf("危险品:wēixiǎnpǐn", "坐:Zuò", "飞机:fēijī", "不:bù", "携带:xiédài", "允许:yǔnxǔ"),
        correctAnswer = "坐,飞机,不,允许,携带,危险品",
        audioToSpeak = "坐飞机不允许携带危险品"
    )
)

val bab194Stage3Part2Exercises = listOf(
    Exercise(
        id = "u194_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "携带",
        targetPinyin = "xiédài",
        targetTranslation = "membawa serta",
        correctAnswer = "membawa serta",
        audioToSpeak = "携带",
        pictureOptions = listOf(
            PictureOption("u194_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u194_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u194_s3_p2_opt1_1", "membawa serta", "", R.drawable.art_cloth_bag, true),
            PictureOption("u194_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u194_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "确立",
        targetPinyin = "quèlì",
        targetTranslation = "menetapkan / mengukuhkan",
        correctAnswer = "menetapkan / mengukuhkan",
        audioToSpeak = "确立",
        pictureOptions = listOf(
            PictureOption("u194_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u194_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u194_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u194_s3_p2_opt2_1", "menetapkan / mengukuhkan", "", R.drawable.art_work_clipboard, true)
        )
    ),

    Exercise(
        id = "u194_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "委托",
        targetPinyin = "wěituō",
        targetTranslation = "mempercayakan / menitipkan",
        correctAnswer = "mempercayakan / menitipkan",
        audioToSpeak = "委托",
        pictureOptions = listOf(
            PictureOption("u194_s3_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u194_s3_p2_q3_pc1_opt4", "mempercayakan / menitipkan", "", R.drawable.art_etq_gift, true),
            PictureOption("u194_s3_p2_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u194_s3_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u194_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u194_s3_p2_m3_1", "委托", "wěituō", "mempercayakan / menitipkan"),
            MatchPairItem("u194_s3_p2_m3_2", "携带", "xiédài", "membawa serta"),
            MatchPairItem("u194_s3_p2_m3_3", "确立", "quèlì", "menetapkan / mengukuhkan")
        )
    ),

    Exercise(
        id = "u194_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membawa serta",
        sentenceWithBlank = "携带 (________)",
        targetHanzi = "携带",
        targetPinyin = "xiédài",
        correctAnswer = "xiedai",
        keyboardKeys = listOf("x", "i", "e", "d", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "携带"
    ),

    Exercise(
        id = "u194_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menetapkan / mengukuhkan",
        sentenceWithBlank = "确立 (________)",
        targetHanzi = "确立",
        targetPinyin = "quèlì",
        correctAnswer = "queli",
        keyboardKeys = listOf("q", "u", "e", "l", "i", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "确立"
    ),

    Exercise(
        id = "u194_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他们 已经 确立 了 长期 合作 关系",
        targetPinyin = "Tāmen yǐjīng quèlì le chángqī hézuò guānxi",
        targetTranslation = "Mereka sudah menetapkan hubungan kerja sama jangka panjang.",
        correctAnswer = "Mereka sudah menetapkan hubungan kerja sama jangka panjang.",
        audioToSpeak = "他们已经确立了长期合作关系",
        options = listOf(
            "Mereka sudah menetapkan hubungan kerja sama jangka panjang.",
            "Saya menitipkan kucing pada teman beberapa hari.",
            "Naik pesawat tidak diizinkan membawa barang berbahaya.",
            "Bepergian wisata ingat membawa kartu identitas."
        )
    ),

    Exercise(
        id = "u194_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "出门 旅游 记得 携带 身份证",
        targetPinyin = "Chūmén lǚyóu jìde xiédài shēnfènzhèng",
        targetTranslation = "Bepergian wisata ingat membawa kartu identitas.",
        correctAnswer = "Bepergian wisata ingat membawa kartu identitas.",
        illustrationRes = 0,
        audioToSpeak = "出门旅游记得携带身份证",
        options = listOf(
            "Bepergian wisata ingat membawa kartu identitas.",
            "Antarteman tidak seharusnya saling menipu.",
            "Sepuluh tahun berlalu pemandangan di sini tetap indah.",
            "Apa pun yang terjadi persahabatan kita tetap sama."
        )
    ),

    Exercise(
        id = "u194_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mereka sudah menetapkan hubungan kerja sama jangka panjang.",
        targetHanzi = "他们 已经 确立 了 长期 合作 关系",
        targetPinyin = "Tāmen yǐjīng quèlì le chángqī hézuò guānxi",
        wordChips = listOf("长期:chángqī", "他们:Tāmen", "关系:guānxi", "合作:hézuò", "已经:yǐjīng", "确立:quèlì", "了:le"),
        correctAnswer = "他们,已经,确立,了,长期,合作,关系",
        illustrationRes = 0,
        audioToSpeak = "他们已经确立了长期合作关系"
    ),

    Exercise(
        id = "u194_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bepergian wisata ingat membawa kartu identitas.",
        targetHanzi = "出门 旅游 记得 携带 身份证",
        targetPinyin = "Chūmén lǚyóu jìde xiédài shēnfènzhèng",
        wordChips = listOf("身份证:shēnfènzhèng", "出门:Chūmén", "记得:jìde", "旅游:lǚyóu", "携带:xiédài"),
        correctAnswer = "出门,旅游,记得,携带,身份证",
        audioToSpeak = "出门旅游记得携带身份证"
    )
)
