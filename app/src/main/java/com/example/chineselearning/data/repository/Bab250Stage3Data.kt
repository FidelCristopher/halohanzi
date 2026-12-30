package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 250 - Stage 3: Pahlawan, Juara Dua & Sederhana
 * Kosakata: 英雄 (yīngxióng), 亚军 (yàjūn), 平凡 (píngfán)
 */

val bab250Stage3Part1Exercises = listOf(
    Exercise(
        id = "u250_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "在危急时刻挺身而出的消防员是英雄",
        targetPinyin = "Zài wēijí shíkè tǐngshēn'érchū de xiāofángyuán shì yīngxióng",
        targetTranslation = "Petugas pemadam yang maju di saat genting adalah pahlawan.",
        dialogueSpeakerText = "我们班篮球队在校赛中获得了亚军",
        dialogueSpeakerPinyin = "Wǒmen bān lánqiúduì zài xiàosài zhōng huòdéle yàjūn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("时刻:shíkè", "英雄:yīngxióng", "是:shì", "在:Zài", "挺身而出:tǐngshēn'érchū", "消防员:xiāofángyuán", "危急:wēijí", "的:de"),
        correctAnswer = "在,危急,时刻,挺身而出,的,消防员,是,英雄",
        audioToSpeak = "在危急时刻挺身而出的消防员是英雄。"
    ),
    Exercise(
        id = "u250_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们班篮球队在校赛中获得了亚军",
        targetPinyin = "Wǒmen bān lánqiúduì zài xiàosài zhōng huòdéle yàjūn",
        targetTranslation = "Tim basket kelas kami meraih juara kedua di turnamen sekolah.",
        dialogueSpeakerText = "在危急时刻挺身而出的消防员是英雄",
        dialogueSpeakerPinyin = "Zài wēijí shíkè tǐngshēn'érchū de xiāofángyuán shì yīngxióng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我们:Wǒmen", "获得了:huòdéle", "校赛:xiàosài", "在:zài", "中:zhōng", "亚军:yàjūn", "篮球队:lánqiúduì", "班:bān"),
        correctAnswer = "我们,班,篮球队,在,校赛,中,获得了,亚军",
        audioToSpeak = "我们班篮球队在校赛中获得了亚军。"
    ),
    Exercise(
        id = "u250_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "在危急时刻挺身而出的消防员是英雄",
        targetPinyin = "Zài wēijí shíkè tǐngshēn'érchū de xiāofángyuán shì yīngxióng",
        targetTranslation = "Petugas pemadam yang maju di saat genting adalah pahlawan.",
        sentenceWithBlank = "____ 危急 时刻 挺身而出 的 消防员 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("在:Zài", "英雄:yīngxióng", "时刻:shíkè", "是:shì"),
        correctAnswer = "在,英雄",
        audioToSpeak = "在危急时刻挺身而出的消防员是英雄。"
    ),
    Exercise(
        id = "u250_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们班篮球队在校赛中获得了亚军",
        targetPinyin = "Wǒmen bān lánqiúduì zài xiàosài zhōng huòdéle yàjūn",
        targetTranslation = "Tim basket kelas kami meraih juara kedua di turnamen sekolah.",
        sentenceWithBlank = "____ 班 篮球队 在 校赛 中 获得了 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "亚军:yàjūn", "获得了:huòdéle", "校赛:xiàosài"),
        correctAnswer = "我们,亚军",
        audioToSpeak = "我们班篮球队在校赛中获得了亚军。"
    ),
    Exercise(
        id = "u250_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "英雄",
        targetPinyin = "yīngxióng",
        targetTranslation = "pahlawan",
        correctAnswer = "pahlawan",
        audioToSpeak = "英雄",
        pictureOptions = listOf(
            PictureOption("u250_s3_p1_p1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u250_s3_p1_p1_2", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u250_s3_p1_p1_1", "pahlawan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u250_s3_p1_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u250_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亚军",
        targetPinyin = "yàjūn",
        targetTranslation = "juara kedua / runner-up",
        correctAnswer = "juara kedua / runner-up",
        audioToSpeak = "亚军",
        pictureOptions = listOf(
            PictureOption("u250_s3_p1_p2_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u250_s3_p1_p2_4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u250_s3_p1_p2_1", "juara kedua / runner-up", "", R.drawable.art_eval_trophy, true),
            PictureOption("u250_s3_p1_p2_2", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u250_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和平",
        targetPinyin = "hépíng",
        targetTranslation = "perdamaian",
        correctAnswer = "perdamaian",
        audioToSpeak = "和平",
        pictureOptions = listOf(
            PictureOption("u250_s3_p1_q3_pc1_opt2", "perdamaian", "", R.drawable.art_work_clipboard, true),
            PictureOption("u250_s3_p1_q3_pc1_opt3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u250_s3_p1_q3_pc1_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u250_s3_p1_q3_pc1_opt1", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u250_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和谐",
        targetPinyin = "héxié",
        targetTranslation = "harmonis",
        correctAnswer = "harmonis",
        audioToSpeak = "和谐",
        pictureOptions = listOf(
            PictureOption("u250_s3_p1_q3_pc2_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u250_s3_p1_q3_pc2_opt2", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u250_s3_p1_q3_pc2_opt1", "harmonis", "", R.drawable.art_rel_handshake, true),
            PictureOption("u250_s3_p1_q3_pc2_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u250_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u250_s3_p1_q3_1", "英雄", "yīngxióng", "pahlawan"),
            MatchPairItem("u250_s3_p1_q3_2", "亚军", "yàjūn", "juara kedua / runner-up"),
            MatchPairItem("u250_s3_p1_q3_3", "和平", "hépíng", "perdamaian"),
            MatchPairItem("u250_s3_p1_q3_4", "和谐", "héxié", "harmonis")
        )
    ),
    Exercise(
        id = "u250_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pahlawan",
        sentenceWithBlank = "英雄 (________)",
        targetHanzi = "英雄",
        targetPinyin = "yīngxióng",
        correctAnswer = "yingxiong",
        keyboardKeys = listOf("y", "i", "n", "g", "x", "o", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "英雄"
    ),
    Exercise(
        id = "u250_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "juara kedua / runner-up",
        sentenceWithBlank = "亚军 (________)",
        targetHanzi = "亚军",
        targetPinyin = "yàjūn",
        correctAnswer = "yajun",
        keyboardKeys = listOf("y", "a", "j", "u", "n", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "亚军"
    ),
    Exercise(
        id = "u250_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "在 危急 时刻 挺身而出 的 消防员 是 英雄",
        targetPinyin = "Zài wēijí shíkè tǐngshēn'érchū de xiāofángyuán shì yīngxióng",
        targetTranslation = "Petugas pemadam yang maju di saat genting adalah pahlawan.",
        options = listOf(
            "Petugas pemadam yang maju di saat genting adalah pahlawan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Petugas pemadam yang maju di saat genting adalah pahlawan.",
        audioToSpeak = "在危急时刻挺身而出的消防员是英雄。"
    ),
    Exercise(
        id = "u250_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 班 篮球队 在 校赛 中 获得了 亚军",
        targetPinyin = "Wǒmen bān lánqiúduì zài xiàosài zhōng huòdéle yàjūn",
        targetTranslation = "Tim basket kelas kami meraih juara kedua di turnamen sekolah.",
        options = listOf(
            "Tim basket kelas kami meraih juara kedua di turnamen sekolah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tim basket kelas kami meraih juara kedua di turnamen sekolah.",
        audioToSpeak = "我们班篮球队在校赛中获得了亚军。"
    ),
    Exercise(
        id = "u250_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "在 危急 时刻 挺身而出 的 消防员 是 英雄",
        targetPinyin = "Zài wēijí shíkè tǐngshēn'érchū de xiāofángyuán shì yīngxióng",
        targetTranslation = "Petugas pemadam yang maju di saat genting adalah pahlawan.",
        sentenceWithBlank = "Petugas pemadam yang maju di saat genting adalah ________.",
        options = listOf("harmonis", "pahlawan", "lembut", "perdamaian"),
        correctAnswer = "pahlawan",
        audioToSpeak = "在危急时刻挺身而出的消防员是英雄。"
    ),
    Exercise(
        id = "u250_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Petugas pemadam yang maju di saat genting adalah pahlawan.",
        targetHanzi = "在 危急 时刻 挺身而出 的 消防员 是 英雄",
        targetPinyin = "Zài wēijí shíkè tǐngshēn'érchū de xiāofángyuán shì yīngxióng",
        wordChips = listOf("时刻:shíkè", "英雄:yīngxióng", "是:shì", "在:Zài", "挺身而出:tǐngshēn'érchū", "消防员:xiāofángyuán", "危急:wēijí", "的:de"),
        correctAnswer = "在,危急,时刻,挺身而出,的,消防员,是,英雄",
        illustrationRes = 0,
        audioToSpeak = "在危急时刻挺身而出的消防员是英雄。"
    ),
    Exercise(
        id = "u250_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tim basket kelas kami meraih juara kedua di turnamen sekolah.",
        targetHanzi = "我们 班 篮球队 在 校赛 中 获得了 亚军",
        targetPinyin = "Wǒmen bān lánqiúduì zài xiàosài zhōng huòdéle yàjūn",
        wordChips = listOf("我们:Wǒmen", "获得了:huòdéle", "校赛:xiàosài", "在:zài", "中:zhōng", "亚军:yàjūn", "篮球队:lánqiúduì", "班:bān"),
        correctAnswer = "我们,班,篮球队,在,校赛,中,获得了,亚军",
        audioToSpeak = "我们班篮球队在校赛中获得了亚军。"
    )
)

val bab250Stage3Part2Exercises = listOf(
    Exercise(
        id = "u250_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "亚军",
        targetPinyin = "yàjūn",
        targetTranslation = "juara kedua / runner-up",
        correctAnswer = "juara kedua / runner-up",
        audioToSpeak = "亚军",
        pictureOptions = listOf(
            PictureOption("u250_s3_p2_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u250_s3_p2_p1_1", "juara kedua / runner-up", "", R.drawable.art_eval_trophy, true),
            PictureOption("u250_s3_p2_p1_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u250_s3_p2_p1_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u250_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "平凡",
        targetPinyin = "píngfán",
        targetTranslation = "biasa / sederhana",
        correctAnswer = "biasa / sederhana",
        audioToSpeak = "平凡",
        pictureOptions = listOf(
            PictureOption("u250_s3_p2_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u250_s3_p2_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u250_s3_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u250_s3_p2_p2_1", "biasa / sederhana", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u250_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和平",
        targetPinyin = "hépíng",
        targetTranslation = "perdamaian",
        correctAnswer = "perdamaian",
        audioToSpeak = "和平",
        pictureOptions = listOf(
            PictureOption("u250_s3_p2_q3_pc1_opt4", "perdamaian", "", R.drawable.art_work_clipboard, true),
            PictureOption("u250_s3_p2_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u250_s3_p2_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u250_s3_p2_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u250_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "和谐",
        targetPinyin = "héxié",
        targetTranslation = "harmonis",
        correctAnswer = "harmonis",
        audioToSpeak = "和谐",
        pictureOptions = listOf(
            PictureOption("u250_s3_p2_q3_pc2_opt2", "harmonis", "", R.drawable.art_rel_handshake, true),
            PictureOption("u250_s3_p2_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u250_s3_p2_q3_pc2_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u250_s3_p2_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u250_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u250_s3_p2_q3_1", "亚军", "yàjūn", "juara kedua / runner-up"),
            MatchPairItem("u250_s3_p2_q3_2", "平凡", "píngfán", "biasa / sederhana"),
            MatchPairItem("u250_s3_p2_q3_3", "和平", "hépíng", "perdamaian"),
            MatchPairItem("u250_s3_p2_q3_4", "和谐", "héxié", "harmonis")
        )
    ),
    Exercise(
        id = "u250_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "juara kedua / runner-up",
        sentenceWithBlank = "亚军 (________)",
        targetHanzi = "亚军",
        targetPinyin = "yàjūn",
        correctAnswer = "yajun",
        keyboardKeys = listOf("y", "a", "j", "u", "n", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "亚军"
    ),
    Exercise(
        id = "u250_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "biasa / sederhana",
        sentenceWithBlank = "平凡 (________)",
        targetHanzi = "平凡",
        targetPinyin = "píngfán",
        correctAnswer = "pingfan",
        keyboardKeys = listOf("p", "i", "n", "g", "f", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "平凡"
    ),
    Exercise(
        id = "u250_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "许多 平凡 的 岗位 也 在 默默 奉献",
        targetPinyin = "Xǔduō píngfán de gǎngwèi yě zài mòmò fèngxiàn",
        targetTranslation = "Banyak pekerjaan sederhana juga berkontribusi dalam diam.",
        options = listOf(
            "Banyak pekerjaan sederhana juga berkontribusi dalam diam.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Banyak pekerjaan sederhana juga berkontribusi dalam diam.",
        audioToSpeak = "许多平凡的岗位也在默默奉献。"
    ),
    Exercise(
        id = "u250_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "虽然只 拿到 亚军 但 大家 已经 拼尽 全力",
        targetPinyin = "Suīránzhǐ nádào yàjūn dàn dàjiā yǐjīng pīnjìn quánlì",
        targetTranslation = "Meski hanya meraih juara dua, semua sudah berjuang sekuat tenaga.",
        options = listOf(
            "Meski hanya meraih juara dua, semua sudah berjuang sekuat tenaga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Meski hanya meraih juara dua, semua sudah berjuang sekuat tenaga.",
        audioToSpeak = "虽然只拿到亚军但大家已经拼尽全力。"
    ),
    Exercise(
        id = "u250_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "许多 平凡 的 岗位 也 在 默默 奉献",
        targetPinyin = "Xǔduō píngfán de gǎngwèi yě zài mòmò fèngxiàn",
        targetTranslation = "Banyak pekerjaan sederhana juga berkontribusi dalam diam.",
        sentenceWithBlank = "Arti dari 「亚军」 adalah ________.",
        options = listOf("harmonis", "perdamaian", "juara kedua", "lembut"),
        correctAnswer = "juara kedua",
        audioToSpeak = "许多平凡的岗位也在默默奉献。"
    ),
    Exercise(
        id = "u250_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Banyak pekerjaan sederhana juga berkontribusi dalam diam.",
        targetHanzi = "许多 平凡 的 岗位 也 在 默默 奉献",
        targetPinyin = "Xǔduō píngfán de gǎngwèi yě zài mòmò fèngxiàn",
        wordChips = listOf("默默:mòmò", "的:de", "在:zài", "奉献:fèngxiàn", "平凡:píngfán", "许多:Xǔduō", "岗位:gǎngwèi", "也:yě"),
        correctAnswer = "许多,平凡,的,岗位,也,在,默默,奉献",
        illustrationRes = 0,
        audioToSpeak = "许多平凡的岗位也在默默奉献。"
    ),
    Exercise(
        id = "u250_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Meski hanya meraih juara dua, semua sudah berjuang sekuat tenaga.",
        targetHanzi = "虽然只 拿到 亚军 但 大家 已经 拼尽 全力",
        targetPinyin = "Suīránzhǐ nádào yàjūn dàn dàjiā yǐjīng pīnjìn quánlì",
        wordChips = listOf("虽然只:Suīránzhǐ", "全力:quánlì", "已经:yǐjīng", "亚军:yàjūn", "但:dàn", "拿到:nádào", "拼尽:pīnjìn", "大家:dàjiā"),
        correctAnswer = "虽然只,拿到,亚军,但,大家,已经,拼尽,全力",
        audioToSpeak = "虽然只拿到亚军但大家已经拼尽全力。"
    )
)
