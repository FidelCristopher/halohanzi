package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 14 - Stage 5: Televisi & Film
 * Kosakata: 电视 (diànshì), 电影 (diànyǐng)
 */

val bab14Stage5Part1Exercises = listOf(
    Exercise(
        id = "u14_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "电视",
        pinyinPrompt = "diànshì",
        audioText = "电视",
        options = listOf(
            ExerciseOption(id = "u14_s5_p1_q1_o1", text = "televisi", imageRes = R.drawable.art_digi_camera, isCorrect = true),
            ExerciseOption(id = "u14_s5_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s5_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s5_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "televisi"
    ),
    Exercise(
        id = "u14_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "电影",
        pinyinPrompt = "diànyǐng",
        audioText = "电影",
        options = listOf(
            ExerciseOption(id = "u14_s5_p1_q2_o1", text = "film", imageRes = R.drawable.art_digi_camera, isCorrect = true),
            ExerciseOption(id = "u14_s5_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s5_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s5_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "film"
    ),
    Exercise(
        id = "u14_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u14_s5_p1_mp1", left = "电视", leftPinyin = "diànshì", right = "televisi"),
            MatchPair(id = "u14_s5_p1_mp2", left = "电影", leftPinyin = "diànyǐng", right = "film"),
            MatchPair(id = "u14_s5_p1_mp3", left = "喜欢", leftPinyin = "xǐhuan", right = "suka"),
            MatchPair(id = "u14_s5_p1_mp4", left = "爱", leftPinyin = "ài", right = "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "电视",
        pinyinPrompt = "diànshì",
        audioText = "电视",
        targetWord = "电视",
        correctAnswer = "dianshi",
        keyboardKeys = listOf("d", "i", "a", "n", "s", "h", "i")
    ),
    Exercise(
        id = "u14_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "电影",
        pinyinPrompt = "diànyǐng",
        audioText = "电影",
        targetWord = "电影",
        correctAnswer = "dianying",
        keyboardKeys = listOf("d", "i", "a", "n", "y", "i", "n", "g")
    ),
    Exercise(
        id = "u14_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "晚饭 后 看 一会儿 电视",
        pinyinPrompt = "Wǎnfàn hòu kàn yíhuìr diànshì",
        audioText = "晚饭后看一会儿电视。",
        options = listOf(
            ExerciseOption(id = "u14_s5_p1_q6_o1", text = "Setelah makan malam menonton TV sebentar.", isCorrect = true),
            ExerciseOption(id = "u14_s5_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s5_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s5_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Setelah makan malam menonton TV sebentar."
    ),
    Exercise(
        id = "u14_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "今晚 我们 看 电影 吧",
        pinyinPrompt = "Jīnwǎn wǒmen kàn diànyǐng ba",
        audioText = "今晚我们看电影吧。",
        options = listOf(
            ExerciseOption(id = "u14_s5_p1_q7_o1", text = "Malam ini yuk kita nonton film.", isCorrect = true),
            ExerciseOption(id = "u14_s5_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s5_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s5_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Malam ini yuk kita nonton film."
    ),
    Exercise(
        id = "u14_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Setelah makan malam menonton TV sebentar.\" (arti 电视 = ________)",
        hanziPrompt = "晚饭 后 看 一会儿 电视",
        pinyinPrompt = "Wǎnfàn hòu kàn yíhuìr diànshì",
        audioText = "晚饭后看一会儿电视。",
        options = listOf(
            ExerciseOption(id = "u14_s5_p1_q8_o1", text = "televisi", isCorrect = true),
            ExerciseOption(id = "u14_s5_p1_q8_o2", text = "suka", isCorrect = false),
            ExerciseOption(id = "u14_s5_p1_q8_o3", text = "cinta", isCorrect = false),
            ExerciseOption(id = "u14_s5_p1_q8_o4", text = "bermain", isCorrect = false)
        ),
        correctAnswer = "televisi"
    ),
    Exercise(
        id = "u14_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Setelah makan malam menonton TV sebentar.",
        audioText = "晚饭后看一会儿电视。",
        wordChips = listOf(
            WordChip(id = "u14_s5_p1_q9_c1", hanzi = "晚饭", pinyin = "Wǎnfàn"),
            WordChip(id = "u14_s5_p1_q9_c2", hanzi = "后", pinyin = "hòu"),
            WordChip(id = "u14_s5_p1_q9_c3", hanzi = "看", pinyin = "kàn"),
            WordChip(id = "u14_s5_p1_q9_c4", hanzi = "一会儿", pinyin = "yíhuìr"),
            WordChip(id = "u14_s5_p1_q9_c5", hanzi = "电视", pinyin = "diànshì")
        ),
        correctOrder = listOf("晚饭", "后", "看", "一会儿", "电视"),
        correctAnswer = "晚饭后看一会儿电视"
    ),
    Exercise(
        id = "u14_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Malam ini yuk kita nonton film.",
        audioText = "今晚我们看电影吧。",
        wordChips = listOf(
            WordChip(id = "u14_s5_p1_q10_c1", hanzi = "今晚", pinyin = "Jīnwǎn"),
            WordChip(id = "u14_s5_p1_q10_c2", hanzi = "我们", pinyin = "wǒmen"),
            WordChip(id = "u14_s5_p1_q10_c3", hanzi = "看", pinyin = "kàn"),
            WordChip(id = "u14_s5_p1_q10_c4", hanzi = "电影", pinyin = "diànyǐng"),
            WordChip(id = "u14_s5_p1_q10_c5", hanzi = "吧", pinyin = "ba")
        ),
        correctOrder = listOf("今晚", "我们", "看", "电影", "吧"),
        correctAnswer = "今晚我们看电影吧"
    )
)

val bab14Stage5Part2Exercises = listOf(
    Exercise(
        id = "u14_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "电视",
        pinyinPrompt = "diànshì",
        audioText = "电视",
        options = listOf(
            ExerciseOption(id = "u14_s5_p2_q1_o1", text = "televisi", imageRes = R.drawable.art_digi_camera, isCorrect = true),
            ExerciseOption(id = "u14_s5_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s5_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s5_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "televisi"
    ),
    Exercise(
        id = "u14_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "电影",
        pinyinPrompt = "diànyǐng",
        audioText = "电影",
        options = listOf(
            ExerciseOption(id = "u14_s5_p2_q2_o1", text = "film", imageRes = R.drawable.art_digi_camera, isCorrect = true),
            ExerciseOption(id = "u14_s5_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s5_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s5_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "film"
    ),
    Exercise(
        id = "u14_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u14_s5_p2_mp1", left = "电视", leftPinyin = "diànshì", right = "televisi"),
            MatchPair(id = "u14_s5_p2_mp2", left = "电影", leftPinyin = "diànyǐng", right = "film"),
            MatchPair(id = "u14_s5_p2_mp3", left = "喜欢", leftPinyin = "xǐhuan", right = "suka"),
            MatchPair(id = "u14_s5_p2_mp4", left = "爱", leftPinyin = "ài", right = "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "电视",
        pinyinPrompt = "diànshì",
        audioText = "电视",
        targetWord = "电视",
        correctAnswer = "dianshi",
        keyboardKeys = listOf("d", "i", "a", "n", "s", "h", "i")
    ),
    Exercise(
        id = "u14_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "电影",
        pinyinPrompt = "diànyǐng",
        audioText = "电影",
        targetWord = "电影",
        correctAnswer = "dianying",
        keyboardKeys = listOf("d", "i", "a", "n", "y", "i", "n", "g")
    ),
    Exercise(
        id = "u14_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "爸爸 晚上 喜欢在 客厅看 体育 电视",
        pinyinPrompt = "Bàba wǎnshang xǐhuanzài kètīngkàn tǐyù diànshì",
        audioText = "爸爸晚上喜欢在客厅看体育电视。",
        options = listOf(
            ExerciseOption(id = "u14_s5_p2_q6_o1", text = "Ayah malam hari suka menonton acara olahraga di TV ruang tamu.", isCorrect = true),
            ExerciseOption(id = "u14_s5_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s5_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s5_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Ayah malam hari suka menonton acara olahraga di TV ruang tamu."
    ),
    Exercise(
        id = "u14_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这部新 电影 的 故事 非常 感人",
        pinyinPrompt = "Zhèbùxīn diànyǐng de gùshi fēicháng gǎnrén",
        audioText = "这部新电影的故事非常感人。",
        options = listOf(
            ExerciseOption(id = "u14_s5_p2_q7_o1", text = "Cerita film baru ini sangat menyentuh hati.", isCorrect = true),
            ExerciseOption(id = "u14_s5_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s5_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s5_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Cerita film baru ini sangat menyentuh hati."
    ),
    Exercise(
        id = "u14_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Ayah malam hari suka menonton acara olahraga di TV ruang tamu.\" (arti 电视 = ________)",
        hanziPrompt = "爸爸 晚上 喜欢在 客厅看 体育 电视",
        pinyinPrompt = "Bàba wǎnshang xǐhuanzài kètīngkàn tǐyù diànshì",
        audioText = "爸爸晚上喜欢在客厅看体育电视。",
        options = listOf(
            ExerciseOption(id = "u14_s5_p2_q8_o1", text = "televisi", isCorrect = true),
            ExerciseOption(id = "u14_s5_p2_q8_o2", text = "suka", isCorrect = false),
            ExerciseOption(id = "u14_s5_p2_q8_o3", text = "cinta", isCorrect = false),
            ExerciseOption(id = "u14_s5_p2_q8_o4", text = "bermain", isCorrect = false)
        ),
        correctAnswer = "televisi"
    ),
    Exercise(
        id = "u14_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Ayah malam hari suka menonton acara olahraga di TV ruang tamu.",
        audioText = "爸爸晚上喜欢在客厅看体育电视。",
        wordChips = listOf(
            WordChip(id = "u14_s5_p2_q9_c1", hanzi = "爸爸", pinyin = "Bàba"),
            WordChip(id = "u14_s5_p2_q9_c2", hanzi = "晚上", pinyin = "wǎnshang"),
            WordChip(id = "u14_s5_p2_q9_c3", hanzi = "喜欢在", pinyin = "xǐhuanzài"),
            WordChip(id = "u14_s5_p2_q9_c4", hanzi = "客厅看", pinyin = "kètīngkàn"),
            WordChip(id = "u14_s5_p2_q9_c5", hanzi = "体育", pinyin = "tǐyù"),
            WordChip(id = "u14_s5_p2_q9_c6", hanzi = "电视", pinyin = "diànshì")
        ),
        correctOrder = listOf("爸爸", "晚上", "喜欢在", "客厅看", "体育", "电视"),
        correctAnswer = "爸爸晚上喜欢在客厅看体育电视"
    ),
    Exercise(
        id = "u14_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Cerita film baru ini sangat menyentuh hati.",
        audioText = "这部新电影的故事非常感人。",
        wordChips = listOf(
            WordChip(id = "u14_s5_p2_q10_c1", hanzi = "这部新", pinyin = "Zhèbùxīn"),
            WordChip(id = "u14_s5_p2_q10_c2", hanzi = "电影", pinyin = "diànyǐng"),
            WordChip(id = "u14_s5_p2_q10_c3", hanzi = "的", pinyin = "de"),
            WordChip(id = "u14_s5_p2_q10_c4", hanzi = "故事", pinyin = "gùshi"),
            WordChip(id = "u14_s5_p2_q10_c5", hanzi = "非常", pinyin = "fēicháng"),
            WordChip(id = "u14_s5_p2_q10_c6", hanzi = "感人", pinyin = "gǎnrén")
        ),
        correctOrder = listOf("这部新", "电影", "的", "故事", "非常", "感人"),
        correctAnswer = "这部新电影的故事非常感人"
    )
)
