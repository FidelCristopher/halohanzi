package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab88Stage3Part1Exercises = listOf(
    Exercise(
        id = "u88_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酸",
        targetPinyin = "suān",
        targetTranslation = "asam",
        correctAnswer = "asam",
        audioToSpeak = "酸",
        pictureOptions = listOf(
            PictureOption("u88_s3_p1_opt1_1", "asam", "", R.drawable.art_food_water, true),
            PictureOption("u88_s3_p1_opt1_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u88_s3_p1_opt1_3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u88_s3_p1_opt1_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u88_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jeruk ini manis sekaligus sedikit asam, rasanya sangat segar.",
        targetHanzi = "这个 橘子 又 甜 又 酸 ， 非常 爽口 。",
        targetPinyin = "Zhège júzi yòu tián yòu suān , fēicháng shuǎngkǒu .",
        wordChips = listOf("这个:Zhège", "橘子:júzi", "又:yòu", "甜:tián", "又:yòu", "酸:suān", "，:,", "非常:fēicháng", "爽口:shuǎngkǒu", "。:."),
        correctAnswer = "这个,橘子,又,甜,又,酸,，,非常,爽口,。",
        audioToSpeak = "这个橘子又甜又酸，非常爽口。"
    ),

    Exercise(
        id = "u88_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s3_p1_m3_1", "酸", "suān", "asam"),
            MatchPairItem("u88_s3_p1_m3_2", "汤", "tāng", "sup / kuah"),
            MatchPairItem("u88_s3_p1_m3_3", "碗", "wǎn", "mangkuk"),
            MatchPairItem("u88_s3_p1_m3_4", "爽口", "shuǎngkǒu", "segar di mulut")
        )
    ),

    Exercise(
        id = "u88_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asam",
        sentenceWithBlank = "酸 (________)",
        targetHanzi = "酸",
        targetPinyin = "suān",
        correctAnswer = "suan",
        keyboardKeys = listOf("s", "u", "a", "n", "e", "i", "o", "g", "b", "c", "d", "h"),
        audioToSpeak = "酸"
    ),

    Exercise(
        id = "u88_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pada musim dingin, minum semangkuk sup ayam hangat terasa nikmat sekali.",
        targetHanzi = "冬天 喝 一 碗 热 鸡 汤 特别 暖和 。",
        targetPinyin = "Dōngtiān hē yì wǎn rè jī tāng tèbié nuǎnhuo .",
        wordChips = listOf("冬天:Dōngtiān", "喝:hē", "一:yì", "碗:wǎn", "热:rè", "鸡:jī", "汤:tāng", "特别:tèbié", "暖和:nuǎnhuo", "。:."),
        correctAnswer = "冬天,喝,一,碗,热,鸡,汤,特别,暖和,。",
        illustrationRes = 0,
        audioToSpeak = "冬天喝一碗热鸡汤特别暖和。"
    ),

    Exercise(
        id = "u88_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 最 喜欢 喝 妈妈 煮 的 酸 辣 汤 。",
        targetPinyin = "Wǒ zuì xǐhuan hē māma zhǔ de suān là tāng .",
        targetTranslation = "Saya paling suka minum sup asam pedas buatan ibu.",
        correctAnswer = "Wǒ zuì xǐhuan hē māma zhǔ de suān là tāng .\n我 最 喜欢 喝 妈妈 煮 的 酸 辣 汤 。",
        options = listOf(
            "Wǒ zuì xǐhuan hē māma zhǔ de suān là tāng .\n我 最 喜欢 喝 妈妈 煮 的 酸 辣 汤 。",
            "Gēge měi gè xīngqītiān dōu qù túshūguǎn kàn shū .\n哥哥 每 个 星期天 都 去 图书馆 看 书 。",
            "Zhè jiàn chènshān de miànliào fēicháng shūfu tòuqì .\n这 件 衬衫 的 面料 非常 舒服 透气 。"
        ),
        audioToSpeak = "我最喜欢喝妈妈煮的酸辣汤。"
    ),

    Exercise(
        id = "u88_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "汤",
        targetPinyin = "tāng",
        targetTranslation = "sup / kuah",
        correctAnswer = "sup / kuah",
        audioToSpeak = "汤",
        pictureOptions = listOf(
            PictureOption("u88_s3_p1_opt7_1", "sup / kuah", "", R.drawable.art_food_noodles, true),
            PictureOption("u88_s3_p1_opt7_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u88_s3_p1_opt7_3", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u88_s3_p1_opt7_4", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),

    Exercise(
        id = "u88_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sup / kuah",
        sentenceWithBlank = "汤 (________)",
        targetHanzi = "汤",
        targetPinyin = "tāng",
        correctAnswer = "tang",
        keyboardKeys = listOf("t", "a", "n", "g", "e", "i", "o", "u", "b", "c", "d", "h"),
        audioToSpeak = "汤"
    ),

    Exercise(
        id = "u88_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Makan malam hari ini ada dua piring sayur dan satu mangkuk sup.",
        targetHanzi = "今晚 有 两 盘 菜 和 一 碗 蔬菜 汤 。",
        targetPinyin = "Jīnwǎn yǒu liǎng pán cài hé yì wǎn shūcài tāng .",
        wordChips = listOf("今晚:Jīnwǎn", "有:yǒu", "两:liǎng", "盘:pán", "菜:cài", "和:hé", "一:yì", "碗:wǎn", "蔬菜:shūcài", "汤:tāng", "。:."),
        correctAnswer = "今晚,有,两,盘,菜,和,一,碗,蔬菜,汤,。",
        audioToSpeak = "今晚有两盘菜和一碗蔬菜汤。"
    ),

    Exercise(
        id = "u88_s3_p1_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s3_p1_m10_1", "酸", "suān", "rasa asam"),
            MatchPairItem("u88_s3_p1_m10_2", "汤", "tāng", "sup hangat"),
            MatchPairItem("u88_s3_p1_m10_3", "橘子", "júzi", "jeruk"),
            MatchPairItem("u88_s3_p1_m10_4", "煮", "zhǔ", "merebus")
        )
    )
)

val bab88Stage3Part2Exercises = listOf(
    Exercise(
        id = "u88_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "味",
        targetPinyin = "wèi",
        targetTranslation = "cita rasa",
        correctAnswer = "cita rasa",
        audioToSpeak = "味",
        pictureOptions = listOf(
            PictureOption("u88_s3_p2_opt1_1", "cita rasa", "", R.drawable.art_body_mouth, true),
            PictureOption("u88_s3_p2_opt1_2", "kelas", "", R.drawable.art_edu_classroom, false),
            PictureOption("u88_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u88_s3_p2_opt1_4", "mandi", "", R.drawable.art_clean_bath, false)
        )
    ),

    Exercise(
        id = "u88_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Masakan rumahan ibu memiliki cita rasa kehangatan keluarga yang khas.",
        targetHanzi = "妈妈 做 的 菜 充满 了 家 的 味 。",
        targetPinyin = "Māma zuò de cài chōngmǎn le jiā de wèi .",
        wordChips = listOf("妈妈:Māma", "做:zuò", "的:de", "菜:cài", "充满:chōngmǎn", "了:le", "家:jiā", "的:de", "味:wèi", "。:."),
        correctAnswer = "妈妈,做,的,菜,充满,了,家,的,味,。",
        audioToSpeak = "妈妈做的菜充满了家的味。"
    ),

    Exercise(
        id = "u88_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s3_p2_m3_1", "味", "wèi", "cita rasa / aroma"),
            MatchPairItem("u88_s3_p2_m3_2", "味道", "wèidào", "rasa makanan"),
            MatchPairItem("u88_s3_p2_m3_3", "正宗", "zhèngzōng", "autentik / asli"),
            MatchPairItem("u88_s3_p2_m3_4", "炒", "chǎo", "menumis")
        )
    ),

    Exercise(
        id = "u88_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cita rasa",
        sentenceWithBlank = "味 (________)",
        targetHanzi = "味",
        targetPinyin = "wèi",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i", "a", "o", "u", "n", "g", "b", "c", "d", "h"),
        audioToSpeak = "味"
    ),

    Exercise(
        id = "u88_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rasa hidangan di restoran tua ini sangat autentik dan harganya wajar.",
        targetHanzi = "这家 老 饭馆 的 菜 味道 非常 正宗 。",
        targetPinyin = "Zhèjiā lǎo fànguǎn de cài wèidào fēicháng zhèngzōng .",
        wordChips = listOf("这家:Zhèjiā", "老:lǎo", "饭馆:fànguǎn", "的:de", "菜:cài", "味道:wèidào", "非常:fēicháng", "正宗:zhèngzōng", "。:."),
        correctAnswer = "这家,老,饭馆,的,菜,味道,非常,正宗,。",
        illustrationRes = 0,
        audioToSpeak = "这家老饭馆的菜味道非常正宗。"
    ),

    Exercise(
        id = "u88_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 尝尝 这 碗 牛肉面 的 味道 怎么样 ？",
        targetPinyin = "Nǐ chángchang zhè wǎn niúròumiàn de wèidào zěnmeyàng ?",
        targetTranslation = "Coba kamu cicipi bagaimana rasa semangkuk mie sapi ini?",
        correctAnswer = "Nǐ chángchang zhè wǎn niúròumiàn de wèidào zěnmeyàng ?\n你 尝尝 这 碗 牛肉面 的 味道 怎么样 ？",
        options = listOf(
            "Nǐ chángchang zhè wǎn niúròumiàn de wèidào zěnmeyàng ?\n你 尝尝 这 碗 牛肉面 的 味道 怎么样 ？",
            "Māma zài yángtái shàng zhòng le hěnduō piàoliang huā .\n妈妈 在 阳台 上 种 了 很多 漂亮 花 。",
            "Zuótiān xiàwǔ wǒ hé péngyou qù shūdiàn mǎi xīn cídiǎn .\n昨天 下午 我 和 朋友 去 书店 买 新 词典 。"
        ),
        audioToSpeak = "你尝尝这碗牛肉面的味道怎么样？"
    ),

    Exercise(
        id = "u88_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "味道",
        targetPinyin = "wèidào",
        targetTranslation = "rasa / aroma",
        correctAnswer = "rasa / aroma",
        audioToSpeak = "味道",
        pictureOptions = listOf(
            PictureOption("u88_s3_p2_opt7_1", "rasa / aroma", "", R.drawable.art_action_eat, true),
            PictureOption("u88_s3_p2_opt7_2", "ujian", "", R.drawable.art_edu_exam_test, false),
            PictureOption("u88_s3_p2_opt7_3", "bibi", "", R.drawable.art_rel_aunt, false),
            PictureOption("u88_s3_p2_opt7_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u88_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rasa / aroma",
        sentenceWithBlank = "味道 (________)",
        targetHanzi = "味道",
        targetPinyin = "wèidào",
        correctAnswer = "weidao",
        keyboardKeys = listOf("w", "e", "i", "d", "a", "o", "u", "n", "g", "b", "c", "h"),
        audioToSpeak = "味道"
    ),

    Exercise(
        id = "u88_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teh melati ini aromanya harum sekali dan rasanya manis menyegarkan.",
        targetHanzi = "这 壶 茉莉花茶 味道 清香 甘甜 。",
        targetPinyin = "Zhè hú mòlìhuāchá wèidào qīngxiāng gāntián .",
        wordChips = listOf("这:Zhè", "壶:hú", "茉莉花茶:mòlìhuāchá", "味道:wèidào", "清香:qīngxiāng", "甘甜:gāntián", "。:."),
        correctAnswer = "这,壶,茉莉花茶,味道,清香,甘甜,。",
        audioToSpeak = "这壶茉莉花茶味道清香甘甜。"
    ),

    Exercise(
        id = "u88_s3_p2_q10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u88_s3_p2_m10_1", "味", "wèi", "rasa khas"),
            MatchPairItem("u88_s3_p2_m10_2", "味道", "wèidào", "cita rasa"),
            MatchPairItem("u88_s3_p2_m10_3", "牛肉面", "niúròumiàn", "mie daging sapi"),
            MatchPairItem("u88_s3_p2_m10_4", "清香", "qīngxiāng", "harum lembut")
        )
    )
)
