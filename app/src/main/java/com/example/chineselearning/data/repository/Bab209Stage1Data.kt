package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.Exercise
import com.example.chineselearning.data.model.ExerciseType
import com.example.chineselearning.data.model.MatchPairItem
import com.example.chineselearning.data.model.PictureOption

val bab209Stage1Part1Exercises = listOf(
    Exercise(
        id = "u209_s1_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "近年来生物医药行业发展迅速",
        targetPinyin = "Jìn nián lái shēngwù yīyào hángyè fāzhǎn xùnsù",
        targetTranslation = "Beberapa tahun ini industri biofarmasi berkembang pesat.",
        dialogueSpeakerText = "祝你早日康复重新回到球场",
        dialogueSpeakerPinyin = "Zhù nǐ zǎorì kāngfù chóngxīn huídào qiúchǎng",
        dialogueBlankIsFirst = true,
        wordChips = listOf("生物:shēngwù", "迅速:xùnsù", "近:Jìn", "行业:hángyè", "年:nián", "发展:fāzhǎn", "来:lái", "医药:yīyào"),
        correctAnswer = "近,年,来,生物,医药,行业,发展,迅速",
        audioToSpeak = "近年来生物医药行业发展迅速"
    ),
    Exercise(
        id = "u209_s1_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "祝你早日康复重新回到球场",
        targetPinyin = "Zhù nǐ zǎorì kāngfù chóngxīn huídào qiúchǎng",
        targetTranslation = "Semoga kamu lekas pulih dan kembali ke lapangan.",
        dialogueSpeakerText = "近年来生物医药行业发展迅速",
        dialogueSpeakerPinyin = "Jìn nián lái shēngwù yīyào hángyè fāzhǎn xùnsù",
        dialogueBlankIsFirst = false,
        wordChips = listOf("回到:huídào", "重新:chóngxīn", "球场:qiúchǎng", "早日:zǎorì", "祝:Zhù", "康复:kāngfù", "你:nǐ"),
        correctAnswer = "祝,你,早日,康复,重新,回到,球场",
        audioToSpeak = "祝你早日康复重新回到球场"
    ),
    Exercise(
        id = "u209_s1_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "近年来生物医药行业发展迅速",
        targetPinyin = "Jìn nián lái shēngwù yīyào hángyè fāzhǎn xùnsù",
        targetTranslation = "Beberapa tahun ini industri biofarmasi berkembang pesat.",
        sentenceWithBlank = "____ 年 来 生物 医药 行业 发展 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("近:Jìn", "迅速:xùnsù", "生物:shēngwù", "行业:hángyè"),
        correctAnswer = "近,迅速",
        audioToSpeak = "近年来生物医药行业发展迅速"
    ),
    Exercise(
        id = "u209_s1_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "祝你早日康复重新回到球场",
        targetPinyin = "Zhù nǐ zǎorì kāngfù chóngxīn huídào qiúchǎng",
        targetTranslation = "Semoga kamu lekas pulih dan kembali ke lapangan.",
        sentenceWithBlank = "____ 你 早日 康复 重新 回到 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("祝:Zhù", "球场:qiúchǎng", "回到:huídào", "重新:chóngxīn"),
        correctAnswer = "祝,球场",
        audioToSpeak = "祝你早日康复重新回到球场"
    ),
    Exercise(
        id = "u209_s1_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "医药",
        targetPinyin = "yīyào",
        targetTranslation = "medis dan farmasi",
        correctAnswer = "medis dan farmasi",
        audioToSpeak = "医药",
        pictureOptions = listOf(
            PictureOption("u209_s1_p1_opt1_3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u209_s1_p1_opt1_2", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u209_s1_p1_opt1_4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u209_s1_p1_opt1_1", "medis dan farmasi", "", R.drawable.art_med_pharmacy, true)
        )
    ),

    Exercise(
        id = "u209_s1_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "康复",
        targetPinyin = "kāngfù",
        targetTranslation = "pulih / sembuh total",
        correctAnswer = "pulih / sembuh total",
        audioToSpeak = "康复",
        pictureOptions = listOf(
            PictureOption("u209_s1_p1_opt2_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u209_s1_p1_opt2_2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u209_s1_p1_opt2_3", "air", "", R.drawable.art_food_water, false),
            PictureOption("u209_s1_p1_opt2_1", "pulih / sembuh total", "", R.drawable.art_med_bed_rest, true)
        )
    ),

    Exercise(
        id = "u209_s1_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原理",
        targetPinyin = "yuánlǐ",
        targetTranslation = "prinsip / cara kerja",
        correctAnswer = "prinsip / cara kerja",
        audioToSpeak = "原理",
        pictureOptions = listOf(
            PictureOption("u209_s1_p1_q3_pc1_opt2", "prinsip / cara kerja", "", R.drawable.art_edu_study, true),
            PictureOption("u209_s1_p1_q3_pc1_opt4", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u209_s1_p1_q3_pc1_opt3", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u209_s1_p1_q3_pc1_opt1", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u209_s1_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u209_s1_p1_m3_1", "医药", "yīyào", "medis dan farmasi"),
            MatchPairItem("u209_s1_p1_m3_2", "康复", "kāngfù", "pulih / sembuh total"),
            MatchPairItem("u209_s1_p1_m3_3", "原理", "yuánlǐ", "prinsip / cara kerja")
        )
    ),

    Exercise(
        id = "u209_s1_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "medis dan farmasi",
        sentenceWithBlank = "医药 (________)",
        targetHanzi = "医药",
        targetPinyin = "yīyào",
        correctAnswer = "yiyao",
        keyboardKeys = listOf("y", "i", "a", "o", "e", "u", "n", "g", "h", "s", "t", "l"),
        audioToSpeak = "医药"
    ),

    Exercise(
        id = "u209_s1_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pulih / sembuh total",
        sentenceWithBlank = "康复 (________)",
        targetHanzi = "康复",
        targetPinyin = "kāngfù",
        correctAnswer = "kangfu",
        keyboardKeys = listOf("k", "a", "n", "g", "f", "u", "e", "i", "o", "h", "s", "t"),
        audioToSpeak = "康复"
    ),

    Exercise(
        id = "u209_s1_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "近 年 来 生物 医药 行业 发展 迅速",
        targetPinyin = "Jìn nián lái shēngwù yīyào hángyè fāzhǎn xùnsù",
        targetTranslation = "Beberapa tahun ini industri biofarmasi berkembang pesat.",
        correctAnswer = "Beberapa tahun ini industri biofarmasi berkembang pesat.",
        audioToSpeak = "近年来生物医药行业发展迅速",
        options = listOf(
            "Beberapa tahun ini industri biofarmasi berkembang pesat.",
            "Kemarin selesai main tenis hari ini lengan agak pegal.",
            "Anak anjing memiringkan kepala menatapku penasaran.",
            "Teknik terapis pijat ini sangat profesional."
        )
    ),

    Exercise(
        id = "u209_s1_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "祝 你 早日 康复 重新 回到 球场",
        targetPinyin = "Zhù nǐ zǎorì kāngfù chóngxīn huídào qiúchǎng",
        targetTranslation = "Semoga kamu lekas pulih dan kembali ke lapangan.",
        correctAnswer = "Semoga kamu lekas pulih dan kembali ke lapangan.",
        illustrationRes = 0,
        audioToSpeak = "祝你早日康复重新回到球场",
        options = listOf(
            "Semoga kamu lekas pulih dan kembali ke lapangan.",
            "Teknik terapis pijat ini sangat profesional.",
            "Dia menepuk kepala tiba-tiba ingat lupa membawa kunci.",
            "Memori ponsel penuh, perlu membersihkan cache dulu."
        )
    ),

    Exercise(
        id = "u209_s1_p1_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Beberapa tahun ini industri biofarmasi berkembang pesat.",
        targetHanzi = "近 年 来 生物 医药 行业 发展 迅速",
        targetPinyin = "Jìn nián lái shēngwù yīyào hángyè fāzhǎn xùnsù",
        wordChips = listOf("生物:shēngwù", "迅速:xùnsù", "近:Jìn", "行业:hángyè", "年:nián", "发展:fāzhǎn", "来:lái", "医药:yīyào"),
        correctAnswer = "近,年,来,生物,医药,行业,发展,迅速",
        illustrationRes = 0,
        audioToSpeak = "近年来生物医药行业发展迅速"
    ),

    Exercise(
        id = "u209_s1_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Semoga kamu lekas pulih dan kembali ke lapangan.",
        targetHanzi = "祝 你 早日 康复 重新 回到 球场",
        targetPinyin = "Zhù nǐ zǎorì kāngfù chóngxīn huídào qiúchǎng",
        wordChips = listOf("回到:huídào", "重新:chóngxīn", "球场:qiúchǎng", "早日:zǎorì", "祝:Zhù", "康复:kāngfù", "你:nǐ"),
        correctAnswer = "祝,你,早日,康复,重新,回到,球场",
        audioToSpeak = "祝你早日康复重新回到球场"
    )
)

val bab209Stage1Part2Exercises = listOf(
    Exercise(
        id = "u209_s1_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "康复",
        targetPinyin = "kāngfù",
        targetTranslation = "pulih / sembuh total",
        correctAnswer = "pulih / sembuh total",
        audioToSpeak = "康复",
        pictureOptions = listOf(
            PictureOption("u209_s1_p2_opt1_2", "kue", "", R.drawable.art_food_cake, false),
            PictureOption("u209_s1_p2_opt1_1", "pulih / sembuh total", "", R.drawable.art_med_bed_rest, true),
            PictureOption("u209_s1_p2_opt1_4", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u209_s1_p2_opt1_3", "sepatu", "", R.drawable.art_cloth_shoes, false)
        )
    ),

    Exercise(
        id = "u209_s1_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "原理",
        targetPinyin = "yuánlǐ",
        targetTranslation = "prinsip / cara kerja",
        correctAnswer = "prinsip / cara kerja",
        audioToSpeak = "原理",
        pictureOptions = listOf(
            PictureOption("u209_s1_p2_opt2_1", "prinsip / cara kerja", "", R.drawable.art_edu_study, true),
            PictureOption("u209_s1_p2_opt2_2", "teh", "", R.drawable.art_food_tea, false),
            PictureOption("u209_s1_p2_opt2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u209_s1_p2_opt2_4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),

    Exercise(
        id = "u209_s1_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "医药",
        targetPinyin = "yīyào",
        targetTranslation = "medis dan farmasi",
        correctAnswer = "medis dan farmasi",
        audioToSpeak = "医药",
        pictureOptions = listOf(
            PictureOption("u209_s1_p2_q3_pc1_opt4", "mie", "", R.drawable.art_food_noodles, false),
            PictureOption("u209_s1_p2_q3_pc1_opt1", "nasi", "", R.drawable.art_food_rice, false),
            PictureOption("u209_s1_p2_q3_pc1_opt3", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u209_s1_p2_q3_pc1_opt2", "medis dan farmasi", "", R.drawable.art_med_pharmacy, true)
        )
    ),
    Exercise(
        id = "u209_s1_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u209_s1_p2_m3_1", "医药", "yīyào", "medis dan farmasi"),
            MatchPairItem("u209_s1_p2_m3_2", "康复", "kāngfù", "pulih / sembuh total"),
            MatchPairItem("u209_s1_p2_m3_3", "原理", "yuánlǐ", "prinsip / cara kerja")
        )
    ),

    Exercise(
        id = "u209_s1_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "pulih / sembuh total",
        sentenceWithBlank = "康复 (________)",
        targetHanzi = "康复",
        targetPinyin = "kāngfù",
        correctAnswer = "kangfu",
        keyboardKeys = listOf("k", "a", "n", "g", "f", "u", "e", "i", "o", "h", "s", "t"),
        audioToSpeak = "康复"
    ),

    Exercise(
        id = "u209_s1_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "prinsip / cara kerja",
        sentenceWithBlank = "原理 (________)",
        targetHanzi = "原理",
        targetPinyin = "yuánlǐ",
        correctAnswer = "yuanli",
        keyboardKeys = listOf("y", "u", "a", "n", "l", "i", "e", "o", "g", "h", "s", "t"),
        audioToSpeak = "原理"
    ),

    Exercise(
        id = "u209_s1_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 用 简单 的 实验 讲解 了 这个 物理 原理",
        targetPinyin = "Lǎoshī yòng jiǎndān de shíyàn jiǎngjiě le zhège wùlǐ yuánlǐ",
        targetTranslation = "Guru menjelaskan prinsip fisika ini lewat percobaan sederhana.",
        correctAnswer = "Guru menjelaskan prinsip fisika ini lewat percobaan sederhana.",
        audioToSpeak = "老师用简单的实验讲解了这个物理原理",
        options = listOf(
            "Guru menjelaskan prinsip fisika ini lewat percobaan sederhana.",
            "Anak anjing memiringkan kepala menatapku penasaran.",
            "Teknik terapis pijat ini sangat profesional.",
            "Dia menepuk kepala tiba-tiba ingat lupa membawa kunci."
        )
    ),

    Exercise(
        id = "u209_s1_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Apa yang Anda dengar?",
        targetHanzi = "手术 非常 成功 爷爷 正在 医院 顺利 康复",
        targetPinyin = "Shǒushù fēicháng chénggōng yéye zhèngzài yīyuàn shùnlì kāngfù",
        targetTranslation = "Operasi sangat sukses, kakek sedang pulih lancar di rumah sakit.",
        correctAnswer = "Operasi sangat sukses, kakek sedang pulih lancar di rumah sakit.",
        illustrationRes = 0,
        audioToSpeak = "手术非常成功爷爷正在医院顺利康复",
        options = listOf(
            "Operasi sangat sukses, kakek sedang pulih lancar di rumah sakit.",
            "Dia menepuk kepala tiba-tiba ingat lupa membawa kunci.",
            "Memori ponsel penuh, perlu membersihkan cache dulu.",
            "Dia merogoh seikat kunci dari dalam saku."
        )
    ),

    Exercise(
        id = "u209_s1_p2_q8",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Guru menjelaskan prinsip fisika ini lewat percobaan sederhana.",
        targetHanzi = "老师 用 简单 的 实验 讲解 了 这个 物理 原理",
        targetPinyin = "Lǎoshī yòng jiǎndān de shíyàn jiǎngjiě le zhège wùlǐ yuánlǐ",
        wordChips = listOf("实验:shíyàn", "老师:Lǎoshī", "这个:zhège", "讲解:jiǎngjiě", "的:de", "了:le", "用:yòng", "简单:jiǎndān", "原理:yuánlǐ", "物理:wùlǐ"),
        correctAnswer = "老师,用,简单,的,实验,讲解,了,这个,物理,原理",
        illustrationRes = 0,
        audioToSpeak = "老师用简单的实验讲解了这个物理原理"
    ),

    Exercise(
        id = "u209_s1_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Susun kalimat berikut",
        targetTranslation = "Operasi sangat sukses, kakek sedang pulih lancar di rumah sakit.",
        targetHanzi = "手术 非常 成功 爷爷 正在 医院 顺利 康复",
        targetPinyin = "Shǒushù fēicháng chénggōng yéye zhèngzài yīyuàn shùnlì kāngfù",
        wordChips = listOf("医院:yīyuàn", "顺利:shùnlì", "康复:kāngfù", "非常:fēicháng", "爷爷:yéye", "正在:zhèngzài", "手术:Shǒushù", "成功:chénggōng"),
        correctAnswer = "手术,非常,成功,爷爷,正在,医院,顺利,康复",
        audioToSpeak = "手术非常成功爷爷正在医院顺利康复"
    )
)
