package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab162Stage1Part1Exercises = listOf(
    Exercise(
        id = "u162_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请仔细看合同。",
        targetPinyin = "Qǐng zǐxì kàn hétóng.",
        targetTranslation = "Tolong baca kontraknya dengan teliti.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("看:kàn", "合同。:hétóng.", "请:Qǐng", "仔细:zǐxì"),
        correctAnswer = "请,仔细,看,合同。",
        audioToSpeak = "请仔细看合同。"
    ),
    Exercise(
        id = "u162_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们约定明天见面。",
        targetPinyin = "Wǒmen yuēdìng míngtiān jiànmiàn.",
        targetTranslation = "Kami berjanji bertemu besok.",
        dialogueSpeakerText = "时间不早了，我先走了。",
        dialogueSpeakerPinyin = "Shíjiān bù zǎo le, wǒ xiān zǒu le.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:Wǒmen", "明天:míngtiān", "见面。:jiànmiàn.", "约定:yuēdìng"),
        correctAnswer = "我们,约定,明天,见面。",
        audioToSpeak = "我们约定明天见面。"
    ),
    Exercise(
        id = "u162_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请仔细看合同。",
        targetPinyin = "Qǐng zǐxì kàn hétóng.",
        targetTranslation = "Tolong baca kontraknya dengan teliti.",
        sentenceWithBlank = "____ 仔细 看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "合同。:hétóng.", "看:kàn", "仔细:zǐxì"),
        correctAnswer = "请,合同。",
        audioToSpeak = "请仔细看合同。"
    ),
    Exercise(
        id = "u162_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们约定明天见面。",
        targetPinyin = "Wǒmen yuēdìng míngtiān jiànmiàn.",
        targetTranslation = "Kami berjanji bertemu besok.",
        sentenceWithBlank = "____ 约定 明天 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "见面。:jiànmiàn.", "明天:míngtiān", "约定:yuēdìng"),
        correctAnswer = "我们,见面。",
        audioToSpeak = "我们约定明天见面。"
    ),
    Exercise(
        id = "u162_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合同",
        targetPinyin = "hétóng",
        targetTranslation = "Kontrak",
        correctAnswer = "Kontrak",
        audioToSpeak = "合同",
        pictureOptions = listOf(
            PictureOption("u162_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u162_s1_p1_opt1_1", "Kontrak", "", R.drawable.art_two_friends, true),
            PictureOption("u162_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u162_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u162_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "协议",
        targetPinyin = "xiéyì",
        targetTranslation = "Perjanjian / kesepakatan",
        correctAnswer = "Perjanjian / kesepakatan",
        audioToSpeak = "协议",
        pictureOptions = listOf(
            PictureOption("u162_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u162_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u162_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u162_s1_p1_opt2_1", "Perjanjian / kesepakatan", "", R.drawable.art_weather_snow, true)
        )
    ),

    Exercise(
        id = "u162_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "约定",
        targetPinyin = "yuēdìng",
        targetTranslation = "Menyepakati / janji",
        correctAnswer = "Menyepakati / janji",
        audioToSpeak = "约定",
        pictureOptions = listOf(
            PictureOption("u162_s1_p1_q3_pc1_opt4", "Menyepakati / janji", "", R.drawable.art_cal_today, true),
            PictureOption("u162_s1_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u162_s1_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u162_s1_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u162_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s1_p1_m3_1", "合同", "hétóng", "Kontrak"),
            MatchPairItem("u162_s1_p1_m3_2", "协议", "xiéyì", "Perjanjian / kesepakatan"),
            MatchPairItem("u162_s1_p1_m3_3", "约定", "yuēdìng", "Menyepakati / janji")
        )
    ),

    Exercise(
        id = "u162_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Kontrak",
        sentenceWithBlank = "合同 (________)",
        targetHanzi = "合同",
        targetPinyin = "hétóng",
        correctAnswer = "hetong",
        keyboardKeys = listOf("h", "e", "t", "o", "n", "g", "a", "i", "u", "s", "l", "m"),
        audioToSpeak = "合同"
    ),

    Exercise(
        id = "u162_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Perjanjian / kesepakatan",
        sentenceWithBlank = "协议 (________)",
        targetHanzi = "协议",
        targetPinyin = "xiéyì",
        correctAnswer = "xieyi",
        keyboardKeys = listOf("x", "i", "e", "y", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "协议"
    ),

    Exercise(
        id = "u162_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 仔细 看 合同。",
        targetPinyin = "Qǐng zǐxì kàn hétóng.",
        targetTranslation = "Tolong baca kontraknya dengan teliti.",
        correctAnswer = "Tolong baca kontraknya dengan teliti.",
        audioToSpeak = "请仔细看合同。",
        options = listOf(
            "Tolong baca kontraknya dengan teliti.",
            "Silakan tanda tangan di sini.",
            "Kami sudah menandatangani kontrak.",
            "Kedua pihak resmi meneken kontrak besok."
        )
    ),

    Exercise(
        id = "u162_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 约定 明天 见面。",
        targetPinyin = "Wǒmen yuēdìng míngtiān jiànmiàn.",
        targetTranslation = "Kami berjanji bertemu besok.",
        correctAnswer = "Kami berjanji bertemu besok.",
        illustrationRes = 0,
        audioToSpeak = "我们约定明天见面。",
        options = listOf(
            "Kami berjanji bertemu besok.",
            "Kedua pihak resmi meneken kontrak besok.",
            "Setelah selesai membaca baru tanda tangan.",
            "Saya sudah membuat janji dokter sebelumnya."
        )
    ),

    Exercise(
        id = "u162_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong baca kontraknya dengan teliti.",
        targetHanzi = "请 仔细 看 合同。",
        targetPinyin = "Qǐng zǐxì kàn hétóng.",
        wordChips = listOf("看:kàn", "合同。:hétóng.", "请:Qǐng", "仔细:zǐxì"),
        correctAnswer = "请,仔细,看,合同。",
        illustrationRes = 0,
        audioToSpeak = "请仔细看合同。"
    ),

    Exercise(
        id = "u162_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami berjanji bertemu besok.",
        targetHanzi = "我们 约定 明天 见面。",
        targetPinyin = "Wǒmen yuēdìng míngtiān jiànmiàn.",
        wordChips = listOf("我们:Wǒmen", "明天:míngtiān", "见面。:jiànmiàn.", "约定:yuēdìng"),
        correctAnswer = "我们,约定,明天,见面。",
        audioToSpeak = "我们约定明天见面。"
    )
)

val bab162Stage1Part2Exercises = listOf(
    Exercise(
        id = "u162_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "协议",
        targetPinyin = "xiéyì",
        targetTranslation = "Perjanjian / kesepakatan",
        correctAnswer = "Perjanjian / kesepakatan",
        audioToSpeak = "协议",
        pictureOptions = listOf(
            PictureOption("u162_s1_p2_opt1_1", "Perjanjian / kesepakatan", "", R.drawable.art_weather_snow, true),
            PictureOption("u162_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u162_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u162_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u162_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "约定",
        targetPinyin = "yuēdìng",
        targetTranslation = "Menyepakati / janji",
        correctAnswer = "Menyepakati / janji",
        audioToSpeak = "约定",
        pictureOptions = listOf(
            PictureOption("u162_s1_p2_opt2_1", "Menyepakati / janji", "", R.drawable.art_cal_today, true),
            PictureOption("u162_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u162_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u162_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u162_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合同",
        targetPinyin = "hétóng",
        targetTranslation = "Kontrak",
        correctAnswer = "Kontrak",
        audioToSpeak = "合同",
        pictureOptions = listOf(
            PictureOption("u162_s1_p2_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u162_s1_p2_q3_pc1_opt4", "Kontrak", "", R.drawable.art_two_friends, true),
            PictureOption("u162_s1_p2_q3_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u162_s1_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u162_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u162_s1_p2_m3_1", "合同", "hétóng", "Kontrak"),
            MatchPairItem("u162_s1_p2_m3_2", "协议", "xiéyì", "Perjanjian / kesepakatan"),
            MatchPairItem("u162_s1_p2_m3_3", "约定", "yuēdìng", "Menyepakati / janji")
        )
    ),

    Exercise(
        id = "u162_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Perjanjian / kesepakatan",
        sentenceWithBlank = "协议 (________)",
        targetHanzi = "协议",
        targetPinyin = "xiéyì",
        correctAnswer = "xieyi",
        keyboardKeys = listOf("x", "i", "e", "y", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "协议"
    ),

    Exercise(
        id = "u162_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyepakati / janji",
        sentenceWithBlank = "约定 (________)",
        targetHanzi = "约定",
        targetPinyin = "yuēdìng",
        correctAnswer = "yueding",
        keyboardKeys = listOf("y", "u", "e", "d", "i", "n", "g", "a", "o", "h", "s", "t"),
        audioToSpeak = "约定"
    ),

    Exercise(
        id = "u162_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "两 家 公司 达成 了 协议。",
        targetPinyin = "Liǎng jiā gōngsī dáchéng le xiéyì.",
        targetTranslation = "Kedua perusahaan telah mencapai kesepakatan.",
        correctAnswer = "Kedua perusahaan telah mencapai kesepakatan.",
        audioToSpeak = "两家公司达成了协议。",
        options = listOf(
            "Kedua perusahaan telah mencapai kesepakatan.",
            "Kami sudah menandatangani kontrak.",
            "Kedua pihak resmi meneken kontrak besok.",
            "Setelah selesai membaca baru tanda tangan."
        )
    ),

    Exercise(
        id = "u162_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "不要 忘记 我们 昨天 的 约定。",
        targetPinyin = "Búyào wàngjì wǒmen zuótiān de yuēdìng.",
        targetTranslation = "Jangan lupakan janji kita kemarin.",
        correctAnswer = "Jangan lupakan janji kita kemarin.",
        illustrationRes = 0,
        audioToSpeak = "不要忘记我们昨天的约定。",
        options = listOf(
            "Jangan lupakan janji kita kemarin.",
            "Setelah selesai membaca baru tanda tangan.",
            "Saya sudah membuat janji dokter sebelumnya.",
            "Dia adalah rekan baik saya."
        )
    ),

    Exercise(
        id = "u162_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kedua perusahaan telah mencapai kesepakatan.",
        targetHanzi = "两 家 公司 达成 了 协议。",
        targetPinyin = "Liǎng jiā gōngsī dáchéng le xiéyì.",
        wordChips = listOf("协议。:xiéyì.", "公司:gōngsī", "两:Liǎng", "了:le", "家:jiā", "达成:dáchéng"),
        correctAnswer = "两,家,公司,达成,了,协议。",
        illustrationRes = 0,
        audioToSpeak = "两家公司达成了协议。"
    ),

    Exercise(
        id = "u162_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan lupakan janji kita kemarin.",
        targetHanzi = "不要 忘记 我们 昨天 的 约定。",
        targetPinyin = "Búyào wàngjì wǒmen zuótiān de yuēdìng.",
        wordChips = listOf("我们:wǒmen", "约定。:yuēdìng.", "忘记:wàngjì", "昨天:zuótiān", "不要:Búyào", "的:de"),
        correctAnswer = "不要,忘记,我们,昨天,的,约定。",
        audioToSpeak = "不要忘记我们昨天的约定。"
    )
)
