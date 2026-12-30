package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 273 - Stage 2: Beribu-ribu, Setiap Rumah & Sama Persis
 * Kosakata: 成千上万 (chéngqiānshàngwàn), 家家户户 (jiājiāhùhù), 一模一样 (yīmúyīyàng)
 */

val bab273Stage2Part1Exercises = listOf(
    Exercise(
        id = "u273_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每年春天成千上万的游客来杭州赏花",
        targetPinyin = "Měinián chūntiān chéngqiānshàngwàn de yóukè lái Hángzhōu shǎnghuā",
        targetTranslation = "Setiap musim semi beribu-ribu wisatawan datang ke Hangzhou menikmati bunga.",
        dialogueSpeakerText = "春节前家家户户都忙着贴春联挂灯笼",
        dialogueSpeakerPinyin = "Chūnjiéqián jiājiāhùhù dōu mángzhe tiē chūnlián guà dēnglong",
        dialogueBlankIsFirst = true,
        wordChips = listOf("赏花:shǎnghuā", "游客:yóukè", "杭州:Hángzhōu", "春天:chūntiān", "每年:Měinián", "来:lái", "的:de", "成千上万:chéngqiānshàngwàn"),
        correctAnswer = "每年,春天,成千上万,的,游客,来,杭州,赏花",
        audioToSpeak = "每年春天成千上万的游客来杭州赏花。"
    ),
    Exercise(
        id = "u273_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春节前家家户户都忙着贴春联挂灯笼",
        targetPinyin = "Chūnjiéqián jiājiāhùhù dōu mángzhe tiē chūnlián guà dēnglong",
        targetTranslation = "Menjelang Imlek setiap rumah tangga sibuk menempel sajak dan lampion.",
        dialogueSpeakerText = "每年春天成千上万的游客来杭州赏花",
        dialogueSpeakerPinyin = "Měinián chūntiān chéngqiānshàngwàn de yóukè lái Hángzhōu shǎnghuā",
        dialogueBlankIsFirst = false,
        wordChips = listOf("灯笼:dēnglong", "春联:chūnlián", "挂:guà", "都:dōu", "春节前:Chūnjiéqián", "家家户户:jiājiāhùhù", "贴:tiē", "忙着:mángzhe"),
        correctAnswer = "春节前,家家户户,都,忙着,贴,春联,挂,灯笼",
        audioToSpeak = "春节前家家户户都忙着贴春联挂灯笼。"
    ),
    Exercise(
        id = "u273_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每年春天成千上万的游客来杭州赏花",
        targetPinyin = "Měinián chūntiān chéngqiānshàngwàn de yóukè lái Hángzhōu shǎnghuā",
        targetTranslation = "Setiap musim semi beribu-ribu wisatawan datang ke Hangzhou menikmati bunga.",
        sentenceWithBlank = "____ 春天 成千上万 的 游客 来 杭州 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每年:Měinián", "赏花:shǎnghuā", "游客:yóukè", "杭州:Hángzhōu"),
        correctAnswer = "每年,赏花",
        audioToSpeak = "每年春天成千上万的游客来杭州赏花。"
    ),
    Exercise(
        id = "u273_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春节前家家户户都忙着贴春联挂灯笼",
        targetPinyin = "Chūnjiéqián jiājiāhùhù dōu mángzhe tiē chūnlián guà dēnglong",
        targetTranslation = "Menjelang Imlek setiap rumah tangga sibuk menempel sajak dan lampion.",
        sentenceWithBlank = "____ 家家户户 都 忙着 贴 春联 挂 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春节前:Chūnjiéqián", "灯笼:dēnglong", "春联:chūnlián", "挂:guà"),
        correctAnswer = "春节前,灯笼",
        audioToSpeak = "春节前家家户户都忙着贴春联挂灯笼。"
    ),
    Exercise(
        id = "u273_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成千上万",
        targetPinyin = "chéngqiānshàngwàn",
        targetTranslation = "beribu-ribu / sangat banyak",
        correctAnswer = "beribu-ribu / sangat banyak",
        audioToSpeak = "成千上万",
        pictureOptions = listOf(
            PictureOption("u273_s2_p1_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u273_s2_p1_p1_1", "beribu-ribu / sangat banyak", "", R.drawable.art_num_digits, true),
            PictureOption("u273_s2_p1_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u273_s2_p1_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u273_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家家户户",
        targetPinyin = "jiājiāhùhù",
        targetTranslation = "setiap rumah tangga",
        correctAnswer = "setiap rumah tangga",
        audioToSpeak = "家家户户",
        pictureOptions = listOf(
            PictureOption("u273_s2_p1_p2_1", "setiap rumah tangga", "", R.drawable.art_fam_room, true),
            PictureOption("u273_s2_p1_p2_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u273_s2_p1_p2_4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u273_s2_p1_p2_3", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u273_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成语",
        targetPinyin = "chéngyǔ",
        targetTranslation = "idiom / peribahasa empat aksara",
        correctAnswer = "idiom / peribahasa empat aksara",
        audioToSpeak = "成语",
        pictureOptions = listOf(
            PictureOption("u273_s2_p1_q3_pc1_opt2", "idiom / peribahasa empat aksara", "", R.drawable.art_num_digits, true),
            PictureOption("u273_s2_p1_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u273_s2_p1_q3_pc1_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u273_s2_p1_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u273_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一帆风顺",
        targetPinyin = "yīfānfēngshùn",
        targetTranslation = "lancar jaya tanpa hambatan",
        correctAnswer = "lancar jaya tanpa hambatan",
        audioToSpeak = "一帆风顺",
        pictureOptions = listOf(
            PictureOption("u273_s2_p1_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u273_s2_p1_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u273_s2_p1_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u273_s2_p1_q3_pc2_opt2", "lancar jaya tanpa hambatan", "", R.drawable.art_trophy_celebration, true)
        )
    ),
    Exercise(
        id = "u273_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u273_s2_p1_q3_1", "成千上万", "chéngqiānshàngwàn", "beribu-ribu / sangat banyak"),
            MatchPairItem("u273_s2_p1_q3_2", "家家户户", "jiājiāhùhù", "setiap rumah tangga"),
            MatchPairItem("u273_s2_p1_q3_3", "成语", "chéngyǔ", "idiom / peribahasa empat aksara"),
            MatchPairItem("u273_s2_p1_q3_4", "一帆风顺", "yīfānfēngshùn", "lancar jaya tanpa hambatan")
        )
    ),
    Exercise(
        id = "u273_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "beribu-ribu / sangat banyak",
        sentenceWithBlank = "成千上万 (________)",
        targetHanzi = "成千上万",
        targetPinyin = "chéngqiānshàngwàn",
        correctAnswer = "chengqianshangwan",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "q", "i", "a", "s", "w", "o", "u"),
        audioToSpeak = "成千上万"
    ),
    Exercise(
        id = "u273_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setiap rumah tangga",
        sentenceWithBlank = "家家户户 (________)",
        targetHanzi = "家家户户",
        targetPinyin = "jiājiāhùhù",
        correctAnswer = "jiajiahuhu",
        keyboardKeys = listOf("j", "i", "a", "h", "u", "e", "o", "b", "d", "g", "l", "m"),
        audioToSpeak = "家家户户"
    ),
    Exercise(
        id = "u273_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每年 春天 成千上万 的 游客 来 杭州 赏花",
        targetPinyin = "Měinián chūntiān chéngqiānshàngwàn de yóukè lái Hángzhōu shǎnghuā",
        targetTranslation = "Setiap musim semi beribu-ribu wisatawan datang ke Hangzhou menikmati bunga.",
        options = listOf(
            "Setiap musim semi beribu-ribu wisatawan datang ke Hangzhou menikmati bunga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap musim semi beribu-ribu wisatawan datang ke Hangzhou menikmati bunga.",
        audioToSpeak = "每年春天成千上万的游客来杭州赏花。"
    ),
    Exercise(
        id = "u273_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春节前 家家户户 都 忙着 贴 春联 挂 灯笼",
        targetPinyin = "Chūnjiéqián jiājiāhùhù dōu mángzhe tiē chūnlián guà dēnglong",
        targetTranslation = "Menjelang Imlek setiap rumah tangga sibuk menempel sajak dan lampion.",
        options = listOf(
            "Menjelang Imlek setiap rumah tangga sibuk menempel sajak dan lampion.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menjelang Imlek setiap rumah tangga sibuk menempel sajak dan lampion.",
        audioToSpeak = "春节前家家户户都忙着贴春联挂灯笼。"
    ),
    Exercise(
        id = "u273_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每年 春天 成千上万 的 游客 来 杭州 赏花",
        targetPinyin = "Měinián chūntiān chéngqiānshàngwàn de yóukè lái Hángzhōu shǎnghuā",
        targetTranslation = "Setiap musim semi beribu-ribu wisatawan datang ke Hangzhou menikmati bunga.",
        sentenceWithBlank = "Setiap musim semi ________ wisatawan datang ke Hangzhou menikmati bunga.",
        options = listOf("serba bisa", "lancar jaya tanpa hambatan", "beribu-ribu", "idiom"),
        correctAnswer = "beribu-ribu",
        audioToSpeak = "每年春天成千上万的游客来杭州赏花。"
    ),
    Exercise(
        id = "u273_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap musim semi beribu-ribu wisatawan datang ke Hangzhou menikmati bunga.",
        targetHanzi = "每年 春天 成千上万 的 游客 来 杭州 赏花",
        targetPinyin = "Měinián chūntiān chéngqiānshàngwàn de yóukè lái Hángzhōu shǎnghuā",
        wordChips = listOf("赏花:shǎnghuā", "游客:yóukè", "杭州:Hángzhōu", "春天:chūntiān", "每年:Měinián", "来:lái", "的:de", "成千上万:chéngqiānshàngwàn"),
        correctAnswer = "每年,春天,成千上万,的,游客,来,杭州,赏花",
        illustrationRes = 0,
        audioToSpeak = "每年春天成千上万的游客来杭州赏花。"
    ),
    Exercise(
        id = "u273_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Menjelang Imlek setiap rumah tangga sibuk menempel sajak dan lampion.",
        targetHanzi = "春节前 家家户户 都 忙着 贴 春联 挂 灯笼",
        targetPinyin = "Chūnjiéqián jiājiāhùhù dōu mángzhe tiē chūnlián guà dēnglong",
        wordChips = listOf("灯笼:dēnglong", "春联:chūnlián", "挂:guà", "都:dōu", "春节前:Chūnjiéqián", "家家户户:jiājiāhùhù", "贴:tiē", "忙着:mángzhe"),
        correctAnswer = "春节前,家家户户,都,忙着,贴,春联,挂,灯笼",
        audioToSpeak = "春节前家家户户都忙着贴春联挂灯笼。"
    )
)

val bab273Stage2Part2Exercises = listOf(
    Exercise(
        id = "u273_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "家家户户",
        targetPinyin = "jiājiāhùhù",
        targetTranslation = "setiap rumah tangga",
        correctAnswer = "setiap rumah tangga",
        audioToSpeak = "家家户户",
        pictureOptions = listOf(
            PictureOption("u273_s2_p2_p1_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u273_s2_p2_p1_4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u273_s2_p2_p1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u273_s2_p2_p1_1", "setiap rumah tangga", "", R.drawable.art_fam_room, true)
        )
    ),
    Exercise(
        id = "u273_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一模一样",
        targetPinyin = "yīmúyīyàng",
        targetTranslation = "sama persis / identik",
        correctAnswer = "sama persis / identik",
        audioToSpeak = "一模一样",
        pictureOptions = listOf(
            PictureOption("u273_s2_p2_p2_1", "sama persis / identik", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u273_s2_p2_p2_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u273_s2_p2_p2_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u273_s2_p2_p2_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u273_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成语",
        targetPinyin = "chéngyǔ",
        targetTranslation = "idiom / peribahasa empat aksara",
        correctAnswer = "idiom / peribahasa empat aksara",
        audioToSpeak = "成语",
        pictureOptions = listOf(
            PictureOption("u273_s2_p2_q3_pc1_opt1", "idiom / peribahasa empat aksara", "", R.drawable.art_num_digits, true),
            PictureOption("u273_s2_p2_q3_pc1_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u273_s2_p2_q3_pc1_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u273_s2_p2_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u273_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一帆风顺",
        targetPinyin = "yīfānfēngshùn",
        targetTranslation = "lancar jaya tanpa hambatan",
        correctAnswer = "lancar jaya tanpa hambatan",
        audioToSpeak = "一帆风顺",
        pictureOptions = listOf(
            PictureOption("u273_s2_p2_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u273_s2_p2_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u273_s2_p2_q3_pc2_opt2", "lancar jaya tanpa hambatan", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u273_s2_p2_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u273_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u273_s2_p2_q3_1", "家家户户", "jiājiāhùhù", "setiap rumah tangga"),
            MatchPairItem("u273_s2_p2_q3_2", "一模一样", "yīmúyīyàng", "sama persis / identik"),
            MatchPairItem("u273_s2_p2_q3_3", "成语", "chéngyǔ", "idiom / peribahasa empat aksara"),
            MatchPairItem("u273_s2_p2_q3_4", "一帆风顺", "yīfānfēngshùn", "lancar jaya tanpa hambatan")
        )
    ),
    Exercise(
        id = "u273_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "setiap rumah tangga",
        sentenceWithBlank = "家家户户 (________)",
        targetHanzi = "家家户户",
        targetPinyin = "jiājiāhùhù",
        correctAnswer = "jiajiahuhu",
        keyboardKeys = listOf("j", "i", "a", "h", "u", "e", "o", "b", "d", "g", "l", "m"),
        audioToSpeak = "家家户户"
    ),
    Exercise(
        id = "u273_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sama persis / identik",
        sentenceWithBlank = "一模一样 (________)",
        targetHanzi = "一模一样",
        targetPinyin = "yīmúyīyàng",
        correctAnswer = "yimuyiyang",
        keyboardKeys = listOf("y", "i", "m", "u", "a", "n", "g", "e", "o", "b", "d", "h"),
        audioToSpeak = "一模一样"
    ),
    Exercise(
        id = "u273_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这对 双胞胎 姐妹 长得 几乎 一模一样",
        targetPinyin = "Zhèduì shuāngbāotāi jiěmèi zhǎngde jīhū yīmúyīyàng",
        targetTranslation = "Pasangan saudari kembar ini wajahnya hampir sama persis.",
        options = listOf(
            "Pasangan saudari kembar ini wajahnya hampir sama persis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pasangan saudari kembar ini wajahnya hampir sama persis.",
        audioToSpeak = "这对双胞胎姐妹长得几乎一模一样。"
    ),
    Exercise(
        id = "u273_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 和 朋友 居然 买了 一模一样 的 运动鞋",
        targetPinyin = "Wǒ hé péngyou jūrán mǎile yīmúyīyàng de yùndòngxié",
        targetTranslation = "Saya dan teman ternyata membeli sepatu olahraga yang sama persis.",
        options = listOf(
            "Saya dan teman ternyata membeli sepatu olahraga yang sama persis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya dan teman ternyata membeli sepatu olahraga yang sama persis.",
        audioToSpeak = "我和朋友居然买了一模一样的运动鞋。"
    ),
    Exercise(
        id = "u273_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这对 双胞胎 姐妹 长得 几乎 一模一样",
        targetPinyin = "Zhèduì shuāngbāotāi jiěmèi zhǎngde jīhū yīmúyīyàng",
        targetTranslation = "Pasangan saudari kembar ini wajahnya hampir sama persis.",
        sentenceWithBlank = "Arti dari 「家家户户」 adalah ________.",
        options = listOf("setiap rumah tangga", "serba bisa", "lancar jaya tanpa hambatan", "idiom"),
        correctAnswer = "setiap rumah tangga",
        audioToSpeak = "这对双胞胎姐妹长得几乎一模一样。"
    ),
    Exercise(
        id = "u273_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pasangan saudari kembar ini wajahnya hampir sama persis.",
        targetHanzi = "这对 双胞胎 姐妹 长得 几乎 一模一样",
        targetPinyin = "Zhèduì shuāngbāotāi jiěmèi zhǎngde jīhū yīmúyīyàng",
        wordChips = listOf("这对:Zhèduì", "姐妹:jiěmèi", "几乎:jīhū", "一模一样:yīmúyīyàng", "长得:zhǎngde", "双胞胎:shuāngbāotāi"),
        correctAnswer = "这对,双胞胎,姐妹,长得,几乎,一模一样",
        illustrationRes = 0,
        audioToSpeak = "这对双胞胎姐妹长得几乎一模一样。"
    ),
    Exercise(
        id = "u273_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saya dan teman ternyata membeli sepatu olahraga yang sama persis.",
        targetHanzi = "我 和 朋友 居然 买了 一模一样 的 运动鞋",
        targetPinyin = "Wǒ hé péngyou jūrán mǎile yīmúyīyàng de yùndòngxié",
        wordChips = listOf("和:hé", "一模一样:yīmúyīyàng", "的:de", "我:Wǒ", "运动鞋:yùndòngxié", "买了:mǎile", "居然:jūrán", "朋友:péngyou"),
        correctAnswer = "我,和,朋友,居然,买了,一模一样,的,运动鞋",
        audioToSpeak = "我和朋友居然买了一模一样的运动鞋。"
    )
)
