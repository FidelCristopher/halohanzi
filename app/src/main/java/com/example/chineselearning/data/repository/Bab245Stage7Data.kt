package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 245 - Stage 7: Protein & Gatal
 * Kosakata: 蛋白质 (dànbáizhì), 痒 (yǎng)
 */

val bab245Stage7Part1Exercises = listOf(
    Exercise(
        id = "u245_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "鸡蛋和牛奶含有丰富的蛋白质",
        targetPinyin = "Jīdàn hé niúnǎi hányǒu fēngfùde dànbáizhì",
        targetTranslation = "Telur dan susu mengandung banyak protein.",
        dialogueSpeakerText = "夏天被蚊子咬了一口皮肤很痒",
        dialogueSpeakerPinyin = "Xiàtiān bèi wénzi yǎole yìkǒu pífū hěn yǎng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("含有:hányǒu", "和:hé", "丰富的:fēngfùde", "蛋白质:dànbáizhì", "鸡蛋:Jīdàn", "牛奶:niúnǎi"),
        correctAnswer = "鸡蛋,和,牛奶,含有,丰富的,蛋白质",
        audioToSpeak = "鸡蛋和牛奶含有丰富的蛋白质。"
    ),
    Exercise(
        id = "u245_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "夏天被蚊子咬了一口皮肤很痒",
        targetPinyin = "Xiàtiān bèi wénzi yǎole yìkǒu pífū hěn yǎng",
        targetTranslation = "Di musim panas digigit nyamuk membuat kulit sangat gatal.",
        dialogueSpeakerText = "鸡蛋和牛奶含有丰富的蛋白质",
        dialogueSpeakerPinyin = "Jīdàn hé niúnǎi hányǒu fēngfùde dànbáizhì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("痒:yǎng", "很:hěn", "被:bèi", "一口:yìkǒu", "咬了:yǎole", "夏天:Xiàtiān", "蚊子:wénzi", "皮肤:pífū"),
        correctAnswer = "夏天,被,蚊子,咬了,一口,皮肤,很,痒",
        audioToSpeak = "夏天被蚊子咬了一口皮肤很痒。"
    ),
    Exercise(
        id = "u245_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "鸡蛋和牛奶含有丰富的蛋白质",
        targetPinyin = "Jīdàn hé niúnǎi hányǒu fēngfùde dànbáizhì",
        targetTranslation = "Telur dan susu mengandung banyak protein.",
        sentenceWithBlank = "____ 和 牛奶 含有 丰富的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("鸡蛋:Jīdàn", "蛋白质:dànbáizhì", "含有:hányǒu", "和:hé"),
        correctAnswer = "鸡蛋,蛋白质",
        audioToSpeak = "鸡蛋和牛奶含有丰富的蛋白质。"
    ),
    Exercise(
        id = "u245_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "夏天被蚊子咬了一口皮肤很痒",
        targetPinyin = "Xiàtiān bèi wénzi yǎole yìkǒu pífū hěn yǎng",
        targetTranslation = "Di musim panas digigit nyamuk membuat kulit sangat gatal.",
        sentenceWithBlank = "____ 被 蚊子 咬了 一口 皮肤 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("夏天:Xiàtiān", "痒:yǎng", "很:hěn", "被:bèi"),
        correctAnswer = "夏天,痒",
        audioToSpeak = "夏天被蚊子咬了一口皮肤很痒。"
    ),
    Exercise(
        id = "u245_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蛋白质",
        targetPinyin = "dànbáizhì",
        targetTranslation = "protein",
        correctAnswer = "protein",
        audioToSpeak = "蛋白质",
        pictureOptions = listOf(
            PictureOption("u245_s7_p1_p1_3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u245_s7_p1_p1_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u245_s7_p1_p1_1", "protein", "", R.drawable.art_hobby_painting, true),
            PictureOption("u245_s7_p1_p1_4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u245_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "痒",
        targetPinyin = "yǎng",
        targetTranslation = "gatal",
        correctAnswer = "gatal",
        audioToSpeak = "痒",
        pictureOptions = listOf(
            PictureOption("u245_s7_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u245_s7_p1_p2_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u245_s7_p1_p2_1", "gatal", "", R.drawable.art_two_friends, true),
            PictureOption("u245_s7_p1_p2_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u245_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仓库",
        targetPinyin = "cāngkù",
        targetTranslation = "gudang",
        correctAnswer = "gudang",
        audioToSpeak = "仓库",
        pictureOptions = listOf(
            PictureOption("u245_s7_p1_q3_pc1_opt1", "gudang", "", R.drawable.art_work_clipboard, true),
            PictureOption("u245_s7_p1_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u245_s7_p1_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u245_s7_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u245_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "储存",
        targetPinyin = "chǔcún",
        targetTranslation = "menyimpan persediaan",
        correctAnswer = "menyimpan persediaan",
        audioToSpeak = "储存",
        pictureOptions = listOf(
            PictureOption("u245_s7_p1_q3_pc2_opt2", "menyimpan persediaan", "", R.drawable.art_work_materials, true),
            PictureOption("u245_s7_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u245_s7_p1_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u245_s7_p1_q3_pc2_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u245_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u245_s7_p1_q3_1", "蛋白质", "dànbáizhì", "protein"),
            MatchPairItem("u245_s7_p1_q3_2", "痒", "yǎng", "gatal"),
            MatchPairItem("u245_s7_p1_q3_3", "仓库", "cāngkù", "gudang"),
            MatchPairItem("u245_s7_p1_q3_4", "储存", "chǔcún", "menyimpan persediaan")
        )
    ),
    Exercise(
        id = "u245_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "protein",
        sentenceWithBlank = "蛋白质 (________)",
        targetHanzi = "蛋白质",
        targetPinyin = "dànbáizhì",
        correctAnswer = "danbaizhi",
        keyboardKeys = listOf("d", "a", "n", "b", "i", "z", "h", "e", "o", "u", "g", "j"),
        audioToSpeak = "蛋白质"
    ),
    Exercise(
        id = "u245_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gatal",
        sentenceWithBlank = "痒 (________)",
        targetHanzi = "痒",
        targetPinyin = "yǎng",
        correctAnswer = "yang",
        keyboardKeys = listOf("y", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "痒"
    ),
    Exercise(
        id = "u245_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "鸡蛋 和 牛奶 含有 丰富的 蛋白质",
        targetPinyin = "Jīdàn hé niúnǎi hányǒu fēngfùde dànbáizhì",
        targetTranslation = "Telur dan susu mengandung banyak protein.",
        options = listOf(
            "Telur dan susu mengandung banyak protein.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Telur dan susu mengandung banyak protein.",
        audioToSpeak = "鸡蛋和牛奶含有丰富的蛋白质。"
    ),
    Exercise(
        id = "u245_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 被 蚊子 咬了 一口 皮肤 很 痒",
        targetPinyin = "Xiàtiān bèi wénzi yǎole yìkǒu pífū hěn yǎng",
        targetTranslation = "Di musim panas digigit nyamuk membuat kulit sangat gatal.",
        options = listOf(
            "Di musim panas digigit nyamuk membuat kulit sangat gatal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di musim panas digigit nyamuk membuat kulit sangat gatal.",
        audioToSpeak = "夏天被蚊子咬了一口皮肤很痒。"
    ),
    Exercise(
        id = "u245_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "鸡蛋 和 牛奶 含有 丰富的 蛋白质",
        targetPinyin = "Jīdàn hé niúnǎi hányǒu fēngfùde dànbáizhì",
        targetTranslation = "Telur dan susu mengandung banyak protein.",
        sentenceWithBlank = "Telur dan susu mengandung banyak ________.",
        options = listOf("gudang", "menyimpan persediaan", "menyimpan data", "protein"),
        correctAnswer = "protein",
        audioToSpeak = "鸡蛋和牛奶含有丰富的蛋白质。"
    ),
    Exercise(
        id = "u245_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Telur dan susu mengandung banyak protein.",
        targetHanzi = "鸡蛋 和 牛奶 含有 丰富的 蛋白质",
        targetPinyin = "Jīdàn hé niúnǎi hányǒu fēngfùde dànbáizhì",
        wordChips = listOf("含有:hányǒu", "和:hé", "丰富的:fēngfùde", "蛋白质:dànbáizhì", "鸡蛋:Jīdàn", "牛奶:niúnǎi"),
        correctAnswer = "鸡蛋,和,牛奶,含有,丰富的,蛋白质",
        illustrationRes = 0,
        audioToSpeak = "鸡蛋和牛奶含有丰富的蛋白质。"
    ),
    Exercise(
        id = "u245_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di musim panas digigit nyamuk membuat kulit sangat gatal.",
        targetHanzi = "夏天 被 蚊子 咬了 一口 皮肤 很 痒",
        targetPinyin = "Xiàtiān bèi wénzi yǎole yìkǒu pífū hěn yǎng",
        wordChips = listOf("痒:yǎng", "很:hěn", "被:bèi", "一口:yìkǒu", "咬了:yǎole", "夏天:Xiàtiān", "蚊子:wénzi", "皮肤:pífū"),
        correctAnswer = "夏天,被,蚊子,咬了,一口,皮肤,很,痒",
        audioToSpeak = "夏天被蚊子咬了一口皮肤很痒。"
    )
)

val bab245Stage7Part2Exercises = listOf(
    Exercise(
        id = "u245_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蛋白质",
        targetPinyin = "dànbáizhì",
        targetTranslation = "protein",
        correctAnswer = "protein",
        audioToSpeak = "蛋白质",
        pictureOptions = listOf(
            PictureOption("u245_s7_p2_p1_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u245_s7_p2_p1_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u245_s7_p2_p1_1", "protein", "", R.drawable.art_hobby_painting, true),
            PictureOption("u245_s7_p2_p1_4", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),
    Exercise(
        id = "u245_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "痒",
        targetPinyin = "yǎng",
        targetTranslation = "gatal",
        correctAnswer = "gatal",
        audioToSpeak = "痒",
        pictureOptions = listOf(
            PictureOption("u245_s7_p2_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u245_s7_p2_p2_2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u245_s7_p2_p2_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u245_s7_p2_p2_1", "gatal", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u245_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仓库",
        targetPinyin = "cāngkù",
        targetTranslation = "gudang",
        correctAnswer = "gudang",
        audioToSpeak = "仓库",
        pictureOptions = listOf(
            PictureOption("u245_s7_p2_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u245_s7_p2_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u245_s7_p2_q3_pc1_opt2", "gudang", "", R.drawable.art_work_clipboard, true),
            PictureOption("u245_s7_p2_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u245_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "储存",
        targetPinyin = "chǔcún",
        targetTranslation = "menyimpan persediaan",
        correctAnswer = "menyimpan persediaan",
        audioToSpeak = "储存",
        pictureOptions = listOf(
            PictureOption("u245_s7_p2_q3_pc2_opt4", "menyimpan persediaan", "", R.drawable.art_work_materials, true),
            PictureOption("u245_s7_p2_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u245_s7_p2_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u245_s7_p2_q3_pc2_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u245_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u245_s7_p2_q3_1", "蛋白质", "dànbáizhì", "protein"),
            MatchPairItem("u245_s7_p2_q3_2", "痒", "yǎng", "gatal"),
            MatchPairItem("u245_s7_p2_q3_3", "仓库", "cāngkù", "gudang"),
            MatchPairItem("u245_s7_p2_q3_4", "储存", "chǔcún", "menyimpan persediaan")
        )
    ),
    Exercise(
        id = "u245_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "protein",
        sentenceWithBlank = "蛋白质 (________)",
        targetHanzi = "蛋白质",
        targetPinyin = "dànbáizhì",
        correctAnswer = "danbaizhi",
        keyboardKeys = listOf("d", "a", "n", "b", "i", "z", "h", "e", "o", "u", "g", "j"),
        audioToSpeak = "蛋白质"
    ),
    Exercise(
        id = "u245_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "gatal",
        sentenceWithBlank = "痒 (________)",
        targetHanzi = "痒",
        targetPinyin = "yǎng",
        correctAnswer = "yang",
        keyboardKeys = listOf("y", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "痒"
    ),
    Exercise(
        id = "u245_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "健身 后 适当 补充 蛋白质 帮助 肌肉 恢复",
        targetPinyin = "Jiànshēn hòu shìdàng bǔchōng dànbáizhì bāngzhù jīròu huīfù",
        targetTranslation = "Setelah berolahraga, asupan protein yang cukup membantu pemulihan otot.",
        options = listOf(
            "Setelah berolahraga, asupan protein yang cukup membantu pemulihan otot.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah berolahraga, asupan protein yang cukup membantu pemulihan otot.",
        audioToSpeak = "健身后适当补充蛋白质帮助肌肉恢复。"
    ),
    Exercise(
        id = "u245_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "皮肤 痒 的 时候 尽量 不要 用手 抓",
        targetPinyin = "Pífū yǎng de shíhou jǐnliàng búyào yòngshǒu zhuā",
        targetTranslation = "Saat kulit terasa gatal, usahakan jangan menggaruknya dengan tangan.",
        options = listOf(
            "Saat kulit terasa gatal, usahakan jangan menggaruknya dengan tangan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat kulit terasa gatal, usahakan jangan menggaruknya dengan tangan.",
        audioToSpeak = "皮肤痒的时候尽量不要用手抓。"
    ),
    Exercise(
        id = "u245_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "健身 后 适当 补充 蛋白质 帮助 肌肉 恢复",
        targetPinyin = "Jiànshēn hòu shìdàng bǔchōng dànbáizhì bāngzhù jīròu huīfù",
        targetTranslation = "Setelah berolahraga, asupan protein yang cukup membantu pemulihan otot.",
        sentenceWithBlank = "Setelah berolahraga, asupan ________ yang cukup membantu pemulihan otot.",
        options = listOf("protein", "menyimpan data", "menyimpan persediaan", "gudang"),
        correctAnswer = "protein",
        audioToSpeak = "健身后适当补充蛋白质帮助肌肉恢复。"
    ),
    Exercise(
        id = "u245_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah berolahraga, asupan protein yang cukup membantu pemulihan otot.",
        targetHanzi = "健身 后 适当 补充 蛋白质 帮助 肌肉 恢复",
        targetPinyin = "Jiànshēn hòu shìdàng bǔchōng dànbáizhì bāngzhù jīròu huīfù",
        wordChips = listOf("补充:bǔchōng", "恢复:huīfù", "肌肉:jīròu", "帮助:bāngzhù", "后:hòu", "适当:shìdàng", "蛋白质:dànbáizhì", "健身:Jiànshēn"),
        correctAnswer = "健身,后,适当,补充,蛋白质,帮助,肌肉,恢复",
        illustrationRes = 0,
        audioToSpeak = "健身后适当补充蛋白质帮助肌肉恢复。"
    ),
    Exercise(
        id = "u245_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Saat kulit terasa gatal, usahakan jangan menggaruknya dengan tangan.",
        targetHanzi = "皮肤 痒 的 时候 尽量 不要 用手 抓",
        targetPinyin = "Pífū yǎng de shíhou jǐnliàng búyào yòngshǒu zhuā",
        wordChips = listOf("不要:búyào", "的:de", "尽量:jǐnliàng", "痒:yǎng", "抓:zhuā", "时候:shíhou", "皮肤:Pífū", "用手:yòngshǒu"),
        correctAnswer = "皮肤,痒,的,时候,尽量,不要,用手,抓",
        audioToSpeak = "皮肤痒的时候尽量不要用手抓。"
    )
)
