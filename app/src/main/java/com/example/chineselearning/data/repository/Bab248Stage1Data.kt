package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 248 - Stage 1: Kebijakan, Resmi & Mekanisme
 * Kosakata: 政策 (zhèngcè), 官方 (guānfāng), 机制 (jīzhì)
 */

val bab248Stage1Part1Exercises = listOf(
    Exercise(
        id = "u248_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "新出台的环保政策受到市民欢迎",
        targetPinyin = "Xīn chūtái de huánbǎo zhèngcè shòudào shìmín huānyíng",
        targetTranslation = "Kebijakan lingkungan yang baru terbit disambut baik warga.",
        dialogueSpeakerText = "具体活动时间请以官方通知为准",
        dialogueSpeakerPinyin = "Jùtǐ huódòng shíjiān qǐng yǐ guānfāng tōngzhī wéizhǔn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("环保:huánbǎo", "新:Xīn", "政策:zhèngcè", "受到:shòudào", "的:de", "欢迎:huānyíng", "市民:shìmín", "出台:chūtái"),
        correctAnswer = "新,出台,的,环保,政策,受到,市民,欢迎",
        audioToSpeak = "新出台的环保政策受到市民欢迎。"
    ),
    Exercise(
        id = "u248_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "具体活动时间请以官方通知为准",
        targetPinyin = "Jùtǐ huódòng shíjiān qǐng yǐ guānfāng tōngzhī wéizhǔn",
        targetTranslation = "Untuk jadwal pasti acara, harap mengacu pada pengumuman resmi.",
        dialogueSpeakerText = "新出台的环保政策受到市民欢迎",
        dialogueSpeakerPinyin = "Xīn chūtái de huánbǎo zhèngcè shòudào shìmín huānyíng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("时间:shíjiān", "为准:wéizhǔn", "活动:huódòng", "官方:guānfāng", "通知:tōngzhī", "请:qǐng", "以:yǐ", "具体:Jùtǐ"),
        correctAnswer = "具体,活动,时间,请,以,官方,通知,为准",
        audioToSpeak = "具体活动时间请以官方通知为准。"
    ),
    Exercise(
        id = "u248_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "新出台的环保政策受到市民欢迎",
        targetPinyin = "Xīn chūtái de huánbǎo zhèngcè shòudào shìmín huānyíng",
        targetTranslation = "Kebijakan lingkungan yang baru terbit disambut baik warga.",
        sentenceWithBlank = "____ 出台 的 环保 政策 受到 市民 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("新:Xīn", "欢迎:huānyíng", "环保:huánbǎo", "政策:zhèngcè"),
        correctAnswer = "新,欢迎",
        audioToSpeak = "新出台的环保政策受到市民欢迎。"
    ),
    Exercise(
        id = "u248_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "具体活动时间请以官方通知为准",
        targetPinyin = "Jùtǐ huódòng shíjiān qǐng yǐ guānfāng tōngzhī wéizhǔn",
        targetTranslation = "Untuk jadwal pasti acara, harap mengacu pada pengumuman resmi.",
        sentenceWithBlank = "____ 活动 时间 请 以 官方 通知 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("具体:Jùtǐ", "为准:wéizhǔn", "时间:shíjiān", "活动:huódòng"),
        correctAnswer = "具体,为准",
        audioToSpeak = "具体活动时间请以官方通知为准。"
    ),
    Exercise(
        id = "u248_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "政策",
        targetPinyin = "zhèngcè",
        targetTranslation = "kebijakan",
        correctAnswer = "kebijakan",
        audioToSpeak = "政策",
        pictureOptions = listOf(
            PictureOption("u248_s1_p1_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u248_s1_p1_p1_1", "kebijakan", "", R.drawable.art_law_court, true),
            PictureOption("u248_s1_p1_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u248_s1_p1_p1_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u248_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "官方",
        targetPinyin = "guānfāng",
        targetTranslation = "resmi (pemerintah/lembaga)",
        correctAnswer = "resmi (pemerintah/lembaga)",
        audioToSpeak = "官方",
        pictureOptions = listOf(
            PictureOption("u248_s1_p1_p2_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u248_s1_p1_p2_4", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u248_s1_p1_p2_1", "resmi (pemerintah/lembaga)", "", R.drawable.art_law_court, true),
            PictureOption("u248_s1_p1_p2_3", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u248_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机制",
        targetPinyin = "jīzhì",
        targetTranslation = "mekanisme / sistem",
        correctAnswer = "mekanisme / sistem",
        audioToSpeak = "机制",
        pictureOptions = listOf(
            PictureOption("u248_s1_p1_q3_pc1_opt1", "mekanisme / sistem", "", R.drawable.art_law_court, true),
            PictureOption("u248_s1_p1_q3_pc1_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u248_s1_p1_q3_pc1_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u248_s1_p1_q3_pc1_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u248_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "官",
        targetPinyin = "guān",
        targetTranslation = "pejabat",
        correctAnswer = "pejabat",
        audioToSpeak = "官",
        pictureOptions = listOf(
            PictureOption("u248_s1_p1_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u248_s1_p1_q3_pc2_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u248_s1_p1_q3_pc2_opt3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u248_s1_p1_q3_pc2_opt1", "pejabat", "", R.drawable.art_work_gentleman, true)
        )
    ),
    Exercise(
        id = "u248_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u248_s1_p1_q3_1", "政策", "zhèngcè", "kebijakan"),
            MatchPairItem("u248_s1_p1_q3_2", "官方", "guānfāng", "resmi (pemerintah/lembaga)"),
            MatchPairItem("u248_s1_p1_q3_3", "机制", "jīzhì", "mekanisme / sistem"),
            MatchPairItem("u248_s1_p1_q3_4", "官", "guān", "pejabat")
        )
    ),
    Exercise(
        id = "u248_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kebijakan",
        sentenceWithBlank = "政策 (________)",
        targetHanzi = "政策",
        targetPinyin = "zhèngcè",
        correctAnswer = "zhengce",
        keyboardKeys = listOf("z", "h", "e", "n", "g", "c", "a", "i", "o", "u", "b", "d"),
        audioToSpeak = "政策"
    ),
    Exercise(
        id = "u248_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "resmi (pemerintah/lembaga)",
        sentenceWithBlank = "官方 (________)",
        targetHanzi = "官方",
        targetPinyin = "guānfāng",
        correctAnswer = "guanfang",
        keyboardKeys = listOf("g", "u", "a", "n", "f", "e", "i", "o", "b", "d", "h", "j"),
        audioToSpeak = "官方"
    ),
    Exercise(
        id = "u248_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "新 出台 的 环保 政策 受到 市民 欢迎",
        targetPinyin = "Xīn chūtái de huánbǎo zhèngcè shòudào shìmín huānyíng",
        targetTranslation = "Kebijakan lingkungan yang baru terbit disambut baik warga.",
        options = listOf(
            "Kebijakan lingkungan yang baru terbit disambut baik warga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kebijakan lingkungan yang baru terbit disambut baik warga.",
        audioToSpeak = "新出台的环保政策受到市民欢迎。"
    ),
    Exercise(
        id = "u248_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "具体 活动 时间 请 以 官方 通知 为准",
        targetPinyin = "Jùtǐ huódòng shíjiān qǐng yǐ guānfāng tōngzhī wéizhǔn",
        targetTranslation = "Untuk jadwal pasti acara, harap mengacu pada pengumuman resmi.",
        options = listOf(
            "Untuk jadwal pasti acara, harap mengacu pada pengumuman resmi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Untuk jadwal pasti acara, harap mengacu pada pengumuman resmi.",
        audioToSpeak = "具体活动时间请以官方通知为准。"
    ),
    Exercise(
        id = "u248_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "新 出台 的 环保 政策 受到 市民 欢迎",
        targetPinyin = "Xīn chūtái de huánbǎo zhèngcè shòudào shìmín huānyíng",
        targetTranslation = "Kebijakan lingkungan yang baru terbit disambut baik warga.",
        sentenceWithBlank = "________ lingkungan yang baru terbit disambut baik warga.",
        options = listOf("mekanisme", "kebijakan", "pejabat", "resmi (pemerintah"),
        correctAnswer = "kebijakan",
        audioToSpeak = "新出台的环保政策受到市民欢迎。"
    ),
    Exercise(
        id = "u248_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kebijakan lingkungan yang baru terbit disambut baik warga.",
        targetHanzi = "新 出台 的 环保 政策 受到 市民 欢迎",
        targetPinyin = "Xīn chūtái de huánbǎo zhèngcè shòudào shìmín huānyíng",
        wordChips = listOf("环保:huánbǎo", "新:Xīn", "政策:zhèngcè", "受到:shòudào", "的:de", "欢迎:huānyíng", "市民:shìmín", "出台:chūtái"),
        correctAnswer = "新,出台,的,环保,政策,受到,市民,欢迎",
        illustrationRes = 0,
        audioToSpeak = "新出台的环保政策受到市民欢迎。"
    ),
    Exercise(
        id = "u248_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Untuk jadwal pasti acara, harap mengacu pada pengumuman resmi.",
        targetHanzi = "具体 活动 时间 请 以 官方 通知 为准",
        targetPinyin = "Jùtǐ huódòng shíjiān qǐng yǐ guānfāng tōngzhī wéizhǔn",
        wordChips = listOf("时间:shíjiān", "为准:wéizhǔn", "活动:huódòng", "官方:guānfāng", "通知:tōngzhī", "请:qǐng", "以:yǐ", "具体:Jùtǐ"),
        correctAnswer = "具体,活动,时间,请,以,官方,通知,为准",
        audioToSpeak = "具体活动时间请以官方通知为准。"
    )
)

val bab248Stage1Part2Exercises = listOf(
    Exercise(
        id = "u248_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "官方",
        targetPinyin = "guānfāng",
        targetTranslation = "resmi (pemerintah/lembaga)",
        correctAnswer = "resmi (pemerintah/lembaga)",
        audioToSpeak = "官方",
        pictureOptions = listOf(
            PictureOption("u248_s1_p2_p1_2", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u248_s1_p2_p1_3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u248_s1_p2_p1_4", "tomat", "", R.drawable.art_food_tomato, false),
            PictureOption("u248_s1_p2_p1_1", "resmi (pemerintah/lembaga)", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u248_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机制",
        targetPinyin = "jīzhì",
        targetTranslation = "mekanisme / sistem",
        correctAnswer = "mekanisme / sistem",
        audioToSpeak = "机制",
        pictureOptions = listOf(
            PictureOption("u248_s1_p2_p2_1", "mekanisme / sistem", "", R.drawable.art_law_court, true),
            PictureOption("u248_s1_p2_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u248_s1_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u248_s1_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u248_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "政策",
        targetPinyin = "zhèngcè",
        targetTranslation = "kebijakan",
        correctAnswer = "kebijakan",
        audioToSpeak = "政策",
        pictureOptions = listOf(
            PictureOption("u248_s1_p2_q3_pc1_opt2", "kebijakan", "", R.drawable.art_law_court, true),
            PictureOption("u248_s1_p2_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u248_s1_p2_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u248_s1_p2_q3_pc1_opt4", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u248_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "官",
        targetPinyin = "guān",
        targetTranslation = "pejabat",
        correctAnswer = "pejabat",
        audioToSpeak = "官",
        pictureOptions = listOf(
            PictureOption("u248_s1_p2_q3_pc2_opt2", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u248_s1_p2_q3_pc2_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u248_s1_p2_q3_pc2_opt3", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u248_s1_p2_q3_pc2_opt1", "pejabat", "", R.drawable.art_work_gentleman, true)
        )
    ),
    Exercise(
        id = "u248_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u248_s1_p2_q3_1", "官方", "guānfāng", "resmi (pemerintah/lembaga)"),
            MatchPairItem("u248_s1_p2_q3_2", "机制", "jīzhì", "mekanisme / sistem"),
            MatchPairItem("u248_s1_p2_q3_3", "政策", "zhèngcè", "kebijakan"),
            MatchPairItem("u248_s1_p2_q3_4", "官", "guān", "pejabat")
        )
    ),
    Exercise(
        id = "u248_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "resmi (pemerintah/lembaga)",
        sentenceWithBlank = "官方 (________)",
        targetHanzi = "官方",
        targetPinyin = "guānfāng",
        correctAnswer = "guanfang",
        keyboardKeys = listOf("g", "u", "a", "n", "f", "e", "i", "o", "b", "d", "h", "j"),
        audioToSpeak = "官方"
    ),
    Exercise(
        id = "u248_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mekanisme / sistem",
        sentenceWithBlank = "机制 (________)",
        targetHanzi = "机制",
        targetPinyin = "jīzhì",
        correctAnswer = "jizhi",
        keyboardKeys = listOf("j", "i", "z", "h", "a", "e", "o", "u", "b", "d", "g", "l"),
        audioToSpeak = "机制"
    ),
    Exercise(
        id = "u248_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "良好的 奖励 机制 能 激发 员工 热情",
        targetPinyin = "Liánghǎode jiǎnglì jīzhì néng jīfā yuángōng rèqíng",
        targetTranslation = "Mekanisme penghargaan yang baik dapat memacu semangat karyawan.",
        options = listOf(
            "Mekanisme penghargaan yang baik dapat memacu semangat karyawan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mekanisme penghargaan yang baik dapat memacu semangat karyawan.",
        audioToSpeak = "良好的奖励机制能激发员工热情。"
    ),
    Exercise(
        id = "u248_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大家 可以 在 官方 网站 下载 报名表",
        targetPinyin = "Dàjiā kěyǐ zài guānfāng wǎngzhàn xiàzǎi bàomíngbiǎo",
        targetTranslation = "Semua orang dapat mengunduh formulir pendaftaran di situs resmi.",
        options = listOf(
            "Semua orang dapat mengunduh formulir pendaftaran di situs resmi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Semua orang dapat mengunduh formulir pendaftaran di situs resmi.",
        audioToSpeak = "大家可以在官方网站下载报名表。"
    ),
    Exercise(
        id = "u248_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "良好的 奖励 机制 能 激发 员工 热情",
        targetPinyin = "Liánghǎode jiǎnglì jīzhì néng jīfā yuángōng rèqíng",
        targetTranslation = "Mekanisme penghargaan yang baik dapat memacu semangat karyawan.",
        sentenceWithBlank = "Arti dari 「官方」 adalah ________.",
        options = listOf("pejabat", "mekanisme", "kebijakan", "resmi (pemerintah"),
        correctAnswer = "resmi (pemerintah",
        audioToSpeak = "良好的奖励机制能激发员工热情。"
    ),
    Exercise(
        id = "u248_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mekanisme penghargaan yang baik dapat memacu semangat karyawan.",
        targetHanzi = "良好的 奖励 机制 能 激发 员工 热情",
        targetPinyin = "Liánghǎode jiǎnglì jīzhì néng jīfā yuángōng rèqíng",
        wordChips = listOf("能:néng", "良好的:Liánghǎode", "机制:jīzhì", "员工:yuángōng", "激发:jīfā", "奖励:jiǎnglì", "热情:rèqíng"),
        correctAnswer = "良好的,奖励,机制,能,激发,员工,热情",
        illustrationRes = 0,
        audioToSpeak = "良好的奖励机制能激发员工热情。"
    ),
    Exercise(
        id = "u248_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Semua orang dapat mengunduh formulir pendaftaran di situs resmi.",
        targetHanzi = "大家 可以 在 官方 网站 下载 报名表",
        targetPinyin = "Dàjiā kěyǐ zài guānfāng wǎngzhàn xiàzǎi bàomíngbiǎo",
        wordChips = listOf("网站:wǎngzhàn", "报名表:bàomíngbiǎo", "下载:xiàzǎi", "可以:kěyǐ", "大家:Dàjiā", "官方:guānfāng", "在:zài"),
        correctAnswer = "大家,可以,在,官方,网站,下载,报名表",
        audioToSpeak = "大家可以在官方网站下载报名表。"
    )
)
