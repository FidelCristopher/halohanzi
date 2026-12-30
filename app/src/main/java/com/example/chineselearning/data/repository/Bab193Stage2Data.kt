package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab193Stage2Part1Exercises = listOf(
    Exercise(
        id = "u193_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "面试时要做简短的自我介绍",
        targetPinyin = "Miànshì shí yào zuò jiǎnduǎn de zìwǒ jièshào",
        targetTranslation = "Saat wawancara harus melakukan perkenalan diri singkat.",
        dialogueSpeakerText = "现在机场都有自助值机设备",
        dialogueSpeakerPinyin = "Xiànzài jīchǎng dōu yǒu zìzhù zhíjī shèbèi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("要:yào", "做:zuò", "的:de", "时:shí", "介绍:jièshào", "简短:jiǎnduǎn", "面试:Miànshì", "自我:zìwǒ"),
        correctAnswer = "面试,时,要,做,简短,的,自我,介绍",
        audioToSpeak = "面试时要做简短的自我介绍"
    ),
    Exercise(
        id = "u193_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现在机场都有自助值机设备",
        targetPinyin = "Xiànzài jīchǎng dōu yǒu zìzhù zhíjī shèbèi",
        targetTranslation = "Sekarang bandara semua punya mesin check-in mandiri.",
        dialogueSpeakerText = "面试时要做简短的自我介绍",
        dialogueSpeakerPinyin = "Miànshì shí yào zuò jiǎnduǎn de zìwǒ jièshào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("设备:shèbèi", "机场:jīchǎng", "值机:zhíjī", "都:dōu", "有:yǒu", "自助:zìzhù", "现在:Xiànzài"),
        correctAnswer = "现在,机场,都,有,自助,值机,设备",
        audioToSpeak = "现在机场都有自助值机设备"
    ),
    Exercise(
        id = "u193_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "面试时要做简短的自我介绍",
        targetPinyin = "Miànshì shí yào zuò jiǎnduǎn de zìwǒ jièshào",
        targetTranslation = "Saat wawancara harus melakukan perkenalan diri singkat.",
        sentenceWithBlank = "____ 时 要 做 简短 的 自我 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("面试:Miànshì", "介绍:jièshào", "要:yào", "做:zuò"),
        correctAnswer = "面试,介绍",
        audioToSpeak = "面试时要做简短的自我介绍"
    ),
    Exercise(
        id = "u193_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现在机场都有自助值机设备",
        targetPinyin = "Xiànzài jīchǎng dōu yǒu zìzhù zhíjī shèbèi",
        targetTranslation = "Sekarang bandara semua punya mesin check-in mandiri.",
        sentenceWithBlank = "____ 机场 都 有 自助 值机 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现在:Xiànzài", "设备:shèbèi", "机场:jīchǎng", "值机:zhíjī"),
        correctAnswer = "现在,设备",
        audioToSpeak = "现在机场都有自助值机设备"
    ),
    Exercise(
        id = "u193_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自我",
        targetPinyin = "zìwǒ",
        targetTranslation = "diri sendiri / ego",
        correctAnswer = "diri sendiri / ego",
        audioToSpeak = "自我",
        pictureOptions = listOf(
            PictureOption("u193_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u193_s2_p1_opt1_1", "diri sendiri / ego", "", R.drawable.art_person_single, true),
            PictureOption("u193_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u193_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u193_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自助",
        targetPinyin = "zìzhù",
        targetTranslation = "swalayan / mandiri",
        correctAnswer = "swalayan / mandiri",
        audioToSpeak = "自助",
        pictureOptions = listOf(
            PictureOption("u193_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u193_s2_p1_opt2_1", "swalayan / mandiri", "", R.drawable.art_person_single, true),
            PictureOption("u193_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u193_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u193_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摆脱",
        targetPinyin = "bǎituō",
        targetTranslation = "melepaskan diri dari",
        correctAnswer = "melepaskan diri dari",
        audioToSpeak = "摆脱",
        pictureOptions = listOf(
            PictureOption("u193_s2_p1_q3_pc1_opt4", "melepaskan diri dari", "", R.drawable.art_fam_table, true),
            PictureOption("u193_s2_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u193_s2_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u193_s2_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u193_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u193_s2_p1_m3_1", "自我", "zìwǒ", "diri sendiri / ego"),
            MatchPairItem("u193_s2_p1_m3_2", "自助", "zìzhù", "swalayan / mandiri"),
            MatchPairItem("u193_s2_p1_m3_3", "摆脱", "bǎituō", "melepaskan diri dari")
        )
    ),

    Exercise(
        id = "u193_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "diri sendiri / ego",
        sentenceWithBlank = "自我 (________)",
        targetHanzi = "自我",
        targetPinyin = "zìwǒ",
        correctAnswer = "ziwo",
        keyboardKeys = listOf("z", "i", "w", "o", "a", "e", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "自我"
    ),

    Exercise(
        id = "u193_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "swalayan / mandiri",
        sentenceWithBlank = "自助 (________)",
        targetHanzi = "自助",
        targetPinyin = "zìzhù",
        correctAnswer = "zizhu",
        keyboardKeys = listOf("z", "i", "h", "u", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "自助"
    ),

    Exercise(
        id = "u193_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "面试 时 要 做 简短 的 自我 介绍",
        targetPinyin = "Miànshì shí yào zuò jiǎnduǎn de zìwǒ jièshào",
        targetTranslation = "Saat wawancara harus melakukan perkenalan diri singkat.",
        correctAnswer = "Saat wawancara harus melakukan perkenalan diri singkat.",
        audioToSpeak = "面试时要做简短的自我介绍",
        options = listOf(
            "Saat wawancara harus melakukan perkenalan diri singkat.",
            "Dia bertekad melepaskan diri dari kebiasaan buruk begadang.",
            "Malam ini ayo kita makan prasmanan seafood.",
            "Udara taman di pagi hari sangat segar."
        )
    ),

    Exercise(
        id = "u193_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "现在 机场 都 有 自助 值机 设备",
        targetPinyin = "Xiànzài jīchǎng dōu yǒu zìzhù zhíjī shèbèi",
        targetTranslation = "Sekarang bandara semua punya mesin check-in mandiri.",
        correctAnswer = "Sekarang bandara semua punya mesin check-in mandiri.",
        illustrationRes = 0,
        audioToSpeak = "现在机场都有自助值机设备",
        options = listOf(
            "Sekarang bandara semua punya mesin check-in mandiri.",
            "Selama sakit pola makan sebaiknya seringan mungkin.",
            "Minum secangkir kopi membuat pikiranku jauh lebih jernih.",
            "Lari pagi adalah kebiasaan yang ia tekuni sepuluh tahun."
        )
    ),

    Exercise(
        id = "u193_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat wawancara harus melakukan perkenalan diri singkat.",
        targetHanzi = "面试 时 要 做 简短 的 自我 介绍",
        targetPinyin = "Miànshì shí yào zuò jiǎnduǎn de zìwǒ jièshào",
        wordChips = listOf("要:yào", "做:zuò", "的:de", "时:shí", "介绍:jièshào", "简短:jiǎnduǎn", "面试:Miànshì", "自我:zìwǒ"),
        correctAnswer = "面试,时,要,做,简短,的,自我,介绍",
        illustrationRes = 0,
        audioToSpeak = "面试时要做简短的自我介绍"
    ),

    Exercise(
        id = "u193_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sekarang bandara semua punya mesin check-in mandiri.",
        targetHanzi = "现在 机场 都 有 自助 值机 设备",
        targetPinyin = "Xiànzài jīchǎng dōu yǒu zìzhù zhíjī shèbèi",
        wordChips = listOf("设备:shèbèi", "机场:jīchǎng", "值机:zhíjī", "都:dōu", "有:yǒu", "自助:zìzhù", "现在:Xiànzài"),
        correctAnswer = "现在,机场,都,有,自助,值机,设备",
        audioToSpeak = "现在机场都有自助值机设备"
    )
)

val bab193Stage2Part2Exercises = listOf(
    Exercise(
        id = "u193_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自助",
        targetPinyin = "zìzhù",
        targetTranslation = "swalayan / mandiri",
        correctAnswer = "swalayan / mandiri",
        audioToSpeak = "自助",
        pictureOptions = listOf(
            PictureOption("u193_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u193_s2_p2_opt1_1", "swalayan / mandiri", "", R.drawable.art_person_single, true),
            PictureOption("u193_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u193_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u193_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "摆脱",
        targetPinyin = "bǎituō",
        targetTranslation = "melepaskan diri dari",
        correctAnswer = "melepaskan diri dari",
        audioToSpeak = "摆脱",
        pictureOptions = listOf(
            PictureOption("u193_s2_p2_opt2_1", "melepaskan diri dari", "", R.drawable.art_fam_table, true),
            PictureOption("u193_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u193_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u193_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u193_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "自我",
        targetPinyin = "zìwǒ",
        targetTranslation = "diri sendiri / ego",
        correctAnswer = "diri sendiri / ego",
        audioToSpeak = "自我",
        pictureOptions = listOf(
            PictureOption("u193_s2_p2_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u193_s2_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u193_s2_p2_q3_pc1_opt3", "diri sendiri / ego", "", R.drawable.art_person_single, true),
            PictureOption("u193_s2_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u193_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u193_s2_p2_m3_1", "自我", "zìwǒ", "diri sendiri / ego"),
            MatchPairItem("u193_s2_p2_m3_2", "自助", "zìzhù", "swalayan / mandiri"),
            MatchPairItem("u193_s2_p2_m3_3", "摆脱", "bǎituō", "melepaskan diri dari")
        )
    ),

    Exercise(
        id = "u193_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "swalayan / mandiri",
        sentenceWithBlank = "自助 (________)",
        targetHanzi = "自助",
        targetPinyin = "zìzhù",
        correctAnswer = "zizhu",
        keyboardKeys = listOf("z", "i", "h", "u", "a", "e", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "自助"
    ),

    Exercise(
        id = "u193_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melepaskan diri dari",
        sentenceWithBlank = "摆脱 (________)",
        targetHanzi = "摆脱",
        targetPinyin = "bǎituō",
        correctAnswer = "baituo",
        keyboardKeys = listOf("b", "a", "i", "t", "u", "o", "e", "n", "g", "h", "s", "l"),
        audioToSpeak = "摆脱"
    ),

    Exercise(
        id = "u193_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 决心 摆脱 熬夜 的 坏 习惯",
        targetPinyin = "Tā juéxīn bǎituō áoyè de huài xíguàn",
        targetTranslation = "Dia bertekad melepaskan diri dari kebiasaan buruk begadang.",
        correctAnswer = "Dia bertekad melepaskan diri dari kebiasaan buruk begadang.",
        audioToSpeak = "他决心摆脱熬夜的坏习惯",
        options = listOf(
            "Dia bertekad melepaskan diri dari kebiasaan buruk begadang.",
            "Malam ini ayo kita makan prasmanan seafood.",
            "Udara taman di pagi hari sangat segar.",
            "Selama sakit pola makan sebaiknya seringan mungkin."
        )
    ),

    Exercise(
        id = "u193_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "晚上 我们 去 吃 海鲜 自助 餐 吧",
        targetPinyin = "Wǎnshang wǒmen qù chī hǎixiān zìzhù cān ba",
        targetTranslation = "Malam ini ayo kita makan prasmanan seafood.",
        correctAnswer = "Malam ini ayo kita makan prasmanan seafood.",
        illustrationRes = 0,
        audioToSpeak = "晚上我们去吃海鲜自助餐吧",
        options = listOf(
            "Malam ini ayo kita makan prasmanan seafood.",
            "Minum secangkir kopi membuat pikiranku jauh lebih jernih.",
            "Lari pagi adalah kebiasaan yang ia tekuni sepuluh tahun.",
            "Mendengar kabar ini hati semua orang terasa berat."
        )
    ),

    Exercise(
        id = "u193_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia bertekad melepaskan diri dari kebiasaan buruk begadang.",
        targetHanzi = "他 决心 摆脱 熬夜 的 坏 习惯",
        targetPinyin = "Tā juéxīn bǎituō áoyè de huài xíguàn",
        wordChips = listOf("他:Tā", "熬夜:áoyè", "的:de", "决心:juéxīn", "坏:huài", "摆脱:bǎituō", "习惯:xíguàn"),
        correctAnswer = "他,决心,摆脱,熬夜,的,坏,习惯",
        illustrationRes = 0,
        audioToSpeak = "他决心摆脱熬夜的坏习惯"
    ),

    Exercise(
        id = "u193_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam ini ayo kita makan prasmanan seafood.",
        targetHanzi = "晚上 我们 去 吃 海鲜 自助 餐 吧",
        targetPinyin = "Wǎnshang wǒmen qù chī hǎixiān zìzhù cān ba",
        wordChips = listOf("去:qù", "我们:wǒmen", "晚上:Wǎnshang", "海鲜:hǎixiān", "餐:cān", "吃:chī", "吧:ba", "自助:zìzhù"),
        correctAnswer = "晚上,我们,去,吃,海鲜,自助,餐,吧",
        audioToSpeak = "晚上我们去吃海鲜自助餐吧"
    )
)
