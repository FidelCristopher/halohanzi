package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab207Stage3Part1Exercises = listOf(
    Exercise(
        id = "u207_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你的鞋带散了快蹲下来系好",
        targetPinyin = "Nǐ de xiédài sǎn le kuài dūnxiàlái jì hǎo",
        targetTranslation = "Tali sepatumu lepas, cepat jongkok dan ikat.",
        dialogueSpeakerText = "会议散了以后我们一起去吃饭",
        dialogueSpeakerPinyin = "Huìyì sàn le yǐhòu wǒmen yìqǐ qù chīfàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("鞋带:xiédài", "的:de", "快:kuài", "散:sǎn", "蹲下来:dūnxiàlái", "好:hǎo", "你:Nǐ", "了:le", "系:jì"),
        correctAnswer = "你,的,鞋带,散,了,快,蹲下来,系,好",
        audioToSpeak = "你的鞋带散了快蹲下来系好"
    ),
    Exercise(
        id = "u207_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "会议散了以后我们一起去吃饭",
        targetPinyin = "Huìyì sàn le yǐhòu wǒmen yìqǐ qù chīfàn",
        targetTranslation = "Setelah rapat bubar ayo kita makan bersama.",
        dialogueSpeakerText = "你的鞋带散了快蹲下来系好",
        dialogueSpeakerPinyin = "Nǐ de xiédài sǎn le kuài dūnxiàlái jì hǎo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吃饭:chīfàn", "了:le", "会议:Huìyì", "去:qù", "以后:yǐhòu", "我们:wǒmen", "散:sàn", "一起:yìqǐ"),
        correctAnswer = "会议,散,了,以后,我们,一起,去,吃饭",
        audioToSpeak = "会议散了以后我们一起去吃饭"
    ),
    Exercise(
        id = "u207_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你的鞋带散了快蹲下来系好",
        targetPinyin = "Nǐ de xiédài sǎn le kuài dūnxiàlái jì hǎo",
        targetTranslation = "Tali sepatumu lepas, cepat jongkok dan ikat.",
        sentenceWithBlank = "____ 的 鞋带 散 了 快 蹲下来 系 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "好:hǎo", "鞋带:xiédài", "的:de"),
        correctAnswer = "你,好",
        audioToSpeak = "你的鞋带散了快蹲下来系好"
    ),
    Exercise(
        id = "u207_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "会议散了以后我们一起去吃饭",
        targetPinyin = "Huìyì sàn le yǐhòu wǒmen yìqǐ qù chīfàn",
        targetTranslation = "Setelah rapat bubar ayo kita makan bersama.",
        sentenceWithBlank = "____ 散 了 以后 我们 一起 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("会议:Huìyì", "吃饭:chīfàn", "了:le", "去:qù"),
        correctAnswer = "会议,吃饭",
        audioToSpeak = "会议散了以后我们一起去吃饭"
    ),
    Exercise(
        id = "u207_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "散",
        targetPinyin = "sǎn",
        targetTranslation = "terurai",
        correctAnswer = "terurai",
        audioToSpeak = "散",
        pictureOptions = listOf(
            PictureOption("u207_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u207_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u207_s3_p1_opt1_1", "terurai", "", R.drawable.art_pos_out, true),
            PictureOption("u207_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u207_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "散",
        targetPinyin = "sàn",
        targetTranslation = "bubar / menyebar",
        correctAnswer = "bubar / menyebar",
        audioToSpeak = "散",
        pictureOptions = listOf(
            PictureOption("u207_s3_p1_opt2_1", "bubar / menyebar", "", R.drawable.art_pos_out, true),
            PictureOption("u207_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u207_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u207_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u207_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "散发",
        targetPinyin = "sànfā",
        targetTranslation = "memancarkan",
        correctAnswer = "memancarkan",
        audioToSpeak = "散发",
        pictureOptions = listOf(
            PictureOption("u207_s3_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u207_s3_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u207_s3_p1_q3_pc1_opt2", "memancarkan", "", R.drawable.art_pos_out, true),
            PictureOption("u207_s3_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u207_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u207_s3_p1_m3_1", "散", "sǎn", "terurai"),
            MatchPairItem("u207_s3_p1_m3_2", "散", "sàn", "bubar / menyebar"),
            MatchPairItem("u207_s3_p1_m3_3", "散发", "sànfā", "memancarkan")
        )
    ),

    Exercise(
        id = "u207_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terurai",
        sentenceWithBlank = "散 (________)",
        targetHanzi = "散",
        targetPinyin = "sǎn",
        correctAnswer = "san",
        keyboardKeys = listOf("s", "a", "n", "e", "i", "o", "u", "g", "h", "t", "l", "m"),
        audioToSpeak = "散"
    ),

    Exercise(
        id = "u207_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bubar / menyebar",
        sentenceWithBlank = "散 (________)",
        targetHanzi = "散",
        targetPinyin = "sàn",
        correctAnswer = "san",
        keyboardKeys = listOf("s", "a", "n", "e", "i", "o", "u", "g", "h", "t", "l", "m"),
        audioToSpeak = "散"
    ),

    Exercise(
        id = "u207_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 的 鞋带 散 了 快 蹲下来 系 好",
        targetPinyin = "Nǐ de xiédài sǎn le kuài dūnxiàlái jì hǎo",
        targetTranslation = "Tali sepatumu lepas, cepat jongkok dan ikat.",
        correctAnswer = "Tali sepatumu lepas, cepat jongkok dan ikat.",
        audioToSpeak = "你的鞋带散了快蹲下来系好",
        options = listOf(
            "Tali sepatumu lepas, cepat jongkok dan ikat.",
            "Gulung poster ini perlahan lalu masukkan ke dalam tas.",
            "Setelah rapat bubar ayo kita makan bersama.",
            "Roti yang baru keluar oven memancarkan aroma menggoda."
        )
    ),

    Exercise(
        id = "u207_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "会议 散 了 以后 我们 一起 去 吃饭",
        targetPinyin = "Huìyì sàn le yǐhòu wǒmen yìqǐ qù chīfàn",
        targetTranslation = "Setelah rapat bubar ayo kita makan bersama.",
        correctAnswer = "Setelah rapat bubar ayo kita makan bersama.",
        illustrationRes = 0,
        audioToSpeak = "会议散了以后我们一起去吃饭",
        options = listOf(
            "Setelah rapat bubar ayo kita makan bersama.",
            "Saat belajar jangan lihat ponsel agar fokus tidak terpecah.",
            "Saat makan anggur bijinya harus dikeluarkan.",
            "Dia mabuk laut di kapal, tidak nyaman sampai ingin muntah."
        )
    ),

    Exercise(
        id = "u207_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tali sepatumu lepas, cepat jongkok dan ikat.",
        targetHanzi = "你 的 鞋带 散 了 快 蹲下来 系 好",
        targetPinyin = "Nǐ de xiédài sǎn le kuài dūnxiàlái jì hǎo",
        wordChips = listOf("鞋带:xiédài", "的:de", "快:kuài", "散:sǎn", "蹲下来:dūnxiàlái", "好:hǎo", "你:Nǐ", "了:le", "系:jì"),
        correctAnswer = "你,的,鞋带,散,了,快,蹲下来,系,好",
        illustrationRes = 0,
        audioToSpeak = "你的鞋带散了快蹲下来系好"
    ),

    Exercise(
        id = "u207_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah rapat bubar ayo kita makan bersama.",
        targetHanzi = "会议 散 了 以后 我们 一起 去 吃饭",
        targetPinyin = "Huìyì sàn le yǐhòu wǒmen yìqǐ qù chīfàn",
        wordChips = listOf("吃饭:chīfàn", "了:le", "会议:Huìyì", "去:qù", "以后:yǐhòu", "我们:wǒmen", "散:sàn", "一起:yìqǐ"),
        correctAnswer = "会议,散,了,以后,我们,一起,去,吃饭",
        audioToSpeak = "会议散了以后我们一起去吃饭"
    )
)

val bab207Stage3Part2Exercises = listOf(
    Exercise(
        id = "u207_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "散",
        targetPinyin = "sàn",
        targetTranslation = "bubar / menyebar",
        correctAnswer = "bubar / menyebar",
        audioToSpeak = "散",
        pictureOptions = listOf(
            PictureOption("u207_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u207_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u207_s3_p2_opt1_1", "bubar / menyebar", "", R.drawable.art_pos_out, true),
            PictureOption("u207_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u207_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "散发",
        targetPinyin = "sànfā",
        targetTranslation = "memancarkan",
        correctAnswer = "memancarkan",
        audioToSpeak = "散发",
        pictureOptions = listOf(
            PictureOption("u207_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u207_s3_p2_opt2_1", "memancarkan", "", R.drawable.art_pos_out, true),
            PictureOption("u207_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u207_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u207_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u207_s3_p2_m3_1", "散", "sǎn", "terurai"),
            MatchPairItem("u207_s3_p2_m3_2", "散", "sàn", "bubar / menyebar"),
            MatchPairItem("u207_s3_p2_m3_3", "散发", "sànfā", "memancarkan")
        )
    ),

    Exercise(
        id = "u207_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bubar / menyebar",
        sentenceWithBlank = "散 (________)",
        targetHanzi = "散",
        targetPinyin = "sàn",
        correctAnswer = "san",
        keyboardKeys = listOf("s", "a", "n", "e", "i", "o", "u", "g", "h", "t", "l", "m"),
        audioToSpeak = "散"
    ),

    Exercise(
        id = "u207_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memancarkan",
        sentenceWithBlank = "散发 (________)",
        targetHanzi = "散发",
        targetPinyin = "sànfā",
        correctAnswer = "sanfa",
        keyboardKeys = listOf("s", "a", "n", "f", "e", "i", "o", "u", "g", "h", "t", "l"),
        audioToSpeak = "散发"
    ),

    Exercise(
        id = "u207_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚 出炉 的 面包 散发 着 诱人 的 香味",
        targetPinyin = "Gāng chūlú de miànbāo sànfā zhe yòurén de xiāngwèi",
        targetTranslation = "Roti yang baru keluar oven memancarkan aroma menggoda.",
        correctAnswer = "Roti yang baru keluar oven memancarkan aroma menggoda.",
        audioToSpeak = "刚出炉的面包散发着诱人的香味",
        options = listOf(
            "Roti yang baru keluar oven memancarkan aroma menggoda.",
            "Tali sepatumu lepas, cepat jongkok dan ikat.",
            "Setelah rapat bubar ayo kita makan bersama.",
            "Hujan berhenti, awan gelap di langit perlahan bubar."
        )
    ),

    Exercise(
        id = "u207_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "雨 停 了 天空 中 的 乌云 慢慢 散 去",
        targetPinyin = "Yǔ tíng le tiānkōng zhōng de wūyún mànmàn sàn qù",
        targetTranslation = "Hujan berhenti, awan gelap di langit perlahan bubar.",
        correctAnswer = "Hujan berhenti, awan gelap di langit perlahan bubar.",
        illustrationRes = 0,
        audioToSpeak = "雨停了天空中的乌云慢慢散去",
        options = listOf(
            "Hujan berhenti, awan gelap di langit perlahan bubar.",
            "Saat makan anggur bijinya harus dikeluarkan.",
            "Dia mabuk laut di kapal, tidak nyaman sampai ingin muntah.",
            "Jangan meludah sembarangan, jagalah kebersihan umum."
        )
    ),

    Exercise(
        id = "u207_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Roti yang baru keluar oven memancarkan aroma menggoda.",
        targetHanzi = "刚 出炉 的 面包 散发 着 诱人 的 香味",
        targetPinyin = "Gāng chūlú de miànbāo sànfā zhe yòurén de xiāngwèi",
        wordChips = listOf("刚:Gāng", "出炉:chūlú", "的:de", "散发:sànfā", "的:de", "面包:miànbāo", "着:zhe", "诱人:yòurén", "香味:xiāngwèi"),
        correctAnswer = "刚,出炉,的,面包,散发,着,诱人,的,香味",
        illustrationRes = 0,
        audioToSpeak = "刚出炉的面包散发着诱人的香味"
    ),

    Exercise(
        id = "u207_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hujan berhenti, awan gelap di langit perlahan bubar.",
        targetHanzi = "雨 停 了 天空 中 的 乌云 慢慢 散 去",
        targetPinyin = "Yǔ tíng le tiānkōng zhōng de wūyún mànmàn sàn qù",
        wordChips = listOf("的:de", "雨:Yǔ", "中:zhōng", "天空:tiānkōng", "去:qù", "散:sàn", "了:le", "停:tíng", "乌云:wūyún", "慢慢:mànmàn"),
        correctAnswer = "雨,停,了,天空,中,的,乌云,慢慢,散,去",
        audioToSpeak = "雨停了天空中的乌云慢慢散去"
    )
)
