package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab221Stage7Part1Exercises = listOf(
    Exercise(
        id = "u221_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末我们计划骑车环湖游览一圈",
        targetPinyin = "Zhōumò wǒmen jìhuà qíchē huán hú yóulǎn yì quān",
        targetTranslation = "Akhir pekan kami berencana bersepeda mengelilingi danau satu putaran.",
        dialogueSpeakerText = "姐姐今天戴的这对珍珠耳环真好看",
        dialogueSpeakerPinyin = "Jiějie jīntiān dài de zhè duì zhēnzhū ěrhuán zhēn hǎokàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一:yì", "骑车:qíchē", "游览:yóulǎn", "周末:Zhōumò", "计划:jìhuà", "圈:quān", "环:huán", "湖:hú", "我们:wǒmen"),
        correctAnswer = "周末,我们,计划,骑车,环,湖,游览,一,圈",
        audioToSpeak = "周末我们计划骑车环湖游览一圈"
    ),
    Exercise(
        id = "u221_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "姐姐今天戴的这对珍珠耳环真好看",
        targetPinyin = "Jiějie jīntiān dài de zhè duì zhēnzhū ěrhuán zhēn hǎokàn",
        targetTranslation = "Sepasang anting mutiara yang dipakai kakak hari ini sangat cantik.",
        dialogueSpeakerText = "周末我们计划骑车环湖游览一圈",
        dialogueSpeakerPinyin = "Zhōumò wǒmen jìhuà qíchē huán hú yóulǎn yì quān",
        dialogueBlankIsFirst = false,
        wordChips = listOf("戴:dài", "的:de", "耳环:ěrhuán", "这:zhè", "今天:jīntiān", "珍珠:zhēnzhū", "好看:hǎokàn", "真:zhēn", "姐姐:Jiějie", "对:duì"),
        correctAnswer = "姐姐,今天,戴,的,这,对,珍珠,耳环,真,好看",
        audioToSpeak = "姐姐今天戴的这对珍珠耳环真好看"
    ),
    Exercise(
        id = "u221_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末我们计划骑车环湖游览一圈",
        targetPinyin = "Zhōumò wǒmen jìhuà qíchē huán hú yóulǎn yì quān",
        targetTranslation = "Akhir pekan kami berencana bersepeda mengelilingi danau satu putaran.",
        sentenceWithBlank = "____ 我们 计划 骑车 环 湖 游览 一 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "圈:quān", "一:yì", "骑车:qíchē"),
        correctAnswer = "周末,圈",
        audioToSpeak = "周末我们计划骑车环湖游览一圈"
    ),
    Exercise(
        id = "u221_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "姐姐今天戴的这对珍珠耳环真好看",
        targetPinyin = "Jiějie jīntiān dài de zhè duì zhēnzhū ěrhuán zhēn hǎokàn",
        targetTranslation = "Sepasang anting mutiara yang dipakai kakak hari ini sangat cantik.",
        sentenceWithBlank = "____ 今天 戴 的 这 对 珍珠 耳环 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("姐姐:Jiějie", "好看:hǎokàn", "戴:dài", "的:de"),
        correctAnswer = "姐姐,好看",
        audioToSpeak = "姐姐今天戴的这对珍珠耳环真好看"
    ),
    Exercise(
        id = "u221_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "环",
        targetPinyin = "huán",
        targetTranslation = "lingkaran",
        correctAnswer = "lingkaran",
        audioToSpeak = "环",
        pictureOptions = listOf(
            PictureOption("u221_s7_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u221_s7_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u221_s7_p1_opt1_1", "lingkaran", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u221_s7_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u221_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "耳环",
        targetPinyin = "ěrhuán",
        targetTranslation = "anting-anting",
        correctAnswer = "anting-anting",
        audioToSpeak = "耳环",
        pictureOptions = listOf(
            PictureOption("u221_s7_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u221_s7_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u221_s7_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u221_s7_p1_opt2_1", "anting-anting", "", R.drawable.art_body_ear, true)
        )
    ),

    Exercise(
        id = "u221_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u221_s7_p1_m3_1", "环", "huán", "lingkaran"),
            MatchPairItem("u221_s7_p1_m3_2", "耳环", "ěrhuán", "anting-anting")
        )
    ),

    Exercise(
        id = "u221_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lingkaran",
        sentenceWithBlank = "环 (________)",
        targetHanzi = "环",
        targetPinyin = "huán",
        correctAnswer = "huan",
        keyboardKeys = listOf("h", "u", "a", "n", "e", "i", "o", "g", "s", "t", "l", "m"),
        audioToSpeak = "环"
    ),

    Exercise(
        id = "u221_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anting-anting",
        sentenceWithBlank = "耳环 (________)",
        targetHanzi = "耳环",
        targetPinyin = "ěrhuán",
        correctAnswer = "erhuan",
        keyboardKeys = listOf("e", "r", "h", "u", "a", "n", "i", "o", "g", "s", "t", "l"),
        audioToSpeak = "耳环"
    ),

    Exercise(
        id = "u221_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我们 计划 骑车 环 湖 游览 一 圈",
        targetPinyin = "Zhōumò wǒmen jìhuà qíchē huán hú yóulǎn yì quān",
        targetTranslation = "Akhir pekan kami berencana bersepeda mengelilingi danau satu putaran.",
        correctAnswer = "Akhir pekan kami berencana bersepeda mengelilingi danau satu putaran.",
        audioToSpeak = "周末我们计划骑车环湖游览一圈",
        options = listOf(
            "Akhir pekan kami berencana bersepeda mengelilingi danau satu putaran.",
            "Jangan membesar-besarkan kekurangan kecil orang lain.",
            "Rancangan desainnya mendapat pengakuan tinggi dari klien.",
            "Tanpa izin dilarang memotret di dalam ruang pameran."
        )
    ),

    Exercise(
        id = "u221_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "姐姐 今天 戴 的 这 对 珍珠 耳环 真 好看",
        targetPinyin = "Jiějie jīntiān dài de zhè duì zhēnzhū ěrhuán zhēn hǎokàn",
        targetTranslation = "Sepasang anting mutiara yang dipakai kakak hari ini sangat cantik.",
        correctAnswer = "Sepasang anting mutiara yang dipakai kakak hari ini sangat cantik.",
        illustrationRes = 0,
        audioToSpeak = "姐姐今天戴的这对珍珠耳环真好看",
        options = listOf(
            "Sepasang anting mutiara yang dipakai kakak hari ini sangat cantik.",
            "Jika ada urusan beri tahu lebih awal jangan sampai menghambat urusan utama.",
            "Akhir pekan kami berencana bersepeda mengelilingi danau satu putaran.",
            "Dia memilih sepasang anting perak dengan cermat untuk ibu."
        )
    ),

    Exercise(
        id = "u221_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan kami berencana bersepeda mengelilingi danau satu putaran.",
        targetHanzi = "周末 我们 计划 骑车 环 湖 游览 一 圈",
        targetPinyin = "Zhōumò wǒmen jìhuà qíchē huán hú yóulǎn yì quān",
        wordChips = listOf("一:yì", "骑车:qíchē", "游览:yóulǎn", "周末:Zhōumò", "计划:jìhuà", "圈:quān", "环:huán", "湖:hú", "我们:wǒmen"),
        correctAnswer = "周末,我们,计划,骑车,环,湖,游览,一,圈",
        illustrationRes = 0,
        audioToSpeak = "周末我们计划骑车环湖游览一圈"
    ),

    Exercise(
        id = "u221_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sepasang anting mutiara yang dipakai kakak hari ini sangat cantik.",
        targetHanzi = "姐姐 今天 戴 的 这 对 珍珠 耳环 真 好看",
        targetPinyin = "Jiějie jīntiān dài de zhè duì zhēnzhū ěrhuán zhēn hǎokàn",
        wordChips = listOf("戴:dài", "的:de", "耳环:ěrhuán", "这:zhè", "今天:jīntiān", "珍珠:zhēnzhū", "好看:hǎokàn", "真:zhēn", "姐姐:Jiějie", "对:duì"),
        correctAnswer = "姐姐,今天,戴,的,这,对,珍珠,耳环,真,好看",
        audioToSpeak = "姐姐今天戴的这对珍珠耳环真好看"
    )
)

val bab221Stage7Part2Exercises = listOf(
    Exercise(
        id = "u221_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "耳环",
        targetPinyin = "ěrhuán",
        targetTranslation = "anting-anting",
        correctAnswer = "anting-anting",
        audioToSpeak = "耳环",
        pictureOptions = listOf(
            PictureOption("u221_s7_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u221_s7_p2_opt1_1", "anting-anting", "", R.drawable.art_body_ear, true),
            PictureOption("u221_s7_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u221_s7_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u221_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "环",
        targetPinyin = "huán",
        targetTranslation = "lingkaran",
        correctAnswer = "lingkaran",
        audioToSpeak = "环",
        pictureOptions = listOf(
            PictureOption("u221_s7_p2_q2_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u221_s7_p2_q2_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u221_s7_p2_q2_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u221_s7_p2_q2_pc1_opt1", "lingkaran", "", R.drawable.art_gram_compare_scale, true)
        )
    ),
    Exercise(
        id = "u221_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u221_s7_p2_m2_1", "环", "huán", "lingkaran"),
            MatchPairItem("u221_s7_p2_m2_2", "耳环", "ěrhuán", "anting-anting")
        )
    ),

    Exercise(
        id = "u221_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anting-anting",
        sentenceWithBlank = "耳环 (________)",
        targetHanzi = "耳环",
        targetPinyin = "ěrhuán",
        correctAnswer = "erhuan",
        keyboardKeys = listOf("e", "r", "h", "u", "a", "n", "i", "o", "g", "s", "t", "l"),
        audioToSpeak = "耳环"
    ),

    Exercise(
        id = "u221_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 精心 挑选 了 一 对 银色 耳环 送给 妈妈",
        targetPinyin = "Tā jīngxīn tiāoxuǎn le yí duì yínsè ěrhuán sònggěi māma",
        targetTranslation = "Dia memilih sepasang anting perak dengan cermat untuk ibu.",
        correctAnswer = "Dia memilih sepasang anting perak dengan cermat untuk ibu.",
        audioToSpeak = "她精心挑选了一对银色耳环送给妈妈",
        options = listOf(
            "Dia memilih sepasang anting perak dengan cermat untuk ibu.",
            "Rancangan desainnya mendapat pengakuan tinggi dari klien.",
            "Tanpa izin dilarang memotret di dalam ruang pameran.",
            "Ibu berulang kali berpesan agar saya selalu berhati-hati di jalan."
        )
    ),

    Exercise(
        id = "u221_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "北京 的 二 环 路 历史 非常 悠久",
        targetPinyin = "Běijīng de èr huán lù lìshǐ fēicháng yōujiǔ",
        targetTranslation = "Jalan Lingkar Kedua Beijing memiliki sejarah yang sangat panjang.",
        correctAnswer = "Jalan Lingkar Kedua Beijing memiliki sejarah yang sangat panjang.",
        illustrationRes = 0,
        audioToSpeak = "北京的二环路历史非常悠久",
        options = listOf(
            "Jalan Lingkar Kedua Beijing memiliki sejarah yang sangat panjang.",
            "Akhir pekan kami berencana bersepeda mengelilingi danau satu putaran.",
            "Sepasang anting mutiara yang dipakai kakak hari ini sangat cantik.",
            "Dia memilih sepasang anting perak dengan cermat untuk ibu."
        )
    ),

    Exercise(
        id = "u221_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia memilih sepasang anting perak dengan cermat untuk ibu.",
        targetHanzi = "她 精心 挑选 了 一 对 银色 耳环 送给 妈妈",
        targetPinyin = "Tā jīngxīn tiāoxuǎn le yí duì yínsè ěrhuán sònggěi māma",
        wordChips = listOf("妈妈:māma", "对:duì", "耳环:ěrhuán", "送给:sònggěi", "挑选:tiāoxuǎn", "她:Tā", "银色:yínsè", "了:le", "精心:jīngxīn", "一:yí"),
        correctAnswer = "她,精心,挑选,了,一,对,银色,耳环,送给,妈妈",
        illustrationRes = 0,
        audioToSpeak = "她精心挑选了一对银色耳环送给妈妈"
    ),

    Exercise(
        id = "u221_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalan Lingkar Kedua Beijing memiliki sejarah yang sangat panjang.",
        targetHanzi = "北京 的 二 环 路 历史 非常 悠久",
        targetPinyin = "Běijīng de èr huán lù lìshǐ fēicháng yōujiǔ",
        wordChips = listOf("环:huán", "北京:Běijīng", "悠久:yōujiǔ", "二:èr", "历史:lìshǐ", "路:lù", "的:de", "非常:fēicháng"),
        correctAnswer = "北京,的,二,环,路,历史,非常,悠久",
        audioToSpeak = "北京的二环路历史非常悠久"
    )
)
