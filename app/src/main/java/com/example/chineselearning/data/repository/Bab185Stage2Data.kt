package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab185Stage2Part1Exercises = listOf(
    Exercise(
        id = "u185_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "各行各业",
        targetPinyin = "gèhánggèyè",
        targetTranslation = "segala bidang profesi",
        correctAnswer = "segala bidang profesi",
        audioToSpeak = "各行各业",
        pictureOptions = listOf(
            PictureOption("u185_s2_p1_opt1_1", "segala bidang profesi", "", R.drawable.art_edu_school, true),
            PictureOption("u185_s2_p1_opt1_2", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u185_s2_p1_opt1_3", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u185_s2_p1_opt1_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u185_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "角色",
        targetPinyin = "juésè",
        targetTranslation = "peran / tokoh",
        correctAnswer = "peran / tokoh",
        audioToSpeak = "角色",
        pictureOptions = listOf(
            PictureOption("u185_s2_p1_opt2_1", "peran / tokoh", "", R.drawable.art_person_murid, true),
            PictureOption("u185_s2_p1_opt2_2", "air", "", R.drawable.art_food_water, false),
            PictureOption("u185_s2_p1_opt2_3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u185_s2_p1_opt2_4", "kamar", "", R.drawable.art_fam_room, false)
        )
    ),

    Exercise(
        id = "u185_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u185_s2_p1_m3_1", "各行各业", "gèhánggèyè", "segala bidang profesi"),
            MatchPairItem("u185_s2_p1_m3_2", "角色", "juésè", "peran / tokoh"),
            MatchPairItem("u185_s2_p1_m3_3", "劳动", "láodòng", "bekerja / kerja fisik"),
            MatchPairItem("u185_s2_p1_m3_4", "姥姥", "lǎolao", "nenek (dari ibu)")
        )
    ),

    Exercise(
        id = "u185_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "segala bidang profesi",
        sentenceWithBlank = "各行各业 (________)",
        targetHanzi = "各行各业",
        targetPinyin = "gèhánggèyè",
        correctAnswer = "gehanggeye",
        keyboardKeys = listOf("g", "e", "h", "a", "n", "y", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "各行各业"
    ),

    Exercise(
        id = "u185_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peran / tokoh",
        sentenceWithBlank = "角色 (________)",
        targetHanzi = "角色",
        targetPinyin = "juésè",
        correctAnswer = "juese",
        keyboardKeys = listOf("j", "u", "e", "s", "a", "i", "o", "n", "g", "h", "t", "l"),
        audioToSpeak = "角色"
    ),

    Exercise(
        id = "u185_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "人工智能 正在 深刻 改变 各行各业 的 工作 方式 。",
        targetPinyin = "Réngōngzhìnéng zhèngzài shēnkè gǎibiàn gèhánggèyè de gōngzuò fāngshì .",
        targetTranslation = "Kecerdasan buatan sedang mengubah cara kerja di segala bidang profesi secara mendalam.",
        correctAnswer = "Kecerdasan buatan sedang mengubah cara kerja di segala bidang profesi secara mendalam.",
        audioToSpeak = "人工智能正在深刻改变各行各业的工作方式。",
        options = listOf(
            "Kecerdasan buatan sedang mengubah cara kerja di segala bidang profesi secara mendalam.",
            "Aktor itu memerankan tokoh utama dengan sangat hidup.",
            "Hari Buruh internasional diperingati setiap tanggal satu Mei.",
            "Nenek sering membuatkan pangsit hangat saat saya berkunjung."
        )
    ),

    Exercise(
        id = "u185_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "她 在 这 部 新 电影 中 扮演 一 个 重要 角色 。",
        targetPinyin = "Tā zài zhè bù xīn diànyǐng zhōng bànyǎn yí ge zhòngyào juésè .",
        targetTranslation = "Ia memerankan sebuah peran penting dalam film baru ini.",
        correctAnswer = "Ia memerankan sebuah peran penting dalam film baru ini.",
        illustrationRes = 0,
        audioToSpeak = "她在这部新电影中扮演一个重要角色。",
        options = listOf(
            "Ia memerankan sebuah peran penting dalam film baru ini.",
            "Para peserta berasal dari segala bidang profesi.",
            "Kerja fisik yang teratur membuat badan sehat dan kuat.",
            "Nenek tinggal di desa yang udaranya sangat segar."
        )
    ),

    Exercise(
        id = "u185_s2_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Forum hari ini mengundang perwakilan unggul dari segala bidang profesi.",
        targetHanzi = "今天 的 论坛 邀请 了 各行各业 的 优秀 代表 。",
        targetPinyin = "Jīntiān de lùntán yāoqǐng le gèhánggèyè de yōuxiù dàibiǎo .",
        wordChips = listOf("今天:Jīntiān", "的:de", "论坛:lùntán", "邀请:yāoqǐng", "了:le", "各行各业:gèhánggèyè", "的:de", "优秀:yōuxiù", "代表:dàibiǎo", "。:."),
        correctAnswer = "今天,的,论坛,邀请,了,各行各业,的,优秀,代表,。",
        illustrationRes = 0,
        audioToSpeak = "今天的论坛邀请了各行各业的优秀代表。"
    ),

    Exercise(
        id = "u185_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di dalam tim, setiap orang memainkan peran yang tak tergantikan.",
        targetHanzi = "在 团队 中 ， 每个人 都 扮演 着 不可或缺 的 角色 。",
        targetPinyin = "Zài tuánduì zhōng , měigèrén dōu bànyǎn zhe bùkěhuòquē de juésè .",
        wordChips = listOf("在:Zài", "团队:tuánduì", "中:zhōng", "，:,", "每个人:měigèrén", "都:dōu", "扮演:bànyǎn", "着:zhe", "不可或缺:bùkěhuòquē", "的:de", "角色:juésè", "。:."),
        correctAnswer = "在,团队,中,，,每个人,都,扮演,着,不可或缺,的,角色,。",
        audioToSpeak = "在团队中，每个人都扮演着不可或缺的角色。"
    ),

    Exercise(
        id = "u185_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tokoh animasi ini sangat disukai oleh anak-anak.",
        targetHanzi = "这个 动画 角色 深受 小朋友 们 的 喜爱 。",
        targetPinyin = "Zhège dònghuà juésè shēnshòu xiǎopéngyou men de xǐ'ài .",
        wordChips = listOf("这个:Zhège", "动画:dònghuà", "角色:juésè", "深受:shēnshòu", "小朋友:xiǎopéngyou", "们:men", "的:de", "喜爱:xǐ'ài", "。:."),
        correctAnswer = "这个,动画,角色,深受,小朋友,们,的,喜爱,。",
        audioToSpeak = "这个动画角色深受小朋友们的喜爱。"
    )
)

val bab185Stage2Part2Exercises = listOf(
    Exercise(
        id = "u185_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "劳动",
        targetPinyin = "láodòng",
        targetTranslation = "bekerja / kerja fisik",
        correctAnswer = "bekerja / kerja fisik",
        audioToSpeak = "劳动",
        pictureOptions = listOf(
            PictureOption("u185_s2_p2_opt1_1", "bekerja / kerja fisik", "", R.drawable.art_med_healthy, true),
            PictureOption("u185_s2_p2_opt1_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u185_s2_p2_opt1_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u185_s2_p2_opt1_4", "jam tangan", "", R.drawable.art_acc_wristwatch, false)
        )
    ),

    Exercise(
        id = "u185_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姥姥",
        targetPinyin = "lǎolao",
        targetTranslation = "nenek (dari ibu)",
        correctAnswer = "nenek (dari ibu)",
        audioToSpeak = "姥姥",
        pictureOptions = listOf(
            PictureOption("u185_s2_p2_opt2_1", "nenek (dari ibu)", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u185_s2_p2_opt2_2", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u185_s2_p2_opt2_3", "ayah", "", R.drawable.art_fam_father, false),
            PictureOption("u185_s2_p2_opt2_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    Exercise(
        id = "u185_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u185_s2_p2_m3_1", "各行各业", "gèhánggèyè", "segala bidang profesi"),
            MatchPairItem("u185_s2_p2_m3_2", "角色", "juésè", "peran / tokoh"),
            MatchPairItem("u185_s2_p2_m3_3", "劳动", "láodòng", "bekerja / kerja fisik"),
            MatchPairItem("u185_s2_p2_m3_4", "姥姥", "lǎolao", "nenek (dari ibu)")
        )
    ),

    Exercise(
        id = "u185_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bekerja / kerja fisik",
        sentenceWithBlank = "劳动 (________)",
        targetHanzi = "劳动",
        targetPinyin = "láodòng",
        correctAnswer = "laodong",
        keyboardKeys = listOf("l", "a", "o", "d", "n", "g", "e", "i", "u", "h", "s", "t"),
        audioToSpeak = "劳动"
    ),

    Exercise(
        id = "u185_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "nenek (dari ibu)",
        sentenceWithBlank = "姥姥 (________)",
        targetHanzi = "姥姥",
        targetPinyin = "lǎolao",
        correctAnswer = "laolao",
        keyboardKeys = listOf("l", "a", "o", "e", "i", "u", "n", "g", "h", "s", "t", "m"),
        audioToSpeak = "姥姥"
    ),

    Exercise(
        id = "u185_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "尊重 每一 位 辛勤 劳动 的 普通人 。",
        targetPinyin = "Zūnzhòng měiyī wèi xīnqín láodòng de pǔtōngrén .",
        targetTranslation = "Hormatilah setiap orang biasa yang bekerja keras.",
        correctAnswer = "Hormatilah setiap orang biasa yang bekerja keras.",
        audioToSpeak = "尊重每一位辛勤劳动的普通人。",
        options = listOf(
            "Hormatilah setiap orang biasa yang bekerja keras.",
            "Liburan nanti saya mau pulang menjenguk nenek di kampung.",
            "Teknologi digital membawa peluang bagi segala bidang profesi.",
            "Ia cepat beradaptasi dengan peran barunya sebagai manajer."
        )
    ),

    Exercise(
        id = "u185_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "小时候 我 最 喜欢 听 姥姥 讲 过去 的 故事 。",
        targetPinyin = "Xiǎoshíhou wǒ zuì xǐhuan tīng lǎolao jiǎng guòqù de gùshi .",
        targetTranslation = "Waktu kecil saya paling suka mendengarkan nenek bercerita tentang masa lalu.",
        correctAnswer = "Waktu kecil saya paling suka mendengarkan nenek bercerita tentang masa lalu.",
        illustrationRes = 0,
        audioToSpeak = "小时候我最喜欢听姥姥讲过去的故事。",
        options = listOf(
            "Waktu kecil saya paling suka mendengarkan nenek bercerita tentang masa lalu.",
            "Hari Minggu kami bersama-sama kerja bakti membersihkan taman.",
            "Warga dari berbagai profesi ikut berdonasi.",
            "Peran guru sangat besar dalam membentuk karakter siswa."
        )
    ),

    Exercise(
        id = "u185_s2_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Hasil yang diraih melalui kerja keras sendiri terasa paling manis.",
        targetHanzi = "通过 自己 的 劳动 换来 的 成果 最 甜美 。",
        targetPinyin = "Tōngguò zìjǐ de láodòng huànlái de chéngguǒ zuì tiánměi .",
        wordChips = listOf("通过:Tōngguò", "自己:zìjǐ", "的:de", "劳动:láodòng", "换来:huànlái", "的:de", "成果:chéngguǒ", "最:zuì", "甜美:tiánměi", "。:."),
        correctAnswer = "通过,自己,的,劳动,换来,的,成果,最,甜美,。",
        illustrationRes = 0,
        audioToSpeak = "通过自己的劳动换来的成果最甜美。"
    ),

    Exercise(
        id = "u185_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Akhir pekan saya dan ibu pergi menjenguk nenek bersama.",
        targetHanzi = "周末 我 和 妈妈 一起 去 看望 了 姥姥 。",
        targetPinyin = "Zhōumò wǒ hé māma yìqǐ qù kànwàng le lǎolao .",
        wordChips = listOf("周末:Zhōumò", "我:wǒ", "和:hé", "妈妈:māma", "一起:yìqǐ", "去:qù", "看望:kànwàng", "了:le", "姥姥:lǎolao", "。:."),
        correctAnswer = "周末,我,和,妈妈,一起,去,看望,了,姥姥,。",
        audioToSpeak = "周末我和妈妈一起去看望了姥姥。"
    ),

    Exercise(
        id = "u185_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Rasa daging semur buatan nenek selalu tak terlupakan bagi saya.",
        targetHanzi = "姥姥 做 的 红烧肉 味道 一直 让 我 难忘 。",
        targetPinyin = "Lǎolao zuò de hóngshāoròu wèidào yìzhí ràng wǒ nánwàng .",
        wordChips = listOf("姥姥:Lǎolao", "做:zuò", "的:de", "红烧肉:hóngshāoròu", "味道:wèidào", "一直:yìzhí", "让:ràng", "我:wǒ", "难忘:nánwàng", "。:."),
        correctAnswer = "姥姥,做,的,红烧肉,味道,一直,让,我,难忘,。",
        audioToSpeak = "姥姥做的红烧肉味道一直让我难忘。"
    )
)
