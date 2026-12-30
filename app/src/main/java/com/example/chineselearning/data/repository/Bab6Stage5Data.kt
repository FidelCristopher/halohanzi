package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 6 - Stage 5: Anak-anak & Anggota Keluarga
 * Kosakata: 孩子 (háizi), 小朋友 (xiǎopéngyǒu), 口 (kǒu)
 */

val bab6Stage5Part1Exercises = listOf(
    Exercise(
        id = "u6_s5_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "你家有几口人",
        targetPinyin = "Nǐ jiā yǒu jǐ kǒurén",
        targetTranslation = "Keluargamu ada berapa orang?",
        dialogueSpeakerText = "好的，我来告诉你。",
        dialogueSpeakerPinyin = "Hǎo de, wǒ lái gàosu nǐ.",
        dialogueBlankIsFirst = true,
        wordChips = listOf("几:jǐ", "你:Nǐ", "口人:kǒurén", "有:yǒu", "家:jiā"),
        correctAnswer = "你,家,有,几,口人",
        audioToSpeak = "你家有几口人。"
    ),
    Exercise(
        id = "u6_s5_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "小朋友你真棒",
        targetPinyin = "Xiǎopéngyǒu nǐ zhēn bàng",
        targetTranslation = "Adik kecil, kamu hebat sekali.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("真:zhēn", "棒:bàng", "小朋友:Xiǎopéngyǒu", "你:nǐ"),
        correctAnswer = "小朋友,你,真,棒",
        audioToSpeak = "小朋友你真棒。"
    ),
    Exercise(
        id = "u6_s5_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "你家有几口人",
        targetPinyin = "Nǐ jiā yǒu jǐ kǒurén",
        targetTranslation = "Keluargamu ada berapa orang?",
        sentenceWithBlank = "____ 家 有 几 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("你:Nǐ", "口人:kǒurén", "几:jǐ", "有:yǒu"),
        correctAnswer = "你,口人",
        audioToSpeak = "你家有几口人。"
    ),
    Exercise(
        id = "u6_s5_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "小朋友你真棒",
        targetPinyin = "Xiǎopéngyǒu nǐ zhēn bàng",
        targetTranslation = "Adik kecil, kamu hebat sekali.",
        sentenceWithBlank = "____ 你 真 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("小朋友:Xiǎopéngyǒu", "棒:bàng", "真:zhēn", "你:nǐ"),
        correctAnswer = "小朋友,棒",
        audioToSpeak = "小朋友你真棒。"
    ),
    Exercise(
        id = "u6_s5_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "孩子",
        targetPinyin = "háizi",
        targetTranslation = "anak",
        correctAnswer = "anak",
        audioToSpeak = "孩子",
        pictureOptions = listOf(
            PictureOption("u6_s5_p1_p1_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u6_s5_p1_p1_2", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u6_s5_p1_p1_4", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u6_s5_p1_p1_1", "anak", "", R.drawable.art_child_boy, true)
        )
    ),
    Exercise(
        id = "u6_s5_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小朋友",
        targetPinyin = "xiǎopéngyǒu",
        targetTranslation = "anak kecil / adik kecil",
        correctAnswer = "anak kecil / adik kecil",
        audioToSpeak = "小朋友",
        pictureOptions = listOf(
            PictureOption("u6_s5_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u6_s5_p1_p2_1", "anak kecil / adik kecil", "", R.drawable.art_child_boy, true),
            PictureOption("u6_s5_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u6_s5_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u6_s5_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爸爸",
        targetPinyin = "bàba",
        targetTranslation = "ayah",
        correctAnswer = "ayah",
        audioToSpeak = "爸爸",
        pictureOptions = listOf(
            PictureOption("u6_s5_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u6_s5_p1_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u6_s5_p1_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u6_s5_p1_q3_pc1_opt3", "ayah", "", R.drawable.art_fam_father, true)
        )
    ),
    Exercise(
        id = "u6_s5_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妈妈",
        targetPinyin = "māma",
        targetTranslation = "ibu",
        correctAnswer = "ibu",
        audioToSpeak = "妈妈",
        pictureOptions = listOf(
            PictureOption("u6_s5_p1_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u6_s5_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u6_s5_p1_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u6_s5_p1_q3_pc2_opt2", "ibu", "", R.drawable.art_fam_grandmother, true)
        )
    ),
    Exercise(
        id = "u6_s5_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u6_s5_p1_q3_1", "孩子", "háizi", "anak"),
            MatchPairItem("u6_s5_p1_q3_2", "小朋友", "xiǎopéngyǒu", "anak kecil / adik kecil"),
            MatchPairItem("u6_s5_p1_q3_3", "爸爸", "bàba", "ayah"),
            MatchPairItem("u6_s5_p1_q3_4", "妈妈", "māma", "ibu")
        )
    ),
    Exercise(
        id = "u6_s5_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anak",
        sentenceWithBlank = "孩子 (________)",
        targetHanzi = "孩子",
        targetPinyin = "háizi",
        correctAnswer = "haizi",
        keyboardKeys = listOf("h", "a", "i", "z", "e", "o", "u", "b", "d", "g", "j", "l"),
        audioToSpeak = "孩子"
    ),
    Exercise(
        id = "u6_s5_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anak kecil / adik kecil",
        sentenceWithBlank = "小朋友 (________)",
        targetHanzi = "小朋友",
        targetPinyin = "xiǎopéngyǒu",
        correctAnswer = "xiaopengyou",
        keyboardKeys = listOf("x", "i", "a", "o", "p", "e", "n", "g", "y", "u", "b", "d"),
        audioToSpeak = "小朋友"
    ),
    Exercise(
        id = "u6_s5_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "你 家 有 几 口人",
        targetPinyin = "Nǐ jiā yǒu jǐ kǒurén",
        targetTranslation = "Keluargamu ada berapa orang?",
        options = listOf(
            "Keluargamu ada berapa orang?",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Keluargamu ada berapa orang?",
        audioToSpeak = "你家有几口人。"
    ),
    Exercise(
        id = "u6_s5_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "小朋友 你 真 棒",
        targetPinyin = "Xiǎopéngyǒu nǐ zhēn bàng",
        targetTranslation = "Adik kecil, kamu hebat sekali.",
        options = listOf(
            "Adik kecil, kamu hebat sekali.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Adik kecil, kamu hebat sekali.",
        audioToSpeak = "小朋友你真棒。"
    ),
    Exercise(
        id = "u6_s5_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "你 家 有 几 口人",
        targetPinyin = "Nǐ jiā yǒu jǐ kǒurén",
        targetTranslation = "Keluargamu ada berapa orang?",
        sentenceWithBlank = "Arti dari 「孩子」 adalah ________.",
        options = listOf("ibu", "anak", "kakak laki-laki", "ayah"),
        correctAnswer = "anak",
        audioToSpeak = "你家有几口人。"
    ),
    Exercise(
        id = "u6_s5_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keluargamu ada berapa orang?",
        targetHanzi = "你 家 有 几 口人",
        targetPinyin = "Nǐ jiā yǒu jǐ kǒurén",
        wordChips = listOf("几:jǐ", "你:Nǐ", "口人:kǒurén", "有:yǒu", "家:jiā"),
        correctAnswer = "你,家,有,几,口人",
        illustrationRes = 0,
        audioToSpeak = "你家有几口人。"
    ),
    Exercise(
        id = "u6_s5_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Adik kecil, kamu hebat sekali.",
        targetHanzi = "小朋友 你 真 棒",
        targetPinyin = "Xiǎopéngyǒu nǐ zhēn bàng",
        wordChips = listOf("真:zhēn", "棒:bàng", "小朋友:Xiǎopéngyǒu", "你:nǐ"),
        correctAnswer = "小朋友,你,真,棒",
        audioToSpeak = "小朋友你真棒。"
    )
)

val bab6Stage5Part2Exercises = listOf(
    Exercise(
        id = "u6_s5_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "小朋友",
        targetPinyin = "xiǎopéngyǒu",
        targetTranslation = "anak kecil / adik kecil",
        correctAnswer = "anak kecil / adik kecil",
        audioToSpeak = "小朋友",
        pictureOptions = listOf(
            PictureOption("u6_s5_p2_p1_1", "anak kecil / adik kecil", "", R.drawable.art_child_boy, true),
            PictureOption("u6_s5_p2_p1_4", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u6_s5_p2_p1_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u6_s5_p2_p1_3", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u6_s5_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "口",
        targetPinyin = "kǒu",
        targetTranslation = "orang (anggota keluarga)",
        correctAnswer = "orang (anggota keluarga)",
        audioToSpeak = "口",
        pictureOptions = listOf(
            PictureOption("u6_s5_p2_p2_2", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u6_s5_p2_p2_1", "orang (anggota keluarga)", "", R.drawable.art_person_single, true),
            PictureOption("u6_s5_p2_p2_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u6_s5_p2_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u6_s5_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爸爸",
        targetPinyin = "bàba",
        targetTranslation = "ayah",
        correctAnswer = "ayah",
        audioToSpeak = "爸爸",
        pictureOptions = listOf(
            PictureOption("u6_s5_p2_q3_pc1_opt2", "ayah", "", R.drawable.art_fam_father, true),
            PictureOption("u6_s5_p2_q3_pc1_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u6_s5_p2_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u6_s5_p2_q3_pc1_opt1", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u6_s5_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妈妈",
        targetPinyin = "māma",
        targetTranslation = "ibu",
        correctAnswer = "ibu",
        audioToSpeak = "妈妈",
        pictureOptions = listOf(
            PictureOption("u6_s5_p2_q3_pc2_opt2", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u6_s5_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u6_s5_p2_q3_pc2_opt1", "ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u6_s5_p2_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u6_s5_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u6_s5_p2_q3_1", "小朋友", "xiǎopéngyǒu", "anak kecil / adik kecil"),
            MatchPairItem("u6_s5_p2_q3_2", "口", "kǒu", "orang (anggota keluarga)"),
            MatchPairItem("u6_s5_p2_q3_3", "爸爸", "bàba", "ayah"),
            MatchPairItem("u6_s5_p2_q3_4", "妈妈", "māma", "ibu")
        )
    ),
    Exercise(
        id = "u6_s5_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anak kecil / adik kecil",
        sentenceWithBlank = "小朋友 (________)",
        targetHanzi = "小朋友",
        targetPinyin = "xiǎopéngyǒu",
        correctAnswer = "xiaopengyou",
        keyboardKeys = listOf("x", "i", "a", "o", "p", "e", "n", "g", "y", "u", "b", "d"),
        audioToSpeak = "小朋友"
    ),
    Exercise(
        id = "u6_s5_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "orang (anggota keluarga)",
        sentenceWithBlank = "口 (________)",
        targetHanzi = "口",
        targetPinyin = "kǒu",
        correctAnswer = "kou",
        keyboardKeys = listOf("k", "o", "u", "a", "e", "i", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "口"
    ),
    Exercise(
        id = "u6_s5_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我家 一共 有 四 口 人",
        targetPinyin = "Wǒjiā yígòng yǒu sì kǒu rén",
        targetTranslation = "Keluarga saya total terdiri dari empat orang.",
        options = listOf(
            "Keluarga saya total terdiri dari empat orang.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Keluarga saya total terdiri dari empat orang.",
        audioToSpeak = "我家一共有四口人。"
    ),
    Exercise(
        id = "u6_s5_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "公园 里有 很多 孩子 在 玩",
        targetPinyin = "Gōngyuán lǐyǒu hěnduō háizi zài wán",
        targetTranslation = "Di taman ada banyak anak-anak yang sedang bermain.",
        options = listOf(
            "Di taman ada banyak anak-anak yang sedang bermain.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Di taman ada banyak anak-anak yang sedang bermain.",
        audioToSpeak = "公园里有很多孩子在玩。"
    ),
    Exercise(
        id = "u6_s5_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我家 一共 有 四 口 人",
        targetPinyin = "Wǒjiā yígòng yǒu sì kǒu rén",
        targetTranslation = "Keluarga saya total terdiri dari empat orang.",
        sentenceWithBlank = "Arti dari 「小朋友」 adalah ________.",
        options = listOf("ibu", "kakak laki-laki", "anak kecil", "ayah"),
        correctAnswer = "anak kecil",
        audioToSpeak = "我家一共有四口人。"
    ),
    Exercise(
        id = "u6_s5_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Keluarga saya total terdiri dari empat orang.",
        targetHanzi = "我家 一共 有 四 口 人",
        targetPinyin = "Wǒjiā yígòng yǒu sì kǒu rén",
        wordChips = listOf("我家:Wǒjiā", "口:kǒu", "四:sì", "一共:yígòng", "人:rén", "有:yǒu"),
        correctAnswer = "我家,一共,有,四,口,人",
        illustrationRes = 0,
        audioToSpeak = "我家一共有四口人。"
    ),
    Exercise(
        id = "u6_s5_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Di taman ada banyak anak-anak yang sedang bermain.",
        targetHanzi = "公园 里有 很多 孩子 在 玩",
        targetPinyin = "Gōngyuán lǐyǒu hěnduō háizi zài wán",
        wordChips = listOf("孩子:háizi", "公园:Gōngyuán", "玩:wán", "里有:lǐyǒu", "在:zài", "很多:hěnduō"),
        correctAnswer = "公园,里有,很多,孩子,在,玩",
        audioToSpeak = "公园里有很多孩子在玩。"
    )
)
