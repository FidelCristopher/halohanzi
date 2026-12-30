package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 260 - Stage 2: Dinasti, Orang Zaman Dulu & Arkeologi
 * Kosakata: 朝代 (cháodài), 古人 (gǔrén), 考古 (kǎogǔ)
 */

val bab260Stage2Part1Exercises = listOf(
    Exercise(
        id = "u260_s2_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "唐朝是中国历史上文化繁荣的朝代",
        targetPinyin = "Tángcháoshì Zhōngguó lìshǐ shàng wénhuà fánróng de cháodài",
        targetTranslation = "Dinasti Tang adalah dinasti dengan budaya yang sangat makmur dalam sejarah Tiongkok.",
        dialogueSpeakerText = "古人留下了许多充满智慧的成语故事",
        dialogueSpeakerPinyin = "Gǔrén liúxiàle xǔduō chōngmǎn zhìhuì de chéngyǔ gùshi",
        dialogueBlankIsFirst = true,
        wordChips = listOf("中国:Zhōngguó", "繁荣:fánróng", "朝代:cháodài", "历史:lìshǐ", "的:de", "文化:wénhuà", "上:shàng", "唐朝是:Tángcháoshì"),
        correctAnswer = "唐朝是,中国,历史,上,文化,繁荣,的,朝代",
        audioToSpeak = "唐朝是中国历史上文化繁荣的朝代。"
    ),
    Exercise(
        id = "u260_s2_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "古人留下了许多充满智慧的成语故事",
        targetPinyin = "Gǔrén liúxiàle xǔduō chōngmǎn zhìhuì de chéngyǔ gùshi",
        targetTranslation = "Orang zaman kuno mewariskan banyak kisah peribahasa penuh kebijaksanaan.",
        dialogueSpeakerText = "唐朝是中国历史上文化繁荣的朝代",
        dialogueSpeakerPinyin = "Tángcháoshì Zhōngguó lìshǐ shàng wénhuà fánróng de cháodài",
        dialogueBlankIsFirst = false,
        wordChips = listOf("留下了:liúxiàle", "故事:gùshi", "成语:chéngyǔ", "充满:chōngmǎn", "古人:Gǔrén", "的:de", "智慧:zhìhuì", "许多:xǔduō"),
        correctAnswer = "古人,留下了,许多,充满,智慧,的,成语,故事",
        audioToSpeak = "古人留下了许多充满智慧的成语故事。"
    ),
    Exercise(
        id = "u260_s2_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "唐朝是中国历史上文化繁荣的朝代",
        targetPinyin = "Tángcháoshì Zhōngguó lìshǐ shàng wénhuà fánróng de cháodài",
        targetTranslation = "Dinasti Tang adalah dinasti dengan budaya yang sangat makmur dalam sejarah Tiongkok.",
        sentenceWithBlank = "____ 中国 历史 上 文化 繁荣 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("唐朝是:Tángcháoshì", "朝代:cháodài", "中国:Zhōngguó", "繁荣:fánróng"),
        correctAnswer = "唐朝是,朝代",
        audioToSpeak = "唐朝是中国历史上文化繁荣的朝代。"
    ),
    Exercise(
        id = "u260_s2_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "古人留下了许多充满智慧的成语故事",
        targetPinyin = "Gǔrén liúxiàle xǔduō chōngmǎn zhìhuì de chéngyǔ gùshi",
        targetTranslation = "Orang zaman kuno mewariskan banyak kisah peribahasa penuh kebijaksanaan.",
        sentenceWithBlank = "____ 留下了 许多 充满 智慧 的 成语 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("古人:Gǔrén", "故事:gùshi", "留下了:liúxiàle", "成语:chéngyǔ"),
        correctAnswer = "古人,故事",
        audioToSpeak = "古人留下了许多充满智慧的成语故事。"
    ),
    Exercise(
        id = "u260_s2_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "朝代",
        targetPinyin = "cháodài",
        targetTranslation = "dinasti",
        correctAnswer = "dinasti",
        audioToSpeak = "朝代",
        pictureOptions = listOf(
            PictureOption("u260_s2_p1_p1_1", "dinasti", "", R.drawable.art_person_king, true),
            PictureOption("u260_s2_p1_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u260_s2_p1_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u260_s2_p1_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u260_s2_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古人",
        targetPinyin = "gǔrén",
        targetTranslation = "orang zaman kuno",
        correctAnswer = "orang zaman kuno",
        audioToSpeak = "古人",
        pictureOptions = listOf(
            PictureOption("u260_s2_p1_p2_2", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u260_s2_p1_p2_4", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u260_s2_p1_p2_1", "orang zaman kuno", "", R.drawable.art_person_single, true),
            PictureOption("u260_s2_p1_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u260_s2_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文明",
        targetPinyin = "wénmíng",
        targetTranslation = "peradaban / beradab",
        correctAnswer = "peradaban / beradab",
        audioToSpeak = "文明",
        pictureOptions = listOf(
            PictureOption("u260_s2_p1_q3_pc1_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u260_s2_p1_q3_pc1_opt3", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u260_s2_p1_q3_pc1_opt4", "hujan", "", R.drawable.art_weather_rain, false),
            PictureOption("u260_s2_p1_q3_pc1_opt2", "peradaban / beradab", "", R.drawable.art_work_clipboard, true)
        )
    ),
    Exercise(
        id = "u260_s2_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文物",
        targetPinyin = "wénwù",
        targetTranslation = "benda cagar budaya / artefak",
        correctAnswer = "benda cagar budaya / artefak",
        audioToSpeak = "文物",
        pictureOptions = listOf(
            PictureOption("u260_s2_p1_q3_pc2_opt4", "air", "", R.drawable.art_food_water, false),
            PictureOption("u260_s2_p1_q3_pc2_opt3", "benda cagar budaya / artefak", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u260_s2_p1_q3_pc2_opt1", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u260_s2_p1_q3_pc2_opt2", "bunga", "", R.drawable.art_nature_flower, false)
        )
    ),
    Exercise(
        id = "u260_s2_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u260_s2_p1_q3_1", "朝代", "cháodài", "dinasti"),
            MatchPairItem("u260_s2_p1_q3_2", "古人", "gǔrén", "orang zaman kuno"),
            MatchPairItem("u260_s2_p1_q3_3", "文明", "wénmíng", "peradaban / beradab"),
            MatchPairItem("u260_s2_p1_q3_4", "文物", "wénwù", "benda cagar budaya / artefak")
        )
    ),
    Exercise(
        id = "u260_s2_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "dinasti",
        sentenceWithBlank = "朝代 (________)",
        targetHanzi = "朝代",
        targetPinyin = "cháodài",
        correctAnswer = "chaodai",
        keyboardKeys = listOf("c", "h", "a", "o", "d", "i", "e", "u", "b", "g", "j", "l"),
        audioToSpeak = "朝代"
    ),
    Exercise(
        id = "u260_s2_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang zaman kuno",
        sentenceWithBlank = "古人 (________)",
        targetHanzi = "古人",
        targetPinyin = "gǔrén",
        correctAnswer = "guren",
        keyboardKeys = listOf("g", "u", "r", "e", "n", "a", "i", "o", "b", "d", "h", "j"),
        audioToSpeak = "古人"
    ),
    Exercise(
        id = "u260_s2_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "唐朝是 中国 历史 上 文化 繁荣 的 朝代",
        targetPinyin = "Tángcháoshì Zhōngguó lìshǐ shàng wénhuà fánróng de cháodài",
        targetTranslation = "Dinasti Tang adalah dinasti dengan budaya yang sangat makmur dalam sejarah Tiongkok.",
        options = listOf(
            "Dinasti Tang adalah dinasti dengan budaya yang sangat makmur dalam sejarah Tiongkok.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dinasti Tang adalah dinasti dengan budaya yang sangat makmur dalam sejarah Tiongkok.",
        audioToSpeak = "唐朝是中国历史上文化繁荣的朝代。"
    ),
    Exercise(
        id = "u260_s2_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "古人 留下了 许多 充满 智慧 的 成语 故事",
        targetPinyin = "Gǔrén liúxiàle xǔduō chōngmǎn zhìhuì de chéngyǔ gùshi",
        targetTranslation = "Orang zaman kuno mewariskan banyak kisah peribahasa penuh kebijaksanaan.",
        options = listOf(
            "Orang zaman kuno mewariskan banyak kisah peribahasa penuh kebijaksanaan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Orang zaman kuno mewariskan banyak kisah peribahasa penuh kebijaksanaan.",
        audioToSpeak = "古人留下了许多充满智慧的成语故事。"
    ),
    Exercise(
        id = "u260_s2_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "唐朝是 中国 历史 上 文化 繁荣 的 朝代",
        targetPinyin = "Tángcháoshì Zhōngguó lìshǐ shàng wénhuà fánróng de cháodài",
        targetTranslation = "Dinasti Tang adalah dinasti dengan budaya yang sangat makmur dalam sejarah Tiongkok.",
        sentenceWithBlank = "________ Tang adalah dinasti dengan budaya yang sangat makmur dalam sejarah Tiongkok.",
        options = listOf("peradaban", "benda cagar budaya", "dinasti", "situs bersejarah"),
        correctAnswer = "dinasti",
        audioToSpeak = "唐朝是中国历史上文化繁荣的朝代。"
    ),
    Exercise(
        id = "u260_s2_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Dinasti Tang adalah dinasti dengan budaya yang sangat makmur dalam sejarah Tiongkok.",
        targetHanzi = "唐朝是 中国 历史 上 文化 繁荣 的 朝代",
        targetPinyin = "Tángcháoshì Zhōngguó lìshǐ shàng wénhuà fánróng de cháodài",
        wordChips = listOf("中国:Zhōngguó", "繁荣:fánróng", "朝代:cháodài", "历史:lìshǐ", "的:de", "文化:wénhuà", "上:shàng", "唐朝是:Tángcháoshì"),
        correctAnswer = "唐朝是,中国,历史,上,文化,繁荣,的,朝代",
        illustrationRes = 0,
        audioToSpeak = "唐朝是中国历史上文化繁荣的朝代。"
    ),
    Exercise(
        id = "u260_s2_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Orang zaman kuno mewariskan banyak kisah peribahasa penuh kebijaksanaan.",
        targetHanzi = "古人 留下了 许多 充满 智慧 的 成语 故事",
        targetPinyin = "Gǔrén liúxiàle xǔduō chōngmǎn zhìhuì de chéngyǔ gùshi",
        wordChips = listOf("留下了:liúxiàle", "故事:gùshi", "成语:chéngyǔ", "充满:chōngmǎn", "古人:Gǔrén", "的:de", "智慧:zhìhuì", "许多:xǔduō"),
        correctAnswer = "古人,留下了,许多,充满,智慧,的,成语,故事",
        audioToSpeak = "古人留下了许多充满智慧的成语故事。"
    )
)

val bab260Stage2Part2Exercises = listOf(
    Exercise(
        id = "u260_s2_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古人",
        targetPinyin = "gǔrén",
        targetTranslation = "orang zaman kuno",
        correctAnswer = "orang zaman kuno",
        audioToSpeak = "古人",
        pictureOptions = listOf(
            PictureOption("u260_s2_p2_p1_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u260_s2_p2_p1_3", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u260_s2_p2_p1_1", "orang zaman kuno", "", R.drawable.art_person_single, true),
            PictureOption("u260_s2_p2_p1_2", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u260_s2_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "考古",
        targetPinyin = "kǎogǔ",
        targetTranslation = "arkeologi",
        correctAnswer = "arkeologi",
        audioToSpeak = "考古",
        pictureOptions = listOf(
            PictureOption("u260_s2_p2_p2_4", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u260_s2_p2_p2_3", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u260_s2_p2_p2_2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u260_s2_p2_p2_1", "arkeologi", "", R.drawable.art_edu_exam_test, true)
        )
    ),
    Exercise(
        id = "u260_s2_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文明",
        targetPinyin = "wénmíng",
        targetTranslation = "peradaban / beradab",
        correctAnswer = "peradaban / beradab",
        audioToSpeak = "文明",
        pictureOptions = listOf(
            PictureOption("u260_s2_p2_q3_pc1_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u260_s2_p2_q3_pc1_opt3", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u260_s2_p2_q3_pc1_opt2", "peradaban / beradab", "", R.drawable.art_work_clipboard, true),
            PictureOption("u260_s2_p2_q3_pc1_opt4", "salju", "", R.drawable.art_weather_snow, false)
        )
    ),
    Exercise(
        id = "u260_s2_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "文物",
        targetPinyin = "wénwù",
        targetTranslation = "benda cagar budaya / artefak",
        correctAnswer = "benda cagar budaya / artefak",
        audioToSpeak = "文物",
        pictureOptions = listOf(
            PictureOption("u260_s2_p2_q3_pc2_opt2", "benda cagar budaya / artefak", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u260_s2_p2_q3_pc2_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u260_s2_p2_q3_pc2_opt3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u260_s2_p2_q3_pc2_opt4", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u260_s2_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u260_s2_p2_q3_1", "古人", "gǔrén", "orang zaman kuno"),
            MatchPairItem("u260_s2_p2_q3_2", "考古", "kǎogǔ", "arkeologi"),
            MatchPairItem("u260_s2_p2_q3_3", "文明", "wénmíng", "peradaban / beradab"),
            MatchPairItem("u260_s2_p2_q3_4", "文物", "wénwù", "benda cagar budaya / artefak")
        )
    ),
    Exercise(
        id = "u260_s2_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang zaman kuno",
        sentenceWithBlank = "古人 (________)",
        targetHanzi = "古人",
        targetPinyin = "gǔrén",
        correctAnswer = "guren",
        keyboardKeys = listOf("g", "u", "r", "e", "n", "a", "i", "o", "b", "d", "h", "j"),
        audioToSpeak = "古人"
    ),
    Exercise(
        id = "u260_s2_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "arkeologi",
        sentenceWithBlank = "考古 (________)",
        targetHanzi = "考古",
        targetPinyin = "kǎogǔ",
        correctAnswer = "kaogu",
        keyboardKeys = listOf("k", "a", "o", "g", "u", "e", "i", "b", "d", "h", "j", "l"),
        audioToSpeak = "考古"
    ),
    Exercise(
        id = "u260_s2_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "考古 队员 在 山谷 里 发现了 一座 古墓",
        targetPinyin = "Kǎogǔ duìyuán zài shāngǔ lǐ fāxiànle yízuò gǔmù",
        targetTranslation = "Tim arkeologi menemukan sebuah makam kuno di lembah.",
        options = listOf(
            "Tim arkeologi menemukan sebuah makam kuno di lembah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tim arkeologi menemukan sebuah makam kuno di lembah.",
        audioToSpeak = "考古队员在山谷里发现了一座古墓。"
    ),
    Exercise(
        id = "u260_s2_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他对 中国 各个 朝代 的 历史 了如指掌",
        targetPinyin = "Tāduì Zhōngguó gègè cháodài de lìshǐ liǎorúzhǐzhǎng",
        targetTranslation = "Dia sangat hafal sejarah setiap dinasti di Tiongkok.",
        options = listOf(
            "Dia sangat hafal sejarah setiap dinasti di Tiongkok.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Dia sangat hafal sejarah setiap dinasti di Tiongkok.",
        audioToSpeak = "他对中国各个朝代的历史了如指掌。"
    ),
    Exercise(
        id = "u260_s2_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "考古 队员 在 山谷 里 发现了 一座 古墓",
        targetPinyin = "Kǎogǔ duìyuán zài shāngǔ lǐ fāxiànle yízuò gǔmù",
        targetTranslation = "Tim arkeologi menemukan sebuah makam kuno di lembah.",
        sentenceWithBlank = "Arti dari 「古人」 adalah ________.",
        options = listOf("peradaban", "situs bersejarah", "benda cagar budaya", "orang zaman kuno"),
        correctAnswer = "orang zaman kuno",
        audioToSpeak = "考古队员在山谷里发现了一座古墓。"
    ),
    Exercise(
        id = "u260_s2_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tim arkeologi menemukan sebuah makam kuno di lembah.",
        targetHanzi = "考古 队员 在 山谷 里 发现了 一座 古墓",
        targetPinyin = "Kǎogǔ duìyuán zài shāngǔ lǐ fāxiànle yízuò gǔmù",
        wordChips = listOf("考古:Kǎogǔ", "里:lǐ", "在:zài", "一座:yízuò", "发现了:fāxiànle", "队员:duìyuán", "山谷:shāngǔ", "古墓:gǔmù"),
        correctAnswer = "考古,队员,在,山谷,里,发现了,一座,古墓",
        illustrationRes = 0,
        audioToSpeak = "考古队员在山谷里发现了一座古墓。"
    ),
    Exercise(
        id = "u260_s2_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Dia sangat hafal sejarah setiap dinasti di Tiongkok.",
        targetHanzi = "他对 中国 各个 朝代 的 历史 了如指掌",
        targetPinyin = "Tāduì Zhōngguó gègè cháodài de lìshǐ liǎorúzhǐzhǎng",
        wordChips = listOf("他对:Tāduì", "朝代:cháodài", "各个:gègè", "的:de", "中国:Zhōngguó", "历史:lìshǐ", "了如指掌:liǎorúzhǐzhǎng"),
        correctAnswer = "他对,中国,各个,朝代,的,历史,了如指掌",
        audioToSpeak = "他对中国各个朝代的历史了如指掌。"
    )
)
