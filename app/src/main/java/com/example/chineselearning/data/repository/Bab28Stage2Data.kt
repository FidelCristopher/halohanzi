package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 28 - Stage 2: Partikel Komplemen & Keterangan
 * Kosakata: 得 (de), 地 (de)
 */

val bab28Stage2Part1Exercises = listOf(
    Exercise(
        id = "u28_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你中文说得真好",
        targetPinyin = "Nǐ Zhōngwén shuōde zhēn hǎo",
        targetTranslation = "Bahasa Mandarinmu fasih sekali.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("说得:shuōde", "你:Nǐ", "好:hǎo", "真:zhēn", "中文:Zhōngwén"),
        correctAnswer = "你,中文,说得,真,好",
        audioToSpeak = "你中文说得真好。"
    ),
    Exercise(
        id = "u28_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "他认真地记笔记",
        targetPinyin = "Tā rènzhēn de jì bǐjì",
        targetTranslation = "Dia mencatat dengan tekun.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("认真:rènzhēn", "记:jì", "笔记:bǐjì", "他:Tā", "地:de"),
        correctAnswer = "他,认真,地,记,笔记",
        audioToSpeak = "他认真地记笔记。"
    ),
    Exercise(
        id = "u28_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你中文说得真好",
        targetPinyin = "Nǐ Zhōngwén shuōde zhēn hǎo",
        targetTranslation = "Bahasa Mandarinmu fasih sekali.",
        sentenceWithBlank = "____ 中文 说得 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "好:hǎo", "说得:shuōde", "真:zhēn"),
        correctAnswer = "你,好",
        audioToSpeak = "你中文说得真好。"
    ),
    Exercise(
        id = "u28_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "他认真地记笔记",
        targetPinyin = "Tā rènzhēn de jì bǐjì",
        targetTranslation = "Dia mencatat dengan tekun.",
        sentenceWithBlank = "____ 认真 地 记 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("他:Tā", "笔记:bǐjì", "认真:rènzhēn", "记:jì"),
        correctAnswer = "他,笔记",
        audioToSpeak = "他认真地记笔记。"
    ),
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
            PictureOption("u28_s2_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u28_s2_p1_p1_1", "partikel derajat/komplemen", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u28_s2_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u28_s2_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false)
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
            PictureOption("u28_s2_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u28_s2_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u28_s2_p1_p2_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u28_s2_p1_p2_1", "partikel keterangan (-ly)", "", R.drawable.art_city_village, true)
        )
    ),
    Exercise(
        id = "u28_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比",
        targetPinyin = "bǐ",
        targetTranslation = "dibandingkan dengan",
        correctAnswer = "dibandingkan dengan",
        audioToSpeak = "比",
        pictureOptions = listOf(
            PictureOption("u28_s2_p1_q3_pc1_opt3", "dibandingkan dengan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u28_s2_p1_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u28_s2_p1_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u28_s2_p1_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u28_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最",
        targetPinyin = "zuì",
        targetTranslation = "paling",
        correctAnswer = "paling",
        audioToSpeak = "最",
        pictureOptions = listOf(
            PictureOption("u28_s2_p1_q3_pc2_opt2", "paling", "", R.drawable.art_tour_travel, true),
            PictureOption("u28_s2_p1_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u28_s2_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u28_s2_p1_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false)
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
        sentenceWithBlank = "Arti dari 「得」 adalah ________.",
        options = listOf("paling", "partikel keterangan (-ly)", "partikel derajat", "dibandingkan dengan"),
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
        wordChips = listOf("说得:shuōde", "你:Nǐ", "好:hǎo", "真:zhēn", "中文:Zhōngwén"),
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
        wordChips = listOf("认真:rènzhēn", "记:jì", "笔记:bǐjì", "他:Tā", "地:de"),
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
            PictureOption("u28_s2_p2_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u28_s2_p2_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u28_s2_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false)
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
            PictureOption("u28_s2_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u28_s2_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u28_s2_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u28_s2_p2_p2_1", "partikel keterangan (-ly)", "", R.drawable.art_city_village, true)
        )
    ),
    Exercise(
        id = "u28_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "比",
        targetPinyin = "bǐ",
        targetTranslation = "dibandingkan dengan",
        correctAnswer = "dibandingkan dengan",
        audioToSpeak = "比",
        pictureOptions = listOf(
            PictureOption("u28_s2_p2_q3_pc1_opt1", "dibandingkan dengan", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u28_s2_p2_q3_pc1_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u28_s2_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u28_s2_p2_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u28_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "最",
        targetPinyin = "zuì",
        targetTranslation = "paling",
        correctAnswer = "paling",
        audioToSpeak = "最",
        pictureOptions = listOf(
            PictureOption("u28_s2_p2_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u28_s2_p2_q3_pc2_opt3", "paling", "", R.drawable.art_tour_travel, true),
            PictureOption("u28_s2_p2_q3_pc2_opt1", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u28_s2_p2_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false)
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
        sentenceWithBlank = "Arti dari 「得」 adalah ________.",
        options = listOf("partikel derajat", "partikel keterangan (-ly)", "paling", "dibandingkan dengan"),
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
        wordChips = listOf("香得:xiāngde", "让人:ràngrén", "炒饭:chǎofàn", "流口水:liúkǒushuǐ", "鸡蛋:jīdàn", "妈妈炒的:Māmachǎode"),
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
        wordChips = listOf("走进:zǒujìn", "高高兴兴:gāogāoxìngxìng", "校园:xiàoyuán", "了:le", "地:de", "孩子们:Háizimen"),
        correctAnswer = "孩子们,高高兴兴,地,走进,了,校园",
        audioToSpeak = "孩子们高高兴兴地走进了校园。"
    )
)
