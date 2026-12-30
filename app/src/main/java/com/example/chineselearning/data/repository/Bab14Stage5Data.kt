package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 14 - Stage 5: Televisi & Film
 * Kosakata: 电视 (diànshì), 电影 (diànyǐng)
 */

val bab14Stage5Part1Exercises = listOf(
    Exercise(
        id = "u14_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "晚饭后看一会儿电视",
        targetPinyin = "Wǎnfàn hòu kàn yíhuìr diànshì",
        targetTranslation = "Setelah makan malam menonton TV sebentar.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("电视:diànshì", "后:hòu", "晚饭:Wǎnfàn", "看:kàn", "一会儿:yíhuìr"),
        correctAnswer = "晚饭,后,看,一会儿,电视",
        audioToSpeak = "晚饭后看一会儿电视。"
    ),
    Exercise(
        id = "u14_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今晚我们看电影吧",
        targetPinyin = "Jīnwǎn wǒmen kàn diànyǐng ba",
        targetTranslation = "Malam ini yuk kita nonton film.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吧:ba", "电影:diànyǐng", "看:kàn", "今晚:Jīnwǎn", "我们:wǒmen"),
        correctAnswer = "今晚,我们,看,电影,吧",
        audioToSpeak = "今晚我们看电影吧。"
    ),
    Exercise(
        id = "u14_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "晚饭后看一会儿电视",
        targetPinyin = "Wǎnfàn hòu kàn yíhuìr diànshì",
        targetTranslation = "Setelah makan malam menonton TV sebentar.",
        sentenceWithBlank = "____ 后 看 一会儿 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("晚饭:Wǎnfàn", "电视:diànshì", "后:hòu", "看:kàn"),
        correctAnswer = "晚饭,电视",
        audioToSpeak = "晚饭后看一会儿电视。"
    ),
    Exercise(
        id = "u14_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今晚我们看电影吧",
        targetPinyin = "Jīnwǎn wǒmen kàn diànyǐng ba",
        targetTranslation = "Malam ini yuk kita nonton film.",
        sentenceWithBlank = "____ 我们 看 电影 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今晚:Jīnwǎn", "吧:ba", "电影:diànyǐng", "看:kàn"),
        correctAnswer = "今晚,吧",
        audioToSpeak = "今晚我们看电影吧。"
    ),
    Exercise(
        id = "u14_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电视",
        targetPinyin = "diànshì",
        targetTranslation = "televisi",
        correctAnswer = "televisi",
        audioToSpeak = "电视",
        pictureOptions = listOf(
            PictureOption("u14_s5_p1_p1_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u14_s5_p1_p1_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u14_s5_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u14_s5_p1_p1_1", "televisi", "", R.drawable.art_digi_camera, true)
        )
    ),
    Exercise(
        id = "u14_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电影",
        targetPinyin = "diànyǐng",
        targetTranslation = "film",
        correctAnswer = "film",
        audioToSpeak = "电影",
        pictureOptions = listOf(
            PictureOption("u14_s5_p1_p2_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u14_s5_p1_p2_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u14_s5_p1_p2_1", "film", "", R.drawable.art_digi_camera, true),
            PictureOption("u14_s5_p1_p2_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u14_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜欢",
        targetPinyin = "xǐhuan",
        targetTranslation = "suka",
        correctAnswer = "suka",
        audioToSpeak = "喜欢",
        pictureOptions = listOf(
            PictureOption("u14_s5_p1_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u14_s5_p1_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u14_s5_p1_q3_pc1_opt3", "suka", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s5_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u14_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱",
        targetPinyin = "ài",
        targetTranslation = "cinta / gemar",
        correctAnswer = "cinta / gemar",
        audioToSpeak = "爱",
        pictureOptions = listOf(
            PictureOption("u14_s5_p1_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u14_s5_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u14_s5_p1_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u14_s5_p1_q3_pc2_opt1", "cinta / gemar", "", R.drawable.art_emotion_like, true)
        )
    ),
    Exercise(
        id = "u14_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u14_s5_p1_q3_1", "电视", "diànshì", "televisi"),
            MatchPairItem("u14_s5_p1_q3_2", "电影", "diànyǐng", "film"),
            MatchPairItem("u14_s5_p1_q3_3", "喜欢", "xǐhuan", "suka"),
            MatchPairItem("u14_s5_p1_q3_4", "爱", "ài", "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "televisi",
        sentenceWithBlank = "电视 (________)",
        targetHanzi = "电视",
        targetPinyin = "diànshì",
        correctAnswer = "dianshi",
        keyboardKeys = listOf("d", "i", "a", "n", "s", "h", "e", "o", "u", "b", "g", "j"),
        audioToSpeak = "电视"
    ),
    Exercise(
        id = "u14_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "film",
        sentenceWithBlank = "电影 (________)",
        targetHanzi = "电影",
        targetPinyin = "diànyǐng",
        correctAnswer = "dianying",
        keyboardKeys = listOf("d", "i", "a", "n", "y", "g", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "电影"
    ),
    Exercise(
        id = "u14_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚饭 后 看 一会儿 电视",
        targetPinyin = "Wǎnfàn hòu kàn yíhuìr diànshì",
        targetTranslation = "Setelah makan malam menonton TV sebentar.",
        options = listOf(
            "Setelah makan malam menonton TV sebentar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah makan malam menonton TV sebentar.",
        audioToSpeak = "晚饭后看一会儿电视。"
    ),
    Exercise(
        id = "u14_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今晚 我们 看 电影 吧",
        targetPinyin = "Jīnwǎn wǒmen kàn diànyǐng ba",
        targetTranslation = "Malam ini yuk kita nonton film.",
        options = listOf(
            "Malam ini yuk kita nonton film.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Malam ini yuk kita nonton film.",
        audioToSpeak = "今晚我们看电影吧。"
    ),
    Exercise(
        id = "u14_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "晚饭 后 看 一会儿 电视",
        targetPinyin = "Wǎnfàn hòu kàn yíhuìr diànshì",
        targetTranslation = "Setelah makan malam menonton TV sebentar.",
        sentenceWithBlank = "Arti dari 「电视」 adalah ________.",
        options = listOf("televisi", "cinta", "bermain", "suka"),
        correctAnswer = "televisi",
        audioToSpeak = "晚饭后看一会儿电视。"
    ),
    Exercise(
        id = "u14_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah makan malam menonton TV sebentar.",
        targetHanzi = "晚饭 后 看 一会儿 电视",
        targetPinyin = "Wǎnfàn hòu kàn yíhuìr diànshì",
        wordChips = listOf("电视:diànshì", "后:hòu", "晚饭:Wǎnfàn", "看:kàn", "一会儿:yíhuìr"),
        correctAnswer = "晚饭,后,看,一会儿,电视",
        illustrationRes = 0,
        audioToSpeak = "晚饭后看一会儿电视。"
    ),
    Exercise(
        id = "u14_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Malam ini yuk kita nonton film.",
        targetHanzi = "今晚 我们 看 电影 吧",
        targetPinyin = "Jīnwǎn wǒmen kàn diànyǐng ba",
        wordChips = listOf("吧:ba", "电影:diànyǐng", "看:kàn", "今晚:Jīnwǎn", "我们:wǒmen"),
        correctAnswer = "今晚,我们,看,电影,吧",
        audioToSpeak = "今晚我们看电影吧。"
    )
)

val bab14Stage5Part2Exercises = listOf(
    Exercise(
        id = "u14_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电视",
        targetPinyin = "diànshì",
        targetTranslation = "televisi",
        correctAnswer = "televisi",
        audioToSpeak = "电视",
        pictureOptions = listOf(
            PictureOption("u14_s5_p2_p1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u14_s5_p2_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u14_s5_p2_p1_1", "televisi", "", R.drawable.art_digi_camera, true),
            PictureOption("u14_s5_p2_p1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u14_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "电影",
        targetPinyin = "diànyǐng",
        targetTranslation = "film",
        correctAnswer = "film",
        audioToSpeak = "电影",
        pictureOptions = listOf(
            PictureOption("u14_s5_p2_p2_1", "film", "", R.drawable.art_digi_camera, true),
            PictureOption("u14_s5_p2_p2_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u14_s5_p2_p2_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u14_s5_p2_p2_2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u14_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜欢",
        targetPinyin = "xǐhuan",
        targetTranslation = "suka",
        correctAnswer = "suka",
        audioToSpeak = "喜欢",
        pictureOptions = listOf(
            PictureOption("u14_s5_p2_q3_pc1_opt3", "suka", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s5_p2_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u14_s5_p2_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u14_s5_p2_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u14_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱",
        targetPinyin = "ài",
        targetTranslation = "cinta / gemar",
        correctAnswer = "cinta / gemar",
        audioToSpeak = "爱",
        pictureOptions = listOf(
            PictureOption("u14_s5_p2_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u14_s5_p2_q3_pc2_opt1", "cinta / gemar", "", R.drawable.art_emotion_like, true),
            PictureOption("u14_s5_p2_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u14_s5_p2_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u14_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u14_s5_p2_q3_1", "电视", "diànshì", "televisi"),
            MatchPairItem("u14_s5_p2_q3_2", "电影", "diànyǐng", "film"),
            MatchPairItem("u14_s5_p2_q3_3", "喜欢", "xǐhuan", "suka"),
            MatchPairItem("u14_s5_p2_q3_4", "爱", "ài", "cinta / gemar")
        )
    ),
    Exercise(
        id = "u14_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "televisi",
        sentenceWithBlank = "电视 (________)",
        targetHanzi = "电视",
        targetPinyin = "diànshì",
        correctAnswer = "dianshi",
        keyboardKeys = listOf("d", "i", "a", "n", "s", "h", "e", "o", "u", "b", "g", "j"),
        audioToSpeak = "电视"
    ),
    Exercise(
        id = "u14_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "film",
        sentenceWithBlank = "电影 (________)",
        targetHanzi = "电影",
        targetPinyin = "diànyǐng",
        correctAnswer = "dianying",
        keyboardKeys = listOf("d", "i", "a", "n", "y", "g", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "电影"
    ),
    Exercise(
        id = "u14_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 晚上 喜欢在 客厅看 体育 电视",
        targetPinyin = "Bàba wǎnshang xǐhuanzài kètīngkàn tǐyù diànshì",
        targetTranslation = "Ayah malam hari suka menonton acara olahraga di TV ruang tamu.",
        options = listOf(
            "Ayah malam hari suka menonton acara olahraga di TV ruang tamu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ayah malam hari suka menonton acara olahraga di TV ruang tamu.",
        audioToSpeak = "爸爸晚上喜欢在客厅看体育电视。"
    ),
    Exercise(
        id = "u14_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这部新 电影 的 故事 非常 感人",
        targetPinyin = "Zhèbùxīn diànyǐng de gùshi fēicháng gǎnrén",
        targetTranslation = "Cerita film baru ini sangat menyentuh hati.",
        options = listOf(
            "Cerita film baru ini sangat menyentuh hati.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cerita film baru ini sangat menyentuh hati.",
        audioToSpeak = "这部新电影的故事非常感人。"
    ),
    Exercise(
        id = "u14_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "爸爸 晚上 喜欢在 客厅看 体育 电视",
        targetPinyin = "Bàba wǎnshang xǐhuanzài kètīngkàn tǐyù diànshì",
        targetTranslation = "Ayah malam hari suka menonton acara olahraga di TV ruang tamu.",
        sentenceWithBlank = "Arti dari 「电视」 adalah ________.",
        options = listOf("bermain", "suka", "televisi", "cinta"),
        correctAnswer = "televisi",
        audioToSpeak = "爸爸晚上喜欢在客厅看体育电视。"
    ),
    Exercise(
        id = "u14_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah malam hari suka menonton acara olahraga di TV ruang tamu.",
        targetHanzi = "爸爸 晚上 喜欢在 客厅看 体育 电视",
        targetPinyin = "Bàba wǎnshang xǐhuanzài kètīngkàn tǐyù diànshì",
        wordChips = listOf("喜欢在:xǐhuanzài", "晚上:wǎnshang", "客厅看:kètīngkàn", "电视:diànshì", "体育:tǐyù", "爸爸:Bàba"),
        correctAnswer = "爸爸,晚上,喜欢在,客厅看,体育,电视",
        illustrationRes = 0,
        audioToSpeak = "爸爸晚上喜欢在客厅看体育电视。"
    ),
    Exercise(
        id = "u14_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Cerita film baru ini sangat menyentuh hati.",
        targetHanzi = "这部新 电影 的 故事 非常 感人",
        targetPinyin = "Zhèbùxīn diànyǐng de gùshi fēicháng gǎnrén",
        wordChips = listOf("故事:gùshi", "的:de", "感人:gǎnrén", "电影:diànyǐng", "非常:fēicháng", "这部新:Zhèbùxīn"),
        correctAnswer = "这部新,电影,的,故事,非常,感人",
        audioToSpeak = "这部新电影的故事非常感人。"
    )
)
