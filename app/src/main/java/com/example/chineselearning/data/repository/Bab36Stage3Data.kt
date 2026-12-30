package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 36 - Stage 3: Tenang, Lingkungan & Tempat
 * Kosakata: 安静 (ānjìng), 环境 (huánjìng), 地方 (dìfang)
 */

val bab36Stage3Part1Exercises = listOf(
    Exercise(
        id = "u36_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "图书馆里非常安静",
        targetPinyin = "Túshūguǎn lǐ fēicháng ānjìng",
        targetTranslation = "Di dalam perpustakaan sangat tenang.",
        dialogueSpeakerText = "这个地方环境真好",
        dialogueSpeakerPinyin = "Zhège dìfang huánjìng zhēn hǎo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("里:lǐ", "安静:ānjìng", "非常:fēicháng", "图书馆:Túshūguǎn"),
        correctAnswer = "图书馆,里,非常,安静",
        audioToSpeak = "图书馆里非常安静。"
    ),
    Exercise(
        id = "u36_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这个地方环境真好",
        targetPinyin = "Zhège dìfang huánjìng zhēn hǎo",
        targetTranslation = "Lingkungan tempat ini sungguh asri.",
        dialogueSpeakerText = "图书馆里非常安静",
        dialogueSpeakerPinyin = "Túshūguǎn lǐ fēicháng ānjìng",
        dialogueBlankIsFirst = false,
        wordChips = listOf("环境:huánjìng", "地方:dìfang", "好:hǎo", "这个:Zhège", "真:zhēn"),
        correctAnswer = "这个,地方,环境,真,好",
        audioToSpeak = "这个地方环境真好。"
    ),
    Exercise(
        id = "u36_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "图书馆里非常安静",
        targetPinyin = "Túshūguǎn lǐ fēicháng ānjìng",
        targetTranslation = "Di dalam perpustakaan sangat tenang.",
        sentenceWithBlank = "____ 里 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("图书馆:Túshūguǎn", "安静:ānjìng", "里:lǐ", "非常:fēicháng"),
        correctAnswer = "图书馆,安静",
        audioToSpeak = "图书馆里非常安静。"
    ),
    Exercise(
        id = "u36_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这个地方环境真好",
        targetPinyin = "Zhège dìfang huánjìng zhēn hǎo",
        targetTranslation = "Lingkungan tempat ini sungguh asri.",
        sentenceWithBlank = "____ 地方 环境 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这个:Zhège", "好:hǎo", "环境:huánjìng", "地方:dìfang"),
        correctAnswer = "这个,好",
        audioToSpeak = "这个地方环境真好。"
    ),
    Exercise(
        id = "u36_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "安静",
        targetPinyin = "ānjìng",
        targetTranslation = "tenang / hening",
        correctAnswer = "tenang / hening",
        audioToSpeak = "安静",
        pictureOptions = listOf(
            PictureOption("u36_s3_p1_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u36_s3_p1_p1_1", "tenang / hening", "", R.drawable.art_expr_shh_quiet, true),
            PictureOption("u36_s3_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u36_s3_p1_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u36_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "环境",
        targetPinyin = "huánjìng",
        targetTranslation = "lingkungan",
        correctAnswer = "lingkungan",
        audioToSpeak = "环境",
        pictureOptions = listOf(
            PictureOption("u36_s3_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u36_s3_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u36_s3_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u36_s3_p1_p2_1", "lingkungan", "", R.drawable.art_city_village, true)
        )
    ),
    Exercise(
        id = "u36_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "附近",
        targetPinyin = "fùjìn",
        targetTranslation = "di sekitar / dekat",
        correctAnswer = "di sekitar / dekat",
        audioToSpeak = "附近",
        pictureOptions = listOf(
            PictureOption("u36_s3_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u36_s3_p1_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u36_s3_p1_q3_pc1_opt2", "di sekitar / dekat", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u36_s3_p1_q3_pc1_opt4", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u36_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小区",
        targetPinyin = "xiǎoqū",
        targetTranslation = "kompleks perumahan",
        correctAnswer = "kompleks perumahan",
        audioToSpeak = "小区",
        pictureOptions = listOf(
            PictureOption("u36_s3_p1_q3_pc2_opt3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u36_s3_p1_q3_pc2_opt2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u36_s3_p1_q3_pc2_opt1", "kompleks perumahan", "", R.drawable.art_fam_home, true),
            PictureOption("u36_s3_p1_q3_pc2_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u36_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s3_p1_q3_1", "安静", "ānjìng", "tenang / hening"),
            MatchPairItem("u36_s3_p1_q3_2", "环境", "huánjìng", "lingkungan"),
            MatchPairItem("u36_s3_p1_q3_3", "附近", "fùjìn", "di sekitar / dekat"),
            MatchPairItem("u36_s3_p1_q3_4", "小区", "xiǎoqū", "kompleks perumahan")
        )
    ),
    Exercise(
        id = "u36_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tenang / hening",
        sentenceWithBlank = "安静 (________)",
        targetHanzi = "安静",
        targetPinyin = "ānjìng",
        correctAnswer = "anjing",
        keyboardKeys = listOf("a", "n", "j", "i", "g", "e", "o", "u", "b", "d", "h", "l"),
        audioToSpeak = "安静"
    ),
    Exercise(
        id = "u36_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lingkungan",
        sentenceWithBlank = "环境 (________)",
        targetHanzi = "环境",
        targetPinyin = "huánjìng",
        correctAnswer = "huanjing",
        keyboardKeys = listOf("h", "u", "a", "n", "j", "i", "g", "e", "o", "b", "d", "l"),
        audioToSpeak = "环境"
    ),
    Exercise(
        id = "u36_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "图书馆 里 非常 安静",
        targetPinyin = "Túshūguǎn lǐ fēicháng ānjìng",
        targetTranslation = "Di dalam perpustakaan sangat tenang.",
        options = listOf(
            "Di dalam perpustakaan sangat tenang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di dalam perpustakaan sangat tenang.",
        audioToSpeak = "图书馆里非常安静。"
    ),
    Exercise(
        id = "u36_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 地方 环境 真 好",
        targetPinyin = "Zhège dìfang huánjìng zhēn hǎo",
        targetTranslation = "Lingkungan tempat ini sungguh asri.",
        options = listOf(
            "Lingkungan tempat ini sungguh asri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Lingkungan tempat ini sungguh asri.",
        audioToSpeak = "这个地方环境真好。"
    ),
    Exercise(
        id = "u36_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "图书馆 里 非常 安静",
        targetPinyin = "Túshūguǎn lǐ fēicháng ānjìng",
        targetTranslation = "Di dalam perpustakaan sangat tenang.",
        sentenceWithBlank = "Di dalam perpustakaan sangat ________.",
        options = listOf("kompleks perumahan", "tangga", "tenang", "di sekitar"),
        correctAnswer = "tenang",
        audioToSpeak = "图书馆里非常安静。"
    ),
    Exercise(
        id = "u36_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam perpustakaan sangat tenang.",
        targetHanzi = "图书馆 里 非常 安静",
        targetPinyin = "Túshūguǎn lǐ fēicháng ānjìng",
        wordChips = listOf("里:lǐ", "安静:ānjìng", "非常:fēicháng", "图书馆:Túshūguǎn"),
        correctAnswer = "图书馆,里,非常,安静",
        illustrationRes = 0,
        audioToSpeak = "图书馆里非常安静。"
    ),
    Exercise(
        id = "u36_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Lingkungan tempat ini sungguh asri.",
        targetHanzi = "这个 地方 环境 真 好",
        targetPinyin = "Zhège dìfang huánjìng zhēn hǎo",
        wordChips = listOf("环境:huánjìng", "地方:dìfang", "好:hǎo", "这个:Zhège", "真:zhēn"),
        correctAnswer = "这个,地方,环境,真,好",
        audioToSpeak = "这个地方环境真好。"
    )
)

val bab36Stage3Part2Exercises = listOf(
    Exercise(
        id = "u36_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "环境",
        targetPinyin = "huánjìng",
        targetTranslation = "lingkungan",
        correctAnswer = "lingkungan",
        audioToSpeak = "环境",
        pictureOptions = listOf(
            PictureOption("u36_s3_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u36_s3_p2_p1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u36_s3_p2_p1_2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u36_s3_p2_p1_1", "lingkungan", "", R.drawable.art_city_village, true)
        )
    ),
    Exercise(
        id = "u36_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地方",
        targetPinyin = "dìfang",
        targetTranslation = "tempat",
        correctAnswer = "tempat",
        audioToSpeak = "地方",
        pictureOptions = listOf(
            PictureOption("u36_s3_p2_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u36_s3_p2_p2_4", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u36_s3_p2_p2_1", "tempat", "", R.drawable.art_city_plaza, true),
            PictureOption("u36_s3_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u36_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "附近",
        targetPinyin = "fùjìn",
        targetTranslation = "di sekitar / dekat",
        correctAnswer = "di sekitar / dekat",
        audioToSpeak = "附近",
        pictureOptions = listOf(
            PictureOption("u36_s3_p2_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u36_s3_p2_q3_pc1_opt3", "di sekitar / dekat", "", R.drawable.art_gram_pointer_near, true),
            PictureOption("u36_s3_p2_q3_pc1_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u36_s3_p2_q3_pc1_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u36_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小区",
        targetPinyin = "xiǎoqū",
        targetTranslation = "kompleks perumahan",
        correctAnswer = "kompleks perumahan",
        audioToSpeak = "小区",
        pictureOptions = listOf(
            PictureOption("u36_s3_p2_q3_pc2_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u36_s3_p2_q3_pc2_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u36_s3_p2_q3_pc2_opt2", "kompleks perumahan", "", R.drawable.art_fam_home, true),
            PictureOption("u36_s3_p2_q3_pc2_opt1", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u36_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u36_s3_p2_q3_1", "环境", "huánjìng", "lingkungan"),
            MatchPairItem("u36_s3_p2_q3_2", "地方", "dìfang", "tempat"),
            MatchPairItem("u36_s3_p2_q3_3", "附近", "fùjìn", "di sekitar / dekat"),
            MatchPairItem("u36_s3_p2_q3_4", "小区", "xiǎoqū", "kompleks perumahan")
        )
    ),
    Exercise(
        id = "u36_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lingkungan",
        sentenceWithBlank = "环境 (________)",
        targetHanzi = "环境",
        targetPinyin = "huánjìng",
        correctAnswer = "huanjing",
        keyboardKeys = listOf("h", "u", "a", "n", "j", "i", "g", "e", "o", "b", "d", "l"),
        audioToSpeak = "环境"
    ),
    Exercise(
        id = "u36_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tempat",
        sentenceWithBlank = "地方 (________)",
        targetHanzi = "地方",
        targetPinyin = "dìfang",
        correctAnswer = "difang",
        keyboardKeys = listOf("d", "i", "f", "a", "n", "g", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "地方"
    ),
    Exercise(
        id = "u36_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我很 喜欢在 安静的 环境里 看书 写字",
        targetPinyin = "Wǒhěn xǐhuanzài ānjìngde huánjìnglǐ kànshū xiězì",
        targetTranslation = "Saya sangat suka membaca dan menulis di lingkungan yang tenang.",
        options = listOf(
            "Saya sangat suka membaca dan menulis di lingkungan yang tenang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya sangat suka membaca dan menulis di lingkungan yang tenang.",
        audioToSpeak = "我很喜欢在安静的环境里看书写字。"
    ),
    Exercise(
        id = "u36_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个地方 风景优美 特别 适合 周末 放松",
        targetPinyin = "Zhègèdìfang fēngjǐngyōuměi tèbié shìhé zhōumò fàngsōng",
        targetTranslation = "Tempat ini pemandangannya indah, sangat cocok bersantai akhir pekan.",
        options = listOf(
            "Tempat ini pemandangannya indah, sangat cocok bersantai akhir pekan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tempat ini pemandangannya indah, sangat cocok bersantai akhir pekan.",
        audioToSpeak = "这个地方风景优美特别适合周末放松。"
    ),
    Exercise(
        id = "u36_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我很 喜欢在 安静的 环境里 看书 写字",
        targetPinyin = "Wǒhěn xǐhuanzài ānjìngde huánjìnglǐ kànshū xiězì",
        targetTranslation = "Saya sangat suka membaca dan menulis di lingkungan yang tenang.",
        sentenceWithBlank = "Saya sangat suka membaca dan menulis di ________ yang tenang.",
        options = listOf("di sekitar", "tangga", "lingkungan", "kompleks perumahan"),
        correctAnswer = "lingkungan",
        audioToSpeak = "我很喜欢在安静的环境里看书写字。"
    ),
    Exercise(
        id = "u36_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya sangat suka membaca dan menulis di lingkungan yang tenang.",
        targetHanzi = "我很 喜欢在 安静的 环境里 看书 写字",
        targetPinyin = "Wǒhěn xǐhuanzài ānjìngde huánjìnglǐ kànshū xiězì",
        wordChips = listOf("环境里:huánjìnglǐ", "看书:kànshū", "我很:Wǒhěn", "喜欢在:xǐhuanzài", "安静的:ānjìngde", "写字:xiězì"),
        correctAnswer = "我很,喜欢在,安静的,环境里,看书,写字",
        illustrationRes = 0,
        audioToSpeak = "我很喜欢在安静的环境里看书写字。"
    ),
    Exercise(
        id = "u36_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tempat ini pemandangannya indah, sangat cocok bersantai akhir pekan.",
        targetHanzi = "这个地方 风景优美 特别 适合 周末 放松",
        targetPinyin = "Zhègèdìfang fēngjǐngyōuměi tèbié shìhé zhōumò fàngsōng",
        wordChips = listOf("这个地方:Zhègèdìfang", "适合:shìhé", "特别:tèbié", "风景优美:fēngjǐngyōuměi", "周末:zhōumò", "放松:fàngsōng"),
        correctAnswer = "这个地方,风景优美,特别,适合,周末,放松",
        audioToSpeak = "这个地方风景优美特别适合周末放松。"
    )
)
