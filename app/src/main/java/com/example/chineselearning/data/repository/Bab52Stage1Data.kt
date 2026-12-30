package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 52 - Stage 1: Partikel 把, Partikel 被 & Berubah Menjadi
 * Kosakata: 把 (bǎ), 被 (bèi), 变成 (biànchéng)
 */

val bab52Stage1Part1Exercises = listOf(
    Exercise(
        id = "u52_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请把桌子收拾干净",
        targetPinyin = "Qǐng bǎ zhuōzi shōushi gānjìng",
        targetTranslation = "Tolong bereskan meja hingga bersih.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("干净:gānjìng", "桌子:zhuōzi", "请:Qǐng", "把:bǎ", "收拾:shōushi"),
        correctAnswer = "请,把,桌子,收拾,干净",
        audioToSpeak = "请把桌子收拾干净。"
    ),
    Exercise(
        id = "u52_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "蛋糕被弟弟吃光了",
        targetPinyin = "Dàngāo bèi dìdi chīguāng le",
        targetTranslation = "Kue sudah dimakan habis oleh adik.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("蛋糕:Dàngāo", "吃光:chīguāng", "被:bèi", "弟弟:dìdi", "了:le"),
        correctAnswer = "蛋糕,被,弟弟,吃光,了",
        audioToSpeak = "蛋糕被弟弟吃光了。"
    ),
    Exercise(
        id = "u52_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请把桌子收拾干净",
        targetPinyin = "Qǐng bǎ zhuōzi shōushi gānjìng",
        targetTranslation = "Tolong bereskan meja hingga bersih.",
        sentenceWithBlank = "____ 把 桌子 收拾 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "干净:gānjìng", "桌子:zhuōzi", "把:bǎ"),
        correctAnswer = "请,干净",
        audioToSpeak = "请把桌子收拾干净。"
    ),
    Exercise(
        id = "u52_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "蛋糕被弟弟吃光了",
        targetPinyin = "Dàngāo bèi dìdi chīguāng le",
        targetTranslation = "Kue sudah dimakan habis oleh adik.",
        sentenceWithBlank = "____ 被 弟弟 吃光 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("蛋糕:Dàngāo", "了:le", "吃光:chīguāng", "被:bèi"),
        correctAnswer = "蛋糕,了",
        audioToSpeak = "蛋糕被弟弟吃光了。"
    ),
    Exercise(
        id = "u52_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "把",
        targetPinyin = "bǎ",
        targetTranslation = "partikel disposisi bǎ",
        correctAnswer = "partikel disposisi bǎ",
        audioToSpeak = "把",
        pictureOptions = listOf(
            PictureOption("u52_s1_p1_p1_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u52_s1_p1_p1_1", "partikel disposisi bǎ", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u52_s1_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u52_s1_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u52_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "被",
        targetPinyin = "bèi",
        targetTranslation = "oleh (penanda pasif)",
        correctAnswer = "oleh (penanda pasif)",
        audioToSpeak = "被",
        pictureOptions = listOf(
            PictureOption("u52_s1_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u52_s1_p1_p2_3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u52_s1_p1_p2_2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u52_s1_p1_p2_1", "oleh (penanda pasif)", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),
    Exercise(
        id = "u52_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "变成",
        targetPinyin = "biànchéng",
        targetTranslation = "berubah menjadi",
        correctAnswer = "berubah menjadi",
        audioToSpeak = "变成",
        pictureOptions = listOf(
            PictureOption("u52_s1_p1_q3_pc1_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u52_s1_p1_q3_pc1_opt1", "berubah menjadi", "", R.drawable.art_tour_travel, true),
            PictureOption("u52_s1_p1_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u52_s1_p1_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u52_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分开",
        targetPinyin = "fēnkāi",
        targetTranslation = "memisahkan / berpisah",
        correctAnswer = "memisahkan / berpisah",
        audioToSpeak = "分开",
        pictureOptions = listOf(
            PictureOption("u52_s1_p1_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u52_s1_p1_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u52_s1_p1_q3_pc2_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u52_s1_p1_q3_pc2_opt2", "memisahkan / berpisah", "", R.drawable.art_nature_flower, true)
        )
    ),
    Exercise(
        id = "u52_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s1_p1_q3_1", "把", "bǎ", "partikel disposisi bǎ"),
            MatchPairItem("u52_s1_p1_q3_2", "被", "bèi", "oleh (penanda pasif)"),
            MatchPairItem("u52_s1_p1_q3_3", "变成", "biànchéng", "berubah menjadi"),
            MatchPairItem("u52_s1_p1_q3_4", "分开", "fēnkāi", "memisahkan / berpisah")
        )
    ),
    Exercise(
        id = "u52_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "partikel disposisi bǎ",
        sentenceWithBlank = "把 (________)",
        targetHanzi = "把",
        targetPinyin = "bǎ",
        correctAnswer = "ba",
        keyboardKeys = listOf("b", "a", "e", "i", "o", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "把"
    ),
    Exercise(
        id = "u52_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "oleh (penanda pasif)",
        sentenceWithBlank = "被 (________)",
        targetHanzi = "被",
        targetPinyin = "bèi",
        correctAnswer = "bei",
        keyboardKeys = listOf("b", "e", "i", "a", "o", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "被"
    ),
    Exercise(
        id = "u52_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 把 桌子 收拾 干净",
        targetPinyin = "Qǐng bǎ zhuōzi shōushi gānjìng",
        targetTranslation = "Tolong bereskan meja hingga bersih.",
        options = listOf(
            "Tolong bereskan meja hingga bersih.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong bereskan meja hingga bersih.",
        audioToSpeak = "请把桌子收拾干净。"
    ),
    Exercise(
        id = "u52_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "蛋糕 被 弟弟 吃光 了",
        targetPinyin = "Dàngāo bèi dìdi chīguāng le",
        targetTranslation = "Kue sudah dimakan habis oleh adik.",
        options = listOf(
            "Kue sudah dimakan habis oleh adik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kue sudah dimakan habis oleh adik.",
        audioToSpeak = "蛋糕被弟弟吃光了。"
    ),
    Exercise(
        id = "u52_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 把 桌子 收拾 干净",
        targetPinyin = "Qǐng bǎ zhuōzi shōushi gānjìng",
        targetTranslation = "Tolong bereskan meja hingga bersih.",
        sentenceWithBlank = "Arti dari 「把」 adalah ________.",
        options = listOf("oleh (penanda pasif)", "berubah menjadi", "memisahkan", "partikel disposisi bǎ"),
        correctAnswer = "partikel disposisi bǎ",
        audioToSpeak = "请把桌子收拾干净。"
    ),
    Exercise(
        id = "u52_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong bereskan meja hingga bersih.",
        targetHanzi = "请 把 桌子 收拾 干净",
        targetPinyin = "Qǐng bǎ zhuōzi shōushi gānjìng",
        wordChips = listOf("干净:gānjìng", "桌子:zhuōzi", "请:Qǐng", "把:bǎ", "收拾:shōushi"),
        correctAnswer = "请,把,桌子,收拾,干净",
        illustrationRes = 0,
        audioToSpeak = "请把桌子收拾干净。"
    ),
    Exercise(
        id = "u52_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kue sudah dimakan habis oleh adik.",
        targetHanzi = "蛋糕 被 弟弟 吃光 了",
        targetPinyin = "Dàngāo bèi dìdi chīguāng le",
        wordChips = listOf("蛋糕:Dàngāo", "吃光:chīguāng", "被:bèi", "弟弟:dìdi", "了:le"),
        correctAnswer = "蛋糕,被,弟弟,吃光,了",
        audioToSpeak = "蛋糕被弟弟吃光了。"
    )
)

val bab52Stage1Part2Exercises = listOf(
    Exercise(
        id = "u52_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "被",
        targetPinyin = "bèi",
        targetTranslation = "oleh (penanda pasif)",
        correctAnswer = "oleh (penanda pasif)",
        audioToSpeak = "被",
        pictureOptions = listOf(
            PictureOption("u52_s1_p2_p1_1", "oleh (penanda pasif)", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u52_s1_p2_p1_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u52_s1_p2_p1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u52_s1_p2_p1_4", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u52_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "变成",
        targetPinyin = "biànchéng",
        targetTranslation = "berubah menjadi",
        correctAnswer = "berubah menjadi",
        audioToSpeak = "变成",
        pictureOptions = listOf(
            PictureOption("u52_s1_p2_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u52_s1_p2_p2_1", "berubah menjadi", "", R.drawable.art_tour_travel, true),
            PictureOption("u52_s1_p2_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u52_s1_p2_p2_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u52_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "把",
        targetPinyin = "bǎ",
        targetTranslation = "partikel disposisi bǎ",
        correctAnswer = "partikel disposisi bǎ",
        audioToSpeak = "把",
        pictureOptions = listOf(
            PictureOption("u52_s1_p2_q3_pc1_opt2", "partikel disposisi bǎ", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u52_s1_p2_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u52_s1_p2_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u52_s1_p2_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u52_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "分开",
        targetPinyin = "fēnkāi",
        targetTranslation = "memisahkan / berpisah",
        correctAnswer = "memisahkan / berpisah",
        audioToSpeak = "分开",
        pictureOptions = listOf(
            PictureOption("u52_s1_p2_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u52_s1_p2_q3_pc2_opt2", "memisahkan / berpisah", "", R.drawable.art_nature_flower, true),
            PictureOption("u52_s1_p2_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u52_s1_p2_q3_pc2_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u52_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s1_p2_q3_1", "被", "bèi", "oleh (penanda pasif)"),
            MatchPairItem("u52_s1_p2_q3_2", "变成", "biànchéng", "berubah menjadi"),
            MatchPairItem("u52_s1_p2_q3_3", "把", "bǎ", "partikel disposisi bǎ"),
            MatchPairItem("u52_s1_p2_q3_4", "分开", "fēnkāi", "memisahkan / berpisah")
        )
    ),
    Exercise(
        id = "u52_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "oleh (penanda pasif)",
        sentenceWithBlank = "被 (________)",
        targetHanzi = "被",
        targetPinyin = "bèi",
        correctAnswer = "bei",
        keyboardKeys = listOf("b", "e", "i", "a", "o", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "被"
    ),
    Exercise(
        id = "u52_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berubah menjadi",
        sentenceWithBlank = "变成 (________)",
        targetHanzi = "变成",
        targetPinyin = "biànchéng",
        correctAnswer = "biancheng",
        keyboardKeys = listOf("b", "i", "a", "n", "c", "h", "e", "g", "o", "u", "d", "j"),
        audioToSpeak = "变成"
    ),
    Exercise(
        id = "u52_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "经过几年 改造这片 空地 变成了 漂亮的 社区公园",
        targetPinyin = "Jīngguòjǐnián gǎizàozhèpiàn kòngdì biànchéngle piàoliangde shèqūgōngyuán",
        targetTranslation = "Setelah beberapa tahun penataan, lahan kosong ini berubah menjadi taman warga yang indah.",
        options = listOf(
            "Setelah beberapa tahun penataan, lahan kosong ini berubah menjadi taman warga yang indah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah beberapa tahun penataan, lahan kosong ini berubah menjadi taman warga yang indah.",
        audioToSpeak = "经过几年改造这片空地变成了漂亮的社区公园。"
    ),
    Exercise(
        id = "u52_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请把重要 文件备份到 云盘免得 电脑 故障时 丢失",
        targetPinyin = "Qǐngbǎzhòngyào wénjiànbèifèndào yúnpánmiǎnde diànnǎo gùzhàngshí diūshī",
        targetTranslation = "Harap cadangkan dokumen penting ke cloud agar tidak hilang jika komputer rusak.",
        options = listOf(
            "Harap cadangkan dokumen penting ke cloud agar tidak hilang jika komputer rusak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Harap cadangkan dokumen penting ke cloud agar tidak hilang jika komputer rusak.",
        audioToSpeak = "请把重要文件备份到云盘免得电脑故障时丢失。"
    ),
    Exercise(
        id = "u52_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "经过几年 改造这片 空地 变成了 漂亮的 社区公园",
        targetPinyin = "Jīngguòjǐnián gǎizàozhèpiàn kòngdì biànchéngle piàoliangde shèqūgōngyuán",
        targetTranslation = "Setelah beberapa tahun penataan, lahan kosong ini berubah menjadi taman warga yang indah.",
        sentenceWithBlank = "Arti dari 「被」 adalah ________.",
        options = listOf("partikel disposisi bǎ", "berubah menjadi", "memisahkan", "oleh (penanda pasif)"),
        correctAnswer = "oleh (penanda pasif)",
        audioToSpeak = "经过几年改造这片空地变成了漂亮的社区公园。"
    ),
    Exercise(
        id = "u52_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah beberapa tahun penataan, lahan kosong ini berubah menjadi taman warga yang indah.",
        targetHanzi = "经过几年 改造这片 空地 变成了 漂亮的 社区公园",
        targetPinyin = "Jīngguòjǐnián gǎizàozhèpiàn kòngdì biànchéngle piàoliangde shèqūgōngyuán",
        wordChips = listOf("漂亮的:piàoliangde", "经过几年:Jīngguòjǐnián", "变成了:biànchéngle", "空地:kòngdì", "改造这片:gǎizàozhèpiàn", "社区公园:shèqūgōngyuán"),
        correctAnswer = "经过几年,改造这片,空地,变成了,漂亮的,社区公园",
        illustrationRes = 0,
        audioToSpeak = "经过几年改造这片空地变成了漂亮的社区公园。"
    ),
    Exercise(
        id = "u52_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Harap cadangkan dokumen penting ke cloud agar tidak hilang jika komputer rusak.",
        targetHanzi = "请把重要 文件备份到 云盘免得 电脑 故障时 丢失",
        targetPinyin = "Qǐngbǎzhòngyào wénjiànbèifèndào yúnpánmiǎnde diànnǎo gùzhàngshí diūshī",
        wordChips = listOf("云盘免得:yúnpánmiǎnde", "故障时:gùzhàngshí", "文件备份到:wénjiànbèifèndào", "请把重要:Qǐngbǎzhòngyào", "电脑:diànnǎo", "丢失:diūshī"),
        correctAnswer = "请把重要,文件备份到,云盘免得,电脑,故障时,丢失",
        audioToSpeak = "请把重要文件备份到云盘免得电脑故障时丢失。"
    )
)
