package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 28 - Stage 2: Partikel Komplemen & Keterangan
 * Kosakata: 得 (de), 地 (de)
 */

val bab28Stage2Part1Exercises = listOf(
    Exercise(
        id = "u28_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得",
        targetPinyin = "de",
        targetTranslation = "partikel derajat/komplemen",
        correctAnswer = "partikel derajat/komplemen",
        audioToSpeak = "得",
        pictureOptions = listOf(
            PictureOption("u28_s2_p1_p1_1", "partikel derajat/komplemen", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u28_s2_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u28_s2_p1_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u28_s2_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u28_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地",
        targetPinyin = "de",
        targetTranslation = "partikel keterangan (-ly)",
        correctAnswer = "partikel keterangan (-ly)",
        audioToSpeak = "地",
        pictureOptions = listOf(
            PictureOption("u28_s2_p1_p2_1", "partikel keterangan (-ly)", "", R.drawable.art_city_village, true),
            PictureOption("u28_s2_p1_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u28_s2_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u28_s2_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u28_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u28_s2_p1_q3_1", "得", "de", "partikel derajat/komplemen"),
            MatchPairItem("u28_s2_p1_q3_2", "地", "de", "partikel keterangan (-ly)"),
            MatchPairItem("u28_s2_p1_q3_3", "比", "bǐ", "dibandingkan dengan"),
            MatchPairItem("u28_s2_p1_q3_4", "最", "zuì", "paling")
        )
    ),
    Exercise(
        id = "u28_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "partikel derajat/komplemen",
        sentenceWithBlank = "得 (________)",
        targetHanzi = "得",
        targetPinyin = "de",
        correctAnswer = "de",
        keyboardKeys = listOf("d", "e", "a", "i", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "得"
    ),
    Exercise(
        id = "u28_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "partikel keterangan (-ly)",
        sentenceWithBlank = "地 (________)",
        targetHanzi = "地",
        targetPinyin = "de",
        correctAnswer = "de",
        keyboardKeys = listOf("d", "e", "a", "i", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "地"
    ),
    Exercise(
        id = "u28_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 中文 说得 真 好",
        targetPinyin = "Nǐ Zhōngwén shuōde zhēn hǎo",
        targetTranslation = "Bahasa Mandarinmu fasih sekali.",
        options = listOf(
            "Bahasa Mandarinmu fasih sekali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Bahasa Mandarinmu fasih sekali.",
        audioToSpeak = "你中文说得真好。"
    ),
    Exercise(
        id = "u28_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 认真 地 记 笔记",
        targetPinyin = "Tā rènzhēn de jì bǐjì",
        targetTranslation = "Dia mencatat dengan tekun.",
        options = listOf(
            "Dia mencatat dengan tekun.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia mencatat dengan tekun.",
        audioToSpeak = "他认真地记笔记。"
    ),
    Exercise(
        id = "u28_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你 中文 说得 真 好",
        targetPinyin = "Nǐ Zhōngwén shuōde zhēn hǎo",
        targetTranslation = "Bahasa Mandarinmu fasih sekali.",
        sentenceWithBlank = "Bahasa Mandarinmu fasih sekali. (arti 得 = ________)",
        options = listOf("partikel derajat", "dibandingkan dengan", "paling", "partikel keterangan (-ly)"),
        correctAnswer = "partikel derajat",
        audioToSpeak = "你中文说得真好。"
    ),
    Exercise(
        id = "u28_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Bahasa Mandarinmu fasih sekali.",
        targetHanzi = "你 中文 说得 真 好",
        targetPinyin = "Nǐ Zhōngwén shuōde zhēn hǎo",
        wordChips = listOf("你:Nǐ", "中文:Zhōngwén", "说得:shuōde", "真:zhēn", "好:hǎo"),
        correctAnswer = "你,中文,说得,真,好",
        illustrationRes = 0,
        audioToSpeak = "你中文说得真好。"
    ),
    Exercise(
        id = "u28_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia mencatat dengan tekun.",
        targetHanzi = "他 认真 地 记 笔记",
        targetPinyin = "Tā rènzhēn de jì bǐjì",
        wordChips = listOf("他:Tā", "认真:rènzhēn", "地:de", "记:jì", "笔记:bǐjì"),
        correctAnswer = "他,认真,地,记,笔记",
        audioToSpeak = "他认真地记笔记。"
    )
)

val bab28Stage2Part2Exercises = listOf(
    Exercise(
        id = "u28_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得",
        targetPinyin = "de",
        targetTranslation = "partikel derajat/komplemen",
        correctAnswer = "partikel derajat/komplemen",
        audioToSpeak = "得",
        pictureOptions = listOf(
            PictureOption("u28_s2_p2_p1_1", "partikel derajat/komplemen", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u28_s2_p2_p1_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u28_s2_p2_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u28_s2_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u28_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地",
        targetPinyin = "de",
        targetTranslation = "partikel keterangan (-ly)",
        correctAnswer = "partikel keterangan (-ly)",
        audioToSpeak = "地",
        pictureOptions = listOf(
            PictureOption("u28_s2_p2_p2_1", "partikel keterangan (-ly)", "", R.drawable.art_city_village, true),
            PictureOption("u28_s2_p2_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u28_s2_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u28_s2_p2_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u28_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u28_s2_p2_q3_1", "得", "de", "partikel derajat/komplemen"),
            MatchPairItem("u28_s2_p2_q3_2", "地", "de", "partikel keterangan (-ly)"),
            MatchPairItem("u28_s2_p2_q3_3", "比", "bǐ", "dibandingkan dengan"),
            MatchPairItem("u28_s2_p2_q3_4", "最", "zuì", "paling")
        )
    ),
    Exercise(
        id = "u28_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "partikel derajat/komplemen",
        sentenceWithBlank = "得 (________)",
        targetHanzi = "得",
        targetPinyin = "de",
        correctAnswer = "de",
        keyboardKeys = listOf("d", "e", "a", "i", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "得"
    ),
    Exercise(
        id = "u28_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "partikel keterangan (-ly)",
        sentenceWithBlank = "地 (________)",
        targetHanzi = "地",
        targetPinyin = "de",
        correctAnswer = "de",
        keyboardKeys = listOf("d", "e", "a", "i", "o", "u", "b", "g", "h", "j", "l", "m"),
        audioToSpeak = "地"
    ),
    Exercise(
        id = "u28_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈炒的 鸡蛋 炒饭 香得 让人 流口水",
        targetPinyin = "Māmachǎode jīdàn chǎofàn xiāngde ràngrén liúkǒushuǐ",
        targetTranslation = "Nasi goreng telur buatan ibu harumnya bikin lapar.",
        options = listOf(
            "Nasi goreng telur buatan ibu harumnya bikin lapar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Nasi goreng telur buatan ibu harumnya bikin lapar.",
        audioToSpeak = "妈妈炒的鸡蛋炒饭香得让人流口水。"
    ),
    Exercise(
        id = "u28_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "孩子们 高高兴兴 地 走进 了 校园",
        targetPinyin = "Háizimen gāogāoxìngxìng de zǒujìn le xiàoyuán",
        targetTranslation = "Anak-anak melangkah masuk ke sekolah dengan gembira.",
        options = listOf(
            "Anak-anak melangkah masuk ke sekolah dengan gembira.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak-anak melangkah masuk ke sekolah dengan gembira.",
        audioToSpeak = "孩子们高高兴兴地走进了校园。"
    ),
    Exercise(
        id = "u28_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "妈妈炒的 鸡蛋 炒饭 香得 让人 流口水",
        targetPinyin = "Māmachǎode jīdàn chǎofàn xiāngde ràngrén liúkǒushuǐ",
        targetTranslation = "Nasi goreng telur buatan ibu harumnya bikin lapar.",
        sentenceWithBlank = "Nasi goreng telur buatan ibu harumnya bikin lapar. (arti 得 = ________)",
        options = listOf("partikel derajat", "dibandingkan dengan", "paling", "partikel keterangan (-ly)"),
        correctAnswer = "partikel derajat",
        audioToSpeak = "妈妈炒的鸡蛋炒饭香得让人流口水。"
    ),
    Exercise(
        id = "u28_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Nasi goreng telur buatan ibu harumnya bikin lapar.",
        targetHanzi = "妈妈炒的 鸡蛋 炒饭 香得 让人 流口水",
        targetPinyin = "Māmachǎode jīdàn chǎofàn xiāngde ràngrén liúkǒushuǐ",
        wordChips = listOf("妈妈炒的:Māmachǎode", "鸡蛋:jīdàn", "炒饭:chǎofàn", "香得:xiāngde", "让人:ràngrén", "流口水:liúkǒushuǐ"),
        correctAnswer = "妈妈炒的,鸡蛋,炒饭,香得,让人,流口水",
        illustrationRes = 0,
        audioToSpeak = "妈妈炒的鸡蛋炒饭香得让人流口水。"
    ),
    Exercise(
        id = "u28_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Anak-anak melangkah masuk ke sekolah dengan gembira.",
        targetHanzi = "孩子们 高高兴兴 地 走进 了 校园",
        targetPinyin = "Háizimen gāogāoxìngxìng de zǒujìn le xiàoyuán",
        wordChips = listOf("孩子们:Háizimen", "高高兴兴:gāogāoxìngxìng", "地:de", "走进:zǒujìn", "了:le", "校园:xiàoyuán"),
        correctAnswer = "孩子们,高高兴兴,地,走进,了,校园",
        audioToSpeak = "孩子们高高兴兴地走进了校园。"
    )
)
