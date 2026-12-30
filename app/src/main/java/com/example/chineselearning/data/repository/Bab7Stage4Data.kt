package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 7 - Stage 4: Memasak, Bakpao & Pangsit
 * Kosakata: 做饭 (zuò fàn), 包子 (bāozi), 饺子 (jiǎozi)
 */

val bab7Stage4Part1Exercises = listOf(
    Exercise(
        id = "u7_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "爸爸很会做饭",
        targetPinyin = "Bàba hěn huì zuòfàn",
        targetTranslation = "Ayah sangat pandai memasak.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "会:huì", "爸爸:Bàba", "做饭:zuòfàn"),
        correctAnswer = "爸爸,很,会,做饭",
        audioToSpeak = "爸爸很会做饭。"
    ),
    Exercise(
        id = "u7_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早饭吃两个包子",
        targetPinyin = "Zǎofàn chī liǎng gè bāozi",
        targetTranslation = "Sarapan makan dua buah bakpao.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("早饭:Zǎofàn", "吃:chī", "包子:bāozi", "两:liǎng", "个:gè"),
        correctAnswer = "早饭,吃,两,个,包子",
        audioToSpeak = "早饭吃两个包子。"
    ),
    Exercise(
        id = "u7_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "爸爸很会做饭",
        targetPinyin = "Bàba hěn huì zuòfàn",
        targetTranslation = "Ayah sangat pandai memasak.",
        sentenceWithBlank = "____ 很 会 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("爸爸:Bàba", "做饭:zuòfàn", "很:hěn", "会:huì"),
        correctAnswer = "爸爸,做饭",
        audioToSpeak = "爸爸很会做饭。"
    ),
    Exercise(
        id = "u7_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早饭吃两个包子",
        targetPinyin = "Zǎofàn chī liǎng gè bāozi",
        targetTranslation = "Sarapan makan dua buah bakpao.",
        sentenceWithBlank = "____ 吃 两 个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早饭:Zǎofàn", "包子:bāozi", "吃:chī", "两:liǎng"),
        correctAnswer = "早饭,包子",
        audioToSpeak = "早饭吃两个包子。"
    ),
    Exercise(
        id = "u7_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "做饭",
        targetPinyin = "zuò fàn",
        targetTranslation = "memasak",
        correctAnswer = "memasak",
        audioToSpeak = "做饭",
        pictureOptions = listOf(
            PictureOption("u7_s4_p1_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u7_s4_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u7_s4_p1_p1_1", "memasak", "", R.drawable.art_food_chinese_cuisine, true),
            PictureOption("u7_s4_p1_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u7_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "包子",
        targetPinyin = "bāozi",
        targetTranslation = "bakpao",
        correctAnswer = "bakpao",
        audioToSpeak = "包子",
        pictureOptions = listOf(
            PictureOption("u7_s4_p1_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u7_s4_p1_p2_1", "bakpao", "", R.drawable.art_food_chinese_cuisine, true),
            PictureOption("u7_s4_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u7_s4_p1_p2_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u7_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吃",
        targetPinyin = "chī",
        targetTranslation = "makan",
        correctAnswer = "makan",
        audioToSpeak = "吃",
        pictureOptions = listOf(
            PictureOption("u7_s4_p1_q3_pc1_opt4", "makan", "", R.drawable.art_action_eat, true),
            PictureOption("u7_s4_p1_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u7_s4_p1_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u7_s4_p1_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u7_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喝",
        targetPinyin = "hē",
        targetTranslation = "minum",
        correctAnswer = "minum",
        audioToSpeak = "喝",
        pictureOptions = listOf(
            PictureOption("u7_s4_p1_q3_pc2_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u7_s4_p1_q3_pc2_opt1", "minum", "", R.drawable.art_action_drink, true),
            PictureOption("u7_s4_p1_q3_pc2_opt2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u7_s4_p1_q3_pc2_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u7_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u7_s4_p1_q3_1", "做饭", "zuò fàn", "memasak"),
            MatchPairItem("u7_s4_p1_q3_2", "包子", "bāozi", "bakpao"),
            MatchPairItem("u7_s4_p1_q3_3", "吃", "chī", "makan"),
            MatchPairItem("u7_s4_p1_q3_4", "喝", "hē", "minum")
        )
    ),
    Exercise(
        id = "u7_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memasak",
        sentenceWithBlank = "做饭 (________)",
        targetHanzi = "做饭",
        targetPinyin = "zuò fàn",
        correctAnswer = "zuofan",
        keyboardKeys = listOf("z", "u", "o", "f", "a", "n", "e", "i", "b", "d", "g", "h"),
        audioToSpeak = "做饭"
    ),
    Exercise(
        id = "u7_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bakpao",
        sentenceWithBlank = "包子 (________)",
        targetHanzi = "包子",
        targetPinyin = "bāozi",
        correctAnswer = "baozi",
        keyboardKeys = listOf("b", "a", "o", "z", "i", "e", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "包子"
    ),
    Exercise(
        id = "u7_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 很 会 做饭",
        targetPinyin = "Bàba hěn huì zuòfàn",
        targetTranslation = "Ayah sangat pandai memasak.",
        options = listOf(
            "Ayah sangat pandai memasak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ayah sangat pandai memasak.",
        audioToSpeak = "爸爸很会做饭。"
    ),
    Exercise(
        id = "u7_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "早饭 吃 两 个 包子",
        targetPinyin = "Zǎofàn chī liǎng gè bāozi",
        targetTranslation = "Sarapan makan dua buah bakpao.",
        options = listOf(
            "Sarapan makan dua buah bakpao.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sarapan makan dua buah bakpao.",
        audioToSpeak = "早饭吃两个包子。"
    ),
    Exercise(
        id = "u7_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "爸爸 很 会 做饭",
        targetPinyin = "Bàba hěn huì zuòfàn",
        targetTranslation = "Ayah sangat pandai memasak.",
        sentenceWithBlank = "Ayah sangat pandai ________.",
        options = listOf("memasak", "minum", "makan", "air"),
        correctAnswer = "memasak",
        audioToSpeak = "爸爸很会做饭。"
    ),
    Exercise(
        id = "u7_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah sangat pandai memasak.",
        targetHanzi = "爸爸 很 会 做饭",
        targetPinyin = "Bàba hěn huì zuòfàn",
        wordChips = listOf("很:hěn", "会:huì", "爸爸:Bàba", "做饭:zuòfàn"),
        correctAnswer = "爸爸,很,会,做饭",
        illustrationRes = 0,
        audioToSpeak = "爸爸很会做饭。"
    ),
    Exercise(
        id = "u7_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sarapan makan dua buah bakpao.",
        targetHanzi = "早饭 吃 两 个 包子",
        targetPinyin = "Zǎofàn chī liǎng gè bāozi",
        wordChips = listOf("早饭:Zǎofàn", "吃:chī", "包子:bāozi", "两:liǎng", "个:gè"),
        correctAnswer = "早饭,吃,两,个,包子",
        audioToSpeak = "早饭吃两个包子。"
    )
)

val bab7Stage4Part2Exercises = listOf(
    Exercise(
        id = "u7_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "包子",
        targetPinyin = "bāozi",
        targetTranslation = "bakpao",
        correctAnswer = "bakpao",
        audioToSpeak = "包子",
        pictureOptions = listOf(
            PictureOption("u7_s4_p2_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u7_s4_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u7_s4_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u7_s4_p2_p1_1", "bakpao", "", R.drawable.art_food_chinese_cuisine, true)
        )
    ),
    Exercise(
        id = "u7_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饺子",
        targetPinyin = "jiǎozi",
        targetTranslation = "pangsit / jiaozi",
        correctAnswer = "pangsit / jiaozi",
        audioToSpeak = "饺子",
        pictureOptions = listOf(
            PictureOption("u7_s4_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u7_s4_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u7_s4_p2_p2_1", "pangsit / jiaozi", "", R.drawable.art_food_chinese_cuisine, true),
            PictureOption("u7_s4_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u7_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "吃",
        targetPinyin = "chī",
        targetTranslation = "makan",
        correctAnswer = "makan",
        audioToSpeak = "吃",
        pictureOptions = listOf(
            PictureOption("u7_s4_p2_q3_pc1_opt3", "makan", "", R.drawable.art_action_eat, true),
            PictureOption("u7_s4_p2_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u7_s4_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u7_s4_p2_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u7_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喝",
        targetPinyin = "hē",
        targetTranslation = "minum",
        correctAnswer = "minum",
        audioToSpeak = "喝",
        pictureOptions = listOf(
            PictureOption("u7_s4_p2_q3_pc2_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u7_s4_p2_q3_pc2_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u7_s4_p2_q3_pc2_opt1", "minum", "", R.drawable.art_action_drink, true),
            PictureOption("u7_s4_p2_q3_pc2_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u7_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u7_s4_p2_q3_1", "包子", "bāozi", "bakpao"),
            MatchPairItem("u7_s4_p2_q3_2", "饺子", "jiǎozi", "pangsit / jiaozi"),
            MatchPairItem("u7_s4_p2_q3_3", "吃", "chī", "makan"),
            MatchPairItem("u7_s4_p2_q3_4", "喝", "hē", "minum")
        )
    ),
    Exercise(
        id = "u7_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bakpao",
        sentenceWithBlank = "包子 (________)",
        targetHanzi = "包子",
        targetPinyin = "bāozi",
        correctAnswer = "baozi",
        keyboardKeys = listOf("b", "a", "o", "z", "i", "e", "u", "d", "g", "h", "j", "l"),
        audioToSpeak = "包子"
    ),
    Exercise(
        id = "u7_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pangsit / jiaozi",
        sentenceWithBlank = "饺子 (________)",
        targetHanzi = "饺子",
        targetPinyin = "jiǎozi",
        correctAnswer = "jiaozi",
        keyboardKeys = listOf("j", "i", "a", "o", "z", "e", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "饺子"
    ),
    Exercise(
        id = "u7_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "过年时 全家 一起包 饺子 很 热闹",
        targetPinyin = "Guòniánshí quánjiā yìqǐbāo jiǎozi hěn rènao",
        targetTranslation = "Saat Imlek seluruh keluarga membuat pangsit bersama sangat meriah.",
        options = listOf(
            "Saat Imlek seluruh keluarga membuat pangsit bersama sangat meriah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat Imlek seluruh keluarga membuat pangsit bersama sangat meriah.",
        audioToSpeak = "过年时全家一起包饺子很热闹。"
    ),
    Exercise(
        id = "u7_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我 自己 在家 做饭 吃",
        targetPinyin = "Zhōumò wǒ zìjǐ zàijiā zuòfàn chī",
        targetTranslation = "Akhir pekan saya memasak sendiri di rumah.",
        options = listOf(
            "Akhir pekan saya memasak sendiri di rumah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan saya memasak sendiri di rumah.",
        audioToSpeak = "周末我自己在家做饭吃。"
    ),
    Exercise(
        id = "u7_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "过年时 全家 一起包 饺子 很 热闹",
        targetPinyin = "Guòniánshí quánjiā yìqǐbāo jiǎozi hěn rènao",
        targetTranslation = "Saat Imlek seluruh keluarga membuat pangsit bersama sangat meriah.",
        sentenceWithBlank = "Arti dari 「包子」 adalah ________.",
        options = listOf("minum", "makan", "air", "bakpao"),
        correctAnswer = "bakpao",
        audioToSpeak = "过年时全家一起包饺子很热闹。"
    ),
    Exercise(
        id = "u7_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat Imlek seluruh keluarga membuat pangsit bersama sangat meriah.",
        targetHanzi = "过年时 全家 一起包 饺子 很 热闹",
        targetPinyin = "Guòniánshí quánjiā yìqǐbāo jiǎozi hěn rènao",
        wordChips = listOf("全家:quánjiā", "很:hěn", "饺子:jiǎozi", "过年时:Guòniánshí", "热闹:rènao", "一起包:yìqǐbāo"),
        correctAnswer = "过年时,全家,一起包,饺子,很,热闹",
        illustrationRes = 0,
        audioToSpeak = "过年时全家一起包饺子很热闹。"
    ),
    Exercise(
        id = "u7_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir pekan saya memasak sendiri di rumah.",
        targetHanzi = "周末 我 自己 在家 做饭 吃",
        targetPinyin = "Zhōumò wǒ zìjǐ zàijiā zuòfàn chī",
        wordChips = listOf("做饭:zuòfàn", "吃:chī", "周末:Zhōumò", "我:wǒ", "在家:zàijiā", "自己:zìjǐ"),
        correctAnswer = "周末,我,自己,在家,做饭,吃",
        audioToSpeak = "周末我自己在家做饭吃。"
    )
)
