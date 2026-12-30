package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 241 - Stage 3: Hasil Nyata, Khasiat & Komentar
 * Kosakata: 成效 (chéngxiào), 功效 (gōngxiào), 评论 (pínglùn)
 */

val bab241Stage3Part1Exercises = listOf(
    Exercise(
        id = "u241_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "坚持运动一个月已经看到明显成效",
        targetPinyin = "Jiānchí yùndòng yígèyuè yǐjīng kàndào míngxiǎn chéngxiào",
        targetTranslation = "Rutin berolahraga sebulan sudah terlihat hasil nyatanya.",
        dialogueSpeakerText = "喝菊花茶有清热解渴的功效",
        dialogueSpeakerPinyin = "Hē júhuāchá yǒu qīngrè jiěkě de gōngxiào",
        dialogueBlankIsFirst = true,
        wordChips = listOf("运动:yùndòng", "看到:kàndào", "成效:chéngxiào", "一个月:yígèyuè", "已经:yǐjīng", "明显:míngxiǎn", "坚持:Jiānchí"),
        correctAnswer = "坚持,运动,一个月,已经,看到,明显,成效",
        audioToSpeak = "坚持运动一个月已经看到明显成效。"
    ),
    Exercise(
        id = "u241_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "喝菊花茶有清热解渴的功效",
        targetPinyin = "Hē júhuāchá yǒu qīngrè jiěkě de gōngxiào",
        targetTranslation = "Minum teh krisan memiliki khasiat menyegarkan dan melepas dahaga.",
        dialogueSpeakerText = "坚持运动一个月已经看到明显成效",
        dialogueSpeakerPinyin = "Jiānchí yùndòng yígèyuè yǐjīng kàndào míngxiǎn chéngxiào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "清热:qīngrè", "菊花茶:júhuāchá", "喝:Hē", "解渴:jiěkě", "功效:gōngxiào", "的:de"),
        correctAnswer = "喝,菊花茶,有,清热,解渴,的,功效",
        audioToSpeak = "喝菊花茶有清热解渴的功效。"
    ),
    Exercise(
        id = "u241_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "坚持运动一个月已经看到明显成效",
        targetPinyin = "Jiānchí yùndòng yígèyuè yǐjīng kàndào míngxiǎn chéngxiào",
        targetTranslation = "Rutin berolahraga sebulan sudah terlihat hasil nyatanya.",
        sentenceWithBlank = "____ 运动 一个月 已经 看到 明显 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("坚持:Jiānchí", "成效:chéngxiào", "运动:yùndòng", "看到:kàndào"),
        correctAnswer = "坚持,成效",
        audioToSpeak = "坚持运动一个月已经看到明显成效。"
    ),
    Exercise(
        id = "u241_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "喝菊花茶有清热解渴的功效",
        targetPinyin = "Hē júhuāchá yǒu qīngrè jiěkě de gōngxiào",
        targetTranslation = "Minum teh krisan memiliki khasiat menyegarkan dan melepas dahaga.",
        sentenceWithBlank = "____ 菊花茶 有 清热 解渴 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("喝:Hē", "功效:gōngxiào", "有:yǒu", "清热:qīngrè"),
        correctAnswer = "喝,功效",
        audioToSpeak = "喝菊花茶有清热解渴的功效。"
    ),
    Exercise(
        id = "u241_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "成效",
        targetPinyin = "chéngxiào",
        targetTranslation = "hasil nyata / efektivitas",
        correctAnswer = "hasil nyata / efektivitas",
        audioToSpeak = "成效",
        pictureOptions = listOf(
            PictureOption("u241_s3_p1_p1_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u241_s3_p1_p1_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u241_s3_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u241_s3_p1_p1_1", "hasil nyata / efektivitas", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u241_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "功效",
        targetPinyin = "gōngxiào",
        targetTranslation = "khasiat / manfaat",
        correctAnswer = "khasiat / manfaat",
        audioToSpeak = "功效",
        pictureOptions = listOf(
            PictureOption("u241_s3_p1_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u241_s3_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u241_s3_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u241_s3_p1_p2_1", "khasiat / manfaat", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u241_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分工",
        targetPinyin = "fēngōng",
        targetTranslation = "pembagian kerja",
        correctAnswer = "pembagian kerja",
        audioToSpeak = "分工",
        pictureOptions = listOf(
            PictureOption("u241_s3_p1_q3_pc1_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u241_s3_p1_q3_pc1_opt1", "pembagian kerja", "", R.drawable.art_work_office, true),
            PictureOption("u241_s3_p1_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u241_s3_p1_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u241_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "协调",
        targetPinyin = "xiétiáo",
        targetTranslation = "berkoordinasi",
        correctAnswer = "berkoordinasi",
        audioToSpeak = "协调",
        pictureOptions = listOf(
            PictureOption("u241_s3_p1_q3_pc2_opt3", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u241_s3_p1_q3_pc2_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u241_s3_p1_q3_pc2_opt2", "berkoordinasi", "", R.drawable.art_social_discussion, true),
            PictureOption("u241_s3_p1_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u241_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u241_s3_p1_q3_1", "成效", "chéngxiào", "hasil nyata / efektivitas"),
            MatchPairItem("u241_s3_p1_q3_2", "功效", "gōngxiào", "khasiat / manfaat"),
            MatchPairItem("u241_s3_p1_q3_3", "分工", "fēngōng", "pembagian kerja"),
            MatchPairItem("u241_s3_p1_q3_4", "协调", "xiétiáo", "berkoordinasi")
        )
    ),
    Exercise(
        id = "u241_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hasil nyata / efektivitas",
        sentenceWithBlank = "成效 (________)",
        targetHanzi = "成效",
        targetPinyin = "chéngxiào",
        correctAnswer = "chengxiao",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "x", "i", "a", "o", "u", "b", "d"),
        audioToSpeak = "成效"
    ),
    Exercise(
        id = "u241_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "khasiat / manfaat",
        sentenceWithBlank = "功效 (________)",
        targetHanzi = "功效",
        targetPinyin = "gōngxiào",
        correctAnswer = "gongxiao",
        keyboardKeys = listOf("g", "o", "n", "x", "i", "a", "e", "u", "b", "d", "h", "j"),
        audioToSpeak = "功效"
    ),
    Exercise(
        id = "u241_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "坚持 运动 一个月 已经 看到 明显 成效",
        targetPinyin = "Jiānchí yùndòng yígèyuè yǐjīng kàndào míngxiǎn chéngxiào",
        targetTranslation = "Rutin berolahraga sebulan sudah terlihat hasil nyatanya.",
        options = listOf(
            "Rutin berolahraga sebulan sudah terlihat hasil nyatanya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Rutin berolahraga sebulan sudah terlihat hasil nyatanya.",
        audioToSpeak = "坚持运动一个月已经看到明显成效。"
    ),
    Exercise(
        id = "u241_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "喝 菊花茶 有 清热 解渴 的 功效",
        targetPinyin = "Hē júhuāchá yǒu qīngrè jiěkě de gōngxiào",
        targetTranslation = "Minum teh krisan memiliki khasiat menyegarkan dan melepas dahaga.",
        options = listOf(
            "Minum teh krisan memiliki khasiat menyegarkan dan melepas dahaga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Minum teh krisan memiliki khasiat menyegarkan dan melepas dahaga.",
        audioToSpeak = "喝菊花茶有清热解渴的功效。"
    ),
    Exercise(
        id = "u241_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "坚持 运动 一个月 已经 看到 明显 成效",
        targetPinyin = "Jiānchí yùndòng yígèyuè yǐjīng kàndào míngxiǎn chéngxiào",
        targetTranslation = "Rutin berolahraga sebulan sudah terlihat hasil nyatanya.",
        sentenceWithBlank = "Rutin berolahraga sebulan sudah terlihat ________nya.",
        options = listOf("hasil nyata", "pengawas", "pembagian kerja", "berkoordinasi"),
        correctAnswer = "hasil nyata",
        audioToSpeak = "坚持运动一个月已经看到明显成效。"
    ),
    Exercise(
        id = "u241_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Rutin berolahraga sebulan sudah terlihat hasil nyatanya.",
        targetHanzi = "坚持 运动 一个月 已经 看到 明显 成效",
        targetPinyin = "Jiānchí yùndòng yígèyuè yǐjīng kàndào míngxiǎn chéngxiào",
        wordChips = listOf("运动:yùndòng", "看到:kàndào", "成效:chéngxiào", "一个月:yígèyuè", "已经:yǐjīng", "明显:míngxiǎn", "坚持:Jiānchí"),
        correctAnswer = "坚持,运动,一个月,已经,看到,明显,成效",
        illustrationRes = 0,
        audioToSpeak = "坚持运动一个月已经看到明显成效。"
    ),
    Exercise(
        id = "u241_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Minum teh krisan memiliki khasiat menyegarkan dan melepas dahaga.",
        targetHanzi = "喝 菊花茶 有 清热 解渴 的 功效",
        targetPinyin = "Hē júhuāchá yǒu qīngrè jiěkě de gōngxiào",
        wordChips = listOf("有:yǒu", "清热:qīngrè", "菊花茶:júhuāchá", "喝:Hē", "解渴:jiěkě", "功效:gōngxiào", "的:de"),
        correctAnswer = "喝,菊花茶,有,清热,解渴,的,功效",
        audioToSpeak = "喝菊花茶有清热解渴的功效。"
    )
)

val bab241Stage3Part2Exercises = listOf(
    Exercise(
        id = "u241_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "功效",
        targetPinyin = "gōngxiào",
        targetTranslation = "khasiat / manfaat",
        correctAnswer = "khasiat / manfaat",
        audioToSpeak = "功效",
        pictureOptions = listOf(
            PictureOption("u241_s3_p2_p1_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u241_s3_p2_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u241_s3_p2_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u241_s3_p2_p1_1", "khasiat / manfaat", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u241_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "评论",
        targetPinyin = "pínglùn",
        targetTranslation = "berkomentar / ulasan",
        correctAnswer = "berkomentar / ulasan",
        audioToSpeak = "评论",
        pictureOptions = listOf(
            PictureOption("u241_s3_p2_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u241_s3_p2_p2_1", "berkomentar / ulasan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u241_s3_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u241_s3_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u241_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分工",
        targetPinyin = "fēngōng",
        targetTranslation = "pembagian kerja",
        correctAnswer = "pembagian kerja",
        audioToSpeak = "分工",
        pictureOptions = listOf(
            PictureOption("u241_s3_p2_q3_pc1_opt4", "pembagian kerja", "", R.drawable.art_work_office, true),
            PictureOption("u241_s3_p2_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u241_s3_p2_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u241_s3_p2_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u241_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "协调",
        targetPinyin = "xiétiáo",
        targetTranslation = "berkoordinasi",
        correctAnswer = "berkoordinasi",
        audioToSpeak = "协调",
        pictureOptions = listOf(
            PictureOption("u241_s3_p2_q3_pc2_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u241_s3_p2_q3_pc2_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u241_s3_p2_q3_pc2_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u241_s3_p2_q3_pc2_opt1", "berkoordinasi", "", R.drawable.art_social_discussion, true)
        )
    ),
    Exercise(
        id = "u241_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u241_s3_p2_q3_1", "功效", "gōngxiào", "khasiat / manfaat"),
            MatchPairItem("u241_s3_p2_q3_2", "评论", "pínglùn", "berkomentar / ulasan"),
            MatchPairItem("u241_s3_p2_q3_3", "分工", "fēngōng", "pembagian kerja"),
            MatchPairItem("u241_s3_p2_q3_4", "协调", "xiétiáo", "berkoordinasi")
        )
    ),
    Exercise(
        id = "u241_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "khasiat / manfaat",
        sentenceWithBlank = "功效 (________)",
        targetHanzi = "功效",
        targetPinyin = "gōngxiào",
        correctAnswer = "gongxiao",
        keyboardKeys = listOf("g", "o", "n", "x", "i", "a", "e", "u", "b", "d", "h", "j"),
        audioToSpeak = "功效"
    ),
    Exercise(
        id = "u241_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkomentar / ulasan",
        sentenceWithBlank = "评论 (________)",
        targetHanzi = "评论",
        targetPinyin = "pínglùn",
        correctAnswer = "pinglun",
        keyboardKeys = listOf("p", "i", "n", "g", "l", "u", "a", "e", "o", "b", "d", "h"),
        audioToSpeak = "评论"
    ),
    Exercise(
        id = "u241_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "网购 前 我 习惯 先 看看 买家 评论",
        targetPinyin = "Wǎnggòu qián wǒ xíguàn xiān kànkan mǎijiā pínglùn",
        targetTranslation = "Sebelum belanja daring, saya terbiasa melihat ulasan pembeli dulu.",
        options = listOf(
            "Sebelum belanja daring, saya terbiasa melihat ulasan pembeli dulu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum belanja daring, saya terbiasa melihat ulasan pembeli dulu.",
        audioToSpeak = "网购前我习惯先看看买家评论。"
    ),
    Exercise(
        id = "u241_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 学习 方法 简单 而且 很有 成效",
        targetPinyin = "Zhège xuéxí fāngfǎ jiǎndān érqiě hěnyǒu chéngxiào",
        targetTranslation = "Metode belajar ini sederhana dan sangat efektif.",
        options = listOf(
            "Metode belajar ini sederhana dan sangat efektif.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Metode belajar ini sederhana dan sangat efektif.",
        audioToSpeak = "这个学习方法简单而且很有成效。"
    ),
    Exercise(
        id = "u241_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "网购 前 我 习惯 先 看看 买家 评论",
        targetPinyin = "Wǎnggòu qián wǒ xíguàn xiān kànkan mǎijiā pínglùn",
        targetTranslation = "Sebelum belanja daring, saya terbiasa melihat ulasan pembeli dulu.",
        sentenceWithBlank = "Arti dari 「功效」 adalah ________.",
        options = listOf("berkoordinasi", "pengawas", "pembagian kerja", "khasiat"),
        correctAnswer = "khasiat",
        audioToSpeak = "网购前我习惯先看看买家评论。"
    ),
    Exercise(
        id = "u241_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum belanja daring, saya terbiasa melihat ulasan pembeli dulu.",
        targetHanzi = "网购 前 我 习惯 先 看看 买家 评论",
        targetPinyin = "Wǎnggòu qián wǒ xíguàn xiān kànkan mǎijiā pínglùn",
        wordChips = listOf("前:qián", "我:wǒ", "习惯:xíguàn", "看看:kànkan", "买家:mǎijiā", "网购:Wǎnggòu", "评论:pínglùn", "先:xiān"),
        correctAnswer = "网购,前,我,习惯,先,看看,买家,评论",
        illustrationRes = 0,
        audioToSpeak = "网购前我习惯先看看买家评论。"
    ),
    Exercise(
        id = "u241_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Metode belajar ini sederhana dan sangat efektif.",
        targetHanzi = "这个 学习 方法 简单 而且 很有 成效",
        targetPinyin = "Zhège xuéxí fāngfǎ jiǎndān érqiě hěnyǒu chéngxiào",
        wordChips = listOf("而且:érqiě", "成效:chéngxiào", "这个:Zhège", "简单:jiǎndān", "学习:xuéxí", "很有:hěnyǒu", "方法:fāngfǎ"),
        correctAnswer = "这个,学习,方法,简单,而且,很有,成效",
        audioToSpeak = "这个学习方法简单而且很有成效。"
    )
)
