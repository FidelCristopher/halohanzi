package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 15 - Stage 5: Terima Kasih & Sama-sama
 * Kosakata: 谢谢 (xièxie), 不客气 (bú kèqi)
 */

val bab15Stage5Part1Exercises = listOf(
    Exercise(
        id = "u15_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "谢谢",
        pinyinPrompt = "xièxie",
        audioText = "谢谢",
        options = listOf(
            ExerciseOption(id = "u15_s5_p1_q1_o1", text = "terima kasih", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u15_s5_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s5_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s5_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "terima kasih"
    ),
    Exercise(
        id = "u15_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "不客气",
        pinyinPrompt = "bú kèqi",
        audioText = "不客气",
        options = listOf(
            ExerciseOption(id = "u15_s5_p1_q2_o1", text = "sama-sama", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u15_s5_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s5_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s5_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sama-sama"
    ),
    Exercise(
        id = "u15_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u15_s5_p1_mp1", left = "谢谢", leftPinyin = "xièxie", right = "terima kasih"),
            MatchPair(id = "u15_s5_p1_mp2", left = "不客气", leftPinyin = "bú kèqi", right = "sama-sama"),
            MatchPair(id = "u15_s5_p1_mp3", left = "电话", leftPinyin = "diànhuà", right = "telepon"),
            MatchPair(id = "u15_s5_p1_mp4", left = "手机", leftPinyin = "shǒujī", right = "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "谢谢",
        pinyinPrompt = "xièxie",
        audioText = "谢谢",
        targetWord = "谢谢",
        correctAnswer = "xiexie",
        keyboardKeys = listOf("x", "i", "e", "x", "i", "e")
    ),
    Exercise(
        id = "u15_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "不客气",
        pinyinPrompt = "bú kèqi",
        audioText = "不客气",
        targetWord = "不客气",
        correctAnswer = "bukeqi",
        keyboardKeys = listOf("b", "u", "k", "e", "q", "i")
    ),
    Exercise(
        id = "u15_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "谢谢 你 帮 我 忙",
        pinyinPrompt = "Xièxie nǐ bāng wǒ máng",
        audioText = "谢谢你帮我忙。",
        options = listOf(
            ExerciseOption(id = "u15_s5_p1_q6_o1", text = "Terima kasih sudah membantu saya.", isCorrect = true),
            ExerciseOption(id = "u15_s5_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s5_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s5_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Terima kasih sudah membantu saya."
    ),
    Exercise(
        id = "u15_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "不客气 这 是 应该 的",
        pinyinPrompt = "Búkèqi zhè shì yīnggāi de",
        audioText = "不客气这是应该的。",
        options = listOf(
            ExerciseOption(id = "u15_s5_p1_q7_o1", text = "Sama-sama, sudah semestinya.", isCorrect = true),
            ExerciseOption(id = "u15_s5_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s5_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s5_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sama-sama, sudah semestinya."
    ),
    Exercise(
        id = "u15_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Terima kasih sudah membantu saya.\" (arti 谢谢 = ________)",
        hanziPrompt = "谢谢 你 帮 我 忙",
        pinyinPrompt = "Xièxie nǐ bāng wǒ máng",
        audioText = "谢谢你帮我忙。",
        options = listOf(
            ExerciseOption(id = "u15_s5_p1_q8_o1", text = "terima kasih", isCorrect = true),
            ExerciseOption(id = "u15_s5_p1_q8_o2", text = "telepon", isCorrect = false),
            ExerciseOption(id = "u15_s5_p1_q8_o3", text = "ponsel", isCorrect = false),
            ExerciseOption(id = "u15_s5_p1_q8_o4", text = "halo (saat menelepon)", isCorrect = false)
        ),
        correctAnswer = "terima kasih"
    ),
    Exercise(
        id = "u15_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Terima kasih sudah membantu saya.",
        audioText = "谢谢你帮我忙。",
        wordChips = listOf(
            WordChip(id = "u15_s5_p1_q9_c1", hanzi = "谢谢", pinyin = "Xièxie"),
            WordChip(id = "u15_s5_p1_q9_c2", hanzi = "你", pinyin = "nǐ"),
            WordChip(id = "u15_s5_p1_q9_c3", hanzi = "帮", pinyin = "bāng"),
            WordChip(id = "u15_s5_p1_q9_c4", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u15_s5_p1_q9_c5", hanzi = "忙", pinyin = "máng")
        ),
        correctOrder = listOf("谢谢", "你", "帮", "我", "忙"),
        correctAnswer = "谢谢你帮我忙"
    ),
    Exercise(
        id = "u15_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Sama-sama, sudah semestinya.",
        audioText = "不客气这是应该的。",
        wordChips = listOf(
            WordChip(id = "u15_s5_p1_q10_c1", hanzi = "不客气", pinyin = "Búkèqi"),
            WordChip(id = "u15_s5_p1_q10_c2", hanzi = "这", pinyin = "zhè"),
            WordChip(id = "u15_s5_p1_q10_c3", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u15_s5_p1_q10_c4", hanzi = "应该", pinyin = "yīnggāi"),
            WordChip(id = "u15_s5_p1_q10_c5", hanzi = "的", pinyin = "de")
        ),
        correctOrder = listOf("不客气", "这", "是", "应该", "的"),
        correctAnswer = "不客气这是应该的"
    )
)

val bab15Stage5Part2Exercises = listOf(
    Exercise(
        id = "u15_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "谢谢",
        pinyinPrompt = "xièxie",
        audioText = "谢谢",
        options = listOf(
            ExerciseOption(id = "u15_s5_p2_q1_o1", text = "terima kasih", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u15_s5_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s5_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s5_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "terima kasih"
    ),
    Exercise(
        id = "u15_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "不客气",
        pinyinPrompt = "bú kèqi",
        audioText = "不客气",
        options = listOf(
            ExerciseOption(id = "u15_s5_p2_q2_o1", text = "sama-sama", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u15_s5_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u15_s5_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u15_s5_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "sama-sama"
    ),
    Exercise(
        id = "u15_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u15_s5_p2_mp1", left = "谢谢", leftPinyin = "xièxie", right = "terima kasih"),
            MatchPair(id = "u15_s5_p2_mp2", left = "不客气", leftPinyin = "bú kèqi", right = "sama-sama"),
            MatchPair(id = "u15_s5_p2_mp3", left = "电话", leftPinyin = "diànhuà", right = "telepon"),
            MatchPair(id = "u15_s5_p2_mp4", left = "手机", leftPinyin = "shǒujī", right = "ponsel / HP")
        )
    ),
    Exercise(
        id = "u15_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "谢谢",
        pinyinPrompt = "xièxie",
        audioText = "谢谢",
        targetWord = "谢谢",
        correctAnswer = "xiexie",
        keyboardKeys = listOf("x", "i", "e", "x", "i", "e")
    ),
    Exercise(
        id = "u15_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "不客气",
        pinyinPrompt = "bú kèqi",
        audioText = "不客气",
        targetWord = "不客气",
        correctAnswer = "bukeqi",
        keyboardKeys = listOf("b", "u", "k", "e", "q", "i")
    ),
    Exercise(
        id = "u15_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "谢谢 你教我 这么 多 实用 中文",
        pinyinPrompt = "Xièxie nǐjiāowǒ zhème duō shíyòng Zhōngwén",
        audioText = "谢谢你教我这么多实用中文。",
        options = listOf(
            ExerciseOption(id = "u15_s5_p2_q6_o1", text = "Terima kasih sudah mengajari saya banyak Mandarin praktis.", isCorrect = true),
            ExerciseOption(id = "u15_s5_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s5_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s5_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Terima kasih sudah mengajari saya banyak Mandarin praktis."
    ),
    Exercise(
        id = "u15_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "不客气 有 需要 随时 告诉 我",
        pinyinPrompt = "Búkèqi yǒu xūyào suíshí gàosu wǒ",
        audioText = "不客气有需要随时告诉我。",
        options = listOf(
            ExerciseOption(id = "u15_s5_p2_q7_o1", text = "Sama-sama, kalau butuh apa-apa kabari saya kapan saja.", isCorrect = true),
            ExerciseOption(id = "u15_s5_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u15_s5_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u15_s5_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sama-sama, kalau butuh apa-apa kabari saya kapan saja."
    ),
    Exercise(
        id = "u15_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Terima kasih sudah mengajari saya banyak Mandarin praktis.\" (arti 谢谢 = ________)",
        hanziPrompt = "谢谢 你教我 这么 多 实用 中文",
        pinyinPrompt = "Xièxie nǐjiāowǒ zhème duō shíyòng Zhōngwén",
        audioText = "谢谢你教我这么多实用中文。",
        options = listOf(
            ExerciseOption(id = "u15_s5_p2_q8_o1", text = "terima kasih", isCorrect = true),
            ExerciseOption(id = "u15_s5_p2_q8_o2", text = "telepon", isCorrect = false),
            ExerciseOption(id = "u15_s5_p2_q8_o3", text = "ponsel", isCorrect = false),
            ExerciseOption(id = "u15_s5_p2_q8_o4", text = "halo (saat menelepon)", isCorrect = false)
        ),
        correctAnswer = "terima kasih"
    ),
    Exercise(
        id = "u15_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Terima kasih sudah mengajari saya banyak Mandarin praktis.",
        audioText = "谢谢你教我这么多实用中文。",
        wordChips = listOf(
            WordChip(id = "u15_s5_p2_q9_c1", hanzi = "谢谢", pinyin = "Xièxie"),
            WordChip(id = "u15_s5_p2_q9_c2", hanzi = "你教我", pinyin = "nǐjiāowǒ"),
            WordChip(id = "u15_s5_p2_q9_c3", hanzi = "这么", pinyin = "zhème"),
            WordChip(id = "u15_s5_p2_q9_c4", hanzi = "多", pinyin = "duō"),
            WordChip(id = "u15_s5_p2_q9_c5", hanzi = "实用", pinyin = "shíyòng"),
            WordChip(id = "u15_s5_p2_q9_c6", hanzi = "中文", pinyin = "Zhōngwén")
        ),
        correctOrder = listOf("谢谢", "你教我", "这么", "多", "实用", "中文"),
        correctAnswer = "谢谢你教我这么多实用中文"
    ),
    Exercise(
        id = "u15_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Sama-sama, kalau butuh apa-apa kabari saya kapan saja.",
        audioText = "不客气有需要随时告诉我。",
        wordChips = listOf(
            WordChip(id = "u15_s5_p2_q10_c1", hanzi = "不客气", pinyin = "Búkèqi"),
            WordChip(id = "u15_s5_p2_q10_c2", hanzi = "有", pinyin = "yǒu"),
            WordChip(id = "u15_s5_p2_q10_c3", hanzi = "需要", pinyin = "xūyào"),
            WordChip(id = "u15_s5_p2_q10_c4", hanzi = "随时", pinyin = "suíshí"),
            WordChip(id = "u15_s5_p2_q10_c5", hanzi = "告诉", pinyin = "gàosu"),
            WordChip(id = "u15_s5_p2_q10_c6", hanzi = "我", pinyin = "wǒ")
        ),
        correctOrder = listOf("不客气", "有", "需要", "随时", "告诉", "我"),
        correctAnswer = "不客气有需要随时告诉我"
    )
)
