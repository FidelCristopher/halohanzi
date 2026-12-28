package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab191Stage4Part1Exercises = listOf(
    Exercise(
        id = "u191_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "联想",
        targetPinyin = "liánxiǎng",
        targetTranslation = "mengasosiasikan / teringat",
        correctAnswer = "mengasosiasikan / teringat",
        audioToSpeak = "联想",
        pictureOptions = listOf(
            PictureOption("u191_s4_p1_opt1_1", "mengasosiasikan / teringat", "", R.drawable.art_med_healthy, true),
            PictureOption("u191_s4_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u191_s4_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u191_s4_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u191_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "负面",
        targetPinyin = "fùmiàn",
        targetTranslation = "negatif / sisi buruk",
        correctAnswer = "negatif / sisi buruk",
        audioToSpeak = "负面",
        pictureOptions = listOf(
            PictureOption("u191_s4_p1_opt2_1", "negatif / sisi buruk", "", R.drawable.art_fam_home, true),
            PictureOption("u191_s4_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u191_s4_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u191_s4_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u191_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u191_s4_p1_m3_1", "联想", "liánxiǎng", "mengasosiasikan / teringat"),
            MatchPairItem("u191_s4_p1_m3_2", "负面", "fùmiàn", "negatif / sisi buruk"),
            MatchPairItem("u191_s4_p1_m3_3", "倒是", "dàoshì", "justru / sebenarnya")
        )
    ),

    Exercise(
        id = "u191_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengasosiasikan / teringat",
        sentenceWithBlank = "联想 (________)",
        targetHanzi = "联想",
        targetPinyin = "liánxiǎng",
        correctAnswer = "lianxiang",
        keyboardKeys = listOf("l", "i", "a", "n", "x", "g", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "联想"
    ),

    Exercise(
        id = "u191_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "negatif / sisi buruk",
        sentenceWithBlank = "负面 (________)",
        targetHanzi = "负面",
        targetPinyin = "fùmiàn",
        correctAnswer = "fumian",
        keyboardKeys = listOf("f", "u", "m", "i", "a", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "负面"
    ),

    Exercise(
        id = "u191_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "看到 红叶 我 就 联想 到 了 秋天",
        targetPinyin = "Kàndào hóngyè wǒ jiù liánxiǎng dào le qiūtiān",
        targetTranslation = "Melihat daun merah saya langsung teringat musim gugur.",
        correctAnswer = "Melihat daun merah saya langsung teringat musim gugur.",
        audioToSpeak = "看到红叶我就联想到了秋天",
        options = listOf(
            "Melihat daun merah saya langsung teringat musim gugur.",
            "Dia tidak sabar ingin tahu hasil wawancara.",
            "Musim kelulusan adalah puncak mahasiswa melamar kerja.",
            "Saat melamar kerja CV harus ditulis ringkas dan jelas."
        )
    ),

    Exercise(
        id = "u191_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "不要 总是 吸收 负面 情绪",
        targetPinyin = "Búyào zǒngshì xīshōu fùmiàn qíngxù",
        targetTranslation = "Jangan selalu menyerap emosi negatif.",
        correctAnswer = "Jangan selalu menyerap emosi negatif.",
        illustrationRes = 0,
        audioToSpeak = "不要总是吸收负面情绪",
        options = listOf(
            "Jangan selalu menyerap emosi negatif.",
            "Begadang berlebihan membawa banyak dampak negatif.",
            "Tumbuhan di gurun memiliki daya hidup yang sangat kuat.",
            "Kita harus melindungi satwa liar."
        )
    ),

    Exercise(
        id = "u191_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Melihat daun merah saya langsung teringat musim gugur.",
        targetHanzi = "看到 红叶 我 就 联想 到 了 秋天",
        targetPinyin = "Kàndào hóngyè wǒ jiù liánxiǎng dào le qiūtiān",
        wordChips = listOf("看到:Kàndào", "红叶:hóngyè", "我:wǒ", "就:jiù", "联想:liánxiǎng", "到:dào", "了:le", "秋天:qiūtiān"),
        correctAnswer = "看到,红叶,我,就,联想,到,了,秋天",
        illustrationRes = 0,
        audioToSpeak = "看到红叶我就联想到了秋天"
    ),

    Exercise(
        id = "u191_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan selalu menyerap emosi negatif.",
        targetHanzi = "不要 总是 吸收 负面 情绪",
        targetPinyin = "Búyào zǒngshì xīshōu fùmiàn qíngxù",
        wordChips = listOf("不要:Búyào", "总是:zǒngshì", "吸收:xīshōu", "负面:fùmiàn", "情绪:qíngxù"),
        correctAnswer = "不要,总是,吸收,负面,情绪",
        audioToSpeak = "不要总是吸收负面情绪"
    )
)

val bab191Stage4Part2Exercises = listOf(
    Exercise(
        id = "u191_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "负面",
        targetPinyin = "fùmiàn",
        targetTranslation = "negatif / sisi buruk",
        correctAnswer = "negatif / sisi buruk",
        audioToSpeak = "负面",
        pictureOptions = listOf(
            PictureOption("u191_s4_p2_opt1_1", "negatif / sisi buruk", "", R.drawable.art_edu_notebook, true),
            PictureOption("u191_s4_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u191_s4_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u191_s4_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u191_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "倒是",
        targetPinyin = "dàoshì",
        targetTranslation = "justru / sebenarnya",
        correctAnswer = "justru / sebenarnya",
        audioToSpeak = "倒是",
        pictureOptions = listOf(
            PictureOption("u191_s4_p2_opt2_1", "justru / sebenarnya", "", R.drawable.art_edu_study, true),
            PictureOption("u191_s4_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u191_s4_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u191_s4_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u191_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u191_s4_p2_m3_1", "联想", "liánxiǎng", "mengasosiasikan / teringat"),
            MatchPairItem("u191_s4_p2_m3_2", "负面", "fùmiàn", "negatif / sisi buruk"),
            MatchPairItem("u191_s4_p2_m3_3", "倒是", "dàoshì", "justru / sebenarnya")
        )
    ),

    Exercise(
        id = "u191_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "negatif / sisi buruk",
        sentenceWithBlank = "负面 (________)",
        targetHanzi = "负面",
        targetPinyin = "fùmiàn",
        correctAnswer = "fumian",
        keyboardKeys = listOf("f", "u", "m", "i", "a", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "负面"
    ),

    Exercise(
        id = "u191_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "justru / sebenarnya",
        sentenceWithBlank = "倒是 (________)",
        targetHanzi = "倒是",
        targetPinyin = "dàoshì",
        correctAnswer = "daoshi",
        keyboardKeys = listOf("d", "a", "o", "s", "h", "i", "e", "u", "n", "g", "t", "l"),
        audioToSpeak = "倒是"
    ),

    Exercise(
        id = "u191_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 件 衣服 样式 倒是 挺 好看 的",
        targetPinyin = "Zhè jiàn yīfu yàngshì dàoshì tǐng hǎokàn de",
        targetTranslation = "Model baju ini sebenarnya cukup bagus.",
        correctAnswer = "Model baju ini sebenarnya cukup bagus.",
        audioToSpeak = "这件衣服样式倒是挺好看的",
        options = listOf(
            "Model baju ini sebenarnya cukup bagus.",
            "Musim kelulusan adalah puncak mahasiswa melamar kerja.",
            "Saat melamar kerja CV harus ditulis ringkas dan jelas.",
            "Melihat daun merah saya langsung teringat musim gugur."
        )
    ),

    Exercise(
        id = "u191_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "过度 熬夜 会 带来 很多 负面 影响",
        targetPinyin = "Guòdù áoyè huì dàilái hěnduō fùmiàn yǐngxiǎng",
        targetTranslation = "Begadang berlebihan membawa banyak dampak negatif.",
        correctAnswer = "Begadang berlebihan membawa banyak dampak negatif.",
        illustrationRes = 0,
        audioToSpeak = "过度熬夜会带来很多负面影响",
        options = listOf(
            "Begadang berlebihan membawa banyak dampak negatif.",
            "Tumbuhan di gurun memiliki daya hidup yang sangat kuat.",
            "Kita harus melindungi satwa liar.",
            "Anggrek di balkon itu mekar sangat harum."
        )
    ),

    Exercise(
        id = "u191_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Model baju ini sebenarnya cukup bagus.",
        targetHanzi = "这 件 衣服 样式 倒是 挺 好看 的",
        targetPinyin = "Zhè jiàn yīfu yàngshì dàoshì tǐng hǎokàn de",
        wordChips = listOf("这:Zhè", "件:jiàn", "衣服:yīfu", "样式:yàngshì", "倒是:dàoshì", "挺:tǐng", "好看:hǎokàn", "的:de"),
        correctAnswer = "这,件,衣服,样式,倒是,挺,好看,的",
        illustrationRes = 0,
        audioToSpeak = "这件衣服样式倒是挺好看的"
    ),

    Exercise(
        id = "u191_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Begadang berlebihan membawa banyak dampak negatif.",
        targetHanzi = "过度 熬夜 会 带来 很多 负面 影响",
        targetPinyin = "Guòdù áoyè huì dàilái hěnduō fùmiàn yǐngxiǎng",
        wordChips = listOf("过度:Guòdù", "熬夜:áoyè", "会:huì", "带来:dàilái", "很多:hěnduō", "负面:fùmiàn", "影响:yǐngxiǎng"),
        correctAnswer = "过度,熬夜,会,带来,很多,负面,影响",
        audioToSpeak = "过度熬夜会带来很多负面影响"
    )
)
