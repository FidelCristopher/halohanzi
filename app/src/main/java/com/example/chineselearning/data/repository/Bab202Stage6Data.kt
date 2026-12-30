package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab202Stage6Part1Exercises = listOf(
    Exercise(
        id = "u202_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这顿午餐虽然简单但非常可口",
        targetPinyin = "Zhè dùn wǔcān suīrán jiǎndān dàn fēicháng kěkǒu",
        targetTranslation = "Makan siang ini meski sederhana tetapi sangat lezat.",
        dialogueSpeakerText = "早晚刷牙能保持口腔健康",
        dialogueSpeakerPinyin = "Zǎowǎn shuāyá néng bǎochí kǒuqiāng jiànkāng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("午餐:wǔcān", "顿:dùn", "虽然:suīrán", "但:dàn", "可口:kěkǒu", "这:Zhè", "非常:fēicháng", "简单:jiǎndān"),
        correctAnswer = "这,顿,午餐,虽然,简单,但,非常,可口",
        audioToSpeak = "这顿午餐虽然简单但非常可口"
    ),
    Exercise(
        id = "u202_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "早晚刷牙能保持口腔健康",
        targetPinyin = "Zǎowǎn shuāyá néng bǎochí kǒuqiāng jiànkāng",
        targetTranslation = "Sikat gigi pagi malam bisa menjaga kesehatan rongga mulut.",
        dialogueSpeakerText = "这顿午餐虽然简单但非常可口",
        dialogueSpeakerPinyin = "Zhè dùn wǔcān suīrán jiǎndān dàn fēicháng kěkǒu",
        dialogueBlankIsFirst = false,
        wordChips = listOf("刷牙:shuāyá", "能:néng", "保持:bǎochí", "口腔:kǒuqiāng", "早晚:Zǎowǎn", "健康:jiànkāng"),
        correctAnswer = "早晚,刷牙,能,保持,口腔,健康",
        audioToSpeak = "早晚刷牙能保持口腔健康"
    ),
    Exercise(
        id = "u202_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这顿午餐虽然简单但非常可口",
        targetPinyin = "Zhè dùn wǔcān suīrán jiǎndān dàn fēicháng kěkǒu",
        targetTranslation = "Makan siang ini meski sederhana tetapi sangat lezat.",
        sentenceWithBlank = "____ 顿 午餐 虽然 简单 但 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "可口:kěkǒu", "午餐:wǔcān", "顿:dùn"),
        correctAnswer = "这,可口",
        audioToSpeak = "这顿午餐虽然简单但非常可口"
    ),
    Exercise(
        id = "u202_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "早晚刷牙能保持口腔健康",
        targetPinyin = "Zǎowǎn shuāyá néng bǎochí kǒuqiāng jiànkāng",
        targetTranslation = "Sikat gigi pagi malam bisa menjaga kesehatan rongga mulut.",
        sentenceWithBlank = "____ 刷牙 能 保持 口腔 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("早晚:Zǎowǎn", "健康:jiànkāng", "刷牙:shuāyá", "能:néng"),
        correctAnswer = "早晚,健康",
        audioToSpeak = "早晚刷牙能保持口腔健康"
    ),
    Exercise(
        id = "u202_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可口",
        targetPinyin = "kěkǒu",
        targetTranslation = "lezat / nikmat",
        correctAnswer = "lezat / nikmat",
        audioToSpeak = "可口",
        pictureOptions = listOf(
            PictureOption("u202_s6_p1_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u202_s6_p1_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u202_s6_p1_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u202_s6_p1_opt1_1", "lezat / nikmat", "", R.drawable.art_food_restaurant, true)
        )
    ),

    Exercise(
        id = "u202_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "口腔",
        targetPinyin = "kǒuqiāng",
        targetTranslation = "rongga mulut",
        correctAnswer = "rongga mulut",
        audioToSpeak = "口腔",
        pictureOptions = listOf(
            PictureOption("u202_s6_p1_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u202_s6_p1_opt2_1", "rongga mulut", "", R.drawable.art_body_mouth, true),
            PictureOption("u202_s6_p1_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u202_s6_p1_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u202_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伤口",
        targetPinyin = "shāngkǒu",
        targetTranslation = "luka",
        correctAnswer = "luka",
        audioToSpeak = "伤口",
        pictureOptions = listOf(
            PictureOption("u202_s6_p1_q3_pc1_opt4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u202_s6_p1_q3_pc1_opt2", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u202_s6_p1_q3_pc1_opt3", "luka", "", R.drawable.art_med_headache, true),
            PictureOption("u202_s6_p1_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),
    Exercise(
        id = "u202_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u202_s6_p1_m3_1", "可口", "kěkǒu", "lezat / nikmat"),
            MatchPairItem("u202_s6_p1_m3_2", "口腔", "kǒuqiāng", "rongga mulut"),
            MatchPairItem("u202_s6_p1_m3_3", "伤口", "shāngkǒu", "luka")
        )
    ),

    Exercise(
        id = "u202_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lezat / nikmat",
        sentenceWithBlank = "可口 (________)",
        targetHanzi = "可口",
        targetPinyin = "kěkǒu",
        correctAnswer = "kekou",
        keyboardKeys = listOf("k", "e", "o", "u", "a", "i", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "可口"
    ),

    Exercise(
        id = "u202_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rongga mulut",
        sentenceWithBlank = "口腔 (________)",
        targetHanzi = "口腔",
        targetPinyin = "kǒuqiāng",
        correctAnswer = "kouqiang",
        keyboardKeys = listOf("k", "o", "u", "q", "i", "a", "n", "g", "e", "h", "s", "t"),
        audioToSpeak = "口腔"
    ),

    Exercise(
        id = "u202_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 顿 午餐 虽然 简单 但 非常 可口",
        targetPinyin = "Zhè dùn wǔcān suīrán jiǎndān dàn fēicháng kěkǒu",
        targetTranslation = "Makan siang ini meski sederhana tetapi sangat lezat.",
        correctAnswer = "Makan siang ini meski sederhana tetapi sangat lezat.",
        audioToSpeak = "这顿午餐虽然简单但非常可口",
        options = listOf(
            "Makan siang ini meski sederhana tetapi sangat lezat.",
            "Ibu membeli sepotong kain katun yang lembut.",
            "Jembatan batu ini meski tua tetapi masih sangat kokoh.",
            "Tugas yang diberikan guru sudah saya selesaikan."
        )
    ),

    Exercise(
        id = "u202_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "早晚 刷牙 能 保持 口腔 健康",
        targetPinyin = "Zǎowǎn shuāyá néng bǎochí kǒuqiāng jiànkāng",
        targetTranslation = "Sikat gigi pagi malam bisa menjaga kesehatan rongga mulut.",
        correctAnswer = "Sikat gigi pagi malam bisa menjaga kesehatan rongga mulut.",
        illustrationRes = 0,
        audioToSpeak = "早晚刷牙能保持口腔健康",
        options = listOf(
            "Sikat gigi pagi malam bisa menjaga kesehatan rongga mulut.",
            "Makan siang ini meski sederhana tetapi sangat lezat.",
            "Dokter dengan hati-hati membersihkan lukanya.",
            "Luka belum sembuh, saat mandi jangan kena air."
        )
    ),

    Exercise(
        id = "u202_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Makan siang ini meski sederhana tetapi sangat lezat.",
        targetHanzi = "这 顿 午餐 虽然 简单 但 非常 可口",
        targetPinyin = "Zhè dùn wǔcān suīrán jiǎndān dàn fēicháng kěkǒu",
        wordChips = listOf("午餐:wǔcān", "顿:dùn", "虽然:suīrán", "但:dàn", "可口:kěkǒu", "这:Zhè", "非常:fēicháng", "简单:jiǎndān"),
        correctAnswer = "这,顿,午餐,虽然,简单,但,非常,可口",
        illustrationRes = 0,
        audioToSpeak = "这顿午餐虽然简单但非常可口"
    ),

    Exercise(
        id = "u202_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sikat gigi pagi malam bisa menjaga kesehatan rongga mulut.",
        targetHanzi = "早晚 刷牙 能 保持 口腔 健康",
        targetPinyin = "Zǎowǎn shuāyá néng bǎochí kǒuqiāng jiànkāng",
        wordChips = listOf("刷牙:shuāyá", "能:néng", "保持:bǎochí", "口腔:kǒuqiāng", "早晚:Zǎowǎn", "健康:jiànkāng"),
        correctAnswer = "早晚,刷牙,能,保持,口腔,健康",
        audioToSpeak = "早晚刷牙能保持口腔健康"
    )
)

val bab202Stage6Part2Exercises = listOf(
    Exercise(
        id = "u202_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "口腔",
        targetPinyin = "kǒuqiāng",
        targetTranslation = "rongga mulut",
        correctAnswer = "rongga mulut",
        audioToSpeak = "口腔",
        pictureOptions = listOf(
            PictureOption("u202_s6_p2_opt1_1", "rongga mulut", "", R.drawable.art_body_mouth, true),
            PictureOption("u202_s6_p2_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u202_s6_p2_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u202_s6_p2_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u202_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伤口",
        targetPinyin = "shāngkǒu",
        targetTranslation = "luka",
        correctAnswer = "luka",
        audioToSpeak = "伤口",
        pictureOptions = listOf(
            PictureOption("u202_s6_p2_opt2_1", "luka", "", R.drawable.art_med_headache, true),
            PictureOption("u202_s6_p2_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u202_s6_p2_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u202_s6_p2_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u202_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "可口",
        targetPinyin = "kěkǒu",
        targetTranslation = "lezat / nikmat",
        correctAnswer = "lezat / nikmat",
        audioToSpeak = "可口",
        pictureOptions = listOf(
            PictureOption("u202_s6_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u202_s6_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u202_s6_p2_q3_pc1_opt2", "lezat / nikmat", "", R.drawable.art_food_restaurant, true),
            PictureOption("u202_s6_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u202_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u202_s6_p2_m3_1", "可口", "kěkǒu", "lezat / nikmat"),
            MatchPairItem("u202_s6_p2_m3_2", "口腔", "kǒuqiāng", "rongga mulut"),
            MatchPairItem("u202_s6_p2_m3_3", "伤口", "shāngkǒu", "luka")
        )
    ),

    Exercise(
        id = "u202_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rongga mulut",
        sentenceWithBlank = "口腔 (________)",
        targetHanzi = "口腔",
        targetPinyin = "kǒuqiāng",
        correctAnswer = "kouqiang",
        keyboardKeys = listOf("k", "o", "u", "q", "i", "a", "n", "g", "e", "h", "s", "t"),
        audioToSpeak = "口腔"
    ),

    Exercise(
        id = "u202_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luka",
        sentenceWithBlank = "伤口 (________)",
        targetHanzi = "伤口",
        targetPinyin = "shāngkǒu",
        correctAnswer = "shangkou",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "k", "o", "u", "e", "i", "t", "l"),
        audioToSpeak = "伤口"
    ),

    Exercise(
        id = "u202_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "医生 小心 地 给 他 清理 了 伤口",
        targetPinyin = "Yīshēng xiǎoxīn de gěi tā qīnglǐ le shāngkǒu",
        targetTranslation = "Dokter dengan hati-hati membersihkan lukanya.",
        correctAnswer = "Dokter dengan hati-hati membersihkan lukanya.",
        audioToSpeak = "医生小心地给他清理了伤口",
        options = listOf(
            "Dokter dengan hati-hati membersihkan lukanya.",
            "Jembatan batu ini meski tua tetapi masih sangat kokoh.",
            "Tugas yang diberikan guru sudah saya selesaikan.",
            "Silakan ke loket nomor tiga untuk mengurus pengembalian tiket."
        )
    ),

    Exercise(
        id = "u202_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "伤口 还没 愈合 洗澡 时 别 沾水",
        targetPinyin = "Shāngkǒu háiméi yùhé xǐzǎo shí bié zhānshuǐ",
        targetTranslation = "Luka belum sembuh, saat mandi jangan kena air.",
        correctAnswer = "Luka belum sembuh, saat mandi jangan kena air.",
        illustrationRes = 0,
        audioToSpeak = "伤口还没愈合洗澡时别沾水",
        options = listOf(
            "Luka belum sembuh, saat mandi jangan kena air.",
            "Sikat gigi pagi malam bisa menjaga kesehatan rongga mulut.",
            "Dokter dengan hati-hati membersihkan lukanya.",
            "Sekelompok semut sedang mengangkut remah roti."
        )
    ),

    Exercise(
        id = "u202_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dokter dengan hati-hati membersihkan lukanya.",
        targetHanzi = "医生 小心 地 给 他 清理 了 伤口",
        targetPinyin = "Yīshēng xiǎoxīn de gěi tā qīnglǐ le shāngkǒu",
        wordChips = listOf("地:de", "清理:qīnglǐ", "他:tā", "了:le", "给:gěi", "伤口:shāngkǒu", "小心:xiǎoxīn", "医生:Yīshēng"),
        correctAnswer = "医生,小心,地,给,他,清理,了,伤口",
        illustrationRes = 0,
        audioToSpeak = "医生小心地给他清理了伤口"
    ),

    Exercise(
        id = "u202_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Luka belum sembuh, saat mandi jangan kena air.",
        targetHanzi = "伤口 还没 愈合 洗澡 时 别 沾水",
        targetPinyin = "Shāngkǒu háiméi yùhé xǐzǎo shí bié zhānshuǐ",
        wordChips = listOf("沾水:zhānshuǐ", "愈合:yùhé", "洗澡:xǐzǎo", "还没:háiméi", "伤口:Shāngkǒu", "时:shí", "别:bié"),
        correctAnswer = "伤口,还没,愈合,洗澡,时,别,沾水",
        audioToSpeak = "伤口还没愈合洗澡时别沾水"
    )
)
