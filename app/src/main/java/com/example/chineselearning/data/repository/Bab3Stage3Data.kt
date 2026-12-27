package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 3 - Stage 3: Angka 5 & Kata Satuan
 * Kosakata: 五 (wǔ), 个 (gè)
 */

val bab3Stage3Part1Exercises = listOf(
    Exercise(
        id = "u3_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "五",
        pinyinPrompt = "wǔ",
        audioText = "五",
        options = listOf(
            ExerciseOption(id = "u3_s3_p1_q1_o1", text = "lima", imageRes = R.drawable.art_work_clipboard, isCorrect = true),
            ExerciseOption(id = "u3_s3_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s3_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s3_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "lima"
    ),
    Exercise(
        id = "u3_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "个",
        pinyinPrompt = "gè",
        audioText = "个",
        options = listOf(
            ExerciseOption(id = "u3_s3_p1_q2_o1", text = "buah / orang (kata satuan)", imageRes = R.drawable.art_food_cake, isCorrect = true),
            ExerciseOption(id = "u3_s3_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s3_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s3_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "buah / orang (kata satuan)"
    ),
    Exercise(
        id = "u3_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u3_s3_p1_mp1", left = "五", leftPinyin = "wǔ", right = "lima"),
            MatchPair(id = "u3_s3_p1_mp2", left = "个", leftPinyin = "gè", right = "buah / orang (kata satuan)"),
            MatchPair(id = "u3_s3_p1_mp3", left = "一", leftPinyin = "yī", right = "satu"),
            MatchPair(id = "u3_s3_p1_mp4", left = "二", leftPinyin = "èr", right = "dua")
        )
    ),
    Exercise(
        id = "u3_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "五",
        pinyinPrompt = "wǔ",
        audioText = "五",
        targetWord = "五",
        correctAnswer = "wu",
        keyboardKeys = listOf("w", "u")
    ),
    Exercise(
        id = "u3_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "个",
        pinyinPrompt = "gè",
        audioText = "个",
        targetWord = "个",
        correctAnswer = "ge",
        keyboardKeys = listOf("g", "e")
    ),
    Exercise(
        id = "u3_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 买 五 个",
        pinyinPrompt = "Wǒ mǎi wǔ gè",
        audioText = "我买五个。",
        options = listOf(
            ExerciseOption(id = "u3_s3_p1_q6_o1", text = "Saya beli lima buah.", isCorrect = true),
            ExerciseOption(id = "u3_s3_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s3_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s3_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saya beli lima buah."
    ),
    Exercise(
        id = "u3_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "他 是 一 个 好人",
        pinyinPrompt = "Tā shì yí gè hǎorén",
        audioText = "他是一个好人。",
        options = listOf(
            ExerciseOption(id = "u3_s3_p1_q7_o1", text = "Dia adalah orang yang baik.", isCorrect = true),
            ExerciseOption(id = "u3_s3_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s3_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s3_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Dia adalah orang yang baik."
    ),
    Exercise(
        id = "u3_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saya beli lima buah.\" (arti 五 = ________)",
        hanziPrompt = "我 买 五 个",
        pinyinPrompt = "Wǒ mǎi wǔ gè",
        audioText = "我买五个。",
        options = listOf(
            ExerciseOption(id = "u3_s3_p1_q8_o1", text = "lima", isCorrect = true),
            ExerciseOption(id = "u3_s3_p1_q8_o2", text = "satu", isCorrect = false),
            ExerciseOption(id = "u3_s3_p1_q8_o3", text = "dua", isCorrect = false),
            ExerciseOption(id = "u3_s3_p1_q8_o4", text = "tiga", isCorrect = false)
        ),
        correctAnswer = "lima"
    ),
    Exercise(
        id = "u3_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saya beli lima buah.",
        audioText = "我买五个。",
        wordChips = listOf(
            WordChip(id = "u3_s3_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u3_s3_p1_q9_c2", hanzi = "买", pinyin = "mǎi"),
            WordChip(id = "u3_s3_p1_q9_c3", hanzi = "五", pinyin = "wǔ"),
            WordChip(id = "u3_s3_p1_q9_c4", hanzi = "个", pinyin = "gè")
        ),
        correctOrder = listOf("我", "买", "五", "个"),
        correctAnswer = "我买五个"
    ),
    Exercise(
        id = "u3_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Dia adalah orang yang baik.",
        audioText = "他是一个好人。",
        wordChips = listOf(
            WordChip(id = "u3_s3_p1_q10_c1", hanzi = "他", pinyin = "Tā"),
            WordChip(id = "u3_s3_p1_q10_c2", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u3_s3_p1_q10_c3", hanzi = "一", pinyin = "yí"),
            WordChip(id = "u3_s3_p1_q10_c4", hanzi = "个", pinyin = "gè"),
            WordChip(id = "u3_s3_p1_q10_c5", hanzi = "好人", pinyin = "hǎorén")
        ),
        correctOrder = listOf("他", "是", "一", "个", "好人"),
        correctAnswer = "他是一个好人"
    )
)

val bab3Stage3Part2Exercises = listOf(
    Exercise(
        id = "u3_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "五",
        pinyinPrompt = "wǔ",
        audioText = "五",
        options = listOf(
            ExerciseOption(id = "u3_s3_p2_q1_o1", text = "lima", imageRes = R.drawable.art_tour_travel, isCorrect = true),
            ExerciseOption(id = "u3_s3_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s3_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s3_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "lima"
    ),
    Exercise(
        id = "u3_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "个",
        pinyinPrompt = "gè",
        audioText = "个",
        options = listOf(
            ExerciseOption(id = "u3_s3_p2_q2_o1", text = "buah / orang (kata satuan)", imageRes = R.drawable.art_food_cake, isCorrect = true),
            ExerciseOption(id = "u3_s3_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u3_s3_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u3_s3_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "buah / orang (kata satuan)"
    ),
    Exercise(
        id = "u3_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u3_s3_p2_mp1", left = "五", leftPinyin = "wǔ", right = "lima"),
            MatchPair(id = "u3_s3_p2_mp2", left = "个", leftPinyin = "gè", right = "buah / orang (kata satuan)"),
            MatchPair(id = "u3_s3_p2_mp3", left = "一", leftPinyin = "yī", right = "satu"),
            MatchPair(id = "u3_s3_p2_mp4", left = "二", leftPinyin = "èr", right = "dua")
        )
    ),
    Exercise(
        id = "u3_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "五",
        pinyinPrompt = "wǔ",
        audioText = "五",
        targetWord = "五",
        correctAnswer = "wu",
        keyboardKeys = listOf("w", "u")
    ),
    Exercise(
        id = "u3_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "个",
        pinyinPrompt = "gè",
        audioText = "个",
        targetWord = "个",
        correctAnswer = "ge",
        keyboardKeys = listOf("g", "e")
    ),
    Exercise(
        id = "u3_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "请帮 我 拿 五 个 苹果",
        pinyinPrompt = "Qǐngbāng wǒ ná wǔ gè píngguǒ",
        audioText = "请帮我拿五个苹果。",
        options = listOf(
            ExerciseOption(id = "u3_s3_p2_q6_o1", text = "Tolong ambilkan saya lima buah apel.", isCorrect = true),
            ExerciseOption(id = "u3_s3_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s3_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s3_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Tolong ambilkan saya lima buah apel."
    ),
    Exercise(
        id = "u3_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我们 宿舍 一共 住着 五个 人",
        pinyinPrompt = "Wǒmen sùshè yígòng zhùzhe wǔgè rén",
        audioText = "我们宿舍一共住着五个人。",
        options = listOf(
            ExerciseOption(id = "u3_s3_p2_q7_o1", text = "Di asrama kami total tinggal lima orang.", isCorrect = true),
            ExerciseOption(id = "u3_s3_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u3_s3_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u3_s3_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di asrama kami total tinggal lima orang."
    ),
    Exercise(
        id = "u3_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Tolong ambilkan saya lima buah apel.\" (arti 五 = ________)",
        hanziPrompt = "请帮 我 拿 五 个 苹果",
        pinyinPrompt = "Qǐngbāng wǒ ná wǔ gè píngguǒ",
        audioText = "请帮我拿五个苹果。",
        options = listOf(
            ExerciseOption(id = "u3_s3_p2_q8_o1", text = "lima", isCorrect = true),
            ExerciseOption(id = "u3_s3_p2_q8_o2", text = "satu", isCorrect = false),
            ExerciseOption(id = "u3_s3_p2_q8_o3", text = "dua", isCorrect = false),
            ExerciseOption(id = "u3_s3_p2_q8_o4", text = "tiga", isCorrect = false)
        ),
        correctAnswer = "lima"
    ),
    Exercise(
        id = "u3_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Tolong ambilkan saya lima buah apel.",
        audioText = "请帮我拿五个苹果。",
        wordChips = listOf(
            WordChip(id = "u3_s3_p2_q9_c1", hanzi = "请帮", pinyin = "Qǐngbāng"),
            WordChip(id = "u3_s3_p2_q9_c2", hanzi = "我", pinyin = "wǒ"),
            WordChip(id = "u3_s3_p2_q9_c3", hanzi = "拿", pinyin = "ná"),
            WordChip(id = "u3_s3_p2_q9_c4", hanzi = "五", pinyin = "wǔ"),
            WordChip(id = "u3_s3_p2_q9_c5", hanzi = "个", pinyin = "gè"),
            WordChip(id = "u3_s3_p2_q9_c6", hanzi = "苹果", pinyin = "píngguǒ")
        ),
        correctOrder = listOf("请帮", "我", "拿", "五", "个", "苹果"),
        correctAnswer = "请帮我拿五个苹果"
    ),
    Exercise(
        id = "u3_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Di asrama kami total tinggal lima orang.",
        audioText = "我们宿舍一共住着五个人。",
        wordChips = listOf(
            WordChip(id = "u3_s3_p2_q10_c1", hanzi = "我们", pinyin = "Wǒmen"),
            WordChip(id = "u3_s3_p2_q10_c2", hanzi = "宿舍", pinyin = "sùshè"),
            WordChip(id = "u3_s3_p2_q10_c3", hanzi = "一共", pinyin = "yígòng"),
            WordChip(id = "u3_s3_p2_q10_c4", hanzi = "住着", pinyin = "zhùzhe"),
            WordChip(id = "u3_s3_p2_q10_c5", hanzi = "五个", pinyin = "wǔgè"),
            WordChip(id = "u3_s3_p2_q10_c6", hanzi = "人", pinyin = "rén")
        ),
        correctOrder = listOf("我们", "宿舍", "一共", "住着", "五个", "人"),
        correctAnswer = "我们宿舍一共住着五个人"
    )
)
