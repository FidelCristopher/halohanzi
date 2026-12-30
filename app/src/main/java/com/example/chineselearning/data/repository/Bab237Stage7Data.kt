package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 237 - Stage 7: Kura-Kura & Tenggelam
 * Kosakata: 乌龟 (wūguī), 淹没 (yānmò)
 */

val bab237Stage7Part1Exercises = listOf(
    Exercise(
        id = "u237_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "池塘边有两只小乌龟在晒太阳",
        targetPinyin = "Chítáng biān yǒu liǎngzhī xiǎo wūguī zài shàitàiyáng",
        targetTranslation = "Di tepi kolam ada dua ekor kura-kura kecil sedang berjemur.",
        dialogueSpeakerText = "暴雨过后河水淹没了低洼的路面",
        dialogueSpeakerPinyin = "Bàoyǔ guòhòu héshuǐ yānmò le dīwā de lùmiàn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("乌龟:wūguī", "晒太阳:shàitàiyáng", "池塘:Chítáng", "两只:liǎngzhī", "在:zài", "小:xiǎo", "有:yǒu", "边:biān"),
        correctAnswer = "池塘,边,有,两只,小,乌龟,在,晒太阳",
        audioToSpeak = "池塘边有两只小乌龟在晒太阳。"
    ),
    Exercise(
        id = "u237_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "暴雨过后河水淹没了低洼的路面",
        targetPinyin = "Bàoyǔ guòhòu héshuǐ yānmò le dīwā de lùmiàn",
        targetTranslation = "Setelah hujan deras, air sungai merendam permukaan jalan yang rendah.",
        dialogueSpeakerText = "池塘边有两只小乌龟在晒太阳",
        dialogueSpeakerPinyin = "Chítáng biān yǒu liǎngzhī xiǎo wūguī zài shàitàiyáng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("河水:héshuǐ", "路面:lùmiàn", "暴雨:Bàoyǔ", "过后:guòhòu", "低洼:dīwā", "淹没:yānmò", "了:le", "的:de"),
        correctAnswer = "暴雨,过后,河水,淹没,了,低洼,的,路面",
        audioToSpeak = "暴雨过后河水淹没了低洼的路面。"
    ),
    Exercise(
        id = "u237_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "池塘边有两只小乌龟在晒太阳",
        targetPinyin = "Chítáng biān yǒu liǎngzhī xiǎo wūguī zài shàitàiyáng",
        targetTranslation = "Di tepi kolam ada dua ekor kura-kura kecil sedang berjemur.",
        sentenceWithBlank = "____ 边 有 两只 小 乌龟 在 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("池塘:Chítáng", "晒太阳:shàitàiyáng", "乌龟:wūguī", "两只:liǎngzhī"),
        correctAnswer = "池塘,晒太阳",
        audioToSpeak = "池塘边有两只小乌龟在晒太阳。"
    ),
    Exercise(
        id = "u237_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "暴雨过后河水淹没了低洼的路面",
        targetPinyin = "Bàoyǔ guòhòu héshuǐ yānmò le dīwā de lùmiàn",
        targetTranslation = "Setelah hujan deras, air sungai merendam permukaan jalan yang rendah.",
        sentenceWithBlank = "____ 过后 河水 淹没 了 低洼 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("暴雨:Bàoyǔ", "路面:lùmiàn", "河水:héshuǐ", "过后:guòhòu"),
        correctAnswer = "暴雨,路面",
        audioToSpeak = "暴雨过后河水淹没了低洼的路面。"
    ),
    Exercise(
        id = "u237_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乌龟",
        targetPinyin = "wūguī",
        targetTranslation = "kura-kura",
        correctAnswer = "kura-kura",
        audioToSpeak = "乌龟",
        pictureOptions = listOf(
            PictureOption("u237_s7_p1_p1_1", "kura-kura", "", R.drawable.art_nature_turtle, true),
            PictureOption("u237_s7_p1_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u237_s7_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u237_s7_p1_p1_2", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u237_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "淹没",
        targetPinyin = "yānmò",
        targetTranslation = "menenggelamkan / merendam",
        correctAnswer = "menenggelamkan / merendam",
        audioToSpeak = "淹没",
        pictureOptions = listOf(
            PictureOption("u237_s7_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u237_s7_p1_p2_1", "menenggelamkan / merendam", "", R.drawable.art_mod_wrong, true),
            PictureOption("u237_s7_p1_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u237_s7_p1_p2_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u237_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集团",
        targetPinyin = "jítuán",
        targetTranslation = "grup perusahaan / korporasi",
        correctAnswer = "grup perusahaan / korporasi",
        audioToSpeak = "集团",
        pictureOptions = listOf(
            PictureOption("u237_s7_p1_q3_pc1_opt4", "grup perusahaan / korporasi", "", R.drawable.art_work_office, true),
            PictureOption("u237_s7_p1_q3_pc1_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u237_s7_p1_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u237_s7_p1_q3_pc1_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u237_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合并",
        targetPinyin = "hébìng",
        targetTranslation = "menggabungkan / merger",
        correctAnswer = "menggabungkan / merger",
        audioToSpeak = "合并",
        pictureOptions = listOf(
            PictureOption("u237_s7_p1_q3_pc2_opt4", "menggabungkan / merger", "", R.drawable.art_biz_merger, true),
            PictureOption("u237_s7_p1_q3_pc2_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u237_s7_p1_q3_pc2_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u237_s7_p1_q3_pc2_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u237_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u237_s7_p1_q3_1", "乌龟", "wūguī", "kura-kura"),
            MatchPairItem("u237_s7_p1_q3_2", "淹没", "yānmò", "menenggelamkan / merendam"),
            MatchPairItem("u237_s7_p1_q3_3", "集团", "jítuán", "grup perusahaan / korporasi"),
            MatchPairItem("u237_s7_p1_q3_4", "合并", "hébìng", "menggabungkan / merger")
        )
    ),
    Exercise(
        id = "u237_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kura-kura",
        sentenceWithBlank = "乌龟 (________)",
        targetHanzi = "乌龟",
        targetPinyin = "wūguī",
        correctAnswer = "wugui",
        keyboardKeys = listOf("w", "u", "g", "i", "a", "e", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "乌龟"
    ),
    Exercise(
        id = "u237_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menenggelamkan / merendam",
        sentenceWithBlank = "淹没 (________)",
        targetHanzi = "淹没",
        targetPinyin = "yānmò",
        correctAnswer = "yanmo",
        keyboardKeys = listOf("y", "a", "n", "m", "o", "e", "i", "u", "b", "d", "g", "h"),
        audioToSpeak = "淹没"
    ),
    Exercise(
        id = "u237_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "池塘 边 有 两只 小 乌龟 在 晒太阳",
        targetPinyin = "Chítáng biān yǒu liǎngzhī xiǎo wūguī zài shàitàiyáng",
        targetTranslation = "Di tepi kolam ada dua ekor kura-kura kecil sedang berjemur.",
        options = listOf(
            "Di tepi kolam ada dua ekor kura-kura kecil sedang berjemur.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di tepi kolam ada dua ekor kura-kura kecil sedang berjemur.",
        audioToSpeak = "池塘边有两只小乌龟在晒太阳。"
    ),
    Exercise(
        id = "u237_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "暴雨 过后 河水 淹没 了 低洼 的 路面",
        targetPinyin = "Bàoyǔ guòhòu héshuǐ yānmò le dīwā de lùmiàn",
        targetTranslation = "Setelah hujan deras, air sungai merendam permukaan jalan yang rendah.",
        options = listOf(
            "Setelah hujan deras, air sungai merendam permukaan jalan yang rendah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah hujan deras, air sungai merendam permukaan jalan yang rendah.",
        audioToSpeak = "暴雨过后河水淹没了低洼的路面。"
    ),
    Exercise(
        id = "u237_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "池塘 边 有 两只 小 乌龟 在 晒太阳",
        targetPinyin = "Chítáng biān yǒu liǎngzhī xiǎo wūguī zài shàitàiyáng",
        targetTranslation = "Di tepi kolam ada dua ekor kura-kura kecil sedang berjemur.",
        sentenceWithBlank = "Di tepi kolam ada dua ekor ________ kecil sedang berjemur.",
        options = listOf("kura-kura", "menggabungkan", "mengelola", "grup perusahaan"),
        correctAnswer = "kura-kura",
        audioToSpeak = "池塘边有两只小乌龟在晒太阳。"
    ),
    Exercise(
        id = "u237_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di tepi kolam ada dua ekor kura-kura kecil sedang berjemur.",
        targetHanzi = "池塘 边 有 两只 小 乌龟 在 晒太阳",
        targetPinyin = "Chítáng biān yǒu liǎngzhī xiǎo wūguī zài shàitàiyáng",
        wordChips = listOf("乌龟:wūguī", "晒太阳:shàitàiyáng", "池塘:Chítáng", "两只:liǎngzhī", "在:zài", "小:xiǎo", "有:yǒu", "边:biān"),
        correctAnswer = "池塘,边,有,两只,小,乌龟,在,晒太阳",
        illustrationRes = 0,
        audioToSpeak = "池塘边有两只小乌龟在晒太阳。"
    ),
    Exercise(
        id = "u237_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Setelah hujan deras, air sungai merendam permukaan jalan yang rendah.",
        targetHanzi = "暴雨 过后 河水 淹没 了 低洼 的 路面",
        targetPinyin = "Bàoyǔ guòhòu héshuǐ yānmò le dīwā de lùmiàn",
        wordChips = listOf("河水:héshuǐ", "路面:lùmiàn", "暴雨:Bàoyǔ", "过后:guòhòu", "低洼:dīwā", "淹没:yānmò", "了:le", "的:de"),
        correctAnswer = "暴雨,过后,河水,淹没,了,低洼,的,路面",
        audioToSpeak = "暴雨过后河水淹没了低洼的路面。"
    )
)

val bab237Stage7Part2Exercises = listOf(
    Exercise(
        id = "u237_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "乌龟",
        targetPinyin = "wūguī",
        targetTranslation = "kura-kura",
        correctAnswer = "kura-kura",
        audioToSpeak = "乌龟",
        pictureOptions = listOf(
            PictureOption("u237_s7_p2_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u237_s7_p2_p1_1", "kura-kura", "", R.drawable.art_nature_turtle, true),
            PictureOption("u237_s7_p2_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u237_s7_p2_p1_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u237_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "淹没",
        targetPinyin = "yānmò",
        targetTranslation = "menenggelamkan / merendam",
        correctAnswer = "menenggelamkan / merendam",
        audioToSpeak = "淹没",
        pictureOptions = listOf(
            PictureOption("u237_s7_p2_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u237_s7_p2_p2_1", "menenggelamkan / merendam", "", R.drawable.art_mod_wrong, true),
            PictureOption("u237_s7_p2_p2_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u237_s7_p2_p2_2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u237_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "集团",
        targetPinyin = "jítuán",
        targetTranslation = "grup perusahaan / korporasi",
        correctAnswer = "grup perusahaan / korporasi",
        audioToSpeak = "集团",
        pictureOptions = listOf(
            PictureOption("u237_s7_p2_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u237_s7_p2_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u237_s7_p2_q3_pc1_opt1", "grup perusahaan / korporasi", "", R.drawable.art_work_office, true),
            PictureOption("u237_s7_p2_q3_pc1_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u237_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "合并",
        targetPinyin = "hébìng",
        targetTranslation = "menggabungkan / merger",
        correctAnswer = "menggabungkan / merger",
        audioToSpeak = "合并",
        pictureOptions = listOf(
            PictureOption("u237_s7_p2_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u237_s7_p2_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u237_s7_p2_q3_pc2_opt2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u237_s7_p2_q3_pc2_opt1", "menggabungkan / merger", "", R.drawable.art_biz_merger, true)
        )
    ),
    Exercise(
        id = "u237_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u237_s7_p2_q3_1", "乌龟", "wūguī", "kura-kura"),
            MatchPairItem("u237_s7_p2_q3_2", "淹没", "yānmò", "menenggelamkan / merendam"),
            MatchPairItem("u237_s7_p2_q3_3", "集团", "jítuán", "grup perusahaan / korporasi"),
            MatchPairItem("u237_s7_p2_q3_4", "合并", "hébìng", "menggabungkan / merger")
        )
    ),
    Exercise(
        id = "u237_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kura-kura",
        sentenceWithBlank = "乌龟 (________)",
        targetHanzi = "乌龟",
        targetPinyin = "wūguī",
        correctAnswer = "wugui",
        keyboardKeys = listOf("w", "u", "g", "i", "a", "e", "o", "b", "d", "h", "j", "l"),
        audioToSpeak = "乌龟"
    ),
    Exercise(
        id = "u237_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menenggelamkan / merendam",
        sentenceWithBlank = "淹没 (________)",
        targetHanzi = "淹没",
        targetPinyin = "yānmò",
        correctAnswer = "yanmo",
        keyboardKeys = listOf("y", "a", "n", "m", "o", "e", "i", "u", "b", "d", "g", "h"),
        audioToSpeak = "淹没"
    ),
    Exercise(
        id = "u237_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "热烈的 掌声 淹没 了 主持人 的 声音",
        targetPinyin = "Rèliède zhǎngshēng yānmò le zhǔchírén de shēngyīn",
        targetTranslation = "Tepuk tangan meriah menenggelamkan suara pembawa acara.",
        options = listOf(
            "Tepuk tangan meriah menenggelamkan suara pembawa acara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tepuk tangan meriah menenggelamkan suara pembawa acara.",
        audioToSpeak = "热烈的掌声淹没了主持人的声音。"
    ),
    Exercise(
        id = "u237_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然 乌龟 爬得慢 但 它 一直 没 放弃",
        targetPinyin = "Suīrán wūguī pádemàn dàn tā yìzhí méi fàngqì",
        targetTranslation = "Meskipun kura-kura merangkak pelan, ia tidak pernah menyerah.",
        options = listOf(
            "Meskipun kura-kura merangkak pelan, ia tidak pernah menyerah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Meskipun kura-kura merangkak pelan, ia tidak pernah menyerah.",
        audioToSpeak = "虽然乌龟爬得慢但它一直没放弃。"
    ),
    Exercise(
        id = "u237_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "热烈的 掌声 淹没 了 主持人 的 声音",
        targetPinyin = "Rèliède zhǎngshēng yānmò le zhǔchírén de shēngyīn",
        targetTranslation = "Tepuk tangan meriah menenggelamkan suara pembawa acara.",
        sentenceWithBlank = "Arti dari 「乌龟」 adalah ________.",
        options = listOf("mengelola", "menggabungkan", "grup perusahaan", "kura-kura"),
        correctAnswer = "kura-kura",
        audioToSpeak = "热烈的掌声淹没了主持人的声音。"
    ),
    Exercise(
        id = "u237_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tepuk tangan meriah menenggelamkan suara pembawa acara.",
        targetHanzi = "热烈的 掌声 淹没 了 主持人 的 声音",
        targetPinyin = "Rèliède zhǎngshēng yānmò le zhǔchírén de shēngyīn",
        wordChips = listOf("声音:shēngyīn", "了:le", "热烈的:Rèliède", "掌声:zhǎngshēng", "的:de", "主持人:zhǔchírén", "淹没:yānmò"),
        correctAnswer = "热烈的,掌声,淹没,了,主持人,的,声音",
        illustrationRes = 0,
        audioToSpeak = "热烈的掌声淹没了主持人的声音。"
    ),
    Exercise(
        id = "u237_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Meskipun kura-kura merangkak pelan, ia tidak pernah menyerah.",
        targetHanzi = "虽然 乌龟 爬得慢 但 它 一直 没 放弃",
        targetPinyin = "Suīrán wūguī pádemàn dàn tā yìzhí méi fàngqì",
        wordChips = listOf("虽然:Suīrán", "爬得慢:pádemàn", "但:dàn", "它:tā", "没:méi", "乌龟:wūguī", "放弃:fàngqì", "一直:yìzhí"),
        correctAnswer = "虽然,乌龟,爬得慢,但,它,一直,没,放弃",
        audioToSpeak = "虽然乌龟爬得慢但它一直没放弃。"
    )
)
