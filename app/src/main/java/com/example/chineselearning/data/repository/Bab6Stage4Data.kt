package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 6 - Stage 4: Putra & Putri
 * Kosakata: 儿子 (érzi), 女儿 (nǚ'ér)
 */

val bab6Stage4Part1Exercises = listOf(
    Exercise(
        id = "u6_s4_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "她儿子很聪明",
        targetPinyin = "Tā érzi hěn cōngming",
        targetTranslation = "Putranya sangat pintar.",
        dialogueSpeakerText = "明白了，谢谢你！",
        dialogueSpeakerPinyin = "Míngbai le, xièxie nǐ!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("很:hěn", "儿子:érzi", "她:Tā", "聪明:cōngming"),
        correctAnswer = "她,儿子,很,聪明",
        audioToSpeak = "她儿子很聪明。"
    ),
    Exercise(
        id = "u6_s4_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "王老师有个女儿",
        targetPinyin = "Wáng lǎoshī yǒu gè nǚ'ér",
        targetTranslation = "Guru Wang punya seorang putri.",
        dialogueSpeakerText = "请问，可以介绍一下你自己吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ jièshào yíxià nǐ zìjǐ ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("有:yǒu", "个:gè", "老师:lǎoshī", "王:Wáng", "女儿:nǚ'ér"),
        correctAnswer = "王,老师,有,个,女儿",
        audioToSpeak = "王老师有个女儿。"
    ),
    Exercise(
        id = "u6_s4_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "她儿子很聪明",
        targetPinyin = "Tā érzi hěn cōngming",
        targetTranslation = "Putranya sangat pintar.",
        sentenceWithBlank = "____ 儿子 很 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("她:Tā", "聪明:cōngming", "很:hěn", "儿子:érzi"),
        correctAnswer = "她,聪明",
        audioToSpeak = "她儿子很聪明。"
    ),
    Exercise(
        id = "u6_s4_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "王老师有个女儿",
        targetPinyin = "Wáng lǎoshī yǒu gè nǚ'ér",
        targetTranslation = "Guru Wang punya seorang putri.",
        sentenceWithBlank = "____ 老师 有 个 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("王:Wáng", "女儿:nǚ'ér", "有:yǒu", "个:gè"),
        correctAnswer = "王,女儿",
        audioToSpeak = "王老师有个女儿。"
    ),
    Exercise(
        id = "u6_s4_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "儿子",
        targetPinyin = "érzi",
        targetTranslation = "anak laki-laki / putra",
        correctAnswer = "anak laki-laki / putra",
        audioToSpeak = "儿子",
        pictureOptions = listOf(
            PictureOption("u6_s4_p1_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u6_s4_p1_p1_1", "anak laki-laki / putra", "", R.drawable.art_child_boy, true),
            PictureOption("u6_s4_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u6_s4_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u6_s4_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "女儿",
        targetPinyin = "nǚ'ér",
        targetTranslation = "anak perempuan / putri",
        correctAnswer = "anak perempuan / putri",
        audioToSpeak = "女儿",
        pictureOptions = listOf(
            PictureOption("u6_s4_p1_p2_1", "anak perempuan / putri", "", R.drawable.art_child_girl, true),
            PictureOption("u6_s4_p1_p2_3", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u6_s4_p1_p2_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u6_s4_p1_p2_2", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u6_s4_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爸爸",
        targetPinyin = "bàba",
        targetTranslation = "ayah",
        correctAnswer = "ayah",
        audioToSpeak = "爸爸",
        pictureOptions = listOf(
            PictureOption("u6_s4_p1_q3_pc1_opt1", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u6_s4_p1_q3_pc1_opt2", "ayah", "", R.drawable.art_fam_father, true),
            PictureOption("u6_s4_p1_q3_pc1_opt4", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u6_s4_p1_q3_pc1_opt3", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u6_s4_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妈妈",
        targetPinyin = "māma",
        targetTranslation = "ibu",
        correctAnswer = "ibu",
        audioToSpeak = "妈妈",
        pictureOptions = listOf(
            PictureOption("u6_s4_p1_q3_pc2_opt2", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u6_s4_p1_q3_pc2_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u6_s4_p1_q3_pc2_opt4", "ibu", "", R.drawable.art_fam_grandmother, true),
            PictureOption("u6_s4_p1_q3_pc2_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u6_s4_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u6_s4_p1_q3_1", "儿子", "érzi", "anak laki-laki / putra"),
            MatchPairItem("u6_s4_p1_q3_2", "女儿", "nǚ'ér", "anak perempuan / putri"),
            MatchPairItem("u6_s4_p1_q3_3", "爸爸", "bàba", "ayah"),
            MatchPairItem("u6_s4_p1_q3_4", "妈妈", "māma", "ibu")
        )
    ),
    Exercise(
        id = "u6_s4_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anak laki-laki / putra",
        sentenceWithBlank = "儿子 (________)",
        targetHanzi = "儿子",
        targetPinyin = "érzi",
        correctAnswer = "erzi",
        keyboardKeys = listOf("e", "r", "z", "i", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "儿子"
    ),
    Exercise(
        id = "u6_s4_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anak perempuan / putri",
        sentenceWithBlank = "女儿 (________)",
        targetHanzi = "女儿",
        targetPinyin = "nǚ'ér",
        correctAnswer = "nver",
        keyboardKeys = listOf("n", "v", "e", "r", "a", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "女儿"
    ),
    Exercise(
        id = "u6_s4_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "她 儿子 很 聪明",
        targetPinyin = "Tā érzi hěn cōngming",
        targetTranslation = "Putranya sangat pintar.",
        options = listOf(
            "Putranya sangat pintar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Putranya sangat pintar.",
        audioToSpeak = "她儿子很聪明。"
    ),
    Exercise(
        id = "u6_s4_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "王 老师 有 个 女儿",
        targetPinyin = "Wáng lǎoshī yǒu gè nǚ'ér",
        targetTranslation = "Guru Wang punya seorang putri.",
        options = listOf(
            "Guru Wang punya seorang putri.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Guru Wang punya seorang putri.",
        audioToSpeak = "王老师有个女儿。"
    ),
    Exercise(
        id = "u6_s4_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "她 儿子 很 聪明",
        targetPinyin = "Tā érzi hěn cōngming",
        targetTranslation = "Putranya sangat pintar.",
        sentenceWithBlank = "Arti dari 「儿子」 adalah ________.",
        options = listOf("anak laki-laki", "kakak laki-laki", "ayah", "ibu"),
        correctAnswer = "anak laki-laki",
        audioToSpeak = "她儿子很聪明。"
    ),
    Exercise(
        id = "u6_s4_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Putranya sangat pintar.",
        targetHanzi = "她 儿子 很 聪明",
        targetPinyin = "Tā érzi hěn cōngming",
        wordChips = listOf("很:hěn", "儿子:érzi", "她:Tā", "聪明:cōngming"),
        correctAnswer = "她,儿子,很,聪明",
        illustrationRes = 0,
        audioToSpeak = "她儿子很聪明。"
    ),
    Exercise(
        id = "u6_s4_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Guru Wang punya seorang putri.",
        targetHanzi = "王 老师 有 个 女儿",
        targetPinyin = "Wáng lǎoshī yǒu gè nǚ'ér",
        wordChips = listOf("有:yǒu", "个:gè", "老师:lǎoshī", "王:Wáng", "女儿:nǚ'ér"),
        correctAnswer = "王,老师,有,个,女儿",
        audioToSpeak = "王老师有个女儿。"
    )
)

val bab6Stage4Part2Exercises = listOf(
    Exercise(
        id = "u6_s4_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "儿子",
        targetPinyin = "érzi",
        targetTranslation = "anak laki-laki / putra",
        correctAnswer = "anak laki-laki / putra",
        audioToSpeak = "儿子",
        pictureOptions = listOf(
            PictureOption("u6_s4_p2_p1_1", "anak laki-laki / putra", "", R.drawable.art_child_boy, true),
            PictureOption("u6_s4_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u6_s4_p2_p1_3", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u6_s4_p2_p1_4", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u6_s4_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "女儿",
        targetPinyin = "nǚ'ér",
        targetTranslation = "anak perempuan / putri",
        correctAnswer = "anak perempuan / putri",
        audioToSpeak = "女儿",
        pictureOptions = listOf(
            PictureOption("u6_s4_p2_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u6_s4_p2_p2_1", "anak perempuan / putri", "", R.drawable.art_child_girl, true),
            PictureOption("u6_s4_p2_p2_4", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u6_s4_p2_p2_2", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u6_s4_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爸爸",
        targetPinyin = "bàba",
        targetTranslation = "ayah",
        correctAnswer = "ayah",
        audioToSpeak = "爸爸",
        pictureOptions = listOf(
            PictureOption("u6_s4_p2_q3_pc1_opt3", "ayah", "", R.drawable.art_fam_father, true),
            PictureOption("u6_s4_p2_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u6_s4_p2_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u6_s4_p2_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u6_s4_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "妈妈",
        targetPinyin = "māma",
        targetTranslation = "ibu",
        correctAnswer = "ibu",
        audioToSpeak = "妈妈",
        pictureOptions = listOf(
            PictureOption("u6_s4_p2_q3_pc2_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u6_s4_p2_q3_pc2_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u6_s4_p2_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u6_s4_p2_q3_pc2_opt2", "ibu", "", R.drawable.art_fam_grandmother, true)
        )
    ),
    Exercise(
        id = "u6_s4_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u6_s4_p2_q3_1", "儿子", "érzi", "anak laki-laki / putra"),
            MatchPairItem("u6_s4_p2_q3_2", "女儿", "nǚ'ér", "anak perempuan / putri"),
            MatchPairItem("u6_s4_p2_q3_3", "爸爸", "bàba", "ayah"),
            MatchPairItem("u6_s4_p2_q3_4", "妈妈", "māma", "ibu")
        )
    ),
    Exercise(
        id = "u6_s4_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anak laki-laki / putra",
        sentenceWithBlank = "儿子 (________)",
        targetHanzi = "儿子",
        targetPinyin = "érzi",
        correctAnswer = "erzi",
        keyboardKeys = listOf("e", "r", "z", "i", "a", "o", "u", "b", "d", "g", "h", "j"),
        audioToSpeak = "儿子"
    ),
    Exercise(
        id = "u6_s4_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "anak perempuan / putri",
        sentenceWithBlank = "女儿 (________)",
        targetHanzi = "女儿",
        targetPinyin = "nǚ'ér",
        correctAnswer = "nver",
        keyboardKeys = listOf("n", "v", "e", "r", "a", "i", "o", "u", "b", "d", "g", "h"),
        audioToSpeak = "女儿"
    ),
    Exercise(
        id = "u6_s4_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "他 儿子 今年 刚上 大学 一年级",
        targetPinyin = "Tā érzi jīnnián gāngshàng dàxué yīniánjí",
        targetTranslation = "Putranya tahun ini baru masuk kuliah tingkat satu.",
        options = listOf(
            "Putranya tahun ini baru masuk kuliah tingkat satu.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Putranya tahun ini baru masuk kuliah tingkat satu.",
        audioToSpeak = "他儿子今年刚上大学一年级。"
    ),
    Exercise(
        id = "u6_s4_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "李阿姨 的 女儿 非常 喜欢 画画",
        targetPinyin = "Lǐāyí de nǚ'ér fēicháng xǐhuan huàhuà",
        targetTranslation = "Putri Bibi Li sangat suka melukis.",
        options = listOf(
            "Putri Bibi Li sangat suka melukis.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Putri Bibi Li sangat suka melukis.",
        audioToSpeak = "李阿姨的女儿非常喜欢画画。"
    ),
    Exercise(
        id = "u6_s4_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "他 儿子 今年 刚上 大学 一年级",
        targetPinyin = "Tā érzi jīnnián gāngshàng dàxué yīniánjí",
        targetTranslation = "Putranya tahun ini baru masuk kuliah tingkat satu.",
        sentenceWithBlank = "Arti dari 「儿子」 adalah ________.",
        options = listOf("ayah", "kakak laki-laki", "anak laki-laki", "ibu"),
        correctAnswer = "anak laki-laki",
        audioToSpeak = "他儿子今年刚上大学一年级。"
    ),
    Exercise(
        id = "u6_s4_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Putranya tahun ini baru masuk kuliah tingkat satu.",
        targetHanzi = "他 儿子 今年 刚上 大学 一年级",
        targetPinyin = "Tā érzi jīnnián gāngshàng dàxué yīniánjí",
        wordChips = listOf("一年级:yīniánjí", "儿子:érzi", "刚上:gāngshàng", "他:Tā", "今年:jīnnián", "大学:dàxué"),
        correctAnswer = "他,儿子,今年,刚上,大学,一年级",
        illustrationRes = 0,
        audioToSpeak = "他儿子今年刚上大学一年级。"
    ),
    Exercise(
        id = "u6_s4_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Putri Bibi Li sangat suka melukis.",
        targetHanzi = "李阿姨 的 女儿 非常 喜欢 画画",
        targetPinyin = "Lǐāyí de nǚ'ér fēicháng xǐhuan huàhuà",
        wordChips = listOf("的:de", "女儿:nǚ'ér", "李阿姨:Lǐāyí", "画画:huàhuà", "喜欢:xǐhuan", "非常:fēicháng"),
        correctAnswer = "李阿姨,的,女儿,非常,喜欢,画画",
        audioToSpeak = "李阿姨的女儿非常喜欢画画。"
    )
)
