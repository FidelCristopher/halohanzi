package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 20 - Stage 3: Depan & Belakang
 * Kosakata: 前面 (qiánmiàn), 后面 (hòumiàn)
 */

val bab20Stage3Part1Exercises = listOf(
    Exercise(
        id = "u20_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "前面就是地铁站",
        targetPinyin = "Qiánmiàn jiùshì dìtiězhàn",
        targetTranslation = "Di depan persis stasiun MRT.",
        dialogueSpeakerText = "听起来真不错！",
        dialogueSpeakerPinyin = "Tīng qǐlái zhēn búcuò!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("地铁站:dìtiězhàn", "就是:jiùshì", "前面:Qiánmiàn"),
        correctAnswer = "前面,就是,地铁站",
        audioToSpeak = "前面就是地铁站。"
    ),
    Exercise(
        id = "u20_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "后面有个停车场",
        targetPinyin = "Hòumiàn yǒu gè tíngchēchǎng",
        targetTranslation = "Di belakang ada tempat parkir.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("停车场:tíngchēchǎng", "个:gè", "有:yǒu", "后面:Hòumiàn"),
        correctAnswer = "后面,有,个,停车场",
        audioToSpeak = "后面有个停车场。"
    ),
    Exercise(
        id = "u20_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "前面就是地铁站",
        targetPinyin = "Qiánmiàn jiùshì dìtiězhàn",
        targetTranslation = "Di depan persis stasiun MRT.",
        sentenceWithBlank = "____ 就是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("前面:Qiánmiàn", "地铁站:dìtiězhàn", "就是:jiùshì", "停车场:tíngchēchǎng"),
        correctAnswer = "前面,地铁站",
        audioToSpeak = "前面就是地铁站。"
    ),
    Exercise(
        id = "u20_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "后面有个停车场",
        targetPinyin = "Hòumiàn yǒu gè tíngchēchǎng",
        targetTranslation = "Di belakang ada tempat parkir.",
        sentenceWithBlank = "____ 有 个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("后面:Hòumiàn", "停车场:tíngchēchǎng", "个:gè", "有:yǒu"),
        correctAnswer = "后面,停车场",
        audioToSpeak = "后面有个停车场。"
    ),
    Exercise(
        id = "u20_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前面",
        targetPinyin = "qiánmiàn",
        targetTranslation = "di depan",
        correctAnswer = "di depan",
        audioToSpeak = "前面",
        pictureOptions = listOf(
            PictureOption("u20_s3_p1_p1_1", "di depan", "", R.drawable.art_pos_front, true),
            PictureOption("u20_s3_p1_p1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u20_s3_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u20_s3_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u20_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后面",
        targetPinyin = "hòumiàn",
        targetTranslation = "di belakang",
        correctAnswer = "di belakang",
        audioToSpeak = "后面",
        pictureOptions = listOf(
            PictureOption("u20_s3_p1_p2_1", "di belakang", "", R.drawable.art_pos_back, true),
            PictureOption("u20_s3_p1_p2_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u20_s3_p1_p2_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u20_s3_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u20_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左",
        targetPinyin = "zuǒ",
        targetTranslation = "kiri",
        correctAnswer = "kiri",
        audioToSpeak = "左",
        pictureOptions = listOf(
            PictureOption("u20_s3_p1_q3_pc1_opt1", "kiri", "", R.drawable.art_pos_left, true),
            PictureOption("u20_s3_p1_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u20_s3_p1_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u20_s3_p1_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u20_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左边",
        targetPinyin = "zuǒbian",
        targetTranslation = "sebelah kiri",
        correctAnswer = "sebelah kiri",
        audioToSpeak = "左边",
        pictureOptions = listOf(
            PictureOption("u20_s3_p1_q3_pc2_opt2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u20_s3_p1_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u20_s3_p1_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u20_s3_p1_q3_pc2_opt3", "sebelah kiri", "", R.drawable.art_pos_left, true)
        )
    ),
    Exercise(
        id = "u20_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u20_s3_p1_q3_1", "前面", "qiánmiàn", "di depan"),
            MatchPairItem("u20_s3_p1_q3_2", "后面", "hòumiàn", "di belakang"),
            MatchPairItem("u20_s3_p1_q3_3", "左", "zuǒ", "kiri"),
            MatchPairItem("u20_s3_p1_q3_4", "左边", "zuǒbian", "sebelah kiri")
        )
    ),
    Exercise(
        id = "u20_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di depan",
        sentenceWithBlank = "前面 (________)",
        targetHanzi = "前面",
        targetPinyin = "qiánmiàn",
        correctAnswer = "qianmian",
        keyboardKeys = listOf("q", "i", "a", "n", "m", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "前面"
    ),
    Exercise(
        id = "u20_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di belakang",
        sentenceWithBlank = "后面 (________)",
        targetHanzi = "后面",
        targetPinyin = "hòumiàn",
        correctAnswer = "houmian",
        keyboardKeys = listOf("h", "o", "u", "m", "i", "a", "n", "e", "b", "d", "g", "j"),
        audioToSpeak = "后面"
    ),
    Exercise(
        id = "u20_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "前面 就是 地铁站",
        targetPinyin = "Qiánmiàn jiùshì dìtiězhàn",
        targetTranslation = "Di depan persis stasiun MRT.",
        options = listOf(
            "Di depan persis stasiun MRT.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di depan persis stasiun MRT.",
        audioToSpeak = "前面就是地铁站。"
    ),
    Exercise(
        id = "u20_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "后面 有 个 停车场",
        targetPinyin = "Hòumiàn yǒu gè tíngchēchǎng",
        targetTranslation = "Di belakang ada tempat parkir.",
        options = listOf(
            "Di belakang ada tempat parkir.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di belakang ada tempat parkir.",
        audioToSpeak = "后面有个停车场。"
    ),
    Exercise(
        id = "u20_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "前面 就是 地铁站",
        targetPinyin = "Qiánmiàn jiùshì dìtiězhàn",
        targetTranslation = "Di depan persis stasiun MRT.",
        sentenceWithBlank = "________ persis stasiun MRT.",
        options = listOf("di depan", "sebelah kiri", "kanan", "kiri"),
        correctAnswer = "di depan",
        audioToSpeak = "前面就是地铁站。"
    ),
    Exercise(
        id = "u20_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di depan persis stasiun MRT.",
        targetHanzi = "前面 就是 地铁站",
        targetPinyin = "Qiánmiàn jiùshì dìtiězhàn",
        wordChips = listOf("地铁站:dìtiězhàn", "就是:jiùshì", "前面:Qiánmiàn"),
        correctAnswer = "前面,就是,地铁站",
        illustrationRes = 0,
        audioToSpeak = "前面就是地铁站。"
    ),
    Exercise(
        id = "u20_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di belakang ada tempat parkir.",
        targetHanzi = "后面 有 个 停车场",
        targetPinyin = "Hòumiàn yǒu gè tíngchēchǎng",
        wordChips = listOf("停车场:tíngchēchǎng", "个:gè", "有:yǒu", "后面:Hòumiàn"),
        correctAnswer = "后面,有,个,停车场",
        audioToSpeak = "后面有个停车场。"
    )
)

val bab20Stage3Part2Exercises = listOf(
    Exercise(
        id = "u20_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "前面",
        targetPinyin = "qiánmiàn",
        targetTranslation = "di depan",
        correctAnswer = "di depan",
        audioToSpeak = "前面",
        pictureOptions = listOf(
            PictureOption("u20_s3_p2_p1_4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u20_s3_p2_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u20_s3_p2_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u20_s3_p2_p1_1", "di depan", "", R.drawable.art_pos_front, true)
        )
    ),
    Exercise(
        id = "u20_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "后面",
        targetPinyin = "hòumiàn",
        targetTranslation = "di belakang",
        correctAnswer = "di belakang",
        audioToSpeak = "后面",
        pictureOptions = listOf(
            PictureOption("u20_s3_p2_p2_2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u20_s3_p2_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u20_s3_p2_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u20_s3_p2_p2_1", "di belakang", "", R.drawable.art_pos_back, true)
        )
    ),
    Exercise(
        id = "u20_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左",
        targetPinyin = "zuǒ",
        targetTranslation = "kiri",
        correctAnswer = "kiri",
        audioToSpeak = "左",
        pictureOptions = listOf(
            PictureOption("u20_s3_p2_q3_pc1_opt1", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u20_s3_p2_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u20_s3_p2_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u20_s3_p2_q3_pc1_opt4", "kiri", "", R.drawable.art_pos_left, true)
        )
    ),
    Exercise(
        id = "u20_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "左边",
        targetPinyin = "zuǒbian",
        targetTranslation = "sebelah kiri",
        correctAnswer = "sebelah kiri",
        audioToSpeak = "左边",
        pictureOptions = listOf(
            PictureOption("u20_s3_p2_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u20_s3_p2_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u20_s3_p2_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u20_s3_p2_q3_pc2_opt4", "sebelah kiri", "", R.drawable.art_pos_left, true)
        )
    ),
    Exercise(
        id = "u20_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u20_s3_p2_q3_1", "前面", "qiánmiàn", "di depan"),
            MatchPairItem("u20_s3_p2_q3_2", "后面", "hòumiàn", "di belakang"),
            MatchPairItem("u20_s3_p2_q3_3", "左", "zuǒ", "kiri"),
            MatchPairItem("u20_s3_p2_q3_4", "左边", "zuǒbian", "sebelah kiri")
        )
    ),
    Exercise(
        id = "u20_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di depan",
        sentenceWithBlank = "前面 (________)",
        targetHanzi = "前面",
        targetPinyin = "qiánmiàn",
        correctAnswer = "qianmian",
        keyboardKeys = listOf("q", "i", "a", "n", "m", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "前面"
    ),
    Exercise(
        id = "u20_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "di belakang",
        sentenceWithBlank = "后面 (________)",
        targetHanzi = "后面",
        targetPinyin = "hòumiàn",
        correctAnswer = "houmian",
        keyboardKeys = listOf("h", "o", "u", "m", "i", "a", "n", "e", "b", "d", "g", "j"),
        audioToSpeak = "后面"
    ),
    Exercise(
        id = "u20_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请往前 走前面 红绿灯 那里 过 马路",
        targetPinyin = "Qǐngwǎngqián zǒuqiánmiàn hónglǜdēng nàlǐ guò mǎlù",
        targetTranslation = "Jalan lurus saja, menyeberang di lampu merah depan.",
        options = listOf(
            "Jalan lurus saja, menyeberang di lampu merah depan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Jalan lurus saja, menyeberang di lampu merah depan.",
        audioToSpeak = "请往前走前面红绿灯那里过马路。"
    ),
    Exercise(
        id = "u20_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "教学楼 后面 是一片 宽敞 的 操场",
        targetPinyin = "Jiàoxuélóu hòumiàn shìyípiàn kuānchǎng de cāochǎng",
        targetTranslation = "Di belakang gedung kelas adalah lapangan olahraga yang luas.",
        options = listOf(
            "Di belakang gedung kelas adalah lapangan olahraga yang luas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di belakang gedung kelas adalah lapangan olahraga yang luas.",
        audioToSpeak = "教学楼后面是一片宽敞的操场。"
    ),
    Exercise(
        id = "u20_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请往前 走前面 红绿灯 那里 过 马路",
        targetPinyin = "Qǐngwǎngqián zǒuqiánmiàn hónglǜdēng nàlǐ guò mǎlù",
        targetTranslation = "Jalan lurus saja, menyeberang di lampu merah depan.",
        sentenceWithBlank = "Arti dari 「前面」 adalah ________.",
        options = listOf("sebelah kiri", "di depan", "kiri", "kanan"),
        correctAnswer = "di depan",
        audioToSpeak = "请往前走前面红绿灯那里过马路。"
    ),
    Exercise(
        id = "u20_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Jalan lurus saja, menyeberang di lampu merah depan.",
        targetHanzi = "请往前 走前面 红绿灯 那里 过 马路",
        targetPinyin = "Qǐngwǎngqián zǒuqiánmiàn hónglǜdēng nàlǐ guò mǎlù",
        wordChips = listOf("马路:mǎlù", "过:guò", "走前面:zǒuqiánmiàn", "红绿灯:hónglǜdēng", "那里:nàlǐ", "请往前:Qǐngwǎngqián"),
        correctAnswer = "请往前,走前面,红绿灯,那里,过,马路",
        illustrationRes = 0,
        audioToSpeak = "请往前走前面红绿灯那里过马路。"
    ),
    Exercise(
        id = "u20_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di belakang gedung kelas adalah lapangan olahraga yang luas.",
        targetHanzi = "教学楼 后面 是一片 宽敞 的 操场",
        targetPinyin = "Jiàoxuélóu hòumiàn shìyípiàn kuānchǎng de cāochǎng",
        wordChips = listOf("操场:cāochǎng", "宽敞:kuānchǎng", "的:de", "后面:hòumiàn", "教学楼:Jiàoxuélóu", "是一片:shìyípiàn"),
        correctAnswer = "教学楼,后面,是一片,宽敞,的,操场",
        audioToSpeak = "教学楼后面是一片宽敞的操场。"
    )
)
