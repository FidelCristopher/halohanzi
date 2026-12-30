package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 275 - Stage 5: Atasan, Yang & Maka/Sedangkan
 * Kosakata: 上级 (shàngjí), 所 (suǒ), 则 (zé)
 */

val bab275Stage5Part1Exercises = listOf(
    Exercise(
        id = "u275_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个创新提案很快获得了上级的批准",
        targetPinyin = "Zhège chuàngxīn tí'àn hěnkuài huòdéle shàngjí de pīzhǔn",
        targetTranslation = "Proposal inovasi ini segera mendapat persetujuan dari atasan.",
        dialogueSpeakerText = "谢谢你为我所做的一切贴心安排",
        dialogueSpeakerPinyin = "Xièxie nǐwèi wǒsuǒ zuò de yíqiè tiēxīn ānpái",
        dialogueBlankIsFirst = true,
        wordChips = listOf("上级:shàngjí", "很快:hěnkuài", "获得了:huòdéle", "批准:pīzhǔn", "这个:Zhège", "创新:chuàngxīn", "的:de", "提案:tí'àn"),
        correctAnswer = "这个,创新,提案,很快,获得了,上级,的,批准",
        audioToSpeak = "这个创新提案很快获得了上级的批准。"
    ),
    Exercise(
        id = "u275_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "谢谢你为我所做的一切贴心安排",
        targetPinyin = "Xièxie nǐwèi wǒsuǒ zuò de yíqiè tiēxīn ānpái",
        targetTranslation = "Terima kasih atas segala pengaturan penuh perhatian yang kamu lakukan.",
        dialogueSpeakerText = "这个创新提案很快获得了上级的批准",
        dialogueSpeakerPinyin = "Zhège chuàngxīn tí'àn hěnkuài huòdéle shàngjí de pīzhǔn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我所:wǒsuǒ", "一切:yíqiè", "的:de", "谢谢:Xièxie", "做:zuò", "贴心:tiēxīn", "安排:ānpái", "你为:nǐwèi"),
        correctAnswer = "谢谢,你为,我所,做,的,一切,贴心,安排",
        audioToSpeak = "谢谢你为我所做的一切贴心安排。"
    ),
    Exercise(
        id = "u275_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个创新提案很快获得了上级的批准",
        targetPinyin = "Zhège chuàngxīn tí'àn hěnkuài huòdéle shàngjí de pīzhǔn",
        targetTranslation = "Proposal inovasi ini segera mendapat persetujuan dari atasan.",
        sentenceWithBlank = "____ 创新 提案 很快 获得了 上级 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "批准:pīzhǔn", "上级:shàngjí", "很快:hěnkuài"),
        correctAnswer = "这个,批准",
        audioToSpeak = "这个创新提案很快获得了上级的批准。"
    ),
    Exercise(
        id = "u275_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "谢谢你为我所做的一切贴心安排",
        targetPinyin = "Xièxie nǐwèi wǒsuǒ zuò de yíqiè tiēxīn ānpái",
        targetTranslation = "Terima kasih atas segala pengaturan penuh perhatian yang kamu lakukan.",
        sentenceWithBlank = "____ 你为 我所 做 的 一切 贴心 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("谢谢:Xièxie", "安排:ānpái", "我所:wǒsuǒ", "一切:yíqiè"),
        correctAnswer = "谢谢,安排",
        audioToSpeak = "谢谢你为我所做的一切贴心安排。"
    ),
    Exercise(
        id = "u275_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上级",
        targetPinyin = "shàngjí",
        targetTranslation = "atasan / tingkat atas",
        correctAnswer = "atasan / tingkat atas",
        audioToSpeak = "上级",
        pictureOptions = listOf(
            PictureOption("u275_s5_p1_p1_1", "atasan / tingkat atas", "", R.drawable.art_work_gentleman, true),
            PictureOption("u275_s5_p1_p1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u275_s5_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u275_s5_p1_p1_3", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u275_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "所",
        targetPinyin = "suǒ",
        targetTranslation = "yang (partikel kata kerja)",
        correctAnswer = "yang (partikel kata kerja)",
        audioToSpeak = "所",
        pictureOptions = listOf(
            PictureOption("u275_s5_p1_p2_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u275_s5_p1_p2_1", "yang (partikel kata kerja)", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u275_s5_p1_p2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u275_s5_p1_p2_3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u275_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精通",
        targetPinyin = "jīngtōng",
        targetTranslation = "menguasai dengan mahir",
        correctAnswer = "menguasai dengan mahir",
        audioToSpeak = "精通",
        pictureOptions = listOf(
            PictureOption("u275_s5_p1_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u275_s5_p1_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u275_s5_p1_q3_pc1_opt1", "menguasai dengan mahir", "", R.drawable.art_edu_study, true),
            PictureOption("u275_s5_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u275_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一贯",
        targetPinyin = "yíguàn",
        targetTranslation = "konsisten / selalu",
        correctAnswer = "konsisten / selalu",
        audioToSpeak = "一贯",
        pictureOptions = listOf(
            PictureOption("u275_s5_p1_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u275_s5_p1_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u275_s5_p1_q3_pc2_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u275_s5_p1_q3_pc2_opt1", "konsisten / selalu", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u275_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u275_s5_p1_q3_1", "上级", "shàngjí", "atasan / tingkat atas"),
            MatchPairItem("u275_s5_p1_q3_2", "所", "suǒ", "yang (partikel kata kerja)"),
            MatchPairItem("u275_s5_p1_q3_3", "精通", "jīngtōng", "menguasai dengan mahir"),
            MatchPairItem("u275_s5_p1_q3_4", "一贯", "yíguàn", "konsisten / selalu")
        )
    ),
    Exercise(
        id = "u275_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "atasan / tingkat atas",
        sentenceWithBlank = "上级 (________)",
        targetHanzi = "上级",
        targetPinyin = "shàngjí",
        correctAnswer = "shangji",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "j", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "上级"
    ),
    Exercise(
        id = "u275_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang (partikel kata kerja)",
        sentenceWithBlank = "所 (________)",
        targetHanzi = "所",
        targetPinyin = "suǒ",
        correctAnswer = "suo",
        keyboardKeys = listOf("s", "u", "o", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "所"
    ),
    Exercise(
        id = "u275_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 创新 提案 很快 获得了 上级 的 批准",
        targetPinyin = "Zhège chuàngxīn tí'àn hěnkuài huòdéle shàngjí de pīzhǔn",
        targetTranslation = "Proposal inovasi ini segera mendapat persetujuan dari atasan.",
        options = listOf(
            "Proposal inovasi ini segera mendapat persetujuan dari atasan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Proposal inovasi ini segera mendapat persetujuan dari atasan.",
        audioToSpeak = "这个创新提案很快获得了上级的批准。"
    ),
    Exercise(
        id = "u275_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谢谢 你为 我所 做 的 一切 贴心 安排",
        targetPinyin = "Xièxie nǐwèi wǒsuǒ zuò de yíqiè tiēxīn ānpái",
        targetTranslation = "Terima kasih atas segala pengaturan penuh perhatian yang kamu lakukan.",
        options = listOf(
            "Terima kasih atas segala pengaturan penuh perhatian yang kamu lakukan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Terima kasih atas segala pengaturan penuh perhatian yang kamu lakukan.",
        audioToSpeak = "谢谢你为我所做的一切贴心安排。"
    ),
    Exercise(
        id = "u275_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这个 创新 提案 很快 获得了 上级 的 批准",
        targetPinyin = "Zhège chuàngxīn tí'àn hěnkuài huòdéle shàngjí de pīzhǔn",
        targetTranslation = "Proposal inovasi ini segera mendapat persetujuan dari atasan.",
        sentenceWithBlank = "Proposal inovasi ini segera mendapat persetujuan dari ________.",
        options = listOf("konsisten", "tingkatan", "menguasai dengan mahir", "atasan"),
        correctAnswer = "atasan",
        audioToSpeak = "这个创新提案很快获得了上级的批准。"
    ),
    Exercise(
        id = "u275_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Proposal inovasi ini segera mendapat persetujuan dari atasan.",
        targetHanzi = "这个 创新 提案 很快 获得了 上级 的 批准",
        targetPinyin = "Zhège chuàngxīn tí'àn hěnkuài huòdéle shàngjí de pīzhǔn",
        wordChips = listOf("上级:shàngjí", "很快:hěnkuài", "获得了:huòdéle", "批准:pīzhǔn", "这个:Zhège", "创新:chuàngxīn", "的:de", "提案:tí'àn"),
        correctAnswer = "这个,创新,提案,很快,获得了,上级,的,批准",
        illustrationRes = 0,
        audioToSpeak = "这个创新提案很快获得了上级的批准。"
    ),
    Exercise(
        id = "u275_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Terima kasih atas segala pengaturan penuh perhatian yang kamu lakukan.",
        targetHanzi = "谢谢 你为 我所 做 的 一切 贴心 安排",
        targetPinyin = "Xièxie nǐwèi wǒsuǒ zuò de yíqiè tiēxīn ānpái",
        wordChips = listOf("我所:wǒsuǒ", "一切:yíqiè", "的:de", "谢谢:Xièxie", "做:zuò", "贴心:tiēxīn", "安排:ānpái", "你为:nǐwèi"),
        correctAnswer = "谢谢,你为,我所,做,的,一切,贴心,安排",
        audioToSpeak = "谢谢你为我所做的一切贴心安排。"
    )
)

val bab275Stage5Part2Exercises = listOf(
    Exercise(
        id = "u275_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "所",
        targetPinyin = "suǒ",
        targetTranslation = "yang (partikel kata kerja)",
        correctAnswer = "yang (partikel kata kerja)",
        audioToSpeak = "所",
        pictureOptions = listOf(
            PictureOption("u275_s5_p2_p1_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u275_s5_p2_p1_1", "yang (partikel kata kerja)", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u275_s5_p2_p1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u275_s5_p2_p1_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u275_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "则",
        targetPinyin = "zé",
        targetTranslation = "sedangkan / maka",
        correctAnswer = "sedangkan / maka",
        audioToSpeak = "则",
        pictureOptions = listOf(
            PictureOption("u275_s5_p2_p2_1", "sedangkan / maka", "", R.drawable.art_edu_study, true),
            PictureOption("u275_s5_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u275_s5_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u275_s5_p2_p2_2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u275_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "精通",
        targetPinyin = "jīngtōng",
        targetTranslation = "menguasai dengan mahir",
        correctAnswer = "menguasai dengan mahir",
        audioToSpeak = "精通",
        pictureOptions = listOf(
            PictureOption("u275_s5_p2_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u275_s5_p2_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u275_s5_p2_q3_pc1_opt2", "menguasai dengan mahir", "", R.drawable.art_edu_study, true),
            PictureOption("u275_s5_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u275_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一贯",
        targetPinyin = "yíguàn",
        targetTranslation = "konsisten / selalu",
        correctAnswer = "konsisten / selalu",
        audioToSpeak = "一贯",
        pictureOptions = listOf(
            PictureOption("u275_s5_p2_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u275_s5_p2_q3_pc2_opt1", "konsisten / selalu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u275_s5_p2_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u275_s5_p2_q3_pc2_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u275_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u275_s5_p2_q3_1", "所", "suǒ", "yang (partikel kata kerja)"),
            MatchPairItem("u275_s5_p2_q3_2", "则", "zé", "sedangkan / maka"),
            MatchPairItem("u275_s5_p2_q3_3", "精通", "jīngtōng", "menguasai dengan mahir"),
            MatchPairItem("u275_s5_p2_q3_4", "一贯", "yíguàn", "konsisten / selalu")
        )
    ),
    Exercise(
        id = "u275_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "yang (partikel kata kerja)",
        sentenceWithBlank = "所 (________)",
        targetHanzi = "所",
        targetPinyin = "suǒ",
        correctAnswer = "suo",
        keyboardKeys = listOf("s", "u", "o", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "所"
    ),
    Exercise(
        id = "u275_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sedangkan / maka",
        sentenceWithBlank = "则 (________)",
        targetHanzi = "则",
        targetPinyin = "zé",
        correctAnswer = "ze",
        keyboardKeys = listOf("z", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "则"
    ),
    Exercise(
        id = "u275_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "哥哥 喜欢 运动 弟弟 则更 喜欢 安静 看书",
        targetPinyin = "Gēge xǐhuan yùndòng dìdi zégèng xǐhuan ānjìng kànshū",
        targetTranslation = "Kakak suka olahraga, sedangkan adik lebih suka membaca buku dengan tenang.",
        options = listOf(
            "Kakak suka olahraga, sedangkan adik lebih suka membaca buku dengan tenang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakak suka olahraga, sedangkan adik lebih suka membaca buku dengan tenang.",
        audioToSpeak = "哥哥喜欢运动弟弟则更喜欢安静看书。"
    ),
    Exercise(
        id = "u275_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 所 付出的 每一份 努力 都 会 开花结果",
        targetPinyin = "Nǐ suǒ fùchūde měiyífèn nǔlì dōu huì kāihuājiēguǒ",
        targetTranslation = "Setiap usaha yang kamu curahkan pasti akan membuahkan hasil.",
        options = listOf(
            "Setiap usaha yang kamu curahkan pasti akan membuahkan hasil.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap usaha yang kamu curahkan pasti akan membuahkan hasil.",
        audioToSpeak = "你所付出的每一份努力都会开花结果。"
    ),
    Exercise(
        id = "u275_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "哥哥 喜欢 运动 弟弟 则更 喜欢 安静 看书",
        targetPinyin = "Gēge xǐhuan yùndòng dìdi zégèng xǐhuan ānjìng kànshū",
        targetTranslation = "Kakak suka olahraga, sedangkan adik lebih suka membaca buku dengan tenang.",
        sentenceWithBlank = "Arti dari 「所」 adalah ________.",
        options = listOf("yang (partikel kata kerja)", "menguasai dengan mahir", "konsisten", "tingkatan"),
        correctAnswer = "yang (partikel kata kerja)",
        audioToSpeak = "哥哥喜欢运动弟弟则更喜欢安静看书。"
    ),
    Exercise(
        id = "u275_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak suka olahraga, sedangkan adik lebih suka membaca buku dengan tenang.",
        targetHanzi = "哥哥 喜欢 运动 弟弟 则更 喜欢 安静 看书",
        targetPinyin = "Gēge xǐhuan yùndòng dìdi zégèng xǐhuan ānjìng kànshū",
        wordChips = listOf("则更:zégèng", "哥哥:Gēge", "喜欢:xǐhuan", "喜欢:xǐhuan", "运动:yùndòng", "安静:ānjìng", "看书:kànshū", "弟弟:dìdi"),
        correctAnswer = "哥哥,喜欢,运动,弟弟,则更,喜欢,安静,看书",
        illustrationRes = 0,
        audioToSpeak = "哥哥喜欢运动弟弟则更喜欢安静看书。"
    ),
    Exercise(
        id = "u275_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setiap usaha yang kamu curahkan pasti akan membuahkan hasil.",
        targetHanzi = "你 所 付出的 每一份 努力 都 会 开花结果",
        targetPinyin = "Nǐ suǒ fùchūde měiyífèn nǔlì dōu huì kāihuājiēguǒ",
        wordChips = listOf("会:huì", "开花结果:kāihuājiēguǒ", "每一份:měiyífèn", "付出的:fùchūde", "你:Nǐ", "努力:nǔlì", "所:suǒ", "都:dōu"),
        correctAnswer = "你,所,付出的,每一份,努力,都,会,开花结果",
        audioToSpeak = "你所付出的每一份努力都会开花结果。"
    )
)
