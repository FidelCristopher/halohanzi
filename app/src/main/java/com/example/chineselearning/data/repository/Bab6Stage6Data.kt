package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 6 - Stage 6: Rumah, Keluarga & Tinggal
 * Kosakata: 家 (jiā), 家人 (jiārén), 住 (zhù)
 */

val bab6Stage6Part1Exercises = listOf(
    Exercise(
        id = "u6_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "下班后我马上回家",
        targetPinyin = "Xiàbān hòu wǒ mǎshàng huíjiā",
        targetTranslation = "Sepulang kerja saya langsung pulang ke rumah.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("马上:mǎshàng", "后:hòu", "我:wǒ", "下班:Xiàbān", "回家:huíjiā"),
        correctAnswer = "下班,后,我,马上,回家",
        audioToSpeak = "下班后我马上回家。"
    ),
    Exercise(
        id = "u6_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你住在哪儿",
        targetPinyin = "Nǐ zhù zài nǎr",
        targetTranslation = "Kamu tinggal di mana?",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("在:zài", "住:zhù", "你:Nǐ", "哪儿:nǎr"),
        correctAnswer = "你,住,在,哪儿",
        audioToSpeak = "你住在哪儿。"
    ),
    Exercise(
        id = "u6_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "下班后我马上回家",
        targetPinyin = "Xiàbān hòu wǒ mǎshàng huíjiā",
        targetTranslation = "Sepulang kerja saya langsung pulang ke rumah.",
        sentenceWithBlank = "____ 后 我 马上 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("下班:Xiàbān", "回家:huíjiā", "马上:mǎshàng", "后:hòu"),
        correctAnswer = "下班,回家",
        audioToSpeak = "下班后我马上回家。"
    ),
    Exercise(
        id = "u6_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你住在哪儿",
        targetPinyin = "Nǐ zhù zài nǎr",
        targetTranslation = "Kamu tinggal di mana?",
        sentenceWithBlank = "____ 住 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "哪儿:nǎr", "在:zài", "住:zhù"),
        correctAnswer = "你,哪儿",
        audioToSpeak = "你住在哪儿。"
    ),
    Exercise(
        id = "u6_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家",
        targetPinyin = "jiā",
        targetTranslation = "rumah / keluarga",
        correctAnswer = "rumah / keluarga",
        audioToSpeak = "家",
        pictureOptions = listOf(
            PictureOption("u6_s6_p1_p1_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u6_s6_p1_p1_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u6_s6_p1_p1_1", "rumah / keluarga", "", R.drawable.art_fam_home, true),
            PictureOption("u6_s6_p1_p1_2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u6_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家人",
        targetPinyin = "jiārén",
        targetTranslation = "anggota keluarga",
        correctAnswer = "anggota keluarga",
        audioToSpeak = "家人",
        pictureOptions = listOf(
            PictureOption("u6_s6_p1_p2_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u6_s6_p1_p2_1", "anggota keluarga", "", R.drawable.art_fam_home, true),
            PictureOption("u6_s6_p1_p2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u6_s6_p1_p2_3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u6_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爸爸",
        targetPinyin = "bàba",
        targetTranslation = "ayah",
        correctAnswer = "ayah",
        audioToSpeak = "爸爸",
        pictureOptions = listOf(
            PictureOption("u6_s6_p1_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u6_s6_p1_q3_pc1_opt4", "ayah", "", R.drawable.art_fam_father, true),
            PictureOption("u6_s6_p1_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u6_s6_p1_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u6_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妈妈",
        targetPinyin = "māma",
        targetTranslation = "ibu",
        correctAnswer = "ibu",
        audioToSpeak = "妈妈",
        pictureOptions = listOf(
            PictureOption("u6_s6_p1_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u6_s6_p1_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u6_s6_p1_q3_pc2_opt2", "ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u6_s6_p1_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u6_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u6_s6_p1_q3_1", "家", "jiā", "rumah / keluarga"),
            MatchPairItem("u6_s6_p1_q3_2", "家人", "jiārén", "anggota keluarga"),
            MatchPairItem("u6_s6_p1_q3_3", "爸爸", "bàba", "ayah"),
            MatchPairItem("u6_s6_p1_q3_4", "妈妈", "māma", "ibu")
        )
    ),
    Exercise(
        id = "u6_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rumah / keluarga",
        sentenceWithBlank = "家 (________)",
        targetHanzi = "家",
        targetPinyin = "jiā",
        correctAnswer = "jia",
        keyboardKeys = listOf("j", "i", "a", "e", "o", "u", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "家"
    ),
    Exercise(
        id = "u6_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anggota keluarga",
        sentenceWithBlank = "家人 (________)",
        targetHanzi = "家人",
        targetPinyin = "jiārén",
        correctAnswer = "jiaren",
        keyboardKeys = listOf("j", "i", "a", "r", "e", "n", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "家人"
    ),
    Exercise(
        id = "u6_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下班 后 我 马上 回家",
        targetPinyin = "Xiàbān hòu wǒ mǎshàng huíjiā",
        targetTranslation = "Sepulang kerja saya langsung pulang ke rumah.",
        options = listOf(
            "Sepulang kerja saya langsung pulang ke rumah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sepulang kerja saya langsung pulang ke rumah.",
        audioToSpeak = "下班后我马上回家。"
    ),
    Exercise(
        id = "u6_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 住 在 哪儿",
        targetPinyin = "Nǐ zhù zài nǎr",
        targetTranslation = "Kamu tinggal di mana?",
        options = listOf(
            "Kamu tinggal di mana?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kamu tinggal di mana?",
        audioToSpeak = "你住在哪儿。"
    ),
    Exercise(
        id = "u6_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下班 后 我 马上 回家",
        targetPinyin = "Xiàbān hòu wǒ mǎshàng huíjiā",
        targetTranslation = "Sepulang kerja saya langsung pulang ke rumah.",
        sentenceWithBlank = "Sepulang kerja saya langsung pulang ke ________.",
        options = listOf("kakak laki-laki", "ibu", "rumah", "ayah"),
        correctAnswer = "rumah",
        audioToSpeak = "下班后我马上回家。"
    ),
    Exercise(
        id = "u6_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sepulang kerja saya langsung pulang ke rumah.",
        targetHanzi = "下班 后 我 马上 回家",
        targetPinyin = "Xiàbān hòu wǒ mǎshàng huíjiā",
        wordChips = listOf("马上:mǎshàng", "后:hòu", "我:wǒ", "下班:Xiàbān", "回家:huíjiā"),
        correctAnswer = "下班,后,我,马上,回家",
        illustrationRes = 0,
        audioToSpeak = "下班后我马上回家。"
    ),
    Exercise(
        id = "u6_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kamu tinggal di mana?",
        targetHanzi = "你 住 在 哪儿",
        targetPinyin = "Nǐ zhù zài nǎr",
        wordChips = listOf("在:zài", "住:zhù", "你:Nǐ", "哪儿:nǎr"),
        correctAnswer = "你,住,在,哪儿",
        audioToSpeak = "你住在哪儿。"
    )
)

val bab6Stage6Part2Exercises = listOf(
    Exercise(
        id = "u6_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家人",
        targetPinyin = "jiārén",
        targetTranslation = "anggota keluarga",
        correctAnswer = "anggota keluarga",
        audioToSpeak = "家人",
        pictureOptions = listOf(
            PictureOption("u6_s6_p2_p1_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u6_s6_p2_p1_1", "anggota keluarga", "", R.drawable.art_fam_home, true),
            PictureOption("u6_s6_p2_p1_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u6_s6_p2_p1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u6_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "住",
        targetPinyin = "zhù",
        targetTranslation = "tinggal",
        correctAnswer = "tinggal",
        audioToSpeak = "住",
        pictureOptions = listOf(
            PictureOption("u6_s6_p2_p2_2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u6_s6_p2_p2_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u6_s6_p2_p2_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u6_s6_p2_p2_1", "tinggal", "", R.drawable.art_fam_home, true)
        )
    ),
    Exercise(
        id = "u6_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爸爸",
        targetPinyin = "bàba",
        targetTranslation = "ayah",
        correctAnswer = "ayah",
        audioToSpeak = "爸爸",
        pictureOptions = listOf(
            PictureOption("u6_s6_p2_q3_pc1_opt1", "ayah", "", R.drawable.art_fam_father, true),
            PictureOption("u6_s6_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u6_s6_p2_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u6_s6_p2_q3_pc1_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u6_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妈妈",
        targetPinyin = "māma",
        targetTranslation = "ibu",
        correctAnswer = "ibu",
        audioToSpeak = "妈妈",
        pictureOptions = listOf(
            PictureOption("u6_s6_p2_q3_pc2_opt4", "ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u6_s6_p2_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u6_s6_p2_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u6_s6_p2_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u6_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u6_s6_p2_q3_1", "家人", "jiārén", "anggota keluarga"),
            MatchPairItem("u6_s6_p2_q3_2", "住", "zhù", "tinggal"),
            MatchPairItem("u6_s6_p2_q3_3", "爸爸", "bàba", "ayah"),
            MatchPairItem("u6_s6_p2_q3_4", "妈妈", "māma", "ibu")
        )
    ),
    Exercise(
        id = "u6_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anggota keluarga",
        sentenceWithBlank = "家人 (________)",
        targetHanzi = "家人",
        targetPinyin = "jiārén",
        correctAnswer = "jiaren",
        keyboardKeys = listOf("j", "i", "a", "r", "e", "n", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "家人"
    ),
    Exercise(
        id = "u6_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tinggal",
        sentenceWithBlank = "住 (________)",
        targetHanzi = "住",
        targetPinyin = "zhù",
        correctAnswer = "zhu",
        keyboardKeys = listOf("z", "h", "u", "a", "e", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "住"
    ),
    Exercise(
        id = "u6_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末我 喜欢 和 家人 一起 吃饭",
        targetPinyin = "Zhōumòwǒ xǐhuan hé jiārén yìqǐ chīfàn",
        targetTranslation = "Akhir pekan saya suka makan bersama keluarga.",
        options = listOf(
            "Akhir pekan saya suka makan bersama keluarga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan saya suka makan bersama keluarga.",
        audioToSpeak = "周末我喜欢和家人一起吃饭。"
    ),
    Exercise(
        id = "u6_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 住在离 学校 很近 的 地方",
        targetPinyin = "Wǒmen zhùzàilí xuéxiào hěnjìn de dìfang",
        targetTranslation = "Kami tinggal di tempat yang sangat dekat dengan sekolah.",
        options = listOf(
            "Kami tinggal di tempat yang sangat dekat dengan sekolah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kami tinggal di tempat yang sangat dekat dengan sekolah.",
        audioToSpeak = "我们住在离学校很近的地方。"
    ),
    Exercise(
        id = "u6_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末我 喜欢 和 家人 一起 吃饭",
        targetPinyin = "Zhōumòwǒ xǐhuan hé jiārén yìqǐ chīfàn",
        targetTranslation = "Akhir pekan saya suka makan bersama keluarga.",
        sentenceWithBlank = "Arti dari 「家人」 adalah ________.",
        options = listOf("ayah", "anggota keluarga", "kakak laki-laki", "ibu"),
        correctAnswer = "anggota keluarga",
        audioToSpeak = "周末我喜欢和家人一起吃饭。"
    ),
    Exercise(
        id = "u6_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan saya suka makan bersama keluarga.",
        targetHanzi = "周末我 喜欢 和 家人 一起 吃饭",
        targetPinyin = "Zhōumòwǒ xǐhuan hé jiārén yìqǐ chīfàn",
        wordChips = listOf("周末我:Zhōumòwǒ", "吃饭:chīfàn", "家人:jiārén", "喜欢:xǐhuan", "和:hé", "一起:yìqǐ"),
        correctAnswer = "周末我,喜欢,和,家人,一起,吃饭",
        illustrationRes = 0,
        audioToSpeak = "周末我喜欢和家人一起吃饭。"
    ),
    Exercise(
        id = "u6_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kami tinggal di tempat yang sangat dekat dengan sekolah.",
        targetHanzi = "我们 住在离 学校 很近 的 地方",
        targetPinyin = "Wǒmen zhùzàilí xuéxiào hěnjìn de dìfang",
        wordChips = listOf("地方:dìfang", "住在离:zhùzàilí", "我们:Wǒmen", "很近:hěnjìn", "学校:xuéxiào", "的:de"),
        correctAnswer = "我们,住在离,学校,很近,的,地方",
        audioToSpeak = "我们住在离学校很近的地方。"
    )
)
