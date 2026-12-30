package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 17 - Stage 2: Suami & Istri
 * Kosakata: 丈夫 (zhàngfu), 妻子 (qīzi)
 */

val bab17Stage2Part1Exercises = listOf(
    Exercise(
        id = "u17_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她丈夫是医生",
        targetPinyin = "Tā zhàngfu shì yīshēng",
        targetTranslation = "Suaminya adalah dokter.",
        dialogueSpeakerText = "很高兴认识你！",
        dialogueSpeakerPinyin = "Hěn gāoxìng rènshi nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("丈夫:zhàngfu", "她:Tā", "是:shì", "医生:yīshēng"),
        correctAnswer = "她,丈夫,是,医生",
        audioToSpeak = "她丈夫是医生。"
    ),
    Exercise(
        id = "u17_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他妻子很温柔",
        targetPinyin = "Tā qīzi hěn wēnróu",
        targetTranslation = "Istrinya sangat lembut.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("妻子:qīzi", "他:Tā", "温柔:wēnróu", "很:hěn"),
        correctAnswer = "他,妻子,很,温柔",
        audioToSpeak = "他妻子很温柔。"
    ),
    Exercise(
        id = "u17_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她丈夫是医生",
        targetPinyin = "Tā zhàngfu shì yīshēng",
        targetTranslation = "Suaminya adalah dokter.",
        sentenceWithBlank = "____ 丈夫 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "医生:yīshēng", "丈夫:zhàngfu", "是:shì"),
        correctAnswer = "她,医生",
        audioToSpeak = "她丈夫是医生。"
    ),
    Exercise(
        id = "u17_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他妻子很温柔",
        targetPinyin = "Tā qīzi hěn wēnróu",
        targetTranslation = "Istrinya sangat lembut.",
        sentenceWithBlank = "____ 妻子 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "温柔:wēnróu", "妻子:qīzi", "很:hěn"),
        correctAnswer = "他,温柔",
        audioToSpeak = "他妻子很温柔。"
    ),
    Exercise(
        id = "u17_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丈夫",
        targetPinyin = "zhàngfu",
        targetTranslation = "suami",
        correctAnswer = "suami",
        audioToSpeak = "丈夫",
        pictureOptions = listOf(
            PictureOption("u17_s2_p1_p1_2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u17_s2_p1_p1_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u17_s2_p1_p1_4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u17_s2_p1_p1_1", "suami", "", R.drawable.art_rel_couple, true)
        )
    ),
    Exercise(
        id = "u17_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妻子",
        targetPinyin = "qīzi",
        targetTranslation = "istri",
        correctAnswer = "istri",
        audioToSpeak = "妻子",
        pictureOptions = listOf(
            PictureOption("u17_s2_p1_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u17_s2_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u17_s2_p1_p2_1", "istri", "", R.drawable.art_rel_couple, true),
            PictureOption("u17_s2_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u17_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爷爷",
        targetPinyin = "yéye",
        targetTranslation = "kakek",
        correctAnswer = "kakek",
        audioToSpeak = "爷爷",
        pictureOptions = listOf(
            PictureOption("u17_s2_p1_q3_pc1_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u17_s2_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u17_s2_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u17_s2_p1_q3_pc1_opt3", "kakek", "", R.drawable.art_fam_grandfather, true)
        )
    ),
    Exercise(
        id = "u17_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奶奶",
        targetPinyin = "nǎinai",
        targetTranslation = "nenek",
        correctAnswer = "nenek",
        audioToSpeak = "奶奶",
        pictureOptions = listOf(
            PictureOption("u17_s2_p1_q3_pc2_opt1", "nenek", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u17_s2_p1_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u17_s2_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u17_s2_p1_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u17_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u17_s2_p1_q3_1", "丈夫", "zhàngfu", "suami"),
            MatchPairItem("u17_s2_p1_q3_2", "妻子", "qīzi", "istri"),
            MatchPairItem("u17_s2_p1_q3_3", "爷爷", "yéye", "kakek"),
            MatchPairItem("u17_s2_p1_q3_4", "奶奶", "nǎinai", "nenek")
        )
    ),
    Exercise(
        id = "u17_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suami",
        sentenceWithBlank = "丈夫 (________)",
        targetHanzi = "丈夫",
        targetPinyin = "zhàngfu",
        correctAnswer = "zhangfu",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "f", "u", "e", "i", "o", "b", "d"),
        audioToSpeak = "丈夫"
    ),
    Exercise(
        id = "u17_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "istri",
        sentenceWithBlank = "妻子 (________)",
        targetHanzi = "妻子",
        targetPinyin = "qīzi",
        correctAnswer = "qizi",
        keyboardKeys = listOf("q", "i", "z", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "妻子"
    ),
    Exercise(
        id = "u17_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 丈夫 是 医生",
        targetPinyin = "Tā zhàngfu shì yīshēng",
        targetTranslation = "Suaminya adalah dokter.",
        options = listOf(
            "Suaminya adalah dokter.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Suaminya adalah dokter.",
        audioToSpeak = "她丈夫是医生。"
    ),
    Exercise(
        id = "u17_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 妻子 很 温柔",
        targetPinyin = "Tā qīzi hěn wēnróu",
        targetTranslation = "Istrinya sangat lembut.",
        options = listOf(
            "Istrinya sangat lembut.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Istrinya sangat lembut.",
        audioToSpeak = "他妻子很温柔。"
    ),
    Exercise(
        id = "u17_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她 丈夫 是 医生",
        targetPinyin = "Tā zhàngfu shì yīshēng",
        targetTranslation = "Suaminya adalah dokter.",
        sentenceWithBlank = "________nya adalah dokter.",
        options = listOf("nenek", "kakek", "istri", "suami"),
        correctAnswer = "suami",
        audioToSpeak = "她丈夫是医生。"
    ),
    Exercise(
        id = "u17_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suaminya adalah dokter.",
        targetHanzi = "她 丈夫 是 医生",
        targetPinyin = "Tā zhàngfu shì yīshēng",
        wordChips = listOf("丈夫:zhàngfu", "她:Tā", "是:shì", "医生:yīshēng"),
        correctAnswer = "她,丈夫,是,医生",
        illustrationRes = 0,
        audioToSpeak = "她丈夫是医生。"
    ),
    Exercise(
        id = "u17_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Istrinya sangat lembut.",
        targetHanzi = "他 妻子 很 温柔",
        targetPinyin = "Tā qīzi hěn wēnróu",
        wordChips = listOf("妻子:qīzi", "他:Tā", "温柔:wēnróu", "很:hěn"),
        correctAnswer = "他,妻子,很,温柔",
        audioToSpeak = "他妻子很温柔。"
    )
)

val bab17Stage2Part2Exercises = listOf(
    Exercise(
        id = "u17_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "丈夫",
        targetPinyin = "zhàngfu",
        targetTranslation = "suami",
        correctAnswer = "suami",
        audioToSpeak = "丈夫",
        pictureOptions = listOf(
            PictureOption("u17_s2_p2_p1_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u17_s2_p2_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u17_s2_p2_p1_1", "suami", "", R.drawable.art_rel_couple, true),
            PictureOption("u17_s2_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u17_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妻子",
        targetPinyin = "qīzi",
        targetTranslation = "istri",
        correctAnswer = "istri",
        audioToSpeak = "妻子",
        pictureOptions = listOf(
            PictureOption("u17_s2_p2_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u17_s2_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u17_s2_p2_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u17_s2_p2_p2_1", "istri", "", R.drawable.art_rel_couple, true)
        )
    ),
    Exercise(
        id = "u17_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爷爷",
        targetPinyin = "yéye",
        targetTranslation = "kakek",
        correctAnswer = "kakek",
        audioToSpeak = "爷爷",
        pictureOptions = listOf(
            PictureOption("u17_s2_p2_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u17_s2_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u17_s2_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u17_s2_p2_q3_pc1_opt2", "kakek", "", R.drawable.art_fam_grandfather, true)
        )
    ),
    Exercise(
        id = "u17_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奶奶",
        targetPinyin = "nǎinai",
        targetTranslation = "nenek",
        correctAnswer = "nenek",
        audioToSpeak = "奶奶",
        pictureOptions = listOf(
            PictureOption("u17_s2_p2_q3_pc2_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u17_s2_p2_q3_pc2_opt4", "nenek", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u17_s2_p2_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u17_s2_p2_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u17_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u17_s2_p2_q3_1", "丈夫", "zhàngfu", "suami"),
            MatchPairItem("u17_s2_p2_q3_2", "妻子", "qīzi", "istri"),
            MatchPairItem("u17_s2_p2_q3_3", "爷爷", "yéye", "kakek"),
            MatchPairItem("u17_s2_p2_q3_4", "奶奶", "nǎinai", "nenek")
        )
    ),
    Exercise(
        id = "u17_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suami",
        sentenceWithBlank = "丈夫 (________)",
        targetHanzi = "丈夫",
        targetPinyin = "zhàngfu",
        correctAnswer = "zhangfu",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "f", "u", "e", "i", "o", "b", "d"),
        audioToSpeak = "丈夫"
    ),
    Exercise(
        id = "u17_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "istri",
        sentenceWithBlank = "妻子 (________)",
        targetHanzi = "妻子",
        targetPinyin = "qīzi",
        correctAnswer = "qizi",
        keyboardKeys = listOf("q", "i", "z", "a", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "妻子"
    ),
    Exercise(
        id = "u17_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "王先生 和 妻子 一起 来 旅游",
        targetPinyin = "Wángxiānsheng hé qīzi yìqǐ lái lǚyóu",
        targetTranslation = "Bapak Wang dan istrinya datang berwisata bersama.",
        options = listOf(
            "Bapak Wang dan istrinya datang berwisata bersama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bapak Wang dan istrinya datang berwisata bersama.",
        audioToSpeak = "王先生和妻子一起来旅游。"
    ),
    Exercise(
        id = "u17_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她丈夫 每天 下班 后都 帮忙 做饭",
        targetPinyin = "Tāzhàngfu měitiān xiàbān hòudōu bāngmáng zuòfàn",
        targetTranslation = "Suaminya setiap pulang kerja selalu membantu memasak.",
        options = listOf(
            "Suaminya setiap pulang kerja selalu membantu memasak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Suaminya setiap pulang kerja selalu membantu memasak.",
        audioToSpeak = "她丈夫每天下班后都帮忙做饭。"
    ),
    Exercise(
        id = "u17_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "王先生 和 妻子 一起 来 旅游",
        targetPinyin = "Wángxiānsheng hé qīzi yìqǐ lái lǚyóu",
        targetTranslation = "Bapak Wang dan istrinya datang berwisata bersama.",
        sentenceWithBlank = "Arti dari 「丈夫」 adalah ________.",
        options = listOf("kakek", "istri", "nenek", "suami"),
        correctAnswer = "suami",
        audioToSpeak = "王先生和妻子一起来旅游。"
    ),
    Exercise(
        id = "u17_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bapak Wang dan istrinya datang berwisata bersama.",
        targetHanzi = "王先生 和 妻子 一起 来 旅游",
        targetPinyin = "Wángxiānsheng hé qīzi yìqǐ lái lǚyóu",
        wordChips = listOf("来:lái", "旅游:lǚyóu", "一起:yìqǐ", "妻子:qīzi", "王先生:Wángxiānsheng", "和:hé"),
        correctAnswer = "王先生,和,妻子,一起,来,旅游",
        illustrationRes = 0,
        audioToSpeak = "王先生和妻子一起来旅游。"
    ),
    Exercise(
        id = "u17_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Suaminya setiap pulang kerja selalu membantu memasak.",
        targetHanzi = "她丈夫 每天 下班 后都 帮忙 做饭",
        targetPinyin = "Tāzhàngfu měitiān xiàbān hòudōu bāngmáng zuòfàn",
        wordChips = listOf("帮忙:bāngmáng", "她丈夫:Tāzhàngfu", "做饭:zuòfàn", "后都:hòudōu", "下班:xiàbān", "每天:měitiān"),
        correctAnswer = "她丈夫,每天,下班,后都,帮忙,做饭",
        audioToSpeak = "她丈夫每天下班后都帮忙做饭。"
    )
)
