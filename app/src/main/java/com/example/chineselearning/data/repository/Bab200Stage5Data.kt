package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab200Stage5Part1Exercises = listOf(
    Exercise(
        id = "u200_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他边看书边不时点头表示赞同",
        targetPinyin = "Tā biān kàn shū biān bùshí diǎntóu biǎoshì zàntóng",
        targetTranslation = "Dia membaca buku sambil sesekali mengangguk tanda setuju.",
        dialogueSpeakerText = "别因为一时冲动做出后悔的决定",
        dialogueSpeakerPinyin = "Bié yīnwèi yìshí chōngdòng zuòchū hòuhuǐ de juédìng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("书:shū", "表示:biǎoshì", "赞同:zàntóng", "他:Tā", "不时:bùshí", "边:biān", "看:kàn", "边:biān", "点头:diǎntóu"),
        correctAnswer = "他,边,看,书,边,不时,点头,表示,赞同",
        audioToSpeak = "他边看书边不时点头表示赞同"
    ),
    Exercise(
        id = "u200_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "别因为一时冲动做出后悔的决定",
        targetPinyin = "Bié yīnwèi yìshí chōngdòng zuòchū hòuhuǐ de juédìng",
        targetTranslation = "Jangan membuat keputusan yang disesali karena emosi sesaat.",
        dialogueSpeakerText = "他边看书边不时点头表示赞同",
        dialogueSpeakerPinyin = "Tā biān kàn shū biān bùshí diǎntóu biǎoshì zàntóng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("后悔:hòuhuǐ", "做出:zuòchū", "冲动:chōngdòng", "一时:yìshí", "别:Bié", "决定:juédìng", "因为:yīnwèi", "的:de"),
        correctAnswer = "别,因为,一时,冲动,做出,后悔,的,决定",
        audioToSpeak = "别因为一时冲动做出后悔的决定"
    ),
    Exercise(
        id = "u200_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他边看书边不时点头表示赞同",
        targetPinyin = "Tā biān kàn shū biān bùshí diǎntóu biǎoshì zàntóng",
        targetTranslation = "Dia membaca buku sambil sesekali mengangguk tanda setuju.",
        sentenceWithBlank = "____ 边 看 书 边 不时 点头 表示 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "赞同:zàntóng", "书:shū", "表示:biǎoshì"),
        correctAnswer = "他,赞同",
        audioToSpeak = "他边看书边不时点头表示赞同"
    ),
    Exercise(
        id = "u200_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "别因为一时冲动做出后悔的决定",
        targetPinyin = "Bié yīnwèi yìshí chōngdòng zuòchū hòuhuǐ de juédìng",
        targetTranslation = "Jangan membuat keputusan yang disesali karena emosi sesaat.",
        sentenceWithBlank = "____ 因为 一时 冲动 做出 后悔 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("别:Bié", "决定:juédìng", "后悔:hòuhuǐ", "做出:zuòchū"),
        correctAnswer = "别,决定",
        audioToSpeak = "别因为一时冲动做出后悔的决定"
    ),
    Exercise(
        id = "u200_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不时",
        targetPinyin = "bùshí",
        targetTranslation = "sesekali",
        correctAnswer = "sesekali",
        audioToSpeak = "不时",
        pictureOptions = listOf(
            PictureOption("u200_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u200_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u200_s5_p1_opt1_1", "sesekali", "", R.drawable.art_time_clock, true),
            PictureOption("u200_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u200_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一时",
        targetPinyin = "yìshí",
        targetTranslation = "sesaat / sementara waktu",
        correctAnswer = "sesaat / sementara waktu",
        audioToSpeak = "一时",
        pictureOptions = listOf(
            PictureOption("u200_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u200_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u200_s5_p1_opt2_1", "sesaat / sementara waktu", "", R.drawable.art_time_clock, true),
            PictureOption("u200_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u200_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报社",
        targetPinyin = "bàoshè",
        targetTranslation = "kantor surat kabar",
        correctAnswer = "kantor surat kabar",
        audioToSpeak = "报社",
        pictureOptions = listOf(
            PictureOption("u200_s5_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u200_s5_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u200_s5_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u200_s5_p1_q3_pc1_opt1", "kantor surat kabar", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u200_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u200_s5_p1_m3_1", "不时", "bùshí", "sesekali"),
            MatchPairItem("u200_s5_p1_m3_2", "一时", "yìshí", "sesaat / sementara waktu"),
            MatchPairItem("u200_s5_p1_m3_3", "报社", "bàoshè", "kantor surat kabar")
        )
    ),

    Exercise(
        id = "u200_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sesekali",
        sentenceWithBlank = "不时 (________)",
        targetHanzi = "不时",
        targetPinyin = "bùshí",
        correctAnswer = "bushi",
        keyboardKeys = listOf("b", "u", "s", "h", "i", "a", "e", "o", "n", "g", "t", "l"),
        audioToSpeak = "不时"
    ),

    Exercise(
        id = "u200_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sesaat / sementara waktu",
        sentenceWithBlank = "一时 (________)",
        targetHanzi = "一时",
        targetPinyin = "yìshí",
        correctAnswer = "yishi",
        keyboardKeys = listOf("y", "i", "s", "h", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "一时"
    ),

    Exercise(
        id = "u200_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 边 看 书 边 不时 点头 表示 赞同",
        targetPinyin = "Tā biān kàn shū biān bùshí diǎntóu biǎoshì zàntóng",
        targetTranslation = "Dia membaca buku sambil sesekali mengangguk tanda setuju.",
        correctAnswer = "Dia membaca buku sambil sesekali mengangguk tanda setuju.",
        audioToSpeak = "他边看书边不时点头表示赞同",
        options = listOf(
            "Dia membaca buku sambil sesekali mengangguk tanda setuju.",
            "Kita harus menghormati perbedaan antarbudaya.",
            "Sifatnya ceria dan selalu pandai menghidupkan suasana.",
            "Aplikasi navigasi bisa menampilkan kondisi jalan secara real-time."
        )
    ),

    Exercise(
        id = "u200_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "别 因为 一时 冲动 做出 后悔 的 决定",
        targetPinyin = "Bié yīnwèi yìshí chōngdòng zuòchū hòuhuǐ de juédìng",
        targetTranslation = "Jangan membuat keputusan yang disesali karena emosi sesaat.",
        correctAnswer = "Jangan membuat keputusan yang disesali karena emosi sesaat.",
        illustrationRes = 0,
        audioToSpeak = "别因为一时冲动做出后悔的决定",
        options = listOf(
            "Jangan membuat keputusan yang disesali karena emosi sesaat.",
            "Kakak setelah lulus bekerja di kantor surat kabar sebagai jurnalis.",
            "Dari luar jendela sesekali terdengar kicauan burung yang merdu.",
            "Anak kucing ini sangat nakal selalu suka mencakar gorden."
        )
    ),

    Exercise(
        id = "u200_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia membaca buku sambil sesekali mengangguk tanda setuju.",
        targetHanzi = "他 边 看 书 边 不时 点头 表示 赞同",
        targetPinyin = "Tā biān kàn shū biān bùshí diǎntóu biǎoshì zàntóng",
        wordChips = listOf("书:shū", "表示:biǎoshì", "赞同:zàntóng", "他:Tā", "不时:bùshí", "边:biān", "看:kàn", "边:biān", "点头:diǎntóu"),
        correctAnswer = "他,边,看,书,边,不时,点头,表示,赞同",
        illustrationRes = 0,
        audioToSpeak = "他边看书边不时点头表示赞同"
    ),

    Exercise(
        id = "u200_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jangan membuat keputusan yang disesali karena emosi sesaat.",
        targetHanzi = "别 因为 一时 冲动 做出 后悔 的 决定",
        targetPinyin = "Bié yīnwèi yìshí chōngdòng zuòchū hòuhuǐ de juédìng",
        wordChips = listOf("后悔:hòuhuǐ", "做出:zuòchū", "冲动:chōngdòng", "一时:yìshí", "别:Bié", "决定:juédìng", "因为:yīnwèi", "的:de"),
        correctAnswer = "别,因为,一时,冲动,做出,后悔,的,决定",
        audioToSpeak = "别因为一时冲动做出后悔的决定"
    )
)

val bab200Stage5Part2Exercises = listOf(
    Exercise(
        id = "u200_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "一时",
        targetPinyin = "yìshí",
        targetTranslation = "sesaat / sementara waktu",
        correctAnswer = "sesaat / sementara waktu",
        audioToSpeak = "一时",
        pictureOptions = listOf(
            PictureOption("u200_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u200_s5_p2_opt1_1", "sesaat / sementara waktu", "", R.drawable.art_time_clock, true),
            PictureOption("u200_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u200_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u200_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "报社",
        targetPinyin = "bàoshè",
        targetTranslation = "kantor surat kabar",
        correctAnswer = "kantor surat kabar",
        audioToSpeak = "报社",
        pictureOptions = listOf(
            PictureOption("u200_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u200_s5_p2_opt2_1", "kantor surat kabar", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u200_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u200_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u200_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不时",
        targetPinyin = "bùshí",
        targetTranslation = "sesekali",
        correctAnswer = "sesekali",
        audioToSpeak = "不时",
        pictureOptions = listOf(
            PictureOption("u200_s5_p2_q3_pc1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u200_s5_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u200_s5_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u200_s5_p2_q3_pc1_opt4", "sesekali", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u200_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u200_s5_p2_m3_1", "不时", "bùshí", "sesekali"),
            MatchPairItem("u200_s5_p2_m3_2", "一时", "yìshí", "sesaat / sementara waktu"),
            MatchPairItem("u200_s5_p2_m3_3", "报社", "bàoshè", "kantor surat kabar")
        )
    ),

    Exercise(
        id = "u200_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sesaat / sementara waktu",
        sentenceWithBlank = "一时 (________)",
        targetHanzi = "一时",
        targetPinyin = "yìshí",
        correctAnswer = "yishi",
        keyboardKeys = listOf("y", "i", "s", "h", "a", "e", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "一时"
    ),

    Exercise(
        id = "u200_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kantor surat kabar",
        sentenceWithBlank = "报社 (________)",
        targetHanzi = "报社",
        targetPinyin = "bàoshè",
        correctAnswer = "baoshe",
        keyboardKeys = listOf("b", "a", "o", "s", "h", "e", "i", "u", "n", "g", "t", "l"),
        audioToSpeak = "报社"
    ),

    Exercise(
        id = "u200_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "姐姐 毕业 后 去 了 一 家 报社 当 记者",
        targetPinyin = "Jiějie bìyè hòu qù le yì jiā bàoshè dāng jìzhě",
        targetTranslation = "Kakak setelah lulus bekerja di kantor surat kabar sebagai jurnalis.",
        correctAnswer = "Kakak setelah lulus bekerja di kantor surat kabar sebagai jurnalis.",
        audioToSpeak = "姐姐毕业后去了一家报社当记者",
        options = listOf(
            "Kakak setelah lulus bekerja di kantor surat kabar sebagai jurnalis.",
            "Sifatnya ceria dan selalu pandai menghidupkan suasana.",
            "Aplikasi navigasi bisa menampilkan kondisi jalan secara real-time.",
            "Kecepatan maksimum kereta cepat bisa melampaui 300 km per jam."
        )
    ),

    Exercise(
        id = "u200_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "窗外 不时 传来 阵阵 清脆 的 鸟叫声",
        targetPinyin = "Chuāngwài bùshí chuánlái zhènzhèn qīngcuì de niǎojiàoshēng",
        targetTranslation = "Dari luar jendela sesekali terdengar kicauan burung yang merdu.",
        correctAnswer = "Dari luar jendela sesekali terdengar kicauan burung yang merdu.",
        illustrationRes = 0,
        audioToSpeak = "窗外不时传来阵阵清脆的鸟叫声",
        options = listOf(
            "Dari luar jendela sesekali terdengar kicauan burung yang merdu.",
            "Kakak setelah lulus bekerja di kantor surat kabar sebagai jurnalis.",
            "Anak kucing ini sangat nakal selalu suka mencakar gorden.",
            "Dia tidak pernah pelit selalu senang berbagi."
        )
    ),

    Exercise(
        id = "u200_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kakak setelah lulus bekerja di kantor surat kabar sebagai jurnalis.",
        targetHanzi = "姐姐 毕业 后 去 了 一 家 报社 当 记者",
        targetPinyin = "Jiějie bìyè hòu qù le yì jiā bàoshè dāng jìzhě",
        wordChips = listOf("记者:jìzhě", "姐姐:Jiějie", "去:qù", "毕业:bìyè", "了:le", "一:yì", "当:dāng", "报社:bàoshè", "后:hòu", "家:jiā"),
        correctAnswer = "姐姐,毕业,后,去,了,一,家,报社,当,记者",
        illustrationRes = 0,
        audioToSpeak = "姐姐毕业后去了一家报社当记者"
    ),

    Exercise(
        id = "u200_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dari luar jendela sesekali terdengar kicauan burung yang merdu.",
        targetHanzi = "窗外 不时 传来 阵阵 清脆 的 鸟叫声",
        targetPinyin = "Chuāngwài bùshí chuánlái zhènzhèn qīngcuì de niǎojiàoshēng",
        wordChips = listOf("阵阵:zhènzhèn", "窗外:Chuāngwài", "不时:bùshí", "的:de", "传来:chuánlái", "清脆:qīngcuì", "鸟叫声:niǎojiàoshēng"),
        correctAnswer = "窗外,不时,传来,阵阵,清脆,的,鸟叫声",
        audioToSpeak = "窗外不时传来阵阵清脆的鸟叫声"
    )
)
