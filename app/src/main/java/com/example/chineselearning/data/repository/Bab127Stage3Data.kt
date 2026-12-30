package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab127Stage3Part1Exercises = listOf(
    Exercise(
        id = "u127_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "警察抓住了小偷。",
        targetPinyin = "Jǐngchá zhuā zhùle xiǎotōu.",
        targetTranslation = "Polisi menangkap pencuri itu.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("小偷。:xiǎotōu.", "警察:Jǐngchá", "抓:zhuā", "住了:zhùle"),
        correctAnswer = "警察,抓,住了,小偷。",
        audioToSpeak = "警察抓住了小偷。"
    ),
    Exercise(
        id = "u127_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里不能抽烟。",
        targetPinyin = "Zhèlǐ bùnéng chōu yān.",
        targetTranslation = "Di sini tidak boleh merokok.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("烟。:yān.", "这里:Zhèlǐ", "抽:chōu", "不能:bùnéng"),
        correctAnswer = "这里,不能,抽,烟。",
        audioToSpeak = "这里不能抽烟。"
    ),
    Exercise(
        id = "u127_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "警察抓住了小偷。",
        targetPinyin = "Jǐngchá zhuā zhùle xiǎotōu.",
        targetTranslation = "Polisi menangkap pencuri itu.",
        sentenceWithBlank = "____ 抓 住了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("警察:Jǐngchá", "小偷。:xiǎotōu.", "抓:zhuā", "住了:zhùle"),
        correctAnswer = "警察,小偷。",
        audioToSpeak = "警察抓住了小偷。"
    ),
    Exercise(
        id = "u127_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里不能抽烟。",
        targetPinyin = "Zhèlǐ bùnéng chōu yān.",
        targetTranslation = "Di sini tidak boleh merokok.",
        sentenceWithBlank = "____ 不能 抽 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这里:Zhèlǐ", "烟。:yān.", "抽:chōu", "不能:bùnéng"),
        correctAnswer = "这里,烟。",
        audioToSpeak = "这里不能抽烟。"
    ),
    Exercise(
        id = "u127_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抓",
        targetPinyin = "zhuā",
        targetTranslation = "meraih, menangkap",
        correctAnswer = "meraih, menangkap",
        audioToSpeak = "抓",
        pictureOptions = listOf(
            PictureOption("u127_s3_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u127_s3_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u127_s3_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u127_s3_p1_opt1_1", "meraih, menangkap", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u127_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抢",
        targetPinyin = "qiǎng",
        targetTranslation = "merebut",
        correctAnswer = "merebut",
        audioToSpeak = "抢",
        pictureOptions = listOf(
            PictureOption("u127_s3_p1_opt2_1", "merebut", "", R.drawable.art_eval_trophy, true),
            PictureOption("u127_s3_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u127_s3_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u127_s3_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u127_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抽",
        targetPinyin = "chōu",
        targetTranslation = "menarik keluar; merokok",
        correctAnswer = "menarik keluar; merokok",
        audioToSpeak = "抽",
        pictureOptions = listOf(
            PictureOption("u127_s3_p1_q3_pc1_opt4", "menarik keluar; merokok", "", R.drawable.art_pos_out, true),
            PictureOption("u127_s3_p1_q3_pc1_opt1", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u127_s3_p1_q3_pc1_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u127_s3_p1_q3_pc1_opt2", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u127_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s3_p1_m3_1", "抓", "zhuā", "meraih, menangkap"),
            MatchPairItem("u127_s3_p1_m3_2", "抢", "qiǎng", "merebut"),
            MatchPairItem("u127_s3_p1_m3_3", "抽", "chōu", "menarik keluar; merokok")
        )
    ),

    Exercise(
        id = "u127_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meraih, menangkap",
        sentenceWithBlank = "抓 (________)",
        targetHanzi = "抓",
        targetPinyin = "zhuā",
        correctAnswer = "zhua",
        keyboardKeys = listOf("z", "h", "u", "a", "e", "i", "o", "n", "g", "s", "t", "l"),
        audioToSpeak = "抓"
    ),

    Exercise(
        id = "u127_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merebut",
        sentenceWithBlank = "抢 (________)",
        targetHanzi = "抢",
        targetPinyin = "qiǎng",
        correctAnswer = "qiang",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "抢"
    ),

    Exercise(
        id = "u127_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "警察 抓 住了 小偷。",
        targetPinyin = "Jǐngchá zhuā zhùle xiǎotōu.",
        targetTranslation = "Polisi menangkap pencuri itu.",
        correctAnswer = "Polisi menangkap pencuri itu.",
        audioToSpeak = "警察抓住了小偷。",
        options = listOf(
            "Polisi menangkap pencuri itu.",
            "Saya tadi tidak sengaja menabrak meja.",
            "Di sini tidak boleh merokok.",
            "Dua anak sedang berebut satu mainan."
        )
    ),

    Exercise(
        id = "u127_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这里 不能 抽 烟。",
        targetPinyin = "Zhèlǐ bùnéng chōu yān.",
        targetTranslation = "Di sini tidak boleh merokok.",
        correctAnswer = "Di sini tidak boleh merokok.",
        illustrationRes = 0,
        audioToSpeak = "这里不能抽烟。",
        options = listOf(
            "Di sini tidak boleh merokok.",
            "Jalan licin, jangan sampai jatuh.",
            "Dia mahir dalam lomba lompat tinggi.",
            "Saya kemarin tidak sengaja menjatuhkan ponsel hingga rusak."
        )
    ),

    Exercise(
        id = "u127_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Polisi menangkap pencuri itu.",
        targetHanzi = "警察 抓 住了 小偷。",
        targetPinyin = "Jǐngchá zhuā zhùle xiǎotōu.",
        wordChips = listOf("小偷。:xiǎotōu.", "警察:Jǐngchá", "抓:zhuā", "住了:zhùle"),
        correctAnswer = "警察,抓,住了,小偷。",
        illustrationRes = 0,
        audioToSpeak = "警察抓住了小偷。"
    ),

    Exercise(
        id = "u127_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sini tidak boleh merokok.",
        targetHanzi = "这里 不能 抽 烟。",
        targetPinyin = "Zhèlǐ bùnéng chōu yān.",
        wordChips = listOf("烟。:yān.", "这里:Zhèlǐ", "抽:chōu", "不能:bùnéng"),
        correctAnswer = "这里,不能,抽,烟。",
        audioToSpeak = "这里不能抽烟。"
    )
)

val bab127Stage3Part2Exercises = listOf(
    Exercise(
        id = "u127_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抢",
        targetPinyin = "qiǎng",
        targetTranslation = "merebut",
        correctAnswer = "merebut",
        audioToSpeak = "抢",
        pictureOptions = listOf(
            PictureOption("u127_s3_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u127_s3_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u127_s3_p2_opt1_1", "merebut", "", R.drawable.art_etq_gift, true),
            PictureOption("u127_s3_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u127_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抽",
        targetPinyin = "chōu",
        targetTranslation = "menarik keluar; merokok",
        correctAnswer = "menarik keluar; merokok",
        audioToSpeak = "抽",
        pictureOptions = listOf(
            PictureOption("u127_s3_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u127_s3_p2_opt2_1", "menarik keluar; merokok", "", R.drawable.art_pos_out, true),
            PictureOption("u127_s3_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u127_s3_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u127_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抓",
        targetPinyin = "zhuā",
        targetTranslation = "meraih, menangkap",
        correctAnswer = "meraih, menangkap",
        audioToSpeak = "抓",
        pictureOptions = listOf(
            PictureOption("u127_s3_p2_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u127_s3_p2_q3_pc1_opt3", "meraih, menangkap", "", R.drawable.art_eval_trophy, true),
            PictureOption("u127_s3_p2_q3_pc1_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u127_s3_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u127_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u127_s3_p2_m3_1", "抓", "zhuā", "meraih, menangkap"),
            MatchPairItem("u127_s3_p2_m3_2", "抢", "qiǎng", "merebut"),
            MatchPairItem("u127_s3_p2_m3_3", "抽", "chōu", "menarik keluar; merokok")
        )
    ),

    Exercise(
        id = "u127_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merebut",
        sentenceWithBlank = "抢 (________)",
        targetHanzi = "抢",
        targetPinyin = "qiǎng",
        correctAnswer = "qiang",
        keyboardKeys = listOf("q", "i", "a", "n", "g", "e", "o", "u", "h", "s", "t", "l"),
        audioToSpeak = "抢"
    ),

    Exercise(
        id = "u127_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menarik keluar; merokok",
        sentenceWithBlank = "抽 (________)",
        targetHanzi = "抽",
        targetPinyin = "chōu",
        correctAnswer = "chou",
        keyboardKeys = listOf("c", "h", "o", "u", "a", "e", "i", "n", "g", "s", "t", "l"),
        audioToSpeak = "抽"
    ),

    Exercise(
        id = "u127_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "两个 孩子 正在 抢 一个 玩具。",
        targetPinyin = "Liǎnggè háizi zhèngzài qiǎng yígè wánjù.",
        targetTranslation = "Dua anak sedang berebut satu mainan.",
        correctAnswer = "Dua anak sedang berebut satu mainan.",
        audioToSpeak = "两个孩子正在抢一个玩具。",
        options = listOf(
            "Dua anak sedang berebut satu mainan.",
            "Polisi menangkap pencuri itu.",
            "Di sini tidak boleh merokok.",
            "Saya menyempatkan waktu untuk menjenguk kakek."
        )
    ),

    Exercise(
        id = "u127_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我 抽 空 去 看看 爷爷。",
        targetPinyin = "Wǒ chōu kòng qù kànkan yéye.",
        targetTranslation = "Saya menyempatkan waktu untuk menjenguk kakek.",
        correctAnswer = "Saya menyempatkan waktu untuk menjenguk kakek.",
        illustrationRes = 0,
        audioToSpeak = "我抽空去看看爷爷。",
        options = listOf(
            "Saya menyempatkan waktu untuk menjenguk kakek.",
            "Dia mahir dalam lomba lompat tinggi.",
            "Saya kemarin tidak sengaja menjatuhkan ponsel hingga rusak.",
            "Adik laki-laki meraih juara pertama di lomba lompat jauh."
        )
    ),

    Exercise(
        id = "u127_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dua anak sedang berebut satu mainan.",
        targetHanzi = "两个 孩子 正在 抢 一个 玩具。",
        targetPinyin = "Liǎnggè háizi zhèngzài qiǎng yígè wánjù.",
        wordChips = listOf("一个:yígè", "孩子:háizi", "两个:Liǎnggè", "正在:zhèngzài", "玩具。:wánjù.", "抢:qiǎng"),
        correctAnswer = "两个,孩子,正在,抢,一个,玩具。",
        illustrationRes = 0,
        audioToSpeak = "两个孩子正在抢一个玩具。"
    ),

    Exercise(
        id = "u127_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saya menyempatkan waktu untuk menjenguk kakek.",
        targetHanzi = "我 抽 空 去 看看 爷爷。",
        targetPinyin = "Wǒ chōu kòng qù kànkan yéye.",
        wordChips = listOf("去:qù", "爷爷。:yéye.", "我:Wǒ", "空:kòng", "看看:kànkan", "抽:chōu"),
        correctAnswer = "我,抽,空,去,看看,爷爷。",
        audioToSpeak = "我抽空去看看爷爷。"
    )
)
