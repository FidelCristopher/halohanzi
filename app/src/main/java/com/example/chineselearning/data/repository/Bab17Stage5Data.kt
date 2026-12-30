package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 17 - Stage 5: Sejak Kecil & Ulang Tahun
 * Kosakata: 从小 (cóngxiǎo), 生日 (shēngrì)
 */

val bab17Stage5Part1Exercises = listOf(
    Exercise(
        id = "u17_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她从小喜欢唱歌",
        targetPinyin = "Tā cóngxiǎo xǐhuan chànggē",
        targetTranslation = "Sejak kecil dia suka menyanyi.",
        dialogueSpeakerText = "祝你生日快乐",
        dialogueSpeakerPinyin = "Zhù nǐ shēngrì kuàilè",
        dialogueBlankIsFirst = true,
        wordChips = listOf("喜欢:xǐhuan", "她:Tā", "从小:cóngxiǎo", "唱歌:chànggē"),
        correctAnswer = "她,从小,喜欢,唱歌",
        audioToSpeak = "她从小喜欢唱歌。"
    ),
    Exercise(
        id = "u17_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "祝你生日快乐",
        targetPinyin = "Zhù nǐ shēngrì kuàilè",
        targetTranslation = "Selamat ulang tahun untukmu.",
        dialogueSpeakerText = "她从小喜欢唱歌",
        dialogueSpeakerPinyin = "Tā cóngxiǎo xǐhuan chànggē",
        dialogueBlankIsFirst = false,
        wordChips = listOf("祝:Zhù", "快乐:kuàilè", "生日:shēngrì", "你:nǐ"),
        correctAnswer = "祝,你,生日,快乐",
        audioToSpeak = "祝你生日快乐。"
    ),
    Exercise(
        id = "u17_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她从小喜欢唱歌",
        targetPinyin = "Tā cóngxiǎo xǐhuan chànggē",
        targetTranslation = "Sejak kecil dia suka menyanyi.",
        sentenceWithBlank = "____ 从小 喜欢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "唱歌:chànggē", "喜欢:xǐhuan", "从小:cóngxiǎo"),
        correctAnswer = "她,唱歌",
        audioToSpeak = "她从小喜欢唱歌。"
    ),
    Exercise(
        id = "u17_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "祝你生日快乐",
        targetPinyin = "Zhù nǐ shēngrì kuàilè",
        targetTranslation = "Selamat ulang tahun untukmu.",
        sentenceWithBlank = "____ 你 生日 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("祝:Zhù", "快乐:kuàilè", "生日:shēngrì", "你:nǐ"),
        correctAnswer = "祝,快乐",
        audioToSpeak = "祝你生日快乐。"
    ),
    Exercise(
        id = "u17_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从小",
        targetPinyin = "cóngxiǎo",
        targetTranslation = "sejak kecil",
        correctAnswer = "sejak kecil",
        audioToSpeak = "从小",
        pictureOptions = listOf(
            PictureOption("u17_s5_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u17_s5_p1_p1_1", "sejak kecil", "", R.drawable.art_tour_travel, true),
            PictureOption("u17_s5_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u17_s5_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u17_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生日",
        targetPinyin = "shēngrì",
        targetTranslation = "ulang tahun",
        correctAnswer = "ulang tahun",
        audioToSpeak = "生日",
        pictureOptions = listOf(
            PictureOption("u17_s5_p1_p2_1", "ulang tahun", "", R.drawable.art_social_party, true),
            PictureOption("u17_s5_p1_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u17_s5_p1_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u17_s5_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u17_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爷爷",
        targetPinyin = "yéye",
        targetTranslation = "kakek",
        correctAnswer = "kakek",
        audioToSpeak = "爷爷",
        pictureOptions = listOf(
            PictureOption("u17_s5_p1_q3_pc1_opt2", "kakek", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u17_s5_p1_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u17_s5_p1_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u17_s5_p1_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u17_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奶奶",
        targetPinyin = "nǎinai",
        targetTranslation = "nenek",
        correctAnswer = "nenek",
        audioToSpeak = "奶奶",
        pictureOptions = listOf(
            PictureOption("u17_s5_p1_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u17_s5_p1_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u17_s5_p1_q3_pc2_opt2", "nenek", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u17_s5_p1_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u17_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u17_s5_p1_q3_1", "从小", "cóngxiǎo", "sejak kecil"),
            MatchPairItem("u17_s5_p1_q3_2", "生日", "shēngrì", "ulang tahun"),
            MatchPairItem("u17_s5_p1_q3_3", "爷爷", "yéye", "kakek"),
            MatchPairItem("u17_s5_p1_q3_4", "奶奶", "nǎinai", "nenek")
        )
    ),
    Exercise(
        id = "u17_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sejak kecil",
        sentenceWithBlank = "从小 (________)",
        targetHanzi = "从小",
        targetPinyin = "cóngxiǎo",
        correctAnswer = "congxiao",
        keyboardKeys = listOf("c", "o", "n", "g", "x", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "从小"
    ),
    Exercise(
        id = "u17_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ulang tahun",
        sentenceWithBlank = "生日 (________)",
        targetHanzi = "生日",
        targetPinyin = "shēngrì",
        correctAnswer = "shengri",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "r", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "生日"
    ),
    Exercise(
        id = "u17_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 从小 喜欢 唱歌",
        targetPinyin = "Tā cóngxiǎo xǐhuan chànggē",
        targetTranslation = "Sejak kecil dia suka menyanyi.",
        options = listOf(
            "Sejak kecil dia suka menyanyi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sejak kecil dia suka menyanyi.",
        audioToSpeak = "她从小喜欢唱歌。"
    ),
    Exercise(
        id = "u17_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "祝 你 生日 快乐",
        targetPinyin = "Zhù nǐ shēngrì kuàilè",
        targetTranslation = "Selamat ulang tahun untukmu.",
        options = listOf(
            "Selamat ulang tahun untukmu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selamat ulang tahun untukmu.",
        audioToSpeak = "祝你生日快乐。"
    ),
    Exercise(
        id = "u17_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她 从小 喜欢 唱歌",
        targetPinyin = "Tā cóngxiǎo xǐhuan chànggē",
        targetTranslation = "Sejak kecil dia suka menyanyi.",
        sentenceWithBlank = "________ dia suka menyanyi.",
        options = listOf("kakek", "sejak kecil", "nenek", "suami"),
        correctAnswer = "sejak kecil",
        audioToSpeak = "她从小喜欢唱歌。"
    ),
    Exercise(
        id = "u17_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sejak kecil dia suka menyanyi.",
        targetHanzi = "她 从小 喜欢 唱歌",
        targetPinyin = "Tā cóngxiǎo xǐhuan chànggē",
        wordChips = listOf("喜欢:xǐhuan", "她:Tā", "从小:cóngxiǎo", "唱歌:chànggē"),
        correctAnswer = "她,从小,喜欢,唱歌",
        illustrationRes = 0,
        audioToSpeak = "她从小喜欢唱歌。"
    ),
    Exercise(
        id = "u17_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Selamat ulang tahun untukmu.",
        targetHanzi = "祝 你 生日 快乐",
        targetPinyin = "Zhù nǐ shēngrì kuàilè",
        wordChips = listOf("祝:Zhù", "快乐:kuàilè", "生日:shēngrì", "你:nǐ"),
        correctAnswer = "祝,你,生日,快乐",
        audioToSpeak = "祝你生日快乐。"
    )
)

val bab17Stage5Part2Exercises = listOf(
    Exercise(
        id = "u17_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "从小",
        targetPinyin = "cóngxiǎo",
        targetTranslation = "sejak kecil",
        correctAnswer = "sejak kecil",
        audioToSpeak = "从小",
        pictureOptions = listOf(
            PictureOption("u17_s5_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u17_s5_p2_p1_1", "sejak kecil", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u17_s5_p2_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u17_s5_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u17_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "生日",
        targetPinyin = "shēngrì",
        targetTranslation = "ulang tahun",
        correctAnswer = "ulang tahun",
        audioToSpeak = "生日",
        pictureOptions = listOf(
            PictureOption("u17_s5_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u17_s5_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u17_s5_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u17_s5_p2_p2_1", "ulang tahun", "", R.drawable.art_social_party, true)
        )
    ),
    Exercise(
        id = "u17_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爷爷",
        targetPinyin = "yéye",
        targetTranslation = "kakek",
        correctAnswer = "kakek",
        audioToSpeak = "爷爷",
        pictureOptions = listOf(
            PictureOption("u17_s5_p2_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u17_s5_p2_q3_pc1_opt2", "kakek", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u17_s5_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u17_s5_p2_q3_pc1_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u17_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "奶奶",
        targetPinyin = "nǎinai",
        targetTranslation = "nenek",
        correctAnswer = "nenek",
        audioToSpeak = "奶奶",
        pictureOptions = listOf(
            PictureOption("u17_s5_p2_q3_pc2_opt2", "nenek", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u17_s5_p2_q3_pc2_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u17_s5_p2_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u17_s5_p2_q3_pc2_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u17_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u17_s5_p2_q3_1", "从小", "cóngxiǎo", "sejak kecil"),
            MatchPairItem("u17_s5_p2_q3_2", "生日", "shēngrì", "ulang tahun"),
            MatchPairItem("u17_s5_p2_q3_3", "爷爷", "yéye", "kakek"),
            MatchPairItem("u17_s5_p2_q3_4", "奶奶", "nǎinai", "nenek")
        )
    ),
    Exercise(
        id = "u17_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sejak kecil",
        sentenceWithBlank = "从小 (________)",
        targetHanzi = "从小",
        targetPinyin = "cóngxiǎo",
        correctAnswer = "congxiao",
        keyboardKeys = listOf("c", "o", "n", "g", "x", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "从小"
    ),
    Exercise(
        id = "u17_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ulang tahun",
        sentenceWithBlank = "生日 (________)",
        targetHanzi = "生日",
        targetPinyin = "shēngrì",
        correctAnswer = "shengri",
        keyboardKeys = listOf("s", "h", "e", "n", "g", "r", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "生日"
    ),
    Exercise(
        id = "u17_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我从小 就和 哥哥 一起 学 游泳",
        targetPinyin = "Wǒcóngxiǎo jiùhé gēge yìqǐ xué yóuyǒng",
        targetTranslation = "Sejak kecil saya belajar berenang bersama kakak.",
        options = listOf(
            "Sejak kecil saya belajar berenang bersama kakak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sejak kecil saya belajar berenang bersama kakak.",
        audioToSpeak = "我从小就和哥哥一起学游泳。"
    ),
    Exercise(
        id = "u17_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天是 妈妈的 生日 我 买了 蛋糕",
        targetPinyin = "Míngtiānshì māmade shēngrì wǒ mǎile dàngāo",
        targetTranslation = "Besok ulang tahun ibu, saya sudah membeli kue.",
        options = listOf(
            "Besok ulang tahun ibu, saya sudah membeli kue.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Besok ulang tahun ibu, saya sudah membeli kue.",
        audioToSpeak = "明天是妈妈的生日我买了蛋糕。"
    ),
    Exercise(
        id = "u17_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我从小 就和 哥哥 一起 学 游泳",
        targetPinyin = "Wǒcóngxiǎo jiùhé gēge yìqǐ xué yóuyǒng",
        targetTranslation = "Sejak kecil saya belajar berenang bersama kakak.",
        sentenceWithBlank = "________ saya belajar berenang bersama kakak.",
        options = listOf("suami", "nenek", "sejak kecil", "kakek"),
        correctAnswer = "sejak kecil",
        audioToSpeak = "我从小就和哥哥一起学游泳。"
    ),
    Exercise(
        id = "u17_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sejak kecil saya belajar berenang bersama kakak.",
        targetHanzi = "我从小 就和 哥哥 一起 学 游泳",
        targetPinyin = "Wǒcóngxiǎo jiùhé gēge yìqǐ xué yóuyǒng",
        wordChips = listOf("哥哥:gēge", "我从小:Wǒcóngxiǎo", "一起:yìqǐ", "就和:jiùhé", "学:xué", "游泳:yóuyǒng"),
        correctAnswer = "我从小,就和,哥哥,一起,学,游泳",
        illustrationRes = 0,
        audioToSpeak = "我从小就和哥哥一起学游泳。"
    ),
    Exercise(
        id = "u17_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Besok ulang tahun ibu, saya sudah membeli kue.",
        targetHanzi = "明天是 妈妈的 生日 我 买了 蛋糕",
        targetPinyin = "Míngtiānshì māmade shēngrì wǒ mǎile dàngāo",
        wordChips = listOf("妈妈的:māmade", "明天是:Míngtiānshì", "我:wǒ", "买了:mǎile", "生日:shēngrì", "蛋糕:dàngāo"),
        correctAnswer = "明天是,妈妈的,生日,我,买了,蛋糕",
        audioToSpeak = "明天是妈妈的生日我买了蛋糕。"
    )
)
