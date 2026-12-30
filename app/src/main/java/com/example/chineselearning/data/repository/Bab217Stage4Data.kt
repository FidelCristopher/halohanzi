package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab217Stage4Part1Exercises = listOf(
    Exercise(
        id = "u217_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家咖啡馆的阅读氛围非常安静舒适",
        targetPinyin = "Zhèjiā kāfēiguǎn de yuèdú fēnwéi fēicháng ānjìng shūshì",
        targetTranslation = "Suasana membaca di kafe ini sangat tenang dan nyaman.",
        dialogueSpeakerText = "音乐一响起聚会的气氛立刻热闹起来",
        dialogueSpeakerPinyin = "Yīnyuè yì xiǎngqǐ jùhuì de qìfēn lìkè rènao qǐlái",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "非常:fēicháng", "这家:Zhèjiā", "舒适:shūshì", "安静:ānjìng", "氛围:fēnwéi", "阅读:yuèdú", "咖啡馆:kāfēiguǎn"),
        correctAnswer = "这家,咖啡馆,的,阅读,氛围,非常,安静,舒适",
        audioToSpeak = "这家咖啡馆的阅读氛围非常安静舒适"
    ),
    Exercise(
        id = "u217_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "音乐一响起聚会的气氛立刻热闹起来",
        targetPinyin = "Yīnyuè yì xiǎngqǐ jùhuì de qìfēn lìkè rènao qǐlái",
        targetTranslation = "Begitu musik berbunyi suasana pesta langsung meriah.",
        dialogueSpeakerText = "这家咖啡馆的阅读氛围非常安静舒适",
        dialogueSpeakerPinyin = "Zhèjiā kāfēiguǎn de yuèdú fēnwéi fēicháng ānjìng shūshì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("立刻:lìkè", "响起:xiǎngqǐ", "音乐:Yīnyuè", "聚会:jùhuì", "的:de", "气氛:qìfēn", "起来:qǐlái", "热闹:rènao", "一:yì"),
        correctAnswer = "音乐,一,响起,聚会,的,气氛,立刻,热闹,起来",
        audioToSpeak = "音乐一响起聚会的气氛立刻热闹起来"
    ),
    Exercise(
        id = "u217_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家咖啡馆的阅读氛围非常安静舒适",
        targetPinyin = "Zhèjiā kāfēiguǎn de yuèdú fēnwéi fēicháng ānjìng shūshì",
        targetTranslation = "Suasana membaca di kafe ini sangat tenang dan nyaman.",
        sentenceWithBlank = "____ 咖啡馆 的 阅读 氛围 非常 安静 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这家:Zhèjiā", "舒适:shūshì", "的:de", "非常:fēicháng"),
        correctAnswer = "这家,舒适",
        audioToSpeak = "这家咖啡馆的阅读氛围非常安静舒适"
    ),
    Exercise(
        id = "u217_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "音乐一响起聚会的气氛立刻热闹起来",
        targetPinyin = "Yīnyuè yì xiǎngqǐ jùhuì de qìfēn lìkè rènao qǐlái",
        targetTranslation = "Begitu musik berbunyi suasana pesta langsung meriah.",
        sentenceWithBlank = "____ 一 响起 聚会 的 气氛 立刻 热闹 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("音乐:Yīnyuè", "起来:qǐlái", "立刻:lìkè", "响起:xiǎngqǐ"),
        correctAnswer = "音乐,起来",
        audioToSpeak = "音乐一响起聚会的气氛立刻热闹起来"
    ),
    Exercise(
        id = "u217_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "氛围",
        targetPinyin = "fēnwéi",
        targetTranslation = "suasana / atmosfer",
        correctAnswer = "suasana / atmosfer",
        audioToSpeak = "氛围",
        pictureOptions = listOf(
            PictureOption("u217_s4_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u217_s4_p1_opt1_1", "suasana / atmosfer", "", R.drawable.art_weather_sunny, true),
            PictureOption("u217_s4_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u217_s4_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u217_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "气氛",
        targetPinyin = "qìfēn",
        targetTranslation = "suasana (acara/ruangan)",
        correctAnswer = "suasana (acara/ruangan)",
        audioToSpeak = "气氛",
        pictureOptions = listOf(
            PictureOption("u217_s4_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u217_s4_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u217_s4_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u217_s4_p1_opt2_1", "suasana (acara/ruangan)", "", R.drawable.art_weather_sunny, true)
        )
    ),

    Exercise(
        id = "u217_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暴露",
        targetPinyin = "bàolù",
        targetTranslation = "terpapar / terbongkar",
        correctAnswer = "terpapar / terbongkar",
        audioToSpeak = "暴露",
        pictureOptions = listOf(
            PictureOption("u217_s4_p1_q3_pc1_opt3", "terpapar / terbongkar", "", R.drawable.art_pos_out, true),
            PictureOption("u217_s4_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u217_s4_p1_q3_pc1_opt4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u217_s4_p1_q3_pc1_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u217_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u217_s4_p1_m3_1", "氛围", "fēnwéi", "suasana / atmosfer"),
            MatchPairItem("u217_s4_p1_m3_2", "气氛", "qìfēn", "suasana (acara/ruangan)"),
            MatchPairItem("u217_s4_p1_m3_3", "暴露", "bàolù", "terpapar / terbongkar")
        )
    ),

    Exercise(
        id = "u217_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suasana / atmosfer",
        sentenceWithBlank = "氛围 (________)",
        targetHanzi = "氛围",
        targetPinyin = "fēnwéi",
        correctAnswer = "fenwei",
        keyboardKeys = listOf("f", "e", "n", "w", "i", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "氛围"
    ),

    Exercise(
        id = "u217_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suasana (acara/ruangan)",
        sentenceWithBlank = "气氛 (________)",
        targetHanzi = "气氛",
        targetPinyin = "qìfēn",
        correctAnswer = "qifen",
        keyboardKeys = listOf("q", "i", "f", "e", "n", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "气氛"
    ),

    Exercise(
        id = "u217_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 咖啡馆 的 阅读 氛围 非常 安静 舒适",
        targetPinyin = "Zhèjiā kāfēiguǎn de yuèdú fēnwéi fēicháng ānjìng shūshì",
        targetTranslation = "Suasana membaca di kafe ini sangat tenang dan nyaman.",
        correctAnswer = "Suasana membaca di kafe ini sangat tenang dan nyaman.",
        audioToSpeak = "这家咖啡馆的阅读氛围非常安静舒适",
        options = listOf(
            "Suasana membaca di kafe ini sangat tenang dan nyaman.",
            "Fotosintesis tumbuhan hijau melepaskan banyak oksigen.",
            "Sekarang memasak di dapur umumnya memakai gas alam yang bersih.",
            "Udara puncak gunung tipis, kadar oksigen lebih rendah."
        )
    ),

    Exercise(
        id = "u217_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "音乐 一 响起 聚会 的 气氛 立刻 热闹 起来",
        targetPinyin = "Yīnyuè yì xiǎngqǐ jùhuì de qìfēn lìkè rènao qǐlái",
        targetTranslation = "Begitu musik berbunyi suasana pesta langsung meriah.",
        correctAnswer = "Begitu musik berbunyi suasana pesta langsung meriah.",
        illustrationRes = 0,
        audioToSpeak = "音乐一响起聚会的气氛立刻热闹起来",
        options = listOf(
            "Begitu musik berbunyi suasana pesta langsung meriah.",
            "Suasana kerja tim perusahaan selain santai juga efisien.",
            "Mendengar libur wajahnya menampakkan senyum gembira.",
            "Pagi buta di atas daun bergantung tetesan embun bening."
        )
    ),

    Exercise(
        id = "u217_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Suasana membaca di kafe ini sangat tenang dan nyaman.",
        targetHanzi = "这家 咖啡馆 的 阅读 氛围 非常 安静 舒适",
        targetPinyin = "Zhèjiā kāfēiguǎn de yuèdú fēnwéi fēicháng ānjìng shūshì",
        wordChips = listOf("的:de", "非常:fēicháng", "这家:Zhèjiā", "舒适:shūshì", "安静:ānjìng", "氛围:fēnwéi", "阅读:yuèdú", "咖啡馆:kāfēiguǎn"),
        correctAnswer = "这家,咖啡馆,的,阅读,氛围,非常,安静,舒适",
        illustrationRes = 0,
        audioToSpeak = "这家咖啡馆的阅读氛围非常安静舒适"
    ),

    Exercise(
        id = "u217_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Begitu musik berbunyi suasana pesta langsung meriah.",
        targetHanzi = "音乐 一 响起 聚会 的 气氛 立刻 热闹 起来",
        targetPinyin = "Yīnyuè yì xiǎngqǐ jùhuì de qìfēn lìkè rènao qǐlái",
        wordChips = listOf("立刻:lìkè", "响起:xiǎngqǐ", "音乐:Yīnyuè", "聚会:jùhuì", "的:de", "气氛:qìfēn", "起来:qǐlái", "热闹:rènao", "一:yì"),
        correctAnswer = "音乐,一,响起,聚会,的,气氛,立刻,热闹,起来",
        audioToSpeak = "音乐一响起聚会的气氛立刻热闹起来"
    )
)

val bab217Stage4Part2Exercises = listOf(
    Exercise(
        id = "u217_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "气氛",
        targetPinyin = "qìfēn",
        targetTranslation = "suasana (acara/ruangan)",
        correctAnswer = "suasana (acara/ruangan)",
        audioToSpeak = "气氛",
        pictureOptions = listOf(
            PictureOption("u217_s4_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u217_s4_p2_opt1_1", "suasana (acara/ruangan)", "", R.drawable.art_weather_sunny, true),
            PictureOption("u217_s4_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u217_s4_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u217_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "暴露",
        targetPinyin = "bàolù",
        targetTranslation = "terpapar / terbongkar",
        correctAnswer = "terpapar / terbongkar",
        audioToSpeak = "暴露",
        pictureOptions = listOf(
            PictureOption("u217_s4_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u217_s4_p2_opt2_1", "terpapar / terbongkar", "", R.drawable.art_pos_out, true),
            PictureOption("u217_s4_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u217_s4_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u217_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "氛围",
        targetPinyin = "fēnwéi",
        targetTranslation = "suasana / atmosfer",
        correctAnswer = "suasana / atmosfer",
        audioToSpeak = "氛围",
        pictureOptions = listOf(
            PictureOption("u217_s4_p2_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u217_s4_p2_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u217_s4_p2_q3_pc1_opt4", "suasana / atmosfer", "", R.drawable.art_weather_sunny, true),
            PictureOption("u217_s4_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u217_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u217_s4_p2_m3_1", "氛围", "fēnwéi", "suasana / atmosfer"),
            MatchPairItem("u217_s4_p2_m3_2", "气氛", "qìfēn", "suasana (acara/ruangan)"),
            MatchPairItem("u217_s4_p2_m3_3", "暴露", "bàolù", "terpapar / terbongkar")
        )
    ),

    Exercise(
        id = "u217_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "suasana (acara/ruangan)",
        sentenceWithBlank = "气氛 (________)",
        targetHanzi = "气氛",
        targetPinyin = "qìfēn",
        correctAnswer = "qifen",
        keyboardKeys = listOf("q", "i", "f", "e", "n", "a", "o", "u", "g", "h", "s", "t"),
        audioToSpeak = "气氛"
    ),

    Exercise(
        id = "u217_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terpapar / terbongkar",
        sentenceWithBlank = "暴露 (________)",
        targetHanzi = "暴露",
        targetPinyin = "bàolù",
        correctAnswer = "baolu",
        keyboardKeys = listOf("b", "a", "o", "l", "u", "e", "i", "n", "g", "h", "s", "t"),
        audioToSpeak = "暴露"
    ),

    Exercise(
        id = "u217_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这次 测试 及时 暴露 了 软件 的 几 处 漏洞",
        targetPinyin = "Zhècì cèshì jíshí bàolù le ruǎnjiàn de jǐ chù lòudòng",
        targetTranslation = "Pengujian ini tepat waktu mengungkap beberapa celah perangkat lunak.",
        correctAnswer = "Pengujian ini tepat waktu mengungkap beberapa celah perangkat lunak.",
        audioToSpeak = "这次测试及时暴露了软件的几处漏洞",
        options = listOf(
            "Pengujian ini tepat waktu mengungkap beberapa celah perangkat lunak.",
            "Sekarang memasak di dapur umumnya memakai gas alam yang bersih.",
            "Udara puncak gunung tipis, kadar oksigen lebih rendah.",
            "Suasana membaca di kafe ini sangat tenang dan nyaman."
        )
    ),

    Exercise(
        id = "u217_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "公司 团队 的 工作 氛围 既 轻松 又 高效",
        targetPinyin = "Gōngsī tuánduì de gōngzuò fēnwéi jì qīngsōng yòu gāoxiào",
        targetTranslation = "Suasana kerja tim perusahaan selain santai juga efisien.",
        correctAnswer = "Suasana kerja tim perusahaan selain santai juga efisien.",
        illustrationRes = 0,
        audioToSpeak = "公司团队的工作氛围既轻松又高效",
        options = listOf(
            "Suasana kerja tim perusahaan selain santai juga efisien.",
            "Mendengar libur wajahnya menampakkan senyum gembira.",
            "Pagi buta di atas daun bergantung tetesan embun bening.",
            "Silakan duduk sebentar saya seduhkan seteko teh hijau."
        )
    ),

    Exercise(
        id = "u217_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pengujian ini tepat waktu mengungkap beberapa celah perangkat lunak.",
        targetHanzi = "这次 测试 及时 暴露 了 软件 的 几 处 漏洞",
        targetPinyin = "Zhècì cèshì jíshí bàolù le ruǎnjiàn de jǐ chù lòudòng",
        wordChips = listOf("软件:ruǎnjiàn", "几:jǐ", "的:de", "这次:Zhècì", "测试:cèshì", "处:chù", "漏洞:lòudòng", "及时:jíshí", "暴露:bàolù", "了:le"),
        correctAnswer = "这次,测试,及时,暴露,了,软件,的,几,处,漏洞",
        illustrationRes = 0,
        audioToSpeak = "这次测试及时暴露了软件的几处漏洞"
    ),

    Exercise(
        id = "u217_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Suasana kerja tim perusahaan selain santai juga efisien.",
        targetHanzi = "公司 团队 的 工作 氛围 既 轻松 又 高效",
        targetPinyin = "Gōngsī tuánduì de gōngzuò fēnwéi jì qīngsōng yòu gāoxiào",
        wordChips = listOf("氛围:fēnwéi", "轻松:qīngsōng", "团队:tuánduì", "的:de", "高效:gāoxiào", "公司:Gōngsī", "又:yòu", "工作:gōngzuò", "既:jì"),
        correctAnswer = "公司,团队,的,工作,氛围,既,轻松,又,高效",
        audioToSpeak = "公司团队的工作氛围既轻松又高效"
    )
)
