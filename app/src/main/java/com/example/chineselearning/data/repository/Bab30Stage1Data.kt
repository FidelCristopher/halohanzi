package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 30 - Stage 1: Sepuluh Ribu & Mal
 * Kosakata: 万 (wàn), 商场 (shāngchǎng)
 */

val bab30Stage1Part1Exercises = listOf(
    Exercise(
        id = "u30_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这辆车十万块",
        targetPinyin = "Zhèliàng chē shí wàn kuài",
        targetTranslation = "Mobil ini seratus ribu yuan.",
        dialogueSpeakerText = "周末商场里很热闹",
        dialogueSpeakerPinyin = "Zhōumò shāngchǎng lǐ hěn rènao",
        dialogueBlankIsFirst = true,
        wordChips = listOf("车:chē", "万:wàn", "这辆:Zhèliàng", "块:kuài", "十:shí"),
        correctAnswer = "这辆,车,十,万,块",
        audioToSpeak = "这辆车十万块。"
    ),
    Exercise(
        id = "u30_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末商场里很热闹",
        targetPinyin = "Zhōumò shāngchǎng lǐ hěn rènao",
        targetTranslation = "Akhir pekan di mal sangat ramai.",
        dialogueSpeakerText = "这辆车十万块",
        dialogueSpeakerPinyin = "Zhèliàng chē shí wàn kuài",
        dialogueBlankIsFirst = false,
        wordChips = listOf("周末:Zhōumò", "商场:shāngchǎng", "很:hěn", "热闹:rènao", "里:lǐ"),
        correctAnswer = "周末,商场,里,很,热闹",
        audioToSpeak = "周末商场里很热闹。"
    ),
    Exercise(
        id = "u30_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这辆车十万块",
        targetPinyin = "Zhèliàng chē shí wàn kuài",
        targetTranslation = "Mobil ini seratus ribu yuan.",
        sentenceWithBlank = "____ 车 十 万 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这辆:Zhèliàng", "块:kuài", "车:chē", "万:wàn"),
        correctAnswer = "这辆,块",
        audioToSpeak = "这辆车十万块。"
    ),
    Exercise(
        id = "u30_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末商场里很热闹",
        targetPinyin = "Zhōumò shāngchǎng lǐ hěn rènao",
        targetTranslation = "Akhir pekan di mal sangat ramai.",
        sentenceWithBlank = "____ 商场 里 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "热闹:rènao", "商场:shāngchǎng", "很:hěn"),
        correctAnswer = "周末,热闹",
        audioToSpeak = "周末商场里很热闹。"
    ),
    Exercise(
        id = "u30_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "万",
        targetPinyin = "wàn",
        targetTranslation = "sepuluh ribu",
        correctAnswer = "sepuluh ribu",
        audioToSpeak = "万",
        pictureOptions = listOf(
            PictureOption("u30_s1_p1_p1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u30_s1_p1_p1_1", "sepuluh ribu", "", R.drawable.art_num_digits, true),
            PictureOption("u30_s1_p1_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u30_s1_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u30_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商场",
        targetPinyin = "shāngchǎng",
        targetTranslation = "mal / pusat perbelanjaan",
        correctAnswer = "mal / pusat perbelanjaan",
        audioToSpeak = "商场",
        pictureOptions = listOf(
            PictureOption("u30_s1_p1_p2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u30_s1_p1_p2_1", "mal / pusat perbelanjaan", "", R.drawable.art_pos_in, true),
            PictureOption("u30_s1_p1_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u30_s1_p1_p2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u30_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "周",
        targetPinyin = "zhōu",
        targetTranslation = "pekan / minggu",
        correctAnswer = "pekan / minggu",
        audioToSpeak = "周",
        pictureOptions = listOf(
            PictureOption("u30_s1_p1_q3_pc1_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u30_s1_p1_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u30_s1_p1_q3_pc1_opt1", "pekan / minggu", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u30_s1_p1_q3_pc1_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),
    Exercise(
        id = "u30_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晴",
        targetPinyin = "qíng",
        targetTranslation = "cerah",
        correctAnswer = "cerah",
        audioToSpeak = "晴",
        pictureOptions = listOf(
            PictureOption("u30_s1_p1_q3_pc2_opt3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u30_s1_p1_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, true),
            PictureOption("u30_s1_p1_q3_pc2_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u30_s1_p1_q3_pc2_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),
    Exercise(
        id = "u30_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u30_s1_p1_q3_1", "万", "wàn", "sepuluh ribu"),
            MatchPairItem("u30_s1_p1_q3_2", "商场", "shāngchǎng", "mal / pusat perbelanjaan"),
            MatchPairItem("u30_s1_p1_q3_3", "周", "zhōu", "pekan / minggu"),
            MatchPairItem("u30_s1_p1_q3_4", "晴", "qíng", "cerah")
        )
    ),
    Exercise(
        id = "u30_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepuluh ribu",
        sentenceWithBlank = "万 (________)",
        targetHanzi = "万",
        targetPinyin = "wàn",
        correctAnswer = "wan",
        keyboardKeys = listOf("w", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "万"
    ),
    Exercise(
        id = "u30_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mal / pusat perbelanjaan",
        sentenceWithBlank = "商场 (________)",
        targetHanzi = "商场",
        targetPinyin = "shāngchǎng",
        correctAnswer = "shangchang",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "c", "e", "i", "o", "u", "b", "d"),
        audioToSpeak = "商场"
    ),
    Exercise(
        id = "u30_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这辆 车 十 万 块",
        targetPinyin = "Zhèliàng chē shí wàn kuài",
        targetTranslation = "Mobil ini seratus ribu yuan.",
        options = listOf(
            "Mobil ini seratus ribu yuan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mobil ini seratus ribu yuan.",
        audioToSpeak = "这辆车十万块。"
    ),
    Exercise(
        id = "u30_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 商场 里 很 热闹",
        targetPinyin = "Zhōumò shāngchǎng lǐ hěn rènao",
        targetTranslation = "Akhir pekan di mal sangat ramai.",
        options = listOf(
            "Akhir pekan di mal sangat ramai.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan di mal sangat ramai.",
        audioToSpeak = "周末商场里很热闹。"
    ),
    Exercise(
        id = "u30_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这辆 车 十 万 块",
        targetPinyin = "Zhèliàng chē shí wàn kuài",
        targetTranslation = "Mobil ini seratus ribu yuan.",
        sentenceWithBlank = "Arti dari 「万」 adalah ________.",
        options = listOf("mal", "sepuluh ribu", "cerah", "pekan"),
        correctAnswer = "sepuluh ribu",
        audioToSpeak = "这辆车十万块。"
    ),
    Exercise(
        id = "u30_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mobil ini seratus ribu yuan.",
        targetHanzi = "这辆 车 十 万 块",
        targetPinyin = "Zhèliàng chē shí wàn kuài",
        wordChips = listOf("车:chē", "万:wàn", "这辆:Zhèliàng", "块:kuài", "十:shí"),
        correctAnswer = "这辆,车,十,万,块",
        illustrationRes = 0,
        audioToSpeak = "这辆车十万块。"
    ),
    Exercise(
        id = "u30_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Akhir pekan di mal sangat ramai.",
        targetHanzi = "周末 商场 里 很 热闹",
        targetPinyin = "Zhōumò shāngchǎng lǐ hěn rènao",
        wordChips = listOf("周末:Zhōumò", "商场:shāngchǎng", "很:hěn", "热闹:rènao", "里:lǐ"),
        correctAnswer = "周末,商场,里,很,热闹",
        audioToSpeak = "周末商场里很热闹。"
    )
)

val bab30Stage1Part2Exercises = listOf(
    Exercise(
        id = "u30_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "万",
        targetPinyin = "wàn",
        targetTranslation = "sepuluh ribu",
        correctAnswer = "sepuluh ribu",
        audioToSpeak = "万",
        pictureOptions = listOf(
            PictureOption("u30_s1_p2_p1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u30_s1_p2_p1_1", "sepuluh ribu", "", R.drawable.art_num_digits, true),
            PictureOption("u30_s1_p2_p1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u30_s1_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u30_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "商场",
        targetPinyin = "shāngchǎng",
        targetTranslation = "mal / pusat perbelanjaan",
        correctAnswer = "mal / pusat perbelanjaan",
        audioToSpeak = "商场",
        pictureOptions = listOf(
            PictureOption("u30_s1_p2_p2_1", "mal / pusat perbelanjaan", "", R.drawable.art_pos_in, true),
            PictureOption("u30_s1_p2_p2_4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u30_s1_p2_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u30_s1_p2_p2_2", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u30_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "周",
        targetPinyin = "zhōu",
        targetTranslation = "pekan / minggu",
        correctAnswer = "pekan / minggu",
        audioToSpeak = "周",
        pictureOptions = listOf(
            PictureOption("u30_s1_p2_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u30_s1_p2_q3_pc1_opt4", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u30_s1_p2_q3_pc1_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u30_s1_p2_q3_pc1_opt2", "pekan / minggu", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u30_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晴",
        targetPinyin = "qíng",
        targetTranslation = "cerah",
        correctAnswer = "cerah",
        audioToSpeak = "晴",
        pictureOptions = listOf(
            PictureOption("u30_s1_p2_q3_pc2_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u30_s1_p2_q3_pc2_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u30_s1_p2_q3_pc2_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u30_s1_p2_q3_pc2_opt3", "cerah", "", R.drawable.art_weather_sunny, true)
        )
    ),
    Exercise(
        id = "u30_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u30_s1_p2_q3_1", "万", "wàn", "sepuluh ribu"),
            MatchPairItem("u30_s1_p2_q3_2", "商场", "shāngchǎng", "mal / pusat perbelanjaan"),
            MatchPairItem("u30_s1_p2_q3_3", "周", "zhōu", "pekan / minggu"),
            MatchPairItem("u30_s1_p2_q3_4", "晴", "qíng", "cerah")
        )
    ),
    Exercise(
        id = "u30_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepuluh ribu",
        sentenceWithBlank = "万 (________)",
        targetHanzi = "万",
        targetPinyin = "wàn",
        correctAnswer = "wan",
        keyboardKeys = listOf("w", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "万"
    ),
    Exercise(
        id = "u30_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mal / pusat perbelanjaan",
        sentenceWithBlank = "商场 (________)",
        targetHanzi = "商场",
        targetPinyin = "shāngchǎng",
        correctAnswer = "shangchang",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "c", "e", "i", "o", "u", "b", "d"),
        audioToSpeak = "商场"
    ),
    Exercise(
        id = "u30_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 体育馆 能容纳 三万 名 观众",
        targetPinyin = "Zhèzuò tǐyùguǎn néngróngnà sānwàn míng guānzhòng",
        targetTranslation = "Stadion ini mampu menampung tiga puluh ribu penonton.",
        options = listOf(
            "Stadion ini mampu menampung tiga puluh ribu penonton.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Stadion ini mampu menampung tiga puluh ribu penonton.",
        audioToSpeak = "这座体育馆能容纳三万名观众。"
    ),
    Exercise(
        id = "u30_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新开的 商场 里有 餐厅 和 电影院",
        targetPinyin = "Xīnkāide shāngchǎng lǐyǒu cāntīng hé diànyǐngyuàn",
        targetTranslation = "Di mal yang baru buka ada restoran dan bioskop.",
        options = listOf(
            "Di mal yang baru buka ada restoran dan bioskop.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di mal yang baru buka ada restoran dan bioskop.",
        audioToSpeak = "新开的商场里有餐厅和电影院。"
    ),
    Exercise(
        id = "u30_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这座 体育馆 能容纳 三万 名 观众",
        targetPinyin = "Zhèzuò tǐyùguǎn néngróngnà sānwàn míng guānzhòng",
        targetTranslation = "Stadion ini mampu menampung tiga puluh ribu penonton.",
        sentenceWithBlank = "Arti dari 「万」 adalah ________.",
        options = listOf("cerah", "sepuluh ribu", "mal", "pekan"),
        correctAnswer = "sepuluh ribu",
        audioToSpeak = "这座体育馆能容纳三万名观众。"
    ),
    Exercise(
        id = "u30_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Stadion ini mampu menampung tiga puluh ribu penonton.",
        targetHanzi = "这座 体育馆 能容纳 三万 名 观众",
        targetPinyin = "Zhèzuò tǐyùguǎn néngróngnà sānwàn míng guānzhòng",
        wordChips = listOf("观众:guānzhòng", "体育馆:tǐyùguǎn", "能容纳:néngróngnà", "名:míng", "这座:Zhèzuò", "三万:sānwàn"),
        correctAnswer = "这座,体育馆,能容纳,三万,名,观众",
        illustrationRes = 0,
        audioToSpeak = "这座体育馆能容纳三万名观众。"
    ),
    Exercise(
        id = "u30_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di mal yang baru buka ada restoran dan bioskop.",
        targetHanzi = "新开的 商场 里有 餐厅 和 电影院",
        targetPinyin = "Xīnkāide shāngchǎng lǐyǒu cāntīng hé diànyǐngyuàn",
        wordChips = listOf("新开的:Xīnkāide", "里有:lǐyǒu", "商场:shāngchǎng", "餐厅:cāntīng", "和:hé", "电影院:diànyǐngyuàn"),
        correctAnswer = "新开的,商场,里有,餐厅,和,电影院",
        audioToSpeak = "新开的商场里有餐厅和电影院。"
    )
)
