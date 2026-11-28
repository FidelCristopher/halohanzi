package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab32Stage5Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (干净 -> bersih)
    Exercise(
        id = "u32_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "干净",
        targetPinyin = "gānjìng",
        targetTranslation = "bersih",
        correctAnswer = "bersih",
        audioToSpeak = "干净",
        pictureOptions = listOf(
            PictureOption("u32_s5_p1_opt1", "bersih", "", R.drawable.art_fam_home, true),
            PictureOption("u32_s5_p1_opt2", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u32_s5_p1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u32_s5_p1_opt4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Murid membersihkan kelas hingga bersih rapi.)
    Exercise(
        id = "u32_s5_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Murid-murid membersihkan ruang kelas hingga bersih rapi.",
        targetHanzi = "同学 们 把 教室 打扫 得 干干净净 。",
        targetPinyin = "Tóngxué men bǎ jiàoshì dǎsǎo de gāngānjìngjìng .",
        wordChips = listOf("同学:tóngxué", "们:men", "把:bǎ", "教室:jiàoshì", "打扫:dǎsǎo", "得:de", "干干净净:gāngānjìngjìng", "。:.", "脏:zāng"),
        correctAnswer = "同学,们,把,教室,打扫,得,干干净净,。",
        audioToSpeak = "同学们把教室打扫得干干净净。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Bersih & Kotor)
    Exercise(
        id = "u32_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s5_p1_m1", "干净", "gānjìng", "bersih"),
            MatchPairItem("u32_s5_p1_m2", "脏", "zāng", "kotor"),
            MatchPairItem("u32_s5_p1_m3", "打扫", "dǎsǎo", "membersihkan"),
            MatchPairItem("u32_s5_p1_m4", "教室", "jiàoshì", "ruang kelas")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (bersih -> gānjìng)
    Exercise(
        id = "u32_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bersih",
        sentenceWithBlank = "干净 (________)",
        targetHanzi = "干净",
        targetPinyin = "gānjìng",
        correctAnswer = "ganjing",
        keyboardKeys = listOf("g", "a", "n", "j", "i", "e", "o", "u", "b", "d", "h", "l"),
        audioToSpeak = "干净"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u32_s5_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Kemeja putih ini sudah kotor, harus lekas dicuci.",
        targetHanzi = "这 件 白 衬衫 脏 了 ， 要 赶紧 洗 。",
        targetPinyin = "Zhè jiàn bái chènshān zāng le , yào gǎnjǐn xǐ .",
        wordChips = listOf("这:zhè", "件:jiàn", "白:bái", "衬衫:chènshān", "脏:zāng", "了:le", "，:,", "要:yào", "赶紧:gǎnjǐn", "洗:xǐ", "。:."),
        correctAnswer = "这,件,白,衬衫,脏,了,，,要,赶紧,洗,。",
        illustrationRes = 0,
        audioToSpeak = "这件白衬衫脏了，要赶紧洗。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u32_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 的 房间 收拾 得 非常 干净 。",
        targetPinyin = "Tā de fángjiān shōushi de fēicháng gānjìng .",
        targetTranslation = "Kamarnya dibereskan dengan sangat bersih.",
        correctAnswer = "Tā de fángjiān shōushi de fēicháng gānjìng .\n他 的 房间 收拾 得 非常 干净 。",
        options = listOf(
            "Tā de fángjiān shōushi de fēicháng gānjìng .\n他 的 房间 收拾 得 非常 干净 。",
            "Tā de zhuōzi zhěnglǐ de fēicháng zhěngqí .\n他 的 桌子 整理 得 非常 整齐 。",
            "Tā de yīfu xǐ de fēicháng gānjìng .\n他 的 衣服 洗 得 非常 干净 。"
        ),
        audioToSpeak = "他的房间收拾得非常干净。"
    ),

    // 7. Soal 7: Pilihan Gambar (脏 -> kotor)
    Exercise(
        id = "u32_s5_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "脏",
        targetPinyin = "zāng",
        targetTranslation = "kotor",
        correctAnswer = "kotor",
        audioToSpeak = "脏",
        pictureOptions = listOf(
            PictureOption("u32_s5_p1_opt7_1", "kotor", "", R.drawable.art_child_boy, true),
            PictureOption("u32_s5_p1_opt7_2", "bersih", "", R.drawable.art_fam_home, false),
            PictureOption("u32_s5_p1_opt7_3", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u32_s5_p1_opt7_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (kotor -> zāng)
    Exercise(
        id = "u32_s5_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kotor",
        sentenceWithBlank = "脏 (________)",
        targetHanzi = "脏",
        targetPinyin = "zāng",
        correctAnswer = "zang",
        keyboardKeys = listOf("z", "a", "n", "g", "e", "i", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "脏"
    ),

    // 9. Soal 9: Susun Kalimat (Tanganmu kotor, sebelum makan cuci tangan.)
    Exercise(
        id = "u32_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Tanganmu kotor, sebelum makan harus cuci tangan.",
        targetHanzi = "你 的 手 脏 了 ， 吃饭 前 要 洗手 。",
        targetPinyin = "Nǐ de shǒu zāng le , chīfàn qián yào xǐshǒu .",
        wordChips = listOf("你:nǐ", "的:de", "手:shǒu", "脏:zāng", "了:le", "，:,", "吃饭:chīfàn", "前:qián", "要:yào", "洗手:xǐshǒu", "。:."),
        correctAnswer = "你,的,手,脏,了,，,吃饭,前,要,洗手,。",
        audioToSpeak = "你的手脏了，吃饭前要洗手。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Bersih & Kotor)
    Exercise(
        id = "u32_s5_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s5_p1_m10_1", "干净", "gānjìng", "bersih"),
            MatchPairItem("u32_s5_p1_m10_2", "脏", "zāng", "kotor"),
            MatchPairItem("u32_s5_p1_m10_3", "衬衫", "chènshān", "kemeja"),
            MatchPairItem("u32_s5_p1_m10_4", "洗手", "xǐshǒu", "cuci tangan")
        )
    )
)

val bab32Stage5Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (长 -> tumbuh / beranjak)
    Exercise(
        id = "u32_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "长",
        targetPinyin = "zhǎng",
        targetTranslation = "tumbuh / beranjak",
        correctAnswer = "tumbuh / beranjak",
        audioToSpeak = "长",
        pictureOptions = listOf(
            PictureOption("u32_s5_p2_opt1", "tumbuh / beranjak", "", R.drawable.art_child_boy, true),
            PictureOption("u32_s5_p2_opt2", "anak perempuan", "", R.drawable.art_child_girl, false),
            PictureOption("u32_s5_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u32_s5_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Beberapa tahun tak bertemu, anak ini tumbuh tinggi.)
    Exercise(
        id = "u32_s5_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Beberapa tahun tak bertemu, anak ini tumbuh sangat tinggi.",
        targetHanzi = "几 年 不 见 ， 这个 男孩 长 得 很 高 。",
        targetPinyin = "Jǐ nián bú jiàn , zhège nánhái zhǎng de hěn gāo .",
        wordChips = listOf("几:jǐ", "年:nián", "不:bú", "见:jiàn", "，:,", "这个:zhège", "男孩:nánhái", "长:zhǎng", "得:de", "很:hěn", "高:gāo", "。:."),
        correctAnswer = "几,年,不,见,，,这个,男孩,长,得,很,高,。",
        audioToSpeak = "几年不见，这个男孩长得很高。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tumbuh & Mirip)
    Exercise(
        id = "u32_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s5_p2_m1", "长", "zhǎng", "tumbuh / beranjak"),
            MatchPairItem("u32_s5_p2_m2", "像", "xiàng", "mirip / seperti"),
            MatchPairItem("u32_s5_p2_m3", "眼睛", "yǎnjing", "mata"),
            MatchPairItem("u32_s5_p2_m4", "笑容", "xiàoróng", "senyuman")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (tumbuh -> zhǎng)
    Exercise(
        id = "u32_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tumbuh / beranjak",
        sentenceWithBlank = "长 (________)",
        targetHanzi = "长",
        targetPinyin = "zhǎng",
        correctAnswer = "zhang",
        keyboardKeys = listOf("z", "h", "a", "n", "g", "e", "i", "o", "u", "b", "d", "j"),
        audioToSpeak = "长"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u32_s5_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mata anak perempuan kecil itu tumbuh sangat mirip ibunya.",
        targetHanzi = "小 女儿 的 眼睛 长 得 很 像 母亲 。",
        targetPinyin = "Xiǎo nǚ'ér de yǎnjing zhǎng de hěn xiàng mǔqīn .",
        wordChips = listOf("小:xiǎo", "女儿:nǚ'ér", "的:de", "眼睛:yǎnjing", "长:zhǎng", "得:de", "很:hěn", "像:xiàng", "母亲:mǔqīn", "。:."),
        correctAnswer = "小,女儿,的,眼睛,长,得,很,像,母亲,。",
        illustrationRes = 0,
        audioToSpeak = "小女儿的眼睛长得很像母亲。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u32_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "弟弟 长 得 越来越 像 爸爸 了 。",
        targetPinyin = "Dìdi zhǎng de yuèláiyuè xiàng bàba le .",
        targetTranslation = "Adik laki-laki tumbuh semakin mirip ayahnya.",
        correctAnswer = "Dìdi zhǎng de yuèláiyuè xiàng bàba le .\n弟弟 长 得 越来越 像 爸爸 了 。",
        options = listOf(
            "Dìdi zhǎng de yuèláiyuè xiàng bàba le .\n弟弟 长 得 越来越 像 爸爸 了 。",
            "Mèimei zhǎng de yuèláiyuè xiàng māma le .\n妹妹 长 得 越来越 像 妈妈 了 。",
            "Gēge zhǎng de yuèláiyuè xiàng yéye le .\n哥哥 长 得 越来越 像 爷爷 了 。"
        ),
        audioToSpeak = "弟弟长得越来越像爸爸了。"
    ),

    // 7. Soal 7: Pilihan Gambar (像 -> mirip / seperti)
    Exercise(
        id = "u32_s5_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "像",
        targetPinyin = "xiàng",
        targetTranslation = "mirip / seperti",
        correctAnswer = "mirip / seperti",
        audioToSpeak = "像",
        pictureOptions = listOf(
            PictureOption("u32_s5_p2_opt7_1", "mirip / seperti", "", R.drawable.art_rel_couple, true),
            PictureOption("u32_s5_p2_opt7_2", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u32_s5_p2_opt7_3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u32_s5_p2_opt7_4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (mirip -> xiàng)
    Exercise(
        id = "u32_s5_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mirip / seperti",
        sentenceWithBlank = "像 (________)",
        targetHanzi = "像",
        targetPinyin = "xiàng",
        correctAnswer = "xiang",
        keyboardKeys = listOf("x", "i", "a", "n", "g", "e", "o", "u", "b", "d", "h", "j"),
        audioToSpeak = "像"
    ),

    // 9. Soal 9: Susun Kalimat (Anak kecil ini tampak sangat menyenangkan.)
    Exercise(
        id = "u32_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Bocah ini tumbuh tampak sangat menggemaskan.",
        targetHanzi = "这个 小 孩子 长 得 真 讨人 喜欢 。",
        targetPinyin = "Zhège xiǎo háizi zhǎng de zhēn tǎorén xǐhuan .",
        wordChips = listOf("这个:zhège", "小:xiǎo", "孩子:háizi", "长:zhǎng", "得:de", "真:zhēn", "讨人:tǎorén", "喜欢:xǐhuan", "。:."),
        correctAnswer = "这个,小,孩子,长,得,真,讨人,喜欢,。",
        audioToSpeak = "这个小孩子长得真讨人喜欢。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Fisik Bab 32)
    Exercise(
        id = "u32_s5_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u32_s5_p2_m10_1", "矮", "ǎi", "pendek"),
            MatchPairItem("u32_s5_p2_m10_2", "干净", "gānjìng", "bersih"),
            MatchPairItem("u32_s5_p2_m10_3", "长", "zhǎng", "tumbuh"),
            MatchPairItem("u32_s5_p2_m10_4", "像", "xiàng", "mirip / seperti")
        )
    )
)
