package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab52Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (选择 -> memilih / pilihan)
    Exercise(
        id = "u52_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "选择",
        targetPinyin = "xuǎnzé",
        targetTranslation = "memilih",
        correctAnswer = "memilih",
        audioToSpeak = "选择",
        pictureOptions = listOf(
            PictureOption("u52_s5_p1_opt1", "memilih", "", R.drawable.art_edu_study, true),
            PictureOption("u52_s5_p1_opt2", "jam", "", R.drawable.art_calendar_clock, false),
            PictureOption("u52_s5_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u52_s5_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Isi jurusan adalah pilihan penting hidup.)
    Exercise(
        id = "u52_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendaftar jurusan adalah pilihan krusial dalam hidup.",
        targetHanzi = "填报 志愿 是 人生 的 重要 选择 。",
        targetPinyin = "Tiánbào zhìyuàn shì rénshēng de zhòngyào xuǎnzé .",
        wordChips = listOf("填报:Tiánbào", "志愿:zhìyuàn", "是:shì", "人生:rénshēng", "的:de", "重要:zhòngyào", "选择:xuǎnzé", "。:."),
        correctAnswer = "填报,志愿,是,人生,的,重要,选择,。",
        audioToSpeak = "高中毕业填报志愿是人生中面临的一次关键而重大的选择。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Pilihan & Raib Lenyap)
    Exercise(
        id = "u52_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s5_p1_m1", "选择", "xuǎnzé", "memilih / opsi"),
            MatchPairItem("u52_s5_p1_m2", "不见", "bújiàn", "hilang lenyap"),
            MatchPairItem("u52_s5_p1_m3", "志愿", "zhìyuàn", "pilihan jurusan"),
            MatchPairItem("u52_s5_p1_m4", "手套", "shǒutào", "sarung tangan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (memilih -> xuǎnzé)
    Exercise(
        id = "u52_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memilih / opsi pilihan",
        sentenceWithBlank = "选择 (________)",
        targetHanzi = "选择",
        targetPinyin = "xuǎnzé",
        correctAnswer = "xuanze",
        keyboardKeys = listOf("x", "u", "a", "n", "z", "e", "i", "o", "b", "d", "g", "h"),
        audioToSpeak = "选择"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u52_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sarung tangan di saku kok mendadak lenyap?",
        targetHanzi = "放 口袋 的 手套 怎么 不见 了 ？",
        targetPinyin = "Fàng kǒudài de shǒutào zěnme bújiàn le ?",
        wordChips = listOf("放:Fàng", "口袋:kǒudài", "的:de", "手套:shǒutào", "怎么:zěnme", "不见:bújiàn", "了:le", "？:?"),
        correctAnswer = "放,口袋,的,手套,怎么,不见,了,？",
        illustrationRes = 0,
        audioToSpeak = "放在外套口袋里的那副黑色皮手套怎么突然不见了？"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u52_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "面对 诸多 选项 ， 你 要 慎重 选择 。",
        targetPinyin = "Miànduì zhūduō xuǎnxiàng , nǐ yào shènzhòng xuǎnzé .",
        targetTranslation = "Menghadapi banyak opsi, kamu harus memilih cermat.",
        correctAnswer = "Miànduì zhūduō xuǎnxiàng , nǐ yào shènzhòng xuǎnzé .\n面对 诸多 选项 ， 你 要 慎重 选择 。",
        options = listOf(
            "Miànduì zhūduō xuǎnxiàng , nǐ yào shènzhòng xuǎnzé .\n面对 诸多 选项 ， 你 要 慎重 选择 。",
            "Féngzhe gèbān chàlù , ěr xū shěnshèn juézé .\n逢着 各般 岔路 ， 尔 须 审慎 抉择 。",
            "Líndào guānjiàn guānkǒu , zán yí zhōuquán quánhéng .\n临到 关键 关口 ， 咱 宜 周全 权衡 。"
        ),
        audioToSpeak = "面对诸多选项，你要慎重选择。"
    ),

    // 7. Soal 7: Pilihan Gambar (不见 -> hilang lenyap)
    Exercise(
        id = "u52_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不见",
        targetPinyin = "bújiàn",
        targetTranslation = "hilang",
        correctAnswer = "hilang",
        audioToSpeak = "不见",
        pictureOptions = listOf(
            PictureOption("u52_s5_p1_opt7_1", "hilang", "", R.drawable.art_body_face, true),
            PictureOption("u52_s5_p1_opt7_2", "gembira", "", R.drawable.ic_comm_happy, false),
            PictureOption("u52_s5_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u52_s5_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (hilang -> bújiàn)
    Exercise(
        id = "u52_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hilang / tidak tampak",
        sentenceWithBlank = "不见 (________)",
        targetHanzi = "不见",
        targetPinyin = "bújiàn",
        correctAnswer = "bujian",
        keyboardKeys = listOf("b", "u", "j", "i", "a", "n", "e", "o", "d", "g", "h", "l"),
        audioToSpeak = "不见"
    ),

    // 9. Soal 9: Susun Kalimat (Kacamata yang tadi dipakai mendadak hilang.)
    Exercise(
        id = "u52_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kacamata yang tadi dipakai mendadak lenyap hilang.",
        targetHanzi = "刚才 戴 的 眼镜 突然 不见 了 。",
        targetPinyin = "Gāngcái dài de yǎnjìng tūrán bújiàn le .",
        wordChips = listOf("刚才:Gāngcái", "戴:dài", "的:de", "眼镜:yǎnjìng", "突然:tūrán", "不见:bújiàn", "了:le", "。:."),
        correctAnswer = "刚才,戴,的,眼镜,突然,不见,了,。",
        audioToSpeak = "刚才戴的眼镜突然不见了。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Pilihan & Lenyap)
    Exercise(
        id = "u52_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s5_p1_m10_1", "选择", "xuǎnzé", "memilih"),
            MatchPairItem("u52_s5_p1_m10_2", "不见", "bújiàn", "raib hilang"),
            MatchPairItem("u52_s5_p1_m3", "眼镜", "yǎnjìng", "kacamata"),
            MatchPairItem("u52_s5_p1_m4", "慎重", "shènzhòng", "hati-hati")
        )
    )
)

val bab52Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (不行 -> tidak boleh / tak bisa)
    Exercise(
        id = "u52_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "不行",
        targetPinyin = "bùxíng",
        targetTranslation = "tidak boleh",
        correctAnswer = "tidak boleh",
        audioToSpeak = "不行",
        pictureOptions = listOf(
            PictureOption("u52_s5_p2_opt1", "tidak boleh", "", R.drawable.art_weather_cold, true),
            PictureOption("u52_s5_p2_opt2", "matahari", "", R.drawable.art_sun_morning, false),
            PictureOption("u52_s5_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u52_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Menyeberang sembarangan di tol tak boleh.)
    Exercise(
        id = "u52_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di jalan bebas hambatan sembarangan menyeberang mutlak tidak boleh.",
        targetHanzi = "在 高速公路 随意 横穿 绝对 不行 。",
        targetPinyin = "Zài gāosùgōnglù suíyì héngchuān juéduì bùxíng .",
        wordChips = listOf("在:Zài", "高速公路:gāosùgōnglù", "随意:suíyì", "横穿:héngchuān", "绝对:juéduì", "不行:bùxíng", "。:."),
        correctAnswer = "在,高速公路,随意,横穿,绝对,不行,。",
        audioToSpeak = "在没有斑马线的高速公路上随意横穿是绝对不行的。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tak Boleh & Boleh)
    Exercise(
        id = "u52_s5_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s5_p2_m1", "不行", "bùxíng", "tak boleh / tak bisa"),
            MatchPairItem("u52_s5_p2_m2", "行", "xíng", "boleh / bisa oke"),
            MatchPairItem("u52_s5_p2_m3_1", "横穿", "héngchuān", "menyeberang"),
            MatchPairItem("u52_s5_p2_m4", "充裕", "chōngyù", "cukup luang")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (tidak boleh -> bùxíng)
    Exercise(
        id = "u52_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tidak boleh / tak bisa",
        sentenceWithBlank = "不行 (________)",
        targetHanzi = "不行",
        targetPinyin = "bùxíng",
        correctAnswer = "buxing",
        keyboardKeys = listOf("b", "u", "x", "i", "n", "g", "a", "e", "o", "d", "h", "j"),
        audioToSpeak = "不行"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u52_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok pagi waktu luang, kita lari pagi boleh tidak?",
        targetHanzi = "明晨 时间 充裕 ， 咱们 晨跑 行不行 ？",
        targetPinyin = "Míngchén shíjiān chōngyù , zánmen chénpǎo xíngbùxíng ?",
        wordChips = listOf("明晨:Míngchén", "时间:shíjiān", "充裕:chōngyù", "，:,", "咱们:zánmen", "晨跑:chénpǎo", "行不行:xíngbùxíng", "？:?"),
        correctAnswer = "明晨,时间,充裕,，,咱们,晨跑,行不行,？",
        illustrationRes = 0,
        audioToSpeak = "如果你明天早晨时间充裕，咱们一块儿去晨跑行不行？"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u52_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "只 讲 理论 不 付诸 实践 是 不行 的 。",
        targetPinyin = "Zhǐ jiǎng lǐlùn bù fùzhū shíjiàn shì bùxíng de .",
        targetTranslation = "Hanya omong teori tanpa praktik tidaklah bisa.",
        correctAnswer = "Zhǐ jiǎng lǐlùn bù fùzhū shíjiàn shì bùxíng de .\n只 讲 理论 不 付诸 实践 是 不行 的 。",
        options = listOf(
            "Zhǐ jiǎng lǐlùn bù fùzhū shíjiàn shì bùxíng de .\n只 讲 理论 不 付诸 实践 是 不行 的 。",
            "Jǐn tán kōnglǐ què tuōlí cāoliàn nǎi bùkě yě .\n仅 谈 空理 却 脱离 操练 乃 不可 也 。",
            "Guāng kuā hóngtú jìng quēshǎo luòshí shí bùtōng yǐ .\n光 夸 宏图 竟 缺少 落实 实 不通 矣 。"
        ),
        audioToSpeak = "只讲理论不付诸实践是不行的。"
    ),

    // 7. Soal 7: Pilihan Gambar (行 -> boleh / bisa)
    Exercise(
        id = "u52_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "行",
        targetPinyin = "xíng",
        targetTranslation = "boleh",
        correctAnswer = "boleh",
        audioToSpeak = "行",
        pictureOptions = listOf(
            PictureOption("u52_s5_p2_opt7_1", "boleh", "", R.drawable.art_trophy_celebration, true),
            PictureOption("u52_s5_p2_opt7_2", "jam", "", R.drawable.art_calendar_clock, false),
            PictureOption("u52_s5_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u52_s5_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (boleh -> xíng)
    Exercise(
        id = "u52_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bisa / boleh",
        sentenceWithBlank = "行 (________)",
        targetHanzi = "行",
        targetPinyin = "xíng",
        correctAnswer = "xing",
        keyboardKeys = listOf("x", "i", "n", "g", "a", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "行"
    ),

    // 9. Soal 9: Susun Kalimat (Besok sore jam 3 ketemu di perpus, boleh?)
    Exercise(
        id = "u52_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Besok sore jam tiga jumpa di perpustakaan, bolehkah?",
        targetHanzi = "明 天 下午 三 点 图书馆 见 ， 行 吗 ？",
        targetPinyin = "Míng tiān xiàwǔ sān diǎn túshūguǎn jiàn , xíng ma ?",
        wordChips = listOf("明:Míng", "天:tiān", "下午:xiàwǔ", "三:sān", "点:diǎn", "图书馆:túshūguǎn", "见:jiàn", "，:,", "行:xíng", "吗:ma", "？:?"),
        correctAnswer = "明,天,下午,三,点,图书馆,见,，,行,吗,？",
        audioToSpeak = "明天下午三点图书馆见，行吗？"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Konstruksi Bab 52)
    Exercise(
        id = "u52_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u52_s5_p2_m10_1", "把", "bǎ", "pola kalimat bǎ"),
            MatchPairItem("u52_s5_p2_m10_2", "被", "bèi", "kalimat pasif"),
            MatchPairItem("u52_s5_p2_m3", "不行", "bùxíng", "tak bisa"),
            MatchPairItem("u52_s5_p2_m4", "行", "xíng", "boleh sepakat")
        )
    )
)
