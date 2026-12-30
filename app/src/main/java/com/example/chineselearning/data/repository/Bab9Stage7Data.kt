package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 9 - Stage 7: Ini & Itu (Spesifik)
 * Kosakata: 这个 (zhège), 那个 (nàge)
 */

val bab9Stage7Part1Exercises = listOf(
    Exercise(
        id = "u9_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我要买这个",
        targetPinyin = "Wǒ yào mǎi zhège",
        targetTranslation = "Saya mau membeli yang ini.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这个:zhège", "我:Wǒ", "要:yào", "买:mǎi"),
        correctAnswer = "我,要,买,这个",
        audioToSpeak = "我要买这个。"
    ),
    Exercise(
        id = "u9_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "那个杯子很好看",
        targetPinyin = "Nàge bēizi hěn hǎokàn",
        targetTranslation = "Gelas yang itu sangat bagus.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "杯子:bēizi", "那个:Nàge", "好看:hǎokàn"),
        correctAnswer = "那个,杯子,很,好看",
        audioToSpeak = "那个杯子很好看。"
    ),
    Exercise(
        id = "u9_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我要买这个",
        targetPinyin = "Wǒ yào mǎi zhège",
        targetTranslation = "Saya mau membeli yang ini.",
        sentenceWithBlank = "____ 要 买 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "这个:zhège", "要:yào", "买:mǎi"),
        correctAnswer = "我,这个",
        audioToSpeak = "我要买这个。"
    ),
    Exercise(
        id = "u9_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "那个杯子很好看",
        targetPinyin = "Nàge bēizi hěn hǎokàn",
        targetTranslation = "Gelas yang itu sangat bagus.",
        sentenceWithBlank = "____ 杯子 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("那个:Nàge", "好看:hǎokàn", "很:hěn", "杯子:bēizi"),
        correctAnswer = "那个,好看",
        audioToSpeak = "那个杯子很好看。"
    ),
    Exercise(
        id = "u9_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "这个",
        targetPinyin = "zhège",
        targetTranslation = "yang ini",
        correctAnswer = "yang ini",
        audioToSpeak = "这个",
        pictureOptions = listOf(
            PictureOption("u9_s7_p1_p1_1", "yang ini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u9_s7_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u9_s7_p1_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u9_s7_p1_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u9_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "那个",
        targetPinyin = "nàge",
        targetTranslation = "yang itu",
        correctAnswer = "yang itu",
        audioToSpeak = "那个",
        pictureOptions = listOf(
            PictureOption("u9_s7_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u9_s7_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u9_s7_p1_p2_1", "yang itu", "", R.drawable.art_gram_pointer_far, true),
            PictureOption("u9_s7_p1_p2_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u9_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上",
        targetPinyin = "shàng",
        targetTranslation = "atas",
        correctAnswer = "atas",
        audioToSpeak = "上",
        pictureOptions = listOf(
            PictureOption("u9_s7_p1_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u9_s7_p1_q3_pc1_opt2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u9_s7_p1_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u9_s7_p1_q3_pc1_opt3", "atas", "", R.drawable.art_pos_up, true)
        )
    ),
    Exercise(
        id = "u9_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下",
        targetPinyin = "xià",
        targetTranslation = "bawah",
        correctAnswer = "bawah",
        audioToSpeak = "下",
        pictureOptions = listOf(
            PictureOption("u9_s7_p1_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u9_s7_p1_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u9_s7_p1_q3_pc2_opt2", "bawah", "", R.drawable.art_pos_down, true),
            PictureOption("u9_s7_p1_q3_pc2_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u9_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u9_s7_p1_q3_1", "这个", "zhège", "yang ini"),
            MatchPairItem("u9_s7_p1_q3_2", "那个", "nàge", "yang itu"),
            MatchPairItem("u9_s7_p1_q3_3", "上", "shàng", "atas"),
            MatchPairItem("u9_s7_p1_q3_4", "下", "xià", "bawah")
        )
    ),
    Exercise(
        id = "u9_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang ini",
        sentenceWithBlank = "这个 (________)",
        targetHanzi = "这个",
        targetPinyin = "zhège",
        correctAnswer = "zhege",
        keyboardKeys = listOf("z", "h", "e", "g", "a", "i", "o", "u", "b", "d", "j", "l"),
        audioToSpeak = "这个"
    ),
    Exercise(
        id = "u9_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang itu",
        sentenceWithBlank = "那个 (________)",
        targetHanzi = "那个",
        targetPinyin = "nàge",
        correctAnswer = "nage",
        keyboardKeys = listOf("n", "a", "g", "e", "i", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "那个"
    ),
    Exercise(
        id = "u9_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 要 买 这个",
        targetPinyin = "Wǒ yào mǎi zhège",
        targetTranslation = "Saya mau membeli yang ini.",
        options = listOf(
            "Saya mau membeli yang ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya mau membeli yang ini.",
        audioToSpeak = "我要买这个。"
    ),
    Exercise(
        id = "u9_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那个 杯子 很 好看",
        targetPinyin = "Nàge bēizi hěn hǎokàn",
        targetTranslation = "Gelas yang itu sangat bagus.",
        options = listOf(
            "Gelas yang itu sangat bagus.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Gelas yang itu sangat bagus.",
        audioToSpeak = "那个杯子很好看。"
    ),
    Exercise(
        id = "u9_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 要 买 这个",
        targetPinyin = "Wǒ yào mǎi zhège",
        targetTranslation = "Saya mau membeli yang ini.",
        sentenceWithBlank = "Saya mau membeli ________.",
        options = listOf("bawah", "dalam", "yang ini", "atas"),
        correctAnswer = "yang ini",
        audioToSpeak = "我要买这个。"
    ),
    Exercise(
        id = "u9_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya mau membeli yang ini.",
        targetHanzi = "我 要 买 这个",
        targetPinyin = "Wǒ yào mǎi zhège",
        wordChips = listOf("这个:zhège", "我:Wǒ", "要:yào", "买:mǎi"),
        correctAnswer = "我,要,买,这个",
        illustrationRes = 0,
        audioToSpeak = "我要买这个。"
    ),
    Exercise(
        id = "u9_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Gelas yang itu sangat bagus.",
        targetHanzi = "那个 杯子 很 好看",
        targetPinyin = "Nàge bēizi hěn hǎokàn",
        wordChips = listOf("很:hěn", "杯子:bēizi", "那个:Nàge", "好看:hǎokàn"),
        correctAnswer = "那个,杯子,很,好看",
        audioToSpeak = "那个杯子很好看。"
    )
)

val bab9Stage7Part2Exercises = listOf(
    Exercise(
        id = "u9_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "这个",
        targetPinyin = "zhège",
        targetTranslation = "yang ini",
        correctAnswer = "yang ini",
        audioToSpeak = "这个",
        pictureOptions = listOf(
            PictureOption("u9_s7_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u9_s7_p2_p1_1", "yang ini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u9_s7_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u9_s7_p2_p1_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u9_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "那个",
        targetPinyin = "nàge",
        targetTranslation = "yang itu",
        correctAnswer = "yang itu",
        audioToSpeak = "那个",
        pictureOptions = listOf(
            PictureOption("u9_s7_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u9_s7_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u9_s7_p2_p2_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u9_s7_p2_p2_1", "yang itu", "", R.drawable.art_gram_pointer_far, true)
        )
    ),
    Exercise(
        id = "u9_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上",
        targetPinyin = "shàng",
        targetTranslation = "atas",
        correctAnswer = "atas",
        audioToSpeak = "上",
        pictureOptions = listOf(
            PictureOption("u9_s7_p2_q3_pc1_opt3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u9_s7_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u9_s7_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u9_s7_p2_q3_pc1_opt1", "atas", "", R.drawable.art_pos_up, true)
        )
    ),
    Exercise(
        id = "u9_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "下",
        targetPinyin = "xià",
        targetTranslation = "bawah",
        correctAnswer = "bawah",
        audioToSpeak = "下",
        pictureOptions = listOf(
            PictureOption("u9_s7_p2_q3_pc2_opt3", "bawah", "", R.drawable.art_pos_down, true),
            PictureOption("u9_s7_p2_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u9_s7_p2_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u9_s7_p2_q3_pc2_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u9_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u9_s7_p2_q3_1", "这个", "zhège", "yang ini"),
            MatchPairItem("u9_s7_p2_q3_2", "那个", "nàge", "yang itu"),
            MatchPairItem("u9_s7_p2_q3_3", "上", "shàng", "atas"),
            MatchPairItem("u9_s7_p2_q3_4", "下", "xià", "bawah")
        )
    ),
    Exercise(
        id = "u9_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang ini",
        sentenceWithBlank = "这个 (________)",
        targetHanzi = "这个",
        targetPinyin = "zhège",
        correctAnswer = "zhege",
        keyboardKeys = listOf("z", "h", "e", "g", "a", "i", "o", "u", "b", "d", "j", "l"),
        audioToSpeak = "这个"
    ),
    Exercise(
        id = "u9_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang itu",
        sentenceWithBlank = "那个 (________)",
        targetHanzi = "那个",
        targetPinyin = "nàge",
        correctAnswer = "nage",
        keyboardKeys = listOf("n", "a", "g", "e", "i", "o", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "那个"
    ),
    Exercise(
        id = "u9_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 苹果 比 那个 甜 一点儿",
        targetPinyin = "Zhège píngguǒ bǐ nàge tián yìdiǎnr",
        targetTranslation = "Apel yang ini sedikit lebih manis daripada yang itu.",
        options = listOf(
            "Apel yang ini sedikit lebih manis daripada yang itu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Apel yang ini sedikit lebih manis daripada yang itu.",
        audioToSpeak = "这个苹果比那个甜一点儿。"
    ),
    Exercise(
        id = "u9_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老板 请帮 我 打包 那个 面包",
        targetPinyin = "Lǎobǎn qǐngbāng wǒ dǎbāo nàge miànbāo",
        targetTranslation = "Bos, tolong bungkuskan roti yang itu.",
        options = listOf(
            "Bos, tolong bungkuskan roti yang itu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bos, tolong bungkuskan roti yang itu.",
        audioToSpeak = "老板请帮我打包那个面包。"
    ),
    Exercise(
        id = "u9_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这个 苹果 比 那个 甜 一点儿",
        targetPinyin = "Zhège píngguǒ bǐ nàge tián yìdiǎnr",
        targetTranslation = "Apel yang ini sedikit lebih manis daripada yang itu.",
        sentenceWithBlank = "Apel ________ sedikit lebih manis daripada yang itu.",
        options = listOf("bawah", "dalam", "yang ini", "atas"),
        correctAnswer = "yang ini",
        audioToSpeak = "这个苹果比那个甜一点儿。"
    ),
    Exercise(
        id = "u9_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apel yang ini sedikit lebih manis daripada yang itu.",
        targetHanzi = "这个 苹果 比 那个 甜 一点儿",
        targetPinyin = "Zhège píngguǒ bǐ nàge tián yìdiǎnr",
        wordChips = listOf("那个:nàge", "这个:Zhège", "比:bǐ", "甜:tián", "一点儿:yìdiǎnr", "苹果:píngguǒ"),
        correctAnswer = "这个,苹果,比,那个,甜,一点儿",
        illustrationRes = 0,
        audioToSpeak = "这个苹果比那个甜一点儿。"
    ),
    Exercise(
        id = "u9_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Bos, tolong bungkuskan roti yang itu.",
        targetHanzi = "老板 请帮 我 打包 那个 面包",
        targetPinyin = "Lǎobǎn qǐngbāng wǒ dǎbāo nàge miànbāo",
        wordChips = listOf("我:wǒ", "请帮:qǐngbāng", "面包:miànbāo", "老板:Lǎobǎn", "打包:dǎbāo", "那个:nàge"),
        correctAnswer = "老板,请帮,我,打包,那个,面包",
        audioToSpeak = "老板请帮我打包那个面包。"
    )
)
