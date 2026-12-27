package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 14 - Stage 4: Menyanyi & Merdu
 * Kosakata: 唱 (chàng), 好听 (hǎotīng)
 */

val bab14Stage4Part1Exercises = listOf(
    Exercise(
        id = "u14_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "唱",
        pinyinPrompt = "chàng",
        audioText = "唱",
        options = listOf(
            ExerciseOption(id = "u14_s4_p1_q1_o1", text = "menyanyi", imageRes = R.drawable.art_digi_music_sing, isCorrect = true),
            ExerciseOption(id = "u14_s4_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s4_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s4_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "menyanyi"
    ),
    Exercise(
        id = "u14_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "好听",
        pinyinPrompt = "hǎotīng",
        audioText = "好听",
        options = listOf(
            ExerciseOption(id = "u14_s4_p1_q2_o1", text = "enak didengar / merdu", imageRes = R.drawable.art_action_eat, isCorrect = true),
            ExerciseOption(id = "u14_s4_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s4_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s4_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "enak didengar / merdu"
    ),
    Exercise(
        id = "u14_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u14_s4_p1_mp1", left = "唱", leftPinyin = "chàng", right = "menyanyi"),
            MatchPair(id = "u14_s4_p1_mp2", left = "好听", leftPinyin = "hǎotīng", right = "enak didengar / merdu"),
            MatchPair(id = "u14_s4_p1_mp3", left = "喜欢", leftPinyin = "xǐhuan", right = "suka"),
            MatchPair(id = "u14_s4_p1_mp4", left = "爱", leftPinyin = "ài", right = "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "唱",
        pinyinPrompt = "chàng",
        audioText = "唱",
        targetWord = "唱",
        correctAnswer = "chang",
        keyboardKeys = listOf("c", "h", "a", "n", "g")
    ),
    Exercise(
        id = "u14_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "好听",
        pinyinPrompt = "hǎotīng",
        audioText = "好听",
        targetWord = "好听",
        correctAnswer = "haoting",
        keyboardKeys = listOf("h", "a", "o", "t", "i", "n", "g")
    ),
    Exercise(
        id = "u14_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "她 唱 得 真 好",
        pinyinPrompt = "Tā chàng de zhēn hǎo",
        audioText = "她唱得真好。",
        options = listOf(
            ExerciseOption(id = "u14_s4_p1_q6_o1", text = "Dia menyanyi dengan sangat bagus.", isCorrect = true),
            ExerciseOption(id = "u14_s4_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s4_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s4_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Dia menyanyi dengan sangat bagus."
    ),
    Exercise(
        id = "u14_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 首 歌 真 好听",
        pinyinPrompt = "Zhè shǒu gē zhēn hǎotīng",
        audioText = "这首歌真好听。",
        options = listOf(
            ExerciseOption(id = "u14_s4_p1_q7_o1", text = "Lagu ini benar-benar enak didengar.", isCorrect = true),
            ExerciseOption(id = "u14_s4_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s4_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s4_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Lagu ini benar-benar enak didengar."
    ),
    Exercise(
        id = "u14_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Dia menyanyi dengan sangat bagus.\" (arti 唱 = ________)",
        hanziPrompt = "她 唱 得 真 好",
        pinyinPrompt = "Tā chàng de zhēn hǎo",
        audioText = "她唱得真好。",
        options = listOf(
            ExerciseOption(id = "u14_s4_p1_q8_o1", text = "menyanyi", isCorrect = true),
            ExerciseOption(id = "u14_s4_p1_q8_o2", text = "suka", isCorrect = false),
            ExerciseOption(id = "u14_s4_p1_q8_o3", text = "cinta", isCorrect = false),
            ExerciseOption(id = "u14_s4_p1_q8_o4", text = "bermain", isCorrect = false)
        ),
        correctAnswer = "menyanyi"
    ),
    Exercise(
        id = "u14_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Dia menyanyi dengan sangat bagus.",
        audioText = "她唱得真好。",
        wordChips = listOf(
            WordChip(id = "u14_s4_p1_q9_c1", hanzi = "她", pinyin = "Tā"),
            WordChip(id = "u14_s4_p1_q9_c2", hanzi = "唱", pinyin = "chàng"),
            WordChip(id = "u14_s4_p1_q9_c3", hanzi = "得", pinyin = "de"),
            WordChip(id = "u14_s4_p1_q9_c4", hanzi = "真", pinyin = "zhēn"),
            WordChip(id = "u14_s4_p1_q9_c5", hanzi = "好", pinyin = "hǎo")
        ),
        correctOrder = listOf("她", "唱", "得", "真", "好"),
        correctAnswer = "她唱得真好"
    ),
    Exercise(
        id = "u14_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Lagu ini benar-benar enak didengar.",
        audioText = "这首歌真好听。",
        wordChips = listOf(
            WordChip(id = "u14_s4_p1_q10_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u14_s4_p1_q10_c2", hanzi = "首", pinyin = "shǒu"),
            WordChip(id = "u14_s4_p1_q10_c3", hanzi = "歌", pinyin = "gē"),
            WordChip(id = "u14_s4_p1_q10_c4", hanzi = "真", pinyin = "zhēn"),
            WordChip(id = "u14_s4_p1_q10_c5", hanzi = "好听", pinyin = "hǎotīng")
        ),
        correctOrder = listOf("这", "首", "歌", "真", "好听"),
        correctAnswer = "这首歌真好听"
    )
)

val bab14Stage4Part2Exercises = listOf(
    Exercise(
        id = "u14_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "唱",
        pinyinPrompt = "chàng",
        audioText = "唱",
        options = listOf(
            ExerciseOption(id = "u14_s4_p2_q1_o1", text = "menyanyi", imageRes = R.drawable.art_digi_music_sing, isCorrect = true),
            ExerciseOption(id = "u14_s4_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s4_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s4_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "menyanyi"
    ),
    Exercise(
        id = "u14_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "好听",
        pinyinPrompt = "hǎotīng",
        audioText = "好听",
        options = listOf(
            ExerciseOption(id = "u14_s4_p2_q2_o1", text = "enak didengar / merdu", imageRes = R.drawable.art_action_eat, isCorrect = true),
            ExerciseOption(id = "u14_s4_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s4_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s4_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "enak didengar / merdu"
    ),
    Exercise(
        id = "u14_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u14_s4_p2_mp1", left = "唱", leftPinyin = "chàng", right = "menyanyi"),
            MatchPair(id = "u14_s4_p2_mp2", left = "好听", leftPinyin = "hǎotīng", right = "enak didengar / merdu"),
            MatchPair(id = "u14_s4_p2_mp3", left = "喜欢", leftPinyin = "xǐhuan", right = "suka"),
            MatchPair(id = "u14_s4_p2_mp4", left = "爱", leftPinyin = "ài", right = "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "唱",
        pinyinPrompt = "chàng",
        audioText = "唱",
        targetWord = "唱",
        correctAnswer = "chang",
        keyboardKeys = listOf("c", "h", "a", "n", "g")
    ),
    Exercise(
        id = "u14_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "好听",
        pinyinPrompt = "hǎotīng",
        audioText = "好听",
        targetWord = "好听",
        correctAnswer = "haoting",
        keyboardKeys = listOf("h", "a", "o", "t", "i", "n", "g")
    ),
    Exercise(
        id = "u14_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "姐姐 不仅 会弹 钢琴 还很 会唱歌",
        pinyinPrompt = "Jiějie bùjǐn huìtán gāngqín háihěn huìchànggē",
        audioText = "姐姐不仅会弹钢琴还很会唱歌。",
        options = listOf(
            ExerciseOption(id = "u14_s4_p2_q6_o1", text = "Kakak tidak hanya bisa main piano, juga pandai menyanyi.", isCorrect = true),
            ExerciseOption(id = "u14_s4_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s4_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s4_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kakak tidak hanya bisa main piano, juga pandai menyanyi."
    ),
    Exercise(
        id = "u14_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "窗外 小鸟的 叫声 非常 清脆 好听",
        pinyinPrompt = "Chuāngwài xiǎoniǎode jiàoshēng fēicháng qīngcuì hǎotīng",
        audioText = "窗外小鸟的叫声非常清脆好听。",
        options = listOf(
            ExerciseOption(id = "u14_s4_p2_q7_o1", text = "Kicau burung di luar jendela sangat nyaring dan merdu.", isCorrect = true),
            ExerciseOption(id = "u14_s4_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s4_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s4_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Kicau burung di luar jendela sangat nyaring dan merdu."
    ),
    Exercise(
        id = "u14_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Kakak tidak hanya bisa main piano, juga pandai menyanyi.\" (arti 唱 = ________)",
        hanziPrompt = "姐姐 不仅 会弹 钢琴 还很 会唱歌",
        pinyinPrompt = "Jiějie bùjǐn huìtán gāngqín háihěn huìchànggē",
        audioText = "姐姐不仅会弹钢琴还很会唱歌。",
        options = listOf(
            ExerciseOption(id = "u14_s4_p2_q8_o1", text = "menyanyi", isCorrect = true),
            ExerciseOption(id = "u14_s4_p2_q8_o2", text = "suka", isCorrect = false),
            ExerciseOption(id = "u14_s4_p2_q8_o3", text = "cinta", isCorrect = false),
            ExerciseOption(id = "u14_s4_p2_q8_o4", text = "bermain", isCorrect = false)
        ),
        correctAnswer = "menyanyi"
    ),
    Exercise(
        id = "u14_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Kakak tidak hanya bisa main piano, juga pandai menyanyi.",
        audioText = "姐姐不仅会弹钢琴还很会唱歌。",
        wordChips = listOf(
            WordChip(id = "u14_s4_p2_q9_c1", hanzi = "姐姐", pinyin = "Jiějie"),
            WordChip(id = "u14_s4_p2_q9_c2", hanzi = "不仅", pinyin = "bùjǐn"),
            WordChip(id = "u14_s4_p2_q9_c3", hanzi = "会弹", pinyin = "huìtán"),
            WordChip(id = "u14_s4_p2_q9_c4", hanzi = "钢琴", pinyin = "gāngqín"),
            WordChip(id = "u14_s4_p2_q9_c5", hanzi = "还很", pinyin = "háihěn"),
            WordChip(id = "u14_s4_p2_q9_c6", hanzi = "会唱歌", pinyin = "huìchànggē")
        ),
        correctOrder = listOf("姐姐", "不仅", "会弹", "钢琴", "还很", "会唱歌"),
        correctAnswer = "姐姐不仅会弹钢琴还很会唱歌"
    ),
    Exercise(
        id = "u14_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Kicau burung di luar jendela sangat nyaring dan merdu.",
        audioText = "窗外小鸟的叫声非常清脆好听。",
        wordChips = listOf(
            WordChip(id = "u14_s4_p2_q10_c1", hanzi = "窗外", pinyin = "Chuāngwài"),
            WordChip(id = "u14_s4_p2_q10_c2", hanzi = "小鸟的", pinyin = "xiǎoniǎode"),
            WordChip(id = "u14_s4_p2_q10_c3", hanzi = "叫声", pinyin = "jiàoshēng"),
            WordChip(id = "u14_s4_p2_q10_c4", hanzi = "非常", pinyin = "fēicháng"),
            WordChip(id = "u14_s4_p2_q10_c5", hanzi = "清脆", pinyin = "qīngcuì"),
            WordChip(id = "u14_s4_p2_q10_c6", hanzi = "好听", pinyin = "hǎotīng")
        ),
        correctOrder = listOf("窗外", "小鸟的", "叫声", "非常", "清脆", "好听"),
        correctAnswer = "窗外小鸟的叫声非常清脆好听"
    )
)
