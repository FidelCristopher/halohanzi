package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab224Stage7Part1Exercises = listOf(
    Exercise(
        id = "u224_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "高原的生态环境非常脆弱需要细心保护",
        targetPinyin = "Gāoyuán de shēngtài huánjìng fēicháng cuìruò xūyào xìxīn bǎohù",
        targetTranslation = "Lingkungan ekologi dataran tinggi sangat rapuh perlu dijaga teliti.",
        dialogueSpeakerText = "翻看老照片总能想起难忘的青春岁月",
        dialogueSpeakerPinyin = "Fānkàn lǎo zhàopiàn zǒngnéng xiǎngqǐ nánwàng de qīngchūn suìyuè",
        dialogueBlankIsFirst = true,
        wordChips = listOf("需要:xūyào", "高原:Gāoyuán", "生态:shēngtài", "非常:fēicháng", "细心:xìxīn", "环境:huánjìng", "脆弱:cuìruò", "保护:bǎohù", "的:de"),
        correctAnswer = "高原,的,生态,环境,非常,脆弱,需要,细心,保护",
        audioToSpeak = "高原的生态环境非常脆弱需要细心保护"
    ),
    Exercise(
        id = "u224_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "翻看老照片总能想起难忘的青春岁月",
        targetPinyin = "Fānkàn lǎo zhàopiàn zǒngnéng xiǎngqǐ nánwàng de qīngchūn suìyuè",
        targetTranslation = "Melihat foto lama selalu mengingatkan masa muda yang tak terlupakan.",
        dialogueSpeakerText = "高原的生态环境非常脆弱需要细心保护",
        dialogueSpeakerPinyin = "Gāoyuán de shēngtài huánjìng fēicháng cuìruò xūyào xìxīn bǎohù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("的:de", "难忘:nánwàng", "翻看:Fānkàn", "青春:qīngchūn", "照片:zhàopiàn", "老:lǎo", "岁月:suìyuè", "总能:zǒngnéng", "想起:xiǎngqǐ"),
        correctAnswer = "翻看,老,照片,总能,想起,难忘,的,青春,岁月",
        audioToSpeak = "翻看老照片总能想起难忘的青春岁月"
    ),
    Exercise(
        id = "u224_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "高原的生态环境非常脆弱需要细心保护",
        targetPinyin = "Gāoyuán de shēngtài huánjìng fēicháng cuìruò xūyào xìxīn bǎohù",
        targetTranslation = "Lingkungan ekologi dataran tinggi sangat rapuh perlu dijaga teliti.",
        sentenceWithBlank = "____ 的 生态 环境 非常 脆弱 需要 细心 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("高原:Gāoyuán", "保护:bǎohù", "需要:xūyào", "生态:shēngtài"),
        correctAnswer = "高原,保护",
        audioToSpeak = "高原的生态环境非常脆弱需要细心保护"
    ),
    Exercise(
        id = "u224_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "翻看老照片总能想起难忘的青春岁月",
        targetPinyin = "Fānkàn lǎo zhàopiàn zǒngnéng xiǎngqǐ nánwàng de qīngchūn suìyuè",
        targetTranslation = "Melihat foto lama selalu mengingatkan masa muda yang tak terlupakan.",
        sentenceWithBlank = "____ 老 照片 总能 想起 难忘 的 青春 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("翻看:Fānkàn", "岁月:suìyuè", "的:de", "难忘:nánwàng"),
        correctAnswer = "翻看,岁月",
        audioToSpeak = "翻看老照片总能想起难忘的青春岁月"
    ),
    Exercise(
        id = "u224_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脆弱",
        targetPinyin = "cuìruò",
        targetTranslation = "rapuh / rentan",
        correctAnswer = "rapuh / rentan",
        audioToSpeak = "脆弱",
        pictureOptions = listOf(
            PictureOption("u224_s7_p1_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u224_s7_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u224_s7_p1_opt1_1", "rapuh / rentan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u224_s7_p1_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u224_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "岁月",
        targetPinyin = "suìyuè",
        targetTranslation = "tahun-tahun",
        correctAnswer = "tahun-tahun",
        audioToSpeak = "岁月",
        pictureOptions = listOf(
            PictureOption("u224_s7_p1_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u224_s7_p1_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u224_s7_p1_opt2_1", "tahun-tahun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u224_s7_p1_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u224_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u224_s7_p1_m3_1", "脆弱", "cuìruò", "rapuh / rentan"),
            MatchPairItem("u224_s7_p1_m3_2", "岁月", "suìyuè", "tahun-tahun")
        )
    ),

    Exercise(
        id = "u224_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "rapuh / rentan",
        sentenceWithBlank = "脆弱 (________)",
        targetHanzi = "脆弱",
        targetPinyin = "cuìruò",
        correctAnswer = "cuiruo",
        keyboardKeys = listOf("c", "u", "i", "r", "o", "a", "e", "n", "g", "h", "s", "t"),
        audioToSpeak = "脆弱"
    ),

    Exercise(
        id = "u224_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahun-tahun",
        sentenceWithBlank = "岁月 (________)",
        targetHanzi = "岁月",
        targetPinyin = "suìyuè",
        correctAnswer = "suiyue",
        keyboardKeys = listOf("s", "u", "i", "y", "e", "a", "o", "n", "g", "h", "t", "l"),
        audioToSpeak = "岁月"
    ),

    Exercise(
        id = "u224_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "高原 的 生态 环境 非常 脆弱 需要 细心 保护",
        targetPinyin = "Gāoyuán de shēngtài huánjìng fēicháng cuìruò xūyào xìxīn bǎohù",
        targetTranslation = "Lingkungan ekologi dataran tinggi sangat rapuh perlu dijaga teliti.",
        correctAnswer = "Lingkungan ekologi dataran tinggi sangat rapuh perlu dijaga teliti.",
        audioToSpeak = "高原的生态环境非常脆弱需要细心保护",
        options = listOf(
            "Lingkungan ekologi dataran tinggi sangat rapuh perlu dijaga teliti.",
            "Merokok merugikan kesehatan diri sendiri dan keluarga.",
            "Setelah hujan badai udara luar biasa segar dan sejuk.",
            "Film ini sudah selesai syuting, sedang tahap penyuntingan akhir."
        )
    ),

    Exercise(
        id = "u224_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "翻看 老 照片 总能 想起 难忘 的 青春 岁月",
        targetPinyin = "Fānkàn lǎo zhàopiàn zǒngnéng xiǎngqǐ nánwàng de qīngchūn suìyuè",
        targetTranslation = "Melihat foto lama selalu mengingatkan masa muda yang tak terlupakan.",
        correctAnswer = "Melihat foto lama selalu mengingatkan masa muda yang tak terlupakan.",
        illustrationRes = 0,
        audioToSpeak = "翻看老照片总能想起难忘的青春岁月",
        options = listOf(
            "Melihat foto lama selalu mengingatkan masa muda yang tak terlupakan.",
            "Tombol ini sesuai dengan fungsi pengatur volume.",
            "Lingkungan ekologi dataran tinggi sangat rapuh perlu dijaga teliti.",
            "Saat sedang sakit hati seseorang sering kali lebih rapuh."
        )
    ),

    Exercise(
        id = "u224_s7_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Lingkungan ekologi dataran tinggi sangat rapuh perlu dijaga teliti.",
        targetHanzi = "高原 的 生态 环境 非常 脆弱 需要 细心 保护",
        targetPinyin = "Gāoyuán de shēngtài huánjìng fēicháng cuìruò xūyào xìxīn bǎohù",
        wordChips = listOf("需要:xūyào", "高原:Gāoyuán", "生态:shēngtài", "非常:fēicháng", "细心:xìxīn", "环境:huánjìng", "脆弱:cuìruò", "保护:bǎohù", "的:de"),
        correctAnswer = "高原,的,生态,环境,非常,脆弱,需要,细心,保护",
        illustrationRes = 0,
        audioToSpeak = "高原的生态环境非常脆弱需要细心保护"
    ),

    Exercise(
        id = "u224_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Melihat foto lama selalu mengingatkan masa muda yang tak terlupakan.",
        targetHanzi = "翻看 老 照片 总能 想起 难忘 的 青春 岁月",
        targetPinyin = "Fānkàn lǎo zhàopiàn zǒngnéng xiǎngqǐ nánwàng de qīngchūn suìyuè",
        wordChips = listOf("的:de", "难忘:nánwàng", "翻看:Fānkàn", "青春:qīngchūn", "照片:zhàopiàn", "老:lǎo", "岁月:suìyuè", "总能:zǒngnéng", "想起:xiǎngqǐ"),
        correctAnswer = "翻看,老,照片,总能,想起,难忘,的,青春,岁月",
        audioToSpeak = "翻看老照片总能想起难忘的青春岁月"
    )
)

val bab224Stage7Part2Exercises = listOf(
    Exercise(
        id = "u224_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "岁月",
        targetPinyin = "suìyuè",
        targetTranslation = "tahun-tahun",
        correctAnswer = "tahun-tahun",
        audioToSpeak = "岁月",
        pictureOptions = listOf(
            PictureOption("u224_s7_p2_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u224_s7_p2_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u224_s7_p2_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u224_s7_p2_opt1_1", "tahun-tahun", "", R.drawable.art_cal_week_cycle, true)
        )
    ),

    Exercise(
        id = "u224_s7_p2_q2_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脆弱",
        targetPinyin = "cuìruò",
        targetTranslation = "rapuh / rentan",
        correctAnswer = "rapuh / rentan",
        audioToSpeak = "脆弱",
        pictureOptions = listOf(
            PictureOption("u224_s7_p2_q2_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u224_s7_p2_q2_pc1_opt3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u224_s7_p2_q2_pc1_opt2", "rapuh / rentan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u224_s7_p2_q2_pc1_opt4", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u224_s7_p2_q2",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u224_s7_p2_m2_1", "脆弱", "cuìruò", "rapuh / rentan"),
            MatchPairItem("u224_s7_p2_m2_2", "岁月", "suìyuè", "tahun-tahun")
        )
    ),

    Exercise(
        id = "u224_s7_p2_q3",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahun-tahun",
        sentenceWithBlank = "岁月 (________)",
        targetHanzi = "岁月",
        targetPinyin = "suìyuè",
        correctAnswer = "suiyue",
        keyboardKeys = listOf("s", "u", "i", "y", "e", "a", "o", "n", "g", "h", "t", "l"),
        audioToSpeak = "岁月"
    ),

    Exercise(
        id = "u224_s7_p2_q4",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "人 在 生病 的 时候 内心 往往 比较 脆弱",
        targetPinyin = "Rén zài shēngbìng de shíhou nèixīn wǎngwǎng bǐjiào cuìruò",
        targetTranslation = "Saat sedang sakit hati seseorang sering kali lebih rapuh.",
        correctAnswer = "Saat sedang sakit hati seseorang sering kali lebih rapuh.",
        audioToSpeak = "人在生病的时候内心往往比较脆弱",
        options = listOf(
            "Saat sedang sakit hati seseorang sering kali lebih rapuh.",
            "Setelah hujan badai udara luar biasa segar dan sejuk.",
            "Film ini sudah selesai syuting, sedang tahap penyuntingan akhir.",
            "Ke depannya kita harus lebih memperhatikan kesehatan tubuh."
        )
    ),

    Exercise(
        id = "u224_s7_p2_q5",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "愿 岁月 静好 家人 平安 健康",
        targetPinyin = "Yuàn suìyuè jìnghǎo jiārén píng’ān jiànkāng",
        targetTranslation = "Semoga waktu berjalan damai dan keluarga sehat sentosa.",
        correctAnswer = "Semoga waktu berjalan damai dan keluarga sehat sentosa.",
        illustrationRes = 0,
        audioToSpeak = "愿岁月静好家人平安健康",
        options = listOf(
            "Semoga waktu berjalan damai dan keluarga sehat sentosa.",
            "Lingkungan ekologi dataran tinggi sangat rapuh perlu dijaga teliti.",
            "Melihat foto lama selalu mengingatkan masa muda yang tak terlupakan.",
            "Saat sedang sakit hati seseorang sering kali lebih rapuh."
        )
    ),

    Exercise(
        id = "u224_s7_p2_q6",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat sedang sakit hati seseorang sering kali lebih rapuh.",
        targetHanzi = "人 在 生病 的 时候 内心 往往 比较 脆弱",
        targetPinyin = "Rén zài shēngbìng de shíhou nèixīn wǎngwǎng bǐjiào cuìruò",
        wordChips = listOf("时候:shíhou", "往往:wǎngwǎng", "在:zài", "内心:nèixīn", "脆弱:cuìruò", "人:Rén", "生病:shēngbìng", "比较:bǐjiào", "的:de"),
        correctAnswer = "人,在,生病,的,时候,内心,往往,比较,脆弱",
        illustrationRes = 0,
        audioToSpeak = "人在生病的时候内心往往比较脆弱"
    ),

    Exercise(
        id = "u224_s7_p2_q7",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semoga waktu berjalan damai dan keluarga sehat sentosa.",
        targetHanzi = "愿 岁月 静好 家人 平安 健康",
        targetPinyin = "Yuàn suìyuè jìnghǎo jiārén píng’ān jiànkāng",
        wordChips = listOf("家人:jiārén", "健康:jiànkāng", "静好:jìnghǎo", "愿:Yuàn", "平安:píng’ān", "岁月:suìyuè"),
        correctAnswer = "愿,岁月,静好,家人,平安,健康",
        audioToSpeak = "愿岁月静好家人平安健康"
    )
)
