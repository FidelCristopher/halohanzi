package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 253 - Stage 3: Memimpin, Mengomando & Asosiasi
 * Kosakata: 带领 (dàilǐng), 率领 (shuàilǐng), 协会 (xiéhuì)
 */

val bab253Stage3Part1Exercises = listOf(
    Exercise(
        id = "u253_s3_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "导游带领我们参观了古老的博物馆",
        targetPinyin = "Dǎoyóu dàilǐng wǒmen cānguān le gǔlǎode bówùguǎn",
        targetTranslation = "Pemandu wisata membawa kami mengunjungi museum kuno.",
        dialogueSpeakerText = "队长率领全队赢得了联赛冠军",
        dialogueSpeakerPinyin = "Duìzhǎng shuàilǐng quánduì yíngdé le liánsài guànjūn",
        dialogueBlankIsFirst = true,
        wordChips = listOf("导游:Dǎoyóu", "带领:dàilǐng", "博物馆:bówùguǎn", "参观:cānguān", "古老的:gǔlǎode", "我们:wǒmen", "了:le"),
        correctAnswer = "导游,带领,我们,参观,了,古老的,博物馆",
        audioToSpeak = "导游带领我们参观了古老的博物馆。"
    ),
    Exercise(
        id = "u253_s3_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "队长率领全队赢得了联赛冠军",
        targetPinyin = "Duìzhǎng shuàilǐng quánduì yíngdé le liánsài guànjūn",
        targetTranslation = "Kapten memimpin seluruh tim memenangkan gelar juara liga.",
        dialogueSpeakerText = "导游带领我们参观了古老的博物馆",
        dialogueSpeakerPinyin = "Dǎoyóu dàilǐng wǒmen cānguān le gǔlǎode bówùguǎn",
        dialogueBlankIsFirst = false,
        wordChips = listOf("了:le", "全队:quánduì", "赢得:yíngdé", "率领:shuàilǐng", "队长:Duìzhǎng", "联赛:liánsài", "冠军:guànjūn"),
        correctAnswer = "队长,率领,全队,赢得,了,联赛,冠军",
        audioToSpeak = "队长率领全队赢得了联赛冠军。"
    ),
    Exercise(
        id = "u253_s3_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "导游带领我们参观了古老的博物馆",
        targetPinyin = "Dǎoyóu dàilǐng wǒmen cānguān le gǔlǎode bówùguǎn",
        targetTranslation = "Pemandu wisata membawa kami mengunjungi museum kuno.",
        sentenceWithBlank = "____ 带领 我们 参观 了 古老的 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("导游:Dǎoyóu", "博物馆:bówùguǎn", "带领:dàilǐng", "参观:cānguān"),
        correctAnswer = "导游,博物馆",
        audioToSpeak = "导游带领我们参观了古老的博物馆。"
    ),
    Exercise(
        id = "u253_s3_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "队长率领全队赢得了联赛冠军",
        targetPinyin = "Duìzhǎng shuàilǐng quánduì yíngdé le liánsài guànjūn",
        targetTranslation = "Kapten memimpin seluruh tim memenangkan gelar juara liga.",
        sentenceWithBlank = "____ 率领 全队 赢得 了 联赛 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("队长:Duìzhǎng", "冠军:guànjūn", "了:le", "全队:quánduì"),
        correctAnswer = "队长,冠军",
        audioToSpeak = "队长率领全队赢得了联赛冠军。"
    ),
    Exercise(
        id = "u253_s3_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "带领",
        targetPinyin = "dàilǐng",
        targetTranslation = "memimpin / membimbing",
        correctAnswer = "memimpin / membimbing",
        audioToSpeak = "带领",
        pictureOptions = listOf(
            PictureOption("u253_s3_p1_p1_4", "celana", "", R.drawable.art_cloth_pants, false),
            PictureOption("u253_s3_p1_p1_1", "memimpin / membimbing", "", R.drawable.art_person_guru, true),
            PictureOption("u253_s3_p1_p1_3", "mobil", "", R.drawable.art_trans_car, false),
            PictureOption("u253_s3_p1_p1_2", "rumah", "", R.drawable.art_fam_home, false)
        )
    ),
    Exercise(
        id = "u253_s3_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "率领",
        targetPinyin = "shuàilǐng",
        targetTranslation = "memimpin rombongan/tim",
        correctAnswer = "memimpin rombongan/tim",
        audioToSpeak = "率领",
        pictureOptions = listOf(
            PictureOption("u253_s3_p1_p2_3", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u253_s3_p1_p2_4", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u253_s3_p1_p2_1", "memimpin rombongan/tim", "", R.drawable.art_sport_soccer, true),
            PictureOption("u253_s3_p1_p2_2", "buku", "", R.drawable.art_edu_book_chinese, false)
        )
    ),
    Exercise(
        id = "u253_s3_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本土",
        targetPinyin = "běntǔ",
        targetTranslation = "lokal / dalam negeri",
        correctAnswer = "lokal / dalam negeri",
        audioToSpeak = "本土",
        pictureOptions = listOf(
            PictureOption("u253_s3_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u253_s3_p1_q3_pc1_opt2", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u253_s3_p1_q3_pc1_opt4", "lokal / dalam negeri", "", R.drawable.art_pos_in, true),
            PictureOption("u253_s3_p1_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u253_s3_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地域",
        targetPinyin = "dìyù",
        targetTranslation = "wilayah / kawasan",
        correctAnswer = "wilayah / kawasan",
        audioToSpeak = "地域",
        pictureOptions = listOf(
            PictureOption("u253_s3_p1_q3_pc2_opt2", "wilayah / kawasan", "", R.drawable.art_city_plaza, true),
            PictureOption("u253_s3_p1_q3_pc2_opt3", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u253_s3_p1_q3_pc2_opt1", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u253_s3_p1_q3_pc2_opt4", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u253_s3_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u253_s3_p1_q3_1", "带领", "dàilǐng", "memimpin / membimbing"),
            MatchPairItem("u253_s3_p1_q3_2", "率领", "shuàilǐng", "memimpin rombongan/tim"),
            MatchPairItem("u253_s3_p1_q3_3", "本土", "běntǔ", "lokal / dalam negeri"),
            MatchPairItem("u253_s3_p1_q3_4", "地域", "dìyù", "wilayah / kawasan")
        )
    ),
    Exercise(
        id = "u253_s3_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memimpin / membimbing",
        sentenceWithBlank = "带领 (________)",
        targetHanzi = "带领",
        targetPinyin = "dàilǐng",
        correctAnswer = "dailing",
        keyboardKeys = listOf("d", "a", "i", "l", "n", "g", "e", "o", "u", "b", "h", "j"),
        audioToSpeak = "带领"
    ),
    Exercise(
        id = "u253_s3_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memimpin rombongan/tim",
        sentenceWithBlank = "率领 (________)",
        targetHanzi = "率领",
        targetPinyin = "shuàilǐng",
        correctAnswer = "shuailing",
        keyboardKeys = listOf("s", "h", "u", "a", "i", "l", "n", "g", "e", "o", "b", "d"),
        audioToSpeak = "率领"
    ),
    Exercise(
        id = "u253_s3_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "导游 带领 我们 参观 了 古老的 博物馆",
        targetPinyin = "Dǎoyóu dàilǐng wǒmen cānguān le gǔlǎode bówùguǎn",
        targetTranslation = "Pemandu wisata membawa kami mengunjungi museum kuno.",
        options = listOf(
            "Pemandu wisata membawa kami mengunjungi museum kuno.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Pemandu wisata membawa kami mengunjungi museum kuno.",
        audioToSpeak = "导游带领我们参观了古老的博物馆。"
    ),
    Exercise(
        id = "u253_s3_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "队长 率领 全队 赢得 了 联赛 冠军",
        targetPinyin = "Duìzhǎng shuàilǐng quánduì yíngdé le liánsài guànjūn",
        targetTranslation = "Kapten memimpin seluruh tim memenangkan gelar juara liga.",
        options = listOf(
            "Kapten memimpin seluruh tim memenangkan gelar juara liga.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Kapten memimpin seluruh tim memenangkan gelar juara liga.",
        audioToSpeak = "队长率领全队赢得了联赛冠军。"
    ),
    Exercise(
        id = "u253_s3_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "导游 带领 我们 参观 了 古老的 博物馆",
        targetPinyin = "Dǎoyóu dàilǐng wǒmen cānguān le gǔlǎode bówùguǎn",
        targetTranslation = "Pemandu wisata membawa kami mengunjungi museum kuno.",
        sentenceWithBlank = "Arti dari 「带领」 adalah ________.",
        options = listOf("wilayah", "memimpin", "lokal", "wilayah perairan laut"),
        correctAnswer = "memimpin",
        audioToSpeak = "导游带领我们参观了古老的博物馆。"
    ),
    Exercise(
        id = "u253_s3_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Pemandu wisata membawa kami mengunjungi museum kuno.",
        targetHanzi = "导游 带领 我们 参观 了 古老的 博物馆",
        targetPinyin = "Dǎoyóu dàilǐng wǒmen cānguān le gǔlǎode bówùguǎn",
        wordChips = listOf("导游:Dǎoyóu", "带领:dàilǐng", "博物馆:bówùguǎn", "参观:cānguān", "古老的:gǔlǎode", "我们:wǒmen", "了:le"),
        correctAnswer = "导游,带领,我们,参观,了,古老的,博物馆",
        illustrationRes = 0,
        audioToSpeak = "导游带领我们参观了古老的博物馆。"
    ),
    Exercise(
        id = "u253_s3_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Kapten memimpin seluruh tim memenangkan gelar juara liga.",
        targetHanzi = "队长 率领 全队 赢得 了 联赛 冠军",
        targetPinyin = "Duìzhǎng shuàilǐng quánduì yíngdé le liánsài guànjūn",
        wordChips = listOf("了:le", "全队:quánduì", "赢得:yíngdé", "率领:shuàilǐng", "队长:Duìzhǎng", "联赛:liánsài", "冠军:guànjūn"),
        correctAnswer = "队长,率领,全队,赢得,了,联赛,冠军",
        audioToSpeak = "队长率领全队赢得了联赛冠军。"
    )
)

val bab253Stage3Part2Exercises = listOf(
    Exercise(
        id = "u253_s3_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "率领",
        targetPinyin = "shuàilǐng",
        targetTranslation = "memimpin rombongan/tim",
        correctAnswer = "memimpin rombongan/tim",
        audioToSpeak = "率领",
        pictureOptions = listOf(
            PictureOption("u253_s3_p2_p1_4", "kemeja", "", R.drawable.art_cloth_shirt, false),
            PictureOption("u253_s3_p2_p1_3", "kereta", "", R.drawable.art_trans_train, false),
            PictureOption("u253_s3_p2_p1_2", "buku", "", R.drawable.art_edu_book_chinese, false),
            PictureOption("u253_s3_p2_p1_1", "memimpin rombongan/tim", "", R.drawable.art_sport_soccer, true)
        )
    ),
    Exercise(
        id = "u253_s3_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "协会",
        targetPinyin = "xiéhuì",
        targetTranslation = "asosiasi / perkumpulan",
        correctAnswer = "asosiasi / perkumpulan",
        audioToSpeak = "协会",
        pictureOptions = listOf(
            PictureOption("u253_s3_p2_p2_1", "asosiasi / perkumpulan", "", R.drawable.art_two_friends, true),
            PictureOption("u253_s3_p2_p2_4", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u253_s3_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u253_s3_p2_p2_3", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u253_s3_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "本土",
        targetPinyin = "běntǔ",
        targetTranslation = "lokal / dalam negeri",
        correctAnswer = "lokal / dalam negeri",
        audioToSpeak = "本土",
        pictureOptions = listOf(
            PictureOption("u253_s3_p2_q3_pc1_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u253_s3_p2_q3_pc1_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u253_s3_p2_q3_pc1_opt3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u253_s3_p2_q3_pc1_opt1", "lokal / dalam negeri", "", R.drawable.art_pos_in, true)
        )
    ),
    Exercise(
        id = "u253_s3_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "地域",
        targetPinyin = "dìyù",
        targetTranslation = "wilayah / kawasan",
        correctAnswer = "wilayah / kawasan",
        audioToSpeak = "地域",
        pictureOptions = listOf(
            PictureOption("u253_s3_p2_q3_pc2_opt2", "wilayah / kawasan", "", R.drawable.art_city_plaza, true),
            PictureOption("u253_s3_p2_q3_pc2_opt1", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u253_s3_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u253_s3_p2_q3_pc2_opt4", "berlari", "", R.drawable.art_sport_running, false)
        )
    ),
    Exercise(
        id = "u253_s3_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u253_s3_p2_q3_1", "率领", "shuàilǐng", "memimpin rombongan/tim"),
            MatchPairItem("u253_s3_p2_q3_2", "协会", "xiéhuì", "asosiasi / perkumpulan"),
            MatchPairItem("u253_s3_p2_q3_3", "本土", "běntǔ", "lokal / dalam negeri"),
            MatchPairItem("u253_s3_p2_q3_4", "地域", "dìyù", "wilayah / kawasan")
        )
    ),
    Exercise(
        id = "u253_s3_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "memimpin rombongan/tim",
        sentenceWithBlank = "率领 (________)",
        targetHanzi = "率领",
        targetPinyin = "shuàilǐng",
        correctAnswer = "shuailing",
        keyboardKeys = listOf("s", "h", "u", "a", "i", "l", "n", "g", "e", "o", "b", "d"),
        audioToSpeak = "率领"
    ),
    Exercise(
        id = "u253_s3_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "asosiasi / perkumpulan",
        sentenceWithBlank = "协会 (________)",
        targetHanzi = "协会",
        targetPinyin = "xiéhuì",
        correctAnswer = "xiehui",
        keyboardKeys = listOf("x", "i", "e", "h", "u", "a", "o", "b", "d", "g", "j", "l"),
        audioToSpeak = "协会"
    ),
    Exercise(
        id = "u253_s3_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "爷爷 退休 后 加入了 社区 书法 协会",
        targetPinyin = "Yéye tuìxiū hòu jiārùle shèqū shūfǎ xiéhuì",
        targetTranslation = "Setelah pensiun, Kakek bergabung dengan perkumpulan kaligrafi komunitas.",
        options = listOf(
            "Setelah pensiun, Kakek bergabung dengan perkumpulan kaligrafi komunitas.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Setelah pensiun, Kakek bergabung dengan perkumpulan kaligrafi komunitas.",
        audioToSpeak = "爷爷退休后加入了社区书法协会。"
    ),
    Exercise(
        id = "u253_s3_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "老师 带领 学生们 去 郊外 写生 画画",
        targetPinyin = "Lǎoshī dàilǐng xuéshengmen qù jiāowài xiěshēng huàhuà",
        targetTranslation = "Guru membimbing para siswa pergi melukis di alam terbuka.",
        options = listOf(
            "Guru membimbing para siswa pergi melukis di alam terbuka.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Guru membimbing para siswa pergi melukis di alam terbuka.",
        audioToSpeak = "老师带领学生们去郊外写生画画。"
    ),
    Exercise(
        id = "u253_s3_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "爷爷 退休 后 加入了 社区 书法 协会",
        targetPinyin = "Yéye tuìxiū hòu jiārùle shèqū shūfǎ xiéhuì",
        targetTranslation = "Setelah pensiun, Kakek bergabung dengan perkumpulan kaligrafi komunitas.",
        sentenceWithBlank = "Arti dari 「率领」 adalah ________.",
        options = listOf("wilayah perairan laut", "memimpin rombongan", "wilayah", "lokal"),
        correctAnswer = "memimpin rombongan",
        audioToSpeak = "爷爷退休后加入了社区书法协会。"
    ),
    Exercise(
        id = "u253_s3_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Setelah pensiun, Kakek bergabung dengan perkumpulan kaligrafi komunitas.",
        targetHanzi = "爷爷 退休 后 加入了 社区 书法 协会",
        targetPinyin = "Yéye tuìxiū hòu jiārùle shèqū shūfǎ xiéhuì",
        wordChips = listOf("书法:shūfǎ", "加入了:jiārùle", "爷爷:Yéye", "退休:tuìxiū", "协会:xiéhuì", "社区:shèqū", "后:hòu"),
        correctAnswer = "爷爷,退休,后,加入了,社区,书法,协会",
        illustrationRes = 0,
        audioToSpeak = "爷爷退休后加入了社区书法协会。"
    ),
    Exercise(
        id = "u253_s3_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Guru membimbing para siswa pergi melukis di alam terbuka.",
        targetHanzi = "老师 带领 学生们 去 郊外 写生 画画",
        targetPinyin = "Lǎoshī dàilǐng xuéshengmen qù jiāowài xiěshēng huàhuà",
        wordChips = listOf("写生:xiěshēng", "郊外:jiāowài", "学生们:xuéshengmen", "画画:huàhuà", "去:qù", "带领:dàilǐng", "老师:Lǎoshī"),
        correctAnswer = "老师,带领,学生们,去,郊外,写生,画画",
        audioToSpeak = "老师带领学生们去郊外写生画画。"
    )
)
