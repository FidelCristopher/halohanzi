package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab179Stage1Part1Exercises = listOf(
    Exercise(
        id = "u179_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "两个颜色差别大。",
        targetPinyin = "Liǎng gè yánsè chābié dà.",
        targetTranslation = "Perbedaan kedua warna itu besar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("个:gè", "两:Liǎng", "大。:dà.", "差别:chābié", "颜色:yánsè"),
        correctAnswer = "两,个,颜色,差别,大。",
        audioToSpeak = "两个颜色差别大。"
    ),
    Exercise(
        id = "u179_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这里相对安静。",
        targetPinyin = "Zhè lǐ xiāngduì ānjìng.",
        targetTranslation = "Di sini relatif tenang.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("里:lǐ", "这:Zhè", "相对:xiāngduì", "安静。:ānjìng."),
        correctAnswer = "这,里,相对,安静。",
        audioToSpeak = "这里相对安静。"
    ),
    Exercise(
        id = "u179_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "两个颜色差别大。",
        targetPinyin = "Liǎng gè yánsè chābié dà.",
        targetTranslation = "Perbedaan kedua warna itu besar.",
        sentenceWithBlank = "____ 个 颜色 差别 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("两:Liǎng", "大。:dà.", "个:gè", "差别:chābié"),
        correctAnswer = "两,大。",
        audioToSpeak = "两个颜色差别大。"
    ),
    Exercise(
        id = "u179_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这里相对安静。",
        targetPinyin = "Zhè lǐ xiāngduì ānjìng.",
        targetTranslation = "Di sini relatif tenang.",
        sentenceWithBlank = "____ 里 相对 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "安静。:ānjìng.", "里:lǐ", "相对:xiāngduì"),
        correctAnswer = "这,安静。",
        audioToSpeak = "这里相对安静。"
    ),
    Exercise(
        id = "u179_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对比",
        targetPinyin = "duìbǐ",
        targetTranslation = "membandingkan",
        correctAnswer = "membandingkan",
        audioToSpeak = "对比",
        pictureOptions = listOf(
            PictureOption("u179_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u179_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u179_s1_p1_opt1_1", "membandingkan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u179_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u179_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "差别",
        targetPinyin = "chābié",
        targetTranslation = "perbedaan",
        correctAnswer = "perbedaan",
        audioToSpeak = "差别",
        pictureOptions = listOf(
            PictureOption("u179_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u179_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u179_s1_p1_opt2_1", "perbedaan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u179_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u179_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相对",
        targetPinyin = "xiāngduì",
        targetTranslation = "relatif; saling berhadapan",
        correctAnswer = "relatif; saling berhadapan",
        audioToSpeak = "相对",
        pictureOptions = listOf(
            PictureOption("u179_s1_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u179_s1_p1_q3_pc1_opt4", "relatif; saling berhadapan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u179_s1_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u179_s1_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u179_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s1_p1_m3_1", "对比", "duìbǐ", "membandingkan"),
            MatchPairItem("u179_s1_p1_m3_2", "差别", "chābié", "perbedaan"),
            MatchPairItem("u179_s1_p1_m3_3", "相对", "xiāngduì", "relatif; saling berhadapan")
        )
    ),

    Exercise(
        id = "u179_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membandingkan",
        sentenceWithBlank = "对比 (________)",
        targetHanzi = "对比",
        targetPinyin = "duìbǐ",
        correctAnswer = "duibi",
        keyboardKeys = listOf("d", "u", "i", "b", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "对比"
    ),

    Exercise(
        id = "u179_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perbedaan",
        sentenceWithBlank = "差别 (________)",
        targetHanzi = "差别",
        targetPinyin = "chābié",
        correctAnswer = "chabie",
        keyboardKeys = listOf("c", "h", "a", "b", "i", "e", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "差别"
    ),

    Exercise(
        id = "u179_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "两 个 颜色 差别 大。",
        targetPinyin = "Liǎng gè yánsè chābié dà.",
        targetTranslation = "Perbedaan kedua warna itu besar.",
        correctAnswer = "Perbedaan kedua warna itu besar.",
        audioToSpeak = "两个颜色差别大。",
        options = listOf(
            "Perbedaan kedua warna itu besar.",
            "Sifat mereka sangat mirip.",
            "Perumpamaan ini sangat bagus.",
            "Sebelumnya saya juga pernah menemui masalah serupa."
        )
    ),

    Exercise(
        id = "u179_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 里 相对 安静。",
        targetPinyin = "Zhè lǐ xiāngduì ānjìng.",
        targetTranslation = "Di sini relatif tenang.",
        correctAnswer = "Di sini relatif tenang.",
        illustrationRes = 0,
        audioToSpeak = "这里相对安静。",
        options = listOf(
            "Di sini relatif tenang.",
            "Sebelumnya saya juga pernah menemui masalah serupa.",
            "Kakak perempuan dan adik perempuan wajahnya sangat mirip.",
            "Suhu udara hari ini dua puluh derajat."
        )
    ),

    Exercise(
        id = "u179_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Perbedaan kedua warna itu besar.",
        targetHanzi = "两 个 颜色 差别 大。",
        targetPinyin = "Liǎng gè yánsè chābié dà.",
        wordChips = listOf("个:gè", "两:Liǎng", "大。:dà.", "差别:chābié", "颜色:yánsè"),
        correctAnswer = "两,个,颜色,差别,大。",
        illustrationRes = 0,
        audioToSpeak = "两个颜色差别大。"
    ),

    Exercise(
        id = "u179_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di sini relatif tenang.",
        targetHanzi = "这 里 相对 安静。",
        targetPinyin = "Zhè lǐ xiāngduì ānjìng.",
        wordChips = listOf("里:lǐ", "这:Zhè", "相对:xiāngduì", "安静。:ānjìng."),
        correctAnswer = "这,里,相对,安静。",
        audioToSpeak = "这里相对安静。"
    )
)

val bab179Stage1Part2Exercises = listOf(
    Exercise(
        id = "u179_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "差别",
        targetPinyin = "chābié",
        targetTranslation = "perbedaan",
        correctAnswer = "perbedaan",
        audioToSpeak = "差别",
        pictureOptions = listOf(
            PictureOption("u179_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u179_s1_p2_opt1_1", "perbedaan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u179_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u179_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u179_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "相对",
        targetPinyin = "xiāngduì",
        targetTranslation = "relatif; saling berhadapan",
        correctAnswer = "relatif; saling berhadapan",
        audioToSpeak = "相对",
        pictureOptions = listOf(
            PictureOption("u179_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u179_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u179_s1_p2_opt2_1", "relatif; saling berhadapan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u179_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u179_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对比",
        targetPinyin = "duìbǐ",
        targetTranslation = "membandingkan",
        correctAnswer = "membandingkan",
        audioToSpeak = "对比",
        pictureOptions = listOf(
            PictureOption("u179_s1_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u179_s1_p2_q3_pc1_opt1", "membandingkan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u179_s1_p2_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u179_s1_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u179_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u179_s1_p2_m3_1", "对比", "duìbǐ", "membandingkan"),
            MatchPairItem("u179_s1_p2_m3_2", "差别", "chābié", "perbedaan"),
            MatchPairItem("u179_s1_p2_m3_3", "相对", "xiāngduì", "relatif; saling berhadapan")
        )
    ),

    Exercise(
        id = "u179_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perbedaan",
        sentenceWithBlank = "差别 (________)",
        targetHanzi = "差别",
        targetPinyin = "chābié",
        correctAnswer = "chabie",
        keyboardKeys = listOf("c", "h", "a", "b", "i", "e", "o", "u", "n", "g", "s", "t"),
        audioToSpeak = "差别"
    ),

    Exercise(
        id = "u179_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "relatif; saling berhadapan",
        sentenceWithBlank = "相对 (________)",
        targetHanzi = "相对",
        targetPinyin = "xiāngduì",
        correctAnswer = "xiangdui",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "d", "u", "e", "o", "h", "s", "t"),
        audioToSpeak = "相对"
    ),

    Exercise(
        id = "u179_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 可以 对比 这 两本 书。",
        targetPinyin = "Wǒmen kěyǐ duìbǐ zhè liǎngběn shū.",
        targetTranslation = "Kita bisa membandingkan kedua buku ini.",
        correctAnswer = "Kita bisa membandingkan kedua buku ini.",
        audioToSpeak = "我们可以对比这两本书。",
        options = listOf(
            "Kita bisa membandingkan kedua buku ini.",
            "Perumpamaan ini sangat bagus.",
            "Sebelumnya saya juga pernah menemui masalah serupa.",
            "Kakak perempuan dan adik perempuan wajahnya sangat mirip."
        )
    ),

    Exercise(
        id = "u179_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 两种 方法 差别 不 大。",
        targetPinyin = "Zhè liǎngzhǒng fāngfǎ chābié bù dà.",
        targetTranslation = "Perbedaan kedua cara ini tidak besar.",
        correctAnswer = "Perbedaan kedua cara ini tidak besar.",
        illustrationRes = 0,
        audioToSpeak = "这两种方法差别不大。",
        options = listOf(
            "Perbedaan kedua cara ini tidak besar.",
            "Kakak perempuan dan adik perempuan wajahnya sangat mirip.",
            "Suhu udara hari ini dua puluh derajat.",
            "Tingkat kesulitan ujian kali ini tinggi."
        )
    ),

    Exercise(
        id = "u179_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita bisa membandingkan kedua buku ini.",
        targetHanzi = "我们 可以 对比 这 两本 书。",
        targetPinyin = "Wǒmen kěyǐ duìbǐ zhè liǎngběn shū.",
        wordChips = listOf("书。:shū.", "我们:Wǒmen", "可以:kěyǐ", "对比:duìbǐ", "这:zhè", "两本:liǎngběn"),
        correctAnswer = "我们,可以,对比,这,两本,书。",
        illustrationRes = 0,
        audioToSpeak = "我们可以对比这两本书。"
    ),

    Exercise(
        id = "u179_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Perbedaan kedua cara ini tidak besar.",
        targetHanzi = "这 两种 方法 差别 不 大。",
        targetPinyin = "Zhè liǎngzhǒng fāngfǎ chābié bù dà.",
        wordChips = listOf("差别:chābié", "大。:dà.", "方法:fāngfǎ", "这:Zhè", "两种:liǎngzhǒng", "不:bù"),
        correctAnswer = "这,两种,方法,差别,不,大。",
        audioToSpeak = "这两种方法差别不大。"
    )
)
