package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab175Stage4Part1Exercises = listOf(
    Exercise(
        id = "u175_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "视为",
        targetPinyin = "shìwéi",
        targetTranslation = "menganggap sebagai",
        correctAnswer = "menganggap sebagai",
        audioToSpeak = "视为",
        pictureOptions = listOf(
            PictureOption("u175_s4_p1_opt1_1", "menganggap sebagai", "", R.drawable.art_log_question, true),
            PictureOption("u175_s4_p1_opt1_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u175_s4_p1_opt1_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u175_s4_p1_opt1_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u175_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "似乎",
        targetPinyin = "sìhū",
        targetTranslation = "sepertinya / tampaknya",
        correctAnswer = "sepertinya / tampaknya",
        audioToSpeak = "似乎",
        pictureOptions = listOf(
            PictureOption("u175_s4_p1_opt2_1", "sepertinya / tampaknya", "", R.drawable.art_body_face, true),
            PictureOption("u175_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u175_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u175_s4_p1_opt2_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u175_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s4_p1_m3_1", "视为", "shìwéi", "menganggap sebagai"),
            MatchPairItem("u175_s4_p1_m3_2", "似乎", "sìhū", "sepertinya / tampaknya"),
            MatchPairItem("u175_s4_p1_m3_3", "外部", "wàibù", "bagian luar / eksternal"),
            MatchPairItem("u175_s4_p1_m3_4", "外公", "wàigōng", "kakek (dari ibu)")
        )
    ),

    Exercise(
        id = "u175_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menganggap sebagai",
        sentenceWithBlank = "视为 (________)",
        targetHanzi = "视为",
        targetPinyin = "shìwéi",
        correctAnswer = "shiwei",
        keyboardKeys = listOf("s", "h", "i", "w", "e", "a", "o", "u", "n", "g", "t", "l"),
        audioToSpeak = "视为"
    ),

    Exercise(
        id = "u175_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "sepertinya / tampaknya",
        sentenceWithBlank = "似乎 (________)",
        targetHanzi = "似乎",
        targetPinyin = "sìhū",
        correctAnswer = "sihu",
        keyboardKeys = listOf("s", "i", "h", "u", "a", "e", "o", "n", "g", "t", "l", "m"),
        audioToSpeak = "似乎"
    ),

    Exercise(
        id = "u175_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "当地 人 把 这 座 雪山 视为 神圣 的 象征 。",
        targetPinyin = "Dāngdì rén bǎ zhè zuò xuěshān shìwéi shénshèng de xiàngzhēng .",
        targetTranslation = "Penduduk setempat menganggap gunung bersalju ini sebagai simbol suci.",
        correctAnswer = "Penduduk setempat menganggap gunung bersalju ini sebagai simbol suci.",
        audioToSpeak = "当地人把这座雪山视为神圣的象征。",
        options = listOf(
            "Penduduk setempat menganggap gunung bersalju ini sebagai simbol suci.",
            "Sepertinya sore ini akan turun hujan, bawa payung ya.",
            "Faktor eksternal juga memengaruhi rencana perjalanan kami.",
            "Liburan musim panas saya sering mengunjungi kakek di desa."
        )
    ),

    Exercise(
        id = "u175_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "他 今天 似乎 有点 累 ， 说话 声音 很 小 。",
        targetPinyin = "Tā jīntiān sìhū yǒudiǎn lèi , shuōhuà shēngyīn hěn xiǎo .",
        targetTranslation = "Hari ini ia sepertinya agak lelah, suara bicaranya pelan sekali.",
        correctAnswer = "Hari ini ia sepertinya agak lelah, suara bicaranya pelan sekali.",
        illustrationRes = 0,
        audioToSpeak = "他今天似乎有点累，说话声音很小。",
        options = listOf(
            "Hari ini ia sepertinya agak lelah, suara bicaranya pelan sekali.",
            "Kami menganggap tamu dari jauh sebagai keluarga sendiri.",
            "Bagian luar gedung ini dicat dengan warna putih bersih.",
            "Kakek sangat pandai bercerita tentang masa mudanya."
        )
    ),

    Exercise(
        id = "u175_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya selalu menganggapnya sebagai teman yang paling dapat dipercaya.",
        targetHanzi = "我 一直 把 他 视为 最 值得 信赖 的 朋友 。",
        targetPinyin = "Wǒ yìzhí bǎ tā shìwéi zuì zhídé xìnlài de péngyou .",
        wordChips = listOf("我:Wǒ", "一直:yìzhí", "把:bǎ", "他:tā", "视为:shìwéi", "最:zuì", "值得:zhídé", "信赖:xìnlài", "的:de", "朋友:péngyou", "。:."),
        correctAnswer = "我,一直,把,他,视为,最,值得,信赖,的,朋友,。",
        illustrationRes = 0,
        audioToSpeak = "我一直把他视为最值得信赖的朋友。"
    ),

    Exercise(
        id = "u175_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jalan ini sepertinya pernah saya lewati sebelumnya.",
        targetHanzi = "这 条 路 我 似乎 以前 走 过 。",
        targetPinyin = "Zhè tiáo lù wǒ sìhū yǐqián zǒu guò .",
        wordChips = listOf("这:Zhè", "条:tiáo", "路:lù", "我:wǒ", "似乎:sìhū", "以前:yǐqián", "走:zǒu", "过:guò", "。:."),
        correctAnswer = "这,条,路,我,似乎,以前,走,过,。",
        audioToSpeak = "这条路我似乎以前走过。"
    ),

    Exercise(
        id = "u175_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Langit sepertinya sebentar lagi hujan, ayo kita jalan lebih cepat.",
        targetHanzi = "天 似乎 快 要 下雨 了 ， 我们 走 快 点 吧 。",
        targetPinyin = "Tiān sìhū kuài yào xiàyǔ le , wǒmen zǒu kuài diǎn ba .",
        wordChips = listOf("天:Tiān", "似乎:sìhū", "快:kuài", "要:yào", "下雨:xiàyǔ", "了:le", "，:,", "我们:wǒmen", "走:zǒu", "快:kuài", "点:diǎn", "吧:ba", "。:."),
        correctAnswer = "天,似乎,快,要,下雨,了,，,我们,走,快,点,吧,。",
        audioToSpeak = "天似乎快要下雨了，我们走快点吧。"
    )
)

val bab175Stage4Part2Exercises = listOf(
    Exercise(
        id = "u175_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外部",
        targetPinyin = "wàibù",
        targetTranslation = "bagian luar / eksternal",
        correctAnswer = "bagian luar / eksternal",
        audioToSpeak = "外部",
        pictureOptions = listOf(
            PictureOption("u175_s4_p2_opt1_1", "bagian luar / eksternal", "", R.drawable.art_pos_out, true),
            PictureOption("u175_s4_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u175_s4_p2_opt1_3", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u175_s4_p2_opt1_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u175_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外公",
        targetPinyin = "wàigōng",
        targetTranslation = "kakek (dari ibu)",
        correctAnswer = "kakek (dari ibu)",
        audioToSpeak = "外公",
        pictureOptions = listOf(
            PictureOption("u175_s4_p2_opt2_1", "kakek (dari ibu)", "", R.drawable.art_fam_grandfather, true),
            PictureOption("u175_s4_p2_opt2_2", "nenek", "", R.drawable.art_fam_grandmother, false),
            PictureOption("u175_s4_p2_opt2_3", "ayah", "", R.drawable.art_fam_father, false),
            PictureOption("u175_s4_p2_opt2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u175_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u175_s4_p2_m3_1", "视为", "shìwéi", "menganggap sebagai"),
            MatchPairItem("u175_s4_p2_m3_2", "似乎", "sìhū", "sepertinya / tampaknya"),
            MatchPairItem("u175_s4_p2_m3_3", "外部", "wàibù", "bagian luar / eksternal"),
            MatchPairItem("u175_s4_p2_m3_4", "外公", "wàigōng", "kakek (dari ibu)")
        )
    ),

    Exercise(
        id = "u175_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bagian luar / eksternal",
        sentenceWithBlank = "外部 (________)",
        targetHanzi = "外部",
        targetPinyin = "wàibù",
        correctAnswer = "waibu",
        keyboardKeys = listOf("w", "a", "i", "b", "u", "e", "o", "n", "g", "h", "s", "t"),
        audioToSpeak = "外部"
    ),

    Exercise(
        id = "u175_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kakek (dari ibu)",
        sentenceWithBlank = "外公 (________)",
        targetHanzi = "外公",
        targetPinyin = "wàigōng",
        correctAnswer = "waigong",
        keyboardKeys = listOf("w", "a", "i", "g", "o", "n", "e", "u", "h", "s", "t", "l"),
        audioToSpeak = "外公"
    ),

    Exercise(
        id = "u175_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 博物馆 的 外部 结构 非常 有 现代感 。",
        targetPinyin = "Zhè zuò bówùguǎn de wàibù jiégòu fēicháng yǒu xiàndàigǎn .",
        targetTranslation = "Struktur bagian luar museum ini sangat terasa modern.",
        correctAnswer = "Struktur bagian luar museum ini sangat terasa modern.",
        audioToSpeak = "这座博物馆的外部结构非常有现代感。",
        options = listOf(
            "Struktur bagian luar museum ini sangat terasa modern.",
            "Kakek dari ibu suka minum teh sambil membaca koran.",
            "Banyak orang menganggap pengalaman itu sebagai pelajaran berharga.",
            "Sepertinya restoran di depan sedang penuh."
        )
    ),

    Exercise(
        id = "u175_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "暑假 时 我 和 妈妈 回 去 看望 了 外公 。",
        targetPinyin = "Shǔjià shí wǒ hé māma huí qù kànwàng le wàigōng .",
        targetTranslation = "Saat liburan musim panas saya dan ibu pulang menjenguk kakek.",
        correctAnswer = "Saat liburan musim panas saya dan ibu pulang menjenguk kakek.",
        illustrationRes = 0,
        audioToSpeak = "暑假时我和妈妈回去看望了外公。",
        options = listOf(
            "Saat liburan musim panas saya dan ibu pulang menjenguk kakek.",
            "Kondisi eksternal saat ini sangat mendukung kerja sama kita.",
            "Ia menganggap hobi melukis sebagai cara melepas penat.",
            "Masalah ini sepertinya tidak sesulit yang dibayangkan."
        )
    ),

    Exercise(
        id = "u175_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kita perlu memperhatikan perubahan lingkungan eksternal.",
        targetHanzi = "我们 需要 关注 外部 环境 的 变化 。",
        targetPinyin = "Wǒmen xūyào guānzhù wàibù huánjìng de biànhuà .",
        wordChips = listOf("我们:Wǒmen", "需要:xūyào", "关注:guānzhù", "外部:wàibù", "环境:huánjìng", "的:de", "变化:biànhuà", "。:."),
        correctAnswer = "我们,需要,关注,外部,环境,的,变化,。",
        illustrationRes = 0,
        audioToSpeak = "我们需要关注外部环境的变化。"
    ),

    Exercise(
        id = "u175_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Meskipun kakek sudah delapan puluh tahun, tubuhnya masih sangat bugar.",
        targetHanzi = "外公 虽然 八十 岁 了 ， 身体 依然 很 硬朗 。",
        targetPinyin = "Wàigōng suīrán bāshí suì le , shēntǐ yīrán hěn yìnglǎng .",
        wordChips = listOf("外公:Wàigōng", "虽然:suīrán", "八十:bāshí", "岁:suì", "了:le", "，:,", "身体:shēntǐ", "依然:yīrán", "很:hěn", "硬朗:yìnglǎng", "。:."),
        correctAnswer = "外公,虽然,八十,岁,了,，,身体,依然,很,硬朗,。",
        audioToSpeak = "外公虽然八十岁了，身体依然很硬朗。"
    ),

    Exercise(
        id = "u175_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan kakek mengajak saya ke taman jalan-jalan dan main catur.",
        targetHanzi = "周末 外公 带 我 去 公园 散步 和 下棋 。",
        targetPinyin = "Zhōumò wàigōng dài wǒ qù gōngyuán sànbù hé xiàqí .",
        wordChips = listOf("周末:Zhōumò", "外公:wàigōng", "带:dài", "我:wǒ", "去:qù", "公园:gōngyuán", "散步:sànbù", "和:hé", "下棋:xiàqí", "。:."),
        correctAnswer = "周末,外公,带,我,去,公园,散步,和,下棋,。",
        audioToSpeak = "周末外公带我去公园散步和下棋。"
    )
)
