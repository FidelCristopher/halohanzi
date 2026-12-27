package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 6 - Stage 5: Anak-anak & Anggota Keluarga
 * Kosakata: 孩子 (háizi), 小朋友 (xiǎopéngyǒu), 口 (kǒu)
 */

val bab6Stage5Part1Exercises = listOf(
    Exercise(
        id = "u6_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "孩子",
        pinyinPrompt = "háizi",
        audioText = "孩子",
        options = listOf(
            ExerciseOption(id = "u6_s5_p1_q1_o1", text = "anak", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u6_s5_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s5_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s5_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "anak"
    ),
    Exercise(
        id = "u6_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "小朋友",
        pinyinPrompt = "xiǎopéngyǒu",
        audioText = "小朋友",
        options = listOf(
            ExerciseOption(id = "u6_s5_p1_q2_o1", text = "anak kecil / adik kecil", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u6_s5_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s5_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s5_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "anak kecil / adik kecil"
    ),
    Exercise(
        id = "u6_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u6_s5_p1_mp1", left = "孩子", leftPinyin = "háizi", right = "anak"),
            MatchPair(id = "u6_s5_p1_mp2", left = "小朋友", leftPinyin = "xiǎopéngyǒu", right = "anak kecil / adik kecil"),
            MatchPair(id = "u6_s5_p1_mp3", left = "爸爸", leftPinyin = "bàba", right = "ayah"),
            MatchPair(id = "u6_s5_p1_mp4", left = "妈妈", leftPinyin = "māma", right = "ibu")
        )
    ),
    Exercise(
        id = "u6_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "孩子",
        pinyinPrompt = "háizi",
        audioText = "孩子",
        targetWord = "孩子",
        correctAnswer = "haizi",
        keyboardKeys = listOf("h", "a", "i", "z", "i")
    ),
    Exercise(
        id = "u6_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "小朋友",
        pinyinPrompt = "xiǎopéngyǒu",
        audioText = "小朋友",
        targetWord = "小朋友",
        correctAnswer = "xiaopengyou",
        keyboardKeys = listOf("x", "i", "a", "o", "p", "e", "n", "g", "y", "o", "u")
    ),
    Exercise(
        id = "u6_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "你 家 有 几 口人",
        pinyinPrompt = "Nǐ jiā yǒu jǐ kǒurén",
        audioText = "你家有几口人。",
        options = listOf(
            ExerciseOption(id = "u6_s5_p1_q6_o1", text = "Keluargamu ada berapa orang?", isCorrect = true),
            ExerciseOption(id = "u6_s5_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s5_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s5_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Keluargamu ada berapa orang?"
    ),
    Exercise(
        id = "u6_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "小朋友 你 真 棒",
        pinyinPrompt = "Xiǎopéngyǒu nǐ zhēn bàng",
        audioText = "小朋友你真棒。",
        options = listOf(
            ExerciseOption(id = "u6_s5_p1_q7_o1", text = "Adik kecil, kamu hebat sekali.", isCorrect = true),
            ExerciseOption(id = "u6_s5_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s5_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s5_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Adik kecil, kamu hebat sekali."
    ),
    Exercise(
        id = "u6_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Keluargamu ada berapa orang?\" (arti 孩子 = ________)",
        hanziPrompt = "你 家 有 几 口人",
        pinyinPrompt = "Nǐ jiā yǒu jǐ kǒurén",
        audioText = "你家有几口人。",
        options = listOf(
            ExerciseOption(id = "u6_s5_p1_q8_o1", text = "anak", isCorrect = true),
            ExerciseOption(id = "u6_s5_p1_q8_o2", text = "ayah", isCorrect = false),
            ExerciseOption(id = "u6_s5_p1_q8_o3", text = "ibu", isCorrect = false),
            ExerciseOption(id = "u6_s5_p1_q8_o4", text = "kakak laki-laki", isCorrect = false)
        ),
        correctAnswer = "anak"
    ),
    Exercise(
        id = "u6_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Keluargamu ada berapa orang?",
        audioText = "你家有几口人。",
        wordChips = listOf(
            WordChip(id = "u6_s5_p1_q9_c1", hanzi = "你", pinyin = "Nǐ"),
            WordChip(id = "u6_s5_p1_q9_c2", hanzi = "家", pinyin = "jiā"),
            WordChip(id = "u6_s5_p1_q9_c3", hanzi = "有", pinyin = "yǒu"),
            WordChip(id = "u6_s5_p1_q9_c4", hanzi = "几", pinyin = "jǐ"),
            WordChip(id = "u6_s5_p1_q9_c5", hanzi = "口人", pinyin = "kǒurén")
        ),
        correctOrder = listOf("你", "家", "有", "几", "口人"),
        correctAnswer = "你家有几口人"
    ),
    Exercise(
        id = "u6_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Adik kecil, kamu hebat sekali.",
        audioText = "小朋友你真棒。",
        wordChips = listOf(
            WordChip(id = "u6_s5_p1_q10_c1", hanzi = "小朋友", pinyin = "Xiǎopéngyǒu"),
            WordChip(id = "u6_s5_p1_q10_c2", hanzi = "你", pinyin = "nǐ"),
            WordChip(id = "u6_s5_p1_q10_c3", hanzi = "真", pinyin = "zhēn"),
            WordChip(id = "u6_s5_p1_q10_c4", hanzi = "棒", pinyin = "bàng")
        ),
        correctOrder = listOf("小朋友", "你", "真", "棒"),
        correctAnswer = "小朋友你真棒"
    )
)

val bab6Stage5Part2Exercises = listOf(
    Exercise(
        id = "u6_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "小朋友",
        pinyinPrompt = "xiǎopéngyǒu",
        audioText = "小朋友",
        options = listOf(
            ExerciseOption(id = "u6_s5_p2_q1_o1", text = "anak kecil / adik kecil", imageRes = R.drawable.art_two_friends, isCorrect = true),
            ExerciseOption(id = "u6_s5_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s5_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s5_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "anak kecil / adik kecil"
    ),
    Exercise(
        id = "u6_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "口",
        pinyinPrompt = "kǒu",
        audioText = "口",
        options = listOf(
            ExerciseOption(id = "u6_s5_p2_q2_o1", text = "orang (anggota keluarga)", imageRes = R.drawable.art_fam_home, isCorrect = true),
            ExerciseOption(id = "u6_s5_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s5_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s5_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "orang (anggota keluarga)"
    ),
    Exercise(
        id = "u6_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u6_s5_p2_mp1", left = "小朋友", leftPinyin = "xiǎopéngyǒu", right = "anak kecil / adik kecil"),
            MatchPair(id = "u6_s5_p2_mp2", left = "口", leftPinyin = "kǒu", right = "orang (anggota keluarga)"),
            MatchPair(id = "u6_s5_p2_mp3", left = "爸爸", leftPinyin = "bàba", right = "ayah"),
            MatchPair(id = "u6_s5_p2_mp4", left = "妈妈", leftPinyin = "māma", right = "ibu")
        )
    ),
    Exercise(
        id = "u6_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "小朋友",
        pinyinPrompt = "xiǎopéngyǒu",
        audioText = "小朋友",
        targetWord = "小朋友",
        correctAnswer = "xiaopengyou",
        keyboardKeys = listOf("x", "i", "a", "o", "p", "e", "n", "g", "y", "o", "u")
    ),
    Exercise(
        id = "u6_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "口",
        pinyinPrompt = "kǒu",
        audioText = "口",
        targetWord = "口",
        correctAnswer = "kou",
        keyboardKeys = listOf("k", "o", "u")
    ),
    Exercise(
        id = "u6_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我家 一共 有 四 口 人",
        pinyinPrompt = "Wǒjiā yígòng yǒu sì kǒu rén",
        audioText = "我家一共有四口人。",
        options = listOf(
            ExerciseOption(id = "u6_s5_p2_q6_o1", text = "Keluarga saya total terdiri dari empat orang.", isCorrect = true),
            ExerciseOption(id = "u6_s5_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s5_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s5_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Keluarga saya total terdiri dari empat orang."
    ),
    Exercise(
        id = "u6_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "公园 里有 很多 孩子 在 玩",
        pinyinPrompt = "Gōngyuán lǐyǒu hěnduō háizi zài wán",
        audioText = "公园里有很多孩子在玩。",
        options = listOf(
            ExerciseOption(id = "u6_s5_p2_q7_o1", text = "Di taman ada banyak anak-anak yang sedang bermain.", isCorrect = true),
            ExerciseOption(id = "u6_s5_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s5_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s5_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Di taman ada banyak anak-anak yang sedang bermain."
    ),
    Exercise(
        id = "u6_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Keluarga saya total terdiri dari empat orang.\" (arti 小朋友 = ________)",
        hanziPrompt = "我家 一共 有 四 口 人",
        pinyinPrompt = "Wǒjiā yígòng yǒu sì kǒu rén",
        audioText = "我家一共有四口人。",
        options = listOf(
            ExerciseOption(id = "u6_s5_p2_q8_o1", text = "anak kecil", isCorrect = true),
            ExerciseOption(id = "u6_s5_p2_q8_o2", text = "ayah", isCorrect = false),
            ExerciseOption(id = "u6_s5_p2_q8_o3", text = "ibu", isCorrect = false),
            ExerciseOption(id = "u6_s5_p2_q8_o4", text = "kakak laki-laki", isCorrect = false)
        ),
        correctAnswer = "anak kecil"
    ),
    Exercise(
        id = "u6_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Keluarga saya total terdiri dari empat orang.",
        audioText = "我家一共有四口人。",
        wordChips = listOf(
            WordChip(id = "u6_s5_p2_q9_c1", hanzi = "我家", pinyin = "Wǒjiā"),
            WordChip(id = "u6_s5_p2_q9_c2", hanzi = "一共", pinyin = "yígòng"),
            WordChip(id = "u6_s5_p2_q9_c3", hanzi = "有", pinyin = "yǒu"),
            WordChip(id = "u6_s5_p2_q9_c4", hanzi = "四", pinyin = "sì"),
            WordChip(id = "u6_s5_p2_q9_c5", hanzi = "口", pinyin = "kǒu"),
            WordChip(id = "u6_s5_p2_q9_c6", hanzi = "人", pinyin = "rén")
        ),
        correctOrder = listOf("我家", "一共", "有", "四", "口", "人"),
        correctAnswer = "我家一共有四口人"
    ),
    Exercise(
        id = "u6_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Di taman ada banyak anak-anak yang sedang bermain.",
        audioText = "公园里有很多孩子在玩。",
        wordChips = listOf(
            WordChip(id = "u6_s5_p2_q10_c1", hanzi = "公园", pinyin = "Gōngyuán"),
            WordChip(id = "u6_s5_p2_q10_c2", hanzi = "里有", pinyin = "lǐyǒu"),
            WordChip(id = "u6_s5_p2_q10_c3", hanzi = "很多", pinyin = "hěnduō"),
            WordChip(id = "u6_s5_p2_q10_c4", hanzi = "孩子", pinyin = "háizi"),
            WordChip(id = "u6_s5_p2_q10_c5", hanzi = "在", pinyin = "zài"),
            WordChip(id = "u6_s5_p2_q10_c6", hanzi = "玩", pinyin = "wán")
        ),
        correctOrder = listOf("公园", "里有", "很多", "孩子", "在", "玩"),
        correctAnswer = "公园里有很多孩子在玩"
    )
)
