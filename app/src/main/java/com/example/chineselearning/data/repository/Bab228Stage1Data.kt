package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab228Stage1Part1Exercises = listOf(
    Exercise(
        id = "u228_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "现代化工厂里机械手臂正在精准装配",
        targetPinyin = "Xiàndàihuà gōngchǎng lǐ jīxiè shǒubì zhèngzài jīngzhǔn zhuāngpèi",
        targetTranslation = "Di pabrik modern lengan mekanis sedang merakit dengan presisi.",
        dialogueSpeakerText = "实验室里的精密仪器需要专人定期维护",
        dialogueSpeakerPinyin = "Shíyànshì lǐ de jīngmì yíqì xūyào zhuānrén dìngqī wéihù",
        dialogueBlankIsFirst = true,
        wordChips = listOf("装配:zhuāngpèi", "现代化:Xiàndàihuà", "精准:jīngzhǔn", "正在:zhèngzài", "里:lǐ", "工厂:gōngchǎng", "手臂:shǒubì", "机械:jīxiè"),
        correctAnswer = "现代化,工厂,里,机械,手臂,正在,精准,装配",
        audioToSpeak = "现代化工厂里机械手臂正在精准装配"
    ),
    Exercise(
        id = "u228_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "实验室里的精密仪器需要专人定期维护",
        targetPinyin = "Shíyànshì lǐ de jīngmì yíqì xūyào zhuānrén dìngqī wéihù",
        targetTranslation = "Instrumen presisi di laboratorium perlu dirawat rutin oleh ahli.",
        dialogueSpeakerText = "现代化工厂里机械手臂正在精准装配",
        dialogueSpeakerPinyin = "Xiàndàihuà gōngchǎng lǐ jīxiè shǒubì zhèngzài jīngzhǔn zhuāngpèi",
        dialogueBlankIsFirst = false,
        wordChips = listOf("维护:wéihù", "实验室:Shíyànshì", "里:lǐ", "定期:dìngqī", "仪器:yíqì", "的:de", "精密:jīngmì", "需要:xūyào", "专人:zhuānrén"),
        correctAnswer = "实验室,里,的,精密,仪器,需要,专人,定期,维护",
        audioToSpeak = "实验室里的精密仪器需要专人定期维护"
    ),
    Exercise(
        id = "u228_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "现代化工厂里机械手臂正在精准装配",
        targetPinyin = "Xiàndàihuà gōngchǎng lǐ jīxiè shǒubì zhèngzài jīngzhǔn zhuāngpèi",
        targetTranslation = "Di pabrik modern lengan mekanis sedang merakit dengan presisi.",
        sentenceWithBlank = "____ 工厂 里 机械 手臂 正在 精准 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("现代化:Xiàndàihuà", "装配:zhuāngpèi", "精准:jīngzhǔn", "正在:zhèngzài"),
        correctAnswer = "现代化,装配",
        audioToSpeak = "现代化工厂里机械手臂正在精准装配"
    ),
    Exercise(
        id = "u228_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "实验室里的精密仪器需要专人定期维护",
        targetPinyin = "Shíyànshì lǐ de jīngmì yíqì xūyào zhuānrén dìngqī wéihù",
        targetTranslation = "Instrumen presisi di laboratorium perlu dirawat rutin oleh ahli.",
        sentenceWithBlank = "____ 里 的 精密 仪器 需要 专人 定期 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("实验室:Shíyànshì", "维护:wéihù", "里:lǐ", "定期:dìngqī"),
        correctAnswer = "实验室,维护",
        audioToSpeak = "实验室里的精密仪器需要专人定期维护"
    ),
    Exercise(
        id = "u228_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机械",
        targetPinyin = "jīxiè",
        targetTranslation = "mesin / mekanis",
        correctAnswer = "mesin / mekanis",
        audioToSpeak = "机械",
        pictureOptions = listOf(
            PictureOption("u228_s1_p1_opt1_1", "mesin / mekanis", "", R.drawable.art_tech_ai_robot, true),
            PictureOption("u228_s1_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u228_s1_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u228_s1_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u228_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仪器",
        targetPinyin = "yíqì",
        targetTranslation = "instrumen / alat ukur",
        correctAnswer = "instrumen / alat ukur",
        audioToSpeak = "仪器",
        pictureOptions = listOf(
            PictureOption("u228_s1_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u228_s1_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u228_s1_p1_opt2_1", "instrumen / alat ukur", "", R.drawable.art_tech_ai_robot, true),
            PictureOption("u228_s1_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false)
        )
    ),

    Exercise(
        id = "u228_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "装备",
        targetPinyin = "zhuāngbèi",
        targetTranslation = "perlengkapan / peralatan",
        correctAnswer = "perlengkapan / peralatan",
        audioToSpeak = "装备",
        pictureOptions = listOf(
            PictureOption("u228_s1_p1_q3_pc1_opt4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u228_s1_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u228_s1_p1_q3_pc1_opt3", "perlengkapan / peralatan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u228_s1_p1_q3_pc1_opt2", "kemeja", "", R.drawable.art_cloth_shirt, false)
        )
    ),
    Exercise(
        id = "u228_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u228_s1_p1_m3_1", "机械", "jīxiè", "mesin / mekanis"),
            MatchPairItem("u228_s1_p1_m3_2", "仪器", "yíqì", "instrumen / alat ukur"),
            MatchPairItem("u228_s1_p1_m3_3", "装备", "zhuāngbèi", "perlengkapan / peralatan")
        )
    ),

    Exercise(
        id = "u228_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mesin / mekanis",
        sentenceWithBlank = "机械 (________)",
        targetHanzi = "机械",
        targetPinyin = "jīxiè",
        correctAnswer = "jixie",
        keyboardKeys = listOf("j", "i", "x", "e", "a", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "机械"
    ),

    Exercise(
        id = "u228_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "instrumen / alat ukur",
        sentenceWithBlank = "仪器 (________)",
        targetHanzi = "仪器",
        targetPinyin = "yíqì",
        correctAnswer = "yiqi",
        keyboardKeys = listOf("y", "i", "q", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "仪器"
    ),

    Exercise(
        id = "u228_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "现代化 工厂 里 机械 手臂 正在 精准 装配",
        targetPinyin = "Xiàndàihuà gōngchǎng lǐ jīxiè shǒubì zhèngzài jīngzhǔn zhuāngpèi",
        targetTranslation = "Di pabrik modern lengan mekanis sedang merakit dengan presisi.",
        correctAnswer = "Di pabrik modern lengan mekanis sedang merakit dengan presisi.",
        audioToSpeak = "现代化工厂里机械手臂正在精准装配",
        options = listOf(
            "Di pabrik modern lengan mekanis sedang merakit dengan presisi.",
            "Lift mengalami sedikit gangguan kecil, teknisi sedang memperbaiki.",
            "Versi baru sudah memperbaiki masalah aplikasi keluar sendiri.",
            "Laptop ini mendapat layanan garansi nasional selama dua tahun."
        )
    ),

    Exercise(
        id = "u228_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "实验室 里 的 精密 仪器 需要 专人 定期 维护",
        targetPinyin = "Shíyànshì lǐ de jīngmì yíqì xūyào zhuānrén dìngqī wéihù",
        targetTranslation = "Instrumen presisi di laboratorium perlu dirawat rutin oleh ahli.",
        correctAnswer = "Instrumen presisi di laboratorium perlu dirawat rutin oleh ahli.",
        illustrationRes = 0,
        audioToSpeak = "实验室里的精密仪器需要专人定期维护",
        options = listOf(
            "Instrumen presisi di laboratorium perlu dirawat rutin oleh ahli.",
            "Laptop ini mendapat layanan garansi nasional selama dua tahun.",
            "Para ahli sedang memulihkan lukisan cat minyak kuno ini dengan teliti.",
            "Silakan pindai kode QR di layar untuk menyelesaikan presensi."
        )
    ),

    Exercise(
        id = "u228_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Di pabrik modern lengan mekanis sedang merakit dengan presisi.",
        targetHanzi = "现代化 工厂 里 机械 手臂 正在 精准 装配",
        targetPinyin = "Xiàndàihuà gōngchǎng lǐ jīxiè shǒubì zhèngzài jīngzhǔn zhuāngpèi",
        wordChips = listOf("装配:zhuāngpèi", "现代化:Xiàndàihuà", "精准:jīngzhǔn", "正在:zhèngzài", "里:lǐ", "工厂:gōngchǎng", "手臂:shǒubì", "机械:jīxiè"),
        correctAnswer = "现代化,工厂,里,机械,手臂,正在,精准,装配",
        illustrationRes = 0,
        audioToSpeak = "现代化工厂里机械手臂正在精准装配"
    ),

    Exercise(
        id = "u228_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Instrumen presisi di laboratorium perlu dirawat rutin oleh ahli.",
        targetHanzi = "实验室 里 的 精密 仪器 需要 专人 定期 维护",
        targetPinyin = "Shíyànshì lǐ de jīngmì yíqì xūyào zhuānrén dìngqī wéihù",
        wordChips = listOf("维护:wéihù", "实验室:Shíyànshì", "里:lǐ", "定期:dìngqī", "仪器:yíqì", "的:de", "精密:jīngmì", "需要:xūyào", "专人:zhuānrén"),
        correctAnswer = "实验室,里,的,精密,仪器,需要,专人,定期,维护",
        audioToSpeak = "实验室里的精密仪器需要专人定期维护"
    )
)

val bab228Stage1Part2Exercises = listOf(
    Exercise(
        id = "u228_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仪器",
        targetPinyin = "yíqì",
        targetTranslation = "instrumen / alat ukur",
        correctAnswer = "instrumen / alat ukur",
        audioToSpeak = "仪器",
        pictureOptions = listOf(
            PictureOption("u228_s1_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u228_s1_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u228_s1_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u228_s1_p2_opt1_1", "instrumen / alat ukur", "", R.drawable.art_tech_ai_robot, true)
        )
    ),

    Exercise(
        id = "u228_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "装备",
        targetPinyin = "zhuāngbèi",
        targetTranslation = "perlengkapan / peralatan",
        correctAnswer = "perlengkapan / peralatan",
        audioToSpeak = "装备",
        pictureOptions = listOf(
            PictureOption("u228_s1_p2_opt2_1", "perlengkapan / peralatan", "", R.drawable.art_eval_trophy, true),
            PictureOption("u228_s1_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u228_s1_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u228_s1_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false)
        )
    ),

    Exercise(
        id = "u228_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "机械",
        targetPinyin = "jīxiè",
        targetTranslation = "mesin / mekanis",
        correctAnswer = "mesin / mekanis",
        audioToSpeak = "机械",
        pictureOptions = listOf(
            PictureOption("u228_s1_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u228_s1_p2_q3_pc1_opt3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u228_s1_p2_q3_pc1_opt4", "mesin / mekanis", "", R.drawable.art_tech_ai_robot, true),
            PictureOption("u228_s1_p2_q3_pc1_opt1", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),
    Exercise(
        id = "u228_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u228_s1_p2_m3_1", "机械", "jīxiè", "mesin / mekanis"),
            MatchPairItem("u228_s1_p2_m3_2", "仪器", "yíqì", "instrumen / alat ukur"),
            MatchPairItem("u228_s1_p2_m3_3", "装备", "zhuāngbèi", "perlengkapan / peralatan")
        )
    ),

    Exercise(
        id = "u228_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "instrumen / alat ukur",
        sentenceWithBlank = "仪器 (________)",
        targetHanzi = "仪器",
        targetPinyin = "yíqì",
        correctAnswer = "yiqi",
        keyboardKeys = listOf("y", "i", "q", "a", "e", "o", "u", "n", "g", "h", "s", "t"),
        audioToSpeak = "仪器"
    ),

    Exercise(
        id = "u228_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "perlengkapan / peralatan",
        sentenceWithBlank = "装备 (________)",
        targetHanzi = "装备",
        targetPinyin = "zhuāngbèi",
        correctAnswer = "zhuangbei",
        keyboardKeys = listOf("z", "h", "u", "a", "n", "g", "b", "e", "i", "o", "s", "t"),
        audioToSpeak = "装备"
    ),

    Exercise(
        id = "u228_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "去 徒步 登山 前 要 准备 好 专业 的 户外 装备",
        targetPinyin = "Qù túbù dēngshān qián yào zhǔnbèi hǎo zhuānyè de hùwài zhuāngbèi",
        targetTranslation = "Sebelum mendaki gunung harus siapkan perlengkapan outdoor profesional.",
        correctAnswer = "Sebelum mendaki gunung harus siapkan perlengkapan outdoor profesional.",
        audioToSpeak = "去徒步登山前要准备好专业的户外装备",
        options = listOf(
            "Sebelum mendaki gunung harus siapkan perlengkapan outdoor profesional.",
            "Versi baru sudah memperbaiki masalah aplikasi keluar sendiri.",
            "Laptop ini mendapat layanan garansi nasional selama dua tahun.",
            "Para ahli sedang memulihkan lukisan cat minyak kuno ini dengan teliti."
        )
    ),

    Exercise(
        id = "u228_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "学习 不能 机械 地 死记硬背 要 学会 理解",
        targetPinyin = "Xuéxí bùnéng jīxiè de sǐjìyìngbèi yào xuéhuì lǐjiě",
        targetTranslation = "Belajar tidak boleh menghafal mekanis, harus belajar memahami.",
        correctAnswer = "Belajar tidak boleh menghafal mekanis, harus belajar memahami.",
        illustrationRes = 0,
        audioToSpeak = "学习不能机械地死记硬背要学会理解",
        options = listOf(
            "Belajar tidak boleh menghafal mekanis, harus belajar memahami.",
            "Para ahli sedang memulihkan lukisan cat minyak kuno ini dengan teliti.",
            "Silakan pindai kode QR di layar untuk menyelesaikan presensi.",
            "Jika halaman web tidak terbuka coba ganti peramban lain."
        )
    ),

    Exercise(
        id = "u228_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sebelum mendaki gunung harus siapkan perlengkapan outdoor profesional.",
        targetHanzi = "去 徒步 登山 前 要 准备 好 专业 的 户外 装备",
        targetPinyin = "Qù túbù dēngshān qián yào zhǔnbèi hǎo zhuānyè de hùwài zhuāngbèi",
        wordChips = listOf("去:Qù", "前:qián", "的:de", "准备:zhǔnbèi", "登山:dēngshān", "装备:zhuāngbèi", "户外:hùwài", "好:hǎo", "专业:zhuānyè", "徒步:túbù", "要:yào"),
        correctAnswer = "去,徒步,登山,前,要,准备,好,专业,的,户外,装备",
        illustrationRes = 0,
        audioToSpeak = "去徒步登山前要准备好专业的户外装备"
    ),

    Exercise(
        id = "u228_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Belajar tidak boleh menghafal mekanis, harus belajar memahami.",
        targetHanzi = "学习 不能 机械 地 死记硬背 要 学会 理解",
        targetPinyin = "Xuéxí bùnéng jīxiè de sǐjìyìngbèi yào xuéhuì lǐjiě",
        wordChips = listOf("学会:xuéhuì", "不能:bùnéng", "要:yào", "死记硬背:sǐjìyìngbèi", "学习:Xuéxí", "地:de", "理解:lǐjiě", "机械:jīxiè"),
        correctAnswer = "学习,不能,机械,地,死记硬背,要,学会,理解",
        audioToSpeak = "学习不能机械地死记硬背要学会理解"
    )
)
