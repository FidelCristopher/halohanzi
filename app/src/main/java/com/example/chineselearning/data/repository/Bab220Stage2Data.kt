package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab220Stage2Part1Exercises = listOf(
    Exercise(
        id = "u220_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这颗新卫星已经顺利进入预定轨道",
        targetPinyin = "Zhè kē xīn wèixīng yǐjīng shùnlì jìnrù yùdìng guǐdào",
        targetTranslation = "Satelit baru ini sudah sukses memasuki orbit yang direncanakan.",
        dialogueSpeakerText = "物业人员正在检修小区的供水管道",
        dialogueSpeakerPinyin = "Wùyè rényuán zhèngzài jiǎnxiū xiǎoqū de gōngshuǐ guǎndào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("颗:kē", "卫星:wèixīng", "这:Zhè", "进入:jìnrù", "已经:yǐjīng", "预定:yùdìng", "新:xīn", "轨道:guǐdào", "顺利:shùnlì"),
        correctAnswer = "这,颗,新,卫星,已经,顺利,进入,预定,轨道",
        audioToSpeak = "这颗新卫星已经顺利进入预定轨道"
    ),
    Exercise(
        id = "u220_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "物业人员正在检修小区的供水管道",
        targetPinyin = "Wùyè rényuán zhèngzài jiǎnxiū xiǎoqū de gōngshuǐ guǎndào",
        targetTranslation = "Petugas pengelola sedang memeriksa pipa air kompleks.",
        dialogueSpeakerText = "这颗新卫星已经顺利进入预定轨道",
        dialogueSpeakerPinyin = "Zhè kē xīn wèixīng yǐjīng shùnlì jìnrù yùdìng guǐdào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("物业:Wùyè", "小区:xiǎoqū", "的:de", "检修:jiǎnxiū", "人员:rényuán", "管道:guǎndào", "供水:gōngshuǐ", "正在:zhèngzài"),
        correctAnswer = "物业,人员,正在,检修,小区,的,供水,管道",
        audioToSpeak = "物业人员正在检修小区的供水管道"
    ),
    Exercise(
        id = "u220_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这颗新卫星已经顺利进入预定轨道",
        targetPinyin = "Zhè kē xīn wèixīng yǐjīng shùnlì jìnrù yùdìng guǐdào",
        targetTranslation = "Satelit baru ini sudah sukses memasuki orbit yang direncanakan.",
        sentenceWithBlank = "____ 颗 新 卫星 已经 顺利 进入 预定 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这:Zhè", "轨道:guǐdào", "颗:kē", "卫星:wèixīng"),
        correctAnswer = "这,轨道",
        audioToSpeak = "这颗新卫星已经顺利进入预定轨道"
    ),
    Exercise(
        id = "u220_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "物业人员正在检修小区的供水管道",
        targetPinyin = "Wùyè rényuán zhèngzài jiǎnxiū xiǎoqū de gōngshuǐ guǎndào",
        targetTranslation = "Petugas pengelola sedang memeriksa pipa air kompleks.",
        sentenceWithBlank = "____ 人员 正在 检修 小区 的 供水 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("物业:Wùyè", "管道:guǎndào", "小区:xiǎoqū", "的:de"),
        correctAnswer = "物业,管道",
        audioToSpeak = "物业人员正在检修小区的供水管道"
    ),
    Exercise(
        id = "u220_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轨道",
        targetPinyin = "guǐdào",
        targetTranslation = "orbit / rel kereta",
        correctAnswer = "orbit / rel kereta",
        audioToSpeak = "轨道",
        pictureOptions = listOf(
            PictureOption("u220_s2_p1_opt1_1", "orbit / rel kereta", "", R.drawable.art_space_rocket, true),
            PictureOption("u220_s2_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u220_s2_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u220_s2_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u220_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "管道",
        targetPinyin = "guǎndào",
        targetTranslation = "pipa / saluran",
        correctAnswer = "pipa / saluran",
        audioToSpeak = "管道",
        pictureOptions = listOf(
            PictureOption("u220_s2_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u220_s2_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u220_s2_p1_opt2_1", "pipa / saluran", "", R.drawable.art_trans_train_station, true),
            PictureOption("u220_s2_p1_opt2_3", "air", "", R.drawable.art_food_water, false)
        )
    ),

    Exercise(
        id = "u220_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人行道",
        targetPinyin = "rénxíngdào",
        targetTranslation = "trotoar / jalur pejalan kaki",
        correctAnswer = "trotoar / jalur pejalan kaki",
        audioToSpeak = "人行道",
        pictureOptions = listOf(
            PictureOption("u220_s2_p1_q3_pc1_opt1", "trotoar / jalur pejalan kaki", "", R.drawable.art_trans_train_station, true),
            PictureOption("u220_s2_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u220_s2_p1_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u220_s2_p1_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u220_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u220_s2_p1_m3_1", "轨道", "guǐdào", "orbit / rel kereta"),
            MatchPairItem("u220_s2_p1_m3_2", "管道", "guǎndào", "pipa / saluran"),
            MatchPairItem("u220_s2_p1_m3_3", "人行道", "rénxíngdào", "trotoar / jalur pejalan kaki")
        )
    ),

    Exercise(
        id = "u220_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orbit / rel kereta",
        sentenceWithBlank = "轨道 (________)",
        targetHanzi = "轨道",
        targetPinyin = "guǐdào",
        correctAnswer = "guidao",
        keyboardKeys = listOf("g", "u", "i", "d", "a", "o", "e", "n", "h", "s", "t", "l"),
        audioToSpeak = "轨道"
    ),

    Exercise(
        id = "u220_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pipa / saluran",
        sentenceWithBlank = "管道 (________)",
        targetHanzi = "管道",
        targetPinyin = "guǎndào",
        correctAnswer = "guandao",
        keyboardKeys = listOf("g", "u", "a", "n", "d", "o", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "管道"
    ),

    Exercise(
        id = "u220_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 颗 新 卫星 已经 顺利 进入 预定 轨道",
        targetPinyin = "Zhè kē xīn wèixīng yǐjīng shùnlì jìnrù yùdìng guǐdào",
        targetTranslation = "Satelit baru ini sudah sukses memasuki orbit yang direncanakan.",
        correctAnswer = "Satelit baru ini sudah sukses memasuki orbit yang direncanakan.",
        audioToSpeak = "这颗新卫星已经顺利进入预定轨道",
        options = listOf(
            "Satelit baru ini sudah sukses memasuki orbit yang direncanakan.",
            "Demi keselamatan berjalanlah di trotoar yang luas.",
            "Transportasi rel kota membuat perjalanan kerja jauh lebih mudah.",
            "Guru pandai membimbing murid menemukan jawaban sendiri."
        )
    ),

    Exercise(
        id = "u220_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "物业 人员 正在 检修 小区 的 供水 管道",
        targetPinyin = "Wùyè rényuán zhèngzài jiǎnxiū xiǎoqū de gōngshuǐ guǎndào",
        targetTranslation = "Petugas pengelola sedang memeriksa pipa air kompleks.",
        correctAnswer = "Petugas pengelola sedang memeriksa pipa air kompleks.",
        illustrationRes = 0,
        audioToSpeak = "物业人员正在检修小区的供水管道",
        options = listOf(
            "Petugas pengelola sedang memeriksa pipa air kompleks.",
            "Setelah tayang dokumenter ini memicu diskusi luas.",
            "Sekolah tahun ini mendatangkan banyak alat laboratorium canggih.",
            "Di pintu masuk ada relawan mengarahkan penonton ke kursi."
        )
    ),

    Exercise(
        id = "u220_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Satelit baru ini sudah sukses memasuki orbit yang direncanakan.",
        targetHanzi = "这 颗 新 卫星 已经 顺利 进入 预定 轨道",
        targetPinyin = "Zhè kē xīn wèixīng yǐjīng shùnlì jìnrù yùdìng guǐdào",
        wordChips = listOf("颗:kē", "卫星:wèixīng", "这:Zhè", "进入:jìnrù", "已经:yǐjīng", "预定:yùdìng", "新:xīn", "轨道:guǐdào", "顺利:shùnlì"),
        correctAnswer = "这,颗,新,卫星,已经,顺利,进入,预定,轨道",
        illustrationRes = 0,
        audioToSpeak = "这颗新卫星已经顺利进入预定轨道"
    ),

    Exercise(
        id = "u220_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Petugas pengelola sedang memeriksa pipa air kompleks.",
        targetHanzi = "物业 人员 正在 检修 小区 的 供水 管道",
        targetPinyin = "Wùyè rényuán zhèngzài jiǎnxiū xiǎoqū de gōngshuǐ guǎndào",
        wordChips = listOf("物业:Wùyè", "小区:xiǎoqū", "的:de", "检修:jiǎnxiū", "人员:rényuán", "管道:guǎndào", "供水:gōngshuǐ", "正在:zhèngzài"),
        correctAnswer = "物业,人员,正在,检修,小区,的,供水,管道",
        audioToSpeak = "物业人员正在检修小区的供水管道"
    )
)

val bab220Stage2Part2Exercises = listOf(
    Exercise(
        id = "u220_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "管道",
        targetPinyin = "guǎndào",
        targetTranslation = "pipa / saluran",
        correctAnswer = "pipa / saluran",
        audioToSpeak = "管道",
        pictureOptions = listOf(
            PictureOption("u220_s2_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u220_s2_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u220_s2_p2_opt1_1", "pipa / saluran", "", R.drawable.art_trans_train_station, true),
            PictureOption("u220_s2_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u220_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "人行道",
        targetPinyin = "rénxíngdào",
        targetTranslation = "trotoar / jalur pejalan kaki",
        correctAnswer = "trotoar / jalur pejalan kaki",
        audioToSpeak = "人行道",
        pictureOptions = listOf(
            PictureOption("u220_s2_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u220_s2_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u220_s2_p2_opt2_1", "trotoar / jalur pejalan kaki", "", R.drawable.art_trans_train_station, true),
            PictureOption("u220_s2_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u220_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "轨道",
        targetPinyin = "guǐdào",
        targetTranslation = "orbit / rel kereta",
        correctAnswer = "orbit / rel kereta",
        audioToSpeak = "轨道",
        pictureOptions = listOf(
            PictureOption("u220_s2_p2_q3_pc1_opt1", "orbit / rel kereta", "", R.drawable.art_space_rocket, true),
            PictureOption("u220_s2_p2_q3_pc1_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u220_s2_p2_q3_pc1_opt2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u220_s2_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u220_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u220_s2_p2_m3_1", "轨道", "guǐdào", "orbit / rel kereta"),
            MatchPairItem("u220_s2_p2_m3_2", "管道", "guǎndào", "pipa / saluran"),
            MatchPairItem("u220_s2_p2_m3_3", "人行道", "rénxíngdào", "trotoar / jalur pejalan kaki")
        )
    ),

    Exercise(
        id = "u220_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pipa / saluran",
        sentenceWithBlank = "管道 (________)",
        targetHanzi = "管道",
        targetPinyin = "guǎndào",
        correctAnswer = "guandao",
        keyboardKeys = listOf("g", "u", "a", "n", "d", "o", "e", "i", "h", "s", "t", "l"),
        audioToSpeak = "管道"
    ),

    Exercise(
        id = "u220_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "trotoar / jalur pejalan kaki",
        sentenceWithBlank = "人行道 (________)",
        targetHanzi = "人行道",
        targetPinyin = "rénxíngdào",
        correctAnswer = "renxingdao",
        keyboardKeys = listOf("r", "e", "n", "x", "i", "g", "d", "a", "o", "u", "h", "s"),
        audioToSpeak = "人行道"
    ),

    Exercise(
        id = "u220_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "为了 安全 走路 请 走 宽敞 的 人行道",
        targetPinyin = "Wèile ānquán zǒulù qǐng zǒu kuānchang de rénxíngdào",
        targetTranslation = "Demi keselamatan berjalanlah di trotoar yang luas.",
        correctAnswer = "Demi keselamatan berjalanlah di trotoar yang luas.",
        audioToSpeak = "为了安全走路请走宽敞的人行道",
        options = listOf(
            "Demi keselamatan berjalanlah di trotoar yang luas.",
            "Transportasi rel kota membuat perjalanan kerja jauh lebih mudah.",
            "Guru pandai membimbing murid menemukan jawaban sendiri.",
            "Setelah tayang dokumenter ini memicu diskusi luas."
        )
    ),

    Exercise(
        id = "u220_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "城市 轨道 交通 让 大家 通勤 方便 多 了",
        targetPinyin = "Chéngshì guǐdào jiāotōng ràng dàjiā tōngqín fāngbiàn duō le",
        targetTranslation = "Transportasi rel kota membuat perjalanan kerja jauh lebih mudah.",
        correctAnswer = "Transportasi rel kota membuat perjalanan kerja jauh lebih mudah.",
        illustrationRes = 0,
        audioToSpeak = "城市轨道交通让大家通勤方便多了",
        options = listOf(
            "Transportasi rel kota membuat perjalanan kerja jauh lebih mudah.",
            "Sekolah tahun ini mendatangkan banyak alat laboratorium canggih.",
            "Di pintu masuk ada relawan mengarahkan penonton ke kursi.",
            "Pembukaannya yang jenaka memancing tawa seluruh hadirin."
        )
    ),

    Exercise(
        id = "u220_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Demi keselamatan berjalanlah di trotoar yang luas.",
        targetHanzi = "为了 安全 走路 请 走 宽敞 的 人行道",
        targetPinyin = "Wèile ānquán zǒulù qǐng zǒu kuānchang de rénxíngdào",
        wordChips = listOf("为了:Wèile", "安全:ānquán", "的:de", "走路:zǒulù", "宽敞:kuānchang", "走:zǒu", "请:qǐng", "人行道:rénxíngdào"),
        correctAnswer = "为了,安全,走路,请,走,宽敞,的,人行道",
        illustrationRes = 0,
        audioToSpeak = "为了安全走路请走宽敞的人行道"
    ),

    Exercise(
        id = "u220_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Transportasi rel kota membuat perjalanan kerja jauh lebih mudah.",
        targetHanzi = "城市 轨道 交通 让 大家 通勤 方便 多 了",
        targetPinyin = "Chéngshì guǐdào jiāotōng ràng dàjiā tōngqín fāngbiàn duō le",
        wordChips = listOf("方便:fāngbiàn", "让:ràng", "多:duō", "轨道:guǐdào", "通勤:tōngqín", "大家:dàjiā", "交通:jiāotōng", "了:le", "城市:Chéngshì"),
        correctAnswer = "城市,轨道,交通,让,大家,通勤,方便,多,了",
        audioToSpeak = "城市轨道交通让大家通勤方便多了"
    )
)
