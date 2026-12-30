package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 257 - Stage 4: Sastra & Seni, Bernyanyi & Jilid
 * Kosakata: 文艺 (wényì), 歌唱 (gēchàng), 卷 (juàn)
 */

val bab257Stage4Part1Exercises = listOf(
    Exercise(
        id = "u257_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末街区里开了很多文艺风格的书店",
        targetPinyin = "Zhōumò jiēqū lǐ kāile hěnduō wényì fēnggéde shūdiàn",
        targetTranslation = "Di kawasan itu buka banyak toko buku bergaya seni dan sastra.",
        dialogueSpeakerText = "孩子们在舞台上欢快地歌唱祖国",
        dialogueSpeakerPinyin = "Háizimen zài wǔtái shàng huānkuàide gēchàng zǔguó",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很多:hěnduō", "里:lǐ", "书店:shūdiàn", "周末:Zhōumò", "街区:jiēqū", "风格的:fēnggéde", "开了:kāile", "文艺:wényì"),
        correctAnswer = "周末,街区,里,开了,很多,文艺,风格的,书店",
        audioToSpeak = "周末街区里开了很多文艺风格的书店。"
    ),
    Exercise(
        id = "u257_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "孩子们在舞台上欢快地歌唱祖国",
        targetPinyin = "Háizimen zài wǔtái shàng huānkuàide gēchàng zǔguó",
        targetTranslation = "Anak-anak bernyanyi dengan riang di atas panggung.",
        dialogueSpeakerText = "周末街区里开了很多文艺风格的书店",
        dialogueSpeakerPinyin = "Zhōumò jiēqū lǐ kāile hěnduō wényì fēnggéde shūdiàn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("上:shàng", "在:zài", "欢快地:huānkuàide", "歌唱:gēchàng", "孩子们:Háizimen", "舞台:wǔtái", "祖国:zǔguó"),
        correctAnswer = "孩子们,在,舞台,上,欢快地,歌唱,祖国",
        audioToSpeak = "孩子们在舞台上欢快地歌唱祖国。"
    ),
    Exercise(
        id = "u257_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末街区里开了很多文艺风格的书店",
        targetPinyin = "Zhōumò jiēqū lǐ kāile hěnduō wényì fēnggéde shūdiàn",
        targetTranslation = "Di kawasan itu buka banyak toko buku bergaya seni dan sastra.",
        sentenceWithBlank = "____ 街区 里 开了 很多 文艺 风格的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "书店:shūdiàn", "很多:hěnduō", "里:lǐ"),
        correctAnswer = "周末,书店",
        audioToSpeak = "周末街区里开了很多文艺风格的书店。"
    ),
    Exercise(
        id = "u257_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "孩子们在舞台上欢快地歌唱祖国",
        targetPinyin = "Háizimen zài wǔtái shàng huānkuàide gēchàng zǔguó",
        targetTranslation = "Anak-anak bernyanyi dengan riang di atas panggung.",
        sentenceWithBlank = "____ 在 舞台 上 欢快地 歌唱 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("孩子们:Háizimen", "祖国:zǔguó", "上:shàng", "在:zài"),
        correctAnswer = "孩子们,祖国",
        audioToSpeak = "孩子们在舞台上欢快地歌唱祖国。"
    ),
    Exercise(
        id = "u257_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文艺",
        targetPinyin = "wényì",
        targetTranslation = "sastra dan seni",
        correctAnswer = "sastra dan seni",
        audioToSpeak = "文艺",
        pictureOptions = listOf(
            PictureOption("u257_s4_p1_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u257_s4_p1_p1_4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u257_s4_p1_p1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u257_s4_p1_p1_1", "sastra dan seni", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u257_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "歌唱",
        targetPinyin = "gēchàng",
        targetTranslation = "bernyanyi",
        correctAnswer = "bernyanyi",
        audioToSpeak = "歌唱",
        pictureOptions = listOf(
            PictureOption("u257_s4_p1_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u257_s4_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u257_s4_p1_p2_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u257_s4_p1_p2_1", "bernyanyi", "", R.drawable.art_digi_music_sing, true)
        )
    ),
    Exercise(
        id = "u257_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗词",
        targetPinyin = "shīcí",
        targetTranslation = "puisi klasik",
        correctAnswer = "puisi klasik",
        audioToSpeak = "诗词",
        pictureOptions = listOf(
            PictureOption("u257_s4_p1_q3_pc1_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u257_s4_p1_q3_pc1_opt3", "puisi klasik", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s4_p1_q3_pc1_opt1", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u257_s4_p1_q3_pc1_opt2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u257_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗歌",
        targetPinyin = "shīgē",
        targetTranslation = "puisi / sajak",
        correctAnswer = "puisi / sajak",
        audioToSpeak = "诗歌",
        pictureOptions = listOf(
            PictureOption("u257_s4_p1_q3_pc2_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u257_s4_p1_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u257_s4_p1_q3_pc2_opt2", "puisi / sajak", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s4_p1_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u257_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u257_s4_p1_q3_1", "文艺", "wényì", "sastra dan seni"),
            MatchPairItem("u257_s4_p1_q3_2", "歌唱", "gēchàng", "bernyanyi"),
            MatchPairItem("u257_s4_p1_q3_3", "诗词", "shīcí", "puisi klasik"),
            MatchPairItem("u257_s4_p1_q3_4", "诗歌", "shīgē", "puisi / sajak")
        )
    ),
    Exercise(
        id = "u257_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sastra dan seni",
        sentenceWithBlank = "文艺 (________)",
        targetHanzi = "文艺",
        targetPinyin = "wényì",
        correctAnswer = "wenyi",
        keyboardKeys = listOf("w", "e", "n", "y", "i", "a", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "文艺"
    ),
    Exercise(
        id = "u257_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bernyanyi",
        sentenceWithBlank = "歌唱 (________)",
        targetHanzi = "歌唱",
        targetPinyin = "gēchàng",
        correctAnswer = "gechang",
        keyboardKeys = listOf("g", "e", "c", "h", "a", "n", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "歌唱"
    ),
    Exercise(
        id = "u257_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 街区 里 开了 很多 文艺 风格的 书店",
        targetPinyin = "Zhōumò jiēqū lǐ kāile hěnduō wényì fēnggéde shūdiàn",
        targetTranslation = "Di kawasan itu buka banyak toko buku bergaya seni dan sastra.",
        options = listOf(
            "Di kawasan itu buka banyak toko buku bergaya seni dan sastra.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di kawasan itu buka banyak toko buku bergaya seni dan sastra.",
        audioToSpeak = "周末街区里开了很多文艺风格的书店。"
    ),
    Exercise(
        id = "u257_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "孩子们 在 舞台 上 欢快地 歌唱 祖国",
        targetPinyin = "Háizimen zài wǔtái shàng huānkuàide gēchàng zǔguó",
        targetTranslation = "Anak-anak bernyanyi dengan riang di atas panggung.",
        options = listOf(
            "Anak-anak bernyanyi dengan riang di atas panggung.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak-anak bernyanyi dengan riang di atas panggung.",
        audioToSpeak = "孩子们在舞台上欢快地歌唱祖国。"
    ),
    Exercise(
        id = "u257_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 街区 里 开了 很多 文艺 风格的 书店",
        targetPinyin = "Zhōumò jiēqū lǐ kāile hěnduō wényì fēnggéde shūdiàn",
        targetTranslation = "Di kawasan itu buka banyak toko buku bergaya seni dan sastra.",
        sentenceWithBlank = "Arti dari 「文艺」 adalah ________.",
        options = listOf("sastra dan seni", "puisi", "puisi klasik", "prosa"),
        correctAnswer = "sastra dan seni",
        audioToSpeak = "周末街区里开了很多文艺风格的书店。"
    ),
    Exercise(
        id = "u257_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di kawasan itu buka banyak toko buku bergaya seni dan sastra.",
        targetHanzi = "周末 街区 里 开了 很多 文艺 风格的 书店",
        targetPinyin = "Zhōumò jiēqū lǐ kāile hěnduō wényì fēnggéde shūdiàn",
        wordChips = listOf("很多:hěnduō", "里:lǐ", "书店:shūdiàn", "周末:Zhōumò", "街区:jiēqū", "风格的:fēnggéde", "开了:kāile", "文艺:wényì"),
        correctAnswer = "周末,街区,里,开了,很多,文艺,风格的,书店",
        illustrationRes = 0,
        audioToSpeak = "周末街区里开了很多文艺风格的书店。"
    ),
    Exercise(
        id = "u257_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Anak-anak bernyanyi dengan riang di atas panggung.",
        targetHanzi = "孩子们 在 舞台 上 欢快地 歌唱 祖国",
        targetPinyin = "Háizimen zài wǔtái shàng huānkuàide gēchàng zǔguó",
        wordChips = listOf("上:shàng", "在:zài", "欢快地:huānkuàide", "歌唱:gēchàng", "孩子们:Háizimen", "舞台:wǔtái", "祖国:zǔguó"),
        correctAnswer = "孩子们,在,舞台,上,欢快地,歌唱,祖国",
        audioToSpeak = "孩子们在舞台上欢快地歌唱祖国。"
    )
)

val bab257Stage4Part2Exercises = listOf(
    Exercise(
        id = "u257_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "歌唱",
        targetPinyin = "gēchàng",
        targetTranslation = "bernyanyi",
        correctAnswer = "bernyanyi",
        audioToSpeak = "歌唱",
        pictureOptions = listOf(
            PictureOption("u257_s4_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u257_s4_p2_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u257_s4_p2_p1_4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u257_s4_p2_p1_1", "bernyanyi", "", R.drawable.art_digi_music_sing, true)
        )
    ),
    Exercise(
        id = "u257_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "卷",
        targetPinyin = "juàn",
        targetTranslation = "jilid / volume buku",
        correctAnswer = "jilid / volume buku",
        audioToSpeak = "卷",
        pictureOptions = listOf(
            PictureOption("u257_s4_p2_p2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u257_s4_p2_p2_4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u257_s4_p2_p2_1", "jilid / volume buku", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s4_p2_p2_3", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u257_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗词",
        targetPinyin = "shīcí",
        targetTranslation = "puisi klasik",
        correctAnswer = "puisi klasik",
        audioToSpeak = "诗词",
        pictureOptions = listOf(
            PictureOption("u257_s4_p2_q3_pc1_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u257_s4_p2_q3_pc1_opt4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u257_s4_p2_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u257_s4_p2_q3_pc1_opt2", "puisi klasik", "", R.drawable.art_edu_book_chinese, true)
        )
    ),
    Exercise(
        id = "u257_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "诗歌",
        targetPinyin = "shīgē",
        targetTranslation = "puisi / sajak",
        correctAnswer = "puisi / sajak",
        audioToSpeak = "诗歌",
        pictureOptions = listOf(
            PictureOption("u257_s4_p2_q3_pc2_opt2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u257_s4_p2_q3_pc2_opt4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u257_s4_p2_q3_pc2_opt1", "puisi / sajak", "", R.drawable.art_edu_book_chinese, true),
            PictureOption("u257_s4_p2_q3_pc2_opt3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u257_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u257_s4_p2_q3_1", "歌唱", "gēchàng", "bernyanyi"),
            MatchPairItem("u257_s4_p2_q3_2", "卷", "juàn", "jilid / volume buku"),
            MatchPairItem("u257_s4_p2_q3_3", "诗词", "shīcí", "puisi klasik"),
            MatchPairItem("u257_s4_p2_q3_4", "诗歌", "shīgē", "puisi / sajak")
        )
    ),
    Exercise(
        id = "u257_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bernyanyi",
        sentenceWithBlank = "歌唱 (________)",
        targetHanzi = "歌唱",
        targetPinyin = "gēchàng",
        correctAnswer = "gechang",
        keyboardKeys = listOf("g", "e", "c", "h", "a", "n", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "歌唱"
    ),
    Exercise(
        id = "u257_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jilid / volume buku",
        sentenceWithBlank = "卷 (________)",
        targetHanzi = "卷",
        targetPinyin = "juàn",
        correctAnswer = "juan",
        keyboardKeys = listOf("j", "u", "a", "n", "e", "i", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "卷"
    ),
    Exercise(
        id = "u257_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这套 历史 百科 全书 一共 有 十 卷",
        targetPinyin = "Zhètào lìshǐ bǎikē quánshū yígòng yǒu shí juàn",
        targetTranslation = "Ensiklopedia sejarah ini seluruhnya terdiri dari sepuluh jilid.",
        options = listOf(
            "Ensiklopedia sejarah ini seluruhnya terdiri dari sepuluh jilid.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ensiklopedia sejarah ini seluruhnya terdiri dari sepuluh jilid.",
        audioToSpeak = "这套历史百科全书一共有十卷。"
    ),
    Exercise(
        id = "u257_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "校庆 晚会 上 的 文艺 演出 非常 精彩",
        targetPinyin = "Xiàoqìng wǎnhuì shàng de wényì yǎnchū fēicháng jīngcǎi",
        targetTranslation = "Pertunjukan seni pada malam perayaan sekolah sangat meriah.",
        options = listOf(
            "Pertunjukan seni pada malam perayaan sekolah sangat meriah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pertunjukan seni pada malam perayaan sekolah sangat meriah.",
        audioToSpeak = "校庆晚会上的文艺演出非常精彩。"
    ),
    Exercise(
        id = "u257_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这套 历史 百科 全书 一共 有 十 卷",
        targetPinyin = "Zhètào lìshǐ bǎikē quánshū yígòng yǒu shí juàn",
        targetTranslation = "Ensiklopedia sejarah ini seluruhnya terdiri dari sepuluh jilid.",
        sentenceWithBlank = "Arti dari 「歌唱」 adalah ________.",
        options = listOf("bernyanyi", "puisi klasik", "prosa", "puisi"),
        correctAnswer = "bernyanyi",
        audioToSpeak = "这套历史百科全书一共有十卷。"
    ),
    Exercise(
        id = "u257_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ensiklopedia sejarah ini seluruhnya terdiri dari sepuluh jilid.",
        targetHanzi = "这套 历史 百科 全书 一共 有 十 卷",
        targetPinyin = "Zhètào lìshǐ bǎikē quánshū yígòng yǒu shí juàn",
        wordChips = listOf("这套:Zhètào", "全书:quánshū", "百科:bǎikē", "历史:lìshǐ", "一共:yígòng", "卷:juàn", "有:yǒu", "十:shí"),
        correctAnswer = "这套,历史,百科,全书,一共,有,十,卷",
        illustrationRes = 0,
        audioToSpeak = "这套历史百科全书一共有十卷。"
    ),
    Exercise(
        id = "u257_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pertunjukan seni pada malam perayaan sekolah sangat meriah.",
        targetHanzi = "校庆 晚会 上 的 文艺 演出 非常 精彩",
        targetPinyin = "Xiàoqìng wǎnhuì shàng de wényì yǎnchū fēicháng jīngcǎi",
        wordChips = listOf("演出:yǎnchū", "精彩:jīngcǎi", "非常:fēicháng", "上:shàng", "文艺:wényì", "晚会:wǎnhuì", "校庆:Xiàoqìng", "的:de"),
        correctAnswer = "校庆,晚会,上,的,文艺,演出,非常,精彩",
        audioToSpeak = "校庆晚会上的文艺演出非常精彩。"
    )
)
