package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab118Stage2Part1Exercises = listOf(
    Exercise(
        id = "u118_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "家里没有大米了。",
        targetPinyin = "Jiālǐ méiyǒu dàmǐ le.",
        targetTranslation = "Di rumah sudah tidak ada beras.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("家里:Jiālǐ", "没有:méiyǒu", "了。:le.", "大米:dàmǐ"),
        correctAnswer = "家里,没有,大米,了。",
        audioToSpeak = "家里没有大米了。"
    ),
    Exercise(
        id = "u118_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "树上结满了果实。",
        targetPinyin = "Shùshàng jiémǎn le guǒshí.",
        targetTranslation = "Di atas pohon penuh dengan buah.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("果实。:guǒshí.", "树上:Shùshàng", "结满:jiémǎn", "了:le"),
        correctAnswer = "树上,结满,了,果实。",
        audioToSpeak = "树上结满了果实。"
    ),
    Exercise(
        id = "u118_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "家里没有大米了。",
        targetPinyin = "Jiālǐ méiyǒu dàmǐ le.",
        targetTranslation = "Di rumah sudah tidak ada beras.",
        sentenceWithBlank = "____ 没有 大米 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("家里:Jiālǐ", "了。:le.", "没有:méiyǒu", "大米:dàmǐ"),
        correctAnswer = "家里,了。",
        audioToSpeak = "家里没有大米了。"
    ),
    Exercise(
        id = "u118_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "树上结满了果实。",
        targetPinyin = "Shùshàng jiémǎn le guǒshí.",
        targetTranslation = "Di atas pohon penuh dengan buah.",
        sentenceWithBlank = "____ 结满 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("树上:Shùshàng", "果实。:guǒshí.", "结满:jiémǎn", "了:le"),
        correctAnswer = "树上,果实。",
        audioToSpeak = "树上结满了果实。"
    ),
    Exercise(
        id = "u118_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大米",
        targetPinyin = "dàmǐ",
        targetTranslation = "Beras",
        correctAnswer = "Beras",
        audioToSpeak = "大米",
        pictureOptions = listOf(
            PictureOption("u118_s2_p1_opt1_1", "Beras", "", R.drawable.art_food_rice, true),
            PictureOption("u118_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_cake, false),
            PictureOption("u118_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u118_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u118_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "果实",
        targetPinyin = "guǒshí",
        targetTranslation = "Buah",
        correctAnswer = "Buah",
        audioToSpeak = "果实",
        pictureOptions = listOf(
            PictureOption("u118_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u118_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u118_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u118_s2_p1_opt2_1", "Buah", "", R.drawable.art_eval_trophy, true)
        )
    ),

    Exercise(
        id = "u118_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s2_p1_m3_1", "大米", "dàmǐ", "Beras"),
            MatchPairItem("u118_s2_p1_m3_2", "果实", "guǒshí", "Buah")
        )
    ),

    Exercise(
        id = "u118_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Beras",
        sentenceWithBlank = "大米 (________)",
        targetHanzi = "大米",
        targetPinyin = "dàmǐ",
        correctAnswer = "dami",
        keyboardKeys = listOf("d", "a", "m", "i", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "大米"
    ),

    Exercise(
        id = "u118_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Buah",
        sentenceWithBlank = "果实 (________)",
        targetHanzi = "果实",
        targetPinyin = "guǒshí",
        correctAnswer = "guoshi",
        keyboardKeys = listOf("g", "u", "o", "s", "h", "i", "a", "e", "n", "t", "l", "m"),
        audioToSpeak = "果实"
    ),

    Exercise(
        id = "u118_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "家里 没有 大米 了。",
        targetPinyin = "Jiālǐ méiyǒu dàmǐ le.",
        targetTranslation = "Di rumah sudah tidak ada beras.",
        correctAnswer = "Di rumah sudah tidak ada beras.",
        audioToSpeak = "家里没有大米了。",
        options = listOf(
            "Di rumah sudah tidak ada beras.",
            "Setiap hari kami makan nasi dari beras.",
            "Musim gugur adalah musim yang baik untuk memanen buah.",
            "Pagi hari saya minum susu kedelai hangat."
        )
    ),

    Exercise(
        id = "u118_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "树上 结满 了 果实。",
        targetPinyin = "Shùshàng jiémǎn le guǒshí.",
        targetTranslation = "Di atas pohon penuh dengan buah.",
        correctAnswer = "Di atas pohon penuh dengan buah.",
        illustrationRes = 0,
        audioToSpeak = "树上结满了果实。",
        options = listOf(
            "Di atas pohon penuh dengan buah.",
            "Sepiring tahu ini sangat enak.",
            "Ayah suka sarapan cakwe dengan susu kedelai.",
            "Sup tahu buatan ibu sangat lezat."
        )
    ),

    Exercise(
        id = "u118_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di rumah sudah tidak ada beras.",
        targetHanzi = "家里 没有 大米 了。",
        targetPinyin = "Jiālǐ méiyǒu dàmǐ le.",
        wordChips = listOf("家里:Jiālǐ", "没有:méiyǒu", "了。:le.", "大米:dàmǐ"),
        correctAnswer = "家里,没有,大米,了。",
        illustrationRes = 0,
        audioToSpeak = "家里没有大米了。"
    ),

    Exercise(
        id = "u118_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di atas pohon penuh dengan buah.",
        targetHanzi = "树上 结满 了 果实。",
        targetPinyin = "Shùshàng jiémǎn le guǒshí.",
        wordChips = listOf("果实。:guǒshí.", "树上:Shùshàng", "结满:jiémǎn", "了:le"),
        correctAnswer = "树上,结满,了,果实。",
        audioToSpeak = "树上结满了果实。"
    )
)

val bab118Stage2Part2Exercises = listOf(
    Exercise(
        id = "u118_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "果实",
        targetPinyin = "guǒshí",
        targetTranslation = "Buah",
        correctAnswer = "Buah",
        audioToSpeak = "果实",
        pictureOptions = listOf(
            PictureOption("u118_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u118_s2_p2_opt1_1", "Buah", "", R.drawable.art_eval_trophy, true),
            PictureOption("u118_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u118_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u118_s2_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大米",
        targetPinyin = "dàmǐ",
        targetTranslation = "Beras",
        correctAnswer = "Beras",
        audioToSpeak = "大米",
        pictureOptions = listOf(
            PictureOption("u118_s2_p2_q2_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u118_s2_p2_q2_pc1_opt1", "nasi", "", R.drawable.art_food_cake, false),
            PictureOption("u118_s2_p2_q2_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u118_s2_p2_q2_pc1_opt3", "Beras", "", R.drawable.art_food_rice, true)
        )
    ),
    Exercise(
        id = "u118_s2_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u118_s2_p2_m2_1", "大米", "dàmǐ", "Beras"),
            MatchPairItem("u118_s2_p2_m2_2", "果实", "guǒshí", "Buah")
        )
    ),

    Exercise(
        id = "u118_s2_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "Buah",
        sentenceWithBlank = "果实 (________)",
        targetHanzi = "果实",
        targetPinyin = "guǒshí",
        correctAnswer = "guoshi",
        keyboardKeys = listOf("g", "u", "o", "s", "h", "i", "a", "e", "n", "t", "l", "m"),
        audioToSpeak = "果实"
    ),

    Exercise(
        id = "u118_s2_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 每天 都吃 大米 做的 饭。",
        targetPinyin = "Wǒmen měitiān dōuchī dàmǐ zuòde fàn.",
        targetTranslation = "Setiap hari kami makan nasi dari beras.",
        correctAnswer = "Setiap hari kami makan nasi dari beras.",
        audioToSpeak = "我们每天都吃大米做的饭。",
        options = listOf(
            "Setiap hari kami makan nasi dari beras.",
            "Musim gugur adalah musim yang baik untuk memanen buah.",
            "Pagi hari saya minum susu kedelai hangat.",
            "Sepiring tahu ini sangat enak."
        )
    ),

    Exercise(
        id = "u118_s2_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "秋天 是 收获 果实的 好 季节。",
        targetPinyin = "Qiūtiān shì shōuhuò guǒshíde hǎo jìjié.",
        targetTranslation = "Musim gugur adalah musim yang baik untuk memanen buah.",
        correctAnswer = "Musim gugur adalah musim yang baik untuk memanen buah.",
        illustrationRes = 0,
        audioToSpeak = "秋天是收获果实的好季节。",
        options = listOf(
            "Musim gugur adalah musim yang baik untuk memanen buah.",
            "Ayah suka sarapan cakwe dengan susu kedelai.",
            "Sup tahu buatan ibu sangat lezat.",
            "Postur tubuhnya sangat bagus."
        )
    ),

    Exercise(
        id = "u118_s2_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap hari kami makan nasi dari beras.",
        targetHanzi = "我们 每天 都吃 大米 做的 饭。",
        targetPinyin = "Wǒmen měitiān dōuchī dàmǐ zuòde fàn.",
        wordChips = listOf("都吃:dōuchī", "做的:zuòde", "每天:měitiān", "饭。:fàn.", "我们:Wǒmen", "大米:dàmǐ"),
        correctAnswer = "我们,每天,都吃,大米,做的,饭。",
        illustrationRes = 0,
        audioToSpeak = "我们每天都吃大米做的饭。"
    ),

    Exercise(
        id = "u118_s2_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim gugur adalah musim yang baik untuk memanen buah.",
        targetHanzi = "秋天 是 收获 果实的 好 季节。",
        targetPinyin = "Qiūtiān shì shōuhuò guǒshíde hǎo jìjié.",
        wordChips = listOf("收获:shōuhuò", "是:shì", "秋天:Qiūtiān", "果实的:guǒshíde", "好:hǎo", "季节。:jìjié."),
        correctAnswer = "秋天,是,收获,果实的,好,季节。",
        audioToSpeak = "秋天是收获果实的好季节。"
    )
)
