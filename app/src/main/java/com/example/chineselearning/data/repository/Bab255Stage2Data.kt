package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 255 - Stage 2: Koran & Majalah, Menyiarkan & Menerbitkan
 * Kosakata: 报刊 (bàokān), 播 (bō), 发行 (fāxíng)
 */

val bab255Stage2Part1Exercises = listOf(
    Exercise(
        id = "u255_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爷爷每天早上都去图书馆翻阅报刊",
        targetPinyin = "Yéye měitiān zǎoshang dōu qù túshūguǎn fānyuè bàokān",
        targetTranslation = "Kakek setiap pagi pergi ke perpustakaan membaca koran dan majalah.",
        dialogueSpeakerText = "咖啡馆里正在轻声播着爵士音乐",
        dialogueSpeakerPinyin = "Kāfēiguǎn lǐ zhèngzài qīngshēng bō zhe juéshì yīnyuè",
        dialogueBlankIsFirst = true,
        wordChips = listOf("都:dōu", "去:qù", "每天:měitiān", "早上:zǎoshang", "爷爷:Yéye", "图书馆:túshūguǎn", "翻阅:fānyuè", "报刊:bàokān"),
        correctAnswer = "爷爷,每天,早上,都,去,图书馆,翻阅,报刊",
        audioToSpeak = "爷爷每天早上都去图书馆翻阅报刊。"
    ),
    Exercise(
        id = "u255_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "咖啡馆里正在轻声播着爵士音乐",
        targetPinyin = "Kāfēiguǎn lǐ zhèngzài qīngshēng bō zhe juéshì yīnyuè",
        targetTranslation = "Di dalam kafe sedang diputar pelan musik jazz.",
        dialogueSpeakerText = "爷爷每天早上都去图书馆翻阅报刊",
        dialogueSpeakerPinyin = "Yéye měitiān zǎoshang dōu qù túshūguǎn fānyuè bàokān",
        dialogueBlankIsFirst = false,
        wordChips = listOf("咖啡馆:Kāfēiguǎn", "正在:zhèngzài", "播:bō", "里:lǐ", "音乐:yīnyuè", "轻声:qīngshēng", "爵士:juéshì", "着:zhe"),
        correctAnswer = "咖啡馆,里,正在,轻声,播,着,爵士,音乐",
        audioToSpeak = "咖啡馆里正在轻声播着爵士音乐。"
    ),
    Exercise(
        id = "u255_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爷爷每天早上都去图书馆翻阅报刊",
        targetPinyin = "Yéye měitiān zǎoshang dōu qù túshūguǎn fānyuè bàokān",
        targetTranslation = "Kakek setiap pagi pergi ke perpustakaan membaca koran dan majalah.",
        sentenceWithBlank = "____ 每天 早上 都 去 图书馆 翻阅 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爷爷:Yéye", "报刊:bàokān", "都:dōu", "去:qù"),
        correctAnswer = "爷爷,报刊",
        audioToSpeak = "爷爷每天早上都去图书馆翻阅报刊。"
    ),
    Exercise(
        id = "u255_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "咖啡馆里正在轻声播着爵士音乐",
        targetPinyin = "Kāfēiguǎn lǐ zhèngzài qīngshēng bō zhe juéshì yīnyuè",
        targetTranslation = "Di dalam kafe sedang diputar pelan musik jazz.",
        sentenceWithBlank = "____ 里 正在 轻声 播 着 爵士 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("咖啡馆:Kāfēiguǎn", "音乐:yīnyuè", "正在:zhèngzài", "播:bō"),
        correctAnswer = "咖啡馆,音乐",
        audioToSpeak = "咖啡馆里正在轻声播着爵士音乐。"
    ),
    Exercise(
        id = "u255_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报刊",
        targetPinyin = "bàokān",
        targetTranslation = "koran dan majalah",
        correctAnswer = "koran dan majalah",
        audioToSpeak = "报刊",
        pictureOptions = listOf(
            PictureOption("u255_s2_p1_p1_4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u255_s2_p1_p1_3", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u255_s2_p1_p1_1", "koran dan majalah", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u255_s2_p1_p1_2", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u255_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "播",
        targetPinyin = "bō",
        targetTranslation = "menyiarkan / memutar",
        correctAnswer = "menyiarkan / memutar",
        audioToSpeak = "播",
        pictureOptions = listOf(
            PictureOption("u255_s2_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u255_s2_p1_p2_1", "menyiarkan / memutar", "", R.drawable.art_two_friends, true),
            PictureOption("u255_s2_p1_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u255_s2_p1_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u255_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新媒体",
        targetPinyin = "xīnméitǐ",
        targetTranslation = "media baru / digital",
        correctAnswer = "media baru / digital",
        audioToSpeak = "新媒体",
        pictureOptions = listOf(
            PictureOption("u255_s2_p1_q3_pc1_opt1", "media baru / digital", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s2_p1_q3_pc1_opt3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u255_s2_p1_q3_pc1_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u255_s2_p1_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u255_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多媒体",
        targetPinyin = "duōméitǐ",
        targetTranslation = "multimedia",
        correctAnswer = "multimedia",
        audioToSpeak = "多媒体",
        pictureOptions = listOf(
            PictureOption("u255_s2_p1_q3_pc2_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u255_s2_p1_q3_pc2_opt1", "multimedia", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s2_p1_q3_pc2_opt4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u255_s2_p1_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u255_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u255_s2_p1_q3_1", "报刊", "bàokān", "koran dan majalah"),
            MatchPairItem("u255_s2_p1_q3_2", "播", "bō", "menyiarkan / memutar"),
            MatchPairItem("u255_s2_p1_q3_3", "新媒体", "xīnméitǐ", "media baru / digital"),
            MatchPairItem("u255_s2_p1_q3_4", "多媒体", "duōméitǐ", "multimedia")
        )
    ),
    Exercise(
        id = "u255_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "koran dan majalah",
        sentenceWithBlank = "报刊 (________)",
        targetHanzi = "报刊",
        targetPinyin = "bàokān",
        correctAnswer = "baokan",
        keyboardKeys = listOf("b", "a", "o", "k", "n", "e", "i", "u", "d", "g", "h", "j"),
        audioToSpeak = "报刊"
    ),
    Exercise(
        id = "u255_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyiarkan / memutar",
        sentenceWithBlank = "播 (________)",
        targetHanzi = "播",
        targetPinyin = "bō",
        correctAnswer = "bo",
        keyboardKeys = listOf("b", "o", "a", "e", "i", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "播"
    ),
    Exercise(
        id = "u255_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 每天 早上 都 去 图书馆 翻阅 报刊",
        targetPinyin = "Yéye měitiān zǎoshang dōu qù túshūguǎn fānyuè bàokān",
        targetTranslation = "Kakek setiap pagi pergi ke perpustakaan membaca koran dan majalah.",
        options = listOf(
            "Kakek setiap pagi pergi ke perpustakaan membaca koran dan majalah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kakek setiap pagi pergi ke perpustakaan membaca koran dan majalah.",
        audioToSpeak = "爷爷每天早上都去图书馆翻阅报刊。"
    ),
    Exercise(
        id = "u255_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "咖啡馆 里 正在 轻声 播 着 爵士 音乐",
        targetPinyin = "Kāfēiguǎn lǐ zhèngzài qīngshēng bō zhe juéshì yīnyuè",
        targetTranslation = "Di dalam kafe sedang diputar pelan musik jazz.",
        options = listOf(
            "Di dalam kafe sedang diputar pelan musik jazz.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dalam kafe sedang diputar pelan musik jazz.",
        audioToSpeak = "咖啡馆里正在轻声播着爵士音乐。"
    ),
    Exercise(
        id = "u255_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "爷爷 每天 早上 都 去 图书馆 翻阅 报刊",
        targetPinyin = "Yéye měitiān zǎoshang dōu qù túshūguǎn fānyuè bàokān",
        targetTranslation = "Kakek setiap pagi pergi ke perpustakaan membaca koran dan majalah.",
        sentenceWithBlank = "Kakek setiap pagi pergi ke perpustakaan membaca ________.",
        options = listOf("penyiar", "koran dan majalah", "multimedia", "media baru"),
        correctAnswer = "koran dan majalah",
        audioToSpeak = "爷爷每天早上都去图书馆翻阅报刊。"
    ),
    Exercise(
        id = "u255_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakek setiap pagi pergi ke perpustakaan membaca koran dan majalah.",
        targetHanzi = "爷爷 每天 早上 都 去 图书馆 翻阅 报刊",
        targetPinyin = "Yéye měitiān zǎoshang dōu qù túshūguǎn fānyuè bàokān",
        wordChips = listOf("都:dōu", "去:qù", "每天:měitiān", "早上:zǎoshang", "爷爷:Yéye", "图书馆:túshūguǎn", "翻阅:fānyuè", "报刊:bàokān"),
        correctAnswer = "爷爷,每天,早上,都,去,图书馆,翻阅,报刊",
        illustrationRes = 0,
        audioToSpeak = "爷爷每天早上都去图书馆翻阅报刊。"
    ),
    Exercise(
        id = "u255_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di dalam kafe sedang diputar pelan musik jazz.",
        targetHanzi = "咖啡馆 里 正在 轻声 播 着 爵士 音乐",
        targetPinyin = "Kāfēiguǎn lǐ zhèngzài qīngshēng bō zhe juéshì yīnyuè",
        wordChips = listOf("咖啡馆:Kāfēiguǎn", "正在:zhèngzài", "播:bō", "里:lǐ", "音乐:yīnyuè", "轻声:qīngshēng", "爵士:juéshì", "着:zhe"),
        correctAnswer = "咖啡馆,里,正在,轻声,播,着,爵士,音乐",
        audioToSpeak = "咖啡馆里正在轻声播着爵士音乐。"
    )
)

val bab255Stage2Part2Exercises = listOf(
    Exercise(
        id = "u255_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "播",
        targetPinyin = "bō",
        targetTranslation = "menyiarkan / memutar",
        correctAnswer = "menyiarkan / memutar",
        audioToSpeak = "播",
        pictureOptions = listOf(
            PictureOption("u255_s2_p2_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u255_s2_p2_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u255_s2_p2_p1_1", "menyiarkan / memutar", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u255_s2_p2_p1_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u255_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发行",
        targetPinyin = "fāxíng",
        targetTranslation = "menerbitkan / merilis",
        correctAnswer = "menerbitkan / merilis",
        audioToSpeak = "发行",
        pictureOptions = listOf(
            PictureOption("u255_s2_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u255_s2_p2_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u255_s2_p2_p2_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u255_s2_p2_p2_1", "menerbitkan / merilis", "", R.drawable.art_eval_check_correct, true)
        )
    ),
    Exercise(
        id = "u255_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新媒体",
        targetPinyin = "xīnméitǐ",
        targetTranslation = "media baru / digital",
        correctAnswer = "media baru / digital",
        audioToSpeak = "新媒体",
        pictureOptions = listOf(
            PictureOption("u255_s2_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u255_s2_p2_q3_pc1_opt4", "media baru / digital", "", R.drawable.art_digi_camera, true),
            PictureOption("u255_s2_p2_q3_pc1_opt2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u255_s2_p2_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u255_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "多媒体",
        targetPinyin = "duōméitǐ",
        targetTranslation = "multimedia",
        correctAnswer = "multimedia",
        audioToSpeak = "多媒体",
        pictureOptions = listOf(
            PictureOption("u255_s2_p2_q3_pc2_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u255_s2_p2_q3_pc2_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u255_s2_p2_q3_pc2_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u255_s2_p2_q3_pc2_opt3", "multimedia", "", R.drawable.art_digi_camera, true)
        )
    ),
    Exercise(
        id = "u255_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u255_s2_p2_q3_1", "播", "bō", "menyiarkan / memutar"),
            MatchPairItem("u255_s2_p2_q3_2", "发行", "fāxíng", "menerbitkan / merilis"),
            MatchPairItem("u255_s2_p2_q3_3", "新媒体", "xīnméitǐ", "media baru / digital"),
            MatchPairItem("u255_s2_p2_q3_4", "多媒体", "duōméitǐ", "multimedia")
        )
    ),
    Exercise(
        id = "u255_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyiarkan / memutar",
        sentenceWithBlank = "播 (________)",
        targetHanzi = "播",
        targetPinyin = "bō",
        correctAnswer = "bo",
        keyboardKeys = listOf("b", "o", "a", "e", "i", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "播"
    ),
    Exercise(
        id = "u255_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menerbitkan / merilis",
        sentenceWithBlank = "发行 (________)",
        targetHanzi = "发行",
        targetPinyin = "fāxíng",
        correctAnswer = "faxing",
        keyboardKeys = listOf("f", "a", "x", "i", "n", "g", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "发行"
    ),
    Exercise(
        id = "u255_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 最 喜欢的 歌手 下个月 发行 新 专辑",
        targetPinyin = "Wǒ zuì xǐhuande gēshǒu xiàgèyuè fāxíng xīn zhuānjí",
        targetTranslation = "Penyanyi favorit saya akan merilis album baru bulan depan.",
        options = listOf(
            "Penyanyi favorit saya akan merilis album baru bulan depan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Penyanyi favorit saya akan merilis album baru bulan depan.",
        audioToSpeak = "我最喜欢的歌手下个月发行新专辑。"
    ),
    Exercise(
        id = "u255_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "晚上 八点 电视台 将 播 出 这部 纪录片",
        targetPinyin = "Wǎnshang bādiǎn diànshìtái jiāng bō chū zhèbù jìlùpiàn",
        targetTranslation = "Pukul delapan malam stasiun TV akan menyiarkan dokumenter ini.",
        options = listOf(
            "Pukul delapan malam stasiun TV akan menyiarkan dokumenter ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pukul delapan malam stasiun TV akan menyiarkan dokumenter ini.",
        audioToSpeak = "晚上八点电视台将播出这部纪录片。"
    ),
    Exercise(
        id = "u255_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 最 喜欢的 歌手 下个月 发行 新 专辑",
        targetPinyin = "Wǒ zuì xǐhuande gēshǒu xiàgèyuè fāxíng xīn zhuānjí",
        targetTranslation = "Penyanyi favorit saya akan merilis album baru bulan depan.",
        sentenceWithBlank = "Arti dari 「播」 adalah ________.",
        options = listOf("multimedia", "menyiarkan", "penyiar", "media baru"),
        correctAnswer = "menyiarkan",
        audioToSpeak = "我最喜欢的歌手下个月发行新专辑。"
    ),
    Exercise(
        id = "u255_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penyanyi favorit saya akan merilis album baru bulan depan.",
        targetHanzi = "我 最 喜欢的 歌手 下个月 发行 新 专辑",
        targetPinyin = "Wǒ zuì xǐhuande gēshǒu xiàgèyuè fāxíng xīn zhuānjí",
        wordChips = listOf("下个月:xiàgèyuè", "喜欢的:xǐhuande", "我:Wǒ", "发行:fāxíng", "歌手:gēshǒu", "最:zuì", "专辑:zhuānjí", "新:xīn"),
        correctAnswer = "我,最,喜欢的,歌手,下个月,发行,新,专辑",
        illustrationRes = 0,
        audioToSpeak = "我最喜欢的歌手下个月发行新专辑。"
    ),
    Exercise(
        id = "u255_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pukul delapan malam stasiun TV akan menyiarkan dokumenter ini.",
        targetHanzi = "晚上 八点 电视台 将 播 出 这部 纪录片",
        targetPinyin = "Wǎnshang bādiǎn diànshìtái jiāng bō chū zhèbù jìlùpiàn",
        wordChips = listOf("出:chū", "播:bō", "纪录片:jìlùpiàn", "晚上:Wǎnshang", "八点:bādiǎn", "将:jiāng", "电视台:diànshìtái", "这部:zhèbù"),
        correctAnswer = "晚上,八点,电视台,将,播,出,这部,纪录片",
        audioToSpeak = "晚上八点电视台将播出这部纪录片。"
    )
)
