package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab170Stage7Part1Exercises = listOf(
    Exercise(
        id = "u170_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请你立即过来。",
        targetPinyin = "Qǐng nǐ lìjí guòlái.",
        targetTranslation = "Tolong kamu segera kemari.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("立即:lìjí", "你:nǐ", "请:Qǐng", "过来。:guòlái."),
        correctAnswer = "请,你,立即,过来。",
        audioToSpeak = "请你立即过来。"
    ),
    Exercise(
        id = "u170_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "本周我们考试。",
        targetPinyin = "Běn zhōu wǒmen kǎoshì.",
        targetTranslation = "Minggu ini kami ujian.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("考试。:kǎoshì.", "我们:wǒmen", "本:Běn", "周:zhōu"),
        correctAnswer = "本,周,我们,考试。",
        audioToSpeak = "本周我们考试。"
    ),
    Exercise(
        id = "u170_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请你立即过来。",
        targetPinyin = "Qǐng nǐ lìjí guòlái.",
        targetTranslation = "Tolong kamu segera kemari.",
        sentenceWithBlank = "____ 你 立即 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "过来。:guòlái.", "立即:lìjí", "你:nǐ"),
        correctAnswer = "请,过来。",
        audioToSpeak = "请你立即过来。"
    ),
    Exercise(
        id = "u170_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "本周我们考试。",
        targetPinyin = "Běn zhōu wǒmen kǎoshì.",
        targetTranslation = "Minggu ini kami ujian.",
        sentenceWithBlank = "____ 周 我们 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("本:Běn", "考试。:kǎoshì.", "我们:wǒmen", "周:zhōu"),
        correctAnswer = "本,考试。",
        audioToSpeak = "本周我们考试。"
    ),
    Exercise(
        id = "u170_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "立即",
        targetPinyin = "lìjí",
        targetTranslation = "Segera / langsung",
        correctAnswer = "Segera / langsung",
        audioToSpeak = "立即",
        pictureOptions = listOf(
            PictureOption("u170_s7_p1_opt1_1", "Segera / langsung", "", R.drawable.art_cal_today, true),
            PictureOption("u170_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u170_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u170_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u170_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本",
        targetPinyin = "běn",
        targetTranslation = "Ini / saat ini / aslinya",
        correctAnswer = "Ini / saat ini / aslinya",
        audioToSpeak = "本",
        pictureOptions = listOf(
            PictureOption("u170_s7_p1_opt2_1", "Ini / saat ini / aslinya", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u170_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u170_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u170_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u170_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s7_p1_m3_1", "立即", "lìjí", "Segera / langsung"),
            MatchPairItem("u170_s7_p1_m3_2", "本", "běn", "Ini / saat ini / aslinya")
        )
    ),

    Exercise(
        id = "u170_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Segera / langsung",
        sentenceWithBlank = "立即 (________)",
        targetHanzi = "立即",
        targetPinyin = "lìjí",
        correctAnswer = "liji",
        keyboardKeys = listOf("l", "i", "j", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "立即"
    ),

    Exercise(
        id = "u170_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ini / saat ini / aslinya",
        sentenceWithBlank = "本 (________)",
        targetHanzi = "本",
        targetPinyin = "běn",
        correctAnswer = "ben",
        keyboardKeys = listOf("b", "e", "n", "a", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "本"
    ),

    Exercise(
        id = "u170_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 你 立即 过来。",
        targetPinyin = "Qǐng nǐ lìjí guòlái.",
        targetTranslation = "Tolong kamu segera kemari.",
        correctAnswer = "Tolong kamu segera kemari.",
        audioToSpeak = "请你立即过来。",
        options = listOf(
            "Tolong kamu segera kemari.",
            "Penampilannya di kelas sangat menonjol.",
            "Dia adalah seorang sukarelawan.",
            "Hari ini dia menghadiri rapat."
        )
    ),

    Exercise(
        id = "u170_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "本 周 我们 考试。",
        targetPinyin = "Běn zhōu wǒmen kǎoshì.",
        targetTranslation = "Minggu ini kami ujian.",
        correctAnswer = "Minggu ini kami ujian.",
        illustrationRes = 0,
        audioToSpeak = "本周我们考试。",
        options = listOf(
            "Minggu ini kami ujian.",
            "Demi sukses, dia telah mencurahkan usaha.",
            "Tolong kamu segera kemari.",
            "Setelah mendengar kabar saya segera pulang."
        )
    ),

    Exercise(
        id = "u170_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong kamu segera kemari.",
        targetHanzi = "请 你 立即 过来。",
        targetPinyin = "Qǐng nǐ lìjí guòlái.",
        wordChips = listOf("立即:lìjí", "你:nǐ", "请:Qǐng", "过来。:guòlái."),
        correctAnswer = "请,你,立即,过来。",
        illustrationRes = 0,
        audioToSpeak = "请你立即过来。"
    ),

    Exercise(
        id = "u170_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Minggu ini kami ujian.",
        targetHanzi = "本 周 我们 考试。",
        targetPinyin = "Běn zhōu wǒmen kǎoshì.",
        wordChips = listOf("考试。:kǎoshì.", "我们:wǒmen", "本:Běn", "周:zhōu"),
        correctAnswer = "本,周,我们,考试。",
        audioToSpeak = "本周我们考试。"
    )
)

val bab170Stage7Part2Exercises = listOf(
    Exercise(
        id = "u170_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本",
        targetPinyin = "běn",
        targetTranslation = "Ini / saat ini / aslinya",
        correctAnswer = "Ini / saat ini / aslinya",
        audioToSpeak = "本",
        pictureOptions = listOf(
            PictureOption("u170_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u170_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u170_s7_p2_opt1_1", "Ini / saat ini / aslinya", "", R.drawable.art_rel_care, true),
            PictureOption("u170_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u170_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "立即",
        targetPinyin = "lìjí",
        targetTranslation = "Segera / langsung",
        correctAnswer = "Segera / langsung",
        audioToSpeak = "立即",
        pictureOptions = listOf(
            PictureOption("u170_s7_p2_q2_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u170_s7_p2_q2_pc1_opt1", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u170_s7_p2_q2_pc1_opt2", "Segera / langsung", "", R.drawable.art_cal_today, true),
            PictureOption("u170_s7_p2_q2_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u170_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u170_s7_p2_m2_1", "立即", "lìjí", "Segera / langsung"),
            MatchPairItem("u170_s7_p2_m2_2", "本", "běn", "Ini / saat ini / aslinya")
        )
    ),

    Exercise(
        id = "u170_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Ini / saat ini / aslinya",
        sentenceWithBlank = "本 (________)",
        targetHanzi = "本",
        targetPinyin = "běn",
        correctAnswer = "ben",
        keyboardKeys = listOf("b", "e", "n", "a", "i", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "本"
    ),

    Exercise(
        id = "u170_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听到 消息 后 我 立即 回去。",
        targetPinyin = "Tīngdào xiāoxi hòu wǒ lìjí huíqù.",
        targetTranslation = "Setelah mendengar kabar saya segera pulang.",
        correctAnswer = "Setelah mendengar kabar saya segera pulang.",
        audioToSpeak = "听到消息后我立即回去。",
        options = listOf(
            "Setelah mendengar kabar saya segera pulang.",
            "Dia adalah seorang sukarelawan.",
            "Hari ini dia menghadiri rapat.",
            "Di sini dipamerkan banyak lukisan yang indah."
        )
    ),

    Exercise(
        id = "u170_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "本 月 的 活动 非常 有意思。",
        targetPinyin = "Běn yuè de huódòng fēicháng yǒuyìsi.",
        targetTranslation = "Kegiatan bulan ini sangat menarik.",
        correctAnswer = "Kegiatan bulan ini sangat menarik.",
        illustrationRes = 0,
        audioToSpeak = "本月的活动非常有意思。",
        options = listOf(
            "Kegiatan bulan ini sangat menarik.",
            "Tolong kamu segera kemari.",
            "Minggu ini kami ujian.",
            "Setelah mendengar kabar saya segera pulang."
        )
    ),

    Exercise(
        id = "u170_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah mendengar kabar saya segera pulang.",
        targetHanzi = "听到 消息 后 我 立即 回去。",
        targetPinyin = "Tīngdào xiāoxi hòu wǒ lìjí huíqù.",
        wordChips = listOf("听到:Tīngdào", "后:hòu", "回去。:huíqù.", "立即:lìjí", "消息:xiāoxi", "我:wǒ"),
        correctAnswer = "听到,消息,后,我,立即,回去。",
        illustrationRes = 0,
        audioToSpeak = "听到消息后我立即回去。"
    ),

    Exercise(
        id = "u170_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kegiatan bulan ini sangat menarik.",
        targetHanzi = "本 月 的 活动 非常 有意思。",
        targetPinyin = "Běn yuè de huódòng fēicháng yǒuyìsi.",
        wordChips = listOf("的:de", "非常:fēicháng", "有意思。:yǒuyìsi.", "本:Běn", "月:yuè", "活动:huódòng"),
        correctAnswer = "本,月,的,活动,非常,有意思。",
        audioToSpeak = "本月的活动非常有意思。"
    )
)
