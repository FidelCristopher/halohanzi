package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 54 - Stage 1: Wajib Mutlak, Seharusnya & Sepatutnya
 * Kosakata: 必须 (bìxū), 应该 (yīnggāi), 该 (gāi)
 */

val bab54Stage1Part1Exercises = listOf(
    Exercise(
        id = "u54_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "开车必须系好安全带",
        targetPinyin = "Kāichē bìxū jì hǎo ānquándài",
        targetTranslation = "Menyetir wajib mengenakan sabuk pengaman dengan baik.",
        dialogueSpeakerText = "时间不早了我们该走了",
        dialogueSpeakerPinyin = "Shíjiān bùzǎole wǒmen gāizǒu le",
        dialogueBlankIsFirst = true,
        wordChips = listOf("开车:Kāichē", "必须:bìxū", "安全带:ānquándài", "好:hǎo", "系:jì"),
        correctAnswer = "开车,必须,系,好,安全带",
        audioToSpeak = "开车必须系好安全带。"
    ),
    Exercise(
        id = "u54_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "时间不早了我们该走了",
        targetPinyin = "Shíjiān bùzǎole wǒmen gāizǒu le",
        targetTranslation = "Waktu sudah tidak pagi lagi, kita seharusnya berangkat.",
        dialogueSpeakerText = "开车必须系好安全带",
        dialogueSpeakerPinyin = "Kāichē bìxū jì hǎo ānquándài",
        dialogueBlankIsFirst = false,
        wordChips = listOf("该走:gāizǒu", "时间:Shíjiān", "了:le", "我们:wǒmen", "不早了:bùzǎole"),
        correctAnswer = "时间,不早了,我们,该走,了",
        audioToSpeak = "时间不早了我们该走了。"
    ),
    Exercise(
        id = "u54_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "开车必须系好安全带",
        targetPinyin = "Kāichē bìxū jì hǎo ānquándài",
        targetTranslation = "Menyetir wajib mengenakan sabuk pengaman dengan baik.",
        sentenceWithBlank = "____ 必须 系 好 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("开车:Kāichē", "安全带:ānquándài", "必须:bìxū", "好:hǎo"),
        correctAnswer = "开车,安全带",
        audioToSpeak = "开车必须系好安全带。"
    ),
    Exercise(
        id = "u54_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "时间不早了我们该走了",
        targetPinyin = "Shíjiān bùzǎole wǒmen gāizǒu le",
        targetTranslation = "Waktu sudah tidak pagi lagi, kita seharusnya berangkat.",
        sentenceWithBlank = "____ 不早了 我们 该走 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("时间:Shíjiān", "了:le", "该走:gāizǒu", "我们:wǒmen"),
        correctAnswer = "时间,了",
        audioToSpeak = "时间不早了我们该走了。"
    ),
    Exercise(
        id = "u54_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必须",
        targetPinyin = "bìxū",
        targetTranslation = "harus / wajib mutlak",
        correctAnswer = "harus / wajib mutlak",
        audioToSpeak = "必须",
        pictureOptions = listOf(
            PictureOption("u54_s1_p1_p1_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u54_s1_p1_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u54_s1_p1_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u54_s1_p1_p1_1", "harus / wajib mutlak", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u54_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应该",
        targetPinyin = "yīnggāi",
        targetTranslation = "seharusnya",
        correctAnswer = "seharusnya",
        audioToSpeak = "应该",
        pictureOptions = listOf(
            PictureOption("u54_s1_p1_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u54_s1_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u54_s1_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u54_s1_p1_p2_1", "seharusnya", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u54_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "该",
        targetPinyin = "gāi",
        targetTranslation = "sepatutnya / giliran",
        correctAnswer = "sepatutnya / giliran",
        audioToSpeak = "该",
        pictureOptions = listOf(
            PictureOption("u54_s1_p1_q3_pc1_opt3", "sepatutnya / giliran", "", R.drawable.art_cloth_shoes, true),
            PictureOption("u54_s1_p1_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u54_s1_p1_q3_pc1_opt2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u54_s1_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u54_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得",
        targetPinyin = "děi",
        targetTranslation = "harus / mesti",
        correctAnswer = "harus / mesti",
        audioToSpeak = "得",
        pictureOptions = listOf(
            PictureOption("u54_s1_p1_q3_pc2_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u54_s1_p1_q3_pc2_opt3", "harus / mesti", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u54_s1_p1_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u54_s1_p1_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u54_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s1_p1_q3_1", "必须", "bìxū", "harus / wajib mutlak"),
            MatchPairItem("u54_s1_p1_q3_2", "应该", "yīnggāi", "seharusnya"),
            MatchPairItem("u54_s1_p1_q3_3", "该", "gāi", "sepatutnya / giliran"),
            MatchPairItem("u54_s1_p1_q3_4", "得", "děi", "harus / mesti")
        )
    ),
    Exercise(
        id = "u54_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "harus / wajib mutlak",
        sentenceWithBlank = "必须 (________)",
        targetHanzi = "必须",
        targetPinyin = "bìxū",
        correctAnswer = "bixu",
        keyboardKeys = listOf("b", "i", "x", "u", "a", "e", "o", "d", "g", "h", "j", "l"),
        audioToSpeak = "必须"
    ),
    Exercise(
        id = "u54_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seharusnya",
        sentenceWithBlank = "应该 (________)",
        targetHanzi = "应该",
        targetPinyin = "yīnggāi",
        correctAnswer = "yinggai",
        keyboardKeys = listOf("y", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "应该"
    ),
    Exercise(
        id = "u54_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "开车 必须 系 好 安全带",
        targetPinyin = "Kāichē bìxū jì hǎo ānquándài",
        targetTranslation = "Menyetir wajib mengenakan sabuk pengaman dengan baik.",
        options = listOf(
            "Menyetir wajib mengenakan sabuk pengaman dengan baik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menyetir wajib mengenakan sabuk pengaman dengan baik.",
        audioToSpeak = "开车必须系好安全带。"
    ),
    Exercise(
        id = "u54_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "时间 不早了 我们 该走 了",
        targetPinyin = "Shíjiān bùzǎole wǒmen gāizǒu le",
        targetTranslation = "Waktu sudah tidak pagi lagi, kita seharusnya berangkat.",
        options = listOf(
            "Waktu sudah tidak pagi lagi, kita seharusnya berangkat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Waktu sudah tidak pagi lagi, kita seharusnya berangkat.",
        audioToSpeak = "时间不早了我们该走了。"
    ),
    Exercise(
        id = "u54_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "开车 必须 系 好 安全带",
        targetPinyin = "Kāichē bìxū jì hǎo ānquándài",
        targetTranslation = "Menyetir wajib mengenakan sabuk pengaman dengan baik.",
        sentenceWithBlank = "Arti dari 「必须」 adalah ________.",
        options = listOf("sepatutnya", "harus", "seharusnya", "tentu saja"),
        correctAnswer = "harus",
        audioToSpeak = "开车必须系好安全带。"
    ),
    Exercise(
        id = "u54_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menyetir wajib mengenakan sabuk pengaman dengan baik.",
        targetHanzi = "开车 必须 系 好 安全带",
        targetPinyin = "Kāichē bìxū jì hǎo ānquándài",
        wordChips = listOf("开车:Kāichē", "必须:bìxū", "安全带:ānquándài", "好:hǎo", "系:jì"),
        correctAnswer = "开车,必须,系,好,安全带",
        illustrationRes = 0,
        audioToSpeak = "开车必须系好安全带。"
    ),
    Exercise(
        id = "u54_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Waktu sudah tidak pagi lagi, kita seharusnya berangkat.",
        targetHanzi = "时间 不早了 我们 该走 了",
        targetPinyin = "Shíjiān bùzǎole wǒmen gāizǒu le",
        wordChips = listOf("该走:gāizǒu", "时间:Shíjiān", "了:le", "我们:wǒmen", "不早了:bùzǎole"),
        correctAnswer = "时间,不早了,我们,该走,了",
        audioToSpeak = "时间不早了我们该走了。"
    )
)

val bab54Stage1Part2Exercises = listOf(
    Exercise(
        id = "u54_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "应该",
        targetPinyin = "yīnggāi",
        targetTranslation = "seharusnya",
        correctAnswer = "seharusnya",
        audioToSpeak = "应该",
        pictureOptions = listOf(
            PictureOption("u54_s1_p2_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u54_s1_p2_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u54_s1_p2_p1_1", "seharusnya", "", R.drawable.art_work_clipboard, true),
            PictureOption("u54_s1_p2_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u54_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "该",
        targetPinyin = "gāi",
        targetTranslation = "sepatutnya / giliran",
        correctAnswer = "sepatutnya / giliran",
        audioToSpeak = "该",
        pictureOptions = listOf(
            PictureOption("u54_s1_p2_p2_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u54_s1_p2_p2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u54_s1_p2_p2_4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u54_s1_p2_p2_1", "sepatutnya / giliran", "", R.drawable.art_cloth_shoes, true)
        )
    ),
    Exercise(
        id = "u54_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "必须",
        targetPinyin = "bìxū",
        targetTranslation = "harus / wajib mutlak",
        correctAnswer = "harus / wajib mutlak",
        audioToSpeak = "必须",
        pictureOptions = listOf(
            PictureOption("u54_s1_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u54_s1_p2_q3_pc1_opt4", "harus / wajib mutlak", "", R.drawable.art_two_friends, true),
            PictureOption("u54_s1_p2_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u54_s1_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u54_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "得",
        targetPinyin = "děi",
        targetTranslation = "harus / mesti",
        correctAnswer = "harus / mesti",
        audioToSpeak = "得",
        pictureOptions = listOf(
            PictureOption("u54_s1_p2_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u54_s1_p2_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u54_s1_p2_q3_pc2_opt3", "harus / mesti", "", R.drawable.art_gram_speedometer, true),
            PictureOption("u54_s1_p2_q3_pc2_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u54_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u54_s1_p2_q3_1", "应该", "yīnggāi", "seharusnya"),
            MatchPairItem("u54_s1_p2_q3_2", "该", "gāi", "sepatutnya / giliran"),
            MatchPairItem("u54_s1_p2_q3_3", "必须", "bìxū", "harus / wajib mutlak"),
            MatchPairItem("u54_s1_p2_q3_4", "得", "děi", "harus / mesti")
        )
    ),
    Exercise(
        id = "u54_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seharusnya",
        sentenceWithBlank = "应该 (________)",
        targetHanzi = "应该",
        targetPinyin = "yīnggāi",
        correctAnswer = "yinggai",
        keyboardKeys = listOf("y", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "应该"
    ),
    Exercise(
        id = "u54_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepatutnya / giliran",
        sentenceWithBlank = "该 (________)",
        targetHanzi = "该",
        targetPinyin = "gāi",
        correctAnswer = "gai",
        keyboardKeys = listOf("g", "a", "i", "e", "o", "u", "b", "d", "h", "j", "l", "m"),
        audioToSpeak = "该"
    ),
    Exercise(
        id = "u54_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "作为团队 一员我们 应该主动 承担责任 互相配合 支持",
        targetPinyin = "Zuòwéituánduì yìyuánwǒmen yīnggāizhǔdòng chéngdānzérèn hùxiāngpèihé zhīchí",
        targetTranslation = "Sebagai anggota tim kita seharusnya proaktif memikul tanggung jawab dan saling mendukung.",
        options = listOf(
            "Sebagai anggota tim kita seharusnya proaktif memikul tanggung jawab dan saling mendukung.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebagai anggota tim kita seharusnya proaktif memikul tanggung jawab dan saling mendukung.",
        audioToSpeak = "作为团队一员我们应该主动承担责任互相配合支持。"
    ),
    Exercise(
        id = "u54_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "进入实验室 之前所有 人员都 必须严格 遵守安全 操作规范",
        targetPinyin = "Jìnrùshíyànshì zhīqiánsuǒyǒu rényuándōu bìxūyángé zūnshǒuānquán cāozuòguīfàn",
        targetTranslation = "Sebelum masuk laboratorium semua petugas wajib mematuhi aturan keselamatan kerja.",
        options = listOf(
            "Sebelum masuk laboratorium semua petugas wajib mematuhi aturan keselamatan kerja.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sebelum masuk laboratorium semua petugas wajib mematuhi aturan keselamatan kerja.",
        audioToSpeak = "进入实验室之前所有人员都必须严格遵守安全操作规范。"
    ),
    Exercise(
        id = "u54_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "作为团队 一员我们 应该主动 承担责任 互相配合 支持",
        targetPinyin = "Zuòwéituánduì yìyuánwǒmen yīnggāizhǔdòng chéngdānzérèn hùxiāngpèihé zhīchí",
        targetTranslation = "Sebagai anggota tim kita seharusnya proaktif memikul tanggung jawab dan saling mendukung.",
        sentenceWithBlank = "Sebagai anggota tim kita ________ proaktif memikul tanggung jawab dan saling mendukung.",
        options = listOf("sepatutnya", "tentu saja", "seharusnya", "harus"),
        correctAnswer = "seharusnya",
        audioToSpeak = "作为团队一员我们应该主动承担责任互相配合支持。"
    ),
    Exercise(
        id = "u54_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebagai anggota tim kita seharusnya proaktif memikul tanggung jawab dan saling mendukung.",
        targetHanzi = "作为团队 一员我们 应该主动 承担责任 互相配合 支持",
        targetPinyin = "Zuòwéituánduì yìyuánwǒmen yīnggāizhǔdòng chéngdānzérèn hùxiāngpèihé zhīchí",
        wordChips = listOf("承担责任:chéngdānzérèn", "应该主动:yīnggāizhǔdòng", "互相配合:hùxiāngpèihé", "作为团队:Zuòwéituánduì", "支持:zhīchí", "一员我们:yìyuánwǒmen"),
        correctAnswer = "作为团队,一员我们,应该主动,承担责任,互相配合,支持",
        illustrationRes = 0,
        audioToSpeak = "作为团队一员我们应该主动承担责任互相配合支持。"
    ),
    Exercise(
        id = "u54_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Sebelum masuk laboratorium semua petugas wajib mematuhi aturan keselamatan kerja.",
        targetHanzi = "进入实验室 之前所有 人员都 必须严格 遵守安全 操作规范",
        targetPinyin = "Jìnrùshíyànshì zhīqiánsuǒyǒu rényuándōu bìxūyángé zūnshǒuānquán cāozuòguīfàn",
        wordChips = listOf("之前所有:zhīqiánsuǒyǒu", "进入实验室:Jìnrùshíyànshì", "必须严格:bìxūyángé", "人员都:rényuándōu", "遵守安全:zūnshǒuānquán", "操作规范:cāozuòguīfàn"),
        correctAnswer = "进入实验室,之前所有,人员都,必须严格,遵守安全,操作规范",
        audioToSpeak = "进入实验室之前所有人员都必须严格遵守安全操作规范。"
    )
)
