package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 269 - Stage 2: Seketika, Sekejap & Berturut-turut
 * Kosakata: 顿时 (dùnshí), 瞬间 (shùnjiān), 接连 (jiēlián)
 */

val bab269Stage2Part1Exercises = listOf(
    Exercise(
        id = "u269_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "听到录取消息全家人顿时欢呼起来",
        targetPinyin = "Tīngdào lùqǔ xiāoxi quánjiārén dùnshí huānhū qǐlái",
        targetTranslation = "Mendengar kabar diterima, sekeluarga seketika bersorak gembira.",
        dialogueSpeakerText = "摄影师抓拍了烟花绽放的精彩瞬间",
        dialogueSpeakerPinyin = "Shèyǐngshī zhuāpāi le yānhuā zhànfàng de jīngcǎi shùnjiān",
        dialogueBlankIsFirst = true,
        wordChips = listOf("录取:lùqǔ", "全家人:quánjiārén", "欢呼:huānhū", "顿时:dùnshí", "听到:Tīngdào", "起来:qǐlái", "消息:xiāoxi"),
        correctAnswer = "听到,录取,消息,全家人,顿时,欢呼,起来",
        audioToSpeak = "听到录取消息全家人顿时欢呼起来。"
    ),
    Exercise(
        id = "u269_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "摄影师抓拍了烟花绽放的精彩瞬间",
        targetPinyin = "Shèyǐngshī zhuāpāi le yānhuā zhànfàng de jīngcǎi shùnjiān",
        targetTranslation = "Fotografer menangkap momen indah saat kembang api mekar.",
        dialogueSpeakerText = "听到录取消息全家人顿时欢呼起来",
        dialogueSpeakerPinyin = "Tīngdào lùqǔ xiāoxi quánjiārén dùnshí huānhū qǐlái",
        dialogueBlankIsFirst = false,
        wordChips = listOf("抓拍:zhuāpāi", "烟花:yānhuā", "的:de", "精彩:jīngcǎi", "瞬间:shùnjiān", "了:le", "绽放:zhànfàng", "摄影师:Shèyǐngshī"),
        correctAnswer = "摄影师,抓拍,了,烟花,绽放,的,精彩,瞬间",
        audioToSpeak = "摄影师抓拍了烟花绽放的精彩瞬间。"
    ),
    Exercise(
        id = "u269_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "听到录取消息全家人顿时欢呼起来",
        targetPinyin = "Tīngdào lùqǔ xiāoxi quánjiārén dùnshí huānhū qǐlái",
        targetTranslation = "Mendengar kabar diterima, sekeluarga seketika bersorak gembira.",
        sentenceWithBlank = "____ 录取 消息 全家人 顿时 欢呼 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("听到:Tīngdào", "起来:qǐlái", "录取:lùqǔ", "全家人:quánjiārén"),
        correctAnswer = "听到,起来",
        audioToSpeak = "听到录取消息全家人顿时欢呼起来。"
    ),
    Exercise(
        id = "u269_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "摄影师抓拍了烟花绽放的精彩瞬间",
        targetPinyin = "Shèyǐngshī zhuāpāi le yānhuā zhànfàng de jīngcǎi shùnjiān",
        targetTranslation = "Fotografer menangkap momen indah saat kembang api mekar.",
        sentenceWithBlank = "____ 抓拍 了 烟花 绽放 的 精彩 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("摄影师:Shèyǐngshī", "瞬间:shùnjiān", "抓拍:zhuāpāi", "烟花:yānhuā"),
        correctAnswer = "摄影师,瞬间",
        audioToSpeak = "摄影师抓拍了烟花绽放的精彩瞬间。"
    ),
    Exercise(
        id = "u269_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "顿时",
        targetPinyin = "dùnshí",
        targetTranslation = "seketika / langsung",
        correctAnswer = "seketika / langsung",
        audioToSpeak = "顿时",
        pictureOptions = listOf(
            PictureOption("u269_s2_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u269_s2_p1_p1_1", "seketika / langsung", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u269_s2_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u269_s2_p1_p1_3", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u269_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "瞬间",
        targetPinyin = "shùnjiān",
        targetTranslation = "sekejap / momen singkat",
        correctAnswer = "sekejap / momen singkat",
        audioToSpeak = "瞬间",
        pictureOptions = listOf(
            PictureOption("u269_s2_p1_p2_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u269_s2_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u269_s2_p1_p2_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u269_s2_p1_p2_1", "sekejap / momen singkat", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u269_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当今",
        targetPinyin = "dāngjīn",
        targetTranslation = "masa kini / zaman sekarang",
        correctAnswer = "masa kini / zaman sekarang",
        audioToSpeak = "当今",
        pictureOptions = listOf(
            PictureOption("u269_s2_p1_q3_pc1_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u269_s2_p1_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u269_s2_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u269_s2_p1_q3_pc1_opt2", "masa kini / zaman sekarang", "", R.drawable.art_time_clock, true)
        )
    ),
    Exercise(
        id = "u269_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常年",
        targetPinyin = "chángnián",
        targetTranslation = "sepanjang tahun",
        correctAnswer = "sepanjang tahun",
        audioToSpeak = "常年",
        pictureOptions = listOf(
            PictureOption("u269_s2_p1_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u269_s2_p1_q3_pc2_opt1", "sepanjang tahun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u269_s2_p1_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u269_s2_p1_q3_pc2_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u269_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u269_s2_p1_q3_1", "顿时", "dùnshí", "seketika / langsung"),
            MatchPairItem("u269_s2_p1_q3_2", "瞬间", "shùnjiān", "sekejap / momen singkat"),
            MatchPairItem("u269_s2_p1_q3_3", "当今", "dāngjīn", "masa kini / zaman sekarang"),
            MatchPairItem("u269_s2_p1_q3_4", "常年", "chángnián", "sepanjang tahun")
        )
    ),
    Exercise(
        id = "u269_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seketika / langsung",
        sentenceWithBlank = "顿时 (________)",
        targetHanzi = "顿时",
        targetPinyin = "dùnshí",
        correctAnswer = "dunshi",
        keyboardKeys = listOf("d", "u", "n", "s", "h", "i", "a", "e", "o", "b", "g", "j"),
        audioToSpeak = "顿时"
    ),
    Exercise(
        id = "u269_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sekejap / momen singkat",
        sentenceWithBlank = "瞬间 (________)",
        targetHanzi = "瞬间",
        targetPinyin = "shùnjiān",
        correctAnswer = "shunjian",
        keyboardKeys = listOf("s", "h", "u", "n", "j", "i", "a", "e", "o", "b", "d", "g"),
        audioToSpeak = "瞬间"
    ),
    Exercise(
        id = "u269_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听到 录取 消息 全家人 顿时 欢呼 起来",
        targetPinyin = "Tīngdào lùqǔ xiāoxi quánjiārén dùnshí huānhū qǐlái",
        targetTranslation = "Mendengar kabar diterima, sekeluarga seketika bersorak gembira.",
        options = listOf(
            "Mendengar kabar diterima, sekeluarga seketika bersorak gembira.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mendengar kabar diterima, sekeluarga seketika bersorak gembira.",
        audioToSpeak = "听到录取消息全家人顿时欢呼起来。"
    ),
    Exercise(
        id = "u269_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "摄影师 抓拍 了 烟花 绽放 的 精彩 瞬间",
        targetPinyin = "Shèyǐngshī zhuāpāi le yānhuā zhànfàng de jīngcǎi shùnjiān",
        targetTranslation = "Fotografer menangkap momen indah saat kembang api mekar.",
        options = listOf(
            "Fotografer menangkap momen indah saat kembang api mekar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Fotografer menangkap momen indah saat kembang api mekar.",
        audioToSpeak = "摄影师抓拍了烟花绽放的精彩瞬间。"
    ),
    Exercise(
        id = "u269_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "听到 录取 消息 全家人 顿时 欢呼 起来",
        targetPinyin = "Tīngdào lùqǔ xiāoxi quánjiārén dùnshí huānhū qǐlái",
        targetTranslation = "Mendengar kabar diterima, sekeluarga seketika bersorak gembira.",
        sentenceWithBlank = "Mendengar kabar diterima, sekeluarga ________ bersorak gembira.",
        options = listOf("sepanjang tahun", "berlanjut", "seketika", "masa kini"),
        correctAnswer = "seketika",
        audioToSpeak = "听到录取消息全家人顿时欢呼起来。"
    ),
    Exercise(
        id = "u269_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar kabar diterima, sekeluarga seketika bersorak gembira.",
        targetHanzi = "听到 录取 消息 全家人 顿时 欢呼 起来",
        targetPinyin = "Tīngdào lùqǔ xiāoxi quánjiārén dùnshí huānhū qǐlái",
        wordChips = listOf("录取:lùqǔ", "全家人:quánjiārén", "欢呼:huānhū", "顿时:dùnshí", "听到:Tīngdào", "起来:qǐlái", "消息:xiāoxi"),
        correctAnswer = "听到,录取,消息,全家人,顿时,欢呼,起来",
        illustrationRes = 0,
        audioToSpeak = "听到录取消息全家人顿时欢呼起来。"
    ),
    Exercise(
        id = "u269_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Fotografer menangkap momen indah saat kembang api mekar.",
        targetHanzi = "摄影师 抓拍 了 烟花 绽放 的 精彩 瞬间",
        targetPinyin = "Shèyǐngshī zhuāpāi le yānhuā zhànfàng de jīngcǎi shùnjiān",
        wordChips = listOf("抓拍:zhuāpāi", "烟花:yānhuā", "的:de", "精彩:jīngcǎi", "瞬间:shùnjiān", "了:le", "绽放:zhànfàng", "摄影师:Shèyǐngshī"),
        correctAnswer = "摄影师,抓拍,了,烟花,绽放,的,精彩,瞬间",
        audioToSpeak = "摄影师抓拍了烟花绽放的精彩瞬间。"
    )
)

val bab269Stage2Part2Exercises = listOf(
    Exercise(
        id = "u269_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "瞬间",
        targetPinyin = "shùnjiān",
        targetTranslation = "sekejap / momen singkat",
        correctAnswer = "sekejap / momen singkat",
        audioToSpeak = "瞬间",
        pictureOptions = listOf(
            PictureOption("u269_s2_p2_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u269_s2_p2_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u269_s2_p2_p1_1", "sekejap / momen singkat", "", R.drawable.art_tour_travel, true),
            PictureOption("u269_s2_p2_p1_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u269_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "接连",
        targetPinyin = "jiēlián",
        targetTranslation = "berturut-turut",
        correctAnswer = "berturut-turut",
        audioToSpeak = "接连",
        pictureOptions = listOf(
            PictureOption("u269_s2_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u269_s2_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u269_s2_p2_p2_1", "berturut-turut", "", R.drawable.art_two_friends, true),
            PictureOption("u269_s2_p2_p2_3", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u269_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "当今",
        targetPinyin = "dāngjīn",
        targetTranslation = "masa kini / zaman sekarang",
        correctAnswer = "masa kini / zaman sekarang",
        audioToSpeak = "当今",
        pictureOptions = listOf(
            PictureOption("u269_s2_p2_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u269_s2_p2_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u269_s2_p2_q3_pc1_opt4", "masa kini / zaman sekarang", "", R.drawable.art_time_clock, true),
            PictureOption("u269_s2_p2_q3_pc1_opt3", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u269_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "常年",
        targetPinyin = "chángnián",
        targetTranslation = "sepanjang tahun",
        correctAnswer = "sepanjang tahun",
        audioToSpeak = "常年",
        pictureOptions = listOf(
            PictureOption("u269_s2_p2_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u269_s2_p2_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u269_s2_p2_q3_pc2_opt2", "sepanjang tahun", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u269_s2_p2_q3_pc2_opt4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u269_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u269_s2_p2_q3_1", "瞬间", "shùnjiān", "sekejap / momen singkat"),
            MatchPairItem("u269_s2_p2_q3_2", "接连", "jiēlián", "berturut-turut"),
            MatchPairItem("u269_s2_p2_q3_3", "当今", "dāngjīn", "masa kini / zaman sekarang"),
            MatchPairItem("u269_s2_p2_q3_4", "常年", "chángnián", "sepanjang tahun")
        )
    ),
    Exercise(
        id = "u269_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sekejap / momen singkat",
        sentenceWithBlank = "瞬间 (________)",
        targetHanzi = "瞬间",
        targetPinyin = "shùnjiān",
        correctAnswer = "shunjian",
        keyboardKeys = listOf("s", "h", "u", "n", "j", "i", "a", "e", "o", "b", "d", "g"),
        audioToSpeak = "瞬间"
    ),
    Exercise(
        id = "u269_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berturut-turut",
        sentenceWithBlank = "接连 (________)",
        targetHanzi = "接连",
        targetPinyin = "jiēlián",
        correctAnswer = "jielian",
        keyboardKeys = listOf("j", "i", "e", "l", "a", "n", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "接连"
    ),
    Exercise(
        id = "u269_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "最近 一周 接连 下了 好几天 绵绵 细雨",
        targetPinyin = "Zuìjìn yìzhōu jiēlián xiàle hǎojǐtiān miánmián xìyǔ",
        targetTranslation = "Seminggu terakhir hujan rintik turun berturut-turut beberapa hari.",
        options = listOf(
            "Seminggu terakhir hujan rintik turun berturut-turut beberapa hari.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Seminggu terakhir hujan rintik turun berturut-turut beberapa hari.",
        audioToSpeak = "最近一周接连下了好几天绵绵细雨。"
    ),
    Exercise(
        id = "u269_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "喝了 一杯 热姜茶 身体 顿时 暖和 多了",
        targetPinyin = "Hēle yìbēi rèjiāngchá shēntǐ dùnshí nuǎnhuo duōle",
        targetTranslation = "Minum segelas teh jahe hangat, tubuh seketika terasa jauh lebih hangat.",
        options = listOf(
            "Minum segelas teh jahe hangat, tubuh seketika terasa jauh lebih hangat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Minum segelas teh jahe hangat, tubuh seketika terasa jauh lebih hangat.",
        audioToSpeak = "喝了一杯热姜茶身体顿时暖和多了。"
    ),
    Exercise(
        id = "u269_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "最近 一周 接连 下了 好几天 绵绵 细雨",
        targetPinyin = "Zuìjìn yìzhōu jiēlián xiàle hǎojǐtiān miánmián xìyǔ",
        targetTranslation = "Seminggu terakhir hujan rintik turun berturut-turut beberapa hari.",
        sentenceWithBlank = "Arti dari 「瞬间」 adalah ________.",
        options = listOf("sepanjang tahun", "masa kini", "berlanjut", "sekejap"),
        correctAnswer = "sekejap",
        audioToSpeak = "最近一周接连下了好几天绵绵细雨。"
    ),
    Exercise(
        id = "u269_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seminggu terakhir hujan rintik turun berturut-turut beberapa hari.",
        targetHanzi = "最近 一周 接连 下了 好几天 绵绵 细雨",
        targetPinyin = "Zuìjìn yìzhōu jiēlián xiàle hǎojǐtiān miánmián xìyǔ",
        wordChips = listOf("好几天:hǎojǐtiān", "细雨:xìyǔ", "下了:xiàle", "一周:yìzhōu", "接连:jiēlián", "最近:Zuìjìn", "绵绵:miánmián"),
        correctAnswer = "最近,一周,接连,下了,好几天,绵绵,细雨",
        illustrationRes = 0,
        audioToSpeak = "最近一周接连下了好几天绵绵细雨。"
    ),
    Exercise(
        id = "u269_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Minum segelas teh jahe hangat, tubuh seketika terasa jauh lebih hangat.",
        targetHanzi = "喝了 一杯 热姜茶 身体 顿时 暖和 多了",
        targetPinyin = "Hēle yìbēi rèjiāngchá shēntǐ dùnshí nuǎnhuo duōle",
        wordChips = listOf("一杯:yìbēi", "多了:duōle", "暖和:nuǎnhuo", "顿时:dùnshí", "喝了:Hēle", "热姜茶:rèjiāngchá", "身体:shēntǐ"),
        correctAnswer = "喝了,一杯,热姜茶,身体,顿时,暖和,多了",
        audioToSpeak = "喝了一杯热姜茶身体顿时暖和多了。"
    )
)
