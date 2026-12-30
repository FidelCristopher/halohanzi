package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab213Stage4Part1Exercises = listOf(
    Exercise(
        id = "u213_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "教练在中场休息时调整了比赛策略",
        targetPinyin = "Jiàoliàn zài zhōngchǎng xiūxi shí tiáozhěng le bǐsài cèlüè",
        targetTranslation = "Pelatih menyesuaikan strategi pertandingan saat jeda babak.",
        dialogueSpeakerText = "主队队员出场时全场响起热烈掌声",
        dialogueSpeakerPinyin = "Zhǔduì duìyuán chūchǎng shí quánchǎng xiǎngqǐ rèliè zhǎngshēng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("休息:xiūxi", "教练:Jiàoliàn", "策略:cèlüè", "时:shí", "比赛:bǐsài", "中场:zhōngchǎng", "调整:tiáozhěng", "了:le", "在:zài"),
        correctAnswer = "教练,在,中场,休息,时,调整,了,比赛,策略",
        audioToSpeak = "教练在中场休息时调整了比赛策略"
    ),
    Exercise(
        id = "u213_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "主队队员出场时全场响起热烈掌声",
        targetPinyin = "Zhǔduì duìyuán chūchǎng shí quánchǎng xiǎngqǐ rèliè zhǎngshēng",
        targetTranslation = "Saat pemain tuan rumah masuk arena seluruh stadion bertepuk tangan meriah.",
        dialogueSpeakerText = "教练在中场休息时调整了比赛策略",
        dialogueSpeakerPinyin = "Jiàoliàn zài zhōngchǎng xiūxi shí tiáozhěng le bǐsài cèlüè",
        dialogueBlankIsFirst = false,
        wordChips = listOf("响起:xiǎngqǐ", "掌声:zhǎngshēng", "时:shí", "主队:Zhǔduì", "队员:duìyuán", "热烈:rèliè", "全场:quánchǎng", "出场:chūchǎng"),
        correctAnswer = "主队,队员,出场,时,全场,响起,热烈,掌声",
        audioToSpeak = "主队队员出场时全场响起热烈掌声"
    ),
    Exercise(
        id = "u213_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "教练在中场休息时调整了比赛策略",
        targetPinyin = "Jiàoliàn zài zhōngchǎng xiūxi shí tiáozhěng le bǐsài cèlüè",
        targetTranslation = "Pelatih menyesuaikan strategi pertandingan saat jeda babak.",
        sentenceWithBlank = "____ 在 中场 休息 时 调整 了 比赛 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("教练:Jiàoliàn", "策略:cèlüè", "休息:xiūxi", "时:shí"),
        correctAnswer = "教练,策略",
        audioToSpeak = "教练在中场休息时调整了比赛策略"
    ),
    Exercise(
        id = "u213_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "主队队员出场时全场响起热烈掌声",
        targetPinyin = "Zhǔduì duìyuán chūchǎng shí quánchǎng xiǎngqǐ rèliè zhǎngshēng",
        targetTranslation = "Saat pemain tuan rumah masuk arena seluruh stadion bertepuk tangan meriah.",
        sentenceWithBlank = "____ 队员 出场 时 全场 响起 热烈 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("主队:Zhǔduì", "掌声:zhǎngshēng", "响起:xiǎngqǐ", "时:shí"),
        correctAnswer = "主队,掌声",
        audioToSpeak = "主队队员出场时全场响起热烈掌声"
    ),
    Exercise(
        id = "u213_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "策略",
        targetPinyin = "cèlüè",
        targetTranslation = "strategi / taktik",
        correctAnswer = "strategi / taktik",
        audioToSpeak = "策略",
        pictureOptions = listOf(
            PictureOption("u213_s4_p1_opt1_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u213_s4_p1_opt1_1", "strategi / taktik", "", R.drawable.art_sport_soccer, true),
            PictureOption("u213_s4_p1_opt1_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u213_s4_p1_opt1_4", "celana", "", R.drawable.art_cloth_pants, false)
        )
    ),

    Exercise(
        id = "u213_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出场",
        targetPinyin = "chūchǎng",
        targetTranslation = "tampil / masuk arena",
        correctAnswer = "tampil / masuk arena",
        audioToSpeak = "出场",
        pictureOptions = listOf(
            PictureOption("u213_s4_p1_opt2_2", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u213_s4_p1_opt2_4", "jaket", "", R.drawable.art_cloth_coat, false),
            PictureOption("u213_s4_p1_opt2_3", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u213_s4_p1_opt2_1", "tampil / masuk arena", "", R.drawable.art_sport_soccer, true)
        )
    ),

    Exercise(
        id = "u213_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场合",
        targetPinyin = "chǎnghé",
        targetTranslation = "kesempatan / acara / situasi",
        correctAnswer = "kesempatan / acara / situasi",
        audioToSpeak = "场合",
        pictureOptions = listOf(
            PictureOption("u213_s4_p1_q3_pc1_opt4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u213_s4_p1_q3_pc1_opt2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u213_s4_p1_q3_pc1_opt1", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u213_s4_p1_q3_pc1_opt3", "kesempatan / acara / situasi", "", R.drawable.art_sport_soccer, true)
        )
    ),
    Exercise(
        id = "u213_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u213_s4_p1_m3_1", "策略", "cèlüè", "strategi / taktik"),
            MatchPairItem("u213_s4_p1_m3_2", "出场", "chūchǎng", "tampil / masuk arena"),
            MatchPairItem("u213_s4_p1_m3_3", "场合", "chǎnghé", "kesempatan / acara / situasi")
        )
    ),

    Exercise(
        id = "u213_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "strategi / taktik",
        sentenceWithBlank = "策略 (________)",
        targetHanzi = "策略",
        targetPinyin = "cèlüè",
        correctAnswer = "celve",
        keyboardKeys = listOf("c", "e", "l", "v", "a", "i", "o", "u", "n", "g", "h", "s"),
        audioToSpeak = "策略"
    ),

    Exercise(
        id = "u213_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tampil / masuk arena",
        sentenceWithBlank = "出场 (________)",
        targetHanzi = "出场",
        targetPinyin = "chūchǎng",
        correctAnswer = "chuchang",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "e", "i", "o", "s", "t", "l"),
        audioToSpeak = "出场"
    ),

    Exercise(
        id = "u213_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "教练 在 中场 休息 时 调整 了 比赛 策略",
        targetPinyin = "Jiàoliàn zài zhōngchǎng xiūxi shí tiáozhěng le bǐsài cèlüè",
        targetTranslation = "Pelatih menyesuaikan strategi pertandingan saat jeda babak.",
        correctAnswer = "Pelatih menyesuaikan strategi pertandingan saat jeda babak.",
        audioToSpeak = "教练在中场休息时调整了比赛策略",
        options = listOf(
            "Pelatih menyesuaikan strategi pertandingan saat jeda babak.",
            "Dia mewakili sekolah mengikuti kompetisi matematika nasional.",
            "Stadion modern ini mampu menampung tiga puluh ribu penonton.",
            "Akhir pekan gedung olahraga sekitar buka gratis untuk warga."
        )
    ),

    Exercise(
        id = "u213_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "主队 队员 出场 时 全场 响起 热烈 掌声",
        targetPinyin = "Zhǔduì duìyuán chūchǎng shí quánchǎng xiǎngqǐ rèliè zhǎngshēng",
        targetTranslation = "Saat pemain tuan rumah masuk arena seluruh stadion bertepuk tangan meriah.",
        correctAnswer = "Saat pemain tuan rumah masuk arena seluruh stadion bertepuk tangan meriah.",
        illustrationRes = 0,
        audioToSpeak = "主队队员出场时全场响起热烈掌声",
        options = listOf(
            "Saat pemain tuan rumah masuk arena seluruh stadion bertepuk tangan meriah.",
            "Menyusun strategi belajar yang tepat membuat efisiensi berlipat ganda.",
            "Di acara tahunan kantor sesi paling seru adalah undian berhadiah.",
            "Sungguh beruntung hari ini saya ikut undian ternyata menang."
        )
    ),

    Exercise(
        id = "u213_s4_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pelatih menyesuaikan strategi pertandingan saat jeda babak.",
        targetHanzi = "教练 在 中场 休息 时 调整 了 比赛 策略",
        targetPinyin = "Jiàoliàn zài zhōngchǎng xiūxi shí tiáozhěng le bǐsài cèlüè",
        wordChips = listOf("休息:xiūxi", "教练:Jiàoliàn", "策略:cèlüè", "时:shí", "比赛:bǐsài", "中场:zhōngchǎng", "调整:tiáozhěng", "了:le", "在:zài"),
        correctAnswer = "教练,在,中场,休息,时,调整,了,比赛,策略",
        illustrationRes = 0,
        audioToSpeak = "教练在中场休息时调整了比赛策略"
    ),

    Exercise(
        id = "u213_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Saat pemain tuan rumah masuk arena seluruh stadion bertepuk tangan meriah.",
        targetHanzi = "主队 队员 出场 时 全场 响起 热烈 掌声",
        targetPinyin = "Zhǔduì duìyuán chūchǎng shí quánchǎng xiǎngqǐ rèliè zhǎngshēng",
        wordChips = listOf("响起:xiǎngqǐ", "掌声:zhǎngshēng", "时:shí", "主队:Zhǔduì", "队员:duìyuán", "热烈:rèliè", "全场:quánchǎng", "出场:chūchǎng"),
        correctAnswer = "主队,队员,出场,时,全场,响起,热烈,掌声",
        audioToSpeak = "主队队员出场时全场响起热烈掌声"
    )
)

val bab213Stage4Part2Exercises = listOf(
    Exercise(
        id = "u213_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出场",
        targetPinyin = "chūchǎng",
        targetTranslation = "tampil / masuk arena",
        correctAnswer = "tampil / masuk arena",
        audioToSpeak = "出场",
        pictureOptions = listOf(
            PictureOption("u213_s4_p2_opt1_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u213_s4_p2_opt1_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u213_s4_p2_opt1_1", "tampil / masuk arena", "", R.drawable.art_sport_soccer, true),
            PictureOption("u213_s4_p2_opt1_2", "teh", "", R.drawable.art_food_tea, false)
        )
    ),

    Exercise(
        id = "u213_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "场合",
        targetPinyin = "chǎnghé",
        targetTranslation = "kesempatan / acara / situasi",
        correctAnswer = "kesempatan / acara / situasi",
        audioToSpeak = "场合",
        pictureOptions = listOf(
            PictureOption("u213_s4_p2_opt2_1", "kesempatan / acara / situasi", "", R.drawable.art_sport_soccer, true),
            PictureOption("u213_s4_p2_opt2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u213_s4_p2_opt2_2", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u213_s4_p2_opt2_4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),

    Exercise(
        id = "u213_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "策略",
        targetPinyin = "cèlüè",
        targetTranslation = "strategi / taktik",
        correctAnswer = "strategi / taktik",
        audioToSpeak = "策略",
        pictureOptions = listOf(
            PictureOption("u213_s4_p2_q3_pc1_opt1", "air", "", R.drawable.art_food_water, false),
            PictureOption("u213_s4_p2_q3_pc1_opt4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u213_s4_p2_q3_pc1_opt3", "strategi / taktik", "", R.drawable.art_sport_soccer, true),
            PictureOption("u213_s4_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false)
        )
    ),
    Exercise(
        id = "u213_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u213_s4_p2_m3_1", "策略", "cèlüè", "strategi / taktik"),
            MatchPairItem("u213_s4_p2_m3_2", "出场", "chūchǎng", "tampil / masuk arena"),
            MatchPairItem("u213_s4_p2_m3_3", "场合", "chǎnghé", "kesempatan / acara / situasi")
        )
    ),

    Exercise(
        id = "u213_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "tampil / masuk arena",
        sentenceWithBlank = "出场 (________)",
        targetHanzi = "出场",
        targetPinyin = "chūchǎng",
        correctAnswer = "chuchang",
        keyboardKeys = listOf("c", "h", "u", "a", "n", "g", "e", "i", "o", "s", "t", "l"),
        audioToSpeak = "出场"
    ),

    Exercise(
        id = "u213_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "kesempatan / acara / situasi",
        sentenceWithBlank = "场合 (________)",
        targetHanzi = "场合",
        targetPinyin = "chǎnghé",
        correctAnswer = "changhe",
        keyboardKeys = listOf("c", "h", "a", "n", "g", "e", "i", "o", "u", "s", "t", "l"),
        audioToSpeak = "场合"
    ),

    Exercise(
        id = "u213_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "参加 正式 场合 最好 穿 比较 得体 的 服装",
        targetPinyin = "Cānjiā zhèngshì chǎnghé zuìhǎo chuān bǐjiào détǐ de fúzhuāng",
        targetTranslation = "Menghadiri acara resmi sebaiknya memakai busana yang rapi.",
        correctAnswer = "Menghadiri acara resmi sebaiknya memakai busana yang rapi.",
        audioToSpeak = "参加正式场合最好穿比较得体的服装",
        options = listOf(
            "Menghadiri acara resmi sebaiknya memakai busana yang rapi.",
            "Stadion modern ini mampu menampung tiga puluh ribu penonton.",
            "Akhir pekan gedung olahraga sekitar buka gratis untuk warga.",
            "Pelatih menyesuaikan strategi pertandingan saat jeda babak."
        )
    ),

    Exercise(
        id = "u213_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "制定 合理 的 复习 策略 能 让 效率 翻倍",
        targetPinyin = "Zhìdìng hélǐ de fùxí cèlüè néng ràng xiàolǜ fānbèi",
        targetTranslation = "Menyusun strategi belajar yang tepat membuat efisiensi berlipat ganda.",
        correctAnswer = "Menyusun strategi belajar yang tepat membuat efisiensi berlipat ganda.",
        illustrationRes = 0,
        audioToSpeak = "制定合理的复习策略能让效率翻倍",
        options = listOf(
            "Menyusun strategi belajar yang tepat membuat efisiensi berlipat ganda.",
            "Di acara tahunan kantor sesi paling seru adalah undian berhadiah.",
            "Sungguh beruntung hari ini saya ikut undian ternyata menang.",
            "Mendapat pujian guru Xiao Ming tersenyum gembira."
        )
    ),

    Exercise(
        id = "u213_s4_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Menghadiri acara resmi sebaiknya memakai busana yang rapi.",
        targetHanzi = "参加 正式 场合 最好 穿 比较 得体 的 服装",
        targetPinyin = "Cānjiā zhèngshì chǎnghé zuìhǎo chuān bǐjiào détǐ de fúzhuāng",
        wordChips = listOf("最好:zuìhǎo", "参加:Cānjiā", "得体:détǐ", "场合:chǎnghé", "比较:bǐjiào", "穿:chuān", "正式:zhèngshì", "的:de", "服装:fúzhuāng"),
        correctAnswer = "参加,正式,场合,最好,穿,比较,得体,的,服装",
        illustrationRes = 0,
        audioToSpeak = "参加正式场合最好穿比较得体的服装"
    ),

    Exercise(
        id = "u213_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Menyusun strategi belajar yang tepat membuat efisiensi berlipat ganda.",
        targetHanzi = "制定 合理 的 复习 策略 能 让 效率 翻倍",
        targetPinyin = "Zhìdìng hélǐ de fùxí cèlüè néng ràng xiàolǜ fānbèi",
        wordChips = listOf("能:néng", "让:ràng", "制定:Zhìdìng", "的:de", "翻倍:fānbèi", "复习:fùxí", "策略:cèlüè", "合理:hélǐ", "效率:xiàolǜ"),
        correctAnswer = "制定,合理,的,复习,策略,能,让,效率,翻倍",
        audioToSpeak = "制定合理的复习策略能让效率翻倍"
    )
)
