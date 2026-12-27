package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 12 - Stage 5: Nyonya & Mencari
 * Kosakata: 女士 (nǚshì), 找 (zhǎo)
 */

val bab12Stage5Part1Exercises = listOf(
    Exercise(
        id = "u12_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "女士",
        pinyinPrompt = "nǚshì",
        audioText = "女士",
        options = listOf(
            ExerciseOption(id = "u12_s5_p1_q1_o1", text = "Nyonya / Ibu", imageRes = R.drawable.art_fam_grandmother, isCorrect = true),
            ExerciseOption(id = "u12_s5_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s5_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s5_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "Nyonya / Ibu"
    ),
    Exercise(
        id = "u12_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "找",
        pinyinPrompt = "zhǎo",
        audioText = "找",
        options = listOf(
            ExerciseOption(id = "u12_s5_p1_q2_o1", text = "mencari", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u12_s5_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s5_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s5_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "mencari"
    ),
    Exercise(
        id = "u12_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u12_s5_p1_mp1", left = "女士", leftPinyin = "nǚshì", right = "Nyonya / Ibu"),
            MatchPair(id = "u12_s5_p1_mp2", left = "找", leftPinyin = "zhǎo", right = "mencari"),
            MatchPair(id = "u12_s5_p1_mp3", left = "工作", leftPinyin = "gōngzuò", right = "bekerja / pekerjaan"),
            MatchPair(id = "u12_s5_p1_mp4", left = "公司", leftPinyin = "gōngsī", right = "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "女士",
        pinyinPrompt = "nǚshì",
        audioText = "女士",
        targetWord = "女士",
        correctAnswer = "nvshi",
        keyboardKeys = listOf("n", "v", "s", "h", "i")
    ),
    Exercise(
        id = "u12_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "找",
        pinyinPrompt = "zhǎo",
        audioText = "找",
        targetWord = "找",
        correctAnswer = "zhao",
        keyboardKeys = listOf("z", "h", "a", "o")
    ),
    Exercise(
        id = "u12_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "陈 女士 请 进",
        pinyinPrompt = "Chén nǚshì qǐng jìn",
        audioText = "陈女士请进。",
        options = listOf(
            ExerciseOption(id = "u12_s5_p1_q6_o1", text = "Ibu Chen, silakan masuk.", isCorrect = true),
            ExerciseOption(id = "u12_s5_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s5_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s5_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Ibu Chen, silakan masuk."
    ),
    Exercise(
        id = "u12_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请问 你 找 谁",
        pinyinPrompt = "Qǐngwèn nǐ zhǎo shéi",
        audioText = "请问你找谁。",
        options = listOf(
            ExerciseOption(id = "u12_s5_p1_q7_o1", text = "Permisi, Anda mencari siapa?", isCorrect = true),
            ExerciseOption(id = "u12_s5_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s5_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s5_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Permisi, Anda mencari siapa?"
    ),
    Exercise(
        id = "u12_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Ibu Chen, silakan masuk.\" (arti 女士 = ________)",
        hanziPrompt = "陈 女士 请 进",
        pinyinPrompt = "Chén nǚshì qǐng jìn",
        audioText = "陈女士请进。",
        options = listOf(
            ExerciseOption(id = "u12_s5_p1_q8_o1", text = "Nyonya", isCorrect = true),
            ExerciseOption(id = "u12_s5_p1_q8_o2", text = "bekerja", isCorrect = false),
            ExerciseOption(id = "u12_s5_p1_q8_o3", text = "perusahaan", isCorrect = false),
            ExerciseOption(id = "u12_s5_p1_q8_o4", text = "berangkat kerja", isCorrect = false)
        ),
        correctAnswer = "Nyonya"
    ),
    Exercise(
        id = "u12_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Ibu Chen, silakan masuk.",
        audioText = "陈女士请进。",
        wordChips = listOf(
            WordChip(id = "u12_s5_p1_q9_c1", hanzi = "陈", pinyin = "Chén"),
            WordChip(id = "u12_s5_p1_q9_c2", hanzi = "女士", pinyin = "nǚshì"),
            WordChip(id = "u12_s5_p1_q9_c3", hanzi = "请", pinyin = "qǐng"),
            WordChip(id = "u12_s5_p1_q9_c4", hanzi = "进", pinyin = "jìn")
        ),
        correctOrder = listOf("陈", "女士", "请", "进"),
        correctAnswer = "陈女士请进"
    ),
    Exercise(
        id = "u12_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Permisi, Anda mencari siapa?",
        audioText = "请问你找谁。",
        wordChips = listOf(
            WordChip(id = "u12_s5_p1_q10_c1", hanzi = "请问", pinyin = "Qǐngwèn"),
            WordChip(id = "u12_s5_p1_q10_c2", hanzi = "你", pinyin = "nǐ"),
            WordChip(id = "u12_s5_p1_q10_c3", hanzi = "找", pinyin = "zhǎo"),
            WordChip(id = "u12_s5_p1_q10_c4", hanzi = "谁", pinyin = "shéi")
        ),
        correctOrder = listOf("请问", "你", "找", "谁"),
        correctAnswer = "请问你找谁"
    )
)

val bab12Stage5Part2Exercises = listOf(
    Exercise(
        id = "u12_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "女士",
        pinyinPrompt = "nǚshì",
        audioText = "女士",
        options = listOf(
            ExerciseOption(id = "u12_s5_p2_q1_o1", text = "Nyonya / Ibu", imageRes = R.drawable.art_fam_grandmother, isCorrect = true),
            ExerciseOption(id = "u12_s5_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s5_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s5_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "Nyonya / Ibu"
    ),
    Exercise(
        id = "u12_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "找",
        pinyinPrompt = "zhǎo",
        audioText = "找",
        options = listOf(
            ExerciseOption(id = "u12_s5_p2_q2_o1", text = "mencari", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u12_s5_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u12_s5_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u12_s5_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "mencari"
    ),
    Exercise(
        id = "u12_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u12_s5_p2_mp1", left = "女士", leftPinyin = "nǚshì", right = "Nyonya / Ibu"),
            MatchPair(id = "u12_s5_p2_mp2", left = "找", leftPinyin = "zhǎo", right = "mencari"),
            MatchPair(id = "u12_s5_p2_mp3", left = "工作", leftPinyin = "gōngzuò", right = "bekerja / pekerjaan"),
            MatchPair(id = "u12_s5_p2_mp4", left = "公司", leftPinyin = "gōngsī", right = "perusahaan / kantor")
        )
    ),
    Exercise(
        id = "u12_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "女士",
        pinyinPrompt = "nǚshì",
        audioText = "女士",
        targetWord = "女士",
        correctAnswer = "nvshi",
        keyboardKeys = listOf("n", "v", "s", "h", "i")
    ),
    Exercise(
        id = "u12_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "找",
        pinyinPrompt = "zhǎo",
        audioText = "找",
        targetWord = "找",
        correctAnswer = "zhao",
        keyboardKeys = listOf("z", "h", "a", "o")
    ),
    Exercise(
        id = "u12_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "张女士 是 我们 部门 的 经理",
        pinyinPrompt = "Zhāngnǚshì shì wǒmen bùmén de jīnglǐ",
        audioText = "张女士是我们部门的经理。",
        options = listOf(
            ExerciseOption(id = "u12_s5_p2_q6_o1", text = "Ibu Zhang adalah manajer departemen kami.", isCorrect = true),
            ExerciseOption(id = "u12_s5_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s5_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s5_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Ibu Zhang adalah manajer departemen kami."
    ),
    Exercise(
        id = "u12_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我正在 找 刚才 放在 桌上 的笔",
        pinyinPrompt = "Wǒzhèngzài zhǎo gāngcái fàngzài zhuōshàng debǐ",
        audioText = "我正在找刚才放在桌上的笔。",
        options = listOf(
            ExerciseOption(id = "u12_s5_p2_q7_o1", text = "Saya sedang mencari pena yang barusan ditaruh di meja.", isCorrect = true),
            ExerciseOption(id = "u12_s5_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u12_s5_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u12_s5_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya sedang mencari pena yang barusan ditaruh di meja."
    ),
    Exercise(
        id = "u12_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Ibu Zhang adalah manajer departemen kami.\" (arti 女士 = ________)",
        hanziPrompt = "张女士 是 我们 部门 的 经理",
        pinyinPrompt = "Zhāngnǚshì shì wǒmen bùmén de jīnglǐ",
        audioText = "张女士是我们部门的经理。",
        options = listOf(
            ExerciseOption(id = "u12_s5_p2_q8_o1", text = "Nyonya", isCorrect = true),
            ExerciseOption(id = "u12_s5_p2_q8_o2", text = "bekerja", isCorrect = false),
            ExerciseOption(id = "u12_s5_p2_q8_o3", text = "perusahaan", isCorrect = false),
            ExerciseOption(id = "u12_s5_p2_q8_o4", text = "berangkat kerja", isCorrect = false)
        ),
        correctAnswer = "Nyonya"
    ),
    Exercise(
        id = "u12_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Ibu Zhang adalah manajer departemen kami.",
        audioText = "张女士是我们部门的经理。",
        wordChips = listOf(
            WordChip(id = "u12_s5_p2_q9_c1", hanzi = "张女士", pinyin = "Zhāngnǚshì"),
            WordChip(id = "u12_s5_p2_q9_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u12_s5_p2_q9_c3", hanzi = "我们", pinyin = "wǒmen"),
            WordChip(id = "u12_s5_p2_q9_c4", hanzi = "部门", pinyin = "bùmén"),
            WordChip(id = "u12_s5_p2_q9_c5", hanzi = "的", pinyin = "de"),
            WordChip(id = "u12_s5_p2_q9_c6", hanzi = "经理", pinyin = "jīnglǐ")
        ),
        correctOrder = listOf("张女士", "是", "我们", "部门", "的", "经理"),
        correctAnswer = "张女士是我们部门的经理"
    ),
    Exercise(
        id = "u12_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Saya sedang mencari pena yang barusan ditaruh di meja.",
        audioText = "我正在找刚才放在桌上的笔。",
        wordChips = listOf(
            WordChip(id = "u12_s5_p2_q10_c1", hanzi = "我正在", pinyin = "Wǒzhèngzài"),
            WordChip(id = "u12_s5_p2_q10_c2", hanzi = "找", pinyin = "zhǎo"),
            WordChip(id = "u12_s5_p2_q10_c3", hanzi = "刚才", pinyin = "gāngcái"),
            WordChip(id = "u12_s5_p2_q10_c4", hanzi = "放在", pinyin = "fàngzài"),
            WordChip(id = "u12_s5_p2_q10_c5", hanzi = "桌上", pinyin = "zhuōshàng"),
            WordChip(id = "u12_s5_p2_q10_c6", hanzi = "的笔", pinyin = "debǐ")
        ),
        correctOrder = listOf("我正在", "找", "刚才", "放在", "桌上", "的笔"),
        correctAnswer = "我正在找刚才放在桌上的笔"
    )
)
