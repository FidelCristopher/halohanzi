package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 245 - Stage 2: Pasokan, Menyediakan & Mengalirkan
 * Kosakata: 供应 (gōngyìng), 供给 (gōngjǐ), 输送 (shūsòng)
 */

val bab245Stage2Part1Exercises = listOf(
    Exercise(
        id = "u245_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春节期间超市蔬菜水果供应充足",
        targetPinyin = "Chūnjié qījiān chāoshì shūcài shuǐguǒ gōngyìng chōngzú",
        targetTranslation = "Selama Imlek, pasokan sayur dan buah di supermarket sangat mencukupi.",
        dialogueSpeakerText = "这座发电厂为附近城市供给电力",
        dialogueSpeakerPinyin = "Zhèzuò fādiànchǎng wèi fùjìn chéngshì gōngjǐ diànlì",
        dialogueBlankIsFirst = true,
        wordChips = listOf("水果:shuǐguǒ", "超市:chāoshì", "春节:Chūnjié", "蔬菜:shūcài", "期间:qījiān", "充足:chōngzú", "供应:gōngyìng"),
        correctAnswer = "春节,期间,超市,蔬菜,水果,供应,充足",
        audioToSpeak = "春节期间超市蔬菜水果供应充足。"
    ),
    Exercise(
        id = "u245_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "这座发电厂为附近城市供给电力",
        targetPinyin = "Zhèzuò fādiànchǎng wèi fùjìn chéngshì gōngjǐ diànlì",
        targetTranslation = "Pembangkit listrik ini menyediakan pasokan listrik untuk kota sekitar.",
        dialogueSpeakerText = "春节期间超市蔬菜水果供应充足",
        dialogueSpeakerPinyin = "Chūnjié qījiān chāoshì shūcài shuǐguǒ gōngyìng chōngzú",
        dialogueBlankIsFirst = false,
        wordChips = listOf("这座:Zhèzuò", "电力:diànlì", "发电厂:fādiànchǎng", "供给:gōngjǐ", "为:wèi", "附近:fùjìn", "城市:chéngshì"),
        correctAnswer = "这座,发电厂,为,附近,城市,供给,电力",
        audioToSpeak = "这座发电厂为附近城市供给电力。"
    ),
    Exercise(
        id = "u245_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春节期间超市蔬菜水果供应充足",
        targetPinyin = "Chūnjié qījiān chāoshì shūcài shuǐguǒ gōngyìng chōngzú",
        targetTranslation = "Selama Imlek, pasokan sayur dan buah di supermarket sangat mencukupi.",
        sentenceWithBlank = "____ 期间 超市 蔬菜 水果 供应 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春节:Chūnjié", "充足:chōngzú", "水果:shuǐguǒ", "超市:chāoshì"),
        correctAnswer = "春节,充足",
        audioToSpeak = "春节期间超市蔬菜水果供应充足。"
    ),
    Exercise(
        id = "u245_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "这座发电厂为附近城市供给电力",
        targetPinyin = "Zhèzuò fādiànchǎng wèi fùjìn chéngshì gōngjǐ diànlì",
        targetTranslation = "Pembangkit listrik ini menyediakan pasokan listrik untuk kota sekitar.",
        sentenceWithBlank = "____ 发电厂 为 附近 城市 供给 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("这座:Zhèzuò", "电力:diànlì", "发电厂:fādiànchǎng", "供给:gōngjǐ"),
        correctAnswer = "这座,电力",
        audioToSpeak = "这座发电厂为附近城市供给电力。"
    ),
    Exercise(
        id = "u245_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "供应",
        targetPinyin = "gōngyìng",
        targetTranslation = "memasok / persediaan",
        correctAnswer = "memasok / persediaan",
        audioToSpeak = "供应",
        pictureOptions = listOf(
            PictureOption("u245_s2_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u245_s2_p1_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u245_s2_p1_p1_1", "memasok / persediaan", "", R.drawable.art_work_materials, true),
            PictureOption("u245_s2_p1_p1_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u245_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "供给",
        targetPinyin = "gōngjǐ",
        targetTranslation = "menyediakan pasokan",
        correctAnswer = "menyediakan pasokan",
        audioToSpeak = "供给",
        pictureOptions = listOf(
            PictureOption("u245_s2_p1_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u245_s2_p1_p2_1", "menyediakan pasokan", "", R.drawable.art_two_friends, true),
            PictureOption("u245_s2_p1_p2_3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u245_s2_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u245_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仓库",
        targetPinyin = "cāngkù",
        targetTranslation = "gudang",
        correctAnswer = "gudang",
        audioToSpeak = "仓库",
        pictureOptions = listOf(
            PictureOption("u245_s2_p1_q3_pc1_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u245_s2_p1_q3_pc1_opt3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u245_s2_p1_q3_pc1_opt2", "gudang", "", R.drawable.art_work_clipboard, true),
            PictureOption("u245_s2_p1_q3_pc1_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u245_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "储存",
        targetPinyin = "chǔcún",
        targetTranslation = "menyimpan persediaan",
        correctAnswer = "menyimpan persediaan",
        audioToSpeak = "储存",
        pictureOptions = listOf(
            PictureOption("u245_s2_p1_q3_pc2_opt1", "menyimpan persediaan", "", R.drawable.art_work_materials, true),
            PictureOption("u245_s2_p1_q3_pc2_opt4", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u245_s2_p1_q3_pc2_opt2", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u245_s2_p1_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u245_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u245_s2_p1_q3_1", "供应", "gōngyìng", "memasok / persediaan"),
            MatchPairItem("u245_s2_p1_q3_2", "供给", "gōngjǐ", "menyediakan pasokan"),
            MatchPairItem("u245_s2_p1_q3_3", "仓库", "cāngkù", "gudang"),
            MatchPairItem("u245_s2_p1_q3_4", "储存", "chǔcún", "menyimpan persediaan")
        )
    ),
    Exercise(
        id = "u245_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memasok / persediaan",
        sentenceWithBlank = "供应 (________)",
        targetHanzi = "供应",
        targetPinyin = "gōngyìng",
        correctAnswer = "gongying",
        keyboardKeys = listOf("g", "o", "n", "y", "i", "a", "e", "u", "b", "d", "h", "j"),
        audioToSpeak = "供应"
    ),
    Exercise(
        id = "u245_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyediakan pasokan",
        sentenceWithBlank = "供给 (________)",
        targetHanzi = "供给",
        targetPinyin = "gōngjǐ",
        correctAnswer = "gongji",
        keyboardKeys = listOf("g", "o", "n", "j", "i", "a", "e", "u", "b", "d", "h", "l"),
        audioToSpeak = "供给"
    ),
    Exercise(
        id = "u245_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春节 期间 超市 蔬菜 水果 供应 充足",
        targetPinyin = "Chūnjié qījiān chāoshì shūcài shuǐguǒ gōngyìng chōngzú",
        targetTranslation = "Selama Imlek, pasokan sayur dan buah di supermarket sangat mencukupi.",
        options = listOf(
            "Selama Imlek, pasokan sayur dan buah di supermarket sangat mencukupi.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Selama Imlek, pasokan sayur dan buah di supermarket sangat mencukupi.",
        audioToSpeak = "春节期间超市蔬菜水果供应充足。"
    ),
    Exercise(
        id = "u245_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "这座 发电厂 为 附近 城市 供给 电力",
        targetPinyin = "Zhèzuò fādiànchǎng wèi fùjìn chéngshì gōngjǐ diànlì",
        targetTranslation = "Pembangkit listrik ini menyediakan pasokan listrik untuk kota sekitar.",
        options = listOf(
            "Pembangkit listrik ini menyediakan pasokan listrik untuk kota sekitar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pembangkit listrik ini menyediakan pasokan listrik untuk kota sekitar.",
        audioToSpeak = "这座发电厂为附近城市供给电力。"
    ),
    Exercise(
        id = "u245_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "春节 期间 超市 蔬菜 水果 供应 充足",
        targetPinyin = "Chūnjié qījiān chāoshì shūcài shuǐguǒ gōngyìng chōngzú",
        targetTranslation = "Selama Imlek, pasokan sayur dan buah di supermarket sangat mencukupi.",
        sentenceWithBlank = "Arti dari 「供应」 adalah ________.",
        options = listOf("menyimpan persediaan", "memasok", "menyimpan data", "gudang"),
        correctAnswer = "memasok",
        audioToSpeak = "春节期间超市蔬菜水果供应充足。"
    ),
    Exercise(
        id = "u245_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Selama Imlek, pasokan sayur dan buah di supermarket sangat mencukupi.",
        targetHanzi = "春节 期间 超市 蔬菜 水果 供应 充足",
        targetPinyin = "Chūnjié qījiān chāoshì shūcài shuǐguǒ gōngyìng chōngzú",
        wordChips = listOf("水果:shuǐguǒ", "超市:chāoshì", "春节:Chūnjié", "蔬菜:shūcài", "期间:qījiān", "充足:chōngzú", "供应:gōngyìng"),
        correctAnswer = "春节,期间,超市,蔬菜,水果,供应,充足",
        illustrationRes = 0,
        audioToSpeak = "春节期间超市蔬菜水果供应充足。"
    ),
    Exercise(
        id = "u245_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pembangkit listrik ini menyediakan pasokan listrik untuk kota sekitar.",
        targetHanzi = "这座 发电厂 为 附近 城市 供给 电力",
        targetPinyin = "Zhèzuò fādiànchǎng wèi fùjìn chéngshì gōngjǐ diànlì",
        wordChips = listOf("这座:Zhèzuò", "电力:diànlì", "发电厂:fādiànchǎng", "供给:gōngjǐ", "为:wèi", "附近:fùjìn", "城市:chéngshì"),
        correctAnswer = "这座,发电厂,为,附近,城市,供给,电力",
        audioToSpeak = "这座发电厂为附近城市供给电力。"
    )
)

val bab245Stage2Part2Exercises = listOf(
    Exercise(
        id = "u245_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "供给",
        targetPinyin = "gōngjǐ",
        targetTranslation = "menyediakan pasokan",
        correctAnswer = "menyediakan pasokan",
        audioToSpeak = "供给",
        pictureOptions = listOf(
            PictureOption("u245_s2_p2_p1_1", "menyediakan pasokan", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u245_s2_p2_p1_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u245_s2_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u245_s2_p2_p1_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u245_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "输送",
        targetPinyin = "shūsòng",
        targetTranslation = "menyalurkan / mengangkut",
        correctAnswer = "menyalurkan / mengangkut",
        audioToSpeak = "输送",
        pictureOptions = listOf(
            PictureOption("u245_s2_p2_p2_3", "uang", "", R.drawable.art_yuan_currency, false),
            PictureOption("u245_s2_p2_p2_1", "menyalurkan / mengangkut", "", R.drawable.art_etq_gift, true),
            PictureOption("u245_s2_p2_p2_2", "melukis", "", R.drawable.art_hobby_painting, false),
            PictureOption("u245_s2_p2_p2_4", "roti", "", R.drawable.art_food_bread, false)
        )
    ),
    Exercise(
        id = "u245_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "仓库",
        targetPinyin = "cāngkù",
        targetTranslation = "gudang",
        correctAnswer = "gudang",
        audioToSpeak = "仓库",
        pictureOptions = listOf(
            PictureOption("u245_s2_p2_q3_pc1_opt2", "gudang", "", R.drawable.art_work_clipboard, true),
            PictureOption("u245_s2_p2_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u245_s2_p2_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u245_s2_p2_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u245_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "储存",
        targetPinyin = "chǔcún",
        targetTranslation = "menyimpan persediaan",
        correctAnswer = "menyimpan persediaan",
        audioToSpeak = "储存",
        pictureOptions = listOf(
            PictureOption("u245_s2_p2_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u245_s2_p2_q3_pc2_opt2", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u245_s2_p2_q3_pc2_opt1", "menyimpan persediaan", "", R.drawable.art_work_materials, true),
            PictureOption("u245_s2_p2_q3_pc2_opt3", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u245_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u245_s2_p2_q3_1", "供给", "gōngjǐ", "menyediakan pasokan"),
            MatchPairItem("u245_s2_p2_q3_2", "输送", "shūsòng", "menyalurkan / mengangkut"),
            MatchPairItem("u245_s2_p2_q3_3", "仓库", "cāngkù", "gudang"),
            MatchPairItem("u245_s2_p2_q3_4", "储存", "chǔcún", "menyimpan persediaan")
        )
    ),
    Exercise(
        id = "u245_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyediakan pasokan",
        sentenceWithBlank = "供给 (________)",
        targetHanzi = "供给",
        targetPinyin = "gōngjǐ",
        correctAnswer = "gongji",
        keyboardKeys = listOf("g", "o", "n", "j", "i", "a", "e", "u", "b", "d", "h", "l"),
        audioToSpeak = "供给"
    ),
    Exercise(
        id = "u245_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menyalurkan / mengangkut",
        sentenceWithBlank = "输送 (________)",
        targetHanzi = "输送",
        targetPinyin = "shūsòng",
        correctAnswer = "shusong",
        keyboardKeys = listOf("s", "h", "u", "o", "n", "g", "a", "e", "i", "b", "d", "j"),
        audioToSpeak = "输送"
    ),
    Exercise(
        id = "u245_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "管道 把 清洁的 自来水 输送 到 每家 每户",
        targetPinyin = "Guǎndào bǎ qīngjiéde zìláishuǐ shūsòng dào měijiā měihù",
        targetTranslation = "Pipa menyalurkan air bersih ke setiap rumah tangga.",
        options = listOf(
            "Pipa menyalurkan air bersih ke setiap rumah tangga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pipa menyalurkan air bersih ke setiap rumah tangga.",
        audioToSpeak = "管道把清洁的自来水输送到每家每户。"
    ),
    Exercise(
        id = "u245_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "酒店 全天 供应 热水 和 免费 早餐",
        targetPinyin = "Jiǔdiàn quántiān gōngyìng rèshuǐ hé miǎnfèi zǎocān",
        targetTranslation = "Hotel menyediakan air panas sepanjang hari dan sarapan gratis.",
        options = listOf(
            "Hotel menyediakan air panas sepanjang hari dan sarapan gratis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hotel menyediakan air panas sepanjang hari dan sarapan gratis.",
        audioToSpeak = "酒店全天供应热水和免费早餐。"
    ),
    Exercise(
        id = "u245_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "管道 把 清洁的 自来水 输送 到 每家 每户",
        targetPinyin = "Guǎndào bǎ qīngjiéde zìláishuǐ shūsòng dào měijiā měihù",
        targetTranslation = "Pipa menyalurkan air bersih ke setiap rumah tangga.",
        sentenceWithBlank = "Arti dari 「供给」 adalah ________.",
        options = listOf("menyimpan persediaan", "menyediakan pasokan", "gudang", "menyimpan data"),
        correctAnswer = "menyediakan pasokan",
        audioToSpeak = "管道把清洁的自来水输送到每家每户。"
    ),
    Exercise(
        id = "u245_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pipa menyalurkan air bersih ke setiap rumah tangga.",
        targetHanzi = "管道 把 清洁的 自来水 输送 到 每家 每户",
        targetPinyin = "Guǎndào bǎ qīngjiéde zìláishuǐ shūsòng dào měijiā měihù",
        wordChips = listOf("每户:měihù", "到:dào", "清洁的:qīngjiéde", "输送:shūsòng", "管道:Guǎndào", "自来水:zìláishuǐ", "把:bǎ", "每家:měijiā"),
        correctAnswer = "管道,把,清洁的,自来水,输送,到,每家,每户",
        illustrationRes = 0,
        audioToSpeak = "管道把清洁的自来水输送到每家每户。"
    ),
    Exercise(
        id = "u245_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hotel menyediakan air panas sepanjang hari dan sarapan gratis.",
        targetHanzi = "酒店 全天 供应 热水 和 免费 早餐",
        targetPinyin = "Jiǔdiàn quántiān gōngyìng rèshuǐ hé miǎnfèi zǎocān",
        wordChips = listOf("全天:quántiān", "供应:gōngyìng", "早餐:zǎocān", "和:hé", "酒店:Jiǔdiàn", "免费:miǎnfèi", "热水:rèshuǐ"),
        correctAnswer = "酒店,全天,供应,热水,和,免费,早餐",
        audioToSpeak = "酒店全天供应热水和免费早餐。"
    )
)
