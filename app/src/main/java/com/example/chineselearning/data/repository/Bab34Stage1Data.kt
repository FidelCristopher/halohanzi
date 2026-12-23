package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab34Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (蛋糕 -> kue bolu / tart)
    Exercise(
        id = "u34_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蛋糕",
        targetPinyin = "dàngāo",
        targetTranslation = "kue tart",
        correctAnswer = "kue tart",
        audioToSpeak = "蛋糕",
        pictureOptions = listOf(
            PictureOption("u34_s1_p1_opt1", "kue tart", "", R.drawable.art_food_cake, true),
            PictureOption("u34_s1_p1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u34_s1_p1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u34_s1_p1_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Teman-teman memesan kue ulang tahun besar.)
    Exercise(
        id = "u34_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teman-teman memesan sebuah kue ulang tahun besar untuknya.",
        targetHanzi = "朋友 们 为 他 定做 了 一 个 大 蛋糕 。",
        targetPinyin = "Péngyou men wèi tā dìngzuò le yí gè dà dàngāo .",
        wordChips = listOf("朋友:péngyou", "们:men", "为:wèi", "他:tā", "定做:dìngzuò", "了:le", "一:yí", "个:gè", "大:dà", "蛋糕:dàngāo", "。:."),
        correctAnswer = "朋友,们,为,他,定做,了,一,个,大,蛋糕,。",
        audioToSpeak = "朋友们为他定做了一个大蛋糕。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kue Tart & Kenyang)
    Exercise(
        id = "u34_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s1_p1_m1", "蛋糕", "dàngāo", "kue tart"),
            MatchPairItem("u34_s1_p1_m2", "饱", "bǎo", "kenyang"),
            MatchPairItem("u34_s1_p1_m3", "米饭", "mǐfàn", "nasi putih"),
            MatchPairItem("u34_s1_p1_m4", "今天", "jīntiān", "hari ini")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (kue tart -> dàngāo)
    Exercise(
        id = "u34_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kue tart",
        sentenceWithBlank = "蛋糕 (________)",
        targetHanzi = "蛋糕",
        targetPinyin = "dàngāo",
        correctAnswer = "dangao",
        keyboardKeys = listOf("d", "a", "n", "g", "o", "e", "i", "u", "b", "h", "j", "l"),
        audioToSpeak = "蛋糕"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u34_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Makan siang tiga mangkuk nasi, makan sangat kenyang.",
        targetHanzi = "今天 中午 吃 了 三 碗 米饭 ， 吃 得 很 饱 。",
        targetPinyin = "Jīntiān zhōngwǔ chī le sān wǎn mǐfàn , chī de hěn bǎo .",
        wordChips = listOf("今天:jīntiān", "中午:zhōngwǔ", "吃:chī", "了:le", "三:sān", "碗:wǎn", "米饭:mǐfàn", "，:,", "吃:chī", "得:de", "很:hěn", "饱:bǎo", "。:."),
        correctAnswer = "今天,中午,吃,了,三,碗,米饭,，,吃,得,很,饱,。",
        illustrationRes = 0,
        audioToSpeak = "今天中午吃了三碗米饭，吃得很饱。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u34_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 块 巧克力 蛋糕 的 味道 很 好吃 。",
        targetPinyin = "Zhè kuài qiǎokèlì dàngāo de wèidào hěn hǎochī .",
        targetTranslation = "Kue cokelat ini rasanya sangat enak.",
        correctAnswer = "Zhè kuài qiǎokèlì dàngāo de wèidào hěn hǎochī .\n这 块 巧克力 蛋糕 的 味道 很 好吃 。",
        options = listOf(
            "Zhè kuài qiǎokèlì dàngāo de wèidào hěn hǎochī .\n这 块 巧克力 蛋糕 的 味道 很 好吃 。",
            "Nà kuài shuǐguǒ dàngāo de wèidào yě hěn tián .\n那 块 水果 蛋糕 的 味道 也 很 甜 。",
            "Zhè wǎn rè niúròumiàn de wèidào hěn hǎohē .\n这 碗 热 牛肉面 的 味道 很 好喝 。"
        ),
        audioToSpeak = "这块巧克力蛋糕的味道很好吃。"
    ),

    // 7. Soal 7: Pilihan Gambar (饱 -> kenyang)
    Exercise(
        id = "u34_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饱",
        targetPinyin = "bǎo",
        targetTranslation = "kenyang",
        correctAnswer = "kenyang",
        audioToSpeak = "饱",
        pictureOptions = listOf(
            PictureOption("u34_s1_p1_opt7_1", "kenyang", "", R.drawable.ic_food_delicious, true),
            PictureOption("u34_s1_p1_opt7_2", "lapar", "", R.drawable.ic_food_want_to_eat, false),
            PictureOption("u34_s1_p1_opt7_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u34_s1_p1_opt7_4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (kenyang -> bǎo)
    Exercise(
        id = "u34_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kenyang",
        sentenceWithBlank = "饱 (________)",
        targetHanzi = "饱",
        targetPinyin = "bǎo",
        correctAnswer = "bao",
        keyboardKeys = listOf("b", "a", "o", "e", "i", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "饱"
    ),

    // 9. Soal 9: Susun Kalimat (Kami sudah kenyang, tidak bisa makan lagi.)
    Exercise(
        id = "u34_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami semua sudah makan kenyang, tidak bisa makan lagi.",
        targetHanzi = "我们 都 吃 饱 了 ， 吃 不 下 了 。",
        targetPinyin = "Wǒmen dōu chī bǎo le , chī bú xià le .",
        wordChips = listOf("我们:wǒmen", "都:dōu", "吃:chī", "饱:bǎo", "了:le", "，:,", "吃:chī", "不:bú", "下:xià", "了:le", "。:."),
        correctAnswer = "我们,都,吃,饱,了,，,吃,不,下,了,。",
        audioToSpeak = "我们都吃饱了，吃不下了。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kue & Kenyang)
    Exercise(
        id = "u34_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s1_p1_m10_1", "蛋糕", "dàngāo", "kue tart"),
            MatchPairItem("u34_s1_p1_m10_2", "饱", "bǎo", "kenyang"),
            MatchPairItem("u34_s1_p1_m10_3", "味道", "wèidào", "cita rasa"),
            MatchPairItem("u34_s1_p1_m10_4", "好吃", "hǎochī", "enak")
        )
    )
)

val bab34Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (渴 -> haus)
    Exercise(
        id = "u34_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "渴",
        targetPinyin = "kě",
        targetTranslation = "haus",
        correctAnswer = "haus",
        audioToSpeak = "渴",
        pictureOptions = listOf(
            PictureOption("u34_s1_p2_opt1", "haus", "", R.drawable.art_food_water, true),
            PictureOption("u34_s1_p2_opt2", "makan", "", R.drawable.art_action_eat, false),
            PictureOption("u34_s1_p2_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u34_s1_p2_opt4", "anak", "", R.drawable.art_child_boy, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Setelah lari sangat haus, ingin minum air.)
    Exercise(
        id = "u34_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah berlari sangat haus, ingin minum segelas besar air.",
        targetHanzi = "跑步 之后 很 渴 ， 想 喝 一 大 杯 水 。",
        targetPinyin = "Pǎobù zhīhòu hěn kě , xiǎng hē yí dà bēi shuǐ .",
        wordChips = listOf("跑步:pǎobù", "之后:zhīhòu", "很:hěn", "渴:kě", "，:,", "想:xiǎng", "喝:hē", "一:yí", "大:dà", "杯:bēi", "水:shuǐ", "。:."),
        correctAnswer = "跑步,之后,很,渴,，,想,喝,一,大,杯,水,。",
        audioToSpeak = "跑步之后很渴，想喝一大杯水。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Haus & Lapar)
    Exercise(
        id = "u34_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s1_p2_m1", "渴", "kě", "haus"),
            MatchPairItem("u34_s1_p2_m2", "饿", "è", "lapar"),
            MatchPairItem("u34_s1_p2_m3", "喝水", "hēshuǐ", "minum air"),
            MatchPairItem("u34_s1_p2_m4", "吃饭", "chīfàn", "makan nasi")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (haus -> kě)
    Exercise(
        id = "u34_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "haus",
        sentenceWithBlank = "渴 (________)",
        targetHanzi = "渴",
        targetPinyin = "kě",
        correctAnswer = "ke",
        keyboardKeys = listOf("k", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "渴"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u34_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seharian tidak makan, perut sudah lapar sekali.",
        targetHanzi = "忙 了 一整天 没 吃 东西 ， 肚子 饿 了 。",
        targetPinyin = "Máng le yìzhěngtiān méi chī dōngxi , dùzi è le .",
        wordChips = listOf("忙:máng", "了:le", "一整天:yìzhěngtiān", "没:méi", "吃:chī", "东西:dōngxi", "，:,", "肚子:dùzi", "饿:è", "了:le", "。:."),
        correctAnswer = "忙,了,一整天,没,吃,东西,，,肚子,饿,了,。",
        illustrationRes = 0,
        audioToSpeak = "忙了一整天没吃东西，肚子饿了。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u34_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "走 了 一 下午 ， 我 又 渴 又 饿 。",
        targetPinyin = "Zǒu le yí xiàwǔ , wǒ yòu kě yòu è .",
        targetTranslation = "Berjalan sepanjang sore, saya merasa haus sekaligus lapar.",
        correctAnswer = "Zǒu le yí xiàwǔ , wǒ yòu kě yòu è .\n走 了 一 下午 ， 我 又 渴 又 饿 。",
        options = listOf(
            "Zǒu le yí xiàwǔ , wǒ yòu kě yòu è .\n走 了 一 下午 ， 我 又 渴 又 饿 。",
            "Yóu le yí shàngwǔ , tā yòu lèi yòu kùn .\n游 了 一 上午 ， 他 又 累 又 困 。",
            "Pǎo le yì zhěngtiān , tā húnshēn dōu méiyǒu lìqi .\n跑 了 一 整天 ， 他 浑身 都 没有 力气 。"
        ),
        audioToSpeak = "走了一下午，我又渴又饿。"
    ),

    // 7. Soal 7: Pilihan Gambar (饿 -> lapar)
    Exercise(
        id = "u34_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饿",
        targetPinyin = "è",
        targetTranslation = "lapar",
        correctAnswer = "lapar",
        audioToSpeak = "饿",
        pictureOptions = listOf(
            PictureOption("u34_s1_p2_opt7_1", "lapar", "", R.drawable.ic_food_want_to_eat, true),
            PictureOption("u34_s1_p2_opt7_2", "minum", "", R.drawable.art_action_drink, false),
            PictureOption("u34_s1_p2_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u34_s1_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (lapar -> è)
    Exercise(
        id = "u34_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lapar",
        sentenceWithBlank = "饿 (________)",
        targetHanzi = "饿",
        targetPinyin = "è",
        correctAnswer = "e",
        keyboardKeys = listOf("e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "饿"
    ),

    // 9. Soal 9: Susun Kalimat (Kalau kamu lapar, di meja ada roti.)
    Exercise(
        id = "u34_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika kamu lapar, di atas meja ada roti dan apel.",
        targetHanzi = "如果 你 饿 了 ， 桌 上 有 面包 和 苹果 。",
        targetPinyin = "Rúguǒ nǐ è le , zhuō shang yǒu miànbāo hé píngguǒ .",
        wordChips = listOf("如果:rúguǒ", "你:nǐ", "饿:è", "了:le", "，:,", "桌:zhuō", "上:shang", "有:yǒu", "面包:miànbāo", "和:hé", "苹果:píngguǒ", "。:."),
        correctAnswer = "如果,你,饿,了,，,桌,上,有,面包,和,苹果,。",
        audioToSpeak = "如果你饿了，桌上有面包和苹果。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Haus & Lapar)
    Exercise(
        id = "u34_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s1_p2_m10_1", "渴", "kě", "haus"),
            MatchPairItem("u34_s1_p2_m10_2", "饿", "è", "lapar"),
            MatchPairItem("u34_s1_p2_m10_3", "面包", "miànbāo", "roti"),
            MatchPairItem("u34_s1_p2_m10_4", "苹果", "píngguǒ", "apel")
        )
    )
)
