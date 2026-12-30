package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab206Stage5Part1Exercises = listOf(
    Exercise(
        id = "u206_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "法官公正地审理了这起案件",
        targetPinyin = "Fǎguān gōngzhèng de shěnlǐ le zhè qǐ ànjiàn",
        targetTranslation = "Hakim mengadili kasus ini dengan adil.",
        dialogueSpeakerText = "队长下达了立即出发的命令",
        dialogueSpeakerPinyin = "Duìzhǎng xiàdá le lìjí chūfā de mìnglìng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("审理:shěnlǐ", "法官:Fǎguān", "地:de", "起:qǐ", "案件:ànjiàn", "了:le", "这:zhè", "公正:gōngzhèng"),
        correctAnswer = "法官,公正,地,审理,了,这,起,案件",
        audioToSpeak = "法官公正地审理了这起案件"
    ),
    Exercise(
        id = "u206_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "队长下达了立即出发的命令",
        targetPinyin = "Duìzhǎng xiàdá le lìjí chūfā de mìnglìng",
        targetTranslation = "Komandan memberi perintah untuk segera berangkat.",
        dialogueSpeakerText = "法官公正地审理了这起案件",
        dialogueSpeakerPinyin = "Fǎguān gōngzhèng de shěnlǐ le zhè qǐ ànjiàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("队长:Duìzhǎng", "的:de", "了:le", "出发:chūfā", "命令:mìnglìng", "立即:lìjí", "下达:xiàdá"),
        correctAnswer = "队长,下达,了,立即,出发,的,命令",
        audioToSpeak = "队长下达了立即出发的命令"
    ),
    Exercise(
        id = "u206_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "法官公正地审理了这起案件",
        targetPinyin = "Fǎguān gōngzhèng de shěnlǐ le zhè qǐ ànjiàn",
        targetTranslation = "Hakim mengadili kasus ini dengan adil.",
        sentenceWithBlank = "____ 公正 地 审理 了 这 起 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("法官:Fǎguān", "案件:ànjiàn", "审理:shěnlǐ", "地:de"),
        correctAnswer = "法官,案件",
        audioToSpeak = "法官公正地审理了这起案件"
    ),
    Exercise(
        id = "u206_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "队长下达了立即出发的命令",
        targetPinyin = "Duìzhǎng xiàdá le lìjí chūfā de mìnglìng",
        targetTranslation = "Komandan memberi perintah untuk segera berangkat.",
        sentenceWithBlank = "____ 下达 了 立即 出发 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("队长:Duìzhǎng", "命令:mìnglìng", "的:de", "了:le"),
        correctAnswer = "队长,命令",
        audioToSpeak = "队长下达了立即出发的命令"
    ),
    Exercise(
        id = "u206_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法官",
        targetPinyin = "fǎguān",
        targetTranslation = "hakim",
        correctAnswer = "hakim",
        audioToSpeak = "法官",
        pictureOptions = listOf(
            PictureOption("u206_s5_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u206_s5_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u206_s5_p1_opt1_1", "hakim", "", R.drawable.art_rel_uncle, true),
            PictureOption("u206_s5_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u206_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "命令",
        targetPinyin = "mìnglìng",
        targetTranslation = "perintah / memerintahkan",
        correctAnswer = "perintah / memerintahkan",
        audioToSpeak = "命令",
        pictureOptions = listOf(
            PictureOption("u206_s5_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u206_s5_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u206_s5_p1_opt2_1", "perintah / memerintahkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u206_s5_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false)
        )
    ),

    Exercise(
        id = "u206_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经商",
        targetPinyin = "jīngshāng",
        targetTranslation = "berdagang / berbisnis",
        correctAnswer = "berdagang / berbisnis",
        audioToSpeak = "经商",
        pictureOptions = listOf(
            PictureOption("u206_s5_p1_q3_pc1_opt3", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u206_s5_p1_q3_pc1_opt2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u206_s5_p1_q3_pc1_opt4", "berdagang / berbisnis", "", R.drawable.art_work_office, true),
            PictureOption("u206_s5_p1_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u206_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u206_s5_p1_m3_1", "法官", "fǎguān", "hakim"),
            MatchPairItem("u206_s5_p1_m3_2", "命令", "mìnglìng", "perintah / memerintahkan"),
            MatchPairItem("u206_s5_p1_m3_3", "经商", "jīngshāng", "berdagang / berbisnis")
        )
    ),

    Exercise(
        id = "u206_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hakim",
        sentenceWithBlank = "法官 (________)",
        targetHanzi = "法官",
        targetPinyin = "fǎguān",
        correctAnswer = "faguan",
        keyboardKeys = listOf("f", "a", "g", "u", "n", "e", "i", "o", "h", "s", "t", "l"),
        audioToSpeak = "法官"
    ),

    Exercise(
        id = "u206_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perintah / memerintahkan",
        sentenceWithBlank = "命令 (________)",
        targetHanzi = "命令",
        targetPinyin = "mìnglìng",
        correctAnswer = "mingling",
        keyboardKeys = listOf("m", "i", "n", "g", "l", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "命令"
    ),

    Exercise(
        id = "u206_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "法官 公正 地 审理 了 这 起 案件",
        targetPinyin = "Fǎguān gōngzhèng de shěnlǐ le zhè qǐ ànjiàn",
        targetTranslation = "Hakim mengadili kasus ini dengan adil.",
        correctAnswer = "Hakim mengadili kasus ini dengan adil.",
        audioToSpeak = "法官公正地审理了这起案件",
        options = listOf(
            "Hakim mengadili kasus ini dengan adil.",
            "Kalau alergi kacang tanah saat beli camilan harus cek komposisi.",
            "Sebelum meninggalkan kamar tolong matikan sakelar lampu.",
            "Musim dingin sebelum mandi ingat nyalakan pemanas air lebih dulu."
        )
    ),

    Exercise(
        id = "u206_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "队长 下达 了 立即 出发 的 命令",
        targetPinyin = "Duìzhǎng xiàdá le lìjí chūfā de mìnglìng",
        targetTranslation = "Komandan memberi perintah untuk segera berangkat.",
        correctAnswer = "Komandan memberi perintah untuk segera berangkat.",
        illustrationRes = 0,
        audioToSpeak = "队长下达了立即出发的命令",
        options = listOf(
            "Komandan memberi perintah untuk segera berangkat.",
            "Ayahnya selama bertahun-tahun berbisnis di wilayah selatan.",
            "Setelah menerima perintah pemadam segera meluncur ke lokasi.",
            "Seseorang jatuh ke sungai berteriak tolong, pejalan kaki segera menolong."
        )
    ),

    Exercise(
        id = "u206_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hakim mengadili kasus ini dengan adil.",
        targetHanzi = "法官 公正 地 审理 了 这 起 案件",
        targetPinyin = "Fǎguān gōngzhèng de shěnlǐ le zhè qǐ ànjiàn",
        wordChips = listOf("审理:shěnlǐ", "法官:Fǎguān", "地:de", "起:qǐ", "案件:ànjiàn", "了:le", "这:zhè", "公正:gōngzhèng"),
        correctAnswer = "法官,公正,地,审理,了,这,起,案件",
        illustrationRes = 0,
        audioToSpeak = "法官公正地审理了这起案件"
    ),

    Exercise(
        id = "u206_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Komandan memberi perintah untuk segera berangkat.",
        targetHanzi = "队长 下达 了 立即 出发 的 命令",
        targetPinyin = "Duìzhǎng xiàdá le lìjí chūfā de mìnglìng",
        wordChips = listOf("队长:Duìzhǎng", "的:de", "了:le", "出发:chūfā", "命令:mìnglìng", "立即:lìjí", "下达:xiàdá"),
        correctAnswer = "队长,下达,了,立即,出发,的,命令",
        audioToSpeak = "队长下达了立即出发的命令"
    )
)

val bab206Stage5Part2Exercises = listOf(
    Exercise(
        id = "u206_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "命令",
        targetPinyin = "mìnglìng",
        targetTranslation = "perintah / memerintahkan",
        correctAnswer = "perintah / memerintahkan",
        audioToSpeak = "命令",
        pictureOptions = listOf(
            PictureOption("u206_s5_p2_opt1_1", "perintah / memerintahkan", "", R.drawable.art_work_clipboard, true),
            PictureOption("u206_s5_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u206_s5_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u206_s5_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u206_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "经商",
        targetPinyin = "jīngshāng",
        targetTranslation = "berdagang / berbisnis",
        correctAnswer = "berdagang / berbisnis",
        audioToSpeak = "经商",
        pictureOptions = listOf(
            PictureOption("u206_s5_p2_opt2_1", "berdagang / berbisnis", "", R.drawable.art_work_office, true),
            PictureOption("u206_s5_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u206_s5_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u206_s5_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u206_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法官",
        targetPinyin = "fǎguān",
        targetTranslation = "hakim",
        correctAnswer = "hakim",
        audioToSpeak = "法官",
        pictureOptions = listOf(
            PictureOption("u206_s5_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u206_s5_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u206_s5_p2_q3_pc1_opt1", "hakim", "", R.drawable.art_rel_uncle, true),
            PictureOption("u206_s5_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u206_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u206_s5_p2_m3_1", "法官", "fǎguān", "hakim"),
            MatchPairItem("u206_s5_p2_m3_2", "命令", "mìnglìng", "perintah / memerintahkan"),
            MatchPairItem("u206_s5_p2_m3_3", "经商", "jīngshāng", "berdagang / berbisnis")
        )
    ),

    Exercise(
        id = "u206_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perintah / memerintahkan",
        sentenceWithBlank = "命令 (________)",
        targetHanzi = "命令",
        targetPinyin = "mìnglìng",
        correctAnswer = "mingling",
        keyboardKeys = listOf("m", "i", "n", "g", "l", "a", "e", "o", "u", "h", "s", "t"),
        audioToSpeak = "命令"
    ),

    Exercise(
        id = "u206_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berdagang / berbisnis",
        sentenceWithBlank = "经商 (________)",
        targetHanzi = "经商",
        targetPinyin = "jīngshāng",
        correctAnswer = "jingshang",
        keyboardKeys = listOf("j", "i", "n", "g", "s", "h", "a", "e", "o", "u", "t", "l"),
        audioToSpeak = "经商"
    ),

    Exercise(
        id = "u206_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 父亲 多年 来 一直 在 南方 经商",
        targetPinyin = "Tā fùqīn duōnián lái yìzhí zài nánfāng jīngshāng",
        targetTranslation = "Ayahnya selama bertahun-tahun berbisnis di wilayah selatan.",
        correctAnswer = "Ayahnya selama bertahun-tahun berbisnis di wilayah selatan.",
        audioToSpeak = "他父亲多年来一直在南方经商",
        options = listOf(
            "Ayahnya selama bertahun-tahun berbisnis di wilayah selatan.",
            "Sebelum meninggalkan kamar tolong matikan sakelar lampu.",
            "Musim dingin sebelum mandi ingat nyalakan pemanas air lebih dulu.",
            "Porselen biru putih Jingdezhen terkenal di seluruh dunia."
        )
    ),

    Exercise(
        id = "u206_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "消防员 接到 命令 后 立刻 赶往 现场",
        targetPinyin = "Xiāofángyuán jiēdào mìnglìng hòu lìkè gǎnwǎng xiànchǎng",
        targetTranslation = "Setelah menerima perintah pemadam segera meluncur ke lokasi.",
        correctAnswer = "Setelah menerima perintah pemadam segera meluncur ke lokasi.",
        illustrationRes = 0,
        audioToSpeak = "消防员接到命令后立刻赶往现场",
        options = listOf(
            "Setelah menerima perintah pemadam segera meluncur ke lokasi.",
            "Ayahnya selama bertahun-tahun berbisnis di wilayah selatan.",
            "Seseorang jatuh ke sungai berteriak tolong, pejalan kaki segera menolong.",
            "Di pelabuhan berlabuh banyak kapal pengangkut barang."
        )
    ),

    Exercise(
        id = "u206_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayahnya selama bertahun-tahun berbisnis di wilayah selatan.",
        targetHanzi = "他 父亲 多年 来 一直 在 南方 经商",
        targetPinyin = "Tā fùqīn duōnián lái yìzhí zài nánfāng jīngshāng",
        wordChips = listOf("一直:yìzhí", "南方:nánfāng", "经商:jīngshāng", "他:Tā", "来:lái", "多年:duōnián", "在:zài", "父亲:fùqīn"),
        correctAnswer = "他,父亲,多年,来,一直,在,南方,经商",
        illustrationRes = 0,
        audioToSpeak = "他父亲多年来一直在南方经商"
    ),

    Exercise(
        id = "u206_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Setelah menerima perintah pemadam segera meluncur ke lokasi.",
        targetHanzi = "消防员 接到 命令 后 立刻 赶往 现场",
        targetPinyin = "Xiāofángyuán jiēdào mìnglìng hòu lìkè gǎnwǎng xiànchǎng",
        wordChips = listOf("赶往:gǎnwǎng", "命令:mìnglìng", "立刻:lìkè", "后:hòu", "接到:jiēdào", "消防员:Xiāofángyuán", "现场:xiànchǎng"),
        correctAnswer = "消防员,接到,命令,后,立刻,赶往,现场",
        audioToSpeak = "消防员接到命令后立刻赶往现场"
    )
)
