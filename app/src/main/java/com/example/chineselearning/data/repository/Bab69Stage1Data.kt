package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab69Stage1Part1Exercises = listOf(
    Exercise(
        id = "u69_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我去办理签证。",
        targetPinyin = "Wǒ qù bànlǐ qiānzhèng.",
        targetTranslation = "Saya pergi mengurus visa.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("签证。:qiānzhèng.", "去:qù", "办理:bànlǐ", "我:Wǒ"),
        correctAnswer = "我,去,办理,签证。",
        audioToSpeak = "我去办理签证。"
    ),
    Exercise(
        id = "u69_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她办事很认真。",
        targetPinyin = "Tā bànshì hěn rènzhēn.",
        targetTranslation = "Dia mengurus pekerjaan dengan sangat serius.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("认真。:rènzhēn.", "她:Tā", "很:hěn", "办事:bànshì"),
        correctAnswer = "她,办事,很,认真。",
        audioToSpeak = "她办事很认真。"
    ),
    Exercise(
        id = "u69_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我去办理签证。",
        targetPinyin = "Wǒ qù bànlǐ qiānzhèng.",
        targetTranslation = "Saya pergi mengurus visa.",
        sentenceWithBlank = "____ 去 办理 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "签证。:qiānzhèng.", "去:qù", "办理:bànlǐ"),
        correctAnswer = "我,签证。",
        audioToSpeak = "我去办理签证。"
    ),
    Exercise(
        id = "u69_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她办事很认真。",
        targetPinyin = "Tā bànshì hěn rènzhēn.",
        targetTranslation = "Dia mengurus pekerjaan dengan sangat serius.",
        sentenceWithBlank = "____ 办事 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "认真。:rènzhēn.", "很:hěn", "办事:bànshì"),
        correctAnswer = "她,认真。",
        audioToSpeak = "她办事很认真。"
    ),
    Exercise(
        id = "u69_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办理",
        targetPinyin = "bànlǐ",
        targetTranslation = "Mengurus / memproses",
        correctAnswer = "Mengurus / memproses",
        audioToSpeak = "办理",
        pictureOptions = listOf(
            PictureOption("u69_s1_p1_opt1_1", "Mengurus / memproses", "", R.drawable.art_edu_study, true),
            PictureOption("u69_s1_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u69_s1_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u69_s1_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u69_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办事",
        targetPinyin = "bànshì",
        targetTranslation = "Mengurus pekerjaan",
        correctAnswer = "Mengurus pekerjaan",
        audioToSpeak = "办事",
        pictureOptions = listOf(
            PictureOption("u69_s1_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u69_s1_p1_opt2_1", "Mengurus pekerjaan", "", R.drawable.art_work_office, true),
            PictureOption("u69_s1_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u69_s1_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u69_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过程",
        targetPinyin = "guòchéng",
        targetTranslation = "Proses",
        correctAnswer = "Proses",
        audioToSpeak = "过程",
        pictureOptions = listOf(
            PictureOption("u69_s1_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u69_s1_p1_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u69_s1_p1_q3_pc1_opt4", "Proses", "", R.drawable.art_calendar_clock, true),
            PictureOption("u69_s1_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u69_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s1_p1_m3_1", "办理", "bànlǐ", "Mengurus / memproses"),
            MatchPairItem("u69_s1_p1_m3_2", "办事", "bànshì", "Mengurus pekerjaan"),
            MatchPairItem("u69_s1_p1_m3_3", "过程", "guòchéng", "Proses")
        )
    ),

    Exercise(
        id = "u69_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengurus / memproses",
        sentenceWithBlank = "办理 (________)",
        targetHanzi = "办理",
        targetPinyin = "bànlǐ",
        correctAnswer = "banli",
        keyboardKeys = listOf("b", "a", "n", "l", "i", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "办理"
    ),

    Exercise(
        id = "u69_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengurus pekerjaan",
        sentenceWithBlank = "办事 (________)",
        targetHanzi = "办事",
        targetPinyin = "bànshì",
        correctAnswer = "banshi",
        keyboardKeys = listOf("b", "a", "n", "s", "h", "i", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "办事"
    ),

    Exercise(
        id = "u69_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 去 办理 签证。",
        targetPinyin = "Wǒ qù bànlǐ qiānzhèng.",
        targetTranslation = "Saya pergi mengurus visa.",
        correctAnswer = "Saya pergi mengurus visa.",
        audioToSpeak = "我去办理签证。",
        options = listOf(
            "Saya pergi mengurus visa.",
            "Selamat meraih penghargaan!",
            "Akhir tahun ada bonus.",
            "Karyanya meraih penghargaan juara pertama."
        )
    ),

    Exercise(
        id = "u69_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 办事 很 认真。",
        targetPinyin = "Tā bànshì hěn rènzhēn.",
        targetTranslation = "Dia mengurus pekerjaan dengan sangat serius.",
        correctAnswer = "Dia mengurus pekerjaan dengan sangat serius.",
        illustrationRes = 0,
        audioToSpeak = "她办事很认真。",
        options = listOf(
            "Dia mengurus pekerjaan dengan sangat serius.",
            "Karyanya meraih penghargaan juara pertama.",
            "Karyawan berprestasi mendapatkan bonus.",
            "Hasilnya sangat memuaskan."
        )
    ),

    Exercise(
        id = "u69_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya pergi mengurus visa.",
        targetHanzi = "我 去 办理 签证。",
        targetPinyin = "Wǒ qù bànlǐ qiānzhèng.",
        wordChips = listOf("签证。:qiānzhèng.", "去:qù", "办理:bànlǐ", "我:Wǒ"),
        correctAnswer = "我,去,办理,签证。",
        illustrationRes = 0,
        audioToSpeak = "我去办理签证。"
    ),

    Exercise(
        id = "u69_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia mengurus pekerjaan dengan sangat serius.",
        targetHanzi = "她 办事 很 认真。",
        targetPinyin = "Tā bànshì hěn rènzhēn.",
        wordChips = listOf("认真。:rènzhēn.", "她:Tā", "很:hěn", "办事:bànshì"),
        correctAnswer = "她,办事,很,认真。",
        audioToSpeak = "她办事很认真。"
    )
)

val bab69Stage1Part2Exercises = listOf(
    Exercise(
        id = "u69_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办事",
        targetPinyin = "bànshì",
        targetTranslation = "Mengurus pekerjaan",
        correctAnswer = "Mengurus pekerjaan",
        audioToSpeak = "办事",
        pictureOptions = listOf(
            PictureOption("u69_s1_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u69_s1_p2_opt1_1", "Mengurus pekerjaan", "", R.drawable.art_work_office, true),
            PictureOption("u69_s1_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u69_s1_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u69_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "过程",
        targetPinyin = "guòchéng",
        targetTranslation = "Proses",
        correctAnswer = "Proses",
        audioToSpeak = "过程",
        pictureOptions = listOf(
            PictureOption("u69_s1_p2_opt2_1", "Proses", "", R.drawable.art_calendar_clock, true),
            PictureOption("u69_s1_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u69_s1_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u69_s1_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u69_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "办理",
        targetPinyin = "bànlǐ",
        targetTranslation = "Mengurus / memproses",
        correctAnswer = "Mengurus / memproses",
        audioToSpeak = "办理",
        pictureOptions = listOf(
            PictureOption("u69_s1_p2_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u69_s1_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u69_s1_p2_q3_pc1_opt1", "Mengurus / memproses", "", R.drawable.art_edu_study, true),
            PictureOption("u69_s1_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u69_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u69_s1_p2_m3_1", "办理", "bànlǐ", "Mengurus / memproses"),
            MatchPairItem("u69_s1_p2_m3_2", "办事", "bànshì", "Mengurus pekerjaan"),
            MatchPairItem("u69_s1_p2_m3_3", "过程", "guòchéng", "Proses")
        )
    ),

    Exercise(
        id = "u69_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Mengurus pekerjaan",
        sentenceWithBlank = "办事 (________)",
        targetHanzi = "办事",
        targetPinyin = "bànshì",
        correctAnswer = "banshi",
        keyboardKeys = listOf("b", "a", "n", "s", "h", "i", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "办事"
    ),

    Exercise(
        id = "u69_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Proses",
        sentenceWithBlank = "过程 (________)",
        targetHanzi = "过程",
        targetPinyin = "guòchéng",
        correctAnswer = "guocheng",
        keyboardKeys = listOf("g", "u", "o", "c", "h", "e", "n", "a", "i", "s", "t", "l"),
        audioToSpeak = "过程"
    ),

    Exercise(
        id = "u69_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学习 语言 是 长期 的 过程。",
        targetPinyin = "Xuéxí yǔyán shì chángqī de guòchéng.",
        targetTranslation = "Belajar bahasa adalah proses jangka panjang.",
        correctAnswer = "Belajar bahasa adalah proses jangka panjang.",
        audioToSpeak = "学习语言是长期的过程。",
        options = listOf(
            "Belajar bahasa adalah proses jangka panjang.",
            "Akhir tahun ada bonus.",
            "Karyanya meraih penghargaan juara pertama.",
            "Karyawan berprestasi mendapatkan bonus."
        )
    ),

    Exercise(
        id = "u69_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 带 护照 来 办理 手续。",
        targetPinyin = "Qǐng dài hùzhào lái bànlǐ shǒuxù.",
        targetTranslation = "Silakan bawa paspor untuk mengurus prosedurnya.",
        correctAnswer = "Silakan bawa paspor untuk mengurus prosedurnya.",
        illustrationRes = 0,
        audioToSpeak = "请带护照来办理手续。",
        options = listOf(
            "Silakan bawa paspor untuk mengurus prosedurnya.",
            "Karyawan berprestasi mendapatkan bonus.",
            "Hasilnya sangat memuaskan.",
            "Metode ini sangat efektif."
        )
    ),

    Exercise(
        id = "u69_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Belajar bahasa adalah proses jangka panjang.",
        targetHanzi = "学习 语言 是 长期 的 过程。",
        targetPinyin = "Xuéxí yǔyán shì chángqī de guòchéng.",
        wordChips = listOf("的:de", "是:shì", "学习:Xuéxí", "长期:chángqī", "语言:yǔyán", "过程。:guòchéng."),
        correctAnswer = "学习,语言,是,长期,的,过程。",
        illustrationRes = 0,
        audioToSpeak = "学习语言是长期的过程。"
    ),

    Exercise(
        id = "u69_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Silakan bawa paspor untuk mengurus prosedurnya.",
        targetHanzi = "请 带 护照 来 办理 手续。",
        targetPinyin = "Qǐng dài hùzhào lái bànlǐ shǒuxù.",
        wordChips = listOf("手续。:shǒuxù.", "请:Qǐng", "办理:bànlǐ", "带:dài", "来:lái", "护照:hùzhào"),
        correctAnswer = "请,带,护照,来,办理,手续。",
        audioToSpeak = "请带护照来办理手续。"
    )
)
