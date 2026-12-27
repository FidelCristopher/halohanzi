package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 15 - Stage 2: Halo (Telepon) & Berbicara
 * Kosakata: 喂 (wèi), 说话 (shuōhuà)
 */

val bab15Stage2Part1Exercises = listOf(
    Exercise(
        id = "u15_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "喂",
        pinyinPrompt = "wèi",
        audioText = "喂",
        options = listOf(
            ExerciseOption(id = "u15_s2_p1_q1_o1", text = "halo (saat menelepon)", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u15_s2_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s2_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s2_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "halo (saat menelepon)"
    ),
    Exercise(
        id = "u15_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "说话",
        pinyinPrompt = "shuōhuà",
        audioText = "说话",
        options = listOf(
            ExerciseOption(id = "u15_s2_p1_q2_o1", text = "berbicara", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u15_s2_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s2_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s2_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "berbicara"
    ),
    Exercise(
        id = "u15_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u15_s2_p1_mp1", left = "喂", leftPinyin = "wèi", right = "halo (saat menelepon)"),
            MatchPair(id = "u15_s2_p1_mp2", left = "说话", leftPinyin = "shuōhuà", right = "berbicara"),
            MatchPair(id = "u15_s2_p1_mp3", left = "电话", leftPinyin = "diànhuà", right = "telepon"),
            MatchPair(id = "u15_s2_p1_mp4", left = "手机", leftPinyin = "shǒujī", right = "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "喂",
        pinyinPrompt = "wèi",
        audioText = "喂",
        targetWord = "喂",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i")
    ),
    Exercise(
        id = "u15_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "说话",
        pinyinPrompt = "shuōhuà",
        audioText = "说话",
        targetWord = "说话",
        correctAnswer = "shuohua",
        keyboardKeys = listOf("s", "h", "u", "o", "h", "u", "a")
    ),
    Exercise(
        id = "u15_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "喂 请问 您 是 哪位",
        pinyinPrompt = "Wèi qǐngwèn nín shì nǎwèi",
        audioText = "喂请问您是哪位。",
        options = listOf(
            ExerciseOption(id = "u15_s2_p1_q6_o1", text = "Halo, permisi ini dengan siapa?", isCorrect = true),
            ExerciseOption(id = "u15_s2_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s2_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s2_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Halo, permisi ini dengan siapa?"
    ),
    Exercise(
        id = "u15_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "他 说话 很 温柔",
        pinyinPrompt = "Tā shuōhuà hěn wēnróu",
        audioText = "他说话很温柔。",
        options = listOf(
            ExerciseOption(id = "u15_s2_p1_q7_o1", text = "Cara bicaranya sangat lembut.", isCorrect = true),
            ExerciseOption(id = "u15_s2_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s2_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s2_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Cara bicaranya sangat lembut."
    ),
    Exercise(
        id = "u15_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Halo, permisi ini dengan siapa?\" (arti 喂 = ________)",
        hanziPrompt = "喂 请问 您 是 哪位",
        pinyinPrompt = "Wèi qǐngwèn nín shì nǎwèi",
        audioText = "喂请问您是哪位。",
        options = listOf(
            ExerciseOption(id = "u15_s2_p1_q8_o1", text = "halo (saat menelepon)", isCorrect = true),
            ExerciseOption(id = "u15_s2_p1_q8_o2", text = "telepon", isCorrect = false),
            ExerciseOption(id = "u15_s2_p1_q8_o3", text = "ponsel", isCorrect = false),
            ExerciseOption(id = "u15_s2_p1_q8_o4", text = "berbicara", isCorrect = false)
        ),
        correctAnswer = "halo (saat menelepon)"
    ),
    Exercise(
        id = "u15_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Halo, permisi ini dengan siapa?",
        audioText = "喂请问您是哪位。",
        wordChips = listOf(
            WordChip(id = "u15_s2_p1_q9_c1", hanzi = "喂", pinyin = "Wèi"),
            WordChip(id = "u15_s2_p1_q9_c2", hanzi = "请问", pinyin = "qǐngwèn"),
            WordChip(id = "u15_s2_p1_q9_c3", hanzi = "您", pinyin = "nín"),
            WordChip(id = "u15_s2_p1_q9_c4", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u15_s2_p1_q9_c5", hanzi = "哪位", pinyin = "nǎwèi")
        ),
        correctOrder = listOf("喂", "请问", "您", "是", "哪位"),
        correctAnswer = "喂请问您是哪位"
    ),
    Exercise(
        id = "u15_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Cara bicaranya sangat lembut.",
        audioText = "他说话很温柔。",
        wordChips = listOf(
            WordChip(id = "u15_s2_p1_q10_c1", hanzi = "他", pinyin = "Tā"),
            WordChip(id = "u15_s2_p1_q10_c2", hanzi = "说话", pinyin = "shuōhuà"),
            WordChip(id = "u15_s2_p1_q10_c3", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u15_s2_p1_q10_c4", hanzi = "温柔", pinyin = "wēnróu")
        ),
        correctOrder = listOf("他", "说话", "很", "温柔"),
        correctAnswer = "他说话很温柔"
    )
)

val bab15Stage2Part2Exercises = listOf(
    Exercise(
        id = "u15_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "喂",
        pinyinPrompt = "wèi",
        audioText = "喂",
        options = listOf(
            ExerciseOption(id = "u15_s2_p2_q1_o1", text = "halo (saat menelepon)", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u15_s2_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s2_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s2_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "halo (saat menelepon)"
    ),
    Exercise(
        id = "u15_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "说话",
        pinyinPrompt = "shuōhuà",
        audioText = "说话",
        options = listOf(
            ExerciseOption(id = "u15_s2_p2_q2_o1", text = "berbicara", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u15_s2_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s2_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s2_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "berbicara"
    ),
    Exercise(
        id = "u15_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u15_s2_p2_mp1", left = "喂", leftPinyin = "wèi", right = "halo (saat menelepon)"),
            MatchPair(id = "u15_s2_p2_mp2", left = "说话", leftPinyin = "shuōhuà", right = "berbicara"),
            MatchPair(id = "u15_s2_p2_mp3", left = "电话", leftPinyin = "diànhuà", right = "telepon"),
            MatchPair(id = "u15_s2_p2_mp4", left = "手机", leftPinyin = "shǒujī", right = "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "喂",
        pinyinPrompt = "wèi",
        audioText = "喂",
        targetWord = "喂",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i")
    ),
    Exercise(
        id = "u15_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "说话",
        pinyinPrompt = "shuōhuà",
        audioText = "说话",
        targetWord = "说话",
        correctAnswer = "shuohua",
        keyboardKeys = listOf("s", "h", "u", "o", "h", "u", "a")
    ),
    Exercise(
        id = "u15_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "喂你好 现在 方便 接 电话 吗",
        pinyinPrompt = "Wèinǐhǎo xiànzài fāngbiàn jiē diànhuà ma",
        audioText = "喂你好现在方便接电话吗。",
        options = listOf(
            ExerciseOption(id = "u15_s2_p2_q6_o1", text = "Halo, apakah sekarang sedang sempat angkat telepon?", isCorrect = true),
            ExerciseOption(id = "u15_s2_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s2_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s2_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Halo, apakah sekarang sedang sempat angkat telepon?"
    ),
    Exercise(
        id = "u15_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "图书馆 里请 小声 说话别 吵着 别人",
        pinyinPrompt = "Túshūguǎn lǐqǐng xiǎoshēng shuōhuàbié chǎozhe biérén",
        audioText = "图书馆里请小声说话别吵着别人。",
        options = listOf(
            ExerciseOption(id = "u15_s2_p2_q7_o1", text = "Di perpustakaan harap bicara pelan agar tidak mengganggu orang lain.", isCorrect = true),
            ExerciseOption(id = "u15_s2_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s2_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s2_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di perpustakaan harap bicara pelan agar tidak mengganggu orang lain."
    ),
    Exercise(
        id = "u15_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Halo, apakah sekarang sedang sempat angkat telepon?\" (arti 喂 = ________)",
        hanziPrompt = "喂你好 现在 方便 接 电话 吗",
        pinyinPrompt = "Wèinǐhǎo xiànzài fāngbiàn jiē diànhuà ma",
        audioText = "喂你好现在方便接电话吗。",
        options = listOf(
            ExerciseOption(id = "u15_s2_p2_q8_o1", text = "halo (saat menelepon)", isCorrect = true),
            ExerciseOption(id = "u15_s2_p2_q8_o2", text = "telepon", isCorrect = false),
            ExerciseOption(id = "u15_s2_p2_q8_o3", text = "ponsel", isCorrect = false),
            ExerciseOption(id = "u15_s2_p2_q8_o4", text = "berbicara", isCorrect = false)
        ),
        correctAnswer = "halo (saat menelepon)"
    ),
    Exercise(
        id = "u15_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Halo, apakah sekarang sedang sempat angkat telepon?",
        audioText = "喂你好现在方便接电话吗。",
        wordChips = listOf(
            WordChip(id = "u15_s2_p2_q9_c1", hanzi = "喂你好", pinyin = "Wèinǐhǎo"),
            WordChip(id = "u15_s2_p2_q9_c2", hanzi = "现在", pinyin = "xiànzài"),
            WordChip(id = "u15_s2_p2_q9_c3", hanzi = "方便", pinyin = "fāngbiàn"),
            WordChip(id = "u15_s2_p2_q9_c4", hanzi = "接", pinyin = "jiē"),
            WordChip(id = "u15_s2_p2_q9_c5", hanzi = "电话", pinyin = "diànhuà"),
            WordChip(id = "u15_s2_p2_q9_c6", hanzi = "吗", pinyin = "ma")
        ),
        correctOrder = listOf("喂你好", "现在", "方便", "接", "电话", "吗"),
        correctAnswer = "喂你好现在方便接电话吗"
    ),
    Exercise(
        id = "u15_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Di perpustakaan harap bicara pelan agar tidak mengganggu orang lain.",
        audioText = "图书馆里请小声说话别吵着别人。",
        wordChips = listOf(
            WordChip(id = "u15_s2_p2_q10_c1", hanzi = "图书馆", pinyin = "Túshūguǎn"),
            WordChip(id = "u15_s2_p2_q10_c2", hanzi = "里请", pinyin = "lǐqǐng"),
            WordChip(id = "u15_s2_p2_q10_c3", hanzi = "小声", pinyin = "xiǎoshēng"),
            WordChip(id = "u15_s2_p2_q10_c4", hanzi = "说话别", pinyin = "shuōhuàbié"),
            WordChip(id = "u15_s2_p2_q10_c5", hanzi = "吵着", pinyin = "chǎozhe"),
            WordChip(id = "u15_s2_p2_q10_c6", hanzi = "别人", pinyin = "biérén")
        ),
        correctOrder = listOf("图书馆", "里请", "小声", "说话别", "吵着", "别人"),
        correctAnswer = "图书馆里请小声说话别吵着别人"
    )
)
