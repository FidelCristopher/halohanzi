package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab112Stage2Part1Exercises = listOf(
    Exercise(
        id = "u112_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们去迎接客人。",
        targetPinyin = "Wǒmen qù yíngjiē kèrén.",
        targetTranslation = "Kami pergi menyambut tamu.",
        dialogueSpeakerText = "她热情接待大家。",
        dialogueSpeakerPinyin = "Tā rèqíng jiēdài dàjiā.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("客人。:kèrén.", "我们:Wǒmen", "迎接:yíngjiē", "去:qù"),
        correctAnswer = "我们,去,迎接,客人。",
        audioToSpeak = "我们去迎接客人。"
    ),
    Exercise(
        id = "u112_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她热情接待大家。",
        targetPinyin = "Tā rèqíng jiēdài dàjiā.",
        targetTranslation = "Dia menjamu semua orang dengan hangat.",
        dialogueSpeakerText = "我们去迎接客人。",
        dialogueSpeakerPinyin = "Wǒmen qù yíngjiē kèrén.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("接待:jiēdài", "热情:rèqíng", "大家。:dàjiā.", "她:Tā"),
        correctAnswer = "她,热情,接待,大家。",
        audioToSpeak = "她热情接待大家。"
    ),
    Exercise(
        id = "u112_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们去迎接客人。",
        targetPinyin = "Wǒmen qù yíngjiē kèrén.",
        targetTranslation = "Kami pergi menyambut tamu.",
        sentenceWithBlank = "____ 去 迎接 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "客人。:kèrén.", "迎接:yíngjiē", "去:qù"),
        correctAnswer = "我们,客人。",
        audioToSpeak = "我们去迎接客人。"
    ),
    Exercise(
        id = "u112_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她热情接待大家。",
        targetPinyin = "Tā rèqíng jiēdài dàjiā.",
        targetTranslation = "Dia menjamu semua orang dengan hangat.",
        sentenceWithBlank = "____ 热情 接待 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "大家。:dàjiā.", "接待:jiēdài", "热情:rèqíng"),
        correctAnswer = "她,大家。",
        audioToSpeak = "她热情接待大家。"
    ),
    Exercise(
        id = "u112_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迎",
        targetPinyin = "yíng",
        targetTranslation = "Menyambut / menghadap",
        correctAnswer = "Menyambut / menghadap",
        audioToSpeak = "迎",
        pictureOptions = listOf(
            PictureOption("u112_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u112_s2_p1_opt1_1", "Menyambut / menghadap", "", R.drawable.art_etq_bow, true),
            PictureOption("u112_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u112_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u112_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迎接",
        targetPinyin = "yíngjiē",
        targetTranslation = "Menyambut / menyongsong",
        correctAnswer = "Menyambut / menyongsong",
        audioToSpeak = "迎接",
        pictureOptions = listOf(
            PictureOption("u112_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u112_s2_p1_opt2_1", "Menyambut / menyongsong", "", R.drawable.art_etq_bow, true),
            PictureOption("u112_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u112_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u112_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接待",
        targetPinyin = "jiēdài",
        targetTranslation = "Menjamu / menerima tamu",
        correctAnswer = "Menjamu / menerima tamu",
        audioToSpeak = "接待",
        pictureOptions = listOf(
            PictureOption("u112_s2_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u112_s2_p1_q3_pc1_opt1", "Menjamu / menerima tamu", "", R.drawable.art_etq_bow, true),
            PictureOption("u112_s2_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u112_s2_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u112_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s2_p1_m3_1", "迎", "yíng", "Menyambut / menghadap"),
            MatchPairItem("u112_s2_p1_m3_2", "迎接", "yíngjiē", "Menyambut / menyongsong"),
            MatchPairItem("u112_s2_p1_m3_3", "接待", "jiēdài", "Menjamu / menerima tamu")
        )
    ),

    Exercise(
        id = "u112_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyambut / menghadap",
        sentenceWithBlank = "迎 (________)",
        targetHanzi = "迎",
        targetPinyin = "yíng",
        correctAnswer = "ying",
        keyboardKeys = listOf("y", "i", "n", "g", "a", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "迎"
    ),

    Exercise(
        id = "u112_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyambut / menyongsong",
        sentenceWithBlank = "迎接 (________)",
        targetHanzi = "迎接",
        targetPinyin = "yíngjiē",
        correctAnswer = "yingjie",
        keyboardKeys = listOf("y", "i", "n", "g", "j", "e", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "迎接"
    ),

    Exercise(
        id = "u112_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 去 迎接 客人。",
        targetPinyin = "Wǒmen qù yíngjiē kèrén.",
        targetTranslation = "Kami pergi menyambut tamu.",
        correctAnswer = "Kami pergi menyambut tamu.",
        audioToSpeak = "我们去迎接客人。",
        options = listOf(
            "Kami pergi menyambut tamu.",
            "Semua orang bersama-sama menyambut tahun baru.",
            "Kami berjalan pelan menghadap matahari.",
            "Permisi, siapa marga Anda?"
        )
    ),

    Exercise(
        id = "u112_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 热情 接待 大家。",
        targetPinyin = "Tā rèqíng jiēdài dàjiā.",
        targetTranslation = "Dia menjamu semua orang dengan hangat.",
        correctAnswer = "Dia menjamu semua orang dengan hangat.",
        illustrationRes = 0,
        audioToSpeak = "她热情接待大家。",
        options = listOf(
            "Dia menjamu semua orang dengan hangat.",
            "Kami sangat menghormati guru.",
            "Ini adalah istri Tuan Wang.",
            "Sejak kecil kita harus menghormati orang tua."
        )
    ),

    Exercise(
        id = "u112_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami pergi menyambut tamu.",
        targetHanzi = "我们 去 迎接 客人。",
        targetPinyin = "Wǒmen qù yíngjiē kèrén.",
        wordChips = listOf("客人。:kèrén.", "我们:Wǒmen", "迎接:yíngjiē", "去:qù"),
        correctAnswer = "我们,去,迎接,客人。",
        illustrationRes = 0,
        audioToSpeak = "我们去迎接客人。"
    ),

    Exercise(
        id = "u112_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menjamu semua orang dengan hangat.",
        targetHanzi = "她 热情 接待 大家。",
        targetPinyin = "Tā rèqíng jiēdài dàjiā.",
        wordChips = listOf("接待:jiēdài", "热情:rèqíng", "大家。:dàjiā.", "她:Tā"),
        correctAnswer = "她,热情,接待,大家。",
        audioToSpeak = "她热情接待大家。"
    )
)

val bab112Stage2Part2Exercises = listOf(
    Exercise(
        id = "u112_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迎接",
        targetPinyin = "yíngjiē",
        targetTranslation = "Menyambut / menyongsong",
        correctAnswer = "Menyambut / menyongsong",
        audioToSpeak = "迎接",
        pictureOptions = listOf(
            PictureOption("u112_s2_p2_opt1_1", "Menyambut / menyongsong", "", R.drawable.art_etq_bow, true),
            PictureOption("u112_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u112_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u112_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u112_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接待",
        targetPinyin = "jiēdài",
        targetTranslation = "Menjamu / menerima tamu",
        correctAnswer = "Menjamu / menerima tamu",
        audioToSpeak = "接待",
        pictureOptions = listOf(
            PictureOption("u112_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u112_s2_p2_opt2_1", "Menjamu / menerima tamu", "", R.drawable.art_etq_bow, true),
            PictureOption("u112_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u112_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u112_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "迎",
        targetPinyin = "yíng",
        targetTranslation = "Menyambut / menghadap",
        correctAnswer = "Menyambut / menghadap",
        audioToSpeak = "迎",
        pictureOptions = listOf(
            PictureOption("u112_s2_p2_q3_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u112_s2_p2_q3_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u112_s2_p2_q3_pc1_opt2", "Menyambut / menghadap", "", R.drawable.art_etq_bow, true),
            PictureOption("u112_s2_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u112_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u112_s2_p2_m3_1", "迎", "yíng", "Menyambut / menghadap"),
            MatchPairItem("u112_s2_p2_m3_2", "迎接", "yíngjiē", "Menyambut / menyongsong"),
            MatchPairItem("u112_s2_p2_m3_3", "接待", "jiēdài", "Menjamu / menerima tamu")
        )
    ),

    Exercise(
        id = "u112_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menyambut / menyongsong",
        sentenceWithBlank = "迎接 (________)",
        targetHanzi = "迎接",
        targetPinyin = "yíngjiē",
        correctAnswer = "yingjie",
        keyboardKeys = listOf("y", "i", "n", "g", "j", "e", "a", "o", "u", "h", "s", "t"),
        audioToSpeak = "迎接"
    ),

    Exercise(
        id = "u112_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Menjamu / menerima tamu",
        sentenceWithBlank = "接待 (________)",
        targetHanzi = "接待",
        targetPinyin = "jiēdài",
        correctAnswer = "jiedai",
        keyboardKeys = listOf("j", "i", "e", "d", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "接待"
    ),

    Exercise(
        id = "u112_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 一起 迎接 新 一 年。",
        targetPinyin = "Dàjiā yīqǐ yíngjiē xīn yī nián.",
        targetTranslation = "Semua orang bersama-sama menyambut tahun baru.",
        correctAnswer = "Semua orang bersama-sama menyambut tahun baru.",
        audioToSpeak = "大家一起迎接新一年。",
        options = listOf(
            "Semua orang bersama-sama menyambut tahun baru.",
            "Kami berjalan pelan menghadap matahari.",
            "Permisi, siapa marga Anda?",
            "Kami sangat menghormati guru."
        )
    ),

    Exercise(
        id = "u112_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 迎 着 太阳 慢慢 走路。",
        targetPinyin = "Wǒmen yíng zhe tàiyáng mànmàn zǒulù.",
        targetTranslation = "Kami berjalan pelan menghadap matahari.",
        correctAnswer = "Kami berjalan pelan menghadap matahari.",
        illustrationRes = 0,
        audioToSpeak = "我们迎着太阳慢慢走路。",
        options = listOf(
            "Kami berjalan pelan menghadap matahari.",
            "Ini adalah istri Tuan Wang.",
            "Sejak kecil kita harus menghormati orang tua.",
            "Semua orang memujinya."
        )
    ),

    Exercise(
        id = "u112_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang bersama-sama menyambut tahun baru.",
        targetHanzi = "大家 一起 迎接 新 一 年。",
        targetPinyin = "Dàjiā yīqǐ yíngjiē xīn yī nián.",
        wordChips = listOf("新:xīn", "一起:yīqǐ", "大家:Dàjiā", "一:yī", "迎接:yíngjiē", "年。:nián."),
        correctAnswer = "大家,一起,迎接,新,一,年。",
        illustrationRes = 0,
        audioToSpeak = "大家一起迎接新一年。"
    ),

    Exercise(
        id = "u112_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami berjalan pelan menghadap matahari.",
        targetHanzi = "我们 迎 着 太阳 慢慢 走路。",
        targetPinyin = "Wǒmen yíng zhe tàiyáng mànmàn zǒulù.",
        wordChips = listOf("着:zhe", "慢慢:mànmàn", "迎:yíng", "太阳:tàiyáng", "我们:Wǒmen", "走路。:zǒulù."),
        correctAnswer = "我们,迎,着,太阳,慢慢,走路。",
        audioToSpeak = "我们迎着太阳慢慢走路。"
    )
)
