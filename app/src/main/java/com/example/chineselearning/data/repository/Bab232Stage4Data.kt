package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 232 - Stage 4: Kapasitas, Seri & Manufaktur
 * Kosakata: 容量 (róngliàng), 系列 (xìliè), 制 (zhì)
 */

val bab232Stage4Part1Exercises = listOf(
    Exercise(
        id = "u232_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这部新手机的电池容量很大",
        targetPinyin = "Zhèbù xīn shǒujī de diànchí róngliàng hěn dà",
        targetTranslation = "Kapasitas baterai ponsel baru ini sangat besar.",
        dialogueSpeakerText = "品牌推出了一系列环保产品",
        dialogueSpeakerPinyin = "Pǐnpái tuīchū le yí xìliè huánbǎo chǎnpǐn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("的:de", "容量:róngliàng", "电池:diànchí", "手机:shǒujī", "大:dà", "很:hěn", "这部:Zhèbù", "新:xīn"),
        correctAnswer = "这部,新,手机,的,电池,容量,很,大",
        audioToSpeak = "这部新手机的电池容量很大。"
    ),
    Exercise(
        id = "u232_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "品牌推出了一系列环保产品",
        targetPinyin = "Pǐnpái tuīchū le yí xìliè huánbǎo chǎnpǐn",
        targetTranslation = "Merek tersebut meluncurkan satu seri produk ramah lingkungan.",
        dialogueSpeakerText = "这部新手机的电池容量很大",
        dialogueSpeakerPinyin = "Zhèbù xīn shǒujī de diànchí róngliàng hěn dà",
        dialogueBlankIsFirst = false,
        wordChips = listOf("产品:chǎnpǐn", "了:le", "推出:tuīchū", "一:yí", "品牌:Pǐnpái", "系列:xìliè", "环保:huánbǎo"),
        correctAnswer = "品牌,推出,了,一,系列,环保,产品",
        audioToSpeak = "品牌推出了一系列环保产品。"
    ),
    Exercise(
        id = "u232_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这部新手机的电池容量很大",
        targetPinyin = "Zhèbù xīn shǒujī de diànchí róngliàng hěn dà",
        targetTranslation = "Kapasitas baterai ponsel baru ini sangat besar.",
        sentenceWithBlank = "____ 新 手机 的 电池 容量 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这部:Zhèbù", "大:dà", "的:de", "容量:róngliàng"),
        correctAnswer = "这部,大",
        audioToSpeak = "这部新手机的电池容量很大。"
    ),
    Exercise(
        id = "u232_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "品牌推出了一系列环保产品",
        targetPinyin = "Pǐnpái tuīchū le yí xìliè huánbǎo chǎnpǐn",
        targetTranslation = "Merek tersebut meluncurkan satu seri produk ramah lingkungan.",
        sentenceWithBlank = "____ 推出 了 一 系列 环保 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("品牌:Pǐnpái", "产品:chǎnpǐn", "了:le", "推出:tuīchū"),
        correctAnswer = "品牌,产品",
        audioToSpeak = "品牌推出了一系列环保产品。"
    ),
    Exercise(
        id = "u232_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "容量",
        targetPinyin = "róngliàng",
        targetTranslation = "kapasitas",
        correctAnswer = "kapasitas",
        audioToSpeak = "容量",
        pictureOptions = listOf(
            PictureOption("u232_s4_p1_p1_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u232_s4_p1_p1_2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u232_s4_p1_p1_4", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u232_s4_p1_p1_1", "kapasitas", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u232_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "系列",
        targetPinyin = "xìliè",
        targetTranslation = "seri",
        correctAnswer = "seri",
        audioToSpeak = "系列",
        pictureOptions = listOf(
            PictureOption("u232_s4_p1_p2_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u232_s4_p1_p2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u232_s4_p1_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u232_s4_p1_p2_1", "seri", "", R.drawable.art_edu_study, true)
        )
    ),
    Exercise(
        id = "u232_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "材质",
        targetPinyin = "cáizhì",
        targetTranslation = "bahan dan tekstur",
        correctAnswer = "bahan dan tekstur",
        audioToSpeak = "材质",
        pictureOptions = listOf(
            PictureOption("u232_s4_p1_q3_pc1_opt3", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u232_s4_p1_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u232_s4_p1_q3_pc1_opt2", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u232_s4_p1_q3_pc1_opt1", "bahan dan tekstur", "", R.drawable.art_work_materials, true)
        )
    ),
    Exercise(
        id = "u232_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原材料",
        targetPinyin = "yuáncáiliào",
        targetTranslation = "bahan mentah",
        correctAnswer = "bahan mentah",
        audioToSpeak = "原材料",
        pictureOptions = listOf(
            PictureOption("u232_s4_p1_q3_pc2_opt4", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u232_s4_p1_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u232_s4_p1_q3_pc2_opt2", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u232_s4_p1_q3_pc2_opt1", "bahan mentah", "", R.drawable.art_work_materials, true)
        )
    ),
    Exercise(
        id = "u232_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u232_s4_p1_q3_1", "容量", "róngliàng", "kapasitas"),
            MatchPairItem("u232_s4_p1_q3_2", "系列", "xìliè", "seri"),
            MatchPairItem("u232_s4_p1_q3_3", "材质", "cáizhì", "bahan dan tekstur"),
            MatchPairItem("u232_s4_p1_q3_4", "原材料", "yuáncáiliào", "bahan mentah")
        )
    ),
    Exercise(
        id = "u232_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kapasitas",
        sentenceWithBlank = "容量 (________)",
        targetHanzi = "容量",
        targetPinyin = "róngliàng",
        correctAnswer = "rongliang",
        keyboardKeys = listOf("r", "o", "n", "g", "l", "i", "a", "e", "u", "b", "d", "h"),
        audioToSpeak = "容量"
    ),
    Exercise(
        id = "u232_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seri",
        sentenceWithBlank = "系列 (________)",
        targetHanzi = "系列",
        targetPinyin = "xìliè",
        correctAnswer = "xilie",
        keyboardKeys = listOf("x", "i", "l", "e", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "系列"
    ),
    Exercise(
        id = "u232_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这部 新 手机 的 电池 容量 很 大",
        targetPinyin = "Zhèbù xīn shǒujī de diànchí róngliàng hěn dà",
        targetTranslation = "Kapasitas baterai ponsel baru ini sangat besar.",
        options = listOf(
            "Kapasitas baterai ponsel baru ini sangat besar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kapasitas baterai ponsel baru ini sangat besar.",
        audioToSpeak = "这部新手机的电池容量很大。"
    ),
    Exercise(
        id = "u232_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "品牌 推出 了 一 系列 环保 产品",
        targetPinyin = "Pǐnpái tuīchū le yí xìliè huánbǎo chǎnpǐn",
        targetTranslation = "Merek tersebut meluncurkan satu seri produk ramah lingkungan.",
        options = listOf(
            "Merek tersebut meluncurkan satu seri produk ramah lingkungan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Merek tersebut meluncurkan satu seri produk ramah lingkungan.",
        audioToSpeak = "品牌推出了一系列环保产品。"
    ),
    Exercise(
        id = "u232_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这部 新 手机 的 电池 容量 很 大",
        targetPinyin = "Zhèbù xīn shǒujī de diànchí róngliàng hěn dà",
        targetTranslation = "Kapasitas baterai ponsel baru ini sangat besar.",
        sentenceWithBlank = "________ baterai ponsel baru ini sangat besar.",
        options = listOf("bahan dan tekstur", "kapasitas", "bahan mentah", "bahan baku"),
        correctAnswer = "kapasitas",
        audioToSpeak = "这部新手机的电池容量很大。"
    ),
    Exercise(
        id = "u232_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kapasitas baterai ponsel baru ini sangat besar.",
        targetHanzi = "这部 新 手机 的 电池 容量 很 大",
        targetPinyin = "Zhèbù xīn shǒujī de diànchí róngliàng hěn dà",
        wordChips = listOf("的:de", "容量:róngliàng", "电池:diànchí", "手机:shǒujī", "大:dà", "很:hěn", "这部:Zhèbù", "新:xīn"),
        correctAnswer = "这部,新,手机,的,电池,容量,很,大",
        illustrationRes = 0,
        audioToSpeak = "这部新手机的电池容量很大。"
    ),
    Exercise(
        id = "u232_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Merek tersebut meluncurkan satu seri produk ramah lingkungan.",
        targetHanzi = "品牌 推出 了 一 系列 环保 产品",
        targetPinyin = "Pǐnpái tuīchū le yí xìliè huánbǎo chǎnpǐn",
        wordChips = listOf("产品:chǎnpǐn", "了:le", "推出:tuīchū", "一:yí", "品牌:Pǐnpái", "系列:xìliè", "环保:huánbǎo"),
        correctAnswer = "品牌,推出,了,一,系列,环保,产品",
        audioToSpeak = "品牌推出了一系列环保产品。"
    )
)

val bab232Stage4Part2Exercises = listOf(
    Exercise(
        id = "u232_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "系列",
        targetPinyin = "xìliè",
        targetTranslation = "seri",
        correctAnswer = "seri",
        audioToSpeak = "系列",
        pictureOptions = listOf(
            PictureOption("u232_s4_p2_p1_1", "seri", "", R.drawable.art_tour_travel, true),
            PictureOption("u232_s4_p2_p1_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u232_s4_p2_p1_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u232_s4_p2_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u232_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "制",
        targetPinyin = "zhì",
        targetTranslation = "memproduksi",
        correctAnswer = "memproduksi",
        audioToSpeak = "制",
        pictureOptions = listOf(
            PictureOption("u232_s4_p2_p2_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u232_s4_p2_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u232_s4_p2_p2_3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u232_s4_p2_p2_1", "memproduksi", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u232_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "材质",
        targetPinyin = "cáizhì",
        targetTranslation = "bahan dan tekstur",
        correctAnswer = "bahan dan tekstur",
        audioToSpeak = "材质",
        pictureOptions = listOf(
            PictureOption("u232_s4_p2_q3_pc1_opt1", "bahan dan tekstur", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s4_p2_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u232_s4_p2_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u232_s4_p2_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u232_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原材料",
        targetPinyin = "yuáncáiliào",
        targetTranslation = "bahan mentah",
        correctAnswer = "bahan mentah",
        audioToSpeak = "原材料",
        pictureOptions = listOf(
            PictureOption("u232_s4_p2_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u232_s4_p2_q3_pc2_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u232_s4_p2_q3_pc2_opt3", "bahan mentah", "", R.drawable.art_work_materials, true),
            PictureOption("u232_s4_p2_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u232_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u232_s4_p2_q3_1", "系列", "xìliè", "seri"),
            MatchPairItem("u232_s4_p2_q3_2", "制", "zhì", "memproduksi"),
            MatchPairItem("u232_s4_p2_q3_3", "材质", "cáizhì", "bahan dan tekstur"),
            MatchPairItem("u232_s4_p2_q3_4", "原材料", "yuáncáiliào", "bahan mentah")
        )
    ),
    Exercise(
        id = "u232_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "seri",
        sentenceWithBlank = "系列 (________)",
        targetHanzi = "系列",
        targetPinyin = "xìliè",
        correctAnswer = "xilie",
        keyboardKeys = listOf("x", "i", "l", "e", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "系列"
    ),
    Exercise(
        id = "u232_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memproduksi",
        sentenceWithBlank = "制 (________)",
        targetHanzi = "制",
        targetPinyin = "zhì",
        correctAnswer = "zhi",
        keyboardKeys = listOf("z", "h", "i", "a", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "制"
    ),
    Exercise(
        id = "u232_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这把 椅子 是 用 竹子 制成 的",
        targetPinyin = "Zhèbǎ yǐzi shì yòng zhúzi zhìchéng de",
        targetTranslation = "Kursi ini diproduksi menggunakan bahan bambu.",
        options = listOf(
            "Kursi ini diproduksi menggunakan bahan bambu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kursi ini diproduksi menggunakan bahan bambu.",
        audioToSpeak = "这把椅子是用竹子制成的。"
    ),
    Exercise(
        id = "u232_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "硬盘 容量 不够 了 得 清理 文件",
        targetPinyin = "Yìngpán róngliàng búgòu le děi qīnglǐ wénjiàn",
        targetTranslation = "Kapasitas hard disk sudah tidak cukup, harus membersihkan berkas.",
        options = listOf(
            "Kapasitas hard disk sudah tidak cukup, harus membersihkan berkas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kapasitas hard disk sudah tidak cukup, harus membersihkan berkas.",
        audioToSpeak = "硬盘容量不够了得清理文件。"
    ),
    Exercise(
        id = "u232_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这把 椅子 是 用 竹子 制成 的",
        targetPinyin = "Zhèbǎ yǐzi shì yòng zhúzi zhìchéng de",
        targetTranslation = "Kursi ini diproduksi menggunakan bahan bambu.",
        sentenceWithBlank = "Arti dari 「系列」 adalah ________.",
        options = listOf("bahan dan tekstur", "bahan mentah", "seri", "bahan baku"),
        correctAnswer = "seri",
        audioToSpeak = "这把椅子是用竹子制成的。"
    ),
    Exercise(
        id = "u232_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kursi ini diproduksi menggunakan bahan bambu.",
        targetHanzi = "这把 椅子 是 用 竹子 制成 的",
        targetPinyin = "Zhèbǎ yǐzi shì yòng zhúzi zhìchéng de",
        wordChips = listOf("是:shì", "的:de", "竹子:zhúzi", "用:yòng", "椅子:yǐzi", "这把:Zhèbǎ", "制成:zhìchéng"),
        correctAnswer = "这把,椅子,是,用,竹子,制成,的",
        illustrationRes = 0,
        audioToSpeak = "这把椅子是用竹子制成的。"
    ),
    Exercise(
        id = "u232_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kapasitas hard disk sudah tidak cukup, harus membersihkan berkas.",
        targetHanzi = "硬盘 容量 不够 了 得 清理 文件",
        targetPinyin = "Yìngpán róngliàng búgòu le děi qīnglǐ wénjiàn",
        wordChips = listOf("清理:qīnglǐ", "得:děi", "了:le", "容量:róngliàng", "不够:búgòu", "硬盘:Yìngpán", "文件:wénjiàn"),
        correctAnswer = "硬盘,容量,不够,了,得,清理,文件",
        audioToSpeak = "硬盘容量不够了得清理文件。"
    )
)
