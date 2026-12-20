package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab33Stage4Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (雨衣 -> jas hujan)
    Exercise(
        id = "u33_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "雨衣",
        targetPinyin = "yǔyī",
        targetTranslation = "jas hujan",
        correctAnswer = "jas hujan",
        audioToSpeak = "雨衣",
        pictureOptions = listOf(
            PictureOption("u33_s4_p1_opt1", "jas hujan", "", R.drawable.art_cloth_umbrella, true),
            PictureOption("u33_s4_p1_opt2", "baju", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u33_s4_p1_opt3", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u33_s4_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Hujan lebat bersepeda harus pakai jas hujan.)
    Exercise(
        id = "u33_s4_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Di luar hujan lebat, bersepeda harus memakai jas hujan.",
        targetHanzi = "外面 下 大雨 ， 骑车 必须 穿 雨衣 。",
        targetPinyin = "Wàimiàn xià dàyǔ , qíchē bìxū chuān yǔyī .",
        wordChips = listOf("外面:wàimiàn", "下:xià", "大雨:dàyǔ", "，:,", "骑车:qíchē", "必须:bìxū", "穿:chuān", "雨衣:yǔyī", "。:."),
        correctAnswer = "外面,下,大雨,，,骑车,必须,穿,雨衣,。",
        audioToSpeak = "外面下大雨，骑车必须穿雨衣。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Jas Hujan & Payung)
    Exercise(
        id = "u33_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s4_p1_m1", "雨衣", "yǔyī", "jas hujan"),
            MatchPairItem("u33_s4_p1_m2", "伞", "sǎn", "payung"),
            MatchPairItem("u33_s4_p1_m3", "下大雨", "xià dàyǔ", "hujan lebat"),
            MatchPairItem("u33_s4_p1_m4", "必须", "bìxū", "harus / wajib")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (jas hujan -> yǔyī)
    Exercise(
        id = "u33_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "jas hujan",
        sentenceWithBlank = "雨衣 (________)",
        targetHanzi = "雨衣",
        targetPinyin = "yǔyī",
        correctAnswer = "yuyi",
        keyboardKeys = listOf("y", "u", "i", "a", "e", "o", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "雨衣"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u33_s4_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Langit mendung, keluar rumah ingat bawa payung.",
        targetHanzi = "天 阴 了 ， 出门 记得 带 一 把 伞 。",
        targetPinyin = "Tiān yīn le , chūmén jìde dài yì bǎ sǎn .",
        wordChips = listOf("天:tiān", "阴:yīn", "了:le", "，:,", "出门:chūmén", "记得:jìde", "带:dài", "一:yì", "把:bǎ", "伞:sǎn", "。:."),
        correctAnswer = "天,阴,了,，,出门,记得,带,一,把,伞,。",
        illustrationRes = 0,
        audioToSpeak = "天阴了，出门记得带一把伞。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u33_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 把 雨伞 放 在 了 门 旁边 。",
        targetPinyin = "Wǒ bǎ yǔsǎn fàng zài le mén pángbiān .",
        targetTranslation = "Saya menaruh payung di sebelah pintu.",
        correctAnswer = "Wǒ bǎ yǔsǎn fàng zài le mén pángbiān .\n我 把 雨伞 放 在 了 门 旁边 。",
        options = listOf(
            "Wǒ bǎ yǔsǎn fàng zài le mén pángbiān .\n我 把 雨伞 放 在 了 门 旁边 。",
            "Wǒ bǎ yǔyī fàng zài le chē lǐmiàn .\n我 把 雨衣 放 在 了 车 里面 。",
            "Tā bǎ shūbāo fàng zài le zhuō pángbiān .\n他 把 书包 放 在 了 桌 旁边 。"
        ),
        audioToSpeak = "我把雨伞放在了门旁边。"
    ),

    // 7. Soal 7: Pilihan Gambar (伞 -> payung)
    Exercise(
        id = "u33_s4_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "伞",
        targetPinyin = "sǎn",
        targetTranslation = "payung",
        correctAnswer = "payung",
        audioToSpeak = "伞",
        pictureOptions = listOf(
            PictureOption("u33_s4_p1_opt7_1", "payung", "", R.drawable.art_cloth_umbrella, true),
            PictureOption("u33_s4_p1_opt7_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u33_s4_p1_opt7_3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u33_s4_p1_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (payung -> sǎn)
    Exercise(
        id = "u33_s4_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "payung",
        sentenceWithBlank = "伞 (________)",
        targetHanzi = "伞",
        targetPinyin = "sǎn",
        correctAnswer = "san",
        keyboardKeys = listOf("s", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "伞"
    ),

    // 9. Soal 9: Susun Kalimat (Jas hujan anak itu berwarna kuning terang.)
    Exercise(
        id = "u33_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Jas hujan anak itu berwarna kuning terang.",
        targetHanzi = "那个 小孩 的 雨衣 是 明 黄色 的 。",
        targetPinyin = "Nàge xiǎohái de yǔyī shì míng huángsè de .",
        wordChips = listOf("那个:nàge", "小孩:xiǎohái", "的:de", "雨衣:yǔyī", "是:shì", "明:míng", "黄色:huángsè", "的:de", "。:."),
        correctAnswer = "那个,小孩,的,雨衣,是,明,黄色,的,。",
        audioToSpeak = "那个小孩的雨衣是明黄色的。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Jas Hujan & Payung)
    Exercise(
        id = "u33_s4_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s4_p1_m10_1", "雨衣", "yǔyī", "jas hujan"),
            MatchPairItem("u33_s4_p1_m10_2", "伞", "sǎn", "payung"),
            MatchPairItem("u33_s4_p1_m10_3", "记得", "jìde", "ingat"),
            MatchPairItem("u33_s4_p1_m10_4", "旁边", "pángbiān", "sebelah / samping")
        )
    )
)

val bab33Stage4Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (黄色 -> warna kuning)
    Exercise(
        id = "u33_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "黄色",
        targetPinyin = "huángsè",
        targetTranslation = "warna kuning",
        correctAnswer = "warna kuning",
        audioToSpeak = "黄色",
        pictureOptions = listOf(
            PictureOption("u33_s4_p2_opt1", "warna kuning", "", R.drawable.ic_color_green, true),
            PictureOption("u33_s4_p2_opt2", "merah", "", R.drawable.ic_color_red, false),
            PictureOption("u33_s4_p2_opt3", "putih", "", R.drawable.ic_color_white, false),
            PictureOption("u33_s4_p2_opt4", "hitam", "", R.drawable.ic_color_black, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Musim gugur daun di pohon berubah jadi kuning.)
    Exercise(
        id = "u33_s4_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Daun di pohon saat musim gugur berubah menjadi warna kuning.",
        targetHanzi = "秋天 树上 的 叶子 都 变 成 了 黄色 。",
        targetPinyin = "Qiūtiān shùshang de yèzi dōu biàn chéng le huángsè .",
        wordChips = listOf("秋天:qiūtiān", "树上:shùshang", "的:de", "叶子:yèzi", "都:dōu", "变:biàn", "成:chéng", "了:le", "黄色:huángsè", "。:."),
        correctAnswer = "秋天,树上,的,叶子,都,变,成,了,黄色,。",
        audioToSpeak = "秋天树上的叶子都变成了黄色。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Kuning & Biru)
    Exercise(
        id = "u33_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s4_p2_m1", "黄色", "huángsè", "warna kuning"),
            MatchPairItem("u33_s4_p2_m2", "蓝", "lán", "warna biru"),
            MatchPairItem("u33_s4_p2_m3", "秋天", "qiūtiān", "musim gugur"),
            MatchPairItem("u33_s4_p2_m4", "晴天", "qíngtiān", "hari cerah")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (kuning -> huángsè)
    Exercise(
        id = "u33_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna kuning",
        sentenceWithBlank = "黄色 (________)",
        targetHanzi = "黄色",
        targetPinyin = "huángsè",
        correctAnswer = "huangse",
        keyboardKeys = listOf("h", "u", "a", "n", "g", "s", "e", "i", "o", "b", "d", "j"),
        audioToSpeak = "黄色"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u33_s4_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Langit hari cerah tampak sangat biru.",
        targetHanzi = "晴天 的 天空 显得 格外 的 蓝 。",
        targetPinyin = "Qíngtiān de tiānkōng xiǎnde géwài de lán .",
        wordChips = listOf("晴天:qíngtiān", "的:de", "天空:tiānkōng", "显得:xiǎnde", "格外:géwài", "的:de", "蓝:lán", "。:."),
        correctAnswer = "晴天,的,天空,显得,格外,的,蓝,。",
        illustrationRes = 0,
        audioToSpeak = "晴天的天空显得格外湛蓝。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u33_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 穿 着 一 条 蓝 裙子 。",
        targetPinyin = "Tā chuān zhe yì tiáo lán qúnzi .",
        targetTranslation = "Dia memakai sebuah rok biru.",
        correctAnswer = "Tā chuān zhe yì tiáo lán qúnzi .\n她 穿 着 一 条 蓝 裙子 。",
        options = listOf(
            "Tā chuān zhe yì tiáo lán qúnzi .\n她 穿 着 一 条 蓝 裙子 。",
            "Tā chuān zhe yí jiàn hóng shàngyī .\n他 穿 着 一 件 红 上衣 。",
            "Wǒ dài zhe yì dǐng bái màozi .\n我 戴 着 一 顶 白 帽子 。"
        ),
        audioToSpeak = "她穿着一条蓝裙子。"
    ),

    // 7. Soal 7: Pilihan Gambar (蓝 -> warna biru)
    Exercise(
        id = "u33_s4_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "蓝",
        targetPinyin = "lán",
        targetTranslation = "warna biru",
        correctAnswer = "warna biru",
        audioToSpeak = "蓝",
        pictureOptions = listOf(
            PictureOption("u33_s4_p2_opt7_1", "warna biru", "", R.drawable.ic_color_white, true),
            PictureOption("u33_s4_p2_opt7_2", "merah", "", R.drawable.ic_color_red, false),
            PictureOption("u33_s4_p2_opt7_3", "hijau", "", R.drawable.ic_color_green, false),
            PictureOption("u33_s4_p2_opt7_4", "hitam", "", R.drawable.ic_color_black, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (biru -> lán)
    Exercise(
        id = "u33_s4_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warna biru",
        sentenceWithBlank = "蓝 (________)",
        targetHanzi = "蓝",
        targetPinyin = "lán",
        correctAnswer = "lan",
        keyboardKeys = listOf("l", "a", "n", "e", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "蓝"
    ),

    // 9. Soal 9: Susun Kalimat (Mobil biru itu milik paman saya.)
    Exercise(
        id = "u33_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mobil biru itu adalah milik paman saya.",
        targetHanzi = "那 辆 蓝 汽车 是 我 叔叔 的 。",
        targetPinyin = "Nà liàng lán qìchē shì wǒ shūshu de .",
        wordChips = listOf("那:nà", "辆:liàng", "蓝:lán", "汽车:qìchē", "是:shì", "我:wǒ", "叔叔:shūshu", "的:de", "。:."),
        correctAnswer = "那,辆,蓝,汽车,是,我,叔叔,的,。",
        audioToSpeak = "那辆蓝汽车是我叔叔的。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Kuning & Biru)
    Exercise(
        id = "u33_s4_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u33_s4_p2_m10_1", "黄色", "huángsè", "warna kuning"),
            MatchPairItem("u33_s4_p2_m10_2", "蓝", "lán", "warna biru"),
            MatchPairItem("u33_s4_p2_m3", "天空", "tiānkōng", "langit"),
            MatchPairItem("u33_s4_p2_m4", "汽车", "qìchē", "mobil")
        )
    )
)
