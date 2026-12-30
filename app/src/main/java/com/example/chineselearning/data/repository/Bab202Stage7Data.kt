package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab202Stage7Part1Exercises = listOf(
    Exercise(
        id = "u202_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "一群蚂蚁正在搬运一块面包屑",
        targetPinyin = "Yì qún mǎyǐ zhèngzài bānyùn yí kuài miànbāo xiè",
        targetTranslation = "Sekelompok semut sedang mengangkut remah roti.",
        dialogueSpeakerText = "他一口气爬上了十楼",
        dialogueSpeakerPinyin = "Tā yìkǒuqì pá shàng le shí lóu",
        dialogueBlankIsFirst = true,
        wordChips = listOf("一:Yì", "蚂蚁:mǎyǐ", "面包:miànbāo", "正在:zhèngzài", "一:yí", "搬运:bānyùn", "屑:xiè", "块:kuài", "群:qún"),
        correctAnswer = "一,群,蚂蚁,正在,搬运,一,块,面包,屑",
        audioToSpeak = "一群蚂蚁正在搬运一块面包屑"
    ),
    Exercise(
        id = "u202_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他一口气爬上了十楼",
        targetPinyin = "Tā yìkǒuqì pá shàng le shí lóu",
        targetTranslation = "Dia naik sampai lantai sepuluh sekaligus tanpa berhenti.",
        dialogueSpeakerText = "一群蚂蚁正在搬运一块面包屑",
        dialogueSpeakerPinyin = "Yì qún mǎyǐ zhèngzài bānyùn yí kuài miànbāo xiè",
        dialogueBlankIsFirst = false,
        wordChips = listOf("爬:pá", "了:le", "楼:lóu", "上:shàng", "他:Tā", "一口气:yìkǒuqì", "十:shí"),
        correctAnswer = "他,一口气,爬,上,了,十,楼",
        audioToSpeak = "他一口气爬上了十楼"
    ),
    Exercise(
        id = "u202_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "一群蚂蚁正在搬运一块面包屑",
        targetPinyin = "Yì qún mǎyǐ zhèngzài bānyùn yí kuài miànbāo xiè",
        targetTranslation = "Sekelompok semut sedang mengangkut remah roti.",
        sentenceWithBlank = "____ 群 蚂蚁 正在 搬运 一 块 面包 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("一:Yì", "屑:xiè", "蚂蚁:mǎyǐ", "面包:miànbāo"),
        correctAnswer = "一,屑",
        audioToSpeak = "一群蚂蚁正在搬运一块面包屑"
    ),
    Exercise(
        id = "u202_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他一口气爬上了十楼",
        targetPinyin = "Tā yìkǒuqì pá shàng le shí lóu",
        targetTranslation = "Dia naik sampai lantai sepuluh sekaligus tanpa berhenti.",
        sentenceWithBlank = "____ 一口气 爬 上 了 十 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "楼:lóu", "爬:pá", "了:le"),
        correctAnswer = "他,楼",
        audioToSpeak = "他一口气爬上了十楼"
    ),
    Exercise(
        id = "u202_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蚂蚁",
        targetPinyin = "mǎyǐ",
        targetTranslation = "semut",
        correctAnswer = "semut",
        audioToSpeak = "蚂蚁",
        pictureOptions = listOf(
            PictureOption("u202_s7_p1_opt1_1", "semut", "", R.drawable.art_nature_bird, true),
            PictureOption("u202_s7_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u202_s7_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u202_s7_p1_opt1_4", "burung", "", R.drawable.art_food_cake, false)
        )
    ),

    Exercise(
        id = "u202_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一口气",
        targetPinyin = "yìkǒuqì",
        targetTranslation = "dalam sekali tarikan napas",
        correctAnswer = "dalam sekali tarikan napas",
        audioToSpeak = "一口气",
        pictureOptions = listOf(
            PictureOption("u202_s7_p1_opt2_1", "dalam sekali tarikan napas", "", R.drawable.art_weather_sunny, true),
            PictureOption("u202_s7_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u202_s7_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u202_s7_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u202_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u202_s7_p1_m3_1", "蚂蚁", "mǎyǐ", "semut"),
            MatchPairItem("u202_s7_p1_m3_2", "一口气", "yìkǒuqì", "dalam sekali tarikan napas")
        )
    ),

    Exercise(
        id = "u202_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "semut",
        sentenceWithBlank = "蚂蚁 (________)",
        targetHanzi = "蚂蚁",
        targetPinyin = "mǎyǐ",
        correctAnswer = "mayi",
        keyboardKeys = listOf("m", "a", "y", "i", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "蚂蚁"
    ),

    Exercise(
        id = "u202_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dalam sekali tarikan napas",
        sentenceWithBlank = "一口气 (________)",
        targetHanzi = "一口气",
        targetPinyin = "yìkǒuqì",
        correctAnswer = "yikouqi",
        keyboardKeys = listOf("y", "i", "k", "o", "u", "q", "a", "e", "n", "g", "h", "s"),
        audioToSpeak = "一口气"
    ),

    Exercise(
        id = "u202_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "一 群 蚂蚁 正在 搬运 一 块 面包 屑",
        targetPinyin = "Yì qún mǎyǐ zhèngzài bānyùn yí kuài miànbāo xiè",
        targetTranslation = "Sekelompok semut sedang mengangkut remah roti.",
        correctAnswer = "Sekelompok semut sedang mengangkut remah roti.",
        audioToSpeak = "一群蚂蚁正在搬运一块面包屑",
        options = listOf(
            "Sekelompok semut sedang mengangkut remah roti.",
            "Tugas yang diberikan guru sudah saya selesaikan.",
            "Silakan ke loket nomor tiga untuk mengurus pengembalian tiket.",
            "Membeli komputer ini bisa memilih pembayaran cicilan."
        )
    ),

    Exercise(
        id = "u202_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 一口气 爬 上 了 十 楼",
        targetPinyin = "Tā yìkǒuqì pá shàng le shí lóu",
        targetTranslation = "Dia naik sampai lantai sepuluh sekaligus tanpa berhenti.",
        correctAnswer = "Dia naik sampai lantai sepuluh sekaligus tanpa berhenti.",
        illustrationRes = 0,
        audioToSpeak = "他一口气爬上了十楼",
        options = listOf(
            "Dia naik sampai lantai sepuluh sekaligus tanpa berhenti.",
            "Luka belum sembuh, saat mandi jangan kena air.",
            "Sekelompok semut sedang mengangkut remah roti.",
            "Novel ini terlalu seru, saya membacanya habis sekaligus."
        )
    ),

    Exercise(
        id = "u202_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekelompok semut sedang mengangkut remah roti.",
        targetHanzi = "一 群 蚂蚁 正在 搬运 一 块 面包 屑",
        targetPinyin = "Yì qún mǎyǐ zhèngzài bānyùn yí kuài miànbāo xiè",
        wordChips = listOf("一:Yì", "蚂蚁:mǎyǐ", "面包:miànbāo", "正在:zhèngzài", "一:yí", "搬运:bānyùn", "屑:xiè", "块:kuài", "群:qún"),
        correctAnswer = "一,群,蚂蚁,正在,搬运,一,块,面包,屑",
        illustrationRes = 0,
        audioToSpeak = "一群蚂蚁正在搬运一块面包屑"
    ),

    Exercise(
        id = "u202_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia naik sampai lantai sepuluh sekaligus tanpa berhenti.",
        targetHanzi = "他 一口气 爬 上 了 十 楼",
        targetPinyin = "Tā yìkǒuqì pá shàng le shí lóu",
        wordChips = listOf("爬:pá", "了:le", "楼:lóu", "上:shàng", "他:Tā", "一口气:yìkǒuqì", "十:shí"),
        correctAnswer = "他,一口气,爬,上,了,十,楼",
        audioToSpeak = "他一口气爬上了十楼"
    )
)

val bab202Stage7Part2Exercises = listOf(
    Exercise(
        id = "u202_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一口气",
        targetPinyin = "yìkǒuqì",
        targetTranslation = "dalam sekali tarikan napas",
        correctAnswer = "dalam sekali tarikan napas",
        audioToSpeak = "一口气",
        pictureOptions = listOf(
            PictureOption("u202_s7_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u202_s7_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u202_s7_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u202_s7_p2_opt1_1", "dalam sekali tarikan napas", "", R.drawable.art_weather_sunny, true)
        )
    ),

    Exercise(
        id = "u202_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蚂蚁",
        targetPinyin = "mǎyǐ",
        targetTranslation = "semut",
        correctAnswer = "semut",
        audioToSpeak = "蚂蚁",
        pictureOptions = listOf(
            PictureOption("u202_s7_p2_q2_pc1_opt2", "burung", "", R.drawable.art_food_cake, false),
            PictureOption("u202_s7_p2_q2_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u202_s7_p2_q2_pc1_opt4", "semut", "", R.drawable.art_nature_bird, true),
            PictureOption("u202_s7_p2_q2_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u202_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u202_s7_p2_m2_1", "蚂蚁", "mǎyǐ", "semut"),
            MatchPairItem("u202_s7_p2_m2_2", "一口气", "yìkǒuqì", "dalam sekali tarikan napas")
        )
    ),

    Exercise(
        id = "u202_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dalam sekali tarikan napas",
        sentenceWithBlank = "一口气 (________)",
        targetHanzi = "一口气",
        targetPinyin = "yìkǒuqì",
        correctAnswer = "yikouqi",
        keyboardKeys = listOf("y", "i", "k", "o", "u", "q", "a", "e", "n", "g", "h", "s"),
        audioToSpeak = "一口气"
    ),

    Exercise(
        id = "u202_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 本 小说 太 精彩 了 我 一口气 看 完 了",
        targetPinyin = "Zhè běn xiǎoshuō tài jīngcǎi le wǒ yìkǒuqì kàn wán le",
        targetTranslation = "Novel ini terlalu seru, saya membacanya habis sekaligus.",
        correctAnswer = "Novel ini terlalu seru, saya membacanya habis sekaligus.",
        audioToSpeak = "这本小说太精彩了我一口气看完了",
        options = listOf(
            "Novel ini terlalu seru, saya membacanya habis sekaligus.",
            "Silakan ke loket nomor tiga untuk mengurus pengembalian tiket.",
            "Membeli komputer ini bisa memilih pembayaran cicilan.",
            "Kurir menghilangkan paket dan setuju ganti rugi sesuai harga asli."
        )
    ),

    Exercise(
        id = "u202_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "别 把 甜食 掉 在 地上 不然 会 引来 蚂蚁",
        targetPinyin = "Bié bǎ tiánshí diào zài dìshàng bùrán huì yǐnlái mǎyǐ",
        targetTranslation = "Jangan jatuhkan makanan manis ke lantai nanti mengundang semut.",
        correctAnswer = "Jangan jatuhkan makanan manis ke lantai nanti mengundang semut.",
        illustrationRes = 0,
        audioToSpeak = "别把甜食掉在地上不然会引来蚂蚁",
        options = listOf(
            "Jangan jatuhkan makanan manis ke lantai nanti mengundang semut.",
            "Sekelompok semut sedang mengangkut remah roti.",
            "Dia naik sampai lantai sepuluh sekaligus tanpa berhenti.",
            "Novel ini terlalu seru, saya membacanya habis sekaligus."
        )
    ),

    Exercise(
        id = "u202_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Novel ini terlalu seru, saya membacanya habis sekaligus.",
        targetHanzi = "这 本 小说 太 精彩 了 我 一口气 看 完 了",
        targetPinyin = "Zhè běn xiǎoshuō tài jīngcǎi le wǒ yìkǒuqì kàn wán le",
        wordChips = listOf("精彩:jīngcǎi", "我:wǒ", "看:kàn", "完:wán", "太:tài", "了:le", "本:běn", "了:le", "一口气:yìkǒuqì", "这:Zhè", "小说:xiǎoshuō"),
        correctAnswer = "这,本,小说,太,精彩,了,我,一口气,看,完,了",
        illustrationRes = 0,
        audioToSpeak = "这本小说太精彩了我一口气看完了"
    ),

    Exercise(
        id = "u202_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan jatuhkan makanan manis ke lantai nanti mengundang semut.",
        targetHanzi = "别 把 甜食 掉 在 地上 不然 会 引来 蚂蚁",
        targetPinyin = "Bié bǎ tiánshí diào zài dìshàng bùrán huì yǐnlái mǎyǐ",
        wordChips = listOf("在:zài", "掉:diào", "甜食:tiánshí", "蚂蚁:mǎyǐ", "会:huì", "别:Bié", "不然:bùrán", "引来:yǐnlái", "把:bǎ", "地上:dìshàng"),
        correctAnswer = "别,把,甜食,掉,在,地上,不然,会,引来,蚂蚁",
        audioToSpeak = "别把甜食掉在地上不然会引来蚂蚁"
    )
)
