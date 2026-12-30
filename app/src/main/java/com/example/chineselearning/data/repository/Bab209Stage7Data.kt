package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab209Stage7Part1Exercises = listOf(
    Exercise(
        id = "u209_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大伙儿齐心协力很快就把场地搭好了",
        targetPinyin = "Dàhuǒr qíxīnxiélì hěn kuài jiù bǎ chǎngdì dāhǎo le",
        targetTranslation = "Semua orang bahu-membahu dengan cepat menyiapkan lokasi acara.",
        dialogueSpeakerText = "几片落叶在清澈的湖面上轻轻漂着",
        dialogueSpeakerPinyin = "Jǐ piàn luòyè zài qīngchè de húmiàn shàng qīngqīng piāo zhe",
        dialogueBlankIsFirst = true,
        wordChips = listOf("就:jiù", "快:kuài", "把:bǎ", "了:le", "齐心协力:qíxīnxiélì", "搭好:dāhǎo", "场地:chǎngdì", "很:hěn", "大伙儿:Dàhuǒr"),
        correctAnswer = "大伙儿,齐心协力,很,快,就,把,场地,搭好,了",
        audioToSpeak = "大伙儿齐心协力很快就把场地搭好了"
    ),
    Exercise(
        id = "u209_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "几片落叶在清澈的湖面上轻轻漂着",
        targetPinyin = "Jǐ piàn luòyè zài qīngchè de húmiàn shàng qīngqīng piāo zhe",
        targetTranslation = "Beberapa lembar daun gugur mengapung pelan di permukaan danau jernih.",
        dialogueSpeakerText = "大伙儿齐心协力很快就把场地搭好了",
        dialogueSpeakerPinyin = "Dàhuǒr qíxīnxiélì hěn kuài jiù bǎ chǎngdì dāhǎo le",
        dialogueBlankIsFirst = false,
        wordChips = listOf("在:zài", "漂:piāo", "轻轻:qīngqīng", "上:shàng", "湖面:húmiàn", "几:Jǐ", "清澈:qīngchè", "片:piàn", "落叶:luòyè", "着:zhe", "的:de"),
        correctAnswer = "几,片,落叶,在,清澈,的,湖面,上,轻轻,漂,着",
        audioToSpeak = "几片落叶在清澈的湖面上轻轻漂着"
    ),
    Exercise(
        id = "u209_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大伙儿齐心协力很快就把场地搭好了",
        targetPinyin = "Dàhuǒr qíxīnxiélì hěn kuài jiù bǎ chǎngdì dāhǎo le",
        targetTranslation = "Semua orang bahu-membahu dengan cepat menyiapkan lokasi acara.",
        sentenceWithBlank = "____ 齐心协力 很 快 就 把 场地 搭好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大伙儿:Dàhuǒr", "了:le", "就:jiù", "快:kuài"),
        correctAnswer = "大伙儿,了",
        audioToSpeak = "大伙儿齐心协力很快就把场地搭好了"
    ),
    Exercise(
        id = "u209_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "几片落叶在清澈的湖面上轻轻漂着",
        targetPinyin = "Jǐ piàn luòyè zài qīngchè de húmiàn shàng qīngqīng piāo zhe",
        targetTranslation = "Beberapa lembar daun gugur mengapung pelan di permukaan danau jernih.",
        sentenceWithBlank = "____ 片 落叶 在 清澈 的 湖面 上 轻轻 漂 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("几:Jǐ", "着:zhe", "在:zài", "漂:piāo"),
        correctAnswer = "几,着",
        audioToSpeak = "几片落叶在清澈的湖面上轻轻漂着"
    ),
    Exercise(
        id = "u209_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大伙儿",
        targetPinyin = "dàhuǒr",
        targetTranslation = "semua orang / teman-teman",
        correctAnswer = "semua orang / teman-teman",
        audioToSpeak = "大伙儿",
        pictureOptions = listOf(
            PictureOption("u209_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u209_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u209_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u209_s7_p1_opt1_1", "semua orang / teman-teman", "", R.drawable.art_two_friends, true)
        )
    ),

    Exercise(
        id = "u209_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漂",
        targetPinyin = "piāo",
        targetTranslation = "mengapung / hanyut di air",
        correctAnswer = "mengapung / hanyut di air",
        audioToSpeak = "漂",
        pictureOptions = listOf(
            PictureOption("u209_s7_p1_opt2_1", "mengapung / hanyut di air", "", R.drawable.art_sport_swim, true),
            PictureOption("u209_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u209_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u209_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u209_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u209_s7_p1_m3_1", "大伙儿", "dàhuǒr", "semua orang / teman-teman"),
            MatchPairItem("u209_s7_p1_m3_2", "漂", "piāo", "mengapung / hanyut di air")
        )
    ),

    Exercise(
        id = "u209_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semua orang / teman-teman",
        sentenceWithBlank = "大伙儿 (________)",
        targetHanzi = "大伙儿",
        targetPinyin = "dàhuǒr",
        correctAnswer = "dahuor",
        keyboardKeys = listOf("d", "a", "h", "u", "o", "r", "e", "i", "n", "g", "s", "t"),
        audioToSpeak = "大伙儿"
    ),

    Exercise(
        id = "u209_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengapung / hanyut di air",
        sentenceWithBlank = "漂 (________)",
        targetHanzi = "漂",
        targetPinyin = "piāo",
        correctAnswer = "piao",
        keyboardKeys = listOf("p", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "漂"
    ),

    Exercise(
        id = "u209_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大伙儿 齐心协力 很 快 就 把 场地 搭好 了",
        targetPinyin = "Dàhuǒr qíxīnxiélì hěn kuài jiù bǎ chǎngdì dāhǎo le",
        targetTranslation = "Semua orang bahu-membahu dengan cepat menyiapkan lokasi acara.",
        correctAnswer = "Semua orang bahu-membahu dengan cepat menyiapkan lokasi acara.",
        audioToSpeak = "大伙儿齐心协力很快就把场地搭好了",
        options = listOf(
            "Semua orang bahu-membahu dengan cepat menyiapkan lokasi acara.",
            "Tolong segera berikan jawaban yang jelas kepada klien.",
            "Usulan yang tidak masuk akal ini mendapat penolakan semua orang.",
            "Kesempatan langka jangan sampai terlewat sia-sia."
        )
    ),

    Exercise(
        id = "u209_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "几 片 落叶 在 清澈 的 湖面 上 轻轻 漂 着",
        targetPinyin = "Jǐ piàn luòyè zài qīngchè de húmiàn shàng qīngqīng piāo zhe",
        targetTranslation = "Beberapa lembar daun gugur mengapung pelan di permukaan danau jernih.",
        correctAnswer = "Beberapa lembar daun gugur mengapung pelan di permukaan danau jernih.",
        illustrationRes = 0,
        audioToSpeak = "几片落叶在清澈的湖面上轻轻漂着",
        options = listOf(
            "Beberapa lembar daun gugur mengapung pelan di permukaan danau jernih.",
            "Di klub ini banyak jagoan bulu tangkis.",
            "Semua orang bahu-membahu dengan cepat menyiapkan lokasi acara.",
            "Sibuk seharian, teman-teman semua sudah bekerja keras."
        )
    ),

    Exercise(
        id = "u209_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua orang bahu-membahu dengan cepat menyiapkan lokasi acara.",
        targetHanzi = "大伙儿 齐心协力 很 快 就 把 场地 搭好 了",
        targetPinyin = "Dàhuǒr qíxīnxiélì hěn kuài jiù bǎ chǎngdì dāhǎo le",
        wordChips = listOf("就:jiù", "快:kuài", "把:bǎ", "了:le", "齐心协力:qíxīnxiélì", "搭好:dāhǎo", "场地:chǎngdì", "很:hěn", "大伙儿:Dàhuǒr"),
        correctAnswer = "大伙儿,齐心协力,很,快,就,把,场地,搭好,了",
        illustrationRes = 0,
        audioToSpeak = "大伙儿齐心协力很快就把场地搭好了"
    ),

    Exercise(
        id = "u209_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Beberapa lembar daun gugur mengapung pelan di permukaan danau jernih.",
        targetHanzi = "几 片 落叶 在 清澈 的 湖面 上 轻轻 漂 着",
        targetPinyin = "Jǐ piàn luòyè zài qīngchè de húmiàn shàng qīngqīng piāo zhe",
        wordChips = listOf("在:zài", "漂:piāo", "轻轻:qīngqīng", "上:shàng", "湖面:húmiàn", "几:Jǐ", "清澈:qīngchè", "片:piàn", "落叶:luòyè", "着:zhe", "的:de"),
        correctAnswer = "几,片,落叶,在,清澈,的,湖面,上,轻轻,漂,着",
        audioToSpeak = "几片落叶在清澈的湖面上轻轻漂着"
    )
)

val bab209Stage7Part2Exercises = listOf(
    Exercise(
        id = "u209_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "漂",
        targetPinyin = "piāo",
        targetTranslation = "mengapung / hanyut di air",
        correctAnswer = "mengapung / hanyut di air",
        audioToSpeak = "漂",
        pictureOptions = listOf(
            PictureOption("u209_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u209_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u209_s7_p2_opt1_1", "mengapung / hanyut di air", "", R.drawable.art_sport_swim, true),
            PictureOption("u209_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u209_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大伙儿",
        targetPinyin = "dàhuǒr",
        targetTranslation = "semua orang / teman-teman",
        correctAnswer = "semua orang / teman-teman",
        audioToSpeak = "大伙儿",
        pictureOptions = listOf(
            PictureOption("u209_s7_p2_q2_pc1_opt3", "semua orang / teman-teman", "", R.drawable.art_two_friends, true),
            PictureOption("u209_s7_p2_q2_pc1_opt4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u209_s7_p2_q2_pc1_opt1", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u209_s7_p2_q2_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u209_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u209_s7_p2_m2_1", "大伙儿", "dàhuǒr", "semua orang / teman-teman"),
            MatchPairItem("u209_s7_p2_m2_2", "漂", "piāo", "mengapung / hanyut di air")
        )
    ),

    Exercise(
        id = "u209_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengapung / hanyut di air",
        sentenceWithBlank = "漂 (________)",
        targetHanzi = "漂",
        targetPinyin = "piāo",
        correctAnswer = "piao",
        keyboardKeys = listOf("p", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "漂"
    ),

    Exercise(
        id = "u209_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "忙 了 一 天 大伙儿 都 辛苦 了",
        targetPinyin = "Máng le yì tiān dàhuǒr dōu xīnkǔ le",
        targetTranslation = "Sibuk seharian, teman-teman semua sudah bekerja keras.",
        correctAnswer = "Sibuk seharian, teman-teman semua sudah bekerja keras.",
        audioToSpeak = "忙了一天大伙儿都辛苦了",
        options = listOf(
            "Sibuk seharian, teman-teman semua sudah bekerja keras.",
            "Usulan yang tidak masuk akal ini mendapat penolakan semua orang.",
            "Kesempatan langka jangan sampai terlewat sia-sia.",
            "Kamu memakai kemeja biru muda ini terlihat sangat awet muda."
        )
    ),

    Exercise(
        id = "u209_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "塑料瓶 漂 在 河面 上 会 污染 环境",
        targetPinyin = "Sùliàopíng piāo zài hémiàn shàng huì wūrǎn huánjìng",
        targetTranslation = "Botol plastik yang mengapung di sungai mencemari lingkungan.",
        correctAnswer = "Botol plastik yang mengapung di sungai mencemari lingkungan.",
        illustrationRes = 0,
        audioToSpeak = "塑料瓶漂在河面上会污染环境",
        options = listOf(
            "Botol plastik yang mengapung di sungai mencemari lingkungan.",
            "Semua orang bahu-membahu dengan cepat menyiapkan lokasi acara.",
            "Beberapa lembar daun gugur mengapung pelan di permukaan danau jernih.",
            "Sibuk seharian, teman-teman semua sudah bekerja keras."
        )
    ),

    Exercise(
        id = "u209_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sibuk seharian, teman-teman semua sudah bekerja keras.",
        targetHanzi = "忙 了 一 天 大伙儿 都 辛苦 了",
        targetPinyin = "Máng le yì tiān dàhuǒr dōu xīnkǔ le",
        wordChips = listOf("都:dōu", "了:le", "了:le", "忙:Máng", "大伙儿:dàhuǒr", "辛苦:xīnkǔ", "天:tiān", "一:yì"),
        correctAnswer = "忙,了,一,天,大伙儿,都,辛苦,了",
        illustrationRes = 0,
        audioToSpeak = "忙了一天大伙儿都辛苦了"
    ),

    Exercise(
        id = "u209_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Botol plastik yang mengapung di sungai mencemari lingkungan.",
        targetHanzi = "塑料瓶 漂 在 河面 上 会 污染 环境",
        targetPinyin = "Sùliàopíng piāo zài hémiàn shàng huì wūrǎn huánjìng",
        wordChips = listOf("上:shàng", "漂:piāo", "塑料瓶:Sùliàopíng", "在:zài", "污染:wūrǎn", "会:huì", "河面:hémiàn", "环境:huánjìng"),
        correctAnswer = "塑料瓶,漂,在,河面,上,会,污染,环境",
        audioToSpeak = "塑料瓶漂在河面上会污染环境"
    )
)
