package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab188Stage1Part1Exercises = listOf(
    Exercise(
        id = "u188_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "父母总是担忧孩子的安全",
        targetPinyin = "Fùmǔ zǒngshì dānyōu háizi de ānquán",
        targetTranslation = "Orang tua selalu mengkhawatirkan keselamatan anak.",
        dialogueSpeakerText = "考试前不要过于焦虑",
        dialogueSpeakerPinyin = "Kǎoshì qián búyào guòyú jiāolǜ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("总是:zǒngshì", "安全:ānquán", "担忧:dānyōu", "父母:Fùmǔ", "孩子:háizi", "的:de"),
        correctAnswer = "父母,总是,担忧,孩子,的,安全",
        audioToSpeak = "父母总是担忧孩子的安全"
    ),
    Exercise(
        id = "u188_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "考试前不要过于焦虑",
        targetPinyin = "Kǎoshì qián búyào guòyú jiāolǜ",
        targetTranslation = "Sebelum ujian jangan terlalu cemas.",
        dialogueSpeakerText = "父母总是担忧孩子的安全",
        dialogueSpeakerPinyin = "Fùmǔ zǒngshì dānyōu háizi de ānquán",
        dialogueBlankIsFirst = false,
        wordChips = listOf("不要:búyào", "焦虑:jiāolǜ", "前:qián", "考试:Kǎoshì", "过于:guòyú"),
        correctAnswer = "考试,前,不要,过于,焦虑",
        audioToSpeak = "考试前不要过于焦虑"
    ),
    Exercise(
        id = "u188_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "父母总是担忧孩子的安全",
        targetPinyin = "Fùmǔ zǒngshì dānyōu háizi de ānquán",
        targetTranslation = "Orang tua selalu mengkhawatirkan keselamatan anak.",
        sentenceWithBlank = "____ 总是 担忧 孩子 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("父母:Fùmǔ", "安全:ānquán", "总是:zǒngshì", "担忧:dānyōu"),
        correctAnswer = "父母,安全",
        audioToSpeak = "父母总是担忧孩子的安全"
    ),
    Exercise(
        id = "u188_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "考试前不要过于焦虑",
        targetPinyin = "Kǎoshì qián búyào guòyú jiāolǜ",
        targetTranslation = "Sebelum ujian jangan terlalu cemas.",
        sentenceWithBlank = "____ 前 不要 过于 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("考试:Kǎoshì", "焦虑:jiāolǜ", "不要:búyào", "前:qián"),
        correctAnswer = "考试,焦虑",
        audioToSpeak = "考试前不要过于焦虑"
    ),
    Exercise(
        id = "u188_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "担忧",
        targetPinyin = "dānyōu",
        targetTranslation = "khawatir / cemas",
        correctAnswer = "khawatir / cemas",
        audioToSpeak = "担忧",
        pictureOptions = listOf(
            PictureOption("u188_s1_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u188_s1_p1_opt1_1", "khawatir / cemas", "", R.drawable.art_emotion_worry, true),
            PictureOption("u188_s1_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u188_s1_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u188_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "焦虑",
        targetPinyin = "jiāolǜ",
        targetTranslation = "gelisah / cemas berat",
        correctAnswer = "gelisah / cemas berat",
        audioToSpeak = "焦虑",
        pictureOptions = listOf(
            PictureOption("u188_s1_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u188_s1_p1_opt2_1", "gelisah / cemas berat", "", R.drawable.art_emotion_worry, true),
            PictureOption("u188_s1_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u188_s1_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u188_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发愁",
        targetPinyin = "fāchóu",
        targetTranslation = "pusing memikirkan / resah",
        correctAnswer = "pusing memikirkan / resah",
        audioToSpeak = "发愁",
        pictureOptions = listOf(
            PictureOption("u188_s1_p1_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u188_s1_p1_q3_pc1_opt4", "pusing memikirkan / resah", "", R.drawable.art_emotion_worry, true),
            PictureOption("u188_s1_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u188_s1_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u188_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u188_s1_p1_m3_1", "担忧", "dānyōu", "khawatir / cemas"),
            MatchPairItem("u188_s1_p1_m3_2", "焦虑", "jiāolǜ", "gelisah / cemas berat"),
            MatchPairItem("u188_s1_p1_m3_3", "发愁", "fāchóu", "pusing memikirkan / resah")
        )
    ),

    Exercise(
        id = "u188_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "khawatir / cemas",
        sentenceWithBlank = "担忧 (________)",
        targetHanzi = "担忧",
        targetPinyin = "dānyōu",
        correctAnswer = "danyou",
        keyboardKeys = listOf("d", "a", "n", "y", "o", "u", "e", "i", "g", "h", "s", "t"),
        audioToSpeak = "担忧"
    ),

    Exercise(
        id = "u188_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gelisah / cemas berat",
        sentenceWithBlank = "焦虑 (________)",
        targetHanzi = "焦虑",
        targetPinyin = "jiāolǜ",
        correctAnswer = "jiaolu",
        keyboardKeys = listOf("j", "i", "a", "o", "l", "u", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "焦虑"
    ),

    Exercise(
        id = "u188_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "父母 总是 担忧 孩子 的 安全",
        targetPinyin = "Fùmǔ zǒngshì dānyōu háizi de ānquán",
        targetTranslation = "Orang tua selalu mengkhawatirkan keselamatan anak.",
        correctAnswer = "Orang tua selalu mengkhawatirkan keselamatan anak.",
        audioToSpeak = "父母总是担忧孩子的安全",
        options = listOf(
            "Orang tua selalu mengkhawatirkan keselamatan anak.",
            "Lansia yang tinggal sendiri sering merasa kesepian.",
            "Ditemani buku saya sama sekali tidak merasa sepi.",
            "Jangan risau, jalan keluar selalu lebih banyak dari masalah."
        )
    ),

    Exercise(
        id = "u188_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "考试 前 不要 过于 焦虑",
        targetPinyin = "Kǎoshì qián búyào guòyú jiāolǜ",
        targetTranslation = "Sebelum ujian jangan terlalu cemas.",
        correctAnswer = "Sebelum ujian jangan terlalu cemas.",
        illustrationRes = 0,
        audioToSpeak = "考试前不要过于焦虑",
        options = listOf(
            "Sebelum ujian jangan terlalu cemas.",
            "Jangan risau, jalan keluar selalu lebih banyak dari masalah.",
            "Baru tiba di kota asing pasti terasa kesepian.",
            "Gagal sekali jangan sampai patah semangat."
        )
    ),

    Exercise(
        id = "u188_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Orang tua selalu mengkhawatirkan keselamatan anak.",
        targetHanzi = "父母 总是 担忧 孩子 的 安全",
        targetPinyin = "Fùmǔ zǒngshì dānyōu háizi de ānquán",
        wordChips = listOf("总是:zǒngshì", "安全:ānquán", "担忧:dānyōu", "父母:Fùmǔ", "孩子:háizi", "的:de"),
        correctAnswer = "父母,总是,担忧,孩子,的,安全",
        illustrationRes = 0,
        audioToSpeak = "父母总是担忧孩子的安全"
    ),

    Exercise(
        id = "u188_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sebelum ujian jangan terlalu cemas.",
        targetHanzi = "考试 前 不要 过于 焦虑",
        targetPinyin = "Kǎoshì qián búyào guòyú jiāolǜ",
        wordChips = listOf("不要:búyào", "焦虑:jiāolǜ", "前:qián", "考试:Kǎoshì", "过于:guòyú"),
        correctAnswer = "考试,前,不要,过于,焦虑",
        audioToSpeak = "考试前不要过于焦虑"
    )
)

val bab188Stage1Part2Exercises = listOf(
    Exercise(
        id = "u188_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "焦虑",
        targetPinyin = "jiāolǜ",
        targetTranslation = "gelisah / cemas berat",
        correctAnswer = "gelisah / cemas berat",
        audioToSpeak = "焦虑",
        pictureOptions = listOf(
            PictureOption("u188_s1_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u188_s1_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u188_s1_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u188_s1_p2_opt1_1", "gelisah / cemas berat", "", R.drawable.art_emotion_worry, true)
        )
    ),

    Exercise(
        id = "u188_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发愁",
        targetPinyin = "fāchóu",
        targetTranslation = "pusing memikirkan / resah",
        correctAnswer = "pusing memikirkan / resah",
        audioToSpeak = "发愁",
        pictureOptions = listOf(
            PictureOption("u188_s1_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u188_s1_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u188_s1_p2_opt2_1", "pusing memikirkan / resah", "", R.drawable.art_emotion_worry, true),
            PictureOption("u188_s1_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u188_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "担忧",
        targetPinyin = "dānyōu",
        targetTranslation = "khawatir / cemas",
        correctAnswer = "khawatir / cemas",
        audioToSpeak = "担忧",
        pictureOptions = listOf(
            PictureOption("u188_s1_p2_q3_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u188_s1_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u188_s1_p2_q3_pc1_opt2", "khawatir / cemas", "", R.drawable.art_emotion_worry, true),
            PictureOption("u188_s1_p2_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u188_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u188_s1_p2_m3_1", "担忧", "dānyōu", "khawatir / cemas"),
            MatchPairItem("u188_s1_p2_m3_2", "焦虑", "jiāolǜ", "gelisah / cemas berat"),
            MatchPairItem("u188_s1_p2_m3_3", "发愁", "fāchóu", "pusing memikirkan / resah")
        )
    ),

    Exercise(
        id = "u188_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gelisah / cemas berat",
        sentenceWithBlank = "焦虑 (________)",
        targetHanzi = "焦虑",
        targetPinyin = "jiāolǜ",
        correctAnswer = "jiaolu",
        keyboardKeys = listOf("j", "i", "a", "o", "l", "u", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "焦虑"
    ),

    Exercise(
        id = "u188_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pusing memikirkan / resah",
        sentenceWithBlank = "发愁 (________)",
        targetHanzi = "发愁",
        targetPinyin = "fāchóu",
        correctAnswer = "fachou",
        keyboardKeys = listOf("f", "a", "c", "h", "o", "u", "e", "i", "n", "g", "s", "t"),
        audioToSpeak = "发愁"
    ),

    Exercise(
        id = "u188_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 正 为 找 工作 的 事 发愁",
        targetPinyin = "Tā zhèng wèi zhǎo gōngzuò de shì fāchóu",
        targetTranslation = "Dia sedang pusing memikirkan urusan mencari kerja.",
        correctAnswer = "Dia sedang pusing memikirkan urusan mencari kerja.",
        audioToSpeak = "他正为找工作的事发愁",
        options = listOf(
            "Dia sedang pusing memikirkan urusan mencari kerja.",
            "Ditemani buku saya sama sekali tidak merasa sepi.",
            "Jangan risau, jalan keluar selalu lebih banyak dari masalah.",
            "Baru tiba di kota asing pasti terasa kesepian."
        )
    ),

    Exercise(
        id = "u188_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "适当 运动 能 缓解 焦虑 情绪",
        targetPinyin = "Shìdàng yùndòng néng huǎnjiě jiāolǜ qíngxù",
        targetTranslation = "Olahraga secukupnya bisa meredakan rasa cemas.",
        correctAnswer = "Olahraga secukupnya bisa meredakan rasa cemas.",
        illustrationRes = 0,
        audioToSpeak = "适当运动能缓解焦虑情绪",
        options = listOf(
            "Olahraga secukupnya bisa meredakan rasa cemas.",
            "Baru tiba di kota asing pasti terasa kesepian.",
            "Gagal sekali jangan sampai patah semangat.",
            "Meskipun menghadapi kesulitan jangan pernah putus asa."
        )
    ),

    Exercise(
        id = "u188_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sedang pusing memikirkan urusan mencari kerja.",
        targetHanzi = "他 正 为 找 工作 的 事 发愁",
        targetPinyin = "Tā zhèng wèi zhǎo gōngzuò de shì fāchóu",
        wordChips = listOf("的:de", "工作:gōngzuò", "正:zhèng", "事:shì", "发愁:fāchóu", "找:zhǎo", "为:wèi", "他:Tā"),
        correctAnswer = "他,正,为,找,工作,的,事,发愁",
        illustrationRes = 0,
        audioToSpeak = "他正为找工作的事发愁"
    ),

    Exercise(
        id = "u188_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Olahraga secukupnya bisa meredakan rasa cemas.",
        targetHanzi = "适当 运动 能 缓解 焦虑 情绪",
        targetPinyin = "Shìdàng yùndòng néng huǎnjiě jiāolǜ qíngxù",
        wordChips = listOf("缓解:huǎnjiě", "焦虑:jiāolǜ", "运动:yùndòng", "适当:Shìdàng", "能:néng", "情绪:qíngxù"),
        correctAnswer = "适当,运动,能,缓解,焦虑,情绪",
        audioToSpeak = "适当运动能缓解焦虑情绪"
    )
)
