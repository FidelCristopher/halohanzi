package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab223Stage2Part1Exercises = listOf(
    Exercise(
        id = "u223_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "天气转暖山上的积雪开始慢慢融化",
        targetPinyin = "Tiānqì zhuǎnnuǎn shānshàng de jīxuě kāishǐ mànmàn rónghuà",
        targetTranslation = "Cuaca menghangat, salju di gunung mulai perlahan mencair.",
        dialogueSpeakerText = "请给我一瓶常温的矿泉水谢谢",
        dialogueSpeakerPinyin = "Qǐng gěi wǒ yì píng chángwēn de kuàngquánshuǐ xièxie",
        dialogueBlankIsFirst = true,
        wordChips = listOf("转暖:zhuǎnnuǎn", "融化:rónghuà", "慢慢:mànmàn", "天气:Tiānqì", "的:de", "山上:shānshàng", "积雪:jīxuě", "开始:kāishǐ"),
        correctAnswer = "天气,转暖,山上,的,积雪,开始,慢慢,融化",
        audioToSpeak = "天气转暖山上的积雪开始慢慢融化"
    ),
    Exercise(
        id = "u223_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请给我一瓶常温的矿泉水谢谢",
        targetPinyin = "Qǐng gěi wǒ yì píng chángwēn de kuàngquánshuǐ xièxie",
        targetTranslation = "Tolong beri saya sebotol air mineral suhu ruang, terima kasih.",
        dialogueSpeakerText = "天气转暖山上的积雪开始慢慢融化",
        dialogueSpeakerPinyin = "Tiānqì zhuǎnnuǎn shānshàng de jīxuě kāishǐ mànmàn rónghuà",
        dialogueBlankIsFirst = false,
        wordChips = listOf("瓶:píng", "请:Qǐng", "常温:chángwēn", "的:de", "我:wǒ", "谢谢:xièxie", "一:yì", "矿泉水:kuàngquánshuǐ", "给:gěi"),
        correctAnswer = "请,给,我,一,瓶,常温,的,矿泉水,谢谢",
        audioToSpeak = "请给我一瓶常温的矿泉水谢谢"
    ),
    Exercise(
        id = "u223_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "天气转暖山上的积雪开始慢慢融化",
        targetPinyin = "Tiānqì zhuǎnnuǎn shānshàng de jīxuě kāishǐ mànmàn rónghuà",
        targetTranslation = "Cuaca menghangat, salju di gunung mulai perlahan mencair.",
        sentenceWithBlank = "____ 转暖 山上 的 积雪 开始 慢慢 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("天气:Tiānqì", "融化:rónghuà", "转暖:zhuǎnnuǎn", "慢慢:mànmàn"),
        correctAnswer = "天气,融化",
        audioToSpeak = "天气转暖山上的积雪开始慢慢融化"
    ),
    Exercise(
        id = "u223_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请给我一瓶常温的矿泉水谢谢",
        targetPinyin = "Qǐng gěi wǒ yì píng chángwēn de kuàngquánshuǐ xièxie",
        targetTranslation = "Tolong beri saya sebotol air mineral suhu ruang, terima kasih.",
        sentenceWithBlank = "____ 给 我 一 瓶 常温 的 矿泉水 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "谢谢:xièxie", "瓶:píng", "常温:chángwēn"),
        correctAnswer = "请,谢谢",
        audioToSpeak = "请给我一瓶常温的矿泉水谢谢"
    ),
    Exercise(
        id = "u223_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "融化",
        targetPinyin = "rónghuà",
        targetTranslation = "mencair / meleleh",
        correctAnswer = "mencair / meleleh",
        audioToSpeak = "融化",
        pictureOptions = listOf(
            PictureOption("u223_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u223_s2_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u223_s2_p1_opt1_1", "mencair / meleleh", "", R.drawable.art_weather_snow, true),
            PictureOption("u223_s2_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u223_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常温",
        targetPinyin = "chángwēn",
        targetTranslation = "suhu ruang",
        correctAnswer = "suhu ruang",
        audioToSpeak = "常温",
        pictureOptions = listOf(
            PictureOption("u223_s2_p1_opt2_1", "suhu ruang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u223_s2_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u223_s2_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u223_s2_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u223_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "变质",
        targetPinyin = "biànzhì",
        targetTranslation = "basi / rusak mutunya",
        correctAnswer = "basi / rusak mutunya",
        audioToSpeak = "变质",
        pictureOptions = listOf(
            PictureOption("u223_s2_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u223_s2_p1_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u223_s2_p1_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u223_s2_p1_q3_pc1_opt3", "basi / rusak mutunya", "", R.drawable.art_mod_wrong, true)
        )
    ),
    Exercise(
        id = "u223_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u223_s2_p1_m3_1", "融化", "rónghuà", "mencair / meleleh"),
            MatchPairItem("u223_s2_p1_m3_2", "常温", "chángwēn", "suhu ruang"),
            MatchPairItem("u223_s2_p1_m3_3", "变质", "biànzhì", "basi / rusak mutunya")
        )
    ),

    Exercise(
        id = "u223_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencair / meleleh",
        sentenceWithBlank = "融化 (________)",
        targetHanzi = "融化",
        targetPinyin = "rónghuà",
        correctAnswer = "ronghua",
        keyboardKeys = listOf("r", "o", "n", "g", "h", "u", "a", "e", "i", "s", "t", "l"),
        audioToSpeak = "融化"
    ),

    Exercise(
        id = "u223_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suhu ruang",
        sentenceWithBlank = "常温 (________)",
        targetHanzi = "常温",
        targetPinyin = "chángwēn",
        correctAnswer = "changwen",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "w", "e", "i", "o", "u", "s", "t"),
        audioToSpeak = "常温"
    ),

    Exercise(
        id = "u223_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天气 转暖 山上 的 积雪 开始 慢慢 融化",
        targetPinyin = "Tiānqì zhuǎnnuǎn shānshàng de jīxuě kāishǐ mànmàn rónghuà",
        targetTranslation = "Cuaca menghangat, salju di gunung mulai perlahan mencair.",
        correctAnswer = "Cuaca menghangat, salju di gunung mulai perlahan mencair.",
        audioToSpeak = "天气转暖山上的积雪开始慢慢融化",
        options = listOf(
            "Cuaca menghangat, salju di gunung mulai perlahan mencair.",
            "Musim panas sisa makanan harus segera masuk kulkas agar tidak basi.",
            "Es krim kalau tidak segera dimakan akan meleleh.",
            "Bepergian ke luar negeri ingat bawa adaptor colokan universal."
        )
    ),

    Exercise(
        id = "u223_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 给 我 一 瓶 常温 的 矿泉水 谢谢",
        targetPinyin = "Qǐng gěi wǒ yì píng chángwēn de kuàngquánshuǐ xièxie",
        targetTranslation = "Tolong beri saya sebotol air mineral suhu ruang, terima kasih.",
        correctAnswer = "Tolong beri saya sebotol air mineral suhu ruang, terima kasih.",
        illustrationRes = 0,
        audioToSpeak = "请给我一瓶常温的矿泉水谢谢",
        options = listOf(
            "Tolong beri saya sebotol air mineral suhu ruang, terima kasih.",
            "Performa pendinginan laptop keluaran baru ini sangat unggul.",
            "Gizi cukup sangat krusial bagi tumbuh kembang fisik remaja.",
            "Ganti sudut pandang dan ubah pola pikir, masalah jadi sederhana."
        )
    ),

    Exercise(
        id = "u223_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Cuaca menghangat, salju di gunung mulai perlahan mencair.",
        targetHanzi = "天气 转暖 山上 的 积雪 开始 慢慢 融化",
        targetPinyin = "Tiānqì zhuǎnnuǎn shānshàng de jīxuě kāishǐ mànmàn rónghuà",
        wordChips = listOf("转暖:zhuǎnnuǎn", "融化:rónghuà", "慢慢:mànmàn", "天气:Tiānqì", "的:de", "山上:shānshàng", "积雪:jīxuě", "开始:kāishǐ"),
        correctAnswer = "天气,转暖,山上,的,积雪,开始,慢慢,融化",
        illustrationRes = 0,
        audioToSpeak = "天气转暖山上的积雪开始慢慢融化"
    ),

    Exercise(
        id = "u223_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong beri saya sebotol air mineral suhu ruang, terima kasih.",
        targetHanzi = "请 给 我 一 瓶 常温 的 矿泉水 谢谢",
        targetPinyin = "Qǐng gěi wǒ yì píng chángwēn de kuàngquánshuǐ xièxie",
        wordChips = listOf("瓶:píng", "请:Qǐng", "常温:chángwēn", "的:de", "我:wǒ", "谢谢:xièxie", "一:yì", "矿泉水:kuàngquánshuǐ", "给:gěi"),
        correctAnswer = "请,给,我,一,瓶,常温,的,矿泉水,谢谢",
        audioToSpeak = "请给我一瓶常温的矿泉水谢谢"
    )
)

val bab223Stage2Part2Exercises = listOf(
    Exercise(
        id = "u223_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常温",
        targetPinyin = "chángwēn",
        targetTranslation = "suhu ruang",
        correctAnswer = "suhu ruang",
        audioToSpeak = "常温",
        pictureOptions = listOf(
            PictureOption("u223_s2_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u223_s2_p2_opt1_1", "suhu ruang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u223_s2_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u223_s2_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u223_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "变质",
        targetPinyin = "biànzhì",
        targetTranslation = "basi / rusak mutunya",
        correctAnswer = "basi / rusak mutunya",
        audioToSpeak = "变质",
        pictureOptions = listOf(
            PictureOption("u223_s2_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u223_s2_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u223_s2_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u223_s2_p2_opt2_1", "basi / rusak mutunya", "", R.drawable.art_mod_wrong, true)
        )
    ),

    Exercise(
        id = "u223_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "融化",
        targetPinyin = "rónghuà",
        targetTranslation = "mencair / meleleh",
        correctAnswer = "mencair / meleleh",
        audioToSpeak = "融化",
        pictureOptions = listOf(
            PictureOption("u223_s2_p2_q3_pc1_opt2", "mencair / meleleh", "", R.drawable.art_weather_snow, true),
            PictureOption("u223_s2_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u223_s2_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u223_s2_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u223_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u223_s2_p2_m3_1", "融化", "rónghuà", "mencair / meleleh"),
            MatchPairItem("u223_s2_p2_m3_2", "常温", "chángwēn", "suhu ruang"),
            MatchPairItem("u223_s2_p2_m3_3", "变质", "biànzhì", "basi / rusak mutunya")
        )
    ),

    Exercise(
        id = "u223_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suhu ruang",
        sentenceWithBlank = "常温 (________)",
        targetHanzi = "常温",
        targetPinyin = "chángwēn",
        correctAnswer = "changwen",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "w", "e", "i", "o", "u", "s", "t"),
        audioToSpeak = "常温"
    ),

    Exercise(
        id = "u223_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "basi / rusak mutunya",
        sentenceWithBlank = "变质 (________)",
        targetHanzi = "变质",
        targetPinyin = "biànzhì",
        correctAnswer = "bianzhi",
        keyboardKeys = listOf("b", "i", "a", "n", "z", "h", "e", "o", "u", "g", "s", "t"),
        audioToSpeak = "变质"
    ),

    Exercise(
        id = "u223_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 剩菜 要 及时 放进 冰箱 防止 变质",
        targetPinyin = "Xiàtiān shèngcài yào jíshí fàngjìn bīngxiāng fángzhǐ biànzhì",
        targetTranslation = "Musim panas sisa makanan harus segera masuk kulkas agar tidak basi.",
        correctAnswer = "Musim panas sisa makanan harus segera masuk kulkas agar tidak basi.",
        audioToSpeak = "夏天剩菜要及时放进冰箱防止变质",
        options = listOf(
            "Musim panas sisa makanan harus segera masuk kulkas agar tidak basi.",
            "Es krim kalau tidak segera dimakan akan meleleh.",
            "Bepergian ke luar negeri ingat bawa adaptor colokan universal.",
            "Performa pendinginan laptop keluaran baru ini sangat unggul."
        )
    ),

    Exercise(
        id = "u223_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "冰淇淋 再 不 吃 就 要 融化 了",
        targetPinyin = "Bīngqílín zài bù chī jiù yào rónghuà le",
        targetTranslation = "Es krim kalau tidak segera dimakan akan meleleh.",
        correctAnswer = "Es krim kalau tidak segera dimakan akan meleleh.",
        illustrationRes = 0,
        audioToSpeak = "冰淇淋再不吃就要融化了",
        options = listOf(
            "Es krim kalau tidak segera dimakan akan meleleh.",
            "Gizi cukup sangat krusial bagi tumbuh kembang fisik remaja.",
            "Ganti sudut pandang dan ubah pola pikir, masalah jadi sederhana.",
            "Eksperimen seru membangkitkan kecintaan anak-anak pada sains."
        )
    ),

    Exercise(
        id = "u223_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim panas sisa makanan harus segera masuk kulkas agar tidak basi.",
        targetHanzi = "夏天 剩菜 要 及时 放进 冰箱 防止 变质",
        targetPinyin = "Xiàtiān shèngcài yào jíshí fàngjìn bīngxiāng fángzhǐ biànzhì",
        wordChips = listOf("剩菜:shèngcài", "放进:fàngjìn", "夏天:Xiàtiān", "要:yào", "防止:fángzhǐ", "冰箱:bīngxiāng", "变质:biànzhì", "及时:jíshí"),
        correctAnswer = "夏天,剩菜,要,及时,放进,冰箱,防止,变质",
        illustrationRes = 0,
        audioToSpeak = "夏天剩菜要及时放进冰箱防止变质"
    ),

    Exercise(
        id = "u223_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Es krim kalau tidak segera dimakan akan meleleh.",
        targetHanzi = "冰淇淋 再 不 吃 就 要 融化 了",
        targetPinyin = "Bīngqílín zài bù chī jiù yào rónghuà le",
        wordChips = listOf("不:bù", "了:le", "吃:chī", "就:jiù", "融化:rónghuà", "再:zài", "冰淇淋:Bīngqílín", "要:yào"),
        correctAnswer = "冰淇淋,再,不,吃,就,要,融化,了",
        audioToSpeak = "冰淇淋再不吃就要融化了"
    )
)
