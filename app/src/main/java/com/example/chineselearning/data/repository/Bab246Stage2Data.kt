package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 246 - Stage 2: Hukuman, Sanksi & Pelanggaran
 * Kosakata: 惩罚 (chéngfá), 处罚 (chǔfá), 犯 (fàn)
 */

val bab246Stage2Part1Exercises = listOf(
    Exercise(
        id = "u246_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "惩罚",
        targetPinyin = "chéngfá",
        targetTranslation = "menghukum",
        correctAnswer = "menghukum",
        audioToSpeak = "惩罚",
        pictureOptions = listOf(
            PictureOption("u246_s2_p1_p1_1", "menghukum", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u246_s2_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u246_s2_p1_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u246_s2_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u246_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "处罚",
        targetPinyin = "chǔfá",
        targetTranslation = "memberi sanksi",
        correctAnswer = "memberi sanksi",
        audioToSpeak = "处罚",
        pictureOptions = listOf(
            PictureOption("u246_s2_p1_p2_1", "memberi sanksi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u246_s2_p1_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u246_s2_p1_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u246_s2_p1_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u246_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u246_s2_p1_q3_1", "惩罚", "chéngfá", "menghukum"),
            MatchPairItem("u246_s2_p1_q3_2", "处罚", "chǔfá", "memberi sanksi"),
            MatchPairItem("u246_s2_p1_q3_3", "法定", "fǎdìng", "resmi menurut hukum"),
            MatchPairItem("u246_s2_p1_q3_4", "法规", "fǎguī", "peraturan perundang-undangan")
        )
    ),
    Exercise(
        id = "u246_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menghukum",
        sentenceWithBlank = "惩罚 (________)",
        targetHanzi = "惩罚",
        targetPinyin = "chéngfá",
        correctAnswer = "chengfa",
        keyboardKeys = listOf("c", "h", "e", "n", "g", "f", "a", "i", "o", "u", "b", "d"),
        audioToSpeak = "惩罚"
    ),
    Exercise(
        id = "u246_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memberi sanksi",
        sentenceWithBlank = "处罚 (________)",
        targetHanzi = "处罚",
        targetPinyin = "chǔfá",
        correctAnswer = "chufa",
        keyboardKeys = listOf("c", "h", "u", "f", "a", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "处罚"
    ),
    Exercise(
        id = "u246_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "开车 闯红灯 会 受到 严厉的 交通 处罚",
        targetPinyin = "Kāichē chuǎnghóngdēng huì shòudào yánlìde jiāotōng chǔfá",
        targetTranslation = "Menerobos lampu merah saat menyetir akan mendapat sanksi lalu lintas.",
        options = listOf(
            "Menerobos lampu merah saat menyetir akan mendapat sanksi lalu lintas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Menerobos lampu merah saat menyetir akan mendapat sanksi lalu lintas.",
        audioToSpeak = "开车闯红灯会受到严厉的交通处罚。"
    ),
    Exercise(
        id = "u246_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谁都 难免 犯 错 关键 是 及时 改正",
        targetPinyin = "Shéidōu nánmiǎn fàn cuò guānjiàn shì jíshí gǎizhèng",
        targetTranslation = "Siapa pun tak luput berbuat salah, kuncinya segera memperbaiki.",
        options = listOf(
            "Siapa pun tak luput berbuat salah, kuncinya segera memperbaiki.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Siapa pun tak luput berbuat salah, kuncinya segera memperbaiki.",
        audioToSpeak = "谁都难免犯错关键是及时改正。"
    ),
    Exercise(
        id = "u246_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "开车 闯红灯 会 受到 严厉的 交通 处罚",
        targetPinyin = "Kāichē chuǎnghóngdēng huì shòudào yánlìde jiāotōng chǔfá",
        targetTranslation = "Menerobos lampu merah saat menyetir akan mendapat sanksi lalu lintas.",
        sentenceWithBlank = "Menerobos lampu merah saat menyetir akan mendapat sanksi lalu lintas. (arti 惩罚 = ________)",
        options = listOf("menghukum", "resmi menurut hukum", "peraturan perundang-undangan", "standar"),
        correctAnswer = "menghukum",
        audioToSpeak = "开车闯红灯会受到严厉的交通处罚。"
    ),
    Exercise(
        id = "u246_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menerobos lampu merah saat menyetir akan mendapat sanksi lalu lintas.",
        targetHanzi = "开车 闯红灯 会 受到 严厉的 交通 处罚",
        targetPinyin = "Kāichē chuǎnghóngdēng huì shòudào yánlìde jiāotōng chǔfá",
        wordChips = listOf("开车:Kāichē", "闯红灯:chuǎnghóngdēng", "会:huì", "受到:shòudào", "严厉的:yánlìde", "交通:jiāotōng", "处罚:chǔfá"),
        correctAnswer = "开车,闯红灯,会,受到,严厉的,交通,处罚",
        illustrationRes = 0,
        audioToSpeak = "开车闯红灯会受到严厉的交通处罚。"
    ),
    Exercise(
        id = "u246_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Siapa pun tak luput berbuat salah, kuncinya segera memperbaiki.",
        targetHanzi = "谁都 难免 犯 错 关键 是 及时 改正",
        targetPinyin = "Shéidōu nánmiǎn fàn cuò guānjiàn shì jíshí gǎizhèng",
        wordChips = listOf("谁都:Shéidōu", "难免:nánmiǎn", "犯:fàn", "错:cuò", "关键:guānjiàn", "是:shì", "及时:jíshí", "改正:gǎizhèng"),
        correctAnswer = "谁都,难免,犯,错,关键,是,及时,改正",
        audioToSpeak = "谁都难免犯错关键是及时改正。"
    )
)

val bab246Stage2Part2Exercises = listOf(
    Exercise(
        id = "u246_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "处罚",
        targetPinyin = "chǔfá",
        targetTranslation = "memberi sanksi",
        correctAnswer = "memberi sanksi",
        audioToSpeak = "处罚",
        pictureOptions = listOf(
            PictureOption("u246_s2_p2_p1_1", "memberi sanksi", "", R.drawable.art_edu_study, true),
            PictureOption("u246_s2_p2_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u246_s2_p2_p1_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u246_s2_p2_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u246_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "犯",
        targetPinyin = "fàn",
        targetTranslation = "melakukan kesalahan",
        correctAnswer = "melakukan kesalahan",
        audioToSpeak = "犯",
        pictureOptions = listOf(
            PictureOption("u246_s2_p2_p2_1", "melakukan kesalahan", "", R.drawable.art_tour_travel, true),
            PictureOption("u246_s2_p2_p2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u246_s2_p2_p2_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u246_s2_p2_p2_4", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u246_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u246_s2_p2_q3_1", "处罚", "chǔfá", "memberi sanksi"),
            MatchPairItem("u246_s2_p2_q3_2", "犯", "fàn", "melakukan kesalahan"),
            MatchPairItem("u246_s2_p2_q3_3", "法定", "fǎdìng", "resmi menurut hukum"),
            MatchPairItem("u246_s2_p2_q3_4", "法规", "fǎguī", "peraturan perundang-undangan")
        )
    ),
    Exercise(
        id = "u246_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memberi sanksi",
        sentenceWithBlank = "处罚 (________)",
        targetHanzi = "处罚",
        targetPinyin = "chǔfá",
        correctAnswer = "chufa",
        keyboardKeys = listOf("c", "h", "u", "f", "a", "e", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "处罚"
    ),
    Exercise(
        id = "u246_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melakukan kesalahan",
        sentenceWithBlank = "犯 (________)",
        targetHanzi = "犯",
        targetPinyin = "fàn",
        correctAnswer = "fan",
        keyboardKeys = listOf("f", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "犯"
    ),
    Exercise(
        id = "u246_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "游戏 输了 的人 要 接受 唱歌 的 惩罚",
        targetPinyin = "Yóuxì shūle derén yào jiēshòu chànggē de chéngfá",
        targetTranslation = "Orang yang kalah permainan harus menerima hukuman bernyanyi.",
        options = listOf(
            "Orang yang kalah permainan harus menerima hukuman bernyanyi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Orang yang kalah permainan harus menerima hukuman bernyanyi.",
        audioToSpeak = "游戏输了的人要接受唱歌的惩罚。"
    ),
    Exercise(
        id = "u246_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "以后 千万 别再 犯 同样的 小 错误 了",
        targetPinyin = "Yǐhòu qiānwàn biézài fàn tóngyàngde xiǎo cuòwù le",
        targetTranslation = "Ke depannya jangan sampai mengulangi kesalahan kecil yang sama.",
        options = listOf(
            "Ke depannya jangan sampai mengulangi kesalahan kecil yang sama.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ke depannya jangan sampai mengulangi kesalahan kecil yang sama.",
        audioToSpeak = "以后千万别再犯同样的小错误了。"
    ),
    Exercise(
        id = "u246_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "游戏 输了 的人 要 接受 唱歌 的 惩罚",
        targetPinyin = "Yóuxì shūle derén yào jiēshòu chànggē de chéngfá",
        targetTranslation = "Orang yang kalah permainan harus menerima hukuman bernyanyi.",
        sentenceWithBlank = "Orang yang kalah permainan harus menerima hukuman bernyanyi. (arti 处罚 = ________)",
        options = listOf("memberi sanksi", "resmi menurut hukum", "peraturan perundang-undangan", "standar"),
        correctAnswer = "memberi sanksi",
        audioToSpeak = "游戏输了的人要接受唱歌的惩罚。"
    ),
    Exercise(
        id = "u246_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Orang yang kalah permainan harus menerima hukuman bernyanyi.",
        targetHanzi = "游戏 输了 的人 要 接受 唱歌 的 惩罚",
        targetPinyin = "Yóuxì shūle derén yào jiēshòu chànggē de chéngfá",
        wordChips = listOf("游戏:Yóuxì", "输了:shūle", "的人:derén", "要:yào", "接受:jiēshòu", "唱歌:chànggē", "的:de", "惩罚:chéngfá"),
        correctAnswer = "游戏,输了,的人,要,接受,唱歌,的,惩罚",
        illustrationRes = 0,
        audioToSpeak = "游戏输了的人要接受唱歌的惩罚。"
    ),
    Exercise(
        id = "u246_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ke depannya jangan sampai mengulangi kesalahan kecil yang sama.",
        targetHanzi = "以后 千万 别再 犯 同样的 小 错误 了",
        targetPinyin = "Yǐhòu qiānwàn biézài fàn tóngyàngde xiǎo cuòwù le",
        wordChips = listOf("以后:Yǐhòu", "千万:qiānwàn", "别再:biézài", "犯:fàn", "同样的:tóngyàngde", "小:xiǎo", "错误:cuòwù", "了:le"),
        correctAnswer = "以后,千万,别再,犯,同样的,小,错误,了",
        audioToSpeak = "以后千万别再犯同样的小错误了。"
    )
)
