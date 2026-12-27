package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 14 - Stage 8: Ekor (Satuan) & Cantik
 * Kosakata: 只 (zhī), 漂亮 (piàoliang)
 */

val bab14Stage8Part1Exercises = listOf(
    Exercise(
        id = "u14_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "只",
        pinyinPrompt = "zhī",
        audioText = "只",
        options = listOf(
            ExerciseOption(id = "u14_s8_p1_q1_o1", text = "ekor (kata satuan hewan)", imageRes = R.drawable.art_nature_bird, isCorrect = true),
            ExerciseOption(id = "u14_s8_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s8_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s8_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "ekor (kata satuan hewan)"
    ),
    Exercise(
        id = "u14_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "漂亮",
        pinyinPrompt = "piàoliang",
        audioText = "漂亮",
        options = listOf(
            ExerciseOption(id = "u14_s8_p1_q2_o1", text = "cantik / indah", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u14_s8_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s8_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s8_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "cantik / indah"
    ),
    Exercise(
        id = "u14_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u14_s8_p1_mp1", left = "只", leftPinyin = "zhī", right = "ekor (kata satuan hewan)"),
            MatchPair(id = "u14_s8_p1_mp2", left = "漂亮", leftPinyin = "piàoliang", right = "cantik / indah"),
            MatchPair(id = "u14_s8_p1_mp3", left = "喜欢", leftPinyin = "xǐhuan", right = "suka"),
            MatchPair(id = "u14_s8_p1_mp4", left = "爱", leftPinyin = "ài", right = "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "只",
        pinyinPrompt = "zhī",
        audioText = "只",
        targetWord = "只",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i")
    ),
    Exercise(
        id = "u14_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "漂亮",
        pinyinPrompt = "piàoliang",
        audioText = "漂亮",
        targetWord = "漂亮",
        correctAnswer = "piaoliang",
        keyboardKeys = listOf("p", "i", "a", "o", "l", "i", "a", "n", "g")
    ),
    Exercise(
        id = "u14_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "树上 有 两 只 小鸟",
        pinyinPrompt = "Shùshàng yǒu liǎng zhī xiǎoniǎo",
        audioText = "树上有两只小鸟。",
        options = listOf(
            ExerciseOption(id = "u14_s8_p1_q6_o1", text = "Di atas pohon ada dua ekor burung kecil.", isCorrect = true),
            ExerciseOption(id = "u14_s8_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s8_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s8_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di atas pohon ada dua ekor burung kecil."
    ),
    Exercise(
        id = "u14_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "这 朵 花 真 漂亮",
        pinyinPrompt = "Zhè duǒ huā zhēn piàoliang",
        audioText = "这朵花真漂亮。",
        options = listOf(
            ExerciseOption(id = "u14_s8_p1_q7_o1", text = "Bunga ini benar-benar indah.", isCorrect = true),
            ExerciseOption(id = "u14_s8_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s8_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s8_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Bunga ini benar-benar indah."
    ),
    Exercise(
        id = "u14_s8_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Di atas pohon ada dua ekor burung kecil.\" (arti 只 = ________)",
        hanziPrompt = "树上 有 两 只 小鸟",
        pinyinPrompt = "Shùshàng yǒu liǎng zhī xiǎoniǎo",
        audioText = "树上有两只小鸟。",
        options = listOf(
            ExerciseOption(id = "u14_s8_p1_q8_o1", text = "ekor (kata satuan hewan)", isCorrect = true),
            ExerciseOption(id = "u14_s8_p1_q8_o2", text = "suka", isCorrect = false),
            ExerciseOption(id = "u14_s8_p1_q8_o3", text = "cinta", isCorrect = false),
            ExerciseOption(id = "u14_s8_p1_q8_o4", text = "bermain", isCorrect = false)
        ),
        correctAnswer = "ekor (kata satuan hewan)"
    ),
    Exercise(
        id = "u14_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Di atas pohon ada dua ekor burung kecil.",
        audioText = "树上有两只小鸟。",
        wordChips = listOf(
            WordChip(id = "u14_s8_p1_q9_c1", hanzi = "树上", pinyin = "Shùshàng"),
            WordChip(id = "u14_s8_p1_q9_c2", hanzi = "有", pinyin = "yǒu"),
            WordChip(id = "u14_s8_p1_q9_c3", hanzi = "两", pinyin = "liǎng"),
            WordChip(id = "u14_s8_p1_q9_c4", hanzi = "只", pinyin = "zhī"),
            WordChip(id = "u14_s8_p1_q9_c5", hanzi = "小鸟", pinyin = "xiǎoniǎo")
        ),
        correctOrder = listOf("树上", "有", "两", "只", "小鸟"),
        correctAnswer = "树上有两只小鸟"
    ),
    Exercise(
        id = "u14_s8_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Bunga ini benar-benar indah.",
        audioText = "这朵花真漂亮。",
        wordChips = listOf(
            WordChip(id = "u14_s8_p1_q10_c1", hanzi = "这", pinyin = "Zhè"),
            WordChip(id = "u14_s8_p1_q10_c2", hanzi = "朵", pinyin = "duǒ"),
            WordChip(id = "u14_s8_p1_q10_c3", hanzi = "花", pinyin = "huā"),
            WordChip(id = "u14_s8_p1_q10_c4", hanzi = "真", pinyin = "zhēn"),
            WordChip(id = "u14_s8_p1_q10_c5", hanzi = "漂亮", pinyin = "piàoliang")
        ),
        correctOrder = listOf("这", "朵", "花", "真", "漂亮"),
        correctAnswer = "这朵花真漂亮"
    )
)

val bab14Stage8Part2Exercises = listOf(
    Exercise(
        id = "u14_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "只",
        pinyinPrompt = "zhī",
        audioText = "只",
        options = listOf(
            ExerciseOption(id = "u14_s8_p2_q1_o1", text = "ekor (kata satuan hewan)", imageRes = R.drawable.art_nature_bird, isCorrect = true),
            ExerciseOption(id = "u14_s8_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s8_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s8_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "ekor (kata satuan hewan)"
    ),
    Exercise(
        id = "u14_s8_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "漂亮",
        pinyinPrompt = "piàoliang",
        audioText = "漂亮",
        options = listOf(
            ExerciseOption(id = "u14_s8_p2_q2_o1", text = "cantik / indah", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u14_s8_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u14_s8_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u14_s8_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "cantik / indah"
    ),
    Exercise(
        id = "u14_s8_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u14_s8_p2_mp1", left = "只", leftPinyin = "zhī", right = "ekor (kata satuan hewan)"),
            MatchPair(id = "u14_s8_p2_mp2", left = "漂亮", leftPinyin = "piàoliang", right = "cantik / indah"),
            MatchPair(id = "u14_s8_p2_mp3", left = "喜欢", leftPinyin = "xǐhuan", right = "suka"),
            MatchPair(id = "u14_s8_p2_mp4", left = "爱", leftPinyin = "ài", right = "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s8_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "只",
        pinyinPrompt = "zhī",
        audioText = "只",
        targetWord = "只",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i")
    ),
    Exercise(
        id = "u14_s8_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "漂亮",
        pinyinPrompt = "piàoliang",
        audioText = "漂亮",
        targetWord = "漂亮",
        correctAnswer = "piaoliang",
        keyboardKeys = listOf("p", "i", "a", "o", "l", "i", "a", "n", "g")
    ),
    Exercise(
        id = "u14_s8_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "邻居 家养 了一只 聪明 的 小狗",
        pinyinPrompt = "Línjū jiāyǎng leyìzhī cōngming de xiǎogǒu",
        audioText = "邻居家养了一只聪明的小狗。",
        options = listOf(
            ExerciseOption(id = "u14_s8_p2_q6_o1", text = "Tetangga memelihara seekor anak anjing yang pintar.", isCorrect = true),
            ExerciseOption(id = "u14_s8_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s8_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s8_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tetangga memelihara seekor anak anjing yang pintar."
    ),
    Exercise(
        id = "u14_s8_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "公园里的 湖面 晚上 灯光 非常 漂亮",
        pinyinPrompt = "Gōngyuánlǐde húmiàn wǎnshang dēngguāng fēicháng piàoliang",
        audioText = "公园里的湖面晚上灯光非常漂亮。",
        options = listOf(
            ExerciseOption(id = "u14_s8_p2_q7_o1", text = "Permukaan danau di taman sangat indah dengan lampu malam.", isCorrect = true),
            ExerciseOption(id = "u14_s8_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u14_s8_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u14_s8_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Permukaan danau di taman sangat indah dengan lampu malam."
    ),
    Exercise(
        id = "u14_s8_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Tetangga memelihara seekor anak anjing yang pintar.\" (arti 只 = ________)",
        hanziPrompt = "邻居 家养 了一只 聪明 的 小狗",
        pinyinPrompt = "Línjū jiāyǎng leyìzhī cōngming de xiǎogǒu",
        audioText = "邻居家养了一只聪明的小狗。",
        options = listOf(
            ExerciseOption(id = "u14_s8_p2_q8_o1", text = "ekor (kata satuan hewan)", isCorrect = true),
            ExerciseOption(id = "u14_s8_p2_q8_o2", text = "suka", isCorrect = false),
            ExerciseOption(id = "u14_s8_p2_q8_o3", text = "cinta", isCorrect = false),
            ExerciseOption(id = "u14_s8_p2_q8_o4", text = "bermain", isCorrect = false)
        ),
        correctAnswer = "ekor (kata satuan hewan)"
    ),
    Exercise(
        id = "u14_s8_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Tetangga memelihara seekor anak anjing yang pintar.",
        audioText = "邻居家养了一只聪明的小狗。",
        wordChips = listOf(
            WordChip(id = "u14_s8_p2_q9_c1", hanzi = "邻居", pinyin = "Línjū"),
            WordChip(id = "u14_s8_p2_q9_c2", hanzi = "家养", pinyin = "jiāyǎng"),
            WordChip(id = "u14_s8_p2_q9_c3", hanzi = "了一只", pinyin = "leyìzhī"),
            WordChip(id = "u14_s8_p2_q9_c4", hanzi = "聪明", pinyin = "cōngming"),
            WordChip(id = "u14_s8_p2_q9_c5", hanzi = "的", pinyin = "de"),
            WordChip(id = "u14_s8_p2_q9_c6", hanzi = "小狗", pinyin = "xiǎogǒu")
        ),
        correctOrder = listOf("邻居", "家养", "了一只", "聪明", "的", "小狗"),
        correctAnswer = "邻居家养了一只聪明的小狗"
    ),
    Exercise(
        id = "u14_s8_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Permukaan danau di taman sangat indah dengan lampu malam.",
        audioText = "公园里的湖面晚上灯光非常漂亮。",
        wordChips = listOf(
            WordChip(id = "u14_s8_p2_q10_c1", hanzi = "公园里的", pinyin = "Gōngyuánlǐde"),
            WordChip(id = "u14_s8_p2_q10_c2", hanzi = "湖面", pinyin = "húmiàn"),
            WordChip(id = "u14_s8_p2_q10_c3", hanzi = "晚上", pinyin = "wǎnshang"),
            WordChip(id = "u14_s8_p2_q10_c4", hanzi = "灯光", pinyin = "dēngguāng"),
            WordChip(id = "u14_s8_p2_q10_c5", hanzi = "非常", pinyin = "fēicháng"),
            WordChip(id = "u14_s8_p2_q10_c6", hanzi = "漂亮", pinyin = "piàoliang")
        ),
        correctOrder = listOf("公园里的", "湖面", "晚上", "灯光", "非常", "漂亮"),
        correctAnswer = "公园里的湖面晚上灯光非常漂亮"
    )
)
