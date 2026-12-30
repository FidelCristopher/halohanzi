package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 257 - Stage 6: Kuota, Keliru & Meledak Viral
 * Kosakata: 名额 (míng'é), 误 (wù), 爆 (bào)
 */

val bab257Stage6Part1Exercises = listOf(
    Exercise(
        id = "u257_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这次免费讲座名额有限请尽快报名",
        targetPinyin = "Zhècì miǎnfèi jiǎngzuò míng'é yǒuxiàn qǐng jǐnkuài bàomíng",
        targetTranslation = "Kuota seminar gratis ini terbatas, silakan segera mendaftar.",
        dialogueSpeakerText = "出门早一点免得路上堵车误了火车",
        dialogueSpeakerPinyin = "Chūmén zǎoyìdiǎn miǎnde lùshàng dǔchē wù le huǒchē",
        dialogueBlankIsFirst = true,
        wordChips = listOf("名额:míng'é", "报名:bàomíng", "请:qǐng", "有限:yǒuxiàn", "讲座:jiǎngzuò", "尽快:jǐnkuài", "这次:Zhècì", "免费:miǎnfèi"),
        correctAnswer = "这次,免费,讲座,名额,有限,请,尽快,报名",
        audioToSpeak = "这次免费讲座名额有限请尽快报名。"
    ),
    Exercise(
        id = "u257_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "出门早一点免得路上堵车误了火车",
        targetPinyin = "Chūmén zǎoyìdiǎn miǎnde lùshàng dǔchē wù le huǒchē",
        targetTranslation = "Berangkatlah lebih awal agar tidak ketinggalan kereta karena macet.",
        dialogueSpeakerText = "这次免费讲座名额有限请尽快报名",
        dialogueSpeakerPinyin = "Zhècì miǎnfèi jiǎngzuò míng'é yǒuxiàn qǐng jǐnkuài bàomíng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("早一点:zǎoyìdiǎn", "免得:miǎnde", "误:wù", "堵车:dǔchē", "出门:Chūmén", "火车:huǒchē", "路上:lùshàng", "了:le"),
        correctAnswer = "出门,早一点,免得,路上,堵车,误,了,火车",
        audioToSpeak = "出门早一点免得路上堵车误了火车。"
    ),
    Exercise(
        id = "u257_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这次免费讲座名额有限请尽快报名",
        targetPinyin = "Zhècì miǎnfèi jiǎngzuò míng'é yǒuxiàn qǐng jǐnkuài bàomíng",
        targetTranslation = "Kuota seminar gratis ini terbatas, silakan segera mendaftar.",
        sentenceWithBlank = "____ 免费 讲座 名额 有限 请 尽快 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这次:Zhècì", "报名:bàomíng", "名额:míng'é", "请:qǐng"),
        correctAnswer = "这次,报名",
        audioToSpeak = "这次免费讲座名额有限请尽快报名。"
    ),
    Exercise(
        id = "u257_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "出门早一点免得路上堵车误了火车",
        targetPinyin = "Chūmén zǎoyìdiǎn miǎnde lùshàng dǔchē wù le huǒchē",
        targetTranslation = "Berangkatlah lebih awal agar tidak ketinggalan kereta karena macet.",
        sentenceWithBlank = "____ 早一点 免得 路上 堵车 误 了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("出门:Chūmén", "火车:huǒchē", "早一点:zǎoyìdiǎn", "免得:miǎnde"),
        correctAnswer = "出门,火车",
        audioToSpeak = "出门早一点免得路上堵车误了火车。"
    ),
    Exercise(
        id = "u257_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "名额",
        targetPinyin = "míng'é",
        targetTranslation = "kuota / jumlah tempat",
        correctAnswer = "kuota / jumlah tempat",
        audioToSpeak = "名额",
        pictureOptions = listOf(
            PictureOption("u257_s6_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u257_s6_p1_p1_1", "kuota / jumlah tempat", "", R.drawable.art_num_digits, true),
            PictureOption("u257_s6_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u257_s6_p1_p1_3", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u257_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "误",
        targetPinyin = "wù",
        targetTranslation = "keliru / ketinggalan",
        correctAnswer = "keliru / ketinggalan",
        audioToSpeak = "误",
        pictureOptions = listOf(
            PictureOption("u257_s6_p1_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u257_s6_p1_p2_3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u257_s6_p1_p2_1", "keliru / ketinggalan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u257_s6_p1_p2_2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u257_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗词",
        targetPinyin = "shīcí",
        targetTranslation = "puisi klasik",
        correctAnswer = "puisi klasik",
        audioToSpeak = "诗词",
        pictureOptions = listOf(
            PictureOption("u257_s6_p1_q3_pc1_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u257_s6_p1_q3_pc1_opt2", "puisi klasik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s6_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u257_s6_p1_q3_pc1_opt3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u257_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗歌",
        targetPinyin = "shīgē",
        targetTranslation = "puisi / sajak",
        correctAnswer = "puisi / sajak",
        audioToSpeak = "诗歌",
        pictureOptions = listOf(
            PictureOption("u257_s6_p1_q3_pc2_opt4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u257_s6_p1_q3_pc2_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u257_s6_p1_q3_pc2_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u257_s6_p1_q3_pc2_opt2", "puisi / sajak", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u257_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u257_s6_p1_q3_1", "名额", "míng'é", "kuota / jumlah tempat"),
            MatchPairItem("u257_s6_p1_q3_2", "误", "wù", "keliru / ketinggalan"),
            MatchPairItem("u257_s6_p1_q3_3", "诗词", "shīcí", "puisi klasik"),
            MatchPairItem("u257_s6_p1_q3_4", "诗歌", "shīgē", "puisi / sajak")
        )
    ),
    Exercise(
        id = "u257_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kuota / jumlah tempat",
        sentenceWithBlank = "名额 (________)",
        targetHanzi = "名额",
        targetPinyin = "míng'é",
        correctAnswer = "minge",
        keyboardKeys = listOf("m", "i", "n", "g", "e", "a", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "名额"
    ),
    Exercise(
        id = "u257_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keliru / ketinggalan",
        sentenceWithBlank = "误 (________)",
        targetHanzi = "误",
        targetPinyin = "wù",
        correctAnswer = "wu",
        keyboardKeys = listOf("w", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "误"
    ),
    Exercise(
        id = "u257_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这次 免费 讲座 名额 有限 请 尽快 报名",
        targetPinyin = "Zhècì miǎnfèi jiǎngzuò míng'é yǒuxiàn qǐng jǐnkuài bàomíng",
        targetTranslation = "Kuota seminar gratis ini terbatas, silakan segera mendaftar.",
        options = listOf(
            "Kuota seminar gratis ini terbatas, silakan segera mendaftar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kuota seminar gratis ini terbatas, silakan segera mendaftar.",
        audioToSpeak = "这次免费讲座名额有限请尽快报名。"
    ),
    Exercise(
        id = "u257_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "出门 早一点 免得 路上 堵车 误 了 火车",
        targetPinyin = "Chūmén zǎoyìdiǎn miǎnde lùshàng dǔchē wù le huǒchē",
        targetTranslation = "Berangkatlah lebih awal agar tidak ketinggalan kereta karena macet.",
        options = listOf(
            "Berangkatlah lebih awal agar tidak ketinggalan kereta karena macet.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Berangkatlah lebih awal agar tidak ketinggalan kereta karena macet.",
        audioToSpeak = "出门早一点免得路上堵车误了火车。"
    ),
    Exercise(
        id = "u257_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这次 免费 讲座 名额 有限 请 尽快 报名",
        targetPinyin = "Zhècì miǎnfèi jiǎngzuò míng'é yǒuxiàn qǐng jǐnkuài bàomíng",
        targetTranslation = "Kuota seminar gratis ini terbatas, silakan segera mendaftar.",
        sentenceWithBlank = "________ seminar gratis ini terbatas, silakan segera mendaftar.",
        options = listOf("puisi klasik", "kuota", "prosa", "puisi"),
        correctAnswer = "kuota",
        audioToSpeak = "这次免费讲座名额有限请尽快报名。"
    ),
    Exercise(
        id = "u257_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kuota seminar gratis ini terbatas, silakan segera mendaftar.",
        targetHanzi = "这次 免费 讲座 名额 有限 请 尽快 报名",
        targetPinyin = "Zhècì miǎnfèi jiǎngzuò míng'é yǒuxiàn qǐng jǐnkuài bàomíng",
        wordChips = listOf("名额:míng'é", "报名:bàomíng", "请:qǐng", "有限:yǒuxiàn", "讲座:jiǎngzuò", "尽快:jǐnkuài", "这次:Zhècì", "免费:miǎnfèi"),
        correctAnswer = "这次,免费,讲座,名额,有限,请,尽快,报名",
        illustrationRes = 0,
        audioToSpeak = "这次免费讲座名额有限请尽快报名。"
    ),
    Exercise(
        id = "u257_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Berangkatlah lebih awal agar tidak ketinggalan kereta karena macet.",
        targetHanzi = "出门 早一点 免得 路上 堵车 误 了 火车",
        targetPinyin = "Chūmén zǎoyìdiǎn miǎnde lùshàng dǔchē wù le huǒchē",
        wordChips = listOf("早一点:zǎoyìdiǎn", "免得:miǎnde", "误:wù", "堵车:dǔchē", "出门:Chūmén", "火车:huǒchē", "路上:lùshàng", "了:le"),
        correctAnswer = "出门,早一点,免得,路上,堵车,误,了,火车",
        audioToSpeak = "出门早一点免得路上堵车误了火车。"
    )
)

val bab257Stage6Part2Exercises = listOf(
    Exercise(
        id = "u257_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "误",
        targetPinyin = "wù",
        targetTranslation = "keliru / ketinggalan",
        correctAnswer = "keliru / ketinggalan",
        audioToSpeak = "误",
        pictureOptions = listOf(
            PictureOption("u257_s6_p2_p1_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u257_s6_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u257_s6_p2_p1_1", "keliru / ketinggalan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u257_s6_p2_p1_2", "polisi", "", R.drawable.art_law_police_station, false)
        )
    ),
    Exercise(
        id = "u257_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爆",
        targetPinyin = "bào",
        targetTranslation = "meledak / viral penuh",
        correctAnswer = "meledak / viral penuh",
        audioToSpeak = "爆",
        pictureOptions = listOf(
            PictureOption("u257_s6_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u257_s6_p2_p2_1", "meledak / viral penuh", "", R.drawable.art_tour_travel, true),
            PictureOption("u257_s6_p2_p2_4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u257_s6_p2_p2_2", "apotek", "", R.drawable.art_med_pharmacy, false)
        )
    ),
    Exercise(
        id = "u257_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗词",
        targetPinyin = "shīcí",
        targetTranslation = "puisi klasik",
        correctAnswer = "puisi klasik",
        audioToSpeak = "诗词",
        pictureOptions = listOf(
            PictureOption("u257_s6_p2_q3_pc1_opt1", "puisi klasik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s6_p2_q3_pc1_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u257_s6_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u257_s6_p2_q3_pc1_opt4", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u257_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗歌",
        targetPinyin = "shīgē",
        targetTranslation = "puisi / sajak",
        correctAnswer = "puisi / sajak",
        audioToSpeak = "诗歌",
        pictureOptions = listOf(
            PictureOption("u257_s6_p2_q3_pc2_opt3", "puisi / sajak", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s6_p2_q3_pc2_opt1", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u257_s6_p2_q3_pc2_opt2", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u257_s6_p2_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u257_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u257_s6_p2_q3_1", "误", "wù", "keliru / ketinggalan"),
            MatchPairItem("u257_s6_p2_q3_2", "爆", "bào", "meledak / viral penuh"),
            MatchPairItem("u257_s6_p2_q3_3", "诗词", "shīcí", "puisi klasik"),
            MatchPairItem("u257_s6_p2_q3_4", "诗歌", "shīgē", "puisi / sajak")
        )
    ),
    Exercise(
        id = "u257_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "keliru / ketinggalan",
        sentenceWithBlank = "误 (________)",
        targetHanzi = "误",
        targetPinyin = "wù",
        correctAnswer = "wu",
        keyboardKeys = listOf("w", "u", "a", "e", "i", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "误"
    ),
    Exercise(
        id = "u257_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meledak / viral penuh",
        sentenceWithBlank = "爆 (________)",
        targetHanzi = "爆",
        targetPinyin = "bào",
        correctAnswer = "bao",
        keyboardKeys = listOf("b", "a", "o", "e", "i", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "爆"
    ),
    Exercise(
        id = "u257_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这家 新开的 甜品店 周末 生意 火 爆",
        targetPinyin = "Zhèjiā xīnkāide tiánpǐndiàn zhōumò shēngyi huǒ bào",
        targetTranslation = "Toko kue yang baru buka ini sangat ramai membludak di akhir pekan.",
        options = listOf(
            "Toko kue yang baru buka ini sangat ramai membludak di akhir pekan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Toko kue yang baru buka ini sangat ramai membludak di akhir pekan.",
        audioToSpeak = "这家新开的甜品店周末生意火爆。"
    ),
    Exercise(
        id = "u257_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "不好意思 我 误 把 你的 雨伞 拿走了",
        targetPinyin = "Bùhǎoyìsi wǒ wù bǎ nǐde yǔsǎn názǒule",
        targetTranslation = "Maaf, saya keliru mengambil payungmu.",
        options = listOf(
            "Maaf, saya keliru mengambil payungmu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Maaf, saya keliru mengambil payungmu.",
        audioToSpeak = "不好意思我误把你的雨伞拿走了。"
    ),
    Exercise(
        id = "u257_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这家 新开的 甜品店 周末 生意 火 爆",
        targetPinyin = "Zhèjiā xīnkāide tiánpǐndiàn zhōumò shēngyi huǒ bào",
        targetTranslation = "Toko kue yang baru buka ini sangat ramai membludak di akhir pekan.",
        sentenceWithBlank = "Arti dari 「误」 adalah ________.",
        options = listOf("keliru", "puisi", "puisi klasik", "prosa"),
        correctAnswer = "keliru",
        audioToSpeak = "这家新开的甜品店周末生意火爆。"
    ),
    Exercise(
        id = "u257_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Toko kue yang baru buka ini sangat ramai membludak di akhir pekan.",
        targetHanzi = "这家 新开的 甜品店 周末 生意 火 爆",
        targetPinyin = "Zhèjiā xīnkāide tiánpǐndiàn zhōumò shēngyi huǒ bào",
        wordChips = listOf("火:huǒ", "爆:bào", "周末:zhōumò", "新开的:xīnkāide", "甜品店:tiánpǐndiàn", "这家:Zhèjiā", "生意:shēngyi"),
        correctAnswer = "这家,新开的,甜品店,周末,生意,火,爆",
        illustrationRes = 0,
        audioToSpeak = "这家新开的甜品店周末生意火爆。"
    ),
    Exercise(
        id = "u257_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Maaf, saya keliru mengambil payungmu.",
        targetHanzi = "不好意思 我 误 把 你的 雨伞 拿走了",
        targetPinyin = "Bùhǎoyìsi wǒ wù bǎ nǐde yǔsǎn názǒule",
        wordChips = listOf("不好意思:Bùhǎoyìsi", "误:wù", "把:bǎ", "你的:nǐde", "雨伞:yǔsǎn", "我:wǒ", "拿走了:názǒule"),
        correctAnswer = "不好意思,我,误,把,你的,雨伞,拿走了",
        audioToSpeak = "不好意思我误把你的雨伞拿走了。"
    )
)
