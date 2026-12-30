package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 239 - Stage 3: Terkenal, Unggul & Industri
 * Kosakata: 出名 (chūmíng), 杰出 (jiéchū), 业 (yè)
 */

val bab239Stage3Part1Exercises = listOf(
    Exercise(
        id = "u239_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家老字号面馆在当地很出名",
        targetPinyin = "Zhèjiā lǎozìhào miànguǎn zài dāngdì hěn chūmíng",
        targetTranslation = "Kedai mi legendaris ini sangat terkenal di daerah setempat.",
        dialogueSpeakerText = "她是一位非常杰出的建筑设计师",
        dialogueSpeakerPinyin = "Tā shì yíwèi fēicháng jiéchū de jiànzhù shèjìshī",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这家:Zhèjiā", "出名:chūmíng", "面馆:miànguǎn", "很:hěn", "在:zài", "老字号:lǎozìhào", "当地:dāngdì"),
        correctAnswer = "这家,老字号,面馆,在,当地,很,出名",
        audioToSpeak = "这家老字号面馆在当地很出名。"
    ),
    Exercise(
        id = "u239_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她是一位非常杰出的建筑设计师",
        targetPinyin = "Tā shì yíwèi fēicháng jiéchū de jiànzhù shèjìshī",
        targetTranslation = "Dia adalah seorang arsitek yang sangat unggul.",
        dialogueSpeakerText = "这家老字号面馆在当地很出名",
        dialogueSpeakerPinyin = "Zhèjiā lǎozìhào miànguǎn zài dāngdì hěn chūmíng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("杰出:jiéchū", "她:Tā", "的:de", "设计师:shèjìshī", "非常:fēicháng", "一位:yíwèi", "是:shì", "建筑:jiànzhù"),
        correctAnswer = "她,是,一位,非常,杰出,的,建筑,设计师",
        audioToSpeak = "她是一位非常杰出的建筑设计师。"
    ),
    Exercise(
        id = "u239_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家老字号面馆在当地很出名",
        targetPinyin = "Zhèjiā lǎozìhào miànguǎn zài dāngdì hěn chūmíng",
        targetTranslation = "Kedai mi legendaris ini sangat terkenal di daerah setempat.",
        sentenceWithBlank = "____ 老字号 面馆 在 当地 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这家:Zhèjiā", "出名:chūmíng", "面馆:miànguǎn", "很:hěn"),
        correctAnswer = "这家,出名",
        audioToSpeak = "这家老字号面馆在当地很出名。"
    ),
    Exercise(
        id = "u239_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她是一位非常杰出的建筑设计师",
        targetPinyin = "Tā shì yíwèi fēicháng jiéchū de jiànzhù shèjìshī",
        targetTranslation = "Dia adalah seorang arsitek yang sangat unggul.",
        sentenceWithBlank = "____ 是 一位 非常 杰出 的 建筑 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "设计师:shèjìshī", "杰出:jiéchū", "的:de"),
        correctAnswer = "她,设计师",
        audioToSpeak = "她是一位非常杰出的建筑设计师。"
    ),
    Exercise(
        id = "u239_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出名",
        targetPinyin = "chūmíng",
        targetTranslation = "terkenal",
        correctAnswer = "terkenal",
        audioToSpeak = "出名",
        pictureOptions = listOf(
            PictureOption("u239_s3_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u239_s3_p1_p1_1", "terkenal", "", R.drawable.art_pos_out, true),
            PictureOption("u239_s3_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u239_s3_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u239_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "杰出",
        targetPinyin = "jiéchū",
        targetTranslation = "luar biasa / unggul",
        correctAnswer = "luar biasa / unggul",
        audioToSpeak = "杰出",
        pictureOptions = listOf(
            PictureOption("u239_s3_p1_p2_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u239_s3_p1_p2_2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u239_s3_p1_p2_1", "luar biasa / unggul", "", R.drawable.art_eval_trophy, true),
            PictureOption("u239_s3_p1_p2_4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u239_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贸易",
        targetPinyin = "màoyì",
        targetTranslation = "perdagangan",
        correctAnswer = "perdagangan",
        audioToSpeak = "贸易",
        pictureOptions = listOf(
            PictureOption("u239_s3_p1_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u239_s3_p1_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u239_s3_p1_q3_pc1_opt2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u239_s3_p1_q3_pc1_opt1", "perdagangan", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u239_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商标",
        targetPinyin = "shāngbiāo",
        targetTranslation = "merek dagang",
        correctAnswer = "merek dagang",
        audioToSpeak = "商标",
        pictureOptions = listOf(
            PictureOption("u239_s3_p1_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u239_s3_p1_q3_pc2_opt4", "merek dagang", "", R.drawable.art_shop_mall, true),
            PictureOption("u239_s3_p1_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u239_s3_p1_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u239_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u239_s3_p1_q3_1", "出名", "chūmíng", "terkenal"),
            MatchPairItem("u239_s3_p1_q3_2", "杰出", "jiéchū", "luar biasa / unggul"),
            MatchPairItem("u239_s3_p1_q3_3", "贸易", "màoyì", "perdagangan"),
            MatchPairItem("u239_s3_p1_q3_4", "商标", "shāngbiāo", "merek dagang")
        )
    ),
    Exercise(
        id = "u239_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "terkenal",
        sentenceWithBlank = "出名 (________)",
        targetHanzi = "出名",
        targetPinyin = "chūmíng",
        correctAnswer = "chuming",
        keyboardKeys = listOf("c", "h", "u", "m", "i", "n", "g", "a", "e", "o", "b", "d"),
        audioToSpeak = "出名"
    ),
    Exercise(
        id = "u239_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luar biasa / unggul",
        sentenceWithBlank = "杰出 (________)",
        targetHanzi = "杰出",
        targetPinyin = "jiéchū",
        correctAnswer = "jiechu",
        keyboardKeys = listOf("j", "i", "e", "c", "h", "u", "a", "o", "b", "d", "g", "l"),
        audioToSpeak = "杰出"
    ),
    Exercise(
        id = "u239_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 老字号 面馆 在 当地 很 出名",
        targetPinyin = "Zhèjiā lǎozìhào miànguǎn zài dāngdì hěn chūmíng",
        targetTranslation = "Kedai mi legendaris ini sangat terkenal di daerah setempat.",
        options = listOf(
            "Kedai mi legendaris ini sangat terkenal di daerah setempat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kedai mi legendaris ini sangat terkenal di daerah setempat.",
        audioToSpeak = "这家老字号面馆在当地很出名。"
    ),
    Exercise(
        id = "u239_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 是 一位 非常 杰出 的 建筑 设计师",
        targetPinyin = "Tā shì yíwèi fēicháng jiéchū de jiànzhù shèjìshī",
        targetTranslation = "Dia adalah seorang arsitek yang sangat unggul.",
        options = listOf(
            "Dia adalah seorang arsitek yang sangat unggul.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia adalah seorang arsitek yang sangat unggul.",
        audioToSpeak = "她是一位非常杰出的建筑设计师。"
    ),
    Exercise(
        id = "u239_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这家 老字号 面馆 在 当地 很 出名",
        targetPinyin = "Zhèjiā lǎozìhào miànguǎn zài dāngdì hěn chūmíng",
        targetTranslation = "Kedai mi legendaris ini sangat terkenal di daerah setempat.",
        sentenceWithBlank = "Kedai mi legendaris ini sangat ________ di daerah setempat.",
        options = listOf("perdagangan", "pengeluaran", "terkenal", "merek dagang"),
        correctAnswer = "terkenal",
        audioToSpeak = "这家老字号面馆在当地很出名。"
    ),
    Exercise(
        id = "u239_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kedai mi legendaris ini sangat terkenal di daerah setempat.",
        targetHanzi = "这家 老字号 面馆 在 当地 很 出名",
        targetPinyin = "Zhèjiā lǎozìhào miànguǎn zài dāngdì hěn chūmíng",
        wordChips = listOf("这家:Zhèjiā", "出名:chūmíng", "面馆:miànguǎn", "很:hěn", "在:zài", "老字号:lǎozìhào", "当地:dāngdì"),
        correctAnswer = "这家,老字号,面馆,在,当地,很,出名",
        illustrationRes = 0,
        audioToSpeak = "这家老字号面馆在当地很出名。"
    ),
    Exercise(
        id = "u239_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia adalah seorang arsitek yang sangat unggul.",
        targetHanzi = "她 是 一位 非常 杰出 的 建筑 设计师",
        targetPinyin = "Tā shì yíwèi fēicháng jiéchū de jiànzhù shèjìshī",
        wordChips = listOf("杰出:jiéchū", "她:Tā", "的:de", "设计师:shèjìshī", "非常:fēicháng", "一位:yíwèi", "是:shì", "建筑:jiànzhù"),
        correctAnswer = "她,是,一位,非常,杰出,的,建筑,设计师",
        audioToSpeak = "她是一位非常杰出的建筑设计师。"
    )
)

val bab239Stage3Part2Exercises = listOf(
    Exercise(
        id = "u239_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "杰出",
        targetPinyin = "jiéchū",
        targetTranslation = "luar biasa / unggul",
        correctAnswer = "luar biasa / unggul",
        audioToSpeak = "杰出",
        pictureOptions = listOf(
            PictureOption("u239_s3_p2_p1_1", "luar biasa / unggul", "", R.drawable.art_eval_trophy, true),
            PictureOption("u239_s3_p2_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u239_s3_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u239_s3_p2_p1_4", "air", "", R.drawable.art_food_water, false)
        )
    ),
    Exercise(
        id = "u239_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "业",
        targetPinyin = "yè",
        targetTranslation = "industri / bidang usaha",
        correctAnswer = "industri / bidang usaha",
        audioToSpeak = "业",
        pictureOptions = listOf(
            PictureOption("u239_s3_p2_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u239_s3_p2_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u239_s3_p2_p2_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u239_s3_p2_p2_1", "industri / bidang usaha", "", R.drawable.art_city_construction, true)
        )
    ),
    Exercise(
        id = "u239_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "贸易",
        targetPinyin = "màoyì",
        targetTranslation = "perdagangan",
        correctAnswer = "perdagangan",
        audioToSpeak = "贸易",
        pictureOptions = listOf(
            PictureOption("u239_s3_p2_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u239_s3_p2_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u239_s3_p2_q3_pc1_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u239_s3_p2_q3_pc1_opt2", "perdagangan", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u239_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商标",
        targetPinyin = "shāngbiāo",
        targetTranslation = "merek dagang",
        correctAnswer = "merek dagang",
        audioToSpeak = "商标",
        pictureOptions = listOf(
            PictureOption("u239_s3_p2_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u239_s3_p2_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u239_s3_p2_q3_pc2_opt3", "merek dagang", "", R.drawable.art_shop_mall, true),
            PictureOption("u239_s3_p2_q3_pc2_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u239_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u239_s3_p2_q3_1", "杰出", "jiéchū", "luar biasa / unggul"),
            MatchPairItem("u239_s3_p2_q3_2", "业", "yè", "industri / bidang usaha"),
            MatchPairItem("u239_s3_p2_q3_3", "贸易", "màoyì", "perdagangan"),
            MatchPairItem("u239_s3_p2_q3_4", "商标", "shāngbiāo", "merek dagang")
        )
    ),
    Exercise(
        id = "u239_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "luar biasa / unggul",
        sentenceWithBlank = "杰出 (________)",
        targetHanzi = "杰出",
        targetPinyin = "jiéchū",
        correctAnswer = "jiechu",
        keyboardKeys = listOf("j", "i", "e", "c", "h", "u", "a", "o", "b", "d", "g", "l"),
        audioToSpeak = "杰出"
    ),
    Exercise(
        id = "u239_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "industri / bidang usaha",
        sentenceWithBlank = "业 (________)",
        targetHanzi = "业",
        targetPinyin = "yè",
        correctAnswer = "ye",
        keyboardKeys = listOf("y", "e", "a", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "业"
    ),
    Exercise(
        id = "u239_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "近几年 旅游 业 发展 得 非常 迅速",
        targetPinyin = "Jìnjǐnián lǚyóu yè fāzhǎn de fēicháng xùnsù",
        targetTranslation = "Beberapa tahun terakhir industri pariwisata berkembang sangat pesat.",
        options = listOf(
            "Beberapa tahun terakhir industri pariwisata berkembang sangat pesat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Beberapa tahun terakhir industri pariwisata berkembang sangat pesat.",
        audioToSpeak = "近几年旅游业发展得非常迅速。"
    ),
    Exercise(
        id = "u239_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 小镇 以 制作 手工 陶瓷 而 出名",
        targetPinyin = "Zhège xiǎozhèn yǐ zhìzuò shǒugōng táocí ér chūmíng",
        targetTranslation = "Kota kecil ini terkenal karena kerajinan keramik buatannya.",
        options = listOf(
            "Kota kecil ini terkenal karena kerajinan keramik buatannya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kota kecil ini terkenal karena kerajinan keramik buatannya.",
        audioToSpeak = "这个小镇以制作手工陶瓷而出名。"
    ),
    Exercise(
        id = "u239_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "近几年 旅游 业 发展 得 非常 迅速",
        targetPinyin = "Jìnjǐnián lǚyóu yè fāzhǎn de fēicháng xùnsù",
        targetTranslation = "Beberapa tahun terakhir industri pariwisata berkembang sangat pesat.",
        sentenceWithBlank = "Arti dari 「杰出」 adalah ________.",
        options = listOf("luar biasa", "merek dagang", "perdagangan", "pengeluaran"),
        correctAnswer = "luar biasa",
        audioToSpeak = "近几年旅游业发展得非常迅速。"
    ),
    Exercise(
        id = "u239_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Beberapa tahun terakhir industri pariwisata berkembang sangat pesat.",
        targetHanzi = "近几年 旅游 业 发展 得 非常 迅速",
        targetPinyin = "Jìnjǐnián lǚyóu yè fāzhǎn de fēicháng xùnsù",
        wordChips = listOf("迅速:xùnsù", "得:de", "旅游:lǚyóu", "非常:fēicháng", "近几年:Jìnjǐnián", "业:yè", "发展:fāzhǎn"),
        correctAnswer = "近几年,旅游,业,发展,得,非常,迅速",
        illustrationRes = 0,
        audioToSpeak = "近几年旅游业发展得非常迅速。"
    ),
    Exercise(
        id = "u239_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kota kecil ini terkenal karena kerajinan keramik buatannya.",
        targetHanzi = "这个 小镇 以 制作 手工 陶瓷 而 出名",
        targetPinyin = "Zhège xiǎozhèn yǐ zhìzuò shǒugōng táocí ér chūmíng",
        wordChips = listOf("而:ér", "制作:zhìzuò", "出名:chūmíng", "以:yǐ", "陶瓷:táocí", "手工:shǒugōng", "小镇:xiǎozhèn", "这个:Zhège"),
        correctAnswer = "这个,小镇,以,制作,手工,陶瓷,而,出名",
        audioToSpeak = "这个小镇以制作手工陶瓷而出名。"
    )
)
