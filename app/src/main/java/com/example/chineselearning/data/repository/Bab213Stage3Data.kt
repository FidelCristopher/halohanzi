package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab213Stage3Part1Exercises = listOf(
    Exercise(
        id = "u213_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "今年夏天有许多精彩的国际体育赛事",
        targetPinyin = "Jīnnián xiàtiān yǒu xǔduō jīngcǎi de guójì tǐyù sàishì",
        targetTranslation = "Musim panas ini ada banyak turnamen olahraga internasional seru.",
        dialogueSpeakerText = "他代表学校参加了全国数学竞赛",
        dialogueSpeakerPinyin = "Tā dàibiǎo xuéxiào cānjiā le quánguó shùxué jìngsài",
        dialogueBlankIsFirst = true,
        wordChips = listOf("夏天:xiàtiān", "许多:xǔduō", "体育:tǐyù", "有:yǒu", "的:de", "国际:guójì", "精彩:jīngcǎi", "赛事:sàishì", "今年:Jīnnián"),
        correctAnswer = "今年,夏天,有,许多,精彩,的,国际,体育,赛事",
        audioToSpeak = "今年夏天有许多精彩的国际体育赛事"
    ),
    Exercise(
        id = "u213_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他代表学校参加了全国数学竞赛",
        targetPinyin = "Tā dàibiǎo xuéxiào cānjiā le quánguó shùxué jìngsài",
        targetTranslation = "Dia mewakili sekolah mengikuti kompetisi matematika nasional.",
        dialogueSpeakerText = "今年夏天有许多精彩的国际体育赛事",
        dialogueSpeakerPinyin = "Jīnnián xiàtiān yǒu xǔduō jīngcǎi de guójì tǐyù sàishì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "他:Tā", "全国:quánguó", "学校:xuéxiào", "竞赛:jìngsài", "数学:shùxué", "代表:dàibiǎo", "参加:cānjiā"),
        correctAnswer = "他,代表,学校,参加,了,全国,数学,竞赛",
        audioToSpeak = "他代表学校参加了全国数学竞赛"
    ),
    Exercise(
        id = "u213_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "今年夏天有许多精彩的国际体育赛事",
        targetPinyin = "Jīnnián xiàtiān yǒu xǔduō jīngcǎi de guójì tǐyù sàishì",
        targetTranslation = "Musim panas ini ada banyak turnamen olahraga internasional seru.",
        sentenceWithBlank = "____ 夏天 有 许多 精彩 的 国际 体育 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("今年:Jīnnián", "赛事:sàishì", "夏天:xiàtiān", "许多:xǔduō"),
        correctAnswer = "今年,赛事",
        audioToSpeak = "今年夏天有许多精彩的国际体育赛事"
    ),
    Exercise(
        id = "u213_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他代表学校参加了全国数学竞赛",
        targetPinyin = "Tā dàibiǎo xuéxiào cānjiā le quánguó shùxué jìngsài",
        targetTranslation = "Dia mewakili sekolah mengikuti kompetisi matematika nasional.",
        sentenceWithBlank = "____ 代表 学校 参加 了 全国 数学 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "竞赛:jìngsài", "了:le", "全国:quánguó"),
        correctAnswer = "他,竞赛",
        audioToSpeak = "他代表学校参加了全国数学竞赛"
    ),
    Exercise(
        id = "u213_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赛事",
        targetPinyin = "sàishì",
        targetTranslation = "turnamen",
        correctAnswer = "turnamen",
        audioToSpeak = "赛事",
        pictureOptions = listOf(
            PictureOption("u213_s3_p1_opt1_1", "turnamen", "", R.drawable.art_sport_soccer, true),
            PictureOption("u213_s3_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u213_s3_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u213_s3_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u213_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "竞赛",
        targetPinyin = "jìngsài",
        targetTranslation = "kompetisi / lomba",
        correctAnswer = "kompetisi / lomba",
        audioToSpeak = "竞赛",
        pictureOptions = listOf(
            PictureOption("u213_s3_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u213_s3_p1_opt2_1", "kompetisi / lomba", "", R.drawable.art_sport_soccer, true),
            PictureOption("u213_s3_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u213_s3_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u213_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场馆",
        targetPinyin = "chǎngguǎn",
        targetTranslation = "stadion / gedung olahraga",
        correctAnswer = "stadion / gedung olahraga",
        audioToSpeak = "场馆",
        pictureOptions = listOf(
            PictureOption("u213_s3_p1_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u213_s3_p1_q3_pc1_opt3", "stadion / gedung olahraga", "", R.drawable.art_sport_soccer, true),
            PictureOption("u213_s3_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u213_s3_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u213_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u213_s3_p1_m3_1", "赛事", "sàishì", "turnamen"),
            MatchPairItem("u213_s3_p1_m3_2", "竞赛", "jìngsài", "kompetisi / lomba"),
            MatchPairItem("u213_s3_p1_m3_3", "场馆", "chǎngguǎn", "stadion / gedung olahraga")
        )
    ),

    Exercise(
        id = "u213_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "turnamen",
        sentenceWithBlank = "赛事 (________)",
        targetHanzi = "赛事",
        targetPinyin = "sàishì",
        correctAnswer = "saishi",
        keyboardKeys = listOf("s", "a", "i", "h", "e", "o", "u", "n", "g", "t", "l", "m"),
        audioToSpeak = "赛事"
    ),

    Exercise(
        id = "u213_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kompetisi / lomba",
        sentenceWithBlank = "竞赛 (________)",
        targetHanzi = "竞赛",
        targetPinyin = "jìngsài",
        correctAnswer = "jingsai",
        keyboardKeys = listOf("j", "i", "n", "g", "s", "a", "e", "o", "u", "h", "t", "l"),
        audioToSpeak = "竞赛"
    ),

    Exercise(
        id = "u213_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "今年 夏天 有 许多 精彩 的 国际 体育 赛事",
        targetPinyin = "Jīnnián xiàtiān yǒu xǔduō jīngcǎi de guójì tǐyù sàishì",
        targetTranslation = "Musim panas ini ada banyak turnamen olahraga internasional seru.",
        correctAnswer = "Musim panas ini ada banyak turnamen olahraga internasional seru.",
        audioToSpeak = "今年夏天有许多精彩的国际体育赛事",
        options = listOf(
            "Musim panas ini ada banyak turnamen olahraga internasional seru.",
            "Selesai lari maraton melewati garis finis bisa dapat medali kenangan.",
            "Dia mewakili sekolah mengikuti kompetisi matematika nasional.",
            "Stadion modern ini mampu menampung tiga puluh ribu penonton."
        )
    ),

    Exercise(
        id = "u213_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 代表 学校 参加 了 全国 数学 竞赛",
        targetPinyin = "Tā dàibiǎo xuéxiào cānjiā le quánguó shùxué jìngsài",
        targetTranslation = "Dia mewakili sekolah mengikuti kompetisi matematika nasional.",
        correctAnswer = "Dia mewakili sekolah mengikuti kompetisi matematika nasional.",
        illustrationRes = 0,
        audioToSpeak = "他代表学校参加了全国数学竞赛",
        options = listOf(
            "Dia mewakili sekolah mengikuti kompetisi matematika nasional.",
            "Pelatih menyesuaikan strategi pertandingan saat jeda babak.",
            "Saat pemain tuan rumah masuk arena seluruh stadion bertepuk tangan meriah.",
            "Menghadiri acara resmi sebaiknya memakai busana yang rapi."
        )
    ),

    Exercise(
        id = "u213_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim panas ini ada banyak turnamen olahraga internasional seru.",
        targetHanzi = "今年 夏天 有 许多 精彩 的 国际 体育 赛事",
        targetPinyin = "Jīnnián xiàtiān yǒu xǔduō jīngcǎi de guójì tǐyù sàishì",
        wordChips = listOf("夏天:xiàtiān", "许多:xǔduō", "体育:tǐyù", "有:yǒu", "的:de", "国际:guójì", "精彩:jīngcǎi", "赛事:sàishì", "今年:Jīnnián"),
        correctAnswer = "今年,夏天,有,许多,精彩,的,国际,体育,赛事",
        illustrationRes = 0,
        audioToSpeak = "今年夏天有许多精彩的国际体育赛事"
    ),

    Exercise(
        id = "u213_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia mewakili sekolah mengikuti kompetisi matematika nasional.",
        targetHanzi = "他 代表 学校 参加 了 全国 数学 竞赛",
        targetPinyin = "Tā dàibiǎo xuéxiào cānjiā le quánguó shùxué jìngsài",
        wordChips = listOf("了:le", "他:Tā", "全国:quánguó", "学校:xuéxiào", "竞赛:jìngsài", "数学:shùxué", "代表:dàibiǎo", "参加:cānjiā"),
        correctAnswer = "他,代表,学校,参加,了,全国,数学,竞赛",
        audioToSpeak = "他代表学校参加了全国数学竞赛"
    )
)

val bab213Stage3Part2Exercises = listOf(
    Exercise(
        id = "u213_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "竞赛",
        targetPinyin = "jìngsài",
        targetTranslation = "kompetisi / lomba",
        correctAnswer = "kompetisi / lomba",
        audioToSpeak = "竞赛",
        pictureOptions = listOf(
            PictureOption("u213_s3_p2_opt1_1", "kompetisi / lomba", "", R.drawable.art_sport_soccer, true),
            PictureOption("u213_s3_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u213_s3_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u213_s3_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u213_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场馆",
        targetPinyin = "chǎngguǎn",
        targetTranslation = "stadion / gedung olahraga",
        correctAnswer = "stadion / gedung olahraga",
        audioToSpeak = "场馆",
        pictureOptions = listOf(
            PictureOption("u213_s3_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u213_s3_p2_opt2_1", "stadion / gedung olahraga", "", R.drawable.art_sport_soccer, true),
            PictureOption("u213_s3_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u213_s3_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u213_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "赛事",
        targetPinyin = "sàishì",
        targetTranslation = "turnamen",
        correctAnswer = "turnamen",
        audioToSpeak = "赛事",
        pictureOptions = listOf(
            PictureOption("u213_s3_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u213_s3_p2_q3_pc1_opt4", "turnamen", "", R.drawable.art_sport_soccer, true),
            PictureOption("u213_s3_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u213_s3_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u213_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u213_s3_p2_m3_1", "赛事", "sàishì", "turnamen"),
            MatchPairItem("u213_s3_p2_m3_2", "竞赛", "jìngsài", "kompetisi / lomba"),
            MatchPairItem("u213_s3_p2_m3_3", "场馆", "chǎngguǎn", "stadion / gedung olahraga")
        )
    ),

    Exercise(
        id = "u213_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kompetisi / lomba",
        sentenceWithBlank = "竞赛 (________)",
        targetHanzi = "竞赛",
        targetPinyin = "jìngsài",
        correctAnswer = "jingsai",
        keyboardKeys = listOf("j", "i", "n", "g", "s", "a", "e", "o", "u", "h", "t", "l"),
        audioToSpeak = "竞赛"
    ),

    Exercise(
        id = "u213_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "stadion / gedung olahraga",
        sentenceWithBlank = "场馆 (________)",
        targetHanzi = "场馆",
        targetPinyin = "chǎngguǎn",
        correctAnswer = "changguan",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "u", "e", "i", "o", "s", "t", "l"),
        audioToSpeak = "场馆"
    ),

    Exercise(
        id = "u213_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 现代化 体育 场馆 能 容纳 三万 观众",
        targetPinyin = "Zhè zuò xiàndàihuà tǐyù chǎngguǎn néng róngnà sānwàn guānzhòng",
        targetTranslation = "Stadion modern ini mampu menampung tiga puluh ribu penonton.",
        correctAnswer = "Stadion modern ini mampu menampung tiga puluh ribu penonton.",
        audioToSpeak = "这座现代化体育场馆能容纳三万观众",
        options = listOf(
            "Stadion modern ini mampu menampung tiga puluh ribu penonton.",
            "Musim panas ini ada banyak turnamen olahraga internasional seru.",
            "Dia mewakili sekolah mengikuti kompetisi matematika nasional.",
            "Akhir pekan gedung olahraga sekitar buka gratis untuk warga."
        )
    ),

    Exercise(
        id = "u213_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "周末 附近 的 运动 场馆 免费 向 市民 开放",
        targetPinyin = "Zhōumò fùjìn de yùndòng chǎngguǎn miǎnfèi xiàng shìmín kāifàng",
        targetTranslation = "Akhir pekan gedung olahraga sekitar buka gratis untuk warga.",
        correctAnswer = "Akhir pekan gedung olahraga sekitar buka gratis untuk warga.",
        illustrationRes = 0,
        audioToSpeak = "周末附近的运动场馆免费向市民开放",
        options = listOf(
            "Akhir pekan gedung olahraga sekitar buka gratis untuk warga.",
            "Saat pemain tuan rumah masuk arena seluruh stadion bertepuk tangan meriah.",
            "Menghadiri acara resmi sebaiknya memakai busana yang rapi.",
            "Menyusun strategi belajar yang tepat membuat efisiensi berlipat ganda."
        )
    ),

    Exercise(
        id = "u213_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Stadion modern ini mampu menampung tiga puluh ribu penonton.",
        targetHanzi = "这 座 现代化 体育 场馆 能 容纳 三万 观众",
        targetPinyin = "Zhè zuò xiàndàihuà tǐyù chǎngguǎn néng róngnà sānwàn guānzhòng",
        wordChips = listOf("座:zuò", "能:néng", "观众:guānzhòng", "现代化:xiàndàihuà", "场馆:chǎngguǎn", "体育:tǐyù", "三万:sānwàn", "容纳:róngnà", "这:Zhè"),
        correctAnswer = "这,座,现代化,体育,场馆,能,容纳,三万,观众",
        illustrationRes = 0,
        audioToSpeak = "这座现代化体育场馆能容纳三万观众"
    ),

    Exercise(
        id = "u213_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan gedung olahraga sekitar buka gratis untuk warga.",
        targetHanzi = "周末 附近 的 运动 场馆 免费 向 市民 开放",
        targetPinyin = "Zhōumò fùjìn de yùndòng chǎngguǎn miǎnfèi xiàng shìmín kāifàng",
        wordChips = listOf("附近:fùjìn", "场馆:chǎngguǎn", "市民:shìmín", "周末:Zhōumò", "免费:miǎnfèi", "的:de", "开放:kāifàng", "向:xiàng", "运动:yùndòng"),
        correctAnswer = "周末,附近,的,运动,场馆,免费,向,市民,开放",
        audioToSpeak = "周末附近的运动场馆免费向市民开放"
    )
)
