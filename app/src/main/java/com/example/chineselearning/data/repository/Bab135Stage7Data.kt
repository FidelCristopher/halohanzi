package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab135Stage7Part1Exercises = listOf(
    Exercise(
        id = "u135_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我想去非洲旅游。",
        targetPinyin = "Wǒxiǎng qù Fēizhōu lǚyóu.",
        targetTranslation = "Saya ingin berwisata ke Afrika.",
        dialogueSpeakerText = "营业时间九点至六点。",
        dialogueSpeakerPinyin = "Yíngyè shíjiān jiǔdiǎn zhì liùdiǎn.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我想:Wǒxiǎng", "旅游。:lǚyóu.", "去:qù", "非洲:Fēizhōu"),
        correctAnswer = "我想,去,非洲,旅游。",
        audioToSpeak = "我想去非洲旅游。"
    ),
    Exercise(
        id = "u135_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "营业时间九点至六点。",
        targetPinyin = "Yíngyè shíjiān jiǔdiǎn zhì liùdiǎn.",
        targetTranslation = "Jam buka pukul sembilan hingga pukul enam.",
        dialogueSpeakerText = "我想去非洲旅游。",
        dialogueSpeakerPinyin = "Wǒxiǎng qù Fēizhōu lǚyóu.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("至:zhì", "六点。:liùdiǎn.", "九点:jiǔdiǎn", "时间:shíjiān", "营业:Yíngyè"),
        correctAnswer = "营业,时间,九点,至,六点。",
        audioToSpeak = "营业时间九点至六点。"
    ),
    Exercise(
        id = "u135_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我想去非洲旅游。",
        targetPinyin = "Wǒxiǎng qù Fēizhōu lǚyóu.",
        targetTranslation = "Saya ingin berwisata ke Afrika.",
        sentenceWithBlank = "____ 去 非洲 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我想:Wǒxiǎng", "旅游。:lǚyóu.", "去:qù", "非洲:Fēizhōu"),
        correctAnswer = "我想,旅游。",
        audioToSpeak = "我想去非洲旅游。"
    ),
    Exercise(
        id = "u135_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "营业时间九点至六点。",
        targetPinyin = "Yíngyè shíjiān jiǔdiǎn zhì liùdiǎn.",
        targetTranslation = "Jam buka pukul sembilan hingga pukul enam.",
        sentenceWithBlank = "____ 时间 九点 至 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("营业:Yíngyè", "六点。:liùdiǎn.", "至:zhì", "九点:jiǔdiǎn"),
        correctAnswer = "营业,六点。",
        audioToSpeak = "营业时间九点至六点。"
    ),
    Exercise(
        id = "u135_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "非洲",
        targetPinyin = "Fēizhōu",
        targetTranslation = "Afrika",
        correctAnswer = "Afrika",
        audioToSpeak = "非洲",
        pictureOptions = listOf(
            PictureOption("u135_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u135_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u135_s7_p1_opt1_1", "Afrika", "", R.drawable.art_tour_travel, true),
            PictureOption("u135_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u135_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至",
        targetPinyin = "zhì",
        targetTranslation = "hingga, sampai",
        correctAnswer = "hingga, sampai",
        audioToSpeak = "至",
        pictureOptions = listOf(
            PictureOption("u135_s7_p1_opt2_1", "hingga, sampai", "", R.drawable.art_digi_internet, true),
            PictureOption("u135_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u135_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u135_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u135_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s7_p1_m3_1", "非洲", "Fēizhōu", "Afrika"),
            MatchPairItem("u135_s7_p1_m3_2", "至", "zhì", "hingga, sampai")
        )
    ),

    Exercise(
        id = "u135_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Afrika",
        sentenceWithBlank = "非洲 (________)",
        targetHanzi = "非洲",
        targetPinyin = "Fēizhōu",
        correctAnswer = "feizhou",
        keyboardKeys = listOf("f", "e", "i", "z", "h", "o", "u", "a", "n", "g", "s", "t"),
        audioToSpeak = "非洲"
    ),

    Exercise(
        id = "u135_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hingga, sampai",
        sentenceWithBlank = "至 (________)",
        targetHanzi = "至",
        targetPinyin = "zhì",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "至"
    ),

    Exercise(
        id = "u135_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我想 去 非洲 旅游。",
        targetPinyin = "Wǒxiǎng qù Fēizhōu lǚyóu.",
        targetTranslation = "Saya ingin berwisata ke Afrika.",
        correctAnswer = "Saya ingin berwisata ke Afrika.",
        audioToSpeak = "我想去非洲旅游。",
        options = listOf(
            "Saya ingin berwisata ke Afrika.",
            "Kita perlu menyusun rencana istirahat yang spesifik.",
            "Dia buru-buru berdiri.",
            "Tolong bantu timbang apelnya sebentar."
        )
    ),

    Exercise(
        id = "u135_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "营业 时间 九点 至 六点。",
        targetPinyin = "Yíngyè shíjiān jiǔdiǎn zhì liùdiǎn.",
        targetTranslation = "Jam buka pukul sembilan hingga pukul enam.",
        correctAnswer = "Jam buka pukul sembilan hingga pukul enam.",
        illustrationRes = 0,
        audioToSpeak = "营业时间九点至六点。",
        options = listOf(
            "Jam buka pukul sembilan hingga pukul enam.",
            "Dia tersenyum memberiku sebuah hadiah misterius.",
            "Saya ingin berwisata ke Afrika.",
            "Di sabana Afrika ada banyak hewan liar."
        )
    ),

    Exercise(
        id = "u135_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya ingin berwisata ke Afrika.",
        targetHanzi = "我想 去 非洲 旅游。",
        targetPinyin = "Wǒxiǎng qù Fēizhōu lǚyóu.",
        wordChips = listOf("我想:Wǒxiǎng", "旅游。:lǚyóu.", "去:qù", "非洲:Fēizhōu"),
        correctAnswer = "我想,去,非洲,旅游。",
        illustrationRes = 0,
        audioToSpeak = "我想去非洲旅游。"
    ),

    Exercise(
        id = "u135_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jam buka pukul sembilan hingga pukul enam.",
        targetHanzi = "营业 时间 九点 至 六点。",
        targetPinyin = "Yíngyè shíjiān jiǔdiǎn zhì liùdiǎn.",
        wordChips = listOf("至:zhì", "六点。:liùdiǎn.", "九点:jiǔdiǎn", "时间:shíjiān", "营业:Yíngyè"),
        correctAnswer = "营业,时间,九点,至,六点。",
        audioToSpeak = "营业时间九点至六点。"
    )
)

val bab135Stage7Part2Exercises = listOf(
    Exercise(
        id = "u135_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "至",
        targetPinyin = "zhì",
        targetTranslation = "hingga, sampai",
        correctAnswer = "hingga, sampai",
        audioToSpeak = "至",
        pictureOptions = listOf(
            PictureOption("u135_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u135_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u135_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u135_s7_p2_opt1_1", "hingga, sampai", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u135_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "非洲",
        targetPinyin = "Fēizhōu",
        targetTranslation = "Afrika",
        correctAnswer = "Afrika",
        audioToSpeak = "非洲",
        pictureOptions = listOf(
            PictureOption("u135_s7_p2_q2_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u135_s7_p2_q2_pc1_opt1", "Afrika", "", R.drawable.art_tour_travel, true),
            PictureOption("u135_s7_p2_q2_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u135_s7_p2_q2_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u135_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u135_s7_p2_m2_1", "非洲", "Fēizhōu", "Afrika"),
            MatchPairItem("u135_s7_p2_m2_2", "至", "zhì", "hingga, sampai")
        )
    ),

    Exercise(
        id = "u135_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hingga, sampai",
        sentenceWithBlank = "至 (________)",
        targetHanzi = "至",
        targetPinyin = "zhì",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "n", "g", "s", "t", "l"),
        audioToSpeak = "至"
    ),

    Exercise(
        id = "u135_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "非洲 大草原 上有 很多 野生 动物。",
        targetPinyin = "Fēizhōu dàcǎoyuán shàngyǒu hěnduō yěshēng dòngwù.",
        targetTranslation = "Di sabana Afrika ada banyak hewan liar.",
        correctAnswer = "Di sabana Afrika ada banyak hewan liar.",
        audioToSpeak = "非洲大草原上有很多野生动物。",
        options = listOf(
            "Di sabana Afrika ada banyak hewan liar.",
            "Dia buru-buru berdiri.",
            "Tolong bantu timbang apelnya sebentar.",
            "Dompet jatuh ke tanah, dia segera memungutnya."
        )
    ),

    Exercise(
        id = "u135_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "图书馆 周一至 周五 正常 对外 开放。",
        targetPinyin = "Túshūguǎn zhōuyīzhì zhōuwǔ zhèngcháng duìwài kāifàng.",
        targetTranslation = "Perpustakaan buka normal dari Senin hingga Jumat.",
        correctAnswer = "Perpustakaan buka normal dari Senin hingga Jumat.",
        illustrationRes = 0,
        audioToSpeak = "图书馆周一至周五正常对外开放。",
        options = listOf(
            "Perpustakaan buka normal dari Senin hingga Jumat.",
            "Saya ingin berwisata ke Afrika.",
            "Jam buka pukul sembilan hingga pukul enam.",
            "Di sabana Afrika ada banyak hewan liar."
        )
    ),

    Exercise(
        id = "u135_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sabana Afrika ada banyak hewan liar.",
        targetHanzi = "非洲 大草原 上有 很多 野生 动物。",
        targetPinyin = "Fēizhōu dàcǎoyuán shàngyǒu hěnduō yěshēng dòngwù.",
        wordChips = listOf("野生:yěshēng", "上有:shàngyǒu", "很多:hěnduō", "非洲:Fēizhōu", "动物。:dòngwù.", "大草原:dàcǎoyuán"),
        correctAnswer = "非洲,大草原,上有,很多,野生,动物。",
        illustrationRes = 0,
        audioToSpeak = "非洲大草原上有很多野生动物。"
    ),

    Exercise(
        id = "u135_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perpustakaan buka normal dari Senin hingga Jumat.",
        targetHanzi = "图书馆 周一至 周五 正常 对外 开放。",
        targetPinyin = "Túshūguǎn zhōuyīzhì zhōuwǔ zhèngcháng duìwài kāifàng.",
        wordChips = listOf("图书馆:Túshūguǎn", "正常:zhèngcháng", "开放。:kāifàng.", "对外:duìwài", "周一至:zhōuyīzhì", "周五:zhōuwǔ"),
        correctAnswer = "图书馆,周一至,周五,正常,对外,开放。",
        audioToSpeak = "图书馆周一至周五正常对外开放。"
    )
)
