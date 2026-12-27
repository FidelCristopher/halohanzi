package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 6 - Stage 1: Ayah & Ibu
 * Kosakata: 爸爸 (bàba), 妈妈 (māma)
 */

val bab6Stage1Part1Exercises = listOf(
    Exercise(
        id = "u6_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "爸爸",
        pinyinPrompt = "bàba",
        audioText = "爸爸",
        options = listOf(
            ExerciseOption(id = "u6_s1_p1_q1_o1", text = "ayah", imageRes = R.drawable.art_fam_father, isCorrect = true),
            ExerciseOption(id = "u6_s1_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s1_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s1_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "ayah"
    ),
    Exercise(
        id = "u6_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "妈妈",
        pinyinPrompt = "māma",
        audioText = "妈妈",
        options = listOf(
            ExerciseOption(id = "u6_s1_p1_q2_o1", text = "ibu", imageRes = R.drawable.art_fam_grandmother, isCorrect = true),
            ExerciseOption(id = "u6_s1_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s1_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s1_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "ibu"
    ),
    Exercise(
        id = "u6_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u6_s1_p1_mp1", left = "爸爸", leftPinyin = "bàba", right = "ayah"),
            MatchPair(id = "u6_s1_p1_mp2", left = "妈妈", leftPinyin = "māma", right = "ibu"),
            MatchPair(id = "u6_s1_p1_mp3", left = "哥哥", leftPinyin = "gēge", right = "kakak laki-laki"),
            MatchPair(id = "u6_s1_p1_mp4", left = "姐姐", leftPinyin = "jiějie", right = "kakak perempuan")
        )
    ),
    Exercise(
        id = "u6_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "爸爸",
        pinyinPrompt = "bàba",
        audioText = "爸爸",
        targetWord = "爸爸",
        correctAnswer = "baba",
        keyboardKeys = listOf("b", "a", "b", "a")
    ),
    Exercise(
        id = "u6_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "妈妈",
        pinyinPrompt = "māma",
        audioText = "妈妈",
        targetWord = "妈妈",
        correctAnswer = "mama",
        keyboardKeys = listOf("m", "a", "m", "a")
    ),
    Exercise(
        id = "u6_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "我 爸爸 是 医生",
        pinyinPrompt = "Wǒ bàba shì yīshēng",
        audioText = "我爸爸是医生。",
        options = listOf(
            ExerciseOption(id = "u6_s1_p1_q6_o1", text = "Ayah saya adalah dokter.", isCorrect = true),
            ExerciseOption(id = "u6_s1_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s1_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s1_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Ayah saya adalah dokter."
    ),
    Exercise(
        id = "u6_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "妈妈 做饭 很 好吃",
        pinyinPrompt = "Māma zuòfàn hěn hǎochī",
        audioText = "妈妈做饭很好吃。",
        options = listOf(
            ExerciseOption(id = "u6_s1_p1_q7_o1", text = "Masakan ibu sangat enak.", isCorrect = true),
            ExerciseOption(id = "u6_s1_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s1_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s1_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Masakan ibu sangat enak."
    ),
    Exercise(
        id = "u6_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Ayah saya adalah dokter.\" (arti 爸爸 = ________)",
        hanziPrompt = "我 爸爸 是 医生",
        pinyinPrompt = "Wǒ bàba shì yīshēng",
        audioText = "我爸爸是医生。",
        options = listOf(
            ExerciseOption(id = "u6_s1_p1_q8_o1", text = "ayah", isCorrect = true),
            ExerciseOption(id = "u6_s1_p1_q8_o2", text = "ibu", isCorrect = false),
            ExerciseOption(id = "u6_s1_p1_q8_o3", text = "kakak laki-laki", isCorrect = false),
            ExerciseOption(id = "u6_s1_p1_q8_o4", text = "kakak perempuan", isCorrect = false)
        ),
        correctAnswer = "ayah"
    ),
    Exercise(
        id = "u6_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Ayah saya adalah dokter.",
        audioText = "我爸爸是医生。",
        wordChips = listOf(
            WordChip(id = "u6_s1_p1_q9_c1", hanzi = "我", pinyin = "Wǒ"),
            WordChip(id = "u6_s1_p1_q9_c2", hanzi = "爸爸", pinyin = "bàba"),
            WordChip(id = "u6_s1_p1_q9_c3", hanzi = "是", pinyin = "shì"),
            WordChip(id = "u6_s1_p1_q9_c4", hanzi = "医生", pinyin = "yīshēng")
        ),
        correctOrder = listOf("我", "爸爸", "是", "医生"),
        correctAnswer = "我爸爸是医生"
    ),
    Exercise(
        id = "u6_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Masakan ibu sangat enak.",
        audioText = "妈妈做饭很好吃。",
        wordChips = listOf(
            WordChip(id = "u6_s1_p1_q10_c1", hanzi = "妈妈", pinyin = "Māma"),
            WordChip(id = "u6_s1_p1_q10_c2", hanzi = "做饭", pinyin = "zuòfàn"),
            WordChip(id = "u6_s1_p1_q10_c3", hanzi = "很", pinyin = "hěn"),
            WordChip(id = "u6_s1_p1_q10_c4", hanzi = "好吃", pinyin = "hǎochī")
        ),
        correctOrder = listOf("妈妈", "做饭", "很", "好吃"),
        correctAnswer = "妈妈做饭很好吃"
    )
)

val bab6Stage1Part2Exercises = listOf(
    Exercise(
        id = "u6_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "爸爸",
        pinyinPrompt = "bàba",
        audioText = "爸爸",
        options = listOf(
            ExerciseOption(id = "u6_s1_p2_q1_o1", text = "ayah", imageRes = R.drawable.art_fam_father, isCorrect = true),
            ExerciseOption(id = "u6_s1_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s1_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s1_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "ayah"
    ),
    Exercise(
        id = "u6_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "妈妈",
        pinyinPrompt = "māma",
        audioText = "妈妈",
        options = listOf(
            ExerciseOption(id = "u6_s1_p2_q2_o1", text = "ibu", imageRes = R.drawable.art_fam_grandmother, isCorrect = true),
            ExerciseOption(id = "u6_s1_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u6_s1_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u6_s1_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "ibu"
    ),
    Exercise(
        id = "u6_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u6_s1_p2_mp1", left = "爸爸", leftPinyin = "bàba", right = "ayah"),
            MatchPair(id = "u6_s1_p2_mp2", left = "妈妈", leftPinyin = "māma", right = "ibu"),
            MatchPair(id = "u6_s1_p2_mp3", left = "哥哥", leftPinyin = "gēge", right = "kakak laki-laki"),
            MatchPair(id = "u6_s1_p2_mp4", left = "姐姐", leftPinyin = "jiějie", right = "kakak perempuan")
        )
    ),
    Exercise(
        id = "u6_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "爸爸",
        pinyinPrompt = "bàba",
        audioText = "爸爸",
        targetWord = "爸爸",
        correctAnswer = "baba",
        keyboardKeys = listOf("b", "a", "b", "a")
    ),
    Exercise(
        id = "u6_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "妈妈",
        pinyinPrompt = "māma",
        audioText = "妈妈",
        targetWord = "妈妈",
        correctAnswer = "mama",
        keyboardKeys = listOf("m", "a", "m", "a")
    ),
    Exercise(
        id = "u6_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "周末 我陪 爸爸 妈妈 去 公园",
        pinyinPrompt = "Zhōumò wǒpéi bàba māma qù gōngyuán",
        audioText = "周末我陪爸爸妈妈去公园。",
        options = listOf(
            ExerciseOption(id = "u6_s1_p2_q6_o1", text = "Akhir pekan saya menemani ayah dan ibu ke taman.", isCorrect = true),
            ExerciseOption(id = "u6_s1_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s1_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s1_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Akhir pekan saya menemani ayah dan ibu ke taman."
    ),
    Exercise(
        id = "u6_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "爸爸 妈妈 每天 都很 关心 我",
        pinyinPrompt = "Bàba māma měitiān dōuhěn guānxīn wǒ",
        audioText = "爸爸妈妈每天都很关心我。",
        options = listOf(
            ExerciseOption(id = "u6_s1_p2_q7_o1", text = "Ayah dan ibu setiap hari sangat peduli pada saya.", isCorrect = true),
            ExerciseOption(id = "u6_s1_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u6_s1_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u6_s1_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Ayah dan ibu setiap hari sangat peduli pada saya."
    ),
    Exercise(
        id = "u6_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Akhir pekan saya menemani ayah dan ibu ke taman.\" (arti 爸爸 = ________)",
        hanziPrompt = "周末 我陪 爸爸 妈妈 去 公园",
        pinyinPrompt = "Zhōumò wǒpéi bàba māma qù gōngyuán",
        audioText = "周末我陪爸爸妈妈去公园。",
        options = listOf(
            ExerciseOption(id = "u6_s1_p2_q8_o1", text = "ayah", isCorrect = true),
            ExerciseOption(id = "u6_s1_p2_q8_o2", text = "ibu", isCorrect = false),
            ExerciseOption(id = "u6_s1_p2_q8_o3", text = "kakak laki-laki", isCorrect = false),
            ExerciseOption(id = "u6_s1_p2_q8_o4", text = "kakak perempuan", isCorrect = false)
        ),
        correctAnswer = "ayah"
    ),
    Exercise(
        id = "u6_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Akhir pekan saya menemani ayah dan ibu ke taman.",
        audioText = "周末我陪爸爸妈妈去公园。",
        wordChips = listOf(
            WordChip(id = "u6_s1_p2_q9_c1", hanzi = "周末", pinyin = "Zhōumò"),
            WordChip(id = "u6_s1_p2_q9_c2", hanzi = "我陪", pinyin = "wǒpéi"),
            WordChip(id = "u6_s1_p2_q9_c3", hanzi = "爸爸", pinyin = "bàba"),
            WordChip(id = "u6_s1_p2_q9_c4", hanzi = "妈妈", pinyin = "māma"),
            WordChip(id = "u6_s1_p2_q9_c5", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u6_s1_p2_q9_c6", hanzi = "公园", pinyin = "gōngyuán")
        ),
        correctOrder = listOf("周末", "我陪", "爸爸", "妈妈", "去", "公园"),
        correctAnswer = "周末我陪爸爸妈妈去公园"
    ),
    Exercise(
        id = "u6_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Ayah dan ibu setiap hari sangat peduli pada saya.",
        audioText = "爸爸妈妈每天都很关心我。",
        wordChips = listOf(
            WordChip(id = "u6_s1_p2_q10_c1", hanzi = "爸爸", pinyin = "Bàba"),
            WordChip(id = "u6_s1_p2_q10_c2", hanzi = "妈妈", pinyin = "māma"),
            WordChip(id = "u6_s1_p2_q10_c3", hanzi = "每天", pinyin = "měitiān"),
            WordChip(id = "u6_s1_p2_q10_c4", hanzi = "都很", pinyin = "dōuhěn"),
            WordChip(id = "u6_s1_p2_q10_c5", hanzi = "关心", pinyin = "guānxīn"),
            WordChip(id = "u6_s1_p2_q10_c6", hanzi = "我", pinyin = "wǒ")
        ),
        correctOrder = listOf("爸爸", "妈妈", "每天", "都很", "关心", "我"),
        correctAnswer = "爸爸妈妈每天都很关心我"
    )
)
