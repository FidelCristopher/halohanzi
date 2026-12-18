package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab47Stage3Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (喜爱 -> menggemari / menyukai)
    Exercise(
        id = "u47_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "喜爱",
        targetPinyin = "xǐ’ài",
        targetTranslation = "menggemari",
        correctAnswer = "menggemari",
        audioToSpeak = "喜爱",
        pictureOptions = listOf(
            PictureOption("u47_s3_p1_opt1", "menggemari", "", R.drawable.art_hobby_painting, true),
            PictureOption("u47_s3_p1_opt2", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u47_s3_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u47_s3_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Mahasiswa asing tertarik opera Beijing.)
    Exercise(
        id = "u47_s3_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mahasiswa asing tertarik mendalam pada seni opera Beijing.",
        targetHanzi = "留学生 对 中国 京剧 艺术 深 感兴趣 。",
        targetPinyin = "Liúxuéshēng duì Zhōngguó jīngjù yìshù shēn gǎnxìngqù .",
        wordChips = listOf("留学生:Liúxuéshēng", "对:duì", "中国:Zhōngguó", "京剧:jīngjù", "艺术:yìshù", "深:shēn", "感兴趣:gǎnxìngqù", "。:."),
        correctAnswer = "留学生,对,中国,京剧,艺术,深,感兴趣,。",
        audioToSpeak = "很多外国年轻留学生对中国京剧传统脸谱深感兴趣。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Tertarik & Gemar)
    Exercise(
        id = "u47_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s3_p1_m1", "感兴趣", "gǎnxìngqù", "tertarik / berminat"),
            MatchPairItem("u47_s3_p1_m2", "喜爱", "xǐ’ài", "menggemari"),
            MatchPairItem("u47_s3_p1_m3", "京剧", "jīngjù", "opera Beijing"),
            MatchPairItem("u47_s3_p1_m4", "艺术", "yìshù", "seni estetika")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (tertarik -> gǎnxìngqù)
    Exercise(
        id = "u47_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tertarik pada",
        sentenceWithBlank = "感兴趣 (________)",
        targetHanzi = "感兴趣",
        targetPinyin = "gǎnxìngqù",
        correctAnswer = "ganxingqu",
        keyboardKeys = listOf("g", "a", "n", "x", "i", "q", "u", "e", "o", "b", "d", "h"),
        audioToSpeak = "感兴趣"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u47_s3_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Melodi yang indah sangat digemari kaum muda.",
        targetHanzi = "优美 的 旋律 深受 年轻人 喜爱 。",
        targetPinyin = "Yōuměi de xuánlǜ shēnshòu niánqīngrén xǐ’ài .",
        wordChips = listOf("优美:Yōuměi", "的:de", "旋律:xuánlǜ", "深受:shēnshòu", "年轻人:niánqīngrén", "喜爱:xǐ’ài", "。:."),
        correctAnswer = "优美,的,旋律,深受,年轻人,喜爱,。",
        illustrationRes = 0,
        audioToSpeak = "这本插图精美的科普百科画册深受中小学生喜爱。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u47_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 对 练习 中国 书法 感兴趣 吗 ？",
        targetPinyin = "Nǐ duì liànxí Zhōngguó shūfǎ gǎnxìngqù ma ?",
        targetTranslation = "Apakah kamu tertarik berlatih kaligrafi Tiongkok?",
        correctAnswer = "Nǐ duì liànxí Zhōngguó shūfǎ gǎnxìngqù ma ?\n你 对 练习 中国 书法 感兴趣 吗 ？",
        options = listOf(
            "Nǐ duì liànxí Zhōngguó shūfǎ gǎnxìngqù ma ?\n你 对 练习 中国 书法 感兴趣 吗 ？",
            "Tā duì yánjiū gǔdài lìshǐ gǎnxìngqù ma ?\n他 对 研究 古代 历史 感兴趣 吗 ？",
            "Nǐ duì xīnshǎng xiàndài diāosù xǐhuan ma ?\n你 对 欣赏 现代 雕塑 喜欢 吗 ？"
        ),
        audioToSpeak = "你对练习中国书法感兴趣吗？"
    ),

    // 7. Soal 7: Pilihan Gambar (感兴趣 -> tertarik)
    Exercise(
        id = "u47_s3_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "感兴趣",
        targetPinyin = "gǎnxìngqù",
        targetTranslation = "tertarik",
        correctAnswer = "tertarik",
        audioToSpeak = "感兴趣",
        pictureOptions = listOf(
            PictureOption("u47_s3_p1_opt7_1", "tertarik", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u47_s3_p1_opt7_2", "buku", "", R.drawable.ic_story_book_open, false),
            PictureOption("u47_s3_p1_opt3", "murid", "", R.drawable.art_person_murid, false),
            PictureOption("u47_s3_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (menggemari -> xǐ’ài)
    Exercise(
        id = "u47_s3_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menggemari / menyukai",
        sentenceWithBlank = "喜爱 (________)",
        targetHanzi = "喜爱",
        targetPinyin = "xǐ’ài",
        correctAnswer = "xiai",
        keyboardKeys = listOf("x", "i", "a", "e", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "喜爱"
    ),

    // 9. Soal 9: Susun Kalimat (Kucing lucu sangat disukai seluruh keluarga.)
    Exercise(
        id = "u47_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Anak kucing yang lucu disukai oleh seluruh keluarga.",
        targetHanzi = "可爱 的 小猫 深受 全家 喜爱 。",
        targetPinyin = "Kě’ài de xiǎomāo shēnshòu quánjiā xǐ’ài .",
        wordChips = listOf("可爱:Kě’ài", "的:de", "小猫:xiǎomāo", "深受:shēnshòu", "全家:quánjiā", "喜爱:xǐ’ài", "。:."),
        correctAnswer = "可爱,的,小猫,深受,全家,喜爱,。",
        audioToSpeak = "可爱的小猫深受全家喜爱。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Minat & Gemar)
    Exercise(
        id = "u47_s3_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s3_p1_m10_1", "感兴趣", "gǎnxìngqù", "tertarik pada"),
            MatchPairItem("u47_s3_p1_m10_2", "喜爱", "xǐ’ài", "menggemari"),
            MatchPairItem("u47_s3_p1_m3", "旋律", "xuánlǜ", "alunan melodi"),
            MatchPairItem("u47_s3_p1_m4", "书法", "shūfǎ", "seni kaligrafi")
        )
    )
)

val bab47Stage3Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (聊天儿 -> ngobrol santai)
    Exercise(
        id = "u47_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聊天儿",
        targetPinyin = "liáotiānr",
        targetTranslation = "ngobrol",
        correctAnswer = "ngobrol",
        audioToSpeak = "聊天儿",
        pictureOptions = listOf(
            PictureOption("u47_s3_p2_opt1", "ngobrol", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u47_s3_p2_opt2", "musik", "", R.drawable.art_digi_music_sing, false),
            PictureOption("u47_s3_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u47_s3_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Kawan lama ngobrol masa lalu.)
    Exercise(
        id = "u47_s3_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Kawan-kawan lama berkumpul mengobrolkan masa lalu.",
        targetHanzi = "老 朋友 聚 在 一起 聊 往事 。",
        targetPinyin = "Lǎo péngyou jù zài yìqǐ liáo wǎngshì .",
        wordChips = listOf("老:Lǎo", "朋友:péngyou", "聚:jù", "在:zài", "一起:yìqǐ", "聊:liáo", "往事:wǎngshì", "。:."),
        correctAnswer = "老,朋友,聚,在,一起,聊,往事,。",
        audioToSpeak = "老朋友聚在一起总有聊不完的温暖童年往事。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Mengobrol & Santai)
    Exercise(
        id = "u47_s3_p2_m3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s3_p2_m1", "聊", "liáo", "mengobrol / bincang"),
            MatchPairItem("u47_s3_p2_m2", "聊天儿", "liáotiānr", "ngobrol santai"),
            MatchPairItem("u47_s3_p2_m3_1", "庭院", "tíngyuàn", "halaman pekarangan"),
            MatchPairItem("u47_s3_p2_m4", "往事", "wǎngshì", "masa lalu kenangan")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (mengobrol -> liáo)
    Exercise(
        id = "u47_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengobrol",
        sentenceWithBlank = "聊 (________)",
        targetHanzi = "聊",
        targetPinyin = "liáo",
        correctAnswer = "liao",
        keyboardKeys = listOf("l", "i", "a", "o", "e", "u", "b", "d", "g", "h", "j", "m"),
        audioToSpeak = "聊"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u47_s3_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Seusai santap malam para tetangga ngobrol di pekarangan.",
        targetHanzi = "晚饭 后 邻居 在 院子 里 聊天儿 。",
        targetPinyin = "Wǎnfàn hòu línjū zài yuànzi lǐ liáotiānr .",
        wordChips = listOf("晚饭:Wǎnfàn", "后:hòu", "邻居:línjū", "在:zài", "院子:yuànzi", "里:lǐ", "聊天儿:liáotiānr", "。:."),
        correctAnswer = "晚饭,后,邻居,在,院子,里,聊天儿,。",
        illustrationRes = 0,
        audioToSpeak = "吃完晚饭后邻里街坊搬着小凳子在庭院里聊天儿。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u47_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "闲暇 时 我们 喜欢 坐着 聊天儿 。",
        targetPinyin = "Xiánxiá shí wǒmen xǐhuan zuòzhe liáotiānr .",
        targetTranslation = "Waktu luang kami suka duduk santai ngobrol.",
        correctAnswer = "Xiánxiá shí wǒmen xǐhuan zuòzhe liáotiānr .\n闲暇 时 我们 喜欢 坐着 聊天儿 。",
        options = listOf(
            "Xiánxiá shí wǒmen xǐhuan zuòzhe liáotiānr .\n闲暇 时 我们 喜欢 坐着 聊天儿 。",
            "Zhōumò shí tāmen chángcháng mànbù sànsànbù .\n周末 时 他们 常常 漫步 散散步 。",
            "Kèyú shí dàjiā jùqí tánqín chàngchànggē .\n课余 时 大家 聚齐 弹琴 唱唱歌 。"
        ),
        audioToSpeak = "闲暇时我们喜欢坐着聊天儿。"
    ),

    // 7. Soal 7: Pilihan Gambar (聊 -> berbincang)
    Exercise(
        id = "u47_s3_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "聊",
        targetPinyin = "liáo",
        targetTranslation = "bincang",
        correctAnswer = "bincang",
        audioToSpeak = "聊",
        pictureOptions = listOf(
            PictureOption("u47_s3_p2_opt7_1", "bincang", "", R.drawable.art_rel_couple, true),
            PictureOption("u47_s3_p2_opt7_2", "buku", "", R.drawable.ic_story_book_open, false),
            PictureOption("u47_s3_p2_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u47_s3_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (ngobrol santai -> liáotiānr)
    Exercise(
        id = "u47_s3_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ngobrol santai",
        sentenceWithBlank = "聊天儿 (________)",
        targetHanzi = "聊天儿",
        targetPinyin = "liáotiānr",
        correctAnswer = "liaotianr",
        keyboardKeys = listOf("l", "i", "a", "o", "t", "n", "r", "e", "u", "b", "d", "g"),
        audioToSpeak = "聊天儿"
    ),

    // 9. Soal 9: Susun Kalimat (Sore minum teh sambil mengobrol cita-cita.)
    Exercise(
        id = "u47_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Sore hari kami minum teh sambil mengobrol impian.",
        targetHanzi = "下午 我们 一边 喝茶 一边 聊 理想 。",
        targetPinyin = "Xiàwǔ wǒmen yìbiān hēchá yìbiān liáo lǐxiǎng .",
        wordChips = listOf("下午:Xiàwǔ", "我们:wǒmen", "一边:yìbiān", "喝茶:hēchá", "一边:yìbiān", "聊:liáo", "理想:lǐxiǎng", "。:."),
        correctAnswer = "下午,我们,一边,喝茶,一边,聊,理想,。",
        audioToSpeak = "下午我们一边喝茶一边聊理想。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Obrolan Santai)
    Exercise(
        id = "u47_s3_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s3_p2_m10_1", "聊", "liáo", "mengobrol"),
            MatchPairItem("u47_s3_p2_m10_2", "聊天儿", "liáotiānr", "ngobrol santai"),
            MatchPairItem("u47_s3_p2_m3", "邻居", "línjū", "tetangga"),
            MatchPairItem("u47_s3_p2_m4", "理想", "lǐxiǎng", "cita-cita")
        )
    )
)
