package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 240 - Stage 6: Simetris, Merah Muda & Menempel
 * Kosakata: 对称 (duìchèn), 粉 (fěn), 粘 (zhān)
 */

val bab240Stage6Part1Exercises = listOf(
    Exercise(
        id = "u240_s6_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "中国传统建筑非常讲究左右对称",
        targetPinyin = "Zhōngguó chuántǒng jiànzhù fēicháng jiǎngjiu zuǒyòu duìchèn",
        targetTranslation = "Arsitektur tradisional Tiongkok sangat mengutamakan simetri kiri-kanan.",
        dialogueSpeakerText = "春天公园里开满了粉红色的桃花",
        dialogueSpeakerPinyin = "Chūntiān gōngyuán lǐ kāimǎnle fěn hóngsè de táohuā",
        dialogueBlankIsFirst = true,
        wordChips = listOf("对称:duìchèn", "传统:chuántǒng", "左右:zuǒyòu", "讲究:jiǎngjiu", "建筑:jiànzhù", "中国:Zhōngguó", "非常:fēicháng"),
        correctAnswer = "中国,传统,建筑,非常,讲究,左右,对称",
        audioToSpeak = "中国传统建筑非常讲究左右对称。"
    ),
    Exercise(
        id = "u240_s6_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "春天公园里开满了粉红色的桃花",
        targetPinyin = "Chūntiān gōngyuán lǐ kāimǎnle fěn hóngsè de táohuā",
        targetTranslation = "Di musim semi taman dipenuhi bunga persik berwarna merah muda.",
        dialogueSpeakerText = "中国传统建筑非常讲究左右对称",
        dialogueSpeakerPinyin = "Zhōngguó chuántǒng jiànzhù fēicháng jiǎngjiu zuǒyòu duìchèn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("粉:fěn", "开满了:kāimǎnle", "里:lǐ", "的:de", "桃花:táohuā", "红色:hóngsè", "公园:gōngyuán", "春天:Chūntiān"),
        correctAnswer = "春天,公园,里,开满了,粉,红色,的,桃花",
        audioToSpeak = "春天公园里开满了粉红色的桃花。"
    ),
    Exercise(
        id = "u240_s6_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "中国传统建筑非常讲究左右对称",
        targetPinyin = "Zhōngguó chuántǒng jiànzhù fēicháng jiǎngjiu zuǒyòu duìchèn",
        targetTranslation = "Arsitektur tradisional Tiongkok sangat mengutamakan simetri kiri-kanan.",
        sentenceWithBlank = "____ 传统 建筑 非常 讲究 左右 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("中国:Zhōngguó", "对称:duìchèn", "传统:chuántǒng", "左右:zuǒyòu"),
        correctAnswer = "中国,对称",
        audioToSpeak = "中国传统建筑非常讲究左右对称。"
    ),
    Exercise(
        id = "u240_s6_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "春天公园里开满了粉红色的桃花",
        targetPinyin = "Chūntiān gōngyuán lǐ kāimǎnle fěn hóngsè de táohuā",
        targetTranslation = "Di musim semi taman dipenuhi bunga persik berwarna merah muda.",
        sentenceWithBlank = "____ 公园 里 开满了 粉 红色 的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("春天:Chūntiān", "桃花:táohuā", "粉:fěn", "开满了:kāimǎnle"),
        correctAnswer = "春天,桃花",
        audioToSpeak = "春天公园里开满了粉红色的桃花。"
    ),
    Exercise(
        id = "u240_s6_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "对称",
        targetPinyin = "duìchèn",
        targetTranslation = "simetris",
        correctAnswer = "simetris",
        audioToSpeak = "对称",
        pictureOptions = listOf(
            PictureOption("u240_s6_p1_p1_1", "simetris", "", R.drawable.art_eval_check_correct, true),
            PictureOption("u240_s6_p1_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u240_s6_p1_p1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u240_s6_p1_p1_2", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u240_s6_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "粉",
        targetPinyin = "fěn",
        targetTranslation = "bubuk / merah muda",
        correctAnswer = "bubuk / merah muda",
        audioToSpeak = "粉",
        pictureOptions = listOf(
            PictureOption("u240_s6_p1_p2_3", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u240_s6_p1_p2_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u240_s6_p1_p2_1", "bubuk / merah muda", "", R.drawable.art_hobby_painting, true),
            PictureOption("u240_s6_p1_p2_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u240_s6_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "畅销",
        targetPinyin = "chàngxiāo",
        targetTranslation = "laris manis",
        correctAnswer = "laris manis",
        audioToSpeak = "畅销",
        pictureOptions = listOf(
            PictureOption("u240_s6_p1_q3_pc1_opt3", "laris manis", "", R.drawable.art_food_cake, true),
            PictureOption("u240_s6_p1_q3_pc1_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u240_s6_p1_q3_pc1_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u240_s6_p1_q3_pc1_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u240_s6_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推销",
        targetPinyin = "tuīxiāo",
        targetTranslation = "mempromosikan / menjual",
        correctAnswer = "mempromosikan / menjual",
        audioToSpeak = "推销",
        pictureOptions = listOf(
            PictureOption("u240_s6_p1_q3_pc2_opt4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u240_s6_p1_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u240_s6_p1_q3_pc2_opt2", "mempromosikan / menjual", "", R.drawable.art_shop_mall, true),
            PictureOption("u240_s6_p1_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u240_s6_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u240_s6_p1_q3_1", "对称", "duìchèn", "simetris"),
            MatchPairItem("u240_s6_p1_q3_2", "粉", "fěn", "bubuk / merah muda"),
            MatchPairItem("u240_s6_p1_q3_3", "畅销", "chàngxiāo", "laris manis"),
            MatchPairItem("u240_s6_p1_q3_4", "推销", "tuīxiāo", "mempromosikan / menjual")
        )
    ),
    Exercise(
        id = "u240_s6_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "simetris",
        sentenceWithBlank = "对称 (________)",
        targetHanzi = "对称",
        targetPinyin = "duìchèn",
        correctAnswer = "duichen",
        keyboardKeys = listOf("d", "u", "i", "c", "h", "e", "n", "a", "o", "b", "g", "j"),
        audioToSpeak = "对称"
    ),
    Exercise(
        id = "u240_s6_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bubuk / merah muda",
        sentenceWithBlank = "粉 (________)",
        targetHanzi = "粉",
        targetPinyin = "fěn",
        correctAnswer = "fen",
        keyboardKeys = listOf("f", "e", "n", "a", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "粉"
    ),
    Exercise(
        id = "u240_s6_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "中国 传统 建筑 非常 讲究 左右 对称",
        targetPinyin = "Zhōngguó chuántǒng jiànzhù fēicháng jiǎngjiu zuǒyòu duìchèn",
        targetTranslation = "Arsitektur tradisional Tiongkok sangat mengutamakan simetri kiri-kanan.",
        options = listOf(
            "Arsitektur tradisional Tiongkok sangat mengutamakan simetri kiri-kanan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Arsitektur tradisional Tiongkok sangat mengutamakan simetri kiri-kanan.",
        audioToSpeak = "中国传统建筑非常讲究左右对称。"
    ),
    Exercise(
        id = "u240_s6_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "春天 公园 里 开满了 粉 红色 的 桃花",
        targetPinyin = "Chūntiān gōngyuán lǐ kāimǎnle fěn hóngsè de táohuā",
        targetTranslation = "Di musim semi taman dipenuhi bunga persik berwarna merah muda.",
        options = listOf(
            "Di musim semi taman dipenuhi bunga persik berwarna merah muda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di musim semi taman dipenuhi bunga persik berwarna merah muda.",
        audioToSpeak = "春天公园里开满了粉红色的桃花。"
    ),
    Exercise(
        id = "u240_s6_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "中国 传统 建筑 非常 讲究 左右 对称",
        targetPinyin = "Zhōngguó chuántǒng jiànzhù fēicháng jiǎngjiu zuǒyòu duìchèn",
        targetTranslation = "Arsitektur tradisional Tiongkok sangat mengutamakan simetri kiri-kanan.",
        sentenceWithBlank = "Arti dari 「对称」 adalah ________.",
        options = listOf("produk olahan", "laris manis", "mempromosikan", "simetris"),
        correctAnswer = "simetris",
        audioToSpeak = "中国传统建筑非常讲究左右对称。"
    ),
    Exercise(
        id = "u240_s6_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Arsitektur tradisional Tiongkok sangat mengutamakan simetri kiri-kanan.",
        targetHanzi = "中国 传统 建筑 非常 讲究 左右 对称",
        targetPinyin = "Zhōngguó chuántǒng jiànzhù fēicháng jiǎngjiu zuǒyòu duìchèn",
        wordChips = listOf("对称:duìchèn", "传统:chuántǒng", "左右:zuǒyòu", "讲究:jiǎngjiu", "建筑:jiànzhù", "中国:Zhōngguó", "非常:fēicháng"),
        correctAnswer = "中国,传统,建筑,非常,讲究,左右,对称",
        illustrationRes = 0,
        audioToSpeak = "中国传统建筑非常讲究左右对称。"
    ),
    Exercise(
        id = "u240_s6_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di musim semi taman dipenuhi bunga persik berwarna merah muda.",
        targetHanzi = "春天 公园 里 开满了 粉 红色 的 桃花",
        targetPinyin = "Chūntiān gōngyuán lǐ kāimǎnle fěn hóngsè de táohuā",
        wordChips = listOf("粉:fěn", "开满了:kāimǎnle", "里:lǐ", "的:de", "桃花:táohuā", "红色:hóngsè", "公园:gōngyuán", "春天:Chūntiān"),
        correctAnswer = "春天,公园,里,开满了,粉,红色,的,桃花",
        audioToSpeak = "春天公园里开满了粉红色的桃花。"
    )
)

val bab240Stage6Part2Exercises = listOf(
    Exercise(
        id = "u240_s6_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "粉",
        targetPinyin = "fěn",
        targetTranslation = "bubuk / merah muda",
        correctAnswer = "bubuk / merah muda",
        audioToSpeak = "粉",
        pictureOptions = listOf(
            PictureOption("u240_s6_p2_p1_1", "bubuk / merah muda", "", R.drawable.art_hobby_painting, true),
            PictureOption("u240_s6_p2_p1_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u240_s6_p2_p1_2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u240_s6_p2_p1_3", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u240_s6_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "粘",
        targetPinyin = "zhān",
        targetTranslation = "menempel / merekat",
        correctAnswer = "menempel / merekat",
        audioToSpeak = "粘",
        pictureOptions = listOf(
            PictureOption("u240_s6_p2_p2_2", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u240_s6_p2_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u240_s6_p2_p2_1", "menempel / merekat", "", R.drawable.art_shop_mall, true),
            PictureOption("u240_s6_p2_p2_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u240_s6_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "畅销",
        targetPinyin = "chàngxiāo",
        targetTranslation = "laris manis",
        correctAnswer = "laris manis",
        audioToSpeak = "畅销",
        pictureOptions = listOf(
            PictureOption("u240_s6_p2_q3_pc1_opt4", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u240_s6_p2_q3_pc1_opt1", "laris manis", "", R.drawable.art_food_cake, true),
            PictureOption("u240_s6_p2_q3_pc1_opt2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u240_s6_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u240_s6_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "推销",
        targetPinyin = "tuīxiāo",
        targetTranslation = "mempromosikan / menjual",
        correctAnswer = "mempromosikan / menjual",
        audioToSpeak = "推销",
        pictureOptions = listOf(
            PictureOption("u240_s6_p2_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u240_s6_p2_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u240_s6_p2_q3_pc2_opt1", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u240_s6_p2_q3_pc2_opt3", "mempromosikan / menjual", "", R.drawable.art_shop_mall, true)
        )
    ),
    Exercise(
        id = "u240_s6_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u240_s6_p2_q3_1", "粉", "fěn", "bubuk / merah muda"),
            MatchPairItem("u240_s6_p2_q3_2", "粘", "zhān", "menempel / merekat"),
            MatchPairItem("u240_s6_p2_q3_3", "畅销", "chàngxiāo", "laris manis"),
            MatchPairItem("u240_s6_p2_q3_4", "推销", "tuīxiāo", "mempromosikan / menjual")
        )
    ),
    Exercise(
        id = "u240_s6_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "bubuk / merah muda",
        sentenceWithBlank = "粉 (________)",
        targetHanzi = "粉",
        targetPinyin = "fěn",
        correctAnswer = "fen",
        keyboardKeys = listOf("f", "e", "n", "a", "i", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "粉"
    ),
    Exercise(
        id = "u240_s6_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "menempel / merekat",
        sentenceWithBlank = "粘 (________)",
        targetHanzi = "粘",
        targetPinyin = "zhān",
        correctAnswer = "zhan",
        keyboardKeys = listOf("z", "h", "a", "n", "e", "i", "o", "u", "b", "d", "g", "j"),
        audioToSpeak = "粘"
    ),
    Exercise(
        id = "u240_s6_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 用 胶水 把 这张 照片 粘在 本子上",
        targetPinyin = "Qǐng yòng jiāoshuǐ bǎ zhèzhāng zhàopiàn zhānzài běnzishàng",
        targetTranslation = "Tolong tempel foto ini di buku catatan dengan lem.",
        options = listOf(
            "Tolong tempel foto ini di buku catatan dengan lem.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong tempel foto ini di buku catatan dengan lem.",
        audioToSpeak = "请用胶水把这张照片粘在本子上。"
    ),
    Exercise(
        id = "u240_s6_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "蝴蝶 的 两只 翅膀 图案 完全 对称",
        targetPinyin = "Húdié de liǎngzhī chìbǎng tú'àn wánquán duìchèn",
        targetTranslation = "Pola kedua sayap kupu-kupu itu sepenuhnya simetris.",
        options = listOf(
            "Pola kedua sayap kupu-kupu itu sepenuhnya simetris.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pola kedua sayap kupu-kupu itu sepenuhnya simetris.",
        audioToSpeak = "蝴蝶的两只翅膀图案完全对称。"
    ),
    Exercise(
        id = "u240_s6_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "请 用 胶水 把 这张 照片 粘在 本子上",
        targetPinyin = "Qǐng yòng jiāoshuǐ bǎ zhèzhāng zhàopiàn zhānzài běnzishàng",
        targetTranslation = "Tolong tempel foto ini di buku catatan dengan lem.",
        sentenceWithBlank = "Arti dari 「粉」 adalah ________.",
        options = listOf("mempromosikan", "bubuk", "laris manis", "produk olahan"),
        correctAnswer = "bubuk",
        audioToSpeak = "请用胶水把这张照片粘在本子上。"
    ),
    Exercise(
        id = "u240_s6_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Tolong tempel foto ini di buku catatan dengan lem.",
        targetHanzi = "请 用 胶水 把 这张 照片 粘在 本子上",
        targetPinyin = "Qǐng yòng jiāoshuǐ bǎ zhèzhāng zhàopiàn zhānzài běnzishàng",
        wordChips = listOf("请:Qǐng", "粘在:zhānzài", "这张:zhèzhāng", "把:bǎ", "照片:zhàopiàn", "用:yòng", "本子上:běnzishàng", "胶水:jiāoshuǐ"),
        correctAnswer = "请,用,胶水,把,这张,照片,粘在,本子上",
        illustrationRes = 0,
        audioToSpeak = "请用胶水把这张照片粘在本子上。"
    ),
    Exercise(
        id = "u240_s6_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Pola kedua sayap kupu-kupu itu sepenuhnya simetris.",
        targetHanzi = "蝴蝶 的 两只 翅膀 图案 完全 对称",
        targetPinyin = "Húdié de liǎngzhī chìbǎng tú'àn wánquán duìchèn",
        wordChips = listOf("对称:duìchèn", "图案:tú'àn", "的:de", "翅膀:chìbǎng", "蝴蝶:Húdié", "两只:liǎngzhī", "完全:wánquán"),
        correctAnswer = "蝴蝶,的,两只,翅膀,图案,完全,对称",
        audioToSpeak = "蝴蝶的两只翅膀图案完全对称。"
    )
)
