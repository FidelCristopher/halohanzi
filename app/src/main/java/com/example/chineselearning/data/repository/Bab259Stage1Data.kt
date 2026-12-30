package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 259 - Stage 1: Berperan, Pemeran Utama & Naik Panggung
 * Kosakata: 扮演 (bànyǎn), 主演 (zhǔyǎn), 上台 (shàngtái)
 */

val bab259Stage1Part1Exercises = listOf(
    Exercise(
        id = "u259_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她在这部话剧中扮演一位善良的老师",
        targetPinyin = "Tāzài zhèbù huàjù zhōng bànyǎn yíwèi shànliángde lǎoshī",
        targetTranslation = "Dia memerankan seorang guru yang baik hati dalam drama ini.",
        dialogueSpeakerText = "这部新电影由两位实力派演员主演",
        dialogueSpeakerPinyin = "Zhèbù xīn diànyǐng yóu liǎngwèi shílìpài yǎnyuán zhǔyǎn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("中:zhōng", "她在:Tāzài", "这部:zhèbù", "老师:lǎoshī", "一位:yíwèi", "话剧:huàjù", "扮演:bànyǎn", "善良的:shànliángde"),
        correctAnswer = "她在,这部,话剧,中,扮演,一位,善良的,老师",
        audioToSpeak = "她在这部话剧中扮演一位善良的老师。"
    ),
    Exercise(
        id = "u259_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这部新电影由两位实力派演员主演",
        targetPinyin = "Zhèbù xīn diànyǐng yóu liǎngwèi shílìpài yǎnyuán zhǔyǎn",
        targetTranslation = "Film baru ini dibintangi oleh dua aktor berbakat.",
        dialogueSpeakerText = "她在这部话剧中扮演一位善良的老师",
        dialogueSpeakerPinyin = "Tāzài zhèbù huàjù zhōng bànyǎn yíwèi shànliángde lǎoshī",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这部:Zhèbù", "实力派:shílìpài", "演员:yǎnyuán", "由:yóu", "两位:liǎngwèi", "主演:zhǔyǎn", "电影:diànyǐng", "新:xīn"),
        correctAnswer = "这部,新,电影,由,两位,实力派,演员,主演",
        audioToSpeak = "这部新电影由两位实力派演员主演。"
    ),
    Exercise(
        id = "u259_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她在这部话剧中扮演一位善良的老师",
        targetPinyin = "Tāzài zhèbù huàjù zhōng bànyǎn yíwèi shànliángde lǎoshī",
        targetTranslation = "Dia memerankan seorang guru yang baik hati dalam drama ini.",
        sentenceWithBlank = "____ 这部 话剧 中 扮演 一位 善良的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她在:Tāzài", "老师:lǎoshī", "中:zhōng", "这部:zhèbù"),
        correctAnswer = "她在,老师",
        audioToSpeak = "她在这部话剧中扮演一位善良的老师。"
    ),
    Exercise(
        id = "u259_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这部新电影由两位实力派演员主演",
        targetPinyin = "Zhèbù xīn diànyǐng yóu liǎngwèi shílìpài yǎnyuán zhǔyǎn",
        targetTranslation = "Film baru ini dibintangi oleh dua aktor berbakat.",
        sentenceWithBlank = "____ 新 电影 由 两位 实力派 演员 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这部:Zhèbù", "主演:zhǔyǎn", "实力派:shílìpài", "演员:yǎnyuán"),
        correctAnswer = "这部,主演",
        audioToSpeak = "这部新电影由两位实力派演员主演。"
    ),
    Exercise(
        id = "u259_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扮演",
        targetPinyin = "bànyǎn",
        targetTranslation = "memerankan tokoh",
        correctAnswer = "memerankan tokoh",
        audioToSpeak = "扮演",
        pictureOptions = listOf(
            PictureOption("u259_s1_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u259_s1_p1_p1_1", "memerankan tokoh", "", R.drawable.art_shop_store, true),
            PictureOption("u259_s1_p1_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u259_s1_p1_p1_4", "bandara", "", R.drawable.art_tour_airport, false)
        )
    ),
    Exercise(
        id = "u259_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主演",
        targetPinyin = "zhǔyǎn",
        targetTranslation = "pemeran utama / membintangi",
        correctAnswer = "pemeran utama / membintangi",
        audioToSpeak = "主演",
        pictureOptions = listOf(
            PictureOption("u259_s1_p1_p2_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u259_s1_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u259_s1_p1_p2_1", "pemeran utama / membintangi", "", R.drawable.art_art_actor, true),
            PictureOption("u259_s1_p1_p2_2", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u259_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上台",
        targetPinyin = "shàngtái",
        targetTranslation = "naik ke atas panggung",
        correctAnswer = "naik ke atas panggung",
        audioToSpeak = "上台",
        pictureOptions = listOf(
            PictureOption("u259_s1_p1_q3_pc1_opt3", "naik ke atas panggung", "", R.drawable.art_art_actor, true),
            PictureOption("u259_s1_p1_q3_pc1_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u259_s1_p1_q3_pc1_opt4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u259_s1_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u259_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "戏曲",
        targetPinyin = "xìqǔ",
        targetTranslation = "opera tradisional Tiongkok",
        correctAnswer = "opera tradisional Tiongkok",
        audioToSpeak = "戏曲",
        pictureOptions = listOf(
            PictureOption("u259_s1_p1_q3_pc2_opt4", "opera tradisional Tiongkok", "", R.drawable.art_tour_passport, true),
            PictureOption("u259_s1_p1_q3_pc2_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u259_s1_p1_q3_pc2_opt2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u259_s1_p1_q3_pc2_opt3", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u259_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u259_s1_p1_q3_1", "扮演", "bànyǎn", "memerankan tokoh"),
            MatchPairItem("u259_s1_p1_q3_2", "主演", "zhǔyǎn", "pemeran utama / membintangi"),
            MatchPairItem("u259_s1_p1_q3_3", "上台", "shàngtái", "naik ke atas panggung"),
            MatchPairItem("u259_s1_p1_q3_4", "戏曲", "xìqǔ", "opera tradisional Tiongkok")
        )
    ),
    Exercise(
        id = "u259_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memerankan tokoh",
        sentenceWithBlank = "扮演 (________)",
        targetHanzi = "扮演",
        targetPinyin = "bànyǎn",
        correctAnswer = "banyan",
        keyboardKeys = listOf("b", "a", "n", "y", "e", "i", "o", "u", "d", "g", "h", "j"),
        audioToSpeak = "扮演"
    ),
    Exercise(
        id = "u259_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pemeran utama / membintangi",
        sentenceWithBlank = "主演 (________)",
        targetHanzi = "主演",
        targetPinyin = "zhǔyǎn",
        correctAnswer = "zhuyan",
        keyboardKeys = listOf("z", "h", "u", "y", "a", "n", "e", "i", "o", "b", "d", "g"),
        audioToSpeak = "主演"
    ),
    Exercise(
        id = "u259_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她在 这部 话剧 中 扮演 一位 善良的 老师",
        targetPinyin = "Tāzài zhèbù huàjù zhōng bànyǎn yíwèi shànliángde lǎoshī",
        targetTranslation = "Dia memerankan seorang guru yang baik hati dalam drama ini.",
        options = listOf(
            "Dia memerankan seorang guru yang baik hati dalam drama ini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia memerankan seorang guru yang baik hati dalam drama ini.",
        audioToSpeak = "她在这部话剧中扮演一位善良的老师。"
    ),
    Exercise(
        id = "u259_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这部 新 电影 由 两位 实力派 演员 主演",
        targetPinyin = "Zhèbù xīn diànyǐng yóu liǎngwèi shílìpài yǎnyuán zhǔyǎn",
        targetTranslation = "Film baru ini dibintangi oleh dua aktor berbakat.",
        options = listOf(
            "Film baru ini dibintangi oleh dua aktor berbakat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Film baru ini dibintangi oleh dua aktor berbakat.",
        audioToSpeak = "这部新电影由两位实力派演员主演。"
    ),
    Exercise(
        id = "u259_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她在 这部 话剧 中 扮演 一位 善良的 老师",
        targetPinyin = "Tāzài zhèbù huàjù zhōng bànyǎn yíwèi shànliángde lǎoshī",
        targetTranslation = "Dia memerankan seorang guru yang baik hati dalam drama ini.",
        sentenceWithBlank = "Arti dari 「扮演」 adalah ________.",
        options = listOf("pemeran utama", "memerankan tokoh", "naik ke atas panggung", "opera tradisional Tiongkok"),
        correctAnswer = "memerankan tokoh",
        audioToSpeak = "她在这部话剧中扮演一位善良的老师。"
    ),
    Exercise(
        id = "u259_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dia memerankan seorang guru yang baik hati dalam drama ini.",
        targetHanzi = "她在 这部 话剧 中 扮演 一位 善良的 老师",
        targetPinyin = "Tāzài zhèbù huàjù zhōng bànyǎn yíwèi shànliángde lǎoshī",
        wordChips = listOf("中:zhōng", "她在:Tāzài", "这部:zhèbù", "老师:lǎoshī", "一位:yíwèi", "话剧:huàjù", "扮演:bànyǎn", "善良的:shànliángde"),
        correctAnswer = "她在,这部,话剧,中,扮演,一位,善良的,老师",
        illustrationRes = 0,
        audioToSpeak = "她在这部话剧中扮演一位善良的老师。"
    ),
    Exercise(
        id = "u259_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Film baru ini dibintangi oleh dua aktor berbakat.",
        targetHanzi = "这部 新 电影 由 两位 实力派 演员 主演",
        targetPinyin = "Zhèbù xīn diànyǐng yóu liǎngwèi shílìpài yǎnyuán zhǔyǎn",
        wordChips = listOf("这部:Zhèbù", "实力派:shílìpài", "演员:yǎnyuán", "由:yóu", "两位:liǎngwèi", "主演:zhǔyǎn", "电影:diànyǐng", "新:xīn"),
        correctAnswer = "这部,新,电影,由,两位,实力派,演员,主演",
        audioToSpeak = "这部新电影由两位实力派演员主演。"
    )
)

val bab259Stage1Part2Exercises = listOf(
    Exercise(
        id = "u259_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主演",
        targetPinyin = "zhǔyǎn",
        targetTranslation = "pemeran utama / membintangi",
        correctAnswer = "pemeran utama / membintangi",
        audioToSpeak = "主演",
        pictureOptions = listOf(
            PictureOption("u259_s1_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u259_s1_p2_p1_1", "pemeran utama / membintangi", "", R.drawable.art_art_actor, true),
            PictureOption("u259_s1_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u259_s1_p2_p1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u259_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "上台",
        targetPinyin = "shàngtái",
        targetTranslation = "naik ke atas panggung",
        correctAnswer = "naik ke atas panggung",
        audioToSpeak = "上台",
        pictureOptions = listOf(
            PictureOption("u259_s1_p2_p2_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u259_s1_p2_p2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u259_s1_p2_p2_4", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u259_s1_p2_p2_1", "naik ke atas panggung", "", R.drawable.art_art_actor, true)
        )
    ),
    Exercise(
        id = "u259_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扮演",
        targetPinyin = "bànyǎn",
        targetTranslation = "memerankan tokoh",
        correctAnswer = "memerankan tokoh",
        audioToSpeak = "扮演",
        pictureOptions = listOf(
            PictureOption("u259_s1_p2_q3_pc1_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u259_s1_p2_q3_pc1_opt1", "memerankan tokoh", "", R.drawable.art_shop_store, true),
            PictureOption("u259_s1_p2_q3_pc1_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u259_s1_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u259_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "戏曲",
        targetPinyin = "xìqǔ",
        targetTranslation = "opera tradisional Tiongkok",
        correctAnswer = "opera tradisional Tiongkok",
        audioToSpeak = "戏曲",
        pictureOptions = listOf(
            PictureOption("u259_s1_p2_q3_pc2_opt2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u259_s1_p2_q3_pc2_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u259_s1_p2_q3_pc2_opt4", "opera tradisional Tiongkok", "", R.drawable.art_tour_passport, true),
            PictureOption("u259_s1_p2_q3_pc2_opt3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u259_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u259_s1_p2_q3_1", "主演", "zhǔyǎn", "pemeran utama / membintangi"),
            MatchPairItem("u259_s1_p2_q3_2", "上台", "shàngtái", "naik ke atas panggung"),
            MatchPairItem("u259_s1_p2_q3_3", "扮演", "bànyǎn", "memerankan tokoh"),
            MatchPairItem("u259_s1_p2_q3_4", "戏曲", "xìqǔ", "opera tradisional Tiongkok")
        )
    ),
    Exercise(
        id = "u259_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pemeran utama / membintangi",
        sentenceWithBlank = "主演 (________)",
        targetHanzi = "主演",
        targetPinyin = "zhǔyǎn",
        correctAnswer = "zhuyan",
        keyboardKeys = listOf("z", "h", "u", "y", "a", "n", "e", "i", "o", "b", "d", "g"),
        audioToSpeak = "主演"
    ),
    Exercise(
        id = "u259_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "naik ke atas panggung",
        sentenceWithBlank = "上台 (________)",
        targetHanzi = "上台",
        targetPinyin = "shàngtái",
        correctAnswer = "shangtai",
        keyboardKeys = listOf("s", "h", "a", "n", "g", "t", "i", "e", "o", "u", "b", "d"),
        audioToSpeak = "上台"
    ),
    Exercise(
        id = "u259_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "第一次 上台 演讲 时 我 心里 有点 紧张",
        targetPinyin = "Dìyīcì shàngtái yǎnjiǎng shí wǒ xīnlǐ yǒudiǎn jǐnzhāng",
        targetTranslation = "Pertama kali naik panggung berpidato, hati saya agak gugup.",
        options = listOf(
            "Pertama kali naik panggung berpidato, hati saya agak gugup.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pertama kali naik panggung berpidato, hati saya agak gugup.",
        audioToSpeak = "第一次上台演讲时我心里有点紧张。"
    ),
    Exercise(
        id = "u259_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "家庭 在 孩子 成长 中 扮演 重要 角色",
        targetPinyin = "Jiātíng zài háizi chéngzhǎng zhōng bànyǎn zhòngyào juésè",
        targetTranslation = "Keluarga memainkan peran penting dalam tumbuh kembang anak.",
        options = listOf(
            "Keluarga memainkan peran penting dalam tumbuh kembang anak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Keluarga memainkan peran penting dalam tumbuh kembang anak.",
        audioToSpeak = "家庭在孩子成长中扮演重要角色。"
    ),
    Exercise(
        id = "u259_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "第一次 上台 演讲 时 我 心里 有点 紧张",
        targetPinyin = "Dìyīcì shàngtái yǎnjiǎng shí wǒ xīnlǐ yǒudiǎn jǐnzhāng",
        targetTranslation = "Pertama kali naik panggung berpidato, hati saya agak gugup.",
        sentenceWithBlank = "Arti dari 「主演」 adalah ________.",
        options = listOf("naik ke atas panggung", "opera tradisional Tiongkok", "memerankan tokoh", "pemeran utama"),
        correctAnswer = "pemeran utama",
        audioToSpeak = "第一次上台演讲时我心里有点紧张。"
    ),
    Exercise(
        id = "u259_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pertama kali naik panggung berpidato, hati saya agak gugup.",
        targetHanzi = "第一次 上台 演讲 时 我 心里 有点 紧张",
        targetPinyin = "Dìyīcì shàngtái yǎnjiǎng shí wǒ xīnlǐ yǒudiǎn jǐnzhāng",
        wordChips = listOf("时:shí", "演讲:yǎnjiǎng", "心里:xīnlǐ", "有点:yǒudiǎn", "上台:shàngtái", "第一次:Dìyīcì", "我:wǒ", "紧张:jǐnzhāng"),
        correctAnswer = "第一次,上台,演讲,时,我,心里,有点,紧张",
        illustrationRes = 0,
        audioToSpeak = "第一次上台演讲时我心里有点紧张。"
    ),
    Exercise(
        id = "u259_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Keluarga memainkan peran penting dalam tumbuh kembang anak.",
        targetHanzi = "家庭 在 孩子 成长 中 扮演 重要 角色",
        targetPinyin = "Jiātíng zài háizi chéngzhǎng zhōng bànyǎn zhòngyào juésè",
        wordChips = listOf("家庭:Jiātíng", "中:zhōng", "在:zài", "扮演:bànyǎn", "角色:juésè", "重要:zhòngyào", "成长:chéngzhǎng", "孩子:háizi"),
        correctAnswer = "家庭,在,孩子,成长,中,扮演,重要,角色",
        audioToSpeak = "家庭在孩子成长中扮演重要角色。"
    )
)
