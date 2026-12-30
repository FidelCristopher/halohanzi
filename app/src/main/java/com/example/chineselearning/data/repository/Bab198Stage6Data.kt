package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab198Stage6Part1Exercises = listOf(
    Exercise(
        id = "u198_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大雨也无法阻挡大家前进的脚步",
        targetPinyin = "Dàyǔ yě wúfǎ zǔdǎng dàjiā qiánjìn de jiǎobù",
        targetTranslation = "Hujan deras pun tidak bisa menghalangi langkah maju semua orang.",
        dialogueSpeakerText = "小狗把骨头埋在了院子的土里",
        dialogueSpeakerPinyin = "Xiǎogǒu bǎ gǔtou mái zài le yuànzi de tǔ lǐ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("脚步:jiǎobù", "的:de", "前进:qiánjìn", "无法:wúfǎ", "也:yě", "大雨:Dàyǔ", "阻挡:zǔdǎng", "大家:dàjiā"),
        correctAnswer = "大雨,也,无法,阻挡,大家,前进,的,脚步",
        audioToSpeak = "大雨也无法阻挡大家前进的脚步"
    ),
    Exercise(
        id = "u198_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小狗把骨头埋在了院子的土里",
        targetPinyin = "Xiǎogǒu bǎ gǔtou mái zài le yuànzi de tǔ lǐ",
        targetTranslation = "Anak anjing mengubur tulang di tanah halaman.",
        dialogueSpeakerText = "大雨也无法阻挡大家前进的脚步",
        dialogueSpeakerPinyin = "Dàyǔ yě wúfǎ zǔdǎng dàjiā qiánjìn de jiǎobù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("院子:yuànzi", "了:le", "的:de", "在:zài", "小狗:Xiǎogǒu", "里:lǐ", "埋:mái", "土:tǔ", "骨头:gǔtou", "把:bǎ"),
        correctAnswer = "小狗,把,骨头,埋,在,了,院子,的,土,里",
        audioToSpeak = "小狗把骨头埋在了院子的土里"
    ),
    Exercise(
        id = "u198_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大雨也无法阻挡大家前进的脚步",
        targetPinyin = "Dàyǔ yě wúfǎ zǔdǎng dàjiā qiánjìn de jiǎobù",
        targetTranslation = "Hujan deras pun tidak bisa menghalangi langkah maju semua orang.",
        sentenceWithBlank = "____ 也 无法 阻挡 大家 前进 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大雨:Dàyǔ", "脚步:jiǎobù", "的:de", "前进:qiánjìn"),
        correctAnswer = "大雨,脚步",
        audioToSpeak = "大雨也无法阻挡大家前进的脚步"
    ),
    Exercise(
        id = "u198_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小狗把骨头埋在了院子的土里",
        targetPinyin = "Xiǎogǒu bǎ gǔtou mái zài le yuànzi de tǔ lǐ",
        targetTranslation = "Anak anjing mengubur tulang di tanah halaman.",
        sentenceWithBlank = "____ 把 骨头 埋 在 了 院子 的 土 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小狗:Xiǎogǒu", "里:lǐ", "院子:yuànzi", "了:le"),
        correctAnswer = "小狗,里",
        audioToSpeak = "小狗把骨头埋在了院子的土里"
    ),
    Exercise(
        id = "u198_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阻挡",
        targetPinyin = "zǔdǎng",
        targetTranslation = "menghalangi / membendung",
        correctAnswer = "menghalangi / membendung",
        audioToSpeak = "阻挡",
        pictureOptions = listOf(
            PictureOption("u198_s6_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u198_s6_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u198_s6_p1_opt1_1", "menghalangi / membendung", "", R.drawable.art_mod_wrong, true),
            PictureOption("u198_s6_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u198_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "埋",
        targetPinyin = "mái",
        targetTranslation = "mengubur / membenamkan",
        correctAnswer = "mengubur / membenamkan",
        audioToSpeak = "埋",
        pictureOptions = listOf(
            PictureOption("u198_s6_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u198_s6_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u198_s6_p1_opt2_1", "mengubur / membenamkan", "", R.drawable.art_pos_down, true),
            PictureOption("u198_s6_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u198_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "印",
        targetPinyin = "yìn",
        targetTranslation = "mencetak / cap / bekas",
        correctAnswer = "mencetak / cap / bekas",
        audioToSpeak = "印",
        pictureOptions = listOf(
            PictureOption("u198_s6_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u198_s6_p1_q3_pc1_opt4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u198_s6_p1_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u198_s6_p1_q3_pc1_opt3", "mencetak / cap / bekas", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),
    Exercise(
        id = "u198_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u198_s6_p1_m3_1", "阻挡", "zǔdǎng", "menghalangi / membendung"),
            MatchPairItem("u198_s6_p1_m3_2", "埋", "mái", "mengubur / membenamkan"),
            MatchPairItem("u198_s6_p1_m3_3", "印", "yìn", "mencetak / cap / bekas")
        )
    ),

    Exercise(
        id = "u198_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghalangi / membendung",
        sentenceWithBlank = "阻挡 (________)",
        targetHanzi = "阻挡",
        targetPinyin = "zǔdǎng",
        correctAnswer = "zudang",
        keyboardKeys = listOf("z", "u", "d", "a", "n", "g", "e", "i", "o", "h", "s", "t"),
        audioToSpeak = "阻挡"
    ),

    Exercise(
        id = "u198_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengubur / membenamkan",
        sentenceWithBlank = "埋 (________)",
        targetHanzi = "埋",
        targetPinyin = "mái",
        correctAnswer = "mai",
        keyboardKeys = listOf("m", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "埋"
    ),

    Exercise(
        id = "u198_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大雨 也 无法 阻挡 大家 前进 的 脚步",
        targetPinyin = "Dàyǔ yě wúfǎ zǔdǎng dàjiā qiánjìn de jiǎobù",
        targetTranslation = "Hujan deras pun tidak bisa menghalangi langkah maju semua orang.",
        correctAnswer = "Hujan deras pun tidak bisa menghalangi langkah maju semua orang.",
        audioToSpeak = "大雨也无法阻挡大家前进的脚步",
        options = listOf(
            "Hujan deras pun tidak bisa menghalangi langkah maju semua orang.",
            "Daya ingatnya sungguh menakjubkan.",
            "Iklim musim dingin di utara cukup kering.",
            "Cuaca kering ingatlah banyak minum air."
        )
    ),

    Exercise(
        id = "u198_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小狗 把 骨头 埋 在 了 院子 的 土 里",
        targetPinyin = "Xiǎogǒu bǎ gǔtou mái zài le yuànzi de tǔ lǐ",
        targetTranslation = "Anak anjing mengubur tulang di tanah halaman.",
        correctAnswer = "Anak anjing mengubur tulang di tanah halaman.",
        illustrationRes = 0,
        audioToSpeak = "小狗把骨头埋在了院子的土里",
        options = listOf(
            "Anak anjing mengubur tulang di tanah halaman.",
            "Hujan deras pun tidak bisa menghalangi langkah maju semua orang.",
            "Buku album gambar ini dicetak sangat jelas.",
            "Di atas salju tertinggal sederetan jejak kaki."
        )
    ),

    Exercise(
        id = "u198_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hujan deras pun tidak bisa menghalangi langkah maju semua orang.",
        targetHanzi = "大雨 也 无法 阻挡 大家 前进 的 脚步",
        targetPinyin = "Dàyǔ yě wúfǎ zǔdǎng dàjiā qiánjìn de jiǎobù",
        wordChips = listOf("脚步:jiǎobù", "的:de", "前进:qiánjìn", "无法:wúfǎ", "也:yě", "大雨:Dàyǔ", "阻挡:zǔdǎng", "大家:dàjiā"),
        correctAnswer = "大雨,也,无法,阻挡,大家,前进,的,脚步",
        illustrationRes = 0,
        audioToSpeak = "大雨也无法阻挡大家前进的脚步"
    ),

    Exercise(
        id = "u198_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak anjing mengubur tulang di tanah halaman.",
        targetHanzi = "小狗 把 骨头 埋 在 了 院子 的 土 里",
        targetPinyin = "Xiǎogǒu bǎ gǔtou mái zài le yuànzi de tǔ lǐ",
        wordChips = listOf("院子:yuànzi", "了:le", "的:de", "在:zài", "小狗:Xiǎogǒu", "里:lǐ", "埋:mái", "土:tǔ", "骨头:gǔtou", "把:bǎ"),
        correctAnswer = "小狗,把,骨头,埋,在,了,院子,的,土,里",
        audioToSpeak = "小狗把骨头埋在了院子的土里"
    )
)

val bab198Stage6Part2Exercises = listOf(
    Exercise(
        id = "u198_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "埋",
        targetPinyin = "mái",
        targetTranslation = "mengubur / membenamkan",
        correctAnswer = "mengubur / membenamkan",
        audioToSpeak = "埋",
        pictureOptions = listOf(
            PictureOption("u198_s6_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u198_s6_p2_opt1_1", "mengubur / membenamkan", "", R.drawable.art_pos_down, true),
            PictureOption("u198_s6_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u198_s6_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u198_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "印",
        targetPinyin = "yìn",
        targetTranslation = "mencetak / cap / bekas",
        correctAnswer = "mencetak / cap / bekas",
        audioToSpeak = "印",
        pictureOptions = listOf(
            PictureOption("u198_s6_p2_opt2_1", "mencetak / cap / bekas", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u198_s6_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u198_s6_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u198_s6_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u198_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "阻挡",
        targetPinyin = "zǔdǎng",
        targetTranslation = "menghalangi / membendung",
        correctAnswer = "menghalangi / membendung",
        audioToSpeak = "阻挡",
        pictureOptions = listOf(
            PictureOption("u198_s6_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u198_s6_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u198_s6_p2_q3_pc1_opt1", "menghalangi / membendung", "", R.drawable.art_mod_wrong, true),
            PictureOption("u198_s6_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u198_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u198_s6_p2_m3_1", "阻挡", "zǔdǎng", "menghalangi / membendung"),
            MatchPairItem("u198_s6_p2_m3_2", "埋", "mái", "mengubur / membenamkan"),
            MatchPairItem("u198_s6_p2_m3_3", "印", "yìn", "mencetak / cap / bekas")
        )
    ),

    Exercise(
        id = "u198_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengubur / membenamkan",
        sentenceWithBlank = "埋 (________)",
        targetHanzi = "埋",
        targetPinyin = "mái",
        correctAnswer = "mai",
        keyboardKeys = listOf("m", "a", "i", "e", "o", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "埋"
    ),

    Exercise(
        id = "u198_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencetak / cap / bekas",
        sentenceWithBlank = "印 (________)",
        targetHanzi = "印",
        targetPinyin = "yìn",
        correctAnswer = "yin",
        keyboardKeys = listOf("y", "i", "n", "a", "e", "o", "u", "g", "h", "s", "t", "l"),
        audioToSpeak = "印"
    ),

    Exercise(
        id = "u198_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 画册 印 得 非常 清晰",
        targetPinyin = "Zhè běn huàcè yìn de fēicháng qīngxī",
        targetTranslation = "Buku album gambar ini dicetak sangat jelas.",
        correctAnswer = "Buku album gambar ini dicetak sangat jelas.",
        audioToSpeak = "这本画册印得非常清晰",
        options = listOf(
            "Buku album gambar ini dicetak sangat jelas.",
            "Iklim musim dingin di utara cukup kering.",
            "Cuaca kering ingatlah banyak minum air.",
            "Ketinggian gunung salju ini melebihi lima ribu meter."
        )
    ),

    Exercise(
        id = "u198_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "雪地 上 留 下 了 一 串 脚 印",
        targetPinyin = "Xuědì shàng liú xià le yí chuàn jiǎo yìn",
        targetTranslation = "Di atas salju tertinggal sederetan jejak kaki.",
        correctAnswer = "Di atas salju tertinggal sederetan jejak kaki.",
        illustrationRes = 0,
        audioToSpeak = "雪地上留下了一串脚印",
        options = listOf(
            "Di atas salju tertinggal sederetan jejak kaki.",
            "Anak anjing mengubur tulang di tanah halaman.",
            "Buku album gambar ini dicetak sangat jelas.",
            "Orang lain sudah membantumu ingatlah berterima kasih padanya."
        )
    ),

    Exercise(
        id = "u198_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Buku album gambar ini dicetak sangat jelas.",
        targetHanzi = "这 本 画册 印 得 非常 清晰",
        targetPinyin = "Zhè běn huàcè yìn de fēicháng qīngxī",
        wordChips = listOf("清晰:qīngxī", "非常:fēicháng", "这:Zhè", "印:yìn", "本:běn", "得:de", "画册:huàcè"),
        correctAnswer = "这,本,画册,印,得,非常,清晰",
        illustrationRes = 0,
        audioToSpeak = "这本画册印得非常清晰"
    ),

    Exercise(
        id = "u198_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di atas salju tertinggal sederetan jejak kaki.",
        targetHanzi = "雪地 上 留 下 了 一 串 脚 印",
        targetPinyin = "Xuědì shàng liú xià le yí chuàn jiǎo yìn",
        wordChips = listOf("一:yí", "脚:jiǎo", "印:yìn", "留:liú", "串:chuàn", "了:le", "上:shàng", "雪地:Xuědì", "下:xià"),
        correctAnswer = "雪地,上,留,下,了,一,串,脚,印",
        audioToSpeak = "雪地上留下了一串脚印"
    )
)
