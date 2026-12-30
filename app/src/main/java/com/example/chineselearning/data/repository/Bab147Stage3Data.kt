package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab147Stage3Part1Exercises = listOf(
    Exercise(
        id = "u147_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他很会表达。",
        targetPinyin = "Tā hěn huì biǎodá.",
        targetTranslation = "Dia pandai mengekspresikan diri.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "表达。:biǎodá.", "他:Tā", "会:huì"),
        correctAnswer = "他,很,会,表达。",
        audioToSpeak = "他很会表达。"
    ),
    Exercise(
        id = "u147_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我代表大家发言。",
        targetPinyin = "Wǒ dàibiǎo dàjiā fāyán.",
        targetTranslation = "Saya berbicara mewakili semua orang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("大家:dàjiā", "发言。:fāyán.", "我:Wǒ", "代表:dàibiǎo"),
        correctAnswer = "我,代表,大家,发言。",
        audioToSpeak = "我代表大家发言。"
    ),
    Exercise(
        id = "u147_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他很会表达。",
        targetPinyin = "Tā hěn huì biǎodá.",
        targetTranslation = "Dia pandai mengekspresikan diri.",
        sentenceWithBlank = "____ 很 会 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "表达。:biǎodá.", "很:hěn", "会:huì"),
        correctAnswer = "他,表达。",
        audioToSpeak = "他很会表达。"
    ),
    Exercise(
        id = "u147_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我代表大家发言。",
        targetPinyin = "Wǒ dàibiǎo dàjiā fāyán.",
        targetTranslation = "Saya berbicara mewakili semua orang.",
        sentenceWithBlank = "____ 代表 大家 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "发言。:fāyán.", "大家:dàjiā", "代表:dàibiǎo"),
        correctAnswer = "我,发言。",
        audioToSpeak = "我代表大家发言。"
    ),
    Exercise(
        id = "u147_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表达",
        targetPinyin = "biǎodá",
        targetTranslation = "Mengekspresikan",
        correctAnswer = "Mengekspresikan",
        audioToSpeak = "表达",
        pictureOptions = listOf(
            PictureOption("u147_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u147_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u147_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u147_s3_p1_opt1_1", "Mengekspresikan", "", R.drawable.art_time_clock, true)
        )
    ),

    Exercise(
        id = "u147_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表明",
        targetPinyin = "biǎomíng",
        targetTranslation = "Menunjukkan",
        correctAnswer = "Menunjukkan",
        audioToSpeak = "表明",
        pictureOptions = listOf(
            PictureOption("u147_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u147_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u147_s3_p1_opt2_1", "Menunjukkan", "", R.drawable.art_time_clock, true),
            PictureOption("u147_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u147_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "代表",
        targetPinyin = "dàibiǎo",
        targetTranslation = "Mewakili / perwakilan",
        correctAnswer = "Mewakili / perwakilan",
        audioToSpeak = "代表",
        pictureOptions = listOf(
            PictureOption("u147_s3_p1_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u147_s3_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u147_s3_p1_q3_pc1_opt3", "Mewakili / perwakilan", "", R.drawable.art_time_clock, true),
            PictureOption("u147_s3_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u147_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s3_p1_m3_1", "表达", "biǎodá", "Mengekspresikan"),
            MatchPairItem("u147_s3_p1_m3_2", "表明", "biǎomíng", "Menunjukkan"),
            MatchPairItem("u147_s3_p1_m3_3", "代表", "dàibiǎo", "Mewakili / perwakilan")
        )
    ),

    Exercise(
        id = "u147_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengekspresikan",
        sentenceWithBlank = "表达 (________)",
        targetHanzi = "表达",
        targetPinyin = "biǎodá",
        correctAnswer = "biaoda",
        keyboardKeys = listOf("b", "i", "a", "o", "d", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "表达"
    ),

    Exercise(
        id = "u147_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menunjukkan",
        sentenceWithBlank = "表明 (________)",
        targetHanzi = "表明",
        targetPinyin = "biǎomíng",
        correctAnswer = "biaoming",
        keyboardKeys = listOf("b", "i", "a", "o", "m", "n", "g", "e", "u", "h", "s", "t"),
        audioToSpeak = "表明"
    ),

    Exercise(
        id = "u147_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 很 会 表达。",
        targetPinyin = "Tā hěn huì biǎodá.",
        targetTranslation = "Dia pandai mengekspresikan diri.",
        correctAnswer = "Dia pandai mengekspresikan diri.",
        audioToSpeak = "他很会表达。",
        options = listOf(
            "Dia pandai mengekspresikan diri.",
            "Adik perempuan berlatih menulis Mandarin setiap hari.",
            "Saya berbicara mewakili semua orang.",
            "Data menunjukkan situasinya sedang membaik."
        )
    ),

    Exercise(
        id = "u147_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 代表 大家 发言。",
        targetPinyin = "Wǒ dàibiǎo dàjiā fāyán.",
        targetTranslation = "Saya berbicara mewakili semua orang.",
        correctAnswer = "Saya berbicara mewakili semua orang.",
        illustrationRes = 0,
        audioToSpeak = "我代表大家发言。",
        options = listOf(
            "Saya berbicara mewakili semua orang.",
            "Struktur artikelnya sangat jelas.",
            "Tolong buat catatan dengan baik.",
            "Beberapa bagian ini membentuk kesatuan."
        )
    ),

    Exercise(
        id = "u147_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia pandai mengekspresikan diri.",
        targetHanzi = "他 很 会 表达。",
        targetPinyin = "Tā hěn huì biǎodá.",
        wordChips = listOf("很:hěn", "表达。:biǎodá.", "他:Tā", "会:huì"),
        correctAnswer = "他,很,会,表达。",
        illustrationRes = 0,
        audioToSpeak = "他很会表达。"
    ),

    Exercise(
        id = "u147_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya berbicara mewakili semua orang.",
        targetHanzi = "我 代表 大家 发言。",
        targetPinyin = "Wǒ dàibiǎo dàjiā fāyán.",
        wordChips = listOf("大家:dàjiā", "发言。:fāyán.", "我:Wǒ", "代表:dàibiǎo"),
        correctAnswer = "我,代表,大家,发言。",
        audioToSpeak = "我代表大家发言。"
    )
)

val bab147Stage3Part2Exercises = listOf(
    Exercise(
        id = "u147_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表明",
        targetPinyin = "biǎomíng",
        targetTranslation = "Menunjukkan",
        correctAnswer = "Menunjukkan",
        audioToSpeak = "表明",
        pictureOptions = listOf(
            PictureOption("u147_s3_p2_opt1_1", "Menunjukkan", "", R.drawable.art_time_clock, true),
            PictureOption("u147_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u147_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u147_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u147_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "代表",
        targetPinyin = "dàibiǎo",
        targetTranslation = "Mewakili / perwakilan",
        correctAnswer = "Mewakili / perwakilan",
        audioToSpeak = "代表",
        pictureOptions = listOf(
            PictureOption("u147_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u147_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u147_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u147_s3_p2_opt2_1", "Mewakili / perwakilan", "", R.drawable.art_time_clock, true)
        )
    ),

    Exercise(
        id = "u147_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表达",
        targetPinyin = "biǎodá",
        targetTranslation = "Mengekspresikan",
        correctAnswer = "Mengekspresikan",
        audioToSpeak = "表达",
        pictureOptions = listOf(
            PictureOption("u147_s3_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u147_s3_p2_q3_pc1_opt2", "Mengekspresikan", "", R.drawable.art_time_clock, true),
            PictureOption("u147_s3_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u147_s3_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u147_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u147_s3_p2_m3_1", "表达", "biǎodá", "Mengekspresikan"),
            MatchPairItem("u147_s3_p2_m3_2", "表明", "biǎomíng", "Menunjukkan"),
            MatchPairItem("u147_s3_p2_m3_3", "代表", "dàibiǎo", "Mewakili / perwakilan")
        )
    ),

    Exercise(
        id = "u147_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menunjukkan",
        sentenceWithBlank = "表明 (________)",
        targetHanzi = "表明",
        targetPinyin = "biǎomíng",
        correctAnswer = "biaoming",
        keyboardKeys = listOf("b", "i", "a", "o", "m", "n", "g", "e", "u", "h", "s", "t"),
        audioToSpeak = "表明"
    ),

    Exercise(
        id = "u147_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mewakili / perwakilan",
        sentenceWithBlank = "代表 (________)",
        targetHanzi = "代表",
        targetPinyin = "dàibiǎo",
        correctAnswer = "daibiao",
        keyboardKeys = listOf("d", "a", "i", "b", "o", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "代表"
    ),

    Exercise(
        id = "u147_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "数据 表明 情况 在 好转。",
        targetPinyin = "Shùjù biǎomíng qíngkuàng zài hǎozhuǎn.",
        targetTranslation = "Data menunjukkan situasinya sedang membaik.",
        correctAnswer = "Data menunjukkan situasinya sedang membaik.",
        audioToSpeak = "数据表明情况在好转。",
        options = listOf(
            "Data menunjukkan situasinya sedang membaik.",
            "Dia pandai mengekspresikan diri.",
            "Saya berbicara mewakili semua orang.",
            "Buket bunga ini mewakili ketulusan saya."
        )
    ),

    Exercise(
        id = "u147_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这束 花 代表 我 的 心意。",
        targetPinyin = "Zhèshù huā dàibiǎo wǒ de xīnyì.",
        targetTranslation = "Buket bunga ini mewakili ketulusan saya.",
        correctAnswer = "Buket bunga ini mewakili ketulusan saya.",
        illustrationRes = 0,
        audioToSpeak = "这束花代表我的心意。",
        options = listOf(
            "Buket bunga ini mewakili ketulusan saya.",
            "Tolong buat catatan dengan baik.",
            "Beberapa bagian ini membentuk kesatuan.",
            "Saya memakai buku catatan untuk mencatat inspirasi."
        )
    ),

    Exercise(
        id = "u147_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Data menunjukkan situasinya sedang membaik.",
        targetHanzi = "数据 表明 情况 在 好转。",
        targetPinyin = "Shùjù biǎomíng qíngkuàng zài hǎozhuǎn.",
        wordChips = listOf("在:zài", "表明:biǎomíng", "好转。:hǎozhuǎn.", "情况:qíngkuàng", "数据:Shùjù"),
        correctAnswer = "数据,表明,情况,在,好转。",
        illustrationRes = 0,
        audioToSpeak = "数据表明情况在好转。"
    ),

    Exercise(
        id = "u147_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Buket bunga ini mewakili ketulusan saya.",
        targetHanzi = "这束 花 代表 我 的 心意。",
        targetPinyin = "Zhèshù huā dàibiǎo wǒ de xīnyì.",
        wordChips = listOf("我:wǒ", "这束:Zhèshù", "的:de", "心意。:xīnyì.", "花:huā", "代表:dàibiǎo"),
        correctAnswer = "这束,花,代表,我,的,心意。",
        audioToSpeak = "这束花代表我的心意。"
    )
)
