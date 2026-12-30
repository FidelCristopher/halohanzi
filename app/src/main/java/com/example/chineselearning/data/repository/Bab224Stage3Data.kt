package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab224Stage3Part1Exercises = listOf(
    Exercise(
        id = "u224_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "专业救援队第一时间赶到了事故现场",
        targetPinyin = "Zhuānyè jiùyuán duì dìyī shíjiān gǎndào le shìgù xiànchǎng",
        targetTranslation = "Tim penyelamat profesional tiba di lokasi kejadian pada kesempatan pertama.",
        dialogueSpeakerText = "全国各地迅速展开了抢险救灾行动",
        dialogueSpeakerPinyin = "Quánguó gèdì xùnsù zhǎnkāi le qiǎngxiǎn jiùzāi xíngdòng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("赶到:gǎndào", "第一:dìyī", "专业:Zhuānyè", "现场:xiànchǎng", "事故:shìgù", "了:le", "时间:shíjiān", "队:duì", "救援:jiùyuán"),
        correctAnswer = "专业,救援,队,第一,时间,赶到,了,事故,现场",
        audioToSpeak = "专业救援队第一时间赶到了事故现场"
    ),
    Exercise(
        id = "u224_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "全国各地迅速展开了抢险救灾行动",
        targetPinyin = "Quánguó gèdì xùnsù zhǎnkāi le qiǎngxiǎn jiùzāi xíngdòng",
        targetTranslation = "Seluruh negeri segera menggelar aksi tanggap darurat bencana.",
        dialogueSpeakerText = "专业救援队第一时间赶到了事故现场",
        dialogueSpeakerPinyin = "Zhuānyè jiùyuán duì dìyī shíjiān gǎndào le shìgù xiànchǎng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("迅速:xùnsù", "抢险:qiǎngxiǎn", "行动:xíngdòng", "展开:zhǎnkāi", "各地:gèdì", "救灾:jiùzāi", "了:le", "全国:Quánguó"),
        correctAnswer = "全国,各地,迅速,展开,了,抢险,救灾,行动",
        audioToSpeak = "全国各地迅速展开了抢险救灾行动"
    ),
    Exercise(
        id = "u224_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "专业救援队第一时间赶到了事故现场",
        targetPinyin = "Zhuānyè jiùyuán duì dìyī shíjiān gǎndào le shìgù xiànchǎng",
        targetTranslation = "Tim penyelamat profesional tiba di lokasi kejadian pada kesempatan pertama.",
        sentenceWithBlank = "____ 救援 队 第一 时间 赶到 了 事故 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("专业:Zhuānyè", "现场:xiànchǎng", "赶到:gǎndào", "第一:dìyī"),
        correctAnswer = "专业,现场",
        audioToSpeak = "专业救援队第一时间赶到了事故现场"
    ),
    Exercise(
        id = "u224_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "全国各地迅速展开了抢险救灾行动",
        targetPinyin = "Quánguó gèdì xùnsù zhǎnkāi le qiǎngxiǎn jiùzāi xíngdòng",
        targetTranslation = "Seluruh negeri segera menggelar aksi tanggap darurat bencana.",
        sentenceWithBlank = "____ 各地 迅速 展开 了 抢险 救灾 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("全国:Quánguó", "行动:xíngdòng", "迅速:xùnsù", "抢险:qiǎngxiǎn"),
        correctAnswer = "全国,行动",
        audioToSpeak = "全国各地迅速展开了抢险救灾行动"
    ),
    Exercise(
        id = "u224_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "救援",
        targetPinyin = "jiùyuán",
        targetTranslation = "penyelamatan / tim SAR",
        correctAnswer = "penyelamatan / tim SAR",
        audioToSpeak = "救援",
        pictureOptions = listOf(
            PictureOption("u224_s3_p1_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u224_s3_p1_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u224_s3_p1_opt1_1", "penyelamatan / tim SAR", "", R.drawable.art_person_dokter, true),
            PictureOption("u224_s3_p1_opt1_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u224_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "救灾",
        targetPinyin = "jiùzāi",
        targetTranslation = "penanggulangan bencana",
        correctAnswer = "penanggulangan bencana",
        audioToSpeak = "救灾",
        pictureOptions = listOf(
            PictureOption("u224_s3_p1_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u224_s3_p1_opt2_1", "penanggulangan bencana", "", R.drawable.art_mod_wrong, true),
            PictureOption("u224_s3_p1_opt2_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u224_s3_p1_opt2_3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),

    Exercise(
        id = "u224_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "受灾",
        targetPinyin = "shòuzāi",
        targetTranslation = "terdampak bencana",
        correctAnswer = "terdampak bencana",
        audioToSpeak = "受灾",
        pictureOptions = listOf(
            PictureOption("u224_s3_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u224_s3_p1_q3_pc1_opt3", "terdampak bencana", "", R.drawable.art_mod_wrong, true),
            PictureOption("u224_s3_p1_q3_pc1_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u224_s3_p1_q3_pc1_opt2", "kue", "", R.drawable.art_food_cake, false)
        )
    ),
    Exercise(
        id = "u224_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u224_s3_p1_m3_1", "救援", "jiùyuán", "penyelamatan / tim SAR"),
            MatchPairItem("u224_s3_p1_m3_2", "救灾", "jiùzāi", "penanggulangan bencana"),
            MatchPairItem("u224_s3_p1_m3_3", "受灾", "shòuzāi", "terdampak bencana")
        )
    ),

    Exercise(
        id = "u224_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penyelamatan / tim SAR",
        sentenceWithBlank = "救援 (________)",
        targetHanzi = "救援",
        targetPinyin = "jiùyuán",
        correctAnswer = "jiuyuan",
        keyboardKeys = listOf("j", "i", "u", "y", "a", "n", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "救援"
    ),

    Exercise(
        id = "u224_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penanggulangan bencana",
        sentenceWithBlank = "救灾 (________)",
        targetHanzi = "救灾",
        targetPinyin = "jiùzāi",
        correctAnswer = "jiuzai",
        keyboardKeys = listOf("j", "i", "u", "z", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "救灾"
    ),

    Exercise(
        id = "u224_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "专业 救援 队 第一 时间 赶到 了 事故 现场",
        targetPinyin = "Zhuānyè jiùyuán duì dìyī shíjiān gǎndào le shìgù xiànchǎng",
        targetTranslation = "Tim penyelamat profesional tiba di lokasi kejadian pada kesempatan pertama.",
        correctAnswer = "Tim penyelamat profesional tiba di lokasi kejadian pada kesempatan pertama.",
        audioToSpeak = "专业救援队第一时间赶到了事故现场",
        options = listOf(
            "Tim penyelamat profesional tiba di lokasi kejadian pada kesempatan pertama.",
            "Saat terjadi kebakaran jangan sekali-kali naik lift untuk menyelamatkan diri.",
            "Seluruh negeri segera menggelar aksi tanggap darurat bencana.",
            "Pemerintah menampung semua warga terdampak bencana dengan baik."
        )
    ),

    Exercise(
        id = "u224_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "全国 各地 迅速 展开 了 抢险 救灾 行动",
        targetPinyin = "Quánguó gèdì xùnsù zhǎnkāi le qiǎngxiǎn jiùzāi xíngdòng",
        targetTranslation = "Seluruh negeri segera menggelar aksi tanggap darurat bencana.",
        correctAnswer = "Seluruh negeri segera menggelar aksi tanggap darurat bencana.",
        illustrationRes = 0,
        audioToSpeak = "全国各地迅速展开了抢险救灾行动",
        options = listOf(
            "Seluruh negeri segera menggelar aksi tanggap darurat bencana.",
            "Dengan bantuan semua orang pembangunan kembali kampung segera dimulai.",
            "Banyak menanam pohon efektif menahan angin dan mencegah bencana.",
            "Begadang terlalu malam membuatku mengantuk terus pagi ini."
        )
    ),

    Exercise(
        id = "u224_s3_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim penyelamat profesional tiba di lokasi kejadian pada kesempatan pertama.",
        targetHanzi = "专业 救援 队 第一 时间 赶到 了 事故 现场",
        targetPinyin = "Zhuānyè jiùyuán duì dìyī shíjiān gǎndào le shìgù xiànchǎng",
        wordChips = listOf("赶到:gǎndào", "第一:dìyī", "专业:Zhuānyè", "现场:xiànchǎng", "事故:shìgù", "了:le", "时间:shíjiān", "队:duì", "救援:jiùyuán"),
        correctAnswer = "专业,救援,队,第一,时间,赶到,了,事故,现场",
        illustrationRes = 0,
        audioToSpeak = "专业救援队第一时间赶到了事故现场"
    ),

    Exercise(
        id = "u224_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Seluruh negeri segera menggelar aksi tanggap darurat bencana.",
        targetHanzi = "全国 各地 迅速 展开 了 抢险 救灾 行动",
        targetPinyin = "Quánguó gèdì xùnsù zhǎnkāi le qiǎngxiǎn jiùzāi xíngdòng",
        wordChips = listOf("迅速:xùnsù", "抢险:qiǎngxiǎn", "行动:xíngdòng", "展开:zhǎnkāi", "各地:gèdì", "救灾:jiùzāi", "了:le", "全国:Quánguó"),
        correctAnswer = "全国,各地,迅速,展开,了,抢险,救灾,行动",
        audioToSpeak = "全国各地迅速展开了抢险救灾行动"
    )
)

val bab224Stage3Part2Exercises = listOf(
    Exercise(
        id = "u224_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "救灾",
        targetPinyin = "jiùzāi",
        targetTranslation = "penanggulangan bencana",
        correctAnswer = "penanggulangan bencana",
        audioToSpeak = "救灾",
        pictureOptions = listOf(
            PictureOption("u224_s3_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u224_s3_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u224_s3_p2_opt1_1", "penanggulangan bencana", "", R.drawable.art_mod_wrong, true),
            PictureOption("u224_s3_p2_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u224_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "受灾",
        targetPinyin = "shòuzāi",
        targetTranslation = "terdampak bencana",
        correctAnswer = "terdampak bencana",
        audioToSpeak = "受灾",
        pictureOptions = listOf(
            PictureOption("u224_s3_p2_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u224_s3_p2_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u224_s3_p2_opt2_1", "terdampak bencana", "", R.drawable.art_mod_wrong, true),
            PictureOption("u224_s3_p2_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u224_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "救援",
        targetPinyin = "jiùyuán",
        targetTranslation = "penyelamatan / tim SAR",
        correctAnswer = "penyelamatan / tim SAR",
        audioToSpeak = "救援",
        pictureOptions = listOf(
            PictureOption("u224_s3_p2_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u224_s3_p2_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u224_s3_p2_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u224_s3_p2_q3_pc1_opt2", "penyelamatan / tim SAR", "", R.drawable.art_person_dokter, true)
        )
    ),
    Exercise(
        id = "u224_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u224_s3_p2_m3_1", "救援", "jiùyuán", "penyelamatan / tim SAR"),
            MatchPairItem("u224_s3_p2_m3_2", "救灾", "jiùzāi", "penanggulangan bencana"),
            MatchPairItem("u224_s3_p2_m3_3", "受灾", "shòuzāi", "terdampak bencana")
        )
    ),

    Exercise(
        id = "u224_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "penanggulangan bencana",
        sentenceWithBlank = "救灾 (________)",
        targetHanzi = "救灾",
        targetPinyin = "jiùzāi",
        correctAnswer = "jiuzai",
        keyboardKeys = listOf("j", "i", "u", "z", "a", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "救灾"
    ),

    Exercise(
        id = "u224_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terdampak bencana",
        sentenceWithBlank = "受灾 (________)",
        targetHanzi = "受灾",
        targetPinyin = "shòuzāi",
        correctAnswer = "shouzai",
        keyboardKeys = listOf("s", "h", "o", "u", "z", "a", "i", "e", "n", "g", "t", "l"),
        audioToSpeak = "受灾"
    ),

    Exercise(
        id = "u224_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "政府 妥善 安置 了 所有 受灾 群众",
        targetPinyin = "Zhèngfǔ tuǒshàn ānzhì le suǒyǒu shòuzāi qúnzhòng",
        targetTranslation = "Pemerintah menampung semua warga terdampak bencana dengan baik.",
        correctAnswer = "Pemerintah menampung semua warga terdampak bencana dengan baik.",
        audioToSpeak = "政府妥善安置了所有受灾群众",
        options = listOf(
            "Pemerintah menampung semua warga terdampak bencana dengan baik.",
            "Tim penyelamat profesional tiba di lokasi kejadian pada kesempatan pertama.",
            "Seluruh negeri segera menggelar aksi tanggap darurat bencana.",
            "Terima kasih kepada tim penyelamat pemberani yang berjuang siang malam."
        )
    ),

    Exercise(
        id = "u224_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "谢谢 勇敢 的 救援 人员 日夜 奋战",
        targetPinyin = "Xièxie yǒnggǎn de jiùyuán rényuán rìyè fènzhàn",
        targetTranslation = "Terima kasih kepada tim penyelamat pemberani yang berjuang siang malam.",
        correctAnswer = "Terima kasih kepada tim penyelamat pemberani yang berjuang siang malam.",
        illustrationRes = 0,
        audioToSpeak = "谢谢勇敢的救援人员日夜奋战",
        options = listOf(
            "Terima kasih kepada tim penyelamat pemberani yang berjuang siang malam.",
            "Banyak menanam pohon efektif menahan angin dan mencegah bencana.",
            "Begadang terlalu malam membuatku mengantuk terus pagi ini.",
            "Merokok merugikan kesehatan diri sendiri dan keluarga."
        )
    ),

    Exercise(
        id = "u224_s3_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemerintah menampung semua warga terdampak bencana dengan baik.",
        targetHanzi = "政府 妥善 安置 了 所有 受灾 群众",
        targetPinyin = "Zhèngfǔ tuǒshàn ānzhì le suǒyǒu shòuzāi qúnzhòng",
        wordChips = listOf("受灾:shòuzāi", "妥善:tuǒshàn", "政府:Zhèngfǔ", "群众:qúnzhòng", "所有:suǒyǒu", "安置:ānzhì", "了:le"),
        correctAnswer = "政府,妥善,安置,了,所有,受灾,群众",
        illustrationRes = 0,
        audioToSpeak = "政府妥善安置了所有受灾群众"
    ),

    Exercise(
        id = "u224_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Terima kasih kepada tim penyelamat pemberani yang berjuang siang malam.",
        targetHanzi = "谢谢 勇敢 的 救援 人员 日夜 奋战",
        targetPinyin = "Xièxie yǒnggǎn de jiùyuán rényuán rìyè fènzhàn",
        wordChips = listOf("人员:rényuán", "谢谢:Xièxie", "救援:jiùyuán", "奋战:fènzhàn", "的:de", "日夜:rìyè", "勇敢:yǒnggǎn"),
        correctAnswer = "谢谢,勇敢,的,救援,人员,日夜,奋战",
        audioToSpeak = "谢谢勇敢的救援人员日夜奋战"
    )
)
