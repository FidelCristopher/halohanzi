package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab228Stage7Part1Exercises = listOf(
    Exercise(
        id = "u228_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "夏天我们一家人去了一座美丽的海岛度假",
        targetPinyin = "Xiàtiān wǒmen yìjiārén qù le yí zuò měilì de hǎi dǎo dùjià",
        targetTranslation = "Musim panas sekeluarga kami berlibur ke sebuah pulau indah.",
        dialogueSpeakerText = "煮饺子时看到饺子浮起来就快熟了",
        dialogueSpeakerPinyin = "Zhǔ jiǎozi shí kàndào jiǎozi fú qǐlái jiù kuài shú le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("夏天:Xiàtiān", "一家人:yìjiārén", "的:de", "座:zuò", "我们:wǒmen", "一:yí", "度假:dùjià", "海:hǎi", "去:qù", "了:le", "岛:dǎo", "美丽:měilì"),
        correctAnswer = "夏天,我们,一家人,去,了,一,座,美丽,的,海,岛,度假",
        audioToSpeak = "夏天我们一家人去了一座美丽的海岛度假"
    ),
    Exercise(
        id = "u228_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "煮饺子时看到饺子浮起来就快熟了",
        targetPinyin = "Zhǔ jiǎozi shí kàndào jiǎozi fú qǐlái jiù kuài shú le",
        targetTranslation = "Saat merebus pangsit, begitu mengapung berarti hampir matang.",
        dialogueSpeakerText = "夏天我们一家人去了一座美丽的海岛度假",
        dialogueSpeakerPinyin = "Xiàtiān wǒmen yìjiārén qù le yí zuò měilì de hǎi dǎo dùjià",
        dialogueBlankIsFirst = false,
        wordChips = listOf("快:kuài", "熟:shú", "了:le", "饺子:jiǎozi", "就:jiù", "看到:kàndào", "煮:Zhǔ", "时:shí", "起来:qǐlái", "饺子:jiǎozi", "浮:fú"),
        correctAnswer = "煮,饺子,时,看到,饺子,浮,起来,就,快,熟,了",
        audioToSpeak = "煮饺子时看到饺子浮起来就快熟了"
    ),
    Exercise(
        id = "u228_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "夏天我们一家人去了一座美丽的海岛度假",
        targetPinyin = "Xiàtiān wǒmen yìjiārén qù le yí zuò měilì de hǎi dǎo dùjià",
        targetTranslation = "Musim panas sekeluarga kami berlibur ke sebuah pulau indah.",
        sentenceWithBlank = "____ 我们 一家人 去 了 一 座 美丽 的 海 岛 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("夏天:Xiàtiān", "度假:dùjià", "一家人:yìjiārén", "的:de"),
        correctAnswer = "夏天,度假",
        audioToSpeak = "夏天我们一家人去了一座美丽的海岛度假"
    ),
    Exercise(
        id = "u228_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "煮饺子时看到饺子浮起来就快熟了",
        targetPinyin = "Zhǔ jiǎozi shí kàndào jiǎozi fú qǐlái jiù kuài shú le",
        targetTranslation = "Saat merebus pangsit, begitu mengapung berarti hampir matang.",
        sentenceWithBlank = "____ 饺子 时 看到 饺子 浮 起来 就 快 熟 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("煮:Zhǔ", "了:le", "快:kuài", "熟:shú"),
        correctAnswer = "煮,了",
        audioToSpeak = "煮饺子时看到饺子浮起来就快熟了"
    ),
    Exercise(
        id = "u228_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "岛",
        targetPinyin = "dǎo",
        targetTranslation = "pulau",
        correctAnswer = "pulau",
        audioToSpeak = "岛",
        pictureOptions = listOf(
            PictureOption("u228_s7_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u228_s7_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u228_s7_p1_opt1_1", "pulau", "", R.drawable.art_nature_flower, true),
            PictureOption("u228_s7_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u228_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浮",
        targetPinyin = "fú",
        targetTranslation = "mengapung",
        correctAnswer = "mengapung",
        audioToSpeak = "浮",
        pictureOptions = listOf(
            PictureOption("u228_s7_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u228_s7_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u228_s7_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u228_s7_p1_opt2_1", "mengapung", "", R.drawable.art_sport_swim, true)
        )
    ),

    Exercise(
        id = "u228_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u228_s7_p1_m3_1", "岛", "dǎo", "pulau"),
            MatchPairItem("u228_s7_p1_m3_2", "浮", "fú", "mengapung")
        )
    ),

    Exercise(
        id = "u228_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pulau",
        sentenceWithBlank = "岛 (________)",
        targetHanzi = "岛",
        targetPinyin = "dǎo",
        correctAnswer = "dao",
        keyboardKeys = listOf("d", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "岛"
    ),

    Exercise(
        id = "u228_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengapung",
        sentenceWithBlank = "浮 (________)",
        targetHanzi = "浮",
        targetPinyin = "fú",
        correctAnswer = "fu",
        keyboardKeys = listOf("f", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "浮"
    ),

    Exercise(
        id = "u228_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 我们 一家人 去 了 一 座 美丽 的 海 岛 度假",
        targetPinyin = "Xiàtiān wǒmen yìjiārén qù le yí zuò měilì de hǎi dǎo dùjià",
        targetTranslation = "Musim panas sekeluarga kami berlibur ke sebuah pulau indah.",
        correctAnswer = "Musim panas sekeluarga kami berlibur ke sebuah pulau indah.",
        audioToSpeak = "夏天我们一家人去了一座美丽的海岛度假",
        options = listOf(
            "Musim panas sekeluarga kami berlibur ke sebuah pulau indah.",
            "Sebelum check-in bagasi harap keluarkan powerbank untuk dibawa ke kabin.",
            "Selama liburan musim panas dia kerja paruh waktu di kafe melatih diri.",
            "Demi malam perayaan kampus semua rajin latihan setiap malam."
        )
    ),

    Exercise(
        id = "u228_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "煮 饺子 时 看到 饺子 浮 起来 就 快 熟 了",
        targetPinyin = "Zhǔ jiǎozi shí kàndào jiǎozi fú qǐlái jiù kuài shú le",
        targetTranslation = "Saat merebus pangsit, begitu mengapung berarti hampir matang.",
        correctAnswer = "Saat merebus pangsit, begitu mengapung berarti hampir matang.",
        illustrationRes = 0,
        audioToSpeak = "煮饺子时看到饺子浮起来就快熟了",
        options = listOf(
            "Saat merebus pangsit, begitu mengapung berarti hampir matang.",
            "Dia membacakan cerita pengantar tidur dengan suara lembut.",
            "Musim panas sekeluarga kami berlibur ke sebuah pulau indah.",
            "Udara di pulau kecil ini luar biasa segar dan sejuk."
        )
    ),

    Exercise(
        id = "u228_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Musim panas sekeluarga kami berlibur ke sebuah pulau indah.",
        targetHanzi = "夏天 我们 一家人 去 了 一 座 美丽 的 海 岛 度假",
        targetPinyin = "Xiàtiān wǒmen yìjiārén qù le yí zuò měilì de hǎi dǎo dùjià",
        wordChips = listOf("夏天:Xiàtiān", "一家人:yìjiārén", "的:de", "座:zuò", "我们:wǒmen", "一:yí", "度假:dùjià", "海:hǎi", "去:qù", "了:le", "岛:dǎo", "美丽:měilì"),
        correctAnswer = "夏天,我们,一家人,去,了,一,座,美丽,的,海,岛,度假",
        illustrationRes = 0,
        audioToSpeak = "夏天我们一家人去了一座美丽的海岛度假"
    ),

    Exercise(
        id = "u228_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat merebus pangsit, begitu mengapung berarti hampir matang.",
        targetHanzi = "煮 饺子 时 看到 饺子 浮 起来 就 快 熟 了",
        targetPinyin = "Zhǔ jiǎozi shí kàndào jiǎozi fú qǐlái jiù kuài shú le",
        wordChips = listOf("快:kuài", "熟:shú", "了:le", "饺子:jiǎozi", "就:jiù", "看到:kàndào", "煮:Zhǔ", "时:shí", "起来:qǐlái", "饺子:jiǎozi", "浮:fú"),
        correctAnswer = "煮,饺子,时,看到,饺子,浮,起来,就,快,熟,了",
        audioToSpeak = "煮饺子时看到饺子浮起来就快熟了"
    )
)

val bab228Stage7Part2Exercises = listOf(
    Exercise(
        id = "u228_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "浮",
        targetPinyin = "fú",
        targetTranslation = "mengapung",
        correctAnswer = "mengapung",
        audioToSpeak = "浮",
        pictureOptions = listOf(
            PictureOption("u228_s7_p2_opt1_1", "mengapung", "", R.drawable.art_sport_swim, true),
            PictureOption("u228_s7_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u228_s7_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u228_s7_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u228_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "岛",
        targetPinyin = "dǎo",
        targetTranslation = "pulau",
        correctAnswer = "pulau",
        audioToSpeak = "岛",
        pictureOptions = listOf(
            PictureOption("u228_s7_p2_q2_pc1_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u228_s7_p2_q2_pc1_opt2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u228_s7_p2_q2_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u228_s7_p2_q2_pc1_opt4", "pulau", "", R.drawable.art_nature_flower, true)
        )
    ),
    Exercise(
        id = "u228_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u228_s7_p2_m2_1", "岛", "dǎo", "pulau"),
            MatchPairItem("u228_s7_p2_m2_2", "浮", "fú", "mengapung")
        )
    ),

    Exercise(
        id = "u228_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengapung",
        sentenceWithBlank = "浮 (________)",
        targetHanzi = "浮",
        targetPinyin = "fú",
        correctAnswer = "fu",
        keyboardKeys = listOf("f", "u", "a", "e", "i", "o", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "浮"
    ),

    Exercise(
        id = "u228_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 小 岛 上 的 空气 格外 清新 宜人",
        targetPinyin = "Zhè zuò xiǎo dǎo shàng de kōngqì géwài qīngxīn yírén",
        targetTranslation = "Udara di pulau kecil ini luar biasa segar dan sejuk.",
        correctAnswer = "Udara di pulau kecil ini luar biasa segar dan sejuk.",
        audioToSpeak = "这座小岛上的空气格外清新宜人",
        options = listOf(
            "Udara di pulau kecil ini luar biasa segar dan sejuk.",
            "Selama liburan musim panas dia kerja paruh waktu di kafe melatih diri.",
            "Demi malam perayaan kampus semua rajin latihan setiap malam.",
            "Ingin mahir kaligrafi wajib tekun berlatih setiap hari."
        )
    ),

    Exercise(
        id = "u228_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "听 完 这 首 老歌 童年 的 回忆 浮 现 在 眼前",
        targetPinyin = "Tīng wán zhè shǒu lǎogē tóngnián de huíyì fú xiàn zài yǎnqián",
        targetTranslation = "Mendengar lagu lama ini kenangan masa kecil muncul kembali di benak.",
        correctAnswer = "Mendengar lagu lama ini kenangan masa kecil muncul kembali di benak.",
        illustrationRes = 0,
        audioToSpeak = "听完这首老歌童年的回忆浮现在眼前",
        options = listOf(
            "Mendengar lagu lama ini kenangan masa kecil muncul kembali di benak.",
            "Musim panas sekeluarga kami berlibur ke sebuah pulau indah.",
            "Saat merebus pangsit, begitu mengapung berarti hampir matang.",
            "Udara di pulau kecil ini luar biasa segar dan sejuk."
        )
    ),

    Exercise(
        id = "u228_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Udara di pulau kecil ini luar biasa segar dan sejuk.",
        targetHanzi = "这 座 小 岛 上 的 空气 格外 清新 宜人",
        targetPinyin = "Zhè zuò xiǎo dǎo shàng de kōngqì géwài qīngxīn yírén",
        wordChips = listOf("上:shàng", "小:xiǎo", "座:zuò", "这:Zhè", "格外:géwài", "的:de", "清新:qīngxīn", "岛:dǎo", "宜人:yírén", "空气:kōngqì"),
        correctAnswer = "这,座,小,岛,上,的,空气,格外,清新,宜人",
        illustrationRes = 0,
        audioToSpeak = "这座小岛上的空气格外清新宜人"
    ),

    Exercise(
        id = "u228_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendengar lagu lama ini kenangan masa kecil muncul kembali di benak.",
        targetHanzi = "听 完 这 首 老歌 童年 的 回忆 浮 现 在 眼前",
        targetPinyin = "Tīng wán zhè shǒu lǎogē tóngnián de huíyì fú xiàn zài yǎnqián",
        wordChips = listOf("在:zài", "完:wán", "回忆:huíyì", "眼前:yǎnqián", "浮:fú", "这:zhè", "首:shǒu", "童年:tóngnián", "听:Tīng", "老歌:lǎogē", "的:de", "现:xiàn"),
        correctAnswer = "听,完,这,首,老歌,童年,的,回忆,浮,现,在,眼前",
        audioToSpeak = "听完这首老歌童年的回忆浮现在眼前"
    )
)
