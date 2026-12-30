package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 262 - Stage 4: Menyapu, Mencuci & Alat Tulis
 * Kosakata: 清扫 (qīngsǎo), 清洗 (qīngxǐ), 文具 (wénjù)
 */

val bab262Stage4Part1Exercises = listOf(
    Exercise(
        id = "u262_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "每天清晨环卫工人都认真清扫街道",
        targetPinyin = "Měitiān qīngchén huánwèi gōngrén dōu rènzhēn qīngsǎo jiēdào",
        targetTranslation = "Setiap subuh petugas kebersihan menyapu jalanan dengan teliti.",
        dialogueSpeakerText = "夏天使用空调前记得先清洗滤网",
        dialogueSpeakerPinyin = "Xiàtiān shǐyòng kōngtiáo qián jìde xiān qīngxǐ lǜwǎng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("清扫:qīngsǎo", "每天:Měitiān", "工人:gōngrén", "清晨:qīngchén", "环卫:huánwèi", "认真:rènzhēn", "街道:jiēdào", "都:dōu"),
        correctAnswer = "每天,清晨,环卫,工人,都,认真,清扫,街道",
        audioToSpeak = "每天清晨环卫工人都认真清扫街道。"
    ),
    Exercise(
        id = "u262_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "夏天使用空调前记得先清洗滤网",
        targetPinyin = "Xiàtiān shǐyòng kōngtiáo qián jìde xiān qīngxǐ lǜwǎng",
        targetTranslation = "Sebelum memakai AC di musim panas, ingat cuci filternya dulu.",
        dialogueSpeakerText = "每天清晨环卫工人都认真清扫街道",
        dialogueSpeakerPinyin = "Měitiān qīngchén huánwèi gōngrén dōu rènzhēn qīngsǎo jiēdào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("先:xiān", "空调:kōngtiáo", "记得:jìde", "清洗:qīngxǐ", "使用:shǐyòng", "滤网:lǜwǎng", "前:qián", "夏天:Xiàtiān"),
        correctAnswer = "夏天,使用,空调,前,记得,先,清洗,滤网",
        audioToSpeak = "夏天使用空调前记得先清洗滤网。"
    ),
    Exercise(
        id = "u262_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "每天清晨环卫工人都认真清扫街道",
        targetPinyin = "Měitiān qīngchén huánwèi gōngrén dōu rènzhēn qīngsǎo jiēdào",
        targetTranslation = "Setiap subuh petugas kebersihan menyapu jalanan dengan teliti.",
        sentenceWithBlank = "____ 清晨 环卫 工人 都 认真 清扫 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("每天:Měitiān", "街道:jiēdào", "清扫:qīngsǎo", "工人:gōngrén"),
        correctAnswer = "每天,街道",
        audioToSpeak = "每天清晨环卫工人都认真清扫街道。"
    ),
    Exercise(
        id = "u262_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "夏天使用空调前记得先清洗滤网",
        targetPinyin = "Xiàtiān shǐyòng kōngtiáo qián jìde xiān qīngxǐ lǜwǎng",
        targetTranslation = "Sebelum memakai AC di musim panas, ingat cuci filternya dulu.",
        sentenceWithBlank = "____ 使用 空调 前 记得 先 清洗 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("夏天:Xiàtiān", "滤网:lǜwǎng", "先:xiān", "空调:kōngtiáo"),
        correctAnswer = "夏天,滤网",
        audioToSpeak = "夏天使用空调前记得先清洗滤网。"
    ),
    Exercise(
        id = "u262_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "清扫",
        targetPinyin = "qīngsǎo",
        targetTranslation = "menyapu / membersihkan",
        correctAnswer = "menyapu / membersihkan",
        audioToSpeak = "清扫",
        pictureOptions = listOf(
            PictureOption("u262_s4_p1_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u262_s4_p1_p1_1", "menyapu / membersihkan", "", R.drawable.art_clean_bath, true),
            PictureOption("u262_s4_p1_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u262_s4_p1_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u262_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "清洗",
        targetPinyin = "qīngxǐ",
        targetTranslation = "mencuci bersih",
        correctAnswer = "mencuci bersih",
        audioToSpeak = "清洗",
        pictureOptions = listOf(
            PictureOption("u262_s4_p1_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u262_s4_p1_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u262_s4_p1_p2_2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u262_s4_p1_p2_1", "mencuci bersih", "", R.drawable.art_clean_bath, true)
        )
    ),
    Exercise(
        id = "u262_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母语",
        targetPinyin = "mǔyǔ",
        targetTranslation = "bahasa ibu",
        correctAnswer = "bahasa ibu",
        audioToSpeak = "母语",
        pictureOptions = listOf(
            PictureOption("u262_s4_p1_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u262_s4_p1_q3_pc1_opt3", "bahasa ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u262_s4_p1_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u262_s4_p1_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u262_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书面",
        targetPinyin = "shūmiàn",
        targetTranslation = "tertulis / ragam tulisan",
        correctAnswer = "tertulis / ragam tulisan",
        audioToSpeak = "书面",
        pictureOptions = listOf(
            PictureOption("u262_s4_p1_q3_pc2_opt2", "tertulis / ragam tulisan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u262_s4_p1_q3_pc2_opt1", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u262_s4_p1_q3_pc2_opt3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u262_s4_p1_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u262_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u262_s4_p1_q3_1", "清扫", "qīngsǎo", "menyapu / membersihkan"),
            MatchPairItem("u262_s4_p1_q3_2", "清洗", "qīngxǐ", "mencuci bersih"),
            MatchPairItem("u262_s4_p1_q3_3", "母语", "mǔyǔ", "bahasa ibu"),
            MatchPairItem("u262_s4_p1_q3_4", "书面", "shūmiàn", "tertulis / ragam tulisan")
        )
    ),
    Exercise(
        id = "u262_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyapu / membersihkan",
        sentenceWithBlank = "清扫 (________)",
        targetHanzi = "清扫",
        targetPinyin = "qīngsǎo",
        correctAnswer = "qingsao",
        keyboardKeys = listOf("q", "i", "n", "g", "s", "a", "o", "e", "u", "b", "d", "h"),
        audioToSpeak = "清扫"
    ),
    Exercise(
        id = "u262_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencuci bersih",
        sentenceWithBlank = "清洗 (________)",
        targetHanzi = "清洗",
        targetPinyin = "qīngxǐ",
        correctAnswer = "qingxi",
        keyboardKeys = listOf("q", "i", "n", "g", "x", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "清洗"
    ),
    Exercise(
        id = "u262_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "每天 清晨 环卫 工人 都 认真 清扫 街道",
        targetPinyin = "Měitiān qīngchén huánwèi gōngrén dōu rènzhēn qīngsǎo jiēdào",
        targetTranslation = "Setiap subuh petugas kebersihan menyapu jalanan dengan teliti.",
        options = listOf(
            "Setiap subuh petugas kebersihan menyapu jalanan dengan teliti.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setiap subuh petugas kebersihan menyapu jalanan dengan teliti.",
        audioToSpeak = "每天清晨环卫工人都认真清扫街道。"
    ),
    Exercise(
        id = "u262_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 使用 空调 前 记得 先 清洗 滤网",
        targetPinyin = "Xiàtiān shǐyòng kōngtiáo qián jìde xiān qīngxǐ lǜwǎng",
        targetTranslation = "Sebelum memakai AC di musim panas, ingat cuci filternya dulu.",
        options = listOf(
            "Sebelum memakai AC di musim panas, ingat cuci filternya dulu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum memakai AC di musim panas, ingat cuci filternya dulu.",
        audioToSpeak = "夏天使用空调前记得先清洗滤网。"
    ),
    Exercise(
        id = "u262_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "每天 清晨 环卫 工人 都 认真 清扫 街道",
        targetPinyin = "Měitiān qīngchén huánwèi gōngrén dōu rènzhēn qīngsǎo jiēdào",
        targetTranslation = "Setiap subuh petugas kebersihan menyapu jalanan dengan teliti.",
        sentenceWithBlank = "Setiap subuh petugas kebersihan ________ jalanan dengan teliti.",
        options = listOf("menyapu", "tertulis", "profil singkat", "bahasa ibu"),
        correctAnswer = "menyapu",
        audioToSpeak = "每天清晨环卫工人都认真清扫街道。"
    ),
    Exercise(
        id = "u262_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setiap subuh petugas kebersihan menyapu jalanan dengan teliti.",
        targetHanzi = "每天 清晨 环卫 工人 都 认真 清扫 街道",
        targetPinyin = "Měitiān qīngchén huánwèi gōngrén dōu rènzhēn qīngsǎo jiēdào",
        wordChips = listOf("清扫:qīngsǎo", "每天:Měitiān", "工人:gōngrén", "清晨:qīngchén", "环卫:huánwèi", "认真:rènzhēn", "街道:jiēdào", "都:dōu"),
        correctAnswer = "每天,清晨,环卫,工人,都,认真,清扫,街道",
        illustrationRes = 0,
        audioToSpeak = "每天清晨环卫工人都认真清扫街道。"
    ),
    Exercise(
        id = "u262_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebelum memakai AC di musim panas, ingat cuci filternya dulu.",
        targetHanzi = "夏天 使用 空调 前 记得 先 清洗 滤网",
        targetPinyin = "Xiàtiān shǐyòng kōngtiáo qián jìde xiān qīngxǐ lǜwǎng",
        wordChips = listOf("先:xiān", "空调:kōngtiáo", "记得:jìde", "清洗:qīngxǐ", "使用:shǐyòng", "滤网:lǜwǎng", "前:qián", "夏天:Xiàtiān"),
        correctAnswer = "夏天,使用,空调,前,记得,先,清洗,滤网",
        audioToSpeak = "夏天使用空调前记得先清洗滤网。"
    )
)

val bab262Stage4Part2Exercises = listOf(
    Exercise(
        id = "u262_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "清洗",
        targetPinyin = "qīngxǐ",
        targetTranslation = "mencuci bersih",
        correctAnswer = "mencuci bersih",
        audioToSpeak = "清洗",
        pictureOptions = listOf(
            PictureOption("u262_s4_p2_p1_1", "mencuci bersih", "", R.drawable.art_clean_bath, true),
            PictureOption("u262_s4_p2_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u262_s4_p2_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u262_s4_p2_p1_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u262_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文具",
        targetPinyin = "wénjù",
        targetTranslation = "alat tulis",
        correctAnswer = "alat tulis",
        audioToSpeak = "文具",
        pictureOptions = listOf(
            PictureOption("u262_s4_p2_p2_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u262_s4_p2_p2_4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u262_s4_p2_p2_3", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u262_s4_p2_p2_1", "alat tulis", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),
    Exercise(
        id = "u262_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母语",
        targetPinyin = "mǔyǔ",
        targetTranslation = "bahasa ibu",
        correctAnswer = "bahasa ibu",
        audioToSpeak = "母语",
        pictureOptions = listOf(
            PictureOption("u262_s4_p2_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u262_s4_p2_q3_pc1_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u262_s4_p2_q3_pc1_opt4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u262_s4_p2_q3_pc1_opt1", "bahasa ibu", "", R.drawable.art_fam_grandmother, true)
        )
    ),
    Exercise(
        id = "u262_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书面",
        targetPinyin = "shūmiàn",
        targetTranslation = "tertulis / ragam tulisan",
        correctAnswer = "tertulis / ragam tulisan",
        audioToSpeak = "书面",
        pictureOptions = listOf(
            PictureOption("u262_s4_p2_q3_pc2_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u262_s4_p2_q3_pc2_opt1", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u262_s4_p2_q3_pc2_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u262_s4_p2_q3_pc2_opt2", "tertulis / ragam tulisan", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),
    Exercise(
        id = "u262_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u262_s4_p2_q3_1", "清洗", "qīngxǐ", "mencuci bersih"),
            MatchPairItem("u262_s4_p2_q3_2", "文具", "wénjù", "alat tulis"),
            MatchPairItem("u262_s4_p2_q3_3", "母语", "mǔyǔ", "bahasa ibu"),
            MatchPairItem("u262_s4_p2_q3_4", "书面", "shūmiàn", "tertulis / ragam tulisan")
        )
    ),
    Exercise(
        id = "u262_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mencuci bersih",
        sentenceWithBlank = "清洗 (________)",
        targetHanzi = "清洗",
        targetPinyin = "qīngxǐ",
        correctAnswer = "qingxi",
        keyboardKeys = listOf("q", "i", "n", "g", "x", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "清洗"
    ),
    Exercise(
        id = "u262_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "alat tulis",
        sentenceWithBlank = "文具 (________)",
        targetHanzi = "文具",
        targetPinyin = "wénjù",
        correctAnswer = "wenju",
        keyboardKeys = listOf("w", "e", "n", "j", "u", "a", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "文具"
    ),
    Exercise(
        id = "u262_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "开学 前 妈妈 带我 去 书店 买新 文具",
        targetPinyin = "Kāixué qián māma dàiwǒ qù shūdiàn mǎixīn wénjù",
        targetTranslation = "Sebelum masuk sekolah, Ibu mengajak saya membeli alat tulis baru.",
        options = listOf(
            "Sebelum masuk sekolah, Ibu mengajak saya membeli alat tulis baru.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum masuk sekolah, Ibu mengajak saya membeli alat tulis baru.",
        audioToSpeak = "开学前妈妈带我去书店买新文具。"
    ),
    Exercise(
        id = "u262_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "水果 吃 之前 要用 流动 清水 彻底 清洗",
        targetPinyin = "Shuǐguǒ chī zhīqián yàoyòng liúdòng qīngshuǐ chèdǐ qīngxǐ",
        targetTranslation = "Sebelum dimakan, buah harus dicuci bersih dengan air mengalir.",
        options = listOf(
            "Sebelum dimakan, buah harus dicuci bersih dengan air mengalir.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum dimakan, buah harus dicuci bersih dengan air mengalir.",
        audioToSpeak = "水果吃之前要用流动清水彻底清洗。"
    ),
    Exercise(
        id = "u262_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "开学 前 妈妈 带我 去 书店 买新 文具",
        targetPinyin = "Kāixué qián māma dàiwǒ qù shūdiàn mǎixīn wénjù",
        targetTranslation = "Sebelum masuk sekolah, Ibu mengajak saya membeli alat tulis baru.",
        sentenceWithBlank = "Arti dari 「清洗」 adalah ________.",
        options = listOf("bahasa ibu", "tertulis", "profil singkat", "mencuci bersih"),
        correctAnswer = "mencuci bersih",
        audioToSpeak = "开学前妈妈带我去书店买新文具。"
    ),
    Exercise(
        id = "u262_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum masuk sekolah, Ibu mengajak saya membeli alat tulis baru.",
        targetHanzi = "开学 前 妈妈 带我 去 书店 买新 文具",
        targetPinyin = "Kāixué qián māma dàiwǒ qù shūdiàn mǎixīn wénjù",
        wordChips = listOf("文具:wénjù", "前:qián", "书店:shūdiàn", "带我:dàiwǒ", "去:qù", "买新:mǎixīn", "开学:Kāixué", "妈妈:māma"),
        correctAnswer = "开学,前,妈妈,带我,去,书店,买新,文具",
        illustrationRes = 0,
        audioToSpeak = "开学前妈妈带我去书店买新文具。"
    ),
    Exercise(
        id = "u262_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebelum dimakan, buah harus dicuci bersih dengan air mengalir.",
        targetHanzi = "水果 吃 之前 要用 流动 清水 彻底 清洗",
        targetPinyin = "Shuǐguǒ chī zhīqián yàoyòng liúdòng qīngshuǐ chèdǐ qīngxǐ",
        wordChips = listOf("清洗:qīngxǐ", "要用:yàoyòng", "清水:qīngshuǐ", "水果:Shuǐguǒ", "吃:chī", "之前:zhīqián", "流动:liúdòng", "彻底:chèdǐ"),
        correctAnswer = "水果,吃,之前,要用,流动,清水,彻底,清洗",
        audioToSpeak = "水果吃之前要用流动清水彻底清洗。"
    )
)
