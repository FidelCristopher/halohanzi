package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 11 - Stage 4: Masuk Kelas & Pulang Kelas
 * Kosakata: 上课 (shàngkè), 下课 (xiàkè)
 */

val bab11Stage4Part1Exercises = listOf(
    Exercise(
        id = "u11_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "上课",
        pinyinPrompt = "shàngkè",
        audioText = "上课",
        options = listOf(
            ExerciseOption(id = "u11_s4_p1_q1_o1", text = "masuk kelas / mengajar", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u11_s4_p1_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s4_p1_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s4_p1_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "masuk kelas / mengajar"
    ),
    Exercise(
        id = "u11_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "下课",
        pinyinPrompt = "xiàkè",
        audioText = "下课",
        options = listOf(
            ExerciseOption(id = "u11_s4_p1_q2_o1", text = "selesai kelas", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u11_s4_p1_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s4_p1_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s4_p1_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "selesai kelas"
    ),
    Exercise(
        id = "u11_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u11_s4_p1_mp1", left = "上课", leftPinyin = "shàngkè", right = "masuk kelas / mengajar"),
            MatchPair(id = "u11_s4_p1_mp2", left = "下课", leftPinyin = "xiàkè", right = "selesai kelas"),
            MatchPair(id = "u11_s4_p1_mp3", left = "学校", leftPinyin = "xuéxiào", right = "sekolah"),
            MatchPair(id = "u11_s4_p1_mp4", left = "小学", leftPinyin = "xiǎoxué", right = "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "上课",
        pinyinPrompt = "shàngkè",
        audioText = "上课",
        targetWord = "上课",
        correctAnswer = "shangke",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "k", "e")
    ),
    Exercise(
        id = "u11_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "下课",
        pinyinPrompt = "xiàkè",
        audioText = "下课",
        targetWord = "下课",
        correctAnswer = "xiake",
        keyboardKeys = listOf("x", "i", "a", "k", "e")
    ),
    Exercise(
        id = "u11_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "八 点 准时 上课",
        pinyinPrompt = "Bā diǎn zhǔnshí shàngkè",
        audioText = "八点准时上课。",
        options = listOf(
            ExerciseOption(id = "u11_s4_p1_q6_o1", text = "Masuk kelas tepat pukul delapan.", isCorrect = true),
            ExerciseOption(id = "u11_s4_p1_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s4_p1_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s4_p1_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Masuk kelas tepat pukul delapan."
    ),
    Exercise(
        id = "u11_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "下课 后 去 喝茶",
        pinyinPrompt = "Xiàkè hòu qù hēchá",
        audioText = "下课后去喝茶。",
        options = listOf(
            ExerciseOption(id = "u11_s4_p1_q7_o1", text = "Setelah kelas selesai pergi minum teh.", isCorrect = true),
            ExerciseOption(id = "u11_s4_p1_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s4_p1_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s4_p1_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Setelah kelas selesai pergi minum teh."
    ),
    Exercise(
        id = "u11_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Masuk kelas tepat pukul delapan.\" (arti 上课 = ________)",
        hanziPrompt = "八 点 准时 上课",
        pinyinPrompt = "Bā diǎn zhǔnshí shàngkè",
        audioText = "八点准时上课。",
        options = listOf(
            ExerciseOption(id = "u11_s4_p1_q8_o1", text = "masuk kelas", isCorrect = true),
            ExerciseOption(id = "u11_s4_p1_q8_o2", text = "sekolah", isCorrect = false),
            ExerciseOption(id = "u11_s4_p1_q8_o3", text = "sekolah dasar (SD)", isCorrect = false),
            ExerciseOption(id = "u11_s4_p1_q8_o4", text = "sekolah menengah", isCorrect = false)
        ),
        correctAnswer = "masuk kelas"
    ),
    Exercise(
        id = "u11_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Masuk kelas tepat pukul delapan.",
        audioText = "八点准时上课。",
        wordChips = listOf(
            WordChip(id = "u11_s4_p1_q9_c1", hanzi = "八", pinyin = "Bā"),
            WordChip(id = "u11_s4_p1_q9_c2", hanzi = "点", pinyin = "diǎn"),
            WordChip(id = "u11_s4_p1_q9_c3", hanzi = "准时", pinyin = "zhǔnshí"),
            WordChip(id = "u11_s4_p1_q9_c4", hanzi = "上课", pinyin = "shàngkè")
        ),
        correctOrder = listOf("八", "点", "准时", "上课"),
        correctAnswer = "八点准时上课"
    ),
    Exercise(
        id = "u11_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Setelah kelas selesai pergi minum teh.",
        audioText = "下课后去喝茶。",
        wordChips = listOf(
            WordChip(id = "u11_s4_p1_q10_c1", hanzi = "下课", pinyin = "Xiàkè"),
            WordChip(id = "u11_s4_p1_q10_c2", hanzi = "后", pinyin = "hòu"),
            WordChip(id = "u11_s4_p1_q10_c3", hanzi = "去", pinyin = "qù"),
            WordChip(id = "u11_s4_p1_q10_c4", hanzi = "喝茶", pinyin = "hēchá")
        ),
        correctOrder = listOf("下课", "后", "去", "喝茶"),
        correctAnswer = "下课后去喝茶"
    )
)

val bab11Stage4Part2Exercises = listOf(
    Exercise(
        id = "u11_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "上课",
        pinyinPrompt = "shàngkè",
        audioText = "上课",
        options = listOf(
            ExerciseOption(id = "u11_s4_p2_q1_o1", text = "masuk kelas / mengajar", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u11_s4_p2_q1_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s4_p2_q1_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s4_p2_q1_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "masuk kelas / mengajar"
    ),
    Exercise(
        id = "u11_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        prompt = "Pilih gambar yang tepat untuk arti kata ini",
        hanziPrompt = "下课",
        pinyinPrompt = "xiàkè",
        audioText = "下课",
        options = listOf(
            ExerciseOption(id = "u11_s4_p2_q2_o1", text = "selesai kelas", imageRes = R.drawable.art_person_guru, isCorrect = true),
            ExerciseOption(id = "u11_s4_p2_q2_o2", text = "teh", imageRes = R.drawable.art_food_tea, isCorrect = false),
            ExerciseOption(id = "u11_s4_p2_q2_o3", text = "sepatu", imageRes = R.drawable.art_cloth_shoes, isCorrect = false),
            ExerciseOption(id = "u11_s4_p2_q2_o4", text = "payung", imageRes = R.drawable.art_cloth_umbrella, isCorrect = false)
        ),
        correctAnswer = "selesai kelas"
    ),
    Exercise(
        id = "u11_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        prompt = "Pasangkan kosakata Mandarin dengan artinya",
        matchPairs = listOf(
            MatchPair(id = "u11_s4_p2_mp1", left = "上课", leftPinyin = "shàngkè", right = "masuk kelas / mengajar"),
            MatchPair(id = "u11_s4_p2_mp2", left = "下课", leftPinyin = "xiàkè", right = "selesai kelas"),
            MatchPair(id = "u11_s4_p2_mp3", left = "学校", leftPinyin = "xuéxiào", right = "sekolah"),
            MatchPair(id = "u11_s4_p2_mp4", left = "小学", leftPinyin = "xiǎoxué", right = "sekolah dasar (SD)")
        )
    ),
    Exercise(
        id = "u11_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "上课",
        pinyinPrompt = "shàngkè",
        audioText = "上课",
        targetWord = "上课",
        correctAnswer = "shangke",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "k", "e")
    ),
    Exercise(
        id = "u11_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        prompt = "Ketik pinyin yang tepat",
        hanziPrompt = "下课",
        pinyinPrompt = "xiàkè",
        audioText = "下课",
        targetWord = "下课",
        correctAnswer = "xiake",
        keyboardKeys = listOf("x", "i", "a", "k", "e")
    ),
    Exercise(
        id = "u11_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "上课的 时候请 认真 听 老师 讲",
        pinyinPrompt = "Shàngkède shíhouqǐng rènzhēn tīng lǎoshī jiǎng",
        audioText = "上课的时候请认真听老师讲。",
        options = listOf(
            ExerciseOption(id = "u11_s4_p2_q6_o1", text = "Saat di kelas harap dengarkan penjelasan guru dengan saksama.", isCorrect = true),
            ExerciseOption(id = "u11_s4_p2_q6_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s4_p2_q6_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s4_p2_q6_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Saat di kelas harap dengarkan penjelasan guru dengan saksama."
    ),
    Exercise(
        id = "u11_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        prompt = "Pilih terjemahan yang tepat",
        hanziPrompt = "下课后 咱们 一起去 食堂 吃 午饭",
        pinyinPrompt = "Xiàkèhòu zánmen yìqǐqù shítáng chī wǔfàn",
        audioText = "下课后咱们一起去食堂吃午饭。",
        options = listOf(
            ExerciseOption(id = "u11_s4_p2_q7_o1", text = "Sepulang kelas yuk kita makan siang bareng di kantin.", isCorrect = true),
            ExerciseOption(id = "u11_s4_p2_q7_o2", text = "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.", isCorrect = false),
            ExerciseOption(id = "u11_s4_p2_q7_o3", text = "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.", isCorrect = false),
            ExerciseOption(id = "u11_s4_p2_q7_o4", text = "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah.", isCorrect = false)
        ),
        correctAnswer = "Sepulang kelas yuk kita makan siang bareng di kantin."
    ),
    Exercise(
        id = "u11_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        prompt = "Lengkapi terjemahan kalimat: \"Saat di kelas harap dengarkan penjelasan guru dengan saksama.\" (arti 上课 = ________)",
        hanziPrompt = "上课的 时候请 认真 听 老师 讲",
        pinyinPrompt = "Shàngkède shíhouqǐng rènzhēn tīng lǎoshī jiǎng",
        audioText = "上课的时候请认真听老师讲。",
        options = listOf(
            ExerciseOption(id = "u11_s4_p2_q8_o1", text = "masuk kelas", isCorrect = true),
            ExerciseOption(id = "u11_s4_p2_q8_o2", text = "sekolah", isCorrect = false),
            ExerciseOption(id = "u11_s4_p2_q8_o3", text = "sekolah dasar (SD)", isCorrect = false),
            ExerciseOption(id = "u11_s4_p2_q8_o4", text = "sekolah menengah", isCorrect = false)
        ),
        correctAnswer = "masuk kelas"
    ),
    Exercise(
        id = "u11_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Apa yang Anda dengar?",
        hanziPrompt = "Saat di kelas harap dengarkan penjelasan guru dengan saksama.",
        audioText = "上课的时候请认真听老师讲。",
        wordChips = listOf(
            WordChip(id = "u11_s4_p2_q9_c1", hanzi = "上课的", pinyin = "Shàngkède"),
            WordChip(id = "u11_s4_p2_q9_c2", hanzi = "时候请", pinyin = "shíhouqǐng"),
            WordChip(id = "u11_s4_p2_q9_c3", hanzi = "认真", pinyin = "rènzhēn"),
            WordChip(id = "u11_s4_p2_q9_c4", hanzi = "听", pinyin = "tīng"),
            WordChip(id = "u11_s4_p2_q9_c5", hanzi = "老师", pinyin = "lǎoshī"),
            WordChip(id = "u11_s4_p2_q9_c6", hanzi = "讲", pinyin = "jiǎng")
        ),
        correctOrder = listOf("上课的", "时候请", "认真", "听", "老师", "讲"),
        correctAnswer = "上课的时候请认真听老师讲"
    ),
    Exercise(
        id = "u11_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        prompt = "Susun kalimat Mandarin yang tepat",
        hanziPrompt = "Sepulang kelas yuk kita makan siang bareng di kantin.",
        audioText = "下课后咱们一起去食堂吃午饭。",
        wordChips = listOf(
            WordChip(id = "u11_s4_p2_q10_c1", hanzi = "下课后", pinyin = "Xiàkèhòu"),
            WordChip(id = "u11_s4_p2_q10_c2", hanzi = "咱们", pinyin = "zánmen"),
            WordChip(id = "u11_s4_p2_q10_c3", hanzi = "一起去", pinyin = "yìqǐqù"),
            WordChip(id = "u11_s4_p2_q10_c4", hanzi = "食堂", pinyin = "shítáng"),
            WordChip(id = "u11_s4_p2_q10_c5", hanzi = "吃", pinyin = "chī"),
            WordChip(id = "u11_s4_p2_q10_c6", hanzi = "午饭", pinyin = "wǔfàn")
        ),
        correctOrder = listOf("下课后", "咱们", "一起去", "食堂", "吃", "午饭"),
        correctAnswer = "下课后咱们一起去食堂吃午饭"
    )
)
