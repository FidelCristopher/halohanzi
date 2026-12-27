package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

// BAB 136 (New HSK 5) — Stage 5: 为, 伟大, 咬, 咨询
val bab136Stage5Part1Exercises = listOf(
    Exercise(
        id = "u136_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "为",
        targetPinyin = "wéi",
        targetTranslation = "menjadi / bertindak sebagai",
        correctAnswer = "menjadi / bertindak sebagai",
        audioToSpeak = "为",
        pictureOptions = listOf(
            PictureOption("u136_s5_p1_q1_o_1", "menjadi / bertindak sebagai", "", R.drawable.art_person_guru, true),
            PictureOption("u136_s5_p1_q1_o_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u136_s5_p1_q1_o_3", "sepatu", "", R.drawable.art_cloth_shoes, false),
            PictureOption("u136_s5_p1_q1_o_4", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),

    Exercise(
        id = "u136_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伟大",
        targetPinyin = "wěidà",
        targetTranslation = "agung / hebat / mulia",
        correctAnswer = "agung / hebat / mulia",
        audioToSpeak = "伟大",
        pictureOptions = listOf(
            PictureOption("u136_s5_p1_q2_o_1", "agung / hebat / mulia", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u136_s5_p1_q2_o_2", "tidur", "", R.drawable.art_action_sleep, false),
            PictureOption("u136_s5_p1_q2_o_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u136_s5_p1_q2_o_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u136_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s5_p1_q3_1", "为", "wéi", "menjadi / sebagai"),
            MatchPairItem("u136_s5_p1_q3_2", "伟大", "wěidà", "agung / mulia"),
            MatchPairItem("u136_s5_p1_q3_3", "母爱", "mǔài", "kasih ibu"),
            MatchPairItem("u136_s5_p1_q3_4", "自然", "zìrán", "alam")
        )
    ),

    Exercise(
        id = "u136_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menjadi / bertindak sebagai",
        sentenceWithBlank = "为 (________)",
        targetHanzi = "为",
        targetPinyin = "wéi",
        correctAnswer = "wei",
        keyboardKeys = listOf("w", "e", "i", "a", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "为"
    ),

    Exercise(
        id = "u136_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "agung / hebat / mulia",
        sentenceWithBlank = "伟大 (________)",
        targetHanzi = "伟大",
        targetPinyin = "wěidà",
        correctAnswer = "weida",
        keyboardKeys = listOf("w", "e", "i", "d", "a", "o", "u", "b", "g", "h", "j", "l"),
        audioToSpeak = "伟大"
    ),

    Exercise(
        id = "u136_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 座 国家 公园 被 评 为 全国 最 美 自然 景区 之一",
        targetPinyin = "Zhè zuò guójiā gōngyuán bèi píng wéi quánguó zuì měi zìrán jǐngqū zhīyī",
        targetTranslation = "Taman nasional ini dinobatkan sebagai salah satu kawasan wisata alam terindah di seluruh negeri.",
        options = listOf(
            "Taman nasional ini dinobatkan sebagai salah satu kawasan wisata alam terindah di seluruh negeri.",
            "Restoran kecil di pojok jalan ini terkenal dengan hidangan mi kuah daging sapi.",
            "Kereta malam menuju utara ini berangkat tepat pukul sembilan malam dari peron dua.",
            "Kelas bahasa Mandarin untuk pemula ini diadakan setiap hari Selasa dan Kamis sore."
        ),
        correctAnswer = "Taman nasional ini dinobatkan sebagai salah satu kawasan wisata alam terindah di seluruh negeri.",
        audioToSpeak = "这座国家公园被评为全国最美自然景区之一。"
    ),

    Exercise(
        id = "u136_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "大自然 的 鬼斧神工 创造 了 许多 伟大 的 地理 奇观",
        targetPinyin = "Dàzìrán de guǐfǔshéngōng chuàngzào le xǔduō wěidà de dìlǐ qíguān",
        targetTranslation = "Keajaiban karya alam telah menciptakan banyak keajaiban geografis yang agung.",
        options = listOf(
            "Keajaiban karya alam telah menciptakan banyak keajaiban geografis yang agung.",
            "Ketekunan belajar setiap hari membantu siswa memahami tata bahasa dengan cepat.",
            "Kehangatan obrolan keluarga di meja makan membuat suasana rumah selalu nyaman.",
            "Kebiasaan bersepeda ke kantor membantu mengurangi kemacetan sekaligus menjaga kesehatan."
        ),
        correctAnswer = "Keajaiban karya alam telah menciptakan banyak keajaiban geografis yang agung.",
        audioToSpeak = "大自然的鬼斧神工创造了许多伟大的地理奇观。"
    ),

    Exercise(
        id = "u136_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "无私 的 母爱 是 世界上 最 温暖 最 伟大 的 情感",
        targetPinyin = "Wúsī de mǔài shì shìjièshàng zuì wēnnuǎn zuì wěidà de qínggǎn",
        targetTranslation = "Kasih sayang ibu yang tulus adalah perasaan paling hangat dan paling mulia di dunia.",
        sentenceWithBlank = "Kasih sayang ibu yang tulus adalah perasaan paling hangat dan paling ________ di dunia.",
        options = listOf("mulia", "penasaran", "kering", "licin"),
        correctAnswer = "mulia",
        audioToSpeak = "无私的母爱是世界上最温暖最伟大的情感。"
    ),

    Exercise(
        id = "u136_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia terpilih menjadi ketua panitia kegiatan pecinta alam.",
        targetHanzi = "他 被 选 为 环保 协会 会长",
        targetPinyin = "Tā bèi xuǎn wéi huánbǎo xiéhuì huìzhǎng",
        wordChips = listOf("他:Tā", "被:bèi", "选:xuǎn", "为:wéi", "环保:huánbǎo", "协会:xiéhuì", "会长:huìzhǎng"),
        correctAnswer = "他,被,选,为,环保,协会,会长",
        illustrationRes = 0,
        audioToSpeak = "他被选为环保协会会长。"
    ),

    Exercise(
        id = "u136_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Banyak ilmuwan hebat telah memberikan sumbangsih besar bagi umat manusia.",
        targetHanzi = "许多 伟大 的 科学家 造福 了 人类",
        targetPinyin = "Xǔduō wěidà de kēxuéjiā zàofú le rénlèi",
        wordChips = listOf("许多:Xǔduō", "伟大:wěidà", "的:de", "科学家:kēxuéjiā", "造福:zàofú", "了:le", "人类:rénlèi"),
        correctAnswer = "许多,伟大,的,科学家,造福,了,人类",
        audioToSpeak = "许多伟大的科学家造福了人类。"
    )
)

val bab136Stage5Part2Exercises = listOf(
    Exercise(
        id = "u136_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "咬",
        targetPinyin = "yǎo",
        targetTranslation = "menggigit",
        correctAnswer = "menggigit",
        audioToSpeak = "咬",
        pictureOptions = listOf(
            PictureOption("u136_s5_p2_q1_o_1", "menggigit", "", R.drawable.art_action_eat, true),
            PictureOption("u136_s5_p2_q1_o_2", "minum", "", R.drawable.art_action_drink, false),
            PictureOption("u136_s5_p2_q1_o_3", "kamar", "", R.drawable.art_fam_room, false),
            PictureOption("u136_s5_p2_q1_o_4", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u136_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "咨询",
        targetPinyin = "zīxún",
        targetTranslation = "berkonsultasi / menanyakan informasi",
        correctAnswer = "berkonsultasi / menanyakan informasi",
        audioToSpeak = "咨询",
        pictureOptions = listOf(
            PictureOption("u136_s5_p2_q2_o_1", "berkonsultasi / menanyakan informasi", "", R.drawable.art_work_clipboard, true),
            PictureOption("u136_s5_p2_q2_o_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u136_s5_p2_q2_o_3", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u136_s5_p2_q2_o_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u136_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u136_s5_p2_q3_1", "咬", "yǎo", "menggigit"),
            MatchPairItem("u136_s5_p2_q3_2", "咨询", "zīxún", "berkonsultasi"),
            MatchPairItem("u136_s5_p2_q3_3", "蚊子", "wénzi", "nyamuk"),
            MatchPairItem("u136_s5_p2_q3_4", "问题", "wèntí", "pertanyaan")
        )
    ),

    Exercise(
        id = "u136_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggigit",
        sentenceWithBlank = "咬 (________)",
        targetHanzi = "咬",
        targetPinyin = "yǎo",
        correctAnswer = "yao",
        keyboardKeys = listOf("y", "a", "o", "e", "i", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "咬"
    ),

    Exercise(
        id = "u136_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "berkonsultasi / menanyakan informasi",
        sentenceWithBlank = "咨询 (________)",
        targetHanzi = "咨询",
        targetPinyin = "zīxún",
        correctAnswer = "zixun",
        keyboardKeys = listOf("z", "i", "x", "u", "n", "a", "e", "o", "b", "d", "g", "h"),
        audioToSpeak = "咨询"
    ),

    Exercise(
        id = "u136_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "夏天 晚上 去 湖 边 纳凉 要 喷 防蚊液 免得 被 蚊子 咬",
        targetPinyin = "Xiàtiān wǎnshang qù hú biān nàliáng yào pēn fángwényè miǎnde bèi wénzi yǎo",
        targetTranslation = "Malam musim panas saat bersantai di tepi danau, semprotkan losion antinyamuk agar tidak digigit nyamuk.",
        options = listOf(
            "Malam musim panas saat bersantai di tepi danau, semprotkan losion antinyamuk agar tidak digigit nyamuk.",
            "Pagi hari saat berolahraga di taman, pakailah sepatu lari yang empuk agar kaki nyaman.",
            "Siang hari saat cuaca terik, bawalah topi lebar agar wajah terlindung dari sinar matahari.",
            "Sore hari saat pulang kantor, mampirlah ke toko buah untuk membeli jeruk segar."
        ),
        correctAnswer = "Malam musim panas saat bersantai di tepi danau, semprotkan losion antinyamuk agar tidak digigit nyamuk.",
        audioToSpeak = "夏天晚上去湖边纳凉要喷防蚊液免得被蚊子咬。"
    ),

    Exercise(
        id = "u136_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "关于 登山 路线 和 天气 情况 您 可以 随时 打 电话 咨询",
        targetPinyin = "Guānyú dēngshān lùxiàn hé tiānqì qíngkuàng nín kěyǐ suíshí dǎ diànhuà zīxún",
        targetTranslation = "Mengenai rute pendakian dan kondisi cuaca, Anda dapat menelepon kapan saja untuk berkonsultasi.",
        options = listOf(
            "Mengenai rute pendakian dan kondisi cuaca, Anda dapat menelepon kapan saja untuk berkonsultasi.",
            "Mengenai jadwal libur sekolah bulan depan, pengumuman resmi sudah ditempel di papan.",
            "Mengenai menu makan siang hari ini, koki menyiapkan ikan bakar dan tumis kangkung.",
            "Mengenai alamat toko buku baru itu, lokasinya tepat di seberang stasiun utama."
        ),
        correctAnswer = "Mengenai rute pendakian dan kondisi cuaca, Anda dapat menelepon kapan saja untuk berkonsultasi.",
        audioToSpeak = "关于登山路线和天气情况您可以随时打电话咨询。"
    ),

    Exercise(
        id = "u136_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "景区 门口 设有 游客 咨询 台 方便 大家 免费 问路",
        targetPinyin = "Jǐngqū ménkǒu shèyǒu yóukè zīxún tái fāngbiàn dàjiā miǎnfèi wènlù",
        targetTranslation = "Di pintu masuk kawasan wisata tersedia meja informasi konsultasi agar wisatawan mudah bertanya arah.",
        sentenceWithBlank = "Di pintu masuk kawasan wisata tersedia meja ________ agar wisatawan mudah bertanya arah.",
        options = listOf("konsultasi", "keajaiban", "gurun", "bea cukai"),
        correctAnswer = "konsultasi",
        audioToSpeak = "景区门口设有游客咨询台方便大家免费问路。"
    ),

    Exercise(
        id = "u136_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ia menggigit sebutir apel merah yang renyah dan manis.",
        targetHanzi = "他 咬 了 一 口 又 脆 又 甜 的 苹果",
        targetPinyin = "Tā yǎo le yì kǒu yòu cuì yòu tián de píngguǒ",
        wordChips = listOf("他:Tā", "咬:yǎo", "了:le", "一:yì", "口:kǒu", "又:yòu", "脆:cuì", "又:yòu", "甜:tián", "的:de", "苹果:píngguǒ"),
        correctAnswer = "他,咬,了,一,口,又,脆,又,甜,的,苹果",
        illustrationRes = 0,
        audioToSpeak = "他咬了一口又脆又甜的苹果。"
    ),

    Exercise(
        id = "u136_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jika ada pertanyaan tentang tiket, silakan berkonsultasi di loket depan.",
        targetHanzi = "有 疑问 请 去 前台 咨询 工作人员",
        targetPinyin = "Yǒu yíwèn qǐng qù qiántái zīxún gōngzuòrényuán",
        wordChips = listOf("有:Yǒu", "疑问:yíwèn", "请:qǐng", "去:qù", "前台:qiántái", "咨询:zīxún", "工作人员:gōngzuòrényuán"),
        correctAnswer = "有,疑问,请,去,前台,咨询,工作人员",
        audioToSpeak = "有疑问请去前台咨询工作人员。"
    )
)
