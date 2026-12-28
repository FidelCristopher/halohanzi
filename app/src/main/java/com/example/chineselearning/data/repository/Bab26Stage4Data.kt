package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 26 - Stage 4: Membantu & Tolong
 * Kosakata: 帮 (bāng), 帮忙 (bāngmáng)
 */

val bab26Stage4Part1Exercises = listOf(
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
            PictureOption("u26_s4_p1_p1_1", "membantu", "", R.drawable.art_two_friends, true),
            PictureOption("u26_s4_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u26_s4_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u26_s4_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u26_s4_p1_p2_1", "membantu / memberi pertolongan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u26_s4_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u26_s4_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u26_s4_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Sini saya bantu bawakan tasmu. (arti 帮 = ________)",
        options = listOf("membantu", "kepala", "sakit", "nyaman"),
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
        wordChips = listOf("我来:Wǒlái", "帮:bāng", "你:nǐ", "拿:ná", "包:bāo"),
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
        wordChips = listOf("谢谢:Xièxie", "你:nǐ", "过来:guòlái", "帮忙:bāngmáng"),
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
            PictureOption("u26_s4_p2_p1_1", "membantu", "", R.drawable.art_work_clipboard, true),
            PictureOption("u26_s4_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u26_s4_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u26_s4_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
            PictureOption("u26_s4_p2_p2_1", "membantu / memberi pertolongan", "", R.drawable.art_edu_study, true),
            PictureOption("u26_s4_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u26_s4_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u26_s4_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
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
        sentenceWithBlank = "Bisa bantu tuangkan saya segelas air matang hangat? (arti 帮 = ________)",
        options = listOf("membantu", "kepala", "sakit", "nyaman"),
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
        wordChips = listOf("能帮:Néngbāng", "我倒:wǒdào", "一:yì", "杯:bēi", "温开水:wēnkāishuǐ", "吗:ma"),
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
        wordChips = listOf("邻里之间:Línlǐzhījiān", "互相:hùxiāng", "帮忙:bāngmáng", "住着:zhùzhe", "才更:cáigèng", "温暖:wēnnuǎn"),
        correctAnswer = "邻里之间,互相,帮忙,住着,才更,温暖",
        audioToSpeak = "邻里之间互相帮忙住着才更温暖。"
    )
)
