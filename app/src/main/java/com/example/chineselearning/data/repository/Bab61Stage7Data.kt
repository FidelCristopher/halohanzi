package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab61Stage7Part1Exercises = listOf(
    Exercise(
        id = "u61_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "期末快到了。",
        targetPinyin = "Qīmò kuài dào le.",
        targetTranslation = "Akhir semester segera tiba.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("期末:Qīmò", "了。:le.", "到:dào", "快:kuài"),
        correctAnswer = "期末,快,到,了。",
        audioToSpeak = "期末快到了。"
    ),
    Exercise(
        id = "u61_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我看这期节目。",
        targetPinyin = "Wǒ kàn zhè qī jiémù.",
        targetTranslation = "Saya menonton acara edisi ini.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:Wǒ", "期:qī", "节目。:jiémù.", "这:zhè", "看:kàn"),
        correctAnswer = "我,看,这,期,节目。",
        audioToSpeak = "我看这期节目。"
    ),
    Exercise(
        id = "u61_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "期末快到了。",
        targetPinyin = "Qīmò kuài dào le.",
        targetTranslation = "Akhir semester segera tiba.",
        sentenceWithBlank = "____ 快 到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("期末:Qīmò", "了。:le.", "到:dào", "快:kuài"),
        correctAnswer = "期末,了。",
        audioToSpeak = "期末快到了。"
    ),
    Exercise(
        id = "u61_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我看这期节目。",
        targetPinyin = "Wǒ kàn zhè qī jiémù.",
        targetTranslation = "Saya menonton acara edisi ini.",
        sentenceWithBlank = "____ 看 这 期 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "节目。:jiémù.", "期:qī", "这:zhè"),
        correctAnswer = "我,节目。",
        audioToSpeak = "我看这期节目。"
    ),
    Exercise(
        id = "u61_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "期",
        targetPinyin = "qī",
        targetTranslation = "Periode / edisi",
        correctAnswer = "Periode / edisi",
        audioToSpeak = "期",
        pictureOptions = listOf(
            PictureOption("u61_s7_p1_opt1_1", "Periode / edisi", "", R.drawable.art_calendar_clock, true),
            PictureOption("u61_s7_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u61_s7_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u61_s7_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u61_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "期末",
        targetPinyin = "qīmò",
        targetTranslation = "Akhir semester",
        correctAnswer = "Akhir semester",
        audioToSpeak = "期末",
        pictureOptions = listOf(
            PictureOption("u61_s7_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u61_s7_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u61_s7_p1_opt2_1", "Akhir semester", "", R.drawable.art_calendar_clock, true),
            PictureOption("u61_s7_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u61_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s7_p1_m3_1", "期", "qī", "Periode / edisi"),
            MatchPairItem("u61_s7_p1_m3_2", "期末", "qīmò", "Akhir semester")
        )
    ),

    Exercise(
        id = "u61_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Periode / edisi",
        sentenceWithBlank = "期 (________)",
        targetHanzi = "期",
        targetPinyin = "qī",
        correctAnswer = "qi",
        keyboardKeys = listOf("q", "i", "a", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "期"
    ),

    Exercise(
        id = "u61_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Akhir semester",
        sentenceWithBlank = "期末 (________)",
        targetHanzi = "期末",
        targetPinyin = "qīmò",
        correctAnswer = "qimo",
        keyboardKeys = listOf("q", "i", "m", "o", "a", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "期末"
    ),

    Exercise(
        id = "u61_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "期末 快 到 了。",
        targetPinyin = "Qīmò kuài dào le.",
        targetTranslation = "Akhir semester segera tiba.",
        correctAnswer = "Akhir semester segera tiba.",
        audioToSpeak = "期末快到了。",
        options = listOf(
            "Akhir semester segera tiba.",
            "Mayoritas mahasiswa menyukai mata kuliah ini.",
            "Saya ingin mengajukan beasiswa.",
            "Kakak laki-laki adalah mahasiswa pascasarjana."
        )
    ),

    Exercise(
        id = "u61_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 看 这 期 节目。",
        targetPinyin = "Wǒ kàn zhè qī jiémù.",
        targetTranslation = "Saya menonton acara edisi ini.",
        correctAnswer = "Saya menonton acara edisi ini.",
        illustrationRes = 0,
        audioToSpeak = "我看这期节目。",
        options = listOf(
            "Saya menonton acara edisi ini.",
            "Setelah lulus, dia ingin pergi bekerja.",
            "Akhir semester segera tiba.",
            "Sebelum ujian akhir semester, semua orang sangat sibuk."
        )
    ),

    Exercise(
        id = "u61_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir semester segera tiba.",
        targetHanzi = "期末 快 到 了。",
        targetPinyin = "Qīmò kuài dào le.",
        wordChips = listOf("期末:Qīmò", "了。:le.", "到:dào", "快:kuài"),
        correctAnswer = "期末,快,到,了。",
        illustrationRes = 0,
        audioToSpeak = "期末快到了。"
    ),

    Exercise(
        id = "u61_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya menonton acara edisi ini.",
        targetHanzi = "我 看 这 期 节目。",
        targetPinyin = "Wǒ kàn zhè qī jiémù.",
        wordChips = listOf("我:Wǒ", "期:qī", "节目。:jiémù.", "这:zhè", "看:kàn"),
        correctAnswer = "我,看,这,期,节目。",
        audioToSpeak = "我看这期节目。"
    )
)

val bab61Stage7Part2Exercises = listOf(
    Exercise(
        id = "u61_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "期末",
        targetPinyin = "qīmò",
        targetTranslation = "Akhir semester",
        correctAnswer = "Akhir semester",
        audioToSpeak = "期末",
        pictureOptions = listOf(
            PictureOption("u61_s7_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u61_s7_p2_opt1_1", "Akhir semester", "", R.drawable.art_calendar_clock, true),
            PictureOption("u61_s7_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u61_s7_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u61_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "期",
        targetPinyin = "qī",
        targetTranslation = "Periode / edisi",
        correctAnswer = "Periode / edisi",
        audioToSpeak = "期",
        pictureOptions = listOf(
            PictureOption("u61_s7_p2_q2_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u61_s7_p2_q2_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u61_s7_p2_q2_pc1_opt2", "Periode / edisi", "", R.drawable.art_calendar_clock, true),
            PictureOption("u61_s7_p2_q2_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u61_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s7_p2_m2_1", "期", "qī", "Periode / edisi"),
            MatchPairItem("u61_s7_p2_m2_2", "期末", "qīmò", "Akhir semester")
        )
    ),

    Exercise(
        id = "u61_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Akhir semester",
        sentenceWithBlank = "期末 (________)",
        targetHanzi = "期末",
        targetPinyin = "qīmò",
        correctAnswer = "qimo",
        keyboardKeys = listOf("q", "i", "m", "o", "a", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "期末"
    ),

    Exercise(
        id = "u61_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "期末 考试 前， 大家 很 忙。",
        targetPinyin = "Qīmò kǎoshì qián, dàjiā hěn máng.",
        targetTranslation = "Sebelum ujian akhir semester, semua orang sangat sibuk.",
        correctAnswer = "Sebelum ujian akhir semester, semua orang sangat sibuk.",
        audioToSpeak = "期末考试前，大家很忙。",
        options = listOf(
            "Sebelum ujian akhir semester, semua orang sangat sibuk.",
            "Saya ingin mengajukan beasiswa.",
            "Kakak laki-laki adalah mahasiswa pascasarjana.",
            "Dia belajar giat dan mendapatkan beasiswa."
        )
    ),

    Exercise(
        id = "u61_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 期 杂志 内容 很 好。",
        targetPinyin = "Zhè qī zázhì nèiróng hěn hǎo.",
        targetTranslation = "Isi majalah edisi ini sangat bagus.",
        correctAnswer = "Isi majalah edisi ini sangat bagus.",
        illustrationRes = 0,
        audioToSpeak = "这期杂志内容很好。",
        options = listOf(
            "Isi majalah edisi ini sangat bagus.",
            "Akhir semester segera tiba.",
            "Saya menonton acara edisi ini.",
            "Sebelum ujian akhir semester, semua orang sangat sibuk."
        )
    ),

    Exercise(
        id = "u61_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum ujian akhir semester, semua orang sangat sibuk.",
        targetHanzi = "期末 考试 前， 大家 很 忙。",
        targetPinyin = "Qīmò kǎoshì qián, dàjiā hěn máng.",
        wordChips = listOf("忙。:máng.", "前，:qián,", "很:hěn", "考试:kǎoshì", "大家:dàjiā", "期末:Qīmò"),
        correctAnswer = "期末,考试,前，,大家,很,忙。",
        illustrationRes = 0,
        audioToSpeak = "期末考试前，大家很忙。"
    ),

    Exercise(
        id = "u61_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Isi majalah edisi ini sangat bagus.",
        targetHanzi = "这 期 杂志 内容 很 好。",
        targetPinyin = "Zhè qī zázhì nèiróng hěn hǎo.",
        wordChips = listOf("好。:hǎo.", "这:Zhè", "很:hěn", "杂志:zázhì", "期:qī", "内容:nèiróng"),
        correctAnswer = "这,期,杂志,内容,很,好。",
        audioToSpeak = "这期杂志内容很好。"
    )
)
