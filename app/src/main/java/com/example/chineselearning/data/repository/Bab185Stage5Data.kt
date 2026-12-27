package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab185Stage5Part1Exercises = listOf(
    Exercise(
        id = "u185_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "新型",
        targetPinyin = "xīnxíng",
        targetTranslation = "tipe baru / model baru",
        correctAnswer = "tipe baru / model baru",
        audioToSpeak = "新型",
        pictureOptions = listOf(
            PictureOption("u185_s5_p1_opt1_1", "tipe baru / model baru", "", R.drawable.art_digi_internet, true),
            PictureOption("u185_s5_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u185_s5_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u185_s5_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u185_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一旦",
        targetPinyin = "yídàn",
        targetTranslation = "begitu / sekali",
        correctAnswer = "begitu / sekali",
        audioToSpeak = "一旦",
        pictureOptions = listOf(
            PictureOption("u185_s5_p1_opt2_1", "begitu / sekali", "", R.drawable.art_cal_today, true),
            PictureOption("u185_s5_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u185_s5_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u185_s5_p1_opt2_4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u185_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u185_s5_p1_m3_1", "新型", "xīnxíng", "tipe baru / model baru"),
            MatchPairItem("u185_s5_p1_m3_2", "一旦", "yídàn", "begitu / sekali"),
            MatchPairItem("u185_s5_p1_m3_3", "一路", "yílù", "sepanjang jalan / searah"),
            MatchPairItem("u185_s5_p1_m3_4", "一路顺风", "yílùshùnfēng", "selamat jalan / semoga lancar")
        )
    ),

    Exercise(
        id = "u185_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tipe baru / model baru",
        sentenceWithBlank = "新型 (________)",
        targetHanzi = "新型",
        targetPinyin = "xīnxíng",
        correctAnswer = "xinxing",
        keyboardKeys = listOf("x", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "新型"
    ),

    Exercise(
        id = "u185_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "begitu / sekali",
        sentenceWithBlank = "一旦 (________)",
        targetHanzi = "一旦",
        targetPinyin = "yídàn",
        correctAnswer = "yidan",
        keyboardKeys = listOf("y", "i", "d", "a", "n", "e", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "一旦"
    ),

    Exercise(
        id = "u185_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "科学家 研发 出 了 一 种 新型 环保 电池 。",
        targetPinyin = "Kēxuéjiā yánfā chū le yì zhǒng xīnxíng huánbǎo diànchí .",
        targetTranslation = "Para ilmuwan berhasil mengembangkan sejenis baterai ramah lingkungan tipe baru.",
        correctAnswer = "Para ilmuwan berhasil mengembangkan sejenis baterai ramah lingkungan tipe baru.",
        audioToSpeak = "科学家研发出了一种新型环保电池。",
        options = listOf(
            "Para ilmuwan berhasil mengembangkan sejenis baterai ramah lingkungan tipe baru.",
            "Begitu sudah berjanji pada orang lain, harus ditepati.",
            "Sepanjang jalan kami mengobrol santai sambil melihat pemandangan.",
            "Semoga perjalananmu lancar dan selamat sampai tujuan!"
        )
    ),

    Exercise(
        id = "u185_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "机会 一旦 错过 ， 就 很难 再 遇到 同样 的 了 。",
        targetPinyin = "Jīhuì yídàn cuòguò , jiù hěnnán zài yùdào tóngyàng de le .",
        targetTranslation = "Kesempatan sekali terlewat, sulit sekali bertemu yang sama lagi.",
        correctAnswer = "Kesempatan sekali terlewat, sulit sekali bertemu yang sama lagi.",
        illustrationRes = 0,
        audioToSpeak = "机会一旦错过，就很难再遇到同样的了。",
        options = listOf(
            "Kesempatan sekali terlewat, sulit sekali bertemu yang sama lagi.",
            "Kereta tipe baru ini melaju lebih halus dan senyap.",
            "Terima kasih sudah menemani saya sepanjang jalan.",
            "Selamat jalan, kabari saya ya kalau sudah mendarat!"
        )
    ),

    Exercise(
        id = "u185_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bahan tipe baru ini ringan sekaligus kuat.",
        targetHanzi = "这种 新型 材料 又 轻便 又 结实 。",
        targetPinyin = "Zhèzhǒng xīnxíng cáiliào yòu qīngbiàn yòu jiēshi .",
        wordChips = listOf("这种:Zhèzhǒng", "新型:xīnxíng", "材料:cáiliào", "又:yòu", "轻便:qīngbiàn", "又:yòu", "结实:jiēshi", "。:."),
        correctAnswer = "这种,新型,材料,又,轻便,又,结实,。",
        illustrationRes = 0,
        audioToSpeak = "这种新型材料又轻便又结实。"
    ),

    Exercise(
        id = "u185_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rencana begitu sudah ditetapkan, semuanya harus menjalankannya sepenuh hati.",
        targetHanzi = "计划 一旦 确定 ， 大家 就 要 全力以赴 去 执行 。",
        targetPinyin = "Jìhuà yídàn quèdìng , dàjiā jiù yào quánlìyǐfù qù zhíxíng .",
        wordChips = listOf("计划:Jìhuà", "一旦:yídàn", "确定:quèdìng", "，:,", "大家:dàjiā", "就:jiù", "要:yào", "全力以赴:quánlìyǐfù", "去:qù", "执行:zhíxíng", "。:."),
        correctAnswer = "计划,一旦,确定,，,大家,就,要,全力以赴,去,执行,。",
        audioToSpeak = "计划一旦确定，大家就要全力以赴去执行。"
    ),

    Exercise(
        id = "u185_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah membentuk kebiasaan baik, begitu dipertahankan akan bermanfaat seumur hidup.",
        targetHanzi = "养成 好 习惯 后 ， 一旦 坚持 下来 就 会 受益 终生 。",
        targetPinyin = "Yǎngchéng hǎo xíguàn hòu , yídàn jiānchí xiàlái jiù huì shòuyì zhōngshēng .",
        wordChips = listOf("养成:Yǎngchéng", "好:hǎo", "习惯:xíguàn", "后:hòu", "，:,", "一旦:yídàn", "坚持:jiānchí", "下来:xiàlái", "就:jiù", "会:huì", "受益:shòuyì", "终生:zhōngshēng", "。:."),
        correctAnswer = "养成,好,习惯,后,，,一旦,坚持,下来,就,会,受益,终生,。",
        audioToSpeak = "养成好习惯后，一旦坚持下来就会受益终生。"
    )
)

val bab185Stage5Part2Exercises = listOf(
    Exercise(
        id = "u185_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一路",
        targetPinyin = "yílù",
        targetTranslation = "sepanjang jalan / searah",
        correctAnswer = "sepanjang jalan / searah",
        audioToSpeak = "一路",
        pictureOptions = listOf(
            PictureOption("u185_s5_p2_opt1_1", "sepanjang jalan / searah", "", R.drawable.art_pos_right, true),
            PictureOption("u185_s5_p2_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u185_s5_p2_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u185_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u185_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一路顺风",
        targetPinyin = "yílùshùnfēng",
        targetTranslation = "selamat jalan / semoga lancar",
        correctAnswer = "selamat jalan / semoga lancar",
        audioToSpeak = "一路顺风",
        pictureOptions = listOf(
            PictureOption("u185_s5_p2_opt2_1", "selamat jalan / semoga lancar", "", R.drawable.art_etq_bow, true),
            PictureOption("u185_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u185_s5_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u185_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u185_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u185_s5_p2_m3_1", "新型", "xīnxíng", "tipe baru / model baru"),
            MatchPairItem("u185_s5_p2_m3_2", "一旦", "yídàn", "begitu / sekali"),
            MatchPairItem("u185_s5_p2_m3_3", "一路", "yílù", "sepanjang jalan / searah"),
            MatchPairItem("u185_s5_p2_m3_4", "一路顺风", "yílùshùnfēng", "selamat jalan / semoga lancar")
        )
    ),

    Exercise(
        id = "u185_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepanjang jalan / searah",
        sentenceWithBlank = "一路 (________)",
        targetHanzi = "一路",
        targetPinyin = "yílù",
        correctAnswer = "yilu",
        keyboardKeys = listOf("y", "i", "l", "u", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "一路"
    ),

    Exercise(
        id = "u185_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "selamat jalan / semoga lancar",
        sentenceWithBlank = "一路顺风 (________)",
        targetHanzi = "一路顺风",
        targetPinyin = "yílùshùnfēng",
        correctAnswer = "yilushunfeng",
        keyboardKeys = listOf("y", "i", "l", "u", "s", "h", "n", "f", "e", "g", "a", "o"),
        audioToSpeak = "一路顺风"
    ),

    Exercise(
        id = "u185_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "从 机场 到 市区 ， 我们 一路 欣赏 了 美丽 的 夜景 。",
        targetPinyin = "Cóng jīchǎng dào shìqū , wǒmen yílù xīnshǎng le měilì de yèjǐng .",
        targetTranslation = "Dari bandara ke pusat kota, kami sepanjang jalan menikmati pemandangan malam yang indah.",
        correctAnswer = "Dari bandara ke pusat kota, kami sepanjang jalan menikmati pemandangan malam yang indah.",
        audioToSpeak = "从机场到市区，我们一路欣赏了美丽的夜景。",
        options = listOf(
            "Dari bandara ke pusat kota, kami sepanjang jalan menikmati pemandangan malam yang indah.",
            "Selamat jalan, semoga perjalanan dinasmu lancar!",
            "Ponsel model baru ini pengisian dayanya sangat cepat.",
            "Begitu hujan berhenti, kita langsung keluar."
        )
    ),

    Exercise(
        id = "u185_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "明天 你 就 要 出发 了 ， 祝 你 一路顺风 ！",
        targetPinyin = "Míngtiān nǐ jiù yào chūfā le , zhù nǐ yílùshùnfēng !",
        targetTranslation = "Besok kamu sudah mau berangkat, semoga perjalananmu lancar!",
        correctAnswer = "Besok kamu sudah mau berangkat, semoga perjalananmu lancar!",
        illustrationRes = 0,
        audioToSpeak = "明天你就要出发了，祝你一路顺风！",
        options = listOf(
            "Besok kamu sudah mau berangkat, semoga perjalananmu lancar!",
            "Sepanjang jalan menuju puncak gunung udaranya sangat sejuk.",
            "Mereka memperkenalkan metode pembayaran model baru.",
            "Sekali kamu mencoba makanan ini, pasti ketagihan."
        )
    ),

    Exercise(
        id = "u185_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kamu lelah menempuh perjalanan jauh, ayo duduk dan minum teh hangat.",
        targetHanzi = "你 一路 奔波 辛苦 了 ， 快 坐下 喝 口 热茶 吧 。",
        targetPinyin = "Nǐ yílù bēnbō xīnkǔ le , kuài zuòxià hē kǒu rèchá ba .",
        wordChips = listOf("你:Nǐ", "一路:yílù", "奔波:bēnbō", "辛苦:xīnkǔ", "了:le", "，:,", "快:kuài", "坐下:zuòxià", "喝:hē", "口:kǒu", "热茶:rèchá", "吧:ba", "。:."),
        correctAnswer = "你,一路,奔波,辛苦,了,，,快,坐下,喝,口,热茶,吧,。",
        illustrationRes = 0,
        audioToSpeak = "你一路奔波辛苦了，快坐下喝口热茶吧。"
    ),

    Exercise(
        id = "u185_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Selamat kamu menyelesaikan seluruh kursus HSK 5, semoga lancar ke depannya!",
        targetHanzi = "祝贺 你 完成 全部 HSK 五级 课程 ， 未来 一路顺风 ！",
        targetPinyin = "Zhùhè nǐ wánchéng quánbù HSK wǔjí kèchéng , wèilái yílùshùnfēng !",
        wordChips = listOf("祝贺:Zhùhè", "你:nǐ", "完成:wánchéng", "全部:quánbù", "HSK:HSK", "五级:wǔjí", "课程:kèchéng", "，:,", "未来:wèilái", "一路顺风:yílùshùnfēng", "！:!"),
        correctAnswer = "祝贺,你,完成,全部,HSK,五级,课程,，,未来,一路顺风,！",
        audioToSpeak = "祝贺你完成全部HSK五级课程，未来一路顺风！"
    ),

    Exercise(
        id = "u185_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teman-teman mengantar ke stasiun dan ramai-ramai mendoakannya selamat jalan.",
        targetHanzi = "朋友 们 到 车站 送行 ， 纷纷 祝 他 一路顺风 。",
        targetPinyin = "Péngyou men dào chēzhàn sòngxíng , fēnfēn zhù tā yílùshùnfēng .",
        wordChips = listOf("朋友:Péngyou", "们:men", "到:dào", "车站:chēzhàn", "送行:sòngxíng", "，:,", "纷纷:fēnfēn", "祝:zhù", "他:tā", "一路顺风:yílùshùnfēng", "。:."),
        correctAnswer = "朋友,们,到,车站,送行,，,纷纷,祝,他,一路顺风,。",
        audioToSpeak = "朋友们到车站送行，纷纷祝他一路顺风。"
    )
)
