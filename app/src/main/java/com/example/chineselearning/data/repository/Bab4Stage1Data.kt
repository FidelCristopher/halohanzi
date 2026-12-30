package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 4 - Stage 1: Hari Ini, Besok & Kemarin
 * Kosakata: 今天 (jīntiān), 明天 (míngtiān), 昨天 (zuótiān)
 */

val bab4Stage1Part1Exercises = listOf(
    Exercise(
        id = "u4_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今天天气真好",
        targetPinyin = "Jīntiān tiānqì zhēn hǎo",
        targetTranslation = "Cuaca hari ini benar-benar cerah.",
        dialogueSpeakerText = "知道了，谢谢提醒！",
        dialogueSpeakerPinyin = "Zhīdào le, xièxie tíxǐng!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("真:zhēn", "好:hǎo", "天气:tiānqì", "今天:Jīntiān"),
        correctAnswer = "今天,天气,真,好",
        audioToSpeak = "今天天气真好。"
    ),
    Exercise(
        id = "u4_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天我去学校",
        targetPinyin = "Míngtiān wǒ qù xuéxiào",
        targetTranslation = "Besok saya pergi ke sekolah.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:wǒ", "学校:xuéxiào", "明天:Míngtiān", "去:qù"),
        correctAnswer = "明天,我,去,学校",
        audioToSpeak = "明天我去学校。"
    ),
    Exercise(
        id = "u4_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今天天气真好",
        targetPinyin = "Jīntiān tiānqì zhēn hǎo",
        targetTranslation = "Cuaca hari ini benar-benar cerah.",
        sentenceWithBlank = "____ 天气 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今天:Jīntiān", "好:hǎo", "真:zhēn", "天气:tiānqì"),
        correctAnswer = "今天,好",
        audioToSpeak = "今天天气真好。"
    ),
    Exercise(
        id = "u4_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天我去学校",
        targetPinyin = "Míngtiān wǒ qù xuéxiào",
        targetTranslation = "Besok saya pergi ke sekolah.",
        sentenceWithBlank = "____ 我 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "学校:xuéxiào", "我:wǒ", "去:qù"),
        correctAnswer = "明天,学校",
        audioToSpeak = "明天我去学校。"
    ),
    Exercise(
        id = "u4_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今天",
        targetPinyin = "jīntiān",
        targetTranslation = "hari ini",
        correctAnswer = "hari ini",
        audioToSpeak = "今天",
        pictureOptions = listOf(
            PictureOption("u4_s1_p1_p1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u4_s1_p1_p1_1", "hari ini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u4_s1_p1_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u4_s1_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u4_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明天",
        targetPinyin = "míngtiān",
        targetTranslation = "besok",
        correctAnswer = "besok",
        audioToSpeak = "明天",
        pictureOptions = listOf(
            PictureOption("u4_s1_p1_p2_4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u4_s1_p1_p2_1", "besok", "", R.drawable.art_cal_today, true),
            PictureOption("u4_s1_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u4_s1_p1_p2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u4_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "昨天",
        targetPinyin = "zuótiān",
        targetTranslation = "kemarin",
        correctAnswer = "kemarin",
        audioToSpeak = "昨天",
        pictureOptions = listOf(
            PictureOption("u4_s1_p1_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u4_s1_p1_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u4_s1_p1_q3_pc1_opt3", "kemarin", "", R.drawable.art_cal_today, true),
            PictureOption("u4_s1_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u4_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "星期",
        targetPinyin = "xīngqī",
        targetTranslation = "pekan / hari",
        correctAnswer = "pekan / hari",
        audioToSpeak = "星期",
        pictureOptions = listOf(
            PictureOption("u4_s1_p1_q3_pc2_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u4_s1_p1_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u4_s1_p1_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u4_s1_p1_q3_pc2_opt1", "pekan / hari", "", R.drawable.art_cal_today, true)
        )
    ),
    Exercise(
        id = "u4_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u4_s1_p1_q3_1", "今天", "jīntiān", "hari ini"),
            MatchPairItem("u4_s1_p1_q3_2", "明天", "míngtiān", "besok"),
            MatchPairItem("u4_s1_p1_q3_3", "昨天", "zuótiān", "kemarin"),
            MatchPairItem("u4_s1_p1_q3_4", "星期", "xīngqī", "pekan / hari")
        )
    ),
    Exercise(
        id = "u4_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hari ini",
        sentenceWithBlank = "今天 (________)",
        targetHanzi = "今天",
        targetPinyin = "jīntiān",
        correctAnswer = "jintian",
        keyboardKeys = listOf("j", "i", "n", "t", "a", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "今天"
    ),
    Exercise(
        id = "u4_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "besok",
        sentenceWithBlank = "明天 (________)",
        targetHanzi = "明天",
        targetPinyin = "míngtiān",
        correctAnswer = "mingtian",
        keyboardKeys = listOf("m", "i", "n", "g", "t", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "明天"
    ),
    Exercise(
        id = "u4_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 天气 真 好",
        targetPinyin = "Jīntiān tiānqì zhēn hǎo",
        targetTranslation = "Cuaca hari ini benar-benar cerah.",
        options = listOf(
            "Cuaca hari ini benar-benar cerah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Cuaca hari ini benar-benar cerah.",
        audioToSpeak = "今天天气真好。"
    ),
    Exercise(
        id = "u4_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 我 去 学校",
        targetPinyin = "Míngtiān wǒ qù xuéxiào",
        targetTranslation = "Besok saya pergi ke sekolah.",
        options = listOf(
            "Besok saya pergi ke sekolah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Besok saya pergi ke sekolah.",
        audioToSpeak = "明天我去学校。"
    ),
    Exercise(
        id = "u4_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "今天 天气 真 好",
        targetPinyin = "Jīntiān tiānqì zhēn hǎo",
        targetTranslation = "Cuaca hari ini benar-benar cerah.",
        sentenceWithBlank = "Cuaca ________ benar-benar cerah.",
        options = listOf("hari ini", "kemarin", "pekan", "besok"),
        correctAnswer = "hari ini",
        audioToSpeak = "今天天气真好。"
    ),
    Exercise(
        id = "u4_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca hari ini benar-benar cerah.",
        targetHanzi = "今天 天气 真 好",
        targetPinyin = "Jīntiān tiānqì zhēn hǎo",
        wordChips = listOf("真:zhēn", "好:hǎo", "天气:tiānqì", "今天:Jīntiān"),
        correctAnswer = "今天,天气,真,好",
        illustrationRes = 0,
        audioToSpeak = "今天天气真好。"
    ),
    Exercise(
        id = "u4_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Besok saya pergi ke sekolah.",
        targetHanzi = "明天 我 去 学校",
        targetPinyin = "Míngtiān wǒ qù xuéxiào",
        wordChips = listOf("我:wǒ", "学校:xuéxiào", "明天:Míngtiān", "去:qù"),
        correctAnswer = "明天,我,去,学校",
        audioToSpeak = "明天我去学校。"
    )
)

val bab4Stage1Part2Exercises = listOf(
    Exercise(
        id = "u4_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "明天",
        targetPinyin = "míngtiān",
        targetTranslation = "besok",
        correctAnswer = "besok",
        audioToSpeak = "明天",
        pictureOptions = listOf(
            PictureOption("u4_s1_p2_p1_1", "besok", "", R.drawable.art_cal_today, true),
            PictureOption("u4_s1_p2_p1_4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u4_s1_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u4_s1_p2_p1_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u4_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "昨天",
        targetPinyin = "zuótiān",
        targetTranslation = "kemarin",
        correctAnswer = "kemarin",
        audioToSpeak = "昨天",
        pictureOptions = listOf(
            PictureOption("u4_s1_p2_p2_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u4_s1_p2_p2_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u4_s1_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u4_s1_p2_p2_1", "kemarin", "", R.drawable.art_cal_today, true)
        )
    ),
    Exercise(
        id = "u4_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "今天",
        targetPinyin = "jīntiān",
        targetTranslation = "hari ini",
        correctAnswer = "hari ini",
        audioToSpeak = "今天",
        pictureOptions = listOf(
            PictureOption("u4_s1_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u4_s1_p2_q3_pc1_opt3", "hari ini", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u4_s1_p2_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u4_s1_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u4_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "星期",
        targetPinyin = "xīngqī",
        targetTranslation = "pekan / hari",
        correctAnswer = "pekan / hari",
        audioToSpeak = "星期",
        pictureOptions = listOf(
            PictureOption("u4_s1_p2_q3_pc2_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u4_s1_p2_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u4_s1_p2_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u4_s1_p2_q3_pc2_opt4", "pekan / hari", "", R.drawable.art_cal_today, true)
        )
    ),
    Exercise(
        id = "u4_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u4_s1_p2_q3_1", "明天", "míngtiān", "besok"),
            MatchPairItem("u4_s1_p2_q3_2", "昨天", "zuótiān", "kemarin"),
            MatchPairItem("u4_s1_p2_q3_3", "今天", "jīntiān", "hari ini"),
            MatchPairItem("u4_s1_p2_q3_4", "星期", "xīngqī", "pekan / hari")
        )
    ),
    Exercise(
        id = "u4_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "besok",
        sentenceWithBlank = "明天 (________)",
        targetHanzi = "明天",
        targetPinyin = "míngtiān",
        correctAnswer = "mingtian",
        keyboardKeys = listOf("m", "i", "n", "g", "t", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "明天"
    ),
    Exercise(
        id = "u4_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemarin",
        sentenceWithBlank = "昨天 (________)",
        targetHanzi = "昨天",
        targetPinyin = "zuótiān",
        correctAnswer = "zuotian",
        keyboardKeys = listOf("z", "u", "o", "t", "i", "a", "n", "e", "b", "d", "g", "h"),
        audioToSpeak = "昨天"
    ),
    Exercise(
        id = "u4_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "昨天 我在 家 看 了 电影",
        targetPinyin = "Zuótiān wǒzài jiā kàn le diànyǐng",
        targetTranslation = "Kemarin saya menonton film di rumah.",
        options = listOf(
            "Kemarin saya menonton film di rumah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kemarin saya menonton film di rumah.",
        audioToSpeak = "昨天我在家看了电影。"
    ),
    Exercise(
        id = "u4_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今天 很忙 明天 我们 再 聊",
        targetPinyin = "Jīntiān hěnmáng míngtiān wǒmen zài liáo",
        targetTranslation = "Hari ini sangat sibuk, besok kita ngobrol lagi.",
        options = listOf(
            "Hari ini sangat sibuk, besok kita ngobrol lagi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari ini sangat sibuk, besok kita ngobrol lagi.",
        audioToSpeak = "今天很忙明天我们再聊。"
    ),
    Exercise(
        id = "u4_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "昨天 我在 家 看 了 电影",
        targetPinyin = "Zuótiān wǒzài jiā kàn le diànyǐng",
        targetTranslation = "Kemarin saya menonton film di rumah.",
        sentenceWithBlank = "Arti dari 「明天」 adalah ________.",
        options = listOf("kemarin", "besok", "pekan", "hari ini"),
        correctAnswer = "besok",
        audioToSpeak = "昨天我在家看了电影。"
    ),
    Exercise(
        id = "u4_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemarin saya menonton film di rumah.",
        targetHanzi = "昨天 我在 家 看 了 电影",
        targetPinyin = "Zuótiān wǒzài jiā kàn le diànyǐng",
        wordChips = listOf("昨天:Zuótiān", "家:jiā", "我在:wǒzài", "了:le", "看:kàn", "电影:diànyǐng"),
        correctAnswer = "昨天,我在,家,看,了,电影",
        illustrationRes = 0,
        audioToSpeak = "昨天我在家看了电影。"
    ),
    Exercise(
        id = "u4_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hari ini sangat sibuk, besok kita ngobrol lagi.",
        targetHanzi = "今天 很忙 明天 我们 再 聊",
        targetPinyin = "Jīntiān hěnmáng míngtiān wǒmen zài liáo",
        wordChips = listOf("再:zài", "今天:Jīntiān", "明天:míngtiān", "很忙:hěnmáng", "聊:liáo", "我们:wǒmen"),
        correctAnswer = "今天,很忙,明天,我们,再,聊",
        audioToSpeak = "今天很忙明天我们再聊。"
    )
)
