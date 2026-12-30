package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 263 - Stage 1: Klasik, Istana & Warisan Budaya
 * Kosakata: 古典 (gǔdiǎn), 宫 (gōng), 遗产 (yíchǎn)
 */

val bab263Stage1Part1Exercises = listOf(
    Exercise(
        id = "u263_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "周末我喜欢在家泡杯茶听古典音乐",
        targetPinyin = "Zhōumò wǒ xǐhuan zàijiā pàobēichá tīng gǔdiǎn yīnyuè",
        targetTranslation = "Akhir pekan saya suka menyeduh teh dan mendengarkan musik klasik di rumah.",
        dialogueSpeakerText = "长城是全人类共同珍视的世界文化遗产",
        dialogueSpeakerPinyin = "Chángchéngshì quánrénlèi gòngtóng zhēnshì de shìjiè wénhuà yíchǎn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("我:wǒ", "古典:gǔdiǎn", "音乐:yīnyuè", "喜欢:xǐhuan", "听:tīng", "在家:zàijiā", "周末:Zhōumò", "泡杯茶:pàobēichá"),
        correctAnswer = "周末,我,喜欢,在家,泡杯茶,听,古典,音乐",
        audioToSpeak = "周末我喜欢在家泡杯茶听古典音乐。"
    ),
    Exercise(
        id = "u263_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "长城是全人类共同珍视的世界文化遗产",
        targetPinyin = "Chángchéngshì quánrénlèi gòngtóng zhēnshì de shìjiè wénhuà yíchǎn",
        targetTranslation = "Tembok Besar adalah warisan budaya dunia yang dijaga seluruh umat manusia.",
        dialogueSpeakerText = "周末我喜欢在家泡杯茶听古典音乐",
        dialogueSpeakerPinyin = "Zhōumò wǒ xǐhuan zàijiā pàobēichá tīng gǔdiǎn yīnyuè",
        dialogueBlankIsFirst = false,
        wordChips = listOf("世界:shìjiè", "文化:wénhuà", "全人类:quánrénlèi", "的:de", "珍视:zhēnshì", "长城是:Chángchéngshì", "遗产:yíchǎn", "共同:gòngtóng"),
        correctAnswer = "长城是,全人类,共同,珍视,的,世界,文化,遗产",
        audioToSpeak = "长城是全人类共同珍视的世界文化遗产。"
    ),
    Exercise(
        id = "u263_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "周末我喜欢在家泡杯茶听古典音乐",
        targetPinyin = "Zhōumò wǒ xǐhuan zàijiā pàobēichá tīng gǔdiǎn yīnyuè",
        targetTranslation = "Akhir pekan saya suka menyeduh teh dan mendengarkan musik klasik di rumah.",
        sentenceWithBlank = "____ 我 喜欢 在家 泡杯茶 听 古典 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("周末:Zhōumò", "音乐:yīnyuè", "我:wǒ", "古典:gǔdiǎn"),
        correctAnswer = "周末,音乐",
        audioToSpeak = "周末我喜欢在家泡杯茶听古典音乐。"
    ),
    Exercise(
        id = "u263_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "长城是全人类共同珍视的世界文化遗产",
        targetPinyin = "Chángchéngshì quánrénlèi gòngtóng zhēnshì de shìjiè wénhuà yíchǎn",
        targetTranslation = "Tembok Besar adalah warisan budaya dunia yang dijaga seluruh umat manusia.",
        sentenceWithBlank = "____ 全人类 共同 珍视 的 世界 文化 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("长城是:Chángchéngshì", "遗产:yíchǎn", "世界:shìjiè", "文化:wénhuà"),
        correctAnswer = "长城是,遗产",
        audioToSpeak = "长城是全人类共同珍视的世界文化遗产。"
    ),
    Exercise(
        id = "u263_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古典",
        targetPinyin = "gǔdiǎn",
        targetTranslation = "klasik",
        correctAnswer = "klasik",
        audioToSpeak = "古典",
        pictureOptions = listOf(
            PictureOption("u263_s1_p1_p1_2", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u263_s1_p1_p1_3", "cerah", "", R.drawable.art_weather_sunny, false),
            PictureOption("u263_s1_p1_p1_4", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u263_s1_p1_p1_1", "klasik", "", R.drawable.art_cul_hongbao, true)
        )
    ),
    Exercise(
        id = "u263_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宫",
        targetPinyin = "gōng",
        targetTranslation = "istana",
        correctAnswer = "istana",
        audioToSpeak = "宫",
        pictureOptions = listOf(
            PictureOption("u263_s1_p1_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u263_s1_p1_p2_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u263_s1_p1_p2_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u263_s1_p1_p2_1", "istana", "", R.drawable.art_person_king, true)
        )
    ),
    Exercise(
        id = "u263_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遗产",
        targetPinyin = "yíchǎn",
        targetTranslation = "warisan budaya",
        correctAnswer = "warisan budaya",
        audioToSpeak = "遗产",
        pictureOptions = listOf(
            PictureOption("u263_s1_p1_q3_pc1_opt1", "cangkir", "", R.drawable.art_food_cup, false),
            PictureOption("u263_s1_p1_q3_pc1_opt4", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u263_s1_p1_q3_pc1_opt2", "warisan budaya", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u263_s1_p1_q3_pc1_opt3", "burung", "", R.drawable.art_nature_bird, false)
        )
    ),
    Exercise(
        id = "u263_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出游",
        targetPinyin = "chūyóu",
        targetTranslation = "bepergian wisata",
        correctAnswer = "bepergian wisata",
        audioToSpeak = "出游",
        pictureOptions = listOf(
            PictureOption("u263_s1_p1_q3_pc2_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u263_s1_p1_q3_pc2_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u263_s1_p1_q3_pc2_opt1", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u263_s1_p1_q3_pc2_opt2", "bepergian wisata", "", R.drawable.art_tour_travel, true)
        )
    ),
    Exercise(
        id = "u263_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u263_s1_p1_q3_1", "古典", "gǔdiǎn", "klasik"),
            MatchPairItem("u263_s1_p1_q3_2", "宫", "gōng", "istana"),
            MatchPairItem("u263_s1_p1_q3_3", "遗产", "yíchǎn", "warisan budaya"),
            MatchPairItem("u263_s1_p1_q3_4", "出游", "chūyóu", "bepergian wisata")
        )
    ),
    Exercise(
        id = "u263_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "klasik",
        sentenceWithBlank = "古典 (________)",
        targetHanzi = "古典",
        targetPinyin = "gǔdiǎn",
        correctAnswer = "gudian",
        keyboardKeys = listOf("g", "u", "d", "i", "a", "n", "e", "o", "b", "h", "j", "l"),
        audioToSpeak = "古典"
    ),
    Exercise(
        id = "u263_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "istana",
        sentenceWithBlank = "宫 (________)",
        targetHanzi = "宫",
        targetPinyin = "gōng",
        correctAnswer = "gong",
        keyboardKeys = listOf("g", "o", "n", "a", "e", "i", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "宫"
    ),
    Exercise(
        id = "u263_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我 喜欢 在家 泡杯茶 听 古典 音乐",
        targetPinyin = "Zhōumò wǒ xǐhuan zàijiā pàobēichá tīng gǔdiǎn yīnyuè",
        targetTranslation = "Akhir pekan saya suka menyeduh teh dan mendengarkan musik klasik di rumah.",
        options = listOf(
            "Akhir pekan saya suka menyeduh teh dan mendengarkan musik klasik di rumah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan saya suka menyeduh teh dan mendengarkan musik klasik di rumah.",
        audioToSpeak = "周末我喜欢在家泡杯茶听古典音乐。"
    ),
    Exercise(
        id = "u263_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "长城是 全人类 共同 珍视 的 世界 文化 遗产",
        targetPinyin = "Chángchéngshì quánrénlèi gòngtóng zhēnshì de shìjiè wénhuà yíchǎn",
        targetTranslation = "Tembok Besar adalah warisan budaya dunia yang dijaga seluruh umat manusia.",
        options = listOf(
            "Tembok Besar adalah warisan budaya dunia yang dijaga seluruh umat manusia.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tembok Besar adalah warisan budaya dunia yang dijaga seluruh umat manusia.",
        audioToSpeak = "长城是全人类共同珍视的世界文化遗产。"
    ),
    Exercise(
        id = "u263_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 我 喜欢 在家 泡杯茶 听 古典 音乐",
        targetPinyin = "Zhōumò wǒ xǐhuan zàijiā pàobēichá tīng gǔdiǎn yīnyuè",
        targetTranslation = "Akhir pekan saya suka menyeduh teh dan mendengarkan musik klasik di rumah.",
        sentenceWithBlank = "Akhir pekan saya suka menyeduh teh dan mendengarkan musik ________ di rumah.",
        options = listOf("bepergian wisata", "istana", "klasik", "warisan budaya"),
        correctAnswer = "klasik",
        audioToSpeak = "周末我喜欢在家泡杯茶听古典音乐。"
    ),
    Exercise(
        id = "u263_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan saya suka menyeduh teh dan mendengarkan musik klasik di rumah.",
        targetHanzi = "周末 我 喜欢 在家 泡杯茶 听 古典 音乐",
        targetPinyin = "Zhōumò wǒ xǐhuan zàijiā pàobēichá tīng gǔdiǎn yīnyuè",
        wordChips = listOf("我:wǒ", "古典:gǔdiǎn", "音乐:yīnyuè", "喜欢:xǐhuan", "听:tīng", "在家:zàijiā", "周末:Zhōumò", "泡杯茶:pàobēichá"),
        correctAnswer = "周末,我,喜欢,在家,泡杯茶,听,古典,音乐",
        illustrationRes = 0,
        audioToSpeak = "周末我喜欢在家泡杯茶听古典音乐。"
    ),
    Exercise(
        id = "u263_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tembok Besar adalah warisan budaya dunia yang dijaga seluruh umat manusia.",
        targetHanzi = "长城是 全人类 共同 珍视 的 世界 文化 遗产",
        targetPinyin = "Chángchéngshì quánrénlèi gòngtóng zhēnshì de shìjiè wénhuà yíchǎn",
        wordChips = listOf("世界:shìjiè", "文化:wénhuà", "全人类:quánrénlèi", "的:de", "珍视:zhēnshì", "长城是:Chángchéngshì", "遗产:yíchǎn", "共同:gòngtóng"),
        correctAnswer = "长城是,全人类,共同,珍视,的,世界,文化,遗产",
        audioToSpeak = "长城是全人类共同珍视的世界文化遗产。"
    )
)

val bab263Stage1Part2Exercises = listOf(
    Exercise(
        id = "u263_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "宫",
        targetPinyin = "gōng",
        targetTranslation = "istana",
        correctAnswer = "istana",
        audioToSpeak = "宫",
        pictureOptions = listOf(
            PictureOption("u263_s1_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u263_s1_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u263_s1_p2_p1_1", "istana", "", R.drawable.art_person_king, true),
            PictureOption("u263_s1_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u263_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "遗产",
        targetPinyin = "yíchǎn",
        targetTranslation = "warisan budaya",
        correctAnswer = "warisan budaya",
        audioToSpeak = "遗产",
        pictureOptions = listOf(
            PictureOption("u263_s1_p2_p2_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u263_s1_p2_p2_4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u263_s1_p2_p2_2", "mi", "", R.drawable.art_food_noodles, false),
            PictureOption("u263_s1_p2_p2_1", "warisan budaya", "", R.drawable.art_cul_hongbao, true)
        )
    ),
    Exercise(
        id = "u263_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "古典",
        targetPinyin = "gǔdiǎn",
        targetTranslation = "klasik",
        correctAnswer = "klasik",
        audioToSpeak = "古典",
        pictureOptions = listOf(
            PictureOption("u263_s1_p2_q3_pc1_opt1", "klasik", "", R.drawable.art_cul_hongbao, true),
            PictureOption("u263_s1_p2_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u263_s1_p2_q3_pc1_opt3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u263_s1_p2_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u263_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "出游",
        targetPinyin = "chūyóu",
        targetTranslation = "bepergian wisata",
        correctAnswer = "bepergian wisata",
        audioToSpeak = "出游",
        pictureOptions = listOf(
            PictureOption("u263_s1_p2_q3_pc2_opt4", "bepergian wisata", "", R.drawable.art_tour_travel, true),
            PictureOption("u263_s1_p2_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u263_s1_p2_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u263_s1_p2_q3_pc2_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u263_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u263_s1_p2_q3_1", "宫", "gōng", "istana"),
            MatchPairItem("u263_s1_p2_q3_2", "遗产", "yíchǎn", "warisan budaya"),
            MatchPairItem("u263_s1_p2_q3_3", "古典", "gǔdiǎn", "klasik"),
            MatchPairItem("u263_s1_p2_q3_4", "出游", "chūyóu", "bepergian wisata")
        )
    ),
    Exercise(
        id = "u263_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "istana",
        sentenceWithBlank = "宫 (________)",
        targetHanzi = "宫",
        targetPinyin = "gōng",
        correctAnswer = "gong",
        keyboardKeys = listOf("g", "o", "n", "a", "e", "i", "u", "b", "d", "h", "j", "l"),
        audioToSpeak = "宫"
    ),
    Exercise(
        id = "u263_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "warisan budaya",
        sentenceWithBlank = "遗产 (________)",
        targetHanzi = "遗产",
        targetPinyin = "yíchǎn",
        correctAnswer = "yichan",
        keyboardKeys = listOf("y", "i", "c", "h", "a", "n", "e", "o", "u", "b", "d", "g"),
        audioToSpeak = "遗产"
    ),
    Exercise(
        id = "u263_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "去 北京 旅游 一定要 参观 宏伟的 故 宫",
        targetPinyin = "Qù Běijīng lǚyóu yídìngyào cānguān hóngwěide Gù gōng",
        targetTranslation = "Berwisata ke Beijing wajib mengunjungi Istana Terlarang yang megah.",
        options = listOf(
            "Berwisata ke Beijing wajib mengunjungi Istana Terlarang yang megah.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Berwisata ke Beijing wajib mengunjungi Istana Terlarang yang megah.",
        audioToSpeak = "去北京旅游一定要参观宏伟的故宫。"
    ),
    Exercise(
        id = "u263_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "苏州 园林 充满了 浓厚的 古典 建筑 韵味",
        targetPinyin = "Sūzhōu yuánlín chōngmǎnle nónghòude gǔdiǎn jiànzhù yùnwèi",
        targetTranslation = "Taman Suzhou penuh dengan pesona arsitektur klasik.",
        options = listOf(
            "Taman Suzhou penuh dengan pesona arsitektur klasik.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Taman Suzhou penuh dengan pesona arsitektur klasik.",
        audioToSpeak = "苏州园林充满了浓厚的古典建筑韵味。"
    ),
    Exercise(
        id = "u263_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "去 北京 旅游 一定要 参观 宏伟的 故 宫",
        targetPinyin = "Qù Běijīng lǚyóu yídìngyào cānguān hóngwěide Gù gōng",
        targetTranslation = "Berwisata ke Beijing wajib mengunjungi Istana Terlarang yang megah.",
        sentenceWithBlank = "Berwisata ke Beijing wajib mengunjungi ________ Terlarang yang megah.",
        options = listOf("klasik", "warisan budaya", "istana", "bepergian wisata"),
        correctAnswer = "istana",
        audioToSpeak = "去北京旅游一定要参观宏伟的故宫。"
    ),
    Exercise(
        id = "u263_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Berwisata ke Beijing wajib mengunjungi Istana Terlarang yang megah.",
        targetHanzi = "去 北京 旅游 一定要 参观 宏伟的 故 宫",
        targetPinyin = "Qù Běijīng lǚyóu yídìngyào cānguān hóngwěide Gù gōng",
        wordChips = listOf("北京:Běijīng", "去:Qù", "一定要:yídìngyào", "故:Gù", "参观:cānguān", "宏伟的:hóngwěide", "旅游:lǚyóu", "宫:gōng"),
        correctAnswer = "去,北京,旅游,一定要,参观,宏伟的,故,宫",
        illustrationRes = 0,
        audioToSpeak = "去北京旅游一定要参观宏伟的故宫。"
    ),
    Exercise(
        id = "u263_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Taman Suzhou penuh dengan pesona arsitektur klasik.",
        targetHanzi = "苏州 园林 充满了 浓厚的 古典 建筑 韵味",
        targetPinyin = "Sūzhōu yuánlín chōngmǎnle nónghòude gǔdiǎn jiànzhù yùnwèi",
        wordChips = listOf("苏州:Sūzhōu", "园林:yuánlín", "韵味:yùnwèi", "建筑:jiànzhù", "浓厚的:nónghòude", "古典:gǔdiǎn", "充满了:chōngmǎnle"),
        correctAnswer = "苏州,园林,充满了,浓厚的,古典,建筑,韵味",
        audioToSpeak = "苏州园林充满了浓厚的古典建筑韵味。"
    )
)
