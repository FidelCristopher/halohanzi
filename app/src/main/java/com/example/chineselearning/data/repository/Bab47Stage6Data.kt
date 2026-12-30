package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 47 - Stage 6: Cerdas, Tekun & Ramah Hangat
 * Kosakata: 聪明 (cōngming), 认真 (rènzhēn), 热情 (rèqíng)
 */

val bab47Stage6Part1Exercises = listOf(
    Exercise(
        id = "u47_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个小朋友又聪明又礼貌",
        targetPinyin = "Zhègè xiǎopéngyou yòucōngming yòu lǐmào",
        targetTranslation = "Anak kecil ini selain cerdas juga sopan.",
        dialogueSpeakerText = "当地居民对游客非常热情",
        dialogueSpeakerPinyin = "Dāngdì jūmínduì yóukè fēicháng rèqíng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("这个:Zhègè", "又:yòu", "小朋友:xiǎopéngyou", "礼貌:lǐmào", "又聪明:yòucōngming"),
        correctAnswer = "这个,小朋友,又聪明,又,礼貌",
        audioToSpeak = "这个小朋友又聪明又礼貌。"
    ),
    Exercise(
        id = "u47_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "当地居民对游客非常热情",
        targetPinyin = "Dāngdì jūmínduì yóukè fēicháng rèqíng",
        targetTranslation = "Warga setempat sangat ramah terhadap wisatawan.",
        dialogueSpeakerText = "这个小朋友又聪明又礼貌",
        dialogueSpeakerPinyin = "Zhègè xiǎopéngyou yòucōngming yòu lǐmào",
        dialogueBlankIsFirst = false,
        wordChips = listOf("非常:fēicháng", "当地:Dāngdì", "热情:rèqíng", "居民对:jūmínduì", "游客:yóukè"),
        correctAnswer = "当地,居民对,游客,非常,热情",
        audioToSpeak = "当地居民对游客非常热情。"
    ),
    Exercise(
        id = "u47_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个小朋友又聪明又礼貌",
        targetPinyin = "Zhègè xiǎopéngyou yòucōngming yòu lǐmào",
        targetTranslation = "Anak kecil ini selain cerdas juga sopan.",
        sentenceWithBlank = "____ 小朋友 又聪明 又 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhègè", "礼貌:lǐmào", "又:yòu", "小朋友:xiǎopéngyou"),
        correctAnswer = "这个,礼貌",
        audioToSpeak = "这个小朋友又聪明又礼貌。"
    ),
    Exercise(
        id = "u47_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "当地居民对游客非常热情",
        targetPinyin = "Dāngdì jūmínduì yóukè fēicháng rèqíng",
        targetTranslation = "Warga setempat sangat ramah terhadap wisatawan.",
        sentenceWithBlank = "____ 居民对 游客 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("当地:Dāngdì", "热情:rèqíng", "非常:fēicháng", "居民对:jūmínduì"),
        correctAnswer = "当地,热情",
        audioToSpeak = "当地居民对游客非常热情。"
    ),
    Exercise(
        id = "u47_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聪明",
        targetPinyin = "cōngming",
        targetTranslation = "cerdas / pintar",
        correctAnswer = "cerdas / pintar",
        audioToSpeak = "聪明",
        pictureOptions = listOf(
            PictureOption("u47_s6_p1_p1_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u47_s6_p1_p1_1", "cerdas / pintar", "", R.drawable.art_edu_study, true),
            PictureOption("u47_s6_p1_p1_3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u47_s6_p1_p1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u47_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认真",
        targetPinyin = "rènzhēn",
        targetTranslation = "sungguh-sungguh / tekun",
        correctAnswer = "sungguh-sungguh / tekun",
        audioToSpeak = "认真",
        pictureOptions = listOf(
            PictureOption("u47_s6_p1_p2_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u47_s6_p1_p2_1", "sungguh-sungguh / tekun", "", R.drawable.art_work_clipboard, true),
            PictureOption("u47_s6_p1_p2_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u47_s6_p1_p2_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u47_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "音乐",
        targetPinyin = "yīnyuè",
        targetTranslation = "musik / melodi",
        correctAnswer = "musik / melodi",
        audioToSpeak = "音乐",
        pictureOptions = listOf(
            PictureOption("u47_s6_p1_q3_pc1_opt1", "musik / melodi", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u47_s6_p1_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u47_s6_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u47_s6_p1_q3_pc1_opt3", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u47_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚会",
        targetPinyin = "wǎnhuì",
        targetTranslation = "pesta gala malam",
        correctAnswer = "pesta gala malam",
        audioToSpeak = "晚会",
        pictureOptions = listOf(
            PictureOption("u47_s6_p1_q3_pc2_opt3", "pesta gala malam", "", R.drawable.art_social_party, true),
            PictureOption("u47_s6_p1_q3_pc2_opt2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u47_s6_p1_q3_pc2_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u47_s6_p1_q3_pc2_opt4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u47_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s6_p1_q3_1", "聪明", "cōngming", "cerdas / pintar"),
            MatchPairItem("u47_s6_p1_q3_2", "认真", "rènzhēn", "sungguh-sungguh / tekun"),
            MatchPairItem("u47_s6_p1_q3_3", "音乐", "yīnyuè", "musik / melodi"),
            MatchPairItem("u47_s6_p1_q3_4", "晚会", "wǎnhuì", "pesta gala malam")
        )
    ),
    Exercise(
        id = "u47_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "cerdas / pintar",
        sentenceWithBlank = "聪明 (________)",
        targetHanzi = "聪明",
        targetPinyin = "cōngming",
        correctAnswer = "congming",
        keyboardKeys = listOf("c", "o", "n", "g", "m", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "聪明"
    ),
    Exercise(
        id = "u47_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sungguh-sungguh / tekun",
        sentenceWithBlank = "认真 (________)",
        targetHanzi = "认真",
        targetPinyin = "rènzhēn",
        correctAnswer = "renzhen",
        keyboardKeys = listOf("r", "e", "n", "z", "h", "a", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "认真"
    ),
    Exercise(
        id = "u47_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 小朋友 又聪明 又 礼貌",
        targetPinyin = "Zhègè xiǎopéngyou yòucōngming yòu lǐmào",
        targetTranslation = "Anak kecil ini selain cerdas juga sopan.",
        options = listOf(
            "Anak kecil ini selain cerdas juga sopan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Anak kecil ini selain cerdas juga sopan.",
        audioToSpeak = "这个小朋友又聪明又礼貌。"
    ),
    Exercise(
        id = "u47_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "当地 居民对 游客 非常 热情",
        targetPinyin = "Dāngdì jūmínduì yóukè fēicháng rèqíng",
        targetTranslation = "Warga setempat sangat ramah terhadap wisatawan.",
        options = listOf(
            "Warga setempat sangat ramah terhadap wisatawan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Warga setempat sangat ramah terhadap wisatawan.",
        audioToSpeak = "当地居民对游客非常热情。"
    ),
    Exercise(
        id = "u47_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这个 小朋友 又聪明 又 礼貌",
        targetPinyin = "Zhègè xiǎopéngyou yòucōngming yòu lǐmào",
        targetTranslation = "Anak kecil ini selain cerdas juga sopan.",
        sentenceWithBlank = "Anak kecil ini selain ________ juga sopan.",
        options = listOf("pesta gala malam", "acara pertunjukan", "cerdas", "musik"),
        correctAnswer = "cerdas",
        audioToSpeak = "这个小朋友又聪明又礼貌。"
    ),
    Exercise(
        id = "u47_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Anak kecil ini selain cerdas juga sopan.",
        targetHanzi = "这个 小朋友 又聪明 又 礼貌",
        targetPinyin = "Zhègè xiǎopéngyou yòucōngming yòu lǐmào",
        wordChips = listOf("这个:Zhègè", "又:yòu", "小朋友:xiǎopéngyou", "礼貌:lǐmào", "又聪明:yòucōngming"),
        correctAnswer = "这个,小朋友,又聪明,又,礼貌",
        illustrationRes = 0,
        audioToSpeak = "这个小朋友又聪明又礼貌。"
    ),
    Exercise(
        id = "u47_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Warga setempat sangat ramah terhadap wisatawan.",
        targetHanzi = "当地 居民对 游客 非常 热情",
        targetPinyin = "Dāngdì jūmínduì yóukè fēicháng rèqíng",
        wordChips = listOf("非常:fēicháng", "当地:Dāngdì", "热情:rèqíng", "居民对:jūmínduì", "游客:yóukè"),
        correctAnswer = "当地,居民对,游客,非常,热情",
        audioToSpeak = "当地居民对游客非常热情。"
    )
)

val bab47Stage6Part2Exercises = listOf(
    Exercise(
        id = "u47_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "认真",
        targetPinyin = "rènzhēn",
        targetTranslation = "sungguh-sungguh / tekun",
        correctAnswer = "sungguh-sungguh / tekun",
        audioToSpeak = "认真",
        pictureOptions = listOf(
            PictureOption("u47_s6_p2_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u47_s6_p2_p1_1", "sungguh-sungguh / tekun", "", R.drawable.art_edu_study, true),
            PictureOption("u47_s6_p2_p1_3", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u47_s6_p2_p1_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u47_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "热情",
        targetPinyin = "rèqíng",
        targetTranslation = "ramah hangat",
        correctAnswer = "ramah hangat",
        audioToSpeak = "热情",
        pictureOptions = listOf(
            PictureOption("u47_s6_p2_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u47_s6_p2_p2_1", "ramah hangat", "", R.drawable.art_rel_care, true),
            PictureOption("u47_s6_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u47_s6_p2_p2_4", "pilot", "", R.drawable.art_person_pilot, false)
        )
    ),
    Exercise(
        id = "u47_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "音乐",
        targetPinyin = "yīnyuè",
        targetTranslation = "musik / melodi",
        correctAnswer = "musik / melodi",
        audioToSpeak = "音乐",
        pictureOptions = listOf(
            PictureOption("u47_s6_p2_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u47_s6_p2_q3_pc1_opt1", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u47_s6_p2_q3_pc1_opt2", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u47_s6_p2_q3_pc1_opt3", "musik / melodi", "", R.drawable.art_digi_music_sing, true)
        )
    ),
    Exercise(
        id = "u47_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚会",
        targetPinyin = "wǎnhuì",
        targetTranslation = "pesta gala malam",
        correctAnswer = "pesta gala malam",
        audioToSpeak = "晚会",
        pictureOptions = listOf(
            PictureOption("u47_s6_p2_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u47_s6_p2_q3_pc2_opt1", "pesta gala malam", "", R.drawable.art_social_party, true),
            PictureOption("u47_s6_p2_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u47_s6_p2_q3_pc2_opt2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u47_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s6_p2_q3_1", "认真", "rènzhēn", "sungguh-sungguh / tekun"),
            MatchPairItem("u47_s6_p2_q3_2", "热情", "rèqíng", "ramah hangat"),
            MatchPairItem("u47_s6_p2_q3_3", "音乐", "yīnyuè", "musik / melodi"),
            MatchPairItem("u47_s6_p2_q3_4", "晚会", "wǎnhuì", "pesta gala malam")
        )
    ),
    Exercise(
        id = "u47_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sungguh-sungguh / tekun",
        sentenceWithBlank = "认真 (________)",
        targetHanzi = "认真",
        targetPinyin = "rènzhēn",
        correctAnswer = "renzhen",
        keyboardKeys = listOf("r", "e", "n", "z", "h", "a", "i", "o", "u", "b", "d", "g"),
        audioToSpeak = "认真"
    ),
    Exercise(
        id = "u47_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ramah hangat",
        sentenceWithBlank = "热情 (________)",
        targetHanzi = "热情",
        targetPinyin = "rèqíng",
        correctAnswer = "reqing",
        keyboardKeys = listOf("r", "e", "q", "i", "n", "g", "a", "o", "u", "b", "d", "h"),
        audioToSpeak = "热情"
    ),
    Exercise(
        id = "u47_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她不仅 天资聪明 而且做任何 事情都 非常认真 细致",
        targetPinyin = "Tābùjǐn tiānzīcōngming érqiězuòrènhé shìqingdōu fēichángrènzhēn xìzhì",
        targetTranslation = "Ia bukan hanya cerdas tapi juga selalu tekun dan teliti dalam segala hal.",
        options = listOf(
            "Ia bukan hanya cerdas tapi juga selalu tekun dan teliti dalam segala hal.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ia bukan hanya cerdas tapi juga selalu tekun dan teliti dalam segala hal.",
        audioToSpeak = "她不仅天资聪明而且做任何事情都非常认真细致。"
    ),
    Exercise(
        id = "u47_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "刚搬到新 社区热情的 邻居就 送来了自己 烤的小 饼干",
        targetPinyin = "Gāngbāndàoxīn shèqūrèqíngde línjūjiù sòngláilezìjǐ kǎodexiǎo bǐnggān",
        targetTranslation = "Baru pindah ke kompleks baru, tetangga yang ramah langsung mengantar kue buatan sendiri.",
        options = listOf(
            "Baru pindah ke kompleks baru, tetangga yang ramah langsung mengantar kue buatan sendiri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Baru pindah ke kompleks baru, tetangga yang ramah langsung mengantar kue buatan sendiri.",
        audioToSpeak = "刚搬到新社区热情的邻居就送来了自己烤的小饼干。"
    ),
    Exercise(
        id = "u47_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她不仅 天资聪明 而且做任何 事情都 非常认真 细致",
        targetPinyin = "Tābùjǐn tiānzīcōngming érqiězuòrènhé shìqingdōu fēichángrènzhēn xìzhì",
        targetTranslation = "Ia bukan hanya cerdas tapi juga selalu tekun dan teliti dalam segala hal.",
        sentenceWithBlank = "Arti dari 「认真」 adalah ________.",
        options = listOf("acara pertunjukan", "musik", "sungguh-sungguh", "pesta gala malam"),
        correctAnswer = "sungguh-sungguh",
        audioToSpeak = "她不仅天资聪明而且做任何事情都非常认真细致。"
    ),
    Exercise(
        id = "u47_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia bukan hanya cerdas tapi juga selalu tekun dan teliti dalam segala hal.",
        targetHanzi = "她不仅 天资聪明 而且做任何 事情都 非常认真 细致",
        targetPinyin = "Tābùjǐn tiānzīcōngming érqiězuòrènhé shìqingdōu fēichángrènzhēn xìzhì",
        wordChips = listOf("事情都:shìqingdōu", "她不仅:Tābùjǐn", "非常认真:fēichángrènzhēn", "而且做任何:érqiězuòrènhé", "天资聪明:tiānzīcōngming", "细致:xìzhì"),
        correctAnswer = "她不仅,天资聪明,而且做任何,事情都,非常认真,细致",
        illustrationRes = 0,
        audioToSpeak = "她不仅天资聪明而且做任何事情都非常认真细致。"
    ),
    Exercise(
        id = "u47_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Baru pindah ke kompleks baru, tetangga yang ramah langsung mengantar kue buatan sendiri.",
        targetHanzi = "刚搬到新 社区热情的 邻居就 送来了自己 烤的小 饼干",
        targetPinyin = "Gāngbāndàoxīn shèqūrèqíngde línjūjiù sòngláilezìjǐ kǎodexiǎo bǐnggān",
        wordChips = listOf("邻居就:línjūjiù", "刚搬到新:Gāngbāndàoxīn", "饼干:bǐnggān", "社区热情的:shèqūrèqíngde", "送来了自己:sòngláilezìjǐ", "烤的小:kǎodexiǎo"),
        correctAnswer = "刚搬到新,社区热情的,邻居就,送来了自己,烤的小,饼干",
        audioToSpeak = "刚搬到新社区热情的邻居就送来了自己烤的小饼干。"
    )
)
