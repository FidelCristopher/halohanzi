package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 246 - Stage 3: Ketat, Dilarang Keras & Tegas
 * Kosakata: 严 (yán), 严禁 (yánjìn), 严厉 (yánlì)
 */

val bab246Stage3Part1Exercises = listOf(
    Exercise(
        id = "u246_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "加油站附近严禁吸烟和使用明火",
        targetPinyin = "Jiāyóuzhàn fùjìn yánjìn xīyān hé shǐyòng mínghuǒ",
        targetTranslation = "Di sekitar SPBU dilarang keras merokok dan menyalakan api.",
        dialogueSpeakerText = "虽然教练要求很严但大家进步很快",
        dialogueSpeakerPinyin = "Suīrán jiàoliàn yāoqiú hěnyán dàn dàjiā jìnbù hěnkuài",
        dialogueBlankIsFirst = true,
        wordChips = listOf("使用:shǐyòng", "明火:mínghuǒ", "附近:fùjìn", "严禁:yánjìn", "加油站:Jiāyóuzhàn", "和:hé", "吸烟:xīyān"),
        correctAnswer = "加油站,附近,严禁,吸烟,和,使用,明火",
        audioToSpeak = "加油站附近严禁吸烟和使用明火。"
    ),
    Exercise(
        id = "u246_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "虽然教练要求很严但大家进步很快",
        targetPinyin = "Suīrán jiàoliàn yāoqiú hěnyán dàn dàjiā jìnbù hěnkuài",
        targetTranslation = "Meski pelatih menuntut sangat ketat, semua orang berkembang cepat.",
        dialogueSpeakerText = "加油站附近严禁吸烟和使用明火",
        dialogueSpeakerPinyin = "Jiāyóuzhàn fùjìn yánjìn xīyān hé shǐyòng mínghuǒ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很严:hěnyán", "要求:yāoqiú", "很快:hěnkuài", "进步:jìnbù", "但:dàn", "大家:dàjiā", "虽然:Suīrán", "教练:jiàoliàn"),
        correctAnswer = "虽然,教练,要求,很严,但,大家,进步,很快",
        audioToSpeak = "虽然教练要求很严但大家进步很快。"
    ),
    Exercise(
        id = "u246_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "加油站附近严禁吸烟和使用明火",
        targetPinyin = "Jiāyóuzhàn fùjìn yánjìn xīyān hé shǐyòng mínghuǒ",
        targetTranslation = "Di sekitar SPBU dilarang keras merokok dan menyalakan api.",
        sentenceWithBlank = "____ 附近 严禁 吸烟 和 使用 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("加油站:Jiāyóuzhàn", "明火:mínghuǒ", "使用:shǐyòng", "附近:fùjìn"),
        correctAnswer = "加油站,明火",
        audioToSpeak = "加油站附近严禁吸烟和使用明火。"
    ),
    Exercise(
        id = "u246_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "虽然教练要求很严但大家进步很快",
        targetPinyin = "Suīrán jiàoliàn yāoqiú hěnyán dàn dàjiā jìnbù hěnkuài",
        targetTranslation = "Meski pelatih menuntut sangat ketat, semua orang berkembang cepat.",
        sentenceWithBlank = "____ 教练 要求 很严 但 大家 进步 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("虽然:Suīrán", "很快:hěnkuài", "很严:hěnyán", "要求:yāoqiú"),
        correctAnswer = "虽然,很快",
        audioToSpeak = "虽然教练要求很严但大家进步很快。"
    ),
    Exercise(
        id = "u246_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "严",
        targetPinyin = "yán",
        targetTranslation = "ketat",
        correctAnswer = "ketat",
        audioToSpeak = "严",
        pictureOptions = listOf(
            PictureOption("u246_s3_p1_p1_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u246_s3_p1_p1_1", "ketat", "", R.drawable.art_edu_study, true),
            PictureOption("u246_s3_p1_p1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u246_s3_p1_p1_2", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u246_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "严禁",
        targetPinyin = "yánjìn",
        targetTranslation = "melarang keras",
        correctAnswer = "melarang keras",
        audioToSpeak = "严禁",
        pictureOptions = listOf(
            PictureOption("u246_s3_p1_p2_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u246_s3_p1_p2_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u246_s3_p1_p2_1", "melarang keras", "", R.drawable.art_tour_travel, true),
            PictureOption("u246_s3_p1_p2_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u246_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法定",
        targetPinyin = "fǎdìng",
        targetTranslation = "resmi menurut hukum",
        correctAnswer = "resmi menurut hukum",
        audioToSpeak = "法定",
        pictureOptions = listOf(
            PictureOption("u246_s3_p1_q3_pc1_opt2", "resmi menurut hukum", "", R.drawable.art_law_court, true),
            PictureOption("u246_s3_p1_q3_pc1_opt3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u246_s3_p1_q3_pc1_opt1", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u246_s3_p1_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u246_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法规",
        targetPinyin = "fǎguī",
        targetTranslation = "peraturan perundang-undangan",
        correctAnswer = "peraturan perundang-undangan",
        audioToSpeak = "法规",
        pictureOptions = listOf(
            PictureOption("u246_s3_p1_q3_pc2_opt4", "peraturan perundang-undangan", "", R.drawable.art_law_court, true),
            PictureOption("u246_s3_p1_q3_pc2_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u246_s3_p1_q3_pc2_opt3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u246_s3_p1_q3_pc2_opt1", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u246_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u246_s3_p1_q3_1", "严", "yán", "ketat"),
            MatchPairItem("u246_s3_p1_q3_2", "严禁", "yánjìn", "melarang keras"),
            MatchPairItem("u246_s3_p1_q3_3", "法定", "fǎdìng", "resmi menurut hukum"),
            MatchPairItem("u246_s3_p1_q3_4", "法规", "fǎguī", "peraturan perundang-undangan")
        )
    ),
    Exercise(
        id = "u246_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ketat",
        sentenceWithBlank = "严 (________)",
        targetHanzi = "严",
        targetPinyin = "yán",
        correctAnswer = "yan",
        keyboardKeys = listOf("y", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "严"
    ),
    Exercise(
        id = "u246_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melarang keras",
        sentenceWithBlank = "严禁 (________)",
        targetHanzi = "严禁",
        targetPinyin = "yánjìn",
        correctAnswer = "yanjin",
        keyboardKeys = listOf("y", "a", "n", "j", "i", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "严禁"
    ),
    Exercise(
        id = "u246_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "加油站 附近 严禁 吸烟 和 使用 明火",
        targetPinyin = "Jiāyóuzhàn fùjìn yánjìn xīyān hé shǐyòng mínghuǒ",
        targetTranslation = "Di sekitar SPBU dilarang keras merokok dan menyalakan api.",
        options = listOf(
            "Di sekitar SPBU dilarang keras merokok dan menyalakan api.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di sekitar SPBU dilarang keras merokok dan menyalakan api.",
        audioToSpeak = "加油站附近严禁吸烟和使用明火。"
    ),
    Exercise(
        id = "u246_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然 教练 要求 很严 但 大家 进步 很快",
        targetPinyin = "Suīrán jiàoliàn yāoqiú hěnyán dàn dàjiā jìnbù hěnkuài",
        targetTranslation = "Meski pelatih menuntut sangat ketat, semua orang berkembang cepat.",
        options = listOf(
            "Meski pelatih menuntut sangat ketat, semua orang berkembang cepat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Meski pelatih menuntut sangat ketat, semua orang berkembang cepat.",
        audioToSpeak = "虽然教练要求很严但大家进步很快。"
    ),
    Exercise(
        id = "u246_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "加油站 附近 严禁 吸烟 和 使用 明火",
        targetPinyin = "Jiāyóuzhàn fùjìn yánjìn xīyān hé shǐyòng mínghuǒ",
        targetTranslation = "Di sekitar SPBU dilarang keras merokok dan menyalakan api.",
        sentenceWithBlank = "Arti dari 「严」 adalah ________.",
        options = listOf("ketat", "standar", "peraturan perundang-undangan", "resmi menurut hukum"),
        correctAnswer = "ketat",
        audioToSpeak = "加油站附近严禁吸烟和使用明火。"
    ),
    Exercise(
        id = "u246_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di sekitar SPBU dilarang keras merokok dan menyalakan api.",
        targetHanzi = "加油站 附近 严禁 吸烟 和 使用 明火",
        targetPinyin = "Jiāyóuzhàn fùjìn yánjìn xīyān hé shǐyòng mínghuǒ",
        wordChips = listOf("使用:shǐyòng", "明火:mínghuǒ", "附近:fùjìn", "严禁:yánjìn", "加油站:Jiāyóuzhàn", "和:hé", "吸烟:xīyān"),
        correctAnswer = "加油站,附近,严禁,吸烟,和,使用,明火",
        illustrationRes = 0,
        audioToSpeak = "加油站附近严禁吸烟和使用明火。"
    ),
    Exercise(
        id = "u246_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Meski pelatih menuntut sangat ketat, semua orang berkembang cepat.",
        targetHanzi = "虽然 教练 要求 很严 但 大家 进步 很快",
        targetPinyin = "Suīrán jiàoliàn yāoqiú hěnyán dàn dàjiā jìnbù hěnkuài",
        wordChips = listOf("很严:hěnyán", "要求:yāoqiú", "很快:hěnkuài", "进步:jìnbù", "但:dàn", "大家:dàjiā", "虽然:Suīrán", "教练:jiàoliàn"),
        correctAnswer = "虽然,教练,要求,很严,但,大家,进步,很快",
        audioToSpeak = "虽然教练要求很严但大家进步很快。"
    )
)

val bab246Stage3Part2Exercises = listOf(
    Exercise(
        id = "u246_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "严禁",
        targetPinyin = "yánjìn",
        targetTranslation = "melarang keras",
        correctAnswer = "melarang keras",
        audioToSpeak = "严禁",
        pictureOptions = listOf(
            PictureOption("u246_s3_p2_p1_1", "melarang keras", "", R.drawable.art_two_friends, true),
            PictureOption("u246_s3_p2_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u246_s3_p2_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u246_s3_p2_p1_2", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u246_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "严厉",
        targetPinyin = "yánlì",
        targetTranslation = "tegas / keras",
        correctAnswer = "tegas / keras",
        audioToSpeak = "严厉",
        pictureOptions = listOf(
            PictureOption("u246_s3_p2_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u246_s3_p2_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u246_s3_p2_p2_3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u246_s3_p2_p2_1", "tegas / keras", "", R.drawable.art_cal_week_cycle, true)
        )
    ),
    Exercise(
        id = "u246_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法定",
        targetPinyin = "fǎdìng",
        targetTranslation = "resmi menurut hukum",
        correctAnswer = "resmi menurut hukum",
        audioToSpeak = "法定",
        pictureOptions = listOf(
            PictureOption("u246_s3_p2_q3_pc1_opt1", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u246_s3_p2_q3_pc1_opt4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u246_s3_p2_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u246_s3_p2_q3_pc1_opt3", "resmi menurut hukum", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u246_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法规",
        targetPinyin = "fǎguī",
        targetTranslation = "peraturan perundang-undangan",
        correctAnswer = "peraturan perundang-undangan",
        audioToSpeak = "法规",
        pictureOptions = listOf(
            PictureOption("u246_s3_p2_q3_pc2_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u246_s3_p2_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u246_s3_p2_q3_pc2_opt2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u246_s3_p2_q3_pc2_opt4", "peraturan perundang-undangan", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u246_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u246_s3_p2_q3_1", "严禁", "yánjìn", "melarang keras"),
            MatchPairItem("u246_s3_p2_q3_2", "严厉", "yánlì", "tegas / keras"),
            MatchPairItem("u246_s3_p2_q3_3", "法定", "fǎdìng", "resmi menurut hukum"),
            MatchPairItem("u246_s3_p2_q3_4", "法规", "fǎguī", "peraturan perundang-undangan")
        )
    ),
    Exercise(
        id = "u246_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "melarang keras",
        sentenceWithBlank = "严禁 (________)",
        targetHanzi = "严禁",
        targetPinyin = "yánjìn",
        correctAnswer = "yanjin",
        keyboardKeys = listOf("y", "a", "n", "j", "i", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "严禁"
    ),
    Exercise(
        id = "u246_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tegas / keras",
        sentenceWithBlank = "严厉 (________)",
        targetHanzi = "严厉",
        targetPinyin = "yánlì",
        correctAnswer = "yanli",
        keyboardKeys = listOf("y", "a", "n", "l", "i", "e", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "严厉"
    ),
    Exercise(
        id = "u246_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "图书馆 内 严禁 大声 喧哗 请 保持 安静",
        targetPinyin = "Túshūguǎn nèi yánjìn dàshēng xuānhuá qǐng bǎochí ānjìng",
        targetTranslation = "Di dalam perpustakaan dilarang keras berisik, harap tenang.",
        options = listOf(
            "Di dalam perpustakaan dilarang keras berisik, harap tenang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dalam perpustakaan dilarang keras berisik, harap tenang.",
        audioToSpeak = "图书馆内严禁大声喧哗请保持安静。"
    ),
    Exercise(
        id = "u246_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 对 我们 的 学习 态度 非常 严厉",
        targetPinyin = "Bàba duì wǒmen de xuéxí tàidù fēicháng yánlì",
        targetTranslation = "Ayah sangat tegas terhadap sikap belajar kami.",
        options = listOf(
            "Ayah sangat tegas terhadap sikap belajar kami.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ayah sangat tegas terhadap sikap belajar kami.",
        audioToSpeak = "爸爸对我们的学习态度非常严厉。"
    ),
    Exercise(
        id = "u246_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "图书馆 内 严禁 大声 喧哗 请 保持 安静",
        targetPinyin = "Túshūguǎn nèi yánjìn dàshēng xuānhuá qǐng bǎochí ānjìng",
        targetTranslation = "Di dalam perpustakaan dilarang keras berisik, harap tenang.",
        sentenceWithBlank = "Arti dari 「严禁」 adalah ________.",
        options = listOf("melarang keras", "resmi menurut hukum", "standar", "peraturan perundang-undangan"),
        correctAnswer = "melarang keras",
        audioToSpeak = "图书馆内严禁大声喧哗请保持安静。"
    ),
    Exercise(
        id = "u246_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam perpustakaan dilarang keras berisik, harap tenang.",
        targetHanzi = "图书馆 内 严禁 大声 喧哗 请 保持 安静",
        targetPinyin = "Túshūguǎn nèi yánjìn dàshēng xuānhuá qǐng bǎochí ānjìng",
        wordChips = listOf("请:qǐng", "严禁:yánjìn", "大声:dàshēng", "喧哗:xuānhuá", "安静:ānjìng", "保持:bǎochí", "图书馆:Túshūguǎn", "内:nèi"),
        correctAnswer = "图书馆,内,严禁,大声,喧哗,请,保持,安静",
        illustrationRes = 0,
        audioToSpeak = "图书馆内严禁大声喧哗请保持安静。"
    ),
    Exercise(
        id = "u246_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ayah sangat tegas terhadap sikap belajar kami.",
        targetHanzi = "爸爸 对 我们 的 学习 态度 非常 严厉",
        targetPinyin = "Bàba duì wǒmen de xuéxí tàidù fēicháng yánlì",
        wordChips = listOf("非常:fēicháng", "学习:xuéxí", "的:de", "爸爸:Bàba", "对:duì", "我们:wǒmen", "严厉:yánlì", "态度:tàidù"),
        correctAnswer = "爸爸,对,我们,的,学习,态度,非常,严厉",
        audioToSpeak = "爸爸对我们的学习态度非常严厉。"
    )
)
