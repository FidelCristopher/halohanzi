package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 242 - Stage 6: Wakil, Mencampur & Perkemahan
 * Kosakata: 副 (fù), 混合 (hùnhé), 夏令营 (xiàlìngyíng)
 */

val bab242Stage6Part1Exercises = listOf(
    Exercise(
        id = "u242_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天的会议由副经理主持",
        targetPinyin = "Míngtiān de huìyì yóu fù jīnglǐ zhǔchí",
        targetTranslation = "Rapat besok akan dipimpin oleh wakil manajer.",
        dialogueSpeakerText = "把牛奶和咖啡混合味道很香醇",
        dialogueSpeakerPinyin = "Bǎ niúnǎi hé kāfēi hùnhé wèidào hěn xiāngchún",
        dialogueBlankIsFirst = true,
        wordChips = listOf("主持:zhǔchí", "明天:Míngtiān", "经理:jīnglǐ", "副:fù", "会议:huìyì", "由:yóu", "的:de"),
        correctAnswer = "明天,的,会议,由,副,经理,主持",
        audioToSpeak = "明天的会议由副经理主持。"
    ),
    Exercise(
        id = "u242_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "把牛奶和咖啡混合味道很香醇",
        targetPinyin = "Bǎ niúnǎi hé kāfēi hùnhé wèidào hěn xiāngchún",
        targetTranslation = "Mencampur susu dan kopi menghasilkan rasa yang sangat harum.",
        dialogueSpeakerText = "明天的会议由副经理主持",
        dialogueSpeakerPinyin = "Míngtiān de huìyì yóu fù jīnglǐ zhǔchí",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "咖啡:kāfēi", "味道:wèidào", "混合:hùnhé", "把:Bǎ", "和:hé", "香醇:xiāngchún", "牛奶:niúnǎi"),
        correctAnswer = "把,牛奶,和,咖啡,混合,味道,很,香醇",
        audioToSpeak = "把牛奶和咖啡混合味道很香醇。"
    ),
    Exercise(
        id = "u242_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天的会议由副经理主持",
        targetPinyin = "Míngtiān de huìyì yóu fù jīnglǐ zhǔchí",
        targetTranslation = "Rapat besok akan dipimpin oleh wakil manajer.",
        sentenceWithBlank = "____ 的 会议 由 副 经理 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "主持:zhǔchí", "经理:jīnglǐ", "副:fù"),
        correctAnswer = "明天,主持",
        audioToSpeak = "明天的会议由副经理主持。"
    ),
    Exercise(
        id = "u242_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "把牛奶和咖啡混合味道很香醇",
        targetPinyin = "Bǎ niúnǎi hé kāfēi hùnhé wèidào hěn xiāngchún",
        targetTranslation = "Mencampur susu dan kopi menghasilkan rasa yang sangat harum.",
        sentenceWithBlank = "____ 牛奶 和 咖啡 混合 味道 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("把:Bǎ", "香醇:xiāngchún", "很:hěn", "咖啡:kāfēi"),
        correctAnswer = "把,香醇",
        audioToSpeak = "把牛奶和咖啡混合味道很香醇。"
    ),
    Exercise(
        id = "u242_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "副",
        targetPinyin = "fù",
        targetTranslation = "wakil",
        correctAnswer = "wakil",
        audioToSpeak = "副",
        pictureOptions = listOf(
            PictureOption("u242_s6_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u242_s6_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u242_s6_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u242_s6_p1_p1_1", "wakil", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u242_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "混合",
        targetPinyin = "hùnhé",
        targetTranslation = "mencampur / gabungan",
        correctAnswer = "mencampur / gabungan",
        audioToSpeak = "混合",
        pictureOptions = listOf(
            PictureOption("u242_s6_p1_p2_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u242_s6_p1_p2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u242_s6_p1_p2_3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u242_s6_p1_p2_1", "mencampur / gabungan", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u242_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈判",
        targetPinyin = "tánpàn",
        targetTranslation = "bernegosiasi",
        correctAnswer = "bernegosiasi",
        audioToSpeak = "谈判",
        pictureOptions = listOf(
            PictureOption("u242_s6_p1_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u242_s6_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u242_s6_p1_q3_pc1_opt2", "bernegosiasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s6_p1_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u242_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈论",
        targetPinyin = "tánlùn",
        targetTranslation = "membicarakan / berdiskusi",
        correctAnswer = "membicarakan / berdiskusi",
        audioToSpeak = "谈论",
        pictureOptions = listOf(
            PictureOption("u242_s6_p1_q3_pc2_opt1", "membicarakan / berdiskusi", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s6_p1_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u242_s6_p1_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u242_s6_p1_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u242_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u242_s6_p1_q3_1", "副", "fù", "wakil"),
            MatchPairItem("u242_s6_p1_q3_2", "混合", "hùnhé", "mencampur / gabungan"),
            MatchPairItem("u242_s6_p1_q3_3", "谈判", "tánpàn", "bernegosiasi"),
            MatchPairItem("u242_s6_p1_q3_4", "谈论", "tánlùn", "membicarakan / berdiskusi")
        )
    ),
    Exercise(
        id = "u242_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "wakil",
        sentenceWithBlank = "副 (________)",
        targetHanzi = "副",
        targetPinyin = "fù",
        correctAnswer = "fu",
        keyboardKeys = listOf("f", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "副"
    ),
    Exercise(
        id = "u242_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencampur / gabungan",
        sentenceWithBlank = "混合 (________)",
        targetHanzi = "混合",
        targetPinyin = "hùnhé",
        correctAnswer = "hunhe",
        keyboardKeys = listOf("h", "u", "n", "e", "a", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "混合"
    ),
    Exercise(
        id = "u242_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 的 会议 由 副 经理 主持",
        targetPinyin = "Míngtiān de huìyì yóu fù jīnglǐ zhǔchí",
        targetTranslation = "Rapat besok akan dipimpin oleh wakil manajer.",
        options = listOf(
            "Rapat besok akan dipimpin oleh wakil manajer.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rapat besok akan dipimpin oleh wakil manajer.",
        audioToSpeak = "明天的会议由副经理主持。"
    ),
    Exercise(
        id = "u242_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "把 牛奶 和 咖啡 混合 味道 很 香醇",
        targetPinyin = "Bǎ niúnǎi hé kāfēi hùnhé wèidào hěn xiāngchún",
        targetTranslation = "Mencampur susu dan kopi menghasilkan rasa yang sangat harum.",
        options = listOf(
            "Mencampur susu dan kopi menghasilkan rasa yang sangat harum.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mencampur susu dan kopi menghasilkan rasa yang sangat harum.",
        audioToSpeak = "把牛奶和咖啡混合味道很香醇。"
    ),
    Exercise(
        id = "u242_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "明天 的 会议 由 副 经理 主持",
        targetPinyin = "Míngtiān de huìyì yóu fù jīnglǐ zhǔchí",
        targetTranslation = "Rapat besok akan dipimpin oleh wakil manajer.",
        sentenceWithBlank = "Rapat besok akan dipimpin oleh ________ manajer.",
        options = listOf("bernegosiasi", "membicarakan", "wawancara", "wakil"),
        correctAnswer = "wakil",
        audioToSpeak = "明天的会议由副经理主持。"
    ),
    Exercise(
        id = "u242_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rapat besok akan dipimpin oleh wakil manajer.",
        targetHanzi = "明天 的 会议 由 副 经理 主持",
        targetPinyin = "Míngtiān de huìyì yóu fù jīnglǐ zhǔchí",
        wordChips = listOf("主持:zhǔchí", "明天:Míngtiān", "经理:jīnglǐ", "副:fù", "会议:huìyì", "由:yóu", "的:de"),
        correctAnswer = "明天,的,会议,由,副,经理,主持",
        illustrationRes = 0,
        audioToSpeak = "明天的会议由副经理主持。"
    ),
    Exercise(
        id = "u242_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mencampur susu dan kopi menghasilkan rasa yang sangat harum.",
        targetHanzi = "把 牛奶 和 咖啡 混合 味道 很 香醇",
        targetPinyin = "Bǎ niúnǎi hé kāfēi hùnhé wèidào hěn xiāngchún",
        wordChips = listOf("很:hěn", "咖啡:kāfēi", "味道:wèidào", "混合:hùnhé", "把:Bǎ", "和:hé", "香醇:xiāngchún", "牛奶:niúnǎi"),
        correctAnswer = "把,牛奶,和,咖啡,混合,味道,很,香醇",
        audioToSpeak = "把牛奶和咖啡混合味道很香醇。"
    )
)

val bab242Stage6Part2Exercises = listOf(
    Exercise(
        id = "u242_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "混合",
        targetPinyin = "hùnhé",
        targetTranslation = "mencampur / gabungan",
        correctAnswer = "mencampur / gabungan",
        audioToSpeak = "混合",
        pictureOptions = listOf(
            PictureOption("u242_s6_p2_p1_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u242_s6_p2_p1_1", "mencampur / gabungan", "", R.drawable.art_edu_study, true),
            PictureOption("u242_s6_p2_p1_4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u242_s6_p2_p1_3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u242_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夏令营",
        targetPinyin = "xiàlìngyíng",
        targetTranslation = "perkemahan musim panas",
        correctAnswer = "perkemahan musim panas",
        audioToSpeak = "夏令营",
        pictureOptions = listOf(
            PictureOption("u242_s6_p2_p2_1", "perkemahan musim panas", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u242_s6_p2_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u242_s6_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u242_s6_p2_p2_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u242_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈判",
        targetPinyin = "tánpàn",
        targetTranslation = "bernegosiasi",
        correctAnswer = "bernegosiasi",
        audioToSpeak = "谈判",
        pictureOptions = listOf(
            PictureOption("u242_s6_p2_q3_pc1_opt3", "bernegosiasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u242_s6_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u242_s6_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u242_s6_p2_q3_pc1_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u242_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "谈论",
        targetPinyin = "tánlùn",
        targetTranslation = "membicarakan / berdiskusi",
        correctAnswer = "membicarakan / berdiskusi",
        audioToSpeak = "谈论",
        pictureOptions = listOf(
            PictureOption("u242_s6_p2_q3_pc2_opt3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u242_s6_p2_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u242_s6_p2_q3_pc2_opt2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u242_s6_p2_q3_pc2_opt1", "membicarakan / berdiskusi", "", R.drawable.art_social_discussion, true)
        )
    ),
    Exercise(
        id = "u242_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u242_s6_p2_q3_1", "混合", "hùnhé", "mencampur / gabungan"),
            MatchPairItem("u242_s6_p2_q3_2", "夏令营", "xiàlìngyíng", "perkemahan musim panas"),
            MatchPairItem("u242_s6_p2_q3_3", "谈判", "tánpàn", "bernegosiasi"),
            MatchPairItem("u242_s6_p2_q3_4", "谈论", "tánlùn", "membicarakan / berdiskusi")
        )
    ),
    Exercise(
        id = "u242_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencampur / gabungan",
        sentenceWithBlank = "混合 (________)",
        targetHanzi = "混合",
        targetPinyin = "hùnhé",
        correctAnswer = "hunhe",
        keyboardKeys = listOf("h", "u", "n", "e", "a", "i", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "混合"
    ),
    Exercise(
        id = "u242_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perkemahan musim panas",
        sentenceWithBlank = "夏令营 (________)",
        targetHanzi = "夏令营",
        targetPinyin = "xiàlìngyíng",
        correctAnswer = "xialingying",
        keyboardKeys = listOf("x", "i", "a", "l", "n", "g", "y", "e", "o", "u", "b", "d"),
        audioToSpeak = "夏令营"
    ),
    Exercise(
        id = "u242_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "暑假 儿子 报名 参加 了 科技 夏令营",
        targetPinyin = "Shǔjià érzi bàomíng cānjiā le kējì xiàlìngyíng",
        targetTranslation = "Liburan musim panas anak laki-laki mendaftar perkemahan sains.",
        options = listOf(
            "Liburan musim panas anak laki-laki mendaftar perkemahan sains.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Liburan musim panas anak laki-laki mendaftar perkemahan sains.",
        audioToSpeak = "暑假儿子报名参加了科技夏令营。"
    ),
    Exercise(
        id = "u242_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 刚 被 提拔 为 公司 副 总裁",
        targetPinyin = "Tā gāng bèi tíbá wéi gōngsī fù zǒngcái",
        targetTranslation = "Dia baru saja dipromosikan menjadi wakil presiden perusahaan.",
        options = listOf(
            "Dia baru saja dipromosikan menjadi wakil presiden perusahaan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia baru saja dipromosikan menjadi wakil presiden perusahaan.",
        audioToSpeak = "他刚被提拔为公司副总裁。"
    ),
    Exercise(
        id = "u242_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "暑假 儿子 报名 参加 了 科技 夏令营",
        targetPinyin = "Shǔjià érzi bàomíng cānjiā le kējì xiàlìngyíng",
        targetTranslation = "Liburan musim panas anak laki-laki mendaftar perkemahan sains.",
        sentenceWithBlank = "Arti dari 「混合」 adalah ________.",
        options = listOf("mencampur", "bernegosiasi", "wawancara", "membicarakan"),
        correctAnswer = "mencampur",
        audioToSpeak = "暑假儿子报名参加了科技夏令营。"
    ),
    Exercise(
        id = "u242_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Liburan musim panas anak laki-laki mendaftar perkemahan sains.",
        targetHanzi = "暑假 儿子 报名 参加 了 科技 夏令营",
        targetPinyin = "Shǔjià érzi bàomíng cānjiā le kējì xiàlìngyíng",
        wordChips = listOf("夏令营:xiàlìngyíng", "报名:bàomíng", "参加:cānjiā", "科技:kējì", "暑假:Shǔjià", "了:le", "儿子:érzi"),
        correctAnswer = "暑假,儿子,报名,参加,了,科技,夏令营",
        illustrationRes = 0,
        audioToSpeak = "暑假儿子报名参加了科技夏令营。"
    ),
    Exercise(
        id = "u242_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia baru saja dipromosikan menjadi wakil presiden perusahaan.",
        targetHanzi = "他 刚 被 提拔 为 公司 副 总裁",
        targetPinyin = "Tā gāng bèi tíbá wéi gōngsī fù zǒngcái",
        wordChips = listOf("提拔:tíbá", "刚:gāng", "总裁:zǒngcái", "被:bèi", "公司:gōngsī", "为:wéi", "副:fù", "他:Tā"),
        correctAnswer = "他,刚,被,提拔,为,公司,副,总裁",
        audioToSpeak = "他刚被提拔为公司副总裁。"
    )
)
