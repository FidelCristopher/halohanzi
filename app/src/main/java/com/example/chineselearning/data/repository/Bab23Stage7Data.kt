package com.example.chineselearning.data.repository

import com.example.chineselearning.R
import com.example.chineselearning.data.model.*

/**
 * Bab 23 - Stage 7: Mengantar / Memberi & Mengambil
 * Kosakata: 送 (sòng), 拿 (ná)
 */

val bab23Stage7Part1Exercises = listOf(
    Exercise(
        id = "u23_s7_p1_dlg_q1",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "明天我去机场送你",
        targetPinyin = "Míngtiān wǒqù jīchǎng sòng nǐ",
        targetTranslation = "Besok saya mengantarmu ke bandara.",
        dialogueSpeakerText = "祝你一切顺利！",
        dialogueSpeakerPinyin = "Zhù nǐ yíqiè shùnlì!",
        dialogueBlankIsFirst = true,
        wordChips = listOf("送:sòng", "机场:jīchǎng", "你:nǐ", "明天:Míngtiān", "我去:wǒqù"),
        correctAnswer = "明天,我去,机场,送,你",
        audioToSpeak = "明天我去机场送你。"
    ),
    Exercise(
        id = "u23_s7_p1_dlg_q2",
        type = ExerciseType.DIALOGUE_COMPLETE,
        title = "Lengkapi percakapan dengan semua kata",
        targetHanzi = "请拿好随身行李",
        targetPinyin = "Qǐng ná hǎo suíshēn xíngli",
        targetTranslation = "Harap pegang baik-baik barang bawaan Anda.",
        dialogueSpeakerText = "请问，可以跟我说一下吗？",
        dialogueSpeakerPinyin = "Qǐngwèn, kěyǐ gēn wǒ shuō yíxià ma?",
        dialogueBlankIsFirst = false,
        wordChips = listOf("请:Qǐng", "随身:suíshēn", "好:hǎo", "行李:xíngli", "拿:ná"),
        correctAnswer = "请,拿,好,随身,行李",
        audioToSpeak = "请拿好随身行李。"
    ),
    Exercise(
        id = "u23_s7_p1_img_q1",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "明天我去机场送你",
        targetPinyin = "Míngtiān wǒqù jīchǎng sòng nǐ",
        targetTranslation = "Besok saya mengantarmu ke bandara.",
        sentenceWithBlank = "____ 我去 机场 送 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("明天:Míngtiān", "你:nǐ", "送:sòng", "机场:jīchǎng"),
        correctAnswer = "明天,你",
        audioToSpeak = "明天我去机场送你。"
    ),
    Exercise(
        id = "u23_s7_p1_img_q2",
        type = ExerciseType.IMAGE_SENTENCE_COMPLETE,
        title = "Lengkapi kalimat",
        targetHanzi = "请拿好随身行李",
        targetPinyin = "Qǐng ná hǎo suíshēn xíngli",
        targetTranslation = "Harap pegang baik-baik barang bawaan Anda.",
        sentenceWithBlank = "____ 拿 好 随身 ____ 。",
        illustrationRes = 0,
        wordChips = listOf("请:Qǐng", "行李:xíngli", "随身:suíshēn", "好:hǎo"),
        correctAnswer = "请,行李",
        audioToSpeak = "请拿好随身行李。"
    ),
    Exercise(
        id = "u23_s7_p1_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "送",
        targetPinyin = "sòng",
        targetTranslation = "mengantar / memberi hadiah",
        correctAnswer = "mengantar / memberi hadiah",
        audioToSpeak = "送",
        pictureOptions = listOf(
            PictureOption("u23_s7_p1_p1_4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u23_s7_p1_p1_1", "mengantar / memberi hadiah", "", R.drawable.art_etq_gift, true),
            PictureOption("u23_s7_p1_p1_3", "sepak bola", "", R.drawable.art_sport_soccer, false),
            PictureOption("u23_s7_p1_p1_2", "payung", "", R.drawable.art_cloth_umbrella, false)
        )
    ),
    Exercise(
        id = "u23_s7_p1_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拿",
        targetPinyin = "ná",
        targetTranslation = "mengambil / memegang",
        correctAnswer = "mengambil / memegang",
        audioToSpeak = "拿",
        pictureOptions = listOf(
            PictureOption("u23_s7_p1_p2_3", "kamera", "", R.drawable.art_digi_camera, false),
            PictureOption("u23_s7_p1_p2_2", "kursi", "", R.drawable.art_fam_chair, false),
            PictureOption("u23_s7_p1_p2_1", "mengambil / memegang", "", R.drawable.art_cal_week_cycle, true),
            PictureOption("u23_s7_p1_p2_4", "piala", "", R.drawable.art_eval_trophy, false)
        )
    ),
    Exercise(
        id = "u23_s7_p1_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅游",
        targetPinyin = "lǚyóu",
        targetTranslation = "berwisata",
        correctAnswer = "berwisata",
        audioToSpeak = "旅游",
        pictureOptions = listOf(
            PictureOption("u23_s7_p1_q3_pc1_opt1", "hadiah", "", R.drawable.art_etq_gift, false),
            PictureOption("u23_s7_p1_q3_pc1_opt4", "pilot", "", R.drawable.art_person_pilot, false),
            PictureOption("u23_s7_p1_q3_pc1_opt2", "berwisata", "", R.drawable.art_tour_travel, true),
            PictureOption("u23_s7_p1_q3_pc1_opt3", "sepak bola", "", R.drawable.art_sport_soccer, false)
        )
    ),
    Exercise(
        id = "u23_s7_p1_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外国",
        targetPinyin = "wàiguó",
        targetTranslation = "luar negeri",
        correctAnswer = "luar negeri",
        audioToSpeak = "外国",
        pictureOptions = listOf(
            PictureOption("u23_s7_p1_q3_pc2_opt2", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u23_s7_p1_q3_pc2_opt1", "luar negeri", "", R.drawable.art_pos_out, true),
            PictureOption("u23_s7_p1_q3_pc2_opt4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u23_s7_p1_q3_pc2_opt3", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u23_s7_p1_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u23_s7_p1_q3_1", "送", "sòng", "mengantar / memberi hadiah"),
            MatchPairItem("u23_s7_p1_q3_2", "拿", "ná", "mengambil / memegang"),
            MatchPairItem("u23_s7_p1_q3_3", "旅游", "lǚyóu", "berwisata"),
            MatchPairItem("u23_s7_p1_q3_4", "外国", "wàiguó", "luar negeri")
        )
    ),
    Exercise(
        id = "u23_s7_p1_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengantar / memberi hadiah",
        sentenceWithBlank = "送 (________)",
        targetHanzi = "送",
        targetPinyin = "sòng",
        correctAnswer = "song",
        keyboardKeys = listOf("s", "o", "n", "g", "a", "e", "i", "u", "b", "d", "h", "j"),
        audioToSpeak = "送"
    ),
    Exercise(
        id = "u23_s7_p1_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengambil / memegang",
        sentenceWithBlank = "拿 (________)",
        targetHanzi = "拿",
        targetPinyin = "ná",
        correctAnswer = "na",
        keyboardKeys = listOf("n", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "拿"
    ),
    Exercise(
        id = "u23_s7_p1_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "明天 我去 机场 送 你",
        targetPinyin = "Míngtiān wǒqù jīchǎng sòng nǐ",
        targetTranslation = "Besok saya mengantarmu ke bandara.",
        options = listOf(
            "Besok saya mengantarmu ke bandara.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Besok saya mengantarmu ke bandara.",
        audioToSpeak = "明天我去机场送你。"
    ),
    Exercise(
        id = "u23_s7_p1_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请 拿 好 随身 行李",
        targetPinyin = "Qǐng ná hǎo suíshēn xíngli",
        targetTranslation = "Harap pegang baik-baik barang bawaan Anda.",
        options = listOf(
            "Harap pegang baik-baik barang bawaan Anda.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Harap pegang baik-baik barang bawaan Anda.",
        audioToSpeak = "请拿好随身行李。"
    ),
    Exercise(
        id = "u23_s7_p1_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "明天 我去 机场 送 你",
        targetPinyin = "Míngtiān wǒqù jīchǎng sòng nǐ",
        targetTranslation = "Besok saya mengantarmu ke bandara.",
        sentenceWithBlank = "Besok saya ________mu ke bandara.",
        options = listOf("berwisata", "luar negeri", "mengantar", "pergi ke luar negeri"),
        correctAnswer = "mengantar",
        audioToSpeak = "明天我去机场送你。"
    ),
    Exercise(
        id = "u23_s7_p1_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Besok saya mengantarmu ke bandara.",
        targetHanzi = "明天 我去 机场 送 你",
        targetPinyin = "Míngtiān wǒqù jīchǎng sòng nǐ",
        wordChips = listOf("送:sòng", "机场:jīchǎng", "你:nǐ", "明天:Míngtiān", "我去:wǒqù"),
        correctAnswer = "明天,我去,机场,送,你",
        illustrationRes = 0,
        audioToSpeak = "明天我去机场送你。"
    ),
    Exercise(
        id = "u23_s7_p1_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Harap pegang baik-baik barang bawaan Anda.",
        targetHanzi = "请 拿 好 随身 行李",
        targetPinyin = "Qǐng ná hǎo suíshēn xíngli",
        wordChips = listOf("请:Qǐng", "随身:suíshēn", "好:hǎo", "行李:xíngli", "拿:ná"),
        correctAnswer = "请,拿,好,随身,行李",
        audioToSpeak = "请拿好随身行李。"
    )
)

val bab23Stage7Part2Exercises = listOf(
    Exercise(
        id = "u23_s7_p2_q1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "送",
        targetPinyin = "sòng",
        targetTranslation = "mengantar / memberi hadiah",
        correctAnswer = "mengantar / memberi hadiah",
        audioToSpeak = "送",
        pictureOptions = listOf(
            PictureOption("u23_s7_p2_p1_4", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u23_s7_p2_p1_3", "berenang", "", R.drawable.art_sport_swim, false),
            PictureOption("u23_s7_p2_p1_1", "mengantar / memberi hadiah", "", R.drawable.art_etq_gift, true),
            PictureOption("u23_s7_p2_p1_2", "nasi", "", R.drawable.art_food_rice, false)
        )
    ),
    Exercise(
        id = "u23_s7_p2_q2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "拿",
        targetPinyin = "ná",
        targetTranslation = "mengambil / memegang",
        correctAnswer = "mengambil / memegang",
        audioToSpeak = "拿",
        pictureOptions = listOf(
            PictureOption("u23_s7_p2_p2_3", "komputer", "", R.drawable.art_work_computer, false),
            PictureOption("u23_s7_p2_p2_2", "meja", "", R.drawable.art_fam_table, false),
            PictureOption("u23_s7_p2_p2_1", "mengambil / memegang", "", R.drawable.art_edu_study, true),
            PictureOption("u23_s7_p2_p2_4", "paspor", "", R.drawable.art_tour_passport, false)
        )
    ),
    Exercise(
        id = "u23_s7_p2_q3_pc1",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "旅游",
        targetPinyin = "lǚyóu",
        targetTranslation = "berwisata",
        correctAnswer = "berwisata",
        audioToSpeak = "旅游",
        pictureOptions = listOf(
            PictureOption("u23_s7_p2_q3_pc1_opt1", "piala", "", R.drawable.art_eval_trophy, false),
            PictureOption("u23_s7_p2_q3_pc1_opt4", "berwisata", "", R.drawable.art_tour_travel, true),
            PictureOption("u23_s7_p2_q3_pc1_opt3", "polisi", "", R.drawable.art_law_police_station, false),
            PictureOption("u23_s7_p2_q3_pc1_opt2", "berenang", "", R.drawable.art_sport_swim, false)
        )
    ),
    Exercise(
        id = "u23_s7_p2_q3_pc2",
        type = ExerciseType.PICTURE_CHOICE,
        title = "Pilih gambar yang benar",
        targetHanzi = "外国",
        targetPinyin = "wàiguó",
        targetTranslation = "luar negeri",
        correctAnswer = "luar negeri",
        audioToSpeak = "外国",
        pictureOptions = listOf(
            PictureOption("u23_s7_p2_q3_pc2_opt4", "paspor", "", R.drawable.art_tour_passport, false),
            PictureOption("u23_s7_p2_q3_pc2_opt3", "apotek", "", R.drawable.art_med_pharmacy, false),
            PictureOption("u23_s7_p2_q3_pc2_opt1", "berlari", "", R.drawable.art_sport_running, false),
            PictureOption("u23_s7_p2_q3_pc2_opt2", "luar negeri", "", R.drawable.art_pos_out, true)
        )
    ),
    Exercise(
        id = "u23_s7_p2_q3",
        type = ExerciseType.MATCH_PAIRS,
        title = "Ketuk pasangan yang sesuai",
        correctAnswer = "ALL_MATCHED",
        matchPairs = listOf(
            MatchPairItem("u23_s7_p2_q3_1", "送", "sòng", "mengantar / memberi hadiah"),
            MatchPairItem("u23_s7_p2_q3_2", "拿", "ná", "mengambil / memegang"),
            MatchPairItem("u23_s7_p2_q3_3", "旅游", "lǚyóu", "berwisata"),
            MatchPairItem("u23_s7_p2_q3_4", "外国", "wàiguó", "luar negeri")
        )
    ),
    Exercise(
        id = "u23_s7_p2_q4",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengantar / memberi hadiah",
        sentenceWithBlank = "送 (________)",
        targetHanzi = "送",
        targetPinyin = "sòng",
        correctAnswer = "song",
        keyboardKeys = listOf("s", "o", "n", "g", "a", "e", "i", "u", "b", "d", "h", "j"),
        audioToSpeak = "送"
    ),
    Exercise(
        id = "u23_s7_p2_q5",
        type = ExerciseType.PINYIN_KEYBOARD,
        title = "Ketik pinyin yang tepat",
        targetTranslation = "mengambil / memegang",
        sentenceWithBlank = "拿 (________)",
        targetHanzi = "拿",
        targetPinyin = "ná",
        correctAnswer = "na",
        keyboardKeys = listOf("n", "a", "e", "i", "o", "u", "b", "d", "g", "h", "j", "l"),
        audioToSpeak = "拿"
    ),
    Exercise(
        id = "u23_s7_p2_q6",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "朋友 生日 时我 送了 她一 本书",
        targetPinyin = "Péngyou shēngrì shíwǒ sòngle tāyì běnshū",
        targetTranslation = "Saat teman ulang tahun saya memberinya sebuah buku.",
        options = listOf(
            "Saat teman ulang tahun saya memberinya sebuah buku.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Saat teman ulang tahun saya memberinya sebuah buku.",
        audioToSpeak = "朋友生日时我送了她一本书。"
    ),
    Exercise(
        id = "u23_s7_p2_q7",
        type = ExerciseType.SENTENCE_CHOICE,
        title = "Pilih terjemahan yang benar",
        targetHanzi = "请帮 我拿 一下 桌子上 的 护照",
        targetPinyin = "Qǐngbāng wǒná yíxià zhuōzishàng de hùzhào",
        targetTranslation = "Tolong ambilkan paspor yang ada di atas meja sebentar.",
        options = listOf(
            "Tolong ambilkan paspor yang ada di atas meja sebentar.",
            "Cuaca hari ini sangat cerah sehingga kami berjalan santai di taman.",
            "Besok pagi saya akan pergi ke perpustakaan bersama teman sekelas.",
            "Ibu sedang memasak sup hangat dan sayuran segar di dapur rumah."
        ),
        correctAnswer = "Tolong ambilkan paspor yang ada di atas meja sebentar.",
        audioToSpeak = "请帮我拿一下桌子上的护照。"
    ),
    Exercise(
        id = "u23_s7_p2_q8",
        type = ExerciseType.FILL_BLANK,
        title = "Lengkapi terjemahan",
        targetHanzi = "朋友 生日 时我 送了 她一 本书",
        targetPinyin = "Péngyou shēngrì shíwǒ sòngle tāyì běnshū",
        targetTranslation = "Saat teman ulang tahun saya memberinya sebuah buku.",
        sentenceWithBlank = "Arti dari 「送」 adalah ________.",
        options = listOf("pergi ke luar negeri", "mengantar", "luar negeri", "berwisata"),
        correctAnswer = "mengantar",
        audioToSpeak = "朋友生日时我送了她一本书。"
    ),
    Exercise(
        id = "u23_s7_p2_q9",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Apa yang Anda dengar?",
        targetTranslation = "Saat teman ulang tahun saya memberinya sebuah buku.",
        targetHanzi = "朋友 生日 时我 送了 她一 本书",
        targetPinyin = "Péngyou shēngrì shíwǒ sòngle tāyì běnshū",
        wordChips = listOf("朋友:Péngyou", "她一:tāyì", "生日:shēngrì", "时我:shíwǒ", "本书:běnshū", "送了:sòngle"),
        correctAnswer = "朋友,生日,时我,送了,她一,本书",
        illustrationRes = 0,
        audioToSpeak = "朋友生日时我送了她一本书。"
    ),
    Exercise(
        id = "u23_s7_p2_q10",
        type = ExerciseType.SENTENCE_BUILDER,
        title = "Terjemahkan kalimat ini",
        targetTranslation = "Tolong ambilkan paspor yang ada di atas meja sebentar.",
        targetHanzi = "请帮 我拿 一下 桌子上 的 护照",
        targetPinyin = "Qǐngbāng wǒná yíxià zhuōzishàng de hùzhào",
        wordChips = listOf("一下:yíxià", "请帮:Qǐngbāng", "我拿:wǒná", "桌子上:zhuōzishàng", "的:de", "护照:hùzhào"),
        correctAnswer = "请帮,我拿,一下,桌子上,的,护照",
        audioToSpeak = "请帮我拿一下桌子上的护照。"
    )
)
