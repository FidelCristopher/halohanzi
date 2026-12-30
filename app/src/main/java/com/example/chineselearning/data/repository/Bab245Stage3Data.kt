package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 245 - Stage 3: Saluran Distribusi, Membagikan & Faktur
 * Kosakata: 渠道 (qúdào), 发放 (fāfàng), 发票 (fāpiào)
 */

val bab245Stage3Part1Exercises = listOf(
    Exercise(
        id = "u245_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请通过正规渠道购买演唱会门票",
        targetPinyin = "Qǐng tōngguò zhèngguī qúdào gòumǎi yǎnchànghuì ménpiào",
        targetTranslation = "Mohon beli tiket konser melalui saluran resmi.",
        dialogueSpeakerText = "公司每月十号准时发放工资",
        dialogueSpeakerPinyin = "Gōngsī měiyuè shíhào zhǔnshí fāfàng gōngzī",
        dialogueBlankIsFirst = true,
        wordChips = listOf("正规:zhèngguī", "门票:ménpiào", "请:Qǐng", "通过:tōngguò", "演唱会:yǎnchànghuì", "购买:gòumǎi", "渠道:qúdào"),
        correctAnswer = "请,通过,正规,渠道,购买,演唱会,门票",
        audioToSpeak = "请通过正规渠道购买演唱会门票。"
    ),
    Exercise(
        id = "u245_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "公司每月十号准时发放工资",
        targetPinyin = "Gōngsī měiyuè shíhào zhǔnshí fāfàng gōngzī",
        targetTranslation = "Perusahaan membagikan gaji tepat waktu setiap tanggal sepuluh.",
        dialogueSpeakerText = "请通过正规渠道购买演唱会门票",
        dialogueSpeakerPinyin = "Qǐng tōngguò zhèngguī qúdào gòumǎi yǎnchànghuì ménpiào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("每月:měiyuè", "公司:Gōngsī", "准时:zhǔnshí", "工资:gōngzī", "十号:shíhào", "发放:fāfàng"),
        correctAnswer = "公司,每月,十号,准时,发放,工资",
        audioToSpeak = "公司每月十号准时发放工资。"
    ),
    Exercise(
        id = "u245_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请通过正规渠道购买演唱会门票",
        targetPinyin = "Qǐng tōngguò zhèngguī qúdào gòumǎi yǎnchànghuì ménpiào",
        targetTranslation = "Mohon beli tiket konser melalui saluran resmi.",
        sentenceWithBlank = "____ 通过 正规 渠道 购买 演唱会 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "门票:ménpiào", "正规:zhèngguī", "通过:tōngguò"),
        correctAnswer = "请,门票",
        audioToSpeak = "请通过正规渠道购买演唱会门票。"
    ),
    Exercise(
        id = "u245_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "公司每月十号准时发放工资",
        targetPinyin = "Gōngsī měiyuè shíhào zhǔnshí fāfàng gōngzī",
        targetTranslation = "Perusahaan membagikan gaji tepat waktu setiap tanggal sepuluh.",
        sentenceWithBlank = "____ 每月 十号 准时 发放 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("公司:Gōngsī", "工资:gōngzī", "每月:měiyuè", "准时:zhǔnshí"),
        correctAnswer = "公司,工资",
        audioToSpeak = "公司每月十号准时发放工资。"
    ),
    Exercise(
        id = "u245_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "渠道",
        targetPinyin = "qúdào",
        targetTranslation = "saluran / kanal",
        correctAnswer = "saluran / kanal",
        audioToSpeak = "渠道",
        pictureOptions = listOf(
            PictureOption("u245_s3_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u245_s3_p1_p1_1", "saluran / kanal", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u245_s3_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u245_s3_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u245_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发放",
        targetPinyin = "fāfàng",
        targetTranslation = "membagikan / menyalurkan",
        correctAnswer = "membagikan / menyalurkan",
        audioToSpeak = "发放",
        pictureOptions = listOf(
            PictureOption("u245_s3_p1_p2_1", "membagikan / menyalurkan", "", R.drawable.art_body_hair, true),
            PictureOption("u245_s3_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u245_s3_p1_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u245_s3_p1_p2_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u245_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仓库",
        targetPinyin = "cāngkù",
        targetTranslation = "gudang",
        correctAnswer = "gudang",
        audioToSpeak = "仓库",
        pictureOptions = listOf(
            PictureOption("u245_s3_p1_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u245_s3_p1_q3_pc1_opt2", "gudang", "", R.drawable.art_work_clipboard, true),
            PictureOption("u245_s3_p1_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u245_s3_p1_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u245_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "储存",
        targetPinyin = "chǔcún",
        targetTranslation = "menyimpan persediaan",
        correctAnswer = "menyimpan persediaan",
        audioToSpeak = "储存",
        pictureOptions = listOf(
            PictureOption("u245_s3_p1_q3_pc2_opt3", "menyimpan persediaan", "", R.drawable.art_work_materials, true),
            PictureOption("u245_s3_p1_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u245_s3_p1_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u245_s3_p1_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u245_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u245_s3_p1_q3_1", "渠道", "qúdào", "saluran / kanal"),
            MatchPairItem("u245_s3_p1_q3_2", "发放", "fāfàng", "membagikan / menyalurkan"),
            MatchPairItem("u245_s3_p1_q3_3", "仓库", "cāngkù", "gudang"),
            MatchPairItem("u245_s3_p1_q3_4", "储存", "chǔcún", "menyimpan persediaan")
        )
    ),
    Exercise(
        id = "u245_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "saluran / kanal",
        sentenceWithBlank = "渠道 (________)",
        targetHanzi = "渠道",
        targetPinyin = "qúdào",
        correctAnswer = "qudao",
        keyboardKeys = listOf("q", "u", "d", "a", "o", "e", "i", "b", "g", "h", "j", "l"),
        audioToSpeak = "渠道"
    ),
    Exercise(
        id = "u245_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membagikan / menyalurkan",
        sentenceWithBlank = "发放 (________)",
        targetHanzi = "发放",
        targetPinyin = "fāfàng",
        correctAnswer = "fafang",
        keyboardKeys = listOf("f", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "发放"
    ),
    Exercise(
        id = "u245_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 通过 正规 渠道 购买 演唱会 门票",
        targetPinyin = "Qǐng tōngguò zhèngguī qúdào gòumǎi yǎnchànghuì ménpiào",
        targetTranslation = "Mohon beli tiket konser melalui saluran resmi.",
        options = listOf(
            "Mohon beli tiket konser melalui saluran resmi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mohon beli tiket konser melalui saluran resmi.",
        audioToSpeak = "请通过正规渠道购买演唱会门票。"
    ),
    Exercise(
        id = "u245_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公司 每月 十号 准时 发放 工资",
        targetPinyin = "Gōngsī měiyuè shíhào zhǔnshí fāfàng gōngzī",
        targetTranslation = "Perusahaan membagikan gaji tepat waktu setiap tanggal sepuluh.",
        options = listOf(
            "Perusahaan membagikan gaji tepat waktu setiap tanggal sepuluh.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Perusahaan membagikan gaji tepat waktu setiap tanggal sepuluh.",
        audioToSpeak = "公司每月十号准时发放工资。"
    ),
    Exercise(
        id = "u245_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 通过 正规 渠道 购买 演唱会 门票",
        targetPinyin = "Qǐng tōngguò zhèngguī qúdào gòumǎi yǎnchànghuì ménpiào",
        targetTranslation = "Mohon beli tiket konser melalui saluran resmi.",
        sentenceWithBlank = "Mohon beli tiket konser melalui ________ resmi.",
        options = listOf("menyimpan persediaan", "gudang", "saluran", "menyimpan data"),
        correctAnswer = "saluran",
        audioToSpeak = "请通过正规渠道购买演唱会门票。"
    ),
    Exercise(
        id = "u245_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mohon beli tiket konser melalui saluran resmi.",
        targetHanzi = "请 通过 正规 渠道 购买 演唱会 门票",
        targetPinyin = "Qǐng tōngguò zhèngguī qúdào gòumǎi yǎnchànghuì ménpiào",
        wordChips = listOf("正规:zhèngguī", "门票:ménpiào", "请:Qǐng", "通过:tōngguò", "演唱会:yǎnchànghuì", "购买:gòumǎi", "渠道:qúdào"),
        correctAnswer = "请,通过,正规,渠道,购买,演唱会,门票",
        illustrationRes = 0,
        audioToSpeak = "请通过正规渠道购买演唱会门票。"
    ),
    Exercise(
        id = "u245_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Perusahaan membagikan gaji tepat waktu setiap tanggal sepuluh.",
        targetHanzi = "公司 每月 十号 准时 发放 工资",
        targetPinyin = "Gōngsī měiyuè shíhào zhǔnshí fāfàng gōngzī",
        wordChips = listOf("每月:měiyuè", "公司:Gōngsī", "准时:zhǔnshí", "工资:gōngzī", "十号:shíhào", "发放:fāfàng"),
        correctAnswer = "公司,每月,十号,准时,发放,工资",
        audioToSpeak = "公司每月十号准时发放工资。"
    )
)

val bab245Stage3Part2Exercises = listOf(
    Exercise(
        id = "u245_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发放",
        targetPinyin = "fāfàng",
        targetTranslation = "membagikan / menyalurkan",
        correctAnswer = "membagikan / menyalurkan",
        audioToSpeak = "发放",
        pictureOptions = listOf(
            PictureOption("u245_s3_p2_p1_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u245_s3_p2_p1_1", "membagikan / menyalurkan", "", R.drawable.art_body_hair, true),
            PictureOption("u245_s3_p2_p1_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u245_s3_p2_p1_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u245_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "发票",
        targetPinyin = "fāpiào",
        targetTranslation = "faktur / nota resmi",
        correctAnswer = "faktur / nota resmi",
        audioToSpeak = "发票",
        pictureOptions = listOf(
            PictureOption("u245_s3_p2_p2_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u245_s3_p2_p2_1", "faktur / nota resmi", "", R.drawable.art_pay_cashier, true),
            PictureOption("u245_s3_p2_p2_2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u245_s3_p2_p2_4", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u245_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仓库",
        targetPinyin = "cāngkù",
        targetTranslation = "gudang",
        correctAnswer = "gudang",
        audioToSpeak = "仓库",
        pictureOptions = listOf(
            PictureOption("u245_s3_p2_q3_pc1_opt3", "gudang", "", R.drawable.art_work_clipboard, true),
            PictureOption("u245_s3_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u245_s3_p2_q3_pc1_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u245_s3_p2_q3_pc1_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u245_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "储存",
        targetPinyin = "chǔcún",
        targetTranslation = "menyimpan persediaan",
        correctAnswer = "menyimpan persediaan",
        audioToSpeak = "储存",
        pictureOptions = listOf(
            PictureOption("u245_s3_p2_q3_pc2_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u245_s3_p2_q3_pc2_opt2", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u245_s3_p2_q3_pc2_opt1", "menyimpan persediaan", "", R.drawable.art_work_materials, true),
            PictureOption("u245_s3_p2_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u245_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u245_s3_p2_q3_1", "发放", "fāfàng", "membagikan / menyalurkan"),
            MatchPairItem("u245_s3_p2_q3_2", "发票", "fāpiào", "faktur / nota resmi"),
            MatchPairItem("u245_s3_p2_q3_3", "仓库", "cāngkù", "gudang"),
            MatchPairItem("u245_s3_p2_q3_4", "储存", "chǔcún", "menyimpan persediaan")
        )
    ),
    Exercise(
        id = "u245_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "membagikan / menyalurkan",
        sentenceWithBlank = "发放 (________)",
        targetHanzi = "发放",
        targetPinyin = "fāfàng",
        correctAnswer = "fafang",
        keyboardKeys = listOf("f", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "发放"
    ),
    Exercise(
        id = "u245_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "faktur / nota resmi",
        sentenceWithBlank = "发票 (________)",
        targetHanzi = "发票",
        targetPinyin = "fāpiào",
        correctAnswer = "fapiao",
        keyboardKeys = listOf("f", "a", "p", "i", "o", "e", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "发票"
    ),
    Exercise(
        id = "u245_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "您好 麻烦 帮我 开 一张 电子 发票",
        targetPinyin = "Nínhǎo máfan bāngwǒ kāi yìzhāng diànzǐ fāpiào",
        targetTranslation = "Permisi, tolong bantu buatkan selembar faktur elektronik.",
        options = listOf(
            "Permisi, tolong bantu buatkan selembar faktur elektronik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Permisi, tolong bantu buatkan selembar faktur elektronik.",
        audioToSpeak = "您好麻烦帮我开一张电子发票。"
    ),
    Exercise(
        id = "u245_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "志愿者 正在 广场 发放 环保 宣传单",
        targetPinyin = "Zhìyuànzhě zhèngzài guǎngchǎng fāfàng huánbǎo xuānchuándān",
        targetTranslation = "Relawan sedang membagikan brosur lingkungan di alun-alun.",
        options = listOf(
            "Relawan sedang membagikan brosur lingkungan di alun-alun.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Relawan sedang membagikan brosur lingkungan di alun-alun.",
        audioToSpeak = "志愿者正在广场发放环保宣传单。"
    ),
    Exercise(
        id = "u245_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "您好 麻烦 帮我 开 一张 电子 发票",
        targetPinyin = "Nínhǎo máfan bāngwǒ kāi yìzhāng diànzǐ fāpiào",
        targetTranslation = "Permisi, tolong bantu buatkan selembar faktur elektronik.",
        sentenceWithBlank = "Arti dari 「发放」 adalah ________.",
        options = listOf("gudang", "menyimpan persediaan", "menyimpan data", "membagikan"),
        correctAnswer = "membagikan",
        audioToSpeak = "您好麻烦帮我开一张电子发票。"
    ),
    Exercise(
        id = "u245_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Permisi, tolong bantu buatkan selembar faktur elektronik.",
        targetHanzi = "您好 麻烦 帮我 开 一张 电子 发票",
        targetPinyin = "Nínhǎo máfan bāngwǒ kāi yìzhāng diànzǐ fāpiào",
        wordChips = listOf("一张:yìzhāng", "电子:diànzǐ", "麻烦:máfan", "帮我:bāngwǒ", "发票:fāpiào", "您好:Nínhǎo", "开:kāi"),
        correctAnswer = "您好,麻烦,帮我,开,一张,电子,发票",
        illustrationRes = 0,
        audioToSpeak = "您好麻烦帮我开一张电子发票。"
    ),
    Exercise(
        id = "u245_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Relawan sedang membagikan brosur lingkungan di alun-alun.",
        targetHanzi = "志愿者 正在 广场 发放 环保 宣传单",
        targetPinyin = "Zhìyuànzhě zhèngzài guǎngchǎng fāfàng huánbǎo xuānchuándān",
        wordChips = listOf("广场:guǎngchǎng", "志愿者:Zhìyuànzhě", "宣传单:xuānchuándān", "发放:fāfàng", "环保:huánbǎo", "正在:zhèngzài"),
        correctAnswer = "志愿者,正在,广场,发放,环保,宣传单",
        audioToSpeak = "志愿者正在广场发放环保宣传单。"
    )
)
