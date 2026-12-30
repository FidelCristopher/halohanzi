package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab92Stage8Part1Exercises = listOf(
    Exercise(
        id = "u92_s8_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "其中一个是我。",
        targetPinyin = "Qízhōng yí ge shì wǒ.",
        targetTranslation = "Salah satu di antaranya adalah saya.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一:yí", "个:ge", "我。:wǒ.", "是:shì", "其中:Qízhōng"),
        correctAnswer = "其中,一,个,是,我。",
        audioToSpeak = "其中一个是我。"
    ),
    Exercise(
        id = "u92_s8_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我在朋友之中。",
        targetPinyin = "Wǒ zài péngyou zhīzhōng.",
        targetTranslation = "Saya berada di antara teman-teman.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("在:zài", "我:Wǒ", "朋友:péngyou", "之中。:zhīzhōng."),
        correctAnswer = "我,在,朋友,之中。",
        audioToSpeak = "我在朋友之中。"
    ),
    Exercise(
        id = "u92_s8_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "其中一个是我。",
        targetPinyin = "Qízhōng yí ge shì wǒ.",
        targetTranslation = "Salah satu di antaranya adalah saya.",
        sentenceWithBlank = "____ 一 个 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("其中:Qízhōng", "我。:wǒ.", "一:yí", "个:ge"),
        correctAnswer = "其中,我。",
        audioToSpeak = "其中一个是我。"
    ),
    Exercise(
        id = "u92_s8_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我在朋友之中。",
        targetPinyin = "Wǒ zài péngyou zhīzhōng.",
        targetTranslation = "Saya berada di antara teman-teman.",
        sentenceWithBlank = "____ 在 朋友 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "之中。:zhīzhōng.", "在:zài", "朋友:péngyou"),
        correctAnswer = "我,之中。",
        audioToSpeak = "我在朋友之中。"
    ),
    Exercise(
        id = "u92_s8_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "其中",
        targetPinyin = "qízhōng",
        targetTranslation = "Di antaranya / di dalam",
        correctAnswer = "Di antaranya / di dalam",
        audioToSpeak = "其中",
        pictureOptions = listOf(
            PictureOption("u92_s8_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u92_s8_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u92_s8_p1_opt1_1", "Di antaranya / di dalam", "", R.drawable.art_pos_in, true),
            PictureOption("u92_s8_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u92_s8_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "之中",
        targetPinyin = "zhīzhōng",
        targetTranslation = "Di tengah / di antara",
        correctAnswer = "Di tengah / di antara",
        audioToSpeak = "之中",
        pictureOptions = listOf(
            PictureOption("u92_s8_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u92_s8_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u92_s8_p1_opt2_1", "Di tengah / di antara", "", R.drawable.art_pos_in, true),
            PictureOption("u92_s8_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u92_s8_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s8_p1_m3_1", "其中", "qízhōng", "Di antaranya / di dalam"),
            MatchPairItem("u92_s8_p1_m3_2", "之中", "zhīzhōng", "Di tengah / di antara")
        )
    ),

    Exercise(
        id = "u92_s8_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Di antaranya / di dalam",
        sentenceWithBlank = "其中 (________)",
        targetHanzi = "其中",
        targetPinyin = "qízhōng",
        correctAnswer = "qizhong",
        keyboardKeys = listOf("q", "i", "z", "h", "o", "n", "g", "a", "e", "u", "s", "t"),
        audioToSpeak = "其中"
    ),

    Exercise(
        id = "u92_s8_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Di tengah / di antara",
        sentenceWithBlank = "之中 (________)",
        targetHanzi = "之中",
        targetPinyin = "zhīzhōng",
        correctAnswer = "zhizhong",
        keyboardKeys = listOf("z", "h", "i", "o", "n", "g", "a", "e", "u", "s", "t", "l"),
        audioToSpeak = "之中"
    ),

    Exercise(
        id = "u92_s8_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "其中 一 个 是 我。",
        targetPinyin = "Qízhōng yí ge shì wǒ.",
        targetTranslation = "Salah satu di antaranya adalah saya.",
        correctAnswer = "Salah satu di antaranya adalah saya.",
        audioToSpeak = "其中一个是我。",
        options = listOf(
            "Salah satu di antaranya adalah saya.",
            "Apa kewarganegaraannya?",
            "Kelompok kami memiliki lima teman sekelas.",
            "Silakan tuliskan kewarganegaraanmu."
        )
    ),

    Exercise(
        id = "u92_s8_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 在 朋友 之中。",
        targetPinyin = "Wǒ zài péngyou zhīzhōng.",
        targetTranslation = "Saya berada di antara teman-teman.",
        correctAnswer = "Saya berada di antara teman-teman.",
        illustrationRes = 0,
        audioToSpeak = "我在朋友之中。",
        options = listOf(
            "Saya berada di antara teman-teman.",
            "Makanan di sini sangat segar.",
            "Kami menyukai semua makanan yang enak.",
            "Salah satu di antaranya adalah saya."
        )
    ),

    Exercise(
        id = "u92_s8_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Salah satu di antaranya adalah saya.",
        targetHanzi = "其中 一 个 是 我。",
        targetPinyin = "Qízhōng yí ge shì wǒ.",
        wordChips = listOf("一:yí", "个:ge", "我。:wǒ.", "是:shì", "其中:Qízhōng"),
        correctAnswer = "其中,一,个,是,我。",
        illustrationRes = 0,
        audioToSpeak = "其中一个是我。"
    ),

    Exercise(
        id = "u92_s8_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya berada di antara teman-teman.",
        targetHanzi = "我 在 朋友 之中。",
        targetPinyin = "Wǒ zài péngyou zhīzhōng.",
        wordChips = listOf("在:zài", "我:Wǒ", "朋友:péngyou", "之中。:zhīzhōng."),
        correctAnswer = "我,在,朋友,之中。",
        audioToSpeak = "我在朋友之中。"
    )
)

val bab92Stage8Part2Exercises = listOf(
    Exercise(
        id = "u92_s8_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "之中",
        targetPinyin = "zhīzhōng",
        targetTranslation = "Di tengah / di antara",
        correctAnswer = "Di tengah / di antara",
        audioToSpeak = "之中",
        pictureOptions = listOf(
            PictureOption("u92_s8_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u92_s8_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u92_s8_p2_opt1_1", "Di tengah / di antara", "", R.drawable.art_pos_in, true),
            PictureOption("u92_s8_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u92_s8_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "其中",
        targetPinyin = "qízhōng",
        targetTranslation = "Di antaranya / di dalam",
        correctAnswer = "Di antaranya / di dalam",
        audioToSpeak = "其中",
        pictureOptions = listOf(
            PictureOption("u92_s8_p2_q2_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u92_s8_p2_q2_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u92_s8_p2_q2_pc1_opt3", "Di antaranya / di dalam", "", R.drawable.art_pos_in, true),
            PictureOption("u92_s8_p2_q2_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u92_s8_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u92_s8_p2_m2_1", "其中", "qízhōng", "Di antaranya / di dalam"),
            MatchPairItem("u92_s8_p2_m2_2", "之中", "zhīzhōng", "Di tengah / di antara")
        )
    ),

    Exercise(
        id = "u92_s8_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Di tengah / di antara",
        sentenceWithBlank = "之中 (________)",
        targetHanzi = "之中",
        targetPinyin = "zhīzhōng",
        correctAnswer = "zhizhong",
        keyboardKeys = listOf("z", "h", "i", "o", "n", "g", "a", "e", "u", "s", "t", "l"),
        audioToSpeak = "之中"
    ),

    Exercise(
        id = "u92_s8_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这些 书 其中 一 本 最好。",
        targetPinyin = "Zhèxiē shū qízhōng yì běn zuìhǎo.",
        targetTranslation = "Di antara buku-buku ini, satu yang terbaik.",
        correctAnswer = "Di antara buku-buku ini, satu yang terbaik.",
        audioToSpeak = "这些书其中一本最好。",
        options = listOf(
            "Di antara buku-buku ini, satu yang terbaik.",
            "Kelompok kami memiliki lima teman sekelas.",
            "Silakan tuliskan kewarganegaraanmu.",
            "Saya semula ingin pergi."
        )
    ),

    Exercise(
        id = "u92_s8_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "大家 生活 在 快乐 之中。",
        targetPinyin = "Dàjiā shēnghuó zài kuàilè zhīzhōng.",
        targetTranslation = "Semua orang hidup di tengah kebahagiaan.",
        correctAnswer = "Semua orang hidup di tengah kebahagiaan.",
        illustrationRes = 0,
        audioToSpeak = "大家生活在快乐之中。",
        options = listOf(
            "Semua orang hidup di tengah kebahagiaan.",
            "Kami menyukai semua makanan yang enak.",
            "Salah satu di antaranya adalah saya.",
            "Saya berada di antara teman-teman."
        )
    ),

    Exercise(
        id = "u92_s8_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di antara buku-buku ini, satu yang terbaik.",
        targetHanzi = "这些 书 其中 一 本 最好。",
        targetPinyin = "Zhèxiē shū qízhōng yì běn zuìhǎo.",
        wordChips = listOf("这些:Zhèxiē", "最好。:zuìhǎo.", "一:yì", "本:běn", "其中:qízhōng", "书:shū"),
        correctAnswer = "这些,书,其中,一,本,最好。",
        illustrationRes = 0,
        audioToSpeak = "这些书其中一本最好。"
    ),

    Exercise(
        id = "u92_s8_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang hidup di tengah kebahagiaan.",
        targetHanzi = "大家 生活 在 快乐 之中。",
        targetPinyin = "Dàjiā shēnghuó zài kuàilè zhīzhōng.",
        wordChips = listOf("快乐:kuàilè", "大家:Dàjiā", "在:zài", "生活:shēnghuó", "之中。:zhīzhōng."),
        correctAnswer = "大家,生活,在,快乐,之中。",
        audioToSpeak = "大家生活在快乐之中。"
    )
)
