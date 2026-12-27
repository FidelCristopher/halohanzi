package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 139 (New HSK 5) — Stage 3: 昆虫, 灵活, 牛仔裤, 去世
val bab139Stage3Part1Exercises = listOf(
    Exercise(
        id = "u139_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "昆虫",
        targetPinyin = "kūnchóng",
        targetTranslation = "serangga (ilmiah)",
        correctAnswer = "serangga (ilmiah)",
        audioToSpeak = "昆虫",
        pictureOptions = listOf(
            PictureOption("u139_s3_p1_q1_o_1", "serangga (ilmiah)", "", R.drawable.art_nature_flower, true),
            PictureOption("u139_s3_p1_q1_o_2", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u139_s3_p1_q1_o_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u139_s3_p1_q1_o_4", "tidur", "", R.drawable.art_action_sleep, false)
        )
    ),

    Exercise(
        id = "u139_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "灵活",
        targetPinyin = "línghuó",
        targetTranslation = "lincah / fleksibel",
        correctAnswer = "lincah / fleksibel",
        audioToSpeak = "灵活",
        pictureOptions = listOf(
            PictureOption("u139_s3_p1_q2_o_1", "lincah / fleksibel", "", R.drawable.art_sport_running, true),
            PictureOption("u139_s3_p1_q2_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u139_s3_p1_q2_o_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u139_s3_p1_q2_o_4", "taksi", "", R.drawable.art_trans_taxi, false)
        )
    ),

    Exercise(
        id = "u139_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s3_p1_q3_1", "昆虫", "kūnchóng", "serangga"),
            MatchPairItem("u139_s3_p1_q3_2", "灵活", "línghuó", "lincah / fleksibel"),
            MatchPairItem("u139_s3_p1_q3_3", "蜜蜂", "mìfēng", "lebah"),
            MatchPairItem("u139_s3_p1_q3_4", "运用", "yùnyòng", "menggunakan")
        )
    ),

    Exercise(
        id = "u139_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "serangga (ilmiah)",
        sentenceWithBlank = "昆虫 (________)",
        targetHanzi = "昆虫",
        targetPinyin = "kūnchóng",
        correctAnswer = "kunchong",
        keyboardKeys = listOf("k", "u", "n", "c", "h", "o", "g", "a", "e", "i", "b", "d"),
        audioToSpeak = "昆虫"
    ),

    Exercise(
        id = "u139_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "lincah / fleksibel",
        sentenceWithBlank = "灵活 (________)",
        targetHanzi = "灵活",
        targetPinyin = "línghuó",
        correctAnswer = "linghuo",
        keyboardKeys = listOf("l", "i", "n", "g", "h", "u", "o", "a", "e", "b", "d", "j"),
        audioToSpeak = "灵活"
    ),

    Exercise(
        id = "u139_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "蜜蜂 和 蝴蝶 都 是 帮助 植物 传粉 的 益虫 属于 昆虫 类",
        targetPinyin = "Mìfēng hé húdié dōu shì bāngzhù zhíwù chuánfěn de yìchóng shǔyú kūnchóng lèi",
        targetTranslation = "Lebah dan kupu-kupu adalah serangga bermanfaat yang membantu penyerbukan tanaman.",
        options = listOf(
            "Lebah dan kupu-kupu adalah serangga bermanfaat yang membantu penyerbukan tanaman.",
            "Apel dan pir adalah buah segar yang sangat cocok dikonsumsi pada musim gugur.",
            "Kereta dan bus listrik adalah transportasi ramah lingkungan di pusat kota.",
            "Kamus dan buku catatan adalah perlengkapan belajar yang selalu dibawa ke kelas."
        ),
        correctAnswer = "Lebah dan kupu-kupu adalah serangga bermanfaat yang membantu penyerbukan tanaman.",
        audioToSpeak = "蜜蜂和蝴蝶都是帮助植物传粉的益虫属于昆虫类。"
    ),

    Exercise(
        id = "u139_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小 松鼠 的 动作 十分 灵活 一眨眼 就 爬 到 了 树顶",
        targetPinyin = "Xiǎo sōngshǔ de dòngzuò shífēn línghuó yìzhǎyǎn jiù pá dào le shùdǐng",
        targetTranslation = "Gerakan tupai kecil itu sangat lincah, dalam sekejap sudah memanjat hingga puncak pohon.",
        options = listOf(
            "Gerakan tupai kecil itu sangat lincah, dalam sekejap sudah memanjat hingga puncak pohon.",
            "Suasana ruang baca itu sangat tenang, semua pengunjung membaca dengan penuh konsentrasi.",
            "Aroma kopi seduh itu sangat harum, langsung tercium begitu membuka pintu kedai.",
            "Jadwal keberangkatan bus itu sangat teratur, datang setiap sepuluh menit sekali."
        ),
        correctAnswer = "Gerakan tupai kecil itu sangat lincah, dalam sekejap sudah memanjat hingga puncak pohon.",
        audioToSpeak = "小松鼠的动作十分灵活一眨眼就爬到了树顶。"
    ),

    Exercise(
        id = "u139_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "学 外语 不能 死记硬背 要 学会 灵活 运用 到 对话 中",
        targetPinyin = "Xué wàiyǔ bùnéng sǐjìyìngbèi yào xuéhuì línghuó yùnyòng dào duìhuà zhōng",
        targetTranslation = "Belajar bahasa asing tidak boleh menghafal kaku, harus belajar menerapkannya secara fleksibel dalam percakapan.",
        sentenceWithBlank = "Belajar bahasa asing tidak boleh menghafal kaku, harus belajar menerapkannya secara ________ dalam percakapan.",
        options = listOf("fleksibel", "lebar", "asing", "mendasar"),
        correctAnswer = "fleksibel",
        audioToSpeak = "学外语不能死记硬背要学会灵活运用到对话中。"
    ),

    Exercise(
        id = "u139_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Museum alam ini memamerkan ratusan spesimen serangga langka.",
        targetHanzi = "自然 博物馆 展出 了 许多 昆虫 标本",
        targetPinyin = "Zìrán bówùguǎn zhǎnchū le xǔduō kūnchóng biāoběn",
        wordChips = listOf("自然:Zìrán", "博物馆:bówùguǎn", "展出:zhǎnchū", "了:le", "许多:xǔduō", "昆虫:kūnchóng", "标本:biāoběn"),
        correctAnswer = "自然,博物馆,展出,了,许多,昆虫,标本",
        illustrationRes = 0,
        audioToSpeak = "自然博物馆展出了许多昆虫标本。"
    ),

    Exercise(
        id = "u139_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Waktu kerja di perusahaan ini cukup fleksibel dan nyaman.",
        targetHanzi = "这 家 公司 的 上班 时间 很 灵活",
        targetPinyin = "Zhè jiā gōngsī de shàngbān shíjiān hěn línghuó",
        wordChips = listOf("这:Zhè", "家:jiā", "公司:gōngsī", "的:de", "上班:shàngbān", "时间:shíjiān", "很:hěn", "灵活:línghuó"),
        correctAnswer = "这,家,公司,的,上班,时间,很,灵活",
        audioToSpeak = "这家公司的上班时间很灵活。"
    )
)

val bab139Stage3Part2Exercises = listOf(
    Exercise(
        id = "u139_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "牛仔裤",
        targetPinyin = "niúzǎikù",
        targetTranslation = "celana jins",
        correctAnswer = "celana jins",
        audioToSpeak = "牛仔裤",
        pictureOptions = listOf(
            PictureOption("u139_s3_p2_q1_o_1", "celana jins", "", R.drawable.art_cloth_pants, true),
            PictureOption("u139_s3_p2_q1_o_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u139_s3_p2_q1_o_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u139_s3_p2_q1_o_4", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u139_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "去世",
        targetPinyin = "qùshì",
        targetTranslation = "meninggal dunia / wafat",
        correctAnswer = "meninggal dunia / wafat",
        audioToSpeak = "去世",
        pictureOptions = listOf(
            PictureOption("u139_s3_p2_q2_o_1", "meninggal dunia / wafat", "", R.drawable.art_rel_care, true),
            PictureOption("u139_s3_p2_q2_o_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u139_s3_p2_q2_o_3", "kopi", "", R.drawable.art_food_cup, false),
            PictureOption("u139_s3_p2_q2_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u139_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u139_s3_p2_q3_1", "牛仔裤", "niúzǎikù", "celana jins"),
            MatchPairItem("u139_s3_p2_q3_2", "去世", "qùshì", "wafat / meninggal"),
            MatchPairItem("u139_s3_p2_q3_3", "休闲", "xiūxián", "santai / kasual"),
            MatchPairItem("u139_s3_p2_q3_4", "怀念", "huáiniàn", "mengenang")
        )
    ),

    Exercise(
        id = "u139_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "celana jins",
        sentenceWithBlank = "牛仔裤 (________)",
        targetHanzi = "牛仔裤",
        targetPinyin = "niúzǎikù",
        correctAnswer = "niuzaiku",
        keyboardKeys = listOf("n", "i", "u", "z", "a", "k", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "牛仔裤"
    ),

    Exercise(
        id = "u139_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "meninggal dunia / wafat",
        sentenceWithBlank = "去世 (________)",
        targetHanzi = "去世",
        targetPinyin = "qùshì",
        correctAnswer = "qushi",
        keyboardKeys = listOf("q", "u", "s", "h", "i", "a", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "去世"
    ),

    Exercise(
        id = "u139_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "去 郊外 参观 农场 穿 一 条 耐磨 的 牛仔裤 最 方便 了",
        targetPinyin = "Qù jiāowài cānguān nóngchǎng chuān yì tiáo nàimó de niúzǎikù zuì fāngbiàn le",
        targetTranslation = "Pergi mengunjungi peternakan di pinggiran kota paling praktis memakai celana jins yang awet.",
        options = listOf(
            "Pergi mengunjungi peternakan di pinggiran kota paling praktis memakai celana jins yang awet.",
            "Pergi berenang di kolam pagi hari paling nyaman membawa handuk bersih dan kacamata renang.",
            "Pergi ke perpustakaan sore hari paling tenang duduk di dekat jendela menghadap taman.",
            "Pergi ke pasar pagi paling seru mencicipi bubur hangat bersama keluarga."
        ),
        correctAnswer = "Pergi mengunjungi peternakan di pinggiran kota paling praktis memakai celana jins yang awet.",
        audioToSpeak = "去郊外参观农场穿一条耐磨的牛仔裤最方便了。"
    ),

    Exercise(
        id = "u139_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "那 位 毕生 致力 于 动物 保护 的 老 教授 去年 去世 了",
        targetPinyin = "Nà wèi bìshēng zhìlì yú dòngwù bǎohù de lǎo jiàoshòu qùnián qùshì le",
        targetTranslation = "Profesor tua yang sepanjang hidupnya mengabdi pada pelestarian satwa itu wafat tahun lalu.",
        options = listOf(
            "Profesor tua yang sepanjang hidupnya mengabdi pada pelestarian satwa itu wafat tahun lalu.",
            "Pelatih muda yang baru bergabung di klub olahraga itu memimpin latihan pagi ini.",
            "Pemilik toko bunga di ujung jalan itu baru saja menanam beberapa pot melati baru.",
            "Pemandu wisata ramah di museum kota itu menjelaskan sejarah keramik dengan sangat jelas."
        ),
        correctAnswer = "Profesor tua yang sepanjang hidupnya mengabdi pada pelestarian satwa itu wafat tahun lalu.",
        audioToSpeak = "那位毕生致力于动物保护的老教授去年去世了。"
    ),

    Exercise(
        id = "u139_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "这 条 深蓝色 的 牛仔裤 穿 起来 既 舒服 又 百搭",
        targetPinyin = "Zhè tiáo shēnlánsè de niúzǎikù chuān qǐlái jì shūfu yòu bǎidā",
        targetTranslation = "Celana jins biru tua ini terasa nyaman dipakai sekaligus mudah dipadukan.",
        sentenceWithBlank = "________ biru tua ini terasa nyaman dipakai sekaligus mudah dipadukan.",
        options = listOf("Celana jins", "Album foto", "Serangga", "Hewan peliharaan"),
        correctAnswer = "Celana jins",
        audioToSpeak = "这条深蓝色的牛仔裤穿起来既舒服又百搭。"
    ),

    Exercise(
        id = "u139_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Meskipun beliau telah wafat, karya-karyanya tetap dikenang banyak orang.",
        targetHanzi = "虽然 老人 去世 了 大家 依然 怀念 他",
        targetPinyin = "Suīrán lǎorén qùshì le dàjiā yīrán huáiniàn tā",
        wordChips = listOf("虽然:Suīrán", "老人:lǎorén", "去世:qùshì", "了:le", "大家:dàjiā", "依然:yīrán", "怀念:huáiniàn", "他:tā"),
        correctAnswer = "虽然,老人,去世,了,大家,依然,怀念,他",
        illustrationRes = 0,
        audioToSpeak = "虽然老人去世了大家依然怀念他。"
    ),

    Exercise(
        id = "u139_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Ia suka memakai kaus putih dan celana jins saat akhir pekan.",
        targetHanzi = "他 周末 喜欢 穿 白衬衫 配 牛仔裤",
        targetPinyin = "Tā zhōumò xǐhuan chuān báichènshān pèi niúzǎikù",
        wordChips = listOf("他:Tā", "周末:zhōumò", "喜欢:xǐhuan", "穿:chuān", "白衬衫:báichènshān", "配:pèi", "牛仔裤:niúzǎikù"),
        correctAnswer = "他,周末,喜欢,穿,白衬衫,配,牛仔裤",
        audioToSpeak = "他周末喜欢穿白衬衫配牛仔裤。"
    )
)
