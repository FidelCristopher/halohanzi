package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 31 - Stage 7: Peduli & Hubungan
 * Kosakata: 关心 (guānxīn), 关系 (guānxì)
 */

val bab31Stage7Part1Exercises = listOf(
    Exercise(
        id = "u31_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "谢谢你一直关心我",
        targetPinyin = "Xièxie nǐ yìzhí guānxīn wǒ",
        targetTranslation = "Terima kasih selalu peduli pada saya.",
        dialogueSpeakerText = "我们关系非常好",
        dialogueSpeakerPinyin = "Wǒmen guānxì fēicháng hǎo",
        dialogueBlankIsFirst = true,
        wordChips = listOf("你:nǐ", "一直:yìzhí", "关心:guānxīn", "我:wǒ", "谢谢:Xièxie"),
        correctAnswer = "谢谢,你,一直,关心,我",
        audioToSpeak = "谢谢你一直关心我。"
    ),
    Exercise(
        id = "u31_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "我们关系非常好",
        targetPinyin = "Wǒmen guānxì fēicháng hǎo",
        targetTranslation = "Hubungan kami sangat akrab.",
        dialogueSpeakerText = "谢谢你一直关心我",
        dialogueSpeakerPinyin = "Xièxie nǐ yìzhí guānxīn wǒ",
        dialogueBlankIsFirst = false,
        wordChips = listOf("关系:guānxì", "好:hǎo", "非常:fēicháng", "我们:Wǒmen"),
        correctAnswer = "我们,关系,非常,好",
        audioToSpeak = "我们关系非常好。"
    ),
    Exercise(
        id = "u31_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "谢谢你一直关心我",
        targetPinyin = "Xièxie nǐ yìzhí guānxīn wǒ",
        targetTranslation = "Terima kasih selalu peduli pada saya.",
        sentenceWithBlank = "____ 你 一直 关心 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("谢谢:Xièxie", "我:wǒ", "你:nǐ", "一直:yìzhí"),
        correctAnswer = "谢谢,我",
        audioToSpeak = "谢谢你一直关心我。"
    ),
    Exercise(
        id = "u31_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "我们关系非常好",
        targetPinyin = "Wǒmen guānxì fēicháng hǎo",
        targetTranslation = "Hubungan kami sangat akrab.",
        sentenceWithBlank = "____ 关系 非常 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("我们:Wǒmen", "好:hǎo", "关系:guānxì", "非常:fēicháng"),
        correctAnswer = "我们,好",
        audioToSpeak = "我们关系非常好。"
    ),
    Exercise(
        id = "u31_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关心",
        targetPinyin = "guānxīn",
        targetTranslation = "peduli / memperhatikan",
        correctAnswer = "peduli / memperhatikan",
        audioToSpeak = "关心",
        pictureOptions = listOf(
            PictureOption("u31_s7_p1_p1_1", "peduli / memperhatikan", "", R.drawable.art_rel_care, true),
            PictureOption("u31_s7_p1_p1_3", "sarung tangan", "", R.drawable.art_cloth_gloves, false),
            PictureOption("u31_s7_p1_p1_2", "bunga", "", R.drawable.art_nature_flower, false),
            PictureOption("u31_s7_p1_p1_4", "buku catatan", "", R.drawable.art_edu_notebook, false)
        )
    ),
    Exercise(
        id = "u31_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关系",
        targetPinyin = "guānxì",
        targetTranslation = "hubungan",
        correctAnswer = "hubungan",
        audioToSpeak = "关系",
        pictureOptions = listOf(
            PictureOption("u31_s7_p1_p2_2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u31_s7_p1_p2_4", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u31_s7_p1_p2_3", "payung", "", R.drawable.art_cloth_umbrella, false),
            PictureOption("u31_s7_p1_p2_1", "hubungan", "", R.drawable.art_two_friends, true)
        )
    ),
    Exercise(
        id = "u31_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱人",
        targetPinyin = "àiren",
        targetTranslation = "pasangan hidup",
        correctAnswer = "pasangan hidup",
        audioToSpeak = "爱人",
        pictureOptions = listOf(
            PictureOption("u31_s7_p1_q3_pc1_opt2", "buku catatan", "", R.drawable.art_edu_notebook, false),
            PictureOption("u31_s7_p1_q3_pc1_opt1", "pasangan hidup", "", R.drawable.art_rel_couple, true),
            PictureOption("u31_s7_p1_q3_pc1_opt3", "guru", "", R.drawable.art_person_guru, false),
            PictureOption("u31_s7_p1_q3_pc1_opt4", "cerah", "", R.drawable.art_weather_sunny, false)
        )
    ),
    Exercise(
        id = "u31_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夫妻",
        targetPinyin = "fūqī",
        targetTranslation = "suami istri",
        correctAnswer = "suami istri",
        audioToSpeak = "夫妻",
        pictureOptions = listOf(
            PictureOption("u31_s7_p1_q3_pc2_opt3", "suami istri", "", R.drawable.art_rel_couple, true),
            PictureOption("u31_s7_p1_q3_pc2_opt2", "tas", "", R.drawable.art_cloth_bag, false),
            PictureOption("u31_s7_p1_q3_pc2_opt1", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u31_s7_p1_q3_pc2_opt4", "kursi", "", R.drawable.art_fam_chair, false)
        )
    ),
    Exercise(
        id = "u31_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s7_p1_q3_1", "关心", "guānxīn", "peduli / memperhatikan"),
            MatchPairItem("u31_s7_p1_q3_2", "关系", "guānxì", "hubungan"),
            MatchPairItem("u31_s7_p1_q3_3", "爱人", "àiren", "pasangan hidup"),
            MatchPairItem("u31_s7_p1_q3_4", "夫妻", "fūqī", "suami istri")
        )
    ),
    Exercise(
        id = "u31_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peduli / memperhatikan",
        sentenceWithBlank = "关心 (________)",
        targetHanzi = "关心",
        targetPinyin = "guānxīn",
        correctAnswer = "guanxin",
        keyboardKeys = listOf("g", "u", "a", "n", "x", "i", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "关心"
    ),
    Exercise(
        id = "u31_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hubungan",
        sentenceWithBlank = "关系 (________)",
        targetHanzi = "关系",
        targetPinyin = "guānxì",
        correctAnswer = "guanxi",
        keyboardKeys = listOf("g", "u", "a", "n", "x", "i", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "关系"
    ),
    Exercise(
        id = "u31_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "谢谢 你 一直 关心 我",
        targetPinyin = "Xièxie nǐ yìzhí guānxīn wǒ",
        targetTranslation = "Terima kasih selalu peduli pada saya.",
        options = listOf(
            "Terima kasih selalu peduli pada saya.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Terima kasih selalu peduli pada saya.",
        audioToSpeak = "谢谢你一直关心我。"
    ),
    Exercise(
        id = "u31_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "我们 关系 非常 好",
        targetPinyin = "Wǒmen guānxì fēicháng hǎo",
        targetTranslation = "Hubungan kami sangat akrab.",
        options = listOf(
            "Hubungan kami sangat akrab.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Hubungan kami sangat akrab.",
        audioToSpeak = "我们关系非常好。"
    ),
    Exercise(
        id = "u31_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "谢谢 你 一直 关心 我",
        targetPinyin = "Xièxie nǐ yìzhí guānxīn wǒ",
        targetTranslation = "Terima kasih selalu peduli pada saya.",
        sentenceWithBlank = "Terima kasih selalu ________ pada saya.",
        options = listOf("suami istri", "pasangan hidup", "peduli", "menikah"),
        correctAnswer = "peduli",
        audioToSpeak = "谢谢你一直关心我。"
    ),
    Exercise(
        id = "u31_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Terima kasih selalu peduli pada saya.",
        targetHanzi = "谢谢 你 一直 关心 我",
        targetPinyin = "Xièxie nǐ yìzhí guānxīn wǒ",
        wordChips = listOf("你:nǐ", "一直:yìzhí", "关心:guānxīn", "我:wǒ", "谢谢:Xièxie"),
        correctAnswer = "谢谢,你,一直,关心,我",
        illustrationRes = 0,
        audioToSpeak = "谢谢你一直关心我。"
    ),
    Exercise(
        id = "u31_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Hubungan kami sangat akrab.",
        targetHanzi = "我们 关系 非常 好",
        targetPinyin = "Wǒmen guānxì fēicháng hǎo",
        wordChips = listOf("关系:guānxì", "好:hǎo", "非常:fēicháng", "我们:Wǒmen"),
        correctAnswer = "我们,关系,非常,好",
        audioToSpeak = "我们关系非常好。"
    )
)

val bab31Stage7Part2Exercises = listOf(
    Exercise(
        id = "u31_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关心",
        targetPinyin = "guānxīn",
        targetTranslation = "peduli / memperhatikan",
        correctAnswer = "peduli / memperhatikan",
        audioToSpeak = "关心",
        pictureOptions = listOf(
            PictureOption("u31_s7_p2_p1_2", "jam tangan", "", R.drawable.art_acc_wristwatch, false),
            PictureOption("u31_s7_p2_p1_4", "burung", "", R.drawable.art_nature_bird, false),
            PictureOption("u31_s7_p2_p1_1", "peduli / memperhatikan", "", R.drawable.art_rel_care, true),
            PictureOption("u31_s7_p2_p1_3", "hadiah", "", R.drawable.art_etq_gift, false)
        )
    ),
    Exercise(
        id = "u31_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "关系",
        targetPinyin = "guānxì",
        targetTranslation = "hubungan",
        correctAnswer = "hubungan",
        audioToSpeak = "关系",
        pictureOptions = listOf(
            PictureOption("u31_s7_p2_p2_3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u31_s7_p2_p2_1", "hubungan", "", R.drawable.art_two_friends, true),
            PictureOption("u31_s7_p2_p2_2", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u31_s7_p2_p2_4", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u31_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "爱人",
        targetPinyin = "àiren",
        targetTranslation = "pasangan hidup",
        correctAnswer = "pasangan hidup",
        audioToSpeak = "爱人",
        pictureOptions = listOf(
            PictureOption("u31_s7_p2_q3_pc1_opt3", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u31_s7_p2_q3_pc1_opt1", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u31_s7_p2_q3_pc1_opt4", "pasangan hidup", "", R.drawable.art_rel_couple, true),
            PictureOption("u31_s7_p2_q3_pc1_opt2", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u31_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "夫妻",
        targetPinyin = "fūqī",
        targetTranslation = "suami istri",
        correctAnswer = "suami istri",
        audioToSpeak = "夫妻",
        pictureOptions = listOf(
            PictureOption("u31_s7_p2_q3_pc2_opt2", "mantel", "", R.drawable.art_cloth_coat, false),
            PictureOption("u31_s7_p2_q3_pc2_opt1", "suami istri", "", R.drawable.art_rel_couple, true),
            PictureOption("u31_s7_p2_q3_pc2_opt3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u31_s7_p2_q3_pc2_opt4", "meja", "", R.drawable.art_fam_table, false)
        )
    ),
    Exercise(
        id = "u31_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u31_s7_p2_q3_1", "关心", "guānxīn", "peduli / memperhatikan"),
            MatchPairItem("u31_s7_p2_q3_2", "关系", "guānxì", "hubungan"),
            MatchPairItem("u31_s7_p2_q3_3", "爱人", "àiren", "pasangan hidup"),
            MatchPairItem("u31_s7_p2_q3_4", "夫妻", "fūqī", "suami istri")
        )
    ),
    Exercise(
        id = "u31_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "peduli / memperhatikan",
        sentenceWithBlank = "关心 (________)",
        targetHanzi = "关心",
        targetPinyin = "guānxīn",
        correctAnswer = "guanxin",
        keyboardKeys = listOf("g", "u", "a", "n", "x", "i", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "关心"
    ),
    Exercise(
        id = "u31_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "hubungan",
        sentenceWithBlank = "关系 (________)",
        targetHanzi = "关系",
        targetPinyin = "guānxì",
        correctAnswer = "guanxi",
        keyboardKeys = listOf("g", "u", "a", "n", "x", "i", "e", "o", "b", "d", "h", "j"),
        audioToSpeak = "关系"
    ),
    Exercise(
        id = "u31_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "父母每天 打电话 关心 我在 外地的 生活",
        targetPinyin = "Fùmǔměitiān dǎdiànhuà guānxīn wǒzài wàidìde shēnghuó",
        targetTranslation = "Orang tua setiap hari menelepon menanyakan kabar saya di perantauan.",
        options = listOf(
            "Orang tua setiap hari menelepon menanyakan kabar saya di perantauan.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Orang tua setiap hari menelepon menanyakan kabar saya di perantauan.",
        audioToSpeak = "父母每天打电话关心我在外地的生活。"
    ),
    Exercise(
        id = "u31_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "真诚沟通 能让 朋友 之间的 关系更 紧密",
        targetPinyin = "Zhēnchénggōutōng néngràng péngyou zhījiānde guānxìgèng jǐnmì",
        targetTranslation = "Komunikasi tulus membuat hubungan antar teman semakin erat.",
        options = listOf(
            "Komunikasi tulus membuat hubungan antar teman semakin erat.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Komunikasi tulus membuat hubungan antar teman semakin erat.",
        audioToSpeak = "真诚沟通能让朋友之间的关系更紧密。"
    ),
    Exercise(
        id = "u31_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "父母每天 打电话 关心 我在 外地的 生活",
        targetPinyin = "Fùmǔměitiān dǎdiànhuà guānxīn wǒzài wàidìde shēnghuó",
        targetTranslation = "Orang tua setiap hari menelepon menanyakan kabar saya di perantauan.",
        sentenceWithBlank = "Arti dari 「关心」 adalah ________.",
        options = listOf("menikah", "suami istri", "peduli", "pasangan hidup"),
        correctAnswer = "peduli",
        audioToSpeak = "父母每天打电话关心我在外地的生活。"
    ),
    Exercise(
        id = "u31_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Orang tua setiap hari menelepon menanyakan kabar saya di perantauan.",
        targetHanzi = "父母每天 打电话 关心 我在 外地的 生活",
        targetPinyin = "Fùmǔměitiān dǎdiànhuà guānxīn wǒzài wàidìde shēnghuó",
        wordChips = listOf("外地的:wàidìde", "父母每天:Fùmǔměitiān", "我在:wǒzài", "生活:shēnghuó", "打电话:dǎdiànhuà", "关心:guānxīn"),
        correctAnswer = "父母每天,打电话,关心,我在,外地的,生活",
        illustrationRes = 0,
        audioToSpeak = "父母每天打电话关心我在外地的生活。"
    ),
    Exercise(
        id = "u31_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Komunikasi tulus membuat hubungan antar teman semakin erat.",
        targetHanzi = "真诚沟通 能让 朋友 之间的 关系更 紧密",
        targetPinyin = "Zhēnchénggōutōng néngràng péngyou zhījiānde guānxìgèng jǐnmì",
        wordChips = listOf("关系更:guānxìgèng", "真诚沟通:Zhēnchénggōutōng", "紧密:jǐnmì", "之间的:zhījiānde", "能让:néngràng", "朋友:péngyou"),
        correctAnswer = "真诚沟通,能让,朋友,之间的,关系更,紧密",
        audioToSpeak = "真诚沟通能让朋友之间的关系更紧密。"
    )
)
