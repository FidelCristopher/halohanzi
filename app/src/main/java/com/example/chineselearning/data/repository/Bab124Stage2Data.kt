package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab124Stage2Part1Exercises = listOf(
    Exercise(
        id = "u124_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "恭喜你找到新工作！",
        targetPinyin = "Gōngxǐ nǐ zhǎodào xīn gōngzuò!",
        targetTranslation = "Selamat kamu mendapat pekerjaan baru!",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("工作！:gōngzuò!", "你:nǐ", "新:xīn", "恭喜:Gōngxǐ", "找到:zhǎodào"),
        correctAnswer = "恭喜,你,找到,新,工作！",
        audioToSpeak = "恭喜你找到新工作！"
    ),
    Exercise(
        id = "u124_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们互相挥手告别。",
        targetPinyin = "Wǒmen hùxiāng huīshǒu gàobié.",
        targetTranslation = "Kami saling melambaikan tangan berpamitan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("互相:hùxiāng", "告别。:gàobié.", "我们:Wǒmen", "挥手:huīshǒu"),
        correctAnswer = "我们,互相,挥手,告别。",
        audioToSpeak = "我们互相挥手告别。"
    ),
    Exercise(
        id = "u124_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "恭喜你找到新工作！",
        targetPinyin = "Gōngxǐ nǐ zhǎodào xīn gōngzuò!",
        targetTranslation = "Selamat kamu mendapat pekerjaan baru!",
        sentenceWithBlank = "____ 你 找到 新 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("恭喜:Gōngxǐ", "工作！:gōngzuò!", "你:nǐ", "新:xīn"),
        correctAnswer = "恭喜,工作！",
        audioToSpeak = "恭喜你找到新工作！"
    ),
    Exercise(
        id = "u124_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们互相挥手告别。",
        targetPinyin = "Wǒmen hùxiāng huīshǒu gàobié.",
        targetTranslation = "Kami saling melambaikan tangan berpamitan.",
        sentenceWithBlank = "____ 互相 挥手 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "告别。:gàobié.", "互相:hùxiāng", "挥手:huīshǒu"),
        correctAnswer = "我们,告别。",
        audioToSpeak = "我们互相挥手告别。"
    ),
    Exercise(
        id = "u124_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恭喜",
        targetPinyin = "gōngxǐ",
        targetTranslation = "Mengucapkan selamat",
        correctAnswer = "Mengucapkan selamat",
        audioToSpeak = "恭喜",
        pictureOptions = listOf(
            PictureOption("u124_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u124_s2_p1_opt1_1", "Mengucapkan selamat", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u124_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u124_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u124_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "告别",
        targetPinyin = "gàobié",
        targetTranslation = "Berpamitan",
        correctAnswer = "Berpamitan",
        audioToSpeak = "告别",
        pictureOptions = listOf(
            PictureOption("u124_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u124_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u124_s2_p1_opt2_1", "Berpamitan", "", R.drawable.art_food_noodles, true),
            PictureOption("u124_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u124_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s2_p1_m3_1", "恭喜", "gōngxǐ", "Mengucapkan selamat"),
            MatchPairItem("u124_s2_p1_m3_2", "告别", "gàobié", "Berpamitan")
        )
    ),

    Exercise(
        id = "u124_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengucapkan selamat",
        sentenceWithBlank = "恭喜 (________)",
        targetHanzi = "恭喜",
        targetPinyin = "gōngxǐ",
        correctAnswer = "gongxi",
        keyboardKeys = listOf("g", "o", "n", "x", "i", "a", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "恭喜"
    ),

    Exercise(
        id = "u124_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berpamitan",
        sentenceWithBlank = "告别 (________)",
        targetHanzi = "告别",
        targetPinyin = "gàobié",
        correctAnswer = "gaobie",
        keyboardKeys = listOf("g", "a", "o", "b", "i", "e", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "告别"
    ),

    Exercise(
        id = "u124_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "恭喜 你 找到 新 工作！",
        targetPinyin = "Gōngxǐ nǐ zhǎodào xīn gōngzuò!",
        targetTranslation = "Selamat kamu mendapat pekerjaan baru!",
        correctAnswer = "Selamat kamu mendapat pekerjaan baru!",
        audioToSpeak = "恭喜你找到新工作！",
        options = listOf(
            "Selamat kamu mendapat pekerjaan baru!",
            "Sebelum meninggalkan sekolah saya berpamitan kepada guru.",
            "Semua datang mengucapkan selamat kepadanya karena lulus masuk universitas.",
            "Buku ini saya hadiahkan untukmu."
        )
    ),

    Exercise(
        id = "u124_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 互相 挥手 告别。",
        targetPinyin = "Wǒmen hùxiāng huīshǒu gàobié.",
        targetTranslation = "Kami saling melambaikan tangan berpamitan.",
        correctAnswer = "Kami saling melambaikan tangan berpamitan.",
        illustrationRes = 0,
        audioToSpeak = "我们互相挥手告别。",
        options = listOf(
            "Kami saling melambaikan tangan berpamitan.",
            "Toko memberikan hadiah yang cantik.",
            "Teman menghadiahkan sebuah lukisan kepada saya.",
            "Hari ini beli kopi gratis hadiah kue kecil."
        )
    ),

    Exercise(
        id = "u124_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selamat kamu mendapat pekerjaan baru!",
        targetHanzi = "恭喜 你 找到 新 工作！",
        targetPinyin = "Gōngxǐ nǐ zhǎodào xīn gōngzuò!",
        wordChips = listOf("工作！:gōngzuò!", "你:nǐ", "新:xīn", "恭喜:Gōngxǐ", "找到:zhǎodào"),
        correctAnswer = "恭喜,你,找到,新,工作！",
        illustrationRes = 0,
        audioToSpeak = "恭喜你找到新工作！"
    ),

    Exercise(
        id = "u124_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami saling melambaikan tangan berpamitan.",
        targetHanzi = "我们 互相 挥手 告别。",
        targetPinyin = "Wǒmen hùxiāng huīshǒu gàobié.",
        wordChips = listOf("互相:hùxiāng", "告别。:gàobié.", "我们:Wǒmen", "挥手:huīshǒu"),
        correctAnswer = "我们,互相,挥手,告别。",
        audioToSpeak = "我们互相挥手告别。"
    )
)

val bab124Stage2Part2Exercises = listOf(
    Exercise(
        id = "u124_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "告别",
        targetPinyin = "gàobié",
        targetTranslation = "Berpamitan",
        correctAnswer = "Berpamitan",
        audioToSpeak = "告别",
        pictureOptions = listOf(
            PictureOption("u124_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u124_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u124_s2_p2_opt1_1", "Berpamitan", "", R.drawable.art_food_noodles, true),
            PictureOption("u124_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u124_s2_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "恭喜",
        targetPinyin = "gōngxǐ",
        targetTranslation = "Mengucapkan selamat",
        correctAnswer = "Mengucapkan selamat",
        audioToSpeak = "恭喜",
        pictureOptions = listOf(
            PictureOption("u124_s2_p2_q2_pc1_opt1", "Mengucapkan selamat", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u124_s2_p2_q2_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u124_s2_p2_q2_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u124_s2_p2_q2_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u124_s2_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u124_s2_p2_m2_1", "恭喜", "gōngxǐ", "Mengucapkan selamat"),
            MatchPairItem("u124_s2_p2_m2_2", "告别", "gàobié", "Berpamitan")
        )
    ),

    Exercise(
        id = "u124_s2_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Berpamitan",
        sentenceWithBlank = "告别 (________)",
        targetHanzi = "告别",
        targetPinyin = "gàobié",
        correctAnswer = "gaobie",
        keyboardKeys = listOf("g", "a", "o", "b", "i", "e", "u", "n", "h", "s", "t", "l"),
        audioToSpeak = "告别"
    ),

    Exercise(
        id = "u124_s2_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "离开 学校 前 我向 老师 告别。",
        targetPinyin = "Líkāi xuéxiào qián wǒxiàng lǎoshī gàobié.",
        targetTranslation = "Sebelum meninggalkan sekolah saya berpamitan kepada guru.",
        correctAnswer = "Sebelum meninggalkan sekolah saya berpamitan kepada guru.",
        audioToSpeak = "离开学校前我向老师告别。",
        options = listOf(
            "Sebelum meninggalkan sekolah saya berpamitan kepada guru.",
            "Semua datang mengucapkan selamat kepadanya karena lulus masuk universitas.",
            "Buku ini saya hadiahkan untukmu.",
            "Toko memberikan hadiah yang cantik."
        )
    ),

    Exercise(
        id = "u124_s2_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 都 来 恭喜 他考上 大学。",
        targetPinyin = "Dàjiā dōu lái gōngxǐ tākǎoshàng dàxué.",
        targetTranslation = "Semua datang mengucapkan selamat kepadanya karena lulus masuk universitas.",
        correctAnswer = "Semua datang mengucapkan selamat kepadanya karena lulus masuk universitas.",
        illustrationRes = 0,
        audioToSpeak = "大家都来恭喜他考上大学。",
        options = listOf(
            "Semua datang mengucapkan selamat kepadanya karena lulus masuk universitas.",
            "Teman menghadiahkan sebuah lukisan kepada saya.",
            "Hari ini beli kopi gratis hadiah kue kecil.",
            "Saat ini kehidupan semakin baik."
        )
    ),

    Exercise(
        id = "u124_s2_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum meninggalkan sekolah saya berpamitan kepada guru.",
        targetHanzi = "离开 学校 前 我向 老师 告别。",
        targetPinyin = "Líkāi xuéxiào qián wǒxiàng lǎoshī gàobié.",
        wordChips = listOf("学校:xuéxiào", "我向:wǒxiàng", "离开:Líkāi", "前:qián", "老师:lǎoshī", "告别。:gàobié."),
        correctAnswer = "离开,学校,前,我向,老师,告别。",
        illustrationRes = 0,
        audioToSpeak = "离开学校前我向老师告别。"
    ),

    Exercise(
        id = "u124_s2_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua datang mengucapkan selamat kepadanya karena lulus masuk universitas.",
        targetHanzi = "大家 都 来 恭喜 他考上 大学。",
        targetPinyin = "Dàjiā dōu lái gōngxǐ tākǎoshàng dàxué.",
        wordChips = listOf("大学。:dàxué.", "都:dōu", "大家:Dàjiā", "来:lái", "恭喜:gōngxǐ", "他考上:tākǎoshàng"),
        correctAnswer = "大家,都,来,恭喜,他考上,大学。",
        audioToSpeak = "大家都来恭喜他考上大学。"
    )
)
