package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 26 - Stage 4: Membantu & Tolong
 * Kosakata: 帮 (bāng), 帮忙 (bāngmáng)
 */

val bab26Stage4Part1Exercises = listOf(
    Exercise(
        id = "u26_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我来帮你拿包",
        targetPinyin = "Wǒlái bāng nǐ ná bāo",
        targetTranslation = "Sini saya bantu bawakan tasmu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("拿:ná", "我来:Wǒlái", "包:bāo", "你:nǐ", "帮:bāng"),
        correctAnswer = "我来,帮,你,拿,包",
        audioToSpeak = "我来帮你拿包。"
    ),
    Exercise(
        id = "u26_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "谢谢你过来帮忙",
        targetPinyin = "Xièxie nǐ guòlái bāngmáng",
        targetTranslation = "Terima kasih sudah datang membantu.",
        dialogueSpeakerText = "这是给你的，请收下。",
        dialogueSpeakerPinyin = "Zhè shì gěi nǐ de, qǐng shōuxià.",
        dialogueBlankIsFirst = false,
        wordChips = listOf("过来:guòlái", "帮忙:bāngmáng", "你:nǐ", "谢谢:Xièxie"),
        correctAnswer = "谢谢,你,过来,帮忙",
        audioToSpeak = "谢谢你过来帮忙。"
    ),
    Exercise(
        id = "u26_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我来帮你拿包",
        targetPinyin = "Wǒlái bāng nǐ ná bāo",
        targetTranslation = "Sini saya bantu bawakan tasmu.",
        sentenceWithBlank = "____ 帮 你 拿 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我来:Wǒlái", "包:bāo", "拿:ná", "你:nǐ"),
        correctAnswer = "我来,包",
        audioToSpeak = "我来帮你拿包。"
    ),
    Exercise(
        id = "u26_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "谢谢你过来帮忙",
        targetPinyin = "Xièxie nǐ guòlái bāngmáng",
        targetTranslation = "Terima kasih sudah datang membantu.",
        sentenceWithBlank = "____ 你 过来 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("谢谢:Xièxie", "帮忙:bāngmáng", "过来:guòlái", "你:nǐ"),
        correctAnswer = "谢谢,帮忙",
        audioToSpeak = "谢谢你过来帮忙。"
    ),
    Exercise(
        id = "u26_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "帮",
        targetPinyin = "bāng",
        targetTranslation = "membantu",
        correctAnswer = "membantu",
        audioToSpeak = "帮",
        pictureOptions = listOf(
            PictureOption("u26_s4_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u26_s4_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u26_s4_p1_p1_1", "membantu", "", R.drawable.art_rel_care, true),
            PictureOption("u26_s4_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u26_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "帮忙",
        targetPinyin = "bāngmáng",
        targetTranslation = "membantu / memberi pertolongan",
        correctAnswer = "membantu / memberi pertolongan",
        audioToSpeak = "帮忙",
        pictureOptions = listOf(
            PictureOption("u26_s4_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u26_s4_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u26_s4_p1_p2_1", "membantu / memberi pertolongan", "", R.drawable.art_rel_care, true),
            PictureOption("u26_s4_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u26_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "头",
        targetPinyin = "tóu",
        targetTranslation = "kepala",
        correctAnswer = "kepala",
        audioToSpeak = "头",
        pictureOptions = listOf(
            PictureOption("u26_s4_p1_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u26_s4_p1_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u26_s4_p1_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u26_s4_p1_q3_pc1_opt1", "kepala", "", R.drawable.art_body_mouth, true)
        )
    ),
    Exercise(
        id = "u26_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疼",
        targetPinyin = "téng",
        targetTranslation = "sakit / nyeri",
        correctAnswer = "sakit / nyeri",
        audioToSpeak = "疼",
        pictureOptions = listOf(
            PictureOption("u26_s4_p1_q3_pc2_opt3", "sakit / nyeri", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u26_s4_p1_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u26_s4_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u26_s4_p1_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u26_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u26_s4_p1_q3_1", "帮", "bāng", "membantu"),
            MatchPairItem("u26_s4_p1_q3_2", "帮忙", "bāngmáng", "membantu / memberi pertolongan"),
            MatchPairItem("u26_s4_p1_q3_3", "头", "tóu", "kepala"),
            MatchPairItem("u26_s4_p1_q3_4", "疼", "téng", "sakit / nyeri")
        )
    ),
    Exercise(
        id = "u26_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membantu",
        sentenceWithBlank = "帮 (________)",
        targetHanzi = "帮",
        targetPinyin = "bāng",
        correctAnswer = "bang",
        keyboardKeys = listOf("b", "a", "n", "g", "e", "i", "o", "u", "d", "h", "j", "l"),
        audioToSpeak = "帮"
    ),
    Exercise(
        id = "u26_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membantu / memberi pertolongan",
        sentenceWithBlank = "帮忙 (________)",
        targetHanzi = "帮忙",
        targetPinyin = "bāngmáng",
        correctAnswer = "bangmang",
        keyboardKeys = listOf("b", "a", "n", "g", "m", "e", "i", "o", "u", "d", "h", "j"),
        audioToSpeak = "帮忙"
    ),
    Exercise(
        id = "u26_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我来 帮 你 拿 包",
        targetPinyin = "Wǒlái bāng nǐ ná bāo",
        targetTranslation = "Sini saya bantu bawakan tasmu.",
        options = listOf(
            "Sini saya bantu bawakan tasmu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sini saya bantu bawakan tasmu.",
        audioToSpeak = "我来帮你拿包。"
    ),
    Exercise(
        id = "u26_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谢谢 你 过来 帮忙",
        targetPinyin = "Xièxie nǐ guòlái bāngmáng",
        targetTranslation = "Terima kasih sudah datang membantu.",
        options = listOf(
            "Terima kasih sudah datang membantu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Terima kasih sudah datang membantu.",
        audioToSpeak = "谢谢你过来帮忙。"
    ),
    Exercise(
        id = "u26_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我来 帮 你 拿 包",
        targetPinyin = "Wǒlái bāng nǐ ná bāo",
        targetTranslation = "Sini saya bantu bawakan tasmu.",
        sentenceWithBlank = "Arti dari 「帮」 adalah ________.",
        options = listOf("sakit", "kepala", "nyaman", "membantu"),
        correctAnswer = "membantu",
        audioToSpeak = "我来帮你拿包。"
    ),
    Exercise(
        id = "u26_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sini saya bantu bawakan tasmu.",
        targetHanzi = "我来 帮 你 拿 包",
        targetPinyin = "Wǒlái bāng nǐ ná bāo",
        wordChips = listOf("拿:ná", "我来:Wǒlái", "包:bāo", "你:nǐ", "帮:bāng"),
        correctAnswer = "我来,帮,你,拿,包",
        illustrationRes = 0,
        audioToSpeak = "我来帮你拿包。"
    ),
    Exercise(
        id = "u26_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Terima kasih sudah datang membantu.",
        targetHanzi = "谢谢 你 过来 帮忙",
        targetPinyin = "Xièxie nǐ guòlái bāngmáng",
        wordChips = listOf("过来:guòlái", "帮忙:bāngmáng", "你:nǐ", "谢谢:Xièxie"),
        correctAnswer = "谢谢,你,过来,帮忙",
        audioToSpeak = "谢谢你过来帮忙。"
    )
)

val bab26Stage4Part2Exercises = listOf(
    Exercise(
        id = "u26_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "帮",
        targetPinyin = "bāng",
        targetTranslation = "membantu",
        correctAnswer = "membantu",
        audioToSpeak = "帮",
        pictureOptions = listOf(
            PictureOption("u26_s4_p2_p1_1", "membantu", "", R.drawable.art_rel_care, true),
            PictureOption("u26_s4_p2_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u26_s4_p2_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u26_s4_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u26_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "帮忙",
        targetPinyin = "bāngmáng",
        targetTranslation = "membantu / memberi pertolongan",
        correctAnswer = "membantu / memberi pertolongan",
        audioToSpeak = "帮忙",
        pictureOptions = listOf(
            PictureOption("u26_s4_p2_p2_1", "membantu / memberi pertolongan", "", R.drawable.art_rel_care, true),
            PictureOption("u26_s4_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u26_s4_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u26_s4_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u26_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "头",
        targetPinyin = "tóu",
        targetTranslation = "kepala",
        correctAnswer = "kepala",
        audioToSpeak = "头",
        pictureOptions = listOf(
            PictureOption("u26_s4_p2_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u26_s4_p2_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u26_s4_p2_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u26_s4_p2_q3_pc1_opt1", "kepala", "", R.drawable.art_body_mouth, true)
        )
    ),
    Exercise(
        id = "u26_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "疼",
        targetPinyin = "téng",
        targetTranslation = "sakit / nyeri",
        correctAnswer = "sakit / nyeri",
        audioToSpeak = "疼",
        pictureOptions = listOf(
            PictureOption("u26_s4_p2_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u26_s4_p2_q3_pc2_opt3", "sakit / nyeri", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u26_s4_p2_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u26_s4_p2_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u26_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u26_s4_p2_q3_1", "帮", "bāng", "membantu"),
            MatchPairItem("u26_s4_p2_q3_2", "帮忙", "bāngmáng", "membantu / memberi pertolongan"),
            MatchPairItem("u26_s4_p2_q3_3", "头", "tóu", "kepala"),
            MatchPairItem("u26_s4_p2_q3_4", "疼", "téng", "sakit / nyeri")
        )
    ),
    Exercise(
        id = "u26_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membantu",
        sentenceWithBlank = "帮 (________)",
        targetHanzi = "帮",
        targetPinyin = "bāng",
        correctAnswer = "bang",
        keyboardKeys = listOf("b", "a", "n", "g", "e", "i", "o", "u", "d", "h", "j", "l"),
        audioToSpeak = "帮"
    ),
    Exercise(
        id = "u26_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membantu / memberi pertolongan",
        sentenceWithBlank = "帮忙 (________)",
        targetHanzi = "帮忙",
        targetPinyin = "bāngmáng",
        correctAnswer = "bangmang",
        keyboardKeys = listOf("b", "a", "n", "g", "m", "e", "i", "o", "u", "d", "h", "j"),
        audioToSpeak = "帮忙"
    ),
    Exercise(
        id = "u26_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "能帮 我倒 一 杯 温开水 吗",
        targetPinyin = "Néngbāng wǒdào yì bēi wēnkāishuǐ ma",
        targetTranslation = "Bisa bantu tuangkan saya segelas air matang hangat?",
        options = listOf(
            "Bisa bantu tuangkan saya segelas air matang hangat?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bisa bantu tuangkan saya segelas air matang hangat?",
        audioToSpeak = "能帮我倒一杯温开水吗。"
    ),
    Exercise(
        id = "u26_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "邻里之间 互相 帮忙 住着 才更 温暖",
        targetPinyin = "Línlǐzhījiān hùxiāng bāngmáng zhùzhe cáigèng wēnnuǎn",
        targetTranslation = "Sesama tetangga saling membantu membuat lingkungan lebih hangat.",
        options = listOf(
            "Sesama tetangga saling membantu membuat lingkungan lebih hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sesama tetangga saling membantu membuat lingkungan lebih hangat.",
        audioToSpeak = "邻里之间互相帮忙住着才更温暖。"
    ),
    Exercise(
        id = "u26_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "能帮 我倒 一 杯 温开水 吗",
        targetPinyin = "Néngbāng wǒdào yì bēi wēnkāishuǐ ma",
        targetTranslation = "Bisa bantu tuangkan saya segelas air matang hangat?",
        sentenceWithBlank = "Arti dari 「帮」 adalah ________.",
        options = listOf("membantu", "sakit", "nyaman", "kepala"),
        correctAnswer = "membantu",
        audioToSpeak = "能帮我倒一杯温开水吗。"
    ),
    Exercise(
        id = "u26_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bisa bantu tuangkan saya segelas air matang hangat?",
        targetHanzi = "能帮 我倒 一 杯 温开水 吗",
        targetPinyin = "Néngbāng wǒdào yì bēi wēnkāishuǐ ma",
        wordChips = listOf("能帮:Néngbāng", "吗:ma", "我倒:wǒdào", "杯:bēi", "温开水:wēnkāishuǐ", "一:yì"),
        correctAnswer = "能帮,我倒,一,杯,温开水,吗",
        illustrationRes = 0,
        audioToSpeak = "能帮我倒一杯温开水吗。"
    ),
    Exercise(
        id = "u26_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sesama tetangga saling membantu membuat lingkungan lebih hangat.",
        targetHanzi = "邻里之间 互相 帮忙 住着 才更 温暖",
        targetPinyin = "Línlǐzhījiān hùxiāng bāngmáng zhùzhe cáigèng wēnnuǎn",
        wordChips = listOf("邻里之间:Línlǐzhījiān", "才更:cáigèng", "帮忙:bāngmáng", "住着:zhùzhe", "温暖:wēnnuǎn", "互相:hùxiāng"),
        correctAnswer = "邻里之间,互相,帮忙,住着,才更,温暖",
        audioToSpeak = "邻里之间互相帮忙住着才更温暖。"
    )
)
