package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab126Stage4Part1Exercises = listOf(
    Exercise(
        id = "u126_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "箱子里头有书。",
        targetPinyin = "Xiāngzi lǐtou yǒu shū.",
        targetTranslation = "Di dalam kotak ada buku.",
        dialogueSpeakerText = "我也很喜欢！",
        dialogueSpeakerPinyin = "Wǒ yě hěn xǐhuan!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("有:yǒu", "里头:lǐtou", "书。:shū.", "箱子:Xiāngzi"),
        correctAnswer = "箱子,里头,有,书。",
        audioToSpeak = "箱子里头有书。"
    ),
    Exercise(
        id = "u126_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他站在背后。",
        targetPinyin = "Tā zhàn zài bèihòu.",
        targetTranslation = "Dia berdiri di belakang.",
        dialogueSpeakerText = "请问，你要去哪里？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ yào qù nǎlǐ?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("他:Tā", "站:zhàn", "背后。:bèihòu.", "在:zài"),
        correctAnswer = "他,站,在,背后。",
        audioToSpeak = "他站在背后。"
    ),
    Exercise(
        id = "u126_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "箱子里头有书。",
        targetPinyin = "Xiāngzi lǐtou yǒu shū.",
        targetTranslation = "Di dalam kotak ada buku.",
        sentenceWithBlank = "____ 里头 有 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("箱子:Xiāngzi", "书。:shū.", "有:yǒu", "里头:lǐtou"),
        correctAnswer = "箱子,书。",
        audioToSpeak = "箱子里头有书。"
    ),
    Exercise(
        id = "u126_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他站在背后。",
        targetPinyin = "Tā zhàn zài bèihòu.",
        targetTranslation = "Dia berdiri di belakang.",
        sentenceWithBlank = "____ 站 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "背后。:bèihòu.", "站:zhàn", "在:zài"),
        correctAnswer = "他,背后。",
        audioToSpeak = "他站在背后。"
    ),
    Exercise(
        id = "u126_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "背后",
        targetPinyin = "bèihòu",
        targetTranslation = "di belakang",
        correctAnswer = "di belakang",
        audioToSpeak = "背后",
        pictureOptions = listOf(
            PictureOption("u126_s4_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u126_s4_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u126_s4_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u126_s4_p1_opt1_1", "di belakang", "", R.drawable.art_etq_bow, true)
        )
    ),

    Exercise(
        id = "u126_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "里头",
        targetPinyin = "lǐtou",
        targetTranslation = "di dalam",
        correctAnswer = "di dalam",
        audioToSpeak = "里头",
        pictureOptions = listOf(
            PictureOption("u126_s4_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u126_s4_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u126_s4_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u126_s4_p1_opt2_1", "di dalam", "", R.drawable.art_pos_in, true)
        )
    ),

    Exercise(
        id = "u126_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "头",
        targetPinyin = "tou",
        targetTranslation = "akhiran kata benda",
        correctAnswer = "akhiran kata benda",
        audioToSpeak = "头",
        pictureOptions = listOf(
            PictureOption("u126_s4_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u126_s4_p1_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u126_s4_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u126_s4_p1_q3_pc1_opt3", "akhiran kata benda", "", R.drawable.art_body_mouth, true)
        )
    ),
    Exercise(
        id = "u126_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u126_s4_p1_m3_1", "背后", "bèihòu", "di belakang"),
            MatchPairItem("u126_s4_p1_m3_2", "里头", "lǐtou", "di dalam"),
            MatchPairItem("u126_s4_p1_m3_3", "头", "tou", "akhiran kata benda")
        )
    ),

    Exercise(
        id = "u126_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di belakang",
        sentenceWithBlank = "背后 (________)",
        targetHanzi = "背后",
        targetPinyin = "bèihòu",
        correctAnswer = "beihou",
        keyboardKeys = listOf("b", "e", "i", "h", "o", "u", "a", "n", "g", "s", "t", "l"),
        audioToSpeak = "背后"
    ),

    Exercise(
        id = "u126_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di dalam",
        sentenceWithBlank = "里头 (________)",
        targetHanzi = "里头",
        targetPinyin = "lǐtou",
        correctAnswer = "litou",
        keyboardKeys = listOf("l", "i", "t", "o", "u", "a", "e", "n", "g", "h", "s", "m"),
        audioToSpeak = "里头"
    ),

    Exercise(
        id = "u126_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "箱子 里头 有 书。",
        targetPinyin = "Xiāngzi lǐtou yǒu shū.",
        targetTranslation = "Di dalam kotak ada buku.",
        correctAnswer = "Di dalam kotak ada buku.",
        audioToSpeak = "箱子里头有书。",
        options = listOf(
            "Di dalam kotak ada buku.",
            "Jangan terus menunduk melihat ponsel.",
            "Saya melukai jari saat memotong sayur.",
            "Menyikat gigi setiap hari bisa menjaga gigi."
        )
    ),

    Exercise(
        id = "u126_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 站 在 背后。",
        targetPinyin = "Tā zhàn zài bèihòu.",
        targetTranslation = "Dia berdiri di belakang.",
        correctAnswer = "Dia berdiri di belakang.",
        illustrationRes = 0,
        audioToSpeak = "他站在背后。",
        options = listOf(
            "Dia berdiri di belakang.",
            "Kayu ini ditaruh di dalam ruangan.",
            "Robot bisa menyapu lantai.",
            "Ini adalah lembaga penelitian."
        )
    ),

    Exercise(
        id = "u126_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam kotak ada buku.",
        targetHanzi = "箱子 里头 有 书。",
        targetPinyin = "Xiāngzi lǐtou yǒu shū.",
        wordChips = listOf("有:yǒu", "里头:lǐtou", "书。:shū.", "箱子:Xiāngzi"),
        correctAnswer = "箱子,里头,有,书。",
        illustrationRes = 0,
        audioToSpeak = "箱子里头有书。"
    ),

    Exercise(
        id = "u126_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia berdiri di belakang.",
        targetHanzi = "他 站 在 背后。",
        targetPinyin = "Tā zhàn zài bèihòu.",
        wordChips = listOf("他:Tā", "站:zhàn", "背后。:bèihòu.", "在:zài"),
        correctAnswer = "他,站,在,背后。",
        audioToSpeak = "他站在背后。"
    )
)

val bab126Stage4Part2Exercises = listOf(
    Exercise(
        id = "u126_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "里头",
        targetPinyin = "lǐtou",
        targetTranslation = "di dalam",
        correctAnswer = "di dalam",
        audioToSpeak = "里头",
        pictureOptions = listOf(
            PictureOption("u126_s4_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u126_s4_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u126_s4_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u126_s4_p2_opt1_1", "di dalam", "", R.drawable.art_pos_in, true)
        )
    ),

    Exercise(
        id = "u126_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "头",
        targetPinyin = "tou",
        targetTranslation = "akhiran kata benda",
        correctAnswer = "akhiran kata benda",
        audioToSpeak = "头",
        pictureOptions = listOf(
            PictureOption("u126_s4_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u126_s4_p2_opt2_1", "akhiran kata benda", "", R.drawable.art_body_mouth, true),
            PictureOption("u126_s4_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u126_s4_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u126_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "背后",
        targetPinyin = "bèihòu",
        targetTranslation = "di belakang",
        correctAnswer = "di belakang",
        audioToSpeak = "背后",
        pictureOptions = listOf(
            PictureOption("u126_s4_p2_q3_pc1_opt4", "di belakang", "", R.drawable.art_etq_bow, true),
            PictureOption("u126_s4_p2_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u126_s4_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u126_s4_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u126_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u126_s4_p2_m3_1", "背后", "bèihòu", "di belakang"),
            MatchPairItem("u126_s4_p2_m3_2", "里头", "lǐtou", "di dalam"),
            MatchPairItem("u126_s4_p2_m3_3", "头", "tou", "akhiran kata benda")
        )
    ),

    Exercise(
        id = "u126_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di dalam",
        sentenceWithBlank = "里头 (________)",
        targetHanzi = "里头",
        targetPinyin = "lǐtou",
        correctAnswer = "litou",
        keyboardKeys = listOf("l", "i", "t", "o", "u", "a", "e", "n", "g", "h", "s", "m"),
        audioToSpeak = "里头"
    ),

    Exercise(
        id = "u126_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "akhiran kata benda",
        sentenceWithBlank = "头 (________)",
        targetHanzi = "头",
        targetPinyin = "tou",
        correctAnswer = "tou",
        keyboardKeys = listOf("t", "o", "u", "a", "e", "i", "n", "g", "h", "s", "l", "m"),
        audioToSpeak = "头"
    ),

    Exercise(
        id = "u126_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不要 在 别人 背后 说 坏话。",
        targetPinyin = "Búyào zài biérén bèihòu shuō huàihuà.",
        targetTranslation = "Jangan membicarakan keburukan orang di belakangnya.",
        correctAnswer = "Jangan membicarakan keburukan orang di belakangnya.",
        audioToSpeak = "不要在别人背后说坏话。",
        options = listOf(
            "Jangan membicarakan keburukan orang di belakangnya.",
            "Saya melukai jari saat memotong sayur.",
            "Menyikat gigi setiap hari bisa menjaga gigi.",
            "Di dalam kotak ada buku."
        )
    ),

    Exercise(
        id = "u126_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这块 木头 放 在 屋子 里头。",
        targetPinyin = "Zhèkuài mùtou fàng zài wūzi lǐtou.",
        targetTranslation = "Kayu ini ditaruh di dalam ruangan.",
        correctAnswer = "Kayu ini ditaruh di dalam ruangan.",
        illustrationRes = 0,
        audioToSpeak = "这块木头放在屋子里头。",
        options = listOf(
            "Kayu ini ditaruh di dalam ruangan.",
            "Robot bisa menyapu lantai.",
            "Ini adalah lembaga penelitian.",
            "Teknologi membawa banyak kemudahan bagi manusia."
        )
    ),

    Exercise(
        id = "u126_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jangan membicarakan keburukan orang di belakangnya.",
        targetHanzi = "不要 在 别人 背后 说 坏话。",
        targetPinyin = "Búyào zài biérén bèihòu shuō huàihuà.",
        wordChips = listOf("背后:bèihòu", "说:shuō", "不要:Búyào", "坏话。:huàihuà.", "别人:biérén", "在:zài"),
        correctAnswer = "不要,在,别人,背后,说,坏话。",
        illustrationRes = 0,
        audioToSpeak = "不要在别人背后说坏话。"
    ),

    Exercise(
        id = "u126_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kayu ini ditaruh di dalam ruangan.",
        targetHanzi = "这块 木头 放 在 屋子 里头。",
        targetPinyin = "Zhèkuài mùtou fàng zài wūzi lǐtou.",
        wordChips = listOf("屋子:wūzi", "放:fàng", "在:zài", "里头。:lǐtou.", "这块:Zhèkuài", "木头:mùtou"),
        correctAnswer = "这块,木头,放,在,屋子,里头。",
        audioToSpeak = "这块木头放在屋子里头。"
    )
)
