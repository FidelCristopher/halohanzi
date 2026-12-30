package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 251 - Stage 2: Terpilih, Seleksi & Menilai
 * Kosakata: 当选 (dāngxuǎn), 入选 (rùxuǎn), 评选 (píngxuǎn)
 */

val bab251Stage2Part1Exercises = listOf(
    Exercise(
        id = "u251_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "大家一致投票他顺利当选为班长",
        targetPinyin = "Dàjiā yízhì tóupiào tā shùnlì dāngxuǎn wéi bānzhǎng",
        targetTranslation = "Semua sepakat memilihnya sehingga dia terpilih menjadi ketua kelas.",
        dialogueSpeakerText = "他拍的风景照入选了市级摄影展",
        dialogueSpeakerPinyin = "Tā pāide fēngjǐngzhào rùxuǎn le shìjí shèyǐngzhǎn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("当选:dāngxuǎn", "顺利:shùnlì", "他:tā", "投票:tóupiào", "一致:yízhì", "班长:bānzhǎng", "为:wéi", "大家:Dàjiā"),
        correctAnswer = "大家,一致,投票,他,顺利,当选,为,班长",
        audioToSpeak = "大家一致投票他顺利当选为班长。"
    ),
    Exercise(
        id = "u251_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他拍的风景照入选了市级摄影展",
        targetPinyin = "Tā pāide fēngjǐngzhào rùxuǎn le shìjí shèyǐngzhǎn",
        targetTranslation = "Foto pemandangannya lolos seleksi pameran fotografi tingkat kota.",
        dialogueSpeakerText = "大家一致投票他顺利当选为班长",
        dialogueSpeakerPinyin = "Dàjiā yízhì tóupiào tā shùnlì dāngxuǎn wéi bānzhǎng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("摄影展:shèyǐngzhǎn", "入选:rùxuǎn", "风景照:fēngjǐngzhào", "了:le", "市级:shìjí", "他:Tā", "拍的:pāide"),
        correctAnswer = "他,拍的,风景照,入选,了,市级,摄影展",
        audioToSpeak = "他拍的风景照入选了市级摄影展。"
    ),
    Exercise(
        id = "u251_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "大家一致投票他顺利当选为班长",
        targetPinyin = "Dàjiā yízhì tóupiào tā shùnlì dāngxuǎn wéi bānzhǎng",
        targetTranslation = "Semua sepakat memilihnya sehingga dia terpilih menjadi ketua kelas.",
        sentenceWithBlank = "____ 一致 投票 他 顺利 当选 为 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("大家:Dàjiā", "班长:bānzhǎng", "当选:dāngxuǎn", "顺利:shùnlì"),
        correctAnswer = "大家,班长",
        audioToSpeak = "大家一致投票他顺利当选为班长。"
    ),
    Exercise(
        id = "u251_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他拍的风景照入选了市级摄影展",
        targetPinyin = "Tā pāide fēngjǐngzhào rùxuǎn le shìjí shèyǐngzhǎn",
        targetTranslation = "Foto pemandangannya lolos seleksi pameran fotografi tingkat kota.",
        sentenceWithBlank = "____ 拍的 风景照 入选 了 市级 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "摄影展:shèyǐngzhǎn", "入选:rùxuǎn", "风景照:fēngjǐngzhào"),
        correctAnswer = "他,摄影展",
        audioToSpeak = "他拍的风景照入选了市级摄影展。"
    ),
    Exercise(
        id = "u251_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当选",
        targetPinyin = "dāngxuǎn",
        targetTranslation = "terpilih",
        correctAnswer = "terpilih",
        audioToSpeak = "当选",
        pictureOptions = listOf(
            PictureOption("u251_s2_p1_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u251_s2_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u251_s2_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u251_s2_p1_p1_1", "terpilih", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u251_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "入选",
        targetPinyin = "rùxuǎn",
        targetTranslation = "lolos seleksi / terpilih",
        correctAnswer = "lolos seleksi / terpilih",
        audioToSpeak = "入选",
        pictureOptions = listOf(
            PictureOption("u251_s2_p1_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u251_s2_p1_p2_1", "lolos seleksi / terpilih", "", R.drawable.art_pos_in, true),
            PictureOption("u251_s2_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u251_s2_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u251_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公民",
        targetPinyin = "gōngmín",
        targetTranslation = "warga negara",
        correctAnswer = "warga negara",
        audioToSpeak = "公民",
        pictureOptions = listOf(
            PictureOption("u251_s2_p1_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u251_s2_p1_q3_pc1_opt4", "warga negara", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u251_s2_p1_q3_pc1_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u251_s2_p1_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u251_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民主",
        targetPinyin = "mínzhǔ",
        targetTranslation = "demokrasi",
        correctAnswer = "demokrasi",
        audioToSpeak = "民主",
        pictureOptions = listOf(
            PictureOption("u251_s2_p1_q3_pc2_opt2", "demokrasi", "", R.drawable.art_law_court, true),
            PictureOption("u251_s2_p1_q3_pc2_opt4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u251_s2_p1_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u251_s2_p1_q3_pc2_opt1", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u251_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u251_s2_p1_q3_1", "当选", "dāngxuǎn", "terpilih"),
            MatchPairItem("u251_s2_p1_q3_2", "入选", "rùxuǎn", "lolos seleksi / terpilih"),
            MatchPairItem("u251_s2_p1_q3_3", "公民", "gōngmín", "warga negara"),
            MatchPairItem("u251_s2_p1_q3_4", "民主", "mínzhǔ", "demokrasi")
        )
    ),
    Exercise(
        id = "u251_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terpilih",
        sentenceWithBlank = "当选 (________)",
        targetHanzi = "当选",
        targetPinyin = "dāngxuǎn",
        correctAnswer = "dangxuan",
        keyboardKeys = listOf("d", "a", "n", "g", "x", "u", "e", "i", "o", "b", "h", "j"),
        audioToSpeak = "当选"
    ),
    Exercise(
        id = "u251_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lolos seleksi / terpilih",
        sentenceWithBlank = "入选 (________)",
        targetHanzi = "入选",
        targetPinyin = "rùxuǎn",
        correctAnswer = "ruxuan",
        keyboardKeys = listOf("r", "u", "x", "a", "n", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "入选"
    ),
    Exercise(
        id = "u251_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 一致 投票 他 顺利 当选 为 班长",
        targetPinyin = "Dàjiā yízhì tóupiào tā shùnlì dāngxuǎn wéi bānzhǎng",
        targetTranslation = "Semua sepakat memilihnya sehingga dia terpilih menjadi ketua kelas.",
        options = listOf(
            "Semua sepakat memilihnya sehingga dia terpilih menjadi ketua kelas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semua sepakat memilihnya sehingga dia terpilih menjadi ketua kelas.",
        audioToSpeak = "大家一致投票他顺利当选为班长。"
    ),
    Exercise(
        id = "u251_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 拍的 风景照 入选 了 市级 摄影展",
        targetPinyin = "Tā pāide fēngjǐngzhào rùxuǎn le shìjí shèyǐngzhǎn",
        targetTranslation = "Foto pemandangannya lolos seleksi pameran fotografi tingkat kota.",
        options = listOf(
            "Foto pemandangannya lolos seleksi pameran fotografi tingkat kota.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Foto pemandangannya lolos seleksi pameran fotografi tingkat kota.",
        audioToSpeak = "他拍的风景照入选了市级摄影展。"
    ),
    Exercise(
        id = "u251_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "大家 一致 投票 他 顺利 当选 为 班长",
        targetPinyin = "Dàjiā yízhì tóupiào tā shùnlì dāngxuǎn wéi bānzhǎng",
        targetTranslation = "Semua sepakat memilihnya sehingga dia terpilih menjadi ketua kelas.",
        sentenceWithBlank = "Semua sepakat memilihnya sehingga dia ________ menjadi ketua kelas.",
        options = listOf("terpilih", "setara", "demokrasi", "warga negara"),
        correctAnswer = "terpilih",
        audioToSpeak = "大家一致投票他顺利当选为班长。"
    ),
    Exercise(
        id = "u251_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semua sepakat memilihnya sehingga dia terpilih menjadi ketua kelas.",
        targetHanzi = "大家 一致 投票 他 顺利 当选 为 班长",
        targetPinyin = "Dàjiā yízhì tóupiào tā shùnlì dāngxuǎn wéi bānzhǎng",
        wordChips = listOf("当选:dāngxuǎn", "顺利:shùnlì", "他:tā", "投票:tóupiào", "一致:yízhì", "班长:bānzhǎng", "为:wéi", "大家:Dàjiā"),
        correctAnswer = "大家,一致,投票,他,顺利,当选,为,班长",
        illustrationRes = 0,
        audioToSpeak = "大家一致投票他顺利当选为班长。"
    ),
    Exercise(
        id = "u251_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Foto pemandangannya lolos seleksi pameran fotografi tingkat kota.",
        targetHanzi = "他 拍的 风景照 入选 了 市级 摄影展",
        targetPinyin = "Tā pāide fēngjǐngzhào rùxuǎn le shìjí shèyǐngzhǎn",
        wordChips = listOf("摄影展:shèyǐngzhǎn", "入选:rùxuǎn", "风景照:fēngjǐngzhào", "了:le", "市级:shìjí", "他:Tā", "拍的:pāide"),
        correctAnswer = "他,拍的,风景照,入选,了,市级,摄影展",
        audioToSpeak = "他拍的风景照入选了市级摄影展。"
    )
)

val bab251Stage2Part2Exercises = listOf(
    Exercise(
        id = "u251_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "入选",
        targetPinyin = "rùxuǎn",
        targetTranslation = "lolos seleksi / terpilih",
        correctAnswer = "lolos seleksi / terpilih",
        audioToSpeak = "入选",
        pictureOptions = listOf(
            PictureOption("u251_s2_p2_p1_1", "lolos seleksi / terpilih", "", R.drawable.art_pos_in, true),
            PictureOption("u251_s2_p2_p1_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u251_s2_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u251_s2_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u251_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "评选",
        targetPinyin = "píngxuǎn",
        targetTranslation = "memilih / menilai",
        correctAnswer = "memilih / menilai",
        audioToSpeak = "评选",
        pictureOptions = listOf(
            PictureOption("u251_s2_p2_p2_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u251_s2_p2_p2_1", "memilih / menilai", "", R.drawable.art_food_noodles, true),
            PictureOption("u251_s2_p2_p2_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u251_s2_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u251_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "公民",
        targetPinyin = "gōngmín",
        targetTranslation = "warga negara",
        correctAnswer = "warga negara",
        audioToSpeak = "公民",
        pictureOptions = listOf(
            PictureOption("u251_s2_p2_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u251_s2_p2_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u251_s2_p2_q3_pc1_opt4", "warga negara", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u251_s2_p2_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u251_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "民主",
        targetPinyin = "mínzhǔ",
        targetTranslation = "demokrasi",
        correctAnswer = "demokrasi",
        audioToSpeak = "民主",
        pictureOptions = listOf(
            PictureOption("u251_s2_p2_q3_pc2_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u251_s2_p2_q3_pc2_opt3", "demokrasi", "", R.drawable.art_law_court, true),
            PictureOption("u251_s2_p2_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u251_s2_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u251_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u251_s2_p2_q3_1", "入选", "rùxuǎn", "lolos seleksi / terpilih"),
            MatchPairItem("u251_s2_p2_q3_2", "评选", "píngxuǎn", "memilih / menilai"),
            MatchPairItem("u251_s2_p2_q3_3", "公民", "gōngmín", "warga negara"),
            MatchPairItem("u251_s2_p2_q3_4", "民主", "mínzhǔ", "demokrasi")
        )
    ),
    Exercise(
        id = "u251_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lolos seleksi / terpilih",
        sentenceWithBlank = "入选 (________)",
        targetHanzi = "入选",
        targetPinyin = "rùxuǎn",
        correctAnswer = "ruxuan",
        keyboardKeys = listOf("r", "u", "x", "a", "n", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "入选"
    ),
    Exercise(
        id = "u251_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memilih / menilai",
        sentenceWithBlank = "评选 (________)",
        targetHanzi = "评选",
        targetPinyin = "píngxuǎn",
        correctAnswer = "pingxuan",
        keyboardKeys = listOf("p", "i", "n", "g", "x", "u", "a", "e", "o", "b", "d", "h"),
        audioToSpeak = "评选"
    ),
    Exercise(
        id = "u251_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "年底 公司 评选 出了 十位 优秀 员工",
        targetPinyin = "Niándǐ gōngsī píngxuǎn chūle shíwèi yōuxiù yuángōng",
        targetTranslation = "Akhir tahun perusahaan memilih sepuluh karyawan terbaik.",
        options = listOf(
            "Akhir tahun perusahaan memilih sepuluh karyawan terbaik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir tahun perusahaan memilih sepuluh karyawan terbaik.",
        audioToSpeak = "年底公司评选出了十位优秀员工。"
    ),
    Exercise(
        id = "u251_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "恭喜 你 的 文章 入选 本期 校刊",
        targetPinyin = "Gōngxǐ nǐ de wénzhāng rùxuǎn běnqī xiàokān",
        targetTranslation = "Selamat, artikelmu terpilih masuk majalah sekolah edisi ini.",
        options = listOf(
            "Selamat, artikelmu terpilih masuk majalah sekolah edisi ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selamat, artikelmu terpilih masuk majalah sekolah edisi ini.",
        audioToSpeak = "恭喜你的文章入选本期校刊。"
    ),
    Exercise(
        id = "u251_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "年底 公司 评选 出了 十位 优秀 员工",
        targetPinyin = "Niándǐ gōngsī píngxuǎn chūle shíwèi yōuxiù yuángōng",
        targetTranslation = "Akhir tahun perusahaan memilih sepuluh karyawan terbaik.",
        sentenceWithBlank = "Arti dari 「入选」 adalah ________.",
        options = listOf("setara", "demokrasi", "lolos seleksi", "warga negara"),
        correctAnswer = "lolos seleksi",
        audioToSpeak = "年底公司评选出了十位优秀员工。"
    ),
    Exercise(
        id = "u251_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir tahun perusahaan memilih sepuluh karyawan terbaik.",
        targetHanzi = "年底 公司 评选 出了 十位 优秀 员工",
        targetPinyin = "Niándǐ gōngsī píngxuǎn chūle shíwèi yōuxiù yuángōng",
        wordChips = listOf("公司:gōngsī", "年底:Niándǐ", "十位:shíwèi", "出了:chūle", "员工:yuángōng", "评选:píngxuǎn", "优秀:yōuxiù"),
        correctAnswer = "年底,公司,评选,出了,十位,优秀,员工",
        illustrationRes = 0,
        audioToSpeak = "年底公司评选出了十位优秀员工。"
    ),
    Exercise(
        id = "u251_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Selamat, artikelmu terpilih masuk majalah sekolah edisi ini.",
        targetHanzi = "恭喜 你 的 文章 入选 本期 校刊",
        targetPinyin = "Gōngxǐ nǐ de wénzhāng rùxuǎn běnqī xiàokān",
        wordChips = listOf("你:nǐ", "入选:rùxuǎn", "文章:wénzhāng", "恭喜:Gōngxǐ", "本期:běnqī", "的:de", "校刊:xiàokān"),
        correctAnswer = "恭喜,你,的,文章,入选,本期,校刊",
        audioToSpeak = "恭喜你的文章入选本期校刊。"
    )
)
