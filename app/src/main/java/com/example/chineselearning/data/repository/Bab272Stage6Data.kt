package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 272 - Stage 6: Padat Bermakna, Menahan & Mengendalikan
 * Kosakata: 充实 (chōngshí), 抑制 (yìzhì), 约束 (yuēshù)
 */

val bab272Stage6Part1Exercises = listOf(
    Exercise(
        id = "u272_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "看书运动做饭这个周末过得非常充实",
        targetPinyin = "Kànshū yùndòng zuòfàn zhège zhōumò guòde fēicháng chōngshí",
        targetTranslation = "Membaca, olahraga, dan memasak, akhir pekan ini sangat bermakna.",
        dialogueSpeakerText = "听到获奖消息她难以抑制内心的喜悦",
        dialogueSpeakerPinyin = "Tīngdào huòjiǎng xiāoxitā nányǐ yìzhì nèixīn de xǐyuè",
        dialogueBlankIsFirst = true,
        wordChips = listOf("看书:Kànshū", "充实:chōngshí", "运动:yùndòng", "做饭:zuòfàn", "这个:zhège", "周末:zhōumò", "非常:fēicháng", "过得:guòde"),
        correctAnswer = "看书,运动,做饭,这个,周末,过得,非常,充实",
        audioToSpeak = "看书运动做饭这个周末过得非常充实。"
    ),
    Exercise(
        id = "u272_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "听到获奖消息她难以抑制内心的喜悦",
        targetPinyin = "Tīngdào huòjiǎng xiāoxitā nányǐ yìzhì nèixīn de xǐyuè",
        targetTranslation = "Mendengar kabar menang penghargaan, dia tak kuasa menahan rasa gembira.",
        dialogueSpeakerText = "看书运动做饭这个周末过得非常充实",
        dialogueSpeakerPinyin = "Kànshū yùndòng zuòfàn zhège zhōumò guòde fēicháng chōngshí",
        dialogueBlankIsFirst = false,
        wordChips = listOf("抑制:yìzhì", "听到:Tīngdào", "的:de", "难以:nányǐ", "喜悦:xǐyuè", "消息她:xiāoxitā", "获奖:huòjiǎng", "内心:nèixīn"),
        correctAnswer = "听到,获奖,消息她,难以,抑制,内心,的,喜悦",
        audioToSpeak = "听到获奖消息她难以抑制内心的喜悦。"
    ),
    Exercise(
        id = "u272_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "看书运动做饭这个周末过得非常充实",
        targetPinyin = "Kànshū yùndòng zuòfàn zhège zhōumò guòde fēicháng chōngshí",
        targetTranslation = "Membaca, olahraga, dan memasak, akhir pekan ini sangat bermakna.",
        sentenceWithBlank = "____ 运动 做饭 这个 周末 过得 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("看书:Kànshū", "充实:chōngshí", "运动:yùndòng", "做饭:zuòfàn"),
        correctAnswer = "看书,充实",
        audioToSpeak = "看书运动做饭这个周末过得非常充实。"
    ),
    Exercise(
        id = "u272_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "听到获奖消息她难以抑制内心的喜悦",
        targetPinyin = "Tīngdào huòjiǎng xiāoxitā nányǐ yìzhì nèixīn de xǐyuè",
        targetTranslation = "Mendengar kabar menang penghargaan, dia tak kuasa menahan rasa gembira.",
        sentenceWithBlank = "____ 获奖 消息她 难以 抑制 内心 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("听到:Tīngdào", "喜悦:xǐyuè", "抑制:yìzhì", "的:de"),
        correctAnswer = "听到,喜悦",
        audioToSpeak = "听到获奖消息她难以抑制内心的喜悦。"
    ),
    Exercise(
        id = "u272_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "充实",
        targetPinyin = "chōngshí",
        targetTranslation = "padat bermakna / kaya",
        correctAnswer = "padat bermakna / kaya",
        audioToSpeak = "充实",
        pictureOptions = listOf(
            PictureOption("u272_s6_p1_p1_1", "padat bermakna / kaya", "", R.drawable.art_yuan_currency, true),
            PictureOption("u272_s6_p1_p1_4", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u272_s6_p1_p1_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u272_s6_p1_p1_3", "tomat", "", R.drawable.art_food_tomato, false)
        )
    ),
    Exercise(
        id = "u272_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抑制",
        targetPinyin = "yìzhì",
        targetTranslation = "menahan / menekan",
        correctAnswer = "menahan / menekan",
        audioToSpeak = "抑制",
        pictureOptions = listOf(
            PictureOption("u272_s6_p1_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u272_s6_p1_p2_4", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u272_s6_p1_p2_1", "menahan / menekan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u272_s6_p1_p2_3", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u272_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "启动",
        targetPinyin = "qǐdòng",
        targetTranslation = "memulai / meluncurkan",
        correctAnswer = "memulai / meluncurkan",
        audioToSpeak = "启动",
        pictureOptions = listOf(
            PictureOption("u272_s6_p1_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u272_s6_p1_q3_pc1_opt3", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u272_s6_p1_q3_pc1_opt2", "angpao", "", R.drawable.art_cul_hongbao, false),
            PictureOption("u272_s6_p1_q3_pc1_opt4", "memulai / meluncurkan", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u272_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开启",
        targetPinyin = "kāiqǐ",
        targetTranslation = "membuka babak baru",
        correctAnswer = "membuka babak baru",
        audioToSpeak = "开启",
        pictureOptions = listOf(
            PictureOption("u272_s6_p1_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u272_s6_p1_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u272_s6_p1_q3_pc2_opt2", "membuka babak baru", "", R.drawable.art_gram_future, true),
            PictureOption("u272_s6_p1_q3_pc2_opt1", "teh", "", R.drawable.art_food_tea, false)
        )
    ),
    Exercise(
        id = "u272_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u272_s6_p1_q3_1", "充实", "chōngshí", "padat bermakna / kaya"),
            MatchPairItem("u272_s6_p1_q3_2", "抑制", "yìzhì", "menahan / menekan"),
            MatchPairItem("u272_s6_p1_q3_3", "启动", "qǐdòng", "memulai / meluncurkan"),
            MatchPairItem("u272_s6_p1_q3_4", "开启", "kāiqǐ", "membuka babak baru")
        )
    ),
    Exercise(
        id = "u272_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "padat bermakna / kaya",
        sentenceWithBlank = "充实 (________)",
        targetHanzi = "充实",
        targetPinyin = "chōngshí",
        correctAnswer = "chongshi",
        keyboardKeys = listOf("c", "h", "o", "n", "g", "s", "i", "a", "e", "u", "b", "d"),
        audioToSpeak = "充实"
    ),
    Exercise(
        id = "u272_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menahan / menekan",
        sentenceWithBlank = "抑制 (________)",
        targetHanzi = "抑制",
        targetPinyin = "yìzhì",
        correctAnswer = "yizhi",
        keyboardKeys = listOf("y", "i", "z", "h", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "抑制"
    ),
    Exercise(
        id = "u272_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "看书 运动 做饭 这个 周末 过得 非常 充实",
        targetPinyin = "Kànshū yùndòng zuòfàn zhège zhōumò guòde fēicháng chōngshí",
        targetTranslation = "Membaca, olahraga, dan memasak, akhir pekan ini sangat bermakna.",
        options = listOf(
            "Membaca, olahraga, dan memasak, akhir pekan ini sangat bermakna.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Membaca, olahraga, dan memasak, akhir pekan ini sangat bermakna.",
        audioToSpeak = "看书运动做饭这个周末过得非常充实。"
    ),
    Exercise(
        id = "u272_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "听到 获奖 消息她 难以 抑制 内心 的 喜悦",
        targetPinyin = "Tīngdào huòjiǎng xiāoxitā nányǐ yìzhì nèixīn de xǐyuè",
        targetTranslation = "Mendengar kabar menang penghargaan, dia tak kuasa menahan rasa gembira.",
        options = listOf(
            "Mendengar kabar menang penghargaan, dia tak kuasa menahan rasa gembira.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mendengar kabar menang penghargaan, dia tak kuasa menahan rasa gembira.",
        audioToSpeak = "听到获奖消息她难以抑制内心的喜悦。"
    ),
    Exercise(
        id = "u272_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "看书 运动 做饭 这个 周末 过得 非常 充实",
        targetPinyin = "Kànshū yùndòng zuòfàn zhège zhōumò guòde fēicháng chōngshí",
        targetTranslation = "Membaca, olahraga, dan memasak, akhir pekan ini sangat bermakna.",
        sentenceWithBlank = "Arti dari 「充实」 adalah ________.",
        options = listOf("membuka babak baru", "padat bermakna", "memulai", "merintis"),
        correctAnswer = "padat bermakna",
        audioToSpeak = "看书运动做饭这个周末过得非常充实。"
    ),
    Exercise(
        id = "u272_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Membaca, olahraga, dan memasak, akhir pekan ini sangat bermakna.",
        targetHanzi = "看书 运动 做饭 这个 周末 过得 非常 充实",
        targetPinyin = "Kànshū yùndòng zuòfàn zhège zhōumò guòde fēicháng chōngshí",
        wordChips = listOf("看书:Kànshū", "充实:chōngshí", "运动:yùndòng", "做饭:zuòfàn", "这个:zhège", "周末:zhōumò", "非常:fēicháng", "过得:guòde"),
        correctAnswer = "看书,运动,做饭,这个,周末,过得,非常,充实",
        illustrationRes = 0,
        audioToSpeak = "看书运动做饭这个周末过得非常充实。"
    ),
    Exercise(
        id = "u272_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Mendengar kabar menang penghargaan, dia tak kuasa menahan rasa gembira.",
        targetHanzi = "听到 获奖 消息她 难以 抑制 内心 的 喜悦",
        targetPinyin = "Tīngdào huòjiǎng xiāoxitā nányǐ yìzhì nèixīn de xǐyuè",
        wordChips = listOf("抑制:yìzhì", "听到:Tīngdào", "的:de", "难以:nányǐ", "喜悦:xǐyuè", "消息她:xiāoxitā", "获奖:huòjiǎng", "内心:nèixīn"),
        correctAnswer = "听到,获奖,消息她,难以,抑制,内心,的,喜悦",
        audioToSpeak = "听到获奖消息她难以抑制内心的喜悦。"
    )
)

val bab272Stage6Part2Exercises = listOf(
    Exercise(
        id = "u272_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "抑制",
        targetPinyin = "yìzhì",
        targetTranslation = "menahan / menekan",
        correctAnswer = "menahan / menekan",
        audioToSpeak = "抑制",
        pictureOptions = listOf(
            PictureOption("u272_s6_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u272_s6_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u272_s6_p2_p1_1", "menahan / menekan", "", R.drawable.art_mod_wrong, true),
            PictureOption("u272_s6_p2_p1_4", "dokter", "", R.drawable.art_person_dokter, false)
        )
    ),
    Exercise(
        id = "u272_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "约束",
        targetPinyin = "yuēshù",
        targetTranslation = "mengendalikan diri / aturan",
        correctAnswer = "mengendalikan diri / aturan",
        audioToSpeak = "约束",
        pictureOptions = listOf(
            PictureOption("u272_s6_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u272_s6_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u272_s6_p2_p2_1", "mengendalikan diri / aturan", "", R.drawable.art_law_court, true),
            PictureOption("u272_s6_p2_p2_4", "guru", "", R.drawable.art_person_guru, false)
        )
    ),
    Exercise(
        id = "u272_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "启动",
        targetPinyin = "qǐdòng",
        targetTranslation = "memulai / meluncurkan",
        correctAnswer = "memulai / meluncurkan",
        audioToSpeak = "启动",
        pictureOptions = listOf(
            PictureOption("u272_s6_p2_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u272_s6_p2_q3_pc1_opt1", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u272_s6_p2_q3_pc1_opt2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u272_s6_p2_q3_pc1_opt4", "memulai / meluncurkan", "", R.drawable.art_gram_future, true)
        )
    ),
    Exercise(
        id = "u272_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "开启",
        targetPinyin = "kāiqǐ",
        targetTranslation = "membuka babak baru",
        correctAnswer = "membuka babak baru",
        audioToSpeak = "开启",
        pictureOptions = listOf(
            PictureOption("u272_s6_p2_q3_pc2_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u272_s6_p2_q3_pc2_opt2", "membuka babak baru", "", R.drawable.art_gram_future, true),
            PictureOption("u272_s6_p2_q3_pc2_opt4", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u272_s6_p2_q3_pc2_opt1", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),
    Exercise(
        id = "u272_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u272_s6_p2_q3_1", "抑制", "yìzhì", "menahan / menekan"),
            MatchPairItem("u272_s6_p2_q3_2", "约束", "yuēshù", "mengendalikan diri / aturan"),
            MatchPairItem("u272_s6_p2_q3_3", "启动", "qǐdòng", "memulai / meluncurkan"),
            MatchPairItem("u272_s6_p2_q3_4", "开启", "kāiqǐ", "membuka babak baru")
        )
    ),
    Exercise(
        id = "u272_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menahan / menekan",
        sentenceWithBlank = "抑制 (________)",
        targetHanzi = "抑制",
        targetPinyin = "yìzhì",
        correctAnswer = "yizhi",
        keyboardKeys = listOf("y", "i", "z", "h", "a", "e", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "抑制"
    ),
    Exercise(
        id = "u272_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengendalikan diri / aturan",
        sentenceWithBlank = "约束 (________)",
        targetHanzi = "约束",
        targetPinyin = "yuēshù",
        correctAnswer = "yueshu",
        keyboardKeys = listOf("y", "u", "e", "s", "h", "a", "i", "o", "b", "d", "g", "j"),
        audioToSpeak = "约束"
    ),
    Exercise(
        id = "u272_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "自觉 约束 自己的 行为 是 成熟 的 表现",
        targetPinyin = "Zìjué yuēshù zìjǐde xíngwéi shì chéngshú de biǎoxiàn",
        targetTranslation = "Mengendalikan perilaku diri sendiri dengan sadar adalah tanda kedewasaan.",
        options = listOf(
            "Mengendalikan perilaku diri sendiri dengan sadar adalah tanda kedewasaan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Mengendalikan perilaku diri sendiri dengan sadar adalah tanda kedewasaan.",
        audioToSpeak = "自觉约束自己的行为是成熟的表现。"
    ),
    Exercise(
        id = "u272_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "多 参加 社会 实践 能让 假期 更 充实",
        targetPinyin = "Duō cānjiā shèhuì shíjiàn néngràng jiàqī gèng chōngshí",
        targetTranslation = "Banyak ikut kegiatan sosial membuat liburan lebih berisi.",
        options = listOf(
            "Banyak ikut kegiatan sosial membuat liburan lebih berisi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Banyak ikut kegiatan sosial membuat liburan lebih berisi.",
        audioToSpeak = "多参加社会实践能让假期更充实。"
    ),
    Exercise(
        id = "u272_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "自觉 约束 自己的 行为 是 成熟 的 表现",
        targetPinyin = "Zìjué yuēshù zìjǐde xíngwéi shì chéngshú de biǎoxiàn",
        targetTranslation = "Mengendalikan perilaku diri sendiri dengan sadar adalah tanda kedewasaan.",
        sentenceWithBlank = "Arti dari 「抑制」 adalah ________.",
        options = listOf("membuka babak baru", "memulai", "merintis", "menahan"),
        correctAnswer = "menahan",
        audioToSpeak = "自觉约束自己的行为是成熟的表现。"
    ),
    Exercise(
        id = "u272_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Mengendalikan perilaku diri sendiri dengan sadar adalah tanda kedewasaan.",
        targetHanzi = "自觉 约束 自己的 行为 是 成熟 的 表现",
        targetPinyin = "Zìjué yuēshù zìjǐde xíngwéi shì chéngshú de biǎoxiàn",
        wordChips = listOf("表现:biǎoxiàn", "约束:yuēshù", "自己的:zìjǐde", "是:shì", "行为:xíngwéi", "自觉:Zìjué", "的:de", "成熟:chéngshú"),
        correctAnswer = "自觉,约束,自己的,行为,是,成熟,的,表现",
        illustrationRes = 0,
        audioToSpeak = "自觉约束自己的行为是成熟的表现。"
    ),
    Exercise(
        id = "u272_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Banyak ikut kegiatan sosial membuat liburan lebih berisi.",
        targetHanzi = "多 参加 社会 实践 能让 假期 更 充实",
        targetPinyin = "Duō cānjiā shèhuì shíjiàn néngràng jiàqī gèng chōngshí",
        wordChips = listOf("能让:néngràng", "假期:jiàqī", "多:Duō", "充实:chōngshí", "更:gèng", "参加:cānjiā", "实践:shíjiàn", "社会:shèhuì"),
        correctAnswer = "多,参加,社会,实践,能让,假期,更,充实",
        audioToSpeak = "多参加社会实践能让假期更充实。"
    )
)
