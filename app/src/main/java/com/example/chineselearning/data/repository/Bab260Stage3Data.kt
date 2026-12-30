package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 260 - Stage 3: Reruntuhan, Jejak & Asal Muasal
 * Kosakata: 遗址 (yízhǐ), 痕迹 (hénjì), 由来 (yóulái)
 */

val bab260Stage3Part1Exercises = listOf(
    Exercise(
        id = "u260_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这处古城遗址见证了千年前的繁华",
        targetPinyin = "Zhèchù gǔchéng yízhǐ jiànzhèng le qiānniánqián de fánhuá",
        targetTranslation = "Situs kota kuno ini menjadi saksi kejayaan seribu tahun lalu.",
        dialogueSpeakerText = "雪地上留着一串小动物走过的痕迹",
        dialogueSpeakerPinyin = "Xuědì shàng liúzhe yíchuàn xiǎodòngwù zǒuguò de hénjì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "千年前:qiānniánqián", "见证:jiànzhèng", "这处:Zhèchù", "古城:gǔchéng", "遗址:yízhǐ", "了:le", "繁华:fánhuá"),
        correctAnswer = "这处,古城,遗址,见证,了,千年前,的,繁华",
        audioToSpeak = "这处古城遗址见证了千年前的繁华。"
    ),
    Exercise(
        id = "u260_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "雪地上留着一串小动物走过的痕迹",
        targetPinyin = "Xuědì shàng liúzhe yíchuàn xiǎodòngwù zǒuguò de hénjì",
        targetTranslation = "Di atas salju tertinggal jejak langkah hewan kecil.",
        dialogueSpeakerText = "这处古城遗址见证了千年前的繁华",
        dialogueSpeakerPinyin = "Zhèchù gǔchéng yízhǐ jiànzhèng le qiānniánqián de fánhuá",
        dialogueBlankIsFirst = false,
        wordChips = listOf("痕迹:hénjì", "走过:zǒuguò", "雪地:Xuědì", "小动物:xiǎodòngwù", "的:de", "上:shàng", "留着:liúzhe", "一串:yíchuàn"),
        correctAnswer = "雪地,上,留着,一串,小动物,走过,的,痕迹",
        audioToSpeak = "雪地上留着一串小动物走过的痕迹。"
    ),
    Exercise(
        id = "u260_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这处古城遗址见证了千年前的繁华",
        targetPinyin = "Zhèchù gǔchéng yízhǐ jiànzhèng le qiānniánqián de fánhuá",
        targetTranslation = "Situs kota kuno ini menjadi saksi kejayaan seribu tahun lalu.",
        sentenceWithBlank = "____ 古城 遗址 见证 了 千年前 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这处:Zhèchù", "繁华:fánhuá", "的:de", "千年前:qiānniánqián"),
        correctAnswer = "这处,繁华",
        audioToSpeak = "这处古城遗址见证了千年前的繁华。"
    ),
    Exercise(
        id = "u260_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "雪地上留着一串小动物走过的痕迹",
        targetPinyin = "Xuědì shàng liúzhe yíchuàn xiǎodòngwù zǒuguò de hénjì",
        targetTranslation = "Di atas salju tertinggal jejak langkah hewan kecil.",
        sentenceWithBlank = "____ 上 留着 一串 小动物 走过 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("雪地:Xuědì", "痕迹:hénjì", "走过:zǒuguò", "小动物:xiǎodòngwù"),
        correctAnswer = "雪地,痕迹",
        audioToSpeak = "雪地上留着一串小动物走过的痕迹。"
    ),
    Exercise(
        id = "u260_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遗址",
        targetPinyin = "yízhǐ",
        targetTranslation = "situs reruntuhan kuno",
        correctAnswer = "situs reruntuhan kuno",
        audioToSpeak = "遗址",
        pictureOptions = listOf(
            PictureOption("u260_s3_p1_p1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u260_s3_p1_p1_1", "situs reruntuhan kuno", "", R.drawable.art_digi_internet, true),
            PictureOption("u260_s3_p1_p1_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u260_s3_p1_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u260_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "痕迹",
        targetPinyin = "hénjì",
        targetTranslation = "jejak / bekas",
        correctAnswer = "jejak / bekas",
        audioToSpeak = "痕迹",
        pictureOptions = listOf(
            PictureOption("u260_s3_p1_p2_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u260_s3_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u260_s3_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u260_s3_p1_p2_1", "jejak / bekas", "", R.drawable.art_search_magnifier, true)
        )
    ),
    Exercise(
        id = "u260_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文明",
        targetPinyin = "wénmíng",
        targetTranslation = "peradaban / beradab",
        correctAnswer = "peradaban / beradab",
        audioToSpeak = "文明",
        pictureOptions = listOf(
            PictureOption("u260_s3_p1_q3_pc1_opt2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u260_s3_p1_q3_pc1_opt4", "peradaban / beradab", "", R.drawable.art_work_clipboard, true),
            PictureOption("u260_s3_p1_q3_pc1_opt1", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u260_s3_p1_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u260_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文物",
        targetPinyin = "wénwù",
        targetTranslation = "benda cagar budaya / artefak",
        correctAnswer = "benda cagar budaya / artefak",
        audioToSpeak = "文物",
        pictureOptions = listOf(
            PictureOption("u260_s3_p1_q3_pc2_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u260_s3_p1_q3_pc2_opt4", "benda cagar budaya / artefak", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u260_s3_p1_q3_pc2_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u260_s3_p1_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u260_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u260_s3_p1_q3_1", "遗址", "yízhǐ", "situs reruntuhan kuno"),
            MatchPairItem("u260_s3_p1_q3_2", "痕迹", "hénjì", "jejak / bekas"),
            MatchPairItem("u260_s3_p1_q3_3", "文明", "wénmíng", "peradaban / beradab"),
            MatchPairItem("u260_s3_p1_q3_4", "文物", "wénwù", "benda cagar budaya / artefak")
        )
    ),
    Exercise(
        id = "u260_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "situs reruntuhan kuno",
        sentenceWithBlank = "遗址 (________)",
        targetHanzi = "遗址",
        targetPinyin = "yízhǐ",
        correctAnswer = "yizhi",
        keyboardKeys = listOf("y", "i", "z", "h", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "遗址"
    ),
    Exercise(
        id = "u260_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jejak / bekas",
        sentenceWithBlank = "痕迹 (________)",
        targetHanzi = "痕迹",
        targetPinyin = "hénjì",
        correctAnswer = "henji",
        keyboardKeys = listOf("h", "e", "n", "j", "i", "a", "o", "u", "b", "d", "g", "l"),
        audioToSpeak = "痕迹"
    ),
    Exercise(
        id = "u260_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这处 古城 遗址 见证 了 千年前 的 繁华",
        targetPinyin = "Zhèchù gǔchéng yízhǐ jiànzhèng le qiānniánqián de fánhuá",
        targetTranslation = "Situs kota kuno ini menjadi saksi kejayaan seribu tahun lalu.",
        options = listOf(
            "Situs kota kuno ini menjadi saksi kejayaan seribu tahun lalu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Situs kota kuno ini menjadi saksi kejayaan seribu tahun lalu.",
        audioToSpeak = "这处古城遗址见证了千年前的繁华。"
    ),
    Exercise(
        id = "u260_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "雪地 上 留着 一串 小动物 走过 的 痕迹",
        targetPinyin = "Xuědì shàng liúzhe yíchuàn xiǎodòngwù zǒuguò de hénjì",
        targetTranslation = "Di atas salju tertinggal jejak langkah hewan kecil.",
        options = listOf(
            "Di atas salju tertinggal jejak langkah hewan kecil.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di atas salju tertinggal jejak langkah hewan kecil.",
        audioToSpeak = "雪地上留着一串小动物走过的痕迹。"
    ),
    Exercise(
        id = "u260_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这处 古城 遗址 见证 了 千年前 的 繁华",
        targetPinyin = "Zhèchù gǔchéng yízhǐ jiànzhèng le qiānniánqián de fánhuá",
        targetTranslation = "Situs kota kuno ini menjadi saksi kejayaan seribu tahun lalu.",
        sentenceWithBlank = "Arti dari 「遗址」 adalah ________.",
        options = listOf("benda cagar budaya", "peradaban", "situs reruntuhan kuno", "situs bersejarah"),
        correctAnswer = "situs reruntuhan kuno",
        audioToSpeak = "这处古城遗址见证了千年前的繁华。"
    ),
    Exercise(
        id = "u260_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Situs kota kuno ini menjadi saksi kejayaan seribu tahun lalu.",
        targetHanzi = "这处 古城 遗址 见证 了 千年前 的 繁华",
        targetPinyin = "Zhèchù gǔchéng yízhǐ jiànzhèng le qiānniánqián de fánhuá",
        wordChips = listOf("的:de", "千年前:qiānniánqián", "见证:jiànzhèng", "这处:Zhèchù", "古城:gǔchéng", "遗址:yízhǐ", "了:le", "繁华:fánhuá"),
        correctAnswer = "这处,古城,遗址,见证,了,千年前,的,繁华",
        illustrationRes = 0,
        audioToSpeak = "这处古城遗址见证了千年前的繁华。"
    ),
    Exercise(
        id = "u260_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di atas salju tertinggal jejak langkah hewan kecil.",
        targetHanzi = "雪地 上 留着 一串 小动物 走过 的 痕迹",
        targetPinyin = "Xuědì shàng liúzhe yíchuàn xiǎodòngwù zǒuguò de hénjì",
        wordChips = listOf("痕迹:hénjì", "走过:zǒuguò", "雪地:Xuědì", "小动物:xiǎodòngwù", "的:de", "上:shàng", "留着:liúzhe", "一串:yíchuàn"),
        correctAnswer = "雪地,上,留着,一串,小动物,走过,的,痕迹",
        audioToSpeak = "雪地上留着一串小动物走过的痕迹。"
    )
)

val bab260Stage3Part2Exercises = listOf(
    Exercise(
        id = "u260_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "痕迹",
        targetPinyin = "hénjì",
        targetTranslation = "jejak / bekas",
        correctAnswer = "jejak / bekas",
        audioToSpeak = "痕迹",
        pictureOptions = listOf(
            PictureOption("u260_s3_p2_p1_2", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u260_s3_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u260_s3_p2_p1_1", "jejak / bekas", "", R.drawable.art_search_magnifier, true),
            PictureOption("u260_s3_p2_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u260_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "由来",
        targetPinyin = "yóulái",
        targetTranslation = "asal mula / sejarah",
        correctAnswer = "asal mula / sejarah",
        audioToSpeak = "由来",
        pictureOptions = listOf(
            PictureOption("u260_s3_p2_p2_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u260_s3_p2_p2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u260_s3_p2_p2_1", "asal mula / sejarah", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u260_s3_p2_p2_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u260_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文明",
        targetPinyin = "wénmíng",
        targetTranslation = "peradaban / beradab",
        correctAnswer = "peradaban / beradab",
        audioToSpeak = "文明",
        pictureOptions = listOf(
            PictureOption("u260_s3_p2_q3_pc1_opt1", "peradaban / beradab", "", R.drawable.art_work_clipboard, true),
            PictureOption("u260_s3_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u260_s3_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u260_s3_p2_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u260_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文物",
        targetPinyin = "wénwù",
        targetTranslation = "benda cagar budaya / artefak",
        correctAnswer = "benda cagar budaya / artefak",
        audioToSpeak = "文物",
        pictureOptions = listOf(
            PictureOption("u260_s3_p2_q3_pc2_opt1", "benda cagar budaya / artefak", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u260_s3_p2_q3_pc2_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u260_s3_p2_q3_pc2_opt4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u260_s3_p2_q3_pc2_opt3", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u260_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u260_s3_p2_q3_1", "痕迹", "hénjì", "jejak / bekas"),
            MatchPairItem("u260_s3_p2_q3_2", "由来", "yóulái", "asal mula / sejarah"),
            MatchPairItem("u260_s3_p2_q3_3", "文明", "wénmíng", "peradaban / beradab"),
            MatchPairItem("u260_s3_p2_q3_4", "文物", "wénwù", "benda cagar budaya / artefak")
        )
    ),
    Exercise(
        id = "u260_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jejak / bekas",
        sentenceWithBlank = "痕迹 (________)",
        targetHanzi = "痕迹",
        targetPinyin = "hénjì",
        correctAnswer = "henji",
        keyboardKeys = listOf("h", "e", "n", "j", "i", "a", "o", "u", "b", "d", "g", "l"),
        audioToSpeak = "痕迹"
    ),
    Exercise(
        id = "u260_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asal mula / sejarah",
        sentenceWithBlank = "由来 (________)",
        targetHanzi = "由来",
        targetPinyin = "yóulái",
        correctAnswer = "youlai",
        keyboardKeys = listOf("y", "o", "u", "l", "a", "i", "e", "b", "d", "g", "h", "j"),
        audioToSpeak = "由来"
    ),
    Exercise(
        id = "u260_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 知道 端午节 吃 粽子 的 由来 吗",
        targetPinyin = "Nǐ zhīdào Duānwǔjié chī zòngzi de yóulái ma",
        targetTranslation = "Apakah kamu tahu asal mula tradisi makan bakcang saat Festival Perahu Naga?",
        options = listOf(
            "Apakah kamu tahu asal mula tradisi makan bakcang saat Festival Perahu Naga?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Apakah kamu tahu asal mula tradisi makan bakcang saat Festival Perahu Naga?",
        audioToSpeak = "你知道端午节吃粽子的由来吗。"
    ),
    Exercise(
        id = "u260_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 给 我们 讲了 这个 地名 的 由来",
        targetPinyin = "Lǎoshī gěi wǒmen jiǎngle zhège dìmíng de yóulái",
        targetTranslation = "Guru menceritakan asal mula nama tempat ini kepada kami.",
        options = listOf(
            "Guru menceritakan asal mula nama tempat ini kepada kami.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Guru menceritakan asal mula nama tempat ini kepada kami.",
        audioToSpeak = "老师给我们讲了这个地名的由来。"
    ),
    Exercise(
        id = "u260_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你 知道 端午节 吃 粽子 的 由来 吗",
        targetPinyin = "Nǐ zhīdào Duānwǔjié chī zòngzi de yóulái ma",
        targetTranslation = "Apakah kamu tahu asal mula tradisi makan bakcang saat Festival Perahu Naga?",
        sentenceWithBlank = "Arti dari 「痕迹」 adalah ________.",
        options = listOf("benda cagar budaya", "situs bersejarah", "peradaban", "jejak"),
        correctAnswer = "jejak",
        audioToSpeak = "你知道端午节吃粽子的由来吗。"
    ),
    Exercise(
        id = "u260_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Apakah kamu tahu asal mula tradisi makan bakcang saat Festival Perahu Naga?",
        targetHanzi = "你 知道 端午节 吃 粽子 的 由来 吗",
        targetPinyin = "Nǐ zhīdào Duānwǔjié chī zòngzi de yóulái ma",
        wordChips = listOf("的:de", "由来:yóulái", "端午节:Duānwǔjié", "粽子:zòngzi", "知道:zhīdào", "你:Nǐ", "吗:ma", "吃:chī"),
        correctAnswer = "你,知道,端午节,吃,粽子,的,由来,吗",
        illustrationRes = 0,
        audioToSpeak = "你知道端午节吃粽子的由来吗。"
    ),
    Exercise(
        id = "u260_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Guru menceritakan asal mula nama tempat ini kepada kami.",
        targetHanzi = "老师 给 我们 讲了 这个 地名 的 由来",
        targetPinyin = "Lǎoshī gěi wǒmen jiǎngle zhège dìmíng de yóulái",
        wordChips = listOf("讲了:jiǎngle", "我们:wǒmen", "的:de", "这个:zhège", "老师:Lǎoshī", "地名:dìmíng", "由来:yóulái", "给:gěi"),
        correctAnswer = "老师,给,我们,讲了,这个,地名,的,由来",
        audioToSpeak = "老师给我们讲了这个地名的由来。"
    )
)
