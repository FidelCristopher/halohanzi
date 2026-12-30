package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab205Stage5Part1Exercises = listOf(
    Exercise(
        id = "u205_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们已经预订好了羽毛球比赛场地",
        targetPinyin = "Wǒmen yǐjīng yùdìng hǎo le yǔmáoqiú bǐsài chǎngdì",
        targetTranslation = "Kami sudah memesan lapangan untuk pertandingan bulu tangkis.",
        dialogueSpeakerText = "请告诉医生具体是哪个部位疼",
        dialogueSpeakerPinyin = "Qǐng gàosu yīshēng jùtǐ shì nǎge bùwèi téng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("预订:yùdìng", "羽毛球:yǔmáoqiú", "好:hǎo", "场地:chǎngdì", "我们:Wǒmen", "了:le", "已经:yǐjīng", "比赛:bǐsài"),
        correctAnswer = "我们,已经,预订,好,了,羽毛球,比赛,场地",
        audioToSpeak = "我们已经预订好了羽毛球比赛场地"
    ),
    Exercise(
        id = "u205_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请告诉医生具体是哪个部位疼",
        targetPinyin = "Qǐng gàosu yīshēng jùtǐ shì nǎge bùwèi téng",
        targetTranslation = "Tolong beri tahu dokter bagian mana tepatnya yang sakit.",
        dialogueSpeakerText = "我们已经预订好了羽毛球比赛场地",
        dialogueSpeakerPinyin = "Wǒmen yǐjīng yùdìng hǎo le yǔmáoqiú bǐsài chǎngdì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("具体:jùtǐ", "医生:yīshēng", "告诉:gàosu", "疼:téng", "哪个:nǎge", "是:shì", "请:Qǐng", "部位:bùwèi"),
        correctAnswer = "请,告诉,医生,具体,是,哪个,部位,疼",
        audioToSpeak = "请告诉医生具体是哪个部位疼"
    ),
    Exercise(
        id = "u205_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们已经预订好了羽毛球比赛场地",
        targetPinyin = "Wǒmen yǐjīng yùdìng hǎo le yǔmáoqiú bǐsài chǎngdì",
        targetTranslation = "Kami sudah memesan lapangan untuk pertandingan bulu tangkis.",
        sentenceWithBlank = "____ 已经 预订 好 了 羽毛球 比赛 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "场地:chǎngdì", "预订:yùdìng", "羽毛球:yǔmáoqiú"),
        correctAnswer = "我们,场地",
        audioToSpeak = "我们已经预订好了羽毛球比赛场地"
    ),
    Exercise(
        id = "u205_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请告诉医生具体是哪个部位疼",
        targetPinyin = "Qǐng gàosu yīshēng jùtǐ shì nǎge bùwèi téng",
        targetTranslation = "Tolong beri tahu dokter bagian mana tepatnya yang sakit.",
        sentenceWithBlank = "____ 告诉 医生 具体 是 哪个 部位 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "疼:téng", "具体:jùtǐ", "医生:yīshēng"),
        correctAnswer = "请,疼",
        audioToSpeak = "请告诉医生具体是哪个部位疼"
    ),
    Exercise(
        id = "u205_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场地",
        targetPinyin = "chǎngdì",
        targetTranslation = "lokasi",
        correctAnswer = "lokasi",
        audioToSpeak = "场地",
        pictureOptions = listOf(
            PictureOption("u205_s5_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u205_s5_p1_opt1_1", "lokasi", "", R.drawable.art_tour_travel, true),
            PictureOption("u205_s5_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u205_s5_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),

    Exercise(
        id = "u205_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "部位",
        targetPinyin = "bùwèi",
        targetTranslation = "bagian (tubuh/benda)",
        correctAnswer = "bagian (tubuh/benda)",
        audioToSpeak = "部位",
        pictureOptions = listOf(
            PictureOption("u205_s5_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u205_s5_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u205_s5_p1_opt2_1", "bagian (tubuh/benda)", "", R.drawable.art_med_healthy, true),
            PictureOption("u205_s5_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u205_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "碰撞",
        targetPinyin = "pèngzhuàng",
        targetTranslation = "benturan",
        correctAnswer = "benturan",
        audioToSpeak = "碰撞",
        pictureOptions = listOf(
            PictureOption("u205_s5_p1_q3_pc1_opt2", "benturan", "", R.drawable.art_edu_notebook, true),
            PictureOption("u205_s5_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u205_s5_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u205_s5_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u205_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u205_s5_p1_m3_1", "场地", "chǎngdì", "lokasi"),
            MatchPairItem("u205_s5_p1_m3_2", "部位", "bùwèi", "bagian (tubuh/benda)"),
            MatchPairItem("u205_s5_p1_m3_3", "碰撞", "pèngzhuàng", "benturan")
        )
    ),

    Exercise(
        id = "u205_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lokasi",
        sentenceWithBlank = "场地 (________)",
        targetHanzi = "场地",
        targetPinyin = "chǎngdì",
        correctAnswer = "changdi",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "d", "i", "e", "o", "u", "s", "t"),
        audioToSpeak = "场地"
    ),

    Exercise(
        id = "u205_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagian (tubuh/benda)",
        sentenceWithBlank = "部位 (________)",
        targetHanzi = "部位",
        targetPinyin = "bùwèi",
        correctAnswer = "buwei",
        keyboardKeys = listOf("b", "u", "w", "e", "i", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "部位"
    ),

    Exercise(
        id = "u205_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 已经 预订 好 了 羽毛球 比赛 场地",
        targetPinyin = "Wǒmen yǐjīng yùdìng hǎo le yǔmáoqiú bǐsài chǎngdì",
        targetTranslation = "Kami sudah memesan lapangan untuk pertandingan bulu tangkis.",
        correctAnswer = "Kami sudah memesan lapangan untuk pertandingan bulu tangkis.",
        audioToSpeak = "我们已经预订好了羽毛球比赛场地",
        options = listOf(
            "Kami sudah memesan lapangan untuk pertandingan bulu tangkis.",
            "Tahun ini perusahaan membuka banyak posisi untuk lulusan baru.",
            "Kalau tidak tahu tanyalah, jangan diam karena gengsi.",
            "Semakin besar kekuasaan semakin berat pula tanggung jawabnya."
        )
    ),

    Exercise(
        id = "u205_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "请 告诉 医生 具体 是 哪个 部位 疼",
        targetPinyin = "Qǐng gàosu yīshēng jùtǐ shì nǎge bùwèi téng",
        targetTranslation = "Tolong beri tahu dokter bagian mana tepatnya yang sakit.",
        correctAnswer = "Tolong beri tahu dokter bagian mana tepatnya yang sakit.",
        illustrationRes = 0,
        audioToSpeak = "请告诉医生具体是哪个部位疼",
        options = listOf(
            "Tolong beri tahu dokter bagian mana tepatnya yang sakit.",
            "Pertemuan sudut pandang berbeda sering melahirkan ide bagus.",
            "Lokasi luas ini sangat cocok untuk menggelar festival musik.",
            "Hari ini selesai olahraga selera makanku sangat bagus."
        )
    ),

    Exercise(
        id = "u205_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kami sudah memesan lapangan untuk pertandingan bulu tangkis.",
        targetHanzi = "我们 已经 预订 好 了 羽毛球 比赛 场地",
        targetPinyin = "Wǒmen yǐjīng yùdìng hǎo le yǔmáoqiú bǐsài chǎngdì",
        wordChips = listOf("预订:yùdìng", "羽毛球:yǔmáoqiú", "好:hǎo", "场地:chǎngdì", "我们:Wǒmen", "了:le", "已经:yǐjīng", "比赛:bǐsài"),
        correctAnswer = "我们,已经,预订,好,了,羽毛球,比赛,场地",
        illustrationRes = 0,
        audioToSpeak = "我们已经预订好了羽毛球比赛场地"
    ),

    Exercise(
        id = "u205_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong beri tahu dokter bagian mana tepatnya yang sakit.",
        targetHanzi = "请 告诉 医生 具体 是 哪个 部位 疼",
        targetPinyin = "Qǐng gàosu yīshēng jùtǐ shì nǎge bùwèi téng",
        wordChips = listOf("具体:jùtǐ", "医生:yīshēng", "告诉:gàosu", "疼:téng", "哪个:nǎge", "是:shì", "请:Qǐng", "部位:bùwèi"),
        correctAnswer = "请,告诉,医生,具体,是,哪个,部位,疼",
        audioToSpeak = "请告诉医生具体是哪个部位疼"
    )
)

val bab205Stage5Part2Exercises = listOf(
    Exercise(
        id = "u205_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "部位",
        targetPinyin = "bùwèi",
        targetTranslation = "bagian (tubuh/benda)",
        correctAnswer = "bagian (tubuh/benda)",
        audioToSpeak = "部位",
        pictureOptions = listOf(
            PictureOption("u205_s5_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u205_s5_p2_opt1_1", "bagian (tubuh/benda)", "", R.drawable.art_med_healthy, true),
            PictureOption("u205_s5_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u205_s5_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u205_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "碰撞",
        targetPinyin = "pèngzhuàng",
        targetTranslation = "benturan",
        correctAnswer = "benturan",
        audioToSpeak = "碰撞",
        pictureOptions = listOf(
            PictureOption("u205_s5_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u205_s5_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u205_s5_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u205_s5_p2_opt2_1", "benturan", "", R.drawable.art_edu_notebook, true)
        )
    ),

    Exercise(
        id = "u205_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场地",
        targetPinyin = "chǎngdì",
        targetTranslation = "lokasi",
        correctAnswer = "lokasi",
        audioToSpeak = "场地",
        pictureOptions = listOf(
            PictureOption("u205_s5_p2_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u205_s5_p2_q3_pc1_opt2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u205_s5_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u205_s5_p2_q3_pc1_opt1", "lokasi", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u205_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u205_s5_p2_m3_1", "场地", "chǎngdì", "lokasi"),
            MatchPairItem("u205_s5_p2_m3_2", "部位", "bùwèi", "bagian (tubuh/benda)"),
            MatchPairItem("u205_s5_p2_m3_3", "碰撞", "pèngzhuàng", "benturan")
        )
    ),

    Exercise(
        id = "u205_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagian (tubuh/benda)",
        sentenceWithBlank = "部位 (________)",
        targetHanzi = "部位",
        targetPinyin = "bùwèi",
        correctAnswer = "buwei",
        keyboardKeys = listOf("b", "u", "w", "e", "i", "a", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "部位"
    ),

    Exercise(
        id = "u205_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "benturan",
        sentenceWithBlank = "碰撞 (________)",
        targetHanzi = "碰撞",
        targetPinyin = "pèngzhuàng",
        correctAnswer = "pengzhuang",
        keyboardKeys = listOf("p", "e", "n", "g", "z", "h", "u", "a", "i", "o", "s", "t"),
        audioToSpeak = "碰撞"
    ),

    Exercise(
        id = "u205_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不同 观点 的 碰撞 往往 能 产生 好 创意",
        targetPinyin = "Bùtóng guāndiǎn de pèngzhuàng wǎngwǎng néng chǎnshēng hǎo chuàngyì",
        targetTranslation = "Pertemuan sudut pandang berbeda sering melahirkan ide bagus.",
        correctAnswer = "Pertemuan sudut pandang berbeda sering melahirkan ide bagus.",
        audioToSpeak = "不同观点的碰撞往往能产生好创意",
        options = listOf(
            "Pertemuan sudut pandang berbeda sering melahirkan ide bagus.",
            "Kalau tidak tahu tanyalah, jangan diam karena gengsi.",
            "Semakin besar kekuasaan semakin berat pula tanggung jawabnya.",
            "Kesepakatan penting tidak boleh hanya sebatas lisan."
        )
    ),

    Exercise(
        id = "u205_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "这 片 宽敞 的 场地 非常 适合 举办 音乐节",
        targetPinyin = "Zhè piàn kuānchang de chǎngdì fēicháng shìhé jǔbàn yīnyuèjié",
        targetTranslation = "Lokasi luas ini sangat cocok untuk menggelar festival musik.",
        correctAnswer = "Lokasi luas ini sangat cocok untuk menggelar festival musik.",
        illustrationRes = 0,
        audioToSpeak = "这片宽敞的场地非常适合举办音乐节",
        options = listOf(
            "Lokasi luas ini sangat cocok untuk menggelar festival musik.",
            "Pertemuan sudut pandang berbeda sering melahirkan ide bagus.",
            "Hari ini selesai olahraga selera makanku sangat bagus.",
            "Sebelum makan apel saya biasa mengupas kulitnya dulu."
        )
    ),

    Exercise(
        id = "u205_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertemuan sudut pandang berbeda sering melahirkan ide bagus.",
        targetHanzi = "不同 观点 的 碰撞 往往 能 产生 好 创意",
        targetPinyin = "Bùtóng guāndiǎn de pèngzhuàng wǎngwǎng néng chǎnshēng hǎo chuàngyì",
        wordChips = listOf("观点:guāndiǎn", "的:de", "不同:Bùtóng", "好:hǎo", "碰撞:pèngzhuàng", "产生:chǎnshēng", "能:néng", "往往:wǎngwǎng", "创意:chuàngyì"),
        correctAnswer = "不同,观点,的,碰撞,往往,能,产生,好,创意",
        illustrationRes = 0,
        audioToSpeak = "不同观点的碰撞往往能产生好创意"
    ),

    Exercise(
        id = "u205_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Lokasi luas ini sangat cocok untuk menggelar festival musik.",
        targetHanzi = "这 片 宽敞 的 场地 非常 适合 举办 音乐节",
        targetPinyin = "Zhè piàn kuānchang de chǎngdì fēicháng shìhé jǔbàn yīnyuèjié",
        wordChips = listOf("音乐节:yīnyuèjié", "宽敞:kuānchang", "举办:jǔbàn", "片:piàn", "非常:fēicháng", "场地:chǎngdì", "适合:shìhé", "这:Zhè", "的:de"),
        correctAnswer = "这,片,宽敞,的,场地,非常,适合,举办,音乐节",
        audioToSpeak = "这片宽敞的场地非常适合举办音乐节"
    )
)
