package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 246 - Stage 1: Hukum, Aturan & Standar
 * Kosakata: 法定 (fǎdìng), 法规 (fǎguī), 规范 (guīfàn)
 */

val bab246Stage1Part1Exercises = listOf(
    Exercise(
        id = "u246_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "国庆节是全国放假的法定节假日",
        targetPinyin = "Guóqìngjié shì quánguó fàngjià de fǎdìng jiéjiàrì",
        targetTranslation = "Hari Nasional adalah hari libur resmi nasional.",
        dialogueSpeakerText = "每个公民都应该遵守交通法规",
        dialogueSpeakerPinyin = "Měigè gōngmín dōu yīnggāi zūnshǒu jiāotōng fǎguī",
        dialogueBlankIsFirst = true,
        wordChips = listOf("法定:fǎdìng", "全国:quánguó", "国庆节:Guóqìngjié", "放假:fàngjià", "是:shì", "的:de", "节假日:jiéjiàrì"),
        correctAnswer = "国庆节,是,全国,放假,的,法定,节假日",
        audioToSpeak = "国庆节是全国放假的法定节假日。"
    ),
    Exercise(
        id = "u246_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每个公民都应该遵守交通法规",
        targetPinyin = "Měigè gōngmín dōu yīnggāi zūnshǒu jiāotōng fǎguī",
        targetTranslation = "Setiap warga negara harus mematuhi peraturan lalu lintas.",
        dialogueSpeakerText = "国庆节是全国放假的法定节假日",
        dialogueSpeakerPinyin = "Guóqìngjié shì quánguó fàngjià de fǎdìng jiéjiàrì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("遵守:zūnshǒu", "法规:fǎguī", "每个:Měigè", "都:dōu", "公民:gōngmín", "应该:yīnggāi", "交通:jiāotōng"),
        correctAnswer = "每个,公民,都,应该,遵守,交通,法规",
        audioToSpeak = "每个公民都应该遵守交通法规。"
    ),
    Exercise(
        id = "u246_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "国庆节是全国放假的法定节假日",
        targetPinyin = "Guóqìngjié shì quánguó fàngjià de fǎdìng jiéjiàrì",
        targetTranslation = "Hari Nasional adalah hari libur resmi nasional.",
        sentenceWithBlank = "____ 是 全国 放假 的 法定 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("国庆节:Guóqìngjié", "节假日:jiéjiàrì", "法定:fǎdìng", "全国:quánguó"),
        correctAnswer = "国庆节,节假日",
        audioToSpeak = "国庆节是全国放假的法定节假日。"
    ),
    Exercise(
        id = "u246_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每个公民都应该遵守交通法规",
        targetPinyin = "Měigè gōngmín dōu yīnggāi zūnshǒu jiāotōng fǎguī",
        targetTranslation = "Setiap warga negara harus mematuhi peraturan lalu lintas.",
        sentenceWithBlank = "____ 公民 都 应该 遵守 交通 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每个:Měigè", "法规:fǎguī", "遵守:zūnshǒu", "都:dōu"),
        correctAnswer = "每个,法规",
        audioToSpeak = "每个公民都应该遵守交通法规。"
    ),
    Exercise(
        id = "u246_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法定",
        targetPinyin = "fǎdìng",
        targetTranslation = "resmi menurut hukum",
        correctAnswer = "resmi menurut hukum",
        audioToSpeak = "法定",
        pictureOptions = listOf(
            PictureOption("u246_s1_p1_p1_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u246_s1_p1_p1_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u246_s1_p1_p1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u246_s1_p1_p1_1", "resmi menurut hukum", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u246_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法规",
        targetPinyin = "fǎguī",
        targetTranslation = "peraturan perundang-undangan",
        correctAnswer = "peraturan perundang-undangan",
        audioToSpeak = "法规",
        pictureOptions = listOf(
            PictureOption("u246_s1_p1_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u246_s1_p1_p2_1", "peraturan perundang-undangan", "", R.drawable.art_law_court, true),
            PictureOption("u246_s1_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u246_s1_p1_p2_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u246_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "规范",
        targetPinyin = "guīfàn",
        targetTranslation = "standar / menertibkan",
        correctAnswer = "standar / menertibkan",
        audioToSpeak = "规范",
        pictureOptions = listOf(
            PictureOption("u246_s1_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u246_s1_p1_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u246_s1_p1_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u246_s1_p1_q3_pc1_opt3", "standar / menertibkan", "", R.drawable.art_edu_exam_test, true)
        )
    ),
    Exercise(
        id = "u246_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "惩罚",
        targetPinyin = "chéngfá",
        targetTranslation = "menghukum",
        correctAnswer = "menghukum",
        audioToSpeak = "惩罚",
        pictureOptions = listOf(
            PictureOption("u246_s1_p1_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u246_s1_p1_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u246_s1_p1_q3_pc2_opt2", "menghukum", "", R.drawable.art_law_court, true),
            PictureOption("u246_s1_p1_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u246_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u246_s1_p1_q3_1", "法定", "fǎdìng", "resmi menurut hukum"),
            MatchPairItem("u246_s1_p1_q3_2", "法规", "fǎguī", "peraturan perundang-undangan"),
            MatchPairItem("u246_s1_p1_q3_3", "规范", "guīfàn", "standar / menertibkan"),
            MatchPairItem("u246_s1_p1_q3_4", "惩罚", "chéngfá", "menghukum")
        )
    ),
    Exercise(
        id = "u246_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "resmi menurut hukum",
        sentenceWithBlank = "法定 (________)",
        targetHanzi = "法定",
        targetPinyin = "fǎdìng",
        correctAnswer = "fading",
        keyboardKeys = listOf("f", "a", "d", "i", "n", "g", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "法定"
    ),
    Exercise(
        id = "u246_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peraturan perundang-undangan",
        sentenceWithBlank = "法规 (________)",
        targetHanzi = "法规",
        targetPinyin = "fǎguī",
        correctAnswer = "fagui",
        keyboardKeys = listOf("f", "a", "g", "u", "i", "e", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "法规"
    ),
    Exercise(
        id = "u246_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "国庆节 是 全国 放假 的 法定 节假日",
        targetPinyin = "Guóqìngjié shì quánguó fàngjià de fǎdìng jiéjiàrì",
        targetTranslation = "Hari Nasional adalah hari libur resmi nasional.",
        options = listOf(
            "Hari Nasional adalah hari libur resmi nasional.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hari Nasional adalah hari libur resmi nasional.",
        audioToSpeak = "国庆节是全国放假的法定节假日。"
    ),
    Exercise(
        id = "u246_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每个 公民 都 应该 遵守 交通 法规",
        targetPinyin = "Měigè gōngmín dōu yīnggāi zūnshǒu jiāotōng fǎguī",
        targetTranslation = "Setiap warga negara harus mematuhi peraturan lalu lintas.",
        options = listOf(
            "Setiap warga negara harus mematuhi peraturan lalu lintas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap warga negara harus mematuhi peraturan lalu lintas.",
        audioToSpeak = "每个公民都应该遵守交通法规。"
    ),
    Exercise(
        id = "u246_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "国庆节 是 全国 放假 的 法定 节假日",
        targetPinyin = "Guóqìngjié shì quánguó fàngjià de fǎdìng jiéjiàrì",
        targetTranslation = "Hari Nasional adalah hari libur resmi nasional.",
        sentenceWithBlank = "Arti dari 「法定」 adalah ________.",
        options = listOf("menghukum", "resmi menurut hukum", "standar", "peraturan perundang-undangan"),
        correctAnswer = "resmi menurut hukum",
        audioToSpeak = "国庆节是全国放假的法定节假日。"
    ),
    Exercise(
        id = "u246_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hari Nasional adalah hari libur resmi nasional.",
        targetHanzi = "国庆节 是 全国 放假 的 法定 节假日",
        targetPinyin = "Guóqìngjié shì quánguó fàngjià de fǎdìng jiéjiàrì",
        wordChips = listOf("法定:fǎdìng", "全国:quánguó", "国庆节:Guóqìngjié", "放假:fàngjià", "是:shì", "的:de", "节假日:jiéjiàrì"),
        correctAnswer = "国庆节,是,全国,放假,的,法定,节假日",
        illustrationRes = 0,
        audioToSpeak = "国庆节是全国放假的法定节假日。"
    ),
    Exercise(
        id = "u246_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setiap warga negara harus mematuhi peraturan lalu lintas.",
        targetHanzi = "每个 公民 都 应该 遵守 交通 法规",
        targetPinyin = "Měigè gōngmín dōu yīnggāi zūnshǒu jiāotōng fǎguī",
        wordChips = listOf("遵守:zūnshǒu", "法规:fǎguī", "每个:Měigè", "都:dōu", "公民:gōngmín", "应该:yīnggāi", "交通:jiāotōng"),
        correctAnswer = "每个,公民,都,应该,遵守,交通,法规",
        audioToSpeak = "每个公民都应该遵守交通法规。"
    )
)

val bab246Stage1Part2Exercises = listOf(
    Exercise(
        id = "u246_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法规",
        targetPinyin = "fǎguī",
        targetTranslation = "peraturan perundang-undangan",
        correctAnswer = "peraturan perundang-undangan",
        audioToSpeak = "法规",
        pictureOptions = listOf(
            PictureOption("u246_s1_p2_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u246_s1_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u246_s1_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u246_s1_p2_p1_1", "peraturan perundang-undangan", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u246_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "规范",
        targetPinyin = "guīfàn",
        targetTranslation = "standar / menertibkan",
        correctAnswer = "standar / menertibkan",
        audioToSpeak = "规范",
        pictureOptions = listOf(
            PictureOption("u246_s1_p2_p2_1", "standar / menertibkan", "", R.drawable.art_edu_exam_test, true),
            PictureOption("u246_s1_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u246_s1_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u246_s1_p2_p2_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u246_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法定",
        targetPinyin = "fǎdìng",
        targetTranslation = "resmi menurut hukum",
        correctAnswer = "resmi menurut hukum",
        audioToSpeak = "法定",
        pictureOptions = listOf(
            PictureOption("u246_s1_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u246_s1_p2_q3_pc1_opt2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u246_s1_p2_q3_pc1_opt3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u246_s1_p2_q3_pc1_opt4", "resmi menurut hukum", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u246_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "惩罚",
        targetPinyin = "chéngfá",
        targetTranslation = "menghukum",
        correctAnswer = "menghukum",
        audioToSpeak = "惩罚",
        pictureOptions = listOf(
            PictureOption("u246_s1_p2_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u246_s1_p2_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u246_s1_p2_q3_pc2_opt4", "menghukum", "", R.drawable.art_law_court, true),
            PictureOption("u246_s1_p2_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u246_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u246_s1_p2_q3_1", "法规", "fǎguī", "peraturan perundang-undangan"),
            MatchPairItem("u246_s1_p2_q3_2", "规范", "guīfàn", "standar / menertibkan"),
            MatchPairItem("u246_s1_p2_q3_3", "法定", "fǎdìng", "resmi menurut hukum"),
            MatchPairItem("u246_s1_p2_q3_4", "惩罚", "chéngfá", "menghukum")
        )
    ),
    Exercise(
        id = "u246_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peraturan perundang-undangan",
        sentenceWithBlank = "法规 (________)",
        targetHanzi = "法规",
        targetPinyin = "fǎguī",
        correctAnswer = "fagui",
        keyboardKeys = listOf("f", "a", "g", "u", "i", "e", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "法规"
    ),
    Exercise(
        id = "u246_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "standar / menertibkan",
        sentenceWithBlank = "规范 (________)",
        targetHanzi = "规范",
        targetPinyin = "guīfàn",
        correctAnswer = "guifan",
        keyboardKeys = listOf("g", "u", "i", "f", "a", "n", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "规范"
    ),
    Exercise(
        id = "u246_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "写 汉字 时 笔画 顺序 要 尽量 规范",
        targetPinyin = "Xiě Hànzì shí bǐhuà shùnxù yào jǐnliàng guīfàn",
        targetTranslation = "Saat menulis Hanzi, urutan goresan harus sesuai standar.",
        options = listOf(
            "Saat menulis Hanzi, urutan goresan harus sesuai standar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat menulis Hanzi, urutan goresan harus sesuai standar.",
        audioToSpeak = "写汉字时笔画顺序要尽量规范。"
    ),
    Exercise(
        id = "u246_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 法规 对 保护 个人 隐私 很有 帮助",
        targetPinyin = "Xīn fǎguī duì bǎohù gèrén yǐnsī hěnyǒu bāngzhù",
        targetTranslation = "Peraturan baru sangat membantu melindungi privasi pribadi.",
        options = listOf(
            "Peraturan baru sangat membantu melindungi privasi pribadi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Peraturan baru sangat membantu melindungi privasi pribadi.",
        audioToSpeak = "新法规对保护个人隐私很有帮助。"
    ),
    Exercise(
        id = "u246_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "写 汉字 时 笔画 顺序 要 尽量 规范",
        targetPinyin = "Xiě Hànzì shí bǐhuà shùnxù yào jǐnliàng guīfàn",
        targetTranslation = "Saat menulis Hanzi, urutan goresan harus sesuai standar.",
        sentenceWithBlank = "Arti dari 「法规」 adalah ________.",
        options = listOf("peraturan perundang-undangan", "standar", "resmi menurut hukum", "menghukum"),
        correctAnswer = "peraturan perundang-undangan",
        audioToSpeak = "写汉字时笔画顺序要尽量规范。"
    ),
    Exercise(
        id = "u246_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat menulis Hanzi, urutan goresan harus sesuai standar.",
        targetHanzi = "写 汉字 时 笔画 顺序 要 尽量 规范",
        targetPinyin = "Xiě Hànzì shí bǐhuà shùnxù yào jǐnliàng guīfàn",
        wordChips = listOf("尽量:jǐnliàng", "规范:guīfàn", "时:shí", "笔画:bǐhuà", "写:Xiě", "要:yào", "汉字:Hànzì", "顺序:shùnxù"),
        correctAnswer = "写,汉字,时,笔画,顺序,要,尽量,规范",
        illustrationRes = 0,
        audioToSpeak = "写汉字时笔画顺序要尽量规范。"
    ),
    Exercise(
        id = "u246_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Peraturan baru sangat membantu melindungi privasi pribadi.",
        targetHanzi = "新 法规 对 保护 个人 隐私 很有 帮助",
        targetPinyin = "Xīn fǎguī duì bǎohù gèrén yǐnsī hěnyǒu bāngzhù",
        wordChips = listOf("帮助:bāngzhù", "个人:gèrén", "新:Xīn", "对:duì", "法规:fǎguī", "很有:hěnyǒu", "保护:bǎohù", "隐私:yǐnsī"),
        correctAnswer = "新,法规,对,保护,个人,隐私,很有,帮助",
        audioToSpeak = "新法规对保护个人隐私很有帮助。"
    )
)
