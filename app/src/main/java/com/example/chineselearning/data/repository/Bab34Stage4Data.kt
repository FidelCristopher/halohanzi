package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab34Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (瓶子 -> botol)
    Exercise(
        id = "u34_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "瓶子",
        targetPinyin = "píngzi",
        targetTranslation = "botol",
        correctAnswer = "botol",
        audioToSpeak = "瓶子",
        pictureOptions = listOf(
            PictureOption("u34_s4_p1_opt1", "botol", "", R.drawable.ic_food_water, true),
            PictureOption("u34_s4_p1_opt2", "teh", "", R.drawable.ic_food_tea, false),
            PictureOption("u34_s4_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u34_s4_p1_opt4", "kakek", "", R.drawable.art_fam_grandfather, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Buang botol kosong ke tempat sampah.)
    Exercise(
        id = "u34_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tolong buang botol kosong yang sudah diminum ke tong sampah.",
        targetHanzi = "请 把 喝 完 的 空 瓶子 扔 进 垃圾桶 。",
        targetPinyin = "Qǐng bǎ hē wán de kōng píngzi rēng jìn lājītǒng .",
        wordChips = listOf("请:qǐng", "把:bǎ", "喝:hē", "完:wán", "的:de", "空:kōng", "瓶子:píngzi", "扔:rēng", "进:jìn", "垃圾桶:lājītǒng", "。:."),
        correctAnswer = "请,把,喝,完,的,空,瓶子,扔,进,垃圾桶,。",
        audioToSpeak = "请把喝完的空瓶子扔进垃圾桶。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Botol & Minuman)
    Exercise(
        id = "u34_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s4_p1_m1", "瓶子", "píngzi", "botol"),
            MatchPairItem("u34_s4_p1_m2", "饮料", "yǐnliào", "minuman"),
            MatchPairItem("u34_s4_p1_m3", "冰箱", "bīngxiāng", "kulkas"),
            MatchPairItem("u34_s4_p1_m4", "果汁", "guǒzhī", "jus buah")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (botol -> píngzi)
    Exercise(
        id = "u34_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "botol",
        sentenceWithBlank = "瓶子 (________)",
        targetHanzi = "瓶子",
        targetPinyin = "píngzi",
        correctAnswer = "pingzi",
        keyboardKeys = listOf("p", "i", "n", "g", "z", "a", "e", "o", "u", "b", "d", "h"),
        audioToSpeak = "瓶子"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u34_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di dalam kulkas ada jus buah dan bermacam-macam minuman.",
        targetHanzi = "冰箱 里 有 果汁 和 各 种 各 样 的 饮料 。",
        targetPinyin = "Bīngxiāng lǐ yǒu guǒzhī hé gè zhǒng gè yàng de yǐnliào .",
        wordChips = listOf("冰箱:bīngxiāng", "里:lǐ", "有:yǒu", "果汁:guǒzhī", "和:hé", "各:gè", "种:zhǒng", "各:gè", "样:yàng", "的:de", "饮料:yǐnliào", "。:."),
        correctAnswer = "冰箱,里,有,果汁,和,各,种,各,样,的,饮料,。",
        illustrationRes = 0,
        audioToSpeak = "冰箱里有果汁和各种各样的冷饮饮料。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u34_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 想要 喝 什么 样 的 饮料 ？",
        targetPinyin = "Nǐ xiǎngyào hē shénme yàng de yǐnliào ?",
        targetTranslation = "Kamu ingin minum minuman jenis apa?",
        correctAnswer = "Nǐ xiǎngyào hē shénme yàng de yǐnliào ?\n你 想要 喝 什么 样 的 饮料 ？",
        options = listOf(
            "Nǐ xiǎngyào hē shénme yàng de yǐnliào ?\n你 想要 喝 什么 样 的 饮料 ？",
            "Tā xiǎngyào chī shénme yàng de miànbāo ?\n他 想要 吃 什么 样 的 面包 ？",
            "Nǐ xiǎngyào mǎi shénme yàng de yīfu ?\n你 想要 买 什么 样 的 衣服 ？"
        ),
        audioToSpeak = "你想要喝什么样的饮料？"
    ),

    // 7. Soal 7: Pilihan Gambar (饮料 -> minuman)
    Exercise(
        id = "u34_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "饮料",
        targetPinyin = "yǐnliào",
        targetTranslation = "minuman",
        correctAnswer = "minuman",
        audioToSpeak = "饮料",
        pictureOptions = listOf(
            PictureOption("u34_s4_p1_opt7_1", "minuman", "", R.drawable.ic_food_water, true),
            PictureOption("u34_s4_p1_opt7_2", "roti", "", R.drawable.ic_food_bread, false),
            PictureOption("u34_s4_p1_opt7_3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u34_s4_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (minuman -> yǐnliào)
    Exercise(
        id = "u34_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "minuman",
        sentenceWithBlank = "饮料 (________)",
        targetHanzi = "饮料",
        targetPinyin = "yǐnliào",
        correctAnswer = "yinliao",
        keyboardKeys = listOf("y", "i", "n", "l", "a", "o", "e", "u", "b", "d", "g", "h"),
        audioToSpeak = "饮料"
    ),

    // 9. Soal 9: Susun Kalimat (Di atas meja ada dua botol minuman segar.)
    Exercise(
        id = "u34_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di atas meja ada dua botol minuman segar.",
        targetHanzi = "桌 上 放 着 两 瓶 新鲜 的 饮料 。",
        targetPinyin = "Zhuō shang fàng zhe liǎng píng xīnxiān de yǐnliào .",
        wordChips = listOf("桌:zhuō", "上:shang", "放:fàng", "着:zhe", "两:liǎng", "瓶:píng", "新鲜:xīnxiān", "的:de", "饮料:yǐnliào", "。:."),
        correctAnswer = "桌,上,放,着,两,瓶,新鲜,的,饮料,。",
        audioToSpeak = "桌上放着两瓶新鲜的饮料。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Botol & Minuman)
    Exercise(
        id = "u34_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s4_p1_m10_1", "瓶子", "píngzi", "botol"),
            MatchPairItem("u34_s4_p1_m2", "饮料", "yǐnliào", "minuman"),
            MatchPairItem("u34_s4_p1_m3", "垃圾桶", "lājītǒng", "tempat sampah"),
            MatchPairItem("u34_s4_p1_m4", "新鲜", "xīnxiān", "segar")
        )
    )
)

val bab34Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (啤酒 -> bir)
    Exercise(
        id = "u34_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "啤酒",
        targetPinyin = "píjiǔ",
        targetTranslation = "bir",
        correctAnswer = "bir",
        audioToSpeak = "啤酒",
        pictureOptions = listOf(
            PictureOption("u34_s4_p2_opt1", "bir", "", R.drawable.ic_drink_green_tea, true),
            PictureOption("u34_s4_p2_opt2", "kopi", "", R.drawable.ic_drink_coffee, false),
            PictureOption("u34_s4_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u34_s4_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Nonton bola minum bir dingin sangat nikmat.)
    Exercise(
        id = "u34_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat nonton bola minum segelas bir dingin sangat nikmat.",
        targetHanzi = "看 球赛 的 时候 喝 一 杯 冰 啤酒 很 过瘾 。",
        targetPinyin = "Kàn qiúsài de shíhou hē yì bēi bīng píjiǔ hěn guòyǐn .",
        wordChips = listOf("看:kàn", "球赛:qiúsài", "的:de", "时候:shíhou", "喝:hē", "一:yì", "杯:bēi", "冰:bīng", "啤酒:píjiǔ", "很:hěn", "过瘾:guòyǐn", "。:."),
        correctAnswer = "看,球赛,的,时候,喝,一,杯,冰,啤酒,很,过瘾,。",
        audioToSpeak = "看球赛的时候喝一杯冰啤酒很过瘾。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Bir & Alkohol)
    Exercise(
        id = "u34_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s4_p2_m1", "啤酒", "píjiǔ", "bir"),
            MatchPairItem("u34_s4_p2_m2", "酒", "jiǔ", "arak / alkohol"),
            MatchPairItem("u34_s4_p2_m3", "开车", "kāichē", "mengemudi mobil"),
            MatchPairItem("u34_s4_p2_m4", "球赛", "qiúsài", "pertandingan bola")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (bir -> píjiǔ)
    Exercise(
        id = "u34_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bir",
        sentenceWithBlank = "啤酒 (________)",
        targetHanzi = "啤酒",
        targetPinyin = "píjiǔ",
        correctAnswer = "pijiu",
        keyboardKeys = listOf("p", "i", "j", "u", "a", "e", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "啤酒"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u34_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat menyetir sama sekali tidak boleh minum alkohol.",
        targetHanzi = "开车 的 时候 绝对 不 能 喝 含有 酒精 的 酒 。",
        targetPinyin = "Kāichē de shíhou juéduì bù néng hē hányǒu jiǔjīng de jiǔ .",
        wordChips = listOf("开车:kāichē", "的:de", "时候:shíhou", "绝对:juéduì", "不:bù", "能:néng", "喝:hē", "含有:hányǒu", "酒精:jiǔjīng", "的:de", "酒:jiǔ", "。:."),
        correctAnswer = "开车,的,时候,绝对,不,能,喝,含有,酒精,的,酒,。",
        illustrationRes = 0,
        audioToSpeak = "开车的时候绝对不能喝含有酒精的酒。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u34_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 在 婚礼 上 喝 了 一点儿 红酒 。",
        targetPinyin = "Bàba zài hūnlǐ shang hē le yìdiǎnr hóngjiǔ .",
        targetTranslation = "Ayah di pernikahan minum sedikit anggur merah.",
        correctAnswer = "Bàba zài hūnlǐ shang hē le yìdiǎnr hóngjiǔ .\n爸爸 在 婚礼 上 喝 了 一点儿 红酒 。",
        options = listOf(
            "Bàba zài hūnlǐ shang hē le yìdiǎnr hóngjiǔ .\n爸爸 在 婚礼 上 喝 了 一点儿 红酒 。",
            "Gēge zài jùhuì shang hē le yìdiǎnr báijiǔ .\n哥哥 在 聚会 上 喝 了 一点儿 白酒 。",
            "Yéye zài wǎnyàn shang hē le yìdiǎnr rèchá .\n爷爷 在 晚宴 上 喝 了 一点儿 热茶 。"
        ),
        audioToSpeak = "爸爸在婚礼上喝了一点儿红酒。"
    ),

    // 7. Soal 7: Pilihan Gambar (酒 -> minuman beralkohol)
    Exercise(
        id = "u34_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "酒",
        targetPinyin = "jiǔ",
        targetTranslation = "minuman beralkohol",
        correctAnswer = "minuman beralkohol",
        audioToSpeak = "酒",
        pictureOptions = listOf(
            PictureOption("u34_s4_p2_opt7_1", "minuman beralkohol", "", R.drawable.ic_drink_black_tea, true),
            PictureOption("u34_s4_p2_opt7_2", "teh", "", R.drawable.ic_food_tea, false),
            PictureOption("u34_s4_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u34_s4_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (alkohol -> jiǔ)
    Exercise(
        id = "u34_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "minuman beralkohol",
        sentenceWithBlank = "酒 (________)",
        targetHanzi = "酒",
        targetPinyin = "jiǔ",
        correctAnswer = "jiu",
        keyboardKeys = listOf("j", "i", "u", "a", "e", "o", "b", "d", "g", "h", "l", "m"),
        audioToSpeak = "酒"
    ),

    // 9. Soal 9: Susun Kalimat (Malam ini kami memesan dua botol bir dingin.)
    Exercise(
        id = "u34_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Malam ini kami memesan dua botol bir dingin.",
        targetHanzi = "今天 晚上 我们 点 了 两 瓶 冰 啤酒 。",
        targetPinyin = "Jīntiān wǎnshang wǒmen diǎn le liǎng píng bīng píjiǔ .",
        wordChips = listOf("今天:jīntiān", "晚上:wǎnshang", "我们:wǒmen", "点:diǎn", "了:le", "两:liǎng", "瓶:píng", "冰:bīng", "啤酒:píjiǔ", "。:."),
        correctAnswer = "今天,晚上,我们,点,了,两,瓶,冰,啤酒,。",
        audioToSpeak = "今天晚上我们点了两瓶冰啤酒。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Bir & Alkohol)
    Exercise(
        id = "u34_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u34_s4_p2_m10_1", "啤酒", "píjiǔ", "bir"),
            MatchPairItem("u34_s4_p2_m10_2", "酒", "jiǔ", "minuman beralkohol"),
            MatchPairItem("u34_s4_p2_m3", "绝对", "juéduì", "mutlak / sama sekali"),
            MatchPairItem("u34_s4_p2_m4", "冰啤酒", "bīngpíjiǔ", "bir dingin es")
        )
    )
)
