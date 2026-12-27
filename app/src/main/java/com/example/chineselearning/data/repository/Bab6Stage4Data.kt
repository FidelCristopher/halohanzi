package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 6 - Stage 4: Putra & Putri
 * Kosakata: 儿子 (érzi), 女儿 (nǚ'ér)
 */

val bab6Stage4Part1Exercises = listOf(
    Exercise(
        id = "u6_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "儿子",
        pinyinPrompt = "érzi",
        audioText = "儿子",
        options = listOf(
            ExerciseOption(id = "u6_s4_p1_q1_o1", text = "anak laki-laki / putra", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u6_s4_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s4_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s4_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "anak laki-laki / putra"
    ),
    Exercise(
        id = "u6_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "女儿",
        pinyinPrompt = "nǚ'ér",
        audioText = "女儿",
        options = listOf(
            ExerciseOption(id = "u6_s4_p1_q2_o1", text = "anak perempuan / putri", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u6_s4_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s4_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s4_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "anak perempuan / putri"
    ),
    Exercise(
        id = "u6_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u6_s4_p1_mp1", left = "儿子", leftPinyin = "érzi", right = "anak laki-laki / putra"),
            MatchPair(id = "u6_s4_p1_mp2", left = "女儿", leftPinyin = "nǚ'ér", right = "anak perempuan / putri"),
            MatchPair(id = "u6_s4_p1_mp3", left = "爸爸", leftPinyin = "bàba", right = "ayah"),
            MatchPair(id = "u6_s4_p1_mp4", left = "妈妈", leftPinyin = "māma", right = "ibu")
        )
    ),
    Exercise(
        id = "u6_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "儿子",
        pinyinPrompt = "érzi",
        audioText = "儿子",
        targetWord = "儿子",
        correctAnswer = "erzi",
        keyboardKeys = listOf("e", "r", "z", "i")
    ),
    Exercise(
        id = "u6_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "女儿",
        pinyinPrompt = "nǚ'ér",
        audioText = "女儿",
        targetWord = "女儿",
        correctAnswer = "nver",
        keyboardKeys = listOf("n", "v", "e", "r")
    ),
    Exercise(
        id = "u6_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "她 儿子 很 聪明",
        pinyinPrompt = "Tā érzi hěn cōngming",
        audioText = "她儿子很聪明。",
        options = listOf(
            ExerciseOption(id = "u6_s4_p1_q6_o1", text = "Putranya sangat pintar.", isCorrect = true),
            ExerciseOption(id = "u6_s4_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s4_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s4_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Putranya sangat pintar."
    ),
    Exercise(
        id = "u6_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "王 老师 有 个 女儿",
        pinyinPrompt = "Wáng lǎoshī yǒu gè nǚ'ér",
        audioText = "王老师有个女儿。",
        options = listOf(
            ExerciseOption(id = "u6_s4_p1_q7_o1", text = "Guru Wang punya seorang putri.", isCorrect = true),
            ExerciseOption(id = "u6_s4_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s4_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s4_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Guru Wang punya seorang putri."
    ),
    Exercise(
        id = "u6_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Putranya sangat pintar.\" (arti 儿子 = ________)",
        hanziPrompt = "她 儿子 很 聪明",
        pinyinPrompt = "Tā érzi hěn cōngming",
        audioText = "她儿子很聪明。",
        options = listOf(
            ExerciseOption(id = "u6_s4_p1_q8_o1", text = "anak laki-laki", isCorrect = true),
            ExerciseOption(id = "u6_s4_p1_q8_o2", text = "ayah", isCorrect = false),
            ExerciseOption(id = "u6_s4_p1_q8_o3", text = "ibu", isCorrect = false),
            ExerciseOption(id = "u6_s4_p1_q8_o4", text = "kakak laki-laki", isCorrect = false)
        ),
        correctAnswer = "anak laki-laki"
    ),
    Exercise(
        id = "u6_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Putranya sangat pintar.",
        audioText = "她儿子很聪明。",
        wordChips = listOf(
            WordChip(id = "u6_s4_p1_q9_c1", hanzi = "她", pinyin = "Tā"),
            WordChip(id = "u6_s4_p1_q9_c2", hanzi = "儿子", pinyin = "érzi"),
            WordChip(id = "u6_s4_p1_q9_c3", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u6_s4_p1_q9_c4", hanzi = "聪明", pinyin = "cōngming")
        ),
        correctOrder = listOf("她", "儿子", "很", "聪明"),
        correctAnswer = "她儿子很聪明"
    ),
    Exercise(
        id = "u6_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Guru Wang punya seorang putri.",
        audioText = "王老师有个女儿。",
        wordChips = listOf(
            WordChip(id = "u6_s4_p1_q10_c1", hanzi = "王", pinyin = "Wáng"),
            WordChip(id = "u6_s4_p1_q10_c2", hanzi = "老师", pinyin = "lǎoshī"),
            WordChip(id = "u6_s4_p1_q10_c3", hanzi = "有", pinyin = "yǒu"),
            WordChip(id = "u6_s4_p1_q10_c4", hanzi = "个", pinyin = "gè"),
            WordChip(id = "u6_s4_p1_q10_c5", hanzi = "女儿", pinyin = "nǚ'ér")
        ),
        correctOrder = listOf("王", "老师", "有", "个", "女儿"),
        correctAnswer = "王老师有个女儿"
    )
)

val bab6Stage4Part2Exercises = listOf(
    Exercise(
        id = "u6_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "儿子",
        pinyinPrompt = "érzi",
        audioText = "儿子",
        options = listOf(
            ExerciseOption(id = "u6_s4_p2_q1_o1", text = "anak laki-laki / putra", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u6_s4_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s4_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s4_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "anak laki-laki / putra"
    ),
    Exercise(
        id = "u6_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "女儿",
        pinyinPrompt = "nǚ'ér",
        audioText = "女儿",
        options = listOf(
            ExerciseOption(id = "u6_s4_p2_q2_o1", text = "anak perempuan / putri", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u6_s4_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s4_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s4_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "anak perempuan / putri"
    ),
    Exercise(
        id = "u6_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u6_s4_p2_mp1", left = "儿子", leftPinyin = "érzi", right = "anak laki-laki / putra"),
            MatchPair(id = "u6_s4_p2_mp2", left = "女儿", leftPinyin = "nǚ'ér", right = "anak perempuan / putri"),
            MatchPair(id = "u6_s4_p2_mp3", left = "爸爸", leftPinyin = "bàba", right = "ayah"),
            MatchPair(id = "u6_s4_p2_mp4", left = "妈妈", leftPinyin = "māma", right = "ibu")
        )
    ),
    Exercise(
        id = "u6_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "儿子",
        pinyinPrompt = "érzi",
        audioText = "儿子",
        targetWord = "儿子",
        correctAnswer = "erzi",
        keyboardKeys = listOf("e", "r", "z", "i")
    ),
    Exercise(
        id = "u6_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "女儿",
        pinyinPrompt = "nǚ'ér",
        audioText = "女儿",
        targetWord = "女儿",
        correctAnswer = "nver",
        keyboardKeys = listOf("n", "v", "e", "r")
    ),
    Exercise(
        id = "u6_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "他 儿子 今年 刚上 大学 一年级",
        pinyinPrompt = "Tā érzi jīnnián gāngshàng dàxué yīniánjí",
        audioText = "他儿子今年刚上大学一年级。",
        options = listOf(
            ExerciseOption(id = "u6_s4_p2_q6_o1", text = "Putranya tahun ini baru masuk kuliah tingkat satu.", isCorrect = true),
            ExerciseOption(id = "u6_s4_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s4_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s4_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Putranya tahun ini baru masuk kuliah tingkat satu."
    ),
    Exercise(
        id = "u6_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "李阿姨 的 女儿 非常 喜欢 画画",
        pinyinPrompt = "Lǐāyí de nǚ'ér fēicháng xǐhuan huàhuà",
        audioText = "李阿姨的女儿非常喜欢画画。",
        options = listOf(
            ExerciseOption(id = "u6_s4_p2_q7_o1", text = "Putri Bibi Li sangat suka melukis.", isCorrect = true),
            ExerciseOption(id = "u6_s4_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s4_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s4_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Putri Bibi Li sangat suka melukis."
    ),
    Exercise(
        id = "u6_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Putranya tahun ini baru masuk kuliah tingkat satu.\" (arti 儿子 = ________)",
        hanziPrompt = "他 儿子 今年 刚上 大学 一年级",
        pinyinPrompt = "Tā érzi jīnnián gāngshàng dàxué yīniánjí",
        audioText = "他儿子今年刚上大学一年级。",
        options = listOf(
            ExerciseOption(id = "u6_s4_p2_q8_o1", text = "anak laki-laki", isCorrect = true),
            ExerciseOption(id = "u6_s4_p2_q8_o2", text = "ayah", isCorrect = false),
            ExerciseOption(id = "u6_s4_p2_q8_o3", text = "ibu", isCorrect = false),
            ExerciseOption(id = "u6_s4_p2_q8_o4", text = "kakak laki-laki", isCorrect = false)
        ),
        correctAnswer = "anak laki-laki"
    ),
    Exercise(
        id = "u6_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Putranya tahun ini baru masuk kuliah tingkat satu.",
        audioText = "他儿子今年刚上大学一年级。",
        wordChips = listOf(
            WordChip(id = "u6_s4_p2_q9_c1", hanzi = "他", pinyin = "Tā"),
            WordChip(id = "u6_s4_p2_q9_c2", hanzi = "儿子", pinyin = "érzi"),
            WordChip(id = "u6_s4_p2_q9_c3", hanzi = "今年", pinyin = "jīnnián"),
            WordChip(id = "u6_s4_p2_q9_c4", hanzi = "刚上", pinyin = "gāngshàng"),
            WordChip(id = "u6_s4_p2_q9_c5", hanzi = "大学", pinyin = "dàxué"),
            WordChip(id = "u6_s4_p2_q9_c6", hanzi = "一年级", pinyin = "yīniánjí")
        ),
        correctOrder = listOf("他", "儿子", "今年", "刚上", "大学", "一年级"),
        correctAnswer = "他儿子今年刚上大学一年级"
    ),
    Exercise(
        id = "u6_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Putri Bibi Li sangat suka melukis.",
        audioText = "李阿姨的女儿非常喜欢画画。",
        wordChips = listOf(
            WordChip(id = "u6_s4_p2_q10_c1", hanzi = "李阿姨", pinyin = "Lǐāyí"),
            WordChip(id = "u6_s4_p2_q10_c2", hanzi = "的", pinyin = "de"),
            WordChip(id = "u6_s4_p2_q10_c3", hanzi = "女儿", pinyin = "nǚ'ér"),
            WordChip(id = "u6_s4_p2_q10_c4", hanzi = "非常", pinyin = "fēicháng"),
            WordChip(id = "u6_s4_p2_q10_c5", hanzi = "喜欢", pinyin = "xǐhuan"),
            WordChip(id = "u6_s4_p2_q10_c6", hanzi = "画画", pinyin = "huàhuà")
        ),
        correctOrder = listOf("李阿姨", "的", "女儿", "非常", "喜欢", "画画"),
        correctAnswer = "李阿姨的女儿非常喜欢画画"
    )
)
