package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 266 - Stage 3: Tahap Awal, Sebelumnya & Berbuah
 * Kosakata: 前期 (qiánqī), 先前 (xiānqián), 结果 (jiēguǒ)
 */

val bab266Stage3Part1Exercises = listOf(
    Exercise(
        id = "u266_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "前期准备做得越充分后面越顺利",
        targetPinyin = "Qiánqī zhǔnbèi zuòde yuè chōngfèn hòumiàn yuè shùnlì",
        targetTranslation = "Semakin matang persiapan tahap awal, selanjutnya makin lancar.",
        dialogueSpeakerText = "这家店比先前装修得更加温馨了",
        dialogueSpeakerPinyin = "Zhèjiā diànbǐ xiānqián zhuāngxiū de gèngjiā wēnxīn le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("做得:zuòde", "前期:Qiánqī", "越:yuè", "越:yuè", "后面:hòumiàn", "准备:zhǔnbèi", "顺利:shùnlì", "充分:chōngfèn"),
        correctAnswer = "前期,准备,做得,越,充分,后面,越,顺利",
        audioToSpeak = "前期准备做得越充分后面越顺利。"
    ),
    Exercise(
        id = "u266_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这家店比先前装修得更加温馨了",
        targetPinyin = "Zhèjiā diànbǐ xiānqián zhuāngxiū de gèngjiā wēnxīn le",
        targetTranslation = "Toko ini direnovasi lebih nyaman dibanding sebelumnya.",
        dialogueSpeakerText = "前期准备做得越充分后面越顺利",
        dialogueSpeakerPinyin = "Qiánqī zhǔnbèi zuòde yuè chōngfèn hòumiàn yuè shùnlì",
        dialogueBlankIsFirst = false,
        wordChips = listOf("得:de", "更加:gèngjiā", "店比:diànbǐ", "了:le", "先前:xiānqián", "装修:zhuāngxiū", "温馨:wēnxīn", "这家:Zhèjiā"),
        correctAnswer = "这家,店比,先前,装修,得,更加,温馨,了",
        audioToSpeak = "这家店比先前装修得更加温馨了。"
    ),
    Exercise(
        id = "u266_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "前期准备做得越充分后面越顺利",
        targetPinyin = "Qiánqī zhǔnbèi zuòde yuè chōngfèn hòumiàn yuè shùnlì",
        targetTranslation = "Semakin matang persiapan tahap awal, selanjutnya makin lancar.",
        sentenceWithBlank = "____ 准备 做得 越 充分 后面 越 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("前期:Qiánqī", "顺利:shùnlì", "做得:zuòde", "越:yuè"),
        correctAnswer = "前期,顺利",
        audioToSpeak = "前期准备做得越充分后面越顺利。"
    ),
    Exercise(
        id = "u266_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这家店比先前装修得更加温馨了",
        targetPinyin = "Zhèjiā diànbǐ xiānqián zhuāngxiū de gèngjiā wēnxīn le",
        targetTranslation = "Toko ini direnovasi lebih nyaman dibanding sebelumnya.",
        sentenceWithBlank = "____ 店比 先前 装修 得 更加 温馨 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这家:Zhèjiā", "了:le", "得:de", "更加:gèngjiā"),
        correctAnswer = "这家,了",
        audioToSpeak = "这家店比先前装修得更加温馨了。"
    ),
    Exercise(
        id = "u266_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前期",
        targetPinyin = "qiánqī",
        targetTranslation = "tahap awal",
        correctAnswer = "tahap awal",
        audioToSpeak = "前期",
        pictureOptions = listOf(
            PictureOption("u266_s3_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u266_s3_p1_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u266_s3_p1_p1_1", "tahap awal", "", R.drawable.art_pos_front, true),
            PictureOption("u266_s3_p1_p1_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u266_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "先前",
        targetPinyin = "xiānqián",
        targetTranslation = "sebelumnya",
        correctAnswer = "sebelumnya",
        audioToSpeak = "先前",
        pictureOptions = listOf(
            PictureOption("u266_s3_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u266_s3_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u266_s3_p1_p2_1", "sebelumnya", "", R.drawable.art_pos_front, true),
            PictureOption("u266_s3_p1_p2_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u266_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前提",
        targetPinyin = "qiántí",
        targetTranslation = "syarat utama / premis",
        correctAnswer = "syarat utama / premis",
        audioToSpeak = "前提",
        pictureOptions = listOf(
            PictureOption("u266_s3_p1_q3_pc1_opt3", "syarat utama / premis", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u266_s3_p1_q3_pc1_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u266_s3_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u266_s3_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u266_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假设",
        targetPinyin = "jiǎshè",
        targetTranslation = "andaikan / hipotesis",
        correctAnswer = "andaikan / hipotesis",
        audioToSpeak = "假设",
        pictureOptions = listOf(
            PictureOption("u266_s3_p1_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u266_s3_p1_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u266_s3_p1_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u266_s3_p1_q3_pc2_opt2", "andaikan / hipotesis", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u266_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u266_s3_p1_q3_1", "前期", "qiánqī", "tahap awal"),
            MatchPairItem("u266_s3_p1_q3_2", "先前", "xiānqián", "sebelumnya"),
            MatchPairItem("u266_s3_p1_q3_3", "前提", "qiántí", "syarat utama / premis"),
            MatchPairItem("u266_s3_p1_q3_4", "假设", "jiǎshè", "andaikan / hipotesis")
        )
    ),
    Exercise(
        id = "u266_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tahap awal",
        sentenceWithBlank = "前期 (________)",
        targetHanzi = "前期",
        targetPinyin = "qiánqī",
        correctAnswer = "qianqi",
        keyboardKeys = listOf("q", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "前期"
    ),
    Exercise(
        id = "u266_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebelumnya",
        sentenceWithBlank = "先前 (________)",
        targetHanzi = "先前",
        targetPinyin = "xiānqián",
        correctAnswer = "xianqian",
        keyboardKeys = listOf("x", "i", "a", "n", "q", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "先前"
    ),
    Exercise(
        id = "u266_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前期 准备 做得 越 充分 后面 越 顺利",
        targetPinyin = "Qiánqī zhǔnbèi zuòde yuè chōngfèn hòumiàn yuè shùnlì",
        targetTranslation = "Semakin matang persiapan tahap awal, selanjutnya makin lancar.",
        options = listOf(
            "Semakin matang persiapan tahap awal, selanjutnya makin lancar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semakin matang persiapan tahap awal, selanjutnya makin lancar.",
        audioToSpeak = "前期准备做得越充分后面越顺利。"
    ),
    Exercise(
        id = "u266_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 店比 先前 装修 得 更加 温馨 了",
        targetPinyin = "Zhèjiā diànbǐ xiānqián zhuāngxiū de gèngjiā wēnxīn le",
        targetTranslation = "Toko ini direnovasi lebih nyaman dibanding sebelumnya.",
        options = listOf(
            "Toko ini direnovasi lebih nyaman dibanding sebelumnya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Toko ini direnovasi lebih nyaman dibanding sebelumnya.",
        audioToSpeak = "这家店比先前装修得更加温馨了。"
    ),
    Exercise(
        id = "u266_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "前期 准备 做得 越 充分 后面 越 顺利",
        targetPinyin = "Qiánqī zhǔnbèi zuòde yuè chōngfèn hòumiàn yuè shùnlì",
        targetTranslation = "Semakin matang persiapan tahap awal, selanjutnya makin lancar.",
        sentenceWithBlank = "Semakin matang persiapan ________, selanjutnya makin lancar.",
        options = listOf("makna", "tahap awal", "andaikan", "syarat utama"),
        correctAnswer = "tahap awal",
        audioToSpeak = "前期准备做得越充分后面越顺利。"
    ),
    Exercise(
        id = "u266_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Semakin matang persiapan tahap awal, selanjutnya makin lancar.",
        targetHanzi = "前期 准备 做得 越 充分 后面 越 顺利",
        targetPinyin = "Qiánqī zhǔnbèi zuòde yuè chōngfèn hòumiàn yuè shùnlì",
        wordChips = listOf("做得:zuòde", "前期:Qiánqī", "越:yuè", "越:yuè", "后面:hòumiàn", "准备:zhǔnbèi", "顺利:shùnlì", "充分:chōngfèn"),
        correctAnswer = "前期,准备,做得,越,充分,后面,越,顺利",
        illustrationRes = 0,
        audioToSpeak = "前期准备做得越充分后面越顺利。"
    ),
    Exercise(
        id = "u266_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Toko ini direnovasi lebih nyaman dibanding sebelumnya.",
        targetHanzi = "这家 店比 先前 装修 得 更加 温馨 了",
        targetPinyin = "Zhèjiā diànbǐ xiānqián zhuāngxiū de gèngjiā wēnxīn le",
        wordChips = listOf("得:de", "更加:gèngjiā", "店比:diànbǐ", "了:le", "先前:xiānqián", "装修:zhuāngxiū", "温馨:wēnxīn", "这家:Zhèjiā"),
        correctAnswer = "这家,店比,先前,装修,得,更加,温馨,了",
        audioToSpeak = "这家店比先前装修得更加温馨了。"
    )
)

val bab266Stage3Part2Exercises = listOf(
    Exercise(
        id = "u266_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "先前",
        targetPinyin = "xiānqián",
        targetTranslation = "sebelumnya",
        correctAnswer = "sebelumnya",
        audioToSpeak = "先前",
        pictureOptions = listOf(
            PictureOption("u266_s3_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u266_s3_p2_p1_1", "sebelumnya", "", R.drawable.art_pos_front, true),
            PictureOption("u266_s3_p2_p1_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u266_s3_p2_p1_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u266_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "结果",
        targetPinyin = "jiēguǒ",
        targetTranslation = "berbuah / hasil",
        correctAnswer = "berbuah / hasil",
        audioToSpeak = "结果",
        pictureOptions = listOf(
            PictureOption("u266_s3_p2_p2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u266_s3_p2_p2_1", "berbuah / hasil", "", R.drawable.art_food_tomato, true),
            PictureOption("u266_s3_p2_p2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u266_s3_p2_p2_4", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u266_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前提",
        targetPinyin = "qiántí",
        targetTranslation = "syarat utama / premis",
        correctAnswer = "syarat utama / premis",
        audioToSpeak = "前提",
        pictureOptions = listOf(
            PictureOption("u266_s3_p2_q3_pc1_opt1", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u266_s3_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u266_s3_p2_q3_pc1_opt4", "syarat utama / premis", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u266_s3_p2_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u266_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "假设",
        targetPinyin = "jiǎshè",
        targetTranslation = "andaikan / hipotesis",
        correctAnswer = "andaikan / hipotesis",
        audioToSpeak = "假设",
        pictureOptions = listOf(
            PictureOption("u266_s3_p2_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u266_s3_p2_q3_pc2_opt1", "andaikan / hipotesis", "", R.drawable.art_two_friends, true),
            PictureOption("u266_s3_p2_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u266_s3_p2_q3_pc2_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u266_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u266_s3_p2_q3_1", "先前", "xiānqián", "sebelumnya"),
            MatchPairItem("u266_s3_p2_q3_2", "结果", "jiēguǒ", "berbuah / hasil"),
            MatchPairItem("u266_s3_p2_q3_3", "前提", "qiántí", "syarat utama / premis"),
            MatchPairItem("u266_s3_p2_q3_4", "假设", "jiǎshè", "andaikan / hipotesis")
        )
    ),
    Exercise(
        id = "u266_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sebelumnya",
        sentenceWithBlank = "先前 (________)",
        targetHanzi = "先前",
        targetPinyin = "xiānqián",
        correctAnswer = "xianqian",
        keyboardKeys = listOf("x", "i", "a", "n", "q", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "先前"
    ),
    Exercise(
        id = "u266_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berbuah / hasil",
        sentenceWithBlank = "结果 (________)",
        targetHanzi = "结果",
        targetPinyin = "jiēguǒ",
        correctAnswer = "jieguo",
        keyboardKeys = listOf("j", "i", "e", "g", "u", "o", "a", "b", "d", "h", "l", "m"),
        audioToSpeak = "结果"
    ),
    Exercise(
        id = "u266_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "院子里 那棵 苹果树 今年 终于 开花 结果 了",
        targetPinyin = "Yuànzilǐ nàkē píngguǒshù jīnnián zhōngyú kāihuā jiēguǒ le",
        targetTranslation = "Pohon apel di halaman tahun ini akhirnya berbunga dan berbuah.",
        options = listOf(
            "Pohon apel di halaman tahun ini akhirnya berbunga dan berbuah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pohon apel di halaman tahun ini akhirnya berbunga dan berbuah.",
        audioToSpeak = "院子里那棵苹果树今年终于开花结果了。"
    ),
    Exercise(
        id = "u266_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过 前期 调研 我们 确定 了 最终 方案",
        targetPinyin = "Jīngguò qiánqī diàoyán wǒmen quèdìng le zuìzhōng fāng'àn",
        targetTranslation = "Setelah survei tahap awal, kami menetapkan rencana final.",
        options = listOf(
            "Setelah survei tahap awal, kami menetapkan rencana final.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah survei tahap awal, kami menetapkan rencana final.",
        audioToSpeak = "经过前期调研我们确定了最终方案。"
    ),
    Exercise(
        id = "u266_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "院子里 那棵 苹果树 今年 终于 开花 结果 了",
        targetPinyin = "Yuànzilǐ nàkē píngguǒshù jīnnián zhōngyú kāihuā jiēguǒ le",
        targetTranslation = "Pohon apel di halaman tahun ini akhirnya berbunga dan berbuah.",
        sentenceWithBlank = "Arti dari 「先前」 adalah ________.",
        options = listOf("syarat utama", "andaikan", "sebelumnya", "makna"),
        correctAnswer = "sebelumnya",
        audioToSpeak = "院子里那棵苹果树今年终于开花结果了。"
    ),
    Exercise(
        id = "u266_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pohon apel di halaman tahun ini akhirnya berbunga dan berbuah.",
        targetHanzi = "院子里 那棵 苹果树 今年 终于 开花 结果 了",
        targetPinyin = "Yuànzilǐ nàkē píngguǒshù jīnnián zhōngyú kāihuā jiēguǒ le",
        wordChips = listOf("苹果树:píngguǒshù", "终于:zhōngyú", "了:le", "今年:jīnnián", "结果:jiēguǒ", "那棵:nàkē", "院子里:Yuànzilǐ", "开花:kāihuā"),
        correctAnswer = "院子里,那棵,苹果树,今年,终于,开花,结果,了",
        illustrationRes = 0,
        audioToSpeak = "院子里那棵苹果树今年终于开花结果了。"
    ),
    Exercise(
        id = "u266_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah survei tahap awal, kami menetapkan rencana final.",
        targetHanzi = "经过 前期 调研 我们 确定 了 最终 方案",
        targetPinyin = "Jīngguò qiánqī diàoyán wǒmen quèdìng le zuìzhōng fāng'àn",
        wordChips = listOf("方案:fāng'àn", "前期:qiánqī", "确定:quèdìng", "调研:diàoyán", "经过:Jīngguò", "最终:zuìzhōng", "我们:wǒmen", "了:le"),
        correctAnswer = "经过,前期,调研,我们,确定,了,最终,方案",
        audioToSpeak = "经过前期调研我们确定了最终方案。"
    )
)
