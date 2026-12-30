package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 33 - Stage 1: Kemeja, Mantel & Atasan
 * Kosakata: 衬衫 (chènshān), 大衣 (dàyī), 上衣 (shàngyī)
 */

val bab33Stage1Part1Exercises = listOf(
    Exercise(
        id = "u33_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这件白衬衫很精神",
        targetPinyin = "Zhèjiàn bái chènshān hěn jīngshen",
        targetTranslation = "Kemeja putih ini kelihatan sangat rapi.",
        dialogueSpeakerText = "冬天穿大衣很暖和",
        dialogueSpeakerPinyin = "Dōngtiān chuān dàyī hěn nuǎnhuo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "精神:jīngshen", "白:bái", "这件:Zhèjiàn", "衬衫:chènshān"),
        correctAnswer = "这件,白,衬衫,很,精神",
        audioToSpeak = "这件白衬衫很精神。"
    ),
    Exercise(
        id = "u33_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "冬天穿大衣很暖和",
        targetPinyin = "Dōngtiān chuān dàyī hěn nuǎnhuo",
        targetTranslation = "Musim dingin memakai mantel sangat hangat.",
        dialogueSpeakerText = "这件白衬衫很精神",
        dialogueSpeakerPinyin = "Zhèjiàn bái chènshān hěn jīngshen",
        dialogueBlankIsFirst = false,
        wordChips = listOf("冬天:Dōngtiān", "暖和:nuǎnhuo", "大衣:dàyī", "穿:chuān", "很:hěn"),
        correctAnswer = "冬天,穿,大衣,很,暖和",
        audioToSpeak = "冬天穿大衣很暖和。"
    ),
    Exercise(
        id = "u33_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这件白衬衫很精神",
        targetPinyin = "Zhèjiàn bái chènshān hěn jīngshen",
        targetTranslation = "Kemeja putih ini kelihatan sangat rapi.",
        sentenceWithBlank = "____ 白 衬衫 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这件:Zhèjiàn", "精神:jīngshen", "很:hěn", "白:bái"),
        correctAnswer = "这件,精神",
        audioToSpeak = "这件白衬衫很精神。"
    ),
    Exercise(
        id = "u33_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "冬天穿大衣很暖和",
        targetPinyin = "Dōngtiān chuān dàyī hěn nuǎnhuo",
        targetTranslation = "Musim dingin memakai mantel sangat hangat.",
        sentenceWithBlank = "____ 穿 大衣 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("冬天:Dōngtiān", "暖和:nuǎnhuo", "大衣:dàyī", "穿:chuān"),
        correctAnswer = "冬天,暖和",
        audioToSpeak = "冬天穿大衣很暖和。"
    ),
    Exercise(
        id = "u33_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衬衫",
        targetPinyin = "chènshān",
        targetTranslation = "kemeja",
        correctAnswer = "kemeja",
        audioToSpeak = "衬衫",
        pictureOptions = listOf(
            PictureOption("u33_s1_p1_p1_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u33_s1_p1_p1_4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u33_s1_p1_p1_1", "kemeja", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u33_s1_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false)
        )
    ),
    Exercise(
        id = "u33_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大衣",
        targetPinyin = "dàyī",
        targetTranslation = "mantel panjang",
        correctAnswer = "mantel panjang",
        audioToSpeak = "大衣",
        pictureOptions = listOf(
            PictureOption("u33_s1_p1_p2_4", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u33_s1_p1_p2_1", "mantel panjang", "", R.drawable.art_cloth_coat, true),
            PictureOption("u33_s1_p1_p2_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u33_s1_p1_p2_2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u33_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上衣",
        targetPinyin = "shàngyī",
        targetTranslation = "baju atasan",
        correctAnswer = "baju atasan",
        audioToSpeak = "上衣",
        pictureOptions = listOf(
            PictureOption("u33_s1_p1_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u33_s1_p1_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u33_s1_p1_q3_pc1_opt3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u33_s1_p1_q3_pc1_opt1", "baju atasan", "", R.drawable.art_cloth_coat, true)
        )
    ),
    Exercise(
        id = "u33_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "短",
        targetPinyin = "duǎn",
        targetTranslation = "pendek (ukuran/waktu)",
        correctAnswer = "pendek (ukuran/waktu)",
        audioToSpeak = "短",
        pictureOptions = listOf(
            PictureOption("u33_s1_p1_q3_pc2_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u33_s1_p1_q3_pc2_opt2", "pendek (ukuran/waktu)", "", R.drawable.art_body_height, true),
            PictureOption("u33_s1_p1_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u33_s1_p1_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u33_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s1_p1_q3_1", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u33_s1_p1_q3_2", "大衣", "dàyī", "mantel panjang"),
            MatchPairItem("u33_s1_p1_q3_3", "上衣", "shàngyī", "baju atasan"),
            MatchPairItem("u33_s1_p1_q3_4", "短", "duǎn", "pendek (ukuran/waktu)")
        )
    ),
    Exercise(
        id = "u33_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kemeja",
        sentenceWithBlank = "衬衫 (________)",
        targetHanzi = "衬衫",
        targetPinyin = "chènshān",
        correctAnswer = "chenshan",
        keyboardKeys = listOf("c", "h", "e", "n", "s", "a", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "衬衫"
    ),
    Exercise(
        id = "u33_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mantel panjang",
        sentenceWithBlank = "大衣 (________)",
        targetHanzi = "大衣",
        targetPinyin = "dàyī",
        correctAnswer = "dayi",
        keyboardKeys = listOf("d", "a", "y", "i", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "大衣"
    ),
    Exercise(
        id = "u33_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这件 白 衬衫 很 精神",
        targetPinyin = "Zhèjiàn bái chènshān hěn jīngshen",
        targetTranslation = "Kemeja putih ini kelihatan sangat rapi.",
        options = listOf(
            "Kemeja putih ini kelihatan sangat rapi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kemeja putih ini kelihatan sangat rapi.",
        audioToSpeak = "这件白衬衫很精神。"
    ),
    Exercise(
        id = "u33_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冬天 穿 大衣 很 暖和",
        targetPinyin = "Dōngtiān chuān dàyī hěn nuǎnhuo",
        targetTranslation = "Musim dingin memakai mantel sangat hangat.",
        options = listOf(
            "Musim dingin memakai mantel sangat hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim dingin memakai mantel sangat hangat.",
        audioToSpeak = "冬天穿大衣很暖和。"
    ),
    Exercise(
        id = "u33_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这件 白 衬衫 很 精神",
        targetPinyin = "Zhèjiàn bái chènshān hěn jīngshen",
        targetTranslation = "Kemeja putih ini kelihatan sangat rapi.",
        sentenceWithBlank = "________ putih ini kelihatan sangat rapi.",
        options = listOf("pendek (ukuran", "baju atasan", "kemeja", "mantel panjang"),
        correctAnswer = "kemeja",
        audioToSpeak = "这件白衬衫很精神。"
    ),
    Exercise(
        id = "u33_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemeja putih ini kelihatan sangat rapi.",
        targetHanzi = "这件 白 衬衫 很 精神",
        targetPinyin = "Zhèjiàn bái chènshān hěn jīngshen",
        wordChips = listOf("很:hěn", "精神:jīngshen", "白:bái", "这件:Zhèjiàn", "衬衫:chènshān"),
        correctAnswer = "这件,白,衬衫,很,精神",
        illustrationRes = 0,
        audioToSpeak = "这件白衬衫很精神。"
    ),
    Exercise(
        id = "u33_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Musim dingin memakai mantel sangat hangat.",
        targetHanzi = "冬天 穿 大衣 很 暖和",
        targetPinyin = "Dōngtiān chuān dàyī hěn nuǎnhuo",
        wordChips = listOf("冬天:Dōngtiān", "暖和:nuǎnhuo", "大衣:dàyī", "穿:chuān", "很:hěn"),
        correctAnswer = "冬天,穿,大衣,很,暖和",
        audioToSpeak = "冬天穿大衣很暖和。"
    )
)

val bab33Stage1Part2Exercises = listOf(
    Exercise(
        id = "u33_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "大衣",
        targetPinyin = "dàyī",
        targetTranslation = "mantel panjang",
        correctAnswer = "mantel panjang",
        audioToSpeak = "大衣",
        pictureOptions = listOf(
            PictureOption("u33_s1_p2_p1_1", "mantel panjang", "", R.drawable.art_cloth_coat, true),
            PictureOption("u33_s1_p2_p1_3", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u33_s1_p2_p1_4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u33_s1_p2_p1_2", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u33_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上衣",
        targetPinyin = "shàngyī",
        targetTranslation = "baju atasan",
        correctAnswer = "baju atasan",
        audioToSpeak = "上衣",
        pictureOptions = listOf(
            PictureOption("u33_s1_p2_p2_1", "baju atasan", "", R.drawable.art_cloth_coat, true),
            PictureOption("u33_s1_p2_p2_4", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u33_s1_p2_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u33_s1_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u33_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "衬衫",
        targetPinyin = "chènshān",
        targetTranslation = "kemeja",
        correctAnswer = "kemeja",
        audioToSpeak = "衬衫",
        pictureOptions = listOf(
            PictureOption("u33_s1_p2_q3_pc1_opt1", "kemeja", "", R.drawable.art_cloth_shirt, true),
            PictureOption("u33_s1_p2_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u33_s1_p2_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u33_s1_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u33_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "短",
        targetPinyin = "duǎn",
        targetTranslation = "pendek (ukuran/waktu)",
        correctAnswer = "pendek (ukuran/waktu)",
        audioToSpeak = "短",
        pictureOptions = listOf(
            PictureOption("u33_s1_p2_q3_pc2_opt2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u33_s1_p2_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u33_s1_p2_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u33_s1_p2_q3_pc2_opt3", "pendek (ukuran/waktu)", "", R.drawable.art_body_height, true)
        )
    ),
    Exercise(
        id = "u33_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s1_p2_q3_1", "大衣", "dàyī", "mantel panjang"),
            MatchPairItem("u33_s1_p2_q3_2", "上衣", "shàngyī", "baju atasan"),
            MatchPairItem("u33_s1_p2_q3_3", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u33_s1_p2_q3_4", "短", "duǎn", "pendek (ukuran/waktu)")
        )
    ),
    Exercise(
        id = "u33_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mantel panjang",
        sentenceWithBlank = "大衣 (________)",
        targetHanzi = "大衣",
        targetPinyin = "dàyī",
        correctAnswer = "dayi",
        keyboardKeys = listOf("d", "a", "y", "i", "e", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "大衣"
    ),
    Exercise(
        id = "u33_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "baju atasan",
        sentenceWithBlank = "上衣 (________)",
        targetHanzi = "上衣",
        targetPinyin = "shàngyī",
        correctAnswer = "shangyi",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "y", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "上衣"
    ),
    Exercise(
        id = "u33_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "面试时穿 一件 整洁的 衬衫 显得很 专业",
        targetPinyin = "Miànshìshíchuān yíjiàn zhěngjiéde chènshān xiǎndehěn zhuānyè",
        targetTranslation = "Saat wawancara memakai kemeja rapi terlihat sangat profesional.",
        options = listOf(
            "Saat wawancara memakai kemeja rapi terlihat sangat profesional.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat wawancara memakai kemeja rapi terlihat sangat profesional.",
        audioToSpeak = "面试时穿一件整洁的衬衫显得很专业。"
    ),
    Exercise(
        id = "u33_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这件 浅蓝色 上衣配白 裤子 非常 清爽",
        targetPinyin = "Zhèjiàn qiǎnlánsè shàngyīpèibái kùzi fēicháng qīngshuǎng",
        targetTranslation = "Atasan biru muda ini dipadukan celana putih tampak sangat segar.",
        options = listOf(
            "Atasan biru muda ini dipadukan celana putih tampak sangat segar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Atasan biru muda ini dipadukan celana putih tampak sangat segar.",
        audioToSpeak = "这件浅蓝色上衣配白裤子非常清爽。"
    ),
    Exercise(
        id = "u33_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "面试时穿 一件 整洁的 衬衫 显得很 专业",
        targetPinyin = "Miànshìshíchuān yíjiàn zhěngjiéde chènshān xiǎndehěn zhuānyè",
        targetTranslation = "Saat wawancara memakai kemeja rapi terlihat sangat profesional.",
        sentenceWithBlank = "Arti dari 「大衣」 adalah ________.",
        options = listOf("baju atasan", "kemeja", "pendek (ukuran", "mantel panjang"),
        correctAnswer = "mantel panjang",
        audioToSpeak = "面试时穿一件整洁的衬衫显得很专业。"
    ),
    Exercise(
        id = "u33_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat wawancara memakai kemeja rapi terlihat sangat profesional.",
        targetHanzi = "面试时穿 一件 整洁的 衬衫 显得很 专业",
        targetPinyin = "Miànshìshíchuān yíjiàn zhěngjiéde chènshān xiǎndehěn zhuānyè",
        wordChips = listOf("一件:yíjiàn", "显得很:xiǎndehěn", "专业:zhuānyè", "整洁的:zhěngjiéde", "面试时穿:Miànshìshíchuān", "衬衫:chènshān"),
        correctAnswer = "面试时穿,一件,整洁的,衬衫,显得很,专业",
        illustrationRes = 0,
        audioToSpeak = "面试时穿一件整洁的衬衫显得很专业。"
    ),
    Exercise(
        id = "u33_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Atasan biru muda ini dipadukan celana putih tampak sangat segar.",
        targetHanzi = "这件 浅蓝色 上衣配白 裤子 非常 清爽",
        targetPinyin = "Zhèjiàn qiǎnlánsè shàngyīpèibái kùzi fēicháng qīngshuǎng",
        wordChips = listOf("裤子:kùzi", "浅蓝色:qiǎnlánsè", "清爽:qīngshuǎng", "这件:Zhèjiàn", "上衣配白:shàngyīpèibái", "非常:fēicháng"),
        correctAnswer = "这件,浅蓝色,上衣配白,裤子,非常,清爽",
        audioToSpeak = "这件浅蓝色上衣配白裤子非常清爽。"
    )
)
