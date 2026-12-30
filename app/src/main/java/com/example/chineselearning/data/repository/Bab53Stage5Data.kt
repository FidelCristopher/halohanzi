package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 53 - Stage 5: Atau, Atau Alternatif & Kemudian
 * Kosakata: 或 (huò), 或者 (huòzhě), 然后 (ránhòu)
 */

val bab53Stage5Part1Exercises = listOf(
    Exercise(
        id = "u53_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "喝咖啡或者喝茶都可以",
        targetPinyin = "Hēkāfēi huòzhě hēchá dōu kěyǐ",
        targetTranslation = "Minum kopi atau minum teh sama-sama boleh.",
        dialogueSpeakerText = "先吃早饭然后去上班",
        dialogueSpeakerPinyin = "Xiānchī zǎofàn ránhòu qù shàngbān",
        dialogueBlankIsFirst = true,
        wordChips = listOf("可以:kěyǐ", "都:dōu", "喝茶:hēchá", "或者:huòzhě", "喝咖啡:Hēkāfēi"),
        correctAnswer = "喝咖啡,或者,喝茶,都,可以",
        audioToSpeak = "喝咖啡或者喝茶都可以。"
    ),
    Exercise(
        id = "u53_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "先吃早饭然后去上班",
        targetPinyin = "Xiānchī zǎofàn ránhòu qù shàngbān",
        targetTranslation = "Sarapan dulu kemudian berangkat kerja.",
        dialogueSpeakerText = "喝咖啡或者喝茶都可以",
        dialogueSpeakerPinyin = "Hēkāfēi huòzhě hēchá dōu kěyǐ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("早饭:zǎofàn", "然后:ránhòu", "去:qù", "先吃:Xiānchī", "上班:shàngbān"),
        correctAnswer = "先吃,早饭,然后,去,上班",
        audioToSpeak = "先吃早饭然后去上班。"
    ),
    Exercise(
        id = "u53_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "喝咖啡或者喝茶都可以",
        targetPinyin = "Hēkāfēi huòzhě hēchá dōu kěyǐ",
        targetTranslation = "Minum kopi atau minum teh sama-sama boleh.",
        sentenceWithBlank = "____ 或者 喝茶 都 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("喝咖啡:Hēkāfēi", "可以:kěyǐ", "都:dōu", "喝茶:hēchá"),
        correctAnswer = "喝咖啡,可以",
        audioToSpeak = "喝咖啡或者喝茶都可以。"
    ),
    Exercise(
        id = "u53_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "先吃早饭然后去上班",
        targetPinyin = "Xiānchī zǎofàn ránhòu qù shàngbān",
        targetTranslation = "Sarapan dulu kemudian berangkat kerja.",
        sentenceWithBlank = "____ 早饭 然后 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("先吃:Xiānchī", "上班:shàngbān", "早饭:zǎofàn", "然后:ránhòu"),
        correctAnswer = "先吃,上班",
        audioToSpeak = "先吃早饭然后去上班。"
    ),
    Exercise(
        id = "u53_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "或",
        targetPinyin = "huò",
        targetTranslation = "atau",
        correctAnswer = "atau",
        audioToSpeak = "或",
        pictureOptions = listOf(
            PictureOption("u53_s5_p1_p1_1", "atau", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u53_s5_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u53_s5_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u53_s5_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u53_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "或者",
        targetPinyin = "huòzhě",
        targetTranslation = "atau (alternatif)",
        correctAnswer = "atau (alternatif)",
        audioToSpeak = "或者",
        pictureOptions = listOf(
            PictureOption("u53_s5_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u53_s5_p1_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u53_s5_p1_p2_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u53_s5_p1_p2_1", "atau (alternatif)", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u53_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "越",
        targetPinyin = "yuè",
        targetTranslation = "makin bertambah",
        correctAnswer = "makin bertambah",
        audioToSpeak = "越",
        pictureOptions = listOf(
            PictureOption("u53_s5_p1_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u53_s5_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u53_s5_p1_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u53_s5_p1_q3_pc1_opt3", "makin bertambah", "", R.drawable.art_pos_up, true)
        )
    ),
    Exercise(
        id = "u53_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "而且",
        targetPinyin = "érqiě",
        targetTranslation = "bahkan / serta",
        correctAnswer = "bahkan / serta",
        audioToSpeak = "而且",
        pictureOptions = listOf(
            PictureOption("u53_s5_p1_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u53_s5_p1_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u53_s5_p1_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u53_s5_p1_q3_pc2_opt3", "bahkan / serta", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u53_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s5_p1_q3_1", "或", "huò", "atau"),
            MatchPairItem("u53_s5_p1_q3_2", "或者", "huòzhě", "atau (alternatif)"),
            MatchPairItem("u53_s5_p1_q3_3", "越", "yuè", "makin bertambah"),
            MatchPairItem("u53_s5_p1_q3_4", "而且", "érqiě", "bahkan / serta")
        )
    ),
    Exercise(
        id = "u53_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "atau",
        sentenceWithBlank = "或 (________)",
        targetHanzi = "或",
        targetPinyin = "huò",
        correctAnswer = "huo",
        keyboardKeys = listOf("h", "u", "o", "a", "e", "i", "b", "d", "g", "j", "l", "m"),
        audioToSpeak = "或"
    ),
    Exercise(
        id = "u53_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "atau (alternatif)",
        sentenceWithBlank = "或者 (________)",
        targetHanzi = "或者",
        targetPinyin = "huòzhě",
        correctAnswer = "huozhe",
        keyboardKeys = listOf("h", "u", "o", "z", "e", "a", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "或者"
    ),
    Exercise(
        id = "u53_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "喝咖啡 或者 喝茶 都 可以",
        targetPinyin = "Hēkāfēi huòzhě hēchá dōu kěyǐ",
        targetTranslation = "Minum kopi atau minum teh sama-sama boleh.",
        options = listOf(
            "Minum kopi atau minum teh sama-sama boleh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Minum kopi atau minum teh sama-sama boleh.",
        audioToSpeak = "喝咖啡或者喝茶都可以。"
    ),
    Exercise(
        id = "u53_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "先吃 早饭 然后 去 上班",
        targetPinyin = "Xiānchī zǎofàn ránhòu qù shàngbān",
        targetTranslation = "Sarapan dulu kemudian berangkat kerja.",
        options = listOf(
            "Sarapan dulu kemudian berangkat kerja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sarapan dulu kemudian berangkat kerja.",
        audioToSpeak = "先吃早饭然后去上班。"
    ),
    Exercise(
        id = "u53_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "喝咖啡 或者 喝茶 都 可以",
        targetPinyin = "Hēkāfēi huòzhě hēchá dōu kěyǐ",
        targetTranslation = "Minum kopi atau minum teh sama-sama boleh.",
        sentenceWithBlank = "Minum kopi ________ minum teh sama-sama boleh.",
        options = listOf("tidak hanya", "makin bertambah", "atau", "bahkan"),
        correctAnswer = "atau",
        audioToSpeak = "喝咖啡或者喝茶都可以。"
    ),
    Exercise(
        id = "u53_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Minum kopi atau minum teh sama-sama boleh.",
        targetHanzi = "喝咖啡 或者 喝茶 都 可以",
        targetPinyin = "Hēkāfēi huòzhě hēchá dōu kěyǐ",
        wordChips = listOf("可以:kěyǐ", "都:dōu", "喝茶:hēchá", "或者:huòzhě", "喝咖啡:Hēkāfēi"),
        correctAnswer = "喝咖啡,或者,喝茶,都,可以",
        illustrationRes = 0,
        audioToSpeak = "喝咖啡或者喝茶都可以。"
    ),
    Exercise(
        id = "u53_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sarapan dulu kemudian berangkat kerja.",
        targetHanzi = "先吃 早饭 然后 去 上班",
        targetPinyin = "Xiānchī zǎofàn ránhòu qù shàngbān",
        wordChips = listOf("早饭:zǎofàn", "然后:ránhòu", "去:qù", "先吃:Xiānchī", "上班:shàngbān"),
        correctAnswer = "先吃,早饭,然后,去,上班",
        audioToSpeak = "先吃早饭然后去上班。"
    )
)

val bab53Stage5Part2Exercises = listOf(
    Exercise(
        id = "u53_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "或者",
        targetPinyin = "huòzhě",
        targetTranslation = "atau (alternatif)",
        correctAnswer = "atau (alternatif)",
        audioToSpeak = "或者",
        pictureOptions = listOf(
            PictureOption("u53_s5_p2_p1_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u53_s5_p2_p1_1", "atau (alternatif)", "", R.drawable.art_edu_study, true),
            PictureOption("u53_s5_p2_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u53_s5_p2_p1_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u53_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "然后",
        targetPinyin = "ránhòu",
        targetTranslation = "kemudian",
        correctAnswer = "kemudian",
        audioToSpeak = "然后",
        pictureOptions = listOf(
            PictureOption("u53_s5_p2_p2_1", "kemudian", "", R.drawable.art_pos_back, true),
            PictureOption("u53_s5_p2_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u53_s5_p2_p2_2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u53_s5_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u53_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "越",
        targetPinyin = "yuè",
        targetTranslation = "makin bertambah",
        correctAnswer = "makin bertambah",
        audioToSpeak = "越",
        pictureOptions = listOf(
            PictureOption("u53_s5_p2_q3_pc1_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u53_s5_p2_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u53_s5_p2_q3_pc1_opt4", "makin bertambah", "", R.drawable.art_pos_up, true),
            PictureOption("u53_s5_p2_q3_pc1_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u53_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "而且",
        targetPinyin = "érqiě",
        targetTranslation = "bahkan / serta",
        correctAnswer = "bahkan / serta",
        audioToSpeak = "而且",
        pictureOptions = listOf(
            PictureOption("u53_s5_p2_q3_pc2_opt1", "bahkan / serta", "", R.drawable.art_tour_travel, true),
            PictureOption("u53_s5_p2_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u53_s5_p2_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u53_s5_p2_q3_pc2_opt2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u53_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u53_s5_p2_q3_1", "或者", "huòzhě", "atau (alternatif)"),
            MatchPairItem("u53_s5_p2_q3_2", "然后", "ránhòu", "kemudian"),
            MatchPairItem("u53_s5_p2_q3_3", "越", "yuè", "makin bertambah"),
            MatchPairItem("u53_s5_p2_q3_4", "而且", "érqiě", "bahkan / serta")
        )
    ),
    Exercise(
        id = "u53_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "atau (alternatif)",
        sentenceWithBlank = "或者 (________)",
        targetHanzi = "或者",
        targetPinyin = "huòzhě",
        correctAnswer = "huozhe",
        keyboardKeys = listOf("h", "u", "o", "z", "e", "a", "i", "b", "d", "g", "j", "l"),
        audioToSpeak = "或者"
    ),
    Exercise(
        id = "u53_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemudian",
        sentenceWithBlank = "然后 (________)",
        targetHanzi = "然后",
        targetPinyin = "ránhòu",
        correctAnswer = "ranhou",
        keyboardKeys = listOf("r", "a", "n", "h", "o", "u", "e", "i", "b", "d", "g", "j"),
        audioToSpeak = "然后"
    ),
    Exercise(
        id = "u53_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末放松 时我喜欢去 公园跑步 或者在家 看一部好 电影",
        targetPinyin = "Zhōumòfàngsōng shíwǒxǐhuanqù gōngyuánpǎobù huòzhězàijiā kànyíbùhǎo diànyǐng",
        targetTranslation = "Saat bersantai akhir pekan saya suka lari di taman atau menonton film bagus di rumah.",
        options = listOf(
            "Saat bersantai akhir pekan saya suka lari di taman atau menonton film bagus di rumah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat bersantai akhir pekan saya suka lari di taman atau menonton film bagus di rumah.",
        audioToSpeak = "周末放松时我喜欢去公园跑步或者在家看一部好电影。"
    ),
    Exercise(
        id = "u53_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请先认真 阅读说明 然后按照 步骤依次 完成网上 报名",
        targetPinyin = "Qǐngxiānrènzhēn yuèdúshuōmíng ránhòuànzhào bùzhòuyīcì wánchéngwǎngshàng bàomíng",
        targetTranslation = "Harap baca panduan dengan teliti dulu, kemudian selesaikan pendaftaran daring bertahap.",
        options = listOf(
            "Harap baca panduan dengan teliti dulu, kemudian selesaikan pendaftaran daring bertahap.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Harap baca panduan dengan teliti dulu, kemudian selesaikan pendaftaran daring bertahap.",
        audioToSpeak = "请先认真阅读说明然后按照步骤依次完成网上报名。"
    ),
    Exercise(
        id = "u53_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末放松 时我喜欢去 公园跑步 或者在家 看一部好 电影",
        targetPinyin = "Zhōumòfàngsōng shíwǒxǐhuanqù gōngyuánpǎobù huòzhězàijiā kànyíbùhǎo diànyǐng",
        targetTranslation = "Saat bersantai akhir pekan saya suka lari di taman atau menonton film bagus di rumah.",
        sentenceWithBlank = "Saat bersantai akhir pekan saya suka lari di taman ________ menonton film bagus di rumah.",
        options = listOf("tidak hanya", "atau (alternatif)", "makin bertambah", "bahkan"),
        correctAnswer = "atau (alternatif)",
        audioToSpeak = "周末放松时我喜欢去公园跑步或者在家看一部好电影。"
    ),
    Exercise(
        id = "u53_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat bersantai akhir pekan saya suka lari di taman atau menonton film bagus di rumah.",
        targetHanzi = "周末放松 时我喜欢去 公园跑步 或者在家 看一部好 电影",
        targetPinyin = "Zhōumòfàngsōng shíwǒxǐhuanqù gōngyuánpǎobù huòzhězàijiā kànyíbùhǎo diànyǐng",
        wordChips = listOf("电影:diànyǐng", "公园跑步:gōngyuánpǎobù", "或者在家:huòzhězàijiā", "周末放松:Zhōumòfàngsōng", "时我喜欢去:shíwǒxǐhuanqù", "看一部好:kànyíbùhǎo"),
        correctAnswer = "周末放松,时我喜欢去,公园跑步,或者在家,看一部好,电影",
        illustrationRes = 0,
        audioToSpeak = "周末放松时我喜欢去公园跑步或者在家看一部好电影。"
    ),
    Exercise(
        id = "u53_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Harap baca panduan dengan teliti dulu, kemudian selesaikan pendaftaran daring bertahap.",
        targetHanzi = "请先认真 阅读说明 然后按照 步骤依次 完成网上 报名",
        targetPinyin = "Qǐngxiānrènzhēn yuèdúshuōmíng ránhòuànzhào bùzhòuyīcì wánchéngwǎngshàng bàomíng",
        wordChips = listOf("报名:bàomíng", "然后按照:ránhòuànzhào", "完成网上:wánchéngwǎngshàng", "步骤依次:bùzhòuyīcì", "阅读说明:yuèdúshuōmíng", "请先认真:Qǐngxiānrènzhēn"),
        correctAnswer = "请先认真,阅读说明,然后按照,步骤依次,完成网上,报名",
        audioToSpeak = "请先认真阅读说明然后按照步骤依次完成网上报名。"
    )
)
