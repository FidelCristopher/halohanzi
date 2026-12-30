package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 259 - Stage 4: Klub, Seluncur Es & Biliar
 * Kosakata: 俱乐部 (jùlèbù), 滑冰 (huábīng), 台球 (táiqiú)
 */

val bab259Stage4Part1Exercises = listOf(
    Exercise(
        id = "u259_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我加入了公司的羽毛球俱乐部每周打球",
        targetPinyin = "Wǒ jiārùle gōngsī de yǔmáoqiú jùlèbù měizhōu dǎqiú",
        targetTranslation = "Saya bergabung dengan klub bulu tangkis kantor dan main tiap minggu.",
        dialogueSpeakerText = "冬天我最喜欢和朋友去滑冰场滑冰",
        dialogueSpeakerPinyin = "Dōngtiān wǒzuì xǐhuan hé péngyou qù huábīngchǎng huábīng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("每周:měizhōu", "公司:gōngsī", "我:Wǒ", "俱乐部:jùlèbù", "加入了:jiārùle", "打球:dǎqiú", "的:de", "羽毛球:yǔmáoqiú"),
        correctAnswer = "我,加入了,公司,的,羽毛球,俱乐部,每周,打球",
        audioToSpeak = "我加入了公司的羽毛球俱乐部每周打球。"
    ),
    Exercise(
        id = "u259_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "冬天我最喜欢和朋友去滑冰场滑冰",
        targetPinyin = "Dōngtiān wǒzuì xǐhuan hé péngyou qù huábīngchǎng huábīng",
        targetTranslation = "Musim dingin saya paling suka bermain seluncur es bersama teman.",
        dialogueSpeakerText = "我加入了公司的羽毛球俱乐部每周打球",
        dialogueSpeakerPinyin = "Wǒ jiārùle gōngsī de yǔmáoqiú jùlèbù měizhōu dǎqiú",
        dialogueBlankIsFirst = false,
        wordChips = listOf("喜欢:xǐhuan", "朋友:péngyou", "滑冰场:huábīngchǎng", "我最:wǒzuì", "冬天:Dōngtiān", "滑冰:huábīng", "去:qù", "和:hé"),
        correctAnswer = "冬天,我最,喜欢,和,朋友,去,滑冰场,滑冰",
        audioToSpeak = "冬天我最喜欢和朋友去滑冰场滑冰。"
    ),
    Exercise(
        id = "u259_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我加入了公司的羽毛球俱乐部每周打球",
        targetPinyin = "Wǒ jiārùle gōngsī de yǔmáoqiú jùlèbù měizhōu dǎqiú",
        targetTranslation = "Saya bergabung dengan klub bulu tangkis kantor dan main tiap minggu.",
        sentenceWithBlank = "____ 加入了 公司 的 羽毛球 俱乐部 每周 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "打球:dǎqiú", "每周:měizhōu", "公司:gōngsī"),
        correctAnswer = "我,打球",
        audioToSpeak = "我加入了公司的羽毛球俱乐部每周打球。"
    ),
    Exercise(
        id = "u259_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "冬天我最喜欢和朋友去滑冰场滑冰",
        targetPinyin = "Dōngtiān wǒzuì xǐhuan hé péngyou qù huábīngchǎng huábīng",
        targetTranslation = "Musim dingin saya paling suka bermain seluncur es bersama teman.",
        sentenceWithBlank = "____ 我最 喜欢 和 朋友 去 滑冰场 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("冬天:Dōngtiān", "滑冰:huábīng", "喜欢:xǐhuan", "朋友:péngyou"),
        correctAnswer = "冬天,滑冰",
        audioToSpeak = "冬天我最喜欢和朋友去滑冰场滑冰。"
    ),
    Exercise(
        id = "u259_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "俱乐部",
        targetPinyin = "jùlèbù",
        targetTranslation = "klub / komunitas",
        correctAnswer = "klub / komunitas",
        audioToSpeak = "俱乐部",
        pictureOptions = listOf(
            PictureOption("u259_s4_p1_p1_1", "klub / komunitas", "", R.drawable.art_rel_neighbor, true),
            PictureOption("u259_s4_p1_p1_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u259_s4_p1_p1_3", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u259_s4_p1_p1_2", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u259_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "滑冰",
        targetPinyin = "huábīng",
        targetTranslation = "bermain seluncur es",
        correctAnswer = "bermain seluncur es",
        audioToSpeak = "滑冰",
        pictureOptions = listOf(
            PictureOption("u259_s4_p1_p2_1", "bermain seluncur es", "", R.drawable.art_sport_soccer, true),
            PictureOption("u259_s4_p1_p2_2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u259_s4_p1_p2_3", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u259_s4_p1_p2_4", "mantel", "", R.drawable.art_cloth_coat, false)
        )
    ),
    Exercise(
        id = "u259_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扮演",
        targetPinyin = "bànyǎn",
        targetTranslation = "memerankan tokoh",
        correctAnswer = "memerankan tokoh",
        audioToSpeak = "扮演",
        pictureOptions = listOf(
            PictureOption("u259_s4_p1_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u259_s4_p1_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u259_s4_p1_q3_pc1_opt3", "memerankan tokoh", "", R.drawable.art_shop_store, true),
            PictureOption("u259_s4_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u259_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主演",
        targetPinyin = "zhǔyǎn",
        targetTranslation = "pemeran utama / membintangi",
        correctAnswer = "pemeran utama / membintangi",
        audioToSpeak = "主演",
        pictureOptions = listOf(
            PictureOption("u259_s4_p1_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u259_s4_p1_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u259_s4_p1_q3_pc2_opt4", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u259_s4_p1_q3_pc2_opt2", "pemeran utama / membintangi", "", R.drawable.art_art_actor, true)
        )
    ),
    Exercise(
        id = "u259_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u259_s4_p1_q3_1", "俱乐部", "jùlèbù", "klub / komunitas"),
            MatchPairItem("u259_s4_p1_q3_2", "滑冰", "huábīng", "bermain seluncur es"),
            MatchPairItem("u259_s4_p1_q3_3", "扮演", "bànyǎn", "memerankan tokoh"),
            MatchPairItem("u259_s4_p1_q3_4", "主演", "zhǔyǎn", "pemeran utama / membintangi")
        )
    ),
    Exercise(
        id = "u259_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "klub / komunitas",
        sentenceWithBlank = "俱乐部 (________)",
        targetHanzi = "俱乐部",
        targetPinyin = "jùlèbù",
        correctAnswer = "julebu",
        keyboardKeys = listOf("j", "u", "l", "e", "b", "a", "i", "o", "d", "g", "h", "m"),
        audioToSpeak = "俱乐部"
    ),
    Exercise(
        id = "u259_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bermain seluncur es",
        sentenceWithBlank = "滑冰 (________)",
        targetHanzi = "滑冰",
        targetPinyin = "huábīng",
        correctAnswer = "huabing",
        keyboardKeys = listOf("h", "u", "a", "b", "i", "n", "g", "e", "o", "d", "j", "l"),
        audioToSpeak = "滑冰"
    ),
    Exercise(
        id = "u259_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 加入了 公司 的 羽毛球 俱乐部 每周 打球",
        targetPinyin = "Wǒ jiārùle gōngsī de yǔmáoqiú jùlèbù měizhōu dǎqiú",
        targetTranslation = "Saya bergabung dengan klub bulu tangkis kantor dan main tiap minggu.",
        options = listOf(
            "Saya bergabung dengan klub bulu tangkis kantor dan main tiap minggu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saya bergabung dengan klub bulu tangkis kantor dan main tiap minggu.",
        audioToSpeak = "我加入了公司的羽毛球俱乐部每周打球。"
    ),
    Exercise(
        id = "u259_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "冬天 我最 喜欢 和 朋友 去 滑冰场 滑冰",
        targetPinyin = "Dōngtiān wǒzuì xǐhuan hé péngyou qù huábīngchǎng huábīng",
        targetTranslation = "Musim dingin saya paling suka bermain seluncur es bersama teman.",
        options = listOf(
            "Musim dingin saya paling suka bermain seluncur es bersama teman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Musim dingin saya paling suka bermain seluncur es bersama teman.",
        audioToSpeak = "冬天我最喜欢和朋友去滑冰场滑冰。"
    ),
    Exercise(
        id = "u259_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 加入了 公司 的 羽毛球 俱乐部 每周 打球",
        targetPinyin = "Wǒ jiārùle gōngsī de yǔmáoqiú jùlèbù měizhōu dǎqiú",
        targetTranslation = "Saya bergabung dengan klub bulu tangkis kantor dan main tiap minggu.",
        sentenceWithBlank = "Saya bergabung dengan ________ bulu tangkis kantor dan main tiap minggu.",
        options = listOf("klub", "pemeran utama", "naik ke atas panggung", "memerankan tokoh"),
        correctAnswer = "klub",
        audioToSpeak = "我加入了公司的羽毛球俱乐部每周打球。"
    ),
    Exercise(
        id = "u259_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saya bergabung dengan klub bulu tangkis kantor dan main tiap minggu.",
        targetHanzi = "我 加入了 公司 的 羽毛球 俱乐部 每周 打球",
        targetPinyin = "Wǒ jiārùle gōngsī de yǔmáoqiú jùlèbù měizhōu dǎqiú",
        wordChips = listOf("每周:měizhōu", "公司:gōngsī", "我:Wǒ", "俱乐部:jùlèbù", "加入了:jiārùle", "打球:dǎqiú", "的:de", "羽毛球:yǔmáoqiú"),
        correctAnswer = "我,加入了,公司,的,羽毛球,俱乐部,每周,打球",
        illustrationRes = 0,
        audioToSpeak = "我加入了公司的羽毛球俱乐部每周打球。"
    ),
    Exercise(
        id = "u259_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Musim dingin saya paling suka bermain seluncur es bersama teman.",
        targetHanzi = "冬天 我最 喜欢 和 朋友 去 滑冰场 滑冰",
        targetPinyin = "Dōngtiān wǒzuì xǐhuan hé péngyou qù huábīngchǎng huábīng",
        wordChips = listOf("喜欢:xǐhuan", "朋友:péngyou", "滑冰场:huábīngchǎng", "我最:wǒzuì", "冬天:Dōngtiān", "滑冰:huábīng", "去:qù", "和:hé"),
        correctAnswer = "冬天,我最,喜欢,和,朋友,去,滑冰场,滑冰",
        audioToSpeak = "冬天我最喜欢和朋友去滑冰场滑冰。"
    )
)

val bab259Stage4Part2Exercises = listOf(
    Exercise(
        id = "u259_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "滑冰",
        targetPinyin = "huábīng",
        targetTranslation = "bermain seluncur es",
        correctAnswer = "bermain seluncur es",
        audioToSpeak = "滑冰",
        pictureOptions = listOf(
            PictureOption("u259_s4_p2_p1_4", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u259_s4_p2_p1_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u259_s4_p2_p1_3", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u259_s4_p2_p1_1", "bermain seluncur es", "", R.drawable.art_sport_soccer, true)
        )
    ),
    Exercise(
        id = "u259_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "台球",
        targetPinyin = "táiqiú",
        targetTranslation = "biliar",
        correctAnswer = "biliar",
        audioToSpeak = "台球",
        pictureOptions = listOf(
            PictureOption("u259_s4_p2_p2_3", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u259_s4_p2_p2_4", "roti", "", R.drawable.art_food_bread, false),
            PictureOption("u259_s4_p2_p2_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u259_s4_p2_p2_1", "biliar", "", R.drawable.art_sport_soccer, true)
        )
    ),
    Exercise(
        id = "u259_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "扮演",
        targetPinyin = "bànyǎn",
        targetTranslation = "memerankan tokoh",
        correctAnswer = "memerankan tokoh",
        audioToSpeak = "扮演",
        pictureOptions = listOf(
            PictureOption("u259_s4_p2_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u259_s4_p2_q3_pc1_opt4", "memerankan tokoh", "", R.drawable.art_shop_store, true),
            PictureOption("u259_s4_p2_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u259_s4_p2_q3_pc1_opt2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u259_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "主演",
        targetPinyin = "zhǔyǎn",
        targetTranslation = "pemeran utama / membintangi",
        correctAnswer = "pemeran utama / membintangi",
        audioToSpeak = "主演",
        pictureOptions = listOf(
            PictureOption("u259_s4_p2_q3_pc2_opt4", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u259_s4_p2_q3_pc2_opt1", "pemeran utama / membintangi", "", R.drawable.art_art_actor, true),
            PictureOption("u259_s4_p2_q3_pc2_opt2", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u259_s4_p2_q3_pc2_opt3", "mi", "", R.drawable.art_food_noodles, false)
        )
    ),
    Exercise(
        id = "u259_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u259_s4_p2_q3_1", "滑冰", "huábīng", "bermain seluncur es"),
            MatchPairItem("u259_s4_p2_q3_2", "台球", "táiqiú", "biliar"),
            MatchPairItem("u259_s4_p2_q3_3", "扮演", "bànyǎn", "memerankan tokoh"),
            MatchPairItem("u259_s4_p2_q3_4", "主演", "zhǔyǎn", "pemeran utama / membintangi")
        )
    ),
    Exercise(
        id = "u259_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bermain seluncur es",
        sentenceWithBlank = "滑冰 (________)",
        targetHanzi = "滑冰",
        targetPinyin = "huábīng",
        correctAnswer = "huabing",
        keyboardKeys = listOf("h", "u", "a", "b", "i", "n", "g", "e", "o", "d", "j", "l"),
        audioToSpeak = "滑冰"
    ),
    Exercise(
        id = "u259_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "biliar",
        sentenceWithBlank = "台球 (________)",
        targetHanzi = "台球",
        targetPinyin = "táiqiú",
        correctAnswer = "taiqiu",
        keyboardKeys = listOf("t", "a", "i", "q", "u", "e", "o", "b", "d", "g", "h", "j"),
        audioToSpeak = "台球"
    ),
    Exercise(
        id = "u259_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "下班后 我们 偶尔 去 附近 打 一会儿 台球",
        targetPinyin = "Xiàbānhòu wǒmen ǒu'ěr qù fùjìn dǎ yíhuìr táiqiú",
        targetTranslation = "Sepulang kerja kami sesekali bermain biliar sebentar di dekat sini.",
        options = listOf(
            "Sepulang kerja kami sesekali bermain biliar sebentar di dekat sini.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Sepulang kerja kami sesekali bermain biliar sebentar di dekat sini.",
        audioToSpeak = "下班后我们偶尔去附近打一会儿台球。"
    ),
    Exercise(
        id = "u259_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这个 读书 俱乐部 每月 都会 组织 线下 分享",
        targetPinyin = "Zhège dúshū jùlèbù měiyuè dōuhuì zǔzhī xiànxià fēnxiǎng",
        targetTranslation = "Klub buku ini setiap bulan mengadakan sesi berbagi tatap muka.",
        options = listOf(
            "Klub buku ini setiap bulan mengadakan sesi berbagi tatap muka.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Klub buku ini setiap bulan mengadakan sesi berbagi tatap muka.",
        audioToSpeak = "这个读书俱乐部每月都会组织线下分享。"
    ),
    Exercise(
        id = "u259_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "下班后 我们 偶尔 去 附近 打 一会儿 台球",
        targetPinyin = "Xiàbānhòu wǒmen ǒu'ěr qù fùjìn dǎ yíhuìr táiqiú",
        targetTranslation = "Sepulang kerja kami sesekali bermain biliar sebentar di dekat sini.",
        sentenceWithBlank = "Arti dari 「滑冰」 adalah ________.",
        options = listOf("memerankan tokoh", "naik ke atas panggung", "pemeran utama", "bermain seluncur es"),
        correctAnswer = "bermain seluncur es",
        audioToSpeak = "下班后我们偶尔去附近打一会儿台球。"
    ),
    Exercise(
        id = "u259_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Sepulang kerja kami sesekali bermain biliar sebentar di dekat sini.",
        targetHanzi = "下班后 我们 偶尔 去 附近 打 一会儿 台球",
        targetPinyin = "Xiàbānhòu wǒmen ǒu'ěr qù fùjìn dǎ yíhuìr táiqiú",
        wordChips = listOf("打:dǎ", "台球:táiqiú", "一会儿:yíhuìr", "下班后:Xiàbānhòu", "我们:wǒmen", "去:qù", "附近:fùjìn", "偶尔:ǒu'ěr"),
        correctAnswer = "下班后,我们,偶尔,去,附近,打,一会儿,台球",
        illustrationRes = 0,
        audioToSpeak = "下班后我们偶尔去附近打一会儿台球。"
    ),
    Exercise(
        id = "u259_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Klub buku ini setiap bulan mengadakan sesi berbagi tatap muka.",
        targetHanzi = "这个 读书 俱乐部 每月 都会 组织 线下 分享",
        targetPinyin = "Zhège dúshū jùlèbù měiyuè dōuhuì zǔzhī xiànxià fēnxiǎng",
        wordChips = listOf("都会:dōuhuì", "线下:xiànxià", "每月:měiyuè", "分享:fēnxiǎng", "俱乐部:jùlèbù", "组织:zǔzhī", "读书:dúshū", "这个:Zhège"),
        correctAnswer = "这个,读书,俱乐部,每月,都会,组织,线下,分享",
        audioToSpeak = "这个读书俱乐部每月都会组织线下分享。"
    )
)
