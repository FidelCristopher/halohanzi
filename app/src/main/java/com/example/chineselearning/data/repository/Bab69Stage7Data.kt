package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab69Stage7Part1Exercises = listOf(
    Exercise(
        id = "u69_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "有问题请举手。",
        targetPinyin = "Yǒu wèntí qǐng jǔshǒu.",
        targetTranslation = "Jika ada pertanyaan silakan angkat tangan.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有:Yǒu", "问题:wèntí", "举手。:jǔshǒu.", "请:qǐng"),
        correctAnswer = "有,问题,请,举手。",
        audioToSpeak = "有问题请举手。"
    ),
    Exercise(
        id = "u69_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请抬头看黑板。",
        targetPinyin = "Qǐng táitóu kàn hēibǎn.",
        targetTranslation = "Silakan angkat kepala melihat papan tulis.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("抬头:táitóu", "请:Qǐng", "黑板。:hēibǎn.", "看:kàn"),
        correctAnswer = "请,抬头,看,黑板。",
        audioToSpeak = "请抬头看黑板。"
    ),
    Exercise(
        id = "u69_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "有问题请举手。",
        targetPinyin = "Yǒu wèntí qǐng jǔshǒu.",
        targetTranslation = "Jika ada pertanyaan silakan angkat tangan.",
        sentenceWithBlank = "____ 问题 请 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("有:Yǒu", "举手。:jǔshǒu.", "问题:wèntí", "请:qǐng"),
        correctAnswer = "有,举手。",
        audioToSpeak = "有问题请举手。"
    ),
    Exercise(
        id = "u69_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请抬头看黑板。",
        targetPinyin = "Qǐng táitóu kàn hēibǎn.",
        targetTranslation = "Silakan angkat kepala melihat papan tulis.",
        sentenceWithBlank = "____ 抬头 看 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "黑板。:hēibǎn.", "抬头:táitóu", "看:kàn"),
        correctAnswer = "请,黑板。",
        audioToSpeak = "请抬头看黑板。"
    ),
    Exercise(
        id = "u69_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "举",
        targetPinyin = "jǔ",
        targetTranslation = "Mengangkat / beri contoh",
        correctAnswer = "Mengangkat / beri contoh",
        audioToSpeak = "举",
        pictureOptions = listOf(
            PictureOption("u69_s7_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u69_s7_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u69_s7_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u69_s7_p1_opt1_1", "Mengangkat / beri contoh", "", R.drawable.art_pos_up, true)
        )
    ),

    Exercise(
        id = "u69_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抬头",
        targetPinyin = "táitóu",
        targetTranslation = "Mengangkat kepala",
        correctAnswer = "Mengangkat kepala",
        audioToSpeak = "抬头",
        pictureOptions = listOf(
            PictureOption("u69_s7_p1_opt2_1", "Mengangkat kepala", "", R.drawable.art_pos_up, true),
            PictureOption("u69_s7_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u69_s7_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u69_s7_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u69_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s7_p1_m3_1", "举", "jǔ", "Mengangkat / beri contoh"),
            MatchPairItem("u69_s7_p1_m3_2", "抬头", "táitóu", "Mengangkat kepala")
        )
    ),

    Exercise(
        id = "u69_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengangkat / beri contoh",
        sentenceWithBlank = "举 (________)",
        targetHanzi = "举",
        targetPinyin = "jǔ",
        correctAnswer = "ju",
        keyboardKeys = listOf("j", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "举"
    ),

    Exercise(
        id = "u69_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengangkat kepala",
        sentenceWithBlank = "抬头 (________)",
        targetHanzi = "抬头",
        targetPinyin = "táitóu",
        correctAnswer = "taitou",
        keyboardKeys = listOf("t", "a", "i", "o", "u", "e", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "抬头"
    ),

    Exercise(
        id = "u69_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "有 问题 请 举手。",
        targetPinyin = "Yǒu wèntí qǐng jǔshǒu.",
        targetTranslation = "Jika ada pertanyaan silakan angkat tangan.",
        correctAnswer = "Jika ada pertanyaan silakan angkat tangan.",
        audioToSpeak = "有问题请举手。",
        options = listOf(
            "Jika ada pertanyaan silakan angkat tangan.",
            "Rapat hari ini berjalan dengan sangat lancar.",
            "Ini adalah langkah pertama.",
            "Dia mengajukan saran."
        )
    ),

    Exercise(
        id = "u69_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 抬头 看 黑板。",
        targetPinyin = "Qǐng táitóu kàn hēibǎn.",
        targetTranslation = "Silakan angkat kepala melihat papan tulis.",
        correctAnswer = "Silakan angkat kepala melihat papan tulis.",
        illustrationRes = 0,
        audioToSpeak = "请抬头看黑板。",
        options = listOf(
            "Silakan angkat kepala melihat papan tulis.",
            "Sudah hujan, ayo kita cepat-cepat pulang.",
            "Jika ada pertanyaan silakan angkat tangan.",
            "Guru memberikan sebuah contoh yang bagus."
        )
    ),

    Exercise(
        id = "u69_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika ada pertanyaan silakan angkat tangan.",
        targetHanzi = "有 问题 请 举手。",
        targetPinyin = "Yǒu wèntí qǐng jǔshǒu.",
        wordChips = listOf("有:Yǒu", "问题:wèntí", "举手。:jǔshǒu.", "请:qǐng"),
        correctAnswer = "有,问题,请,举手。",
        illustrationRes = 0,
        audioToSpeak = "有问题请举手。"
    ),

    Exercise(
        id = "u69_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan angkat kepala melihat papan tulis.",
        targetHanzi = "请 抬头 看 黑板。",
        targetPinyin = "Qǐng táitóu kàn hēibǎn.",
        wordChips = listOf("抬头:táitóu", "请:Qǐng", "黑板。:hēibǎn.", "看:kàn"),
        correctAnswer = "请,抬头,看,黑板。",
        audioToSpeak = "请抬头看黑板。"
    )
)

val bab69Stage7Part2Exercises = listOf(
    Exercise(
        id = "u69_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抬头",
        targetPinyin = "táitóu",
        targetTranslation = "Mengangkat kepala",
        correctAnswer = "Mengangkat kepala",
        audioToSpeak = "抬头",
        pictureOptions = listOf(
            PictureOption("u69_s7_p2_opt1_1", "Mengangkat kepala", "", R.drawable.art_pos_up, true),
            PictureOption("u69_s7_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u69_s7_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u69_s7_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u69_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "举",
        targetPinyin = "jǔ",
        targetTranslation = "Mengangkat / beri contoh",
        correctAnswer = "Mengangkat / beri contoh",
        audioToSpeak = "举",
        pictureOptions = listOf(
            PictureOption("u69_s7_p2_q2_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u69_s7_p2_q2_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u69_s7_p2_q2_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u69_s7_p2_q2_pc1_opt3", "Mengangkat / beri contoh", "", R.drawable.art_pos_up, true)
        )
    ),
    Exercise(
        id = "u69_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s7_p2_m2_1", "举", "jǔ", "Mengangkat / beri contoh"),
            MatchPairItem("u69_s7_p2_m2_2", "抬头", "táitóu", "Mengangkat kepala")
        )
    ),

    Exercise(
        id = "u69_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengangkat kepala",
        sentenceWithBlank = "抬头 (________)",
        targetHanzi = "抬头",
        targetPinyin = "táitóu",
        correctAnswer = "taitou",
        keyboardKeys = listOf("t", "a", "i", "o", "u", "e", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "抬头"
    ),

    Exercise(
        id = "u69_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 举 了 一个 好 例子。",
        targetPinyin = "Lǎoshī jǔ le yīgè hǎo lìzi.",
        targetTranslation = "Guru memberikan sebuah contoh yang bagus.",
        correctAnswer = "Guru memberikan sebuah contoh yang bagus.",
        audioToSpeak = "老师举了一个好例子。",
        options = listOf(
            "Guru memberikan sebuah contoh yang bagus.",
            "Ini adalah langkah pertama.",
            "Dia mengajukan saran.",
            "Kita harus bekerja sesuai standar."
        )
    ),

    Exercise(
        id = "u69_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 抬头 看了看 天上 的 云。",
        targetPinyin = "Tā táitóu kànlekàn tiānshàng de yún.",
        targetTranslation = "Dia menengadah melihat awan di langit.",
        correctAnswer = "Dia menengadah melihat awan di langit.",
        illustrationRes = 0,
        audioToSpeak = "他抬头看了看天上的云。",
        options = listOf(
            "Dia menengadah melihat awan di langit.",
            "Jika ada pertanyaan silakan angkat tangan.",
            "Silakan angkat kepala melihat papan tulis.",
            "Guru memberikan sebuah contoh yang bagus."
        )
    ),

    Exercise(
        id = "u69_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru memberikan sebuah contoh yang bagus.",
        targetHanzi = "老师 举 了 一个 好 例子。",
        targetPinyin = "Lǎoshī jǔ le yīgè hǎo lìzi.",
        wordChips = listOf("好:hǎo", "老师:Lǎoshī", "一个:yīgè", "举:jǔ", "例子。:lìzi.", "了:le"),
        correctAnswer = "老师,举,了,一个,好,例子。",
        illustrationRes = 0,
        audioToSpeak = "老师举了一个好例子。"
    ),

    Exercise(
        id = "u69_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menengadah melihat awan di langit.",
        targetHanzi = "他 抬头 看了看 天上 的 云。",
        targetPinyin = "Tā táitóu kànlekàn tiānshàng de yún.",
        wordChips = listOf("看了看:kànlekàn", "云。:yún.", "天上:tiānshàng", "抬头:táitóu", "的:de", "他:Tā"),
        correctAnswer = "他,抬头,看了看,天上,的,云。",
        audioToSpeak = "他抬头看了看天上的云。"
    )
)
