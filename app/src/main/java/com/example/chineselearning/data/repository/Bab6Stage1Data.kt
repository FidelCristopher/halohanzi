package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 6 - Stage 1: Ayah & Ibu
 * Kosakata: 爸爸 (bàba), 妈妈 (māma)
 */

val bab6Stage1Part1Exercises = listOf(
    Exercise(
        id = "u6_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我爸爸是医生",
        targetPinyin = "Wǒ bàba shì yīshēng",
        targetTranslation = "Ayah saya adalah dokter.",
        dialogueSpeakerText = "很高兴认识你！",
        dialogueSpeakerPinyin = "Hěn gāoxìng rènshi nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("爸爸:bàba", "是:shì", "我:Wǒ", "医生:yīshēng"),
        correctAnswer = "我,爸爸,是,医生",
        audioToSpeak = "我爸爸是医生。"
    ),
    Exercise(
        id = "u6_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "妈妈做饭很好吃",
        targetPinyin = "Māma zuòfàn hěn hǎochī",
        targetTranslation = "Masakan ibu sangat enak.",
        dialogueSpeakerText = "请问，你想吃点什么？",
        dialogueSpeakerPinyin = "Qǐngwèn, nǐ xiǎng chī diǎn shénme?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("很:hěn", "做饭:zuòfàn", "好吃:hǎochī", "妈妈:Māma"),
        correctAnswer = "妈妈,做饭,很,好吃",
        audioToSpeak = "妈妈做饭很好吃。"
    ),
    Exercise(
        id = "u6_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我爸爸是医生",
        targetPinyin = "Wǒ bàba shì yīshēng",
        targetTranslation = "Ayah saya adalah dokter.",
        sentenceWithBlank = "____ 爸爸 是 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我:Wǒ", "医生:yīshēng", "爸爸:bàba", "是:shì"),
        correctAnswer = "我,医生",
        audioToSpeak = "我爸爸是医生。"
    ),
    Exercise(
        id = "u6_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "妈妈做饭很好吃",
        targetPinyin = "Māma zuòfàn hěn hǎochī",
        targetTranslation = "Masakan ibu sangat enak.",
        sentenceWithBlank = "____ 做饭 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("妈妈:Māma", "好吃:hǎochī", "很:hěn", "做饭:zuòfàn"),
        correctAnswer = "妈妈,好吃",
        audioToSpeak = "妈妈做饭很好吃。"
    ),
    Exercise(
        id = "u6_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爸爸",
        targetPinyin = "bàba",
        targetTranslation = "ayah",
        correctAnswer = "ayah",
        audioToSpeak = "爸爸",
        pictureOptions = listOf(
            PictureOption("u6_s1_p1_p1_2", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u6_s1_p1_p1_4", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u6_s1_p1_p1_3", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u6_s1_p1_p1_1", "ayah", "", R.drawable.art_fam_father, true)
        )
    ),
    Exercise(
        id = "u6_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妈妈",
        targetPinyin = "māma",
        targetTranslation = "ibu",
        correctAnswer = "ibu",
        audioToSpeak = "妈妈",
        pictureOptions = listOf(
            PictureOption("u6_s1_p1_p2_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u6_s1_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u6_s1_p1_p2_3", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u6_s1_p1_p2_1", "ibu", "", R.drawable.art_fam_grandmother, true)
        )
    ),
    Exercise(
        id = "u6_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哥哥",
        targetPinyin = "gēge",
        targetTranslation = "kakak laki-laki",
        correctAnswer = "kakak laki-laki",
        audioToSpeak = "哥哥",
        pictureOptions = listOf(
            PictureOption("u6_s1_p1_q3_pc1_opt2", "kakak laki-laki", "", R.drawable.art_child_boy, true),
            PictureOption("u6_s1_p1_q3_pc1_opt4", "rumah", "", R.drawable.art_fam_home, false),
            PictureOption("u6_s1_p1_q3_pc1_opt1", "hotel", "", R.drawable.art_tour_hotel, false),
            PictureOption("u6_s1_p1_q3_pc1_opt3", "uang", "", R.drawable.art_yuan_currency, false)
        )
    ),
    Exercise(
        id = "u6_s1_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姐姐",
        targetPinyin = "jiějie",
        targetTranslation = "kakak perempuan",
        correctAnswer = "kakak perempuan",
        audioToSpeak = "姐姐",
        pictureOptions = listOf(
            PictureOption("u6_s1_p1_q3_pc2_opt1", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u6_s1_p1_q3_pc2_opt2", "kakak perempuan", "", R.drawable.art_child_girl, true),
            PictureOption("u6_s1_p1_q3_pc2_opt4", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u6_s1_p1_q3_pc2_opt3", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u6_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u6_s1_p1_q3_1", "爸爸", "bàba", "ayah"),
            MatchPairItem("u6_s1_p1_q3_2", "妈妈", "māma", "ibu"),
            MatchPairItem("u6_s1_p1_q3_3", "哥哥", "gēge", "kakak laki-laki"),
            MatchPairItem("u6_s1_p1_q3_4", "姐姐", "jiějie", "kakak perempuan")
        )
    ),
    Exercise(
        id = "u6_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ayah",
        sentenceWithBlank = "爸爸 (________)",
        targetHanzi = "爸爸",
        targetPinyin = "bàba",
        correctAnswer = "baba",
        keyboardKeys = listOf("b", "a", "e", "i", "o", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "爸爸"
    ),
    Exercise(
        id = "u6_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ibu",
        sentenceWithBlank = "妈妈 (________)",
        targetHanzi = "妈妈",
        targetPinyin = "māma",
        correctAnswer = "mama",
        keyboardKeys = listOf("m", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "妈妈"
    ),
    Exercise(
        id = "u6_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我 爸爸 是 医生",
        targetPinyin = "Wǒ bàba shì yīshēng",
        targetTranslation = "Ayah saya adalah dokter.",
        options = listOf(
            "Ayah saya adalah dokter.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ayah saya adalah dokter.",
        audioToSpeak = "我爸爸是医生。"
    ),
    Exercise(
        id = "u6_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "妈妈 做饭 很 好吃",
        targetPinyin = "Māma zuòfàn hěn hǎochī",
        targetTranslation = "Masakan ibu sangat enak.",
        options = listOf(
            "Masakan ibu sangat enak.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Masakan ibu sangat enak.",
        audioToSpeak = "妈妈做饭很好吃。"
    ),
    Exercise(
        id = "u6_s1_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "我 爸爸 是 医生",
        targetPinyin = "Wǒ bàba shì yīshēng",
        targetTranslation = "Ayah saya adalah dokter.",
        sentenceWithBlank = "________ saya adalah dokter.",
        options = listOf("ibu", "kakak laki-laki", "ayah", "kakak perempuan"),
        correctAnswer = "ayah",
        audioToSpeak = "我爸爸是医生。"
    ),
    Exercise(
        id = "u6_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Ayah saya adalah dokter.",
        targetHanzi = "我 爸爸 是 医生",
        targetPinyin = "Wǒ bàba shì yīshēng",
        wordChips = listOf("爸爸:bàba", "是:shì", "我:Wǒ", "医生:yīshēng"),
        correctAnswer = "我,爸爸,是,医生",
        illustrationRes = 0,
        audioToSpeak = "我爸爸是医生。"
    ),
    Exercise(
        id = "u6_s1_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Masakan ibu sangat enak.",
        targetHanzi = "妈妈 做饭 很 好吃",
        targetPinyin = "Māma zuòfàn hěn hǎochī",
        wordChips = listOf("很:hěn", "做饭:zuòfàn", "好吃:hǎochī", "妈妈:Māma"),
        correctAnswer = "妈妈,做饭,很,好吃",
        audioToSpeak = "妈妈做饭很好吃。"
    )
)

val bab6Stage1Part2Exercises = listOf(
    Exercise(
        id = "u6_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爸爸",
        targetPinyin = "bàba",
        targetTranslation = "ayah",
        correctAnswer = "ayah",
        audioToSpeak = "爸爸",
        pictureOptions = listOf(
            PictureOption("u6_s1_p2_p1_1", "ayah", "", R.drawable.art_fam_father, true),
            PictureOption("u6_s1_p2_p1_2", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u6_s1_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u6_s1_p2_p1_4", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u6_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妈妈",
        targetPinyin = "māma",
        targetTranslation = "ibu",
        correctAnswer = "ibu",
        audioToSpeak = "妈妈",
        pictureOptions = listOf(
            PictureOption("u6_s1_p2_p2_4", "rok", "", R.drawable.art_cloth_skirt, false),
            PictureOption("u6_s1_p2_p2_1", "ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u6_s1_p2_p2_2", "taksi", "", R.drawable.art_trans_taxi, false),
            PictureOption("u6_s1_p2_p2_3", "pensil", "", R.drawable.art_edu_pen_pencil, false)
        )
    ),
    Exercise(
        id = "u6_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "哥哥",
        targetPinyin = "gēge",
        targetTranslation = "kakak laki-laki",
        correctAnswer = "kakak laki-laki",
        audioToSpeak = "哥哥",
        pictureOptions = listOf(
            PictureOption("u6_s1_p2_q3_pc1_opt4", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u6_s1_p2_q3_pc1_opt3", "kakak laki-laki", "", R.drawable.art_child_boy, true),
            PictureOption("u6_s1_p2_q3_pc1_opt1", "bandara", "", R.drawable.art_tour_airport, false),
            PictureOption("u6_s1_p2_q3_pc1_opt2", "hujan", "", R.drawable.art_weather_rain, false)
        )
    ),
    Exercise(
        id = "u6_s1_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "姐姐",
        targetPinyin = "jiějie",
        targetTranslation = "kakak perempuan",
        correctAnswer = "kakak perempuan",
        audioToSpeak = "姐姐",
        pictureOptions = listOf(
            PictureOption("u6_s1_p2_q3_pc2_opt1", "pensil", "", R.drawable.art_edu_pen_pencil, false),
            PictureOption("u6_s1_p2_q3_pc2_opt4", "dokter", "", R.drawable.art_person_dokter, false),
            PictureOption("u6_s1_p2_q3_pc2_opt3", "salju", "", R.drawable.art_weather_snow, false),
            PictureOption("u6_s1_p2_q3_pc2_opt2", "kakak perempuan", "", R.drawable.art_child_girl, true)
        )
    ),
    Exercise(
        id = "u6_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u6_s1_p2_q3_1", "爸爸", "bàba", "ayah"),
            MatchPairItem("u6_s1_p2_q3_2", "妈妈", "māma", "ibu"),
            MatchPairItem("u6_s1_p2_q3_3", "哥哥", "gēge", "kakak laki-laki"),
            MatchPairItem("u6_s1_p2_q3_4", "姐姐", "jiějie", "kakak perempuan")
        )
    ),
    Exercise(
        id = "u6_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ayah",
        sentenceWithBlank = "爸爸 (________)",
        targetHanzi = "爸爸",
        targetPinyin = "bàba",
        correctAnswer = "baba",
        keyboardKeys = listOf("b", "a", "e", "i", "o", "u", "d", "g", "h", "j", "l", "m"),
        audioToSpeak = "爸爸"
    ),
    Exercise(
        id = "u6_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "ibu",
        sentenceWithBlank = "妈妈 (________)",
        targetHanzi = "妈妈",
        targetPinyin = "māma",
        correctAnswer = "mama",
        keyboardKeys = listOf("m", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "妈妈"
    ),
    Exercise(
        id = "u6_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "周末 我陪 爸爸 妈妈 去 公园",
        targetPinyin = "Zhōumò wǒpéi bàba māma qù gōngyuán",
        targetTranslation = "Akhir pekan saya menemani ayah dan ibu ke taman.",
        options = listOf(
            "Akhir pekan saya menemani ayah dan ibu ke taman.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Akhir pekan saya menemani ayah dan ibu ke taman.",
        audioToSpeak = "周末我陪爸爸妈妈去公园。"
    ),
    Exercise(
        id = "u6_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爸爸 妈妈 每天 都很 关心 我",
        targetPinyin = "Bàba māma měitiān dōuhěn guānxīn wǒ",
        targetTranslation = "Ayah dan ibu setiap hari sangat peduli pada saya.",
        options = listOf(
            "Ayah dan ibu setiap hari sangat peduli pada saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Ayah dan ibu setiap hari sangat peduli pada saya.",
        audioToSpeak = "爸爸妈妈每天都很关心我。"
    ),
    Exercise(
        id = "u6_s1_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "周末 我陪 爸爸 妈妈 去 公园",
        targetPinyin = "Zhōumò wǒpéi bàba māma qù gōngyuán",
        targetTranslation = "Akhir pekan saya menemani ayah dan ibu ke taman.",
        sentenceWithBlank = "Akhir pekan saya menemani ________ dan ibu ke taman.",
        options = listOf("ibu", "kakak laki-laki", "kakak perempuan", "ayah"),
        correctAnswer = "ayah",
        audioToSpeak = "周末我陪爸爸妈妈去公园。"
    ),
    Exercise(
        id = "u6_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Akhir pekan saya menemani ayah dan ibu ke taman.",
        targetHanzi = "周末 我陪 爸爸 妈妈 去 公园",
        targetPinyin = "Zhōumò wǒpéi bàba māma qù gōngyuán",
        wordChips = listOf("公园:gōngyuán", "去:qù", "爸爸:bàba", "妈妈:māma", "周末:Zhōumò", "我陪:wǒpéi"),
        correctAnswer = "周末,我陪,爸爸,妈妈,去,公园",
        illustrationRes = 0,
        audioToSpeak = "周末我陪爸爸妈妈去公园。"
    ),
    Exercise(
        id = "u6_s1_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Ayah dan ibu setiap hari sangat peduli pada saya.",
        targetHanzi = "爸爸 妈妈 每天 都很 关心 我",
        targetPinyin = "Bàba māma měitiān dōuhěn guānxīn wǒ",
        wordChips = listOf("都很:dōuhěn", "关心:guānxīn", "我:wǒ", "妈妈:māma", "每天:měitiān", "爸爸:Bàba"),
        correctAnswer = "爸爸,妈妈,每天,都很,关心,我",
        audioToSpeak = "爸爸妈妈每天都很关心我。"
    )
)
