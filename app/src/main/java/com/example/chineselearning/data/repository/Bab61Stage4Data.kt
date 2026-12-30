package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab61Stage4Part1Exercises = listOf(
    Exercise(
        id = "u61_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "教育非常重要。",
        targetPinyin = "Jiàoyù fēicháng zhòngyào.",
        targetTranslation = "Pendidikan sangat penting.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("重要。:zhòngyào.", "教育:Jiàoyù", "非常:fēicháng"),
        correctAnswer = "教育,非常,重要。",
        audioToSpeak = "教育非常重要。"
    ),
    Exercise(
        id = "u61_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "多数人都同意。",
        targetPinyin = "Duōshù rén dōu tóngyì.",
        targetTranslation = "Mayoritas orang semuanya setuju.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("人:rén", "同意。:tóngyì.", "多数:Duōshù", "都:dōu"),
        correctAnswer = "多数,人,都,同意。",
        audioToSpeak = "多数人都同意。"
    ),
    Exercise(
        id = "u61_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "教育非常重要。",
        targetPinyin = "Jiàoyù fēicháng zhòngyào.",
        targetTranslation = "Pendidikan sangat penting.",
        sentenceWithBlank = "____ 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("教育:Jiàoyù", "重要。:zhòngyào.", "非常:fēicháng", "人:rén"),
        correctAnswer = "教育,重要。",
        audioToSpeak = "教育非常重要。"
    ),
    Exercise(
        id = "u61_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "多数人都同意。",
        targetPinyin = "Duōshù rén dōu tóngyì.",
        targetTranslation = "Mayoritas orang semuanya setuju.",
        sentenceWithBlank = "____ 人 都 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("多数:Duōshù", "同意。:tóngyì.", "人:rén", "都:dōu"),
        correctAnswer = "多数,同意。",
        audioToSpeak = "多数人都同意。"
    ),
    Exercise(
        id = "u61_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教育",
        targetPinyin = "jiàoyù",
        targetTranslation = "Pendidikan",
        correctAnswer = "Pendidikan",
        audioToSpeak = "教育",
        pictureOptions = listOf(
            PictureOption("u61_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u61_s4_p1_opt1_1", "Pendidikan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u61_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u61_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u61_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教学",
        targetPinyin = "jiàoxué",
        targetTranslation = "Pengajaran",
        correctAnswer = "Pengajaran",
        audioToSpeak = "教学",
        pictureOptions = listOf(
            PictureOption("u61_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u61_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u61_s4_p1_opt2_1", "Pengajaran", "", R.drawable.art_edu_classroom, true),
            PictureOption("u61_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u61_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多数",
        targetPinyin = "duōshù",
        targetTranslation = "Mayoritas",
        correctAnswer = "Mayoritas",
        audioToSpeak = "多数",
        pictureOptions = listOf(
            PictureOption("u61_s4_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u61_s4_p1_q3_pc1_opt3", "Mayoritas", "", R.drawable.art_digi_internet, true),
            PictureOption("u61_s4_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u61_s4_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u61_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s4_p1_m3_1", "教育", "jiàoyù", "Pendidikan"),
            MatchPairItem("u61_s4_p1_m3_2", "教学", "jiàoxué", "Pengajaran"),
            MatchPairItem("u61_s4_p1_m3_3", "多数", "duōshù", "Mayoritas")
        )
    ),

    Exercise(
        id = "u61_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pendidikan",
        sentenceWithBlank = "教育 (________)",
        targetHanzi = "教育",
        targetPinyin = "jiàoyù",
        correctAnswer = "jiaoyu",
        keyboardKeys = listOf("j", "i", "a", "o", "y", "u", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "教育"
    ),

    Exercise(
        id = "u61_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pengajaran",
        sentenceWithBlank = "教学 (________)",
        targetHanzi = "教学",
        targetPinyin = "jiàoxué",
        correctAnswer = "jiaoxue",
        keyboardKeys = listOf("j", "i", "a", "o", "x", "u", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "教学"
    ),

    Exercise(
        id = "u61_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "教育 非常 重要。",
        targetPinyin = "Jiàoyù fēicháng zhòngyào.",
        targetTranslation = "Pendidikan sangat penting.",
        correctAnswer = "Pendidikan sangat penting.",
        audioToSpeak = "教育非常重要。",
        options = listOf(
            "Pendidikan sangat penting.",
            "Di dalam ruang kelas sangat tenang.",
            "Hubungan guru dan murid di sekolah sangat baik.",
            "Profesor mengajar dengan sangat baik di kelas."
        )
    ),

    Exercise(
        id = "u61_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "多数 人 都 同意。",
        targetPinyin = "Duōshù rén dōu tóngyì.",
        targetTranslation = "Mayoritas orang semuanya setuju.",
        correctAnswer = "Mayoritas orang semuanya setuju.",
        illustrationRes = 0,
        audioToSpeak = "多数人都同意。",
        options = listOf(
            "Mayoritas orang semuanya setuju.",
            "Mayoritas mahasiswa menyukai mata kuliah ini.",
            "Saya ingin mengajukan beasiswa.",
            "Kakak laki-laki adalah mahasiswa pascasarjana."
        )
    ),

    Exercise(
        id = "u61_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pendidikan sangat penting.",
        targetHanzi = "教育 非常 重要。",
        targetPinyin = "Jiàoyù fēicháng zhòngyào.",
        wordChips = listOf("重要。:zhòngyào.", "教育:Jiàoyù", "非常:fēicháng"),
        correctAnswer = "教育,非常,重要。",
        illustrationRes = 0,
        audioToSpeak = "教育非常重要。"
    ),

    Exercise(
        id = "u61_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mayoritas orang semuanya setuju.",
        targetHanzi = "多数 人 都 同意。",
        targetPinyin = "Duōshù rén dōu tóngyì.",
        wordChips = listOf("人:rén", "同意。:tóngyì.", "多数:Duōshù", "都:dōu"),
        correctAnswer = "多数,人,都,同意。",
        audioToSpeak = "多数人都同意。"
    )
)

val bab61Stage4Part2Exercises = listOf(
    Exercise(
        id = "u61_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教学",
        targetPinyin = "jiàoxué",
        targetTranslation = "Pengajaran",
        correctAnswer = "Pengajaran",
        audioToSpeak = "教学",
        pictureOptions = listOf(
            PictureOption("u61_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u61_s4_p2_opt1_1", "Pengajaran", "", R.drawable.art_edu_classroom, true),
            PictureOption("u61_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u61_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u61_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多数",
        targetPinyin = "duōshù",
        targetTranslation = "Mayoritas",
        correctAnswer = "Mayoritas",
        audioToSpeak = "多数",
        pictureOptions = listOf(
            PictureOption("u61_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u61_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u61_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u61_s4_p2_opt2_1", "Mayoritas", "", R.drawable.art_digi_internet, true)
        )
    ),

    Exercise(
        id = "u61_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "教育",
        targetPinyin = "jiàoyù",
        targetTranslation = "Pendidikan",
        correctAnswer = "Pendidikan",
        audioToSpeak = "教育",
        pictureOptions = listOf(
            PictureOption("u61_s4_p2_q3_pc1_opt3", "Pendidikan", "", R.drawable.art_edu_classroom, true),
            PictureOption("u61_s4_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u61_s4_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u61_s4_p2_q3_pc1_opt1", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u61_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u61_s4_p2_m3_1", "教育", "jiàoyù", "Pendidikan"),
            MatchPairItem("u61_s4_p2_m3_2", "教学", "jiàoxué", "Pengajaran"),
            MatchPairItem("u61_s4_p2_m3_3", "多数", "duōshù", "Mayoritas")
        )
    ),

    Exercise(
        id = "u61_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Pengajaran",
        sentenceWithBlank = "教学 (________)",
        targetHanzi = "教学",
        targetPinyin = "jiàoxué",
        correctAnswer = "jiaoxue",
        keyboardKeys = listOf("j", "i", "a", "o", "x", "u", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "教学"
    ),

    Exercise(
        id = "u61_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mayoritas",
        sentenceWithBlank = "多数 (________)",
        targetHanzi = "多数",
        targetPinyin = "duōshù",
        correctAnswer = "duoshu",
        keyboardKeys = listOf("d", "u", "o", "s", "h", "a", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "多数"
    ),

    Exercise(
        id = "u61_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 学校 的 教学 很 好。",
        targetPinyin = "Zhège xuéxiào de jiàoxué hěn hǎo.",
        targetTranslation = "Pengajaran di sekolah ini sangat baik.",
        correctAnswer = "Pengajaran di sekolah ini sangat baik.",
        audioToSpeak = "这个学校的教学很好。",
        options = listOf(
            "Pengajaran di sekolah ini sangat baik.",
            "Hubungan guru dan murid di sekolah sangat baik.",
            "Profesor mengajar dengan sangat baik di kelas.",
            "Pendidikan sangat penting."
        )
    ),

    Exercise(
        id = "u61_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "多数 学生 喜欢 这 门 课。",
        targetPinyin = "Duōshù xuésheng xǐhuan zhè mén kè.",
        targetTranslation = "Mayoritas mahasiswa menyukai mata kuliah ini.",
        correctAnswer = "Mayoritas mahasiswa menyukai mata kuliah ini.",
        illustrationRes = 0,
        audioToSpeak = "多数学生喜欢这门课。",
        options = listOf(
            "Mayoritas mahasiswa menyukai mata kuliah ini.",
            "Saya ingin mengajukan beasiswa.",
            "Kakak laki-laki adalah mahasiswa pascasarjana.",
            "Dia belajar giat dan mendapatkan beasiswa."
        )
    ),

    Exercise(
        id = "u61_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pengajaran di sekolah ini sangat baik.",
        targetHanzi = "这个 学校 的 教学 很 好。",
        targetPinyin = "Zhège xuéxiào de jiàoxué hěn hǎo.",
        wordChips = listOf("学校:xuéxiào", "这个:Zhège", "教学:jiàoxué", "好。:hǎo.", "的:de", "很:hěn"),
        correctAnswer = "这个,学校,的,教学,很,好。",
        illustrationRes = 0,
        audioToSpeak = "这个学校的教学很好。"
    ),

    Exercise(
        id = "u61_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mayoritas mahasiswa menyukai mata kuliah ini.",
        targetHanzi = "多数 学生 喜欢 这 门 课。",
        targetPinyin = "Duōshù xuésheng xǐhuan zhè mén kè.",
        wordChips = listOf("多数:Duōshù", "学生:xuésheng", "喜欢:xǐhuan", "这:zhè", "门:mén", "课。:kè."),
        correctAnswer = "多数,学生,喜欢,这,门,课。",
        audioToSpeak = "多数学生喜欢这门课。"
    )
)
