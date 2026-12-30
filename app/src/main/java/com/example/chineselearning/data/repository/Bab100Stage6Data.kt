package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab100Stage6Part1Exercises = listOf(
    Exercise(
        id = "u100_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你要好好休息。",
        targetPinyin = "Nǐ yào hǎohǎo xiūxi.",
        targetTranslation = "Kamu harus beristirahat dengan baik.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("休息。:xiūxi.", "好好:hǎohǎo", "要:yào", "你:Nǐ"),
        correctAnswer = "你,要,好好,休息。",
        audioToSpeak = "你要好好休息。"
    ),
    Exercise(
        id = "u100_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "吃饭之前要洗手。",
        targetPinyin = "Chīfàn zhīqián yào xǐshǒu.",
        targetTranslation = "Sebelum makan harus mencuci tangan.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("之前:zhīqián", "洗手。:xǐshǒu.", "要:yào", "吃饭:Chīfàn"),
        correctAnswer = "吃饭,之前,要,洗手。",
        audioToSpeak = "吃饭之前要洗手。"
    ),
    Exercise(
        id = "u100_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你要好好休息。",
        targetPinyin = "Nǐ yào hǎohǎo xiūxi.",
        targetTranslation = "Kamu harus beristirahat dengan baik.",
        sentenceWithBlank = "____ 要 好好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "休息。:xiūxi.", "好好:hǎohǎo", "要:yào"),
        correctAnswer = "你,休息。",
        audioToSpeak = "你要好好休息。"
    ),
    Exercise(
        id = "u100_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "吃饭之前要洗手。",
        targetPinyin = "Chīfàn zhīqián yào xǐshǒu.",
        targetTranslation = "Sebelum makan harus mencuci tangan.",
        sentenceWithBlank = "____ 之前 要 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("吃饭:Chīfàn", "洗手。:xǐshǒu.", "之前:zhīqián", "要:yào"),
        correctAnswer = "吃饭,洗手。",
        audioToSpeak = "吃饭之前要洗手。"
    ),
    Exercise(
        id = "u100_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "之前",
        targetPinyin = "zhīqián",
        targetTranslation = "Sebelumnya",
        correctAnswer = "Sebelumnya",
        audioToSpeak = "之前",
        pictureOptions = listOf(
            PictureOption("u100_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u100_s6_p1_opt1_1", "Sebelumnya", "", R.drawable.art_pos_front, true),
            PictureOption("u100_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u100_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u100_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "等到",
        targetPinyin = "děngdào",
        targetTranslation = "Sampai saatnya",
        correctAnswer = "Sampai saatnya",
        audioToSpeak = "等到",
        pictureOptions = listOf(
            PictureOption("u100_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u100_s6_p1_opt2_1", "Sampai saatnya", "", R.drawable.art_digi_internet, true),
            PictureOption("u100_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u100_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u100_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好好",
        targetPinyin = "hǎohǎo",
        targetTranslation = "Dengan saksama / baik-baik",
        correctAnswer = "Dengan saksama / baik-baik",
        audioToSpeak = "好好",
        pictureOptions = listOf(
            PictureOption("u100_s6_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u100_s6_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u100_s6_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u100_s6_p1_q3_pc1_opt2", "Dengan saksama / baik-baik", "", R.drawable.art_digi_internet, true)
        )
    ),
    Exercise(
        id = "u100_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s6_p1_m3_1", "之前", "zhīqián", "Sebelumnya"),
            MatchPairItem("u100_s6_p1_m3_2", "等到", "děngdào", "Sampai saatnya"),
            MatchPairItem("u100_s6_p1_m3_3", "好好", "hǎohǎo", "Dengan saksama / baik-baik")
        )
    ),

    Exercise(
        id = "u100_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sebelumnya",
        sentenceWithBlank = "之前 (________)",
        targetHanzi = "之前",
        targetPinyin = "zhīqián",
        correctAnswer = "zhiqian",
        keyboardKeys = listOf("z", "h", "i", "q", "a", "n", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "之前"
    ),

    Exercise(
        id = "u100_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sampai saatnya",
        sentenceWithBlank = "等到 (________)",
        targetHanzi = "等到",
        targetPinyin = "děngdào",
        correctAnswer = "dengdao",
        keyboardKeys = listOf("d", "e", "n", "g", "a", "o", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "等到"
    ),

    Exercise(
        id = "u100_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 要 好好 休息。",
        targetPinyin = "Nǐ yào hǎohǎo xiūxi.",
        targetTranslation = "Kamu harus beristirahat dengan baik.",
        correctAnswer = "Kamu harus beristirahat dengan baik.",
        audioToSpeak = "你要好好休息。",
        options = listOf(
            "Kamu harus beristirahat dengan baik.",
            "Jam tanganmu sangat akurat.",
            "Di sini kekurangan air, semua harus berhemat.",
            "Tas sekolah terlalu berat, aku bantu ya."
        )
    ),

    Exercise(
        id = "u100_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "吃饭 之前 要 洗手。",
        targetPinyin = "Chīfàn zhīqián yào xǐshǒu.",
        targetTranslation = "Sebelum makan harus mencuci tangan.",
        correctAnswer = "Sebelum makan harus mencuci tangan.",
        illustrationRes = 0,
        audioToSpeak = "吃饭之前要洗手。",
        options = listOf(
            "Sebelum makan harus mencuci tangan.",
            "Kamu harus beristirahat dengan baik.",
            "Sampai akhir pekan nanti kita pergi ke taman bersama.",
            "Sebelum ujian harus belajar mengulang dengan baik."
        )
    ),

    Exercise(
        id = "u100_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu harus beristirahat dengan baik.",
        targetHanzi = "你 要 好好 休息。",
        targetPinyin = "Nǐ yào hǎohǎo xiūxi.",
        wordChips = listOf("休息。:xiūxi.", "好好:hǎohǎo", "要:yào", "你:Nǐ"),
        correctAnswer = "你,要,好好,休息。",
        illustrationRes = 0,
        audioToSpeak = "你要好好休息。"
    ),

    Exercise(
        id = "u100_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum makan harus mencuci tangan.",
        targetHanzi = "吃饭 之前 要 洗手。",
        targetPinyin = "Chīfàn zhīqián yào xǐshǒu.",
        wordChips = listOf("之前:zhīqián", "洗手。:xǐshǒu.", "要:yào", "吃饭:Chīfàn"),
        correctAnswer = "吃饭,之前,要,洗手。",
        audioToSpeak = "吃饭之前要洗手。"
    )
)

val bab100Stage6Part2Exercises = listOf(
    Exercise(
        id = "u100_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "等到",
        targetPinyin = "děngdào",
        targetTranslation = "Sampai saatnya",
        correctAnswer = "Sampai saatnya",
        audioToSpeak = "等到",
        pictureOptions = listOf(
            PictureOption("u100_s6_p2_opt1_1", "Sampai saatnya", "", R.drawable.art_digi_internet, true),
            PictureOption("u100_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u100_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u100_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u100_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "好好",
        targetPinyin = "hǎohǎo",
        targetTranslation = "Dengan saksama / baik-baik",
        correctAnswer = "Dengan saksama / baik-baik",
        audioToSpeak = "好好",
        pictureOptions = listOf(
            PictureOption("u100_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u100_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u100_s6_p2_opt2_1", "Dengan saksama / baik-baik", "", R.drawable.art_digi_internet, true),
            PictureOption("u100_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u100_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "之前",
        targetPinyin = "zhīqián",
        targetTranslation = "Sebelumnya",
        correctAnswer = "Sebelumnya",
        audioToSpeak = "之前",
        pictureOptions = listOf(
            PictureOption("u100_s6_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u100_s6_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u100_s6_p2_q3_pc1_opt3", "Sebelumnya", "", R.drawable.art_pos_front, true),
            PictureOption("u100_s6_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u100_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u100_s6_p2_m3_1", "之前", "zhīqián", "Sebelumnya"),
            MatchPairItem("u100_s6_p2_m3_2", "等到", "děngdào", "Sampai saatnya"),
            MatchPairItem("u100_s6_p2_m3_3", "好好", "hǎohǎo", "Dengan saksama / baik-baik")
        )
    ),

    Exercise(
        id = "u100_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sampai saatnya",
        sentenceWithBlank = "等到 (________)",
        targetHanzi = "等到",
        targetPinyin = "děngdào",
        correctAnswer = "dengdao",
        keyboardKeys = listOf("d", "e", "n", "g", "a", "o", "i", "u", "h", "s", "t", "l"),
        audioToSpeak = "等到"
    ),

    Exercise(
        id = "u100_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Dengan saksama / baik-baik",
        sentenceWithBlank = "好好 (________)",
        targetHanzi = "好好",
        targetPinyin = "hǎohǎo",
        correctAnswer = "haohao",
        keyboardKeys = listOf("h", "a", "o", "e", "i", "u", "n", "g", "s", "t", "l", "m"),
        audioToSpeak = "好好"
    ),

    Exercise(
        id = "u100_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "等到 周末 我们 一起 去 公园。",
        targetPinyin = "Děngdào zhōumò wǒmen yìqǐ qù gōngyuán.",
        targetTranslation = "Sampai akhir pekan nanti kita pergi ke taman bersama.",
        correctAnswer = "Sampai akhir pekan nanti kita pergi ke taman bersama.",
        audioToSpeak = "等到周末我们一起去公园。",
        options = listOf(
            "Sampai akhir pekan nanti kita pergi ke taman bersama.",
            "Di sini kekurangan air, semua harus berhemat.",
            "Tas sekolah terlalu berat, aku bantu ya.",
            "Aku membeli apel dan buah-buahan lain."
        )
    ),

    Exercise(
        id = "u100_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "考试 之前 要 好好 复习。",
        targetPinyin = "Kǎoshì zhīqián yào hǎohǎo fùxí.",
        targetTranslation = "Sebelum ujian harus belajar mengulang dengan baik.",
        correctAnswer = "Sebelum ujian harus belajar mengulang dengan baik.",
        illustrationRes = 0,
        audioToSpeak = "考试之前要好好复习。",
        options = listOf(
            "Sebelum ujian harus belajar mengulang dengan baik.",
            "Sebelum makan harus mencuci tangan.",
            "Sampai akhir pekan nanti kita pergi ke taman bersama.",
            "Di sana ada sebatang pohon."
        )
    ),

    Exercise(
        id = "u100_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sampai akhir pekan nanti kita pergi ke taman bersama.",
        targetHanzi = "等到 周末 我们 一起 去 公园。",
        targetPinyin = "Děngdào zhōumò wǒmen yìqǐ qù gōngyuán.",
        wordChips = listOf("等到:Děngdào", "我们:wǒmen", "公园。:gōngyuán.", "去:qù", "一起:yìqǐ", "周末:zhōumò"),
        correctAnswer = "等到,周末,我们,一起,去,公园。",
        illustrationRes = 0,
        audioToSpeak = "等到周末我们一起去公园。"
    ),

    Exercise(
        id = "u100_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum ujian harus belajar mengulang dengan baik.",
        targetHanzi = "考试 之前 要 好好 复习。",
        targetPinyin = "Kǎoshì zhīqián yào hǎohǎo fùxí.",
        wordChips = listOf("考试:Kǎoshì", "复习。:fùxí.", "要:yào", "之前:zhīqián", "好好:hǎohǎo"),
        correctAnswer = "考试,之前,要,好好,复习。",
        audioToSpeak = "考试之前要好好复习。"
    )
)
