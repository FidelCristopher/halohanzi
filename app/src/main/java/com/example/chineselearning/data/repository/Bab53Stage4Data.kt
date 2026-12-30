package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 53 - Stage 4: Jika/Bila, Tetapi & Namun
 * Kosakata: 的话 (dehuà), 可是 (kěshì), 可 (kě)
 */

val bab53Stage4Part1Exercises = listOf(
    Exercise(
        id = "u53_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末有空的话一起吃饭吧",
        targetPinyin = "Zhōumò yǒukòng dehuà yìqǐ chīfànba",
        targetTranslation = "Jika akhir pekan senggang, makan bareng yuk.",
        dialogueSpeakerText = "我想去可是今天太忙了",
        dialogueSpeakerPinyin = "Wǒxiǎngqù kěshì jīntiān tàimáng le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的话:dehuà", "吃饭吧:chīfànba", "有空:yǒukòng", "一起:yìqǐ", "周末:Zhōumò"),
        correctAnswer = "周末,有空,的话,一起,吃饭吧",
        audioToSpeak = "周末有空的话一起吃饭吧。"
    ),
    Exercise(
        id = "u53_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我想去可是今天太忙了",
        targetPinyin = "Wǒxiǎngqù kěshì jīntiān tàimáng le",
        targetTranslation = "Saya ingin pergi tetapi hari ini terlalu sibuk.",
        dialogueSpeakerText = "周末有空的话一起吃饭吧",
        dialogueSpeakerPinyin = "Zhōumò yǒukòng dehuà yìqǐ chīfànba",
        dialogueBlankIsFirst = false,
        wordChips = listOf("可是:kěshì", "太忙:tàimáng", "了:le", "我想去:Wǒxiǎngqù", "今天:jīntiān"),
        correctAnswer = "我想去,可是,今天,太忙,了",
        audioToSpeak = "我想去可是今天太忙了。"
    ),
    Exercise(
        id = "u53_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末有空的话一起吃饭吧",
        targetPinyin = "Zhōumò yǒukòng dehuà yìqǐ chīfànba",
        targetTranslation = "Jika akhir pekan senggang, makan bareng yuk.",
        sentenceWithBlank = "____ 有空 的话 一起 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "吃饭吧:chīfànba", "的话:dehuà", "有空:yǒukòng"),
        correctAnswer = "周末,吃饭吧",
        audioToSpeak = "周末有空的话一起吃饭吧。"
    ),
    Exercise(
        id = "u53_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我想去可是今天太忙了",
        targetPinyin = "Wǒxiǎngqù kěshì jīntiān tàimáng le",
        targetTranslation = "Saya ingin pergi tetapi hari ini terlalu sibuk.",
        sentenceWithBlank = "____ 可是 今天 太忙 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我想去:Wǒxiǎngqù", "了:le", "可是:kěshì", "太忙:tàimáng"),
        correctAnswer = "我想去,了",
        audioToSpeak = "我想去可是今天太忙了。"
    ),
    Exercise(
        id = "u53_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "的话",
        targetPinyin = "dehuà",
        targetTranslation = "jika / bila",
        correctAnswer = "jika / bila",
        audioToSpeak = "的话",
        pictureOptions = listOf(
            PictureOption("u53_s4_p1_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u53_s4_p1_p1_1", "jika / bila", "", R.drawable.art_body_mouth, true),
            PictureOption("u53_s4_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u53_s4_p1_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u53_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可是",
        targetPinyin = "kěshì",
        targetTranslation = "tetapi / namun",
        correctAnswer = "tetapi / namun",
        audioToSpeak = "可是",
        pictureOptions = listOf(
            PictureOption("u53_s4_p1_p2_1", "tetapi / namun", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u53_s4_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u53_s4_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u53_s4_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u53_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "越",
        targetPinyin = "yuè",
        targetTranslation = "makin bertambah",
        correctAnswer = "makin bertambah",
        audioToSpeak = "越",
        pictureOptions = listOf(
            PictureOption("u53_s4_p1_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u53_s4_p1_q3_pc1_opt3", "makin bertambah", "", R.drawable.art_pos_up, true),
            PictureOption("u53_s4_p1_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u53_s4_p1_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u53_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "而且",
        targetPinyin = "érqiě",
        targetTranslation = "bahkan / serta",
        correctAnswer = "bahkan / serta",
        audioToSpeak = "而且",
        pictureOptions = listOf(
            PictureOption("u53_s4_p1_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u53_s4_p1_q3_pc2_opt3", "bahkan / serta", "", R.drawable.art_tour_travel, true),
            PictureOption("u53_s4_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u53_s4_p1_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u53_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s4_p1_q3_1", "的话", "dehuà", "jika / bila"),
            MatchPairItem("u53_s4_p1_q3_2", "可是", "kěshì", "tetapi / namun"),
            MatchPairItem("u53_s4_p1_q3_3", "越", "yuè", "makin bertambah"),
            MatchPairItem("u53_s4_p1_q3_4", "而且", "érqiě", "bahkan / serta")
        )
    ),
    Exercise(
        id = "u53_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jika / bila",
        sentenceWithBlank = "的话 (________)",
        targetHanzi = "的话",
        targetPinyin = "dehuà",
        correctAnswer = "dehua",
        keyboardKeys = listOf("d", "e", "h", "u", "a", "i", "o", "b", "g", "j", "l", "m"),
        audioToSpeak = "的话"
    ),
    Exercise(
        id = "u53_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tetapi / namun",
        sentenceWithBlank = "可是 (________)",
        targetHanzi = "可是",
        targetPinyin = "kěshì",
        correctAnswer = "keshi",
        keyboardKeys = listOf("k", "e", "s", "h", "i", "a", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "可是"
    ),
    Exercise(
        id = "u53_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 有空 的话 一起 吃饭吧",
        targetPinyin = "Zhōumò yǒukòng dehuà yìqǐ chīfànba",
        targetTranslation = "Jika akhir pekan senggang, makan bareng yuk.",
        options = listOf(
            "Jika akhir pekan senggang, makan bareng yuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jika akhir pekan senggang, makan bareng yuk.",
        audioToSpeak = "周末有空的话一起吃饭吧。"
    ),
    Exercise(
        id = "u53_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我想去 可是 今天 太忙 了",
        targetPinyin = "Wǒxiǎngqù kěshì jīntiān tàimáng le",
        targetTranslation = "Saya ingin pergi tetapi hari ini terlalu sibuk.",
        options = listOf(
            "Saya ingin pergi tetapi hari ini terlalu sibuk.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya ingin pergi tetapi hari ini terlalu sibuk.",
        audioToSpeak = "我想去可是今天太忙了。"
    ),
    Exercise(
        id = "u53_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 有空 的话 一起 吃饭吧",
        targetPinyin = "Zhōumò yǒukòng dehuà yìqǐ chīfànba",
        targetTranslation = "Jika akhir pekan senggang, makan bareng yuk.",
        sentenceWithBlank = "________ akhir pekan senggang, makan bareng yuk.",
        options = listOf("tidak hanya", "makin bertambah", "bahkan", "jika"),
        correctAnswer = "jika",
        audioToSpeak = "周末有空的话一起吃饭吧。"
    ),
    Exercise(
        id = "u53_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika akhir pekan senggang, makan bareng yuk.",
        targetHanzi = "周末 有空 的话 一起 吃饭吧",
        targetPinyin = "Zhōumò yǒukòng dehuà yìqǐ chīfànba",
        wordChips = listOf("的话:dehuà", "吃饭吧:chīfànba", "有空:yǒukòng", "一起:yìqǐ", "周末:Zhōumò"),
        correctAnswer = "周末,有空,的话,一起,吃饭吧",
        illustrationRes = 0,
        audioToSpeak = "周末有空的话一起吃饭吧。"
    ),
    Exercise(
        id = "u53_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya ingin pergi tetapi hari ini terlalu sibuk.",
        targetHanzi = "我想去 可是 今天 太忙 了",
        targetPinyin = "Wǒxiǎngqù kěshì jīntiān tàimáng le",
        wordChips = listOf("可是:kěshì", "太忙:tàimáng", "了:le", "我想去:Wǒxiǎngqù", "今天:jīntiān"),
        correctAnswer = "我想去,可是,今天,太忙,了",
        audioToSpeak = "我想去可是今天太忙了。"
    )
)

val bab53Stage4Part2Exercises = listOf(
    Exercise(
        id = "u53_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可是",
        targetPinyin = "kěshì",
        targetTranslation = "tetapi / namun",
        correctAnswer = "tetapi / namun",
        audioToSpeak = "可是",
        pictureOptions = listOf(
            PictureOption("u53_s4_p2_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u53_s4_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u53_s4_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u53_s4_p2_p1_1", "tetapi / namun", "", R.drawable.art_eval_check_correct, true)
        )
    ),
    Exercise(
        id = "u53_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可",
        targetPinyin = "kě",
        targetTranslation = "namun / sungguh",
        correctAnswer = "namun / sungguh",
        audioToSpeak = "可",
        pictureOptions = listOf(
            PictureOption("u53_s4_p2_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u53_s4_p2_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u53_s4_p2_p2_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u53_s4_p2_p2_1", "namun / sungguh", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u53_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "越",
        targetPinyin = "yuè",
        targetTranslation = "makin bertambah",
        correctAnswer = "makin bertambah",
        audioToSpeak = "越",
        pictureOptions = listOf(
            PictureOption("u53_s4_p2_q3_pc1_opt1", "makin bertambah", "", R.drawable.art_pos_up, true),
            PictureOption("u53_s4_p2_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u53_s4_p2_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u53_s4_p2_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u53_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "而且",
        targetPinyin = "érqiě",
        targetTranslation = "bahkan / serta",
        correctAnswer = "bahkan / serta",
        audioToSpeak = "而且",
        pictureOptions = listOf(
            PictureOption("u53_s4_p2_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u53_s4_p2_q3_pc2_opt4", "bahkan / serta", "", R.drawable.art_tour_travel, true),
            PictureOption("u53_s4_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u53_s4_p2_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u53_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s4_p2_q3_1", "可是", "kěshì", "tetapi / namun"),
            MatchPairItem("u53_s4_p2_q3_2", "可", "kě", "namun / sungguh"),
            MatchPairItem("u53_s4_p2_q3_3", "越", "yuè", "makin bertambah"),
            MatchPairItem("u53_s4_p2_q3_4", "而且", "érqiě", "bahkan / serta")
        )
    ),
    Exercise(
        id = "u53_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tetapi / namun",
        sentenceWithBlank = "可是 (________)",
        targetHanzi = "可是",
        targetPinyin = "kěshì",
        correctAnswer = "keshi",
        keyboardKeys = listOf("k", "e", "s", "h", "i", "a", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "可是"
    ),
    Exercise(
        id = "u53_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "namun / sungguh",
        sentenceWithBlank = "可 (________)",
        targetHanzi = "可",
        targetPinyin = "kě",
        correctAnswer = "ke",
        keyboardKeys = listOf("k", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "可"
    ),
    Exercise(
        id = "u53_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你要是 不方便 过来的话 我们可以 改成线上 视频会议",
        targetPinyin = "Nǐyàoshi bùfāngbiàn guòláidehuà wǒmenkěyǐ gǎichéngxiànshàng shìpínhuìyì",
        targetTranslation = "Jika kamu kurang sempat datang, kita bisa ubah jadi rapat video daring.",
        options = listOf(
            "Jika kamu kurang sempat datang, kita bisa ubah jadi rapat video daring.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jika kamu kurang sempat datang, kita bisa ubah jadi rapat video daring.",
        audioToSpeak = "你要是不方便过来的话我们可以改成线上视频会议。"
    ),
    Exercise(
        id = "u53_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然这家 小店位置 偏僻可是 每天排队的 顾客 可不少",
        targetPinyin = "Suīránzhèjiā xiǎodiànwèizhi piānpìkěshì měitiānpáiduìde gùkè kěbùshǎo",
        targetTranslation = "Meskipun lokasi kedai kecil ini agak terpencil, pelanggan yang antre setiap hari sungguh banyak.",
        options = listOf(
            "Meskipun lokasi kedai kecil ini agak terpencil, pelanggan yang antre setiap hari sungguh banyak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Meskipun lokasi kedai kecil ini agak terpencil, pelanggan yang antre setiap hari sungguh banyak.",
        audioToSpeak = "虽然这家小店位置偏僻可是每天排队的顾客可不少。"
    ),
    Exercise(
        id = "u53_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你要是 不方便 过来的话 我们可以 改成线上 视频会议",
        targetPinyin = "Nǐyàoshi bùfāngbiàn guòláidehuà wǒmenkěyǐ gǎichéngxiànshàng shìpínhuìyì",
        targetTranslation = "Jika kamu kurang sempat datang, kita bisa ubah jadi rapat video daring.",
        sentenceWithBlank = "Arti dari 「可是」 adalah ________.",
        options = listOf("tetapi", "makin bertambah", "tidak hanya", "bahkan"),
        correctAnswer = "tetapi",
        audioToSpeak = "你要是不方便过来的话我们可以改成线上视频会议。"
    ),
    Exercise(
        id = "u53_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jika kamu kurang sempat datang, kita bisa ubah jadi rapat video daring.",
        targetHanzi = "你要是 不方便 过来的话 我们可以 改成线上 视频会议",
        targetPinyin = "Nǐyàoshi bùfāngbiàn guòláidehuà wǒmenkěyǐ gǎichéngxiànshàng shìpínhuìyì",
        wordChips = listOf("不方便:bùfāngbiàn", "我们可以:wǒmenkěyǐ", "过来的话:guòláidehuà", "改成线上:gǎichéngxiànshàng", "视频会议:shìpínhuìyì", "你要是:Nǐyàoshi"),
        correctAnswer = "你要是,不方便,过来的话,我们可以,改成线上,视频会议",
        illustrationRes = 0,
        audioToSpeak = "你要是不方便过来的话我们可以改成线上视频会议。"
    ),
    Exercise(
        id = "u53_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Meskipun lokasi kedai kecil ini agak terpencil, pelanggan yang antre setiap hari sungguh banyak.",
        targetHanzi = "虽然这家 小店位置 偏僻可是 每天排队的 顾客 可不少",
        targetPinyin = "Suīránzhèjiā xiǎodiànwèizhi piānpìkěshì měitiānpáiduìde gùkè kěbùshǎo",
        wordChips = listOf("每天排队的:měitiānpáiduìde", "可不少:kěbùshǎo", "小店位置:xiǎodiànwèizhi", "顾客:gùkè", "虽然这家:Suīránzhèjiā", "偏僻可是:piānpìkěshì"),
        correctAnswer = "虽然这家,小店位置,偏僻可是,每天排队的,顾客,可不少",
        audioToSpeak = "虽然这家小店位置偏僻可是每天排队的顾客可不少。"
    )
)
