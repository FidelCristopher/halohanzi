package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab68Stage4Part1Exercises = listOf(
    Exercise(
        id = "u68_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请查看邮件。",
        targetPinyin = "Qǐng chákàn yóujiàn.",
        targetTranslation = "Silakan periksa email.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("请:Qǐng", "查看:chákàn", "邮件。:yóujiàn."),
        correctAnswer = "请,查看,邮件。",
        audioToSpeak = "请查看邮件。"
    ),
    Exercise(
        id = "u68_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "先看说明书吧。",
        targetPinyin = "Xiān kàn shuōmíngshū ba.",
        targetTranslation = "Baca buku petunjuknya dulu ya.",
        dialogueSpeakerText = "你最近在学什么？",
        dialogueSpeakerPinyin = "Nǐ zuìjìn zài xué shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吧。:ba.", "说明书:shuōmíngshū", "看:kàn", "先:Xiān"),
        correctAnswer = "先,看,说明书,吧。",
        audioToSpeak = "先看说明书吧。"
    ),
    Exercise(
        id = "u68_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请查看邮件。",
        targetPinyin = "Qǐng chákàn yóujiàn.",
        targetTranslation = "Silakan periksa email.",
        sentenceWithBlank = "____ 查看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "邮件。:yóujiàn.", "查看:chákàn", "吧。:ba."),
        correctAnswer = "请,邮件。",
        audioToSpeak = "请查看邮件。"
    ),
    Exercise(
        id = "u68_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "先看说明书吧。",
        targetPinyin = "Xiān kàn shuōmíngshū ba.",
        targetTranslation = "Baca buku petunjuknya dulu ya.",
        sentenceWithBlank = "____ 看 说明书 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("先:Xiān", "吧。:ba.", "说明书:shuōmíngshū", "看:kàn"),
        correctAnswer = "先,吧。",
        audioToSpeak = "先看说明书吧。"
    ),
    Exercise(
        id = "u68_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "查看",
        targetPinyin = "chákàn",
        targetTranslation = "Memeriksa / melihat",
        correctAnswer = "Memeriksa / melihat",
        audioToSpeak = "查看",
        pictureOptions = listOf(
            PictureOption("u68_s4_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u68_s4_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u68_s4_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u68_s4_p1_opt1_1", "Memeriksa / melihat", "", R.drawable.art_search_magnifier, true)
        )
    ),

    Exercise(
        id = "u68_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "查找",
        targetPinyin = "cházhǎo",
        targetTranslation = "Mencari data",
        correctAnswer = "Mencari data",
        audioToSpeak = "查找",
        pictureOptions = listOf(
            PictureOption("u68_s4_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u68_s4_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u68_s4_p1_opt2_1", "Mencari data", "", R.drawable.art_digi_internet, true),
            PictureOption("u68_s4_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u68_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "说明书",
        targetPinyin = "shuōmíngshū",
        targetTranslation = "Buku petunjuk / manual",
        correctAnswer = "Buku petunjuk / manual",
        audioToSpeak = "说明书",
        pictureOptions = listOf(
            PictureOption("u68_s4_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u68_s4_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u68_s4_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u68_s4_p1_q3_pc1_opt3", "Buku petunjuk / manual", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u68_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s4_p1_m3_1", "查看", "chákàn", "Memeriksa / melihat"),
            MatchPairItem("u68_s4_p1_m3_2", "查找", "cházhǎo", "Mencari data"),
            MatchPairItem("u68_s4_p1_m3_3", "说明书", "shuōmíngshū", "Buku petunjuk / manual")
        )
    ),

    Exercise(
        id = "u68_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Memeriksa / melihat",
        sentenceWithBlank = "查看 (________)",
        targetHanzi = "查看",
        targetPinyin = "chákàn",
        correctAnswer = "chakan",
        keyboardKeys = listOf("c", "h", "a", "k", "n", "e", "i", "o", "u", "g", "s", "t"),
        audioToSpeak = "查看"
    ),

    Exercise(
        id = "u68_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mencari data",
        sentenceWithBlank = "查找 (________)",
        targetHanzi = "查找",
        targetPinyin = "cházhǎo",
        correctAnswer = "chazhao",
        keyboardKeys = listOf("c", "h", "a", "z", "o", "e", "i", "u", "n", "g", "s", "t"),
        audioToSpeak = "查找"
    ),

    Exercise(
        id = "u68_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 查看 邮件。",
        targetPinyin = "Qǐng chákàn yóujiàn.",
        targetTranslation = "Silakan periksa email.",
        correctAnswer = "Silakan periksa email.",
        audioToSpeak = "请查看邮件。",
        options = listOf(
            "Silakan periksa email.",
            "Harus mematuhi peraturan perusahaan.",
            "Dia sangat pandai mengelola tim besar.",
            "Perusahaan menetapkan tidak boleh terlambat masuk kerja."
        )
    ),

    Exercise(
        id = "u68_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "先 看 说明书 吧。",
        targetPinyin = "Xiān kàn shuōmíngshū ba.",
        targetTranslation = "Baca buku petunjuknya dulu ya.",
        correctAnswer = "Baca buku petunjuknya dulu ya.",
        illustrationRes = 0,
        audioToSpeak = "先看说明书吧。",
        options = listOf(
            "Baca buku petunjuknya dulu ya.",
            "Tolong periksa isi kontrak dengan teliti.",
            "Buku ini dibagi menjadi tiga bagian.",
            "Waktunya sudah ditetapkan."
        )
    ),

    Exercise(
        id = "u68_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Silakan periksa email.",
        targetHanzi = "请 查看 邮件。",
        targetPinyin = "Qǐng chákàn yóujiàn.",
        wordChips = listOf("请:Qǐng", "查看:chákàn", "邮件。:yóujiàn."),
        correctAnswer = "请,查看,邮件。",
        illustrationRes = 0,
        audioToSpeak = "请查看邮件。"
    ),

    Exercise(
        id = "u68_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Baca buku petunjuknya dulu ya.",
        targetHanzi = "先 看 说明书 吧。",
        targetPinyin = "Xiān kàn shuōmíngshū ba.",
        wordChips = listOf("吧。:ba.", "说明书:shuōmíngshū", "看:kàn", "先:Xiān"),
        correctAnswer = "先,看,说明书,吧。",
        audioToSpeak = "先看说明书吧。"
    )
)

val bab68Stage4Part2Exercises = listOf(
    Exercise(
        id = "u68_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "查找",
        targetPinyin = "cházhǎo",
        targetTranslation = "Mencari data",
        correctAnswer = "Mencari data",
        audioToSpeak = "查找",
        pictureOptions = listOf(
            PictureOption("u68_s4_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u68_s4_p2_opt1_1", "Mencari data", "", R.drawable.art_digi_internet, true),
            PictureOption("u68_s4_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u68_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u68_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "说明书",
        targetPinyin = "shuōmíngshū",
        targetTranslation = "Buku petunjuk / manual",
        correctAnswer = "Buku petunjuk / manual",
        audioToSpeak = "说明书",
        pictureOptions = listOf(
            PictureOption("u68_s4_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u68_s4_p2_opt2_1", "Buku petunjuk / manual", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u68_s4_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u68_s4_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u68_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "查看",
        targetPinyin = "chákàn",
        targetTranslation = "Memeriksa / melihat",
        correctAnswer = "Memeriksa / melihat",
        audioToSpeak = "查看",
        pictureOptions = listOf(
            PictureOption("u68_s4_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u68_s4_p2_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u68_s4_p2_q3_pc1_opt4", "Memeriksa / melihat", "", R.drawable.art_search_magnifier, true),
            PictureOption("u68_s4_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u68_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u68_s4_p2_m3_1", "查看", "chákàn", "Memeriksa / melihat"),
            MatchPairItem("u68_s4_p2_m3_2", "查找", "cházhǎo", "Mencari data"),
            MatchPairItem("u68_s4_p2_m3_3", "说明书", "shuōmíngshū", "Buku petunjuk / manual")
        )
    ),

    Exercise(
        id = "u68_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mencari data",
        sentenceWithBlank = "查找 (________)",
        targetHanzi = "查找",
        targetPinyin = "cházhǎo",
        correctAnswer = "chazhao",
        keyboardKeys = listOf("c", "h", "a", "z", "o", "e", "i", "u", "n", "g", "s", "t"),
        audioToSpeak = "查找"
    ),

    Exercise(
        id = "u68_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Buku petunjuk / manual",
        sentenceWithBlank = "说明书 (________)",
        targetHanzi = "说明书",
        targetPinyin = "shuōmíngshū",
        correctAnswer = "shuomingshu",
        keyboardKeys = listOf("s", "h", "u", "o", "m", "i", "n", "g", "a", "e", "t", "l"),
        audioToSpeak = "说明书"
    ),

    Exercise(
        id = "u68_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 正在 电脑 上 查找 资料。",
        targetPinyin = "Wǒ zhèngzài diànnǎo shàng cházhǎo zīliào.",
        targetTranslation = "Saya sedang mencari data di komputer.",
        correctAnswer = "Saya sedang mencari data di komputer.",
        audioToSpeak = "我正在电脑上查找资料。",
        options = listOf(
            "Saya sedang mencari data di komputer.",
            "Dia sangat pandai mengelola tim besar.",
            "Perusahaan menetapkan tidak boleh terlambat masuk kerja.",
            "Silakan periksa email."
        )
    ),

    Exercise(
        id = "u68_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 仔细 查看 合同 的 内容。",
        targetPinyin = "Qǐng zǐxì chákàn hétong de nèiróng.",
        targetTranslation = "Tolong periksa isi kontrak dengan teliti.",
        correctAnswer = "Tolong periksa isi kontrak dengan teliti.",
        illustrationRes = 0,
        audioToSpeak = "请仔细查看合同的内容。",
        options = listOf(
            "Tolong periksa isi kontrak dengan teliti.",
            "Buku ini dibagi menjadi tiga bagian.",
            "Waktunya sudah ditetapkan.",
            "Kami sudah memesan tiket pesawat untuk besok."
        )
    ),

    Exercise(
        id = "u68_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sedang mencari data di komputer.",
        targetHanzi = "我 正在 电脑 上 查找 资料。",
        targetPinyin = "Wǒ zhèngzài diànnǎo shàng cházhǎo zīliào.",
        wordChips = listOf("资料。:zīliào.", "查找:cházhǎo", "电脑:diànnǎo", "上:shàng", "我:Wǒ", "正在:zhèngzài"),
        correctAnswer = "我,正在,电脑,上,查找,资料。",
        illustrationRes = 0,
        audioToSpeak = "我正在电脑上查找资料。"
    ),

    Exercise(
        id = "u68_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong periksa isi kontrak dengan teliti.",
        targetHanzi = "请 仔细 查看 合同 的 内容。",
        targetPinyin = "Qǐng zǐxì chákàn hétong de nèiróng.",
        wordChips = listOf("合同:hétong", "内容。:nèiróng.", "仔细:zǐxì", "查看:chákàn", "请:Qǐng", "的:de"),
        correctAnswer = "请,仔细,查看,合同,的,内容。",
        audioToSpeak = "请仔细查看合同的内容。"
    )
)
