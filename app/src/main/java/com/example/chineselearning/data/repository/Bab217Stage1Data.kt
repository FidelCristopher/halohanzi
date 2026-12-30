package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab217Stage1Part1Exercises = listOf(
    Exercise(
        id = "u217_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "外面开始打雷了快把窗户关好",
        targetPinyin = "Wàimiàn kāishǐ dǎléi le kuài bǎ chuānghu guān hǎo",
        targetTranslation = "Di luar mulai berguntur, cepat tutup jendela rapat-rapat.",
        dialogueSpeakerText = "夜空中划过一道明亮的闪电",
        dialogueSpeakerPinyin = "Yèkōng zhōng huáguò yí dào míngliàng de shǎndiàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("窗户:chuānghu", "关:guān", "好:hǎo", "把:bǎ", "外面:Wàimiàn", "开始:kāishǐ", "了:le", "打雷:dǎléi", "快:kuài"),
        correctAnswer = "外面,开始,打雷,了,快,把,窗户,关,好",
        audioToSpeak = "外面开始打雷了快把窗户关好"
    ),
    Exercise(
        id = "u217_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "夜空中划过一道明亮的闪电",
        targetPinyin = "Yèkōng zhōng huáguò yí dào míngliàng de shǎndiàn",
        targetTranslation = "Di langit malam melintas kilatan petir yang terang.",
        dialogueSpeakerText = "外面开始打雷了快把窗户关好",
        dialogueSpeakerPinyin = "Wàimiàn kāishǐ dǎléi le kuài bǎ chuānghu guān hǎo",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "明亮:míngliàng", "划过:huáguò", "闪电:shǎndiàn", "道:dào", "一:yí", "中:zhōng", "夜空:Yèkōng"),
        correctAnswer = "夜空,中,划过,一,道,明亮,的,闪电",
        audioToSpeak = "夜空中划过一道明亮的闪电"
    ),
    Exercise(
        id = "u217_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "外面开始打雷了快把窗户关好",
        targetPinyin = "Wàimiàn kāishǐ dǎléi le kuài bǎ chuānghu guān hǎo",
        targetTranslation = "Di luar mulai berguntur, cepat tutup jendela rapat-rapat.",
        sentenceWithBlank = "____ 开始 打雷 了 快 把 窗户 关 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("外面:Wàimiàn", "好:hǎo", "窗户:chuānghu", "关:guān"),
        correctAnswer = "外面,好",
        audioToSpeak = "外面开始打雷了快把窗户关好"
    ),
    Exercise(
        id = "u217_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "夜空中划过一道明亮的闪电",
        targetPinyin = "Yèkōng zhōng huáguò yí dào míngliàng de shǎndiàn",
        targetTranslation = "Di langit malam melintas kilatan petir yang terang.",
        sentenceWithBlank = "____ 中 划过 一 道 明亮 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("夜空:Yèkōng", "闪电:shǎndiàn", "的:de", "明亮:míngliàng"),
        correctAnswer = "夜空,闪电",
        audioToSpeak = "夜空中划过一道明亮的闪电"
    ),
    Exercise(
        id = "u217_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打雷",
        targetPinyin = "dǎléi",
        targetTranslation = "berguntur",
        correctAnswer = "berguntur",
        audioToSpeak = "打雷",
        pictureOptions = listOf(
            PictureOption("u217_s1_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u217_s1_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u217_s1_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u217_s1_p1_opt1_1", "berguntur", "", R.drawable.art_weather_sunny, true)
        )
    ),

    Exercise(
        id = "u217_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闪电",
        targetPinyin = "shǎndiàn",
        targetTranslation = "kilat / petir",
        correctAnswer = "kilat / petir",
        audioToSpeak = "闪电",
        pictureOptions = listOf(
            PictureOption("u217_s1_p1_opt2_1", "kilat / petir", "", R.drawable.art_weather_sunny, true),
            PictureOption("u217_s1_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u217_s1_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u217_s1_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u217_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阵雨",
        targetPinyin = "zhènyǔ",
        targetTranslation = "hujan lokal / hujan singkat",
        correctAnswer = "hujan lokal / hujan singkat",
        audioToSpeak = "阵雨",
        pictureOptions = listOf(
            PictureOption("u217_s1_p1_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u217_s1_p1_q3_pc1_opt4", "hujan lokal / hujan singkat", "", R.drawable.art_weather_rain, true),
            PictureOption("u217_s1_p1_q3_pc1_opt3", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u217_s1_p1_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u217_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u217_s1_p1_m3_1", "打雷", "dǎléi", "berguntur"),
            MatchPairItem("u217_s1_p1_m3_2", "闪电", "shǎndiàn", "kilat / petir"),
            MatchPairItem("u217_s1_p1_m3_3", "阵雨", "zhènyǔ", "hujan lokal / hujan singkat")
        )
    ),

    Exercise(
        id = "u217_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berguntur",
        sentenceWithBlank = "打雷 (________)",
        targetHanzi = "打雷",
        targetPinyin = "dǎléi",
        correctAnswer = "dalei",
        keyboardKeys = listOf("d", "a", "l", "e", "i", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "打雷"
    ),

    Exercise(
        id = "u217_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kilat / petir",
        sentenceWithBlank = "闪电 (________)",
        targetHanzi = "闪电",
        targetPinyin = "shǎndiàn",
        correctAnswer = "shandian",
        keyboardKeys = listOf("s", "h", "a", "n", "d", "i", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "闪电"
    ),

    Exercise(
        id = "u217_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "外面 开始 打雷 了 快 把 窗户 关 好",
        targetPinyin = "Wàimiàn kāishǐ dǎléi le kuài bǎ chuānghu guān hǎo",
        targetTranslation = "Di luar mulai berguntur, cepat tutup jendela rapat-rapat.",
        correctAnswer = "Di luar mulai berguntur, cepat tutup jendela rapat-rapat.",
        audioToSpeak = "外面开始打雷了快把窗户关好",
        options = listOf(
            "Di luar mulai berguntur, cepat tutup jendela rapat-rapat.",
            "Suara guntur keras barusan mengejutkan anak kucing.",
            "Sebesar apa pun cobaan kita hadapi bersama.",
            "Wilayah ini iklimnya kering, curah hujan tahunan sangat sedikit."
        )
    ),

    Exercise(
        id = "u217_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "夜空 中 划过 一 道 明亮 的 闪电",
        targetPinyin = "Yèkōng zhōng huáguò yí dào míngliàng de shǎndiàn",
        targetTranslation = "Di langit malam melintas kilatan petir yang terang.",
        correctAnswer = "Di langit malam melintas kilatan petir yang terang.",
        illustrationRes = 0,
        audioToSpeak = "夜空中划过一道明亮的闪电",
        options = listOf(
            "Di langit malam melintas kilatan petir yang terang.",
            "Wilayah ini iklimnya kering, curah hujan tahunan sangat sedikit.",
            "Setelah melewati badai bersama hubungan semua makin erat.",
            "Membangun waduk efektif meredakan dampak bencana kekeringan."
        )
    ),

    Exercise(
        id = "u217_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di luar mulai berguntur, cepat tutup jendela rapat-rapat.",
        targetHanzi = "外面 开始 打雷 了 快 把 窗户 关 好",
        targetPinyin = "Wàimiàn kāishǐ dǎléi le kuài bǎ chuānghu guān hǎo",
        wordChips = listOf("窗户:chuānghu", "关:guān", "好:hǎo", "把:bǎ", "外面:Wàimiàn", "开始:kāishǐ", "了:le", "打雷:dǎléi", "快:kuài"),
        correctAnswer = "外面,开始,打雷,了,快,把,窗户,关,好",
        illustrationRes = 0,
        audioToSpeak = "外面开始打雷了快把窗户关好"
    ),

    Exercise(
        id = "u217_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di langit malam melintas kilatan petir yang terang.",
        targetHanzi = "夜空 中 划过 一 道 明亮 的 闪电",
        targetPinyin = "Yèkōng zhōng huáguò yí dào míngliàng de shǎndiàn",
        wordChips = listOf("的:de", "明亮:míngliàng", "划过:huáguò", "闪电:shǎndiàn", "道:dào", "一:yí", "中:zhōng", "夜空:Yèkōng"),
        correctAnswer = "夜空,中,划过,一,道,明亮,的,闪电",
        audioToSpeak = "夜空中划过一道明亮的闪电"
    )
)

val bab217Stage1Part2Exercises = listOf(
    Exercise(
        id = "u217_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "闪电",
        targetPinyin = "shǎndiàn",
        targetTranslation = "kilat / petir",
        correctAnswer = "kilat / petir",
        audioToSpeak = "闪电",
        pictureOptions = listOf(
            PictureOption("u217_s1_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u217_s1_p2_opt1_1", "kilat / petir", "", R.drawable.art_weather_sunny, true),
            PictureOption("u217_s1_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u217_s1_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),

    Exercise(
        id = "u217_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阵雨",
        targetPinyin = "zhènyǔ",
        targetTranslation = "hujan lokal / hujan singkat",
        correctAnswer = "hujan lokal / hujan singkat",
        audioToSpeak = "阵雨",
        pictureOptions = listOf(
            PictureOption("u217_s1_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u217_s1_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u217_s1_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u217_s1_p2_opt2_1", "hujan lokal / hujan singkat", "", R.drawable.art_weather_rain, true)
        )
    ),

    Exercise(
        id = "u217_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "打雷",
        targetPinyin = "dǎléi",
        targetTranslation = "berguntur",
        correctAnswer = "berguntur",
        audioToSpeak = "打雷",
        pictureOptions = listOf(
            PictureOption("u217_s1_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u217_s1_p2_q3_pc1_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u217_s1_p2_q3_pc1_opt1", "berguntur", "", R.drawable.art_weather_sunny, true),
            PictureOption("u217_s1_p2_q3_pc1_opt4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u217_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u217_s1_p2_m3_1", "打雷", "dǎléi", "berguntur"),
            MatchPairItem("u217_s1_p2_m3_2", "闪电", "shǎndiàn", "kilat / petir"),
            MatchPairItem("u217_s1_p2_m3_3", "阵雨", "zhènyǔ", "hujan lokal / hujan singkat")
        )
    ),

    Exercise(
        id = "u217_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kilat / petir",
        sentenceWithBlank = "闪电 (________)",
        targetHanzi = "闪电",
        targetPinyin = "shǎndiàn",
        correctAnswer = "shandian",
        keyboardKeys = listOf("s", "h", "a", "n", "d", "i", "e", "o", "u", "g", "t", "l"),
        audioToSpeak = "闪电"
    ),

    Exercise(
        id = "u217_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hujan lokal / hujan singkat",
        sentenceWithBlank = "阵雨 (________)",
        targetHanzi = "阵雨",
        targetPinyin = "zhènyǔ",
        correctAnswer = "zhenyu",
        keyboardKeys = listOf("z", "h", "e", "n", "y", "u", "a", "i", "o", "g", "s", "t"),
        audioToSpeak = "阵雨"
    ),

    Exercise(
        id = "u217_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "天气 预报 说 今天 下午 局部 有 阵雨",
        targetPinyin = "Tiānqì yùbào shuō jīntiān xiàwǔ júbù yǒu zhènyǔ",
        targetTranslation = "Prakiraan cuaca bilang sore ini sebagian wilayah hujan singkat.",
        correctAnswer = "Prakiraan cuaca bilang sore ini sebagian wilayah hujan singkat.",
        audioToSpeak = "天气预报说今天下午局部有阵雨",
        options = listOf(
            "Prakiraan cuaca bilang sore ini sebagian wilayah hujan singkat.",
            "Sebesar apa pun cobaan kita hadapi bersama.",
            "Wilayah ini iklimnya kering, curah hujan tahunan sangat sedikit.",
            "Setelah melewati badai bersama hubungan semua makin erat."
        )
    ),

    Exercise(
        id = "u217_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "夏天 经常 先 看到 闪电 接着 听到 打雷",
        targetPinyin = "Xiàtiān jīngcháng xiān kàndào shǎndiàn jiēzhe tīngdào dǎléi",
        targetTranslation = "Musim panas sering melihat kilat dulu lalu mendengar guntur.",
        correctAnswer = "Musim panas sering melihat kilat dulu lalu mendengar guntur.",
        illustrationRes = 0,
        audioToSpeak = "夏天经常先看到闪电接着听到打雷",
        options = listOf(
            "Musim panas sering melihat kilat dulu lalu mendengar guntur.",
            "Setelah melewati badai bersama hubungan semua makin erat.",
            "Membangun waduk efektif meredakan dampak bencana kekeringan.",
            "Fotosintesis tumbuhan hijau melepaskan banyak oksigen."
        )
    ),

    Exercise(
        id = "u217_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Prakiraan cuaca bilang sore ini sebagian wilayah hujan singkat.",
        targetHanzi = "天气 预报 说 今天 下午 局部 有 阵雨",
        targetPinyin = "Tiānqì yùbào shuō jīntiān xiàwǔ júbù yǒu zhènyǔ",
        wordChips = listOf("今天:jīntiān", "阵雨:zhènyǔ", "有:yǒu", "说:shuō", "下午:xiàwǔ", "天气:Tiānqì", "预报:yùbào", "局部:júbù"),
        correctAnswer = "天气,预报,说,今天,下午,局部,有,阵雨",
        illustrationRes = 0,
        audioToSpeak = "天气预报说今天下午局部有阵雨"
    ),

    Exercise(
        id = "u217_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Musim panas sering melihat kilat dulu lalu mendengar guntur.",
        targetHanzi = "夏天 经常 先 看到 闪电 接着 听到 打雷",
        targetPinyin = "Xiàtiān jīngcháng xiān kàndào shǎndiàn jiēzhe tīngdào dǎléi",
        wordChips = listOf("看到:kàndào", "经常:jīngcháng", "打雷:dǎléi", "先:xiān", "闪电:shǎndiàn", "接着:jiēzhe", "听到:tīngdào", "夏天:Xiàtiān"),
        correctAnswer = "夏天,经常,先,看到,闪电,接着,听到,打雷",
        audioToSpeak = "夏天经常先看到闪电接着听到打雷"
    )
)
