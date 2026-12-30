package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab201Stage5Part1Exercises = listOf(
    Exercise(
        id = "u201_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她现在担任总经理的行政助理",
        targetPinyin = "Tā xiànzài dānrèn zǒngjīnglǐ de xíngzhèng zhùlǐ",
        targetTranslation = "Dia sekarang menjabat asisten administrasi direktur utama.",
        dialogueSpeakerText = "小王细心能干是我的得力助手",
        dialogueSpeakerPinyin = "XiǎoWáng xìxīn nénggàn shì wǒ de délì zhùshǒu",
        dialogueBlankIsFirst = true,
        wordChips = listOf("现在:xiànzài", "她:Tā", "担任:dānrèn", "行政:xíngzhèng", "总经理:zǒngjīnglǐ", "的:de", "助理:zhùlǐ"),
        correctAnswer = "她,现在,担任,总经理,的,行政,助理",
        audioToSpeak = "她现在担任总经理的行政助理"
    ),
    Exercise(
        id = "u201_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小王细心能干是我的得力助手",
        targetPinyin = "XiǎoWáng xìxīn nénggàn shì wǒ de délì zhùshǒu",
        targetTranslation = "Xiao Wang teliti dan cakap, dia asisten andalanku.",
        dialogueSpeakerText = "她现在担任总经理的行政助理",
        dialogueSpeakerPinyin = "Tā xiànzài dānrèn zǒngjīnglǐ de xíngzhèng zhùlǐ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("我:wǒ", "得力:délì", "的:de", "小王:XiǎoWáng", "助手:zhùshǒu", "能干:nénggàn", "细心:xìxīn", "是:shì"),
        correctAnswer = "小王,细心,能干,是,我,的,得力,助手",
        audioToSpeak = "小王细心能干是我的得力助手"
    ),
    Exercise(
        id = "u201_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她现在担任总经理的行政助理",
        targetPinyin = "Tā xiànzài dānrèn zǒngjīnglǐ de xíngzhèng zhùlǐ",
        targetTranslation = "Dia sekarang menjabat asisten administrasi direktur utama.",
        sentenceWithBlank = "____ 现在 担任 总经理 的 行政 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "助理:zhùlǐ", "现在:xiànzài", "担任:dānrèn"),
        correctAnswer = "她,助理",
        audioToSpeak = "她现在担任总经理的行政助理"
    ),
    Exercise(
        id = "u201_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小王细心能干是我的得力助手",
        targetPinyin = "XiǎoWáng xìxīn nénggàn shì wǒ de délì zhùshǒu",
        targetTranslation = "Xiao Wang teliti dan cakap, dia asisten andalanku.",
        sentenceWithBlank = "____ 细心 能干 是 我 的 得力 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小王:XiǎoWáng", "助手:zhùshǒu", "我:wǒ", "得力:délì"),
        correctAnswer = "小王,助手",
        audioToSpeak = "小王细心能干是我的得力助手"
    ),
    Exercise(
        id = "u201_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "助理",
        targetPinyin = "zhùlǐ",
        targetTranslation = "asisten (jabatan)",
        correctAnswer = "asisten (jabatan)",
        audioToSpeak = "助理",
        pictureOptions = listOf(
            PictureOption("u201_s5_p1_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u201_s5_p1_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u201_s5_p1_opt1_1", "asisten (jabatan)", "", R.drawable.art_work_office, true),
            PictureOption("u201_s5_p1_opt1_4", "jaket", "", R.drawable.art_cloth_coat, false)
        )
    ),

    Exercise(
        id = "u201_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "助手",
        targetPinyin = "zhùshǒu",
        targetTranslation = "asisten / tangan kanan",
        correctAnswer = "asisten / tangan kanan",
        audioToSpeak = "助手",
        pictureOptions = listOf(
            PictureOption("u201_s5_p1_opt2_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u201_s5_p1_opt2_1", "asisten / tangan kanan", "", R.drawable.art_work_office, true),
            PictureOption("u201_s5_p1_opt2_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u201_s5_p1_opt2_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u201_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "祝福",
        targetPinyin = "zhùfú",
        targetTranslation = "mendoakan / ucapan selamat",
        correctAnswer = "mendoakan / ucapan selamat",
        audioToSpeak = "祝福",
        pictureOptions = listOf(
            PictureOption("u201_s5_p1_q3_pc1_opt3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u201_s5_p1_q3_pc1_opt1", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u201_s5_p1_q3_pc1_opt2", "mendoakan / ucapan selamat", "", R.drawable.art_rel_care, true),
            PictureOption("u201_s5_p1_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u201_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u201_s5_p1_m3_1", "助理", "zhùlǐ", "asisten (jabatan)"),
            MatchPairItem("u201_s5_p1_m3_2", "助手", "zhùshǒu", "asisten / tangan kanan"),
            MatchPairItem("u201_s5_p1_m3_3", "祝福", "zhùfú", "mendoakan / ucapan selamat")
        )
    ),

    Exercise(
        id = "u201_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asisten (jabatan)",
        sentenceWithBlank = "助理 (________)",
        targetHanzi = "助理",
        targetPinyin = "zhùlǐ",
        correctAnswer = "zhuli",
        keyboardKeys = listOf("z", "h", "u", "l", "i", "a", "e", "o", "n", "g", "s", "t"),
        audioToSpeak = "助理"
    ),

    Exercise(
        id = "u201_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asisten / tangan kanan",
        sentenceWithBlank = "助手 (________)",
        targetHanzi = "助手",
        targetPinyin = "zhùshǒu",
        correctAnswer = "zhushou",
        keyboardKeys = listOf("z", "h", "u", "s", "o", "a", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "助手"
    ),

    Exercise(
        id = "u201_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 现在 担任 总经理 的 行政 助理",
        targetPinyin = "Tā xiànzài dānrèn zǒngjīnglǐ de xíngzhèng zhùlǐ",
        targetTranslation = "Dia sekarang menjabat asisten administrasi direktur utama.",
        correctAnswer = "Dia sekarang menjabat asisten administrasi direktur utama.",
        audioToSpeak = "她现在担任总经理的行政助理",
        options = listOf(
            "Dia sekarang menjabat asisten administrasi direktur utama.",
            "Pos pertolongan ini membantu banyak orang yang membutuhkan.",
            "Terima kasih telah membantuku menyelesaikan acara ini.",
            "Kita bisa memanfaatkan kamus untuk memahami kosakata baru."
        )
    ),

    Exercise(
        id = "u201_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小王 细心 能干 是 我 的 得力 助手",
        targetPinyin = "XiǎoWáng xìxīn nénggàn shì wǒ de délì zhùshǒu",
        targetTranslation = "Xiao Wang teliti dan cakap, dia asisten andalanku.",
        correctAnswer = "Xiao Wang teliti dan cakap, dia asisten andalanku.",
        illustrationRes = 0,
        audioToSpeak = "小王细心能干是我的得力助手",
        options = listOf(
            "Xiao Wang teliti dan cakap, dia asisten andalanku.",
            "Saya tulus mendoakan kalian selalu bahagia.",
            "Teman-teman beramai-ramai mengirim ucapan selamat ulang tahun.",
            "Semoga semua orang sehat di tahun yang baru."
        )
    ),

    Exercise(
        id = "u201_s5_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia sekarang menjabat asisten administrasi direktur utama.",
        targetHanzi = "她 现在 担任 总经理 的 行政 助理",
        targetPinyin = "Tā xiànzài dānrèn zǒngjīnglǐ de xíngzhèng zhùlǐ",
        wordChips = listOf("现在:xiànzài", "她:Tā", "担任:dānrèn", "行政:xíngzhèng", "总经理:zǒngjīnglǐ", "的:de", "助理:zhùlǐ"),
        correctAnswer = "她,现在,担任,总经理,的,行政,助理",
        illustrationRes = 0,
        audioToSpeak = "她现在担任总经理的行政助理"
    ),

    Exercise(
        id = "u201_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Xiao Wang teliti dan cakap, dia asisten andalanku.",
        targetHanzi = "小王 细心 能干 是 我 的 得力 助手",
        targetPinyin = "XiǎoWáng xìxīn nénggàn shì wǒ de délì zhùshǒu",
        wordChips = listOf("我:wǒ", "得力:délì", "的:de", "小王:XiǎoWáng", "助手:zhùshǒu", "能干:nénggàn", "细心:xìxīn", "是:shì"),
        correctAnswer = "小王,细心,能干,是,我,的,得力,助手",
        audioToSpeak = "小王细心能干是我的得力助手"
    )
)

val bab201Stage5Part2Exercises = listOf(
    Exercise(
        id = "u201_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "助手",
        targetPinyin = "zhùshǒu",
        targetTranslation = "asisten / tangan kanan",
        correctAnswer = "asisten / tangan kanan",
        audioToSpeak = "助手",
        pictureOptions = listOf(
            PictureOption("u201_s5_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u201_s5_p2_opt1_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u201_s5_p2_opt1_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u201_s5_p2_opt1_1", "asisten / tangan kanan", "", R.drawable.art_work_office, true)
        )
    ),

    Exercise(
        id = "u201_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "祝福",
        targetPinyin = "zhùfú",
        targetTranslation = "mendoakan / ucapan selamat",
        correctAnswer = "mendoakan / ucapan selamat",
        audioToSpeak = "祝福",
        pictureOptions = listOf(
            PictureOption("u201_s5_p2_opt2_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u201_s5_p2_opt2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u201_s5_p2_opt2_1", "mendoakan / ucapan selamat", "", R.drawable.art_rel_care, true),
            PictureOption("u201_s5_p2_opt2_4", "mie", "", R.drawable.art_food_noodles, false)
        )
    ),

    Exercise(
        id = "u201_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "助理",
        targetPinyin = "zhùlǐ",
        targetTranslation = "asisten (jabatan)",
        correctAnswer = "asisten (jabatan)",
        audioToSpeak = "助理",
        pictureOptions = listOf(
            PictureOption("u201_s5_p2_q3_pc1_opt4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u201_s5_p2_q3_pc1_opt2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u201_s5_p2_q3_pc1_opt3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u201_s5_p2_q3_pc1_opt1", "asisten (jabatan)", "", R.drawable.art_work_office, true)
        )
    ),
    Exercise(
        id = "u201_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u201_s5_p2_m3_1", "助理", "zhùlǐ", "asisten (jabatan)"),
            MatchPairItem("u201_s5_p2_m3_2", "助手", "zhùshǒu", "asisten / tangan kanan"),
            MatchPairItem("u201_s5_p2_m3_3", "祝福", "zhùfú", "mendoakan / ucapan selamat")
        )
    ),

    Exercise(
        id = "u201_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asisten / tangan kanan",
        sentenceWithBlank = "助手 (________)",
        targetHanzi = "助手",
        targetPinyin = "zhùshǒu",
        correctAnswer = "zhushou",
        keyboardKeys = listOf("z", "h", "u", "s", "o", "a", "e", "i", "n", "g", "t", "l"),
        audioToSpeak = "助手"
    ),

    Exercise(
        id = "u201_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mendoakan / ucapan selamat",
        sentenceWithBlank = "祝福 (________)",
        targetHanzi = "祝福",
        targetPinyin = "zhùfú",
        correctAnswer = "zhufu",
        keyboardKeys = listOf("z", "h", "u", "f", "a", "e", "i", "o", "n", "g", "s", "t"),
        audioToSpeak = "祝福"
    ),

    Exercise(
        id = "u201_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 真诚 地 祝福 你们 永远 幸福",
        targetPinyin = "Wǒ zhēnchéng de zhùfú nǐmen yǒngyuǎn xìngfú",
        targetTranslation = "Saya tulus mendoakan kalian selalu bahagia.",
        correctAnswer = "Saya tulus mendoakan kalian selalu bahagia.",
        audioToSpeak = "我真诚地祝福你们永远幸福",
        options = listOf(
            "Saya tulus mendoakan kalian selalu bahagia.",
            "Terima kasih telah membantuku menyelesaikan acara ini.",
            "Kita bisa memanfaatkan kamus untuk memahami kosakata baru.",
            "Pengenalan suara adalah alat bantu belajar yang bagus."
        )
    ),

    Exercise(
        id = "u201_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "朋友 们 纷纷 发 来 生日 祝福",
        targetPinyin = "Péngyou men fēnfēn fā lái shēngrì zhùfú",
        targetTranslation = "Teman-teman beramai-ramai mengirim ucapan selamat ulang tahun.",
        correctAnswer = "Teman-teman beramai-ramai mengirim ucapan selamat ulang tahun.",
        illustrationRes = 0,
        audioToSpeak = "朋友们纷纷发来生日祝福",
        options = listOf(
            "Teman-teman beramai-ramai mengirim ucapan selamat ulang tahun.",
            "Saya tulus mendoakan kalian selalu bahagia.",
            "Semoga semua orang sehat di tahun yang baru.",
            "Standar penilaian lomba sepenuhnya terbuka dan transparan."
        )
    ),

    Exercise(
        id = "u201_s5_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya tulus mendoakan kalian selalu bahagia.",
        targetHanzi = "我 真诚 地 祝福 你们 永远 幸福",
        targetPinyin = "Wǒ zhēnchéng de zhùfú nǐmen yǒngyuǎn xìngfú",
        wordChips = listOf("幸福:xìngfú", "你们:nǐmen", "祝福:zhùfú", "地:de", "真诚:zhēnchéng", "永远:yǒngyuǎn", "我:Wǒ"),
        correctAnswer = "我,真诚,地,祝福,你们,永远,幸福",
        illustrationRes = 0,
        audioToSpeak = "我真诚地祝福你们永远幸福"
    ),

    Exercise(
        id = "u201_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Teman-teman beramai-ramai mengirim ucapan selamat ulang tahun.",
        targetHanzi = "朋友 们 纷纷 发 来 生日 祝福",
        targetPinyin = "Péngyou men fēnfēn fā lái shēngrì zhùfú",
        wordChips = listOf("来:lái", "朋友:Péngyou", "发:fā", "生日:shēngrì", "祝福:zhùfú", "纷纷:fēnfēn", "们:men"),
        correctAnswer = "朋友,们,纷纷,发,来,生日,祝福",
        audioToSpeak = "朋友们纷纷发来生日祝福"
    )
)
