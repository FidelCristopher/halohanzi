package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab213Stage6Part1Exercises = listOf(
    Exercise(
        id = "u213_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "比赛结束后队员们一起回看比赛录像",
        targetPinyin = "Bǐsài jiéshù hòu duìyuán men yìqǐ huíkàn bǐsài lùxiàng",
        targetTranslation = "Setelah pertandingan para pemain bersama menonton ulang rekaman video.",
        dialogueSpeakerText = "我们在录音棚里录制了这首合唱歌曲",
        dialogueSpeakerPinyin = "Wǒmen zài lùyīnpéng lǐ lùzhì le zhè shǒu héchàng gēqǔ",
        dialogueBlankIsFirst = true,
        wordChips = listOf("队员:duìyuán", "录像:lùxiàng", "一起:yìqǐ", "比赛:bǐsài", "结束:jiéshù", "回看:huíkàn", "们:men", "比赛:Bǐsài", "后:hòu"),
        correctAnswer = "比赛,结束,后,队员,们,一起,回看,比赛,录像",
        audioToSpeak = "比赛结束后队员们一起回看比赛录像"
    ),
    Exercise(
        id = "u213_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们在录音棚里录制了这首合唱歌曲",
        targetPinyin = "Wǒmen zài lùyīnpéng lǐ lùzhì le zhè shǒu héchàng gēqǔ",
        targetTranslation = "Kami merekam lagu paduan suara ini di studio rekaman.",
        dialogueSpeakerText = "比赛结束后队员们一起回看比赛录像",
        dialogueSpeakerPinyin = "Bǐsài jiéshù hòu duìyuán men yìqǐ huíkàn bǐsài lùxiàng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("歌曲:gēqǔ", "在:zài", "这:zhè", "了:le", "我们:Wǒmen", "首:shǒu", "里:lǐ", "合唱:héchàng", "录音棚:lùyīnpéng", "录制:lùzhì"),
        correctAnswer = "我们,在,录音棚,里,录制,了,这,首,合唱,歌曲",
        audioToSpeak = "我们在录音棚里录制了这首合唱歌曲"
    ),
    Exercise(
        id = "u213_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "比赛结束后队员们一起回看比赛录像",
        targetPinyin = "Bǐsài jiéshù hòu duìyuán men yìqǐ huíkàn bǐsài lùxiàng",
        targetTranslation = "Setelah pertandingan para pemain bersama menonton ulang rekaman video.",
        sentenceWithBlank = "____ 结束 后 队员 们 一起 回看 比赛 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("比赛:bǐsài", "录像:lùxiàng", "队员:duìyuán", "一起:yìqǐ"),
        correctAnswer = "比赛,录像",
        audioToSpeak = "比赛结束后队员们一起回看比赛录像"
    ),
    Exercise(
        id = "u213_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们在录音棚里录制了这首合唱歌曲",
        targetPinyin = "Wǒmen zài lùyīnpéng lǐ lùzhì le zhè shǒu héchàng gēqǔ",
        targetTranslation = "Kami merekam lagu paduan suara ini di studio rekaman.",
        sentenceWithBlank = "____ 在 录音棚 里 录制 了 这 首 合唱 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "歌曲:gēqǔ", "在:zài", "这:zhè"),
        correctAnswer = "我们,歌曲",
        audioToSpeak = "我们在录音棚里录制了这首合唱歌曲"
    ),
    Exercise(
        id = "u213_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "录像",
        targetPinyin = "lùxiàng",
        targetTranslation = "rekaman video",
        correctAnswer = "rekaman video",
        audioToSpeak = "录像",
        pictureOptions = listOf(
            PictureOption("u213_s6_p1_opt1_1", "rekaman video", "", R.drawable.art_digi_camera, true),
            PictureOption("u213_s6_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u213_s6_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u213_s6_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u213_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "录制",
        targetPinyin = "lùzhì",
        targetTranslation = "merekam (audio/video)",
        correctAnswer = "merekam (audio/video)",
        audioToSpeak = "录制",
        pictureOptions = listOf(
            PictureOption("u213_s6_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u213_s6_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u213_s6_p1_opt2_1", "merekam (audio/video)", "", R.drawable.art_digi_camera, true),
            PictureOption("u213_s6_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),

    Exercise(
        id = "u213_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有劲",
        targetPinyin = "yǒujìn",
        targetTranslation = "bertenaga",
        correctAnswer = "bertenaga",
        audioToSpeak = "有劲",
        pictureOptions = listOf(
            PictureOption("u213_s6_p1_q3_pc1_opt2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u213_s6_p1_q3_pc1_opt1", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u213_s6_p1_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u213_s6_p1_q3_pc1_opt3", "bertenaga", "", R.drawable.art_sport_running, true)
        )
    ),
    Exercise(
        id = "u213_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u213_s6_p1_m3_1", "录像", "lùxiàng", "rekaman video"),
            MatchPairItem("u213_s6_p1_m3_2", "录制", "lùzhì", "merekam (audio/video)"),
            MatchPairItem("u213_s6_p1_m3_3", "有劲", "yǒujìn", "bertenaga")
        )
    ),

    Exercise(
        id = "u213_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rekaman video",
        sentenceWithBlank = "录像 (________)",
        targetHanzi = "录像",
        targetPinyin = "lùxiàng",
        correctAnswer = "luxiang",
        keyboardKeys = listOf("l", "u", "x", "i", "a", "n", "g", "e", "o", "h", "s", "t"),
        audioToSpeak = "录像"
    ),

    Exercise(
        id = "u213_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merekam (audio/video)",
        sentenceWithBlank = "录制 (________)",
        targetHanzi = "录制",
        targetPinyin = "lùzhì",
        correctAnswer = "luzhi",
        keyboardKeys = listOf("l", "u", "z", "h", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "录制"
    ),

    Exercise(
        id = "u213_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "比赛 结束 后 队员 们 一起 回看 比赛 录像",
        targetPinyin = "Bǐsài jiéshù hòu duìyuán men yìqǐ huíkàn bǐsài lùxiàng",
        targetTranslation = "Setelah pertandingan para pemain bersama menonton ulang rekaman video.",
        correctAnswer = "Setelah pertandingan para pemain bersama menonton ulang rekaman video.",
        audioToSpeak = "比赛结束后队员们一起回看比赛录像",
        options = listOf(
            "Setelah pertandingan para pemain bersama menonton ulang rekaman video.",
            "Saat pemain tuan rumah masuk arena seluruh stadion bertepuk tangan meriah.",
            "Menghadiri acara resmi sebaiknya memakai busana yang rapi.",
            "Menyusun strategi belajar yang tepat membuat efisiensi berlipat ganda."
        )
    ),

    Exercise(
        id = "u213_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "我们 在 录音棚 里 录制 了 这 首 合唱 歌曲",
        targetPinyin = "Wǒmen zài lùyīnpéng lǐ lùzhì le zhè shǒu héchàng gēqǔ",
        targetTranslation = "Kami merekam lagu paduan suara ini di studio rekaman.",
        correctAnswer = "Kami merekam lagu paduan suara ini di studio rekaman.",
        illustrationRes = 0,
        audioToSpeak = "我们在录音棚里录制了这首合唱歌曲",
        options = listOf(
            "Kami merekam lagu paduan suara ini di studio rekaman.",
            "Setelah pertandingan para pemain bersama menonton ulang rekaman video.",
            "Setelah makan kenyang seluruh badan bertenaga, bekerja pun jauh lebih cepat.",
            "Dia khusus merekam video tutorial untuk dibagikan ke semua orang."
        )
    ),

    Exercise(
        id = "u213_s6_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah pertandingan para pemain bersama menonton ulang rekaman video.",
        targetHanzi = "比赛 结束 后 队员 们 一起 回看 比赛 录像",
        targetPinyin = "Bǐsài jiéshù hòu duìyuán men yìqǐ huíkàn bǐsài lùxiàng",
        wordChips = listOf("队员:duìyuán", "录像:lùxiàng", "一起:yìqǐ", "比赛:bǐsài", "结束:jiéshù", "回看:huíkàn", "们:men", "比赛:Bǐsài", "后:hòu"),
        correctAnswer = "比赛,结束,后,队员,们,一起,回看,比赛,录像",
        illustrationRes = 0,
        audioToSpeak = "比赛结束后队员们一起回看比赛录像"
    ),

    Exercise(
        id = "u213_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kami merekam lagu paduan suara ini di studio rekaman.",
        targetHanzi = "我们 在 录音棚 里 录制 了 这 首 合唱 歌曲",
        targetPinyin = "Wǒmen zài lùyīnpéng lǐ lùzhì le zhè shǒu héchàng gēqǔ",
        wordChips = listOf("歌曲:gēqǔ", "在:zài", "这:zhè", "了:le", "我们:Wǒmen", "首:shǒu", "里:lǐ", "合唱:héchàng", "录音棚:lùyīnpéng", "录制:lùzhì"),
        correctAnswer = "我们,在,录音棚,里,录制,了,这,首,合唱,歌曲",
        audioToSpeak = "我们在录音棚里录制了这首合唱歌曲"
    )
)

val bab213Stage6Part2Exercises = listOf(
    Exercise(
        id = "u213_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "录制",
        targetPinyin = "lùzhì",
        targetTranslation = "merekam (audio/video)",
        correctAnswer = "merekam (audio/video)",
        audioToSpeak = "录制",
        pictureOptions = listOf(
            PictureOption("u213_s6_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u213_s6_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u213_s6_p2_opt1_1", "merekam (audio/video)", "", R.drawable.art_digi_camera, true),
            PictureOption("u213_s6_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u213_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "有劲",
        targetPinyin = "yǒujìn",
        targetTranslation = "bertenaga",
        correctAnswer = "bertenaga",
        audioToSpeak = "有劲",
        pictureOptions = listOf(
            PictureOption("u213_s6_p2_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u213_s6_p2_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u213_s6_p2_opt2_1", "bertenaga", "", R.drawable.art_sport_running, true),
            PictureOption("u213_s6_p2_opt2_2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),

    Exercise(
        id = "u213_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "录像",
        targetPinyin = "lùxiàng",
        targetTranslation = "rekaman video",
        correctAnswer = "rekaman video",
        audioToSpeak = "录像",
        pictureOptions = listOf(
            PictureOption("u213_s6_p2_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u213_s6_p2_q3_pc1_opt3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u213_s6_p2_q3_pc1_opt2", "rekaman video", "", R.drawable.art_digi_camera, true),
            PictureOption("u213_s6_p2_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u213_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u213_s6_p2_m3_1", "录像", "lùxiàng", "rekaman video"),
            MatchPairItem("u213_s6_p2_m3_2", "录制", "lùzhì", "merekam (audio/video)"),
            MatchPairItem("u213_s6_p2_m3_3", "有劲", "yǒujìn", "bertenaga")
        )
    ),

    Exercise(
        id = "u213_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "merekam (audio/video)",
        sentenceWithBlank = "录制 (________)",
        targetHanzi = "录制",
        targetPinyin = "lùzhì",
        correctAnswer = "luzhi",
        keyboardKeys = listOf("l", "u", "z", "h", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "录制"
    ),

    Exercise(
        id = "u213_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bertenaga",
        sentenceWithBlank = "有劲 (________)",
        targetHanzi = "有劲",
        targetPinyin = "yǒujìn",
        correctAnswer = "youjin",
        keyboardKeys = listOf("y", "o", "u", "j", "i", "n", "a", "e", "g", "h", "s", "t"),
        audioToSpeak = "有劲"
    ),

    Exercise(
        id = "u213_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "吃 饱 饭 之后 浑身 有劲 干活 都 快 多 了",
        targetPinyin = "Chī bǎo fàn zhīhòu húnshēn yǒujìn gànhuó dōu kuài duō le",
        targetTranslation = "Setelah makan kenyang seluruh badan bertenaga, bekerja pun jauh lebih cepat.",
        correctAnswer = "Setelah makan kenyang seluruh badan bertenaga, bekerja pun jauh lebih cepat.",
        audioToSpeak = "吃饱饭之后浑身有劲干活都快多了",
        options = listOf(
            "Setelah makan kenyang seluruh badan bertenaga, bekerja pun jauh lebih cepat.",
            "Menghadiri acara resmi sebaiknya memakai busana yang rapi.",
            "Menyusun strategi belajar yang tepat membuat efisiensi berlipat ganda.",
            "Di acara tahunan kantor sesi paling seru adalah undian berhadiah."
        )
    ),

    Exercise(
        id = "u213_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 专门 录制 了 一 段 教学 视频 分享 给 大家",
        targetPinyin = "Tā zhuānmén lùzhì le yí duàn jiàoxué shìpín fēnxiǎng gěi dàjiā",
        targetTranslation = "Dia khusus merekam video tutorial untuk dibagikan ke semua orang.",
        correctAnswer = "Dia khusus merekam video tutorial untuk dibagikan ke semua orang.",
        illustrationRes = 0,
        audioToSpeak = "他专门录制了一段教学视频分享给大家",
        options = listOf(
            "Dia khusus merekam video tutorial untuk dibagikan ke semua orang.",
            "Kami merekam lagu paduan suara ini di studio rekaman.",
            "Setelah makan kenyang seluruh badan bertenaga, bekerja pun jauh lebih cepat.",
            "Setelah hujan deras muncul pelangi indah di cakrawala."
        )
    ),

    Exercise(
        id = "u213_s6_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah makan kenyang seluruh badan bertenaga, bekerja pun jauh lebih cepat.",
        targetHanzi = "吃 饱 饭 之后 浑身 有劲 干活 都 快 多 了",
        targetPinyin = "Chī bǎo fàn zhīhòu húnshēn yǒujìn gànhuó dōu kuài duō le",
        wordChips = listOf("饭:fàn", "吃:Chī", "了:le", "都:dōu", "干活:gànhuó", "浑身:húnshēn", "有劲:yǒujìn", "之后:zhīhòu", "多:duō", "饱:bǎo", "快:kuài"),
        correctAnswer = "吃,饱,饭,之后,浑身,有劲,干活,都,快,多,了",
        illustrationRes = 0,
        audioToSpeak = "吃饱饭之后浑身有劲干活都快多了"
    ),

    Exercise(
        id = "u213_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia khusus merekam video tutorial untuk dibagikan ke semua orang.",
        targetHanzi = "他 专门 录制 了 一 段 教学 视频 分享 给 大家",
        targetPinyin = "Tā zhuānmén lùzhì le yí duàn jiàoxué shìpín fēnxiǎng gěi dàjiā",
        wordChips = listOf("教学:jiàoxué", "录制:lùzhì", "段:duàn", "了:le", "专门:zhuānmén", "分享:fēnxiǎng", "视频:shìpín", "大家:dàjiā", "给:gěi", "一:yí", "他:Tā"),
        correctAnswer = "他,专门,录制,了,一,段,教学,视频,分享,给,大家",
        audioToSpeak = "他专门录制了一段教学视频分享给大家"
    )
)
