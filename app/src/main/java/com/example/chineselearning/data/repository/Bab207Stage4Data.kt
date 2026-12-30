package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab207Stage4Part1Exercises = listOf(
    Exercise(
        id = "u207_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "学习时别看手机以免分散注意力",
        targetPinyin = "Xuéxí shí bié kàn shǒujī yǐmiǎn fēnsàn zhùyìlì",
        targetTranslation = "Saat belajar jangan lihat ponsel agar fokus tidak terpecah.",
        dialogueSpeakerText = "吃葡萄时要把葡萄籽吐出来",
        dialogueSpeakerPinyin = "Chī pútao shí yào bǎ pútao zǐ tǔ chūlái",
        dialogueBlankIsFirst = true,
        wordChips = listOf("学习:Xuéxí", "看:kàn", "分散:fēnsàn", "注意力:zhùyìlì", "时:shí", "别:bié", "以免:yǐmiǎn", "手机:shǒujī"),
        correctAnswer = "学习,时,别,看,手机,以免,分散,注意力",
        audioToSpeak = "学习时别看手机以免分散注意力"
    ),
    Exercise(
        id = "u207_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "吃葡萄时要把葡萄籽吐出来",
        targetPinyin = "Chī pútao shí yào bǎ pútao zǐ tǔ chūlái",
        targetTranslation = "Saat makan anggur bijinya harus dikeluarkan.",
        dialogueSpeakerText = "学习时别看手机以免分散注意力",
        dialogueSpeakerPinyin = "Xuéxí shí bié kàn shǒujī yǐmiǎn fēnsàn zhùyìlì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("吐:tǔ", "葡萄:pútao", "把:bǎ", "吃:Chī", "籽:zǐ", "葡萄:pútao", "时:shí", "要:yào", "出来:chūlái"),
        correctAnswer = "吃,葡萄,时,要,把,葡萄,籽,吐,出来",
        audioToSpeak = "吃葡萄时要把葡萄籽吐出来"
    ),
    Exercise(
        id = "u207_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "学习时别看手机以免分散注意力",
        targetPinyin = "Xuéxí shí bié kàn shǒujī yǐmiǎn fēnsàn zhùyìlì",
        targetTranslation = "Saat belajar jangan lihat ponsel agar fokus tidak terpecah.",
        sentenceWithBlank = "____ 时 别 看 手机 以免 分散 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("学习:Xuéxí", "注意力:zhùyìlì", "看:kàn", "分散:fēnsàn"),
        correctAnswer = "学习,注意力",
        audioToSpeak = "学习时别看手机以免分散注意力"
    ),
    Exercise(
        id = "u207_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "吃葡萄时要把葡萄籽吐出来",
        targetPinyin = "Chī pútao shí yào bǎ pútao zǐ tǔ chūlái",
        targetTranslation = "Saat makan anggur bijinya harus dikeluarkan.",
        sentenceWithBlank = "____ 葡萄 时 要 把 葡萄 籽 吐 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("吃:Chī", "出来:chūlái", "吐:tǔ", "葡萄:pútao"),
        correctAnswer = "吃,出来",
        audioToSpeak = "吃葡萄时要把葡萄籽吐出来"
    ),
    Exercise(
        id = "u207_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分散",
        targetPinyin = "fēnsàn",
        targetTranslation = "tersebar / mengalihkan",
        correctAnswer = "tersebar / mengalihkan",
        audioToSpeak = "分散",
        pictureOptions = listOf(
            PictureOption("u207_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u207_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u207_s4_p1_opt1_1", "tersebar / mengalihkan", "", R.drawable.art_time_clock, true),
            PictureOption("u207_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u207_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吐",
        targetPinyin = "tǔ",
        targetTranslation = "meludahkan / mengeluarkan",
        correctAnswer = "meludahkan / mengeluarkan",
        audioToSpeak = "吐",
        pictureOptions = listOf(
            PictureOption("u207_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u207_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u207_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u207_s4_p1_opt2_1", "meludahkan / mengeluarkan", "", R.drawable.art_body_mouth, true)
        )
    ),

    Exercise(
        id = "u207_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u207_s4_p1_m3_1", "分散", "fēnsàn", "tersebar / mengalihkan"),
            MatchPairItem("u207_s4_p1_m3_2", "吐", "tǔ", "meludahkan / mengeluarkan"),
            MatchPairItem("u207_s4_p1_m3_3", "吐", "tù", "muntah")
        )
    ),

    Exercise(
        id = "u207_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tersebar / mengalihkan",
        sentenceWithBlank = "分散 (________)",
        targetHanzi = "分散",
        targetPinyin = "fēnsàn",
        correctAnswer = "fensan",
        keyboardKeys = listOf("f", "e", "n", "s", "a", "i", "o", "u", "g", "h", "t", "l"),
        audioToSpeak = "分散"
    ),

    Exercise(
        id = "u207_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meludahkan / mengeluarkan",
        sentenceWithBlank = "吐 (________)",
        targetHanzi = "吐",
        targetPinyin = "tǔ",
        correctAnswer = "tu",
        keyboardKeys = listOf("t", "u", "a", "e", "i", "o", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "吐"
    ),

    Exercise(
        id = "u207_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "学习 时 别 看 手机 以免 分散 注意力",
        targetPinyin = "Xuéxí shí bié kàn shǒujī yǐmiǎn fēnsàn zhùyìlì",
        targetTranslation = "Saat belajar jangan lihat ponsel agar fokus tidak terpecah.",
        correctAnswer = "Saat belajar jangan lihat ponsel agar fokus tidak terpecah.",
        audioToSpeak = "学习时别看手机以免分散注意力",
        options = listOf(
            "Saat belajar jangan lihat ponsel agar fokus tidak terpecah.",
            "Setelah rapat bubar ayo kita makan bersama.",
            "Roti yang baru keluar oven memancarkan aroma menggoda.",
            "Hujan berhenti, awan gelap di langit perlahan bubar."
        )
    ),

    Exercise(
        id = "u207_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "吃 葡萄 时 要 把 葡萄 籽 吐 出来",
        targetPinyin = "Chī pútao shí yào bǎ pútao zǐ tǔ chūlái",
        targetTranslation = "Saat makan anggur bijinya harus dikeluarkan.",
        correctAnswer = "Saat makan anggur bijinya harus dikeluarkan.",
        illustrationRes = 0,
        audioToSpeak = "吃葡萄时要把葡萄籽吐出来",
        options = listOf(
            "Saat makan anggur bijinya harus dikeluarkan.",
            "Jangan meludah sembarangan, jagalah kebersihan umum.",
            "Kegagalan kali ini pukulan yang tidak kecil baginya.",
            "Teknologi baru meningkatkan efisiensi produksi secara drastis."
        )
    ),

    Exercise(
        id = "u207_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat belajar jangan lihat ponsel agar fokus tidak terpecah.",
        targetHanzi = "学习 时 别 看 手机 以免 分散 注意力",
        targetPinyin = "Xuéxí shí bié kàn shǒujī yǐmiǎn fēnsàn zhùyìlì",
        wordChips = listOf("学习:Xuéxí", "看:kàn", "分散:fēnsàn", "注意力:zhùyìlì", "时:shí", "别:bié", "以免:yǐmiǎn", "手机:shǒujī"),
        correctAnswer = "学习,时,别,看,手机,以免,分散,注意力",
        illustrationRes = 0,
        audioToSpeak = "学习时别看手机以免分散注意力"
    ),

    Exercise(
        id = "u207_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat makan anggur bijinya harus dikeluarkan.",
        targetHanzi = "吃 葡萄 时 要 把 葡萄 籽 吐 出来",
        targetPinyin = "Chī pútao shí yào bǎ pútao zǐ tǔ chūlái",
        wordChips = listOf("吐:tǔ", "葡萄:pútao", "把:bǎ", "吃:Chī", "籽:zǐ", "葡萄:pútao", "时:shí", "要:yào", "出来:chūlái"),
        correctAnswer = "吃,葡萄,时,要,把,葡萄,籽,吐,出来",
        audioToSpeak = "吃葡萄时要把葡萄籽吐出来"
    )
)

val bab207Stage4Part2Exercises = listOf(
    Exercise(
        id = "u207_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吐",
        targetPinyin = "tǔ",
        targetTranslation = "meludahkan / mengeluarkan",
        correctAnswer = "meludahkan / mengeluarkan",
        audioToSpeak = "吐",
        pictureOptions = listOf(
            PictureOption("u207_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u207_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u207_s4_p2_opt1_1", "meludahkan / mengeluarkan", "", R.drawable.art_body_mouth, true),
            PictureOption("u207_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u207_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吐",
        targetPinyin = "tù",
        targetTranslation = "muntah",
        correctAnswer = "muntah",
        audioToSpeak = "吐",
        pictureOptions = listOf(
            PictureOption("u207_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u207_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u207_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u207_s4_p2_opt2_1", "muntah", "", R.drawable.art_body_mouth, true)
        )
    ),

    Exercise(
        id = "u207_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分散",
        targetPinyin = "fēnsàn",
        targetTranslation = "tersebar / mengalihkan",
        correctAnswer = "tersebar / mengalihkan",
        audioToSpeak = "分散",
        pictureOptions = listOf(
            PictureOption("u207_s4_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u207_s4_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u207_s4_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u207_s4_p2_q3_pc1_opt4", "tersebar / mengalihkan", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u207_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u207_s4_p2_m3_1", "分散", "fēnsàn", "tersebar / mengalihkan"),
            MatchPairItem("u207_s4_p2_m3_2", "吐", "tǔ", "meludahkan / mengeluarkan"),
            MatchPairItem("u207_s4_p2_m3_3", "吐", "tù", "muntah")
        )
    ),

    Exercise(
        id = "u207_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meludahkan / mengeluarkan",
        sentenceWithBlank = "吐 (________)",
        targetHanzi = "吐",
        targetPinyin = "tǔ",
        correctAnswer = "tu",
        keyboardKeys = listOf("t", "u", "a", "e", "i", "o", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "吐"
    ),

    Exercise(
        id = "u207_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "muntah",
        sentenceWithBlank = "吐 (________)",
        targetHanzi = "吐",
        targetPinyin = "tù",
        correctAnswer = "tu",
        keyboardKeys = listOf("t", "u", "a", "e", "i", "o", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "吐"
    ),

    Exercise(
        id = "u207_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 坐 船 晕船 了 难受 得 想 吐",
        targetPinyin = "Tā zuò chuán yūnchuán le nánshòu de xiǎng tù",
        targetTranslation = "Dia mabuk laut di kapal, tidak nyaman sampai ingin muntah.",
        correctAnswer = "Dia mabuk laut di kapal, tidak nyaman sampai ingin muntah.",
        audioToSpeak = "他坐船晕船了难受得想吐",
        options = listOf(
            "Dia mabuk laut di kapal, tidak nyaman sampai ingin muntah.",
            "Roti yang baru keluar oven memancarkan aroma menggoda.",
            "Hujan berhenti, awan gelap di langit perlahan bubar.",
            "Saat belajar jangan lihat ponsel agar fokus tidak terpecah."
        )
    ),

    Exercise(
        id = "u207_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "不要 随地 吐 痰 要 爱护 公共 卫生",
        targetPinyin = "Búyào suídì tǔ tán yào àihù gōnggòng wèishēng",
        targetTranslation = "Jangan meludah sembarangan, jagalah kebersihan umum.",
        correctAnswer = "Jangan meludah sembarangan, jagalah kebersihan umum.",
        illustrationRes = 0,
        audioToSpeak = "不要随地吐痰要爱护公共卫生",
        options = listOf(
            "Jangan meludah sembarangan, jagalah kebersihan umum.",
            "Kegagalan kali ini pukulan yang tidak kecil baginya.",
            "Teknologi baru meningkatkan efisiensi produksi secara drastis.",
            "Kenyataannya justru berlawanan dengan dugaan semua orang."
        )
    ),

    Exercise(
        id = "u207_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia mabuk laut di kapal, tidak nyaman sampai ingin muntah.",
        targetHanzi = "他 坐 船 晕船 了 难受 得 想 吐",
        targetPinyin = "Tā zuò chuán yūnchuán le nánshòu de xiǎng tù",
        wordChips = listOf("了:le", "晕船:yūnchuán", "坐:zuò", "吐:tù", "难受:nánshòu", "船:chuán", "想:xiǎng", "他:Tā", "得:de"),
        correctAnswer = "他,坐,船,晕船,了,难受,得,想,吐",
        illustrationRes = 0,
        audioToSpeak = "他坐船晕船了难受得想吐"
    ),

    Exercise(
        id = "u207_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan meludah sembarangan, jagalah kebersihan umum.",
        targetHanzi = "不要 随地 吐 痰 要 爱护 公共 卫生",
        targetPinyin = "Búyào suídì tǔ tán yào àihù gōnggòng wèishēng",
        wordChips = listOf("爱护:àihù", "痰:tán", "卫生:wèishēng", "随地:suídì", "要:yào", "不要:Búyào", "公共:gōnggòng", "吐:tǔ"),
        correctAnswer = "不要,随地,吐,痰,要,爱护,公共,卫生",
        audioToSpeak = "不要随地吐痰要爱护公共卫生"
    )
)
