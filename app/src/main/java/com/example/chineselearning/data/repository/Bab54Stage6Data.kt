package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 54 - Stage 6: Guna Tujuan, Berdasarkan & Misalnya
 * Kosakata: 为了 (wèile), 根据 (gēnjù), 比如 (bǐrú)
 */

val bab54Stage6Part1Exercises = listOf(
    Exercise(
        id = "u54_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "为了健康我开始坚持早睡",
        targetPinyin = "Wèile jiànkāngwǒ kāishǐ jiānchí zǎoshuì",
        targetTranslation = "Demi kesehatan saya mulai rutin tidur lebih awal.",
        dialogueSpeakerText = "请根据实际情况灵活安排",
        dialogueSpeakerPinyin = "Qǐnggēnjù shíjì qíngkuàng línghuó ānpái",
        dialogueBlankIsFirst = true,
        wordChips = listOf("开始:kāishǐ", "健康我:jiànkāngwǒ", "为了:Wèile", "坚持:jiānchí", "早睡:zǎoshuì"),
        correctAnswer = "为了,健康我,开始,坚持,早睡",
        audioToSpeak = "为了健康我开始坚持早睡。"
    ),
    Exercise(
        id = "u54_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请根据实际情况灵活安排",
        targetPinyin = "Qǐnggēnjù shíjì qíngkuàng línghuó ānpái",
        targetTranslation = "Harap atur secara fleksibel berdasarkan situasi nyata.",
        dialogueSpeakerText = "为了健康我开始坚持早睡",
        dialogueSpeakerPinyin = "Wèile jiànkāngwǒ kāishǐ jiānchí zǎoshuì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("灵活:línghuó", "实际:shíjì", "安排:ānpái", "情况:qíngkuàng", "请根据:Qǐnggēnjù"),
        correctAnswer = "请根据,实际,情况,灵活,安排",
        audioToSpeak = "请根据实际情况灵活安排。"
    ),
    Exercise(
        id = "u54_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "为了健康我开始坚持早睡",
        targetPinyin = "Wèile jiànkāngwǒ kāishǐ jiānchí zǎoshuì",
        targetTranslation = "Demi kesehatan saya mulai rutin tidur lebih awal.",
        sentenceWithBlank = "____ 健康我 开始 坚持 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("为了:Wèile", "早睡:zǎoshuì", "开始:kāishǐ", "健康我:jiànkāngwǒ"),
        correctAnswer = "为了,早睡",
        audioToSpeak = "为了健康我开始坚持早睡。"
    ),
    Exercise(
        id = "u54_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请根据实际情况灵活安排",
        targetPinyin = "Qǐnggēnjù shíjì qíngkuàng línghuó ānpái",
        targetTranslation = "Harap atur secara fleksibel berdasarkan situasi nyata.",
        sentenceWithBlank = "____ 实际 情况 灵活 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请根据:Qǐnggēnjù", "安排:ānpái", "灵活:línghuó", "实际:shíjì"),
        correctAnswer = "请根据,安排",
        audioToSpeak = "请根据实际情况灵活安排。"
    ),
    Exercise(
        id = "u54_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为了",
        targetPinyin = "wèile",
        targetTranslation = "demi / guna tujuan",
        correctAnswer = "demi / guna tujuan",
        audioToSpeak = "为了",
        pictureOptions = listOf(
            PictureOption("u54_s6_p1_p1_1", "demi / guna tujuan", "", R.drawable.art_target_goal, true),
            PictureOption("u54_s6_p1_p1_2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u54_s6_p1_p1_4", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u54_s6_p1_p1_3", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u54_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "根据",
        targetPinyin = "gēnjù",
        targetTranslation = "berdasarkan pada",
        correctAnswer = "berdasarkan pada",
        audioToSpeak = "根据",
        pictureOptions = listOf(
            PictureOption("u54_s6_p1_p2_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u54_s6_p1_p2_2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u54_s6_p1_p2_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u54_s6_p1_p2_1", "berdasarkan pada", "", R.drawable.art_nature_flower, true)
        )
    ),
    Exercise(
        id = "u54_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必须",
        targetPinyin = "bìxū",
        targetTranslation = "harus / wajib mutlak",
        correctAnswer = "harus / wajib mutlak",
        audioToSpeak = "必须",
        pictureOptions = listOf(
            PictureOption("u54_s6_p1_q3_pc1_opt2", "harus / wajib mutlak", "", R.drawable.art_two_friends, true),
            PictureOption("u54_s6_p1_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u54_s6_p1_q3_pc1_opt1", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u54_s6_p1_q3_pc1_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u54_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应该",
        targetPinyin = "yīnggāi",
        targetTranslation = "seharusnya",
        correctAnswer = "seharusnya",
        audioToSpeak = "应该",
        pictureOptions = listOf(
            PictureOption("u54_s6_p1_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u54_s6_p1_q3_pc2_opt4", "seharusnya", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u54_s6_p1_q3_pc2_opt1", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u54_s6_p1_q3_pc2_opt3", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u54_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s6_p1_q3_1", "为了", "wèile", "demi / guna tujuan"),
            MatchPairItem("u54_s6_p1_q3_2", "根据", "gēnjù", "berdasarkan pada"),
            MatchPairItem("u54_s6_p1_q3_3", "必须", "bìxū", "harus / wajib mutlak"),
            MatchPairItem("u54_s6_p1_q3_4", "应该", "yīnggāi", "seharusnya")
        )
    ),
    Exercise(
        id = "u54_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "demi / guna tujuan",
        sentenceWithBlank = "为了 (________)",
        targetHanzi = "为了",
        targetPinyin = "wèile",
        correctAnswer = "weile",
        keyboardKeys = listOf("w", "e", "i", "l", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "为了"
    ),
    Exercise(
        id = "u54_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berdasarkan pada",
        sentenceWithBlank = "根据 (________)",
        targetHanzi = "根据",
        targetPinyin = "gēnjù",
        correctAnswer = "genju",
        keyboardKeys = listOf("g", "e", "n", "j", "u", "a", "i", "o", "b", "d", "h", "l"),
        audioToSpeak = "根据"
    ),
    Exercise(
        id = "u54_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 健康我 开始 坚持 早睡",
        targetPinyin = "Wèile jiànkāngwǒ kāishǐ jiānchí zǎoshuì",
        targetTranslation = "Demi kesehatan saya mulai rutin tidur lebih awal.",
        options = listOf(
            "Demi kesehatan saya mulai rutin tidur lebih awal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Demi kesehatan saya mulai rutin tidur lebih awal.",
        audioToSpeak = "为了健康我开始坚持早睡。"
    ),
    Exercise(
        id = "u54_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请根据 实际 情况 灵活 安排",
        targetPinyin = "Qǐnggēnjù shíjì qíngkuàng línghuó ānpái",
        targetTranslation = "Harap atur secara fleksibel berdasarkan situasi nyata.",
        options = listOf(
            "Harap atur secara fleksibel berdasarkan situasi nyata.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Harap atur secara fleksibel berdasarkan situasi nyata.",
        audioToSpeak = "请根据实际情况灵活安排。"
    ),
    Exercise(
        id = "u54_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "为了 健康我 开始 坚持 早睡",
        targetPinyin = "Wèile jiànkāngwǒ kāishǐ jiānchí zǎoshuì",
        targetTranslation = "Demi kesehatan saya mulai rutin tidur lebih awal.",
        sentenceWithBlank = "________ kesehatan saya mulai rutin tidur lebih awal.",
        options = listOf("sepatutnya", "harus", "demi", "seharusnya"),
        correctAnswer = "demi",
        audioToSpeak = "为了健康我开始坚持早睡。"
    ),
    Exercise(
        id = "u54_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Demi kesehatan saya mulai rutin tidur lebih awal.",
        targetHanzi = "为了 健康我 开始 坚持 早睡",
        targetPinyin = "Wèile jiànkāngwǒ kāishǐ jiānchí zǎoshuì",
        wordChips = listOf("开始:kāishǐ", "健康我:jiànkāngwǒ", "为了:Wèile", "坚持:jiānchí", "早睡:zǎoshuì"),
        correctAnswer = "为了,健康我,开始,坚持,早睡",
        illustrationRes = 0,
        audioToSpeak = "为了健康我开始坚持早睡。"
    ),
    Exercise(
        id = "u54_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Harap atur secara fleksibel berdasarkan situasi nyata.",
        targetHanzi = "请根据 实际 情况 灵活 安排",
        targetPinyin = "Qǐnggēnjù shíjì qíngkuàng línghuó ānpái",
        wordChips = listOf("灵活:línghuó", "实际:shíjì", "安排:ānpái", "情况:qíngkuàng", "请根据:Qǐnggēnjù"),
        correctAnswer = "请根据,实际,情况,灵活,安排",
        audioToSpeak = "请根据实际情况灵活安排。"
    )
)

val bab54Stage6Part2Exercises = listOf(
    Exercise(
        id = "u54_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "根据",
        targetPinyin = "gēnjù",
        targetTranslation = "berdasarkan pada",
        correctAnswer = "berdasarkan pada",
        audioToSpeak = "根据",
        pictureOptions = listOf(
            PictureOption("u54_s6_p2_p1_4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u54_s6_p2_p1_2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u54_s6_p2_p1_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u54_s6_p2_p1_1", "berdasarkan pada", "", R.drawable.art_nature_flower, true)
        )
    ),
    Exercise(
        id = "u54_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比如",
        targetPinyin = "bǐrú",
        targetTranslation = "misalnya",
        correctAnswer = "misalnya",
        audioToSpeak = "比如",
        pictureOptions = listOf(
            PictureOption("u54_s6_p2_p2_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u54_s6_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u54_s6_p2_p2_4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u54_s6_p2_p2_1", "misalnya", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u54_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必须",
        targetPinyin = "bìxū",
        targetTranslation = "harus / wajib mutlak",
        correctAnswer = "harus / wajib mutlak",
        audioToSpeak = "必须",
        pictureOptions = listOf(
            PictureOption("u54_s6_p2_q3_pc1_opt3", "harus / wajib mutlak", "", R.drawable.art_two_friends, true),
            PictureOption("u54_s6_p2_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u54_s6_p2_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u54_s6_p2_q3_pc1_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u54_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应该",
        targetPinyin = "yīnggāi",
        targetTranslation = "seharusnya",
        correctAnswer = "seharusnya",
        audioToSpeak = "应该",
        pictureOptions = listOf(
            PictureOption("u54_s6_p2_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u54_s6_p2_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u54_s6_p2_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u54_s6_p2_q3_pc2_opt3", "seharusnya", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u54_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s6_p2_q3_1", "根据", "gēnjù", "berdasarkan pada"),
            MatchPairItem("u54_s6_p2_q3_2", "比如", "bǐrú", "misalnya"),
            MatchPairItem("u54_s6_p2_q3_3", "必须", "bìxū", "harus / wajib mutlak"),
            MatchPairItem("u54_s6_p2_q3_4", "应该", "yīnggāi", "seharusnya")
        )
    ),
    Exercise(
        id = "u54_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berdasarkan pada",
        sentenceWithBlank = "根据 (________)",
        targetHanzi = "根据",
        targetPinyin = "gēnjù",
        correctAnswer = "genju",
        keyboardKeys = listOf("g", "e", "n", "j", "u", "a", "i", "o", "b", "d", "h", "l"),
        audioToSpeak = "根据"
    ),
    Exercise(
        id = "u54_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "misalnya",
        sentenceWithBlank = "比如 (________)",
        targetHanzi = "比如",
        targetPinyin = "bǐrú",
        correctAnswer = "biru",
        keyboardKeys = listOf("b", "i", "r", "u", "a", "e", "o", "d", "g", "h", "j", "l"),
        audioToSpeak = "比如"
    ),
    Exercise(
        id = "u54_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我喜欢 很多户外 运动比如 徒步 骑行和 羽毛球",
        targetPinyin = "Wǒxǐhuan hěnduōhùwài yùndòngbǐrú túbù qíxínghé yǔmáoqiú",
        targetTranslation = "Saya menyukai banyak olahraga luar ruangan, misalnya trekking, bersepeda, dan bulu tangkis.",
        options = listOf(
            "Saya menyukai banyak olahraga luar ruangan, misalnya trekking, bersepeda, dan bulu tangkis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya menyukai banyak olahraga luar ruangan, misalnya trekking, bersepeda, dan bulu tangkis.",
        audioToSpeak = "我喜欢很多户外运动比如徒步骑行和羽毛球。"
    ),
    Exercise(
        id = "u54_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了提高 汉语口语她 每天根据 播客内容 跟读练习 二十分钟",
        targetPinyin = "Wèiletígāo Hànyǔkǒuyǔtā měitiāngēnjù bōkènèiróng gēndúliànxí èrshífēnzhōng",
        targetTranslation = "Demi meningkatkan lisan Mandarin, ia tiap hari menirukan podcast dua puluh menit.",
        options = listOf(
            "Demi meningkatkan lisan Mandarin, ia tiap hari menirukan podcast dua puluh menit.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Demi meningkatkan lisan Mandarin, ia tiap hari menirukan podcast dua puluh menit.",
        audioToSpeak = "为了提高汉语口语她每天根据播客内容跟读练习二十分钟。"
    ),
    Exercise(
        id = "u54_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我喜欢 很多户外 运动比如 徒步 骑行和 羽毛球",
        targetPinyin = "Wǒxǐhuan hěnduōhùwài yùndòngbǐrú túbù qíxínghé yǔmáoqiú",
        targetTranslation = "Saya menyukai banyak olahraga luar ruangan, misalnya trekking, bersepeda, dan bulu tangkis.",
        sentenceWithBlank = "Arti dari 「根据」 adalah ________.",
        options = listOf("harus", "sepatutnya", "berdasarkan pada", "seharusnya"),
        correctAnswer = "berdasarkan pada",
        audioToSpeak = "我喜欢很多户外运动比如徒步骑行和羽毛球。"
    ),
    Exercise(
        id = "u54_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya menyukai banyak olahraga luar ruangan, misalnya trekking, bersepeda, dan bulu tangkis.",
        targetHanzi = "我喜欢 很多户外 运动比如 徒步 骑行和 羽毛球",
        targetPinyin = "Wǒxǐhuan hěnduōhùwài yùndòngbǐrú túbù qíxínghé yǔmáoqiú",
        wordChips = listOf("徒步:túbù", "羽毛球:yǔmáoqiú", "运动比如:yùndòngbǐrú", "我喜欢:Wǒxǐhuan", "很多户外:hěnduōhùwài", "骑行和:qíxínghé"),
        correctAnswer = "我喜欢,很多户外,运动比如,徒步,骑行和,羽毛球",
        illustrationRes = 0,
        audioToSpeak = "我喜欢很多户外运动比如徒步骑行和羽毛球。"
    ),
    Exercise(
        id = "u54_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Demi meningkatkan lisan Mandarin, ia tiap hari menirukan podcast dua puluh menit.",
        targetHanzi = "为了提高 汉语口语她 每天根据 播客内容 跟读练习 二十分钟",
        targetPinyin = "Wèiletígāo Hànyǔkǒuyǔtā měitiāngēnjù bōkènèiróng gēndúliànxí èrshífēnzhōng",
        wordChips = listOf("播客内容:bōkènèiróng", "每天根据:měitiāngēnjù", "二十分钟:èrshífēnzhōng", "为了提高:Wèiletígāo", "汉语口语她:Hànyǔkǒuyǔtā", "跟读练习:gēndúliànxí"),
        correctAnswer = "为了提高,汉语口语她,每天根据,播客内容,跟读练习,二十分钟",
        audioToSpeak = "为了提高汉语口语她每天根据播客内容跟读练习二十分钟。"
    )
)
