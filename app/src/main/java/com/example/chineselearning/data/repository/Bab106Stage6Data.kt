package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab106Stage6Part1Exercises = listOf(
    Exercise(
        id = "u106_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我时常去公园。",
        targetPinyin = "Wǒ shícháng qù gōngyuán.",
        targetTranslation = "Aku sering kali pergi ke taman.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("公园。:gōngyuán.", "我:Wǒ", "时常:shícháng", "去:qù"),
        correctAnswer = "我,时常,去,公园。",
        audioToSpeak = "我时常去公园。"
    ),
    Exercise(
        id = "u106_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这事难以忘记。",
        targetPinyin = "Zhè shì nányǐ wàngjì.",
        targetTranslation = "Hal ini sulit dilupakan.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("忘记。:wàngjì.", "这:Zhè", "事:shì", "难以:nányǐ"),
        correctAnswer = "这,事,难以,忘记。",
        audioToSpeak = "这事难以忘记。"
    ),
    Exercise(
        id = "u106_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我时常去公园。",
        targetPinyin = "Wǒ shícháng qù gōngyuán.",
        targetTranslation = "Aku sering kali pergi ke taman.",
        sentenceWithBlank = "____ 时常 去 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "公园。:gōngyuán.", "时常:shícháng", "去:qù"),
        correctAnswer = "我,公园。",
        audioToSpeak = "我时常去公园。"
    ),
    Exercise(
        id = "u106_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这事难以忘记。",
        targetPinyin = "Zhè shì nányǐ wàngjì.",
        targetTranslation = "Hal ini sulit dilupakan.",
        sentenceWithBlank = "____ 事 难以 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "忘记。:wàngjì.", "事:shì", "难以:nányǐ"),
        correctAnswer = "这,忘记。",
        audioToSpeak = "这事难以忘记。"
    ),
    Exercise(
        id = "u106_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时常",
        targetPinyin = "shícháng",
        targetTranslation = "Sering kali",
        correctAnswer = "Sering kali",
        audioToSpeak = "时常",
        pictureOptions = listOf(
            PictureOption("u106_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u106_s6_p1_opt1_1", "Sering kali", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u106_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u106_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u106_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难以",
        targetPinyin = "nányǐ",
        targetTranslation = "Sulit untuk",
        correctAnswer = "Sulit untuk",
        audioToSpeak = "难以",
        pictureOptions = listOf(
            PictureOption("u106_s6_p1_opt2_1", "Sulit untuk", "", R.drawable.art_log_question, true),
            PictureOption("u106_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u106_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u106_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u106_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s6_p1_m3_1", "时常", "shícháng", "Sering kali"),
            MatchPairItem("u106_s6_p1_m3_2", "难以", "nányǐ", "Sulit untuk")
        )
    ),

    Exercise(
        id = "u106_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sering kali",
        sentenceWithBlank = "时常 (________)",
        targetHanzi = "时常",
        targetPinyin = "shícháng",
        correctAnswer = "shichang",
        keyboardKeys = listOf("s", "h", "i", "c", "a", "n", "g", "e", "o", "u", "t", "l"),
        audioToSpeak = "时常"
    ),

    Exercise(
        id = "u106_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sulit untuk",
        sentenceWithBlank = "难以 (________)",
        targetHanzi = "难以",
        targetPinyin = "nányǐ",
        correctAnswer = "nanyi",
        keyboardKeys = listOf("n", "a", "y", "i", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "难以"
    ),

    Exercise(
        id = "u106_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 时常 去 公园。",
        targetPinyin = "Wǒ shícháng qù gōngyuán.",
        targetTranslation = "Aku sering kali pergi ke taman.",
        correctAnswer = "Aku sering kali pergi ke taman.",
        audioToSpeak = "我时常去公园。",
        options = listOf(
            "Aku sering kali pergi ke taman.",
            "Di atas meja ada kalender.",
            "Baru-baru ini aku sangat sibuk, tidak ada waktu.",
            "Tolong lihat sebentar kalender di dinding."
        )
    ),

    Exercise(
        id = "u106_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 事 难以 忘记。",
        targetPinyin = "Zhè shì nányǐ wàngjì.",
        targetTranslation = "Hal ini sulit dilupakan.",
        correctAnswer = "Hal ini sulit dilupakan.",
        illustrationRes = 0,
        audioToSpeak = "这事难以忘记。",
        options = listOf(
            "Hal ini sulit dilupakan.",
            "Aku sering kali pergi ke taman.",
            "Dia sering membaca buku di rumah.",
            "Pertanyaan ini sungguh sulit dijawab."
        )
    ),

    Exercise(
        id = "u106_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Aku sering kali pergi ke taman.",
        targetHanzi = "我 时常 去 公园。",
        targetPinyin = "Wǒ shícháng qù gōngyuán.",
        wordChips = listOf("公园。:gōngyuán.", "我:Wǒ", "时常:shícháng", "去:qù"),
        correctAnswer = "我,时常,去,公园。",
        illustrationRes = 0,
        audioToSpeak = "我时常去公园。"
    ),

    Exercise(
        id = "u106_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Hal ini sulit dilupakan.",
        targetHanzi = "这 事 难以 忘记。",
        targetPinyin = "Zhè shì nányǐ wàngjì.",
        wordChips = listOf("忘记。:wàngjì.", "这:Zhè", "事:shì", "难以:nányǐ"),
        correctAnswer = "这,事,难以,忘记。",
        audioToSpeak = "这事难以忘记。"
    )
)

val bab106Stage6Part2Exercises = listOf(
    Exercise(
        id = "u106_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "难以",
        targetPinyin = "nányǐ",
        targetTranslation = "Sulit untuk",
        correctAnswer = "Sulit untuk",
        audioToSpeak = "难以",
        pictureOptions = listOf(
            PictureOption("u106_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u106_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u106_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u106_s6_p2_opt1_1", "Sulit untuk", "", R.drawable.art_log_question, true)
        )
    ),

    Exercise(
        id = "u106_s6_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "时常",
        targetPinyin = "shícháng",
        targetTranslation = "Sering kali",
        correctAnswer = "Sering kali",
        audioToSpeak = "时常",
        pictureOptions = listOf(
            PictureOption("u106_s6_p2_q2_pc1_opt4", "Sering kali", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u106_s6_p2_q2_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u106_s6_p2_q2_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u106_s6_p2_q2_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u106_s6_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u106_s6_p2_m2_1", "时常", "shícháng", "Sering kali"),
            MatchPairItem("u106_s6_p2_m2_2", "难以", "nányǐ", "Sulit untuk")
        )
    ),

    Exercise(
        id = "u106_s6_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Sulit untuk",
        sentenceWithBlank = "难以 (________)",
        targetHanzi = "难以",
        targetPinyin = "nányǐ",
        correctAnswer = "nanyi",
        keyboardKeys = listOf("n", "a", "y", "i", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "难以"
    ),

    Exercise(
        id = "u106_s6_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 时常 在 家 看 书。",
        targetPinyin = "Tā shícháng zài jiā kàn shū.",
        targetTranslation = "Dia sering membaca buku di rumah.",
        correctAnswer = "Dia sering membaca buku di rumah.",
        audioToSpeak = "他时常在家看书。",
        options = listOf(
            "Dia sering membaca buku di rumah.",
            "Baru-baru ini aku sangat sibuk, tidak ada waktu.",
            "Tolong lihat sebentar kalender di dinding.",
            "Hari ini adalah hari peringatan."
        )
    ),

    Exercise(
        id = "u106_s6_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 个 问题 真的 难以 回答。",
        targetPinyin = "Zhè ge wèntí zhēnde nányǐ huídá.",
        targetTranslation = "Pertanyaan ini sungguh sulit dijawab.",
        correctAnswer = "Pertanyaan ini sungguh sulit dijawab.",
        illustrationRes = 0,
        audioToSpeak = "这个问题真的难以回答。",
        options = listOf(
            "Pertanyaan ini sungguh sulit dijawab.",
            "Hal ini sulit dilupakan.",
            "Dia sering membaca buku di rumah.",
            "Kami mendaki gunung bersama."
        )
    ),

    Exercise(
        id = "u106_s6_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sering membaca buku di rumah.",
        targetHanzi = "他 时常 在 家 看 书。",
        targetPinyin = "Tā shícháng zài jiā kàn shū.",
        wordChips = listOf("时常:shícháng", "看:kàn", "在:zài", "他:Tā", "书。:shū.", "家:jiā"),
        correctAnswer = "他,时常,在,家,看,书。",
        illustrationRes = 0,
        audioToSpeak = "他时常在家看书。"
    ),

    Exercise(
        id = "u106_s6_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Pertanyaan ini sungguh sulit dijawab.",
        targetHanzi = "这 个 问题 真的 难以 回答。",
        targetPinyin = "Zhè ge wèntí zhēnde nányǐ huídá.",
        wordChips = listOf("这:Zhè", "回答。:huídá.", "真的:zhēnde", "个:ge", "难以:nányǐ", "问题:wèntí"),
        correctAnswer = "这,个,问题,真的,难以,回答。",
        audioToSpeak = "这个问题真的难以回答。"
    )
)
