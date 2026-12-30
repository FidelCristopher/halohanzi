package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 262 - Stage 6: Bersekolah, Sulit Berat & Wajah
 * Kosakata: 念书 (niànshū), 艰难 (jiānnán), 面部 (miànbù)
 */

val bab262Stage6Part1Exercises = listOf(
    Exercise(
        id = "u262_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "弟弟现在在外地上大学念书",
        targetPinyin = "Dìdi xiànzài zài wàidì shàng dàxué niànshū",
        targetTranslation = "Adik laki-laki sekarang sedang kuliah di luar kota.",
        dialogueSpeakerText = "虽然创业初期很艰难但我们坚持下来了",
        dialogueSpeakerPinyin = "Suīrán chuàngyè chūqīhěn jiānnán dàn wǒmen jiānchí xiàláile",
        dialogueBlankIsFirst = true,
        wordChips = listOf("在:zài", "上:shàng", "大学:dàxué", "弟弟:Dìdi", "念书:niànshū", "现在:xiànzài", "外地:wàidì"),
        correctAnswer = "弟弟,现在,在,外地,上,大学,念书",
        audioToSpeak = "弟弟现在在外地上大学念书。"
    ),
    Exercise(
        id = "u262_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "虽然创业初期很艰难但我们坚持下来了",
        targetPinyin = "Suīrán chuàngyè chūqīhěn jiānnán dàn wǒmen jiānchí xiàláile",
        targetTranslation = "Meski awal merintis usaha sangat berat, kami berhasil bertahan.",
        dialogueSpeakerText = "弟弟现在在外地上大学念书",
        dialogueSpeakerPinyin = "Dìdi xiànzài zài wàidì shàng dàxué niànshū",
        dialogueBlankIsFirst = false,
        wordChips = listOf("下来了:xiàláile", "艰难:jiānnán", "初期很:chūqīhěn", "坚持:jiānchí", "创业:chuàngyè", "虽然:Suīrán", "但:dàn", "我们:wǒmen"),
        correctAnswer = "虽然,创业,初期很,艰难,但,我们,坚持,下来了",
        audioToSpeak = "虽然创业初期很艰难但我们坚持下来了。"
    ),
    Exercise(
        id = "u262_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "弟弟现在在外地上大学念书",
        targetPinyin = "Dìdi xiànzài zài wàidì shàng dàxué niànshū",
        targetTranslation = "Adik laki-laki sekarang sedang kuliah di luar kota.",
        sentenceWithBlank = "____ 现在 在 外地 上 大学 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("弟弟:Dìdi", "念书:niànshū", "在:zài", "上:shàng"),
        correctAnswer = "弟弟,念书",
        audioToSpeak = "弟弟现在在外地上大学念书。"
    ),
    Exercise(
        id = "u262_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "虽然创业初期很艰难但我们坚持下来了",
        targetPinyin = "Suīrán chuàngyè chūqīhěn jiānnán dàn wǒmen jiānchí xiàláile",
        targetTranslation = "Meski awal merintis usaha sangat berat, kami berhasil bertahan.",
        sentenceWithBlank = "____ 创业 初期很 艰难 但 我们 坚持 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("虽然:Suīrán", "下来了:xiàláile", "艰难:jiānnán", "初期很:chūqīhěn"),
        correctAnswer = "虽然,下来了",
        audioToSpeak = "虽然创业初期很艰难但我们坚持下来了。"
    ),
    Exercise(
        id = "u262_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "念书",
        targetPinyin = "niànshū",
        targetTranslation = "bersekolah / belajar",
        correctAnswer = "bersekolah / belajar",
        audioToSpeak = "念书",
        pictureOptions = listOf(
            PictureOption("u262_s6_p1_p1_1", "bersekolah / belajar", "", R.drawable.art_edu_study, true),
            PictureOption("u262_s6_p1_p1_2", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u262_s6_p1_p1_4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u262_s6_p1_p1_3", "hotel", "", R.drawable.art_tour_hotel, false)
        )
    ),
    Exercise(
        id = "u262_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "艰难",
        targetPinyin = "jiānnán",
        targetTranslation = "berat dan sulit",
        correctAnswer = "berat dan sulit",
        audioToSpeak = "艰难",
        pictureOptions = listOf(
            PictureOption("u262_s6_p1_p2_1", "berat dan sulit", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u262_s6_p1_p2_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u262_s6_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u262_s6_p1_p2_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u262_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母语",
        targetPinyin = "mǔyǔ",
        targetTranslation = "bahasa ibu",
        correctAnswer = "bahasa ibu",
        audioToSpeak = "母语",
        pictureOptions = listOf(
            PictureOption("u262_s6_p1_q3_pc1_opt1", "bahasa ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u262_s6_p1_q3_pc1_opt2", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u262_s6_p1_q3_pc1_opt4", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u262_s6_p1_q3_pc1_opt3", "melukis", "", R.drawable.art_hobby_painting, false)
        )
    ),
    Exercise(
        id = "u262_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书面",
        targetPinyin = "shūmiàn",
        targetTranslation = "tertulis / ragam tulisan",
        correctAnswer = "tertulis / ragam tulisan",
        audioToSpeak = "书面",
        pictureOptions = listOf(
            PictureOption("u262_s6_p1_q3_pc2_opt3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u262_s6_p1_q3_pc2_opt2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u262_s6_p1_q3_pc2_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u262_s6_p1_q3_pc2_opt4", "tertulis / ragam tulisan", "", R.drawable.art_edu_pen_pencil, true)
        )
    ),
    Exercise(
        id = "u262_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u262_s6_p1_q3_1", "念书", "niànshū", "bersekolah / belajar"),
            MatchPairItem("u262_s6_p1_q3_2", "艰难", "jiānnán", "berat dan sulit"),
            MatchPairItem("u262_s6_p1_q3_3", "母语", "mǔyǔ", "bahasa ibu"),
            MatchPairItem("u262_s6_p1_q3_4", "书面", "shūmiàn", "tertulis / ragam tulisan")
        )
    ),
    Exercise(
        id = "u262_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersekolah / belajar",
        sentenceWithBlank = "念书 (________)",
        targetHanzi = "念书",
        targetPinyin = "niànshū",
        correctAnswer = "nianshu",
        keyboardKeys = listOf("n", "i", "a", "s", "h", "u", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "念书"
    ),
    Exercise(
        id = "u262_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berat dan sulit",
        sentenceWithBlank = "艰难 (________)",
        targetHanzi = "艰难",
        targetPinyin = "jiānnán",
        correctAnswer = "jiannan",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "艰难"
    ),
    Exercise(
        id = "u262_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弟弟 现在 在 外地 上 大学 念书",
        targetPinyin = "Dìdi xiànzài zài wàidì shàng dàxué niànshū",
        targetTranslation = "Adik laki-laki sekarang sedang kuliah di luar kota.",
        options = listOf(
            "Adik laki-laki sekarang sedang kuliah di luar kota.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik laki-laki sekarang sedang kuliah di luar kota.",
        audioToSpeak = "弟弟现在在外地上大学念书。"
    ),
    Exercise(
        id = "u262_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然 创业 初期很 艰难 但 我们 坚持 下来了",
        targetPinyin = "Suīrán chuàngyè chūqīhěn jiānnán dàn wǒmen jiānchí xiàláile",
        targetTranslation = "Meski awal merintis usaha sangat berat, kami berhasil bertahan.",
        options = listOf(
            "Meski awal merintis usaha sangat berat, kami berhasil bertahan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Meski awal merintis usaha sangat berat, kami berhasil bertahan.",
        audioToSpeak = "虽然创业初期很艰难但我们坚持下来了。"
    ),
    Exercise(
        id = "u262_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "弟弟 现在 在 外地 上 大学 念书",
        targetPinyin = "Dìdi xiànzài zài wàidì shàng dàxué niànshū",
        targetTranslation = "Adik laki-laki sekarang sedang kuliah di luar kota.",
        sentenceWithBlank = "Arti dari 「念书」 adalah ________.",
        options = listOf("bersekolah", "bahasa ibu", "profil singkat", "tertulis"),
        correctAnswer = "bersekolah",
        audioToSpeak = "弟弟现在在外地上大学念书。"
    ),
    Exercise(
        id = "u262_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Adik laki-laki sekarang sedang kuliah di luar kota.",
        targetHanzi = "弟弟 现在 在 外地 上 大学 念书",
        targetPinyin = "Dìdi xiànzài zài wàidì shàng dàxué niànshū",
        wordChips = listOf("在:zài", "上:shàng", "大学:dàxué", "弟弟:Dìdi", "念书:niànshū", "现在:xiànzài", "外地:wàidì"),
        correctAnswer = "弟弟,现在,在,外地,上,大学,念书",
        illustrationRes = 0,
        audioToSpeak = "弟弟现在在外地上大学念书。"
    ),
    Exercise(
        id = "u262_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Meski awal merintis usaha sangat berat, kami berhasil bertahan.",
        targetHanzi = "虽然 创业 初期很 艰难 但 我们 坚持 下来了",
        targetPinyin = "Suīrán chuàngyè chūqīhěn jiānnán dàn wǒmen jiānchí xiàláile",
        wordChips = listOf("下来了:xiàláile", "艰难:jiānnán", "初期很:chūqīhěn", "坚持:jiānchí", "创业:chuàngyè", "虽然:Suīrán", "但:dàn", "我们:wǒmen"),
        correctAnswer = "虽然,创业,初期很,艰难,但,我们,坚持,下来了",
        audioToSpeak = "虽然创业初期很艰难但我们坚持下来了。"
    )
)

val bab262Stage6Part2Exercises = listOf(
    Exercise(
        id = "u262_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "艰难",
        targetPinyin = "jiānnán",
        targetTranslation = "berat dan sulit",
        correctAnswer = "berat dan sulit",
        audioToSpeak = "艰难",
        pictureOptions = listOf(
            PictureOption("u262_s6_p2_p1_1", "berat dan sulit", "", R.drawable.art_gram_compare_scale, true),
            PictureOption("u262_s6_p2_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u262_s6_p2_p1_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u262_s6_p2_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u262_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "面部",
        targetPinyin = "miànbù",
        targetTranslation = "bagian wajah",
        correctAnswer = "bagian wajah",
        audioToSpeak = "面部",
        pictureOptions = listOf(
            PictureOption("u262_s6_p2_p2_1", "bagian wajah", "", R.drawable.art_body_face, true),
            PictureOption("u262_s6_p2_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u262_s6_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u262_s6_p2_p2_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u262_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "母语",
        targetPinyin = "mǔyǔ",
        targetTranslation = "bahasa ibu",
        correctAnswer = "bahasa ibu",
        audioToSpeak = "母语",
        pictureOptions = listOf(
            PictureOption("u262_s6_p2_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u262_s6_p2_q3_pc1_opt4", "bahasa ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u262_s6_p2_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u262_s6_p2_q3_pc1_opt2", "angpao", "", R.drawable.art_cul_hongbao, false)
        )
    ),
    Exercise(
        id = "u262_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "书面",
        targetPinyin = "shūmiàn",
        targetTranslation = "tertulis / ragam tulisan",
        correctAnswer = "tertulis / ragam tulisan",
        audioToSpeak = "书面",
        pictureOptions = listOf(
            PictureOption("u262_s6_p2_q3_pc2_opt4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u262_s6_p2_q3_pc2_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u262_s6_p2_q3_pc2_opt3", "tertulis / ragam tulisan", "", R.drawable.art_edu_pen_pencil, true),
            PictureOption("u262_s6_p2_q3_pc2_opt1", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u262_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u262_s6_p2_q3_1", "艰难", "jiānnán", "berat dan sulit"),
            MatchPairItem("u262_s6_p2_q3_2", "面部", "miànbù", "bagian wajah"),
            MatchPairItem("u262_s6_p2_q3_3", "母语", "mǔyǔ", "bahasa ibu"),
            MatchPairItem("u262_s6_p2_q3_4", "书面", "shūmiàn", "tertulis / ragam tulisan")
        )
    ),
    Exercise(
        id = "u262_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berat dan sulit",
        sentenceWithBlank = "艰难 (________)",
        targetHanzi = "艰难",
        targetPinyin = "jiānnán",
        correctAnswer = "jiannan",
        keyboardKeys = listOf("j", "i", "a", "n", "e", "o", "u", "b", "d", "g", "h", "l"),
        audioToSpeak = "艰难"
    ),
    Exercise(
        id = "u262_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagian wajah",
        sentenceWithBlank = "面部 (________)",
        targetHanzi = "面部",
        targetPinyin = "miànbù",
        correctAnswer = "mianbu",
        keyboardKeys = listOf("m", "i", "a", "n", "b", "u", "e", "o", "d", "g", "h", "j"),
        audioToSpeak = "面部"
    ),
    Exercise(
        id = "u262_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冬天 空气 干燥 要 注意 做好 面部 保湿",
        targetPinyin = "Dōngtiān kōngqì gānzào yào zhùyì zuòhǎo miànbù bǎoshī",
        targetTranslation = "Udara musim dingin kering, ingat jaga kelembapan kulit wajah.",
        options = listOf(
            "Udara musim dingin kering, ingat jaga kelembapan kulit wajah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Udara musim dingin kering, ingat jaga kelembapan kulit wajah.",
        audioToSpeak = "冬天空气干燥要注意做好面部保湿。"
    ),
    Exercise(
        id = "u262_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "好好 念书 是 改变 未来 最 稳妥的 道路",
        targetPinyin = "Hǎohāo niànshū shì gǎibiàn wèilái zuì wěntuǒde dàolù",
        targetTranslation = "Belajar dengan giat adalah jalan paling mantap mengubah masa depan.",
        options = listOf(
            "Belajar dengan giat adalah jalan paling mantap mengubah masa depan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Belajar dengan giat adalah jalan paling mantap mengubah masa depan.",
        audioToSpeak = "好好念书是改变未来最稳妥的道路。"
    ),
    Exercise(
        id = "u262_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "冬天 空气 干燥 要 注意 做好 面部 保湿",
        targetPinyin = "Dōngtiān kōngqì gānzào yào zhùyì zuòhǎo miànbù bǎoshī",
        targetTranslation = "Udara musim dingin kering, ingat jaga kelembapan kulit wajah.",
        sentenceWithBlank = "Arti dari 「艰难」 adalah ________.",
        options = listOf("bahasa ibu", "tertulis", "profil singkat", "berat dan sulit"),
        correctAnswer = "berat dan sulit",
        audioToSpeak = "冬天空气干燥要注意做好面部保湿。"
    ),
    Exercise(
        id = "u262_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Udara musim dingin kering, ingat jaga kelembapan kulit wajah.",
        targetHanzi = "冬天 空气 干燥 要 注意 做好 面部 保湿",
        targetPinyin = "Dōngtiān kōngqì gānzào yào zhùyì zuòhǎo miànbù bǎoshī",
        wordChips = listOf("冬天:Dōngtiān", "注意:zhùyì", "面部:miànbù", "干燥:gānzào", "保湿:bǎoshī", "要:yào", "空气:kōngqì", "做好:zuòhǎo"),
        correctAnswer = "冬天,空气,干燥,要,注意,做好,面部,保湿",
        illustrationRes = 0,
        audioToSpeak = "冬天空气干燥要注意做好面部保湿。"
    ),
    Exercise(
        id = "u262_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Belajar dengan giat adalah jalan paling mantap mengubah masa depan.",
        targetHanzi = "好好 念书 是 改变 未来 最 稳妥的 道路",
        targetPinyin = "Hǎohāo niànshū shì gǎibiàn wèilái zuì wěntuǒde dàolù",
        wordChips = listOf("改变:gǎibiàn", "是:shì", "好好:Hǎohāo", "未来:wèilái", "道路:dàolù", "稳妥的:wěntuǒde", "最:zuì", "念书:niànshū"),
        correctAnswer = "好好,念书,是,改变,未来,最,稳妥的,道路",
        audioToSpeak = "好好念书是改变未来最稳妥的道路。"
    )
)
