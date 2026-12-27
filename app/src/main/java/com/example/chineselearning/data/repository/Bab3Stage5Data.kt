package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 3 - Stage 5: Ratusan & Ribuan
 * Kosakata: 百 (bǎi), 千 (qiān)
 */

val bab3Stage5Part1Exercises = listOf(
    Exercise(
        id = "u3_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "百",
        pinyinPrompt = "bǎi",
        audioText = "百",
        options = listOf(
            ExerciseOption(id = "u3_s5_p1_q1_o1", text = "ratus", imageRes = R.drawable.art_cal_week_cycle, isCorrect = true),
            ExerciseOption(id = "u3_s5_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s5_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s5_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "ratus"
    ),
    Exercise(
        id = "u3_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "千",
        pinyinPrompt = "qiān",
        audioText = "千",
        options = listOf(
            ExerciseOption(id = "u3_s5_p1_q2_o1", text = "ribu", imageRes = R.drawable.art_fam_grandmother, isCorrect = true),
            ExerciseOption(id = "u3_s5_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s5_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s5_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "ribu"
    ),
    Exercise(
        id = "u3_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u3_s5_p1_mp1", left = "百", leftPinyin = "bǎi", right = "ratus"),
            MatchPair(id = "u3_s5_p1_mp2", left = "千", leftPinyin = "qiān", right = "ribu"),
            MatchPair(id = "u3_s5_p1_mp3", left = "一", leftPinyin = "yī", right = "satu"),
            MatchPair(id = "u3_s5_p1_mp4", left = "二", leftPinyin = "èr", right = "dua")
        )
    ),
    Exercise(
        id = "u3_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "百",
        pinyinPrompt = "bǎi",
        audioText = "百",
        targetWord = "百",
        correctAnswer = "bai",
        keyboardKeys = listOf("b", "a", "i")
    ),
    Exercise(
        id = "u3_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "千",
        pinyinPrompt = "qiān",
        audioText = "千",
        targetWord = "千",
        correctAnswer = "qian",
        keyboardKeys = listOf("q", "i", "a", "n")
    ),
    Exercise(
        id = "u3_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 件 一 百 块",
        pinyinPrompt = "Zhè jiàn yì bǎi kuài",
        audioText = "这件一百块。",
        options = listOf(
            ExerciseOption(id = "u3_s5_p1_q6_o1", text = "Baju ini seratus yuan.", isCorrect = true),
            ExerciseOption(id = "u3_s5_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s5_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s5_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Baju ini seratus yuan."
    ),
    Exercise(
        id = "u3_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 台 电脑 三 千",
        pinyinPrompt = "Zhè tái diànnǎo sān qiān",
        audioText = "这台电脑三千。",
        options = listOf(
            ExerciseOption(id = "u3_s5_p1_q7_o1", text = "Komputer ini tiga ribu.", isCorrect = true),
            ExerciseOption(id = "u3_s5_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s5_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s5_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Komputer ini tiga ribu."
    ),
    Exercise(
        id = "u3_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Baju ini seratus yuan.\" (arti 百 = ________)",
        hanziPrompt = "这 件 一 百 块",
        pinyinPrompt = "Zhè jiàn yì bǎi kuài",
        audioText = "这件一百块。",
        options = listOf(
            ExerciseOption(id = "u3_s5_p1_q8_o1", text = "ratus", isCorrect = true),
            ExerciseOption(id = "u3_s5_p1_q8_o2", text = "satu", isCorrect = false),
            ExerciseOption(id = "u3_s5_p1_q8_o3", text = "dua", isCorrect = false),
            ExerciseOption(id = "u3_s5_p1_q8_o4", text = "tiga", isCorrect = false)
        ),
        correctAnswer = "ratus"
    ),
    Exercise(
        id = "u3_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Baju ini seratus yuan.",
        audioText = "这件一百块。",
        wordChips = listOf(
            WordChip(id = "u3_s5_p1_q9_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u3_s5_p1_q9_c2", hanzi = "件", pinyin = "jiàn"),
            WordChip(id = "u3_s5_p1_q9_c3", hanzi = "一", pinyin = "yì"),
            WordChip(id = "u3_s5_p1_q9_c4", hanzi = "百", pinyin = "bǎi"),
            WordChip(id = "u3_s5_p1_q9_c5", hanzi = "块", pinyin = "kuài")
        ),
        correctOrder = listOf("这", "件", "一", "百", "块"),
        correctAnswer = "这件一百块"
    ),
    Exercise(
        id = "u3_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Komputer ini tiga ribu.",
        audioText = "这台电脑三千。",
        wordChips = listOf(
            WordChip(id = "u3_s5_p1_q10_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u3_s5_p1_q10_c2", hanzi = "台", pinyin = "tái"),
            WordChip(id = "u3_s5_p1_q10_c3", hanzi = "电脑", pinyin = "diànnǎo"),
            WordChip(id = "u3_s5_p1_q10_c4", hanzi = "三", pinyin = "sān"),
            WordChip(id = "u3_s5_p1_q10_c5", hanzi = "千", pinyin = "qiān")
        ),
        correctOrder = listOf("这", "台", "电脑", "三", "千"),
        correctAnswer = "这台电脑三千"
    )
)

val bab3Stage5Part2Exercises = listOf(
    Exercise(
        id = "u3_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "百",
        pinyinPrompt = "bǎi",
        audioText = "百",
        options = listOf(
            ExerciseOption(id = "u3_s5_p2_q1_o1", text = "ratus", imageRes = R.drawable.art_edu_study, isCorrect = true),
            ExerciseOption(id = "u3_s5_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s5_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s5_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "ratus"
    ),
    Exercise(
        id = "u3_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "千",
        pinyinPrompt = "qiān",
        audioText = "千",
        options = listOf(
            ExerciseOption(id = "u3_s5_p2_q2_o1", text = "ribu", imageRes = R.drawable.art_fam_grandmother, isCorrect = true),
            ExerciseOption(id = "u3_s5_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s5_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s5_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "ribu"
    ),
    Exercise(
        id = "u3_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u3_s5_p2_mp1", left = "百", leftPinyin = "bǎi", right = "ratus"),
            MatchPair(id = "u3_s5_p2_mp2", left = "千", leftPinyin = "qiān", right = "ribu"),
            MatchPair(id = "u3_s5_p2_mp3", left = "一", leftPinyin = "yī", right = "satu"),
            MatchPair(id = "u3_s5_p2_mp4", left = "二", leftPinyin = "èr", right = "dua")
        )
    ),
    Exercise(
        id = "u3_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "百",
        pinyinPrompt = "bǎi",
        audioText = "百",
        targetWord = "百",
        correctAnswer = "bai",
        keyboardKeys = listOf("b", "a", "i")
    ),
    Exercise(
        id = "u3_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "千",
        pinyinPrompt = "qiān",
        audioText = "千",
        targetWord = "千",
        correctAnswer = "qian",
        keyboardKeys = listOf("q", "i", "a", "n")
    ),
    Exercise(
        id = "u3_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这双 运动鞋 只卖 两 百 块",
        pinyinPrompt = "Zhèshuāng yùndòngxié zhǐmài liǎng bǎi kuài",
        audioText = "这双运动鞋只卖两百块。",
        options = listOf(
            ExerciseOption(id = "u3_s5_p2_q6_o1", text = "Sepatu olahraga ini hanya dijual dua ratus yuan.", isCorrect = true),
            ExerciseOption(id = "u3_s5_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s5_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s5_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sepatu olahraga ini hanya dijual dua ratus yuan."
    ),
    Exercise(
        id = "u3_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我们 学校 有两 千 名 学生",
        pinyinPrompt = "Wǒmen xuéxiào yǒuliǎng qiān míng xuéshēng",
        audioText = "我们学校有两千名学生。",
        options = listOf(
            ExerciseOption(id = "u3_s5_p2_q7_o1", text = "Sekolah kami memiliki dua ribu siswa.", isCorrect = true),
            ExerciseOption(id = "u3_s5_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s5_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s5_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sekolah kami memiliki dua ribu siswa."
    ),
    Exercise(
        id = "u3_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Sepatu olahraga ini hanya dijual dua ratus yuan.\" (arti 百 = ________)",
        hanziPrompt = "这双 运动鞋 只卖 两 百 块",
        pinyinPrompt = "Zhèshuāng yùndòngxié zhǐmài liǎng bǎi kuài",
        audioText = "这双运动鞋只卖两百块。",
        options = listOf(
            ExerciseOption(id = "u3_s5_p2_q8_o1", text = "ratus", isCorrect = true),
            ExerciseOption(id = "u3_s5_p2_q8_o2", text = "satu", isCorrect = false),
            ExerciseOption(id = "u3_s5_p2_q8_o3", text = "dua", isCorrect = false),
            ExerciseOption(id = "u3_s5_p2_q8_o4", text = "tiga", isCorrect = false)
        ),
        correctAnswer = "ratus"
    ),
    Exercise(
        id = "u3_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Sepatu olahraga ini hanya dijual dua ratus yuan.",
        audioText = "这双运动鞋只卖两百块。",
        wordChips = listOf(
            WordChip(id = "u3_s5_p2_q9_c1", hanzi = "这双", pinyin = "Zhèshuāng"),
            WordChip(id = "u3_s5_p2_q9_c2", hanzi = "运动鞋", pinyin = "yùndòngxié"),
            WordChip(id = "u3_s5_p2_q9_c3", hanzi = "只卖", pinyin = "zhǐmài"),
            WordChip(id = "u3_s5_p2_q9_c4", hanzi = "两", pinyin = "liǎng"),
            WordChip(id = "u3_s5_p2_q9_c5", hanzi = "百", pinyin = "bǎi"),
            WordChip(id = "u3_s5_p2_q9_c6", hanzi = "块", pinyin = "kuài")
        ),
        correctOrder = listOf("这双", "运动鞋", "只卖", "两", "百", "块"),
        correctAnswer = "这双运动鞋只卖两百块"
    ),
    Exercise(
        id = "u3_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Sekolah kami memiliki dua ribu siswa.",
        audioText = "我们学校有两千名学生。",
        wordChips = listOf(
            WordChip(id = "u3_s5_p2_q10_c1", hanzi = "我们", pinyin = "Wǒmen"),
            WordChip(id = "u3_s5_p2_q10_c2", hanzi = "学校", pinyin = "xuéxiào"),
            WordChip(id = "u3_s5_p2_q10_c3", hanzi = "有两", pinyin = "yǒuliǎng"),
            WordChip(id = "u3_s5_p2_q10_c4", hanzi = "千", pinyin = "qiān"),
            WordChip(id = "u3_s5_p2_q10_c5", hanzi = "名", pinyin = "míng"),
            WordChip(id = "u3_s5_p2_q10_c6", hanzi = "学生", pinyin = "xuéshēng")
        ),
        correctOrder = listOf("我们", "学校", "有两", "千", "名", "学生"),
        correctAnswer = "我们学校有两千名学生"
    )
)
