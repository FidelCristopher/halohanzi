package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab47Stage1Part1Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (音乐 -> musik / melodi)
    Exercise(
        id = "u47_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "音乐",
        targetPinyin = "yīnyuè",
        targetTranslation = "musik",
        correctAnswer = "musik",
        audioToSpeak = "音乐",
        pictureOptions = listOf(
            PictureOption("u47_s1_p1_opt1", "musik", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u47_s1_p1_opt2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u47_s1_p1_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u47_s1_p1_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Mendengarkan musik membuat tenang.)
    Exercise(
        id = "u47_s1_p1_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Mendengarkan musik klasik bisa membuat hati tenang.",
        targetHanzi = "听 古典 音乐 能 让 人 心情 平静 。",
        targetPinyin = "Tīng gǔdiǎn yīnyuè néng ràng rén xīnqíng píngjìng .",
        wordChips = listOf("听:Tīng", "古典:gǔdiǎn", "音乐:yīnyuè", "能:néng", "让:ràng", "人:rén", "心情:xīnqíng", "平静:píngjìng", "。:."),
        correctAnswer = "听,古典,音乐,能,让,人,心情,平静,。",
        audioToSpeak = "闭上双眼静静聆听悠扬的古典音乐能让人心情平静。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Musik & Malam Pentas)
    Exercise(
        id = "u47_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s1_p1_m1", "音乐", "yīnyuè", "musik / melodi"),
            MatchPairItem("u47_s1_p1_m2", "晚会", "wǎnhuì", "pesta gala malam"),
            MatchPairItem("u47_s1_p1_m3", "古典", "gǔdiǎn", "klasik"),
            MatchPairItem("u47_s1_p1_m4", "平静", "píngjìng", "tenang damai")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (musik -> yīnyuè)
    Exercise(
        id = "u47_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "musik",
        sentenceWithBlank = "音乐 (________)",
        targetHanzi = "音乐",
        targetPinyin = "yīnyuè",
        correctAnswer = "yinyue",
        keyboardKeys = listOf("y", "i", "n", "u", "e", "a", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "音乐"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u47_s1_p1_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sekolah besok malam mengadakan pentas seni tahun baru.",
        targetHanzi = "学校 明晚 举办 新年 联欢 晚会 。",
        targetPinyin = "Xuéxiào míngwǎn jǔbàn xīnnián liánhuān wǎnhuì .",
        wordChips = listOf("学校:Xuéxiào", "明晚:míngwǎn", "举办:jǔbàn", "新年:xīnnián", "联欢:liánhuān", "晚会:wǎnhuì", "。:."),
        correctAnswer = "学校,明晚,举办,新年,联欢,晚会,。",
        illustrationRes = 0,
        audioToSpeak = "除夕夜全家围坐在一起收看春节联欢晚会。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u47_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "节日 晚会 的 气氛 非常 欢乐 热烈 。",
        targetPinyin = "Jiérì wǎnhuì de qìfēn fēicháng huānlè rèliè .",
        targetTranslation = "Suasana malam festival sangat meriah gembira.",
        correctAnswer = "Jiérì wǎnhuì de qìfēn fēicháng huānlè rèliè .\n节日 晚会 的 气氛 非常 欢乐 热烈 。",
        options = listOf(
            "Jiérì wǎnhuì de qìfēn fēicháng huānlè rèliè .\n节日 晚会 的 气氛 非常 欢乐 热烈 。",
            "Zhōumò jùhuì de chǎngmiàn fēicháng wēnxīn dòngrén .\n周末 聚会 的 场面 非常 温馨 动人 。",
            "Xīnnián yīnyuèhuì de xuánlǜ fēicháng yōuyáng dòngtīng .\n新年 音乐会 的 旋律 非常 悠扬 动听 。"
        ),
        audioToSpeak = "节日晚会的气氛非常欢乐热烈。"
    ),

    // 7. Soal 7: Pilihan Gambar (晚会 -> pesta gala malam)
    Exercise(
        id = "u47_s1_p1_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "晚会",
        targetPinyin = "wǎnhuì",
        targetTranslation = "pesta gala",
        correctAnswer = "pesta gala",
        audioToSpeak = "晚会",
        pictureOptions = listOf(
            PictureOption("u47_s1_p1_opt7_1", "pesta gala", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u47_s1_p1_opt7_2", "cerita", "", R.drawable.ic_story_book_open, false),
            PictureOption("u47_s1_p1_opt3", "kakek", "", R.drawable.art_fam_grandfather, false),
            PictureOption("u47_s1_p1_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (pesta gala malam -> wǎnhuì)
    Exercise(
        id = "u47_s1_p1_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pesta gala malam",
        sentenceWithBlank = "晚会 (________)",
        targetHanzi = "晚会",
        targetPinyin = "wǎnhuì",
        correctAnswer = "wanhui",
        keyboardKeys = listOf("w", "a", "n", "h", "u", "i", "e", "o", "b", "d", "g", "j"),
        audioToSpeak = "晚会"
    ),

    // 9. Soal 9: Susun Kalimat (Dia menyukai berbagai gaya musik daerah.)
    Exercise(
        id = "u47_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Dia menyukai aneka ragam gaya musik rakyat.",
        targetHanzi = "他 喜爱 各种 风格 的 民间 音乐 。",
        targetPinyin = "Tā xǐ’ài gèzhǒng fēnggé de mínjiān yīnyuè .",
        wordChips = listOf("他:Tā", "喜爱:xǐ’ài", "各种:gèzhǒng", "风格:fēnggé", "的:de", "民间:mínjiān", "音乐:yīnyuè", "。:."),
        correctAnswer = "他,喜爱,各种,风格,的,民间,音乐,。",
        audioToSpeak = "他喜爱各种风格的民间音乐。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Musik & Gala)
    Exercise(
        id = "u47_s1_p1_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s1_p1_m10_1", "音乐", "yīnyuè", "musik"),
            MatchPairItem("u47_s1_p1_m10_2", "晚会", "wǎnhuì", "pesta gala"),
            MatchPairItem("u47_s1_p1_m3", "风格", "fēnggé", "gaya ragam"),
            MatchPairItem("u47_s1_p1_m4", "气氛", "qìfēn", "suasana")
        )
    )
)

val bab47Stage1Part2Exercises = listOf(
    // 1. Soal 1: Pilihan Gambar (节目 -> acara pertunjukan)
    Exercise(
        id = "u47_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "节目",
        targetPinyin = "jiémù",
        targetTranslation = "acara",
        correctAnswer = "acara",
        audioToSpeak = "节目",
        pictureOptions = listOf(
            PictureOption("u47_s1_p2_opt1", "acara", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u47_s1_p2_opt2", "lukisan", "", R.drawable.art_hobby_painting, false),
            PictureOption("u47_s1_p2_opt3", "anak", "", R.drawable.art_child_boy, false),
            PictureOption("u47_s1_p2_opt4", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),

    // 2. Soal 2: Susun Kalimat (Acara atraksi malam ini sangat seru.)
    Exercise(
        id = "u47_s1_p2_q2",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Acara atraksi sirkus malam ini sangat menarik.",
        targetHanzi = "今晚 的 杂技 节目 非常 精彩 有趣 。",
        targetPinyin = "Jīnwǎn de zájì jiémù fēicháng jīngcǎi yǒuqù .",
        wordChips = listOf("今晚:Jīnwǎn", "的:de", "杂技:zájì", "节目:jiémù", "非常:fēicháng", "精彩:jīngcǎi", "有趣:yǒuqù", "。:."),
        correctAnswer = "今晚,的,杂技,节目,非常,精彩,有趣,。",
        audioToSpeak = "今晚这场音乐会编排的戏曲节目精彩纷呈。"
    ),

    // 3. Soal 3: Ketuk Pasangan yang Sesuai (Acara & Penampilan Pentas)
    Exercise(
        id = "u47_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s1_p2_m1", "节目", "jiémù", "acara pentas"),
            MatchPairItem("u47_s1_p2_m2", "表演", "biǎoyǎn", "atraksi pentas"),
            MatchPairItem("u47_s1_p2_m3", "精彩", "jīngcǎi", "sangat seru"),
            MatchPairItem("u47_s1_p2_m4", "舞台", "wǔtái", "panggung seni")
        )
    ),

    // 4. Soal 4: Ketik Pinyin (acara -> jiémù)
    Exercise(
        id = "u47_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "acara pertunjukan",
        sentenceWithBlank = "节目 (________)",
        targetHanzi = "节目",
        targetPinyin = "jiémù",
        correctAnswer = "jiemu",
        keyboardKeys = listOf("j", "i", "e", "m", "u", "a", "o", "b", "d", "g", "h", "l"),
        audioToSpeak = "节目"
    ),

    // 5. Soal 5: Mendengar Kalimat (Rule 10: illustrationRes = 0)
    Exercise(
        id = "u47_s1_p2_q5",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Penari di atas panggung menampilkan atraksi hebat.",
        targetHanzi = "舞蹈 演员 在 舞台 上 精彩 表演 。",
        targetPinyin = "Wǔdǎo yǎnyuán zài wǔtái shang jīngcǎi biǎoyǎn .",
        wordChips = listOf("舞蹈:Wǔdǎo", "演员:yǎnyuán", "在:zài", "舞台:wǔtái", "上:shang", "精彩:jīngcǎi", "表演:biǎoyǎn", "。:."),
        correctAnswer = "舞蹈,演员,在,舞台,上,精彩,表演,。",
        illustrationRes = 0,
        audioToSpeak = "舞蹈演员们在舞台中央为观众奉献了精湛绝伦的表演。"
    ),

    // 6. Soal 6: Pilihan Kalimat
    Exercise(
        id = "u47_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这 个 电视 节目 深受 观众 喜爱 。",
        targetPinyin = "Zhè gè diànshì jiémù shēnshòu guānzhòng xǐ’ài .",
        targetTranslation = "Acara televisi ini sangat disukai penonton.",
        correctAnswer = "Zhè gè diànshì jiémù shēnshòu guānzhòng xǐ’ài .\n这 个 电视 节目 深受 观众 喜爱 。",
        options = listOf(
            "Zhè gè diànshì jiémù shēnshòu guānzhòng xǐ’ài .\n这 个 电视 节目 深受 观众 喜爱 。",
            "Nà bù diànyǐng gùshi shēnshòu dúzhě huānyíng .\n那 部 电影 故事 深受 读者 欢迎 。",
            "Zhè shǒu liúxíng gēqǔ shēnshòu qīngnián zànshǎng .\n这 首 流行 歌曲 深受 青年 赞赏 。"
        ),
        audioToSpeak = "这个电视节目深受观众喜爱。"
    ),

    // 7. Soal 7: Pilihan Gambar (表演 -> atraksi pentas)
    Exercise(
        id = "u47_s1_p2_q7",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "表演",
        targetPinyin = "biǎoyǎn",
        targetTranslation = "atraksi pentas",
        correctAnswer = "atraksi pentas",
        audioToSpeak = "表演",
        pictureOptions = listOf(
            PictureOption("u47_s1_p2_opt7_1", "atraksi pentas", "", R.drawable.art_digi_music_sing, true),
            PictureOption("u47_s1_p2_opt7_2", "piala", "", R.drawable.art_trophy_celebration, false),
            PictureOption("u47_s1_p2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u47_s1_p2_opt4", "anak", "", R.drawable.art_child_girl, false)
        )
    ),

    // 8. Soal 8: Ketik Pinyin (atraksi pentas -> biǎoyǎn)
    Exercise(
        id = "u47_s1_p2_q8",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menampilkan / atraksi pentas",
        sentenceWithBlank = "表演 (________)",
        targetHanzi = "表演",
        targetPinyin = "biǎoyǎn",
        correctAnswer = "biaoyan",
        keyboardKeys = listOf("b", "i", "a", "o", "y", "n", "e", "u", "d", "g", "h", "j"),
        audioToSpeak = "表演"
    ),

    // 9. Soal 9: Susun Kalimat (Semua orang bertepuk tangan untuk mereka.)
    Exercise(
        id = "u47_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semua orang bertepuk tangan untuk atraksi mereka.",
        targetHanzi = "大家 为 他们 的 精彩 表演 鼓掌 。",
        targetPinyin = "Dàjiā wèi tāmen de jīngcǎi biǎoyǎn gǔzhǎng .",
        wordChips = listOf("大家:Dàjiā", "为:wèi", "他们:tāmen", "的:de", "精彩:jīngcǎi", "表演:biǎoyǎn", "鼓掌:gǔzhǎng", "。:."),
        correctAnswer = "大家,为,他们,的,精彩,表演,鼓掌,。",
        audioToSpeak = "大家为他们的精彩表演鼓掌。"
    ),

    // 10. Soal 10: Ketuk Pasangan yang Sesuai (Rangkuman Acara & Pentas)
    Exercise(
        id = "u47_s1_p2_m10",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u47_s1_p2_m10_1", "节目", "jiémù", "acara pertunjukan"),
            MatchPairItem("u47_s1_p2_m10_2", "表演", "biǎoyǎn", "atraksi pentas"),
            MatchPairItem("u47_s1_p2_m3", "演员", "yǎnyuán", "aktor penari"),
            MatchPairItem("u47_s1_p2_m4", "鼓掌", "gǔzhǎng", "bertepuk tangan")
        )
    )
)
