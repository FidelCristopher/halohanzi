package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab123Stage1Part1Exercises = listOf(
    Exercise(
        id = "u123_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我喜欢穿休闲衣服。",
        targetPinyin = "Wǒ xǐhuan chuān xiūxián yīfu.",
        targetTranslation = "Saya suka memakai pakaian santai.",
        dialogueSpeakerText = "你明天闲着吗？",
        dialogueSpeakerPinyin = "Nǐ míngtiān xián zhe ma?",
        dialogueBlankIsFirst = true,
        wordChips = listOf("衣服。:yīfu.", "休闲:xiūxián", "穿:chuān", "喜欢:xǐhuan", "我:Wǒ"),
        correctAnswer = "我,喜欢,穿,休闲,衣服。",
        audioToSpeak = "我喜欢穿休闲衣服。"
    ),
    Exercise(
        id = "u123_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你明天闲着吗？",
        targetPinyin = "Nǐ míngtiān xián zhe ma?",
        targetTranslation = "Apakah kamu senggang besok?",
        dialogueSpeakerText = "我喜欢穿休闲衣服。",
        dialogueSpeakerPinyin = "Wǒ xǐhuan chuān xiūxián yīfu.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("闲:xián", "你:Nǐ", "吗？:ma?", "明天:míngtiān", "着:zhe"),
        correctAnswer = "你,明天,闲,着,吗？",
        audioToSpeak = "你明天闲着吗？"
    ),
    Exercise(
        id = "u123_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我喜欢穿休闲衣服。",
        targetPinyin = "Wǒ xǐhuan chuān xiūxián yīfu.",
        targetTranslation = "Saya suka memakai pakaian santai.",
        sentenceWithBlank = "____ 喜欢 穿 休闲 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "衣服。:yīfu.", "休闲:xiūxián", "穿:chuān"),
        correctAnswer = "我,衣服。",
        audioToSpeak = "我喜欢穿休闲衣服。"
    ),
    Exercise(
        id = "u123_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你明天闲着吗？",
        targetPinyin = "Nǐ míngtiān xián zhe ma?",
        targetTranslation = "Apakah kamu senggang besok?",
        sentenceWithBlank = "____ 明天 闲 着 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "吗？:ma?", "闲:xián", "明天:míngtiān"),
        correctAnswer = "你,吗？",
        audioToSpeak = "你明天闲着吗？"
    ),
    Exercise(
        id = "u123_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "休闲",
        targetPinyin = "xiūxián",
        targetTranslation = "Santai / rekreasi",
        correctAnswer = "Santai / rekreasi",
        audioToSpeak = "休闲",
        pictureOptions = listOf(
            PictureOption("u123_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u123_s1_p1_opt1_1", "Santai / rekreasi", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u123_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u123_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u123_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "业余",
        targetPinyin = "yèyú",
        targetTranslation = "Waktu luang / amatir",
        correctAnswer = "Waktu luang / amatir",
        audioToSpeak = "业余",
        pictureOptions = listOf(
            PictureOption("u123_s1_p1_opt2_1", "Waktu luang / amatir", "", R.drawable.art_time_clock, true),
            PictureOption("u123_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u123_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u123_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u123_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闲",
        targetPinyin = "xián",
        targetTranslation = "Senggang / tidak sibuk",
        correctAnswer = "Senggang / tidak sibuk",
        audioToSpeak = "闲",
        pictureOptions = listOf(
            PictureOption("u123_s1_p1_q3_pc1_opt1", "Senggang / tidak sibuk", "", R.drawable.art_rel_aunt, true),
            PictureOption("u123_s1_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u123_s1_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u123_s1_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u123_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s1_p1_m3_1", "休闲", "xiūxián", "Santai / rekreasi"),
            MatchPairItem("u123_s1_p1_m3_2", "业余", "yèyú", "Waktu luang / amatir"),
            MatchPairItem("u123_s1_p1_m3_3", "闲", "xián", "Senggang / tidak sibuk")
        )
    ),

    Exercise(
        id = "u123_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Santai / rekreasi",
        sentenceWithBlank = "休闲 (________)",
        targetHanzi = "休闲",
        targetPinyin = "xiūxián",
        correctAnswer = "xiuxian",
        keyboardKeys = listOf("x", "i", "u", "a", "n", "e", "o", "g", "h", "s", "t", "l"),
        audioToSpeak = "休闲"
    ),

    Exercise(
        id = "u123_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Waktu luang / amatir",
        sentenceWithBlank = "业余 (________)",
        targetHanzi = "业余",
        targetPinyin = "yèyú",
        correctAnswer = "yeyu",
        keyboardKeys = listOf("y", "e", "u", "a", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "业余"
    ),

    Exercise(
        id = "u123_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 喜欢 穿 休闲 衣服。",
        targetPinyin = "Wǒ xǐhuan chuān xiūxián yīfu.",
        targetTranslation = "Saya suka memakai pakaian santai.",
        correctAnswer = "Saya suka memakai pakaian santai.",
        audioToSpeak = "我喜欢穿休闲衣服。",
        options = listOf(
            "Saya suka memakai pakaian santai.",
            "Membaca buku memberi saya banyak kesenangan.",
            "Adik laki-laki punya banyak mainan.",
            "Menonton film adalah cara hiburan yang sangat baik."
        )
    ),

    Exercise(
        id = "u123_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "你 明天 闲 着 吗？",
        targetPinyin = "Nǐ míngtiān xián zhe ma?",
        targetTranslation = "Apakah kamu senggang besok?",
        correctAnswer = "Apakah kamu senggang besok?",
        illustrationRes = 0,
        audioToSpeak = "你明天闲着吗？",
        options = listOf(
            "Apakah kamu senggang besok?",
            "Menonton film adalah cara hiburan yang sangat baik.",
            "Ibu membelikan mainan baru untuk adik perempuan.",
            "Saya suka menikmati musik."
        )
    ),

    Exercise(
        id = "u123_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya suka memakai pakaian santai.",
        targetHanzi = "我 喜欢 穿 休闲 衣服。",
        targetPinyin = "Wǒ xǐhuan chuān xiūxián yīfu.",
        wordChips = listOf("衣服。:yīfu.", "休闲:xiūxián", "穿:chuān", "喜欢:xǐhuan", "我:Wǒ"),
        correctAnswer = "我,喜欢,穿,休闲,衣服。",
        illustrationRes = 0,
        audioToSpeak = "我喜欢穿休闲衣服。"
    ),

    Exercise(
        id = "u123_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Apakah kamu senggang besok?",
        targetHanzi = "你 明天 闲 着 吗？",
        targetPinyin = "Nǐ míngtiān xián zhe ma?",
        wordChips = listOf("闲:xián", "你:Nǐ", "吗？:ma?", "明天:míngtiān", "着:zhe"),
        correctAnswer = "你,明天,闲,着,吗？",
        audioToSpeak = "你明天闲着吗？"
    )
)

val bab123Stage1Part2Exercises = listOf(
    Exercise(
        id = "u123_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "业余",
        targetPinyin = "yèyú",
        targetTranslation = "Waktu luang / amatir",
        correctAnswer = "Waktu luang / amatir",
        audioToSpeak = "业余",
        pictureOptions = listOf(
            PictureOption("u123_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u123_s1_p2_opt1_1", "Waktu luang / amatir", "", R.drawable.art_time_clock, true),
            PictureOption("u123_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u123_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u123_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闲",
        targetPinyin = "xián",
        targetTranslation = "Senggang / tidak sibuk",
        correctAnswer = "Senggang / tidak sibuk",
        audioToSpeak = "闲",
        pictureOptions = listOf(
            PictureOption("u123_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u123_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u123_s1_p2_opt2_1", "Senggang / tidak sibuk", "", R.drawable.art_rel_aunt, true),
            PictureOption("u123_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u123_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "休闲",
        targetPinyin = "xiūxián",
        targetTranslation = "Santai / rekreasi",
        correctAnswer = "Santai / rekreasi",
        audioToSpeak = "休闲",
        pictureOptions = listOf(
            PictureOption("u123_s1_p2_q3_pc1_opt2", "Santai / rekreasi", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u123_s1_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u123_s1_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u123_s1_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u123_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u123_s1_p2_m3_1", "休闲", "xiūxián", "Santai / rekreasi"),
            MatchPairItem("u123_s1_p2_m3_2", "业余", "yèyú", "Waktu luang / amatir"),
            MatchPairItem("u123_s1_p2_m3_3", "闲", "xián", "Senggang / tidak sibuk")
        )
    ),

    Exercise(
        id = "u123_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Waktu luang / amatir",
        sentenceWithBlank = "业余 (________)",
        targetHanzi = "业余",
        targetPinyin = "yèyú",
        correctAnswer = "yeyu",
        keyboardKeys = listOf("y", "e", "u", "a", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "业余"
    ),

    Exercise(
        id = "u123_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Senggang / tidak sibuk",
        sentenceWithBlank = "闲 (________)",
        targetHanzi = "闲",
        targetPinyin = "xián",
        correctAnswer = "xian",
        keyboardKeys = listOf("x", "i", "a", "n", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "闲"
    ),

    Exercise(
        id = "u123_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "业余 时间 我 喜欢 在家 画画。",
        targetPinyin = "Yèyú shíjiān wǒ xǐhuan zàijiā huàhuà.",
        targetTranslation = "Di waktu luang saya suka menggambar di rumah.",
        correctAnswer = "Di waktu luang saya suka menggambar di rumah.",
        audioToSpeak = "业余时间我喜欢在家画画。",
        options = listOf(
            "Di waktu luang saya suka menggambar di rumah.",
            "Adik laki-laki punya banyak mainan.",
            "Menonton film adalah cara hiburan yang sangat baik.",
            "Ibu membelikan mainan baru untuk adik perempuan."
        )
    ),

    Exercise(
        id = "u123_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这个 公园是 大家 休闲的 好 地方。",
        targetPinyin = "Zhège gōngyuánshì dàjiā xiūxiánde hǎo dìfang.",
        targetTranslation = "Taman ini adalah tempat yang bagus untuk bersantai.",
        correctAnswer = "Taman ini adalah tempat yang bagus untuk bersantai.",
        illustrationRes = 0,
        audioToSpeak = "这个公园是大家休闲的好地方。",
        options = listOf(
            "Taman ini adalah tempat yang bagus untuk bersantai.",
            "Ibu membelikan mainan baru untuk adik perempuan.",
            "Saya suka menikmati musik.",
            "Hari ini cuaca bagus bisa menjemur selimut."
        )
    ),

    Exercise(
        id = "u123_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di waktu luang saya suka menggambar di rumah.",
        targetHanzi = "业余 时间 我 喜欢 在家 画画。",
        targetPinyin = "Yèyú shíjiān wǒ xǐhuan zàijiā huàhuà.",
        wordChips = listOf("画画。:huàhuà.", "时间:shíjiān", "喜欢:xǐhuan", "业余:Yèyú", "我:wǒ", "在家:zàijiā"),
        correctAnswer = "业余,时间,我,喜欢,在家,画画。",
        illustrationRes = 0,
        audioToSpeak = "业余时间我喜欢在家画画。"
    ),

    Exercise(
        id = "u123_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Taman ini adalah tempat yang bagus untuk bersantai.",
        targetHanzi = "这个 公园是 大家 休闲的 好 地方。",
        targetPinyin = "Zhège gōngyuánshì dàjiā xiūxiánde hǎo dìfang.",
        wordChips = listOf("地方。:dìfang.", "这个:Zhège", "休闲的:xiūxiánde", "公园是:gōngyuánshì", "好:hǎo", "大家:dàjiā"),
        correctAnswer = "这个,公园是,大家,休闲的,好,地方。",
        audioToSpeak = "这个公园是大家休闲的好地方。"
    )
)
