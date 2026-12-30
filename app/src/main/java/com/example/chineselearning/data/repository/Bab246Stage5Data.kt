package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 246 - Stage 5: Tak Kuasa, Dingin Ekstrem & Kejahatan
 * Kosakata: 不禁 (bùjīn), 严寒 (yánhán), 罪 (zuì)
 */

val bab246Stage5Part1Exercises = listOf(
    Exercise(
        id = "u246_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "看到感人的电影结局她不禁流下眼泪",
        targetPinyin = "Kàndào gǎnrénde diànyǐng jiéjú tā bùjīn liúxià yǎnlèi",
        targetTranslation = "Melihat akhir film yang menyentuh, dia tak kuasa meneteskan air mata.",
        dialogueSpeakerText = "北方冬天严寒出门要穿厚羽绒服",
        dialogueSpeakerPinyin = "Běifāng dōngtiān yánhán chūmén yào chuān hòu yǔróngfú",
        dialogueBlankIsFirst = true,
        wordChips = listOf("眼泪:yǎnlèi", "电影:diànyǐng", "不禁:bùjīn", "看到:Kàndào", "结局:jiéjú", "她:tā", "流下:liúxià", "感人的:gǎnrénde"),
        correctAnswer = "看到,感人的,电影,结局,她,不禁,流下,眼泪",
        audioToSpeak = "看到感人的电影结局她不禁流下眼泪。"
    ),
    Exercise(
        id = "u246_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "北方冬天严寒出门要穿厚羽绒服",
        targetPinyin = "Běifāng dōngtiān yánhán chūmén yào chuān hòu yǔróngfú",
        targetTranslation = "Musim dingin di utara sangat dingin, keluar harus memakai jaket tebal.",
        dialogueSpeakerText = "看到感人的电影结局她不禁流下眼泪",
        dialogueSpeakerPinyin = "Kàndào gǎnrénde diànyǐng jiéjú tā bùjīn liúxià yǎnlèi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("出门:chūmén", "冬天:dōngtiān", "要:yào", "穿:chuān", "北方:Běifāng", "厚:hòu", "羽绒服:yǔróngfú", "严寒:yánhán"),
        correctAnswer = "北方,冬天,严寒,出门,要,穿,厚,羽绒服",
        audioToSpeak = "北方冬天严寒出门要穿厚羽绒服。"
    ),
    Exercise(
        id = "u246_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "看到感人的电影结局她不禁流下眼泪",
        targetPinyin = "Kàndào gǎnrénde diànyǐng jiéjú tā bùjīn liúxià yǎnlèi",
        targetTranslation = "Melihat akhir film yang menyentuh, dia tak kuasa meneteskan air mata.",
        sentenceWithBlank = "____ 感人的 电影 结局 她 不禁 流下 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("看到:Kàndào", "眼泪:yǎnlèi", "电影:diànyǐng", "不禁:bùjīn"),
        correctAnswer = "看到,眼泪",
        audioToSpeak = "看到感人的电影结局她不禁流下眼泪。"
    ),
    Exercise(
        id = "u246_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "北方冬天严寒出门要穿厚羽绒服",
        targetPinyin = "Běifāng dōngtiān yánhán chūmén yào chuān hòu yǔróngfú",
        targetTranslation = "Musim dingin di utara sangat dingin, keluar harus memakai jaket tebal.",
        sentenceWithBlank = "____ 冬天 严寒 出门 要 穿 厚 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("北方:Běifāng", "羽绒服:yǔróngfú", "出门:chūmén", "冬天:dōngtiān"),
        correctAnswer = "北方,羽绒服",
        audioToSpeak = "北方冬天严寒出门要穿厚羽绒服。"
    ),
    Exercise(
        id = "u246_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不禁",
        targetPinyin = "bùjīn",
        targetTranslation = "tak kuasa menahan",
        correctAnswer = "tak kuasa menahan",
        audioToSpeak = "不禁",
        pictureOptions = listOf(
            PictureOption("u246_s5_p1_p1_1", "tak kuasa menahan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u246_s5_p1_p1_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u246_s5_p1_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u246_s5_p1_p1_2", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u246_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "严寒",
        targetPinyin = "yánhán",
        targetTranslation = "dingin menusuk",
        correctAnswer = "dingin menusuk",
        audioToSpeak = "严寒",
        pictureOptions = listOf(
            PictureOption("u246_s5_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u246_s5_p1_p2_1", "dingin menusuk", "", R.drawable.art_weather_cold, true),
            PictureOption("u246_s5_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u246_s5_p1_p2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u246_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法定",
        targetPinyin = "fǎdìng",
        targetTranslation = "resmi menurut hukum",
        correctAnswer = "resmi menurut hukum",
        audioToSpeak = "法定",
        pictureOptions = listOf(
            PictureOption("u246_s5_p1_q3_pc1_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u246_s5_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u246_s5_p1_q3_pc1_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u246_s5_p1_q3_pc1_opt2", "resmi menurut hukum", "", R.drawable.art_law_court, true)
        )
    ),
    Exercise(
        id = "u246_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法规",
        targetPinyin = "fǎguī",
        targetTranslation = "peraturan perundang-undangan",
        correctAnswer = "peraturan perundang-undangan",
        audioToSpeak = "法规",
        pictureOptions = listOf(
            PictureOption("u246_s5_p1_q3_pc2_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u246_s5_p1_q3_pc2_opt4", "peraturan perundang-undangan", "", R.drawable.art_law_court, true),
            PictureOption("u246_s5_p1_q3_pc2_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u246_s5_p1_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u246_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u246_s5_p1_q3_1", "不禁", "bùjīn", "tak kuasa menahan"),
            MatchPairItem("u246_s5_p1_q3_2", "严寒", "yánhán", "dingin menusuk"),
            MatchPairItem("u246_s5_p1_q3_3", "法定", "fǎdìng", "resmi menurut hukum"),
            MatchPairItem("u246_s5_p1_q3_4", "法规", "fǎguī", "peraturan perundang-undangan")
        )
    ),
    Exercise(
        id = "u246_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tak kuasa menahan",
        sentenceWithBlank = "不禁 (________)",
        targetHanzi = "不禁",
        targetPinyin = "bùjīn",
        correctAnswer = "bujin",
        keyboardKeys = listOf("b", "u", "j", "i", "n", "a", "e", "o", "d", "g", "h", "l"),
        audioToSpeak = "不禁"
    ),
    Exercise(
        id = "u246_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dingin menusuk",
        sentenceWithBlank = "严寒 (________)",
        targetHanzi = "严寒",
        targetPinyin = "yánhán",
        correctAnswer = "yanhan",
        keyboardKeys = listOf("y", "a", "n", "h", "e", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "严寒"
    ),
    Exercise(
        id = "u246_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "看到 感人的 电影 结局 她 不禁 流下 眼泪",
        targetPinyin = "Kàndào gǎnrénde diànyǐng jiéjú tā bùjīn liúxià yǎnlèi",
        targetTranslation = "Melihat akhir film yang menyentuh, dia tak kuasa meneteskan air mata.",
        options = listOf(
            "Melihat akhir film yang menyentuh, dia tak kuasa meneteskan air mata.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Melihat akhir film yang menyentuh, dia tak kuasa meneteskan air mata.",
        audioToSpeak = "看到感人的电影结局她不禁流下眼泪。"
    ),
    Exercise(
        id = "u246_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "北方 冬天 严寒 出门 要 穿 厚 羽绒服",
        targetPinyin = "Běifāng dōngtiān yánhán chūmén yào chuān hòu yǔróngfú",
        targetTranslation = "Musim dingin di utara sangat dingin, keluar harus memakai jaket tebal.",
        options = listOf(
            "Musim dingin di utara sangat dingin, keluar harus memakai jaket tebal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim dingin di utara sangat dingin, keluar harus memakai jaket tebal.",
        audioToSpeak = "北方冬天严寒出门要穿厚羽绒服。"
    ),
    Exercise(
        id = "u246_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "看到 感人的 电影 结局 她 不禁 流下 眼泪",
        targetPinyin = "Kàndào gǎnrénde diànyǐng jiéjú tā bùjīn liúxià yǎnlèi",
        targetTranslation = "Melihat akhir film yang menyentuh, dia tak kuasa meneteskan air mata.",
        sentenceWithBlank = "Arti dari 「不禁」 adalah ________.",
        options = listOf("peraturan perundang-undangan", "resmi menurut hukum", "tak kuasa menahan", "standar"),
        correctAnswer = "tak kuasa menahan",
        audioToSpeak = "看到感人的电影结局她不禁流下眼泪。"
    ),
    Exercise(
        id = "u246_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Melihat akhir film yang menyentuh, dia tak kuasa meneteskan air mata.",
        targetHanzi = "看到 感人的 电影 结局 她 不禁 流下 眼泪",
        targetPinyin = "Kàndào gǎnrénde diànyǐng jiéjú tā bùjīn liúxià yǎnlèi",
        wordChips = listOf("眼泪:yǎnlèi", "电影:diànyǐng", "不禁:bùjīn", "看到:Kàndào", "结局:jiéjú", "她:tā", "流下:liúxià", "感人的:gǎnrénde"),
        correctAnswer = "看到,感人的,电影,结局,她,不禁,流下,眼泪",
        illustrationRes = 0,
        audioToSpeak = "看到感人的电影结局她不禁流下眼泪。"
    ),
    Exercise(
        id = "u246_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Musim dingin di utara sangat dingin, keluar harus memakai jaket tebal.",
        targetHanzi = "北方 冬天 严寒 出门 要 穿 厚 羽绒服",
        targetPinyin = "Běifāng dōngtiān yánhán chūmén yào chuān hòu yǔróngfú",
        wordChips = listOf("出门:chūmén", "冬天:dōngtiān", "要:yào", "穿:chuān", "北方:Běifāng", "厚:hòu", "羽绒服:yǔróngfú", "严寒:yánhán"),
        correctAnswer = "北方,冬天,严寒,出门,要,穿,厚,羽绒服",
        audioToSpeak = "北方冬天严寒出门要穿厚羽绒服。"
    )
)

val bab246Stage5Part2Exercises = listOf(
    Exercise(
        id = "u246_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "严寒",
        targetPinyin = "yánhán",
        targetTranslation = "dingin menusuk",
        correctAnswer = "dingin menusuk",
        audioToSpeak = "严寒",
        pictureOptions = listOf(
            PictureOption("u246_s5_p2_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u246_s5_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u246_s5_p2_p1_1", "dingin menusuk", "", R.drawable.art_weather_cold, true),
            PictureOption("u246_s5_p2_p1_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u246_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "罪",
        targetPinyin = "zuì",
        targetTranslation = "kejahatan / dosa",
        correctAnswer = "kejahatan / dosa",
        audioToSpeak = "罪",
        pictureOptions = listOf(
            PictureOption("u246_s5_p2_p2_1", "kejahatan / dosa", "", R.drawable.art_law_court, true),
            PictureOption("u246_s5_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u246_s5_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u246_s5_p2_p2_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u246_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法定",
        targetPinyin = "fǎdìng",
        targetTranslation = "resmi menurut hukum",
        correctAnswer = "resmi menurut hukum",
        audioToSpeak = "法定",
        pictureOptions = listOf(
            PictureOption("u246_s5_p2_q3_pc1_opt1", "resmi menurut hukum", "", R.drawable.art_law_court, true),
            PictureOption("u246_s5_p2_q3_pc1_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u246_s5_p2_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u246_s5_p2_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u246_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "法规",
        targetPinyin = "fǎguī",
        targetTranslation = "peraturan perundang-undangan",
        correctAnswer = "peraturan perundang-undangan",
        audioToSpeak = "法规",
        pictureOptions = listOf(
            PictureOption("u246_s5_p2_q3_pc2_opt1", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u246_s5_p2_q3_pc2_opt4", "peraturan perundang-undangan", "", R.drawable.art_law_court, true),
            PictureOption("u246_s5_p2_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u246_s5_p2_q3_pc2_opt3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u246_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u246_s5_p2_q3_1", "严寒", "yánhán", "dingin menusuk"),
            MatchPairItem("u246_s5_p2_q3_2", "罪", "zuì", "kejahatan / dosa"),
            MatchPairItem("u246_s5_p2_q3_3", "法定", "fǎdìng", "resmi menurut hukum"),
            MatchPairItem("u246_s5_p2_q3_4", "法规", "fǎguī", "peraturan perundang-undangan")
        )
    ),
    Exercise(
        id = "u246_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dingin menusuk",
        sentenceWithBlank = "严寒 (________)",
        targetHanzi = "严寒",
        targetPinyin = "yánhán",
        correctAnswer = "yanhan",
        keyboardKeys = listOf("y", "a", "n", "h", "e", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "严寒"
    ),
    Exercise(
        id = "u246_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kejahatan / dosa",
        sentenceWithBlank = "罪 (________)",
        targetHanzi = "罪",
        targetPinyin = "zuì",
        correctAnswer = "zui",
        keyboardKeys = listOf("z", "u", "i", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "罪"
    ),
    Exercise(
        id = "u246_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听完 这个 笑话 大家 不禁 哈哈 大笑",
        targetPinyin = "Tīngwán zhège xiàohua dàjiā bùjīn hāhā dàxiào",
        targetTranslation = "Mendengar lelucon itu, semua orang tak kuasa tertawa terbahak-bahak.",
        options = listOf(
            "Mendengar lelucon itu, semua orang tak kuasa tertawa terbahak-bahak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mendengar lelucon itu, semua orang tak kuasa tertawa terbahak-bahak.",
        audioToSpeak = "听完这个笑话大家不禁哈哈大笑。"
    ),
    Exercise(
        id = "u246_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "法律 面前 人人 平等 违法 必 究 罪",
        targetPinyin = "Fǎlǜ miànqián rénrén píngděng wéifǎ bì jiū zuì",
        targetTranslation = "Di hadapan hukum semua setara, pelanggaran pasti ditindak.",
        options = listOf(
            "Di hadapan hukum semua setara, pelanggaran pasti ditindak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di hadapan hukum semua setara, pelanggaran pasti ditindak.",
        audioToSpeak = "法律面前人人平等违法必究罪。"
    ),
    Exercise(
        id = "u246_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "听完 这个 笑话 大家 不禁 哈哈 大笑",
        targetPinyin = "Tīngwán zhège xiàohua dàjiā bùjīn hāhā dàxiào",
        targetTranslation = "Mendengar lelucon itu, semua orang tak kuasa tertawa terbahak-bahak.",
        sentenceWithBlank = "Arti dari 「严寒」 adalah ________.",
        options = listOf("standar", "resmi menurut hukum", "peraturan perundang-undangan", "dingin menusuk"),
        correctAnswer = "dingin menusuk",
        audioToSpeak = "听完这个笑话大家不禁哈哈大笑。"
    ),
    Exercise(
        id = "u246_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mendengar lelucon itu, semua orang tak kuasa tertawa terbahak-bahak.",
        targetHanzi = "听完 这个 笑话 大家 不禁 哈哈 大笑",
        targetPinyin = "Tīngwán zhège xiàohua dàjiā bùjīn hāhā dàxiào",
        wordChips = listOf("笑话:xiàohua", "哈哈:hāhā", "不禁:bùjīn", "听完:Tīngwán", "大笑:dàxiào", "大家:dàjiā", "这个:zhège"),
        correctAnswer = "听完,这个,笑话,大家,不禁,哈哈,大笑",
        illustrationRes = 0,
        audioToSpeak = "听完这个笑话大家不禁哈哈大笑。"
    ),
    Exercise(
        id = "u246_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di hadapan hukum semua setara, pelanggaran pasti ditindak.",
        targetHanzi = "法律 面前 人人 平等 违法 必 究 罪",
        targetPinyin = "Fǎlǜ miànqián rénrén píngděng wéifǎ bì jiū zuì",
        wordChips = listOf("人人:rénrén", "违法:wéifǎ", "平等:píngděng", "罪:zuì", "法律:Fǎlǜ", "面前:miànqián", "究:jiū", "必:bì"),
        correctAnswer = "法律,面前,人人,平等,违法,必,究,罪",
        audioToSpeak = "法律面前人人平等违法必究罪。"
    )
)
